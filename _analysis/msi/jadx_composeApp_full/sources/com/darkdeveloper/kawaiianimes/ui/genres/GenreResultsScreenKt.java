package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.TopAppBarScrollBehavior;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.ListGenericWithFiltersKt;
import com.darkdeveloper.kawaiianimes.ui.components.UiStateContentKt;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: GenreResultsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenreResultsScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001aS\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u000b¨\u0006\u0010²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u0084\u0002"}, d2 = {"SharedGenreResultsScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel;", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresUiState;"})
@SourceDebugExtension({"SMAP\nGenreResultsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenreResultsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreResultsScreenKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,107:1\n70#2:108\n67#2,9:109\n77#2:209\n81#3,6:118\n88#3,6:133\n81#3,6:150\n88#3,6:165\n96#3:204\n96#3:208\n402#4,9:124\n411#4:139\n402#4,9:156\n411#4:171\n412#4,2:202\n412#4,2:206\n87#5:140\n84#5,9:141\n94#5:205\n1047#6,6:172\n1047#6,6:178\n1047#6,6:184\n1047#6,6:190\n1047#6,6:196\n85#7:210\n*S KotlinDebug\n*F\n+ 1 GenreResultsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreResultsScreenKt\n*L\n54#1:108\n54#1:109,9\n54#1:209\n54#1:118,6\n54#1:133,6\n59#1:150,6\n59#1:165,6\n59#1:204\n54#1:208\n54#1:124,9\n54#1:139\n59#1:156,9\n59#1:171\n59#1:202,2\n54#1:206,2\n59#1:140\n59#1:141,9\n59#1:205\n91#1:172,6\n92#1:178,6\n93#1:184,6\n94#1:190,6\n95#1:196,6\n52#1:210\n*E\n"})
public final class GenreResultsScreenKt {
    /* JADX WARN: Code duplicated, block: B:38:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:50:0x0182  */
    /* JADX WARN: Code duplicated, block: B:53:0x0196  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x0271  */
    /* JADX WARN: Code duplicated, block: B:60:0x0285  */
    /* JADX WARN: Code duplicated, block: B:61:0x0291  */
    /* JADX WARN: Code duplicated, block: B:64:0x0348  */
    /* JADX WARN: Code duplicated, block: B:65:0x0364  */
    /* JADX WARN: Code duplicated, block: B:67:0x038b  */
    /* JADX WARN: Code duplicated, block: B:68:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:71:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:75:0x0402  */
    /* JADX WARN: Code duplicated, block: B:76:0x0427  */
    /* JADX WARN: Code duplicated, block: B:79:0x0445  */
    /* JADX WARN: Code duplicated, block: B:80:0x046e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0490  */
    /* JADX WARN: Code duplicated, block: B:84:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:89:0x0511  */
    /* JADX WARN: Code duplicated, block: B:92:0x0523  */
    /* JADX WARN: Code duplicated, block: B:95:0x0537 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1743064667, startOffset = 1925, endOffset = 3971)
    @Composable
    private static void SharedGenreResultsScreen(GenresViewModel viewModel, Function1<? super Anime, Unit> function1, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        State state$delegate;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        List<Anime> animes;
        Object objRememberedValue;
        Object obj;
        Function1 function2;
        Object objRememberedValue2;
        Object obj2;
        Function1 function3;
        Object objRememberedValue3;
        Object obj3;
        Function1 function4;
        Object objRememberedValue4;
        Object obj4;
        Function1 function5;
        Function1 function6;
        Function1 function7;
        Object objRememberedValue5;
        Object obj5;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function1, "onAnimeClick");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-1743064667);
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
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1743064667, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.SharedGenreResultsScreen (GenreResultsScreen.kt:50)");
                }
                state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
                Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null);
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                Modifier modifier$iv2 = WindowInsetsPadding_skikoKt.systemBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null));
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv2);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                AppBarKt.TopAppBar-gNPyAyM(ComposableLambdaKt.rememberComposableLambda(-338972947, true, (v1, v2) -> {
                    return SharedGenreResultsScreen$lambda$1$0$0(r2, v1, v2);
                }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(227560687, true, (v1, v2) -> {
                    return SharedGenreResultsScreen$lambda$1$0$1(r4, v1, v2);
                }, $composer2, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, $composer2, 1572870, 62), (TopAppBarScrollBehavior) null, (PaddingValues) null, $composer2, 390, 442);
                if (SharedGenreResultsScreen$lambda$0(state$delegate).isLoading()) {
                    $composer2.startReplaceGroup(1956638008);
                    animes = SharedGenreResultsScreen$lambda$0(state$delegate).getAnimes();
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$2$0;
                        animes = animes;
                        $composer2.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = objRememberedValue;
                    }
                    function2 = (Function1) obj;
                    objRememberedValue2 = $composer2.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        List<Anime> list = animes;
                        Object value$iv2 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$3$0;
                        animes = list;
                        function2 = function2;
                        $composer2.updateRememberedValue(value$iv2);
                        obj2 = value$iv2;
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    function3 = (Function1) obj2;
                    objRememberedValue3 = $composer2.rememberedValue();
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        List<Anime> list2 = animes;
                        Object value$iv3 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$4$0;
                        animes = list2;
                        function2 = function2;
                        function3 = function3;
                        $composer2.updateRememberedValue(value$iv3);
                        obj3 = value$iv3;
                    } else {
                        obj3 = objRememberedValue3;
                    }
                    function4 = (Function1) obj3;
                    objRememberedValue4 = $composer2.rememberedValue();
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        List<Anime> list3 = animes;
                        Object value$iv4 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$5$0;
                        animes = list3;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        $composer2.updateRememberedValue(value$iv4);
                        obj4 = value$iv4;
                    } else {
                        obj4 = objRememberedValue4;
                    }
                    function5 = (Function1) obj4;
                    function6 = null;
                    function7 = null;
                    objRememberedValue5 = $composer2.rememberedValue();
                    if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                        List<Anime> list4 = animes;
                        Object value$iv5 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$6$0;
                        animes = list4;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = function5;
                        function6 = null;
                        function7 = null;
                        $composer2.updateRememberedValue(value$iv5);
                        obj5 = value$iv5;
                    } else {
                        obj5 = objRememberedValue5;
                    }
                    ListGenericWithFiltersKt.ListGenericWithFilters(animes, function2, function3, function4, function5, function6, function7, (Function1) obj5, null, StringResourcesKt.stringResource(String1_commonMainKt.getSearch_anime_placeholder(Res.string.INSTANCE), $composer2, 0), ComposableLambdaKt.rememberComposableLambda(-315781081, true, (v1, v2, v3) -> {
                        return SharedGenreResultsScreen$lambda$1$0$7(r12, v1, v2, v3);
                    }, $composer2, 54), $composer2, 12610992, 6, 352);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1956560260);
                    UiStateContentKt.LoadingStateContent(null, null, $composer2, 0, 3);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return SharedGenreResultsScreen$lambda$2(r1, r2, r3, r4, r5, r6, v6, v7);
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
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 8) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1743064667, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.SharedGenreResultsScreen (GenreResultsScreen.kt:50)");
            }
            state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            Modifier modifier$iv3 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null);
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            Modifier modifier$iv4 = WindowInsetsPadding_skikoKt.systemBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null));
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            AppBarKt.TopAppBar-gNPyAyM(ComposableLambdaKt.rememberComposableLambda(-338972947, true, (v1, v2) -> {
                return SharedGenreResultsScreen$lambda$1$0$0(r2, v1, v2);
            }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(227560687, true, (v1, v2) -> {
                return SharedGenreResultsScreen$lambda$1$0$1(r4, v1, v2);
            }, $composer2, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, $composer2, 1572870, 62), (TopAppBarScrollBehavior) null, (PaddingValues) null, $composer2, 390, 442);
            if (SharedGenreResultsScreen$lambda$0(state$delegate).isLoading()) {
                $composer2.startReplaceGroup(1956638008);
                animes = SharedGenreResultsScreen$lambda$0(state$delegate).getAnimes();
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv6 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$2$0;
                    animes = animes;
                    $composer2.updateRememberedValue(value$iv6);
                    obj = value$iv6;
                } else {
                    obj = objRememberedValue;
                }
                function2 = (Function1) obj;
                objRememberedValue2 = $composer2.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    List<Anime> list5 = animes;
                    Object value$iv7 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$3$0;
                    animes = list5;
                    function2 = function2;
                    $composer2.updateRememberedValue(value$iv7);
                    obj2 = value$iv7;
                } else {
                    obj2 = objRememberedValue2;
                }
                function3 = (Function1) obj2;
                objRememberedValue3 = $composer2.rememberedValue();
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    List<Anime> list6 = animes;
                    Object value$iv8 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$4$0;
                    animes = list6;
                    function2 = function2;
                    function3 = function3;
                    $composer2.updateRememberedValue(value$iv8);
                    obj3 = value$iv8;
                } else {
                    obj3 = objRememberedValue3;
                }
                function4 = (Function1) obj3;
                objRememberedValue4 = $composer2.rememberedValue();
                if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                    List<Anime> list7 = animes;
                    Object value$iv9 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$5$0;
                    animes = list7;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    $composer2.updateRememberedValue(value$iv9);
                    obj4 = value$iv9;
                } else {
                    obj4 = objRememberedValue4;
                }
                function5 = (Function1) obj4;
                function6 = null;
                function7 = null;
                objRememberedValue5 = $composer2.rememberedValue();
                if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                    List<Anime> list8 = animes;
                    Object value$iv10 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$6$0;
                    animes = list8;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = null;
                    function7 = null;
                    $composer2.updateRememberedValue(value$iv10);
                    obj5 = value$iv10;
                } else {
                    obj5 = objRememberedValue5;
                }
                ListGenericWithFiltersKt.ListGenericWithFilters(animes, function2, function3, function4, function5, function6, function7, (Function1) obj5, null, StringResourcesKt.stringResource(String1_commonMainKt.getSearch_anime_placeholder(Res.string.INSTANCE), $composer2, 0), ComposableLambdaKt.rememberComposableLambda(-315781081, true, (v1, v2, v3) -> {
                    return SharedGenreResultsScreen$lambda$1$0$7(r12, v1, v2, v3);
                }, $composer2, 54), $composer2, 12610992, 6, 352);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1956560260);
                UiStateContentKt.LoadingStateContent(null, null, $composer2, 0, 3);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return SharedGenreResultsScreen$lambda$2(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    private static final GenresUiState SharedGenreResultsScreen$lambda$0(State<GenresUiState> state) {
        return (GenresUiState) state.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -338972947, startOffset = 2461, endOffset = 2672)
    @Composable
    private static final Unit SharedGenreResultsScreen$lambda$1$0$0(GenresViewModel $viewModel, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-338972947, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.genres.SharedGenreResultsScreen.<anonymous>.<anonymous>.<anonymous> (GenreResultsScreen.kt:65)");
            }
            TextKt.Text-Nvy7gAk($viewModel.getGenreName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1573248, 0, 262074);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 227560687, startOffset = 2707, endOffset = 3036)
    @Composable
    private static final Unit SharedGenreResultsScreen$lambda$1$0$1(Function0 $onBack, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(227560687, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.genres.SharedGenreResultsScreen.<anonymous>.<anonymous>.<anonymous> (GenreResultsScreen.kt:72)");
            }
            ComposableSingletons$GenreResultsScreenKt composableSingletons$GenreResultsScreenKt = ComposableSingletons$GenreResultsScreenKt.INSTANCE;
            IconButtonKt.IconButton($onBack, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$GenreResultsScreenKt.f47lambda$1873404019, $composer, 1572864, 62);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Object SharedGenreResultsScreen$lambda$1$0$2$0(Anime it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getId());
    }

    private static final String SharedGenreResultsScreen$lambda$1$0$3$0(Anime it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    private static final String SharedGenreResultsScreen$lambda$1$0$4$0(Anime it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getNameAlternative();
    }

    private static final String SharedGenreResultsScreen$lambda$1$0$5$0(Anime it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.padStart(String.valueOf(it.getId()), 10, '0');
    }

    private static final int SharedGenreResultsScreen$lambda$1$0$6$0(Anime it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEpisodeCount();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -315781081, startOffset = 3771, endOffset = 3939)
    @Composable
    private static final Unit SharedGenreResultsScreen$lambda$1$0$7(Function1 $onAnimeClick, Anime anime, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer.changed(anime) : $composer.changedInstance(anime) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-315781081, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.SharedGenreResultsScreen.<anonymous>.<anonymous>.<anonymous> (GenreResultsScreen.kt:97)");
            }
            AnimeCardKt.AnimeCard(anime, $onAnimeClick, null, 0.0f, null, $composer, Anime.$stable | (14 & $dirty), 28);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:44:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:0x0111  */
    /* JADX WARN: Code duplicated, block: B:50:0x019b  */
    /* JADX WARN: Code duplicated, block: B:53:0x01af  */
    /* JADX WARN: Code duplicated, block: B:54:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:57:0x028a  */
    /* JADX WARN: Code duplicated, block: B:60:0x029e  */
    /* JADX WARN: Code duplicated, block: B:61:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x0361  */
    /* JADX WARN: Code duplicated, block: B:65:0x037d  */
    /* JADX WARN: Code duplicated, block: B:67:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:68:0x03be  */
    /* JADX WARN: Code duplicated, block: B:71:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:72:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:75:0x041b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0440  */
    /* JADX WARN: Code duplicated, block: B:79:0x045e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0487  */
    /* JADX WARN: Code duplicated, block: B:83:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:84:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:89:0x052a  */
    /* JADX WARN: Code duplicated, block: B:92:0x053c  */
    private static final Unit SharedGenreResultsScreen$lambda$2(GenresViewModel $viewModel, Function1 $onAnimeClick, Function0 $onBack, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        State stateCollectAsStateWithLifecycle;
        Function0 constructor;
        Function0 constructor2;
        List<Anime> animes;
        Object objRememberedValue;
        Object obj;
        Function1 function1;
        Object objRememberedValue2;
        Object obj2;
        Function1 function2;
        Object objRememberedValue3;
        Object obj3;
        Function1 function3;
        Object objRememberedValue4;
        Object obj4;
        Function1 function4;
        Function1 function5;
        Function1 function6;
        Object objRememberedValue5;
        Object obj5;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Modifier modifier = $modifier;
        Intrinsics.checkNotNullParameter($viewModel, "viewModel");
        Intrinsics.checkNotNullParameter($onAnimeClick, "onAnimeClick");
        Intrinsics.checkNotNullParameter($onBack, "onBack");
        Composer composerStartRestartGroup = $composer.startRestartGroup(-1743064667);
        int i3 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i3 |= (iUpdateChangedFlags & 8) == 0 ? composerStartRestartGroup.changed($viewModel) : composerStartRestartGroup.changedInstance($viewModel) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onAnimeClick) ? 32 : 16;
        }
        if ((iUpdateChangedFlags & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onBack) ? 256 : 128;
        }
        if (($$default & 8) == 0) {
            if ((iUpdateChangedFlags & 3072) == 0) {
                i = i3;
                i2 = composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (($$default & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1743064667, i3, -1, "com.darkdeveloper.kawaiianimes.ui.genres.SharedGenreResultsScreen (GenreResultsScreen.kt:50)");
                }
                stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle($viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                Modifier modifier2 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier2);
                constructor = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                Modifier modifierSystemBarsPadding = WindowInsetsPadding_skikoKt.systemBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null));
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSystemBarsPadding);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer2, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                AppBarKt.TopAppBar-gNPyAyM(ComposableLambdaKt.rememberComposableLambda(-338972947, true, (v1, v2) -> {
                    return SharedGenreResultsScreen$lambda$1$0$0(r2, v1, v2);
                }, composerStartRestartGroup, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(227560687, true, (v1, v2) -> {
                    return SharedGenreResultsScreen$lambda$1$0$1(r4, v1, v2);
                }, composerStartRestartGroup, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 1572870, 62), (TopAppBarScrollBehavior) null, (PaddingValues) null, composerStartRestartGroup, 390, 442);
                if (SharedGenreResultsScreen$lambda$0(stateCollectAsStateWithLifecycle).isLoading()) {
                    composerStartRestartGroup.startReplaceGroup(1956560260);
                    UiStateContentKt.LoadingStateContent(null, null, composerStartRestartGroup, 0, 3);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1956638008);
                    animes = SharedGenreResultsScreen$lambda$0(stateCollectAsStateWithLifecycle).getAnimes();
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Function1 function7 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$2$0;
                        animes = animes;
                        composerStartRestartGroup.updateRememberedValue(function7);
                        obj = function7;
                    } else {
                        obj = objRememberedValue;
                    }
                    function1 = (Function1) obj;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        List<Anime> list = animes;
                        Function1 function8 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$3$0;
                        animes = list;
                        function1 = function1;
                        composerStartRestartGroup.updateRememberedValue(function8);
                        obj2 = function8;
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    function2 = (Function1) obj2;
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        List<Anime> list2 = animes;
                        Function1 function9 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$4$0;
                        animes = list2;
                        function1 = function1;
                        function2 = function2;
                        composerStartRestartGroup.updateRememberedValue(function9);
                        obj3 = function9;
                    } else {
                        obj3 = objRememberedValue3;
                    }
                    function3 = (Function1) obj3;
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        List<Anime> list3 = animes;
                        Function1 function10 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$5$0;
                        animes = list3;
                        function1 = function1;
                        function2 = function2;
                        function3 = function3;
                        composerStartRestartGroup.updateRememberedValue(function10);
                        obj4 = function10;
                    } else {
                        obj4 = objRememberedValue4;
                    }
                    function4 = (Function1) obj4;
                    function5 = null;
                    function6 = null;
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                        List<Anime> list4 = animes;
                        Function1 function11 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$6$0;
                        animes = list4;
                        function1 = function1;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = null;
                        function6 = null;
                        composerStartRestartGroup.updateRememberedValue(function11);
                        obj5 = function11;
                    } else {
                        obj5 = objRememberedValue5;
                    }
                    ListGenericWithFiltersKt.ListGenericWithFilters(animes, function1, function2, function3, function4, function5, function6, (Function1) obj5, null, StringResourcesKt.stringResource(String1_commonMainKt.getSearch_anime_placeholder(Res.string.INSTANCE), composerStartRestartGroup, 0), ComposableLambdaKt.rememberComposableLambda(-315781081, true, (v1, v2, v3) -> {
                        return SharedGenreResultsScreen$lambda$1$0$7(r12, v1, v2, v3);
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 12610992, 6, 352);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return SharedGenreResultsScreen$lambda$2(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
            return Unit.INSTANCE;
        }
        i = i3;
        i2 = 3072;
        i3 = i | i2;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (($$default & 8) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1743064667, i3, -1, "com.darkdeveloper.kawaiianimes.ui.genres.SharedGenreResultsScreen (GenreResultsScreen.kt:50)");
            }
            stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle($viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            Modifier modifier4 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
            constructor = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer3 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer3, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer3, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            Modifier modifierSystemBarsPadding2 = WindowInsetsPadding_skikoKt.systemBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null));
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSystemBarsPadding2);
            constructor2 = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer4 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer4, Integer.valueOf(iHashCode4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer4, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            AppBarKt.TopAppBar-gNPyAyM(ComposableLambdaKt.rememberComposableLambda(-338972947, true, (v1, v2) -> {
                return SharedGenreResultsScreen$lambda$1$0$0(r2, v1, v2);
            }, composerStartRestartGroup, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(227560687, true, (v1, v2) -> {
                return SharedGenreResultsScreen$lambda$1$0$1(r4, v1, v2);
            }, composerStartRestartGroup, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 1572870, 62), (TopAppBarScrollBehavior) null, (PaddingValues) null, composerStartRestartGroup, 390, 442);
            if (SharedGenreResultsScreen$lambda$0(stateCollectAsStateWithLifecycle).isLoading()) {
                composerStartRestartGroup.startReplaceGroup(1956560260);
                UiStateContentKt.LoadingStateContent(null, null, composerStartRestartGroup, 0, 3);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1956638008);
                animes = SharedGenreResultsScreen$lambda$0(stateCollectAsStateWithLifecycle).getAnimes();
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Function1 function12 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$2$0;
                    animes = animes;
                    composerStartRestartGroup.updateRememberedValue(function12);
                    obj = function12;
                } else {
                    obj = objRememberedValue;
                }
                function1 = (Function1) obj;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    List<Anime> list5 = animes;
                    Function1 function13 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$3$0;
                    animes = list5;
                    function1 = function1;
                    composerStartRestartGroup.updateRememberedValue(function13);
                    obj2 = function13;
                } else {
                    obj2 = objRememberedValue2;
                }
                function2 = (Function1) obj2;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    List<Anime> list6 = animes;
                    Function1 function14 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$4$0;
                    animes = list6;
                    function1 = function1;
                    function2 = function2;
                    composerStartRestartGroup.updateRememberedValue(function14);
                    obj3 = function14;
                } else {
                    obj3 = objRememberedValue3;
                }
                function3 = (Function1) obj3;
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                    List<Anime> list7 = animes;
                    Function1 function15 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$5$0;
                    animes = list7;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    composerStartRestartGroup.updateRememberedValue(function15);
                    obj4 = function15;
                } else {
                    obj4 = objRememberedValue4;
                }
                function4 = (Function1) obj4;
                function5 = null;
                function6 = null;
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                    List<Anime> list8 = animes;
                    Function1 function16 = GenreResultsScreenKt::SharedGenreResultsScreen$lambda$1$0$6$0;
                    animes = list8;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = null;
                    function6 = null;
                    composerStartRestartGroup.updateRememberedValue(function16);
                    obj5 = function16;
                } else {
                    obj5 = objRememberedValue5;
                }
                ListGenericWithFiltersKt.ListGenericWithFilters(animes, function1, function2, function3, function4, function5, function6, (Function1) obj5, null, StringResourcesKt.stringResource(String1_commonMainKt.getSearch_anime_placeholder(Res.string.INSTANCE), composerStartRestartGroup, 0), ComposableLambdaKt.rememberComposableLambda(-315781081, true, (v1, v2, v3) -> {
                    return SharedGenreResultsScreen$lambda$1$0$7(r12, v1, v2, v3);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12610992, 6, 352);
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return SharedGenreResultsScreen$lambda$2(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
        return Unit.INSTANCE;
    }
}
