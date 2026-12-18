package com.aureapubishing.teaApp.ui.screens.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.constrainHeight
import androidx.compose.ui.unit.dp

@Composable
fun OptimizedChipLayout(
    modifier: Modifier = Modifier,
    horizontalSpacing: Dp = 4.dp,
    verticalSpacing: Dp = 4.dp,
    content: @Composable () -> Unit
) {
    Layout(
        content = content,
        modifier = modifier
    ) { measurables, constraints ->

        val maxWidth = constraints.maxWidth
        val horizontalGap = horizontalSpacing.roundToPx()
        val verticalGap = verticalSpacing.roundToPx()

        val placeables = measurables.map { measurable ->
            measurable.measure(
                constraints.copy(
                    minWidth = 0,
                    minHeight = 0
                )
            )
        }

        val sortedIndices = placeables.indices.sortedByDescending {
            placeables[it].width
        }

        val rows = mutableListOf<MutableList<Int>>()
        val rowWidths = mutableListOf<Int>()

        sortedIndices.forEach { index ->

            val itemWidth = placeables[index].width

            val availableRow = rows.indices.firstOrNull { row ->
                rowWidths[row] + horizontalGap + itemWidth <= maxWidth
            }

            if (availableRow != null) {
                rows[availableRow].add(index)
                rowWidths[availableRow] += horizontalGap + itemWidth
            } else {
                rows.add(mutableListOf(index))
                rowWidths.add(itemWidth)
            }
        }

        val rowHeights = rows.map { row ->
            row.maxOf { placeables[it].height }
        }

        val totalHeight = rowHeights.sum() +
                verticalGap * (rows.size - 1).coerceAtLeast(0)

        layout(
            width = constraints.maxWidth,
            height = constraints.constrainHeight(totalHeight)
        ) {
            var y = 0

            rows.forEachIndexed { rowIndex, row ->

                var x = (maxWidth - rowWidths[rowIndex]) / 2

                row.forEach { index ->

                    val placeable = placeables[index]

                    placeable.placeRelative(
                        x = x,
                        y = y
                    )

                    x += placeable.width + horizontalGap
                }

                y += rowHeights[rowIndex] + verticalGap
            }
        }
    }
}