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
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0007H\u00c6\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019H\u00d6\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00ca\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/PremiumBenefit;", "", "shortName", "", "title", "detail", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;)V", "getShortName", "()Ljava/lang/String;", "getTitle", "getDetail", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class PremiumBenefit {
    private final String shortName;
    private final String title;
    private final String detail;
    private final ImageVector icon;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public PremiumBenefit(String shortName, String title, String detail, ImageVector icon) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)shortName, (String)"shortName");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)detail, (String)"detail");
        Intrinsics.checkNotNullParameter((Object)icon, (String)"icon");
        this.shortName = var1_1;
        this.title = var2_2;
        this.detail = var3_3;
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

    /*
     * WARNING - void declaration
     */
    private static PremiumBenefit copy(String shortName, String title, String detail, ImageVector icon) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)shortName, (String)"shortName");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)detail, (String)"detail");
        Intrinsics.checkNotNullParameter((Object)icon, (String)"icon");
        return new PremiumBenefit(string2, (String)var1_1, (String)var2_2, (ImageVector)var3_3);
    }

    private static /* synthetic */ PremiumBenefit copy$default$7b0e49a7(PremiumBenefit object, String string2, String string3, String string4, ImageVector imageVector, int n) {
        if ((n & 1) != 0) {
            string2 = ((PremiumBenefit)object).shortName;
        }
        if ((n & 2) != 0) {
            string3 = ((PremiumBenefit)object).title;
        }
        if ((n & 4) != 0) {
            string4 = ((PremiumBenefit)object).detail;
        }
        if ((n & 8) != 0) {
            imageVector = ((PremiumBenefit)object).icon;
        }
        String string5 = string2;
        String string6 = string3;
        String string7 = string4;
        string4 = imageVector;
        string3 = string7;
        string2 = string6;
        object = string5;
        Intrinsics.checkNotNullParameter((Object)string5, (String)"shortName");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"title");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"detail");
        Intrinsics.checkNotNullParameter((Object)string4, (String)"icon");
        return new PremiumBenefit((String)object, string2, string3, (ImageVector)string4);
    }

    public final String toString() {
        return "PremiumBenefit(shortName=" + this.shortName + ", title=" + this.title + ", detail=" + this.detail + ", icon=" + this.icon + ")";
    }

    public final int hashCode() {
        int n = this.shortName.hashCode();
        n = n * 31 + this.title.hashCode();
        n = n * 31 + this.detail.hashCode();
        n = n * 31 + this.icon.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        PremiumBenefit premiumBenefit;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremiumBenefit)) {
            return false;
        }
        premiumBenefit = premiumBenefit;
        if (!Intrinsics.areEqual((Object)this.shortName, (Object)premiumBenefit.shortName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.title, (Object)premiumBenefit.title)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.detail, (Object)premiumBenefit.detail)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.icon, (Object)premiumBenefit.icon);
    }
}

