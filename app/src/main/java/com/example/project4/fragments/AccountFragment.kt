package com.example.project4.fragments

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.DragEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.project4.R
import com.example.project4.activities.LoginActivity
import com.example.project4.adapter.FavouriteAdapter
import com.example.project4.database.AppDatabase
import com.example.project4.database.FavouriteFood
import com.example.project4.databinding.FragmentAccountBinding
import com.example.project4.repository.FavouriteRepository
import com.example.project4.utils.SharedPreferencesHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * AccountFragment manages user profile data, favourites list, drag-and-drop removal,
 * toolbar options, implicit intents, theme settings, and logout dialog.
 */
class AccountFragment : Fragment() {

    private var _binding: FragmentAccountBinding? = null
    private val binding get() = _binding!!

    private lateinit var prefsHelper: SharedPreferencesHelper
    private lateinit var repository: FavouriteRepository
    private lateinit var favouriteAdapter: FavouriteAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAccountBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Context usage in Fragment: requireContext()
        prefsHelper = SharedPreferencesHelper(requireContext())
        val dao = AppDatabase.getDatabase(requireContext()).favouriteFoodDao()
        repository = FavouriteRepository(dao)

        displayUserProfile()
        setupToolbarMenu()
        setupFavouritesRecyclerView()
        setupDragAndDropListener()
        setupImplicitIntents()

        binding.btnAccountLogout.setOnClickListener {
            showLogoutConfirmationDialog()
        }
    }

    private fun displayUserProfile() {
        binding.tvAccountName.text = prefsHelper.getUserName()
        binding.tvAccountEmail.text = prefsHelper.getUserEmail()

        binding.switchNotifications.isChecked = prefsHelper.isNotificationsEnabled()
        binding.switchNotifications.setOnCheckedChangeListener { _, isChecked ->
            prefsHelper.setNotificationsEnabled(isChecked)
            val status = if (isChecked) "enabled" else "disabled"
            Toast.makeText(requireContext(), "Meal notifications $status", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * TOOLBAR MENU HANDLING (onCreateOptionsMenu / onOptionsItemSelected equivalent for MaterialToolbar)
     */
    private fun setupToolbarMenu() {
        binding.accountToolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_settings -> {
                    showThemeSelectionDialog()
                    true
                }
                R.id.action_about -> {
                    showAboutDialog()
                    true
                }
                R.id.action_logout -> {
                    showLogoutConfirmationDialog()
                    true
                }
                else -> false
            }
        }
    }

    /**
     * THEME SELECTION DIALOG (Light, Dark, System Default)
     */
    private fun showThemeSelectionDialog() {
        val currentMode = prefsHelper.getThemeMode()
        val options = arrayOf("Light", "Dark", "System Default")

        val selectedIndex = when (currentMode) {
            AppCompatDelegate.MODE_NIGHT_NO -> 0
            AppCompatDelegate.MODE_NIGHT_YES -> 1
            else -> 2 // MODE_NIGHT_FOLLOW_SYSTEM
        }

        var tempSelected = selectedIndex

        AlertDialog.Builder(requireContext())
            .setTitle("Select App Theme")
            .setSingleChoiceItems(options, selectedIndex) { _, which ->
                tempSelected = which
            }
            .setPositiveButton("Apply") { dialog, _ ->
                dialog.dismiss()
                val newMode = when (tempSelected) {
                    0 -> AppCompatDelegate.MODE_NIGHT_NO
                    1 -> AppCompatDelegate.MODE_NIGHT_YES
                    else -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
                }

                prefsHelper.saveThemeMode(newMode)
                AppCompatDelegate.setDefaultNightMode(newMode)

                val themeName = options[tempSelected]
                Toast.makeText(requireContext(), "Theme set to $themeName", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun setupFavouritesRecyclerView() {
        favouriteAdapter = FavouriteAdapter(
            favourites = emptyList(),
            onRemoveClick = { fav ->
                lifecycleScope.launch(Dispatchers.IO) {
                    repository.delete(fav)
                }
                Toast.makeText(requireContext(), "${fav.foodName} removed from Favourites", Toast.LENGTH_SHORT).show()
            }
        )

        binding.rvAccountFavourites.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = favouriteAdapter
        }

        // LiveData observation of Room DB favourites
        repository.allFavourites.observe(viewLifecycleOwner) { favList ->
            binding.tvFavCount.text = favList.size.toString()
            if (favList.isEmpty()) {
                binding.tvEmptyFavourites.visibility = View.VISIBLE
                binding.rvAccountFavourites.visibility = View.GONE
            } else {
                binding.tvEmptyFavourites.visibility = View.GONE
                binding.rvAccountFavourites.visibility = View.VISIBLE
                favouriteAdapter.updateList(favList)
            }
        }
    }

    /**
     * DRAG AND DROP IMPLEMENTATION (Requirement #28):
     * Listens for drag events on the drop target layout ("Drag favourite food here to remove").
     */
    private fun setupDragAndDropListener() {
        binding.layoutDropTarget.setOnDragListener { _, event ->
            when (event.action) {
                DragEvent.ACTION_DRAG_STARTED -> true
                DragEvent.ACTION_DRAG_ENTERED -> {
                    binding.layoutDropTarget.setBackgroundColor(0xFFFFCDD2.toInt()) // Light red highlight
                    true
                }
                DragEvent.ACTION_DRAG_EXITED -> {
                    binding.layoutDropTarget.setBackgroundColor(0xFFFFEBEE.toInt())
                    true
                }
                DragEvent.ACTION_DROP -> {
                    binding.layoutDropTarget.setBackgroundColor(0xFFFFEBEE.toInt())
                    // Retrieve dragged FavouriteFood object from drag local state
                    val favItem = event.localState as? FavouriteFood
                    if (favItem != null) {
                        lifecycleScope.launch(Dispatchers.IO) {
                            repository.delete(favItem)
                        }
                        Toast.makeText(requireContext(), "Dropped! ${favItem.foodName} removed from Favourites ❤️", Toast.LENGTH_SHORT).show()
                    }
                    true
                }
                DragEvent.ACTION_DRAG_ENDED -> {
                    binding.layoutDropTarget.setBackgroundColor(0xFFFFEBEE.toInt())
                    true
                }
                else -> false
            }
        }
    }

    /**
     * IMPLICIT INTENTS (Requirement #17):
     * 1. Open College Website via ACTION_VIEW
     * 2. Send Feedback Email via ACTION_SENDTO with mailto:
     */
    private fun setupImplicitIntents() {
        // IMPLICIT INTENT 1: Open Website
        binding.btnOpenWebsite.setOnClickListener {
            val websiteUri = Uri.parse("https://www.college.edu")
            val intent = Intent(Intent.ACTION_VIEW, websiteUri)
            try {
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "No browser application available", Toast.LENGTH_SHORT).show()
            }
        }

        // IMPLICIT INTENT 2: Send Email
        binding.btnSendEmail.setOnClickListener {
            val emailUri = Uri.parse("mailto:mess.committee@college.edu?subject=Mess%20Feedback")
            val intent = Intent(Intent.ACTION_SENDTO, emailUri)
            try {
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "No email application available", Toast.LENGTH_SHORT).show()
            }
        }
    }

    /**
     * ALERT DIALOG IMPLEMENTATION (Requirement #19):
     * Logout confirmation dialog.
     */
    private fun showLogoutConfirmationDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle("Logout Confirmation")
            .setMessage("Are you sure you want to logout?")
            .setIcon(R.drawable.ic_logout)
            .setPositiveButton("Yes") { dialog, _ ->
                dialog.dismiss()
                // Clear SharedPreferences session
                prefsHelper.clearSession()

                Toast.makeText(requireContext(), "Logged out successfully 👋", Toast.LENGTH_SHORT).show()

                // EXPLICIT INTENT: Return to LoginActivity and clear back stack
                val intent = Intent(requireActivity(), LoginActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                }
                startActivity(intent)
                requireActivity().finish()
            }
            .setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    private fun showAboutDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle("About College Mess Manager")
            .setMessage("College Mess Manager v1.0\nDeveloped for students to view daily menus, track nutrition, and save favourite meals.\nBuilt with Kotlin & XML.")
            .setIcon(R.drawable.ic_info)
            .setPositiveButton("OK", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
