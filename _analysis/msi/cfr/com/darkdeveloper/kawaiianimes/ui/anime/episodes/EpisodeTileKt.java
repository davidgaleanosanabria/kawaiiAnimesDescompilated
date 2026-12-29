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
 *  androidx.compose.foundation.HoverableKt
 *  androidx.compose.foundation.interaction.HoverInteractionKt
 *  androidx.compose.foundation.interaction.InteractionSource
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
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
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.CheckCircleKt
 *  androidx.compose.material.icons.rounded.CheckKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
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
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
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
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CheckCircleKt;
import androidx.compose.material.icons.rounded.CheckKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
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
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeDensity;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeTileState;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000l\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\u001as\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0001b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u00a2\u0006\u0002\u0010\u0018\u001a=\u0010\u001d\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u00a2\u0006\u0002\u0010 \u001a=\u0010!\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u00a2\u0006\u0002\u0010 \u001a?\u0010\"\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u00a2\u0006\u0004\b&\u0010'\u001a9\u0010(\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u0004H\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u00a2\u0006\u0004\b*\u0010+\u001a)\u0010,\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0004H\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u00a2\u0006\u0004\b-\u0010.\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0005\"\u000e\u0010/\u001a\u000200X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u00061\u00b2\u0006\n\u00102\u001a\u00020\u0012X\u008a\u0084\u0002\u00b2\u0006\n\u00103\u001a\u00020\u0004X\u008a\u0084\u0002\u00b2\u0006\n\u00104\u001a\u00020\u0004X\u008a\u0084\u0002"}, d2={"TileShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "SmallShape", "ViewedGreen", "Landroidx/compose/ui/graphics/Color;", "J", "EpisodeTile", "", "episode", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "languages", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "state", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeTileState;", "density", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeDensity;", "focused", "", "onClick", "Lkotlin/Function0;", "onToggleViewed", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeTileState;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeDensity;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ComfortableContent", "alpha", "", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;Ljava/util/List;FLandroidx/compose/runtime/Composer;I)V", "CompactContent", "Flags", "width", "Landroidx/compose/ui/unit/Dp;", "height", "Flags-73KfpEQ", "(Ljava/util/List;FFLandroidx/compose/runtime/Composer;I)V", "Marker", "accent", "Marker-XO-JAsU", "(Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeTileState;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeDensity;JLandroidx/compose/runtime/Composer;I)V", "NewBadge", "NewBadge-ek8zF_U", "(JLandroidx/compose/runtime/Composer;I)V", "TILE_MS", "", "KawaiiAnimesKMP:composeApp", "hovered", "ring", "background"})
@SourceDebugExtension(value={"SMAP\nEpisodeTile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeTile.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeTileKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,208:1\n1047#2,6:209\n142#3:215\n142#3:247\n142#3:284\n142#3:285\n142#3:317\n142#3:322\n142#3:363\n142#3:432\n142#3:470\n142#3:471\n142#3:476\n142#3:511\n142#3:517\n142#3:518\n142#3:519\n142#3:523\n142#3:524\n70#4:216\n68#4,8:217\n70#4:248\n67#4,9:249\n77#4:283\n70#4:286\n68#4,8:287\n77#4:321\n70#4:323\n67#4,9:324\n77#4:358\n77#4:362\n81#5,6:225\n88#5,6:240\n81#5,6:258\n88#5,6:273\n96#5:282\n81#5,6:295\n88#5,6:310\n96#5:320\n81#5,6:333\n88#5,6:348\n96#5:357\n96#5:361\n81#5,6:373\n88#5,6:388\n81#5,6:406\n88#5,6:421\n96#5:430\n96#5:435\n81#5,6:448\n88#5,6:463\n96#5:474\n81#5,6:488\n88#5,6:503\n96#5:515\n402#6,9:231\n411#6:246\n402#6,9:264\n411#6,3:279\n402#6,9:301\n411#6:316\n412#6,2:318\n402#6,9:339\n411#6,3:354\n412#6,2:359\n402#6,9:379\n411#6:394\n402#6,9:412\n411#6,3:427\n412#6,2:433\n402#6,9:454\n411#6:469\n412#6,2:472\n402#6,9:494\n411#6:509\n412#6,2:513\n87#7:364\n85#7,8:365\n87#7:395\n83#7,10:396\n94#7:431\n94#7:436\n87#7:437\n83#7,10:438\n94#7:475\n99#8:477\n95#8,10:478\n106#8:516\n2199#9:510\n2200#9:512\n85#10:520\n85#10:521\n85#10:522\n*S KotlinDebug\n*F\n+ 1 EpisodeTile.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeTileKt\n*L\n74#1:209,6\n104#1:215\n114#1:247\n121#1:284\n122#1:285\n127#1:317\n135#1:322\n147#1:363\n154#1:432\n163#1:470\n164#1:471\n172#1:476\n173#1:511\n181#1:517\n187#1:518\n203#1:519\n49#1:523\n50#1:524\n100#1:216\n100#1:217,8\n114#1:248\n114#1:249,9\n114#1:283\n118#1:286\n118#1:287,8\n118#1:321\n131#1:323\n131#1:324,9\n131#1:358\n100#1:362\n100#1:225,6\n100#1:240,6\n114#1:258,6\n114#1:273,6\n114#1:282\n118#1:295,6\n118#1:310,6\n118#1:320\n131#1:333,6\n131#1:348,6\n131#1:357\n100#1:361\n146#1:373,6\n146#1:388,6\n150#1:406,6\n150#1:421,6\n150#1:430\n146#1:435\n160#1:448,6\n160#1:463,6\n160#1:474\n172#1:488,6\n172#1:503,6\n172#1:515\n100#1:231,9\n100#1:246\n114#1:264,9\n114#1:279,3\n118#1:301,9\n118#1:316\n118#1:318,2\n131#1:339,9\n131#1:354,3\n100#1:359,2\n146#1:379,9\n146#1:394\n150#1:412,9\n150#1:427,3\n146#1:433,2\n160#1:454,9\n160#1:469\n160#1:472,2\n172#1:494,9\n172#1:509\n172#1:513,2\n146#1:364\n146#1:365,8\n150#1:395\n150#1:396,10\n150#1:431\n146#1:436\n160#1:437\n160#1:438,10\n160#1:475\n172#1:477\n172#1:478,10\n172#1:516\n173#1:510\n173#1:512\n75#1:520\n77#1:521\n87#1:522\n*E\n"})
public final class EpisodeTileKt {
    private static final RoundedCornerShape TileShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f));
    private static final RoundedCornerShape SmallShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)10.0f));
    private static final long ViewedGreen = ColorKt.Color((long)4283215696L);
    private static final int TILE_MS = 190;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1754365253, startOffset=2698, endOffset=5980)
    public static final void EpisodeTile(Episode episode, List<? extends AnimeLanguage> languages, EpisodeTileState state2, EpisodeDensity density, boolean focused, Function0<Unit> onClick, Function0<Unit> onToggleViewed, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block42: {
            int n2;
            int n3;
            block41: {
                block40: {
                    Intrinsics.checkNotNullParameter((Object)episode, (String)"episode");
                    Intrinsics.checkNotNullParameter(languages, (String)"languages");
                    Intrinsics.checkNotNullParameter((Object)state2, (String)"state");
                    Intrinsics.checkNotNullParameter((Object)((Object)density), (String)"density");
                    Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                    Intrinsics.checkNotNullParameter(onToggleViewed, (String)"onToggleViewed");
                    $composer = $composer.startRestartGroup(1754365253);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)episode) : $composer.changedInstance((Object)episode)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= (($changed & 0x40) == 0 ? $composer.changed(languages) : $composer.changedInstance(languages)) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed((Object)state2) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changed(((Enum)density).ordinal()) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changed(focused) ? 16384 : 8192;
                    }
                    if (($changed & 0x30000) == 0) {
                        $dirty |= $composer.changedInstance(onClick) ? 131072 : 65536;
                    }
                    if (($changed & 0x180000) == 0) {
                        $dirty |= $composer.changedInstance(onToggleViewed) ? 0x100000 : 524288;
                    }
                    if ((n & 0x80) == 0) break block40;
                    n3 = $dirty;
                    n2 = 0xC00000;
                    break block41;
                }
                if (($changed & 0xC00000) != 0) break block42;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 0x800000 : 0x400000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x492493) != 0x492492, $dirty & 1)) {
            Modifier $composer2;
            Alignment measurePolicy$iv$iv;
            void factory$iv$iv$iv;
            void modifier$iv$iv;
            void $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void contentAlignment$iv;
            RoundedCornerShape shape;
            Object object;
            MutableInteractionSource value$iv;
            if ((n & 0x80) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1754365253, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeTile (EpisodeTile.kt:71)");
            }
            long accent = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU();
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            MutableInteractionSource source = value$iv = (MutableInteractionSource)object;
            State hovered$delegate = HoverInteractionKt.collectIsHoveredAsState((InteractionSource)((InteractionSource)value$iv), (Composer)$composer, (int)6);
            RoundedCornerShape roundedCornerShape = shape = density == EpisodeDensity.Comfortable ? TileShape : SmallShape;
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : (state2.getSelected() ? accent : (EpisodeTileKt.EpisodeTile$lambda$1((State<Boolean>)hovered$delegate) ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.3f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.06f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)))), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)190, (int)0, null, (int)6, null)), (String)"episodeRing", null, (Composer)$composer, (int)432, (int)8);
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.2f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : (state2.getSelected() ? Color.copy-wmQWz5c$default((long)accent, (float)0.3f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : (EpisodeTileKt.EpisodeTile$lambda$1((State<Boolean>)hovered$delegate) ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.13f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : (state2.getViewed() ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.04f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.09f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null))))), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)190, (int)0, null, (int)6, null)), (String)"episodeBackground", null, (Composer)$composer, (int)432, (int)8);
            float numberAlpha22 = state2.getViewed() && !focused ? 0.4f : 1.0f;
            State state3 = background$delegate;
            background$delegate = state3;
            background$delegate = state3;
            State state4 = ring$delegate;
            background$delegate = state4;
            background$delegate = state4;
            source = ClickableKt.combinedClickable-auXiCPI$default((Modifier)HoverableKt.hoverable$default((Modifier)BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)modifier, (Shape)((Shape)shape)), (long)((Color)state3.getValue()).unbox-impl(), null, (int)2, null), (float)(focused || state2.getSelected() ? Dp.constructor-impl((float)2.0f) : Dp.constructor-impl((float)1.0f)), (long)((Color)state4.getValue()).unbox-impl(), (Shape)((Shape)shape)), (MutableInteractionSource)source, (boolean)false, (int)2, null), (MutableInteractionSource)source, null, (boolean)false, null, null, null, onToggleViewed, null, (boolean)false, onClick, (int)444, null);
            background$delegate = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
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
                void factory$iv$iv$iv2;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv2);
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
            BoxScope $this$EpisodeTile_u24lambda_u244 = (BoxScope)BoxScopeInstance.INSTANCE;
            switch (WhenMappings.$EnumSwitchMapping$0[density.ordinal()]) {
                case 1: {
                    $composer3.startReplaceGroup(-203070498);
                    EpisodeTileKt.ComfortableContent(episode, languages, numberAlpha22, (Composer)$composer3, Episode.$stable | 0xE & $dirty | 0x70 & $dirty);
                    $composer3.endReplaceGroup();
                    break;
                }
                case 2: {
                    $composer3.startReplaceGroup(-203067622);
                    EpisodeTileKt.CompactContent(episode, languages, numberAlpha22, (Composer)$composer3, Episode.$stable | 0xE & $dirty | 0x70 & $dirty);
                    $composer3.endReplaceGroup();
                    break;
                }
                case 3: {
                    $composer3.startReplaceGroup(-203064934);
                    EpisodeTileKt.CompactContent(episode, languages, numberAlpha22, (Composer)$composer3, Episode.$stable | 0xE & $dirty | 0x70 & $dirty);
                    $composer3.endReplaceGroup();
                    break;
                }
                default: {
                    $composer3.startReplaceGroup(-203072147);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
            }
            Modifier compositeKeyHash$iv$iv22 = PaddingKt.padding-3ABfNKs((Modifier)$this$EpisodeTile_u24lambda_u244.align((Modifier)Modifier.Companion, Alignment.Companion.getTopEnd()), (float)(density == EpisodeDensity.Dense ? Dp.constructor-impl((float)4.0f) : Dp.constructor-impl((float)8.0f)));
            void $composer$iv3 = $composer3;
            Alignment numberAlpha22 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)numberAlpha22, (boolean)false);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv4 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            EpisodeTileKt.Marker-XO-JAsU(state2, density, accent, (Composer)$composer2, 0xE & $dirty >> 6 | 0x70 & $dirty >> 6);
            $composer$iv$iv$iv2.endNode();
            if (state2.getSelected()) {
                void contentAlignment$iv2;
                $composer3.startReplaceGroup(-1999771089);
                $composer2 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)PaddingKt.padding-3ABfNKs((Modifier)$this$EpisodeTile_u24lambda_u244.align((Modifier)Modifier.Companion, Alignment.Companion.getTopStart()), (float)(density == EpisodeDensity.Dense ? Dp.constructor-impl((float)3.0f) : Dp.constructor-impl((float)8.0f))), (float)(density == EpisodeDensity.Dense ? Dp.constructor-impl((float)12.0f) : Dp.constructor-impl((float)18.0f))), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)accent, null, (int)2, null);
                measurePolicy$iv$iv = Alignment.Companion.getCenter();
                $composer$iv3 = $composer3;
                measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv2, (boolean)false);
                $composer$iv$iv2 = $composer$iv3;
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
                $this$Layout_u24lambda_u240$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer$iv4 = $composer$iv$iv$iv2;
                BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
                ImageVector imageVector = CheckKt.getCheck((Icons.Rounded)Icons.Rounded.INSTANCE);
                long l = Color.Companion.getWhite-0d7_KjU();
                measurePolicy$iv$iv = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)(density == EpisodeDensity.Dense ? Dp.constructor-impl((float)9.0f) : Dp.constructor-impl((float)13.0f)));
                IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)"Seleccionado", (Modifier)measurePolicy$iv$iv, (long)l, (Composer)$composer2, (int)3120, (int)0);
                $composer$iv$iv$iv2.endNode();
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-1999179113);
                $composer3.endReplaceGroup();
            }
            if (state2.getProgress() > 0.0f && state2.getProgress() < 1.0f) {
                $composer3.startReplaceGroup(-1999110975);
                $composer2 = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)$this$EpisodeTile_u24lambda_u244.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomStart()), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)4.0f)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.14f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
                $composer$iv3 = $composer3;
                measurePolicy$iv$iv = Alignment.Companion.getTopStart();
                measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)measurePolicy$iv$iv, (boolean)false);
                $composer$iv$iv2 = $composer$iv3;
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
                $this$Layout_u24lambda_u240$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer$iv4 = $composer$iv$iv$iv2;
                BoxScope cfr_ignored_2 = (BoxScope)BoxScopeInstance.INSTANCE;
                BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxWidth((Modifier)SizeKt.fillMaxHeight$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)state2.getProgress()), (long)accent, null, (int)2, null), (Composer)$composer2, (int)0);
                $composer$iv$iv$iv2.endNode();
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-1998751561);
                $composer3.endReplaceGroup();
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
            Episode episode2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> EpisodeTileKt.EpisodeTile$lambda$5(episode2, (List)var1_1, (EpisodeTileState)var2_2, (EpisodeDensity)var3_3, focused, onClick, onToggleViewed, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-134453539, startOffset=6002, endOffset=6633)
    private static final void ComfortableContent(Episode episode, List<? extends AnimeLanguage> languages, float alpha, Composer $composer, int $changed) {
        void var3_3;
        $composer = $composer.startRestartGroup(-134453539);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)episode) : $composer.changedInstance((Object)episode)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed(languages) : $composer.changedInstance(languages)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(alpha) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-134453539, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.ComfortableContent (EpisodeTile.kt:144)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)14.0f), (float)Dp.constructor-impl((float)12.0f));
            Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.getSpaceBetween();
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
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
                void factory$iv$iv$iv;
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
            void $composer$iv3 = $composer3;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv3, (int)0);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv22 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)"EPISODIO", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(0.5f * alpha), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)10), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)TextUnitKt.getSp((double)1.4), null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)102260742, (int)0, (int)261802);
            TextKt.Text-Nvy7gAk((String)String.valueOf(episode.getNumber()), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)alpha, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)28), null, (FontWeight)FontWeight.Companion.getExtraBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597440, (int)0, (int)262058);
            $composer$iv$iv$iv2.endNode();
            EpisodeTileKt.Flags-73KfpEQ(languages, Dp.constructor-impl((float)18.0f), Dp.constructor-impl((float)12.0f), (Composer)$composer3, 0x1B0 | 0xE & $dirty >> 3);
            $composer$iv$iv$iv.endNode();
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
            Episode episode2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> EpisodeTileKt.ComfortableContent$lambda$1(episode2, (List)var1_1, (float)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1687937830, startOffset=6655, endOffset=7138)
    private static final void CompactContent(Episode episode, List<? extends AnimeLanguage> languages, float alpha, Composer $composer, int $changed) {
        void var3_3;
        $composer = $composer.startRestartGroup(-1687937830);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)episode) : $composer.changedInstance((Object)episode)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed(languages) : $composer.changedInstance(languages)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(alpha) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void horizontalAlignment$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1687937830, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.CompactContent (EpisodeTile.kt:158)");
            }
            Alignment.Horizontal horizontal = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.getCenter();
            Alignment.Horizontal horizontal2 = horizontal;
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)54);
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
            TextKt.Text-Nvy7gAk((String)String.valueOf(episode.getNumber()), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)alpha, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)20), null, (FontWeight)FontWeight.Companion.getExtraBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597440, (int)0, (int)262058);
            if (!((Collection)languages).isEmpty()) {
                $composer2.startReplaceGroup(450778977);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)3.0f)), (Composer)$composer2, (int)6);
                EpisodeTileKt.Flags-73KfpEQ(languages, Dp.constructor-impl((float)14.0f), Dp.constructor-impl((float)10.0f), (Composer)$composer2, 0x1B0 | 0xE & $dirty >> 3);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(450887570);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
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
            Episode episode2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> EpisodeTileKt.CompactContent$lambda$1(episode2, (List)var1_1, (float)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-887882588, startOffset=7160, endOffset=7484)
    private static final void Flags-73KfpEQ(List<? extends AnimeLanguage> languages, float width, float height, Composer $composer, int $changed) {
        void var3_3;
        $composer = $composer.startRestartGroup(-887882588);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed(languages) : $composer.changedInstance(languages)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(width) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(height) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-887882588, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.Flags (EpisodeTile.kt:169)");
            }
            if (languages.isEmpty()) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> EpisodeTileKt.Flags_73KfpEQ$lambda$0(languages, width, height, $changed, arg_0, arg_1));
                    return;
                }
                return;
            }
            Object object = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)3.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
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
            $composer2.startReplaceGroup(687667093);
            object = languages;
            object = object.iterator();
            while (object.hasNext()) {
                Object object2 = object.next();
                object2 = (AnimeLanguage)((Object)object2);
                LanguageFlagIconKt.LanguageFlagIcon-mkeQTyY((AnimeLanguage)((Object)object2), null, width, height, Dp.constructor-impl((float)2.0f), (Composer)$composer2, 0x6000 | 0x380 & $dirty << 3 | 0x1C00 & $dirty << 3, 2);
            }
            $composer2.endReplaceGroup();
            $composer$iv$iv$iv.endNode();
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
            List<? extends AnimeLanguage> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> EpisodeTileKt.Flags_73KfpEQ$lambda$2(list, (float)var1_1, (float)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=215734559, startOffset=7506, endOffset=8004)
    private static final void Marker-XO-JAsU(EpisodeTileState state2, EpisodeDensity density, long accent, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(215734559);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)state2) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(((Enum)density).ordinal()) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(accent) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            boolean dense;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)215734559, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.Marker (EpisodeTile.kt:177)");
            }
            boolean bl = dense = density == EpisodeDensity.Dense;
            if (state2.isNew() && dense) {
                $composer.startReplaceGroup(1162486460);
                BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)7.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)accent, null, (int)2, null), (Composer)$composer, (int)0);
                $composer.endReplaceGroup();
            } else if (state2.isNew()) {
                $composer.startReplaceGroup(1162489135);
                EpisodeTileKt.NewBadge-ek8zF_U(accent, $composer, 0xE & $dirty >> 6);
                $composer.endReplaceGroup();
            } else if (state2.getViewed()) {
                $composer.startReplaceGroup(1677471040);
                ImageVector imageVector = CheckCircleKt.getCheckCircle((Icons.Rounded)Icons.Rounded.INSTANCE);
                long l = ViewedGreen;
                Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)(dense ? Dp.constructor-impl((float)12.0f) : Dp.constructor-impl((float)18.0f)));
                IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)"Visto", (Modifier)modifier, (long)l, (Composer)$composer, (int)3120, (int)0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1677664387);
                $composer.endReplaceGroup();
            }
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
            EpisodeTileState episodeTileState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> EpisodeTileKt.Marker_XO_JAsU$lambda$0(episodeTileState, (EpisodeDensity)var1_1, (long)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1261920547, startOffset=8026, endOffset=8380)
    private static final void NewBadge-ek8zF_U(long accent, Composer $composer, int $changed) {
        void var2_1;
        $composer = $composer.startRestartGroup(1261920547);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(accent) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1261920547, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.NewBadge (EpisodeTile.kt:192)");
            }
            long l = Color.Companion.getWhite-0d7_KjU();
            long l2 = TextUnitKt.getSp((int)9);
            FontWeight fontWeight = FontWeight.Companion.getBlack();
            long l3 = TextUnitKt.getSp((int)1);
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)accent, null, (int)2, null), (float)Dp.constructor-impl((float)8.0f), (float)Dp.constructor-impl((float)3.0f));
            TextKt.Text-Nvy7gAk((String)"NUEVO", (Modifier)modifier, (long)l, null, (long)l2, null, (FontWeight)fontWeight, null, (long)l3, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0x6186186, (int)0, (int)261800);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_2;
            long l;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> EpisodeTileKt.NewBadge_ek8zF_U$lambda$0(l, (int)var3_2, arg_0, arg_1));
            return;
        }
    }

    private static final boolean EpisodeTile$lambda$1(State<Boolean> $hovered$delegate) {
        State<Boolean> state2 = $hovered$delegate;
        return (Boolean)state2.getValue();
    }

    private static final long EpisodeTile$lambda$2(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long EpisodeTile$lambda$3(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EpisodeTile$lambda$5(Episode $episode, List $languages, EpisodeTileState $state, EpisodeDensity $density, boolean $focused, Function0 $onClick, Function0 $onToggleViewed, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        EpisodeTileKt.EpisodeTile($episode, (List<? extends AnimeLanguage>)var1_1, (EpisodeTileState)var2_2, (EpisodeDensity)var3_3, $focused, (Function0<Unit>)$onClick, (Function0<Unit>)$onToggleViewed, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ComfortableContent$lambda$1(Episode $episode, List $languages, float $alpha, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        EpisodeTileKt.ComfortableContent($episode, (List<? extends AnimeLanguage>)var1_1, (float)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CompactContent$lambda$1(Episode $episode, List $languages, float $alpha, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        EpisodeTileKt.CompactContent($episode, (List<? extends AnimeLanguage>)var1_1, (float)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit Flags_73KfpEQ$lambda$0(List $languages, float $width, float $height, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        EpisodeTileKt.Flags-73KfpEQ($languages, (float)var1_1, (float)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit Flags_73KfpEQ$lambda$2(List $languages, float $width, float $height, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        EpisodeTileKt.Flags-73KfpEQ($languages, (float)var1_1, (float)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit Marker_XO_JAsU$lambda$0(EpisodeTileState $state, EpisodeDensity $density, long $accent, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var1_1;
        EpisodeTileKt.Marker-XO-JAsU($state, (EpisodeDensity)var1_1, (long)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit NewBadge_ek8zF_U$lambda$0(long $accent, int $$changed, Composer $composer, int $force) {
        void var2_1;
        void var3_2;
        EpisodeTileKt.NewBadge-ek8zF_U($accent, (Composer)var3_2, RecomposeScopeImplKt.updateChangedFlags((int)(var2_1 | 1)));
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[EpisodeDensity.values().length];
            try {
                nArray[EpisodeDensity.Comfortable.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[EpisodeDensity.Compact.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[EpisodeDensity.Dense.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

