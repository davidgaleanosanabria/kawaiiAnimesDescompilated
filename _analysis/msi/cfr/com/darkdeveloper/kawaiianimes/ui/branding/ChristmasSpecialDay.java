/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Immutable
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.runtime.Immutable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t\u00ca\u0001\u0002\b\u0017\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSpecialDay;", "", "title", "", "subtitle", "badgeText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getBadgeText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/Immutable;"})
@Immutable
public final class ChristmasSpecialDay {
    private final String title;
    private final String subtitle;
    private final String badgeText;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public ChristmasSpecialDay(String title, String subtitle, String badgeText) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)subtitle, (String)"subtitle");
        Intrinsics.checkNotNullParameter((Object)badgeText, (String)"badgeText");
        this.title = var1_1;
        this.subtitle = var2_2;
        this.badgeText = var3_3;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getBadgeText() {
        return this.badgeText;
    }

    private String component1() {
        return this.title;
    }

    private String component2() {
        return this.subtitle;
    }

    private String component3() {
        return this.badgeText;
    }

    /*
     * WARNING - void declaration
     */
    private static ChristmasSpecialDay copy(String title, String subtitle, String badgeText) {
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)subtitle, (String)"subtitle");
        Intrinsics.checkNotNullParameter((Object)badgeText, (String)"badgeText");
        return new ChristmasSpecialDay(string2, (String)var1_1, (String)var2_2);
    }

    private static /* synthetic */ ChristmasSpecialDay copy$default$273760fe(ChristmasSpecialDay object, String string2, String string3, String string4, int n) {
        if ((n & 1) != 0) {
            string2 = ((ChristmasSpecialDay)object).title;
        }
        if ((n & 2) != 0) {
            string3 = ((ChristmasSpecialDay)object).subtitle;
        }
        if ((n & 4) != 0) {
            string4 = ((ChristmasSpecialDay)object).badgeText;
        }
        String string5 = string2;
        String string6 = string3;
        string3 = string4;
        string2 = string6;
        object = string5;
        Intrinsics.checkNotNullParameter((Object)string5, (String)"title");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"subtitle");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"badgeText");
        return new ChristmasSpecialDay((String)object, string2, string3);
    }

    public final String toString() {
        return "ChristmasSpecialDay(title=" + this.title + ", subtitle=" + this.subtitle + ", badgeText=" + this.badgeText + ")";
    }

    public final int hashCode() {
        int n = this.title.hashCode();
        n = n * 31 + this.subtitle.hashCode();
        n = n * 31 + this.badgeText.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ChristmasSpecialDay christmasSpecialDay;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChristmasSpecialDay)) {
            return false;
        }
        christmasSpecialDay = christmasSpecialDay;
        if (!Intrinsics.areEqual((Object)this.title, (Object)christmasSpecialDay.title)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.subtitle, (Object)christmasSpecialDay.subtitle)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.badgeText, (Object)christmasSpecialDay.badgeText);
    }
}

