package org.asoiroboit.project.screens

import androidx.compose.animation.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import org.asoiroboit.project.theme.*
import org.jetbrains.compose.resources.painterResource
import siteasociatie.composeapp.generated.resources.*

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HeroSection()

        Spacer(Modifier.height(0.dp)) // Stats bar overlaps slightly in design

        ImpactStatsBar()

        Spacer(Modifier.height(64.dp))

        ThreePillarsSection()

        Spacer(Modifier.height(64.dp))

        OngoingProjectsSection()

        Spacer(Modifier.height(64.dp))

        Footer()
    }
}

@Composable
fun HeroSection() {
    val images = listOf(
        Res.drawable.Poza_Natio,
        Res.drawable.Poza_regio
    )
    val pagerState = rememberPagerState(pageCount = { images.size })

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(600.dp)
            .background(BrandDarkBlue) // Base color on the left
    ) {
        // Image Pager (Aligned Right)
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(0.7f) // Occupies 70% of the width
                .align(Alignment.CenterEnd)
        ) { page ->
            Image(
                modifier = Modifier.fillMaxSize(),
                painter = painterResource(images[page]),
                contentScale = ContentScale.Fit, // Ensure entire image is visible
                contentDescription = null
            )
        }

        // Horizontal Gradient Fade (From solid dark on left to transparent on right)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    androidx.compose.ui.graphics.Brush.horizontalGradient(
                        colors = listOf(
                            BrandDarkBlue,
                            BrandDarkBlue,
                            BrandDarkBlue.copy(alpha = 0.8f),
                            Color.Transparent
                        ),
                        startX = 0f,
                        endX = 1400f // Adjust based on screen width/feel
                    )
                )
        )

        // Content (Pinned to Left)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 64.dp, vertical = 48.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Column(modifier = Modifier.widthIn(max = 600.dp)) {
                Text(
                    text = "Construim viitorul prin tehnologie, educație și implicare civică.",
                    style = MaterialTheme.typography.displayMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        lineHeight = 60.sp
                    )
                )
                Spacer(Modifier.height(24.dp))
                Text(
                    text = "Dezvoltăm tineri pasionați de tehnologie și îi încurajăm să devină cetățeni activi în comunitatea lor.",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        color = Color.White.copy(alpha = 0.9f)
                    )
                )
                Spacer(Modifier.height(40.dp))
                // Removed CTA Buttons
            }
        }

        // Pager Arrows
        Row(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp)
        ) {
            IconButton(
                onClick = { },
                modifier = Modifier.background(Color.White.copy(alpha = 0.2f), CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White)
            }
            Spacer(Modifier.width(8.dp))
            IconButton(
                onClick = { },
                modifier = Modifier.background(BrandDarkBlue, CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowForward, null, tint = Color.White)
            }
        }
    }
}

@Composable
fun ImpactStatsBar() {
    val stats = listOf(
        StatData(Icons.Default.Groups, "500+", "Tineri implicați"),
        StatData(Icons.AutoMirrored.Filled.Assignment, "25", "Proiecte implementate"),
        StatData(Icons.Default.Euro, "100.000+", "Euro atrași în proiecte"),
        StatData(Icons.Default.EmojiEvents, "40+", "Premii naționale și internaționale"),
        StatData(Icons.Default.Language, "3", "Proiecte Erasmus+")
    )

    Surface(
        modifier = Modifier
            .padding(horizontal = 24.dp)
            .offset(y = 20.dp) // Moved lower to avoid faces
            .widthIn(max = 1400.dp) // Increased max width to allow more spread
            .shadow(16.dp, RoundedCornerShape(16.dp)),
        color = Color.White,
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 32.dp, horizontal = 48.dp),
            horizontalArrangement = Arrangement.SpaceBetween, // More spread
            verticalAlignment = Alignment.CenterVertically
        ) {
            stats.forEachIndexed { index, stat ->
                StatItem(stat)
                if (index < stats.size - 1) {
                    Box(
                        modifier = Modifier
                            .height(40.dp)
                            .width(1.dp)
                            .background(Color.LightGray.copy(alpha = 0.5f))
                    )
                }
            }
        }
    }
}

data class StatData(val icon: ImageVector, val value: String, val label: String)

@Composable
fun StatItem(data: StatData) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = data.icon,
            contentDescription = null,
            tint = BrandDarkBlue,
            modifier = Modifier.size(32.dp)
        )
        Spacer(Modifier.width(16.dp))
        Column {
            Text(
                text = data.value,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue)
            )
            Text(
                text = data.label,
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun ThreePillarsSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 48.dp)
            .widthIn(max = 1200.dp),
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        PillarCard(
            modifier = Modifier.weight(1.2f),
            title = "Cine suntem?",
            content = "Asociația de Inițiere în Robotică și IT este o organizație neguvernamentală din județul Argeș, înființată în anul 2020. Misiunea noastră este de a sprijini dezvoltarea competențelor digitale, tehnice și civice ale copiilor, tinerilor și adulților prin educație, inovare și implicare comunitară. Organizăm activități și proiecte în domenii precum robotica, programarea, imprimarea 3D, inteligența artificială, competențele digitale, educația STEAM și programele europene Erasmus+. Prin parteneriate cu școli, autorități publice și organizații din țară și din străinătate, contribuim la dezvoltarea unei comunități active, inovatoare și pregătite pentru provocările viitorului.",
            icon = Icons.Default.SmartToy // Simplified robot icon
        )

        PillarCard(
            modifier = Modifier.weight(0.6f),
            title = "Ce facem?",
            items = listOf(
                "Robotică și programare",
                "Educație non-formală",
                "Educația adulților",
                "Proiecte Erasmus+",
                "Participare civică",
                "Inovație și tehnologie"
            ),
            icon = Icons.Default.Lightbulb,
            iconTint = Color(0xFFFFB300)
        )

        PillarCard(
            modifier = Modifier.weight(1.2f),
            title = "Implică-te!",
            content = "Poți fi voluntar, mentor, partener sau sponsor. Împreună putem face diferența în viața tinerilor și în comunitate.",
            icon = Icons.Default.Groups,
            iconTint = BrandGreen
        )
    }
}

@Composable
fun PillarCard(
    modifier: Modifier = Modifier,
    title: String,
    content: String? = null,
    items: List<String>? = null,
    buttonText: String? = null,
    buttonColor: Color = Color.Gray,
    icon: ImageVector,
    iconTint: Color = BrandDarkBlue
) {
    ElevatedCard(
        modifier = modifier.height(IntrinsicSize.Max),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(32.dp).fillMaxHeight()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = BrandDarkBlue
                        )
                    )
                    Box(
                        Modifier
                            .padding(top = 4.dp)
                            .width(40.dp)
                            .height(3.dp)
                            .background(BrandDarkBlue)
                    )
                }
                Icon(icon, null, tint = iconTint, modifier = Modifier.size(48.dp).alpha(0.5f))
            }

            Spacer(Modifier.height(24.dp))

            if (content != null) {
                Text(
                    text = content,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.DarkGray
                )
            }

            if (items != null) {
                items.forEach { item ->
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
                        Icon(Icons.Default.CheckCircle, null, tint = BrandOrange, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(12.dp))
                        Text(item, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }

            Spacer(Modifier.weight(1f))
            Spacer(Modifier.height(24.dp))

            if (buttonText != null) {
                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(buttonText, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.width(8.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, null, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
fun OngoingProjectsSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 48.dp)
            .widthIn(max = 1200.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Proiecte în desfășurare",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = BrandDarkBlue
                )
            )
            Text(
                text = "VEZI TOATE PROIECTELE →",
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = BrandDarkBlue
                ),
                modifier = Modifier.clickable { }
            )
        }

        Spacer(Modifier.height(32.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Mock project cards based on available resources
            ProjectPreviewCard(
                modifier = Modifier.weight(1f),
                title = "Erasmus+: Vocea Tineretului",
                imageRes = Res.drawable.votin
            )
            ProjectPreviewCard(
                modifier = Modifier.weight(1f),
                title = "Start ONG: Generație prin educație",
                imageRes = Res.drawable.Kaufland
            )
            ProjectPreviewCard(
                modifier = Modifier.weight(1f),
                title = "GreenBots STEAM",
                imageRes = Res.drawable.Ftc26
            )
            ProjectPreviewCard(
                modifier = Modifier.weight(1f),
                title = "Orange SuperCoders",
                imageRes = Res.drawable.Orange
            )
        }
    }
}

@Composable
fun ProjectPreviewCard(modifier: Modifier = Modifier, title: String, imageRes: org.jetbrains.compose.resources.DrawableResource) {
    Card(
        modifier = modifier.aspectRatio(1.2f),
        shape = RoundedCornerShape(16.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(imageRes),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        androidx.compose.ui.graphics.Brush.verticalGradient(
                            listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f))
                        )
                    )
            )
            Text(
                text = title,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp),
                color = Color.White,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Composable
fun Footer() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = BrandDarkBlue)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 48.dp, horizontal = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                modifier = Modifier.size(100.dp),
                painter = painterResource(Res.drawable.logo_asoiroboit),
                contentDescription = "Logo AIRIT"
            )
            Spacer(Modifier.height(24.dp))
            Text(
                "© 2026 AsoIRoboIt - Colegiul Național ”Alexandru Odobescu” \n Pitești, România",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(32.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(32.dp)
            ) {
                FooterItem(Icons.Default.Phone, "0735 910 040")
                FooterItem(Icons.Default.Facebook, "Aso IRobo It")
                FooterItem(Icons.Default.Share, "@aso.irobo.it")
            }
        }
    }
}

@Composable
fun FooterItem(icon: ImageVector, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = Color.White
        )
        Spacer(Modifier.width(8.dp))
        Text(label, color = Color.White, style = MaterialTheme.typography.bodyLarge)
    }
}
