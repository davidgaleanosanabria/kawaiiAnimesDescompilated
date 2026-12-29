package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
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
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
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
import androidx.compose.runtime.SnapshotMutationPolicy;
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
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.Dialog_skikoKt;
import com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: KeepWatchingCard.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/KeepWatchingCardKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\u001aY\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\t\u001aC\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0001b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u0014¨\u0006\u0015²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u008e\u0002"}, d2 = {"KeepWatchingCard", "", "item", "Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;", "onClick", "Lkotlin/Function1;", "onDelete", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "DeleteConfirmDialog", "animeName", "", "onConfirm", "Lkotlin/Function0;", "onDismiss", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "showDeleteDialog", ""})
@SourceDebugExtension({"SMAP\nKeepWatchingCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeepWatchingCard.kt\ncom/darkdeveloper/kawaiianimes/ui/components/KeepWatchingCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,217:1\n1047#2,6:218\n1047#2,6:224\n1047#2,6:230\n1047#2,6:268\n1047#2,6:307\n1047#2,6:355\n1047#2,6:364\n87#3:236\n84#3,9:237\n94#3:374\n87#3:379\n84#3,9:380\n94#3:451\n81#4,6:246\n88#4,6:261\n81#4,6:284\n88#4,6:299\n81#4,6:324\n88#4,6:339\n96#4:349\n96#4:353\n96#4:373\n81#4,6:389\n88#4,6:404\n81#4,6:422\n88#4,6:437\n96#4:446\n96#4:450\n402#5,9:252\n411#5:267\n402#5,9:290\n411#5:305\n402#5,9:330\n411#5:345\n412#5,2:347\n412#5,2:351\n412#5,2:371\n402#5,9:395\n411#5:410\n402#5,9:428\n411#5,3:443\n412#5,2:448\n70#6:274\n67#6,9:275\n70#6:314\n67#6,9:315\n77#6:350\n77#6:354\n142#7:306\n142#7:313\n142#7:346\n142#7:361\n142#7:362\n142#7:363\n142#7:370\n142#7:378\n142#7:411\n142#7:412\n142#7:452\n85#8:375\n117#8,2:376\n99#9:413\n97#9,8:414\n106#9:447\n*S KotlinDebug\n*F\n+ 1 KeepWatchingCard.kt\ncom/darkdeveloper/kawaiianimes/ui/components/KeepWatchingCardKt\n*L\n67#1:218,6\n72#1:224,6\n76#1:230,6\n87#1:268,6\n123#1:307,6\n137#1:355,6\n146#1:364,6\n80#1:236\n80#1:237,9\n80#1:374\n188#1:379\n188#1:380,9\n188#1:451\n80#1:246,6\n80#1:261,6\n81#1:284,6\n81#1:299,6\n117#1:324,6\n117#1:339,6\n117#1:349\n81#1:353\n80#1:373\n188#1:389,6\n188#1:404,6\n199#1:422,6\n199#1:437,6\n199#1:446\n188#1:450\n80#1:252,9\n80#1:267\n81#1:290,9\n81#1:305\n117#1:330,9\n117#1:345\n117#1:347,2\n81#1:351,2\n80#1:371,2\n188#1:395,9\n188#1:410\n199#1:428,9\n199#1:443,3\n188#1:448,2\n81#1:274\n81#1:275,9\n117#1:314\n117#1:315,9\n117#1:350\n81#1:354\n120#1:306\n124#1:313\n130#1:346\n140#1:361\n141#1:362\n145#1:363\n150#1:370\n188#1:378\n193#1:411\n198#1:412\n186#1:452\n67#1:375\n67#1:376,2\n199#1:413\n199#1:414,8\n199#1:447\n*E\n"})
public final class KeepWatchingCardKt {
    private static final Unit DeleteConfirmDialog$lambda$1(String $animeName, Function0 $onConfirm, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        DeleteConfirmDialog($animeName, $onConfirm, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:102:0x03da  */
    /* JADX WARN: Code duplicated, block: B:106:0x0460  */
    /* JADX WARN: Code duplicated, block: B:109:0x0474  */
    /* JADX WARN: Code duplicated, block: B:110:0x0480  */
    /* JADX WARN: Code duplicated, block: B:113:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:116:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:117:0x060b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0676  */
    /* JADX WARN: Code duplicated, block: B:123:0x068a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0696  */
    /* JADX WARN: Code duplicated, block: B:131:0x0764  */
    /* JADX WARN: Code duplicated, block: B:137:0x0784  */
    /* JADX WARN: Code duplicated, block: B:141:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:142:0x0821  */
    /* JADX WARN: Code duplicated, block: B:146:0x0937  */
    /* JADX WARN: Code duplicated, block: B:149:0x0949  */
    /* JADX WARN: Code duplicated, block: B:152:0x095d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:50:0x0138  */
    /* JADX WARN: Code duplicated, block: B:51:0x0151  */
    /* JADX WARN: Code duplicated, block: B:54:0x0173  */
    /* JADX WARN: Code duplicated, block: B:56:0x0190  */
    /* JADX WARN: Code duplicated, block: B:57:0x0194  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:74:0x020e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0231  */
    /* JADX WARN: Code duplicated, block: B:77:0x024b  */
    /* JADX WARN: Code duplicated, block: B:80:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:83:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:87:0x0394  */
    /* JADX WARN: Code duplicated, block: B:88:0x0398  */
    /* JADX WARN: Code duplicated, block: B:95:0x03b5  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 702354774, startOffset = 2381, endOffset = 6209)
    @Composable
    private static void KeepWatchingCard(KeepWatchingItem item, Function1<? super KeepWatchingItem, Unit> function1, Function1<? super KeepWatchingItem, Unit> function2, Modifier modifier, Composer $composer, int $changed, int i) throws NoWhenBranchMatchedException {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        State state;
        Function0 factory$iv$iv$iv;
        Modifier modifierThen;
        boolean z2;
        String str;
        Role role;
        MutableInteractionSource mutableInteractionSource;
        boolean z3;
        boolean z4;
        boolean invalid$iv;
        Object obj2;
        Function0 factory$iv$iv$iv2;
        String animeBanner;
        Modifier modifier2;
        boolean z5;
        String str2;
        Role role2;
        MutableInteractionSource mutableInteractionSource2;
        Object objRememberedValue;
        Object obj3;
        Function0 factory$iv$iv$iv3;
        boolean z6;
        boolean invalid$iv2;
        Object obj4;
        Function0 function0;
        Modifier modifier3;
        long j;
        long j2;
        int i4;
        float f;
        Object objRememberedValue2;
        Object obj5;
        String animeName;
        boolean z7;
        boolean z8;
        boolean invalid$iv3;
        Object obj6;
        Function0 function3;
        Object it$iv2;
        Object obj7;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(function1, "onClick");
        Intrinsics.checkNotNullParameter(function2, "onDelete");
        Composer $composer2 = $composer.startRestartGroup(702354774);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(item) : $composer2.changedInstance(item) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 2048 : 1024;
            }
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(702354774, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.KeepWatchingCard (KeepWatchingCard.kt:61)");
                }
                long titleSize = Dimens.INSTANCE.m1857itemTitleSize5XXgJZs($composer2, 6);
                long labelSize = Dimens.INSTANCE.m1858itemLabelSize5XXgJZs($composer2, 6);
                CardTitleModifiers titleModifiers = CardTitleMarqueeKt.rememberCardTitleModifiers($composer2, 0);
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                state = (MutableState) obj;
                if (((Boolean) state.getValue()).booleanValue()) {
                    $composer2.startReplaceGroup(-1229186257);
                    animeName = item.getAnimeName();
                    if (($dirty & 896) == 256) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(item))) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    invalid$iv3 = z7 | z8;
                    Object it$iv3 = $composer2.rememberedValue();
                    if (!invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = () -> {
                            return KeepWatchingCard$lambda$3$0(r0, r1, r2);
                        };
                        animeName = animeName;
                        $composer2.updateRememberedValue(value$iv2);
                        obj6 = value$iv2;
                    } else {
                        obj6 = it$iv3;
                    }
                    function3 = (Function0) obj6;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        String str3 = animeName;
                        Object value$iv3 = () -> {
                            return KeepWatchingCard$lambda$4$0(r0);
                        };
                        animeName = str3;
                        function3 = function3;
                        $composer2.updateRememberedValue(value$iv3);
                        obj7 = value$iv3;
                    } else {
                        obj7 = it$iv2;
                    }
                    DeleteConfirmDialog(animeName, function3, (Function0) obj7, $composer2, 384);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1228943124);
                    $composer2.endReplaceGroup();
                }
                Modifier modifier$iv = modifier;
                int $changed$iv = 14 & ($dirty >> 9);
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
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
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Dimens dimens = Dimens.INSTANCE;
                modifierThen = AspectRatioKt.aspectRatio$default(ClipKt.clip(modifierFillMaxWidth$default, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dimens.m1839getCornerRadiusMediumD9Ej5fM())), 1.6f, false, 2, (Object) null).then(titleModifiers.getCard());
                z2 = false;
                str = null;
                role = null;
                mutableInteractionSource = null;
                if (($dirty & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(item))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv = z3 | z4;
                Object it$iv4 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                    Object it$iv5 = () -> {
                        return KeepWatchingCard$lambda$5$0$0(r0, r1);
                    };
                    modifierThen = modifierThen;
                    z2 = false;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer2.updateRememberedValue(it$iv5);
                    obj2 = it$iv5;
                } else {
                    obj2 = it$iv4;
                }
                Modifier modifier$iv2 = ClickableKt.clickable-oSLSa3U$default(modifierThen, z2, str, role, mutableInteractionSource, (Function0) obj2, 15, (Object) null);
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                BoxScope $this$KeepWatchingCard_u24lambda_u245_u241 = BoxScopeInstance.INSTANCE;
                animeBanner = item.getAnimeBanner();
                if (animeBanner == null) {
                    animeBanner = item.getAnimePoster();
                }
                ImagePlaceholderKt.AnimeImage(animeBanner, StringResourcesKt.stringResource(String0_commonMainKt.getCd_anime_episode(Res.string.INSTANCE), new Object[]{item.getAnimeName(), Integer.valueOf(item.getResumeEpisodeNumber())}, $composer2, 0), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), false, null, $composer2, 3456, 16);
                BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null))}), 100.0f, 0.0f, 0, 12, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
                modifier2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-3ABfNKs($this$KeepWatchingCard_u24lambda_u245_u241.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(6.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                z5 = false;
                str2 = null;
                role2 = null;
                mutableInteractionSource2 = null;
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv4 = () -> {
                        return KeepWatchingCard$lambda$5$1$0$0(r0);
                    };
                    modifier2 = modifier2;
                    z5 = false;
                    str2 = null;
                    role2 = null;
                    mutableInteractionSource2 = null;
                    $composer2.updateRememberedValue(value$iv4);
                    obj3 = value$iv4;
                } else {
                    obj3 = objRememberedValue;
                }
                Modifier modifier$iv3 = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-oSLSa3U$default(modifier2, z5, str2, role2, mutableInteractionSource2, (Function0) obj3, 15, (Object) null), Dp.constructor-impl(4.0f));
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_delete(Res.string.INSTANCE), $composer2, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3456, 0);
                $composer2.endNode();
                $composer2.endNode();
                if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(item))) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                invalid$iv2 = z6;
                Object it$iv6 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = () -> {
                        return KeepWatchingCard$lambda$5$2$0(r0);
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    obj4 = value$iv5;
                } else {
                    obj4 = it$iv6;
                }
                function0 = (Function0) obj4;
                modifier3 = SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(4.0f), 0.0f, 0.0f, 13, (Object) null), Dp.constructor-impl(3.0f));
                j = Color.Companion.getRed-0d7_KjU();
                j2 = Color.Companion.getWhite-0d7_KjU();
                i4 = StrokeCap.Companion.getButt-KaPHkGw();
                f = Dp.constructor-impl(0.0f);
                objRememberedValue2 = $composer2.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = KeepWatchingCardKt::KeepWatchingCard$lambda$5$3$0;
                    function0 = function0;
                    modifier3 = modifier3;
                    j = j;
                    j2 = j2;
                    i4 = i4;
                    f = f;
                    $composer2.updateRememberedValue(value$iv6);
                    obj5 = value$iv6;
                } else {
                    obj5 = objRememberedValue2;
                }
                ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U(function0, modifier3, j, j2, i4, f, (Function1) obj5, $composer2, 1772976, 0);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk(item.getAnimeName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null).then(titleModifiers.getTitle()), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge(), 0L, titleSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 28032, 102392);
                TextKt.Text-Nvy7gAk(item.getEpisodeLabel(), (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelMedium(), 0L, labelSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 384, 0, 131066);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return KeepWatchingCard$lambda$6(r1, r2, r3, r4, r5, r6, v6, v7);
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
            if ((i & 8) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(702354774, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.KeepWatchingCard (KeepWatchingCard.kt:61)");
            }
            long titleSize2 = Dimens.INSTANCE.m1857itemTitleSize5XXgJZs($composer2, 6);
            long labelSize2 = Dimens.INSTANCE.m1858itemLabelSize5XXgJZs($composer2, 6);
            CardTitleModifiers titleModifiers2 = CardTitleMarqueeKt.rememberCardTitleModifiers($composer2, 0);
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv7);
                obj = value$iv7;
            } else {
                obj = it$iv;
            }
            state = (MutableState) obj;
            if (((Boolean) state.getValue()).booleanValue()) {
                $composer2.startReplaceGroup(-1229186257);
                animeName = item.getAnimeName();
                if (($dirty & 896) == 256) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (($dirty & 14) != 4) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                invalid$iv3 = z7 | z8;
                Object it$iv7 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv8 = () -> {
                        return KeepWatchingCard$lambda$3$0(r0, r1, r2);
                    };
                    animeName = animeName;
                    $composer2.updateRememberedValue(value$iv8);
                    obj6 = value$iv8;
                } else {
                    Object value$iv9 = () -> {
                        return KeepWatchingCard$lambda$3$0(r0, r1, r2);
                    };
                    animeName = animeName;
                    $composer2.updateRememberedValue(value$iv9);
                    obj6 = value$iv9;
                }
                function3 = (Function0) obj6;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    String str4 = animeName;
                    Object value$iv10 = () -> {
                        return KeepWatchingCard$lambda$4$0(r0);
                    };
                    animeName = str4;
                    function3 = function3;
                    $composer2.updateRememberedValue(value$iv10);
                    obj7 = value$iv10;
                } else {
                    obj7 = it$iv2;
                }
                DeleteConfirmDialog(animeName, function3, (Function0) obj7, $composer2, 384);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1228943124);
                $composer2.endReplaceGroup();
            }
            Modifier modifier$iv4 = modifier;
            int $changed$iv2 = 14 & ($dirty >> 9);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, (14 & ($changed$iv2 >> 3)) | (112 & ($changed$iv2 >> 3)));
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
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Dimens dimens2 = Dimens.INSTANCE;
            modifierThen = AspectRatioKt.aspectRatio$default(ClipKt.clip(modifierFillMaxWidth$default2, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dimens.m1839getCornerRadiusMediumD9Ej5fM())), 1.6f, false, 2, (Object) null).then(titleModifiers2.getCard());
            z2 = false;
            str = null;
            role = null;
            mutableInteractionSource = null;
            if (($dirty & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (($dirty & 14) != 4) {
                z4 = true;
            } else {
                z4 = true;
            }
            invalid$iv = z3 | z4;
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object it$iv9 = () -> {
                    return KeepWatchingCard$lambda$5$0$0(r0, r1);
                };
                modifierThen = modifierThen;
                z2 = false;
                str = null;
                role = null;
                mutableInteractionSource = null;
                $composer2.updateRememberedValue(it$iv9);
                obj2 = it$iv9;
            } else {
                Object it$iv10 = () -> {
                    return KeepWatchingCard$lambda$5$0$0(r0, r1);
                };
                modifierThen = modifierThen;
                z2 = false;
                str = null;
                role = null;
                mutableInteractionSource = null;
                $composer2.updateRememberedValue(it$iv10);
                obj2 = it$iv10;
            }
            Modifier modifier$iv5 = ClickableKt.clickable-oSLSa3U$default(modifierThen, z2, str, role, mutableInteractionSource, (Function0) obj2, 15, (Object) null);
            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope $this$KeepWatchingCard_u24lambda_u245_u242 = BoxScopeInstance.INSTANCE;
            animeBanner = item.getAnimeBanner();
            if (animeBanner == null) {
                animeBanner = item.getAnimePoster();
            }
            ImagePlaceholderKt.AnimeImage(animeBanner, StringResourcesKt.stringResource(String0_commonMainKt.getCd_anime_episode(Res.string.INSTANCE), new Object[]{item.getAnimeName(), Integer.valueOf(item.getResumeEpisodeNumber())}, $composer2, 0), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), false, null, $composer2, 3456, 16);
            BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null))}), 100.0f, 0.0f, 0, 12, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
            modifier2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-3ABfNKs($this$KeepWatchingCard_u24lambda_u245_u242.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(6.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            z5 = false;
            str2 = null;
            role2 = null;
            mutableInteractionSource2 = null;
            objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv11 = () -> {
                    return KeepWatchingCard$lambda$5$1$0$0(r0);
                };
                modifier2 = modifier2;
                z5 = false;
                str2 = null;
                role2 = null;
                mutableInteractionSource2 = null;
                $composer2.updateRememberedValue(value$iv11);
                obj3 = value$iv11;
            } else {
                obj3 = objRememberedValue;
            }
            Modifier modifier$iv6 = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-oSLSa3U$default(modifier2, z5, str2, role2, mutableInteractionSource2, (Function0) obj3, 15, (Object) null), Dp.constructor-impl(4.0f));
            MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_delete(Res.string.INSTANCE), $composer2, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3456, 0);
            $composer2.endNode();
            $composer2.endNode();
            if (($dirty & 14) != 4) {
                z6 = true;
            } else {
                z6 = true;
            }
            invalid$iv2 = z6;
            Object it$iv11 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Object value$iv12 = () -> {
                    return KeepWatchingCard$lambda$5$2$0(r0);
                };
                $composer2.updateRememberedValue(value$iv12);
                obj4 = value$iv12;
            } else {
                Object value$iv13 = () -> {
                    return KeepWatchingCard$lambda$5$2$0(r0);
                };
                $composer2.updateRememberedValue(value$iv13);
                obj4 = value$iv13;
            }
            function0 = (Function0) obj4;
            modifier3 = SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(4.0f), 0.0f, 0.0f, 13, (Object) null), Dp.constructor-impl(3.0f));
            j = Color.Companion.getRed-0d7_KjU();
            j2 = Color.Companion.getWhite-0d7_KjU();
            i4 = StrokeCap.Companion.getButt-KaPHkGw();
            f = Dp.constructor-impl(0.0f);
            objRememberedValue2 = $composer2.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                Object value$iv14 = KeepWatchingCardKt::KeepWatchingCard$lambda$5$3$0;
                function0 = function0;
                modifier3 = modifier3;
                j = j;
                j2 = j2;
                i4 = i4;
                f = f;
                $composer2.updateRememberedValue(value$iv14);
                obj5 = value$iv14;
            } else {
                obj5 = objRememberedValue2;
            }
            ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U(function0, modifier3, j, j2, i4, f, (Function1) obj5, $composer2, 1772976, 0);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk(item.getAnimeName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null).then(titleModifiers2.getTitle()), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge(), 0L, titleSize2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 28032, 102392);
            TextKt.Text-Nvy7gAk(item.getEpisodeLabel(), (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelMedium(), 0L, labelSize2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 384, 0, 131066);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return KeepWatchingCard$lambda$6(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    private static final void KeepWatchingCard$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final Unit KeepWatchingCard$lambda$3$0(Function1 $onDelete, KeepWatchingItem $item, MutableState $showDeleteDialog$delegate) {
        $onDelete.invoke($item);
        KeepWatchingCard$lambda$2($showDeleteDialog$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit KeepWatchingCard$lambda$4$0(MutableState $showDeleteDialog$delegate) {
        KeepWatchingCard$lambda$2($showDeleteDialog$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit KeepWatchingCard$lambda$5$0$0(Function1 $onClick, KeepWatchingItem $item) {
        $onClick.invoke($item);
        return Unit.INSTANCE;
    }

    private static final Unit KeepWatchingCard$lambda$5$1$0$0(MutableState $showDeleteDialog$delegate) {
        KeepWatchingCard$lambda$2($showDeleteDialog$delegate, true);
        return Unit.INSTANCE;
    }

    private static final float KeepWatchingCard$lambda$5$2$0(KeepWatchingItem $item) {
        return RangesKt.coerceIn($item.getProgressPercent(), 0.0f, 1.0f);
    }

    private static final Unit KeepWatchingCard$lambda$5$3$0(DrawScope $this$LinearProgressIndicator) {
        Intrinsics.checkNotNullParameter($this$LinearProgressIndicator, "$this$LinearProgressIndicator");
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1722078944, startOffset = 6308, endOffset = 7776)
    @Composable
    public static final void DeleteConfirmDialog(String animeName, Function0<Unit> function0, Function0<Unit> function1, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(animeName, "animeName");
        Intrinsics.checkNotNullParameter(function0, "onConfirm");
        Intrinsics.checkNotNullParameter(function1, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(-1722078944);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(animeName) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1722078944, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DeleteConfirmDialog (KeepWatchingCard.kt:179)");
            }
            Dialog_skikoKt.Dialog(function1, (DialogProperties) null, ComposableLambdaKt.rememberComposableLambda(56859703, true, (v3, v4) -> {
                return DeleteConfirmDialog$lambda$0(r4, r5, r6, v3, v4);
            }, $composer2, 54), $composer2, 384 | (14 & ($dirty >> 6)), 2);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return DeleteConfirmDialog$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 56859703, startOffset = 6455, endOffset = 7774)
    @Composable
    private static final Unit DeleteConfirmDialog$lambda$0(String $animeName, Function0 $onDismiss, Function0 $onConfirm, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(56859703, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.DeleteConfirmDialog.<anonymous> (KeepWatchingCard.kt:181)");
            }
            SurfaceKt.Surface-T9BRK9s((Modifier) null, MaterialTheme.INSTANCE.getShapes($composer, 6).getMedium(), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurface-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurface-0d7_KjU(), Dp.constructor-impl(8.0f), 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1775073106, true, (v3, v4) -> {
                return DeleteConfirmDialog$lambda$0$0(r9, r10, r11, v3, v4);
            }, $composer, 54), $composer, 12607488, 97);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1775073106, startOffset = 6687, endOffset = 7768)
    @Composable
    private static final Unit DeleteConfirmDialog$lambda$0$0(String $animeName, Function0 $onDismiss, Function0 $onConfirm, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1775073106, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.DeleteConfirmDialog.<anonymous>.<anonymous> (KeepWatchingCard.kt:187)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Eliminar de Seguir Viendo", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), $composer, 6, 0, 131070);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk("¿Deseas eliminar \"" + $animeName + "\" de tu lista?", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), $composer, 0, 0, 131070);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), $composer, 6);
            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getEnd();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 6);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposableSingletons$KeepWatchingCardKt composableSingletons$KeepWatchingCardKt = ComposableSingletons$KeepWatchingCardKt.INSTANCE;
            ButtonKt.TextButton($onDismiss, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$KeepWatchingCardKt.f23lambda$1722289189, $composer, 805306368, 510);
            ComposableSingletons$KeepWatchingCardKt composableSingletons$KeepWatchingCardKt2 = ComposableSingletons$KeepWatchingCardKt.INSTANCE;
            ButtonKt.TextButton($onConfirm, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$KeepWatchingCardKt.lambda$379458564, $composer, 805306368, 510);
            $composer.endNode();
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:102:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:106:0x0479  */
    /* JADX WARN: Code duplicated, block: B:109:0x048d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0499  */
    /* JADX WARN: Code duplicated, block: B:113:0x0501  */
    /* JADX WARN: Code duplicated, block: B:116:0x0601  */
    /* JADX WARN: Code duplicated, block: B:117:0x0624  */
    /* JADX WARN: Code duplicated, block: B:120:0x068f  */
    /* JADX WARN: Code duplicated, block: B:123:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:124:0x06af  */
    /* JADX WARN: Code duplicated, block: B:131:0x077d  */
    /* JADX WARN: Code duplicated, block: B:137:0x079d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0809  */
    /* JADX WARN: Code duplicated, block: B:142:0x083a  */
    /* JADX WARN: Code duplicated, block: B:146:0x0950  */
    /* JADX WARN: Code duplicated, block: B:149:0x0962  */
    /* JADX WARN: Code duplicated, block: B:38:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:44:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:0x0111  */
    /* JADX WARN: Code duplicated, block: B:50:0x0151  */
    /* JADX WARN: Code duplicated, block: B:51:0x016a  */
    /* JADX WARN: Code duplicated, block: B:54:0x018c  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:70:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:74:0x0227  */
    /* JADX WARN: Code duplicated, block: B:75:0x024a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0264  */
    /* JADX WARN: Code duplicated, block: B:80:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x0303  */
    /* JADX WARN: Code duplicated, block: B:84:0x030f  */
    /* JADX WARN: Code duplicated, block: B:87:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:88:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:95:0x03ce  */
    private static final Unit KeepWatchingCard$lambda$6(KeepWatchingItem $item, Function1 $onClick, Function1 $onDelete, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        int i;
        int i2;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object objRememberedValue;
        Object obj;
        State state;
        Function0 constructor;
        Modifier modifierThen;
        boolean z2;
        String str;
        Role role;
        MutableInteractionSource mutableInteractionSource;
        boolean z3;
        boolean z4;
        boolean z5;
        Object obj2;
        Function0 constructor2;
        String animeBanner;
        Modifier modifier;
        boolean z6;
        String str2;
        Role role2;
        MutableInteractionSource mutableInteractionSource2;
        Object objRememberedValue2;
        Object obj3;
        Function0 constructor3;
        boolean z7;
        boolean z8;
        Object obj4;
        Function0 function0;
        Modifier modifier2;
        long j;
        long j2;
        int i3;
        float f;
        Object objRememberedValue3;
        Object obj5;
        String animeName;
        boolean z9;
        boolean z10;
        boolean z11;
        Object obj6;
        Function0 function1;
        Object objRememberedValue4;
        Object obj7;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Modifier modifier3 = $modifier;
        Intrinsics.checkNotNullParameter($item, "item");
        Intrinsics.checkNotNullParameter($onClick, "onClick");
        Intrinsics.checkNotNullParameter($onDelete, "onDelete");
        Composer composerStartRestartGroup = $composer.startRestartGroup(702354774);
        int i4 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i4 |= (iUpdateChangedFlags & 8) == 0 ? composerStartRestartGroup.changed($item) : composerStartRestartGroup.changedInstance($item) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance($onClick) ? 32 : 16;
        }
        if ((iUpdateChangedFlags & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance($onDelete) ? 256 : 128;
        }
        if (($$default & 8) == 0) {
            if ((iUpdateChangedFlags & 3072) == 0) {
                i = i4;
                i2 = composerStartRestartGroup.changed(modifier3) ? 2048 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i4 & 1)) {
                if (($$default & 8) != 0) {
                    modifier3 = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(702354774, i4, -1, "com.darkdeveloper.kawaiianimes.ui.components.KeepWatchingCard (KeepWatchingCard.kt:61)");
                }
                long jM1857itemTitleSize5XXgJZs = Dimens.INSTANCE.m1857itemTitleSize5XXgJZs(composerStartRestartGroup, 6);
                long jM1858itemLabelSize5XXgJZs = Dimens.INSTANCE.m1858itemLabelSize5XXgJZs(composerStartRestartGroup, 6);
                CardTitleModifiers cardTitleModifiersRememberCardTitleModifiers = CardTitleMarqueeKt.rememberCardTitleModifiers(composerStartRestartGroup, 0);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                    obj = mutableStateMutableStateOf$default;
                } else {
                    obj = objRememberedValue;
                }
                state = (MutableState) obj;
                if (((Boolean) state.getValue()).booleanValue()) {
                    composerStartRestartGroup.startReplaceGroup(-1229186257);
                    animeName = $item.getAnimeName();
                    if ((i4 & 896) == 256) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if ((i4 & 14) != 4 || ((i4 & 8) != 0 && composerStartRestartGroup.changedInstance($item))) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z9 | z10;
                    Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!z11 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                        Function0 function2 = () -> {
                            return KeepWatchingCard$lambda$3$0(r0, r1, r2);
                        };
                        animeName = animeName;
                        composerStartRestartGroup.updateRememberedValue(function2);
                        obj6 = function2;
                    } else {
                        obj6 = objRememberedValue5;
                    }
                    function1 = (Function0) obj6;
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        String str3 = animeName;
                        Function0 function3 = () -> {
                            return KeepWatchingCard$lambda$4$0(r0);
                        };
                        animeName = str3;
                        function1 = function1;
                        composerStartRestartGroup.updateRememberedValue(function3);
                        obj7 = function3;
                    } else {
                        obj7 = objRememberedValue4;
                    }
                    DeleteConfirmDialog(animeName, function1, (Function0) obj7, composerStartRestartGroup, 384);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1228943124);
                    composerStartRestartGroup.endReplaceGroup();
                }
                int i5 = 14 & (i4 >> 9);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, (14 & (i5 >> 3)) | (112 & (i5 >> 3)));
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
                Composer composer = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Dimens dimens = Dimens.INSTANCE;
                modifierThen = AspectRatioKt.aspectRatio$default(ClipKt.clip(modifierFillMaxWidth$default, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dimens.m1839getCornerRadiusMediumD9Ej5fM())), 1.6f, false, 2, (Object) null).then(cardTitleModifiersRememberCardTitleModifiers.getCard());
                z2 = false;
                str = null;
                role = null;
                mutableInteractionSource = null;
                if ((i4 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((i4 & 14) != 4 || ((i4 & 8) != 0 && composerStartRestartGroup.changedInstance($item))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z3 | z4;
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (!z5 || objRememberedValue6 == Composer.Companion.getEmpty()) {
                    Function0 function4 = () -> {
                        return KeepWatchingCard$lambda$5$0$0(r0, r1);
                    };
                    modifierThen = modifierThen;
                    z2 = false;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    composerStartRestartGroup.updateRememberedValue(function4);
                    obj2 = function4;
                } else {
                    obj2 = objRememberedValue6;
                }
                Modifier modifier4 = ClickableKt.clickable-oSLSa3U$default(modifierThen, z2, str, role, mutableInteractionSource, (Function0) obj2, 15, (Object) null);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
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
                Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer2, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                animeBanner = $item.getAnimeBanner();
                if (animeBanner == null) {
                    animeBanner = $item.getAnimePoster();
                }
                ImagePlaceholderKt.AnimeImage(animeBanner, StringResourcesKt.stringResource(String0_commonMainKt.getCd_anime_episode(Res.string.INSTANCE), new Object[]{$item.getAnimeName(), Integer.valueOf($item.getResumeEpisodeNumber())}, composerStartRestartGroup, 0), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), false, null, composerStartRestartGroup, 3456, 16);
                BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null))}), 100.0f, 0.0f, 0, 12, (Object) null), (Shape) null, 0.0f, 6, (Object) null), composerStartRestartGroup, 6);
                modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-3ABfNKs(boxScope.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(6.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                z6 = false;
                str2 = null;
                role2 = null;
                mutableInteractionSource2 = null;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    Function0 function5 = () -> {
                        return KeepWatchingCard$lambda$5$1$0$0(r0);
                    };
                    modifier = modifier;
                    z6 = false;
                    str2 = null;
                    role2 = null;
                    mutableInteractionSource2 = null;
                    composerStartRestartGroup.updateRememberedValue(function5);
                    obj3 = function5;
                } else {
                    obj3 = objRememberedValue2;
                }
                Modifier modifier5 = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-oSLSa3U$default(modifier, z6, str2, role2, mutableInteractionSource2, (Function0) obj3, 15, (Object) null), Dp.constructor-impl(4.0f));
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier5);
                constructor3 = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer3 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer3, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer3, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_delete(Res.string.INSTANCE), composerStartRestartGroup, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), composerStartRestartGroup, 3456, 0);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endNode();
                if ((i4 & 14) != 4 || ((i4 & 8) != 0 && composerStartRestartGroup.changedInstance($item))) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7;
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (!z8 || objRememberedValue7 == Composer.Companion.getEmpty()) {
                    Function0 function6 = () -> {
                        return KeepWatchingCard$lambda$5$2$0(r0);
                    };
                    composerStartRestartGroup.updateRememberedValue(function6);
                    obj4 = function6;
                } else {
                    obj4 = objRememberedValue7;
                }
                function0 = (Function0) obj4;
                modifier2 = SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(4.0f), 0.0f, 0.0f, 13, (Object) null), Dp.constructor-impl(3.0f));
                j = Color.Companion.getRed-0d7_KjU();
                j2 = Color.Companion.getWhite-0d7_KjU();
                i3 = StrokeCap.Companion.getButt-KaPHkGw();
                f = Dp.constructor-impl(0.0f);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    Function1 function7 = KeepWatchingCardKt::KeepWatchingCard$lambda$5$3$0;
                    function0 = function0;
                    modifier2 = modifier2;
                    j = j;
                    j2 = j2;
                    i3 = i3;
                    f = f;
                    composerStartRestartGroup.updateRememberedValue(function7);
                    obj5 = function7;
                } else {
                    obj5 = objRememberedValue3;
                }
                ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U(function0, modifier2, j, j2, i3, f, (Function1) obj5, composerStartRestartGroup, 1772976, 0);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), composerStartRestartGroup, 6);
                TextKt.Text-Nvy7gAk($item.getAnimeName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null).then(cardTitleModifiersRememberCardTitleModifiers.getTitle()), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelLarge(), 0L, jM1857itemTitleSize5XXgJZs, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), composerStartRestartGroup, 0, 28032, 102392);
                TextKt.Text-Nvy7gAk($item.getEpisodeLabel(), (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelMedium(), 0L, jM1858itemLabelSize5XXgJZs, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), composerStartRestartGroup, 384, 0, 131066);
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier6 = modifier3;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return KeepWatchingCard$lambda$6(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
            return Unit.INSTANCE;
        }
        i = i4;
        i2 = 3072;
        i4 = i | i2;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i4 & 1)) {
            if (($$default & 8) != 0) {
                modifier3 = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(702354774, i4, -1, "com.darkdeveloper.kawaiianimes.ui.components.KeepWatchingCard (KeepWatchingCard.kt:61)");
            }
            long jM1857itemTitleSize5XXgJZs2 = Dimens.INSTANCE.m1857itemTitleSize5XXgJZs(composerStartRestartGroup, 6);
            long jM1858itemLabelSize5XXgJZs2 = Dimens.INSTANCE.m1858itemLabelSize5XXgJZs(composerStartRestartGroup, 6);
            CardTitleModifiers cardTitleModifiersRememberCardTitleModifiers2 = CardTitleMarqueeKt.rememberCardTitleModifiers(composerStartRestartGroup, 0);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                obj = mutableStateMutableStateOf$default2;
            } else {
                obj = objRememberedValue;
            }
            state = (MutableState) obj;
            if (((Boolean) state.getValue()).booleanValue()) {
                composerStartRestartGroup.startReplaceGroup(-1229186257);
                animeName = $item.getAnimeName();
                if ((i4 & 896) == 256) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if ((i4 & 14) != 4) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                z11 = z9 | z10;
                Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (z11) {
                    Function0 function8 = () -> {
                        return KeepWatchingCard$lambda$3$0(r0, r1, r2);
                    };
                    animeName = animeName;
                    composerStartRestartGroup.updateRememberedValue(function8);
                    obj6 = function8;
                } else {
                    Function0 function9 = () -> {
                        return KeepWatchingCard$lambda$3$0(r0, r1, r2);
                    };
                    animeName = animeName;
                    composerStartRestartGroup.updateRememberedValue(function9);
                    obj6 = function9;
                }
                function1 = (Function0) obj6;
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                    String str4 = animeName;
                    Function0 function10 = () -> {
                        return KeepWatchingCard$lambda$4$0(r0);
                    };
                    animeName = str4;
                    function1 = function1;
                    composerStartRestartGroup.updateRememberedValue(function10);
                    obj7 = function10;
                } else {
                    obj7 = objRememberedValue4;
                }
                DeleteConfirmDialog(animeName, function1, (Function0) obj7, composerStartRestartGroup, 384);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1228943124);
                composerStartRestartGroup.endReplaceGroup();
            }
            int i6 = 14 & (i4 >> 9);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, (14 & (i6 >> 3)) | (112 & (i6 >> 3)));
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
            Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer4, Integer.valueOf(iHashCode4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer4, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Dimens dimens2 = Dimens.INSTANCE;
            modifierThen = AspectRatioKt.aspectRatio$default(ClipKt.clip(modifierFillMaxWidth$default2, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dimens.m1839getCornerRadiusMediumD9Ej5fM())), 1.6f, false, 2, (Object) null).then(cardTitleModifiersRememberCardTitleModifiers2.getCard());
            z2 = false;
            str = null;
            role = null;
            mutableInteractionSource = null;
            if ((i4 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((i4 & 14) != 4) {
                z4 = true;
            } else {
                z4 = true;
            }
            z5 = z3 | z4;
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (z5) {
                Function0 function11 = () -> {
                    return KeepWatchingCard$lambda$5$0$0(r0, r1);
                };
                modifierThen = modifierThen;
                z2 = false;
                str = null;
                role = null;
                mutableInteractionSource = null;
                composerStartRestartGroup.updateRememberedValue(function11);
                obj2 = function11;
            } else {
                Function0 function12 = () -> {
                    return KeepWatchingCard$lambda$5$0$0(r0, r1);
                };
                modifierThen = modifierThen;
                z2 = false;
                str = null;
                role = null;
                mutableInteractionSource = null;
                composerStartRestartGroup.updateRememberedValue(function12);
                obj2 = function12;
            }
            Modifier modifier7 = ClickableKt.clickable-oSLSa3U$default(modifierThen, z2, str, role, mutableInteractionSource, (Function0) obj2, 15, (Object) null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier7);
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
            Updater.set-impl(composer5, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer5, Integer.valueOf(iHashCode5), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer5, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
            animeBanner = $item.getAnimeBanner();
            if (animeBanner == null) {
                animeBanner = $item.getAnimePoster();
            }
            ImagePlaceholderKt.AnimeImage(animeBanner, StringResourcesKt.stringResource(String0_commonMainKt.getCd_anime_episode(Res.string.INSTANCE), new Object[]{$item.getAnimeName(), Integer.valueOf($item.getResumeEpisodeNumber())}, composerStartRestartGroup, 0), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), false, null, composerStartRestartGroup, 3456, 16);
            BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null))}), 100.0f, 0.0f, 0, 12, (Object) null), (Shape) null, 0.0f, 6, (Object) null), composerStartRestartGroup, 6);
            modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-3ABfNKs(boxScope3.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(6.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            z6 = false;
            str2 = null;
            role2 = null;
            mutableInteractionSource2 = null;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                Function0 function13 = () -> {
                    return KeepWatchingCard$lambda$5$1$0$0(r0);
                };
                modifier = modifier;
                z6 = false;
                str2 = null;
                role2 = null;
                mutableInteractionSource2 = null;
                composerStartRestartGroup.updateRememberedValue(function13);
                obj3 = function13;
            } else {
                obj3 = objRememberedValue2;
            }
            Modifier modifier8 = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-oSLSa3U$default(modifier, z6, str2, role2, mutableInteractionSource2, (Function0) obj3, 15, (Object) null), Dp.constructor-impl(4.0f));
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier8);
            constructor3 = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer6 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer6, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer6, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer6, Integer.valueOf(iHashCode6), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer6, modifierMaterializeModifier6, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_delete(Res.string.INSTANCE), composerStartRestartGroup, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), composerStartRestartGroup, 3456, 0);
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endNode();
            if ((i4 & 14) != 4) {
                z7 = true;
            } else {
                z7 = true;
            }
            z8 = z7;
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (z8) {
                Function0 function14 = () -> {
                    return KeepWatchingCard$lambda$5$2$0(r0);
                };
                composerStartRestartGroup.updateRememberedValue(function14);
                obj4 = function14;
            } else {
                Function0 function15 = () -> {
                    return KeepWatchingCard$lambda$5$2$0(r0);
                };
                composerStartRestartGroup.updateRememberedValue(function15);
                obj4 = function15;
            }
            function0 = (Function0) obj4;
            modifier2 = SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(4.0f), 0.0f, 0.0f, 13, (Object) null), Dp.constructor-impl(3.0f));
            j = Color.Companion.getRed-0d7_KjU();
            j2 = Color.Companion.getWhite-0d7_KjU();
            i3 = StrokeCap.Companion.getButt-KaPHkGw();
            f = Dp.constructor-impl(0.0f);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                Function1 function16 = KeepWatchingCardKt::KeepWatchingCard$lambda$5$3$0;
                function0 = function0;
                modifier2 = modifier2;
                j = j;
                j2 = j2;
                i3 = i3;
                f = f;
                composerStartRestartGroup.updateRememberedValue(function16);
                obj5 = function16;
            } else {
                obj5 = objRememberedValue3;
            }
            ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U(function0, modifier2, j, j2, i3, f, (Function1) obj5, composerStartRestartGroup, 1772976, 0);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), composerStartRestartGroup, 6);
            TextKt.Text-Nvy7gAk($item.getAnimeName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null).then(cardTitleModifiersRememberCardTitleModifiers2.getTitle()), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelLarge(), 0L, jM1857itemTitleSize5XXgJZs2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), composerStartRestartGroup, 0, 28032, 102392);
            TextKt.Text-Nvy7gAk($item.getEpisodeLabel(), (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelMedium(), 0L, jM1858itemLabelSize5XXgJZs2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), composerStartRestartGroup, 384, 0, 131066);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier9 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return KeepWatchingCard$lambda$6(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
        return Unit.INSTANCE;
    }
}
