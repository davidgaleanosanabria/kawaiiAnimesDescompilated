/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlinx.coroutines.CoroutineScope
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.scope.Scope
 */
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
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a<\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005\u00a2\u0006\u0002\b\u0006H\u0007b\u0002\b\u0006b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u0007\u001aH\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005\u00a2\u0006\u0002\b\u0006H\u0001b\u0002\b\u0006b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u000f\u00a8\u0006\u0010"}, d2={"CatalogStartupGate", "", "enabled", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[0[0]]", "CatalogStartupGateContent", "state", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState;", "onRetry", "(Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nCatalogStartupGate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CatalogStartupGate.kt\ncom/darkdeveloper/kawaiianimes/ui/components/CatalogStartupGateKt\n+ 2 Inject.kt\norg/koin/compose/InjectKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,34:1\n90#2:35\n88#2,4:36\n92#2:43\n1128#3,3:40\n1131#3,3:44\n1047#3,6:47\n1047#3,6:53\n*S KotlinDebug\n*F\n+ 1 CatalogStartupGate.kt\ncom/darkdeveloper/kawaiianimes/ui/components/CatalogStartupGateKt\n*L\n12#1:35\n12#1:36,4\n12#1:43\n12#1:40,3\n12#1:44,3\n13#1:47,6\n19#1:53,6\n*E\n"})
public final class CatalogStartupGateKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[0[0]]")
    @FunctionKeyMeta(key=1841665887, startOffset=427, endOffset=1042)
    public static final void CatalogStartupGate(boolean enabled, Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty;
        block22: {
            int n2;
            int n3;
            block21: {
                block20: {
                    Intrinsics.checkNotNullParameter(content, (String)"content");
                    $composer = $composer.startRestartGroup(1841665887);
                    $dirty = $changed;
                    if ((n & 1) == 0) break block20;
                    n3 = $dirty;
                    n2 = 6;
                    break block21;
                }
                if (($changed & 6) != 0) break block22;
                n3 = $dirty;
                n2 = $composer.changed(enabled) ? 4 : 2;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(content) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Function2 function2;
            Function2 function22;
            Function2 value$iv;
            Function2 $this$cache$iv;
            Object coordinator;
            Object object;
            Object $this$cache$iv$iv;
            Composer composer;
            if ((n & 1) != 0) {
                enabled = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1841665887, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.CatalogStartupGate (CatalogStartupGate.kt:10)");
            }
            if (enabled) {
                Object object2;
                Object value$iv$iv;
                $composer.startReplaceGroup(314395270);
                Composer $composer$iv = $composer;
                Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
                composer = $composer$iv;
                boolean invalid$iv$iv = $composer$iv.changed(null) | $composer$iv.changed((Object)scope$iv);
                Object it$iv$iv = $this$cache$iv$iv.rememberedValue();
                if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                    value$iv$iv = Scope.get$default((Scope)scope$iv, (KClass)Reflection.getOrCreateKotlinClass(CatalogStartupCoordinator.class), null, null, (int)4, null);
                    $this$cache$iv$iv.updateRememberedValue(value$iv$iv);
                    object2 = value$iv$iv;
                } else {
                    object2 = value$iv$iv;
                }
                value$iv$iv = object2;
                value$iv$iv = object2;
                $this$cache$iv$iv = (CatalogStartupCoordinator)object2;
                $composer.endReplaceGroup();
                object = $this$cache$iv$iv;
            } else {
                $composer.startReplaceGroup(1156362334);
                $composer.endReplaceGroup();
                object = null;
            }
            Object object3 = coordinator = object;
            $this$cache$iv$iv = $composer;
            boolean invalid$iv = $composer.changedInstance(coordinator);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                object3 = invalid$iv = object3;
                value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(coordinator, null){
                    private int label;
                    private /* synthetic */ CatalogStartupCoordinator $coordinator;
                    {
                        void var2_2;
                        void var1_1;
                        this.$coordinator = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        block0: {
                            void var1_1;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)var1_1);
                            CatalogStartupCoordinator catalogStartupCoordinator = this.$coordinator;
                            if (catalogStartupCoordinator == null) break block0;
                            catalogStartupCoordinator.start();
                        }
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
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function22 = value$iv;
            } else {
                function22 = value$iv;
            }
            $this$cache$iv = function22;
            EffectsKt.LaunchedEffect(object3, (Function2)$this$cache$iv, (Composer)$composer, (int)CatalogStartupCoordinator.$stable);
            Object object4 = coordinator;
            if (object4 == null || (object4 = object4.getState()) == null || (object4 = (CatalogStartupState)object4.getValue()) == null) {
                object4 = CatalogStartupState.Preparing.INSTANCE;
            }
            $this$cache$iv = $composer;
            invalid$iv = $composer.changedInstance(coordinator);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object object5;
                object4 = object5 = object4;
                value$iv = () -> CatalogStartupGateKt.CatalogStartupGate$lambda$1$0((CatalogStartupCoordinator)coordinator);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function2 = value$iv;
            } else {
                void var9_14;
                function2 = var9_14;
            }
            composer = (Function0)function2;
            CatalogStartupGateKt.CatalogStartupGateContent((CatalogStartupState)object4, (Function0<Unit>)composer, content, $composer, 0x380 & $dirty << 3);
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CatalogStartupGateKt.CatalogStartupGate$lambda$2(bl, (Function2)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[0[0]]")
    @FunctionKeyMeta(key=-1651520721, startOffset=1095, endOffset=1307)
    private static void CatalogStartupGateContent(CatalogStartupState state2, Function0<Unit> onRetry, Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed) {
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)state2, (String)"state");
        Intrinsics.checkNotNullParameter(onRetry, (String)"onRetry");
        Intrinsics.checkNotNullParameter(content, (String)"content");
        $composer = $composer.startRestartGroup(-1651520721);
        int $dirty = $changed;
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(content) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x81) != 128, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1651520721, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.CatalogStartupGateContent (CatalogStartupGate.kt:29)");
            }
            content.invoke((Object)$composer, (Object)(0xE & $dirty >> 6));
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
            CatalogStartupState catalogStartupState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CatalogStartupGateKt.CatalogStartupGateContent$lambda$0(catalogStartupState, (Function0)var1_1, (Function2)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final Unit CatalogStartupGate$lambda$1$0(CatalogStartupCoordinator $coordinator) {
        block0: {
            CatalogStartupCoordinator catalogStartupCoordinator = $coordinator;
            if (catalogStartupCoordinator == null) break block0;
            catalogStartupCoordinator.retry();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CatalogStartupGate$lambda$2(boolean $enabled, Function2 $content, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CatalogStartupGateKt.CatalogStartupGate($enabled, (Function2<? super Composer, ? super Integer, Unit>)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CatalogStartupGateContent$lambda$0(CatalogStartupState $state, Function0 $onRetry, Function2 $content, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CatalogStartupGateKt.CatalogStartupGateContent($state, (Function0<Unit>)var1_1, (Function2<? super Composer, ? super Integer, Unit>)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }
}

