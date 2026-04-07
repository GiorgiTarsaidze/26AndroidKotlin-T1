package com.example.task1_btu2026

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

/**
 * ProductSelectionFragment - Screen 1 (Shop).
 * Displays a 2x2 grid of car cards. When a car is clicked,
 * its name and price are passed via Bundle to the PaymentFragment.
 */
class ProductSelectionFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_product_selection, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Set click listeners on each car card using OnClickListener
        view.findViewById<View>(R.id.card_bmw).setOnClickListener {
            navigateToPayment("BMW M3 (F80 generation)", 38000.0, R.drawable.placeholder_bmw)
        }

        view.findViewById<View>(R.id.card_mercedes).setOnClickListener {
            navigateToPayment("Mercedes-Benz CLA-Class (Second Generation)", 46400.0, R.drawable.placeholder_mercedes)
        }

        view.findViewById<View>(R.id.card_porsche).setOnClickListener {
            navigateToPayment("Porsche 911 GT3 RS (991.1 Generation)", 189000.0, R.drawable.placeholder_porsche)
        }

        view.findViewById<View>(R.id.card_ferrari).setOnClickListener {
            navigateToPayment("Ferrari 488 Spider", 260000.0, R.drawable.placeholder_ferrari)
        }
    }

    /**
     * Creates a Bundle with the car's data and navigates to PaymentFragment.
     * @param name  The car's display name
     * @param price The car's base price as a Double
     * @param imageResId The drawable resource ID for the car's image
     */
    private fun navigateToPayment(name: String, price: Double, imageResId: Int) {
        // Create a Bundle to pass data to the next fragment
        val bundle = Bundle().apply {
            putString("carName", name)
            putDouble("carPrice", price)
            putInt("carImage", imageResId)
        }

        // Create PaymentFragment and attach the bundle as arguments
        val paymentFragment = PaymentFragment().apply {
            arguments = bundle
        }

        // Navigate using the activity's helper method
        (activity as MainActivity).replaceFragment(paymentFragment)
    }
}
