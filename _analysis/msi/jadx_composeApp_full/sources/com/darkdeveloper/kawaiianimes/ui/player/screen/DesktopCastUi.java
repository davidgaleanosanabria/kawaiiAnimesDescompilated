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

/* JADX INFO: compiled from: DesktopCastUi.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi.class */
@Immutable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\b\u0001\u0018\u00002\u00020\u0001B¦\u0003\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00120\u0011\u0012\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012M\b\u0002\u0010#\u001aG\u0012\u0013\u0012\u00110 ¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0013\u0012\u00110 ¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\b¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u00120$¢\u0006\u0004\b*\u0010+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010-R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b8\u00101R\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b=\u0010<R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b>\u0010<R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b?\u0010<R\u001d\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b@\u0010:R\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\bA\u0010:R\u001d\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\bB\u0010:R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\bC\u0010<R\u001d\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\bD\u0010:R\u001d\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\bE\u0010:R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\bF\u0010<R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\bG\u0010<RV\u0010#\u001aG\u0012\u0013\u0012\u00110 ¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0013\u0012\u00110 ¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\b¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u00120$¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IÊ\u0001\u0002\bK¨\u0006J"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi;", "", "available", "", "isCasting", "state", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "deviceName", "", "devices", "", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "lastDevice", "discovery", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDiscoveryState;", "error", "onSelectDevice", "Lkotlin/Function1;", "", "onRetrySearch", "Lkotlin/Function0;", "onPlay", "onPause", "onStop", "onSeekTo", "", "onVolume", "", "onMute", "onTogglePlayback", "onSeekBy", "onVolumeBy", "", "onToggleMute", "onLeave", "onPrepareEpisodeChange", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "animeId", "number", "language", "<init>", "(ZZLcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;Ljava/lang/String;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDiscoveryState;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V", "getAvailable", "()Z", "getState", "()Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "getDeviceName", "()Ljava/lang/String;", "getDevices", "()Ljava/util/List;", "getLastDevice", "()Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "getDiscovery", "()Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDiscoveryState;", "getError", "getOnSelectDevice", "()Lkotlin/jvm/functions/Function1;", "getOnRetrySearch", "()Lkotlin/jvm/functions/Function0;", "getOnPlay", "getOnPause", "getOnStop", "getOnSeekTo", "getOnVolume", "getOnMute", "getOnTogglePlayback", "getOnSeekBy", "getOnVolumeBy", "getOnToggleMute", "getOnLeave", "getOnPrepareEpisodeChange", "()Lkotlin/jvm/functions/Function3;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/Immutable;"})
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

    public DesktopCastUi() {
        this(false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DesktopCastUi(boolean available, boolean isCasting, CastPlaybackState state, String deviceName, List<CastDevice> list, CastDevice lastDevice, CastDiscoveryState discovery, String error, Function1<? super CastDevice, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, Function0<Unit> function3, Function0<Unit> function4, Function1<? super Long, Unit> function5, Function1<? super Float, Unit> function6, Function1<? super Boolean, Unit> function7, Function0<Unit> function8, Function1<? super Long, Unit> function9, Function1<? super Integer, Unit> function10, Function0<Unit> function11, Function0<Unit> function12, Function3<? super Integer, ? super Integer, ? super String, Unit> function13) {
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(list, "devices");
        Intrinsics.checkNotNullParameter(discovery, "discovery");
        Intrinsics.checkNotNullParameter(function1, "onSelectDevice");
        Intrinsics.checkNotNullParameter(function0, "onRetrySearch");
        Intrinsics.checkNotNullParameter(function2, "onPlay");
        Intrinsics.checkNotNullParameter(function3, "onPause");
        Intrinsics.checkNotNullParameter(function4, "onStop");
        Intrinsics.checkNotNullParameter(function5, "onSeekTo");
        Intrinsics.checkNotNullParameter(function6, "onVolume");
        Intrinsics.checkNotNullParameter(function7, "onMute");
        Intrinsics.checkNotNullParameter(function8, "onTogglePlayback");
        Intrinsics.checkNotNullParameter(function9, "onSeekBy");
        Intrinsics.checkNotNullParameter(function10, "onVolumeBy");
        Intrinsics.checkNotNullParameter(function11, "onToggleMute");
        Intrinsics.checkNotNullParameter(function12, "onLeave");
        Intrinsics.checkNotNullParameter(function13, "onPrepareEpisodeChange");
        this.available = available;
        this.isCasting = isCasting;
        this.state = state;
        this.deviceName = deviceName;
        this.devices = list;
        this.lastDevice = lastDevice;
        this.discovery = discovery;
        this.error = error;
        this.onSelectDevice = function1;
        this.onRetrySearch = function0;
        this.onPlay = function2;
        this.onPause = function3;
        this.onStop = function4;
        this.onSeekTo = function5;
        this.onVolume = function6;
        this.onMute = function7;
        this.onTogglePlayback = function8;
        this.onSeekBy = function9;
        this.onVolumeBy = function10;
        this.onToggleMute = function11;
        this.onLeave = function12;
        this.onPrepareEpisodeChange = function13;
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

    private /* synthetic */ DesktopCastUi(boolean z, boolean z2, CastPlaybackState castPlaybackState, String str, List list, CastDevice castDevice, CastDiscoveryState castDiscoveryState, String str2, Function1 function1, Function0 function0, Function0 function2, Function0 function3, Function0 function4, Function1 function5, Function1 function6, Function1 function7, Function0 function8, Function1 function9, Function1 function10, Function0 function11, Function0 function12, Function3 function13, int i) {
        this(false, false, null, "TV", CollectionsKt.emptyList(), null, new CastDiscoveryState(false, false, null, null, 15), null, DesktopCastUi::_init_$lambda$0, DesktopCastUi::_init_$lambda$1, DesktopCastUi::_init_$lambda$2, DesktopCastUi::_init_$lambda$3, DesktopCastUi::_init_$lambda$4, (v0) -> {
            return _init_$lambda$5(v0);
        }, (v0) -> {
            return _init_$lambda$6(v0);
        }, (v0) -> {
            return _init_$lambda$7(v0);
        }, DesktopCastUi::_init_$lambda$8, (v0) -> {
            return _init_$lambda$9(v0);
        }, (v0) -> {
            return _init_$lambda$10(v0);
        }, DesktopCastUi::_init_$lambda$11, DesktopCastUi::_init_$lambda$12, (v0, v1, v2) -> {
            return _init_$lambda$13(v0, v1, v2);
        });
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

    private static final Unit _init_$lambda$0(CastDevice it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function0<Unit> getOnRetrySearch() {
        return this.onRetrySearch;
    }

    private static final Unit _init_$lambda$1() {
        return Unit.INSTANCE;
    }

    public final Function0<Unit> getOnPlay() {
        return this.onPlay;
    }

    private static final Unit _init_$lambda$2() {
        return Unit.INSTANCE;
    }

    public final Function0<Unit> getOnPause() {
        return this.onPause;
    }

    private static final Unit _init_$lambda$3() {
        return Unit.INSTANCE;
    }

    public final Function0<Unit> getOnStop() {
        return this.onStop;
    }

    private static final Unit _init_$lambda$4() {
        return Unit.INSTANCE;
    }

    public final Function1<Long, Unit> getOnSeekTo() {
        return this.onSeekTo;
    }

    private static final Unit _init_$lambda$5(long it) {
        return Unit.INSTANCE;
    }

    public final Function1<Float, Unit> getOnVolume() {
        return this.onVolume;
    }

    private static final Unit _init_$lambda$6(float it) {
        return Unit.INSTANCE;
    }

    private Function1<Boolean, Unit> getOnMute() {
        return this.onMute;
    }

    private static final Unit _init_$lambda$7(boolean it) {
        return Unit.INSTANCE;
    }

    public final Function0<Unit> getOnTogglePlayback() {
        return this.onTogglePlayback;
    }

    private static final Unit _init_$lambda$8() {
        return Unit.INSTANCE;
    }

    public final Function1<Long, Unit> getOnSeekBy() {
        return this.onSeekBy;
    }

    private static final Unit _init_$lambda$9(long it) {
        return Unit.INSTANCE;
    }

    public final Function1<Integer, Unit> getOnVolumeBy() {
        return this.onVolumeBy;
    }

    private static final Unit _init_$lambda$10(int it) {
        return Unit.INSTANCE;
    }

    public final Function0<Unit> getOnToggleMute() {
        return this.onToggleMute;
    }

    private static final Unit _init_$lambda$11() {
        return Unit.INSTANCE;
    }

    public final Function0<Unit> getOnLeave() {
        return this.onLeave;
    }

    private static final Unit _init_$lambda$12() {
        return Unit.INSTANCE;
    }

    public final Function3<Integer, Integer, String, Unit> getOnPrepareEpisodeChange() {
        return this.onPrepareEpisodeChange;
    }

    private static final Unit _init_$lambda$13(int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }
}
