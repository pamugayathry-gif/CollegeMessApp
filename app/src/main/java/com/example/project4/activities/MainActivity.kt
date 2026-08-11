package com.example.project4.activities

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.project4.R
import com.example.project4.databinding.ActivityMainBinding
import com.example.project4.fragments.AccountFragment
import com.example.project4.fragments.FeedbackFragment
import com.example.project4.fragments.HomeFragment
import com.example.project4.fragments.MenuFragment
import com.example.project4.receiver.MealReminderReceiver
import com.example.project4.service.MessReminderService
import com.example.project4.utils.SharedPreferencesHelper

/**
 * MainActivity houses the dual navigation architecture:
 * 1. BottomNavigationView for 4 main screens (Home, Menu, Account, Feedback)
 * 2. DrawerLayout + NavigationView for side-sliding menu
 * 3. Handles Android 13+ POST_NOTIFICATIONS runtime permission
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var prefsHelper: SharedPreferencesHelper
    private lateinit var toggle: ActionBarDrawerToggle

    // Runtime Permission Launcher for Android 13+ (Requirement #18)
    private val notificationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            Toast.makeText(this, "Notification permission granted!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Notifications disabled. You can enable them in Settings.", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefsHelper = SharedPreferencesHelper(this)

        setupSystemBarInsets()
        setupToolbarAndDrawer()
        setupDrawerHeader()
        setupBottomNavigation()
        setupNavigationDrawer()
        checkNotificationPermission()

        // Load HomeFragment by default on first launch
        if (savedInstanceState == null) {
            loadFragment(HomeFragment(), "Home")
        }

        // Start educational MessReminderService (Requirement #25)
        try {
            val serviceIntent = Intent(this, MessReminderService::class.java)
            startService(serviceIntent)
        } catch (e: Exception) {
            e.printStackTrace()
        }

        // Schedule daily 8:00 AM favorites reminder alarm
        MealReminderReceiver.schedule8AmAlarm(this)
    }

    /**
     * Applies status bar and system window insets so the Top App Bar (MaterialToolbar)
     * starts cleanly below the Android status bar across all screen sizes.
     */
    private fun setupSystemBarInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.drawerLayout) { _, insets ->
            val statusBarInsets = insets.getInsets(WindowInsetsCompat.Type.statusBars())
            val navBarInsets = insets.getInsets(WindowInsetsCompat.Type.navigationBars())

            // Add top padding equal to status bar height to mainToolbar
            binding.mainToolbar.setPadding(0, statusBarInsets.top, 0, 0)

            // Add bottom padding to bottomNavigation to respect navigation bars
            binding.bottomNavigation.setPadding(0, 0, 0, navBarInsets.bottom)

            insets
        }
    }

    private fun setupToolbarAndDrawer() {
        setSupportActionBar(binding.mainToolbar)
        toggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            binding.mainToolbar,
            R.string.nav_home,
            R.string.nav_home
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()
    }

    /**
     * Set up dynamic user name in Drawer Header Layout
     */
    private fun setupDrawerHeader() {
        val headerView: View = binding.navigationView.getHeaderView(0)
        val tvDrawerUserName = headerView.findViewById<TextView>(R.id.tvDrawerUserName)
        val tvDrawerQuote = headerView.findViewById<TextView>(R.id.tvDrawerQuote)

        val userName = prefsHelper.getUserName()
        tvDrawerUserName.text = "Hello, $userName! 👋"
        tvDrawerQuote.text = getString(R.string.drawer_quote)
    }

    /**
     * BOTTOM NAVIGATION VIEW HANDLING (#4, #22)
     */
    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    loadFragment(HomeFragment(), "Home")
                    true
                }
                R.id.nav_menu -> {
                    loadFragment(MenuFragment(), "Weekly Menu")
                    true
                }
                R.id.nav_account -> {
                    loadFragment(AccountFragment(), "Account")
                    true
                }
                R.id.nav_feedback -> {
                    loadFragment(FeedbackFragment(), "Feedback & Rating")
                    true
                }
                else -> false
            }
        }
    }

    /**
     * SLIDEABLE NAVIGATION DRAWER HANDLING (#5)
     * Synchronized with BottomNavigation to prevent conflicts.
     */
    private fun setupNavigationDrawer() {
        binding.navigationView.setNavigationItemSelectedListener { item ->
            binding.drawerLayout.closeDrawer(GravityCompat.START)
            when (item.itemId) {
                R.id.drawer_home -> {
                    binding.bottomNavigation.selectedItemId = R.id.nav_home
                    true
                }
                R.id.drawer_weekly_menu -> {
                    binding.bottomNavigation.selectedItemId = R.id.nav_menu
                    true
                }
                R.id.drawer_favourites -> {
                    binding.bottomNavigation.selectedItemId = R.id.nav_account
                    true
                }
                R.id.drawer_account -> {
                    binding.bottomNavigation.selectedItemId = R.id.nav_account
                    true
                }
                R.id.drawer_feedback -> {
                    binding.bottomNavigation.selectedItemId = R.id.nav_feedback
                    true
                }
                R.id.drawer_about -> {
                    showAboutDialog()
                    true
                }
                R.id.drawer_logout -> {
                    showLogoutConfirmationDialog()
                    true
                }
                else -> false
            }
        }
    }

    /**
     * FRAGMENT REPLACEMENT LOGIC (#21)
     */
    private fun loadFragment(fragment: Fragment, title: String) {
        supportActionBar?.title = title
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }

    /**
     * RUNTIME PERMISSIONS (Requirement #18):
     * Check POST_NOTIFICATIONS permission for Android 13+ (API 33+)
     */
    private fun checkNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
                notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }

    private fun showAboutDialog() {
        AlertDialog.Builder(this)
            .setTitle("About College Mess Manager")
            .setMessage("College Mess Manager v1.0\nDesigned for students to check daily menus, track food nutrition, and manage meal preferences.\nBuilt with Kotlin & XML.")
            .setIcon(R.drawable.ic_info)
            .setPositiveButton("OK", null)
            .show()
    }

    private fun showLogoutConfirmationDialog() {
        AlertDialog.Builder(this)
            .setTitle("Logout Confirmation")
            .setMessage("Are you sure you want to logout?")
            .setIcon(R.drawable.ic_logout)
            .setPositiveButton("Yes") { dialog, _ ->
                dialog.dismiss()
                prefsHelper.clearSession()
                Toast.makeText(this, "Logged out successfully 👋", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, LoginActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                }
                startActivity(intent)
                finish()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onBackPressed() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
    }
}
