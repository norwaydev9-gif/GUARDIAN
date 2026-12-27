package dev.guardian.remote.session

/**
 * Local safety gate for the future remote-session transport.
 * This is not a network protocol. A transport must request approval on the
 * controlled device and receive explicit approval before enabling remote input.
 */
class SessionGate {
    enum class State { IDLE, AWAITING_APPROVAL, ACTIVE, STOPPED }

    var state: State = State.IDLE
        private set

    fun requestApproval(): Boolean {
        if (state == State.ACTIVE || state == State.AWAITING_APPROVAL) return false
        state = State.AWAITING_APPROVAL
        return true
    }

    fun approve(): Boolean {
        if (state != State.AWAITING_APPROVAL) return false
        state = State.ACTIVE
        return true
    }

    fun maySendRemoteInput(): Boolean = state == State.ACTIVE

    fun revoke() {
        state = State.STOPPED
    }

    fun resetAfterDisconnect() {
        if (state != State.IDLE) state = State.IDLE
    }
}
