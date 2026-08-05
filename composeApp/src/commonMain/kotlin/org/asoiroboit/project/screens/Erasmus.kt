package org.asoiroboit.project.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.asoiroboit.project.theme.*
import org.jetbrains.compose.resources.painterResource
import siteasociatie.composeapp.generated.resources.*

@Composable
fun Erasmus() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        PageHero("Erasmus+", Res.drawable.Erasmus)

        Spacer(Modifier.height(64.dp))

        Column(modifier = Modifier.padding(horizontal = 64.dp).widthIn(max = 1000.dp)) {
            Text(
                text = "Vocea Tineretului (VoTIN)",
                style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue)
            )
            Box(Modifier.padding(top = 8.dp).width(80.dp).height(4.dp).background(BrandCoral))
            
            Spacer(Modifier.height(32.dp))
            
            Text(
                text = "Proiectul VoTIN reprezintă angajamentul nostru față de cetățenia activă și digitalizarea proceselor democratice. Prin intermediul programului Erasmus+, am creat o punte de legătură între tineri și decidenții locali.",
                style = MaterialTheme.typography.headlineSmall,
                color = Color.DarkGray
            )

            Spacer(Modifier.height(64.dp))

            // Unique layout for Erasmus: Vertical Timeline of Achievements
            ErasmusAchievementRow("01", "Digital Consulting", "Campanii de consultare pe Facebook și Instagram, adunând sute de idei inovatoare de la tinerii din Pitești.")
            Spacer(Modifier.height(32.dp))
            ErasmusAchievementRow("02", "VoTIN Platform", "Am dezvoltat singura aplicație de consultare civică din România creată integral de tineri pentru tineri.")
            Spacer(Modifier.height(32.dp))
            ErasmusAchievementRow("03", "Policy Impact", "Simularea procesului administrativ și dialog direct cu autoritățile locale pentru implementarea soluțiilor digitale.")
        }

        Spacer(Modifier.height(80.dp))
        Footer()
    }
}

@Composable
fun ErasmusAchievementRow(number: String, title: String, description: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Surface(
            modifier = Modifier.size(80.dp),
            shape = RoundedCornerShape(16.dp),
            color = BrandDarkBlue
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(number, style = MaterialTheme.typography.headlineMedium, color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(Modifier.width(32.dp))
        Column {
            Text(title, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue))
            Spacer(Modifier.height(8.dp))
            Text(description, style = MaterialTheme.typography.bodyLarge, color = Color.DarkGray)
        }
    }
}
