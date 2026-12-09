package com.example.boom

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = FrameLayout(this).apply {
            setBackgroundColor(Color.WHITE)
        }

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
        }

        val buttonSize = (resources.displayMetrics.widthPixels / 3f).toInt()

        // Message BOOM
        val message = TextView(this).apply {
            text = "BOOM!"
            textSize = 32f
            setTextColor(Color.BLACK)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            visibility = View.GONE
        }

        // Bouton rouge circulaire
        val boomButton = TextView(this).apply {
            gravity = Gravity.CENTER
            isClickable = true
            isFocusable = true

            background = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(Color.RED)
            }

            contentDescription = "Bouton rouge"

            setOnClickListener {
                message.visibility =
                    if (message.visibility == View.VISIBLE)
                        View.GONE
                    else
                        View.VISIBLE
            }
        }

        content.addView(
            boomButton,
            LinearLayout.LayoutParams(buttonSize, buttonSize)
        )

        val messageParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            topMargin = (16 * resources.displayMetrics.density).toInt()
        }

        content.addView(message, messageParams)

        root.addView(
            content,
            FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT,
                Gravity.CENTER
            )
        )

        setContentView(root)
    }
}
