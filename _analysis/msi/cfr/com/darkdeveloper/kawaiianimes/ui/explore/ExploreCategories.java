/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.explore;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeSort;
import com.darkdeveloper.kawaiianimes.ui.browse.BrowseSpec;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreBadge;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreCategory;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f\u00ca\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0010"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategories;", "", "<init>", "()V", "spec", "Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowseSpec;", "category", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;", "badge", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreBadge;", "subtitle", "", "shifted", "current", "step", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ExploreCategories {
    public static final ExploreCategories INSTANCE = new ExploreCategories();
    @JvmField
    private static int $stable;

    private ExploreCategories() {
    }

    public static BrowseSpec spec(ExploreCategory category) {
        Enum enum_;
        Intrinsics.checkNotNullParameter((Object)((Object)category), (String)"category");
        String string2 = "Todav\u00eda no hay animes en " + category.getDisplayName();
        enum_ = switch (WhenMappings.$EnumSwitchMapping$0[enum_.ordinal()]) {
            case 1 -> AnimeSort.Views;
            case 2 -> AnimeSort.Rating;
            case 3, 4 -> AnimeSort.NameAsc;
            default -> AnimeSort.Recent;
        };
        return new BrowseSpec(string2, "Ning\u00fan anime coincide con tu b\u00fasqueda", (AnimeSort)enum_, false);
    }

    public static ExploreBadge badge(ExploreCategory category) {
        ExploreCategory exploreCategory;
        Intrinsics.checkNotNullParameter((Object)((Object)category), (String)"category");
        switch (WhenMappings.$EnumSwitchMapping$0[exploreCategory.ordinal()]) {
            case 5: {
                return ExploreBadge.Metrics;
            }
            case 1: {
                return ExploreBadge.Views;
            }
            case 2: {
                return ExploreBadge.Rating;
            }
            case 3: 
            case 4: {
                return ExploreBadge.Episodes;
            }
        }
        return ExploreBadge.None;
    }

    public static String subtitle(ExploreCategory category) {
        ExploreCategory exploreCategory;
        Intrinsics.checkNotNullParameter((Object)((Object)category), (String)"category");
        switch (WhenMappings.$EnumSwitchMapping$0[exploreCategory.ordinal()]) {
            case 6: {
                return "Lo que se est\u00e1 emitiendo ahora mismo";
            }
            case 5: {
                return "Todo el cat\u00e1logo, lo m\u00e1s reciente primero";
            }
            case 7: {
                return "Pel\u00edculas para ver de una sentada";
            }
            case 3: {
                return "Doblados al espa\u00f1ol latino";
            }
            case 4: {
                return "Doblados al castellano";
            }
            case 1: {
                return "Lo que m\u00e1s ve la comunidad";
            }
            case 2: {
                return "Los mejor valorados";
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    public static ExploreCategory shifted(ExploreCategory current, int step) {
        void var2_2;
        void var1_1;
        ExploreCategory exploreCategory;
        Intrinsics.checkNotNullParameter((Object)((Object)current), (String)"current");
        List<ExploreCategory> all = ExploreCategory.Companion.getTabs();
        return all.get(Math.floorMod(all.indexOf((Object)exploreCategory.getTabCategory()) + var1_1, var2_2.size()));
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ExploreCategory.values().length];
            try {
                nArray[ExploreCategory.MOST_VIEWED.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ExploreCategory.POPULARS.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ExploreCategory.LATINOS.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ExploreCategory.CASTELLANOS.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ExploreCategory.ANIMES.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ExploreCategory.EN_EMISION.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ExploreCategory.MOVIES.ordinal()] = 7;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

