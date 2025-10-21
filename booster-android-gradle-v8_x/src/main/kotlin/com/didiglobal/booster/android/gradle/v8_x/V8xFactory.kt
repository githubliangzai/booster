package com.didiglobal.booster.android.gradle.v8_x

import com.android.repository.Revision
import com.didiglobal.booster.gradle.AGPInterface
import com.didiglobal.booster.gradle.AGPInterfaceFactory
import com.google.auto.service.AutoService

/**
 * Factory for creating AGPInterface implementation for Android Gradle Plugin 8.x
 * 
 * Supports AGP versions 8.0 through 8.6 and beyond
 */
@AutoService(AGPInterfaceFactory::class)
class V8xFactory : AGPInterfaceFactory {

    override val revision: Revision = Revision(8, 0, 0)

    override fun newAGPInterface(): AGPInterface = V8x

}
