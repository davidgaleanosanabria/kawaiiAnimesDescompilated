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
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 #2\u00020\u0001:\u0001#B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ8\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018Ê\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0002¨\u0006$"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus;", "", "animeId", "", "running", "completed", "progress", "", "<init>", "(IIILjava/lang/Float;)V", "getAnimeId", "()I", "getRunning", "getCompleted", "getProgress", "()Ljava/lang/Float;", "Ljava/lang/Float;", "visible", "", "getVisible", "()Z", "label", "", "getLabel", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(IIILjava/lang/Float;)Lcom/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus;", "equals", "other", "hashCode", "toString", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class AnimeDownloadStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final int animeId;
    private final int running;
    private final int completed;
    private final Float progress;

    @JvmField
    public static final int $stable = 0;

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

    private static AnimeDownloadStatus copy(int animeId, int running, int completed, Float progress) {
        return new AnimeDownloadStatus(animeId, running, completed, progress);
    }

    public final String toString() {
        return "AnimeDownloadStatus(animeId=" + this.animeId + ", running=" + this.running + ", completed=" + this.completed + ", progress=" + this.progress + ")";
    }

    public final int hashCode() {
        return (((((Integer.hashCode(this.animeId) * 31) + Integer.hashCode(this.running)) * 31) + Integer.hashCode(this.completed)) * 31) + (this.progress == null ? 0 : this.progress.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimeDownloadStatus)) {
            return false;
        }
        AnimeDownloadStatus animeDownloadStatus = (AnimeDownloadStatus) other;
        return this.animeId == animeDownloadStatus.animeId && this.running == animeDownloadStatus.running && this.completed == animeDownloadStatus.completed && Intrinsics.areEqual(this.progress, animeDownloadStatus.progress);
    }

    public AnimeDownloadStatus(int animeId, int running, int completed, Float progress) {
        this.animeId = animeId;
        this.running = running;
        this.completed = completed;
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
        if (this.running <= 0 || this.progress == null) {
            if (this.running > 0) {
                return "Descargando " + this.running;
            }
            return this.completed == 1 ? "1 descargado" : this.completed + " descargados";
        }
        int i = this.running;
        DownloadsFormat downloadsFormat = DownloadsFormat.INSTANCE;
        return "Descargando " + i + " · " + DownloadsFormat.percent(this.progress.floatValue()) + "%";
    }

    /* JADX INFO: compiled from: DownloadsLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¨\u0006\u000b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus$Companion;", "", "<init>", "()V", "from", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus;", "animeId", "", "downloads", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension({"SMAP\nDownloadsLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n777#2:248\n873#2,2:249\n777#2:251\n873#2,2:252\n2118#2,4:254\n1745#2:259\n1820#2,3:260\n1#3:258\n*S KotlinDebug\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus$Companion\n*L\n234#1:248\n234#1:249,2\n235#1:251\n235#1:252,2\n241#1:254,4\n242#1:259\n242#1:260,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static AnimeDownloadStatus from(int animeId, List<DownloadedEpisode> downloads) {
            int i;
            Float fValueOf;
            Intrinsics.checkNotNullParameter(downloads, "downloads");
            List<DownloadedEpisode> $this$filterTo$iv$iv = downloads;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                if (((DownloadedEpisode) element$iv$iv).getAnimeId() == animeId) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable own = (List) destination$iv$iv;
            Iterable $this$filterTo$iv$iv2 = own;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filterTo$iv$iv2) {
                DownloadedEpisode it = (DownloadedEpisode) element$iv$iv2;
                if (it.getDownloadStatus() == DownloadStatus.DOWNLOADING || it.getDownloadStatus() == DownloadStatus.PENDING || it.getDownloadStatus() == DownloadStatus.QUEUED) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            List inFlight = (List) destination$iv$iv2;
            int size = inFlight.size();
            Iterable $this$count$iv = own;
            if (((Collection) $this$count$iv).isEmpty()) {
                i = 0;
            } else {
                int count$iv = 0;
                Iterator it2 = $this$count$iv.iterator();
                while (it2.hasNext()) {
                    if (((DownloadedEpisode) it2.next()).getDownloadStatus() == DownloadStatus.COMPLETED) {
                        count$iv++;
                        if (count$iv < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i = count$iv;
            }
            int i2 = i;
            boolean z = !inFlight.isEmpty();
            int i3 = animeId;
            int i4 = size;
            int i5 = i2;
            Iterable iterable = z ? inFlight : null;
            if (iterable != null) {
                Iterable $this$map$iv = iterable;
                Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    destination$iv$iv3.add(Float.valueOf(RangesKt.coerceIn(((DownloadedEpisode) item$iv$iv).getDownloadProgress(), 0.0f, 1.0f)));
                }
                ArrayList arrayList = (List) destination$iv$iv3;
                i3 = i3;
                i4 = i4;
                i5 = i5;
                fValueOf = Float.valueOf((float) CollectionsKt.averageOfFloat(arrayList));
            } else {
                fValueOf = null;
            }
            return new AnimeDownloadStatus(i3, i4, i5, fValueOf);
        }
    }

    private static /* synthetic */ AnimeDownloadStatus copy$default$43182032(AnimeDownloadStatus animeDownloadStatus, int i, int i2, int i3, Float f, int i4) {
        if ((i4 & 1) != 0) {
            i = animeDownloadStatus.animeId;
        }
        if ((i4 & 2) != 0) {
            i2 = animeDownloadStatus.running;
        }
        if ((i4 & 4) != 0) {
            i3 = animeDownloadStatus.completed;
        }
        if ((i4 & 8) != 0) {
            f = animeDownloadStatus.progress;
        }
        return new AnimeDownloadStatus(i, i2, i3, f);
    }
}
