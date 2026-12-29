/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.lifecycle.compose.FlowExtKt
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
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
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import com.darkdeveloper.kawaiianimes.domain.model.GenreKt;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowserKt;
import com.darkdeveloper.kawaiianimes.ui.browse.BrowseSpec;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreHeroKt;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreHeroStats;
import com.darkdeveloper.kawaiianimes.ui.genres.GenresUiState;
import com.darkdeveloper.kawaiianimes.ui.genres.GenresViewModel;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001aS\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u00a2\u0006\u0002\u0010\u0010\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015\u00b2\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u0084\u0002"}, d2={"GenreSpec", "Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowseSpec;", "FallbackColors", "Lkotlin/Pair;", "Landroidx/compose/ui/graphics/Color;", "GenreResultsScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel;", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresUiState;"})
@SourceDebugExtension(value={"SMAP\nDesktopGenreResultsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopGenreResultsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenreResultsScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,52:1\n1047#2,3:53\n1050#2,3:58\n1047#2,6:61\n296#3,2:56\n85#4:67\n1#5:68\n*S KotlinDebug\n*F\n+ 1 DesktopGenreResultsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenreResultsScreenKt\n*L\n29#1:53,3\n29#1:58,3\n30#1:61,6\n29#1:56,2\n28#1:67\n*E\n"})
public final class DesktopGenreResultsScreenKt {
    private static final BrowseSpec GenreSpec = new BrowseSpec("Todav\u00eda no hay animes en este g\u00e9nero", "Ning\u00fan anime coincide con tu b\u00fasqueda", null, false, 12);
    private static final Pair<Color, Color> FallbackColors = TuplesKt.to((Object)Color.box-impl((long)ColorKt.Color((long)4280953398L)), (Object)Color.box-impl((long)ColorKt.Color((long)4279637533L)));

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1114024428, startOffset=797, endOffset=1821)
    public static final void GenreResultsScreen(GenresViewModel viewModel, Function1<? super Anime, Unit> onAnimeClick, Function0<Unit> onBack, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block22: {
            int n2;
            int n3;
            block21: {
                block20: {
                    Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
                    Intrinsics.checkNotNullParameter(onAnimeClick, (String)"onAnimeClick");
                    Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
                    $composer = $composer.startRestartGroup(-1114024428);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changedInstance(onAnimeClick) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changedInstance(onBack) ? 256 : 128;
                    }
                    if ((n & 8) == 0) break block20;
                    n3 = $dirty;
                    n2 = 3072;
                    break block21;
                }
                if (($changed & 0xC00) != 0) break block22;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 2048 : 1024;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            Genre genre;
            Object object2;
            void $this$cache$iv2;
            if ((n & 8) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1114024428, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.GenreResultsScreen (DesktopGenreResultsScreen.kt:26)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            String string2 = viewModel.getGenreSlug();
            Object object3 = $composer;
            boolean invalid$iv22 = $composer.changed((Object)string2);
            Iterator it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
                Object v2;
                block19: {
                    it$iv = GenreKt.getGeneros();
                    it$iv = it$iv.iterator();
                    while (it$iv.hasNext()) {
                        Object element$iv = it$iv.next();
                        object2 = (Genre)element$iv;
                        if (!Intrinsics.areEqual((Object)((Genre)object2).getSlug(), (Object)viewModel.getGenreSlug())) continue;
                        v2 = element$iv;
                        break block19;
                    }
                    v2 = null;
                }
                value$iv = v2;
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                genre = value$iv;
            } else {
                genre = value$iv;
            }
            object2 = genre;
            Genre genre2 = object2;
            object2 = DesktopGenreResultsScreenKt.GenreResultsScreen$lambda$0((State<GenresUiState>)state$delegate).getAnimes();
            Composer invalid$iv22 = $composer;
            boolean invalid$iv = $composer.changed(object2);
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                GenreHeroStats value$iv = GenreHeroStats.Companion.compute$default$27ec9ea8(GenreHeroStats.Companion, DesktopGenreResultsScreenKt.GenreResultsScreen$lambda$0((State<GenresUiState>)state$delegate).getAnimes(), 0, 2);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv2;
            }
            object3 = (GenreHeroStats)object;
            GenreHeroStats stats = object3;
            object2 = DesktopGenreResultsScreenKt.GenreResultsScreen$lambda$0((State<GenresUiState>)state$delegate).getAnimes();
            boolean bl = DesktopGenreResultsScreenKt.GenreResultsScreen$lambda$0((State<GenresUiState>)state$delegate).isLoading();
            BrowseSpec browseSpec = GenreSpec;
            AnimeBrowserKt.AnimeBrowser(object2, bl, browseSpec, onAnimeClick, onBack, (Function4<? super Boolean, ? super Integer, ? super Composer, ? super Integer, Unit>)((Function4)ComposableLambdaKt.rememberComposableLambda((int)1151321477, (boolean)true, (arg_0, arg_1, arg_2, arg_3) -> DesktopGenreResultsScreenKt.GenreResultsScreen$lambda$3(viewModel, stats, genre2, onBack, state$delegate, arg_0, arg_1, arg_2, arg_3), (Composer)$composer, (int)54)), modifier, null, null, $composer, 0x30000 | 0x1C00 & $dirty << 6 | 0xE000 & $dirty << 6 | 0x380000 & $dirty << 9, 384);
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
            GenresViewModel genresViewModel;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopGenreResultsScreenKt.GenreResultsScreen$lambda$4(genresViewModel, (Function1)var1_1, (Function0)var2_2, (Modifier)var3_3, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final GenresUiState GenreResultsScreen$lambda$0(State<GenresUiState> $state$delegate) {
        State<GenresUiState> state2 = $state$delegate;
        return (GenresUiState)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1151321477, startOffset=1414, endOffset=1812)
    private static final Unit GenreResultsScreen$lambda$3(GenresViewModel $viewModel, GenreHeroStats $stats, Genre $genre, Function0 $onBack, State $state$delegate, boolean collapsed, int visibleCount, Composer $composer, int $changed) {
        block11: {
            block8: {
                void var3_3;
                Object object;
                boolean bl;
                int n;
                void v1;
                String string2;
                int $dirty;
                block10: {
                    block9: {
                        GenresViewModel genresViewModel;
                        GenresViewModel it;
                        void var2_2;
                        String string3;
                        $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer.changed(collapsed) ? 4 : 2;
                        }
                        if (($changed & 0x30) == 0) {
                            $dirty |= $composer.changed(visibleCount) ? 32 : 16;
                        }
                        if (!$composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) break block8;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart((int)1151321477, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.GenreResultsScreen.<anonymous> (DesktopGenreResultsScreen.kt:39)");
                        }
                        string2 = $viewModel.getGenreName();
                        v1 = string3;
                        n = visibleCount;
                        bl = DesktopGenreResultsScreenKt.GenreResultsScreen$lambda$0((State<GenresUiState>)$state$delegate).isLoading();
                        object = var2_2;
                        if (object == null) break block9;
                        $viewModel = object;
                        boolean bl2 = bl;
                        int n2 = n;
                        var2_2 = v1;
                        string3 = string2;
                        genresViewModel = TuplesKt.to((Object)Color.box-impl((long)((Genre)((Object)it)).getColorStart-0d7_KjU()), (Object)Color.box-impl((long)((Genre)((Object)genresViewModel)).getColorEnd-0d7_KjU()));
                        string2 = string3;
                        v1 = var2_2;
                        n = n2;
                        bl = bl2;
                        object = genresViewModel;
                        if (object != null) break block10;
                    }
                    object = FallbackColors;
                }
                GenreHeroKt.GenreHero(string2, (GenreHeroStats)v1, n, bl, object, collapsed, (Function0<Unit>)var3_3, null, $composer, GenreHeroStats.$stable << 3 | 0x380 & $dirty << 3 | 0x70000 & $dirty << 15, 128);
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block11;
            }
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GenreResultsScreen$lambda$4(GenresViewModel $viewModel, Function1 $onAnimeClick, Function0 $onBack, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopGenreResultsScreenKt.GenreResultsScreen($viewModel, (Function1<? super Anime, Unit>)var1_1, (Function0<Unit>)var2_2, (Modifier)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

