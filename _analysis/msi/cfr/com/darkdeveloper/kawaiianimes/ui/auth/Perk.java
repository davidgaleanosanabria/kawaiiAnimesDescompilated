/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/auth/Perk;", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "text", "", "<init>", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;)V", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
final class Perk {
    private final ImageVector icon;
    private final String text;

    /*
     * WARNING - void declaration
     */
    public Perk(ImageVector icon, String text) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)icon, (String)"icon");
        Intrinsics.checkNotNullParameter((Object)text, (String)"text");
        this.icon = var1_1;
        this.text = var2_2;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final String getText() {
        return this.text;
    }

    private ImageVector component1() {
        return this.icon;
    }

    private String component2() {
        return this.text;
    }

    /*
     * WARNING - void declaration
     */
    private static Perk copy(ImageVector icon, String text) {
        void var1_1;
        ImageVector imageVector;
        Intrinsics.checkNotNullParameter((Object)icon, (String)"icon");
        Intrinsics.checkNotNullParameter((Object)text, (String)"text");
        return new Perk(imageVector, (String)var1_1);
    }

    private static /* synthetic */ Perk copy$default$7d6cbcad(Perk perk, ImageVector object, String string2, int n) {
        if ((n & 1) != 0) {
            object = perk.icon;
        }
        if ((n & 2) != 0) {
            string2 = perk.text;
        }
        ImageVector imageVector = object;
        object = string2;
        perk = imageVector;
        Intrinsics.checkNotNullParameter((Object)imageVector, (String)"icon");
        Intrinsics.checkNotNullParameter((Object)object, (String)"text");
        return new Perk((ImageVector)perk, (String)object);
    }

    public final String toString() {
        return "Perk(icon=" + this.icon + ", text=" + this.text + ")";
    }

    public final int hashCode() {
        int n = this.icon.hashCode();
        n = n * 31 + this.text.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        Perk perk;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Perk)) {
            return false;
        }
        perk = perk;
        if (!Intrinsics.areEqual((Object)this.icon, (Object)perk.icon)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.text, (Object)perk.text);
    }
}

