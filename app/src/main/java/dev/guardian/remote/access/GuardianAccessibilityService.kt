package dev.guardian.remote.access

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.util.Log

/**
 * User-enabled accessibility endpoint. It intentionally performs no remote
 * actions until an authenticated, consented control channel is implemented.
 */
class GuardianAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // No event contents are collected or transmitted.
    }

    override fun onInterrupt() {
        Log.i(TAG, "Accessibility service interrupted")
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        Log.i(TAG, "Accessibility enabled by device owner")
    }

    companion object { private const val TAG = "GuardianAccess" }
}