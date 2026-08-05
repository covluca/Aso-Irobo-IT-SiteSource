package org.asoiroboit.project.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.asoiroboit.project.theme.*
import org.jetbrains.compose.resources.painterResource
import siteasociatie.composeapp.generated.resources.*

@Composable
fun AboutUs(
    selectedSubItem: String? = null,
    lazyListState: androidx.compose.foundation.lazy.LazyListState? = null
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AboutHeroSection()

        Spacer(Modifier.height(64.dp))

        CineSuntemSection()

        Spacer(Modifier.height(80.dp))

        ValuesGrid()

        Spacer(Modifier.height(80.dp))

        AboutTimelineSection()

        Spacer(Modifier.height(80.dp))

        AboutStatsFooter()

        Spacer(Modifier.height(48.dp))
        Footer()
    }
}

@Composable
fun AboutHeroSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp)
            .background(BrandDarkBlue)
    ) {
        // Background Image (Aligned Right with fade)
        Image(
            painter = painterResource(Res.drawable.Ftc13),
            contentDescription = null,
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(0.6f)
                .align(Alignment.CenterEnd),
            contentScale = ContentScale.Crop
        )

        // Gradient Overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    androidx.compose.ui.graphics.Brush.horizontalGradient(
                        colors = listOf(
                            BrandDarkBlue,
                            BrandDarkBlue,
                            BrandDarkBlue.copy(alpha = 0.6f),
                            Color.Transparent
                        ),
                        startX = 0f,
                        endX = 1200f
                    )
                )
        )

        // Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 64.dp, vertical = 32.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Despre noi",
                style = MaterialTheme.typography.displayMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            )
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Acasă", color = Color.White.copy(alpha = 0.7f), style = MaterialTheme.typography.bodyMedium)
                Icon(Icons.Default.ChevronRight, null, tint = BrandCoral, modifier = Modifier.size(16.dp))
                Text("Despre noi", color = BrandCoral, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun CineSuntemSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 64.dp)
            .widthIn(max = 1400.dp),
        horizontalArrangement = Arrangement.spacedBy(32.dp),
        verticalAlignment = Alignment.Top
    ) {
        // Left Column: Text
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Cine suntem",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = BrandDarkBlue
                )
            )
            Box(Modifier.padding(top = 4.dp).width(60.dp).height(4.dp).background(BrandDarkBlue))
            
            Spacer(Modifier.height(32.dp))
            
            Text(
                text = "AIROBO-IT este o organizație nonprofit, înființată în anul 2020 în Pitești, cu misiunea de a oferi tinerilor oportunități de învățare prin tehnologie, educație non-formală, robotică, programare și participare civică.\n\n" +
                        "Credem în potențialul tinerilor și în puterea educației de a transforma ideile în proiecte și proiectele în soluții pentru comunitate.",
                style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 28.sp),
                color = Color.DarkGray
            )
        }

        // Center Column: Image
        Box(
            modifier = Modifier
                .weight(1.2f)
                .height(450.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White)
        ) {
            Image(
                painter = painterResource(Res.drawable.Ftc1),
                contentDescription = "Imagine competitie FTC",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Fit
            )
        }

        // Right Column: Sidebar
        Column(
            modifier = Modifier
                .weight(0.8f)
                .background(Color(0xFFF0F4F8), RoundedCornerShape(16.dp))
                .padding(24.dp)
        ) {
            Text(
                text = "Informații generale",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue)
            )
            Box(Modifier.padding(top = 4.dp).width(40.dp).height(2.dp).background(BrandDarkBlue))

            Spacer(Modifier.height(32.dp))

            InfoItem(Icons.Default.CalendarToday, "Înființată în", "2020")
            InfoItem(Icons.Default.LocationOn, "Sediu", "Pitești, Argeș, România")
            InfoItem(Icons.Default.Group, "Tip organizație", "Asociație nonprofit")
            InfoItem(Icons.Default.Badge, "Cod de identificare fiscală", "43179506")
            InfoItem(Icons.Default.Language, "OID Erasmus", "E10172184")
            InfoItem(Icons.Default.Email, "Email", "contact@aso-irobo-it.ro")
        }
    }
}

@Composable
fun InfoItem(icon: ImageVector, label: String, value: String) {
    Row(modifier = Modifier.padding(vertical = 12.dp), verticalAlignment = Alignment.Top) {
        Icon(icon, null, tint = BrandDarkBlue, modifier = Modifier.size(24.dp))
        Spacer(Modifier.width(16.dp))
        Column {
            Text(text = label, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            Text(text = value, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), color = BrandDarkBlue)
        }
    }
}

@Composable
fun ValuesGrid() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 64.dp)
            .widthIn(max = 1400.dp),
        verticalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        // Row 1: Mission and Vision
        Row(
            modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max),
            horizontalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            ValueCard(
                Modifier.weight(1f),
                Icons.Default.Adjust,
                "Misiune",
                "Misiunea Asociației de Inițiere în Robotică și IT este de a dezvolta competențele digitale, tehnice, antreprenoriale și civice ale copiilor, tinerilor și adulților prin educație non-formală, inovare și tehnologie. Creăm oportunități de învățare practică în domenii precum robotica, programarea, inteligența artificială, imprimarea 3D, competențele digitale și cetățenia activă, contribuind la formarea unor oameni pregătiți pentru provocările viitorului."
            )
            ValueCard(
                Modifier.weight(1f),
                Icons.Default.Visibility,
                "Viziune",
                "Ne dorim să devenim un centru de referință în educația STEM și digitală din România, recunoscut pentru proiecte inovatoare, parteneriate europene și impact real în comunitate. Credem într-o societate în care fiecare persoană, indiferent de vârstă sau mediul din care provine, are acces la educație de calitate, tehnologie și oportunități de dezvoltare."
            )
        }

        // Row 2: Values, Target, Differentiator
        Row(
            modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max),
            horizontalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            ValueCard(
                Modifier.weight(1f),
                Icons.Default.Diamond,
                "Valorile noastre",
                "• Inovație – încurajăm creativitatea și utilizarea tehnologiilor moderne.\n• Educație continuă – promovăm învățarea pe tot parcursul vieții.\n• Incluziune – oferim șanse egale tuturor participanților.\n• Colaborare – construim parteneriate solide.\n• Responsabilitate – acționăm cu profesionalism, transparență și integritate.\n• Implicare civică – susținem participarea activă.\n• Excelență – urmărim calitatea și impactul."
            )
            ValueCard(
                Modifier.weight(1f),
                Icons.Default.Groups,
                "Cui ne adresăm?",
                "Activitățile noastre sunt dedicate:\n• copiilor care descoperă tehnologia și educația STEAM;\n• tinerilor interesați de robotică, programare, AI și antreprenoriat;\n• profesorilor care doresc să își dezvolte competențele digitale;\n• adulților care doresc reconversie profesională sau perfecționare;\n• organizațiilor, școlilor și autorităților care doresc să dezvolte proiecte educaționale."
            )
            ValueCard(
                Modifier.weight(1f),
                Icons.Default.Bolt,
                "Ce ne diferențiază?",
                "Ne diferențiem prin abordarea integrată, care îmbină tehnologia cu educația și implicarea civică. Nu organizăm doar cursuri, ci construim experiențe de învățare prin proiecte reale, competiții de robotică, programe Erasmus+, voluntariat și inițiative dedicate comunității.\n\nParticipanții învață folosind tehnologii actuale (roboți, imprimante 3D, AI) și dezvoltă competențe esențiale precum colaborarea, comunicarea și gândirea critică."
            )
        }
    }
}

@Composable
fun ValueCard(modifier: Modifier = Modifier, icon: ImageVector, title: String, content: String) {
    ElevatedCard(
        modifier = modifier.fillMaxHeight(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = Color(0xFFF8F9FA)
        ),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 32.dp).fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center // Center content vertically too
        ) {
            Box(
                modifier = Modifier.size(56.dp).background(Color(0xFFF0F4F8), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = BrandDarkBlue, modifier = Modifier.size(28.dp))
            }
            Spacer(Modifier.height(16.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = content,
                style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp),
                textAlign = TextAlign.Center,
                color = Color.DarkGray,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun AboutTimelineSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 64.dp)
            .widthIn(max = 1200.dp)
    ) {
        Text(
            text = "Scurt istoric",
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue)
        )
        Box(Modifier.padding(top = 4.dp).width(40.dp).height(3.dp).background(BrandDarkBlue))

        Spacer(Modifier.height(48.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            TimelineItem(Modifier.weight(1f), "2020", Icons.Default.Groups, "Înființarea asociației", "Din dorința de a crea oportunități reale pentru tineri.")
            TimelineConnector(Modifier.weight(0.2f))
            TimelineItem(Modifier.weight(1f), "2021", Icons.Default.Code, "Primele proiecte", "Ateliere de robotică și programare pentru elevi.")
            TimelineConnector(Modifier.weight(0.2f))
            TimelineItem(Modifier.weight(1f), "2022", Icons.Default.Handshake, "Extindere și parteneriate", "Proiecte Erasmus+, competiții și colaborări naționale.")
            TimelineConnector(Modifier.weight(0.2f))
            TimelineItem(Modifier.weight(1f), "2023-2024", Icons.Default.RocketLaunch, "Proiecte de impact", "Educație digitală, drone, imprimare 3D, AI și mediu.")
            TimelineConnector(Modifier.weight(0.2f))
            TimelineItem(Modifier.weight(1f), "2025 și mai departe", Icons.Default.Star, "Viitorul continuă", "Mai multe proiecte, mai mulți tineri, mai mult impact!")
        }
    }
}

@Composable
fun TimelineItem(modifier: Modifier = Modifier, year: String, icon: ImageVector, title: String, description: String) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(year, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue))
        Spacer(Modifier.height(16.dp))
        Box(
            modifier = Modifier.size(64.dp).background(BrandDarkBlue, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = Color.White, modifier = Modifier.size(32.dp))
        }
        Spacer(Modifier.height(16.dp))
        Text(title, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), textAlign = TextAlign.Center)
        Spacer(Modifier.height(8.dp))
        Text(description, style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center, color = Color.Gray)
    }
}

@Composable
fun TimelineConnector(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.padding(top = 48.dp).height(2.dp).background(Color.LightGray.copy(alpha = 0.5f))
    )
}

@Composable
fun AboutStatsFooter() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(BrandDarkBlue)
            .padding(vertical = 48.dp, horizontal = 64.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().widthIn(max = 1200.dp).align(Alignment.Center),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            AboutStatItem(Icons.Default.School, "500+", "Tineri implicați")
            AboutStatItem(Icons.Default.SmartToy, "25+", "Proiecte implementate")
            AboutStatItem(Icons.Default.Euro, "100.000+", "Euro atrași în proiecte")
            AboutStatItem(Icons.Default.EmojiEvents, "40+", "Premii naționale și internaționale")
            AboutStatItem(Icons.Default.Business, "30+", "Școli și parteneri")
            AboutStatItem(Icons.Default.Language, "3", "Proiecte Erasmus+")
        }
    }
}

@Composable
fun AboutStatItem(icon: ImageVector, value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, null, tint = Color.White.copy(alpha = 0.8f), modifier = Modifier.size(40.dp))
        Spacer(Modifier.height(12.dp))
        Text(value, style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold, color = Color.White))
        Text(label, style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.7f))
    }
}
