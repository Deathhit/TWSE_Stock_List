package com.deathhit.domain.twse.model

data class StockDO(
    val change: Double,
    val closingPrice: Double,
    val code: String,
    val dividedYield: Double?,
    val highestPrice: Double,
    val lowestPrice: Double,
    val monthlyAvgPrice: Double?,
    val name: String,
    val openingPrice: Double,
    val pbRatio: Double?,
    val peRatio: Double?,
    val tradeValue: Long,
    val tradeVolume: Long,
    val transactionCount: Int
) {
    val isChangeUp = change > 0
    val isClosingPriceUp = monthlyAvgPrice?.let { closingPrice > it }
    val isOpeningPriceUp = monthlyAvgPrice?.let { openingPrice > it }
}