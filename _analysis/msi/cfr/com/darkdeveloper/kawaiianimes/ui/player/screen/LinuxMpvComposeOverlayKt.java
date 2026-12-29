/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.DisposableEffectResult
 *  androidx.compose.runtime.DisposableEffectScope
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.input.pointer.PointerButton
 *  androidx.compose.ui.input.pointer.PointerEvent_skikoKt
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.unit.Density
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.input.pointer.PointerButton;
import androidx.compose.ui.input.pointer.PointerEvent_skikoKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxMpvComposeOverlayController;
import com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxMpvComposeOverlayKt;
import java.awt.Component;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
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

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000L\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001aB\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00030\t\u00a2\u0006\u0002\b\nH\u0001b\u0002\b\nb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u00a2\u0006\u0002\u0010\u000b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u0018\u0010\u000f\u001a\u00020\u0010*\u00020\u00118BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u0018\u0010\u0014\u001a\u00020\u0015*\u00020\u00118BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0013\"\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u0018*\u00020\u00118BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u00a8\u0006\u001b\u00b2\u0006\u0015\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\u00030\t\u00a2\u0006\u0002\b\nX\u008a\u0084\u0002\u00b2\u0006\u0016\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u001eX\u008a\u008e\u0002"}, d2={"LINUX_COMPOSE_FRAME_INTERVAL_MS", "", "LinuxMpvComposeOverlay", "", "platformPlayer", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;", "keepOverlay", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[0[0]]", "composeButtons", "Landroidx/compose/ui/input/pointer/PointerButtons;", "Ljava/awt/event/MouseEvent;", "getComposeButtons", "(Ljava/awt/event/MouseEvent;)I", "composeKeyboardModifiers", "Landroidx/compose/ui/input/pointer/PointerKeyboardModifiers;", "getComposeKeyboardModifiers", "composeChangedButton", "Landroidx/compose/ui/input/pointer/PointerButton;", "getComposeChangedButton", "(Ljava/awt/event/MouseEvent;)Landroidx/compose/ui/input/pointer/PointerButton;", "KawaiiAnimesKMP:composeApp", "latestContent", "videoSize", "Lkotlin/Pair;"})
@SourceDebugExtension(value={"SMAP\nLinuxMpvComposeOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinuxMpvComposeOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/LinuxMpvComposeOverlayKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,271:1\n75#2:272\n1047#3,6:273\n1047#3,6:279\n1047#3,6:285\n1047#3,6:291\n1047#3,6:297\n85#4:303\n85#4:304\n117#4,2:305\n237#5,5:307\n237#5,5:312\n*S KotlinDebug\n*F\n+ 1 LinuxMpvComposeOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/LinuxMpvComposeOverlayKt\n*L\n54#1:272\n56#1:273,6\n60#1:279,6\n75#1:285,6\n89#1:291,6\n94#1:297,6\n55#1:303\n56#1:304\n56#1:305,2\n71#1:307,5\n91#1:312,5\n*E\n"})
public final class LinuxMpvComposeOverlayKt {
    private static final int LINUX_COMPOSE_FRAME_INTERVAL_MS = 16;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[0[0]]")
    @FunctionKeyMeta(key=-1599734464, startOffset=1882, endOffset=3538)
    public static final void LinuxMpvComposeOverlay(PlatformPlayer platformPlayer, boolean keepOverlay, Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed) {
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)platformPlayer, (String)"platformPlayer");
        Intrinsics.checkNotNullParameter(content, (String)"content");
        $composer = $composer.startRestartGroup(-1599734464);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)platformPlayer) : $composer.changedInstance((Object)platformPlayer)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(keepOverlay) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(content) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            Object object;
            Object object2;
            Composer $this$cache$iv;
            LinuxMpvComposeOverlayController controller;
            Object object3;
            void $this$cache$iv2;
            Object object4;
            Object object5;
            MutableState value$iv;
            Composer $this$cache$iv3;
            void this_$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1599734464, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxMpvComposeOverlay (LinuxMpvComposeOverlay.kt:51)");
            }
            Component videoPanel2 = platformPlayer.getVideoPanel();
            CompositionLocal compositionLocal = (CompositionLocal)CompositionLocalsKt.getLocalDensity();
            Composer composer = $composer;
            Object object6 = composer.consume((CompositionLocal)this_$iv);
            Object density = (Density)object6;
            State latestContent$delegate = SnapshotStateKt.rememberUpdatedState(content, (Composer)$composer, (int)(0xE & $dirty >> 6));
            Composer composer2 = $composer;
            boolean invalid$iv = $composer.changed((Object)videoPanel2);
            Object it$iv = $this$cache$iv3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default((Object)TuplesKt.to((Object)RangesKt.coerceAtLeast((int)videoPanel2.getWidth(), (int)0), (Object)RangesKt.coerceAtLeast((int)videoPanel2.getHeight(), (int)0)), null, (int)2, null);
                $this$cache$iv3.updateRememberedValue((Object)value$iv);
                object5 = value$iv;
            } else {
                object5 = it$iv;
            }
            MutableState videoSize$delegate22 = invalid$iv = (MutableState)object5;
            Component component = videoPanel2;
            $this$cache$iv3 = $composer;
            invalid$iv2 = $composer.changed((Object)videoSize$delegate22) | $composer.changedInstance((Object)videoPanel2);
            it$iv = $this$cache$iv3.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                component = invalid$iv2 = component;
                value$iv = arg_0 -> LinuxMpvComposeOverlayKt.LinuxMpvComposeOverlay$lambda$4$0(videoPanel2, videoSize$delegate22, arg_0);
                $this$cache$iv3.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv;
            }
            Function1 invalid$iv2 = (Function1)object4;
            EffectsKt.DisposableEffect((Object)component, (Function1)invalid$iv2, (Composer)$composer, (int)0);
            videoSize$delegate22 = (State)videoSize$delegate22;
            invalid$iv2 = (Pair)videoSize$delegate22.getValue();
            int width = ((Number)invalid$iv2.component1()).intValue();
            int height = ((Number)invalid$iv2.component2()).intValue();
            float it$iv2 = density.getDensity();
            float videoSize$delegate22 = density.getFontScale();
            value$iv = $composer;
            boolean invalid$iv3 = $composer.changed(width) | $composer.changed(height) | $composer.changed(it$iv2) | $composer.changed(videoSize$delegate22) | $composer.changed((Object)videoPanel2);
            Object it$iv3 = $this$cache$iv2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                LinuxMpvComposeOverlayController value$iv2 = width > 0 && height > 0 ? new LinuxMpvComposeOverlayController(platformPlayer, videoPanel2, width, height, (Density)density) : null;
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object3 = value$iv2;
            } else {
                object3 = it$iv3;
            }
            density = (LinuxMpvComposeOverlayController)object3;
            LinuxMpvComposeOverlayController linuxMpvComposeOverlayController = controller = density;
            it$iv3 = $composer;
            boolean invalid$iv4 = $composer.changedInstance((Object)controller);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv4 || it$iv == Composer.Companion.getEmpty()) {
                LinuxMpvComposeOverlayController linuxMpvComposeOverlayController2;
                linuxMpvComposeOverlayController = linuxMpvComposeOverlayController2 = linuxMpvComposeOverlayController;
                Function1 value$iv3 = arg_0 -> LinuxMpvComposeOverlayKt.LinuxMpvComposeOverlay$lambda$6$0(controller, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                object2 = value$iv3;
            } else {
                object2 = it$iv;
            }
            it$iv = (Function1)object2;
            EffectsKt.DisposableEffect((Object)linuxMpvComposeOverlayController, (Function1)it$iv, (Composer)$composer, (int)0);
            $this$cache$iv = $composer;
            invalid$iv = $composer.changedInstance((Object)controller) | ($dirty & 0x70) == 32 | $composer.changed((Object)latestContent$delegate);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Function0 value$iv4 = () -> LinuxMpvComposeOverlayKt.LinuxMpvComposeOverlay$lambda$7$0(controller, keepOverlay, latestContent$delegate);
                $this$cache$iv.updateRememberedValue((Object)value$iv4);
                object = value$iv4;
            } else {
                object = it$iv;
            }
            Function0 function0 = (Function0)object;
            EffectsKt.SideEffect((Function0)function0, (Composer)$composer, (int)0);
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
            PlatformPlayer platformPlayer2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LinuxMpvComposeOverlayKt.LinuxMpvComposeOverlay$lambda$8(platformPlayer2, (boolean)var1_1, (Function2)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final int getComposeButtons(MouseEvent $this$composeButtons) {
        MouseEvent mouseEvent;
        return PointerEvent_skikoKt.PointerButtons$default((($this$composeButtons.getModifiersEx() & 0x400) != 0 || $this$composeButtons.getID() == 501 && $this$composeButtons.getButton() == 1 ? 1 : 0) != 0, (($this$composeButtons.getModifiersEx() & 0x1000) != 0 || $this$composeButtons.getID() == 501 && $this$composeButtons.getButton() == 3 ? 1 : 0) != 0, (($this$composeButtons.getModifiersEx() & 0x800) != 0 || $this$composeButtons.getID() == 501 && mouseEvent.getButton() == 2 ? 1 : 0) != 0, (boolean)false, (boolean)false, (int)24, null);
    }

    private static final int getComposeKeyboardModifiers(MouseEvent $this$composeKeyboardModifiers) {
        MouseEvent mouseEvent;
        return PointerEvent_skikoKt.PointerKeyboardModifiers$default((boolean)$this$composeKeyboardModifiers.isControlDown(), (boolean)$this$composeKeyboardModifiers.isMetaDown(), (boolean)$this$composeKeyboardModifiers.isAltDown(), (boolean)$this$composeKeyboardModifiers.isShiftDown(), (boolean)mouseEvent.isAltGraphDown(), (boolean)false, (boolean)false, (boolean)false, (boolean)false, (boolean)false, (int)992, null);
    }

    private static final PointerButton getComposeChangedButton(MouseEvent $this$composeChangedButton) {
        MouseEvent mouseEvent;
        switch ($this$composeChangedButton.getButton()) {
            case 0: {
                return null;
            }
            case 1: {
                return PointerButton.box-impl((int)PointerButton.Companion.getPrimary-UOkNmuc());
            }
            case 2: {
                return PointerButton.box-impl((int)PointerButton.Companion.getTertiary-UOkNmuc());
            }
            case 3: {
                return PointerButton.box-impl((int)PointerButton.Companion.getSecondary-UOkNmuc());
            }
        }
        return PointerButton.box-impl((int)PointerButton.constructor-impl((int)(mouseEvent.getButton() - 1)));
    }

    private static final void LinuxMpvComposeOverlay$lambda$4$0$publishSize(Component videoPanel2, MutableState<Pair<Integer, Integer>> videoSize$delegate) {
        MutableState<Pair<Integer, Integer>> mutableState;
        Pair pair = TuplesKt.to((Object)RangesKt.coerceAtLeast((int)videoPanel2.getWidth(), (int)0), (Object)RangesKt.coerceAtLeast((int)mutableState.getHeight(), (int)0));
        mutableState = videoSize$delegate;
        mutableState.setValue((Object)pair);
    }

    private static final Function2<Composer, Integer, Unit> LinuxMpvComposeOverlay$lambda$0(State<? extends Function2<? super Composer, ? super Integer, Unit>> $latestContent$delegate) {
        State<? extends Function2<? super Composer, ? super Integer, Unit>> state2 = $latestContent$delegate;
        return (Function2)state2.getValue();
    }

    private static final Pair<Integer, Integer> LinuxMpvComposeOverlay$lambda$2(MutableState<Pair<Integer, Integer>> $videoSize$delegate) {
        State state2 = (State)$videoSize$delegate;
        return (Pair)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void LinuxMpvComposeOverlay$lambda$3(MutableState<Pair<Integer, Integer>> $videoSize$delegate, Pair<Integer, Integer> pair) {
        void var1_1;
        MutableState<Pair<Integer, Integer>> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static final void LinuxMpvComposeOverlay$lambda$4$0$publishSize$0(Component $videoPanel, MutableState $videoSize$delegate) {
        void var1_1;
        LinuxMpvComposeOverlayKt.LinuxMpvComposeOverlay$lambda$4$0$publishSize($videoPanel, (MutableState<Pair<Integer, Integer>>)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static final DisposableEffectResult LinuxMpvComposeOverlay$lambda$4$0(Component $videoPanel, MutableState $videoSize$delegate, DisposableEffectScope $this$DisposableEffect) {
        void var2_2;
        Component component;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$DisposableEffect, (String)"$this$DisposableEffect");
        ComponentAdapter listener2 = new ComponentAdapter($videoPanel, (MutableState<Pair<Integer, Integer>>)$videoSize$delegate){
            private /* synthetic */ Component $videoPanel;
            private /* synthetic */ MutableState<Pair<Integer, Integer>> $videoSize$delegate;
            {
                void var2_2;
                void var1_1;
                this.$videoPanel = var1_1;
                this.$videoSize$delegate = var2_2;
            }

            public final void componentResized(ComponentEvent event) {
                Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                LinuxMpvComposeOverlayKt.access$LinuxMpvComposeOverlay$lambda$4$0$publishSize(this.$videoPanel, this.$videoSize$delegate);
            }

            public final void componentShown(ComponentEvent event) {
                Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                LinuxMpvComposeOverlayKt.access$LinuxMpvComposeOverlay$lambda$4$0$publishSize(this.$videoPanel, this.$videoSize$delegate);
            }
        };
        $videoPanel.addComponentListener(listener2);
        SwingUtilities.invokeLater(() -> LinuxMpvComposeOverlayKt.LinuxMpvComposeOverlay$lambda$4$0$publishSize$0($videoPanel, (MutableState)var1_1));
        return new DisposableEffectResult(component, var2_2){
            private /* synthetic */ Component $videoPanel$inlined;
            private /* synthetic */ LinuxMpvComposeOverlay.1.1.listener.1 $listener$inlined;
            {
                this.$videoPanel$inlined = component;
                this.$listener$inlined = var2_2;
            }

            public final void dispose() {
                this.$videoPanel$inlined.removeComponentListener(this.$listener$inlined);
            }
        };
    }

    private static final DisposableEffectResult LinuxMpvComposeOverlay$lambda$6$0(LinuxMpvComposeOverlayController $controller, DisposableEffectScope $this$DisposableEffect) {
        LinuxMpvComposeOverlayController linuxMpvComposeOverlayController;
        block0: {
            Intrinsics.checkNotNullParameter((Object)$this$DisposableEffect, (String)"$this$DisposableEffect");
            LinuxMpvComposeOverlayController linuxMpvComposeOverlayController2 = $controller;
            if (linuxMpvComposeOverlayController2 == null) break block0;
            linuxMpvComposeOverlayController2.start();
        }
        return new DisposableEffectResult(linuxMpvComposeOverlayController){
            private /* synthetic */ LinuxMpvComposeOverlayController $controller$inlined;
            {
                this.$controller$inlined = linuxMpvComposeOverlayController;
            }

            public final void dispose() {
                LinuxMpvComposeOverlayController linuxMpvComposeOverlayController = this.$controller$inlined;
                if (linuxMpvComposeOverlayController != null) {
                    linuxMpvComposeOverlayController.close();
                    return;
                }
            }
        };
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1854258163, startOffset=3511, endOffset=3530)
    private static final Unit LinuxMpvComposeOverlay$lambda$7$0$0(State $latestContent$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            State state2;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-1854258163, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxMpvComposeOverlay.<anonymous>.<anonymous>.<anonymous> (LinuxMpvComposeOverlay.kt:94)");
            }
            State state3 = state2;
            state2 = state3;
            state2 = state3;
            ((Function2)state3.getValue()).invoke((Object)$composer, (Object)0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LinuxMpvComposeOverlay$lambda$7$0(LinuxMpvComposeOverlayController $controller, boolean $keepOverlay, State $latestContent$delegate) {
        block0: {
            void var2_2;
            void var1_1;
            LinuxMpvComposeOverlayController linuxMpvComposeOverlayController = $controller;
            if (linuxMpvComposeOverlayController == null) break block0;
            linuxMpvComposeOverlayController.update((boolean)var1_1, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.composableLambdaInstance((int)-1854258163, (boolean)true, (arg_0, arg_1) -> LinuxMpvComposeOverlayKt.LinuxMpvComposeOverlay$lambda$7$0$0((State)var2_2, arg_0, arg_1))));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LinuxMpvComposeOverlay$lambda$8(PlatformPlayer $platformPlayer, boolean $keepOverlay, Function2 $content, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        LinuxMpvComposeOverlayKt.LinuxMpvComposeOverlay($platformPlayer, (boolean)var1_1, (Function2<? super Composer, ? super Integer, Unit>)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ int access$getComposeButtons(MouseEvent $receiver) {
        MouseEvent mouseEvent = $receiver;
        return PointerEvent_skikoKt.PointerButtons$default(((mouseEvent.getModifiersEx() & 0x400) != 0 || mouseEvent.getID() == 501 && mouseEvent.getButton() == 1 ? 1 : 0) != 0, ((mouseEvent.getModifiersEx() & 0x1000) != 0 || mouseEvent.getID() == 501 && mouseEvent.getButton() == 3 ? 1 : 0) != 0, ((mouseEvent.getModifiersEx() & 0x800) != 0 || mouseEvent.getID() == 501 && mouseEvent.getButton() == 2 ? 1 : 0) != 0, (boolean)false, (boolean)false, (int)24, null);
    }

    public static final /* synthetic */ int access$getComposeKeyboardModifiers(MouseEvent $receiver) {
        MouseEvent mouseEvent = $receiver;
        return PointerEvent_skikoKt.PointerKeyboardModifiers$default((boolean)mouseEvent.isControlDown(), (boolean)mouseEvent.isMetaDown(), (boolean)mouseEvent.isAltDown(), (boolean)mouseEvent.isShiftDown(), (boolean)mouseEvent.isAltGraphDown(), (boolean)false, (boolean)false, (boolean)false, (boolean)false, (boolean)false, (int)992, null);
    }

    public static final /* synthetic */ PointerButton access$getComposeChangedButton(MouseEvent $receiver) {
        MouseEvent mouseEvent = $receiver;
        switch (mouseEvent.getButton()) {
            case 0: {
                return null;
            }
            case 1: {
                return PointerButton.box-impl((int)PointerButton.Companion.getPrimary-UOkNmuc());
            }
            case 2: {
                return PointerButton.box-impl((int)PointerButton.Companion.getTertiary-UOkNmuc());
            }
            case 3: {
                return PointerButton.box-impl((int)PointerButton.Companion.getSecondary-UOkNmuc());
            }
        }
        return PointerButton.box-impl((int)PointerButton.constructor-impl((int)(mouseEvent.getButton() - 1)));
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$LinuxMpvComposeOverlay$lambda$4$0$publishSize(Component videoPanel2, MutableState videoSize$delegate) {
        void var1_1;
        LinuxMpvComposeOverlayKt.LinuxMpvComposeOverlay$lambda$4$0$publishSize(videoPanel2, (MutableState<Pair<Integer, Integer>>)var1_1);
    }
}

