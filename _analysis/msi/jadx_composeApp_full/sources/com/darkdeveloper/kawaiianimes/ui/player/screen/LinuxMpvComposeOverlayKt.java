package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.input.pointer.PointerButton;
import androidx.compose.ui.input.pointer.PointerEvent_skikoKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import java.awt.Component;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LinuxMpvComposeOverlay.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/LinuxMpvComposeOverlayKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000L\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001aB\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0002\b\nH\u0001b\u0002\b\nb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e¢\u0006\u0002\u0010\u000b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0018\u0010\u000f\u001a\u00020\u0010*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u0018\u0010\u0014\u001a\u00020\u0015*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0013\"\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u0018*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b²\u0006\u0015\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0002\b\nX\u008a\u0084\u0002²\u0006\u0016\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u001eX\u008a\u008e\u0002"}, d2 = {"LINUX_COMPOSE_FRAME_INTERVAL_MS", "", "LinuxMpvComposeOverlay", "", "platformPlayer", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;", "keepOverlay", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[0[0]]", "composeButtons", "Landroidx/compose/ui/input/pointer/PointerButtons;", "Ljava/awt/event/MouseEvent;", "getComposeButtons", "(Ljava/awt/event/MouseEvent;)I", "composeKeyboardModifiers", "Landroidx/compose/ui/input/pointer/PointerKeyboardModifiers;", "getComposeKeyboardModifiers", "composeChangedButton", "Landroidx/compose/ui/input/pointer/PointerButton;", "getComposeChangedButton", "(Ljava/awt/event/MouseEvent;)Landroidx/compose/ui/input/pointer/PointerButton;", "KawaiiAnimesKMP:composeApp", "latestContent", "videoSize", "Lkotlin/Pair;"})
@SourceDebugExtension({"SMAP\nLinuxMpvComposeOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinuxMpvComposeOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/LinuxMpvComposeOverlayKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,271:1\n75#2:272\n1047#3,6:273\n1047#3,6:279\n1047#3,6:285\n1047#3,6:291\n1047#3,6:297\n85#4:303\n85#4:304\n117#4,2:305\n237#5,5:307\n237#5,5:312\n*S KotlinDebug\n*F\n+ 1 LinuxMpvComposeOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/LinuxMpvComposeOverlayKt\n*L\n54#1:272\n56#1:273,6\n60#1:279,6\n75#1:285,6\n89#1:291,6\n94#1:297,6\n55#1:303\n56#1:304\n56#1:305,2\n71#1:307,5\n91#1:312,5\n*E\n"})
public final class LinuxMpvComposeOverlayKt {
    private static final int LINUX_COMPOSE_FRAME_INTERVAL_MS = 16;

    private static final Unit LinuxMpvComposeOverlay$lambda$8(PlatformPlayer $platformPlayer, boolean $keepOverlay, Function2 $content, int $$changed, Composer $composer, int $force) {
        LinuxMpvComposeOverlay($platformPlayer, $keepOverlay, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Function2<Composer, Integer, Unit> LinuxMpvComposeOverlay$lambda$0(State<? extends Function2<? super Composer, ? super Integer, Unit>> state) {
        return (Function2) state.getValue();
    }

    private static final Pair<Integer, Integer> LinuxMpvComposeOverlay$lambda$2(MutableState<Pair<Integer, Integer>> mutableState) {
        return (Pair) ((State) mutableState).getValue();
    }

    @FunctionKeyMeta(key = -1599734464, startOffset = 1882, endOffset = 3538)
    @Composable
    @ComposableInferredTarget(scheme = "[0[0]]")
    public static final void LinuxMpvComposeOverlay(PlatformPlayer platformPlayer, boolean keepOverlay, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Intrinsics.checkNotNullParameter(platformPlayer, "platformPlayer");
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer2 = $composer.startRestartGroup(-1599734464);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(platformPlayer) : $composer2.changedInstance(platformPlayer) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(keepOverlay) ? 32 : LINUX_COMPOSE_FRAME_INTERVAL_MS;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        }
        if ($composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1599734464, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxMpvComposeOverlay (LinuxMpvComposeOverlay.kt:51)");
            }
            Component videoPanel = platformPlayer.getVideoPanel();
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
            Density density = (Density) $composer2.consume(this_$iv);
            State latestContent$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer2, 14 & ($dirty >> 6));
            boolean invalid$iv = $composer2.changed(videoPanel);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast(videoPanel.getWidth(), 0)), Integer.valueOf(RangesKt.coerceAtLeast(videoPanel.getHeight(), 0))), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            State state = (MutableState) obj;
            Component component = videoPanel;
            boolean invalid$iv2 = $composer2.changed(state) | $composer2.changedInstance(videoPanel);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v2) -> {
                    return LinuxMpvComposeOverlay$lambda$4$0(r0, r1, v2);
                };
                component = component;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            EffectsKt.DisposableEffect(component, (Function1) obj2, $composer2, 0);
            Pair pair = (Pair) state.getValue();
            int width = ((Number) pair.component1()).intValue();
            int height = ((Number) pair.component2()).intValue();
            boolean invalid$iv3 = $composer2.changed(width) | $composer2.changed(height) | $composer2.changed(density.getDensity()) | $composer2.changed(density.getFontScale()) | $composer2.changed(videoPanel);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (width <= 0 || height <= 0) ? null : new LinuxMpvComposeOverlayController(platformPlayer, videoPanel, width, height, density);
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            LinuxMpvComposeOverlayController controller = (LinuxMpvComposeOverlayController) obj3;
            boolean invalid$iv4 = $composer2.changedInstance(controller);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (v1) -> {
                    return LinuxMpvComposeOverlay$lambda$6$0(r0, v1);
                };
                controller = controller;
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            EffectsKt.DisposableEffect(controller, (Function1) obj4, $composer2, 0);
            boolean invalid$iv5 = $composer2.changedInstance(controller) | (($dirty & 112) == 32) | $composer2.changed(latestContent$delegate);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = () -> {
                    return LinuxMpvComposeOverlay$lambda$7$0(r0, r1, r2);
                };
                $composer2.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            EffectsKt.SideEffect((Function0) obj5, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return LinuxMpvComposeOverlay$lambda$8(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final DisposableEffectResult LinuxMpvComposeOverlay$lambda$4$0(final Component $videoPanel, final MutableState $videoSize$delegate, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        final ComponentListener componentListener = new ComponentAdapter() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxMpvComposeOverlayKt$LinuxMpvComposeOverlay$1$1$listener$1
            public final void componentResized(ComponentEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                LinuxMpvComposeOverlayKt.LinuxMpvComposeOverlay$lambda$4$0$publishSize($videoPanel, $videoSize$delegate);
            }

            public final void componentShown(ComponentEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                LinuxMpvComposeOverlayKt.LinuxMpvComposeOverlay$lambda$4$0$publishSize($videoPanel, $videoSize$delegate);
            }
        };
        $videoPanel.addComponentListener(componentListener);
        SwingUtilities.invokeLater(() -> {
            LinuxMpvComposeOverlay$lambda$4$0$publishSize$0(r0, r1);
        });
        return new DisposableEffectResult() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxMpvComposeOverlayKt$LinuxMpvComposeOverlay$lambda$4$0$$inlined$onDispose$1
            public final void dispose() {
                $videoPanel.removeComponentListener(componentListener);
            }
        };
    }

    private static final void LinuxMpvComposeOverlay$lambda$4$0$publishSize$0(Component $videoPanel, MutableState $videoSize$delegate) {
        LinuxMpvComposeOverlay$lambda$4$0$publishSize($videoPanel, $videoSize$delegate);
    }

    private static final DisposableEffectResult LinuxMpvComposeOverlay$lambda$6$0(final LinuxMpvComposeOverlayController $controller, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        if ($controller != null) {
            $controller.start();
        }
        return new DisposableEffectResult() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxMpvComposeOverlayKt$LinuxMpvComposeOverlay$lambda$6$0$$inlined$onDispose$1
            public final void dispose() {
                LinuxMpvComposeOverlayController linuxMpvComposeOverlayController = $controller;
                if (linuxMpvComposeOverlayController != null) {
                    linuxMpvComposeOverlayController.close();
                }
            }
        };
    }

    private static final Unit LinuxMpvComposeOverlay$lambda$7$0(LinuxMpvComposeOverlayController $controller, boolean $keepOverlay, State $latestContent$delegate) {
        if ($controller != null) {
            $controller.update($keepOverlay, (Function2) ComposableLambdaKt.composableLambdaInstance(-1854258163, true, (v1, v2) -> {
                return LinuxMpvComposeOverlay$lambda$7$0$0(r4, v1, v2);
            }));
        }
        return Unit.INSTANCE;
    }

    private static final int getComposeButtons(MouseEvent $this$composeButtons) {
        return PointerEvent_skikoKt.PointerButtons$default(($this$composeButtons.getModifiersEx() & 1024) != 0 || ($this$composeButtons.getID() == 501 && $this$composeButtons.getButton() == 1), ($this$composeButtons.getModifiersEx() & 4096) != 0 || ($this$composeButtons.getID() == 501 && $this$composeButtons.getButton() == 3), ($this$composeButtons.getModifiersEx() & 2048) != 0 || ($this$composeButtons.getID() == 501 && $this$composeButtons.getButton() == 2), false, false, 24, (Object) null);
    }

    private static final int getComposeKeyboardModifiers(MouseEvent $this$composeKeyboardModifiers) {
        return PointerEvent_skikoKt.PointerKeyboardModifiers$default($this$composeKeyboardModifiers.isControlDown(), $this$composeKeyboardModifiers.isMetaDown(), $this$composeKeyboardModifiers.isAltDown(), $this$composeKeyboardModifiers.isShiftDown(), $this$composeKeyboardModifiers.isAltGraphDown(), false, false, false, false, false, 992, (Object) null);
    }

    private static final PointerButton getComposeChangedButton(MouseEvent $this$composeChangedButton) {
        switch ($this$composeChangedButton.getButton()) {
            case 0:
                return null;
            case 1:
                return PointerButton.box-impl(PointerButton.Companion.getPrimary-UOkNmuc());
            case 2:
                return PointerButton.box-impl(PointerButton.Companion.getTertiary-UOkNmuc());
            case 3:
                return PointerButton.box-impl(PointerButton.Companion.getSecondary-UOkNmuc());
            default:
                return PointerButton.box-impl(PointerButton.constructor-impl($this$composeChangedButton.getButton() - 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LinuxMpvComposeOverlay$lambda$4$0$publishSize(Component videoPanel, MutableState<Pair<Integer, Integer>> mutableState) {
        mutableState.setValue(TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast(videoPanel.getWidth(), 0)), Integer.valueOf(RangesKt.coerceAtLeast(videoPanel.getHeight(), 0))));
    }

    @FunctionKeyMeta(key = -1854258163, startOffset = 3511, endOffset = 3530)
    @Composable
    private static final Unit LinuxMpvComposeOverlay$lambda$7$0$0(State $latestContent$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1854258163, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxMpvComposeOverlay.<anonymous>.<anonymous>.<anonymous> (LinuxMpvComposeOverlay.kt:94)");
            }
            ((Function2) $latestContent$delegate.getValue()).invoke($composer, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ PointerButton access$getComposeChangedButton(MouseEvent $receiver) {
        switch ($receiver.getButton()) {
            case 0:
                return null;
            case 1:
                return PointerButton.box-impl(PointerButton.Companion.getPrimary-UOkNmuc());
            case 2:
                return PointerButton.box-impl(PointerButton.Companion.getTertiary-UOkNmuc());
            case 3:
                return PointerButton.box-impl(PointerButton.Companion.getSecondary-UOkNmuc());
            default:
                return PointerButton.box-impl(PointerButton.constructor-impl($receiver.getButton() - 1));
        }
    }
}
