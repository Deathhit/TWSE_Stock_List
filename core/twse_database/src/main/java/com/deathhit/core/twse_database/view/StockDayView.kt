package com.deathhit.core.twse_database.view

import androidx.room3.ColumnInfo
import androidx.room3.DatabaseView
import com.deathhit.core.twse_database.Column

@DatabaseView(
    "SELECT " +
            "StockDayEntity.${Column.CHANGE} as ${Column.CHANGE}, " +
            "StockDayEntity.${Column.CLOSING_PRICE} as ${Column.CLOSING_PRICE}, " +
            "StockDayEntity.${Column.CODE} as ${Column.CODE}, " +
            "BWIBBUEntity.${Column.DIVIDEND_YIELD} as ${Column.DIVIDEND_YIELD}, " +
            "StockDayEntity.${Column.HIGHEST_PRICE} as ${Column.HIGHEST_PRICE}, " +
            "StockDayEntity.${Column.LOWEST_PRICE} as ${Column.LOWEST_PRICE}, " +
            "StockDayAvgEntity.${Column.MONTHLY_AVERAGE_PRICE} as ${Column.MONTHLY_AVERAGE_PRICE}, " +
            "StockDayEntity.${Column.NAME} as ${Column.NAME}, " +
            "StockDayEntity.${Column.OPENING_PRICE} as ${Column.OPENING_PRICE}, " +
            "BWIBBUEntity.${Column.PB_RATIO} as ${Column.PB_RATIO}, " +
            "BWIBBUEntity.${Column.PE_RATIO} as ${Column.PE_RATIO}, " +
            "StockDayEntity.${Column.TRADE_VALUE} as ${Column.TRADE_VALUE}, " +
            "StockDayEntity.${Column.TRADE_VOLUME} as ${Column.TRADE_VOLUME}, " +
            "StockDayEntity.${Column.TRANSACTION_COUNT} as ${Column.TRANSACTION_COUNT} " +
            "FROM StockDayEntity " +
            "LEFT JOIN BWIBBUEntity " +
            "ON BWIBBUEntity.${Column.CODE} = StockDayEntity.${Column.CODE} " +
            "LEFT JOIN StockDayAvgEntity " +
            "ON StockDayAvgEntity.${Column.CODE} = StockDayEntity.${Column.CODE}"
)
data class StockDayView(
    @ColumnInfo(name = Column.CHANGE) val change: Double,
    @ColumnInfo(name = Column.CLOSING_PRICE) val closingPrice: Double,
    @ColumnInfo(name = Column.CODE) val code: String,
    @ColumnInfo(name = Column.DIVIDEND_YIELD) val dividedYield: Double?,
    @ColumnInfo(name = Column.HIGHEST_PRICE) val highestPrice: Double,
    @ColumnInfo(name = Column.LOWEST_PRICE) val lowestPrice: Double,
    @ColumnInfo(name = Column.MONTHLY_AVERAGE_PRICE) val monthlyAvgPrice: Double?,
    @ColumnInfo(name = Column.NAME) val name: String,
    @ColumnInfo(name = Column.OPENING_PRICE) val openingPrice: Double,
    @ColumnInfo(name = Column.PB_RATIO) val pbRatio: Double?,
    @ColumnInfo(name = Column.PE_RATIO) val peRatio: Double?,
    @ColumnInfo(name = Column.TRADE_VALUE) val tradeValue: Long,
    @ColumnInfo(name = Column.TRADE_VOLUME) val tradeVolume: Long,
    @ColumnInfo(name = Column.TRANSACTION_COUNT) val transactionCount: Int
)
