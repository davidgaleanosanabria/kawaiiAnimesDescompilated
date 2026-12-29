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
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.animation.core.FiniteAnimationSpec
 *  androidx.compose.animation.core.TweenSpec
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt
 *  androidx.compose.material3.SnackbarHostKt
 *  androidx.compose.material3.SnackbarHostState
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalKt
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MonotonicFrameClockKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.ProvidableCompositionLocal
 *  androidx.compose.runtime.ProvidedValue
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.unit.Dp
 *  androidx.lifecycle.Lifecycle
 *  androidx.lifecycle.Lifecycle$State
 *  androidx.lifecycle.LifecycleOwner
 *  androidx.lifecycle.compose.LocalLifecycleOwnerKt
 *  androidx.lifecycle.viewmodel.navigation3.ViewModelStoreNavEntryDecoratorKt
 *  androidx.navigation3.runtime.NavBackStack
 *  androidx.navigation3.runtime.NavEntry
 *  androidx.navigation3.runtime.NavEntryDecorator
 *  androidx.navigation3.runtime.NavKey
 *  androidx.navigation3.runtime.RememberNavBackStackKt
 *  androidx.navigation3.runtime.SaveableStateHolderNavEntryDecoratorKt
 *  androidx.navigation3.scene.Scene
 *  androidx.navigation3.ui.NavDisplayKt
 *  androidx.savedstate.serialization.SavedStateConfiguration
 *  androidx.savedstate.serialization.SavedStateConfiguration$Builder
 *  androidx.savedstate.serialization.SavedStateConfigurationKt
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.serialization.modules.PolymorphicModuleBuilder
 *  kotlinx.serialization.modules.SerializersModuleBuilder
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.compose.navigation3.EntryProviderKt
 *  org.koin.compose.scope.KoinScopeKt
 *  org.koin.core.Koin
 *  org.koin.core.qualifier.Qualifier
 *  org.koin.core.qualifier.TypeQualifier
 *  org.koin.core.scope.Scope
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.lifecycle.viewmodel.navigation3.ViewModelStoreNavEntryDecoratorKt;
import androidx.navigation3.runtime.NavBackStack;
import androidx.navigation3.runtime.NavEntry;
import androidx.navigation3.runtime.NavEntryDecorator;
import androidx.navigation3.runtime.NavKey;
import androidx.navigation3.runtime.RememberNavBackStackKt;
import androidx.navigation3.runtime.SaveableStateHolderNavEntryDecoratorKt;
import androidx.navigation3.scene.Scene;
import androidx.navigation3.ui.NavDisplayKt;
import androidx.savedstate.serialization.SavedStateConfiguration;
import androidx.savedstate.serialization.SavedStateConfigurationKt;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftStatus;
import com.darkdeveloper.kawaiianimes.data.session.LogoutReason;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInstaller_desktopKt;
import com.darkdeveloper.kawaiianimes.data.update.UpdatePlatform;
import com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictHostKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffects;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffectsKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGiftDialogKt;
import com.darkdeveloper.kawaiianimes.ui.branding.SeasonalBrandingKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.AnimeDetailKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.AnimeListKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationScope;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigatorKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.CalendarKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.DebugKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.DownloadsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.EpisodesKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.GenreResultsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.HomeKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.KawaiiPointsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.LanguageSelectionKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.LoginKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.NavigationScopeIdKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.NavigationSurface;
import com.darkdeveloper.kawaiianimes.ui.navigation.NotificationsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.PasswordRecoveryKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.PlayerKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.ProfileListKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.RegisterKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.SessionExpiredDialogKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.SettingsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.SplashKey;
import com.darkdeveloper.kawaiianimes.ui.player.screen.LockLandscapeOrientation_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.theme.AppFormFactor;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import java.lang.invoke.LambdaMetafactory;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.serialization.modules.PolymorphicModuleBuilder;
import kotlinx.serialization.modules.SerializersModuleBuilder;
import org.koin.compose.KoinApplicationKt;
import org.koin.compose.navigation3.EntryProviderKt;
import org.koin.compose.scope.KoinScopeKt;
import org.koin.core.Koin;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.qualifier.TypeQualifier;
import org.koin.core.scope.Scope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000@\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002\u001as\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\nH\u0007b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u0010\u0015\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000\"\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u001bX\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d\u00a8\u0006\u001e\u00b2\u0006\n\u0010\u001f\u001a\u00020\nX\u008a\u008e\u0002\u00b2\u0006\n\u0010 \u001a\u00020\nX\u008a\u008e\u0002"}, d2={"SplashFadeMillis", "", "ForwardTransitionMillis", "BackTransitionMillis", "ExitFadeMillis", "NavigationSurfaceKey", "", "popTransition", "Landroidx/compose/animation/ContentTransform;", "includesVideo", "", "AppNavigation", "", "navigateTo", "onNavigationConsumed", "Lkotlin/Function0;", "onSplashAnimationFinished", "isAppReady", "isChristmasSeason", "startSplashAnimation", "startupRuntimeEnabled", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZZZZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "LocalHomeChristmasGreetingEnabled", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalHomeChristmasGreetingEnabled", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "KawaiiAnimesKMP:composeApp", "showSessionExpiredDialog", "startupDestinationHandled"})
@SourceDebugExtension(value={"SMAP\nAppNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppNavigation.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Inject.kt\norg/koin/compose/InjectKt\n+ 4 KoinScope.kt\norg/koin/compose/scope/KoinScopeKt\n+ 5 Koin.kt\norg/koin/core/Koin\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 7 SerializersModuleBuilders.kt\nkotlinx/serialization/modules/SerializersModuleBuildersKt\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 12 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 14 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,312:1\n1047#2,6:313\n1047#2,6:319\n1047#2,6:325\n1047#2,6:331\n1047#2,6:337\n1047#2,6:343\n1047#2,6:349\n1047#2,6:355\n1128#2,3:366\n1131#2,3:370\n1047#2,6:373\n1047#2,6:404\n1047#2,6:454\n1047#2,6:460\n1047#2,6:466\n1047#2,6:472\n1047#2,6:480\n1047#2,6:486\n1128#2,3:497\n1131#2,3:501\n1047#2,6:508\n90#3:361\n88#3,4:362\n92#3:369\n90#3:492\n88#3,4:493\n92#3:500\n63#4,2:379\n65#4,2:383\n256#5,2:381\n85#6:385\n117#6,2:386\n85#6:388\n117#6,2:389\n31#7,2:391\n247#7,9:393\n33#7:402\n75#8:403\n2091#9,3:410\n2091#9,3:413\n2091#9,3:416\n2091#9,3:419\n70#10:422\n67#10,9:423\n77#10:507\n81#11,6:432\n88#11,6:447\n96#11:506\n402#12,9:438\n411#12:453\n412#12,2:504\n142#13:478\n142#13:479\n1#14:514\n*S KotlinDebug\n*F\n+ 1 AppNavigation.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationKt\n*L\n86#1:313,6\n87#1:319,6\n93#1:325,6\n120#1:331,6\n121#1:337,6\n122#1:343,6\n125#1:349,6\n132#1:355,6\n161#1:366,3\n161#1:370,3\n162#1:373,6\n190#1:404,6\n238#1:454,6\n239#1:460,6\n254#1:466,6\n259#1:472,6\n288#1:480,6\n293#1:486,6\n299#1:497,3\n299#1:501,3\n178#1:508,6\n161#1:361\n161#1:362,4\n161#1:369\n299#1:492\n299#1:493,4\n299#1:500\n176#1:379,2\n176#1:383,2\n176#1:381,2\n122#1:385\n122#1:386,2\n125#1:388\n125#1:389,2\n95#1:391,2\n96#1:393,9\n95#1:402\n189#1:403\n240#1:410,3\n241#1:413,3\n255#1:416,3\n260#1:419,3\n226#1:422\n226#1:423,9\n226#1:507\n226#1:432,6\n226#1:447,6\n226#1:506\n226#1:438,9\n226#1:453\n226#1:504,2\n269#1:478\n276#1:479\n*E\n"})
public final class AppNavigationKt {
    private static final int SplashFadeMillis = 700;
    private static final int ForwardTransitionMillis = 260;
    private static final int BackTransitionMillis = 220;
    private static final int ExitFadeMillis = 180;
    private static final String NavigationSurfaceKey = "kawaii:navigation-surface";
    private static final ProvidableCompositionLocal<Boolean> LocalHomeChristmasGreetingEnabled = CompositionLocalKt.compositionLocalOf$default(null, AppNavigationKt::LocalHomeChristmasGreetingEnabled$lambda$0, (int)1, null);

    /*
     * WARNING - void declaration
     */
    private static final ContentTransform popTransition(boolean includesVideo) {
        void var1_1;
        boolean bl;
        ExitTransition exit = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)180, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null);
        return AnimatedContentKt.togetherWith((EnterTransition)EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)220, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null), (ExitTransition)(bl ? exit : var1_1.plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)220, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.96f, (long)0L, (int)4, null))));
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=2066051207, startOffset=4028, endOffset=15628)
    public static final void AppNavigation(String navigateTo, Function0<Unit> onNavigationConsumed, Function0<Unit> onSplashAnimationFinished, boolean isAppReady, boolean isChristmasSeason, boolean startSplashAnimation, boolean startupRuntimeEnabled, Composer $composer, int $changed, int n) {
        int $dirty;
        block86: {
            int n2;
            int n3;
            block85: {
                block84: {
                    block83: {
                        int n4;
                        int n5;
                        block82: {
                            block81: {
                                block80: {
                                    int n6;
                                    int n7;
                                    block79: {
                                        block78: {
                                            block77: {
                                                int n8;
                                                int n9;
                                                block76: {
                                                    block75: {
                                                        block74: {
                                                            int n10;
                                                            int n11;
                                                            block73: {
                                                                block72: {
                                                                    block71: {
                                                                        int n12;
                                                                        int n13;
                                                                        block70: {
                                                                            block69: {
                                                                                block68: {
                                                                                    int n14;
                                                                                    int n15;
                                                                                    block67: {
                                                                                        block66: {
                                                                                            $composer = $composer.startRestartGroup(2066051207);
                                                                                            $dirty = $changed;
                                                                                            if ((n & 1) == 0) break block66;
                                                                                            n15 = $dirty;
                                                                                            n14 = 6;
                                                                                            break block67;
                                                                                        }
                                                                                        if (($changed & 6) != 0) break block68;
                                                                                        n15 = $dirty;
                                                                                        n14 = $composer.changed((Object)navigateTo) ? 4 : 2;
                                                                                    }
                                                                                    $dirty = n15 | n14;
                                                                                }
                                                                                if ((n & 2) == 0) break block69;
                                                                                n13 = $dirty;
                                                                                n12 = 48;
                                                                                break block70;
                                                                            }
                                                                            if (($changed & 0x30) != 0) break block71;
                                                                            n13 = $dirty;
                                                                            n12 = $composer.changedInstance(onNavigationConsumed) ? 32 : 16;
                                                                        }
                                                                        $dirty = n13 | n12;
                                                                    }
                                                                    if ((n & 4) == 0) break block72;
                                                                    n11 = $dirty;
                                                                    n10 = 384;
                                                                    break block73;
                                                                }
                                                                if (($changed & 0x180) != 0) break block74;
                                                                n11 = $dirty;
                                                                n10 = $composer.changedInstance(onSplashAnimationFinished) ? 256 : 128;
                                                            }
                                                            $dirty = n11 | n10;
                                                        }
                                                        if ((n & 8) == 0) break block75;
                                                        n9 = $dirty;
                                                        n8 = 3072;
                                                        break block76;
                                                    }
                                                    if (($changed & 0xC00) != 0) break block77;
                                                    n9 = $dirty;
                                                    n8 = $composer.changed(isAppReady) ? 2048 : 1024;
                                                }
                                                $dirty = n9 | n8;
                                            }
                                            if ((n & 0x10) == 0) break block78;
                                            n7 = $dirty;
                                            n6 = 24576;
                                            break block79;
                                        }
                                        if (($changed & 0x6000) != 0) break block80;
                                        n7 = $dirty;
                                        n6 = $composer.changed(isChristmasSeason) ? 16384 : 8192;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 0x20) == 0) break block81;
                                n5 = $dirty;
                                n4 = 196608;
                                break block82;
                            }
                            if (($changed & 0x30000) != 0) break block83;
                            n5 = $dirty;
                            n4 = $composer.changed(startSplashAnimation) ? 131072 : 65536;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x40) == 0) break block84;
                    n3 = $dirty;
                    n2 = 0x180000;
                    break block85;
                }
                if (($changed & 0x180000) != 0) break block86;
                n3 = $dirty;
                n2 = $composer.changed(startupRuntimeEnabled) ? 0x100000 : 524288;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x92493) != 599186, $dirty & 1)) {
            void content$iv;
            void this_$iv$iv;
            void scopeID$iv;
            Object object;
            Object $this$cache$iv9;
            Object sessionManager;
            Object object2;
            Function2 function2;
            Function2 $this$cache$iv2;
            Object object3;
            Object object4;
            Object object5;
            AppNavigator appNavigator;
            Object object6;
            AppNavigator value$iv;
            SnackbarHostState $this$cache$iv3;
            Object object7;
            MutableState $this$cache$iv4;
            Object it$iv;
            Function0 value$iv2;
            Object it$iv2;
            MutableState $this$cache$iv5;
            if ((n & 1) != 0) {
                navigateTo = null;
            }
            if ((n & 2) != 0) {
                MutableState mutableState;
                $this$cache$iv5 = $composer;
                it$iv2 = $this$cache$iv5.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    value$iv2 = AppNavigationKt::AppNavigation$lambda$0$0;
                    $this$cache$iv5.updateRememberedValue((Object)value$iv2);
                    mutableState = value$iv2;
                } else {
                    mutableState = it$iv2;
                }
                $this$cache$iv5 = (Function0)mutableState;
                onNavigationConsumed = $this$cache$iv5;
            }
            if ((n & 4) != 0) {
                MutableState mutableState;
                $this$cache$iv5 = $composer;
                it$iv2 = $this$cache$iv5.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    value$iv2 = AppNavigationKt::AppNavigation$lambda$1$0;
                    $this$cache$iv5.updateRememberedValue((Object)value$iv2);
                    mutableState = value$iv2;
                } else {
                    mutableState = it$iv2;
                }
                $this$cache$iv5 = (Function0)mutableState;
                onSplashAnimationFinished = $this$cache$iv5;
            }
            if ((n & 8) != 0) {
                isAppReady = true;
            }
            if ((n & 0x10) != 0) {
                isChristmasSeason = false;
            }
            if ((n & 0x20) != 0) {
                startSplashAnimation = true;
            }
            if ((n & 0x40) != 0) {
                startupRuntimeEnabled = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)2066051207, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigation (AppNavigation.kt:91)");
            }
            if ((it$iv = ($this$cache$iv4 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                SavedStateConfiguration value$iv3 = SavedStateConfigurationKt.SavedStateConfiguration$default$3d8184a2(null, AppNavigationKt::AppNavigation$lambda$2$0, (int)1);
                $this$cache$iv4.updateRememberedValue((Object)value$iv3);
                object7 = value$iv3;
            } else {
                object7 = it$iv;
            }
            SavedStateConfiguration savedStateConfiguration = (SavedStateConfiguration)object7;
            $this$cache$iv5 = savedStateConfiguration;
            $this$cache$iv5 = savedStateConfiguration;
            MutableState mutableState = new NavKey[1];
            $this$cache$iv4 = mutableState;
            mutableState[0] = SplashKey.INSTANCE;
            NavBackStack backStack = RememberNavBackStackKt.rememberNavBackStack((SavedStateConfiguration)savedStateConfiguration, (NavKey[])$this$cache$iv4, (Composer)$composer, (int)0);
            it$iv2 = $composer;
            boolean invalid$iv = $composer.changed((Object)backStack);
            Object it$iv3 = $this$cache$iv3.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                value$iv = new AppNavigator((List)backStack, null, 2);
                $this$cache$iv3.updateRememberedValue((Object)value$iv);
                object6 = value$iv;
            } else {
                object6 = it$iv3;
            }
            AppNavigator navigator = appNavigator = (AppNavigator)object6;
            MutableState $this$cache$iv6 = $composer;
            Object it$iv4 = $this$cache$iv6.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                value$iv = new SnackbarHostState();
                $this$cache$iv6.updateRememberedValue((Object)value$iv);
                object5 = value$iv;
            } else {
                object5 = it$iv4;
            }
            SnackbarHostState snackbarHostState = $this$cache$iv3 = (SnackbarHostState)object5;
            MutableState $this$cache$iv7 = $composer;
            Object it$iv5 = $this$cache$iv7.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                MutableState value$iv4 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv7.updateRememberedValue((Object)value$iv4);
                object4 = value$iv4;
            } else {
                object4 = it$iv5;
            }
            MutableState showSessionExpiredDialog$delegate = $this$cache$iv6 = (MutableState)object4;
            NavKey currentDestination = (NavKey)CollectionsKt.lastOrNull((List)((List)backStack));
            MutableState $this$cache$iv8 = $composer;
            Object it$iv6 = $this$cache$iv8.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                MutableState value$iv5 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv8.updateRememberedValue((Object)value$iv5);
                object3 = value$iv5;
            } else {
                object3 = it$iv6;
            }
            it$iv3 = (MutableState)object3;
            MutableState startupDestinationHandled$delegate = it$iv3;
            State startupReady = SnapshotStateKt.rememberUpdatedState((Object)(startupRuntimeEnabled && isAppReady ? 1 : 0), (Composer)$composer, (int)0);
            State onStartupReady = SnapshotStateKt.rememberUpdatedState((Object)onSplashAnimationFinished, (Composer)$composer, (int)(0xE & $dirty >> 6));
            Object object8 = navigateTo;
            NavKey navKey = currentDestination;
            it$iv5 = $composer;
            boolean invalid$iv2 = $composer.changedInstance((Object)currentDestination) | ($dirty & 0xE) == 4 | $composer.changedInstance((Object)navigator) | $composer.changedInstance((Object)backStack) | ($dirty & 0x70) == 32;
            Object it$iv7 = $this$cache$iv2.rememberedValue();
            if (invalid$iv2 || it$iv7 == Composer.Companion.getEmpty()) {
                NavKey navKey2 = navKey;
                it$iv7 = object8;
                function2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(currentDestination, navigateTo, navigator, (NavBackStack<NavKey>)backStack, (Function0<Unit>)onNavigationConsumed, null){
                    private int label;
                    private /* synthetic */ NavKey $currentDestination;
                    private /* synthetic */ String $navigateTo;
                    private /* synthetic */ AppNavigator $navigator;
                    private /* synthetic */ NavBackStack<NavKey> $backStack;
                    private /* synthetic */ Function0<Unit> $onNavigationConsumed;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$currentDestination = var1_1;
                        this.$navigateTo = var2_2;
                        this.$navigator = var3_3;
                        this.$backStack = $backStack;
                        this.$onNavigationConsumed = $onNavigationConsumed;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)$result);
                        if (this.$currentDestination instanceof SplashKey) {
                            return Unit.INSTANCE;
                        }
                        if (Intrinsics.areEqual((Object)this.$navigateTo, (Object)"home")) {
                            this.$navigator.resetTo(HomeKey.INSTANCE);
                        } else if (Intrinsics.areEqual((Object)this.$navigateTo, (Object)"downloads")) {
                            if (!(CollectionsKt.lastOrNull((List)((List)this.$backStack)) instanceof DownloadsKey)) {
                                this.$backStack.add((NavKey)DownloadsKey.INSTANCE);
                            }
                            this.$onNavigationConsumed.invoke();
                        } else {
                            String string2 = this.$navigateTo;
                            boolean bl = string2 != null ? StringsKt.startsWith$default((String)string2, (String)"anime:", (boolean)false, (int)2, null) : false;
                            if (bl) {
                                Integer n = StringsKt.toIntOrNull((String)StringsKt.substringAfter$default((String)this.$navigateTo, (String)"anime:", null, (int)2, null));
                                if (n != null) {
                                    Integer n2 = n;
                                    $result = this.$backStack;
                                    int it = ((Number)n2).intValue();
                                    Boxing.boxBoolean((boolean)$result.add((NavKey)new AnimeDetailKey(it)));
                                }
                                this.$onNavigationConsumed.invoke();
                            } else {
                                String string3 = this.$navigateTo;
                                boolean bl2 = string3 != null ? StringsKt.startsWith$default((String)string3, (String)"episode:", (boolean)false, (int)2, null) : false;
                                if (bl2) {
                                    Integer episodeNumber;
                                    char[] cArray = new char[1];
                                    char[] it = cArray;
                                    cArray[0] = 58;
                                    List values = StringsKt.split$default((CharSequence)StringsKt.substringAfter$default((String)this.$navigateTo, (String)"episode:", null, (int)2, null), (char[])it, (boolean)false, (int)0, (int)6, null);
                                    String string4 = (String)CollectionsKt.getOrNull((List)values, (int)0);
                                    Integer animeId = string4 != null ? StringsKt.toIntOrNull((String)string4) : null;
                                    String string5 = (String)CollectionsKt.getOrNull((List)values, (int)1);
                                    Integer n = episodeNumber = string5 != null ? StringsKt.toIntOrNull((String)string5) : null;
                                    if (animeId != null && episodeNumber != null) {
                                        void var1_1;
                                        void var2_4;
                                        this.$backStack.add((NavKey)new LanguageSelectionKey(var2_4.intValue(), var1_1.intValue()));
                                    }
                                    this.$onNavigationConsumed.invoke();
                                }
                            }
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
                object8 = it$iv7;
                navKey = navKey2;
                Function2 value$iv6 = function2;
                $this$cache$iv2.updateRememberedValue((Object)value$iv6);
                object2 = value$iv6;
            } else {
                object2 = it$iv7;
            }
            $this$cache$iv2 = (Function2)object2;
            EffectsKt.LaunchedEffect((Object)object8, (Object)navKey, (Function2)$this$cache$iv2, (Composer)$composer, (int)(0xE & $dirty));
            if (startupRuntimeEnabled) {
                Object object9;
                void $this$cache$iv9;
                Object object10;
                Object value$iv$iv;
                void $this$cache$iv$iv;
                $composer.startReplaceGroup(-1440785391);
                MutableState $composer$iv = $composer;
                Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
                it$iv7 = $composer$iv;
                boolean invalid$iv$iv2 = $composer$iv.changed(null) | $composer$iv.changed((Object)scope$iv);
                Object it$iv$iv = $this$cache$iv$iv.rememberedValue();
                if (invalid$iv$iv2 || it$iv$iv == Composer.Companion.getEmpty()) {
                    value$iv$iv = Scope.get$default((Scope)scope$iv, (KClass)Reflection.getOrCreateKotlinClass(SessionManager.class), null, null, (int)4, null);
                    $this$cache$iv$iv.updateRememberedValue(value$iv$iv);
                    object10 = value$iv$iv;
                } else {
                    object10 = it$iv$iv;
                }
                value$iv$iv = object10;
                value$iv$iv = object10;
                sessionManager = (SessionManager)object10;
                Object object11 = sessionManager;
                AppNavigator appNavigator2 = navigator;
                scope$iv = $composer;
                boolean invalid$iv3 = $composer.changedInstance(sessionManager) | $composer.changedInstance((Object)navigator);
                it$iv7 = $this$cache$iv9.rememberedValue();
                if (invalid$iv3 || it$iv7 == Composer.Companion.getEmpty()) {
                    AppNavigator invalid$iv$iv2 = appNavigator2;
                    it$iv7 = object11;
                    function2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((SessionManager)sessionManager, navigator, (MutableState<Boolean>)showSessionExpiredDialog$delegate, null){
                        private int label;
                        private /* synthetic */ SessionManager $sessionManager;
                        private /* synthetic */ AppNavigator $navigator;
                        private /* synthetic */ MutableState<Boolean> $showSessionExpiredDialog$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$sessionManager = var1_1;
                            this.$navigator = var2_2;
                            this.$showSessionExpiredDialog$delegate = var3_3;
                            super(2, $completion);
                        }

                        /*
                         * WARNING - void declaration
                         * Enabled force condition propagation
                         * Lifted jumps to return sites
                         */
                        public final Object invokeSuspend(Object $result) {
                            Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    this.label = 1;
                                    if (this.$sessionManager.getLogoutEvents().collect(new FlowCollector(this.$navigator, this.$showSessionExpiredDialog$delegate){
                                        private /* synthetic */ AppNavigator $navigator;
                                        private /* synthetic */ MutableState<Boolean> $showSessionExpiredDialog$delegate;
                                        {
                                            void var2_2;
                                            void var1_1;
                                            this.$navigator = var1_1;
                                            this.$showSessionExpiredDialog$delegate = var2_2;
                                        }

                                        private Object emit$3356b301$69c81b0(LogoutReason reason) {
                                            switch (AppNavigation.4.WhenMappings.$EnumSwitchMapping$0[reason.ordinal()]) {
                                                case 1: {
                                                    this.$navigator.resetTo(HomeKey.INSTANCE);
                                                    AppNavigationKt.access$AppNavigation$lambda$7(this.$showSessionExpiredDialog$delegate, true);
                                                    break;
                                                }
                                                case 2: {
                                                    break;
                                                }
                                                default: {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }, (Continuation)this) != object) throw new KotlinNothingValueException();
                                    return object;
                                }
                                case 1: {
                                    void var1_1;
                                    ResultKt.throwOnFailure((Object)var1_1);
                                    throw new KotlinNothingValueException();
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
                    object11 = it$iv7;
                    appNavigator2 = invalid$iv$iv2;
                    Function2 value$iv222 = function2;
                    $this$cache$iv9.updateRememberedValue((Object)value$iv222);
                    object9 = value$iv222;
                } else {
                    object9 = it$iv7;
                }
                sessionManager = (Function2)object9;
                EffectsKt.LaunchedEffect((Object)object11, (Object)appNavigator2, (Function2)sessionManager, (Composer)$composer, (int)SessionManager.$stable);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1440314501);
                $composer.endReplaceGroup();
            }
            int value$iv222 = 6;
            sessionManager = $composer;
            String value$iv222 = "app-navigation";
            Intrinsics.checkNotNullParameter((Object)"app-navigation", (String)"prefix");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)565154131, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.rememberNavigationScopeId (NavigationScopeId.kt:14)");
            }
            if (($this$cache$iv9 = sessionManager.rememberedValue()) == Composer.Companion.getEmpty()) {
                value$iv222 = NavigationScopeIdKt.createNavigationScopeId(value$iv222);
                sessionManager.updateRememberedValue((Object)value$iv222);
                object = value$iv222;
            } else {
                object = $this$cache$iv9;
            }
            String string2 = (String)object;
            value$iv222 = string2;
            value$iv222 = string2;
            sessionManager = string2;
            sessionManager = string2;
            $this$cache$iv9 = (Function2)ComposableLambdaKt.rememberComposableLambda((int)855437672, (boolean)true, (arg_0, arg_1) -> AppNavigationKt.AppNavigation$lambda$13(isChristmasSeason, startupRuntimeEnabled, isAppReady, currentDestination, navigator, onNavigationConsumed, startSplashAnimation, startupReady, onStartupReady, startupDestinationHandled$delegate, showSessionExpiredDialog$delegate, navigateTo, backStack, snackbarHostState, arg_0, arg_1), (Composer)$composer, (int)54);
            MutableState $composer$iv = $composer;
            it$iv7 = KoinApplicationKt.getKoin((Composer)$composer$iv, (int)0);
            void scopeId$iv$iv = scopeID$iv;
            TypeQualifier qualifier$iv$iv = new TypeQualifier(Reflection.getOrCreateKotlinClass(AppNavigationScope.class));
            Scope scope = this_$iv$iv.getScopeRegistry().getScopeOrNull((String)scopeId$iv$iv);
            if (scope == null) {
                scope = Koin.createScope$default((Koin)this_$iv$iv, (String)scopeId$iv$iv, (Qualifier)((Qualifier)qualifier$iv$iv), null, null, (int)12, null);
            }
            Scope scope2 = scope;
            KoinScopeKt.OnKoinScope((Scope)scope, (Function2)content$iv, (Composer)$composer$iv, (int)48);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            String string3;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AppNavigationKt.AppNavigation$lambda$14(string3, (Function0)var1_1, (Function0)var2_2, (boolean)var3_3, isChristmasSeason, startSplashAnimation, startupRuntimeEnabled, $changed, n, arg_0, arg_1));
            return;
        }
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalHomeChristmasGreetingEnabled() {
        return LocalHomeChristmasGreetingEnabled;
    }

    private static final boolean AppNavigation$lambda$6(MutableState<Boolean> $showSessionExpiredDialog$delegate) {
        State state2 = (State)$showSessionExpiredDialog$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void AppNavigation$lambda$7(MutableState<Boolean> $showSessionExpiredDialog$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean AppNavigation$lambda$9(MutableState<Boolean> $startupDestinationHandled$delegate) {
        State state2 = (State)$startupDestinationHandled$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void AppNavigation$lambda$10(MutableState<Boolean> $startupDestinationHandled$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final Unit AppNavigation$lambda$0$0() {
        return Unit.INSTANCE;
    }

    private static final Unit AppNavigation$lambda$1$0() {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AppNavigation$lambda$2$0(SavedStateConfiguration.Builder $this$SavedStateConfiguration) {
        SavedStateConfiguration.Builder builder;
        void var2_3;
        void var3_4;
        PolymorphicModuleBuilder builder$iv;
        Intrinsics.checkNotNullParameter((Object)$this$SavedStateConfiguration, (String)"$this$SavedStateConfiguration");
        SavedStateConfiguration.Builder builder$iv2 = new SerializersModuleBuilder();
        SerializersModuleBuilder serializersModuleBuilder = builder$iv2;
        SavedStateConfiguration.Builder builder2 = $this$SavedStateConfiguration;
        KClass baseClass$iv = Reflection.getOrCreateKotlinClass(NavKey.class);
        PolymorphicModuleBuilder $this$AppNavigation_u24lambda_u242_u240_u240_u240 = builder$iv = new PolymorphicModuleBuilder(baseClass$iv, null);
        builder$iv.subclass(Reflection.getOrCreateKotlinClass(SplashKey.class), SplashKey.INSTANCE.serializer());
        $this$AppNavigation_u24lambda_u242_u240_u240_u240.subclass(Reflection.getOrCreateKotlinClass(HomeKey.class), HomeKey.INSTANCE.serializer());
        $this$AppNavigation_u24lambda_u242_u240_u240_u240.subclass(Reflection.getOrCreateKotlinClass(NotificationsKey.class), NotificationsKey.INSTANCE.serializer());
        $this$AppNavigation_u24lambda_u242_u240_u240_u240.subclass(Reflection.getOrCreateKotlinClass(AnimeDetailKey.class), AnimeDetailKey.Companion.serializer());
        $this$AppNavigation_u24lambda_u242_u240_u240_u240.subclass(Reflection.getOrCreateKotlinClass(AnimeListKey.class), AnimeListKey.Companion.serializer());
        $this$AppNavigation_u24lambda_u242_u240_u240_u240.subclass(Reflection.getOrCreateKotlinClass(CalendarKey.class), CalendarKey.INSTANCE.serializer());
        $this$AppNavigation_u24lambda_u242_u240_u240_u240.subclass(Reflection.getOrCreateKotlinClass(DebugKey.class), DebugKey.INSTANCE.serializer());
        $this$AppNavigation_u24lambda_u242_u240_u240_u240.subclass(Reflection.getOrCreateKotlinClass(EpisodesKey.class), EpisodesKey.Companion.serializer());
        $this$AppNavigation_u24lambda_u242_u240_u240_u240.subclass(Reflection.getOrCreateKotlinClass(LanguageSelectionKey.class), LanguageSelectionKey.Companion.serializer());
        $this$AppNavigation_u24lambda_u242_u240_u240_u240.subclass(Reflection.getOrCreateKotlinClass(PlayerKey.class), PlayerKey.Companion.serializer());
        $this$AppNavigation_u24lambda_u242_u240_u240_u240.subclass(Reflection.getOrCreateKotlinClass(LoginKey.class), LoginKey.INSTANCE.serializer());
        $this$AppNavigation_u24lambda_u242_u240_u240_u240.subclass(Reflection.getOrCreateKotlinClass(RegisterKey.class), RegisterKey.INSTANCE.serializer());
        $this$AppNavigation_u24lambda_u242_u240_u240_u240.subclass(Reflection.getOrCreateKotlinClass(PasswordRecoveryKey.class), PasswordRecoveryKey.INSTANCE.serializer());
        $this$AppNavigation_u24lambda_u242_u240_u240_u240.subclass(Reflection.getOrCreateKotlinClass(ProfileListKey.class), ProfileListKey.Companion.serializer());
        $this$AppNavigation_u24lambda_u242_u240_u240_u240.subclass(Reflection.getOrCreateKotlinClass(DownloadsKey.class), DownloadsKey.INSTANCE.serializer());
        $this$AppNavigation_u24lambda_u242_u240_u240_u240.subclass(Reflection.getOrCreateKotlinClass(SettingsKey.class), SettingsKey.INSTANCE.serializer());
        $this$AppNavigation_u24lambda_u242_u240_u240_u240.subclass(Reflection.getOrCreateKotlinClass(GenreResultsKey.class), GenreResultsKey.Companion.serializer());
        var3_4.subclass(Reflection.getOrCreateKotlinClass(KawaiiPointsKey.class), KawaiiPointsKey.INSTANCE.serializer());
        var2_3.buildTo(serializersModuleBuilder);
        builder2.setSerializersModule(builder.build());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1024123271, startOffset=9303, endOffset=10525)
    private static final Unit AppNavigation$lambda$13$0$0$0(NavKey $key, State $startupReady, State $onStartupReady, NavEntry $entry, MutableState $startupDestinationHandled$delegate, NavKey it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var3_3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1024123271, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:187)");
            }
            if (!($key instanceof SplashKey)) {
                Object object;
                NavKey navKey;
                void $this$cache$iv;
                NavKey this_$iv;
                $composer.startReplaceGroup(1791383878);
                $key = (CompositionLocal)LocalLifecycleOwnerKt.getLocalLifecycleOwner();
                it = $composer;
                Object object2 = it.consume((CompositionLocal)this_$iv);
                NavKey lifecycle = ((LifecycleOwner)object2).getLifecycle();
                Lifecycle lifecycle2 = lifecycle;
                Object object3 = $startupReady.getValue();
                it = $composer;
                boolean invalid$iv = $composer.changed((Object)$startupReady) | $composer.changedInstance((Object)lifecycle) | $composer.changed((Object)$onStartupReady);
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    NavKey value$iv;
                    void var2_2;
                    void var1_1;
                    it$iv = object3;
                    Lifecycle lifecycle3 = lifecycle2;
                    lifecycle = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((State<Boolean>)var1_1, (Lifecycle)lifecycle, (State<? extends Function0<Unit>>)var2_2, (MutableState<Boolean>)$startupDestinationHandled$delegate, null){
                        private int label;
                        private /* synthetic */ State<Boolean> $startupReady;
                        private /* synthetic */ Lifecycle $lifecycle;
                        private /* synthetic */ State<Function0<Unit>> $onStartupReady;
                        private /* synthetic */ MutableState<Boolean> $startupDestinationHandled$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$startupReady = var1_1;
                            this.$lifecycle = var2_2;
                            this.$onStartupReady = var3_3;
                            this.$startupDestinationHandled$delegate = $startupDestinationHandled$delegate;
                            super(2, $completion);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        public final Object invokeSuspend(Object $result) {
                            var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    if (!((Boolean)this.$startupReady.getValue()).booleanValue() || AppNavigationKt.access$AppNavigation$lambda$9(this.$startupDestinationHandled$delegate)) {
                                        return Unit.INSTANCE;
                                    }
                                    this.label = 1;
                                    if (FlowKt.first((Flow)((Flow)this.$lifecycle.getCurrentStateFlow()), (Function2)((Function2)new Function2<Lifecycle.State, Continuation<? super Boolean>, Object>(null){
                                        private int label;
                                        private /* synthetic */ Object L$0;
                                        {
                                            super(2, (Continuation)var1_1);
                                            void var1_1;
                                        }

                                        /*
                                         * WARNING - void declaration
                                         */
                                        public final Object invokeSuspend(Object $result) {
                                            void var1_1;
                                            Lifecycle.State state2 = (Lifecycle.State)this.L$0;
                                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            ResultKt.throwOnFailure((Object)var1_1);
                                            return Boxing.boxBoolean((boolean)state2.isAtLeast(Lifecycle.State.RESUMED));
                                        }

                                        /*
                                         * WARNING - void declaration
                                         */
                                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                            void var1_1;
                                            AppNavigation.5.startupAwareProvider.1.1.1.1.1 var2_2;
                                            var2_2 = new /* invalid duplicate definition of identical inner class */;
                                            v0.L$0 = var1_1;
                                            return (Continuation)var2_2;
                                        }

                                        /*
                                         * WARNING - void declaration
                                         */
                                        private Object invoke(Lifecycle.State p1, Continuation<? super Boolean> p2) {
                                            void var2_2;
                                            void var1_1;
                                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                        }
                                    }), (Continuation)((Continuation)this)) == var2_2) {
                                        return var2_2;
                                    }
                                    ** GOTO lbl13
                                }
                                case 1: {
                                    ResultKt.throwOnFailure((Object)$result);
lbl13:
                                    // 2 sources

                                    this.label = 2;
                                    if (MonotonicFrameClockKt.withFrameNanos((Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, invokeSuspend$lambda$0(long ), (Ljava/lang/Long;)Lkotlin/Unit;)(), (Continuation)((Continuation)this)) == var2_2) {
                                        return var2_2;
                                    }
                                    ** GOTO lbl19
                                }
                                case 2: {
                                    ResultKt.throwOnFailure((Object)var1_1);
lbl19:
                                    // 2 sources

                                    if (!AppNavigationKt.access$AppNavigation$lambda$9(this.$startupDestinationHandled$delegate)) {
                                        AppNavigationKt.access$AppNavigation$lambda$10(this.$startupDestinationHandled$delegate, true);
                                        ((Function0)this.$onStartupReady.getValue()).invoke();
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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

                        private static final Unit invokeSuspend$lambda$0(long it) {
                            return Unit.INSTANCE;
                        }
                    };
                    lifecycle2 = lifecycle3;
                    object3 = it$iv;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = navKey;
                } else {
                    object = it$iv;
                }
                navKey = (Function2)object;
                EffectsKt.LaunchedEffect((Object)lifecycle2, (Object)object3, (Function2)navKey, (Composer)$composer, (int)0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1792463081);
                $composer.endReplaceGroup();
            }
            var3_3.Content($composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final NavEntry AppNavigation$lambda$13$0$0(Function1 $provider, State $startupReady, State $onStartupReady, MutableState $startupDestinationHandled$delegate, NavKey key) {
        void var3_3;
        Function1 function1;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        Function1 entry = (NavEntry)$provider.invoke((Object)key);
        NavKey navKey = key;
        NavigationSurface surface = Intrinsics.areEqual((Object)navKey, (Object)SplashKey.INSTANCE) ? NavigationSurface.SPLASH : (navKey instanceof PlayerKey ? NavigationSurface.VIDEO : null);
        Map metadata = surface == null ? entry.getMetadata() : MapsKt.plus((Map)entry.getMetadata(), (Pair)TuplesKt.to((Object)NavigationSurfaceKey, (Object)((Object)surface)));
        return new NavEntry((Object)key, entry.getContentKey(), metadata, (Function3)ComposableLambdaKt.composableLambdaInstance((int)-1024123271, (boolean)true, (arg_0, arg_1, arg_2) -> AppNavigationKt.AppNavigation$lambda$13$0$0$0(key, (State)var1_1, (State)var2_2, (NavEntry)function1, (MutableState)var3_3, arg_0, arg_1, arg_2)));
    }

    private static final Unit AppNavigation$lambda$13$2$0$0$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final ContentTransform AppNavigation$lambda$13$2$0$1$0(AnimatedContentTransitionScope $this$NavDisplay) {
        TweenSpec tweenSpec;
        void var2_2;
        void var1_4;
        boolean bl;
        Object object;
        Intrinsics.checkNotNullParameter((Object)$this$NavDisplay, (String)"$this$NavDisplay");
        Object $this$any$iv = ((Scene)$this$NavDisplay.getInitialState()).getEntries();
        if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
            Iterator iterator = $this$any$iv.iterator();
            while (iterator.hasNext()) {
                $this$any$iv = iterator.next();
                object = (NavEntry)$this$any$iv;
                if (!(object.getMetadata().get(NavigationSurfaceKey) == NavigationSurface.SPLASH)) continue;
                bl = true;
                break;
            }
        } else {
            bl = false;
        }
        boolean fromSplash = bl;
        TweenSpec $this$any$iv2 = CollectionsKt.plus((Collection)((Scene)$this$NavDisplay.getInitialState()).getEntries(), (Iterable)((Scene)$this$NavDisplay.getTargetState()).getEntries());
        if (!($this$any$iv2 instanceof Collection) || !((Collection)$this$any$iv2).isEmpty()) {
            $this$any$iv = $this$any$iv2.iterator();
            while ($this$any$iv.hasNext()) {
                object = $this$any$iv.next();
                $this$any$iv2 = object;
                if (!($this$any$iv2.getMetadata().get(NavigationSurfaceKey) == NavigationSurface.VIDEO)) continue;
                v1 = true;
                break;
            }
        } else {
            boolean includesVideo;
            v1 = includesVideo = false;
        }
        if (var1_4 != false) {
            return AnimatedContentKt.togetherWith((EnterTransition)EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)700, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null), (ExitTransition)EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)700, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null));
        }
        if (var2_2 != false) {
            return AnimatedContentKt.togetherWith((EnterTransition)EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)260, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null), (ExitTransition)EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)180, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null));
        }
        TweenSpec enter = AnimationSpecKt.tween$default((int)260, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null);
        return AnimatedContentKt.togetherWith((EnterTransition)EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec)((FiniteAnimationSpec)enter), (float)0.0f, (int)2, null).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default((FiniteAnimationSpec)((FiniteAnimationSpec)tweenSpec), (float)0.96f, (long)0L, (int)4, null)), (ExitTransition)EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)180, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null));
    }

    private static final ContentTransform AppNavigation$lambda$13$2$0$2$0(AnimatedContentTransitionScope $this$NavDisplay) {
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)$this$NavDisplay, (String)"$this$NavDisplay");
        Iterable $this$any$iv = CollectionsKt.plus((Collection)((Scene)$this$NavDisplay.getInitialState()).getEntries(), (Iterable)((Scene)$this$NavDisplay.getTargetState()).getEntries());
        if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
            Iterable iterable;
            iterable = iterable.iterator();
            while (iterable.hasNext()) {
                Object object = iterable.next();
                if (!((object = (NavEntry)object).getMetadata().get(NavigationSurfaceKey) == NavigationSurface.VIDEO)) continue;
                bl = true;
                break;
            }
        } else {
            bl = false;
        }
        return AppNavigationKt.popTransition(bl);
    }

    private static final ContentTransform AppNavigation$lambda$13$2$0$3$0(AnimatedContentTransitionScope $this$NavDisplay, int it) {
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)$this$NavDisplay, (String)"$this$NavDisplay");
        Iterable $this$any$iv = CollectionsKt.plus((Collection)((Scene)$this$NavDisplay.getInitialState()).getEntries(), (Iterable)((Scene)$this$NavDisplay.getTargetState()).getEntries());
        if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
            Iterable iterable;
            iterable = iterable.iterator();
            while (iterable.hasNext()) {
                Object object = iterable.next();
                if (!((object = (NavEntry)object).getMetadata().get(NavigationSurfaceKey) == NavigationSurface.VIDEO)) continue;
                bl = true;
                break;
            }
        } else {
            bl = false;
        }
        return AppNavigationKt.popTransition(bl);
    }

    private static final Unit AppNavigation$lambda$13$2$0$5$0(AppNavigator $navigator, MutableState $showSessionExpiredDialog$delegate) {
        AppNavigator appNavigator;
        AppNavigationKt.AppNavigation$lambda$7((MutableState<Boolean>)$showSessionExpiredDialog$delegate, false);
        appNavigator.navigateTo(LoginKey.INSTANCE);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-678627800, startOffset=11462, endOffset=15620)
    private static final Unit AppNavigation$lambda$13$2(AppNavigator $navigator, NavBackStack $backStack, Function1 $startupAwareProvider, SnackbarHostState $snackbarHostState, boolean $isAppReady, NavKey $currentDestination, ChristmasGiftStatus $gift, boolean $startupRuntimeEnabled, MutableState $showSessionExpiredDialog$delegate, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            boolean bl;
            Object object;
            Object object2;
            Function1 function1;
            Object object3;
            Object value$iv;
            Function1 function12;
            Object object4;
            Function0 $this$cache$iv;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-678627800, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigation.<anonymous>.<anonymous> (AppNavigation.kt:225)");
            }
            Modifier $changed2 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Composer $composer$iv = $composer;
            $composer = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$composer, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            Object localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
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
            BoxScope $this$AppNavigation_u24lambda_u2413_u242_u240 = (BoxScope)BoxScopeInstance.INSTANCE;
            LockLandscapeOrientation_desktopKt.LockLandscapeOrientation($navigator.isPlayerActive(), $composer, 0);
            Composer composer = new NavEntryDecorator[2];
            Composer compositeKeyHash$iv$iv22 = composer;
            composer[0] = SaveableStateHolderNavEntryDecoratorKt.rememberSaveableStateHolderNavEntryDecorator(null, (Composer)$composer, (int)0, (int)1);
            compositeKeyHash$iv$iv22[1] = ViewModelStoreNavEntryDecoratorKt.rememberViewModelStoreNavEntryDecorator(null, (Composer)$composer, (int)0, (int)1);
            localMap$iv$iv = CollectionsKt.listOf((Object[])compositeKeyHash$iv$iv22);
            List list = (List)$backStack;
            Object v2 = null;
            Object v3 = null;
            compositeKeyHash$iv$iv22 = $composer;
            boolean invalid$iv22 = $composer.changedInstance((Object)$navigator);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
                List invalid$iv22 = list;
                it$iv = () -> AppNavigationKt.AppNavigation$lambda$13$2$0$0$0($navigator);
                list = invalid$iv22;
                v2 = null;
                v3 = null;
                value$iv = it$iv;
                $this$cache$iv.updateRememberedValue(value$iv);
                object4 = value$iv;
            } else {
                object4 = value$iv;
            }
            Object object5 = $this$cache$iv = (Function0)object4;
            Object object6 = localMap$iv$iv;
            Object v7 = null;
            Object v8 = null;
            Object v9 = null;
            Object v10 = null;
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                localMap$iv$iv = object6;
                it$iv = object5;
                List invalid$iv22 = list;
                function12 = AppNavigationKt::AppNavigation$lambda$13$2$0$1$0;
                list = invalid$iv22;
                v2 = null;
                v3 = null;
                object5 = it$iv;
                object6 = localMap$iv$iv;
                v7 = null;
                v8 = null;
                v9 = null;
                v10 = null;
                value$iv = function12;
                $this$cache$iv.updateRememberedValue(value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv;
            }
            $this$cache$iv = (Function1)object3;
            Function1 function13 = $this$cache$iv;
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                function12 = function13;
                value$iv = object6;
                it$iv = object5;
                List invalid$iv22 = list;
                function1 = AppNavigationKt::AppNavigation$lambda$13$2$0$2$0;
                list = invalid$iv22;
                v2 = null;
                v3 = null;
                object5 = it$iv;
                object6 = value$iv;
                v7 = null;
                v8 = null;
                v9 = null;
                v10 = null;
                function13 = function12;
                value$iv = function1;
                $this$cache$iv.updateRememberedValue(value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            $this$cache$iv = (Function1)object2;
            Function1 function14 = $this$cache$iv;
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                function1 = function14;
                function12 = function13;
                value$iv = object6;
                it$iv = object5;
                List invalid$iv22 = list;
                Function2 function2 = AppNavigationKt::AppNavigation$lambda$13$2$0$3$0;
                list = invalid$iv22;
                v2 = null;
                v3 = null;
                object5 = it$iv;
                object6 = value$iv;
                v7 = null;
                v8 = null;
                v9 = null;
                v10 = null;
                function13 = function12;
                function14 = function1;
                value$iv = function2;
                $this$cache$iv.updateRememberedValue(value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            $this$cache$iv = (Function2)object;
            NavDisplayKt.NavDisplay((List)list, v2, v3, (Function0)object5, (List)object6, v7, v8, v9, v10, (Function1)function13, (Function1)function14, (Function2)$this$cache$iv, (Function1)$startupAwareProvider, (Composer)$composer, (int)0x30000000, (int)54, (int)486);
            if (CollectionsKt.lastOrNull((List)((List)$backStack)) instanceof HomeKey) {
                $composer.startReplaceGroup(943285667);
                boolean $this$cache$iv2 = Dimens.layoutInfo($composer, 6).getFormFactor() == AppFormFactor.PHONE;
                $composer.endReplaceGroup();
                bl = $this$cache$iv2;
            } else {
                $composer.startReplaceGroup(-822914158);
                $composer.endReplaceGroup();
                bl = false;
            }
            boolean value$iv2 = bl;
            float extraBottomPadding = bl ? Dp.constructor-impl((float)80.0f) : Dp.constructor-impl((float)0.0f);
            SnackbarHostKt.SnackbarHost((SnackbarHostState)$snackbarHostState, (Modifier)PaddingKt.padding-3ABfNKs((Modifier)PaddingKt.padding-qDBjuR0$default((Modifier)WindowInsetsPadding_skikoKt.navigationBarsPadding((Modifier)$this$AppNavigation_u24lambda_u2413_u242_u240.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomCenter())), (float)0.0f, (float)0.0f, (float)0.0f, (float)extraBottomPadding, (int)7, null), (float)Dp.constructor-impl((float)16.0f)), ComposableSingletons$AppNavigationKt.INSTANCE.getLambda$-1457465733$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)390, (int)0);
            if ($isAppReady && !($currentDestination instanceof SplashKey) && !AppNavigationKt.AppNavigation$lambda$6((MutableState<Boolean>)$showSessionExpiredDialog$delegate)) {
                Function2 function2;
                $composer.startReplaceGroup(-822053004);
                ChristmasGiftStatus christmasGiftStatus = $gift;
                if (UpdateInstaller_desktopKt.getUpdatePlatform() == UpdatePlatform.ANDROID) {
                    $composer.startReplaceGroup(-821905073);
                    $composer.endReplaceGroup();
                    function2 = null;
                } else {
                    Function2 invalid$iv22;
                    Object object7;
                    $composer.startReplaceGroup(-821891866);
                    Composer $this$cache$iv3 = $composer;
                    Object it$iv2 = $this$cache$iv3.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        void var3_5;
                        ChristmasGiftStatus invalid$iv22;
                        christmasGiftStatus = invalid$iv22 = christmasGiftStatus;
                        Function2 value$iv3 = (Function2)new Function2<String, Continuation<? super Unit>, Object>((SnackbarHostState)var3_5, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ SnackbarHostState $snackbarHostState;
                            {
                                void var2_2;
                                void var1_1;
                                this.$snackbarHostState = var1_1;
                                super(2, (Continuation)var2_2);
                            }

                            /*
                             * WARNING - void declaration
                             * Enabled force condition propagation
                             * Lifted jumps to return sites
                             */
                            public final Object invokeSuspend(Object $result) {
                                String string2 = (String)this.L$0;
                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        void message;
                                        ResultKt.throwOnFailure((Object)$result);
                                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)string2);
                                        this.label = 1;
                                        if (SnackbarHostState.showSnackbar$default((SnackbarHostState)this.$snackbarHostState, (String)message, null, (boolean)false, null, (Continuation)((Continuation)this), (int)14, null) != object) return Unit.INSTANCE;
                                        return object;
                                    }
                                    case 1: {
                                        void var1_1;
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                AppNavigation.5.2.1.5.1 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(String p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        };
                        $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                        object7 = value$iv3;
                    } else {
                        object7 = it$iv2;
                    }
                    Function2 function22 = invalid$iv22 = (Function2)object7;
                    $composer.endReplaceGroup();
                    function2 = function22;
                }
                ChristmasGiftDialogKt.ChristmasGiftHost(christmasGiftStatus, function2, $composer, ChristmasGiftStatus.$stable, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-821745484);
                $composer.endReplaceGroup();
            }
            if (AppNavigationKt.AppNavigation$lambda$6((MutableState<Boolean>)$showSessionExpiredDialog$delegate)) {
                Object object8;
                void $this$cache$iv4;
                $composer.startReplaceGroup(-821692784);
                Composer invalid$iv22 = $composer;
                boolean invalid$iv3 = $composer.changedInstance((Object)$navigator);
                Object it$iv3 = $this$cache$iv4.rememberedValue();
                if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                    Function0 value$iv4 = () -> AppNavigationKt.AppNavigation$lambda$13$2$0$5$0($navigator, $showSessionExpiredDialog$delegate);
                    $this$cache$iv4.updateRememberedValue((Object)value$iv4);
                    object8 = value$iv4;
                } else {
                    object8 = it$iv3;
                }
                Function0 function02 = (Function0)object8;
                SessionExpiredDialogKt.SessionExpiredDialog((Function0<Unit>)function02, $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-821504428);
                $composer.endReplaceGroup();
            }
            if ($startupRuntimeEnabled && $isAppReady && !($currentDestination instanceof SplashKey) && !AppNavigationKt.AppNavigation$lambda$6((MutableState<Boolean>)$showSessionExpiredDialog$delegate)) {
                Function0 function03;
                Function0 function04;
                void $this$cache$iv$iv;
                void var1_3;
                $composer.startReplaceGroup(-821379467);
                Composer $composer$iv3 = $composer;
                Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv3, (int)0);
                Composer it$iv2 = $composer$iv3;
                boolean invalid$iv$iv = $composer$iv3.changed(null) | var1_3.changed((Object)scope$iv);
                Object it$iv$iv = $this$cache$iv$iv.rememberedValue();
                if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                    Function0 value$iv$iv = Scope.get$default((Scope)scope$iv, (KClass)Reflection.getOrCreateKotlinClass(SessionManager.class), null, null, (int)4, null);
                    $this$cache$iv$iv.updateRememberedValue((Object)value$iv$iv);
                    function03 = function04;
                } else {
                    void var2_4;
                    function03 = var2_4;
                }
                function04 = function03;
                function04 = function03;
                PremiumDeviceConflictHostKt.PremiumDeviceConflictHost((SessionManager)function03, $composer, SessionManager.$stable);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-821288172);
                $composer.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var9_11;
            var9_11.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=855437672, startOffset=8698, endOffset=15626)
    private static final Unit AppNavigation$lambda$13(boolean $isChristmasSeason, boolean $startupRuntimeEnabled, boolean $isAppReady, NavKey $currentDestination, AppNavigator $navigator, Function0 $onNavigationConsumed, boolean $startSplashAnimation, State $startupReady, State $onStartupReady, MutableState $startupDestinationHandled$delegate, MutableState $showSessionExpiredDialog$delegate, String $navigateTo, NavBackStack $backStack, SnackbarHostState $snackbarHostState, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var1_1;
            void var3_3;
            void var2_2;
            boolean bl;
            Object object;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)855437672, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigation.<anonymous> (AppNavigation.kt:176)");
            }
            Function1 provider = EntryProviderKt.koinEntryProvider(null, (Composer)$composer, (int)0, (int)1);
            Composer composer = $composer;
            boolean invalid$iv = $composer.changed((Object)provider);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Function1 value$iv = arg_0 -> AppNavigationKt.AppNavigation$lambda$13$0$0(provider, $startupReady, $onStartupReady, $startupDestinationHandled$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            $onStartupReady = (Function1)object;
            Function1 startupAwareProvider2 = $onStartupReady;
            ChristmasEffects christmasEffects = ChristmasEffectsKt.rememberChristmasEffects($isChristmasSeason, $startupRuntimeEnabled, $composer, 0);
            ChristmasGiftStatus gift = ChristmasGiftDialogKt.rememberChristmasGiftStatus($startupRuntimeEnabled, $composer, 0);
            boolean homeGreetingEnabled = $startupRuntimeEnabled && $isAppReady && $currentDestination instanceof HomeKey && !AppNavigationKt.AppNavigation$lambda$6((MutableState<Boolean>)$showSessionExpiredDialog$delegate) && gift.getActive() == null;
            ProvidedValue[] providedValueArray = new ProvidedValue[8];
            ProvidedValue[] providedValueArray2 = providedValueArray;
            providedValueArray[0] = AppNavigatorKt.getLocalNavigator().provides((Object)$navigator);
            Function0 function0 = $onNavigationConsumed;
            ProvidableCompositionLocal<Function0<Unit>> providableCompositionLocal = AppNavigatorKt.getLocalHomeNotificationOpened();
            ProvidedValue[] providedValueArray3 = providedValueArray2;
            boolean bl2 = Intrinsics.areEqual((Object)$navigateTo, (Object)"home");
            providedValueArray3[1] = providableCompositionLocal.provides(bl2 ? function0 : null);
            providedValueArray2[2] = AppNavigationGraphKt.getLocalAppReady().provides((Object)$isAppReady);
            providedValueArray2[3] = SeasonalBrandingKt.getLocalChristmasSeason().provides((Object)bl);
            providedValueArray2[4] = ChristmasEffectsKt.getLocalChristmasEffects().provides((Object)christmasEffects);
            providedValueArray2[5] = ChristmasGiftDialogKt.getLocalChristmasGiftActive().provides((Object)(gift.getActive() != null ? 1 : 0));
            providedValueArray2[6] = LocalHomeChristmasGreetingEnabled.provides((Object)homeGreetingEnabled);
            providedValueArray2[7] = AppNavigationGraphKt.getLocalStartSplashAnimation().provides((Object)$startSplashAnimation);
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue[])providedValueArray2, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-678627800, (boolean)true, (arg_0, arg_1) -> AppNavigationKt.AppNavigation$lambda$13$2($navigator, $backStack, startupAwareProvider2, $snackbarHostState, (boolean)var2_2, (NavKey)var3_3, gift, (boolean)var1_1, $showSessionExpiredDialog$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)48);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AppNavigation$lambda$14(String $navigateTo, Function0 $onNavigationConsumed, Function0 $onSplashAnimationFinished, boolean $isAppReady, boolean $isChristmasSeason, boolean $startSplashAnimation, boolean $startupRuntimeEnabled, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AppNavigationKt.AppNavigation($navigateTo, (Function0<Unit>)var1_1, (Function0<Unit>)var2_2, (boolean)var3_3, $isChristmasSeason, $startSplashAnimation, $startupRuntimeEnabled, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    private static final boolean LocalHomeChristmasGreetingEnabled$lambda$0() {
        return false;
    }

    public static final /* synthetic */ void access$AppNavigation$lambda$7(MutableState $showSessionExpiredDialog$delegate, boolean bl) {
        AppNavigationKt.AppNavigation$lambda$7((MutableState<Boolean>)$showSessionExpiredDialog$delegate, true);
    }

    public static final /* synthetic */ boolean access$AppNavigation$lambda$9(MutableState $startupDestinationHandled$delegate) {
        MutableState mutableState = $startupDestinationHandled$delegate;
        mutableState = (State)mutableState;
        return (Boolean)mutableState.getValue();
    }

    public static final /* synthetic */ void access$AppNavigation$lambda$10(MutableState $startupDestinationHandled$delegate, boolean bl) {
        boolean bl2 = true;
        MutableState mutableState = $startupDestinationHandled$delegate;
        Boolean bl3 = bl2;
        mutableState.setValue((Object)bl3);
    }
}

