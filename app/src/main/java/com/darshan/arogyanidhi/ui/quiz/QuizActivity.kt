package com.darshan.arogyanidhi.ui.quiz

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.darshan.arogyanidhi.ArogyaNidhiApp
import com.darshan.arogyanidhi.R
import com.darshan.arogyanidhi.model.QuestionAnswers
import com.darshan.arogyanidhi.ui.AppViewModelFactory
import com.darshan.arogyanidhi.ui.result.ResultActivity

class QuizActivity : AppCompatActivity() {

    private val viewModel: QuizViewModel by viewModels {
        AppViewModelFactory((application as ArogyaNidhiApp).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        val occupationSpinner: Spinner = findViewById(R.id.occupationSpinner)
        val districtSpinner: Spinner = findViewById(R.id.districtSpinner)

        val occupations = listOf(
            "farmer", "agricultural laborer", "fisherman", "weaver", "daily wage worker", "private employee", "other"
        )
        val districts = listOf("Bengaluru", "Mysuru", "Hubballi", "Belagavi", "Mangaluru")

        occupationSpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, occupations)
        districtSpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, districts)

        val submitButton: Button = findViewById(R.id.submitButton)
        submitButton.setOnClickListener {
            val income = findViewById<EditText>(R.id.incomeInput).text.toString().toIntOrNull()
            val familySize = findViewById<EditText>(R.id.familySizeInput).text.toString().toIntOrNull()
            val age = findViewById<EditText>(R.id.ageInput).text.toString().toIntOrNull()
            val bplGroup = findViewById<RadioGroup>(R.id.bplRadioGroup)

            if (income == null || familySize == null || age == null) {
                Toast.makeText(this, "Please fill all numeric fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedBpl = when (bplGroup.checkedRadioButtonId) {
                R.id.bplYes -> true
                R.id.bplNo -> false
                else -> null
            }

            if (selectedBpl == null) {
                Toast.makeText(this, "Please select BPL status", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val answers = QuestionAnswers(
                incomeAnnual = income,
                hasBplCard = selectedBpl,
                familySize = familySize,
                age = age,
                occupation = occupationSpinner.selectedItem.toString(),
                district = districtSpinner.selectedItem.toString()
            )
            viewModel.submitAnswers(answers)
        }

        viewModel.submissionDone.observe(this) { done ->
            if (done) {
                startActivity(Intent(this, ResultActivity::class.java))
                viewModel.clearSubmissionFlag()
            }
        }
    }
}
