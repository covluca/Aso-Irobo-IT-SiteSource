package org.asoiroboit.project.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.asoiroboit.project.theme.*
import siteasociatie.composeapp.generated.resources.Res
import siteasociatie.composeapp.generated.resources.*

@Composable
fun Contact() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        PageHero("Contact", Res.drawable.Poza_regio)

        Spacer(Modifier.height(64.dp))

        Row(
            modifier = Modifier
                .padding(horizontal = 64.dp)
                .widthIn(max = 1200.dp),
            horizontalArrangement = Arrangement.spacedBy(48.dp)
        ) {
            // Left: Contact Info
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Trimite-ne un mesaj",
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue)
                )
                Spacer(Modifier.height(32.dp))
                
                ContactField("Nume complet")
                Spacer(Modifier.height(16.dp))
                ContactField("Email")
                Spacer(Modifier.height(16.dp))
                ContactField("Mesaj", true)
                
                Spacer(Modifier.height(32.dp))
                
                Button(
                    onClick = { },
                    modifier = Modifier.height(56.dp).fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandCoral),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("TRIMITE MESAJ", fontWeight = FontWeight.Bold)
                }
            }

            // Right: Sidebar Info
            Column(
                modifier = Modifier
                    .weight(1f)
                    .background(Color(0xFFF0F4F8), RoundedCornerShape(16.dp))
                    .padding(48.dp)
            ) {
                Text(
                    text = "Informații de contact",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue)
                )
                Spacer(Modifier.height(32.dp))
                
                LargeContactItem(Icons.Default.LocationOn, "Adresă", "Colegiul Național ”Alexandru Odobescu”, Pitești")
                LargeContactItem(Icons.Default.Phone, "Telefon", "0735 910 040")
                LargeContactItem(Icons.Default.Email, "Email", "contact@aso-irobo-it.ro")
                
                Spacer(Modifier.height(32.dp))
                
                Text("Social Media", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                Spacer(Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    SocialCircleIcon(Icons.Default.Facebook)
                    SocialCircleIcon(Icons.Default.CameraAlt)
                    SocialCircleIcon(Icons.Default.PlayArrow)
                }
            }
        }

        Spacer(Modifier.height(80.dp))
        Footer()
    }
}

@Composable
fun ContactField(label: String, isLarge: Boolean = false) {
    OutlinedTextField(
        value = "",
        onValueChange = { },
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth().height(if (isLarge) 150.dp else 56.dp),
        shape = RoundedCornerShape(8.dp)
    )
}

@Composable
fun LargeContactItem(icon: ImageVector, label: String, value: String) {
    Row(modifier = Modifier.padding(vertical = 16.dp)) {
        Icon(icon, null, tint = BrandCoral, modifier = Modifier.size(28.dp))
        Spacer(Modifier.width(16.dp))
        Column {
            Text(label, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
            Text(value, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
        }
    }
}

@Composable
fun SocialCircleIcon(icon: ImageVector) {
    Box(
        modifier = Modifier
            .size(44.dp)
            .background(BrandDarkBlue, CircleShape)
            .clickable { },
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, null, tint = Color.White, modifier = Modifier.size(20.dp))
    }
}
