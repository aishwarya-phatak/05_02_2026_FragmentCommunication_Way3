package com.bitcode.a05_02_2026_fragmentcommunication_way3

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bitcode.a05_02_2026_fragmentcommunication_way3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var activityMainBinding: ActivityMainBinding
    private lateinit var fragmentFirst: FragmentFirst
    private lateinit var fragmentSecond: FragmentSecond

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        activityMainBinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(activityMainBinding.root)

        fragmentFirst = supportFragmentManager.findFragmentById(R.id.fragmentFirst) as FragmentFirst
        fragmentSecond =
            supportFragmentManager.findFragmentById(R.id.fragmentSecond) as FragmentSecond

        fragmentFirst.onNameSetListener = MyOnNameSetListener()
        fragmentSecond.onCitySetListener = MyOnCitySetListener()
    }


    inner class MyOnNameSetListener : FragmentFirst.OnNameSetListener {
        override fun onNameSet(name: String) {
            Toast.makeText(this@MainActivity, name, Toast.LENGTH_LONG).show()
//            fragmentSecond.text1 = name
        }

    }

    inner class MyOnCitySetListener : FragmentSecond.OnCitySetListener {
        override fun onCitySet(city: String) {
            Toast.makeText(this@MainActivity, city, Toast.LENGTH_LONG).show()
//            fragmentFirst.text = city
        }
    }
}