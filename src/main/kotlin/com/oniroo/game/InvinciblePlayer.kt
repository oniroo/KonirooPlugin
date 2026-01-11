package com.oniroo.game

import com.oniroo.plugin.KonirooPlugin.Companion.konirooPlugin
import org.bukkit.Bukkit
import org.bukkit.entity.Player

class InvinciblePlayer(val targetPlayer: Player) {
    companion object {
        private val invinciblePlayers = mutableSetOf<Player>()
        fun isInvincible(targetPlayer: Player) = invinciblePlayers.contains(targetPlayer)
    }

    fun makeInvincible(player: Player = targetPlayer) = invinciblePlayers.add(player)

    fun makeInvincibleFor(second: Int, player: Player = targetPlayer) {
        makeInvincible(player)

        Bukkit.getScheduler().runTaskLater(konirooPlugin, Runnable {
            invinciblePlayers.remove(player)
        }, 20L * second)
    }
}