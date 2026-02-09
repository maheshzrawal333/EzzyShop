package com.maheshz.ezzyShop.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.random.Random

@Composable
fun DiscountBadge(modifier: Modifier = Modifier){

    // We 'remember' the value so it doesn't change during recomposition
    val randomDiscount = remember { Random.nextInt(5, 24) }
    // 24 is exclusive, so it goes up to 23
    Box(modifier= modifier
        .clip(RoundedCornerShape(4.dp))
        .background(Color(0xFFE91e63)))
    {
        Text(
            text = "${randomDiscount}% OFF",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}