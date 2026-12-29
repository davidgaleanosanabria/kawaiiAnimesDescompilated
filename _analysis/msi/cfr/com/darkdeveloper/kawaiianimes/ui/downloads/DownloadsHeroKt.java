/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.core.AnimateAsStateKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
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
 *  androidx.compose.material.icons.Icons$AutoMirrored$Rounded
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.automirrored.rounded.ArrowBackKt
 *  androidx.compose.material.icons.rounded.CheckCircleKt
 *  androidx.compose.material.icons.rounded.DeleteSweepKt
 *  androidx.compose.material.icons.rounded.DownloadKt
 *  androidx.compose.material.icons.rounded.PauseCircleKt
 *  androidx.compose.material.icons.rounded.PlayCircleKt
 *  androidx.compose.material.icons.rounded.SpeedKt
 *  androidx.compose.material.icons.rounded.StorageKt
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
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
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
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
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
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenControlsKt;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsFormat;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsPalette;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsSummary;
import com.darkdeveloper.kawaiianimes.ui.downloads.HeroActions;
import com.darkdeveloper.kawaiianimes.ui.downloads.SpeedSnapshot;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\u001aW\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0001b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u00a2\u0006\u0002\u0010\u000e\u001a_\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0003b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u00a2\u0006\u0004\b\u001e\u0010\u001f\u001a\u001a\u0010 \u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0000\u00a8\u0006!\u00b2\u0006\n\u0010\"\u001a\u00020\u001dX\u008a\u0084\u0002"}, d2={"DownloadsHero", "", "summary", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;", "speed", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot;", "actions", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/HeroActions;", "freeBytes", "", "watchedCount", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot;Lcom/darkdeveloper/kawaiianimes/ui/downloads/HeroActions;Ljava/lang/Long;ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "StatTile", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "", "value", "note", "accent", "Landroidx/compose/ui/graphics/Color;", "progress", "", "StatTile-3f6hBDE", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLandroidx/compose/ui/Modifier;Ljava/lang/Float;Landroidx/compose/runtime/Composer;II)V", "subtitle", "KawaiiAnimesKMP:composeApp", "animated"})
@SourceDebugExtension(value={"SMAP\nDownloadsHero.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsHero.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsHeroKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,174:1\n142#2:175\n142#2:176\n142#2:208\n142#2:246\n142#2:284\n142#2:325\n142#2:326\n142#2:327\n142#2:328\n142#2:360\n142#2:394\n142#2:426\n142#2:435\n142#2:472\n87#3:177\n85#3,8:178\n87#3:247\n83#3,10:248\n94#3:283\n94#3:324\n87#3:329\n85#3,8:330\n94#3:476\n81#4,6:186\n88#4,6:201\n81#4,6:220\n88#4,6:235\n96#4:244\n81#4,6:258\n88#4,6:273\n96#4:282\n81#4,6:294\n88#4,6:309\n96#4:319\n96#4:323\n81#4,6:338\n88#4,6:353\n81#4,6:372\n88#4,6:387\n81#4,6:404\n88#4,6:419\n96#4:429\n96#4:433\n81#4,6:446\n88#4,6:461\n96#4:470\n96#4:475\n402#5,9:192\n411#5:207\n402#5,9:226\n411#5,3:241\n402#5,9:264\n411#5,3:279\n402#5,9:300\n411#5:315\n412#5,2:317\n412#5,2:321\n402#5,9:344\n411#5:359\n402#5,9:378\n411#5:393\n402#5,9:410\n411#5:425\n412#5,2:427\n412#5,2:431\n402#5,9:452\n411#5,3:467\n412#5,2:473\n99#6:209\n95#6,10:210\n106#6:245\n99#6:285\n97#6,8:286\n106#6:320\n99#6:361\n95#6,10:362\n106#6:434\n1#7:316\n70#8:395\n68#8,8:396\n77#8:430\n70#8:436\n67#8,9:437\n77#8:471\n85#9:477\n*S KotlinDebug\n*F\n+ 1 DownloadsHero.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsHeroKt\n*L\n67#1:175\n68#1:176\n70#1:208\n86#1:246\n90#1:284\n142#1:325\n144#1:326\n145#1:327\n146#1:328\n148#1:360\n149#1:394\n150#1:426\n157#1:435\n161#1:472\n62#1:177\n62#1:178,8\n86#1:247\n86#1:248,10\n86#1:283\n62#1:324\n140#1:329\n140#1:330,8\n140#1:476\n62#1:186,6\n62#1:201,6\n70#1:220,6\n70#1:235,6\n70#1:244\n86#1:258,6\n86#1:273,6\n86#1:282\n90#1:294,6\n90#1:309,6\n90#1:319\n62#1:323\n140#1:338,6\n140#1:353,6\n148#1:372,6\n148#1:387,6\n149#1:404,6\n149#1:419,6\n149#1:429\n148#1:433\n157#1:446,6\n157#1:461,6\n157#1:470\n140#1:475\n62#1:192,9\n62#1:207\n70#1:226,9\n70#1:241,3\n86#1:264,9\n86#1:279,3\n90#1:300,9\n90#1:315\n90#1:317,2\n62#1:321,2\n140#1:344,9\n140#1:359\n148#1:378,9\n148#1:393\n149#1:410,9\n149#1:425\n149#1:427,2\n148#1:431,2\n157#1:452,9\n157#1:467,3\n140#1:473,2\n70#1:209\n70#1:210,10\n70#1:245\n90#1:285\n90#1:286,8\n90#1:320\n148#1:361\n148#1:362,10\n148#1:434\n149#1:395\n149#1:396,8\n149#1:430\n157#1:436\n157#1:437,9\n157#1:471\n139#1:477\n*E\n"})
public final class DownloadsHeroKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=2064153840, startOffset=2312, endOffset=6131)
    public static final void DownloadsHero(DownloadsSummary summary, SpeedSnapshot speed, HeroActions actions2, Long freeBytes, int watchedCount, Modifier modifier, Composer $composer, int $changed, int n) {
        block63: {
            block58: {
                Object object;
                long l;
                Object object2;
                String string2;
                ImageVector imageVector;
                Function0 $composer$iv$iv$iv2;
                Arrangement.HorizontalOrVertical $composer2;
                Composer $composer$iv$iv$iv;
                Function0 function0;
                block62: {
                    block61: {
                        Object object3;
                        RowScope $this$DownloadsHero_u24lambda_u240_u242;
                        block60: {
                            block59: {
                                void measurePolicy$iv$iv;
                                void modifier$iv$iv;
                                void verticalArrangement$iv;
                                long l2;
                                void modifier$iv$iv2;
                                ImageVector verticalAlignment$iv;
                                void horizontalArrangement$iv;
                                ImageVector measurePolicy$iv;
                                void $composer3;
                                Alignment.Vertical measurePolicy$iv$iv2;
                                void factory$iv$iv$iv;
                                void modifier$iv$iv3;
                                void verticalArrangement$iv2;
                                int $dirty2;
                                block57: {
                                    int n2;
                                    int n3;
                                    block56: {
                                        block55: {
                                            block54: {
                                                int n4;
                                                int n5;
                                                block53: {
                                                    block52: {
                                                        block51: {
                                                            int n6;
                                                            int n7;
                                                            block50: {
                                                                block49: {
                                                                    Intrinsics.checkNotNullParameter((Object)summary, (String)"summary");
                                                                    Intrinsics.checkNotNullParameter((Object)speed, (String)"speed");
                                                                    Intrinsics.checkNotNullParameter((Object)actions2, (String)"actions");
                                                                    $composer = $composer.startRestartGroup(2064153840);
                                                                    $dirty2 = $changed;
                                                                    if (($changed & 6) == 0) {
                                                                        $dirty2 |= (($changed & 8) == 0 ? $composer.changed((Object)summary) : $composer.changedInstance((Object)summary)) ? 4 : 2;
                                                                    }
                                                                    if (($changed & 0x30) == 0) {
                                                                        $dirty2 |= (($changed & 0x40) == 0 ? $composer.changed((Object)speed) : $composer.changedInstance((Object)speed)) ? 32 : 16;
                                                                    }
                                                                    if (($changed & 0x180) == 0) {
                                                                        $dirty2 |= $composer.changed((Object)actions2) ? 256 : 128;
                                                                    }
                                                                    if ((n & 8) == 0) break block49;
                                                                    n7 = $dirty2;
                                                                    n6 = 3072;
                                                                    break block50;
                                                                }
                                                                if (($changed & 0xC00) != 0) break block51;
                                                                n7 = $dirty2;
                                                                n6 = $composer.changed((Object)freeBytes) ? 2048 : 1024;
                                                            }
                                                            $dirty2 = n7 | n6;
                                                        }
                                                        if ((n & 0x10) == 0) break block52;
                                                        n5 = $dirty2;
                                                        n4 = 24576;
                                                        break block53;
                                                    }
                                                    if (($changed & 0x6000) != 0) break block54;
                                                    n5 = $dirty2;
                                                    n4 = $composer.changed(watchedCount) ? 16384 : 8192;
                                                }
                                                $dirty2 = n5 | n4;
                                            }
                                            if ((n & 0x20) == 0) break block55;
                                            n3 = $dirty2;
                                            n2 = 196608;
                                            break block56;
                                        }
                                        if (($changed & 0x30000) != 0) break block57;
                                        n3 = $dirty2;
                                        n2 = $composer.changed((Object)modifier) ? 131072 : 65536;
                                    }
                                    $dirty2 = n3 | n2;
                                }
                                if (!$composer.shouldExecute(($dirty2 & 0x12493) != 74898, $dirty2 & 1)) break block58;
                                if ((n & 8) != 0) {
                                    freeBytes = null;
                                }
                                if ((n & 0x10) != 0) {
                                    watchedCount = 0;
                                }
                                if ((n & 0x20) != 0) {
                                    modifier = (Modifier)Modifier.Companion;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart((int)2064153840, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsHero (DownloadsHero.kt:60)");
                                }
                                Modifier modifier2 = new Color[2];
                                Modifier $dirty2 = modifier2;
                                modifier2[0] = Color.box-impl((long)ColorKt.Color((long)4279712342L));
                                $dirty2[1] = Color.box-impl((long)ColorKt.Color((long)4278915616L));
                                Modifier modifier3 = BackgroundKt.background$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (Brush)Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])$dirty2), (long)0L, (long)0L, (int)0, (int)14, null), null, (float)0.0f, (int)6, null);
                                Pair[] pairArray = new Pair[2];
                                $dirty2 = pairArray;
                                pairArray[0] = TuplesKt.to((Object)Float.valueOf(0.5f), (Object)Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU()));
                                $dirty2[1] = TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Color.box-impl((long)DownloadsPalette.INSTANCE.getPage-0d7_KjU()));
                                $dirty2 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background$default((Modifier)modifier3, (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (Pair[])$dirty2, (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (float)Dp.constructor-impl((float)40.0f), (float)Dp.constructor-impl((float)26.0f));
                                Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)20.0f));
                                Composer $composer$iv = $composer;
                                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
                                Composer $composer$iv$iv = $composer$iv;
                                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                                CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
                                function0 = ComposeUiNode.Companion.getConstructor();
                                $composer$iv$iv$iv = $composer$iv$iv;
                                if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer$iv$iv$iv.startReusableNode();
                                if ($composer$iv$iv$iv.getInserting()) {
                                    $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
                                } else {
                                    $composer$iv$iv$iv.useNode();
                                }
                                Object $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                                Composer $composer$iv2 = $composer$iv$iv$iv;
                                ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                                measurePolicy$iv$iv2 = Alignment.Companion.getCenterVertically();
                                localMap$iv$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
                                Function0 $composer$iv3 = $composer3;
                                Modifier modifier$iv = (Modifier)Modifier.Companion;
                                verticalAlignment$iv = measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)54);
                                void $composer$iv$iv2 = $composer$iv3;
                                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                                CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
                                $composer$iv3 = ComposeUiNode.Companion.getConstructor();
                                void $composer$iv$iv$iv3 = $composer$iv$iv2;
                                if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer$iv$iv$iv3.startReusableNode();
                                if ($composer$iv$iv$iv3.getInserting()) {
                                    $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
                                } else {
                                    $composer$iv$iv$iv3.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                                Function0 $composer$iv4 = $composer$iv$iv$iv3;
                                Function0<Unit> $this$DownloadsHero_u24lambda_u240_u240 = (Function0<Unit>)RowScopeInstance.INSTANCE;
                                $this$Layout_u24lambda_u240$iv$iv = ArrowBackKt.getArrowBack((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE);
                                measurePolicy$iv = actions2.getOnBack();
                                DesktopScreenControlsKt.ControlChip-RFMEUTM("Volver", measurePolicy$iv, null, (ImageVector)$this$Layout_u24lambda_u240$iv$iv, "Esc", false, 0L, (Composer)$composer2, 24582, 100);
                                SpacerKt.Spacer((Modifier)RowScope.weight$default((RowScope)$this$DownloadsHero_u24lambda_u240_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer2, (int)0);
                                if (summary.getPaused() > 0 || summary.getFailed() > 0) {
                                    $composer2.startReplaceGroup(1869186504);
                                    $this$Layout_u24lambda_u240$iv$iv = PlayCircleKt.getPlayCircle((Icons.Rounded)Icons.Rounded.INSTANCE);
                                    l2 = DownloadsPalette.INSTANCE.getDone-0d7_KjU();
                                    $this$DownloadsHero_u24lambda_u240_u240 = actions2.getOnResumeAll();
                                    DesktopScreenControlsKt.ControlChip-RFMEUTM("Reanudar todo", $this$DownloadsHero_u24lambda_u240_u240, null, (ImageVector)$this$Layout_u24lambda_u240$iv$iv, "R", false, l2, (Composer)$composer2, 24582, 36);
                                    $composer2.endReplaceGroup();
                                } else {
                                    $composer2.startReplaceGroup(1869338776);
                                    $composer2.endReplaceGroup();
                                }
                                if (summary.getActive() > 0) {
                                    $composer2.startReplaceGroup(1869397800);
                                    $this$Layout_u24lambda_u240$iv$iv = PauseCircleKt.getPauseCircle((Icons.Rounded)Icons.Rounded.INSTANCE);
                                    l2 = DownloadsPalette.INSTANCE.getPaused-0d7_KjU();
                                    $this$DownloadsHero_u24lambda_u240_u240 = actions2.getOnPauseAll();
                                    DesktopScreenControlsKt.ControlChip-RFMEUTM("Pausar todo", $this$DownloadsHero_u24lambda_u240_u240, null, (ImageVector)$this$Layout_u24lambda_u240$iv$iv, "P", false, l2, (Composer)$composer2, 24582, 36);
                                    $composer2.endReplaceGroup();
                                } else {
                                    $composer2.startReplaceGroup(1869550072);
                                    $composer2.endReplaceGroup();
                                }
                                if (watchedCount > 0) {
                                    $composer2.startReplaceGroup(1869607794);
                                    $this$Layout_u24lambda_u240$iv$iv = "Limpiar vistos (" + watchedCount + ")";
                                    measurePolicy$iv = CheckCircleKt.getCheckCircle((Icons.Rounded)Icons.Rounded.INSTANCE);
                                    long l3 = DownloadsPalette.INSTANCE.getDone-0d7_KjU();
                                    DesktopScreenControlsKt.ControlChip-RFMEUTM((String)$this$Layout_u24lambda_u240$iv$iv, actions2.getOnDeleteWatched(), null, measurePolicy$iv, "V", false, l3, (Composer)$composer2, 24576, 36);
                                    $composer2.endReplaceGroup();
                                } else {
                                    $composer2.startReplaceGroup(1869781208);
                                    $composer2.endReplaceGroup();
                                }
                                if (summary.getTotal() > 0) {
                                    $composer2.startReplaceGroup(1869839333);
                                    $this$Layout_u24lambda_u240$iv$iv = DeleteSweepKt.getDeleteSweep((Icons.Rounded)Icons.Rounded.INSTANCE);
                                    l2 = DownloadsPalette.INSTANCE.getFailed-0d7_KjU();
                                    $this$DownloadsHero_u24lambda_u240_u240 = actions2.getOnDeleteAll();
                                    DesktopScreenControlsKt.ControlChip-RFMEUTM("Eliminar todo", $this$DownloadsHero_u24lambda_u240_u240, null, (ImageVector)$this$Layout_u24lambda_u240$iv$iv, "X", false, l2, (Composer)$composer2, 24582, 36);
                                    $composer2.endReplaceGroup();
                                } else {
                                    $composer2.startReplaceGroup(1869994488);
                                    $composer2.endReplaceGroup();
                                }
                                $composer$iv$iv$iv3.endNode();
                                $this$Layout_u24lambda_u240$iv$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)4.0f));
                                void $composer$iv5 = $composer3;
                                Modifier modifier$iv2 = (Modifier)Modifier.Companion;
                                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv5, (int)6);
                                measurePolicy$iv = measurePolicy$iv3;
                                void $composer$iv$iv3 = $composer$iv5;
                                int compositeKeyHash$iv$iv222 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
                                CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
                                localMap$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                                Modifier $composer$iv$iv$iv4 = $composer$iv$iv3;
                                if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer$iv$iv$iv4.startReusableNode();
                                if ($composer$iv$iv$iv4.getInserting()) {
                                    void factory$iv$iv$iv2;
                                    $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv2);
                                } else {
                                    $composer$iv$iv$iv4.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv222, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
                                $composer$iv4 = $composer$iv$iv$iv4;
                                ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                                TextKt.Text-Nvy7gAk((String)"Descargas", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)44), null, (FontWeight)FontWeight.Companion.getBlack(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x186186, (int)0, (int)262058);
                                TextKt.Text-Nvy7gAk((String)DownloadsHeroKt.subtitle(summary, speed), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)15), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24960, (int)0, (int)262122);
                                $composer$iv$iv$iv4.endNode();
                                $composer2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
                                $composer$iv$iv$iv4 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                                Arrangement.Horizontal compositeKeyHash$iv$iv222 = (Arrangement.Horizontal)$composer2;
                                $composer$iv3 = $composer3;
                                verticalAlignment$iv = Alignment.Companion.getTop();
                                verticalAlignment$iv = measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)6);
                                Function0 $composer$iv$iv22 = $composer$iv3;
                                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv22, (int)0));
                                localMap$iv$iv2 = $composer$iv$iv22.getCurrentCompositionLocalMap();
                                materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv22, (Modifier)modifier$iv$iv2);
                                $composer$iv3 = ComposeUiNode.Companion.getConstructor();
                                $composer$iv$iv$iv2 = $composer$iv$iv22;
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
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                                $composer$iv4 = $composer$iv$iv$iv2;
                                $this$DownloadsHero_u24lambda_u240_u242 = (RowScope)RowScopeInstance.INSTANCE;
                                function0 = RowScope.weight$default((RowScope)$this$DownloadsHero_u24lambda_u240_u242, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
                                imageVector = DownloadKt.getDownload((Icons.Rounded)Icons.Rounded.INSTANCE);
                                string2 = String.valueOf(summary.getActive());
                                object2 = summary.getQueued() > 0 ? summary.getQueued() + " en cola" : "Todo al d\u00eda";
                                l = DownloadsPalette.INSTANCE.getRunning-0d7_KjU();
                                Float f = summary.getRunningProgress();
                                DownloadsHeroKt.StatTile-3f6hBDE(imageVector, "En curso", string2, (String)object2, l, (Modifier)function0, f, (Composer)$composer2, 48, 0);
                                function0 = RowScope.weight$default((RowScope)$this$DownloadsHero_u24lambda_u240_u242, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
                                imageVector = SpeedKt.getSpeed((Icons.Rounded)Icons.Rounded.INSTANCE);
                                string2 = speed.getTotal() > 0.0 ? DownloadsFormat.INSTANCE.speed(speed.getTotal()) : "\u2014";
                                object3 = speed.getRemainingSeconds();
                                if (object3 == null) break block59;
                                long it = ((Number)object3).longValue();
                                object3 = "Termina en " + DownloadsFormat.eta(it);
                                if (object3 != null) break block60;
                            }
                            object3 = "Sin transferencia";
                        }
                        object2 = object3;
                        l = ColorKt.Color((long)4289956095L);
                        DownloadsHeroKt.StatTile-3f6hBDE(imageVector, "Velocidad", string2, (String)object2, l, (Modifier)function0, null, (Composer)$composer2, 24624, 64);
                        function0 = RowScope.weight$default((RowScope)$this$DownloadsHero_u24lambda_u240_u242, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
                        imageVector = CheckCircleKt.getCheckCircle((Icons.Rounded)Icons.Rounded.INSTANCE);
                        string2 = String.valueOf(summary.getCompleted());
                        object2 = summary.getFailed() > 0 ? summary.getFailed() + " fallidas" : "Listas sin conexi\u00f3n";
                        l = DownloadsPalette.INSTANCE.getDone-0d7_KjU();
                        DownloadsHeroKt.StatTile-3f6hBDE(imageVector, "Completadas", string2, (String)object2, l, (Modifier)function0, null, (Composer)$composer2, 48, 64);
                        function0 = RowScope.weight$default((RowScope)$this$DownloadsHero_u24lambda_u240_u242, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
                        imageVector = StorageKt.getStorage((Icons.Rounded)Icons.Rounded.INSTANCE);
                        string2 = DownloadsFormat.bytes(summary.getUsedBytes());
                        object = freeBytes;
                        if (object == null) break block61;
                        long it = ((Number)object).longValue();
                        object = DownloadsFormat.bytes(it) + " libres \u00b7 " + summary.getTotal() + " cap.";
                        if (object != null) break block62;
                    }
                    object = summary.getTotal() + " cap\u00edtulos";
                }
                object2 = object;
                l = Color.Companion.getWhite-0d7_KjU();
                DownloadsHeroKt.StatTile-3f6hBDE(imageVector, "Espacio usado", string2, (String)object2, l, (Modifier)function0, null, (Composer)$composer2, 24624, 64);
                $composer$iv$iv$iv2.endNode();
                $composer$iv$iv$iv.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block63;
            }
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            DownloadsSummary downloadsSummary;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DownloadsHeroKt.DownloadsHero$lambda$1(downloadsSummary, (SpeedSnapshot)var1_1, (HeroActions)var2_2, (Long)var3_3, watchedCount, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=2014559749, startOffset=6153, endOffset=7886)
    private static final void StatTile-3f6hBDE(ImageVector icon, String label, String value, String note, long accent, Modifier modifier, Float progress, Composer $composer, int $changed, int n) {
        int $dirty;
        block39: {
            int n2;
            int n3;
            block38: {
                block37: {
                    block36: {
                        int n4;
                        int n5;
                        block35: {
                            block34: {
                                $composer = $composer.startRestartGroup(2014559749);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer.changed((Object)icon) ? 4 : 2;
                                }
                                if (($changed & 0x30) == 0) {
                                    $dirty |= $composer.changed((Object)label) ? 32 : 16;
                                }
                                if (($changed & 0x180) == 0) {
                                    $dirty |= $composer.changed((Object)value) ? 256 : 128;
                                }
                                if (($changed & 0xC00) == 0) {
                                    $dirty |= $composer.changed((Object)note) ? 2048 : 1024;
                                }
                                if (($changed & 0x6000) == 0) {
                                    $dirty |= $composer.changed(accent) ? 16384 : 8192;
                                }
                                if ((n & 0x20) == 0) break block34;
                                n5 = $dirty;
                                n4 = 196608;
                                break block35;
                            }
                            if (($changed & 0x30000) != 0) break block36;
                            n5 = $dirty;
                            n4 = $composer.changed((Object)modifier) ? 131072 : 65536;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x40) == 0) break block37;
                    n3 = $dirty;
                    n2 = 0x180000;
                    break block38;
                }
                if (($changed & 0x180000) != 0) break block39;
                n3 = $dirty;
                n2 = $composer.changed((Object)progress) ? 0x100000 : 524288;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x92493) != 599186, $dirty & 1)) {
            void $composer2;
            Modifier measurePolicy$iv$iv;
            void contentAlignment$iv;
            Alignment $composer3;
            void modifier$iv$iv;
            Modifier verticalAlignment$iv;
            void horizontalArrangement$iv;
            void $composer4;
            Arrangement.Horizontal measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void verticalArrangement$iv;
            if ((n & 0x20) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 0x40) != 0) {
                progress = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)2014559749, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.StatTile (DownloadsHero.kt:137)");
            }
            Float f = progress;
            State animated$delegate = AnimateAsStateKt.animateFloatAsState((float)(f != null ? f.floatValue() : 0.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)500, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"heroProgress", null, (Composer)$composer, (int)3072, (int)20);
            Modifier modifier2 = PaddingKt.padding-VpY3zN4((Modifier)BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)modifier, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)20.0f)))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.32f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)20.0f)))), (float)Dp.constructor-impl((float)18.0f), (float)Dp.constructor-impl((float)16.0f));
            Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f));
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Alignment.Vertical compositeKeyHash$iv$iv22 = Alignment.Companion.getCenterVertically();
            void $composer$iv3 = $composer4;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)54);
            verticalAlignment$iv = modifier$iv;
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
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
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv4 = $composer$iv$iv$iv2;
            RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
            materialized$iv$iv2 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)26.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)accent, (float)0.18f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            Alignment compositeKeyHash$iv$iv32 = Alignment.Companion.getCenter();
            void $composer$iv5 = $composer3;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            void $composer$iv$iv3 = $composer$iv5;
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv5, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv22 = $composer$iv$iv$iv3;
            BoxScope cfr_ignored_2 = (BoxScope)BoxScopeInstance.INSTANCE;
            measurePolicy$iv$iv = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)15.0f));
            IconKt.Icon-ww6aTOc((ImageVector)icon, null, (Modifier)measurePolicy$iv$iv, (long)accent, (Composer)$composer2, (int)(0x1B0 | 0xE & $dirty | 0x1C00 & $dirty >> 3), (int)0);
            $composer$iv$iv$iv3.endNode();
            String string2 = label.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toUpperCase(...)");
            TextKt.Text-Nvy7gAk((String)string2, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)11), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)TextUnitKt.getSp((double)1.4), null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)102261120, (int)0, (int)261802);
            $composer$iv$iv$iv2.endNode();
            TextKt.Text-Nvy7gAk((String)value, null, (long)accent, null, (long)TextUnitKt.getSp((int)28), null, (FontWeight)FontWeight.Companion.getExtraBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer4, (int)(0x186000 | 0xE & $dirty >> 6 | 0x380 & $dirty >> 6), (int)24576, (int)245674);
            TextKt.Text-Nvy7gAk((String)note, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer4, (int)(0x6180 | 0xE & $dirty >> 9), (int)24576, (int)245738);
            if (progress != null) {
                $composer4.startReplaceGroup(-716211647);
                measurePolicy$iv$iv = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)4.0f)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
                $composer$iv3 = $composer4;
                $composer3 = Alignment.Companion.getTopStart();
                measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$composer3, (boolean)false);
                $composer2 = modifier$iv;
                $composer$iv$iv2 = $composer$iv3;
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
                Function0 compositeKeyHash$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv2 = $composer$iv$iv2;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer$iv4 = $composer$iv$iv$iv2;
                BoxScope cfr_ignored_3 = (BoxScope)BoxScopeInstance.INSTANCE;
                BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxWidth((Modifier)SizeKt.fillMaxHeight$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)RangesKt.coerceIn((float)DownloadsHeroKt.StatTile_3f6hBDE$lambda$0((State<Float>)animated$delegate), (float)0.03f, (float)1.0f)), (long)accent, null, (int)2, null), (Composer)$composer3, (int)0);
                $composer$iv$iv$iv2.endNode();
                $composer4.endReplaceGroup();
            } else {
                $composer4.startReplaceGroup(-715952270);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer4, (int)6);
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
            void var3_3;
            void var2_2;
            void var1_1;
            ImageVector imageVector;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DownloadsHeroKt.StatTile_3f6hBDE$lambda$2(imageVector, (String)var1_1, (String)var2_2, (String)var3_3, accent, modifier, progress, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static String subtitle(DownloadsSummary summary22, SpeedSnapshot speed) {
        DownloadsSummary summary22;
        block6: {
            Object object;
            String string2;
            int n;
            block8: {
                block7: {
                    String string3;
                    Intrinsics.checkNotNullParameter((Object)summary22, (String)"summary");
                    Intrinsics.checkNotNullParameter((Object)speed, (String)"speed");
                    if (summary22.getTotal() == 0) {
                        return "Aqu\u00ed ver\u00e1s tus cap\u00edtulos para ver sin conexi\u00f3n";
                    }
                    if (summary22.getActive() <= 0 || !(speed.getTotal() > 0.0)) break block6;
                    n = summary22.getActive();
                    string2 = DownloadsFormat.INSTANCE.speed(speed.getTotal());
                    object = ((SpeedSnapshot)((Object)string3)).getRemainingSeconds();
                    if (object == null) break block7;
                    long l = ((Number)object).longValue();
                    string3 = string2;
                    int summary22 = n;
                    String string4 = " \u00b7 faltan " + DownloadsFormat.eta(l);
                    n = summary22;
                    string2 = string3;
                    object = string4;
                    if (object != null) break block8;
                }
                object = "";
            }
            return n + " en curso a " + string2 + (String)object;
        }
        if (summary22.getActive() > 0) {
            return summary22.getActive() + " en curso \u00b7 " + summary22.getCompleted() + " listas para ver sin conexi\u00f3n";
        }
        if (summary22.getCompleted() > 0) {
            DownloadsSummary downloadsSummary;
            return downloadsSummary.getCompleted() + " cap\u00edtulos listos para ver sin conexi\u00f3n";
        }
        return "Nada descarg\u00e1ndose ahora mismo";
    }

    private static /* synthetic */ String subtitle$default$5d9e9c9e(DownloadsSummary downloadsSummary, SpeedSnapshot speedSnapshot, int n) {
        if ((n & 2) != 0) {
            speedSnapshot = SpeedSnapshot.Companion.getEmpty();
        }
        return DownloadsHeroKt.subtitle(downloadsSummary, speedSnapshot);
    }

    private static final float StatTile_3f6hBDE$lambda$0(State<Float> $animated$delegate) {
        State<Float> state2 = $animated$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DownloadsHero$lambda$1(DownloadsSummary $summary, SpeedSnapshot $speed, HeroActions $actions, Long $freeBytes, int $watchedCount, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DownloadsHeroKt.DownloadsHero($summary, (SpeedSnapshot)var1_1, (HeroActions)var2_2, (Long)var3_3, $watchedCount, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit StatTile_3f6hBDE$lambda$2(ImageVector $icon, String $label, String $value, String $note, long $accent, Modifier $modifier, Float $progress, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DownloadsHeroKt.StatTile-3f6hBDE($icon, (String)var1_1, (String)var2_2, (String)var3_3, $accent, $modifier, $progress, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

