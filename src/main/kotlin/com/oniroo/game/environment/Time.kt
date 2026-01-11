package com.oniroo.game.environment

import org.bukkit.World

object Time {
    fun setDay(world: World?) = world?.let { it.time = 0L }
}