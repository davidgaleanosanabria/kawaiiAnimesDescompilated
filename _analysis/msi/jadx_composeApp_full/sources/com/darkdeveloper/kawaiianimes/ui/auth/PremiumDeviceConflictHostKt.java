package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.AlertDialog_skikoKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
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
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: PremiumDeviceConflictHost.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/PremiumDeviceConflictHostKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0006\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\u0010\u0004\u001aa\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\u0018\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0014\u0012\u0004\u0012\u00020\u00010\u0013H\u0001b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\u0010\u0015¨\u0006\u0016²\u0006\f\u0010\u0017\u001a\u0004\u0018\u00010\u000bX\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002²\u0006\f\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\u0010\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014X\u008a\u008e\u0002²\u0006\u0012\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0014X\u008a\u008e\u0002"}, d2 = {"PremiumDeviceConflictHost", "", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "(Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PremiumDeviceConflictDialog", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "busy", "", "error", "", "onDismiss", "Lkotlin/Function0;", "onResolve", "Lkotlin/Function1;", "", "(Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "conflict", "dismissed", "selected", "confirmAll"})
@SourceDebugExtension({"SMAP\nPremiumDeviceConflictHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PremiumDeviceConflictHost.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PremiumDeviceConflictHostKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,170:1\n869#2:171\n866#2,6:172\n1047#3,3:178\n1050#3,3:182\n1047#3,6:185\n1047#3,6:191\n1047#3,6:197\n1047#3,6:203\n1047#3,6:209\n1047#3,6:224\n1047#3,6:230\n1047#3,6:236\n1047#3,6:242\n1047#3,6:248\n1047#3,6:270\n1047#3,6:276\n1047#3,6:352\n1047#3,6:359\n867#4:181\n832#5:215\n862#5,2:216\n1820#5,3:218\n2091#5,3:221\n2199#5:358\n2200#5:365\n85#6:254\n85#6:255\n117#6,2:256\n85#6:258\n117#6,2:259\n85#6:261\n117#6,2:262\n85#6:264\n117#6,2:265\n85#6:267\n117#6,2:268\n87#7:282\n83#7,10:283\n94#7:318\n87#7:320\n85#7,8:321\n94#7:369\n81#8,6:293\n88#8,6:308\n96#8:317\n81#8,6:329\n88#8,6:344\n96#8:368\n402#9,9:299\n411#9,3:314\n402#9,9:335\n411#9:350\n412#9,2:366\n142#10:319\n1#11:351\n*S KotlinDebug\n*F\n+ 1 PremiumDeviceConflictHost.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PremiumDeviceConflictHostKt\n*L\n34#1:171\n34#1:172,6\n34#1:178,3\n34#1:182,3\n35#1:185,6\n36#1:191,6\n37#1:197,6\n39#1:203,6\n48#1:209,6\n77#1:224,6\n78#1:230,6\n80#1:236,6\n82#1:242,6\n84#1:248,6\n143#1:270,6\n165#1:276,6\n106#1:352,6\n115#1:359,6\n34#1:181\n74#1:215\n74#1:216,2\n74#1:218,3\n75#1:221,3\n110#1:358\n110#1:365\n33#1:254\n35#1:255\n35#1:256,2\n36#1:258\n36#1:259,2\n37#1:261\n37#1:262,2\n77#1:264\n77#1:265,2\n78#1:267\n78#1:268,2\n121#1:282\n121#1:283,10\n121#1:318\n95#1:320\n95#1:321,8\n95#1:369\n121#1:293,6\n121#1:308,6\n121#1:317\n95#1:329,6\n95#1:344,6\n95#1:368\n121#1:299,9\n121#1:314,3\n95#1:335,9\n95#1:350\n95#1:366,2\n95#1:319\n*E\n"})
public final class PremiumDeviceConflictHostKt {
    private static final Unit PremiumDeviceConflictHost$lambda$11(SessionManager $sessionManager, int $$changed, Composer $composer, int $force) {
        PremiumDeviceConflictHost($sessionManager, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PremiumDeviceConflictHost$lambda$12(SessionManager $sessionManager, int $$changed, Composer $composer, int $force) {
        PremiumDeviceConflictHost($sessionManager, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PremiumDeviceConflictHost$lambda$15(SessionManager $sessionManager, int $$changed, Composer $composer, int $force) {
        PremiumDeviceConflictHost($sessionManager, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PremiumDeviceConflictDialog$lambda$16(PremiumSessionStatus $status, boolean $busy, String $error, Function0 $onDismiss, Function1 $onResolve, int $$changed, Composer $composer, int $force) {
        PremiumDeviceConflictDialog($status, $busy, $error, $onDismiss, $onResolve, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final PremiumSessionStatus PremiumDeviceConflictHost$lambda$0(State<PremiumSessionStatus> state) {
        return (PremiumSessionStatus) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PremiumDeviceConflictHost$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean PremiumDeviceConflictHost$lambda$5(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PremiumDeviceConflictHost$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final String PremiumDeviceConflictHost$lambda$8(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final Unit PremiumDeviceConflictHost$lambda$13$0(MutableState $dismissed$delegate) {
        PremiumDeviceConflictHost$lambda$3($dismissed$delegate, true);
        return Unit.INSTANCE;
    }

    private static final Unit PremiumDeviceConflictHost$lambda$14$0(CoroutineScope $scope, MutableState $busy$delegate, MutableState $error$delegate, SessionManager $sessionManager, PremiumSessionStatus $status, Set devices) {
        Intrinsics.checkNotNullParameter(devices, "devices");
        if (!PremiumDeviceConflictHost$lambda$5($busy$delegate)) {
            PremiumDeviceConflictHost$lambda$6($busy$delegate, true);
            $error$delegate.setValue(null);
            BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new PremiumDeviceConflictHostKt$PremiumDeviceConflictHost$4$1$1($sessionManager, $status, devices, $error$delegate, $busy$delegate, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 697010025, startOffset = 2705, endOffset = 7558)
    @Composable
    private static void PremiumDeviceConflictDialog(PremiumSessionStatus status, boolean busy, String error, Function0<Unit> function0, Function1<? super Set<String>, Unit> function1, Composer $composer, int $changed) {
        boolean z;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function1, "onResolve");
        Composer $composer2 = $composer.startRestartGroup(697010025);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(status) : $composer2.changedInstance(status) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(busy) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(error) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        if ($composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(697010025, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictDialog (PremiumDeviceConflictHost.kt:72)");
            }
            Iterable $this$filterNotTo$iv$iv = status.getDevices();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
                if (!((PremiumDevice) element$iv$iv).getCurrent()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$mapTo$iv = (List) destination$iv$iv;
            Collection destination$iv = (Set) new LinkedHashSet();
            for (Object item$iv : $this$mapTo$iv) {
                PremiumDevice it = (PremiumDevice) item$iv;
                destination$iv.add(it.getDeviceId());
            }
            Set otherDevices = (Set) destination$iv;
            Iterable $this$any$iv = status.getDevices();
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it2 = $this$any$iv.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((PremiumDevice) it2.next()).getCurrent()) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            boolean canCloseDevices = z;
            boolean mustCloseDevices = status.getDevices().size() > status.getLimit() && canCloseDevices;
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            MutableState selected$delegate = (MutableState) obj;
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            MutableState confirmAll$delegate = (MutableState) obj2;
            boolean confirming = PremiumDeviceConflictDialog$lambda$7(confirmAll$delegate) != null;
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new FocusRequester();
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            FocusRequester cancelFocus = (FocusRequester) obj3;
            Boolean boolValueOf = Boolean.valueOf(confirming);
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (Function2) new PremiumDeviceConflictHostKt$PremiumDeviceConflictDialog$1$1(cancelFocus, null);
                boolValueOf = boolValueOf;
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj4, $composer2, 0);
            boolean invalid$iv = $composer2.changed(confirming) | (($dirty & 7168) == 2048);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = () -> {
                    return PremiumDeviceConflictDialog$lambda$11$0(r0, r1, r2);
                };
                $composer2.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj5, ComposableLambdaKt.rememberComposableLambda(-1946727391, true, (v9, v10) -> {
                return PremiumDeviceConflictDialog$lambda$12(r3, r4, r5, r6, r7, r8, r9, r10, r11, v9, v10);
            }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(274006751, true, (v4, v5) -> {
                return PremiumDeviceConflictDialog$lambda$13(r5, r6, r7, r8, v4, v5);
            }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(-1800226403, true, (v2, v3) -> {
                return PremiumDeviceConflictDialog$lambda$14(r7, r8, v2, v3);
            }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(1457624316, true, (v9, v10) -> {
                return PremiumDeviceConflictDialog$lambda$15(r8, r9, r10, r11, r12, r13, r14, r15, r16, v9, v10);
            }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return PremiumDeviceConflictDialog$lambda$16(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    private static final Set<String> PremiumDeviceConflictDialog$lambda$4(MutableState<Set<String>> mutableState) {
        return (Set) ((State) mutableState).getValue();
    }

    private static final Set<String> PremiumDeviceConflictDialog$lambda$7(MutableState<Set<String>> mutableState) {
        return (Set) ((State) mutableState).getValue();
    }

    private static final Unit PremiumDeviceConflictDialog$lambda$11$0(boolean $confirming, Function0 $onDismiss, MutableState $confirmAll$delegate) {
        if ($confirming) {
            $confirmAll$delegate.setValue(null);
        } else {
            $onDismiss.invoke();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1800226403, startOffset = 3551, endOffset = 3773)
    @Composable
    private static final Unit PremiumDeviceConflictDialog$lambda$14(boolean $confirming, PremiumSessionStatus $status, Composer $composer, int $changed) {
        String str;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1800226403, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictDialog.<anonymous> (PremiumDeviceConflictHost.kt:87)");
            }
            if ($confirming) {
                str = "¿Cerrar las demás sesiones?";
            } else {
                str = $status.getActiveHere() ? "Activar Premium" : "Límite de dispositivos Premium";
            }
            TextKt.Text-Nvy7gAk(str, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0426  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1457624316, startOffset = 3790, endOffset = 6155)
    @Composable
    private static final Unit PremiumDeviceConflictDialog$lambda$15(boolean $confirming, PremiumSessionStatus $status, boolean $mustCloseDevices, boolean $busy, String $error, boolean $canCloseDevices, Set $otherDevices, MutableState $confirmAll$delegate, MutableState $selected$delegate, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1457624316, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictDialog.<anonymous> (PremiumDeviceConflictHost.kt:94)");
            }
            Modifier modifier$iv = ScrollKt.verticalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 6);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            if (!$confirming) {
                if (!$status.getActiveHere()) {
                    if (!$mustCloseDevices) {
                        $composer.startReplaceGroup(11161472);
                        TextKt.Text-Nvy7gAk("Actualiza la lista de dispositivos para continuar.", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(11156642);
                        TextKt.Text-Nvy7gAk("Premium admite " + $status.getLimit() + " dispositivos. Cierra " + ($status.getDevices().size() - $status.getLimit()) + " para activar Premium aquí.", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
                        $composer.endReplaceGroup();
                    }
                } else {
                    $composer.startReplaceGroup(11152943);
                    TextKt.Text-Nvy7gAk("Ya hay cupo para obtener la licencia Premium en este dispositivo.", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
                    $composer.endReplaceGroup();
                }
            } else {
                $composer.startReplaceGroup(11148674);
                TextKt.Text-Nvy7gAk("Se cerrará la sesión de los demás dispositivos de la lista. Seguirás conectado aquí.", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
                $composer.endReplaceGroup();
            }
            if ($busy) {
                $composer.startReplaceGroup(11164762);
                TextKt.Text-Nvy7gAk("Cerrando sesiones y comprobando la licencia…", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(346157596);
                $composer.endReplaceGroup();
            }
            if ($error == null) {
                $composer.startReplaceGroup(346183170);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(346183171);
                TextKt.Text-Nvy7gAk($error, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262138);
                $composer.endReplaceGroup();
            }
            if ($confirming || !$canCloseDevices) {
                $composer.startReplaceGroup(347751740);
                $composer.endReplaceGroup();
            } else if (!(!$otherDevices.isEmpty())) {
                $composer.startReplaceGroup(347751740);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(346364056);
                boolean invalid$iv = $composer.changedInstance($otherDevices);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return PremiumDeviceConflictDialog$lambda$15$0$1$0(r0, r1);
                    };
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                Function0 function0 = (Function0) obj;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                boolean z = !$busy;
                ComposableSingletons$PremiumDeviceConflictHostKt composableSingletons$PremiumDeviceConflictHostKt = ComposableSingletons$PremiumDeviceConflictHostKt.INSTANCE;
                ButtonKt.OutlinedButton(function0, modifierFillMaxWidth$default, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$PremiumDeviceConflictHostKt.f16lambda$2132875646, $composer, 805306416, 504);
                for (PremiumDevice device : $status.getDevices()) {
                    if (!device.getCurrent()) {
                        $composer.startReplaceGroup(352885697);
                        boolean invalid$iv2 = $composer.changedInstance(device);
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv2 = () -> {
                                return PremiumDeviceConflictDialog$lambda$15$0$2$0$0(r0, r1);
                            };
                            $composer.updateRememberedValue(value$iv2);
                            obj2 = value$iv2;
                        } else {
                            obj2 = it$iv2;
                        }
                        ButtonKt.TextButton((Function0) obj2, (Modifier) null, !$busy, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1989306749, true, (v2, v3, v4) -> {
                            return PremiumDeviceConflictDialog$lambda$15$0$2$1(r11, r12, v2, v3, v4);
                        }, $composer, 54), $composer, 805306368, 506);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(352750940);
                        TextKt.Text-Nvy7gAk(device.getDescription() + " · Este dispositivo", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
                        $composer.endReplaceGroup();
                    }
                }
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit PremiumDeviceConflictDialog$lambda$15$0$1$0(Set $otherDevices, MutableState $confirmAll$delegate) {
        $confirmAll$delegate.setValue($otherDevices);
        return Unit.INSTANCE;
    }

    private static final Unit PremiumDeviceConflictDialog$lambda$15$0$2$0$0(PremiumDevice $device, MutableState $selected$delegate) {
        String id = $device.getDeviceId();
        $selected$delegate.setValue(PremiumDeviceConflictDialog$lambda$4($selected$delegate).contains(id) ? SetsKt.minus(PremiumDeviceConflictDialog$lambda$4($selected$delegate), id) : SetsKt.plus(PremiumDeviceConflictDialog$lambda$4($selected$delegate), id));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1946727391, startOffset = 6181, endOffset = 7274)
    @Composable
    private static final Unit PremiumDeviceConflictDialog$lambda$12(Set $otherDevices, boolean $busy, boolean $confirming, boolean $canCloseDevices, boolean $mustCloseDevices, Function1 $onResolve, MutableState $selected$delegate, MutableState $confirmAll$delegate, PremiumSessionStatus $status, Composer $composer, int $changed) {
        boolean z;
        Object obj;
        boolean z2;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1946727391, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictDialog.<anonymous> (PremiumDeviceConflictHost.kt:134)");
            }
            Set selectedOthers = CollectionsKt.intersect(PremiumDeviceConflictDialog$lambda$4($selected$delegate), $otherDevices);
            Set<String> setPremiumDeviceConflictDialog$lambda$7 = PremiumDeviceConflictDialog$lambda$7($confirmAll$delegate);
            if (setPremiumDeviceConflictDialog$lambda$7 == null) {
                setPremiumDeviceConflictDialog$lambda$7 = SetsKt.emptySet();
            }
            Set confirmedOthers = CollectionsKt.intersect(setPremiumDeviceConflictDialog$lambda$7, $otherDevices);
            if ($busy) {
                z = false;
            } else {
                if ($confirming) {
                    if ($canCloseDevices) {
                        if (!confirmedOthers.isEmpty()) {
                            z2 = true;
                        }
                    }
                    z2 = false;
                } else if ($mustCloseDevices && selectedOthers.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    z = true;
                } else {
                    z = false;
                }
            }
            boolean z3 = z;
            boolean invalid$iv = $composer.changed($confirming) | $composer.changedInstance(confirmedOthers) | $composer.changed($mustCloseDevices) | $composer.changedInstance(selectedOthers) | $composer.changed($onResolve);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return PremiumDeviceConflictDialog$lambda$12$0$0(r0, r1, r2, r3, r4, r5, r6);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ButtonKt.TextButton((Function0) obj, (Modifier) null, z3, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1456998780, true, (v3, v4, v5) -> {
                return PremiumDeviceConflictDialog$lambda$12$1(r11, r12, r13, v3, v4, v5);
            }, $composer, 54), $composer, 805306368, 506);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit PremiumDeviceConflictDialog$lambda$12$0$0(boolean $confirming, Set $confirmedOthers, boolean $mustCloseDevices, Set $selectedOthers, Function1 $onResolve, MutableState $confirmAll$delegate, MutableState $selected$delegate) {
        Set setEmptySet;
        if ($confirming) {
            setEmptySet = $confirmedOthers;
        } else {
            setEmptySet = $mustCloseDevices ? $selectedOthers : SetsKt.emptySet();
        }
        Set devices = setEmptySet;
        $confirmAll$delegate.setValue(null);
        $selected$delegate.setValue(SetsKt.emptySet());
        $onResolve.invoke(devices);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1456998780, startOffset = 6995, endOffset = 7264)
    @Composable
    private static final Unit PremiumDeviceConflictDialog$lambda$12$1(boolean $confirming, PremiumSessionStatus $status, boolean $mustCloseDevices, RowScope $this$TextButton, Composer $composer, int $changed) {
        String str;
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1456998780, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictDialog.<anonymous>.<anonymous> (PremiumDeviceConflictHost.kt:153)");
            }
            if ($confirming) {
                str = "Cerrar sesiones";
            } else if ($status.getActiveHere()) {
                str = "Activar";
            } else {
                str = $mustCloseDevices ? "Cerrar seleccionadas" : "Actualizar";
            }
            TextKt.Text-Nvy7gAk(str, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 274006751, startOffset = 7300, endOffset = 7549)
    @Composable
    private static final Unit PremiumDeviceConflictDialog$lambda$13(FocusRequester $cancelFocus, boolean $confirming, Function0 $onDismiss, MutableState $confirmAll$delegate, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(274006751, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictDialog.<anonymous> (PremiumDeviceConflictHost.kt:162)");
            }
            Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(Modifier.Companion, $cancelFocus);
            boolean invalid$iv = $composer.changed($confirming) | $composer.changed($onDismiss);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return PremiumDeviceConflictDialog$lambda$13$0$0(r0, r1, r2);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ButtonKt.TextButton((Function0) obj, modifierFocusRequester, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(763735362, true, (v1, v2, v3) -> {
                return PremiumDeviceConflictDialog$lambda$13$1(r11, v1, v2, v3);
            }, $composer, 54), $composer, 805306368, 508);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit PremiumDeviceConflictDialog$lambda$13$0$0(boolean $confirming, Function0 $onDismiss, MutableState $confirmAll$delegate) {
        if ($confirming) {
            $confirmAll$delegate.setValue(null);
        } else {
            $onDismiss.invoke();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 763735362, startOffset = 7487, endOffset = 7539)
    @Composable
    private static final Unit PremiumDeviceConflictDialog$lambda$13$1(boolean $confirming, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(763735362, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictDialog.<anonymous>.<anonymous> (PremiumDeviceConflictHost.kt:165)");
            }
            TextKt.Text-Nvy7gAk($confirming ? "Cancelar" : "Ahora no", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -528517995, startOffset = 1388, endOffset = 2682)
    @Composable
    public static final void PremiumDeviceConflictHost(SessionManager sessionManager, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Composer $composer2 = $composer.startRestartGroup(-528517995);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(sessionManager) : $composer2.changedInstance(sessionManager) ? 4 : 2;
        }
        if ($composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-528517995, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictHost (PremiumDeviceConflictHost.kt:31)");
            }
            State conflict$delegate = FlowExtKt.collectAsStateWithLifecycle(sessionManager.getPremiumDeviceConflict(), (Object) null, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 48, 14);
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
                obj = value$iv$iv;
            } else {
                obj = it$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) obj;
            boolean invalid$iv = (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changed(sessionManager))) | $composer2.changed(PremiumDeviceConflictHost$lambda$0(conflict$delegate) == null);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                obj2 = value$iv;
            } else {
                obj2 = it$iv;
            }
            State state = (MutableState) obj2;
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                obj3 = value$iv2;
            } else {
                obj3 = it$iv2;
            }
            MutableState busy$delegate = (MutableState) obj3;
            boolean invalid$iv2 = (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changed(sessionManager))) | $composer2.changed(PremiumDeviceConflictHost$lambda$0(conflict$delegate) == null);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
                obj4 = value$iv3;
            } else {
                obj4 = it$iv3;
            }
            State state2 = (MutableState) obj4;
            SessionManager sessionManager2 = sessionManager;
            boolean invalid$iv3 = (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(sessionManager))) | $composer2.changed(state) | $composer2.changed(state2);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (Function2) new PremiumDeviceConflictHostKt$PremiumDeviceConflictHost$1$1(sessionManager, state, state2, null);
                sessionManager2 = sessionManager2;
                $composer2.updateRememberedValue(value$iv4);
                obj5 = value$iv4;
            } else {
                obj5 = it$iv4;
            }
            EffectsKt.LaunchedEffect(sessionManager2, (Function2) obj5, $composer2, SessionManager.$stable | (14 & $dirty));
            PremiumSessionStatus status = PremiumDeviceConflictHost$lambda$0(conflict$delegate);
            if (status == null) {
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                        return PremiumDeviceConflictHost$lambda$11(r1, r2, v2, v3);
                    });
                    return;
                }
                return;
            }
            if (((Boolean) state.getValue()).booleanValue()) {
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope((v2, v3) -> {
                        return PremiumDeviceConflictHost$lambda$12(r1, r2, v2, v3);
                    });
                    return;
                }
                return;
            }
            PremiumSessionStatus premiumSessionStatus = status;
            boolean zPremiumDeviceConflictHost$lambda$5 = PremiumDeviceConflictHost$lambda$5(busy$delegate);
            String str = (String) state2.getValue();
            boolean invalid$iv4 = $composer2.changed(state);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = () -> {
                    return PremiumDeviceConflictHost$lambda$13$0(r0);
                };
                premiumSessionStatus = premiumSessionStatus;
                zPremiumDeviceConflictHost$lambda$5 = zPremiumDeviceConflictHost$lambda$5;
                str = str;
                $composer2.updateRememberedValue(value$iv5);
                obj6 = value$iv5;
            } else {
                obj6 = it$iv5;
            }
            Function0 function0 = (Function0) obj6;
            boolean invalid$iv5 = $composer2.changed(state2) | $composer2.changedInstance(scope) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(sessionManager))) | $composer2.changedInstance(status);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv6 == Composer.Companion.getEmpty()) {
                PremiumSessionStatus premiumSessionStatus2 = premiumSessionStatus;
                Object value$iv6 = (v5) -> {
                    return PremiumDeviceConflictHost$lambda$14$0(r0, r1, r2, r3, r4, v5);
                };
                premiumSessionStatus = premiumSessionStatus2;
                zPremiumDeviceConflictHost$lambda$5 = zPremiumDeviceConflictHost$lambda$5;
                str = str;
                function0 = function0;
                $composer2.updateRememberedValue(value$iv6);
                obj7 = value$iv6;
            } else {
                obj7 = it$iv6;
            }
            PremiumDeviceConflictDialog(premiumSessionStatus, zPremiumDeviceConflictHost$lambda$5, str, function0, (Function1) obj7, $composer2, PremiumSessionStatus.$stable);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            scopeUpdateScopeEndRestartGroup3.updateScope((v2, v3) -> {
                return PremiumDeviceConflictHost$lambda$15(r1, r2, v2, v3);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1989306749, startOffset = 5521, endOffset = 6065)
    @Composable
    private static final Unit PremiumDeviceConflictDialog$lambda$15$0$2$1(PremiumDevice $device, MutableState $selected$delegate, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1989306749, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PremiumDeviceConflictHost.kt:120)");
            }
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(PremiumDeviceConflictDialog$lambda$4($selected$delegate).contains($device.getDeviceId()) ? "✓ " + $device.getDescription() : $device.getDescription(), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            String lastActiveAt = $device.getLastActiveAt();
            if (lastActiveAt == null) {
                $composer.startReplaceGroup(-534876145);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-534876144);
                TextKt.Text-Nvy7gAk("Última actividad " + StringsKt.replace$default(StringsKt.take(lastActiveAt, 19), 'T', ' ', false, 4, (Object) null) + " UTC", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall(), $composer, 0, 0, 131070);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
