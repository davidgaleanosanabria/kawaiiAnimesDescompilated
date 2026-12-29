package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadSpeed.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB-\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0004J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0010J:\u0010\u0017\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010Ê\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0000¨\u0006 "}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot;", "", "perDownload", "", "", "", "total", "remainingSeconds", "", "<init>", "(Ljava/util/Map;DLjava/lang/Long;)V", "getPerDownload", "()Ljava/util/Map;", "getTotal", "()D", "getRemainingSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "of", "id", "component1", "component2", "component3", "copy", "(Ljava/util/Map;DLjava/lang/Long;)Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot;", "equals", "", "other", "hashCode", "", "toString", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SpeedSnapshot {
    private final Map<String, Double> perDownload;
    private final double total;
    private final Long remainingSeconds;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    @JvmField
    public static final int $stable = 8;
    private static final SpeedSnapshot Empty = new SpeedSnapshot(MapsKt.emptyMap(), 0.0d, null);

    private Map<String, Double> component1() {
        return this.perDownload;
    }

    private double component2() {
        return this.total;
    }

    private Long component3() {
        return this.remainingSeconds;
    }

    private static SpeedSnapshot copy(Map<String, Double> perDownload, double total, Long remainingSeconds) {
        Intrinsics.checkNotNullParameter(perDownload, "perDownload");
        return new SpeedSnapshot(perDownload, total, remainingSeconds);
    }

    public final String toString() {
        Map<String, Double> map = this.perDownload;
        double d = this.total;
        Long l = this.remainingSeconds;
        return "SpeedSnapshot(perDownload=" + map + ", total=" + d + ", remainingSeconds=" + map + ")";
    }

    public final int hashCode() {
        return (((this.perDownload.hashCode() * 31) + Double.hashCode(this.total)) * 31) + (this.remainingSeconds == null ? 0 : this.remainingSeconds.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeedSnapshot)) {
            return false;
        }
        SpeedSnapshot speedSnapshot = (SpeedSnapshot) other;
        return Intrinsics.areEqual(this.perDownload, speedSnapshot.perDownload) && Double.compare(this.total, speedSnapshot.total) == 0 && Intrinsics.areEqual(this.remainingSeconds, speedSnapshot.remainingSeconds);
    }

    public SpeedSnapshot(Map<String, Double> map, double total, Long remainingSeconds) {
        Intrinsics.checkNotNullParameter(map, "perDownload");
        this.perDownload = map;
        this.total = total;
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

    public final double of(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Double d = this.perDownload.get(id);
        if (d != null) {
            return d.doubleValue();
        }
        return 0.0d;
    }

    /* JADX INFO: compiled from: DownloadSpeed.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot$Companion;", "", "<init>", "()V", "Empty", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot;", "getEmpty", "()Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static SpeedSnapshot getEmpty() {
            return SpeedSnapshot.Empty;
        }
    }

    private static /* synthetic */ SpeedSnapshot copy$default$4c83c16c(SpeedSnapshot speedSnapshot, Map map, double d, Long l, int i) {
        if ((i & 1) != 0) {
            map = speedSnapshot.perDownload;
        }
        if ((i & 2) != 0) {
            d = speedSnapshot.total;
        }
        if ((i & 4) != 0) {
            l = speedSnapshot.remainingSeconds;
        }
        Map map2 = map;
        Intrinsics.checkNotNullParameter(map2, "perDownload");
        return new SpeedSnapshot(map2, d, l);
    }
}
