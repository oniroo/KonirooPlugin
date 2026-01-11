package com.oniroo.game.environment

import org.bukkit.World

object Weather {
    fun setClear(world: World?) = world?.let {
        it.weatherDuration = 0
        it.isThundering = false
    }
}