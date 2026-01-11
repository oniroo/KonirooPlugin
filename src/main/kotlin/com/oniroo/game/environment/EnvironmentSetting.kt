package com.oniroo.game.environment

import com.oniroo.plugin.KonirooPlugin.Companion.konirooPlugin
import org.bukkit.Bukkit
import org.bukkit.World

object EnvironmentSetting {
    fun setDayWhenSleep(world: World?) {
        Bukkit.getScheduler().runTaskLater(konirooPlugin, Runnable {
            Time.setDay(world)
            Weather.setClear(world)
        }, 20L * 3)
    }
}