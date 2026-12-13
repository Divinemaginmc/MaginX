package com.maginx.agent.data.ai.tools

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WorkspaceToolApprovalTest {
    @Test
    fun `file mutations require approval by default`() {
        assertTrue(resolveWorkspaceToolApproval("workspace_write_file", emptyMap()))
        assertTrue(resolveWorkspaceToolApproval("workspace_edit_file", emptyMap()))
        assertTrue(resolveWorkspaceToolApproval("workspace_shell", emptyMap()))
        assertFalse(resolveWorkspaceToolApproval("workspace_read_file", emptyMap()))
    }

    @Test
    fun `explicit workspace overrides take precedence over defaults`() {
        assertFalse(resolveWorkspaceToolApproval("workspace_write_file", mapOf("workspace_write_file" to false)))
        assertTrue(resolveWorkspaceToolApproval("workspace_read_file", mapOf("workspace_read_file" to true)))
    }
}
