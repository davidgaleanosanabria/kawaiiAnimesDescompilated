/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadSpeed;
import com.darkdeveloper.kawaiianimes.ui.downloads.SpeedSnapshot;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 \u00122\u00020\u0001:\u0002\u0011\u0012B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R*\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0013"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedTracker;", "", "nowNanos", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "samples", "Ljava/util/HashMap;", "", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedTracker$Sample;", "Lkotlin/collections/HashMap;", "update", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot;", "downloads", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "Sample", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nDownloadSpeed.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadSpeed.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/SpeedTracker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n777#2:72\n873#2,2:73\n1820#2,3:75\n2199#2,2:78\n1364#2,2:80\n1441#2,4:82\n1#3:86\n*S KotlinDebug\n*F\n+ 1 DownloadSpeed.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/SpeedTracker\n*L\n41#1:72\n41#1:73,2\n42#1:75,3\n43#1:78,2\n58#1:80,2\n58#1:82,4\n*E\n"})
public final class SpeedTracker {
    private static final Companion Companion;
    private final Function0<Long> nowNanos;
    private final HashMap<String, Sample> samples;
    @JvmField
    private static int $stable;
    @Deprecated
    private static double NANOS_PER_SECOND = 1.0E9;
    @Deprecated
    private static double MIN_WINDOW_S = 0.8;
    @Deprecated
    private static double IDLE_S = 3.0;
    @Deprecated
    private static double SMOOTHING = 0.35;

    /*
     * WARNING - void declaration
     */
    private SpeedTracker(Function0<Long> nowNanos) {
        void var1_1;
        Intrinsics.checkNotNullParameter(nowNanos, (String)"nowNanos");
        this.nowNanos = var1_1;
        this.samples = new HashMap();
    }

    public /* synthetic */ SpeedTracker(Function0 function0, int n) {
        function0 = 1.INSTANCE;
        this((Function0<Long>)function0);
    }

    /*
     * WARNING - void declaration
     */
    public final SpeedSnapshot update(List<DownloadedEpisode> downloads) {
        void var1_1;
        Object object;
        void $this$associateTo$iv$iv;
        Object download2;
        void destination$iv;
        Object object2;
        Iterable $this$mapTo$iv;
        void $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter(downloads, (String)"downloads");
        long now = ((Number)this.nowNanos.invoke()).longValue();
        Iterable iterable = downloads;
        Iterable iterable2 = iterable;
        Object destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            DownloadedEpisode downloadedEpisode = (DownloadedEpisode)element$iv$iv;
            if (!(downloadedEpisode.getDownloadStatus() == DownloadStatus.DOWNLOADING)) continue;
            destination$iv$iv2.add(element$iv$iv);
        }
        List running2 = (List)destination$iv$iv2;
        iterable = running2;
        Collection collection = new HashSet();
        Set<String> set = this.samples.keySet();
        for (Object item$iv : $this$mapTo$iv) {
            void it;
            object2 = (DownloadedEpisode)item$iv;
            void var19_19 = destination$iv;
            var19_19.add(it.getId());
        }
        set.retainAll((Collection<?>)destination$iv);
        $this$mapTo$iv = running2;
        for (Object destination$iv$iv2 : $this$mapTo$iv) {
            download2 = (DownloadedEpisode)destination$iv$iv2;
            Sample sample = this.samples.get(((DownloadedEpisode)download2).getId());
            if (sample == null) {
                ((Map)this.samples).put(((DownloadedEpisode)download2).getId(), new Sample(((DownloadedEpisode)download2).getDownloadedBytes(), now, 0.0));
                continue;
            }
            double elapsed = (double)(now - sample.getNanos()) / 1.0E9;
            if (elapsed < 0.8) continue;
            long delta = ((DownloadedEpisode)download2).getDownloadedBytes() - sample.getBytes();
            double instant = delta > 0L ? (double)delta / elapsed : 0.0;
            Sample sample2 = sample;
            sample2.setSpeed(sample2.getSpeed() == 0.0 ? instant : sample.getSpeed() * 0.65 + instant * 0.35);
            if (delta <= 0L && elapsed > 3.0) {
                sample.setSpeed(0.0);
            }
            sample.setBytes(((DownloadedEpisode)download2).getDownloadedBytes());
            sample.setNanos(now);
        }
        Iterable $this$associate$iv = running2;
        int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
        download2 = $this$associate$iv;
        Map destination$iv$iv3 = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateTo$iv$iv) {
            Map map2 = destination$iv$iv3;
            DownloadedEpisode it = (DownloadedEpisode)element$iv$iv;
            Sample sample = this.samples.get(it.getId());
            object = TuplesKt.to((Object)it.getId(), (Object)(sample != null ? sample.getSpeed() : 0.0));
            map2.put(object.getFirst(), object.getSecond());
        }
        Map perDownload = destination$iv$iv3;
        double total = CollectionsKt.sumOfDouble((Iterable)perDownload.values());
        object2 = (Iterable)var1_1;
        DownloadSpeed downloadSpeed = DownloadSpeed.INSTANCE;
        long l = 0L;
        Iterator iterator = object2.iterator();
        while (iterator.hasNext()) {
            void p0;
            object = iterator.next();
            DownloadedEpisode instant = (DownloadedEpisode)object;
            long l2 = l;
            long l3 = downloadSpeed.remainingBytes((DownloadedEpisode)p0);
            l = l2 + l3;
        }
        long remainingBytes = l;
        double d = total;
        return new SpeedSnapshot(perDownload, d, d > 0.0 && remainingBytes > 0L ? Long.valueOf((long)((double)remainingBytes / total)) : null);
    }

    public SpeedTracker() {
        this(null, 1);
    }

    static {
        new Companion(0);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedTracker$Companion;", "", "<init>", "()V", "NANOS_PER_SECOND", "", "MIN_WINDOW_S", "IDLE_S", "SMOOTHING", "KawaiiAnimesKMP:composeApp"})
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0013"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedTracker$Sample;", "", "bytes", "", "nanos", "speed", "", "<init>", "(JJD)V", "getBytes", "()J", "setBytes", "(J)V", "getNanos", "setNanos", "getSpeed", "()D", "setSpeed", "(D)V", "KawaiiAnimesKMP:composeApp"})
    private static final class Sample {
        private long bytes;
        private long nanos;
        private double speed;

        /*
         * WARNING - void declaration
         */
        public Sample(long bytes, long nanos, double speed) {
            void var3_2;
            void var1_1;
            this.bytes = var1_1;
            this.nanos = var3_2;
            this.speed = 0.0;
        }

        public final long getBytes() {
            return this.bytes;
        }

        /*
         * WARNING - void declaration
         */
        public final void setBytes(long l) {
            void var1_1;
            this.bytes = var1_1;
        }

        public final long getNanos() {
            return this.nanos;
        }

        /*
         * WARNING - void declaration
         */
        public final void setNanos(long l) {
            void var1_1;
            this.nanos = var1_1;
        }

        public final double getSpeed() {
            return this.speed;
        }

        /*
         * WARNING - void declaration
         */
        public final void setSpeed(double d) {
            void var1_1;
            this.speed = var1_1;
        }
    }
}

