package com.example.gokulahealth

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class VaccinationAdapter(
    private var vaccinationList: MutableList<VaccinationEntity>,
    private val dao: VaccinationDao
) : RecyclerView.Adapter<VaccinationAdapter.VaccinationViewHolder>() {

    class VaccinationViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val tvCowName: TextView =
            itemView.findViewById(R.id.tvCowName)

        val tvVaccineName: TextView =
            itemView.findViewById(R.id.tvVaccineName)

        val tvVaccinationDate: TextView =
            itemView.findViewById(R.id.tvVaccinationDate)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): VaccinationViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_vaccination,
                parent,
                false
            )

        return VaccinationViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: VaccinationViewHolder,
        position: Int
    ) {

        val vaccination =
            vaccinationList[position]

        holder.tvCowName.text =
            "Cow: ${vaccination.cowName}"

        holder.tvVaccineName.text =
            "Vaccine: ${vaccination.vaccineName}"

        holder.tvVaccinationDate.text =
            "Date: ${vaccination.vaccinationDate}"

        // DELETE ON CLICK
        holder.itemView.setOnLongClickListener {

            CoroutineScope(Dispatchers.IO).launch {

                dao.deleteVaccination(vaccination)
            }

            vaccinationList.removeAt(position)

            notifyItemRemoved(position)

            true
        }
    }

    override fun getItemCount(): Int {
        return vaccinationList.size
    }

    // UPDATE DATA FUNCTION
    fun updateData(newList: MutableList<VaccinationEntity>) {

        vaccinationList.clear()

        vaccinationList.addAll(newList)

        notifyDataSetChanged()
    }
}