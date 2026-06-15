package com.example.deliveryrecord

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class OrderAdapter(
    private val onDeliverClick: (Order) -> Unit
) : ListAdapter<Order, OrderAdapter.OrderViewHolder>(OrderDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class OrderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvName: TextView = itemView.findViewById(R.id.tvName)
        private val tvAddress: TextView = itemView.findViewById(R.id.tvAddress)
        private val tvTime: TextView = itemView.findViewById(R.id.tvTime)
        private val btnDeliver: Button = itemView.findViewById(R.id.btnDeliver)

        fun bind(order: Order) {
            tvName.text = "👤 ${order.name}"
            tvAddress.text = "📍 ${order.address}"
            tvTime.text = "添加时间: ${formatTime(order.time)}"

            if (order.delivered) {
                btnDeliver.apply {
                    text = "✅ 已派送"
                    setBackgroundColor(itemView.context.getColor(android.R.color.holo_green_light))
                    setTextColor(itemView.context.getColor(android.R.color.white))
                    paintFlags = paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                    isClickable = false
                    setOnClickListener(null)
                }
            } else {
                btnDeliver.apply {
                    text = "📦 标记已派送"
                    setBackgroundColor(itemView.context.getColor(android.R.color.holo_red_light))
                    setTextColor(itemView.context.getColor(android.R.color.white))
                    paintFlags = paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
                    isClickable = true
                    setOnClickListener {
                        onDeliverClick(order)
                    }
                }
            }
        }

        private fun formatTime(timestamp: Long): String {
            val date = java.util.Date(timestamp)
            val sdf = java.text.SimpleDateFormat("yyyy-MM-dd HH:mm", java.util.Locale.CHINA)
            return sdf.format(date)
        }
    }

    class OrderDiffCallback : DiffUtil.ItemCallback<Order>() {
        override fun areItemsTheSame(oldItem: Order, newItem: Order): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Order, newItem: Order): Boolean {
            return oldItem == newItem
        }
    }
}
