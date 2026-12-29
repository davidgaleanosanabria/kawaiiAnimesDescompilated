package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.navigation3.runtime.EntryProviderScope;
import androidx.navigation3.runtime.NavEntryKt;
import androidx.navigation3.runtime.NavKey;
import androidx.navigation3.ui.NavDisplay;
import com.darkdeveloper.kawaiianimes.data.ads.AdManager;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerSessionPreferences;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.instance.InstanceFactory;
import org.koin.core.instance.ScopedInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.qualifier.TypeQualifier;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;
import org.koin.dsl.ScopeDSL;

/* JADX INFO: compiled from: AppNavigationGraph.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u001a\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0003b\u0002\b\f¢\u0006\u0002\u0010\u000b\u001a\u0014\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014H\u0002\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0004\"\u0017\u0010\r\u001a\u00020\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"LocalAppReady", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "getLocalAppReady", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalStartSplashAnimation", "getLocalStartSplashAnimation", "PlayerResetSingletonsOnDispose", "", "navigator", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator;", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "appNavigationModule", "Lorg/koin/core/module/Module;", "getAppNavigationModule$annotations", "()V", "getAppNavigationModule", "()Lorg/koin/core/module/Module;", "bottomSheetMetadata", "", "", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nAppNavigationGraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppNavigationGraph.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt\n+ 2 Inject.kt\norg/koin/compose/InjectKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 5 Module.kt\norg/koin/core/module/Module\n+ 6 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt\n+ 7 Qualifier.kt\norg/koin/core/qualifier/QualifierKt\n+ 8 Module.kt\norg/koin/core/module/ModuleKt\n+ 9 BeanDefinition.kt\norg/koin/core/definition/BeanDefinitionKt\n*L\n1#1,360:1\n90#2:361\n88#2,4:362\n92#2:369\n90#2:373\n88#2,4:374\n92#2:381\n1128#3,3:366\n1131#3,3:370\n1128#3,3:378\n1131#3,3:382\n1047#3,6:385\n237#4,5:391\n94#5,2:396\n96#5,2:828\n58#6,5:398\n67#6:404\n68#6,2:421\n62#6:423\n67#6:425\n68#6,2:442\n58#6,5:444\n67#6:450\n68#6,2:467\n58#6,5:469\n67#6:475\n68#6,2:492\n58#6,5:494\n67#6:500\n68#6,2:517\n58#6,5:519\n67#6:525\n68#6,2:542\n58#6,5:544\n67#6:550\n68#6,2:567\n58#6,5:569\n67#6:575\n68#6,2:592\n58#6,5:594\n67#6:600\n68#6,2:617\n62#6:619\n67#6:621\n68#6,2:638\n62#6:640\n67#6:642\n68#6,2:659\n62#6:661\n67#6:663\n68#6,2:680\n62#6:682\n67#6:684\n68#6,2:701\n58#6,5:703\n67#6:709\n68#6,2:726\n58#6,5:728\n67#6:734\n68#6,2:751\n58#6,5:753\n67#6:759\n68#6,2:776\n58#6,5:778\n67#6:784\n68#6,2:801\n58#6,5:803\n67#6:809\n68#6,2:826\n42#7:403\n42#7:424\n42#7:449\n42#7:474\n42#7:499\n42#7:524\n42#7:549\n42#7:574\n42#7:599\n42#7:620\n42#7:641\n42#7:662\n42#7:683\n42#7:708\n42#7:733\n42#7:758\n42#7:783\n42#7:808\n239#8:405\n240#8:420\n239#8:426\n240#8:441\n239#8:451\n240#8:466\n239#8:476\n240#8:491\n239#8:501\n240#8:516\n239#8:526\n240#8:541\n239#8:551\n240#8:566\n239#8:576\n240#8:591\n239#8:601\n240#8:616\n239#8:622\n240#8:637\n239#8:643\n240#8:658\n239#8:664\n240#8:679\n239#8:685\n240#8:700\n239#8:710\n240#8:725\n239#8:735\n240#8:750\n239#8:760\n240#8:775\n239#8:785\n240#8:800\n239#8:810\n240#8:825\n150#9,14:406\n150#9,14:427\n150#9,14:452\n150#9,14:477\n150#9,14:502\n150#9,14:527\n150#9,14:552\n150#9,14:577\n150#9,14:602\n150#9,14:623\n150#9,14:644\n150#9,14:665\n150#9,14:686\n150#9,14:711\n150#9,14:736\n150#9,14:761\n150#9,14:786\n150#9,14:811\n*S KotlinDebug\n*F\n+ 1 AppNavigationGraph.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt\n*L\n81#1:361\n81#1:362,4\n81#1:369\n82#1:373\n82#1:374,4\n82#1:381\n81#1:366,3\n81#1:370,3\n82#1:378,3\n82#1:382,3\n83#1:385,6\n84#1:391,5\n102#1:396,2\n102#1:828,2\n103#1:398,5\n103#1:404\n103#1:421,2\n120#1:423\n120#1:425\n120#1:442,2\n128#1:444,5\n128#1:450\n128#1:467,2\n135#1:469,5\n135#1:475\n135#1:492,2\n140#1:494,5\n140#1:500\n140#1:517,2\n155#1:519,5\n155#1:525\n155#1:542,2\n164#1:544,5\n164#1:550\n164#1:567,2\n172#1:569,5\n172#1:575\n172#1:592,2\n185#1:594,5\n185#1:600\n185#1:617,2\n211#1:619\n211#1:621\n211#1:638,2\n234#1:640\n234#1:642\n234#1:659,2\n245#1:661\n245#1:663\n245#1:680,2\n255#1:682\n255#1:684\n255#1:701,2\n263#1:703,5\n263#1:709\n263#1:726,2\n274#1:728,5\n274#1:734\n274#1:751,2\n286#1:753,5\n286#1:759\n286#1:776,2\n295#1:778,5\n295#1:784\n295#1:801,2\n307#1:803,5\n307#1:809\n307#1:826,2\n103#1:403\n120#1:424\n128#1:449\n135#1:474\n140#1:499\n155#1:524\n164#1:549\n172#1:574\n185#1:599\n211#1:620\n234#1:641\n245#1:662\n255#1:683\n263#1:708\n274#1:733\n286#1:758\n295#1:783\n307#1:808\n103#1:405\n103#1:420\n120#1:426\n120#1:441\n128#1:451\n128#1:466\n135#1:476\n135#1:491\n140#1:501\n140#1:516\n155#1:526\n155#1:541\n164#1:551\n164#1:566\n172#1:576\n172#1:591\n185#1:601\n185#1:616\n211#1:622\n211#1:637\n234#1:643\n234#1:658\n245#1:664\n245#1:679\n255#1:685\n255#1:700\n263#1:710\n263#1:725\n274#1:735\n274#1:750\n286#1:760\n286#1:775\n295#1:785\n295#1:800\n307#1:810\n307#1:825\n103#1:406,14\n120#1:427,14\n128#1:452,14\n135#1:477,14\n140#1:502,14\n155#1:527,14\n164#1:552,14\n172#1:577,14\n185#1:602,14\n211#1:623,14\n234#1:644,14\n245#1:665,14\n255#1:686,14\n263#1:711,14\n274#1:736,14\n286#1:761,14\n295#1:786,14\n307#1:811,14\n*E\n"})
public final class AppNavigationGraphKt {
    private static final ProvidableCompositionLocal<Boolean> LocalAppReady = CompositionLocalKt.compositionLocalOf$default((SnapshotMutationPolicy) null, AppNavigationGraphKt::LocalAppReady$lambda$0, 1, (Object) null);
    private static final ProvidableCompositionLocal<Boolean> LocalStartSplashAnimation = CompositionLocalKt.compositionLocalOf$default((SnapshotMutationPolicy) null, AppNavigationGraphKt::LocalStartSplashAnimation$lambda$0, 1, (Object) null);
    private static final Module appNavigationModule = ModuleDSLKt.module$default(false, AppNavigationGraphKt::appNavigationModule$lambda$0, 1, (Object) null);

    private static /* synthetic */ void getAppNavigationModule$annotations() {
    }

    private static final Unit PlayerResetSingletonsOnDispose$lambda$1(AppNavigator $navigator, int $$changed, Composer $composer, int $force) {
        PlayerResetSingletonsOnDispose($navigator, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalAppReady() {
        return LocalAppReady;
    }

    private static final boolean LocalAppReady$lambda$0() {
        return true;
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalStartSplashAnimation() {
        return LocalStartSplashAnimation;
    }

    private static final boolean LocalStartSplashAnimation$lambda$0() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @FunctionKeyMeta(key = 1175195981, startOffset = 4421, endOffset = 4949)
    @Composable
    public static final void PlayerResetSingletonsOnDispose(AppNavigator navigator, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Composer $composer2 = $composer.startRestartGroup(1175195981);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(navigator) : $composer2.changedInstance(navigator) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1175195981, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.PlayerResetSingletonsOnDispose (AppNavigationGraph.kt:79)");
            }
            Scope scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
            boolean invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
            Object it$iv$iv = $composer2.rememberedValue();
            if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(AdManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv);
                obj = value$iv$iv;
            } else {
                obj = it$iv$iv;
            }
            AdManager adManager = (AdManager) obj;
            Scope scope$iv2 = KoinApplicationKt.currentKoinScope($composer2, 0);
            boolean invalid$iv$iv2 = $composer2.changed((Object) null) | $composer2.changed(scope$iv2);
            Object it$iv$iv2 = $composer2.rememberedValue();
            if (invalid$iv$iv2 || it$iv$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv$iv2 = Scope.get$default(scope$iv2, Reflection.getOrCreateKotlinClass(PlatformPlayer.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv2);
                obj2 = value$iv$iv2;
            } else {
                obj2 = it$iv$iv2;
            }
            PlatformPlayer platformPlayer = (PlatformPlayer) obj2;
            Unit unit = Unit.INSTANCE;
            boolean invalid$iv = (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(navigator))) | $composer2.changedInstance(adManager) | $composer2.changedInstance(platformPlayer);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v3) -> {
                    return PlayerResetSingletonsOnDispose$lambda$0$0(r0, r1, r2, v3);
                };
                unit = unit;
                $composer2.updateRememberedValue(value$iv);
                obj3 = value$iv;
            } else {
                obj3 = it$iv;
            }
            EffectsKt.DisposableEffect(unit, (Function1) obj3, $composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return PlayerResetSingletonsOnDispose$lambda$1(r1, r2, v2, v3);
            });
        }
    }

    public static final Module getAppNavigationModule() {
        return appNavigationModule;
    }

    private static final Unit appNavigationModule$lambda$0(Module $this$module) {
        Intrinsics.checkNotNullParameter($this$module, "$this$module");
        Qualifier typeQualifier = new TypeQualifier(Reflection.getOrCreateKotlinClass(AppNavigationScope.class));
        ScopeDSL $this$navigation_u24default$iv = new ScopeDSL(typeQualifier, $this$module);
        ComposableSingletons$AppNavigationGraphKt composableSingletons$AppNavigationGraphKt = ComposableSingletons$AppNavigationGraphKt.INSTANCE;
        final Function4<Scope, SplashKey, Composer, Integer, Unit> function4 = ComposableSingletons$AppNavigationGraphKt.lambda$569744195;
        final Map metadata$iv = MapsKt.emptyMap();
        Qualifier qualifier$iv$iv = new TypeQualifier(Reflection.getOrCreateKotlinClass(SplashKey.class));
        Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>> function2 = new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$1

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: ModuleExt.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$1$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
            @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n+ 2 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope\n*L\n1#1,112:1\n134#2,7:113\n*S KotlinDebug\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n*L\n65#1:113,7\n*E\n"})
            public static final class AnonymousClass1 implements Function1<EntryProviderScope<Object>, Unit> {
                private /* synthetic */ Map $metadata;
                private /* synthetic */ Function4 $definition;
                private /* synthetic */ Scope $scope;

                public AnonymousClass1(Map $metadata, Function4 $definition, Scope $scope) {
                    this.$metadata = $metadata;
                    this.$definition = $definition;
                    this.$scope = $scope;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModuleExt.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$1$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1$1\n*L\n1#1,65:1\n*E\n"})
                public static final class C00341 implements Function3<SplashKey, Composer, Integer, Unit> {
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;

                    public C00341(Function4 $definition, Scope $scope) {
                        this.$definition = $definition;
                        this.$scope = $scope;
                    }

                    @FunctionKeyMeta(key = -557655062, startOffset = 2567, endOffset = 2596)
                    @Composable
                    private void invoke(SplashKey splashKey, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(splashKey, "t");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= ($changed & 8) == 0 ? $composer.changed(splashKey) : $composer.changedInstance(splashKey) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-557655062, $dirty, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                        }
                        this.$definition.invoke(this.$scope, splashKey, $composer, Integer.valueOf(112 & ($dirty << 3)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        Intrinsics.checkNotNullParameter(p1, "t");
                        int i = iIntValue;
                        if ((iIntValue & 6) == 0) {
                            i |= (iIntValue & 8) == 0 ? composer.changed(p1) : composer.changedInstance(p1) ? 4 : 2;
                        }
                        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557655062, i, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                            }
                            this.$definition.invoke(this.$scope, p1, composer, Integer.valueOf(112 & (i << 3)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }

                private void invoke(EntryProviderScope<Object> entryProviderScope) {
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map metadata$iv = this.$metadata;
                    Function3 content$iv = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00341(this.$definition, this.$scope));
                    Function1 clazzContentKey$iv = AnonymousClass2.INSTANCE;
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(SplashKey.class), clazzContentKey$iv, metadata$iv, content$iv);
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$1$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EntryProvider.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$1$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope$entry$1\n*L\n1#1,194:1\n*E\n"})
                public static final class AnonymousClass2 implements Function1<SplashKey, Object> {
                    public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                    public final Object invoke(SplashKey splashKey) {
                        return NavEntryKt.defaultContentKey(splashKey);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    EntryProviderScope entryProviderScope = (EntryProviderScope) p1;
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map map = this.$metadata;
                    Function3 function3ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00341(this.$definition, this.$scope));
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(SplashKey.class), AnonymousClass2.INSTANCE, map, function3ComposableLambdaInstance);
                    return Unit.INSTANCE;
                }
            }

            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AnonymousClass1(metadata$iv, function4, $this$_scopedInstanceFactory);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AnonymousClass1(metadata$iv, function4, scope);
            }
        };
        Qualifier scopeQualifier$iv$iv = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind$iv$iv$iv = Kind.Scoped;
        List secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv, function2, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory scopedInstanceFactory = new ScopedInstanceFactory(def$iv$iv, false, 2, (DefaultConstructorMarker) null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType(scopedInstanceFactory);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), scopedInstanceFactory);
        final Map metadata$iv2 = NavDisplay.INSTANCE.transitionSpec(AppNavigationGraphKt::appNavigationModule$lambda$0$0$0);
        ComposableSingletons$AppNavigationGraphKt composableSingletons$AppNavigationGraphKt2 = ComposableSingletons$AppNavigationGraphKt.INSTANCE;
        final Function4<Scope, HomeKey, Composer, Integer, Unit> function5 = ComposableSingletons$AppNavigationGraphKt.lambda$215675956;
        Qualifier qualifier$iv$iv2 = new TypeQualifier(Reflection.getOrCreateKotlinClass(HomeKey.class));
        Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>> function3 = new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$1

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: ModuleExt.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$1$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
            @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n+ 2 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope\n*L\n1#1,112:1\n134#2,7:113\n*S KotlinDebug\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n*L\n65#1:113,7\n*E\n"})
            public static final class AnonymousClass1 implements Function1<EntryProviderScope<Object>, Unit> {
                private /* synthetic */ Map $metadata;
                private /* synthetic */ Function4 $definition;
                private /* synthetic */ Scope $scope;

                public AnonymousClass1(Map $metadata, Function4 $definition, Scope $scope) {
                    this.$metadata = $metadata;
                    this.$definition = $definition;
                    this.$scope = $scope;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModuleExt.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$1$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1$1\n*L\n1#1,65:1\n*E\n"})
                public static final class C00291 implements Function3<HomeKey, Composer, Integer, Unit> {
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;

                    public C00291(Function4 $definition, Scope $scope) {
                        this.$definition = $definition;
                        this.$scope = $scope;
                    }

                    @FunctionKeyMeta(key = -557655062, startOffset = 2567, endOffset = 2596)
                    @Composable
                    private void invoke(HomeKey homeKey, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(homeKey, "t");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= ($changed & 8) == 0 ? $composer.changed(homeKey) : $composer.changedInstance(homeKey) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-557655062, $dirty, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                        }
                        this.$definition.invoke(this.$scope, homeKey, $composer, Integer.valueOf(112 & ($dirty << 3)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        Intrinsics.checkNotNullParameter(p1, "t");
                        int i = iIntValue;
                        if ((iIntValue & 6) == 0) {
                            i |= (iIntValue & 8) == 0 ? composer.changed(p1) : composer.changedInstance(p1) ? 4 : 2;
                        }
                        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557655062, i, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                            }
                            this.$definition.invoke(this.$scope, p1, composer, Integer.valueOf(112 & (i << 3)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }

                private void invoke(EntryProviderScope<Object> entryProviderScope) {
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map metadata$iv = this.$metadata;
                    Function3 content$iv = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00291(this.$definition, this.$scope));
                    Function1 clazzContentKey$iv = AnonymousClass2.INSTANCE;
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(HomeKey.class), clazzContentKey$iv, metadata$iv, content$iv);
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$1$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EntryProvider.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$1$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope$entry$1\n*L\n1#1,194:1\n*E\n"})
                public static final class AnonymousClass2 implements Function1<HomeKey, Object> {
                    public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                    public final Object invoke(HomeKey homeKey) {
                        return NavEntryKt.defaultContentKey(homeKey);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    EntryProviderScope entryProviderScope = (EntryProviderScope) p1;
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map map = this.$metadata;
                    Function3 function3ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00291(this.$definition, this.$scope));
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(HomeKey.class), AnonymousClass2.INSTANCE, map, function3ComposableLambdaInstance);
                    return Unit.INSTANCE;
                }
            }

            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AnonymousClass1(metadata$iv2, function5, $this$_scopedInstanceFactory);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AnonymousClass1(metadata$iv2, function5, scope);
            }
        };
        Qualifier scopeQualifier$iv$iv2 = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind$iv$iv$iv2 = Kind.Scoped;
        List secondaryTypes$iv$iv$iv2 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv2 = new BeanDefinition(scopeQualifier$iv$iv2, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv2, function3, kind$iv$iv$iv2, secondaryTypes$iv$iv$iv2, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory scopedInstanceFactory2 = new ScopedInstanceFactory(def$iv$iv2, false, 2, (DefaultConstructorMarker) null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType(scopedInstanceFactory2);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), scopedInstanceFactory2);
        ComposableSingletons$AppNavigationGraphKt composableSingletons$AppNavigationGraphKt3 = ComposableSingletons$AppNavigationGraphKt.INSTANCE;
        final Function4<Scope, AnimeDetailKey, Composer, Integer, Unit> function6 = ComposableSingletons$AppNavigationGraphKt.f50lambda$1441444329;
        final Map metadata$iv3 = MapsKt.emptyMap();
        Qualifier qualifier$iv$iv3 = new TypeQualifier(Reflection.getOrCreateKotlinClass(AnimeDetailKey.class));
        Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>> function7 = new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$2

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: ModuleExt.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$2$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
            @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n+ 2 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope\n*L\n1#1,112:1\n134#2,7:113\n*S KotlinDebug\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n*L\n65#1:113,7\n*E\n"})
            public static final class AnonymousClass1 implements Function1<EntryProviderScope<Object>, Unit> {
                private /* synthetic */ Map $metadata;
                private /* synthetic */ Function4 $definition;
                private /* synthetic */ Scope $scope;

                public AnonymousClass1(Map $metadata, Function4 $definition, Scope $scope) {
                    this.$metadata = $metadata;
                    this.$definition = $definition;
                    this.$scope = $scope;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$2$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModuleExt.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$2$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1$1\n*L\n1#1,65:1\n*E\n"})
                public static final class C00391 implements Function3<AnimeDetailKey, Composer, Integer, Unit> {
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;

                    public C00391(Function4 $definition, Scope $scope) {
                        this.$definition = $definition;
                        this.$scope = $scope;
                    }

                    @FunctionKeyMeta(key = -557655062, startOffset = 2567, endOffset = 2596)
                    @Composable
                    private void invoke(AnimeDetailKey animeDetailKey, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(animeDetailKey, "t");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= ($changed & 8) == 0 ? $composer.changed(animeDetailKey) : $composer.changedInstance(animeDetailKey) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-557655062, $dirty, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                        }
                        this.$definition.invoke(this.$scope, animeDetailKey, $composer, Integer.valueOf(112 & ($dirty << 3)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        Intrinsics.checkNotNullParameter(p1, "t");
                        int i = iIntValue;
                        if ((iIntValue & 6) == 0) {
                            i |= (iIntValue & 8) == 0 ? composer.changed(p1) : composer.changedInstance(p1) ? 4 : 2;
                        }
                        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557655062, i, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                            }
                            this.$definition.invoke(this.$scope, p1, composer, Integer.valueOf(112 & (i << 3)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }

                private void invoke(EntryProviderScope<Object> entryProviderScope) {
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map metadata$iv = this.$metadata;
                    Function3 content$iv = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00391(this.$definition, this.$scope));
                    Function1 clazzContentKey$iv = AnonymousClass2.INSTANCE;
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(AnimeDetailKey.class), clazzContentKey$iv, metadata$iv, content$iv);
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$2$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EntryProvider.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$2$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope$entry$1\n*L\n1#1,194:1\n*E\n"})
                public static final class AnonymousClass2 implements Function1<AnimeDetailKey, Object> {
                    public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                    public final Object invoke(AnimeDetailKey animeDetailKey) {
                        return NavEntryKt.defaultContentKey(animeDetailKey);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    EntryProviderScope entryProviderScope = (EntryProviderScope) p1;
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map map = this.$metadata;
                    Function3 function3ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00391(this.$definition, this.$scope));
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(AnimeDetailKey.class), AnonymousClass2.INSTANCE, map, function3ComposableLambdaInstance);
                    return Unit.INSTANCE;
                }
            }

            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AnonymousClass1(metadata$iv3, function6, $this$_scopedInstanceFactory);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AnonymousClass1(metadata$iv3, function6, scope);
            }
        };
        Qualifier scopeQualifier$iv$iv3 = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind$iv$iv$iv3 = Kind.Scoped;
        List secondaryTypes$iv$iv$iv3 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv3 = new BeanDefinition(scopeQualifier$iv$iv3, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv3, function7, kind$iv$iv$iv3, secondaryTypes$iv$iv$iv3, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory scopedInstanceFactory3 = new ScopedInstanceFactory(def$iv$iv3, false, 2, (DefaultConstructorMarker) null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType(scopedInstanceFactory3);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), scopedInstanceFactory3);
        ComposableSingletons$AppNavigationGraphKt composableSingletons$AppNavigationGraphKt4 = ComposableSingletons$AppNavigationGraphKt.INSTANCE;
        final Function4<Scope, NotificationsKey, Composer, Integer, Unit> function8 = ComposableSingletons$AppNavigationGraphKt.lambda$285625171;
        final Map metadata$iv4 = MapsKt.emptyMap();
        Qualifier qualifier$iv$iv4 = new TypeQualifier(Reflection.getOrCreateKotlinClass(NotificationsKey.class));
        Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>> function9 = new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$3

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$3$1, reason: invalid class name */
            /* JADX INFO: compiled from: ModuleExt.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$3$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
            @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n+ 2 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope\n*L\n1#1,112:1\n134#2,7:113\n*S KotlinDebug\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n*L\n65#1:113,7\n*E\n"})
            public static final class AnonymousClass1 implements Function1<EntryProviderScope<Object>, Unit> {
                private /* synthetic */ Map $metadata;
                private /* synthetic */ Function4 $definition;
                private /* synthetic */ Scope $scope;

                public AnonymousClass1(Map $metadata, Function4 $definition, Scope $scope) {
                    this.$metadata = $metadata;
                    this.$definition = $definition;
                    this.$scope = $scope;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$3$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModuleExt.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$3$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1$1\n*L\n1#1,65:1\n*E\n"})
                public static final class C00401 implements Function3<NotificationsKey, Composer, Integer, Unit> {
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;

                    public C00401(Function4 $definition, Scope $scope) {
                        this.$definition = $definition;
                        this.$scope = $scope;
                    }

                    @FunctionKeyMeta(key = -557655062, startOffset = 2567, endOffset = 2596)
                    @Composable
                    private void invoke(NotificationsKey notificationsKey, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(notificationsKey, "t");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= ($changed & 8) == 0 ? $composer.changed(notificationsKey) : $composer.changedInstance(notificationsKey) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-557655062, $dirty, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                        }
                        this.$definition.invoke(this.$scope, notificationsKey, $composer, Integer.valueOf(112 & ($dirty << 3)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        Intrinsics.checkNotNullParameter(p1, "t");
                        int i = iIntValue;
                        if ((iIntValue & 6) == 0) {
                            i |= (iIntValue & 8) == 0 ? composer.changed(p1) : composer.changedInstance(p1) ? 4 : 2;
                        }
                        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557655062, i, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                            }
                            this.$definition.invoke(this.$scope, p1, composer, Integer.valueOf(112 & (i << 3)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }

                private void invoke(EntryProviderScope<Object> entryProviderScope) {
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map metadata$iv = this.$metadata;
                    Function3 content$iv = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00401(this.$definition, this.$scope));
                    Function1 clazzContentKey$iv = AnonymousClass2.INSTANCE;
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(NotificationsKey.class), clazzContentKey$iv, metadata$iv, content$iv);
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$3$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EntryProvider.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$3$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope$entry$1\n*L\n1#1,194:1\n*E\n"})
                public static final class AnonymousClass2 implements Function1<NotificationsKey, Object> {
                    public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                    public final Object invoke(NotificationsKey notificationsKey) {
                        return NavEntryKt.defaultContentKey(notificationsKey);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    EntryProviderScope entryProviderScope = (EntryProviderScope) p1;
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map map = this.$metadata;
                    Function3 function3ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00401(this.$definition, this.$scope));
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(NotificationsKey.class), AnonymousClass2.INSTANCE, map, function3ComposableLambdaInstance);
                    return Unit.INSTANCE;
                }
            }

            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AnonymousClass1(metadata$iv4, function8, $this$_scopedInstanceFactory);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AnonymousClass1(metadata$iv4, function8, scope);
            }
        };
        Qualifier scopeQualifier$iv$iv4 = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind$iv$iv$iv4 = Kind.Scoped;
        List secondaryTypes$iv$iv$iv4 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv4 = new BeanDefinition(scopeQualifier$iv$iv4, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv4, function9, kind$iv$iv$iv4, secondaryTypes$iv$iv$iv4, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory scopedInstanceFactory4 = new ScopedInstanceFactory(def$iv$iv4, false, 2, (DefaultConstructorMarker) null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType(scopedInstanceFactory4);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), scopedInstanceFactory4);
        ComposableSingletons$AppNavigationGraphKt composableSingletons$AppNavigationGraphKt5 = ComposableSingletons$AppNavigationGraphKt.INSTANCE;
        final Function4<Scope, AnimeListKey, Composer, Integer, Unit> function10 = ComposableSingletons$AppNavigationGraphKt.f51lambda$587710552;
        final Map metadata$iv5 = MapsKt.emptyMap();
        Qualifier qualifier$iv$iv5 = new TypeQualifier(Reflection.getOrCreateKotlinClass(AnimeListKey.class));
        Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>> function11 = new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$4

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$4$1, reason: invalid class name */
            /* JADX INFO: compiled from: ModuleExt.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$4$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
            @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n+ 2 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope\n*L\n1#1,112:1\n134#2,7:113\n*S KotlinDebug\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n*L\n65#1:113,7\n*E\n"})
            public static final class AnonymousClass1 implements Function1<EntryProviderScope<Object>, Unit> {
                private /* synthetic */ Map $metadata;
                private /* synthetic */ Function4 $definition;
                private /* synthetic */ Scope $scope;

                public AnonymousClass1(Map $metadata, Function4 $definition, Scope $scope) {
                    this.$metadata = $metadata;
                    this.$definition = $definition;
                    this.$scope = $scope;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$4$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModuleExt.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$4$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1$1\n*L\n1#1,65:1\n*E\n"})
                public static final class C00411 implements Function3<AnimeListKey, Composer, Integer, Unit> {
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;

                    public C00411(Function4 $definition, Scope $scope) {
                        this.$definition = $definition;
                        this.$scope = $scope;
                    }

                    @FunctionKeyMeta(key = -557655062, startOffset = 2567, endOffset = 2596)
                    @Composable
                    private void invoke(AnimeListKey animeListKey, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(animeListKey, "t");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= ($changed & 8) == 0 ? $composer.changed(animeListKey) : $composer.changedInstance(animeListKey) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-557655062, $dirty, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                        }
                        this.$definition.invoke(this.$scope, animeListKey, $composer, Integer.valueOf(112 & ($dirty << 3)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        Intrinsics.checkNotNullParameter(p1, "t");
                        int i = iIntValue;
                        if ((iIntValue & 6) == 0) {
                            i |= (iIntValue & 8) == 0 ? composer.changed(p1) : composer.changedInstance(p1) ? 4 : 2;
                        }
                        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557655062, i, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                            }
                            this.$definition.invoke(this.$scope, p1, composer, Integer.valueOf(112 & (i << 3)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }

                private void invoke(EntryProviderScope<Object> entryProviderScope) {
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map metadata$iv = this.$metadata;
                    Function3 content$iv = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00411(this.$definition, this.$scope));
                    Function1 clazzContentKey$iv = AnonymousClass2.INSTANCE;
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(AnimeListKey.class), clazzContentKey$iv, metadata$iv, content$iv);
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$4$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EntryProvider.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$4$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope$entry$1\n*L\n1#1,194:1\n*E\n"})
                public static final class AnonymousClass2 implements Function1<AnimeListKey, Object> {
                    public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                    public final Object invoke(AnimeListKey animeListKey) {
                        return NavEntryKt.defaultContentKey(animeListKey);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    EntryProviderScope entryProviderScope = (EntryProviderScope) p1;
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map map = this.$metadata;
                    Function3 function3ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00411(this.$definition, this.$scope));
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(AnimeListKey.class), AnonymousClass2.INSTANCE, map, function3ComposableLambdaInstance);
                    return Unit.INSTANCE;
                }
            }

            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AnonymousClass1(metadata$iv5, function10, $this$_scopedInstanceFactory);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AnonymousClass1(metadata$iv5, function10, scope);
            }
        };
        Qualifier scopeQualifier$iv$iv5 = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind$iv$iv$iv5 = Kind.Scoped;
        List secondaryTypes$iv$iv$iv5 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv5 = new BeanDefinition(scopeQualifier$iv$iv5, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv5, function11, kind$iv$iv$iv5, secondaryTypes$iv$iv$iv5, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory scopedInstanceFactory5 = new ScopedInstanceFactory(def$iv$iv5, false, 2, (DefaultConstructorMarker) null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType(scopedInstanceFactory5);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), scopedInstanceFactory5);
        ComposableSingletons$AppNavigationGraphKt composableSingletons$AppNavigationGraphKt6 = ComposableSingletons$AppNavigationGraphKt.INSTANCE;
        final Function4<Scope, CalendarKey, Composer, Integer, Unit> function12 = ComposableSingletons$AppNavigationGraphKt.lambda$1124230513;
        final Map metadata$iv6 = MapsKt.emptyMap();
        Qualifier qualifier$iv$iv6 = new TypeQualifier(Reflection.getOrCreateKotlinClass(CalendarKey.class));
        Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>> function13 = new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$5

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$5$1, reason: invalid class name */
            /* JADX INFO: compiled from: ModuleExt.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$5$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
            @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n+ 2 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope\n*L\n1#1,112:1\n134#2,7:113\n*S KotlinDebug\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n*L\n65#1:113,7\n*E\n"})
            public static final class AnonymousClass1 implements Function1<EntryProviderScope<Object>, Unit> {
                private /* synthetic */ Map $metadata;
                private /* synthetic */ Function4 $definition;
                private /* synthetic */ Scope $scope;

                public AnonymousClass1(Map $metadata, Function4 $definition, Scope $scope) {
                    this.$metadata = $metadata;
                    this.$definition = $definition;
                    this.$scope = $scope;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$5$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModuleExt.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$5$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1$1\n*L\n1#1,65:1\n*E\n"})
                public static final class C00421 implements Function3<CalendarKey, Composer, Integer, Unit> {
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;

                    public C00421(Function4 $definition, Scope $scope) {
                        this.$definition = $definition;
                        this.$scope = $scope;
                    }

                    @FunctionKeyMeta(key = -557655062, startOffset = 2567, endOffset = 2596)
                    @Composable
                    private void invoke(CalendarKey calendarKey, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(calendarKey, "t");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= ($changed & 8) == 0 ? $composer.changed(calendarKey) : $composer.changedInstance(calendarKey) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-557655062, $dirty, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                        }
                        this.$definition.invoke(this.$scope, calendarKey, $composer, Integer.valueOf(112 & ($dirty << 3)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        Intrinsics.checkNotNullParameter(p1, "t");
                        int i = iIntValue;
                        if ((iIntValue & 6) == 0) {
                            i |= (iIntValue & 8) == 0 ? composer.changed(p1) : composer.changedInstance(p1) ? 4 : 2;
                        }
                        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557655062, i, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                            }
                            this.$definition.invoke(this.$scope, p1, composer, Integer.valueOf(112 & (i << 3)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }

                private void invoke(EntryProviderScope<Object> entryProviderScope) {
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map metadata$iv = this.$metadata;
                    Function3 content$iv = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00421(this.$definition, this.$scope));
                    Function1 clazzContentKey$iv = AnonymousClass2.INSTANCE;
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(CalendarKey.class), clazzContentKey$iv, metadata$iv, content$iv);
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$5$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EntryProvider.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$5$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope$entry$1\n*L\n1#1,194:1\n*E\n"})
                public static final class AnonymousClass2 implements Function1<CalendarKey, Object> {
                    public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                    public final Object invoke(CalendarKey calendarKey) {
                        return NavEntryKt.defaultContentKey(calendarKey);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    EntryProviderScope entryProviderScope = (EntryProviderScope) p1;
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map map = this.$metadata;
                    Function3 function3ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00421(this.$definition, this.$scope));
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(CalendarKey.class), AnonymousClass2.INSTANCE, map, function3ComposableLambdaInstance);
                    return Unit.INSTANCE;
                }
            }

            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AnonymousClass1(metadata$iv6, function12, $this$_scopedInstanceFactory);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AnonymousClass1(metadata$iv6, function12, scope);
            }
        };
        Qualifier scopeQualifier$iv$iv6 = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind$iv$iv$iv6 = Kind.Scoped;
        List secondaryTypes$iv$iv$iv6 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv6 = new BeanDefinition(scopeQualifier$iv$iv6, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv6, function13, kind$iv$iv$iv6, secondaryTypes$iv$iv$iv6, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory scopedInstanceFactory6 = new ScopedInstanceFactory(def$iv$iv6, false, 2, (DefaultConstructorMarker) null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType(scopedInstanceFactory6);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), scopedInstanceFactory6);
        ComposableSingletons$AppNavigationGraphKt composableSingletons$AppNavigationGraphKt7 = ComposableSingletons$AppNavigationGraphKt.INSTANCE;
        final Function4<Scope, DebugKey, Composer, Integer, Unit> function14 = ComposableSingletons$AppNavigationGraphKt.f52lambda$1616155611;
        final Map metadata$iv7 = MapsKt.emptyMap();
        Qualifier qualifier$iv$iv7 = new TypeQualifier(Reflection.getOrCreateKotlinClass(DebugKey.class));
        Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>> function15 = new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$6

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$6$1, reason: invalid class name */
            /* JADX INFO: compiled from: ModuleExt.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$6$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
            @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n+ 2 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope\n*L\n1#1,112:1\n134#2,7:113\n*S KotlinDebug\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n*L\n65#1:113,7\n*E\n"})
            public static final class AnonymousClass1 implements Function1<EntryProviderScope<Object>, Unit> {
                private /* synthetic */ Map $metadata;
                private /* synthetic */ Function4 $definition;
                private /* synthetic */ Scope $scope;

                public AnonymousClass1(Map $metadata, Function4 $definition, Scope $scope) {
                    this.$metadata = $metadata;
                    this.$definition = $definition;
                    this.$scope = $scope;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$6$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModuleExt.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$6$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1$1\n*L\n1#1,65:1\n*E\n"})
                public static final class C00431 implements Function3<DebugKey, Composer, Integer, Unit> {
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;

                    public C00431(Function4 $definition, Scope $scope) {
                        this.$definition = $definition;
                        this.$scope = $scope;
                    }

                    @FunctionKeyMeta(key = -557655062, startOffset = 2567, endOffset = 2596)
                    @Composable
                    private void invoke(DebugKey debugKey, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(debugKey, "t");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= ($changed & 8) == 0 ? $composer.changed(debugKey) : $composer.changedInstance(debugKey) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-557655062, $dirty, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                        }
                        this.$definition.invoke(this.$scope, debugKey, $composer, Integer.valueOf(112 & ($dirty << 3)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        Intrinsics.checkNotNullParameter(p1, "t");
                        int i = iIntValue;
                        if ((iIntValue & 6) == 0) {
                            i |= (iIntValue & 8) == 0 ? composer.changed(p1) : composer.changedInstance(p1) ? 4 : 2;
                        }
                        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557655062, i, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                            }
                            this.$definition.invoke(this.$scope, p1, composer, Integer.valueOf(112 & (i << 3)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }

                private void invoke(EntryProviderScope<Object> entryProviderScope) {
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map metadata$iv = this.$metadata;
                    Function3 content$iv = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00431(this.$definition, this.$scope));
                    Function1 clazzContentKey$iv = AnonymousClass2.INSTANCE;
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(DebugKey.class), clazzContentKey$iv, metadata$iv, content$iv);
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$6$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EntryProvider.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$6$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope$entry$1\n*L\n1#1,194:1\n*E\n"})
                public static final class AnonymousClass2 implements Function1<DebugKey, Object> {
                    public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                    public final Object invoke(DebugKey debugKey) {
                        return NavEntryKt.defaultContentKey(debugKey);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    EntryProviderScope entryProviderScope = (EntryProviderScope) p1;
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map map = this.$metadata;
                    Function3 function3ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00431(this.$definition, this.$scope));
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(DebugKey.class), AnonymousClass2.INSTANCE, map, function3ComposableLambdaInstance);
                    return Unit.INSTANCE;
                }
            }

            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AnonymousClass1(metadata$iv7, function14, $this$_scopedInstanceFactory);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AnonymousClass1(metadata$iv7, function14, scope);
            }
        };
        Qualifier scopeQualifier$iv$iv7 = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind$iv$iv$iv7 = Kind.Scoped;
        List secondaryTypes$iv$iv$iv7 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv7 = new BeanDefinition(scopeQualifier$iv$iv7, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv7, function15, kind$iv$iv$iv7, secondaryTypes$iv$iv$iv7, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory scopedInstanceFactory7 = new ScopedInstanceFactory(def$iv$iv7, false, 2, (DefaultConstructorMarker) null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType(scopedInstanceFactory7);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), scopedInstanceFactory7);
        ComposableSingletons$AppNavigationGraphKt composableSingletons$AppNavigationGraphKt8 = ComposableSingletons$AppNavigationGraphKt.INSTANCE;
        final Function4<Scope, EpisodesKey, Composer, Integer, Unit> function16 = ComposableSingletons$AppNavigationGraphKt.f53lambda$81587883;
        final Map metadata$iv8 = MapsKt.emptyMap();
        Qualifier qualifier$iv$iv8 = new TypeQualifier(Reflection.getOrCreateKotlinClass(EpisodesKey.class));
        Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>> function17 = new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$7

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$7$1, reason: invalid class name */
            /* JADX INFO: compiled from: ModuleExt.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$7$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
            @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n+ 2 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope\n*L\n1#1,112:1\n134#2,7:113\n*S KotlinDebug\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n*L\n65#1:113,7\n*E\n"})
            public static final class AnonymousClass1 implements Function1<EntryProviderScope<Object>, Unit> {
                private /* synthetic */ Map $metadata;
                private /* synthetic */ Function4 $definition;
                private /* synthetic */ Scope $scope;

                public AnonymousClass1(Map $metadata, Function4 $definition, Scope $scope) {
                    this.$metadata = $metadata;
                    this.$definition = $definition;
                    this.$scope = $scope;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$7$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModuleExt.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$7$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1$1\n*L\n1#1,65:1\n*E\n"})
                public static final class C00441 implements Function3<EpisodesKey, Composer, Integer, Unit> {
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;

                    public C00441(Function4 $definition, Scope $scope) {
                        this.$definition = $definition;
                        this.$scope = $scope;
                    }

                    @FunctionKeyMeta(key = -557655062, startOffset = 2567, endOffset = 2596)
                    @Composable
                    private void invoke(EpisodesKey episodesKey, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(episodesKey, "t");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= ($changed & 8) == 0 ? $composer.changed(episodesKey) : $composer.changedInstance(episodesKey) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-557655062, $dirty, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                        }
                        this.$definition.invoke(this.$scope, episodesKey, $composer, Integer.valueOf(112 & ($dirty << 3)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        Intrinsics.checkNotNullParameter(p1, "t");
                        int i = iIntValue;
                        if ((iIntValue & 6) == 0) {
                            i |= (iIntValue & 8) == 0 ? composer.changed(p1) : composer.changedInstance(p1) ? 4 : 2;
                        }
                        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557655062, i, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                            }
                            this.$definition.invoke(this.$scope, p1, composer, Integer.valueOf(112 & (i << 3)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }

                private void invoke(EntryProviderScope<Object> entryProviderScope) {
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map metadata$iv = this.$metadata;
                    Function3 content$iv = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00441(this.$definition, this.$scope));
                    Function1 clazzContentKey$iv = AnonymousClass2.INSTANCE;
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(EpisodesKey.class), clazzContentKey$iv, metadata$iv, content$iv);
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$7$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EntryProvider.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$7$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope$entry$1\n*L\n1#1,194:1\n*E\n"})
                public static final class AnonymousClass2 implements Function1<EpisodesKey, Object> {
                    public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                    public final Object invoke(EpisodesKey episodesKey) {
                        return NavEntryKt.defaultContentKey(episodesKey);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    EntryProviderScope entryProviderScope = (EntryProviderScope) p1;
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map map = this.$metadata;
                    Function3 function3ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00441(this.$definition, this.$scope));
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(EpisodesKey.class), AnonymousClass2.INSTANCE, map, function3ComposableLambdaInstance);
                    return Unit.INSTANCE;
                }
            }

            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AnonymousClass1(metadata$iv8, function16, $this$_scopedInstanceFactory);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AnonymousClass1(metadata$iv8, function16, scope);
            }
        };
        Qualifier scopeQualifier$iv$iv8 = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind$iv$iv$iv8 = Kind.Scoped;
        List secondaryTypes$iv$iv$iv8 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv8 = new BeanDefinition(scopeQualifier$iv$iv8, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv8, function17, kind$iv$iv$iv8, secondaryTypes$iv$iv$iv8, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory scopedInstanceFactory8 = new ScopedInstanceFactory(def$iv$iv8, false, 2, (DefaultConstructorMarker) null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType(scopedInstanceFactory8);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), scopedInstanceFactory8);
        ComposableSingletons$AppNavigationGraphKt composableSingletons$AppNavigationGraphKt9 = ComposableSingletons$AppNavigationGraphKt.INSTANCE;
        final Function4<Scope, LanguageSelectionKey, Composer, Integer, Unit> function18 = ComposableSingletons$AppNavigationGraphKt.f54lambda$632403198;
        final Map metadata$iv9 = MapsKt.emptyMap();
        Qualifier qualifier$iv$iv9 = new TypeQualifier(Reflection.getOrCreateKotlinClass(LanguageSelectionKey.class));
        Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>> function19 = new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$8

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$8$1, reason: invalid class name */
            /* JADX INFO: compiled from: ModuleExt.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$8$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
            @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n+ 2 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope\n*L\n1#1,112:1\n134#2,7:113\n*S KotlinDebug\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n*L\n65#1:113,7\n*E\n"})
            public static final class AnonymousClass1 implements Function1<EntryProviderScope<Object>, Unit> {
                private /* synthetic */ Map $metadata;
                private /* synthetic */ Function4 $definition;
                private /* synthetic */ Scope $scope;

                public AnonymousClass1(Map $metadata, Function4 $definition, Scope $scope) {
                    this.$metadata = $metadata;
                    this.$definition = $definition;
                    this.$scope = $scope;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$8$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModuleExt.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$8$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1$1\n*L\n1#1,65:1\n*E\n"})
                public static final class C00451 implements Function3<LanguageSelectionKey, Composer, Integer, Unit> {
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;

                    public C00451(Function4 $definition, Scope $scope) {
                        this.$definition = $definition;
                        this.$scope = $scope;
                    }

                    @FunctionKeyMeta(key = -557655062, startOffset = 2567, endOffset = 2596)
                    @Composable
                    private void invoke(LanguageSelectionKey languageSelectionKey, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(languageSelectionKey, "t");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= ($changed & 8) == 0 ? $composer.changed(languageSelectionKey) : $composer.changedInstance(languageSelectionKey) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-557655062, $dirty, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                        }
                        this.$definition.invoke(this.$scope, languageSelectionKey, $composer, Integer.valueOf(112 & ($dirty << 3)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        Intrinsics.checkNotNullParameter(p1, "t");
                        int i = iIntValue;
                        if ((iIntValue & 6) == 0) {
                            i |= (iIntValue & 8) == 0 ? composer.changed(p1) : composer.changedInstance(p1) ? 4 : 2;
                        }
                        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557655062, i, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                            }
                            this.$definition.invoke(this.$scope, p1, composer, Integer.valueOf(112 & (i << 3)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }

                private void invoke(EntryProviderScope<Object> entryProviderScope) {
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map metadata$iv = this.$metadata;
                    Function3 content$iv = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00451(this.$definition, this.$scope));
                    Function1 clazzContentKey$iv = AnonymousClass2.INSTANCE;
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(LanguageSelectionKey.class), clazzContentKey$iv, metadata$iv, content$iv);
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$8$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EntryProvider.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$8$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope$entry$1\n*L\n1#1,194:1\n*E\n"})
                public static final class AnonymousClass2 implements Function1<LanguageSelectionKey, Object> {
                    public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                    public final Object invoke(LanguageSelectionKey languageSelectionKey) {
                        return NavEntryKt.defaultContentKey(languageSelectionKey);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    EntryProviderScope entryProviderScope = (EntryProviderScope) p1;
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map map = this.$metadata;
                    Function3 function3ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00451(this.$definition, this.$scope));
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(LanguageSelectionKey.class), AnonymousClass2.INSTANCE, map, function3ComposableLambdaInstance);
                    return Unit.INSTANCE;
                }
            }

            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AnonymousClass1(metadata$iv9, function18, $this$_scopedInstanceFactory);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AnonymousClass1(metadata$iv9, function18, scope);
            }
        };
        Qualifier scopeQualifier$iv$iv9 = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind$iv$iv$iv9 = Kind.Scoped;
        List secondaryTypes$iv$iv$iv9 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv9 = new BeanDefinition(scopeQualifier$iv$iv9, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv9, function19, kind$iv$iv$iv9, secondaryTypes$iv$iv$iv9, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory scopedInstanceFactory9 = new ScopedInstanceFactory(def$iv$iv9, false, 2, (DefaultConstructorMarker) null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType(scopedInstanceFactory9);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), scopedInstanceFactory9);
        final Map metadata$iv10 = MapsKt.plus(NavDisplay.INSTANCE.transitionSpec(AppNavigationGraphKt::appNavigationModule$lambda$0$0$1), NavDisplay.INSTANCE.popTransitionSpec(AppNavigationGraphKt::appNavigationModule$lambda$0$0$2));
        ComposableSingletons$AppNavigationGraphKt composableSingletons$AppNavigationGraphKt10 = ComposableSingletons$AppNavigationGraphKt.INSTANCE;
        final Function4<Scope, PlayerKey, Composer, Integer, Unit> function20 = ComposableSingletons$AppNavigationGraphKt.f55lambda$1335520470;
        Qualifier qualifier$iv$iv10 = new TypeQualifier(Reflection.getOrCreateKotlinClass(PlayerKey.class));
        Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>> function21 = new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$2

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: ModuleExt.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$2$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
            @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n+ 2 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope\n*L\n1#1,112:1\n134#2,7:113\n*S KotlinDebug\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n*L\n65#1:113,7\n*E\n"})
            public static final class AnonymousClass1 implements Function1<EntryProviderScope<Object>, Unit> {
                private /* synthetic */ Map $metadata;
                private /* synthetic */ Function4 $definition;
                private /* synthetic */ Scope $scope;

                public AnonymousClass1(Map $metadata, Function4 $definition, Scope $scope) {
                    this.$metadata = $metadata;
                    this.$definition = $definition;
                    this.$scope = $scope;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$2$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModuleExt.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$2$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1$1\n*L\n1#1,65:1\n*E\n"})
                public static final class C00301 implements Function3<PlayerKey, Composer, Integer, Unit> {
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;

                    public C00301(Function4 $definition, Scope $scope) {
                        this.$definition = $definition;
                        this.$scope = $scope;
                    }

                    @FunctionKeyMeta(key = -557655062, startOffset = 2567, endOffset = 2596)
                    @Composable
                    private void invoke(PlayerKey playerKey, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(playerKey, "t");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= ($changed & 8) == 0 ? $composer.changed(playerKey) : $composer.changedInstance(playerKey) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-557655062, $dirty, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                        }
                        this.$definition.invoke(this.$scope, playerKey, $composer, Integer.valueOf(112 & ($dirty << 3)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        Intrinsics.checkNotNullParameter(p1, "t");
                        int i = iIntValue;
                        if ((iIntValue & 6) == 0) {
                            i |= (iIntValue & 8) == 0 ? composer.changed(p1) : composer.changedInstance(p1) ? 4 : 2;
                        }
                        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557655062, i, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                            }
                            this.$definition.invoke(this.$scope, p1, composer, Integer.valueOf(112 & (i << 3)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }

                private void invoke(EntryProviderScope<Object> entryProviderScope) {
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map metadata$iv = this.$metadata;
                    Function3 content$iv = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00301(this.$definition, this.$scope));
                    Function1 clazzContentKey$iv = AnonymousClass2.INSTANCE;
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(PlayerKey.class), clazzContentKey$iv, metadata$iv, content$iv);
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$2$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EntryProvider.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$2$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope$entry$1\n*L\n1#1,194:1\n*E\n"})
                public static final class AnonymousClass2 implements Function1<PlayerKey, Object> {
                    public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                    public final Object invoke(PlayerKey playerKey) {
                        return NavEntryKt.defaultContentKey(playerKey);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    EntryProviderScope entryProviderScope = (EntryProviderScope) p1;
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map map = this.$metadata;
                    Function3 function3ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00301(this.$definition, this.$scope));
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(PlayerKey.class), AnonymousClass2.INSTANCE, map, function3ComposableLambdaInstance);
                    return Unit.INSTANCE;
                }
            }

            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AnonymousClass1(metadata$iv10, function20, $this$_scopedInstanceFactory);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AnonymousClass1(metadata$iv10, function20, scope);
            }
        };
        Qualifier scopeQualifier$iv$iv10 = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind$iv$iv$iv10 = Kind.Scoped;
        List secondaryTypes$iv$iv$iv10 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv10 = new BeanDefinition(scopeQualifier$iv$iv10, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv10, function21, kind$iv$iv$iv10, secondaryTypes$iv$iv$iv10, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory scopedInstanceFactory10 = new ScopedInstanceFactory(def$iv$iv10, false, 2, (DefaultConstructorMarker) null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType(scopedInstanceFactory10);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), scopedInstanceFactory10);
        final Map<String, Object> mapBottomSheetMetadata = bottomSheetMetadata();
        ComposableSingletons$AppNavigationGraphKt composableSingletons$AppNavigationGraphKt11 = ComposableSingletons$AppNavigationGraphKt.INSTANCE;
        final Function4<Scope, LoginKey, Composer, Integer, Unit> function22 = ComposableSingletons$AppNavigationGraphKt.lambda$1819718836;
        Qualifier qualifier$iv$iv11 = new TypeQualifier(Reflection.getOrCreateKotlinClass(LoginKey.class));
        Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>> function23 = new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$3

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$3$1, reason: invalid class name */
            /* JADX INFO: compiled from: ModuleExt.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$3$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
            @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n+ 2 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope\n*L\n1#1,112:1\n134#2,7:113\n*S KotlinDebug\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n*L\n65#1:113,7\n*E\n"})
            public static final class AnonymousClass1 implements Function1<EntryProviderScope<Object>, Unit> {
                private /* synthetic */ Map $metadata;
                private /* synthetic */ Function4 $definition;
                private /* synthetic */ Scope $scope;

                public AnonymousClass1(Map $metadata, Function4 $definition, Scope $scope) {
                    this.$metadata = $metadata;
                    this.$definition = $definition;
                    this.$scope = $scope;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$3$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModuleExt.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$3$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1$1\n*L\n1#1,65:1\n*E\n"})
                public static final class C00311 implements Function3<LoginKey, Composer, Integer, Unit> {
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;

                    public C00311(Function4 $definition, Scope $scope) {
                        this.$definition = $definition;
                        this.$scope = $scope;
                    }

                    @FunctionKeyMeta(key = -557655062, startOffset = 2567, endOffset = 2596)
                    @Composable
                    private void invoke(LoginKey loginKey, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(loginKey, "t");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= ($changed & 8) == 0 ? $composer.changed(loginKey) : $composer.changedInstance(loginKey) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-557655062, $dirty, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                        }
                        this.$definition.invoke(this.$scope, loginKey, $composer, Integer.valueOf(112 & ($dirty << 3)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        Intrinsics.checkNotNullParameter(p1, "t");
                        int i = iIntValue;
                        if ((iIntValue & 6) == 0) {
                            i |= (iIntValue & 8) == 0 ? composer.changed(p1) : composer.changedInstance(p1) ? 4 : 2;
                        }
                        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557655062, i, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                            }
                            this.$definition.invoke(this.$scope, p1, composer, Integer.valueOf(112 & (i << 3)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }

                private void invoke(EntryProviderScope<Object> entryProviderScope) {
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map metadata$iv = this.$metadata;
                    Function3 content$iv = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00311(this.$definition, this.$scope));
                    Function1 clazzContentKey$iv = AnonymousClass2.INSTANCE;
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(LoginKey.class), clazzContentKey$iv, metadata$iv, content$iv);
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$3$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EntryProvider.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$3$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope$entry$1\n*L\n1#1,194:1\n*E\n"})
                public static final class AnonymousClass2 implements Function1<LoginKey, Object> {
                    public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                    public final Object invoke(LoginKey loginKey) {
                        return NavEntryKt.defaultContentKey(loginKey);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    EntryProviderScope entryProviderScope = (EntryProviderScope) p1;
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map map = this.$metadata;
                    Function3 function3ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00311(this.$definition, this.$scope));
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(LoginKey.class), AnonymousClass2.INSTANCE, map, function3ComposableLambdaInstance);
                    return Unit.INSTANCE;
                }
            }

            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AnonymousClass1(mapBottomSheetMetadata, function22, $this$_scopedInstanceFactory);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AnonymousClass1(mapBottomSheetMetadata, function22, scope);
            }
        };
        Qualifier scopeQualifier$iv$iv11 = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind$iv$iv$iv11 = Kind.Scoped;
        List secondaryTypes$iv$iv$iv11 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv11 = new BeanDefinition(scopeQualifier$iv$iv11, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv11, function23, kind$iv$iv$iv11, secondaryTypes$iv$iv$iv11, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory scopedInstanceFactory11 = new ScopedInstanceFactory(def$iv$iv11, false, 2, (DefaultConstructorMarker) null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType(scopedInstanceFactory11);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), scopedInstanceFactory11);
        final Map<String, Object> mapBottomSheetMetadata2 = bottomSheetMetadata();
        ComposableSingletons$AppNavigationGraphKt composableSingletons$AppNavigationGraphKt12 = ComposableSingletons$AppNavigationGraphKt.INSTANCE;
        final Function4<Scope, RegisterKey, Composer, Integer, Unit> function24 = ComposableSingletons$AppNavigationGraphKt.f56lambda$562845801;
        Qualifier qualifier$iv$iv12 = new TypeQualifier(Reflection.getOrCreateKotlinClass(RegisterKey.class));
        Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>> function25 = new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$4

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$4$1, reason: invalid class name */
            /* JADX INFO: compiled from: ModuleExt.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$4$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
            @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n+ 2 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope\n*L\n1#1,112:1\n134#2,7:113\n*S KotlinDebug\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n*L\n65#1:113,7\n*E\n"})
            public static final class AnonymousClass1 implements Function1<EntryProviderScope<Object>, Unit> {
                private /* synthetic */ Map $metadata;
                private /* synthetic */ Function4 $definition;
                private /* synthetic */ Scope $scope;

                public AnonymousClass1(Map $metadata, Function4 $definition, Scope $scope) {
                    this.$metadata = $metadata;
                    this.$definition = $definition;
                    this.$scope = $scope;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$4$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModuleExt.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$4$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1$1\n*L\n1#1,65:1\n*E\n"})
                public static final class C00321 implements Function3<RegisterKey, Composer, Integer, Unit> {
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;

                    public C00321(Function4 $definition, Scope $scope) {
                        this.$definition = $definition;
                        this.$scope = $scope;
                    }

                    @FunctionKeyMeta(key = -557655062, startOffset = 2567, endOffset = 2596)
                    @Composable
                    private void invoke(RegisterKey registerKey, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(registerKey, "t");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= ($changed & 8) == 0 ? $composer.changed(registerKey) : $composer.changedInstance(registerKey) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-557655062, $dirty, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                        }
                        this.$definition.invoke(this.$scope, registerKey, $composer, Integer.valueOf(112 & ($dirty << 3)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        Intrinsics.checkNotNullParameter(p1, "t");
                        int i = iIntValue;
                        if ((iIntValue & 6) == 0) {
                            i |= (iIntValue & 8) == 0 ? composer.changed(p1) : composer.changedInstance(p1) ? 4 : 2;
                        }
                        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557655062, i, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                            }
                            this.$definition.invoke(this.$scope, p1, composer, Integer.valueOf(112 & (i << 3)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }

                private void invoke(EntryProviderScope<Object> entryProviderScope) {
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map metadata$iv = this.$metadata;
                    Function3 content$iv = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00321(this.$definition, this.$scope));
                    Function1 clazzContentKey$iv = AnonymousClass2.INSTANCE;
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(RegisterKey.class), clazzContentKey$iv, metadata$iv, content$iv);
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$4$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EntryProvider.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$4$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope$entry$1\n*L\n1#1,194:1\n*E\n"})
                public static final class AnonymousClass2 implements Function1<RegisterKey, Object> {
                    public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                    public final Object invoke(RegisterKey registerKey) {
                        return NavEntryKt.defaultContentKey(registerKey);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    EntryProviderScope entryProviderScope = (EntryProviderScope) p1;
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map map = this.$metadata;
                    Function3 function3ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00321(this.$definition, this.$scope));
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(RegisterKey.class), AnonymousClass2.INSTANCE, map, function3ComposableLambdaInstance);
                    return Unit.INSTANCE;
                }
            }

            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AnonymousClass1(mapBottomSheetMetadata2, function24, $this$_scopedInstanceFactory);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AnonymousClass1(mapBottomSheetMetadata2, function24, scope);
            }
        };
        Qualifier scopeQualifier$iv$iv12 = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind$iv$iv$iv12 = Kind.Scoped;
        List secondaryTypes$iv$iv$iv12 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv12 = new BeanDefinition(scopeQualifier$iv$iv12, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv12, function25, kind$iv$iv$iv12, secondaryTypes$iv$iv$iv12, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory scopedInstanceFactory12 = new ScopedInstanceFactory(def$iv$iv12, false, 2, (DefaultConstructorMarker) null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType(scopedInstanceFactory12);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), scopedInstanceFactory12);
        final Map<String, Object> mapBottomSheetMetadata3 = bottomSheetMetadata();
        ComposableSingletons$AppNavigationGraphKt composableSingletons$AppNavigationGraphKt13 = ComposableSingletons$AppNavigationGraphKt.INSTANCE;
        final Function4<Scope, PasswordRecoveryKey, Composer, Integer, Unit> function26 = ComposableSingletons$AppNavigationGraphKt.f57lambda$1732015837;
        Qualifier qualifier$iv$iv13 = new TypeQualifier(Reflection.getOrCreateKotlinClass(PasswordRecoveryKey.class));
        Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>> function27 = new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$5

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$5$1, reason: invalid class name */
            /* JADX INFO: compiled from: ModuleExt.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$5$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
            @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n+ 2 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope\n*L\n1#1,112:1\n134#2,7:113\n*S KotlinDebug\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n*L\n65#1:113,7\n*E\n"})
            public static final class AnonymousClass1 implements Function1<EntryProviderScope<Object>, Unit> {
                private /* synthetic */ Map $metadata;
                private /* synthetic */ Function4 $definition;
                private /* synthetic */ Scope $scope;

                public AnonymousClass1(Map $metadata, Function4 $definition, Scope $scope) {
                    this.$metadata = $metadata;
                    this.$definition = $definition;
                    this.$scope = $scope;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$5$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModuleExt.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$5$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1$1\n*L\n1#1,65:1\n*E\n"})
                public static final class C00331 implements Function3<PasswordRecoveryKey, Composer, Integer, Unit> {
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;

                    public C00331(Function4 $definition, Scope $scope) {
                        this.$definition = $definition;
                        this.$scope = $scope;
                    }

                    @FunctionKeyMeta(key = -557655062, startOffset = 2567, endOffset = 2596)
                    @Composable
                    private void invoke(PasswordRecoveryKey passwordRecoveryKey, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(passwordRecoveryKey, "t");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= ($changed & 8) == 0 ? $composer.changed(passwordRecoveryKey) : $composer.changedInstance(passwordRecoveryKey) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-557655062, $dirty, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                        }
                        this.$definition.invoke(this.$scope, passwordRecoveryKey, $composer, Integer.valueOf(112 & ($dirty << 3)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        Intrinsics.checkNotNullParameter(p1, "t");
                        int i = iIntValue;
                        if ((iIntValue & 6) == 0) {
                            i |= (iIntValue & 8) == 0 ? composer.changed(p1) : composer.changedInstance(p1) ? 4 : 2;
                        }
                        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557655062, i, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                            }
                            this.$definition.invoke(this.$scope, p1, composer, Integer.valueOf(112 & (i << 3)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }

                private void invoke(EntryProviderScope<Object> entryProviderScope) {
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map metadata$iv = this.$metadata;
                    Function3 content$iv = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00331(this.$definition, this.$scope));
                    Function1 clazzContentKey$iv = AnonymousClass2.INSTANCE;
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(PasswordRecoveryKey.class), clazzContentKey$iv, metadata$iv, content$iv);
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$5$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EntryProvider.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$5$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope$entry$1\n*L\n1#1,194:1\n*E\n"})
                public static final class AnonymousClass2 implements Function1<PasswordRecoveryKey, Object> {
                    public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                    public final Object invoke(PasswordRecoveryKey passwordRecoveryKey) {
                        return NavEntryKt.defaultContentKey(passwordRecoveryKey);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    EntryProviderScope entryProviderScope = (EntryProviderScope) p1;
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map map = this.$metadata;
                    Function3 function3ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00331(this.$definition, this.$scope));
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(PasswordRecoveryKey.class), AnonymousClass2.INSTANCE, map, function3ComposableLambdaInstance);
                    return Unit.INSTANCE;
                }
            }

            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AnonymousClass1(mapBottomSheetMetadata3, function26, $this$_scopedInstanceFactory);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AnonymousClass1(mapBottomSheetMetadata3, function26, scope);
            }
        };
        Qualifier scopeQualifier$iv$iv13 = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind$iv$iv$iv13 = Kind.Scoped;
        List secondaryTypes$iv$iv$iv13 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv13 = new BeanDefinition(scopeQualifier$iv$iv13, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv13, function27, kind$iv$iv$iv13, secondaryTypes$iv$iv$iv13, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory scopedInstanceFactory13 = new ScopedInstanceFactory(def$iv$iv13, false, 2, (DefaultConstructorMarker) null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType(scopedInstanceFactory13);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), scopedInstanceFactory13);
        ComposableSingletons$AppNavigationGraphKt composableSingletons$AppNavigationGraphKt14 = ComposableSingletons$AppNavigationGraphKt.INSTANCE;
        final Function4<Scope, ProfileListKey, Composer, Integer, Unit> function28 = ComposableSingletons$AppNavigationGraphKt.f58lambda$335410929;
        final Map metadata$iv11 = MapsKt.emptyMap();
        Qualifier qualifier$iv$iv14 = new TypeQualifier(Reflection.getOrCreateKotlinClass(ProfileListKey.class));
        Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>> function29 = new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$9

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$9$1, reason: invalid class name */
            /* JADX INFO: compiled from: ModuleExt.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$9$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
            @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n+ 2 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope\n*L\n1#1,112:1\n134#2,7:113\n*S KotlinDebug\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n*L\n65#1:113,7\n*E\n"})
            public static final class AnonymousClass1 implements Function1<EntryProviderScope<Object>, Unit> {
                private /* synthetic */ Map $metadata;
                private /* synthetic */ Function4 $definition;
                private /* synthetic */ Scope $scope;

                public AnonymousClass1(Map $metadata, Function4 $definition, Scope $scope) {
                    this.$metadata = $metadata;
                    this.$definition = $definition;
                    this.$scope = $scope;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$9$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModuleExt.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$9$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1$1\n*L\n1#1,65:1\n*E\n"})
                public static final class C00461 implements Function3<ProfileListKey, Composer, Integer, Unit> {
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;

                    public C00461(Function4 $definition, Scope $scope) {
                        this.$definition = $definition;
                        this.$scope = $scope;
                    }

                    @FunctionKeyMeta(key = -557655062, startOffset = 2567, endOffset = 2596)
                    @Composable
                    private void invoke(ProfileListKey profileListKey, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(profileListKey, "t");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= ($changed & 8) == 0 ? $composer.changed(profileListKey) : $composer.changedInstance(profileListKey) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-557655062, $dirty, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                        }
                        this.$definition.invoke(this.$scope, profileListKey, $composer, Integer.valueOf(112 & ($dirty << 3)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        Intrinsics.checkNotNullParameter(p1, "t");
                        int i = iIntValue;
                        if ((iIntValue & 6) == 0) {
                            i |= (iIntValue & 8) == 0 ? composer.changed(p1) : composer.changedInstance(p1) ? 4 : 2;
                        }
                        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557655062, i, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                            }
                            this.$definition.invoke(this.$scope, p1, composer, Integer.valueOf(112 & (i << 3)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }

                private void invoke(EntryProviderScope<Object> entryProviderScope) {
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map metadata$iv = this.$metadata;
                    Function3 content$iv = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00461(this.$definition, this.$scope));
                    Function1 clazzContentKey$iv = AnonymousClass2.INSTANCE;
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(ProfileListKey.class), clazzContentKey$iv, metadata$iv, content$iv);
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$9$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EntryProvider.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$9$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope$entry$1\n*L\n1#1,194:1\n*E\n"})
                public static final class AnonymousClass2 implements Function1<ProfileListKey, Object> {
                    public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                    public final Object invoke(ProfileListKey profileListKey) {
                        return NavEntryKt.defaultContentKey(profileListKey);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    EntryProviderScope entryProviderScope = (EntryProviderScope) p1;
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map map = this.$metadata;
                    Function3 function3ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00461(this.$definition, this.$scope));
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(ProfileListKey.class), AnonymousClass2.INSTANCE, map, function3ComposableLambdaInstance);
                    return Unit.INSTANCE;
                }
            }

            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AnonymousClass1(metadata$iv11, function28, $this$_scopedInstanceFactory);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AnonymousClass1(metadata$iv11, function28, scope);
            }
        };
        Qualifier scopeQualifier$iv$iv14 = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind$iv$iv$iv14 = Kind.Scoped;
        List secondaryTypes$iv$iv$iv14 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv14 = new BeanDefinition(scopeQualifier$iv$iv14, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv14, function29, kind$iv$iv$iv14, secondaryTypes$iv$iv$iv14, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory scopedInstanceFactory14 = new ScopedInstanceFactory(def$iv$iv14, false, 2, (DefaultConstructorMarker) null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType(scopedInstanceFactory14);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), scopedInstanceFactory14);
        ComposableSingletons$AppNavigationGraphKt composableSingletons$AppNavigationGraphKt15 = ComposableSingletons$AppNavigationGraphKt.INSTANCE;
        final Function4<Scope, DownloadsKey, Composer, Integer, Unit> function30 = ComposableSingletons$AppNavigationGraphKt.f59lambda$1765078734;
        final Map metadata$iv12 = MapsKt.emptyMap();
        Qualifier qualifier$iv$iv15 = new TypeQualifier(Reflection.getOrCreateKotlinClass(DownloadsKey.class));
        Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>> function31 = new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$10

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$10$1, reason: invalid class name */
            /* JADX INFO: compiled from: ModuleExt.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$10$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
            @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n+ 2 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope\n*L\n1#1,112:1\n134#2,7:113\n*S KotlinDebug\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n*L\n65#1:113,7\n*E\n"})
            public static final class AnonymousClass1 implements Function1<EntryProviderScope<Object>, Unit> {
                private /* synthetic */ Map $metadata;
                private /* synthetic */ Function4 $definition;
                private /* synthetic */ Scope $scope;

                public AnonymousClass1(Map $metadata, Function4 $definition, Scope $scope) {
                    this.$metadata = $metadata;
                    this.$definition = $definition;
                    this.$scope = $scope;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$10$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModuleExt.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$10$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1$1\n*L\n1#1,65:1\n*E\n"})
                public static final class C00351 implements Function3<DownloadsKey, Composer, Integer, Unit> {
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;

                    public C00351(Function4 $definition, Scope $scope) {
                        this.$definition = $definition;
                        this.$scope = $scope;
                    }

                    @FunctionKeyMeta(key = -557655062, startOffset = 2567, endOffset = 2596)
                    @Composable
                    private void invoke(DownloadsKey downloadsKey, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(downloadsKey, "t");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= ($changed & 8) == 0 ? $composer.changed(downloadsKey) : $composer.changedInstance(downloadsKey) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-557655062, $dirty, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                        }
                        this.$definition.invoke(this.$scope, downloadsKey, $composer, Integer.valueOf(112 & ($dirty << 3)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        Intrinsics.checkNotNullParameter(p1, "t");
                        int i = iIntValue;
                        if ((iIntValue & 6) == 0) {
                            i |= (iIntValue & 8) == 0 ? composer.changed(p1) : composer.changedInstance(p1) ? 4 : 2;
                        }
                        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557655062, i, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                            }
                            this.$definition.invoke(this.$scope, p1, composer, Integer.valueOf(112 & (i << 3)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }

                private void invoke(EntryProviderScope<Object> entryProviderScope) {
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map metadata$iv = this.$metadata;
                    Function3 content$iv = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00351(this.$definition, this.$scope));
                    Function1 clazzContentKey$iv = AnonymousClass2.INSTANCE;
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(DownloadsKey.class), clazzContentKey$iv, metadata$iv, content$iv);
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$10$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EntryProvider.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$10$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope$entry$1\n*L\n1#1,194:1\n*E\n"})
                public static final class AnonymousClass2 implements Function1<DownloadsKey, Object> {
                    public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                    public final Object invoke(DownloadsKey downloadsKey) {
                        return NavEntryKt.defaultContentKey(downloadsKey);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    EntryProviderScope entryProviderScope = (EntryProviderScope) p1;
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map map = this.$metadata;
                    Function3 function3ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00351(this.$definition, this.$scope));
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(DownloadsKey.class), AnonymousClass2.INSTANCE, map, function3ComposableLambdaInstance);
                    return Unit.INSTANCE;
                }
            }

            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AnonymousClass1(metadata$iv12, function30, $this$_scopedInstanceFactory);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AnonymousClass1(metadata$iv12, function30, scope);
            }
        };
        Qualifier scopeQualifier$iv$iv15 = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind$iv$iv$iv15 = Kind.Scoped;
        List secondaryTypes$iv$iv$iv15 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv15 = new BeanDefinition(scopeQualifier$iv$iv15, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv15, function31, kind$iv$iv$iv15, secondaryTypes$iv$iv$iv15, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory scopedInstanceFactory15 = new ScopedInstanceFactory(def$iv$iv15, false, 2, (DefaultConstructorMarker) null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType(scopedInstanceFactory15);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), scopedInstanceFactory15);
        ComposableSingletons$AppNavigationGraphKt composableSingletons$AppNavigationGraphKt16 = ComposableSingletons$AppNavigationGraphKt.INSTANCE;
        final Function4<Scope, SettingsKey, Composer, Integer, Unit> function32 = ComposableSingletons$AppNavigationGraphKt.f60lambda$668883309;
        final Map metadata$iv13 = MapsKt.emptyMap();
        Qualifier qualifier$iv$iv16 = new TypeQualifier(Reflection.getOrCreateKotlinClass(SettingsKey.class));
        Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>> function33 = new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$11

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$11$1, reason: invalid class name */
            /* JADX INFO: compiled from: ModuleExt.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$11$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
            @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n+ 2 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope\n*L\n1#1,112:1\n134#2,7:113\n*S KotlinDebug\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n*L\n65#1:113,7\n*E\n"})
            public static final class AnonymousClass1 implements Function1<EntryProviderScope<Object>, Unit> {
                private /* synthetic */ Map $metadata;
                private /* synthetic */ Function4 $definition;
                private /* synthetic */ Scope $scope;

                public AnonymousClass1(Map $metadata, Function4 $definition, Scope $scope) {
                    this.$metadata = $metadata;
                    this.$definition = $definition;
                    this.$scope = $scope;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$11$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModuleExt.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$11$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1$1\n*L\n1#1,65:1\n*E\n"})
                public static final class C00361 implements Function3<SettingsKey, Composer, Integer, Unit> {
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;

                    public C00361(Function4 $definition, Scope $scope) {
                        this.$definition = $definition;
                        this.$scope = $scope;
                    }

                    @FunctionKeyMeta(key = -557655062, startOffset = 2567, endOffset = 2596)
                    @Composable
                    private void invoke(SettingsKey settingsKey, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(settingsKey, "t");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= ($changed & 8) == 0 ? $composer.changed(settingsKey) : $composer.changedInstance(settingsKey) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-557655062, $dirty, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                        }
                        this.$definition.invoke(this.$scope, settingsKey, $composer, Integer.valueOf(112 & ($dirty << 3)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        Intrinsics.checkNotNullParameter(p1, "t");
                        int i = iIntValue;
                        if ((iIntValue & 6) == 0) {
                            i |= (iIntValue & 8) == 0 ? composer.changed(p1) : composer.changedInstance(p1) ? 4 : 2;
                        }
                        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557655062, i, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                            }
                            this.$definition.invoke(this.$scope, p1, composer, Integer.valueOf(112 & (i << 3)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }

                private void invoke(EntryProviderScope<Object> entryProviderScope) {
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map metadata$iv = this.$metadata;
                    Function3 content$iv = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00361(this.$definition, this.$scope));
                    Function1 clazzContentKey$iv = AnonymousClass2.INSTANCE;
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(SettingsKey.class), clazzContentKey$iv, metadata$iv, content$iv);
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$11$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EntryProvider.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$11$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope$entry$1\n*L\n1#1,194:1\n*E\n"})
                public static final class AnonymousClass2 implements Function1<SettingsKey, Object> {
                    public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                    public final Object invoke(SettingsKey settingsKey) {
                        return NavEntryKt.defaultContentKey(settingsKey);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    EntryProviderScope entryProviderScope = (EntryProviderScope) p1;
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map map = this.$metadata;
                    Function3 function3ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00361(this.$definition, this.$scope));
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(SettingsKey.class), AnonymousClass2.INSTANCE, map, function3ComposableLambdaInstance);
                    return Unit.INSTANCE;
                }
            }

            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AnonymousClass1(metadata$iv13, function32, $this$_scopedInstanceFactory);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AnonymousClass1(metadata$iv13, function32, scope);
            }
        };
        Qualifier scopeQualifier$iv$iv16 = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind$iv$iv$iv16 = Kind.Scoped;
        List secondaryTypes$iv$iv$iv16 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv16 = new BeanDefinition(scopeQualifier$iv$iv16, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv16, function33, kind$iv$iv$iv16, secondaryTypes$iv$iv$iv16, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory scopedInstanceFactory16 = new ScopedInstanceFactory(def$iv$iv16, false, 2, (DefaultConstructorMarker) null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType(scopedInstanceFactory16);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), scopedInstanceFactory16);
        ComposableSingletons$AppNavigationGraphKt composableSingletons$AppNavigationGraphKt17 = ComposableSingletons$AppNavigationGraphKt.INSTANCE;
        final Function4<Scope, GenreResultsKey, Composer, Integer, Unit> function34 = ComposableSingletons$AppNavigationGraphKt.f61lambda$701510334;
        final Map metadata$iv14 = MapsKt.emptyMap();
        Qualifier qualifier$iv$iv17 = new TypeQualifier(Reflection.getOrCreateKotlinClass(GenreResultsKey.class));
        Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>> function35 = new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$12

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$12$1, reason: invalid class name */
            /* JADX INFO: compiled from: ModuleExt.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$12$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
            @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n+ 2 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope\n*L\n1#1,112:1\n134#2,7:113\n*S KotlinDebug\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n*L\n65#1:113,7\n*E\n"})
            public static final class AnonymousClass1 implements Function1<EntryProviderScope<Object>, Unit> {
                private /* synthetic */ Map $metadata;
                private /* synthetic */ Function4 $definition;
                private /* synthetic */ Scope $scope;

                public AnonymousClass1(Map $metadata, Function4 $definition, Scope $scope) {
                    this.$metadata = $metadata;
                    this.$definition = $definition;
                    this.$scope = $scope;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$12$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModuleExt.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$12$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1$1\n*L\n1#1,65:1\n*E\n"})
                public static final class C00371 implements Function3<GenreResultsKey, Composer, Integer, Unit> {
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;

                    public C00371(Function4 $definition, Scope $scope) {
                        this.$definition = $definition;
                        this.$scope = $scope;
                    }

                    @FunctionKeyMeta(key = -557655062, startOffset = 2567, endOffset = 2596)
                    @Composable
                    private void invoke(GenreResultsKey genreResultsKey, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(genreResultsKey, "t");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= ($changed & 8) == 0 ? $composer.changed(genreResultsKey) : $composer.changedInstance(genreResultsKey) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-557655062, $dirty, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                        }
                        this.$definition.invoke(this.$scope, genreResultsKey, $composer, Integer.valueOf(112 & ($dirty << 3)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        Intrinsics.checkNotNullParameter(p1, "t");
                        int i = iIntValue;
                        if ((iIntValue & 6) == 0) {
                            i |= (iIntValue & 8) == 0 ? composer.changed(p1) : composer.changedInstance(p1) ? 4 : 2;
                        }
                        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557655062, i, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                            }
                            this.$definition.invoke(this.$scope, p1, composer, Integer.valueOf(112 & (i << 3)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }

                private void invoke(EntryProviderScope<Object> entryProviderScope) {
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map metadata$iv = this.$metadata;
                    Function3 content$iv = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00371(this.$definition, this.$scope));
                    Function1 clazzContentKey$iv = AnonymousClass2.INSTANCE;
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(GenreResultsKey.class), clazzContentKey$iv, metadata$iv, content$iv);
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$12$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EntryProvider.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$12$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope$entry$1\n*L\n1#1,194:1\n*E\n"})
                public static final class AnonymousClass2 implements Function1<GenreResultsKey, Object> {
                    public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                    public final Object invoke(GenreResultsKey genreResultsKey) {
                        return NavEntryKt.defaultContentKey(genreResultsKey);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    EntryProviderScope entryProviderScope = (EntryProviderScope) p1;
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map map = this.$metadata;
                    Function3 function3ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00371(this.$definition, this.$scope));
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(GenreResultsKey.class), AnonymousClass2.INSTANCE, map, function3ComposableLambdaInstance);
                    return Unit.INSTANCE;
                }
            }

            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AnonymousClass1(metadata$iv14, function34, $this$_scopedInstanceFactory);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AnonymousClass1(metadata$iv14, function34, scope);
            }
        };
        Qualifier scopeQualifier$iv$iv17 = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind$iv$iv$iv17 = Kind.Scoped;
        List secondaryTypes$iv$iv$iv17 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv17 = new BeanDefinition(scopeQualifier$iv$iv17, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv17, function35, kind$iv$iv$iv17, secondaryTypes$iv$iv$iv17, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory scopedInstanceFactory17 = new ScopedInstanceFactory(def$iv$iv17, false, 2, (DefaultConstructorMarker) null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType(scopedInstanceFactory17);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), scopedInstanceFactory17);
        ComposableSingletons$AppNavigationGraphKt composableSingletons$AppNavigationGraphKt18 = ComposableSingletons$AppNavigationGraphKt.INSTANCE;
        final Function4<Scope, KawaiiPointsKey, Composer, Integer, Unit> function36 = ComposableSingletons$AppNavigationGraphKt.lambda$1296928113;
        final Map metadata$iv15 = MapsKt.emptyMap();
        Qualifier qualifier$iv$iv18 = new TypeQualifier(Reflection.getOrCreateKotlinClass(KawaiiPointsKey.class));
        Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>> function37 = new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$13

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$13$1, reason: invalid class name */
            /* JADX INFO: compiled from: ModuleExt.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$13$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
            @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n+ 2 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope\n*L\n1#1,112:1\n134#2,7:113\n*S KotlinDebug\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1\n*L\n65#1:113,7\n*E\n"})
            public static final class AnonymousClass1 implements Function1<EntryProviderScope<Object>, Unit> {
                private /* synthetic */ Map $metadata;
                private /* synthetic */ Function4 $definition;
                private /* synthetic */ Scope $scope;

                public AnonymousClass1(Map $metadata, Function4 $definition, Scope $scope) {
                    this.$metadata = $metadata;
                    this.$definition = $definition;
                    this.$scope = $scope;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$13$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModuleExt.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$13$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nModuleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt$navigation$def$1$1$1\n*L\n1#1,65:1\n*E\n"})
                public static final class C00381 implements Function3<KawaiiPointsKey, Composer, Integer, Unit> {
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;

                    public C00381(Function4 $definition, Scope $scope) {
                        this.$definition = $definition;
                        this.$scope = $scope;
                    }

                    @FunctionKeyMeta(key = -557655062, startOffset = 2567, endOffset = 2596)
                    @Composable
                    private void invoke(KawaiiPointsKey kawaiiPointsKey, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(kawaiiPointsKey, "t");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= ($changed & 8) == 0 ? $composer.changed(kawaiiPointsKey) : $composer.changedInstance(kawaiiPointsKey) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-557655062, $dirty, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                        }
                        this.$definition.invoke(this.$scope, kawaiiPointsKey, $composer, Integer.valueOf(112 & ($dirty << 3)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        Intrinsics.checkNotNullParameter(p1, "t");
                        int i = iIntValue;
                        if ((iIntValue & 6) == 0) {
                            i |= (iIntValue & 8) == 0 ? composer.changed(p1) : composer.changedInstance(p1) ? 4 : 2;
                        }
                        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557655062, i, -1, "org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                            }
                            this.$definition.invoke(this.$scope, p1, composer, Integer.valueOf(112 & (i << 3)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }

                private void invoke(EntryProviderScope<Object> entryProviderScope) {
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map metadata$iv = this.$metadata;
                    Function3 content$iv = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00381(this.$definition, this.$scope));
                    Function1 clazzContentKey$iv = AnonymousClass2.INSTANCE;
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(KawaiiPointsKey.class), clazzContentKey$iv, metadata$iv, content$iv);
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$13$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EntryProvider.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt$appNavigationModule$lambda$0$0$$inlined$navigation$default$13$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
                @SourceDebugExtension({"SMAP\nEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryProvider.kt\nandroidx/navigation3/runtime/EntryProviderScope$entry$1\n*L\n1#1,194:1\n*E\n"})
                public static final class AnonymousClass2 implements Function1<KawaiiPointsKey, Object> {
                    public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                    public final Object invoke(KawaiiPointsKey kawaiiPointsKey) {
                        return NavEntryKt.defaultContentKey(kawaiiPointsKey);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    EntryProviderScope entryProviderScope = (EntryProviderScope) p1;
                    Intrinsics.checkNotNullParameter(entryProviderScope, "$this$_scopedInstanceFactory");
                    Map map = this.$metadata;
                    Function3 function3ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-557655062, true, new C00381(this.$definition, this.$scope));
                    entryProviderScope.addEntryProvider(Reflection.getOrCreateKotlinClass(KawaiiPointsKey.class), AnonymousClass2.INSTANCE, map, function3ComposableLambdaInstance);
                    return Unit.INSTANCE;
                }
            }

            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AnonymousClass1(metadata$iv15, function36, $this$_scopedInstanceFactory);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                Scope scope = (Scope) p1;
                Intrinsics.checkNotNullParameter(scope, "$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((ParametersHolder) p2, "it");
                return new AnonymousClass1(metadata$iv15, function36, scope);
            }
        };
        Qualifier scopeQualifier$iv$iv18 = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind$iv$iv$iv18 = Kind.Scoped;
        List secondaryTypes$iv$iv$iv18 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv18 = new BeanDefinition(scopeQualifier$iv$iv18, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv18, function37, kind$iv$iv$iv18, secondaryTypes$iv$iv$iv18, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory scopedInstanceFactory18 = new ScopedInstanceFactory(def$iv$iv18, false, 2, (DefaultConstructorMarker) null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType(scopedInstanceFactory18);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), scopedInstanceFactory18);
        $this$module.getScopes().add(typeQualifier);
        return Unit.INSTANCE;
    }

    private static final ContentTransform appNavigationModule$lambda$0$0$0(AnimatedContentTransitionScope $this$transitionSpec) {
        Intrinsics.checkNotNullParameter($this$transitionSpec, "$this$transitionSpec");
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(220, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(220, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null));
    }

    private static final ContentTransform appNavigationModule$lambda$0$0$1(AnimatedContentTransitionScope $this$transitionSpec) {
        Intrinsics.checkNotNullParameter($this$transitionSpec, "$this$transitionSpec");
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(400, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(400, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null));
    }

    private static final ContentTransform appNavigationModule$lambda$0$0$2(AnimatedContentTransitionScope $this$popTransitionSpec) {
        Intrinsics.checkNotNullParameter($this$popTransitionSpec, "$this$popTransitionSpec");
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(400, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(400, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null));
    }

    private static final Map<String, Object> bottomSheetMetadata() {
        return MapsKt.plus(NavDisplay.INSTANCE.transitionSpec(AppNavigationGraphKt::bottomSheetMetadata$lambda$0), NavDisplay.INSTANCE.popTransitionSpec(AppNavigationGraphKt::bottomSheetMetadata$lambda$1));
    }

    private static final int bottomSheetMetadata$lambda$0$0(int it) {
        return it;
    }

    private static final ContentTransform bottomSheetMetadata$lambda$0(AnimatedContentTransitionScope $this$transitionSpec) {
        Intrinsics.checkNotNullParameter($this$transitionSpec, "$this$transitionSpec");
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.slideInVertically(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), (v0) -> {
            return bottomSheetMetadata$lambda$0$0(v0);
        }), $this$transitionSpec.getKeepUntilTransitionsFinished(ExitTransition.Companion));
    }

    private static final int bottomSheetMetadata$lambda$1$0(int it) {
        return it;
    }

    private static final ContentTransform bottomSheetMetadata$lambda$1(AnimatedContentTransitionScope $this$popTransitionSpec) {
        Intrinsics.checkNotNullParameter($this$popTransitionSpec, "$this$popTransitionSpec");
        return AnimatedContentKt.togetherWith(EnterTransition.Companion.getNone(), EnterExitTransitionKt.slideOutVertically(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), (v0) -> {
            return bottomSheetMetadata$lambda$1$0(v0);
        }));
    }

    private static final DisposableEffectResult PlayerResetSingletonsOnDispose$lambda$0$0(final AppNavigator $navigator, final AdManager $adManager, final PlatformPlayer $platformPlayer, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$PlayerResetSingletonsOnDispose$lambda$0$0$$inlined$onDispose$1
            public final void dispose() {
                if ($navigator.containsDestination(new Function1<NavKey, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$PlayerResetSingletonsOnDispose$1$1$1$1
                    private static Boolean invoke(NavKey it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return Boolean.valueOf(it instanceof PlayerKey);
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        NavKey navKey = (NavKey) p1;
                        Intrinsics.checkNotNullParameter(navKey, "it");
                        return Boolean.valueOf(navKey instanceof PlayerKey);
                    }
                })) {
                    return;
                }
                AdManager.reset$default$3ee082ea($adManager, null, 1);
                PlayerSessionPreferences playerSessionPreferences = PlayerSessionPreferences.INSTANCE;
                PlayerSessionPreferences.reset();
                $platformPlayer.setPlaybackSpeed(1.0f);
                $platformPlayer.stop();
            }
        };
    }
}
