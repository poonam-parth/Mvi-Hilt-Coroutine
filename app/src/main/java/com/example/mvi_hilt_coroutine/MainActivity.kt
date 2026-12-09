package com.example.mvi_hilt_coroutine

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Menu
import android.view.View
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DividerItemDecoration
import com.example.mvi_hilt_coroutine.base.BaseActivity
import com.example.mvi_hilt_coroutine.data.network.Article
import com.example.mvi_hilt_coroutine.databinding.ActivityMainBinding
import com.example.mvi_hilt_coroutine.list.NewsAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.launch


@AndroidEntryPoint
class MainActivity :
    BaseActivity<MainContract.Intent, MainContract.State, MainContract.ViewEvents, MainContract.PartialStates, MainViewModel>(),
    NewsAdapter.OnNewsItemClickedListener {

    override val viewModel by lazy { ViewModelProvider(this)[MainViewModel::class.java] }

    private val viewBinding by lazy { ActivityMainBinding.inflate(layoutInflater) }

    lateinit var newsAdapter: NewsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(viewBinding.root)
        setSupportActionBar(viewBinding.toolbar)
        initRecycleView()
        setClickListener()
    }

    private fun setClickListener() {
        viewBinding.refresh.setOnRefreshListener {
            pushIntent(MainContract.Intent.PullToRefresh)
        }
    }

    private fun initRecycleView() {
        newsAdapter = NewsAdapter(emptyList())
        viewBinding.rvNews.adapter = newsAdapter
        val dividerItemDecoration = DividerItemDecoration(this, DividerItemDecoration.VERTICAL);
        viewBinding.rvNews.addItemDecoration(dividerItemDecoration)
        newsAdapter.setClickListener(this)
    }

    override fun render(state: MainContract.State) {
        viewBinding.refresh.isRefreshing = state.pullToRefresh
        setStatus(state.statusMessage)
        setArticleList(state.articles)
    }

    fun setStatus(status: String) {
        viewBinding.statusMessage.visibility = if (status.isNotEmpty()) View.VISIBLE else View.GONE
        if (status.isNotEmpty()) {
            viewBinding.statusMessage.text = status
        }
    }

    fun setArticleList(article: List<Article>) {
        if (article.isNotEmpty()) {
            viewBinding.rvNews.visibility = View.VISIBLE
            lifecycleScope.launch {
                newsAdapter.updateNewsDiff(article)
            }
        } else {
            viewBinding.rvNews.visibility = View.GONE
            setStatus(getString(R.string.no_articles))
        }
    }

    override fun userIntents(): Flow<MainContract.Intent> {
        return merge(
            flow { emit(MainContract.Intent.LoadData) }
        )
    }


    override fun handleViewEvent(viewevent: MainContract.ViewEvents) {

    }

    override fun onItemClicked(url: String) {
        val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(browserIntent)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }


}