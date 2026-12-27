package dev.guardian.remote.session

import org.junit.Assert.*
import org.junit.Test

class SessionGateTest {
    @Test fun inputIsBlockedUntilOwnerApproves() {
        val gate = SessionGate()
        assertFalse(gate.maySendRemoteInput())
        assertTrue(gate.requestApproval())
        assertFalse(gate.maySendRemoteInput())
        assertTrue(gate.approve())
        assertTrue(gate.maySendRemoteInput())
    }

    @Test fun duplicateRequestsAndApprovalsAreRejected() {
        val gate = SessionGate()
        assertTrue(gate.requestApproval())
        assertFalse(gate.requestApproval())
        assertTrue(gate.approve())
        assertFalse(gate.approve())
    }

    @Test fun revokeImmediatelyBlocksInput() {
        val gate = SessionGate()
        gate.requestApproval()
        gate.approve()
        gate.revoke()
        assertEquals(SessionGate.State.STOPPED, gate.state)
        assertFalse(gate.maySendRemoteInput())
    }

    @Test fun newSessionRequiresFreshApprovalAfterDisconnect() {
        val gate = SessionGate()
        gate.requestApproval()
        gate.approve()
        gate.revoke()
        assertFalse(gate.requestApproval())
        gate.resetAfterDisconnect()
        assertEquals(SessionGate.State.IDLE, gate.state)
        assertFalse(gate.maySendRemoteInput())
        assertTrue(gate.requestApproval())
        assertFalse(gate.maySendRemoteInput())
    }

    @Test fun cannotApproveWithoutPendingRequest() {
        val gate = SessionGate()
        assertFalse(gate.approve())
        assertEquals(SessionGate.State.IDLE, gate.state)
    }
}
