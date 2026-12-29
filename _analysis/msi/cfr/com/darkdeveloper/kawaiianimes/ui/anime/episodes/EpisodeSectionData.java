/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import com.darkdeveloper.kawaiianimes.ui.downloads.AnimeDownloadStatus;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001Bm\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00030\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R#\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00030\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\r\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010 R\u0011\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010 R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010#\u001a\u0004\u0018\u00010\u00078F\u00a2\u0006\u0006\u001a\u0004\b$\u0010\u001e\u00ca\u0001\f\b&\u0012\b\b'\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006%"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionData;", "", "episodes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "languages", "", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "viewedIds", "", "progress", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "resumeEpisodeId", "isAiring", "", "isPremium", "downloadStatus", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus;", "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Set;Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;Ljava/lang/Integer;ZZLcom/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus;)V", "getEpisodes", "()Ljava/util/List;", "getLanguages", "()Ljava/util/Map;", "getViewedIds", "()Ljava/util/Set;", "getProgress", "()Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "getResumeEpisodeId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "getDownloadStatus", "()Lcom/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus;", "downloadsControl", "getDownloadsControl", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class EpisodeSectionData {
    private final List<Episode> episodes;
    private final Map<Integer, List<AnimeLanguage>> languages;
    private final Set<Integer> viewedIds;
    private final WatchProgress progress;
    private final Integer resumeEpisodeId;
    private final boolean isAiring;
    private final boolean isPremium;
    private final AnimeDownloadStatus downloadStatus;
    @JvmField
    public static final int $stable = 0;

    /*
     * WARNING - void declaration
     */
    public EpisodeSectionData(List<Episode> episodes, Map<Integer, ? extends List<? extends AnimeLanguage>> languages, Set<Integer> viewedIds, WatchProgress progress, Integer resumeEpisodeId, boolean isAiring, boolean isPremium2, AnimeDownloadStatus downloadStatus) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
        Intrinsics.checkNotNullParameter(languages, (String)"languages");
        Intrinsics.checkNotNullParameter(viewedIds, (String)"viewedIds");
        this.episodes = var1_1;
        this.languages = var2_2;
        this.viewedIds = var3_3;
        this.progress = progress;
        this.resumeEpisodeId = resumeEpisodeId;
        this.isAiring = isAiring;
        this.isPremium = isPremium2;
        this.downloadStatus = downloadStatus;
    }

    private /* synthetic */ EpisodeSectionData(List list, Map map2, Set set, WatchProgress watchProgress, Integer n, boolean bl, boolean bl2, AnimeDownloadStatus animeDownloadStatus, int n2) {
        if ((n2 & 0x80) != 0) {
            animeDownloadStatus = null;
        }
        this(list, map2, set, watchProgress, n, bl, bl2, animeDownloadStatus);
    }

    public final List<Episode> getEpisodes() {
        return this.episodes;
    }

    public final Map<Integer, List<AnimeLanguage>> getLanguages() {
        return this.languages;
    }

    public final Set<Integer> getViewedIds() {
        return this.viewedIds;
    }

    public final WatchProgress getProgress() {
        return this.progress;
    }

    public final Integer getResumeEpisodeId() {
        return this.resumeEpisodeId;
    }

    public final boolean isAiring() {
        return this.isAiring;
    }

    public final boolean isPremium() {
        return this.isPremium;
    }

    public final AnimeDownloadStatus getDownloadStatus() {
        return this.downloadStatus;
    }

    public final Integer getDownloadsControl() {
        AnimeDownloadStatus animeDownloadStatus = this.downloadStatus;
        boolean bl = animeDownloadStatus != null ? animeDownloadStatus.getVisible() : false;
        if (bl) {
            return this.isPremium ? 2 : 1;
        }
        return null;
    }
}

