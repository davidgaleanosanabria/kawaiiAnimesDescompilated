/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.material3.ButtonColors
 *  androidx.compose.material3.ButtonDefaults
 *  androidx.compose.material3.ButtonKt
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
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontFamily
 *  androidx.compose.ui.text.font.GenericFontFamily
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelStore
 *  androidx.lifecycle.ViewModelStoreOwner
 *  androidx.lifecycle.compose.FlowExtKt
 *  androidx.lifecycle.viewmodel.CreationExtras
 *  androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.scope.Scope
 *  org.koin.viewmodel.CreationExtrasExtKt
 *  org.koin.viewmodel.GetViewModelKt
 */
package com.darkdeveloper.kawaiianimes.ui.debug;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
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
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.GenericFontFamily;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.darkdeveloper.kawaiianimes.ui.debug.ComposableSingletons$DebugSyncScreenKt;
import com.darkdeveloper.kawaiianimes.ui.debug.DebugSyncState;
import com.darkdeveloper.kawaiianimes.ui.debug.DebugSyncViewModel;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardScrollKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001a9\u0010\u0000\u001a\u00020\u00012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u0006\u001a9\u0010\u000b\u001a\u00020\u00012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0001b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\f\u00b2\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002"}, d2={"DebugSyncScreen", "", "onBack", "Lkotlin/Function0;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncViewModel;", "(Lkotlin/jvm/functions/Function0;Lcom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncViewModel;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "DebugSyncScreenContent", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncState;"})
@SourceDebugExtension(value={"SMAP\nDebugSyncScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugSyncScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,125:1\n1047#2,6:126\n1047#2,6:142\n1047#2,6:189\n54#3:132\n48#3,9:133\n54#3:148\n48#3,9:149\n142#4:158\n142#4:187\n142#4:188\n142#4:195\n142#4:196\n142#4:197\n142#4:203\n142#4:204\n142#4:205\n87#5,6:159\n94#5:201\n81#6,6:165\n88#6,6:180\n96#6:200\n402#7,9:171\n411#7:186\n412#7,2:198\n85#8:202\n*S KotlinDebug\n*F\n+ 1 DebugSyncScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncScreenKt\n*L\n29#1:126,6\n40#1:142,6\n73#1:189,6\n30#1:132\n30#1:133,9\n41#1:148\n41#1:149,9\n49#1:158\n60#1:187\n69#1:188\n93#1:195\n103#1:196\n119#1:197\n81#1:203\n82#1:204\n88#1:205\n45#1:159,6\n45#1:201\n45#1:165,6\n45#1:180,6\n45#1:200\n45#1:171,9\n45#1:186\n45#1:198,2\n43#1:202\n*E\n"})
public final class DebugSyncScreenKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=346753559, startOffset=1163, endOffset=1317)
    public static final void DebugSyncScreen(Function0<Unit> onBack, DebugSyncViewModel viewModel, Composer $composer, int $changed, int n) {
        void var2_2;
        ViewModel viewModel2;
        int $dirty;
        block20: {
            int n2;
            int n3;
            block19: {
                block18: {
                    $composer = $composer.startRestartGroup(346753559);
                    $dirty = $changed;
                    if ((n & 1) == 0) break block18;
                    n3 = $dirty;
                    n2 = 6;
                    break block19;
                }
                if (($changed & 6) != 0) break block20;
                n3 = $dirty;
                n2 = $composer.changedInstance(onBack) ? 4 : 2;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (n & 2) == 0 && (($changed & 0x40) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            $composer.startDefaults();
            if (($changed & 1) == 0 || $composer.getDefaultsInvalid()) {
                if ((n & 1) != 0) {
                    Function0 function0;
                    Composer $this$cache$iv = $composer;
                    Object it$iv = $this$cache$iv.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        value$iv = DebugSyncScreenKt::DebugSyncScreen$lambda$0$0;
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        function0 = value$iv;
                    } else {
                        function0 = value$iv;
                    }
                    onBack = function0;
                }
                if ((n & 2) != 0) {
                    Composer $composer$iv = $composer;
                    ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
                    CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
                    Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
                    viewModel2 = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(DebugSyncViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)viewModel2, null, (Scope)scope$iv, null);
                    viewModel2 = (DebugSyncViewModel)viewModel2;
                    $dirty &= 0xFFFFFF8F;
                }
            } else {
                $composer.skipToGroupEnd();
                if ((n & 2) != 0) {
                    $dirty &= 0xFFFFFF8F;
                }
            }
            $composer.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)346753559, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.debug.DebugSyncScreen (DebugSyncScreen.kt:30)");
            }
            DebugSyncScreenKt.DebugSyncScreenContent((Function0<Unit>)onBack, (DebugSyncViewModel)viewModel2, $composer, 0xE & $dirty | DebugSyncViewModel.$stable << 3 | 0x70 & $dirty, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            Function0<Unit> function0;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DebugSyncScreenKt.DebugSyncScreen$lambda$1(function0, (DebugSyncViewModel)viewModel2, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1412305368, startOffset=1397, endOffset=4257)
    private static void DebugSyncScreenContent(Function0<Unit> onBack, DebugSyncViewModel viewModel, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty;
        block27: {
            int n2;
            int n3;
            block26: {
                block25: {
                    $composer = $composer.startRestartGroup(1412305368);
                    $dirty = $changed;
                    if ((n & 1) == 0) break block25;
                    n3 = $dirty;
                    n2 = 6;
                    break block26;
                }
                if (($changed & 6) != 0) break block27;
                n3 = $dirty;
                n2 = $composer.changedInstance(onBack) ? 4 : 2;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (n & 2) == 0 && (($changed & 0x40) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void horizontalAlignment$iv;
            void verticalArrangement$iv;
            ViewModel viewModel2;
            CreationExtras extras$iv;
            ViewModelStoreOwner viewModelStoreOwner$iv;
            $composer.startDefaults();
            if (($changed & 1) == 0 || $composer.getDefaultsInvalid()) {
                if ((n & 1) != 0) {
                    Object object2;
                    Function0 value$iv;
                    Composer $this$cache$iv2 = $composer;
                    Object it$iv = $this$cache$iv2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        value$iv = DebugSyncScreenKt::DebugSyncScreenContent$lambda$0$0;
                        $this$cache$iv2.updateRememberedValue((Object)value$iv);
                        object2 = value$iv;
                    } else {
                        object2 = it$iv;
                    }
                    onBack = value$iv = (Function0)object2;
                }
                if ((n & 2) != 0) {
                    Composer $composer$iv = $composer;
                    ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    viewModelStoreOwner$iv = viewModelStoreOwner;
                    extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
                    Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
                    viewModel2 = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(DebugSyncViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)scope$iv, null);
                    viewModel = (DebugSyncViewModel)viewModel2;
                    $dirty &= 0xFFFFFF8F;
                }
            } else {
                $composer.skipToGroupEnd();
                if ((n & 2) != 0) {
                    $dirty &= 0xFFFFFF8F;
                }
            }
            $composer.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1412305368, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.debug.DebugSyncScreenContent (DebugSyncScreen.kt:41)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            viewModelStoreOwner$iv = PaddingKt.padding-3ABfNKs((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getBackground-0d7_KjU(), null, (int)2, null), (float)Dp.constructor-impl((float)24.0f));
            viewModel2 = Arrangement.INSTANCE.getTop();
            extras$iv = Alignment.Companion.getCenterHorizontally();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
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
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope $this$DebugSyncScreenContent_u24lambda_u242 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextStyle compositeKeyHash$iv$iv22 = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getHeadlineMedium();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getOnBackground-0d7_KjU();
            TextKt.Text-Nvy7gAk((String)"\ud83d\udee0\ufe0f Debug \u2014 Generar DB", null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)compositeKeyHash$iv$iv22, (Composer)$composer2, (int)6, (int)0, (int)131066);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer2, (int)6);
            compositeKeyHash$iv$iv22 = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getBodyMedium();
            l = Color.copy-wmQWz5c$default((long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getOnBackground-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            TextKt.Text-Nvy7gAk((String)"Descarga el cat\u00e1logo, valida el esquema actual y publica autom\u00e1ticamente las DB prepobladas de cada plataforma.", null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)compositeKeyHash$iv$iv22, (Composer)$composer2, (int)0, (int)0, (int)131066);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f)), (Composer)$composer2, (int)6);
            localMap$iv$iv = $composer2;
            boolean invalid$iv = ($dirty & 0x70 ^ 0x30) > 32 && $composer.changedInstance((Object)viewModel) || ($dirty & 0x30) == 32;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Function0 value$iv = () -> DebugSyncScreenKt.DebugSyncScreenContent$lambda$2$0$0(viewModel);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Object object3 = (Function0)object;
            ButtonKt.Button((Function0)object3, null, (!DebugSyncScreenKt.DebugSyncScreenContent$lambda$1((State<DebugSyncState>)state$delegate).isSyncing() ? 1 : 0) != 0, null, (ButtonColors)ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getPrimary-0d7_KjU(), 0L, 0L, 0L, (Composer)$composer2, 24576, 14), null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-481627726, (boolean)true, (arg_0, arg_1, arg_2) -> DebugSyncScreenKt.DebugSyncScreenContent$lambda$2$1(state$delegate, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)0x30000000, (int)490);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer2, (int)6);
            ButtonKt.Button((Function0)onBack, null, (boolean)false, null, (ButtonColors)ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getSurfaceVariant-0d7_KjU(), 0L, 0L, 0L, (Composer)$composer2, 24576, 14), null, null, null, null, ComposableSingletons$DebugSyncScreenKt.INSTANCE.getLambda$1688509083$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)(0x30000000 | 0xE & $dirty), (int)494);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f)), (Composer)$composer2, (int)6);
            if (((CharSequence)DebugSyncScreenKt.DebugSyncScreenContent$lambda$1((State<DebugSyncState>)state$delegate).getLog()).length() > 0) {
                $composer2.startReplaceGroup(476418173);
                object3 = DebugSyncScreenKt.DebugSyncScreenContent$lambda$1((State<DebugSyncState>)state$delegate).getLog();
                GenericFontFamily genericFontFamily = FontFamily.Companion.getMonospace();
                long l2 = TextUnitKt.getSp((int)12);
                long l3 = Color.copy-wmQWz5c$default((long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getOnBackground-0d7_KjU(), (float)0.9f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                Modifier modifier = KeyboardScrollKt.verticalScrollWithKeyboard(PaddingKt.padding-3ABfNKs((Modifier)BackgroundKt.background-bw27NRU((Modifier)ColumnScope.weight$default((ColumnScope)$this$DebugSyncScreenContent_u24lambda_u242, (Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)1.0f, (boolean)false, (int)2, null), (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getSurface-0d7_KjU(), (Shape)((Shape)MaterialTheme.INSTANCE.getShapes((Composer)$composer2, 6).getMedium())), (float)Dp.constructor-impl((float)12.0f)), false, null, false, (Composer)$composer2, 0, 7);
                TextKt.Text-Nvy7gAk((String)object3, (Modifier)modifier, (long)l3, null, (long)l2, null, null, (FontFamily)((FontFamily)genericFontFamily), (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24576, (int)0, (int)261992);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(476984512);
                $composer2.endReplaceGroup();
            }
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
            Function0<Unit> function0;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DebugSyncScreenKt.DebugSyncScreenContent$lambda$3(function0, (DebugSyncViewModel)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    private static final DebugSyncState DebugSyncScreenContent$lambda$1(State<DebugSyncState> $state$delegate) {
        State<DebugSyncState> state2 = $state$delegate;
        return (DebugSyncState)state2.getValue();
    }

    private static final Unit DebugSyncScreen$lambda$0$0() {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DebugSyncScreen$lambda$1(Function0 $onBack, DebugSyncViewModel $viewModel, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DebugSyncScreenKt.DebugSyncScreen((Function0<Unit>)$onBack, (DebugSyncViewModel)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    private static final Unit DebugSyncScreenContent$lambda$0$0() {
        return Unit.INSTANCE;
    }

    private static final Unit DebugSyncScreenContent$lambda$2$0$0(DebugSyncViewModel $viewModel) {
        $viewModel.startSync();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-481627726, startOffset=2748, endOffset=3218)
    private static final Unit DebugSyncScreenContent$lambda$2$1(State $state$delegate, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button, (String)"$this$Button");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            State state2;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-481627726, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.debug.DebugSyncScreenContent.<anonymous>.<anonymous> (DebugSyncScreen.kt:78)");
            }
            if (DebugSyncScreenKt.DebugSyncScreenContent$lambda$1((State<DebugSyncState>)$state$delegate).isSyncing()) {
                $composer.startReplaceGroup(1314209572);
                Modifier modifier = SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
                float f = Dp.constructor-impl((float)2.0f);
                long l = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnPrimary-0d7_KjU();
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)modifier, (long)l, (float)f, (long)0L, (int)0, (float)0.0f, (Composer)$composer, (int)390, (int)56);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1314419504);
                $composer.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk((String)(DebugSyncScreenKt.DebugSyncScreenContent$lambda$1((State<DebugSyncState>)state2).isSyncing() ? "  Generando..." : "\u25b6 Generar y publicar DB"), (Modifier)PaddingKt.padding-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f), (float)0.0f, (int)2, null), (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)48, (int)0, (int)262140);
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
    private static final Unit DebugSyncScreenContent$lambda$3(Function0 $onBack, DebugSyncViewModel $viewModel, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DebugSyncScreenKt.DebugSyncScreenContent((Function0<Unit>)$onBack, (DebugSyncViewModel)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }
}

