/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.SetsKt
 */
package com.darkdeveloper.kawaiianimes.data.repository;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\f\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0003"}, d2={"effectKinds", "", "", "KawaiiAnimesKMP:composeApp"})
public final class RemoteProfileFramesKt {
    private static final Set<String> effectKinds;

    public static final /* synthetic */ Set access$getEffectKinds$p() {
        return effectKinds;
    }

    static {
        Object[] objectArray = new String[16];
        Object[] objectArray2 = objectArray;
        objectArray[0] = "wave";
        objectArray2[1] = "aura";
        objectArray2[2] = "steam";
        objectArray2[3] = "dash";
        objectArray2[4] = "spark";
        objectArray2[5] = "petals";
        objectArray2[6] = "leaf";
        objectArray2[7] = "ember";
        objectArray2[8] = "firefly";
        objectArray2[9] = "ink";
        objectArray2[10] = "crystal";
        objectArray2[11] = "pulse";
        objectArray2[12] = "orbit";
        objectArray2[13] = "shimmer";
        objectArray2[14] = "glint";
        objectArray2[15] = "heart";
        effectKinds = SetsKt.setOf((Object[])objectArray2);
    }
}

