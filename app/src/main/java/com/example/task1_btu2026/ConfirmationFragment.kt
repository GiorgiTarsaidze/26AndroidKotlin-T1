package com.example.task1_btu2026

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.google.android.material.button.MaterialButton

/**
 * ConfirmationFragment - Screen 3 (Done).
 * Displays a success message after payment.
 * "Go To First Page" button clears the back stack and returns to the Shop.
 */
class ConfirmationFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_confirmation, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // "Go To First Page" button clears the entire back stack,
        // which reveals the initial ProductSelectionFragment loaded by MainActivity
        val btnGoFirst = view.findViewById<MaterialButton>(R.id.btn_go_first)
        btnGoFirst.setOnClickListener {
            parentFragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)
        }
    }
}
