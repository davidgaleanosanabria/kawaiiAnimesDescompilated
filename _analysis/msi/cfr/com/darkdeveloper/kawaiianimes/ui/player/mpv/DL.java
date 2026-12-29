/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sun.jna.Library
 *  com.sun.jna.Pointer
 *  kotlin.Metadata
 */
package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import com.sun.jna.Library;
import com.sun.jna.Pointer;
import kotlin.Metadata;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H&\u00a8\u0006\f\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/DL;", "Lcom/sun/jna/Library;", "dlopen", "Lcom/sun/jna/Pointer;", "path", "", "mode", "", "dlsym", "handle", "symbol", "Companion", "KawaiiAnimesKMP:composeApp"})
public interface DL
extends Library {
    public static final Companion Companion = com.darkdeveloper.kawaiianimes.ui.player.mpv.DL$Companion.$$INSTANCE;
    public static final int RTLD_LAZY = 1;

    public Pointer dlopen(String var1, int var2);

    public Pointer dlsym(Pointer var1, String var2);

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/DL$Companion;", "", "<init>", "()V", "RTLD_LAZY", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE;
        public static final int RTLD_LAZY = 1;

        private Companion() {
        }

        static {
            $$INSTANCE = new Companion();
        }
    }
}

