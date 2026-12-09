package com.deathhit.feature.twse.stock_list

import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.deathhit.domain.twse.model.StockDO

class StockListAdapter(private val onClickItem: (StockDO) -> Unit) :
    ListAdapter<StockDO, StockItemViewHolder>(comparator) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): StockItemViewHolder = StockItemViewHolder(
        composeView = ComposeView(context = parent.context),
        onClickItem = onClickItem
    )

    override fun onBindViewHolder(
        holder: StockItemViewHolder,
        position: Int
    ) {
        holder.bind(item = getItem(position))
    }

    companion object {
        private val comparator = object : DiffUtil.ItemCallback<StockDO>() {
            override fun areItemsTheSame(oldItem: StockDO, newItem: StockDO): Boolean =
                oldItem.code == newItem.code

            override fun areContentsTheSame(oldItem: StockDO, newItem: StockDO): Boolean =
                oldItem == newItem
        }
    }
}