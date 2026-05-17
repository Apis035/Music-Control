package apis035.musiccontrol;

import com.gtnewhorizon.gtnhlib.config.ConfigurationManager;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

@Mod(
    modid = MusicControl.MODID,
    version = Tags.VERSION,
    name = "MusicControl",
    acceptedMinecraftVersions = "[1.7.10]",
    dependencies = "required-after:gtnhlib;required-after:unimixins"
)
public class MusicControl {

    public static final String MODID = "musiccontrol";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        if (event.getSide().isClient()) {
            MusicType.init();
            ConfigurationManager.registerConfig(Configuration.class);
        }
    }
}
