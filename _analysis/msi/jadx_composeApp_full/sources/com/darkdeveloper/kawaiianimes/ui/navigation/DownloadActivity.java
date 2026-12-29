package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RailModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J.\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012Ê\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity;", "", "active", "", "progress", "", "total", "<init>", "(ILjava/lang/Float;I)V", "getActive", "()I", "getProgress", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getTotal", "badge", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailBadge;", "getBadge", "()Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailBadge;", "component1", "component2", "component3", "copy", "(ILjava/lang/Float;I)Lcom/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity;", "equals", "", "other", "hashCode", "toString", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class DownloadActivity {
    private final int active;
    private final Float progress;
    private final int total;

    @JvmField
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final DownloadActivity None = new DownloadActivity(0, null, 0, 4);

    private int component1() {
        return this.active;
    }

    private Float component2() {
        return this.progress;
    }

    private int component3() {
        return this.total;
    }

    private static DownloadActivity copy(int active, Float progress, int total) {
        return new DownloadActivity(active, progress, total);
    }

    public final String toString() {
        return "DownloadActivity(active=" + this.active + ", progress=" + this.progress + ", total=" + this.total + ")";
    }

    public final int hashCode() {
        return (((Integer.hashCode(this.active) * 31) + (this.progress == null ? 0 : this.progress.hashCode())) * 31) + Integer.hashCode(this.total);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadActivity)) {
            return false;
        }
        DownloadActivity downloadActivity = (DownloadActivity) other;
        return this.active == downloadActivity.active && Intrinsics.areEqual(this.progress, downloadActivity.progress) && this.total == downloadActivity.total;
    }

    public DownloadActivity(int active, Float progress, int total) {
        this.active = active;
        this.progress = progress;
        this.total = total;
    }

    private /* synthetic */ DownloadActivity(int i, Float f, int i2, int i3) {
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

    /* JADX INFO: compiled from: RailModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity$Companion;", "", "<init>", "()V", "None", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity;", "getNone", "()Lcom/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity;", "from", "downloads", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension({"SMAP\nRailModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RailModel.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n777#2:59\n873#2,2:60\n1745#2:62\n1820#2,3:63\n*S KotlinDebug\n*F\n+ 1 RailModel.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity$Companion\n*L\n27#1:59\n27#1:60,2\n33#1:62\n33#1:63,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static DownloadActivity getNone() {
            return DownloadActivity.None;
        }

        public static DownloadActivity from(List<DownloadedEpisode> downloads) {
            Intrinsics.checkNotNullParameter(downloads, "downloads");
            List<DownloadedEpisode> $this$filterTo$iv$iv = downloads;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                DownloadedEpisode it = (DownloadedEpisode) element$iv$iv;
                if (it.getDownloadStatus() == DownloadStatus.DOWNLOADING || it.getDownloadStatus() == DownloadStatus.QUEUED || it.getDownloadStatus() == DownloadStatus.PENDING) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List running = (List) destination$iv$iv;
            if (running.isEmpty()) {
                return new DownloadActivity(0, null, downloads.size());
            }
            List $this$map$iv = running;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv2.add(Float.valueOf(RangesKt.coerceIn(((DownloadedEpisode) item$iv$iv).getDownloadProgress(), 0.0f, 1.0f)));
            }
            float average = (float) CollectionsKt.averageOfFloat((List) destination$iv$iv2);
            return new DownloadActivity(running.size(), Float.valueOf(average), downloads.size());
        }
    }

    private static /* synthetic */ DownloadActivity copy$default$76656313(DownloadActivity downloadActivity, int i, Float f, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = downloadActivity.active;
        }
        if ((i3 & 2) != 0) {
            f = downloadActivity.progress;
        }
        if ((i3 & 4) != 0) {
            i2 = downloadActivity.total;
        }
        return new DownloadActivity(i, f, i2);
    }
}
