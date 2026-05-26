package com.example.klinqtask.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.klinqtask.R
import com.example.klinqtask.data.model.Attribute

class ColorAdapter(
    private val list: List<Attribute>,
    private val onClick: (Attribute) -> Unit
) : RecyclerView.Adapter<ColorAdapter.ColorViewHolder>() {

    inner class ColorViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val image = view.findViewById<ImageView>(R.id.imageColor)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ColorViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_color, parent, false)

        return ColorViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(
        holder: ColorViewHolder,
        position: Int
    ) {

        val item = list[position]

        Glide.with(holder.itemView.context)
            .load(item.swatch_url)
            .circleCrop()
            .into(holder.image)

        holder.itemView.setOnClickListener {
            onClick(item)
        }
    }
}