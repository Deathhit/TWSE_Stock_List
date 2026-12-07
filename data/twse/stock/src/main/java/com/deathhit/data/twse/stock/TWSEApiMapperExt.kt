package com.deathhit.data.twse.stock

import com.deathhit.core.twse_api.dto.BWIBBU
import com.deathhit.core.twse_api.dto.StockDayAll
import com.deathhit.core.twse_api.dto.StockDayAvgAll
import com.deathhit.core.twse_database.entity.BWIBBUEntity
import com.deathhit.core.twse_database.entity.StockDayAvgEntity
import com.deathhit.core.twse_database.entity.StockDayEntity

internal fun BWIBBU.toEntity(): BWIBBUEntity = BWIBBUEntity(
    code = code,
    dividedYield = dividendYield.toDouble(),
    name = name,
    pbRatio = pbRatio.toDouble(),
    peRatio = peRatio.toDouble()
)

internal fun StockDayAll.toEntity(): StockDayEntity = StockDayEntity(
    change = change.toDouble(),
    closingPrice = closingPrice.toDouble(),
    code = code,
    highestPrice = highestPrice.toDouble(),
    lowestPrice = lowestPrice.toDouble(),
    name = name,
    openingPrice = openingPrice.toDouble(),
    tradeValue = tradeValue.toLong(),
    tradeVolume = tradeVolume.toLong(),
    transactionCount = transaction.toInt()
)

internal fun StockDayAvgAll.toEntity(): StockDayAvgEntity = StockDayAvgEntity(
    closingPrice = closingPrice.toDouble(),
    code = code,
    monthlyAvgPrice = monthlyAveragePrice.toDouble(),
    name = name
)