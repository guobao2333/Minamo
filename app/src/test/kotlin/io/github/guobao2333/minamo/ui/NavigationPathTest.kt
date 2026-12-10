package io.github.guobao2333.minamo.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class NavigationPathTest {
    @Test
    fun `profile screens stay unreachable while editing is disabled`() {
        val path = navigationPath(
            LSPrivilegeUiState(
                advancedScreenVisible = true,
                parametersVisible = true,
                loadConfigVisible = true,
                builtinScreenVisible = true,
                userProfileDetail = "example.conf",
                profileOverrideVisible = true,
                advancedOverrideVisible = true,
            ),
        )

        assertEquals(
            listOf(LSPrivilegeScreen.Main, LSPrivilegeScreen.Advanced),
            path,
        )
    }

    @Test
    fun `about screen remains reachable while profile editing is disabled`() {
        val path = navigationPath(
            LSPrivilegeUiState(
                advancedScreenVisible = true,
                aboutVisible = true,
                parametersVisible = true,
            ),
        )

        assertEquals(
            listOf(LSPrivilegeScreen.Main, LSPrivilegeScreen.Advanced, LSPrivilegeScreen.About),
            path,
        )
    }
}
