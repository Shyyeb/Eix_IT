package com.cellphone.eix_it.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.cellphone.eix_it.R
import com.cellphone.eix_it.data.ItemModel

class CustomAdapter(private val context: Context, private val items: MutableList<ItemModel>) : BaseAdapter() {

    override fun getCount() = items.size
    override fun getItem(position: Int) = items[position]
    override fun getItemId(position: Int) = items[position].id.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.list_item_custom, parent, false)
        val item = items[position]

        view.findViewById<TextView>(R.id.tvItemName).text = item.name
        view.findViewById<TextView>(R.id.tvItemDescription).text = item.description

        return view
    }

    fun addItem(item: ItemModel) {
        items.add(item)
        notifyDataSetChanged()
    }

    fun removeItem(position: Int) {
        items.removeAt(position)
        notifyDataSetChanged()
    }
}