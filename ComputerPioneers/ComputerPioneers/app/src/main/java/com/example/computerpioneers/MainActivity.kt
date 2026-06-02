package com.example.computerpioneers

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.computerpioneers.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var isSyncing = false

    private val pioneers = listOf(
        Pioneer("Ada Lovelace", "1815–1852", "Primeira programadora da história", "♀"),
        Pioneer("Alan Turing", "1912–1954", "Pai da computação moderna", "♂"),
        Pioneer("Grace Hopper", "1906–1992", "Criadora do primeiro compilador", "♀"),
        Pioneer("Charles Babbage", "1791–1871", "Inventor do computador mecânico", "♂"),
        Pioneer("Katherine Johnson", "1918–2020", "Matemática da NASA / Apollo 11", "♀"),
        Pioneer("Dennis Ritchie", "1941–2011", "Criador da linguagem C e Unix", "♂"),
        Pioneer("Hedy Lamarr", "1914–2000", "Inventora do Wi-Fi e Bluetooth", "♀"),
        Pioneer("Linus Torvalds", "1969–", "Criador do kernel Linux", "♂"),
        Pioneer("Margaret Hamilton", "1936–", "Software do Apollo 11", "♀"),
        Pioneer("John von Neumann", "1903–1957", "Arquitetura de computadores", "♂"),
        Pioneer("Radia Perlman", "1951–", "Mãe da internet (STP)", "♀"),
        Pioneer("Tim Berners-Lee", "1955–", "Inventor da World Wide Web", "♂")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupTextSync()
    }

    private fun setupRecyclerView() {
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = PioneerAdapter(pioneers)
        }
    }

    private fun setupTextSync() {
        binding.editTextNormal.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                if (!isSyncing) {
                    isSyncing = true
                    binding.editTextOutlined.setText(s?.toString() ?: "")
                    binding.editTextOutlined.setSelection(binding.editTextOutlined.text?.length ?: 0)
                    isSyncing = false
                }
            }
        })

        binding.editTextOutlined.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                if (!isSyncing) {
                    isSyncing = true
                    binding.editTextNormal.setText(s?.toString() ?: "")
                    binding.editTextNormal.setSelection(binding.editTextNormal.text?.length ?: 0)
                    isSyncing = false
                }
            }
        })
    }
}
