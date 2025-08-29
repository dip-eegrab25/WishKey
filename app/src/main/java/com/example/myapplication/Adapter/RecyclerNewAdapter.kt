package com.example.myapplication.Adapter

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.eegrab.mqtttest.*

import com.example.myapplication.R
import com.example.myapplication.UiActivities.CellClickListener
import com.example.myapplication.WishKey

import com.example.myapplication.databinding.ItemLayoutBinding

class RecyclerNewAdapter(private val c:Context,
    private val cellClickListener: CellClickListener
): RecyclerView.Adapter<RecyclerNewAdapter.ViewHolder>() {

    private val TAG = RecyclerNewAdapter::class.java.name

    val unusedKeys:MutableSet<String> = mutableSetOf()

    init {

        c
            .getSharedPreferences("Info",Context.MODE_PRIVATE)
            .getStringSet("unusualKeys",null)?.let { unusedKeys?.addAll(it) }


    }

    private var no = arrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)


//    private var no = arrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10,11,12,13,14,15,16,17,18,19,20,21
//        ,22,23,24,25,26,27,28,29,30)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // Use ViewBinding to inflate the item layout
        val binding = ItemLayoutBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerNewAdapter.ViewHolder, position: Int) {

        holder.noText.text = no[position].toString()

        if (no[position].toString() in (c.applicationContext as WishKey).mybookingListCopy) {
            if (no[position].toString() in unusedKeys) {

                holder.noText.setText("")

                holder.noText.setBackgroundResource(R.drawable.error_drawable)

            } else {

                holder.noText.setBackgroundResource(R.drawable.ic_mybooking)
                holder.noText.text = no[position].toString()

            }
        } else if (no[position].toString() in (c.applicationContext as WishKey).current_bookingsListCopy) {
            if (no[position].toString() in unusedKeys) {

                holder.noText.setText("")

                holder.noText.setBackgroundResource(R.drawable.error_drawable)

            } else {

                holder.noText.text = no[position].toString()
                holder.noText.setBackgroundResource(R.drawable.ic_booked)

            }
        } else if (no[position].toString() in (c.applicationContext as WishKey).listno) {
            if (no[position].toString() in unusedKeys) {

                holder.noText.setText("")

                holder.noText.setBackgroundResource(R.drawable.error_drawable)

            } else {

                holder.noText.text = no[position].toString()
                holder.noText.setBackgroundResource(R.drawable.ic_selected)

            }
        }



    }

    override fun getItemCount(): Int {
        return no.size
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getItemViewType(position: Int): Int {
        return position
    }



    inner class ViewHolder(val binding: ItemLayoutBinding) : RecyclerView.ViewHolder(binding.root) {
        var noText: TextView
        var card: View


        init {
            noText = itemView.findViewById(R.id.tvNo)
            card = itemView.findViewById(R.id.cardView)
            binding.tvNo.setOnClickListener {
                val itemView =binding.root
                val position: Int = adapterPosition
                Log.d(TAG, "You clicked on ${no[position]}")
                if (!(c.applicationContext as WishKey).depositRfid) {
                    keyCollectionRequest(itemView,position)
                } else {
                    keyDepositionRequest(itemView,position)
                }
            }
        }

    }

    private fun keyDepositionRequest( itemView: View,position: Int) {
        var noText: TextView = itemView.findViewById(R.id.tvNo)
        var card: View = itemView.findViewById(R.id.cardView)
        if (no[position].toString() in (c.applicationContext as WishKey).mybookingListCopy) {
            if (no[position].toString() !in (c.applicationContext as WishKey).listno) {
                (c.applicationContext as WishKey).listno.add(no[position].toString())
                noText.setBackgroundResource(R.drawable.ic_selected)
                Log.d("Main", "list is " + (c.applicationContext as WishKey).listno.toString())
                cellClickListener.onCellClickListener()
            }else {
                (c.applicationContext as WishKey).listno.remove(no[position].toString())
                noText.setBackgroundResource(R.drawable.ic_mybooking)
                Log.d("Main", "list is " + (c.applicationContext as WishKey).listno.toString())
                cellClickListener.onCellClickListener()
            }
        }
    }

    private fun keyCollectionRequest(itemView: View, position: Int) {
        var noText: TextView = itemView.findViewById(R.id.tvNo)
        var card: View = itemView.findViewById(R.id.cardView)
        if (no[position].toString() in (c.applicationContext as WishKey).mybookingListCopy) {
            Toast.makeText(itemView.context, "you have already booked this key", Toast.LENGTH_SHORT).show()
        }
        if ((c.applicationContext as WishKey).multiple_selection =="on") {
            if (no[position].toString() !in (c.applicationContext as WishKey).listno && no[position].toString() !in (c.applicationContext as WishKey).mybookingListCopy && no[position].toString() !in (c.applicationContext as WishKey).current_bookingsListCopy) {
                if(((c.applicationContext as WishKey).listno.size + 1 + (c.applicationContext as WishKey).mybookingListCopy.size) <= (c.applicationContext as WishKey).numberofselection.toInt()) {
                    checkRack(itemView,position)
                } else {
                    Log.d(TAG,"you are allowed to select only "+ (c.applicationContext as WishKey).numberofselection)
                    Toast.makeText(itemView.context,"you are allowed to select only "+ (c.applicationContext as WishKey).numberofselection, Toast.LENGTH_SHORT).show()
                }
            } else if (no[position].toString()in (c.applicationContext as WishKey).listno) {
                (c.applicationContext as WishKey).listno.remove(no[position].toString())
                noText.setBackgroundResource(R.drawable.ic_available)
                Log.d("Main", "list is " + (c.applicationContext as WishKey).listno.toString())
                cellClickListener.onCellClickListener()
            }
        } else {
            if ((c.applicationContext as WishKey).listno.size == 0) {
                (c.applicationContext as WishKey).listno.add(no[position].toString())
                noText.setBackgroundResource(R.drawable.ic_selected)
                cellClickListener.onCellClickListener()
            }else {
                if (no[position].toString() in (c.applicationContext as WishKey).listno) {
                    (c.applicationContext as WishKey).listno.remove(no[position].toString())
                    noText.setBackgroundResource(R.drawable.ic_available)
                    cellClickListener.onCellClickListener()
                }
            }
        }
    }

    private fun checkRack(itemView: View, position: Int) {
        var noText: TextView = itemView.findViewById(R.id.tvNo)
        val list: List<String> = (c.applicationContext as WishKey).rack_available.split(",").toList()
            if ((c.applicationContext as WishKey).rack_available.isBlank()) {
                (c.applicationContext as WishKey).listno.add(no[position].toString())
                noText.setBackgroundResource(R.drawable.ic_selected)
                Log.d("Main", "list is " + (c.applicationContext as WishKey).listno.toString())
                cellClickListener.onCellClickListener()  //starts timer
            }else {
                if (no[position].toString() in list) {
                    (c.applicationContext as WishKey).listno.add(no[position].toString())
                    noText.setBackgroundResource(R.drawable.ic_selected)
                    Log.d("Main", "list is " + (c.applicationContext as WishKey).listno.toString())
                    cellClickListener.onCellClickListener()  //
                }
            }
    }


}



