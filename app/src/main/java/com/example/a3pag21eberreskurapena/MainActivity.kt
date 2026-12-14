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
Pintxoa(1, "Patata Tortilla", 2.50, 4.8, R.drawable.tortilla),
            Pintxoa(2, "Gilda", 1.80, 4.5, R.drawable.gilda),
            Pintxoa(3, "Txaka Pintxoa", 2.20, 4.2, R.drawable.txaka),
            Pintxoa(4, "Kroketa (Urdaiazpikoa)", 2.00, 4.9, R.drawable.kroketa),
            Pintxoa(5, "Bakailaoa Pil-Pil", 3.50, 4.7, R.drawable.bakailaoa),
            Pintxoa(6, "Solomilloa piperrekin", 3.80, 4.6, R.drawable.solomilloa),
            Pintxoa(7, "Antxoa ozpinetan", 2.40, 4.4, R.drawable.antxoa)
 */
@Preview(showBackground = true)
@Composable
fun LeihoNagusia() {
    _3PAG21EBerreskurapenaTheme {
        LeihoNagusia()
    }
}