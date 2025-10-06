package com.edgeviewer

import android.content.Context
import android.graphics.ImageFormat
import android.hardware.camera2.*
import android.media.ImageReader
import android.util.Size
import android.view.Surface
import android.view.TextureView

class CameraHandler(private val context: Context, private val textureView: TextureView) {
    private lateinit var cameraDevice: CameraDevice

    fun startCamera(onFrameReady: (ByteArray, Int, Int) -> Unit) {
        val manager = context.getSystemService(Context.CAMERA_SERVICE) as CameraManager
        val cameraId = manager.cameraIdList[0]
        manager.openCamera(cameraId, object : CameraDevice.StateCallback() {
            override fun onOpened(device: CameraDevice) {
                cameraDevice = device
                val reader = ImageReader.newInstance(640, 480, ImageFormat.YUV_420_888, 2)
                reader.setOnImageAvailableListener({ reader ->
                    val image = reader.acquireNextImage()
                    val buffer = image.planes[0].buffer
                    val data = ByteArray(buffer.remaining())
                    buffer.get(data)
                    onFrameReady(data, image.width, image.height)
                    image.close()
                }, null)

                val surface = Surface(textureView.surfaceTexture)
                val requestBuilder = device.createCaptureRequest(CameraDevice.TEMPLATE_PREVIEW)
                requestBuilder.addTarget(surface)
                requestBuilder.addTarget(reader.surface)
                device.createCaptureSession(listOf(surface, reader.surface), object : CameraCaptureSession.StateCallback() {
                    override fun onConfigured(session: CameraCaptureSession) {
                        session.setRepeatingRequest(requestBuilder.build(), null, null)
                    }
                    override fun onConfigureFailed(session: CameraCaptureSession) {}
                }, null)
            }
            override fun onDisconnected(device: CameraDevice) {}
            override fun onError(device: CameraDevice, error: Int) {}
        }, null)
    }
}
