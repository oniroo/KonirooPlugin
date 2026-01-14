package com.oniroo.keybound.builders

import com.oniroo.keybound.KeyBoundDSL
import org.bukkit.entity.Entity
import org.bukkit.persistence.PersistentDataContainer
import org.bukkit.plugin.Plugin

@KeyBoundDSL
class EntityBuilder(@Suppress("unused") private val plugin: Plugin, private val entity: Entity) : Buildable<Entity> {
    override val target = entity
    override val container: PersistentDataContainer
        get() = entity.persistentDataContainer
}
