package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfilePremiumCard.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/PremiumBenefit.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fÊ\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/PremiumBenefit;", "", "shortName", "", "title", "detail", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;)V", "getShortName", "()Ljava/lang/String;", "getTitle", "getDetail", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class PremiumBenefit {
    private final String shortName;
    private final String title;
    private final String detail;
    private final ImageVector icon;

    @JvmField
    private static int $stable;

    private String component1() {
        return this.shortName;
    }

    private String component2() {
        return this.title;
    }

    private String component3() {
        return this.detail;
    }

    private ImageVector component4() {
        return this.icon;
    }

    private static PremiumBenefit copy(String shortName, String title, String detail, ImageVector icon) {
        Intrinsics.checkNotNullParameter(shortName, "shortName");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new PremiumBenefit(shortName, title, detail, icon);
    }

    public final String toString() {
        return "PremiumBenefit(shortName=" + this.shortName + ", title=" + this.title + ", detail=" + this.detail + ", icon=" + this.icon + ")";
    }

    public final int hashCode() {
        return (((((this.shortName.hashCode() * 31) + this.title.hashCode()) * 31) + this.detail.hashCode()) * 31) + this.icon.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremiumBenefit)) {
            return false;
        }
        PremiumBenefit premiumBenefit = (PremiumBenefit) other;
        return Intrinsics.areEqual(this.shortName, premiumBenefit.shortName) && Intrinsics.areEqual(this.title, premiumBenefit.title) && Intrinsics.areEqual(this.detail, premiumBenefit.detail) && Intrinsics.areEqual(this.icon, premiumBenefit.icon);
    }

    public PremiumBenefit(String shortName, String title, String detail, ImageVector icon) {
        Intrinsics.checkNotNullParameter(shortName, "shortName");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.shortName = shortName;
        this.title = title;
        this.detail = detail;
        this.icon = icon;
    }

    public final String getShortName() {
        return this.shortName;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    private static /* synthetic */ PremiumBenefit copy$default$7b0e49a7(PremiumBenefit premiumBenefit, String str, String str2, String str3, ImageVector imageVector, int i) {
        if ((i & 1) != 0) {
            str = premiumBenefit.shortName;
        }
        if ((i & 2) != 0) {
            str2 = premiumBenefit.title;
        }
        if ((i & 4) != 0) {
            str3 = premiumBenefit.detail;
        }
        if ((i & 8) != 0) {
            imageVector = premiumBenefit.icon;
        }
        String str4 = str;
        String str5 = str2;
        String str6 = str3;
        ImageVector imageVector2 = imageVector;
        Intrinsics.checkNotNullParameter(str4, "shortName");
        Intrinsics.checkNotNullParameter(str5, "title");
        Intrinsics.checkNotNullParameter(str6, "detail");
        Intrinsics.checkNotNullParameter(imageVector2, "icon");
        return new PremiumBenefit(str4, str5, str6, imageVector2);
    }
}
