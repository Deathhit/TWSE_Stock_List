package com.deathhit.core.twse_database.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import com.deathhit.core.twse_database.Column

@Entity(primaryKeys = [Column.CODE])
data class BWIBBUEntity(
    @ColumnInfo(name = Column.CODE) val code: String,
    @ColumnInfo(name = Column.DIVIDEND_YIELD) val dividedYield: String,
    @ColumnInfo(name = Column.NAME) val name: String,
    @ColumnInfo(name = Column.PB_RATIO) val pbRatio: String,
    @ColumnInfo(name = Column.PE_RATIO) val peRatio: String
)
