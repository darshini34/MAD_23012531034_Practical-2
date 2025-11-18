package com.example.yourprojectname// Replace with your package name

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.AlarmClock
import android.provider.MediaStore
import androidx.appcompat.app.AppCompatActivity
import com.example.yourprojectname.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set up click listeners for all buttons
        setupBrowseButton()
        setupCallButton()
        setupCallLogButton()
        setupGalleryButton()
        setupCameraButton()
        setupAlarmButton()
        setupLoginButton()
    }

    private fun setupBrowseButton() {
        binding.btnBrowse.setOnClickListener {
            val url = binding.etWebUrl.text.toString()
            if (url.isNotEmpty()) {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                startActivity(intent)
            }
        }
    }

    private fun setupCallButton() {
        binding.btnCall.setOnClickListener {
            val phoneNumber = binding.etPhoneNo.text.toString()
            if (phoneNumber.isNotEmpty()) {
                // Use ACTION_DIAL to open the dialer with the number pre-filled
                val intent = Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:$phoneNumber")
                }
                startActivity(intent)
            }
        }
    }

    private fun setupCallLogButton() {
        binding.btnCallLog.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.type = MediaStore.Calls.CONTENT_TYPE
            startActivity(intent)
        }
    }

    private fun setupGalleryButton() {
        binding.btnGallery.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            startActivity(intent)
        }
    }

    private fun setupCameraButton() {
        binding.btnCamera.setOnClickListener {
            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            startActivity(intent)
        }
    }

    private fun setupAlarmButton() {
        binding.btnAlarm.setOnClickListener {
            val intent = Intent(AlarmClock.ACTION_SET_ALARM)
            startActivity(intent)
        }
    }

    private fun setupLoginButton() {
        binding.btnLogin.setOnClickListener {
            // This is a placeholder for a new Activity.
            // You would replace 'LoginActivity::class.java' with your actual login activity class.
            // val intent = Intent(this, LoginActivity::class.java)
            // startActivity(intent)
        }
    }
}