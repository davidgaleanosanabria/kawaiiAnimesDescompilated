/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 *  kotlin.text.CharsKt
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileHsv;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0018\u001a\u00020\rH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t\u00ca\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001a"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileRgb;", "", "red", "", "green", "blue", "<init>", "(III)V", "getRed", "()I", "getGreen", "getBlue", "hex", "", "hsv", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileHsv;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ProfileRgb {
    public static final Companion Companion = new Companion(0);
    private final int red;
    private final int green;
    private final int blue;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public ProfileRgb(int red, int green, int blue) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.red = var1_1;
        this.green = var2_2;
        this.blue = var3_3;
    }

    public final int getRed() {
        return this.red;
    }

    public final int getGreen() {
        return this.green;
    }

    public final int getBlue() {
        return this.blue;
    }

    public final String hex() {
        Object[] objectArray = new Integer[3];
        Object[] objectArray2 = objectArray;
        objectArray[0] = this.red;
        objectArray2[1] = this.green;
        objectArray2[2] = this.blue;
        return "#" + CollectionsKt.joinToString$default((Iterable)CollectionsKt.listOf((Object[])objectArray2), (CharSequence)"", null, null, (int)0, null, ProfileRgb::hex$lambda$0, (int)30, null);
    }

    /*
     * WARNING - void declaration
     */
    public final ProfileHsv hsv() {
        void var1_1;
        void var2_2;
        void var3_3;
        float low;
        float b;
        float g;
        float r = (float)RangesKt.coerceIn((int)this.red, (int)0, (int)255) / 255.0f;
        float high = Math.max(r, Math.max(g = (float)RangesKt.coerceIn((int)this.green, (int)0, (int)255) / 255.0f, b = (float)RangesKt.coerceIn((int)this.blue, (int)0, (int)255) / 255.0f));
        float delta = high - (low = Math.min(r, Math.min(g, b)));
        float hue = delta == 0.0f ? 0.0f : (high == r ? 60.0f * ((g - b) / delta % 6.0f) : (high == g ? 60.0f * ((var3_3 - r) / delta + 2.0f) : 60.0f * ((r - var2_2) / delta + 4.0f)));
        return new ProfileHsv((float)((var1_1 + 360.0f) % 360.0f), high == 0.0f ? 0.0f : delta / high, high);
    }

    private int component1() {
        return this.red;
    }

    private int component2() {
        return this.green;
    }

    private int component3() {
        return this.blue;
    }

    /*
     * WARNING - void declaration
     */
    private static ProfileRgb copy(int red, int green, int blue) {
        void var2_2;
        void var1_1;
        int n;
        return new ProfileRgb(n, (int)var1_1, (int)var2_2);
    }

    public static /* synthetic */ ProfileRgb copy$default$14179a85(ProfileRgb profileRgb, int n, int n2, int n3, int n4) {
        if ((n4 & 1) != 0) {
            n = profileRgb.red;
        }
        if ((n4 & 2) != 0) {
            n2 = profileRgb.green;
        }
        if ((n4 & 4) != 0) {
            n3 = profileRgb.blue;
        }
        int n5 = n;
        int n6 = n2;
        n2 = n3;
        n = n6;
        int n7 = n5;
        return new ProfileRgb(n7, n, n2);
    }

    public final String toString() {
        return "ProfileRgb(red=" + this.red + ", green=" + this.green + ", blue=" + this.blue + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.red);
        n = n * 31 + Integer.hashCode(this.green);
        n = n * 31 + Integer.hashCode(this.blue);
        return n;
    }

    public final boolean equals(Object other) {
        ProfileRgb profileRgb;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileRgb)) {
            return false;
        }
        profileRgb = profileRgb;
        if (this.red != profileRgb.red) {
            return false;
        }
        if (this.green != profileRgb.green) {
            return false;
        }
        return this.blue == profileRgb.blue;
    }

    private static final CharSequence hex$lambda$0(int it) {
        String string2 = Integer.toString(RangesKt.coerceIn((int)it, (int)0, (int)255), CharsKt.checkRadix((int)16));
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toString(...)");
        String string3 = StringsKt.padStart((String)string2, (int)2, (char)'0').toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toUpperCase(...)");
        return string3;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileRgb$Companion;", "", "<init>", "()V", "parse", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileRgb;", "hex", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public static ProfileRgb parse(String hex) {
            String string2;
            Intrinsics.checkNotNullParameter((Object)hex, (String)"hex");
            if (!new Regex("^#[0-9a-fA-F]{6}$").matches((CharSequence)hex)) {
                return null;
            }
            String string3 = hex.substring(1, 3);
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"substring(...)");
            int n = Integer.parseInt(string3, CharsKt.checkRadix((int)16));
            String string4 = hex.substring(3, 5);
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"substring(...)");
            int n2 = Integer.parseInt(string4, CharsKt.checkRadix((int)16));
            String string5 = string2.substring(5, 7);
            Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"substring(...)");
            return new ProfileRgb(n, n2, Integer.parseInt(string5, CharsKt.checkRadix((int)16)));
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

