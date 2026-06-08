package org.asoiroboit.project.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.Modifier.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Shapes
import androidx.compose.material3.Surface
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.min
import com.composables.core.ScrollArea
import com.composables.core.VerticalScrollbar
import com.composables.core.rememberScrollAreaState
import com.composeunstyled.Thumb
import org.asoiroboit.project.imageVectors.Emoji_people
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import siteasociatie.composeapp.generated.resources.FaceBook
import siteasociatie.composeapp.generated.resources.Insta
import siteasociatie.composeapp.generated.resources.Phone
import siteasociatie.composeapp.generated.resources.Poza_Natio
import siteasociatie.composeapp.generated.resources.Res
import siteasociatie.composeapp.generated.resources.`Safeguarding Policy semnata_page_0001`
import siteasociatie.composeapp.generated.resources.`Safeguarding Policy semnata_page_0002`
import siteasociatie.composeapp.generated.resources.`Safeguarding Policy semnata_page_0003`
import siteasociatie.composeapp.generated.resources.`Safeguarding Policy semnata_page_0004`
import siteasociatie.composeapp.generated.resources.img
import siteasociatie.composeapp.generated.resources.logo_asoiroboit
import siteasociatie.composeapp.generated.resources.target


@Composable
fun HomeScreen() {
    Column {
        ImagineEchipa()

        TwoSurface()

        PdfImageDrawer()

        Footer()
    }
}

@Composable
fun ImagineEchipa() {
    Box(
        modifier = Modifier.fillMaxWidth().background(color = MaterialTheme.colorScheme.primary)
    ) {


        //.size(width = painterResource(Res.drawable.Poza_Natio).intrinsicSize.width.dp, height = painterResource(Res.drawable.Poza_Natio).intrinsicSize.height.dp)
        Image(
            modifier = Modifier.align(Alignment.Center).fillMaxWidth().padding(0.dp, 80.dp)
                .alpha(0.89F),
            painter = painterResource(Res.drawable.Poza_Natio),
            contentScale = ContentScale.FillWidth,
            contentDescription = ""
        )
        // Text("Test Temporar", color = MaterialTheme.colorScheme.onPrimary)
    }
}

@Composable
fun TwoSurface() {
    val localDensity = LocalDensity.current
    var screenWidth by remember { mutableStateOf(0.dp) }
    var tabWidth by remember { mutableStateOf(0.dp) }
    if (tabWidth > screenWidth) tabWidth = 0.dp
    Row(
        Modifier.padding(0.dp, 30.dp).fillMaxWidth().wrapContentHeight()
            .onGloballyPositioned { coordinates ->
                screenWidth = with(localDensity) { coordinates.size.width.toDp() }
            }, horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Surface(
            color = MaterialTheme.colorScheme.primary,
            tonalElevation = 3.dp,
            shadowElevation = 3.dp,
            shape = RoundedCornerShape(17.dp),
            modifier = Modifier.onGloballyPositioned { coordinates ->
                tabWidth = max(tabWidth, with(localDensity) { coordinates.size.width.toDp() })
            }.weight(1f, false)
        ) {
            Row() {
                Image(
                    modifier = Modifier.padding(8.dp, 8.dp).size(min(120.dp, screenWidth / 6)),
                    painter = painterResource(Res.drawable.img),//om
                    contentDescription = ""
                )

                Text(
                    modifier = Modifier.padding(8.dp, 8.dp),
                    text = "Cine suntem?\nSuntem o Asociatie Nonprofit din Pitesti.\nGazduim 2 echipe de FTC si 2 echipe de FLL.\nAvem 5 ani de activitate si sute de copii impactati direct",
                    style = if (tabWidth < screenWidth / 2) MaterialTheme.typography.titleLarge else MaterialTheme.typography.titleSmall,

                    )

            }
        }
        Surface(
            color = MaterialTheme.colorScheme.primary,
            tonalElevation = 3.dp,
            shadowElevation = 3.dp,
            shape = RoundedCornerShape(17.dp),
            modifier = Modifier.onGloballyPositioned { coordinates ->
                tabWidth = max(tabWidth, with(localDensity) { coordinates.size.width.toDp() })
            }.weight(1f, false)
        ) {
            Row() {
                Image(
                    modifier = Modifier.padding(8.dp, 8.dp).size(min(120.dp, screenWidth / 6)),
                    painter = painterResource(Res.drawable.target),
                    contentDescription = ""
                )

                if (tabWidth <= screenWidth / 2) Text(
                    text = "Ce ne dorim?\nNe dorim sa dezvoltam abilitatile care vor fi valoroase in viitor, azi.",
                    style = if (tabWidth < screenWidth / 2) MaterialTheme.typography.titleLarge else MaterialTheme.typography.titleSmall,
                    modifier = Modifier.padding(8.dp, 8.dp).wrapContentWidth(),
                )

            }
        }
    }

}

var footerImgSize = mutableStateOf(0.dp)
var footerFont = mutableStateOf(TextStyle.Default)

@Composable
fun PdfImageDrawer() {
    var isOpen by remember { mutableStateOf(false) }
    val brandPurple = Color(0xFF6A56A6)

    // Lista cu toate imaginile tale (paginile PDF-ului)
    val pages = listOf(
        Res.drawable.`Safeguarding Policy semnata_page_0001`,
        Res.drawable.`Safeguarding Policy semnata_page_0002`,
        Res.drawable.`Safeguarding Policy semnata_page_0003`,
        Res.drawable.`Safeguarding Policy semnata_page_0004`
    )

    Column(
        modifier = Modifier.fillMaxWidth().padding(vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Butonul de control
        Button(
            onClick = { isOpen = !isOpen },
            colors = ButtonDefaults.buttonColors(containerColor = brandPurple),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(if (isOpen) "Close" else "Child Safeguarding Policy")
        }

        // Efectul de "Sertar" animat
        AnimatedVisibility(
            visible = isOpen,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            Column(
                modifier = Modifier.padding(top = 16.dp)
                    .widthIn(max = 800.dp) // Limitează lățimea pentru lizibilitate pe web
                    .clip(RoundedCornerShape(12.dp))
            ) {
                pages.forEach { pageRes ->
                    Image(
                        painter = painterResource(pageRes),
                        contentDescription = "Pagina document",
                        modifier = Modifier.fillMaxWidth()
                            .padding(bottom = 8.dp), // Mic spațiu între pagini
                        contentScale = ContentScale.FillWidth
                    )
                }
            }
        }
    }
}

@Composable
fun Footer() {
    val localDensity = LocalDensity.current
    var screenWidth by remember { mutableStateOf(0.dp) }
    var tabWidth by remember { mutableStateOf(0.dp) }
    //if (tabWidth>screenWidth/2)tabWidth=0.dp
    /*Text(
        "Tab: $tabWidth \n Screen: $screenWidth \n ScreenW5: " + screenWidth / 5 + "\n ScreenW8: " + screenWidth / 8
    )
     */

    Spacer(Modifier.height(64.dp).fillMaxWidth())

    Box(
        modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max)
            .background(color = MaterialTheme.colorScheme.primary)
            .onGloballyPositioned { coordinates ->
                screenWidth = with(localDensity) { coordinates.size.width.toDp() }
            }) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 30.dp)
        ) {
            Image(
                modifier = Modifier.padding(8.dp, 8.dp).size(min(80.dp, screenWidth / 8)),
                painter = painterResource(Res.drawable.logo_asoiroboit),
                contentDescription = ""
            )
            if (tabWidth < screenWidth / 5) {
                Text(
                    "© 2025 AsoIRoboIt\n C.N. ”Alexandru Odobescu” \n Pitesti/Romania",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.onGloballyPositioned { coordinates ->
                        tabWidth =
                            max(tabWidth, with(localDensity) { coordinates.size.width.toDp() })
                    })

            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End
            ) {
                footerImgSize.value = min(64.dp, screenWidth / 8)
                footerFont.value =
                    if (tabWidth < screenWidth / 4) MaterialTheme.typography.headlineSmall else MaterialTheme.typography.titleSmall

                footerPhone()
                footerFaceBook()
                footerInstagram()

            }


        }
    }
}

@Composable
fun footerPhone() {
    Image(
        modifier = Modifier.padding(8.dp, 8.dp).size(footerImgSize.value),
        painter = painterResource(Res.drawable.Phone),
        contentDescription = ""
    )
    Text(
        "+40 735 910 040",
        style = footerFont.value,
        color = MaterialTheme.colorScheme.onPrimary,
        maxLines = 2
    )
    VerticalDivider(
        modifier = Modifier.padding(8.dp, 8.dp),
        thickness = 3.dp,
        color = MaterialTheme.colorScheme.onPrimary
    )
}

@Composable
fun footerFaceBook() {
    Image(
        modifier = Modifier.padding(8.dp, 8.dp).size(footerImgSize.value),
        painter = painterResource(Res.drawable.FaceBook),//Facebook
        contentDescription = ""
    )
    Text(
        "Aso IRobo It",
        style = footerFont.value,
        color = MaterialTheme.colorScheme.onPrimary,
        maxLines = 2
    )
    VerticalDivider(
        modifier = Modifier.padding(8.dp, 8.dp),
        thickness = 3.dp,
        color = MaterialTheme.colorScheme.onPrimary
    )
}

@Composable
fun footerInstagram() {
    Image(
        modifier = Modifier.padding(8.dp, 8.dp).size(footerImgSize.value),
        painter = painterResource(Res.drawable.Insta),
        contentDescription = ""
    )
    Text(
        "@aso.irobo.it",
        style = footerFont.value,
        color = MaterialTheme.colorScheme.onPrimary,
        maxLines = 2
    )
    Spacer(Modifier.requiredWidth(30.dp))
}


