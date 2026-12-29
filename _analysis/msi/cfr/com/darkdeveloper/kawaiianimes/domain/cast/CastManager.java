/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlinx.coroutines.flow.StateFlow
 */
package com.darkdeveloper.kawaiianimes.domain.cast;

import com.darkdeveloper.kawaiianimes.domain.cast.CastDevice;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDiscoveryState;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPlaybackState;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u001e\u001a\u00020\u001fH&J\b\u0010 \u001a\u00020\u001fH&J\u0010\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u000bH&J\b\u0010#\u001a\u00020\u001fH&JH\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u000e2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0'2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000e2\b\b\u0002\u0010*\u001a\u00020\u00182\b\b\u0002\u0010+\u001a\u00020\u000eH&J\u0010\u0010,\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u000eH&J\u0010\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020/H&J\b\u00100\u001a\u00020\u001fH&J\b\u00101\u001a\u00020\u001fH&J\b\u00102\u001a\u00020\u001fH&J\u0010\u00103\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u0018H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006R\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006R\u001e\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00130\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0006R\u001a\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0006R\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u0006R\u0018\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u0006R\u0018\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u0006\u00a8\u00064\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/cast/CastManager;", "", "playback", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "getPlayback", "()Lkotlinx/coroutines/flow/StateFlow;", "discovery", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDiscoveryState;", "getDiscovery", "lastDevice", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "getLastDevice", "error", "", "getError", "isCasting", "", "availableDevices", "", "getAvailableDevices", "connectedDevice", "getConnectedDevice", "castPosition", "", "getCastPosition", "castDuration", "getCastDuration", "castIsPlaying", "getCastIsPlaying", "startDiscovery", "", "stopDiscovery", "connectToDevice", "device", "disconnect", "castMedia", "streamUrl", "headers", "", "title", "poster", "positionMs", "mediaKey", "prepareEpisodeChange", "setVolume", "volume", "", "play", "pause", "stop", "seekTo", "KawaiiAnimesKMP:composeApp"})
public interface CastManager {
    public StateFlow<CastPlaybackState> getPlayback();

    public StateFlow<CastDiscoveryState> getDiscovery();

    public StateFlow<CastDevice> getLastDevice();

    public StateFlow<String> getError();

    public StateFlow<Boolean> isCasting();

    public StateFlow<List<CastDevice>> getAvailableDevices();

    public StateFlow<CastDevice> getConnectedDevice();

    public StateFlow<Long> getCastPosition();

    public StateFlow<Long> getCastDuration();

    public StateFlow<Boolean> getCastIsPlaying();

    public void startDiscovery();

    public void stopDiscovery();

    public void connectToDevice(CastDevice var1);

    public void disconnect();

    public void castMedia(String var1, Map<String, String> var2, String var3, String var4, long var5, String var7);

    public static /* synthetic */ void castMedia$default(CastManager castManager, String string2, Map map2, String string3, String string4, long l, String string5, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: castMedia");
        }
        if ((n & 0x10) != 0) {
            l = 0L;
        }
        if ((n & 0x20) != 0) {
            string5 = "";
        }
        castManager.castMedia(string2, map2, string3, string4, l, string5);
    }

    public void prepareEpisodeChange(String var1);

    public void setVolume(float var1);

    public void play();

    public void pause();

    public void stop();

    public void seekTo(long var1);

    @Metadata(mv={2, 4, 0}, k=3, xi=816)
    public static final class DefaultImpls {
        private static /* synthetic */ void castMedia$default(CastManager castManager, String string2, Map map2, String string3, String string4, long l, String string5, int n, Object object) {
            CastManager.castMedia$default(castManager, string2, map2, string3, string4, l, string5, n, object);
        }
    }
}

