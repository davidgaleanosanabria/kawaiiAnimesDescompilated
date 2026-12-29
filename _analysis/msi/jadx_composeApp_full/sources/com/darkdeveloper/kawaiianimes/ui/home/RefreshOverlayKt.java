package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RefreshOverlay.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/RefreshOverlayKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000R\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u0019\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007b\u0002\b\u000b¢\u0006\u0002\u0010\n\u001a1\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007b\u0002\b\u000bb\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013¢\u0006\u0002\u0010\u0010\u001a\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001aX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001aX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"SUCCESS_VISIBLE_MS", "", "FAILURE_VISIBLE_MS", "RUNNING_TIMEOUT_MS", "BLUR_DP", "", "rememberRefreshBlur", "Landroidx/compose/ui/unit/Dp;", "bus", "Lcom/darkdeveloper/kawaiianimes/ui/home/HomeRefreshBus;", "(Lcom/darkdeveloper/kawaiianimes/ui/home/HomeRefreshBus;Landroidx/compose/runtime/Composer;I)F", "Landroidx/compose/runtime/Composable;", "RefreshOverlay", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/home/HomeRefreshBus;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "failureText", "", "outcome", "Lcom/darkdeveloper/kawaiianimes/ui/home/RefreshOutcome;", "KawaiiAnimesKMP:composeApp", "refreshing", "", "manual", "radius", "alpha", "shown", "Lcom/darkdeveloper/kawaiianimes/ui/home/OverlayPhase;", "detail"})
@SourceDebugExtension({"SMAP\nRefreshOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RefreshOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/home/RefreshOverlayKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,154:1\n154#2:155\n142#2:256\n1047#3,6:156\n1047#3,6:162\n1047#3,6:168\n1047#3,6:174\n1047#3,6:180\n1047#3,6:250\n70#4:186\n68#4,8:187\n77#4:264\n81#5,6:195\n88#5,6:210\n81#5,6:228\n88#5,6:243\n96#5:259\n96#5:263\n402#6,9:201\n411#6:216\n402#6,9:234\n411#6:249\n412#6,2:257\n412#6,2:261\n87#7:217\n83#7,10:218\n94#7:260\n85#8:265\n85#8:266\n85#8:267\n85#8:268\n85#8:269\n85#8:270\n85#8:271\n85#8:272\n85#8:273\n117#8,2:274\n85#8:276\n117#8,2:277\n*S KotlinDebug\n*F\n+ 1 RefreshOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/home/RefreshOverlayKt\n*L\n60#1:155\n134#1:256\n75#1:156,6\n76#1:162,6\n89#1:168,6\n110#1:174,6\n112#1:180,6\n118#1:250,6\n107#1:186\n107#1:187,8\n107#1:264\n107#1:195,6\n107#1:210,6\n115#1:228,6\n115#1:243,6\n115#1:259\n107#1:263\n107#1:201,9\n107#1:216\n115#1:234,9\n115#1:249\n115#1:257,2\n107#1:261,2\n115#1:217\n115#1:218,10\n115#1:260\n52#1:265\n53#1:266\n54#1:267\n55#1:268\n65#1:269\n66#1:270\n67#1:271\n70#1:272\n75#1:273\n75#1:274,2\n76#1:276\n76#1:277,2\n*E\n"})
public final class RefreshOverlayKt {
    private static final long SUCCESS_VISIBLE_MS = 900;
    private static final long FAILURE_VISIBLE_MS = 2200;
    private static final long RUNNING_TIMEOUT_MS = 5000;
    private static final float BLUR_DP = 14.0f;

    /* JADX INFO: compiled from: RefreshOverlay.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/RefreshOverlayKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OverlayPhase.values().length];
            try {
                iArr[OverlayPhase.Running.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OverlayPhase.Success.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OverlayPhase.Failure.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit RefreshOverlay$lambda$10(HomeRefreshBus $bus, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        RefreshOverlay($bus, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit RefreshOverlay$lambda$16(HomeRefreshBus $bus, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        RefreshOverlay($bus, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final RefreshOutcome rememberRefreshBlur$lambda$2(State<RefreshOutcome> state) {
        return (RefreshOutcome) state.getValue();
    }

    private static final boolean RefreshOverlay$lambda$0(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final RefreshOutcome RefreshOverlay$lambda$2(State<RefreshOutcome> state) {
        return (RefreshOutcome) state.getValue();
    }

    private static final float RefreshOverlay$lambda$3(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OverlayPhase RefreshOverlay$lambda$5(MutableState<OverlayPhase> mutableState) {
        return (OverlayPhase) ((State) mutableState).getValue();
    }

    private static final String RefreshOverlay$lambda$8(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final Unit RefreshOverlay$lambda$12$0(State $alpha$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(RefreshOverlay$lambda$3($alpha$delegate));
        return Unit.INSTANCE;
    }

    private static final Unit RefreshOverlay$lambda$14$0(HomeRefreshBus $bus) {
        $bus.hideOverlay();
        return Unit.INSTANCE;
    }

    private static final ContentTransform RefreshOverlay$lambda$15$0$0$0(AnimatedContentTransitionScope $this$AnimatedContent) {
        Intrinsics.checkNotNullParameter($this$AnimatedContent, "$this$AnimatedContent");
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null));
    }

    private static final String failureText(RefreshOutcome outcome) {
        if (outcome.getCatalogOk() || outcome.getAccountOk()) {
            return !outcome.getCatalogOk() ? "Catálogo sin actualizar" : "Cuenta sin sincronizar";
        }
        return "Sin conexión";
    }

    @FunctionKeyMeta(key = 264967567, startOffset = 2129, endOffset = 2619)
    @Composable
    public static final float rememberRefreshBlur(HomeRefreshBus bus, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(264967567, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.home.rememberRefreshBlur (RefreshOverlay.kt:50)");
        }
        State refreshing$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.isRefreshing(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer, 0, 7);
        State manual$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.getManual(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer, 0, 7);
        State outcome$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.getOutcome(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer, 0, 7);
        return Dp.constructor-impl(((Number) AnimateAsStateKt.animateFloatAsState((!((Boolean) manual$delegate.getValue()).booleanValue() || (!((Boolean) refreshing$delegate.getValue()).booleanValue() && ((RefreshOutcome) outcome$delegate.getValue()) == null)) ? 0.0f : BLUR_DP, AnimationSpecKt.tween$default(260, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "refreshBlur", (Function1) null, $composer, 3072, 20).getValue()).floatValue() + 0.0f);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:102:0x029c  */
    /* JADX WARN: Code duplicated, block: B:108:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:114:0x0323  */
    /* JADX WARN: Code duplicated, block: B:118:0x0376  */
    /* JADX WARN: Code duplicated, block: B:119:0x038e  */
    /* JADX WARN: Code duplicated, block: B:126:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:133:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:137:0x0465  */
    /* JADX WARN: Code duplicated, block: B:140:0x0479  */
    /* JADX WARN: Code duplicated, block: B:141:0x0485  */
    /* JADX WARN: Code duplicated, block: B:144:0x054b  */
    /* JADX WARN: Code duplicated, block: B:147:0x055f  */
    /* JADX WARN: Code duplicated, block: B:148:0x056b  */
    /* JADX WARN: Code duplicated, block: B:151:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:152:0x0604  */
    /* JADX WARN: Code duplicated, block: B:155:0x065c  */
    /* JADX WARN: Code duplicated, block: B:156:0x0661  */
    /* JADX WARN: Code duplicated, block: B:157:0x0666  */
    /* JADX WARN: Code duplicated, block: B:158:0x067c  */
    /* JADX WARN: Code duplicated, block: B:163:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:166:0x06df  */
    /* JADX WARN: Code duplicated, block: B:169:0x06f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:44:0x0104  */
    /* JADX WARN: Code duplicated, block: B:45:0x0108  */
    /* JADX WARN: Code duplicated, block: B:48:0x013c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0155  */
    /* JADX WARN: Code duplicated, block: B:52:0x0174  */
    /* JADX WARN: Code duplicated, block: B:53:0x018c  */
    /* JADX WARN: Code duplicated, block: B:56:0x019b  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:81:0x021d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0225  */
    /* JADX WARN: Code duplicated, block: B:84:0x022a  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1541916462, startOffset = 2633, endOffset = 6017)
    @Composable
    public static final void RefreshOverlay(HomeRefreshBus bus, Modifier modifier, Composer $composer, int $changed, int i) throws NoWhenBranchMatchedException {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        State refreshing$delegate;
        State manual$delegate;
        State outcome$delegate;
        boolean z2;
        boolean visible;
        float f;
        State alpha$delegate;
        Object it$iv;
        Object obj;
        MutableState shown$delegate;
        Object it$iv2;
        Object obj2;
        State state;
        Boolean boolValueOf;
        OverlayPhase overlayPhaseRefreshOverlay$lambda$5;
        boolean z3;
        boolean invalid$iv;
        Object obj3;
        Modifier modifierFillMaxSize$default;
        boolean invalid$iv2;
        Object obj4;
        Modifier modifier2;
        Object it$iv3;
        Object obj5;
        MutableInteractionSource mutableInteractionSource;
        Indication indication;
        boolean z4;
        String str;
        Role role;
        boolean z5;
        boolean invalid$iv3;
        Object obj6;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Object it$iv4;
        Modifier modifier3;
        Object objRememberedValue;
        Object obj7;
        String str2;
        RefreshOutcome current;
        boolean z6;
        OverlayPhase overlayPhaseRefreshOverlay$lambda$6;
        String str3;
        Intrinsics.checkNotNullParameter(bus, "bus");
        Composer $composer2 = $composer.startRestartGroup(-1541916462);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(bus) : $composer2.changedInstance(bus) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 32 : 16;
            }
            if (($dirty & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1541916462, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.home.RefreshOverlay (RefreshOverlay.kt:63)");
                }
                refreshing$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.isRefreshing(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
                manual$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.getManual(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
                outcome$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.getOutcome(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
                if (((Boolean) manual$delegate.getValue()).booleanValue() || (!RefreshOverlay$lambda$0(refreshing$delegate) && RefreshOverlay$lambda$2(outcome$delegate) == null)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                visible = z2;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                alpha$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(240, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "refreshOverlay", (Function1) null, $composer2, 3072, 20);
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = SnapshotStateKt.mutableStateOf$default(OverlayPhase.Running, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                shown$delegate = (MutableState) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                state = (MutableState) obj2;
                if (visible) {
                    current = RefreshOverlay$lambda$2(outcome$delegate);
                    if (RefreshOverlay$lambda$0(refreshing$delegate)) {
                        overlayPhaseRefreshOverlay$lambda$6 = OverlayPhase.Running;
                    } else {
                        z6 = current != null && current.getSuccess();
                        if (z6) {
                            overlayPhaseRefreshOverlay$lambda$6 = OverlayPhase.Success;
                        } else if (current != null) {
                            overlayPhaseRefreshOverlay$lambda$6 = OverlayPhase.Failure;
                        } else {
                            overlayPhaseRefreshOverlay$lambda$6 = RefreshOverlay$lambda$5(shown$delegate);
                        }
                    }
                    shown$delegate.setValue(overlayPhaseRefreshOverlay$lambda$6);
                    if (current != null && !current.getSuccess()) {
                        if (current.getCatalogOk() && !current.getAccountOk()) {
                            str3 = "Sin conexión";
                        } else if (current.getCatalogOk()) {
                            str3 = "Cuenta sin sincronizar";
                        } else {
                            str3 = "Catálogo sin actualizar";
                        }
                        state.setValue(str3);
                    }
                }
                if (RefreshOverlay$lambda$3(alpha$delegate) > 0.01f && !visible) {
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Modifier modifier4 = modifier;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v4, v5) -> {
                            return RefreshOverlay$lambda$10(r1, r2, r3, r4, v4, v5);
                        });
                        return;
                    }
                    return;
                }
                boolValueOf = Boolean.valueOf(visible);
                overlayPhaseRefreshOverlay$lambda$5 = RefreshOverlay$lambda$5(shown$delegate);
                boolean zChanged = $composer2.changed(visible);
                if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(bus))) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = zChanged | z3;
                Object it$iv5 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = (Function2) new RefreshOverlayKt$RefreshOverlay$2$1(visible, bus, shown$delegate, null);
                    boolValueOf = boolValueOf;
                    overlayPhaseRefreshOverlay$lambda$5 = overlayPhaseRefreshOverlay$lambda$5;
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv5;
                }
                EffectsKt.LaunchedEffect(boolValueOf, overlayPhaseRefreshOverlay$lambda$5, (Function2) obj3, $composer2, 0);
                modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                invalid$iv2 = $composer2.changed(alpha$delegate);
                Object it$iv6 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = (v1) -> {
                        return RefreshOverlay$lambda$12$0(r0, v1);
                    };
                    modifierFillMaxSize$default = modifierFillMaxSize$default;
                    $composer2.updateRememberedValue(value$iv4);
                    obj4 = value$iv4;
                } else {
                    obj4 = it$iv6;
                }
                modifier2 = BackgroundKt.background-bw27NRU$default(GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxSize$default, (Function1) obj4), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.42f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = InteractionSourceKt.MutableInteractionSource();
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv5);
                    obj5 = value$iv5;
                } else {
                    obj5 = it$iv3;
                }
                mutableInteractionSource = (MutableInteractionSource) obj5;
                indication = null;
                z4 = false;
                str = null;
                role = null;
                if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(bus))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv3 = z5;
                Object it$iv7 = $composer2.rememberedValue();
                if (!invalid$iv3 || it$iv7 == Composer.Companion.getEmpty()) {
                    Modifier modifier5 = modifier2;
                    Object value$iv6 = () -> {
                        return RefreshOverlay$lambda$14$0(r0);
                    };
                    modifier2 = modifier5;
                    mutableInteractionSource = mutableInteractionSource;
                    indication = null;
                    z4 = false;
                    str = null;
                    role = null;
                    $composer2.updateRememberedValue(value$iv6);
                    obj6 = value$iv6;
                } else {
                    obj6 = it$iv7;
                }
                Modifier modifier$iv = ClickableKt.clickable-O2vRcR0$default(modifier2, mutableInteractionSource, indication, z4, str, role, (Function0) obj6, 28, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                Modifier modifier$iv2 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv, $composer2, 48);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv2);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                it$iv4 = RefreshOverlay$lambda$5(shown$delegate);
                modifier3 = null;
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv7 = RefreshOverlayKt::RefreshOverlay$lambda$15$0$0$0;
                    it$iv4 = it$iv4;
                    modifier3 = null;
                    $composer2.updateRememberedValue(value$iv7);
                    obj7 = value$iv7;
                } else {
                    obj7 = objRememberedValue;
                }
                ComposableSingletons$RefreshOverlayKt composableSingletons$RefreshOverlayKt = ComposableSingletons$RefreshOverlayKt.INSTANCE;
                AnimatedContentKt.AnimatedContent(it$iv4, modifier3, (Function1) obj7, (Alignment) null, "refreshIcon", (Function1) null, ComposableSingletons$RefreshOverlayKt.lambda$276133938, $composer2, 1597824, 42);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(BLUR_DP)), $composer2, 6);
                switch (WhenMappings.$EnumSwitchMapping$0[RefreshOverlay$lambda$5(shown$delegate).ordinal()]) {
                    case 1:
                        str2 = "Actualizando";
                        break;
                    case 2:
                        str2 = "Todo al día";
                        break;
                    case 3:
                        str2 = (String) state.getValue();
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                TextKt.Text-Nvy7gAk(str2, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.92f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier6 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return RefreshOverlay$lambda$16(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if (($dirty & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1541916462, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.home.RefreshOverlay (RefreshOverlay.kt:63)");
            }
            refreshing$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.isRefreshing(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            manual$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.getManual(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            outcome$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.getOutcome(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            if (((Boolean) manual$delegate.getValue()).booleanValue()) {
                z2 = false;
            } else {
                z2 = false;
            }
            visible = z2;
            if (z2) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            alpha$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(240, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "refreshOverlay", (Function1) null, $composer2, 3072, 20);
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv8 = SnapshotStateKt.mutableStateOf$default(OverlayPhase.Running, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv8);
                obj = value$iv8;
            } else {
                obj = it$iv;
            }
            shown$delegate = (MutableState) obj;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv9 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv9);
                obj2 = value$iv9;
            } else {
                obj2 = it$iv2;
            }
            state = (MutableState) obj2;
            if (visible) {
                current = RefreshOverlay$lambda$2(outcome$delegate);
                if (RefreshOverlay$lambda$0(refreshing$delegate)) {
                    overlayPhaseRefreshOverlay$lambda$6 = OverlayPhase.Running;
                } else {
                    if (current != null) {
                        z6 = false;
                    }
                    if (z6) {
                        overlayPhaseRefreshOverlay$lambda$6 = OverlayPhase.Success;
                    } else if (current != null) {
                        overlayPhaseRefreshOverlay$lambda$6 = OverlayPhase.Failure;
                    } else {
                        overlayPhaseRefreshOverlay$lambda$6 = RefreshOverlay$lambda$5(shown$delegate);
                    }
                }
                shown$delegate.setValue(overlayPhaseRefreshOverlay$lambda$6);
                if (current != null) {
                    if (current.getCatalogOk()) {
                        if (current.getCatalogOk()) {
                            str3 = "Catálogo sin actualizar";
                        } else {
                            str3 = "Cuenta sin sincronizar";
                        }
                    } else if (current.getCatalogOk()) {
                        str3 = "Catálogo sin actualizar";
                    } else {
                        str3 = "Cuenta sin sincronizar";
                    }
                    state.setValue(str3);
                }
            }
            if (RefreshOverlay$lambda$3(alpha$delegate) > 0.01f) {
            }
            boolValueOf = Boolean.valueOf(visible);
            overlayPhaseRefreshOverlay$lambda$5 = RefreshOverlay$lambda$5(shown$delegate);
            boolean zChanged2 = $composer2.changed(visible);
            if (($dirty & 14) != 4) {
                z3 = true;
            } else {
                z3 = true;
            }
            invalid$iv = zChanged2 | z3;
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv10 = (Function2) new RefreshOverlayKt$RefreshOverlay$2$1(visible, bus, shown$delegate, null);
                boolValueOf = boolValueOf;
                overlayPhaseRefreshOverlay$lambda$5 = overlayPhaseRefreshOverlay$lambda$5;
                $composer2.updateRememberedValue(value$iv10);
                obj3 = value$iv10;
            } else {
                Object value$iv11 = (Function2) new RefreshOverlayKt$RefreshOverlay$2$1(visible, bus, shown$delegate, null);
                boolValueOf = boolValueOf;
                overlayPhaseRefreshOverlay$lambda$5 = overlayPhaseRefreshOverlay$lambda$5;
                $composer2.updateRememberedValue(value$iv11);
                obj3 = value$iv11;
            }
            EffectsKt.LaunchedEffect(boolValueOf, overlayPhaseRefreshOverlay$lambda$5, (Function2) obj3, $composer2, 0);
            modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
            invalid$iv2 = $composer2.changed(alpha$delegate);
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Object value$iv12 = (v1) -> {
                    return RefreshOverlay$lambda$12$0(r0, v1);
                };
                modifierFillMaxSize$default = modifierFillMaxSize$default;
                $composer2.updateRememberedValue(value$iv12);
                obj4 = value$iv12;
            } else {
                Object value$iv13 = (v1) -> {
                    return RefreshOverlay$lambda$12$0(r0, v1);
                };
                modifierFillMaxSize$default = modifierFillMaxSize$default;
                $composer2.updateRememberedValue(value$iv13);
                obj4 = value$iv13;
            }
            modifier2 = BackgroundKt.background-bw27NRU$default(GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxSize$default, (Function1) obj4), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.42f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv14 = InteractionSourceKt.MutableInteractionSource();
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv14);
                obj5 = value$iv14;
            } else {
                obj5 = it$iv3;
            }
            mutableInteractionSource = (MutableInteractionSource) obj5;
            indication = null;
            z4 = false;
            str = null;
            role = null;
            if (($dirty & 14) != 4) {
                z5 = true;
            } else {
                z5 = true;
            }
            invalid$iv3 = z5;
            Object it$iv10 = $composer2.rememberedValue();
            if (invalid$iv3) {
                Modifier modifier7 = modifier2;
                Object value$iv15 = () -> {
                    return RefreshOverlay$lambda$14$0(r0);
                };
                modifier2 = modifier7;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z4 = false;
                str = null;
                role = null;
                $composer2.updateRememberedValue(value$iv15);
                obj6 = value$iv15;
            } else {
                Modifier modifier8 = modifier2;
                Object value$iv16 = () -> {
                    return RefreshOverlay$lambda$14$0(r0);
                };
                modifier2 = modifier8;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z4 = false;
                str = null;
                role = null;
                $composer2.updateRememberedValue(value$iv16);
                obj6 = value$iv16;
            }
            Modifier modifier$iv3 = ClickableKt.clickable-O2vRcR0$default(modifier2, mutableInteractionSource, indication, z4, str, role, (Function0) obj6, 28, (Object) null);
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
            Modifier modifier$iv4 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv2, $composer2, 48);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            it$iv4 = RefreshOverlay$lambda$5(shown$delegate);
            modifier3 = null;
            objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv17 = RefreshOverlayKt::RefreshOverlay$lambda$15$0$0$0;
                it$iv4 = it$iv4;
                modifier3 = null;
                $composer2.updateRememberedValue(value$iv17);
                obj7 = value$iv17;
            } else {
                obj7 = objRememberedValue;
            }
            ComposableSingletons$RefreshOverlayKt composableSingletons$RefreshOverlayKt2 = ComposableSingletons$RefreshOverlayKt.INSTANCE;
            AnimatedContentKt.AnimatedContent(it$iv4, modifier3, (Function1) obj7, (Alignment) null, "refreshIcon", (Function1) null, ComposableSingletons$RefreshOverlayKt.lambda$276133938, $composer2, 1597824, 42);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(BLUR_DP)), $composer2, 6);
            switch (WhenMappings.$EnumSwitchMapping$0[RefreshOverlay$lambda$5(shown$delegate).ordinal()]) {
                case 1:
                    str2 = "Actualizando";
                    break;
                case 2:
                    str2 = "Todo al día";
                    break;
                case 3:
                    str2 = (String) state.getValue();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            TextKt.Text-Nvy7gAk(str2, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.92f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier9 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return RefreshOverlay$lambda$16(r1, r2, r3, r4, v4, v5);
            });
        }
    }
}
