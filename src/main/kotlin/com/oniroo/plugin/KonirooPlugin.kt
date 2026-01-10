package com.oniroo.plugin

import com.oniroo.event.InvincibleOnJoin
import com.oniroo.event.SleepOneMakeDay
import org.bukkit.plugin.java.JavaPlugin

class KonirooPlugin : JavaPlugin() {
    companion object {
        lateinit var konirooPlugin: KonirooPlugin
            private set
    }

    override fun onEnable() {
        konirooPlugin = this
        registerEvents()

        logger.info("KonirooPlugin Enabled")
    }

    override fun onDisable() {
        logger.info("KonirooPlugin Disabled")
    }

    private fun registerEvents() {
        val pm = server.pluginManager

        pm.registerEvents(InvincibleOnJoin, this)
        pm.registerEvents(SleepOneMakeDay, this)
    }
}
