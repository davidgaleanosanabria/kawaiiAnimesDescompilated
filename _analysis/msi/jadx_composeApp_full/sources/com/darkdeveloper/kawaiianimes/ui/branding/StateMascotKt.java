package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;

/* JADX INFO: compiled from: StateMascot.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/StateMascotKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"StateMascot", "", "pose", "Lcom/darkdeveloper/kawaiianimes/ui/branding/StateMascotPose;", "modifier", "Landroidx/compose/ui/Modifier;", "size", "Landroidx/compose/ui/unit/Dp;", "StateMascot-6a0pyJM", "(Lcom/darkdeveloper/kawaiianimes/ui/branding/StateMascotPose;Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nStateMascot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateMascot.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/StateMascotKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,40:1\n142#2:41\n75#3:42\n*S KotlinDebug\n*F\n+ 1 StateMascot.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/StateMascotKt\n*L\n31#1:41\n32#1:42\n*E\n"})
public final class StateMascotKt {
    private static final Unit StateMascot_6a0pyJM$lambda$0(StateMascotPose $pose, Modifier $modifier, float $size, int $$changed, int $$default, Composer $composer, int $force) {
        m928StateMascot6a0pyJM($pose, $modifier, $size, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:22:0x0070  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0085  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX WARN: Code duplicated, block: B:31:0x009e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00af  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:51:0x013d  */
    /* JADX WARN: Code duplicated, block: B:54:0x014d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0160 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1442654189, startOffset = 1432, endOffset = 1802)
    @Composable
    /* JADX INFO: renamed from: StateMascot-6a0pyJM, reason: not valid java name */
    public static final void m928StateMascot6a0pyJM(StateMascotPose pose, Modifier modifier, float size, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        CompositionLocal this_$iv;
        DrawableResource standard$KawaiiAnimesKMP_composeApp;
        Intrinsics.checkNotNullParameter(pose, "pose");
        Composer $composer2 = $composer.startRestartGroup(-1442654189);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(pose.ordinal()) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 32 : 16;
            }
            if ((i & 4) != 0) {
                if (($changed & 384) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(size)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                }
                if (($dirty & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 2) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 4) != 0) {
                        size = Dp.constructor-impl(140.0f);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1442654189, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.StateMascot (StateMascot.kt:30)");
                    }
                    this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                    if (((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                        standard$KawaiiAnimesKMP_composeApp = pose.getChristmas$KawaiiAnimesKMP_composeApp();
                    } else {
                        standard$KawaiiAnimesKMP_composeApp = pose.getStandard$KawaiiAnimesKMP_composeApp();
                    }
                    ImageKt.Image(ImageResourcesKt.painterResource(standard$KawaiiAnimesKMP_composeApp, $composer2, 0), (String) null, SizeKt.size-3ABfNKs(modifier, size), (Alignment) null, ContentScale.Companion.getFit(), 0.0f, (ColorFilter) null, $composer2, 24624 | Painter.$stable, 104);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier2 = modifier;
                    float f = size;
                    scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                        return StateMascot_6a0pyJM$lambda$0(r1, r2, r3, r4, r5, v5, v6);
                    });
                }
            }
            i4 = $dirty;
            i5 = 384;
            $dirty = i4 | i5;
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 4) != 0) {
                    size = Dp.constructor-impl(140.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1442654189, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.StateMascot (StateMascot.kt:30)");
                }
                this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                if (((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                    standard$KawaiiAnimesKMP_composeApp = pose.getChristmas$KawaiiAnimesKMP_composeApp();
                } else {
                    standard$KawaiiAnimesKMP_composeApp = pose.getStandard$KawaiiAnimesKMP_composeApp();
                }
                ImageKt.Image(ImageResourcesKt.painterResource(standard$KawaiiAnimesKMP_composeApp, $composer2, 0), (String) null, SizeKt.size-3ABfNKs(modifier, size), (Alignment) null, ContentScale.Companion.getFit(), 0.0f, (ColorFilter) null, $composer2, 24624 | Painter.$stable, 104);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                float f2 = size;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return StateMascot_6a0pyJM$lambda$0(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if ((i & 4) != 0) {
            if (($changed & 384) == 0) {
                i4 = $dirty;
                if ($composer2.changed(size)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
            }
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 4) != 0) {
                    size = Dp.constructor-impl(140.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1442654189, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.StateMascot (StateMascot.kt:30)");
                }
                this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                if (((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                    standard$KawaiiAnimesKMP_composeApp = pose.getChristmas$KawaiiAnimesKMP_composeApp();
                } else {
                    standard$KawaiiAnimesKMP_composeApp = pose.getStandard$KawaiiAnimesKMP_composeApp();
                }
                ImageKt.Image(ImageResourcesKt.painterResource(standard$KawaiiAnimesKMP_composeApp, $composer2, 0), (String) null, SizeKt.size-3ABfNKs(modifier, size), (Alignment) null, ContentScale.Companion.getFit(), 0.0f, (ColorFilter) null, $composer2, 24624 | Painter.$stable, 104);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                float f3 = size;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return StateMascot_6a0pyJM$lambda$0(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i4 = $dirty;
        i5 = 384;
        $dirty = i4 | i5;
        if (($dirty & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 4) != 0) {
                size = Dp.constructor-impl(140.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1442654189, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.StateMascot (StateMascot.kt:30)");
            }
            this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
            if (((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                standard$KawaiiAnimesKMP_composeApp = pose.getChristmas$KawaiiAnimesKMP_composeApp();
            } else {
                standard$KawaiiAnimesKMP_composeApp = pose.getStandard$KawaiiAnimesKMP_composeApp();
            }
            ImageKt.Image(ImageResourcesKt.painterResource(standard$KawaiiAnimesKMP_composeApp, $composer2, 0), (String) null, SizeKt.size-3ABfNKs(modifier, size), (Alignment) null, ContentScale.Companion.getFit(), 0.0f, (ColorFilter) null, $composer2, 24624 | Painter.$stable, 104);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            float f4 = size;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return StateMascot_6a0pyJM$lambda$0(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }
}
