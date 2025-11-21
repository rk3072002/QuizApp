package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quizapp.databinding.ActivityQuizBinding
import com.example.quizapp.room_db.Question

class QuizActivity : AppCompatActivity() {

    private lateinit var binding: ActivityQuizBinding
    private lateinit var subject: String
    private var score = 0
    private var index = 0

    private val questions = mapOf(
        "Math" to listOf(
            Question("2 + 2 = ?", listOf("3", "4", "5", "Non Of The Above"), "4"),
            Question("5 * 3 = ?", listOf("8", "15", "10", "Non Of The Above"), "15")
        ),
        "Science" to listOf(
            Question("H2O is known as?", listOf("Oxygen", "Water", "Hydrogen", "Non Of The Above"), "Water"),
            Question("Planet nearest to Sun?", listOf("Mars", "Mercury", "Earth", "Non Of The Above"), "Mercury")
        ),
        "GK" to listOf(
            Question("National Animal of India?", listOf("Tiger", "Lion", "Elephant", "All Of The Above"), "Tiger"),
            Question("Capital of India?", listOf("Delhi", "Mumbai", "Kolkata", "Non Of The Above"), "Delhi")
        ),
        "CS" to listOf(
            Question("who is kotlin founder?", listOf("jetBrains", "JameGosling", "jorden", "Both Of The Above"), "jetBrains")
        )
    )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.quizLayout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)

        subject = intent.getStringExtra("subject") ?: "Quiz"
        loadQuestion()

        binding.btnNext.setOnClickListener{
            val selectedOption = when{
                binding.option1.isChecked -> binding.option1.text.toString()
                binding.option2.isChecked -> binding.option2.text.toString()
                binding.option3.isChecked -> binding.option3.text.toString()
                binding.option4.isChecked -> binding.option4.text.toString()
                else -> ""
            }

            if (selectedOption.isEmpty()){
                Toast.makeText(this@QuizActivity, "Please select an option", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (selectedOption == currentQuestion().correctAnswer) score++
            index++

            if (index < questions[subject]!!.size){
                loadQuestion()
            }else{
                val intent = Intent(this, ResultActivity::class.java)
                intent.putExtra("score", score)
                intent.putExtra("subject", subject)
                startActivity(intent)
                finish()
            }
        }

    }

    private fun currentQuestion() = questions[subject]!![index]


    private fun loadQuestion() {
        val question = currentQuestion()
        binding.tvQuestion.text = question.question
        binding.option1.text = question.options[0]
        binding.option2.text = question.options[1]
        binding.option3.text = question.options[2]
        binding.option4.text = question.options[3]
        binding.radioGroup.clearCheck()
    }
}
