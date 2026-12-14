package settingdust.mod_sets.minecraft

import me.fzzyhmstrs.fzzy_config.api.ConfigApi
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.screens.Screen
import net.minecraft.network.chat.Component
import settingdust.mod_sets.ModSets

class ModSetsFancyMenuScreen : Screen(Component.literal("Mod Sets")) {
    private val returnScreen = Minecraft.getInstance().screen
    private var openedConfig = false
    private var returnedFromConfig = false

    override fun init() {
        super.init()
        if (returnedFromConfig) {
            Minecraft.getInstance().setScreen(returnScreen)
            return
        }
        if (!openedConfig) {
            openedConfig = true
            ConfigApi.openScreen(ModSets.ID)
        }
    }

    override fun removed() {
        if (openedConfig) returnedFromConfig = true
    }

    override fun onClose() {
        Minecraft.getInstance().setScreen(returnScreen)
    }
}