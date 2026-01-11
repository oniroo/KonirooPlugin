package com.oniroo.listener

import com.oniroo.game.environment.EnvironmentSetting
import io.papermc.paper.event.player.PlayerDeepSleepEvent
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener

object OnSleep : Listener {
    @EventHandler
    fun onPlayerSleep(event: PlayerDeepSleepEvent) {
        val world = event.player.world
        EnvironmentSetting.setDayWhenSleep(world)
    }
}