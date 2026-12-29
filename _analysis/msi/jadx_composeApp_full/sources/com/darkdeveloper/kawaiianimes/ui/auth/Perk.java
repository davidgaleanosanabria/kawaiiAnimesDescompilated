package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthBrandPanel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/Perk.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/auth/Perk;", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "text", "", "<init>", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;)V", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
final /* data */ class Perk {
    private final ImageVector icon;
    private final String text;

    private ImageVector component1() {
        return this.icon;
    }

    private String component2() {
        return this.text;
    }

    private static Perk copy(ImageVector icon, String text) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(text, "text");
        return new Perk(icon, text);
    }

    public final String toString() {
        return "Perk(icon=" + this.icon + ", text=" + this.text + ")";
    }

    public final int hashCode() {
        return (this.icon.hashCode() * 31) + this.text.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Perk)) {
            return false;
        }
        Perk perk = (Perk) other;
        return Intrinsics.areEqual(this.icon, perk.icon) && Intrinsics.areEqual(this.text, perk.text);
    }

    public Perk(ImageVector icon, String text) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(text, "text");
        this.icon = icon;
        this.text = text;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final String getText() {
        return this.text;
    }

    private static /* synthetic */ Perk copy$default$7d6cbcad(Perk perk, ImageVector imageVector, String str, int i) {
        if ((i & 1) != 0) {
            imageVector = perk.icon;
        }
        if ((i & 2) != 0) {
            str = perk.text;
        }
        ImageVector imageVector2 = imageVector;
        String str2 = str;
        Intrinsics.checkNotNullParameter(imageVector2, "icon");
        Intrinsics.checkNotNullParameter(str2, "text");
        return new Perk(imageVector2, str2);
    }
}
