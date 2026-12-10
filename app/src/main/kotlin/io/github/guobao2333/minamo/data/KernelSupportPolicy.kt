package io.github.guobao2333.minamo.data

/** Kernel versions that this Minamo fork is willing to execute on. */
internal object KernelSupportPolicy {
    fun isSupported(release: String, hasMatchingProfile: Boolean): Boolean =
        isTargetRelease(release) && hasMatchingProfile

    private fun isTargetRelease(release: String): Boolean =
        release == "4.14" || release.startsWith("4.14.")
}
