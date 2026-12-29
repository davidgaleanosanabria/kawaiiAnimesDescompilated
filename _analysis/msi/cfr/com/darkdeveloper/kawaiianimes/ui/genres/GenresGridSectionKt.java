/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.FocusableKt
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
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.lazy.LazyDslKt
 *  androidx.compose.foundation.lazy.LazyItemScope
 *  androidx.compose.foundation.lazy.LazyListScope
 *  androidx.compose.foundation.lazy.grid.GridCells
 *  androidx.compose.foundation.lazy.grid.GridCells$Adaptive
 *  androidx.compose.foundation.lazy.grid.LazyGridDslKt
 *  androidx.compose.foundation.lazy.grid.LazyGridItemScope
 *  androidx.compose.foundation.lazy.grid.LazyGridScope
 *  androidx.compose.foundation.lazy.grid.LazyGridState
 *  androidx.compose.foundation.lazy.grid.LazyGridStateKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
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
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextAlign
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
package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import com.darkdeveloper.kawaiianimes.domain.model.GenreKt;
import com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSectionKt$GenresGridSection$lambda$1$0$0$;
import com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSectionKt$GenresGridSection$lambda$2$0$0$;
import com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt;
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

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aG\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\t\u001a?\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\u0013\u00a8\u0006\u0014"}, d2={"GenresGridSection", "", "onGenreClick", "Lkotlin/Function1;", "", "modifier", "Landroidx/compose/ui/Modifier;", "useGrid", "", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "GenreCard", "genre", "Lcom/darkdeveloper/kawaiianimes/domain/model/Genre;", "onClick", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Genre;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nGenresGridSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenresGridSection.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenresGridSectionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n+ 9 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,146:1\n1047#2,6:147\n1047#2,6:191\n1047#2,6:237\n142#3:153\n142#3:186\n142#3:187\n142#3:188\n142#3:189\n142#3:190\n142#3:233\n142#3:234\n142#3:235\n142#3:236\n142#3:247\n142#3:248\n87#4:154\n84#4,9:155\n94#4:200\n87#4:201\n84#4,9:202\n94#4:246\n81#5,6:164\n88#5,6:179\n96#5:199\n81#5,6:211\n88#5,6:226\n96#5:245\n81#5,6:258\n88#5,6:273\n96#5:282\n402#6,9:170\n411#6:185\n412#6,2:197\n402#6,9:217\n411#6:232\n412#6,2:243\n402#6,9:264\n411#6,3:279\n70#7:249\n68#7,8:250\n77#7:283\n669#8,18:284\n169#9,13:302\n*S KotlinDebug\n*F\n+ 1 GenresGridSection.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenresGridSectionKt\n*L\n53#1:147,6\n78#1:191,6\n102#1:237,6\n62#1:153\n69#1:186\n74#1:187\n75#1:188\n76#1:189\n77#1:190\n90#1:233\n97#1:234\n100#1:235\n101#1:236\n127#1:247\n128#1:248\n58#1:154\n58#1:155,9\n58#1:200\n89#1:201\n89#1:202,9\n89#1:246\n58#1:164,6\n58#1:179,6\n58#1:199\n89#1:211,6\n89#1:226,6\n89#1:245\n125#1:258,6\n125#1:273,6\n125#1:282\n58#1:170,9\n58#1:185\n58#1:197,2\n89#1:217,9\n89#1:232\n89#1:243,2\n125#1:264,9\n125#1:279,3\n125#1:249\n125#1:250,8\n125#1:283\n79#1:284,18\n103#1:302,13\n*E\n"})
public final class GenresGridSectionKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1959816316, startOffset=2101, endOffset=4525)
    private static void GenresGridSection(Function1<? super String, Unit> onGenreClick, Modifier modifier, boolean useGrid, Composer $composer, int $changed, int n) {
        void var3_3;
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
                                Intrinsics.checkNotNullParameter(onGenreClick, (String)"onGenreClick");
                                $composer = $composer.startRestartGroup(1959816316);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer.changedInstance(onGenreClick) ? 4 : 2;
                                }
                                if ((n & 2) == 0) break block30;
                                n5 = $dirty;
                                n4 = 48;
                                break block31;
                            }
                            if (($changed & 0x30) != 0) break block32;
                            n5 = $dirty;
                            n4 = $composer.changed((Object)modifier) ? 32 : 16;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 4) == 0) break block33;
                    n3 = $dirty;
                    n2 = 384;
                    break block34;
                }
                if (($changed & 0x180) != 0) break block35;
                n3 = $dirty;
                n2 = $composer.changed(useGrid) ? 256 : 128;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            List list;
            List<Genre> list2;
            Composer $this$cache$iv;
            List<Genre> it$iv;
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 4) != 0) {
                useGrid = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1959816316, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSection (GenresGridSection.kt:51)");
            }
            if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                List<Genre> value$iv = GenreKt.getGeneros();
                $this$cache$iv.updateRememberedValue(value$iv);
                list2 = value$iv;
            } else {
                list2 = it$iv;
            }
            List genres = list = (List)list2;
            if (useGrid) {
                Object object;
                void $this$cache$iv2;
                void $composer2;
                void measurePolicy$iv$iv;
                GridCells factory$iv$iv$iv;
                void modifier$iv$iv;
                $composer.startReplaceGroup(-897325070);
                LazyGridState gridState = LazyGridStateKt.rememberLazyGridState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
                $this$cache$iv = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (long)ColorKt.Color((long)0xFF0F0F0FL), null, (int)2, null), (float)Dp.constructor-impl((float)24.0f), (float)Dp.constructor-impl((float)16.0f));
                Composer $composer$iv = $composer;
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
                verticalArrangement$iv = measurePolicy$iv;
                Composer $composer$iv$iv = $composer$iv;
                int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                Function0 function0 = ComposeUiNode.Companion.getConstructor();
                Composer $composer$iv$iv$iv = $composer$iv$iv;
                if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv.startReusableNode();
                if ($composer$iv$iv$iv.getInserting()) {
                    $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                Composer $composer$iv2 = $composer$iv$iv$iv;
                ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                $this$Layout_u24lambda_u240$iv$iv = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getHeadlineMedium();
                long l = Color.Companion.getWhite-0d7_KjU();
                FontWeight compositeKeyHash$iv$iv22 = FontWeight.Companion.getBold();
                localMap$iv$iv = PaddingKt.padding-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)12.0f), (int)7, null);
                TextKt.Text-Nvy7gAk((String)"G\u00e9neros", (Modifier)localMap$iv$iv, (long)l, null, (long)0L, null, (FontWeight)compositeKeyHash$iv$iv22, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)$this$Layout_u24lambda_u240$iv$iv, (Composer)$composer2, (int)1573302, (int)0, (int)131000);
                $this$Layout_u24lambda_u240$iv$iv = DesktopKeyboardScrollKt.desktopKeyboardScroll$default$199a305c((Modifier)Modifier.Companion, gridState, genres.size(), false, 4);
                GridCells.Adaptive adaptive = new GridCells.Adaptive(Dp.constructor-impl((float)160.0f), null);
                materialized$iv$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
                compositeKeyHash$iv$iv22 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
                localMap$iv$iv = PaddingKt.PaddingValues-a9UjIt4$default((float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)32.0f), (int)7, null);
                GridCells gridCells = (GridCells)adaptive;
                Composer composer = $this$Layout_u24lambda_u240$iv$iv;
                LazyGridState lazyGridState = gridState;
                CompositionLocalMap compositionLocalMap = localMap$iv$iv;
                boolean bl = false;
                Arrangement.Vertical vertical = (Arrangement.Vertical)compositeKeyHash$iv$iv22;
                Arrangement.Horizontal horizontal = (Arrangement.Horizontal)materialized$iv$iv2;
                Object v12 = null;
                boolean bl2 = false;
                Object v14 = null;
                Object v15 = null;
                $this$Layout_u24lambda_u240$iv$iv = $composer2;
                boolean invalid$iv2 = $composer.changedInstance((Object)genres) | ($dirty & 0xE) == 4;
                it$iv = $this$cache$iv2.rememberedValue();
                if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                    compositeKeyHash$iv$iv22 = horizontal;
                    Arrangement.Vertical invalid$iv2 = vertical;
                    it$iv = compositionLocalMap;
                    localMap$iv$iv = lazyGridState;
                    materialized$iv$iv2 = composer;
                    factory$iv$iv$iv = gridCells;
                    genres = arg_0 -> GenresGridSectionKt.GenresGridSection$lambda$1$0$0(genres, onGenreClick, arg_0);
                    gridCells = factory$iv$iv$iv;
                    composer = materialized$iv$iv2;
                    lazyGridState = localMap$iv$iv;
                    compositionLocalMap = it$iv;
                    bl = false;
                    vertical = invalid$iv2;
                    horizontal = compositeKeyHash$iv$iv22;
                    v12 = null;
                    bl2 = false;
                    v14 = null;
                    v15 = null;
                    List value$iv = genres;
                    $this$cache$iv2.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                compositeKeyHash$iv$iv22 = (Function1)object;
                LazyGridDslKt.LazyVerticalGrid((GridCells)gridCells, (Modifier)composer, (LazyGridState)lazyGridState, (PaddingValues)compositionLocalMap, (boolean)bl, (Arrangement.Vertical)vertical, (Arrangement.Horizontal)horizontal, v12, (boolean)bl2, v14, v15, (Function1)compositeKeyHash$iv$iv22, (Composer)$composer2, (int)1772544, (int)0, (int)1936);
                $composer$iv$iv$iv.endNode();
                $composer.endReplaceGroup();
            } else {
                Object object;
                void $composer3;
                void measurePolicy$iv$iv;
                void modifier$iv$iv;
                void modifier$iv;
                Arrangement.HorizontalOrVertical $composer$iv;
                void var6_6;
                $composer.startReplaceGroup(-896070841);
                it$iv = modifier;
                Composer $this$cache$iv2 = $composer;
                int $changed$iv = 0xE & var6_6 >> 3;
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)(0xE & $changed$iv >> 3 | 0x70 & $changed$iv >> 3));
                void localMap$iv$iv = modifier$iv;
                verticalArrangement$iv = measurePolicy$iv;
                void $composer$iv$iv = $composer$iv;
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                Function0 materialized$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                void $composer$iv3 = $composer$iv$iv$iv;
                ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)15.0f)), (Composer)$composer3, (int)6);
                TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer3, 6).getTitleLarge();
                long l = Color.Companion.getWhite-0d7_KjU();
                FontWeight fontWeight = FontWeight.Companion.getBold();
                TextKt.Text-Nvy7gAk((String)"Todos los G\u00e9neros", null, (long)l, null, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer3, (int)1573254, (int)0, (int)131002);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer3, (int)6);
                textStyle = FocusableKt.focusable$default((Modifier)((Modifier)Modifier.Companion), (boolean)false, null, (int)3, null);
                $composer$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
                fontWeight = PaddingKt.PaddingValues-YgX7TsA$default((float)0.0f, (float)Dp.constructor-impl((float)4.0f), (int)1, null);
                TextStyle textStyle2 = textStyle;
                Object v18 = null;
                FontWeight fontWeight2 = fontWeight;
                boolean bl = false;
                Arrangement.Horizontal horizontal = (Arrangement.Horizontal)$composer$iv;
                Object v22 = null;
                Object v23 = null;
                boolean bl3 = false;
                Object v25 = null;
                Object v26 = null;
                $composer$iv = $composer3;
                boolean invalid$iv = $composer.changedInstance((Object)genres) | (var6_6 & 0xE) == 4;
                Object it$iv2 = $this$cache$iv2.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Arrangement.Horizontal horizontal2 = horizontal;
                    fontWeight = fontWeight2;
                    textStyle = textStyle2;
                    Function1 function1 = arg_0 -> GenresGridSectionKt.GenresGridSection$lambda$2$0$0(genres, onGenreClick, arg_0);
                    textStyle2 = textStyle;
                    v18 = null;
                    fontWeight2 = fontWeight;
                    bl = false;
                    horizontal = horizontal2;
                    v22 = null;
                    v23 = null;
                    bl3 = false;
                    v25 = null;
                    v26 = null;
                    Function1 value$iv = function1;
                    $this$cache$iv2.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv2;
                }
                fontWeight = (Function1)object;
                LazyDslKt.LazyRow((Modifier)textStyle2, v18, (PaddingValues)fontWeight2, (boolean)bl, (Arrangement.Horizontal)horizontal, v22, v23, (boolean)bl3, v25, v26, (Function1)fontWeight, (Composer)$composer3, (int)24966, (int)0, (int)1002);
                $composer$iv$iv$iv.endNode();
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_3.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            Function1<? super String, Unit> function1;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> GenresGridSectionKt.GenresGridSection$lambda$3(function1, (Modifier)var1_1, (boolean)var2_2, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1992461126, startOffset=4679, endOffset=5389)
    private static final void GenreCard(Genre genre, Function0<Unit> onClick, Modifier modifier, Composer $composer, int $changed, int n) {
        void var3_3;
        int $dirty2;
        block17: {
            int n2;
            int n3;
            block16: {
                block15: {
                    $composer = $composer.startRestartGroup(1992461126);
                    $dirty2 = $changed;
                    if (($changed & 6) == 0) {
                        $dirty2 |= (($changed & 8) == 0 ? $composer.changed((Object)genre) : $composer.changedInstance((Object)genre)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty2 |= $composer.changedInstance(onClick) ? 32 : 16;
                    }
                    if ((n & 4) == 0) break block15;
                    n3 = $dirty2;
                    n2 = 384;
                    break block16;
                }
                if (($changed & 0x180) != 0) break block17;
                n3 = $dirty2;
                n2 = $composer.changed((Object)modifier) ? 256 : 128;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x93) != 146, $dirty2 & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void contentAlignment$iv;
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1992461126, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.GenreCard (GenresGridSection.kt:123)");
            }
            Modifier modifier2 = new Color[2];
            Modifier $dirty2 = modifier2;
            modifier2[0] = Color.box-impl((long)genre.getColorStart-0d7_KjU());
            $dirty2[1] = Color.box-impl((long)genre.getColorEnd-0d7_KjU());
            $dirty2 = ClickableKt.clickable-oSLSa3U$default((Modifier)BackgroundKt.background$default((Modifier)ClipKt.clip((Modifier)SizeKt.height-3ABfNKs((Modifier)modifier, (float)Dp.constructor-impl((float)60.0f)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f)))), (Brush)Brush.Companion.horizontalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])$dirty2), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (boolean)false, null, null, null, onClick, (int)15, null);
            Object object = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            object = genre.getName();
            int n4 = TextAlign.Companion.getCenter-e0LSkKk();
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getTitleMedium();
            long l = Color.Companion.getWhite-0d7_KjU();
            function0 = FontWeight.Companion.getBold();
            TextKt.Text-Nvy7gAk((String)object, null, (long)l, null, (long)0L, null, (FontWeight)function0, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n4), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer2, (int)0x180180, (int)0, (int)129978);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_3.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            Genre genre2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> GenresGridSectionKt.GenreCard$lambda$1(genre2, (Function0)var1_1, (Modifier)var2_2, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final Object GenresGridSection$lambda$1$0$0$0(Genre it) {
        Genre genre;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return genre.getSlug();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GenresGridSection$lambda$1$0$0(List $genres, Function1 $onGenreClick, LazyGridScope $this$LazyVerticalGrid) {
        void var1_1;
        List list;
        void var3_3;
        List items$iv;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$LazyVerticalGrid, (String)"$this$LazyVerticalGrid");
        Function1 key$iv = GenresGridSectionKt::GenresGridSection$lambda$1$0$0$0;
        Function1 contentType$iv = GenresGridSection$lambda$1$0$0$$inlined$items$default$1.INSTANCE;
        var2_2.items(items$iv.size(), key$iv != null ? (Function1)new Function1<Integer, Object>((Function1)var3_3, items$iv){
            private /* synthetic */ Function1 $key;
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
                return this.$key.invoke(this.$items.get((int)var1_1));
            }
        } : null, null, (Function1)new Function1<Integer, Object>(contentType$iv, items$iv){
            private /* synthetic */ Function1 $contentType;
            private /* synthetic */ List $items;
            {
                void var2_2;
                void var1_1;
                this.$contentType = var1_1;
                this.$items = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                return this.$contentType.invoke(this.$items.get((int)var1_1));
            }
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)-1117249557, (boolean)true, (Object)new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>(list, (Function1)var1_1){
            private /* synthetic */ List $items;
            private /* synthetic */ Function1 $onGenreClick$inlined;
            {
                void var1_1;
                this.$items = var1_1;
                this.$onGenreClick$inlined = function1;
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            @FunctionKeyMeta(key=-1117249557, startOffset=31394, endOffset=31432)
            private void invoke(LazyGridItemScope $this$items2, int it2, Composer $composer, int $changed3) {
                int $dirty = $changed3;
                if (($changed3 & 6) == 0) {
                    $dirty |= $composer.changed((Object)$this$items2) ? 4 : 2;
                }
                if (($changed3 & 0x30) == 0) {
                    $dirty |= $composer.changed(it2) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
                    void var2_4;
                    void var1_2;
                    Object object;
                    void $this$cache$iv;
                    void $changed2;
                    void $composer2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)-1117249557, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:684)");
                    }
                    int $this$items2 = 0xE & $dirty;
                    Composer it2 = $composer;
                    Genre genre = (Genre)this.$items.get(it2);
                    $composer2.startReplaceGroup(-1157801085);
                    Genre genre2 = genre;
                    void $changed3 = $composer2;
                    boolean invalid$iv = $composer2.changed((Object)this.$onGenreClick$inlined) | (($changed2 & 0x70 ^ 0x30) > 32 && $composer2.changedInstance((Object)genre) || ($changed2 & 0x30) == 32);
                    Object it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Genre genre3;
                        genre2 = genre3 = genre2;
                        Function0 value$iv = (Function0)new Function0<Unit>((Function1<? super String, Unit>)this.$onGenreClick$inlined, genre){
                            private /* synthetic */ Function1<String, Unit> $onGenreClick;
                            private /* synthetic */ Genre $genre;
                            {
                                void var2_2;
                                void var1_1;
                                this.$onGenreClick = var1_1;
                                this.$genre = var2_2;
                            }

                            private void invoke() {
                                this.$onGenreClick.invoke((Object)this.$genre.getSlug());
                            }
                        };
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        object = var3_5;
                    } else {
                        object = it$iv;
                    }
                    var3_5 = (Function0)object;
                    GenresGridSectionKt.access$GenreCard(genre2, var3_5, null, (Composer)$composer2, Genre.$stable | 0xE & var1_2 >> 3, 4);
                    var2_4.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        return;
                    }
                } else {
                    var3_5.skipToGroupEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    private static final Object GenresGridSection$lambda$2$0$0$0(Genre it) {
        Genre genre;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return genre.getSlug();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GenresGridSection$lambda$2$0$0(List $genres, Function1 $onGenreClick, LazyListScope $this$LazyRow) {
        void var1_1;
        List list;
        void var3_3;
        List items$iv;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$LazyRow, (String)"$this$LazyRow");
        Function1 key$iv = GenresGridSectionKt::GenresGridSection$lambda$2$0$0$0;
        Function1 contentType$iv = GenresGridSection$lambda$2$0$0$$inlined$items$default$1.INSTANCE;
        var2_2.items(items$iv.size(), key$iv != null ? (Function1)new Function1<Integer, Object>((Function1)var3_3, items$iv){
            private /* synthetic */ Function1 $key;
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
                return this.$key.invoke(this.$items.get((int)var1_1));
            }
        } : null, (Function1)new Function1<Integer, Object>(contentType$iv, items$iv){
            private /* synthetic */ Function1 $contentType;
            private /* synthetic */ List $items;
            {
                void var2_2;
                void var1_1;
                this.$contentType = var1_1;
                this.$items = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                return this.$contentType.invoke(this.$items.get((int)var1_1));
            }
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)802480018, (boolean)true, (Object)new Function4<LazyItemScope, Integer, Composer, Integer, Unit>(list, (Function1)var1_1){
            private /* synthetic */ List $items;
            private /* synthetic */ Function1 $onGenreClick$inlined;
            {
                void var1_1;
                this.$items = var1_1;
                this.$onGenreClick$inlined = function1;
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            @FunctionKeyMeta(key=802480018, startOffset=8961, endOffset=8999)
            private void invoke(LazyItemScope $this$items2, int it2, Composer $composer, int $changed3) {
                int $dirty = $changed3;
                if (($changed3 & 6) == 0) {
                    $dirty |= $composer.changed((Object)$this$items2) ? 4 : 2;
                }
                if (($changed3 & 0x30) == 0) {
                    $dirty |= $composer.changed(it2) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
                    void var2_4;
                    void var1_2;
                    Object object;
                    void $this$cache$iv;
                    void $changed2;
                    void $composer2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)802480018, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                    }
                    int $this$items2 = 0xE & $dirty;
                    Composer it2 = $composer;
                    Genre genre = (Genre)this.$items.get(it2);
                    $composer2.startReplaceGroup(42395669);
                    Genre genre2 = genre;
                    void $changed3 = $composer2;
                    boolean invalid$iv = $composer2.changed((Object)this.$onGenreClick$inlined) | (($changed2 & 0x70 ^ 0x30) > 32 && $composer2.changedInstance((Object)genre) || ($changed2 & 0x30) == 32);
                    Object it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Genre genre3;
                        genre2 = genre3 = genre2;
                        Function0 value$iv = (Function0)new Function0<Unit>((Function1<? super String, Unit>)this.$onGenreClick$inlined, genre){
                            private /* synthetic */ Function1<String, Unit> $onGenreClick;
                            private /* synthetic */ Genre $genre;
                            {
                                void var2_2;
                                void var1_1;
                                this.$onGenreClick = var1_1;
                                this.$genre = var2_2;
                            }

                            private void invoke() {
                                this.$onGenreClick.invoke((Object)this.$genre.getSlug());
                            }
                        };
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        object = var3_5;
                    } else {
                        object = it$iv;
                    }
                    var3_5 = (Function0)object;
                    GenresGridSectionKt.access$GenreCard(genre2, var3_5, SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)160.0f)), (Composer)$composer2, 0x180 | 0xE & var1_2 >> 3, 0);
                    var2_4.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        return;
                    }
                } else {
                    var3_5.skipToGroupEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GenresGridSection$lambda$3(Function1 $onGenreClick, Modifier $modifier, boolean $useGrid, int $$changed, int $$default, Composer $composer, int $force) {
        block35: {
            boolean bl;
            Modifier modifier;
            int n;
            Function1 function1;
            Composer composer;
            int n2;
            int n3;
            block34: {
                int n4;
                int n5;
                block33: {
                    block32: {
                        block31: {
                            int n6;
                            int n7;
                            block30: {
                                block29: {
                                    void var3_3;
                                    n3 = $$default;
                                    n2 = RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1));
                                    composer = $composer;
                                    function1 = $onGenreClick;
                                    Intrinsics.checkNotNullParameter((Object)function1, (String)"onGenreClick");
                                    composer = composer.startRestartGroup(1959816316);
                                    n = n2;
                                    if ((n2 & 6) == 0) {
                                        n |= composer.changedInstance((Object)function1) ? 4 : 2;
                                    }
                                    if ((n3 & 2) == 0) break block29;
                                    n7 = n;
                                    n6 = 48;
                                    break block30;
                                }
                                if ((n2 & 0x30) != 0) break block31;
                                n7 = n;
                                n6 = composer.changed((Object)modifier) ? 32 : 16;
                            }
                            n = n7 | n6;
                        }
                        if ((n3 & 4) == 0) break block32;
                        n5 = n;
                        n4 = 384;
                        break block33;
                    }
                    if ((n2 & 0x180) != 0) break block34;
                    n5 = n;
                    n4 = composer.changed(bl) ? 256 : 128;
                }
                n = n5 | n4;
            }
            if (composer.shouldExecute((n & 0x93) != 146, n & 1)) {
                Alignment.Horizontal horizontal;
                Alignment.Horizontal horizontal2;
                Composer composer2;
                Alignment.Horizontal horizontal3;
                if ((n3 & 2) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if ((n3 & 4) != 0) {
                    bl = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)1959816316, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSection (GenresGridSection.kt:51)");
                }
                if ((horizontal3 = (composer2 = composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                    horizontal2 = GenreKt.getGeneros();
                    composer2.updateRememberedValue(horizontal2);
                    horizontal = horizontal2;
                } else {
                    horizontal = horizontal3;
                }
                Object object = (List)horizontal;
                List list = object;
                if (bl) {
                    Object object2;
                    composer.startReplaceGroup(-897325070);
                    object = LazyGridStateKt.rememberLazyGridState((int)0, (int)0, (Composer)composer, (int)0, (int)3);
                    composer2 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (long)ColorKt.Color((long)0xFF0F0F0FL), null, (int)2, null), (float)Dp.constructor-impl((float)24.0f), (float)Dp.constructor-impl((float)16.0f));
                    horizontal3 = composer;
                    horizontal2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontal4 = Alignment.Companion.getStart();
                    Object object3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)horizontal2, (Alignment.Horizontal)horizontal4, (Composer)horizontal3, (int)0);
                    horizontal2 = object3;
                    horizontal4 = horizontal3;
                    int n8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)horizontal4, (int)0));
                    object3 = horizontal4.getCurrentCompositionLocalMap();
                    Modifier modifier2 = ComposedModifierKt.materializeModifier((Composer)horizontal4, (Modifier)composer2);
                    Function0 function0 = ComposeUiNode.Companion.getConstructor();
                    composer2 = horizontal4;
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(function0);
                    } else {
                        composer2.useNode();
                    }
                    horizontal4 = Updater.constructor-impl((Composer)composer2);
                    Updater.set-impl((Composer)horizontal4, (Object)horizontal2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)horizontal4, (Object)object3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)horizontal4, (Object)n8, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)horizontal4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)horizontal4, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetModifier());
                    horizontal2 = composer2;
                    ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                    horizontal4 = MaterialTheme.INSTANCE.getTypography((Composer)horizontal2, 6).getHeadlineMedium();
                    long l = Color.Companion.getWhite-0d7_KjU();
                    FontWeight fontWeight = FontWeight.Companion.getBold();
                    object3 = PaddingKt.padding-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)12.0f), (int)7, null);
                    TextKt.Text-Nvy7gAk((String)"G\u00e9neros", (Modifier)object3, (long)l, null, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)horizontal4, (Composer)horizontal2, (int)1573302, (int)0, (int)131000);
                    horizontal4 = DesktopKeyboardScrollKt.desktopKeyboardScroll$default$199a305c((Modifier)Modifier.Companion, (LazyGridState)object, list.size(), false, 4);
                    GridCells.Adaptive adaptive = new GridCells.Adaptive(Dp.constructor-impl((float)160.0f), null);
                    modifier2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
                    fontWeight = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
                    object3 = PaddingKt.PaddingValues-a9UjIt4$default((float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)32.0f), (int)7, null);
                    GridCells gridCells = (GridCells)adaptive;
                    Alignment.Horizontal horizontal5 = horizontal4;
                    List list2 = object;
                    Object object4 = object3;
                    boolean bl2 = false;
                    Arrangement.Vertical vertical = (Arrangement.Vertical)fontWeight;
                    Arrangement.Horizontal horizontal6 = (Arrangement.Horizontal)modifier2;
                    Object v12 = null;
                    boolean bl3 = false;
                    Object v14 = null;
                    Object v15 = null;
                    horizontal4 = horizontal2;
                    n = composer.changedInstance((Object)list) | ((n & 0xE) == 4 ? 1 : 0);
                    object = horizontal4.rememberedValue();
                    if (n != 0 || object == Composer.Companion.getEmpty()) {
                        fontWeight = horizontal6;
                        Object object5 = vertical;
                        object = object4;
                        object3 = list2;
                        modifier2 = horizontal5;
                        function0 = gridCells;
                        list = arg_0 -> GenresGridSectionKt.GenresGridSection$lambda$1$0$0(list, function1, arg_0);
                        gridCells = function0;
                        horizontal5 = modifier2;
                        list2 = object3;
                        object4 = object;
                        bl2 = false;
                        vertical = object5;
                        horizontal6 = fontWeight;
                        v12 = null;
                        bl3 = false;
                        v14 = null;
                        v15 = null;
                        object5 = list;
                        horizontal4.updateRememberedValue(object5);
                        object2 = object5;
                    } else {
                        object2 = object;
                    }
                    fontWeight = (Function1)object2;
                    LazyGridDslKt.LazyVerticalGrid((GridCells)gridCells, (Modifier)horizontal5, (LazyGridState)list2, (PaddingValues)object4, (boolean)bl2, (Arrangement.Vertical)vertical, (Arrangement.Horizontal)horizontal6, v12, (boolean)bl3, v14, v15, (Function1)fontWeight, (Composer)horizontal2, (int)1772544, (int)0, (int)1936);
                    composer2.endNode();
                    composer.endReplaceGroup();
                } else {
                    Object object6;
                    composer.startReplaceGroup(-896070841);
                    object = modifier;
                    Composer composer3 = composer;
                    int n9 = 0xE & n >> 3;
                    composer2 = Arrangement.INSTANCE.getTop();
                    horizontal2 = Alignment.Companion.getStart();
                    horizontal2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)composer2, (Alignment.Horizontal)horizontal2, (Composer)composer3, (int)(0xE & n9 >> 3 | 0x70 & n9 >> 3));
                    List list3 = object;
                    composer2 = horizontal2;
                    horizontal2 = composer3;
                    int n10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)horizontal2, (int)0));
                    CompositionLocalMap compositionLocalMap = horizontal2.getCurrentCompositionLocalMap();
                    list3 = ComposedModifierKt.materializeModifier((Composer)horizontal2, (Modifier)list3);
                    Function0 function0 = ComposeUiNode.Companion.getConstructor();
                    Alignment.Horizontal horizontal7 = horizontal2;
                    if (!(horizontal7.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    horizontal7.startReusableNode();
                    if (horizontal7.getInserting()) {
                        horizontal7.createNode(function0);
                    } else {
                        horizontal7.useNode();
                    }
                    horizontal2 = Updater.constructor-impl((Composer)horizontal7);
                    Updater.set-impl((Composer)horizontal2, (Object)composer2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)horizontal2, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)horizontal2, (Object)n10, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)horizontal2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)horizontal2, (Object)list3, (Function2)ComposeUiNode.Companion.getSetModifier());
                    Alignment.Horizontal horizontal8 = horizontal7;
                    ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                    SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)15.0f)), (Composer)horizontal8, (int)6);
                    composer2 = MaterialTheme.INSTANCE.getTypography((Composer)horizontal8, 6).getTitleLarge();
                    long l = Color.Companion.getWhite-0d7_KjU();
                    compositionLocalMap = FontWeight.Companion.getBold();
                    TextKt.Text-Nvy7gAk((String)"Todos los G\u00e9neros", null, (long)l, null, (long)0L, null, (FontWeight)compositionLocalMap, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)composer2, (Composer)horizontal8, (int)1573254, (int)0, (int)131002);
                    SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)horizontal8, (int)6);
                    composer2 = FocusableKt.focusable$default((Modifier)((Modifier)Modifier.Companion), (boolean)false, null, (int)3, null);
                    composer3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
                    compositionLocalMap = PaddingKt.PaddingValues-YgX7TsA$default((float)0.0f, (float)Dp.constructor-impl((float)4.0f), (int)1, null);
                    Composer composer4 = composer2;
                    Object v18 = null;
                    CompositionLocalMap compositionLocalMap2 = compositionLocalMap;
                    boolean bl4 = false;
                    Arrangement.Horizontal horizontal9 = (Arrangement.Horizontal)composer3;
                    Object v22 = null;
                    Object v23 = null;
                    boolean bl5 = false;
                    Object v25 = null;
                    Object v26 = null;
                    composer3 = horizontal8;
                    boolean bl6 = composer.changedInstance((Object)list) | (n & 0xE) == 4;
                    Object object7 = composer3.rememberedValue();
                    if (bl6 || object7 == Composer.Companion.getEmpty()) {
                        Arrangement.Horizontal horizontal10 = horizontal9;
                        compositionLocalMap = compositionLocalMap2;
                        composer2 = composer4;
                        Function1 function12 = arg_0 -> GenresGridSectionKt.GenresGridSection$lambda$2$0$0(list, function1, arg_0);
                        composer4 = composer2;
                        v18 = null;
                        compositionLocalMap2 = compositionLocalMap;
                        bl4 = false;
                        horizontal9 = horizontal10;
                        v22 = null;
                        v23 = null;
                        bl5 = false;
                        v25 = null;
                        v26 = null;
                        function0 = function12;
                        composer3.updateRememberedValue((Object)function0);
                        object6 = function0;
                    } else {
                        object6 = object7;
                    }
                    compositionLocalMap = (Function1)object6;
                    LazyDslKt.LazyRow((Modifier)composer4, v18, (PaddingValues)compositionLocalMap2, (boolean)bl4, (Arrangement.Horizontal)horizontal9, v22, v23, (boolean)bl5, v25, v26, (Function1)compositionLocalMap, (Composer)horizontal8, (int)24966, (int)0, (int)1002);
                    horizontal7.endNode();
                    composer.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block35;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> GenresGridSectionKt.GenresGridSection$lambda$3(function1, modifier, bl, n2, n3, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GenreCard$lambda$1(Genre $genre, Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        GenresGridSectionKt.GenreCard($genre, (Function0<Unit>)var1_1, (Modifier)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$GenreCard(Genre genre, Function0 onClick, Modifier modifier, Composer $composer, int $changed, int $default) {
        void var3_3;
        void var2_2;
        void var1_1;
        GenresGridSectionKt.GenreCard(genre, (Function0<Unit>)var1_1, (Modifier)var2_2, (Composer)var3_3, $changed, $default);
    }
}

