package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.quizapp.adapter.SubjectAdapter
import com.example.quizapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), SubjectAdapter.OnSubjectClickListener {


    private lateinit var binding: ActivityMainBinding
    private val subjectList = listOf("Math", "Science", "GK", "CS")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val sharedPref = getSharedPreferences("UserPref", MODE_PRIVATE)
        val username = sharedPref.getString("username", "User")
        binding.tvWelcome.text = "Welcome, $username!!"


        val adapter = SubjectAdapter(subjectList, this)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    override fun onSubjectClick(subject: String){
        val intent = Intent(this@MainActivity, QuizActivity::class.java)
        intent.putExtra("subject", subject)
        startActivity(intent)
    }
}