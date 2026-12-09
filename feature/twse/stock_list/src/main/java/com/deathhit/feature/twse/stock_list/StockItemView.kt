package com.deathhit.feature.twse.stock_list

import android.annotation.SuppressLint
import android.icu.text.CompactDecimalFormat
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import com.deathhit.core.twse_ui.R
import com.deathhit.core.twse_ui.TWSEColors
import com.deathhit.core.twse_ui.TWSETheme
import com.deathhit.core.twse_ui.widget.VerticalGrid
import com.deathhit.domain.twse.model.StockDO
import com.deathhit.domain.twse.type.PriceStatus
import kotlinx.coroutines.launch
import java.util.Locale

@Composable
fun StockItemView(item: StockDO, onClickItem: (StockDO) -> Unit) {
    TWSETheme {
        val localColors = TWSETheme.LocalColors.current
        val localTypography = TWSETheme.LocalTypography.current

        Card(modifier = Modifier.padding(vertical = 8.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onClickItem(item) },
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Column(
                    modifier = Modifier.padding(all = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = item.code.toString(),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = localTypography.labelSmall
                        )

                        Text(
                            text = item.name,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            style = localTypography.titleMedium
                        )
                    }

                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        VerticalGrid(columns = 4) {
                            Text(
                                text = stringResource(R.string.opening_price),
                                textAlign = TextAlign.End,
                                style = localTypography.labelSmall
                            )

                            Text(
                                text = item.openingPrice,
                                color = getTrendingColor(
                                    priceStatus = item.isOpeningPriceUp,
                                    twseColors = localColors
                                ),
                                textAlign = TextAlign.End,
                                style = localTypography.bodyMedium
                            )

                            Text(
                                text = stringResource(R.string.closing_price),
                                textAlign = TextAlign.End,
                                style = localTypography.labelSmall
                            )

                            Text(
                                text = item.closingPrice,
                                color = getTrendingColor(
                                    priceStatus = item.isClosingPriceUp,
                                    twseColors = localColors
                                ),
                                textAlign = TextAlign.End,
                                style = localTypography.bodyMedium
                            )
                        }

                        VerticalGrid(columns = 4) {
                            Text(
                                text = stringResource(R.string.highest_price),
                                textAlign = TextAlign.End,
                                style = localTypography.labelSmall
                            )

                            Text(
                                text = item.highestPrice,
                                textAlign = TextAlign.End,
                                style = localTypography.bodyMedium
                            )

                            Text(
                                text = stringResource(R.string.lowest_price),
                                textAlign = TextAlign.End,
                                style = localTypography.labelSmall
                            )

                            Text(
                                text = item.lowestPrice,
                                textAlign = TextAlign.End,
                                style = localTypography.bodyMedium
                            )
                        }

                        VerticalGrid(columns = 4) {
                            Text(
                                text = stringResource(R.string.change),
                                textAlign = TextAlign.End,
                                style = localTypography.labelSmall
                            )

                            Text(
                                text = item.change,
                                color = getTrendingColor(
                                    priceStatus = item.isChangeUp,
                                    twseColors = localColors
                                ),
                                textAlign = TextAlign.End,
                                style = localTypography.bodyMedium
                            )

                            item.monthlyAvgPrice?.let { monthlyAvgPrice ->
                                Text(
                                    text = stringResource(R.string.monthly_average_price),
                                    textAlign = TextAlign.End,
                                    style = localTypography.labelSmall
                                )

                                Text(
                                    text = monthlyAvgPrice,
                                    textAlign = TextAlign.End,
                                    style = localTypography.bodyMedium
                                )
                            }
                        }
                    }

                    VerticalGrid(columns = 6) {
                        Text(
                            text = stringResource(R.string.transaction_count),
                            textAlign = TextAlign.Center,
                            style = localTypography.labelSmall
                        )

                        Text(
                            text = formatLongNumber(item.transactionCount),
                            textAlign = TextAlign.Center,
                            style = localTypography.labelSmall
                        )

                        Text(
                            text = stringResource(R.string.trade_volume),
                            textAlign = TextAlign.Center,
                            style = localTypography.labelSmall
                        )

                        Text(
                            text = formatLongNumber(item.tradeVolume),
                            textAlign = TextAlign.Center,
                            style = localTypography.labelSmall
                        )

                        Text(
                            text = stringResource(R.string.trade_value),
                            textAlign = TextAlign.Center,
                            style = localTypography.labelSmall
                        )

                        Text(
                            text = formatLongNumber(item.tradeValue),
                            textAlign = TextAlign.Center,
                            style = localTypography.labelSmall
                        )
                    }
                }
            }
        }
    }
}

private fun getTrendingColor(priceStatus: PriceStatus, twseColors: TWSEColors) =
    when (priceStatus) {
        PriceStatus.DOWN -> twseColors.trendingDown
        PriceStatus.UNKNOWN -> Color.Unspecified
        PriceStatus.UP -> twseColors.trendingUp
    }

private fun formatLongNumber(value: String) = value.toLongOrNull()?.let { value ->
    CompactDecimalFormat.getInstance(Locale.getDefault(), CompactDecimalFormat.CompactStyle.SHORT).format(value)
} ?: value

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
@Preview
private fun StockItemViewPreview(
    @PreviewParameter(LayoutPreviewParamProvider::class) item: StockDO
) {
    TWSETheme {
        val coroutineScope = rememberCoroutineScope()
        val snackbarHostState = remember { SnackbarHostState() }

        Scaffold { contentPaddings ->
            Box(modifier = Modifier.padding(contentPaddings)) {
                StockItemView(item = item, onClickItem = {
                    coroutineScope.launch {
                        snackbarHostState.showSnackbar("onGoToDetail{} Triggered!")
                    }
                }
                )
            }
        }
    }
}

private class LayoutPreviewParamProvider :
    PreviewParameterProvider<StockDO> {
    override val values: Sequence<StockDO> =
        sequenceOf(
            StockDO(
                change = "12.50",
                closingPrice = "1045.00",
                code = 2330,
                dividedYield = "1.65",
                highestPrice = "1055.00",
                lowestPrice = "1030.00",
                monthlyAvgPrice = "1018.40",
                name = "TSMC",
                openingPrice = "1035.00",
                pbRatio = "7.8",
                peRatio = "21.4",
                tradeValue = "48500000000",
                tradeVolume = "46400000",
                transactionCount = "62310"
            ),
            StockDO(
                change = "-4.20",
                closingPrice = "248.50",
                code = 2454,
                dividedYield = "4.85",
                highestPrice = "253.00",
                lowestPrice = "247.00",
                monthlyAvgPrice = "251.20",
                name = "MediaTek",
                openingPrice = "252.00",
                pbRatio = "3.9",
                peRatio = "15.6",
                tradeValue = "19250000000",
                tradeVolume = "77400000",
                transactionCount = "38920"
            )
        )
}