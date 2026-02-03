
package com.example.examen

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class ActivitatAdapter(private var lista: List<Tasca>) :
    RecyclerView.Adapter<ActivitatAdapter.ActivitatViewHolder>() {

    class ActivitatViewHolder(view: View) : RecyclerView.ViewHolder(view) {

    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ActivitatViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)


        return ActivitatViewHolder(layoutInflater.inflate(R.layout.item_tasca, parent, false))
    }

    override fun onBindViewHolder(holder: ActivitatViewHolder, position: Int) {
        val item = lista[position]

    }

    override fun getItemCount(): Int = lista.size

}


