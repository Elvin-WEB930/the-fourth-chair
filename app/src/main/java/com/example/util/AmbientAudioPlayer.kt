package com.example.util

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.sin

object AmbientAudioPlayer {

    private var audioTrack: AudioTrack? = null
    private var playJob: Job? = null
    private var isPlaying = false

    fun startSoothingTone(scope: CoroutineScope) {
        if (isPlaying) return
        isPlaying = true

        playJob = scope.launch(Dispatchers.Default) {
            val sampleRate = 44100
            val numSamples = sampleRate // 1 second buffer loop
            val sample = DoubleArray(numSamples)
            val buffer = ShortArray(numSamples)

            // Warm relaxing harmonic frequencies (A432 Hz calming scale harmonics)
            val baseFreq = 432.0 // A432 tuning
            val harmonic1 = 540.0 // C# 5
            val harmonic2 = 648.0 // E 5

            for (i in 0 until numSamples) {
                val t = i.toDouble() / sampleRate
                // Soft sine wave mixture with a slow LFO pulse
                val lfo = 0.5 + 0.5 * sin(2.0 * Math.PI * 0.2 * t) // 0.2 Hz slow breath wave
                val wave = (0.5 * sin(2.0 * Math.PI * baseFreq * t) +
                            0.3 * sin(2.0 * Math.PI * harmonic1 * t) +
                            0.2 * sin(2.0 * Math.PI * harmonic2 * t)) * lfo * 0.15

                buffer[i] = (wave * Short.MAX_VALUE).toInt().toShort()
            }

            val bufferSize = AudioTrack.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            )

            try {
                audioTrack = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(bufferSize)
                    .setTransferMode(AudioTrack.MODE_STREAM)
                    .build()

                audioTrack?.play()

                while (isActive && isPlaying) {
                    audioTrack?.write(buffer, 0, buffer.size)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun stop() {
        isPlaying = false
        playJob?.cancel()
        playJob = null
        try {
            audioTrack?.stop()
            audioTrack?.release()
        } catch (e: Exception) {
            e.printStackTrace()
        }
        audioTrack = null
    }

    fun isCurrentlyPlaying(): Boolean = isPlaying
}
