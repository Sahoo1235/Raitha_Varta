package com.raithavarta

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private enum class Tab { Home, Stories, Expert }

    private data class Crop(val id: Int, val nameKn: String, val nameEn: String, val color: Int)

    private data class AgriTip(
        val crop: Crop,
        val titleKn: String,
        val bodyKn: String,
        val actionKn: String,
        val urgencyKn: String
    )

    private data class SuccessStory(
        val farmerKn: String,
        val placeKn: String,
        val crop: Crop,
        val quoteKn: String,
        val resultKn: String
    )

    private val crops = listOf(
        Crop(1, "ಭತ್ತ", "Paddy", Color.rgb(94, 140, 49)),
        Crop(2, "ಅಡಿಕೆ", "Areca Nut", Color.rgb(123, 75, 50)),
        Crop(3, "ತೆಂಗು", "Coconut", Color.rgb(0, 121, 107)),
        Crop(4, "ಟೊಮೇಟೊ", "Tomato", Color.rgb(198, 40, 40))
    )

    private val tips by lazy {
        listOf(
            AgriTip(crops[0], "ಬ್ಲಾಸ್ಟ್ ರೋಗ ಗಮನಿಸಿ", "ಎಲೆಗಳ ಮೇಲೆ ಕಂದು ಚುಕ್ಕೆ ಕಂಡರೆ ಹೊಲದಲ್ಲಿ ನೀರು ನಿಲ್ಲದಂತೆ ಮಾಡಿ. ಸೋಂಕಿತ ಎಲೆಗಳನ್ನು ತೆಗೆದು ಹಾಕಿ.", "ಇಂದು ಹೊಲ ಪರಿಶೀಲಿಸಿ", "ಹೆಚ್ಚು ಗಮನ"),
            AgriTip(crops[0], "ಗೊಬ್ಬರದ ಸರಿಯಾದ ಸಮಯ", "ನೆಟ್ಟ 25 ದಿನಗಳ ನಂತರ ಪ್ರತಿ ಎಕರೆಗೆ 45 ಕೆ.ಜಿ ಯೂರಿಯಾ ಹಾಕುವುದು ಉತ್ತಮ.", "ಗೊಬ್ಬರ ಹಾಕಿ", "ಮಧ್ಯಮ"),
            AgriTip(crops[1], "ಕಾಳು ಕುಳಿ ತಡೆ", "ಮರದ ಬುಡದ ಬಳಿ ನೀರು ನಿಲ್ಲದಂತೆ ಕಾಲುವೆ ಮಾಡಿ. ಕೊಳೆತ ಭಾಗಕ್ಕೆ ಜೈವಿಕ ಶಿಲೀಂಧ್ರನಾಶಕ ಬಳಸಿ.", "ಬುಡ ಸ್ವಚ್ಛಗೊಳಿಸಿ", "ಹೆಚ್ಚು ಗಮನ"),
            AgriTip(crops[2], "ತೆಂಗಿನ ಪೋಷಣೆ", "ಪ್ರತಿ ಮರಕ್ಕೆ ಕಾಂಪೋಸ್ಟ್ ಮತ್ತು ತೆಂಗಿನ ಎಣ್ಣೆ ಕೇಕ್ ಹಾಕಿ ಮಣ್ಣಿನ ತೇವ ಉಳಿಸಿ.", "ಮಲ್ಚಿಂಗ್ ಮಾಡಿ", "ಕಡಿಮೆ"),
            AgriTip(crops[3], "ಎಲೆ ಮಡಚು ಕೀಟ", "ಹಳದಿ ಸ್ಟಿಕ್ಕಿ ಟ್ರಾಪ್ ಅಳವಡಿಸಿ. ಹೆಚ್ಚು ಹಾನಿ ಕಂಡರೆ ಸ್ಥಳೀಯ ಕೃಷಿ ಅಧಿಕಾರಿಯ ಸಲಹೆ ಪಡೆಯಿರಿ.", "ಟ್ರಾಪ್ ಅಳವಡಿಸಿ", "ಹೆಚ್ಚು ಗಮನ")
        )
    }

    private val stories by lazy {
        listOf(
            SuccessStory("ರಾಮಪ್ಪ ಗೌಡ", "ಉಡುಪಿ", crops[0], "ಸಲಹೆಯಂತೆ ಗೊಬ್ಬರ ಹಾಕಿದ ನಂತರ ಭತ್ತದ ಬೆಳವಣಿಗೆ ಚೆನ್ನಾಗಿದೆ.", "ಇಳುವರಿ 30% ಹೆಚ್ಚಳ"),
            SuccessStory("ಲಕ್ಷ್ಮೀದೇವಿ", "ದಕ್ಷಿಣ ಕನ್ನಡ", crops[3], "ಕೀಟ ನಿಯಂತ್ರಣದ ಸೂಚನೆಯಿಂದ ಟೊಮೇಟೊ ಬೆಳೆ ಉಳಿಯಿತು.", "ನಷ್ಟ ಕಡಿಮೆಯಾಯಿತು"),
            SuccessStory("ಮಹದೇವ", "ತುಮಕೂರು", crops[2], "ಮಣ್ಣಿನ ತೇವ ಉಳಿಸುವ ಕ್ರಮದಿಂದ ತೆಂಗಿನ ಮರಗಳು ಮತ್ತೆ ಚೇತರಿಸಿಕೊಂಡವು.", "ಮರಗಳ ಆರೋಗ್ಯ ಸುಧಾರಣೆ")
        )
    }

    private var selectedTab = Tab.Home
    private var selectedCropId: Int? = null
    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = FIELD_GREEN
        render()
    }

    private fun render() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(BACKGROUND)
            layoutParams = LinearLayout.LayoutParams(match(), match())
        }

        root.addView(header())

        val scroll = ScrollView(this).apply {
            layoutParams = LinearLayout.LayoutParams(match(), 0, 1f)
            isFillViewport = true
        }
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(16))
        }
        scroll.addView(content)
        root.addView(scroll)
        root.addView(bottomNav())
        setContentView(root)
        renderContent()
    }

    private fun header(): View = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(18), dp(22), dp(18), dp(16))
        setBackgroundColor(FIELD_GREEN)
        addView(text("ಕೃಷಿ ವಾರ್ತೆ", 26f, Color.WHITE, true))
        addView(text("ನಿಮ್ಮ ಜೇಬಿನ ಕೃಷಿ ಸಲಹೆಗಾರ", 14f, Color.WHITE, false))
    }

    private fun bottomNav(): View = LinearLayout(this).apply {
        orientation = LinearLayout.HORIZONTAL
        setPadding(dp(8), dp(8), dp(8), dp(8))
        setBackgroundColor(Color.WHITE)
        addView(navButton("ಮುಖಪುಟ", Tab.Home))
        addView(navButton("ಯಶಸ್ಸು", Tab.Stories))
        addView(navButton("ತಜ್ಞರು", Tab.Expert))
    }

    private fun navButton(label: String, tab: Tab): View = Button(this).apply {
        text = label
        textSize = 14f
        setTextColor(if (selectedTab == tab) Color.WHITE else FIELD_GREEN)
        background = rounded(if (selectedTab == tab) FIELD_GREEN else Color.WHITE, dp(8))
        layoutParams = LinearLayout.LayoutParams(0, dp(52), 1f).apply {
            setMargins(dp(4), 0, dp(4), 0)
        }
        setOnClickListener {
            selectedTab = tab
            render()
        }
    }

    private fun renderContent() {
        content.removeAllViews()
        when (selectedTab) {
            Tab.Home -> renderHome()
            Tab.Stories -> renderStories()
            Tab.Expert -> renderExpert()
        }
    }

    private fun renderHome() {
        content.addView(text("ಇಂದಿನ ಕೃಷಿ ಸಲಹೆಗಳು", 22f, BODY_TEXT, true))
        content.addView(text("ಬೆಳೆ ಆಯ್ಕೆ ಮಾಡಿ ಮತ್ತು ತಕ್ಷಣ ಮಾಡಬಹುದಾದ ಕೆಲಸಗಳನ್ನು ನೋಡಿ.", 15f, MUTED_TEXT, false))
        content.addView(cropFilters())

        val visibleTips = selectedCropId?.let { cropId -> tips.filter { it.crop.id == cropId } } ?: tips
        visibleTips.forEach { tip ->
            content.addView(tipCard(tip))
        }
    }

    private fun cropFilters(): View {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, dp(12), 0, dp(12))
        }
        row.addView(chip("ಎಲ್ಲಾ", selectedCropId == null) {
            selectedCropId = null
            renderContent()
        })
        crops.forEach { crop ->
            row.addView(chip(crop.nameKn, selectedCropId == crop.id) {
                selectedCropId = crop.id
                renderContent()
            })
        }
        return HorizontalScrollView(this).apply {
            isHorizontalScrollBarEnabled = false
            addView(row)
        }
    }

    private fun tipCard(tip: AgriTip): View = card().apply {
        val banner = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.BOTTOM
            setPadding(dp(16), dp(28), dp(16), dp(18))
            background = rounded(tip.crop.color, dp(8))
            addView(text(tip.crop.nameKn, 30f, Color.WHITE, true))
            addView(text(tip.crop.nameEn, 14f, Color.WHITE, false))
        }
        addView(banner, LinearLayout.LayoutParams(match(), dp(150)))
        addView(text(tip.urgencyKn, 14f, WARNING_ORANGE, true).withTopMargin(dp(14)))
        addView(text(tip.titleKn, 21f, BODY_TEXT, true).withTopMargin(dp(6)))
        addView(text(tip.bodyKn, 16f, BODY_TEXT, false).withTopMargin(dp(8)))
        addView(Button(context).apply {
            text = tip.actionKn
            textSize = 17f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            background = rounded(FIELD_GREEN, dp(8))
        }.withTopMargin(dp(14), height = dp(52)))
    }

    private fun renderStories() {
        content.addView(text("ಸ್ಥಳೀಯ ರೈತರ ಯಶಸ್ಸಿನ ಕಥೆಗಳು", 22f, BODY_TEXT, true))
        content.addView(text("ರೈತರು ಅನುಸರಿಸಿದ ಸಲಹೆಗಳು ಮತ್ತು ಪಡೆದ ಫಲಿತಾಂಶಗಳು.", 15f, MUTED_TEXT, false))
        stories.forEach { story ->
            content.addView(card().apply {
                addView(text(story.farmerKn, 20f, BODY_TEXT, true))
                addView(text("${story.placeKn} • ${story.crop.nameKn}", 14f, story.crop.color, true).withTopMargin(dp(4)))
                addView(text(story.quoteKn, 16f, BODY_TEXT, false).withTopMargin(dp(10)))
                addView(text(story.resultKn, 16f, FIELD_GREEN, true).withTopMargin(dp(10)))
            })
        }
    }

    private fun renderExpert() {
        content.addView(text("ತಜ್ಞರನ್ನು ಕೇಳಿ", 22f, BODY_TEXT, true))
        content.addView(text("ಈ ಡೆಮೋದಲ್ಲಿ ಎಲೆಯ ಸಮಸ್ಯೆಗೆ ಮಾದರಿ ಸಲಹೆ ತೋರಿಸಲಾಗುತ್ತದೆ.", 15f, MUTED_TEXT, false))
        content.addView(card().apply {
            gravity = Gravity.CENTER_HORIZONTAL
            addView(text("ಎಲೆಯ ಚಿತ್ರ ವಿಶ್ಲೇಷಣೆ", 21f, BODY_TEXT, true))
            addView(text("ಸಂಭಾವ್ಯ ಸಮಸ್ಯೆ: ಎಲೆ ಮಡಚು ಕೀಟ", 18f, FIELD_GREEN, true).withTopMargin(dp(16)))
            addView(text("ವಿಶ್ವಾಸಾರ್ಹತೆ: 82%", 16f, WARNING_ORANGE, true).withTopMargin(dp(6)))
            addView(text("ಹಳದಿ ಸ್ಟಿಕ್ಕಿ ಟ್ರಾಪ್ ಬಳಸಿ ಮತ್ತು ಹಾನಿಗೊಳಗಾದ ಎಲೆಗಳನ್ನು ತೆಗೆದು ಹಾಕಿ. ಹೆಚ್ಚಿನ ಹಾನಿ ಇದ್ದರೆ ಸ್ಥಳೀಯ ಕೃಷಿ ಅಧಿಕಾರಿಯನ್ನು ಸಂಪರ್ಕಿಸಿ.", 16f, BODY_TEXT, false).withTopMargin(dp(10)))
        })
    }

    private fun chip(label: String, selected: Boolean, onClick: () -> Unit): View = Button(this).apply {
        text = label
        textSize = 14f
        setTextColor(if (selected) Color.WHITE else FIELD_GREEN)
        background = rounded(if (selected) FIELD_GREEN else Color.WHITE, dp(22))
        setOnClickListener { onClick() }
        layoutParams = LinearLayout.LayoutParams(wrap(), dp(44)).apply {
            setMargins(0, 0, dp(8), 0)
        }
    }

    private fun card(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(16), dp(16), dp(16), dp(16))
        background = rounded(Color.WHITE, dp(8))
        elevation = dp(2).toFloat()
        layoutParams = LinearLayout.LayoutParams(match(), wrap()).apply {
            setMargins(0, dp(14), 0, 0)
        }
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            includeFontPadding = true
            if (bold) typeface = Typeface.DEFAULT_BOLD
            setLineSpacing(dp(2).toFloat(), 1.05f)
        }

    private fun TextView.withTopMargin(top: Int, height: Int = wrap()): TextView = apply {
        layoutParams = LinearLayout.LayoutParams(match(), height).apply {
            setMargins(0, top, 0, 0)
        }
    }

    private fun Button.withTopMargin(top: Int, height: Int = wrap()): Button = apply {
        layoutParams = LinearLayout.LayoutParams(match(), height).apply {
            setMargins(0, top, 0, 0)
        }
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
        }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
    private fun match(): Int = LinearLayout.LayoutParams.MATCH_PARENT
    private fun wrap(): Int = LinearLayout.LayoutParams.WRAP_CONTENT

    private companion object {
        const val FIELD_GREEN = 0xFF2E7D32.toInt()
        const val WARNING_ORANGE = 0xFFFF8F00.toInt()
        const val BACKGROUND = 0xFFF4F7F1.toInt()
        const val BODY_TEXT = 0xFF263128.toInt()
        const val MUTED_TEXT = 0xFF68756A.toInt()
    }
}
