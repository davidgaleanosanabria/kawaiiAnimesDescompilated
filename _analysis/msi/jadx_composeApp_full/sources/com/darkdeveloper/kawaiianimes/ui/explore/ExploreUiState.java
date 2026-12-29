package com.darkdeveloper.kawaiianimes.ui.explore;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExploreViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/ExploreUiState.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\nHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0012Ê\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreUiState;", "", "selectedCategory", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;", "animes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "animesWithCount", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeWithCount;", "isLoading", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;Ljava/util/List;Ljava/util/List;Z)V", "getSelectedCategory", "()Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;", "getAnimes", "()Ljava/util/List;", "getAnimesWithCount", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ExploreUiState {
    private final ExploreCategory selectedCategory;
    private final List<Anime> animes;
    private final List<AnimeWithCount> animesWithCount;
    private final boolean isLoading;

    @JvmField
    private static int $stable;

    private ExploreCategory component1() {
        return this.selectedCategory;
    }

    private List<Anime> component2() {
        return this.animes;
    }

    private List<AnimeWithCount> component3() {
        return this.animesWithCount;
    }

    private boolean component4() {
        return this.isLoading;
    }

    private static ExploreUiState copy(ExploreCategory selectedCategory, List<Anime> animes, List<AnimeWithCount> animesWithCount, boolean isLoading) {
        Intrinsics.checkNotNullParameter(selectedCategory, "selectedCategory");
        Intrinsics.checkNotNullParameter(animes, "animes");
        Intrinsics.checkNotNullParameter(animesWithCount, "animesWithCount");
        return new ExploreUiState(selectedCategory, animes, animesWithCount, isLoading);
    }

    public final String toString() {
        return "ExploreUiState(selectedCategory=" + this.selectedCategory + ", animes=" + this.animes + ", animesWithCount=" + this.animesWithCount + ", isLoading=" + this.isLoading + ")";
    }

    public final int hashCode() {
        return (((((this.selectedCategory.hashCode() * 31) + this.animes.hashCode()) * 31) + this.animesWithCount.hashCode()) * 31) + Boolean.hashCode(this.isLoading);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExploreUiState)) {
            return false;
        }
        ExploreUiState exploreUiState = (ExploreUiState) other;
        return this.selectedCategory == exploreUiState.selectedCategory && Intrinsics.areEqual(this.animes, exploreUiState.animes) && Intrinsics.areEqual(this.animesWithCount, exploreUiState.animesWithCount) && this.isLoading == exploreUiState.isLoading;
    }

    public ExploreUiState() {
        this(null, null, null, false, 15);
    }

    private ExploreUiState(ExploreCategory selectedCategory, List<Anime> list, List<AnimeWithCount> list2, boolean isLoading) {
        Intrinsics.checkNotNullParameter(selectedCategory, "selectedCategory");
        Intrinsics.checkNotNullParameter(list, "animes");
        Intrinsics.checkNotNullParameter(list2, "animesWithCount");
        this.selectedCategory = selectedCategory;
        this.animes = list;
        this.animesWithCount = list2;
        this.isLoading = isLoading;
    }

    public /* synthetic */ ExploreUiState(ExploreCategory exploreCategory, List list, List list2, boolean z, int i) {
        this(ExploreCategory.EN_EMISION, CollectionsKt.emptyList(), CollectionsKt.emptyList(), true);
    }

    public final ExploreCategory getSelectedCategory() {
        return this.selectedCategory;
    }

    public final List<Anime> getAnimes() {
        return this.animes;
    }

    public final List<AnimeWithCount> getAnimesWithCount() {
        return this.animesWithCount;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public static /* synthetic */ ExploreUiState copy$default$22968b98(ExploreUiState exploreUiState, ExploreCategory exploreCategory, List list, List list2, boolean z, int i) {
        if ((i & 1) != 0) {
            exploreCategory = exploreUiState.selectedCategory;
        }
        if ((i & 2) != 0) {
            list = exploreUiState.animes;
        }
        if ((i & 4) != 0) {
            list2 = exploreUiState.animesWithCount;
        }
        if ((i & 8) != 0) {
            z = exploreUiState.isLoading;
        }
        ExploreCategory exploreCategory2 = exploreCategory;
        List list3 = list;
        List list4 = list2;
        Intrinsics.checkNotNullParameter(exploreCategory2, "selectedCategory");
        Intrinsics.checkNotNullParameter(list3, "animes");
        Intrinsics.checkNotNullParameter(list4, "animesWithCount");
        return new ExploreUiState(exploreCategory2, list3, list4, z);
    }
}
