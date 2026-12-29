package com.darkdeveloper.kawaiianimes.domain.cast;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: CastManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/cast/CastManager.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u001e\u001a\u00020\u001fH&J\b\u0010 \u001a\u00020\u001fH&J\u0010\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u000bH&J\b\u0010#\u001a\u00020\u001fH&JH\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u000e2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0'2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000e2\b\b\u0002\u0010*\u001a\u00020\u00182\b\b\u0002\u0010+\u001a\u00020\u000eH&J\u0010\u0010,\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u000eH&J\u0010\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020/H&J\b\u00100\u001a\u00020\u001fH&J\b\u00101\u001a\u00020\u001fH&J\b\u00102\u001a\u00020\u001fH&J\u0010\u00103\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u0018H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006R\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006R\u001e\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00130\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0006R\u001a\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0006R\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0006R\u0018\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0006R\u0018\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0006¨\u00064À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/cast/CastManager;", "", "playback", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "getPlayback", "()Lkotlinx/coroutines/flow/StateFlow;", "discovery", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDiscoveryState;", "getDiscovery", "lastDevice", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "getLastDevice", "error", "", "getError", "isCasting", "", "availableDevices", "", "getAvailableDevices", "connectedDevice", "getConnectedDevice", "castPosition", "", "getCastPosition", "castDuration", "getCastDuration", "castIsPlaying", "getCastIsPlaying", "startDiscovery", "", "stopDiscovery", "connectToDevice", "device", "disconnect", "castMedia", "streamUrl", "headers", "", "title", "poster", "positionMs", "mediaKey", "prepareEpisodeChange", "setVolume", "volume", "", "play", "pause", "stop", "seekTo", "KawaiiAnimesKMP:composeApp"})
public interface CastManager {
    StateFlow<CastPlaybackState> getPlayback();

    StateFlow<CastDiscoveryState> getDiscovery();

    StateFlow<CastDevice> getLastDevice();

    StateFlow<String> getError();

    StateFlow<Boolean> isCasting();

    StateFlow<List<CastDevice>> getAvailableDevices();

    StateFlow<CastDevice> getConnectedDevice();

    StateFlow<Long> getCastPosition();

    StateFlow<Long> getCastDuration();

    StateFlow<Boolean> getCastIsPlaying();

    void startDiscovery();

    void stopDiscovery();

    void connectToDevice(CastDevice device);

    void disconnect();

    void castMedia(String streamUrl, Map<String, String> headers, String title, String poster, long positionMs, String mediaKey);

    void prepareEpisodeChange(String mediaKey);

    void setVolume(float volume);

    void play();

    void pause();

    void stop();

    void seekTo(long positionMs);

    /* JADX INFO: compiled from: CastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/cast/CastManager$DefaultImpls.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void castMedia$default(CastManager castManager, String str, Map map, String str2, String str3, long j, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: castMedia");
        }
        if ((i & 16) != 0) {
            j = 0;
        }
        if ((i & 32) != 0) {
            str4 = "";
        }
        castManager.castMedia(str, map, str2, str3, j, str4);
    }
}
