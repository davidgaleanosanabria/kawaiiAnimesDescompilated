/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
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
 *  androidx.compose.foundation.lazy.grid.GridCells$Fixed
 *  androidx.compose.foundation.lazy.grid.GridItemSpan
 *  androidx.compose.foundation.lazy.grid.LazyGridDslKt
 *  androidx.compose.foundation.lazy.grid.LazyGridItemScope
 *  androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope
 *  androidx.compose.foundation.lazy.grid.LazyGridScope
 *  androidx.compose.foundation.lazy.grid.LazyGridSpanKt
 *  androidx.compose.foundation.lazy.grid.LazyGridState
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.CloseKt
 *  androidx.compose.material3.IconButtonKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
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
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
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
import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridSpanKt;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.browse.ResultCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import com.darkdeveloper.kawaiianimes.ui.search.SearchContent;
import com.darkdeveloper.kawaiianimes.ui.search.SearchItem;
import com.darkdeveloper.kawaiianimes.ui.search.SearchResultsSectionKt$SearchGrid$lambda$0$0$0$;
import com.darkdeveloper.kawaiianimes.ui.search.SearchSection;
import com.darkdeveloper.kawaiianimes.ui.search.SectionKind;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000n\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u001a`\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u00072\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n\u00a2\u0006\u0002\b\u000bH\u0001b\u0002\b\u000bb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\f\u001a\u009d\u0001\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u001a2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00010\u001a2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u001a2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u0010 \u001a\u00020!H\u0001b\u0002\b\u000bb\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u00a2\u0006\u0002\u0010\"\u001a\"\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u00072\u0006\u0010'\u001a\u00020(H\u0002\u001a1\u0010)\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\u00032\b\b\u0002\u0010+\u001a\u00020\u0018H\u0001b\u0002\b\u000bb\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u00a2\u0006\u0002\u0010,\u001a=\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0001b\u0002\b\u000bb\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u00a2\u0006\u0002\u00100\u00a8\u00061"}, d2={"SearchSectionHeader", "", "title", "", "count", "", "hints", "", "Lkotlin/Pair;", "trailing", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;ILjava/util/List;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "SearchGrid", "content", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;", "columns", "gridState", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "focusedKey", "cardsFocused", "", "onFocus", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchItem;", "onClick", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onRemoveFromHistory", "onClearHistory", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;ILandroidx/compose/foundation/lazy/grid/LazyGridState;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "sectionHints", "kind", "Lcom/darkdeveloper/kawaiianimes/ui/search/SectionKind;", "SearchMessage", "text", "loading", "(Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "HeaderAction", "label", "hint", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nSearchResultsSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchResultsSection.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchResultsSectionKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n*L\n1#1,168:1\n142#2:169\n142#2:170\n142#2:199\n154#2:206\n154#2:207\n154#2:208\n142#2:209\n142#2:247\n142#2:281\n142#2:296\n142#2:297\n99#3,6:171\n106#3:205\n99#3,6:298\n106#3:329\n81#4,6:177\n88#4,6:192\n96#4:204\n81#4,6:225\n88#4,6:240\n81#4,6:259\n88#4,6:274\n96#4:284\n96#4:288\n81#4,6:304\n88#4,6:319\n96#4:328\n402#5,9:183\n411#5:198\n412#5,2:202\n402#5,9:231\n411#5:246\n402#5,9:265\n411#5:280\n412#5,2:282\n412#5,2:286\n402#5,9:310\n411#5,3:325\n2199#6,2:200\n2208#6,2:330\n2210#6:350\n1047#7,6:210\n1047#7,6:290\n70#8:216\n68#8,8:217\n77#8:289\n87#9:248\n83#9,10:249\n94#9:285\n669#10,18:332\n*S KotlinDebug\n*F\n+ 1 SearchResultsSection.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchResultsSectionKt\n*L\n47#1:169\n48#1:170\n57#1:199\n84#1:206\n85#1:207\n86#1:208\n86#1:209\n144#1:247\n146#1:281\n160#1:296\n161#1:297\n46#1:171,6\n46#1:205\n155#1:298,6\n155#1:329\n46#1:177,6\n46#1:192,6\n46#1:204\n138#1:225,6\n138#1:240,6\n142#1:259,6\n142#1:274,6\n142#1:284\n138#1:288\n155#1:304,6\n155#1:319,6\n155#1:328\n46#1:183,9\n46#1:198\n46#1:202,2\n138#1:231,9\n138#1:246\n142#1:265,9\n142#1:280\n142#1:282,2\n138#1:286,2\n155#1:310,9\n155#1:325,3\n61#1:200,2\n89#1:330,2\n89#1:350\n88#1:210,6\n159#1:290,6\n138#1:216\n138#1:217,8\n138#1:289\n142#1:248\n142#1:249,10\n142#1:285\n102#1:332,18\n*E\n"})
public final class SearchResultsSectionKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=908089080, startOffset=2091, endOffset=3082)
    private static void SearchSectionHeader(String title, int count, List<Pair<String, String>> hints, Function2<? super Composer, ? super Integer, Unit> trailing, Composer $composer, int $changed, int n) {
        int $dirty2;
        block21: {
            int n2;
            int n3;
            block20: {
                block19: {
                    Intrinsics.checkNotNullParameter((Object)title, (String)"title");
                    Intrinsics.checkNotNullParameter(hints, (String)"hints");
                    $composer = $composer.startRestartGroup(908089080);
                    $dirty2 = $changed;
                    if (($changed & 6) == 0) {
                        $dirty2 |= $composer.changed((Object)title) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty2 |= $composer.changed(count) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty2 |= (($changed & 0x200) == 0 ? $composer.changed(hints) : $composer.changedInstance(hints)) ? 256 : 128;
                    }
                    if ((n & 8) == 0) break block19;
                    n3 = $dirty2;
                    n2 = 3072;
                    break block20;
                }
                if (($changed & 0xC00) != 0) break block21;
                n3 = $dirty2;
                n2 = $composer.changedInstance(trailing) ? 2048 : 1024;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x493) != 1170, $dirty2 & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if ((n & 8) != 0) {
                trailing = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)908089080, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.SearchSectionHeader (SearchResultsSection.kt:44)");
            }
            Modifier modifier = PaddingKt.padding-qDBjuR0$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)0.0f, (float)Dp.constructor-impl((float)6.0f), (float)0.0f, (float)0.0f, (int)13, null);
            Object object = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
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
            RowScope $this$SearchSectionHeader_u24lambda_u240 = (RowScope)RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)title, null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)20), null, (FontWeight)FontWeight.Companion.getExtraBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty2), (int)0, (int)262058);
            Object object2 = String.valueOf(count);
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l2 = TextUnitKt.getSp((int)12);
            FontWeight fontWeight = FontWeight.Companion.getBold();
            $this$Layout_u24lambda_u240$iv$iv = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)10.0f), (float)Dp.constructor-impl((float)3.0f));
            TextKt.Text-Nvy7gAk((String)object2, (Modifier)$this$Layout_u24lambda_u240$iv$iv, (long)l, null, (long)l2, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)262056);
            if (trailing == null) {
                $composer2.startReplaceGroup(608351781);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1128002908);
                trailing.invoke((Object)$composer2, (Object)(0xE & $dirty2 >> 9));
                $composer2.endReplaceGroup();
            }
            BoxKt.Box((Modifier)RowScope.weight$default((RowScope)$this$SearchSectionHeader_u24lambda_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer2, (int)0);
            $composer2.startReplaceGroup(1128004849);
            object2 = hints;
            object = object2.iterator();
            while (object.hasNext()) {
                Object $dirty2 = object.next();
                $dirty2 = (Pair)$dirty2;
                String key = (String)$dirty2.component1();
                String label = (String)$dirty2.component2();
                KeyCapKt.KeyCap(key, null, 11.0f, (Composer)$composer2, 384, 2);
                TextKt.Text-Nvy7gAk((String)label, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24960, (int)0, (int)262122);
            }
            $composer2.endReplaceGroup();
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
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchResultsSectionKt.SearchSectionHeader$lambda$1(string2, (int)var1_1, (List)var2_2, (Function2)var3_3, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1754398633, startOffset=3105, endOffset=5664)
    public static final void SearchGrid(SearchContent content, int columns, LazyGridState gridState, String focusedKey, boolean cardsFocused, Function1<? super SearchItem, Unit> onFocus, Function1<? super Anime, Unit> onClick, Function1<? super SearchItem, Unit> onRemoveFromHistory, Function0<Unit> onClearHistory, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block23: {
            int n2;
            int n3;
            block22: {
                block21: {
                    Intrinsics.checkNotNullParameter((Object)content, (String)"content");
                    Intrinsics.checkNotNullParameter((Object)gridState, (String)"gridState");
                    Intrinsics.checkNotNullParameter(onFocus, (String)"onFocus");
                    Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                    Intrinsics.checkNotNullParameter(onRemoveFromHistory, (String)"onRemoveFromHistory");
                    Intrinsics.checkNotNullParameter(onClearHistory, (String)"onClearHistory");
                    $composer = $composer.startRestartGroup(-1754398633);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)content) : $composer.changedInstance((Object)content)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(columns) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed((Object)gridState) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changed((Object)focusedKey) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changed(cardsFocused) ? 16384 : 8192;
                    }
                    if (($changed & 0x30000) == 0) {
                        $dirty |= $composer.changedInstance(onFocus) ? 131072 : 65536;
                    }
                    if (($changed & 0x180000) == 0) {
                        $dirty |= $composer.changedInstance(onClick) ? 0x100000 : 524288;
                    }
                    if (($changed & 0xC00000) == 0) {
                        $dirty |= $composer.changedInstance(onRemoveFromHistory) ? 0x800000 : 0x400000;
                    }
                    if (($changed & 0x6000000) == 0) {
                        $dirty |= $composer.changedInstance(onClearHistory) ? 0x4000000 : 0x2000000;
                    }
                    if ((n & 0x200) == 0) break block21;
                    n3 = $dirty;
                    n2 = 0x30000000;
                    break block22;
                }
                if (($changed & 0x30000000) != 0) break block23;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 0x20000000 : 0x10000000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12492493) != 306783378, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            if ((n & 0x200) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1754398633, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.SearchGrid (SearchResultsSection.kt:79)");
            }
            GridCells.Fixed fixed = new GridCells.Fixed(columns);
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)18.0f));
            Arrangement.HorizontalOrVertical horizontalOrVertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)18.0f));
            PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA((float)Dp.constructor-impl((float)36.0f), (float)Dp.constructor-impl((float)20.0f));
            Modifier modifier2 = SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null);
            GridCells gridCells = (GridCells)fixed;
            Object object2 = modifier2;
            LazyGridState lazyGridState = gridState;
            PaddingValues paddingValues2 = paddingValues;
            boolean bl = false;
            Arrangement.Vertical vertical = (Arrangement.Vertical)horizontalOrVertical2;
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)horizontalOrVertical;
            Object v9 = null;
            boolean bl2 = false;
            Object v11 = null;
            Object v12 = null;
            fixed = $composer;
            boolean invalid$iv2 = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)content)) | ($dirty & 0xE000000) == 0x4000000 | ($dirty & 0xE000) == 16384 | ($dirty & 0x1C00) == 2048 | ($dirty & 0x70000) == 131072 | ($dirty & 0x380000) == 0x100000 | ($dirty & 0x1C00000) == 0x800000;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                Arrangement.Horizontal horizontal2 = horizontal;
                Arrangement.Vertical vertical2 = vertical;
                modifier2 = paddingValues2;
                paddingValues = lazyGridState;
                it$iv = object2;
                GridCells invalid$iv2 = gridCells;
                Function1 function1 = arg_0 -> SearchResultsSectionKt.SearchGrid$lambda$0$0(content, onClearHistory, cardsFocused, focusedKey, onFocus, onClick, onRemoveFromHistory, arg_0);
                gridCells = invalid$iv2;
                object2 = it$iv;
                lazyGridState = paddingValues;
                paddingValues2 = modifier2;
                bl = false;
                vertical = vertical2;
                horizontal = horizontal2;
                v9 = null;
                bl2 = false;
                v11 = null;
                v12 = null;
                Function1 value$iv = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            fixed = (Function1)object;
            LazyGridDslKt.LazyVerticalGrid((GridCells)gridCells, (Modifier)object2, (LazyGridState)lazyGridState, (PaddingValues)paddingValues2, (boolean)bl, (Arrangement.Vertical)vertical, (Arrangement.Horizontal)horizontal, v9, (boolean)bl2, v11, v12, (Function1)fixed, (Composer)$composer, (int)(0x1B0C00 | 0x380 & $dirty), (int)0, (int)1936);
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
            SearchContent searchContent;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchResultsSectionKt.SearchGrid$lambda$1(searchContent, (int)var1_1, (LazyGridState)var2_2, (String)var3_3, cardsFocused, onFocus, onClick, onRemoveFromHistory, onClearHistory, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final List<Pair<String, String>> sectionHints(SectionKind kind) {
        SectionKind sectionKind;
        List list;
        List $this$sectionHints_u24lambda_u240 = list = CollectionsKt.createListBuilder();
        list.add(TuplesKt.to((Object)"\u2191\u2193\u2190\u2192", (Object)"mover"));
        $this$sectionHints_u24lambda_u240.add(TuplesKt.to((Object)"\u21b5", (Object)"abrir"));
        if (sectionKind == SectionKind.History) {
            void var2_2;
            var2_2.add(TuplesKt.to((Object)"Supr", (Object)"quitar"));
        }
        return CollectionsKt.build((List)list);
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1589338787, startOffset=5888, endOffset=6483)
    public static final void SearchMessage(String text, boolean loading, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty;
        block21: {
            int n2;
            int n3;
            block20: {
                block19: {
                    Intrinsics.checkNotNullParameter((Object)text, (String)"text");
                    $composer = $composer.startRestartGroup(-1589338787);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)text) ? 4 : 2;
                    }
                    if ((n & 2) == 0) break block19;
                    n3 = $dirty;
                    n2 = 48;
                    break block20;
                }
                if (($changed & 0x30) != 0) break block21;
                n3 = $dirty;
                n2 = $composer.changed(loading) ? 32 : 16;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Alignment.Horizontal measurePolicy$iv$iv;
            void modifier$iv$iv;
            void contentAlignment$iv;
            if ((n & 2) != 0) {
                loading = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1589338787, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.SearchMessage (SearchResultsSection.kt:136)");
            }
            Modifier modifier = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Alignment alignment = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            if (loading) {
                $composer.startReplaceGroup(198508761);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(null, (long)Color.Companion.getWhite-0d7_KjU(), (float)0.0f, (long)0L, (int)0, (float)0.0f, (Composer)$composer, (int)48, (int)61);
                $composer.endReplaceGroup();
            } else {
                void $composer2;
                void measurePolicy$iv$iv2;
                void modifier$iv$iv2;
                void horizontalAlignment$iv;
                void verticalArrangement$iv;
                $composer.startReplaceGroup(198605915);
                measurePolicy$iv$iv = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical compositeKeyHash$iv$iv2 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
                localMap$iv$iv = measurePolicy$iv$iv;
                void $composer$iv3 = $composer;
                Modifier modifier$iv = (Modifier)Modifier.Companion;
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv3, (int)54);
                void $composer$iv$iv2 = $composer$iv3;
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
                Function0 function02 = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv2 = $composer$iv$iv2;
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
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                void $composer$iv4 = $composer$iv$iv$iv2;
                ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                StateMascotKt.StateMascot-6a0pyJM(StateMascotPose.Search, null, Dp.constructor-impl((float)136.0f), (Composer)$composer2, 390, 2);
                TextKt.Text-Nvy7gAk((String)text, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)16), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x6180 | 0xE & $dirty), (int)0, (int)262122);
                $composer$iv$iv$iv2.endNode();
                $composer.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchResultsSectionKt.SearchMessage$lambda$1(string2, (boolean)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1528756800, startOffset=6506, endOffset=7190)
    private static void HeaderAction(String label, String hint, Function0<Unit> onClick, Composer $composer, int $changed) {
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)label, (String)"label");
        Intrinsics.checkNotNullParameter((Object)hint, (String)"hint");
        Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
        $composer = $composer.startRestartGroup(-1528756800);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)label) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)hint) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            MutableInteractionSource mutableInteractionSource;
            MutableInteractionSource value$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1528756800, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.HeaderAction (SearchResultsSection.kt:153)");
            }
            Object object = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            Composer $this$cache$iv322 = $composer;
            Object it$iv = $this$cache$iv322.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object;
                object = it$iv;
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv322.updateRememberedValue((Object)value$iv);
                mutableInteractionSource = value$iv;
            } else {
                mutableInteractionSource = value$iv;
            }
            MutableInteractionSource mutableInteractionSource2 = mutableInteractionSource;
            value$iv = ClickableKt.clickable-O2vRcR0$default((Modifier)object, (MutableInteractionSource)mutableInteractionSource2, null, (boolean)false, null, null, onClick, (int)28, null);
            float f = Dp.constructor-impl((float)12.0f);
            float $this$cache$iv322 = Dp.constructor-impl((float)8.0f);
            float f2 = Dp.constructor-impl((float)5.0f);
            float f3 = Dp.constructor-impl((float)5.0f);
            value$iv = PaddingKt.padding-qDBjuR0((Modifier)value$iv, (float)f, (float)f2, (float)$this$cache$iv322, (float)f3);
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Alignment.Vertical $this$cache$iv322 = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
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
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)label, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, (FontWeight)FontWeight.Companion.getSemiBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty), (int)0, (int)262058);
            KeyCapKt.KeyCap(hint, null, 10.0f, (Composer)$composer2, 0x180 | 0xE & $dirty >> 3, 2);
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
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchResultsSectionKt.HeaderAction$lambda$2(string2, (String)var1_1, (Function0)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SearchSectionHeader$lambda$1(String $title, int $count, List $hints, Function2 $trailing, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        SearchResultsSectionKt.SearchSectionHeader($title, (int)var1_1, (List<Pair<String, String>>)var2_2, (Function2<? super Composer, ? super Integer, Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    private static final GridItemSpan SearchGrid$lambda$0$0$0$0(LazyGridItemSpanScope $this$item) {
        LazyGridItemSpanScope lazyGridItemSpanScope;
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        return GridItemSpan.box-impl((long)LazyGridSpanKt.GridItemSpan((int)lazyGridItemSpanScope.getMaxLineSpan()));
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=601016083, startOffset=4287, endOffset=4350)
    private static final Unit SearchGrid$lambda$0$0$0$1$0(Function0 $onClearHistory, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Function0 function0;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)601016083, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.SearchGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchResultsSection.kt:95)");
            }
            SearchResultsSectionKt.HeaderAction("Limpiar historial", "\u21e7 Supr", (Function0<Unit>)function0, $composer, 54);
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
    @FunctionKeyMeta(key=235694866, startOffset=3973, endOffset=4463)
    private static final Unit SearchGrid$lambda$0$0$0$1(SearchSection $section, int $position, Function0 $onClearHistory, LazyGridItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            SearchSection searchSection;
            SearchSection searchSection2;
            List list;
            void var1_1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)235694866, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.SearchGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchResultsSection.kt:90)");
            }
            String string2 = $section.getTitle();
            int n = $section.getSize();
            if (var1_1 == false) {
                List list2;
                SectionKind sectionKind = $section.getKind();
                List list3 = list2 = CollectionsKt.createListBuilder();
                list2.add(TuplesKt.to((Object)"\u2191\u2193\u2190\u2192", (Object)"mover"));
                list3.add(TuplesKt.to((Object)"\u21b5", (Object)"abrir"));
                if (sectionKind == SectionKind.History) {
                    list3.add(TuplesKt.to((Object)"Supr", (Object)"quitar"));
                }
                list = CollectionsKt.build((List)list2);
            } else {
                list = CollectionsKt.emptyList();
            }
            if (searchSection2.getKind() == SectionKind.History) {
                void var2_3;
                $composer.startReplaceGroup(-685486815);
                searchSection2 = (Function2)ComposableLambdaKt.rememberComposableLambda((int)601016083, (boolean)true, (arg_0, arg_1) -> SearchResultsSectionKt.SearchGrid$lambda$0$0$0$1$0((Function0)var2_3, arg_0, arg_1), (Composer)$composer, (int)54);
                $composer.endReplaceGroup();
                searchSection = searchSection2;
            } else {
                $composer.startReplaceGroup(-685372580);
                $composer.endReplaceGroup();
                searchSection = null;
            }
            SearchResultsSectionKt.SearchSectionHeader(string2, n, list, searchSection, $composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Object SearchGrid$lambda$0$0$0$2(SearchItem it) {
        SearchItem searchItem;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return searchItem.getKey();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SearchGrid$lambda$0$0(SearchContent $content, Function0 $onClearHistory, boolean $cardsFocused, String $focusedKey, Function1 $onFocus, Function1 $onClick, Function1 $onRemoveFromHistory, LazyGridScope $this$LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter((Object)$this$LazyVerticalGrid, (String)"$this$LazyVerticalGrid");
        Iterable $this$forEachIndexed$iv = $content.getSections();
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            void items$iv;
            void $this$items_u24default$iv;
            void section;
            int n;
            if ((n = index$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            item$iv = (SearchSection)item$iv;
            int position22 = n;
            LazyGridScope.item$default((LazyGridScope)$this$LazyVerticalGrid, (Object)("section-" + section.getKind()), SearchResultsSectionKt::SearchGrid$lambda$0$0$0$0, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)235694866, (boolean)true, (arg_0, arg_1, arg_2) -> SearchResultsSectionKt.SearchGrid$lambda$0$0$0$1((SearchSection)section, position22, $onClearHistory, arg_0, arg_1, arg_2))), (int)4, null);
            LazyGridScope position22 = $this$LazyVerticalGrid;
            List<SearchItem> list = $content.getItems().subList(section.getFrom(), section.getUntil());
            Function1 key$iv = SearchResultsSectionKt::SearchGrid$lambda$0$0$0$2;
            Function1 contentType$iv = SearchGrid$lambda$0$0$0$$inlined$items$default$1.INSTANCE;
            $this$items_u24default$iv.items(items$iv.size(), key$iv != null ? (Function1)new Function1<Integer, Object>(key$iv, (List)items$iv){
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
            } : null, null, (Function1)new Function1<Integer, Object>(contentType$iv, (List)items$iv){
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
            }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)-1117249557, (boolean)true, (Object)new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>((List)items$iv, $cardsFocused, $focusedKey, $onFocus, $onClick, (SearchSection)section, $onRemoveFromHistory){
                private /* synthetic */ List $items;
                private /* synthetic */ boolean $cardsFocused$inlined;
                private /* synthetic */ String $focusedKey$inlined;
                private /* synthetic */ Function1 $onFocus$inlined;
                private /* synthetic */ Function1 $onClick$inlined;
                private /* synthetic */ SearchSection $section$inlined;
                private /* synthetic */ Function1 $onRemoveFromHistory$inlined;
                {
                    void var1_1;
                    this.$items = var1_1;
                    this.$cardsFocused$inlined = bl;
                    this.$focusedKey$inlined = string2;
                    this.$onFocus$inlined = function1;
                    this.$onClick$inlined = function12;
                    this.$section$inlined = searchSection;
                    this.$onRemoveFromHistory$inlined = function13;
                }

                /*
                 * WARNING - void declaration
                 */
                @Composable
                @FunctionKeyMeta(key=-1117249557, startOffset=31394, endOffset=31432)
                private void invoke(LazyGridItemScope $this$items2, int it2, Composer $composer, int $changed) {
                    int $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)$this$items2) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(it2) ? 32 : 16;
                    }
                    if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
                        void var2_4;
                        Object object;
                        Function0 $this$cache$iv;
                        void $changed2;
                        void $composer2;
                        void measurePolicy$iv$iv;
                        void modifier$iv$iv;
                        void $composer3;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart((int)-1117249557, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:684)");
                        }
                        int $this$items2 = 0xE & $dirty;
                        Composer it2 = $composer;
                        SearchItem item = (SearchItem)this.$items.get(it2);
                        $composer3.startReplaceGroup(1899264988);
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
                        BoxScope $this$SearchGrid_u24lambda_u240_u240_u240_u243_u240 = (BoxScope)BoxScopeInstance.INSTANCE;
                        Object object2 = item.getAnime();
                        boolean bl = this.$cardsFocused$inlined && Intrinsics.areEqual((Object)item.getKey(), (Object)this.$focusedKey$inlined);
                        void compositeKeyHash$iv$iv22 = $composer2;
                        boolean invalid$iv = $composer2.changed((Object)this.$onFocus$inlined) | (($changed2 & 0x70 ^ 0x30) > 32 && $composer2.changedInstance((Object)item) || ($changed2 & 0x30) == 32);
                        Object it$iv = $this$cache$iv.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            invalid$iv = bl;
                            it$iv = object2;
                            Function0 function02 = (Function0)new Function0<Unit>((Function1<? super SearchItem, Unit>)this.$onFocus$inlined, item){
                                private /* synthetic */ Function1<SearchItem, Unit> $onFocus;
                                private /* synthetic */ SearchItem $item;
                                {
                                    void var2_2;
                                    void var1_1;
                                    this.$onFocus = var1_1;
                                    this.$item = var2_2;
                                }

                                private void invoke() {
                                    this.$onFocus.invoke((Object)this.$item);
                                }
                            };
                            object2 = it$iv;
                            bl = invalid$iv;
                            Function0 value$iv = function02;
                            $this$cache$iv.updateRememberedValue((Object)value$iv);
                            object = value$iv;
                        } else {
                            object = it$iv;
                        }
                        $this$cache$iv = (Function0)object;
                        ResultCardKt.ResultCard((Anime)object2, bl, (Function0<Unit>)$this$cache$iv, (Function1<? super Anime, Unit>)this.$onClick$inlined, null, (Composer)$composer2, Anime.$stable, 16);
                        if (this.$section$inlined.getKind() == SectionKind.History) {
                            Object object3;
                            void var1_2;
                            $composer2.startReplaceGroup(-1228424446);
                            $this$cache$iv = $composer2;
                            invalid$iv = $composer2.changed((Object)this.$onRemoveFromHistory$inlined) | (($changed2 & 0x70 ^ 0x30) > 32 && $composer2.changedInstance((Object)item) || (var1_2 & 0x30) == 32);
                            it$iv = $this$cache$iv.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Function0 value$iv = (Function0)new Function0<Unit>((Function1<? super SearchItem, Unit>)this.$onRemoveFromHistory$inlined, item){
                                    private /* synthetic */ Function1<SearchItem, Unit> $onRemoveFromHistory;
                                    private /* synthetic */ SearchItem $item;
                                    {
                                        void var2_2;
                                        void var1_1;
                                        this.$onRemoveFromHistory = var1_1;
                                        this.$item = var2_2;
                                    }

                                    private void invoke() {
                                        this.$onRemoveFromHistory.invoke((Object)this.$item);
                                    }
                                };
                                $this$cache$iv.updateRememberedValue((Object)value$iv);
                                object3 = value$iv;
                            } else {
                                object3 = it$iv;
                            }
                            Function0 function03 = (Function0)object3;
                            IconButtonKt.IconButton((Function0)function03, (Modifier)BackgroundKt.background-bw27NRU((Modifier)SizeKt.size-3ABfNKs((Modifier)PaddingKt.padding-3ABfNKs((Modifier)$this$SearchGrid_u24lambda_u240_u240_u240_u243_u240.align((Modifier)Modifier.Companion, Alignment.Companion.getTopEnd()), (float)Dp.constructor-impl((float)6.0f)), (float)Dp.constructor-impl((float)32.0f)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.72f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (boolean)false, null, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)702651402, (boolean)true, (Object)new Function2<Composer, Integer, Unit>((SearchItem)var3_5){
                                private /* synthetic */ SearchItem $item;
                                {
                                    void var1_1;
                                    this.$item = var1_1;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                @Composable
                                @ComposableTarget(applier="androidx.compose.ui.UiComposable")
                                @FunctionKeyMeta(key=702651402, startOffset=5235, endOffset=5592)
                                private void invoke(Composer $composer, int $changed) {
                                    if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            void var2_2;
                                            ComposerKt.traceEventStart((int)702651402, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.SearchGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchResultsSection.kt:115)");
                                        }
                                        ImageVector imageVector = CloseKt.getClose((Icons.Filled)Icons.INSTANCE.getDefault());
                                        String string2 = "Quitar " + this.$item.getAnime().getName() + " del historial";
                                        long l = Color.Companion.getWhite-0d7_KjU();
                                        Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)18.0f));
                                        IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)string2, (Modifier)modifier, (long)l, (Composer)$composer, (int)3456, (int)0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            return;
                                        }
                                    } else {
                                        void var1_1;
                                        var1_1.skipToGroupEnd();
                                    }
                                }
                            }, (Composer)$composer2, (int)54)), (Composer)$composer2, (int)0x180000, (int)60);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(-1227750785);
                            $composer2.endReplaceGroup();
                        }
                        $composer$iv$iv$iv.endNode();
                        var2_4.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            return;
                        }
                    } else {
                        var3_5.skipToGroupEnd();
                    }
                }
            }));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SearchGrid$lambda$1(SearchContent $content, int $columns, LazyGridState $gridState, String $focusedKey, boolean $cardsFocused, Function1 $onFocus, Function1 $onClick, Function1 $onRemoveFromHistory, Function0 $onClearHistory, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        SearchResultsSectionKt.SearchGrid($content, (int)var1_1, (LazyGridState)var2_2, (String)var3_3, $cardsFocused, (Function1<? super SearchItem, Unit>)$onFocus, (Function1<? super Anime, Unit>)$onClick, (Function1<? super SearchItem, Unit>)$onRemoveFromHistory, (Function0<Unit>)$onClearHistory, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SearchMessage$lambda$1(String $text, boolean $loading, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        SearchResultsSectionKt.SearchMessage($text, (boolean)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeaderAction$lambda$2(String $label, String $hint, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        SearchResultsSectionKt.HeaderAction($label, (String)var1_1, (Function0<Unit>)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }
}

