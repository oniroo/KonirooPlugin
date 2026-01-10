package com.oniroo.event

import com.oniroo.plugin.KonirooPlugin.Companion.konirooPlugin
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.event.player.PlayerJoinEvent

object InvincibleOnJoin : Listener {
    private val invinciblePlayers = mutableSetOf<Player>()

    @EventHandler
    fun onJoin(event: PlayerJoinEvent) {
        val player = event.player

        invinciblePlayers.add(player)

        Bukkit.getScheduler().runTaskLater(konirooPlugin, Runnable {
            invinciblePlayers.remove(player)
        }, 20L * 3)
    }

    @EventHandler
    fun onEntityDamage(event: EntityDamageEvent) {
        val entity = event.entity as Player
        printInvinciblePLayers()
        if (invinciblePlayers.contains(entity)) event.isCancelled = true
    }

    fun printInvinciblePLayers() = println(invinciblePlayers)
}