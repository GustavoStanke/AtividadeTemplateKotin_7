package com.senac.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.White
                ) {
                    ChattLoginScreen()
                }
            }
        }
    }
}

@Composable
fun ChattLoginScreen() {
    val chattGreen = Color(0xFF00B259)
    val facebookBlue = Color(0xFF3B5998)
    val twitterBlue = Color(0xFF00ACED)
    val textFieldBackground = Color(0xFFF1F1F1)
    val grayText = Color(0xFF9E9E9E)

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Logo
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(color = chattGreen, shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .size(50.dp)
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(modifier = Modifier.fillMaxWidth().height(3.dp).background(Color.White))
                Box(modifier = Modifier.fillMaxWidth(0.7f).height(3.dp).background(Color.White))
                Box(modifier = Modifier.fillMaxWidth().height(3.dp).background(Color.White))
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Chatt",
            fontSize = 42.sp,
            fontWeight = FontWeight.Normal,
            color = chattGreen
        )

        Text(
            text = "Simple mobile chat and notes.",
            fontSize = 16.sp,
            color = chattGreen,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(40.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = { },
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp),
                shape = RoundedCornerShape(4.dp),
                colors = ButtonDefaults.buttonColors(containerColor = facebookBlue),
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Sign in with ", fontSize = 13.sp, color = Color.White)
                    Text("f", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }

            Button(
                onClick = { },
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp),
                shape = RoundedCornerShape(4.dp),
                colors = ButtonDefaults.buttonColors(containerColor = twitterBlue),
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Sign in with ", fontSize = 13.sp, color = Color.White)
                    Box(modifier = Modifier.size(18.dp).background(Color.White, shape = CircleShape))
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "or",
            color = grayText,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = email,
            onValueChange = { email = it },
            placeholder = { Text("Email", color = grayText, fontSize = 18.sp) },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = textFieldBackground,
                unfocusedContainerColor = textFieldBackground,
                disabledContainerColor = textFieldBackground,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
            ),
            shape = RoundedCornerShape(4.dp),
            leadingIcon = {
                Box(modifier = Modifier.size(24.dp).background(grayText, shape = CircleShape))
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        TextField(
            value = password,
            onValueChange = { password = it },
            placeholder = { Text("Password", color = grayText, fontSize = 18.sp) },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = textFieldBackground,
                unfocusedContainerColor = textFieldBackground,
                disabledContainerColor = textFieldBackground,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
            ),
            shape = RoundedCornerShape(4.dp),
            leadingIcon = {
                Box(modifier = Modifier.size(20.dp).background(grayText, shape = RoundedCornerShape(2.dp)))
            }
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            shape = RoundedCornerShape(4.dp),
            colors = ButtonDefaults.buttonColors(containerColor = chattGreen)
        ) {
            Text("Register", fontSize = 20.sp, fontWeight = FontWeight.Medium, color = Color.White)
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Log in",
            color = chattGreen,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "I've forgotten my password?",
            color = grayText,
            fontSize = 14.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ChattLoginScreenPreview() {
    MaterialTheme {
        Surface(color = Color.White) {
            ChattLoginScreen()
        }
    }
}
