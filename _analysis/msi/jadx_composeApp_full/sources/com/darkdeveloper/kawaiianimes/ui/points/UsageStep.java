package com.darkdeveloper.kawaiianimes.ui.points;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PointsLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/UsageStep.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fÊ\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/points/UsageStep;", "", "title", "", "description", "tag", "icon", "Lcom/darkdeveloper/kawaiianimes/ui/points/PointsIcon;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/points/PointsIcon;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getTag", "getIcon", "()Lcom/darkdeveloper/kawaiianimes/ui/points/PointsIcon;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class UsageStep {
    private final String title;
    private final String description;
    private final String tag;
    private final PointsIcon icon;

    @JvmField
    public static final int $stable = 0;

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

    private static UsageStep copy(String title, String description, String tag, PointsIcon icon) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new UsageStep(title, description, tag, icon);
    }

    public final String toString() {
        return "UsageStep(title=" + this.title + ", description=" + this.description + ", tag=" + this.tag + ", icon=" + this.icon + ")";
    }

    public final int hashCode() {
        return (((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.tag.hashCode()) * 31) + this.icon.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageStep)) {
            return false;
        }
        UsageStep usageStep = (UsageStep) other;
        return Intrinsics.areEqual(this.title, usageStep.title) && Intrinsics.areEqual(this.description, usageStep.description) && Intrinsics.areEqual(this.tag, usageStep.tag) && this.icon == usageStep.icon;
    }

    public UsageStep(String title, String description, String tag, PointsIcon icon) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.title = title;
        this.description = description;
        this.tag = tag;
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

    private static /* synthetic */ UsageStep copy$default$3480722f(UsageStep usageStep, String str, String str2, String str3, PointsIcon pointsIcon, int i) {
        if ((i & 1) != 0) {
            str = usageStep.title;
        }
        if ((i & 2) != 0) {
            str2 = usageStep.description;
        }
        if ((i & 4) != 0) {
            str3 = usageStep.tag;
        }
        if ((i & 8) != 0) {
            pointsIcon = usageStep.icon;
        }
        String str4 = str;
        String str5 = str2;
        String str6 = str3;
        PointsIcon pointsIcon2 = pointsIcon;
        Intrinsics.checkNotNullParameter(str4, "title");
        Intrinsics.checkNotNullParameter(str5, "description");
        Intrinsics.checkNotNullParameter(str6, "tag");
        Intrinsics.checkNotNullParameter(pointsIcon2, "icon");
        return new UsageStep(str4, str5, str6, pointsIcon2);
    }
}
