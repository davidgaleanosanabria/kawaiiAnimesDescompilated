package com.darkdeveloper.kawaiianimes.ui.explore;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeSort;
import com.darkdeveloper.kawaiianimes.ui.browse.BrowseSpec;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExploreLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/ExploreCategories.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fÊ\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategories;", "", "<init>", "()V", "spec", "Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowseSpec;", "category", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;", "badge", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreBadge;", "subtitle", "", "shifted", "current", "step", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class ExploreCategories {
    public static final ExploreCategories INSTANCE = new ExploreCategories();

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: ExploreLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/ExploreCategories$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExploreCategory.values().length];
            try {
                iArr[ExploreCategory.MOST_VIEWED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExploreCategory.POPULARS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExploreCategory.LATINOS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ExploreCategory.CASTELLANOS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ExploreCategory.ANIMES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ExploreCategory.EN_EMISION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ExploreCategory.MOVIES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ExploreCategories() {
    }

    public static BrowseSpec spec(ExploreCategory category) {
        AnimeSort animeSort;
        Intrinsics.checkNotNullParameter(category, "category");
        String str = "Todavía no hay animes en " + category.getDisplayName();
        switch (WhenMappings.$EnumSwitchMapping$0[category.ordinal()]) {
            case 1:
                animeSort = AnimeSort.Views;
                break;
            case 2:
                animeSort = AnimeSort.Rating;
                break;
            case 3:
            case 4:
                animeSort = AnimeSort.NameAsc;
                break;
            default:
                animeSort = AnimeSort.Recent;
                break;
        }
        return new BrowseSpec(str, "Ningún anime coincide con tu búsqueda", animeSort, false);
    }

    public static ExploreBadge badge(ExploreCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        switch (WhenMappings.$EnumSwitchMapping$0[category.ordinal()]) {
            case 1:
                return ExploreBadge.Views;
            case 2:
                return ExploreBadge.Rating;
            case 3:
            case 4:
                return ExploreBadge.Episodes;
            case 5:
                return ExploreBadge.Metrics;
            default:
                return ExploreBadge.None;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static String subtitle(ExploreCategory category) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(category, "category");
        switch (WhenMappings.$EnumSwitchMapping$0[category.ordinal()]) {
            case 1:
                return "Lo que más ve la comunidad";
            case 2:
                return "Los mejor valorados";
            case 3:
                return "Doblados al español latino";
            case 4:
                return "Doblados al castellano";
            case 5:
                return "Todo el catálogo, lo más reciente primero";
            case 6:
                return "Lo que se está emitiendo ahora mismo";
            case 7:
                return "Películas para ver de una sentada";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static ExploreCategory shifted(ExploreCategory current, int step) {
        Intrinsics.checkNotNullParameter(current, "current");
        ExploreCategory.Companion companion = ExploreCategory.INSTANCE;
        List<ExploreCategory> tabs = ExploreCategory.Companion.getTabs();
        return tabs.get(Math.floorMod(tabs.indexOf(current.getTabCategory()) + step, tabs.size()));
    }
}
