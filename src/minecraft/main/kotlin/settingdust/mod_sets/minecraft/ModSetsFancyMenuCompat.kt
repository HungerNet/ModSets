package settingdust.mod_sets.minecraft

import settingdust.mod_sets.ModSets
import settingdust.mod_sets.util.LoaderAdapter
import net.minecraft.client.gui.screens.Screen
import java.util.function.Function

internal object ModSetsFancyMenuCompat {
    private const val SCREEN_FACTORY = "de.keksuccino.fancymenu.customization.screen.ScreenInstanceFactory"

    fun register() {
        if (!LoaderAdapter.get().isModLoaded("fancymenu")) return

        runCatching {
            val factory = Class.forName(SCREEN_FACTORY, true, Thread.currentThread().contextClassLoader)
            val provider = Function<Any, Screen> { context ->
                val parent = context.javaClass.getMethod("parentScreen").invoke(context) as? Screen
                ModSetsFancyMenuScreen(parent)
            }
            factory.getMethod("registerContextAwareScreenProvider", String::class.java, Function::class.java)
                .invoke(null, ModSetsFancyMenuScreen::class.java.name, provider)
        }.onFailure { ModSets.LOGGER.warn("Failed to register the Mod Sets screen with FancyMenu", it) }
    }
}