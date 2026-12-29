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
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.darkdeveloper.kawaiianimes.data.ads.AdFailure;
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
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* JADX INFO: compiled from: AppNavigationGraph.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/ComposableSingletons$AppNavigationGraphKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nAppNavigationGraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppNavigationGraph.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/ComposableSingletons$AppNavigationGraphKt\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Inject.kt\norg/koin/compose/InjectKt\n+ 10 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,360:1\n85#2:361\n117#2,2:362\n75#3:364\n75#3:365\n75#3:366\n75#3:367\n75#3:368\n75#3:375\n75#3:392\n75#3:399\n75#3:428\n75#3:451\n75#3:468\n75#3:497\n75#3:552\n75#3:581\n75#3:616\n75#3:645\n75#3:662\n75#3:692\n75#3:727\n75#3:744\n75#3:778\n75#3:825\n1047#4,6:369\n1047#4,6:376\n1047#4,6:393\n1047#4,6:400\n1047#4,6:416\n1047#4,6:422\n1047#4,6:439\n1047#4,6:445\n1047#4,6:462\n1047#4,6:469\n1047#4,6:485\n1047#4,6:491\n1047#4,6:498\n1047#4,3:521\n1050#4,3:525\n1047#4,6:528\n1047#4,6:534\n1047#4,6:540\n1047#4,6:546\n1047#4,6:553\n1047#4,6:569\n1047#4,6:575\n1047#4,6:592\n1047#4,6:598\n1047#4,6:604\n1047#4,6:610\n1047#4,6:627\n1047#4,6:633\n1047#4,6:639\n1047#4,6:656\n1047#4,6:663\n1047#4,6:679\n1047#4,6:685\n1128#4,3:698\n1131#4,3:702\n1047#4,6:715\n1047#4,6:721\n1047#4,6:738\n1047#4,6:745\n1047#4,6:761\n1047#4,6:767\n1128#4,3:794\n1131#4,3:798\n1128#4,3:806\n1131#4,3:810\n1047#4,6:813\n1047#4,6:819\n1047#4,6:826\n1047#4,6:832\n54#5:382\n48#5,9:383\n54#5:406\n48#5,9:407\n54#5:429\n48#5,9:430\n54#5:452\n48#5,9:453\n54#5:475\n48#5,9:476\n54#5:504\n48#5,9:505\n54#5:559\n48#5,9:560\n54#5:582\n48#5,9:583\n54#5:617\n48#5,9:618\n54#5:646\n48#5,9:647\n54#5:669\n48#5,9:670\n54#5:705\n48#5,9:706\n54#5:728\n48#5,9:729\n54#5:751\n48#5,9:752\n54#5:779\n48#5,9:780\n869#6:514\n866#6,6:515\n867#7:524\n1#8:691\n90#9:693\n88#9,4:694\n92#9:701\n90#9:789\n88#9,4:790\n92#9:797\n90#9:801\n88#9,4:802\n92#9:809\n237#10,5:773\n*S KotlinDebug\n*F\n+ 1 AppNavigationGraph.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/ComposableSingletons$AppNavigationGraphKt\n*L\n312#1:361\n312#1:362,2\n104#1:364\n105#1:365\n107#1:366\n108#1:367\n109#1:368\n125#1:375\n136#1:392\n141#1:399\n156#1:428\n165#1:451\n173#1:468\n186#1:497\n218#1:552\n235#1:581\n246#1:616\n256#1:645\n264#1:662\n275#1:692\n287#1:727\n296#1:744\n308#1:778\n320#1:825\n112#1:369,6\n130#1:376,6\n137#1:393,6\n144#1:400,6\n150#1:416,6\n151#1:422,6\n159#1:439,6\n160#1:445,6\n168#1:462,6\n176#1:469,6\n178#1:485,6\n181#1:491,6\n188#1:498,6\n190#1:521,3\n190#1:525,3\n193#1:528,6\n205#1:534,6\n206#1:540,6\n207#1:546,6\n221#1:553,6\n226#1:569,6\n230#1:575,6\n238#1:592,6\n239#1:598,6\n240#1:604,6\n241#1:610,6\n249#1:627,6\n250#1:633,6\n251#1:639,6\n259#1:656,6\n267#1:663,6\n269#1:679,6\n270#1:685,6\n276#1:698,3\n276#1:702,3\n279#1:715,6\n280#1:721,6\n290#1:738,6\n300#1:745,6\n302#1:761,6\n303#1:767,6\n310#1:794,3\n310#1:798,3\n311#1:806,3\n311#1:810,3\n312#1:813,6\n313#1:819,6\n321#1:826,6\n346#1:832,6\n129#1:382\n129#1:383,9\n142#1:406\n142#1:407,9\n158#1:429\n158#1:430,9\n167#1:452\n167#1:453,9\n175#1:475\n175#1:476,9\n187#1:504\n187#1:505,9\n220#1:559\n220#1:560,9\n237#1:582\n237#1:583,9\n248#1:617\n248#1:618,9\n258#1:646\n258#1:647,9\n266#1:669\n266#1:670,9\n278#1:705\n278#1:706,9\n289#1:728\n289#1:729,9\n298#1:751\n298#1:752,9\n309#1:779\n309#1:780,9\n190#1:514\n190#1:515,6\n190#1:524\n276#1:693\n276#1:694,4\n276#1:701\n310#1:789\n310#1:790,4\n310#1:797\n311#1:801\n311#1:802,4\n311#1:809\n314#1:773,5\n*E\n"})
public final class ComposableSingletons$AppNavigationGraphKt {
    public static final ComposableSingletons$AppNavigationGraphKt INSTANCE = new ComposableSingletons$AppNavigationGraphKt();
    private static Function4<Scope, SplashKey, Composer, Integer, Unit> lambda$569744195 = ComposableLambdaKt.composableLambdaInstance(569744195, false, (v0, v1, v2, v3) -> {
        return lambda_569744195$lambda$0(v0, v1, v2, v3);
    });
    private static Function4<Scope, HomeKey, Composer, Integer, Unit> lambda$215675956 = ComposableLambdaKt.composableLambdaInstance(215675956, false, (v0, v1, v2, v3) -> {
        return lambda_215675956$lambda$0(v0, v1, v2, v3);
    });

    /* JADX INFO: renamed from: lambda$-1441444329, reason: not valid java name */
    private static Function4<Scope, AnimeDetailKey, Composer, Integer, Unit> f50lambda$1441444329 = ComposableLambdaKt.composableLambdaInstance(-1441444329, false, (v0, v1, v2, v3) -> {
        return lambda__1441444329$lambda$0(v0, v1, v2, v3);
    });
    private static Function4<Scope, NotificationsKey, Composer, Integer, Unit> lambda$285625171 = ComposableLambdaKt.composableLambdaInstance(285625171, false, (v0, v1, v2, v3) -> {
        return lambda_285625171$lambda$0(v0, v1, v2, v3);
    });

    /* JADX INFO: renamed from: lambda$-587710552, reason: not valid java name */
    private static Function4<Scope, AnimeListKey, Composer, Integer, Unit> f51lambda$587710552 = ComposableLambdaKt.composableLambdaInstance(-587710552, false, (v0, v1, v2, v3) -> {
        return lambda__587710552$lambda$0(v0, v1, v2, v3);
    });
    private static Function4<Scope, CalendarKey, Composer, Integer, Unit> lambda$1124230513 = ComposableLambdaKt.composableLambdaInstance(1124230513, false, (v0, v1, v2, v3) -> {
        return lambda_1124230513$lambda$0(v0, v1, v2, v3);
    });

    /* JADX INFO: renamed from: lambda$-1616155611, reason: not valid java name */
    private static Function4<Scope, DebugKey, Composer, Integer, Unit> f52lambda$1616155611 = ComposableLambdaKt.composableLambdaInstance(-1616155611, false, (v0, v1, v2, v3) -> {
        return lambda__1616155611$lambda$0(v0, v1, v2, v3);
    });

    /* JADX INFO: renamed from: lambda$-81587883, reason: not valid java name */
    private static Function4<Scope, EpisodesKey, Composer, Integer, Unit> f53lambda$81587883 = ComposableLambdaKt.composableLambdaInstance(-81587883, false, (v0, v1, v2, v3) -> {
        return lambda__81587883$lambda$0(v0, v1, v2, v3);
    });

    /* JADX INFO: renamed from: lambda$-632403198, reason: not valid java name */
    private static Function4<Scope, LanguageSelectionKey, Composer, Integer, Unit> f54lambda$632403198 = ComposableLambdaKt.composableLambdaInstance(-632403198, false, (v0, v1, v2, v3) -> {
        return lambda__632403198$lambda$0(v0, v1, v2, v3);
    });

    /* JADX INFO: renamed from: lambda$-1335520470, reason: not valid java name */
    private static Function4<Scope, PlayerKey, Composer, Integer, Unit> f55lambda$1335520470 = ComposableLambdaKt.composableLambdaInstance(-1335520470, false, (v0, v1, v2, v3) -> {
        return lambda__1335520470$lambda$0(v0, v1, v2, v3);
    });
    private static Function4<Scope, LoginKey, Composer, Integer, Unit> lambda$1819718836 = ComposableLambdaKt.composableLambdaInstance(1819718836, false, (v0, v1, v2, v3) -> {
        return lambda_1819718836$lambda$0(v0, v1, v2, v3);
    });

    /* JADX INFO: renamed from: lambda$-562845801, reason: not valid java name */
    private static Function4<Scope, RegisterKey, Composer, Integer, Unit> f56lambda$562845801 = ComposableLambdaKt.composableLambdaInstance(-562845801, false, (v0, v1, v2, v3) -> {
        return lambda__562845801$lambda$0(v0, v1, v2, v3);
    });

    /* JADX INFO: renamed from: lambda$-1732015837, reason: not valid java name */
    private static Function4<Scope, PasswordRecoveryKey, Composer, Integer, Unit> f57lambda$1732015837 = ComposableLambdaKt.composableLambdaInstance(-1732015837, false, (v0, v1, v2, v3) -> {
        return lambda__1732015837$lambda$0(v0, v1, v2, v3);
    });

    /* JADX INFO: renamed from: lambda$-335410929, reason: not valid java name */
    private static Function4<Scope, ProfileListKey, Composer, Integer, Unit> f58lambda$335410929 = ComposableLambdaKt.composableLambdaInstance(-335410929, false, (v0, v1, v2, v3) -> {
        return lambda__335410929$lambda$0(v0, v1, v2, v3);
    });

    /* JADX INFO: renamed from: lambda$-1765078734, reason: not valid java name */
    private static Function4<Scope, DownloadsKey, Composer, Integer, Unit> f59lambda$1765078734 = ComposableLambdaKt.composableLambdaInstance(-1765078734, false, (v0, v1, v2, v3) -> {
        return lambda__1765078734$lambda$0(v0, v1, v2, v3);
    });

    /* JADX INFO: renamed from: lambda$-668883309, reason: not valid java name */
    private static Function4<Scope, SettingsKey, Composer, Integer, Unit> f60lambda$668883309 = ComposableLambdaKt.composableLambdaInstance(-668883309, false, (v0, v1, v2, v3) -> {
        return lambda__668883309$lambda$0(v0, v1, v2, v3);
    });

    /* JADX INFO: renamed from: lambda$-701510334, reason: not valid java name */
    private static Function4<Scope, GenreResultsKey, Composer, Integer, Unit> f61lambda$701510334 = ComposableLambdaKt.composableLambdaInstance(-701510334, false, (v0, v1, v2, v3) -> {
        return lambda__701510334$lambda$0(v0, v1, v2, v3);
    });
    private static Function4<Scope, KawaiiPointsKey, Composer, Integer, Unit> lambda$1296928113 = ComposableLambdaKt.composableLambdaInstance(1296928113, false, (v0, v1, v2, v3) -> {
        return lambda_1296928113$lambda$0(v0, v1, v2, v3);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 569744195, startOffset = 5303, endOffset = 5881)
    @Composable
    private static final Unit lambda_569744195$lambda$0(Scope $this$navigation, SplashKey it, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$navigation, "$this$navigation");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(569744195, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$569744195.<anonymous> (AppNavigationGraph.kt:103)");
        }
        CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
        AppNavigator navigator = (AppNavigator) $composer.consume(this_$iv);
        CompositionLocal this_$iv2 = ChristmasEffectsKt.getLocalChristmasEffects();
        ChristmasEffects christmasEffects = (ChristmasEffects) $composer.consume(this_$iv2);
        CompositionLocal this_$iv3 = AppNavigationGraphKt.getLocalAppReady();
        boolean zBooleanValue = ((Boolean) $composer.consume(this_$iv3)).booleanValue();
        CompositionLocal this_$iv4 = SeasonalBrandingKt.getLocalChristmasSeason();
        boolean zBooleanValue2 = ((Boolean) $composer.consume(this_$iv4)).booleanValue();
        CompositionLocal this_$iv5 = AppNavigationGraphKt.getLocalStartSplashAnimation();
        boolean zBooleanValue3 = ((Boolean) $composer.consume(this_$iv5)).booleanValue();
        boolean decorations = christmasEffects.getDecorations();
        boolean animatedSnow = christmasEffects.getAnimatedSnow();
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = () -> {
                return lambda_569744195$lambda$0$0$0(r0);
            };
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        SplashScreenKt.SplashScreen((Function0) obj, zBooleanValue, zBooleanValue2, zBooleanValue3, decorations, animatedSnow, $composer, 0, 0);
        return Unit.INSTANCE;
    }

    private static final Unit lambda_569744195$lambda$0$0$0(AppNavigator $navigator) {
        $navigator.resetTo(HomeKey.INSTANCE);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 215675956, startOffset = 6217, endOffset = 6276)
    @Composable
    private static final Unit lambda_215675956$lambda$0(Scope $this$navigation, HomeKey it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$navigation, "$this$navigation");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(215675956, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$215675956.<anonymous> (AppNavigationGraph.kt:124)");
        }
        CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
        AppNavigation_desktopKt.HomeContent((AppNavigator) $composer.consume(this_$iv), $composer, AppNavigator.$stable);
        return Unit.INSTANCE;
    }

    private static final ParametersHolder lambda__1441444329$lambda$0$0$0(AnimeDetailKey $key) {
        return ParametersHolderKt.parametersOf(new Object[]{$key});
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1441444329, startOffset = 6313, endOffset = 6528)
    @Composable
    private static final Unit lambda__1441444329$lambda$0(Scope $this$navigation, AnimeDetailKey key, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$navigation, "$this$navigation");
        Intrinsics.checkNotNullParameter(key, "key");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1441444329, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-1441444329.<anonymous> (AppNavigationGraph.kt:128)");
        }
        boolean invalid$iv = ((($changed & 112) ^ 48) > 32 && $composer.changedInstance(key)) || ($changed & 48) == 32;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = () -> {
                return lambda__1441444329$lambda$0$0$0(r0);
            };
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        Function0 parameters$iv = (Function0) obj;
        ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner$iv == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        AnimeDetailViewModel animeDetailViewModel = (AnimeDetailViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(AnimeDetailViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, scope$iv, parameters$iv);
        int i = AnimeDetailViewModel.$stable;
        int i2 = AnimeDetailKey.$stable;
        AnimeDetailScreenKt.AnimeDetailScreen(animeDetailViewModel, key, $composer, i | (112 & $changed));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 285625171, startOffset = 6567, endOffset = 6703)
    @Composable
    private static final Unit lambda_285625171$lambda$0(Scope $this$navigation, NotificationsKey it, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$navigation, "$this$navigation");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(285625171, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$285625171.<anonymous> (AppNavigationGraph.kt:135)");
        }
        CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
        AppNavigator navigator = (AppNavigator) $composer.consume(this_$iv);
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = () -> {
                return lambda_285625171$lambda$0$0$0(r0);
            };
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        NotificationInboxButtonKt.NotificationInboxRoute((Function0) obj, $composer, 0);
        return Unit.INSTANCE;
    }

    private static final Unit lambda_285625171$lambda$0$0$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -587710552, startOffset = 6738, endOffset = 7291)
    @Composable
    private static final Unit lambda__587710552$lambda$0(Scope $this$navigation, AnimeListKey key, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter($this$navigation, "$this$navigation");
        Intrinsics.checkNotNullParameter(key, "key");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-587710552, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-587710552.<anonymous> (AppNavigationGraph.kt:140)");
        }
        CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
        AppNavigator navigator = (AppNavigator) $composer.consume(this_$iv);
        String key$iv = "explore_" + key.getCategory();
        boolean invalid$iv = ((($changed & 112) ^ 48) > 32 && $composer.changedInstance(key)) || ($changed & 48) == 32;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = () -> {
                return lambda__587710552$lambda$0$0$0(r0);
            };
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        Function0 parameters$iv = (Function0) obj;
        ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner$iv == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        ExploreViewModel viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv, (Qualifier) null, scope$iv, parameters$iv);
        String category = key.getCategory();
        boolean z = false;
        boolean z2 = false;
        boolean invalid$iv2 = $composer.changedInstance(navigator);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = (v1) -> {
                return lambda__587710552$lambda$0$1$0(r0, v1);
            };
            category = category;
            z = false;
            z2 = false;
            $composer.updateRememberedValue(value$iv2);
            obj2 = value$iv2;
        } else {
            obj2 = it$iv2;
        }
        Function1 function1 = (Function1) obj2;
        boolean invalid$iv3 = $composer.changedInstance(navigator);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
            String str = category;
            Object value$iv3 = () -> {
                return lambda__587710552$lambda$0$2$0(r0);
            };
            category = str;
            z = false;
            z2 = false;
            function1 = function1;
            $composer.updateRememberedValue(value$iv3);
            obj3 = value$iv3;
        } else {
            obj3 = it$iv3;
        }
        PlatformExploreScreen_desktopKt.ExploreScreen(category, z, z2, function1, (Function0) obj3, null, viewModel, $composer, 48 | (ExploreViewModel.$stable << 18), 36);
        return Unit.INSTANCE;
    }

    private static final ParametersHolder lambda__587710552$lambda$0$0$0(AnimeListKey $key) {
        return ParametersHolderKt.parametersOf(new Object[]{$key.getCategory()});
    }

    private static final Unit lambda__587710552$lambda$0$1$0(AppNavigator $navigator, Anime anime) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        $navigator.navigateToAnime(anime.getId());
        return Unit.INSTANCE;
    }

    private static final Unit lambda__587710552$lambda$0$2$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1124230513, startOffset = 7325, endOffset = 7629)
    @Composable
    private static final Unit lambda_1124230513$lambda$0(Scope $this$navigation, CalendarKey it, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter($this$navigation, "$this$navigation");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1124230513, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$1124230513.<anonymous> (AppNavigationGraph.kt:155)");
        }
        CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
        AppNavigator navigator = (AppNavigator) $composer.consume(this_$iv);
        ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner$iv == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        CalendarViewModel calendarViewModel = (CalendarViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CalendarViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, scope$iv, (Function0) null);
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = (v1) -> {
                return lambda_1124230513$lambda$0$0$0(r0, v1);
            };
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        Function1 function1 = (Function1) obj;
        boolean invalid$iv2 = $composer.changedInstance(navigator);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = () -> {
                return lambda_1124230513$lambda$0$1$0(r0);
            };
            function1 = function1;
            $composer.updateRememberedValue(value$iv2);
            obj2 = value$iv2;
        } else {
            obj2 = it$iv2;
        }
        CalendarScreen_desktopKt.CalendarScreen(function1, (Function0) obj2, null, calendarViewModel, $composer, CalendarViewModel.$stable << 9, 4);
        return Unit.INSTANCE;
    }

    private static final Unit lambda_1124230513$lambda$0$0$0(AppNavigator $navigator, Anime anime) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        $navigator.navigateToAnime(anime.getId());
        return Unit.INSTANCE;
    }

    private static final Unit lambda_1124230513$lambda$0$1$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1616155611, startOffset = 7660, endOffset = 7885)
    @Composable
    private static final Unit lambda__1616155611$lambda$0(Scope $this$navigation, DebugKey it, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$navigation, "$this$navigation");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1616155611, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-1616155611.<anonymous> (AppNavigationGraph.kt:164)");
        }
        CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
        AppNavigator navigator = (AppNavigator) $composer.consume(this_$iv);
        ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner$iv == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        DebugSyncViewModel debugSyncViewModel = (DebugSyncViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(DebugSyncViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, scope$iv, (Function0) null);
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = () -> {
                return lambda__1616155611$lambda$0$0$0(r0);
            };
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        DebugSyncScreenKt.DebugSyncScreen((Function0) obj, debugSyncViewModel, $composer, DebugSyncViewModel.$stable << 3, 0);
        return Unit.INSTANCE;
    }

    private static final Unit lambda__1616155611$lambda$0$0$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -81587883, startOffset = 7919, endOffset = 8379)
    @Composable
    private static final Unit lambda__81587883$lambda$0(Scope $this$navigation, EpisodesKey key, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter($this$navigation, "$this$navigation");
        Intrinsics.checkNotNullParameter(key, "key");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-81587883, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-81587883.<anonymous> (AppNavigationGraph.kt:172)");
        }
        CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
        AppNavigator navigator = (AppNavigator) $composer.consume(this_$iv);
        boolean invalid$iv = ((($changed & 112) ^ 48) > 32 && $composer.changedInstance(key)) || ($changed & 48) == 32;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = () -> {
                return lambda__81587883$lambda$0$0$0(r0);
            };
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        Function0 parameters$iv = (Function0) obj;
        ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner$iv == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        EpisodesViewModel episodesViewModel = (EpisodesViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(EpisodesViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, scope$iv, parameters$iv);
        boolean invalid$iv2 = $composer.changedInstance(navigator) | (((($changed & 112) ^ 48) > 32 && $composer.changedInstance(key)) || ($changed & 48) == 32);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = (v2) -> {
                return lambda__81587883$lambda$0$1$0(r0, r1, v2);
            };
            episodesViewModel = episodesViewModel;
            $composer.updateRememberedValue(value$iv2);
            obj2 = value$iv2;
        } else {
            obj2 = it$iv2;
        }
        Function1 function1 = (Function1) obj2;
        boolean invalid$iv3 = $composer.changedInstance(navigator);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
            EpisodesViewModel episodesViewModel2 = episodesViewModel;
            Object value$iv3 = () -> {
                return lambda__81587883$lambda$0$2$0(r0);
            };
            episodesViewModel = episodesViewModel2;
            function1 = function1;
            $composer.updateRememberedValue(value$iv3);
            obj3 = value$iv3;
        } else {
            obj3 = it$iv3;
        }
        EpisodesScreenKt.EpisodesScreen(episodesViewModel, function1, (Function0) obj3, $composer, EpisodesViewModel.$stable);
        return Unit.INSTANCE;
    }

    private static final ParametersHolder lambda__81587883$lambda$0$0$0(EpisodesKey $key) {
        return ParametersHolderKt.parametersOf(new Object[]{$key});
    }

    private static final Unit lambda__81587883$lambda$0$1$0(AppNavigator $navigator, EpisodesKey $key, Episode episode) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        $navigator.navigateTo(new LanguageSelectionKey($key.getAnimeId(), episode.getNumber()));
        return Unit.INSTANCE;
    }

    private static final Unit lambda__81587883$lambda$0$2$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -632403198, startOffset = 8422, endOffset = 9562)
    @Composable
    private static final Unit lambda__632403198$lambda$0(Scope $this$navigation, LanguageSelectionKey key, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Intrinsics.checkNotNullParameter($this$navigation, "$this$navigation");
        Intrinsics.checkNotNullParameter(key, "key");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-632403198, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-632403198.<anonymous> (AppNavigationGraph.kt:185)");
        }
        CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
        AppNavigator navigator = (AppNavigator) $composer.consume(this_$iv);
        boolean invalid$iv = ((($changed & 112) ^ 48) > 32 && $composer.changedInstance(key)) || ($changed & 48) == 32;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = () -> {
                return lambda__632403198$lambda$0$0$0(r0);
            };
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        Function0 parameters$iv = (Function0) obj;
        ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner$iv == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        LanguageSelectionViewModel viewModel = (LanguageSelectionViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(LanguageSelectionViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, scope$iv, parameters$iv);
        Object objRememberedValue = $composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer);
            $composer.updateRememberedValue(value$iv$iv);
            obj2 = value$iv$iv;
        } else {
            obj2 = objRememberedValue;
        }
        CoroutineScope coroutineScope = (CoroutineScope) obj2;
        LanguageSelectionViewModel languageSelectionViewModel = viewModel;
        boolean invalid$iv2 = $composer.changedInstance(coroutineScope) | $composer.changedInstance(navigator) | (((($changed & 112) ^ 48) > 32 && $composer.changedInstance(key)) || ($changed & 48) == 32) | $composer.changedInstance(viewModel);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = (v4) -> {
                return lambda__632403198$lambda$0$1$0(r0, r1, r2, r3, v4);
            };
            languageSelectionViewModel = languageSelectionViewModel;
            $composer.updateRememberedValue(value$iv2);
            obj3 = value$iv2;
        } else {
            obj3 = it$iv2;
        }
        Function1 function1 = (Function1) obj3;
        boolean invalid$iv3 = $composer.changedInstance(navigator);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
            LanguageSelectionViewModel languageSelectionViewModel2 = languageSelectionViewModel;
            Object value$iv3 = () -> {
                return lambda__632403198$lambda$0$2$0(r0);
            };
            languageSelectionViewModel = languageSelectionViewModel2;
            function1 = function1;
            $composer.updateRememberedValue(value$iv3);
            obj4 = value$iv3;
        } else {
            obj4 = it$iv3;
        }
        Function0 function0 = (Function0) obj4;
        boolean invalid$iv4 = $composer.changedInstance(navigator) | (((($changed & 112) ^ 48) > 32 && $composer.changedInstance(key)) || ($changed & 48) == 32);
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
            LanguageSelectionViewModel languageSelectionViewModel3 = languageSelectionViewModel;
            Object value$iv4 = () -> {
                return lambda__632403198$lambda$0$3$0(r0, r1);
            };
            languageSelectionViewModel = languageSelectionViewModel3;
            function1 = function1;
            function0 = function0;
            $composer.updateRememberedValue(value$iv4);
            obj5 = value$iv4;
        } else {
            obj5 = it$iv4;
        }
        Function0 function2 = (Function0) obj5;
        boolean invalid$iv5 = $composer.changedInstance(navigator);
        Object it$iv5 = $composer.rememberedValue();
        if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
            LanguageSelectionViewModel languageSelectionViewModel4 = languageSelectionViewModel;
            Object value$iv5 = () -> {
                return lambda__632403198$lambda$0$4$0(r0);
            };
            languageSelectionViewModel = languageSelectionViewModel4;
            function1 = function1;
            function0 = function0;
            function2 = function2;
            $composer.updateRememberedValue(value$iv5);
            obj6 = value$iv5;
        } else {
            obj6 = it$iv5;
        }
        LanguageSelectionScreen_desktopKt.LanguageSelectionScreen(languageSelectionViewModel, function1, function0, function2, (Function0) obj6, $composer, LanguageSelectionViewModel.$stable, 0);
        return Unit.INSTANCE;
    }

    private static final ParametersHolder lambda__632403198$lambda$0$0$0(LanguageSelectionKey $key) {
        return ParametersHolderKt.parametersOf(new Object[]{$key});
    }

    private static final Unit lambda__632403198$lambda$0$1$0(CoroutineScope $coroutineScope, AppNavigator $navigator, LanguageSelectionKey $key, LanguageSelectionViewModel $viewModel, AnimeLanguage language) {
        Intrinsics.checkNotNullParameter(language, "language");
        BuildersKt.launch$default($coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new ComposableSingletons$AppNavigationGraphKt$lambda$632403198$1$1$1$1($navigator, $key, language, $viewModel, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    private static final Unit lambda__632403198$lambda$0$2$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    private static final Unit lambda__632403198$lambda$0$3$0(AppNavigator $navigator, LanguageSelectionKey $key) {
        $navigator.navigateTo(new AnimeDetailKey($key.getAnimeId()));
        return Unit.INSTANCE;
    }

    private static final Unit lambda__632403198$lambda$0$4$0(AppNavigator $navigator) {
        $navigator.navigateTo(DownloadsKey.INSTANCE);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1335520470, startOffset = 9854, endOffset = 10439)
    @Composable
    private static final Unit lambda__1335520470$lambda$0(Scope $this$navigation, PlayerKey key, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter($this$navigation, "$this$navigation");
        Intrinsics.checkNotNullParameter(key, "key");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1335520470, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-1335520470.<anonymous> (AppNavigationGraph.kt:217)");
        }
        CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
        AppNavigator navigator = (AppNavigator) $composer.consume(this_$iv);
        AppNavigationGraphKt.PlayerResetSingletonsOnDispose(navigator, $composer, AppNavigator.$stable);
        boolean invalid$iv = ((($changed & 112) ^ 48) > 32 && $composer.changedInstance(key)) || ($changed & 48) == 32;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = () -> {
                return lambda__1335520470$lambda$0$0$0(r0);
            };
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        Function0 parameters$iv = (Function0) obj;
        ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner$iv == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        PlayerViewModel viewModel = (PlayerViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(PlayerViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, scope$iv, parameters$iv);
        PlayerKey playerKey = key;
        boolean invalid$iv2 = $composer.changedInstance(viewModel) | $composer.changedInstance(navigator);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = () -> {
                return lambda__1335520470$lambda$0$1$0(r0, r1);
            };
            viewModel = viewModel;
            playerKey = playerKey;
            $composer.updateRememberedValue(value$iv2);
            obj2 = value$iv2;
        } else {
            obj2 = it$iv2;
        }
        Function0 function0 = (Function0) obj2;
        boolean invalid$iv3 = $composer.changedInstance(navigator);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
            PlayerViewModel playerViewModel = viewModel;
            Object value$iv3 = (KFunction) new ComposableSingletons$AppNavigationGraphKt$lambda$1335520470$1$2$1(navigator);
            viewModel = playerViewModel;
            playerKey = playerKey;
            function0 = function0;
            $composer.updateRememberedValue(value$iv3);
            obj3 = value$iv3;
        } else {
            obj3 = it$iv3;
        }
        int i = PlayerViewModel.$stable;
        int i2 = PlayerKey.$stable;
        PlayerScreen_desktopKt.PlayerScreen(viewModel, playerKey, function0, (KFunction) obj3, $composer, i | (112 & $changed));
        return Unit.INSTANCE;
    }

    private static final ParametersHolder lambda__1335520470$lambda$0$0$0(PlayerKey $key) {
        return ParametersHolderKt.parametersOf(new Object[]{$key});
    }

    private static final Unit lambda__1335520470$lambda$0$1$0(PlayerViewModel $viewModel, AppNavigator $navigator) {
        $viewModel.cancelPendingAdOnExit();
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1819718836, startOffset = 10504, endOffset = 10947)
    @Composable
    private static final Unit lambda_1819718836$lambda$0(Scope $this$navigation, LoginKey it, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter($this$navigation, "$this$navigation");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1819718836, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$1819718836.<anonymous> (AppNavigationGraph.kt:234)");
        }
        CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
        AppNavigator navigator = (AppNavigator) $composer.consume(this_$iv);
        ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner$iv == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        AuthViewModel authViewModel = (AuthViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(AuthViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, scope$iv, (Function0) null);
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = () -> {
                return lambda_1819718836$lambda$0$0$0(r0);
            };
            authViewModel = authViewModel;
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        Function0 function0 = (Function0) obj;
        boolean invalid$iv2 = $composer.changedInstance(navigator);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            AuthViewModel authViewModel2 = authViewModel;
            Object value$iv2 = () -> {
                return lambda_1819718836$lambda$0$1$0(r0);
            };
            authViewModel = authViewModel2;
            function0 = function0;
            $composer.updateRememberedValue(value$iv2);
            obj2 = value$iv2;
        } else {
            obj2 = it$iv2;
        }
        Function0 function1 = (Function0) obj2;
        boolean invalid$iv3 = $composer.changedInstance(navigator);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
            AuthViewModel authViewModel3 = authViewModel;
            Object value$iv3 = () -> {
                return lambda_1819718836$lambda$0$2$0(r0);
            };
            authViewModel = authViewModel3;
            function0 = function0;
            function1 = function1;
            $composer.updateRememberedValue(value$iv3);
            obj3 = value$iv3;
        } else {
            obj3 = it$iv3;
        }
        Function0 function2 = (Function0) obj3;
        boolean invalid$iv4 = $composer.changedInstance(navigator);
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
            AuthViewModel authViewModel4 = authViewModel;
            Object value$iv4 = () -> {
                return lambda_1819718836$lambda$0$3$0(r0);
            };
            authViewModel = authViewModel4;
            function0 = function0;
            function1 = function1;
            function2 = function2;
            $composer.updateRememberedValue(value$iv4);
            obj4 = value$iv4;
        } else {
            obj4 = it$iv4;
        }
        PlatformAuthScreens_desktopKt.LoginScreen(authViewModel, function0, function1, function2, (Function0) obj4, $composer, AuthViewModel.$stable);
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

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -562845801, startOffset = 11015, endOffset = 11366)
    @Composable
    private static final Unit lambda__562845801$lambda$0(Scope $this$navigation, RegisterKey it, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter($this$navigation, "$this$navigation");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-562845801, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-562845801.<anonymous> (AppNavigationGraph.kt:245)");
        }
        CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
        AppNavigator navigator = (AppNavigator) $composer.consume(this_$iv);
        ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner$iv == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        AuthViewModel authViewModel = (AuthViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(AuthViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, scope$iv, (Function0) null);
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = () -> {
                return lambda__562845801$lambda$0$0$0(r0);
            };
            authViewModel = authViewModel;
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        Function0 function0 = (Function0) obj;
        boolean invalid$iv2 = $composer.changedInstance(navigator);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            AuthViewModel authViewModel2 = authViewModel;
            Object value$iv2 = () -> {
                return lambda__562845801$lambda$0$1$0(r0);
            };
            authViewModel = authViewModel2;
            function0 = function0;
            $composer.updateRememberedValue(value$iv2);
            obj2 = value$iv2;
        } else {
            obj2 = it$iv2;
        }
        Function0 function1 = (Function0) obj2;
        boolean invalid$iv3 = $composer.changedInstance(navigator);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
            AuthViewModel authViewModel3 = authViewModel;
            Object value$iv3 = () -> {
                return lambda__562845801$lambda$0$2$0(r0);
            };
            authViewModel = authViewModel3;
            function0 = function0;
            function1 = function1;
            $composer.updateRememberedValue(value$iv3);
            obj3 = value$iv3;
        } else {
            obj3 = it$iv3;
        }
        PlatformAuthScreens_desktopKt.RegisterScreen(authViewModel, function0, function1, (Function0) obj3, $composer, AuthViewModel.$stable);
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

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1732015837, startOffset = 11442, endOffset = 11669)
    @Composable
    private static final Unit lambda__1732015837$lambda$0(Scope $this$navigation, PasswordRecoveryKey it, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$navigation, "$this$navigation");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1732015837, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-1732015837.<anonymous> (AppNavigationGraph.kt:255)");
        }
        CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
        AppNavigator navigator = (AppNavigator) $composer.consume(this_$iv);
        ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner$iv == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        AuthViewModel authViewModel = (AuthViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(AuthViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, scope$iv, (Function0) null);
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = () -> {
                return lambda__1732015837$lambda$0$0$0(r0);
            };
            authViewModel = authViewModel;
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        PlatformAuthScreens_desktopKt.PasswordRecoveryScreen(authViewModel, (Function0) obj, $composer, AuthViewModel.$stable);
        return Unit.INSTANCE;
    }

    private static final Unit lambda__1732015837$lambda$0$0$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -335410929, startOffset = 11706, endOffset = 12074)
    @Composable
    private static final Unit lambda__335410929$lambda$0(Scope $this$navigation, ProfileListKey key, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter($this$navigation, "$this$navigation");
        Intrinsics.checkNotNullParameter(key, "key");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-335410929, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-335410929.<anonymous> (AppNavigationGraph.kt:263)");
        }
        CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
        AppNavigator navigator = (AppNavigator) $composer.consume(this_$iv);
        boolean invalid$iv = ((($changed & 112) ^ 48) > 32 && $composer.changedInstance(key)) || ($changed & 48) == 32;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = () -> {
                return lambda__335410929$lambda$0$0$0(r0);
            };
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        Function0 parameters$iv = (Function0) obj;
        ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner$iv == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        ProfileListViewModel profileListViewModel = (ProfileListViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ProfileListViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, scope$iv, parameters$iv);
        boolean invalid$iv2 = $composer.changedInstance(navigator);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = (KFunction) new ComposableSingletons$AppNavigationGraphKt$lambda$335410929$1$2$1(navigator);
            profileListViewModel = profileListViewModel;
            $composer.updateRememberedValue(value$iv2);
            obj2 = value$iv2;
        } else {
            obj2 = it$iv2;
        }
        Function1 function1 = (KFunction) obj2;
        boolean invalid$iv3 = $composer.changedInstance(navigator);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
            ProfileListViewModel profileListViewModel2 = profileListViewModel;
            Object value$iv3 = () -> {
                return lambda__335410929$lambda$0$2$0(r0);
            };
            profileListViewModel = profileListViewModel2;
            function1 = function1;
            $composer.updateRememberedValue(value$iv3);
            obj3 = value$iv3;
        } else {
            obj3 = it$iv3;
        }
        PlatformProfileListScreen_desktopKt.ProfileListScreen(profileListViewModel, function1, (Function0) obj3, $composer, ProfileListViewModel.$stable);
        return Unit.INSTANCE;
    }

    private static final ParametersHolder lambda__335410929$lambda$0$0$0(ProfileListKey $key) {
        return ParametersHolderKt.parametersOf(new Object[]{$key});
    }

    private static final Unit lambda__335410929$lambda$0$2$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1765078734, startOffset = 12109, endOffset = 12575)
    @Composable
    private static final Unit lambda__1765078734$lambda$0(Scope $this$navigation, DownloadsKey it, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter($this$navigation, "$this$navigation");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1765078734, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-1765078734.<anonymous> (AppNavigationGraph.kt:274)");
        }
        CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
        AppNavigator navigator = (AppNavigator) $composer.consume(this_$iv);
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        boolean invalid$iv$iv = $composer.changed((Object) null) | $composer.changed(scope$iv);
        Object it$iv$iv = $composer.rememberedValue();
        if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
            Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
            $composer.updateRememberedValue(value$iv$iv);
            obj = value$iv$iv;
        } else {
            obj = it$iv$iv;
        }
        SessionManager session = (SessionManager) obj;
        ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner$iv == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
        DownloadsViewModel downloadsViewModel = (DownloadsViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(DownloadsViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, KoinApplicationKt.currentKoinScope($composer, 0), (Function0) null);
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = () -> {
                return lambda__1765078734$lambda$0$0$0(r0);
            };
            $composer.updateRememberedValue(value$iv);
            obj2 = value$iv;
        } else {
            obj2 = it$iv;
        }
        Function0 function0 = (Function0) obj2;
        boolean invalid$iv2 = $composer.changedInstance(session) | $composer.changedInstance(navigator);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = (v2) -> {
                return lambda__1765078734$lambda$0$1$0(r0, r1, v2);
            };
            function0 = function0;
            $composer.updateRememberedValue(value$iv2);
            obj3 = value$iv2;
        } else {
            obj3 = it$iv2;
        }
        PlatformDownloadsScreen_desktopKt.DownloadsScreen(function0, (Function1) obj3, downloadsViewModel, $composer, DownloadsViewModel.$stable << 6, 0);
        return Unit.INSTANCE;
    }

    private static final Unit lambda__1765078734$lambda$0$0$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    private static final Unit lambda__1765078734$lambda$0$1$0(SessionManager $session, AppNavigator $navigator, DownloadedEpisode episode) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        PlayerKey it = DownloadedPlaybackKt.downloadedPlaybackDestination(episode, $session.isPremium());
        if (it != null) {
            $navigator.navigateTo(it);
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -668883309, startOffset = 12609, endOffset = 12930)
    @Composable
    private static final Unit lambda__668883309$lambda$0(Scope $this$navigation, SettingsKey it, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$navigation, "$this$navigation");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-668883309, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-668883309.<anonymous> (AppNavigationGraph.kt:286)");
        }
        CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
        AppNavigator navigator = (AppNavigator) $composer.consume(this_$iv);
        ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner$iv == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        SettingsViewModel settingsViewModel = (SettingsViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(SettingsViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, scope$iv, (Function0) null);
        boolean z = Dimens_desktopKt.currentAdaptivePlatform($composer, 0) != AdaptivePlatform.DESKTOP;
        boolean invalid$iv = $composer.changedInstance(navigator);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = () -> {
                return lambda__668883309$lambda$0$0$0(r0);
            };
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        PlatformSettingsScreen_desktopKt.SettingsScreen((Function0) obj, settingsViewModel, z, $composer, SettingsViewModel.$stable << 3, 0);
        return Unit.INSTANCE;
    }

    private static final Unit lambda__668883309$lambda$0$0$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -701510334, startOffset = 12968, endOffset = 13407)
    @Composable
    private static final Unit lambda__701510334$lambda$0(Scope $this$navigation, GenreResultsKey key, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter($this$navigation, "$this$navigation");
        Intrinsics.checkNotNullParameter(key, "key");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-701510334, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$-701510334.<anonymous> (AppNavigationGraph.kt:295)");
        }
        CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
        AppNavigator navigator = (AppNavigator) $composer.consume(this_$iv);
        String key$iv = "genres_" + key.getGenreSlug();
        boolean invalid$iv = ((($changed & 112) ^ 48) > 32 && $composer.changedInstance(key)) || ($changed & 48) == 32;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = () -> {
                return lambda__701510334$lambda$0$0$0(r0);
            };
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        Function0 parameters$iv = (Function0) obj;
        ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner$iv == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        GenresViewModel genresViewModel = (GenresViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(GenresViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv, (Qualifier) null, scope$iv, parameters$iv);
        boolean invalid$iv2 = $composer.changedInstance(navigator);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = (v1) -> {
                return lambda__701510334$lambda$0$1$0(r0, v1);
            };
            genresViewModel = genresViewModel;
            $composer.updateRememberedValue(value$iv2);
            obj2 = value$iv2;
        } else {
            obj2 = it$iv2;
        }
        Function1 function1 = (Function1) obj2;
        boolean invalid$iv3 = $composer.changedInstance(navigator);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
            GenresViewModel genresViewModel2 = genresViewModel;
            Object value$iv3 = () -> {
                return lambda__701510334$lambda$0$2$0(r0);
            };
            genresViewModel = genresViewModel2;
            function1 = function1;
            $composer.updateRememberedValue(value$iv3);
            obj3 = value$iv3;
        } else {
            obj3 = it$iv3;
        }
        DesktopGenreResultsScreenKt.GenreResultsScreen(genresViewModel, function1, (Function0) obj3, null, $composer, GenresViewModel.$stable, 8);
        return Unit.INSTANCE;
    }

    private static final ParametersHolder lambda__701510334$lambda$0$0$0(GenreResultsKey $key) {
        return ParametersHolderKt.parametersOf(new Object[]{$key});
    }

    private static final Unit lambda__701510334$lambda$0$1$0(AppNavigator $navigator, Anime anime) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        $navigator.navigateToAnime(anime.getId());
        return Unit.INSTANCE;
    }

    private static final Unit lambda__701510334$lambda$0$2$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    private static final String lambda_1296928113$lambda$0$1(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final Unit lambda_1296928113$lambda$0$4$0(ChristmasGiftGate $giftGate, PointsViewModel $pointsViewModel, AdManager $adManager, MutableState $pointsAdToken$delegate) {
        if (!$giftGate.isActive()) {
            $pointsViewModel.requestAd(() -> {
                return lambda_1296928113$lambda$0$4$0$0(r1, r2, r3, r4);
            });
        }
        return Unit.INSTANCE;
    }

    private static final Unit lambda_1296928113$lambda$0$4$0$0(PointsViewModel $pointsViewModel, AdManager $adManager, MutableState $pointsAdToken$delegate, ChristmasGiftGate $giftGate) {
        $pointsAdToken$delegate.setValue(AdManager.loadAd(AdPlacement.POINTS, ComposableSingletons$AppNavigationGraphKt::lambda_1296928113$lambda$0$4$0$0$0, () -> {
            return lambda_1296928113$lambda$0$4$0$0$1(r3);
        }, () -> {
            return lambda_1296928113$lambda$0$4$0$0$2(r4, r5);
        }, (v2) -> {
            return lambda_1296928113$lambda$0$4$0$0$3(r5, r6, v2);
        }, (KFunction) new ComposableSingletons$AppNavigationGraphKt$lambda$1296928113$1$onWatchAd$1$1$1$1($pointsViewModel), () -> {
            return lambda_1296928113$lambda$0$4$0$0$4(r7);
        }));
        return Unit.INSTANCE;
    }

    private static final boolean lambda_1296928113$lambda$0$4$0$0$4(ChristmasGiftGate $giftGate) {
        return !$giftGate.isActive();
    }

    private static final Unit lambda_1296928113$lambda$0$4$0$0$0() {
        return Unit.INSTANCE;
    }

    private static final Unit lambda_1296928113$lambda$0$4$0$0$1(PointsViewModel $pointsViewModel) {
        $pointsViewModel.onAdRewarded();
        return Unit.INSTANCE;
    }

    private static final Unit lambda_1296928113$lambda$0$4$0$0$2(PointsViewModel $pointsViewModel, MutableState $pointsAdToken$delegate) {
        $pointsAdToken$delegate.setValue(null);
        $pointsViewModel.onAdDismissed();
        return Unit.INSTANCE;
    }

    private static final Unit lambda_1296928113$lambda$0$4$0$0$3(PointsViewModel $pointsViewModel, MutableState $pointsAdToken$delegate, AdFailure failure) {
        Intrinsics.checkNotNullParameter(failure, "failure");
        $pointsAdToken$delegate.setValue(null);
        if (failure == AdFailure.SKIPPED) {
            $pointsViewModel.onAdDismissed();
        } else {
            $pointsViewModel.onAdFailed();
        }
        return Unit.INSTANCE;
    }

    private static final Unit lambda_1296928113$lambda$0$5$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    private static final DisposableEffectResult lambda_1296928113$lambda$0$3$0(final PointsViewModel $pointsViewModel, final MutableState $pointsAdToken$delegate, final AdManager $adManager, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt$lambda_1296928113$lambda$0$3$0$$inlined$onDispose$1
            public final void dispose() {
                if (ComposableSingletons$AppNavigationGraphKt.access$lambda_1296928113$lambda$0$1($pointsAdToken$delegate) != null) {
                    AdManager adManager = $adManager;
                }
                $pointsAdToken$delegate.setValue(null);
                $pointsViewModel.onAdDismissed();
            }
        };
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1296928113, startOffset = 13445, endOffset = 15437)
    @Composable
    private static final Unit lambda_1296928113$lambda$0(Scope $this$navigation, KawaiiPointsKey it, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Function0 function0;
        Object obj5;
        Object obj6;
        Intrinsics.checkNotNullParameter($this$navigation, "$this$navigation");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1296928113, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt.lambda$1296928113.<anonymous> (AppNavigationGraph.kt:307)");
        }
        CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
        AppNavigator navigator = (AppNavigator) $composer.consume(this_$iv);
        ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, LocalViewModelStoreOwner.$stable);
        if (viewModelStoreOwner$iv == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
        PointsViewModel pointsViewModel = (PointsViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(PointsViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, KoinApplicationKt.currentKoinScope($composer, 0), (Function0) null);
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        boolean invalid$iv$iv = $composer.changed((Object) null) | $composer.changed(scope$iv);
        Object it$iv$iv = $composer.rememberedValue();
        if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
            Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(ChristmasGiftGate.class), (Qualifier) null, (Function0) null, 4, (Object) null);
            $composer.updateRememberedValue(value$iv$iv);
            obj = value$iv$iv;
        } else {
            obj = it$iv$iv;
        }
        ChristmasGiftGate giftGate = (ChristmasGiftGate) obj;
        Scope scope$iv2 = KoinApplicationKt.currentKoinScope($composer, 0);
        boolean invalid$iv$iv2 = $composer.changed((Object) null) | $composer.changed(scope$iv2);
        Object it$iv$iv2 = $composer.rememberedValue();
        if (invalid$iv$iv2 || it$iv$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv$iv2 = Scope.get$default(scope$iv2, Reflection.getOrCreateKotlinClass(AdManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
            $composer.updateRememberedValue(value$iv$iv2);
            obj2 = value$iv$iv2;
        } else {
            obj2 = it$iv$iv2;
        }
        AdManager adManager = (AdManager) obj2;
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
            $composer.updateRememberedValue(value$iv);
            obj3 = value$iv;
        } else {
            obj3 = it$iv;
        }
        MutableState pointsAdToken$delegate = (MutableState) obj3;
        Object it$iv2 = adManager;
        PointsViewModel pointsViewModel2 = pointsViewModel;
        boolean invalid$iv = $composer.changedInstance(adManager) | $composer.changedInstance(pointsViewModel);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
            Object value$iv2 = (v3) -> {
                return lambda_1296928113$lambda$0$3$0(r0, r1, r2, v3);
            };
            it$iv2 = it$iv2;
            pointsViewModel2 = pointsViewModel2;
            $composer.updateRememberedValue(value$iv2);
            obj4 = value$iv2;
        } else {
            obj4 = it$iv3;
        }
        EffectsKt.DisposableEffect(it$iv2, pointsViewModel2, (Function1) obj4, $composer, AdManager.$stable | (PointsViewModel.$stable << 3));
        $composer.startReplaceGroup(-739728413);
        $composer.endReplaceGroup();
        if (0 != 0) {
            $composer.startReplaceGroup(-739662936);
            boolean invalid$iv2 = $composer.changedInstance(giftGate) | $composer.changedInstance(pointsViewModel) | $composer.changedInstance(adManager);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv3 = () -> {
                    return lambda_1296928113$lambda$0$4$0(r0, r1, r2, r3);
                };
                $composer.updateRememberedValue(value$iv3);
                obj6 = value$iv3;
            } else {
                obj6 = it$iv4;
            }
            $composer.endReplaceGroup();
            function0 = (Function0) obj6;
        } else {
            $composer.startReplaceGroup(-738632403);
            $composer.endReplaceGroup();
            function0 = null;
        }
        Function0 onWatchAd = function0;
        PointsViewModel pointsViewModel3 = pointsViewModel;
        boolean invalid$iv3 = $composer.changedInstance(navigator);
        Object it$iv5 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
            Object value$iv4 = () -> {
                return lambda_1296928113$lambda$0$5$0(r0);
            };
            pointsViewModel3 = pointsViewModel3;
            $composer.updateRememberedValue(value$iv4);
            obj5 = value$iv4;
        } else {
            obj5 = it$iv5;
        }
        PlatformKawaiiPointsScreen_desktopKt.KawaiiPointsScreen(pointsViewModel3, (Function0) obj5, onWatchAd, $composer, PointsViewModel.$stable, 0);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ String access$lambda_1296928113$lambda$0$1(MutableState $pointsAdToken$delegate) {
        return (String) ((State) $pointsAdToken$delegate).getValue();
    }
}
