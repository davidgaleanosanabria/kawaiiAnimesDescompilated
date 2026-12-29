package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ProfileColor.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileRgb.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\rHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tÊ\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001a"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileRgb;", "", "red", "", "green", "blue", "<init>", "(III)V", "getRed", "()I", "getGreen", "getBlue", "hex", "", "hsv", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileHsv;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ProfileRgb {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final int red;
    private final int green;
    private final int blue;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.red;
    }

    private int component2() {
        return this.green;
    }

    private int component3() {
        return this.blue;
    }

    private static ProfileRgb copy(int red, int green, int blue) {
        return new ProfileRgb(red, green, blue);
    }

    public final String toString() {
        return "ProfileRgb(red=" + this.red + ", green=" + this.green + ", blue=" + this.blue + ")";
    }

    public final int hashCode() {
        return (((Integer.hashCode(this.red) * 31) + Integer.hashCode(this.green)) * 31) + Integer.hashCode(this.blue);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileRgb)) {
            return false;
        }
        ProfileRgb profileRgb = (ProfileRgb) other;
        return this.red == profileRgb.red && this.green == profileRgb.green && this.blue == profileRgb.blue;
    }

    public ProfileRgb(int red, int green, int blue) {
        this.red = red;
        this.green = green;
        this.blue = blue;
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
        return "#" + CollectionsKt.joinToString$default(CollectionsKt.listOf(new Integer[]{Integer.valueOf(this.red), Integer.valueOf(this.green), Integer.valueOf(this.blue)}), "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (v0) -> {
            return hex$lambda$0(v0);
        }, 30, (Object) null);
    }

    private static final CharSequence hex$lambda$0(int it) {
        String string = Integer.toString(RangesKt.coerceIn(it, 0, 255), CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String upperCase = StringsKt.padStart(string, 2, '0').toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public final ProfileHsv hsv() {
        float f;
        float r = RangesKt.coerceIn(this.red, 0, 255) / 255.0f;
        float g = RangesKt.coerceIn(this.green, 0, 255) / 255.0f;
        float b = RangesKt.coerceIn(this.blue, 0, 255) / 255.0f;
        float high = Math.max(r, Math.max(g, b));
        float low = Math.min(r, Math.min(g, b));
        float delta = high - low;
        if (delta == 0.0f) {
            f = 0.0f;
        } else {
            if (high == r) {
                f = 60.0f * (((g - b) / delta) % 6.0f);
            } else {
                f = (high > g ? 1 : (high == g ? 0 : -1)) == 0 ? 60.0f * (((b - r) / delta) + 2.0f) : 60.0f * (((r - g) / delta) + 4.0f);
            }
        }
        float hue = f;
        return new ProfileHsv((hue + 360.0f) % 360.0f, (high > 0.0f ? 1 : (high == 0.0f ? 0 : -1)) == 0 ? 0.0f : delta / high, high);
    }

    /* JADX INFO: compiled from: ProfileColor.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileRgb$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileRgb$Companion;", "", "<init>", "()V", "parse", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileRgb;", "hex", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static ProfileRgb parse(String hex) {
            Intrinsics.checkNotNullParameter(hex, "hex");
            if (!new Regex("^#[0-9a-fA-F]{6}$").matches(hex)) {
                return null;
            }
            String strSubstring = hex.substring(1, 3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            int i = Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
            String strSubstring2 = hex.substring(3, 5);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            int i2 = Integer.parseInt(strSubstring2, CharsKt.checkRadix(16));
            String strSubstring3 = hex.substring(5, 7);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            return new ProfileRgb(i, i2, Integer.parseInt(strSubstring3, CharsKt.checkRadix(16)));
        }
    }

    public static /* synthetic */ ProfileRgb copy$default$14179a85(ProfileRgb profileRgb, int i, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = profileRgb.red;
        }
        if ((i4 & 2) != 0) {
            i2 = profileRgb.green;
        }
        if ((i4 & 4) != 0) {
            i3 = profileRgb.blue;
        }
        return new ProfileRgb(i, i2, i3);
    }
}
