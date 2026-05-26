package com.example.klinqtask.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.klinqtask.R

class ThumbnailAdapter(
    private val images: List<String>,
    private val onClick: (Int) -> Unit
) : RecyclerView.Adapter<ThumbnailAdapter.ThumbViewHolder>() {

    inner class ThumbViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val image = view.findViewById<ImageView>(R.id.imgThumb)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ThumbViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_thumbnail, parent, false)

        return ThumbViewHolder(view)
    }

    override fun getItemCount(): Int = images.size

    override fun onBindViewHolder(
        holder: ThumbViewHolder,
        position: Int
    ) {

        Glide.with(holder.itemView.context)
            .load(images[position])
            .centerCrop()
            .into(holder.image)

        holder.itemView.setOnClickListener {
            onClick(position)
        }
    }
}