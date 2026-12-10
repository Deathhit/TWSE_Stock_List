package com.deathhit.feature.stock_detail

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import com.deathhit.core.twse_ui.R
import com.deathhit.core.twse_ui.TWSETheme
import com.deathhit.core.twse_ui.widget.VerticalGrid
import com.deathhit.domain.twse.model.StockDO

@Composable
fun StockDetailView(item: StockDO?) {
    TWSETheme {
        val localTypography = TWSETheme.LocalTypography.current

        Card(shape = RectangleShape) {
            Row(
                modifier = Modifier.fillMaxWidth(),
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
                            text = item?.code.toString(),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = localTypography.labelSmall
                        )

                        Text(
                            text = item?.name ?: "",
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
                                text = stringResource(R.string.pe_ratio),
                                textAlign = TextAlign.End,
                                style = localTypography.labelSmall
                            )

                            Text(
                                text = item?.peRatio ?: "",
                                textAlign = TextAlign.End,
                                style = localTypography.bodyMedium
                            )

                            Text(
                                text = stringResource(R.string.dividend_yield),
                                textAlign = TextAlign.End,
                                style = localTypography.labelSmall
                            )

                            Text(
                                text = item?.dividedYield ?: "",
                                textAlign = TextAlign.End,
                                style = localTypography.bodyMedium
                            )
                        }

                        VerticalGrid(columns = 4) {
                            Text(
                                text = stringResource(R.string.pb_ratio),
                                textAlign = TextAlign.End,
                                style = localTypography.labelSmall
                            )

                            Text(
                                text = item?.pbRatio ?: "",
                                textAlign = TextAlign.End,
                                style = localTypography.bodyMedium
                            )
                        }
                    }
                }
            }
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
@Preview
private fun StockDetailViewPreview(
    @PreviewParameter(StockItemViewPreviewParamProvider::class) item: StockDO
) {
    TWSETheme {
        Scaffold { contentPaddings ->
            Box(modifier = Modifier.padding(contentPaddings)) {
                StockDetailView(item = item)
            }
        }
    }
}

private class StockItemViewPreviewParamProvider :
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