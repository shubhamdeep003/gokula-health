package com.example.gokulahealth

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CattleAdapter(
    private val cattleList: List<String>
) : RecyclerView.Adapter<CattleAdapter.CattleViewHolder>() {

    class CattleViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val tvCowData: TextView =
            itemView.findViewById(R.id.tvCowData)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CattleViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cattle, parent, false)

        return CattleViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: CattleViewHolder,
        position: Int
    ) {

        holder.tvCowData.text = cattleList[position]

    }

    override fun getItemCount(): Int {

        return cattleList.size

    }
}