package com.example.assignmentavatar

import android.adservices.ondevicepersonalization.UserData
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.assignmentavatar.ui.theme.AssignmentAvatarTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                ProfileScreen(
                    firstName = "Olivia",
                    lastName = "Sitorus",
                    userName = "olivia123",
                    email = "olivia@email.com",
                    password = "********",
                    phone = "08123456789",
                    address = "Jl. Merdeka No. 1",
                    birthDate = "01 Januari 2000",
                    onLogout = {
                        println("Logout ditekan")
                    }
                )
            }
            }
        }
    }


@Composable
fun ProfileScreen(
    firstName: String,
    lastName: String,
    userName: String,
    email: String,
    password: String,
    phone: String,
    address: String,
    birthDate: String,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Judul
        Text(
            text = "Profil",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Kotak-kotak identitas
        UserInfoCard(label = "Nama Depan", value = firstName)
        UserInfoCard(label = "Nama Belakang", value = lastName)
        UserInfoCard(label = "Username", value = userName)
        UserInfoCard(label = "Email", value = email)
        UserInfoCard(label = "Password", value = password)
        UserInfoCard(label = "No. HP", value = phone)
        UserInfoCard(label = "Alamat", value = address)
        UserInfoCard(label = "Tanggal Lahir", value = birthDate)

        Spacer(modifier = Modifier.height(30.dp))

        // Tombol logout
        Button(
            onClick = { onLogout() },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1976D2), // biru background
                contentColor = Color.White          // teks putih
            )
        ) {
            Text("Logout")
        }
    }
}

@Composable
fun UserInfoCard(label: String, value: String) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Label kategori
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(start =4.dp)
        )

        // Jarak kecil antara label dan kotak
        Spacer(modifier = Modifier.height(4.dp))

        // Kotak isi
        Card(
            modifier = Modifier
                .fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1976D2).copy(0.1f)// isi kotak putih
            )

            //            border = BorderStroke(1.dp, Color(0xFF2196F3))
        ) {
            Text(
                text = value,
                modifier = Modifier.padding(10.dp),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface // teks tetap hitam
            )
        }

        // Jarak lebih besar antar identitas
        Spacer(modifier = Modifier.height(16.dp))
    }
}