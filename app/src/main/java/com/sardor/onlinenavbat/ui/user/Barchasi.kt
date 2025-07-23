package com.sardor.onlinenavbat.ui.user

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.sardor.onlinenavbat.adapter.QueueAdapter
import com.sardor.onlinenavbat.databinding.UserFragmentBarchasiBinding
import com.sardor.onlinenavbat.utils.Utils.userData
import com.sardor.onlinenavbat.viewmodel.BarchasiViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class Barchasi : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    lateinit var barchasiViewModel: BarchasiViewModel
    lateinit var queueAdapter: QueueAdapter
    private val TAG = "BARCHASI"
    private var binding: UserFragmentBarchasiBinding? = null
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = UserFragmentBarchasiBinding.inflate(layoutInflater)
        barchasiViewModel = ViewModelProvider(requireActivity())[BarchasiViewModel::class]
        getNavbat()
        binding!!.apply {

        }

        return binding!!.root
    }

    private fun getNavbat() {
        lifecycleScope.launch {
            if (isAdded) {
                barchasiViewModel.barchasi(userData!!.user.id)
                barchasiViewModel.statusQueue.observe(viewLifecycleOwner) {
                    when (it) {
                        "ok" -> {
                            setAdapter()
                        }
                        else -> {
                            Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }
        }
    }

    private fun CoroutineScope.setAdapter() {
        barchasiViewModel.queues.observe(viewLifecycleOwner) {
            if (it.isNotEmpty()) {
                queueAdapter = QueueAdapter(it)
                binding!!.navbatimRv.adapter = queueAdapter
                Log.d(TAG, "setAdapter: $it")
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            Barchasi().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}