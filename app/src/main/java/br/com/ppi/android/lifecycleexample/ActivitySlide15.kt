package br.com.ppi.android.lifecycleexample

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.com.ppi.android.lifecycleexample.databinding.ActivitySlide15Binding

class ActivitySlide15 : AppCompatActivity() {

    private lateinit var binding: ActivitySlide15Binding
    private var contador = 0

    //colocar esse mostrando que da pra salvar:
     private val KEY_CONTADOR = "CONTADOR_SALVO"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivitySlide15Binding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        contador = savedInstanceState?.getInt(KEY_CONTADOR) ?: 0

        binding.tvContador.text = "Contador: $contador"

        binding.btnIncrementar.setOnClickListener {
            contador++
            binding.tvContador.text = "Contador: $contador"
        }

        Log.d("CICLO", "🏗️ onCreate chamado")
    }

    override fun onStart() {
        super.onStart()
        Log.d("CICLO", "🚪 onStart chamado")
    }

    override fun onResume() {
        super.onResume()
        Log.d("CICLO", "👨‍🏫 onResume chamado")
    }

    override fun onPause() {
        super.onPause()
        Log.d("CICLO", "⏸️ onPause chamado")
    }

    override fun onStop() {
        super.onStop()
        Log.d("CICLO", "🚪 onStop chamado")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("CICLO", "🏚️ onDestroy chamado")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_CONTADOR, contador)
    }
}