package com.riya.ufosightingsapp.presentation.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.DismissDirection
import androidx.compose.material.DismissValue
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.Icon
import androidx.compose.material.SwipeToDismiss
import androidx.compose.material.rememberDismissState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.riya.ufosightingsapp.presentation.ufolist.UfoListViewModel
import com.riya.ufosightingsapp.presentation.ufolist.components.UfoListItem

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterialApi::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun UfoListScreen(viewModel: UfoListViewModel) {
    val sightings = viewModel.sightings

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("UFO Sightings") },
                actions = {
                    IconButton(onClick = { viewModel.addRandomSighting() }) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add Sighting"
                        )
                    }
                }
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            items(sightings, key = { it.id }) { sighting ->

                val dismissState = rememberDismissState(
                    confirmStateChange = { dismissValue ->
                        if (dismissValue == DismissValue.DismissedToStart || dismissValue == DismissValue.DismissedToEnd) {
                            viewModel.removeSighting(sighting)
                            true
                        } else {
                            false
                        }
                    }
                )

                SwipeToDismiss(
                    state = dismissState,
                    directions = setOf(
                        DismissDirection.StartToEnd,
                        DismissDirection.EndToStart
                    ),
                    background = {
                        val direction = dismissState.dismissDirection
                        val color = if (dismissState.targetValue != DismissValue.Default)
                            Color.Red else Color.Transparent

                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(color)
                                .padding(horizontal = 20.dp),
                            contentAlignment = if (direction == DismissDirection.StartToEnd)
                                Alignment.CenterStart else Alignment.CenterEnd
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Delete",
                                tint = Color.White
                            )
                        }
                    },
                    dismissContent = {
                        UfoListItem(
                            sighting = sighting,
                            onRemove = { viewModel.removeSighting(sighting) }
                        )
                    }
                )
            }
        }
    }
}