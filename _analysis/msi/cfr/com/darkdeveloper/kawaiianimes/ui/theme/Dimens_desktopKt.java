/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  kotlin.Metadata
 */
package com.darkdeveloper.kawaiianimes.ui.theme;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.darkdeveloper.kawaiianimes.ui.theme.AdaptivePlatform;
import kotlin.Metadata;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u0010\u0000\u001a\u00020\u0001H\u0001b\u0002\b\u0003\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004"}, d2={"currentAdaptivePlatform", "Lcom/darkdeveloper/kawaiianimes/ui/theme/AdaptivePlatform;", "(Landroidx/compose/runtime/Composer;I)Lcom/darkdeveloper/kawaiianimes/ui/theme/AdaptivePlatform;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp"})
public final class Dimens_desktopKt {
    @Composable
    @FunctionKeyMeta(key=1179802176, startOffset=121, endOffset=195)
    public static final AdaptivePlatform currentAdaptivePlatform(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1179802176, (int)0, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.currentAdaptivePlatform (Dimens.desktop.kt:5)");
        }
        Object object = AdaptivePlatform.DESKTOP;
        return object;
    }
}

