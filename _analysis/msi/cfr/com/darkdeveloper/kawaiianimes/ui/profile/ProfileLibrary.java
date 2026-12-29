/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListType;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileShelf;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0010\u001a\u00020\u0011J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003JI\u0010\u001c\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0014\u0010\u001d\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001f\u001a\u00020 H\u00d6\u0081\u0004J\n\u0010!\u001a\u00020\"H\u00d6\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u000bR\u0011\u0010\u0015\u001a\u00020\u00168F\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0017\u00ca\u0001\f\b$\u0012\b\b%\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006#"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileLibrary;", "", "favorites", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;", "watching", "completed", "watchLater", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getFavorites", "()Ljava/util/List;", "getWatching", "getCompleted", "getWatchLater", "items", "type", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "shelves", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileShelf;", "getShelves", "isEmpty", "", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nProfileLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileLibrary\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n1745#2:127\n1820#2,3:128\n777#2:131\n873#2,2:132\n1945#2,3:134\n*S KotlinDebug\n*F\n+ 1 ProfileLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileLibrary\n*L\n58#1:127\n58#1:128,3\n58#1:131\n58#1:132,2\n60#1:134,3\n*E\n"})
public final class ProfileLibrary {
    private final List<ProfileAnimeItem> favorites;
    private final List<ProfileAnimeItem> watching;
    private final List<ProfileAnimeItem> completed;
    private final List<ProfileAnimeItem> watchLater;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public ProfileLibrary(List<ProfileAnimeItem> favorites, List<ProfileAnimeItem> watching2, List<ProfileAnimeItem> completed, List<ProfileAnimeItem> watchLater) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(favorites, (String)"favorites");
        Intrinsics.checkNotNullParameter(watching2, (String)"watching");
        Intrinsics.checkNotNullParameter(completed, (String)"completed");
        Intrinsics.checkNotNullParameter(watchLater, (String)"watchLater");
        this.favorites = var1_1;
        this.watching = var2_2;
        this.completed = var3_3;
        this.watchLater = watchLater;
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

    /*
     * WARNING - void declaration
     */
    public final List<ProfileAnimeItem> items(ProfileListType type) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
        switch (WhenMappings.$EnumSwitchMapping$0[var1_1.ordinal()]) {
            case 1: {
                return this.favorites;
            }
            case 2: {
                return this.watching;
            }
            case 3: {
                return this.completed;
            }
            case 4: {
                return this.watchLater;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    public final List<ProfileShelf> getShelves() {
        void var1_1;
        Object object;
        Object $this$mapTo$iv$iv;
        Iterable $this$map$iv = (Iterable)ProfileListType.getEntries();
        Object object2 = $this$map$iv;
        Iterable<void> destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
        while ($this$mapTo$iv$iv.hasNext()) {
            void it;
            Object item$iv$iv = $this$mapTo$iv$iv.next();
            object = (ProfileListType)((Object)item$iv$iv);
            item$iv$iv = destination$iv$iv;
            item$iv$iv.add((ProfileShelf)new ProfileShelf((ProfileListType)it, this.items((ProfileListType)it), this.items((ProfileListType)it).size()));
        }
        destination$iv$iv = (List)destination$iv$iv;
        $this$mapTo$iv$iv = destination$iv$iv;
        destination$iv$iv = new ArrayList();
        object2 = object2.iterator();
        while (object2.hasNext()) {
            void var3_3;
            Object element$iv$iv = object2.next();
            object = (ProfileShelf)element$iv$iv;
            if (!(!((Collection)((ProfileShelf)object).getItems()).isEmpty())) continue;
            destination$iv$iv.add(var3_3);
        }
        return (List)var1_1;
    }

    public final boolean isEmpty() {
        Iterable $this$all$iv = (Iterable)ProfileListType.getEntries();
        if (!($this$all$iv instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) {
            Iterator iterator;
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                Object t = iterator.next();
                ProfileListType it = (ProfileListType)((Object)t);
                if (this.items((ProfileListType)((Object)t)).isEmpty()) continue;
                return false;
            }
        }
        return true;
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

    /*
     * WARNING - void declaration
     */
    private static ProfileLibrary copy(List<ProfileAnimeItem> favorites, List<ProfileAnimeItem> watching2, List<ProfileAnimeItem> completed, List<ProfileAnimeItem> watchLater) {
        void var3_3;
        void var2_2;
        void var1_1;
        List<ProfileAnimeItem> list;
        Intrinsics.checkNotNullParameter(favorites, (String)"favorites");
        Intrinsics.checkNotNullParameter(watching2, (String)"watching");
        Intrinsics.checkNotNullParameter(completed, (String)"completed");
        Intrinsics.checkNotNullParameter(watchLater, (String)"watchLater");
        return new ProfileLibrary(list, (List<ProfileAnimeItem>)var1_1, (List<ProfileAnimeItem>)var2_2, (List<ProfileAnimeItem>)var3_3);
    }

    private static /* synthetic */ ProfileLibrary copy$default$80235ea(ProfileLibrary object, List list, List list2, List list3, List list4, int n) {
        if ((n & 1) != 0) {
            list = ((ProfileLibrary)object).favorites;
        }
        if ((n & 2) != 0) {
            list2 = ((ProfileLibrary)object).watching;
        }
        if ((n & 4) != 0) {
            list3 = ((ProfileLibrary)object).completed;
        }
        if ((n & 8) != 0) {
            list4 = ((ProfileLibrary)object).watchLater;
        }
        List<ProfileAnimeItem> list5 = list;
        List<ProfileAnimeItem> list6 = list2;
        List<ProfileAnimeItem> list7 = list3;
        list3 = list4;
        list2 = list7;
        list = list6;
        object = list5;
        Intrinsics.checkNotNullParameter(list5, (String)"favorites");
        Intrinsics.checkNotNullParameter(list, (String)"watching");
        Intrinsics.checkNotNullParameter(list2, (String)"completed");
        Intrinsics.checkNotNullParameter(list3, (String)"watchLater");
        return new ProfileLibrary((List<ProfileAnimeItem>)object, list, list2, list3);
    }

    public final String toString() {
        return "ProfileLibrary(favorites=" + this.favorites + ", watching=" + this.watching + ", completed=" + this.completed + ", watchLater=" + this.watchLater + ")";
    }

    public final int hashCode() {
        int n = ((Object)this.favorites).hashCode();
        n = n * 31 + ((Object)this.watching).hashCode();
        n = n * 31 + ((Object)this.completed).hashCode();
        n = n * 31 + ((Object)this.watchLater).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ProfileLibrary profileLibrary;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileLibrary)) {
            return false;
        }
        profileLibrary = profileLibrary;
        if (!Intrinsics.areEqual(this.favorites, profileLibrary.favorites)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.watching, profileLibrary.watching)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.completed, profileLibrary.completed)) {
            return false;
        }
        return Intrinsics.areEqual(this.watchLater, profileLibrary.watchLater);
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ProfileListType.values().length];
            try {
                nArray[ProfileListType.FAVORITES.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileListType.WATCHING.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileListType.COMPLETED.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileListType.WATCH_LATER.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

