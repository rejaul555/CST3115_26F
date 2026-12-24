package com.cst3115.enterprise.week6demotest


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PostAdapter: RecyclerView.Adapter<PostAdapter.PostViewHolder>() {
    private var posts = emptyList<Post>()

    class  PostViewHolder(view: View): RecyclerView.ViewHolder(view){
        val titleTextView: TextView = view.findViewById(R.id.postTitle)
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PostViewHolder {
       val view = LayoutInflater.from(parent.context)
           .inflate(R.layout.post_item, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: PostViewHolder,
        position: Int
    ) {
        val post = posts[position]
        holder.titleTextView.text = post.body
    }

    override fun getItemCount() = posts.size

    fun setPosts (newPosts: List<Post>){
        posts = newPosts
        notifyDataSetChanged()
    }


}