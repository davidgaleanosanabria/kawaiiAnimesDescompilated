/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimateAsStateKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.CloseKt
 *  androidx.compose.material.icons.rounded.ExpandMoreKt
 *  androidx.compose.material3.IconKt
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
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CloseKt;
import androidx.compose.material.icons.rounded.ExpandMoreKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import com.darkdeveloper.kawaiianimes.ui.search.FilterKind;
import com.darkdeveloper.kawaiianimes.ui.search.SearchFilters;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\u001a]\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\r\u001aY\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\u001b\u00a8\u0006\u001c\u00b2\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001f\u001a\u00020\u001eX\u008a\u0084\u0002\u00b2\u0006\n\u0010 \u001a\u00020!X\u008a\u0084\u0002"}, d2={"SearchFilterRow", "", "filters", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "focusedIndex", "", "onOpen", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/ui/search/FilterKind;", "onClear", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "FilterChipControl", "label", "", "value", "active", "", "focused", "clear", "onClick", "(Ljava/lang/String;Ljava/lang/String;ZZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "ring", "Landroidx/compose/ui/graphics/Color;", "background", "scale", ""})
@SourceDebugExtension(value={"SMAP\nSearchFilterRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchFilterRow.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchFilterRowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,115:1\n142#2:116\n142#2:117\n142#2:165\n142#2:172\n142#2:173\n142#2:202\n142#2:203\n99#3,6:118\n106#3:158\n99#3,6:174\n106#3:207\n81#4,6:124\n88#4,6:139\n96#4:157\n81#4,6:180\n88#4,6:195\n96#4:206\n402#5,9:130\n411#5:145\n412#5,2:155\n402#5,9:186\n411#5:201\n412#5,2:204\n2208#6,2:146\n2210#6:154\n1047#7,6:148\n1047#7,6:159\n1047#7,6:166\n85#8:208\n85#8:209\n85#8:210\n*S KotlinDebug\n*F\n+ 1 SearchFilterRow.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchFilterRowKt\n*L\n45#1:116\n46#1:117\n101#1:165\n103#1:172\n104#1:173\n107#1:202\n111#1:203\n44#1:118,6\n44#1:158\n93#1:174,6\n93#1:207\n44#1:124,6\n44#1:139,6\n44#1:157\n93#1:180,6\n93#1:195,6\n93#1:206\n44#1:130,9\n44#1:145\n44#1:155,2\n93#1:186,9\n93#1:201\n93#1:204,2\n49#1:146,2\n49#1:154\n55#1:148,6\n95#1:159,6\n102#1:166,6\n82#1:208\n83#1:209\n92#1:210\n*E\n"})
public final class SearchFilterRowKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=488589785, startOffset=1616, endOffset=2719)
    public static final void SearchFilterRow(FilterOptions filters, Integer focusedIndex, Function1<? super FilterKind, Unit> onOpen, Function0<Unit> onClear, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block25: {
            int n2;
            int n3;
            block24: {
                block23: {
                    Intrinsics.checkNotNullParameter((Object)filters, (String)"filters");
                    Intrinsics.checkNotNullParameter(onOpen, (String)"onOpen");
                    Intrinsics.checkNotNullParameter(onClear, (String)"onClear");
                    $composer = $composer.startRestartGroup(488589785);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)filters) : $composer.changedInstance((Object)filters)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed((Object)focusedIndex) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changedInstance(onOpen) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changedInstance(onClear) ? 2048 : 1024;
                    }
                    if ((n & 0x10) == 0) break block23;
                    n3 = $dirty;
                    n2 = 24576;
                    break block24;
                }
                if (($changed & 0x6000) != 0) break block25;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 16384 : 8192;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if ((n & 0x10) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)488589785, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.SearchFilterRow (SearchFilterRow.kt:42)");
            }
            Modifier modifier2 = PaddingKt.padding-VpY3zN4((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)36.0f), (float)Dp.constructor-impl((float)14.0f));
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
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
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(-972248406);
            Iterable $this$forEachIndexed$iv = (Iterable)FilterKind.getEntries();
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                Object object;
                void $this$cache$iv;
                Function0 kind;
                if (($this$Layout_u24lambda_u240$iv$iv = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                item$iv = (FilterKind)((Object)item$iv);
                int index22 = $this$Layout_u24lambda_u240$iv$iv;
                String string2 = kind.getLabel();
                Object object2 = SearchFilters.INSTANCE.summary((FilterKind)kind, filters);
                Object object3 = filters;
                void var16_20 = kind;
                SearchFilters searchFilters = SearchFilters.INSTANCE;
                Intrinsics.checkNotNullParameter((Object)var16_20, (String)"kind");
                Intrinsics.checkNotNullParameter((Object)object3, (String)"filters");
                boolean bl = !((Collection)SearchFilters.selectedIds((FilterKind)var16_20, (FilterOptions)object3)).isEmpty();
                Integer n4 = focusedIndex;
                boolean bl2 = n4 != null && n4 == index22;
                boolean bl3 = false;
                void index22 = $composer2;
                boolean invalid$iv = ($dirty & 0x380) == 256 | $composer.changed(((Enum)kind).ordinal());
                Object it$iv2 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    boolean bl4 = bl2;
                    boolean it$iv2 = bl;
                    object3 = object2;
                    String string3 = string2;
                    kind = () -> SearchFilterRowKt.SearchFilterRow$lambda$0$0$0$0(onOpen, (FilterKind)kind);
                    string2 = string3;
                    object2 = object3;
                    bl = it$iv2;
                    bl2 = bl4;
                    bl3 = false;
                    Function0 value$iv = kind;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv2;
                }
                function0 = (Function0)object;
                SearchFilterRowKt.FilterChipControl(string2, (String)object2, bl, bl2, bl3, (Function0<Unit>)function0, (Composer)$composer2, 0, 16);
            }
            $composer2.endReplaceGroup();
            if (SearchFilters.anyActive(filters)) {
                $composer2.startReplaceGroup(-74546352);
                Integer n5 = focusedIndex;
                int n6 = FilterKind.getEntries().size();
                SearchFilterRowKt.FilterChipControl("Limpiar", null, false, n5 != null && n5 == n6, true, onClear, (Composer)$composer2, 0x61B6 | 0x70000 & $dirty << 6, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-74272467);
                $composer2.endReplaceGroup();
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
            void var3_3;
            void var2_2;
            void var1_1;
            FilterOptions filterOptions;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchFilterRowKt.SearchFilterRow$lambda$1(filterOptions, (Integer)var1_1, (Function1)var2_2, (Function0)var3_3, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1013542613, startOffset=2741, endOffset=4736)
    private static final void FilterChipControl(String label, String value, boolean active, boolean focused, boolean clear2, Function0<Unit> onClick, Composer $composer, int $changed, int n) {
        int $dirty;
        block28: {
            int n2;
            int n3;
            block27: {
                block26: {
                    $composer = $composer.startRestartGroup(-1013542613);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)label) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed((Object)value) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed(active) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changed(focused) ? 2048 : 1024;
                    }
                    if ((n & 0x10) == 0) break block26;
                    n3 = $dirty;
                    n2 = 24576;
                    break block27;
                }
                if (($changed & 0x6000) != 0) break block28;
                n3 = $dirty;
                n2 = $composer.changed(clear2) ? 16384 : 8192;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            long l;
            Object object;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Function0 verticalAlignment$iv;
            void horizontalArrangement$iv;
            Object object2;
            Object object3;
            Function1 value$iv;
            Composer $this$cache$iv;
            if ((n & 0x10) != 0) {
                clear2 = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1013542613, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.FilterChipControl (SearchFilterRow.kt:78)");
            }
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape((int)50);
            long accent = ColorKt.Color((long)4286352639L);
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"filterRing", null, (Composer)$composer, (int)432, (int)8);
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(active ? Color.copy-wmQWz5c$default((long)accent, (float)0.28f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : (focused ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null))), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"filterBackground", null, (Composer)$composer, (int)432, (int)8);
            State scale$delegate = AnimateAsStateKt.animateFloatAsState((float)(focused ? 1.05f : 1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"filterScale", null, (Composer)$composer, (int)3072, (int)20);
            Modifier modifier = (Modifier)Modifier.Companion;
            Composer composer = $composer;
            boolean invalid$iv22 = $composer.changed((Object)scale$delegate);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
                modifier = invalid$iv22 = modifier;
                value$iv = arg_0 -> SearchFilterRowKt.FilterChipControl$lambda$3$0(scale$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv;
            }
            value$iv = (Function1)object3;
            Modifier modifier2 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier, (Function1)value$iv), (Shape)((Shape)shape)), (long)SearchFilterRowKt.FilterChipControl$lambda$1((State<Color>)background$delegate), null, (int)2, null), (float)Dp.constructor-impl((float)2.0f), (long)SearchFilterRowKt.FilterChipControl$lambda$0((State<Color>)ring$delegate), (Shape)((Shape)shape));
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                modifier2 = invalid$iv22 = modifier2;
                MutableInteractionSource value$iv2 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object2 = value$iv2;
            } else {
                object2 = it$iv;
            }
            value$iv = (MutableInteractionSource)object2;
            value$iv = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)modifier2, (MutableInteractionSource)value$iv, null, (boolean)false, null, null, onClick, (int)28, null), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)10.0f));
            $this$cache$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Alignment.Vertical invalid$iv22 = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            verticalAlignment$iv = ComposeUiNode.Companion.getConstructor();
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
            if (clear2) {
                $composer2.startReplaceGroup(-974932321);
                object = CloseKt.getClose((Icons.Rounded)Icons.Rounded.INSTANCE);
                l = Color.Companion.getWhite-0d7_KjU();
                Modifier modifier3 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f));
                IconKt.Icon-ww6aTOc((ImageVector)object, null, (Modifier)modifier3, (long)l, (Composer)$composer2, (int)3504, (int)0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-974851597);
                $composer2.endReplaceGroup();
            }
            long l2 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l3 = TextUnitKt.getSp((int)13);
            object = FontWeight.Companion.getMedium();
            TextKt.Text-Nvy7gAk((String)label, null, (long)l2, null, (long)l3, null, (FontWeight)object, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty), (int)27648, (int)237482);
            if (value != null) {
                $composer2.startReplaceGroup(-974673440);
                object = value;
                l = active ? Color.Companion.getWhite-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                long l4 = TextUnitKt.getSp((int)13);
                FontWeight fontWeight = FontWeight.Companion.getBold();
                TextKt.Text-Nvy7gAk((String)object, null, (long)l, null, (long)l4, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)(0x186000 | 0xE & $dirty >> 3), (int)27648, (int)237482);
                object = ExpandMoreKt.getExpandMore((Icons.Rounded)Icons.Rounded.INSTANCE);
                l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                fontWeight = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f));
                IconKt.Icon-ww6aTOc((ImageVector)object, null, (Modifier)fontWeight, (long)l, (Composer)$composer2, (int)3504, (int)0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-974378413);
                $composer2.endReplaceGroup();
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
            void var3_3;
            void var2_2;
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchFilterRowKt.FilterChipControl$lambda$6(string2, (String)var1_1, (boolean)var2_2, (boolean)var3_3, clear2, onClick, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final long FilterChipControl$lambda$0(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long FilterChipControl$lambda$1(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final float FilterChipControl$lambda$2(State<Float> $scale$delegate) {
        State<Float> state2 = $scale$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SearchFilterRow$lambda$0$0$0$0(Function1 $onOpen, FilterKind $kind) {
        void var1_1;
        $onOpen.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SearchFilterRow$lambda$1(FilterOptions $filters, Integer $focusedIndex, Function1 $onOpen, Function0 $onClear, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        SearchFilterRowKt.SearchFilterRow($filters, (Integer)var1_1, (Function1<? super FilterKind, Unit>)var2_2, (Function0<Unit>)var3_3, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit FilterChipControl$lambda$3$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(SearchFilterRowKt.FilterChipControl$lambda$2((State<Float>)$scale$delegate));
        var1_1.setScaleY(SearchFilterRowKt.FilterChipControl$lambda$2((State<Float>)state2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit FilterChipControl$lambda$6(String $label, String $value, boolean $active, boolean $focused, boolean $clear, Function0 $onClick, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        SearchFilterRowKt.FilterChipControl($label, (String)var1_1, (boolean)var2_2, (boolean)var3_3, $clear, (Function0<Unit>)$onClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

