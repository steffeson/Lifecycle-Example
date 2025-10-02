package br.com.ppi.android.lifecycleexample.singleactivity

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import br.com.ppi.android.lifecycleexample.LifecycleObserver
import br.com.ppi.android.lifecycleexample.R
import br.com.ppi.android.lifecycleexample.databinding.FragmentHomeBinding

class FragmentHome : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    private val observer = LifecycleObserver()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentHomeBinding.inflate(layoutInflater)

        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnGoToDetail.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_detail)
        }

        lifecycle.addObserver(observer)

    }
}