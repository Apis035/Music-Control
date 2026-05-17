package apis035.musiccontrol;

import com.gtnewhorizon.gtnhlib.config.Config;

@Config(modid = MusicControl.MODID)
public class Configuration {

    @Config.Name("[01] Enable custom music")
    @Config.Comment("Enable custom music playback")
    @Config.DefaultBoolean(true)
    public static boolean enableCustomMusic;

    @Config.Name("[02] Menu music")
    @Config.Comment("Select which music to play on menu screen")
    @Config.DefaultEnum("MENU")
    public static MusicType menuMusic;

    @Config.Name("[03] Game music")
    @Config.Comment("Select which music to play on game")
    @Config.DefaultEnum("GAME")
    public static MusicType gameMusic;

    @Config.Name("[04] Creative music")
    @Config.Comment("Select which music to play on creative mode")
    @Config.DefaultEnum("CREATIVE")
    public static MusicType creativeMusic;

    @Config.Name("[05] Nether music")
    @Config.Comment("Select which music to play on nether dimension")
    @Config.DefaultEnum("NETHER")
    public static MusicType netherMusic;

    @Config.Name("[06] End music")
    @Config.Comment("Select which music to play on end dimension")
    @Config.DefaultEnum("END")
    public static MusicType endMusic;

    @Config.Name("[07] End boss music")
    @Config.Comment("Select which music to play on end dimension boss fight music")
    @Config.DefaultEnum("END_BOSS")
    public static MusicType endBossMusic;

    @Config.Name("[08] Credits music")
    @Config.Comment("Select which music to play on credits screen")
    @Config.DefaultEnum("CREDITS")
    public static MusicType creditsMusic;

    @Config.Name("[09] Enable custom music delay")
    @Config.Comment("Enable custom delay for next music to play")
    @Config.DefaultBoolean(false)
    public static boolean enableCustomMusicDelay;

    @Config.Name("[10] Minimum music delay")
    @Config.Comment({
        "Minimum delay in seconds before next music plays",
        "Setting to 0 removes the delay"
    })
    @Config.RangeInt(min = 0, max = 20 * 60)
    @Config.DefaultInt(5)
    public static int minMusicDelay;

    @Config.Name("[11] Maximum music delay")
    @Config.Comment({
        "Maximum delay in seconds before next music plays",
        "Setting to 0 removes the delay"
    })
    @Config.RangeInt(min = 0, max = 20 * 60)
    @Config.DefaultInt(20)
    public static int maxMusicDelay;
}
