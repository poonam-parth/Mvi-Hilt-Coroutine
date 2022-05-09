package com.example.mvi_hilt_coroutine.list

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mvi_hilt_coroutine.R
import com.example.mvi_hilt_coroutine.data.network.Article
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Dispatchers.Main
import kotlinx.coroutines.withContext

class NewsAdapter(private var articles: List<Article>) :
    RecyclerView.Adapter<NewsAdapter.ViewHolder>() {

    private var listener: OnNewsItemClickedListener? = null

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitleValue = view.findViewById<TextView>(R.id.tvTitleValue)
        val tvAuthorValue = view.findViewById<TextView>(R.id.tvAuthorValue)
        val tvDesc = view.findViewById<TextView>(R.id.tvDesc)
        val imageView = view.findViewById<ImageView>(R.id.imageView)
        val root = view.findViewById<ConstraintLayout>(R.id.root)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.view_news, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.tvTitleValue.text = articles[position].title
        holder.tvAuthorValue.text = articles[position].author
        holder.tvDesc.text = articles[position].desc
        Glide.with(holder.imageView.context)
            .load(articles[position].urlToImage)
            .placeholder(R.color.grey_light)
            .into(holder.imageView)
        holder.root.setOnClickListener {
            listener?.onItemClicked(articles[position].url ?: "")
        }
    }

    override fun getItemCount(): Int {
        return articles.size
    }


    suspend fun updateNewsDiff(list: List<Article>) {
        withContext(Dispatchers.IO) {
            val diffCallback = DiffNewsUtil(articles, list)
            val diffResult = DiffUtil.calculateDiff(diffCallback)
            updateNews(list, diffResult)
        }
    }

    private suspend fun updateNews(list: List<Article>, diffResult: DiffUtil.DiffResult) {
        withContext(Main) {
            val mutableList = mutableListOf<Article>()
            mutableList.addAll(list)
            articles = mutableList
            diffResult.dispatchUpdatesTo(this@NewsAdapter)
        }
    }

    fun setClickListener(listener: OnNewsItemClickedListener) {
        this.listener = listener
    }

    interface OnNewsItemClickedListener {
        fun onItemClicked(url: String)
    }
}