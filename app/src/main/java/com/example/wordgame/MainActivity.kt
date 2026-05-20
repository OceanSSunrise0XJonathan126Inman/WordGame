package com.example.wordgame
import android.text.Html
import android.os.Bundle
import android.widget.*
import android.view.animation.AlphaAnimation
import android.view.animation.Animation
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    private val words = listOf(
        listOf("familia", "family", "I love my family", "Yo amo mi familia", "noun"),
        listOf("nación", "nation", "This is my nation", "Esta es mi nación", "noun"),
        listOf("música", "music", "Music is very important", "La música es muy importante", "noun"),
        listOf("importante", "important", "This is important", "Esto es importante", "adj"),
        listOf("diferente", "different", "We are different people", "Somos personas diferentes", "adj"),
        listOf("delicioso", "delicious", "This food is delicious", "Esta comida es deliciosa", "adj")
    )
    private var currentWord = listOf("", "", "", "", "")
    private var explicitly = 0
    private var dailyCashBack = 0
    private var retakes = 3
    fun colorWord(word: String, type: String): String {
        val color = when (type) {
            "noun" -> "#1E88E5"
            "verb" -> "#43A047"
            "adj" -> "#FB8C00"
            else -> "#FFFFFF"
        }
        return "<font color='$color'>" + word + "</font>"
    }
    fun animateHighlight(view: TextView) {
        val blink = AlphaAnimation(0.35f, 1.0f)
        blink.duration = 350
        blink.repeatMode = Animation.REVERSE
        blink.repeatCount = 5
        view.startAnimation(blink)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.setBackgroundColor(0xFF101010.toInt())
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(32, 32, 32, 32)

        val wordText = TextView(this)
        val input = EditText(this)
        input.setTextColor(0xFFFFFFFF.toInt())
        val button = Button(this)
        button.setBackgroundColor(0xFF00BCD4.toInt())
        button.setTextColor(0xFF000000.toInt())
        button.layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        val nextButton = Button(this)
        nextButton.setBackgroundColor(0xFF4CAF50.toInt())
        nextButton.setTextColor(0xFF000000.toInt())
        nextButton.layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        val result = TextView(this)
        val explicitlyView = TextView(this)
        val dailyCashBackView = TextView(this)
        val retakesView = TextView(this)
        val sentenceEnView = TextView(this)
        val sentenceEsView = TextView(this)
        wordText.textSize = 30f
        result.textSize = 24f
        explicitlyView.textSize = 22f
        dailyCashBackView.textSize = 22f
        retakesView.textSize = 20f
        sentenceEnView.textSize = 20f
        sentenceEsView.textSize = 20f
        input.textSize = 22f
        button.textSize = 22f
        nextButton.textSize = 22f
        wordText.setTextColor(0xFFFFFFFF.toInt())
        result.setTextColor(0xFFFFFFFF.toInt())
        explicitlyView.setTextColor(0xFFFFFFFF.toInt())
        dailyCashBackView.setTextColor(0xFFFFFFFF.toInt())
        retakesView.setTextColor(0xFFFFFFFF.toInt())
        sentenceEnView.setTextColor(0xFFFFFFFF.toInt())
        sentenceEsView.setTextColor(0xFFFFFFFF.toInt())
        wordText.gravity = android.view.Gravity.CENTER_HORIZONTAL
        result.gravity = android.view.Gravity.CENTER_HORIZONTAL
        button.text = "Guess"
        nextButton.text = "Next"
        nextButton.visibility = Button.GONE
        wordText.setPadding(0, 40, 0, 40)
        result.setPadding(0, 40, 0, 20)
        sentenceEnView.setPadding(0, 12, 0, 12)
        sentenceEsView.setPadding(0, 12, 0, 24)
        input.setPadding(24, 24, 24, 24)
        explicitlyView.text = "Explicitly: $explicitly"
        dailyCashBackView.text = "Daily Cash Back: $dailyCashBack"
        retakesView.text = "retakes: $retakes"

        button.setOnClickListener {
            val guess = input.text.toString()

            if (guess.lowercase() == currentWord[1]) {
                explicitly++
                dailyCashBack++
                explicitlyView.text = "Explicitly: $explicitly"
            dailyCashBackView.text = "Daily Cash Back: $dailyCashBack"
                result.text = "Correct! ${currentWord[0]} = ${currentWord[1]}"
                sentenceEnView.text = Html.fromHtml(
                    currentWord[2].replace(
                        currentWord[1],
                        colorWord(currentWord[1], currentWord[4])
                    ),
                    Html.FROM_HTML_MODE_LEGACY
                )
                sentenceEsView.text = Html.fromHtml(
                    currentWord[3].replace(
                        currentWord[0],
                        colorWord(currentWord[0], currentWord[4])
                    ),
                    Html.FROM_HTML_MODE_LEGACY
                )
                animateHighlight(sentenceEnView)
                animateHighlight(sentenceEsView)
                nextButton.visibility = Button.VISIBLE
                button.visibility = Button.GONE
            } else {
                retakes--
            dailyCashBack = 0
            dailyCashBackView.text = "Daily Cash Back: $dailyCashBack"
                result.text = "Wrong! retakes: $retakes"

                if (retakes == 0) {
                    result.text = "Out of retakes. Answer was ${currentWord[1]}"
                    sentenceEnView.text = Html.fromHtml(
                        currentWord[2].replace(
                            currentWord[1],
                            colorWord(currentWord[1], currentWord[4])
                        ),
                        Html.FROM_HTML_MODE_LEGACY
                    )
                    sentenceEsView.text = Html.fromHtml(
                        currentWord[3].replace(
                            currentWord[0],
                            colorWord(currentWord[0], currentWord[4])
                        ),
                        Html.FROM_HTML_MODE_LEGACY
                    )
                    animateHighlight(sentenceEnView)
                    animateHighlight(sentenceEsView)
                    nextButton.visibility = Button.VISIBLE
                    button.visibility = Button.GONE
                }
            }

        explicitlyView.text = "Explicitly: $explicitly"
        retakesView.text = "retakes: $retakes"
            input.text.clear()
            input.requestFocus()
        }

        nextButton.setOnClickListener {
            currentWord = words.random()
            retakes = 3
            retakesView.text = "retakes: $retakes"
            wordText.text = android.text.Html.fromHtml(
                "Spanish: " + colorWord(currentWord[0], currentWord[4]),
                android.text.Html.FROM_HTML_MODE_LEGACY
            )
            sentenceEnView.text = ""
            sentenceEsView.text = ""
            result.text = ""
            input.text.clear()
            input.requestFocus()
            nextButton.visibility = Button.GONE
            button.visibility = Button.VISIBLE
        }

    layout.addView(explicitlyView)
    layout.addView(dailyCashBackView)
    layout.addView(retakesView)
        layout.addView(wordText)
        layout.addView(input)
        input.gravity = android.view.Gravity.CENTER_HORIZONTAL

        layout.addView(button)
        button.gravity = android.view.Gravity.CENTER_HORIZONTAL

        layout.addView(nextButton)
        nextButton.gravity = android.view.Gravity.CENTER_HORIZONTAL
        layout.addView(result)
        layout.addView(sentenceEnView)
        layout.addView(sentenceEsView)

        setContentView(layout)
        input.post {
            input.requestFocus()
            val imm = getSystemService(INPUT_METHOD_SERVICE) as android.view.inputmethod.InputMethodManager
            imm.showSoftInput(input, android.view.inputmethod.InputMethodManager.SHOW_IMPLICIT)
        }

        fun newWord() {
            currentWord = words.random()
            retakes = 3
            wordText.text = android.text.Html.fromHtml("Spanish: " + colorWord(currentWord[0], currentWord[4]), android.text.Html.FROM_HTML_MODE_LEGACY)
            sentenceEnView.text = ""
            sentenceEsView.text = ""
            input.text.clear()
            input.requestFocus()
        }

        newWord()
    }
}