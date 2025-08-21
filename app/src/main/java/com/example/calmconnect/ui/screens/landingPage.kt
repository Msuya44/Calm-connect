package com.example.calmconnect.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.calmconnect.R
import com.example.calmconnect.ui.navigation.Screen
import com.example.calmconnect.ui.theme.AppGradientHorizontal
import com.example.calmconnect.ui.theme.AppGradientVertical
import com.example.calmconnect.ui.theme.CalmConnectTheme

@Composable
fun LandingPage(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppGradientVertical)
    ) {
        // Centered text
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "CalmConnect",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onPrimary,
                fontFamily = FontFamily.Cursive,
                fontWeight = FontWeight.Bold,
                fontSize = 35.sp
            )
        }

        // Buttons near the bottom
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp), // padding from bottom
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = { navController.navigate(Screen.Register.route) },
                modifier = Modifier.fillMaxWidth(0.7f)
            ) {
                Text(text = "Register")
            }

            Spacer(modifier = Modifier.height(20.dp)) // space between buttons

            Button(
                onClick = { navController.navigate(Screen.Login.route) },
                modifier = Modifier.fillMaxWidth(0.7f)
            ) {
                Text(text = "Sign In")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LandingPagePreview() {
    CalmConnectTheme {
        LandingPage(navController = rememberNavController())
    }
}