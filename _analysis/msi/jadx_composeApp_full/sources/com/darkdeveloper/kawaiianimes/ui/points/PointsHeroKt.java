package com.darkdeveloper.kawaiianimes.ui.points;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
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
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.RefreshKt;
import androidx.compose.material.icons.filled.StarsKt;
import androidx.compose.material.icons.filled.VerifiedKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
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
import com.darkdeveloper.kawaiianimes.ui.components.DesktopShapes;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PointsHero.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/PointsHeroKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0000\u001aW\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0001b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u0011\u001a'\u0010\u0016\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u0017\u001a\u001f\u0010\u0018\u001a\u00020\u0005H\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u0019\u001a=\u0010\u001a\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u001d\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u001e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001f²\u0006\n\u0010 \u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\n\u0010!\u001a\u00020\"X\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020\"X\u008a\u0084\u0002"}, d2 = {"Gold", "Landroidx/compose/ui/graphics/Color;", "J", "GoldDeep", "PointsBalanceCard", "", "points", "", "daily", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress;", "refreshing", "", "syncEnabled", "onSync", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(ILcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "DailyBar", "(Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress;Landroidx/compose/runtime/Composer;I)V", "PremiumNote", "(Landroidx/compose/runtime/Composer;I)V", "SyncButton", "enabled", "onClick", "(ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PULSE_MS", "KawaiiAnimesKMP:composeApp", "shown", "fraction", "", "pulse"})
@SourceDebugExtension({"SMAP\nPointsHero.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointsHero.kt\ncom/darkdeveloper/kawaiianimes/ui/points/PointsHeroKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,145:1\n142#2:146\n142#2:147\n142#2:148\n142#2:180\n142#2:214\n142#2:246\n142#2:255\n142#2:297\n142#2:331\n142#2:363\n142#2:368\n142#2:409\n142#2:443\n142#2:448\n142#2:455\n142#2:456\n142#2:485\n142#2:486\n87#3:149\n85#3,8:150\n87#3:256\n83#3,10:257\n94#3:292\n94#3:296\n87#3:298\n83#3,10:299\n94#3:408\n81#4,6:158\n88#4,6:173\n81#4,6:192\n88#4,6:207\n81#4,6:224\n88#4,6:239\n96#4:249\n96#4:253\n81#4,6:267\n88#4,6:282\n96#4:291\n96#4:295\n81#4,6:309\n88#4,6:324\n81#4,6:341\n88#4,6:356\n96#4:366\n81#4,6:379\n88#4,6:394\n96#4:403\n96#4:407\n81#4,6:421\n88#4,6:436\n96#4:446\n81#4,6:463\n88#4,6:478\n96#4:489\n402#5,9:164\n411#5:179\n402#5,9:198\n411#5:213\n402#5,9:230\n411#5:245\n412#5,2:247\n412#5,2:251\n402#5,9:273\n411#5,3:288\n412#5,2:293\n402#5,9:315\n411#5:330\n402#5,9:347\n411#5:362\n412#5,2:364\n402#5,9:385\n411#5,3:400\n412#5,2:405\n402#5,9:427\n411#5:442\n412#5,2:444\n402#5,9:469\n411#5:484\n412#5,2:487\n99#6:181\n95#6,10:182\n106#6:254\n99#6:410\n95#6,10:411\n106#6:447\n99#6,6:457\n106#6:490\n70#7:215\n68#7,8:216\n77#7:250\n70#7:332\n68#7,8:333\n77#7:367\n70#7:369\n67#7,9:370\n77#7:404\n1047#8,6:449\n85#9:491\n85#9:492\n85#9:493\n*S KotlinDebug\n*F\n+ 1 PointsHero.kt\ncom/darkdeveloper/kawaiianimes/ui/points/PointsHeroKt\n*L\n65#1:146\n66#1:147\n67#1:148\n69#1:180\n70#1:214\n71#1:246\n75#1:255\n97#1:297\n98#1:331\n101#1:363\n107#1:368\n116#1:409\n117#1:443\n127#1:448\n130#1:455\n131#1:456\n135#1:485\n137#1:486\n61#1:149\n61#1:150,8\n75#1:256\n75#1:257,10\n75#1:292\n61#1:296\n97#1:298\n97#1:299,10\n97#1:408\n61#1:158,6\n61#1:173,6\n69#1:192,6\n69#1:207,6\n70#1:224,6\n70#1:239,6\n70#1:249\n69#1:253\n75#1:267,6\n75#1:282,6\n75#1:291\n61#1:295\n97#1:309,6\n97#1:324,6\n98#1:341,6\n98#1:356,6\n98#1:366\n107#1:379,6\n107#1:394,6\n107#1:403\n97#1:407\n116#1:421,6\n116#1:436,6\n116#1:446\n124#1:463,6\n124#1:478,6\n124#1:489\n61#1:164,9\n61#1:179\n69#1:198,9\n69#1:213\n70#1:230,9\n70#1:245\n70#1:247,2\n69#1:251,2\n75#1:273,9\n75#1:288,3\n61#1:293,2\n97#1:315,9\n97#1:330\n98#1:347,9\n98#1:362\n98#1:364,2\n107#1:385,9\n107#1:400,3\n97#1:405,2\n116#1:427,9\n116#1:442\n116#1:444,2\n124#1:469,9\n124#1:484\n124#1:487,2\n69#1:181\n69#1:182,10\n69#1:254\n116#1:410\n116#1:411,10\n116#1:447\n124#1:457,6\n124#1:490\n70#1:215\n70#1:216,8\n70#1:250\n98#1:332\n98#1:333,8\n98#1:367\n107#1:369\n107#1:370,9\n107#1:404\n129#1:449,6\n60#1:491\n86#1:492\n91#1:493\n*E\n"})
public final class PointsHeroKt {
    private static final long Gold = ColorKt.Color(4294951175L);
    private static final long GoldDeep = ColorKt.Color(4280951040L);
    private static final int PULSE_MS = 900;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit PointsBalanceCard$lambda$2(int $points, DailyProgress $daily, boolean $refreshing, boolean $syncEnabled, Function0 $onSync, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        PointsBalanceCard($points, $daily, $refreshing, $syncEnabled, $onSync, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit DailyBar$lambda$3(DailyProgress $daily, int $$changed, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        DailyBar($daily, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PremiumNote$lambda$1(int $$changed, Composer $composer, int $force) {
        PremiumNote($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit SyncButton$lambda$2(boolean $refreshing, boolean $enabled, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        SyncButton($refreshing, $enabled, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1944702106, startOffset = 3928, endOffset = 5474)
    @Composable
    private static final void DailyBar(DailyProgress daily, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Composer $composer2 = $composer.startRestartGroup(1944702106);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(daily) : $composer2.changedInstance(daily) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1944702106, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.points.DailyBar (PointsHero.kt:84)");
            }
            DailyProgress.Known known = daily instanceof DailyProgress.Known ? (DailyProgress.Known) daily : null;
            State fraction$delegate = AnimateAsStateKt.animateFloatAsState(known != null ? known.getFraction() : 0.0f, AnimationSpecKt.tween$default(700, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "dailyFraction", (Function1) null, $composer2, 3072, 20);
            State pulse$delegate = InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("dailyPulse", $composer2, 6, 0), 0.35f, 0.8f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(PULSE_MS, 0, (Easing) null, 6, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "dailyPulseValue", $composer2, 25008 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Modifier modifier$iv = Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            Modifier modifier$iv2 = SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22.0f));
            Alignment contentAlignment$iv = Alignment.Companion.getCenterStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            if (!(daily instanceof DailyProgress.Known)) {
                if (!Intrinsics.areEqual(daily, DailyProgress.Loading.INSTANCE)) {
                    if (!Intrinsics.areEqual(daily, DailyProgress.Unavailable.INSTANCE)) {
                        if (!Intrinsics.areEqual(daily, DailyProgress.NotNeeded.INSTANCE)) {
                            $composer2.startReplaceGroup(-1324907158);
                            $composer2.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        $composer2.startReplaceGroup(-1324891517);
                        PremiumNote($composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1324896162);
                        TextKt.Text-Nvy7gAk("No pudimos consultar tus puntos de hoy", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
                        $composer2.endReplaceGroup();
                    }
                } else {
                    $composer2.startReplaceGroup(-1324901954);
                    BoxKt.Box(AlphaKt.alpha(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(180.0f), Dp.constructor-impl(12.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), DailyBar$lambda$1(pulse$delegate)), $composer2, 0);
                    $composer2.endReplaceGroup();
                }
            } else {
                $composer2.startReplaceGroup(-1324905790);
                TextKt.Text-Nvy7gAk(((DailyProgress.Known) daily).getLabel(), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (daily instanceof DailyProgress.NotNeeded) {
                $composer2.startReplaceGroup(261993138);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(261745200);
                Modifier modifier$iv3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(8.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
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
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                if (DailyBar$lambda$0(fraction$delegate) > 0.0f) {
                    $composer2.startReplaceGroup(723528534);
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), DailyBar$lambda$0(fraction$delegate)), Gold, (Shape) null, 2, (Object) null), $composer2, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(954614385);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return DailyBar$lambda$3(r1, r2, v2, v3);
            });
        }
    }

    private static final float DailyBar$lambda$0(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final float DailyBar$lambda$1(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 2014814963, startOffset = 5496, endOffset = 5867)
    @Composable
    private static final void PremiumNote(Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(2014814963);
        if (!$composer2.shouldExecute($changed != 0, $changed & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2014814963, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.PremiumNote (PointsHero.kt:114)");
            }
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv = Modifier.Companion;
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
            IconKt.Icon-ww6aTOc(VerifiedKt.getVerified(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), Gold, $composer2, 3504, 0);
            TextKt.Text-Nvy7gAk("Premium activo: no necesitas puntos", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v1, v2) -> {
                return PremiumNote$lambda$1(r1, v1, v2);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2042993955, startOffset = 5889, endOffset = 6942)
    @Composable
    private static final void SyncButton(boolean refreshing, boolean enabled, Function0<Unit> function0, Composer $composer, int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-2042993955);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(refreshing) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(enabled) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if ($composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2042993955, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.points.SyncButton (PointsHero.kt:122)");
            }
            Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18.0f))), enabled ? Gold : Color.copy-wmQWz5c$default(Gold, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-O2vRcR0$default(modifier, (MutableInteractionSource) obj, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null), 0.0f, Dp.constructor-impl(15.0f), 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl(10.0f), Alignment.Companion.getCenterHorizontally());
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
            if (refreshing) {
                $composer2.startReplaceGroup(-1661976127);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), GoldDeep, Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer2, 438, 56);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1661851538);
                IconKt.Icon-ww6aTOc(RefreshKt.getRefresh(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), GoldDeep, $composer2, 3504, 0);
                $composer2.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk(refreshing ? "Sincronizando…" : "Sincronizar puntos", (Modifier) null, GoldDeep, (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
            if (refreshing) {
                $composer2.startReplaceGroup(-1661571391);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1993262564);
                KeyCapKt.KeyCap("↵", null, 11.0f, $composer2, 390, 2);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return SyncButton$lambda$2(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:103:0x070d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x010d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0111  */
    /* JADX WARN: Code duplicated, block: B:56:0x011e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0126  */
    /* JADX WARN: Code duplicated, block: B:61:0x0134  */
    /* JADX WARN: Code duplicated, block: B:64:0x0249  */
    /* JADX WARN: Code duplicated, block: B:67:0x025d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0269  */
    /* JADX WARN: Code duplicated, block: B:71:0x0338  */
    /* JADX WARN: Code duplicated, block: B:74:0x034c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0358  */
    /* JADX WARN: Code duplicated, block: B:78:0x043c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0450  */
    /* JADX WARN: Code duplicated, block: B:82:0x045c  */
    /* JADX WARN: Code duplicated, block: B:85:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:88:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:89:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:92:0x0664  */
    /* JADX WARN: Code duplicated, block: B:93:0x0669  */
    /* JADX WARN: Code duplicated, block: B:97:0x06e3  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -602197923, startOffset = 2324, endOffset = 3906)
    @Composable
    public static final void PointsBalanceCard(int points, DailyProgress daily, boolean refreshing, boolean syncEnabled, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed, int i) throws NoWhenBranchMatchedException {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        String str;
        Intrinsics.checkNotNullParameter(daily, "daily");
        Intrinsics.checkNotNullParameter(function0, "onSync");
        Composer $composer2 = $composer.startRestartGroup(-602197923);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(points) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(daily) : $composer2.changedInstance(daily) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(refreshing) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(syncEnabled) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if ((i & 32) == 0) {
            if (($changed & 196608) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 131072 : 65536;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-602197923, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.points.PointsBalanceCard (PointsHero.kt:58)");
                }
                State shown$delegate = AnimateAsStateKt.animateIntAsState(points, AnimationSpecKt.tween$default(700, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), "balance", (Function1) null, $composer2, 384 | (14 & $dirty), 8);
                DesktopShapes desktopShapes = DesktopShapes.INSTANCE;
                Modifier modifierBackground$default = BackgroundKt.background$default(ClipKt.clip(modifier, DesktopShapes.getHero()), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4283054604L)), Color.box-impl(ColorKt.Color(4280162311L)), Color.box-impl(ColorKt.Color(4279505162L))}), 0L, 0L, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
                float f = Dp.constructor-impl(1.0f);
                long j = Color.copy-wmQWz5c$default(Gold, 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                DesktopShapes desktopShapes2 = DesktopShapes.INSTANCE;
                Modifier modifier$iv = PaddingKt.padding-3ABfNKs(BorderKt.border-xT4_qwU(modifierBackground$default, f, j, DesktopShapes.getHero()), Dp.constructor-impl(32.0f));
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(22.0f));
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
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
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv2 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
                RowScope rowScope = RowScopeInstance.INSTANCE;
                Modifier modifier$iv3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(42.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14.0f))), Color.copy-wmQWz5c$default(Gold, 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                IconKt.Icon-ww6aTOc(StarsKt.getStars(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(26.0f)), Gold, $composer2, 3504, 0);
                $composer2.endNode();
                TextKt.Text-Nvy7gAk("TU SALDO", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1.8d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102261126, 0, 261802);
                $composer2.endNode();
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2.0f));
                Modifier modifier$iv4 = Modifier.Companion;
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 6);
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv4);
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
                TextKt.Text-Nvy7gAk(String.valueOf(((Number) shown$delegate.getValue()).intValue()), (Modifier) null, Gold, (TextAutoSize) null, TextUnitKt.getSp(96), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 24576, 245674);
                if (points == 1) {
                    str = "punto Kawaii";
                } else {
                    str = "puntos Kawaii";
                }
                TextKt.Text-Nvy7gAk(str, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
                $composer2.endNode();
                DailyBar(daily, $composer2, 14 & ($dirty >> 3));
                SyncButton(refreshing, syncEnabled, function0, $composer2, (14 & ($dirty >> 6)) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)));
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return PointsBalanceCard$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 196608;
        $dirty = i2 | i3;
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 32) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-602197923, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.points.PointsBalanceCard (PointsHero.kt:58)");
            }
            State shown$delegate2 = AnimateAsStateKt.animateIntAsState(points, AnimationSpecKt.tween$default(700, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), "balance", (Function1) null, $composer2, 384 | (14 & $dirty), 8);
            DesktopShapes desktopShapes3 = DesktopShapes.INSTANCE;
            Modifier modifierBackground$default2 = BackgroundKt.background$default(ClipKt.clip(modifier, DesktopShapes.getHero()), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4283054604L)), Color.box-impl(ColorKt.Color(4280162311L)), Color.box-impl(ColorKt.Color(4279505162L))}), 0L, 0L, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
            float f2 = Dp.constructor-impl(1.0f);
            long j2 = Color.copy-wmQWz5c$default(Gold, 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            DesktopShapes desktopShapes4 = DesktopShapes.INSTANCE;
            Modifier modifier$iv5 = PaddingKt.padding-3ABfNKs(BorderKt.border-xT4_qwU(modifierBackground$default2, f2, j2, DesktopShapes.getHero()), Dp.constructor-impl(32.0f));
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(22.0f));
            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, 6);
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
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
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv6 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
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
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            Modifier modifier$iv7 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(42.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14.0f))), Color.copy-wmQWz5c$default(Gold, 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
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
            Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(StarsKt.getStars(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(26.0f)), Gold, $composer2, 3504, 0);
            $composer2.endNode();
            TextKt.Text-Nvy7gAk("TU SALDO", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1.8d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102261126, 0, 261802);
            $composer2.endNode();
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2.0f));
            Modifier modifier$iv8 = Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 6);
            int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv4);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(String.valueOf(((Number) shown$delegate2.getValue()).intValue()), (Modifier) null, Gold, (TextAutoSize) null, TextUnitKt.getSp(96), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 24576, 245674);
            if (points == 1) {
                str = "punto Kawaii";
            } else {
                str = "puntos Kawaii";
            }
            TextKt.Text-Nvy7gAk(str, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
            $composer2.endNode();
            DailyBar(daily, $composer2, 14 & ($dirty >> 3));
            SyncButton(refreshing, syncEnabled, function0, $composer2, (14 & ($dirty >> 6)) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)));
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return PointsBalanceCard$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }
}
