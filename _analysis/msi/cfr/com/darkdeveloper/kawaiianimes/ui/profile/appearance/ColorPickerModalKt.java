/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.material3.SurfaceKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopShapes;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileColorPickerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aS\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0001b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000f"}, d2={"ColorPickerModal", "", "index", "", "initial", "", "onChoose", "Lkotlin/Function1;", "onDismiss", "Lkotlin/Function0;", "(Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nColorPickerModal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorPickerModal.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/ColorPickerModalKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,38:1\n142#2:39\n142#2:40\n1047#3,6:41\n*S KotlinDebug\n*F\n+ 1 ColorPickerModal.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/ColorPickerModalKt\n*L\n25#1:39\n27#1:40\n28#1:41,6\n*E\n"})
public final class ColorPickerModalKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-606866314, startOffset=935, endOffset=1813)
    public static final void ColorPickerModal(Integer index, String initial, Function1<? super String, Unit> onChoose, Function0<Unit> onDismiss, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)initial, (String)"initial");
        Intrinsics.checkNotNullParameter(onChoose, (String)"onChoose");
        Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
        $composer = $composer.startRestartGroup(-606866314);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)index) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)initial) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onChoose) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onDismiss) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-606866314, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.appearance.ColorPickerModal (ColorPickerModal.kt:21)");
            }
            DesktopScreenModalKt.ModalScrim(index != null, onDismiss, SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)441323565, (boolean)true, (arg_0, arg_1) -> ColorPickerModalKt.ColorPickerModal$lambda$0(initial, index, onDismiss, onChoose, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 0xD80 | 0x70 & $dirty >> 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            Integer n;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ColorPickerModalKt.ColorPickerModal$lambda$1(n, (String)var1_1, (Function1)var2_2, (Function0)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final Unit ColorPickerModal$lambda$0$1$0() {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1268492046, startOffset=1633, endOffset=1805)
    private static final Unit ColorPickerModal$lambda$0$2(String $initial, Integer $index, Function0 $onDismiss, Function1 $onChoose, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var3_3;
            void var2_2;
            String string2;
            void var1_1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1268492046, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.appearance.ColorPickerModal.<anonymous>.<anonymous> (ColorPickerModal.kt:32)");
            }
            void v0 = var1_1;
            ProfileColorPickerKt.ProfileColorPickerContent(string2, (v0 != null ? v0.intValue() : 0) + 1, (Function0<Unit>)var2_2, (Function1<? super String, Unit>)var3_3, null, true, "Guardar color", $composer, 0x1B0000, 16);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=441323565, startOffset=1137, endOffset=1811)
    private static final Unit ColorPickerModal$lambda$0(String $initial, Integer $index, Function0 $onDismiss, Function1 $onChoose, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var3_3;
            void var2_2;
            void var1_1;
            String string2;
            MutableInteractionSource mutableInteractionSource;
            MutableInteractionSource mutableInteractionSource2;
            MutableInteractionSource value$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)441323565, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.appearance.ColorPickerModal.<anonymous> (ColorPickerModal.kt:23)");
            }
            Object object = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU((Modifier)SizeKt.heightIn-VpY3zN4$default((Modifier)SizeKt.width-3ABfNKs((Modifier)PaddingKt.padding-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f)), (float)Dp.constructor-impl((float)440.0f)), (float)0.0f, (float)Dp.constructor-impl((float)620.0f), (int)1, null), (long)ColorKt.Color((long)4280098087L), (Shape)((Shape)DesktopShapes.INSTANCE.getModal())), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)DesktopShapes.INSTANCE.getModal()));
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object;
                object = it$iv;
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                mutableInteractionSource2 = value$iv;
            } else {
                mutableInteractionSource2 = value$iv;
            }
            $this$cache$iv = mutableInteractionSource2;
            MutableInteractionSource mutableInteractionSource3 = $this$cache$iv;
            Object v3 = null;
            boolean bl = false;
            Object v5 = null;
            Object v6 = null;
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                it$iv = object;
                Function0 function0 = ColorPickerModalKt::ColorPickerModal$lambda$0$1$0;
                object = it$iv;
                mutableInteractionSource3 = mutableInteractionSource4;
                v3 = null;
                bl = false;
                v5 = null;
                v6 = null;
                value$iv = function0;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                mutableInteractionSource = value$iv;
            } else {
                void var6_7;
                mutableInteractionSource = var6_7;
            }
            Function0 function0 = (Function0)mutableInteractionSource;
            SurfaceKt.Surface-T9BRK9s((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)object, (MutableInteractionSource)mutableInteractionSource3, v3, (boolean)bl, v5, v6, (Function0)function0, (int)28, null), (Shape)((Shape)DesktopShapes.INSTANCE.getModal()), (long)ColorKt.Color((long)4280098087L), (long)Color.Companion.getWhite-0d7_KjU(), (float)0.0f, (float)0.0f, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1268492046, (boolean)true, (arg_0, arg_1) -> ColorPickerModalKt.ColorPickerModal$lambda$0$2(string2, (Integer)var1_1, (Function0)var2_2, (Function1)var3_3, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)12586368, (int)112);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ColorPickerModal$lambda$1(Integer $index, String $initial, Function1 $onChoose, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ColorPickerModalKt.ColorPickerModal($index, (String)var1_1, (Function1<? super String, Unit>)var2_2, (Function0<Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }
}

