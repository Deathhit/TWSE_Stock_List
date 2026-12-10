package com.deathhit.feature.twse.stock_list

import android.annotation.SuppressLint
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import com.deathhit.core.twse_ui.TWSETheme
import com.deathhit.domain.twse.type.StockOrder
import kotlinx.coroutines.launch

@Composable
fun StockOrderItemView(item: StockOrderItem, onClickItem: (StockOrderItem) -> Unit) {
    TWSETheme {
        val localIcons = TWSETheme.LocalIcons.current
        val localColors = TWSETheme.LocalColors.current
        val localTypography = TWSETheme.LocalTypography.current

        Card(
            shape = RectangleShape,
            colors = CardDefaults.cardColors(containerColor = localColors.surface)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 48.dp)
                    .clickable { onClickItem(item) },
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val itemDisplayText = when (item.order) {
                    StockOrder.BY_CODE_ASC -> stringResource(com.deathhit.core.twse_ui.R.string.sort_by_code_asc)
                    StockOrder.BY_CODE_DESC -> stringResource(com.deathhit.core.twse_ui.R.string.sort_by_code_desc)
                }

                val itemIcon = if (item.isSelected)
                    localIcons.radioButtonChecked
                else
                    localIcons.radioButtonUnchecked

                Icon(
                    imageVector = itemIcon,
                    contentDescription = itemDisplayText,
                    modifier = Modifier.padding(
                        start = 32.dp,
                        end = 8.dp
                    )
                )

                Text(
                    text = itemDisplayText,
                    modifier = Modifier.padding(end = 32.dp),
                    autoSize = TextAutoSize.StepBased(maxFontSize = localTypography.titleMedium.fontSize),
                    maxLines = 1,
                    style = localTypography.titleMedium
                )
            }

            HorizontalDivider()
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
@Preview
private fun StockOrderItemViewPreview(
    @PreviewParameter(StockOrderItemViewPreviewParamProvider::class) item: StockOrderItem
) {
    TWSETheme {
        val coroutineScope = rememberCoroutineScope()
        val snackbarHostState = remember { SnackbarHostState() }

        Scaffold { contentPaddings ->
            Box(modifier = Modifier.padding(contentPaddings)) {
                StockOrderItemView(item = item, onClickItem = {
                    coroutineScope.launch {
                        snackbarHostState.showSnackbar("onGoToDetail{} Triggered!")
                    }
                }
                )
            }
        }
    }
}

private class StockOrderItemViewPreviewParamProvider :
    PreviewParameterProvider<StockOrderItem> {
    override val values: Sequence<StockOrderItem> =
        sequenceOf(
            StockOrderItem(isSelected = false, order = StockOrder.BY_CODE_ASC),
            StockOrderItem(isSelected = true, order = StockOrder.BY_CODE_DESC)
        )
}