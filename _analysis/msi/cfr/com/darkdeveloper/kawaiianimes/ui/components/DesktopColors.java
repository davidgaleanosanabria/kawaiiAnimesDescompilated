/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.compose.ui.graphics.ColorKt
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007\u00ca\u0001\f\b\f\u0012\b\b\r\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u000b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/components/DesktopColors;", "", "<init>", "()V", "Brand", "Landroidx/compose/ui/graphics/Color;", "getBrand-0d7_KjU", "()J", "J", "Violet", "getViolet-0d7_KjU", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DesktopColors {
    public static final DesktopColors INSTANCE = new DesktopColors();
    private static final long Brand = ColorKt.Color((long)4293212469L);
    private static final long Violet = ColorKt.Color((long)4289956095L);
    @JvmField
    private static int $stable;

    private DesktopColors() {
    }

    public static long getBrand-0d7_KjU() {
        return Brand;
    }

    public static long getViolet-0d7_KjU() {
        return Violet;
    }
}

