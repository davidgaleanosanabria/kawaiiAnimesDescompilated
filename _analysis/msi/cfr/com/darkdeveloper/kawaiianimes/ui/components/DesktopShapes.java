/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/components/DesktopShapes;", "", "<init>", "()V", "Row", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "getRow", "()Landroidx/compose/foundation/shape/RoundedCornerShape;", "Modal", "getModal", "Hero", "getHero", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nDesktopTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopTokens.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopShapes\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,33:1\n142#2:34\n142#2:35\n142#2:36\n*S KotlinDebug\n*F\n+ 1 DesktopTokens.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopShapes\n*L\n29#1:34\n30#1:35\n31#1:36\n*E\n"})
public final class DesktopShapes {
    public static final DesktopShapes INSTANCE = new DesktopShapes();
    private static final RoundedCornerShape Row = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f));
    private static final RoundedCornerShape Modal = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)26.0f));
    private static final RoundedCornerShape Hero = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)28.0f));
    @JvmField
    private static int $stable;

    private DesktopShapes() {
    }

    public static RoundedCornerShape getRow() {
        return Row;
    }

    public static RoundedCornerShape getModal() {
        return Modal;
    }

    public static RoundedCornerShape getHero() {
        return Hero;
    }
}

