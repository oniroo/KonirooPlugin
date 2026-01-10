package com.oniroo.event

import com.oniroo.plugin.KonirooPlugin.Companion.konirooPlugin
import com.oniroo.util.WorldSettingHelper.setTimeDay
import com.oniroo.util.WorldSettingHelper.setWeatherClear
import io.papermc.paper.event.player.PlayerDeepSleepEvent
import org.bukkit.Bukkit
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener

object SleepOneMakeDay : Listener {
    @EventHandler
    fun onPlayerSleep(event: PlayerDeepSleepEvent) {
        val world = event.player.world

        Bukkit.getScheduler().runTaskLater(konirooPlugin, Runnable {
            setTimeDay(world)
            setWeatherClear(world)
            world.isThundering = false
        }, 20L * 3)
    }
}