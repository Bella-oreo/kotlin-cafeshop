package com.example.cafeshop.ui.orderpage

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.cafeshop.R
import com.example.cafeshop.ui.theme.CoffeeBrown
import com.example.cafeshop.ui.theme.LatteBeige
import com.google.firebase.database.FirebaseDatabase

data class OrderItemUi(
    val name: String,
    val price: Double,
    var quantity: Int,
    val imageRes: Int? = null
)

data class FirebaseOrderItem(
    val name: String = "",
    val price: Double = 0.0,
    val qty: Int = 0
)

data class FirebaseOrder(
    val customerName: String = "",
    val totalPrice: Double = 0.0,
    val status: String = "pending",
    val timestamp: Long = 0L,
    val items: List<FirebaseOrderItem> = emptyList()
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderScreen(navController: NavController, isPreview: Boolean = false) {
    val context = LocalContext.current
    var expanded by remember { mutableStateOf(false) }

    var orderItems by remember {
        mutableStateOf(
            listOf(
                OrderItemUi("Cappuccino", 350.0, 2, R.drawable.cappuchino),
                OrderItemUi("Croissant", 200.0, 1, R.drawable.croissant)
            )
        )
    }

    val totalPrice = orderItems.sumOf { it.price * it.quantity }

    // only use Firebase at runtime, not preview
    val ordersRef = if (!isPreview) FirebaseDatabase.getInstance().getReference("orders") else null

    fun buildFirebaseOrder(customerName: String): FirebaseOrder {
        val items = orderItems.map { FirebaseOrderItem(it.name, it.price, it.quantity) }
        return FirebaseOrder(
            customerName = customerName,
            totalPrice = totalPrice,
            status = "pending",
            timestamp = System.currentTimeMillis(),
            items = items
        )
    }

    fun placeOrder(customerName: String) {
        if (isPreview) return // skip in preview
        val firebaseOrder = buildFirebaseOrder(customerName)
        val newOrderRef = ordersRef!!.push()
        newOrderRef.setValue(firebaseOrder)
            .addOnSuccessListener {
                Toast.makeText(context, "Order placed — thank you!", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener { ex ->
                Toast.makeText(context, "Failed: ${ex.message}", Toast.LENGTH_LONG).show()
            }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Orders", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { if (!isPreview) navController.popBackStack() }) {
                        Icon(imageVector = Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = { expanded = true }) {
                        Icon(imageVector = Icons.Filled.Menu, contentDescription = "Menu", tint = Color.White)
                    }
                    DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                        DropdownMenuItem(text = { Text("Dashboard") }, onClick = {
                            expanded = false
                            if (!isPreview) navController.navigate("dashboard")
                        })
                        DropdownMenuItem(text = { Text("Menu") }, onClick = {
                            expanded = false
                            if (!isPreview) navController.navigate("menu")
                        })
                        DropdownMenuItem(text = { Text("Delivery") }, onClick = {
                            expanded = false
                            if (!isPreview) navController.navigate("delivery")
                        })
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = CoffeeBrown
                )
            )
        },
        containerColor = LatteBeige
    ) { innerPadding ->
        OrderContent(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            orderItems = orderItems,
            onQuantityChange = { itemName, newQty ->
                orderItems = orderItems.map {
                    if (it.name == itemName) it.copy(quantity = newQty) else it
                }
            },
            totalPrice = totalPrice,
            onPlaceOrder = { customerName ->
                if (customerName.isBlank()) {
                    Toast.makeText(context, "Enter your name", Toast.LENGTH_SHORT).show()
                } else {
                    placeOrder(customerName)
                }
            }
        )
    }
}

@Composable
fun OrderContent(
    modifier: Modifier = Modifier,
    orderItems: List<OrderItemUi>,
    onQuantityChange: (String, Int) -> Unit,
    totalPrice: Double,
    onPlaceOrder: (String) -> Unit
) {
    var customerName by remember { mutableStateOf("") }

    Column(modifier = modifier.background(LatteBeige).padding(16.dp)) {
        LazyColumn(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(orderItems) { item ->
                OrderItemCard(orderItem = item) { newQty ->
                    onQuantityChange(item.name, newQty)
                }
            }
        }

        Divider(color = Color(0xFFBCAAA4), thickness = 1.dp, modifier = Modifier.padding(vertical = 12.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Total:", fontWeight = FontWeight.SemiBold, fontSize = 20.sp, color = CoffeeBrown)
            Text("Ksh ${"%,.0f".format(totalPrice)}", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = CoffeeBrown)
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = customerName,
            onValueChange = { customerName = it },
            label = { Text("Your name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { onPlaceOrder(customerName.trim()) },
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = CoffeeBrown),
            modifier = Modifier.fillMaxWidth().height(55.dp)
        ) {
            Text("Place Order", color = Color.White, fontSize = 18.sp)
        }
    }
}

@Composable
fun OrderItemCard(orderItem: OrderItemUi, onQuantityChange: (Int) -> Unit) {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val imagePainter = orderItem.imageRes?.let { painterResource(id = it) }
            if (imagePainter != null) {
                Image(
                    painter = imagePainter,
                    contentDescription = orderItem.name,
                    modifier = Modifier.size(70.dp).clip(RoundedCornerShape(10.dp))
                )
            } else {
                Box(modifier = Modifier.size(70.dp).background(Color.LightGray))
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(orderItem.name, fontWeight = FontWeight.Bold, color = CoffeeBrown, fontSize = 18.sp)
                Text("Ksh ${orderItem.price}", color = Color.Gray, fontSize = 14.sp)
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { if (orderItem.quantity > 1) onQuantityChange(orderItem.quantity - 1) }) {
                    Icon(
                        painter = painterResource(id = android.R.drawable.ic_media_previous),
                        contentDescription = "Decrease",
                        tint = CoffeeBrown
                    )
                }
                Text("${orderItem.quantity}", fontWeight = FontWeight.SemiBold, color = CoffeeBrown, modifier = Modifier.padding(horizontal = 4.dp))
                IconButton(onClick = { onQuantityChange(orderItem.quantity + 1) }) {
                    Icon(
                        painter = painterResource(id = android.R.drawable.ic_input_add),
                        contentDescription = "Increase",
                        tint = CoffeeBrown
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OrderScreenPreview() {
    val navController = rememberNavController()
    OrderScreen(navController = navController, isPreview = true)
}
