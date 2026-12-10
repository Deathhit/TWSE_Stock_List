package com.deathhit.feature.twse.stock_list

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.deathhit.feature.twse.stock_list.databinding.FragmentStockOrderSettingBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class StockOrderSettingFragment: BottomSheetDialogFragment() {
    private val binding get() = _binding!!
    private var _binding: FragmentStockOrderSettingBinding? = null

    private val viewModel: StockOrderSettingViewModel by viewModels {
        StockOrderSettingViewModel.createViewModelFactory()
    }

    private val stockOrderListAdapter get() = _stockOrderListAdapter!!
    private var _stockOrderListAdapter: StockOrderListAdapter? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View =
        FragmentStockOrderSettingBinding.inflate(inflater, container, false)
            .also { _binding = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        with(binding.recyclerView) {
            adapter = createStockOrderAdapter().also { _stockOrderListAdapter = it }
            setHasFixedSize(true)
        }

        configureEdgeToEdge()

        bindViewModelState()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding.recyclerView.adapter = null

        _binding = null
        _stockOrderListAdapter = null
    }

    private fun bindViewModelState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.stockOrderListFlow.collectLatest {
                        stockOrderListAdapter.submitList(it)
                    }
                }
            }
        }
    }

    private fun configureEdgeToEdge() {
        ViewCompat.setOnApplyWindowInsetsListener(requireView()) { root, windowInsets ->
            val insets = windowInsets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )

            root.updatePadding(
                left = insets.left,
                right = insets.right,
                top = insets.top
            )

            binding.recyclerView.updatePadding(
                bottom = insets.bottom
            )

            WindowInsetsCompat.CONSUMED
        }
    }

    private fun createStockOrderAdapter() =
        StockOrderListAdapter {
            viewModel.setStockOrder(it.order)
        }
}