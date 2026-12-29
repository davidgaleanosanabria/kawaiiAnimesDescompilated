package com.darkdeveloper.kawaiianimes.domain.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CastPlaybackState.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/cast/CastDiscoveryState.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011Ê\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001c"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDiscoveryState;", "", "searching", "", "finished", "chromecastStatus", "Lcom/darkdeveloper/kawaiianimes/domain/cast/ChromecastDiscoveryStatus;", "dlnaError", "", "<init>", "(ZZLcom/darkdeveloper/kawaiianimes/domain/cast/ChromecastDiscoveryStatus;Ljava/lang/String;)V", "getSearching", "()Z", "getFinished", "getChromecastStatus", "()Lcom/darkdeveloper/kawaiianimes/domain/cast/ChromecastDiscoveryStatus;", "getDlnaError", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class CastDiscoveryState {
    private final boolean searching;
    private final boolean finished;
    private final ChromecastDiscoveryStatus chromecastStatus;
    private final String dlnaError;

    @JvmField
    private static int $stable;

    private boolean component1() {
        return this.searching;
    }

    private boolean component2() {
        return this.finished;
    }

    private ChromecastDiscoveryStatus component3() {
        return this.chromecastStatus;
    }

    private String component4() {
        return this.dlnaError;
    }

    private static CastDiscoveryState copy(boolean searching, boolean finished, ChromecastDiscoveryStatus chromecastStatus, String dlnaError) {
        Intrinsics.checkNotNullParameter(chromecastStatus, "chromecastStatus");
        return new CastDiscoveryState(searching, finished, chromecastStatus, dlnaError);
    }

    public final String toString() {
        return "CastDiscoveryState(searching=" + this.searching + ", finished=" + this.finished + ", chromecastStatus=" + this.chromecastStatus + ", dlnaError=" + this.dlnaError + ")";
    }

    public final int hashCode() {
        return (((((Boolean.hashCode(this.searching) * 31) + Boolean.hashCode(this.finished)) * 31) + this.chromecastStatus.hashCode()) * 31) + (this.dlnaError == null ? 0 : this.dlnaError.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastDiscoveryState)) {
            return false;
        }
        CastDiscoveryState castDiscoveryState = (CastDiscoveryState) other;
        return this.searching == castDiscoveryState.searching && this.finished == castDiscoveryState.finished && this.chromecastStatus == castDiscoveryState.chromecastStatus && Intrinsics.areEqual(this.dlnaError, castDiscoveryState.dlnaError);
    }

    public CastDiscoveryState() {
        this(false, false, null, null, 15);
    }

    private CastDiscoveryState(boolean searching, boolean finished, ChromecastDiscoveryStatus chromecastStatus, String dlnaError) {
        Intrinsics.checkNotNullParameter(chromecastStatus, "chromecastStatus");
        this.searching = searching;
        this.finished = finished;
        this.chromecastStatus = chromecastStatus;
        this.dlnaError = dlnaError;
    }

    public /* synthetic */ CastDiscoveryState(boolean z, boolean z2, ChromecastDiscoveryStatus chromecastDiscoveryStatus, String str, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? ChromecastDiscoveryStatus.IDLE : chromecastDiscoveryStatus, null);
    }

    public final boolean getSearching() {
        return this.searching;
    }

    private boolean getFinished() {
        return this.finished;
    }

    public final ChromecastDiscoveryStatus getChromecastStatus() {
        return this.chromecastStatus;
    }

    public final String getDlnaError() {
        return this.dlnaError;
    }

    public static /* synthetic */ CastDiscoveryState copy$default$367c8d68(CastDiscoveryState castDiscoveryState, boolean z, boolean z2, ChromecastDiscoveryStatus chromecastDiscoveryStatus, String str, int i) {
        if ((i & 1) != 0) {
            z = castDiscoveryState.searching;
        }
        if ((i & 2) != 0) {
            z2 = castDiscoveryState.finished;
        }
        if ((i & 4) != 0) {
            chromecastDiscoveryStatus = castDiscoveryState.chromecastStatus;
        }
        if ((i & 8) != 0) {
            str = castDiscoveryState.dlnaError;
        }
        ChromecastDiscoveryStatus chromecastDiscoveryStatus2 = chromecastDiscoveryStatus;
        Intrinsics.checkNotNullParameter(chromecastDiscoveryStatus2, "chromecastStatus");
        return new CastDiscoveryState(z, z2, chromecastDiscoveryStatus2, str);
    }
}
