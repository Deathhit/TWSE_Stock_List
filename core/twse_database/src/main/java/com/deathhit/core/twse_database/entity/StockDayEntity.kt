package com.deathhit.core.twse_database.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import com.deathhit.core.twse_database.Column

@Entity(primaryKeys = [Column.CODE])
data class StockDayEntity(
    @ColumnInfo(name = Column.CHANGE) val change: Double,
    @ColumnInfo(name = Column.CLOSING_PRICE) val closingPrice: Double,
    @ColumnInfo(name = Column.CODE) val code: String,
    @ColumnInfo(name = Column.HIGHEST_PRICE) val highestPrice: Double,
    @ColumnInfo(name = Column.LOWEST_PRICE) val lowestPrice: Double,
    @ColumnInfo(name = Column.NAME) val name: String,
    @ColumnInfo(name = Column.OPENING_PRICE) val openingPrice: Double,
    @ColumnInfo(name = Column.TRADE_VALUE) val tradeValue: Long,
    @ColumnInfo(name = Column.TRADE_VOLUME) val tradeVolume: Long,
    @ColumnInfo(name = Column.TRANSACTION_COUNT) val transactionCount: Int
)
