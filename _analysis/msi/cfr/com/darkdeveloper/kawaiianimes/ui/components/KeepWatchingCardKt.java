/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.AspectRatioKt
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.CloseKt
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.SurfaceKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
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
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.StrokeCap
 *  androidx.compose.ui.graphics.drawscope.DrawScope
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.window.Dialog_skikoKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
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
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.Dialog_skikoKt;
import com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem;
import com.darkdeveloper.kawaiianimes.ui.components.CardTitleMarqueeKt;
import com.darkdeveloper.kawaiianimes.ui.components.CardTitleModifiers;
import com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$KeepWatchingCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.ImagePlaceholderKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\u001aY\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\t\u001aC\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0001b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\u0014\u00a8\u0006\u0015\u00b2\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u008e\u0002"}, d2={"KeepWatchingCard", "", "item", "Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;", "onClick", "Lkotlin/Function1;", "onDelete", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "DeleteConfirmDialog", "animeName", "", "onConfirm", "Lkotlin/Function0;", "onDismiss", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "showDeleteDialog", ""})
@SourceDebugExtension(value={"SMAP\nKeepWatchingCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeepWatchingCard.kt\ncom/darkdeveloper/kawaiianimes/ui/components/KeepWatchingCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,217:1\n1047#2,6:218\n1047#2,6:224\n1047#2,6:230\n1047#2,6:268\n1047#2,6:307\n1047#2,6:355\n1047#2,6:364\n87#3:236\n84#3,9:237\n94#3:374\n87#3:379\n84#3,9:380\n94#3:451\n81#4,6:246\n88#4,6:261\n81#4,6:284\n88#4,6:299\n81#4,6:324\n88#4,6:339\n96#4:349\n96#4:353\n96#4:373\n81#4,6:389\n88#4,6:404\n81#4,6:422\n88#4,6:437\n96#4:446\n96#4:450\n402#5,9:252\n411#5:267\n402#5,9:290\n411#5:305\n402#5,9:330\n411#5:345\n412#5,2:347\n412#5,2:351\n412#5,2:371\n402#5,9:395\n411#5:410\n402#5,9:428\n411#5,3:443\n412#5,2:448\n70#6:274\n67#6,9:275\n70#6:314\n67#6,9:315\n77#6:350\n77#6:354\n142#7:306\n142#7:313\n142#7:346\n142#7:361\n142#7:362\n142#7:363\n142#7:370\n142#7:378\n142#7:411\n142#7:412\n142#7:452\n85#8:375\n117#8,2:376\n99#9:413\n97#9,8:414\n106#9:447\n*S KotlinDebug\n*F\n+ 1 KeepWatchingCard.kt\ncom/darkdeveloper/kawaiianimes/ui/components/KeepWatchingCardKt\n*L\n67#1:218,6\n72#1:224,6\n76#1:230,6\n87#1:268,6\n123#1:307,6\n137#1:355,6\n146#1:364,6\n80#1:236\n80#1:237,9\n80#1:374\n188#1:379\n188#1:380,9\n188#1:451\n80#1:246,6\n80#1:261,6\n81#1:284,6\n81#1:299,6\n117#1:324,6\n117#1:339,6\n117#1:349\n81#1:353\n80#1:373\n188#1:389,6\n188#1:404,6\n199#1:422,6\n199#1:437,6\n199#1:446\n188#1:450\n80#1:252,9\n80#1:267\n81#1:290,9\n81#1:305\n117#1:330,9\n117#1:345\n117#1:347,2\n81#1:351,2\n80#1:371,2\n188#1:395,9\n188#1:410\n199#1:428,9\n199#1:443,3\n188#1:448,2\n81#1:274\n81#1:275,9\n117#1:314\n117#1:315,9\n117#1:350\n81#1:354\n120#1:306\n124#1:313\n130#1:346\n140#1:361\n141#1:362\n145#1:363\n150#1:370\n188#1:378\n193#1:411\n198#1:412\n186#1:452\n67#1:375\n67#1:376,2\n199#1:413\n199#1:414,8\n199#1:447\n*E\n"})
public final class KeepWatchingCardKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=702354774, startOffset=2381, endOffset=6209)
    private static void KeepWatchingCard(KeepWatchingItem item, Function1<? super KeepWatchingItem, Unit> onClick, Function1<? super KeepWatchingItem, Unit> onDelete, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block41: {
            int n2;
            int n3;
            block40: {
                block39: {
                    Intrinsics.checkNotNullParameter((Object)item, (String)"item");
                    Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                    Intrinsics.checkNotNullParameter(onDelete, (String)"onDelete");
                    $composer = $composer.startRestartGroup(702354774);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)item) : $composer.changedInstance((Object)item)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changedInstance(onDelete) ? 256 : 128;
                    }
                    if ((n & 8) == 0) break block39;
                    n3 = $dirty;
                    n2 = 3072;
                    break block40;
                }
                if (($changed & 0xC00) != 0) break block41;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 2048 : 1024;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            TextStyle textStyle;
            MutableState mutableState;
            Object object;
            void $composer2;
            void $composer$iv;
            void modifier$iv$iv;
            void modifier$iv;
            MutableState mutableState2;
            MutableState value$iv;
            void $composer3;
            void modifier$iv$iv2;
            Object object2;
            Object value$iv2;
            void $composer4;
            void measurePolicy$iv$iv;
            void modifier$iv$iv3;
            void $composer$iv2;
            Modifier value$iv3;
            MutableState mutableState3;
            Object object3;
            if ((n & 8) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)702354774, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.KeepWatchingCard (KeepWatchingCard.kt:61)");
            }
            long titleSize = Dimens.INSTANCE.itemTitleSize-5XXgJZs($composer, 6);
            long labelSize = Dimens.INSTANCE.itemLabelSize-5XXgJZs($composer, 6);
            CardTitleModifiers titleModifiers = CardTitleMarqueeKt.rememberCardTitleModifiers($composer, 0);
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableState value$iv4 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv4);
                object3 = value$iv4;
            } else {
                object3 = it$iv;
            }
            MutableState showDeleteDialog$delegate = mutableState3 = (MutableState)object3;
            MutableState mutableState4 = mutableState3;
            State state2 = (State)mutableState3;
            if (((Boolean)state2.getValue()).booleanValue()) {
                Object object4;
                Object object5;
                String string2;
                $composer.startReplaceGroup(-1229186257);
                String string3 = item.getAnimeName();
                $this$cache$iv = $composer;
                boolean invalid$iv = ($dirty & 0x380) == 256 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)item));
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    string3 = string2 = string3;
                    value$iv3 = () -> KeepWatchingCardKt.KeepWatchingCard$lambda$3$0(onDelete, item, showDeleteDialog$delegate);
                    $this$cache$iv.updateRememberedValue((Object)value$iv3);
                    object5 = value$iv3;
                } else {
                    object5 = it$iv;
                }
                value$iv3 = (Function0)object5;
                Function0 function0 = value$iv3;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Function0 function02 = function0;
                    string2 = string3;
                    Function0 function03 = () -> KeepWatchingCardKt.KeepWatchingCard$lambda$4$0(showDeleteDialog$delegate);
                    string3 = string2;
                    function0 = function02;
                    value$iv3 = function03;
                    $this$cache$iv.updateRememberedValue((Object)value$iv3);
                    object4 = value$iv3;
                } else {
                    object4 = it$iv;
                }
                value$iv3 = (Function0)object4;
                KeepWatchingCardKt.DeleteConfirmDialog(string3, (Function0<Unit>)function0, (Function0<Unit>)value$iv3, $composer, 384);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1228943124);
                $composer.endReplaceGroup();
            }
            value$iv3 = modifier;
            Composer composer = $composer;
            int $changed$iv = 0xE & $dirty >> 9;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)(0xE & $changed$iv >> 3 | 0x70 & $changed$iv >> 3));
            verticalArrangement$iv = measurePolicy$iv;
            void $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
            Object object6 = ComposeUiNode.Companion.getConstructor();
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
            void $composer$iv3 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            Modifier modifier2 = AspectRatioKt.aspectRatio$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dimens.INSTANCE.getCornerRadiusMedium-D9Ej5fM()))), (float)1.6f, (boolean)false, (int)2, null).then(titleModifiers.getCard());
            boolean bl = false;
            Object v9 = null;
            Object v10 = null;
            Object v11 = null;
            measurePolicy$iv$iv = $composer4;
            boolean invalid$iv2 = ($dirty & 0x70) == 32 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)item));
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                Modifier invalid$iv2 = modifier2;
                it$iv = () -> KeepWatchingCardKt.KeepWatchingCard$lambda$5$0$0(onClick, item);
                modifier2 = invalid$iv2;
                bl = false;
                v9 = null;
                v10 = null;
                v11 = null;
                value$iv2 = it$iv;
                $this$cache$iv.updateRememberedValue(value$iv2);
                object2 = value$iv2;
            } else {
                object2 = it$iv;
            }
            value$iv2 = (Function0)object2;
            value$iv2 = ClickableKt.clickable-oSLSa3U$default((Modifier)modifier2, (boolean)bl, v9, v10, v11, (Function0)value$iv2, (int)15, null);
            $composer$iv = $composer4;
            $this$cache$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv, (boolean)false);
            $this$cache$iv = measurePolicy$iv2;
            void $composer$iv$iv2 = $composer$iv;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Function0 materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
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
            Object $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv4 = $composer$iv$iv$iv2;
            BoxScope $this$KeepWatchingCard_u24lambda_u245_u241 = (BoxScope)BoxScopeInstance.INSTANCE;
            String string4 = item.getAnimeBanner();
            if (string4 == null) {
                string4 = item.getAnimePoster();
            }
            materialized$iv$iv2 = string4;
            Modifier modifier3 = new Object[2];
            Modifier modifier4 = modifier3;
            modifier3[0] = item.getAnimeName();
            modifier4[1] = item.getResumeEpisodeNumber();
            $this$Layout_u24lambda_u240$iv$iv2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getCd_anime_episode(Res.string.INSTANCE), (Object[])modifier4, (Composer)$composer3, (int)0);
            modifier4 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            ImagePlaceholderKt.AnimeImage((String)materialized$iv$iv2, (String)$this$Layout_u24lambda_u240$iv$iv2, modifier4, false, null, (Composer)$composer3, 3456, 16);
            Function0 function04 = new Color[2];
            materialized$iv$iv2 = function04;
            function04[0] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
            materialized$iv$iv2[1] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.3f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            BoxKt.Box((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])materialized$iv$iv2), (float)100.0f, (float)0.0f, (int)0, (int)12, null), null, (float)0.0f, (int)6, null), (Composer)$composer3, (int)6);
            Object object7 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)PaddingKt.padding-3ABfNKs((Modifier)$this$KeepWatchingCard_u24lambda_u245_u241.align((Modifier)Modifier.Companion, Alignment.Companion.getTopEnd()), (float)Dp.constructor-impl((float)6.0f)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            boolean bl2 = false;
            Object v18 = null;
            Object v19 = null;
            Object v20 = null;
            void $this$cache$iv2 = $composer3;
            it$iv = $this$cache$iv2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object7;
                showDeleteDialog$delegate = () -> KeepWatchingCardKt.KeepWatchingCard$lambda$5$1$0$0(showDeleteDialog$delegate);
                object7 = it$iv;
                bl2 = false;
                v18 = null;
                v19 = null;
                v20 = null;
                value$iv = showDeleteDialog$delegate;
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                mutableState2 = value$iv;
            } else {
                mutableState2 = value$iv;
            }
            materialized$iv$iv2 = (Function0)mutableState2;
            materialized$iv$iv2 = PaddingKt.padding-3ABfNKs((Modifier)ClickableKt.clickable-oSLSa3U$default((Modifier)object7, (boolean)bl2, v18, v19, v20, (Function0)materialized$iv$iv2, (int)15, null), (float)Dp.constructor-impl((float)4.0f));
            void $composer$iv5 = $composer3;
            function0 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)function0, (boolean)false);
            value$iv = modifier$iv;
            void $composer$iv$iv3 = $composer$iv5;
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
            Function0 function05 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var71_47 = $composer$iv = $composer$iv$iv$iv3;
            BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
            ImageVector imageVector = CloseKt.getClose((Icons.Filled)Icons.INSTANCE.getDefault());
            String string5 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_delete(Res.string.INSTANCE), (Composer)$composer2, (int)0);
            long l = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier5 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)string5, (Modifier)modifier5, (long)l, (Composer)$composer2, (int)3456, (int)0);
            $composer$iv$iv$iv3.endNode();
            $composer$iv$iv$iv2.endNode();
            measurePolicy$iv$iv = $composer4;
            boolean invalid$iv3 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)item);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv3 || it$iv == Composer.Companion.getEmpty()) {
                value$iv2 = () -> KeepWatchingCardKt.KeepWatchingCard$lambda$5$2$0(item);
                $this$cache$iv.updateRememberedValue(value$iv2);
                object = value$iv2;
            } else {
                object = it$iv;
            }
            Function0 function06 = object6 = (Function0)object;
            Modifier modifier6 = SizeKt.height-3ABfNKs((Modifier)PaddingKt.padding-qDBjuR0$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)0.0f, (float)Dp.constructor-impl((float)4.0f), (float)0.0f, (float)0.0f, (int)13, null), (float)Dp.constructor-impl((float)3.0f));
            long l2 = Color.Companion.getRed-0d7_KjU();
            long l3 = Color.Companion.getWhite-0d7_KjU();
            int n4 = StrokeCap.Companion.getButt-KaPHkGw();
            float f = Dp.constructor-impl((float)0.0f);
            $this$cache$iv = $composer4;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                float f2 = f;
                int n5 = n4;
                long l4 = l3;
                long l5 = l2;
                Modifier modifier7 = modifier6;
                Function0 function07 = function06;
                Function1 function1 = KeepWatchingCardKt::KeepWatchingCard$lambda$5$3$0;
                function06 = function07;
                modifier6 = modifier7;
                l2 = l5;
                l3 = l4;
                n4 = n5;
                f = f2;
                value$iv = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                mutableState = value$iv;
            } else {
                mutableState = textStyle;
            }
            object6 = (Function1)mutableState;
            ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U((Function0)function06, (Modifier)modifier6, (long)l2, (long)l3, (int)n4, (float)f, (Function1)object6, (Composer)$composer4, (int)1772976, (int)0);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)6.0f)), (Composer)$composer4, (int)6);
            object6 = item.getAnimeName();
            int n6 = TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8();
            long l6 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer4, 6).getOnBackground-0d7_KjU();
            textStyle = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer4, 6).getLabelLarge(), (long)0L, (long)titleSize, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
            Modifier modifier8 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null).then(titleModifiers.getTitle());
            TextKt.Text-Nvy7gAk((String)object6, (Modifier)modifier8, (long)l6, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)n6, (boolean)false, (int)1, (int)0, null, (TextStyle)textStyle, (Composer)$composer4, (int)0, (int)28032, (int)102392);
            object6 = item.getEpisodeLabel();
            TextStyle textStyle2 = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer4, 6).getLabelMedium(), (long)0L, (long)labelSize, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
            l6 = Color.Companion.getGray-0d7_KjU();
            TextKt.Text-Nvy7gAk((String)object6, null, (long)l6, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle2, (Composer)$composer4, (int)384, (int)0, (int)131066);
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
            KeepWatchingItem keepWatchingItem;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> KeepWatchingCardKt.KeepWatchingCard$lambda$6(keepWatchingItem, (Function1)var1_1, (Function1)var2_2, (Modifier)var3_3, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1722078944, startOffset=6308, endOffset=7776)
    public static final void DeleteConfirmDialog(String animeName, Function0<Unit> onConfirm, Function0<Unit> onDismiss, Composer $composer, int $changed) {
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
        Intrinsics.checkNotNullParameter(onConfirm, (String)"onConfirm");
        Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
        $composer = $composer.startRestartGroup(-1722078944);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)animeName) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onConfirm) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onDismiss) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1722078944, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.DeleteConfirmDialog (KeepWatchingCard.kt:179)");
            }
            Dialog_skikoKt.Dialog(onDismiss, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)56859703, (boolean)true, (arg_0, arg_1) -> KeepWatchingCardKt.DeleteConfirmDialog$lambda$0(animeName, onDismiss, onConfirm, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)(0x180 | 0xE & $dirty >> 6), (int)2);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> KeepWatchingCardKt.DeleteConfirmDialog$lambda$1(string2, (Function0)var1_1, (Function0)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final boolean KeepWatchingCard$lambda$1(MutableState<Boolean> $showDeleteDialog$delegate) {
        State state2 = (State)$showDeleteDialog$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void KeepWatchingCard$lambda$2(MutableState<Boolean> $showDeleteDialog$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit KeepWatchingCard$lambda$3$0(Function1 $onDelete, KeepWatchingItem $item, MutableState $showDeleteDialog$delegate) {
        void var2_2;
        void var1_1;
        $onDelete.invoke((Object)var1_1);
        KeepWatchingCardKt.KeepWatchingCard$lambda$2((MutableState<Boolean>)var2_2, false);
        return Unit.INSTANCE;
    }

    private static final Unit KeepWatchingCard$lambda$4$0(MutableState $showDeleteDialog$delegate) {
        KeepWatchingCardKt.KeepWatchingCard$lambda$2((MutableState<Boolean>)$showDeleteDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit KeepWatchingCard$lambda$5$0$0(Function1 $onClick, KeepWatchingItem $item) {
        void var1_1;
        $onClick.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    private static final Unit KeepWatchingCard$lambda$5$1$0$0(MutableState $showDeleteDialog$delegate) {
        KeepWatchingCardKt.KeepWatchingCard$lambda$2((MutableState<Boolean>)$showDeleteDialog$delegate, true);
        return Unit.INSTANCE;
    }

    private static final float KeepWatchingCard$lambda$5$2$0(KeepWatchingItem $item) {
        return RangesKt.coerceIn((float)$item.getProgressPercent(), (float)0.0f, (float)1.0f);
    }

    private static final Unit KeepWatchingCard$lambda$5$3$0(DrawScope $this$LinearProgressIndicator) {
        Intrinsics.checkNotNullParameter((Object)$this$LinearProgressIndicator, (String)"$this$LinearProgressIndicator");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit KeepWatchingCard$lambda$6(KeepWatchingItem $item, Function1 $onClick, Function1 $onDelete, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        block41: {
            Modifier modifier;
            int n;
            void var2_2;
            void var1_1;
            KeepWatchingItem keepWatchingItem;
            Composer composer;
            int n2;
            int n3;
            block40: {
                int n4;
                int n5;
                block39: {
                    block38: {
                        n3 = $$default;
                        n2 = RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1));
                        composer = $composer;
                        keepWatchingItem = $item;
                        Intrinsics.checkNotNullParameter((Object)keepWatchingItem, (String)"item");
                        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"onClick");
                        Intrinsics.checkNotNullParameter((Object)var2_2, (String)"onDelete");
                        composer = composer.startRestartGroup(702354774);
                        n = n2;
                        if ((n2 & 6) == 0) {
                            n |= ((n2 & 8) == 0 ? composer.changed((Object)keepWatchingItem) : composer.changedInstance((Object)keepWatchingItem)) ? 4 : 2;
                        }
                        if ((n2 & 0x30) == 0) {
                            n |= composer.changedInstance((Object)var1_1) ? 32 : 16;
                        }
                        if ((n2 & 0x180) == 0) {
                            n |= composer.changedInstance((Object)var2_2) ? 256 : 128;
                        }
                        if ((n3 & 8) == 0) break block38;
                        n5 = n;
                        n4 = 3072;
                        break block39;
                    }
                    if ((n2 & 0xC00) != 0) break block40;
                    n5 = n;
                    n4 = composer.changed((Object)modifier) ? 2048 : 1024;
                }
                n = n5 | n4;
            }
            if (composer.shouldExecute((n & 0x493) != 1170, n & 1)) {
                Object object;
                Object object2;
                Composer composer2;
                Object object3;
                Function0 function0;
                Object object4;
                MutableState mutableState;
                Object object5;
                if ((n3 & 8) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)702354774, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.KeepWatchingCard (KeepWatchingCard.kt:61)");
                }
                long l = Dimens.INSTANCE.itemTitleSize-5XXgJZs(composer, 6);
                long l2 = Dimens.INSTANCE.itemLabelSize-5XXgJZs(composer, 6);
                CardTitleModifiers cardTitleModifiers = CardTitleMarqueeKt.rememberCardTitleModifiers(composer, 0);
                Composer composer3 = composer;
                Object object6 = composer3.rememberedValue();
                if (object6 == Composer.Companion.getEmpty()) {
                    MutableState mutableState2 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                    composer3.updateRememberedValue((Object)mutableState2);
                    object5 = mutableState2;
                } else {
                    object5 = object6;
                }
                MutableState mutableState3 = mutableState = (MutableState)object5;
                MutableState mutableState4 = mutableState;
                State state2 = (State)mutableState;
                if (((Boolean)state2.getValue()).booleanValue()) {
                    Object object7;
                    Object object8;
                    String string2;
                    composer.startReplaceGroup(-1229186257);
                    String string3 = keepWatchingItem.getAnimeName();
                    composer3 = composer;
                    boolean bl = (n & 0x380) == 256 | ((n & 0xE) == 4 || (n & 8) != 0 && composer.changedInstance((Object)keepWatchingItem));
                    object6 = composer3.rememberedValue();
                    if (bl || object6 == Composer.Companion.getEmpty()) {
                        string3 = string2 = string3;
                        mutableState = () -> KeepWatchingCardKt.KeepWatchingCard$lambda$3$0((Function1)var2_2, keepWatchingItem, mutableState3);
                        composer3.updateRememberedValue((Object)mutableState);
                        object8 = mutableState;
                    } else {
                        object8 = object6;
                    }
                    mutableState = (Function0)object8;
                    Function0 function02 = mutableState;
                    composer3 = composer;
                    object6 = composer3.rememberedValue();
                    if (object6 == Composer.Companion.getEmpty()) {
                        Function0 function03 = function02;
                        string2 = string3;
                        Function0 function04 = () -> KeepWatchingCardKt.KeepWatchingCard$lambda$4$0(mutableState3);
                        string3 = string2;
                        function02 = function03;
                        mutableState = function04;
                        composer3.updateRememberedValue((Object)mutableState);
                        object7 = mutableState;
                    } else {
                        object7 = object6;
                    }
                    mutableState = (Function0)object7;
                    KeepWatchingCardKt.DeleteConfirmDialog(string3, (Function0<Unit>)function02, (Function0<Unit>)mutableState, composer, 384);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-1228943124);
                    composer.endReplaceGroup();
                }
                mutableState = modifier;
                Composer composer4 = composer;
                int n6 = 0xE & n >> 9;
                composer3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontal = Alignment.Companion.getStart();
                horizontal = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)composer3, (Alignment.Horizontal)horizontal, (Composer)composer4, (int)(0xE & n6 >> 3 | 0x70 & n6 >> 3));
                composer3 = horizontal;
                horizontal = composer4;
                int n7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)horizontal, (int)0));
                Object object9 = horizontal.getCurrentCompositionLocalMap();
                mutableState = ComposedModifierKt.materializeModifier((Composer)horizontal, (Modifier)mutableState);
                Object object10 = ComposeUiNode.Companion.getConstructor();
                if (!(horizontal.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                horizontal.startReusableNode();
                if (horizontal.getInserting()) {
                    horizontal.createNode(object10);
                } else {
                    horizontal.useNode();
                }
                object10 = Updater.constructor-impl((Composer)horizontal);
                Updater.set-impl((Composer)object10, (Object)composer3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)object10, (Object)object9, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)object10, (Object)n7, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)object10, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)object10, (Object)mutableState, (Function2)ComposeUiNode.Companion.getSetModifier());
                mutableState = horizontal;
                ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                Modifier modifier2 = AspectRatioKt.aspectRatio$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dimens.INSTANCE.getCornerRadiusMedium-D9Ej5fM()))), (float)1.6f, (boolean)false, (int)2, null).then(cardTitleModifiers.getCard());
                boolean bl = false;
                Object v9 = null;
                Object v10 = null;
                Object v11 = null;
                composer3 = mutableState;
                n7 = ((n & 0x70) == 32 ? 1 : 0) | ((n & 0xE) == 4 || (n & 8) != 0 && composer.changedInstance((Object)keepWatchingItem) ? 1 : 0);
                object9 = composer3.rememberedValue();
                if (n7 != 0 || object9 == Composer.Companion.getEmpty()) {
                    Modifier modifier3 = modifier2;
                    object9 = () -> KeepWatchingCardKt.KeepWatchingCard$lambda$5$0$0((Function1)var1_1, keepWatchingItem);
                    modifier2 = modifier3;
                    bl = false;
                    v9 = null;
                    v10 = null;
                    v11 = null;
                    object10 = object9;
                    composer3.updateRememberedValue(object10);
                    object4 = object10;
                } else {
                    object4 = object9;
                }
                object10 = (Function0)object4;
                object10 = ClickableKt.clickable-oSLSa3U$default((Modifier)modifier2, (boolean)bl, v9, v10, v11, (Function0)object10, (int)15, null);
                MutableState mutableState5 = mutableState;
                composer3 = Alignment.Companion.getTopStart();
                object9 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)composer3, (boolean)false);
                composer3 = object9;
                int n8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)mutableState5, (int)0));
                Modifier modifier4 = mutableState5.getCurrentCompositionLocalMap();
                object10 = ComposedModifierKt.materializeModifier((Composer)mutableState5, (Modifier)object10);
                Object object11 = ComposeUiNode.Companion.getConstructor();
                if (!(mutableState5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                mutableState5.startReusableNode();
                if (mutableState5.getInserting()) {
                    mutableState5.createNode(object11);
                } else {
                    mutableState5.useNode();
                }
                object11 = Updater.constructor-impl((Composer)mutableState5);
                Updater.set-impl((Composer)object11, (Object)composer3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)object11, (Object)modifier4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)object11, (Object)n8, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)object11, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)object11, (Object)object10, (Function2)ComposeUiNode.Companion.getSetModifier());
                composer3 = mutableState5;
                Object object12 = (BoxScope)BoxScopeInstance.INSTANCE;
                String string4 = keepWatchingItem.getAnimeBanner();
                if (string4 == null) {
                    string4 = keepWatchingItem.getAnimePoster();
                }
                object10 = string4;
                Modifier modifier5 = new Object[2];
                modifier4 = modifier5;
                modifier5[0] = keepWatchingItem.getAnimeName();
                modifier4[1] = keepWatchingItem.getResumeEpisodeNumber();
                object11 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getCd_anime_episode(Res.string.INSTANCE), (Object[])modifier4, (Composer)composer3, (int)0);
                modifier4 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                ImagePlaceholderKt.AnimeImage((String)object10, (String)object11, modifier4, false, null, composer3, 3456, 16);
                Function0 function05 = new Color[2];
                object10 = function05;
                function05[0] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
                object10[1] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.3f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
                BoxKt.Box((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])object10), (float)100.0f, (float)0.0f, (int)0, (int)12, null), null, (float)0.0f, (int)6, null), (Composer)composer3, (int)6);
                Modifier modifier6 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)PaddingKt.padding-3ABfNKs((Modifier)object12.align((Modifier)Modifier.Companion, Alignment.Companion.getTopEnd()), (float)Dp.constructor-impl((float)6.0f)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
                boolean bl2 = false;
                Object v18 = null;
                Object v19 = null;
                Object v20 = null;
                object11 = composer3;
                Object object13 = object11.rememberedValue();
                if (object13 == Composer.Companion.getEmpty()) {
                    Modifier modifier7 = modifier6;
                    Function0 function06 = () -> KeepWatchingCardKt.KeepWatchingCard$lambda$5$1$0$0(mutableState3);
                    modifier6 = modifier7;
                    bl2 = false;
                    v18 = null;
                    v19 = null;
                    v20 = null;
                    function0 = function06;
                    object11.updateRememberedValue((Object)function0);
                    object3 = function0;
                } else {
                    object3 = object13;
                }
                object10 = (Function0)object3;
                object10 = PaddingKt.padding-3ABfNKs((Modifier)ClickableKt.clickable-oSLSa3U$default((Modifier)modifier6, (boolean)bl2, v18, v19, v20, (Function0)object10, (int)15, null), (float)Dp.constructor-impl((float)4.0f));
                Composer composer5 = composer3;
                object11 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)object11, (boolean)false);
                function0 = object10;
                MeasurePolicy measurePolicy2 = measurePolicy;
                Composer composer6 = composer5;
                int n9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)composer6, (int)0));
                CompositionLocalMap compositionLocalMap = composer6.getCurrentCompositionLocalMap();
                Modifier modifier8 = ComposedModifierKt.materializeModifier((Composer)composer6, (Modifier)function0);
                Function0 function07 = ComposeUiNode.Companion.getConstructor();
                Composer composer7 = composer6;
                if (!(composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer7.startReusableNode();
                if (composer7.getInserting()) {
                    composer7.createNode(function07);
                } else {
                    composer7.useNode();
                }
                Composer composer8 = Updater.constructor-impl((Composer)composer7);
                Updater.set-impl((Composer)composer8, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)composer8, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)composer8, (Object)n9, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)composer8, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)composer8, (Object)modifier8, (Function2)ComposeUiNode.Companion.getSetModifier());
                Composer composer9 = composer2 = composer7;
                BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
                ImageVector imageVector = CloseKt.getClose((Icons.Filled)Icons.INSTANCE.getDefault());
                String string5 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_delete(Res.string.INSTANCE), (Composer)composer9, (int)0);
                long l3 = Color.Companion.getWhite-0d7_KjU();
                Modifier modifier9 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
                IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)string5, (Modifier)modifier9, (long)l3, (Composer)composer9, (int)3456, (int)0);
                composer7.endNode();
                mutableState5.endNode();
                composer3 = mutableState;
                boolean bl3 = (n & 0xE) == 4 || (n & 8) != 0 && composer.changedInstance((Object)keepWatchingItem);
                object12 = composer3.rememberedValue();
                if (bl3 || object12 == Composer.Companion.getEmpty()) {
                    object10 = () -> KeepWatchingCardKt.KeepWatchingCard$lambda$5$2$0(keepWatchingItem);
                    composer3.updateRememberedValue(object10);
                    object2 = object10;
                } else {
                    object2 = object12;
                }
                Function0 function08 = object10 = (Function0)object2;
                Modifier modifier10 = SizeKt.height-3ABfNKs((Modifier)PaddingKt.padding-qDBjuR0$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)0.0f, (float)Dp.constructor-impl((float)4.0f), (float)0.0f, (float)0.0f, (int)13, null), (float)Dp.constructor-impl((float)3.0f));
                long l4 = Color.Companion.getRed-0d7_KjU();
                long l5 = Color.Companion.getWhite-0d7_KjU();
                int n10 = StrokeCap.Companion.getButt-KaPHkGw();
                float f = Dp.constructor-impl((float)0.0f);
                composer3 = mutableState;
                object12 = composer3.rememberedValue();
                if (object12 == Composer.Companion.getEmpty()) {
                    float f2 = f;
                    int n11 = n10;
                    long l6 = l5;
                    long l7 = l4;
                    Modifier modifier11 = modifier10;
                    Function0 function09 = function08;
                    Function1 function1 = KeepWatchingCardKt::KeepWatchingCard$lambda$5$3$0;
                    function08 = function09;
                    modifier10 = modifier11;
                    l4 = l7;
                    l5 = l6;
                    n10 = n11;
                    f = f2;
                    object12 = function1;
                    composer3.updateRememberedValue(object12);
                    object = object12;
                } else {
                    object = object12;
                }
                object10 = (Function1)object;
                ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U((Function0)function08, (Modifier)modifier10, (long)l4, (long)l5, (int)n10, (float)f, (Function1)object10, (Composer)mutableState, (int)1772976, (int)0);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)6.0f)), (Composer)mutableState, (int)6);
                object10 = keepWatchingItem.getAnimeName();
                int n12 = TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8();
                long l8 = MaterialTheme.INSTANCE.getColorScheme((Composer)mutableState, 6).getOnBackground-0d7_KjU();
                object12 = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)mutableState, 6).getLabelLarge(), (long)0L, (long)l, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
                Modifier modifier12 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null).then(cardTitleModifiers.getTitle());
                TextKt.Text-Nvy7gAk((String)object10, (Modifier)modifier12, (long)l8, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)n12, (boolean)false, (int)1, (int)0, null, (TextStyle)object12, (Composer)mutableState, (int)0, (int)28032, (int)102392);
                object10 = keepWatchingItem.getEpisodeLabel();
                TextStyle textStyle = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)mutableState, 6).getLabelMedium(), (long)0L, (long)l2, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
                l8 = Color.Companion.getGray-0d7_KjU();
                TextKt.Text-Nvy7gAk((String)object10, null, (long)l8, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)mutableState, (int)384, (int)0, (int)131066);
                horizontal.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block41;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> KeepWatchingCardKt.KeepWatchingCard$lambda$6(keepWatchingItem, (Function1)var1_1, (Function1)var2_2, modifier, n2, n3, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1775073106, startOffset=6687, endOffset=7768)
    private static final Unit DeleteConfirmDialog$lambda$0$0(String $animeName, Function0 $onDismiss, Function0 $onConfirm, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            String string2;
            void var2_2;
            String $composer2;
            void var1_1;
            void measurePolicy$iv$iv;
            String modifier$iv$iv;
            void horizontalArrangement$iv;
            void measurePolicy$iv$iv2;
            void factory$iv$iv$iv;
            void modifier$iv$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1775073106, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.DeleteConfirmDialog.<anonymous>.<anonymous> (KeepWatchingCard.kt:187)");
            }
            Modifier $changed2 = PaddingKt.padding-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
            Composer $composer$iv = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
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
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)"Eliminar de Seguir Viendo", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), (Composer)$composer, (int)6, (int)0, (int)131070);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)12.0f)), (Composer)$composer, (int)6);
            TextKt.Text-Nvy7gAk((String)("\u00bfDeseas eliminar \"" + $animeName + "\" de tu lista?"), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), (Composer)$composer, (int)0, (int)0, (int)131070);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f)), (Composer)$composer, (int)6);
            $animeName = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            materialized$iv$iv = Arrangement.INSTANCE.getEnd();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv2, (int)6);
            Composer $composer$iv$iv2 = $composer$iv2;
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv = $composer$iv$iv2.getCurrentCompositionLocalMap();
            String materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            String $composer$iv3 = $composer$iv$iv$iv2;
            RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
            ButtonKt.TextButton((Function0)var1_1, null, (boolean)false, null, null, null, null, null, null, ComposableSingletons$KeepWatchingCardKt.INSTANCE.getLambda$-1722289189$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)0x30000000, (int)510);
            ButtonKt.TextButton((Function0)var2_2, null, (boolean)false, null, null, null, null, null, null, ComposableSingletons$KeepWatchingCardKt.INSTANCE.getLambda$379458564$KawaiiAnimesKMP_composeApp(), (Composer)string2, (int)0x30000000, (int)510);
            var3_3.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var3_3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=56859703, startOffset=6455, endOffset=7774)
    private static final Unit DeleteConfirmDialog$lambda$0(String $animeName, Function0 $onDismiss, Function0 $onConfirm, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var2_2;
            void var1_1;
            String string2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)56859703, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.DeleteConfirmDialog.<anonymous> (KeepWatchingCard.kt:181)");
            }
            SurfaceKt.Surface-T9BRK9s(null, (Shape)((Shape)MaterialTheme.INSTANCE.getShapes($composer, 6).getMedium()), (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurface-0d7_KjU(), (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurface-0d7_KjU(), (float)Dp.constructor-impl((float)8.0f), (float)0.0f, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1775073106, (boolean)true, (arg_0, arg_1) -> KeepWatchingCardKt.DeleteConfirmDialog$lambda$0$0(string2, (Function0)var1_1, (Function0)var2_2, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)0xC06000, (int)97);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var3_3;
            var3_3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DeleteConfirmDialog$lambda$1(String $animeName, Function0 $onConfirm, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        KeepWatchingCardKt.DeleteConfirmDialog($animeName, (Function0<Unit>)var1_1, (Function0<Unit>)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }
}

