package io.github.guobao2333.minamo

import android.app.Application
import io.github.guobao2333.minamo.data.AndroidMinamoRepository
import io.github.guobao2333.minamo.domain.repository.MinamoRepository

/** Application composition root. It is the only place that binds data implementations to domain ports. */
class MinamoApplication : Application() {
    fun createRepository(): MinamoRepository = AndroidMinamoRepository(this)
}
