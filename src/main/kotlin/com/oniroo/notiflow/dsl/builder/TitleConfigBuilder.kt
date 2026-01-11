package com.oniroo.notiflow.dsl.builder

import com.oniroo.notiflow.core.config.TitleConfig

class TitleConfigBuilder {
    var title: String? = null
    var subtitle: String? = null
    var fadeIn: Int = 10
    var stay: Int = 60
    var fadeOut: Int = 10

    fun build() = TitleConfig(title, subtitle, fadeIn, stay, fadeOut)
}
