package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileShelf.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eÊ\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileShelf;", "", "type", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "items", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;", "total", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;Ljava/util/List;I)V", "getType", "()Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "getItems", "()Ljava/util/List;", "getTotal", "()I", "shown", "getShown", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ProfileShelf {
    private static Companion Companion;
    private final ProfileListType type;
    private final List<ProfileAnimeItem> items;
    private final int total;

    @JvmField
    public static final int $stable;
    private static int SHELF_LIMIT = 14;

    private ProfileListType component1() {
        return this.type;
    }

    private List<ProfileAnimeItem> component2() {
        return this.items;
    }

    private int component3() {
        return this.total;
    }

    private static ProfileShelf copy(ProfileListType type, List<ProfileAnimeItem> items, int total) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(items, "items");
        return new ProfileShelf(type, items, total);
    }

    public final String toString() {
        return "ProfileShelf(type=" + this.type + ", items=" + this.items + ", total=" + this.total + ")";
    }

    public final int hashCode() {
        return (((this.type.hashCode() * 31) + this.items.hashCode()) * 31) + Integer.hashCode(this.total);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileShelf)) {
            return false;
        }
        ProfileShelf profileShelf = (ProfileShelf) other;
        return this.type == profileShelf.type && Intrinsics.areEqual(this.items, profileShelf.items) && this.total == profileShelf.total;
    }

    static {
        new Companion((byte) 0);
        $stable = 8;
    }

    public ProfileShelf(ProfileListType type, List<ProfileAnimeItem> list, int total) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(list, "items");
        this.type = type;
        this.items = list;
        this.total = total;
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
        return CollectionsKt.take(this.items, 14);
    }

    /* JADX INFO: compiled from: ProfileLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileShelf$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileShelf$Companion;", "", "<init>", "()V", "SHELF_LIMIT", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }
    }

    private static /* synthetic */ ProfileShelf copy$default$68edf64c(ProfileShelf profileShelf, ProfileListType profileListType, List list, int i, int i2) {
        if ((i2 & 1) != 0) {
            profileListType = profileShelf.type;
        }
        if ((i2 & 2) != 0) {
            list = profileShelf.items;
        }
        if ((i2 & 4) != 0) {
            i = profileShelf.total;
        }
        ProfileListType profileListType2 = profileListType;
        List list2 = list;
        Intrinsics.checkNotNullParameter(profileListType2, "type");
        Intrinsics.checkNotNullParameter(list2, "items");
        return new ProfileShelf(profileListType2, list2, i);
    }
}
