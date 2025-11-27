package com.example.handcricketgame

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.handcricketgame.databinding.ActivityGameBinding

class GameActivity : AppCompatActivity() {
    private lateinit var binding:ActivityGameBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityGameBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.button1.setOnClickListener{

        }
        binding.button2.setOnClickListener{
    }
        binding.button3.setOnClickListener{

        }
        binding.button4.setOnClickListener{

        }
        binding.button5.setOnClickListener{

        }
        binding.button6.setOnClickListener{

        }
        binding.button7.setOnClickListener{

        }
        binding.button8.setOnClickListener{

        }


}