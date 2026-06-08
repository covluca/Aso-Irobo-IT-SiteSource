package org.asoiroboit.project.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import siteasociatie.composeapp.generated.resources.Fll1
import siteasociatie.composeapp.generated.resources.Fll2
import siteasociatie.composeapp.generated.resources.Fll3
import siteasociatie.composeapp.generated.resources.Fll4
import siteasociatie.composeapp.generated.resources.Fll5
import siteasociatie.composeapp.generated.resources.Ftc1
import siteasociatie.composeapp.generated.resources.Ftc10
import siteasociatie.composeapp.generated.resources.Ftc11
import siteasociatie.composeapp.generated.resources.Ftc12
import siteasociatie.composeapp.generated.resources.Ftc13
import siteasociatie.composeapp.generated.resources.Ftc14
import siteasociatie.composeapp.generated.resources.Ftc15
import siteasociatie.composeapp.generated.resources.Ftc16
import siteasociatie.composeapp.generated.resources.Ftc17
import siteasociatie.composeapp.generated.resources.Ftc18
import siteasociatie.composeapp.generated.resources.Ftc19
import siteasociatie.composeapp.generated.resources.Ftc2
import siteasociatie.composeapp.generated.resources.Ftc20
import siteasociatie.composeapp.generated.resources.Ftc21
import siteasociatie.composeapp.generated.resources.Ftc22
import siteasociatie.composeapp.generated.resources.Ftc3
import siteasociatie.composeapp.generated.resources.Ftc4
import siteasociatie.composeapp.generated.resources.Ftc5
import siteasociatie.composeapp.generated.resources.Ftc6
import siteasociatie.composeapp.generated.resources.Ftc7
import siteasociatie.composeapp.generated.resources.Ftc8
import siteasociatie.composeapp.generated.resources.Ftc9
import siteasociatie.composeapp.generated.resources.Res

@Composable
fun FTC() {

    val localDensity = LocalDensity.current
    var screenWidth by remember { mutableStateOf(0.dp) }

    val items = remember {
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
    //var i: Int = items.size
    Column {
        Row(modifier = Modifier.fillMaxWidth().onGloballyPositioned { coordinates ->
            screenWidth = with(localDensity) { coordinates.size.width.toDp() }
        }) {
            var i: Int = items.size - 1
            Column() {
                while (i >= (items.size / 2) - 1) {
                    Image(
                        painter = painterResource(items[i].imageResId),
                        contentDescription = null,
                        Modifier.width(screenWidth / 2),
                        contentScale = ContentScale.FillWidth

                    )
                    i--
                }
            }
            Column() {
                while (i >= 0) {
                    Image(
                        painter = painterResource(items[i].imageResId),
                        contentDescription = null,
                        Modifier.width(screenWidth / 2),
                        contentScale = ContentScale.FillWidth

                    )
                    i--
                }
            }
        }

        Footer()
    }
//    LazyVerticalStaggeredGridSample()

    /*
        LazyVerticalStaggeredGrid(
            columns = StaggeredGridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalItemSpacing = 16.dp
        ) {
            items(items) { item ->
                RandomColorBox(item = item)
            }
        }


        /*
            val items: List<LayoutItem> = remember {
                listOf(
                    LayoutItem(1, Res.drawable.OrangeC1, 100.dp),
                    LayoutItem(2, Res.drawable.OrangeC2, 100.dp),
                    LayoutItem(4, Res.drawable.OrangeC1, 100.dp),
                    LayoutItem(5, Res.drawable.OrangeC2, 100.dp),
                    LayoutItem(1, Res.drawable.OrangeC1, 100.dp),
                    LayoutItem(2, Res.drawable.OrangeC2, 100.dp),
                    LayoutItem(4, Res.drawable.OrangeC1, 100.dp),
                    LayoutItem(5, Res.drawable.OrangeC2, 100.dp),
                    LayoutItem(1, Res.drawable.OrangeC1, 100.dp),
                    LayoutItem(2, Res.drawable.OrangeC2, 100.dp),
                    LayoutItem(4, Res.drawable.OrangeC1, 100.dp),
                    LayoutItem(5, Res.drawable.OrangeC2, 100.dp),
                    LayoutItem(1, Res.drawable.OrangeC1, 100.dp),
                    LayoutItem(2, Res.drawable.OrangeC2, 100.dp),
                    LayoutItem(4, Res.drawable.OrangeC1, 100.dp),
                    LayoutItem(5, Res.drawable.OrangeC2, 100.dp),
                )
            }


            LazyVerticalStaggeredGrid(
                columns = StaggeredGridCells.Adaptive(100.dp),
                contentPadding = PaddingValues(16.dp),
                verticalItemSpacing = 16.dp,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(items) {
                    Item(item = it)
                }
            }

            /*

            LazyVerticalStaggeredGrid(
                columns = StaggeredGridCells.Adaptive(200.dp),
                verticalItemSpacing = 4.dp,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.fillMaxSize(),
                state = rememberLazyStaggeredGridState(items.count())
            ) {
                items(items.size) { i ->
                    Image(
                        painter = painterResource(items[i].imageResId),
                        contentScale = ContentScale.Crop,
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight()
                    )
                }
            }

             */

         */
    */
}
