/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.ImageKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.painter.Painter
 *  androidx.compose.ui.layout.ContentScale
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.compose.resources.DrawableResource
 *  org.jetbrains.compose.resources.ImageResourcesKt
 */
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
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffects;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffectsKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\u000e"}, d2={"StateMascot", "", "pose", "Lcom/darkdeveloper/kawaiianimes/ui/branding/StateMascotPose;", "modifier", "Landroidx/compose/ui/Modifier;", "size", "Landroidx/compose/ui/unit/Dp;", "StateMascot-6a0pyJM", "(Lcom/darkdeveloper/kawaiianimes/ui/branding/StateMascotPose;Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nStateMascot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateMascot.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/StateMascotKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,40:1\n142#2:41\n75#3:42\n*S KotlinDebug\n*F\n+ 1 StateMascot.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/StateMascotKt\n*L\n31#1:41\n32#1:42\n*E\n"})
public final class StateMascotKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1442654189, startOffset=1432, endOffset=1802)
    public static final void StateMascot-6a0pyJM(StateMascotPose pose, Modifier modifier, float size, Composer $composer, int $changed, int n) {
        void var3_3;
        int $dirty2;
        block21: {
            int n2;
            int n3;
            block20: {
                block19: {
                    block18: {
                        int n4;
                        int n5;
                        block17: {
                            block16: {
                                Intrinsics.checkNotNullParameter((Object)((Object)pose), (String)"pose");
                                $composer = $composer.startRestartGroup(-1442654189);
                                $dirty2 = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty2 |= $composer.changed(((Enum)pose).ordinal()) ? 4 : 2;
                                }
                                if ((n & 2) == 0) break block16;
                                n5 = $dirty2;
                                n4 = 48;
                                break block17;
                            }
                            if (($changed & 0x30) != 0) break block18;
                            n5 = $dirty2;
                            n4 = $composer.changed((Object)modifier) ? 32 : 16;
                        }
                        $dirty2 = n5 | n4;
                    }
                    if ((n & 4) == 0) break block19;
                    n3 = $dirty2;
                    n2 = 384;
                    break block20;
                }
                if (($changed & 0x180) != 0) break block21;
                n3 = $dirty2;
                n2 = $composer.changed(size) ? 256 : 128;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x93) != 146, $dirty2 & 1)) {
            void this_$iv;
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 4) != 0) {
                size = Dp.constructor-impl((float)140.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1442654189, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.branding.StateMascot (StateMascot.kt:30)");
            }
            CompositionLocal $dirty2 = (CompositionLocal)ChristmasEffectsKt.getLocalChristmasEffects();
            Composer composer = $composer;
            Object object = composer.consume((CompositionLocal)this_$iv);
            object = ((ChristmasEffects)object).getDecorations() ? pose.getChristmas$KawaiiAnimesKMP_composeApp() : pose.getStandard$KawaiiAnimesKMP_composeApp();
            object = ImageResourcesKt.painterResource((DrawableResource)object, (Composer)$composer, (int)0);
            composer = ContentScale.Companion.getFit();
            Modifier modifier2 = SizeKt.size-3ABfNKs((Modifier)modifier, (float)size);
            ImageKt.Image((Painter)object, null, (Modifier)modifier2, null, (ContentScale)composer, (float)0.0f, null, (Composer)$composer, (int)(0x6030 | Painter.$stable), (int)104);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_3.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            StateMascotPose stateMascotPose;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> StateMascotKt.StateMascot_6a0pyJM$lambda$0(stateMascotPose, (Modifier)var1_1, (float)var2_2, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit StateMascot_6a0pyJM$lambda$0(StateMascotPose $pose, Modifier $modifier, float $size, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        StateMascotKt.StateMascot-6a0pyJM($pose, (Modifier)var1_1, (float)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)), $$default);
        return Unit.INSTANCE;
    }
}

