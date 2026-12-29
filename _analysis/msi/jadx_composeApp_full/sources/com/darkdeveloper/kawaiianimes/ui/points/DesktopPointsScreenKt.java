package com.darkdeveloper.kawaiianimes.ui.points;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopToastKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: DesktopPointsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/DesktopPointsScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006¨\u0006\u000b²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u0084\u0002²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u0084\u0002"}, d2 = {"DesktopPointsScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel;", "onBack", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/points/PointsUiState;", "session", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;"})
@SourceDebugExtension({"SMAP\nDesktopPointsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopPointsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/points/DesktopPointsScreenKt\n+ 2 Inject.kt\norg/koin/compose/InjectKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,88:1\n90#2:89\n88#2,4:90\n92#2:97\n1128#3,3:94\n1131#3,3:98\n1047#3,6:101\n1047#3,6:107\n1047#3,6:113\n1047#3,6:216\n1047#3,6:267\n70#4:119\n67#4,9:120\n77#4:276\n81#5,6:129\n88#5,6:144\n81#5,6:161\n88#5,6:176\n81#5,6:194\n88#5,6:209\n81#5,6:232\n88#5,6:247\n96#5:256\n96#5:260\n96#5:265\n96#5:275\n402#6,9:135\n411#6:150\n402#6,9:167\n411#6:182\n402#6,9:200\n411#6:215\n402#6,9:238\n411#6,3:253\n412#6,2:258\n412#6,2:263\n412#6,2:273\n87#7:151\n84#7,9:152\n87#7:223\n85#7,8:224\n94#7:257\n94#7:266\n142#8:183\n142#8:184\n142#8:222\n142#8:262\n99#9:185\n97#9,8:186\n106#9:261\n85#10:277\n85#10:278\n*S KotlinDebug\n*F\n+ 1 DesktopPointsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/points/DesktopPointsScreenKt\n*L\n38#1:89\n38#1:90,4\n38#1:97\n38#1:94,3\n38#1:98,3\n41#1:101,6\n44#1:107,6\n54#1:113,6\n75#1:216,6\n85#1:267,6\n49#1:119\n49#1:120,9\n49#1:276\n49#1:129,6\n49#1:144,6\n64#1:161,6\n64#1:176,6\n66#1:194,6\n66#1:209,6\n78#1:232,6\n78#1:247,6\n78#1:256\n66#1:260\n64#1:265\n49#1:275\n49#1:135,9\n49#1:150\n64#1:167,9\n64#1:182\n66#1:200,9\n66#1:215\n78#1:238,9\n78#1:253,3\n66#1:258,2\n64#1:263,2\n49#1:273,2\n64#1:151\n64#1:152,9\n78#1:223\n78#1:224,8\n78#1:257\n64#1:266\n67#1:183\n68#1:184\n78#1:222\n83#1:262\n66#1:185\n66#1:186,8\n66#1:261\n37#1:277\n39#1:278\n*E\n"})
public final class DesktopPointsScreenKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit DesktopPointsScreen$lambda$3(PointsViewModel $viewModel, Function0 $onBack, int $$changed, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        DesktopPointsScreen($viewModel, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit DesktopPointsScreen$lambda$7(PointsViewModel $viewModel, Function0 $onBack, int $$changed, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        DesktopPointsScreen($viewModel, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final PointsUiState DesktopPointsScreen$lambda$0(State<PointsUiState> state) {
        return (PointsUiState) state.getValue();
    }

    private static final SessionState DesktopPointsScreen$lambda$1(State<? extends SessionState> state) {
        return (SessionState) state.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1088879032, startOffset = 1593, endOffset = 4080)
    @Composable
    public static final void DesktopPointsScreen(final PointsViewModel viewModel, final Function0<Unit> function0, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-1088879032);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if ($composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1088879032, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.points.DesktopPointsScreen (DesktopPointsScreen.kt:35)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            Scope scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
            boolean invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
            Object it$iv$iv = $composer2.rememberedValue();
            if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv);
                obj = value$iv$iv;
            } else {
                obj = it$iv$iv;
            }
            SessionManager sessionManager = (SessionManager) obj;
            State session$delegate = FlowExtKt.collectAsStateWithLifecycle(sessionManager.getSessionState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            if (sessionManager.isPremium()) {
                $composer2.startReplaceGroup(1093050007);
                SessionState sessionState = (SessionState) session$delegate.getValue();
                boolean invalid$iv = ($dirty & 112) == 32;
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (Function2) new DesktopPointsScreenKt$DesktopPointsScreen$1$1(function0, null);
                    sessionState = sessionState;
                    $composer2.updateRememberedValue(value$iv);
                    obj6 = value$iv;
                } else {
                    obj6 = it$iv;
                }
                EffectsKt.LaunchedEffect(sessionState, (Function2) obj6, $composer2, 0);
                $composer2.endReplaceGroup();
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                        return DesktopPointsScreen$lambda$3(r1, r2, r3, v3, v4);
                    });
                    return;
                }
                return;
            }
            $composer2.startReplaceGroup(1093114394);
            $composer2.endReplaceGroup();
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                User currentUser = sessionManager.getCurrentUser();
                Object value$iv2 = currentUser != null ? Integer.valueOf(currentUser.getPointKawaii()) : null;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Integer cached = (Integer) obj2;
            final boolean syncEnabled = (DesktopPointsScreen$lambda$0(state$delegate).isRefreshingPoints() || DesktopPointsScreen$lambda$0(state$delegate).isEarning() || DesktopPointsScreen$lambda$0(state$delegate).isAdLoading()) ? false : true;
            PointsContent pointsContent = PointsContent.INSTANCE;
            int points = PointsContent.displayedPoints(DesktopPointsScreen$lambda$0(state$delegate).getCurrentPoints(), DesktopPointsScreen$lambda$0(state$delegate).isServerStatusLoaded(), cached);
            PointsContent pointsContent2 = PointsContent.INSTANCE;
            DailyProgress daily = PointsContent.daily(DesktopPointsScreen$lambda$0(state$delegate).getEarnedToday(), DesktopPointsScreen$lambda$0(state$delegate).getDailyLimit(), DesktopPointsScreen$lambda$0(state$delegate).isRefreshingPoints(), DesktopPointsScreen$lambda$0(state$delegate).isServerStatusLoaded(), DesktopPointsScreen$lambda$0(state$delegate).isPremium());
            Modifier modifierKeyboardFocusGuard = KeyboardFocusGuardKt.keyboardFocusGuard(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), ColorKt.Color(4278782220L), (Shape) null, 2, (Object) null), null, false, $composer2, 6, 3);
            boolean invalid$iv2 = (($dirty & 112) == 32) | $composer2.changed(syncEnabled) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel)));
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.points.DesktopPointsScreenKt$DesktopPointsScreen$3$1
                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    private Boolean m1572invokeZmokQxo(Object event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                        if (Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
                            function0.invoke();
                        } else {
                            if (!Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getS-EK5gGoQ())) {
                                return Boolean.FALSE;
                            }
                            if (syncEnabled) {
                                viewModel.refreshPoints();
                            }
                        }
                        return Boolean.TRUE;
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        Object obj7 = ((KeyEvent) p1).unbox-impl();
                        Intrinsics.checkNotNullParameter(obj7, "event");
                        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj7), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        long j = KeyEvent_desktopKt.getKey-ZmokQxo(obj7);
                        if (Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
                            function0.invoke();
                        } else {
                            if (!Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getS-EK5gGoQ())) {
                                return Boolean.FALSE;
                            }
                            if (syncEnabled) {
                                viewModel.refreshPoints();
                            }
                        }
                        return Boolean.TRUE;
                    }
                };
                modifierKeyboardFocusGuard = modifierKeyboardFocusGuard;
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            Modifier modifier$iv = KeyInputModifierKt.onKeyEvent(modifierKeyboardFocusGuard, (Function1) obj3);
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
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
            Modifier modifier$iv2 = ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
            PointsHeaderKt.PointsHeader(function0, $composer2, 14 & ($dirty >> 3));
            Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(IntrinsicKt.height(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), IntrinsicSize.Min), Dp.constructor-impl(40.0f), Dp.constructor-impl(8.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(26.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 6);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$DesktopPointsScreen_u24lambda_u246_u240_u240 = RowScopeInstance.INSTANCE;
            int i = points;
            DailyProgress dailyProgress = daily;
            boolean zIsRefreshingPoints = DesktopPointsScreen$lambda$0(state$delegate).isRefreshingPoints();
            boolean z = syncEnabled;
            boolean invalid$iv3 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (KFunction) new DesktopPointsScreenKt$DesktopPointsScreen$4$1$1$1$1(viewModel);
                i = i;
                dailyProgress = dailyProgress;
                zIsRefreshingPoints = zIsRefreshingPoints;
                z = z;
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            PointsHeroKt.PointsBalanceCard(i, dailyProgress, zIsRefreshingPoints, z, (KFunction) obj4, SizeKt.fillMaxHeight$default(RowScope.weight$default($this$DesktopPointsScreen_u24lambda_u246_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null), $composer2, 0, 0);
            Modifier modifier$iv4 = RowScope.weight$default($this$DesktopPointsScreen_u24lambda_u246_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 6);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv4);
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
            if (DesktopPointsScreen$lambda$0(state$delegate).isPremium()) {
                $composer2.startReplaceGroup(1584578700);
                PointsInfoCardsKt.PremiumPanel($composer2, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1584579337);
                PointsInfoCardsKt.EarnPanel($composer2, 0);
                $composer2.endReplaceGroup();
            }
            PointsContent pointsContent3 = PointsContent.INSTANCE;
            PointsInfoCardsKt.PointsStepsSection(PointsContent.steps(DesktopPointsScreen$lambda$0(state$delegate).getDailyLimit()), $composer2, 0);
            $composer2.endNode();
            $composer2.endNode();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), $composer2, 6);
            $composer2.endNode();
            String message = DesktopPointsScreen$lambda$0(state$delegate).getMessage();
            boolean invalid$iv4 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = (KFunction) new DesktopPointsScreenKt$DesktopPointsScreen$4$2$1(viewModel);
                message = message;
                $composer2.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            DesktopToastKt.DesktopToast(message, (KFunction) obj5, null, 0L, null, null, $composer2, 0, 60);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope((v3, v4) -> {
                return DesktopPointsScreen$lambda$7(r1, r2, r3, v3, v4);
            });
        }
    }
}
