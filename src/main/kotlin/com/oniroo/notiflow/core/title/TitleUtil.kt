package com.oniroo.notiflow.core.title

import com.oniroo.notiflow.core.config.MessageConfig
import com.oniroo.notiflow.core.config.TitleConfig
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.Component.text
import net.kyori.adventure.title.Title
import org.bukkit.entity.Player
import java.time.Duration
import net.kyori.adventure.text.format.NamedTextColor as C
import net.kyori.adventure.text.format.TextDecoration as TD

object TitleUtil {
    fun showTitle(plr: Player, messageConfig: MessageConfig, titleConfig: TitleConfig) {
        val titleText = titleConfig.title ?: (messageConfig.message ?: messageConfig.type.defaultMessage)
        val titleComponent = text(titleText)
            .color(messageConfig.type.color)
            .decoration(TD.BOLD, true)

        val subtitleComponent = titleConfig.subtitle?.let { text(it).color(C.GRAY) } ?: Component.empty()

        val duration = Title.Times.times(
            ticksToDuration(titleConfig.fadeIn),
            ticksToDuration(titleConfig.stay),
            ticksToDuration(titleConfig.fadeOut)
        )

        plr.showTitle(Title.title(titleComponent, subtitleComponent, duration))
    }

    private fun ticksToDuration(ticks: Int): Duration =
        Duration.ofMillis((ticks.coerceAtLeast(0) * 50L))
}
