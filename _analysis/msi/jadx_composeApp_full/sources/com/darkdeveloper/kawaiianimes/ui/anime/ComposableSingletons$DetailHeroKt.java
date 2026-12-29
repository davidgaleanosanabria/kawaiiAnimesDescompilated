package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: DetailHero.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/ComposableSingletons$DetailHeroKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$DetailHeroKt {
    public static final ComposableSingletons$DetailHeroKt INSTANCE = new ComposableSingletons$DetailHeroKt();

    /* JADX INFO: renamed from: lambda$-1048793764, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f0lambda$1048793764 = ComposableLambdaKt.composableLambdaInstance(-1048793764, false, (v0, v1) -> {
        return lambda__1048793764$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-472970559, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f1lambda$472970559 = ComposableLambdaKt.composableLambdaInstance(-472970559, false, (v0, v1) -> {
        return lambda__472970559$lambda$0(v0, v1);
    });

    @FunctionKeyMeta(key = -1048793764, startOffset = 3880, endOffset = 3882)
    @Composable
    private static final Unit lambda__1048793764$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1048793764, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.ComposableSingletons$DetailHeroKt.lambda$-1048793764.<anonymous> (DetailHero.kt:87)");
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @FunctionKeyMeta(key = -472970559, startOffset = 3922, endOffset = 3924)
    @Composable
    private static final Unit lambda__472970559$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-472970559, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.ComposableSingletons$DetailHeroKt.lambda$-472970559.<anonymous> (DetailHero.kt:88)");
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
