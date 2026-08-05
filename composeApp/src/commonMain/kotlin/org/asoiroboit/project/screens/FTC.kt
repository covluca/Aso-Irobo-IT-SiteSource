package org.asoiroboit.project.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import siteasociatie.composeapp.generated.resources.*

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FTC() {
    val items: List<CarouselItem> = remember {
        listOf(
            CarouselItem(1, Res.drawable.Ftc1, "2"),
            CarouselItem(2, Res.drawable.Ftc2, "3"),
            CarouselItem(3, Res.drawable.Ftc3, "5"),
            CarouselItem(4, Res.drawable.Ftc4, "6"),
            CarouselItem(5, Res.drawable.Ftc5, "2"),
            CarouselItem(6, Res.drawable.Ftc6, "2"),
            CarouselItem(7, Res.drawable.Ftc7, "3"),
            CarouselItem(8, Res.drawable.Ftc8, "5"),
            CarouselItem(9, Res.drawable.Ftc9, "6"),
            CarouselItem(10, Res.drawable.Ftc10, "2"),
            CarouselItem(11, Res.drawable.Ftc11, "2"),
            CarouselItem(12, Res.drawable.Ftc12, "3"),
            CarouselItem(13, Res.drawable.Ftc13, "5"),
            CarouselItem(14, Res.drawable.Ftc14, "6"),
            CarouselItem(15, Res.drawable.Ftc15, "2"),
            CarouselItem(16, Res.drawable.Ftc16, "2"),
            CarouselItem(17, Res.drawable.Ftc17, "3"),
            CarouselItem(18, Res.drawable.Ftc18, "5"),
            CarouselItem(19, Res.drawable.Ftc19, "6"),
            CarouselItem(21, Res.drawable.Ftc20, "2"),
            CarouselItem(21, Res.drawable.Ftc21, "2"),
            CarouselItem(22, Res.drawable.Ftc22, "3"),
        )
    }
    
    Column(modifier = Modifier.fillMaxWidth()) {
        SectionHeader("FIRST Tech Challenge (FTC)")
        
        Text(
            "Echipele noastre de FTC, coordonate de Dan și Daria Barbu, reprezintă vârful de lance al asociației în competițiile internaționale. Recent, echipa fanion 4D-Robotics a obținut Locul I în Europa (Control Award Winner) la Eindhoven, demonstrând măiestrie în dezvoltarea algoritmilor de control autonom.",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            modifier = Modifier.padding(horizontal = 32.dp).widthIn(max = 800.dp).align(Alignment.CenterHorizontally)
        )
        
        Spacer(Modifier.height(48.dp))

        ImageCarousel(items)

        Footer()
    }
}
