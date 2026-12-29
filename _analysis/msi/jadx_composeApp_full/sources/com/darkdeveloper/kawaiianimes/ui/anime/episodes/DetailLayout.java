package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetailNavigation.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailLayout.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011Ê\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailLayout;", "", "heroControls", "", "toolbarControls", "episodeCount", "episodeColumns", "sectionSizes", "", "<init>", "(IIIILjava/util/List;)V", "getHeroControls", "()I", "getToolbarControls", "getEpisodeCount", "getEpisodeColumns", "getSectionSizes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class DetailLayout {
    private final int heroControls;
    private final int toolbarControls;
    private final int episodeCount;
    private final int episodeColumns;
    private final List<Integer> sectionSizes;

    @JvmField
    public static final int $stable = 8;

    private int component1() {
        return this.heroControls;
    }

    private int component2() {
        return this.toolbarControls;
    }

    private int component3() {
        return this.episodeCount;
    }

    private int component4() {
        return this.episodeColumns;
    }

    private List<Integer> component5() {
        return this.sectionSizes;
    }

    private static DetailLayout copy(int heroControls, int toolbarControls, int episodeCount, int episodeColumns, List<Integer> sectionSizes) {
        Intrinsics.checkNotNullParameter(sectionSizes, "sectionSizes");
        return new DetailLayout(heroControls, toolbarControls, episodeCount, episodeColumns, sectionSizes);
    }

    public final String toString() {
        return "DetailLayout(heroControls=" + this.heroControls + ", toolbarControls=" + this.toolbarControls + ", episodeCount=" + this.episodeCount + ", episodeColumns=" + this.episodeColumns + ", sectionSizes=" + this.sectionSizes + ")";
    }

    public final int hashCode() {
        return (((((((Integer.hashCode(this.heroControls) * 31) + Integer.hashCode(this.toolbarControls)) * 31) + Integer.hashCode(this.episodeCount)) * 31) + Integer.hashCode(this.episodeColumns)) * 31) + this.sectionSizes.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailLayout)) {
            return false;
        }
        DetailLayout detailLayout = (DetailLayout) other;
        return this.heroControls == detailLayout.heroControls && this.toolbarControls == detailLayout.toolbarControls && this.episodeCount == detailLayout.episodeCount && this.episodeColumns == detailLayout.episodeColumns && Intrinsics.areEqual(this.sectionSizes, detailLayout.sectionSizes);
    }

    public DetailLayout(int heroControls, int toolbarControls, int episodeCount, int episodeColumns, List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "sectionSizes");
        this.heroControls = heroControls;
        this.toolbarControls = toolbarControls;
        this.episodeCount = episodeCount;
        this.episodeColumns = episodeColumns;
        this.sectionSizes = list;
    }

    private /* synthetic */ DetailLayout(int i, int i2, int i3, int i4, List list, int i5) {
        this(i, (i5 & 2) != 0 ? 0 : i2, i3, i4, list);
    }

    public final int getHeroControls() {
        return this.heroControls;
    }

    public final int getToolbarControls() {
        return this.toolbarControls;
    }

    public final int getEpisodeCount() {
        return this.episodeCount;
    }

    public final int getEpisodeColumns() {
        return this.episodeColumns;
    }

    public final List<Integer> getSectionSizes() {
        return this.sectionSizes;
    }

    private static /* synthetic */ DetailLayout copy$default$6284170d(DetailLayout detailLayout, int i, int i2, int i3, int i4, List list, int i5) {
        if ((i5 & 1) != 0) {
            i = detailLayout.heroControls;
        }
        if ((i5 & 2) != 0) {
            i2 = detailLayout.toolbarControls;
        }
        if ((i5 & 4) != 0) {
            i3 = detailLayout.episodeCount;
        }
        if ((i5 & 8) != 0) {
            i4 = detailLayout.episodeColumns;
        }
        if ((i5 & 16) != 0) {
            list = detailLayout.sectionSizes;
        }
        List list2 = list;
        Intrinsics.checkNotNullParameter(list2, "sectionSizes");
        return new DetailLayout(i, i2, i3, i4, list2);
    }
}
