package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProfileLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileLibrary.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0010\u001a\u00020\u0011J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000bR\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0017Ê\u0001\f\b$\u0012\b\b%\u0012\u0004\b\u0003\u0010\u0002¨\u0006#"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileLibrary;", "", "favorites", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;", "watching", "completed", "watchLater", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getFavorites", "()Ljava/util/List;", "getWatching", "getCompleted", "getWatchLater", "items", "type", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "shelves", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileShelf;", "getShelves", "isEmpty", "", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nProfileLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileLibrary\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n1745#2:127\n1820#2,3:128\n777#2:131\n873#2,2:132\n1945#2,3:134\n*S KotlinDebug\n*F\n+ 1 ProfileLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileLibrary\n*L\n58#1:127\n58#1:128,3\n58#1:131\n58#1:132,2\n60#1:134,3\n*E\n"})
public final /* data */ class ProfileLibrary {
    private final List<ProfileAnimeItem> favorites;
    private final List<ProfileAnimeItem> watching;
    private final List<ProfileAnimeItem> completed;
    private final List<ProfileAnimeItem> watchLater;

    @JvmField
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ProfileLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileLibrary$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProfileListType.values().length];
            try {
                iArr[ProfileListType.FAVORITES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProfileListType.WATCHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProfileListType.COMPLETED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProfileListType.WATCH_LATER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private List<ProfileAnimeItem> component1() {
        return this.favorites;
    }

    private List<ProfileAnimeItem> component2() {
        return this.watching;
    }

    private List<ProfileAnimeItem> component3() {
        return this.completed;
    }

    private List<ProfileAnimeItem> component4() {
        return this.watchLater;
    }

    private static ProfileLibrary copy(List<ProfileAnimeItem> favorites, List<ProfileAnimeItem> watching, List<ProfileAnimeItem> completed, List<ProfileAnimeItem> watchLater) {
        Intrinsics.checkNotNullParameter(favorites, "favorites");
        Intrinsics.checkNotNullParameter(watching, "watching");
        Intrinsics.checkNotNullParameter(completed, "completed");
        Intrinsics.checkNotNullParameter(watchLater, "watchLater");
        return new ProfileLibrary(favorites, watching, completed, watchLater);
    }

    public final String toString() {
        return "ProfileLibrary(favorites=" + this.favorites + ", watching=" + this.watching + ", completed=" + this.completed + ", watchLater=" + this.watchLater + ")";
    }

    public final int hashCode() {
        return (((((this.favorites.hashCode() * 31) + this.watching.hashCode()) * 31) + this.completed.hashCode()) * 31) + this.watchLater.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileLibrary)) {
            return false;
        }
        ProfileLibrary profileLibrary = (ProfileLibrary) other;
        return Intrinsics.areEqual(this.favorites, profileLibrary.favorites) && Intrinsics.areEqual(this.watching, profileLibrary.watching) && Intrinsics.areEqual(this.completed, profileLibrary.completed) && Intrinsics.areEqual(this.watchLater, profileLibrary.watchLater);
    }

    public ProfileLibrary(List<ProfileAnimeItem> list, List<ProfileAnimeItem> list2, List<ProfileAnimeItem> list3, List<ProfileAnimeItem> list4) {
        Intrinsics.checkNotNullParameter(list, "favorites");
        Intrinsics.checkNotNullParameter(list2, "watching");
        Intrinsics.checkNotNullParameter(list3, "completed");
        Intrinsics.checkNotNullParameter(list4, "watchLater");
        this.favorites = list;
        this.watching = list2;
        this.completed = list3;
        this.watchLater = list4;
    }

    public final List<ProfileAnimeItem> getFavorites() {
        return this.favorites;
    }

    public final List<ProfileAnimeItem> getWatching() {
        return this.watching;
    }

    public final List<ProfileAnimeItem> getCompleted() {
        return this.completed;
    }

    public final List<ProfileAnimeItem> getWatchLater() {
        return this.watchLater;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final List<ProfileAnimeItem> items(ProfileListType type) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                return this.favorites;
            case 2:
                return this.watching;
            case 3:
                return this.completed;
            case 4:
                return this.watchLater;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final List<ProfileShelf> getShelves() {
        Iterable $this$map$iv = ProfileListType.getEntries();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ProfileListType it = (ProfileListType) item$iv$iv;
            destination$iv$iv.add(new ProfileShelf(it, items(it), items(it).size()));
        }
        Iterable $this$filterTo$iv$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (!((ProfileShelf) element$iv$iv).getItems().isEmpty()) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv2;
    }

    public final boolean isEmpty() {
        Iterable<ProfileListType> $this$all$iv = ProfileListType.getEntries();
        if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
            for (ProfileListType it : $this$all$iv) {
                if (!items(it).isEmpty()) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    private static /* synthetic */ ProfileLibrary copy$default$80235ea(ProfileLibrary profileLibrary, List list, List list2, List list3, List list4, int i) {
        if ((i & 1) != 0) {
            list = profileLibrary.favorites;
        }
        if ((i & 2) != 0) {
            list2 = profileLibrary.watching;
        }
        if ((i & 4) != 0) {
            list3 = profileLibrary.completed;
        }
        if ((i & 8) != 0) {
            list4 = profileLibrary.watchLater;
        }
        List list5 = list;
        List list6 = list2;
        List list7 = list3;
        List list8 = list4;
        Intrinsics.checkNotNullParameter(list5, "favorites");
        Intrinsics.checkNotNullParameter(list6, "watching");
        Intrinsics.checkNotNullParameter(list7, "completed");
        Intrinsics.checkNotNullParameter(list8, "watchLater");
        return new ProfileLibrary(list5, list6, list7, list8);
    }
}
