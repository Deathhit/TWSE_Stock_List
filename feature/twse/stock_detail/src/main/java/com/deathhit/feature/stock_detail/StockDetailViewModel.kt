package com.deathhit.feature.stock_detail

import android.os.Parcelable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.deathhit.core.singleton.Singleton
import com.deathhit.domain.twse.StockRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.parcelize.Parcelize

class StockDetailViewModel(
    arguments: Arguments,
    stockRepository: StockRepository
) : ViewModel() {
    val stockFlow = stockRepository.getStockFlow(code = arguments.code).stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = null
    )

    companion object {
        internal fun createViewModelFactory(arguments: Arguments) = viewModelFactory {
            initializer {
                StockDetailViewModel(
                    arguments = arguments,
                    stockRepository = Singleton.get(clazz = StockRepository::class),
                )
            }
        }
    }

    @Parcelize
    data class Arguments(val code: Int) : Parcelable
}