package com.sardor.onlinenavbat.ui.admin

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.google.android.material.snackbar.Snackbar
import com.sardor.onlinenavbat.adapter.QueuesAdapter
import com.sardor.onlinenavbat.databinding.AdminFragmentNavbatlarBinding
import com.sardor.onlinenavbat.databinding.EditNavbatBinding
import com.sardor.onlinenavbat.models.QueuesData
import com.sardor.onlinenavbat.models.UpdateStatusData
import com.sardor.onlinenavbat.viewmodel.NavbatlarViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import java.net.IDN

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class Navbatlar : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    private var binding: AdminFragmentNavbatlarBinding? = null
    lateinit var queuesAdapter: QueuesAdapter
    lateinit var navbatlarViewModel: NavbatlarViewModel
    private var selectedStatus: String = ""
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = AdminFragmentNavbatlarBinding.inflate(layoutInflater)
        navbatlarViewModel = ViewModelProvider(requireActivity())[NavbatlarViewModel::class]
        getNavbatlar()

        navbatlarViewModel.queues.observe(viewLifecycleOwner) {
            if (it.isNotEmpty()) {
                queuesAdapter = QueuesAdapter(it) { queue ->
                    openDialog(queue)
                }
                binding!!.navbatimRv.adapter = queuesAdapter
            }
        }
        binding!!.apply {

        }

        return binding!!.root
    }

    private fun getNavbatlar() {
        lifecycleScope.launch {
            if (isAdded) {
                navbatlarViewModel.navbatlar()
                navbatlarViewModel.statusQueue.observe(viewLifecycleOwner) {
                    when (it) {
                        "ok" -> {}
                        else -> {
                            Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }
        }
    }

    private fun openDialog(data: QueuesData) {
        val dialog = AlertDialog.Builder(requireContext()).create()
        val dialogBinding = EditNavbatBinding.inflate(layoutInflater)
        dialog.setView(dialogBinding.root)
        dialogBinding.apply {
            btnUpdateStatus.setOnClickListener {
                selectedStatus = spinnerStatus.selectedItem.toString()
                Toast.makeText(requireContext(), selectedStatus, Toast.LENGTH_SHORT).show()
                updateStatus(data.id, selectedStatus)
                dialog.dismiss()
            }
        }
        dialog.show()
    }

    private fun updateStatus(id: Long, status: String) {
        lifecycleScope.launch {
            if (isAdded) {
                navbatlarViewModel.updateNavbat(id, UpdateStatusData(status))
                navbatlarViewModel.statusUpdate.observe(viewLifecycleOwner) {
                    when(it) {
                        "ok" -> {}
                        else -> {
                            Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
                        }
                    }
                }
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
            Navbatlar().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}