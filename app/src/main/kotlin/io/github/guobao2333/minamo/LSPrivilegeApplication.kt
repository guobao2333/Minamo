package io.github.guobao2333.minamo

import android.app.Application
import io.github.guobao2333.minamo.data.AndroidLSPrivilegeRepository
import io.github.guobao2333.minamo.domain.repository.LSPrivilegeRepository

/** Application composition root. It is the only place that binds data implementations to domain ports. */
class LSPrivilegeApplication : Application() {
    fun createRepository(): LSPrivilegeRepository = AndroidLSPrivilegeRepository(this)
}
