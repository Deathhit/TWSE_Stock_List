package com.deathhit.feature.twse.stock_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.deathhit.core.singleton.Singleton
import com.deathhit.domain.twse.StockRepository
import com.deathhit.domain.twse.type.StockOrder
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class StockOrderSettingViewModel(
    private val stockRepository: StockRepository
) : ViewModel() {
    val stockOrderListFlow = stockRepository.getStockOrderFlow().map { selectedOrder ->
        stockOrderList.map { StockOrderItem(isSelected = selectedOrder == it, order = it) }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = emptyList()
    )

    fun setStockOrder(value: StockOrder) {
        viewModelScope.launch {
            stockRepository.setStockOrder(value)
        }
    }

    companion object {
        private val stockOrderList = listOf(StockOrder.BY_CODE_DESC, StockOrder.BY_CODE_ASC)

        internal fun createViewModelFactory() = viewModelFactory {
            initializer {
                StockOrderSettingViewModel(
                    stockRepository = Singleton.get(clazz = StockRepository::class),
                )
            }
        }
    }
}