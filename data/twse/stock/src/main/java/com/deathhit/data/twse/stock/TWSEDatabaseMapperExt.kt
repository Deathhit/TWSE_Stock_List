package com.deathhit.data.twse.stock

import com.deathhit.core.twse_database.view.StockDayView
import com.deathhit.domain.twse.model.StockDO

fun StockDayView.toDO() = StockDO(
    change = change,
    closingPrice = closingPrice,
    code = code,
    dividedYield = dividedYield,
    highestPrice = highestPrice,
    lowestPrice = lowestPrice,
    monthlyAvgPrice = monthlyAvgPrice,
    name = name,
    openingPrice = openingPrice,
    pbRatio = pbRatio,
    peRatio = peRatio,
    tradeValue = tradeValue,
    tradeVolume = tradeVolume,
    transactionCount = transactionCount
)