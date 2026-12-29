package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.FocusableKt;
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
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import com.darkdeveloper.kawaiianimes.domain.model.GenreKt;
import com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt;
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

/* JADX INFO: compiled from: GenresGridSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenresGridSectionKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aG\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\t\u001a?\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"GenresGridSection", "", "onGenreClick", "Lkotlin/Function1;", "", "modifier", "Landroidx/compose/ui/Modifier;", "useGrid", "", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "GenreCard", "genre", "Lcom/darkdeveloper/kawaiianimes/domain/model/Genre;", "onClick", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Genre;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nGenresGridSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenresGridSection.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenresGridSectionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n+ 9 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,146:1\n1047#2,6:147\n1047#2,6:191\n1047#2,6:237\n142#3:153\n142#3:186\n142#3:187\n142#3:188\n142#3:189\n142#3:190\n142#3:233\n142#3:234\n142#3:235\n142#3:236\n142#3:247\n142#3:248\n87#4:154\n84#4,9:155\n94#4:200\n87#4:201\n84#4,9:202\n94#4:246\n81#5,6:164\n88#5,6:179\n96#5:199\n81#5,6:211\n88#5,6:226\n96#5:245\n81#5,6:258\n88#5,6:273\n96#5:282\n402#6,9:170\n411#6:185\n412#6,2:197\n402#6,9:217\n411#6:232\n412#6,2:243\n402#6,9:264\n411#6,3:279\n70#7:249\n68#7,8:250\n77#7:283\n669#8,18:284\n169#9,13:302\n*S KotlinDebug\n*F\n+ 1 GenresGridSection.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenresGridSectionKt\n*L\n53#1:147,6\n78#1:191,6\n102#1:237,6\n62#1:153\n69#1:186\n74#1:187\n75#1:188\n76#1:189\n77#1:190\n90#1:233\n97#1:234\n100#1:235\n101#1:236\n127#1:247\n128#1:248\n58#1:154\n58#1:155,9\n58#1:200\n89#1:201\n89#1:202,9\n89#1:246\n58#1:164,6\n58#1:179,6\n58#1:199\n89#1:211,6\n89#1:226,6\n89#1:245\n125#1:258,6\n125#1:273,6\n125#1:282\n58#1:170,9\n58#1:185\n58#1:197,2\n89#1:217,9\n89#1:232\n89#1:243,2\n125#1:264,9\n125#1:279,3\n125#1:249\n125#1:250,8\n125#1:283\n79#1:284,18\n103#1:302,13\n*E\n"})
public final class GenresGridSectionKt {
    private static final Unit GenreCard$lambda$1(Genre $genre, Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        GenreCard($genre, $onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00be  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:50:0x0106  */
    /* JADX WARN: Code duplicated, block: B:52:0x0199  */
    /* JADX WARN: Code duplicated, block: B:55:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:56:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:59:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:60:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:63:0x0301  */
    /* JADX WARN: Code duplicated, block: B:66:0x0310  */
    /* JADX WARN: Code duplicated, block: B:69:0x036d  */
    /* JADX WARN: Code duplicated, block: B:71:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:74:0x0402  */
    /* JADX WARN: Code duplicated, block: B:75:0x040e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0523  */
    /* JADX WARN: Code duplicated, block: B:79:0x0527  */
    /* JADX WARN: Code duplicated, block: B:82:0x0539  */
    /* JADX WARN: Code duplicated, block: B:85:0x0549  */
    /* JADX WARN: Code duplicated, block: B:91:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:94:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:97:0x05c7 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1959816316, startOffset = 2101, endOffset = 4525)
    @Composable
    private static void GenresGridSection(Function1<? super String, Unit> function1, Modifier modifier, boolean useGrid, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        List genres;
        Function0 factory$iv$iv$iv;
        Modifier modifier2;
        LazyListState lazyListState;
        PaddingValues paddingValues;
        boolean z2;
        Arrangement.Horizontal horizontal;
        Alignment.Vertical vertical;
        FlingBehavior flingBehavior;
        boolean z3;
        OverscrollEffect overscrollEffect;
        LazyLayoutCacheWindow lazyLayoutCacheWindow;
        boolean z4;
        boolean invalid$iv;
        Object obj2;
        Function0 factory$iv$iv$iv2;
        GridCells gridCells;
        Modifier modifier3;
        LazyGridState lazyGridState;
        PaddingValues paddingValues2;
        boolean z5;
        Arrangement.Vertical vertical2;
        Arrangement.Horizontal horizontal2;
        FlingBehavior flingBehavior2;
        boolean z6;
        OverscrollEffect overscrollEffect2;
        LazyLayoutCacheWindow lazyLayoutCacheWindow2;
        boolean z7;
        boolean invalid$iv2;
        Object obj3;
        Intrinsics.checkNotNullParameter(function1, "onGenreClick");
        Composer $composer2 = $composer.startRestartGroup(1959816316);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 32 : 16;
            }
            if ((i & 4) != 0) {
                if (($changed & 384) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(useGrid)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                }
                if (($dirty & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 2) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 4) != 0) {
                        useGrid = false;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1959816316, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSection (GenresGridSection.kt:51)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = GenreKt.getGeneros();
                        $composer2.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    genres = (List) obj;
                    if (useGrid) {
                        $composer2.startReplaceGroup(-897325070);
                        LazyGridState gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
                        Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), ColorKt.Color(4279176975L), (Shape) null, 2, (Object) null), Dp.constructor-impl(24.0f), Dp.constructor-impl(16.0f));
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        TextKt.Text-Nvy7gAk("Géneros", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(12.0f), 7, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getHeadlineMedium(), $composer2, 1573302, 0, 131000);
                        Modifier modifierDesktopKeyboardScroll = DesktopKeyboardScrollKt.desktopKeyboardScroll(Modifier.Companion, gridState, genres.size(), true);
                        GridCells adaptive = new GridCells.Adaptive(Dp.constructor-impl(160.0f), (DefaultConstructorMarker) null);
                        Arrangement.Horizontal horizontal3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                        Arrangement.Vertical vertical3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                        gridCells = adaptive;
                        modifier3 = modifierDesktopKeyboardScroll;
                        lazyGridState = gridState;
                        paddingValues2 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(32.0f), 7, (Object) null);
                        z5 = false;
                        vertical2 = vertical3;
                        horizontal2 = horizontal3;
                        flingBehavior2 = null;
                        z6 = false;
                        overscrollEffect2 = null;
                        lazyLayoutCacheWindow2 = null;
                        boolean zChangedInstance = $composer2.changedInstance(genres);
                        if (($dirty & 14) == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        invalid$iv2 = zChangedInstance | z7;
                        Object it$iv2 = $composer2.rememberedValue();
                        if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                            Function1 function2 = (v2) -> {
                                return GenresGridSection$lambda$1$0$0(r0, r1, v2);
                            };
                            gridCells = gridCells;
                            modifier3 = modifier3;
                            lazyGridState = lazyGridState;
                            paddingValues2 = paddingValues2;
                            z5 = false;
                            vertical2 = vertical2;
                            horizontal2 = horizontal2;
                            flingBehavior2 = null;
                            z6 = false;
                            overscrollEffect2 = null;
                            lazyLayoutCacheWindow2 = null;
                            $composer2.updateRememberedValue(function2);
                            obj3 = function2;
                        } else {
                            obj3 = it$iv2;
                        }
                        LazyGridDslKt.LazyVerticalGrid(gridCells, modifier3, lazyGridState, paddingValues2, z5, vertical2, horizontal2, flingBehavior2, z6, overscrollEffect2, lazyLayoutCacheWindow2, (Function1) obj3, $composer2, 1772544, 0, 1936);
                        $composer2.endNode();
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-896070841);
                        Modifier modifier$iv2 = modifier;
                        int $changed$iv = 14 & ($dirty >> 3);
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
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
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(15.0f)), $composer2, 6);
                        TextKt.Text-Nvy7gAk("Todos los Géneros", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleLarge(), $composer2, 1573254, 0, 131002);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                        Modifier modifierFocusable$default = FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null);
                        Arrangement.Horizontal horizontal4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                        modifier2 = modifierFocusable$default;
                        lazyListState = null;
                        paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, Dp.constructor-impl(4.0f), 1, (Object) null);
                        z2 = false;
                        horizontal = horizontal4;
                        vertical = null;
                        flingBehavior = null;
                        z3 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        boolean zChangedInstance2 = $composer2.changedInstance(genres);
                        if (($dirty & 14) == 4) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv = zChangedInstance2 | z4;
                        Object it$iv3 = $composer2.rememberedValue();
                        if (!invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv2 = (v2) -> {
                                return GenresGridSection$lambda$2$0$0(r0, r1, v2);
                            };
                            modifier2 = modifier2;
                            lazyListState = null;
                            paddingValues = paddingValues;
                            z2 = false;
                            horizontal = horizontal;
                            vertical = null;
                            flingBehavior = null;
                            z3 = false;
                            overscrollEffect = null;
                            lazyLayoutCacheWindow = null;
                            $composer2.updateRememberedValue(value$iv2);
                            obj2 = value$iv2;
                        } else {
                            obj2 = it$iv3;
                        }
                        LazyDslKt.LazyRow(modifier2, lazyListState, paddingValues, z2, horizontal, vertical, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj2, $composer2, 24966, 0, 1002);
                        $composer2.endNode();
                        $composer2.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier4 = modifier;
                    boolean z8 = useGrid;
                    scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                        return GenresGridSection$lambda$3(r1, r2, r3, r4, r5, v5, v6);
                    });
                }
            }
            i4 = $dirty;
            i5 = 384;
            $dirty = i4 | i5;
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 4) != 0) {
                    useGrid = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1959816316, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSection (GenresGridSection.kt:51)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv3 = GenreKt.getGeneros();
                    $composer2.updateRememberedValue(value$iv3);
                    obj = value$iv3;
                } else {
                    obj = it$iv;
                }
                genres = (List) obj;
                if (useGrid) {
                    $composer2.startReplaceGroup(-897325070);
                    LazyGridState gridState2 = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
                    Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), ColorKt.Color(4279176975L), (Shape) null, 2, (Object) null), Dp.constructor-impl(24.0f), Dp.constructor-impl(16.0f));
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, 0);
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk("Géneros", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(12.0f), 7, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getHeadlineMedium(), $composer2, 1573302, 0, 131000);
                    Modifier modifierDesktopKeyboardScroll2 = DesktopKeyboardScrollKt.desktopKeyboardScroll(Modifier.Companion, gridState2, genres.size(), true);
                    GridCells adaptive2 = new GridCells.Adaptive(Dp.constructor-impl(160.0f), (DefaultConstructorMarker) null);
                    Arrangement.Horizontal horizontal5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    Arrangement.Vertical vertical4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    gridCells = adaptive2;
                    modifier3 = modifierDesktopKeyboardScroll2;
                    lazyGridState = gridState2;
                    paddingValues2 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(32.0f), 7, (Object) null);
                    z5 = false;
                    vertical2 = vertical4;
                    horizontal2 = horizontal5;
                    flingBehavior2 = null;
                    z6 = false;
                    overscrollEffect2 = null;
                    lazyLayoutCacheWindow2 = null;
                    boolean zChangedInstance3 = $composer2.changedInstance(genres);
                    if (($dirty & 14) == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    invalid$iv2 = zChangedInstance3 | z7;
                    Object it$iv4 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                        Function1 function3 = (v2) -> {
                            return GenresGridSection$lambda$1$0$0(r0, r1, v2);
                        };
                        gridCells = gridCells;
                        modifier3 = modifier3;
                        lazyGridState = lazyGridState;
                        paddingValues2 = paddingValues2;
                        z5 = false;
                        vertical2 = vertical2;
                        horizontal2 = horizontal2;
                        flingBehavior2 = null;
                        z6 = false;
                        overscrollEffect2 = null;
                        lazyLayoutCacheWindow2 = null;
                        $composer2.updateRememberedValue(function3);
                        obj3 = function3;
                    } else {
                        Function1 function4 = (v2) -> {
                            return GenresGridSection$lambda$1$0$0(r0, r1, v2);
                        };
                        gridCells = gridCells;
                        modifier3 = modifier3;
                        lazyGridState = lazyGridState;
                        paddingValues2 = paddingValues2;
                        z5 = false;
                        vertical2 = vertical2;
                        horizontal2 = horizontal2;
                        flingBehavior2 = null;
                        z6 = false;
                        overscrollEffect2 = null;
                        lazyLayoutCacheWindow2 = null;
                        $composer2.updateRememberedValue(function4);
                        obj3 = function4;
                    }
                    LazyGridDslKt.LazyVerticalGrid(gridCells, modifier3, lazyGridState, paddingValues2, z5, vertical2, horizontal2, flingBehavior2, z6, overscrollEffect2, lazyLayoutCacheWindow2, (Function1) obj3, $composer2, 1772544, 0, 1936);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-896070841);
                    Modifier modifier$iv4 = modifier;
                    int $changed$iv2 = 14 & ($dirty >> 3);
                    Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, (14 & ($changed$iv2 >> 3)) | (112 & ($changed$iv2 >> 3)));
                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(15.0f)), $composer2, 6);
                    TextKt.Text-Nvy7gAk("Todos los Géneros", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleLarge(), $composer2, 1573254, 0, 131002);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                    Modifier modifierFocusable$default2 = FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null);
                    Arrangement.Horizontal horizontal6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    modifier2 = modifierFocusable$default2;
                    lazyListState = null;
                    paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, Dp.constructor-impl(4.0f), 1, (Object) null);
                    z2 = false;
                    horizontal = horizontal6;
                    vertical = null;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    boolean zChangedInstance4 = $composer2.changedInstance(genres);
                    if (($dirty & 14) == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv = zChangedInstance4 | z4;
                    Object it$iv5 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv4 = (v2) -> {
                            return GenresGridSection$lambda$2$0$0(r0, r1, v2);
                        };
                        modifier2 = modifier2;
                        lazyListState = null;
                        paddingValues = paddingValues;
                        z2 = false;
                        horizontal = horizontal;
                        vertical = null;
                        flingBehavior = null;
                        z3 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        $composer2.updateRememberedValue(value$iv4);
                        obj2 = value$iv4;
                    } else {
                        Object value$iv5 = (v2) -> {
                            return GenresGridSection$lambda$2$0$0(r0, r1, v2);
                        };
                        modifier2 = modifier2;
                        lazyListState = null;
                        paddingValues = paddingValues;
                        z2 = false;
                        horizontal = horizontal;
                        vertical = null;
                        flingBehavior = null;
                        z3 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        $composer2.updateRememberedValue(value$iv5);
                        obj2 = value$iv5;
                    }
                    LazyDslKt.LazyRow(modifier2, lazyListState, paddingValues, z2, horizontal, vertical, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj2, $composer2, 24966, 0, 1002);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier5 = modifier;
                boolean z9 = useGrid;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return GenresGridSection$lambda$3(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if ((i & 4) != 0) {
            if (($changed & 384) == 0) {
                i4 = $dirty;
                if ($composer2.changed(useGrid)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
            }
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 4) != 0) {
                    useGrid = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1959816316, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSection (GenresGridSection.kt:51)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv6 = GenreKt.getGeneros();
                    $composer2.updateRememberedValue(value$iv6);
                    obj = value$iv6;
                } else {
                    obj = it$iv;
                }
                genres = (List) obj;
                if (useGrid) {
                    $composer2.startReplaceGroup(-897325070);
                    LazyGridState gridState3 = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
                    Modifier modifier$iv5 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), ColorKt.Color(4279176975L), (Shape) null, 2, (Object) null), Dp.constructor-impl(24.0f), Dp.constructor-impl(16.0f));
                    Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv5 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer2, 0);
                    int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk("Géneros", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(12.0f), 7, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getHeadlineMedium(), $composer2, 1573302, 0, 131000);
                    Modifier modifierDesktopKeyboardScroll3 = DesktopKeyboardScrollKt.desktopKeyboardScroll(Modifier.Companion, gridState3, genres.size(), true);
                    GridCells adaptive3 = new GridCells.Adaptive(Dp.constructor-impl(160.0f), (DefaultConstructorMarker) null);
                    Arrangement.Horizontal horizontal7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    Arrangement.Vertical vertical5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    gridCells = adaptive3;
                    modifier3 = modifierDesktopKeyboardScroll3;
                    lazyGridState = gridState3;
                    paddingValues2 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(32.0f), 7, (Object) null);
                    z5 = false;
                    vertical2 = vertical5;
                    horizontal2 = horizontal7;
                    flingBehavior2 = null;
                    z6 = false;
                    overscrollEffect2 = null;
                    lazyLayoutCacheWindow2 = null;
                    boolean zChangedInstance5 = $composer2.changedInstance(genres);
                    if (($dirty & 14) == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    invalid$iv2 = zChangedInstance5 | z7;
                    Object it$iv6 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                        Function1 function5 = (v2) -> {
                            return GenresGridSection$lambda$1$0$0(r0, r1, v2);
                        };
                        gridCells = gridCells;
                        modifier3 = modifier3;
                        lazyGridState = lazyGridState;
                        paddingValues2 = paddingValues2;
                        z5 = false;
                        vertical2 = vertical2;
                        horizontal2 = horizontal2;
                        flingBehavior2 = null;
                        z6 = false;
                        overscrollEffect2 = null;
                        lazyLayoutCacheWindow2 = null;
                        $composer2.updateRememberedValue(function5);
                        obj3 = function5;
                    } else {
                        Function1 function6 = (v2) -> {
                            return GenresGridSection$lambda$1$0$0(r0, r1, v2);
                        };
                        gridCells = gridCells;
                        modifier3 = modifier3;
                        lazyGridState = lazyGridState;
                        paddingValues2 = paddingValues2;
                        z5 = false;
                        vertical2 = vertical2;
                        horizontal2 = horizontal2;
                        flingBehavior2 = null;
                        z6 = false;
                        overscrollEffect2 = null;
                        lazyLayoutCacheWindow2 = null;
                        $composer2.updateRememberedValue(function6);
                        obj3 = function6;
                    }
                    LazyGridDslKt.LazyVerticalGrid(gridCells, modifier3, lazyGridState, paddingValues2, z5, vertical2, horizontal2, flingBehavior2, z6, overscrollEffect2, lazyLayoutCacheWindow2, (Function1) obj3, $composer2, 1772544, 0, 1936);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-896070841);
                    Modifier modifier$iv6 = modifier;
                    int $changed$iv3 = 14 & ($dirty >> 3);
                    Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv6 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer2, (14 & ($changed$iv3 >> 3)) | (112 & ($changed$iv3 >> 3)));
                    int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(15.0f)), $composer2, 6);
                    TextKt.Text-Nvy7gAk("Todos los Géneros", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleLarge(), $composer2, 1573254, 0, 131002);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                    Modifier modifierFocusable$default3 = FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null);
                    Arrangement.Horizontal horizontal8 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    modifier2 = modifierFocusable$default3;
                    lazyListState = null;
                    paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, Dp.constructor-impl(4.0f), 1, (Object) null);
                    z2 = false;
                    horizontal = horizontal8;
                    vertical = null;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    boolean zChangedInstance6 = $composer2.changedInstance(genres);
                    if (($dirty & 14) == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv = zChangedInstance6 | z4;
                    Object it$iv7 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv7 = (v2) -> {
                            return GenresGridSection$lambda$2$0$0(r0, r1, v2);
                        };
                        modifier2 = modifier2;
                        lazyListState = null;
                        paddingValues = paddingValues;
                        z2 = false;
                        horizontal = horizontal;
                        vertical = null;
                        flingBehavior = null;
                        z3 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        $composer2.updateRememberedValue(value$iv7);
                        obj2 = value$iv7;
                    } else {
                        Object value$iv8 = (v2) -> {
                            return GenresGridSection$lambda$2$0$0(r0, r1, v2);
                        };
                        modifier2 = modifier2;
                        lazyListState = null;
                        paddingValues = paddingValues;
                        z2 = false;
                        horizontal = horizontal;
                        vertical = null;
                        flingBehavior = null;
                        z3 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        $composer2.updateRememberedValue(value$iv8);
                        obj2 = value$iv8;
                    }
                    LazyDslKt.LazyRow(modifier2, lazyListState, paddingValues, z2, horizontal, vertical, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj2, $composer2, 24966, 0, 1002);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier6 = modifier;
                boolean z10 = useGrid;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return GenresGridSection$lambda$3(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i4 = $dirty;
        i5 = 384;
        $dirty = i4 | i5;
        if (($dirty & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 4) != 0) {
                useGrid = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1959816316, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSection (GenresGridSection.kt:51)");
            }
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv9 = GenreKt.getGeneros();
                $composer2.updateRememberedValue(value$iv9);
                obj = value$iv9;
            } else {
                obj = it$iv;
            }
            genres = (List) obj;
            if (useGrid) {
                $composer2.startReplaceGroup(-897325070);
                LazyGridState gridState4 = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
                Modifier modifier$iv7 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), ColorKt.Color(4279176975L), (Shape) null, 2, (Object) null), Dp.constructor-impl(24.0f), Dp.constructor-impl(16.0f));
                Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv7 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer2, 0);
                int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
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
                Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("Géneros", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(12.0f), 7, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getHeadlineMedium(), $composer2, 1573302, 0, 131000);
                Modifier modifierDesktopKeyboardScroll4 = DesktopKeyboardScrollKt.desktopKeyboardScroll(Modifier.Companion, gridState4, genres.size(), true);
                GridCells adaptive4 = new GridCells.Adaptive(Dp.constructor-impl(160.0f), (DefaultConstructorMarker) null);
                Arrangement.Horizontal horizontal9 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                Arrangement.Vertical vertical6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                gridCells = adaptive4;
                modifier3 = modifierDesktopKeyboardScroll4;
                lazyGridState = gridState4;
                paddingValues2 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(32.0f), 7, (Object) null);
                z5 = false;
                vertical2 = vertical6;
                horizontal2 = horizontal9;
                flingBehavior2 = null;
                z6 = false;
                overscrollEffect2 = null;
                lazyLayoutCacheWindow2 = null;
                boolean zChangedInstance7 = $composer2.changedInstance(genres);
                if (($dirty & 14) == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                invalid$iv2 = zChangedInstance7 | z7;
                Object it$iv8 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                    Function1 function7 = (v2) -> {
                        return GenresGridSection$lambda$1$0$0(r0, r1, v2);
                    };
                    gridCells = gridCells;
                    modifier3 = modifier3;
                    lazyGridState = lazyGridState;
                    paddingValues2 = paddingValues2;
                    z5 = false;
                    vertical2 = vertical2;
                    horizontal2 = horizontal2;
                    flingBehavior2 = null;
                    z6 = false;
                    overscrollEffect2 = null;
                    lazyLayoutCacheWindow2 = null;
                    $composer2.updateRememberedValue(function7);
                    obj3 = function7;
                } else {
                    Function1 function8 = (v2) -> {
                        return GenresGridSection$lambda$1$0$0(r0, r1, v2);
                    };
                    gridCells = gridCells;
                    modifier3 = modifier3;
                    lazyGridState = lazyGridState;
                    paddingValues2 = paddingValues2;
                    z5 = false;
                    vertical2 = vertical2;
                    horizontal2 = horizontal2;
                    flingBehavior2 = null;
                    z6 = false;
                    overscrollEffect2 = null;
                    lazyLayoutCacheWindow2 = null;
                    $composer2.updateRememberedValue(function8);
                    obj3 = function8;
                }
                LazyGridDslKt.LazyVerticalGrid(gridCells, modifier3, lazyGridState, paddingValues2, z5, vertical2, horizontal2, flingBehavior2, z6, overscrollEffect2, lazyLayoutCacheWindow2, (Function1) obj3, $composer2, 1772544, 0, 1936);
                $composer2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-896070841);
                Modifier modifier$iv8 = modifier;
                int $changed$iv4 = 14 & ($dirty >> 3);
                Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv8 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer2, (14 & ($changed$iv4 >> 3)) | (112 & ($changed$iv4 >> 3)));
                int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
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
                Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(15.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk("Todos los Géneros", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleLarge(), $composer2, 1573254, 0, 131002);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                Modifier modifierFocusable$default4 = FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null);
                Arrangement.Horizontal horizontal10 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                modifier2 = modifierFocusable$default4;
                lazyListState = null;
                paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, Dp.constructor-impl(4.0f), 1, (Object) null);
                z2 = false;
                horizontal = horizontal10;
                vertical = null;
                flingBehavior = null;
                z3 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                boolean zChangedInstance8 = $composer2.changedInstance(genres);
                if (($dirty & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv = zChangedInstance8 | z4;
                Object it$iv9 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv10 = (v2) -> {
                        return GenresGridSection$lambda$2$0$0(r0, r1, v2);
                    };
                    modifier2 = modifier2;
                    lazyListState = null;
                    paddingValues = paddingValues;
                    z2 = false;
                    horizontal = horizontal;
                    vertical = null;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer2.updateRememberedValue(value$iv10);
                    obj2 = value$iv10;
                } else {
                    Object value$iv11 = (v2) -> {
                        return GenresGridSection$lambda$2$0$0(r0, r1, v2);
                    };
                    modifier2 = modifier2;
                    lazyListState = null;
                    paddingValues = paddingValues;
                    z2 = false;
                    horizontal = horizontal;
                    vertical = null;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer2.updateRememberedValue(value$iv11);
                    obj2 = value$iv11;
                }
                LazyDslKt.LazyRow(modifier2, lazyListState, paddingValues, z2, horizontal, vertical, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj2, $composer2, 24966, 0, 1002);
                $composer2.endNode();
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier7 = modifier;
            boolean z11 = useGrid;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return GenresGridSection$lambda$3(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final Object GenresGridSection$lambda$1$0$0$0(Genre it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSlug();
    }

    private static final Unit GenresGridSection$lambda$1$0$0(final List $genres, final Function1 $onGenreClick, LazyGridScope $this$LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter($this$LazyVerticalGrid, "$this$LazyVerticalGrid");
        final Function1 key$iv = GenresGridSectionKt::GenresGridSection$lambda$1$0$0$0;
        final Function1 contentType$iv = new Function1() { // from class: com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSectionKt$GenresGridSection$lambda$1$0$0$$inlined$items$default$1
            private static Void invoke$177114cc() {
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return null;
            }
        };
        $this$LazyVerticalGrid.items($genres.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSectionKt$GenresGridSection$lambda$1$0$0$$inlined$items$default$2
            private Object invoke(int index) {
                return key$iv.invoke($genres.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return key$iv.invoke($genres.get(((Number) p1).intValue()));
            }
        } : null, (Function2) null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSectionKt$GenresGridSection$lambda$1$0$0$$inlined$items$default$4
            private Object invoke(int index) {
                return contentType$iv.invoke($genres.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return contentType$iv.invoke($genres.get(((Number) p1).intValue()));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1117249557, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSectionKt$GenresGridSection$lambda$1$0$0$$inlined$items$default$5
            @FunctionKeyMeta(key = -1117249557, startOffset = 31394, endOffset = 31432)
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
                    ComposerKt.traceEventStart(-1117249557, $dirty, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:684)");
                }
                int $changed2 = 14 & $dirty;
                Genre genre = (Genre) $genres.get(it);
                $composer.startReplaceGroup(-1157801085);
                Genre genre2 = genre;
                boolean invalid$iv = $composer.changed($onGenreClick) | (((($changed2 & 112) ^ 48) > 32 && $composer.changedInstance(genre)) || ($changed2 & 48) == 32);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (Function0) new GenresGridSectionKt$GenresGridSection$1$1$1$2$1$1($onGenreClick, genre);
                    genre2 = genre2;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                GenresGridSectionKt.GenreCard(genre2, (Function0) obj, null, $composer, Genre.$stable | (14 & ($changed2 >> 3)), 4);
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
                        ComposerKt.traceEventStart(-1117249557, i, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:684)");
                    }
                    Object obj2 = $genres.get(iIntValue);
                    int i2 = 14 & i;
                    Genre genre = (Genre) obj2;
                    composer.startReplaceGroup(-1157801085);
                    Genre genre2 = genre;
                    boolean zChanged = composer.changed($onGenreClick) | ((((i2 & 112) ^ 48) > 32 && composer.changedInstance(genre)) || (i2 & 48) == 32);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        GenresGridSectionKt$GenresGridSection$1$1$1$2$1$1 genresGridSectionKt$GenresGridSection$1$1$1$2$1$1 = new GenresGridSectionKt$GenresGridSection$1$1$1$2$1$1($onGenreClick, genre);
                        genre2 = genre2;
                        composer.updateRememberedValue(genresGridSectionKt$GenresGridSection$1$1$1$2$1$1);
                        obj = genresGridSectionKt$GenresGridSection$1$1$1$2$1$1;
                    } else {
                        obj = objRememberedValue;
                    }
                    GenresGridSectionKt.GenreCard(genre2, (Function0) obj, null, composer, Genre.$stable | (14 & (i2 >> 3)), 4);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    private static final Object GenresGridSection$lambda$2$0$0$0(Genre it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSlug();
    }

    private static final Unit GenresGridSection$lambda$2$0$0(final List $genres, final Function1 $onGenreClick, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final Function1 key$iv = GenresGridSectionKt::GenresGridSection$lambda$2$0$0$0;
        final Function1 contentType$iv = new Function1() { // from class: com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSectionKt$GenresGridSection$lambda$2$0$0$$inlined$items$default$1
            private static Void invoke$177114cc() {
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return null;
            }
        };
        $this$LazyRow.items($genres.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSectionKt$GenresGridSection$lambda$2$0$0$$inlined$items$default$2
            private Object invoke(int index) {
                return key$iv.invoke($genres.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return key$iv.invoke($genres.get(((Number) p1).intValue()));
            }
        } : null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSectionKt$GenresGridSection$lambda$2$0$0$$inlined$items$default$3
            private Object invoke(int index) {
                return contentType$iv.invoke($genres.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return contentType$iv.invoke($genres.get(((Number) p1).intValue()));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSectionKt$GenresGridSection$lambda$2$0$0$$inlined$items$default$4
            @FunctionKeyMeta(key = 802480018, startOffset = 8961, endOffset = 8999)
            @Composable
            private void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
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
                    ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                }
                int $changed2 = 14 & $dirty;
                Genre genre = (Genre) $genres.get(it);
                $composer.startReplaceGroup(42395669);
                Genre genre2 = genre;
                boolean invalid$iv = $composer.changed($onGenreClick) | (((($changed2 & 112) ^ 48) > 32 && $composer.changedInstance(genre)) || ($changed2 & 48) == 32);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (Function0) new GenresGridSectionKt$GenresGridSection$2$1$1$2$1$1($onGenreClick, genre);
                    genre2 = genre2;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                Modifier modifier = SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(160.0f));
                int i = Genre.$stable;
                GenresGridSectionKt.GenreCard(genre2, (Function0) obj, modifier, $composer, 384 | (14 & ($changed2 >> 3)), 0);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                Object obj;
                LazyItemScope lazyItemScope = (LazyItemScope) p1;
                int iIntValue = ((Number) p2).intValue();
                Composer composer = (Composer) p3;
                int iIntValue2 = ((Number) p4).intValue();
                int i = iIntValue2;
                if ((iIntValue2 & 6) == 0) {
                    i |= composer.changed(lazyItemScope) ? 4 : 2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= composer.changed(iIntValue) ? 32 : 16;
                }
                if (!composer.shouldExecute((i & 147) != 146, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(802480018, i, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                    }
                    Object obj2 = $genres.get(iIntValue);
                    int i2 = 14 & i;
                    Genre genre = (Genre) obj2;
                    composer.startReplaceGroup(42395669);
                    Genre genre2 = genre;
                    boolean zChanged = composer.changed($onGenreClick) | ((((i2 & 112) ^ 48) > 32 && composer.changedInstance(genre)) || (i2 & 48) == 32);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        GenresGridSectionKt$GenresGridSection$2$1$1$2$1$1 genresGridSectionKt$GenresGridSection$2$1$1$2$1$1 = new GenresGridSectionKt$GenresGridSection$2$1$1$2$1$1($onGenreClick, genre);
                        genre2 = genre2;
                        composer.updateRememberedValue(genresGridSectionKt$GenresGridSection$2$1$1$2$1$1);
                        obj = genresGridSectionKt$GenresGridSection$2$1$1$2$1$1;
                    } else {
                        obj = objRememberedValue;
                    }
                    Modifier modifier = SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(160.0f));
                    int i3 = Genre.$stable;
                    GenresGridSectionKt.GenreCard(genre2, (Function0) obj, modifier, composer, 384 | (14 & (i2 >> 3)), 0);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x0096  */
    /* JADX WARN: Code duplicated, block: B:32:0x009a  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:43:0x0170  */
    /* JADX WARN: Code duplicated, block: B:46:0x0184  */
    /* JADX WARN: Code duplicated, block: B:47:0x0190  */
    /* JADX WARN: Code duplicated, block: B:51:0x024f  */
    /* JADX WARN: Code duplicated, block: B:54:0x025f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0272 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1992461126, startOffset = 4679, endOffset = 5389)
    @Composable
    public static final void GenreCard(Genre genre, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(1992461126);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(genre) : $composer2.changedInstance(genre) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1992461126, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenreCard (GenresGridSection.kt:123)");
                }
                Modifier modifier$iv = ClickableKt.clickable-oSLSa3U$default(BackgroundKt.background$default(ClipKt.clip(SizeKt.height-3ABfNKs(modifier, Dp.constructor-impl(60.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(genre.m573getColorStart0d7_KjU()), Color.box-impl(genre.m574getColorEnd0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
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
                TextKt.Text-Nvy7gAk(genre.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), $composer2, 1573248, 0, 129978);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return GenreCard$lambda$1(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if (($dirty & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 4) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1992461126, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenreCard (GenresGridSection.kt:123)");
            }
            Modifier modifier$iv2 = ClickableKt.clickable-oSLSa3U$default(BackgroundKt.background$default(ClipKt.clip(SizeKt.height-3ABfNKs(modifier, Dp.constructor-impl(60.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(genre.m573getColorStart0d7_KjU()), Color.box-impl(genre.m574getColorEnd0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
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
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(genre.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), $composer2, 1573248, 0, 129978);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return GenreCard$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0077  */
    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    /* JADX WARN: Code duplicated, block: B:26:0x0094  */
    /* JADX WARN: Code duplicated, block: B:27:0x009a  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00db  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:47:0x010d  */
    /* JADX WARN: Code duplicated, block: B:50:0x011b  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:55:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:59:0x0300  */
    /* JADX WARN: Code duplicated, block: B:60:0x0304  */
    /* JADX WARN: Code duplicated, block: B:63:0x0316  */
    /* JADX WARN: Code duplicated, block: B:66:0x0325  */
    /* JADX WARN: Code duplicated, block: B:69:0x0382  */
    /* JADX WARN: Code duplicated, block: B:71:0x0403  */
    /* JADX WARN: Code duplicated, block: B:74:0x0417  */
    /* JADX WARN: Code duplicated, block: B:75:0x0423  */
    /* JADX WARN: Code duplicated, block: B:78:0x0538  */
    /* JADX WARN: Code duplicated, block: B:79:0x053c  */
    /* JADX WARN: Code duplicated, block: B:82:0x054e  */
    /* JADX WARN: Code duplicated, block: B:85:0x055e  */
    /* JADX WARN: Code duplicated, block: B:91:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:94:0x05c9  */
    private static final Unit GenresGridSection$lambda$3(Function1 $onGenreClick, Modifier $modifier, boolean $useGrid, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object objRememberedValue;
        Object obj;
        List list;
        Function0 constructor;
        Modifier modifier;
        LazyListState lazyListState;
        PaddingValues paddingValues;
        boolean z2;
        Arrangement.Horizontal horizontal;
        Alignment.Vertical vertical;
        FlingBehavior flingBehavior;
        boolean z3;
        OverscrollEffect overscrollEffect;
        LazyLayoutCacheWindow lazyLayoutCacheWindow;
        boolean z4;
        boolean z5;
        Object obj2;
        Function0 constructor2;
        GridCells gridCells;
        Modifier modifier2;
        LazyGridState lazyGridState;
        PaddingValues paddingValues2;
        boolean z6;
        Arrangement.Vertical vertical2;
        Arrangement.Horizontal horizontal2;
        FlingBehavior flingBehavior2;
        boolean z7;
        OverscrollEffect overscrollEffect2;
        LazyLayoutCacheWindow lazyLayoutCacheWindow2;
        boolean z8;
        boolean z9;
        Object obj3;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        boolean z10 = $useGrid;
        Modifier modifier3 = $modifier;
        Intrinsics.checkNotNullParameter($onGenreClick, "onGenreClick");
        Composer composerStartRestartGroup = $composer.startRestartGroup(1959816316);
        int i5 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i5 |= composerStartRestartGroup.changedInstance($onGenreClick) ? 4 : 2;
        }
        if (($$default & 2) == 0) {
            if ((iUpdateChangedFlags & 48) == 0) {
                i = i5;
                i2 = composerStartRestartGroup.changed(modifier3) ? 32 : 16;
            }
            if (($$default & 4) != 0) {
                if ((iUpdateChangedFlags & 384) == 0) {
                    i3 = i5;
                    if (composerStartRestartGroup.changed(z10)) {
                        i4 = 256;
                    } else {
                        i4 = 128;
                    }
                }
                if ((i5 & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                    if (($$default & 2) != 0) {
                        modifier3 = (Modifier) Modifier.Companion;
                    }
                    if (($$default & 4) != 0) {
                        z10 = false;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1959816316, i5, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSection (GenresGridSection.kt:51)");
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        List<Genre> generos = GenreKt.getGeneros();
                        composerStartRestartGroup.updateRememberedValue(generos);
                        obj = generos;
                    } else {
                        obj = objRememberedValue;
                    }
                    list = (List) obj;
                    if (z10) {
                        composerStartRestartGroup.startReplaceGroup(-897325070);
                        LazyGridState lazyGridStateRememberLazyGridState = LazyGridStateKt.rememberLazyGridState(0, 0, composerStartRestartGroup, 0, 3);
                        Modifier modifier4 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, (Object) null), ColorKt.Color(4279176975L), (Shape) null, 2, (Object) null), Dp.constructor-impl(24.0f), Dp.constructor-impl(16.0f));
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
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
                        Composer composer = Updater.constructor-impl(composerStartRestartGroup);
                        Updater.set-impl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl(composer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl(composer, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        TextKt.Text-Nvy7gAk("Géneros", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(12.0f), 7, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getHeadlineMedium(), composerStartRestartGroup, 1573302, 0, 131000);
                        Modifier modifierDesktopKeyboardScroll = DesktopKeyboardScrollKt.desktopKeyboardScroll(Modifier.Companion, lazyGridStateRememberLazyGridState, list.size(), true);
                        GridCells adaptive = new GridCells.Adaptive(Dp.constructor-impl(160.0f), (DefaultConstructorMarker) null);
                        Arrangement.Horizontal horizontal3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                        Arrangement.Vertical vertical3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                        gridCells = adaptive;
                        modifier2 = modifierDesktopKeyboardScroll;
                        lazyGridState = lazyGridStateRememberLazyGridState;
                        paddingValues2 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(32.0f), 7, (Object) null);
                        z6 = false;
                        vertical2 = vertical3;
                        horizontal2 = horizontal3;
                        flingBehavior2 = null;
                        z7 = false;
                        overscrollEffect2 = null;
                        lazyLayoutCacheWindow2 = null;
                        boolean zChangedInstance = composerStartRestartGroup.changedInstance(list);
                        if ((i5 & 14) == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = zChangedInstance | z8;
                        Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!z9 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Function1 function1 = (v2) -> {
                                return GenresGridSection$lambda$1$0$0(r0, r1, v2);
                            };
                            gridCells = gridCells;
                            modifier2 = modifier2;
                            lazyGridState = lazyGridState;
                            paddingValues2 = paddingValues2;
                            z6 = false;
                            vertical2 = vertical2;
                            horizontal2 = horizontal2;
                            flingBehavior2 = null;
                            z7 = false;
                            overscrollEffect2 = null;
                            lazyLayoutCacheWindow2 = null;
                            composerStartRestartGroup.updateRememberedValue(function1);
                            obj3 = function1;
                        } else {
                            obj3 = objRememberedValue2;
                        }
                        LazyGridDslKt.LazyVerticalGrid(gridCells, modifier2, lazyGridState, paddingValues2, z6, vertical2, horizontal2, flingBehavior2, z7, overscrollEffect2, lazyLayoutCacheWindow2, (Function1) obj3, composerStartRestartGroup, 1772544, 0, 1936);
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-896070841);
                        int i6 = 14 & (i5 >> 3);
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, (14 & (i6 >> 3)) | (112 & (i6 >> 3)));
                        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
                        Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
                        Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl(composer2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl(composer2, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(15.0f)), composerStartRestartGroup, 6);
                        TextKt.Text-Nvy7gAk("Todos los Géneros", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleLarge(), composerStartRestartGroup, 1573254, 0, 131002);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composerStartRestartGroup, 6);
                        Modifier modifierFocusable$default = FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null);
                        Arrangement.Horizontal horizontal4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                        modifier = modifierFocusable$default;
                        lazyListState = null;
                        paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, Dp.constructor-impl(4.0f), 1, (Object) null);
                        z2 = false;
                        horizontal = horizontal4;
                        vertical = null;
                        flingBehavior = null;
                        z3 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(list);
                        if ((i5 & 14) == 4) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = zChangedInstance2 | z4;
                        Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!z5 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                            Function1 function2 = (v2) -> {
                                return GenresGridSection$lambda$2$0$0(r0, r1, v2);
                            };
                            modifier = modifier;
                            lazyListState = null;
                            paddingValues = paddingValues;
                            z2 = false;
                            horizontal = horizontal;
                            vertical = null;
                            flingBehavior = null;
                            z3 = false;
                            overscrollEffect = null;
                            lazyLayoutCacheWindow = null;
                            composerStartRestartGroup.updateRememberedValue(function2);
                            obj2 = function2;
                        } else {
                            obj2 = objRememberedValue3;
                        }
                        LazyDslKt.LazyRow(modifier, lazyListState, paddingValues, z2, horizontal, vertical, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj2, composerStartRestartGroup, 24966, 0, 1002);
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier5 = modifier3;
                    boolean z11 = z10;
                    scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                        return GenresGridSection$lambda$3(r1, r2, r3, r4, r5, v5, v6);
                    });
                }
                return Unit.INSTANCE;
            }
            i3 = i5;
            i4 = 384;
            i5 = i3 | i4;
            if ((i5 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                if (($$default & 2) != 0) {
                    modifier3 = (Modifier) Modifier.Companion;
                }
                if (($$default & 4) != 0) {
                    z10 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1959816316, i5, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSection (GenresGridSection.kt:51)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    List<Genre> generos2 = GenreKt.getGeneros();
                    composerStartRestartGroup.updateRememberedValue(generos2);
                    obj = generos2;
                } else {
                    obj = objRememberedValue;
                }
                list = (List) obj;
                if (z10) {
                    composerStartRestartGroup.startReplaceGroup(-897325070);
                    LazyGridState lazyGridStateRememberLazyGridState2 = LazyGridStateKt.rememberLazyGridState(0, 0, composerStartRestartGroup, 0, 3);
                    Modifier modifier6 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, (Object) null), ColorKt.Color(4279176975L), (Shape) null, 2, (Object) null), Dp.constructor-impl(24.0f), Dp.constructor-impl(16.0f));
                    MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier6);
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
                    Composer composer3 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer3, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer3, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk("Géneros", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(12.0f), 7, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getHeadlineMedium(), composerStartRestartGroup, 1573302, 0, 131000);
                    Modifier modifierDesktopKeyboardScroll2 = DesktopKeyboardScrollKt.desktopKeyboardScroll(Modifier.Companion, lazyGridStateRememberLazyGridState2, list.size(), true);
                    GridCells adaptive2 = new GridCells.Adaptive(Dp.constructor-impl(160.0f), (DefaultConstructorMarker) null);
                    Arrangement.Horizontal horizontal5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    Arrangement.Vertical vertical4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    gridCells = adaptive2;
                    modifier2 = modifierDesktopKeyboardScroll2;
                    lazyGridState = lazyGridStateRememberLazyGridState2;
                    paddingValues2 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(32.0f), 7, (Object) null);
                    z6 = false;
                    vertical2 = vertical4;
                    horizontal2 = horizontal5;
                    flingBehavior2 = null;
                    z7 = false;
                    overscrollEffect2 = null;
                    lazyLayoutCacheWindow2 = null;
                    boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(list);
                    if ((i5 & 14) == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = zChangedInstance3 | z8;
                    Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (z9) {
                        Function1 function3 = (v2) -> {
                            return GenresGridSection$lambda$1$0$0(r0, r1, v2);
                        };
                        gridCells = gridCells;
                        modifier2 = modifier2;
                        lazyGridState = lazyGridState;
                        paddingValues2 = paddingValues2;
                        z6 = false;
                        vertical2 = vertical2;
                        horizontal2 = horizontal2;
                        flingBehavior2 = null;
                        z7 = false;
                        overscrollEffect2 = null;
                        lazyLayoutCacheWindow2 = null;
                        composerStartRestartGroup.updateRememberedValue(function3);
                        obj3 = function3;
                    } else {
                        Function1 function4 = (v2) -> {
                            return GenresGridSection$lambda$1$0$0(r0, r1, v2);
                        };
                        gridCells = gridCells;
                        modifier2 = modifier2;
                        lazyGridState = lazyGridState;
                        paddingValues2 = paddingValues2;
                        z6 = false;
                        vertical2 = vertical2;
                        horizontal2 = horizontal2;
                        flingBehavior2 = null;
                        z7 = false;
                        overscrollEffect2 = null;
                        lazyLayoutCacheWindow2 = null;
                        composerStartRestartGroup.updateRememberedValue(function4);
                        obj3 = function4;
                    }
                    LazyGridDslKt.LazyVerticalGrid(gridCells, modifier2, lazyGridState, paddingValues2, z6, vertical2, horizontal2, flingBehavior2, z7, overscrollEffect2, lazyLayoutCacheWindow2, (Function1) obj3, composerStartRestartGroup, 1772544, 0, 1936);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-896070841);
                    int i7 = 14 & (i5 >> 3);
                    MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, (14 & (i7 >> 3)) | (112 & (i7 >> 3)));
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
                    Composer composer4 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer4, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer4, Integer.valueOf(iHashCode4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer4, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(15.0f)), composerStartRestartGroup, 6);
                    TextKt.Text-Nvy7gAk("Todos los Géneros", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleLarge(), composerStartRestartGroup, 1573254, 0, 131002);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composerStartRestartGroup, 6);
                    Modifier modifierFocusable$default2 = FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null);
                    Arrangement.Horizontal horizontal6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    modifier = modifierFocusable$default2;
                    lazyListState = null;
                    paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, Dp.constructor-impl(4.0f), 1, (Object) null);
                    z2 = false;
                    horizontal = horizontal6;
                    vertical = null;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(list);
                    if ((i5 & 14) == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = zChangedInstance4 | z4;
                    Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (z5) {
                        Function1 function5 = (v2) -> {
                            return GenresGridSection$lambda$2$0$0(r0, r1, v2);
                        };
                        modifier = modifier;
                        lazyListState = null;
                        paddingValues = paddingValues;
                        z2 = false;
                        horizontal = horizontal;
                        vertical = null;
                        flingBehavior = null;
                        z3 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        composerStartRestartGroup.updateRememberedValue(function5);
                        obj2 = function5;
                    } else {
                        Function1 function6 = (v2) -> {
                            return GenresGridSection$lambda$2$0$0(r0, r1, v2);
                        };
                        modifier = modifier;
                        lazyListState = null;
                        paddingValues = paddingValues;
                        z2 = false;
                        horizontal = horizontal;
                        vertical = null;
                        flingBehavior = null;
                        z3 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        composerStartRestartGroup.updateRememberedValue(function6);
                        obj2 = function6;
                    }
                    LazyDslKt.LazyRow(modifier, lazyListState, paddingValues, z2, horizontal, vertical, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj2, composerStartRestartGroup, 24966, 0, 1002);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier7 = modifier3;
                boolean z12 = z10;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return GenresGridSection$lambda$3(r1, r2, r3, r4, r5, v5, v6);
                });
            }
            return Unit.INSTANCE;
        }
        i = i5;
        i2 = 48;
        i5 = i | i2;
        if (($$default & 4) != 0) {
            if ((iUpdateChangedFlags & 384) == 0) {
                i3 = i5;
                if (composerStartRestartGroup.changed(z10)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
            }
            if ((i5 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                if (($$default & 2) != 0) {
                    modifier3 = (Modifier) Modifier.Companion;
                }
                if (($$default & 4) != 0) {
                    z10 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1959816316, i5, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSection (GenresGridSection.kt:51)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    List<Genre> generos3 = GenreKt.getGeneros();
                    composerStartRestartGroup.updateRememberedValue(generos3);
                    obj = generos3;
                } else {
                    obj = objRememberedValue;
                }
                list = (List) obj;
                if (z10) {
                    composerStartRestartGroup.startReplaceGroup(-897325070);
                    LazyGridState lazyGridStateRememberLazyGridState3 = LazyGridStateKt.rememberLazyGridState(0, 0, composerStartRestartGroup, 0, 3);
                    Modifier modifier8 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, (Object) null), ColorKt.Color(4279176975L), (Shape) null, 2, (Object) null), Dp.constructor-impl(24.0f), Dp.constructor-impl(16.0f));
                    MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                    int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier8);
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
                    Composer composer5 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer5, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer5, Integer.valueOf(iHashCode5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer5, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk("Géneros", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(12.0f), 7, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getHeadlineMedium(), composerStartRestartGroup, 1573302, 0, 131000);
                    Modifier modifierDesktopKeyboardScroll3 = DesktopKeyboardScrollKt.desktopKeyboardScroll(Modifier.Companion, lazyGridStateRememberLazyGridState3, list.size(), true);
                    GridCells adaptive3 = new GridCells.Adaptive(Dp.constructor-impl(160.0f), (DefaultConstructorMarker) null);
                    Arrangement.Horizontal horizontal7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    Arrangement.Vertical vertical5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    gridCells = adaptive3;
                    modifier2 = modifierDesktopKeyboardScroll3;
                    lazyGridState = lazyGridStateRememberLazyGridState3;
                    paddingValues2 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(32.0f), 7, (Object) null);
                    z6 = false;
                    vertical2 = vertical5;
                    horizontal2 = horizontal7;
                    flingBehavior2 = null;
                    z7 = false;
                    overscrollEffect2 = null;
                    lazyLayoutCacheWindow2 = null;
                    boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(list);
                    if ((i5 & 14) == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = zChangedInstance5 | z8;
                    Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (z9) {
                        Function1 function7 = (v2) -> {
                            return GenresGridSection$lambda$1$0$0(r0, r1, v2);
                        };
                        gridCells = gridCells;
                        modifier2 = modifier2;
                        lazyGridState = lazyGridState;
                        paddingValues2 = paddingValues2;
                        z6 = false;
                        vertical2 = vertical2;
                        horizontal2 = horizontal2;
                        flingBehavior2 = null;
                        z7 = false;
                        overscrollEffect2 = null;
                        lazyLayoutCacheWindow2 = null;
                        composerStartRestartGroup.updateRememberedValue(function7);
                        obj3 = function7;
                    } else {
                        Function1 function8 = (v2) -> {
                            return GenresGridSection$lambda$1$0$0(r0, r1, v2);
                        };
                        gridCells = gridCells;
                        modifier2 = modifier2;
                        lazyGridState = lazyGridState;
                        paddingValues2 = paddingValues2;
                        z6 = false;
                        vertical2 = vertical2;
                        horizontal2 = horizontal2;
                        flingBehavior2 = null;
                        z7 = false;
                        overscrollEffect2 = null;
                        lazyLayoutCacheWindow2 = null;
                        composerStartRestartGroup.updateRememberedValue(function8);
                        obj3 = function8;
                    }
                    LazyGridDslKt.LazyVerticalGrid(gridCells, modifier2, lazyGridState, paddingValues2, z6, vertical2, horizontal2, flingBehavior2, z7, overscrollEffect2, lazyLayoutCacheWindow2, (Function1) obj3, composerStartRestartGroup, 1772544, 0, 1936);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-896070841);
                    int i8 = 14 & (i5 >> 3);
                    MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, (14 & (i8 >> 3)) | (112 & (i8 >> 3)));
                    int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
                    Composer composer6 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer6, measurePolicyColumnMeasurePolicy6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer6, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer6, Integer.valueOf(iHashCode6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer6, modifierMaterializeModifier6, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(15.0f)), composerStartRestartGroup, 6);
                    TextKt.Text-Nvy7gAk("Todos los Géneros", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleLarge(), composerStartRestartGroup, 1573254, 0, 131002);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composerStartRestartGroup, 6);
                    Modifier modifierFocusable$default3 = FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null);
                    Arrangement.Horizontal horizontal8 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    modifier = modifierFocusable$default3;
                    lazyListState = null;
                    paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, Dp.constructor-impl(4.0f), 1, (Object) null);
                    z2 = false;
                    horizontal = horizontal8;
                    vertical = null;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(list);
                    if ((i5 & 14) == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = zChangedInstance6 | z4;
                    Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (z5) {
                        Function1 function9 = (v2) -> {
                            return GenresGridSection$lambda$2$0$0(r0, r1, v2);
                        };
                        modifier = modifier;
                        lazyListState = null;
                        paddingValues = paddingValues;
                        z2 = false;
                        horizontal = horizontal;
                        vertical = null;
                        flingBehavior = null;
                        z3 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        composerStartRestartGroup.updateRememberedValue(function9);
                        obj2 = function9;
                    } else {
                        Function1 function10 = (v2) -> {
                            return GenresGridSection$lambda$2$0$0(r0, r1, v2);
                        };
                        modifier = modifier;
                        lazyListState = null;
                        paddingValues = paddingValues;
                        z2 = false;
                        horizontal = horizontal;
                        vertical = null;
                        flingBehavior = null;
                        z3 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        composerStartRestartGroup.updateRememberedValue(function10);
                        obj2 = function10;
                    }
                    LazyDslKt.LazyRow(modifier, lazyListState, paddingValues, z2, horizontal, vertical, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj2, composerStartRestartGroup, 24966, 0, 1002);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier9 = modifier3;
                boolean z13 = z10;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return GenresGridSection$lambda$3(r1, r2, r3, r4, r5, v5, v6);
                });
            }
            return Unit.INSTANCE;
        }
        i3 = i5;
        i4 = 384;
        i5 = i3 | i4;
        if ((i5 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
            if (($$default & 2) != 0) {
                modifier3 = (Modifier) Modifier.Companion;
            }
            if (($$default & 4) != 0) {
                z10 = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1959816316, i5, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenresGridSection (GenresGridSection.kt:51)");
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                List<Genre> generos4 = GenreKt.getGeneros();
                composerStartRestartGroup.updateRememberedValue(generos4);
                obj = generos4;
            } else {
                obj = objRememberedValue;
            }
            list = (List) obj;
            if (z10) {
                composerStartRestartGroup.startReplaceGroup(-897325070);
                LazyGridState lazyGridStateRememberLazyGridState4 = LazyGridStateKt.rememberLazyGridState(0, 0, composerStartRestartGroup, 0, 3);
                Modifier modifier10 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, (Object) null), ColorKt.Color(4279176975L), (Shape) null, 2, (Object) null), Dp.constructor-impl(24.0f), Dp.constructor-impl(16.0f));
                MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier10);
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
                Composer composer7 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer7, measurePolicyColumnMeasurePolicy7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer7, currentCompositionLocalMap7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer7, Integer.valueOf(iHashCode7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer7, modifierMaterializeModifier7, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("Géneros", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(12.0f), 7, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getHeadlineMedium(), composerStartRestartGroup, 1573302, 0, 131000);
                Modifier modifierDesktopKeyboardScroll4 = DesktopKeyboardScrollKt.desktopKeyboardScroll(Modifier.Companion, lazyGridStateRememberLazyGridState4, list.size(), true);
                GridCells adaptive4 = new GridCells.Adaptive(Dp.constructor-impl(160.0f), (DefaultConstructorMarker) null);
                Arrangement.Horizontal horizontal9 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                Arrangement.Vertical vertical6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                gridCells = adaptive4;
                modifier2 = modifierDesktopKeyboardScroll4;
                lazyGridState = lazyGridStateRememberLazyGridState4;
                paddingValues2 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(32.0f), 7, (Object) null);
                z6 = false;
                vertical2 = vertical6;
                horizontal2 = horizontal9;
                flingBehavior2 = null;
                z7 = false;
                overscrollEffect2 = null;
                lazyLayoutCacheWindow2 = null;
                boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(list);
                if ((i5 & 14) == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = zChangedInstance7 | z8;
                Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (z9) {
                    Function1 function11 = (v2) -> {
                        return GenresGridSection$lambda$1$0$0(r0, r1, v2);
                    };
                    gridCells = gridCells;
                    modifier2 = modifier2;
                    lazyGridState = lazyGridState;
                    paddingValues2 = paddingValues2;
                    z6 = false;
                    vertical2 = vertical2;
                    horizontal2 = horizontal2;
                    flingBehavior2 = null;
                    z7 = false;
                    overscrollEffect2 = null;
                    lazyLayoutCacheWindow2 = null;
                    composerStartRestartGroup.updateRememberedValue(function11);
                    obj3 = function11;
                } else {
                    Function1 function12 = (v2) -> {
                        return GenresGridSection$lambda$1$0$0(r0, r1, v2);
                    };
                    gridCells = gridCells;
                    modifier2 = modifier2;
                    lazyGridState = lazyGridState;
                    paddingValues2 = paddingValues2;
                    z6 = false;
                    vertical2 = vertical2;
                    horizontal2 = horizontal2;
                    flingBehavior2 = null;
                    z7 = false;
                    overscrollEffect2 = null;
                    lazyLayoutCacheWindow2 = null;
                    composerStartRestartGroup.updateRememberedValue(function12);
                    obj3 = function12;
                }
                LazyGridDslKt.LazyVerticalGrid(gridCells, modifier2, lazyGridState, paddingValues2, z6, vertical2, horizontal2, flingBehavior2, z7, overscrollEffect2, lazyLayoutCacheWindow2, (Function1) obj3, composerStartRestartGroup, 1772544, 0, 1936);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-896070841);
                int i9 = 14 & (i5 >> 3);
                MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, (14 & (i9 >> 3)) | (112 & (i9 >> 3)));
                int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
                Composer composer8 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer8, measurePolicyColumnMeasurePolicy8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer8, currentCompositionLocalMap8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer8, Integer.valueOf(iHashCode8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer8, modifierMaterializeModifier8, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(15.0f)), composerStartRestartGroup, 6);
                TextKt.Text-Nvy7gAk("Todos los Géneros", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleLarge(), composerStartRestartGroup, 1573254, 0, 131002);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composerStartRestartGroup, 6);
                Modifier modifierFocusable$default4 = FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null);
                Arrangement.Horizontal horizontal10 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                modifier = modifierFocusable$default4;
                lazyListState = null;
                paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, Dp.constructor-impl(4.0f), 1, (Object) null);
                z2 = false;
                horizontal = horizontal10;
                vertical = null;
                flingBehavior = null;
                z3 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                boolean zChangedInstance8 = composerStartRestartGroup.changedInstance(list);
                if ((i5 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = zChangedInstance8 | z4;
                Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    Function1 function13 = (v2) -> {
                        return GenresGridSection$lambda$2$0$0(r0, r1, v2);
                    };
                    modifier = modifier;
                    lazyListState = null;
                    paddingValues = paddingValues;
                    z2 = false;
                    horizontal = horizontal;
                    vertical = null;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    composerStartRestartGroup.updateRememberedValue(function13);
                    obj2 = function13;
                } else {
                    Function1 function14 = (v2) -> {
                        return GenresGridSection$lambda$2$0$0(r0, r1, v2);
                    };
                    modifier = modifier;
                    lazyListState = null;
                    paddingValues = paddingValues;
                    z2 = false;
                    horizontal = horizontal;
                    vertical = null;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    composerStartRestartGroup.updateRememberedValue(function14);
                    obj2 = function14;
                }
                LazyDslKt.LazyRow(modifier, lazyListState, paddingValues, z2, horizontal, vertical, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj2, composerStartRestartGroup, 24966, 0, 1002);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier11 = modifier3;
            boolean z14 = z10;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return GenresGridSection$lambda$3(r1, r2, r3, r4, r5, v5, v6);
            });
        }
        return Unit.INSTANCE;
    }
}
