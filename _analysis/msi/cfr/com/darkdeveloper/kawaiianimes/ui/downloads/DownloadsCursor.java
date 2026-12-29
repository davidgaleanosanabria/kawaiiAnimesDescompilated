/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsZone;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005H\u00d6\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsCursor;", "", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsZone;", "index", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsZone;I)V", "getZone", "()Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsZone;", "getIndex", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DownloadsCursor {
    public static final Companion Companion = new Companion(0);
    private final DownloadsZone zone;
    private final int index;
    @JvmField
    private static int $stable;
    private static final DownloadsCursor Start;

    /*
     * WARNING - void declaration
     */
    public DownloadsCursor(DownloadsZone zone, int index) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)zone), (String)"zone");
        this.zone = var1_1;
        this.index = var2_2;
    }

    public final DownloadsZone getZone() {
        return this.zone;
    }

    public final int getIndex() {
        return this.index;
    }

    private DownloadsZone component1() {
        return this.zone;
    }

    private int component2() {
        return this.index;
    }

    /*
     * WARNING - void declaration
     */
    private static DownloadsCursor copy(DownloadsZone zone, int index) {
        void var1_1;
        DownloadsZone downloadsZone;
        Intrinsics.checkNotNullParameter((Object)((Object)zone), (String)"zone");
        return new DownloadsCursor(downloadsZone, (int)var1_1);
    }

    private static /* synthetic */ DownloadsCursor copy$default$5981bfbd(DownloadsCursor object, DownloadsZone downloadsZone, int n, int n2) {
        if ((n2 & 1) != 0) {
            downloadsZone = object.zone;
        }
        if ((n2 & 2) != 0) {
            n = object.index;
        }
        int n3 = n;
        object = downloadsZone;
        Intrinsics.checkNotNullParameter((Object)object, (String)"zone");
        return new DownloadsCursor((DownloadsZone)((Object)object), n3);
    }

    public final String toString() {
        return "DownloadsCursor(zone=" + this.zone + ", index=" + this.index + ")";
    }

    public final int hashCode() {
        int n = this.zone.hashCode();
        n = n * 31 + Integer.hashCode(this.index);
        return n;
    }

    public final boolean equals(Object other) {
        DownloadsCursor downloadsCursor;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadsCursor)) {
            return false;
        }
        downloadsCursor = downloadsCursor;
        if (this.zone != downloadsCursor.zone) {
            return false;
        }
        return this.index == downloadsCursor.index;
    }

    static {
        Start = new DownloadsCursor(DownloadsZone.List, 0);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsCursor$Companion;", "", "<init>", "()V", "Start", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsCursor;", "getStart", "()Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsCursor;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public static DownloadsCursor getStart() {
            return Start;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

