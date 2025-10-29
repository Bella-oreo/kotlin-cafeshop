package com.example.cafeshop.ui.menu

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.cafeshop.R
import com.example.cafeshop.ui.theme.CoffeeBrown
import com.example.cafeshop.ui.theme.LatteBeige

data class MenuItem(
    val name: String,
    val description: String,
    val price: String,
    val imageRes: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(navController: NavController) {
    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Our Menu",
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
                            text = { Text("Orders") },
                            onClick = {
                                expanded = false
                                navController.navigate("orders")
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
                            text = { Text("Contact Us") },
                            onClick = {
                                expanded = false
                                navController.navigate("contact")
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
        MenuScreenContent(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(LatteBeige)
        )
    }
}

@Composable
fun MenuScreenContent(modifier: Modifier = Modifier) {
    val hotCoffeeItems = listOf(
        MenuItem("Cappuccino", "Rich espresso with steamed milk foam", "Ksh 350", R.drawable.cappuchino),
        MenuItem("Latte", "Smooth blend of espresso and creamy milk", "Ksh 320", R.drawable.latte),
        MenuItem("Mocha", "Espresso, chocolate, and milk harmony", "Ksh 400", R.drawable.mocha),
        MenuItem("Espresso", "Strong and bold shot of pure coffee", "Ksh 250", R.drawable.expresso)
    )

    val coldDrinkItems = listOf(
        MenuItem("Iced Latte", "Chilled espresso with cold milk", "Ksh 380", R.drawable.icedlatte),
        MenuItem("Cold Brew", "Brewed cold for 12 hours, smooth taste", "Ksh 420", R.drawable.coldbrew),
        MenuItem("Iced Mocha", "Cold coffee with chocolate flavor", "Ksh 450", R.drawable.mocha)
    )

    val pastryItems = listOf(
        MenuItem("Croissant", "Freshly baked buttery delight", "Ksh 200", R.drawable.croissant),
        MenuItem("Chocolate Muffins", "Decadent and moist with ganache topping", "Ksh 450", R.drawable.muffins),
        MenuItem("Donut", "Sweet, soft, and freshly made", "Ksh 250", R.drawable.donuts)
    )

    LazyColumn(
        modifier = modifier
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Our Menu",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = CoffeeBrown,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        item { CategoryHeader("Hot Coffee") }
        items(hotCoffeeItems) { item -> MenuItemCard(item) }

        item { CategoryHeader("Cold Beverages") }
        items(coldDrinkItems) { item -> MenuItemCard(item) }

        item { CategoryHeader("Pastries & Snacks") }
        items(pastryItems) { item -> MenuItemCard(item) }
    }
}

@Composable
fun CategoryHeader(title: String) {
    Text(
        text = title,
        fontSize = 22.sp,
        fontWeight = FontWeight.SemiBold,
        color = CoffeeBrown,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}

@Composable
fun MenuItemCard(item: MenuItem) {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = item.imageRes),
                contentDescription = item.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(120.dp)
                    .padding(4.dp)
                    .background(Color.LightGray, RoundedCornerShape(12.dp))
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxHeight()
            ) {
                Text(
                    text = item.name,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = CoffeeBrown
                )
                Text(
                    text = item.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.DarkGray,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
                Text(
                    text = item.price,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = CoffeeBrown
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MenuPreview() {
    val navController = rememberNavController()
    MenuScreen(navController)
}
