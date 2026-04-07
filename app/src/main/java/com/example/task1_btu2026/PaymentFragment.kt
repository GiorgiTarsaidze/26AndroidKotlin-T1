package com.example.task1_btu2026

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RadioGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import java.text.NumberFormat
import java.util.Locale

/**
 * PaymentFragment - Screen 2 (Payment).
 * Receives car data via Bundle, applies a 5% discount,
 * allows selecting Standard (free) or Express ($1,700) shipping,
 * and displays the dynamic total. "Pay" navigates to ConfirmationFragment.
 */
class PaymentFragment : Fragment() {

    // Price variables using Double type as required
    private var carPrice: Double = 0.0
    private var discountedPrice: Double = 0.0
    private var shippingCost: Double = 0.0

    // UI references
    private lateinit var tvItemPrice: TextView
    private lateinit var tvTotalAmount: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_payment, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Read data from the Bundle passed by ProductSelectionFragment
        val carName = arguments?.getString("carName") ?: ""
        carPrice = arguments?.getDouble("carPrice", 0.0) ?: 0.0
        val carImage = arguments?.getInt("carImage", R.drawable.placeholder_ferrari) ?: R.drawable.placeholder_ferrari

        // Apply 5% discount automatically
        discountedPrice = carPrice * 0.95

        // Find views
        tvItemPrice = view.findViewById(R.id.tv_item_price)
        tvTotalAmount = view.findViewById(R.id.tv_total_amount)
        val tvItemDescription = view.findViewById<TextView>(R.id.tv_item_description)
        val ivItemThumbnail = view.findViewById<ImageView>(R.id.iv_item_thumbnail)
        val radioGroupShipping = view.findViewById<RadioGroup>(R.id.radio_group_shipping)
        val btnPay = view.findViewById<MaterialButton>(R.id.btn_pay)

        // Set the item's image and show the car name as description
        ivItemThumbnail.setImageResource(carImage)
        tvItemDescription.text = carName

        // Display the discounted price
        tvItemPrice.text = formatCurrency(discountedPrice)

        // Default shipping is Standard (free), so initial total = discounted price
        shippingCost = 0.0
        updateTotal()

        // Listen for shipping option changes using OnCheckedChangeListener
        radioGroupShipping.setOnCheckedChangeListener { _, checkedId ->
            // If Express is selected, add $1,700; otherwise shipping is free
            shippingCost = if (checkedId == R.id.radio_express) 1700.0 else 0.0
            updateTotal()
        }

        // "Pay" button navigates to the confirmation screen
        btnPay.setOnClickListener {
            (activity as MainActivity).replaceFragment(ConfirmationFragment())
        }
    }

    /**
     * Recalculates and updates the total displayed on screen.
     * Total = discounted price + shipping cost
     */
    private fun updateTotal() {
        val total = discountedPrice + shippingCost
        tvTotalAmount.text = formatCurrency(total)
    }

    /**
     * Formats a Double value as US currency (e.g., $260,000).
     */
    private fun formatCurrency(amount: Double): String {
        val formatter = NumberFormat.getCurrencyInstance(Locale.US)
        formatter.maximumFractionDigits = 0 // No cents for clean display
        return formatter.format(amount)
    }
}
