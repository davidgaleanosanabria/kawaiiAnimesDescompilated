package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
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
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.ArrowBackKt;
import androidx.compose.material.icons.rounded.CheckCircleKt;
import androidx.compose.material.icons.rounded.DeleteSweepKt;
import androidx.compose.material.icons.rounded.DownloadKt;
import androidx.compose.material.icons.rounded.PauseCircleKt;
import androidx.compose.material.icons.rounded.PlayCircleKt;
import androidx.compose.material.icons.rounded.SpeedKt;
import androidx.compose.material.icons.rounded.StorageKt;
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
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenControlsKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DownloadsHero.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsHeroKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\u001aW\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0001b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012¢\u0006\u0002\u0010\u000e\u001a_\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0003b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001a\u0010 \u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006!²\u0006\n\u0010\"\u001a\u00020\u001dX\u008a\u0084\u0002"}, d2 = {"DownloadsHero", "", "summary", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;", "speed", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot;", "actions", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/HeroActions;", "freeBytes", "", "watchedCount", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot;Lcom/darkdeveloper/kawaiianimes/ui/downloads/HeroActions;Ljava/lang/Long;ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "StatTile", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "", "value", "note", "accent", "Landroidx/compose/ui/graphics/Color;", "progress", "", "StatTile-3f6hBDE", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLandroidx/compose/ui/Modifier;Ljava/lang/Float;Landroidx/compose/runtime/Composer;II)V", "subtitle", "KawaiiAnimesKMP:composeApp", "animated"})
@SourceDebugExtension({"SMAP\nDownloadsHero.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsHero.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsHeroKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,174:1\n142#2:175\n142#2:176\n142#2:208\n142#2:246\n142#2:284\n142#2:325\n142#2:326\n142#2:327\n142#2:328\n142#2:360\n142#2:394\n142#2:426\n142#2:435\n142#2:472\n87#3:177\n85#3,8:178\n87#3:247\n83#3,10:248\n94#3:283\n94#3:324\n87#3:329\n85#3,8:330\n94#3:476\n81#4,6:186\n88#4,6:201\n81#4,6:220\n88#4,6:235\n96#4:244\n81#4,6:258\n88#4,6:273\n96#4:282\n81#4,6:294\n88#4,6:309\n96#4:319\n96#4:323\n81#4,6:338\n88#4,6:353\n81#4,6:372\n88#4,6:387\n81#4,6:404\n88#4,6:419\n96#4:429\n96#4:433\n81#4,6:446\n88#4,6:461\n96#4:470\n96#4:475\n402#5,9:192\n411#5:207\n402#5,9:226\n411#5,3:241\n402#5,9:264\n411#5,3:279\n402#5,9:300\n411#5:315\n412#5,2:317\n412#5,2:321\n402#5,9:344\n411#5:359\n402#5,9:378\n411#5:393\n402#5,9:410\n411#5:425\n412#5,2:427\n412#5,2:431\n402#5,9:452\n411#5,3:467\n412#5,2:473\n99#6:209\n95#6,10:210\n106#6:245\n99#6:285\n97#6,8:286\n106#6:320\n99#6:361\n95#6,10:362\n106#6:434\n1#7:316\n70#8:395\n68#8,8:396\n77#8:430\n70#8:436\n67#8,9:437\n77#8:471\n85#9:477\n*S KotlinDebug\n*F\n+ 1 DownloadsHero.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsHeroKt\n*L\n67#1:175\n68#1:176\n70#1:208\n86#1:246\n90#1:284\n142#1:325\n144#1:326\n145#1:327\n146#1:328\n148#1:360\n149#1:394\n150#1:426\n157#1:435\n161#1:472\n62#1:177\n62#1:178,8\n86#1:247\n86#1:248,10\n86#1:283\n62#1:324\n140#1:329\n140#1:330,8\n140#1:476\n62#1:186,6\n62#1:201,6\n70#1:220,6\n70#1:235,6\n70#1:244\n86#1:258,6\n86#1:273,6\n86#1:282\n90#1:294,6\n90#1:309,6\n90#1:319\n62#1:323\n140#1:338,6\n140#1:353,6\n148#1:372,6\n148#1:387,6\n149#1:404,6\n149#1:419,6\n149#1:429\n148#1:433\n157#1:446,6\n157#1:461,6\n157#1:470\n140#1:475\n62#1:192,9\n62#1:207\n70#1:226,9\n70#1:241,3\n86#1:264,9\n86#1:279,3\n90#1:300,9\n90#1:315\n90#1:317,2\n62#1:321,2\n140#1:344,9\n140#1:359\n148#1:378,9\n148#1:393\n149#1:410,9\n149#1:425\n149#1:427,2\n148#1:431,2\n157#1:452,9\n157#1:467,3\n140#1:473,2\n70#1:209\n70#1:210,10\n70#1:245\n90#1:285\n90#1:286,8\n90#1:320\n148#1:361\n148#1:362,10\n148#1:434\n149#1:395\n149#1:396,8\n149#1:430\n157#1:436\n157#1:437,9\n157#1:471\n139#1:477\n*E\n"})
public final class DownloadsHeroKt {
    private static final Unit DownloadsHero$lambda$1(DownloadsSummary $summary, SpeedSnapshot $speed, HeroActions $actions, Long $freeBytes, int $watchedCount, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        DownloadsHero($summary, $speed, $actions, $freeBytes, $watchedCount, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit StatTile_3f6hBDE$lambda$2(ImageVector $icon, String $label, String $value, String $note, long $accent, Modifier $modifier, Float $progress, int $$changed, int $$default, Composer $composer, int $force) {
        m1103StatTile3f6hBDE($icon, $label, $value, $note, $accent, $modifier, $progress, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:103:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:104:0x0532  */
    /* JADX WARN: Code duplicated, block: B:107:0x0549  */
    /* JADX WARN: Code duplicated, block: B:108:0x0589  */
    /* JADX WARN: Code duplicated, block: B:111:0x0611  */
    /* JADX WARN: Code duplicated, block: B:114:0x0625  */
    /* JADX WARN: Code duplicated, block: B:115:0x0631  */
    /* JADX WARN: Code duplicated, block: B:118:0x0771  */
    /* JADX WARN: Code duplicated, block: B:121:0x0785  */
    /* JADX WARN: Code duplicated, block: B:122:0x0791  */
    /* JADX WARN: Code duplicated, block: B:125:0x0818  */
    /* JADX WARN: Code duplicated, block: B:126:0x0824  */
    /* JADX WARN: Code duplicated, block: B:129:0x086f  */
    /* JADX WARN: Code duplicated, block: B:130:0x087c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0888  */
    /* JADX WARN: Code duplicated, block: B:136:0x08a3  */
    /* JADX WARN: Code duplicated, block: B:139:0x08ef  */
    /* JADX WARN: Code duplicated, block: B:140:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:143:0x0949  */
    /* JADX WARN: Code duplicated, block: B:146:0x0968  */
    /* JADX WARN: Code duplicated, block: B:150:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:153:0x09bb  */
    /* JADX WARN: Code duplicated, block: B:156:0x09d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00df  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:47:0x0104  */
    /* JADX WARN: Code duplicated, block: B:51:0x0112  */
    /* JADX WARN: Code duplicated, block: B:52:0x0119  */
    /* JADX WARN: Code duplicated, block: B:54:0x0121  */
    /* JADX WARN: Code duplicated, block: B:56:0x012f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0134  */
    /* JADX WARN: Code duplicated, block: B:61:0x0145  */
    /* JADX WARN: Code duplicated, block: B:62:0x0149  */
    /* JADX WARN: Code duplicated, block: B:65:0x0156  */
    /* JADX WARN: Code duplicated, block: B:67:0x015e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0168  */
    /* JADX WARN: Code duplicated, block: B:73:0x0173  */
    /* JADX WARN: Code duplicated, block: B:76:0x0181  */
    /* JADX WARN: Code duplicated, block: B:79:0x0288  */
    /* JADX WARN: Code duplicated, block: B:82:0x029c  */
    /* JADX WARN: Code duplicated, block: B:83:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:86:0x037b  */
    /* JADX WARN: Code duplicated, block: B:89:0x038f  */
    /* JADX WARN: Code duplicated, block: B:90:0x039b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0439  */
    /* JADX WARN: Code duplicated, block: B:95:0x0440  */
    /* JADX WARN: Code duplicated, block: B:99:0x0497  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 2064153840, startOffset = 2312, endOffset = 6131)
    @Composable
    public static final void DownloadsHero(DownloadsSummary summary, SpeedSnapshot speed, HeroActions actions, Long freeBytes, int watchedCount, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        String str;
        String strSpeed;
        Long remainingSeconds;
        String str2;
        String str3;
        Long l;
        String str4;
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(speed, "speed");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Composer $composer2 = $composer.startRestartGroup(2064153840);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(summary) : $composer2.changedInstance(summary) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(speed) : $composer2.changedInstance(speed) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(actions) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(freeBytes) ? 2048 : 1024;
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(watchedCount)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                }
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i6 = $dirty;
                        if ($composer2.changed(modifier)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                    }
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            freeBytes = null;
                        }
                        if ((i & 16) != 0) {
                            watchedCount = 0;
                        }
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2064153840, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsHero (DownloadsHero.kt:60)");
                        }
                        Modifier modifierBackground$default = BackgroundKt.background$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279712342L)), Color.box-impl(ColorKt.Color(4278915616L))}), 0L, 0L, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
                        Brush.Companion companion = Brush.Companion;
                        Float fValueOf = Float.valueOf(1.0f);
                        DownloadsPalette downloadsPalette = DownloadsPalette.INSTANCE;
                        Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background$default(modifierBackground$default, Brush.Companion.verticalGradient-8A-3gB4$default(companion, new Pair[]{TuplesKt.to(Float.valueOf(0.5f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(fValueOf, Color.box-impl(DownloadsPalette.m1107getPage0d7_KjU()))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(40.0f), Dp.constructor-impl(26.0f));
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20.0f));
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
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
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
                        RowScope $this$DownloadsHero_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
                        DesktopScreenControlsKt.m968ControlChipRFMEUTM("Volver", actions.getOnBack(), null, ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), "Esc", false, 0L, $composer2, 24582, 100);
                        SpacerKt.Spacer(RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                        if (summary.getPaused() <= 0 || summary.getFailed() > 0) {
                            $composer2.startReplaceGroup(1869186504);
                            ImageVector playCircle = PlayCircleKt.getPlayCircle(Icons.Rounded.INSTANCE);
                            DownloadsPalette downloadsPalette2 = DownloadsPalette.INSTANCE;
                            DesktopScreenControlsKt.m968ControlChipRFMEUTM("Reanudar todo", actions.getOnResumeAll(), null, playCircle, "R", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24582, 36);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1869338776);
                            $composer2.endReplaceGroup();
                        }
                        if (summary.getActive() > 0) {
                            $composer2.startReplaceGroup(1869397800);
                            ImageVector pauseCircle = PauseCircleKt.getPauseCircle(Icons.Rounded.INSTANCE);
                            DownloadsPalette downloadsPalette3 = DownloadsPalette.INSTANCE;
                            DesktopScreenControlsKt.m968ControlChipRFMEUTM("Pausar todo", actions.getOnPauseAll(), null, pauseCircle, "P", false, DownloadsPalette.m1111getPaused0d7_KjU(), $composer2, 24582, 36);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1869550072);
                            $composer2.endReplaceGroup();
                        }
                        if (watchedCount > 0) {
                            $composer2.startReplaceGroup(1869607794);
                            ImageVector checkCircle = CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
                            DownloadsPalette downloadsPalette4 = DownloadsPalette.INSTANCE;
                            DesktopScreenControlsKt.m968ControlChipRFMEUTM("Limpiar vistos (" + watchedCount + ")", actions.getOnDeleteWatched(), null, checkCircle, "V", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24576, 36);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1869781208);
                            $composer2.endReplaceGroup();
                        }
                        if (summary.getTotal() > 0) {
                            $composer2.startReplaceGroup(1869839333);
                            ImageVector deleteSweep = DeleteSweepKt.getDeleteSweep(Icons.Rounded.INSTANCE);
                            DownloadsPalette downloadsPalette5 = DownloadsPalette.INSTANCE;
                            DesktopScreenControlsKt.m968ControlChipRFMEUTM("Eliminar todo", actions.getOnDeleteAll(), null, deleteSweep, "X", false, DownloadsPalette.m1112getFailed0d7_KjU(), $composer2, 24582, 36);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1869994488);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endNode();
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
                        Modifier modifier$iv3 = Modifier.Companion;
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 6);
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
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        TextKt.Text-Nvy7gAk("Descargas", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(44), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
                        TextKt.Text-Nvy7gAk(subtitle(summary, speed), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
                        $composer2.endNode();
                        Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                        Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv2 = horizontal;
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 6);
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
                        RowScope $this$DownloadsHero_u24lambda_u240_u242 = RowScopeInstance.INSTANCE;
                        Modifier modifierWeight$default = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u242, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ImageVector download = DownloadKt.getDownload(Icons.Rounded.INSTANCE);
                        String strValueOf = String.valueOf(summary.getActive());
                        if (summary.getQueued() > 0) {
                            str = summary.getQueued() + " en cola";
                        } else {
                            str = "Todo al día";
                        }
                        String str5 = str;
                        DownloadsPalette downloadsPalette6 = DownloadsPalette.INSTANCE;
                        m1103StatTile3f6hBDE(download, "En curso", strValueOf, str5, DownloadsPalette.m1109getRunning0d7_KjU(), modifierWeight$default, summary.getRunningProgress(), $composer2, 48, 0);
                        Modifier modifierWeight$default2 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u242, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ImageVector speed2 = SpeedKt.getSpeed(Icons.Rounded.INSTANCE);
                        if (speed.getTotal() > 0.0d) {
                            strSpeed = DownloadsFormat.INSTANCE.speed(speed.getTotal());
                        } else {
                            strSpeed = "—";
                        }
                        String str6 = strSpeed;
                        remainingSeconds = speed.getRemainingSeconds();
                        if (remainingSeconds != null) {
                            long it = remainingSeconds.longValue();
                            DownloadsFormat downloadsFormat = DownloadsFormat.INSTANCE;
                            str2 = "Termina en " + DownloadsFormat.eta(it);
                            if (str2 == null) {
                                str2 = "Sin transferencia";
                            }
                        } else {
                            str2 = "Sin transferencia";
                        }
                        m1103StatTile3f6hBDE(speed2, "Velocidad", str6, str2, ColorKt.Color(4289956095L), modifierWeight$default2, null, $composer2, 24624, 64);
                        Modifier modifierWeight$default3 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u242, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ImageVector checkCircle2 = CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
                        String strValueOf2 = String.valueOf(summary.getCompleted());
                        if (summary.getFailed() > 0) {
                            str3 = summary.getFailed() + " fallidas";
                        } else {
                            str3 = "Listas sin conexión";
                        }
                        String str7 = str3;
                        DownloadsPalette downloadsPalette7 = DownloadsPalette.INSTANCE;
                        m1103StatTile3f6hBDE(checkCircle2, "Completadas", strValueOf2, str7, DownloadsPalette.m1113getDone0d7_KjU(), modifierWeight$default3, null, $composer2, 48, 64);
                        Modifier modifierWeight$default4 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u242, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ImageVector storage = StorageKt.getStorage(Icons.Rounded.INSTANCE);
                        DownloadsFormat downloadsFormat2 = DownloadsFormat.INSTANCE;
                        String strBytes = DownloadsFormat.bytes(summary.getUsedBytes());
                        l = freeBytes;
                        if (l != null) {
                            long it2 = l.longValue();
                            DownloadsFormat downloadsFormat3 = DownloadsFormat.INSTANCE;
                            str4 = DownloadsFormat.bytes(it2) + " libres · " + summary.getTotal() + " cap.";
                            if (str4 == null) {
                                str4 = summary.getTotal() + " capítulos";
                            }
                        } else {
                            str4 = summary.getTotal() + " capítulos";
                        }
                        m1103StatTile3f6hBDE(storage, "Espacio usado", strBytes, str4, Color.Companion.getWhite-0d7_KjU(), modifierWeight$default4, null, $composer2, 24624, 64);
                        $composer2.endNode();
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Long l2 = freeBytes;
                        int i8 = watchedCount;
                        Modifier modifier2 = modifier;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return DownloadsHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 196608;
                $dirty = i6 | i7;
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        freeBytes = null;
                    }
                    if ((i & 16) != 0) {
                        watchedCount = 0;
                    }
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2064153840, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsHero (DownloadsHero.kt:60)");
                    }
                    Modifier modifierBackground$default2 = BackgroundKt.background$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279712342L)), Color.box-impl(ColorKt.Color(4278915616L))}), 0L, 0L, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
                    Brush.Companion companion2 = Brush.Companion;
                    Float fValueOf2 = Float.valueOf(1.0f);
                    DownloadsPalette downloadsPalette8 = DownloadsPalette.INSTANCE;
                    Modifier modifier$iv5 = PaddingKt.padding-VpY3zN4(BackgroundKt.background$default(modifierBackground$default2, Brush.Companion.verticalGradient-8A-3gB4$default(companion2, new Pair[]{TuplesKt.to(Float.valueOf(0.5f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(fValueOf2, Color.box-impl(DownloadsPalette.m1107getPage0d7_KjU()))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(40.0f), Dp.constructor-impl(26.0f));
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20.0f));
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
                    Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                    Modifier modifier$iv6 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, 54);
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
                    RowScope $this$DownloadsHero_u24lambda_u240_u241 = RowScopeInstance.INSTANCE;
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Volver", actions.getOnBack(), null, ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), "Esc", false, 0L, $composer2, 24582, 100);
                    SpacerKt.Spacer(RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                    if (summary.getPaused() <= 0) {
                        $composer2.startReplaceGroup(1869186504);
                        ImageVector playCircle2 = PlayCircleKt.getPlayCircle(Icons.Rounded.INSTANCE);
                        DownloadsPalette downloadsPalette9 = DownloadsPalette.INSTANCE;
                        DesktopScreenControlsKt.m968ControlChipRFMEUTM("Reanudar todo", actions.getOnResumeAll(), null, playCircle2, "R", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24582, 36);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1869186504);
                        ImageVector playCircle3 = PlayCircleKt.getPlayCircle(Icons.Rounded.INSTANCE);
                        DownloadsPalette downloadsPalette10 = DownloadsPalette.INSTANCE;
                        DesktopScreenControlsKt.m968ControlChipRFMEUTM("Reanudar todo", actions.getOnResumeAll(), null, playCircle3, "R", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24582, 36);
                        $composer2.endReplaceGroup();
                    }
                    if (summary.getActive() > 0) {
                        $composer2.startReplaceGroup(1869397800);
                        ImageVector pauseCircle2 = PauseCircleKt.getPauseCircle(Icons.Rounded.INSTANCE);
                        DownloadsPalette downloadsPalette11 = DownloadsPalette.INSTANCE;
                        DesktopScreenControlsKt.m968ControlChipRFMEUTM("Pausar todo", actions.getOnPauseAll(), null, pauseCircle2, "P", false, DownloadsPalette.m1111getPaused0d7_KjU(), $composer2, 24582, 36);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1869550072);
                        $composer2.endReplaceGroup();
                    }
                    if (watchedCount > 0) {
                        $composer2.startReplaceGroup(1869607794);
                        ImageVector checkCircle3 = CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
                        DownloadsPalette downloadsPalette12 = DownloadsPalette.INSTANCE;
                        DesktopScreenControlsKt.m968ControlChipRFMEUTM("Limpiar vistos (" + watchedCount + ")", actions.getOnDeleteWatched(), null, checkCircle3, "V", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24576, 36);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1869781208);
                        $composer2.endReplaceGroup();
                    }
                    if (summary.getTotal() > 0) {
                        $composer2.startReplaceGroup(1869839333);
                        ImageVector deleteSweep2 = DeleteSweepKt.getDeleteSweep(Icons.Rounded.INSTANCE);
                        DownloadsPalette downloadsPalette13 = DownloadsPalette.INSTANCE;
                        DesktopScreenControlsKt.m968ControlChipRFMEUTM("Eliminar todo", actions.getOnDeleteAll(), null, deleteSweep2, "X", false, DownloadsPalette.m1112getFailed0d7_KjU(), $composer2, 24582, 36);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1869994488);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
                    Modifier modifier$iv7 = Modifier.Companion;
                    Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 6);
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
                    ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk("Descargas", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(44), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
                    TextKt.Text-Nvy7gAk(subtitle(summary, speed), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
                    $composer2.endNode();
                    Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    Modifier modifier$iv8 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv4 = horizontal2;
                    Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, 6);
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
                    RowScope $this$DownloadsHero_u24lambda_u240_u243 = RowScopeInstance.INSTANCE;
                    Modifier modifierWeight$default5 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u243, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ImageVector download2 = DownloadKt.getDownload(Icons.Rounded.INSTANCE);
                    String strValueOf3 = String.valueOf(summary.getActive());
                    if (summary.getQueued() > 0) {
                        str = summary.getQueued() + " en cola";
                    } else {
                        str = "Todo al día";
                    }
                    String str8 = str;
                    DownloadsPalette downloadsPalette14 = DownloadsPalette.INSTANCE;
                    m1103StatTile3f6hBDE(download2, "En curso", strValueOf3, str8, DownloadsPalette.m1109getRunning0d7_KjU(), modifierWeight$default5, summary.getRunningProgress(), $composer2, 48, 0);
                    Modifier modifierWeight$default6 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u243, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ImageVector speed3 = SpeedKt.getSpeed(Icons.Rounded.INSTANCE);
                    if (speed.getTotal() > 0.0d) {
                        strSpeed = DownloadsFormat.INSTANCE.speed(speed.getTotal());
                    } else {
                        strSpeed = "—";
                    }
                    String str9 = strSpeed;
                    remainingSeconds = speed.getRemainingSeconds();
                    if (remainingSeconds != null) {
                        long it3 = remainingSeconds.longValue();
                        DownloadsFormat downloadsFormat4 = DownloadsFormat.INSTANCE;
                        str2 = "Termina en " + DownloadsFormat.eta(it3);
                        if (str2 == null) {
                            str2 = "Sin transferencia";
                        }
                    } else {
                        str2 = "Sin transferencia";
                    }
                    m1103StatTile3f6hBDE(speed3, "Velocidad", str9, str2, ColorKt.Color(4289956095L), modifierWeight$default6, null, $composer2, 24624, 64);
                    Modifier modifierWeight$default7 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u243, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ImageVector checkCircle4 = CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
                    String strValueOf4 = String.valueOf(summary.getCompleted());
                    if (summary.getFailed() > 0) {
                        str3 = summary.getFailed() + " fallidas";
                    } else {
                        str3 = "Listas sin conexión";
                    }
                    String str10 = str3;
                    DownloadsPalette downloadsPalette15 = DownloadsPalette.INSTANCE;
                    m1103StatTile3f6hBDE(checkCircle4, "Completadas", strValueOf4, str10, DownloadsPalette.m1113getDone0d7_KjU(), modifierWeight$default7, null, $composer2, 48, 64);
                    Modifier modifierWeight$default8 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u243, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ImageVector storage2 = StorageKt.getStorage(Icons.Rounded.INSTANCE);
                    DownloadsFormat downloadsFormat5 = DownloadsFormat.INSTANCE;
                    String strBytes2 = DownloadsFormat.bytes(summary.getUsedBytes());
                    l = freeBytes;
                    if (l != null) {
                        long it4 = l.longValue();
                        DownloadsFormat downloadsFormat6 = DownloadsFormat.INSTANCE;
                        str4 = DownloadsFormat.bytes(it4) + " libres · " + summary.getTotal() + " cap.";
                        if (str4 == null) {
                            str4 = summary.getTotal() + " capítulos";
                        }
                    } else {
                        str4 = summary.getTotal() + " capítulos";
                    }
                    m1103StatTile3f6hBDE(storage2, "Espacio usado", strBytes2, str4, Color.Companion.getWhite-0d7_KjU(), modifierWeight$default8, null, $composer2, 24624, 64);
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Long l3 = freeBytes;
                    int i9 = watchedCount;
                    Modifier modifier3 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return DownloadsHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i4 = $dirty;
            i5 = 24576;
            $dirty = i4 | i5;
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(modifier)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        freeBytes = null;
                    }
                    if ((i & 16) != 0) {
                        watchedCount = 0;
                    }
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2064153840, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsHero (DownloadsHero.kt:60)");
                    }
                    Modifier modifierBackground$default3 = BackgroundKt.background$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279712342L)), Color.box-impl(ColorKt.Color(4278915616L))}), 0L, 0L, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
                    Brush.Companion companion3 = Brush.Companion;
                    Float fValueOf3 = Float.valueOf(1.0f);
                    DownloadsPalette downloadsPalette16 = DownloadsPalette.INSTANCE;
                    Modifier modifier$iv9 = PaddingKt.padding-VpY3zN4(BackgroundKt.background$default(modifierBackground$default3, Brush.Companion.verticalGradient-8A-3gB4$default(companion3, new Pair[]{TuplesKt.to(Float.valueOf(0.5f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(fValueOf3, Color.box-impl(DownloadsPalette.m1107getPage0d7_KjU()))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(40.0f), Dp.constructor-impl(26.0f));
                    Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20.0f));
                    Alignment.Horizontal horizontalAlignment$iv5 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer2, 6);
                    int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, Integer.valueOf(compositeKeyHash$iv$iv9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                    Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                    Modifier modifier$iv10 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer2, 54);
                    int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                    RowScope $this$DownloadsHero_u24lambda_u240_u244 = RowScopeInstance.INSTANCE;
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Volver", actions.getOnBack(), null, ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), "Esc", false, 0L, $composer2, 24582, 100);
                    SpacerKt.Spacer(RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u244, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                    if (summary.getPaused() <= 0) {
                        $composer2.startReplaceGroup(1869186504);
                        ImageVector playCircle4 = PlayCircleKt.getPlayCircle(Icons.Rounded.INSTANCE);
                        DownloadsPalette downloadsPalette17 = DownloadsPalette.INSTANCE;
                        DesktopScreenControlsKt.m968ControlChipRFMEUTM("Reanudar todo", actions.getOnResumeAll(), null, playCircle4, "R", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24582, 36);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1869186504);
                        ImageVector playCircle5 = PlayCircleKt.getPlayCircle(Icons.Rounded.INSTANCE);
                        DownloadsPalette downloadsPalette18 = DownloadsPalette.INSTANCE;
                        DesktopScreenControlsKt.m968ControlChipRFMEUTM("Reanudar todo", actions.getOnResumeAll(), null, playCircle5, "R", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24582, 36);
                        $composer2.endReplaceGroup();
                    }
                    if (summary.getActive() > 0) {
                        $composer2.startReplaceGroup(1869397800);
                        ImageVector pauseCircle3 = PauseCircleKt.getPauseCircle(Icons.Rounded.INSTANCE);
                        DownloadsPalette downloadsPalette19 = DownloadsPalette.INSTANCE;
                        DesktopScreenControlsKt.m968ControlChipRFMEUTM("Pausar todo", actions.getOnPauseAll(), null, pauseCircle3, "P", false, DownloadsPalette.m1111getPaused0d7_KjU(), $composer2, 24582, 36);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1869550072);
                        $composer2.endReplaceGroup();
                    }
                    if (watchedCount > 0) {
                        $composer2.startReplaceGroup(1869607794);
                        ImageVector checkCircle5 = CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
                        DownloadsPalette downloadsPalette110 = DownloadsPalette.INSTANCE;
                        DesktopScreenControlsKt.m968ControlChipRFMEUTM("Limpiar vistos (" + watchedCount + ")", actions.getOnDeleteWatched(), null, checkCircle5, "V", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24576, 36);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1869781208);
                        $composer2.endReplaceGroup();
                    }
                    if (summary.getTotal() > 0) {
                        $composer2.startReplaceGroup(1869839333);
                        ImageVector deleteSweep3 = DeleteSweepKt.getDeleteSweep(Icons.Rounded.INSTANCE);
                        DownloadsPalette downloadsPalette111 = DownloadsPalette.INSTANCE;
                        DesktopScreenControlsKt.m968ControlChipRFMEUTM("Eliminar todo", actions.getOnDeleteAll(), null, deleteSweep3, "X", false, DownloadsPalette.m1112getFailed0d7_KjU(), $composer2, 24582, 36);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1869994488);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
                    Modifier modifier$iv11 = Modifier.Companion;
                    Alignment.Horizontal horizontalAlignment$iv6 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer2, 6);
                    int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk("Descargas", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(44), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
                    TextKt.Text-Nvy7gAk(subtitle(summary, speed), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
                    $composer2.endNode();
                    Arrangement.Horizontal horizontal3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    Modifier modifier$iv12 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv6 = horizontal3;
                    Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer2, 6);
                    int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, Integer.valueOf(compositeKeyHash$iv$iv12), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                    RowScope $this$DownloadsHero_u24lambda_u240_u245 = RowScopeInstance.INSTANCE;
                    Modifier modifierWeight$default9 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u245, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ImageVector download3 = DownloadKt.getDownload(Icons.Rounded.INSTANCE);
                    String strValueOf5 = String.valueOf(summary.getActive());
                    if (summary.getQueued() > 0) {
                        str = summary.getQueued() + " en cola";
                    } else {
                        str = "Todo al día";
                    }
                    String str11 = str;
                    DownloadsPalette downloadsPalette112 = DownloadsPalette.INSTANCE;
                    m1103StatTile3f6hBDE(download3, "En curso", strValueOf5, str11, DownloadsPalette.m1109getRunning0d7_KjU(), modifierWeight$default9, summary.getRunningProgress(), $composer2, 48, 0);
                    Modifier modifierWeight$default10 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u245, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ImageVector speed4 = SpeedKt.getSpeed(Icons.Rounded.INSTANCE);
                    if (speed.getTotal() > 0.0d) {
                        strSpeed = DownloadsFormat.INSTANCE.speed(speed.getTotal());
                    } else {
                        strSpeed = "—";
                    }
                    String str12 = strSpeed;
                    remainingSeconds = speed.getRemainingSeconds();
                    if (remainingSeconds != null) {
                        long it5 = remainingSeconds.longValue();
                        DownloadsFormat downloadsFormat7 = DownloadsFormat.INSTANCE;
                        str2 = "Termina en " + DownloadsFormat.eta(it5);
                        if (str2 == null) {
                            str2 = "Sin transferencia";
                        }
                    } else {
                        str2 = "Sin transferencia";
                    }
                    m1103StatTile3f6hBDE(speed4, "Velocidad", str12, str2, ColorKt.Color(4289956095L), modifierWeight$default10, null, $composer2, 24624, 64);
                    Modifier modifierWeight$default11 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u245, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ImageVector checkCircle6 = CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
                    String strValueOf6 = String.valueOf(summary.getCompleted());
                    if (summary.getFailed() > 0) {
                        str3 = summary.getFailed() + " fallidas";
                    } else {
                        str3 = "Listas sin conexión";
                    }
                    String str13 = str3;
                    DownloadsPalette downloadsPalette113 = DownloadsPalette.INSTANCE;
                    m1103StatTile3f6hBDE(checkCircle6, "Completadas", strValueOf6, str13, DownloadsPalette.m1113getDone0d7_KjU(), modifierWeight$default11, null, $composer2, 48, 64);
                    Modifier modifierWeight$default12 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u245, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ImageVector storage3 = StorageKt.getStorage(Icons.Rounded.INSTANCE);
                    DownloadsFormat downloadsFormat8 = DownloadsFormat.INSTANCE;
                    String strBytes3 = DownloadsFormat.bytes(summary.getUsedBytes());
                    l = freeBytes;
                    if (l != null) {
                        long it6 = l.longValue();
                        DownloadsFormat downloadsFormat9 = DownloadsFormat.INSTANCE;
                        str4 = DownloadsFormat.bytes(it6) + " libres · " + summary.getTotal() + " cap.";
                        if (str4 == null) {
                            str4 = summary.getTotal() + " capítulos";
                        }
                    } else {
                        str4 = summary.getTotal() + " capítulos";
                    }
                    m1103StatTile3f6hBDE(storage3, "Espacio usado", strBytes3, str4, Color.Companion.getWhite-0d7_KjU(), modifierWeight$default12, null, $composer2, 24624, 64);
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Long l4 = freeBytes;
                    int i10 = watchedCount;
                    Modifier modifier4 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return DownloadsHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i6 = $dirty;
            i7 = 196608;
            $dirty = i6 | i7;
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    freeBytes = null;
                }
                if ((i & 16) != 0) {
                    watchedCount = 0;
                }
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2064153840, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsHero (DownloadsHero.kt:60)");
                }
                Modifier modifierBackground$default4 = BackgroundKt.background$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279712342L)), Color.box-impl(ColorKt.Color(4278915616L))}), 0L, 0L, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
                Brush.Companion companion4 = Brush.Companion;
                Float fValueOf4 = Float.valueOf(1.0f);
                DownloadsPalette downloadsPalette114 = DownloadsPalette.INSTANCE;
                Modifier modifier$iv13 = PaddingKt.padding-VpY3zN4(BackgroundKt.background$default(modifierBackground$default4, Brush.Companion.verticalGradient-8A-3gB4$default(companion4, new Pair[]{TuplesKt.to(Float.valueOf(0.5f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(fValueOf4, Color.box-impl(DownloadsPalette.m1107getPage0d7_KjU()))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(40.0f), Dp.constructor-impl(26.0f));
                Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20.0f));
                Alignment.Horizontal horizontalAlignment$iv7 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer2, 6);
                int compositeKeyHash$iv$iv13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv13 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer2, modifier$iv13);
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
                Composer $this$Layout_u24lambda_u240$iv$iv13 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, Integer.valueOf(compositeKeyHash$iv$iv13), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv13, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                Modifier modifier$iv14 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv7, $composer2, 54);
                int compositeKeyHash$iv$iv14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifier$iv14);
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
                Composer $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, Integer.valueOf(compositeKeyHash$iv$iv14), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv14, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$DownloadsHero_u24lambda_u240_u246 = RowScopeInstance.INSTANCE;
                DesktopScreenControlsKt.m968ControlChipRFMEUTM("Volver", actions.getOnBack(), null, ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), "Esc", false, 0L, $composer2, 24582, 100);
                SpacerKt.Spacer(RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u246, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                if (summary.getPaused() <= 0) {
                    $composer2.startReplaceGroup(1869186504);
                    ImageVector playCircle6 = PlayCircleKt.getPlayCircle(Icons.Rounded.INSTANCE);
                    DownloadsPalette downloadsPalette115 = DownloadsPalette.INSTANCE;
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Reanudar todo", actions.getOnResumeAll(), null, playCircle6, "R", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24582, 36);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1869186504);
                    ImageVector playCircle7 = PlayCircleKt.getPlayCircle(Icons.Rounded.INSTANCE);
                    DownloadsPalette downloadsPalette116 = DownloadsPalette.INSTANCE;
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Reanudar todo", actions.getOnResumeAll(), null, playCircle7, "R", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24582, 36);
                    $composer2.endReplaceGroup();
                }
                if (summary.getActive() > 0) {
                    $composer2.startReplaceGroup(1869397800);
                    ImageVector pauseCircle4 = PauseCircleKt.getPauseCircle(Icons.Rounded.INSTANCE);
                    DownloadsPalette downloadsPalette117 = DownloadsPalette.INSTANCE;
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Pausar todo", actions.getOnPauseAll(), null, pauseCircle4, "P", false, DownloadsPalette.m1111getPaused0d7_KjU(), $composer2, 24582, 36);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1869550072);
                    $composer2.endReplaceGroup();
                }
                if (watchedCount > 0) {
                    $composer2.startReplaceGroup(1869607794);
                    ImageVector checkCircle7 = CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
                    DownloadsPalette downloadsPalette118 = DownloadsPalette.INSTANCE;
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Limpiar vistos (" + watchedCount + ")", actions.getOnDeleteWatched(), null, checkCircle7, "V", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24576, 36);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1869781208);
                    $composer2.endReplaceGroup();
                }
                if (summary.getTotal() > 0) {
                    $composer2.startReplaceGroup(1869839333);
                    ImageVector deleteSweep4 = DeleteSweepKt.getDeleteSweep(Icons.Rounded.INSTANCE);
                    DownloadsPalette downloadsPalette119 = DownloadsPalette.INSTANCE;
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Eliminar todo", actions.getOnDeleteAll(), null, deleteSweep4, "X", false, DownloadsPalette.m1112getFailed0d7_KjU(), $composer2, 24582, 36);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1869994488);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
                Modifier modifier$iv15 = Modifier.Companion;
                Alignment.Horizontal horizontalAlignment$iv8 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv15 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer2, 6);
                int compositeKeyHash$iv$iv15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv15 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer2, modifier$iv15);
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
                Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, Integer.valueOf(compositeKeyHash$iv$iv15), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv15, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("Descargas", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(44), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
                TextKt.Text-Nvy7gAk(subtitle(summary, speed), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
                $composer2.endNode();
                Arrangement.Horizontal horizontal4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                Modifier modifier$iv16 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv8 = horizontal4;
                Alignment.Vertical verticalAlignment$iv8 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv16 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv8, $composer2, 6);
                int compositeKeyHash$iv$iv16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv16 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer2, modifier$iv16);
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
                Composer $this$Layout_u24lambda_u240$iv$iv16 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, Integer.valueOf(compositeKeyHash$iv$iv16), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv16, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$DownloadsHero_u24lambda_u240_u247 = RowScopeInstance.INSTANCE;
                Modifier modifierWeight$default13 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u247, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ImageVector download4 = DownloadKt.getDownload(Icons.Rounded.INSTANCE);
                String strValueOf7 = String.valueOf(summary.getActive());
                if (summary.getQueued() > 0) {
                    str = summary.getQueued() + " en cola";
                } else {
                    str = "Todo al día";
                }
                String str14 = str;
                DownloadsPalette downloadsPalette1110 = DownloadsPalette.INSTANCE;
                m1103StatTile3f6hBDE(download4, "En curso", strValueOf7, str14, DownloadsPalette.m1109getRunning0d7_KjU(), modifierWeight$default13, summary.getRunningProgress(), $composer2, 48, 0);
                Modifier modifierWeight$default14 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u247, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ImageVector speed5 = SpeedKt.getSpeed(Icons.Rounded.INSTANCE);
                if (speed.getTotal() > 0.0d) {
                    strSpeed = DownloadsFormat.INSTANCE.speed(speed.getTotal());
                } else {
                    strSpeed = "—";
                }
                String str15 = strSpeed;
                remainingSeconds = speed.getRemainingSeconds();
                if (remainingSeconds != null) {
                    long it7 = remainingSeconds.longValue();
                    DownloadsFormat downloadsFormat10 = DownloadsFormat.INSTANCE;
                    str2 = "Termina en " + DownloadsFormat.eta(it7);
                    if (str2 == null) {
                        str2 = "Sin transferencia";
                    }
                } else {
                    str2 = "Sin transferencia";
                }
                m1103StatTile3f6hBDE(speed5, "Velocidad", str15, str2, ColorKt.Color(4289956095L), modifierWeight$default14, null, $composer2, 24624, 64);
                Modifier modifierWeight$default15 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u247, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ImageVector checkCircle8 = CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
                String strValueOf8 = String.valueOf(summary.getCompleted());
                if (summary.getFailed() > 0) {
                    str3 = summary.getFailed() + " fallidas";
                } else {
                    str3 = "Listas sin conexión";
                }
                String str16 = str3;
                DownloadsPalette downloadsPalette1111 = DownloadsPalette.INSTANCE;
                m1103StatTile3f6hBDE(checkCircle8, "Completadas", strValueOf8, str16, DownloadsPalette.m1113getDone0d7_KjU(), modifierWeight$default15, null, $composer2, 48, 64);
                Modifier modifierWeight$default16 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u247, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ImageVector storage4 = StorageKt.getStorage(Icons.Rounded.INSTANCE);
                DownloadsFormat downloadsFormat11 = DownloadsFormat.INSTANCE;
                String strBytes4 = DownloadsFormat.bytes(summary.getUsedBytes());
                l = freeBytes;
                if (l != null) {
                    long it8 = l.longValue();
                    DownloadsFormat downloadsFormat12 = DownloadsFormat.INSTANCE;
                    str4 = DownloadsFormat.bytes(it8) + " libres · " + summary.getTotal() + " cap.";
                    if (str4 == null) {
                        str4 = summary.getTotal() + " capítulos";
                    }
                } else {
                    str4 = summary.getTotal() + " capítulos";
                }
                m1103StatTile3f6hBDE(storage4, "Espacio usado", strBytes4, str4, Color.Companion.getWhite-0d7_KjU(), modifierWeight$default16, null, $composer2, 24624, 64);
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Long l5 = freeBytes;
                int i11 = watchedCount;
                Modifier modifier5 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return DownloadsHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i4 = $dirty;
                if ($composer2.changed(watchedCount)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(modifier)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        freeBytes = null;
                    }
                    if ((i & 16) != 0) {
                        watchedCount = 0;
                    }
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2064153840, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsHero (DownloadsHero.kt:60)");
                    }
                    Modifier modifierBackground$default5 = BackgroundKt.background$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279712342L)), Color.box-impl(ColorKt.Color(4278915616L))}), 0L, 0L, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
                    Brush.Companion companion5 = Brush.Companion;
                    Float fValueOf5 = Float.valueOf(1.0f);
                    DownloadsPalette downloadsPalette1112 = DownloadsPalette.INSTANCE;
                    Modifier modifier$iv17 = PaddingKt.padding-VpY3zN4(BackgroundKt.background$default(modifierBackground$default5, Brush.Companion.verticalGradient-8A-3gB4$default(companion5, new Pair[]{TuplesKt.to(Float.valueOf(0.5f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(fValueOf5, Color.box-impl(DownloadsPalette.m1107getPage0d7_KjU()))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(40.0f), Dp.constructor-impl(26.0f));
                    Arrangement.Vertical verticalArrangement$iv9 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20.0f));
                    Alignment.Horizontal horizontalAlignment$iv9 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv17 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv9, horizontalAlignment$iv9, $composer2, 6);
                    int compositeKeyHash$iv$iv17 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv17 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer2, modifier$iv17);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv17 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, measurePolicy$iv17, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, localMap$iv$iv17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, Integer.valueOf(compositeKeyHash$iv$iv17), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv17, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, materialized$iv$iv17, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope9 = ColumnScopeInstance.INSTANCE;
                    Alignment.Vertical verticalAlignment$iv9 = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal horizontalArrangement$iv9 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                    Modifier modifier$iv18 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv18 = RowKt.rowMeasurePolicy(horizontalArrangement$iv9, verticalAlignment$iv9, $composer2, 54);
                    int compositeKeyHash$iv$iv18 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv18 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer2, modifier$iv18);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv18 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, measurePolicy$iv18, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, localMap$iv$iv18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, Integer.valueOf(compositeKeyHash$iv$iv18), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv18, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, materialized$iv$iv18, ComposeUiNode.Companion.getSetModifier());
                    RowScope $this$DownloadsHero_u24lambda_u240_u248 = RowScopeInstance.INSTANCE;
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Volver", actions.getOnBack(), null, ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), "Esc", false, 0L, $composer2, 24582, 100);
                    SpacerKt.Spacer(RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u248, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                    if (summary.getPaused() <= 0) {
                        $composer2.startReplaceGroup(1869186504);
                        ImageVector playCircle8 = PlayCircleKt.getPlayCircle(Icons.Rounded.INSTANCE);
                        DownloadsPalette downloadsPalette1113 = DownloadsPalette.INSTANCE;
                        DesktopScreenControlsKt.m968ControlChipRFMEUTM("Reanudar todo", actions.getOnResumeAll(), null, playCircle8, "R", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24582, 36);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1869186504);
                        ImageVector playCircle9 = PlayCircleKt.getPlayCircle(Icons.Rounded.INSTANCE);
                        DownloadsPalette downloadsPalette1114 = DownloadsPalette.INSTANCE;
                        DesktopScreenControlsKt.m968ControlChipRFMEUTM("Reanudar todo", actions.getOnResumeAll(), null, playCircle9, "R", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24582, 36);
                        $composer2.endReplaceGroup();
                    }
                    if (summary.getActive() > 0) {
                        $composer2.startReplaceGroup(1869397800);
                        ImageVector pauseCircle5 = PauseCircleKt.getPauseCircle(Icons.Rounded.INSTANCE);
                        DownloadsPalette downloadsPalette1115 = DownloadsPalette.INSTANCE;
                        DesktopScreenControlsKt.m968ControlChipRFMEUTM("Pausar todo", actions.getOnPauseAll(), null, pauseCircle5, "P", false, DownloadsPalette.m1111getPaused0d7_KjU(), $composer2, 24582, 36);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1869550072);
                        $composer2.endReplaceGroup();
                    }
                    if (watchedCount > 0) {
                        $composer2.startReplaceGroup(1869607794);
                        ImageVector checkCircle9 = CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
                        DownloadsPalette downloadsPalette1116 = DownloadsPalette.INSTANCE;
                        DesktopScreenControlsKt.m968ControlChipRFMEUTM("Limpiar vistos (" + watchedCount + ")", actions.getOnDeleteWatched(), null, checkCircle9, "V", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24576, 36);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1869781208);
                        $composer2.endReplaceGroup();
                    }
                    if (summary.getTotal() > 0) {
                        $composer2.startReplaceGroup(1869839333);
                        ImageVector deleteSweep5 = DeleteSweepKt.getDeleteSweep(Icons.Rounded.INSTANCE);
                        DownloadsPalette downloadsPalette1117 = DownloadsPalette.INSTANCE;
                        DesktopScreenControlsKt.m968ControlChipRFMEUTM("Eliminar todo", actions.getOnDeleteAll(), null, deleteSweep5, "X", false, DownloadsPalette.m1112getFailed0d7_KjU(), $composer2, 24582, 36);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1869994488);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    Arrangement.Vertical verticalArrangement$iv10 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
                    Modifier modifier$iv19 = Modifier.Companion;
                    Alignment.Horizontal horizontalAlignment$iv10 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv19 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv10, horizontalAlignment$iv10, $composer2, 6);
                    int compositeKeyHash$iv$iv19 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv19 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer2, modifier$iv19);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv19 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, measurePolicy$iv19, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, localMap$iv$iv19, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, Integer.valueOf(compositeKeyHash$iv$iv19), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv19, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, materialized$iv$iv19, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope10 = ColumnScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk("Descargas", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(44), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
                    TextKt.Text-Nvy7gAk(subtitle(summary, speed), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
                    $composer2.endNode();
                    Arrangement.Horizontal horizontal5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    Modifier modifier$iv110 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv10 = horizontal5;
                    Alignment.Vertical verticalAlignment$iv10 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv10, verticalAlignment$iv10, $composer2, 6);
                    int compositeKeyHash$iv$iv110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv110 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv110);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv110 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, measurePolicy$iv110, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, localMap$iv$iv110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, Integer.valueOf(compositeKeyHash$iv$iv110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, materialized$iv$iv110, ComposeUiNode.Companion.getSetModifier());
                    RowScope $this$DownloadsHero_u24lambda_u240_u249 = RowScopeInstance.INSTANCE;
                    Modifier modifierWeight$default17 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u249, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ImageVector download5 = DownloadKt.getDownload(Icons.Rounded.INSTANCE);
                    String strValueOf9 = String.valueOf(summary.getActive());
                    if (summary.getQueued() > 0) {
                        str = summary.getQueued() + " en cola";
                    } else {
                        str = "Todo al día";
                    }
                    String str17 = str;
                    DownloadsPalette downloadsPalette1118 = DownloadsPalette.INSTANCE;
                    m1103StatTile3f6hBDE(download5, "En curso", strValueOf9, str17, DownloadsPalette.m1109getRunning0d7_KjU(), modifierWeight$default17, summary.getRunningProgress(), $composer2, 48, 0);
                    Modifier modifierWeight$default18 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u249, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ImageVector speed6 = SpeedKt.getSpeed(Icons.Rounded.INSTANCE);
                    if (speed.getTotal() > 0.0d) {
                        strSpeed = DownloadsFormat.INSTANCE.speed(speed.getTotal());
                    } else {
                        strSpeed = "—";
                    }
                    String str18 = strSpeed;
                    remainingSeconds = speed.getRemainingSeconds();
                    if (remainingSeconds != null) {
                        long it9 = remainingSeconds.longValue();
                        DownloadsFormat downloadsFormat13 = DownloadsFormat.INSTANCE;
                        str2 = "Termina en " + DownloadsFormat.eta(it9);
                        if (str2 == null) {
                            str2 = "Sin transferencia";
                        }
                    } else {
                        str2 = "Sin transferencia";
                    }
                    m1103StatTile3f6hBDE(speed6, "Velocidad", str18, str2, ColorKt.Color(4289956095L), modifierWeight$default18, null, $composer2, 24624, 64);
                    Modifier modifierWeight$default19 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u249, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ImageVector checkCircle10 = CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
                    String strValueOf10 = String.valueOf(summary.getCompleted());
                    if (summary.getFailed() > 0) {
                        str3 = summary.getFailed() + " fallidas";
                    } else {
                        str3 = "Listas sin conexión";
                    }
                    String str19 = str3;
                    DownloadsPalette downloadsPalette1119 = DownloadsPalette.INSTANCE;
                    m1103StatTile3f6hBDE(checkCircle10, "Completadas", strValueOf10, str19, DownloadsPalette.m1113getDone0d7_KjU(), modifierWeight$default19, null, $composer2, 48, 64);
                    Modifier modifierWeight$default110 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u249, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ImageVector storage5 = StorageKt.getStorage(Icons.Rounded.INSTANCE);
                    DownloadsFormat downloadsFormat14 = DownloadsFormat.INSTANCE;
                    String strBytes5 = DownloadsFormat.bytes(summary.getUsedBytes());
                    l = freeBytes;
                    if (l != null) {
                        long it10 = l.longValue();
                        DownloadsFormat downloadsFormat15 = DownloadsFormat.INSTANCE;
                        str4 = DownloadsFormat.bytes(it10) + " libres · " + summary.getTotal() + " cap.";
                        if (str4 == null) {
                            str4 = summary.getTotal() + " capítulos";
                        }
                    } else {
                        str4 = summary.getTotal() + " capítulos";
                    }
                    m1103StatTile3f6hBDE(storage5, "Espacio usado", strBytes5, str4, Color.Companion.getWhite-0d7_KjU(), modifierWeight$default110, null, $composer2, 24624, 64);
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Long l6 = freeBytes;
                    int i12 = watchedCount;
                    Modifier modifier6 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return DownloadsHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i6 = $dirty;
            i7 = 196608;
            $dirty = i6 | i7;
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    freeBytes = null;
                }
                if ((i & 16) != 0) {
                    watchedCount = 0;
                }
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2064153840, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsHero (DownloadsHero.kt:60)");
                }
                Modifier modifierBackground$default6 = BackgroundKt.background$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279712342L)), Color.box-impl(ColorKt.Color(4278915616L))}), 0L, 0L, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
                Brush.Companion companion6 = Brush.Companion;
                Float fValueOf6 = Float.valueOf(1.0f);
                DownloadsPalette downloadsPalette11110 = DownloadsPalette.INSTANCE;
                Modifier modifier$iv111 = PaddingKt.padding-VpY3zN4(BackgroundKt.background$default(modifierBackground$default6, Brush.Companion.verticalGradient-8A-3gB4$default(companion6, new Pair[]{TuplesKt.to(Float.valueOf(0.5f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(fValueOf6, Color.box-impl(DownloadsPalette.m1107getPage0d7_KjU()))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(40.0f), Dp.constructor-impl(26.0f));
                Arrangement.Vertical verticalArrangement$iv11 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20.0f));
                Alignment.Horizontal horizontalAlignment$iv11 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11, horizontalAlignment$iv11, $composer2, 6);
                int compositeKeyHash$iv$iv111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111);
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
                Composer $this$Layout_u24lambda_u240$iv$iv111 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, measurePolicy$iv111, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, localMap$iv$iv111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, Integer.valueOf(compositeKeyHash$iv$iv111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, materialized$iv$iv111, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope11 = ColumnScopeInstance.INSTANCE;
                Alignment.Vertical verticalAlignment$iv11 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontalArrangement$iv11 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                Modifier modifier$iv112 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv11, verticalAlignment$iv11, $composer2, 54);
                int compositeKeyHash$iv$iv112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv112 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv112);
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
                Composer $this$Layout_u24lambda_u240$iv$iv112 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, measurePolicy$iv112, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, localMap$iv$iv112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, Integer.valueOf(compositeKeyHash$iv$iv112), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, materialized$iv$iv112, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$DownloadsHero_u24lambda_u240_u2410 = RowScopeInstance.INSTANCE;
                DesktopScreenControlsKt.m968ControlChipRFMEUTM("Volver", actions.getOnBack(), null, ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), "Esc", false, 0L, $composer2, 24582, 100);
                SpacerKt.Spacer(RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u2410, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                if (summary.getPaused() <= 0) {
                    $composer2.startReplaceGroup(1869186504);
                    ImageVector playCircle10 = PlayCircleKt.getPlayCircle(Icons.Rounded.INSTANCE);
                    DownloadsPalette downloadsPalette11111 = DownloadsPalette.INSTANCE;
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Reanudar todo", actions.getOnResumeAll(), null, playCircle10, "R", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24582, 36);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1869186504);
                    ImageVector playCircle11 = PlayCircleKt.getPlayCircle(Icons.Rounded.INSTANCE);
                    DownloadsPalette downloadsPalette11112 = DownloadsPalette.INSTANCE;
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Reanudar todo", actions.getOnResumeAll(), null, playCircle11, "R", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24582, 36);
                    $composer2.endReplaceGroup();
                }
                if (summary.getActive() > 0) {
                    $composer2.startReplaceGroup(1869397800);
                    ImageVector pauseCircle6 = PauseCircleKt.getPauseCircle(Icons.Rounded.INSTANCE);
                    DownloadsPalette downloadsPalette11113 = DownloadsPalette.INSTANCE;
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Pausar todo", actions.getOnPauseAll(), null, pauseCircle6, "P", false, DownloadsPalette.m1111getPaused0d7_KjU(), $composer2, 24582, 36);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1869550072);
                    $composer2.endReplaceGroup();
                }
                if (watchedCount > 0) {
                    $composer2.startReplaceGroup(1869607794);
                    ImageVector checkCircle11 = CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
                    DownloadsPalette downloadsPalette11114 = DownloadsPalette.INSTANCE;
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Limpiar vistos (" + watchedCount + ")", actions.getOnDeleteWatched(), null, checkCircle11, "V", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24576, 36);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1869781208);
                    $composer2.endReplaceGroup();
                }
                if (summary.getTotal() > 0) {
                    $composer2.startReplaceGroup(1869839333);
                    ImageVector deleteSweep6 = DeleteSweepKt.getDeleteSweep(Icons.Rounded.INSTANCE);
                    DownloadsPalette downloadsPalette11115 = DownloadsPalette.INSTANCE;
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Eliminar todo", actions.getOnDeleteAll(), null, deleteSweep6, "X", false, DownloadsPalette.m1112getFailed0d7_KjU(), $composer2, 24582, 36);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1869994488);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                Arrangement.Vertical verticalArrangement$iv12 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
                Modifier modifier$iv113 = Modifier.Companion;
                Alignment.Horizontal horizontalAlignment$iv12 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv113 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv12, horizontalAlignment$iv12, $composer2, 6);
                int compositeKeyHash$iv$iv113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv113 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv113);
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
                Composer $this$Layout_u24lambda_u240$iv$iv113 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, measurePolicy$iv113, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, localMap$iv$iv113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, Integer.valueOf(compositeKeyHash$iv$iv113), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, materialized$iv$iv113, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope12 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("Descargas", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(44), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
                TextKt.Text-Nvy7gAk(subtitle(summary, speed), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
                $composer2.endNode();
                Arrangement.Horizontal horizontal6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                Modifier modifier$iv114 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv12 = horizontal6;
                Alignment.Vertical verticalAlignment$iv12 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv12, verticalAlignment$iv12, $composer2, 6);
                int compositeKeyHash$iv$iv114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv114 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv114);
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
                Composer $this$Layout_u24lambda_u240$iv$iv114 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, measurePolicy$iv114, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, localMap$iv$iv114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, Integer.valueOf(compositeKeyHash$iv$iv114), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, materialized$iv$iv114, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$DownloadsHero_u24lambda_u240_u2411 = RowScopeInstance.INSTANCE;
                Modifier modifierWeight$default111 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u2411, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ImageVector download6 = DownloadKt.getDownload(Icons.Rounded.INSTANCE);
                String strValueOf11 = String.valueOf(summary.getActive());
                if (summary.getQueued() > 0) {
                    str = summary.getQueued() + " en cola";
                } else {
                    str = "Todo al día";
                }
                String str110 = str;
                DownloadsPalette downloadsPalette11116 = DownloadsPalette.INSTANCE;
                m1103StatTile3f6hBDE(download6, "En curso", strValueOf11, str110, DownloadsPalette.m1109getRunning0d7_KjU(), modifierWeight$default111, summary.getRunningProgress(), $composer2, 48, 0);
                Modifier modifierWeight$default112 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u2411, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ImageVector speed7 = SpeedKt.getSpeed(Icons.Rounded.INSTANCE);
                if (speed.getTotal() > 0.0d) {
                    strSpeed = DownloadsFormat.INSTANCE.speed(speed.getTotal());
                } else {
                    strSpeed = "—";
                }
                String str111 = strSpeed;
                remainingSeconds = speed.getRemainingSeconds();
                if (remainingSeconds != null) {
                    long it11 = remainingSeconds.longValue();
                    DownloadsFormat downloadsFormat16 = DownloadsFormat.INSTANCE;
                    str2 = "Termina en " + DownloadsFormat.eta(it11);
                    if (str2 == null) {
                        str2 = "Sin transferencia";
                    }
                } else {
                    str2 = "Sin transferencia";
                }
                m1103StatTile3f6hBDE(speed7, "Velocidad", str111, str2, ColorKt.Color(4289956095L), modifierWeight$default112, null, $composer2, 24624, 64);
                Modifier modifierWeight$default113 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u2411, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ImageVector checkCircle12 = CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
                String strValueOf12 = String.valueOf(summary.getCompleted());
                if (summary.getFailed() > 0) {
                    str3 = summary.getFailed() + " fallidas";
                } else {
                    str3 = "Listas sin conexión";
                }
                String str112 = str3;
                DownloadsPalette downloadsPalette11117 = DownloadsPalette.INSTANCE;
                m1103StatTile3f6hBDE(checkCircle12, "Completadas", strValueOf12, str112, DownloadsPalette.m1113getDone0d7_KjU(), modifierWeight$default113, null, $composer2, 48, 64);
                Modifier modifierWeight$default114 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u2411, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ImageVector storage6 = StorageKt.getStorage(Icons.Rounded.INSTANCE);
                DownloadsFormat downloadsFormat17 = DownloadsFormat.INSTANCE;
                String strBytes6 = DownloadsFormat.bytes(summary.getUsedBytes());
                l = freeBytes;
                if (l != null) {
                    long it12 = l.longValue();
                    DownloadsFormat downloadsFormat18 = DownloadsFormat.INSTANCE;
                    str4 = DownloadsFormat.bytes(it12) + " libres · " + summary.getTotal() + " cap.";
                    if (str4 == null) {
                        str4 = summary.getTotal() + " capítulos";
                    }
                } else {
                    str4 = summary.getTotal() + " capítulos";
                }
                m1103StatTile3f6hBDE(storage6, "Espacio usado", strBytes6, str4, Color.Companion.getWhite-0d7_KjU(), modifierWeight$default114, null, $composer2, 24624, 64);
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Long l7 = freeBytes;
                int i13 = watchedCount;
                Modifier modifier7 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return DownloadsHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i4 = $dirty;
        i5 = 24576;
        $dirty = i4 | i5;
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i6 = $dirty;
                if ($composer2.changed(modifier)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    freeBytes = null;
                }
                if ((i & 16) != 0) {
                    watchedCount = 0;
                }
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2064153840, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsHero (DownloadsHero.kt:60)");
                }
                Modifier modifierBackground$default7 = BackgroundKt.background$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279712342L)), Color.box-impl(ColorKt.Color(4278915616L))}), 0L, 0L, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
                Brush.Companion companion7 = Brush.Companion;
                Float fValueOf7 = Float.valueOf(1.0f);
                DownloadsPalette downloadsPalette11118 = DownloadsPalette.INSTANCE;
                Modifier modifier$iv115 = PaddingKt.padding-VpY3zN4(BackgroundKt.background$default(modifierBackground$default7, Brush.Companion.verticalGradient-8A-3gB4$default(companion7, new Pair[]{TuplesKt.to(Float.valueOf(0.5f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(fValueOf7, Color.box-impl(DownloadsPalette.m1107getPage0d7_KjU()))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(40.0f), Dp.constructor-impl(26.0f));
                Arrangement.Vertical verticalArrangement$iv13 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20.0f));
                Alignment.Horizontal horizontalAlignment$iv13 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv115 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv13, horizontalAlignment$iv13, $composer2, 6);
                int compositeKeyHash$iv$iv115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv115 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv115);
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
                Composer $this$Layout_u24lambda_u240$iv$iv115 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, measurePolicy$iv115, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, localMap$iv$iv115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, Integer.valueOf(compositeKeyHash$iv$iv115), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv115, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, materialized$iv$iv115, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope13 = ColumnScopeInstance.INSTANCE;
                Alignment.Vertical verticalAlignment$iv13 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontalArrangement$iv13 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                Modifier modifier$iv116 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv116 = RowKt.rowMeasurePolicy(horizontalArrangement$iv13, verticalAlignment$iv13, $composer2, 54);
                int compositeKeyHash$iv$iv116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv116 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv116);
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
                Composer $this$Layout_u24lambda_u240$iv$iv116 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, measurePolicy$iv116, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, localMap$iv$iv116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, Integer.valueOf(compositeKeyHash$iv$iv116), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv116, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, materialized$iv$iv116, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$DownloadsHero_u24lambda_u240_u2412 = RowScopeInstance.INSTANCE;
                DesktopScreenControlsKt.m968ControlChipRFMEUTM("Volver", actions.getOnBack(), null, ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), "Esc", false, 0L, $composer2, 24582, 100);
                SpacerKt.Spacer(RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u2412, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                if (summary.getPaused() <= 0) {
                    $composer2.startReplaceGroup(1869186504);
                    ImageVector playCircle12 = PlayCircleKt.getPlayCircle(Icons.Rounded.INSTANCE);
                    DownloadsPalette downloadsPalette11119 = DownloadsPalette.INSTANCE;
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Reanudar todo", actions.getOnResumeAll(), null, playCircle12, "R", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24582, 36);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1869186504);
                    ImageVector playCircle13 = PlayCircleKt.getPlayCircle(Icons.Rounded.INSTANCE);
                    DownloadsPalette downloadsPalette111110 = DownloadsPalette.INSTANCE;
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Reanudar todo", actions.getOnResumeAll(), null, playCircle13, "R", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24582, 36);
                    $composer2.endReplaceGroup();
                }
                if (summary.getActive() > 0) {
                    $composer2.startReplaceGroup(1869397800);
                    ImageVector pauseCircle7 = PauseCircleKt.getPauseCircle(Icons.Rounded.INSTANCE);
                    DownloadsPalette downloadsPalette111111 = DownloadsPalette.INSTANCE;
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Pausar todo", actions.getOnPauseAll(), null, pauseCircle7, "P", false, DownloadsPalette.m1111getPaused0d7_KjU(), $composer2, 24582, 36);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1869550072);
                    $composer2.endReplaceGroup();
                }
                if (watchedCount > 0) {
                    $composer2.startReplaceGroup(1869607794);
                    ImageVector checkCircle13 = CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
                    DownloadsPalette downloadsPalette111112 = DownloadsPalette.INSTANCE;
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Limpiar vistos (" + watchedCount + ")", actions.getOnDeleteWatched(), null, checkCircle13, "V", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24576, 36);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1869781208);
                    $composer2.endReplaceGroup();
                }
                if (summary.getTotal() > 0) {
                    $composer2.startReplaceGroup(1869839333);
                    ImageVector deleteSweep7 = DeleteSweepKt.getDeleteSweep(Icons.Rounded.INSTANCE);
                    DownloadsPalette downloadsPalette111113 = DownloadsPalette.INSTANCE;
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Eliminar todo", actions.getOnDeleteAll(), null, deleteSweep7, "X", false, DownloadsPalette.m1112getFailed0d7_KjU(), $composer2, 24582, 36);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1869994488);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                Arrangement.Vertical verticalArrangement$iv14 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
                Modifier modifier$iv117 = Modifier.Companion;
                Alignment.Horizontal horizontalAlignment$iv14 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv117 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv14, horizontalAlignment$iv14, $composer2, 6);
                int compositeKeyHash$iv$iv117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv117 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv117);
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
                Composer $this$Layout_u24lambda_u240$iv$iv117 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, measurePolicy$iv117, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, localMap$iv$iv117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, Integer.valueOf(compositeKeyHash$iv$iv117), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv117, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, materialized$iv$iv117, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope14 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("Descargas", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(44), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
                TextKt.Text-Nvy7gAk(subtitle(summary, speed), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
                $composer2.endNode();
                Arrangement.Horizontal horizontal7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                Modifier modifier$iv118 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv14 = horizontal7;
                Alignment.Vertical verticalAlignment$iv14 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv118 = RowKt.rowMeasurePolicy(horizontalArrangement$iv14, verticalAlignment$iv14, $composer2, 6);
                int compositeKeyHash$iv$iv118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv118 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv118);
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
                Composer $this$Layout_u24lambda_u240$iv$iv118 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, measurePolicy$iv118, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, localMap$iv$iv118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, Integer.valueOf(compositeKeyHash$iv$iv118), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv118, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, materialized$iv$iv118, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$DownloadsHero_u24lambda_u240_u2413 = RowScopeInstance.INSTANCE;
                Modifier modifierWeight$default115 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u2413, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ImageVector download7 = DownloadKt.getDownload(Icons.Rounded.INSTANCE);
                String strValueOf13 = String.valueOf(summary.getActive());
                if (summary.getQueued() > 0) {
                    str = summary.getQueued() + " en cola";
                } else {
                    str = "Todo al día";
                }
                String str113 = str;
                DownloadsPalette downloadsPalette111114 = DownloadsPalette.INSTANCE;
                m1103StatTile3f6hBDE(download7, "En curso", strValueOf13, str113, DownloadsPalette.m1109getRunning0d7_KjU(), modifierWeight$default115, summary.getRunningProgress(), $composer2, 48, 0);
                Modifier modifierWeight$default116 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u2413, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ImageVector speed8 = SpeedKt.getSpeed(Icons.Rounded.INSTANCE);
                if (speed.getTotal() > 0.0d) {
                    strSpeed = DownloadsFormat.INSTANCE.speed(speed.getTotal());
                } else {
                    strSpeed = "—";
                }
                String str114 = strSpeed;
                remainingSeconds = speed.getRemainingSeconds();
                if (remainingSeconds != null) {
                    long it13 = remainingSeconds.longValue();
                    DownloadsFormat downloadsFormat19 = DownloadsFormat.INSTANCE;
                    str2 = "Termina en " + DownloadsFormat.eta(it13);
                    if (str2 == null) {
                        str2 = "Sin transferencia";
                    }
                } else {
                    str2 = "Sin transferencia";
                }
                m1103StatTile3f6hBDE(speed8, "Velocidad", str114, str2, ColorKt.Color(4289956095L), modifierWeight$default116, null, $composer2, 24624, 64);
                Modifier modifierWeight$default117 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u2413, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ImageVector checkCircle14 = CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
                String strValueOf14 = String.valueOf(summary.getCompleted());
                if (summary.getFailed() > 0) {
                    str3 = summary.getFailed() + " fallidas";
                } else {
                    str3 = "Listas sin conexión";
                }
                String str115 = str3;
                DownloadsPalette downloadsPalette111115 = DownloadsPalette.INSTANCE;
                m1103StatTile3f6hBDE(checkCircle14, "Completadas", strValueOf14, str115, DownloadsPalette.m1113getDone0d7_KjU(), modifierWeight$default117, null, $composer2, 48, 64);
                Modifier modifierWeight$default118 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u2413, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ImageVector storage7 = StorageKt.getStorage(Icons.Rounded.INSTANCE);
                DownloadsFormat downloadsFormat110 = DownloadsFormat.INSTANCE;
                String strBytes7 = DownloadsFormat.bytes(summary.getUsedBytes());
                l = freeBytes;
                if (l != null) {
                    long it14 = l.longValue();
                    DownloadsFormat downloadsFormat111 = DownloadsFormat.INSTANCE;
                    str4 = DownloadsFormat.bytes(it14) + " libres · " + summary.getTotal() + " cap.";
                    if (str4 == null) {
                        str4 = summary.getTotal() + " capítulos";
                    }
                } else {
                    str4 = summary.getTotal() + " capítulos";
                }
                m1103StatTile3f6hBDE(storage7, "Espacio usado", strBytes7, str4, Color.Companion.getWhite-0d7_KjU(), modifierWeight$default118, null, $composer2, 24624, 64);
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Long l8 = freeBytes;
                int i14 = watchedCount;
                Modifier modifier8 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return DownloadsHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i6 = $dirty;
        i7 = 196608;
        $dirty = i6 | i7;
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 8) != 0) {
                freeBytes = null;
            }
            if ((i & 16) != 0) {
                watchedCount = 0;
            }
            if ((i & 32) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2064153840, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsHero (DownloadsHero.kt:60)");
            }
            Modifier modifierBackground$default8 = BackgroundKt.background$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279712342L)), Color.box-impl(ColorKt.Color(4278915616L))}), 0L, 0L, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
            Brush.Companion companion8 = Brush.Companion;
            Float fValueOf8 = Float.valueOf(1.0f);
            DownloadsPalette downloadsPalette111116 = DownloadsPalette.INSTANCE;
            Modifier modifier$iv119 = PaddingKt.padding-VpY3zN4(BackgroundKt.background$default(modifierBackground$default8, Brush.Companion.verticalGradient-8A-3gB4$default(companion8, new Pair[]{TuplesKt.to(Float.valueOf(0.5f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(fValueOf8, Color.box-impl(DownloadsPalette.m1107getPage0d7_KjU()))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(40.0f), Dp.constructor-impl(26.0f));
            Arrangement.Vertical verticalArrangement$iv15 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20.0f));
            Alignment.Horizontal horizontalAlignment$iv15 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv119 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv15, horizontalAlignment$iv15, $composer2, 6);
            int compositeKeyHash$iv$iv119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv119 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv119 = ComposedModifierKt.materializeModifier($composer2, modifier$iv119);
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
            Composer $this$Layout_u24lambda_u240$iv$iv119 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, measurePolicy$iv119, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, localMap$iv$iv119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, Integer.valueOf(compositeKeyHash$iv$iv119), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv119, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, materialized$iv$iv119, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope15 = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical verticalAlignment$iv15 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv15 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Modifier modifier$iv1110 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv1110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv15, verticalAlignment$iv15, $composer2, 54);
            int compositeKeyHash$iv$iv1110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv1110 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1110);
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
            Composer $this$Layout_u24lambda_u240$iv$iv1110 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, measurePolicy$iv1110, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, localMap$iv$iv1110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, Integer.valueOf(compositeKeyHash$iv$iv1110), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, materialized$iv$iv1110, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$DownloadsHero_u24lambda_u240_u2414 = RowScopeInstance.INSTANCE;
            DesktopScreenControlsKt.m968ControlChipRFMEUTM("Volver", actions.getOnBack(), null, ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), "Esc", false, 0L, $composer2, 24582, 100);
            SpacerKt.Spacer(RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u2414, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
            if (summary.getPaused() <= 0) {
                $composer2.startReplaceGroup(1869186504);
                ImageVector playCircle14 = PlayCircleKt.getPlayCircle(Icons.Rounded.INSTANCE);
                DownloadsPalette downloadsPalette111117 = DownloadsPalette.INSTANCE;
                DesktopScreenControlsKt.m968ControlChipRFMEUTM("Reanudar todo", actions.getOnResumeAll(), null, playCircle14, "R", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24582, 36);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1869186504);
                ImageVector playCircle15 = PlayCircleKt.getPlayCircle(Icons.Rounded.INSTANCE);
                DownloadsPalette downloadsPalette111118 = DownloadsPalette.INSTANCE;
                DesktopScreenControlsKt.m968ControlChipRFMEUTM("Reanudar todo", actions.getOnResumeAll(), null, playCircle15, "R", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24582, 36);
                $composer2.endReplaceGroup();
            }
            if (summary.getActive() > 0) {
                $composer2.startReplaceGroup(1869397800);
                ImageVector pauseCircle8 = PauseCircleKt.getPauseCircle(Icons.Rounded.INSTANCE);
                DownloadsPalette downloadsPalette111119 = DownloadsPalette.INSTANCE;
                DesktopScreenControlsKt.m968ControlChipRFMEUTM("Pausar todo", actions.getOnPauseAll(), null, pauseCircle8, "P", false, DownloadsPalette.m1111getPaused0d7_KjU(), $composer2, 24582, 36);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1869550072);
                $composer2.endReplaceGroup();
            }
            if (watchedCount > 0) {
                $composer2.startReplaceGroup(1869607794);
                ImageVector checkCircle15 = CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
                DownloadsPalette downloadsPalette1111110 = DownloadsPalette.INSTANCE;
                DesktopScreenControlsKt.m968ControlChipRFMEUTM("Limpiar vistos (" + watchedCount + ")", actions.getOnDeleteWatched(), null, checkCircle15, "V", false, DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 24576, 36);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1869781208);
                $composer2.endReplaceGroup();
            }
            if (summary.getTotal() > 0) {
                $composer2.startReplaceGroup(1869839333);
                ImageVector deleteSweep8 = DeleteSweepKt.getDeleteSweep(Icons.Rounded.INSTANCE);
                DownloadsPalette downloadsPalette1111111 = DownloadsPalette.INSTANCE;
                DesktopScreenControlsKt.m968ControlChipRFMEUTM("Eliminar todo", actions.getOnDeleteAll(), null, deleteSweep8, "X", false, DownloadsPalette.m1112getFailed0d7_KjU(), $composer2, 24582, 36);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1869994488);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            Arrangement.Vertical verticalArrangement$iv16 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
            Modifier modifier$iv1111 = Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv16 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv1111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv16, horizontalAlignment$iv16, $composer2, 6);
            int compositeKeyHash$iv$iv1111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv1111 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111);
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
            Composer $this$Layout_u24lambda_u240$iv$iv1111 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, measurePolicy$iv1111, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, localMap$iv$iv1111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, Integer.valueOf(compositeKeyHash$iv$iv1111), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, materialized$iv$iv1111, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope16 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Descargas", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(44), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
            TextKt.Text-Nvy7gAk(subtitle(summary, speed), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
            $composer2.endNode();
            Arrangement.Horizontal horizontal8 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
            Modifier modifier$iv1112 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv16 = horizontal8;
            Alignment.Vertical verticalAlignment$iv16 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv1112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv16, verticalAlignment$iv16, $composer2, 6);
            int compositeKeyHash$iv$iv1112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv1112 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1112);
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
            Composer $this$Layout_u24lambda_u240$iv$iv1112 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, measurePolicy$iv1112, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, localMap$iv$iv1112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, Integer.valueOf(compositeKeyHash$iv$iv1112), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, materialized$iv$iv1112, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$DownloadsHero_u24lambda_u240_u2415 = RowScopeInstance.INSTANCE;
            Modifier modifierWeight$default119 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u2415, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ImageVector download8 = DownloadKt.getDownload(Icons.Rounded.INSTANCE);
            String strValueOf15 = String.valueOf(summary.getActive());
            if (summary.getQueued() > 0) {
                str = summary.getQueued() + " en cola";
            } else {
                str = "Todo al día";
            }
            String str116 = str;
            DownloadsPalette downloadsPalette1111112 = DownloadsPalette.INSTANCE;
            m1103StatTile3f6hBDE(download8, "En curso", strValueOf15, str116, DownloadsPalette.m1109getRunning0d7_KjU(), modifierWeight$default119, summary.getRunningProgress(), $composer2, 48, 0);
            Modifier modifierWeight$default1110 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u2415, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ImageVector speed9 = SpeedKt.getSpeed(Icons.Rounded.INSTANCE);
            if (speed.getTotal() > 0.0d) {
                strSpeed = DownloadsFormat.INSTANCE.speed(speed.getTotal());
            } else {
                strSpeed = "—";
            }
            String str117 = strSpeed;
            remainingSeconds = speed.getRemainingSeconds();
            if (remainingSeconds != null) {
                long it15 = remainingSeconds.longValue();
                DownloadsFormat downloadsFormat112 = DownloadsFormat.INSTANCE;
                str2 = "Termina en " + DownloadsFormat.eta(it15);
                if (str2 == null) {
                    str2 = "Sin transferencia";
                }
            } else {
                str2 = "Sin transferencia";
            }
            m1103StatTile3f6hBDE(speed9, "Velocidad", str117, str2, ColorKt.Color(4289956095L), modifierWeight$default1110, null, $composer2, 24624, 64);
            Modifier modifierWeight$default1111 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u2415, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ImageVector checkCircle16 = CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
            String strValueOf16 = String.valueOf(summary.getCompleted());
            if (summary.getFailed() > 0) {
                str3 = summary.getFailed() + " fallidas";
            } else {
                str3 = "Listas sin conexión";
            }
            String str118 = str3;
            DownloadsPalette downloadsPalette1111113 = DownloadsPalette.INSTANCE;
            m1103StatTile3f6hBDE(checkCircle16, "Completadas", strValueOf16, str118, DownloadsPalette.m1113getDone0d7_KjU(), modifierWeight$default1111, null, $composer2, 48, 64);
            Modifier modifierWeight$default1112 = RowScope.weight$default($this$DownloadsHero_u24lambda_u240_u2415, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ImageVector storage8 = StorageKt.getStorage(Icons.Rounded.INSTANCE);
            DownloadsFormat downloadsFormat113 = DownloadsFormat.INSTANCE;
            String strBytes8 = DownloadsFormat.bytes(summary.getUsedBytes());
            l = freeBytes;
            if (l != null) {
                long it16 = l.longValue();
                DownloadsFormat downloadsFormat114 = DownloadsFormat.INSTANCE;
                str4 = DownloadsFormat.bytes(it16) + " libres · " + summary.getTotal() + " cap.";
                if (str4 == null) {
                    str4 = summary.getTotal() + " capítulos";
                }
            } else {
                str4 = summary.getTotal() + " capítulos";
            }
            m1103StatTile3f6hBDE(storage8, "Espacio usado", strBytes8, str4, Color.Companion.getWhite-0d7_KjU(), modifierWeight$default1112, null, $composer2, 24624, 64);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Long l9 = freeBytes;
            int i15 = watchedCount;
            Modifier modifier9 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return DownloadsHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0644  */
    /* JADX WARN: Code duplicated, block: B:104:0x0658  */
    /* JADX WARN: Code duplicated, block: B:105:0x0664  */
    /* JADX WARN: Code duplicated, block: B:107:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:111:0x0730  */
    /* JADX WARN: Code duplicated, block: B:114:0x0742  */
    /* JADX WARN: Code duplicated, block: B:117:0x075c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:54:0x0106  */
    /* JADX WARN: Code duplicated, block: B:55:0x010b  */
    /* JADX WARN: Code duplicated, block: B:59:0x011c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0120  */
    /* JADX WARN: Code duplicated, block: B:63:0x012d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0135  */
    /* JADX WARN: Code duplicated, block: B:68:0x0145  */
    /* JADX WARN: Code duplicated, block: B:71:0x014e  */
    /* JADX WARN: Code duplicated, block: B:74:0x015e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0164  */
    /* JADX WARN: Code duplicated, block: B:78:0x0247  */
    /* JADX WARN: Code duplicated, block: B:81:0x025b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0267  */
    /* JADX WARN: Code duplicated, block: B:85:0x0336  */
    /* JADX WARN: Code duplicated, block: B:88:0x034a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0356  */
    /* JADX WARN: Code duplicated, block: B:92:0x0434  */
    /* JADX WARN: Code duplicated, block: B:95:0x0448  */
    /* JADX WARN: Code duplicated, block: B:96:0x0454  */
    /* JADX WARN: Code duplicated, block: B:99:0x05b0  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 2014559749, startOffset = 6153, endOffset = 7886)
    @Composable
    /* JADX INFO: renamed from: StatTile-3f6hBDE, reason: not valid java name */
    private static final void m1103StatTile3f6hBDE(ImageVector icon, String label, String value, String note, long accent, Modifier modifier, Float progress, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Float f;
        float fFloatValue;
        State animated$delegate;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Composer $composer2 = $composer.startRestartGroup(2014559749);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(value) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(note) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(accent) ? 16384 : 8192;
        }
        if ((i & 32) == 0) {
            if (($changed & 196608) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 131072 : 65536;
            }
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(progress)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                }
                if (($dirty & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        progress = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2014559749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.StatTile (DownloadsHero.kt:137)");
                    }
                    f = progress;
                    if (f != null) {
                        fFloatValue = f.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    animated$delegate = AnimateAsStateKt.animateFloatAsState(fFloatValue, AnimationSpecKt.tween$default(500, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "heroProgress", (Function1) null, $composer2, 3072, 20);
                    Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f))), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.32f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f))), Dp.constructor-impl(18.0f), Dp.constructor-impl(16.0f));
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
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
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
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
                    Modifier modifier$iv3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(26.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(accent, 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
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
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(15.0f)), accent, $composer2, 432 | (14 & $dirty) | (7168 & ($dirty >> 3)), 0);
                    $composer2.endNode();
                    String upperCase = label.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    TextKt.Text-Nvy7gAk(upperCase, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1.4d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102261120, 0, 261802);
                    $composer2.endNode();
                    TextKt.Text-Nvy7gAk(value, (Modifier) null, accent, (TextAutoSize) null, TextUnitKt.getSp(28), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & ($dirty >> 6)) | (896 & ($dirty >> 6)), 24576, 245674);
                    TextKt.Text-Nvy7gAk(note, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & ($dirty >> 9)), 24576, 245738);
                    if (progress != null) {
                        $composer2.startReplaceGroup(-715952270);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-716211647);
                        Modifier modifier$iv4 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                        MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                        BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), RangesKt.coerceIn(StatTile_3f6hBDE$lambda$0(animated$delegate), 0.03f, 1.0f)), accent, (Shape) null, 2, (Object) null), $composer2, 0);
                        $composer2.endNode();
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier2 = modifier;
                    Float f2 = progress;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return StatTile_3f6hBDE$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i4 = $dirty;
            i5 = 1572864;
            $dirty = i4 | i5;
            if (($dirty & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 64) != 0) {
                    progress = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2014559749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.StatTile (DownloadsHero.kt:137)");
                }
                f = progress;
                if (f != null) {
                    fFloatValue = f.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                animated$delegate = AnimateAsStateKt.animateFloatAsState(fFloatValue, AnimationSpecKt.tween$default(500, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "heroProgress", (Function1) null, $composer2, 3072, 20);
                Modifier modifier$iv5 = PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f))), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.32f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f))), Dp.constructor-impl(18.0f), Dp.constructor-impl(16.0f));
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 6);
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
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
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
                Modifier modifier$iv7 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(26.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(accent, 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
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
                BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(15.0f)), accent, $composer2, 432 | (14 & $dirty) | (7168 & ($dirty >> 3)), 0);
                $composer2.endNode();
                String upperCase2 = label.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                TextKt.Text-Nvy7gAk(upperCase2, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1.4d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102261120, 0, 261802);
                $composer2.endNode();
                TextKt.Text-Nvy7gAk(value, (Modifier) null, accent, (TextAutoSize) null, TextUnitKt.getSp(28), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & ($dirty >> 6)) | (896 & ($dirty >> 6)), 24576, 245674);
                TextKt.Text-Nvy7gAk(note, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & ($dirty >> 9)), 24576, 245738);
                if (progress != null) {
                    $composer2.startReplaceGroup(-715952270);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-716211647);
                    Modifier modifier$iv8 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                    MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                    BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), RangesKt.coerceIn(StatTile_3f6hBDE$lambda$0(animated$delegate), 0.03f, 1.0f)), accent, (Shape) null, 2, (Object) null), $composer2, 0);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                Float f3 = progress;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return StatTile_3f6hBDE$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i2 = $dirty;
        i3 = 196608;
        $dirty = i2 | i3;
        if ((i & 64) != 0) {
            if (($changed & 1572864) == 0) {
                i4 = $dirty;
                if ($composer2.changed(progress)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
            }
            if (($dirty & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 64) != 0) {
                    progress = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2014559749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.StatTile (DownloadsHero.kt:137)");
                }
                f = progress;
                if (f != null) {
                    fFloatValue = f.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                animated$delegate = AnimateAsStateKt.animateFloatAsState(fFloatValue, AnimationSpecKt.tween$default(500, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "heroProgress", (Function1) null, $composer2, 3072, 20);
                Modifier modifier$iv9 = PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f))), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.32f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f))), Dp.constructor-impl(18.0f), Dp.constructor-impl(16.0f));
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, 6);
                int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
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
                Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, Integer.valueOf(compositeKeyHash$iv$iv9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv10 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, 54);
                int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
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
                Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                Modifier modifier$iv11 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(26.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(accent, 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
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
                Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(15.0f)), accent, $composer2, 432 | (14 & $dirty) | (7168 & ($dirty >> 3)), 0);
                $composer2.endNode();
                String upperCase3 = label.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                TextKt.Text-Nvy7gAk(upperCase3, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1.4d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102261120, 0, 261802);
                $composer2.endNode();
                TextKt.Text-Nvy7gAk(value, (Modifier) null, accent, (TextAutoSize) null, TextUnitKt.getSp(28), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & ($dirty >> 6)) | (896 & ($dirty >> 6)), 24576, 245674);
                TextKt.Text-Nvy7gAk(note, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & ($dirty >> 9)), 24576, 245738);
                if (progress != null) {
                    $composer2.startReplaceGroup(-715952270);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-716211647);
                    Modifier modifier$iv12 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                    MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, Integer.valueOf(compositeKeyHash$iv$iv12), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), RangesKt.coerceIn(StatTile_3f6hBDE$lambda$0(animated$delegate), 0.03f, 1.0f)), accent, (Shape) null, 2, (Object) null), $composer2, 0);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                Float f4 = progress;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return StatTile_3f6hBDE$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i4 = $dirty;
        i5 = 1572864;
        $dirty = i4 | i5;
        if (($dirty & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 32) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 64) != 0) {
                progress = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2014559749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.StatTile (DownloadsHero.kt:137)");
            }
            f = progress;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            animated$delegate = AnimateAsStateKt.animateFloatAsState(fFloatValue, AnimationSpecKt.tween$default(500, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "heroProgress", (Function1) null, $composer2, 3072, 20);
            Modifier modifier$iv13 = PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f))), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.32f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f))), Dp.constructor-impl(18.0f), Dp.constructor-impl(16.0f));
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 6);
            int compositeKeyHash$iv$iv13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv13 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer2, modifier$iv13);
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
            Composer $this$Layout_u24lambda_u240$iv$iv13 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, Integer.valueOf(compositeKeyHash$iv$iv13), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv13, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv14 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, 54);
            int compositeKeyHash$iv$iv14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifier$iv14);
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
            Composer $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, Integer.valueOf(compositeKeyHash$iv$iv14), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv14, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope4 = RowScopeInstance.INSTANCE;
            Modifier modifier$iv15 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(26.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(accent, 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv15 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
            int compositeKeyHash$iv$iv15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv15 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer2, modifier$iv15);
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
            Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, Integer.valueOf(compositeKeyHash$iv$iv15), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv15, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope7 = BoxScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(15.0f)), accent, $composer2, 432 | (14 & $dirty) | (7168 & ($dirty >> 3)), 0);
            $composer2.endNode();
            String upperCase4 = label.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
            TextKt.Text-Nvy7gAk(upperCase4, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1.4d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102261120, 0, 261802);
            $composer2.endNode();
            TextKt.Text-Nvy7gAk(value, (Modifier) null, accent, (TextAutoSize) null, TextUnitKt.getSp(28), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & ($dirty >> 6)) | (896 & ($dirty >> 6)), 24576, 245674);
            TextKt.Text-Nvy7gAk(note, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & ($dirty >> 9)), 24576, 245738);
            if (progress != null) {
                $composer2.startReplaceGroup(-715952270);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-716211647);
                Modifier modifier$iv16 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                MeasurePolicy measurePolicy$iv16 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv16 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer2, modifier$iv16);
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
                Composer $this$Layout_u24lambda_u240$iv$iv16 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, Integer.valueOf(compositeKeyHash$iv$iv16), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv16, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope8 = BoxScopeInstance.INSTANCE;
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), RangesKt.coerceIn(StatTile_3f6hBDE$lambda$0(animated$delegate), 0.03f, 1.0f)), accent, (Shape) null, 2, (Object) null), $composer2, 0);
                $composer2.endNode();
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            Float f5 = progress;
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return StatTile_3f6hBDE$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
    }

    private static final float StatTile_3f6hBDE$lambda$0(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static /* synthetic */ String subtitle$default$5d9e9c9e(DownloadsSummary downloadsSummary, SpeedSnapshot speedSnapshot, int i) {
        if ((i & 2) != 0) {
            SpeedSnapshot.Companion companion = SpeedSnapshot.INSTANCE;
            speedSnapshot = SpeedSnapshot.Companion.getEmpty();
        }
        return subtitle(downloadsSummary, speedSnapshot);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005b A[PHI: r0 r1
  0x005b: PHI (r0v22 int) = (r0v21 int), (r0v29 int) binds: [B:11:0x0039, B:13:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x005b: PHI (r1v7 java.lang.String) = (r1v6 java.lang.String), (r1v9 java.lang.String) binds: [B:11:0x0039, B:13:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    private static String subtitle(DownloadsSummary summary, SpeedSnapshot speed) {
        String str;
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(speed, "speed");
        if (summary.getTotal() == 0) {
            return "Aquí verás tus capítulos para ver sin conexión";
        }
        if (summary.getActive() > 0 && speed.getTotal() > 0.0d) {
            int active = summary.getActive();
            String strSpeed = DownloadsFormat.INSTANCE.speed(speed.getTotal());
            Long remainingSeconds = speed.getRemainingSeconds();
            if (remainingSeconds != null) {
                long it = remainingSeconds.longValue();
                DownloadsFormat downloadsFormat = DownloadsFormat.INSTANCE;
                active = active;
                strSpeed = strSpeed;
                str = " · faltan " + DownloadsFormat.eta(it);
                if (str == null) {
                    str = "";
                }
            } else {
                str = "";
            }
            return active + " en curso a " + strSpeed + str;
        }
        if (summary.getActive() > 0) {
            return summary.getActive() + " en curso · " + summary.getCompleted() + " listas para ver sin conexión";
        }
        return summary.getCompleted() > 0 ? summary.getCompleted() + " capítulos listos para ver sin conexión" : "Nada descargándose ahora mismo";
    }
}
