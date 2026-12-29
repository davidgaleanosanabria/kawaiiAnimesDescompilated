/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/components/SocialItem;", "", "emoji", "", "title", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmoji", "()Ljava/lang/String;", "getTitle", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
final class SocialItem {
    private final String emoji;
    private final String title;
    private final String url;

    /*
     * WARNING - void declaration
     */
    public SocialItem(String emoji, String title, String url) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)emoji, (String)"emoji");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        this.emoji = var1_1;
        this.title = var2_2;
        this.url = var3_3;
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

    private String component1() {
        return this.emoji;
    }

    private String component2() {
        return this.title;
    }

    private String component3() {
        return this.url;
    }

    /*
     * WARNING - void declaration
     */
    private static SocialItem copy(String emoji, String title, String url) {
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)emoji, (String)"emoji");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        return new SocialItem(string2, (String)var1_1, (String)var2_2);
    }

    private static /* synthetic */ SocialItem copy$default$3d47de9a(SocialItem object, String string2, String string3, String string4, int n) {
        if ((n & 1) != 0) {
            string2 = ((SocialItem)object).emoji;
        }
        if ((n & 2) != 0) {
            string3 = ((SocialItem)object).title;
        }
        if ((n & 4) != 0) {
            string4 = ((SocialItem)object).url;
        }
        String string5 = string2;
        String string6 = string3;
        string3 = string4;
        string2 = string6;
        object = string5;
        Intrinsics.checkNotNullParameter((Object)string5, (String)"emoji");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"title");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"url");
        return new SocialItem((String)object, string2, string3);
    }

    public final String toString() {
        return "SocialItem(emoji=" + this.emoji + ", title=" + this.title + ", url=" + this.url + ")";
    }

    public final int hashCode() {
        int n = this.emoji.hashCode();
        n = n * 31 + this.title.hashCode();
        n = n * 31 + this.url.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        SocialItem socialItem;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialItem)) {
            return false;
        }
        socialItem = socialItem;
        if (!Intrinsics.areEqual((Object)this.emoji, (Object)socialItem.emoji)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.title, (Object)socialItem.title)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.url, (Object)socialItem.url);
    }
}

