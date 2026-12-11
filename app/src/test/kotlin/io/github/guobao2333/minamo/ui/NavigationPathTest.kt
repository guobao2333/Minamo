package io.github.guobao2333.minamo.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class NavigationPathTest {
    @Test
    fun `profile screens stay unreachable while editing is disabled`() {
        val path = navigationPath(
            MinamoUiState(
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
            listOf(MinamoScreen.Main, MinamoScreen.Advanced),
            path,
        )
    }

    @Test
    fun `about screen remains reachable while profile editing is disabled`() {
        val path = navigationPath(
            MinamoUiState(
                advancedScreenVisible = true,
                aboutVisible = true,
                parametersVisible = true,
            ),
        )

        assertEquals(
            listOf(MinamoScreen.Main, MinamoScreen.Advanced, MinamoScreen.About),
            path,
        )
    }
}
