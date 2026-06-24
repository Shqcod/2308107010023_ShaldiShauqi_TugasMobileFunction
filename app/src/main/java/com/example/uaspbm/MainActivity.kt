package com.example.uaspbm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview // Tambahan import untuk Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SehatYukApp()
        }
    }
}

@Composable
fun SehatYukApp() {
    var name by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("Hasil akan tampil di sini") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Aplikasi SehatYuk", modifier = Modifier.padding(bottom = 16.dp))

        // Input Form Sederhana
        TextField(value = name, onValueChange = { name = it }, label = { Text("Nama") })
        Spacer(modifier = Modifier.height(8.dp))
        TextField(value = weight, onValueChange = { weight = it }, label = { Text("Berat (kg)") })
        Spacer(modifier = Modifier.height(8.dp))
        TextField(value = height, onValueChange = { height = it }, label = { Text("Tinggi (cm)") })
        Spacer(modifier = Modifier.height(8.dp))
        TextField(value = age, onValueChange = { age = it }, label = { Text("Umur (tahun)") })
        Spacer(modifier = Modifier.height(16.dp))

        // Tombol Aksi Hitung BMI
        Button(onClick = {
            if (validateInput(name, weight, height, age)) {
                val w = weight.toDoubleOrNull() ?: 0.0
                val h = height.toDoubleOrNull() ?: 0.0
                result = calculateBMI(w, h)
            } else {
                result = "Semua input harus diisi!"
            }
        }) {
            Text("Hitung BMI")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Tombol Aksi Hitung BMR
        Button(onClick = {
            if (validateInput(name, weight, height, age)) {
                val w = weight.toDoubleOrNull() ?: 0.0
                val h = height.toDoubleOrNull() ?: 0.0
                val a = age.toIntOrNull() ?: 0
                val bmrVal = calculateBMR(w, h, a)
                result = "BMR Anda: $bmrVal kkal"
            } else {
                result = "Semua input harus diisi!"
            }
        }) {
            Text("Hitung BMR")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Output Hasil
        Text(text = result)
    }
}

// ==========================================
// KUMPULAN FUNGSI LOGIKA (UTS/UAS)
// ==========================================

// A. Fungsi Validasi Input (Ini yang tadi hilang di kode Anda)
fun validateInput(name: String, weight: String, height: String, age: String): Boolean {
    return name.isNotEmpty() && weight.isNotEmpty() && height.isNotEmpty() && age.isNotEmpty()
}

// B. Fungsi Perhitungan BMI
fun calculateBMI(weight: Double, height: Double): String {
    if (height <= 0.0) return "Tinggi badan tidak valid"
    val bmi = weight / ((height / 100) * (height / 100))
    val category = if (bmi < 18.5) {
        "Kurus"
    } else if (bmi < 25.0) {
        "Normal"
    } else {
        "Kelebihan Berat Badan"
    }
    return "BMI Anda: $bmi ($category)"
}

// C. Fungsi Perhitungan BMR
fun calculateBMR(weight: Double, height: Double, age: Int): Double {
    return (10 * weight) + (6.25 * height) - (5 * age) + 5
}

// D. Preview UI untuk Android Studio (Ini yang tadi menggantung)
@Preview(showBackground = true)
@Composable
fun SehatYukAppPreview() {
    SehatYukApp()
}