/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt
 *  androidx.compose.material3.AppBarKt
 *  androidx.compose.material3.IconButtonKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.material3.TopAppBarColors
 *  androidx.compose.material3.TopAppBarDefaults
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.lifecycle.compose.FlowExtKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarDefaults;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.ListGenericWithFiltersKt;
import com.darkdeveloper.kawaiianimes.ui.components.UiStateContentKt;
import com.darkdeveloper.kawaiianimes.ui.genres.ComposableSingletons$GenreResultsScreenKt;
import com.darkdeveloper.kawaiianimes.ui.genres.GenresUiState;
import com.darkdeveloper.kawaiianimes.ui.genres.GenresViewModel;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001aS\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\u0010\u00b2\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u0084\u0002"}, d2={"SharedGenreResultsScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel;", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresUiState;"})
@SourceDebugExtension(value={"SMAP\nGenreResultsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenreResultsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreResultsScreenKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,107:1\n70#2:108\n67#2,9:109\n77#2:209\n81#3,6:118\n88#3,6:133\n81#3,6:150\n88#3,6:165\n96#3:204\n96#3:208\n402#4,9:124\n411#4:139\n402#4,9:156\n411#4:171\n412#4,2:202\n412#4,2:206\n87#5:140\n84#5,9:141\n94#5:205\n1047#6,6:172\n1047#6,6:178\n1047#6,6:184\n1047#6,6:190\n1047#6,6:196\n85#7:210\n*S KotlinDebug\n*F\n+ 1 GenreResultsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreResultsScreenKt\n*L\n54#1:108\n54#1:109,9\n54#1:209\n54#1:118,6\n54#1:133,6\n59#1:150,6\n59#1:165,6\n59#1:204\n54#1:208\n54#1:124,9\n54#1:139\n59#1:156,9\n59#1:171\n59#1:202,2\n54#1:206,2\n59#1:140\n59#1:141,9\n59#1:205\n91#1:172,6\n92#1:178,6\n93#1:184,6\n94#1:190,6\n95#1:196,6\n52#1:210\n*E\n"})
public final class GenreResultsScreenKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1743064667, startOffset=1925, endOffset=3971)
    private static void SharedGenreResultsScreen(GenresViewModel viewModel, Function1<? super Anime, Unit> onAnimeClick, Function0<Unit> onBack, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block33: {
            int n2;
            int n3;
            block32: {
                block31: {
                    Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
                    Intrinsics.checkNotNullParameter(onAnimeClick, (String)"onAnimeClick");
                    Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
                    $composer = $composer.startRestartGroup(-1743064667);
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
                    if ((n & 8) == 0) break block31;
                    n3 = $dirty;
                    n2 = 3072;
                    break block32;
                }
                if (($changed & 0xC00) != 0) break block33;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 2048 : 1024;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer3;
            Modifier measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            if ((n & 8) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1743064667, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.SharedGenreResultsScreen (GenreResultsScreen.kt:50)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            Modifier modifier2 = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getBackground-0d7_KjU(), null, (int)2, null);
            Composer $composer$iv = $composer;
            Alignment alignment = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = WindowInsetsPadding_skikoKt.systemBarsPadding((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null));
            $composer$iv2 = $composer3;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)0);
            Composer $composer$iv$iv2 = $composer$iv2;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            AppBarKt.TopAppBar-gNPyAyM((Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-338972947, (boolean)true, (arg_0, arg_1) -> GenreResultsScreenKt.SharedGenreResultsScreen$lambda$1$0$0(viewModel, arg_0, arg_1), (Composer)$composer2, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)227560687, (boolean)true, (arg_0, arg_1) -> GenreResultsScreenKt.SharedGenreResultsScreen$lambda$1$0$1(onBack, arg_0, arg_1), (Composer)$composer2, (int)54)), null, (float)0.0f, null, (TopAppBarColors)TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, (Composer)$composer2, 1572870, 62), null, null, (Composer)$composer2, (int)390, (int)442);
            if (GenreResultsScreenKt.SharedGenreResultsScreen$lambda$0((State<GenresUiState>)state$delegate).isLoading()) {
                $composer2.startReplaceGroup(1956560260);
                UiStateContentKt.LoadingStateContent(null, null, (Composer)$composer2, 0, 3);
                $composer2.endReplaceGroup();
            } else {
                Function1 function1;
                Function1 function12;
                Function1 function13;
                Function1 function14;
                Function1 function15;
                Function1 function16;
                Function1 value$iv;
                $composer2.startReplaceGroup(1956638008);
                List<Anime> list = GenreResultsScreenKt.SharedGenreResultsScreen$lambda$0((State<GenresUiState>)state$delegate).getAnimes();
                Function1 $this$cache$iv = $composer2;
                List<Anime> it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    list = it$iv = list;
                    value$iv = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$2$0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    function16 = value$iv;
                } else {
                    function16 = value$iv;
                }
                Function1 function17 = $this$cache$iv = (Function1)function16;
                $this$cache$iv = $composer2;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Function1 function18 = function17;
                    it$iv = list;
                    function0 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$3$0;
                    list = it$iv;
                    function17 = function18;
                    value$iv = function0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    function15 = value$iv;
                } else {
                    function15 = value$iv;
                }
                Function1 function19 = $this$cache$iv = function15;
                $this$cache$iv = $composer2;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    function0 = function19;
                    Function1 function110 = function17;
                    it$iv = list;
                    function02 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$4$0;
                    list = it$iv;
                    function17 = function110;
                    function19 = function0;
                    value$iv = function02;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    function14 = value$iv;
                } else {
                    function14 = value$iv;
                }
                Function1 function111 = $this$cache$iv = function14;
                $this$cache$iv = $composer2;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    function02 = function111;
                    function0 = function19;
                    Function1 function112 = function17;
                    it$iv = list;
                    function13 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$5$0;
                    list = it$iv;
                    function17 = function112;
                    function19 = function0;
                    function111 = function02;
                    value$iv = function13;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    function12 = value$iv;
                } else {
                    function12 = value$iv;
                }
                Function1 function113 = $this$cache$iv = function12;
                Function1 function114 = null;
                Function1 function115 = null;
                $this$cache$iv = $composer2;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    function13 = function113;
                    function02 = function111;
                    function0 = function19;
                    Function1 function116 = function17;
                    it$iv = list;
                    Function1 function117 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$6$0;
                    list = it$iv;
                    function17 = function116;
                    function19 = function0;
                    function111 = function02;
                    function113 = function13;
                    function114 = null;
                    function115 = null;
                    value$iv = function117;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    function1 = value$iv;
                } else {
                    void var11_13;
                    function1 = var11_13;
                }
                Function1 function118 = function1;
                ListGenericWithFiltersKt.ListGenericWithFilters(list, function17, function19, function111, function113, function114, function115, function118, null, StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSearch_anime_placeholder(Res.string.INSTANCE), (Composer)$composer2, (int)0), (Function3)ComposableLambdaKt.rememberComposableLambda((int)-315781081, (boolean)true, (arg_0, arg_1, arg_2) -> GenreResultsScreenKt.SharedGenreResultsScreen$lambda$1$0$7(onAnimeClick, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54), (Composer)$composer2, 12610992, 6, 352);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            $composer$iv$iv$iv.endNode();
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> GenreResultsScreenKt.SharedGenreResultsScreen$lambda$2(genresViewModel, (Function1)var1_1, (Function0)var2_2, (Modifier)var3_3, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final GenresUiState SharedGenreResultsScreen$lambda$0(State<GenresUiState> $state$delegate) {
        State<GenresUiState> state2 = $state$delegate;
        return (GenresUiState)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-338972947, startOffset=2461, endOffset=2672)
    private static final Unit SharedGenreResultsScreen$lambda$1$0$0(GenresViewModel $viewModel, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Object object;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-338972947, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.SharedGenreResultsScreen.<anonymous>.<anonymous>.<anonymous> (GenreResultsScreen.kt:65)");
            }
            object = object.getGenreName();
            FontWeight fontWeight = FontWeight.Companion.getBold();
            long l = Color.Companion.getWhite-0d7_KjU();
            TextKt.Text-Nvy7gAk((String)object, null, (long)l, null, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0x180180, (int)0, (int)262074);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=227560687, startOffset=2707, endOffset=3036)
    private static final Unit SharedGenreResultsScreen$lambda$1$0$1(Function0 $onBack, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Function0 function0;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)227560687, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.SharedGenreResultsScreen.<anonymous>.<anonymous>.<anonymous> (GenreResultsScreen.kt:72)");
            }
            IconButtonKt.IconButton((Function0)function0, null, (boolean)false, null, null, null, ComposableSingletons$GenreResultsScreenKt.INSTANCE.getLambda$-1873404019$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x180000, (int)62);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Object SharedGenreResultsScreen$lambda$1$0$2$0(Anime it) {
        Anime anime;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return anime.getId();
    }

    private static final String SharedGenreResultsScreen$lambda$1$0$3$0(Anime it) {
        Anime anime;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return anime.getName();
    }

    private static final String SharedGenreResultsScreen$lambda$1$0$4$0(Anime it) {
        Anime anime;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return anime.getNameAlternative();
    }

    private static final String SharedGenreResultsScreen$lambda$1$0$5$0(Anime it) {
        Anime anime;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return StringsKt.padStart((String)String.valueOf(anime.getId()), (int)10, (char)'0');
    }

    private static final int SharedGenreResultsScreen$lambda$1$0$6$0(Anime it) {
        Anime anime;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return anime.getEpisodeCount();
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-315781081, startOffset=3771, endOffset=3939)
    private static final Unit SharedGenreResultsScreen$lambda$1$0$7(Function1 $onAnimeClick, Anime anime, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            void var3_3;
            $dirty |= ((var3_3 & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Function1 function1;
            void var1_1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-315781081, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.SharedGenreResultsScreen.<anonymous>.<anonymous>.<anonymous> (GenreResultsScreen.kt:97)");
            }
            AnimeCardKt.AnimeCard((Anime)var1_1, (Function1<? super Anime, Unit>)function1, null, 0.0f, null, $composer, Anime.$stable | 0xE & $dirty, 28);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SharedGenreResultsScreen$lambda$2(GenresViewModel $viewModel, Function1 $onAnimeClick, Function0 $onBack, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        block33: {
            Modifier modifier;
            int n;
            void var2_2;
            void var1_1;
            GenresViewModel genresViewModel;
            Composer composer;
            int n2;
            int n3;
            block32: {
                int n4;
                int n5;
                block31: {
                    block30: {
                        n3 = $$default;
                        n2 = RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1));
                        composer = $composer;
                        genresViewModel = $viewModel;
                        Intrinsics.checkNotNullParameter((Object)((Object)genresViewModel), (String)"viewModel");
                        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"onAnimeClick");
                        Intrinsics.checkNotNullParameter((Object)var2_2, (String)"onBack");
                        composer = composer.startRestartGroup(-1743064667);
                        n = n2;
                        if ((n2 & 6) == 0) {
                            n |= ((n2 & 8) == 0 ? composer.changed((Object)genresViewModel) : composer.changedInstance((Object)genresViewModel)) ? 4 : 2;
                        }
                        if ((n2 & 0x30) == 0) {
                            n |= composer.changedInstance((Object)var1_1) ? 32 : 16;
                        }
                        if ((n2 & 0x180) == 0) {
                            n |= composer.changedInstance((Object)var2_2) ? 256 : 128;
                        }
                        if ((n3 & 8) == 0) break block30;
                        n5 = n;
                        n4 = 3072;
                        break block31;
                    }
                    if ((n2 & 0xC00) != 0) break block32;
                    n5 = n;
                    n4 = composer.changed((Object)modifier) ? 2048 : 1024;
                }
                n = n5 | n4;
            }
            if (composer.shouldExecute((n & 0x493) != 1170, n & 1)) {
                if ((n3 & 8) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)-1743064667, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.SharedGenreResultsScreen (GenreResultsScreen.kt:50)");
                }
                State state2 = FlowExtKt.collectAsStateWithLifecycle(genresViewModel.getUiState(), null, null, null, (Composer)composer, (int)0, (int)7);
                Modifier modifier2 = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (long)MaterialTheme.INSTANCE.getColorScheme(composer, 6).getBackground-0d7_KjU(), null, (int)2, null);
                Composer composer2 = composer;
                Alignment alignment = Alignment.Companion.getTopStart();
                alignment = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)false);
                int n6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)composer2, (int)0));
                CompositionLocalMap compositionLocalMap = composer2.getCurrentCompositionLocalMap();
                modifier2 = ComposedModifierKt.materializeModifier((Composer)composer2, (Modifier)modifier2);
                Function0 function0 = ComposeUiNode.Companion.getConstructor();
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(function0);
                } else {
                    composer2.useNode();
                }
                function0 = Updater.constructor-impl((Composer)composer2);
                Updater.set-impl((Composer)function0, (Object)alignment, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)function0, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)function0, (Object)n6, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)function0, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)function0, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetModifier());
                modifier2 = composer2;
                BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
                alignment = WindowInsetsPadding_skikoKt.systemBarsPadding((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null));
                Object object = Arrangement.INSTANCE.getTop();
                compositionLocalMap = Alignment.Companion.getStart();
                object = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)object, (Alignment.Horizontal)compositionLocalMap, (Composer)modifier2, (int)0);
                int n7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)modifier2, (int)0));
                function0 = modifier2.getCurrentCompositionLocalMap();
                alignment = ComposedModifierKt.materializeModifier((Composer)modifier2, (Modifier)alignment);
                Function0 function02 = ComposeUiNode.Companion.getConstructor();
                if (!(modifier2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                modifier2.startReusableNode();
                if (modifier2.getInserting()) {
                    modifier2.createNode(function02);
                } else {
                    modifier2.useNode();
                }
                function02 = Updater.constructor-impl((Composer)modifier2);
                Updater.set-impl((Composer)function02, (Object)object, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)function02, (Object)function0, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)function02, (Object)n7, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)function02, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)function02, (Object)alignment, (Function2)ComposeUiNode.Companion.getSetModifier());
                alignment = modifier2;
                ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                AppBarKt.TopAppBar-gNPyAyM((Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-338972947, (boolean)true, (arg_0, arg_1) -> GenreResultsScreenKt.SharedGenreResultsScreen$lambda$1$0$0(genresViewModel, arg_0, arg_1), (Composer)alignment, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)227560687, (boolean)true, (arg_0, arg_1) -> GenreResultsScreenKt.SharedGenreResultsScreen$lambda$1$0$1((Function0)var2_2, arg_0, arg_1), (Composer)alignment, (int)54)), null, (float)0.0f, null, (TopAppBarColors)TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, (Composer)alignment, 1572870, 62), null, null, (Composer)alignment, (int)390, (int)442);
                if (GenreResultsScreenKt.SharedGenreResultsScreen$lambda$0((State<GenresUiState>)state2).isLoading()) {
                    alignment.startReplaceGroup(1956560260);
                    UiStateContentKt.LoadingStateContent(null, null, (Composer)alignment, 0, 3);
                    alignment.endReplaceGroup();
                } else {
                    Object object2;
                    Object object3;
                    Function1 function1;
                    Object object4;
                    Object object5;
                    Object object6;
                    alignment.startReplaceGroup(1956638008);
                    Object object7 = GenreResultsScreenKt.SharedGenreResultsScreen$lambda$0((State<GenresUiState>)state2).getAnimes();
                    state2 = alignment;
                    object = state2.rememberedValue();
                    if (object == Composer.Companion.getEmpty()) {
                        object7 = object = object7;
                        object = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$2$0;
                        state2.updateRememberedValue(object);
                        object6 = object;
                    } else {
                        object6 = object;
                    }
                    state2 = (Function1)object6;
                    Function1 function12 = state2;
                    state2 = alignment;
                    object = state2.rememberedValue();
                    if (object == Composer.Companion.getEmpty()) {
                        Function1 function13 = function12;
                        object = object7;
                        function0 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$3$0;
                        object7 = object;
                        function12 = function13;
                        object = function0;
                        state2.updateRememberedValue(object);
                        object5 = object;
                    } else {
                        object5 = object;
                    }
                    state2 = (Function1)object5;
                    Function1 function14 = state2;
                    state2 = alignment;
                    object = state2.rememberedValue();
                    if (object == Composer.Companion.getEmpty()) {
                        function0 = function14;
                        Function1 function15 = function12;
                        object = object7;
                        function02 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$4$0;
                        object7 = object;
                        function12 = function15;
                        function14 = function0;
                        object = function02;
                        state2.updateRememberedValue(object);
                        object4 = object;
                    } else {
                        object4 = object;
                    }
                    state2 = (Function1)object4;
                    Function1 function16 = state2;
                    state2 = alignment;
                    object = state2.rememberedValue();
                    if (object == Composer.Companion.getEmpty()) {
                        function02 = function16;
                        function0 = function14;
                        Function1 function17 = function12;
                        object = object7;
                        function1 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$5$0;
                        object7 = object;
                        function12 = function17;
                        function14 = function0;
                        function16 = function02;
                        object = function1;
                        state2.updateRememberedValue(object);
                        object3 = object;
                    } else {
                        object3 = object;
                    }
                    state2 = (Function1)object3;
                    Function1 function18 = state2;
                    Function1 function19 = null;
                    Function1 function110 = null;
                    state2 = alignment;
                    object = state2.rememberedValue();
                    if (object == Composer.Companion.getEmpty()) {
                        function1 = function18;
                        function02 = function16;
                        function0 = function14;
                        Function1 function111 = function12;
                        object = object7;
                        Function1 function112 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$6$0;
                        object7 = object;
                        function12 = function111;
                        function14 = function0;
                        function16 = function02;
                        function18 = function1;
                        function19 = null;
                        function110 = null;
                        object = function112;
                        state2.updateRememberedValue(object);
                        object2 = object;
                    } else {
                        object2 = object;
                    }
                    state2 = (Function1)object2;
                    ListGenericWithFiltersKt.ListGenericWithFilters(object7, function12, function14, function16, function18, function19, function110, state2, null, StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSearch_anime_placeholder(Res.string.INSTANCE), (Composer)alignment, (int)0), (Function3)ComposableLambdaKt.rememberComposableLambda((int)-315781081, (boolean)true, (arg_0, arg_1, arg_2) -> GenreResultsScreenKt.SharedGenreResultsScreen$lambda$1$0$7((Function1)var1_1, arg_0, arg_1, arg_2), (Composer)alignment, (int)54), (Composer)alignment, 12610992, 6, 352);
                    alignment.endReplaceGroup();
                }
                modifier2.endNode();
                composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block33;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> GenreResultsScreenKt.SharedGenreResultsScreen$lambda$2(genresViewModel, (Function1)var1_1, (Function0)var2_2, modifier, n2, n3, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }
}

