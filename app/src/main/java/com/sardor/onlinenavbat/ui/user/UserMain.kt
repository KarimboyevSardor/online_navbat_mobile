package com.sardor.onlinenavbat.ui.user

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.sardor.onlinenavbat.R
import com.sardor.onlinenavbat.databinding.UserFragmentMainBinding

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class UserMain : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    private var binding: UserFragmentMainBinding? = null
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = UserFragmentMainBinding.inflate(layoutInflater)

        requireActivity().supportFragmentManager.beginTransaction()
            .add(R.id.fragment_container_view_user, NavbatOlish())
            .commit()

        binding!!.apply {
            userBottomNavigation.setOnNavigationItemSelectedListener(object : BottomNavigationView.OnNavigationItemSelectedListener{
                override fun onNavigationItemSelected(item: MenuItem): Boolean {
                    when (item.itemId) {
                        R.id.profil_user -> {
                            replaceFragment(Profile())
                        }
                        R.id.barcha_navbatlar_user -> {
                            replaceFragment(Barchasi())
                        }
                        R.id.hozirgi_navbat_user -> {
                            replaceFragment(Navbatim())
                        }
                        R.id.navbat_olish_user -> {
                            replaceFragment(NavbatOlish())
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
            .replace(R.id.fragment_container_view_user, fr)
            .commit()
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            UserMain().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}