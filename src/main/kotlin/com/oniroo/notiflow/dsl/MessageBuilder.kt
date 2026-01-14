package com.oniroo.notiflow.dsl

import com.oniroo.notiflow.core.config.MessageConfig
import com.oniroo.notiflow.core.config.SoundConfig
import com.oniroo.notiflow.core.config.TitleConfig
import com.oniroo.notiflow.core.message.MessageTypes
import com.oniroo.notiflow.dsl.builder.SoundConfigBuilder
import com.oniroo.notiflow.dsl.builder.TitleConfigBuilder

@NotiflowDSL @Suppress("unused")
class MessageBuilder {
    var type: MessageTypes = MessageTypes.PASS
    var message: String? = null
    var broadcast: Boolean = false
    var sound: SoundConfig? = null
    var title: TitleConfig? = null

    fun sound(block: SoundConfigBuilder.() -> Unit) {
        sound = SoundConfigBuilder().apply(block).build()
    }

    fun title(block: TitleConfigBuilder.() -> Unit) {
        title = TitleConfigBuilder().apply(block).build()
    }

    fun build(): MessageConfig =
        MessageConfig(type, message, broadcast, sound, title)
}