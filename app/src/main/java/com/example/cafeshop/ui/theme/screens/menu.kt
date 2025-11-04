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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberAsyncImagePainter
import com.example.cafeshop.ui.theme.CoffeeBrown
import com.example.cafeshop.ui.theme.LatteBeige
import com.google.firebase.database.*

/** ---------- DATA MODEL ---------- **/
data class MenuItem(
    val name: String = "",
    val description: String = "",
    val price: String = "",
    val imageurl: String = "",
    val `image-url`: String = "" // handles inconsistent field name
) {
    val imageUrl: String
        get() = if (imageurl.isNotEmpty()) imageurl else `image-url`
}

/** ---------- MAIN MENU SCREEN ---------- **/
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

/** ---------- MENU SCREEN CONTENT ---------- **/
@Composable
fun MenuScreenContent(modifier: Modifier = Modifier) {
    val database = FirebaseDatabase.getInstance().getReference("menu")
    val categoryMap = remember { mutableStateMapOf<String, List<MenuItem>>() }

    // Fetch categories and items
    LaunchedEffect(Unit) {
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                categoryMap.clear()
                for (categorySnap in snapshot.children) {
                    val categoryName = categorySnap.key ?: continue
                    val itemList = mutableListOf<MenuItem>()
                    for (itemSnap in categorySnap.children) {
                        val item = itemSnap.getValue(MenuItem::class.java)
                        if (item != null) {
                            itemList.add(item)
                        }
                    }
                    categoryMap[categoryName] = itemList
                }
            }

            override fun onCancelled(error: DatabaseError) {
                // Optional: log or handle error
            }
        })
    }

    // Display all categories and their menu items
    LazyColumn(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        if (categoryMap.isEmpty()) {
            item {
                Text(
                    text = "Loading menu...",
                    color = Color.Gray,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(top = 20.dp)
                )
            }
        } else {
            categoryMap.forEach { (category, items) ->
                item {
                    Text(
                        text = category.replace("-", " ").replaceFirstChar { it.uppercase() },
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = CoffeeBrown,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                items(items) { item ->
                    MenuItemCard(item)
                }
            }
        }
    }
}

/** ---------- EACH MENU ITEM CARD ---------- **/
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
                painter = rememberAsyncImagePainter(item.imageUrl),
                contentDescription = item.name,
                modifier = Modifier
                    .size(120.dp)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Crop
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

/** ---------- PREVIEW ---------- **/
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MenuPreview() {
    val navController = rememberNavController()
    MenuScreen(navController)
}
