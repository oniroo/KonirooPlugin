package com.oniroo.notiflow.core.config

import com.oniroo.notiflow.dsl.NotiflowDSL
import org.bukkit.Location
import org.bukkit.Sound

@NotiflowDSL
data class SoundConfig(
    val sound: Sound? = null,
    val volume: Float = 1.0F,
    val pitch: Float = 1.0F,
    val location: Location? = null
)