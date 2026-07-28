package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Chair
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.MusicOff
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Water
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.DarkOnBackground
import com.example.ui.theme.DarkSurface
import com.example.util.AmbientAudioPlayer
import com.example.util.NotificationHelper
import kotlinx.coroutines.delay

enum class ChairType(
    val title: String,
    val companionName: String,
    val role: String,
    val description: String,
    val reflectionQuestion: String,
    val exerciseTitle: String
) {
    ME(
        title = "Chair 1: ME",
        companionName = "Me",
        role = "Experiential Self",
        description = "The physical body, present actions, and tangible senses. 'Me' experiences the world through physical presence.",
        reflectionQuestion = "What physical sensation, posture, or action are you carrying in your body right now?",
        exerciseTitle = "Sensory Grounding Check-in"
    ),
    MYSELF(
        title = "Chair 2: MYSELF",
        companionName = "Myself",
        role = "Character Self",
        description = "The ego, identity, stories, past memories, and future plans. 'Myself' is the hero or victim of your inner narrative.",
        reflectionQuestion = "What story or role is 'Myself' telling you about who you are or what you must prove today?",
        exerciseTitle = "Unmasking the Narrative"
    ),
    I(
        title = "Chair 3: I",
        companionName = "I",
        role = "Spiritual Observer",
        description = "The silent witness, observing consciousness, and timeless spirit. 'I' watches both 'Me' and 'Myself' without judgment.",
        reflectionQuestion = "Step back into the silent observer. Behind your thoughts and emotions, what remains peaceful and still?",
        exerciseTitle = "Pure Witnessing Practice"
    ),
    FOURTH_CHAIR(
        title = "Chair 4: THE FOURTH CHAIR",
        companionName = "The Fourth Chair",
        role = "Personal Space / Visitor",
        description = "The empty chair reserved for 'Personal Space' and the inner visitor. A non-judgmental sanctuary where stillness speaks.",
        reflectionQuestion = "Who or what burden needs to be welcomed into this empty chair today without fear or judgment?",
        exerciseTitle = "Welcoming the Unseen Visitor"
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuietChairScreen(
    onBackClick: () -> Unit,
    onSaveSession: (durationSecs: Int, mode: String, reflection: String) -> Unit
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Room & 4 Chairs", "Symbolic Tools", "Stillness Timer", "Notifications")

    // Chair Selection State
    var selectedChair by remember { mutableStateOf(ChairType.FOURTH_CHAIR) }
    var chairReflectionText by remember { mutableStateOf("") }
    var isChairReflectionSaved by remember { mutableStateOf(false) }

    // River of Change Tool State
    var riverBurdenText by remember { mutableStateOf("") }
    var isBurdenReleased by remember { mutableStateOf(false) }

    // Mirror Tool State
    var mirrorStoryText by remember { mutableStateOf("") }
    var isMirrorSaved by remember { mutableStateOf(false) }

    // Stillness Timer State
    var selectedMinutes by remember { mutableIntStateOf(3) }
    var remainingSeconds by remember { mutableIntStateOf(3 * 60) }
    var isRunning by remember { mutableStateOf(false) }
    var isFinished by remember { mutableStateOf(false) }
    var isAudioPlaying by remember { mutableStateOf(false) }
    var postReflectionNote by remember { mutableStateOf("") }
    var isSessionSaved by remember { mutableStateOf(false) }

    // Breathing Animation Scale
    val breathAnim = remember { Animatable(1f) }

    LaunchedEffect(isRunning) {
        if (isRunning) {
            breathAnim.animateTo(
                targetValue = 1.3f,
                animationSpec = infiniteRepeatable(
                    animation = tween(4000, easing = LinearEasing),
                    repeatMode = RepeatMode.Reverse
                )
            )
        } else {
            breathAnim.snapTo(1f)
        }
    }

    // Timer Countdown
    LaunchedEffect(isRunning, remainingSeconds) {
        if (isRunning && remainingSeconds > 0) {
            delay(1000L)
            remainingSeconds -= 1
        } else if (isRunning && remainingSeconds == 0) {
            isRunning = false
            isFinished = true
            if (isAudioPlaying) {
                AmbientAudioPlayer.stop()
                isAudioPlaying = false
            }
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            AmbientAudioPlayer.stop()
        }
    }

    val breathPhaseText = when {
        !isRunning && !isFinished -> "Sit down. Be still. Listen."
        isFinished -> "Session Complete. Carry this peace."
        remainingSeconds % 8 in 0..3 -> "Inhale Stillness..."
        remainingSeconds % 8 in 4..5 -> "Pause and Presence..."
        else -> "Exhale Noise..."
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "The Fourth Chair",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = DarkOnBackground
                        )
                        Text(
                            text = "Room Without Walls",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = DarkOnBackground
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            if (isAudioPlaying) {
                                AmbientAudioPlayer.stop()
                                isAudioPlaying = false
                            } else {
                                AmbientAudioPlayer.startSoothingTone(coroutineScope)
                                isAudioPlaying = true
                            }
                        }
                    ) {
                        Icon(
                            imageVector = if (isAudioPlaying) Icons.Default.MusicNote else Icons.Default.MusicOff,
                            contentDescription = "Ambient Sound Toggle",
                            tint = if (isAudioPlaying) MaterialTheme.colorScheme.primary else DarkOnBackground
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DarkBackground
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(DarkBackground)
        ) {
            // TAB ROW NAVIGATION
            TabRow(
                selectedTabIndex = selectedTabIndex,
                containerColor = DarkSurface,
                contentColor = MaterialTheme.colorScheme.primary,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = { selectedTabIndex = index },
                        text = {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (selectedTabIndex == index) FontWeight.Bold else FontWeight.Normal,
                                color = if (selectedTabIndex == index) MaterialTheme.colorScheme.primary else DarkOnBackground.copy(alpha = 0.7f)
                            )
                        }
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                when (selectedTabIndex) {
                    0 -> {
                        // TAB 1: ROOM WITHOUT WALLS & 4 CHAIRS SELECTOR
                        Text(
                            text = "THE ROOM WITHOUT WALLS",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            letterSpacing = 1.5.sp
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Select a chair to converse with your companions: Me, Myself, I, or The Fourth Chair.",
                            style = MaterialTheme.typography.bodySmall,
                            color = DarkOnBackground.copy(alpha = 0.8f),
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        // VIRTUAL ROOM 4-CHAIR GRID DISPLAY
                        Card(
                            colors = CardDefaults.cardColors(containerColor = DarkSurface),
                            shape = RoundedCornerShape(20.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "FOUR CHAIRS AROUND THE TABLE",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = DarkOnBackground.copy(alpha = 0.7f)
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                // 2x2 Chair Grid
                                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        ChairCardItem(
                                            chair = ChairType.ME,
                                            isSelected = selectedChair == ChairType.ME,
                                            modifier = Modifier.weight(1f),
                                            onClick = {
                                                selectedChair = ChairType.ME
                                                isChairReflectionSaved = false
                                            }
                                        )
                                        ChairCardItem(
                                            chair = ChairType.MYSELF,
                                            isSelected = selectedChair == ChairType.MYSELF,
                                            modifier = Modifier.weight(1f),
                                            onClick = {
                                                selectedChair = ChairType.MYSELF
                                                isChairReflectionSaved = false
                                            }
                                        )
                                    }

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        ChairCardItem(
                                            chair = ChairType.I,
                                            isSelected = selectedChair == ChairType.I,
                                            modifier = Modifier.weight(1f),
                                            onClick = {
                                                selectedChair = ChairType.I
                                                isChairReflectionSaved = false
                                            }
                                        )
                                        ChairCardItem(
                                            chair = ChairType.FOURTH_CHAIR,
                                            isSelected = selectedChair == ChairType.FOURTH_CHAIR,
                                            modifier = Modifier.weight(1f),
                                            onClick = {
                                                selectedChair = ChairType.FOURTH_CHAIR
                                                isChairReflectionSaved = false
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // SELECTED CHAIR DETAILS & GUIDED REFLECTION
                        Card(
                            colors = CardDefaults.cardColors(containerColor = DarkSurface),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(20.dp)) {
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = selectedChair.title.uppercase(),
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Text(
                                    text = "Companion: ${selectedChair.companionName} (${selectedChair.role})",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = DarkOnBackground
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = selectedChair.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = DarkOnBackground.copy(alpha = 0.8f)
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                // REFLECTION PROMPT
                                Surface(
                                    color = DarkBackground,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Text(
                                            text = "Guided Prompt:",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = selectedChair.reflectionQuestion,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontStyle = FontStyle.Italic,
                                            color = DarkOnBackground
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(14.dp))

                                OutlinedTextField(
                                    value = chairReflectionText,
                                    onValueChange = {
                                        chairReflectionText = it
                                        isChairReflectionSaved = false
                                    },
                                    placeholder = { Text("Write your reflection for ${selectedChair.companionName}...") },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("chair_reflection_input"),
                                    shape = RoundedCornerShape(12.dp),
                                    maxLines = 4,
                                    colors = OutlinedTextFieldDefaults.colors(
                                        unfocusedContainerColor = DarkBackground,
                                        focusedContainerColor = DarkBackground,
                                        focusedTextColor = DarkOnBackground,
                                        unfocusedTextColor = DarkOnBackground
                                    )
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                Button(
                                    onClick = {
                                        if (chairReflectionText.isNotBlank()) {
                                            onSaveSession(
                                                0,
                                                "Chair Reflection: ${selectedChair.companionName}",
                                                "[$${selectedChair.title}] ${selectedChair.reflectionQuestion}\n\nReflection: $chairReflectionText"
                                            )
                                            isChairReflectionSaved = true
                                            Toast.makeText(context, "Saved to your Personal Space Journal!", Toast.LENGTH_SHORT).show()
                                        }
                                    },
                                    enabled = chairReflectionText.isNotBlank() && !isChairReflectionSaved,
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.primary
                                    )
                                ) {
                                    Icon(
                                        imageVector = if (isChairReflectionSaved) Icons.Default.Check else Icons.Default.SelfImprovement,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(if (isChairReflectionSaved) "Saved to Journal ✓" else "Save Reflection to Journal")
                                }
                            }
                        }
                    }

                    1 -> {
                        // TAB 2: SYMBOLIC EXERCISES (MIRROR & RIVER OF CHANGE)
                        Text(
                            text = "SYMBOLIC REFLECTION TOOLS",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            letterSpacing = 1.5.sp
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Interactive exercises inspired by the book series episodes.",
                            style = MaterialTheme.typography.bodySmall,
                            color = DarkOnBackground.copy(alpha = 0.8f)
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        // EXERCISE 1: THE RIVER OF CHANGE
                        Card(
                            colors = CardDefaults.cardColors(containerColor = DarkSurface),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(20.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Water,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = "The River of Change",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = DarkOnBackground
                                    )
                                }

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = "Identify a burden, worry, or control need you are carrying. Write it down and release it into the flowing stream of change.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = DarkOnBackground.copy(alpha = 0.8f)
                                )

                                Spacer(modifier = Modifier.height(14.dp))

                                OutlinedTextField(
                                    value = riverBurdenText,
                                    onValueChange = {
                                        riverBurdenText = it
                                        isBurdenReleased = false
                                    },
                                    placeholder = { Text("What burden do you want to surrender to the river?") },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("river_burden_input"),
                                    shape = RoundedCornerShape(12.dp),
                                    maxLines = 3,
                                    colors = OutlinedTextFieldDefaults.colors(
                                        unfocusedContainerColor = DarkBackground,
                                        focusedContainerColor = DarkBackground,
                                        focusedTextColor = DarkOnBackground,
                                        unfocusedTextColor = DarkOnBackground
                                    )
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                Button(
                                    onClick = {
                                        if (riverBurdenText.isNotBlank()) {
                                            isBurdenReleased = true
                                            onSaveSession(
                                                0,
                                                "River of Change Surrender",
                                                "[The River of Change] Surrendered Burden: $riverBurdenText\n\nCommitment: I let go of forcing outcomes and allow the natural flow of life."
                                            )
                                        }
                                    },
                                    enabled = riverBurdenText.isNotBlank() && !isBurdenReleased,
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.secondary
                                    )
                                ) {
                                    Text(if (isBurdenReleased) "Burden Floating Downstream ✓" else "Release Into River of Change")
                                }

                                AnimatedVisibility(
                                    visible = isBurdenReleased,
                                    enter = fadeIn(),
                                    exit = fadeOut()
                                ) {
                                    Surface(
                                        color = DarkBackground,
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier
                                            .padding(top = 12.dp)
                                            .fillMaxWidth()
                                    ) {
                                        Text(
                                            text = "🌊 Gentle Stream: Your burden has drifted away. Breath in freedom and leave it with the River.",
                                            style = MaterialTheme.typography.bodySmall,
                                            fontStyle = FontStyle.Italic,
                                            color = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.padding(12.dp)
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // EXERCISE 2: THE MIRROR THAT NEVER LIES
                        Card(
                            colors = CardDefaults.cardColors(containerColor = DarkSurface),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(20.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Psychology,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.tertiary,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = "The Mirror That Never Lies",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = DarkOnBackground
                                    )
                                }

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = "Look beyond the masks of social approval or ego defense. What is one honest truth about your feelings or desire right now?",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = DarkOnBackground.copy(alpha = 0.8f)
                                )

                                Spacer(modifier = Modifier.height(14.dp))

                                OutlinedTextField(
                                    value = mirrorStoryText,
                                    onValueChange = {
                                        mirrorStoryText = it
                                        isMirrorSaved = false
                                    },
                                    placeholder = { Text("What truth does the Mirror reveal to you today?") },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("mirror_truth_input"),
                                    shape = RoundedCornerShape(12.dp),
                                    maxLines = 3,
                                    colors = OutlinedTextFieldDefaults.colors(
                                        unfocusedContainerColor = DarkBackground,
                                        focusedContainerColor = DarkBackground,
                                        focusedTextColor = DarkOnBackground,
                                        unfocusedTextColor = DarkOnBackground
                                    )
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                Button(
                                    onClick = {
                                        if (mirrorStoryText.isNotBlank()) {
                                            isMirrorSaved = true
                                            onSaveSession(
                                                0,
                                                "Mirror That Never Lies",
                                                "[The Mirror That Never Lies] Honest Truth: $mirrorStoryText"
                                            )
                                        }
                                    },
                                    enabled = mirrorStoryText.isNotBlank() && !isMirrorSaved,
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.tertiary
                                    )
                                ) {
                                    Text(if (isMirrorSaved) "Truth Recorded in Journal ✓" else "Record Honest Truth")
                                }
                            }
                        }
                    }

                    2 -> {
                        // TAB 3: STILLNESS BREATHING TIMER
                        Text(
                            text = "STILLNESS & BREATHING",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            letterSpacing = 1.5.sp
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = breathPhaseText,
                            style = MaterialTheme.typography.titleMedium,
                            fontStyle = FontStyle.Italic,
                            color = DarkOnBackground
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        // TIMER DURATION SELECTOR
                        if (!isRunning && !isFinished) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.padding(bottom = 16.dp)
                            ) {
                                listOf(1, 3, 5, 10).forEach { mins ->
                                    val selected = (selectedMinutes == mins)
                                    FilterChip(
                                        selected = selected,
                                        onClick = {
                                            selectedMinutes = mins
                                            remainingSeconds = mins * 60
                                        },
                                        label = { Text("$mins min") },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                                            selectedLabelColor = Color.White
                                        )
                                    )
                                }
                            }
                        }

                        // BREATHING ANIMATION CIRCLE
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(200.dp)
                                .padding(16.dp)
                        ) {
                            Surface(
                                modifier = Modifier
                                    .scale(breathAnim.value)
                                    .size(170.dp),
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                            ) {}

                            Surface(
                                modifier = Modifier.size(130.dp),
                                shape = CircleShape,
                                color = DarkSurface,
                                border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Chair,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(26.dp)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))

                                    val mins = remainingSeconds / 60
                                    val secs = remainingSeconds % 60
                                    Text(
                                        text = String.format("%02d:%02d", mins, secs),
                                        style = MaterialTheme.typography.headlineMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = DarkOnBackground
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // PLAY / PAUSE / RESET CONTROLS
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Button(
                                onClick = { isRunning = !isRunning },
                                shape = CircleShape,
                                modifier = Modifier
                                    .size(60.dp)
                                    .testTag("start_quiet_timer_btn"),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary
                                )
                            ) {
                                Icon(
                                    imageVector = if (isRunning) Icons.Default.Pause else Icons.Default.PlayArrow,
                                    contentDescription = if (isRunning) "Pause" else "Start",
                                    modifier = Modifier.size(28.dp)
                                )
                            }

                            IconButton(
                                onClick = {
                                    isRunning = false
                                    isFinished = false
                                    remainingSeconds = selectedMinutes * 60
                                    if (isAudioPlaying) {
                                        AmbientAudioPlayer.stop()
                                        isAudioPlaying = false
                                    }
                                },
                                modifier = Modifier
                                    .size(44.dp)
                                    .background(DarkSurface, CircleShape)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Refresh,
                                    contentDescription = "Reset Timer",
                                    tint = DarkOnBackground
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // REFLECTION NOTE FOR STILLNESS SESSION
                        Card(
                            colors = CardDefaults.cardColors(containerColor = DarkSurface),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(20.dp)) {
                                Text(
                                    text = "STILLNESS JOURNAL NOTE",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "What came to your mind while sitting in quiet reflection?",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = DarkOnBackground.copy(alpha = 0.8f)
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                OutlinedTextField(
                                    value = postReflectionNote,
                                    onValueChange = { postReflectionNote = it },
                                    placeholder = { Text("Log your stillness reflection...") },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("quiet_reflection_note_input"),
                                    shape = RoundedCornerShape(12.dp),
                                    maxLines = 3,
                                    colors = OutlinedTextFieldDefaults.colors(
                                        unfocusedContainerColor = DarkBackground,
                                        focusedContainerColor = DarkBackground,
                                        focusedTextColor = DarkOnBackground,
                                        unfocusedTextColor = DarkOnBackground
                                    )
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                Button(
                                    onClick = {
                                        val durationSecs = (selectedMinutes * 60) - remainingSeconds
                                        val mode = if (isAudioPlaying) "Soothing 432Hz Tone" else "Silent Quiet"
                                        onSaveSession(if (durationSecs > 0) durationSecs else selectedMinutes * 60, mode, postReflectionNote)
                                        isSessionSaved = true
                                        Toast.makeText(context, "Session Logged in Journal!", Toast.LENGTH_SHORT).show()
                                    },
                                    enabled = !isSessionSaved,
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.primary
                                    )
                                ) {
                                    Text(if (isSessionSaved) "Reflection Logged ✓" else "Log Session to Personal Space Journal")
                                }
                            }
                        }
                    }

                    3 -> {
                        // TAB 4: DAILY REFLECTION NOTIFICATION SYSTEM
                        DailyReflectionNotificationCard(context = context)
                    }
                }
            }
        }
    }
}

@Composable
fun ChairCardItem(
    chair: ChairType,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else DarkBackground
        ),
        border = BorderStroke(
            2.dp,
            if (isSelected) MaterialTheme.colorScheme.primary else DarkOnBackground.copy(alpha = 0.2f)
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Default.Chair,
                contentDescription = chair.title,
                tint = if (isSelected) MaterialTheme.colorScheme.primary else DarkOnBackground.copy(alpha = 0.7f),
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = chair.companionName,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else DarkOnBackground
            )
            Text(
                text = chair.role,
                style = MaterialTheme.typography.labelSmall,
                color = if (isSelected) MaterialTheme.colorScheme.primary else DarkOnBackground.copy(alpha = 0.6f)
            )
        }
    }
}

@Composable
fun DailyReflectionNotificationCard(context: android.content.Context) {
    var notificationsEnabled by remember { mutableStateOf(true) }
    var frequency by remember { mutableStateOf("Daily") }
    var timeOfDay by remember { mutableStateOf("Evening (8:00 PM)") }

    Card(
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.NotificationsActive,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Daily Reflection Reminders",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = DarkOnBackground
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Gently remind yourself to step into your Personal Space with reflection prompts inspired by 'The Fourth Chair' book series.",
                style = MaterialTheme.typography.bodySmall,
                color = DarkOnBackground.copy(alpha = 0.8f)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // FREQUENCY SELECTOR
            Text(
                text = "REMINDER FREQUENCY",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Daily", "Weekly").forEach { item ->
                    val selected = (frequency == item)
                    FilterChip(
                        selected = selected,
                        onClick = { frequency = item },
                        label = { Text(item) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // TIME OF DAY SELECTOR
            Text(
                text = "PREFERRED TIME",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Morning (8 AM)", "Evening (8 PM)").forEach { time ->
                    val selected = (timeOfDay == time)
                    FilterChip(
                        selected = selected,
                        onClick = { timeOfDay = time },
                        label = { Text(time) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.secondary,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // TRIGGER TEST NOTIFICATION BUTTON
            Button(
                onClick = {
                    NotificationHelper.showReflectionNotification(
                        context = context,
                        title = "The Fourth Chair • Reflection Time",
                        message = NotificationHelper.getRandomPrompt()
                    )
                    Toast.makeText(context, "Reflection notification sent to device!", Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("send_test_notification_btn"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Icon(
                    imageVector = Icons.Default.NotificationsActive,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Trigger Gentle Reflection Notification Now")
            }
        }
    }
}
