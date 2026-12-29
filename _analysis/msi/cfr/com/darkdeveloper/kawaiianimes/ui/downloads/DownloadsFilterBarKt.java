/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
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
 *  androidx.compose.material.icons.rounded.CheckCircleKt
 *  androidx.compose.material.icons.rounded.DownloadKt
 *  androidx.compose.material.icons.rounded.ErrorOutlineKt
 *  androidx.compose.material.icons.rounded.HourglassTopKt
 *  androidx.compose.material.icons.rounded.PauseCircleKt
 *  androidx.compose.material.icons.rounded.ViewListKt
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
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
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
import androidx.compose.material.icons.rounded.CheckCircleKt;
import androidx.compose.material.icons.rounded.DownloadKt;
import androidx.compose.material.icons.rounded.ErrorOutlineKt;
import androidx.compose.material.icons.rounded.HourglassTopKt;
import androidx.compose.material.icons.rounded.PauseCircleKt;
import androidx.compose.material.icons.rounded.ViewListKt;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadFilterCycle;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsPalette;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsSummary;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ai\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0001j\u0002`\u00052\n\u0010\u0006\u001a\u00060\u0001j\u0002`\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0016\u0010\u000b\u001a\u0012\u0012\b\u0012\u00060\u0001j\u0002`\u0005\u0012\u0004\u0012\u00020\u00030\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0001b\u0002\b\u0010b\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u00a2\u0006\u0002\u0010\u000f\u001aQ\u0010\u0014\u001a\u00020\u00032\n\u0010\u0015\u001a\u00060\u0001j\u0002`\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u001aH\u0003b\u0002\b\u0010b\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u00a2\u0006\u0002\u0010\u001b\u001a\u0014\u0010\u001c\u001a\u00020\u001d2\n\u0010\u0015\u001a\u00060\u0001j\u0002`\u0005H\u0002\u001a\u0019\u0010\u001e\u001a\u00020\u001f2\n\u0010\u0015\u001a\u00060\u0001j\u0002`\u0005H\u0002\u00a2\u0006\u0002\u0010 *\f\b\u0002\u0010\u0000\"\u00020\u00012\u00020\u0001\u00a8\u0006!\u00b2\u0006\n\u0010\"\u001a\u00020\u001fX\u008a\u0084\u0002\u00b2\u0006\n\u0010#\u001a\u00020\u001fX\u008a\u0084\u0002"}, d2={"Filter", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;", "DownloadsFilterBar", "", "selected", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/Filter;", "cursor", "summary", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;", "keyboardFocused", "", "onSelect", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "FilterSegment", "filter", "count", "", "focused", "onClick", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;IZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "filterIcon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "filterColor", "Landroidx/compose/ui/graphics/Color;", "(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;)J", "KawaiiAnimesKMP:composeApp", "background", "ring"})
@SourceDebugExtension(value={"SMAP\nDownloadsFilterBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsFilterBar.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsFilterBarKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,119:1\n142#2:120\n142#2:153\n142#2:154\n142#2:155\n142#2:203\n142#2:210\n142#2:211\n142#2:240\n142#2:241\n99#3:121\n96#3,9:122\n99#3:156\n97#3,8:157\n106#3:198\n106#3:202\n99#3,6:212\n106#3:245\n81#4,6:131\n88#4,6:146\n81#4,6:165\n88#4,6:180\n96#4:197\n96#4:201\n81#4,6:218\n88#4,6:233\n96#4:244\n402#5,9:137\n411#5:152\n402#5,9:171\n411#5:186\n412#5,2:195\n412#5,2:199\n402#5,9:224\n411#5:239\n412#5,2:242\n2199#6:187\n2200#6:194\n1047#7,6:188\n1047#7,6:204\n85#8:246\n85#8:247\n*S KotlinDebug\n*F\n+ 1 DownloadsFilterBar.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsFilterBarKt\n*L\n49#1:120\n56#1:153\n57#1:154\n58#1:155\n84#1:203\n86#1:210\n87#1:211\n90#1:240\n97#1:241\n48#1:121\n48#1:122,9\n52#1:156\n52#1:157,8\n52#1:198\n48#1:202\n80#1:212,6\n80#1:245\n48#1:131,6\n48#1:146,6\n52#1:165,6\n52#1:180,6\n52#1:197\n48#1:201\n80#1:218,6\n80#1:233,6\n80#1:244\n48#1:137,9\n48#1:152\n52#1:171,9\n52#1:186\n52#1:195,2\n48#1:199,2\n80#1:224,9\n80#1:239\n80#1:242,2\n60#1:187\n60#1:194\n66#1:188,6\n85#1:204,6\n77#1:246\n78#1:247\n*E\n"})
public final class DownloadsFilterBarKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-310571036, startOffset=1687, endOffset=2823)
    public static final void DownloadsFilterBar(DownloadsViewModel.DownloadFilter selected, DownloadsViewModel.DownloadFilter cursor, DownloadsSummary summary, boolean keyboardFocused, Function1<? super DownloadsViewModel.DownloadFilter, Unit> onSelect, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block26: {
            int n2;
            int n3;
            block25: {
                block24: {
                    Intrinsics.checkNotNullParameter((Object)((Object)selected), (String)"selected");
                    Intrinsics.checkNotNullParameter((Object)((Object)cursor), (String)"cursor");
                    Intrinsics.checkNotNullParameter((Object)summary, (String)"summary");
                    Intrinsics.checkNotNullParameter(onSelect, (String)"onSelect");
                    $composer = $composer.startRestartGroup(-310571036);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed(((Enum)selected).ordinal()) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(((Enum)cursor).ordinal()) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= (($changed & 0x200) == 0 ? $composer.changed((Object)summary) : $composer.changedInstance((Object)summary)) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changed(keyboardFocused) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changedInstance(onSelect) ? 16384 : 8192;
                    }
                    if ((n & 0x20) == 0) break block24;
                    n3 = $dirty;
                    n2 = 196608;
                    break block25;
                }
                if (($changed & 0x30000) != 0) break block26;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 131072 : 65536;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void horizontalArrangement$iv;
            void $composer3;
            Arrangement.Horizontal measurePolicy$iv$iv2;
            void factory$iv$iv$iv;
            void modifier$iv$iv2;
            void verticalAlignment$iv;
            if ((n & 0x20) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-310571036, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsFilterBar (DownloadsFilterBar.kt:45)");
            }
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape((int)50);
            Object object = PaddingKt.padding-VpY3zN4((Modifier)modifier, (float)Dp.constructor-impl((float)40.0f), (float)Dp.constructor-impl((float)14.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontal, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)48);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            shape = PaddingKt.padding-3ABfNKs((Modifier)BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)shape)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.06f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)shape)), (float)Dp.constructor-impl((float)4.0f));
            measurePolicy$iv$iv2 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)2.0f));
            void $composer$iv22 = $composer3;
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv22, (int)6);
            void $composer$iv$iv2 = $composer$iv22;
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv = ComposeUiNode.Companion.getConstructor();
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
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv3 = $composer$iv$iv$iv2;
            RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(-738066651);
            object = DownloadFilterCycle.visible(selected, summary);
            object = object.iterator();
            while (object.hasNext()) {
                Object object2;
                void $this$cache$iv;
                DownloadsViewModel.DownloadFilter filter;
                Object compositeKeyHash$iv$iv2 = object.next();
                DownloadsViewModel.DownloadFilter downloadFilter = (DownloadsViewModel.DownloadFilter)((Object)compositeKeyHash$iv$iv2);
                int n4 = DownloadFilterCycle.count(filter, summary);
                boolean bl = filter == selected;
                boolean bl2 = keyboardFocused && filter == cursor;
                localMap$iv$iv = $composer2;
                boolean invalid$iv = ($dirty & 0xE000) == 16384 | $composer.changed(((Enum)filter).ordinal());
                Object it$iv2 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    boolean bl3 = bl2;
                    boolean it$iv2 = bl;
                    int n5 = n4;
                    DownloadsViewModel.DownloadFilter downloadFilter2 = downloadFilter;
                    filter = () -> DownloadsFilterBarKt.DownloadsFilterBar$lambda$0$0$0$0$0(onSelect, filter);
                    downloadFilter = downloadFilter2;
                    n4 = n5;
                    bl = it$iv2;
                    bl2 = bl3;
                    DownloadsViewModel.DownloadFilter value$iv = filter;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object2 = value$iv;
                } else {
                    object2 = it$iv2;
                }
                Function0 function02 = (Function0)object2;
                DownloadsFilterBarKt.FilterSegment(downloadFilter, n4, bl, bl2, (Function0<Unit>)function02, (Composer)$composer2, 0);
            }
            $composer2.endReplaceGroup();
            $composer$iv$iv$iv2.endNode();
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
            DownloadsViewModel.DownloadFilter downloadFilter;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DownloadsFilterBarKt.DownloadsFilterBar$lambda$1(downloadFilter, (DownloadsViewModel.DownloadFilter)var1_1, (DownloadsSummary)var2_2, (boolean)var3_3, onSelect, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1215316623, startOffset=2845, endOffset=4519)
    private static final void FilterSegment(DownloadsViewModel.DownloadFilter filter, int count, boolean selected, boolean focused, Function0<Unit> onClick, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-1215316623);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(((Enum)filter).ordinal()) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(count) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(selected) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed(focused) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            MeasurePolicy horizontalArrangement$iv;
            MeasurePolicy measurePolicy$iv;
            Object object;
            MutableInteractionSource value$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1215316623, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.FilterSegment (DownloadsFilterBar.kt:73)");
            }
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape((int)50);
            long accent = DownloadsFilterBarKt.filterColor(filter);
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(selected ? Color.copy-wmQWz5c$default((long)accent, (float)0.9f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"segmentBackground", null, (Composer)$composer, (int)432, (int)8);
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"segmentRing", null, (Composer)$composer, (int)432, (int)8);
            long content = selected ? Color.Companion.getWhite-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(focused ? 0.95f : 0.65f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            Object object2 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)shape)), (long)DownloadsFilterBarKt.FilterSegment$lambda$0((State<Color>)background$delegate), null, (int)2, null), (float)Dp.constructor-impl((float)2.0f), (long)DownloadsFilterBarKt.FilterSegment$lambda$1((State<Color>)ring$delegate), (Shape)((Shape)shape));
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object2;
                object2 = it$iv;
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            it$iv = (MutableInteractionSource)object;
            it$iv = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)object2, (MutableInteractionSource)it$iv, null, (boolean)false, null, null, onClick, (int)28, null), (float)Dp.constructor-impl((float)14.0f), (float)Dp.constructor-impl((float)8.0f));
            $this$cache$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)7.0f));
            value$iv = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            horizontalArrangement$iv = measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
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
            Object object3 = DownloadsFilterBarKt.filterIcon(filter);
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f));
            IconKt.Icon-ww6aTOc((ImageVector)object3, null, (Modifier)modifier, (long)content, (Composer)$composer2, (int)432, (int)0);
            object3 = filter.getLabel();
            long l = TextUnitKt.getSp((int)13);
            modifier = selected ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium();
            TextKt.Text-Nvy7gAk((String)object3, null, (long)content, null, (long)l, null, (FontWeight)modifier, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)24576, (int)27648, (int)237482);
            object3 = String.valueOf(count);
            l = selected ? Color.Companion.getWhite-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l2 = TextUnitKt.getSp((int)11);
            modifier = FontWeight.Companion.getBold();
            Modifier modifier2 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)(selected ? 0.22f : 0.25f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)7.0f), (float)Dp.constructor-impl((float)1.0f));
            TextKt.Text-Nvy7gAk((String)object3, (Modifier)modifier2, (long)l, null, (long)l2, null, (FontWeight)modifier, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597440, (int)0, (int)262056);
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
            DownloadsViewModel.DownloadFilter downloadFilter;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DownloadsFilterBarKt.FilterSegment$lambda$4(downloadFilter, (int)var1_1, (boolean)var2_2, (boolean)var3_3, onClick, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final ImageVector filterIcon(DownloadsViewModel.DownloadFilter filter) {
        switch (WhenMappings.$EnumSwitchMapping$0[filter.ordinal()]) {
            case 1: {
                return ViewListKt.getViewList((Icons.Rounded)Icons.Rounded.INSTANCE);
            }
            case 2: {
                return DownloadKt.getDownload((Icons.Rounded)Icons.Rounded.INSTANCE);
            }
            case 3: {
                return HourglassTopKt.getHourglassTop((Icons.Rounded)Icons.Rounded.INSTANCE);
            }
            case 4: {
                return PauseCircleKt.getPauseCircle((Icons.Rounded)Icons.Rounded.INSTANCE);
            }
            case 5: {
                return CheckCircleKt.getCheckCircle((Icons.Rounded)Icons.Rounded.INSTANCE);
            }
            case 6: {
                return ErrorOutlineKt.getErrorOutline((Icons.Rounded)Icons.Rounded.INSTANCE);
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final long filterColor(DownloadsViewModel.DownloadFilter filter) {
        switch (WhenMappings.$EnumSwitchMapping$0[filter.ordinal()]) {
            case 1: {
                return ColorKt.Color((long)4284246976L);
            }
            case 2: {
                return DownloadsPalette.INSTANCE.getRunning-0d7_KjU();
            }
            case 3: {
                return DownloadsPalette.INSTANCE.getQueued-0d7_KjU();
            }
            case 4: {
                return DownloadsPalette.INSTANCE.getPaused-0d7_KjU();
            }
            case 5: {
                return DownloadsPalette.INSTANCE.getDone-0d7_KjU();
            }
            case 6: {
                return DownloadsPalette.INSTANCE.getFailed-0d7_KjU();
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final long FilterSegment$lambda$0(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long FilterSegment$lambda$1(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DownloadsFilterBar$lambda$0$0$0$0$0(Function1 $onSelect, DownloadsViewModel.DownloadFilter $filter) {
        void var1_1;
        $onSelect.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DownloadsFilterBar$lambda$1(DownloadsViewModel.DownloadFilter $selected, DownloadsViewModel.DownloadFilter $cursor, DownloadsSummary $summary, boolean $keyboardFocused, Function1 $onSelect, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DownloadsFilterBarKt.DownloadsFilterBar($selected, (DownloadsViewModel.DownloadFilter)var1_1, (DownloadsSummary)var2_2, (boolean)var3_3, (Function1<? super DownloadsViewModel.DownloadFilter, Unit>)$onSelect, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit FilterSegment$lambda$4(DownloadsViewModel.DownloadFilter $filter, int $count, boolean $selected, boolean $focused, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DownloadsFilterBarKt.FilterSegment($filter, (int)var1_1, (boolean)var2_2, (boolean)var3_3, (Function0<Unit>)$onClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DownloadsViewModel.DownloadFilter.values().length];
            try {
                nArray[DownloadsViewModel.DownloadFilter.ALL.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsViewModel.DownloadFilter.ACTIVE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsViewModel.DownloadFilter.QUEUED.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsViewModel.DownloadFilter.PAUSED.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsViewModel.DownloadFilter.COMPLETED.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsViewModel.DownloadFilter.FAILED.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

