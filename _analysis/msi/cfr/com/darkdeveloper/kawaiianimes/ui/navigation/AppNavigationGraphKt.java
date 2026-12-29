/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.AnimatedContentKt
 *  androidx.compose.animation.AnimatedContentTransitionScope
 *  androidx.compose.animation.ContentTransform
 *  androidx.compose.animation.EnterExitTransitionKt
 *  androidx.compose.animation.EnterTransition
 *  androidx.compose.animation.ExitTransition
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.FiniteAnimationSpec
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalKt
 *  androidx.compose.runtime.DisposableEffectResult
 *  androidx.compose.runtime.DisposableEffectScope
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.ProvidableCompositionLocal
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.navigation3.runtime.EntryProviderScope
 *  androidx.navigation3.runtime.NavKey
 *  androidx.navigation3.ui.NavDisplay
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.definition.BeanDefinition
 *  org.koin.core.definition.Kind
 *  org.koin.core.definition.KoinDefinition
 *  org.koin.core.instance.InstanceFactory
 *  org.koin.core.instance.ScopedInstanceFactory
 *  org.koin.core.module.Module
 *  org.koin.core.parameter.ParametersHolder
 *  org.koin.core.qualifier.Qualifier
 *  org.koin.core.qualifier.TypeQualifier
 *  org.koin.core.scope.Scope
 *  org.koin.dsl.ModuleDSLKt
 *  org.koin.dsl.ScopeDSL
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.navigation3.runtime.EntryProviderScope;
import androidx.navigation3.runtime.NavKey;
import androidx.navigation3.ui.NavDisplay;
import com.darkdeveloper.kawaiianimes.data.ads.AdManager;
import com.darkdeveloper.kawaiianimes.ui.navigation.AnimeDetailKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.AnimeListKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt$appNavigationModule$lambda$0$0$;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationScope;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator;
import com.darkdeveloper.kawaiianimes.ui.navigation.CalendarKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.DebugKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.DownloadsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.EpisodesKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.GenreResultsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.HomeKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.KawaiiPointsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.LanguageSelectionKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.LoginKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.NotificationsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.PasswordRecoveryKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.PlayerKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.ProfileListKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.RegisterKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.SettingsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.SplashKey;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerSessionPreferences;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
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

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u001a\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0003b\u0002\b\f\u00a2\u0006\u0002\u0010\u000b\u001a\u0014\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014H\u0002\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0004\"\u0017\u0010\r\u001a\u00020\u000e\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0017"}, d2={"LocalAppReady", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "getLocalAppReady", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalStartSplashAnimation", "getLocalStartSplashAnimation", "PlayerResetSingletonsOnDispose", "", "navigator", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator;", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "appNavigationModule", "Lorg/koin/core/module/Module;", "getAppNavigationModule$annotations", "()V", "getAppNavigationModule", "()Lorg/koin/core/module/Module;", "bottomSheetMetadata", "", "", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nAppNavigationGraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppNavigationGraph.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt\n+ 2 Inject.kt\norg/koin/compose/InjectKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 5 Module.kt\norg/koin/core/module/Module\n+ 6 ModuleExt.kt\norg/koin/dsl/navigation3/ModuleExtKt\n+ 7 Qualifier.kt\norg/koin/core/qualifier/QualifierKt\n+ 8 Module.kt\norg/koin/core/module/ModuleKt\n+ 9 BeanDefinition.kt\norg/koin/core/definition/BeanDefinitionKt\n*L\n1#1,360:1\n90#2:361\n88#2,4:362\n92#2:369\n90#2:373\n88#2,4:374\n92#2:381\n1128#3,3:366\n1131#3,3:370\n1128#3,3:378\n1131#3,3:382\n1047#3,6:385\n237#4,5:391\n94#5,2:396\n96#5,2:828\n58#6,5:398\n67#6:404\n68#6,2:421\n62#6:423\n67#6:425\n68#6,2:442\n58#6,5:444\n67#6:450\n68#6,2:467\n58#6,5:469\n67#6:475\n68#6,2:492\n58#6,5:494\n67#6:500\n68#6,2:517\n58#6,5:519\n67#6:525\n68#6,2:542\n58#6,5:544\n67#6:550\n68#6,2:567\n58#6,5:569\n67#6:575\n68#6,2:592\n58#6,5:594\n67#6:600\n68#6,2:617\n62#6:619\n67#6:621\n68#6,2:638\n62#6:640\n67#6:642\n68#6,2:659\n62#6:661\n67#6:663\n68#6,2:680\n62#6:682\n67#6:684\n68#6,2:701\n58#6,5:703\n67#6:709\n68#6,2:726\n58#6,5:728\n67#6:734\n68#6,2:751\n58#6,5:753\n67#6:759\n68#6,2:776\n58#6,5:778\n67#6:784\n68#6,2:801\n58#6,5:803\n67#6:809\n68#6,2:826\n42#7:403\n42#7:424\n42#7:449\n42#7:474\n42#7:499\n42#7:524\n42#7:549\n42#7:574\n42#7:599\n42#7:620\n42#7:641\n42#7:662\n42#7:683\n42#7:708\n42#7:733\n42#7:758\n42#7:783\n42#7:808\n239#8:405\n240#8:420\n239#8:426\n240#8:441\n239#8:451\n240#8:466\n239#8:476\n240#8:491\n239#8:501\n240#8:516\n239#8:526\n240#8:541\n239#8:551\n240#8:566\n239#8:576\n240#8:591\n239#8:601\n240#8:616\n239#8:622\n240#8:637\n239#8:643\n240#8:658\n239#8:664\n240#8:679\n239#8:685\n240#8:700\n239#8:710\n240#8:725\n239#8:735\n240#8:750\n239#8:760\n240#8:775\n239#8:785\n240#8:800\n239#8:810\n240#8:825\n150#9,14:406\n150#9,14:427\n150#9,14:452\n150#9,14:477\n150#9,14:502\n150#9,14:527\n150#9,14:552\n150#9,14:577\n150#9,14:602\n150#9,14:623\n150#9,14:644\n150#9,14:665\n150#9,14:686\n150#9,14:711\n150#9,14:736\n150#9,14:761\n150#9,14:786\n150#9,14:811\n*S KotlinDebug\n*F\n+ 1 AppNavigationGraph.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationGraphKt\n*L\n81#1:361\n81#1:362,4\n81#1:369\n82#1:373\n82#1:374,4\n82#1:381\n81#1:366,3\n81#1:370,3\n82#1:378,3\n82#1:382,3\n83#1:385,6\n84#1:391,5\n102#1:396,2\n102#1:828,2\n103#1:398,5\n103#1:404\n103#1:421,2\n120#1:423\n120#1:425\n120#1:442,2\n128#1:444,5\n128#1:450\n128#1:467,2\n135#1:469,5\n135#1:475\n135#1:492,2\n140#1:494,5\n140#1:500\n140#1:517,2\n155#1:519,5\n155#1:525\n155#1:542,2\n164#1:544,5\n164#1:550\n164#1:567,2\n172#1:569,5\n172#1:575\n172#1:592,2\n185#1:594,5\n185#1:600\n185#1:617,2\n211#1:619\n211#1:621\n211#1:638,2\n234#1:640\n234#1:642\n234#1:659,2\n245#1:661\n245#1:663\n245#1:680,2\n255#1:682\n255#1:684\n255#1:701,2\n263#1:703,5\n263#1:709\n263#1:726,2\n274#1:728,5\n274#1:734\n274#1:751,2\n286#1:753,5\n286#1:759\n286#1:776,2\n295#1:778,5\n295#1:784\n295#1:801,2\n307#1:803,5\n307#1:809\n307#1:826,2\n103#1:403\n120#1:424\n128#1:449\n135#1:474\n140#1:499\n155#1:524\n164#1:549\n172#1:574\n185#1:599\n211#1:620\n234#1:641\n245#1:662\n255#1:683\n263#1:708\n274#1:733\n286#1:758\n295#1:783\n307#1:808\n103#1:405\n103#1:420\n120#1:426\n120#1:441\n128#1:451\n128#1:466\n135#1:476\n135#1:491\n140#1:501\n140#1:516\n155#1:526\n155#1:541\n164#1:551\n164#1:566\n172#1:576\n172#1:591\n185#1:601\n185#1:616\n211#1:622\n211#1:637\n234#1:643\n234#1:658\n245#1:664\n245#1:679\n255#1:685\n255#1:700\n263#1:710\n263#1:725\n274#1:735\n274#1:750\n286#1:760\n286#1:775\n295#1:785\n295#1:800\n307#1:810\n307#1:825\n103#1:406,14\n120#1:427,14\n128#1:452,14\n135#1:477,14\n140#1:502,14\n155#1:527,14\n164#1:552,14\n172#1:577,14\n185#1:602,14\n211#1:623,14\n234#1:644,14\n245#1:665,14\n255#1:686,14\n263#1:711,14\n274#1:736,14\n286#1:761,14\n295#1:786,14\n307#1:811,14\n*E\n"})
public final class AppNavigationGraphKt {
    private static final ProvidableCompositionLocal<Boolean> LocalAppReady = CompositionLocalKt.compositionLocalOf$default(null, AppNavigationGraphKt::LocalAppReady$lambda$0, (int)1, null);
    private static final ProvidableCompositionLocal<Boolean> LocalStartSplashAnimation = CompositionLocalKt.compositionLocalOf$default(null, AppNavigationGraphKt::LocalStartSplashAnimation$lambda$0, (int)1, null);
    private static final Module appNavigationModule = ModuleDSLKt.module$default((boolean)false, AppNavigationGraphKt::appNavigationModule$lambda$0, (int)1, null);

    public static final ProvidableCompositionLocal<Boolean> getLocalAppReady() {
        return LocalAppReady;
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalStartSplashAnimation() {
        return LocalStartSplashAnimation;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1175195981, startOffset=4421, endOffset=4949)
    private static final void PlayerResetSingletonsOnDispose(AppNavigator navigator, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(1175195981);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)navigator) : $composer.changedInstance((Object)navigator)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            void var3_3;
            Object object2;
            Object value$iv$iv;
            Object $this$cache$iv$iv;
            Object object3;
            void $this$cache$iv$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1175195981, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.PlayerResetSingletonsOnDispose (AppNavigationGraph.kt:79)");
            }
            Object $composer$iv = $composer;
            Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
            Composer composer = $composer$iv;
            boolean invalid$iv$iv22 = $composer$iv.changed(null) | $composer$iv.changed((Object)scope$iv);
            Object it$iv$iv = $this$cache$iv$iv2.rememberedValue();
            if (invalid$iv$iv22 || it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv2 = Scope.get$default((Scope)scope$iv, (KClass)Reflection.getOrCreateKotlinClass(AdManager.class), null, null, (int)4, null);
                $this$cache$iv$iv2.updateRememberedValue(value$iv$iv2);
                object3 = value$iv$iv2;
            } else {
                object3 = it$iv$iv;
            }
            $composer$iv = object3;
            Object invalid$iv$iv22 = object3;
            AdManager adManager = (AdManager)object3;
            Composer $composer$iv2 = $composer;
            Scope scope$iv2 = KoinApplicationKt.currentKoinScope((Composer)$composer$iv2, (int)0);
            invalid$iv$iv22 = $composer$iv2;
            boolean invalid$iv$iv = $composer$iv2.changed(null) | $composer$iv2.changed((Object)scope$iv2);
            Object it$iv$iv2 = $this$cache$iv$iv.rememberedValue();
            if (invalid$iv$iv || it$iv$iv2 == Composer.Companion.getEmpty()) {
                value$iv$iv = Scope.get$default((Scope)scope$iv2, (KClass)Reflection.getOrCreateKotlinClass(PlatformPlayer.class), null, null, (int)4, null);
                $this$cache$iv$iv.updateRememberedValue(value$iv$iv);
                object2 = value$iv$iv;
            } else {
                object2 = it$iv$iv2;
            }
            $this$cache$iv$iv = object2;
            $this$cache$iv$iv = object2;
            PlatformPlayer platformPlayer = (PlatformPlayer)object2;
            Unit unit = Unit.INSTANCE;
            value$iv$iv = $composer;
            boolean invalid$iv = (($dirty & 0xE) == 4 || (var3_3 & 8) != 0 && $composer.changedInstance((Object)navigator)) | $composer.changedInstance((Object)adManager) | $composer.changedInstance((Object)platformPlayer);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Unit unit2;
                unit = unit2 = unit;
                Function1 value$iv = arg_0 -> AppNavigationGraphKt.PlayerResetSingletonsOnDispose$lambda$0$0(navigator, adManager, platformPlayer, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Function1 function1 = (Function1)object;
            EffectsKt.DisposableEffect((Object)unit, (Function1)function1, (Composer)$composer, (int)6);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            AppNavigator appNavigator;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AppNavigationGraphKt.PlayerResetSingletonsOnDispose$lambda$1(appNavigator, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    public static final Module getAppNavigationModule() {
        return appNavigationModule;
    }

    private static /* synthetic */ void getAppNavigationModule$annotations() {
    }

    private static final Map<String, Object> bottomSheetMetadata() {
        return MapsKt.plus((Map)NavDisplay.INSTANCE.transitionSpec(AppNavigationGraphKt::bottomSheetMetadata$lambda$0), (Map)NavDisplay.INSTANCE.popTransitionSpec(AppNavigationGraphKt::bottomSheetMetadata$lambda$1));
    }

    private static final boolean LocalAppReady$lambda$0() {
        return true;
    }

    private static final boolean LocalStartSplashAnimation$lambda$0() {
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private static final DisposableEffectResult PlayerResetSingletonsOnDispose$lambda$0$0(AppNavigator $navigator, AdManager $adManager, PlatformPlayer $platformPlayer, DisposableEffectScope $this$DisposableEffect) {
        void var2_2;
        void var1_1;
        AppNavigator appNavigator;
        Intrinsics.checkNotNullParameter((Object)$this$DisposableEffect, (String)"$this$DisposableEffect");
        return new DisposableEffectResult(appNavigator, (AdManager)var1_1, (PlatformPlayer)var2_2){
            private /* synthetic */ AppNavigator $navigator$inlined;
            private /* synthetic */ AdManager $adManager$inlined;
            private /* synthetic */ PlatformPlayer $platformPlayer$inlined;
            {
                this.$navigator$inlined = appNavigator;
                this.$adManager$inlined = adManager;
                this.$platformPlayer$inlined = platformPlayer;
            }

            public final void dispose() {
                if (!this.$navigator$inlined.containsDestination((Function1<? super NavKey, Boolean>)((Function1)PlayerResetSingletonsOnDispose.1.1.1.1.INSTANCE))) {
                    AdManager.reset$default$3ee082ea(this.$adManager$inlined, null, 1);
                    PlayerSessionPreferences.INSTANCE.reset();
                    this.$platformPlayer$inlined.setPlaybackSpeed(1.0f);
                    this.$platformPlayer$inlined.stop();
                }
            }
        };
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerResetSingletonsOnDispose$lambda$1(AppNavigator $navigator, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        AppNavigationGraphKt.PlayerResetSingletonsOnDispose($navigator, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    private static final ContentTransform appNavigationModule$lambda$0$0$0(AnimatedContentTransitionScope $this$transitionSpec) {
        Intrinsics.checkNotNullParameter((Object)$this$transitionSpec, (String)"$this$transitionSpec");
        return AnimatedContentKt.togetherWith((EnterTransition)EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)220, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null), (ExitTransition)EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)220, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null));
    }

    private static final ContentTransform appNavigationModule$lambda$0$0$1(AnimatedContentTransitionScope $this$transitionSpec) {
        Intrinsics.checkNotNullParameter((Object)$this$transitionSpec, (String)"$this$transitionSpec");
        return AnimatedContentKt.togetherWith((EnterTransition)EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)400, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null), (ExitTransition)EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)400, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null));
    }

    private static final ContentTransform appNavigationModule$lambda$0$0$2(AnimatedContentTransitionScope $this$popTransitionSpec) {
        Intrinsics.checkNotNullParameter((Object)$this$popTransitionSpec, (String)"$this$popTransitionSpec");
        return AnimatedContentKt.togetherWith((EnterTransition)EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)400, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null), (ExitTransition)EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)400, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null));
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit appNavigationModule$lambda$0(Module $this$module) {
        void var1_1;
        Module module;
        void var2_2;
        ScopeDSL $this$navigation$iv;
        Kind kind$iv$iv$iv;
        void definition$iv$iv$iv;
        Qualifier qualifier$iv$iv$iv;
        ScopeDSL $this$navigation_u24default$iv;
        Module this_$iv;
        ScopeDSL $this$appNavigationModule_u24lambda_u240_u240;
        Intrinsics.checkNotNullParameter((Object)$this$module, (String)"$this$module");
        TypeQualifier qualifier$iv = new TypeQualifier(Reflection.getOrCreateKotlinClass(AppNavigationScope.class));
        ScopeDSL scopeDSL = $this$appNavigationModule_u24lambda_u240_u240 = new ScopeDSL((Qualifier)qualifier$iv, this_$iv);
        Function2 definition$iv = ComposableSingletons$AppNavigationGraphKt.INSTANCE.getLambda$569744195$KawaiiAnimesKMP_composeApp();
        Map metadata$iv = MapsKt.emptyMap();
        Qualifier qualifier = (Qualifier)new TypeQualifier(Reflection.getOrCreateKotlinClass(SplashKey.class));
        definition$iv = (Function2)new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>(metadata$iv, definition$iv){
            private /* synthetic */ Map $metadata;
            private /* synthetic */ Function4 $definition;
            {
                void var2_2;
                void var1_1;
                this.$metadata = var1_1;
                this.$definition = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
                return (Function1)new Function1<EntryProviderScope<Object>, Unit>(this.$metadata, this.$definition, (Scope)var1_1){
                    private /* synthetic */ Map $metadata;
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$metadata = var1_1;
                        this.$definition = var2_2;
                        this.$scope = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(EntryProviderScope<Object> $this$_scopedInstanceFactory) {
                        void var3_3;
                        void var1_1;
                        Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                        Map map2 = this.$metadata;
                        Function3 content$iv = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-557655062, (boolean)true, (Object)new Function3<SplashKey, Composer, Integer, Unit>(this.$definition, this.$scope){
                            private /* synthetic */ Function4 $definition;
                            private /* synthetic */ Scope $scope;
                            {
                                void var2_2;
                                void var1_1;
                                this.$definition = var1_1;
                                this.$scope = var2_2;
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            @FunctionKeyMeta(key=-557655062, startOffset=2567, endOffset=2596)
                            @Composable
                            private void invoke(Object t, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    void var3_3;
                                    $dirty |= ((var3_3 & 8) == 0 ? $composer.changed(t) : $composer.changedInstance(t)) ? 4 : 2;
                                }
                                if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                    void var1_1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-557655062, (int)$dirty, (int)-1, (String)"org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                                    }
                                    this.$definition.invoke((Object)this.$scope, (Object)var1_1, (Object)$composer, (Object)(0x70 & $dirty << 3));
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var2_2;
                                    var2_2.skipToGroupEnd();
                                }
                            }
                        });
                        Function1 clazzContentKey$iv = appNavigationModule$lambda$0$0$$inlined$navigation$default$1$1$2.INSTANCE;
                        var1_1.addEntryProvider(Reflection.getOrCreateKotlinClass(SplashKey.class), clazzContentKey$iv, map2, (Function3)var3_3);
                    }
                };
            }
        };
        Qualifier scopeQualifier$iv$iv = $this$navigation_u24default$iv.getScopeQualifier();
        Kind kind = Kind.Scoped;
        Object scopeQualifier$iv$iv$iv = scopeQualifier$iv$iv;
        List secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv$iv, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        ScopedInstanceFactory def$iv = new ScopedInstanceFactory(def$iv$iv, false, 2, null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType((InstanceFactory)def$iv);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), (InstanceFactory)def$iv);
        $this$navigation_u24default$iv = $this$appNavigationModule_u24lambda_u240_u240;
        scopeQualifier$iv$iv$iv = NavDisplay.INSTANCE.transitionSpec(AppNavigationGraphKt::appNavigationModule$lambda$0$0$0);
        definition$iv = ComposableSingletons$AppNavigationGraphKt.INSTANCE.getLambda$215675956$KawaiiAnimesKMP_composeApp();
        qualifier$iv$iv$iv = (Qualifier)new TypeQualifier(Reflection.getOrCreateKotlinClass(HomeKey.class));
        definition$iv = (Function2)new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>(metadata$iv, definition$iv){
            private /* synthetic */ Map $metadata;
            private /* synthetic */ Function4 $definition;
            {
                void var2_2;
                void var1_1;
                this.$metadata = var1_1;
                this.$definition = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
                return (Function1)new Function1<EntryProviderScope<Object>, Unit>(this.$metadata, this.$definition, (Scope)var1_1){
                    private /* synthetic */ Map $metadata;
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$metadata = var1_1;
                        this.$definition = var2_2;
                        this.$scope = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(EntryProviderScope<Object> $this$_scopedInstanceFactory) {
                        void var3_3;
                        void var1_1;
                        Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                        Map map2 = this.$metadata;
                        Function3 content$iv = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-557655062, (boolean)true, (Object)new Function3<HomeKey, Composer, Integer, Unit>(this.$definition, this.$scope){
                            private /* synthetic */ Function4 $definition;
                            private /* synthetic */ Scope $scope;
                            {
                                void var2_2;
                                void var1_1;
                                this.$definition = var1_1;
                                this.$scope = var2_2;
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            @FunctionKeyMeta(key=-557655062, startOffset=2567, endOffset=2596)
                            @Composable
                            private void invoke(Object t, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    void var3_3;
                                    $dirty |= ((var3_3 & 8) == 0 ? $composer.changed(t) : $composer.changedInstance(t)) ? 4 : 2;
                                }
                                if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                    void var1_1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-557655062, (int)$dirty, (int)-1, (String)"org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                                    }
                                    this.$definition.invoke((Object)this.$scope, (Object)var1_1, (Object)$composer, (Object)(0x70 & $dirty << 3));
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var2_2;
                                    var2_2.skipToGroupEnd();
                                }
                            }
                        });
                        Function1 clazzContentKey$iv = appNavigationModule$lambda$0$0$$inlined$navigation$1$1$2.INSTANCE;
                        var1_1.addEntryProvider(Reflection.getOrCreateKotlinClass(HomeKey.class), clazzContentKey$iv, map2, (Function3)var3_3);
                    }
                };
            }
        };
        scopeQualifier$iv$iv = $this$navigation$iv.getScopeQualifier();
        kind$iv$iv$iv = Kind.Scoped;
        scopeQualifier$iv$iv$iv = scopeQualifier$iv$iv;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv$iv, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        def$iv = new ScopedInstanceFactory(def$iv$iv, false, 2, null);
        $this$navigation$iv.getModule().indexPrimaryType((InstanceFactory)def$iv);
        new KoinDefinition($this$navigation$iv.getModule(), (InstanceFactory)def$iv);
        $this$navigation$iv = $this$appNavigationModule_u24lambda_u240_u240;
        definition$iv = ComposableSingletons$AppNavigationGraphKt.INSTANCE.getLambda$-1441444329$KawaiiAnimesKMP_composeApp();
        metadata$iv = MapsKt.emptyMap();
        qualifier$iv$iv$iv = (Qualifier)new TypeQualifier(Reflection.getOrCreateKotlinClass(AnimeDetailKey.class));
        definition$iv = (Function2)new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>(metadata$iv, definition$iv){
            private /* synthetic */ Map $metadata;
            private /* synthetic */ Function4 $definition;
            {
                void var2_2;
                void var1_1;
                this.$metadata = var1_1;
                this.$definition = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
                return (Function1)new Function1<EntryProviderScope<Object>, Unit>(this.$metadata, this.$definition, (Scope)var1_1){
                    private /* synthetic */ Map $metadata;
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$metadata = var1_1;
                        this.$definition = var2_2;
                        this.$scope = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(EntryProviderScope<Object> $this$_scopedInstanceFactory) {
                        void var3_3;
                        void var1_1;
                        Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                        Map map2 = this.$metadata;
                        Function3 content$iv = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-557655062, (boolean)true, (Object)new Function3<AnimeDetailKey, Composer, Integer, Unit>(this.$definition, this.$scope){
                            private /* synthetic */ Function4 $definition;
                            private /* synthetic */ Scope $scope;
                            {
                                void var2_2;
                                void var1_1;
                                this.$definition = var1_1;
                                this.$scope = var2_2;
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            @FunctionKeyMeta(key=-557655062, startOffset=2567, endOffset=2596)
                            @Composable
                            private void invoke(Object t, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    void var3_3;
                                    $dirty |= ((var3_3 & 8) == 0 ? $composer.changed(t) : $composer.changedInstance(t)) ? 4 : 2;
                                }
                                if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                    void var1_1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-557655062, (int)$dirty, (int)-1, (String)"org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                                    }
                                    this.$definition.invoke((Object)this.$scope, (Object)var1_1, (Object)$composer, (Object)(0x70 & $dirty << 3));
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var2_2;
                                    var2_2.skipToGroupEnd();
                                }
                            }
                        });
                        Function1 clazzContentKey$iv = appNavigationModule$lambda$0$0$$inlined$navigation$default$2$1$2.INSTANCE;
                        var1_1.addEntryProvider(Reflection.getOrCreateKotlinClass(AnimeDetailKey.class), clazzContentKey$iv, map2, (Function3)var3_3);
                    }
                };
            }
        };
        scopeQualifier$iv$iv = $this$navigation_u24default$iv.getScopeQualifier();
        kind$iv$iv$iv = Kind.Scoped;
        scopeQualifier$iv$iv$iv = scopeQualifier$iv$iv;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv$iv, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        def$iv = new ScopedInstanceFactory(def$iv$iv, false, 2, null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType((InstanceFactory)def$iv);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), (InstanceFactory)def$iv);
        $this$navigation_u24default$iv = $this$appNavigationModule_u24lambda_u240_u240;
        definition$iv = ComposableSingletons$AppNavigationGraphKt.INSTANCE.getLambda$285625171$KawaiiAnimesKMP_composeApp();
        metadata$iv = MapsKt.emptyMap();
        qualifier$iv$iv$iv = (Qualifier)new TypeQualifier(Reflection.getOrCreateKotlinClass(NotificationsKey.class));
        definition$iv = (Function2)new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>(metadata$iv, definition$iv){
            private /* synthetic */ Map $metadata;
            private /* synthetic */ Function4 $definition;
            {
                void var2_2;
                void var1_1;
                this.$metadata = var1_1;
                this.$definition = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
                return (Function1)new Function1<EntryProviderScope<Object>, Unit>(this.$metadata, this.$definition, (Scope)var1_1){
                    private /* synthetic */ Map $metadata;
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$metadata = var1_1;
                        this.$definition = var2_2;
                        this.$scope = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(EntryProviderScope<Object> $this$_scopedInstanceFactory) {
                        void var3_3;
                        void var1_1;
                        Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                        Map map2 = this.$metadata;
                        Function3 content$iv = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-557655062, (boolean)true, (Object)new Function3<NotificationsKey, Composer, Integer, Unit>(this.$definition, this.$scope){
                            private /* synthetic */ Function4 $definition;
                            private /* synthetic */ Scope $scope;
                            {
                                void var2_2;
                                void var1_1;
                                this.$definition = var1_1;
                                this.$scope = var2_2;
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            @FunctionKeyMeta(key=-557655062, startOffset=2567, endOffset=2596)
                            @Composable
                            private void invoke(Object t, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    void var3_3;
                                    $dirty |= ((var3_3 & 8) == 0 ? $composer.changed(t) : $composer.changedInstance(t)) ? 4 : 2;
                                }
                                if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                    void var1_1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-557655062, (int)$dirty, (int)-1, (String)"org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                                    }
                                    this.$definition.invoke((Object)this.$scope, (Object)var1_1, (Object)$composer, (Object)(0x70 & $dirty << 3));
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var2_2;
                                    var2_2.skipToGroupEnd();
                                }
                            }
                        });
                        Function1 clazzContentKey$iv = appNavigationModule$lambda$0$0$$inlined$navigation$default$3$1$2.INSTANCE;
                        var1_1.addEntryProvider(Reflection.getOrCreateKotlinClass(NotificationsKey.class), clazzContentKey$iv, map2, (Function3)var3_3);
                    }
                };
            }
        };
        scopeQualifier$iv$iv = $this$navigation_u24default$iv.getScopeQualifier();
        kind$iv$iv$iv = Kind.Scoped;
        scopeQualifier$iv$iv$iv = scopeQualifier$iv$iv;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv$iv, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        def$iv = new ScopedInstanceFactory(def$iv$iv, false, 2, null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType((InstanceFactory)def$iv);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), (InstanceFactory)def$iv);
        $this$navigation_u24default$iv = $this$appNavigationModule_u24lambda_u240_u240;
        definition$iv = ComposableSingletons$AppNavigationGraphKt.INSTANCE.getLambda$-587710552$KawaiiAnimesKMP_composeApp();
        metadata$iv = MapsKt.emptyMap();
        qualifier$iv$iv$iv = (Qualifier)new TypeQualifier(Reflection.getOrCreateKotlinClass(AnimeListKey.class));
        definition$iv = (Function2)new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>(metadata$iv, definition$iv){
            private /* synthetic */ Map $metadata;
            private /* synthetic */ Function4 $definition;
            {
                void var2_2;
                void var1_1;
                this.$metadata = var1_1;
                this.$definition = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
                return (Function1)new Function1<EntryProviderScope<Object>, Unit>(this.$metadata, this.$definition, (Scope)var1_1){
                    private /* synthetic */ Map $metadata;
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$metadata = var1_1;
                        this.$definition = var2_2;
                        this.$scope = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(EntryProviderScope<Object> $this$_scopedInstanceFactory) {
                        void var3_3;
                        void var1_1;
                        Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                        Map map2 = this.$metadata;
                        Function3 content$iv = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-557655062, (boolean)true, (Object)new Function3<AnimeListKey, Composer, Integer, Unit>(this.$definition, this.$scope){
                            private /* synthetic */ Function4 $definition;
                            private /* synthetic */ Scope $scope;
                            {
                                void var2_2;
                                void var1_1;
                                this.$definition = var1_1;
                                this.$scope = var2_2;
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            @FunctionKeyMeta(key=-557655062, startOffset=2567, endOffset=2596)
                            @Composable
                            private void invoke(Object t, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    void var3_3;
                                    $dirty |= ((var3_3 & 8) == 0 ? $composer.changed(t) : $composer.changedInstance(t)) ? 4 : 2;
                                }
                                if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                    void var1_1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-557655062, (int)$dirty, (int)-1, (String)"org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                                    }
                                    this.$definition.invoke((Object)this.$scope, (Object)var1_1, (Object)$composer, (Object)(0x70 & $dirty << 3));
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var2_2;
                                    var2_2.skipToGroupEnd();
                                }
                            }
                        });
                        Function1 clazzContentKey$iv = appNavigationModule$lambda$0$0$$inlined$navigation$default$4$1$2.INSTANCE;
                        var1_1.addEntryProvider(Reflection.getOrCreateKotlinClass(AnimeListKey.class), clazzContentKey$iv, map2, (Function3)var3_3);
                    }
                };
            }
        };
        scopeQualifier$iv$iv = $this$navigation_u24default$iv.getScopeQualifier();
        kind$iv$iv$iv = Kind.Scoped;
        scopeQualifier$iv$iv$iv = scopeQualifier$iv$iv;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv$iv, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        def$iv = new ScopedInstanceFactory(def$iv$iv, false, 2, null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType((InstanceFactory)def$iv);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), (InstanceFactory)def$iv);
        $this$navigation_u24default$iv = $this$appNavigationModule_u24lambda_u240_u240;
        definition$iv = ComposableSingletons$AppNavigationGraphKt.INSTANCE.getLambda$1124230513$KawaiiAnimesKMP_composeApp();
        metadata$iv = MapsKt.emptyMap();
        qualifier$iv$iv$iv = (Qualifier)new TypeQualifier(Reflection.getOrCreateKotlinClass(CalendarKey.class));
        definition$iv = (Function2)new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>(metadata$iv, definition$iv){
            private /* synthetic */ Map $metadata;
            private /* synthetic */ Function4 $definition;
            {
                void var2_2;
                void var1_1;
                this.$metadata = var1_1;
                this.$definition = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
                return (Function1)new Function1<EntryProviderScope<Object>, Unit>(this.$metadata, this.$definition, (Scope)var1_1){
                    private /* synthetic */ Map $metadata;
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$metadata = var1_1;
                        this.$definition = var2_2;
                        this.$scope = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(EntryProviderScope<Object> $this$_scopedInstanceFactory) {
                        void var3_3;
                        void var1_1;
                        Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                        Map map2 = this.$metadata;
                        Function3 content$iv = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-557655062, (boolean)true, (Object)new Function3<CalendarKey, Composer, Integer, Unit>(this.$definition, this.$scope){
                            private /* synthetic */ Function4 $definition;
                            private /* synthetic */ Scope $scope;
                            {
                                void var2_2;
                                void var1_1;
                                this.$definition = var1_1;
                                this.$scope = var2_2;
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            @FunctionKeyMeta(key=-557655062, startOffset=2567, endOffset=2596)
                            @Composable
                            private void invoke(Object t, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    void var3_3;
                                    $dirty |= ((var3_3 & 8) == 0 ? $composer.changed(t) : $composer.changedInstance(t)) ? 4 : 2;
                                }
                                if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                    void var1_1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-557655062, (int)$dirty, (int)-1, (String)"org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                                    }
                                    this.$definition.invoke((Object)this.$scope, (Object)var1_1, (Object)$composer, (Object)(0x70 & $dirty << 3));
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var2_2;
                                    var2_2.skipToGroupEnd();
                                }
                            }
                        });
                        Function1 clazzContentKey$iv = appNavigationModule$lambda$0$0$$inlined$navigation$default$5$1$2.INSTANCE;
                        var1_1.addEntryProvider(Reflection.getOrCreateKotlinClass(CalendarKey.class), clazzContentKey$iv, map2, (Function3)var3_3);
                    }
                };
            }
        };
        scopeQualifier$iv$iv = $this$navigation_u24default$iv.getScopeQualifier();
        kind$iv$iv$iv = Kind.Scoped;
        scopeQualifier$iv$iv$iv = scopeQualifier$iv$iv;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv$iv, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        def$iv = new ScopedInstanceFactory(def$iv$iv, false, 2, null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType((InstanceFactory)def$iv);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), (InstanceFactory)def$iv);
        $this$navigation_u24default$iv = $this$appNavigationModule_u24lambda_u240_u240;
        definition$iv = ComposableSingletons$AppNavigationGraphKt.INSTANCE.getLambda$-1616155611$KawaiiAnimesKMP_composeApp();
        metadata$iv = MapsKt.emptyMap();
        qualifier$iv$iv$iv = (Qualifier)new TypeQualifier(Reflection.getOrCreateKotlinClass(DebugKey.class));
        definition$iv = (Function2)new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>(metadata$iv, definition$iv){
            private /* synthetic */ Map $metadata;
            private /* synthetic */ Function4 $definition;
            {
                void var2_2;
                void var1_1;
                this.$metadata = var1_1;
                this.$definition = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
                return (Function1)new Function1<EntryProviderScope<Object>, Unit>(this.$metadata, this.$definition, (Scope)var1_1){
                    private /* synthetic */ Map $metadata;
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$metadata = var1_1;
                        this.$definition = var2_2;
                        this.$scope = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(EntryProviderScope<Object> $this$_scopedInstanceFactory) {
                        void var3_3;
                        void var1_1;
                        Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                        Map map2 = this.$metadata;
                        Function3 content$iv = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-557655062, (boolean)true, (Object)new Function3<DebugKey, Composer, Integer, Unit>(this.$definition, this.$scope){
                            private /* synthetic */ Function4 $definition;
                            private /* synthetic */ Scope $scope;
                            {
                                void var2_2;
                                void var1_1;
                                this.$definition = var1_1;
                                this.$scope = var2_2;
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            @FunctionKeyMeta(key=-557655062, startOffset=2567, endOffset=2596)
                            @Composable
                            private void invoke(Object t, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    void var3_3;
                                    $dirty |= ((var3_3 & 8) == 0 ? $composer.changed(t) : $composer.changedInstance(t)) ? 4 : 2;
                                }
                                if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                    void var1_1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-557655062, (int)$dirty, (int)-1, (String)"org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                                    }
                                    this.$definition.invoke((Object)this.$scope, (Object)var1_1, (Object)$composer, (Object)(0x70 & $dirty << 3));
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var2_2;
                                    var2_2.skipToGroupEnd();
                                }
                            }
                        });
                        Function1 clazzContentKey$iv = appNavigationModule$lambda$0$0$$inlined$navigation$default$6$1$2.INSTANCE;
                        var1_1.addEntryProvider(Reflection.getOrCreateKotlinClass(DebugKey.class), clazzContentKey$iv, map2, (Function3)var3_3);
                    }
                };
            }
        };
        scopeQualifier$iv$iv = $this$navigation_u24default$iv.getScopeQualifier();
        kind$iv$iv$iv = Kind.Scoped;
        scopeQualifier$iv$iv$iv = scopeQualifier$iv$iv;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv$iv, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        def$iv = new ScopedInstanceFactory(def$iv$iv, false, 2, null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType((InstanceFactory)def$iv);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), (InstanceFactory)def$iv);
        $this$navigation_u24default$iv = $this$appNavigationModule_u24lambda_u240_u240;
        definition$iv = ComposableSingletons$AppNavigationGraphKt.INSTANCE.getLambda$-81587883$KawaiiAnimesKMP_composeApp();
        metadata$iv = MapsKt.emptyMap();
        qualifier$iv$iv$iv = (Qualifier)new TypeQualifier(Reflection.getOrCreateKotlinClass(EpisodesKey.class));
        definition$iv = (Function2)new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>(metadata$iv, definition$iv){
            private /* synthetic */ Map $metadata;
            private /* synthetic */ Function4 $definition;
            {
                void var2_2;
                void var1_1;
                this.$metadata = var1_1;
                this.$definition = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
                return (Function1)new Function1<EntryProviderScope<Object>, Unit>(this.$metadata, this.$definition, (Scope)var1_1){
                    private /* synthetic */ Map $metadata;
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$metadata = var1_1;
                        this.$definition = var2_2;
                        this.$scope = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(EntryProviderScope<Object> $this$_scopedInstanceFactory) {
                        void var3_3;
                        void var1_1;
                        Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                        Map map2 = this.$metadata;
                        Function3 content$iv = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-557655062, (boolean)true, (Object)new Function3<EpisodesKey, Composer, Integer, Unit>(this.$definition, this.$scope){
                            private /* synthetic */ Function4 $definition;
                            private /* synthetic */ Scope $scope;
                            {
                                void var2_2;
                                void var1_1;
                                this.$definition = var1_1;
                                this.$scope = var2_2;
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            @FunctionKeyMeta(key=-557655062, startOffset=2567, endOffset=2596)
                            @Composable
                            private void invoke(Object t, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    void var3_3;
                                    $dirty |= ((var3_3 & 8) == 0 ? $composer.changed(t) : $composer.changedInstance(t)) ? 4 : 2;
                                }
                                if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                    void var1_1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-557655062, (int)$dirty, (int)-1, (String)"org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                                    }
                                    this.$definition.invoke((Object)this.$scope, (Object)var1_1, (Object)$composer, (Object)(0x70 & $dirty << 3));
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var2_2;
                                    var2_2.skipToGroupEnd();
                                }
                            }
                        });
                        Function1 clazzContentKey$iv = appNavigationModule$lambda$0$0$$inlined$navigation$default$7$1$2.INSTANCE;
                        var1_1.addEntryProvider(Reflection.getOrCreateKotlinClass(EpisodesKey.class), clazzContentKey$iv, map2, (Function3)var3_3);
                    }
                };
            }
        };
        scopeQualifier$iv$iv = $this$navigation_u24default$iv.getScopeQualifier();
        kind$iv$iv$iv = Kind.Scoped;
        scopeQualifier$iv$iv$iv = scopeQualifier$iv$iv;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv$iv, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        def$iv = new ScopedInstanceFactory(def$iv$iv, false, 2, null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType((InstanceFactory)def$iv);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), (InstanceFactory)def$iv);
        $this$navigation_u24default$iv = $this$appNavigationModule_u24lambda_u240_u240;
        definition$iv = ComposableSingletons$AppNavigationGraphKt.INSTANCE.getLambda$-632403198$KawaiiAnimesKMP_composeApp();
        metadata$iv = MapsKt.emptyMap();
        qualifier$iv$iv$iv = (Qualifier)new TypeQualifier(Reflection.getOrCreateKotlinClass(LanguageSelectionKey.class));
        definition$iv = (Function2)new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>(metadata$iv, definition$iv){
            private /* synthetic */ Map $metadata;
            private /* synthetic */ Function4 $definition;
            {
                void var2_2;
                void var1_1;
                this.$metadata = var1_1;
                this.$definition = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
                return (Function1)new Function1<EntryProviderScope<Object>, Unit>(this.$metadata, this.$definition, (Scope)var1_1){
                    private /* synthetic */ Map $metadata;
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$metadata = var1_1;
                        this.$definition = var2_2;
                        this.$scope = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(EntryProviderScope<Object> $this$_scopedInstanceFactory) {
                        void var3_3;
                        void var1_1;
                        Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                        Map map2 = this.$metadata;
                        Function3 content$iv = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-557655062, (boolean)true, (Object)new Function3<LanguageSelectionKey, Composer, Integer, Unit>(this.$definition, this.$scope){
                            private /* synthetic */ Function4 $definition;
                            private /* synthetic */ Scope $scope;
                            {
                                void var2_2;
                                void var1_1;
                                this.$definition = var1_1;
                                this.$scope = var2_2;
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            @FunctionKeyMeta(key=-557655062, startOffset=2567, endOffset=2596)
                            @Composable
                            private void invoke(Object t, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    void var3_3;
                                    $dirty |= ((var3_3 & 8) == 0 ? $composer.changed(t) : $composer.changedInstance(t)) ? 4 : 2;
                                }
                                if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                    void var1_1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-557655062, (int)$dirty, (int)-1, (String)"org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                                    }
                                    this.$definition.invoke((Object)this.$scope, (Object)var1_1, (Object)$composer, (Object)(0x70 & $dirty << 3));
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var2_2;
                                    var2_2.skipToGroupEnd();
                                }
                            }
                        });
                        Function1 clazzContentKey$iv = appNavigationModule$lambda$0$0$$inlined$navigation$default$8$1$2.INSTANCE;
                        var1_1.addEntryProvider(Reflection.getOrCreateKotlinClass(LanguageSelectionKey.class), clazzContentKey$iv, map2, (Function3)var3_3);
                    }
                };
            }
        };
        scopeQualifier$iv$iv = $this$navigation_u24default$iv.getScopeQualifier();
        kind$iv$iv$iv = Kind.Scoped;
        scopeQualifier$iv$iv$iv = scopeQualifier$iv$iv;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv$iv, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        def$iv = new ScopedInstanceFactory(def$iv$iv, false, 2, null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType((InstanceFactory)def$iv);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), (InstanceFactory)def$iv);
        $this$navigation_u24default$iv = $this$appNavigationModule_u24lambda_u240_u240;
        scopeQualifier$iv$iv$iv = MapsKt.plus((Map)NavDisplay.INSTANCE.transitionSpec(AppNavigationGraphKt::appNavigationModule$lambda$0$0$1), (Map)NavDisplay.INSTANCE.popTransitionSpec(AppNavigationGraphKt::appNavigationModule$lambda$0$0$2));
        definition$iv = ComposableSingletons$AppNavigationGraphKt.INSTANCE.getLambda$-1335520470$KawaiiAnimesKMP_composeApp();
        qualifier$iv$iv$iv = (Qualifier)new TypeQualifier(Reflection.getOrCreateKotlinClass(PlayerKey.class));
        definition$iv = (Function2)new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>(metadata$iv, definition$iv){
            private /* synthetic */ Map $metadata;
            private /* synthetic */ Function4 $definition;
            {
                void var2_2;
                void var1_1;
                this.$metadata = var1_1;
                this.$definition = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
                return (Function1)new Function1<EntryProviderScope<Object>, Unit>(this.$metadata, this.$definition, (Scope)var1_1){
                    private /* synthetic */ Map $metadata;
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$metadata = var1_1;
                        this.$definition = var2_2;
                        this.$scope = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(EntryProviderScope<Object> $this$_scopedInstanceFactory) {
                        void var3_3;
                        void var1_1;
                        Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                        Map map2 = this.$metadata;
                        Function3 content$iv = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-557655062, (boolean)true, (Object)new Function3<PlayerKey, Composer, Integer, Unit>(this.$definition, this.$scope){
                            private /* synthetic */ Function4 $definition;
                            private /* synthetic */ Scope $scope;
                            {
                                void var2_2;
                                void var1_1;
                                this.$definition = var1_1;
                                this.$scope = var2_2;
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            @FunctionKeyMeta(key=-557655062, startOffset=2567, endOffset=2596)
                            @Composable
                            private void invoke(Object t, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    void var3_3;
                                    $dirty |= ((var3_3 & 8) == 0 ? $composer.changed(t) : $composer.changedInstance(t)) ? 4 : 2;
                                }
                                if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                    void var1_1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-557655062, (int)$dirty, (int)-1, (String)"org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                                    }
                                    this.$definition.invoke((Object)this.$scope, (Object)var1_1, (Object)$composer, (Object)(0x70 & $dirty << 3));
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var2_2;
                                    var2_2.skipToGroupEnd();
                                }
                            }
                        });
                        Function1 clazzContentKey$iv = appNavigationModule$lambda$0$0$$inlined$navigation$2$1$2.INSTANCE;
                        var1_1.addEntryProvider(Reflection.getOrCreateKotlinClass(PlayerKey.class), clazzContentKey$iv, map2, (Function3)var3_3);
                    }
                };
            }
        };
        scopeQualifier$iv$iv = $this$navigation$iv.getScopeQualifier();
        kind$iv$iv$iv = Kind.Scoped;
        scopeQualifier$iv$iv$iv = scopeQualifier$iv$iv;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv$iv, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        def$iv = new ScopedInstanceFactory(def$iv$iv, false, 2, null);
        $this$navigation$iv.getModule().indexPrimaryType((InstanceFactory)def$iv);
        new KoinDefinition($this$navigation$iv.getModule(), (InstanceFactory)def$iv);
        $this$navigation$iv = $this$appNavigationModule_u24lambda_u240_u240;
        scopeQualifier$iv$iv$iv = AppNavigationGraphKt.bottomSheetMetadata();
        definition$iv = ComposableSingletons$AppNavigationGraphKt.INSTANCE.getLambda$1819718836$KawaiiAnimesKMP_composeApp();
        qualifier$iv$iv$iv = (Qualifier)new TypeQualifier(Reflection.getOrCreateKotlinClass(LoginKey.class));
        definition$iv = (Function2)new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>(metadata$iv, definition$iv){
            private /* synthetic */ Map $metadata;
            private /* synthetic */ Function4 $definition;
            {
                void var2_2;
                void var1_1;
                this.$metadata = var1_1;
                this.$definition = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
                return (Function1)new Function1<EntryProviderScope<Object>, Unit>(this.$metadata, this.$definition, (Scope)var1_1){
                    private /* synthetic */ Map $metadata;
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$metadata = var1_1;
                        this.$definition = var2_2;
                        this.$scope = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(EntryProviderScope<Object> $this$_scopedInstanceFactory) {
                        void var3_3;
                        void var1_1;
                        Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                        Map map2 = this.$metadata;
                        Function3 content$iv = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-557655062, (boolean)true, (Object)new Function3<LoginKey, Composer, Integer, Unit>(this.$definition, this.$scope){
                            private /* synthetic */ Function4 $definition;
                            private /* synthetic */ Scope $scope;
                            {
                                void var2_2;
                                void var1_1;
                                this.$definition = var1_1;
                                this.$scope = var2_2;
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            @FunctionKeyMeta(key=-557655062, startOffset=2567, endOffset=2596)
                            @Composable
                            private void invoke(Object t, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    void var3_3;
                                    $dirty |= ((var3_3 & 8) == 0 ? $composer.changed(t) : $composer.changedInstance(t)) ? 4 : 2;
                                }
                                if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                    void var1_1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-557655062, (int)$dirty, (int)-1, (String)"org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                                    }
                                    this.$definition.invoke((Object)this.$scope, (Object)var1_1, (Object)$composer, (Object)(0x70 & $dirty << 3));
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var2_2;
                                    var2_2.skipToGroupEnd();
                                }
                            }
                        });
                        Function1 clazzContentKey$iv = appNavigationModule$lambda$0$0$$inlined$navigation$3$1$2.INSTANCE;
                        var1_1.addEntryProvider(Reflection.getOrCreateKotlinClass(LoginKey.class), clazzContentKey$iv, map2, (Function3)var3_3);
                    }
                };
            }
        };
        scopeQualifier$iv$iv = $this$navigation$iv.getScopeQualifier();
        kind$iv$iv$iv = Kind.Scoped;
        scopeQualifier$iv$iv$iv = scopeQualifier$iv$iv;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv$iv, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        def$iv = new ScopedInstanceFactory(def$iv$iv, false, 2, null);
        $this$navigation$iv.getModule().indexPrimaryType((InstanceFactory)def$iv);
        new KoinDefinition($this$navigation$iv.getModule(), (InstanceFactory)def$iv);
        $this$navigation$iv = $this$appNavigationModule_u24lambda_u240_u240;
        scopeQualifier$iv$iv$iv = AppNavigationGraphKt.bottomSheetMetadata();
        definition$iv = ComposableSingletons$AppNavigationGraphKt.INSTANCE.getLambda$-562845801$KawaiiAnimesKMP_composeApp();
        qualifier$iv$iv$iv = (Qualifier)new TypeQualifier(Reflection.getOrCreateKotlinClass(RegisterKey.class));
        definition$iv = (Function2)new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>(metadata$iv, definition$iv){
            private /* synthetic */ Map $metadata;
            private /* synthetic */ Function4 $definition;
            {
                void var2_2;
                void var1_1;
                this.$metadata = var1_1;
                this.$definition = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
                return (Function1)new Function1<EntryProviderScope<Object>, Unit>(this.$metadata, this.$definition, (Scope)var1_1){
                    private /* synthetic */ Map $metadata;
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$metadata = var1_1;
                        this.$definition = var2_2;
                        this.$scope = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(EntryProviderScope<Object> $this$_scopedInstanceFactory) {
                        void var3_3;
                        void var1_1;
                        Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                        Map map2 = this.$metadata;
                        Function3 content$iv = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-557655062, (boolean)true, (Object)new Function3<RegisterKey, Composer, Integer, Unit>(this.$definition, this.$scope){
                            private /* synthetic */ Function4 $definition;
                            private /* synthetic */ Scope $scope;
                            {
                                void var2_2;
                                void var1_1;
                                this.$definition = var1_1;
                                this.$scope = var2_2;
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            @FunctionKeyMeta(key=-557655062, startOffset=2567, endOffset=2596)
                            @Composable
                            private void invoke(Object t, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    void var3_3;
                                    $dirty |= ((var3_3 & 8) == 0 ? $composer.changed(t) : $composer.changedInstance(t)) ? 4 : 2;
                                }
                                if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                    void var1_1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-557655062, (int)$dirty, (int)-1, (String)"org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                                    }
                                    this.$definition.invoke((Object)this.$scope, (Object)var1_1, (Object)$composer, (Object)(0x70 & $dirty << 3));
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var2_2;
                                    var2_2.skipToGroupEnd();
                                }
                            }
                        });
                        Function1 clazzContentKey$iv = appNavigationModule$lambda$0$0$$inlined$navigation$4$1$2.INSTANCE;
                        var1_1.addEntryProvider(Reflection.getOrCreateKotlinClass(RegisterKey.class), clazzContentKey$iv, map2, (Function3)var3_3);
                    }
                };
            }
        };
        scopeQualifier$iv$iv = $this$navigation$iv.getScopeQualifier();
        kind$iv$iv$iv = Kind.Scoped;
        scopeQualifier$iv$iv$iv = scopeQualifier$iv$iv;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv$iv, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        def$iv = new ScopedInstanceFactory(def$iv$iv, false, 2, null);
        $this$navigation$iv.getModule().indexPrimaryType((InstanceFactory)def$iv);
        new KoinDefinition($this$navigation$iv.getModule(), (InstanceFactory)def$iv);
        $this$navigation$iv = $this$appNavigationModule_u24lambda_u240_u240;
        scopeQualifier$iv$iv$iv = AppNavigationGraphKt.bottomSheetMetadata();
        definition$iv = ComposableSingletons$AppNavigationGraphKt.INSTANCE.getLambda$-1732015837$KawaiiAnimesKMP_composeApp();
        qualifier$iv$iv$iv = (Qualifier)new TypeQualifier(Reflection.getOrCreateKotlinClass(PasswordRecoveryKey.class));
        definition$iv = (Function2)new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>(metadata$iv, definition$iv){
            private /* synthetic */ Map $metadata;
            private /* synthetic */ Function4 $definition;
            {
                void var2_2;
                void var1_1;
                this.$metadata = var1_1;
                this.$definition = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
                return (Function1)new Function1<EntryProviderScope<Object>, Unit>(this.$metadata, this.$definition, (Scope)var1_1){
                    private /* synthetic */ Map $metadata;
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$metadata = var1_1;
                        this.$definition = var2_2;
                        this.$scope = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(EntryProviderScope<Object> $this$_scopedInstanceFactory) {
                        void var3_3;
                        void var1_1;
                        Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                        Map map2 = this.$metadata;
                        Function3 content$iv = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-557655062, (boolean)true, (Object)new Function3<PasswordRecoveryKey, Composer, Integer, Unit>(this.$definition, this.$scope){
                            private /* synthetic */ Function4 $definition;
                            private /* synthetic */ Scope $scope;
                            {
                                void var2_2;
                                void var1_1;
                                this.$definition = var1_1;
                                this.$scope = var2_2;
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            @FunctionKeyMeta(key=-557655062, startOffset=2567, endOffset=2596)
                            @Composable
                            private void invoke(Object t, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    void var3_3;
                                    $dirty |= ((var3_3 & 8) == 0 ? $composer.changed(t) : $composer.changedInstance(t)) ? 4 : 2;
                                }
                                if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                    void var1_1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-557655062, (int)$dirty, (int)-1, (String)"org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                                    }
                                    this.$definition.invoke((Object)this.$scope, (Object)var1_1, (Object)$composer, (Object)(0x70 & $dirty << 3));
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var2_2;
                                    var2_2.skipToGroupEnd();
                                }
                            }
                        });
                        Function1 clazzContentKey$iv = appNavigationModule$lambda$0$0$$inlined$navigation$5$1$2.INSTANCE;
                        var1_1.addEntryProvider(Reflection.getOrCreateKotlinClass(PasswordRecoveryKey.class), clazzContentKey$iv, map2, (Function3)var3_3);
                    }
                };
            }
        };
        scopeQualifier$iv$iv = $this$navigation$iv.getScopeQualifier();
        kind$iv$iv$iv = Kind.Scoped;
        scopeQualifier$iv$iv$iv = scopeQualifier$iv$iv;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv$iv, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        def$iv = new ScopedInstanceFactory(def$iv$iv, false, 2, null);
        $this$navigation$iv.getModule().indexPrimaryType((InstanceFactory)def$iv);
        new KoinDefinition($this$navigation$iv.getModule(), (InstanceFactory)def$iv);
        $this$navigation$iv = $this$appNavigationModule_u24lambda_u240_u240;
        definition$iv = ComposableSingletons$AppNavigationGraphKt.INSTANCE.getLambda$-335410929$KawaiiAnimesKMP_composeApp();
        metadata$iv = MapsKt.emptyMap();
        qualifier$iv$iv$iv = (Qualifier)new TypeQualifier(Reflection.getOrCreateKotlinClass(ProfileListKey.class));
        definition$iv = (Function2)new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>(metadata$iv, definition$iv){
            private /* synthetic */ Map $metadata;
            private /* synthetic */ Function4 $definition;
            {
                void var2_2;
                void var1_1;
                this.$metadata = var1_1;
                this.$definition = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
                return (Function1)new Function1<EntryProviderScope<Object>, Unit>(this.$metadata, this.$definition, (Scope)var1_1){
                    private /* synthetic */ Map $metadata;
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$metadata = var1_1;
                        this.$definition = var2_2;
                        this.$scope = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(EntryProviderScope<Object> $this$_scopedInstanceFactory) {
                        void var3_3;
                        void var1_1;
                        Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                        Map map2 = this.$metadata;
                        Function3 content$iv = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-557655062, (boolean)true, (Object)new Function3<ProfileListKey, Composer, Integer, Unit>(this.$definition, this.$scope){
                            private /* synthetic */ Function4 $definition;
                            private /* synthetic */ Scope $scope;
                            {
                                void var2_2;
                                void var1_1;
                                this.$definition = var1_1;
                                this.$scope = var2_2;
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            @FunctionKeyMeta(key=-557655062, startOffset=2567, endOffset=2596)
                            @Composable
                            private void invoke(Object t, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    void var3_3;
                                    $dirty |= ((var3_3 & 8) == 0 ? $composer.changed(t) : $composer.changedInstance(t)) ? 4 : 2;
                                }
                                if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                    void var1_1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-557655062, (int)$dirty, (int)-1, (String)"org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                                    }
                                    this.$definition.invoke((Object)this.$scope, (Object)var1_1, (Object)$composer, (Object)(0x70 & $dirty << 3));
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var2_2;
                                    var2_2.skipToGroupEnd();
                                }
                            }
                        });
                        Function1 clazzContentKey$iv = appNavigationModule$lambda$0$0$$inlined$navigation$default$9$1$2.INSTANCE;
                        var1_1.addEntryProvider(Reflection.getOrCreateKotlinClass(ProfileListKey.class), clazzContentKey$iv, map2, (Function3)var3_3);
                    }
                };
            }
        };
        scopeQualifier$iv$iv = $this$navigation_u24default$iv.getScopeQualifier();
        kind$iv$iv$iv = Kind.Scoped;
        scopeQualifier$iv$iv$iv = scopeQualifier$iv$iv;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv$iv, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        def$iv = new ScopedInstanceFactory(def$iv$iv, false, 2, null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType((InstanceFactory)def$iv);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), (InstanceFactory)def$iv);
        $this$navigation_u24default$iv = $this$appNavigationModule_u24lambda_u240_u240;
        definition$iv = ComposableSingletons$AppNavigationGraphKt.INSTANCE.getLambda$-1765078734$KawaiiAnimesKMP_composeApp();
        metadata$iv = MapsKt.emptyMap();
        qualifier$iv$iv$iv = (Qualifier)new TypeQualifier(Reflection.getOrCreateKotlinClass(DownloadsKey.class));
        definition$iv = (Function2)new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>(metadata$iv, definition$iv){
            private /* synthetic */ Map $metadata;
            private /* synthetic */ Function4 $definition;
            {
                void var2_2;
                void var1_1;
                this.$metadata = var1_1;
                this.$definition = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
                return (Function1)new Function1<EntryProviderScope<Object>, Unit>(this.$metadata, this.$definition, (Scope)var1_1){
                    private /* synthetic */ Map $metadata;
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$metadata = var1_1;
                        this.$definition = var2_2;
                        this.$scope = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(EntryProviderScope<Object> $this$_scopedInstanceFactory) {
                        void var3_3;
                        void var1_1;
                        Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                        Map map2 = this.$metadata;
                        Function3 content$iv = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-557655062, (boolean)true, (Object)new Function3<DownloadsKey, Composer, Integer, Unit>(this.$definition, this.$scope){
                            private /* synthetic */ Function4 $definition;
                            private /* synthetic */ Scope $scope;
                            {
                                void var2_2;
                                void var1_1;
                                this.$definition = var1_1;
                                this.$scope = var2_2;
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            @FunctionKeyMeta(key=-557655062, startOffset=2567, endOffset=2596)
                            @Composable
                            private void invoke(Object t, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    void var3_3;
                                    $dirty |= ((var3_3 & 8) == 0 ? $composer.changed(t) : $composer.changedInstance(t)) ? 4 : 2;
                                }
                                if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                    void var1_1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-557655062, (int)$dirty, (int)-1, (String)"org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                                    }
                                    this.$definition.invoke((Object)this.$scope, (Object)var1_1, (Object)$composer, (Object)(0x70 & $dirty << 3));
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var2_2;
                                    var2_2.skipToGroupEnd();
                                }
                            }
                        });
                        Function1 clazzContentKey$iv = appNavigationModule$lambda$0$0$$inlined$navigation$default$10$1$2.INSTANCE;
                        var1_1.addEntryProvider(Reflection.getOrCreateKotlinClass(DownloadsKey.class), clazzContentKey$iv, map2, (Function3)var3_3);
                    }
                };
            }
        };
        scopeQualifier$iv$iv = $this$navigation_u24default$iv.getScopeQualifier();
        kind$iv$iv$iv = Kind.Scoped;
        scopeQualifier$iv$iv$iv = scopeQualifier$iv$iv;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv$iv, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        def$iv = new ScopedInstanceFactory(def$iv$iv, false, 2, null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType((InstanceFactory)def$iv);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), (InstanceFactory)def$iv);
        $this$navigation_u24default$iv = $this$appNavigationModule_u24lambda_u240_u240;
        definition$iv = ComposableSingletons$AppNavigationGraphKt.INSTANCE.getLambda$-668883309$KawaiiAnimesKMP_composeApp();
        metadata$iv = MapsKt.emptyMap();
        qualifier$iv$iv$iv = (Qualifier)new TypeQualifier(Reflection.getOrCreateKotlinClass(SettingsKey.class));
        definition$iv = (Function2)new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>(metadata$iv, definition$iv){
            private /* synthetic */ Map $metadata;
            private /* synthetic */ Function4 $definition;
            {
                void var2_2;
                void var1_1;
                this.$metadata = var1_1;
                this.$definition = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
                return (Function1)new Function1<EntryProviderScope<Object>, Unit>(this.$metadata, this.$definition, (Scope)var1_1){
                    private /* synthetic */ Map $metadata;
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$metadata = var1_1;
                        this.$definition = var2_2;
                        this.$scope = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(EntryProviderScope<Object> $this$_scopedInstanceFactory) {
                        void var3_3;
                        void var1_1;
                        Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                        Map map2 = this.$metadata;
                        Function3 content$iv = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-557655062, (boolean)true, (Object)new Function3<SettingsKey, Composer, Integer, Unit>(this.$definition, this.$scope){
                            private /* synthetic */ Function4 $definition;
                            private /* synthetic */ Scope $scope;
                            {
                                void var2_2;
                                void var1_1;
                                this.$definition = var1_1;
                                this.$scope = var2_2;
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            @FunctionKeyMeta(key=-557655062, startOffset=2567, endOffset=2596)
                            @Composable
                            private void invoke(Object t, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    void var3_3;
                                    $dirty |= ((var3_3 & 8) == 0 ? $composer.changed(t) : $composer.changedInstance(t)) ? 4 : 2;
                                }
                                if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                    void var1_1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-557655062, (int)$dirty, (int)-1, (String)"org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                                    }
                                    this.$definition.invoke((Object)this.$scope, (Object)var1_1, (Object)$composer, (Object)(0x70 & $dirty << 3));
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var2_2;
                                    var2_2.skipToGroupEnd();
                                }
                            }
                        });
                        Function1 clazzContentKey$iv = appNavigationModule$lambda$0$0$$inlined$navigation$default$11$1$2.INSTANCE;
                        var1_1.addEntryProvider(Reflection.getOrCreateKotlinClass(SettingsKey.class), clazzContentKey$iv, map2, (Function3)var3_3);
                    }
                };
            }
        };
        scopeQualifier$iv$iv = $this$navigation_u24default$iv.getScopeQualifier();
        kind$iv$iv$iv = Kind.Scoped;
        scopeQualifier$iv$iv$iv = scopeQualifier$iv$iv;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv$iv, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        def$iv = new ScopedInstanceFactory(def$iv$iv, false, 2, null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType((InstanceFactory)def$iv);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), (InstanceFactory)def$iv);
        $this$navigation_u24default$iv = $this$appNavigationModule_u24lambda_u240_u240;
        definition$iv = ComposableSingletons$AppNavigationGraphKt.INSTANCE.getLambda$-701510334$KawaiiAnimesKMP_composeApp();
        metadata$iv = MapsKt.emptyMap();
        qualifier$iv$iv$iv = (Qualifier)new TypeQualifier(Reflection.getOrCreateKotlinClass(GenreResultsKey.class));
        definition$iv = (Function2)new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>(metadata$iv, definition$iv){
            private /* synthetic */ Map $metadata;
            private /* synthetic */ Function4 $definition;
            {
                void var2_2;
                void var1_1;
                this.$metadata = var1_1;
                this.$definition = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
                return (Function1)new Function1<EntryProviderScope<Object>, Unit>(this.$metadata, this.$definition, (Scope)var1_1){
                    private /* synthetic */ Map $metadata;
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$metadata = var1_1;
                        this.$definition = var2_2;
                        this.$scope = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(EntryProviderScope<Object> $this$_scopedInstanceFactory) {
                        void var3_3;
                        void var1_1;
                        Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                        Map map2 = this.$metadata;
                        Function3 content$iv = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-557655062, (boolean)true, (Object)new Function3<GenreResultsKey, Composer, Integer, Unit>(this.$definition, this.$scope){
                            private /* synthetic */ Function4 $definition;
                            private /* synthetic */ Scope $scope;
                            {
                                void var2_2;
                                void var1_1;
                                this.$definition = var1_1;
                                this.$scope = var2_2;
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            @FunctionKeyMeta(key=-557655062, startOffset=2567, endOffset=2596)
                            @Composable
                            private void invoke(Object t, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    void var3_3;
                                    $dirty |= ((var3_3 & 8) == 0 ? $composer.changed(t) : $composer.changedInstance(t)) ? 4 : 2;
                                }
                                if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                    void var1_1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-557655062, (int)$dirty, (int)-1, (String)"org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                                    }
                                    this.$definition.invoke((Object)this.$scope, (Object)var1_1, (Object)$composer, (Object)(0x70 & $dirty << 3));
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var2_2;
                                    var2_2.skipToGroupEnd();
                                }
                            }
                        });
                        Function1 clazzContentKey$iv = appNavigationModule$lambda$0$0$$inlined$navigation$default$12$1$2.INSTANCE;
                        var1_1.addEntryProvider(Reflection.getOrCreateKotlinClass(GenreResultsKey.class), clazzContentKey$iv, map2, (Function3)var3_3);
                    }
                };
            }
        };
        scopeQualifier$iv$iv = $this$navigation_u24default$iv.getScopeQualifier();
        kind$iv$iv$iv = Kind.Scoped;
        scopeQualifier$iv$iv$iv = scopeQualifier$iv$iv;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv$iv, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        def$iv = new ScopedInstanceFactory(def$iv$iv, false, 2, null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType((InstanceFactory)def$iv);
        new KoinDefinition($this$navigation_u24default$iv.getModule(), (InstanceFactory)def$iv);
        $this$navigation_u24default$iv = var2_2;
        definition$iv = ComposableSingletons$AppNavigationGraphKt.INSTANCE.getLambda$1296928113$KawaiiAnimesKMP_composeApp();
        metadata$iv = MapsKt.emptyMap();
        qualifier$iv$iv$iv = (Qualifier)new TypeQualifier(Reflection.getOrCreateKotlinClass(KawaiiPointsKey.class));
        definition$iv = (Function2)new Function2<Scope, ParametersHolder, Function1<? super EntryProviderScope<Object>, ? extends Unit>>(metadata$iv, definition$iv){
            private /* synthetic */ Map $metadata;
            private /* synthetic */ Function4 $definition;
            {
                void var2_2;
                void var1_1;
                this.$metadata = var1_1;
                this.$definition = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Function1<EntryProviderScope<Object>, Unit> invoke(Scope $this$_scopedInstanceFactory, ParametersHolder it) {
                void var1_1;
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)$this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
                return (Function1)new Function1<EntryProviderScope<Object>, Unit>(this.$metadata, this.$definition, (Scope)var1_1){
                    private /* synthetic */ Map $metadata;
                    private /* synthetic */ Function4 $definition;
                    private /* synthetic */ Scope $scope;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$metadata = var1_1;
                        this.$definition = var2_2;
                        this.$scope = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(EntryProviderScope<Object> $this$_scopedInstanceFactory) {
                        void var3_3;
                        void var1_1;
                        Intrinsics.checkNotNullParameter($this$_scopedInstanceFactory, (String)"$this$_scopedInstanceFactory");
                        Map map2 = this.$metadata;
                        Function3 content$iv = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-557655062, (boolean)true, (Object)new Function3<KawaiiPointsKey, Composer, Integer, Unit>(this.$definition, this.$scope){
                            private /* synthetic */ Function4 $definition;
                            private /* synthetic */ Scope $scope;
                            {
                                void var2_2;
                                void var1_1;
                                this.$definition = var1_1;
                                this.$scope = var2_2;
                            }

                            /*
                             * Ignored method signature, as it can't be verified against descriptor
                             * WARNING - void declaration
                             */
                            @FunctionKeyMeta(key=-557655062, startOffset=2567, endOffset=2596)
                            @Composable
                            private void invoke(Object t, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    void var3_3;
                                    $dirty |= ((var3_3 & 8) == 0 ? $composer.changed(t) : $composer.changedInstance(t)) ? 4 : 2;
                                }
                                if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                    void var1_1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-557655062, (int)$dirty, (int)-1, (String)"org.koin.dsl.navigation3.navigation.<anonymous>.<anonymous>.<anonymous> (ModuleExt.kt:64)");
                                    }
                                    this.$definition.invoke((Object)this.$scope, (Object)var1_1, (Object)$composer, (Object)(0x70 & $dirty << 3));
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var2_2;
                                    var2_2.skipToGroupEnd();
                                }
                            }
                        });
                        Function1 clazzContentKey$iv = appNavigationModule$lambda$0$0$$inlined$navigation$default$13$1$2.INSTANCE;
                        var1_1.addEntryProvider(Reflection.getOrCreateKotlinClass(KawaiiPointsKey.class), clazzContentKey$iv, map2, (Function3)var3_3);
                    }
                };
            }
        };
        scopeQualifier$iv$iv = $this$navigation_u24default$iv.getScopeQualifier();
        kind$iv$iv$iv = Kind.Scoped;
        scopeQualifier$iv$iv$iv = scopeQualifier$iv$iv;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(Function1.class), qualifier$iv$iv$iv, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        def$iv = new ScopedInstanceFactory(def$iv$iv, false, 2, null);
        $this$navigation_u24default$iv.getModule().indexPrimaryType((InstanceFactory)def$iv);
        new KoinDefinition(scopeDSL.getModule(), (InstanceFactory)def$iv);
        module.getScopes().add(var1_1);
        return Unit.INSTANCE;
    }

    private static final int bottomSheetMetadata$lambda$0$0(int it) {
        return it;
    }

    private static final ContentTransform bottomSheetMetadata$lambda$0(AnimatedContentTransitionScope $this$transitionSpec) {
        AnimatedContentTransitionScope animatedContentTransitionScope;
        Intrinsics.checkNotNullParameter((Object)$this$transitionSpec, (String)"$this$transitionSpec");
        return AnimatedContentKt.togetherWith((EnterTransition)EnterExitTransitionKt.slideInVertically((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)300, (int)0, null, (int)6, null)), AppNavigationGraphKt::bottomSheetMetadata$lambda$0$0), (ExitTransition)animatedContentTransitionScope.getKeepUntilTransitionsFinished(ExitTransition.Companion));
    }

    private static final int bottomSheetMetadata$lambda$1$0(int it) {
        return it;
    }

    private static final ContentTransform bottomSheetMetadata$lambda$1(AnimatedContentTransitionScope $this$popTransitionSpec) {
        Intrinsics.checkNotNullParameter((Object)$this$popTransitionSpec, (String)"$this$popTransitionSpec");
        return AnimatedContentKt.togetherWith((EnterTransition)EnterTransition.Companion.getNone(), (ExitTransition)EnterExitTransitionKt.slideOutVertically((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)300, (int)0, null, (int)6, null)), AppNavigationGraphKt::bottomSheetMetadata$lambda$1$0));
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$PlayerResetSingletonsOnDispose(AppNavigator navigator, Composer $composer, int $changed) {
        void var2_2;
        void var1_1;
        AppNavigationGraphKt.PlayerResetSingletonsOnDispose(navigator, (Composer)var1_1, (int)var2_2);
    }
}

