package com.deathhit.domain.twse.model

import com.deathhit.domain.twse.type.PriceStatus

data class StockDO(
    val change: String,
    val closingPrice: String,
    val code: Int,
    val dividedYield: String?,
    val highestPrice: String,
    val lowestPrice: String,
    val monthlyAvgPrice: String?,
    val name: String,
    val openingPrice: String,
    val pbRatio: String?,
    val peRatio: String?,
    val tradeValue: String,
    val tradeVolume: String,
    val transactionCount: String
) {
    val isChangeUp =
        change.toFloatOrNull()?.let { if (it > 0) PriceStatus.UP else PriceStatus.DOWN }
            ?: PriceStatus.UNKNOWN
    val isClosingPriceUp = monthlyAvgPrice?.toFloatOrNull()?.let { monthlyAvgPrice ->
        closingPrice.toFloatOrNull()?.let {
            if (it > monthlyAvgPrice)
                PriceStatus.UP
            else
                PriceStatus.DOWN
        } ?: PriceStatus.UNKNOWN
    } ?: PriceStatus.UNKNOWN
    val isOpeningPriceUp = monthlyAvgPrice?.toFloatOrNull()?.let { monthlyAvgPrice ->
        openingPrice.toFloatOrNull()?.let {
            if (it > monthlyAvgPrice)
                PriceStatus.UP
            else
                PriceStatus.DOWN
        } ?: PriceStatus.UNKNOWN
    } ?: PriceStatus.UNKNOWN
}