package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.runtime.Immutable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChristmasDecor.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/ChristmasSpecialDay.class */
@Immutable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tÊ\u0001\u0002\b\u0017¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSpecialDay;", "", "title", "", "subtitle", "badgeText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getBadgeText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/Immutable;"})
public final /* data */ class ChristmasSpecialDay {
    private final String title;
    private final String subtitle;
    private final String badgeText;

    @JvmField
    private static int $stable;

    private String component1() {
        return this.title;
    }

    private String component2() {
        return this.subtitle;
    }

    private String component3() {
        return this.badgeText;
    }

    private static ChristmasSpecialDay copy(String title, String subtitle, String badgeText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(badgeText, "badgeText");
        return new ChristmasSpecialDay(title, subtitle, badgeText);
    }

    public final String toString() {
        return "ChristmasSpecialDay(title=" + this.title + ", subtitle=" + this.subtitle + ", badgeText=" + this.badgeText + ")";
    }

    public final int hashCode() {
        return (((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.badgeText.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChristmasSpecialDay)) {
            return false;
        }
        ChristmasSpecialDay christmasSpecialDay = (ChristmasSpecialDay) other;
        return Intrinsics.areEqual(this.title, christmasSpecialDay.title) && Intrinsics.areEqual(this.subtitle, christmasSpecialDay.subtitle) && Intrinsics.areEqual(this.badgeText, christmasSpecialDay.badgeText);
    }

    public ChristmasSpecialDay(String title, String subtitle, String badgeText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(badgeText, "badgeText");
        this.title = title;
        this.subtitle = subtitle;
        this.badgeText = badgeText;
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

    private static /* synthetic */ ChristmasSpecialDay copy$default$273760fe(ChristmasSpecialDay christmasSpecialDay, String str, String str2, String str3, int i) {
        if ((i & 1) != 0) {
            str = christmasSpecialDay.title;
        }
        if ((i & 2) != 0) {
            str2 = christmasSpecialDay.subtitle;
        }
        if ((i & 4) != 0) {
            str3 = christmasSpecialDay.badgeText;
        }
        String str4 = str;
        String str5 = str2;
        String str6 = str3;
        Intrinsics.checkNotNullParameter(str4, "title");
        Intrinsics.checkNotNullParameter(str5, "subtitle");
        Intrinsics.checkNotNullParameter(str6, "badgeText");
        return new ChristmasSpecialDay(str4, str5, str6);
    }
}
