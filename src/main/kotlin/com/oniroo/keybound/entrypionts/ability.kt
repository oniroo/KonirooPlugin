package com.oniroo.keybound.entrypionts

import com.oniroo.keybound.KeyBoundDSL
import com.oniroo.keybound.builders.AbilityRegistry
import org.bukkit.entity.Player
import org.bukkit.event.Event

@KeyBoundDSL @Suppress("unused")
fun ability(key: String, block: (Player, Event) -> Unit) {
    AbilityRegistry.register(key, block)
}