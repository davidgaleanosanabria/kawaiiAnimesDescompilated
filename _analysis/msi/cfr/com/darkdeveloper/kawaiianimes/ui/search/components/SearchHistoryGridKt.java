/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.lazy.grid.GridCells
 *  androidx.compose.foundation.lazy.grid.GridCells$Adaptive
 *  androidx.compose.foundation.lazy.grid.LazyGridDslKt
 *  androidx.compose.foundation.lazy.grid.LazyGridItemScope
 *  androidx.compose.foundation.lazy.grid.LazyGridScope
 *  androidx.compose.foundation.lazy.grid.LazyGridState
 *  androidx.compose.foundation.lazy.grid.LazyGridStateKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.IconButtonKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.search.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import com.darkdeveloper.kawaiianimes.domain.model.SearchedAnime;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeCardKt;
import com.darkdeveloper.kawaiianimes.ui.search.components.ComposableSingletons$SearchHistoryGridKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aw\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u00a2\u0006\u0002\u0010\u0010\u00a8\u0006\u0015"}, d2={"SearchHistoryGrid", "", "history", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/SearchedAnime;", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onClearHistory", "Lkotlin/Function0;", "onRemoveFromHistory", "", "requestKeyboardFocus", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nSearchHistoryGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchHistoryGrid.kt\ncom/darkdeveloper/kawaiianimes/ui/search/components/SearchHistoryGridKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n*L\n1#1,154:1\n1745#2:155\n1820#2,3:156\n87#3:159\n84#3,9:160\n94#3:234\n81#4,6:169\n88#4,6:184\n81#4,6:198\n88#4,6:213\n96#4:222\n96#4:233\n402#5,9:175\n411#5:190\n402#5,9:204\n411#5,3:219\n412#5,2:231\n142#6:191\n142#6:224\n99#7,6:192\n106#7:223\n1047#8,6:225\n706#9,18:235\n*S KotlinDebug\n*F\n+ 1 SearchHistoryGrid.kt\ncom/darkdeveloper/kawaiianimes/ui/search/components/SearchHistoryGridKt\n*L\n63#1:155\n63#1:156,3\n90#1:159\n90#1:160,9\n90#1:234\n90#1:169,6\n90#1:184,6\n92#1:198,6\n92#1:213,6\n92#1:222\n90#1:233\n90#1:175,9\n90#1:190\n92#1:204,9\n92#1:219,3\n90#1:231,2\n95#1:191\n119#1:224\n92#1:192,6\n92#1:223\n122#1:225,6\n123#1:235,18\n*E\n"})
public final class SearchHistoryGridKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1187106447, startOffset=2366, endOffset=6017)
    public static final void SearchHistoryGrid(List<SearchedAnime> history, Function1<? super Anime, Unit> onAnimeClick, Function0<Unit> onClearHistory, Function1<? super Integer, Unit> onRemoveFromHistory, boolean requestKeyboardFocus, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block35: {
            int n2;
            int n3;
            block34: {
                block33: {
                    block32: {
                        int n4;
                        int n5;
                        block31: {
                            block30: {
                                Intrinsics.checkNotNullParameter(history, (String)"history");
                                Intrinsics.checkNotNullParameter(onAnimeClick, (String)"onAnimeClick");
                                Intrinsics.checkNotNullParameter(onClearHistory, (String)"onClearHistory");
                                Intrinsics.checkNotNullParameter(onRemoveFromHistory, (String)"onRemoveFromHistory");
                                $composer = $composer.startRestartGroup(1187106447);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= (($changed & 8) == 0 ? $composer.changed(history) : $composer.changedInstance(history)) ? 4 : 2;
                                }
                                if (($changed & 0x30) == 0) {
                                    $dirty |= $composer.changedInstance(onAnimeClick) ? 32 : 16;
                                }
                                if (($changed & 0x180) == 0) {
                                    $dirty |= $composer.changedInstance(onClearHistory) ? 256 : 128;
                                }
                                if (($changed & 0xC00) == 0) {
                                    $dirty |= $composer.changedInstance(onRemoveFromHistory) ? 2048 : 1024;
                                }
                                if ((n & 0x10) == 0) break block30;
                                n5 = $dirty;
                                n4 = 24576;
                                break block31;
                            }
                            if (($changed & 0x6000) != 0) break block32;
                            n5 = $dirty;
                            n4 = $composer.changed(requestKeyboardFocus) ? 16384 : 8192;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x20) == 0) break block33;
                    n3 = $dirty;
                    n2 = 196608;
                    break block34;
                }
                if (($changed & 0x30000) != 0) break block35;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 131072 : 65536;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            Modifier $composer2;
            TextStyle measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            void $composer3;
            Alignment.Vertical measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void modifier$iv;
            void $composer$iv;
            AnimeStatus animeStatus;
            String string2;
            Object item$iv$iv2;
            void $this$mapTo$iv$iv;
            Iterable $this$map$iv;
            if ((n & 0x10) != 0) {
                requestKeyboardFocus = true;
            }
            if ((n & 0x20) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1187106447, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.components.SearchHistoryGrid (SearchHistoryGrid.kt:57)");
            }
            if (history.isEmpty()) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchHistoryGridKt.SearchHistoryGrid$lambda$0(history, onAnimeClick, onClearHistory, onRemoveFromHistory, requestKeyboardFocus, modifier, $changed, n, arg_0, arg_1));
                    return;
                }
                return;
            }
            Iterable iterable = $this$map$iv = (Iterable)history;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            for (Object item$iv$iv2 : $this$mapTo$iv$iv) {
                String searched;
                SearchedAnime searchedAnime = (SearchedAnime)item$iv$iv2;
                Collection collection = destination$iv$iv;
                int n6 = ((SearchedAnime)((Object)searched)).getAnimeId();
                string2 = ((SearchedAnime)((Object)searched)).getName();
                searched = ((SearchedAnime)((Object)searched)).getPoster();
                item$iv$iv2 = AnimeType.UNKNOWN;
                animeStatus = AnimeStatus.FINISHED;
                $this$map$iv = CollectionsKt.emptyList();
                List list = CollectionsKt.emptyList();
                collection.add(new Anime(n6, string2, null, null, searched, null, null, (AnimeType)((Object)item$iv$iv2), animeStatus, (List)$this$map$iv, null, 0.0, null, 0, null, null, list, 0L, null, 0, 786432));
            }
            List historyAnimes = (List)destination$iv$iv;
            float gridMin = Dimens.INSTANCE.gridMinSize-chRvn1I($composer, 6);
            float gridSpacing = Dimens.INSTANCE.gridItemSpacing-chRvn1I($composer, 6);
            LazyGridState gridState = LazyGridStateKt.rememberLazyGridState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
            destination$iv$iv = modifier;
            item$iv$iv2 = $composer;
            int $changed$iv22 = 0xE & $dirty >> 15;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)(0xE & $changed$iv22 >> 3 | 0x70 & $changed$iv22 >> 3));
            string2 = modifier$iv;
            MeasurePolicy $changed$iv22 = measurePolicy$iv;
            void $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            horizontalAlignment$iv = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv = $composer$iv$iv;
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
            void $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            materialized$iv$iv = PaddingKt.padding-VpY3zN4((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)8.0f));
            $this$Layout_u24lambda_u240$iv$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
            measurePolicy$iv$iv2 = Alignment.Companion.getCenterVertically();
            void $composer$iv3 = $composer3;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)54);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            PaddingValues $composer$iv$iv$iv2 = $composer$iv$iv2;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv4 = $composer$iv$iv$iv2;
            RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
            measurePolicy$iv$iv = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getTitleMedium();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getOnBackground-0d7_KjU();
            TextKt.Text-Nvy7gAk((String)"B\u00fasquedas recientes", null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)measurePolicy$iv$iv, (Composer)$composer2, (int)6, (int)0, (int)131066);
            ButtonKt.TextButton(onClearHistory, null, (boolean)false, null, null, null, null, null, null, ComposableSingletons$SearchHistoryGridKt.INSTANCE.getLambda$-1604718760$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)(0x30000000 | 0xE & $dirty >> 6), (int)510);
            $composer$iv$iv$iv2.endNode();
            $composer2 = DesktopKeyboardScrollKt.desktopKeyboardScroll((Modifier)Modifier.Companion, gridState, historyAnimes.size(), requestKeyboardFocus);
            measurePolicy$iv$iv = new GridCells.Adaptive(gridMin, null);
            $composer$iv$iv$iv2 = PaddingKt.PaddingValues-YgX7TsA$default((float)Dp.constructor-impl((float)16.0f), (float)0.0f, (int)2, null);
            Arrangement.HorizontalOrVertical compositeKeyHash$iv$iv22 = Arrangement.INSTANCE.spacedBy-0680j_4(gridSpacing);
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(gridSpacing);
            Object object2 = (GridCells)measurePolicy$iv$iv;
            Modifier modifier2 = $composer2;
            Object object3 = gridState;
            PaddingValues paddingValues = $composer$iv$iv$iv2;
            boolean bl = false;
            Arrangement.Vertical vertical = (Arrangement.Vertical)horizontalOrVertical;
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)compositeKeyHash$iv$iv22;
            Object v12 = null;
            boolean bl2 = false;
            Object v14 = null;
            Object v15 = null;
            measurePolicy$iv$iv = $composer3;
            boolean invalid$iv = $composer.changedInstance((Object)historyAnimes) | ($dirty & 0x70) == 32 | ($dirty & 0x1C00) == 2048;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Arrangement.Horizontal horizontal2 = horizontal;
                horizontalOrVertical = vertical;
                PaddingValues paddingValues2 = paddingValues;
                iterable = object3;
                Modifier modifier3 = modifier2;
                it$iv = object2;
                animeStatus = arg_0 -> SearchHistoryGridKt.SearchHistoryGrid$lambda$2$1$0(historyAnimes, onAnimeClick, onRemoveFromHistory, arg_0);
                object2 = it$iv;
                modifier2 = modifier3;
                object3 = iterable;
                paddingValues = paddingValues2;
                bl = false;
                vertical = horizontalOrVertical;
                horizontal = horizontal2;
                v12 = null;
                bl2 = false;
                v14 = null;
                v15 = null;
                AnimeStatus value$iv = animeStatus;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Function1 function1 = (Function1)object;
            LazyGridDslKt.LazyVerticalGrid((GridCells)object2, (Modifier)modifier2, (LazyGridState)object3, (PaddingValues)paddingValues, (boolean)bl, (Arrangement.Vertical)vertical, (Arrangement.Horizontal)horizontal, v12, (boolean)bl2, v14, v15, (Function1)function1, (Composer)$composer3, (int)0x30000C00, (int)0, (int)1424);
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
            List<SearchedAnime> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchHistoryGridKt.SearchHistoryGrid$lambda$3(list, (Function1)var1_1, (Function0)var2_2, (Function1)var3_3, requestKeyboardFocus, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SearchHistoryGrid$lambda$0(List $history, Function1 $onAnimeClick, Function0 $onClearHistory, Function1 $onRemoveFromHistory, boolean $requestKeyboardFocus, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        SearchHistoryGridKt.SearchHistoryGrid($history, (Function1<? super Anime, Unit>)var1_1, (Function0<Unit>)var2_2, (Function1<? super Integer, Unit>)var3_3, $requestKeyboardFocus, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object SearchHistoryGrid$lambda$2$1$0$0(int n, Anime anime) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        return "history_" + var1_1.getId();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SearchHistoryGrid$lambda$2$1$0(List $historyAnimes, Function1 $onAnimeClick, Function1 $onRemoveFromHistory, LazyGridScope $this$LazyVerticalGrid) {
        void var2_2;
        void var1_1;
        List list;
        List items$iv;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)$this$LazyVerticalGrid, (String)"$this$LazyVerticalGrid");
        Function2 key$iv = SearchHistoryGridKt::SearchHistoryGrid$lambda$2$1$0$0;
        var3_3.items(items$iv.size(), key$iv != null ? (Function1)new Function1<Integer, Object>(key$iv, items$iv){
            private /* synthetic */ Function2 $key;
            private /* synthetic */ List $items;
            {
                void var2_2;
                void var1_1;
                this.$key = var1_1;
                this.$items = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                return this.$key.invoke((Object)index, this.$items.get((int)var1_1));
            }
        } : null, null, (Function1)new Function1<Integer, Object>(items$iv){
            private /* synthetic */ List $items;
            {
                void var1_1;
                this.$items = var1_1;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                this.$items.get((int)var1_1);
                return null;
            }
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)-1942245546, (boolean)true, (Object)new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>(list, (Function1)var1_1, (Function1)var2_2){
            private /* synthetic */ List $items;
            private /* synthetic */ Function1 $onAnimeClick$inlined;
            private /* synthetic */ Function1 $onRemoveFromHistory$inlined;
            {
                void var1_1;
                this.$items = var1_1;
                this.$onAnimeClick$inlined = function1;
                this.$onRemoveFromHistory$inlined = function12;
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            @FunctionKeyMeta(key=-1942245546, startOffset=33345, endOffset=33387)
            private void invoke(LazyGridItemScope $this$items2, int it2, Composer $composer, int $changed) {
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed((Object)$this$items2) ? 4 : 2;
                }
                if (($changed & 0x30) == 0) {
                    $dirty |= $composer.changed(it2) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
                    void var2_6;
                    Object object;
                    void $this$cache$iv;
                    void $changed2;
                    void $composer2;
                    void measurePolicy$iv$iv;
                    void modifier$iv$iv;
                    void $composer3;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)-1942245546, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:721)");
                    }
                    int $this$items2 = 0xE & $dirty | 0x70 & $dirty;
                    Composer it2 = $composer;
                    Anime anime = (Anime)this.$items.get(it2);
                    $composer3.startReplaceGroup(1361972970);
                    void $composer$iv = $composer3;
                    Modifier modifier$iv = (Modifier)Modifier.Companion;
                    Alignment alignment = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)false);
                    void $composer$iv$iv = $composer$iv;
                    int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                    CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                    Function0 function0 = ComposeUiNode.Companion.getConstructor();
                    void $composer$iv$iv$iv = $composer$iv$iv;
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
                    void $composer$iv2 = $composer$iv$iv$iv;
                    BoxScope $this$SearchHistoryGrid_u24lambda_u242_u241_u240_u241_u240 = (BoxScope)BoxScopeInstance.INSTANCE;
                    AnimeCardKt.AnimeCard(anime, (Function1<? super Anime, Unit>)this.$onAnimeClick$inlined, null, 0.0f, null, (Composer)$composer2, Anime.$stable | 0xE & $changed2 >> 6, 28);
                    void compositeKeyHash$iv$iv22 = $composer2;
                    boolean invalid$iv = $composer2.changed((Object)this.$onRemoveFromHistory$inlined) | (($changed2 & 0x380 ^ 0x180) > 256 && $composer2.changedInstance((Object)anime) || ($changed2 & 0x180) == 256);
                    Object it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        void var1_3;
                        Function0 value$iv = (Function0)new Function0<Unit>((Function1<? super Integer, Unit>)this.$onRemoveFromHistory$inlined, (Anime)var3_7){
                            private /* synthetic */ Function1<Integer, Unit> $onRemoveFromHistory;
                            private /* synthetic */ Anime $anime;
                            {
                                void var2_2;
                                void var1_1;
                                this.$onRemoveFromHistory = var1_1;
                                this.$anime = var2_2;
                            }

                            private void invoke() {
                                this.$onRemoveFromHistory.invoke((Object)this.$anime.getId());
                            }
                        };
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        object = var1_3;
                    } else {
                        object = it$iv;
                    }
                    Function0 function02 = (Function0)object;
                    IconButtonKt.IconButton((Function0)function02, (Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)PaddingKt.padding-3ABfNKs((Modifier)$this$SearchHistoryGrid_u24lambda_u242_u241_u240_u241_u240.align((Modifier)Modifier.Companion, Alignment.Companion.getTopEnd()), (float)Dp.constructor-impl((float)4.0f)), (float)Dp.constructor-impl((float)48.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (boolean)false, null, null, null, ComposableSingletons$SearchHistoryGridKt.INSTANCE.getLambda$1096340596$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)0x180000, (int)60);
                    $composer$iv$iv$iv.endNode();
                    var2_6.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        return;
                    }
                } else {
                    var3_7.skipToGroupEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SearchHistoryGrid$lambda$3(List $history, Function1 $onAnimeClick, Function0 $onClearHistory, Function1 $onRemoveFromHistory, boolean $requestKeyboardFocus, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        SearchHistoryGridKt.SearchHistoryGrid($history, (Function1<? super Anime, Unit>)var1_1, (Function0<Unit>)var2_2, (Function1<? super Integer, Unit>)var3_3, $requestKeyboardFocus, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

