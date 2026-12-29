/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.ui.navigation.RailBadge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J.\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00108F\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u00ca\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity;", "", "active", "", "progress", "", "total", "<init>", "(ILjava/lang/Float;I)V", "getActive", "()I", "getProgress", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getTotal", "badge", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailBadge;", "getBadge", "()Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailBadge;", "component1", "component2", "component3", "copy", "(ILjava/lang/Float;I)Lcom/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity;", "equals", "", "other", "hashCode", "toString", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DownloadActivity {
    public static final Companion Companion = new Companion(0);
    private final int active;
    private final Float progress;
    private final int total;
    @JvmField
    public static final int $stable;
    private static final DownloadActivity None;

    /*
     * WARNING - void declaration
     */
    public DownloadActivity(int active, Float progress, int total) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.active = var1_1;
        this.progress = var2_2;
        this.total = var3_3;
    }

    private /* synthetic */ DownloadActivity(int n, Float f, int n2, int n3) {
        this(0, null, 0);
    }

    private int getActive() {
        return this.active;
    }

    private Float getProgress() {
        return this.progress;
    }

    public final int getTotal() {
        return this.total;
    }

    public final RailBadge getBadge() {
        if (this.active > 0) {
            return new RailBadge(this.active, this.progress);
        }
        return null;
    }

    private int component1() {
        return this.active;
    }

    private Float component2() {
        return this.progress;
    }

    private int component3() {
        return this.total;
    }

    /*
     * WARNING - void declaration
     */
    private static DownloadActivity copy(int active, Float progress, int total) {
        void var2_2;
        void var1_1;
        int n;
        return new DownloadActivity(n, (Float)var1_1, (int)var2_2);
    }

    private static /* synthetic */ DownloadActivity copy$default$76656313(DownloadActivity downloadActivity, int n, Float f, int n2, int n3) {
        if ((n3 & 1) != 0) {
            n = downloadActivity.active;
        }
        if ((n3 & 2) != 0) {
            f = downloadActivity.progress;
        }
        if ((n3 & 4) != 0) {
            n2 = downloadActivity.total;
        }
        int n4 = n2;
        Float f2 = f;
        int n5 = n;
        return new DownloadActivity(n5, f2, n4);
    }

    public final String toString() {
        return "DownloadActivity(active=" + this.active + ", progress=" + this.progress + ", total=" + this.total + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.active);
        n = n * 31 + (this.progress == null ? 0 : ((Object)this.progress).hashCode());
        n = n * 31 + Integer.hashCode(this.total);
        return n;
    }

    public final boolean equals(Object other) {
        DownloadActivity downloadActivity;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadActivity)) {
            return false;
        }
        downloadActivity = downloadActivity;
        if (this.active != downloadActivity.active) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.progress, (Object)downloadActivity.progress)) {
            return false;
        }
        return this.total == downloadActivity.total;
    }

    static {
        None = new DownloadActivity(0, null, 0, 4);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity$Companion;", "", "<init>", "()V", "None", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity;", "getNone", "()Lcom/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity;", "from", "downloads", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension(value={"SMAP\nRailModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RailModel.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n777#2:59\n873#2,2:60\n1745#2:62\n1820#2,3:63\n*S KotlinDebug\n*F\n+ 1 RailModel.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity$Companion\n*L\n27#1:59\n27#1:60,2\n33#1:62\n33#1:63,3\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        public static DownloadActivity getNone() {
            return None;
        }

        /*
         * WARNING - void declaration
         */
        public static DownloadActivity from(List<DownloadedEpisode> downloads) {
            List<DownloadedEpisode> list;
            void var2_2;
            DownloadedEpisode $this$mapTo$iv$iv;
            Iterator $this$filterTo$iv$iv;
            Iterable iterable;
            Intrinsics.checkNotNullParameter(downloads, (String)"downloads");
            Iterable iterable2 = iterable = (Iterable)downloads;
            Iterable destination$iv$iv = new ArrayList();
            $this$filterTo$iv$iv = $this$filterTo$iv$iv.iterator();
            while ($this$filterTo$iv$iv.hasNext()) {
                Object element$iv$iv = $this$filterTo$iv$iv.next();
                DownloadedEpisode it = (DownloadedEpisode)element$iv$iv;
                if (!(it.getDownloadStatus() == DownloadStatus.DOWNLOADING || it.getDownloadStatus() == DownloadStatus.QUEUED || it.getDownloadStatus() == DownloadStatus.PENDING)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            List running2 = (List)destination$iv$iv;
            if (running2.isEmpty()) {
                return new DownloadActivity(0, null, downloads.size());
            }
            Iterable $this$map$iv = running2;
            destination$iv$iv = $this$map$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            Iterator iterator = $this$mapTo$iv$iv.iterator();
            while (iterator.hasNext()) {
                void var3_4;
                Object item$iv$iv = iterator.next();
                $this$mapTo$iv$iv = (DownloadedEpisode)item$iv$iv;
                Collection collection = destination$iv$iv2;
                collection.add(Float.valueOf(RangesKt.coerceIn((float)var3_4.getDownloadProgress(), (float)0.0f, (float)1.0f)));
            }
            float average = (float)CollectionsKt.averageOfFloat((Iterable)((List)destination$iv$iv2));
            return new DownloadActivity(iterable2.size(), Float.valueOf((float)var2_2), list.size());
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

