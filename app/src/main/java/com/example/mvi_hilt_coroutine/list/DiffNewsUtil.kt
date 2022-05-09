package com.example.mvi_hilt_coroutine.list

import androidx.recyclerview.widget.DiffUtil
import com.example.mvi_hilt_coroutine.data.network.Article

class DiffNewsUtil(private val oldList : List<Article>, private val newList : List<Article>) : DiffUtil.Callback() {
    override fun getOldListSize(): Int {
        return oldList.size
    }

    override fun getNewListSize(): Int {
        return newList.size
    }

    override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
       return oldList[oldItemPosition].title == newList[newItemPosition].title
    }

    override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
        return (oldList[oldItemPosition].author == newList[newItemPosition].author &&
                oldList[oldItemPosition].desc == newList[newItemPosition].desc)
    }
}