package com.example.pab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Scaffold(
                    modifier = Modifier.fillMaxSize()
            ) { innerPadding ->

                    Biodata(
                            modifier = Modifier.padding(innerPadding)
                    )
            }
        }
    }
}

@Composable
fun Biodata(modifier: Modifier = Modifier) {

    Column(
            modifier = modifier.padding(24.dp)
    ) {

        Text(
                text = "Amanda Dealova Christine",
                fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
                text = "NIM: 03081240002",
                fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
                text = "Fakultas Ilmu Komputer",
                fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
                text = "Program Studi Sistem Informasi",
                fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
                text = "Konsentrasi: UI/UX & Mobile Development",
                fontSize = 18.sp
        )
    }
}