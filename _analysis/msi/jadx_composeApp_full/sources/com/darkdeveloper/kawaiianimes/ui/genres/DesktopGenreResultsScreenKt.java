package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import com.darkdeveloper.kawaiianimes.domain.model.GenreKt;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowserKt;
import com.darkdeveloper.kawaiianimes.ui.browse.BrowseSpec;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DesktopGenreResultsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/DesktopGenreResultsScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001aS\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014¢\u0006\u0002\u0010\u0010\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u0084\u0002"}, d2 = {"GenreSpec", "Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowseSpec;", "FallbackColors", "Lkotlin/Pair;", "Landroidx/compose/ui/graphics/Color;", "GenreResultsScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel;", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresUiState;"})
@SourceDebugExtension({"SMAP\nDesktopGenreResultsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopGenreResultsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenreResultsScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,52:1\n1047#2,3:53\n1050#2,3:58\n1047#2,6:61\n296#3,2:56\n85#4:67\n1#5:68\n*S KotlinDebug\n*F\n+ 1 DesktopGenreResultsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenreResultsScreenKt\n*L\n29#1:53,3\n29#1:58,3\n30#1:61,6\n29#1:56,2\n28#1:67\n*E\n"})
public final class DesktopGenreResultsScreenKt {
    private static final BrowseSpec GenreSpec = new BrowseSpec("Todavía no hay animes en este género", "Ningún anime coincide con tu búsqueda", null, false, 12);
    private static final Pair<Color, Color> FallbackColors = TuplesKt.to(Color.box-impl(ColorKt.Color(4280953398L)), Color.box-impl(ColorKt.Color(4279637533L)));

    private static final Unit GenreResultsScreen$lambda$4(GenresViewModel $viewModel, Function1 $onAnimeClick, Function0 $onBack, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        GenreResultsScreen($viewModel, $onAnimeClick, $onBack, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:52:0x0141  */
    /* JADX WARN: Code duplicated, block: B:55:0x015b  */
    /* JADX WARN: Code duplicated, block: B:65:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:70:0x0268  */
    /* JADX WARN: Code duplicated, block: B:73:0x027a  */
    /* JADX WARN: Code duplicated, block: B:76:0x028e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[LOOP:0: B:53:0x0151->B:79:?, LOOP_END, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1114024428, startOffset = 797, endOffset = 1821)
    @Composable
    public static final void GenreResultsScreen(GenresViewModel viewModel, Function1<? super Anime, Unit> function1, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        State state$delegate;
        boolean invalid$iv;
        Iterator<T> it;
        Object obj;
        Object obj2;
        Object element$iv;
        boolean invalid$iv2;
        Object obj3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function1, "onAnimeClick");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-1114024428);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 2048 : 1024;
            }
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1114024428, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenreResultsScreen (DesktopGenreResultsScreen.kt:26)");
                }
                state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
                invalid$iv = $composer2.changed(viewModel.getGenreSlug());
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    it = GenreKt.getGeneros().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        element$iv = it.next();
                        if (Intrinsics.areEqual(((Genre) element$iv).getSlug(), viewModel.getGenreSlug())) {
                            obj = element$iv;
                            break;
                        }
                    }
                    Object value$iv = (Genre) obj;
                    $composer2.updateRememberedValue(value$iv);
                    obj2 = value$iv;
                } else {
                    obj2 = it$iv;
                }
                Genre genre = (Genre) obj2;
                invalid$iv2 = $composer2.changed(GenreResultsScreen$lambda$0(state$delegate).getAnimes());
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = GenreHeroStats.Companion.compute$default$27ec9ea8(GenreHeroStats.INSTANCE, GenreResultsScreen$lambda$0(state$delegate).getAnimes(), 0, 2);
                    $composer2.updateRememberedValue(value$iv2);
                    obj3 = value$iv2;
                } else {
                    obj3 = it$iv2;
                }
                GenreHeroStats stats = (GenreHeroStats) obj3;
                int i4 = BrowseSpec.$stable;
                AnimeBrowserKt.AnimeBrowser(GenreResultsScreen$lambda$0(state$delegate).getAnimes(), GenreResultsScreen$lambda$0(state$delegate).isLoading(), GenreSpec, function1, function0, ComposableLambdaKt.rememberComposableLambda(1151321477, true, (v5, v6, v7, v8) -> {
                    return GenreResultsScreen$lambda$3(r7, r8, r9, r10, r11, v5, v6, v7, v8);
                }, $composer2, 54), modifier, null, null, $composer2, 196608 | (7168 & ($dirty << 6)) | (57344 & ($dirty << 6)) | (3670016 & ($dirty << 9)), 384);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return GenreResultsScreen$lambda$4(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if (($dirty & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 8) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1114024428, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenreResultsScreen (DesktopGenreResultsScreen.kt:26)");
            }
            state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            invalid$iv = $composer2.changed(viewModel.getGenreSlug());
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv) {
                it = GenreKt.getGeneros().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    element$iv = it.next();
                    if (Intrinsics.areEqual(((Genre) element$iv).getSlug(), viewModel.getGenreSlug())) {
                        obj = element$iv;
                        break;
                    }
                }
                Object value$iv3 = (Genre) obj;
                $composer2.updateRememberedValue(value$iv3);
                obj2 = value$iv3;
            } else {
                it = GenreKt.getGeneros().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    element$iv = it.next();
                    if (Intrinsics.areEqual(((Genre) element$iv).getSlug(), viewModel.getGenreSlug())) {
                        obj = element$iv;
                        break;
                    }
                }
                Object value$iv4 = (Genre) obj;
                $composer2.updateRememberedValue(value$iv4);
                obj2 = value$iv4;
            }
            Genre genre2 = (Genre) obj2;
            invalid$iv2 = $composer2.changed(GenreResultsScreen$lambda$0(state$delegate).getAnimes());
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Object value$iv5 = GenreHeroStats.Companion.compute$default$27ec9ea8(GenreHeroStats.INSTANCE, GenreResultsScreen$lambda$0(state$delegate).getAnimes(), 0, 2);
                $composer2.updateRememberedValue(value$iv5);
                obj3 = value$iv5;
            } else {
                Object value$iv6 = GenreHeroStats.Companion.compute$default$27ec9ea8(GenreHeroStats.INSTANCE, GenreResultsScreen$lambda$0(state$delegate).getAnimes(), 0, 2);
                $composer2.updateRememberedValue(value$iv6);
                obj3 = value$iv6;
            }
            GenreHeroStats stats2 = (GenreHeroStats) obj3;
            int i5 = BrowseSpec.$stable;
            AnimeBrowserKt.AnimeBrowser(GenreResultsScreen$lambda$0(state$delegate).getAnimes(), GenreResultsScreen$lambda$0(state$delegate).isLoading(), GenreSpec, function1, function0, ComposableLambdaKt.rememberComposableLambda(1151321477, true, (v5, v6, v7, v8) -> {
                return GenreResultsScreen$lambda$3(r7, r8, r9, r10, r11, v5, v6, v7, v8);
            }, $composer2, 54), modifier, null, null, $composer2, 196608 | (7168 & ($dirty << 6)) | (57344 & ($dirty << 6)) | (3670016 & ($dirty << 9)), 384);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return GenreResultsScreen$lambda$4(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    private static final GenresUiState GenreResultsScreen$lambda$0(State<GenresUiState> state) {
        return (GenresUiState) state.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00aa A[PHI: r0 r1 r2 r3
  0x00aa: PHI (r0v12 java.lang.String) = (r0v11 java.lang.String), (r0v19 java.lang.String) binds: [B:26:0x0082, B:28:0x00a6] A[DONT_GENERATE, DONT_INLINE]
  0x00aa: PHI (r1v7 com.darkdeveloper.kawaiianimes.ui.genres.GenreHeroStats) = 
  (r1v6 com.darkdeveloper.kawaiianimes.ui.genres.GenreHeroStats)
  (r1v12 com.darkdeveloper.kawaiianimes.ui.genres.GenreHeroStats)
 binds: [B:26:0x0082, B:28:0x00a6] A[DONT_GENERATE, DONT_INLINE]
  0x00aa: PHI (r2v5 int) = (r2v4 int), (r2v7 int) binds: [B:26:0x0082, B:28:0x00a6] A[DONT_GENERATE, DONT_INLINE]
  0x00aa: PHI (r3v4 boolean) = (r3v3 boolean), (r3v6 boolean) binds: [B:26:0x0082, B:28:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1151321477, startOffset = 1414, endOffset = 1812)
    @Composable
    private static final Unit GenreResultsScreen$lambda$3(GenresViewModel $viewModel, GenreHeroStats $stats, Genre $genre, Function0 $onBack, State $state$delegate, boolean collapsed, int visibleCount, Composer $composer, int $changed) {
        Pair<Color, Color> pair;
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(collapsed) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer.changed(visibleCount) ? 32 : 16;
        }
        if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1151321477, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenreResultsScreen.<anonymous> (DesktopGenreResultsScreen.kt:39)");
            }
            String genreName = $viewModel.getGenreName();
            GenreHeroStats genreHeroStats = $stats;
            int i = visibleCount;
            boolean zIsLoading = GenreResultsScreen$lambda$0($state$delegate).isLoading();
            if ($genre != null) {
                genreName = genreName;
                genreHeroStats = genreHeroStats;
                i = i;
                zIsLoading = zIsLoading;
                pair = TuplesKt.to(Color.box-impl($genre.m573getColorStart0d7_KjU()), Color.box-impl($genre.m574getColorEnd0d7_KjU()));
                if (pair == null) {
                    pair = FallbackColors;
                }
            } else {
                pair = FallbackColors;
            }
            GenreHeroKt.GenreHero(genreName, genreHeroStats, i, zIsLoading, pair, collapsed, $onBack, null, $composer, (GenreHeroStats.$stable << 3) | (896 & ($dirty << 3)) | (458752 & ($dirty << 15)), 128);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
