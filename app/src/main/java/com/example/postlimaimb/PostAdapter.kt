package com.example.postlimaimb

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.ImageButton
import android.widget.PopupMenu
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class PostAdapter(private val postList: MutableList<Post>,
                  private val onEdit: (Post, Int) -> Unit,
                  private val onDelete: (Int) -> Unit) :
    RecyclerView.Adapter<com.example.postlimaimb.PostAdapter.PostViewHolder>() {

    class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val profileImage: ImageView = itemView.findViewById(R.id.profileImage)
        val username: TextView = itemView.findViewById(R.id.username)
        val postImage: ImageView = itemView.findViewById(R.id.postImage)
        val caption: TextView = itemView.findViewById(R.id.caption)
        val btnMore: ImageView = itemView.findViewById(R.id.btnMore)  // ✅ ini tambahan
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = postList[position]

        Glide.with(holder.itemView.context).load(post.profileImageUri).into(holder.profileImage)
        Glide.with(holder.itemView.context).load(post.postImageUri).into(holder.postImage)

        holder.username.text = post.username
        holder.caption.text = post.caption

        holder.btnMore.setOnClickListener {
            val popup = PopupMenu(holder.itemView.context, holder.btnMore)
            popup.menuInflater.inflate(R.menu.menu_post_options, popup.menu)

            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.editPost -> {
                        onEdit(post, position)
                        true
                    }

                    R.id.deletePost -> {
                        onDelete(position)
                        true
                    }

                    else -> false
                }
            }
            popup.show()
        }
    }


    override fun getItemCount() = postList.size

    private fun showPopupMenu(holder: PostViewHolder, post: Post) {
        val popup = PopupMenu(holder.itemView.context, holder.btnMore)
        popup.inflate(R.menu.menu_post_options)
        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_edit -> {
                    true
                }

                R.id.action_delete -> {
                    true
                }

                else -> false
            }
        }
        popup.show()
    }
}
