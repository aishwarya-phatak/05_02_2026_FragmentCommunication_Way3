package com.bitcode.a05_02_2026_fragmentcommunication_way3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bitcode.a05_02_2026_fragmentcommunication_way3.databinding.FragmentFirstBinding
import com.bitcode.a05_02_2026_fragmentcommunication_way3.databinding.FragmentSecondBinding

class FragmentSecond : Fragment() {

    private lateinit var fragmentSecondBinding: FragmentSecondBinding

//    var text1: String = ""
//        set(value) {
//            field = value
//            fragmentSecondBinding.edtCity.setText(value)
//        }

    interface OnCitySetListener {
        fun onCitySet(city: String)
    }

    lateinit var onCitySetListener: OnCitySetListener

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        fragmentSecondBinding = FragmentSecondBinding.inflate(inflater)

        fragmentSecondBinding.btnBack.setOnClickListener {

            onCitySetListener.onCitySet(fragmentSecondBinding.edtCity.text.toString())
        }

        return fragmentSecondBinding.root
    }
}