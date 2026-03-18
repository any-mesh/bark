package com.example.bark

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.coerceAtLeast
import androidx.compose.ui.unit.dp

class ProfileScreen {
    @SuppressLint("NotConstructor", "UnusedBoxWithConstraintsScope")
    @Composable
    fun ProfileScreen(puppy: Puppy) {
        val scrollState = rememberScrollState()

        Column(modifier = Modifier.fillMaxSize()) {
            BoxWithConstraints {
                Surface {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(scrollState),
                    ) {
                        ProfileHeader(
                            puppy,
                            this@BoxWithConstraints.maxHeight
                        )
                        ProfileContent(
                            puppy,
                            containerHeight = this@BoxWithConstraints.maxHeight
                        )
                    }
                }
            }
        }
    }

    @Composable
    private fun ProfileHeader(
        puppy: Puppy,
        containerHeight: Dp
    ) {
        Image(
            modifier = Modifier
                .heightIn(max = containerHeight / 2)
                .fillMaxWidth(),
            painter = painterResource(id = puppy.puppyImageId),
            contentScale = ContentScale.Crop,
            contentDescription = null
        )
    }

    @Composable
    private fun ProfileContent(
        puppy: Puppy,
        containerHeight: Dp
    ) {
        Column {
            Title(puppy)
            ProfileProperty(stringResource(R.string.sex), puppy.sex)
            ProfileProperty(stringResource(R.string.age), puppy.age.toString())
            ProfileProperty(stringResource(R.string.personality), puppy.description)

            Spacer(Modifier.height((containerHeight - 320.dp).coerceAtLeast(0.dp)))
        }
    }

    @Composable
    private fun Title(
        puppy: Puppy
    ) {
        Column(modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp, top = 16.dp)) {
            Text(
                text = puppy.title,
                style = typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }

    @Composable
    fun ProfileProperty(label: String, value: String) {
        Column(modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)) {
            HorizontalDivider(modifier = Modifier.padding(bottom = 4.dp))
            Text(
                text = label,
                modifier = Modifier.height(24.dp),
                style = MaterialTheme.typography.labelLarge
            )
            Text(
                text = value,
                modifier = Modifier.height(24.dp),
                style = MaterialTheme.typography.bodyLarge,
                overflow = TextOverflow.Visible
            )
        }
    }
}