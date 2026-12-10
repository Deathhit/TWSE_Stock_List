package com.deathhit.feature.stock_detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle

class StockDetailFragment : DialogFragment() {
    private val viewModel: StockDetailViewModel by viewModels {
        StockDetailViewModel.createViewModelFactory(
            arguments = requireArguments().get(KEY_ARGUMENTS) as StockDetailViewModel.Arguments
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = ComposeView(context = requireContext()).apply {
        setContent {
            val stock by viewModel.stockFlow.collectAsStateWithLifecycle()

            StockDetailView(item = stock)
        }
    }

    companion object {
        private const val TAG = "StockDetailFragment"
        private const val KEY_ARGUMENTS = "$TAG.KEY_STATE"

        fun createArgs(code: Int) = Bundle().apply {
            putParcelable(
                KEY_ARGUMENTS, StockDetailViewModel.Arguments(
                    code = code
                )
            )
        }
    }
}