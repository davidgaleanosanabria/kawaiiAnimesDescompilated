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
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsFormat;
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 #2\u00020\u0001:\u0001#B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000fJ8\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010!\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\"\u001a\u00020\u0016H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0011\u001a\u00020\u00128F\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00168F\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\u00ca\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006$"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus;", "", "animeId", "", "running", "completed", "progress", "", "<init>", "(IIILjava/lang/Float;)V", "getAnimeId", "()I", "getRunning", "getCompleted", "getProgress", "()Ljava/lang/Float;", "Ljava/lang/Float;", "visible", "", "getVisible", "()Z", "label", "", "getLabel", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(IIILjava/lang/Float;)Lcom/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus;", "equals", "other", "hashCode", "toString", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class AnimeDownloadStatus {
    public static final Companion Companion = new Companion(0);
    private final int animeId;
    private final int running;
    private final int completed;
    private final Float progress;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public AnimeDownloadStatus(int animeId, int running2, int completed, Float progress) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.animeId = var1_1;
        this.running = var2_2;
        this.completed = var3_3;
        this.progress = progress;
    }

    private int getAnimeId() {
        return this.animeId;
    }

    public final int getRunning() {
        return this.running;
    }

    private int getCompleted() {
        return this.completed;
    }

    private Float getProgress() {
        return this.progress;
    }

    public final boolean getVisible() {
        return this.running > 0 || this.completed > 0;
    }

    public final String getLabel() {
        if (this.running > 0 && this.progress != null) {
            return "Descargando " + this.running + " \u00b7 " + DownloadsFormat.percent(this.progress.floatValue()) + "%";
        }
        if (this.running > 0) {
            return "Descargando " + this.running;
        }
        if (this.completed == 1) {
            return "1 descargado";
        }
        return this.completed + " descargados";
    }

    private int component1() {
        return this.animeId;
    }

    private int component2() {
        return this.running;
    }

    private int component3() {
        return this.completed;
    }

    private Float component4() {
        return this.progress;
    }

    /*
     * WARNING - void declaration
     */
    private static AnimeDownloadStatus copy(int animeId, int running2, int completed, Float progress) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        return new AnimeDownloadStatus(n, (int)var1_1, (int)var2_2, (Float)var3_3);
    }

    private static /* synthetic */ AnimeDownloadStatus copy$default$43182032(AnimeDownloadStatus animeDownloadStatus, int n, int n2, int n3, Float f, int n4) {
        if ((n4 & 1) != 0) {
            n = animeDownloadStatus.animeId;
        }
        if ((n4 & 2) != 0) {
            n2 = animeDownloadStatus.running;
        }
        if ((n4 & 4) != 0) {
            n3 = animeDownloadStatus.completed;
        }
        if ((n4 & 8) != 0) {
            f = animeDownloadStatus.progress;
        }
        int n5 = n;
        int n6 = n2;
        Float f2 = f;
        n2 = n3;
        n = n6;
        int n7 = n5;
        return new AnimeDownloadStatus(n7, n, n2, f2);
    }

    public final String toString() {
        return "AnimeDownloadStatus(animeId=" + this.animeId + ", running=" + this.running + ", completed=" + this.completed + ", progress=" + this.progress + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.animeId);
        n = n * 31 + Integer.hashCode(this.running);
        n = n * 31 + Integer.hashCode(this.completed);
        n = n * 31 + (this.progress == null ? 0 : ((Object)this.progress).hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        AnimeDownloadStatus animeDownloadStatus;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimeDownloadStatus)) {
            return false;
        }
        animeDownloadStatus = animeDownloadStatus;
        if (this.animeId != animeDownloadStatus.animeId) {
            return false;
        }
        if (this.running != animeDownloadStatus.running) {
            return false;
        }
        if (this.completed != animeDownloadStatus.completed) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.progress, (Object)animeDownloadStatus.progress);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a8\u0006\u000b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus$Companion;", "", "<init>", "()V", "from", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus;", "animeId", "", "downloads", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension(value={"SMAP\nDownloadsLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n777#2:248\n873#2,2:249\n777#2:251\n873#2,2:252\n2118#2,4:254\n1745#2:259\n1820#2,3:260\n1#3:258\n*S KotlinDebug\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus$Companion\n*L\n234#1:248\n234#1:249,2\n235#1:251\n235#1:252,2\n241#1:254,4\n242#1:259\n242#1:260,3\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * WARNING - void declaration
         */
        public static AnimeDownloadStatus from(int animeId, List<DownloadedEpisode> downloads) {
            Float f;
            Iterable it;
            int n;
            void $this$count$iv;
            void $this$filterTo$iv$iv;
            Object element$iv$iv;
            Iterator $this$filterTo$iv$iv2;
            Intrinsics.checkNotNullParameter(downloads, (String)"downloads");
            Object object = downloads;
            downloads = object;
            Iterable destination$iv$iv = new ArrayList();
            $this$filterTo$iv$iv2 = $this$filterTo$iv$iv2.iterator();
            while ($this$filterTo$iv$iv2.hasNext()) {
                element$iv$iv = $this$filterTo$iv$iv2.next();
                object = (DownloadedEpisode)element$iv$iv;
                if (!(((DownloadedEpisode)object).getAnimeId() == animeId)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            Object own = (List)destination$iv$iv;
            Object object2 = (Iterable)own;
            destination$iv$iv = object2;
            Iterable destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filterTo$iv$iv) {
                DownloadedEpisode it2 = (DownloadedEpisode)element$iv$iv2;
                if (!(it2.getDownloadStatus() == DownloadStatus.DOWNLOADING || it2.getDownloadStatus() == DownloadStatus.PENDING || it2.getDownloadStatus() == DownloadStatus.QUEUED)) continue;
                destination$iv$iv2.add(element$iv$iv2);
            }
            List inFlight = (List)destination$iv$iv2;
            destination$iv$iv2 = (Iterable)own;
            int n2 = inFlight.size();
            int n3 = animeId;
            if (((Collection)$this$count$iv).isEmpty()) {
                n = 0;
            } else {
                int count$iv = 0;
                object2 = object2.iterator();
                while (object2.hasNext()) {
                    own = object2.next();
                    element$iv$iv = (DownloadedEpisode)own;
                    if (!(((DownloadedEpisode)element$iv$iv).getDownloadStatus() == DownloadStatus.COMPLETED) || ++count$iv >= 0) continue;
                    CollectionsKt.throwCountOverflow();
                }
                n = count$iv;
            }
            int n4 = n;
            Object count$iv = own = object;
            boolean bl = !((Collection)it).isEmpty();
            int n5 = n3;
            int n6 = n2;
            int n7 = n4;
            Object object3 = bl ? own : null;
            if (object3 != null) {
                void var1_3;
                void $this$map$iv;
                it = (Iterable)object3;
                n4 = n7;
                n2 = n6;
                n3 = n5;
                own = $this$map$iv;
                Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                for (Object item$iv$iv : var1_3) {
                    void var0_1;
                    DownloadedEpisode it3 = (DownloadedEpisode)item$iv$iv;
                    Collection collection = destination$iv$iv3;
                    collection.add(Float.valueOf(RangesKt.coerceIn((float)var0_1.getDownloadProgress(), (float)0.0f, (float)1.0f)));
                }
                List list = (List)destination$iv$iv3;
                n5 = n3;
                n6 = n2;
                n7 = n4;
                f = Float.valueOf((float)CollectionsKt.averageOfFloat((Iterable)list));
            } else {
                f = null;
            }
            Float f2 = f;
            int n8 = n7;
            int n9 = n6;
            n4 = n5;
            return new AnimeDownloadStatus(n4, n9, n8, f2);
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

