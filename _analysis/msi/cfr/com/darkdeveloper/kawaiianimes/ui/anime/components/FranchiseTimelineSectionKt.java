/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.FocusableKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.lazy.LazyDslKt
 *  androidx.compose.foundation.lazy.LazyItemScope
 *  androidx.compose.foundation.lazy.LazyListScope
 *  androidx.compose.foundation.lazy.LazyListState
 *  androidx.compose.foundation.lazy.LazyListStateKt
 *  androidx.compose.material.icons.Icons$AutoMirrored$Filled
 *  androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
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
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.anime.components;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.anime.components.ComposableSingletons$FranchiseTimelineSectionKt;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.SectionHeaderKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a_\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u00a2\u0006\u0004\b\r\u0010\u000e\u00a8\u0006\u0013"}, d2={"FranchiseTimelineSection", "", "animes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "currentAnimeId", "", "onAnimeClick", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "itemWidth", "Landroidx/compose/ui/unit/Dp;", "FranchiseTimelineSection-FJfuzF0", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nFranchiseTimelineSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FranchiseTimelineSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/FranchiseTimelineSectionKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,119:1\n87#2:120\n84#2,9:121\n94#2:163\n81#3,6:130\n88#3,6:145\n96#3:162\n402#4,9:136\n411#4:151\n412#4,2:160\n142#5:152\n142#5:153\n1047#6,6:154\n205#7,13:164\n*S KotlinDebug\n*F\n+ 1 FranchiseTimelineSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/FranchiseTimelineSectionKt\n*L\n51#1:120\n51#1:121,9\n51#1:163\n51#1:130,6\n51#1:145,6\n51#1:162\n51#1:136,9\n51#1:151\n51#1:160,2\n66#1:152\n67#1:153\n69#1:154,6\n70#1:164,13\n*E\n"})
public final class FranchiseTimelineSectionKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1209538445, startOffset=1902, endOffset=5324)
    private static void FranchiseTimelineSection-FJfuzF0(List<Anime> animes, int currentAnimeId, Function1<? super Anime, Unit> onAnimeClick, Modifier modifier, float itemWidth, Composer $composer, int $changed, int n) {
        int $dirty;
        block27: {
            int n2;
            int n3;
            block26: {
                block25: {
                    Intrinsics.checkNotNullParameter(animes, (String)"animes");
                    Intrinsics.checkNotNullParameter(onAnimeClick, (String)"onAnimeClick");
                    $composer = $composer.startRestartGroup(-1209538445);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed(animes) : $composer.changedInstance(animes)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(currentAnimeId) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changedInstance(onAnimeClick) ? 256 : 128;
                    }
                    if ((n & 8) == 0) break block25;
                    n3 = $dirty;
                    n2 = 3072;
                    break block26;
                }
                if (($changed & 0xC00) != 0) break block27;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 2048 : 1024;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= (n & 0x10) == 0 && $composer.changed(itemWidth) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            void $composer2;
            Modifier measurePolicy$iv$iv;
            void modifier$iv$iv;
            $composer.startDefaults();
            if (($changed & 1) == 0 || $composer.getDefaultsInvalid()) {
                if ((n & 8) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if ((n & 0x10) != 0) {
                    itemWidth = Dimens.INSTANCE.animeItemSmallWidth-chRvn1I($composer, 6);
                    $dirty &= 0xFFFF1FFF;
                }
            } else {
                $composer.skipToGroupEnd();
                if ((n & 0x10) != 0) {
                    $dirty &= 0xFFFF1FFF;
                }
            }
            $composer.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1209538445, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.FranchiseTimelineSection (FranchiseTimelineSection.kt:46)");
            }
            if (animes.size() <= 1) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> FranchiseTimelineSectionKt.FranchiseTimelineSection_FJfuzF0$lambda$0(animes, currentAnimeId, onAnimeClick, modifier, itemWidth, $changed, n, arg_0, arg_1));
                    return;
                }
                return;
            }
            LazyListState listState = LazyListStateKt.rememberLazyListState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
            Modifier modifier2 = SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null);
            Composer $composer$iv = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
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
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            SectionHeaderKt.SectionHeader("Orden de la franquicia", null, null, (Composer)$composer2, 6, 6);
            measurePolicy$iv$iv = DesktopKeyboardScrollKt.desktopKeyboardScroll(FocusableKt.focusable$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (boolean)false, null, (int)3, null), listState, animes.size(), true, false);
            function0 = PaddingKt.PaddingValues-YgX7TsA$default((float)Dp.constructor-impl((float)4.0f), (float)0.0f, (int)2, null);
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Modifier modifier3 = measurePolicy$iv$iv;
            LazyListState lazyListState = listState;
            Function0 function02 = function0;
            boolean bl = false;
            Object object2 = (Arrangement.Horizontal)horizontalOrVertical;
            Alignment.Vertical vertical2 = vertical;
            Object v9 = null;
            boolean bl2 = false;
            Object v11 = null;
            Object v12 = null;
            listState = $composer2;
            boolean invalid$iv2 = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance(animes)) | ($dirty & 0x70) == 32 | ($dirty & 0x380) == 256 | (($dirty & 0xE000 ^ 0x6000) > 16384 && $composer.changed(itemWidth) || ($dirty & 0x6000) == 16384);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                Alignment.Vertical invalid$iv2 = vertical2;
                it$iv = object2;
                horizontalOrVertical = function02;
                vertical = lazyListState;
                function0 = modifier3;
                Function1 function1 = arg_0 -> FranchiseTimelineSectionKt.FranchiseTimelineSection_FJfuzF0$lambda$1$0$0(animes, currentAnimeId, onAnimeClick, itemWidth, arg_0);
                modifier3 = function0;
                lazyListState = vertical;
                function02 = horizontalOrVertical;
                bl = false;
                object2 = it$iv;
                vertical2 = invalid$iv2;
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
            Function1 function1 = (Function1)object;
            LazyDslKt.LazyRow((Modifier)modifier3, (LazyListState)lazyListState, (PaddingValues)function02, (boolean)bl, (Arrangement.Horizontal)object2, (Alignment.Vertical)vertical2, v9, (boolean)bl2, v11, v12, (Function1)function1, (Composer)$composer2, (int)221568, (int)0, (int)968);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dimens.INSTANCE.sectionSpacing-chRvn1I((Composer)$composer2, 6)), (Composer)$composer2, (int)0);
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
            List<Anime> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> FranchiseTimelineSectionKt.FranchiseTimelineSection_FJfuzF0$lambda$2(list, (int)var1_1, (Function1)var2_2, (Modifier)var3_3, itemWidth, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit FranchiseTimelineSection_FJfuzF0$lambda$0(List $animes, int $currentAnimeId, Function1 $onAnimeClick, Modifier $modifier, float $itemWidth, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        FranchiseTimelineSectionKt.FranchiseTimelineSection-FJfuzF0($animes, (int)var1_1, (Function1<? super Anime, Unit>)var2_2, (Modifier)var3_3, $itemWidth, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object FranchiseTimelineSection_FJfuzF0$lambda$1$0$0$0(int n, Anime anime) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        return var1_1.getId();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit FranchiseTimelineSection_FJfuzF0$lambda$1$0$0(List $animes, int $currentAnimeId, Function1 $onAnimeClick, float $itemWidth, LazyListScope $this$LazyRow) {
        void var3_3;
        void var2_2;
        void var1_1;
        List list;
        List items$iv;
        void $this$itemsIndexed_u24default$iv;
        Intrinsics.checkNotNullParameter((Object)$this$LazyRow, (String)"$this$LazyRow");
        Function2 key$iv = FranchiseTimelineSectionKt::FranchiseTimelineSection_FJfuzF0$lambda$1$0$0$0;
        $this$itemsIndexed_u24default$iv.items(items$iv.size(), key$iv != null ? (Function1)new Function1<Integer, Object>(key$iv, items$iv){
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
        } : null, (Function1)new Function1<Integer, Object>(items$iv){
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
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)2039820996, (boolean)true, (Object)new Function4<LazyItemScope, Integer, Composer, Integer, Unit>(list, (int)var1_1, (Function1)var2_2, (float)var3_3){
            private /* synthetic */ List $items;
            private /* synthetic */ int $currentAnimeId$inlined;
            private /* synthetic */ Function1 $onAnimeClick$inlined;
            private /* synthetic */ float $itemWidth$inlined;
            {
                void var1_1;
                this.$items = var1_1;
                this.$currentAnimeId$inlined = n;
                this.$onAnimeClick$inlined = function1;
                this.$itemWidth$inlined = f;
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            @FunctionKeyMeta(key=2039820996, startOffset=10821, endOffset=10863)
            private void invoke(LazyItemScope $this$items2, int it2, Composer $composer, int $changed) {
                int $dirty2 = $changed;
                if (($changed & 6) == 0) {
                    $dirty2 |= $composer.changed((Object)$this$items2) ? 4 : 2;
                }
                if (($changed & 0x30) == 0) {
                    $dirty2 |= $composer.changed(it2) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty2 & 0x93) != 146, $dirty2 & 1)) {
                    void var2_4;
                    void var1_2;
                    void anime;
                    void $composer2;
                    void measurePolicy$iv$iv;
                    void modifier$iv$iv;
                    void verticalAlignment$iv;
                    void $composer3;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)2039820996, (int)$dirty2, (int)-1, (String)"androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:215)");
                    }
                    int $this$items2 = 0xE & $dirty2 | 0x70 & $dirty2;
                    Composer it2 = $composer;
                    $composer = (Anime)this.$items.get(it2);
                    int index = it2;
                    $composer3.startReplaceGroup(671007671);
                    Alignment.Vertical $dirty2 = Alignment.Companion.getCenterVertically();
                    void $composer$iv = $composer3;
                    Modifier modifier$iv = (Modifier)Modifier.Companion;
                    Arrangement.Horizontal horizontal = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontal, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)48);
                    void $composer$iv$iv = $composer$iv;
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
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
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                    void $composer$iv2 = $composer$iv$iv$iv;
                    RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
                    if (index > 0) {
                        $composer2.startReplaceGroup(-1917935480);
                        IconKt.Icon-ww6aTOc((ImageVector)KeyboardArrowRightKt.getKeyboardArrowRight((Icons.AutoMirrored.Filled)Icons.AutoMirrored.Filled.INSTANCE), null, null, (long)Color.copy-wmQWz5c$default((long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getOnBackground-0d7_KjU(), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Composer)$composer2, (int)48, (int)4);
                        SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer2, (int)6);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1917579910);
                        $composer2.endReplaceGroup();
                    }
                    boolean isCurrent = anime.getId() == this.$currentAnimeId$inlined;
                    AnimeCardKt.AnimeCard((Anime)var3_5, (Function1<? super Anime, Unit>)this.$onAnimeClick$inlined, SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)this.$itemWidth$inlined), 0.0f, isCurrent ? ComposableSingletons$FranchiseTimelineSectionKt.INSTANCE.getLambda$-1074370261$KawaiiAnimesKMP_composeApp() : null, (Composer)$composer2, Anime.$stable | 0xE & var1_2 >> 6, 8);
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
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit FranchiseTimelineSection_FJfuzF0$lambda$2(List $animes, int $currentAnimeId, Function1 $onAnimeClick, Modifier $modifier, float $itemWidth, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        FranchiseTimelineSectionKt.FranchiseTimelineSection-FJfuzF0($animes, (int)var1_1, (Function1<? super Anime, Unit>)var2_2, (Modifier)var3_3, $itemWidth, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

