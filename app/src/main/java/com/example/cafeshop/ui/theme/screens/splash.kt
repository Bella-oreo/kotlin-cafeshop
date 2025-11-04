package com.example.cafeshop.ui.theme.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.cafeshop.R
import com.example.cafeshop.ui.theme.CafeShopTheme

@Composable
fun SplashScreen(
    onStartClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF4B2E05)) // Brown background
            .padding(horizontal = 20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            // 🟤 Logo
            Image(
                painter = painterResource(id = R.drawable.splashscreen3),
                contentDescription = "Splash Image",
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .height(250.dp)
            )

            // 🟤 Tagline
            Text(
                text = "sip savor smile — your cozy cafe experience begins here",
                fontSize = 22.sp,
                fontFamily = FontFamily.Serif,
                fontStyle = FontStyle.Italic,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = Color(0xFFF5E0C3),
                modifier = Modifier.padding(vertical = 40.dp)
            )

            // 🟤 Get Started Button
            Button(
                onClick = onStartClick,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF5E0C3)),
                modifier = Modifier
                    .padding(bottom = 50.dp)
                    .width(250.dp)
                    .height(55.dp)
            ) {
                Text(
                    text = "Get Started",
                    fontSize = 18.sp,
                    color = Color(0xFF4B2E05),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun SplashPreview() {
    CafeShopTheme {
        val navController = rememberNavController()
        SplashScreen(onStartClick = { /* Preview only */ })
    }
}
