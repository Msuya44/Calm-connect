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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.calmconnect.R
import com.example.calmconnect.ui.theme.AppGradientHorizontal
import com.example.calmconnect.ui.theme.AppGradientVertical
import com.example.calmconnect.ui.theme.CalmConnectTheme
import androidx.compose.ui.text.font.FontFamily
import androidx.navigation.compose.rememberNavController


@Composable
fun LoginPage(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize() // Make the Box fill the entire screen
            .background(AppGradientVertical),
        contentAlignment = Alignment.Center // Align content (the Text) to the center

    ) {
        Text(
            text = "LOGIN",
            style = MaterialTheme.typography
                .titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(bottom = 16.dp),
            fontWeight = FontWeight.Bold,
            fontSize = 25.sp,
            fontFamily = FontFamily.Serif

        )
    }
}

@Preview(showBackground = true)
@Composable
fun LoginPagePreview() {
    LoginPage(navController = rememberNavController())
}