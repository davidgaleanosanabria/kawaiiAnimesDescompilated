/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB-\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0004J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J:\u0010\u0017\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dH\u00d6\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0004H\u00d6\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010\u00ca\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006 "}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot;", "", "perDownload", "", "", "", "total", "remainingSeconds", "", "<init>", "(Ljava/util/Map;DLjava/lang/Long;)V", "getPerDownload", "()Ljava/util/Map;", "getTotal", "()D", "getRemainingSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "of", "id", "component1", "component2", "component3", "copy", "(Ljava/util/Map;DLjava/lang/Long;)Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot;", "equals", "", "other", "hashCode", "", "toString", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class SpeedSnapshot {
    public static final Companion Companion = new Companion(0);
    private final Map<String, Double> perDownload;
    private final double total;
    private final Long remainingSeconds;
    @JvmField
    public static final int $stable = 8;
    private static final SpeedSnapshot Empty = new SpeedSnapshot(MapsKt.emptyMap(), 0.0, null);

    /*
     * WARNING - void declaration
     */
    public SpeedSnapshot(Map<String, Double> perDownload, double total, Long remainingSeconds) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(perDownload, (String)"perDownload");
        this.perDownload = var1_1;
        this.total = var2_2;
        this.remainingSeconds = remainingSeconds;
    }

    private Map<String, Double> getPerDownload() {
        return this.perDownload;
    }

    public final double getTotal() {
        return this.total;
    }

    public final Long getRemainingSeconds() {
        return this.remainingSeconds;
    }

    /*
     * WARNING - void declaration
     */
    public final double of(String id) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Double d = this.perDownload.get(var1_1);
        if (d != null) {
            return d;
        }
        return 0.0;
    }

    private Map<String, Double> component1() {
        return this.perDownload;
    }

    private double component2() {
        return this.total;
    }

    private Long component3() {
        return this.remainingSeconds;
    }

    /*
     * WARNING - void declaration
     */
    private static SpeedSnapshot copy(Map<String, Double> perDownload, double total, Long remainingSeconds) {
        void var3_2;
        void var1_1;
        Map<String, Double> map2;
        Intrinsics.checkNotNullParameter(perDownload, (String)"perDownload");
        return new SpeedSnapshot(map2, (double)var1_1, (Long)var3_2);
    }

    private static /* synthetic */ SpeedSnapshot copy$default$4c83c16c(SpeedSnapshot object, Map object2, double d, Long l, int n) {
        if ((n & 1) != 0) {
            object2 = ((SpeedSnapshot)object).perDownload;
        }
        if ((n & 2) != 0) {
            d = ((SpeedSnapshot)object).total;
        }
        if ((n & 4) != 0) {
            l = ((SpeedSnapshot)object).remainingSeconds;
        }
        Map<String, Double> map2 = object2;
        object2 = l;
        double d2 = d;
        object = map2;
        Intrinsics.checkNotNullParameter(map2, (String)"perDownload");
        return new SpeedSnapshot((Map<String, Double>)object, d2, (Long)object2);
    }

    public final String toString() {
        return "SpeedSnapshot(perDownload=" + this.perDownload + ", total=" + this.total + ", remainingSeconds=" + this.remainingSeconds + ")";
    }

    public final int hashCode() {
        int n = ((Object)this.perDownload).hashCode();
        n = n * 31 + Double.hashCode(this.total);
        n = n * 31 + (this.remainingSeconds == null ? 0 : ((Object)this.remainingSeconds).hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        SpeedSnapshot speedSnapshot;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeedSnapshot)) {
            return false;
        }
        speedSnapshot = speedSnapshot;
        if (!Intrinsics.areEqual(this.perDownload, speedSnapshot.perDownload)) {
            return false;
        }
        if (Double.compare(this.total, speedSnapshot.total) != 0) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.remainingSeconds, (Object)speedSnapshot.remainingSeconds);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot$Companion;", "", "<init>", "()V", "Empty", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot;", "getEmpty", "()Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public static SpeedSnapshot getEmpty() {
            return Empty;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

