package com.sardor.onlinenavbat.ui

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.google.android.material.textfield.TextInputEditText
import com.sardor.onlinenavbat.R
import com.sardor.onlinenavbat.databinding.FragmentLoginBinding
import com.sardor.onlinenavbat.models.SignInData
import com.sardor.onlinenavbat.ui.admin.AdminMain
import com.sardor.onlinenavbat.ui.user.NavbatOlish
import com.sardor.onlinenavbat.ui.user.UserMain
import com.sardor.onlinenavbat.utils.Utils.userData
import com.sardor.onlinenavbat.viewmodel.SignInViewModel
import kotlinx.coroutines.launch

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class SignIn : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    private var binding: FragmentLoginBinding? = null
    lateinit var signInViewModel: SignInViewModel
    private val TAG = "LOGIN"
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = FragmentLoginBinding.inflate(layoutInflater)
        signInViewModel = ViewModelProvider(requireActivity())[SignInViewModel::class]

        binding!!.apply {
            loginToRegister.setOnClickListener {
                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container_view, SignUp())
                    .commit()
            }
            loginBtn.setOnClickListener {
                if (checkData(phoneEt, passwordEt)) {
                    checkedLogin(phoneEt.text.toString(), passwordEt.text.toString())
                }
            }
        }

        return binding!!.root
    }

    private fun checkData(phone: TextInputEditText, password: TextInputEditText): Boolean {
        if (phone.text.toString().isEmpty()) {
            phone.error = "Iltimos maydonni to'ldiring."
            return false
        } else if (password.text.toString().isEmpty()) {
            password.error = "Iltimos maydonni to'ldiring."
            return false
        }
        return true
    }

    private fun checkedLogin(phone: String, password: String) {
        try {
            lifecycleScope.launch {
                val signInData = SignInData("+998$phone", password)
                signInViewModel.signIn(signInData)
                signInViewModel.status.observe(viewLifecycleOwner) {
                    if (it == "ok") {
                        Toast.makeText(
                            requireContext(),
                            "Kirish muvaffaqiyatli",
                            Toast.LENGTH_SHORT
                        )
                            .show()
                        Log.d(TAG, "checkedLogin: $userData")
                        signInViewModel.signInData.observe(viewLifecycleOwner) {
                            if (it.toString().isNotEmpty()) {
                                if (it.user.role == "user") {
                                    requireActivity().supportFragmentManager.beginTransaction()
                                        .replace(R.id.fragment_container_view, UserMain())
                                        .commit()
                                } else if (it.user.role == "admin") {
                                    requireActivity().supportFragmentManager.beginTransaction()
                                        .replace(R.id.fragment_container_view, AdminMain())
                                        .commit()
                                }
                            }
                        }
                    } else {
                        Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        } catch (e: Exception) {
            Log.d(TAG, "checkedLogin: ${e.message}")
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            SignIn().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}