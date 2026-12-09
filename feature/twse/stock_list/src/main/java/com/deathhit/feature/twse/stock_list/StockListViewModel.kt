package com.deathhit.feature.twse.stock_list

import android.os.Parcelable
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.deathhit.core.singleton.Singleton
import com.deathhit.domain.twse.StockRepository
import com.deathhit.domain.twse.type.StockOrder
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.parcelize.Parcelize

@OptIn(ExperimentalCoroutinesApi::class)
class StockListViewModel(
    savedStateHandle: SavedStateHandle,
    private val stockRepository: StockRepository
) : ViewModel() {
    private val _stateFlow = MutableStateFlow(savedStateHandle[KEY_STATE] ?: State())
    val stateFlow = _stateFlow.asStateFlow()

    val stockListFlow =
        stateFlow.flatMapLatest { state -> stockRepository.getStockListFlow(stockOrder = state.stockOrder) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = emptyList()
            )

    private var fetchStocksJob: Job? = null

    fun fetchStocks(isForcedFetch: Boolean = false) {
        if (!isForcedFetch && stateFlow.value.isDataFetched)
            return

        _stateFlow.update { state ->
            state.copy(
                isFetchingData = true
            )
        }

        fetchStocksJob?.cancel()

        val coroutineExceptionHandler = CoroutineExceptionHandler { _, throwable ->
            _stateFlow.update { state ->
                state.copy(
                    actions = state.actions + State.Action.ShowError(
                        message = throwable.message ?: "Failed to fetch stocks!"
                    )
                )
            }
        }

        fetchStocksJob = viewModelScope.launch(coroutineExceptionHandler) {
            stockRepository.fetchStocks()

            _stateFlow.update { state ->
                state.copy(
                    isDataFetched = true,
                    isFetchingData = false
                )
            }
        }
    }

    fun onAction(action: State.Action) {
        _stateFlow.update { state ->
            state.copy(actions = state.actions - action)
        }
    }

    fun setStockOrder(value: StockOrder) {
        _stateFlow.update { state ->
            state.copy(stockOrder = value)
        }
    }

    companion object {
        private const val TAG = "StockListViewModel"
        private const val KEY_STATE = "$TAG.KEY_STATE"

        internal fun createViewModelFactory() = viewModelFactory {
            initializer {
                val savedStateHandle = createSavedStateHandle()

                StockListViewModel(
                    stockRepository = Singleton.get(clazz = StockRepository::class),
                    savedStateHandle = savedStateHandle
                )
            }
        }
    }

    @Parcelize
    data class State(
        val actions: List<Action> = emptyList(),
        val isDataFetched: Boolean = false,
        val isFetchingData: Boolean = false,
        val stockOrder: StockOrder = StockOrder.BY_CODE_ASC
    ) : Parcelable {
        sealed interface Action : Parcelable {
            @Parcelize
            data class ShowError(val message: String) : Action
        }
    }
}