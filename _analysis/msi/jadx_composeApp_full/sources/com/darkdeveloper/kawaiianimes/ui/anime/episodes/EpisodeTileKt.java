package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.Indication;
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
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EpisodeTile.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeTileKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000l\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\u001as\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0001b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c¢\u0006\u0002\u0010\u0018\u001a=\u0010\u001d\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c¢\u0006\u0002\u0010 \u001a=\u0010!\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c¢\u0006\u0002\u0010 \u001a?\u0010\"\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c¢\u0006\u0004\b&\u0010'\u001a9\u0010(\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u0004H\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c¢\u0006\u0004\b*\u0010+\u001a)\u0010,\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0004H\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c¢\u0006\u0004\b-\u0010.\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u000e\u0010/\u001a\u000200X\u0082T¢\u0006\u0002\n\u0000¨\u00061²\u0006\n\u00102\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u00103\u001a\u00020\u0004X\u008a\u0084\u0002²\u0006\n\u00104\u001a\u00020\u0004X\u008a\u0084\u0002"}, d2 = {"TileShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "SmallShape", "ViewedGreen", "Landroidx/compose/ui/graphics/Color;", "J", "EpisodeTile", "", "episode", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "languages", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "state", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeTileState;", "density", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeDensity;", "focused", "", "onClick", "Lkotlin/Function0;", "onToggleViewed", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeTileState;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeDensity;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ComfortableContent", "alpha", "", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;Ljava/util/List;FLandroidx/compose/runtime/Composer;I)V", "CompactContent", "Flags", "width", "Landroidx/compose/ui/unit/Dp;", "height", "Flags-73KfpEQ", "(Ljava/util/List;FFLandroidx/compose/runtime/Composer;I)V", "Marker", "accent", "Marker-XO-JAsU", "(Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeTileState;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeDensity;JLandroidx/compose/runtime/Composer;I)V", "NewBadge", "NewBadge-ek8zF_U", "(JLandroidx/compose/runtime/Composer;I)V", "TILE_MS", "", "KawaiiAnimesKMP:composeApp", "hovered", "ring", "background"})
@SourceDebugExtension({"SMAP\nEpisodeTile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeTile.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeTileKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,208:1\n1047#2,6:209\n142#3:215\n142#3:247\n142#3:284\n142#3:285\n142#3:317\n142#3:322\n142#3:363\n142#3:432\n142#3:470\n142#3:471\n142#3:476\n142#3:511\n142#3:517\n142#3:518\n142#3:519\n142#3:523\n142#3:524\n70#4:216\n68#4,8:217\n70#4:248\n67#4,9:249\n77#4:283\n70#4:286\n68#4,8:287\n77#4:321\n70#4:323\n67#4,9:324\n77#4:358\n77#4:362\n81#5,6:225\n88#5,6:240\n81#5,6:258\n88#5,6:273\n96#5:282\n81#5,6:295\n88#5,6:310\n96#5:320\n81#5,6:333\n88#5,6:348\n96#5:357\n96#5:361\n81#5,6:373\n88#5,6:388\n81#5,6:406\n88#5,6:421\n96#5:430\n96#5:435\n81#5,6:448\n88#5,6:463\n96#5:474\n81#5,6:488\n88#5,6:503\n96#5:515\n402#6,9:231\n411#6:246\n402#6,9:264\n411#6,3:279\n402#6,9:301\n411#6:316\n412#6,2:318\n402#6,9:339\n411#6,3:354\n412#6,2:359\n402#6,9:379\n411#6:394\n402#6,9:412\n411#6,3:427\n412#6,2:433\n402#6,9:454\n411#6:469\n412#6,2:472\n402#6,9:494\n411#6:509\n412#6,2:513\n87#7:364\n85#7,8:365\n87#7:395\n83#7,10:396\n94#7:431\n94#7:436\n87#7:437\n83#7,10:438\n94#7:475\n99#8:477\n95#8,10:478\n106#8:516\n2199#9:510\n2200#9:512\n85#10:520\n85#10:521\n85#10:522\n*S KotlinDebug\n*F\n+ 1 EpisodeTile.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeTileKt\n*L\n74#1:209,6\n104#1:215\n114#1:247\n121#1:284\n122#1:285\n127#1:317\n135#1:322\n147#1:363\n154#1:432\n163#1:470\n164#1:471\n172#1:476\n173#1:511\n181#1:517\n187#1:518\n203#1:519\n49#1:523\n50#1:524\n100#1:216\n100#1:217,8\n114#1:248\n114#1:249,9\n114#1:283\n118#1:286\n118#1:287,8\n118#1:321\n131#1:323\n131#1:324,9\n131#1:358\n100#1:362\n100#1:225,6\n100#1:240,6\n114#1:258,6\n114#1:273,6\n114#1:282\n118#1:295,6\n118#1:310,6\n118#1:320\n131#1:333,6\n131#1:348,6\n131#1:357\n100#1:361\n146#1:373,6\n146#1:388,6\n150#1:406,6\n150#1:421,6\n150#1:430\n146#1:435\n160#1:448,6\n160#1:463,6\n160#1:474\n172#1:488,6\n172#1:503,6\n172#1:515\n100#1:231,9\n100#1:246\n114#1:264,9\n114#1:279,3\n118#1:301,9\n118#1:316\n118#1:318,2\n131#1:339,9\n131#1:354,3\n100#1:359,2\n146#1:379,9\n146#1:394\n150#1:412,9\n150#1:427,3\n146#1:433,2\n160#1:454,9\n160#1:469\n160#1:472,2\n172#1:494,9\n172#1:509\n172#1:513,2\n146#1:364\n146#1:365,8\n150#1:395\n150#1:396,10\n150#1:431\n146#1:436\n160#1:437\n160#1:438,10\n160#1:475\n172#1:477\n172#1:478,10\n172#1:516\n173#1:510\n173#1:512\n75#1:520\n77#1:521\n87#1:522\n*E\n"})
public final class EpisodeTileKt {
    private static final RoundedCornerShape TileShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f));
    private static final RoundedCornerShape SmallShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10.0f));
    private static final long ViewedGreen = ColorKt.Color(4283215696L);
    private static final int TILE_MS = 190;

    /* JADX INFO: compiled from: EpisodeTile.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeTileKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EpisodeDensity.values().length];
            try {
                iArr[EpisodeDensity.Comfortable.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EpisodeDensity.Compact.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EpisodeDensity.Dense.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit EpisodeTile$lambda$5(Episode $episode, List $languages, EpisodeTileState $state, EpisodeDensity $density, boolean $focused, Function0 $onClick, Function0 $onToggleViewed, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        EpisodeTile($episode, $languages, $state, $density, $focused, $onClick, $onToggleViewed, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit ComfortableContent$lambda$1(Episode $episode, List $languages, float $alpha, int $$changed, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        ComfortableContent($episode, $languages, $alpha, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit CompactContent$lambda$1(Episode $episode, List $languages, float $alpha, int $$changed, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        CompactContent($episode, $languages, $alpha, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit Flags_73KfpEQ$lambda$0(List $languages, float $width, float $height, int $$changed, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        m812Flags73KfpEQ($languages, $width, $height, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit Flags_73KfpEQ$lambda$2(List $languages, float $width, float $height, int $$changed, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        m812Flags73KfpEQ($languages, $width, $height, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit Marker_XO_JAsU$lambda$0(EpisodeTileState $state, EpisodeDensity $density, long $accent, int $$changed, Composer $composer, int $force) {
        m813MarkerXOJAsU($state, $density, $accent, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit NewBadge_ek8zF_U$lambda$0(long $accent, int $$changed, Composer $composer, int $force) {
        m814NewBadgeek8zF_U($accent, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x0290  */
    /* JADX WARN: Code duplicated, block: B:102:0x0297  */
    /* JADX WARN: Code duplicated, block: B:103:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:105:0x02af  */
    /* JADX WARN: Code duplicated, block: B:106:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:108:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:109:0x02de  */
    /* JADX WARN: Code duplicated, block: B:115:0x031d  */
    /* JADX WARN: Code duplicated, block: B:120:0x034f  */
    /* JADX WARN: Code duplicated, block: B:124:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:127:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:128:0x0407  */
    /* JADX WARN: Code duplicated, block: B:131:0x0488  */
    /* JADX WARN: Code duplicated, block: B:132:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:133:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:134:0x0515  */
    /* JADX WARN: Code duplicated, block: B:138:0x0547  */
    /* JADX WARN: Code duplicated, block: B:139:0x054f  */
    /* JADX WARN: Code duplicated, block: B:142:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:145:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:146:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:149:0x0652  */
    /* JADX WARN: Code duplicated, block: B:151:0x0675  */
    /* JADX WARN: Code duplicated, block: B:152:0x067d  */
    /* JADX WARN: Code duplicated, block: B:155:0x068c  */
    /* JADX WARN: Code duplicated, block: B:156:0x0694  */
    /* JADX WARN: Code duplicated, block: B:159:0x0703  */
    /* JADX WARN: Code duplicated, block: B:162:0x0717  */
    /* JADX WARN: Code duplicated, block: B:163:0x0723  */
    /* JADX WARN: Code duplicated, block: B:166:0x079e  */
    /* JADX WARN: Code duplicated, block: B:167:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:169:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:182:0x093a  */
    /* JADX WARN: Code duplicated, block: B:186:0x095a  */
    /* JADX WARN: Code duplicated, block: B:189:0x096c  */
    /* JADX WARN: Code duplicated, block: B:192:0x0988 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x0180  */
    /* JADX WARN: Code duplicated, block: B:70:0x0184  */
    /* JADX WARN: Code duplicated, block: B:73:0x0191  */
    /* JADX WARN: Code duplicated, block: B:75:0x019a  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:85:0x0208  */
    /* JADX WARN: Code duplicated, block: B:86:0x020e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0218  */
    /* JADX WARN: Code duplicated, block: B:90:0x0221  */
    /* JADX WARN: Code duplicated, block: B:92:0x0228  */
    /* JADX WARN: Code duplicated, block: B:93:0x022d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0235  */
    /* JADX WARN: Code duplicated, block: B:96:0x0249  */
    /* JADX WARN: Code duplicated, block: B:99:0x027c  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1754365253, startOffset = 2698, endOffset = 5980)
    @Composable
    public static final void EpisodeTile(Episode episode, List<? extends AnimeLanguage> list, EpisodeTileState state, EpisodeDensity density, boolean focused, Function0<Unit> function0, Function0<Unit> function1, Modifier modifier, Composer $composer, int $changed, int i) throws NoWhenBranchMatchedException {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        long accent;
        Object it$iv;
        Object obj;
        State hovered$delegate;
        RoundedCornerShape roundedCornerShape;
        long j;
        long j2;
        float f;
        float numberAlpha;
        float f2;
        Function0 factory$iv$iv$iv;
        BoxScope $this$EpisodeTile_u24lambda_u244;
        float f3;
        Function0 factory$iv$iv$iv2;
        float f4;
        float f5;
        Function0 factory$iv$iv$iv3;
        float f6;
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intrinsics.checkNotNullParameter(list, "languages");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(density, "density");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(function1, "onToggleViewed");
        Composer $composer2 = $composer.startRestartGroup(1754365253);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(episode) : $composer2.changedInstance(episode) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(state) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(density.ordinal()) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(focused) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 1048576 : 524288;
        }
        if ((i & 128) == 0) {
            if (($changed & User32.WS_CAPTION) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 8388608 : 4194304;
            }
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 128) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1754365253, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeTile (EpisodeTile.kt:71)");
                }
                accent = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU();
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                InteractionSource interactionSource = (MutableInteractionSource) obj;
                hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6);
                if (density == EpisodeDensity.Comfortable) {
                    roundedCornerShape = TileShape;
                } else {
                    roundedCornerShape = SmallShape;
                }
                RoundedCornerShape shape = roundedCornerShape;
                if (focused) {
                    j = Color.Companion.getWhite-0d7_KjU();
                } else if (state.getSelected()) {
                    j = accent;
                } else if (EpisodeTile$lambda$1(hovered$delegate)) {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.06f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(TILE_MS, 0, (Easing) null, 6, (Object) null), "episodeRing", (Function1) null, $composer2, 432, 8);
                if (focused) {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else if (state.getSelected()) {
                    j2 = Color.copy-wmQWz5c$default(accent, 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else if (EpisodeTile$lambda$1(hovered$delegate)) {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.13f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else if (state.getViewed()) {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.04f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.09f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(TILE_MS, 0, (Easing) null, 6, (Object) null), "episodeBackground", (Function1) null, $composer2, 432, 8);
                if (state.getViewed() || focused) {
                    f = 1.0f;
                } else {
                    f = 0.4f;
                }
                numberAlpha = f;
                Modifier modifier2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, (Shape) shape), ((Color) background$delegate.getValue()).unbox-impl(), (Shape) null, 2, (Object) null);
                if (!focused || state.getSelected()) {
                    f2 = Dp.constructor-impl(2.0f);
                } else {
                    f2 = Dp.constructor-impl(1.0f);
                }
                Modifier modifier$iv = ClickableKt.combinedClickable-auXiCPI$default(HoverableKt.hoverable$default(BorderKt.border-xT4_qwU(modifier2, f2, ((Color) ring$delegate.getValue()).unbox-impl(), (Shape) shape), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, false, (String) null, (Role) null, (String) null, function1, (Function0) null, false, function0, 444, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                $this$EpisodeTile_u24lambda_u244 = BoxScopeInstance.INSTANCE;
                switch (WhenMappings.$EnumSwitchMapping$0[density.ordinal()]) {
                    case 1:
                        $composer2.startReplaceGroup(-203070498);
                        ComfortableContent(episode, list, numberAlpha, $composer2, Episode.$stable | (14 & $dirty) | (112 & $dirty));
                        $composer2.endReplaceGroup();
                        Unit unit = Unit.INSTANCE;
                        break;
                    case 2:
                        $composer2.startReplaceGroup(-203067622);
                        CompactContent(episode, list, numberAlpha, $composer2, Episode.$stable | (14 & $dirty) | (112 & $dirty));
                        $composer2.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                        break;
                    case 3:
                        $composer2.startReplaceGroup(-203064934);
                        CompactContent(episode, list, numberAlpha, $composer2, Episode.$stable | (14 & $dirty) | (112 & $dirty));
                        $composer2.endReplaceGroup();
                        Unit unit3 = Unit.INSTANCE;
                        break;
                    default:
                        $composer2.startReplaceGroup(-203072147);
                        $composer2.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                }
                Modifier modifierAlign = $this$EpisodeTile_u24lambda_u244.align(Modifier.Companion, Alignment.Companion.getTopEnd());
                if (density == EpisodeDensity.Dense) {
                    f3 = Dp.constructor-impl(4.0f);
                } else {
                    f3 = Dp.constructor-impl(8.0f);
                }
                Modifier modifier$iv2 = PaddingKt.padding-3ABfNKs(modifierAlign, f3);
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
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                m813MarkerXOJAsU(state, density, accent, $composer2, (14 & ($dirty >> 6)) | (112 & ($dirty >> 6)));
                $composer2.endNode();
                if (state.getSelected()) {
                    $composer2.startReplaceGroup(-1999771089);
                    Modifier modifierAlign2 = $this$EpisodeTile_u24lambda_u244.align(Modifier.Companion, Alignment.Companion.getTopStart());
                    if (density == EpisodeDensity.Dense) {
                        f4 = Dp.constructor-impl(3.0f);
                    } else {
                        f4 = Dp.constructor-impl(8.0f);
                    }
                    Modifier modifier3 = PaddingKt.padding-3ABfNKs(modifierAlign2, f4);
                    if (density == EpisodeDensity.Dense) {
                        f5 = Dp.constructor-impl(12.0f);
                    } else {
                        f5 = Dp.constructor-impl(18.0f);
                    }
                    Modifier modifier$iv3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(modifier3, f5), RoundedCornerShapeKt.getCircleShape()), accent, (Shape) null, 2, (Object) null);
                    Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                    MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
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
                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                    ImageVector check = CheckKt.getCheck(Icons.Rounded.INSTANCE);
                    long j3 = Color.Companion.getWhite-0d7_KjU();
                    Modifier modifier4 = Modifier.Companion;
                    if (density == EpisodeDensity.Dense) {
                        f6 = Dp.constructor-impl(9.0f);
                    } else {
                        f6 = Dp.constructor-impl(13.0f);
                    }
                    IconKt.Icon-ww6aTOc(check, "Seleccionado", SizeKt.size-3ABfNKs(modifier4, f6), j3, $composer2, 3120, 0);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1999179113);
                    $composer2.endReplaceGroup();
                }
                if (state.getProgress() > 0.0f || state.getProgress() >= 1.0f) {
                    $composer2.startReplaceGroup(-1998751561);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1999110975);
                    Modifier modifier$iv4 = BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default($this$EpisodeTile_u24lambda_u244.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.14f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                    MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                    Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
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
                    BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), state.getProgress()), accent, (Shape) null, 2, (Object) null), $composer2, 0);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier5 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return EpisodeTile$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i2 = $dirty;
        i3 = User32.WS_CAPTION;
        $dirty = i2 | i3;
        if (($dirty & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 128) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1754365253, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeTile (EpisodeTile.kt:71)");
            }
            accent = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU();
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv2);
                obj = value$iv2;
            } else {
                obj = it$iv;
            }
            InteractionSource interactionSource2 = (MutableInteractionSource) obj;
            hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource2, $composer2, 6);
            if (density == EpisodeDensity.Comfortable) {
                roundedCornerShape = TileShape;
            } else {
                roundedCornerShape = SmallShape;
            }
            RoundedCornerShape shape2 = roundedCornerShape;
            if (focused) {
                j = Color.Companion.getWhite-0d7_KjU();
            } else if (state.getSelected()) {
                j = accent;
            } else if (EpisodeTile$lambda$1(hovered$delegate)) {
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.06f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State ring$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(TILE_MS, 0, (Easing) null, 6, (Object) null), "episodeRing", (Function1) null, $composer2, 432, 8);
            if (focused) {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else if (state.getSelected()) {
                j2 = Color.copy-wmQWz5c$default(accent, 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else if (EpisodeTile$lambda$1(hovered$delegate)) {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.13f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else if (state.getViewed()) {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.04f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.09f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State background$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(TILE_MS, 0, (Easing) null, 6, (Object) null), "episodeBackground", (Function1) null, $composer2, 432, 8);
            if (state.getViewed()) {
                f = 1.0f;
            } else {
                f = 1.0f;
            }
            numberAlpha = f;
            Modifier modifier6 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, (Shape) shape2), ((Color) background$delegate2.getValue()).unbox-impl(), (Shape) null, 2, (Object) null);
            if (focused) {
                f2 = Dp.constructor-impl(2.0f);
            } else {
                f2 = Dp.constructor-impl(2.0f);
            }
            Modifier modifier$iv5 = ClickableKt.combinedClickable-auXiCPI$default(HoverableKt.hoverable$default(BorderKt.border-xT4_qwU(modifier6, f2, ((Color) ring$delegate2.getValue()).unbox-impl(), (Shape) shape2), interactionSource2, false, 2, (Object) null), interactionSource2, (Indication) null, false, (String) null, (Role) null, (String) null, function1, (Function0) null, false, function0, 444, (Object) null);
            Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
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
            $this$EpisodeTile_u24lambda_u244 = BoxScopeInstance.INSTANCE;
            switch (WhenMappings.$EnumSwitchMapping$0[density.ordinal()]) {
                case 1:
                    $composer2.startReplaceGroup(-203070498);
                    ComfortableContent(episode, list, numberAlpha, $composer2, Episode.$stable | (14 & $dirty) | (112 & $dirty));
                    $composer2.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                    break;
                case 2:
                    $composer2.startReplaceGroup(-203067622);
                    CompactContent(episode, list, numberAlpha, $composer2, Episode.$stable | (14 & $dirty) | (112 & $dirty));
                    $composer2.endReplaceGroup();
                    Unit unit5 = Unit.INSTANCE;
                    break;
                case 3:
                    $composer2.startReplaceGroup(-203064934);
                    CompactContent(episode, list, numberAlpha, $composer2, Episode.$stable | (14 & $dirty) | (112 & $dirty));
                    $composer2.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                    break;
                default:
                    $composer2.startReplaceGroup(-203072147);
                    $composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            Modifier modifierAlign3 = $this$EpisodeTile_u24lambda_u244.align(Modifier.Companion, Alignment.Companion.getTopEnd());
            if (density == EpisodeDensity.Dense) {
                f3 = Dp.constructor-impl(4.0f);
            } else {
                f3 = Dp.constructor-impl(8.0f);
            }
            Modifier modifier$iv6 = PaddingKt.padding-3ABfNKs(modifierAlign3, f3);
            MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
            m813MarkerXOJAsU(state, density, accent, $composer2, (14 & ($dirty >> 6)) | (112 & ($dirty >> 6)));
            $composer2.endNode();
            if (state.getSelected()) {
                $composer2.startReplaceGroup(-1999771089);
                Modifier modifierAlign4 = $this$EpisodeTile_u24lambda_u244.align(Modifier.Companion, Alignment.Companion.getTopStart());
                if (density == EpisodeDensity.Dense) {
                    f4 = Dp.constructor-impl(3.0f);
                } else {
                    f4 = Dp.constructor-impl(8.0f);
                }
                Modifier modifier7 = PaddingKt.padding-3ABfNKs(modifierAlign4, f4);
                if (density == EpisodeDensity.Dense) {
                    f5 = Dp.constructor-impl(12.0f);
                } else {
                    f5 = Dp.constructor-impl(18.0f);
                }
                Modifier modifier$iv7 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(modifier7, f5), RoundedCornerShapeKt.getCircleShape()), accent, (Shape) null, 2, (Object) null);
                Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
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
                BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                ImageVector check2 = CheckKt.getCheck(Icons.Rounded.INSTANCE);
                long j4 = Color.Companion.getWhite-0d7_KjU();
                Modifier modifier8 = Modifier.Companion;
                if (density == EpisodeDensity.Dense) {
                    f6 = Dp.constructor-impl(9.0f);
                } else {
                    f6 = Dp.constructor-impl(13.0f);
                }
                IconKt.Icon-ww6aTOc(check2, "Seleccionado", SizeKt.size-3ABfNKs(modifier8, f6), j4, $composer2, 3120, 0);
                $composer2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1999179113);
                $composer2.endReplaceGroup();
            }
            if (state.getProgress() > 0.0f) {
                $composer2.startReplaceGroup(-1998751561);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1998751561);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier9 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return EpisodeTile$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
    }

    private static final boolean EpisodeTile$lambda$1(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -134453539, startOffset = 6002, endOffset = 6633)
    @Composable
    private static final void ComfortableContent(Episode episode, List<? extends AnimeLanguage> list, float alpha, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Composer $composer2 = $composer.startRestartGroup(-134453539);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(episode) : $composer2.changedInstance(episode) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(alpha) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-134453539, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.ComfortableContent (EpisodeTile.kt:144)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(14.0f), Dp.constructor-impl(12.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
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
            Modifier modifier$iv2 = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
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
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("EPISODIO", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f * alpha, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1.4d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102260742, 0, 261802);
            TextKt.Text-Nvy7gAk(String.valueOf(episode.getNumber()), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), alpha, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(28), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597440, 0, 262058);
            $composer2.endNode();
            m812Flags73KfpEQ(list, Dp.constructor-impl(18.0f), Dp.constructor-impl(12.0f), $composer2, 432 | (14 & ($dirty >> 3)));
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return ComfortableContent$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1687937830, startOffset = 6655, endOffset = 7138)
    @Composable
    private static final void CompactContent(Episode episode, List<? extends AnimeLanguage> list, float alpha, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Composer $composer2 = $composer.startRestartGroup(-1687937830);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(episode) : $composer2.changedInstance(episode) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(alpha) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1687937830, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.CompactContent (EpisodeTile.kt:158)");
            }
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getCenter();
            Modifier modifier$iv = Modifier.Companion;
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 54);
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
            TextKt.Text-Nvy7gAk(String.valueOf(episode.getNumber()), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), alpha, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597440, 0, 262058);
            if (!(!list.isEmpty())) {
                $composer2.startReplaceGroup(450887570);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(450778977);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(3.0f)), $composer2, 6);
                m812Flags73KfpEQ(list, Dp.constructor-impl(14.0f), Dp.constructor-impl(10.0f), $composer2, 432 | (14 & ($dirty >> 3)));
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return CompactContent$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -887882588, startOffset = 7160, endOffset = 7484)
    @Composable
    /* JADX INFO: renamed from: Flags-73KfpEQ, reason: not valid java name */
    private static final void m812Flags73KfpEQ(List<? extends AnimeLanguage> list, float width, float height, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Composer $composer2 = $composer.startRestartGroup(-887882588);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(width) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(height) ? 256 : 128;
        }
        if ($composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-887882588, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.Flags (EpisodeTile.kt:169)");
            }
            if (list.isEmpty()) {
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                        return Flags_73KfpEQ$lambda$0(r1, r2, r3, r4, v4, v5);
                    });
                    return;
                }
                return;
            }
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(3.0f));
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
            $composer2.startReplaceGroup(687667093);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                LanguageFlagIconKt.m1014LanguageFlagIconmkeQTyY((AnimeLanguage) it.next(), null, width, height, Dp.constructor-impl(2.0f), $composer2, 24576 | (896 & ($dirty << 3)) | (7168 & ($dirty << 3)), 2);
            }
            $composer2.endReplaceGroup();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope((v4, v5) -> {
                return Flags_73KfpEQ$lambda$2(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 215734559, startOffset = 7506, endOffset = 8004)
    @Composable
    /* JADX INFO: renamed from: Marker-XO-JAsU, reason: not valid java name */
    private static final void m813MarkerXOJAsU(EpisodeTileState state, EpisodeDensity density, long accent, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(215734559);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(state) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(density.ordinal()) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(accent) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(215734559, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.Marker (EpisodeTile.kt:177)");
            }
            boolean dense = density == EpisodeDensity.Dense;
            if (state.isNew() && dense) {
                $composer2.startReplaceGroup(1162486460);
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(7.0f)), RoundedCornerShapeKt.getCircleShape()), accent, (Shape) null, 2, (Object) null), $composer2, 0);
                $composer2.endReplaceGroup();
            } else if (state.isNew()) {
                $composer2.startReplaceGroup(1162489135);
                m814NewBadgeek8zF_U(accent, $composer2, 14 & ($dirty >> 6));
                $composer2.endReplaceGroup();
            } else if (state.getViewed()) {
                $composer2.startReplaceGroup(1677471040);
                IconKt.Icon-ww6aTOc(CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE), "Visto", SizeKt.size-3ABfNKs(Modifier.Companion, dense ? Dp.constructor-impl(12.0f) : Dp.constructor-impl(18.0f)), ViewedGreen, $composer2, 3120, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1677664387);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return Marker_XO_JAsU$lambda$0(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1261920547, startOffset = 8026, endOffset = 8380)
    @Composable
    /* JADX INFO: renamed from: NewBadge-ek8zF_U, reason: not valid java name */
    private static final void m814NewBadgeek8zF_U(long accent, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1261920547);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(accent) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1261920547, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.NewBadge (EpisodeTile.kt:192)");
            }
            TextKt.Text-Nvy7gAk("NUEVO", PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), accent, (Shape) null, 2, (Object) null), Dp.constructor-impl(8.0f), Dp.constructor-impl(3.0f)), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(9), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, TextUnitKt.getSp(1), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102261126, 0, 261800);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return NewBadge_ek8zF_U$lambda$0(r1, r2, v2, v3);
            });
        }
    }
}
