package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quizapp.room_db.AppDatabase
import com.example.quizapp.room_db.User
import com.example.quizapp.room_db.UserDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LoginActivity : AppCompatActivity() {
    private lateinit var editName: EditText
    private lateinit var editEmail: EditText
    private lateinit var editPassword: EditText
    private lateinit var btnLogin: AppCompatButton

    private lateinit var db: AppDatabase
    private lateinit var userDao: UserDao
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        editName = findViewById(R.id.editName)
        editEmail = findViewById(R.id.editEmail)
        editPassword = findViewById(R.id.editPassword)
        btnLogin = findViewById(R.id.btnLogin)

        db = AppDatabase.getDatabase(this)
        userDao = db.userDao()

        btnLogin.setOnClickListener {
            val name = editName.text.toString().trim()
            val email = editEmail.text.toString().trim()
            val password = editPassword.text.toString().trim()

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this@LoginActivity, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            GlobalScope.launch(Dispatchers.IO) {
                val existingUser = userDao.getUserByEmail(email)
                if (existingUser != null) {
                    withContext(Dispatchers.Main) {
                        saveUsername(existingUser.name)
                        goToMain(existingUser.name)
                    }
                } else {
                    val newUser = User(name = name, email = email, password = password)
                    userDao.insertUser(newUser)
                    withContext(Dispatchers.Main) {
                        Toast.makeText(
                            this@LoginActivity,
                            "User Login Successfully",
                            Toast.LENGTH_SHORT
                        ).show()
                        saveUsername(name)
                        goToMain(name)
                    }
                }
            }
        }

    }


    private fun goToMain(username: String) {
            val intent = Intent(this@LoginActivity, MainActivity::class.java)
            intent.putExtra("username", username)
            startActivity(intent)
            finish()
        }
    private fun saveUsername(name: String) {
        val sharedPref = getSharedPreferences("UserPref", MODE_PRIVATE)
        sharedPref.edit().putString("username", name).apply()
    }
    }
