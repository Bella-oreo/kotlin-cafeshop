package com.example.cafeshop.ui.orderpage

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

data class OrderItem(
    val name: String,
    val price: Double,
    val imageRes: Int,
    var quantity: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderScreen(navController: NavController) {
    var expanded by remember { mutableStateOf(false) }

    var orderItems by remember {
        mutableStateOf(
            listOf(
                OrderItem("Cappuccino", 450.0, R.drawable.cappuchino, 1),
                OrderItem("Caramel Latte", 500.0, R.drawable.latte, 2),
                OrderItem("Chocolate Muffin", 250.0, R.drawable.muffins, 1)
            )
        )
    }

    val totalPrice = orderItems.sumOf { it.price * it.quantity }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "My Orders",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { expanded = true }) {
                        Icon(
                            imageVector = Icons.Filled.Menu,
                            contentDescription = "Menu",
                            tint = Color.White
                        )
                    }

                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Dashboard") },
                            onClick = {
                                expanded = false
                                navController.navigate("dashboard")
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Menu") },
                            onClick = {
                                expanded = false
                                navController.navigate("menu")
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Delivery") },
                            onClick = {
                                expanded = false
                                navController.navigate("delivery")
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Profile") },
                            onClick = {
                                expanded = false
                                navController.navigate("profile")
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("About Us") },
                            onClick = {
                                expanded = false
                                navController.navigate("about")
                            }
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = CoffeeBrown,
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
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
            totalPrice = totalPrice
        )
    }
}

@Composable
fun OrderContent(
    modifier: Modifier = Modifier,
    orderItems: List<OrderItem>,
    onQuantityChange: (String, Int) -> Unit,
    totalPrice: Double
) {
    Column(
        modifier = modifier
            .background(LatteBeige)
            .padding(16.dp)
    ) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(orderItems) { item ->
                OrderItemCard(
                    orderItem = item,
                    onQuantityChange = { newQty ->
                        onQuantityChange(item.name, newQty)
                    }
                )
            }
        }

        Divider(
            color = Color(0xFFBCAAA4),
            thickness = 1.dp,
            modifier = Modifier.padding(vertical = 12.dp)
        )

        // Total Section
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Total:",
                fontWeight = FontWeight.SemiBold,
                fontSize = 20.sp,
                color = CoffeeBrown
            )
            Text(
                text = "Ksh ${"%,.0f".format(totalPrice)}",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = CoffeeBrown
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                // Navigate to checkout page
                // Example: navController.navigate("checkout")
            },
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = CoffeeBrown),
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)
        ) {
            Text(
                text = "Proceed to Checkout",
                color = Color.White,
                fontSize = 18.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun OrderItemCard(orderItem: OrderItem, onQuantityChange: (Int) -> Unit) {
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
            Image(
                painter = painterResource(id = orderItem.imageRes),
                contentDescription = orderItem.name,
                modifier = Modifier
                    .size(70.dp)
                    .clip(RoundedCornerShape(10.dp))
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = orderItem.name,
                    fontWeight = FontWeight.Bold,
                    color = CoffeeBrown,
                    fontSize = 18.sp
                )
                Text(
                    text = "Ksh ${orderItem.price}",
                    color = Color.Gray,
                    fontSize = 14.sp
                )
            }

            // Quantity Buttons
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        if (orderItem.quantity > 1)
                            onQuantityChange(orderItem.quantity - 1)
                    }
                ) {
                    Icon(
                        painter = painterResource(id = android.R.drawable.ic_media_previous),
                        contentDescription = "Decrease",
                        tint = CoffeeBrown
                    )
                }

                Text(
                    text = "${orderItem.quantity}",
                    fontWeight = FontWeight.SemiBold,
                    color = CoffeeBrown,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )

                IconButton(
                    onClick = { onQuantityChange(orderItem.quantity + 1) }
                ) {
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

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun OrderScreenPreview() {
    val navController = rememberNavController()
    OrderScreen(navController = navController)
}
