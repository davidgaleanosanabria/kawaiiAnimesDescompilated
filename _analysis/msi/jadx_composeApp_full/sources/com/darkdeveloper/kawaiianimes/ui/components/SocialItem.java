package com.darkdeveloper.kawaiianimes.ui.components;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SocialMediaFab.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/SocialItem.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/components/SocialItem;", "", "emoji", "", "title", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmoji", "()Ljava/lang/String;", "getTitle", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
final /* data */ class SocialItem {
    private final String emoji;
    private final String title;
    private final String url;

    private String component1() {
        return this.emoji;
    }

    private String component2() {
        return this.title;
    }

    private String component3() {
        return this.url;
    }

    private static SocialItem copy(String emoji, String title, String url) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        return new SocialItem(emoji, title, url);
    }

    public final String toString() {
        return "SocialItem(emoji=" + this.emoji + ", title=" + this.title + ", url=" + this.url + ")";
    }

    public final int hashCode() {
        return (((this.emoji.hashCode() * 31) + this.title.hashCode()) * 31) + this.url.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialItem)) {
            return false;
        }
        SocialItem socialItem = (SocialItem) other;
        return Intrinsics.areEqual(this.emoji, socialItem.emoji) && Intrinsics.areEqual(this.title, socialItem.title) && Intrinsics.areEqual(this.url, socialItem.url);
    }

    public SocialItem(String emoji, String title, String url) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        this.emoji = emoji;
        this.title = title;
        this.url = url;
    }

    public final String getEmoji() {
        return this.emoji;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    private static /* synthetic */ SocialItem copy$default$3d47de9a(SocialItem socialItem, String str, String str2, String str3, int i) {
        if ((i & 1) != 0) {
            str = socialItem.emoji;
        }
        if ((i & 2) != 0) {
            str2 = socialItem.title;
        }
        if ((i & 4) != 0) {
            str3 = socialItem.url;
        }
        String str4 = str;
        String str5 = str2;
        String str6 = str3;
        Intrinsics.checkNotNullParameter(str4, "emoji");
        Intrinsics.checkNotNullParameter(str5, "title");
        Intrinsics.checkNotNullParameter(str6, "url");
        return new SocialItem(str4, str5, str6);
    }
}
