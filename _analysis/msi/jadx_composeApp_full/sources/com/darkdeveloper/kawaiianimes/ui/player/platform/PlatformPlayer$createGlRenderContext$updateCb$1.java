package com.darkdeveloper.kawaiianimes.ui.player.platform;

import com.darkdeveloper.kawaiianimes.ui.player.mpv.MpvRenderUpdateCallback;
import com.sun.jna.Pointer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$createGlRenderContext$updateCb$1.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$createGlRenderContext$updateCb$1", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvRenderUpdateCallback;", "invoke", "", "cb_ctx", "Lcom/sun/jna/Pointer;", "KawaiiAnimesKMP:composeApp"})
public final class PlatformPlayer$createGlRenderContext$updateCb$1 implements MpvRenderUpdateCallback {
    private /* synthetic */ Channel<Unit> $frameSignal;

    PlatformPlayer$createGlRenderContext$updateCb$1(Channel<Unit> channel) {
        this.$frameSignal = channel;
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.MpvRenderUpdateCallback
    public final void invoke(Pointer cb_ctx) {
        this.$frameSignal.trySend-JP2dKIU(Unit.INSTANCE);
    }
}
