package com.bbeniful.willdelet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.pm.ShortcutInfoCompat
import com.bbeniful.willdelet.ui.theme.WilldeletTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WilldeletTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android", modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!", modifier = modifier
    )
}

@Composable
fun GreetingPreview() {
    WilldeletTheme {
        Greeting("Android")
    }
}

@Composable
fun DetailsScreen() {
    AdaptiveLayout(onPortrait = {
        PortraitDetailsScreen()
    }, onLandscape = {
        LandscapeDetailsScreenVersionThree()
    })
}

@Composable
fun PortraitDetailsScreen() {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(state = scrollState)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(all = 15.dp)
        ) {
            CloseButton()
            ItemTitleWithPrice(
                title = "Delicious Pizza", price = "$12.99"
            )
            ItemImage()
            Spacer(modifier = Modifier.height(20.dp))
            QuantitySelectorAndPersonalization()
            Spacer(modifier = Modifier.height(50.dp))

            AllergenInfo()

        }
        Spacer(modifier = Modifier.weight(1f))
        ItemDescription()
        Spacer(modifier = Modifier.height(5.dp))
        AddToCartOrMealButton()
    }

}

@Composable
fun LandscapeDetailsScreen() {
    val rightScroll = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .padding(bottom = 72.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalAlignment = Alignment.Top
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                CloseButton()
                ItemTitleWithPrice(
                    title = "Delicious Pizza",
                    price = "$12.99"
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    ItemImage()
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .verticalScroll(rightScroll)
                    .widthIn(max = 520.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ItemDescription()
                AllergenInfo()
                Spacer(Modifier.weight(1f))
                QuantitySelectorAndPersonalization()

            }
        }

        AddToCartOrMealButton(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(64.dp)
                .topBorderOnTop(1.dp, Color.Black)
        )
    }
}


@Composable
fun LandscapeDetailsScreenVersionTwo() {
    val rightScroll = rememberScrollState()
    val bottomBarHeight = 64.dp

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .padding(bottom = bottomBarHeight + 12.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalAlignment = Alignment.Top
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CloseButton()
                ItemTitleWithPrice(title = "Delicious Pizza", price = "$12.99")

                Spacer(Modifier.weight(1f))
                QuantitySelectorAndPersonalization()
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .verticalScroll(rightScroll),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    ItemImage()
                }
                AllergenInfo()
            }
        }

        AddToCartOrMealButton(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(bottomBarHeight)
                .topBorderOnTop(1.dp, Color.Black)
        )
    }
}

@Composable
fun LandscapeDetailsScreenVersionThree() {
    val detailsScroll = rememberScrollState()
    val bottomBarHeight = 64.dp

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .padding(bottom = bottomBarHeight + 12.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalAlignment = Alignment.Top
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                ItemImage()
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .verticalScroll(detailsScroll),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CloseButton()
                ItemTitleWithPrice(title = "Delicious Pizza", price = "$12.99")
                AllergenInfo()
                Spacer(Modifier.weight(1f))
                QuantitySelectorAndPersonalization()
            }
        }

        AddToCartOrMealButton(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(bottomBarHeight)
                .topBorderOnTop(1.dp, Color.Black)
        )
    }
}

@Composable
fun AdaptiveLayout(
    onPortrait: @Composable () -> Unit, onLandscape: @Composable () -> Unit
) {
    BoxWithConstraints(
        modifier = Modifier.fillMaxSize()
    ) {
        val width = this.maxWidth
        val height = this.maxHeight
        val isLandscape = width > height

        if (isLandscape) {
            onLandscape()
        } else {
            onPortrait()
        }
    }
}

@Composable
fun AddToCartOrMealButton(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .topBorderOnTop(width = 1.dp, color = Color.Black)
            .height(60.dp),
    ) {
        Button(
            shape = RectangleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White
            ),
            modifier = Modifier
                .weight(1f)
                .height(60.dp), onClick = {}) {
            Text(text = "Make it a meal", color = Color.Black, fontSize = 18.sp)
        }
        VerticalDivider(
            modifier = Modifier
                .background(Color.Black)
                .width(1.dp)
        )

        Button(
            shape = RectangleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xfff5c643)
            ),
            modifier = Modifier
                .weight(1f)
                .height(60.dp), onClick = {}) {
            Text(text = "Add to cart", color = Color.Black, fontSize = 18.sp)
        }
    }
}

@Composable
fun ItemDescription() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp)
    ) {
        Text(text = "Prod price info", fontSize = 18.sp)
    }
}

@Composable
fun AllergenInfo() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 0.5.dp,
                color = Color.Black,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(12.dp),
        horizontalArrangement = Arrangement.Absolute.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = "Allergen and Product Info", fontSize = 18.sp)
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = "More info",
            modifier = Modifier.size(40.dp)
        )
    }
}

@Composable
fun QuantitySelectorAndPersonalization() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier
                .border(
                    width = 0.5.dp, color = Color.Black, shape = RoundedCornerShape(22.dp)
                )
                .padding(horizontal = 12.dp), horizontalArrangement = Arrangement.spacedBy(25.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "-", fontSize = 40.sp)
            Text(text = "1", fontSize = 30.sp)
            Text(text = "+", fontSize = 40.sp)
        }

        Box(
            modifier = Modifier
                .border(
                    width = 0.5.dp,
                    color = Color.Black,
                    shape = RoundedCornerShape(8.dp)
                )
                .padding(12.dp)
        ) {
            Text(
                text = "Personalization",
                fontSize = 18.sp,
                modifier = Modifier.align(Alignment.CenterEnd)
            )
        }
    }
}

@Composable
fun ItemImage() {

    Box(
        modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.hambi),
            contentDescription = "Item image",
            modifier = Modifier.size(400.dp)
        )
    }

}

@Composable
fun ItemTitleWithPrice(
    title: String, price: String
) {
    Column(
        modifier = Modifier
    ) {
        Text(text = title, fontSize = 35.sp, fontWeight = FontWeight(500))
        Text(text = price, fontSize = 18.sp)
    }
}

@Composable
fun CloseButton(
    modifier: Modifier = Modifier, onClose: () -> Unit = {}
) {
    Box(modifier = modifier.fillMaxWidth()) {
        IconButton(onClick = onClose) {
            Icon(
                modifier = Modifier
                    .size(30.dp)
                    .align(Alignment.TopStart),
                imageVector = Icons.Default.Close,
                contentDescription = "Close details",
                tint = Color.Black
            )
        }
    }
}

fun Modifier.topBorderOnTop(
    width: Dp = 1.dp,
    color: Color = Color.LightGray,
    insetStart: Dp = 0.dp,
    insetEnd: Dp = 0.dp
) = drawWithContent {
    drawContent() // draw background + content first
    val stroke = width.toPx()
    val y = stroke / 2
    val startX = insetStart.toPx()
    val endX = size.width - insetEnd.toPx()
    drawLine(color, Offset(startX, y), Offset(endX, y), stroke)
}


@PreviewScreenSizes
@Composable
fun DetailsScreenPortraitPreview() {
    DetailsScreen()
}