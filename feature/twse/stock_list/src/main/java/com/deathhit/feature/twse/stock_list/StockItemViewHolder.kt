package com.deathhit.feature.twse.stock_list

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.recyclerview.widget.RecyclerView
import com.deathhit.domain.twse.model.StockDO

class StockItemViewHolder(
    composeView: ComposeView,
    private val onClickItem: (StockDO) -> Unit
): RecyclerView.ViewHolder(composeView) {
    private var item by mutableStateOf<StockDO?>(null)

    init {
        composeView.setViewCompositionStrategy(
            ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
        )
        composeView.setContent {
            val item = item ?: return@setContent

            StockItemView(item = item, onClickItem = onClickItem)
        }
    }

    fun bind(item: StockDO) {
        this@StockItemViewHolder.item = item
    }
}