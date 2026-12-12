package io.github.yourname.hurtcolor

import net.fabricmc.api.ClientModInitializer

object HurtColor : ClientModInitializer {
    override fun onInitializeClient() {
        TintConfigManager.load()
    }
}
