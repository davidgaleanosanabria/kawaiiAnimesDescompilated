/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.ScrollKt
 *  androidx.compose.foundation.ScrollState
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.material3.AlertDialog_skikoKt
 *  androidx.compose.material3.ButtonColors
 *  androidx.compose.material3.ButtonDefaults
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.AlertDialog_skikoKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$PremiumSessionCardKt;
import com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionUiState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u001ac\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nH\u0007b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u00a2\u0006\u0002\u0010\f\u00a8\u0006\u0011\u00b2\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u008e\u0002\u00b2\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u008a\u008e\u0002"}, d2={"PremiumSessionCard", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionUiState;", "onRefresh", "Lkotlin/Function0;", "onActivate", "modifier", "Landroidx/compose/ui/Modifier;", "onRevoke", "Lkotlin/Function1;", "", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionUiState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "open", "", "selected", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;"})
@SourceDebugExtension(value={"SMAP\nPremiumSessionCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PremiumSessionCard.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1047#2,6:62\n1047#2,6:68\n1047#2,6:74\n1047#2,6:80\n1047#2,6:86\n1047#2,6:98\n1047#2,6:104\n1047#2,6:144\n85#3:92\n117#3,2:93\n85#3:95\n117#3,2:96\n142#4:110\n87#5:111\n85#5,8:112\n94#5:154\n81#6,6:120\n88#6,6:135\n96#6:153\n402#7,9:126\n411#7:141\n412#7,2:151\n2199#8:142\n2200#8:150\n1#9:143\n*S KotlinDebug\n*F\n+ 1 PremiumSessionCard.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionCardKt\n*L\n22#1:62,6\n24#1:68,6\n25#1:74,6\n26#1:80,6\n31#1:86,6\n52#1:98,6\n58#1:104,6\n43#1:144,6\n24#1:92\n24#1:93,2\n25#1:95\n25#1:96,2\n34#1:110\n34#1:111\n34#1:112,8\n34#1:154\n34#1:120,6\n34#1:135,6\n34#1:153\n34#1:126,9\n34#1:141\n34#1:151,2\n40#1:142\n40#1:150\n*E\n"})
public final class PremiumSessionCardKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1370466487, startOffset=648, endOffset=3180)
    public static final void PremiumSessionCard(PremiumSessionUiState state2, Function0<Unit> onRefresh, Function0<Unit> onActivate, Modifier modifier, Function1<? super String, Unit> onRevoke, Composer $composer, int $changed, int n) {
        int $dirty;
        block34: {
            int n2;
            int n3;
            block33: {
                block32: {
                    block31: {
                        int n4;
                        int n5;
                        block30: {
                            block29: {
                                Intrinsics.checkNotNullParameter((Object)state2, (String)"state");
                                Intrinsics.checkNotNullParameter(onRefresh, (String)"onRefresh");
                                Intrinsics.checkNotNullParameter(onActivate, (String)"onActivate");
                                $composer = $composer.startRestartGroup(1370466487);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 4 : 2;
                                }
                                if (($changed & 0x30) == 0) {
                                    $dirty |= $composer.changedInstance(onRefresh) ? 32 : 16;
                                }
                                if ((n & 8) == 0) break block29;
                                n5 = $dirty;
                                n4 = 3072;
                                break block30;
                            }
                            if (($changed & 0xC00) != 0) break block31;
                            n5 = $dirty;
                            n4 = $composer.changed((Object)modifier) ? 2048 : 1024;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x10) == 0) break block32;
                    n3 = $dirty;
                    n2 = 24576;
                    break block33;
                }
                if (($changed & 0x6000) != 0) break block34;
                n3 = $dirty;
                n2 = $composer.changedInstance(onRevoke) ? 16384 : 8192;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x2413) != 9234, $dirty & 1)) {
            Object object;
            Object object2;
            MutableState mutableState;
            Composer $this$cache$iv;
            Object it$iv;
            Composer $this$cache$iv2;
            if ((n & 8) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 0x10) != 0) {
                Function1 function1;
                Object object3;
                $this$cache$iv2 = $composer;
                Object it$iv2 = $this$cache$iv2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Function1 value$iv = PremiumSessionCardKt::PremiumSessionCard$lambda$0$0;
                    $this$cache$iv2.updateRememberedValue((Object)value$iv);
                    object3 = value$iv;
                } else {
                    object3 = it$iv2;
                }
                onRevoke = function1 = (Function1)object3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1370466487, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionCard (PremiumSessionCard.kt:22)");
            }
            if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                mutableState = value$iv;
            } else {
                mutableState = value$iv;
            }
            $this$cache$iv2 = mutableState;
            MutableState open$delegate = $this$cache$iv2;
            $this$cache$iv = $composer;
            Object it$iv3 = $this$cache$iv.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                MutableState value$iv = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv3;
            }
            $this$cache$iv = (MutableState)object2;
            MutableState selected$delegate = $this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv = ($dirty & 0x70) == 32;
            it$iv3 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                Function0 value$iv = () -> PremiumSessionCardKt.PremiumSessionCard$lambda$7$0(onRefresh, open$delegate, selected$delegate);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv3;
            }
            $this$cache$iv = (Function0)object;
            ButtonKt.OutlinedButton((Function0)$this$cache$iv, (Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (boolean)false, null, (ButtonColors)ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurface-0d7_KjU(), 0L, 0L, $composer, 24576, 13), null, null, null, null, ComposableSingletons$PremiumSessionCardKt.INSTANCE.getLambda$-119202263$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x30000000, (int)492);
            $this$cache$iv = open$delegate;
            $this$cache$iv = (State)$this$cache$iv;
            if (((Boolean)$this$cache$iv.getValue()).booleanValue()) {
                Object object4;
                $composer.startReplaceGroup(-1536643681);
                $this$cache$iv = $composer;
                invalid$iv = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)state2);
                it$iv3 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                    Function0 value$iv = () -> PremiumSessionCardKt.PremiumSessionCard$lambda$8$0(state2, open$delegate, selected$delegate);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object4 = value$iv;
                } else {
                    object4 = it$iv3;
                }
                Function0 function0 = (Function0)object4;
                AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0)function0, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1240392522, (boolean)true, (arg_0, arg_1) -> PremiumSessionCardKt.PremiumSessionCard$lambda$9(state2, onRevoke, onRefresh, selected$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)767156872, (boolean)true, (arg_0, arg_1) -> PremiumSessionCardKt.PremiumSessionCard$lambda$10(state2, selected$delegate, open$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)293921222, (boolean)true, (arg_0, arg_1) -> PremiumSessionCardKt.PremiumSessionCard$lambda$11(selected$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)57303397, (boolean)true, (arg_0, arg_1) -> PremiumSessionCardKt.PremiumSessionCard$lambda$12(state2, selected$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), null, (long)0L, (long)0L, (long)0L, (long)0L, (float)0.0f, null, (Composer)$composer, (int)1772592, (int)0, (int)16276);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-389491797);
                $composer.endReplaceGroup();
            }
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
            PremiumSessionUiState premiumSessionUiState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PremiumSessionCardKt.PremiumSessionCard$lambda$13(premiumSessionUiState, (Function0)var1_1, (Function0)var2_2, (Modifier)var3_3, onRevoke, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final boolean PremiumSessionCard$lambda$2(MutableState<Boolean> $open$delegate) {
        State state2 = (State)$open$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void PremiumSessionCard$lambda$3(MutableState<Boolean> $open$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final PremiumDevice PremiumSessionCard$lambda$5(MutableState<PremiumDevice> $selected$delegate) {
        State state2 = (State)$selected$delegate;
        return (PremiumDevice)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void PremiumSessionCard$lambda$6(MutableState<PremiumDevice> $selected$delegate, PremiumDevice premiumDevice) {
        void var1_1;
        MutableState<PremiumDevice> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final Unit PremiumSessionCard$lambda$0$0(String it) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumSessionCard$lambda$7$0(Function0 $onRefresh, MutableState $open$delegate, MutableState $selected$delegate) {
        Function0 function0;
        void var2_2;
        PremiumSessionCardKt.PremiumSessionCard$lambda$3((MutableState<Boolean>)$open$delegate, true);
        PremiumSessionCardKt.PremiumSessionCard$lambda$6((MutableState<PremiumDevice>)var2_2, null);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumSessionCard$lambda$8$0(PremiumSessionUiState $state, MutableState $open$delegate, MutableState $selected$delegate) {
        if (!$state.getLoading()) {
            void var2_2;
            void var1_1;
            PremiumSessionCardKt.PremiumSessionCard$lambda$3((MutableState<Boolean>)var1_1, false);
            PremiumSessionCardKt.PremiumSessionCard$lambda$6((MutableState<PremiumDevice>)var2_2, null);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumSessionCard$lambda$9$0$0(Function1 $onRevoke, MutableState $selected$delegate) {
        void var1_1;
        PremiumDevice premiumDevice = PremiumSessionCardKt.PremiumSessionCard$lambda$5((MutableState<PremiumDevice>)$selected$delegate);
        Intrinsics.checkNotNull((Object)premiumDevice);
        $onRevoke.invoke((Object)premiumDevice.getDeviceId());
        PremiumSessionCardKt.PremiumSessionCard$lambda$6((MutableState<PremiumDevice>)var1_1, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1240392522, startOffset=2667, endOffset=2967)
    private static final Unit PremiumSessionCard$lambda$9(PremiumSessionUiState $state2, Function1 $onRevoke, Function0 $onRefresh, MutableState $selected$delegate, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1240392522, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionCard.<anonymous> (PremiumSessionCard.kt:51)");
            }
            if (PremiumSessionCardKt.PremiumSessionCard$lambda$5((MutableState<PremiumDevice>)$selected$delegate) != null) {
                Object object;
                Function0 function0;
                void var2_4;
                void $this$cache$iv;
                $composer.startReplaceGroup(-1364951332);
                boolean $state2 = !$state2.getLoading();
                $onRefresh = $onRevoke;
                Composer $changed2 = $composer;
                boolean invalid$iv = $composer.changed((Object)$onRefresh);
                Object it$iv = $this$cache$iv.rememberedValue();
                if (var2_4 != false || it$iv == Composer.Companion.getEmpty()) {
                    void var3_5;
                    Function0 value$iv = () -> PremiumSessionCardKt.PremiumSessionCard$lambda$9$0$0($onRevoke, (MutableState)var3_5);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = function0;
                } else {
                    object = it$iv;
                }
                function0 = (Function0)object;
                ButtonKt.TextButton((Function0)function0, null, (boolean)$state2, null, null, null, null, null, null, ComposableSingletons$PremiumSessionCardKt.INSTANCE.getLambda$1944310514$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x30000000, (int)506);
                $composer.endReplaceGroup();
            } else {
                PremiumSessionUiState premiumSessionUiState;
                void var2_3;
                $composer.startReplaceGroup(-1983687846);
                ButtonKt.TextButton((Function0)var2_3, null, (!premiumSessionUiState.getLoading() ? 1 : 0) != 0, null, null, null, null, null, null, ComposableSingletons$PremiumSessionCardKt.INSTANCE.getLambda$-1198590263$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x30000000, (int)506);
                $composer.endReplaceGroup();
            }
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
    private static final Unit PremiumSessionCard$lambda$10$0$0(MutableState $selected$delegate, MutableState $open$delegate) {
        if (PremiumSessionCardKt.PremiumSessionCard$lambda$5((MutableState<PremiumDevice>)$selected$delegate) != null) {
            MutableState mutableState;
            PremiumSessionCardKt.PremiumSessionCard$lambda$6((MutableState<PremiumDevice>)mutableState, null);
        } else {
            void var1_1;
            PremiumSessionCardKt.PremiumSessionCard$lambda$3((MutableState<Boolean>)var1_1, false);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1050050517, startOffset=3115, endOffset=3169)
    private static final Unit PremiumSessionCard$lambda$10$1(MutableState $selected$delegate, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            MutableState mutableState;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-1050050517, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionCard.<anonymous>.<anonymous> (PremiumSessionCard.kt:57)");
            }
            TextKt.Text-Nvy7gAk((String)(PremiumSessionCardKt.PremiumSessionCard$lambda$5((MutableState<PremiumDevice>)mutableState) != null ? "Volver" : "Cerrar"), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=767156872, startOffset=2993, endOffset=3171)
    private static final Unit PremiumSessionCard$lambda$10(PremiumSessionUiState $state, MutableState $selected$delegate, MutableState $open$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var1_2;
            Object object;
            Function0 function0;
            PremiumSessionUiState premiumSessionUiState;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)767156872, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionCard.<anonymous> (PremiumSessionCard.kt:56)");
            }
            boolean bl = !premiumSessionUiState.getLoading();
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Function0 value$iv = () -> PremiumSessionCardKt.PremiumSessionCard$lambda$10$0$0($selected$delegate, $open$delegate);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = function0;
            } else {
                object = it$iv;
            }
            function0 = (Function0)object;
            ButtonKt.TextButton((Function0)function0, null, (boolean)bl, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1050050517, (boolean)true, (arg_0, arg_1, arg_2) -> PremiumSessionCardKt.PremiumSessionCard$lambda$10$1((MutableState)var1_2, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)0x30000006, (int)506);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var3_4;
            var3_4.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=293921222, startOffset=1397, endOffset=1483)
    private static final Unit PremiumSessionCard$lambda$11(MutableState $selected$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            MutableState mutableState;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)293921222, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionCard.<anonymous> (PremiumSessionCard.kt:31)");
            }
            TextKt.Text-Nvy7gAk((String)(PremiumSessionCardKt.PremiumSessionCard$lambda$5((MutableState<PremiumDevice>)mutableState) != null ? "\u00bfCerrar esta sesi\u00f3n?" : "Tus dispositivos Premium"), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit PremiumSessionCard$lambda$12$0$0$1$0(PremiumDevice $device, MutableState $selected$delegate) {
        PremiumDevice premiumDevice;
        PremiumSessionCardKt.PremiumSessionCard$lambda$6((MutableState<PremiumDevice>)$selected$delegate, premiumDevice);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=57303397, startOffset=1500, endOffset=2641)
    private static final Unit PremiumSessionCard$lambda$12(PremiumSessionUiState $state, MutableState $selected$delegate, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            String string2;
            Object object;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)57303397, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionCard.<anonymous> (PremiumSessionCard.kt:33)");
            }
            Modifier $changed2 = ScrollKt.verticalScroll$default((Modifier)((Modifier)Modifier.Companion), (ScrollState)ScrollKt.rememberScrollState((int)0, (Composer)$composer, (int)0, (int)1), (boolean)false, null, (boolean)false, (int)14, null);
            Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Object $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)object, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            if (PremiumSessionCardKt.PremiumSessionCard$lambda$5((MutableState<PremiumDevice>)$selected$delegate) != null) {
                $composer.startReplaceGroup(-1063766161);
                PremiumDevice premiumDevice = PremiumSessionCardKt.PremiumSessionCard$lambda$5((MutableState<PremiumDevice>)$selected$delegate);
                Intrinsics.checkNotNull((Object)premiumDevice);
                TextKt.Text-Nvy7gAk((String)(premiumDevice.getDescription() + "\nSu sesi\u00f3n se cerrar\u00e1. Tus listas y progreso se conservan."), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
            } else {
                $composer.startReplaceGroup(-1063610665);
                TextKt.Text-Nvy7gAk((String)"Hasta 2 dispositivos en la misma conexi\u00f3n. Si inicias sesi\u00f3n desde otra red, se cierran las sesiones anteriores.", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
                if ($state.getLoading()) {
                    $composer.startReplaceGroup(519884436);
                    TextKt.Text-Nvy7gAk((String)"Consultando tus dispositivos\u2026", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1063416109);
                    $composer.endReplaceGroup();
                }
                PremiumSessionStatus premiumSessionStatus = $state.getStatus();
                object = premiumSessionStatus != null ? premiumSessionStatus.getDevices() : null;
                if (object == null) {
                    $composer.startReplaceGroup(-1063358481);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1063358480);
                    object = (Iterable)object;
                    object = object.iterator();
                    while (object.hasNext()) {
                        Object compositeKeyHash$iv$iv2 = object.next();
                        PremiumDevice device = (PremiumDevice)compositeKeyHash$iv$iv2;
                        TextKt.Text-Nvy7gAk((String)(device.getDescription() + (device.getCurrent() ? " \u00b7 Este dispositivo" : "")), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
                        String string3 = device.getLastActiveAt();
                        if (string3 == null) {
                            $composer.startReplaceGroup(731194631);
                            $composer.endReplaceGroup();
                        } else {
                            $composer.startReplaceGroup(731194632);
                            $this$Layout_u24lambda_u240$iv$iv = string3;
                            TextKt.Text-Nvy7gAk((String)("\u00daltima actividad: " + StringsKt.replace$default((String)StringsKt.take((String)$this$Layout_u24lambda_u240$iv$iv, (int)19), (char)'T', (char)' ', (boolean)false, (int)4, null) + " UTC"), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
                            $composer.endReplaceGroup();
                        }
                        if (!device.getCurrent()) {
                            Object object2;
                            void $this$cache$iv;
                            $composer.startReplaceGroup(731312091);
                            boolean bl = !$state.getLoading();
                            $this$Layout_u24lambda_u240$iv$iv = $composer;
                            boolean invalid$iv = $composer.changedInstance((Object)device);
                            Object it$iv = $this$cache$iv.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Function0 value$iv = () -> PremiumSessionCardKt.PremiumSessionCard$lambda$12$0$0$1$0(device, $selected$delegate);
                                $this$cache$iv.updateRememberedValue((Object)value$iv);
                                object2 = value$iv;
                            } else {
                                object2 = it$iv;
                            }
                            Function0 function02 = (Function0)object2;
                            ButtonKt.TextButton((Function0)function02, null, (boolean)bl, null, null, null, null, null, null, ComposableSingletons$PremiumSessionCardKt.INSTANCE.getLambda$728862428$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x30000000, (int)506);
                            $composer.endReplaceGroup();
                            continue;
                        }
                        $composer.startReplaceGroup(731453358);
                        $composer.endReplaceGroup();
                    }
                    $composer.endReplaceGroup();
                }
            }
            $composer.endReplaceGroup();
            string2 = ((PremiumSessionUiState)((Object)string2)).getError();
            if (string2 == null) {
                $composer.startReplaceGroup(-1062875687);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1062875686);
                object = string2;
                TextKt.Text-Nvy7gAk((String)object, null, (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262138);
                var2_2.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumSessionCard$lambda$13(PremiumSessionUiState $state, Function0 $onRefresh, Function0 $onActivate, Modifier $modifier, Function1 $onRevoke, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PremiumSessionCardKt.PremiumSessionCard($state, (Function0<Unit>)var1_1, (Function0<Unit>)var2_2, (Modifier)var3_3, (Function1<? super String, Unit>)$onRevoke, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

