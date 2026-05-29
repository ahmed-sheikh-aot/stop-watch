package com.example.stop_watch

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.stop_watch.databinding.ActivityMainBinding
import kotlin.concurrent.timer

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    private var isRunning = false
    private var timerSeconds = 0

    private var handler = Handler(Looper.getMainLooper())
    private var runnable = object : Runnable {
        override fun run() {
            timerSeconds++;
            var hours = timerSeconds / 36000
            var minutes = (timerSeconds % 36000) / 60
            var seconds = timerSeconds % 60
            binding.time.text =  String.format("%02d:%02d:%02d",hours,minutes,seconds)
            handler.postDelayed(this,1000)
        }
    }
    private fun startTimer() {
        if(!isRunning) {
            isRunning = true;
            binding.start.isEnabled = false
            binding.stop.isEnabled = true
            binding.reset.isEnabled = true
            handler.postDelayed(runnable,1000)
        }
    }
    private fun stopTimer() {
        if(isRunning) {
            handler.removeCallbacks(runnable)
            binding.start.isEnabled = true
            binding.stop.isEnabled = false
            binding.reset.isEnabled = true
            binding.start.text = "Resume"
            isRunning = false
        }
    }
    private fun  resetTimer() {
        stopTimer()
        binding.time.text = "00:00:00"
        timerSeconds = 0
        binding.reset.isEnabled = false
        binding.start.text = "Start"

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.start.setOnClickListener {
            startTimer()
        }
        binding.stop.setOnClickListener {
            stopTimer()
        }
        binding.reset.setOnClickListener {
            resetTimer()
        }
    }
}