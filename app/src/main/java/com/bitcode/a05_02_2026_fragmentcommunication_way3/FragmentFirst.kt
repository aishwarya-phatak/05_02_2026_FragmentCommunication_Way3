package com.bitcode.a05_02_2026_fragmentcommunication_way3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bitcode.a05_02_2026_fragmentcommunication_way3.databinding.FragmentFirstBinding

class FragmentFirst : Fragment() {

    private lateinit var fragmentFirstBinding: FragmentFirstBinding

//    var text : String = ""
//        set(value) {
//            field = value
//            fragmentFirstBinding.edtName.setText(value)
//        }

    interface OnNameSetListener {
        fun onNameSet(name: String)
    }

    lateinit var onNameSetListener: OnNameSetListener

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        fragmentFirstBinding = FragmentFirstBinding.inflate(inflater)

        fragmentFirstBinding.btnNext.setOnClickListener {
            //way 3
            onNameSetListener.onNameSet(fragmentFirstBinding.edtName.text.toString())
        }

        return fragmentFirstBinding.root
    }
}