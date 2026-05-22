package com.cellphone.eix_it.screens.history

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.cellphone.eix_it.R
import com.cellphone.eix_it.data.ItemModel

class HistoryAdapter(private val context: Context, private val items: MutableList<ItemModel>) : BaseAdapter() {

    override fun getCount() = items.size
    override fun getItem(position: Int) = items[position]
    override fun getItemId(position: Int) = items[position].id.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.list_item_history, parent, false)
        val item = items[position]

        view.findViewById<TextView>(R.id.tvHistoryTaskName).text = item.name
        view.findViewById<TextView>(R.id.tvHistoryDate).text = item.description

        return view
    }

    fun removeItem(position: Int) {
        items.removeAt(position)
        notifyDataSetChanged()
    }
}