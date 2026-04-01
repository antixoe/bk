package com.example.bimbingankonseling

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.util.UUID

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: SessionAdapter
    private val sessions = mutableListOf<CounselingSession>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()

        findViewById<FloatingActionButton>(R.id.fabAdd).setOnClickListener {
            showSessionDialog(null)
        }

        // Add dummy data
        sessions.add(CounselingSession(UUID.randomUUID().toString(), "Budi Santoso", "Masalah Belajar", "20 Mei 2024"))
        adapter.notifyDataSetChanged()
    }

    private fun setupRecyclerView() {
        val rvSessions = findViewById<RecyclerView>(R.id.rvSessions)
        adapter = SessionAdapter(sessions, 
            onEdit = { session -> showSessionDialog(session) },
            onDelete = { session -> 
                sessions.remove(session)
                adapter.notifyDataSetChanged()
            }
        )
        rvSessions.layoutManager = LinearLayoutManager(this)
        rvSessions.adapter = adapter
    }

    private fun showSessionDialog(session: CounselingSession?) {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_session, null)
        val etName = dialogView.findViewById<EditText>(R.id.etStudentName)
        val etTopic = dialogView.findViewById<EditText>(R.id.etTopic)
        val etDate = dialogView.findViewById<EditText>(R.id.etDate)

        session?.let {
            etName.setText(it.studentName)
            etTopic.setText(it.topic)
            etDate.setText(it.date)
        }

        AlertDialog.Builder(this)
            .setView(dialogView)
            .setPositiveButton(if (session == null) "Tambah" else "Update") { _, _ ->
                val name = etName.text.toString()
                val topic = etTopic.text.toString()
                val date = etDate.text.toString()

                if (session == null) {
                    // Create
                    sessions.add(CounselingSession(UUID.randomUUID().toString(), name, topic, date))
                } else {
                    // Update
                    val index = sessions.indexOf(session)
                    if (index != -1) {
                        sessions[index] = session.copy(studentName = name, topic = topic, date = date)
                    }
                }
                adapter.notifyDataSetChanged()
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}