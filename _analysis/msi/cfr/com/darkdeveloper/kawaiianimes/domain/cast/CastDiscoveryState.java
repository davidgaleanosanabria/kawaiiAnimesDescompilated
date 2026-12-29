/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.cast.ChromecastDiscoveryStatus;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0006H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u00c6\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aH\u00d6\u0081\u0004J\n\u0010\u001b\u001a\u00020\bH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00ca\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001c"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDiscoveryState;", "", "searching", "", "finished", "chromecastStatus", "Lcom/darkdeveloper/kawaiianimes/domain/cast/ChromecastDiscoveryStatus;", "dlnaError", "", "<init>", "(ZZLcom/darkdeveloper/kawaiianimes/domain/cast/ChromecastDiscoveryStatus;Ljava/lang/String;)V", "getSearching", "()Z", "getFinished", "getChromecastStatus", "()Lcom/darkdeveloper/kawaiianimes/domain/cast/ChromecastDiscoveryStatus;", "getDlnaError", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class CastDiscoveryState {
    private final boolean searching;
    private final boolean finished;
    private final ChromecastDiscoveryStatus chromecastStatus;
    private final String dlnaError;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private CastDiscoveryState(boolean searching, boolean finished, ChromecastDiscoveryStatus chromecastStatus, String dlnaError) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)chromecastStatus), (String)"chromecastStatus");
        this.searching = var1_1;
        this.finished = var2_2;
        this.chromecastStatus = var3_3;
        this.dlnaError = dlnaError;
    }

    public /* synthetic */ CastDiscoveryState(boolean bl, boolean bl2, ChromecastDiscoveryStatus chromecastDiscoveryStatus, String string2, int n) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            bl2 = false;
        }
        if ((n & 4) != 0) {
            chromecastDiscoveryStatus = ChromecastDiscoveryStatus.IDLE;
        }
        this(bl, bl2, chromecastDiscoveryStatus, null);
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

    /*
     * WARNING - void declaration
     */
    private static CastDiscoveryState copy(boolean searching, boolean finished, ChromecastDiscoveryStatus chromecastStatus, String dlnaError) {
        void var3_3;
        void var2_2;
        void var1_1;
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)((Object)chromecastStatus), (String)"chromecastStatus");
        return new CastDiscoveryState(bl, (boolean)var1_1, (ChromecastDiscoveryStatus)var2_2, (String)var3_3);
    }

    public static /* synthetic */ CastDiscoveryState copy$default$367c8d68(CastDiscoveryState castDiscoveryState, boolean bl, boolean bl2, ChromecastDiscoveryStatus object, String string2, int n) {
        if ((n & 1) != 0) {
            bl = castDiscoveryState.searching;
        }
        if ((n & 2) != 0) {
            bl2 = castDiscoveryState.finished;
        }
        if ((n & 4) != 0) {
            object = castDiscoveryState.chromecastStatus;
        }
        if ((n & 8) != 0) {
            string2 = castDiscoveryState.dlnaError;
        }
        boolean bl3 = bl;
        ChromecastDiscoveryStatus chromecastDiscoveryStatus = object;
        object = string2;
        ChromecastDiscoveryStatus chromecastDiscoveryStatus2 = chromecastDiscoveryStatus;
        bl = bl2;
        boolean bl4 = bl3;
        Intrinsics.checkNotNullParameter((Object)((Object)chromecastDiscoveryStatus2), (String)"chromecastStatus");
        return new CastDiscoveryState(bl4, bl, chromecastDiscoveryStatus2, (String)object);
    }

    public final String toString() {
        return "CastDiscoveryState(searching=" + this.searching + ", finished=" + this.finished + ", chromecastStatus=" + this.chromecastStatus + ", dlnaError=" + this.dlnaError + ")";
    }

    public final int hashCode() {
        int n = Boolean.hashCode(this.searching);
        n = n * 31 + Boolean.hashCode(this.finished);
        n = n * 31 + this.chromecastStatus.hashCode();
        n = n * 31 + (this.dlnaError == null ? 0 : this.dlnaError.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        CastDiscoveryState castDiscoveryState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastDiscoveryState)) {
            return false;
        }
        castDiscoveryState = castDiscoveryState;
        if (this.searching != castDiscoveryState.searching) {
            return false;
        }
        if (this.finished != castDiscoveryState.finished) {
            return false;
        }
        if (this.chromecastStatus != castDiscoveryState.chromecastStatus) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.dlnaError, (Object)castDiscoveryState.dlnaError);
    }

    public CastDiscoveryState() {
        this(false, false, null, null, 15);
    }
}

