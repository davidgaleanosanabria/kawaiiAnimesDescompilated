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
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\bH\u00c6\u0003J-\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001a\u001a\u00020\bH\u00d6\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u000e\u00ca\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001e"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileShelf;", "", "type", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "items", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;", "total", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;Ljava/util/List;I)V", "getType", "()Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "getItems", "()Ljava/util/List;", "getTotal", "()I", "shown", "getShown", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class ProfileShelf {
    private static Companion Companion;
    private final ProfileListType type;
    private final List<ProfileAnimeItem> items;
    private final int total;
    @JvmField
    public static final int $stable;
    private static int SHELF_LIMIT = 14;

    /*
     * WARNING - void declaration
     */
    public ProfileShelf(ProfileListType type, List<ProfileAnimeItem> items2, int total) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
        Intrinsics.checkNotNullParameter(items2, (String)"items");
        this.type = var1_1;
        this.items = var2_2;
        this.total = var3_3;
    }

    public final ProfileListType getType() {
        return this.type;
    }

    public final List<ProfileAnimeItem> getItems() {
        return this.items;
    }

    public final int getTotal() {
        return this.total;
    }

    public final List<ProfileAnimeItem> getShown() {
        return CollectionsKt.take((Iterable)this.items, (int)14);
    }

    private ProfileListType component1() {
        return this.type;
    }

    private List<ProfileAnimeItem> component2() {
        return this.items;
    }

    private int component3() {
        return this.total;
    }

    /*
     * WARNING - void declaration
     */
    private static ProfileShelf copy(ProfileListType type, List<ProfileAnimeItem> items2, int total) {
        void var2_2;
        void var1_1;
        ProfileListType profileListType;
        Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
        Intrinsics.checkNotNullParameter(items2, (String)"items");
        return new ProfileShelf(profileListType, (List<ProfileAnimeItem>)var1_1, (int)var2_2);
    }

    private static /* synthetic */ ProfileShelf copy$default$68edf64c(ProfileShelf object, ProfileListType object2, List list, int n, int n2) {
        if ((n2 & 1) != 0) {
            object2 = object.type;
        }
        if ((n2 & 2) != 0) {
            list = object.items;
        }
        if ((n2 & 4) != 0) {
            n = object.total;
        }
        ProfileListType profileListType = object2;
        int n3 = n;
        object2 = list;
        object = profileListType;
        Intrinsics.checkNotNullParameter((Object)((Object)profileListType), (String)"type");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"items");
        return new ProfileShelf((ProfileListType)((Object)object), (List<ProfileAnimeItem>)object2, n3);
    }

    public final String toString() {
        return "ProfileShelf(type=" + this.type + ", items=" + this.items + ", total=" + this.total + ")";
    }

    public final int hashCode() {
        int n = this.type.hashCode();
        n = n * 31 + ((Object)this.items).hashCode();
        n = n * 31 + Integer.hashCode(this.total);
        return n;
    }

    public final boolean equals(Object other) {
        ProfileShelf profileShelf;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileShelf)) {
            return false;
        }
        profileShelf = profileShelf;
        if (this.type != profileShelf.type) {
            return false;
        }
        if (!Intrinsics.areEqual(this.items, profileShelf.items)) {
            return false;
        }
        return this.total == profileShelf.total;
    }

    static {
        new Companion(0);
        $stable = 8;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileShelf$Companion;", "", "<init>", "()V", "SHELF_LIMIT", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

