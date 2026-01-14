package com.oniroo.notiflow.dsl

import com.oniroo.notiflow.core.message.Notiflow
import org.bukkit.entity.Player

@Suppress("unused")
fun Notiflow.send(player: Player, block: MessageBuilder.() -> Unit) {
    val config = MessageBuilder().apply(block).build()
    send(player, config)
}

@Suppress("unused")
fun Notiflow.sendAll(block: MessageBuilder.() -> Unit) {
    val config = MessageBuilder().apply(block).build()
    sendAll(config)
}