package com.example.androidtabswithstateretentionandsensors

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.fragment.app.Fragment

class SettingFragment : Fragment(R.layout.fragment_setting) {

    private val themes = listOf("Blue", "Light", "Dark")

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etUsername = view.findViewById<EditText>(R.id.etUsername)
        val spTheme = view.findViewById<Spinner>(R.id.spTheme)
        val seekFont = view.findViewById<SeekBar>(R.id.seekFont)
        val tvFontLabel = view.findViewById<TextView>(R.id.tvFontLabel)
        val btnSave = view.findViewById<Button>(R.id.btnSave)

        // Setup Spinner
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, themes)
        spTheme.adapter = adapter

        // Setup SeekBar
        seekFont.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                val size = if (progress < 12) 12 else progress
                tvFontLabel.text = "Font Size: $size"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // Load existing prefs
        loadPrefsToForm(etUsername, spTheme, seekFont, tvFontLabel)

        // Save Button Logic
        btnSave.setOnClickListener {
            val username = etUsername.text.toString().trim().ifEmpty { "Guest" }
            val theme = spTheme.selectedItem.toString()
            val size = if (seekFont.progress < 12) 12 else seekFont.progress

            val sp = requireActivity().getSharedPreferences(Prefs.FILE_NAME, Context.MODE_PRIVATE)
            sp.edit()
                .putString(Prefs.KEY_USERNAME, username)
                .putString(Prefs.KEY_THEME, theme)
                .putInt(Prefs.KEY_FONT_SIZE, size)
                .apply()

            Toast.makeText(requireContext(), "Saved!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadPrefsToForm(etUser: EditText, spTheme: Spinner, seek: SeekBar, tvLabel: TextView) {
        val sp = requireActivity().getSharedPreferences(Prefs.FILE_NAME, Context.MODE_PRIVATE)

        val username = sp.getString(Prefs.KEY_USERNAME, "")
        val theme = sp.getString(Prefs.KEY_THEME, "Blue")
        val fontSize = sp.getInt(Prefs.KEY_FONT_SIZE, 18)

        etUser.setText(username)
        spTheme.setSelection(themes.indexOf(theme).coerceAtLeast(0))
        seek.progress = fontSize
        tvLabel.text = "Font Size: $fontSize"
    }
}