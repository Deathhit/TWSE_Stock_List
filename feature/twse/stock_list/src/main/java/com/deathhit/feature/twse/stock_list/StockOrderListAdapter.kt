package com.deathhit.feature.twse.stock_list

import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter

class StockOrderListAdapter(private val onClickItem: (StockOrderItem) -> Unit) :
    ListAdapter<StockOrderItem, StockOrderItemViewHolder>(comparator) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): StockOrderItemViewHolder = StockOrderItemViewHolder(
        composeView = ComposeView(context = parent.context),
        onClickItem = onClickItem
    )

    override fun onBindViewHolder(
        holder: StockOrderItemViewHolder,
        position: Int
    ) {
        holder.bind(item = getItem(position))
    }

    companion object {
        private const val KEY_IS_SELECTED = "KEY_IS_SELECTED"

        private val comparator = object : DiffUtil.ItemCallback<StockOrderItem>() {
            override fun areItemsTheSame(
                oldItem: StockOrderItem,
                newItem: StockOrderItem
            ): Boolean =
                oldItem.order == newItem.order

            override fun areContentsTheSame(
                oldItem: StockOrderItem,
                newItem: StockOrderItem
            ): Boolean =
                oldItem == newItem

            override fun getChangePayload(oldItem: StockOrderItem, newItem: StockOrderItem): Any? {
                val diff = mutableListOf<String>()

                if (oldItem.isSelected != newItem.isSelected) diff.add(KEY_IS_SELECTED)

                return diff.ifEmpty { super.getChangePayload(oldItem, newItem) }
            }
        }
    }
}