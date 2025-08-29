package com.example.myapplication

import android.app.Activity
import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.appcompat.widget.AppCompatButton
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.UiActivities.LogInPage

class PinKeyBoardView : FrameLayout {

    var c:Context?=null
    var recyclerView:RecyclerView?=null
    var passwordView:PasswordView?=null
    var textBuilder:StringBuilder?= StringBuilder()
    private var activity:Activity?=null
    private lateinit var keyPadAdapter:KeyPadAdapter

    var NUM_COLS = 3

    var NUM_ARRAY:MutableList<String> = mutableListOf("1","2","3","4","5","6","7","8","9"
        ,"x","0","")

    private constructor(c: Context) : super(c) {


    }

    constructor(c: Context, a: AttributeSet) : super(c,a) {

        this.c = c

        init()



    }

    constructor(c: Context, a: AttributeSet, defStyle:Int) : super(c,a,defStyle) {

        this.c = c

        init()

    }

    private fun init() {

        val view = LayoutInflater.from(c)
            .inflate(R.layout.custom_keyboard_pinview,this,true)

        passwordView = view.findViewById(R.id.pass_view)
        recyclerView = view.findViewById(R.id.keyboard_recycler)
        recyclerView!!.layoutManager = GridLayoutManager(c,NUM_COLS)

        keyPadAdapter = KeyPadAdapter()

        recyclerView!!.adapter = keyPadAdapter





    }

    private inner class KeyPadAdapter : RecyclerView.Adapter<KeyPadAdapter.ViewHolder>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

            if (viewType == 0) {

                return ViewHolder(LayoutInflater.from(parent.context)
                    .inflate(R.layout.single_item_number,parent,false))

            } else {

                return ViewHolder(LayoutInflater.from(parent.context)
                    .inflate(R.layout.single_item_no_number,parent,false))


            }

        }

        override fun getItemCount(): Int {

            return NUM_ARRAY.size
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {

            val num = NUM_ARRAY.get(position)

            holder.numButton.setText(num)

            holder.numButton.setOnClickListener {

                if (holder.numButton.text.toString().equals("x")) {

                    if (textBuilder!!.isNotBlank()) {

                        textBuilder!!.deleteCharAt(textBuilder!!.length-1)
                        passwordView!!.setText(textBuilder)

                    }

                } else if (holder.numButton.text.toString().equals("Reset")) {


                    (activity as LogInPage).ResetPinApiRequest((c?.applicationContext as WishKey).sapid)



                } else {

                    if (textBuilder!!.length<4) {

                        textBuilder!!.append(holder.numButton.text.toString())
                        passwordView!!.setText(textBuilder)

                    }




                }

            }
        }

        override fun getItemViewType(position: Int): Int {

            if (NUM_ARRAY.get(position).equals("")) {

                return 1


            } else {

                return 0

            }
        }

        override fun getItemId(position: Int): Long {

            return position.toLong()
        }


        inner class ViewHolder(v: View): RecyclerView.ViewHolder(v) {

            var numButton:AppCompatButton = v.findViewById(R.id.number)

        }

    }

    fun getOTP():String {

        return textBuilder.toString()
    }

    fun refreshData(activity:Activity) {

        NUM_ARRAY.set(NUM_ARRAY.size-1,"Reset")
        keyPadAdapter.notifyDataSetChanged()

//        keyPadAdapter.notifyItemChanged(NUM_ARRAY.size-1)
        this.activity = activity

    }
}