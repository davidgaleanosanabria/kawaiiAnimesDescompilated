/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.foundation.text.BasicTextFieldKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.SearchKt
 *  androidx.compose.material3.IconButtonKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.SkikoMenu_skikoKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
 *  androidx.compose.runtime.ComposableTarget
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
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.SolidColor
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SkikoMenu_skikoKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$FilterableGridHeaderKt;
import com.darkdeveloper.kawaiianimes.ui.components.SortOption;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000>\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007b\u0002\b\u0004\u00a2\u0006\u0002\u0010\u0003\u001a\u0089\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\n\u001a\u00020\u00022\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0007b\u0002\b\u0004b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u0002\u0010\u0013\u00a8\u0006\u0017\u00b2\u0006\n\u0010\u0018\u001a\u00020\u0010X\u008a\u008e\u0002"}, d2={"localizedLabel", "", "Lcom/darkdeveloper/kawaiianimes/ui/components/SortOption;", "(Lcom/darkdeveloper/kawaiianimes/ui/components/SortOption;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "Landroidx/compose/runtime/Composable;", "FilterableGridHeader", "", "searchQuery", "onSearchQueryChange", "Lkotlin/Function1;", "currentSort", "onSortChange", "sortOptions", "", "placeholder", "showSort", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/darkdeveloper/kawaiianimes/ui/components/SortOption;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "showSortMenu"})
@SourceDebugExtension(value={"SMAP\nFilterableGridHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterableGridHeader.kt\ncom/darkdeveloper/kawaiianimes/ui/components/FilterableGridHeaderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,222:1\n1047#2,6:223\n1047#2,6:229\n1047#2,6:333\n1047#2,6:381\n1047#2,6:389\n1047#2,6:407\n142#3:235\n142#3:236\n142#3:265\n142#3:266\n142#3:267\n142#3:331\n142#3:332\n142#3:339\n142#3:387\n142#3:388\n99#4,6:237\n99#4:299\n96#4,9:300\n106#4:343\n106#4:402\n81#5,6:243\n88#5,6:258\n81#5,6:277\n88#5,6:292\n81#5,6:309\n88#5,6:324\n96#5:342\n96#5:346\n81#5,6:359\n88#5,6:374\n96#5:397\n96#5:401\n402#6,9:249\n411#6:264\n402#6,9:283\n411#6:298\n402#6,9:315\n411#6:330\n412#6,2:340\n412#6,2:344\n402#6,9:365\n411#6:380\n412#6,2:395\n412#6,2:399\n70#7:268\n68#7,8:269\n77#7:347\n70#7:348\n66#7,10:349\n77#7:398\n85#8:403\n117#8,2:404\n2199#9:406\n2200#9:413\n*S KotlinDebug\n*F\n+ 1 FilterableGridHeader.kt\ncom/darkdeveloper/kawaiianimes/ui/components/FilterableGridHeaderKt\n*L\n105#1:223,6\n111#1:229,6\n167#1:333,6\n185#1:381,6\n200#1:389,6\n211#1:407,6\n116#1:235\n117#1:236\n124#1:265\n125#1:266\n127#1:267\n138#1:331\n152#1:332\n168#1:339\n187#1:387\n188#1:388\n113#1:237,6\n130#1:299\n130#1:300,9\n130#1:343\n113#1:402\n113#1:243,6\n113#1:258,6\n121#1:277,6\n121#1:292,6\n130#1:309,6\n130#1:324,6\n130#1:342\n121#1:346\n183#1:359,6\n183#1:374,6\n183#1:397\n113#1:401\n113#1:249,9\n113#1:264\n121#1:283,9\n121#1:298\n130#1:315,9\n130#1:330\n130#1:340,2\n121#1:344,2\n183#1:365,9\n183#1:380\n183#1:395,2\n113#1:399,2\n121#1:268\n121#1:269,8\n121#1:347\n183#1:348\n183#1:349,10\n183#1:398\n111#1:403\n111#1:404,2\n203#1:406\n203#1:413\n*E\n"})
public final class FilterableGridHeaderKt {
    @Composable
    @FunctionKeyMeta(key=1226335728, startOffset=3214, endOffset=4051)
    private static String localizedLabel(SortOption $this$localizedLabel, Composer $composer, int $changed) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)((Object)$this$localizedLabel), (String)"<this>");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1226335728, (int)0, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.localizedLabel (FilterableGridHeader.kt:74)");
        }
        Object object2 = switch (WhenMappings.$EnumSwitchMapping$0[object.ordinal()]) {
            case 1 -> {
                $composer.startReplaceGroup(1687598206);
                object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_name_ascending(Res.string.INSTANCE), (Composer)$composer, (int)0);
                $composer.endReplaceGroup();
                yield object;
            }
            case 2 -> {
                $composer.startReplaceGroup(1687600607);
                object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_name_descending(Res.string.INSTANCE), (Composer)$composer, (int)0);
                $composer.endReplaceGroup();
                yield object;
            }
            case 3 -> {
                $composer.startReplaceGroup(1687603132);
                object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_recent_first(Res.string.INSTANCE), (Composer)$composer, (int)0);
                $composer.endReplaceGroup();
                yield object;
            }
            case 4 -> {
                $composer.startReplaceGroup(1687605564);
                object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_oldest_first(Res.string.INSTANCE), (Composer)$composer, (int)0);
                $composer.endReplaceGroup();
                yield object;
            }
            case 5 -> {
                $composer.startReplaceGroup(1687607969);
                object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_rating_descending(Res.string.INSTANCE), (Composer)$composer, (int)0);
                $composer.endReplaceGroup();
                yield object;
            }
            case 6 -> {
                $composer.startReplaceGroup(1687610496);
                object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_rating_ascending(Res.string.INSTANCE), (Composer)$composer, (int)0);
                $composer.endReplaceGroup();
                yield object;
            }
            case 7 -> {
                $composer.startReplaceGroup(1687612992);
                object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_views_descending(Res.string.INSTANCE), (Composer)$composer, (int)0);
                $composer.endReplaceGroup();
                yield object;
            }
            case 8 -> {
                $composer.startReplaceGroup(1687615455);
                object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_views_ascending(Res.string.INSTANCE), (Composer)$composer, (int)0);
                $composer.endReplaceGroup();
                yield object;
            }
            case 9 -> {
                $composer.startReplaceGroup(1687618019);
                object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_episodes_descending(Res.string.INSTANCE), (Composer)$composer, (int)0);
                $composer.endReplaceGroup();
                yield object;
            }
            case 10 -> {
                $composer.startReplaceGroup(1687620674);
                object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_episodes_ascending(Res.string.INSTANCE), (Composer)$composer, (int)0);
                $composer.endReplaceGroup();
                yield object;
            }
            default -> {
                void var1_1;
                $composer.startReplaceGroup(1687597643);
                var1_1.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
        };
        object = object2;
        return object2;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1583948438, startOffset=4604, endOffset=9271)
    public static final void FilterableGridHeader(String searchQuery, Function1<? super String, Unit> onSearchQueryChange, SortOption currentSort, Function1<? super SortOption, Unit> onSortChange, List<? extends SortOption> sortOptions, String placeholder, boolean showSort, Modifier modifier, Composer $composer, int $changed, int n) {
        Function1 function1;
        int $dirty;
        block72: {
            int n2;
            int n3;
            block71: {
                block70: {
                    block69: {
                        int n4;
                        int n5;
                        block68: {
                            block67: {
                                block66: {
                                    int n6;
                                    int n7;
                                    block65: {
                                        block64: {
                                            block63: {
                                                int n8;
                                                int n9;
                                                block62: {
                                                    block61: {
                                                        Intrinsics.checkNotNullParameter((Object)searchQuery, (String)"searchQuery");
                                                        Intrinsics.checkNotNullParameter(onSearchQueryChange, (String)"onSearchQueryChange");
                                                        $composer = $composer.startRestartGroup(-1583948438);
                                                        $dirty = $changed;
                                                        if (($changed & 6) == 0) {
                                                            $dirty |= $composer.changed((Object)searchQuery) ? 4 : 2;
                                                        }
                                                        if (($changed & 0x30) == 0) {
                                                            $dirty |= $composer.changedInstance(onSearchQueryChange) ? 32 : 16;
                                                        }
                                                        if ((n & 4) == 0) break block61;
                                                        n9 = $dirty;
                                                        n8 = 384;
                                                        break block62;
                                                    }
                                                    if (($changed & 0x180) != 0) break block63;
                                                    n9 = $dirty;
                                                    SortOption sortOption = currentSort;
                                                    n8 = $composer.changed(sortOption == null ? -1 : ((Enum)sortOption).ordinal()) ? 256 : 128;
                                                }
                                                $dirty = n9 | n8;
                                            }
                                            if ((n & 8) == 0) break block64;
                                            n7 = $dirty;
                                            n6 = 3072;
                                            break block65;
                                        }
                                        if (($changed & 0xC00) != 0) break block66;
                                        n7 = $dirty;
                                        n6 = $composer.changedInstance(onSortChange) ? 2048 : 1024;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if (($changed & 0x6000) == 0) {
                                    $dirty |= (n & 0x10) == 0 && (($changed & 0x8000) == 0 ? $composer.changed(sortOptions) : $composer.changedInstance(sortOptions)) ? 16384 : 8192;
                                }
                                if (($changed & 0x30000) == 0) {
                                    $dirty |= (n & 0x20) == 0 && $composer.changed((Object)placeholder) ? 131072 : 65536;
                                }
                                if ((n & 0x40) == 0) break block67;
                                n5 = $dirty;
                                n4 = 0x180000;
                                break block68;
                            }
                            if (($changed & 0x180000) != 0) break block69;
                            n5 = $dirty;
                            n4 = $composer.changed(showSort) ? 0x100000 : 524288;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x80) == 0) break block70;
                    n3 = $dirty;
                    n2 = 0xC00000;
                    break block71;
                }
                if (($changed & 0xC00000) != 0) break block72;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 0x800000 : 0x400000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x492493) != 0x492492, $dirty & 1)) {
            Alignment $composer2;
            Function0 measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void $composer3;
            Alignment.Vertical measurePolicy$iv$iv2;
            void factory$iv$iv$iv;
            void modifier$iv$iv2;
            void contentAlignment$iv;
            void $composer4;
            RowScope measurePolicy$iv$iv3;
            void modifier$iv$iv3;
            void verticalAlignment$iv2;
            MeasurePolicy horizontalArrangement$iv;
            MeasurePolicy measurePolicy$iv;
            Object object;
            MutableState value$iv;
            Composer $this$cache$iv;
            Object it$iv;
            Composer $this$cache$iv2;
            $composer.startDefaults();
            if (($changed & 1) == 0 || $composer.getDefaultsInvalid()) {
                if ((n & 4) != 0) {
                    currentSort = SortOption.RECENT_FIRST;
                }
                if ((n & 8) != 0) {
                    Function1 function12;
                    Object object2;
                    $this$cache$iv2 = $composer;
                    Object it$iv2 = $this$cache$iv2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Function1 value$iv2 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                        $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                        object2 = function1;
                    } else {
                        object2 = it$iv2;
                    }
                    function1 = function12 = (Function1)object2;
                }
                if ((n & 0x10) != 0) {
                    sortOptions = (List)SortOption.getEntries();
                    $dirty &= 0xFFFF1FFF;
                }
                if ((n & 0x20) != 0) {
                    placeholder = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), (Composer)$composer, (int)0);
                    $dirty &= 0xFFF8FFFF;
                }
                if ((n & 0x40) != 0) {
                    showSort = true;
                }
                if ((n & 0x80) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
            } else {
                $composer.skipToGroupEnd();
                if ((n & 0x10) != 0) {
                    $dirty &= 0xFFFF1FFF;
                }
                if ((n & 0x20) != 0) {
                    $dirty &= 0xFFF8FFFF;
                }
            }
            $composer.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1583948438, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader (FilterableGridHeader.kt:109)");
            }
            if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            $this$cache$iv2 = (MutableState)object;
            MutableState showSortMenu$delegate = $this$cache$iv2;
            $this$cache$iv2 = PaddingKt.padding-VpY3zN4((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)8.0f));
            $this$cache$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            value$iv = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            horizontalArrangement$iv = measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv2;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            measurePolicy$iv$iv3 = (RowScope)RowScopeInstance.INSTANCE;
            measurePolicy$iv$iv3 = PaddingKt.padding-VpY3zN4$default((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.heightIn-VpY3zN4$default((Modifier)RowScope.weight$default((RowScope)measurePolicy$iv$iv3, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (float)Dp.constructor-impl((float)48.0f), (float)0.0f, (int)2, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f)))), (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer4, 6).getSurface-0d7_KjU(), null, (int)2, null), (float)Dp.constructor-impl((float)12.0f), (float)0.0f, (int)2, null);
            Alignment compositeKeyHash$iv$iv22 = Alignment.Companion.getCenterStart();
            void $composer$iv3 = $composer4;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv4 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = Alignment.Companion.getCenterVertically();
            Modifier compositeKeyHash$iv$iv32 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            void $composer$iv5 = $composer3;
            $this$Layout_u24lambda_u240$iv$iv2 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)$this$Layout_u24lambda_u240$iv$iv2, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv5, (int)48);
            $this$Layout_u24lambda_u240$iv$iv2 = measurePolicy$iv2;
            void $composer$iv$iv3 = $composer$iv5;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            localMap$iv$iv2 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                void factory$iv$iv$iv3;
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv3);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv22 = $composer$iv$iv$iv3;
            RowScope $this$FilterableGridHeader_u24lambda_u244_u240_u240 = (RowScope)RowScopeInstance.INSTANCE;
            ImageVector imageVector = SearchKt.getSearch((Icons.Filled)Icons.INSTANCE.getDefault());
            long l = Color.Companion.getGray-0d7_KjU();
            Modifier modifier2 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, null, (Modifier)modifier2, (long)l, (Composer)$composer2, (int)3504, (int)0);
            imageVector = new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp((int)14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFC, null);
            SolidColor solidColor = new SolidColor(MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getError-0d7_KjU(), null);
            Modifier modifier3 = PaddingKt.padding-VpY3zN4$default((Modifier)RowScope.weight$default((RowScope)$this$FilterableGridHeader_u24lambda_u244_u240_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (float)Dp.constructor-impl((float)8.0f), (float)0.0f, (int)2, null);
            BasicTextFieldKt.BasicTextField((String)searchQuery, onSearchQueryChange, (Modifier)modifier3, (boolean)false, (boolean)false, (TextStyle)imageVector, null, null, (boolean)true, (int)0, (int)0, null, null, null, (Brush)((Brush)solidColor), (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1642378305, (boolean)true, (arg_0, arg_1, arg_2) -> FilterableGridHeaderKt.FilterableGridHeader$lambda$4$0$0$0(searchQuery, placeholder, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)(0x6030000 | 0xE & $dirty | 0x70 & $dirty), (int)196608, (int)16088);
            if (((CharSequence)searchQuery).length() > 0) {
                Object object3;
                void $this$cache$iv3;
                $composer2.startReplaceGroup(1402682864);
                solidColor = $composer2;
                boolean invalid$iv = ($dirty & 0x70) == 32;
                Object it$iv3 = $this$cache$iv3.rememberedValue();
                if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                    Function0 value$iv3 = () -> FilterableGridHeaderKt.FilterableGridHeader$lambda$4$0$0$1$0(onSearchQueryChange);
                    $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                    object3 = value$iv3;
                } else {
                    object3 = it$iv3;
                }
                imageVector = (Function0)object3;
                IconButtonKt.IconButton((Function0)imageVector, (Modifier)SizeKt.sizeIn-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)48.0f), (float)Dp.constructor-impl((float)48.0f), (float)0.0f, (float)0.0f, (int)12, null), (boolean)false, null, null, null, ComposableSingletons$FilterableGridHeaderKt.INSTANCE.getLambda$16094275$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)1572912, (int)60);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1403226790);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv3.endNode();
            $composer$iv$iv$iv2.endNode();
            if (showSort) {
                Object object4;
                Object object5;
                Function0 value$iv4;
                $composer4.startReplaceGroup(1509976086);
                $composer$iv3 = $composer4;
                Modifier modifier$iv = (Modifier)Modifier.Companion;
                $composer2 = Alignment.Companion.getTopStart();
                measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$composer2, (boolean)false);
                $composer$iv$iv2 = $composer$iv3;
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
                measurePolicy$iv$iv = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv2 = $composer$iv$iv2;
                if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv2.startReusableNode();
                if ($composer$iv$iv$iv2.getInserting()) {
                    $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer$iv4 = $composer$iv$iv$iv2;
                BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
                Function0 $this$cache$iv4 = $composer3;
                Object it$iv4 = $this$cache$iv4.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    value$iv4 = () -> FilterableGridHeaderKt.FilterableGridHeader$lambda$4$1$0$0(showSortMenu$delegate);
                    $this$cache$iv4.updateRememberedValue((Object)value$iv4);
                    object5 = value$iv4;
                } else {
                    object5 = it$iv4;
                }
                $this$cache$iv4 = (Function0)object5;
                IconButtonKt.IconButton((Function0)$this$cache$iv4, (Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)48.0f)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f)))), (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer3, 6).getSurface-0d7_KjU(), null, (int)2, null), (boolean)false, null, null, null, ComposableSingletons$FilterableGridHeaderKt.INSTANCE.getLambda$813167783$KawaiiAnimesKMP_composeApp(), (Composer)$composer3, (int)1572870, (int)60);
                MutableState mutableState = showSortMenu$delegate;
                State state2 = (State)mutableState;
                boolean bl = (Boolean)state2.getValue();
                $this$cache$iv4 = $composer3;
                it$iv4 = $this$cache$iv4.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    boolean bl2 = bl;
                    value$iv4 = () -> FilterableGridHeaderKt.FilterableGridHeader$lambda$4$1$1$0(showSortMenu$delegate);
                    bl = bl2;
                    $this$cache$iv4.updateRememberedValue((Object)value$iv4);
                    object4 = value$iv4;
                } else {
                    object4 = it$iv4;
                }
                Function0 function04 = (Function0)object4;
                SkikoMenu_skikoKt.DropdownMenu-IlH_yew((boolean)bl, (Function0)function04, null, (long)0L, null, null, null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer3, 6).getSurface-0d7_KjU(), (float)0.0f, (float)0.0f, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1672312128, (boolean)true, (arg_0, arg_1, arg_2) -> FilterableGridHeaderKt.FilterableGridHeader$lambda$4$1$2(sortOptions, function1, currentSort, showSortMenu$delegate, arg_0, arg_1, arg_2), (Composer)$composer3, (int)54)), (Composer)$composer3, (int)48, (int)48, (int)1916);
                $composer$iv$iv$iv2.endNode();
                $composer4.endReplaceGroup();
            } else {
                $composer4.startReplaceGroup(1511457948);
                $composer4.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> FilterableGridHeaderKt.FilterableGridHeader$lambda$5(string2, (Function1)var1_1, (SortOption)var2_2, function1, sortOptions, placeholder, showSort, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final boolean FilterableGridHeader$lambda$2(MutableState<Boolean> $showSortMenu$delegate) {
        State state2 = (State)$showSortMenu$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void FilterableGridHeader$lambda$3(MutableState<Boolean> $showSortMenu$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final Unit FilterableGridHeader$lambda$0$0(SortOption it) {
        Intrinsics.checkNotNullParameter((Object)((Object)it), (String)"it");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=-1642378305, startOffset=6628, endOffset=7007)
    private static final Unit FilterableGridHeader$lambda$4$0$0$0(String $searchQuery, String $placeholder, Function2 innerTextField, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)innerTextField, (String)"innerTextField");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changedInstance((Object)innerTextField) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void var2_2;
            String string2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1642378305, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FilterableGridHeader.kt:153)");
            }
            if (((CharSequence)string2).length() == 0) {
                void var1_1;
                $composer.startReplaceGroup(175429806);
                TextKt.Text-Nvy7gAk((String)var1_1, null, (long)Color.Companion.getGray-0d7_KjU(), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)24960, (int)0, (int)262122);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(175665251);
                $composer.endReplaceGroup();
            }
            var2_2.invoke((Object)$composer, (Object)(0xE & $dirty));
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var3_3;
            var3_3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit FilterableGridHeader$lambda$4$0$0$1$0(Function1 $onSearchQueryChange) {
        $onSearchQueryChange.invoke((Object)"");
        return Unit.INSTANCE;
    }

    private static final Unit FilterableGridHeader$lambda$4$1$0$0(MutableState $showSortMenu$delegate) {
        FilterableGridHeaderKt.FilterableGridHeader$lambda$3((MutableState<Boolean>)$showSortMenu$delegate, true);
        return Unit.INSTANCE;
    }

    private static final Unit FilterableGridHeader$lambda$4$1$1$0(MutableState $showSortMenu$delegate) {
        FilterableGridHeaderKt.FilterableGridHeader$lambda$3((MutableState<Boolean>)$showSortMenu$delegate, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1185411042, startOffset=8703, endOffset=8995)
    private static final Unit FilterableGridHeader$lambda$4$1$2$0$0(SortOption $option, SortOption $currentSort, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            long l;
            void var1_1;
            SortOption sortOption;
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1185411042, (int)(bl ? 1 : 0), (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FilterableGridHeader.kt:205)");
            }
            bl = false;
            Composer composer = $composer;
            Object object = $option;
            Intrinsics.checkNotNullParameter((Object)object, (String)"<this>");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1226335728, (int)0, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.localizedLabel (FilterableGridHeader.kt:74)");
            }
            Object object2 = switch (WhenMappings.$EnumSwitchMapping$0[object.ordinal()]) {
                case 1 -> {
                    composer.startReplaceGroup(1687598206);
                    object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_name_ascending(Res.string.INSTANCE), (Composer)composer, (int)0);
                    composer.endReplaceGroup();
                    yield object;
                }
                case 2 -> {
                    composer.startReplaceGroup(1687600607);
                    object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_name_descending(Res.string.INSTANCE), (Composer)composer, (int)0);
                    composer.endReplaceGroup();
                    yield object;
                }
                case 3 -> {
                    composer.startReplaceGroup(1687603132);
                    object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_recent_first(Res.string.INSTANCE), (Composer)composer, (int)0);
                    composer.endReplaceGroup();
                    yield object;
                }
                case 4 -> {
                    composer.startReplaceGroup(1687605564);
                    object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_oldest_first(Res.string.INSTANCE), (Composer)composer, (int)0);
                    composer.endReplaceGroup();
                    yield object;
                }
                case 5 -> {
                    composer.startReplaceGroup(1687607969);
                    object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_rating_descending(Res.string.INSTANCE), (Composer)composer, (int)0);
                    composer.endReplaceGroup();
                    yield object;
                }
                case 6 -> {
                    composer.startReplaceGroup(1687610496);
                    object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_rating_ascending(Res.string.INSTANCE), (Composer)composer, (int)0);
                    composer.endReplaceGroup();
                    yield object;
                }
                case 7 -> {
                    composer.startReplaceGroup(1687612992);
                    object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_views_descending(Res.string.INSTANCE), (Composer)composer, (int)0);
                    composer.endReplaceGroup();
                    yield object;
                }
                case 8 -> {
                    composer.startReplaceGroup(1687615455);
                    object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_views_ascending(Res.string.INSTANCE), (Composer)composer, (int)0);
                    composer.endReplaceGroup();
                    yield object;
                }
                case 9 -> {
                    composer.startReplaceGroup(1687618019);
                    object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_episodes_descending(Res.string.INSTANCE), (Composer)composer, (int)0);
                    composer.endReplaceGroup();
                    yield object;
                }
                case 10 -> {
                    composer.startReplaceGroup(1687620674);
                    object = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSort_episodes_ascending(Res.string.INSTANCE), (Composer)composer, (int)0);
                    composer.endReplaceGroup();
                    yield object;
                }
                default -> {
                    composer.startReplaceGroup(1687597643);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
            };
            object = object2;
            if (sortOption == var1_1) {
                $composer.startReplaceGroup(1013684487);
                long l2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU();
                $composer.endReplaceGroup();
                l = l2;
            } else {
                $composer.startReplaceGroup(1013685031);
                $composer.endReplaceGroup();
                l = Color.Companion.getWhite-0d7_KjU();
            }
            TextKt.Text-Nvy7gAk((String)object2, null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262138);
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
    private static final Unit FilterableGridHeader$lambda$4$1$2$0$1$0(Function1 $onSortChange, SortOption $option, MutableState $showSortMenu$delegate) {
        void var2_2;
        void var1_1;
        $onSortChange.invoke((Object)var1_1);
        FilterableGridHeaderKt.FilterableGridHeader$lambda$3((MutableState<Boolean>)var2_2, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1672312128, startOffset=8572, endOffset=9239)
    private static final Unit FilterableGridHeader$lambda$4$1$2(List $sortOptions, Function1 $onSortChange, SortOption $currentSort, MutableState $showSortMenu$delegate, ColumnScope $this$DropdownMenu, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$DropdownMenu, (String)"$this$DropdownMenu");
        if ($composer.shouldExecute(($changed2 & 0x11) != 16, $changed2 & 1)) {
            Object object;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1672312128, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader.<anonymous>.<anonymous>.<anonymous> (FilterableGridHeader.kt:202)");
            }
            object = (Iterable)object;
            object = object.iterator();
            while (object.hasNext()) {
                Object object2;
                void $this$cache$iv;
                $this$DropdownMenu = object.next();
                SortOption option = (SortOption)((Object)$this$DropdownMenu);
                Function2 function2 = (Function2)ComposableLambdaKt.rememberComposableLambda((int)1185411042, (boolean)true, (arg_0, arg_1) -> FilterableGridHeaderKt.FilterableGridHeader$lambda$4$1$2$0$0(option, $currentSort, arg_0, arg_1), (Composer)$composer, (int)54);
                Function1 $changed2 = $onSortChange;
                Composer composer = $composer;
                boolean invalid$iv = $composer.changed((Object)$changed2) | $composer.changed(((Enum)option).ordinal());
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Function2 function22;
                    function2 = function22 = function2;
                    Function0 value$iv = () -> FilterableGridHeaderKt.FilterableGridHeader$lambda$4$1$2$0$1$0($onSortChange, option, $showSortMenu$delegate);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object2 = value$iv;
                } else {
                    object2 = it$iv;
                }
                Function0 function0 = (Function0)object2;
                SkikoMenu_skikoKt.DropdownMenuItem((Function2)function2, (Function0)function0, null, null, null, (boolean)false, null, null, null, (Composer)$composer, (int)6, (int)508);
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit FilterableGridHeader$lambda$5(String $searchQuery, Function1 $onSearchQueryChange, SortOption $currentSort, Function1 $onSortChange, List $sortOptions, String $placeholder, boolean $showSort, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        FilterableGridHeaderKt.FilterableGridHeader($searchQuery, (Function1<? super String, Unit>)var1_1, (SortOption)var2_2, (Function1<? super SortOption, Unit>)var3_3, $sortOptions, $placeholder, $showSort, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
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

