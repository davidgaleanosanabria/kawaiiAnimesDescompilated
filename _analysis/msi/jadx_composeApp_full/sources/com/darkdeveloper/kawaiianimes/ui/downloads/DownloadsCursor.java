package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadsKeys.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsCursor.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsCursor;", "", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsZone;", "index", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsZone;I)V", "getZone", "()Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsZone;", "getIndex", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class DownloadsCursor {
    private final DownloadsZone zone;
    private final int index;

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final DownloadsCursor Start = new DownloadsCursor(DownloadsZone.List, 0);

    private DownloadsZone component1() {
        return this.zone;
    }

    private int component2() {
        return this.index;
    }

    private static DownloadsCursor copy(DownloadsZone zone, int index) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        return new DownloadsCursor(zone, index);
    }

    public final String toString() {
        return "DownloadsCursor(zone=" + this.zone + ", index=" + this.index + ")";
    }

    public final int hashCode() {
        return (this.zone.hashCode() * 31) + Integer.hashCode(this.index);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadsCursor)) {
            return false;
        }
        DownloadsCursor downloadsCursor = (DownloadsCursor) other;
        return this.zone == downloadsCursor.zone && this.index == downloadsCursor.index;
    }

    /* JADX INFO: compiled from: DownloadsKeys.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsCursor$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsCursor$Companion;", "", "<init>", "()V", "Start", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsCursor;", "getStart", "()Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsCursor;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static DownloadsCursor getStart() {
            return DownloadsCursor.Start;
        }
    }

    public DownloadsCursor(DownloadsZone zone, int index) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        this.zone = zone;
        this.index = index;
    }

    public final DownloadsZone getZone() {
        return this.zone;
    }

    public final int getIndex() {
        return this.index;
    }

    private static /* synthetic */ DownloadsCursor copy$default$5981bfbd(DownloadsCursor downloadsCursor, DownloadsZone downloadsZone, int i, int i2) {
        if ((i2 & 1) != 0) {
            downloadsZone = downloadsCursor.zone;
        }
        if ((i2 & 2) != 0) {
            i = downloadsCursor.index;
        }
        DownloadsZone downloadsZone2 = downloadsZone;
        Intrinsics.checkNotNullParameter(downloadsZone2, "zone");
        return new DownloadsCursor(downloadsZone2, i);
    }
}
