package com.example.a3pag21eberreskurapena

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.a3pag21eberreskurapena.ui.theme._3PAG21EBerreskurapenaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _3PAG21EBerreskurapenaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LeihoNagusia(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun LeihoNagusia(modifier: Modifier = Modifier) {

}

fun ProduktuCard (){}
fun ProduktuZerrenda (){}
fun biltegiaLortu (){}
fun SalmentaErregistratu(){}
/* Datuen zerrenda
        Produktua(1, "Korrika Zapatilak", 89.95, 12, R.drawable.zapatila),
        Produktua(2, "Mendiko Motxila 30L", 45.50, 8, R.drawable.motxila),
        Produktua(3, "Txirrindularitza Kaskoa", 62.00, 5, R.drawable.kaskoa),
        Produktua(4, "Yoga Esterilla", 24.99, 20, R.drawable.esterilla),
        Produktua(5, "Futbol Baloia", 29.90, 15, R.drawable.baloia),
        Produktua(6, "Igeriketa Betaurrekoak", 14.50, 30, R.drawable.betaurrekoak),
        Produktua(7, "Eskalada Arnesa", 54.00, 6, R.drawable.arnesa)
 */
@Preview(showBackground = true)
@Composable
fun LeihoNagusia() {
    _3PAG21EBerreskurapenaTheme {
        LeihoNagusia()
    }
}