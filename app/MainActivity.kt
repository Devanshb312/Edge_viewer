package com.edgeviewer

import android.Manifest
import android.os.Bundle
import android.view.TextureView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    external fun processFrame(frame: ByteArray, width: Int, height: Int): ByteArray

    private lateinit var cameraHandler: CameraHandler

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        System.loadLibrary("native-lib")

        val textureView: TextureView = findViewById(R.id.textureView)
        cameraHandler = CameraHandler(this, textureView)
        cameraHandler.startCamera { frame, width, height ->
            val processed = processFrame(frame, width, height)
            // TODO: Send processed bytes to GL renderer (upload to texture)
        }
    }
}
