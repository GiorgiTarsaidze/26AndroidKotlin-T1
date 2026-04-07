package com.example.task1_btu2026

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

/**
 * MainActivity - The single activity that hosts all 3 fragments.
 * Uses a FrameLayout container to swap fragments via FragmentTransaction.
 */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Load the first fragment (Shop) only on initial launch, not on rotation
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ProductSelectionFragment())
                .commit()
        }
    }

    /**
     * Helper method to replace the current fragment with a new one.
     * Adds the transaction to the back stack so the user can press Back to return.
     */
    fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }
}
