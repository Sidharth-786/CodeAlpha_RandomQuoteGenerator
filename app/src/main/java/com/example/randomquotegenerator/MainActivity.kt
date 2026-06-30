package com.example.randomquotegenerator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var quoteText: TextView
    private lateinit var authorText: TextView
    private lateinit var newQuoteButton: Button

    private val quotes = listOf(
        Quote("Success is not final. Failure is not fatal.", "Winston Churchill"),
        Quote("Believe you can and you're halfway there.", "Theodore Roosevelt"),
        Quote("Dream big and dare to fail.", "Norman Vaughan"),
        Quote("Stay hungry. Stay foolish.", "Steve Jobs"),
        Quote("Be yourself; everyone else is already taken.", "Oscar Wilde"),
        Quote("Do what you can, with what you have.", "Theodore Roosevelt")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        quoteText = findViewById(R.id.quote)
        authorText = findViewById(R.id.author)
        newQuoteButton = findViewById(R.id.btn)

        showRandomQuote()

        newQuoteButton.setOnClickListener {
            showRandomQuote()
        }
    }

    private fun showRandomQuote() {
        val randomQuote = quotes.random()

        quoteText.text = "\"${randomQuote.text}\""
        authorText.text = "- ${randomQuote.author}"
    }
}