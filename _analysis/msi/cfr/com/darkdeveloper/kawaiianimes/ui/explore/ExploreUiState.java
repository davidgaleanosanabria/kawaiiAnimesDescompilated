/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.explore;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreCategory;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\nH\u00c6\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0014\u0010\u0018\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bH\u00d6\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0012\u00ca\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001e"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreUiState;", "", "selectedCategory", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;", "animes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "animesWithCount", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeWithCount;", "isLoading", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;Ljava/util/List;Ljava/util/List;Z)V", "getSelectedCategory", "()Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;", "getAnimes", "()Ljava/util/List;", "getAnimesWithCount", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ExploreUiState {
    private final ExploreCategory selectedCategory;
    private final List<Anime> animes;
    private final List<AnimeWithCount> animesWithCount;
    private final boolean isLoading;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private ExploreUiState(ExploreCategory selectedCategory, List<Anime> animes, List<AnimeWithCount> animesWithCount, boolean isLoading) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)selectedCategory), (String)"selectedCategory");
        Intrinsics.checkNotNullParameter(animes, (String)"animes");
        Intrinsics.checkNotNullParameter(animesWithCount, (String)"animesWithCount");
        this.selectedCategory = var1_1;
        this.animes = var2_2;
        this.animesWithCount = var3_3;
        this.isLoading = isLoading;
    }

    public /* synthetic */ ExploreUiState(ExploreCategory exploreCategory, List list, List list2, boolean bl, int n) {
        exploreCategory = ExploreCategory.EN_EMISION;
        list = CollectionsKt.emptyList();
        list2 = CollectionsKt.emptyList();
        this(exploreCategory, list, list2, true);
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

    /*
     * WARNING - void declaration
     */
    private static ExploreUiState copy(ExploreCategory selectedCategory, List<Anime> animes, List<AnimeWithCount> animesWithCount, boolean isLoading) {
        void var3_3;
        void var2_2;
        void var1_1;
        ExploreCategory exploreCategory;
        Intrinsics.checkNotNullParameter((Object)((Object)selectedCategory), (String)"selectedCategory");
        Intrinsics.checkNotNullParameter(animes, (String)"animes");
        Intrinsics.checkNotNullParameter(animesWithCount, (String)"animesWithCount");
        return new ExploreUiState(exploreCategory, (List<Anime>)var1_1, (List<AnimeWithCount>)var2_2, (boolean)var3_3);
    }

    public static /* synthetic */ ExploreUiState copy$default$22968b98(ExploreUiState object, ExploreCategory object2, List list, List list2, boolean bl, int n) {
        if ((n & 1) != 0) {
            object2 = object.selectedCategory;
        }
        if ((n & 2) != 0) {
            list = object.animes;
        }
        if ((n & 4) != 0) {
            list2 = object.animesWithCount;
        }
        if ((n & 8) != 0) {
            bl = object.isLoading;
        }
        ExploreCategory exploreCategory = object2;
        List<Anime> list3 = list;
        boolean bl2 = bl;
        list = list2;
        object2 = list3;
        object = exploreCategory;
        Intrinsics.checkNotNullParameter((Object)((Object)exploreCategory), (String)"selectedCategory");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"animes");
        Intrinsics.checkNotNullParameter(list, (String)"animesWithCount");
        return new ExploreUiState((ExploreCategory)((Object)object), (List<Anime>)object2, list, bl2);
    }

    public final String toString() {
        return "ExploreUiState(selectedCategory=" + this.selectedCategory + ", animes=" + this.animes + ", animesWithCount=" + this.animesWithCount + ", isLoading=" + this.isLoading + ")";
    }

    public final int hashCode() {
        int n = this.selectedCategory.hashCode();
        n = n * 31 + ((Object)this.animes).hashCode();
        n = n * 31 + ((Object)this.animesWithCount).hashCode();
        n = n * 31 + Boolean.hashCode(this.isLoading);
        return n;
    }

    public final boolean equals(Object other) {
        ExploreUiState exploreUiState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExploreUiState)) {
            return false;
        }
        exploreUiState = exploreUiState;
        if (this.selectedCategory != exploreUiState.selectedCategory) {
            return false;
        }
        if (!Intrinsics.areEqual(this.animes, exploreUiState.animes)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.animesWithCount, exploreUiState.animesWithCount)) {
            return false;
        }
        return this.isLoading == exploreUiState.isLoading;
    }

    public ExploreUiState() {
        this(null, null, null, false, 15);
    }
}

