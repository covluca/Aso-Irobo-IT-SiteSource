package org.asoiroboit.project.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.lazy.staggeredgrid.itemsIndexed
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import siteasociatie.composeapp.generated.resources.Fll1
import siteasociatie.composeapp.generated.resources.Fll2
import siteasociatie.composeapp.generated.resources.Fll3
import siteasociatie.composeapp.generated.resources.Fll4
import siteasociatie.composeapp.generated.resources.Fll5
import siteasociatie.composeapp.generated.resources.Orange
import siteasociatie.composeapp.generated.resources.OrangeC1
import siteasociatie.composeapp.generated.resources.OrangeC2
import siteasociatie.composeapp.generated.resources.Res
import kotlin.random.Random

data class LayoutItem(
    val id: Int, val imageResId: DrawableResource, val height: Dp
)


@Composable
fun FLL() {

    val localDensity = LocalDensity.current
    var screenWidth by remember { mutableStateOf(0.dp) }

    val items = remember {
        listOf(
            CarouselItem(1, Res.drawable.Fll1, "2"),
            CarouselItem(2, Res.drawable.Fll2, "3"),
            CarouselItem(3, Res.drawable.Fll3, "5"),
            CarouselItem(4, Res.drawable.Fll4, "6"),
            CarouselItem(5, Res.drawable.Fll5, "2")
        )
    }
    //var i: Int = items.size
    Column {
        Row(modifier = Modifier.fillMaxWidth().onGloballyPositioned { coordinates ->
            screenWidth = with(localDensity) { coordinates.size.width.toDp() }
        }) {
            var i: Int = items.size - 1
            Column() {
                while (i >= items.size / 2) {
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

@Composable
fun PhotoRow(id1: DrawableResource, id2: DrawableResource, id3: DrawableResource) {

    Row() {
        Image(painter = painterResource(id1), contentDescription = null)
        Image(painter = painterResource(id2), contentDescription = null)
        Image(painter = painterResource(id3), contentDescription = null)
    }

}