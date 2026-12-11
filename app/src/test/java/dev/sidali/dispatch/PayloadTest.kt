package dev.sidali.dispatch

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PayloadTest {
    @Test fun otherAppsContentIsAccepted() {
        assertTrue(Payload.isAccepted("content", "com.android.providers.media.documents"))
        assertTrue(Payload.isAccepted("content", "media"))
        assertTrue(Payload.isAccepted("CONTENT", "com.example.fileprovider"))
    }

    @Test fun fileUrisAreRefused() {
        assertFalse(Payload.isAccepted("file", ""))
        assertFalse(Payload.isAccepted("file", null))
        assertFalse(Payload.isAccepted("FILE", "localhost"))
    }

    @Test fun otherSchemesAreRefused() {
        assertFalse(Payload.isAccepted(null, "media"))
        assertFalse(Payload.isAccepted("http", "example.com"))
        assertFalse(Payload.isAccepted("android.resource", "dev.sidali.dispatch"))
    }

    @Test fun dispatchOwnProviderIsRefused() {
        assertFalse(Payload.isAccepted("content", Clips.AUTHORITY))
        assertFalse(Payload.isAccepted("content", "DEV.SIDALI.DISPATCH.CLIPS"))
        assertFalse(Payload.isAccepted("content", "0@dev.sidali.dispatch.clips"))
        assertFalse(Payload.isAccepted("content", "10@dev.sidali.dispatch.clips"))
        assertFalse(Payload.isAccepted("content", "dev.sidali.dispatch.clips:80"))
        assertFalse(Payload.isAccepted("content", ""))
        assertFalse(Payload.isAccepted("content", null))
    }
}
