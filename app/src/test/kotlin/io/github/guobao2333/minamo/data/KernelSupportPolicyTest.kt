package io.github.guobao2333.minamo.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class KernelSupportPolicyTest {
    @Test
    fun `only matching 4 point 14 kernels are supported`() {
        assertTrue(KernelSupportPolicy.isSupported("4.14.168+", hasMatchingProfile = true))
        assertTrue(KernelSupportPolicy.isSupported("4.14.186-perf", hasMatchingProfile = true))

        assertFalse(KernelSupportPolicy.isSupported("4.14.168+", hasMatchingProfile = false))
        assertFalse(KernelSupportPolicy.isSupported("4.19.113", hasMatchingProfile = true))
        assertFalse(KernelSupportPolicy.isSupported("5.4.210", hasMatchingProfile = true))
        assertFalse(KernelSupportPolicy.isSupported("5.10.198", hasMatchingProfile = true))
        assertFalse(KernelSupportPolicy.isSupported("5.15.194", hasMatchingProfile = true))
        assertFalse(KernelSupportPolicy.isSupported("6.1.157", hasMatchingProfile = true))
        assertFalse(KernelSupportPolicy.isSupported("6.6.118", hasMatchingProfile = true))
        assertFalse(KernelSupportPolicy.isSupported("6.12.38", hasMatchingProfile = true))
        assertFalse(KernelSupportPolicy.isSupported("unknown", hasMatchingProfile = true))
    }
}
