package com.darkdeveloper.kawaiianimes.ui.search.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonColors;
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
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import com.darkdeveloper.kawaiianimes.domain.model.SearchedAnime;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeCardKt;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SearchHistoryGrid.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/components/SearchHistoryGridKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aw\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014¢\u0006\u0002\u0010\u0010¨\u0006\u0015"}, d2 = {"SearchHistoryGrid", "", "history", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/SearchedAnime;", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onClearHistory", "Lkotlin/Function0;", "onRemoveFromHistory", "", "requestKeyboardFocus", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nSearchHistoryGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchHistoryGrid.kt\ncom/darkdeveloper/kawaiianimes/ui/search/components/SearchHistoryGridKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n*L\n1#1,154:1\n1745#2:155\n1820#2,3:156\n87#3:159\n84#3,9:160\n94#3:234\n81#4,6:169\n88#4,6:184\n81#4,6:198\n88#4,6:213\n96#4:222\n96#4:233\n402#5,9:175\n411#5:190\n402#5,9:204\n411#5,3:219\n412#5,2:231\n142#6:191\n142#6:224\n99#7,6:192\n106#7:223\n1047#8,6:225\n706#9,18:235\n*S KotlinDebug\n*F\n+ 1 SearchHistoryGrid.kt\ncom/darkdeveloper/kawaiianimes/ui/search/components/SearchHistoryGridKt\n*L\n63#1:155\n63#1:156,3\n90#1:159\n90#1:160,9\n90#1:234\n90#1:169,6\n90#1:184,6\n92#1:198,6\n92#1:213,6\n92#1:222\n90#1:233\n90#1:175,9\n90#1:190\n92#1:204,9\n92#1:219,3\n90#1:231,2\n95#1:191\n119#1:224\n92#1:192,6\n92#1:223\n122#1:225,6\n123#1:235,18\n*E\n"})
public final class SearchHistoryGridKt {
    private static final Unit SearchHistoryGrid$lambda$0(List $history, Function1 $onAnimeClick, Function0 $onClearHistory, Function1 $onRemoveFromHistory, boolean $requestKeyboardFocus, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        SearchHistoryGrid($history, $onAnimeClick, $onClearHistory, $onRemoveFromHistory, $requestKeyboardFocus, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit SearchHistoryGrid$lambda$3(List $history, Function1 $onAnimeClick, Function0 $onClearHistory, Function1 $onRemoveFromHistory, boolean $requestKeyboardFocus, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        SearchHistoryGrid($history, $onAnimeClick, $onClearHistory, $onRemoveFromHistory, $requestKeyboardFocus, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x053b  */
    /* JADX WARN: Code duplicated, block: B:101:0x053f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0551  */
    /* JADX WARN: Code duplicated, block: B:107:0x0560  */
    /* JADX WARN: Code duplicated, block: B:112:0x05be  */
    /* JADX WARN: Code duplicated, block: B:115:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:118:0x05e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:48:0x0104  */
    /* JADX WARN: Code duplicated, block: B:50:0x0112  */
    /* JADX WARN: Code duplicated, block: B:51:0x0117  */
    /* JADX WARN: Code duplicated, block: B:55:0x0128  */
    /* JADX WARN: Code duplicated, block: B:56:0x012c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0139  */
    /* JADX WARN: Code duplicated, block: B:61:0x0141  */
    /* JADX WARN: Code duplicated, block: B:64:0x014c  */
    /* JADX WARN: Code duplicated, block: B:67:0x015a  */
    /* JADX WARN: Code duplicated, block: B:70:0x016d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0178  */
    /* JADX WARN: Code duplicated, block: B:75:0x0190 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x0191  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c0 A[LOOP:0: B:77:0x01b6->B:79:0x01c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:85:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:86:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:89:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:92:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:93:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:96:0x0529  */
    /* JADX WARN: Code duplicated, block: B:97:0x052d  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1187106447, startOffset = 2366, endOffset = 6017)
    @Composable
    public static final void SearchHistoryGrid(List<SearchedAnime> list, Function1<? super Anime, Unit> function1, Function0<Unit> function0, Function1<? super Integer, Unit> function2, boolean requestKeyboardFocus, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Collection destination$iv$iv;
        List historyAnimes;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        GridCells gridCells;
        Modifier modifier2;
        LazyGridState lazyGridState;
        PaddingValues paddingValues;
        boolean z2;
        Arrangement.Vertical vertical;
        Arrangement.Horizontal horizontal;
        FlingBehavior flingBehavior;
        boolean z3;
        OverscrollEffect overscrollEffect;
        LazyLayoutCacheWindow lazyLayoutCacheWindow;
        boolean z4;
        boolean z5;
        boolean invalid$iv;
        Object obj;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        Intrinsics.checkNotNullParameter(list, "history");
        Intrinsics.checkNotNullParameter(function1, "onAnimeClick");
        Intrinsics.checkNotNullParameter(function0, "onClearHistory");
        Intrinsics.checkNotNullParameter(function2, "onRemoveFromHistory");
        Composer $composer2 = $composer.startRestartGroup(1187106447);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(requestKeyboardFocus) ? 16384 : 8192;
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(modifier)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 16) != 0) {
                        requestKeyboardFocus = true;
                    }
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1187106447, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.SearchHistoryGrid (SearchHistoryGrid.kt:57)");
                    }
                    if (list.isEmpty()) {
                        List<SearchedAnime> $this$map$iv = list;
                        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            SearchedAnime searched = (SearchedAnime) item$iv$iv;
                            destination$iv$iv.add(new Anime(searched.getAnimeId(), searched.getName(), null, null, searched.getPoster(), null, null, AnimeType.UNKNOWN, AnimeStatus.FINISHED, CollectionsKt.emptyList(), null, 0.0d, null, 0, null, null, CollectionsKt.emptyList(), 0L, null, 0, 786432));
                        }
                        historyAnimes = (List) destination$iv$iv;
                        float gridMin = Dimens.INSTANCE.m1847gridMinSizechRvn1I($composer2, 6);
                        float gridSpacing = Dimens.INSTANCE.m1848gridItemSpacingchRvn1I($composer2, 6);
                        LazyGridState gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
                        Modifier modifier$iv = modifier;
                        int $changed$iv = 14 & ($dirty >> 15);
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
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
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
                        RowScope rowScope = RowScopeInstance.INSTANCE;
                        TextKt.Text-Nvy7gAk("Búsquedas recientes", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), $composer2, 6, 0, 131066);
                        ComposableSingletons$SearchHistoryGridKt composableSingletons$SearchHistoryGridKt = ComposableSingletons$SearchHistoryGridKt.INSTANCE;
                        ButtonKt.TextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$SearchHistoryGridKt.f109lambda$1604718760, $composer2, 805306368 | (14 & ($dirty >> 6)), 510);
                        $composer2.endNode();
                        Modifier modifierDesktopKeyboardScroll = DesktopKeyboardScrollKt.desktopKeyboardScroll(Modifier.Companion, gridState, historyAnimes.size(), requestKeyboardFocus);
                        GridCells adaptive = new GridCells.Adaptive(gridMin, (DefaultConstructorMarker) null);
                        PaddingValues paddingValues2 = PaddingKt.PaddingValues-YgX7TsA$default(Dp.constructor-impl(16.0f), 0.0f, 2, (Object) null);
                        Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(gridSpacing);
                        Arrangement.Vertical vertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(gridSpacing);
                        gridCells = adaptive;
                        modifier2 = modifierDesktopKeyboardScroll;
                        lazyGridState = gridState;
                        paddingValues = paddingValues2;
                        z2 = false;
                        vertical = vertical2;
                        horizontal = horizontal2;
                        flingBehavior = null;
                        z3 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        boolean zChangedInstance = $composer2.changedInstance(historyAnimes);
                        if (($dirty & 112) == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        boolean z6 = zChangedInstance | z4;
                        if (($dirty & 7168) == 2048) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        invalid$iv = z6 | z5;
                        Object it$iv = $composer2.rememberedValue();
                        if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = (v3) -> {
                                return SearchHistoryGrid$lambda$2$1$0(r0, r1, r2, v3);
                            };
                            gridCells = gridCells;
                            modifier2 = modifier2;
                            lazyGridState = lazyGridState;
                            paddingValues = paddingValues;
                            z2 = false;
                            vertical = vertical;
                            horizontal = horizontal;
                            flingBehavior = null;
                            z3 = false;
                            overscrollEffect = null;
                            lazyLayoutCacheWindow = null;
                            $composer2.updateRememberedValue(value$iv);
                            obj = value$iv;
                        } else {
                            obj = it$iv;
                        }
                        LazyGridDslKt.LazyVerticalGrid(gridCells, modifier2, lazyGridState, paddingValues, z2, vertical, horizontal, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 805309440, 0, 1424);
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            boolean z7 = requestKeyboardFocus;
                            Modifier modifier3 = modifier;
                            scopeUpdateScopeEndRestartGroup2.updateScope((v8, v9) -> {
                                return SearchHistoryGrid$lambda$0(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                            });
                            return;
                        }
                        return;
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    boolean z8 = requestKeyboardFocus;
                    Modifier modifier4 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return SearchHistoryGrid$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i4 = $dirty;
            i5 = 196608;
            $dirty = i4 | i5;
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 16) != 0) {
                    requestKeyboardFocus = true;
                }
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1187106447, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.SearchHistoryGrid (SearchHistoryGrid.kt:57)");
                }
                if (list.isEmpty()) {
                    List<SearchedAnime> $this$map$iv2 = list;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    while (r0.hasNext()) {
                        SearchedAnime searched2 = (SearchedAnime) item$iv$iv;
                        destination$iv$iv.add(new Anime(searched2.getAnimeId(), searched2.getName(), null, null, searched2.getPoster(), null, null, AnimeType.UNKNOWN, AnimeStatus.FINISHED, CollectionsKt.emptyList(), null, 0.0d, null, 0, null, null, CollectionsKt.emptyList(), 0L, null, 0, 786432));
                    }
                    historyAnimes = (List) destination$iv$iv;
                    float gridMin2 = Dimens.INSTANCE.m1847gridMinSizechRvn1I($composer2, 6);
                    float gridSpacing2 = Dimens.INSTANCE.m1848gridItemSpacingchRvn1I($composer2, 6);
                    LazyGridState gridState2 = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
                    Modifier modifier$iv3 = modifier;
                    int $changed$iv2 = 14 & ($dirty >> 15);
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, (14 & ($changed$iv2 >> 3)) | (112 & ($changed$iv2 >> 3)));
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
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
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
                    RowScope rowScope2 = RowScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk("Búsquedas recientes", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), $composer2, 6, 0, 131066);
                    ComposableSingletons$SearchHistoryGridKt composableSingletons$SearchHistoryGridKt2 = ComposableSingletons$SearchHistoryGridKt.INSTANCE;
                    ButtonKt.TextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$SearchHistoryGridKt.f109lambda$1604718760, $composer2, 805306368 | (14 & ($dirty >> 6)), 510);
                    $composer2.endNode();
                    Modifier modifierDesktopKeyboardScroll2 = DesktopKeyboardScrollKt.desktopKeyboardScroll(Modifier.Companion, gridState2, historyAnimes.size(), requestKeyboardFocus);
                    GridCells adaptive2 = new GridCells.Adaptive(gridMin2, (DefaultConstructorMarker) null);
                    PaddingValues paddingValues3 = PaddingKt.PaddingValues-YgX7TsA$default(Dp.constructor-impl(16.0f), 0.0f, 2, (Object) null);
                    Arrangement.Horizontal horizontal3 = Arrangement.INSTANCE.spacedBy-0680j_4(gridSpacing2);
                    Arrangement.Vertical vertical3 = Arrangement.INSTANCE.spacedBy-0680j_4(gridSpacing2);
                    gridCells = adaptive2;
                    modifier2 = modifierDesktopKeyboardScroll2;
                    lazyGridState = gridState2;
                    paddingValues = paddingValues3;
                    z2 = false;
                    vertical = vertical3;
                    horizontal = horizontal3;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    boolean zChangedInstance2 = $composer2.changedInstance(historyAnimes);
                    if (($dirty & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z9 = zChangedInstance2 | z4;
                    if (($dirty & 7168) == 2048) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    invalid$iv = z9 | z5;
                    Object it$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv2 = (v3) -> {
                            return SearchHistoryGrid$lambda$2$1$0(r0, r1, r2, v3);
                        };
                        gridCells = gridCells;
                        modifier2 = modifier2;
                        lazyGridState = lazyGridState;
                        paddingValues = paddingValues;
                        z2 = false;
                        vertical = vertical;
                        horizontal = horizontal;
                        flingBehavior = null;
                        z3 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        $composer2.updateRememberedValue(value$iv2);
                        obj = value$iv2;
                    } else {
                        Object value$iv3 = (v3) -> {
                            return SearchHistoryGrid$lambda$2$1$0(r0, r1, r2, v3);
                        };
                        gridCells = gridCells;
                        modifier2 = modifier2;
                        lazyGridState = lazyGridState;
                        paddingValues = paddingValues;
                        z2 = false;
                        vertical = vertical;
                        horizontal = horizontal;
                        flingBehavior = null;
                        z3 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        $composer2.updateRememberedValue(value$iv3);
                        obj = value$iv3;
                    }
                    LazyGridDslKt.LazyVerticalGrid(gridCells, modifier2, lazyGridState, paddingValues, z2, vertical, horizontal, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 805309440, 0, 1424);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        boolean z10 = requestKeyboardFocus;
                        Modifier modifier5 = modifier;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v8, v9) -> {
                            return SearchHistoryGrid$lambda$0(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                        return;
                    }
                    return;
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z11 = requestKeyboardFocus;
                Modifier modifier6 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return SearchHistoryGrid$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 24576;
        $dirty = i2 | i3;
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i4 = $dirty;
                if ($composer2.changed(modifier)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 16) != 0) {
                    requestKeyboardFocus = true;
                }
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1187106447, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.SearchHistoryGrid (SearchHistoryGrid.kt:57)");
                }
                if (list.isEmpty()) {
                    List<SearchedAnime> $this$map$iv3 = list;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                    while (r0.hasNext()) {
                        SearchedAnime searched3 = (SearchedAnime) item$iv$iv;
                        destination$iv$iv.add(new Anime(searched3.getAnimeId(), searched3.getName(), null, null, searched3.getPoster(), null, null, AnimeType.UNKNOWN, AnimeStatus.FINISHED, CollectionsKt.emptyList(), null, 0.0d, null, 0, null, null, CollectionsKt.emptyList(), 0L, null, 0, 786432));
                    }
                    historyAnimes = (List) destination$iv$iv;
                    float gridMin3 = Dimens.INSTANCE.m1847gridMinSizechRvn1I($composer2, 6);
                    float gridSpacing3 = Dimens.INSTANCE.m1848gridItemSpacingchRvn1I($composer2, 6);
                    LazyGridState gridState3 = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
                    Modifier modifier$iv5 = modifier;
                    int $changed$iv3 = 14 & ($dirty >> 15);
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, (14 & ($changed$iv3 >> 3)) | (112 & ($changed$iv3 >> 3)));
                    int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                    Modifier modifier$iv6 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, 54);
                    int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope3 = RowScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk("Búsquedas recientes", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), $composer2, 6, 0, 131066);
                    ComposableSingletons$SearchHistoryGridKt composableSingletons$SearchHistoryGridKt3 = ComposableSingletons$SearchHistoryGridKt.INSTANCE;
                    ButtonKt.TextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$SearchHistoryGridKt.f109lambda$1604718760, $composer2, 805306368 | (14 & ($dirty >> 6)), 510);
                    $composer2.endNode();
                    Modifier modifierDesktopKeyboardScroll3 = DesktopKeyboardScrollKt.desktopKeyboardScroll(Modifier.Companion, gridState3, historyAnimes.size(), requestKeyboardFocus);
                    GridCells adaptive3 = new GridCells.Adaptive(gridMin3, (DefaultConstructorMarker) null);
                    PaddingValues paddingValues4 = PaddingKt.PaddingValues-YgX7TsA$default(Dp.constructor-impl(16.0f), 0.0f, 2, (Object) null);
                    Arrangement.Horizontal horizontal4 = Arrangement.INSTANCE.spacedBy-0680j_4(gridSpacing3);
                    Arrangement.Vertical vertical4 = Arrangement.INSTANCE.spacedBy-0680j_4(gridSpacing3);
                    gridCells = adaptive3;
                    modifier2 = modifierDesktopKeyboardScroll3;
                    lazyGridState = gridState3;
                    paddingValues = paddingValues4;
                    z2 = false;
                    vertical = vertical4;
                    horizontal = horizontal4;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    boolean zChangedInstance3 = $composer2.changedInstance(historyAnimes);
                    if (($dirty & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z12 = zChangedInstance3 | z4;
                    if (($dirty & 7168) == 2048) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    invalid$iv = z12 | z5;
                    Object it$iv3 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv4 = (v3) -> {
                            return SearchHistoryGrid$lambda$2$1$0(r0, r1, r2, v3);
                        };
                        gridCells = gridCells;
                        modifier2 = modifier2;
                        lazyGridState = lazyGridState;
                        paddingValues = paddingValues;
                        z2 = false;
                        vertical = vertical;
                        horizontal = horizontal;
                        flingBehavior = null;
                        z3 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        $composer2.updateRememberedValue(value$iv4);
                        obj = value$iv4;
                    } else {
                        Object value$iv5 = (v3) -> {
                            return SearchHistoryGrid$lambda$2$1$0(r0, r1, r2, v3);
                        };
                        gridCells = gridCells;
                        modifier2 = modifier2;
                        lazyGridState = lazyGridState;
                        paddingValues = paddingValues;
                        z2 = false;
                        vertical = vertical;
                        horizontal = horizontal;
                        flingBehavior = null;
                        z3 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        $composer2.updateRememberedValue(value$iv5);
                        obj = value$iv5;
                    }
                    LazyGridDslKt.LazyVerticalGrid(gridCells, modifier2, lazyGridState, paddingValues, z2, vertical, horizontal, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 805309440, 0, 1424);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        boolean z13 = requestKeyboardFocus;
                        Modifier modifier7 = modifier;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v8, v9) -> {
                            return SearchHistoryGrid$lambda$0(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                        return;
                    }
                    return;
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z14 = requestKeyboardFocus;
                Modifier modifier8 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return SearchHistoryGrid$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i4 = $dirty;
        i5 = 196608;
        $dirty = i4 | i5;
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 16) != 0) {
                requestKeyboardFocus = true;
            }
            if ((i & 32) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1187106447, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.SearchHistoryGrid (SearchHistoryGrid.kt:57)");
            }
            if (list.isEmpty()) {
                List<SearchedAnime> $this$map$iv4 = list;
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                while (r0.hasNext()) {
                    SearchedAnime searched4 = (SearchedAnime) item$iv$iv;
                    destination$iv$iv.add(new Anime(searched4.getAnimeId(), searched4.getName(), null, null, searched4.getPoster(), null, null, AnimeType.UNKNOWN, AnimeStatus.FINISHED, CollectionsKt.emptyList(), null, 0.0d, null, 0, null, null, CollectionsKt.emptyList(), 0L, null, 0, 786432));
                }
                historyAnimes = (List) destination$iv$iv;
                float gridMin4 = Dimens.INSTANCE.m1847gridMinSizechRvn1I($composer2, 6);
                float gridSpacing4 = Dimens.INSTANCE.m1848gridItemSpacingchRvn1I($composer2, 6);
                LazyGridState gridState4 = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
                Modifier modifier$iv7 = modifier;
                int $changed$iv4 = 14 & ($dirty >> 15);
                Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, (14 & ($changed$iv4 >> 3)) | (112 & ($changed$iv4 >> 3)));
                int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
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
                Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                Modifier modifier$iv8 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, 54);
                int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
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
                Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope4 = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("Búsquedas recientes", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), $composer2, 6, 0, 131066);
                ComposableSingletons$SearchHistoryGridKt composableSingletons$SearchHistoryGridKt4 = ComposableSingletons$SearchHistoryGridKt.INSTANCE;
                ButtonKt.TextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$SearchHistoryGridKt.f109lambda$1604718760, $composer2, 805306368 | (14 & ($dirty >> 6)), 510);
                $composer2.endNode();
                Modifier modifierDesktopKeyboardScroll4 = DesktopKeyboardScrollKt.desktopKeyboardScroll(Modifier.Companion, gridState4, historyAnimes.size(), requestKeyboardFocus);
                GridCells adaptive4 = new GridCells.Adaptive(gridMin4, (DefaultConstructorMarker) null);
                PaddingValues paddingValues5 = PaddingKt.PaddingValues-YgX7TsA$default(Dp.constructor-impl(16.0f), 0.0f, 2, (Object) null);
                Arrangement.Horizontal horizontal5 = Arrangement.INSTANCE.spacedBy-0680j_4(gridSpacing4);
                Arrangement.Vertical vertical5 = Arrangement.INSTANCE.spacedBy-0680j_4(gridSpacing4);
                gridCells = adaptive4;
                modifier2 = modifierDesktopKeyboardScroll4;
                lazyGridState = gridState4;
                paddingValues = paddingValues5;
                z2 = false;
                vertical = vertical5;
                horizontal = horizontal5;
                flingBehavior = null;
                z3 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                boolean zChangedInstance4 = $composer2.changedInstance(historyAnimes);
                if (($dirty & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z15 = zChangedInstance4 | z4;
                if (($dirty & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv = z15 | z5;
                Object it$iv4 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv6 = (v3) -> {
                        return SearchHistoryGrid$lambda$2$1$0(r0, r1, r2, v3);
                    };
                    gridCells = gridCells;
                    modifier2 = modifier2;
                    lazyGridState = lazyGridState;
                    paddingValues = paddingValues;
                    z2 = false;
                    vertical = vertical;
                    horizontal = horizontal;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer2.updateRememberedValue(value$iv6);
                    obj = value$iv6;
                } else {
                    Object value$iv7 = (v3) -> {
                        return SearchHistoryGrid$lambda$2$1$0(r0, r1, r2, v3);
                    };
                    gridCells = gridCells;
                    modifier2 = modifier2;
                    lazyGridState = lazyGridState;
                    paddingValues = paddingValues;
                    z2 = false;
                    vertical = vertical;
                    horizontal = horizontal;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer2.updateRememberedValue(value$iv7);
                    obj = value$iv7;
                }
                LazyGridDslKt.LazyVerticalGrid(gridCells, modifier2, lazyGridState, paddingValues, z2, vertical, horizontal, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 805309440, 0, 1424);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    boolean z16 = requestKeyboardFocus;
                    Modifier modifier9 = modifier;
                    scopeUpdateScopeEndRestartGroup2.updateScope((v8, v9) -> {
                        return SearchHistoryGrid$lambda$0(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                    return;
                }
                return;
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z17 = requestKeyboardFocus;
            Modifier modifier10 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return SearchHistoryGrid$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final Unit SearchHistoryGrid$lambda$2$1$0(final List $historyAnimes, final Function1 $onAnimeClick, final Function1 $onRemoveFromHistory, LazyGridScope $this$LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter($this$LazyVerticalGrid, "$this$LazyVerticalGrid");
        final Function2 key$iv = (v0, v1) -> {
            return SearchHistoryGrid$lambda$2$1$0$0(v0, v1);
        };
        $this$LazyVerticalGrid.items($historyAnimes.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.components.SearchHistoryGridKt$SearchHistoryGrid$lambda$2$1$0$$inlined$itemsIndexed$default$1
            private Object invoke(int index) {
                return key$iv.invoke(Integer.valueOf(index), $historyAnimes.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                int iIntValue = ((Number) p1).intValue();
                return key$iv.invoke(Integer.valueOf(iIntValue), $historyAnimes.get(iIntValue));
            }
        } : null, (Function2) null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.components.SearchHistoryGridKt$SearchHistoryGrid$lambda$2$1$0$$inlined$itemsIndexed$default$3
            private Object invoke(int index) {
                $historyAnimes.get(index);
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                $historyAnimes.get(((Number) p1).intValue());
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1942245546, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.components.SearchHistoryGridKt$SearchHistoryGrid$lambda$2$1$0$$inlined$itemsIndexed$default$4
            @FunctionKeyMeta(key = -1942245546, startOffset = 33345, endOffset = 33387)
            @Composable
            private void invoke(LazyGridItemScope $this$items, int it, Composer $composer, int $changed) {
                Object obj;
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1942245546, $dirty, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:721)");
                }
                int $changed2 = (14 & $dirty) | (112 & $dirty);
                Anime anime = (Anime) $historyAnimes.get(it);
                $composer.startReplaceGroup(1361972970);
                Modifier modifier$iv = Modifier.Companion;
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(factory$iv$iv$iv);
                } else {
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                BoxScope $this$SearchHistoryGrid_u24lambda_u242_u241_u240_u241_u240 = BoxScopeInstance.INSTANCE;
                AnimeCardKt.AnimeCard(anime, $onAnimeClick, null, 0.0f, null, $composer, Anime.$stable | (14 & ($changed2 >> 6)), 28);
                boolean invalid$iv = $composer.changed($onRemoveFromHistory) | (((($changed2 & 896) ^ 384) > 256 && $composer.changedInstance(anime)) || ($changed2 & 384) == 256);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (Function0) new SearchHistoryGridKt$SearchHistoryGrid$2$2$1$2$1$1$1($onRemoveFromHistory, anime);
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(PaddingKt.padding-3ABfNKs($this$SearchHistoryGrid_u24lambda_u242_u241_u240_u241_u240.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(4.0f)), Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                ComposableSingletons$SearchHistoryGridKt composableSingletons$SearchHistoryGridKt = ComposableSingletons$SearchHistoryGridKt.INSTANCE;
                IconButtonKt.IconButton((Function0) obj, modifier, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$SearchHistoryGridKt.lambda$1096340596, $composer, 1572864, 60);
                $composer.endNode();
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                Object obj;
                LazyGridItemScope lazyGridItemScope = (LazyGridItemScope) p1;
                int iIntValue = ((Number) p2).intValue();
                Composer composer = (Composer) p3;
                int iIntValue2 = ((Number) p4).intValue();
                int i = iIntValue2;
                if ((iIntValue2 & 6) == 0) {
                    i |= composer.changed(lazyGridItemScope) ? 4 : 2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= composer.changed(iIntValue) ? 32 : 16;
                }
                if (!composer.shouldExecute((i & 147) != 146, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1942245546, i, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:721)");
                    }
                    Object obj2 = $historyAnimes.get(iIntValue);
                    int i2 = (14 & i) | (112 & i);
                    Anime anime = (Anime) obj2;
                    composer.startReplaceGroup(1361972970);
                    Modifier modifier = Modifier.Companion;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifier);
                    Function0 constructor = ComposeUiNode.Companion.getConstructor();
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor);
                    } else {
                        composer.useNode();
                    }
                    Composer composer2 = Updater.constructor-impl(composer);
                    Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer2, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    AnimeCardKt.AnimeCard(anime, $onAnimeClick, null, 0.0f, null, composer, Anime.$stable | (14 & (i2 >> 6)), 28);
                    boolean zChanged = composer.changed($onRemoveFromHistory) | ((((i2 & 896) ^ 384) > 256 && composer.changedInstance(anime)) || (i2 & 384) == 256);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        SearchHistoryGridKt$SearchHistoryGrid$2$2$1$2$1$1$1 searchHistoryGridKt$SearchHistoryGrid$2$2$1$2$1$1$1 = new SearchHistoryGridKt$SearchHistoryGrid$2$2$1$2$1$1$1($onRemoveFromHistory, anime);
                        composer.updateRememberedValue(searchHistoryGridKt$SearchHistoryGrid$2$2$1$2$1$1$1);
                        obj = searchHistoryGridKt$SearchHistoryGrid$2$2$1$2$1$1$1;
                    } else {
                        obj = objRememberedValue;
                    }
                    Modifier modifier2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(PaddingKt.padding-3ABfNKs(boxScope.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(4.0f)), Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                    ComposableSingletons$SearchHistoryGridKt composableSingletons$SearchHistoryGridKt = ComposableSingletons$SearchHistoryGridKt.INSTANCE;
                    IconButtonKt.IconButton((Function0) obj, modifier2, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$SearchHistoryGridKt.lambda$1096340596, composer, 1572864, 60);
                    composer.endNode();
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    private static final Object SearchHistoryGrid$lambda$2$1$0$0(int i, Anime anime) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        return "history_" + anime.getId();
    }
}
