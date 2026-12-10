package com.deathhit.app.twse_stock_list

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import com.deathhit.app.twse_stock_list.databinding.ActivityMainBinding
import com.deathhit.feature.stock_detail.StockDetailFragment
import com.deathhit.feature.twse.stock_list.StockListFragment

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private val navController by lazy {
        findNavController(R.id.container)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        configureFragmentCallbacks()

        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater).apply {
            setContentView(root)
        }
    }

    private fun configureFragmentCallbacks() {
        supportFragmentManager.addFragmentOnAttachListener { _, hostFragment ->
            when (hostFragment) {
                is NavHostFragment -> hostFragment.childFragmentManager.addFragmentOnAttachListener { _, fragment ->
                    when (fragment) {
                        is StockListFragment -> fragment.callback =
                            object : StockListFragment.Callback {
                                override fun onGoToDetail(code: Int) {
                                    navController.navigate(
                                        R.id.fragment_stockDetail,
                                        StockDetailFragment.createArgs(code)
                                    )
                                }
                            }
                    }
                }
            }
        }
    }
}