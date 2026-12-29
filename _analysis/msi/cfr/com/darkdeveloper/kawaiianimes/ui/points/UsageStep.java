/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.points;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.points.PointsIcon;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0007H\u00c6\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019H\u00d6\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00ca\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/points/UsageStep;", "", "title", "", "description", "tag", "icon", "Lcom/darkdeveloper/kawaiianimes/ui/points/PointsIcon;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/points/PointsIcon;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getTag", "getIcon", "()Lcom/darkdeveloper/kawaiianimes/ui/points/PointsIcon;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class UsageStep {
    private final String title;
    private final String description;
    private final String tag;
    private final PointsIcon icon;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public UsageStep(String title, String description, String tag, PointsIcon icon) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)tag, (String)"tag");
        Intrinsics.checkNotNullParameter((Object)((Object)icon), (String)"icon");
        this.title = var1_1;
        this.description = var2_2;
        this.tag = var3_3;
        this.icon = icon;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getTag() {
        return this.tag;
    }

    public final PointsIcon getIcon() {
        return this.icon;
    }

    private String component1() {
        return this.title;
    }

    private String component2() {
        return this.description;
    }

    private String component3() {
        return this.tag;
    }

    private PointsIcon component4() {
        return this.icon;
    }

    /*
     * WARNING - void declaration
     */
    private static UsageStep copy(String title, String description, String tag, PointsIcon icon) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)tag, (String)"tag");
        Intrinsics.checkNotNullParameter((Object)((Object)icon), (String)"icon");
        return new UsageStep(string2, (String)var1_1, (String)var2_2, (PointsIcon)var3_3);
    }

    private static /* synthetic */ UsageStep copy$default$3480722f(UsageStep object, String string2, String string3, String object2, PointsIcon pointsIcon, int n) {
        if ((n & 1) != 0) {
            string2 = ((UsageStep)object).title;
        }
        if ((n & 2) != 0) {
            string3 = ((UsageStep)object).description;
        }
        if ((n & 4) != 0) {
            object2 = ((UsageStep)object).tag;
        }
        if ((n & 8) != 0) {
            pointsIcon = ((UsageStep)object).icon;
        }
        String string4 = string2;
        String string5 = string3;
        String string6 = object2;
        object2 = pointsIcon;
        string3 = string6;
        string2 = string5;
        object = string4;
        Intrinsics.checkNotNullParameter((Object)string4, (String)"title");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"description");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"tag");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"icon");
        return new UsageStep((String)object, string2, string3, (PointsIcon)((Object)object2));
    }

    public final String toString() {
        return "UsageStep(title=" + this.title + ", description=" + this.description + ", tag=" + this.tag + ", icon=" + this.icon + ")";
    }

    public final int hashCode() {
        int n = this.title.hashCode();
        n = n * 31 + this.description.hashCode();
        n = n * 31 + this.tag.hashCode();
        n = n * 31 + this.icon.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        UsageStep usageStep;
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageStep)) {
            return false;
        }
        usageStep = usageStep;
        if (!Intrinsics.areEqual((Object)this.title, (Object)usageStep.title)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.description, (Object)usageStep.description)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tag, (Object)usageStep.tag)) {
            return false;
        }
        return this.icon == usageStep.icon;
    }
}

