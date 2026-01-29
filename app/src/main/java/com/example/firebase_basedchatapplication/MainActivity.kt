package com.example.firebase_basedchatapplication

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.firebase_basedchatapplication.databinding.ActivityMainBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore
    private lateinit var messageAdapter: MessageAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()

        // Check if user is logged in
        if (auth.currentUser == null) {
            navigateToLogin()
            return
        }

        setupRecyclerView()
        setupListeners()
        loadMessages()
        updateUserInfo()
    }

    private fun setupRecyclerView() {
        messageAdapter = MessageAdapter()
        binding.rvMessages.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = messageAdapter
        }
    }

    private fun setupListeners() {
        binding.btnSend.setOnClickListener {
            val messageText = binding.etMessage.text?.toString()?.trim() ?: ""
            if (messageText.isNotEmpty()) {
                sendMessage(messageText)
            } else {
                Toast.makeText(this, "Please enter a message", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnLogout.setOnClickListener {
            logout()
        }
    }

    private fun updateUserInfo() {
        val user = auth.currentUser
        val displayText = if (user?.isAnonymous == true) {
            "Guest User"
        } else {
            user?.email?.substringBefore("@") ?: "User"
        }
        binding.tvUserInfo.text = displayText
    }

    private fun sendMessage(text: String) {
        val user = auth.currentUser ?: return
        
        val senderName = if (user.isAnonymous) {
            "Anonymous"
        } else {
            user.email?.substringBefore("@") ?: "User"
        }

        val message = hashMapOf(
            "text" to text,
            "senderEmail" to (user.email ?: "anonymous"),
            "senderName" to senderName,
            "timestamp" to System.currentTimeMillis()
        )

        binding.btnSend.isEnabled = false
        firestore.collection("messages")
            .add(message)
            .addOnSuccessListener {
                binding.etMessage.text?.clear()
                binding.btnSend.isEnabled = true
                binding.rvMessages.smoothScrollToPosition(messageAdapter.itemCount)
            }
            .addOnFailureListener { e ->
                binding.btnSend.isEnabled = true
                Toast.makeText(this, "Failed to send message: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }

    private fun loadMessages() {
        firestore.collection("messages")
            .orderBy("timestamp", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshots, error ->
                if (error != null) {
                    Toast.makeText(this, "Error loading messages: ${error.message}", Toast.LENGTH_SHORT).show()
                    return@addSnapshotListener
                }

                val messages = snapshots?.documents?.mapNotNull { doc ->
                    Message(
                        text = doc.getString("text") ?: "",
                        senderEmail = doc.getString("senderEmail") ?: "",
                        senderName = doc.getString("senderName") ?: "",
                        timestamp = doc.getLong("timestamp") ?: 0,
                        messageId = doc.id
                    )
                } ?: emptyList()

                messageAdapter.setMessages(messages)
                if (messages.isNotEmpty()) {
                    binding.rvMessages.smoothScrollToPosition(messages.size - 1)
                }
            }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_logout -> {
                logout()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun logout() {
        auth.signOut()
        navigateToLogin()
    }

    private fun navigateToLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}