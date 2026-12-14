package settingdust.mod_sets.minecraft

import settingdust.mod_sets.ModSets
import settingdust.mod_sets.util.LoaderAdapter
import java.util.function.Supplier

internal object ModSetsFancyMenuCompat {
    private const val SCREEN_FACTORY = "de.keksuccino.fancymenu.customization.screen.ScreenInstanceFactory"

    fun register() {
        if (!LoaderAdapter.get().isModLoaded("fancymenu")) return

        runCatching {
            val factory = Class.forName(SCREEN_FACTORY, true, Thread.currentThread().contextClassLoader)
            factory.getMethod("registerScreenProvider", String::class.java, Supplier::class.java)
                .invoke(null, ModSetsFancyMenuScreen::class.java.name, Supplier { ModSetsFancyMenuScreen() })
        }.onFailure { ModSets.LOGGER.warn("Failed to register the Mod Sets screen with FancyMenu", it) }
    }
}