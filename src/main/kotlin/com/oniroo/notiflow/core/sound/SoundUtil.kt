package com.oniroo.notiflow.core.sound

import com.oniroo.notiflow.core.config.MessageConfig
import org.bukkit.entity.Player

object SoundUtil {
    fun playSound(plr: Player, messageConfig: MessageConfig) {
        val location = (messageConfig.sound?.location) ?: (plr.location)
        val sound = (messageConfig.sound?.sound) ?: (messageConfig.type.defaultSound) ?: return
        val volume = ((messageConfig.sound?.volume) ?: 1.0F).coerceAtLeast(0.0F)
        val pitch = (messageConfig.sound?.pitch ?: 1.0F).coerceIn(0.5F, 2.0F)

        plr.playSound(location, sound, volume, pitch)
    }
}