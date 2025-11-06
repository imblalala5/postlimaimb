package com.example.postlimaimb

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.postlimaimb.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var postAdapter: PostAdapter
    private lateinit var storyAdapter: StoryAdapter
    private val postList = mutableListOf<Post>()

    private val addPostLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                val data = result.data
                val nama = data?.getStringExtra("nama") ?: ""
                val caption = data?.getStringExtra("caption") ?: ""
                val imageUri = data?.getStringExtra("imageUri") ?: ""
                val uri = Uri.parse(imageUri)

                postList.add(0, Post(uri, nama, uri, caption))
                postAdapter.notifyItemInserted(0)
                binding.postRecyclerView.scrollToPosition(0)
            }
        }

    private val editPostLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val data = result.data
                val newCaption = data?.getStringExtra("newCaption") ?: ""
                val newImageUri = data?.getStringExtra("newImageUri") ?: ""
                val position = data?.getIntExtra("position", -1) ?: -1

                if (position != -1) {
                    val post = postList[position]
                    post.caption = newCaption
                    post.postImageUri =
                        if (newImageUri.isNotEmpty()) Uri.parse(newImageUri) else post.postImageUri
                    postAdapter.notifyItemChanged(position)
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAddPost.setOnClickListener {
            val intent = Intent(this, AddPostActivity::class.java)
            addPostLauncher.launch(intent)
        }

        val storyList = listOf(
            Story(R.drawable.imb, "imb"),
            Story(R.drawable.hy, "hy"),
            Story(R.drawable.jh, "jh"),
            Story(R.drawable.jw, "jw"),
            Story(R.drawable.ys, "ys"),
            Story(R.drawable.hr, "hr"),
            Story(R.drawable.jk, "jk"),
            Story(R.drawable.asa, "asa")
        )

        // ✅ Setup adapter untuk Story
        storyAdapter = StoryAdapter(storyList)
        binding.storyRecyclerView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.storyRecyclerView.adapter = storyAdapter

        postList.addAll(
            listOf(
                Post(
                    Uri.parse("android.resource://$packageName/${R.drawable.imb}"),
                    "imblalalala",
                    Uri.parse("android.resource://$packageName/${R.drawable.imb}"),
                    "Like a snowwhite"
                ),
                Post(
                    Uri.parse("android.resource://$packageName/${R.drawable.hy}"),
                    "choihyunsuk",
                    Uri.parse("android.resource://$packageName/${R.drawable.hy}"),
                    "seven chill"
                ),
                Post(
                    Uri.parse("android.resource://$packageName/${R.drawable.jh}"),
                    "jihoon",
                    Uri.parse("android.resource://$packageName/${R.drawable.jh}"),
                    "New Photosshoot!!"
                ),
                Post(
                    Uri.parse("android.resource://$packageName/${R.drawable.jw}"),
                    "junghwan",
                    Uri.parse("android.resource://$packageName/${R.drawable.jw}"),
                    "uri maknae"
                )
            )
        )

        postAdapter = PostAdapter(
            postList,
            onEdit = { post, position ->
                val intent = Intent(this, EditPostActivity::class.java)
                intent.putExtra("position", position)
                intent.putExtra("imageUri", post.postImageUri.toString())
                intent.putExtra("caption", post.caption)
                editPostLauncher.launch(intent)
            },
            onDelete = { position ->
                postList.removeAt(position)
                postAdapter.notifyItemRemoved(position)
            }
        )

        binding.postRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.postRecyclerView.adapter = postAdapter

        binding.postRecyclerView.isNestedScrollingEnabled = true
        binding.postRecyclerView.setHasFixedSize(true)
        binding.storyRecyclerView.isNestedScrollingEnabled = false
    }
}
