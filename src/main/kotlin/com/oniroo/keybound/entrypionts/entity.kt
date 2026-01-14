package com.oniroo.keybound.entrypionts

import com.oniroo.keybound.KeyBoundDSL
import com.oniroo.keybound.builders.EntityBuilder
import org.bukkit.entity.Entity
import org.bukkit.plugin.Plugin

@KeyBoundDSL @Suppress("unused")
fun entity(plugin: Plugin, entity: Entity, blockDsl: EntityBuilder.() -> Unit) {
    EntityBuilder(plugin, entity).blockDsl()
}