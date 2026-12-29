/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.darkdeveloper.kawaiianimes.ui.navigation.RailBadge;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u00c6\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bH\u00d6\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00ca\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailItem;", "", "id", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "badge", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailBadge;", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailBadge;)V", "getId", "()Ljava/lang/String;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getLabel", "getBadge", "()Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailBadge;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class RailItem {
    private final String id;
    private final ImageVector icon;
    private final String label;
    private final RailBadge badge;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public RailItem(String id, ImageVector icon, String label, RailBadge badge) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)icon, (String)"icon");
        Intrinsics.checkNotNullParameter((Object)label, (String)"label");
        this.id = var1_1;
        this.icon = var2_2;
        this.label = var3_3;
        this.badge = badge;
    }

    public /* synthetic */ RailItem(String string2, ImageVector imageVector, String string3, RailBadge railBadge, int n) {
        this(string2, imageVector, string3, null);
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

    /*
     * WARNING - void declaration
     */
    private static RailItem copy(String id, ImageVector icon, String label, RailBadge badge) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)icon, (String)"icon");
        Intrinsics.checkNotNullParameter((Object)label, (String)"label");
        return new RailItem(string2, (ImageVector)var1_1, (String)var2_2, (RailBadge)var3_3);
    }

    private static /* synthetic */ RailItem copy$default$67e8501c(RailItem object, String string2, ImageVector object2, String object3, RailBadge railBadge, int n) {
        if ((n & 1) != 0) {
            string2 = ((RailItem)object).id;
        }
        if ((n & 2) != 0) {
            object2 = ((RailItem)object).icon;
        }
        if ((n & 4) != 0) {
            object3 = ((RailItem)object).label;
        }
        if ((n & 8) != 0) {
            railBadge = ((RailItem)object).badge;
        }
        String string3 = string2;
        ImageVector imageVector = object2;
        String string4 = object3;
        object3 = railBadge;
        object2 = string4;
        string2 = imageVector;
        object = string3;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"id");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"icon");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"label");
        return new RailItem((String)object, (ImageVector)string2, (String)object2, (RailBadge)object3);
    }

    public final String toString() {
        return "RailItem(id=" + this.id + ", icon=" + this.icon + ", label=" + this.label + ", badge=" + this.badge + ")";
    }

    public final int hashCode() {
        int n = this.id.hashCode();
        n = n * 31 + this.icon.hashCode();
        n = n * 31 + this.label.hashCode();
        n = n * 31 + (this.badge == null ? 0 : this.badge.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        RailItem railItem;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RailItem)) {
            return false;
        }
        railItem = railItem;
        if (!Intrinsics.areEqual((Object)this.id, (Object)railItem.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.icon, (Object)railItem.icon)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.label, (Object)railItem.label)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.badge, (Object)railItem.badge);
    }
}

