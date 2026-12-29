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
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 ,2\u00020\u0001:\u0001,BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\f\u0010\rJ\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\tH\u00c6\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017JV\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u00c6\u0001\u00a2\u0006\u0002\u0010%J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010)\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010*\u001a\u00020+H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0019\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\u000fR\u0011\u0010\u001b\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u000f\u00ca\u0001\f\b.\u0012\b\b/\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006-"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;", "", "running", "", "queued", "paused", "failed", "completed", "usedBytes", "", "runningProgress", "", "<init>", "(IIIIIJLjava/lang/Float;)V", "getRunning", "()I", "getQueued", "getPaused", "getFailed", "getCompleted", "getUsedBytes", "()J", "getRunningProgress", "()Ljava/lang/Float;", "Ljava/lang/Float;", "active", "getActive", "total", "getTotal", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(IIIIIJLjava/lang/Float;)Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;", "equals", "", "other", "hashCode", "toString", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DownloadsSummary {
    public static final Companion Companion = new Companion(0);
    private final int running;
    private final int queued;
    private final int paused;
    private final int failed;
    private final int completed;
    private final long usedBytes;
    private final Float runningProgress;
    @JvmField
    public static final int $stable;
    private static final DownloadsSummary Empty;

    /*
     * WARNING - void declaration
     */
    public DownloadsSummary(int running2, int queued, int paused, int failed, int completed, long usedBytes, Float runningProgress) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.running = var1_1;
        this.queued = var2_2;
        this.paused = var3_3;
        this.failed = failed;
        this.completed = completed;
        this.usedBytes = usedBytes;
        this.runningProgress = runningProgress;
    }

    public final int getRunning() {
        return this.running;
    }

    public final int getQueued() {
        return this.queued;
    }

    public final int getPaused() {
        return this.paused;
    }

    public final int getFailed() {
        return this.failed;
    }

    public final int getCompleted() {
        return this.completed;
    }

    public final long getUsedBytes() {
        return this.usedBytes;
    }

    public final Float getRunningProgress() {
        return this.runningProgress;
    }

    public final int getActive() {
        return this.running + this.queued;
    }

    public final int getTotal() {
        return this.running + this.queued + this.paused + this.failed + this.completed;
    }

    private int component1() {
        return this.running;
    }

    private int component2() {
        return this.queued;
    }

    private int component3() {
        return this.paused;
    }

    private int component4() {
        return this.failed;
    }

    private int component5() {
        return this.completed;
    }

    private long component6() {
        return this.usedBytes;
    }

    private Float component7() {
        return this.runningProgress;
    }

    /*
     * WARNING - void declaration
     */
    private static DownloadsSummary copy(int running2, int queued, int paused, int failed, int completed, long usedBytes, Float runningProgress) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        return new DownloadsSummary(n, (int)var1_1, (int)var2_2, (int)var3_3, completed, usedBytes, runningProgress);
    }

    private static /* synthetic */ DownloadsSummary copy$default$2b472a5a(DownloadsSummary downloadsSummary, int n, int n2, int n3, int n4, int n5, long l, Float f, int n6) {
        if ((n6 & 1) != 0) {
            n = downloadsSummary.running;
        }
        if ((n6 & 2) != 0) {
            n2 = downloadsSummary.queued;
        }
        if ((n6 & 4) != 0) {
            n3 = downloadsSummary.paused;
        }
        if ((n6 & 8) != 0) {
            n4 = downloadsSummary.failed;
        }
        if ((n6 & 0x10) != 0) {
            n5 = downloadsSummary.completed;
        }
        if ((n6 & 0x20) != 0) {
            l = downloadsSummary.usedBytes;
        }
        if ((n6 & 0x40) != 0) {
            f = downloadsSummary.runningProgress;
        }
        int n7 = n;
        int n8 = n2;
        int n9 = n3;
        int n10 = n4;
        Float f2 = f;
        long l2 = l;
        n4 = n5;
        n3 = n10;
        n2 = n9;
        n = n8;
        int n11 = n7;
        return new DownloadsSummary(n11, n, n2, n3, n4, l2, f2);
    }

    public final String toString() {
        return "DownloadsSummary(running=" + this.running + ", queued=" + this.queued + ", paused=" + this.paused + ", failed=" + this.failed + ", completed=" + this.completed + ", usedBytes=" + this.usedBytes + ", runningProgress=" + this.runningProgress + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.running);
        n = n * 31 + Integer.hashCode(this.queued);
        n = n * 31 + Integer.hashCode(this.paused);
        n = n * 31 + Integer.hashCode(this.failed);
        n = n * 31 + Integer.hashCode(this.completed);
        n = n * 31 + Long.hashCode(this.usedBytes);
        n = n * 31 + (this.runningProgress == null ? 0 : ((Object)this.runningProgress).hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        DownloadsSummary downloadsSummary;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadsSummary)) {
            return false;
        }
        downloadsSummary = downloadsSummary;
        if (this.running != downloadsSummary.running) {
            return false;
        }
        if (this.queued != downloadsSummary.queued) {
            return false;
        }
        if (this.paused != downloadsSummary.paused) {
            return false;
        }
        if (this.failed != downloadsSummary.failed) {
            return false;
        }
        if (this.completed != downloadsSummary.completed) {
            return false;
        }
        if (this.usedBytes != downloadsSummary.usedBytes) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.runningProgress, (Object)downloadsSummary.runningProgress);
    }

    static {
        Empty = new DownloadsSummary(0, 0, 0, 0, 0, 0L, null);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary$Companion;", "", "<init>", "()V", "Empty", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;", "getEmpty", "()Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;", "from", "downloads", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension(value={"SMAP\nDownloadsLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n777#2:248\n873#2,2:249\n2118#2,4:251\n2118#2,4:255\n2118#2,4:259\n2118#2,4:263\n2118#2,4:267\n1745#2:272\n1820#2,3:273\n1#3:271\n*S KotlinDebug\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary$Companion\n*L\n22#1:248\n22#1:249,2\n28#1:251,4\n29#1:255,4\n30#1:259,4\n31#1:263,4\n32#1:267,4\n34#1:272\n34#1:273,3\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        private static DownloadsSummary getEmpty() {
            return Empty;
        }

        /*
         * WARNING - void declaration
         */
        public static DownloadsSummary from(List<DownloadedEpisode> downloads) {
            Float f;
            Float f2;
            void var1_15;
            void it;
            long l;
            int n;
            int n2;
            int n3;
            int n4;
            DownloadedEpisode it222;
            Object object;
            int n5;
            Object it3;
            void $this$filterTo$iv$iv;
            Intrinsics.checkNotNullParameter(downloads, (String)"downloads");
            Iterator iterator = downloads;
            Iterator iterator2 = iterator;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                it3 = (DownloadedEpisode)element$iv$iv;
                if (!(((DownloadedEpisode)it3).getDownloadStatus() == DownloadStatus.DOWNLOADING || ((DownloadedEpisode)it3).getDownloadStatus() == DownloadStatus.PENDING || ((DownloadedEpisode)it3).getDownloadStatus() == DownloadStatus.QUEUED)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            List inFlight = (List)destination$iv$iv;
            Object $this$count$iv = downloads;
            if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                n5 = 0;
            } else {
                int count$iv = 0;
                $this$count$iv = $this$count$iv.iterator();
                while ($this$count$iv.hasNext()) {
                    object = $this$count$iv.next();
                    it222 = (DownloadedEpisode)object;
                    if (!(it222.getDownloadStatus() == DownloadStatus.DOWNLOADING || it222.getDownloadStatus() == DownloadStatus.PENDING) || ++count$iv >= 0) continue;
                    CollectionsKt.throwCountOverflow();
                }
                n5 = count$iv;
            }
            $this$count$iv = downloads;
            int n6 = n5;
            if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                n4 = 0;
            } else {
                int count$iv = 0;
                $this$count$iv = $this$count$iv.iterator();
                while ($this$count$iv.hasNext()) {
                    object = $this$count$iv.next();
                    it222 = (DownloadedEpisode)object;
                    if (!(it222.getDownloadStatus() == DownloadStatus.QUEUED) || ++count$iv >= 0) continue;
                    CollectionsKt.throwCountOverflow();
                }
                n4 = count$iv;
            }
            int n7 = n4;
            $this$count$iv = downloads;
            if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                n3 = 0;
            } else {
                int count$iv = 0;
                $this$count$iv = $this$count$iv.iterator();
                while ($this$count$iv.hasNext()) {
                    object = $this$count$iv.next();
                    it222 = (DownloadedEpisode)object;
                    if (!(it222.getDownloadStatus() == DownloadStatus.PAUSED) || ++count$iv >= 0) continue;
                    CollectionsKt.throwCountOverflow();
                }
                n3 = count$iv;
            }
            int n8 = n3;
            $this$count$iv = downloads;
            if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                n2 = 0;
            } else {
                int count$iv = 0;
                $this$count$iv = $this$count$iv.iterator();
                while ($this$count$iv.hasNext()) {
                    object = $this$count$iv.next();
                    it222 = (DownloadedEpisode)object;
                    if (!(it222.getDownloadStatus() == DownloadStatus.FAILED) || ++count$iv >= 0) continue;
                    CollectionsKt.throwCountOverflow();
                }
                n2 = count$iv;
            }
            int n9 = n2;
            $this$count$iv = downloads;
            if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                n = 0;
            } else {
                int count$iv = 0;
                iterator = iterator.iterator();
                while (iterator.hasNext()) {
                    object = iterator.next();
                    it222 = (DownloadedEpisode)object;
                    if (!(it222.getDownloadStatus() == DownloadStatus.COMPLETED) || ++count$iv >= 0) continue;
                    CollectionsKt.throwCountOverflow();
                }
                n = count$iv;
            }
            int n10 = n;
            iterator = downloads;
            long it222 = 0L;
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                object = iterator.next();
                DownloadedEpisode it222 = (DownloadedEpisode)object;
                l = it222;
                long l2 = it222.getDownloadStatus() == DownloadStatus.COMPLETED ? it222.getTotalBytes() : it222.getDownloadedBytes();
                it222 = l + l2;
            }
            l = it222;
            void count$iv = it = var1_15;
            boolean bl = !((Collection)it3).isEmpty();
            int n11 = n6;
            int n12 = n7;
            int n13 = n8;
            int n14 = n9;
            int n15 = n10;
            long l3 = l;
            Object object2 = bl ? it : null;
            if (object2 != null) {
                void var3_13;
                void $this$mapTo$iv$iv;
                void $this$map$iv;
                it3 = (Iterable)object2;
                l = l3;
                n10 = n15;
                n9 = n14;
                n8 = n13;
                n7 = n12;
                n6 = n11;
                object = $this$map$iv;
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                for (Float item$iv$iv : $this$mapTo$iv$iv) {
                    item$iv$iv = (DownloadedEpisode)((Object)item$iv$iv);
                    Collection collection = destination$iv$iv2;
                    collection.add(Float.valueOf(RangesKt.coerceIn((float)((DownloadedEpisode)((Object)f2)).getDownloadProgress(), (float)0.0f, (float)1.0f)));
                }
                List list = (List)var3_13;
                n11 = n6;
                n12 = n7;
                n13 = n8;
                n14 = n9;
                n15 = n10;
                l3 = l;
                f = Float.valueOf((float)CollectionsKt.averageOfFloat((Iterable)list));
            } else {
                f = null;
            }
            f2 = f;
            long l4 = l3;
            int n16 = n15;
            int n17 = n14;
            int n18 = n13;
            int n19 = n12;
            int n20 = n11;
            return new DownloadsSummary(n20, n19, n18, n17, n16, l4, f2);
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

