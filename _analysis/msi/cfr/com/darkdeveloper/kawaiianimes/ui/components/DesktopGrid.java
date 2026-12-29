/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\f\u0012\b\b\r\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u000b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/components/DesktopGrid;", "", "<init>", "()V", "PAGE_PADDING", "", "GAP", "CARD_MIN_WIDTH", "MAX_COLUMNS", "", "REVEAL_MARGIN_DP", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DesktopGrid {
    private static DesktopGrid INSTANCE;
    private static float PAGE_PADDING = 36.0f;
    private static float GAP = 18.0f;
    private static float CARD_MIN_WIDTH = 170.0f;
    private static int MAX_COLUMNS = 9;
    private static int REVEAL_MARGIN_DP = 28;
    @JvmField
    private static int $stable;

    private DesktopGrid() {
    }

    static {
        new DesktopGrid();
    }
}

