/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.DisposableEffectResult
 *  androidx.compose.runtime.DisposableEffectScope
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelStore
 *  androidx.lifecycle.ViewModelStoreOwner
 *  androidx.lifecycle.viewmodel.CreationExtras
 *  androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.EmptyCoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.reflect.KFunction
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.parameter.ParametersHolder
 *  org.koin.core.parameter.ParametersHolderKt
 *  org.koin.core.scope.Scope
 *  org.koin.viewmodel.CreationExtrasExtKt
 *  org.koin.viewmodel.GetViewModelKt
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.darkdeveloper.kawaiianimes.data.ads.AdFailure;
import com.darkdeveloper.kawaiianimes.data.ads.AdLoadStage;
import com.darkdeveloper.kawaiianimes.data.ads.AdManager;
import com.darkdeveloper.kawaiianimes.data.ads.AdPlacement;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftGate;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailScreenKt;
import com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel;
import com.darkdeveloper.kawaiianimes.ui.auth.PlatformAuthScreens_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffects;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffectsKt;
import com.darkdeveloper.kawaiianimes.ui.branding.SeasonalBrandingKt;
import com.darkdeveloper.kawaiianimes.ui.debug.DebugSyncScreenKt;
import com.darkdeveloper.kawaiianimes.ui.debug.DebugSyncViewModel;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarViewModel;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel;
import com.darkdeveloper.kawaiianimes.ui.downloads.PlatformDownloadsScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreenKt;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel;
import com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreViewModel;
import com.darkdeveloper.kawaiianimes.ui.explore.PlatformExploreScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.genres.DesktopGenreResultsScreenKt;
import com.darkdeveloper.kawaiianimes.ui.genres.GenresViewModel;
import com.darkdeveloper.kawaiianimes.ui.navigation.AnimeDetailKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.AnimeListKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationGraphKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigation_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigatorKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.CalendarKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.DebugKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.DownloadedPlaybackKt;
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
import com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButtonKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel;
import com.darkdeveloper.kawaiianimes.ui.points.PlatformKawaiiPointsScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel;
import com.darkdeveloper.kawaiianimes.ui.profile.PlatformProfileListScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListViewModel;
import com.darkdeveloper.kawaiianimes.ui.settings.PlatformSettingsScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel;
import com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt;
import com.darkdeveloper.kawaiianimes.ui.theme.AdaptivePlatform;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens_desktopKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
@SourceDebugExtension(value={"SMAP\nAppNavigationGraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppNavigationGraph.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/ComposableSingletons$AppNavigationGraphKt\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Inject.kt\norg/koin/compose/InjectKt\n+ 10 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,360:1\n85#2:361\n117#2,2:362\n75#3:364\n75#3:365\n75#3:366\n75#3:367\n75#3:368\n75#3:375\n75#3:392\n75#3:399\n75#3:428\n75#3:451\n75#3:468\n75#3:497\n75#3:552\n75#3:581\n75#3:616\n75#3:645\n75#3:662\n75#3:692\n75#3:727\n75#3:744\n75#3:778\n75#3:825\n1047#4,6:369\n1047#4,6:376\n1047#4,6:393\n1047#4,6:400\n1047#4,6:416\n1047#4,6:422\n1047#4,6:439\n1047#4,6:445\n1047#4,6:462\n1047#4,6:469\n1047#4,6:485\n1047#4,6:491\n1047#4,6:498\n1047#4,3:521\n1050#4,3:525\n1047#4,6:528\n1047#4,6:534\n1047#4,6:540\n1047#4,6:546\n1047#4,6:553\n1047#4,6:569\n1047#4,6:575\n1047#4,6:592\n1047#4,6:598\n1047#4,6:604\n1047#4,6:610\n1047#4,6:627\n1047#4,6:633\n1047#4,6:639\n1047#4,6:656\n1047#4,6:663\n1047#4,6:679\n1047#4,6:685\n1128#4,3:698\n1131#4,3:702\n1047#4,6:715\n1047#4,6:721\n1047#4,6:738\n1047#4,6:745\n1047#4,6:761\n1047#4,6:767\n1128#4,3:794\n1131#4,3:798\n1128#4,3:806\n1131#4,3:810\n1047#4,6:813\n1047#4,6:819\n1047#4,6:826\n1047#4,6:832\n54#5:382\n48#5,9:383\n54#5:406\n48#5,9:407\n54#5:429\n48#5,9:430\n54#5:452\n48#5,9:453\n54#5:475\n48#5,9:476\n54#5:504\n48#5,9:505\n54#5:559\n48#5,9:560\n54#5:582\n48#5,9:583\n54#5:617\n48#5,9:618\n54#5:646\n48#5,9:647\n54#5:669\n48#5,9:670\n54#5:705\n48#5,9:706\n54#5:728\n48#5,9:729\n54#5:751\n48#5,9:752\n54#5:779\n48#5,9:780\n869#6:514\n866#6,6:515\n867#7:524\n1#8:691\n90#9:693\n88#9,4:694\n92#9:701\n90#9:789\n88#9,4:790\n92#9:797\n90#9:801\n88#9,4:802\n92#9:809\n237#10,5:773\n*S KotlinDebug\n*F\n+ 1 AppNavigationGraph.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/ComposableSingletons$AppNavigationGraphKt\n*L\n312#1:361\n312#1:362,2\n104#1:364\n105#1:365\n107#1:366\n108#1:367\n109#1:368\n125#1:375\n136#1:392\n141#1:399\n156#1:428\n165#1:451\n173#1:468\n186#1:497\n218#1:552\n235#1:581\n246#1:616\n256#1:645\n264#1:662\n275#1:692\n287#1:727\n296#1:744\n308#1:778\n320#1:825\n112#1:369,6\n130#1:376,6\n137#1:393,6\n144#1:400,6\n150#1:416,6\n151#1:422,6\n159#1:439,6\n160#1:445,6\n168#1:462,6\n176#1:469,6\n178#1:485,6\n181#1:491,6\n188#1:498,6\n190#1:521,3\n190#1:525,3\n193#1:528,6\n205#1:534,6\n206#1:540,6\n207#1:546,6\n221#1:553,6\n226#1:569,6\n230#1:575,6\n238#1:592,6\n239#1:598,6\n240#1:604,6\n241#1:610,6\n249#1:627,6\n250#1:633,6\n251#1:639,6\n259#1:656,6\n267#1:663,6\n269#1:679,6\n270#1:685,6\n276#1:698,3\n276#1:702,3\n279#1:715,6\n280#1:721,6\n290#1:738,6\n300#1:745,6\n302#1:761,6\n303#1:767,6\n310#1:794,3\n310#1:798,3\n311#1:806,3\n311#1:810,3\n312#1:813,6\n313#1:819,6\n321#1:826,6\n346#1:832,6\n129#1:382\n129#1:383,9\n142#1:406\n142#1:407,9\n158#1:429\n158#1:430,9\n167#1:452\n167#1:453,9\n175#1:475\n175#1:476,9\n187#1:504\n187#1:505,9\n220#1:559\n220#1:560,9\n237#1:582\n237#1:583,9\n248#1:617\n248#1:618,9\n258#1:646\n258#1:647,9\n266#1:669\n266#1:670,9\n278#1:705\n278#1:706,9\n289#1:728\n289#1:729,9\n298#1:751\n298#1:752,9\n309#1:779\n309#1:780,9\n190#1:514\n190#1:515,6\n190#1:524\n276#1:693\n276#1:694,4\n276#1:701\n310#1:789\n310#1:790,4\n310#1:797\n311#1:801\n311#1:802,4\n311#1:809\n314#1:773,5\n*E\n"})
public final class ComposableSingletons$AppNavigationGraphKt {
    public static final ComposableSingletons$AppNavigationGraphKt INSTANCE = new ComposableSingletons$AppNavigationGraphKt();
    private static Function4<Scope, SplashKey, Composer, Integer, Unit> lambda$569744195 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)569744195, (boolean)false, ComposableSingletons$AppNavigationGraphKt::lambda_569744195$lambda$0);
    private static Function4<Scope, HomeKey, Composer, Integer, Unit> lambda$215675956 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)215675956, (boolean)false, ComposableSingletons$AppNavigationGraphKt::lambda_215675956$lambda$0);
    private static Function4<Scope, AnimeDetailKey, Composer, Integer, Unit> lambda$-1441444329 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)-1441444329, (boolean)false, ComposableSingletons$AppNavigationGraphKt::lambda__1441444329$lambda$0);
    private static Function4<Scope, NotificationsKey, Composer, Integer, Unit> lambda$285625171 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)285625171, (boolean)false, ComposableSingletons$AppNavigationGraphKt::lambda_285625171$lambda$0);
    private static Function4<Scope, AnimeListKey, Composer, Integer, Unit> lambda$-587710552 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)-587710552, (boolean)false, ComposableSingletons$AppNavigationGraphKt::lambda__587710552$lambda$0);
    private static Function4<Scope, CalendarKey, Composer, Integer, Unit> lambda$1124230513 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)1124230513, (boolean)false, ComposableSingletons$AppNavigationGraphKt::lambda_1124230513$lambda$0);
    private static Function4<Scope, DebugKey, Composer, Integer, Unit> lambda$-1616155611 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)-1616155611, (boolean)false, ComposableSingletons$AppNavigationGraphKt::lambda__1616155611$lambda$0);
    private static Function4<Scope, EpisodesKey, Composer, Integer, Unit> lambda$-81587883 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)-81587883, (boolean)false, ComposableSingletons$AppNavigationGraphKt::lambda__81587883$lambda$0);
    private static Function4<Scope, LanguageSelectionKey, Composer, Integer, Unit> lambda$-632403198 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)-632403198, (boolean)false, ComposableSingletons$AppNavigationGraphKt::lambda__632403198$lambda$0);
    private static Function4<Scope, PlayerKey, Composer, Integer, Unit> lambda$-1335520470 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)-1335520470, (boolean)false, ComposableSingletons$AppNavigationGraphKt::lambda__1335520470$lambda$0);
    private static Function4<Scope, LoginKey, Composer, Integer, Unit> lambda$1819718836 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)1819718836, (boolean)false, ComposableSingletons$AppNavigationGraphKt::lambda_1819718836$lambda$0);
    private static Function4<Scope, RegisterKey, Composer, Integer, Unit> lambda$-562845801 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)-562845801, (boolean)false, ComposableSingletons$AppNavigationGraphKt::lambda__562845801$lambda$0);
    private static Function4<Scope, PasswordRecoveryKey, Composer, Integer, Unit> lambda$-1732015837 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)-1732015837, (boolean)false, ComposableSingletons$AppNavigationGraphKt::lambda__1732015837$lambda$0);
    private static Function4<Scope, ProfileListKey, Composer, Integer, Unit> lambda$-335410929 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)-335410929, (boolean)false, ComposableSingletons$AppNavigationGraphKt::lambda__335410929$lambda$0);
    private static Function4<Scope, DownloadsKey, Composer, Integer, Unit> lambda$-1765078734 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)-1765078734, (boolean)false, ComposableSingletons$AppNavigationGraphKt::lambda__1765078734$lambda$0);
    private static Function4<Scope, SettingsKey, Composer, Integer, Unit> lambda$-668883309 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)-668883309, (boolean)false, ComposableSingletons$AppNavigationGraphKt::lambda__668883309$lambda$0);
    private static Function4<Scope, GenreResultsKey, Composer, Integer, Unit> lambda$-701510334 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)-701510334, (boolean)false, ComposableSingletons$AppNavigationGraphKt::lambda__701510334$lambda$0);
    private static Function4<Scope, KawaiiPointsKey, Composer, Integer, Unit> lambda$1296928113 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)1296928113, (boolean)false, ComposableSingletons$AppNavigationGraphKt::lambda_1296928113$lambda$0);

    public static Function4<Scope, SplashKey, Composer, Integer, Unit> getLambda$569744195$KawaiiAnimesKMP_composeApp() {
        return lambda$569744195;
    }

    public static Function4<Scope, HomeKey, Composer, Integer, Unit> getLambda$215675956$KawaiiAnimesKMP_composeApp() {
        return lambda$215675956;
    }

    public static Function4<Scope, AnimeDetailKey, Composer, Integer, Unit> getLambda$-1441444329$KawaiiAnimesKMP_composeApp() {
        return lambda$-1441444329;
    }

    public static Function4<Scope, NotificationsKey, Composer, Integer, Unit> getLambda$285625171$KawaiiAnimesKMP_composeApp() {
        return lambda$285625171;
    }

    public static Function4<Scope, AnimeListKey, Composer, Integer, Unit> getLambda$-587710552$KawaiiAnimesKMP_composeApp() {
        return lambda$-587710552;
    }

    public static Function4<Scope, CalendarKey, Composer, Integer, Unit> getLambda$1124230513$KawaiiAnimesKMP_composeApp() {
        return lambda$1124230513;
    }

    public static Function4<Scope, DebugKey, Composer, Integer, Unit> getLambda$-1616155611$KawaiiAnimesKMP_composeApp() {
        return lambda$-1616155611;
    }

    public static Function4<Scope, EpisodesKey, Composer, Integer, Unit> getLambda$-81587883$KawaiiAnimesKMP_composeApp() {
        return lambda$-81587883;
    }

    public static Function4<Scope, LanguageSelectionKey, Composer, Integer, Unit> getLambda$-632403198$KawaiiAnimesKMP_composeApp() {
        return lambda$-632403198;
    }

    public static Function4<Scope, PlayerKey, Composer, Integer, Unit> getLambda$-1335520470$KawaiiAnimesKMP_composeApp() {
        return lambda$-1335520470;
    }

    public static Function4<Scope, LoginKey, Composer, Integer, Unit> getLambda$1819718836$KawaiiAnimesKMP_composeApp() {
        return lambda$1819718836;
    }

    public static Function4<Scope, RegisterKey, Composer, Integer, Unit> getLambda$-562845801$KawaiiAnimesKMP_composeApp() {
        return lambda$-562845801;
    }

    public static Function4<Scope, PasswordRecoveryKey, Composer, Integer, Unit> getLambda$-1732015837$KawaiiAnimesKMP_composeApp() {
        return lambda$-1732015837;
    }

    public static Function4<Scope, ProfileListKey, Composer, Integer, Unit> getLambda$-335410929$KawaiiAnimesKMP_composeApp() {
        return lambda$-335410929;
    }

    public static Function4<Scope, DownloadsKey, Composer, Integer, Unit> getLambda$-1765078734$KawaiiAnimesKMP_composeApp() {
        return lambda$-1765078734;
    }

    public static Function4<Scope, SettingsKey, Composer, Integer, Unit> getLambda$-668883309$KawaiiAnimesKMP_composeApp() {
        return lambda$-668883309;
    }

    public static Function4<Scope, GenreResultsKey, Composer, Integer, Unit> getLambda$-701510334$KawaiiAnimesKMP_composeApp() {
        return lambda$-701510334;
    }

    public static Function4<Scope, KawaiiPointsKey, Composer, Integer, Unit> getLambda$1296928113$KawaiiAnimesKMP_composeApp() {
        return lambda$1296928113;
    }

    private static final String lambda_1296928113$lambda$0$1(MutableState<String> $pointsAdToken$delegate) {
        State state2 = (State)$pointsAdToken$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void lambda_1296928113$lambda$0$2(MutableState<String> $pointsAdToken$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final Unit lambda_569744195$lambda$0$0$0(AppNavigator $navigator) {
        $navigator.resetTo(HomeKey.INSTANCE);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=569744195, startOffset=5303, endOffset=5881)
    private static final Unit lambda_569744195$lambda$0(Scope $this$navigation, SplashKey it, Composer $composer, int $changed2) {
        void var2_2;
        Object object;
        void $this$cache$iv;
        void this_$iv;
        void this_$iv2;
        void this_$iv3;
        void var3_4;
        void this_$iv4;
        Intrinsics.checkNotNullParameter((Object)$this$navigation, (String)"$this$navigation");
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)569744195, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$569744195.<anonymous> (AppNavigationGraph.kt:103)");
        }
        it = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
        Composer $changed2 = $composer;
        Object object2 = $changed2.consume((CompositionLocal)this_$iv4);
        Object navigator = (AppNavigator)object2;
        $changed2 = (CompositionLocal)ChristmasEffectsKt.getLocalChristmasEffects();
        Composer composer = $composer;
        Object object3 = composer.consume((CompositionLocal)var3_4);
        ChristmasEffects christmasEffects = (ChristmasEffects)object3;
        composer = (CompositionLocal)AppNavigationGraphKt.getLocalAppReady();
        Composer composer2 = $composer;
        Object object4 = composer2.consume((CompositionLocal)this_$iv3);
        boolean bl = (Boolean)object4;
        composer2 = (CompositionLocal)SeasonalBrandingKt.getLocalChristmasSeason();
        object2 = $composer;
        object4 = object2.consume((CompositionLocal)this_$iv2);
        boolean bl2 = (Boolean)object4;
        object2 = (CompositionLocal)AppNavigationGraphKt.getLocalStartSplashAnimation();
        object3 = $composer;
        Object object5 = object3.consume((CompositionLocal)this_$iv);
        boolean bl3 = (Boolean)object5;
        boolean bl4 = christmasEffects.getDecorations();
        boolean bl5 = christmasEffects.getAnimatedSnow();
        object4 = $composer;
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object object6;
            Object value$iv = () -> ComposableSingletons$AppNavigationGraphKt.lambda_569744195$lambda$0$0$0((AppNavigator)navigator);
            $this$cache$iv.updateRememberedValue(value$iv);
            object = object6;
        } else {
            void var1_1;
            object = var1_1;
        }
        object4 = (Function0)object;
        SplashScreenKt.SplashScreen((Function0<Unit>)object4, bl, bl2, bl3, bl4, bl5, (Composer)var2_2, 0, 0);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=215675956, startOffset=6217, endOffset=6276)
    private static final Unit lambda_215675956$lambda$0(Scope $this$navigation, HomeKey it, Composer $composer, int $changed) {
        void var2_2;
        Object object;
        Composer composer;
        Intrinsics.checkNotNullParameter((Object)$this$navigation, (String)"$this$navigation");
        Intrinsics.checkNotNullParameter((Object)composer, (String)"it");
        if (ComposerKt.isTraceInProgress()) {
            void var3_3;
            ComposerKt.traceEventStart((int)215675956, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$215675956.<anonymous> (AppNavigationGraph.kt:124)");
        }
        $this$navigation = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
        composer = $composer;
        object = composer.consume((CompositionLocal)object);
        AppNavigation_desktopKt.HomeContent((AppNavigator)object, (Composer)var2_2, AppNavigator.$stable);
        return Unit.INSTANCE;
    }

    private static final ParametersHolder lambda__1441444329$lambda$0$0$0(AnimeDetailKey $key) {
        AnimeDetailKey animeDetailKey;
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = objectArray;
        objectArray[0] = animeDetailKey;
        return ParametersHolderKt.parametersOf((Object[])objectArray2);
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1441444329, startOffset=6313, endOffset=6528)
    private static final Unit lambda__1441444329$lambda$0(Scope $this$navigation, AnimeDetailKey key, Composer $composer, int $changed) {
        void var3_6;
        void var2_5;
        void var1_4;
        void parameters$iv;
        AnimeDetailViewModel animeDetailViewModel;
        Object object;
        void $this$cache$iv;
        Intrinsics.checkNotNullParameter((Object)$this$navigation, (String)"$this$navigation");
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1441444329, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-1441444329.<anonymous> (AppNavigationGraph.kt:128)");
        }
        Composer composer = $composer;
        boolean invalid$iv = ($changed & 0x70 ^ 0x30) > 32 && $composer.changedInstance((Object)key) || ($changed & 0x30) == 32;
        Object it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Function0 value$iv = () -> ComposableSingletons$AppNavigationGraphKt.lambda__1441444329$lambda$0$0$0(key);
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object = value$iv;
        } else {
            object = it$iv;
        }
        Function0 function0 = (Function0)object;
        Composer $composer$iv = $composer;
        ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
        Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
        ViewModel viewModel = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(AnimeDetailViewModel.class), (ViewModelStore)animeDetailViewModel.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)scope$iv, (Function0)parameters$iv);
        animeDetailViewModel = (AnimeDetailViewModel)viewModel;
        AnimeDetailScreenKt.AnimeDetailScreen(animeDetailViewModel, (AnimeDetailKey)var1_4, (Composer)var2_5, AnimeDetailViewModel.$stable | 0x70 & var3_6);
        return Unit.INSTANCE;
    }

    private static final Unit lambda_285625171$lambda$0$0$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=285625171, startOffset=6567, endOffset=6703)
    private static final Unit lambda_285625171$lambda$0(Scope $this$navigation, NotificationsKey it, Composer $composer, int $changed) {
        void var2_2;
        Object object;
        Object object2;
        void var3_3;
        void $this$cache$iv;
        Object this_$iv;
        Intrinsics.checkNotNullParameter((Object)$this$navigation, (String)"$this$navigation");
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)285625171, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$285625171.<anonymous> (AppNavigationGraph.kt:135)");
        }
        $this$navigation = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
        it = $composer;
        Object object3 = it.consume((CompositionLocal)this_$iv);
        Object navigator = (AppNavigator)object3;
        it = $composer;
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv = $this$cache$iv.rememberedValue();
        if (var3_3 != false || it$iv == Composer.Companion.getEmpty()) {
            void var1_1;
            Object value$iv = () -> ComposableSingletons$AppNavigationGraphKt.lambda_285625171$lambda$0$0$0((AppNavigator)navigator);
            var1_1.updateRememberedValue(value$iv);
            object = object2;
        } else {
            object = it$iv;
        }
        object2 = (Function0)object;
        NotificationInboxButtonKt.NotificationInboxRoute((Function0<Unit>)object2, (Composer)var2_2, 0);
        return Unit.INSTANCE;
    }

    private static final ParametersHolder lambda__587710552$lambda$0$0$0(AnimeListKey $key) {
        AnimeListKey animeListKey;
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = objectArray;
        objectArray[0] = animeListKey.getCategory();
        return ParametersHolderKt.parametersOf((Object[])objectArray2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit lambda__587710552$lambda$0$1$0(AppNavigator $navigator, Anime anime) {
        void var1_1;
        AppNavigator appNavigator;
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        appNavigator.navigateToAnime(var1_1.getId());
        return Unit.INSTANCE;
    }

    private static final Unit lambda__587710552$lambda$0$2$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-587710552, startOffset=6738, endOffset=7291)
    private static final Unit lambda__587710552$lambda$0(Scope $this$navigation, AnimeListKey key, Composer $composer, int $changed) {
        void var2_2;
        Object object;
        Object object2;
        Object value$iv;
        Composer $this$cache$iv;
        void parameters$iv;
        Composer key$iv;
        Function1 function1;
        Object object3;
        void $this$cache$iv2;
        Composer this_$iv;
        Intrinsics.checkNotNullParameter((Object)$this$navigation, (String)"$this$navigation");
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-587710552, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-587710552.<anonymous> (AppNavigationGraph.kt:140)");
        }
        CompositionLocal compositionLocal = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
        $this$navigation = $composer;
        Object object4 = $this$navigation.consume((CompositionLocal)this_$iv);
        Object navigator = (AppNavigator)object4;
        String string2 = "explore_" + ((AnimeListKey)key).getCategory();
        this_$iv = $composer;
        boolean invalid$iv = ($changed & 0x70 ^ 0x30) > 32 && $composer.changedInstance(key) || ($changed & 0x30) == 32;
        Object it$iv = $this$cache$iv2.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Function0 value$iv2 = () -> ComposableSingletons$AppNavigationGraphKt.lambda__587710552$lambda$0$0$0((AnimeListKey)key);
            $this$cache$iv2.updateRememberedValue((Object)value$iv2);
            object3 = value$iv2;
        } else {
            object3 = it$iv;
        }
        Function0 function0 = (Function0)object3;
        Composer $composer$iv = $composer;
        ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
        Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
        extras$iv = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(ExploreViewModel.class), (ViewModelStore)function1.getViewModelStore(), (String)key$iv, (CreationExtras)extras$iv, null, (Scope)scope$iv, (Function0)parameters$iv);
        ExploreViewModel viewModel = (ExploreViewModel)extras$iv;
        Object object5 = ((AnimeListKey)key).getCategory();
        boolean bl = false;
        boolean bl2 = false;
        key$iv = $composer;
        boolean invalid$iv2 = $composer.changedInstance(navigator);
        Object it$iv2 = $this$cache$iv.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            key = object5;
            function1 = arg_0 -> ComposableSingletons$AppNavigationGraphKt.lambda__587710552$lambda$0$1$0((AppNavigator)navigator, arg_0);
            object5 = key;
            bl = false;
            bl2 = false;
            value$iv = function1;
            $this$cache$iv.updateRememberedValue(value$iv);
            object2 = value$iv;
        } else {
            object2 = it$iv2;
        }
        Function1 function12 = function1 = (Function1)object2;
        $this$cache$iv = $composer;
        invalid$iv2 = $composer.changedInstance(navigator);
        it$iv2 = $this$cache$iv.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            void var1_1;
            Object object6;
            function1 = function12;
            value$iv = object5;
            object6 = () -> ComposableSingletons$AppNavigationGraphKt.lambda__587710552$lambda$0$2$0((AppNavigator)object6);
            object5 = value$iv;
            bl = false;
            bl2 = false;
            function12 = function1;
            value$iv = object6;
            $this$cache$iv.updateRememberedValue(value$iv);
            object = var1_1;
        } else {
            object = it$iv2;
        }
        function1 = (Function0)object;
        PlatformExploreScreen_desktopKt.ExploreScreen((String)object5, bl, bl2, (Function1<? super Anime, Unit>)function12, (Function0<Unit>)function1, null, viewModel, (Composer)var2_2, 0x30 | ExploreViewModel.$stable << 18, 36);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit lambda_1124230513$lambda$0$0$0(AppNavigator $navigator, Anime anime) {
        void var1_1;
        AppNavigator appNavigator;
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        appNavigator.navigateToAnime(var1_1.getId());
        return Unit.INSTANCE;
    }

    private static final Unit lambda_1124230513$lambda$0$1$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1124230513, startOffset=7325, endOffset=7629)
    private static final Unit lambda_1124230513$lambda$0(Scope $this$navigation, CalendarKey it, Composer $composer, int $changed2) {
        void var2_2;
        Object object;
        Function0 function0;
        Object object2;
        Function1 $this$cache$iv;
        ViewModel viewModel;
        Object this_$iv;
        Intrinsics.checkNotNullParameter((Object)$this$navigation, (String)"$this$navigation");
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1124230513, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$1124230513.<anonymous> (AppNavigationGraph.kt:155)");
        }
        it = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
        Composer $changed2 = $composer;
        this_$iv = $changed2.consume((CompositionLocal)this_$iv);
        Object navigator = (AppNavigator)this_$iv;
        Composer $composer$iv = $composer;
        ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
        Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
        viewModel = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(CalendarViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)viewModel, null, (Scope)scope$iv, null);
        viewModel = (CalendarViewModel)viewModel;
        viewModelStoreOwner$iv = $composer;
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Function1 value$iv = arg_0 -> ComposableSingletons$AppNavigationGraphKt.lambda_1124230513$lambda$0$0$0((AppNavigator)navigator, arg_0);
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object2 = value$iv;
        } else {
            object2 = it$iv;
        }
        Function1 function1 = $this$cache$iv = (Function1)object2;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changedInstance(navigator);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object object3;
            function1 = invalid$iv = function1;
            Function0 value$iv = () -> ComposableSingletons$AppNavigationGraphKt.lambda_1124230513$lambda$0$1$0((AppNavigator)object3);
            function0.updateRememberedValue((Object)value$iv);
            object = value$iv;
        } else {
            object = it$iv;
        }
        function0 = (Function0)object;
        CalendarScreen_desktopKt.CalendarScreen((Function1<? super Anime, Unit>)function1, (Function0<Unit>)function0, null, (CalendarViewModel)viewModel, (Composer)var2_2, CalendarViewModel.$stable << 9, 4);
        return Unit.INSTANCE;
    }

    private static final Unit lambda__1616155611$lambda$0$0$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1616155611, startOffset=7660, endOffset=7885)
    private static final Unit lambda__1616155611$lambda$0(Scope $this$navigation, DebugKey it, Composer $composer, int $changed) {
        void var2_2;
        Object object;
        Object object2;
        void $this$cache$iv;
        ViewModel viewModel;
        Object this_$iv;
        Intrinsics.checkNotNullParameter((Object)$this$navigation, (String)"$this$navigation");
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1616155611, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-1616155611.<anonymous> (AppNavigationGraph.kt:164)");
        }
        it = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
        $this$navigation = $composer;
        this_$iv = $this$navigation.consume((CompositionLocal)this_$iv);
        Object navigator = (AppNavigator)this_$iv;
        Composer $composer$iv = $composer;
        ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
        Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
        viewModel = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(DebugSyncViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)viewModel, null, (Scope)scope$iv, null);
        viewModel = (DebugSyncViewModel)viewModel;
        viewModelStoreOwner$iv = $composer;
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            void var3_4;
            Object value$iv = () -> ComposableSingletons$AppNavigationGraphKt.lambda__1616155611$lambda$0$0$0((AppNavigator)navigator);
            var3_4.updateRememberedValue(value$iv);
            object = object2;
        } else {
            object = it$iv;
        }
        object2 = (Function0)object;
        DebugSyncScreenKt.DebugSyncScreen((Function0<Unit>)object2, (DebugSyncViewModel)viewModel, (Composer)var2_2, DebugSyncViewModel.$stable << 3, 0);
        return Unit.INSTANCE;
    }

    private static final ParametersHolder lambda__81587883$lambda$0$0$0(EpisodesKey $key) {
        EpisodesKey episodesKey;
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = objectArray;
        objectArray[0] = episodesKey;
        return ParametersHolderKt.parametersOf((Object[])objectArray2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit lambda__81587883$lambda$0$1$0(AppNavigator $navigator, EpisodesKey $key, Episode episode) {
        void var2_2;
        void var1_1;
        AppNavigator appNavigator;
        Intrinsics.checkNotNullParameter((Object)episode, (String)"episode");
        appNavigator.navigateTo(new LanguageSelectionKey(var1_1.getAnimeId(), var2_2.getNumber()));
        return Unit.INSTANCE;
    }

    private static final Unit lambda__81587883$lambda$0$2$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-81587883, startOffset=7919, endOffset=8379)
    private static final Unit lambda__81587883$lambda$0(Scope $this$navigation, EpisodesKey key, Composer $composer, int $changed) {
        void var2_2;
        Object object;
        void var3_5;
        Object object2;
        Function1 value$iv;
        Function1 function1;
        Composer $this$cache$iv;
        void parameters$iv;
        Object object3;
        void $this$cache$iv2;
        void this_$iv;
        Intrinsics.checkNotNullParameter((Object)$this$navigation, (String)"$this$navigation");
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-81587883, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-81587883.<anonymous> (AppNavigationGraph.kt:172)");
        }
        CompositionLocal compositionLocal = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
        Composer composer = $composer;
        Object object4 = composer.consume((CompositionLocal)this_$iv);
        Object navigator = (AppNavigator)object4;
        object4 = $composer;
        boolean invalid$iv = ($changed & 0x70 ^ 0x30) > 32 && $composer.changedInstance((Object)key) || ($changed & 0x30) == 32;
        Object it$iv = $this$cache$iv2.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Function0 value$iv2 = () -> ComposableSingletons$AppNavigationGraphKt.lambda__81587883$lambda$0$0$0(key);
            $this$cache$iv2.updateRememberedValue((Object)value$iv2);
            object3 = value$iv2;
        } else {
            object3 = it$iv;
        }
        Function0 function0 = (Function0)object3;
        Composer $composer$iv = $composer;
        ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
        Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
        viewModelStoreOwner$iv = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(EpisodesViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)scope$iv, (Function0)parameters$iv);
        EpisodesViewModel episodesViewModel = (EpisodesViewModel)viewModelStoreOwner$iv;
        viewModelStoreOwner$iv = $composer;
        boolean invalid$iv2 = $composer.changedInstance(navigator) | (($changed & 0x70 ^ 0x30) > 32 && $composer.changedInstance((Object)key) || ($changed & 0x30) == 32);
        Object it$iv2 = $this$cache$iv.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            episodesViewModel = invalid$iv2 = episodesViewModel;
            value$iv = arg_0 -> ComposableSingletons$AppNavigationGraphKt.lambda__81587883$lambda$0$1$0((AppNavigator)navigator, (EpisodesKey)function1, arg_0);
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object2 = value$iv;
        } else {
            object2 = it$iv2;
        }
        Function1 function12 = value$iv = (Function1)object2;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changedInstance(navigator);
        it$iv2 = $this$cache$iv.rememberedValue();
        if (var3_5 != false || it$iv2 == Composer.Companion.getEmpty()) {
            Object object5;
            function1 = function12;
            EpisodesViewModel episodesViewModel2 = episodesViewModel;
            object5 = () -> ComposableSingletons$AppNavigationGraphKt.lambda__81587883$lambda$0$2$0((AppNavigator)object5);
            episodesViewModel = episodesViewModel2;
            function12 = function1;
            value$iv = object5;
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object = value$iv;
        } else {
            object = it$iv2;
        }
        Function0 function02 = (Function0)object;
        EpisodesScreenKt.EpisodesScreen(episodesViewModel, (Function1<? super Episode, Unit>)function12, (Function0<Unit>)function02, (Composer)var2_2, EpisodesViewModel.$stable);
        return Unit.INSTANCE;
    }

    private static final ParametersHolder lambda__632403198$lambda$0$0$0(LanguageSelectionKey $key) {
        LanguageSelectionKey languageSelectionKey;
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = objectArray;
        objectArray[0] = languageSelectionKey;
        return ParametersHolderKt.parametersOf((Object[])objectArray2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit lambda__632403198$lambda$0$1$0(CoroutineScope $coroutineScope, AppNavigator $navigator, LanguageSelectionKey $key, LanguageSelectionViewModel $viewModel, AnimeLanguage language) {
        void var3_3;
        void var2_2;
        void var1_1;
        CoroutineScope coroutineScope;
        Intrinsics.checkNotNullParameter((Object)((Object)language), (String)"language");
        BuildersKt.launch$default((CoroutineScope)coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((AppNavigator)var1_1, (LanguageSelectionKey)var2_2, language, (LanguageSelectionViewModel)var3_3, null){
            private AppNavigator L$0$5f790d9c;
            private Object L$1;
            private int I$0;
            private int I$1;
            private int label;
            private /* synthetic */ AppNavigator $navigator;
            private /* synthetic */ LanguageSelectionKey $key;
            private /* synthetic */ AnimeLanguage $language;
            private /* synthetic */ LanguageSelectionViewModel $viewModel;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$navigator = var1_1;
                this.$key = var2_2;
                this.$language = var3_3;
                this.$viewModel = $viewModel;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var6_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        var5_3 = this.$language.getCode();
                        var4_4 = this.$key.getEpisodeNumber();
                        var3_5 = this.$key.getAnimeId();
                        var2_6 = this.$navigator;
                        this.L$0$5f790d9c = var2_6;
                        this.L$1 = var5_3;
                        this.I$0 = var3_5;
                        this.I$1 = var4_4;
                        this.label = 1;
                        v0 = this.$viewModel.getOfflinePathForLanguage(this.$language, (Continuation<? super String>)((Continuation)this));
                        if (v0 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl25
                    }
                    case 1: {
                        var4_4 = this.I$1;
                        var3_5 = this.I$0;
                        var5_3 = (String)this.L$1;
                        var2_6 = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = var1_1;
lbl25:
                        // 2 sources

                        var1_1 = v0;
                        v1 = var2_6;
                        v2 = var3_5;
                        var1_1 = var1_1;
                        var2_6 = var5_3;
                        var3_5 = var4_4;
                        var4_4 = v2;
                        v1.navigateTo(new PlayerKey(var4_4, var3_5, (String)var2_6, var1_1));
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
        }), (int)3, null);
        return Unit.INSTANCE;
    }

    private static final Unit lambda__632403198$lambda$0$2$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit lambda__632403198$lambda$0$3$0(AppNavigator $navigator, LanguageSelectionKey $key) {
        void var1_1;
        $navigator.navigateTo(new AnimeDetailKey(var1_1.getAnimeId()));
        return Unit.INSTANCE;
    }

    private static final Unit lambda__632403198$lambda$0$4$0(AppNavigator $navigator) {
        $navigator.navigateTo(DownloadsKey.INSTANCE);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-632403198, startOffset=8422, endOffset=9562)
    private static final Unit lambda__632403198$lambda$0(Scope $this$navigation, LanguageSelectionKey key, Composer $composer, int $changed) {
        void var2_2;
        Object object;
        Object object2;
        Function0 function0;
        void var3_3;
        Object object3;
        Object object4;
        Function1 value$iv;
        Composer $this$cache$iv;
        CoroutineScope coroutineScope;
        CoroutineScope value$iv$iv;
        Composer $composer$iv;
        void parameters$iv;
        Function0 function02;
        Function0 value$iv2;
        void $this$cache$iv2;
        void this_$iv;
        Intrinsics.checkNotNullParameter((Object)$this$navigation, (String)"$this$navigation");
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-632403198, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-632403198.<anonymous> (AppNavigationGraph.kt:185)");
        }
        CompositionLocal compositionLocal = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
        Composer composer = $composer;
        Object object5 = composer.consume((CompositionLocal)this_$iv);
        Object navigator = (AppNavigator)object5;
        composer = $composer;
        boolean invalid$iv = ($changed & 0x70 ^ 0x30) > 32 && $composer.changedInstance((Object)key) || ($changed & 0x30) == 32;
        Object it$iv = $this$cache$iv2.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            value$iv2 = () -> ComposableSingletons$AppNavigationGraphKt.lambda__632403198$lambda$0$0$0(key);
            $this$cache$iv2.updateRememberedValue((Object)value$iv2);
            function02 = value$iv2;
        } else {
            function02 = value$iv2;
        }
        Function0 function03 = function02;
        function03 = function02;
        Composer $composer$iv2 = $composer;
        ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv2, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
        Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv2, (int)0);
        value$iv2 = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(LanguageSelectionViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)scope$iv, (Function0)parameters$iv);
        LanguageSelectionViewModel viewModel = (LanguageSelectionViewModel)value$iv2;
        Composer composer$iv = $composer$iv = $composer;
        Composer $this$cache$iv$iv = $composer$iv;
        Object it$iv$iv = $this$cache$iv$iv.rememberedValue();
        if (it$iv$iv == Composer.Companion.getEmpty()) {
            value$iv$iv = EffectsKt.createCompositionCoroutineScope((CoroutineContext)((CoroutineContext)EmptyCoroutineContext.INSTANCE), (Composer)composer$iv);
            $this$cache$iv$iv.updateRememberedValue((Object)value$iv$iv);
            coroutineScope = value$iv$iv;
        } else {
            coroutineScope = value$iv$iv;
        }
        CoroutineScope coroutineScope2 = coroutineScope;
        $this$cache$iv$iv = coroutineScope2;
        $this$cache$iv$iv = coroutineScope2;
        CoroutineScope coroutineScope3 = coroutineScope2;
        LanguageSelectionViewModel languageSelectionViewModel = viewModel;
        value$iv$iv = $composer;
        boolean invalid$iv2 = $composer.changedInstance((Object)coroutineScope3) | $composer.changedInstance(navigator) | (($changed & 0x70 ^ 0x30) > 32 && $composer.changedInstance((Object)key) || ($changed & 0x30) == 32) | $composer.changedInstance((Object)viewModel);
        Object it$iv2 = $this$cache$iv.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            languageSelectionViewModel = invalid$iv2 = languageSelectionViewModel;
            value$iv = arg_0 -> ComposableSingletons$AppNavigationGraphKt.lambda__632403198$lambda$0$1$0(coroutineScope3, (AppNavigator)navigator, key, viewModel, arg_0);
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object4 = value$iv;
        } else {
            object4 = it$iv2;
        }
        Function1 function1 = value$iv = (Function1)object4;
        $this$cache$iv = $composer;
        invalid$iv3 = $composer.changedInstance(navigator);
        it$iv2 = $this$cache$iv.rememberedValue();
        if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
            value$iv = function1;
            LanguageSelectionViewModel invalid$iv3 = languageSelectionViewModel;
            composer = () -> ComposableSingletons$AppNavigationGraphKt.lambda__632403198$lambda$0$2$0((AppNavigator)navigator);
            languageSelectionViewModel = invalid$iv3;
            function1 = value$iv;
            value$iv = composer;
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object3 = value$iv;
        } else {
            object3 = it$iv2;
        }
        value$iv = (Function0)object3;
        Function0 function04 = value$iv;
        $this$cache$iv = $composer;
        boolean invalid$iv42 = $composer.changedInstance(navigator) | (($changed & 0x70 ^ 0x30) > 32 && $composer.changedInstance((Object)key) || (var3_3 & 0x30) == 32);
        it$iv2 = $this$cache$iv.rememberedValue();
        if (invalid$iv42 || it$iv2 == Composer.Companion.getEmpty()) {
            composer = function04;
            value$iv = function1;
            LanguageSelectionViewModel invalid$iv42 = languageSelectionViewModel;
            function0 = () -> ComposableSingletons$AppNavigationGraphKt.lambda__632403198$lambda$0$3$0((AppNavigator)navigator, (LanguageSelectionKey)function0);
            languageSelectionViewModel = invalid$iv42;
            function1 = value$iv;
            function04 = composer;
            value$iv = function0;
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object2 = value$iv;
        } else {
            object2 = it$iv2;
        }
        value$iv = (Function0)object2;
        Function0 function05 = value$iv;
        $this$cache$iv = $composer;
        boolean invalid$iv5 = $composer.changedInstance(navigator);
        it$iv2 = $this$cache$iv.rememberedValue();
        if (invalid$iv5 || it$iv2 == Composer.Companion.getEmpty()) {
            Object object6;
            function0 = function05;
            composer = function04;
            value$iv = function1;
            LanguageSelectionViewModel languageSelectionViewModel2 = languageSelectionViewModel;
            object6 = () -> ComposableSingletons$AppNavigationGraphKt.lambda__632403198$lambda$0$4$0((AppNavigator)object6);
            languageSelectionViewModel = languageSelectionViewModel2;
            function1 = value$iv;
            function04 = composer;
            function05 = function0;
            value$iv = object6;
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object = value$iv;
        } else {
            object = it$iv2;
        }
        Function0 function06 = (Function0)object;
        LanguageSelectionScreen_desktopKt.LanguageSelectionScreen(languageSelectionViewModel, (Function1<? super AnimeLanguage, Unit>)function1, (Function0<Unit>)function04, (Function0<Unit>)function05, (Function0<Unit>)function06, (Composer)var2_2, LanguageSelectionViewModel.$stable, 0);
        return Unit.INSTANCE;
    }

    private static final ParametersHolder lambda__1335520470$lambda$0$0$0(PlayerKey $key) {
        PlayerKey playerKey;
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = objectArray;
        objectArray[0] = playerKey;
        return ParametersHolderKt.parametersOf((Object[])objectArray2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit lambda__1335520470$lambda$0$1$0(PlayerViewModel $viewModel, AppNavigator $navigator) {
        void var1_1;
        $viewModel.cancelPendingAdOnExit();
        var1_1.navigateBack();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1335520470, startOffset=9854, endOffset=10439)
    private static final Unit lambda__1335520470$lambda$0(Scope $this$navigation, PlayerKey key, Composer $composer, int $changed) {
        void var3_7;
        void var2_6;
        Object object;
        void var1_4;
        Object object2;
        PlayerViewModel value$iv;
        Function0 $this$cache$iv;
        PlayerViewModel viewModel;
        void parameters$iv;
        Object object3;
        void $this$cache$iv2;
        Object this_$iv;
        Intrinsics.checkNotNullParameter((Object)$this$navigation, (String)"$this$navigation");
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1335520470, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-1335520470.<anonymous> (AppNavigationGraph.kt:217)");
        }
        CompositionLocal compositionLocal = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
        Composer composer = $composer;
        this_$iv = composer.consume((CompositionLocal)this_$iv);
        Object navigator = (AppNavigator)this_$iv;
        AppNavigationGraphKt.access$PlayerResetSingletonsOnDispose((AppNavigator)navigator, $composer, AppNavigator.$stable);
        Composer composer2 = $composer;
        boolean invalid$iv = ($changed & 0x70 ^ 0x30) > 32 && $composer.changedInstance((Object)key) || ($changed & 0x30) == 32;
        Object it$iv = $this$cache$iv2.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Function0 value$iv2 = () -> ComposableSingletons$AppNavigationGraphKt.lambda__1335520470$lambda$0$0$0(key);
            $this$cache$iv2.updateRememberedValue((Object)value$iv2);
            object3 = value$iv2;
        } else {
            object3 = it$iv;
        }
        Function0 function0 = (Function0)object3;
        Composer $composer$iv = $composer;
        ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
        Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
        viewModelStoreOwner$iv = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(PlayerViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)scope$iv, (Function0)parameters$iv);
        PlayerViewModel playerViewModel = viewModel = (PlayerViewModel)viewModelStoreOwner$iv;
        Object object4 = key;
        viewModelStoreOwner$iv = $composer;
        boolean invalid$iv22 = $composer.changedInstance((Object)viewModel) | $composer.changedInstance(navigator);
        Object it$iv2 = $this$cache$iv.rememberedValue();
        if (invalid$iv22 || it$iv2 == Composer.Companion.getEmpty()) {
            it$iv2 = object4;
            PlayerViewModel invalid$iv22 = playerViewModel;
            viewModel = () -> ComposableSingletons$AppNavigationGraphKt.lambda__1335520470$lambda$0$1$0(viewModel, (AppNavigator)navigator);
            playerViewModel = invalid$iv22;
            object4 = it$iv2;
            value$iv = viewModel;
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object2 = value$iv;
        } else {
            object2 = it$iv2;
        }
        Object object5 = $this$cache$iv = (Function0)object2;
        $this$cache$iv = $composer;
        boolean invalid$iv3 = $composer.changedInstance(navigator);
        it$iv2 = $this$cache$iv.rememberedValue();
        if (var1_4 != false || it$iv2 == Composer.Companion.getEmpty()) {
            Object object6;
            value$iv = object5;
            it$iv2 = object4;
            PlayerViewModel playerViewModel2 = playerViewModel;
            object6 = (KFunction)new Function3<Integer, Integer, String, Unit>((AppNavigator)object6){
                {
                    void var1_1;
                }

                /*
                 * WARNING - void declaration
                 */
                private void invoke(int p0, int p1, String p2) {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    Intrinsics.checkNotNullParameter((Object)p2, (String)"p2");
                    ((AppNavigator)((CallableReference)this).receiver).replacePlayerWithEpisode((int)var1_1, (int)var2_2, (String)var3_3);
                }
            };
            playerViewModel = playerViewModel2;
            object4 = it$iv2;
            object5 = value$iv;
            value$iv = object6;
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object = value$iv;
        } else {
            object = it$iv2;
        }
        composer = (KFunction)object;
        PlayerScreen_desktopKt.PlayerScreen(playerViewModel, (PlayerKey)object4, (Function0<Unit>)object5, (Function3<? super Integer, ? super Integer, ? super String, Unit>)((Function3)composer), (Composer)var2_6, PlayerViewModel.$stable | 0x70 & var3_7);
        return Unit.INSTANCE;
    }

    private static final Unit lambda_1819718836$lambda$0$0$0(AppNavigator $navigator) {
        $navigator.navigateTo(RegisterKey.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit lambda_1819718836$lambda$0$1$0(AppNavigator $navigator) {
        $navigator.navigateTo(PasswordRecoveryKey.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit lambda_1819718836$lambda$0$2$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    private static final Unit lambda_1819718836$lambda$0$3$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1819718836, startOffset=10504, endOffset=10947)
    private static final Unit lambda_1819718836$lambda$0(Scope $this$navigation, LoginKey it, Composer $composer, int $changed2) {
        void var2_14;
        Object object;
        Object object2;
        Function0 function0;
        Object object3;
        Function0 function02;
        Function0 value$iv2;
        Object object4;
        Composer $this$cache$iv;
        void this_$iv;
        Intrinsics.checkNotNullParameter((Object)$this$navigation, (String)"$this$navigation");
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1819718836, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$1819718836.<anonymous> (AppNavigationGraph.kt:234)");
        }
        it = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
        Composer $changed2 = $composer;
        Object object5 = $changed2.consume((CompositionLocal)this_$iv);
        Object navigator = (AppNavigator)object5;
        Composer $composer$iv = $composer;
        ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
        Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
        extras$iv = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(AuthViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)scope$iv, null);
        AuthViewModel authViewModel = (AuthViewModel)extras$iv;
        viewModelStoreOwner$iv = $composer;
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            authViewModel = invalid$iv = authViewModel;
            Function0 value$iv2 = () -> ComposableSingletons$AppNavigationGraphKt.lambda_1819718836$lambda$0$0$0((AppNavigator)navigator);
            $this$cache$iv.updateRememberedValue((Object)value$iv2);
            object4 = value$iv2;
        } else {
            object4 = it$iv;
        }
        Object object6 = value$iv2 = (Function0)object4;
        $this$cache$iv = $composer;
        invalid$iv2 = $composer.changedInstance(navigator);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
            it$iv = object6;
            AuthViewModel invalid$iv2 = authViewModel;
            function02 = () -> ComposableSingletons$AppNavigationGraphKt.lambda_1819718836$lambda$0$1$0((AppNavigator)navigator);
            authViewModel = invalid$iv2;
            object6 = it$iv;
            value$iv = function02;
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object3 = value$iv;
        } else {
            object3 = it$iv;
        }
        Function0 function03 = value$iv = (Function0)object3;
        $this$cache$iv = $composer;
        boolean invalid$iv32 = $composer.changedInstance(navigator);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv32 || it$iv == Composer.Companion.getEmpty()) {
            function02 = function03;
            it$iv = object6;
            AuthViewModel invalid$iv32 = authViewModel;
            function0 = () -> ComposableSingletons$AppNavigationGraphKt.lambda_1819718836$lambda$0$2$0((AppNavigator)navigator);
            authViewModel = invalid$iv32;
            object6 = it$iv;
            function03 = function02;
            value$iv = function0;
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object2 = value$iv;
        } else {
            object2 = it$iv;
        }
        Function0 function04 = value$iv = (Function0)object2;
        $this$cache$iv = $composer;
        boolean invalid$iv42 = $composer.changedInstance(navigator);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv42 || it$iv == Composer.Companion.getEmpty()) {
            void var1_12;
            void var3_16;
            Object object7;
            function0 = function04;
            function02 = function03;
            it$iv = object6;
            AuthViewModel invalid$iv42 = authViewModel;
            object7 = () -> ComposableSingletons$AppNavigationGraphKt.lambda_1819718836$lambda$0$3$0((AppNavigator)object7);
            authViewModel = invalid$iv42;
            object6 = it$iv;
            function03 = function02;
            function04 = function0;
            Object value$iv3 = object7;
            var3_16.updateRememberedValue(value$iv3);
            object = var1_12;
        } else {
            object = it$iv;
        }
        Function0 function05 = (Function0)object;
        PlatformAuthScreens_desktopKt.LoginScreen(authViewModel, (Function0<Unit>)object6, (Function0<Unit>)function03, (Function0<Unit>)function04, (Function0<Unit>)function05, (Composer)var2_14, AuthViewModel.$stable);
        return Unit.INSTANCE;
    }

    private static final Unit lambda__562845801$lambda$0$0$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    private static final Unit lambda__562845801$lambda$0$1$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    private static final Unit lambda__562845801$lambda$0$2$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-562845801, startOffset=11015, endOffset=11366)
    private static final Unit lambda__562845801$lambda$0(Scope $this$navigation, RegisterKey it, Composer $composer, int $changed2) {
        void var2_11;
        Object object;
        Object object2;
        Function0 function0;
        Function0 value$iv2;
        Object object3;
        Composer $this$cache$iv;
        void this_$iv;
        Intrinsics.checkNotNullParameter((Object)$this$navigation, (String)"$this$navigation");
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-562845801, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-562845801.<anonymous> (AppNavigationGraph.kt:245)");
        }
        it = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
        Composer $changed2 = $composer;
        Object object4 = $changed2.consume((CompositionLocal)this_$iv);
        Object navigator = (AppNavigator)object4;
        Composer $composer$iv = $composer;
        ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
        Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
        extras$iv = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(AuthViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)scope$iv, null);
        AuthViewModel authViewModel = (AuthViewModel)extras$iv;
        viewModelStoreOwner$iv = $composer;
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            authViewModel = invalid$iv = authViewModel;
            Function0 value$iv2 = () -> ComposableSingletons$AppNavigationGraphKt.lambda__562845801$lambda$0$0$0((AppNavigator)navigator);
            $this$cache$iv.updateRememberedValue((Object)value$iv2);
            object3 = value$iv2;
        } else {
            object3 = it$iv;
        }
        Object object5 = value$iv2 = (Function0)object3;
        $this$cache$iv = $composer;
        invalid$iv2 = $composer.changedInstance(navigator);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
            it$iv = object5;
            AuthViewModel invalid$iv2 = authViewModel;
            function0 = () -> ComposableSingletons$AppNavigationGraphKt.lambda__562845801$lambda$0$1$0((AppNavigator)navigator);
            authViewModel = invalid$iv2;
            object5 = it$iv;
            value$iv = function0;
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object2 = value$iv;
        } else {
            object2 = it$iv;
        }
        Function0 function02 = value$iv = (Function0)object2;
        $this$cache$iv = $composer;
        boolean invalid$iv32 = $composer.changedInstance(navigator);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv32 || it$iv == Composer.Companion.getEmpty()) {
            void var1_9;
            void var3_13;
            Object object6;
            function0 = function02;
            it$iv = object5;
            AuthViewModel invalid$iv32 = authViewModel;
            object6 = () -> ComposableSingletons$AppNavigationGraphKt.lambda__562845801$lambda$0$2$0((AppNavigator)object6);
            authViewModel = invalid$iv32;
            object5 = it$iv;
            function02 = function0;
            Object value$iv3 = object6;
            var3_13.updateRememberedValue(value$iv3);
            object = var1_9;
        } else {
            object = it$iv;
        }
        Function0 function03 = (Function0)object;
        PlatformAuthScreens_desktopKt.RegisterScreen(authViewModel, (Function0<Unit>)object5, (Function0<Unit>)function02, (Function0<Unit>)function03, (Composer)var2_11, AuthViewModel.$stable);
        return Unit.INSTANCE;
    }

    private static final Unit lambda__1732015837$lambda$0$0$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1732015837, startOffset=11442, endOffset=11669)
    private static final Unit lambda__1732015837$lambda$0(Scope $this$navigation, PasswordRecoveryKey it, Composer $composer, int $changed) {
        void var2_2;
        Object object;
        Object object2;
        void var3_5;
        void $this$cache$iv;
        Object this_$iv;
        Intrinsics.checkNotNullParameter((Object)$this$navigation, (String)"$this$navigation");
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1732015837, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-1732015837.<anonymous> (AppNavigationGraph.kt:255)");
        }
        $this$navigation = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
        it = $composer;
        Object object3 = it.consume((CompositionLocal)this_$iv);
        Object navigator = (AppNavigator)object3;
        Composer $composer$iv = $composer;
        ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
        Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
        viewModelStoreOwner$iv = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(AuthViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)scope$iv, null);
        AuthViewModel authViewModel = (AuthViewModel)viewModelStoreOwner$iv;
        viewModelStoreOwner$iv = $composer;
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv = $this$cache$iv.rememberedValue();
        if (var3_5 != false || it$iv == Composer.Companion.getEmpty()) {
            void var1_1;
            AuthViewModel authViewModel2;
            authViewModel = authViewModel2 = authViewModel;
            Object value$iv = () -> ComposableSingletons$AppNavigationGraphKt.lambda__1732015837$lambda$0$0$0((AppNavigator)navigator);
            var1_1.updateRememberedValue(value$iv);
            object = object2;
        } else {
            object = it$iv;
        }
        object2 = (Function0)object;
        PlatformAuthScreens_desktopKt.PasswordRecoveryScreen(authViewModel, (Function0<Unit>)object2, (Composer)var2_2, AuthViewModel.$stable);
        return Unit.INSTANCE;
    }

    private static final ParametersHolder lambda__335410929$lambda$0$0$0(ProfileListKey $key) {
        ProfileListKey profileListKey;
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = objectArray;
        objectArray[0] = profileListKey;
        return ParametersHolderKt.parametersOf((Object[])objectArray2);
    }

    private static final Unit lambda__335410929$lambda$0$2$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-335410929, startOffset=11706, endOffset=12074)
    private static final Unit lambda__335410929$lambda$0(Scope $this$navigation, ProfileListKey key, Composer $composer, int $changed) {
        void var2_6;
        Object object;
        void var1_4;
        Object object2;
        KFunction value$iv;
        Composer $this$cache$iv;
        void parameters$iv;
        Object object3;
        void $this$cache$iv2;
        Object this_$iv;
        Intrinsics.checkNotNullParameter((Object)$this$navigation, (String)"$this$navigation");
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-335410929, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-335410929.<anonymous> (AppNavigationGraph.kt:263)");
        }
        CompositionLocal compositionLocal = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
        Composer composer = $composer;
        this_$iv = composer.consume((CompositionLocal)this_$iv);
        Object navigator = (AppNavigator)this_$iv;
        this_$iv = $composer;
        boolean invalid$iv22 = ($changed & 0x70 ^ 0x30) > 32 && $composer.changedInstance((Object)key) || ($changed & 0x30) == 32;
        Object it$iv = $this$cache$iv2.rememberedValue();
        if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
            Function0 value$iv2 = () -> ComposableSingletons$AppNavigationGraphKt.lambda__335410929$lambda$0$0$0(key);
            $this$cache$iv2.updateRememberedValue((Object)value$iv2);
            object3 = value$iv2;
        } else {
            object3 = it$iv;
        }
        Function0 invalid$iv22 = (Function0)object3;
        Composer $composer$iv = $composer;
        ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
        Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
        viewModelStoreOwner$iv = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(ProfileListViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)scope$iv, (Function0)parameters$iv);
        ProfileListViewModel profileListViewModel = (ProfileListViewModel)viewModelStoreOwner$iv;
        viewModelStoreOwner$iv = $composer;
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv2 = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
            profileListViewModel = invalid$iv = profileListViewModel;
            value$iv = (KFunction)new Function1<Integer, Unit>((AppNavigator)navigator){
                {
                    void var1_1;
                }

                /*
                 * WARNING - void declaration
                 */
                private void invoke(int p0) {
                    void var1_1;
                    ((AppNavigator)((CallableReference)this).receiver).navigateToAnime((int)var1_1);
                }
            };
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object2 = value$iv;
        } else {
            object2 = it$iv2;
        }
        it$iv2 = (KFunction)object2;
        Function1 function1 = (Function1)it$iv2;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changedInstance(navigator);
        it$iv2 = $this$cache$iv.rememberedValue();
        if (var1_4 != false || it$iv2 == Composer.Companion.getEmpty()) {
            void var3_8;
            Object object4;
            value$iv = function1;
            ProfileListViewModel profileListViewModel2 = profileListViewModel;
            object4 = () -> ComposableSingletons$AppNavigationGraphKt.lambda__335410929$lambda$0$2$0((AppNavigator)object4);
            profileListViewModel = profileListViewModel2;
            function1 = value$iv;
            value$iv = object4;
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object = var3_8;
        } else {
            object = it$iv2;
        }
        compositionLocal = (Function0)object;
        PlatformProfileListScreen_desktopKt.ProfileListScreen(profileListViewModel, (Function1<? super Integer, Unit>)function1, (Function0<Unit>)compositionLocal, (Composer)var2_6, ProfileListViewModel.$stable);
        return Unit.INSTANCE;
    }

    private static final Unit lambda__1765078734$lambda$0$0$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit lambda__1765078734$lambda$0$1$0(SessionManager $session, AppNavigator $navigator, DownloadedEpisode episode) {
        block0: {
            PlayerKey playerKey;
            void var1_1;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)episode, (String)"episode");
            PlayerKey playerKey2 = DownloadedPlaybackKt.downloadedPlaybackDestination((DownloadedEpisode)var2_2, $session.isPremium());
            if (playerKey2 == null) break block0;
            PlayerKey it = playerKey2;
            var1_1.navigateTo(playerKey);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1765078734, startOffset=12109, endOffset=12575)
    private static final Unit lambda__1765078734$lambda$0(Scope $this$navigation, DownloadsKey it, Composer $composer, int $changed2) {
        void var2_5;
        Object object;
        Object object2;
        Function0 value$iv;
        Composer $this$cache$iv;
        ViewModel viewModel;
        Object object3;
        void $this$cache$iv$iv;
        void this_$iv;
        Intrinsics.checkNotNullParameter((Object)$this$navigation, (String)"$this$navigation");
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1765078734, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-1765078734.<anonymous> (AppNavigationGraph.kt:274)");
        }
        it = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
        Composer $changed2 = $composer;
        Object object4 = $changed2.consume((CompositionLocal)this_$iv);
        Object navigator = (AppNavigator)object4;
        Composer $composer$iv = $composer;
        Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
        Composer composer = $composer$iv;
        boolean invalid$iv$iv = $composer$iv.changed(null) | $composer$iv.changed((Object)scope$iv);
        Object it$iv$iv = $this$cache$iv$iv.rememberedValue();
        if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
            Object value$iv$iv = Scope.get$default((Scope)scope$iv, (KClass)Reflection.getOrCreateKotlinClass(SessionManager.class), null, null, (int)4, null);
            $this$cache$iv$iv.updateRememberedValue(value$iv$iv);
            object3 = value$iv$iv;
        } else {
            object3 = it$iv$iv;
        }
        Object value$iv$iv = object3;
        value$iv$iv = object3;
        SessionManager session = (SessionManager)object3;
        Composer $composer$iv2 = $composer;
        ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv2, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
        Scope scope$iv2 = KoinApplicationKt.currentKoinScope((Composer)$composer$iv2, (int)0);
        viewModel = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(DownloadsViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)viewModel, null, (Scope)scope$iv2, null);
        viewModel = (DownloadsViewModel)viewModel;
        viewModelStoreOwner$iv = $composer;
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            value$iv = () -> ComposableSingletons$AppNavigationGraphKt.lambda__1765078734$lambda$0$0$0((AppNavigator)navigator);
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object2 = value$iv;
        } else {
            object2 = it$iv;
        }
        Function0 function0 = invalid$iv = (Function0)object2;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changedInstance((Object)session) | $composer.changedInstance(navigator);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object object5;
            void var1_4;
            Function0 function02;
            function0 = function02 = function0;
            value$iv = arg_0 -> ComposableSingletons$AppNavigationGraphKt.lambda__1765078734$lambda$0$1$0((SessionManager)var1_4, (AppNavigator)object5, arg_0);
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object = value$iv;
        } else {
            object = it$iv;
        }
        Function1 function1 = (Function1)object;
        PlatformDownloadsScreen_desktopKt.DownloadsScreen((Function0<Unit>)function0, (Function1<? super DownloadedEpisode, Unit>)function1, (DownloadsViewModel)viewModel, (Composer)var2_5, DownloadsViewModel.$stable << 6, 0);
        return Unit.INSTANCE;
    }

    private static final Unit lambda__668883309$lambda$0$0$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-668883309, startOffset=12609, endOffset=12930)
    private static final Unit lambda__668883309$lambda$0(Scope $this$navigation, SettingsKey it, Composer $composer, int $changed) {
        void var2_2;
        Object object;
        void $this$cache$iv;
        ViewModel viewModel;
        void this_$iv;
        Intrinsics.checkNotNullParameter((Object)$this$navigation, (String)"$this$navigation");
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        if (ComposerKt.isTraceInProgress()) {
            void var3_3;
            ComposerKt.traceEventStart((int)-668883309, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-668883309.<anonymous> (AppNavigationGraph.kt:286)");
        }
        it = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
        Composer composer = $composer;
        Object object2 = composer.consume((CompositionLocal)this_$iv);
        Object navigator = (AppNavigator)object2;
        Composer $composer$iv = $composer;
        ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
        Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
        viewModel = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(SettingsViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)viewModel, null);
        viewModel = (SettingsViewModel)viewModel;
        boolean bl = Dimens_desktopKt.currentAdaptivePlatform($composer, 0) != AdaptivePlatform.DESKTOP;
        viewModelStoreOwner$iv = $composer;
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object object3;
            Object value$iv = () -> ComposableSingletons$AppNavigationGraphKt.lambda__668883309$lambda$0$0$0((AppNavigator)navigator);
            $this$cache$iv.updateRememberedValue(value$iv);
            object = object3;
        } else {
            object = it$iv;
        }
        Function0 function0 = (Function0)object;
        PlatformSettingsScreen_desktopKt.SettingsScreen((Function0<Unit>)function0, (SettingsViewModel)viewModel, bl, (Composer)var2_2, SettingsViewModel.$stable << 3, 0);
        return Unit.INSTANCE;
    }

    private static final ParametersHolder lambda__701510334$lambda$0$0$0(GenreResultsKey $key) {
        GenreResultsKey genreResultsKey;
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = objectArray;
        objectArray[0] = genreResultsKey;
        return ParametersHolderKt.parametersOf((Object[])objectArray2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit lambda__701510334$lambda$0$1$0(AppNavigator $navigator, Anime anime) {
        void var1_1;
        AppNavigator appNavigator;
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        appNavigator.navigateToAnime(var1_1.getId());
        return Unit.INSTANCE;
    }

    private static final Unit lambda__701510334$lambda$0$2$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-701510334, startOffset=12968, endOffset=13407)
    private static final Unit lambda__701510334$lambda$0(Scope $this$navigation, GenreResultsKey key, Composer $composer, int $changed) {
        void var2_2;
        Object object;
        Object object2;
        Function1 value$iv;
        Composer $this$cache$iv;
        void parameters$iv;
        GenresViewModel genresViewModel;
        void key$iv;
        Object object3;
        void $this$cache$iv2;
        String this_$iv;
        Intrinsics.checkNotNullParameter((Object)$this$navigation, (String)"$this$navigation");
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-701510334, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-701510334.<anonymous> (AppNavigationGraph.kt:295)");
        }
        CompositionLocal compositionLocal = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
        Composer composer = $composer;
        Object object4 = composer.consume((CompositionLocal)this_$iv);
        Object navigator = (AppNavigator)object4;
        this_$iv = "genres_" + key.getGenreSlug();
        object4 = $composer;
        boolean invalid$iv22 = ($changed & 0x70 ^ 0x30) > 32 && $composer.changedInstance((Object)key) || ($changed & 0x30) == 32;
        Object it$iv = $this$cache$iv2.rememberedValue();
        if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
            Function0 value$iv2 = () -> ComposableSingletons$AppNavigationGraphKt.lambda__701510334$lambda$0$0$0(key);
            $this$cache$iv2.updateRememberedValue((Object)value$iv2);
            object3 = value$iv2;
        } else {
            object3 = it$iv;
        }
        Function0 invalid$iv22 = (Function0)object3;
        Composer $composer$iv = $composer;
        ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
        Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
        viewModelStoreOwner$iv = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(GenresViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), (String)key$iv, (CreationExtras)genresViewModel, null, (Scope)scope$iv, (Function0)parameters$iv);
        GenresViewModel genresViewModel2 = (GenresViewModel)viewModelStoreOwner$iv;
        viewModelStoreOwner$iv = $composer;
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv2 = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
            genresViewModel2 = genresViewModel = genresViewModel2;
            value$iv = arg_0 -> ComposableSingletons$AppNavigationGraphKt.lambda__701510334$lambda$0$1$0((AppNavigator)navigator, arg_0);
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object2 = value$iv;
        } else {
            object2 = it$iv2;
        }
        Function1 function1 = invalid$iv = (Function1)object2;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changedInstance(navigator);
        it$iv2 = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
            void var3_4;
            Object object5;
            value$iv = function1;
            genresViewModel = genresViewModel2;
            object5 = () -> ComposableSingletons$AppNavigationGraphKt.lambda__701510334$lambda$0$2$0((AppNavigator)object5);
            genresViewModel2 = genresViewModel;
            function1 = value$iv;
            value$iv = object5;
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object = var3_4;
        } else {
            object = it$iv2;
        }
        Function0 function0 = (Function0)object;
        DesktopGenreResultsScreenKt.GenreResultsScreen(genresViewModel2, (Function1<? super Anime, Unit>)function1, (Function0<Unit>)function0, null, (Composer)var2_2, GenresViewModel.$stable, 8);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final DisposableEffectResult lambda_1296928113$lambda$0$3$0(PointsViewModel $pointsViewModel, MutableState $pointsAdToken$delegate, AdManager $adManager, DisposableEffectScope $this$DisposableEffect) {
        void var2_2;
        void var1_1;
        PointsViewModel pointsViewModel;
        Intrinsics.checkNotNullParameter((Object)$this$DisposableEffect, (String)"$this$DisposableEffect");
        return new DisposableEffectResult(pointsViewModel, (MutableState)var1_1, (AdManager)var2_2){
            private /* synthetic */ PointsViewModel $pointsViewModel$inlined;
            private /* synthetic */ MutableState $pointsAdToken$delegate$inlined;
            private /* synthetic */ AdManager $adManager$inlined;
            {
                this.$pointsViewModel$inlined = pointsViewModel;
                this.$pointsAdToken$delegate$inlined = mutableState;
                this.$adManager$inlined = adManager;
            }

            public final void dispose() {
                if (ComposableSingletons$AppNavigationGraphKt.access$lambda_1296928113$lambda$0$1(this.$pointsAdToken$delegate$inlined) != null) {
                }
                ComposableSingletons$AppNavigationGraphKt.access$lambda_1296928113$lambda$0$2(this.$pointsAdToken$delegate$inlined, null);
                this.$pointsViewModel$inlined.onAdDismissed();
            }
        };
    }

    private static final Unit lambda_1296928113$lambda$0$4$0$0$0() {
        return Unit.INSTANCE;
    }

    private static final Unit lambda_1296928113$lambda$0$4$0$0$1(PointsViewModel $pointsViewModel) {
        $pointsViewModel.onAdRewarded();
        return Unit.INSTANCE;
    }

    private static final Unit lambda_1296928113$lambda$0$4$0$0$2(PointsViewModel $pointsViewModel, MutableState $pointsAdToken$delegate) {
        PointsViewModel pointsViewModel;
        ComposableSingletons$AppNavigationGraphKt.lambda_1296928113$lambda$0$2((MutableState<String>)$pointsAdToken$delegate, null);
        pointsViewModel.onAdDismissed();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit lambda_1296928113$lambda$0$4$0$0$3(PointsViewModel $pointsViewModel, MutableState $pointsAdToken$delegate, AdFailure failure2) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)failure2), (String)"failure");
        ComposableSingletons$AppNavigationGraphKt.lambda_1296928113$lambda$0$2((MutableState<String>)var1_1, null);
        if (var2_2 == AdFailure.SKIPPED) {
            $pointsViewModel.onAdDismissed();
        } else {
            PointsViewModel pointsViewModel;
            pointsViewModel.onAdFailed();
        }
        return Unit.INSTANCE;
    }

    private static final boolean lambda_1296928113$lambda$0$4$0$0$4(ChristmasGiftGate $giftGate) {
        return !$giftGate.isActive();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit lambda_1296928113$lambda$0$4$0$0(PointsViewModel $pointsViewModel, AdManager $adManager, MutableState $pointsAdToken$delegate, ChristmasGiftGate $giftGate) {
        void var3_3;
        void var2_2;
        PointsViewModel pointsViewModel;
        AdPlacement adPlacement = AdPlacement.POINTS;
        KFunction kFunction = (KFunction)new Function1<AdLoadStage, Unit>($pointsViewModel){
            {
                void var1_1;
            }

            /*
             * WARNING - void declaration
             */
            private void invoke(AdLoadStage p0) {
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)((Object)p0), (String)"p0");
                ((PointsViewModel)((Object)((CallableReference)this).receiver)).onAdLoadStageChanged((AdLoadStage)var1_1);
            }
        };
        ComposableSingletons$AppNavigationGraphKt.lambda_1296928113$lambda$0$2((MutableState<String>)$pointsAdToken$delegate, AdManager.loadAd(adPlacement, (Function0<Unit>)((Function0)ComposableSingletons$AppNavigationGraphKt::lambda_1296928113$lambda$0$4$0$0$0), (Function0<Unit>)((Function0)() -> ComposableSingletons$AppNavigationGraphKt.lambda_1296928113$lambda$0$4$0$0$1($pointsViewModel)), (Function0<Unit>)((Function0)() -> ComposableSingletons$AppNavigationGraphKt.lambda_1296928113$lambda$0$4$0$0$2($pointsViewModel, $pointsAdToken$delegate)), (Function1<? super AdFailure, Unit>)((Function1)arg_0 -> ComposableSingletons$AppNavigationGraphKt.lambda_1296928113$lambda$0$4$0$0$3(pointsViewModel, (MutableState)var2_2, arg_0)), (Function1<? super AdLoadStage, Unit>)((Function1)kFunction), (Function0<Boolean>)((Function0)() -> ComposableSingletons$AppNavigationGraphKt.lambda_1296928113$lambda$0$4$0$0$4((ChristmasGiftGate)var3_3))));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit lambda_1296928113$lambda$0$4$0(ChristmasGiftGate $giftGate, PointsViewModel $pointsViewModel, AdManager $adManager, MutableState $pointsAdToken$delegate) {
        if (!$giftGate.isActive()) {
            ChristmasGiftGate christmasGiftGate;
            void var3_3;
            void var2_2;
            void var1_1;
            void v0 = var1_1;
            v0.requestAd((Function0<Unit>)((Function0)() -> ComposableSingletons$AppNavigationGraphKt.lambda_1296928113$lambda$0$4$0$0((PointsViewModel)v0, (AdManager)var2_2, (MutableState)var3_3, christmasGiftGate)));
        }
        return Unit.INSTANCE;
    }

    private static final Unit lambda_1296928113$lambda$0$5$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1296928113, startOffset=13445, endOffset=15437)
    private static final Unit lambda_1296928113$lambda$0(Scope $this$navigation, KawaiiPointsKey it, Composer $composer, int $changed2) {
        void var2_2;
        Object object;
        void $this$cache$iv;
        void var1_1;
        Composer composer;
        Object object2;
        Object object3;
        Object value$iv;
        Object object4;
        void $this$cache$iv$iv;
        Object object5;
        void $this$cache$iv$iv2;
        void this_$iv;
        Intrinsics.checkNotNullParameter((Object)$this$navigation, (String)"$this$navigation");
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1296928113, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$1296928113.<anonymous> (AppNavigationGraph.kt:307)");
        }
        it = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
        Composer $changed2 = $composer;
        Object object6 = $changed2.consume((CompositionLocal)this_$iv);
        Object navigator = (AppNavigator)object6;
        Composer $composer$iv = $composer;
        ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        Object viewModelStoreOwner$iv = viewModelStoreOwner;
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
        Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
        extras$iv = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(PointsViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)scope$iv, null);
        PointsViewModel pointsViewModel = (PointsViewModel)extras$iv;
        Composer $composer$iv2 = $composer;
        Scope scope$iv2 = KoinApplicationKt.currentKoinScope((Composer)$composer$iv2, (int)0);
        scope$iv = $composer$iv2;
        boolean invalid$iv$iv22 = $composer$iv2.changed(null) | $composer$iv2.changed((Object)scope$iv2);
        Object it$iv$iv = $this$cache$iv$iv2.rememberedValue();
        if (invalid$iv$iv22 || it$iv$iv == Composer.Companion.getEmpty()) {
            Object value$iv$iv = Scope.get$default((Scope)scope$iv2, (KClass)Reflection.getOrCreateKotlinClass(ChristmasGiftGate.class), null, null, (int)4, null);
            $this$cache$iv$iv2.updateRememberedValue(value$iv$iv);
            object5 = value$iv$iv;
        } else {
            object5 = it$iv$iv;
        }
        viewModelStoreOwner$iv = object5;
        viewModelStoreOwner$iv = object5;
        ChristmasGiftGate giftGate = (ChristmasGiftGate)object5;
        $composer$iv = $composer;
        Scope scope$iv3 = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
        Composer invalid$iv$iv22 = $composer$iv;
        boolean invalid$iv$iv = $composer$iv.changed(null) | $composer$iv.changed((Object)scope$iv3);
        Object it$iv$iv2 = $this$cache$iv$iv.rememberedValue();
        if (invalid$iv$iv || it$iv$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv$iv = Scope.get$default((Scope)scope$iv3, (KClass)Reflection.getOrCreateKotlinClass(AdManager.class), null, null, (int)4, null);
            $this$cache$iv$iv.updateRememberedValue(value$iv$iv);
            object4 = value$iv$iv;
        } else {
            object4 = it$iv$iv2;
        }
        Object value$iv$iv = object4;
        value$iv$iv = object4;
        AdManager adManager = (AdManager)object4;
        Composer $this$cache$iv2 = $composer;
        Object it$iv = $this$cache$iv2.rememberedValue();
        if (it$iv == Composer.Companion.getEmpty()) {
            value$iv = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
            $this$cache$iv2.updateRememberedValue(value$iv);
            object3 = value$iv;
        } else {
            object3 = it$iv;
        }
        MutableState pointsAdToken$delegate = value$iv = (MutableState)object3;
        Object object7 = adManager;
        PointsViewModel pointsViewModel2 = pointsViewModel;
        $this$cache$iv2 = $composer;
        boolean invalid$iv2 = $composer.changedInstance((Object)adManager) | $composer.changedInstance((Object)pointsViewModel);
        it$iv = $this$cache$iv2.rememberedValue();
        if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
            value$iv = pointsViewModel2;
            it$iv = object7;
            Function1 invalid$iv2 = arg_0 -> ComposableSingletons$AppNavigationGraphKt.lambda_1296928113$lambda$0$3$0(pointsViewModel, pointsAdToken$delegate, adManager, arg_0);
            object7 = it$iv;
            pointsViewModel2 = value$iv;
            Function1 value$iv2 = invalid$iv2;
            $this$cache$iv2.updateRememberedValue((Object)value$iv2);
            object2 = value$iv2;
        } else {
            object2 = it$iv;
        }
        value$iv = (Function1)object2;
        EffectsKt.DisposableEffect((Object)object7, (Object)((Object)pointsViewModel2), (Function1)value$iv, (Composer)$composer, (int)(AdManager.$stable | PointsViewModel.$stable << 3));
        $composer.startReplaceGroup(-739728413);
        $composer.endReplaceGroup();
        if (false) {
            Object object8;
            $composer.startReplaceGroup(-739662936);
            $this$cache$iv2 = $composer;
            boolean invalid$iv3 = $composer.changedInstance((Object)giftGate) | $composer.changedInstance((Object)pointsViewModel) | $composer.changedInstance((Object)adManager);
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
                void var3_4;
                Function0 value$iv3 = () -> ComposableSingletons$AppNavigationGraphKt.lambda_1296928113$lambda$0$4$0(giftGate, pointsViewModel, adManager, pointsAdToken$delegate);
                $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                object8 = var3_4;
            } else {
                object8 = it$iv2;
            }
            Function0 value$iv2 = (Function0)object8;
            $this$cache$iv2 = value$iv2;
            $composer.endReplaceGroup();
            composer = $this$cache$iv2;
        } else {
            $composer.startReplaceGroup(-738632403);
            $composer.endReplaceGroup();
            composer = null;
        }
        Composer onWatchAd2 = composer;
        void v9 = var1_1;
        Composer value$iv2 = $composer;
        boolean invalid$iv4 = $composer.changedInstance(navigator);
        Object it$iv3 = $this$cache$iv.rememberedValue();
        if (invalid$iv4 || it$iv3 == Composer.Companion.getEmpty()) {
            Object object9;
            void var9_17;
            v9 = var9_17 = v9;
            Object value$iv4 = () -> ComposableSingletons$AppNavigationGraphKt.lambda_1296928113$lambda$0$5$0((AppNavigator)navigator);
            $this$cache$iv.updateRememberedValue(value$iv4);
            object = object9;
        } else {
            object = it$iv3;
        }
        Function0 function0 = (Function0)object;
        PlatformKawaiiPointsScreen_desktopKt.KawaiiPointsScreen((PointsViewModel)v9, (Function0<Unit>)function0, onWatchAd2, (Composer)var2_2, PointsViewModel.$stable, 0);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ String access$lambda_1296928113$lambda$0$1(MutableState $pointsAdToken$delegate) {
        MutableState mutableState = $pointsAdToken$delegate;
        mutableState = (State)mutableState;
        return (String)mutableState.getValue();
    }

    public static final /* synthetic */ void access$lambda_1296928113$lambda$0$2(MutableState $pointsAdToken$delegate, String string2) {
        ComposableSingletons$AppNavigationGraphKt.lambda_1296928113$lambda$0$2((MutableState<String>)$pointsAdToken$delegate, null);
    }
}

