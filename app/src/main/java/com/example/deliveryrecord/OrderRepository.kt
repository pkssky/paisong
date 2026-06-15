package com.example.deliveryrecord

import android.content.Context
import android.content.SharedPreferences
import org.json.JSONArray
import org.json.JSONObject

data class Order(
    val id: String,
    val name: String,
    val address: String,
    val time: Long,
    var delivered: Boolean,
    val deliveredTime: Long? = null
)

class OrderRepository(private val context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("delivery_record", Context.MODE_PRIVATE)
    var orders: MutableList<Order> = mutableListOf()
        private set

    init {
        loadOrders()
    }

    fun loadOrders() {
        try {
            val jsonStr = prefs.getString("orders_json", null)
            if (jsonStr != null && jsonStr.isNotEmpty()) {
                orders = parseJson(jsonStr)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            orders = mutableListOf()
        }
    }

    fun saveOrders(updatedOrders: MutableList<Order>) {
        try {
            val json = convertToJson(updatedOrders)
            prefs.edit().putString("orders_json", json).apply()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun parseJson(jsonStr: String): MutableList<Order> {
        val result = mutableListOf<Order>()
        val array = JSONArray(jsonStr)
        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            val order = Order(
                id = obj.getString("id"),
                name = obj.getString("name"),
                address = obj.getString("address"),
                time = obj.getLong("time"),
                delivered = obj.getBoolean("delivered")
            )
            result.add(order)
        }
        return result
    }

    private fun convertToJson(orders: MutableList<Order>): String {
        val array = JSONArray()
        for (order in orders) {
            val obj = JSONObject()
            obj.put("id", order.id)
            obj.put("name", order.name)
            obj.put("address", order.address)
            obj.put("time", order.time)
            obj.put("delivered", order.delivered)
            order.deliveredTime?.let { obj.put("deliveredTime", it) }
            array.put(obj)
        }
        return array.toString()
    }
}
