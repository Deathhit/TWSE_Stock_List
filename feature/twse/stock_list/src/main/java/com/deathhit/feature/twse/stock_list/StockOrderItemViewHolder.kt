package com.deathhit.feature.twse.stock_list

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.recyclerview.widget.RecyclerView

class StockOrderItemViewHolder(
    composeView: ComposeView,
    private val onClickItem: (StockOrderItem) -> Unit
) : RecyclerView.ViewHolder(composeView) {
    private var item by mutableStateOf<StockOrderItem?>(null)

    init {
        composeView.setViewCompositionStrategy(
            ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
        )
        composeView.setContent {
            val item = item ?: return@setContent

            StockOrderItemView(item = item, onClickItem = onClickItem)
        }
    }

    fun bind(item: StockOrderItem) {
        this.item = item
    }
}