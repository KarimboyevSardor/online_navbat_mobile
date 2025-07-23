package com.sardor.onlinenavbat.ui.admin

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.google.android.material.textfield.TextInputEditText
import com.sardor.onlinenavbat.R
import com.sardor.onlinenavbat.adapter.ServicesAdapter
import com.sardor.onlinenavbat.databinding.AddEditServiceDialogBinding
import com.sardor.onlinenavbat.databinding.AdminFragmentXizmatlarBinding
import com.sardor.onlinenavbat.models.AddServiceData
import com.sardor.onlinenavbat.models.ServicesData
import com.sardor.onlinenavbat.viewmodel.XizmatlarViewModel
import kotlinx.coroutines.launch

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class Xizmatlar : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    private var binding: AdminFragmentXizmatlarBinding? = null
    lateinit var servicesAdapter: ServicesAdapter
    lateinit var xizmatlarViewModel: XizmatlarViewModel
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = AdminFragmentXizmatlarBinding.inflate(layoutInflater)
        xizmatlarViewModel = ViewModelProvider(requireActivity())[XizmatlarViewModel::class]
        getServiceInfo()
        xizmatlarViewModel.servicesList.observe(viewLifecycleOwner) {
            if (it.isNotEmpty()) {
                servicesAdapter = ServicesAdapter(it, { data ->
                    AlertDialog.Builder(requireContext())
                        .setTitle("O'chirish")
                        .setMessage("${data.name} xizmatini o‘chirishni istaysizmi?")
                        .setPositiveButton("Ha") { _, _ ->
                            xizmatlarViewModel.deleteService(data.id)
                        }
                        .setNegativeButton("Yo‘q", null)
                        .show()
                }, { data ->
                    openDialog(data)
                })
                binding!!.serviceRv.adapter = servicesAdapter
            }
        }
        binding!!.apply {
            addBtn.setOnClickListener {
                openAddDialog()
            }
        }

        return binding!!.root
    }

    private fun getServiceInfo() {
        lifecycleScope.launch {
            if (isAdded) {
                xizmatlarViewModel.getServices()
            }
        }
    }

    private fun openAddDialog() {
        val dialog = AlertDialog.Builder(requireContext()).create()
        val dialogBinding = AddEditServiceDialogBinding.inflate(layoutInflater)
        dialog.setView(dialogBinding.root)
        dialogBinding.apply {
            labelTv.text = "Xizmat qo'shish"
            cancelBtn.setOnClickListener {
                dialog.dismiss()
            }
            saveBtn.setOnClickListener {
                if (checkInfo(serviceNameEt, serviceDescEt)) {
                    addService(AddServiceData(serviceNameEt.text.toString(), serviceDescEt.text.toString()))
                    dialog.dismiss()
                }
            }
        }
        dialog.show()
    }

    private fun addService(data: AddServiceData) {
        lifecycleScope.launch {
            if (isAdded) {
                xizmatlarViewModel.addService(data)
            }
        }
    }

    private fun openDialog(data: ServicesData) {
        val dialog = AlertDialog.Builder(requireContext()).create()
        val dialogBinding = AddEditServiceDialogBinding.inflate(layoutInflater)
        dialog.setView(dialogBinding.root)
        dialogBinding.apply {
            labelTv.text = "Xizmatni yangilash"
            serviceNameEt.setText(data.name)
            serviceDescEt.setText(data.description)
            cancelBtn.setOnClickListener {
                dialog.dismiss()
            }
            saveBtn.setOnClickListener {
                if (checkInfo(serviceNameEt, serviceDescEt)) {
                    updateData(AddServiceData(serviceNameEt.text.toString(), serviceDescEt.text.toString()), data.id)
                    dialog.dismiss()
                }
            }
        }
        dialog.show()
    }

    private fun checkInfo(name: TextInputEditText, desc: TextInputEditText): Boolean {
        if (name.text.toString().isEmpty()) {
            name.error = "Server nomini yozing"
            return false
        } else if (desc.text.toString().isEmpty()) {
            name.error = "Server tavsilotini yozing"
            return false
        }
        return true
    }

    private fun updateData(data: AddServiceData, id: Long) {
        lifecycleScope.launch {
            if (isAdded) {
                xizmatlarViewModel.updateService(id, data)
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
            Xizmatlar().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}