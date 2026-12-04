package com.deathhit.core.twse_database.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import com.deathhit.core.twse_database.Column

@Entity(primaryKeys = [Column.CODE])
data class StockDayEntity(
    @ColumnInfo(name = Column.CHANGE) val change: String,
    @ColumnInfo(name = Column.CLOSING_PRICE) val closingPrice: String,
    @ColumnInfo(name = Column.CODE) val code: String,
    @ColumnInfo(name = Column.HIGHEST_PRICE) val highestPrice: String,
    @ColumnInfo(name = Column.LOWEST_PRICE) val lowestPrice: String,
    @ColumnInfo(name = Column.NAME) val name: String,
    @ColumnInfo(name = Column.OPENING_PRICE) val openingPrice: String,
    @ColumnInfo(name = Column.TRADE_VALUE) val tradeValue: String,
    @ColumnInfo(name = Column.TRADE_VOLUME) val tradeVolume: String,
    @ColumnInfo(name = Column.TRANSACTION_COUNT) val transactionCount: String
)
