package com.flashzakirow.app

import android.os.Bundle
import android.hardware.camera2.CameraCharacteristics
import android.hardware.camera2.CameraManager
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var cameraManager: CameraManager
    private lateinit var cameraId: String
    private var isFlashOn = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val flashButton = findViewById<Button>(R.id.flashButton)

        cameraManager = getSystemService(CAMERA_SERVICE) as CameraManager

        cameraId = cameraManager.cameraIdList.first {
            val characteristics = cameraManager.getCameraCharacteristics(it)
            characteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE) == true
        }

        flashButton.setOnClickListener {
            isFlashOn = !isFlashOn

            cameraManager.setTorchMode(cameraId, isFlashOn)

            flashButton.text =
                if (isFlashOn) "FONARNI O‘CHIRISH"
                else "FONARNI YOQISH"
        }
    }

    override fun onDestroy() {
        if (isFlashOn) {
            cameraManager.setTorchMode(cameraId, false)
        }
        super.onDestroy()
    }
}
