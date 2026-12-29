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
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u00c6\u0003JA\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u00c6\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00ca\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001e"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailLayout;", "", "heroControls", "", "toolbarControls", "episodeCount", "episodeColumns", "sectionSizes", "", "<init>", "(IIIILjava/util/List;)V", "getHeroControls", "()I", "getToolbarControls", "getEpisodeCount", "getEpisodeColumns", "getSectionSizes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class DetailLayout {
    private final int heroControls;
    private final int toolbarControls;
    private final int episodeCount;
    private final int episodeColumns;
    private final List<Integer> sectionSizes;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    public DetailLayout(int heroControls, int toolbarControls, int episodeCount, int episodeColumns, List<Integer> sectionSizes) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(sectionSizes, (String)"sectionSizes");
        this.heroControls = var1_1;
        this.toolbarControls = var2_2;
        this.episodeCount = var3_3;
        this.episodeColumns = episodeColumns;
        this.sectionSizes = sectionSizes;
    }

    private /* synthetic */ DetailLayout(int n, int n2, int n3, int n4, List list, int n5) {
        if ((n5 & 2) != 0) {
            n2 = 0;
        }
        this(n, n2, n3, n4, list);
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

    /*
     * WARNING - void declaration
     */
    private static DetailLayout copy(int heroControls, int toolbarControls, int episodeCount, int episodeColumns, List<Integer> sectionSizes) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter(sectionSizes, (String)"sectionSizes");
        return new DetailLayout(n, (int)var1_1, (int)var2_2, (int)var3_3, sectionSizes);
    }

    private static /* synthetic */ DetailLayout copy$default$6284170d(DetailLayout detailLayout, int n, int n2, int n3, int n4, List list, int n5) {
        if ((n5 & 1) != 0) {
            n = detailLayout.heroControls;
        }
        if ((n5 & 2) != 0) {
            n2 = detailLayout.toolbarControls;
        }
        if ((n5 & 4) != 0) {
            n3 = detailLayout.episodeCount;
        }
        if ((n5 & 8) != 0) {
            n4 = detailLayout.episodeColumns;
        }
        if ((n5 & 0x10) != 0) {
            list = detailLayout.sectionSizes;
        }
        int n6 = n;
        int n7 = n2;
        int n8 = n3;
        List<Integer> list2 = list;
        n3 = n4;
        n2 = n8;
        n = n7;
        int n9 = n6;
        Intrinsics.checkNotNullParameter(list2, (String)"sectionSizes");
        return new DetailLayout(n9, n, n2, n3, list2);
    }

    public final String toString() {
        return "DetailLayout(heroControls=" + this.heroControls + ", toolbarControls=" + this.toolbarControls + ", episodeCount=" + this.episodeCount + ", episodeColumns=" + this.episodeColumns + ", sectionSizes=" + this.sectionSizes + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.heroControls);
        n = n * 31 + Integer.hashCode(this.toolbarControls);
        n = n * 31 + Integer.hashCode(this.episodeCount);
        n = n * 31 + Integer.hashCode(this.episodeColumns);
        n = n * 31 + ((Object)this.sectionSizes).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        DetailLayout detailLayout;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailLayout)) {
            return false;
        }
        detailLayout = detailLayout;
        if (this.heroControls != detailLayout.heroControls) {
            return false;
        }
        if (this.toolbarControls != detailLayout.toolbarControls) {
            return false;
        }
        if (this.episodeCount != detailLayout.episodeCount) {
            return false;
        }
        if (this.episodeColumns != detailLayout.episodeColumns) {
            return false;
        }
        return Intrinsics.areEqual(this.sectionSizes, detailLayout.sectionSizes);
    }
}

