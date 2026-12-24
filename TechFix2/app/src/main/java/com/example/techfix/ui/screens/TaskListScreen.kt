
package com.example.techfix.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.techfix.data.local.TaskEntity
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun TaskListScreen(
    tasks: List<TaskEntity>,
    onTaskComplete: (Int) -> Unit,
    onViewMap: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    val completedTasks = tasks.count { it.isCompleted }
    val pendingTasks = tasks.size - completedTasks

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(8.dp))

        Text(
            text = "Daily Service Tasks",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "View assigned jobs and client locations",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(
                top = 4.dp,
                bottom = 16.dp
            )
        )

        // Task summary
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor =
                    MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Task Summary",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(8.dp))

                Text("Total Tasks: ${tasks.size}")
                Text("Pending Tasks: $pendingTasks")
                Text("Completed Tasks: $completedTasks")
            }
        }

        Spacer(Modifier.height(16.dp))

        if (tasks.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No tasks available.")
            }
        } else {
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                val layoutInfo = listState.layoutInfo
                val totalItems = layoutInfo.totalItemsCount
                val visibleItems = layoutInfo.visibleItemsInfo

                // Approximate scroll position including
                // partial movement within the first item.
                val firstItem = visibleItems.firstOrNull()
                val averageItemSize = if (visibleItems.isNotEmpty()) {
                    visibleItems.map { it.size }
                        .average().toFloat().coerceAtLeast(1f)
                } else {
                    1f
                }

                val viewportSize = (
                        layoutInfo.viewportEndOffset -
                                layoutInfo.viewportStartOffset
                        ).coerceAtLeast(1)

                val estimatedContentSize =
                    totalItems * averageItemSize

                val maxScroll = (
                        estimatedContentSize - viewportSize
                        ).coerceAtLeast(0f)

                val estimatedScroll = if (firstItem != null) {
                    listState.firstVisibleItemIndex *
                            averageItemSize -
                            firstItem.offset
                } else {
                    0f
                }

                val scrollFraction = if (maxScroll > 0f) {
                    (estimatedScroll / maxScroll)
                        .coerceIn(0f, 1f)
                } else {
                    0f
                }

                val thumbFraction = if (
                    estimatedContentSize > viewportSize
                ) {
                    (viewportSize / estimatedContentSize)
                        .coerceIn(0.08f, 1f)
                } else {
                    1f
                }

                val density = LocalDensity.current
                val trackHeight = maxHeight
                val thumbHeight = trackHeight * thumbFraction
                val travelHeight = trackHeight - thumbHeight

                val travelHeightPx = with(density) {
                    travelHeight.toPx()
                }

                val trackHeightPx = with(density) {
                    trackHeight.toPx()
                }

                val thumbHeightPx = with(density) {
                    thumbHeight.toPx()
                }

                // Drag position is updated while dragging.
                var dragFraction by remember {
                    mutableFloatStateOf(0f)
                }
                var isDragging by remember {
                    mutableStateOf(false)
                }

                val displayedFraction =
                    if (isDragging) dragFraction
                    else scrollFraction

                val thumbOffset =
                    travelHeight * displayedFraction

                // Jump to an approximate position in the list.
                fun jumpToFraction(fraction: Float) {
                    if (totalItems == 0) return

                    val safeFraction = fraction.coerceIn(0f, 1f)

                    val estimatedTarget =
                        safeFraction * maxScroll

                    val index = (
                            estimatedTarget / averageItemSize
                            ).toInt().coerceIn(
                            0,
                            totalItems - 1
                        )

                    val offset = (
                            estimatedTarget -
                                    index * averageItemSize
                            ).roundToInt().coerceAtLeast(0)

                    coroutineScope.launch {
                        listState.scrollToItem(index, offset)

                        // Ensure exact bottom when requested.
                        if (safeFraction >= 1f) {
                            listState.scrollToItem(
                                totalItems - 1
                            )
                        }
                    }
                }

                // Scrollable task list
                LazyColumn(
                    state = listState,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(end = 20.dp),
                    verticalArrangement =
                        Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(
                        bottom = 16.dp
                    )
                ) {
                    items(
                        items = tasks,
                        key = { it.id }
                    ) { task ->
                        TaskCard(
                            task = task,
                            onTaskComplete = onTaskComplete,
                            onViewMap = onViewMap
                        )
                    }
                }

                // Scrollbar track
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .fillMaxHeight()
                        .width(16.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(
                            MaterialTheme.colorScheme.surfaceVariant
                        )
                        .pointerInput(
                            totalItems,
                            trackHeightPx,
                            thumbHeightPx,
                            maxScroll
                        ) {
                            detectTapGestures { offset ->
                                val targetFraction =
                                    if (travelHeightPx > 0f) {
                                        (
                                                (offset.y -
                                                        thumbHeightPx / 2f) /
                                                        travelHeightPx
                                                ).coerceIn(0f, 1f)
                                    } else {
                                        0f
                                    }

                                jumpToFraction(targetFraction)
                            }
                        }
                        .pointerInput(
                            totalItems,
                            travelHeightPx,
                            maxScroll
                        ) {
                            detectVerticalDragGestures(
                                onDragStart = {
                                    dragFraction = scrollFraction
                                    isDragging = true
                                },
                                onVerticalDrag = {
                                        change, dragAmount ->
                                    change.consume()

                                    if (travelHeightPx > 0f) {
                                        dragFraction = (
                                                dragFraction +
                                                        dragAmount /
                                                        travelHeightPx
                                                ).coerceIn(0f, 1f)

                                        jumpToFraction(dragFraction)
                                    }
                                },
                                onDragEnd = {
                                    isDragging = false
                                },
                                onDragCancel = {
                                    isDragging = false
                                }
                            )
                        }
                ) {
                    // Scrollbar thumb
                    Box(
                        modifier = Modifier
                            .offset(y = thumbOffset)
                            .fillMaxWidth()
                            .height(thumbHeight)
                            .clip(RoundedCornerShape(8.dp))
                            .background(
                                MaterialTheme.colorScheme.primary
                            )
                    )
                }
            }
        }
    }
}

@Composable
private fun TaskCard(
    task: TaskEntity,
    onTaskComplete: (Int) -> Unit,
    onViewMap: (Int) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = task.clientName,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Address:",
                fontWeight = FontWeight.SemiBold
            )
            Text(task.address)

            Spacer(Modifier.height(10.dp))

            Text(
                text = "Job Description:",
                fontWeight = FontWeight.SemiBold
            )
            Text(task.description)

            Spacer(Modifier.height(12.dp))
            HorizontalDivider()
            Spacer(Modifier.height(12.dp))

            Surface(
                color = if (task.isCompleted) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.tertiaryContainer
                },
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = if (task.isCompleted)
                        "Completed"
                    else
                        "Pending",
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 6.dp
                    ),
                    style = MaterialTheme.typography.labelMedium
                )
            }

            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement =
                    Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = { onViewMap(task.id) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("View on Map")
                }

                Button(
                    onClick = {
                        onTaskComplete(task.id)
                    },
                    enabled = !task.isCompleted,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        if (task.isCompleted)
                            "Completed"
                        else
                            "Mark Complete"
                    )
                }
            }
        }
    }
}
