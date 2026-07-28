package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.net.Uri
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.core.content.FileProvider
import com.example.data.model.Episode
import java.io.File
import java.io.FileOutputStream

enum class CardTheme(
    val title: String,
    val bgStartColor: Color,
    val bgEndColor: Color,
    val textColor: Color,
    val accentColor: Color,
    val cardBorderColor: Color
) {
    DAWN_GOLD(
        title = "Dawn Gold",
        bgStartColor = Color(0xFFFFF8E1),
        bgEndColor = Color(0xFFFFECB3),
        textColor = Color(0xFF3E2723),
        accentColor = Color(0xFFD84315),
        cardBorderColor = Color(0xFFFFB300)
    ),
    TWILIGHT_INDIGO(
        title = "Twilight Indigo",
        bgStartColor = Color(0xFF1A237E),
        bgEndColor = Color(0xFF0D47A1),
        textColor = Color(0xFFFFFFFF),
        accentColor = Color(0xFFFFD54F),
        cardBorderColor = Color(0xFF5C6BC0)
    ),
    FOREST_SAGE(
        title = "Forest Sage",
        bgStartColor = Color(0xFFE8F5E9),
        bgEndColor = Color(0xFFC8E6C9),
        textColor = Color(0xFF1B5E20),
        accentColor = Color(0xFF2E7D32),
        cardBorderColor = Color(0xFF81C784)
    ),
    WARM_LINEN(
        title = "Warm Linen",
        bgStartColor = Color(0xFFFAFAFA),
        bgEndColor = Color(0xFFF5F5F5),
        textColor = Color(0xFF212121),
        accentColor = Color(0xFF757575),
        cardBorderColor = Color(0xFFE0E0E0)
    )
}

@Composable
fun QuoteCardShareDialog(
    episode: Episode,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    var selectedTheme by remember { mutableStateOf(CardTheme.DAWN_GOLD) }
    var useLessonInsteadOfQuote by remember { mutableStateOf(false) }
    var includeScripture by remember { mutableStateOf(true) }
    var includeEpisodeRef by remember { mutableStateOf(true) }

    val displayQuoteText = if (useLessonInsteadOfQuote) episode.keyLesson else episode.quote
    val displayAuthor = if (useLessonInsteadOfQuote) "Key Lesson • Season ${episode.seasonId}" else episode.quoteAuthor

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.background,
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .padding(vertical = 16.dp)
                .testTag("quote_card_dialog_surface")
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                // DIALOG HEADER
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "SHARE QUOTE CARD",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }

                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // PREVIEW CARD DISPLAY
                Card(
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        selectedTheme.bgStartColor,
                                        selectedTheme.bgEndColor
                                    )
                                )
                            )
                            .border(
                                width = 1.5.dp,
                                color = selectedTheme.cardBorderColor,
                                shape = RoundedCornerShape(20.dp)
                            )
                            .padding(24.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            // BRANDING HEADER
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(
                                    color = selectedTheme.accentColor.copy(alpha = 0.15f),
                                    shape = CircleShape,
                                    modifier = Modifier.size(28.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = "🪑",
                                            fontSize = 14.sp
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "THE FOURTH CHAIR",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = selectedTheme.accentColor,
                                    letterSpacing = 1.5.sp
                                )
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            // LARGE QUOTATION MARK ICON
                            Icon(
                                imageVector = Icons.Default.FormatQuote,
                                contentDescription = null,
                                tint = selectedTheme.accentColor.copy(alpha = 0.6f),
                                modifier = Modifier.size(36.dp)
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            // QUOTE BODY TEXT
                            Text(
                                text = "\"$displayQuoteText\"",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontStyle = FontStyle.Italic,
                                    lineHeight = 26.sp,
                                    textAlign = TextAlign.Center
                                ),
                                fontWeight = FontWeight.SemiBold,
                                color = selectedTheme.textColor
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            // AUTHOR
                            Text(
                                text = "— $displayAuthor",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = selectedTheme.accentColor
                            )

                            // OPTIONAL SCRIPTURE
                            if (includeScripture && !episode.scriptureOrWisdom.isNullOrBlank()) {
                                Spacer(modifier = Modifier.height(14.dp))
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(0.9f)
                                        .background(
                                            selectedTheme.textColor.copy(alpha = 0.06f),
                                            shape = RoundedCornerShape(10.dp)
                                        )
                                        .padding(horizontal = 12.dp, vertical = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "📖 ${episode.scriptureOrWisdom}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Medium,
                                        color = selectedTheme.textColor.copy(alpha = 0.85f),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }

                            // OPTIONAL EPISODE TAG
                            if (includeEpisodeRef) {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    text = "Season ${episode.seasonId} • Ep ${episode.episodeNumberInSeason}: ${episode.title}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = selectedTheme.textColor.copy(alpha = 0.7f),
                                    fontWeight = FontWeight.Normal
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // COLOR THEME SELECTION PALETTE
                Text(
                    text = "CARD THEME STYLES",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    CardTheme.values().forEach { theme ->
                        val isSelected = (theme == selectedTheme)
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 4.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(theme.bgStartColor, theme.bgEndColor)
                                    )
                                )
                                .border(
                                    width = if (isSelected) 2.5.dp else 1.dp,
                                    color = if (isSelected) MaterialTheme.colorScheme.primary else theme.cardBorderColor,
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .clickable { selectedTheme = theme }
                                .padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = theme.accentColor,
                                        modifier = Modifier.size(16.dp)
                                    )
                                } else {
                                    Box(
                                        modifier = Modifier
                                            .size(12.dp)
                                            .background(theme.accentColor, shape = CircleShape)
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = theme.title.split(" ")[0],
                                    style = MaterialTheme.typography.labelSmall,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = theme.textColor
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // CONTENT TOGGLES
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Use Key Lesson instead of Quote",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Switch(
                        checked = useLessonInsteadOfQuote,
                        onCheckedChange = { useLessonInsteadOfQuote = it }
                    )
                }

                if (!episode.scriptureOrWisdom.isNullOrBlank()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Include Scripture / Wisdom Note",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Switch(
                            checked = includeScripture,
                            onCheckedChange = { includeScripture = it }
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Include Episode Tag",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Switch(
                        checked = includeEpisodeRef,
                        onCheckedChange = { includeEpisodeRef = it }
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // ACTION BUTTONS (SHARE IMAGE CARD & COPY TEXT)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            val textToCopy = "\"$displayQuoteText\" — $displayAuthor (The Fourth Chair)"
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            clipboard.setPrimaryClip(ClipData.newPlainText("Fourth Chair Quote", textToCopy))
                            Toast.makeText(context, "Quote text copied to clipboard!", Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ContentCopy,
                            contentDescription = "Copy Text",
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Copy Text", fontSize = 13.sp)
                    }

                    Button(
                        onClick = {
                            shareQuoteCardImage(
                                context = context,
                                episode = episode,
                                quoteText = displayQuoteText,
                                author = displayAuthor,
                                theme = selectedTheme,
                                includeScripture = includeScripture,
                                includeEpisodeRef = includeEpisodeRef
                            )
                        },
                        modifier = Modifier.weight(1.3f).testTag("share_quote_card_btn"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = "Share Card",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Share Card",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

/**
 * Generates a high-resolution Bitmap of the Quote Card and launches Android Native Share Intent
 * for apps like WhatsApp, Facebook, YouTube/Community, Instagram, Messages, etc.
 */
private fun shareQuoteCardImage(
    context: Context,
    episode: Episode,
    quoteText: String,
    author: String,
    theme: CardTheme,
    includeScripture: Boolean,
    includeEpisodeRef: Boolean
) {
    try {
        val width = 1080
        val height = 1350 // 4:5 social media card ratio
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)

        // 1. Fill Background Gradient
        val bgPaint = Paint().apply {
            isAntiAlias = true
            shader = android.graphics.LinearGradient(
                0f, 0f, 0f, height.toFloat(),
                theme.bgStartColor.toArgb(),
                theme.bgEndColor.toArgb(),
                android.graphics.Shader.TileMode.CLAMP
            )
        }
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), bgPaint)

        // Outer Decorative Border
        val borderPaint = Paint().apply {
            isAntiAlias = true
            color = theme.cardBorderColor.toArgb()
            style = Paint.Style.STROKE
            strokeWidth = 16f
        }
        val borderMargin = 40f
        val rect = RectF(borderMargin, borderMargin, width - borderMargin, height - borderMargin)
        canvas.drawRoundRect(rect, 40f, 40f, borderPaint)

        // 2. Header Branding Text
        val headerPaint = TextPaint().apply {
            isAntiAlias = true
            color = theme.accentColor.toArgb()
            textSize = 38f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            letterSpacing = 0.15f
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("🪑  THE FOURTH CHAIR", width / 2f, 160f, headerPaint)

        // Divider Line under Header
        val linePaint = Paint().apply {
            isAntiAlias = true
            color = theme.accentColor.toArgb()
            strokeWidth = 4f
            alpha = 150
        }
        canvas.drawLine(width * 0.3f, 200f, width * 0.7f, 200f, linePaint)

        // 3. Decorative Quote Mark
        val quoteMarkPaint = TextPaint().apply {
            isAntiAlias = true
            color = theme.accentColor.toArgb()
            textSize = 120f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD_ITALIC)
            textAlign = Paint.Align.CENTER
            alpha = 160
        }
        canvas.drawText("“", width / 2f, 320f, quoteMarkPaint)

        // 4. Quote Body Text Layout
        val bodyPaint = TextPaint().apply {
            isAntiAlias = true
            color = theme.textColor.toArgb()
            textSize = 48f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD_ITALIC)
        }

        val textWidth = (width - 180)
        val quoteTextWithQuotes = "\"$quoteText\""
        val staticLayout = StaticLayout.Builder.obtain(
            quoteTextWithQuotes,
            0,
            quoteTextWithQuotes.length,
            bodyPaint,
            textWidth
        )
            .setAlignment(Layout.Alignment.ALIGN_CENTER)
            .setLineSpacing(12f, 1.2f)
            .build()

        canvas.save()
        canvas.translate((width - textWidth) / 2f, 380f)
        staticLayout.draw(canvas)
        canvas.restore()

        var currentY = 380f + staticLayout.height + 60f

        // 5. Author Text
        val authorPaint = TextPaint().apply {
            isAntiAlias = true
            color = theme.accentColor.toArgb()
            textSize = 42f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("— $author", width / 2f, currentY, authorPaint)
        currentY += 80f

        // 6. Scripture Box
        if (includeScripture && !episode.scriptureOrWisdom.isNullOrBlank()) {
            val scriptBoxPaint = Paint().apply {
                isAntiAlias = true
                color = theme.textColor.toArgb()
                alpha = 20
            }
            val scriptWidth = width - 240f
            val scriptRect = RectF((width - scriptWidth) / 2f, currentY, (width + scriptWidth) / 2f, currentY + 110f)
            canvas.drawRoundRect(scriptRect, 20f, 20f, scriptBoxPaint)

            val scriptTextPaint = TextPaint().apply {
                isAntiAlias = true
                color = theme.textColor.toArgb()
                textSize = 34f
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.ITALIC)
                textAlign = Paint.Align.CENTER
            }
            canvas.drawText("📖 ${episode.scriptureOrWisdom}", width / 2f, currentY + 68f, scriptTextPaint)
            currentY += 150f
        }

        // 7. Footer Episode Tag & Watermark
        val footerY = height - 100f
        if (includeEpisodeRef) {
            val epTagPaint = TextPaint().apply {
                isAntiAlias = true
                color = theme.textColor.toArgb()
                alpha = 180
                textSize = 32f
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
                textAlign = Paint.Align.CENTER
            }
            canvas.drawText(
                "Season ${episode.seasonId} • Ep ${episode.episodeNumberInSeason}: ${episode.title}",
                width / 2f,
                footerY - 40f,
                epTagPaint
            )
        }

        val watermarkPaint = TextPaint().apply {
            isAntiAlias = true
            color = theme.accentColor.toArgb()
            textSize = 28f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            letterSpacing = 0.1f
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("INSPIRING STILLNESS AT THE FOURTH CHAIR", width / 2f, footerY, watermarkPaint)

        // Save Bitmap to Cache Directory & Share via Intent
        val cachePath = File(context.cacheDir, "images")
        cachePath.mkdirs()
        val file = File(cachePath, "fourth_chair_quote_${System.currentTimeMillis()}.png")
        val stream = FileOutputStream(file)
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)
        stream.close()

        val contentUri: Uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )

        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "image/png"
            putExtra(Intent.EXTRA_STREAM, contentUri)
            putExtra(
                Intent.EXTRA_TEXT,
                "\"$quoteText\" — $author\n\nDiscovered on The Fourth Chair."
            )
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }

        context.startActivity(Intent.createChooser(shareIntent, "Share Quote Card via..."))
    } catch (e: Exception) {
        Toast.makeText(context, "Failed to generate quote card image: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
    }
}
