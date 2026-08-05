package org.asoiroboit.project

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.min
import com.composables.core.ScrollArea
import com.composables.core.VerticalScrollbar
import com.composables.core.rememberScrollAreaState
import com.composeunstyled.Thumb
import org.asoiroboit.project.screens.AboutUs
import org.asoiroboit.project.screens.Erasmus
import org.asoiroboit.project.screens.Contact
import org.asoiroboit.project.screens.EventsAndAnnouncements
import org.asoiroboit.project.screens.FLL
import org.asoiroboit.project.screens.FTC
import org.asoiroboit.project.screens.HomeScreen
import org.asoiroboit.project.screens.Proiecte
import org.asoiroboit.project.screens.TeamManagementScreen
import org.asoiroboit.project.tabs.*
import org.asoiroboit.project.theme.*
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import siteasociatie.composeapp.generated.resources.Res
import siteasociatie.composeapp.generated.resources.logo_asoiroboit

@Composable
@Preview
fun App() {
    AsoIRoboItTheme {
        val lazyListState = rememberLazyListState()
        val scrollState = rememberScrollAreaState(lazyListState)

        ScrollArea(state = scrollState) {
            LazyColumn(state = lazyListState, modifier = Modifier.fillMaxSize()) {
                item {
                    TopBar()
                    generalScreen(lazyListState)
                }
            }
            VerticalScrollbar(
                modifier = Modifier.align(Alignment.TopEnd).background(Color.Black.copy(0.1f))
                    .fillMaxHeight().width(12.dp).padding(2.dp).draggable(
                        interactionSource = remember { MutableInteractionSource() },
                        state = rememberDraggableState {},
                        orientation = Orientation.Vertical
                    )
            ) {
                Thumb(
                    Modifier.background(Color.Black.copy(0.3f)), shape = RoundedCornerShape(17.dp)
                )
            }
        }
    }
}

@Composable
fun TopBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF0D1117)) // Dark background for TopBar
            .padding(vertical = 8.dp, horizontal = 24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Contact Info
            Row(verticalAlignment = Alignment.CenterVertically) {
                TopBarItem(Icons.Default.LocationOn, "Pitești, Argeș, România")
                Spacer(Modifier.width(24.dp))
                TopBarItem(Icons.Default.Phone, "0735 910 040")
                Spacer(Modifier.width(24.dp))
                TopBarItem(Icons.Default.Email, "contact@aso-irobo-it.ro")
            }

            // Social Icons
            Row(verticalAlignment = Alignment.CenterVertically) {
                SocialIcon(Icons.Default.Facebook)
                Spacer(Modifier.width(16.dp))
                SocialIcon(Icons.Default.CameraAlt) // Instagram placeholder
                Spacer(Modifier.width(16.dp))
                SocialIcon(Icons.Default.PlayArrow) // YouTube placeholder
                Spacer(Modifier.width(16.dp))
                SocialIcon(Icons.Default.Language) // LinkedIn placeholder
                Spacer(Modifier.width(16.dp))
                SocialIcon(Icons.Default.Email)
            }
        }
    }
}

@Composable
fun SocialIcon(icon: ImageVector) {
    Icon(
        imageVector = icon,
        contentDescription = null,
        tint = Color.White,
        modifier = Modifier.size(18.dp).clickable { }
    )
}

@Composable
fun TopBarItem(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = BrandCoral, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(8.dp))
        Text(text, color = Color.White, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
fun generalScreen(mainLazyListState: androidx.compose.foundation.lazy.LazyListState) {
    val navigationHierarchy = mapOf(
        "Acasă" to emptyList(),
        "Despre Noi" to listOf("Misiune", "Echipă", "Contact", "Parteneri", "Rapoarte Anuale"),
        "Evenimente" to emptyList(),
        "Proiecte" to listOf("Nuclear Electrica", "Start ONG", "Orange", "GreenBots STEAM"),
        "Echipe FTC" to listOf("FTC", "FLL"),
        "Erasmus+" to emptyList(),
        "Blog" to emptyList(),
        "Contact" to emptyList(),
        "L3" to emptyList() // Hidden management route
    )
    val categories = navigationHierarchy.keys.toList()
    var selectedSubItem by remember { mutableStateOf<String?>(null) }

    val state = rememberTabGroupState(
        selectedTab = categories.first(), orderedTabs = categories
    )

    // Handle initial hash and hash changes
    BindHashToState { hash ->
        val parts = hash.removePrefix("#/").split("/")
        if (parts.isNotEmpty()) {
            val tab = parts[0].replace("%20", " ")
            if (categories.contains(tab)) {
                state.selectedTab = tab
                if (parts.size > 1) {
                    selectedSubItem = parts[1].replace("%20", " ")
                }
            }
        }
    }

    // Initialize from current hash on first load
    remember {
        val hash = getUrlHash()
        val parts = hash.removePrefix("#/").split("/")
        if (parts.isNotEmpty()) {
            val tab = parts[0].replace("%20", " ")
            if (categories.contains(tab)) {
                state.selectedTab = tab
                if (parts.size > 1) {
                    selectedSubItem = parts[1].replace("%20", " ")
                }
            }
        }
        true
    }

    // Sync state to URL hash
    androidx.compose.runtime.LaunchedEffect(state.selectedTab, selectedSubItem) {
        val hash = if (selectedSubItem != null) {
            "/${state.selectedTab}/$selectedSubItem"
        } else {
            "/${state.selectedTab}"
        }
        setUrlHash(hash)
    }

    val image = painterResource(Res.drawable.logo_asoiroboit)
    val localDensity = LocalDensity.current
    var screenWidth by remember { mutableStateOf(0.dp) }
    var tabWidth by remember { mutableStateOf(0.dp) }

    TabGroup(state = state) {
        TabList(
            activateOnFocus = true,
            shape = Shapes().large,
            modifier = Modifier.fillMaxWidth().wrapContentHeight()
                .background(Color.White) // Nav Bar background
                .onGloballyPositioned { coordinates ->
                    screenWidth = with(localDensity) { coordinates.size.width.toDp() }
                }) {

            // Logo and Title
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(start = 24.dp)
            ) {
                Image(
                    modifier = Modifier.size(60.dp),
                    painter = image,
                    contentScale = ContentScale.Fit,
                    contentDescription = "AIROBO-IT"
                )
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        text = "AIROBO-IT",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = BrandDarkBlue
                        )
                    )
                    Text(
                        text = "Asociația de Inițiere în Robotică și IT",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
            }

            Spacer(Modifier.weight(1f))

            // Navigation Links
            categories.filter { it != "L3" }.forEach { key ->
                val subItems = navigationHierarchy[key] ?: emptyList()
                Tab(
                    key = key,
                    dropdownContent = if (subItems.isNotEmpty()) {
                        {
                            subItems.forEach { subItem ->
                                DropdownMenuItem(
                                    text = { Text(subItem) },
                                    onClick = {
                                        state.selectedTab = key
                                        selectedSubItem = subItem
                                    }
                                )
                            }
                        }
                    } else null
                ) {
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 12.dp, vertical = 20.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = key.uppercase(),
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight = if (state.selectedTab == key) FontWeight.Bold else FontWeight.Normal,
                                color = if (state.selectedTab == key) BrandDarkBlue else Color.DarkGray
                            )
                        )
                        if (state.selectedTab == key) {
                            Box(
                                Modifier
                                    .align(Alignment.BottomCenter)
                                    .width(20.dp)
                                    .height(2.dp)
                                    .background(BrandDarkBlue)
                            )
                        }
                    }
                }
            }
            Spacer(Modifier.width(24.dp))
        }

        categories.forEach { key ->
            TabPanel(key = key) {
                androidx.compose.animation.AnimatedVisibility(
                    visible = true,
                    enter = androidx.compose.animation.fadeIn() + androidx.compose.animation.slideInVertically { it / 20 }
                ) {
                    when (key) {
                        "Acasă" -> HomeScreen()
                        "Despre Noi" -> AboutUs(selectedSubItem, mainLazyListState)
                        "Evenimente" -> EventsAndAnnouncements("Evenimente")
                        "Proiecte" -> Proiecte()
                        "Erasmus+" -> Erasmus()
                        "Echipe FTC" -> {
                            when (selectedSubItem) {
                                "FTC" -> FTC()
                                "FLL" -> FLL()
                                else -> FTC() // Default
                            }
                        }
                        "Blog" -> EventsAndAnnouncements("Blog")
                        "Contact" -> Contact()
                        "L3" -> TeamManagementScreen()
                        else -> Box {
                            Text("Content for $key", style = MaterialTheme.typography.titleLarge)
                        }
                    }
                }
            }
        }
    }
}
