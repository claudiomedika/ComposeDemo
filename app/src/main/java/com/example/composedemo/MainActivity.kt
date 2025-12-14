
package com.example.composedemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.TextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.material3.ButtonDefaults
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.internal.rememberComposableLambdaN

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Chama a função Composable
            Greeting()
        }
    }
}

@Composable
fun Greeting() {
    // Gerenciamento de estado
    val count = remember {mutableStateOf(0) }
    var email by remember{mutableStateOf("")}
    var senha by remember{mutableStateOf("")}

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.LightGray)

    )

    {

        Text(
            text = "Entrar",
            fontSize = 32.sp,
            color = Color.Black,
            modifier = Modifier
                .padding(
                    top = 8.dp,
                    bottom = 16.dp)
        )

        TextField(
            shape = RoundedCornerShape(20.dp),
            value = email,
            onValueChange = { newText -> email = newText},
            label = {Text("Email")},
            modifier = Modifier
                .padding(16.dp)
        )
        TextField(
            shape = RoundedCornerShape(20.dp),
            value = senha,
            onValueChange = { newText -> senha = newText},
            label = {Text("Senha")},
            modifier = Modifier
                .padding(8.dp)

        )
        Button(
            onClick = { count.value++ },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .width(200.dp)
                .height(60.dp)
                .padding(top = 16.dp)
        ) {
            Text("Entrar")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    Greeting()
}

