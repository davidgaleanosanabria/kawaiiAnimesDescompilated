/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.AnimatedVisibilityKt
 *  androidx.compose.animation.AnimatedVisibilityScope
 *  androidx.compose.animation.EnterExitTransitionKt
 *  androidx.compose.animation.EnterTransition
 *  androidx.compose.animation.ExitTransition
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.home.component;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.repository.SyncState;
import com.darkdeveloper.kawaiianimes.domain.repository.SyncStep;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a9\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u00a2\u0006\u0002\u0010\b\u001a\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002\u00a8\u0006\u0010"}, d2={"SyncRefreshBox", "", "isRefreshing", "", "syncState", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;", "modifier", "Landroidx/compose/ui/Modifier;", "(ZLcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "syncStepLabel", "", "state", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nSyncStatusBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncStatusBox.kt\ncom/darkdeveloper/kawaiianimes/ui/home/component/SyncStatusBoxKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,94:1\n142#2:95\n142#2:124\n142#2:125\n142#2:126\n87#3,6:96\n94#3:130\n81#4,6:102\n88#4,6:117\n96#4:129\n402#5,9:108\n411#5:123\n412#5,2:127\n*S KotlinDebug\n*F\n+ 1 SyncStatusBox.kt\ncom/darkdeveloper/kawaiianimes/ui/home/component/SyncStatusBoxKt\n*L\n62#1:95\n66#1:124\n67#1:125\n69#1:126\n55#1:96,6\n55#1:130\n55#1:102,6\n55#1:117,6\n55#1:129\n55#1:108,9\n55#1:123\n55#1:127,2\n*E\n"})
public final class SyncStatusBoxKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-393020290, startOffset=1687, endOffset=2803)
    private static void SyncRefreshBox(boolean isRefreshing, SyncState syncState, Modifier modifier, Composer $composer, int $changed, int n) {
        void var3_3;
        int $dirty;
        block14: {
            int n2;
            int n3;
            block13: {
                block12: {
                    Intrinsics.checkNotNullParameter((Object)syncState, (String)"syncState");
                    $composer = $composer.startRestartGroup(-393020290);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed(isRefreshing) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)syncState) : $composer.changedInstance((Object)syncState)) ? 32 : 16;
                    }
                    if ((n & 4) == 0) break block12;
                    n3 = $dirty;
                    n2 = 384;
                    break block13;
                }
                if (($changed & 0x180) != 0) break block14;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 256 : 128;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-393020290, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.component.SyncRefreshBox (SyncStatusBox.kt:48)");
            }
            AnimatedVisibilityKt.AnimatedVisibility((boolean)isRefreshing, null, (EnterTransition)EnterExitTransitionKt.expandVertically$default(null, null, (boolean)false, null, (int)15, null).plus(EnterExitTransitionKt.fadeIn$default(null, (float)0.0f, (int)3, null)), (ExitTransition)EnterExitTransitionKt.shrinkVertically$default(null, null, (boolean)false, null, (int)15, null).plus(EnterExitTransitionKt.fadeOut$default(null, (float)0.0f, (int)3, null)), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)173296982, (boolean)true, (arg_0, arg_1, arg_2) -> SyncStatusBoxKt.SyncRefreshBox$lambda$0(modifier, syncState, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)(0x30D80 | 0xE & $dirty), (int)18);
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SyncStatusBoxKt.SyncRefreshBox$lambda$1(bl, (SyncState)var1_1, (Modifier)var2_2, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final String syncStepLabel(SyncState state2) {
        if (state2 instanceof SyncState.Syncing) {
            SyncState syncState;
            switch (WhenMappings.$EnumSwitchMapping$0[((SyncState.Syncing)syncState).getStep().ordinal()]) {
                case 1: {
                    return "Conectando a la API...";
                }
                case 2: {
                    return "Obteniendo datos...";
                }
                case 3: {
                    return "Guardando animes...";
                }
                case 4: {
                    return "Guardando episodios...";
                }
                case 5: {
                    return "Guardando players...";
                }
                case 6: {
                    return "Sincronizando listas...";
                }
                case 7: {
                    return "Sincronizando progreso...";
                }
                case 8: {
                    return "\u00a1Listo!";
                }
            }
            throw new NoWhenBranchMatchedException();
        }
        return "Actualizando...";
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=173296982, startOffset=1955, endOffset=2801)
    private static final Unit SyncRefreshBox$lambda$0(Modifier $modifier, SyncState $syncState, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed2) {
        block18: {
            void var3_3;
            block15: {
                Modifier modifier;
                String string2;
                String string3;
                Modifier $composer2;
                TextStyle textStyle;
                block17: {
                    block16: {
                        Modifier modifier$iv$iv;
                        void $composer$iv;
                        void horizontalAlignment$iv;
                        void verticalArrangement$iv;
                        Intrinsics.checkNotNullParameter((Object)$this$AnimatedVisibility, (String)"$this$AnimatedVisibility");
                        if (!$composer.shouldExecute(($changed2 & 0x11) != 16, $changed2 & 1)) break block15;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart((int)173296982, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.component.SyncRefreshBox.<anonymous> (SyncStatusBox.kt:54)");
                        }
                        $this$AnimatedVisibility = Arrangement.INSTANCE.getCenter();
                        Alignment.Horizontal $changed2 = Alignment.Companion.getCenterHorizontally();
                        $modifier = PaddingKt.padding-VpY3zN4$default((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)$modifier, (float)0.0f, (int)1, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)10))), (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurface-0d7_KjU(), null, (int)2, null), (float)0.0f, (float)Dp.constructor-impl((float)12.0f), (int)1, null);
                        $this$AnimatedVisibility = (Arrangement.Vertical)$this$AnimatedVisibility;
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)54);
                        void $composer$iv$iv = $composer$iv;
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                        CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                        Function0 function0 = ComposeUiNode.Companion.getConstructor();
                        void $composer$iv$iv$iv = $composer$iv$iv;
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
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)textStyle, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                        Modifier $composer$iv2 = $composer$iv$iv$iv;
                        ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                        ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)SizeKt.size-3ABfNKs((Modifier)PaddingKt.padding-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)8.0f), (int)7, null), (float)Dp.constructor-impl((float)28.0f)), (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getPrimary-0d7_KjU(), (float)Dp.constructor-impl((float)3.0f), (long)0L, (int)0, (float)0.0f, (Composer)$composer2, (int)390, (int)56);
                        if (!(string3 instanceof SyncState.Syncing)) break block16;
                        switch (WhenMappings.$EnumSwitchMapping$0[((SyncState.Syncing)((Object)string3)).getStep().ordinal()]) {
                            case 1: {
                                string2 = "Conectando a la API...";
                                break block17;
                            }
                            case 2: {
                                string2 = "Obteniendo datos...";
                                break block17;
                            }
                            case 3: {
                                string2 = "Guardando animes...";
                                break block17;
                            }
                            case 4: {
                                string2 = "Guardando episodios...";
                                break block17;
                            }
                            case 5: {
                                string2 = "Guardando players...";
                                break block17;
                            }
                            case 6: {
                                string2 = "Sincronizando listas...";
                                break block17;
                            }
                            case 7: {
                                string2 = "Sincronizando progreso...";
                                break block17;
                            }
                            case 8: {
                                string2 = "\u00a1Listo!";
                                break block17;
                            }
                            default: {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                    }
                    string2 = "Actualizando...";
                }
                string3 = string2;
                textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getLabelMedium();
                long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getOnSurface-0d7_KjU();
                TextKt.Text-Nvy7gAk((String)string3, null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)modifier, (int)0, (int)0, (int)131066);
                var3_3.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block18;
            }
            var3_3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SyncRefreshBox$lambda$1(boolean $isRefreshing, SyncState $syncState, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        block14: {
            Modifier modifier;
            int n;
            void var1_1;
            boolean bl;
            Composer composer;
            int n2;
            int n3;
            block13: {
                int n4;
                int n5;
                block12: {
                    block11: {
                        void var3_3;
                        n3 = $$default;
                        n2 = RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1));
                        composer = $composer;
                        bl = $isRefreshing;
                        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"syncState");
                        composer = composer.startRestartGroup(-393020290);
                        n = n2;
                        if ((n2 & 6) == 0) {
                            n |= composer.changed(bl) ? 4 : 2;
                        }
                        if ((n2 & 0x30) == 0) {
                            n |= ((n2 & 0x40) == 0 ? composer.changed((Object)var1_1) : composer.changedInstance((Object)var1_1)) ? 32 : 16;
                        }
                        if ((n3 & 4) == 0) break block11;
                        n5 = n;
                        n4 = 384;
                        break block12;
                    }
                    if ((n2 & 0x180) != 0) break block13;
                    n5 = n;
                    n4 = composer.changed((Object)modifier) ? 256 : 128;
                }
                n = n5 | n4;
            }
            if (composer.shouldExecute((n & 0x93) != 146, n & 1)) {
                if ((n3 & 4) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)-393020290, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.component.SyncRefreshBox (SyncStatusBox.kt:48)");
                }
                AnimatedVisibilityKt.AnimatedVisibility((boolean)bl, null, (EnterTransition)EnterExitTransitionKt.expandVertically$default(null, null, (boolean)false, null, (int)15, null).plus(EnterExitTransitionKt.fadeIn$default(null, (float)0.0f, (int)3, null)), (ExitTransition)EnterExitTransitionKt.shrinkVertically$default(null, null, (boolean)false, null, (int)15, null).plus(EnterExitTransitionKt.fadeOut$default(null, (float)0.0f, (int)3, null)), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)173296982, (boolean)true, (arg_0, arg_1, arg_2) -> SyncStatusBoxKt.SyncRefreshBox$lambda$0(modifier, (SyncState)var1_1, arg_0, arg_1, arg_2), (Composer)composer, (int)54)), (Composer)composer, (int)(0x30D80 | 0xE & n), (int)18);
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block14;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SyncStatusBoxKt.SyncRefreshBox$lambda$1(bl, (SyncState)var1_1, modifier, n2, n3, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[SyncStep.values().length];
            try {
                nArray[SyncStep.Connecting.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SyncStep.FetchingCatalog.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SyncStep.SavingAnimes.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SyncStep.SavingEpisodes.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SyncStep.SavingPlayers.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SyncStep.SyncingLists.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SyncStep.SyncingProgress.ordinal()] = 7;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SyncStep.Done.ordinal()] = 8;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

