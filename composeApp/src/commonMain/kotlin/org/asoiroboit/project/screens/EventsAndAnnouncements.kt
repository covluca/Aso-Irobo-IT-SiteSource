package org.asoiroboit.project.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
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
import kotlinx.coroutines.delay
import kotlinx.datetime.*
import org.asoiroboit.project.theme.*
import org.jetbrains.compose.resources.painterResource
import siteasociatie.composeapp.generated.resources.*

data class EventData(
    val day: Int,
    val month: String,
    val monthInt: Int,
    val year: Int,
    val title: String,
    val location: String,
    val description: String,
    val image: org.jetbrains.compose.resources.DrawableResource,
    val category: String,
    val time: String = "10:00 – 16:00",
    val url: String = ""
) {
    fun toInstant(): Instant {
        return LocalDateTime(year, monthInt, day, 10, 0).toInstant(TimeZone.currentSystemDefault())
    }
}

val upcomingEventsList = listOf(
    EventData(20, "AUG", 8, 2026, "Lansare acreditare Erasmus+ adulți", "Pitești", "Eveniment oficial pentru lansarea noii acreditări Erasmus+ dedicate educației adulților.", Res.drawable.acreditare, "Erasmus+"),
    EventData(29, "AUG", 8, 2026, "ORIG - Open Robotics Intelligent Grid", "Timișoara, UVT", "Robotics demo și networking organizat de Team CSH. Oportunitatea perfectă de a vedea roboții în acțiune.", Res.drawable.Ftc12, "Eveniment Community"),
    EventData(3, "SEP", 9, 2026, "Lansare 'Tineri activi pentru viitor'", "Pitești", "Proiect în parteneriat cu Consiliul Județean Argeș pentru implicarea civică a tinerilor.", Res.drawable.Ftc11, "Participare civică"),
    EventData(5, "SEP", 9, 2026, "Lansarea Sezonului FTC/FLL", "Pitești", "Startul oficial al noului sezon competițional. Descoperirea temei și a provocărilor anului.", Res.drawable.Ftc15, "Kickoff"),
    EventData(8, "SEP", 9, 2026, "Lansare proiect 'Ne place IT'", "Pitești", "Proiect de solidaritate axat pe dezvoltarea competențelor digitale în rândul tinerilor.", Res.drawable.Ftc4, "Solidaritate"),
    EventData(20, "SEP", 9, 2026, "FTC Practice Day", "Ștefănești, Argeș", "Zi de antrenament pentru echipele de robotică FTC. Provocări și sesiuni de strategie.", Res.drawable.Poza_Natio, "Competiție")
)

fun getRomanianMonthName(monthInt: Int): String {
    return when (monthInt) {
        1 -> "ianuarie"
        2 -> "februarie"
        3 -> "martie"
        4 -> "aprilie"
        5 -> "mai"
        6 -> "iunie"
        7 -> "iulie"
        8 -> "august"
        9 -> "septembrie"
        10 -> "octombrie"
        11 -> "noiembrie"
        12 -> "decembrie"
        else -> "luna $monthInt"
    }
}

@Composable
fun EventsAndAnnouncements(title: String) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (title == "Evenimente") {
            NewEventsPage()
        } else {
            PageHero(title, Res.drawable.Ftc3)
            Spacer(Modifier.height(64.dp))
            BlogFeed()
        }
        
        Spacer(Modifier.height(64.dp))
        Footer()
    }
}

@Composable
fun NewEventsPage() {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        EventsHeroSection()
        Spacer(Modifier.height(64.dp))
        EventsTripleRow()
        Spacer(Modifier.height(80.dp))
        UpcomingEventsSection()
        Spacer(Modifier.height(80.dp))
        EventsGallerySection()
    }
}

@Composable
fun EventsHeroSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 64.dp, vertical = 48.dp)
            .widthIn(max = 1400.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                "EVENIMENTE",
                style = MaterialTheme.typography.displayLarge.copy(fontWeight = FontWeight.ExtraBold, color = BrandDarkBlue)
            )
            Spacer(Modifier.height(16.dp))
            Text(
                "Participă, învață și inspiră-te alături de noi!",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold, color = BrandCoral)
            )
            Spacer(Modifier.height(16.dp))
            Text(
                "Organizăm evenimente educaționale, competiții, ateliere și activități care aduc tehnologia și inovația mai aproape de copii, tineri și profesori.",
                style = MaterialTheme.typography.bodyLarge.copy(color = Color.DarkGray, lineHeight = 24.sp)
            )
        }

        Box(
            modifier = Modifier
                .weight(1.5f)
                .height(450.dp)
                .padding(start = 48.dp)
        ) {
            Image(
                painter = painterResource(Res.drawable.Ftc25),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(topStart = 40.dp, bottomEnd = 40.dp)),
                contentScale = ContentScale.Crop
            )
            DotGrid(Modifier.align(Alignment.CenterStart).offset(x = (-20).dp))
        }
    }
}

@Composable
fun DotGrid(modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        repeat(6) {
            Row {
                repeat(4) {
                    Box(Modifier.padding(4.dp).size(6.dp).background(BrandCoral, CircleShape))
                }
            }
        }
    }
}

@Composable
fun EventsTripleRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 64.dp)
            .widthIn(max = 1400.dp)
            .height(IntrinsicSize.Max),
        horizontalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        NextEventCard(Modifier.weight(1f))
        CalendarCard(Modifier.weight(1.2f))
        EventCategoriesCard(Modifier.weight(0.8f))
    }
}

@Composable
fun NextEventCard(modifier: Modifier = Modifier) {
    val nextEvent = upcomingEventsList.firstOrNull() ?: return
    
    var timeRemaining by remember { mutableStateOf(nextEvent.toInstant() - Clock.System.now()) }
    
    LaunchedEffect(nextEvent) {
        while (true) {
            timeRemaining = nextEvent.toInstant() - Clock.System.now()
            delay(1000)
        }
    }

    val days = timeRemaining.toComponents { days, _, _, _, _ -> days }
    val hours = timeRemaining.toComponents { _, hours, _, _, _ -> hours }
    val minutes = timeRemaining.toComponents { _, _, minutes, _, _ -> minutes }
    val seconds = timeRemaining.toComponents { _, _, _, seconds, _ -> seconds }

    ElevatedCard(
        modifier = modifier.fillMaxHeight(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = BrandDarkBlue)
    ) {
        Column(modifier = Modifier.padding(32.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CalendarToday, null, tint = Color.White, modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(12.dp))
                Text("URMĂTORUL EVENIMENT", color = Color.White.copy(alpha = 0.7f), style = MaterialTheme.typography.labelSmall)
            }
            Spacer(Modifier.height(16.dp))
            Text(nextEvent.title, style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold, color = Color.White))
            
            Spacer(Modifier.height(24.dp))
            EventInfoRow(Icons.Default.CalendarMonth, "${nextEvent.day} ${nextEvent.month} ${nextEvent.year}", Color.White)
            EventInfoRow(Icons.Default.AccessTime, nextEvent.time, Color.White)
            EventInfoRow(Icons.Default.LocationOn, nextEvent.location, Color.White)
            
            Spacer(Modifier.height(24.dp))
            Text(
                nextEvent.description,
                color = Color.White.copy(alpha = 0.9f),
                style = MaterialTheme.typography.bodyMedium
            )
            
            Spacer(Modifier.weight(1f))
            
            Spacer(Modifier.height(32.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                CountdownUnit(days.coerceAtLeast(0).toString().padStart(2, '0'), "ZILE")
                CountdownUnit(hours.coerceAtLeast(0).toString().padStart(2, '0'), "ORE")
                CountdownUnit(minutes.coerceAtLeast(0).toString().padStart(2, '0'), "MIN")
                CountdownUnit(seconds.coerceAtLeast(0).toString().padStart(2, '0'), "SEC")
            }
        }
    }
}

@Composable
fun EventInfoRow(icon: ImageVector, text: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
        Icon(icon, null, tint = color.copy(alpha = 0.7f), modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(12.dp))
        Text(text, color = color, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun CountdownUnit(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold, color = Color.White))
        Text(label, style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.6f))
    }
}

@Composable
fun CalendarCard(modifier: Modifier = Modifier) {
    var currentMonth by remember { mutableStateOf(8) } // August 2026
    
    val eventsInMonth = upcomingEventsList.filter { it.monthInt == currentMonth && it.year == 2026 }
    val eventDays = eventsInMonth.map { it.day }

    OutlinedCard(
        modifier = modifier.fillMaxHeight(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.outlinedCardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(32.dp)) {
            Text("CALENDAR EVENIMENTE", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue))
            Spacer(Modifier.height(32.dp))
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { currentMonth = if(currentMonth > 1) currentMonth - 1 else 12 }) {
                    Icon(Icons.Default.ChevronLeft, null)
                }
                Text("${getRomanianMonthName(currentMonth)} 2026", fontWeight = FontWeight.Bold, color = BrandDarkBlue)
                IconButton(onClick = { currentMonth = if(currentMonth < 12) currentMonth + 1 else 1 }) {
                    Icon(Icons.Default.ChevronRight, null)
                }
            }
            
            Spacer(Modifier.height(24.dp))
            val days = listOf("L", "M", "M", "J", "V", "S", "D")
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                days.forEach { Text(it, style = MaterialTheme.typography.labelMedium, color = Color.Gray) }
            }
            Spacer(Modifier.height(12.dp))
            
            repeat(5) { week ->
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceAround) {
                    repeat(7) { day ->
                        val date = (week * 7 + day + 1)
                        if (date <= 31) {
                            val isEventDay = eventDays.contains(date)
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(if (isEventDay) BrandDarkBlue else Color.Transparent)
                                    .clickable(enabled = isEventDay) { /* Scroll to event */ },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(date.toString(), color = if (isEventDay) Color.White else Color.Black)
                            }
                        } else {
                            Spacer(Modifier.size(36.dp))
                        }
                    }
                }
            }
            
            Spacer(Modifier.weight(1f))
            TextButton(onClick = { }, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                Text("Vezi calendar complet →", color = BrandDarkBlue, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun EventCategoriesCard(modifier: Modifier = Modifier) {
    OutlinedCard(
        modifier = modifier.fillMaxHeight(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.outlinedCardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(32.dp)) {
            Text("CATEGORII EVENIMENTE", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue))
            Spacer(Modifier.height(32.dp))
            
            val cats = listOf(
                Icons.Default.SmartToy to "Competiții",
                Icons.Default.Settings to "Ateliere & Workshopuri",
                Icons.Default.Business to "Conferințe & Webinarii",
                Icons.Default.Laptop to "Demo & Expoziții",
                Icons.Default.MoreHoriz to "Alte evenimente"
            )
            
            cats.forEach { (icon, name) ->
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 12.dp).clickable { }) {
                    Box(Modifier.size(44.dp).background(Color(0xFFF0F4F8), CircleShape), contentAlignment = Alignment.Center) {
                        Icon(icon, null, tint = BrandDarkBlue, modifier = Modifier.size(24.dp))
                    }
                    Spacer(Modifier.width(20.dp))
                    Text(name, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
fun UpcomingEventsSection() {
    Column(modifier = Modifier.padding(horizontal = 64.dp).widthIn(max = 1400.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("EVENIMENTE VIITOARE", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue))
            Text("Vezi toate evenimentele →", color = BrandDarkBlue, fontWeight = FontWeight.Bold, modifier = Modifier.clickable { })
        }
        
        Spacer(Modifier.height(32.dp))
        
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            upcomingEventsList.take(5).forEach { event ->
                UpcomingEventCard(Modifier.weight(1f), event)
            }
            if (upcomingEventsList.size < 5) {
                repeat(5 - upcomingEventsList.size) {
                    Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun UpcomingEventCard(modifier: Modifier = Modifier, data: EventData) {
    ElevatedCard(
        modifier = modifier.height(480.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
    ) {
        Column {
            Box(modifier = Modifier.fillMaxWidth().height(200.dp)) {
                Image(painter = painterResource(data.image), contentDescription = null, modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                Box(modifier = Modifier.padding(16.dp).size(50.dp).background(BrandDarkBlue, RoundedCornerShape(8.dp)), contentAlignment = Alignment.Center) {
                    Text("${data.day}\n${data.month}", color = Color.White, style = MaterialTheme.typography.labelSmall, textAlign = TextAlign.Center, fontWeight = FontWeight.Bold)
                }
            }
            Column(modifier = Modifier.padding(20.dp)) {
                Text(data.title, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue), maxLines = 2)
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, null, tint = BrandCoral, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(data.location, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                }
                Spacer(Modifier.height(16.dp))
                Text(data.description, style = MaterialTheme.typography.bodySmall, color = Color.DarkGray, maxLines = 3)
                Spacer(Modifier.weight(1f))
                Surface(color = BrandDarkBlue.copy(alpha = 0.1f), shape = RoundedCornerShape(8.dp)) {
                    Text(data.category, color = BrandDarkBlue, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun EventsGallerySection() {
    Column(modifier = Modifier.padding(horizontal = 64.dp).widthIn(max = 1400.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("GALERIE FOTO DE LA EVENIMENTE", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue))
            Text("Vezi întreaga galerie →", color = BrandDarkBlue, fontWeight = FontWeight.Bold, modifier = Modifier.clickable { })
        }
        Spacer(Modifier.height(32.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            val resList = listOf(Res.drawable.Ftc1, Res.drawable.acreditare, Res.drawable.Ftc12, Res.drawable.Ftc13, Res.drawable.Ftc14)
            resList.forEachIndexed { index, res ->
                Box(modifier = Modifier.weight(1f).height(180.dp)) {
                    Image(painter = painterResource(res), contentDescription = null, modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(12.dp)), contentScale = ContentScale.Crop)
                    if (index == resList.size - 1) {
                        Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.6f)).clip(RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                            Text("+25\nfotografii", color = Color.White, textAlign = TextAlign.Center, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BlogFeed() {
    val posts = listOf(
        NewsItem("Locul I în Europa pentru 4D-Robotics!", "Iunie 2026", "Echipa noastră a obținut prestigiosul Control Award Winner la FIRST Tech Challenge European Premier Event în Eindhoven.", Res.drawable.Ftc1),
        NewsItem("AIRIT la Bookfest 2025", "Mai 2025", "Demonstrații interactive de robotică la standul Editurii Paralela 45, promovând lectura tehnică.", Res.drawable.Ftc6),
        NewsItem("SuperCoders 2025: Micii Exploratori", "Martie 2025", "Am inițiat peste 50 de copii în tainele programării și logicii digitale cu sprijinul Fundației Orange.", Res.drawable.OrangeC1),
        NewsItem("Lansare Proiect 'Educație prin Generație'", "Ianuarie 2025", "Finanțat prin programul Start ONG, proiectul aduce kituri de robotică în școli.", Res.drawable.Kaufland)
    )

    Column(modifier = Modifier.padding(horizontal = 64.dp).widthIn(max = 900.dp)) {
        posts.forEach { post ->
            BlogCard(post)
            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
fun BlogCard(item: NewsItem) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
    ) {
        Row(modifier = Modifier.height(IntrinsicSize.Min)) {
            Image(
                painter = painterResource(item.image),
                contentDescription = null,
                modifier = Modifier
                    .weight(1f)
                    .height(200.dp) // Fixed height to prevent vertical stretching
                    .fillMaxHeight(),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.weight(1.5f).padding(24.dp)) {
                Text(item.date, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                Spacer(Modifier.height(8.dp))
                Text(item.title, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue))
                Spacer(Modifier.height(12.dp))
                Text(item.description, style = MaterialTheme.typography.bodyMedium, color = Color.DarkGray)
                Spacer(Modifier.height(16.dp))
                // Removed Link
            }
        }
    }
}

data class NewsItem(val title: String, val date: String, val description: String, val image: org.jetbrains.compose.resources.DrawableResource)
