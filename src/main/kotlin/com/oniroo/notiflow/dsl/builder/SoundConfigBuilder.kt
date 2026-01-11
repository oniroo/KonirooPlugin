package com.oniroo.notiflow.dsl.builder

import com.oniroo.notiflow.core.config.SoundConfig
import org.bukkit.Location
import org.bukkit.Sound

class SoundConfigBuilder {
    var sound: Sound? = null
    var volume: Float = 1.0F
    var pitch: Float = 1.0F
    var location: Location? = null

    fun build() = SoundConfig(sound, volume, pitch, location)
}
