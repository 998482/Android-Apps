package com.example.notesalarm.View



import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.notesalarm.R
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.notesalarm.ui.theme.BlackCo

import kotlinx.coroutines.delay

@Composable

fun SplashScreen(  navController: NavController) {
    Scaffold { innerPadding->
        Box(modifier=Modifier.fillMaxSize().padding(innerPadding).background(color=BlackCo))
        {
            Image(painter= painterResource(R.drawable.splash),contentDescription = "Logo",
                modifier=Modifier.size(100.dp).align(Alignment.Center))
        }



    }
    LaunchedEffect(Unit) {
        delay(2500)
        navController.navigate("home")



    }

}