package com.oniroo.util

import org.bukkit.World

object WorldSettingHelper {
    fun setWeatherClear(world: World?) = world?.let { it.weatherDuration = 0 }
    fun setTimeDay(world: World?) = world?.let { it.time = 0L }
}