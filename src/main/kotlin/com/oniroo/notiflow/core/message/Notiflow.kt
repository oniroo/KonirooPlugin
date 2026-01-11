package com.oniroo.notiflow.core.message

import com.oniroo.notiflow.core.config.MessageConfig
import com.oniroo.notiflow.core.sound.SoundUtil
import com.oniroo.notiflow.core.title.TitleUtil
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.Component.text
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import net.kyori.adventure.text.format.TextDecoration as TD

object Notiflow {
    fun send(player: Player?, config: MessageConfig) {
        if (player == null || !player.isOnline) return
        deliver(listOf(player), config)
    }

    fun sendAll(config: MessageConfig) {
        deliver(Bukkit.getOnlinePlayers(), config)
    }

    private fun deliver(players: Collection<Player>, config: MessageConfig) {
        val component = buildComponent(config)

        players.forEach { p ->
            p.sendMessage(component)
            config.title?.let { TitleUtil.showTitle(p, config, it) }
             SoundUtil.playSound(p, config)
        }
    }

    private fun buildComponent(config: MessageConfig): Component {
        val base = config.message ?: config.type.defaultMessage
        return text(base)
            .color(config.type.color)
            .decoration(TD.BOLD, true)
    }
}