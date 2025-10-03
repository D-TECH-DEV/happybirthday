package com.example.happybirthday

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.happybirthday.ui.theme.HappyBirthdayTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Point d'entrée principal de l'application
        setContent {
            HappyBirthdayTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Appel du composable principal
                    GreetingImage(
                        message = "Happy Birthday Souf!",
                        from = "From Doumdjé"
                    )
                }
            }
        }
    }
}

/**
 * Composable principal : affiche une image de fond et le texte par-dessus.
 */
@Composable
fun GreetingImage(message: String, from: String, modifier: Modifier = Modifier) {
    // Chargement de l'image dans res/drawable (par exemple : fond pastel abstrait)
    val image = painterResource(id = R.drawable.androidparty)

    Box(modifier = modifier.fillMaxSize()) {

        // --- Image de fond ---
        Image(
            painter = image,
            contentDescription = null,      // Pas de description car purement décoratif
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop // Remplit tout l'écran sans déformer
        )

        // --- Texte par-dessus l'image ---
        GreetingText(
            message = message,
            from = from,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        )
    }
}

/**
 * Composable qui affiche les deux textes :
 * - Le message principal ("Happy Birthday Sam!")
 * - L'expéditeur ("From Emma")
 */
@Composable
fun GreetingText(message: String, from: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,     // Centre verticalement
        horizontalAlignment = Alignment.CenterHorizontally // Centre horizontalement
    ) {
        // Texte principal
        Text(
            text = message,
            fontSize = 100.sp,              // Taille du texte principale
            lineHeight = 116.sp,            // Hauteur de ligne
            textAlign = TextAlign.Center   // Centrage du texte
        )

        Spacer(modifier = Modifier.height(12.dp)) // Espace entre les deux textes

        // Texte secondaire (expéditeur)
        Text(
            text = from,
            fontSize = 36.sp,
            textAlign = TextAlign.End,
            modifier = Modifier.fillMaxWidth()  //
        )
    }
}

/**
 * Prévisualisation dans Android Studio
 */
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BirthdayCardPreview() {
    HappyBirthdayTheme {
        GreetingImage(
            message = "Happy Birthday Souf!",
            from = "From Doumdjé"
        )
    }
}
