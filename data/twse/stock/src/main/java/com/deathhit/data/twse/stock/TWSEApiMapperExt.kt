package com.deathhit.data.twse.stock

import com.deathhit.core.twse_api.dto.BWIBBU
import com.deathhit.core.twse_api.dto.StockDayAll
import com.deathhit.core.twse_api.dto.StockDayAvgAll
import com.deathhit.core.twse_database.entity.BWIBBUEntity
import com.deathhit.core.twse_database.entity.StockDayAvgEntity
import com.deathhit.core.twse_database.entity.StockDayEntity

internal fun BWIBBU.toEntity(): BWIBBUEntity = BWIBBUEntity(
    code = code.toIntOrNull() ?: -1,
    dividedYield = dividendYield,
    name = name,
    pbRatio = pbRatio,
    peRatio = peRatio
)

internal fun StockDayAll.toEntity(): StockDayEntity = StockDayEntity(
    change = change,
    closingPrice = closingPrice,
    code = code.toIntOrNull() ?: -1,
    highestPrice = highestPrice,
    lowestPrice = lowestPrice,
    name = name,
    openingPrice = openingPrice,
    tradeValue = tradeValue,
    tradeVolume = tradeVolume,
    transactionCount = transaction
)

internal fun StockDayAvgAll.toEntity(): StockDayAvgEntity = StockDayAvgEntity(
    closingPrice = closingPrice,
    code = code.toIntOrNull() ?: -1,
    monthlyAvgPrice = monthlyAveragePrice,
    name = name
)