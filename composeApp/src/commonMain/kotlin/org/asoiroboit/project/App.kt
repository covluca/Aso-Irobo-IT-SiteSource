package org.asoiroboit.project

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.min
import com.composables.core.ScrollArea
import com.composables.core.VerticalScrollbar
import com.composables.core.rememberScrollAreaState
import com.composeunstyled.Thumb
import org.asoiroboit.project.screens.FLL
import org.asoiroboit.project.screens.FTC
import org.asoiroboit.project.screens.HomeScreen
import org.asoiroboit.project.screens.Proiecte
import org.asoiroboit.project.tabs.Tab
import org.asoiroboit.project.tabs.TabGroup
import org.asoiroboit.project.tabs.TabList
import org.asoiroboit.project.tabs.TabPanel
import org.asoiroboit.project.tabs.rememberTabGroupState
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import siteasociatie.composeapp.generated.resources.Res
import siteasociatie.composeapp.generated.resources.logo_asoiroboit

@Composable
@Preview
fun App() {
    MaterialTheme {
        val lazyListState = rememberLazyListState()
        val scrollState = rememberScrollAreaState(lazyListState)

        ScrollArea(state = scrollState) {
            LazyColumn(state = lazyListState, modifier = Modifier.fillMaxSize()) {
                item {
                    generalScreen()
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
fun generalScreen() {
    val categories = listOf("Home", "FTC", "FLL", "Proiecte")

    val image = painterResource(Res.drawable.logo_asoiroboit)

    val state = rememberTabGroupState(
        selectedTab = categories.first(), orderedTabs = categories
    )
    val localDensity = LocalDensity.current
    var screenWidth by remember { mutableStateOf(0.dp) }
    var tabWidth by remember { mutableStateOf(0.dp) }

    TabGroup(state = state) {
        TabList(
            activateOnFocus = true,
            shape = Shapes().large,
            modifier = Modifier.fillMaxWidth().wrapContentHeight()
                .onGloballyPositioned { coordinates ->
                    screenWidth = with(localDensity) { coordinates.size.width.toDp() }
                }) {

            Box(modifier = Modifier.size(min(100.dp, screenWidth / 6))) {
                Image(
                    modifier = Modifier.align(Alignment.Center),
                    painter = image,
                    contentScale = ContentScale.Fit,
                    contentDescription = ""
                )
            }
            if (tabWidth < screenWidth / 5)
                Box(
                    modifier = Modifier.padding(vertical = 17.dp, horizontal = 0.dp).weight(1f)
                        .defaultMinSize(minWidth = 80.dp, minHeight = 32.dp)
                ) {
                    Text(
                        text = "Asociatia de Initiere \n in Robotica si It",
                        textAlign = TextAlign.Start,
                        style = if (tabWidth < screenWidth / 5) MaterialTheme.typography.headlineMedium else MaterialTheme.typography.titleMedium,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 2,
                        //modifier = Modifier.align(Alignment.Center)
                    )
                }

            categories.forEach { key ->
                Tab(key = key) {
                    Text(
                        modifier = Modifier.weight(2f)
                            .defaultMinSize(minHeight = 32.dp)
                            .padding(vertical = 17.dp, horizontal = 3.dp)
                            .onGloballyPositioned { coordinates ->
                                tabWidth = max(
                                    tabWidth,
                                    with(localDensity) { coordinates.size.width.toDp() })
                            },
                        text = key,
                        textAlign = TextAlign.Center,
                        style = if (tabWidth < screenWidth / 5) MaterialTheme.typography.displaySmall else MaterialTheme.typography.headlineSmall,
                        maxLines = 2
                    )
                }
            }

        }

        /*Text(
            "Tab: $tabWidth \n Screen: $screenWidth \n ScreenW: " + screenWidth / 5
        )*/

        categories.forEach { key ->
            TabPanel(key = key) {
                when (key) {
                    "Home" -> HomeScreen()
                    "Proiecte" -> Proiecte()
                    "FLL" -> FLL()
                    "FTC" -> FTC()
                    else -> Box() {
                        Text("Content for $key", style = MaterialTheme.typography.titleLarge)
                    }
                }
            }
        }
    }
}