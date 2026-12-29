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
package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeWithAnime;
import com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b2\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u00ed\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u00c6\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\f0\u0005H\u00c6\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\f0\u0005H\u00c6\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u00c6\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u00c6\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u00c6\u0003J\t\u0010:\u001a\u00020\u0003H\u00c6\u0003J\t\u0010;\u001a\u00020\u0003H\u00c6\u0003J\t\u0010<\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003J\t\u0010>\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003J\u00ef\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0018\u001a\u00020\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u00c6\u0001J\u0014\u0010A\u001a\u00020\u00032\b\u0010B\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010C\u001a\u00020DH\u00d6\u0081\u0004J\n\u0010E\u001a\u00020\u0011H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u001cR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u0011\u0010\u0014\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0011\u0010\u0015\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0011\u0010\u0016\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u001cR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0011\u0010\u0018\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u001cR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010&R\u0011\u0010-\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b.\u0010\u001c\u00ca\u0001\f\bG\u0012\b\bH\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006F"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/home/HomeUiState;", "", "isLoaded", "", "keepWatching", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;", "episodesRecent", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeWithAnime;", "animesRecent", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "latinos", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeWithCount;", "castellanos", "mostViewed", "populars", "becauseYouWatchedTitle", "", "becauseYouWatched", "newForYou", "showPopulars", "showMostViewed", "isRefreshing", "error", "isPremium", "userEmail", "<init>", "(ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZZLjava/lang/String;ZLjava/lang/String;)V", "()Z", "getKeepWatching", "()Ljava/util/List;", "getEpisodesRecent", "getAnimesRecent", "getLatinos", "getCastellanos", "getMostViewed", "getPopulars", "getBecauseYouWatchedTitle", "()Ljava/lang/String;", "getBecauseYouWatched", "getNewForYou", "getShowPopulars", "getShowMostViewed", "getError", "getUserEmail", "hasVisibleContent", "getHasVisibleContent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class HomeUiState {
    private final boolean isLoaded;
    private final List<KeepWatchingItem> keepWatching;
    private final List<EpisodeWithAnime> episodesRecent;
    private final List<Anime> animesRecent;
    private final List<AnimeWithCount> latinos;
    private final List<AnimeWithCount> castellanos;
    private final List<Anime> mostViewed;
    private final List<Anime> populars;
    private final String becauseYouWatchedTitle;
    private final List<Anime> becauseYouWatched;
    private final List<Anime> newForYou;
    private final boolean showPopulars;
    private final boolean showMostViewed;
    private final boolean isRefreshing;
    private final String error;
    private final boolean isPremium;
    private final String userEmail;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private HomeUiState(boolean isLoaded, List<KeepWatchingItem> keepWatching, List<EpisodeWithAnime> episodesRecent, List<Anime> animesRecent, List<AnimeWithCount> latinos, List<AnimeWithCount> castellanos, List<Anime> mostViewed, List<Anime> populars, String becauseYouWatchedTitle, List<Anime> becauseYouWatched, List<Anime> newForYou2, boolean showPopulars, boolean showMostViewed, boolean isRefreshing, String error, boolean isPremium2, String userEmail) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(keepWatching, (String)"keepWatching");
        Intrinsics.checkNotNullParameter(episodesRecent, (String)"episodesRecent");
        Intrinsics.checkNotNullParameter(animesRecent, (String)"animesRecent");
        Intrinsics.checkNotNullParameter(latinos, (String)"latinos");
        Intrinsics.checkNotNullParameter(castellanos, (String)"castellanos");
        Intrinsics.checkNotNullParameter(mostViewed, (String)"mostViewed");
        Intrinsics.checkNotNullParameter(populars, (String)"populars");
        Intrinsics.checkNotNullParameter(becauseYouWatched, (String)"becauseYouWatched");
        Intrinsics.checkNotNullParameter(newForYou2, (String)"newForYou");
        this.isLoaded = var1_1;
        this.keepWatching = var2_2;
        this.episodesRecent = var3_3;
        this.animesRecent = animesRecent;
        this.latinos = latinos;
        this.castellanos = castellanos;
        this.mostViewed = mostViewed;
        this.populars = populars;
        this.becauseYouWatchedTitle = becauseYouWatchedTitle;
        this.becauseYouWatched = becauseYouWatched;
        this.newForYou = newForYou2;
        this.showPopulars = showPopulars;
        this.showMostViewed = showMostViewed;
        this.isRefreshing = isRefreshing;
        this.error = error;
        this.isPremium = isPremium2;
        this.userEmail = userEmail;
    }

    public /* synthetic */ HomeUiState(boolean bl, List list, List list2, List list3, List list4, List list5, List list6, List list7, String string2, List list8, List list9, boolean bl2, boolean bl3, boolean bl4, String string3, boolean bl5, String string4, int n) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 4) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        if ((n & 8) != 0) {
            list3 = CollectionsKt.emptyList();
        }
        if ((n & 0x10) != 0) {
            list4 = CollectionsKt.emptyList();
        }
        if ((n & 0x20) != 0) {
            list5 = CollectionsKt.emptyList();
        }
        if ((n & 0x40) != 0) {
            list6 = CollectionsKt.emptyList();
        }
        if ((n & 0x80) != 0) {
            list7 = CollectionsKt.emptyList();
        }
        if ((n & 0x100) != 0) {
            string2 = null;
        }
        if ((n & 0x200) != 0) {
            list8 = CollectionsKt.emptyList();
        }
        if ((n & 0x400) != 0) {
            list9 = CollectionsKt.emptyList();
        }
        if ((n & 0x800) != 0) {
            bl2 = true;
        }
        if ((n & 0x1000) != 0) {
            bl3 = true;
        }
        if ((n & 0x8000) != 0) {
            bl5 = false;
        }
        if ((n & 0x10000) != 0) {
            string4 = null;
        }
        this(bl, list, list2, list3, list4, list5, list6, list7, string2, list8, list9, bl2, bl3, false, null, bl5, string4);
    }

    public final boolean isLoaded() {
        return this.isLoaded;
    }

    public final List<KeepWatchingItem> getKeepWatching() {
        return this.keepWatching;
    }

    public final List<EpisodeWithAnime> getEpisodesRecent() {
        return this.episodesRecent;
    }

    public final List<Anime> getAnimesRecent() {
        return this.animesRecent;
    }

    public final List<AnimeWithCount> getLatinos() {
        return this.latinos;
    }

    public final List<AnimeWithCount> getCastellanos() {
        return this.castellanos;
    }

    public final List<Anime> getMostViewed() {
        return this.mostViewed;
    }

    public final List<Anime> getPopulars() {
        return this.populars;
    }

    public final String getBecauseYouWatchedTitle() {
        return this.becauseYouWatchedTitle;
    }

    public final List<Anime> getBecauseYouWatched() {
        return this.becauseYouWatched;
    }

    public final List<Anime> getNewForYou() {
        return this.newForYou;
    }

    public final boolean getShowPopulars() {
        return this.showPopulars;
    }

    public final boolean getShowMostViewed() {
        return this.showMostViewed;
    }

    private boolean isRefreshing() {
        return this.isRefreshing;
    }

    private String getError() {
        return this.error;
    }

    private boolean isPremium() {
        return this.isPremium;
    }

    private String getUserEmail() {
        return this.userEmail;
    }

    private boolean getHasVisibleContent() {
        return this.isLoaded && (!((Collection)this.keepWatching).isEmpty() || !((Collection)this.episodesRecent).isEmpty() || !((Collection)this.animesRecent).isEmpty() || !((Collection)this.latinos).isEmpty() || !((Collection)this.castellanos).isEmpty() || !((Collection)this.becauseYouWatched).isEmpty() || !((Collection)this.newForYou).isEmpty() || this.showPopulars && !((Collection)this.populars).isEmpty() || this.showMostViewed && !((Collection)this.mostViewed).isEmpty());
    }

    private boolean component1() {
        return this.isLoaded;
    }

    private List<KeepWatchingItem> component2() {
        return this.keepWatching;
    }

    private List<EpisodeWithAnime> component3() {
        return this.episodesRecent;
    }

    private List<Anime> component4() {
        return this.animesRecent;
    }

    private List<AnimeWithCount> component5() {
        return this.latinos;
    }

    private List<AnimeWithCount> component6() {
        return this.castellanos;
    }

    private List<Anime> component7() {
        return this.mostViewed;
    }

    private List<Anime> component8() {
        return this.populars;
    }

    private String component9() {
        return this.becauseYouWatchedTitle;
    }

    private List<Anime> component10() {
        return this.becauseYouWatched;
    }

    private List<Anime> component11() {
        return this.newForYou;
    }

    private boolean component12() {
        return this.showPopulars;
    }

    private boolean component13() {
        return this.showMostViewed;
    }

    private boolean component14() {
        return this.isRefreshing;
    }

    private String component15() {
        return this.error;
    }

    private boolean component16() {
        return this.isPremium;
    }

    private String component17() {
        return this.userEmail;
    }

    /*
     * WARNING - void declaration
     */
    private static HomeUiState copy(boolean isLoaded, List<KeepWatchingItem> keepWatching, List<EpisodeWithAnime> episodesRecent, List<Anime> animesRecent, List<AnimeWithCount> latinos, List<AnimeWithCount> castellanos, List<Anime> mostViewed, List<Anime> populars, String becauseYouWatchedTitle, List<Anime> becauseYouWatched, List<Anime> newForYou2, boolean showPopulars, boolean showMostViewed, boolean isRefreshing, String error, boolean isPremium2, String userEmail) {
        void var3_3;
        void var2_2;
        void var1_1;
        boolean bl;
        Intrinsics.checkNotNullParameter(keepWatching, (String)"keepWatching");
        Intrinsics.checkNotNullParameter(episodesRecent, (String)"episodesRecent");
        Intrinsics.checkNotNullParameter(animesRecent, (String)"animesRecent");
        Intrinsics.checkNotNullParameter(latinos, (String)"latinos");
        Intrinsics.checkNotNullParameter(castellanos, (String)"castellanos");
        Intrinsics.checkNotNullParameter(mostViewed, (String)"mostViewed");
        Intrinsics.checkNotNullParameter(populars, (String)"populars");
        Intrinsics.checkNotNullParameter(becauseYouWatched, (String)"becauseYouWatched");
        Intrinsics.checkNotNullParameter(newForYou2, (String)"newForYou");
        return new HomeUiState(bl, (List<KeepWatchingItem>)var1_1, (List<EpisodeWithAnime>)var2_2, (List<Anime>)var3_3, latinos, castellanos, mostViewed, populars, becauseYouWatchedTitle, becauseYouWatched, newForYou2, showPopulars, showMostViewed, isRefreshing, error, isPremium2, userEmail);
    }

    private static /* synthetic */ HomeUiState copy$default$3b313f79(HomeUiState homeUiState, boolean bl, List list, List list2, List list3, List list4, List list5, List list6, List object, String object2, List list7, List list8, boolean bl2, boolean bl3, boolean bl4, String string2, boolean bl5, String string3, int n) {
        if ((n & 1) != 0) {
            bl = homeUiState.isLoaded;
        }
        if ((n & 2) != 0) {
            list = homeUiState.keepWatching;
        }
        if ((n & 4) != 0) {
            list2 = homeUiState.episodesRecent;
        }
        if ((n & 8) != 0) {
            list3 = homeUiState.animesRecent;
        }
        if ((n & 0x10) != 0) {
            list4 = homeUiState.latinos;
        }
        if ((n & 0x20) != 0) {
            list5 = homeUiState.castellanos;
        }
        if ((n & 0x40) != 0) {
            list6 = homeUiState.mostViewed;
        }
        if ((n & 0x80) != 0) {
            object = homeUiState.populars;
        }
        if ((n & 0x100) != 0) {
            object2 = homeUiState.becauseYouWatchedTitle;
        }
        if ((n & 0x200) != 0) {
            list7 = homeUiState.becauseYouWatched;
        }
        if ((n & 0x400) != 0) {
            list8 = homeUiState.newForYou;
        }
        if ((n & 0x800) != 0) {
            bl2 = homeUiState.showPopulars;
        }
        if ((n & 0x1000) != 0) {
            bl3 = homeUiState.showMostViewed;
        }
        if ((n & 0x2000) != 0) {
            bl4 = homeUiState.isRefreshing;
        }
        if ((n & 0x4000) != 0) {
            string2 = homeUiState.error;
        }
        if ((n & 0x8000) != 0) {
            bl5 = homeUiState.isPremium;
        }
        if ((n & 0x10000) != 0) {
            string3 = homeUiState.userEmail;
        }
        List<KeepWatchingItem> list9 = list;
        List<EpisodeWithAnime> list10 = list2;
        List<Anime> list11 = list3;
        List<AnimeWithCount> list12 = list4;
        List<AnimeWithCount> list13 = list5;
        List<Anime> list14 = list6;
        List<Anime> list15 = object;
        String string4 = object2;
        List<Anime> list16 = list7;
        boolean bl6 = bl2;
        boolean bl7 = bl3;
        String string5 = string3;
        boolean bl8 = bl5;
        String string6 = string2;
        bl3 = bl4;
        bl2 = bl7;
        boolean bl9 = bl6;
        list7 = list8;
        object2 = list16;
        object = string4;
        list6 = list15;
        list5 = list14;
        list4 = list13;
        list3 = list12;
        list2 = list11;
        list = list10;
        List<KeepWatchingItem> list17 = list9;
        boolean bl10 = bl;
        Intrinsics.checkNotNullParameter(list17, (String)"keepWatching");
        Intrinsics.checkNotNullParameter(list, (String)"episodesRecent");
        Intrinsics.checkNotNullParameter(list2, (String)"animesRecent");
        Intrinsics.checkNotNullParameter(list3, (String)"latinos");
        Intrinsics.checkNotNullParameter(list4, (String)"castellanos");
        Intrinsics.checkNotNullParameter(list5, (String)"mostViewed");
        Intrinsics.checkNotNullParameter(list6, (String)"populars");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"becauseYouWatched");
        Intrinsics.checkNotNullParameter(list7, (String)"newForYou");
        return new HomeUiState(bl10, list17, list, list2, list3, list4, list5, list6, (String)object, (List<Anime>)object2, list7, bl9, bl2, bl3, string6, bl8, string5);
    }

    public final String toString() {
        return "HomeUiState(isLoaded=" + this.isLoaded + ", keepWatching=" + this.keepWatching + ", episodesRecent=" + this.episodesRecent + ", animesRecent=" + this.animesRecent + ", latinos=" + this.latinos + ", castellanos=" + this.castellanos + ", mostViewed=" + this.mostViewed + ", populars=" + this.populars + ", becauseYouWatchedTitle=" + this.becauseYouWatchedTitle + ", becauseYouWatched=" + this.becauseYouWatched + ", newForYou=" + this.newForYou + ", showPopulars=" + this.showPopulars + ", showMostViewed=" + this.showMostViewed + ", isRefreshing=" + this.isRefreshing + ", error=" + this.error + ", isPremium=" + this.isPremium + ", userEmail=" + this.userEmail + ")";
    }

    public final int hashCode() {
        int n = Boolean.hashCode(this.isLoaded);
        n = n * 31 + ((Object)this.keepWatching).hashCode();
        n = n * 31 + ((Object)this.episodesRecent).hashCode();
        n = n * 31 + ((Object)this.animesRecent).hashCode();
        n = n * 31 + ((Object)this.latinos).hashCode();
        n = n * 31 + ((Object)this.castellanos).hashCode();
        n = n * 31 + ((Object)this.mostViewed).hashCode();
        n = n * 31 + ((Object)this.populars).hashCode();
        n = n * 31 + (this.becauseYouWatchedTitle == null ? 0 : this.becauseYouWatchedTitle.hashCode());
        n = n * 31 + ((Object)this.becauseYouWatched).hashCode();
        n = n * 31 + ((Object)this.newForYou).hashCode();
        n = n * 31 + Boolean.hashCode(this.showPopulars);
        n = n * 31 + Boolean.hashCode(this.showMostViewed);
        n = n * 31 + Boolean.hashCode(this.isRefreshing);
        n = n * 31 + (this.error == null ? 0 : this.error.hashCode());
        n = n * 31 + Boolean.hashCode(this.isPremium);
        n = n * 31 + (this.userEmail == null ? 0 : this.userEmail.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        HomeUiState homeUiState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeUiState)) {
            return false;
        }
        homeUiState = homeUiState;
        if (this.isLoaded != homeUiState.isLoaded) {
            return false;
        }
        if (!Intrinsics.areEqual(this.keepWatching, homeUiState.keepWatching)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.episodesRecent, homeUiState.episodesRecent)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.animesRecent, homeUiState.animesRecent)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.latinos, homeUiState.latinos)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.castellanos, homeUiState.castellanos)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.mostViewed, homeUiState.mostViewed)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.populars, homeUiState.populars)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.becauseYouWatchedTitle, (Object)homeUiState.becauseYouWatchedTitle)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.becauseYouWatched, homeUiState.becauseYouWatched)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.newForYou, homeUiState.newForYou)) {
            return false;
        }
        if (this.showPopulars != homeUiState.showPopulars) {
            return false;
        }
        if (this.showMostViewed != homeUiState.showMostViewed) {
            return false;
        }
        if (this.isRefreshing != homeUiState.isRefreshing) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.error, (Object)homeUiState.error)) {
            return false;
        }
        if (this.isPremium != homeUiState.isPremium) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.userEmail, (Object)homeUiState.userEmail);
    }

    public HomeUiState() {
        this(false, null, null, null, null, null, null, null, null, null, null, false, false, false, null, false, null, 131071);
    }
}

