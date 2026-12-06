package com.deathhit.core.twse_database.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import com.deathhit.core.twse_database.Column

@Entity(primaryKeys = [Column.CODE])
data class StockDayAvgEntity(
    @ColumnInfo(name = Column.CLOSING_PRICE) val closingPrice: Double,
    @ColumnInfo(name = Column.CODE) val code: String,
    @ColumnInfo(name = Column.MONTHLY_AVERAGE_PRICE) val monthlyAvgPrice: Double,
    @ColumnInfo(name = Column.NAME) val name: String
)
