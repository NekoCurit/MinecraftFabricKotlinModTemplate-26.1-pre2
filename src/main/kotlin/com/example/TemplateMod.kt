package com.example

import net.fabricmc.api.ModInitializer
import org.slf4j.LoggerFactory

class TemplateMod: ModInitializer {

    companion object {
        const val MOD_ID: String = "template-mod"

        // This logger is used to write text to the console and the log file.
        // It is considered best practice to use your mod id as the logger's name.
        // That way, it's clear which mod wrote info, warnings, and errors.
        val LOGGER = LoggerFactory.getLogger(MOD_ID)!!
    }

    override fun onInitialize() {
        LOGGER.info("$MOD_ID Initialized")
    }
}