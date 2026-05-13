package com.darshan.arogyanidhi.ui.result

import android.os.Bundle
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.darshan.arogyanidhi.ArogyaNidhiApp
import com.darshan.arogyanidhi.R
import com.darshan.arogyanidhi.ui.AppViewModelFactory

class ResultActivity : AppCompatActivity() {

    private val viewModel: ResultViewModel by viewModels {
        AppViewModelFactory((application as ArogyaNidhiApp).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val messageText: TextView = findViewById(R.id.messageText)
        val schemesText: TextView = findViewById(R.id.schemesText)
        val checklistText: TextView = findViewById(R.id.checklistText)

        viewModel.resultText.observe(this) { messageText.text = it }
        viewModel.schemesText.observe(this) { schemesText.text = it }
        viewModel.checklistText.observe(this) { checklistText.text = it }

        viewModel.loadLatestResult()
    }
}
