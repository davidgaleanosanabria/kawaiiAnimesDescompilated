/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Immutable
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.Immutable;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDevice;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDiscoveryState;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPlaybackState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\b\u0001\u0018\u00002\u00020\u0001B\u00a6\u0003\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00120\u0011\u0012\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012M\b\u0002\u0010#\u001aG\u0012\u0013\u0012\u00110 \u00a2\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0013\u0012\u00110 \u00a2\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\b\u00a2\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u00120$\u00a2\u0006\u0004\b*\u0010+R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010-R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u00101R\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00120\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010<R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010<R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010<R\u001d\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00120\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u0010:R\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00120\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010:R\u001d\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00120\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u0010:R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u0010<R\u001d\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00120\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\bD\u0010:R\u001d\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00120\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u0010:R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\bF\u0010<R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u0010<RV\u0010#\u001aG\u0012\u0013\u0012\u00110 \u00a2\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0013\u0012\u00110 \u00a2\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\b\u00a2\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u00120$\u00a2\u0006\b\n\u0000\u001a\u0004\bH\u0010I\u00ca\u0001\u0002\bK\u00a8\u0006J"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi;", "", "available", "", "isCasting", "state", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "deviceName", "", "devices", "", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "lastDevice", "discovery", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDiscoveryState;", "error", "onSelectDevice", "Lkotlin/Function1;", "", "onRetrySearch", "Lkotlin/Function0;", "onPlay", "onPause", "onStop", "onSeekTo", "", "onVolume", "", "onMute", "onTogglePlayback", "onSeekBy", "onVolumeBy", "", "onToggleMute", "onLeave", "onPrepareEpisodeChange", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "animeId", "number", "language", "<init>", "(ZZLcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;Ljava/lang/String;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDiscoveryState;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V", "getAvailable", "()Z", "getState", "()Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "getDeviceName", "()Ljava/lang/String;", "getDevices", "()Ljava/util/List;", "getLastDevice", "()Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "getDiscovery", "()Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDiscoveryState;", "getError", "getOnSelectDevice", "()Lkotlin/jvm/functions/Function1;", "getOnRetrySearch", "()Lkotlin/jvm/functions/Function0;", "getOnPlay", "getOnPause", "getOnStop", "getOnSeekTo", "getOnVolume", "getOnMute", "getOnTogglePlayback", "getOnSeekBy", "getOnVolumeBy", "getOnToggleMute", "getOnLeave", "getOnPrepareEpisodeChange", "()Lkotlin/jvm/functions/Function3;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/Immutable;"})
@Immutable
public final class DesktopCastUi {
    private final boolean available;
    private final boolean isCasting;
    private final CastPlaybackState state;
    private final String deviceName;
    private final List<CastDevice> devices;
    private final CastDevice lastDevice;
    private final CastDiscoveryState discovery;
    private final String error;
    private final Function1<CastDevice, Unit> onSelectDevice;
    private final Function0<Unit> onRetrySearch;
    private final Function0<Unit> onPlay;
    private final Function0<Unit> onPause;
    private final Function0<Unit> onStop;
    private final Function1<Long, Unit> onSeekTo;
    private final Function1<Float, Unit> onVolume;
    private final Function1<Boolean, Unit> onMute;
    private final Function0<Unit> onTogglePlayback;
    private final Function1<Long, Unit> onSeekBy;
    private final Function1<Integer, Unit> onVolumeBy;
    private final Function0<Unit> onToggleMute;
    private final Function0<Unit> onLeave;
    private final Function3<Integer, Integer, String, Unit> onPrepareEpisodeChange;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public DesktopCastUi(boolean available, boolean isCasting, CastPlaybackState state2, String deviceName, List<CastDevice> devices, CastDevice lastDevice, CastDiscoveryState discovery, String error, Function1<? super CastDevice, Unit> onSelectDevice, Function0<Unit> onRetrySearch, Function0<Unit> onPlay, Function0<Unit> onPause, Function0<Unit> onStop, Function1<? super Long, Unit> onSeekTo, Function1<? super Float, Unit> onVolume, Function1<? super Boolean, Unit> onMute, Function0<Unit> onTogglePlayback, Function1<? super Long, Unit> onSeekBy, Function1<? super Integer, Unit> onVolumeBy, Function0<Unit> onToggleMute, Function0<Unit> onLeave, Function3<? super Integer, ? super Integer, ? super String, Unit> onPrepareEpisodeChange) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)deviceName, (String)"deviceName");
        Intrinsics.checkNotNullParameter(devices, (String)"devices");
        Intrinsics.checkNotNullParameter((Object)discovery, (String)"discovery");
        Intrinsics.checkNotNullParameter(onSelectDevice, (String)"onSelectDevice");
        Intrinsics.checkNotNullParameter(onRetrySearch, (String)"onRetrySearch");
        Intrinsics.checkNotNullParameter(onPlay, (String)"onPlay");
        Intrinsics.checkNotNullParameter(onPause, (String)"onPause");
        Intrinsics.checkNotNullParameter(onStop, (String)"onStop");
        Intrinsics.checkNotNullParameter(onSeekTo, (String)"onSeekTo");
        Intrinsics.checkNotNullParameter(onVolume, (String)"onVolume");
        Intrinsics.checkNotNullParameter(onMute, (String)"onMute");
        Intrinsics.checkNotNullParameter(onTogglePlayback, (String)"onTogglePlayback");
        Intrinsics.checkNotNullParameter(onSeekBy, (String)"onSeekBy");
        Intrinsics.checkNotNullParameter(onVolumeBy, (String)"onVolumeBy");
        Intrinsics.checkNotNullParameter(onToggleMute, (String)"onToggleMute");
        Intrinsics.checkNotNullParameter(onLeave, (String)"onLeave");
        Intrinsics.checkNotNullParameter(onPrepareEpisodeChange, (String)"onPrepareEpisodeChange");
        this.available = var1_1;
        this.isCasting = var2_2;
        this.state = var3_3;
        this.deviceName = deviceName;
        this.devices = devices;
        this.lastDevice = lastDevice;
        this.discovery = discovery;
        this.error = error;
        this.onSelectDevice = onSelectDevice;
        this.onRetrySearch = onRetrySearch;
        this.onPlay = onPlay;
        this.onPause = onPause;
        this.onStop = onStop;
        this.onSeekTo = onSeekTo;
        this.onVolume = onVolume;
        this.onMute = onMute;
        this.onTogglePlayback = onTogglePlayback;
        this.onSeekBy = onSeekBy;
        this.onVolumeBy = onVolumeBy;
        this.onToggleMute = onToggleMute;
        this.onLeave = onLeave;
        this.onPrepareEpisodeChange = onPrepareEpisodeChange;
    }

    private /* synthetic */ DesktopCastUi(boolean bl, boolean bl2, CastPlaybackState castPlaybackState, String string2, List list, CastDevice castDevice, CastDiscoveryState castDiscoveryState, String string3, Function1 function1, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function1 function12, Function1 function13, Function1 function14, Function0 function05, Function1 function15, Function1 function16, Function0 function06, Function0 function07, Function3 function3, int n) {
        string2 = "TV";
        list = CollectionsKt.emptyList();
        castDiscoveryState = new CastDiscoveryState(false, false, null, null, 15);
        function1 = DesktopCastUi::_init_$lambda$0;
        function0 = DesktopCastUi::_init_$lambda$1;
        function02 = DesktopCastUi::_init_$lambda$2;
        function03 = DesktopCastUi::_init_$lambda$3;
        function04 = DesktopCastUi::_init_$lambda$4;
        function12 = DesktopCastUi::_init_$lambda$5;
        function13 = DesktopCastUi::_init_$lambda$6;
        function14 = DesktopCastUi::_init_$lambda$7;
        function05 = DesktopCastUi::_init_$lambda$8;
        function15 = DesktopCastUi::_init_$lambda$9;
        function16 = DesktopCastUi::_init_$lambda$10;
        function06 = DesktopCastUi::_init_$lambda$11;
        function07 = DesktopCastUi::_init_$lambda$12;
        function3 = DesktopCastUi::_init_$lambda$13;
        this(false, false, null, string2, list, null, castDiscoveryState, null, (Function1<? super CastDevice, Unit>)function1, (Function0<Unit>)function0, (Function0<Unit>)function02, (Function0<Unit>)function03, (Function0<Unit>)function04, (Function1<? super Long, Unit>)function12, (Function1<? super Float, Unit>)function13, (Function1<? super Boolean, Unit>)function14, (Function0<Unit>)function05, (Function1<? super Long, Unit>)function15, (Function1<? super Integer, Unit>)function16, (Function0<Unit>)function06, (Function0<Unit>)function07, (Function3<? super Integer, ? super Integer, ? super String, Unit>)function3);
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final boolean isCasting() {
        return this.isCasting;
    }

    public final CastPlaybackState getState() {
        return this.state;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final List<CastDevice> getDevices() {
        return this.devices;
    }

    public final CastDevice getLastDevice() {
        return this.lastDevice;
    }

    public final CastDiscoveryState getDiscovery() {
        return this.discovery;
    }

    public final String getError() {
        return this.error;
    }

    public final Function1<CastDevice, Unit> getOnSelectDevice() {
        return this.onSelectDevice;
    }

    public final Function0<Unit> getOnRetrySearch() {
        return this.onRetrySearch;
    }

    public final Function0<Unit> getOnPlay() {
        return this.onPlay;
    }

    public final Function0<Unit> getOnPause() {
        return this.onPause;
    }

    public final Function0<Unit> getOnStop() {
        return this.onStop;
    }

    public final Function1<Long, Unit> getOnSeekTo() {
        return this.onSeekTo;
    }

    public final Function1<Float, Unit> getOnVolume() {
        return this.onVolume;
    }

    private Function1<Boolean, Unit> getOnMute() {
        return this.onMute;
    }

    public final Function0<Unit> getOnTogglePlayback() {
        return this.onTogglePlayback;
    }

    public final Function1<Long, Unit> getOnSeekBy() {
        return this.onSeekBy;
    }

    public final Function1<Integer, Unit> getOnVolumeBy() {
        return this.onVolumeBy;
    }

    public final Function0<Unit> getOnToggleMute() {
        return this.onToggleMute;
    }

    public final Function0<Unit> getOnLeave() {
        return this.onLeave;
    }

    public final Function3<Integer, Integer, String, Unit> getOnPrepareEpisodeChange() {
        return this.onPrepareEpisodeChange;
    }

    public DesktopCastUi() {
        this(false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x3FFFFF);
    }

    private static final Unit _init_$lambda$0(CastDevice it) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$1() {
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$2() {
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$3() {
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$4() {
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$5(long it) {
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$6(float it) {
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$7(boolean it) {
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$8() {
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$9(long it) {
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$10(int it) {
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$11() {
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$12() {
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$13(int n, int n2, String string2) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"<unused var>");
        return Unit.INSTANCE;
    }
}

