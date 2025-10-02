package br.com.ppi.android.lifecycleexample

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.com.ppi.android.lifecycleexample.databinding.ActivityMainBinding

class MainActivitySlide8 : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val TAG = "ActivityStatus"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        logEvent("onCreate() chamado")
    }

    override fun onStart() {
        super.onStart()
        logEvent("onStart() chamado")
    }

    override fun onResume() {
        super.onResume()
        logEvent("onResume() chamado")
    }

    override fun onPause() {
        super.onPause()
        logEvent("onPause() chamado")
    }

    override fun onStop() {
        super.onStop()
        logEvent("onStop() chamado")
    }

    override fun onDestroy() {
        super.onDestroy()
        logEvent("onDestroy() chamado")
    }

    private fun logEvent(message: String) {
        binding.tvStatus.append("\n$message")
        Log.d(TAG, message)
    }
}