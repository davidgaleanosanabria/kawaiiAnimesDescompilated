package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RailModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/RailItem.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011Ê\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001d"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailItem;", "", "id", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "badge", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailBadge;", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailBadge;)V", "getId", "()Ljava/lang/String;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getLabel", "getBadge", "()Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailBadge;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class RailItem {
    private final String id;
    private final ImageVector icon;
    private final String label;
    private final RailBadge badge;

    @JvmField
    public static final int $stable = 0;

    private String component1() {
        return this.id;
    }

    private ImageVector component2() {
        return this.icon;
    }

    private String component3() {
        return this.label;
    }

    private RailBadge component4() {
        return this.badge;
    }

    private static RailItem copy(String id, ImageVector icon, String label, RailBadge badge) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(label, "label");
        return new RailItem(id, icon, label, badge);
    }

    public final String toString() {
        return "RailItem(id=" + this.id + ", icon=" + this.icon + ", label=" + this.label + ", badge=" + this.badge + ")";
    }

    public final int hashCode() {
        return (((((this.id.hashCode() * 31) + this.icon.hashCode()) * 31) + this.label.hashCode()) * 31) + (this.badge == null ? 0 : this.badge.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RailItem)) {
            return false;
        }
        RailItem railItem = (RailItem) other;
        return Intrinsics.areEqual(this.id, railItem.id) && Intrinsics.areEqual(this.icon, railItem.icon) && Intrinsics.areEqual(this.label, railItem.label) && Intrinsics.areEqual(this.badge, railItem.badge);
    }

    public RailItem(String id, ImageVector icon, String label, RailBadge badge) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(label, "label");
        this.id = id;
        this.icon = icon;
        this.label = label;
        this.badge = badge;
    }

    public /* synthetic */ RailItem(String str, ImageVector imageVector, String str2, RailBadge railBadge, int i) {
        this(str, imageVector, str2, null);
    }

    public final String getId() {
        return this.id;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final RailBadge getBadge() {
        return this.badge;
    }

    private static /* synthetic */ RailItem copy$default$67e8501c(RailItem railItem, String str, ImageVector imageVector, String str2, RailBadge railBadge, int i) {
        if ((i & 1) != 0) {
            str = railItem.id;
        }
        if ((i & 2) != 0) {
            imageVector = railItem.icon;
        }
        if ((i & 4) != 0) {
            str2 = railItem.label;
        }
        if ((i & 8) != 0) {
            railBadge = railItem.badge;
        }
        String str3 = str;
        ImageVector imageVector2 = imageVector;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(str3, "id");
        Intrinsics.checkNotNullParameter(imageVector2, "icon");
        Intrinsics.checkNotNullParameter(str4, "label");
        return new RailItem(str3, imageVector2, str4, railBadge);
    }
}
