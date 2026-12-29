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

/* JADX INFO: compiled from: DownloadsLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 ,2\u00020\u0001:\u0001,BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0017JV\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010%J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0019\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000fR\u0011\u0010\u001b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u000fÊ\u0001\f\b.\u0012\b\b/\u0012\u0004\b\u0003\u0010\u0002¨\u0006-"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;", "", "running", "", "queued", "paused", "failed", "completed", "usedBytes", "", "runningProgress", "", "<init>", "(IIIIIJLjava/lang/Float;)V", "getRunning", "()I", "getQueued", "getPaused", "getFailed", "getCompleted", "getUsedBytes", "()J", "getRunningProgress", "()Ljava/lang/Float;", "Ljava/lang/Float;", "active", "getActive", "total", "getTotal", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(IIIIIJLjava/lang/Float;)Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;", "equals", "", "other", "hashCode", "toString", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class DownloadsSummary {
    private final int running;
    private final int queued;
    private final int paused;
    private final int failed;
    private final int completed;
    private final long usedBytes;
    private final Float runningProgress;

    @JvmField
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final DownloadsSummary Empty = new DownloadsSummary(0, 0, 0, 0, 0, 0, null);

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

    private static DownloadsSummary copy(int running, int queued, int paused, int failed, int completed, long usedBytes, Float runningProgress) {
        return new DownloadsSummary(running, queued, paused, failed, completed, usedBytes, runningProgress);
    }

    public final String toString() {
        int i = this.running;
        int i2 = this.queued;
        int i3 = this.paused;
        int i4 = this.failed;
        int i5 = this.completed;
        long j = this.usedBytes;
        Float f = this.runningProgress;
        return "DownloadsSummary(running=" + i + ", queued=" + i2 + ", paused=" + i3 + ", failed=" + i4 + ", completed=" + i5 + ", usedBytes=" + j + ", runningProgress=" + i + ")";
    }

    public final int hashCode() {
        return (((((((((((Integer.hashCode(this.running) * 31) + Integer.hashCode(this.queued)) * 31) + Integer.hashCode(this.paused)) * 31) + Integer.hashCode(this.failed)) * 31) + Integer.hashCode(this.completed)) * 31) + Long.hashCode(this.usedBytes)) * 31) + (this.runningProgress == null ? 0 : this.runningProgress.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadsSummary)) {
            return false;
        }
        DownloadsSummary downloadsSummary = (DownloadsSummary) other;
        return this.running == downloadsSummary.running && this.queued == downloadsSummary.queued && this.paused == downloadsSummary.paused && this.failed == downloadsSummary.failed && this.completed == downloadsSummary.completed && this.usedBytes == downloadsSummary.usedBytes && Intrinsics.areEqual(this.runningProgress, downloadsSummary.runningProgress);
    }

    public DownloadsSummary(int running, int queued, int paused, int failed, int completed, long usedBytes, Float runningProgress) {
        this.running = running;
        this.queued = queued;
        this.paused = paused;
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

    /* JADX INFO: compiled from: DownloadsLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary$Companion;", "", "<init>", "()V", "Empty", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;", "getEmpty", "()Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;", "from", "downloads", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension({"SMAP\nDownloadsLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n777#2:248\n873#2,2:249\n2118#2,4:251\n2118#2,4:255\n2118#2,4:259\n2118#2,4:263\n2118#2,4:267\n1745#2:272\n1820#2,3:273\n1#3:271\n*S KotlinDebug\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary$Companion\n*L\n22#1:248\n22#1:249,2\n28#1:251,4\n29#1:255,4\n30#1:259,4\n31#1:263,4\n32#1:267,4\n34#1:272\n34#1:273,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        private static DownloadsSummary getEmpty() {
            return DownloadsSummary.Empty;
        }

        public static DownloadsSummary from(List<DownloadedEpisode> downloads) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            Float fValueOf;
            Intrinsics.checkNotNullParameter(downloads, "downloads");
            List<DownloadedEpisode> $this$filterTo$iv$iv = downloads;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                DownloadedEpisode it = (DownloadedEpisode) element$iv$iv;
                if (it.getDownloadStatus() == DownloadStatus.DOWNLOADING || it.getDownloadStatus() == DownloadStatus.PENDING || it.getDownloadStatus() == DownloadStatus.QUEUED) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable inFlight = (List) destination$iv$iv;
            List<DownloadedEpisode> $this$count$iv = downloads;
            if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                i = 0;
            } else {
                int count$iv = 0;
                for (DownloadedEpisode it2 : $this$count$iv) {
                    if (it2.getDownloadStatus() == DownloadStatus.DOWNLOADING || it2.getDownloadStatus() == DownloadStatus.PENDING) {
                        count$iv++;
                        if (count$iv < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i = count$iv;
            }
            List<DownloadedEpisode> $this$count$iv2 = downloads;
            int i6 = i;
            if (($this$count$iv2 instanceof Collection) && $this$count$iv2.isEmpty()) {
                i2 = 0;
            } else {
                int count$iv2 = 0;
                Iterator it3 = $this$count$iv2.iterator();
                while (it3.hasNext()) {
                    if (((DownloadedEpisode) it3.next()).getDownloadStatus() == DownloadStatus.QUEUED) {
                        count$iv2++;
                        if (count$iv2 < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i2 = count$iv2;
            }
            int i7 = i2;
            List<DownloadedEpisode> $this$count$iv3 = downloads;
            if (($this$count$iv3 instanceof Collection) && $this$count$iv3.isEmpty()) {
                i3 = 0;
            } else {
                int count$iv3 = 0;
                Iterator it4 = $this$count$iv3.iterator();
                while (it4.hasNext()) {
                    if (((DownloadedEpisode) it4.next()).getDownloadStatus() == DownloadStatus.PAUSED) {
                        count$iv3++;
                        if (count$iv3 < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i3 = count$iv3;
            }
            int i8 = i3;
            List<DownloadedEpisode> $this$count$iv4 = downloads;
            if (($this$count$iv4 instanceof Collection) && $this$count$iv4.isEmpty()) {
                i4 = 0;
            } else {
                int count$iv4 = 0;
                Iterator it5 = $this$count$iv4.iterator();
                while (it5.hasNext()) {
                    if (((DownloadedEpisode) it5.next()).getDownloadStatus() == DownloadStatus.FAILED) {
                        count$iv4++;
                        if (count$iv4 < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i4 = count$iv4;
            }
            int i9 = i4;
            List<DownloadedEpisode> $this$count$iv5 = downloads;
            if (($this$count$iv5 instanceof Collection) && $this$count$iv5.isEmpty()) {
                i5 = 0;
            } else {
                int count$iv5 = 0;
                Iterator it6 = $this$count$iv5.iterator();
                while (it6.hasNext()) {
                    if (((DownloadedEpisode) it6.next()).getDownloadStatus() == DownloadStatus.COMPLETED) {
                        count$iv5++;
                        if (count$iv5 < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i5 = count$iv5;
            }
            int i10 = i5;
            long totalBytes = 0;
            for (DownloadedEpisode it7 : downloads) {
                totalBytes += it7.getDownloadStatus() == DownloadStatus.COMPLETED ? it7.getTotalBytes() : it7.getDownloadedBytes();
            }
            long j = totalBytes;
            boolean z = !((Collection) inFlight).isEmpty();
            int i11 = i6;
            int i12 = i7;
            int i13 = i8;
            int i14 = i9;
            int i15 = i10;
            long j2 = j;
            Iterable iterable = z ? inFlight : null;
            if (iterable != null) {
                Iterable $this$map$iv = iterable;
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    destination$iv$iv2.add(Float.valueOf(RangesKt.coerceIn(((DownloadedEpisode) item$iv$iv).getDownloadProgress(), 0.0f, 1.0f)));
                }
                ArrayList arrayList = (List) destination$iv$iv2;
                i11 = i11;
                i12 = i12;
                i13 = i13;
                i14 = i14;
                i15 = i15;
                j2 = j2;
                fValueOf = Float.valueOf((float) CollectionsKt.averageOfFloat(arrayList));
            } else {
                fValueOf = null;
            }
            return new DownloadsSummary(i11, i12, i13, i14, i15, j2, fValueOf);
        }
    }

    private static /* synthetic */ DownloadsSummary copy$default$2b472a5a(DownloadsSummary downloadsSummary, int i, int i2, int i3, int i4, int i5, long j, Float f, int i6) {
        if ((i6 & 1) != 0) {
            i = downloadsSummary.running;
        }
        if ((i6 & 2) != 0) {
            i2 = downloadsSummary.queued;
        }
        if ((i6 & 4) != 0) {
            i3 = downloadsSummary.paused;
        }
        if ((i6 & 8) != 0) {
            i4 = downloadsSummary.failed;
        }
        if ((i6 & 16) != 0) {
            i5 = downloadsSummary.completed;
        }
        if ((i6 & 32) != 0) {
            j = downloadsSummary.usedBytes;
        }
        if ((i6 & 64) != 0) {
            f = downloadsSummary.runningProgress;
        }
        return new DownloadsSummary(i, i2, i3, i4, i5, j, f);
    }
}
