package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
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
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopShapes;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileColorPickerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ColorPickerModal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/ColorPickerModalKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aS\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0001b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e¢\u0006\u0002\u0010\n¨\u0006\u000f"}, d2 = {"ColorPickerModal", "", "index", "", "initial", "", "onChoose", "Lkotlin/Function1;", "onDismiss", "Lkotlin/Function0;", "(Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nColorPickerModal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorPickerModal.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/ColorPickerModalKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,38:1\n142#2:39\n142#2:40\n1047#3,6:41\n*S KotlinDebug\n*F\n+ 1 ColorPickerModal.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/ColorPickerModalKt\n*L\n25#1:39\n27#1:40\n28#1:41,6\n*E\n"})
public final class ColorPickerModalKt {
    private static final Unit ColorPickerModal$lambda$1(Integer $index, String $initial, Function1 $onChoose, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        ColorPickerModal($index, $initial, $onChoose, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -606866314, startOffset = 935, endOffset = 1813)
    @Composable
    public static final void ColorPickerModal(Integer index, String initial, Function1<? super String, Unit> function1, Function0<Unit> function0, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(initial, "initial");
        Intrinsics.checkNotNullParameter(function1, "onChoose");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(-606866314);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(index) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(initial) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-606866314, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.appearance.ColorPickerModal (ColorPickerModal.kt:21)");
            }
            DesktopScreenModalKt.ModalScrim(index != null, function0, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), ComposableLambdaKt.rememberComposableLambda(441323565, true, (v4, v5) -> {
                return ColorPickerModal$lambda$0(r5, r6, r7, r8, v4, v5);
            }, $composer2, 54), $composer2, 3456 | (112 & ($dirty >> 6)), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return ColorPickerModal$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 441323565, startOffset = 1137, endOffset = 1811)
    @Composable
    private static final Unit ColorPickerModal$lambda$0(String $initial, Integer $index, Function0 $onDismiss, Function1 $onChoose, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(441323565, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.appearance.ColorPickerModal.<anonymous> (ColorPickerModal.kt:23)");
            }
            Modifier modifier = SizeKt.heightIn-VpY3zN4$default(SizeKt.width-3ABfNKs(PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), Dp.constructor-impl(440.0f)), 0.0f, Dp.constructor-impl(620.0f), 1, (Object) null);
            long jColor = ColorKt.Color(4280098087L);
            DesktopShapes desktopShapes = DesktopShapes.INSTANCE;
            Modifier modifier2 = BackgroundKt.background-bw27NRU(modifier, jColor, DesktopShapes.getModal());
            float f = Dp.constructor-impl(1.0f);
            long j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            DesktopShapes desktopShapes2 = DesktopShapes.INSTANCE;
            Modifier modifier3 = BorderKt.border-xT4_qwU(modifier2, f, j, DesktopShapes.getModal());
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                modifier3 = modifier3;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) obj;
            Indication indication = null;
            boolean z = false;
            String str = null;
            Role role = null;
            Object objRememberedValue2 = $composer.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                Modifier modifier4 = modifier3;
                Object value$iv2 = ColorPickerModalKt::ColorPickerModal$lambda$0$1$0;
                modifier3 = modifier4;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z = false;
                str = null;
                role = null;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = objRememberedValue2;
            }
            Modifier modifier5 = ClickableKt.clickable-O2vRcR0$default(modifier3, mutableInteractionSource, indication, z, str, role, (Function0) obj2, 28, (Object) null);
            DesktopShapes desktopShapes3 = DesktopShapes.INSTANCE;
            SurfaceKt.Surface-T9BRK9s(modifier5, DesktopShapes.getModal(), ColorKt.Color(4280098087L), Color.Companion.getWhite-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1268492046, true, (v4, v5) -> {
                return ColorPickerModal$lambda$0$2(r9, r10, r11, r12, v4, v5);
            }, $composer, 54), $composer, 12586368, 112);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit ColorPickerModal$lambda$0$1$0() {
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1268492046, startOffset = 1633, endOffset = 1805)
    @Composable
    private static final Unit ColorPickerModal$lambda$0$2(String $initial, Integer $index, Function0 $onDismiss, Function1 $onChoose, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1268492046, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.appearance.ColorPickerModal.<anonymous>.<anonymous> (ColorPickerModal.kt:32)");
            }
            ProfileColorPickerKt.ProfileColorPickerContent($initial, ($index != null ? $index.intValue() : 0) + 1, $onDismiss, $onChoose, null, true, "Guardar color", $composer, 1769472, 16);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
