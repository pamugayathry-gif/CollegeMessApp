package com.example.project4.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.example.project4.R
import com.example.project4.databinding.FragmentFeedbackBinding

/**
 * FeedbackFragment handles student mess feedback & rating submission.
 * Demonstrates: Spinner, RadioGroup & RadioButtons, CheckBox, AlertDialog, Toast.
 */
class FeedbackFragment : Fragment() {

    private var _binding: FragmentFeedbackBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFeedbackBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupSpinner()

        binding.btnSubmitFeedback.setOnClickListener {
            validateAndSubmitFeedback()
        }
    }

    /**
     * SPINNER IMPLEMENTATION: Populates categories using ArrayAdapter from arrays.xml
     */
    private fun setupSpinner() {
        val adapter = ArrayAdapter.createFromResource(
            requireContext(),
            R.array.feedback_categories,
            android.R.layout.simple_spinner_item
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        binding.spinnerCategory.adapter = adapter
    }

    /**
     * RADIO BUTTONS & CHECKBOX SUBMISSION LOGIC
     */
    private fun validateAndSubmitFeedback() {
        val selectedCategory = binding.spinnerCategory.selectedItem.toString()

        // Retrieve selected RadioButton text/rating
        val selectedRadioId = binding.rgRating.checkedRadioButtonId
        if (selectedRadioId == -1) {
            Toast.makeText(requireContext(), "Please select a rating", Toast.LENGTH_SHORT).show()
            return
        }
        val radioButton = binding.root.findViewById<RadioButton>(selectedRadioId)
        val selectedRating = radioButton?.text?.toString() ?: "5 Stars"

        val comments = binding.etFeedbackComments.text?.toString()?.trim() ?: ""
        val wouldRecommend = binding.cbRecommend.isChecked

        // Display selection via Toast (Requirement #14)
        Toast.makeText(requireContext(), "Rating Selected: $selectedRating", Toast.LENGTH_SHORT).show()

        // Confirmation AlertDialog (Requirement #19)
        val recommendStatus = if (wouldRecommend) "Yes" else "No"
        val message = "Category: $selectedCategory\nRating: $selectedRating\nWould Recommend: $recommendStatus\n\nComments: ${if (comments.isEmpty()) "None" else comments}"

        AlertDialog.Builder(requireContext())
            .setTitle("Confirm Feedback Submission")
            .setMessage(message)
            .setIcon(R.drawable.ic_feedback)
            .setPositiveButton("Submit") { dialog, _ ->
                dialog.dismiss()
                Toast.makeText(requireContext(), "Thank you! Feedback submitted successfully 🎉", Toast.LENGTH_LONG).show()

                // Reset fields after submission
                binding.etFeedbackComments.setText("")
                binding.rgRating.check(R.id.rb5Stars)
                binding.cbRecommend.isChecked = true
                binding.spinnerCategory.setSelection(0)
            }
            .setNegativeButton("Edit", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
