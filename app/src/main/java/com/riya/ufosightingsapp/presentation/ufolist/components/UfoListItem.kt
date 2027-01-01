package com.riya.ufosightingsapp.presentation.ufolist.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import com.riya.ufosightingsapp.R
import com.riya.ufosightingsapp.domain.model.SightingType
import com.riya.ufosightingsapp.domain.model.UfoSighting
import com.riya.ufosightingsapp.presentation.ui.theme.DividerColor
import com.riya.ufosightingsapp.presentation.ui.theme.LabelBlack
import com.riya.ufosightingsapp.presentation.ui.theme.LabelBlack60
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun UfoListItem(
    sighting: UfoSighting,
    onRemove: () -> Unit
) {
    val iconRes = when (sighting.type) {
        SightingType.Blob -> R.drawable.ic_blob
        SightingType.LampShade -> R.drawable.ic_lampshade
    }

    val formattedDate = sighting.dateTime.format(
        DateTimeFormatter.ofPattern("MMMM dd, yyyy @ h:mm a")
    )

    Surface(
        color = Color.White
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .width(64.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = iconRes),
                    contentDescription = "UFO Type",
                    modifier = Modifier.size(24.dp),
                    colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.primary)
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
            ) {
                Text(
                    text = formattedDate,
                    style = MaterialTheme.typography.bodyLarge,
                    color = LabelBlack
                )
                Text(
                    text = "${sighting.speedKnots} knots · ${sighting.type.name.replaceFirstChar { it.uppercase() }}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontStyle = FontStyle.Italic,
                    color = LabelBlack60
                )
            }

            IconButton(onClick = { onRemove() }) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete",
                    tint = Color.Red
                )
            }
        }

        Divider(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 64.dp),
            thickness = 1.dp,
            color = DividerColor
        )
    }
}
