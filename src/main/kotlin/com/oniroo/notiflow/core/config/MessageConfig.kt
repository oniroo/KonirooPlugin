package com.oniroo.notiflow.core.config

import com.oniroo.notiflow.core.message.MessageTypes
import com.oniroo.notiflow.dsl.NotiflowDSL

@NotiflowDSL
data class MessageConfig(
    var type: MessageTypes = MessageTypes.PASS,
    var message: String? = null,
    var broadcast: Boolean = false,
    var sound: SoundConfig? = null,
    var title: TitleConfig? = null
)
