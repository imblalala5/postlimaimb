package com.example.postlimaimb

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.postlimaimb.databinding.ActivityAddPostBinding

class AddPostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddPostBinding
    private var selectedImageUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddPostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.imgPreview.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent, 100)
        }

        // Klik upload
        binding.btnUpload.setOnClickListener {
            val nama = binding.etNama.text.toString()
            val caption = binding.etCaption.text.toString()

            if (nama.isNotEmpty() && caption.isNotEmpty() && selectedImageUri != null) {
                val resultIntent = Intent()
                resultIntent.putExtra("nama", nama)
                resultIntent.putExtra("caption", caption)
                resultIntent.putExtra("imageUri", selectedImageUri.toString())
                setResult(Activity.RESULT_OK, resultIntent)
                finish()
            } else {
                binding.etNama.error = "Isi semua kolom"
                binding.etCaption.error = "Isi semua kolom"
            }
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100 && resultCode == RESULT_OK) {
            selectedImageUri = data?.data
            binding.imgPreview.setImageURI(selectedImageUri)
        }
    }
}
