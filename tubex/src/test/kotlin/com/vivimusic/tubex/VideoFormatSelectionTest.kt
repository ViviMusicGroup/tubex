package com.vivimusic.tubex

import com.vivimusic.tubex.extraction.ContentHints
import com.vivimusic.tubex.extraction.ExtractedStream
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class VideoFormatSelectionTest {
    @Test
    fun contentHintsDefaultsToAudioOnlyAndWithVideoEnablesIt() {
        val defaultHints = ContentHints()
        assertFalse(defaultHints.includeVideo)

        val videoHints = defaultHints.withVideo()
        assertTrue(videoHints.includeVideo)
    }

    @Test
    fun extractedStreamDefaultsToEmptyVideoFormats() {
        val stream = ExtractedStream(
            videoId = "abc",
            itag = 251,
            audioUrl = "https://example.com/audio",
            mimeType = "audio/webm",
            codecs = "opus",
            bitrate = 128000,
            sampleRate = 48000,
            contentLengthBytes = 1024L,
            loudnessDb = null,
            perceptualLoudnessDb = null,
            clientName = "TVHTML5_SIMPLY",
            headers = emptyMap(),
            expiresAt = null,
            mediaMetadata = null,
            playbackTracking = null,
        )
        assertTrue(stream.videoFormats.isEmpty())
        assertEquals(251, stream.itag)
    }
}

