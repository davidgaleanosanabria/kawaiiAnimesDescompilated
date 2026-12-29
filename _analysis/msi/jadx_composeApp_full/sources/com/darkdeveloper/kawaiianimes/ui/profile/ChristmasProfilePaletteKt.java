package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffects;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffectsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChristmasProfilePalette.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ChristmasProfilePaletteKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0013\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u0007b\u0002\b\u0003¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"christmasProfilePalette", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ChristmasProfilePalette;", "(Landroidx/compose/runtime/Composer;I)Lcom/darkdeveloper/kawaiianimes/ui/profile/ChristmasProfilePalette;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nChristmasProfilePalette.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChristmasProfilePalette.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ChristmasProfilePaletteKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,22:1\n75#2:23\n*S KotlinDebug\n*F\n+ 1 ChristmasProfilePalette.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ChristmasProfilePaletteKt\n*L\n21#1:23\n*E\n"})
public final class ChristmasProfilePaletteKt {
    @FunctionKeyMeta(key = 550028601, startOffset = 589, endOffset = 731)
    @Composable
    public static final ChristmasProfilePalette christmasProfilePalette(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(550028601, 0, -1, "com.darkdeveloper.kawaiianimes.ui.profile.christmasProfilePalette (ChristmasProfilePalette.kt:20)");
        }
        CompositionLocal this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
        return ((ChristmasEffects) $composer.consume(this_$iv)).getDecorations() ? ChristmasProfilePalette.INSTANCE : null;
    }
}
