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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import siteasociatie.composeapp.generated.resources.*

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FLL() {
    val items = remember {
        listOf(
            CarouselItem(1, Res.drawable.Fll1, "2"),
            CarouselItem(2, Res.drawable.Fll2, "3"),
            CarouselItem(3, Res.drawable.Fll3, "5"),
            CarouselItem(4, Res.drawable.Fll4, "6"),
            CarouselItem(5, Res.drawable.Fll5, "2")
        )
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        SectionHeader("FIRST Lego League (FLL)")
        
        Text(
            "Programul FLL este dedicat tinerilor între 9 și 16 ani, oferindu-le ocazia să descopere entuziasmul științei și tehnologiei. Echipele noastre învață nu doar să construiască roboți din piese LEGO, ci și să dezvolte proiecte de inovare care rezolvă probleme reale ale comunității.",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 32.dp).widthIn(max = 800.dp).align(Alignment.CenterHorizontally)
        )
        
        Spacer(Modifier.height(48.dp))

        ImageCarousel(items)

        Footer()
    }
}
