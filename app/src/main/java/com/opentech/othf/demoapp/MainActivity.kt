package com.opentech.othf.demoapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import com.opentech.othf.api.OthfApp
import com.opentech.othf.demoapp.databinding.ActivityMainBinding
import com.opentech.othf.demoapp.util.applySystemWindowInsetsToMargin


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemWindowInsetsToMargin(top = true, bottom = true)

        binding.btnLaunch.setOnClickListener {
            OthfApp.getInstance().launch(
                this,
                null,
                emptyMap<String, String>()
            )
        }
    }
}
