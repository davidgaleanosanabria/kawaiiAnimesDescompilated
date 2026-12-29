package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.darkdeveloper.kawaiianimes.data.security.CatalogStartupCoordinator;
import com.darkdeveloper.kawaiianimes.data.security.CatalogStartupState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: CatalogStartupGate.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/CatalogStartupGateKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a<\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0007b\u0002\b\u0006b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0007\u001aH\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0001b\u0002\b\u0006b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"CatalogStartupGate", "", "enabled", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[0[0]]", "CatalogStartupGateContent", "state", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState;", "onRetry", "(Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nCatalogStartupGate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CatalogStartupGate.kt\ncom/darkdeveloper/kawaiianimes/ui/components/CatalogStartupGateKt\n+ 2 Inject.kt\norg/koin/compose/InjectKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,34:1\n90#2:35\n88#2,4:36\n92#2:43\n1128#3,3:40\n1131#3,3:44\n1047#3,6:47\n1047#3,6:53\n*S KotlinDebug\n*F\n+ 1 CatalogStartupGate.kt\ncom/darkdeveloper/kawaiianimes/ui/components/CatalogStartupGateKt\n*L\n12#1:35\n12#1:36,4\n12#1:43\n12#1:40,3\n12#1:44,3\n13#1:47,6\n19#1:53,6\n*E\n"})
public final class CatalogStartupGateKt {
    private static final Unit CatalogStartupGate$lambda$2(boolean $enabled, Function2 $content, int $$changed, int $$default, Composer $composer, int $force) {
        CatalogStartupGate($enabled, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit CatalogStartupGateContent$lambda$0(CatalogStartupState $state, Function0 $onRetry, Function2 $content, int $$changed, Composer $composer, int $force) {
        CatalogStartupGateContent($state, $onRetry, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x0091  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:40:0x010a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0142  */
    /* JADX WARN: Code duplicated, block: B:49:0x0179  */
    /* JADX WARN: Code duplicated, block: B:51:0x0180  */
    /* JADX WARN: Code duplicated, block: B:54:0x018d  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:67:0x0203  */
    /* JADX WARN: Code duplicated, block: B:70:0x0214 A[RETURN] */
    @FunctionKeyMeta(key = 1841665887, startOffset = 427, endOffset = 1042)
    @Composable
    @ComposableInferredTarget(scheme = "[0[0]]")
    public static final void CatalogStartupGate(boolean enabled, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        CatalogStartupCoordinator catalogStartupCoordinator;
        CatalogStartupCoordinator coordinator;
        boolean invalid$iv;
        Object obj;
        CatalogStartupState.Preparing preparing;
        boolean invalid$iv2;
        Object obj2;
        StateFlow<CatalogStartupState> state;
        Scope scope$iv;
        boolean invalid$iv$iv;
        Object obj3;
        int i4;
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer2 = $composer.startRestartGroup(1841665887);
        int $dirty = $changed;
        if ((i & 1) == 0) {
            if (($changed & 6) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(enabled) ? 4 : 2;
            }
            if (($changed & 48) == 0) {
                int i5 = $dirty;
                if ($composer2.changedInstance(function2)) {
                    i4 = 32;
                } else {
                    i4 = 16;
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
                if ((i & 1) != 0) {
                    enabled = true;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1841665887, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.CatalogStartupGate (CatalogStartupGate.kt:10)");
                }
                if (enabled) {
                    $composer2.startReplaceGroup(314395270);
                    scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                    invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
                    Object it$iv$iv = $composer2.rememberedValue();
                    if (!invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                        Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(CatalogStartupCoordinator.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                        $composer2.updateRememberedValue(value$iv$iv);
                        obj3 = value$iv$iv;
                    } else {
                        obj3 = it$iv$iv;
                    }
                    $composer2.endReplaceGroup();
                    catalogStartupCoordinator = (CatalogStartupCoordinator) obj3;
                } else {
                    $composer2.startReplaceGroup(1156362334);
                    $composer2.endReplaceGroup();
                    catalogStartupCoordinator = null;
                }
                coordinator = catalogStartupCoordinator;
                invalid$iv = $composer2.changedInstance(coordinator);
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    CatalogStartupCoordinator catalogStartupCoordinator2 = catalogStartupCoordinator;
                    Object value$iv = (Function2) new CatalogStartupGateKt$CatalogStartupGate$1$1(coordinator, null);
                    catalogStartupCoordinator = catalogStartupCoordinator2;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                EffectsKt.LaunchedEffect(catalogStartupCoordinator, (Function2) obj, $composer2, CatalogStartupCoordinator.$stable);
                if (coordinator != null) {
                    state = coordinator.getState();
                    if (state != null) {
                        preparing = (CatalogStartupState) state.getValue();
                        if (preparing == null) {
                            preparing = CatalogStartupState.Preparing.INSTANCE;
                        }
                    } else {
                        preparing = CatalogStartupState.Preparing.INSTANCE;
                    }
                } else {
                    preparing = CatalogStartupState.Preparing.INSTANCE;
                }
                invalid$iv2 = $composer2.changedInstance(coordinator);
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    CatalogStartupState catalogStartupState = preparing;
                    Object value$iv2 = () -> {
                        return CatalogStartupGate$lambda$1$0(r0);
                    };
                    preparing = catalogStartupState;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                CatalogStartupGateContent(preparing, (Function0) obj2, function2, $composer2, 896 & ($dirty << 3));
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z2 = enabled;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return CatalogStartupGate$lambda$2(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 6;
        $dirty = i2 | i3;
        if (($changed & 48) == 0) {
            int i6 = $dirty;
            if ($composer2.changedInstance(function2)) {
                i4 = 32;
            } else {
                i4 = 16;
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
            if ((i & 1) != 0) {
                enabled = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1841665887, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.CatalogStartupGate (CatalogStartupGate.kt:10)");
            }
            if (enabled) {
                $composer2.startReplaceGroup(314395270);
                scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
                Object it$iv$iv2 = $composer2.rememberedValue();
                if (!invalid$iv$iv) {
                    Object value$iv$iv2 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(CatalogStartupCoordinator.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv2);
                    obj3 = value$iv$iv2;
                } else {
                    Object value$iv$iv3 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(CatalogStartupCoordinator.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv3);
                    obj3 = value$iv$iv3;
                }
                $composer2.endReplaceGroup();
                catalogStartupCoordinator = (CatalogStartupCoordinator) obj3;
            } else {
                $composer2.startReplaceGroup(1156362334);
                $composer2.endReplaceGroup();
                catalogStartupCoordinator = null;
            }
            coordinator = catalogStartupCoordinator;
            invalid$iv = $composer2.changedInstance(coordinator);
            Object it$iv3 = $composer2.rememberedValue();
            if (!invalid$iv) {
                CatalogStartupCoordinator catalogStartupCoordinator3 = catalogStartupCoordinator;
                Object value$iv3 = (Function2) new CatalogStartupGateKt$CatalogStartupGate$1$1(coordinator, null);
                catalogStartupCoordinator = catalogStartupCoordinator3;
                $composer2.updateRememberedValue(value$iv3);
                obj = value$iv3;
            } else {
                CatalogStartupCoordinator catalogStartupCoordinator4 = catalogStartupCoordinator;
                Object value$iv4 = (Function2) new CatalogStartupGateKt$CatalogStartupGate$1$1(coordinator, null);
                catalogStartupCoordinator = catalogStartupCoordinator4;
                $composer2.updateRememberedValue(value$iv4);
                obj = value$iv4;
            }
            EffectsKt.LaunchedEffect(catalogStartupCoordinator, (Function2) obj, $composer2, CatalogStartupCoordinator.$stable);
            if (coordinator != null) {
                state = coordinator.getState();
                if (state != null) {
                    preparing = (CatalogStartupState) state.getValue();
                    if (preparing == null) {
                        preparing = CatalogStartupState.Preparing.INSTANCE;
                    }
                } else {
                    preparing = CatalogStartupState.Preparing.INSTANCE;
                }
            } else {
                preparing = CatalogStartupState.Preparing.INSTANCE;
            }
            invalid$iv2 = $composer2.changedInstance(coordinator);
            Object it$iv4 = $composer2.rememberedValue();
            if (!invalid$iv2) {
                CatalogStartupState catalogStartupState2 = preparing;
                Object value$iv5 = () -> {
                    return CatalogStartupGate$lambda$1$0(r0);
                };
                preparing = catalogStartupState2;
                $composer2.updateRememberedValue(value$iv5);
                obj2 = value$iv5;
            } else {
                CatalogStartupState catalogStartupState3 = preparing;
                Object value$iv6 = () -> {
                    return CatalogStartupGate$lambda$1$0(r0);
                };
                preparing = catalogStartupState3;
                $composer2.updateRememberedValue(value$iv6);
                obj2 = value$iv6;
            }
            CatalogStartupGateContent(preparing, (Function0) obj2, function2, $composer2, 896 & ($dirty << 3));
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z3 = enabled;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return CatalogStartupGate$lambda$2(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final Unit CatalogStartupGate$lambda$1$0(CatalogStartupCoordinator $coordinator) {
        if ($coordinator != null) {
            $coordinator.retry();
        }
        return Unit.INSTANCE;
    }

    @FunctionKeyMeta(key = -1651520721, startOffset = 1095, endOffset = 1307)
    @Composable
    @ComposableInferredTarget(scheme = "[0[0]]")
    private static void CatalogStartupGateContent(CatalogStartupState state, Function0<Unit> function0, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(function0, "onRetry");
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer2 = $composer.startRestartGroup(-1651520721);
        int $dirty = $changed;
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 129) != 128, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1651520721, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.CatalogStartupGateContent (CatalogStartupGate.kt:29)");
            }
            function2.invoke($composer2, Integer.valueOf(14 & ($dirty >> 6)));
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return CatalogStartupGateContent$lambda$0(r1, r2, r3, r4, v4, v5);
            });
        }
    }
}
