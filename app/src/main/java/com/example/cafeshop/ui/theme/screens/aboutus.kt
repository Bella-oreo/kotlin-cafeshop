package com.example.cafeshop.ui.about

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.cafeshop.R
import com.example.cafeshop.ui.theme.CoffeeBrown
import com.example.cafeshop.ui.theme.LatteBeige
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutUsScreen(navController: NavController) {
    var expanded = remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "About Us",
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
                    var expanded by remember { mutableStateOf(false) } // ✅ must be inside composable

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
                            text = { Text("Contact Us") },
                            onClick = {
                                expanded = false
                                navController.navigate("contact")
                            }
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors( // ✅ use this, not smallTopAppBarColors
                    containerColor = CoffeeBrown
                )
            )
        }
    )
    { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(LatteBeige)
                .verticalScroll(rememberScrollState())
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 🏪 Title
            Text(
                text = "About Cozy Café",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = CoffeeBrown,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(vertical = 12.dp)
            )

            // ☕ Banner image
            Image(
                painter = painterResource(id = R.drawable.splashscreen2),
                contentDescription = "Cafe Banner",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .padding(vertical = 8.dp)
            )

            // 📝 About text
            Text(
                text = """
                    Welcome to Cozy Café — your home away from home, nestled right in the heart of Westlands at Sarit Mall. 
                    
                    We’re passionate about serving freshly brewed coffee, delightful pastries, and creating a relaxing atmosphere for friends, students, and coffee lovers alike.
                    
                    Every cup we serve is crafted with care and love — because your cozy moments matter.
                """.trimIndent(),
                fontSize = 16.sp,
                lineHeight = 24.sp,
                color = CoffeeBrown,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(vertical = 16.dp)
            )

            Text(
                text = "Find Us at Sarit Mall",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = CoffeeBrown,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            CafeLocationMap()

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = CoffeeBrown),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .width(200.dp)
                    .height(50.dp)
            ) {
                Text(
                    text = "Get Directions",
                    color = LatteBeige,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

@Composable
fun CafeLocationMap() {
    val cafeLocation = LatLng(-1.2636, 36.8020)
    val cameraPositionState = rememberCameraPositionState {
        position = com.google.android.gms.maps.model.CameraPosition.fromLatLngZoom(cafeLocation, 16f)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        shape = RoundedCornerShape(20.dp)
    ) {
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState
        ) {
            Marker(
                state = MarkerState(position = cafeLocation),
                title = "Cozy Café - Sarit Mall",
                snippet = "Visit us in Westlands, Nairobi"
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun AboutUsPreview() {
    // Create a mock NavController for preview
    val navController = androidx.navigation.compose.rememberNavController()
    AboutUsScreen(navController = navController)
}
