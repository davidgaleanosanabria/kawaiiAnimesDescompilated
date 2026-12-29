package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.browse.ResultCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SearchResultsSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchResultsSectionKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000n\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u001a`\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u00072\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n¢\u0006\u0002\b\u000bH\u0001b\u0002\b\u000bb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\f\u001a\u009d\u0001\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u001a2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00010\u001a2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u001a2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u0010 \u001a\u00020!H\u0001b\u0002\b\u000bb\f\b#\u0012\b\b$\u0012\u0004\b\b(%¢\u0006\u0002\u0010\"\u001a\"\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u00072\u0006\u0010'\u001a\u00020(H\u0002\u001a1\u0010)\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\u00032\b\b\u0002\u0010+\u001a\u00020\u0018H\u0001b\u0002\b\u000bb\f\b#\u0012\b\b$\u0012\u0004\b\b(%¢\u0006\u0002\u0010,\u001a=\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0001b\u0002\b\u000bb\f\b#\u0012\b\b$\u0012\u0004\b\b(%¢\u0006\u0002\u00100¨\u00061"}, d2 = {"SearchSectionHeader", "", "title", "", "count", "", "hints", "", "Lkotlin/Pair;", "trailing", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;ILjava/util/List;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "SearchGrid", "content", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;", "columns", "gridState", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "focusedKey", "cardsFocused", "", "onFocus", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchItem;", "onClick", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onRemoveFromHistory", "onClearHistory", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;ILandroidx/compose/foundation/lazy/grid/LazyGridState;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "sectionHints", "kind", "Lcom/darkdeveloper/kawaiianimes/ui/search/SectionKind;", "SearchMessage", "text", "loading", "(Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "HeaderAction", "label", "hint", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nSearchResultsSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchResultsSection.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchResultsSectionKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n*L\n1#1,168:1\n142#2:169\n142#2:170\n142#2:199\n154#2:206\n154#2:207\n154#2:208\n142#2:209\n142#2:247\n142#2:281\n142#2:296\n142#2:297\n99#3,6:171\n106#3:205\n99#3,6:298\n106#3:329\n81#4,6:177\n88#4,6:192\n96#4:204\n81#4,6:225\n88#4,6:240\n81#4,6:259\n88#4,6:274\n96#4:284\n96#4:288\n81#4,6:304\n88#4,6:319\n96#4:328\n402#5,9:183\n411#5:198\n412#5,2:202\n402#5,9:231\n411#5:246\n402#5,9:265\n411#5:280\n412#5,2:282\n412#5,2:286\n402#5,9:310\n411#5,3:325\n2199#6,2:200\n2208#6,2:330\n2210#6:350\n1047#7,6:210\n1047#7,6:290\n70#8:216\n68#8,8:217\n77#8:289\n87#9:248\n83#9,10:249\n94#9:285\n669#10,18:332\n*S KotlinDebug\n*F\n+ 1 SearchResultsSection.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchResultsSectionKt\n*L\n47#1:169\n48#1:170\n57#1:199\n84#1:206\n85#1:207\n86#1:208\n86#1:209\n144#1:247\n146#1:281\n160#1:296\n161#1:297\n46#1:171,6\n46#1:205\n155#1:298,6\n155#1:329\n46#1:177,6\n46#1:192,6\n46#1:204\n138#1:225,6\n138#1:240,6\n142#1:259,6\n142#1:274,6\n142#1:284\n138#1:288\n155#1:304,6\n155#1:319,6\n155#1:328\n46#1:183,9\n46#1:198\n46#1:202,2\n138#1:231,9\n138#1:246\n142#1:265,9\n142#1:280\n142#1:282,2\n138#1:286,2\n155#1:310,9\n155#1:325,3\n61#1:200,2\n89#1:330,2\n89#1:350\n88#1:210,6\n159#1:290,6\n138#1:216\n138#1:217,8\n138#1:289\n142#1:248\n142#1:249,10\n142#1:285\n102#1:332,18\n*E\n"})
public final class SearchResultsSectionKt {
    private static final Unit SearchSectionHeader$lambda$1(String $title, int $count, List $hints, Function2 $trailing, int $$changed, int $$default, Composer $composer, int $force) {
        SearchSectionHeader($title, $count, $hints, $trailing, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit SearchGrid$lambda$1(SearchContent $content, int $columns, LazyGridState $gridState, String $focusedKey, boolean $cardsFocused, Function1 $onFocus, Function1 $onClick, Function1 $onRemoveFromHistory, Function0 $onClearHistory, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        SearchGrid($content, $columns, $gridState, $focusedKey, $cardsFocused, $onFocus, $onClick, $onRemoveFromHistory, $onClearHistory, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit SearchMessage$lambda$1(String $text, boolean $loading, int $$changed, int $$default, Composer $composer, int $force) {
        SearchMessage($text, $loading, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit HeaderAction$lambda$2(String $label, String $hint, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        HeaderAction($label, $hint, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00de  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:50:0x017d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0191  */
    /* JADX WARN: Code duplicated, block: B:54:0x019d  */
    /* JADX WARN: Code duplicated, block: B:57:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:58:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:62:0x031d A[LOOP:0: B:60:0x0313->B:62:0x031d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x0399  */
    /* JADX WARN: Code duplicated, block: B:69:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:72:0x03bf A[RETURN] */
    @FunctionKeyMeta(key = 908089080, startOffset = 2091, endOffset = 3082)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    private static void SearchSectionHeader(String title, int count, List<Pair<String, String>> list, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Iterator<T> it;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(list, "hints");
        Composer $composer2 = $composer.startRestartGroup(908089080);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(count) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changedInstance(function2) ? 2048 : 1024;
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
                    function2 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(908089080, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchSectionHeader (SearchResultsSection.kt:44)");
                }
                Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(6.0f), 0.0f, 0.0f, 13, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
                RowScope $this$SearchSectionHeader_u24lambda_u240 = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(title, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 0, 262058);
                TextKt.Text-Nvy7gAk(String.valueOf(count), PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(10.0f), Dp.constructor-impl(3.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262056);
                if (function2 == null) {
                    $composer2.startReplaceGroup(608351781);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1128002908);
                    function2.invoke($composer2, Integer.valueOf(14 & ($dirty >> 9)));
                    $composer2.endReplaceGroup();
                }
                BoxKt.Box(RowScope.weight$default($this$SearchSectionHeader_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                $composer2.startReplaceGroup(1128004849);
                it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    String key = (String) pair.component1();
                    String label = (String) pair.component2();
                    KeyCapKt.KeyCap(key, null, 11.0f, $composer2, 384, 2);
                    TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
                }
                $composer2.endReplaceGroup();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function2<? super Composer, ? super Integer, Unit> function3 = function2;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return SearchSectionHeader$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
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
                function2 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(908089080, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchSectionHeader (SearchResultsSection.kt:44)");
            }
            Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(6.0f), 0.0f, 0.0f, 13, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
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
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$SearchSectionHeader_u24lambda_u241 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(title, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 0, 262058);
            TextKt.Text-Nvy7gAk(String.valueOf(count), PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(10.0f), Dp.constructor-impl(3.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262056);
            if (function2 == null) {
                $composer2.startReplaceGroup(608351781);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1128002908);
                function2.invoke($composer2, Integer.valueOf(14 & ($dirty >> 9)));
                $composer2.endReplaceGroup();
            }
            BoxKt.Box(RowScope.weight$default($this$SearchSectionHeader_u24lambda_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
            $composer2.startReplaceGroup(1128004849);
            it = list.iterator();
            while (it.hasNext()) {
                Pair pair2 = (Pair) it.next();
                String key2 = (String) pair2.component1();
                String label2 = (String) pair2.component2();
                KeyCapKt.KeyCap(key2, null, 11.0f, $composer2, 384, 2);
                TextKt.Text-Nvy7gAk(label2, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
            }
            $composer2.endReplaceGroup();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function2<? super Composer, ? super Integer, Unit> function4 = function2;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return SearchSectionHeader$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0260  */
    /* JADX WARN: Code duplicated, block: B:101:0x0264  */
    /* JADX WARN: Code duplicated, block: B:104:0x0271  */
    /* JADX WARN: Code duplicated, block: B:105:0x0275  */
    /* JADX WARN: Code duplicated, block: B:108:0x0283  */
    /* JADX WARN: Code duplicated, block: B:109:0x0287  */
    /* JADX WARN: Code duplicated, block: B:112:0x0293  */
    /* JADX WARN: Code duplicated, block: B:113:0x0297  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:117:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:120:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:121:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:127:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:132:0x033e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0350  */
    /* JADX WARN: Code duplicated, block: B:138:0x0370 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:80:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:96:0x0251  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1754398633, startOffset = 3105, endOffset = 5664)
    @Composable
    public static final void SearchGrid(SearchContent content, int columns, LazyGridState gridState, String focusedKey, boolean cardsFocused, Function1<? super SearchItem, Unit> function1, Function1<? super Anime, Unit> function2, Function1<? super SearchItem, Unit> function3, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        GridCells gridCells;
        Modifier modifierFillMaxSize$default;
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
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean invalid$iv;
        Object obj;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(gridState, "gridState");
        Intrinsics.checkNotNullParameter(function1, "onFocus");
        Intrinsics.checkNotNullParameter(function2, "onClick");
        Intrinsics.checkNotNullParameter(function3, "onRemoveFromHistory");
        Intrinsics.checkNotNullParameter(function0, "onClearHistory");
        Composer $composer2 = $composer.startRestartGroup(-1754398633);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(content) : $composer2.changedInstance(content) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(columns) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(gridState) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(focusedKey) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(cardsFocused) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 8388608 : 4194304;
        }
        if (($changed & 100663296) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 67108864 : 33554432;
        }
        if ((i & 512) == 0) {
            if (($changed & 805306368) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 536870912 : 268435456;
            }
            if (($dirty & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 512) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1754398633, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchGrid (SearchResultsSection.kt:79)");
                }
                GridCells fixed = new GridCells.Fixed(columns);
                Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(18.0f));
                Arrangement.Vertical vertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(18.0f));
                PaddingValues paddingValues2 = PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(36.0f), Dp.constructor-impl(20.0f));
                gridCells = fixed;
                modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                lazyGridState = gridState;
                paddingValues = paddingValues2;
                z2 = false;
                vertical = vertical2;
                horizontal = horizontal2;
                flingBehavior = null;
                z3 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(content))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (($dirty & 234881024) == 67108864) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z11 = z4 | z5;
                if (($dirty & 57344) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z12 = z11 | z6;
                if (($dirty & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z13 = z12 | z7;
                if (($dirty & 458752) == 131072) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z14 = z13 | z8;
                if (($dirty & 3670016) == 1048576) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z15 = z14 | z9;
                if (($dirty & 29360128) == 8388608) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                invalid$iv = z15 | z10;
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (v7) -> {
                        return SearchGrid$lambda$0$0(r0, r1, r2, r3, r4, r5, r6, v7);
                    };
                    gridCells = gridCells;
                    modifierFillMaxSize$default = modifierFillMaxSize$default;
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
                LazyGridDslKt.LazyVerticalGrid(gridCells, modifierFillMaxSize$default, lazyGridState, paddingValues, z2, vertical, horizontal, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 1772544 | (896 & $dirty), 0, 1936);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                    return SearchGrid$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                });
            }
        }
        i2 = $dirty;
        i3 = 805306368;
        $dirty = i2 | i3;
        if (($dirty & 306783379) != 306783378) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 512) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1754398633, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchGrid (SearchResultsSection.kt:79)");
            }
            GridCells fixed2 = new GridCells.Fixed(columns);
            Arrangement.Horizontal horizontal3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(18.0f));
            Arrangement.Vertical vertical3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(18.0f));
            PaddingValues paddingValues3 = PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(36.0f), Dp.constructor-impl(20.0f));
            gridCells = fixed2;
            modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
            lazyGridState = gridState;
            paddingValues = paddingValues3;
            z2 = false;
            vertical = vertical3;
            horizontal = horizontal3;
            flingBehavior = null;
            z3 = false;
            overscrollEffect = null;
            lazyLayoutCacheWindow = null;
            if (($dirty & 14) != 4) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (($dirty & 234881024) == 67108864) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z16 = z4 | z5;
            if (($dirty & 57344) == 16384) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z17 = z16 | z6;
            if (($dirty & 7168) == 2048) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z18 = z17 | z7;
            if (($dirty & 458752) == 131072) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z19 = z18 | z8;
            if (($dirty & 3670016) == 1048576) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z110 = z19 | z9;
            if (($dirty & 29360128) == 8388608) {
                z10 = true;
            } else {
                z10 = false;
            }
            invalid$iv = z110 | z10;
            Object it$iv2 = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object value$iv2 = (v7) -> {
                    return SearchGrid$lambda$0$0(r0, r1, r2, r3, r4, r5, r6, v7);
                };
                gridCells = gridCells;
                modifierFillMaxSize$default = modifierFillMaxSize$default;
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
                Object value$iv3 = (v7) -> {
                    return SearchGrid$lambda$0$0(r0, r1, r2, r3, r4, r5, r6, v7);
                };
                gridCells = gridCells;
                modifierFillMaxSize$default = modifierFillMaxSize$default;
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
            LazyGridDslKt.LazyVerticalGrid(gridCells, modifierFillMaxSize$default, lazyGridState, paddingValues, z2, vertical, horizontal, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 1772544 | (896 & $dirty), 0, 1936);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                return SearchGrid$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
            });
        }
    }

    private static final Unit SearchGrid$lambda$0$0(SearchContent $content, Function0 $onClearHistory, final boolean $cardsFocused, final String $focusedKey, final Function1 $onFocus, final Function1 $onClick, final Function1 $onRemoveFromHistory, LazyGridScope $this$LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter($this$LazyVerticalGrid, "$this$LazyVerticalGrid");
        Iterable $this$forEachIndexed$iv = $content.getSections();
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int position = index$iv;
            index$iv++;
            if (position < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final SearchSection section = (SearchSection) item$iv;
            LazyGridScope.item$default($this$LazyVerticalGrid, "section-" + section.getKind(), SearchResultsSectionKt::SearchGrid$lambda$0$0$0$0, (Object) null, ComposableLambdaKt.composableLambdaInstance(235694866, true, (v3, v4, v5) -> {
                return SearchGrid$lambda$0$0$0$1(r6, r7, r8, v3, v4, v5);
            }), 4, (Object) null);
            final List<SearchItem> listSubList = $content.getItems().subList(section.getFrom(), section.getUntil());
            final Function1 key$iv = SearchResultsSectionKt::SearchGrid$lambda$0$0$0$2;
            final Function1 contentType$iv = new Function1() { // from class: com.darkdeveloper.kawaiianimes.ui.search.SearchResultsSectionKt$SearchGrid$lambda$0$0$0$$inlined$items$default$1
                private static Void invoke$177114cc() {
                    return null;
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return null;
                }
            };
            $this$LazyVerticalGrid.items(listSubList.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.SearchResultsSectionKt$SearchGrid$lambda$0$0$0$$inlined$items$default$2
                private Object invoke(int index) {
                    return key$iv.invoke(listSubList.get(index));
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return key$iv.invoke(listSubList.get(((Number) p1).intValue()));
                }
            } : null, (Function2) null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.SearchResultsSectionKt$SearchGrid$lambda$0$0$0$$inlined$items$default$4
                private Object invoke(int index) {
                    return contentType$iv.invoke(listSubList.get(index));
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return contentType$iv.invoke(listSubList.get(((Number) p1).intValue()));
                }
            }, ComposableLambdaKt.composableLambdaInstance(-1117249557, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.SearchResultsSectionKt$SearchGrid$lambda$0$0$0$$inlined$items$default$5
                @FunctionKeyMeta(key = -1117249557, startOffset = 31394, endOffset = 31432)
                @Composable
                private void invoke(LazyGridItemScope $this$items, int it, Composer $composer, int $changed) {
                    Object obj;
                    Object obj2;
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
                        ComposerKt.traceEventStart(-1117249557, $dirty, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:684)");
                    }
                    int $changed2 = 14 & $dirty;
                    SearchItem item = (SearchItem) listSubList.get(it);
                    $composer.startReplaceGroup(1899264988);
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
                    BoxScope $this$SearchGrid_u24lambda_u240_u240_u240_u243_u240 = BoxScopeInstance.INSTANCE;
                    Anime anime = item.getAnime();
                    boolean z = $cardsFocused && Intrinsics.areEqual(item.getKey(), $focusedKey);
                    boolean invalid$iv = $composer.changed($onFocus) | (((($changed2 & 112) ^ 48) > 32 && $composer.changedInstance(item)) || ($changed2 & 48) == 32);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = (Function0) new SearchResultsSectionKt$SearchGrid$1$1$1$4$1$1$1($onFocus, item);
                        anime = anime;
                        z = z;
                        $composer.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    ResultCardKt.ResultCard(anime, z, (Function0) obj, $onClick, null, $composer, Anime.$stable, 16);
                    if (section.getKind() == SectionKind.History) {
                        $composer.startReplaceGroup(-1228424446);
                        boolean invalid$iv2 = $composer.changed($onRemoveFromHistory) | (((($changed2 & 112) ^ 48) > 32 && $composer.changedInstance(item)) || ($changed2 & 48) == 32);
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv2 = (Function0) new SearchResultsSectionKt$SearchGrid$1$1$1$4$1$2$1($onRemoveFromHistory, item);
                            $composer.updateRememberedValue(value$iv2);
                            obj2 = value$iv2;
                        } else {
                            obj2 = it$iv2;
                        }
                        IconButtonKt.IconButton((Function0) obj2, BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(PaddingKt.padding-3ABfNKs($this$SearchGrid_u24lambda_u240_u240_u240_u243_u240.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(6.0f)), Dp.constructor-impl(32.0f)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.72f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(702651402, true, new SearchResultsSectionKt$SearchGrid$1$1$1$4$1$3(item), $composer, 54), $composer, 1572864, 60);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(-1227750785);
                        $composer.endReplaceGroup();
                    }
                    $composer.endNode();
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                    Object obj;
                    Object obj2;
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
                            ComposerKt.traceEventStart(-1117249557, i, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:684)");
                        }
                        Object obj3 = listSubList.get(iIntValue);
                        int i2 = 14 & i;
                        SearchItem searchItem = (SearchItem) obj3;
                        composer.startReplaceGroup(1899264988);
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
                        Anime anime = searchItem.getAnime();
                        boolean z = $cardsFocused && Intrinsics.areEqual(searchItem.getKey(), $focusedKey);
                        boolean zChanged = composer.changed($onFocus) | ((((i2 & 112) ^ 48) > 32 && composer.changedInstance(searchItem)) || (i2 & 48) == 32);
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                            SearchResultsSectionKt$SearchGrid$1$1$1$4$1$1$1 searchResultsSectionKt$SearchGrid$1$1$1$4$1$1$1 = new SearchResultsSectionKt$SearchGrid$1$1$1$4$1$1$1($onFocus, searchItem);
                            anime = anime;
                            z = z;
                            composer.updateRememberedValue(searchResultsSectionKt$SearchGrid$1$1$1$4$1$1$1);
                            obj = searchResultsSectionKt$SearchGrid$1$1$1$4$1$1$1;
                        } else {
                            obj = objRememberedValue;
                        }
                        ResultCardKt.ResultCard(anime, z, (Function0) obj, $onClick, null, composer, Anime.$stable, 16);
                        if (section.getKind() == SectionKind.History) {
                            composer.startReplaceGroup(-1228424446);
                            boolean zChanged2 = composer.changed($onRemoveFromHistory) | ((((i2 & 112) ^ 48) > 32 && composer.changedInstance(searchItem)) || (i2 & 48) == 32);
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                                SearchResultsSectionKt$SearchGrid$1$1$1$4$1$2$1 searchResultsSectionKt$SearchGrid$1$1$1$4$1$2$1 = new SearchResultsSectionKt$SearchGrid$1$1$1$4$1$2$1($onRemoveFromHistory, searchItem);
                                composer.updateRememberedValue(searchResultsSectionKt$SearchGrid$1$1$1$4$1$2$1);
                                obj2 = searchResultsSectionKt$SearchGrid$1$1$1$4$1$2$1;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            IconButtonKt.IconButton((Function0) obj2, BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(PaddingKt.padding-3ABfNKs(boxScope.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(6.0f)), Dp.constructor-impl(32.0f)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.72f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(702651402, true, new SearchResultsSectionKt$SearchGrid$1$1$1$4$1$3(searchItem), composer, 54), composer, 1572864, 60);
                            composer.endReplaceGroup();
                        } else {
                            composer.startReplaceGroup(-1227750785);
                            composer.endReplaceGroup();
                        }
                        composer.endNode();
                        composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    return Unit.INSTANCE;
                }
            }));
        }
        return Unit.INSTANCE;
    }

    private static final GridItemSpan SearchGrid$lambda$0$0$0$0(LazyGridItemSpanScope $this$item) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        return GridItemSpan.box-impl(LazyGridSpanKt.GridItemSpan($this$item.getMaxLineSpan()));
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 601016083, startOffset = 4287, endOffset = 4350)
    @Composable
    private static final Unit SearchGrid$lambda$0$0$0$1$0(Function0 $onClearHistory, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(601016083, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchResultsSection.kt:95)");
            }
            HeaderAction("Limpiar historial", "⇧ Supr", $onClearHistory, $composer, 54);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Object SearchGrid$lambda$0$0$0$2(SearchItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey();
    }

    private static final List<Pair<String, String>> sectionHints(SectionKind kind) {
        List $this$sectionHints_u24lambda_u240 = CollectionsKt.createListBuilder();
        $this$sectionHints_u24lambda_u240.add(TuplesKt.to("↑↓←→", "mover"));
        $this$sectionHints_u24lambda_u240.add(TuplesKt.to("↵", "abrir"));
        if (kind == SectionKind.History) {
            $this$sectionHints_u24lambda_u240.add(TuplesKt.to("Supr", "quitar"));
        }
        return CollectionsKt.build($this$sectionHints_u24lambda_u240);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:36:0x0102  */
    /* JADX WARN: Code duplicated, block: B:37:0x010e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0170  */
    /* JADX WARN: Code duplicated, block: B:41:0x0197  */
    /* JADX WARN: Code duplicated, block: B:43:0x0215  */
    /* JADX WARN: Code duplicated, block: B:46:0x0229  */
    /* JADX WARN: Code duplicated, block: B:47:0x0235  */
    /* JADX WARN: Code duplicated, block: B:52:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:55:0x030a  */
    /* JADX WARN: Code duplicated, block: B:58:0x031b A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1589338787, startOffset = 5888, endOffset = 6483)
    @Composable
    public static final void SearchMessage(String text, boolean loading, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer $composer2 = $composer.startRestartGroup(-1589338787);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(loading) ? 32 : 16;
            }
            if (($dirty & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    loading = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1589338787, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchMessage (SearchResultsSection.kt:136)");
                }
                Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                if (loading) {
                    $composer2.startReplaceGroup(198605915);
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                    Modifier modifier$iv2 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 54);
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
                    StateMascotKt.m928StateMascot6a0pyJM(StateMascotPose.Search, null, Dp.constructor-impl(136.0f), $composer2, 390, 2);
                    TextKt.Text-Nvy7gAk(text, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & $dirty), 0, 262122);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(198508761);
                    ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier) null, Color.Companion.getWhite-0d7_KjU(), 0.0f, 0L, 0, 0.0f, $composer2, 48, 61);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z2 = loading;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return SearchMessage$lambda$1(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if (($dirty & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 2) != 0) {
                loading = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1589338787, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchMessage (SearchResultsSection.kt:136)");
            }
            Modifier modifier$iv3 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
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
            if (loading) {
                $composer2.startReplaceGroup(198605915);
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                Modifier modifier$iv4 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 54);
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
                StateMascotKt.m928StateMascot6a0pyJM(StateMascotPose.Search, null, Dp.constructor-impl(136.0f), $composer2, 390, 2);
                TextKt.Text-Nvy7gAk(text, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & $dirty), 0, 262122);
                $composer2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(198508761);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier) null, Color.Companion.getWhite-0d7_KjU(), 0.0f, 0L, 0, 0.0f, $composer2, 48, 61);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z3 = loading;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return SearchMessage$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1528756800, startOffset = 6506, endOffset = 7190)
    @Composable
    private static void HeaderAction(String label, String hint, Function0<Unit> function0, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer2 = $composer.startRestartGroup(-1528756800);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(hint) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if ($composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1528756800, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.HeaderAction (SearchResultsSection.kt:153)");
            }
            Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0(ClickableKt.clickable-O2vRcR0$default(modifier, (MutableInteractionSource) obj, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(12.0f), Dp.constructor-impl(5.0f), Dp.constructor-impl(8.0f), Dp.constructor-impl(5.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 0, 262058);
            KeyCapKt.KeyCap(hint, null, 10.0f, $composer2, 384 | (14 & ($dirty >> 3)), 2);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return HeaderAction$lambda$2(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 235694866, startOffset = 3973, endOffset = 4463)
    @Composable
    private static final Unit SearchGrid$lambda$0$0$0$1(SearchSection $section, int $position, Function0 $onClearHistory, LazyGridItemScope $this$item, Composer $composer, int $changed) {
        List listEmptyList;
        Function2 function2;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(235694866, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchResultsSection.kt:90)");
            }
            String title = $section.getTitle();
            int size = $section.getSize();
            if ($position == 0) {
                SectionKind kind = $section.getKind();
                List listCreateListBuilder = CollectionsKt.createListBuilder();
                listCreateListBuilder.add(TuplesKt.to("↑↓←→", "mover"));
                listCreateListBuilder.add(TuplesKt.to("↵", "abrir"));
                if (kind == SectionKind.History) {
                    listCreateListBuilder.add(TuplesKt.to("Supr", "quitar"));
                }
                listEmptyList = CollectionsKt.build(listCreateListBuilder);
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            if ($section.getKind() == SectionKind.History) {
                $composer.startReplaceGroup(-685486815);
                Function2 function3 = (Function2) ComposableLambdaKt.rememberComposableLambda(601016083, true, (v1, v2) -> {
                    return SearchGrid$lambda$0$0$0$1$0(r5, v1, v2);
                }, $composer, 54);
                $composer.endReplaceGroup();
                function2 = function3;
            } else {
                $composer.startReplaceGroup(-685372580);
                $composer.endReplaceGroup();
                function2 = null;
            }
            SearchSectionHeader(title, size, listEmptyList, function2, $composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
