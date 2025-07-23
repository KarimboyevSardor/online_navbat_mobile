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
import com.sardor.onlinenavbat.databinding.FragmentRegisterBinding
import com.sardor.onlinenavbat.models.SignUpData
import com.sardor.onlinenavbat.ui.user.UserMain
import com.sardor.onlinenavbat.viewmodel.SignUpViewModel
import kotlinx.coroutines.launch

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class SignUp : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    private val TAG = "SIGNUP"
    private var binding: FragmentRegisterBinding? = null
    lateinit var signUpViewModel: SignUpViewModel
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = FragmentRegisterBinding.inflate(layoutInflater)
        signUpViewModel = ViewModelProvider(requireActivity())[SignUpViewModel::class]

        binding!!.apply {
            registerToLogin.setOnClickListener {
                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container_view, SignIn())
                    .commit()
            }
            royxatdanOtishBtn.setOnClickListener {
                if (checkData(nameEt, phoneEt, passwordEt)) {
                    checkInfo(nameEt.text.toString(), phoneEt.text.toString(), passwordEt.text.toString())
                }
            }
        }

        return binding!!.root
    }

    private fun checkInfo(name: String, phone: String, password: String) {
        try {
            lifecycleScope.launch {
                val signUp = SignUpData(name, password, "+998$phone", "user")
                signUpViewModel.signUp(signUp)
                signUpViewModel.status.observe(requireActivity()) {
                    if (it == "ok") {
                        requireActivity().supportFragmentManager.beginTransaction()
                            .replace(R.id.fragment_container_view, UserMain())
                            .commit()
                    } else {
                        Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        } catch (e: Exception) {
            Log.d(TAG, "checkInfo: ${e.message}")
        }
    }

    private fun checkData(name: TextInputEditText, phone: TextInputEditText, password: TextInputEditText): Boolean {
        if (name.text.toString().isEmpty()) {
            name.error = "Ism familiyangizni kiriting."
            return false
        } else if (phone.text.toString().isEmpty()) {
            phone.error = "Telefon raqamingizni kiriting."
            return false
        } else if (password.text.toString().isEmpty()) {
            password.error = "Parolingizni kiriting kiriting."
            return false
        }
        return true
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            SignUp().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}