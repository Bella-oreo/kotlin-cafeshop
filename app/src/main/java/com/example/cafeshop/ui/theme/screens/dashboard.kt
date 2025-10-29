package com.example.cafeshop.ui.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(navController: NavController) {
    var expanded by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    val categories = listOf("Coffee", "Tea", "Pastries", "Juice", "Snacks", "Desserts", "Specials")
    val filteredCategories = categories.filter { it.contains(searchQuery, ignoreCase = true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Dashboard",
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
                            text = { Text("Menu") },
                            onClick = {
                                expanded = false
                                navController.navigate("menu")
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
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(LatteBeige)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { HeaderSection(profileName = "Tina Anderson") }
            item { SearchSection(searchQuery = searchQuery, onQueryChange = { searchQuery = it }) }
            item { BannerSection() }

            item {
                Text(
                    text = "Category",
                    fontSize = 20.sp,
                    color = CoffeeBrown,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 8.dp, start = 8.dp)
                )
            }

            items(filteredCategories.size) { index ->
                CategoryItem(name = filteredCategories[index])
            }
        }
    }
}

@Composable
fun HeaderSection(profileName: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
                shape = CircleShape,
                modifier = Modifier.size(60.dp),
                color = Color.LightGray
            ) {
                Image(
                    painter = painterResource(id = android.R.drawable.sym_def_app_icon),
                    contentDescription = "Profile",
                    modifier = Modifier.fillMaxSize()
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = profileName,
                fontSize = 18.sp,
                color = CoffeeBrown,
                fontWeight = FontWeight.Medium
            )
        }
        Icon(
            painter = painterResource(id = android.R.drawable.ic_dialog_info),
            contentDescription = "Notifications",
            tint = CoffeeBrown,
            modifier = Modifier.size(28.dp)
        )
    }
}

@Composable
fun SearchSection(searchQuery: String, onQueryChange: (String) -> Unit) {
    Card(
        shape = RoundedCornerShape(50.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = android.R.drawable.ic_menu_search),
                contentDescription = "Search Icon",
                tint = Color.Gray
            )
            Spacer(modifier = Modifier.width(8.dp))
            TextField(
                value = searchQuery,
                onValueChange = onQueryChange,
                placeholder = { Text("Search anything...") },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor = CoffeeBrown
                ),
                modifier = Modifier.weight(1f)
            )
            Icon(
                painter = painterResource(id = android.R.drawable.ic_menu_sort_by_size),
                contentDescription = "Filter Icon",
                tint = CoffeeBrown
            )
        }
    }
}

@Composable
fun BannerSection() {
    Card(
        shape = RoundedCornerShape(30.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.cafebanner2),
            contentDescription = "Cafe Banner",
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
fun CategoryItem(name: String) {
    Text(
        text = name,
        color = CoffeeBrown,
        fontSize = 16.sp,
        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun DashboardPreview() {
    val navController = rememberNavController()
    DashboardScreen(navController)
}
