package com.sardor.onlinenavbat.ui.user

import android.app.DatePickerDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.DatePicker
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.sardor.onlinenavbat.R
import com.sardor.onlinenavbat.adapter.SelectedAdapter
import com.sardor.onlinenavbat.databinding.BottomSheetDialogBinding
import com.sardor.onlinenavbat.databinding.UserFragmentNavbatOlishBinding
import com.sardor.onlinenavbat.models.SendQueue
import com.sardor.onlinenavbat.utils.Utils.servicesList
import com.sardor.onlinenavbat.utils.Utils.userData
import com.sardor.onlinenavbat.viewmodel.NavbatOlishViewModel
import kotlinx.coroutines.launch
import java.util.Calendar

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class NavbatOlish : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    private var binding: UserFragmentNavbatOlishBinding? = null
    lateinit var navbatOlishViewModel: NavbatOlishViewModel
    lateinit var selectedAdapter: SelectedAdapter
    private var serviceId: Long = 0L
    private var date: String = ""
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = UserFragmentNavbatOlishBinding.inflate(layoutInflater)
        navbatOlishViewModel = ViewModelProvider(requireActivity())[NavbatOlishViewModel::class]
        getService()
        binding!!.apply {
            selectServiceBtn.setOnClickListener {
                openDialog()
            }

            selectDayBtn.setOnClickListener {
                openCalendar()
            }
            navbatBtn.setOnClickListener {
                if (checkData(date, serviceId)) {
                    sendQueue(date, serviceId, userData!!.user.id)
                }
            }
        }

        return binding!!.root
    }

    private fun sendQueue(date: String, serviceId: Long, id: Long) {
        lifecycleScope.launch {
            navbatOlishViewModel.sendQueue(SendQueue(date, serviceId, id))
            navbatOlishViewModel.statusQueue.observe(viewLifecycleOwner) {
                when (it) {
                    "ok" -> {
                        Toast.makeText(requireContext(), "Navbat olindi uni \"Navbatim\" bo'limidan ko'rasiz.", Toast.LENGTH_SHORT).show()
                    }
                    else -> {
                        Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    private fun checkData(date: String, serviceId: Long): Boolean {
        if (date == "") {
            Toast.makeText(requireContext(), "Iltimos sanani tanlang.", Toast.LENGTH_SHORT).show()
            return false
        } else if (serviceId == 0L) {
            Toast.makeText(requireContext(), "Iltimos xizmat turini tanlang.", Toast.LENGTH_SHORT)
                .show()
            return false
        }
        return true
    }

    private fun openCalendar() {
        val calendar = Calendar.getInstance()
        val nowYear = calendar.get(Calendar.YEAR)
        val nowMonth = calendar.get(Calendar.MONTH)
        val nowDay = calendar.get(Calendar.DAY_OF_MONTH)
        val calendarDialog = DatePickerDialog(requireContext(), object : DatePickerDialog.OnDateSetListener{
            override fun onDateSet(
                p0: DatePicker?,
                p1: Int,
                p2: Int,
                p3: Int
            ) {
                date = formatDate("$p1-$p2-${p3}")
                binding!!.selectDayBtn.text = date
            }
        }, nowYear, nowMonth, nowDay)
        // Chegara qo'yamiz:
        val minDate = Calendar.getInstance()
        minDate.set(nowYear, nowMonth, nowDay)
        calendarDialog.datePicker.minDate = minDate.timeInMillis
        calendarDialog.show()
    }

    fun formatDate(inputDate: String): String {
        val parts = inputDate.split("-")
        if (parts.size != 3) return "Noto'g'ri format"
        val year = parts[0]
        val month = parts[1].padStart(2, '0') // Oy oldiga 0 qo'shish
        val day = parts[2].padStart(2, '0')   // Kun oldiga 0 qo'shish
        return "$year-$month-$day"
    }

    fun getService() {
        lifecycleScope.launch {
            navbatOlishViewModel.services()
            navbatOlishViewModel.statusService.observe(requireActivity()) {
                when (it) {
                    "ok" -> {} else -> {
                    Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
                }
                }
            }
        }
    }

    private fun openDialog() {
        if (servicesList.isNotEmpty()) {
            val bottomSheetDialog = BottomSheetDialog(requireContext(), R.style.BottomSheetDialogTheme)
            val bottomSheetDialogBinding = BottomSheetDialogBinding.inflate(layoutInflater)
            bottomSheetDialog.setContentView(bottomSheetDialogBinding.root)
            bottomSheetDialogBinding.apply {
                selectedAdapter = SelectedAdapter(servicesList, 0) { name, pos ->
                    binding!!.selectServiceBtn.text = name
                    serviceId = servicesList[pos].id
                    bottomSheetDialog.dismiss()
                }
                selectCourseRv.adapter = selectedAdapter
            }
            bottomSheetDialog.show()
        }
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            NavbatOlish().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}