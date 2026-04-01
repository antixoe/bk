package com.example.bimbingankonseling

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SessionAdapter(
    private val sessions: MutableList<CounselingSession>,
    private val onEdit: (CounselingSession) -> Unit,
    private val onDelete: (CounselingSession) -> Unit
) : RecyclerView.Adapter<SessionAdapter.SessionViewHolder>() {

    class SessionViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvStudentName: TextView = view.findViewById(R.id.tvStudentName)
        val tvTopic: TextView = view.findViewById(R.id.tvTopic)
        val tvDate: TextView = view.findViewById(R.id.tvDate)
        val btnEdit: ImageButton = view.findViewById(R.id.btnEdit)
        val btnDelete: ImageButton = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SessionViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_session, parent, false)
        return SessionViewHolder(view)
    }

    override fun onBindViewHolder(holder: SessionViewHolder, position: Int) {
        val session = sessions[position]
        holder.tvStudentName.text = session.studentName
        holder.tvTopic.text = session.topic
        holder.tvDate.text = session.date

        holder.btnEdit.setOnClickListener { onEdit(session) }
        holder.btnDelete.setOnClickListener { onDelete(session) }
    }

    override fun getItemCount(): Int = sessions.size

    fun updateData(newSessions: List<CounselingSession>) {
        sessions.clear()
        sessions.addAll(newSessions)
        notifyDataSetChanged()
    }
}