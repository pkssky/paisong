package com.example.deliveryrecord

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: OrderAdapter
    private lateinit var etName: TextInputEditText
    private lateinit var etAddress: TextInputEditText
    private lateinit var btnAddOrder: MaterialButton
    private lateinit var swipeRefresh: SwipeRefreshLayout

    private lateinit var orderRepository: OrderRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        orderRepository = OrderRepository(this)
        initViews()
        setupRecyclerView()
        setupClickListeners()
        loadOrders()
    }

    private fun initViews() {
        recyclerView = findViewById(R.id.recyclerView)
        etName = findViewById(R.id.etName)
        etAddress = findViewById(R.id.etAddress)
        btnAddOrder = findViewById(R.id.btnAddOrder)
        swipeRefresh = findViewById(R.id.swipeRefresh)
    }

    private fun setupRecyclerView() {
        adapter = OrderAdapter { order ->
            order.delivered = true
            order.deliveredTime = System.currentTimeMillis()
            orderRepository.saveOrders(orderRepository.orders)
            loadOrders()
            Toast.makeText(this, "已标记为已派送", Toast.LENGTH_SHORT).show()
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.addItemDecoration(DividerItemDecoration(this, DividerItemDecoration.VERTICAL))
        recyclerView.adapter = adapter
    }

    private fun setupClickListeners() {
        btnAddOrder.setOnClickListener {
            val name = etName.text?.toString()?.trim()
            val address = etAddress.text?.toString()?.trim()

            if (name.isEmpty() || address.isEmpty()) {
                Toast.makeText(this, "请填写完整信息", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val order = Order(
                id = "order_${System.currentTimeMillis()}_${Math.random().toString().takeLast(9)}",
                name = name,
                address = address,
                time = System.currentTimeMillis(),
                delivered = false
            )

            orderRepository.orders.add(order)
            orderRepository.saveOrders(orderRepository.orders)

            etName.text?.clear()
            etAddress.text?.clear()

            loadOrders()
            Toast.makeText(this, "添加成功", Toast.LENGTH_SHORT).show()
        }

        swipeRefresh.setOnRefreshListener {
            loadOrders()
            swipeRefresh.isRefreshing = false
        }
    }

    private fun loadOrders() {
        val orders = orderRepository.orders.reversed()
        adapter.submitList(orders)
    }
}
