/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ScrollKt
 *  androidx.compose.foundation.ScrollState
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.IntrinsicKt
 *  androidx.compose.foundation.layout.IntrinsicSize
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEventType
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.compose.ui.input.key.KeyInputModifierKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.unit.Dp
 *  androidx.lifecycle.compose.FlowExtKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.reflect.KFunction
 *  kotlinx.coroutines.CoroutineScope
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.scope.Scope
 */
package com.darkdeveloper.kawaiianimes.ui.points;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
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
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopToastKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import com.darkdeveloper.kawaiianimes.ui.points.DailyProgress;
import com.darkdeveloper.kawaiianimes.ui.points.PointsContent;
import com.darkdeveloper.kawaiianimes.ui.points.PointsHeaderKt;
import com.darkdeveloper.kawaiianimes.ui.points.PointsHeroKt;
import com.darkdeveloper.kawaiianimes.ui.points.PointsInfoCardsKt;
import com.darkdeveloper.kawaiianimes.ui.points.PointsUiState;
import com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u000b\u00b2\u0006\n\u0010\f\u001a\u00020\rX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u0084\u0002"}, d2={"DesktopPointsScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel;", "onBack", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/points/PointsUiState;", "session", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;"})
@SourceDebugExtension(value={"SMAP\nDesktopPointsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopPointsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/points/DesktopPointsScreenKt\n+ 2 Inject.kt\norg/koin/compose/InjectKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,88:1\n90#2:89\n88#2,4:90\n92#2:97\n1128#3,3:94\n1131#3,3:98\n1047#3,6:101\n1047#3,6:107\n1047#3,6:113\n1047#3,6:216\n1047#3,6:267\n70#4:119\n67#4,9:120\n77#4:276\n81#5,6:129\n88#5,6:144\n81#5,6:161\n88#5,6:176\n81#5,6:194\n88#5,6:209\n81#5,6:232\n88#5,6:247\n96#5:256\n96#5:260\n96#5:265\n96#5:275\n402#6,9:135\n411#6:150\n402#6,9:167\n411#6:182\n402#6,9:200\n411#6:215\n402#6,9:238\n411#6,3:253\n412#6,2:258\n412#6,2:263\n412#6,2:273\n87#7:151\n84#7,9:152\n87#7:223\n85#7,8:224\n94#7:257\n94#7:266\n142#8:183\n142#8:184\n142#8:222\n142#8:262\n99#9:185\n97#9,8:186\n106#9:261\n85#10:277\n85#10:278\n*S KotlinDebug\n*F\n+ 1 DesktopPointsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/points/DesktopPointsScreenKt\n*L\n38#1:89\n38#1:90,4\n38#1:97\n38#1:94,3\n38#1:98,3\n41#1:101,6\n44#1:107,6\n54#1:113,6\n75#1:216,6\n85#1:267,6\n49#1:119\n49#1:120,9\n49#1:276\n49#1:129,6\n49#1:144,6\n64#1:161,6\n64#1:176,6\n66#1:194,6\n66#1:209,6\n78#1:232,6\n78#1:247,6\n78#1:256\n66#1:260\n64#1:265\n49#1:275\n49#1:135,9\n49#1:150\n64#1:167,9\n64#1:182\n66#1:200,9\n66#1:215\n78#1:238,9\n78#1:253,3\n66#1:258,2\n64#1:263,2\n49#1:273,2\n64#1:151\n64#1:152,9\n78#1:223\n78#1:224,8\n78#1:257\n64#1:266\n67#1:183\n68#1:184\n78#1:222\n83#1:262\n66#1:185\n66#1:186,8\n66#1:261\n37#1:277\n39#1:278\n*E\n"})
public final class DesktopPointsScreenKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1088879032, startOffset=1593, endOffset=4080)
    public static final void DesktopPointsScreen(PointsViewModel viewModel, Function0<Unit> onBack, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
        $composer = $composer.startRestartGroup(-1088879032);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onBack) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            void $composer2;
            void $composer$iv;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void modifier$iv;
            void verticalArrangement$iv;
            Object object2;
            KFunction value$iv;
            Arrangement.Vertical $this$cache$iv2;
            void $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void horizontalArrangement$iv;
            void $composer4;
            Modifier measurePolicy$iv$iv3;
            void modifier$iv$iv3;
            void $composer5;
            Modifier measurePolicy$iv$iv4;
            void modifier$iv$iv4;
            Object object3;
            Alignment $this$cache$iv3;
            Object object4;
            Integer value$iv2;
            Integer $this$cache$iv4;
            Object object5;
            Object $this$cache$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1088879032, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.points.DesktopPointsScreen (DesktopPointsScreen.kt:35)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            Composer $composer$iv2 = $composer;
            Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv2, (int)0);
            Composer composer = $composer$iv2;
            boolean invalid$iv$iv = $composer$iv2.changed(null) | $composer$iv2.changed((Object)scope$iv);
            Object it$iv$iv = $this$cache$iv$iv.rememberedValue();
            if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = Scope.get$default((Scope)scope$iv, (KClass)Reflection.getOrCreateKotlinClass(SessionManager.class), null, null, (int)4, null);
                $this$cache$iv$iv.updateRememberedValue(value$iv$iv);
                object5 = value$iv$iv;
            } else {
                object5 = it$iv$iv;
            }
            $this$cache$iv$iv = object5;
            Object value$iv$iv = object5;
            SessionManager sessionManager = (SessionManager)object5;
            State session$delegate = FlowExtKt.collectAsStateWithLifecycle(sessionManager.getSessionState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            if (sessionManager.isPremium()) {
                Object object6;
                State state2;
                $composer.startReplaceGroup(1093050007);
                State state3 = state2 = session$delegate;
                SessionState sessionState = (SessionState)state2.getValue();
                session$delegate = $composer;
                boolean invalid$iv = ($dirty & 0x70) == 32;
                Object it$iv = $this$cache$iv4.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    SessionState sessionState2;
                    sessionState = sessionState2 = sessionState;
                    value$iv2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(onBack, null){
                        private int label;
                        private /* synthetic */ Function0<Unit> $onBack;
                        {
                            void var2_2;
                            void var1_1;
                            this.$onBack = var1_1;
                            super(2, (Continuation)var2_2);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void var1_1;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)var1_1);
                            this.$onBack.invoke();
                            return Unit.INSTANCE;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    $this$cache$iv4.updateRememberedValue(value$iv2);
                    object6 = value$iv2;
                } else {
                    object6 = it$iv;
                }
                sessionManager = (Function2)object6;
                EffectsKt.LaunchedEffect((Object)sessionState, (Function2)sessionManager, (Composer)$composer, (int)0);
                $composer.endReplaceGroup();
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopPointsScreenKt.DesktopPointsScreen$lambda$3(viewModel, onBack, $changed, arg_0, arg_1));
                    return;
                }
                return;
            }
            $composer.startReplaceGroup(1093114394);
            $composer.endReplaceGroup();
            Composer $this$cache$iv5 = $composer;
            Object it$iv = $this$cache$iv5.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                User user = sessionManager.getCurrentUser();
                value$iv2 = user != null ? Integer.valueOf(user.getPointKawaii()) : null;
                $this$cache$iv5.updateRememberedValue((Object)value$iv2);
                object4 = value$iv2;
            } else {
                object4 = it$iv;
            }
            Integer cached = $this$cache$iv4 = (Integer)object4;
            boolean syncEnabled = !DesktopPointsScreenKt.DesktopPointsScreen$lambda$0((State<PointsUiState>)state$delegate).isRefreshingPoints() && !DesktopPointsScreenKt.DesktopPointsScreen$lambda$0((State<PointsUiState>)state$delegate).isEarning() && !DesktopPointsScreenKt.DesktopPointsScreen$lambda$0((State<PointsUiState>)state$delegate).isAdLoading();
            int points = PointsContent.displayedPoints(DesktopPointsScreenKt.DesktopPointsScreen$lambda$0((State<PointsUiState>)state$delegate).getCurrentPoints(), DesktopPointsScreenKt.DesktopPointsScreen$lambda$0((State<PointsUiState>)state$delegate).isServerStatusLoaded(), cached);
            DailyProgress daily = PointsContent.daily(DesktopPointsScreenKt.DesktopPointsScreen$lambda$0((State<PointsUiState>)state$delegate).getEarnedToday(), DesktopPointsScreenKt.DesktopPointsScreen$lambda$0((State<PointsUiState>)state$delegate).getDailyLimit(), DesktopPointsScreenKt.DesktopPointsScreen$lambda$0((State<PointsUiState>)state$delegate).isRefreshingPoints(), DesktopPointsScreenKt.DesktopPointsScreen$lambda$0((State<PointsUiState>)state$delegate).isServerStatusLoaded(), DesktopPointsScreenKt.DesktopPointsScreen$lambda$0((State<PointsUiState>)state$delegate).isPremium());
            Modifier modifier = KeyboardFocusGuardKt.keyboardFocusGuard(BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)ColorKt.Color((long)4278782220L), null, (int)2, null), null, false, $composer, 6, 3);
            it$iv = $composer;
            boolean invalid$iv = ($dirty & 0x70) == 32 | $composer.changed(syncEnabled) | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel));
            Object it$iv2 = $this$cache$iv3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Modifier modifier2;
                modifier = modifier2 = modifier;
                Function1 value$iv3 = (Function1)new Function1<KeyEvent, Boolean>(onBack, syncEnabled, viewModel){
                    private /* synthetic */ Function0<Unit> $onBack;
                    private /* synthetic */ boolean $syncEnabled;
                    private /* synthetic */ PointsViewModel $viewModel;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$onBack = var1_1;
                        this.$syncEnabled = var2_2;
                        this.$viewModel = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Boolean invoke-ZmokQxo(Object event) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                        if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)var1_1);
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
                            this.$onBack.invoke();
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getS-EK5gGoQ())) {
                            if (this.$syncEnabled) {
                                this.$viewModel.refreshPoints();
                            }
                        } else {
                            return Boolean.FALSE;
                        }
                        return Boolean.TRUE;
                    }
                };
                $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                object3 = value$iv3;
            } else {
                object3 = it$iv2;
            }
            Function1 value$iv3 = (Function1)object3;
            value$iv3 = KeyInputModifierKt.onKeyEvent((Modifier)modifier, (Function1)value$iv3);
            Composer $composer$iv3 = $composer;
            $this$cache$iv3 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv3, (boolean)false);
            Composer $composer$iv$iv = $composer$iv3;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv4);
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
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv4, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv4 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            measurePolicy$iv$iv4 = ScrollKt.verticalScroll$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (ScrollState)ScrollKt.rememberScrollState((int)0, (Composer)$composer5, (int)0, (int)1), (boolean)false, null, (boolean)false, (int)14, null);
            void $composer$iv5 = $composer5;
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv5, (int)0);
            void $composer$iv$iv2 = $composer$iv5;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv3);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv6 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            PointsHeaderKt.PointsHeader(onBack, (Composer)$composer4, 0xE & $dirty >> 3);
            measurePolicy$iv$iv3 = PaddingKt.padding-VpY3zN4((Modifier)IntrinsicKt.height((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (IntrinsicSize)IntrinsicSize.Min), (float)Dp.constructor-impl((float)40.0f), (float)Dp.constructor-impl((float)8.0f));
            Arrangement.Horizontal compositeKeyHash$iv$iv22 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)26.0f));
            void $composer$iv7 = $composer4;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv7, (int)6);
            void $composer$iv$iv3 = $composer$iv7;
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv2);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv8 = $composer$iv$iv$iv3;
            RowScope $this$DesktopPointsScreen_u24lambda_u246_u240_u240 = (RowScope)RowScopeInstance.INSTANCE;
            int n = points;
            DailyProgress dailyProgress = daily;
            boolean bl = DesktopPointsScreenKt.DesktopPointsScreen$lambda$0((State<PointsUiState>)state$delegate).isRefreshingPoints();
            boolean bl2 = syncEnabled;
            daily = $composer3;
            boolean invalid$iv2 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            Object it$iv3 = $this$cache$iv2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                boolean bl3 = bl2;
                boolean bl4 = bl;
                DailyProgress dailyProgress2 = dailyProgress;
                int n2 = n;
                KFunction kFunction = (KFunction)new Function0<Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PointsViewModel)((Object)((CallableReference)this).receiver)).refreshPoints();
                    }
                };
                n = n2;
                dailyProgress = dailyProgress2;
                bl = bl4;
                bl2 = bl3;
                value$iv = kFunction;
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv3;
            }
            KFunction kFunction = (KFunction)object2;
            PointsHeroKt.PointsBalanceCard(n, dailyProgress, bl, bl2, (Function0<Unit>)((Function0)kFunction), SizeKt.fillMaxHeight$default((Modifier)RowScope.weight$default((RowScope)$this$DesktopPointsScreen_u24lambda_u246_u240_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (float)0.0f, (int)1, null), (Composer)$composer3, 0, 0);
            kFunction = RowScope.weight$default((RowScope)$this$DesktopPointsScreen_u24lambda_u246_u240_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            $this$cache$iv2 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            void $composer$iv9 = $composer3;
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv9, (int)6);
            value$iv = modifier$iv;
            MeasurePolicy measurePolicy = measurePolicy$iv4;
            void $composer$iv$iv4 = $composer$iv9;
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv4, (int)0));
            CompositionLocalMap localMap$iv$iv4 = $composer$iv$iv4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv4, (Modifier)modifier$iv$iv);
            Function0 function04 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv4 = $composer$iv$iv4;
            if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv4.startReusableNode();
            if ($composer$iv$iv$iv4.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)localMap$iv$iv4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)materialized$iv$iv4, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var84_58 = $composer$iv = $composer$iv$iv$iv4;
            ColumnScope cfr_ignored_2 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            if (DesktopPointsScreenKt.DesktopPointsScreen$lambda$0((State<PointsUiState>)state$delegate).isPremium()) {
                $composer2.startReplaceGroup(1584578700);
                PointsInfoCardsKt.PremiumPanel((Composer)$composer2, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1584579337);
                PointsInfoCardsKt.EarnPanel((Composer)$composer2, 0);
                $composer2.endReplaceGroup();
            }
            PointsInfoCardsKt.PointsStepsSection(PointsContent.steps(DesktopPointsScreenKt.DesktopPointsScreen$lambda$0((State<PointsUiState>)state$delegate).getDailyLimit()), (Composer)$composer2, 0);
            $composer$iv$iv$iv4.endNode();
            $composer$iv$iv$iv3.endNode();
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)32.0f)), (Composer)$composer4, (int)6);
            $composer$iv$iv$iv2.endNode();
            String string2 = DesktopPointsScreenKt.DesktopPointsScreen$lambda$0((State<PointsUiState>)state$delegate).getMessage();
            $composer3 = $composer5;
            boolean invalid$iv3 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            Object it$iv4 = $this$cache$iv.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                String string3;
                string2 = string3 = string2;
                KFunction value$iv4 = (KFunction)new Function0<Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PointsViewModel)((Object)((CallableReference)this).receiver)).clearMessage();
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv4);
                object = value$iv4;
            } else {
                object = it$iv4;
            }
            KFunction kFunction2 = (KFunction)object;
            DesktopToastKt.DesktopToast(string2, (Function0<Unit>)((Function0)kFunction2), null, 0L, null, null, (Composer)$composer5, 0, 60);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var1_1;
            PointsViewModel pointsViewModel;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopPointsScreenKt.DesktopPointsScreen$lambda$7(pointsViewModel, (Function0)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    private static final PointsUiState DesktopPointsScreen$lambda$0(State<PointsUiState> $state$delegate) {
        State<PointsUiState> state2 = $state$delegate;
        return (PointsUiState)state2.getValue();
    }

    private static final SessionState DesktopPointsScreen$lambda$1(State<? extends SessionState> $session$delegate) {
        State<? extends SessionState> state2 = $session$delegate;
        return (SessionState)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopPointsScreen$lambda$3(PointsViewModel $viewModel, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        DesktopPointsScreenKt.DesktopPointsScreen($viewModel, (Function0<Unit>)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopPointsScreen$lambda$7(PointsViewModel $viewModel, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        DesktopPointsScreenKt.DesktopPointsScreen($viewModel, (Function0<Unit>)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }
}

