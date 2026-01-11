package com.oniroo.plugin

import com.oniroo.listener.OnJoin
import com.oniroo.listener.OnPlayerDamage
import com.oniroo.listener.OnSleep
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

        pm.registerEvents(OnJoin, this)
        pm.registerEvents(OnPlayerDamage, this)
        pm.registerEvents(OnSleep, this)
    }
}
