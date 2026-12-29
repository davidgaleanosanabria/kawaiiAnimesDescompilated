package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileUiState.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0014HÆ\u0003J§\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001J\u0014\u00104\u001a\u00020\u00052\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00106\u001a\u00020\bHÖ\u0081\u0004J\n\u00107\u001a\u00020\u0014HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0019R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%Ê\u0001\f\b9\u0012\b\b:\u0012\u0004\b\u0003\u0010\u0000¨\u00068"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileUiState;", "", "user", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "isLoggedIn", "", "isLoading", "favoritesCount", "", "watchingCount", "viewsCount", "watchLaterCount", "favorites", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;", "watching", "views", "watchLater", "isEditingName", "editError", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;ZZIIIILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;)V", "getUser", "()Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "()Z", "getFavoritesCount", "()I", "getWatchingCount", "getViewsCount", "getWatchLaterCount", "getFavorites", "()Ljava/util/List;", "getWatching", "getViews", "getWatchLater", "getEditError", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ProfileUiState {
    private final User user;
    private final boolean isLoggedIn;
    private final boolean isLoading;
    private final int favoritesCount;
    private final int watchingCount;
    private final int viewsCount;
    private final int watchLaterCount;
    private final List<ProfileAnimeItem> favorites;
    private final List<ProfileAnimeItem> watching;
    private final List<ProfileAnimeItem> views;
    private final List<ProfileAnimeItem> watchLater;
    private final boolean isEditingName;
    private final String editError;

    @JvmField
    public static final int $stable = User.$stable;

    private User component1() {
        return this.user;
    }

    private boolean component2() {
        return this.isLoggedIn;
    }

    private boolean component3() {
        return this.isLoading;
    }

    private int component4() {
        return this.favoritesCount;
    }

    private int component5() {
        return this.watchingCount;
    }

    private int component6() {
        return this.viewsCount;
    }

    private int component7() {
        return this.watchLaterCount;
    }

    private List<ProfileAnimeItem> component8() {
        return this.favorites;
    }

    private List<ProfileAnimeItem> component9() {
        return this.watching;
    }

    private List<ProfileAnimeItem> component10() {
        return this.views;
    }

    private List<ProfileAnimeItem> component11() {
        return this.watchLater;
    }

    private boolean component12() {
        return this.isEditingName;
    }

    private String component13() {
        return this.editError;
    }

    private static ProfileUiState copy(User user, boolean isLoggedIn, boolean isLoading, int favoritesCount, int watchingCount, int viewsCount, int watchLaterCount, List<ProfileAnimeItem> favorites, List<ProfileAnimeItem> watching, List<ProfileAnimeItem> views, List<ProfileAnimeItem> watchLater, boolean isEditingName, String editError) {
        Intrinsics.checkNotNullParameter(favorites, "favorites");
        Intrinsics.checkNotNullParameter(watching, "watching");
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(watchLater, "watchLater");
        return new ProfileUiState(user, isLoggedIn, isLoading, favoritesCount, watchingCount, viewsCount, watchLaterCount, favorites, watching, views, watchLater, isEditingName, editError);
    }

    public final String toString() {
        return "ProfileUiState(user=" + this.user + ", isLoggedIn=" + this.isLoggedIn + ", isLoading=" + this.isLoading + ", favoritesCount=" + this.favoritesCount + ", watchingCount=" + this.watchingCount + ", viewsCount=" + this.viewsCount + ", watchLaterCount=" + this.watchLaterCount + ", favorites=" + this.favorites + ", watching=" + this.watching + ", views=" + this.views + ", watchLater=" + this.watchLater + ", isEditingName=" + this.isEditingName + ", editError=" + this.editError + ")";
    }

    public final int hashCode() {
        return ((((((((((((((((((((((((this.user == null ? 0 : this.user.hashCode()) * 31) + Boolean.hashCode(this.isLoggedIn)) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Integer.hashCode(this.favoritesCount)) * 31) + Integer.hashCode(this.watchingCount)) * 31) + Integer.hashCode(this.viewsCount)) * 31) + Integer.hashCode(this.watchLaterCount)) * 31) + this.favorites.hashCode()) * 31) + this.watching.hashCode()) * 31) + this.views.hashCode()) * 31) + this.watchLater.hashCode()) * 31) + Boolean.hashCode(this.isEditingName)) * 31) + (this.editError == null ? 0 : this.editError.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileUiState)) {
            return false;
        }
        ProfileUiState profileUiState = (ProfileUiState) other;
        return Intrinsics.areEqual(this.user, profileUiState.user) && this.isLoggedIn == profileUiState.isLoggedIn && this.isLoading == profileUiState.isLoading && this.favoritesCount == profileUiState.favoritesCount && this.watchingCount == profileUiState.watchingCount && this.viewsCount == profileUiState.viewsCount && this.watchLaterCount == profileUiState.watchLaterCount && Intrinsics.areEqual(this.favorites, profileUiState.favorites) && Intrinsics.areEqual(this.watching, profileUiState.watching) && Intrinsics.areEqual(this.views, profileUiState.views) && Intrinsics.areEqual(this.watchLater, profileUiState.watchLater) && this.isEditingName == profileUiState.isEditingName && Intrinsics.areEqual(this.editError, profileUiState.editError);
    }

    public ProfileUiState() {
        this(null, false, false, 0, 0, 0, 0, null, null, null, null, false, null, 8191);
    }

    private ProfileUiState(User user, boolean isLoggedIn, boolean isLoading, int favoritesCount, int watchingCount, int viewsCount, int watchLaterCount, List<ProfileAnimeItem> list, List<ProfileAnimeItem> list2, List<ProfileAnimeItem> list3, List<ProfileAnimeItem> list4, boolean isEditingName, String editError) {
        Intrinsics.checkNotNullParameter(list, "favorites");
        Intrinsics.checkNotNullParameter(list2, "watching");
        Intrinsics.checkNotNullParameter(list3, "views");
        Intrinsics.checkNotNullParameter(list4, "watchLater");
        this.user = user;
        this.isLoggedIn = isLoggedIn;
        this.isLoading = isLoading;
        this.favoritesCount = favoritesCount;
        this.watchingCount = watchingCount;
        this.viewsCount = viewsCount;
        this.watchLaterCount = watchLaterCount;
        this.favorites = list;
        this.watching = list2;
        this.views = list3;
        this.watchLater = list4;
        this.isEditingName = isEditingName;
        this.editError = editError;
    }

    public /* synthetic */ ProfileUiState(User user, boolean z, boolean z2, int i, int i2, int i3, int i4, List list, List list2, List list3, List list4, boolean z3, String str, int i5) {
        this((i5 & 1) != 0 ? null : user, (i5 & 2) != 0 ? false : z, (i5 & 4) != 0 ? false : z2, (i5 & 8) != 0 ? 0 : i, (i5 & 16) != 0 ? 0 : i2, (i5 & 32) != 0 ? 0 : i3, (i5 & 64) != 0 ? 0 : i4, (i5 & 128) != 0 ? CollectionsKt.emptyList() : list, (i5 & 256) != 0 ? CollectionsKt.emptyList() : list2, (i5 & 512) != 0 ? CollectionsKt.emptyList() : list3, (i5 & 1024) != 0 ? CollectionsKt.emptyList() : list4, false, null);
    }

    public final User getUser() {
        return this.user;
    }

    public final boolean isLoggedIn() {
        return this.isLoggedIn;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final int getFavoritesCount() {
        return this.favoritesCount;
    }

    public final int getWatchingCount() {
        return this.watchingCount;
    }

    public final int getViewsCount() {
        return this.viewsCount;
    }

    public final int getWatchLaterCount() {
        return this.watchLaterCount;
    }

    public final List<ProfileAnimeItem> getFavorites() {
        return this.favorites;
    }

    public final List<ProfileAnimeItem> getWatching() {
        return this.watching;
    }

    public final List<ProfileAnimeItem> getViews() {
        return this.views;
    }

    public final List<ProfileAnimeItem> getWatchLater() {
        return this.watchLater;
    }

    private boolean isEditingName() {
        return this.isEditingName;
    }

    private String getEditError() {
        return this.editError;
    }

    private static /* synthetic */ ProfileUiState copy$default$7e63a282(ProfileUiState profileUiState, User user, boolean z, boolean z2, int i, int i2, int i3, int i4, List list, List list2, List list3, List list4, boolean z3, String str, int i5) {
        if ((i5 & 1) != 0) {
            user = profileUiState.user;
        }
        if ((i5 & 2) != 0) {
            z = profileUiState.isLoggedIn;
        }
        if ((i5 & 4) != 0) {
            z2 = profileUiState.isLoading;
        }
        if ((i5 & 8) != 0) {
            i = profileUiState.favoritesCount;
        }
        if ((i5 & 16) != 0) {
            i2 = profileUiState.watchingCount;
        }
        if ((i5 & 32) != 0) {
            i3 = profileUiState.viewsCount;
        }
        if ((i5 & 64) != 0) {
            i4 = profileUiState.watchLaterCount;
        }
        if ((i5 & 128) != 0) {
            list = profileUiState.favorites;
        }
        if ((i5 & 256) != 0) {
            list2 = profileUiState.watching;
        }
        if ((i5 & 512) != 0) {
            list3 = profileUiState.views;
        }
        if ((i5 & 1024) != 0) {
            list4 = profileUiState.watchLater;
        }
        if ((i5 & 2048) != 0) {
            z3 = profileUiState.isEditingName;
        }
        if ((i5 & 4096) != 0) {
            str = profileUiState.editError;
        }
        List list5 = list;
        List list6 = list2;
        List list7 = list3;
        List list8 = list4;
        Intrinsics.checkNotNullParameter(list5, "favorites");
        Intrinsics.checkNotNullParameter(list6, "watching");
        Intrinsics.checkNotNullParameter(list7, "views");
        Intrinsics.checkNotNullParameter(list8, "watchLater");
        return new ProfileUiState(user, z, z2, i, i2, i3, i4, list5, list6, list7, list8, z3, str);
    }
}
