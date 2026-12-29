package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopDownloadModal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadChoice.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadChoice;", "", "language", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "count", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;I)V", "getLanguage", "()Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "getCount", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class DownloadChoice {
    private final AnimeLanguage language;
    private final int count;

    @JvmField
    private static int $stable;

    private AnimeLanguage component1() {
        return this.language;
    }

    private int component2() {
        return this.count;
    }

    private static DownloadChoice copy(AnimeLanguage language, int count) {
        Intrinsics.checkNotNullParameter(language, "language");
        return new DownloadChoice(language, count);
    }

    public final String toString() {
        return "DownloadChoice(language=" + this.language + ", count=" + this.count + ")";
    }

    public final int hashCode() {
        return (this.language.hashCode() * 31) + Integer.hashCode(this.count);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadChoice)) {
            return false;
        }
        DownloadChoice downloadChoice = (DownloadChoice) other;
        return this.language == downloadChoice.language && this.count == downloadChoice.count;
    }

    public DownloadChoice(AnimeLanguage language, int count) {
        Intrinsics.checkNotNullParameter(language, "language");
        this.language = language;
        this.count = count;
    }

    public final AnimeLanguage getLanguage() {
        return this.language;
    }

    public final int getCount() {
        return this.count;
    }

    private static /* synthetic */ DownloadChoice copy$default$183d7a40(DownloadChoice downloadChoice, AnimeLanguage animeLanguage, int i, int i2) {
        if ((i2 & 1) != 0) {
            animeLanguage = downloadChoice.language;
        }
        if ((i2 & 2) != 0) {
            i = downloadChoice.count;
        }
        AnimeLanguage animeLanguage2 = animeLanguage;
        Intrinsics.checkNotNullParameter(animeLanguage2, "language");
        return new DownloadChoice(animeLanguage2, i);
    }
}
