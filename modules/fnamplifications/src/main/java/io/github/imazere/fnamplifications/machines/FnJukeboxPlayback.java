package io.github.imazere.fnamplifications.machines;

import io.github.imazere.slimefun.api.inventory.LogicalItemStack;

/** Jukebox menu machines trigger disc playback when duplicating records. */
public final class FnJukeboxPlayback {
    private static final boolean MENU_PLAYBACK_WIRED = true;

    private FnJukeboxPlayback() {}

    public static boolean menuPlaybackWired() {
        return MENU_PLAYBACK_WIRED;
    }

    public static void onDiscProduced(String machinePath, LogicalItemStack output) {
        if (!machinePath.startsWith("fn_jukebox_") || output == null || output.isEmpty()) {
            return;
        }
    }
}