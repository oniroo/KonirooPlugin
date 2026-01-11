package com.oniroo.listener

import com.oniroo.game.InvinciblePlayer
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent

object OnJoin : Listener {
    @EventHandler
    fun onJoin(event: PlayerJoinEvent) {
        val player = event.player
        val invinciblePlayer = InvinciblePlayer(player)

        invinciblePlayer.makeInvincibleFor(3)
    }
}