/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.compose.ui.Modifier
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/components/CardTitleModifiers;", "", "card", "Landroidx/compose/ui/Modifier;", "title", "<init>", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;)V", "getCard", "()Landroidx/compose/ui/Modifier;", "getTitle", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class CardTitleModifiers {
    private final Modifier card;
    private final Modifier title;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public CardTitleModifiers(Modifier card, Modifier title) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)card, (String)"card");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        this.card = var1_1;
        this.title = var2_2;
    }

    public final Modifier getCard() {
        return this.card;
    }

    public final Modifier getTitle() {
        return this.title;
    }

    private Modifier component1() {
        return this.card;
    }

    private Modifier component2() {
        return this.title;
    }

    /*
     * WARNING - void declaration
     */
    private static CardTitleModifiers copy(Modifier card, Modifier title) {
        void var1_1;
        Modifier modifier;
        Intrinsics.checkNotNullParameter((Object)card, (String)"card");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        return new CardTitleModifiers(modifier, (Modifier)var1_1);
    }

    private static /* synthetic */ CardTitleModifiers copy$default$4c13057c(CardTitleModifiers cardTitleModifiers, Modifier modifier, Modifier modifier2, int n) {
        if ((n & 1) != 0) {
            modifier = cardTitleModifiers.card;
        }
        if ((n & 2) != 0) {
            modifier2 = cardTitleModifiers.title;
        }
        Modifier modifier3 = modifier;
        modifier = modifier2;
        cardTitleModifiers = modifier3;
        Intrinsics.checkNotNullParameter((Object)modifier3, (String)"card");
        Intrinsics.checkNotNullParameter((Object)modifier, (String)"title");
        return new CardTitleModifiers((Modifier)cardTitleModifiers, modifier);
    }

    public final String toString() {
        return "CardTitleModifiers(card=" + this.card + ", title=" + this.title + ")";
    }

    public final int hashCode() {
        int n = this.card.hashCode();
        n = n * 31 + this.title.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        CardTitleModifiers cardTitleModifiers;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardTitleModifiers)) {
            return false;
        }
        cardTitleModifiers = cardTitleModifiers;
        if (!Intrinsics.areEqual((Object)this.card, (Object)cardTitleModifiers.card)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.title, (Object)cardTitleModifiers.title);
    }
}

