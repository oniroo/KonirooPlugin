package com.oniroo.notiflow.core.config

import com.oniroo.notiflow.dsl.NotiflowDSL

@NotiflowDSL
data class TitleConfig(
    val title: String? = null,
    val subtitle: String? = null,
    val fadeIn: Int = 10,
    val stay: Int = 60,
    val fadeOut: Int = 10
)
