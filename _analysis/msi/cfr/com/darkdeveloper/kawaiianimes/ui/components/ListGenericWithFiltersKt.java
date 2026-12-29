/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.lazy.grid.GridCells
 *  androidx.compose.foundation.lazy.grid.GridCells$Adaptive
 *  androidx.compose.foundation.lazy.grid.LazyGridDslKt
 *  androidx.compose.foundation.lazy.grid.LazyGridItemScope
 *  androidx.compose.foundation.lazy.grid.LazyGridScope
 *  androidx.compose.foundation.lazy.grid.LazyGridState
 *  androidx.compose.foundation.lazy.grid.LazyGridStateKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.runtime.saveable.RememberSaveableKt
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeaderKt;
import com.darkdeveloper.kawaiianimes.ui.components.ListGenericWithFiltersKt$ListGenericWithFilters$lambda$10$2$0$;
import com.darkdeveloper.kawaiianimes.ui.components.SortOption;
import com.darkdeveloper.kawaiianimes.ui.components.UiStateContentKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0082\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\t0\u00062\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u0002H\u0002\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00062\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\r\u0018\u00010\u00062\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00062\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\t2\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u0006\u00a2\u0006\u0002\b\u0016H\u0007b\u0002\b\u0016b\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u00a2\u0006\u0002\u0010\u0017\u00a8\u0006\u001b\u00b2\u0006\n\u0010\u001c\u001a\u00020\tX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u001d\u001a\u00020\u0013X\u008a\u008e\u0002\u00b2\u0006\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004\"\u0004\b\u0000\u0010\u0002X\u008a\u0084\u0002"}, d2={"ListGenericWithFilters", "", "T", "items", "", "keySelector", "Lkotlin/Function1;", "", "nameSelector", "", "alternativeNameSelector", "dateSelector", "ratingSelector", "", "viewsSelector", "", "episodeCountSelector", "", "defaultSort", "Lcom/darkdeveloper/kawaiianimes/ui/components/SortOption;", "placeholder", "itemContent", "Landroidx/compose/runtime/Composable;", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/darkdeveloper/kawaiianimes/ui/components/SortOption;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "KawaiiAnimesKMP:composeApp", "searchQuery", "currentSort", "filteredItems"})
@SourceDebugExtension(value={"SMAP\nListGenericWithFilters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListGenericWithFilters.kt\ncom/darkdeveloper/kawaiianimes/ui/components/ListGenericWithFiltersKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n*L\n1#1,181:1\n1047#2,6:182\n1047#2,6:188\n1047#2,6:194\n1047#2,6:200\n1047#2,6:206\n1047#2,6:244\n1047#2,6:250\n1047#2,6:258\n87#3:212\n84#3,9:213\n94#3:267\n81#4,6:222\n88#4,6:237\n96#4:266\n402#5,9:228\n411#5:243\n412#5,2:264\n142#6:256\n61#7:257\n85#8:268\n117#8,2:269\n85#8:271\n117#8,2:272\n85#8:274\n777#9:275\n873#9,2:276\n1227#9:278\n1239#9:279\n1239#9:280\n1227#9:281\n1239#9:282\n1227#9:283\n1239#9:284\n1227#9:285\n1239#9:286\n1227#9:287\n669#10,18:288\n*S KotlinDebug\n*F\n+ 1 ListGenericWithFilters.kt\ncom/darkdeveloper/kawaiianimes/ui/components/ListGenericWithFiltersKt\n*L\n56#1:182,6\n65#1:188,6\n87#1:194,6\n88#1:200,6\n91#1:206,6\n146#1:244,6\n148#1:250,6\n169#1:258,6\n142#1:212\n142#1:213,9\n142#1:267\n142#1:222,6\n142#1:237,6\n142#1:266\n142#1:228,9\n142#1:243\n142#1:264,2\n167#1:256\n167#1:257\n87#1:268\n87#1:269,2\n88#1:271\n88#1:272,2\n91#1:274\n97#1:275\n97#1:276,2\n105#1:278\n106#1:279\n107#1:280\n108#1:281\n111#1:282\n115#1:283\n119#1:284\n123#1:285\n127#1:286\n131#1:287\n170#1:288,18\n*E\n"})
public final class ListGenericWithFiltersKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=206148409, startOffset=2519, endOffset=7935)
    public static final <T> void ListGenericWithFilters(List<? extends T> items2, Function1<? super T, ? extends Object> keySelector, Function1<? super T, String> nameSelector, Function1<? super T, String> alternativeNameSelector, Function1<? super T, String> dateSelector, Function1<? super T, Double> ratingSelector, Function1<? super T, Long> viewsSelector, Function1<? super T, Integer> episodeCountSelector, SortOption defaultSort, String placeholder, Function3<? super T, ? super Composer, ? super Integer, Unit> itemContent, Composer $composer, int $changed, int $changed1, int n) {
        int $dirty1;
        int $dirty;
        block85: {
            int n2;
            int n3;
            block84: {
                block83: {
                    block82: {
                        int n4;
                        int n5;
                        block81: {
                            block80: {
                                block79: {
                                    int n6;
                                    int n7;
                                    block78: {
                                        block77: {
                                            block76: {
                                                int n8;
                                                int n9;
                                                block75: {
                                                    block74: {
                                                        block73: {
                                                            int n10;
                                                            int n11;
                                                            block72: {
                                                                block71: {
                                                                    block70: {
                                                                        int n12;
                                                                        int n13;
                                                                        block69: {
                                                                            block68: {
                                                                                Intrinsics.checkNotNullParameter(items2, (String)"items");
                                                                                Intrinsics.checkNotNullParameter(keySelector, (String)"keySelector");
                                                                                Intrinsics.checkNotNullParameter(nameSelector, (String)"nameSelector");
                                                                                Intrinsics.checkNotNullParameter(itemContent, (String)"itemContent");
                                                                                $composer = $composer.startRestartGroup(206148409);
                                                                                $dirty = $changed;
                                                                                $dirty1 = $changed1;
                                                                                if (($changed & 6) == 0) {
                                                                                    $dirty |= (($changed & 8) == 0 ? $composer.changed(items2) : $composer.changedInstance(items2)) ? 4 : 2;
                                                                                }
                                                                                if (($changed & 0x30) == 0) {
                                                                                    $dirty |= $composer.changedInstance(keySelector) ? 32 : 16;
                                                                                }
                                                                                if (($changed & 0x180) == 0) {
                                                                                    $dirty |= $composer.changedInstance(nameSelector) ? 256 : 128;
                                                                                }
                                                                                if ((n & 8) == 0) break block68;
                                                                                n13 = $dirty;
                                                                                n12 = 3072;
                                                                                break block69;
                                                                            }
                                                                            if (($changed & 0xC00) != 0) break block70;
                                                                            n13 = $dirty;
                                                                            n12 = $composer.changedInstance(alternativeNameSelector) ? 2048 : 1024;
                                                                        }
                                                                        $dirty = n13 | n12;
                                                                    }
                                                                    if ((n & 0x10) == 0) break block71;
                                                                    n11 = $dirty;
                                                                    n10 = 24576;
                                                                    break block72;
                                                                }
                                                                if (($changed & 0x6000) != 0) break block73;
                                                                n11 = $dirty;
                                                                n10 = $composer.changedInstance(dateSelector) ? 16384 : 8192;
                                                            }
                                                            $dirty = n11 | n10;
                                                        }
                                                        if ((n & 0x20) == 0) break block74;
                                                        n9 = $dirty;
                                                        n8 = 196608;
                                                        break block75;
                                                    }
                                                    if (($changed & 0x30000) != 0) break block76;
                                                    n9 = $dirty;
                                                    n8 = $composer.changedInstance(ratingSelector) ? 131072 : 65536;
                                                }
                                                $dirty = n9 | n8;
                                            }
                                            if ((n & 0x40) == 0) break block77;
                                            n7 = $dirty;
                                            n6 = 0x180000;
                                            break block78;
                                        }
                                        if (($changed & 0x180000) != 0) break block79;
                                        n7 = $dirty;
                                        n6 = $composer.changedInstance(viewsSelector) ? 0x100000 : 524288;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 0x80) == 0) break block80;
                                n5 = $dirty;
                                n4 = 0xC00000;
                                break block81;
                            }
                            if (($changed & 0xC00000) != 0) break block82;
                            n5 = $dirty;
                            n4 = $composer.changedInstance(episodeCountSelector) ? 0x800000 : 0x400000;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x100) == 0) break block83;
                    n3 = $dirty;
                    n2 = 0x6000000;
                    break block84;
                }
                if (($changed & 0x6000000) != 0) break block85;
                n3 = $dirty;
                SortOption sortOption = defaultSort;
                n2 = $composer.changed(sortOption == null ? -1 : ((Enum)sortOption).ordinal()) ? 0x4000000 : 0x2000000;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x30000000) == 0) {
            $dirty |= (n & 0x200) == 0 && $composer.changed((Object)placeholder) ? 0x20000000 : 0x10000000;
        }
        if (($changed1 & 6) == 0) {
            $dirty1 |= $composer.changedInstance(itemContent) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x12492493) != 306783378 || ($dirty1 & 3) != 2, $dirty & 1)) {
            Function1 function1;
            Function1 function12;
            Function1 function13;
            Function1 function14;
            Function1 value$iv;
            void $this$cache$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Object object;
            Modifier $this$cache$iv2;
            Object object2;
            String $this$cache$iv3;
            Object object3;
            Object object4;
            Object[] $this$cache$iv4;
            Function1 function15;
            Object it$iv;
            Object $this$cache$iv5;
            $composer.startDefaults();
            if (($changed & 1) == 0 || $composer.getDefaultsInvalid()) {
                if ((n & 8) != 0) {
                    alternativeNameSelector = null;
                }
                if ((n & 0x10) != 0) {
                    Object object5;
                    $this$cache$iv5 = $composer;
                    it$iv = $this$cache$iv5.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Function1 value$iv2 = ListGenericWithFiltersKt::ListGenericWithFilters$lambda$0$0;
                        $this$cache$iv5.updateRememberedValue((Object)value$iv2);
                        object5 = value$iv2;
                    } else {
                        object5 = it$iv;
                    }
                    dateSelector = function15 = (Function1)object5;
                }
                if ((n & 0x20) != 0) {
                    ratingSelector = null;
                }
                if ((n & 0x40) != 0) {
                    viewsSelector = null;
                }
                if ((n & 0x80) != 0) {
                    episodeCountSelector = null;
                }
                if ((n & 0x100) != 0) {
                    defaultSort = SortOption.RECENT_FIRST;
                }
                if ((n & 0x200) != 0) {
                    placeholder = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), (Composer)$composer, (int)0);
                    $dirty &= 0x8FFFFFFF;
                }
            } else {
                $composer.skipToGroupEnd();
                if ((n & 0x200) != 0) {
                    $dirty &= 0x8FFFFFFF;
                }
            }
            $composer.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)206148409, (int)$dirty, (int)$dirty1, (String)"com.darkdeveloper.kawaiianimes.ui.components.ListGenericWithFilters (ListGenericWithFilters.kt:62)");
            }
            Composer composer = $composer;
            boolean invalid$iv = ($dirty & 0x70000) == 131072 | ($dirty & 0x380000) == 0x100000 | ($dirty & 0x1C00000) == 0x800000;
            Object it$iv2 = $this$cache$iv4.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                List list;
                List $this$ListGenericWithFilters_u24lambda_u241_u240 = list = CollectionsKt.createListBuilder();
                list.add(SortOption.RECENT_FIRST);
                $this$ListGenericWithFilters_u24lambda_u241_u240.add(SortOption.OLDEST_FIRST);
                $this$ListGenericWithFilters_u24lambda_u241_u240.add(SortOption.NAME_ASC);
                $this$ListGenericWithFilters_u24lambda_u241_u240.add(SortOption.NAME_DESC);
                if (ratingSelector != null) {
                    $this$ListGenericWithFilters_u24lambda_u241_u240.add(SortOption.RATING_DESC);
                    $this$ListGenericWithFilters_u24lambda_u241_u240.add(SortOption.RATING_ASC);
                }
                if (viewsSelector != null) {
                    $this$ListGenericWithFilters_u24lambda_u241_u240.add(SortOption.VIEWS_DESC);
                    $this$ListGenericWithFilters_u24lambda_u241_u240.add(SortOption.VIEWS_ASC);
                }
                if (episodeCountSelector != null) {
                    $this$ListGenericWithFilters_u24lambda_u241_u240.add(SortOption.EPISODES_DESC);
                    $this$ListGenericWithFilters_u24lambda_u241_u240.add(SortOption.EPISODES_ASC);
                }
                List value$iv3 = CollectionsKt.build((List)list);
                $this$cache$iv4.updateRememberedValue((Object)value$iv3);
                object4 = value$iv3;
            } else {
                object4 = it$iv2;
            }
            $this$cache$iv5 = (List)object4;
            List availableSortOptions = $this$cache$iv5;
            Object[] objectArray = new Object[]{};
            Composer $this$cache$iv6 = $composer;
            Object it$iv3 = $this$cache$iv6.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                objectArray = $this$cache$iv4 = objectArray;
                Function0 value$iv4 = ListGenericWithFiltersKt::ListGenericWithFilters$lambda$2$0;
                $this$cache$iv6.updateRememberedValue((Object)value$iv4);
                object3 = value$iv4;
            } else {
                object3 = it$iv3;
            }
            $this$cache$iv4 = (Object[])object3;
            MutableState searchQuery$delegate2 = (MutableState)RememberSaveableKt.rememberSaveable((Object[])objectArray, (Function0)$this$cache$iv4, (Composer)$composer, (int)48);
            Object[] objectArray2 = new Object[]{};
            it$iv = $composer;
            boolean invalid$iv22 = ($dirty & 0xE000000) == 0x4000000;
            Object it$iv4 = $this$cache$iv3.rememberedValue();
            if (invalid$iv22 || it$iv4 == Composer.Companion.getEmpty()) {
                objectArray2 = $this$cache$iv4 = objectArray2;
                Function0 value$iv5 = () -> ListGenericWithFiltersKt.ListGenericWithFilters$lambda$5$0(defaultSort);
                $this$cache$iv3.updateRememberedValue((Object)value$iv5);
                object2 = value$iv5;
            } else {
                object2 = it$iv4;
            }
            $this$cache$iv6 = (Function0)object2;
            MutableState currentSort$delegate = (MutableState)RememberSaveableKt.rememberSaveable((Object[])objectArray2, (Function0)$this$cache$iv6, (Composer)$composer, (int)0);
            $this$cache$iv3 = ListGenericWithFiltersKt.ListGenericWithFilters$lambda$3((MutableState<String>)searchQuery$delegate2);
            SortOption invalid$iv22 = ListGenericWithFiltersKt.ListGenericWithFilters$lambda$6((MutableState<SortOption>)currentSort$delegate);
            it$iv4 = $composer;
            boolean invalid$iv3 = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changed(items2)) | $composer.changed((Object)$this$cache$iv3) | $composer.changed(((Enum)invalid$iv22).ordinal());
            Object it$iv5 = $this$cache$iv2.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                State value$iv6 = SnapshotStateKt.derivedStateOf(() -> ListGenericWithFiltersKt.ListGenericWithFilters$lambda$8$0(items2, ratingSelector, viewsSelector, episodeCountSelector, searchQuery$delegate2, nameSelector, alternativeNameSelector, currentSort$delegate, dateSelector));
                $this$cache$iv2.updateRememberedValue((Object)value$iv6);
                object = value$iv6;
            } else {
                object = it$iv5;
            }
            it$iv3 = (State)object;
            State filteredItems$delegate = it$iv3;
            float minColumnWidth = Dimens.INSTANCE.gridMinSize-chRvn1I($composer, 6);
            float contentPadding = Dimens.INSTANCE.gridContentPadding-chRvn1I($composer, 6);
            float spacing = Dimens.INSTANCE.gridItemSpacing-chRvn1I($composer, 6);
            $this$cache$iv2 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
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
            Object $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            String string2 = ListGenericWithFiltersKt.ListGenericWithFilters$lambda$3((MutableState<String>)searchQuery$delegate2);
            measurePolicy$iv$iv = $composer2;
            boolean invalid$iv4 = $composer2.changed((Object)searchQuery$delegate2);
            Object it$iv6 = $this$cache$iv.rememberedValue();
            if (invalid$iv4 || it$iv6 == Composer.Companion.getEmpty()) {
                string2 = invalid$iv4 = string2;
                value$iv = arg_0 -> ListGenericWithFiltersKt.ListGenericWithFilters$lambda$10$0$0(searchQuery$delegate2, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function14 = value$iv;
            } else {
                function14 = value$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv = function14;
            Function1 function16 = $this$Layout_u24lambda_u240$iv$iv;
            SortOption sortOption = ListGenericWithFiltersKt.ListGenericWithFilters$lambda$6((MutableState<SortOption>)currentSort$delegate);
            $this$cache$iv = $composer2;
            invalid$iv = $composer2.changed((Object)currentSort$delegate);
            it$iv6 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv6 == Composer.Companion.getEmpty()) {
                $this$Layout_u24lambda_u240$iv$iv = sortOption;
                function13 = function16;
                String string3 = string2;
                function12 = arg_0 -> ListGenericWithFiltersKt.ListGenericWithFilters$lambda$10$1$0(currentSort$delegate, arg_0);
                string2 = string3;
                function16 = function13;
                sortOption = $this$Layout_u24lambda_u240$iv$iv;
                value$iv = function12;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function1 = value$iv;
            } else {
                function1 = value$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv = function1;
            FilterableGridHeaderKt.FilterableGridHeader(string2, (Function1<? super String, Unit>)function16, sortOption, (Function1<? super SortOption, Unit>)function1, availableSortOptions, placeholder, false, null, (Composer)$composer2, 0x70000 & $dirty >> 12, 192);
            $composer2.startMovableGroup(701103843, (Object)ListGenericWithFiltersKt.ListGenericWithFilters$lambda$6((MutableState<SortOption>)currentSort$delegate));
            LazyGridState gridState = LazyGridStateKt.rememberLazyGridState((int)0, (int)0, (Composer)$composer2, (int)0, (int)3);
            if (!StringsKt.isBlank((CharSequence)ListGenericWithFiltersKt.ListGenericWithFilters$lambda$3((MutableState<String>)searchQuery$delegate2)) && ListGenericWithFiltersKt.ListGenericWithFilters$lambda$9(filteredItems$delegate).isEmpty()) {
                $composer2.startReplaceGroup(259491372);
                UiStateContentKt.EmptyStateContent(null, null, null, null, (Composer)$composer2, 0, 15);
                $composer2.endReplaceGroup();
            } else {
                Object object6;
                void $this$cache$iv7;
                void arg0$iv;
                $composer2.startReplaceGroup(259588526);
                Modifier modifier = DesktopKeyboardScrollKt.desktopKeyboardScroll$default$199a305c((Modifier)Modifier.Companion, gridState, ListGenericWithFiltersKt.ListGenericWithFilters$lambda$9(filteredItems$delegate).size(), false, 4);
                PaddingValues paddingValues = PaddingKt.PaddingValues-0680j_4((float)contentPadding);
                function15 = Arrangement.INSTANCE.spacedBy-0680j_4(spacing);
                float searchQuery$delegate2 = spacing;
                float other$iv = Dp.constructor-impl((float)2.0f);
                value$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)(arg0$iv + other$iv + 0.0f)));
                GridCells gridCells = (GridCells)new GridCells.Adaptive(minColumnWidth, null);
                Modifier modifier2 = modifier;
                LazyGridState lazyGridState = gridState;
                PaddingValues paddingValues2 = paddingValues;
                boolean bl = false;
                Object object7 = (Arrangement.Vertical)value$iv;
                Arrangement.Horizontal horizontal = (Arrangement.Horizontal)function15;
                Object v32 = null;
                boolean bl2 = false;
                Object v34 = null;
                Object v35 = null;
                value$iv = $composer2;
                boolean invalid$iv52 = $composer.changed((Object)filteredItems$delegate) | ($dirty & 0x70) == 32 | ($dirty1 & 0xE) == 4;
                Object it$iv7 = $this$cache$iv7.rememberedValue();
                if (invalid$iv52 || it$iv7 == Composer.Companion.getEmpty()) {
                    Arrangement.Horizontal invalid$iv52 = horizontal;
                    it$iv7 = object7;
                    function12 = paddingValues2;
                    function0 = lazyGridState;
                    function13 = modifier2;
                    paddingValues = gridCells;
                    function15 = arg_0 -> ListGenericWithFiltersKt.ListGenericWithFilters$lambda$10$2$0(keySelector, filteredItems$delegate, itemContent, arg_0);
                    gridCells = paddingValues;
                    modifier2 = function13;
                    lazyGridState = function0;
                    paddingValues2 = function12;
                    bl = false;
                    object7 = it$iv7;
                    horizontal = invalid$iv52;
                    v32 = null;
                    bl2 = false;
                    v34 = null;
                    v35 = null;
                    Function1 value$iv7 = function15;
                    $this$cache$iv7.updateRememberedValue((Object)value$iv7);
                    object6 = value$iv7;
                } else {
                    object6 = it$iv7;
                }
                Function1 function17 = (Function1)object6;
                LazyGridDslKt.LazyVerticalGrid((GridCells)gridCells, (Modifier)modifier2, (LazyGridState)lazyGridState, (PaddingValues)paddingValues2, (boolean)bl, (Arrangement.Vertical)object7, (Arrangement.Horizontal)horizontal, v32, (boolean)bl2, v34, v35, (Function1)function17, (Composer)$composer2, (int)0, (int)0, (int)1936);
                $composer2.endReplaceGroup();
            }
            $composer2.endMovableGroup();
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
            List<? extends T> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ListGenericWithFiltersKt.ListGenericWithFilters$lambda$11(list, (Function1)var1_1, (Function1)var2_2, (Function1)var3_3, dateSelector, ratingSelector, viewsSelector, episodeCountSelector, defaultSort, placeholder, itemContent, $changed, $changed1, n, arg_0, arg_1));
            return;
        }
    }

    private static final String ListGenericWithFilters$lambda$3(MutableState<String> $searchQuery$delegate) {
        State state2 = (State)$searchQuery$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void ListGenericWithFilters$lambda$4(MutableState<String> $searchQuery$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final SortOption ListGenericWithFilters$lambda$6(MutableState<SortOption> $currentSort$delegate) {
        State state2 = (State)$currentSort$delegate;
        return (SortOption)((Object)state2.getValue());
    }

    /*
     * WARNING - void declaration
     */
    private static final void ListGenericWithFilters$lambda$7(MutableState<SortOption> $currentSort$delegate, SortOption sortOption) {
        void var1_1;
        MutableState<SortOption> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final <T> List<T> ListGenericWithFilters$lambda$9(State<? extends List<? extends T>> $filteredItems$delegate) {
        State<? extends List<? extends T>> state2 = $filteredItems$delegate;
        return (List)state2.getValue();
    }

    private static final String ListGenericWithFilters$lambda$0$0(Object it) {
        return null;
    }

    private static final MutableState ListGenericWithFilters$lambda$2$0() {
        return SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
    }

    private static final MutableState ListGenericWithFilters$lambda$5$0(SortOption $defaultSort) {
        return SnapshotStateKt.mutableStateOf$default((Object)((Object)$defaultSort), null, (int)2, null);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static final List ListGenericWithFilters$lambda$8$0(List $items, Function1 $ratingSelector, Function1 $viewsSelector, Function1 $episodeCountSelector, MutableState $searchQuery$delegate, Function1 $nameSelector, Function1 $alternativeNameSelector, MutableState $currentSort$delegate, Function1 $dateSelector) {
        block21: {
            result = $items;
            if (!(StringsKt.isBlank((CharSequence)ListGenericWithFiltersKt.ListGenericWithFilters$lambda$3((MutableState<String>)$searchQuery$delegate)) == false)) break block21;
            result = result;
            var9_9 = result;
            destination$iv$iv = new ArrayList<E>();
            $this$filterTo$iv$iv = $this$filterTo$iv$iv.iterator();
            while ($this$filterTo$iv$iv.hasNext()) {
                element$iv$iv = $this$filterTo$iv$iv.next();
                it = element$iv$iv;
                if (StringsKt.contains((CharSequence)((CharSequence)$nameSelector.invoke(it)), (CharSequence)ListGenericWithFiltersKt.ListGenericWithFilters$lambda$3((MutableState<String>)$searchQuery$delegate), (boolean)true)) ** GOTO lbl-1000
                v0 /* !! */  = $alternativeNameSelector;
                v1 = v0 /* !! */  != null && (v0 /* !! */  = (String)v0 /* !! */ .invoke(it)) != null ? StringsKt.contains((CharSequence)((CharSequence)v0 /* !! */ ), (CharSequence)ListGenericWithFiltersKt.ListGenericWithFilters$lambda$3((MutableState<String>)$searchQuery$delegate), (boolean)true) : false;
                if (v1) lbl-1000:
                // 2 sources

                {
                    v2 = true;
                } else {
                    v2 = false;
                }
                if (!v2) continue;
                destination$iv$iv.add(element$iv$iv);
            }
        }
        switch (WhenMappings.$EnumSwitchMapping$0[ListGenericWithFiltersKt.ListGenericWithFilters$lambda$6((MutableState<SortOption>)$currentSort$delegate).ordinal()]) {
            case 1: {
                $this$filterTo$iv$iv = var0;
                return CollectionsKt.sortedWith((Iterable)$this$filterTo$iv$iv, (Comparator)new Comparator($nameSelector){
                    private /* synthetic */ Function1 $nameSelector$inlined;
                    {
                        this.$nameSelector$inlined = function1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var1_1;
                        Comparable comparable;
                        T it = a;
                        String string2 = ((String)this.$nameSelector$inlined.invoke(it)).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
                        it = comparable;
                        comparable = (Comparable)((Object)string2);
                        String string3 = ((String)this.$nameSelector$inlined.invoke((Object)var1_1)).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Comparable)((Object)string3)));
                    }
                });
            }
            case 2: {
                $this$filterTo$iv$iv = var0;
                return CollectionsKt.sortedWith((Iterable)$this$filterTo$iv$iv, (Comparator)new Comparator($nameSelector){
                    private /* synthetic */ Function1 $nameSelector$inlined;
                    {
                        this.$nameSelector$inlined = function1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var2_2;
                        Comparable comparable;
                        T it = b;
                        String string2 = ((String)this.$nameSelector$inlined.invoke(it)).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
                        it = comparable;
                        comparable = (Comparable)((Object)string2);
                        String string3 = ((String)this.$nameSelector$inlined.invoke((Object)var2_2)).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Comparable)((Object)string3)));
                    }
                });
            }
            case 3: {
                $this$filterTo$iv$iv = var0;
                return CollectionsKt.sortedWith((Iterable)$this$filterTo$iv$iv, (Comparator)new Comparator($dateSelector){
                    private /* synthetic */ Function1 $dateSelector$inlined;
                    {
                        this.$dateSelector$inlined = function1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var2_2;
                        Comparable comparable;
                        T it = b;
                        String string2 = (String)this.$dateSelector$inlined.invoke(it);
                        if (string2 == null) {
                            string2 = "";
                        }
                        it = comparable;
                        comparable = (Comparable)((Object)string2);
                        String string3 = (String)this.$dateSelector$inlined.invoke((Object)var2_2);
                        if (string3 == null) {
                            string3 = "";
                        }
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Comparable)((Object)string3)));
                    }
                });
            }
            case 4: {
                $this$filterTo$iv$iv = var0;
                return CollectionsKt.sortedWith((Iterable)$this$filterTo$iv$iv, (Comparator)new Comparator($dateSelector){
                    private /* synthetic */ Function1 $dateSelector$inlined;
                    {
                        this.$dateSelector$inlined = function1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var1_1;
                        Comparable comparable;
                        T it = a;
                        String string2 = (String)this.$dateSelector$inlined.invoke(it);
                        if (string2 == null) {
                            string2 = "";
                        }
                        it = comparable;
                        comparable = (Comparable)((Object)string2);
                        String string3 = (String)this.$dateSelector$inlined.invoke((Object)var1_1);
                        if (string3 == null) {
                            string3 = "";
                        }
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Comparable)((Object)string3)));
                    }
                });
            }
            case 5: {
                v3 = $ratingSelector;
                if (v3 == null) {
                    return var0;
                }
                selector = v3;
                var0 = var0;
                return CollectionsKt.sortedWith((Iterable)var0, (Comparator)new Comparator(selector){
                    private /* synthetic */ Function1 $selector$inlined;
                    {
                        this.$selector$inlined = function1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var2_2;
                        Comparable comparable;
                        T it = b;
                        Comparable comparable2 = (Double)this.$selector$inlined.invoke(it);
                        it = comparable;
                        comparable = comparable2;
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Double)this.$selector$inlined.invoke((Object)var2_2)));
                    }
                });
            }
            case 6: {
                v4 = var1_1;
                if (v4 == null) {
                    return var0;
                }
                selector = v4;
                var0 = var0;
                return CollectionsKt.sortedWith((Iterable)var0, (Comparator)new Comparator(selector){
                    private /* synthetic */ Function1 $selector$inlined;
                    {
                        this.$selector$inlined = function1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var1_1;
                        Comparable comparable;
                        T it = a;
                        Comparable comparable2 = (Double)this.$selector$inlined.invoke(it);
                        it = comparable;
                        comparable = comparable2;
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Double)this.$selector$inlined.invoke((Object)var1_1)));
                    }
                });
            }
            case 7: {
                v5 = $viewsSelector;
                if (v5 == null) {
                    return var0;
                }
                selector = v5;
                var0 = var0;
                return CollectionsKt.sortedWith((Iterable)var0, (Comparator)new Comparator(selector){
                    private /* synthetic */ Function1 $selector$inlined;
                    {
                        this.$selector$inlined = function1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var2_2;
                        Comparable comparable;
                        T it = b;
                        Comparable comparable2 = (Long)this.$selector$inlined.invoke(it);
                        it = comparable;
                        comparable = comparable2;
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Long)this.$selector$inlined.invoke((Object)var2_2)));
                    }
                });
            }
            case 8: {
                v6 = var2_2;
                if (v6 == null) {
                    return var0;
                }
                selector = v6;
                var0 = var0;
                return CollectionsKt.sortedWith((Iterable)var0, (Comparator)new Comparator(selector){
                    private /* synthetic */ Function1 $selector$inlined;
                    {
                        this.$selector$inlined = function1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var1_1;
                        Comparable comparable;
                        T it = a;
                        Comparable comparable2 = (Long)this.$selector$inlined.invoke(it);
                        it = comparable;
                        comparable = comparable2;
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Long)this.$selector$inlined.invoke((Object)var1_1)));
                    }
                });
            }
            case 9: {
                v7 = $episodeCountSelector;
                if (v7 == null) {
                    return var0;
                }
                selector = v7;
                var0 = var0;
                return CollectionsKt.sortedWith((Iterable)var0, (Comparator)new Comparator(selector){
                    private /* synthetic */ Function1 $selector$inlined;
                    {
                        this.$selector$inlined = function1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var2_2;
                        Comparable comparable;
                        T it = b;
                        Comparable comparable2 = (Integer)this.$selector$inlined.invoke(it);
                        it = comparable;
                        comparable = comparable2;
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Integer)this.$selector$inlined.invoke((Object)var2_2)));
                    }
                });
            }
            case 10: {
                v8 = var3_3;
                if (v8 == null) {
                    return var0;
                }
                selector = v8;
                var0 = var0;
                return CollectionsKt.sortedWith((Iterable)var0, (Comparator)new Comparator(selector){
                    private /* synthetic */ Function1 $selector$inlined;
                    {
                        this.$selector$inlined = function1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var1_1;
                        Comparable comparable;
                        T it = a;
                        Comparable comparable2 = (Integer)this.$selector$inlined.invoke(it);
                        it = comparable;
                        comparable = comparable2;
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Integer)this.$selector$inlined.invoke((Object)var1_1)));
                    }
                });
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ListGenericWithFilters$lambda$10$0$0(MutableState $searchQuery$delegate, String it) {
        void var1_1;
        MutableState mutableState;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        mutableState.setValue((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ListGenericWithFilters$lambda$10$1$0(MutableState $currentSort$delegate, SortOption it) {
        void var1_1;
        MutableState mutableState;
        Intrinsics.checkNotNullParameter((Object)((Object)it), (String)"it");
        mutableState.setValue((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ListGenericWithFilters$lambda$10$2$0(Function1 $keySelector, State $filteredItems$delegate, Function3 $itemContent, LazyGridScope $this$LazyVerticalGrid) {
        void var2_2;
        void var1_1;
        Function1 function1;
        Function1 key$iv;
        void items$iv;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)$this$LazyVerticalGrid, (String)"$this$LazyVerticalGrid");
        $filteredItems$delegate = ListGenericWithFiltersKt.ListGenericWithFilters$lambda$9($filteredItems$delegate);
        Function1 contentType$iv = ListGenericWithFilters$lambda$10$2$0$$inlined$items$default$1.INSTANCE;
        var3_3.items(items$iv.size(), key$iv != null ? (Function1)new Function1<Integer, Object>(function1, (List)items$iv){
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
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)-1117249557, (boolean)true, (Object)new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>((List)var1_1, (Function3)var2_2){
            private /* synthetic */ List $items;
            private /* synthetic */ Function3 $itemContent$inlined;
            {
                void var1_1;
                this.$items = var1_1;
                this.$itemContent$inlined = function3;
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            @FunctionKeyMeta(key=-1117249557, startOffset=31394, endOffset=31432)
            private void invoke(LazyGridItemScope $this$items2, int it, Composer $composer, int $changed) {
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed((Object)$this$items2) ? 4 : 2;
                }
                if (($changed & 0x30) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
                    void var2_4;
                    void var1_2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)-1117249557, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:684)");
                    }
                    int $this$items2 = 0xE & $dirty;
                    Composer $composer2 = $composer;
                    E item = this.$items.get(it);
                    $composer2.startReplaceGroup(315449213);
                    this.$itemContent$inlined.invoke((Object)var3_5, (Object)$composer2, (Object)(0xE & var1_2 >> 3));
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
    private static final Unit ListGenericWithFilters$lambda$11(List $items, Function1 $keySelector, Function1 $nameSelector, Function1 $alternativeNameSelector, Function1 $dateSelector, Function1 $ratingSelector, Function1 $viewsSelector, Function1 $episodeCountSelector, SortOption $defaultSort, String $placeholder, Function3 $itemContent, int $$changed, int $$changed1, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ListGenericWithFiltersKt.ListGenericWithFilters($items, var1_1, var2_2, var3_3, $dateSelector, $ratingSelector, $viewsSelector, $episodeCountSelector, $defaultSort, $placeholder, $itemContent, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), RecomposeScopeImplKt.updateChangedFlags((int)$$changed1), $$default);
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[SortOption.values().length];
            try {
                nArray[SortOption.NAME_ASC.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SortOption.NAME_DESC.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SortOption.RECENT_FIRST.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SortOption.OLDEST_FIRST.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SortOption.RATING_DESC.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SortOption.RATING_ASC.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SortOption.VIEWS_DESC.ordinal()] = 7;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SortOption.VIEWS_ASC.ordinal()] = 8;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SortOption.EPISODES_DESC.ordinal()] = 9;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SortOption.EPISODES_ASC.ordinal()] = 10;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

