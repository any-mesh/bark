package com.example.bark

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.dp

class BarkHome {
    @Composable
    fun BarkHomeContent(navigateToProfile: (Puppy) -> Unit) {
        val puppies = remember { DataProvider.puppyList }
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
        ) {
            items(
                items = puppies,
                itemContent = {
                    PuppyListItem().PuppyListItem(puppy = it, navigateToProfile)
                }
            )
        }
    }
}