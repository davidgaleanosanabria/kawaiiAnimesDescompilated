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
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u00a5\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010'\u001a\u00020\u0005H\u00c6\u0003J\t\u0010(\u001a\u00020\u0005H\u00c6\u0003J\t\u0010)\u001a\u00020\bH\u00c6\u0003J\t\u0010*\u001a\u00020\bH\u00c6\u0003J\t\u0010+\u001a\u00020\bH\u00c6\u0003J\t\u0010,\u001a\u00020\bH\u00c6\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u00c6\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u00c6\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u00c6\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u00c6\u0003J\t\u00101\u001a\u00020\u0005H\u00c6\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0014H\u00c6\u0003J\u00a7\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u00c6\u0001J\u0014\u00104\u001a\u00020\u00052\b\u00105\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u00106\u001a\u00020\bH\u00d6\u0081\u0004J\n\u00107\u001a\u00020\u0014H\u00d6\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\n\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0011\u0010\u0012\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0019R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%\u00ca\u0001\f\b9\u0012\b\b:\u0012\u0004\b\u0003\u0010\u0000\u00a8\u00068"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileUiState;", "", "user", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "isLoggedIn", "", "isLoading", "favoritesCount", "", "watchingCount", "viewsCount", "watchLaterCount", "favorites", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;", "watching", "views", "watchLater", "isEditingName", "editError", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;ZZIIIILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;)V", "getUser", "()Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "()Z", "getFavoritesCount", "()I", "getWatchingCount", "getViewsCount", "getWatchLaterCount", "getFavorites", "()Ljava/util/List;", "getWatching", "getViews", "getWatchLater", "getEditError", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class ProfileUiState {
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

    /*
     * WARNING - void declaration
     */
    private ProfileUiState(User user, boolean isLoggedIn, boolean isLoading, int favoritesCount, int watchingCount, int viewsCount, int watchLaterCount, List<ProfileAnimeItem> favorites, List<ProfileAnimeItem> watching2, List<ProfileAnimeItem> views, List<ProfileAnimeItem> watchLater, boolean isEditingName, String editError) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(favorites, (String)"favorites");
        Intrinsics.checkNotNullParameter(watching2, (String)"watching");
        Intrinsics.checkNotNullParameter(views, (String)"views");
        Intrinsics.checkNotNullParameter(watchLater, (String)"watchLater");
        this.user = var1_1;
        this.isLoggedIn = var2_2;
        this.isLoading = var3_3;
        this.favoritesCount = favoritesCount;
        this.watchingCount = watchingCount;
        this.viewsCount = viewsCount;
        this.watchLaterCount = watchLaterCount;
        this.favorites = favorites;
        this.watching = watching2;
        this.views = views;
        this.watchLater = watchLater;
        this.isEditingName = isEditingName;
        this.editError = editError;
    }

    public /* synthetic */ ProfileUiState(User user, boolean bl, boolean bl2, int n, int n2, int n3, int n4, List list, List list2, List list3, List list4, boolean bl3, String string2, int n5) {
        if ((n5 & 1) != 0) {
            user = null;
        }
        if ((n5 & 2) != 0) {
            bl = false;
        }
        if ((n5 & 4) != 0) {
            bl2 = false;
        }
        if ((n5 & 8) != 0) {
            n = 0;
        }
        if ((n5 & 0x10) != 0) {
            n2 = 0;
        }
        if ((n5 & 0x20) != 0) {
            n3 = 0;
        }
        if ((n5 & 0x40) != 0) {
            n4 = 0;
        }
        if ((n5 & 0x80) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n5 & 0x100) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        if ((n5 & 0x200) != 0) {
            list3 = CollectionsKt.emptyList();
        }
        if ((n5 & 0x400) != 0) {
            list4 = CollectionsKt.emptyList();
        }
        this(user, bl, bl2, n, n2, n3, n4, list, list2, list3, list4, false, null);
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

    /*
     * WARNING - void declaration
     */
    private static ProfileUiState copy(User user, boolean isLoggedIn, boolean isLoading, int favoritesCount, int watchingCount, int viewsCount, int watchLaterCount, List<ProfileAnimeItem> favorites, List<ProfileAnimeItem> watching2, List<ProfileAnimeItem> views, List<ProfileAnimeItem> watchLater, boolean isEditingName, String editError) {
        void var3_3;
        void var2_2;
        void var1_1;
        User user2;
        Intrinsics.checkNotNullParameter(favorites, (String)"favorites");
        Intrinsics.checkNotNullParameter(watching2, (String)"watching");
        Intrinsics.checkNotNullParameter(views, (String)"views");
        Intrinsics.checkNotNullParameter(watchLater, (String)"watchLater");
        return new ProfileUiState(user2, (boolean)var1_1, (boolean)var2_2, (int)var3_3, watchingCount, viewsCount, watchLaterCount, favorites, watching2, views, watchLater, isEditingName, editError);
    }

    /*
     * WARNING - void declaration
     */
    private static /* synthetic */ ProfileUiState copy$default$7e63a282(ProfileUiState object, User user, boolean bl, boolean bl2, int n, int n2, int n3, int n4, List list, List list2, List list3, List list4, boolean bl3, String string2, int n5) {
        String string3;
        boolean bl4;
        List<ProfileAnimeItem> list5;
        List<ProfileAnimeItem> list6;
        List<ProfileAnimeItem> list7;
        List<ProfileAnimeItem> list8;
        int n6;
        int n7;
        int n8;
        int n9;
        boolean bl5;
        void var14_20;
        if ((var14_20 & 1) != 0) {
            user = ((ProfileUiState)object).user;
        }
        if ((var14_20 & 2) != 0) {
            bl = ((ProfileUiState)object).isLoggedIn;
        }
        if ((var14_20 & 4) != 0) {
            bl5 = ((ProfileUiState)object).isLoading;
        }
        if ((var14_20 & 8) != 0) {
            n9 = ((ProfileUiState)object).favoritesCount;
        }
        if ((var14_20 & 0x10) != 0) {
            n8 = ((ProfileUiState)object).watchingCount;
        }
        if ((var14_20 & 0x20) != 0) {
            n7 = ((ProfileUiState)object).viewsCount;
        }
        if ((var14_20 & 0x40) != 0) {
            n6 = ((ProfileUiState)object).watchLaterCount;
        }
        if ((var14_20 & 0x80) != 0) {
            list8 = ((ProfileUiState)object).favorites;
        }
        if ((var14_20 & 0x100) != 0) {
            list7 = ((ProfileUiState)object).watching;
        }
        if ((var14_20 & 0x200) != 0) {
            list6 = ((ProfileUiState)object).views;
        }
        if ((var14_20 & 0x400) != 0) {
            list5 = ((ProfileUiState)object).watchLater;
        }
        if ((var14_20 & 0x800) != 0) {
            bl4 = ((ProfileUiState)object).isEditingName;
        }
        if ((var14_20 & 0x1000) != 0) {
            string3 = ((ProfileUiState)object).editError;
        }
        boolean bl6 = bl;
        int n10 = n9;
        int n11 = n8;
        int n12 = n7;
        List<ProfileAnimeItem> list9 = list8;
        List<ProfileAnimeItem> list10 = list7;
        List<ProfileAnimeItem> list11 = list6;
        String string4 = string3;
        boolean bl7 = bl4;
        list6 = list5;
        list7 = list11;
        list8 = list10;
        List<ProfileAnimeItem> list12 = list9;
        n7 = n6;
        n8 = n12;
        n9 = n11;
        int n13 = n10;
        bl = bl5;
        boolean bl72 = bl6;
        object = user;
        Intrinsics.checkNotNullParameter(list12, (String)"favorites");
        Intrinsics.checkNotNullParameter(list8, (String)"watching");
        Intrinsics.checkNotNullParameter(list7, (String)"views");
        Intrinsics.checkNotNullParameter(list6, (String)"watchLater");
        return new ProfileUiState((User)object, bl72, bl, n13, n9, n8, n7, list12, list8, list7, list6, bl7, string4);
    }

    public final String toString() {
        return "ProfileUiState(user=" + this.user + ", isLoggedIn=" + this.isLoggedIn + ", isLoading=" + this.isLoading + ", favoritesCount=" + this.favoritesCount + ", watchingCount=" + this.watchingCount + ", viewsCount=" + this.viewsCount + ", watchLaterCount=" + this.watchLaterCount + ", favorites=" + this.favorites + ", watching=" + this.watching + ", views=" + this.views + ", watchLater=" + this.watchLater + ", isEditingName=" + this.isEditingName + ", editError=" + this.editError + ")";
    }

    public final int hashCode() {
        int n = this.user == null ? 0 : this.user.hashCode();
        n = n * 31 + Boolean.hashCode(this.isLoggedIn);
        n = n * 31 + Boolean.hashCode(this.isLoading);
        n = n * 31 + Integer.hashCode(this.favoritesCount);
        n = n * 31 + Integer.hashCode(this.watchingCount);
        n = n * 31 + Integer.hashCode(this.viewsCount);
        n = n * 31 + Integer.hashCode(this.watchLaterCount);
        n = n * 31 + ((Object)this.favorites).hashCode();
        n = n * 31 + ((Object)this.watching).hashCode();
        n = n * 31 + ((Object)this.views).hashCode();
        n = n * 31 + ((Object)this.watchLater).hashCode();
        n = n * 31 + Boolean.hashCode(this.isEditingName);
        n = n * 31 + (this.editError == null ? 0 : this.editError.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        ProfileUiState profileUiState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileUiState)) {
            return false;
        }
        profileUiState = profileUiState;
        if (!Intrinsics.areEqual((Object)this.user, (Object)profileUiState.user)) {
            return false;
        }
        if (this.isLoggedIn != profileUiState.isLoggedIn) {
            return false;
        }
        if (this.isLoading != profileUiState.isLoading) {
            return false;
        }
        if (this.favoritesCount != profileUiState.favoritesCount) {
            return false;
        }
        if (this.watchingCount != profileUiState.watchingCount) {
            return false;
        }
        if (this.viewsCount != profileUiState.viewsCount) {
            return false;
        }
        if (this.watchLaterCount != profileUiState.watchLaterCount) {
            return false;
        }
        if (!Intrinsics.areEqual(this.favorites, profileUiState.favorites)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.watching, profileUiState.watching)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.views, profileUiState.views)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.watchLater, profileUiState.watchLater)) {
            return false;
        }
        if (this.isEditingName != profileUiState.isEditingName) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.editError, (Object)profileUiState.editError);
    }

    public ProfileUiState() {
        this(null, false, false, 0, 0, 0, 0, null, null, null, null, false, null, 8191);
    }
}

