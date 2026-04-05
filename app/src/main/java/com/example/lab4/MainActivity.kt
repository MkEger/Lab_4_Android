package com.example.lab4

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

class MainActivity : AppCompatActivity() {

    private var player: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etUrl = findViewById<EditText>(R.id.etUrl)
        val btnPickFile = findViewById<Button>(R.id.btnPickFile)
        val btnPlayInternet = findViewById<Button>(R.id.btnPlayInternet)
        val btnPlay = findViewById<Button>(R.id.btnPlay)
        val btnPause = findViewById<Button>(R.id.btnPause)
        val btnStop = findViewById<Button>(R.id.btnStop)
        val playerView = findViewById<PlayerView>(R.id.playerView)

        player = ExoPlayer.Builder(this).build()
        playerView.player = player

        val filePicker = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            if (uri != null) {
                val mediaItem = MediaItem.fromUri(uri)
                player?.setMediaItem(mediaItem)
                player?.prepare()
                player?.play()
            }
        }


        btnPickFile.setOnClickListener {
            filePicker.launch("*/*")
        }


        btnPlayInternet.setOnClickListener {
            val url = etUrl.text.toString()


            if (url.isNotEmpty()) {
                val mediaItem = MediaItem.fromUri(url)
                player?.setMediaItem(mediaItem)
                player?.prepare()
                player?.play()
            } else {

                Toast.makeText(this, "Будь ласка, вставте посилання!", Toast.LENGTH_SHORT).show()
            }
        }


        btnPlay.setOnClickListener {
            player?.play()
        }

        btnPause.setOnClickListener {
            player?.pause()
        }

        btnStop.setOnClickListener {
            player?.stop()
            player?.clearMediaItems()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        player?.release()
    }
}