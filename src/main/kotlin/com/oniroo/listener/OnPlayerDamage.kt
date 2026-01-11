package com.oniroo.listener

import com.oniroo.game.InvinciblePlayer
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageEvent

object OnPlayerDamage : Listener {
    @EventHandler
    fun onPlayerDamage(event: EntityDamageEvent) {
        val player = event.entity as Player

        if (InvinciblePlayer.isInvincible(player)) event.isCancelled = true
    }
}