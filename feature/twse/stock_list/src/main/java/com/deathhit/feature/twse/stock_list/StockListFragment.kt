package com.deathhit.feature.twse.stock_list

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.deathhit.feature.twse.stock_list.databinding.FragmentStockListBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class StockListFragment : Fragment() {
    var callback: Callback? = null

    private val binding get() = _binding!!
    private var _binding: FragmentStockListBinding? = null

    private val viewModel: StockListViewModel by viewModels {
        StockListViewModel.createViewModelFactory()
    }

    private val stockListAdapter get() = _stockListAdapter!!
    private var _stockListAdapter: StockListAdapter? = null

    private val stockOrderSettingFragment
        get() = childFragmentManager.findFragmentByTag(
            TAG_STOCK_ORDER_SETTING
        ) as StockOrderSettingFragment?

    private val onClickMenuItemListener = Toolbar.OnMenuItemClickListener { item ->
        when (item.itemId) {
            R.id.action_sort -> {
                stockOrderSettingFragment
                    ?: run {
                        StockOrderSettingFragment()
                            .show(childFragmentManager, TAG_STOCK_ORDER_SETTING)
                    }

                true
            }

            else -> false
        }
    }

    private val onSwipeRefreshListener =
        SwipeRefreshLayout.OnRefreshListener { viewModel.fetchStocks(isForcedFetch = true) }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View =
        FragmentStockListBinding.inflate(inflater, container, false)
            .also { _binding = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        with(binding.recyclerView) {
            adapter = createStockListAdapter().also { _stockListAdapter = it }
            setHasFixedSize(true)
        }
        with(binding.toolbar) {
            title = getString(context.applicationInfo.labelRes)
        }

        configureEdgeToEdge()

        bindViewModelState()
    }

    override fun onResume() {
        super.onResume()
        with(binding) {
            swipeRefreshLayout.setOnRefreshListener(onSwipeRefreshListener)
            toolbar.setOnMenuItemClickListener(onClickMenuItemListener)
        }

        viewModel.fetchStocks()
    }

    override fun onPause() {
        super.onPause()
        with(binding) {
            swipeRefreshLayout.setOnRefreshListener(null)
            toolbar.setOnMenuItemClickListener(null)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding.recyclerView.adapter = null

        _binding = null
        _stockListAdapter = null
    }

    private fun bindViewModelState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.stateFlow.map { it.actions }.distinctUntilChanged()
                        .collectLatest { actions ->
                            actions.forEach { action ->
                                when (action) {
                                    is StockListViewModel.State.Action.ShowError -> Toast.makeText(
                                        requireContext(), action.message,
                                        Toast.LENGTH_LONG
                                    ).show()
                                }

                                viewModel.onAction(action)
                            }
                        }
                }

                launch {
                    viewModel.stateFlow.map { it.isFetchingData }.distinctUntilChanged()
                        .collectLatest { isFetchingData ->
                            binding.swipeRefreshLayout.isRefreshing = isFetchingData
                        }
                }

                launch {
                    viewModel.stockListFlow.collectLatest {
                        stockListAdapter.submitList(it) {
                            binding.recyclerView.scrollToPosition(0)
                        }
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

    private fun createStockListAdapter() =
        StockListAdapter {
            callback?.onGoToDetail(it.code)
        }

    interface Callback {
        fun onGoToDetail(code: Int)
    }

    companion object {
        private const val TAG = "StockListFragment"
        private const val TAG_STOCK_ORDER_SETTING = "$TAG.STOCK_ORDER_SETTING"
    }
}