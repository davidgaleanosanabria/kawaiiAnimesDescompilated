package com.darkdeveloper.kawaiianimes.ui.debug;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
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
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardScrollKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* JADX INFO: compiled from: DebugSyncScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/debug/DebugSyncScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001a9\u0010\u0000\u001a\u00020\u00012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001a9\u0010\u000b\u001a\u00020\u00012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0001b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006¨\u0006\f²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002"}, d2 = {"DebugSyncScreen", "", "onBack", "Lkotlin/Function0;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncViewModel;", "(Lkotlin/jvm/functions/Function0;Lcom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncViewModel;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "DebugSyncScreenContent", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncState;"})
@SourceDebugExtension({"SMAP\nDebugSyncScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugSyncScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,125:1\n1047#2,6:126\n1047#2,6:142\n1047#2,6:189\n54#3:132\n48#3,9:133\n54#3:148\n48#3,9:149\n142#4:158\n142#4:187\n142#4:188\n142#4:195\n142#4:196\n142#4:197\n142#4:203\n142#4:204\n142#4:205\n87#5,6:159\n94#5:201\n81#6,6:165\n88#6,6:180\n96#6:200\n402#7,9:171\n411#7:186\n412#7,2:198\n85#8:202\n*S KotlinDebug\n*F\n+ 1 DebugSyncScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncScreenKt\n*L\n29#1:126,6\n40#1:142,6\n73#1:189,6\n30#1:132\n30#1:133,9\n41#1:148\n41#1:149,9\n49#1:158\n60#1:187\n69#1:188\n93#1:195\n103#1:196\n119#1:197\n81#1:203\n82#1:204\n88#1:205\n45#1:159,6\n45#1:201\n45#1:165,6\n45#1:180,6\n45#1:200\n45#1:171,9\n45#1:186\n45#1:198,2\n43#1:202\n*E\n"})
public final class DebugSyncScreenKt {
    private static final Unit DebugSyncScreen$lambda$1(Function0 $onBack, DebugSyncViewModel $viewModel, int $$changed, int $$default, Composer $composer, int $force) {
        DebugSyncScreen($onBack, $viewModel, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit DebugSyncScreenContent$lambda$3(Function0 $onBack, DebugSyncViewModel $viewModel, int $$changed, int $$default, Composer $composer, int $force) {
        DebugSyncScreenContent($onBack, $viewModel, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit DebugSyncScreen$lambda$0$0() {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0056  */
    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:27:0x0079  */
    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00db  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:53:0x014f  */
    /* JADX WARN: Code duplicated, block: B:57:0x017a  */
    /* JADX WARN: Code duplicated, block: B:60:0x018a  */
    /* JADX WARN: Code duplicated, block: B:63:0x019b A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 346753559, startOffset = 1163, endOffset = 1317)
    @Composable
    public static final void DebugSyncScreen(Function0<Unit> function0, DebugSyncViewModel viewModel, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        ViewModelStoreOwner viewModelStoreOwner$iv;
        Object objRememberedValue;
        Object obj;
        int i4;
        boolean zChangedInstance;
        Composer $composer2 = $composer.startRestartGroup(346753559);
        int $dirty = $changed;
        if ((i & 1) == 0) {
            if (($changed & 6) == 0) {
                i2 = $dirty;
                i3 = $composer2.changedInstance(function0) ? 4 : 2;
            }
            if (($changed & 48) == 0) {
                int i5 = $dirty;
                if ((i & 2) != 0) {
                    i4 = 16;
                } else {
                    if (($changed & 64) == 0) {
                        zChangedInstance = $composer2.changed(viewModel);
                    } else {
                        zChangedInstance = $composer2.changedInstance(viewModel);
                    }
                    if (zChangedInstance) {
                        i4 = 32;
                    } else {
                        i4 = 16;
                    }
                }
                $dirty = i5 | i4;
            }
            if (($dirty & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                $composer2.startDefaults();
                if (($changed & 1) != 0 || $composer2.getDefaultsInvalid()) {
                    if ((i & 1) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv = DebugSyncScreenKt::DebugSyncScreen$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv);
                            obj = value$iv;
                        } else {
                            obj = objRememberedValue;
                        }
                        function0 = (Function0) obj;
                    }
                    if ((i & 2) != 0) {
                        viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                        if (viewModelStoreOwner$iv == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                        viewModel = (DebugSyncViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(DebugSyncViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, scope$iv, (Function0) null);
                        $dirty &= -113;
                    }
                } else {
                    $composer2.skipToGroupEnd();
                    if ((i & 2) != 0) {
                        $dirty &= -113;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(346753559, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.debug.DebugSyncScreen (DebugSyncScreen.kt:30)");
                }
                DebugSyncScreenContent(function0, viewModel, $composer2, (14 & $dirty) | (DebugSyncViewModel.$stable << 3) | (112 & $dirty), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function0<Unit> function1 = function0;
                DebugSyncViewModel debugSyncViewModel = viewModel;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return DebugSyncScreen$lambda$1(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 6;
        $dirty = i2 | i3;
        if (($changed & 48) == 0) {
            int i6 = $dirty;
            if ((i & 2) != 0) {
                i4 = 16;
            } else {
                if (($changed & 64) == 0) {
                    zChangedInstance = $composer2.changed(viewModel);
                } else {
                    zChangedInstance = $composer2.changedInstance(viewModel);
                }
                if (zChangedInstance) {
                    i4 = 32;
                } else {
                    i4 = 16;
                }
            }
            $dirty = i6 | i4;
        }
        if (($dirty & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            $composer2.startDefaults();
            if (($changed & 1) != 0) {
                if ((i & 1) != 0) {
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv2 = DebugSyncScreenKt::DebugSyncScreen$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv2);
                        obj = value$iv2;
                    } else {
                        obj = objRememberedValue;
                    }
                    function0 = (Function0) obj;
                }
                if ((i & 2) != 0) {
                    viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner$iv == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras extras$iv2 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                    Scope scope$iv2 = KoinApplicationKt.currentKoinScope($composer2, 0);
                    viewModel = (DebugSyncViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(DebugSyncViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv2, (Qualifier) null, scope$iv2, (Function0) null);
                    $dirty &= -113;
                }
            } else {
                if ((i & 1) != 0) {
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv3 = DebugSyncScreenKt::DebugSyncScreen$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv3);
                        obj = value$iv3;
                    } else {
                        obj = objRememberedValue;
                    }
                    function0 = (Function0) obj;
                }
                if ((i & 2) != 0) {
                    viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner$iv == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras extras$iv3 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                    Scope scope$iv3 = KoinApplicationKt.currentKoinScope($composer2, 0);
                    viewModel = (DebugSyncViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(DebugSyncViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv3, (Qualifier) null, scope$iv3, (Function0) null);
                    $dirty &= -113;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(346753559, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.debug.DebugSyncScreen (DebugSyncScreen.kt:30)");
            }
            DebugSyncScreenContent(function0, viewModel, $composer2, (14 & $dirty) | (DebugSyncViewModel.$stable << 3) | (112 & $dirty), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function0<Unit> function2 = function0;
            DebugSyncViewModel debugSyncViewModel2 = viewModel;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return DebugSyncScreen$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final Unit DebugSyncScreenContent$lambda$0$0() {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0056  */
    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:27:0x0079  */
    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:53:0x0153  */
    /* JADX WARN: Code duplicated, block: B:56:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:59:0x0209  */
    /* JADX WARN: Code duplicated, block: B:60:0x0215  */
    /* JADX WARN: Code duplicated, block: B:73:0x0367  */
    /* JADX WARN: Code duplicated, block: B:77:0x0391  */
    /* JADX WARN: Code duplicated, block: B:78:0x0395  */
    /* JADX WARN: Code duplicated, block: B:81:0x044f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0453  */
    /* JADX WARN: Code duplicated, block: B:84:0x0457  */
    /* JADX WARN: Code duplicated, block: B:85:0x050c  */
    /* JADX WARN: Code duplicated, block: B:89:0x052c  */
    /* JADX WARN: Code duplicated, block: B:92:0x053c  */
    /* JADX WARN: Code duplicated, block: B:95:0x054d A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1412305368, startOffset = 1397, endOffset = 4257)
    @Composable
    private static void DebugSyncScreenContent(Function0<Unit> function0, DebugSyncViewModel viewModel, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        ViewModelStoreOwner viewModelStoreOwner$iv;
        Object it$iv;
        Object obj;
        State state$delegate;
        Function0 factory$iv$iv$iv;
        ColumnScope $this$DebugSyncScreenContent_u24lambda_u242;
        boolean invalid$iv;
        Object obj2;
        boolean z2;
        boolean z3;
        int i4;
        boolean zChangedInstance;
        Composer $composer2 = $composer.startRestartGroup(1412305368);
        int $dirty = $changed;
        if ((i & 1) == 0) {
            if (($changed & 6) == 0) {
                i2 = $dirty;
                i3 = $composer2.changedInstance(function0) ? 4 : 2;
            }
            if (($changed & 48) == 0) {
                int i5 = $dirty;
                if ((i & 2) != 0) {
                    i4 = 16;
                } else {
                    if (($changed & 64) == 0) {
                        zChangedInstance = $composer2.changed(viewModel);
                    } else {
                        zChangedInstance = $composer2.changedInstance(viewModel);
                    }
                    if (zChangedInstance) {
                        i4 = 32;
                    } else {
                        i4 = 16;
                    }
                }
                $dirty = i5 | i4;
            }
            if (($dirty & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                $composer2.startDefaults();
                if (($changed & 1) != 0 || $composer2.getDefaultsInvalid()) {
                    if ((i & 1) != 0) {
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = DebugSyncScreenKt::DebugSyncScreenContent$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv);
                            obj = value$iv;
                        } else {
                            obj = it$iv;
                        }
                        function0 = (Function0) obj;
                    }
                    if ((i & 2) != 0) {
                        viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                        if (viewModelStoreOwner$iv == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                        viewModel = (DebugSyncViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(DebugSyncViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, scope$iv, (Function0) null);
                        $dirty &= -113;
                    }
                } else {
                    $composer2.skipToGroupEnd();
                    if ((i & 2) != 0) {
                        $dirty &= -113;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1412305368, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.debug.DebugSyncScreenContent (DebugSyncScreen.kt:41)");
                }
                state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
                Modifier modifier$iv = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(24.0f));
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 54);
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
                $this$DebugSyncScreenContent_u24lambda_u242 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("🛠️ Debug — Generar DB", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getHeadlineMedium(), $composer2, 6, 0, 131066);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk("Descarga el catálogo, valida el esquema actual y publica automáticamente las DB prepobladas de cada plataforma.", (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 0, 0, 131066);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
                invalid$iv = ((($dirty & 112) ^ 48) <= 32 && $composer2.changedInstance(viewModel)) || ($dirty & 48) == 32;
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    DebugSyncViewModel debugSyncViewModel = viewModel;
                    Object value$iv2 = () -> {
                        return DebugSyncScreenContent$lambda$2$0$0(r0);
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                Function0 function1 = (Function0) obj2;
                if (DebugSyncScreenContent$lambda$1(state$delegate).isSyncing()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                ButtonKt.Button(function1, (Modifier) null, z2, (Shape) null, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), 0L, 0L, 0L, $composer2, 24576, 14), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-481627726, true, (v1, v2, v3) -> {
                    return DebugSyncScreenContent$lambda$2$1(r11, v1, v2, v3);
                }, $composer2, 54), $composer2, 805306368, 490);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                ButtonColors buttonColors = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceVariant-0d7_KjU(), 0L, 0L, 0L, $composer2, 24576, 14);
                ComposableSingletons$DebugSyncScreenKt composableSingletons$DebugSyncScreenKt = ComposableSingletons$DebugSyncScreenKt.INSTANCE;
                ButtonKt.Button(function0, (Modifier) null, false, (Shape) null, buttonColors, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$DebugSyncScreenKt.lambda$1688509083, $composer2, 805306368 | (14 & $dirty), 494);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
                if (DebugSyncScreenContent$lambda$1(state$delegate).getLog().length() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    $composer2.startReplaceGroup(476418173);
                    String log = DebugSyncScreenContent$lambda$1(state$delegate).getLog();
                    FontFamily monospace = FontFamily.Companion.getMonospace();
                    TextKt.Text-Nvy7gAk(log, KeyboardScrollKt.verticalScrollWithKeyboard(PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU(ColumnScope.weight$default($this$DebugSyncScreenContent_u24lambda_u242, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), MaterialTheme.INSTANCE.getShapes($composer2, 6).getMedium()), Dp.constructor-impl(12.0f)), false, null, false, $composer2, 0, 7), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, monospace, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24576, 0, 261992);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(476984512);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function0<Unit> function2 = function0;
                DebugSyncViewModel debugSyncViewModel2 = viewModel;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return DebugSyncScreenContent$lambda$3(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 6;
        $dirty = i2 | i3;
        if (($changed & 48) == 0) {
            int i6 = $dirty;
            if ((i & 2) != 0) {
                i4 = 16;
            } else {
                if (($changed & 64) == 0) {
                    zChangedInstance = $composer2.changed(viewModel);
                } else {
                    zChangedInstance = $composer2.changedInstance(viewModel);
                }
                if (zChangedInstance) {
                    i4 = 32;
                } else {
                    i4 = 16;
                }
            }
            $dirty = i6 | i4;
        }
        if (($dirty & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            $composer2.startDefaults();
            if (($changed & 1) != 0) {
                if ((i & 1) != 0) {
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv3 = DebugSyncScreenKt::DebugSyncScreenContent$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv3);
                        obj = value$iv3;
                    } else {
                        obj = it$iv;
                    }
                    function0 = (Function0) obj;
                }
                if ((i & 2) != 0) {
                    viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner$iv == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras extras$iv2 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                    Scope scope$iv2 = KoinApplicationKt.currentKoinScope($composer2, 0);
                    viewModel = (DebugSyncViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(DebugSyncViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv2, (Qualifier) null, scope$iv2, (Function0) null);
                    $dirty &= -113;
                }
            } else {
                if ((i & 1) != 0) {
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv4 = DebugSyncScreenKt::DebugSyncScreenContent$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv4);
                        obj = value$iv4;
                    } else {
                        obj = it$iv;
                    }
                    function0 = (Function0) obj;
                }
                if ((i & 2) != 0) {
                    viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner$iv == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras extras$iv3 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                    Scope scope$iv3 = KoinApplicationKt.currentKoinScope($composer2, 0);
                    viewModel = (DebugSyncViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(DebugSyncViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv3, (Qualifier) null, scope$iv3, (Function0) null);
                    $dirty &= -113;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1412305368, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.debug.DebugSyncScreenContent (DebugSyncScreen.kt:41)");
            }
            state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            Modifier modifier$iv2 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(24.0f));
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 54);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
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
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            $this$DebugSyncScreenContent_u24lambda_u242 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("🛠️ Debug — Generar DB", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getHeadlineMedium(), $composer2, 6, 0, 131066);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk("Descarga el catálogo, valida el esquema actual y publica automáticamente las DB prepobladas de cada plataforma.", (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 0, 0, 131066);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
            invalid$iv = ((($dirty & 112) ^ 48) <= 32 && $composer2.changedInstance(viewModel)) || ($dirty & 48) == 32;
            Object it$iv3 = $composer2.rememberedValue();
            if (!invalid$iv) {
                DebugSyncViewModel debugSyncViewModel3 = viewModel;
                Object value$iv5 = () -> {
                    return DebugSyncScreenContent$lambda$2$0$0(r0);
                };
                $composer2.updateRememberedValue(value$iv5);
                obj2 = value$iv5;
            } else {
                DebugSyncViewModel debugSyncViewModel4 = viewModel;
                Object value$iv6 = () -> {
                    return DebugSyncScreenContent$lambda$2$0$0(r0);
                };
                $composer2.updateRememberedValue(value$iv6);
                obj2 = value$iv6;
            }
            Function0 function3 = (Function0) obj2;
            if (DebugSyncScreenContent$lambda$1(state$delegate).isSyncing()) {
                z2 = true;
            } else {
                z2 = false;
            }
            ButtonKt.Button(function3, (Modifier) null, z2, (Shape) null, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), 0L, 0L, 0L, $composer2, 24576, 14), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-481627726, true, (v1, v2, v3) -> {
                return DebugSyncScreenContent$lambda$2$1(r11, v1, v2, v3);
            }, $composer2, 54), $composer2, 805306368, 490);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
            ButtonColors buttonColors2 = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceVariant-0d7_KjU(), 0L, 0L, 0L, $composer2, 24576, 14);
            ComposableSingletons$DebugSyncScreenKt composableSingletons$DebugSyncScreenKt2 = ComposableSingletons$DebugSyncScreenKt.INSTANCE;
            ButtonKt.Button(function0, (Modifier) null, false, (Shape) null, buttonColors2, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$DebugSyncScreenKt.lambda$1688509083, $composer2, 805306368 | (14 & $dirty), 494);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
            if (DebugSyncScreenContent$lambda$1(state$delegate).getLog().length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                $composer2.startReplaceGroup(476418173);
                String log2 = DebugSyncScreenContent$lambda$1(state$delegate).getLog();
                FontFamily monospace2 = FontFamily.Companion.getMonospace();
                TextKt.Text-Nvy7gAk(log2, KeyboardScrollKt.verticalScrollWithKeyboard(PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU(ColumnScope.weight$default($this$DebugSyncScreenContent_u24lambda_u242, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), MaterialTheme.INSTANCE.getShapes($composer2, 6).getMedium()), Dp.constructor-impl(12.0f)), false, null, false, $composer2, 0, 7), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, monospace2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24576, 0, 261992);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(476984512);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function0<Unit> function4 = function0;
            DebugSyncViewModel debugSyncViewModel5 = viewModel;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return DebugSyncScreenContent$lambda$3(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final DebugSyncState DebugSyncScreenContent$lambda$1(State<DebugSyncState> state) {
        return (DebugSyncState) state.getValue();
    }

    private static final Unit DebugSyncScreenContent$lambda$2$0$0(DebugSyncViewModel $viewModel) {
        $viewModel.startSync();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -481627726, startOffset = 2748, endOffset = 3218)
    @Composable
    private static final Unit DebugSyncScreenContent$lambda$2$1(State $state$delegate, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-481627726, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.debug.DebugSyncScreenContent.<anonymous>.<anonymous> (DebugSyncScreen.kt:78)");
            }
            if (DebugSyncScreenContent$lambda$1($state$delegate).isSyncing()) {
                $composer.startReplaceGroup(1314209572);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnPrimary-0d7_KjU(), Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer, 390, 56);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1314419504);
                $composer.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk(DebugSyncScreenContent$lambda$1($state$delegate).isSyncing() ? "  Generando..." : "▶ Generar y publicar DB", PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 48, 0, 262140);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
