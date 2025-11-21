package com.example.quizapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.quizapp.databinding.ItemSubjectBinding

class SubjectAdapter (private val subjects: List<String>, private val listener: OnSubjectClickListener): RecyclerView.Adapter<SubjectAdapter.SubjectViewHolder>(){

    interface OnSubjectClickListener{
        fun onSubjectClick(subject: String)
    }

    inner class SubjectViewHolder(val binding: ItemSubjectBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SubjectViewHolder {
        val binding = ItemSubjectBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SubjectViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SubjectViewHolder, position: Int) {
        val subject = subjects[position]
        holder.binding.tvSubjectName.text = subject
        holder.binding.btnStartQuiz.setOnClickListener{
            listener.onSubjectClick(subject)
        }
    }

    override fun getItemCount(): Int {
        return subjects.size
    }
}
