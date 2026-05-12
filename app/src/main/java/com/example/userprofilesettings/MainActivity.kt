package com.example.userprofilesettings

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var etName: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etAge: TextInputEditText
    private lateinit var etBiography: TextInputEditText
    private lateinit var rgFavouriteColour: RadioGroup
    private lateinit var btnSave: Button

    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        sharedPreferences = getSharedPreferences("UserProfilePrefs", Context.MODE_PRIVATE)

        initViews()
        loadProfile()

        btnSave.setOnClickListener {
            saveProfile()
        }
    }

    private fun initViews() {
        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etAge = findViewById(R.id.etAge)
        etBiography = findViewById(R.id.etBiography)
        rgFavouriteColour = findViewById(R.id.rgFavouriteColour)
        btnSave = findViewById(R.id.btnSave)
    }

    private fun loadProfile() {
        etName.setText(sharedPreferences.getString("name", ""))
        etEmail.setText(sharedPreferences.getString("email", ""))
        etAge.setText(sharedPreferences.getString("age", ""))
        etBiography.setText(sharedPreferences.getString("biography", ""))

        val savedColourId = sharedPreferences.getInt("favourite_colour_id", -1)
        if (savedColourId != -1) {
            rgFavouriteColour.check(savedColourId)
        }
    }

    private fun saveProfile() {
        val name = etName.text.toString()
        val email = etEmail.text.toString()
        val age = etAge.text.toString()
        val biography = etBiography.text.toString()
        val selectedColourId = rgFavouriteColour.checkedRadioButtonId

        with(sharedPreferences.edit()) {
            putString("name", name)
            putString("email", email)
            putString("age", age)
            putString("biography", biography)
            putInt("favourite_colour_id", selectedColourId)
            apply()
        }

        Toast.makeText(this, "Profile Saved Successfully!", Toast.LENGTH_SHORT).show()
    }
}