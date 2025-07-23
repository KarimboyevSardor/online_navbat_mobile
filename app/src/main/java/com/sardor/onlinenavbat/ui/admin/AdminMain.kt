package com.sardor.onlinenavbat.ui.admin

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.sardor.onlinenavbat.R
import com.sardor.onlinenavbat.databinding.AdminFragmentMainBinding
import com.sardor.onlinenavbat.ui.admin.Profile

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class AdminMain : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    private var binding: AdminFragmentMainBinding? = null
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = AdminFragmentMainBinding.inflate(layoutInflater)

        requireActivity().supportFragmentManager.beginTransaction()
            .add(R.id.fragment_container_view_admin, Navbatlar())
            .commit()

        binding!!.apply {
            adminBottomNavigation.setOnNavigationItemSelectedListener(object : BottomNavigationView.OnNavigationItemSelectedListener{
                override fun onNavigationItemSelected(item: MenuItem): Boolean {
                    when (item.itemId) {
                        R.id.profil_admin -> {
                            replaceFragment(Profile())
                        }
                        R.id.navbat_admin -> {
                            replaceFragment(Navbatlar())
                        }
                        R.id.xizmat_admin -> {
                            replaceFragment(Xizmatlar())
                        }
                    }
                    return true
                }
            })
        }

        return binding!!.root
    }

    private fun replaceFragment(fr: Fragment) {
        requireActivity().supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container_view_admin, fr)
            .commit()
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            AdminMain().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}