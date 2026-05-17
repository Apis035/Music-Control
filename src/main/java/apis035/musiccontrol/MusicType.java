package apis035.musiccontrol;

import java.util.Objects;
import java.util.function.Supplier;

import javax.annotation.Nullable;

import net.minecraft.client.audio.MusicTicker;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public enum MusicType {

    MENU,
    GAME,
    CREATIVE,
    NETHER,
    END,
    END_BOSS,
    CREDITS;

    @Nullable
    @SideOnly(Side.CLIENT)
    private Supplier<MusicTicker.MusicType> musicType;

    @SideOnly(Side.CLIENT)
    public void setMusicType(@Nullable Supplier<MusicTicker.MusicType> musicType) {
        this.musicType = musicType;
    }

    public static void init() {
        MENU.setMusicType(() -> MusicTicker.MusicType.MENU);
        GAME.setMusicType(() -> MusicTicker.MusicType.GAME);
        CREATIVE.setMusicType(() -> MusicTicker.MusicType.CREATIVE);
        NETHER.setMusicType(() -> MusicTicker.MusicType.NETHER);
        END.setMusicType(() -> MusicTicker.MusicType.END);
        END_BOSS.setMusicType(() -> MusicTicker.MusicType.END_BOSS);
        CREDITS.setMusicType(() -> MusicTicker.MusicType.CREDITS);
    }

    @SideOnly(Side.CLIENT)
    public Supplier<MusicTicker.MusicType> getMusicType() {
        return Objects.requireNonNull(musicType);
    }
}
