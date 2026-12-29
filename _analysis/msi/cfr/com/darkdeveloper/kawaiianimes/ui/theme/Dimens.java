/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.material3.adaptive.WindowAdaptiveInfo
 *  androidx.compose.material3.adaptive.WindowAdaptiveInfoKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.platform.WindowInfo
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.DpSize
 *  androidx.compose.ui.unit.TextUnit
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.theme;

import androidx.compose.material3.adaptive.WindowAdaptiveInfo;
import androidx.compose.material3.adaptive.WindowAdaptiveInfoKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.theme.AdaptiveLayoutInfo;
import com.darkdeveloper.kawaiianimes.ui.theme.DimensKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens_desktopKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\be\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0010\u001a\u00020\u0011H\u0007b\u0002\b\u0013\u00a2\u0006\u0002\u0010\u0012J\u0011\u0010\u0014\u001a\u00020\u0015H\u0007b\u0002\b\u0013\u00a2\u0006\u0002\u0010\u0016J\u0011\u0010\u0017\u001a\u00020\u0018H\u0007b\u0002\b\u0013\u00a2\u0006\u0002\u0010\u0019J\u0011\u0010\u001a\u001a\u00020\u0018H\u0007b\u0002\b\u0013\u00a2\u0006\u0002\u0010\u0019J\u0011\u0010\u001b\u001a\u00020\u0018H\u0007b\u0002\b\u0013\u00a2\u0006\u0002\u0010\u0019J\u0011\u0010\u001c\u001a\u00020\u0015H\u0003b\u0002\b\u0013\u00a2\u0006\u0002\u0010\u0016J/\u0010\u001d\u001a\u0002H\u001e\"\u0004\b\u0000\u0010\u001e2\u0006\u0010\u001f\u001a\u0002H\u001e2\u0006\u0010 \u001a\u0002H\u001e2\u0006\u0010!\u001a\u0002H\u001eH\u0003b\u0002\b\u0013\u00a2\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b$\u0010%J\u0013\u0010&\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b'\u0010%J\u0013\u0010(\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b)\u0010%J\u0013\u0010*\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b+\u0010%J\u0013\u0010,\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b-\u0010%J\u0013\u0010.\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b/\u0010%J\u0013\u00100\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b1\u0010%J\u0013\u00102\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b3\u0010%J\u0013\u00104\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b5\u0010%J\u0013\u00106\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b7\u0010%J\u0013\u00108\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b9\u0010%J\u0013\u0010:\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b;\u0010%J\u0013\u0010<\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b=\u0010%J\u0013\u0010>\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b@\u0010AJ\u0013\u0010B\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bC\u0010AJ\u0013\u0010D\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bE\u0010AJ\u0013\u0010F\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bG\u0010AJ\u0013\u0010H\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bI\u0010AJ\u0013\u0010J\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bK\u0010AJ\u0013\u0010L\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bM\u0010AJ\u0013\u0010N\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bO\u0010%J\u0013\u0010P\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bQ\u0010%J\u0013\u0010R\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bS\u0010%J\u0013\u0010T\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bU\u0010%J\u0011\u0010V\u001a\u00020\u0015H\u0003b\u0002\b\u0013\u00a2\u0006\u0002\u0010\u0016J/\u0010W\u001a\u0002H\u001e\"\u0004\b\u0000\u0010\u001e2\u0006\u0010X\u001a\u0002H\u001e2\u0006\u0010Y\u001a\u0002H\u001e2\u0006\u0010Z\u001a\u0002H\u001eH\u0003b\u0002\b\u0013\u00a2\u0006\u0002\u0010\"J\u0013\u0010[\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b\\\u0010AJ\u0013\u0010]\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b^\u0010AJ\u0013\u0010_\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b`\u0010AJ\u0013\u0010a\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bb\u0010AJ\u0013\u0010c\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bd\u0010AJ\u0013\u0010e\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bf\u0010%J\u0013\u0010g\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bh\u0010%J\u0013\u0010i\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bj\u0010%J\u0013\u0010k\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bl\u0010%J\u0013\u0010m\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bn\u0010AJ\u0013\u0010o\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bp\u0010AJ\u0013\u0010q\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\br\u0010%J\u0013\u0010s\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bt\u0010%J\u0013\u0010u\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bv\u0010%J\u0013\u0010w\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bx\u0010AJ\u0013\u0010y\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0004\bz\u0010AJ\u0013\u0010{\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b|\u0010AJ\u0013\u0010}\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0004\b~\u0010AJ\u0014\u0010\u007f\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0005\b\u0080\u0001\u0010AJ\u0015\u0010\u0081\u0001\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0005\b\u0082\u0001\u0010AJ\u0015\u0010\u0083\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0005\b\u0084\u0001\u0010%J\u0015\u0010\u0085\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0005\b\u0086\u0001\u0010%J\u0015\u0010\u0087\u0001\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0005\b\u0088\u0001\u0010AJ\u0012\u0010\u0089\u0001\u001a\u00020\u0005H\u0007b\u0002\b\u0013\u00a2\u0006\u0002\u0010%J\u0015\u0010\u008a\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0005\b\u008b\u0001\u0010%J\u0015\u0010\u008c\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0005\b\u008d\u0001\u0010%J\u0015\u0010\u008e\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0005\b\u008f\u0001\u0010%J\u0015\u0010\u0090\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0005\b\u0091\u0001\u0010%J\u0015\u0010\u0092\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0005\b\u0093\u0001\u0010%J\u0015\u0010\u0094\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0005\b\u0095\u0001\u0010%J\u0015\u0010\u0096\u0001\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0005\b\u0097\u0001\u0010AJ\u0015\u0010\u0098\u0001\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0005\b\u0099\u0001\u0010AJ\u0015\u0010\u009a\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0005\b\u009b\u0001\u0010%J\u0015\u0010\u009c\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0005\b\u009d\u0001\u0010%J\u0015\u0010\u009e\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0005\b\u009f\u0001\u0010%J\u0015\u0010\u00a0\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013\u00a2\u0006\u0005\b\u00a1\u0001\u0010%J\u0015\u0010\u00a2\u0001\u001a\u00020?H\u0007b\u0002\b\u0013\u00a2\u0006\u0005\b\u00a3\u0001\u0010AR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0007\u001a\u00020\b\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\f\u001a\u00020\b\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0013\u0010\u000e\u001a\u00020\b\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000f\u0010\n\u00ca\u0001\u000e\b\u00a5\u0001\u0012\t\b\u00a6\u0001\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u00a4\u0001"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/theme/Dimens;", "", "<init>", "()V", "AspectRatioPoster", "", "AspectRatioEpisode", "CornerRadiusMedium", "Landroidx/compose/ui/unit/Dp;", "getCornerRadiusMedium-D9Ej5fM", "()F", "F", "CornerRadiusLarge", "getCornerRadiusLarge-D9Ej5fM", "SpacingSmall", "getSpacingSmall-D9Ej5fM", "layoutInfo", "Lcom/darkdeveloper/kawaiianimes/ui/theme/AdaptiveLayoutInfo;", "(Landroidx/compose/runtime/Composer;I)Lcom/darkdeveloper/kawaiianimes/ui/theme/AdaptiveLayoutInfo;", "Landroidx/compose/runtime/Composable;", "windowWidthLevel", "", "(Landroidx/compose/runtime/Composer;I)I", "isCompactWindow", "", "(Landroidx/compose/runtime/Composer;I)Z", "isTablet", "showsAllNavigationLabels", "widthLevel", "adaptive", "T", "compact", "medium", "expanded", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", "animeItemWidth", "animeItemWidth-chRvn1I", "(Landroidx/compose/runtime/Composer;I)F", "episodeItemWidth", "episodeItemWidth-chRvn1I", "animeItemSmallWidth", "animeItemSmallWidth-chRvn1I", "bannerHeight", "bannerHeight-chRvn1I", "heroBannerHeight", "heroBannerHeight-chRvn1I", "gridMinSize", "gridMinSize-chRvn1I", "gridItemSpacing", "gridItemSpacing-chRvn1I", "gridContentPadding", "gridContentPadding-chRvn1I", "calendarItemWidth", "calendarItemWidth-chRvn1I", "contentPadding", "contentPadding-chRvn1I", "screenPadding", "screenPadding-chRvn1I", "itemSpacing", "itemSpacing-chRvn1I", "sectionSpacing", "sectionSpacing-chRvn1I", "sectionTitleSize", "Landroidx/compose/ui/unit/TextUnit;", "sectionTitleSize-5XXgJZs", "(Landroidx/compose/runtime/Composer;I)J", "sectionActionSize", "sectionActionSize-5XXgJZs", "itemTitleSize", "itemTitleSize-5XXgJZs", "itemLabelSize", "itemLabelSize-5XXgJZs", "subtitleTextSize", "subtitleTextSize-5XXgJZs", "overviewTextSize", "overviewTextSize-5XXgJZs", "cardTitleSize", "cardTitleSize-5XXgJZs", "smallIconSize", "smallIconSize-chRvn1I", "mediumIconSize", "mediumIconSize-chRvn1I", "animeStatsIconSize", "animeStatsIconSize-chRvn1I", "animeStatsVerticalPadding", "animeStatsVerticalPadding-chRvn1I", "deviceLevel", "adaptiveDevice", "phone", "tablet", "tabletLarge", "playerTitleSize", "playerTitleSize-5XXgJZs", "playerEpisodeSize", "playerEpisodeSize-5XXgJZs", "playerInfoSize", "playerInfoSize-5XXgJZs", "playerBottomLabelSize", "playerBottomLabelSize-5XXgJZs", "playerTimeSize", "playerTimeSize-5XXgJZs", "playerRewindSize", "playerRewindSize-chRvn1I", "playerPlayPauseSize", "playerPlayPauseSize-chRvn1I", "playerBottomIconSize", "playerBottomIconSize-chRvn1I", "playerFullscreenIconSize", "playerFullscreenIconSize-chRvn1I", "playerFlagSize", "playerFlagSize-5XXgJZs", "playerLanguageLabelSize", "playerLanguageLabelSize-5XXgJZs", "seekbarThumbSize", "seekbarThumbSize-chRvn1I", "seekbarTrackHeight", "seekbarTrackHeight-chRvn1I", "playerSpeedMenuWidth", "playerSpeedMenuWidth-chRvn1I", "playerSpeedTitleSize", "playerSpeedTitleSize-5XXgJZs", "playerSpeedDescSize", "playerSpeedDescSize-5XXgJZs", "dialogTitleSize", "dialogTitleSize-5XXgJZs", "dialogItemSize", "dialogItemSize-5XXgJZs", "dialogLabelSize", "dialogLabelSize-5XXgJZs", "dialogButtonSize", "dialogButtonSize-5XXgJZs", "dialogIconSize", "dialogIconSize-chRvn1I", "overlayIconSize", "overlayIconSize-chRvn1I", "overlayDescSize", "overlayDescSize-5XXgJZs", "overlayCardWidthFraction", "overlayPadding", "overlayPadding-chRvn1I", "profileAvatarSize", "profileAvatarSize-chRvn1I", "profileListCardHeight", "profileListCardHeight-chRvn1I", "profileActionHeight", "profileActionHeight-chRvn1I", "profileSectionSpacing", "profileSectionSpacing-chRvn1I", "profileCardPadding", "profileCardPadding-chRvn1I", "profileStatsValueSize", "profileStatsValueSize-5XXgJZs", "profileHeadingSize", "profileHeadingSize-5XXgJZs", "episodeGridMinSize", "episodeGridMinSize-chRvn1I", "episodeGridSpacing", "episodeGridSpacing-chRvn1I", "episodeGridCardHeight", "episodeGridCardHeight-chRvn1I", "episodeScreenPadding", "episodeScreenPadding-chRvn1I", "episodeNumberSize", "episodeNumberSize-5XXgJZs", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nDimens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Dimens.kt\ncom/darkdeveloper/kawaiianimes/ui/theme/Dimens\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,458:1\n75#2:459\n75#2:460\n142#3:461\n142#3:462\n142#3:463\n142#3:464\n142#3:465\n142#3:466\n142#3:467\n142#3:468\n142#3:469\n142#3:470\n142#3:471\n142#3:472\n142#3:473\n142#3:474\n142#3:475\n142#3:476\n142#3:477\n142#3:478\n142#3:479\n142#3:480\n142#3:481\n142#3:482\n142#3:483\n142#3:484\n142#3:485\n142#3:486\n142#3:487\n142#3:488\n142#3:489\n142#3:490\n142#3:491\n142#3:492\n142#3:493\n142#3:494\n142#3:495\n142#3:496\n142#3:497\n142#3:498\n142#3:499\n*S KotlinDebug\n*F\n+ 1 Dimens.kt\ncom/darkdeveloper/kawaiianimes/ui/theme/Dimens\n*L\n123#1:459\n124#1:460\n166#1:461\n170#1:462\n174#1:463\n178#1:464\n182#1:465\n191#1:466\n195#1:467\n199#1:468\n203#1:469\n209#1:470\n213#1:471\n217#1:472\n221#1:473\n256#1:474\n259#1:475\n263#1:476\n267#1:477\n318#1:478\n322#1:479\n326#1:480\n330#1:481\n342#1:482\n346#1:483\n352#1:484\n383#1:485\n389#1:486\n401#1:487\n407#1:488\n411#1:489\n415#1:490\n419#1:491\n423#1:492\n437#1:493\n441#1:494\n445#1:495\n449#1:496\n110#1:497\n111#1:498\n115#1:499\n*E\n"})
public final class Dimens {
    public static final Dimens INSTANCE = new Dimens();
    private static float AspectRatioPoster = 0.66f;
    private static float AspectRatioEpisode = 1.6f;
    private static final float CornerRadiusMedium = Dp.constructor-impl((float)8.0f);
    private static final float CornerRadiusLarge = Dp.constructor-impl((float)12.0f);
    private static final float SpacingSmall = Dp.constructor-impl((float)6.0f);
    @JvmField
    private static int $stable;

    private Dimens() {
    }

    public static float getCornerRadiusMedium-D9Ej5fM() {
        return CornerRadiusMedium;
    }

    public static float getCornerRadiusLarge-D9Ej5fM() {
        return CornerRadiusLarge;
    }

    public static float getSpacingSmall-D9Ej5fM() {
        return SpacingSmall;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-293083525, startOffset=4118, endOffset=4593)
    public static AdaptiveLayoutInfo layoutInfo(Composer $composer, int $changed) {
        void var1_2;
        Composer composer;
        void var3_8;
        long l;
        void this_$iv;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-293083525, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.layoutInfo (Dimens.kt:120)");
        }
        WindowAdaptiveInfo adaptiveInfo = WindowAdaptiveInfoKt.currentWindowAdaptiveInfoV2((Composer)$composer, (int)0);
        CompositionLocal compositionLocal = (CompositionLocal)DimensKt.getLocalAdaptiveWindowSize();
        Composer composer2 = $composer;
        Object object = composer2.consume((CompositionLocal)this_$iv);
        if ((object = (DpSize)object) == null) {
            $composer.startReplaceGroup(1814580170);
            object = (CompositionLocal)CompositionLocalsKt.getLocalWindowInfo();
            Composer composer3 = $composer;
            object = composer3.consume((CompositionLocal)object);
            long l2 = ((WindowInfo)object).getContainerDpSize-MYxV2XQ();
            $composer.endReplaceGroup();
            l = l2;
        } else {
            $composer.startReplaceGroup(1814577969);
            $composer.endReplaceGroup();
            l = object.unbox-impl();
        }
        long windowSize = l;
        object = DimensKt.calculateAdaptiveLayoutInfo(DpSize.getWidth-D9Ej5fM((long)l), DpSize.getHeight-D9Ej5fM((long)var3_8), Dimens_desktopKt.currentAdaptivePlatform(composer, 0), var1_2.getWindowPosture().isTabletop());
        return object;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-225337288, startOffset=4686, endOffset=4739)
    private int windowWidthLevel(Composer $composer, int $changed) {
        void var2_3;
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-225337288, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.windowWidthLevel (Dimens.kt:134)");
        }
        int n = Dimens.layoutInfo((Composer)var1_1, 0xE & var2_3).getWidthLevel();
        return n;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1852953550, startOffset=4761, endOffset=4821)
    public final boolean isCompactWindow(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1852953550, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.isCompactWindow (Dimens.kt:137)");
        }
        boolean bl = Dimens.layoutInfo((Composer)var1_1, 6).isCompactWidth();
        return bl;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1696871057, startOffset=4843, endOffset=4890)
    private boolean isTablet(Composer $composer, int $changed) {
        void var2_3;
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1696871057, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.isTablet (Dimens.kt:140)");
        }
        boolean bl = Dimens.layoutInfo((Composer)var1_1, 0xE & var2_3).isTablet();
        return bl;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1892121953, startOffset=5057, endOffset=5136)
    private boolean showsAllNavigationLabels(Composer $composer, int $changed) {
        void var2_3;
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1892121953, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.showsAllNavigationLabels (Dimens.kt:147)");
        }
        boolean bl = Dimens.layoutInfo((Composer)var1_1, 0xE & var2_3).getShowsAllNavigationLabels();
        return bl;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=385949640, startOffset=5166, endOffset=5208)
    private final int widthLevel(Composer $composer, int $changed) {
        Dimens dimens;
        void var2_3;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)385949640, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.widthLevel (Dimens.kt:150)");
        }
        int n = 0xE & var2_3;
        void var2_4 = dimens;
        dimens = this;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-225337288, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.windowWidthLevel (Dimens.kt:134)");
        }
        int n2 = Dimens.layoutInfo((Composer)var2_4, 0xE & n).getWidthLevel();
        int n3 = n2;
        n3 = n2;
        return n2;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-108753839, startOffset=5238, endOffset=5426)
    private final <T> T adaptive(T compact, T medium, T expanded, Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-108753839, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.adaptive (Dimens.kt:153)");
        }
        int n = 0xE & $changed >> 9;
        Composer composer = $composer;
        Dimens dimens = this;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)385949640, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.widthLevel (Dimens.kt:150)");
        }
        n = 0xE & n;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-225337288, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.windowWidthLevel (Dimens.kt:134)");
        }
        int n2 = Dimens.layoutInfo(composer, 0xE & n).getWidthLevel();
        int n3 = n2;
        n3 = n2;
        void v1 = switch (n2) {
            case 2 -> {
                void var3_3;
                yield var3_3;
            }
            case 1 -> {
                void var2_2;
                yield var2_2;
            }
            default -> var1_1;
        };
        var1_1 = v1;
        return v1;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-2061130528, startOffset=5574, endOffset=5633)
    public final float animeItemWidth-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-2061130528, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.animeItemWidth (Dimens.kt:165)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)145.0f)), Dp.box-impl((float)Dp.constructor-impl((float)160.0f)), Dp.box-impl((float)Dp.constructor-impl((float)190.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-476209607, startOffset=5712, endOffset=5773)
    public final float episodeItemWidth-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-476209607, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.episodeItemWidth (Dimens.kt:169)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)210.0f)), Dp.box-impl((float)Dp.constructor-impl((float)240.0f)), Dp.box-impl((float)Dp.constructor-impl((float)300.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-837741909, startOffset=5879, endOffset=5943)
    public final float animeItemSmallWidth-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-837741909, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.animeItemSmallWidth (Dimens.kt:173)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)110.0f)), Dp.box-impl((float)Dp.constructor-impl((float)125.0f)), Dp.box-impl((float)Dp.constructor-impl((float)150.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=582174068, startOffset=6014, endOffset=6071)
    public final float bannerHeight-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)582174068, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.bannerHeight (Dimens.kt:177)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)340.0f)), Dp.box-impl((float)Dp.constructor-impl((float)380.0f)), Dp.box-impl((float)Dp.constructor-impl((float)420.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-432036722, startOffset=6178, endOffset=6235)
    public final float heroBannerHeight-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-432036722, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.heroBannerHeight (Dimens.kt:181)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)0.0f)), Dp.box-impl((float)Dp.constructor-impl((float)0.0f)), Dp.box-impl((float)Dp.constructor-impl((float)380.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1715399538, startOffset=6495, endOffset=6551)
    public final float gridMinSize-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1715399538, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.gridMinSize (Dimens.kt:190)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)110.0f)), Dp.box-impl((float)Dp.constructor-impl((float)150.0f)), Dp.box-impl((float)Dp.constructor-impl((float)180.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1666342447, startOffset=6633, endOffset=6690)
    public final float gridItemSpacing-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1666342447, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.gridItemSpacing (Dimens.kt:194)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)10.0f)), Dp.box-impl((float)Dp.constructor-impl((float)14.0f)), Dp.box-impl((float)Dp.constructor-impl((float)16.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-2075262657, startOffset=6802, endOffset=6862)
    public final float gridContentPadding-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-2075262657, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.gridContentPadding (Dimens.kt:198)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)10.0f)), Dp.box-impl((float)Dp.constructor-impl((float)14.0f)), Dp.box-impl((float)Dp.constructor-impl((float)18.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=673595258, startOffset=6935, endOffset=6997)
    public final float calendarItemWidth-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)673595258, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.calendarItemWidth (Dimens.kt:202)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)130.0f)), Dp.box-impl((float)Dp.constructor-impl((float)150.0f)), Dp.box-impl((float)Dp.constructor-impl((float)180.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=345533529, startOffset=7164, endOffset=7219)
    public final float contentPadding-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)345533529, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.contentPadding (Dimens.kt:208)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)8.0f)), Dp.box-impl((float)Dp.constructor-impl((float)14.0f)), Dp.box-impl((float)Dp.constructor-impl((float)20.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1126121046, startOffset=7338, endOffset=7392)
    public final float screenPadding-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1126121046, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.screenPadding (Dimens.kt:212)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)8.0f)), Dp.box-impl((float)Dp.constructor-impl((float)14.0f)), Dp.box-impl((float)Dp.constructor-impl((float)20.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-114075307, startOffset=7456, endOffset=7509)
    public final float itemSpacing-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-114075307, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.itemSpacing (Dimens.kt:216)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)14.0f)), Dp.box-impl((float)Dp.constructor-impl((float)16.0f)), Dp.box-impl((float)Dp.constructor-impl((float)20.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1856172129, startOffset=7615, endOffset=7671)
    public final float sectionSpacing-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1856172129, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.sectionSpacing (Dimens.kt:220)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)14.0f)), Dp.box-impl((float)Dp.constructor-impl((float)16.0f)), Dp.box-impl((float)Dp.constructor-impl((float)18.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-589640934, startOffset=7841, endOffset=7905)
    public final long sectionTitleSize-5XXgJZs(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-589640934, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.sectionTitleSize (Dimens.kt:226)");
        }
        long l = this.adaptive(TextUnit.box-impl((long)TextUnitKt.getSp((int)18)), TextUnit.box-impl((long)TextUnitKt.getSp((int)21)), TextUnit.box-impl((long)TextUnitKt.getSp((int)24)), (Composer)var1_1, 3510).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1543174202, startOffset=7986, endOffset=8051)
    public final long sectionActionSize-5XXgJZs(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1543174202, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.sectionActionSize (Dimens.kt:230)");
        }
        long l = this.adaptive(TextUnit.box-impl((long)TextUnitKt.getSp((int)12)), TextUnit.box-impl((long)TextUnitKt.getSp((int)14)), TextUnit.box-impl((long)TextUnitKt.getSp((int)15)), (Composer)var1_1, 3510).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-83951920, startOffset=8151, endOffset=8212)
    public final long itemTitleSize-5XXgJZs(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-83951920, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.itemTitleSize (Dimens.kt:234)");
        }
        long l = this.adaptive(TextUnit.box-impl((long)TextUnitKt.getSp((int)12)), TextUnit.box-impl((long)TextUnitKt.getSp((int)13)), TextUnit.box-impl((long)TextUnitKt.getSp((int)15)), (Composer)var1_1, 3510).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-53748116, startOffset=8308, endOffset=8369)
    public final long itemLabelSize-5XXgJZs(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-53748116, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.itemLabelSize (Dimens.kt:238)");
        }
        long l = this.adaptive(TextUnit.box-impl((long)TextUnitKt.getSp((int)10)), TextUnit.box-impl((long)TextUnitKt.getSp((int)13)), TextUnit.box-impl((long)TextUnitKt.getSp((int)14)), (Composer)var1_1, 3510).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1990432908, startOffset=8449, endOffset=8513)
    public final long subtitleTextSize-5XXgJZs(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1990432908, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.subtitleTextSize (Dimens.kt:242)");
        }
        long l = this.adaptive(TextUnit.box-impl((long)TextUnitKt.getSp((int)12)), TextUnit.box-impl((long)TextUnitKt.getSp((int)14)), TextUnit.box-impl((long)TextUnitKt.getSp((int)16)), (Composer)var1_1, 3510).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=2112604845, startOffset=8586, endOffset=8650)
    public final long overviewTextSize-5XXgJZs(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)2112604845, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.overviewTextSize (Dimens.kt:246)");
        }
        long l = this.adaptive(TextUnit.box-impl((long)TextUnitKt.getSp((int)14)), TextUnit.box-impl((long)TextUnitKt.getSp((int)16)), TextUnit.box-impl((long)TextUnitKt.getSp((int)18)), (Composer)var1_1, 3510).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1332629683, startOffset=8762, endOffset=8823)
    public final long cardTitleSize-5XXgJZs(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1332629683, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.cardTitleSize (Dimens.kt:250)");
        }
        long l = this.adaptive(TextUnit.box-impl((long)TextUnitKt.getSp((int)20)), TextUnit.box-impl((long)TextUnitKt.getSp((int)24)), TextUnit.box-impl((long)TextUnitKt.getSp((int)28)), (Composer)var1_1, 3510).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-228977690, startOffset=8917, endOffset=8972)
    private float smallIconSize-chRvn1I(Composer $composer, int $changed) {
        void var2_3;
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-228977690, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.smallIconSize (Dimens.kt:255)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)18.0f)), Dp.box-impl((float)Dp.constructor-impl((float)28.0f)), Dp.box-impl((float)Dp.constructor-impl((float)32.0f)), (Composer)var1_1, 0x1B6 | 0x1C00 & var2_3 << 9).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1250225968, startOffset=8994, endOffset=9050)
    public final float mediumIconSize-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1250225968, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.mediumIconSize (Dimens.kt:258)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)32.0f)), Dp.box-impl((float)Dp.constructor-impl((float)40.0f)), Dp.box-impl((float)Dp.constructor-impl((float)48.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-738881978, startOffset=9151, endOffset=9211)
    public final float animeStatsIconSize-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-738881978, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.animeStatsIconSize (Dimens.kt:262)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)24.0f)), Dp.box-impl((float)Dp.constructor-impl((float)30.0f)), Dp.box-impl((float)Dp.constructor-impl((float)34.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1126691797, startOffset=9317, endOffset=9384)
    public final float animeStatsVerticalPadding-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1126691797, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.animeStatsVerticalPadding (Dimens.kt:266)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)12.0f)), Dp.box-impl((float)Dp.constructor-impl((float)14.0f)), Dp.box-impl((float)Dp.constructor-impl((float)16.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1757783860, startOffset=9637, endOffset=9686)
    private final int deviceLevel(Composer $composer, int $changed) {
        void var2_3;
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1757783860, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.deviceLevel (Dimens.kt:274)");
        }
        int n = Dimens.layoutInfo((Composer)var1_1, 0xE & var2_3).getDeviceLevel();
        return n;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=21030855, startOffset=9865, endOffset=10062)
    private final <T> T adaptiveDevice(T phone, T tablet, T tabletLarge, Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)21030855, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.adaptiveDevice (Dimens.kt:281)");
        }
        int n = 0xE & $changed >> 9;
        Composer composer = $composer;
        Dimens dimens = this;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1757783860, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.deviceLevel (Dimens.kt:274)");
        }
        int n2 = Dimens.layoutInfo(composer, 0xE & n).getDeviceLevel();
        void v0 = switch (n2) {
            case 2 -> {
                void var3_3;
                yield var3_3;
            }
            case 1 -> {
                void var2_2;
                yield var2_2;
            }
            default -> var1_1;
        };
        var1_1 = v0;
        return v0;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=637909442, startOffset=10493, endOffset=10562)
    public final long playerTitleSize-5XXgJZs(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)637909442, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerTitleSize (Dimens.kt:297)");
        }
        long l = this.adaptiveDevice(TextUnit.box-impl((long)TextUnitKt.getSp((int)16)), TextUnit.box-impl((long)TextUnitKt.getSp((int)22)), TextUnit.box-impl((long)TextUnitKt.getSp((int)28)), (Composer)var1_1, 3510).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1637445861, startOffset=10625, endOffset=10696)
    private long playerEpisodeSize-5XXgJZs(Composer $composer, int $changed) {
        void var2_2;
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1637445861, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerEpisodeSize (Dimens.kt:301)");
        }
        long l = this.adaptiveDevice(TextUnit.box-impl((long)TextUnitKt.getSp((int)14)), TextUnit.box-impl((long)TextUnitKt.getSp((int)18)), TextUnit.box-impl((long)TextUnitKt.getSp((int)22)), (Composer)var1_1, 0x1B6 | 0x1C00 & var2_2 << 9).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1337508438, startOffset=10767, endOffset=10835)
    public final long playerInfoSize-5XXgJZs(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1337508438, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerInfoSize (Dimens.kt:305)");
        }
        long l = this.adaptiveDevice(TextUnit.box-impl((long)TextUnitKt.getSp((int)14)), TextUnit.box-impl((long)TextUnitKt.getSp((int)18)), TextUnit.box-impl((long)TextUnitKt.getSp((int)22)), (Composer)var1_1, 3510).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1171000179, startOffset=10908, endOffset=10983)
    public final long playerBottomLabelSize-5XXgJZs(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1171000179, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerBottomLabelSize (Dimens.kt:309)");
        }
        long l = this.adaptiveDevice(TextUnit.box-impl((long)TextUnitKt.getSp((int)13)), TextUnit.box-impl((long)TextUnitKt.getSp((int)17)), TextUnit.box-impl((long)TextUnitKt.getSp((int)21)), (Composer)var1_1, 3510).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1994242251, startOffset=11046, endOffset=11114)
    public final long playerTimeSize-5XXgJZs(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1994242251, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerTimeSize (Dimens.kt:313)");
        }
        long l = this.adaptiveDevice(TextUnit.box-impl((long)TextUnitKt.getSp((int)13)), TextUnit.box-impl((long)TextUnitKt.getSp((int)17)), TextUnit.box-impl((long)TextUnitKt.getSp((int)21)), (Composer)var1_1, 3510).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=0x4E41E11E, startOffset=11172, endOffset=11236)
    public final float playerRewindSize-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)0x4E41E11E, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerRewindSize (Dimens.kt:317)");
        }
        float f = this.adaptiveDevice(Dp.box-impl((float)Dp.constructor-impl((float)42.0f)), Dp.box-impl((float)Dp.constructor-impl((float)56.0f)), Dp.box-impl((float)Dp.constructor-impl((float)66.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1690087545, startOffset=11295, endOffset=11362)
    public final float playerPlayPauseSize-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1690087545, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerPlayPauseSize (Dimens.kt:321)");
        }
        float f = this.adaptiveDevice(Dp.box-impl((float)Dp.constructor-impl((float)52.0f)), Dp.box-impl((float)Dp.constructor-impl((float)68.0f)), Dp.box-impl((float)Dp.constructor-impl((float)80.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-12634073, startOffset=11449, endOffset=11517)
    public final float playerBottomIconSize-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-12634073, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerBottomIconSize (Dimens.kt:325)");
        }
        float f = this.adaptiveDevice(Dp.box-impl((float)Dp.constructor-impl((float)24.0f)), Dp.box-impl((float)Dp.constructor-impl((float)32.0f)), Dp.box-impl((float)Dp.constructor-impl((float)40.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-460033481, startOffset=11584, endOffset=11656)
    public final float playerFullscreenIconSize-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-460033481, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerFullscreenIconSize (Dimens.kt:329)");
        }
        float f = this.adaptiveDevice(Dp.box-impl((float)Dp.constructor-impl((float)36.0f)), Dp.box-impl((float)Dp.constructor-impl((float)48.0f)), Dp.box-impl((float)Dp.constructor-impl((float)56.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1977002644, startOffset=11719, endOffset=11787)
    private long playerFlagSize-5XXgJZs(Composer $composer, int $changed) {
        void var2_2;
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1977002644, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerFlagSize (Dimens.kt:333)");
        }
        long l = this.adaptiveDevice(TextUnit.box-impl((long)TextUnitKt.getSp((int)18)), TextUnit.box-impl((long)TextUnitKt.getSp((int)22)), TextUnit.box-impl((long)TextUnitKt.getSp((int)28)), (Composer)var1_1, 0x1B6 | 0x1C00 & var2_2 << 9).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1603258906, startOffset=11861, endOffset=11938)
    public final long playerLanguageLabelSize-5XXgJZs(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1603258906, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerLanguageLabelSize (Dimens.kt:337)");
        }
        long l = this.adaptiveDevice(TextUnit.box-impl((long)TextUnitKt.getSp((int)12)), TextUnit.box-impl((long)TextUnitKt.getSp((int)16)), TextUnit.box-impl((long)TextUnitKt.getSp((int)20)), (Composer)var1_1, 3510).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1283345379, startOffset=11992, endOffset=12055)
    public final float seekbarThumbSize-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1283345379, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.seekbarThumbSize (Dimens.kt:341)");
        }
        float f = this.adaptiveDevice(Dp.box-impl((float)Dp.constructor-impl((float)8.0f)), Dp.box-impl((float)Dp.constructor-impl((float)12.0f)), Dp.box-impl((float)Dp.constructor-impl((float)16.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-406361544, startOffset=12109, endOffset=12172)
    public final float seekbarTrackHeight-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-406361544, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.seekbarTrackHeight (Dimens.kt:345)");
        }
        float f = this.adaptiveDevice(Dp.box-impl((float)Dp.constructor-impl((float)4.0f)), Dp.box-impl((float)Dp.constructor-impl((float)6.0f)), Dp.box-impl((float)Dp.constructor-impl((float)8.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1047659678, startOffset=12303, endOffset=12374)
    private float playerSpeedMenuWidth-chRvn1I(Composer $composer, int $changed) {
        void var2_3;
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1047659678, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerSpeedMenuWidth (Dimens.kt:351)");
        }
        float f = this.adaptiveDevice(Dp.box-impl((float)Dp.constructor-impl((float)180.0f)), Dp.box-impl((float)Dp.constructor-impl((float)240.0f)), Dp.box-impl((float)Dp.constructor-impl((float)300.0f)), (Composer)var1_1, 0x1B6 | 0x1C00 & var2_3 << 9).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-665081735, startOffset=12438, endOffset=12512)
    private long playerSpeedTitleSize-5XXgJZs(Composer $composer, int $changed) {
        void var2_2;
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-665081735, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerSpeedTitleSize (Dimens.kt:355)");
        }
        long l = this.adaptiveDevice(TextUnit.box-impl((long)TextUnitKt.getSp((int)14)), TextUnit.box-impl((long)TextUnitKt.getSp((int)18)), TextUnit.box-impl((long)TextUnitKt.getSp((int)22)), (Composer)var1_1, 0x1B6 | 0x1C00 & var2_2 << 9).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1903150690, startOffset=12584, endOffset=12657)
    private long playerSpeedDescSize-5XXgJZs(Composer $composer, int $changed) {
        void var2_2;
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1903150690, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerSpeedDescSize (Dimens.kt:359)");
        }
        long l = this.adaptiveDevice(TextUnit.box-impl((long)TextUnitKt.getSp((int)12)), TextUnit.box-impl((long)TextUnitKt.getSp((int)16)), TextUnit.box-impl((long)TextUnitKt.getSp((int)20)), (Composer)var1_1, 0x1B6 | 0x1C00 & var2_2 << 9).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1120876805, startOffset=12855, endOffset=12924)
    public final long dialogTitleSize-5XXgJZs(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1120876805, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.dialogTitleSize (Dimens.kt:366)");
        }
        long l = this.adaptiveDevice(TextUnit.box-impl((long)TextUnitKt.getSp((int)16)), TextUnit.box-impl((long)TextUnitKt.getSp((int)20)), TextUnit.box-impl((long)TextUnitKt.getSp((int)26)), (Composer)var1_1, 3510).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1368395426, startOffset=12979, endOffset=13047)
    private long dialogItemSize-5XXgJZs(Composer $composer, int $changed) {
        void var2_2;
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1368395426, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.dialogItemSize (Dimens.kt:370)");
        }
        long l = this.adaptiveDevice(TextUnit.box-impl((long)TextUnitKt.getSp((int)15)), TextUnit.box-impl((long)TextUnitKt.getSp((int)19)), TextUnit.box-impl((long)TextUnitKt.getSp((int)23)), (Composer)var1_1, 0x1B6 | 0x1C00 & var2_2 << 9).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1090673001, startOffset=13115, endOffset=13184)
    private long dialogLabelSize-5XXgJZs(Composer $composer, int $changed) {
        void var2_2;
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1090673001, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.dialogLabelSize (Dimens.kt:374)");
        }
        long l = this.adaptiveDevice(TextUnit.box-impl((long)TextUnitKt.getSp((int)12)), TextUnit.box-impl((long)TextUnitKt.getSp((int)16)), TextUnit.box-impl((long)TextUnitKt.getSp((int)20)), (Composer)var1_1, 0x1B6 | 0x1C00 & var2_2 << 9).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1075303423, startOffset=13241, endOffset=13311)
    public final long dialogButtonSize-5XXgJZs(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1075303423, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.dialogButtonSize (Dimens.kt:378)");
        }
        long l = this.adaptiveDevice(TextUnit.box-impl((long)TextUnitKt.getSp((int)14)), TextUnit.box-impl((long)TextUnitKt.getSp((int)18)), TextUnit.box-impl((long)TextUnitKt.getSp((int)22)), (Composer)var1_1, 3510).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=710811011, startOffset=13378, endOffset=13440)
    public final float dialogIconSize-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)710811011, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.dialogIconSize (Dimens.kt:382)");
        }
        float f = this.adaptiveDevice(Dp.box-impl((float)Dp.constructor-impl((float)16.0f)), Dp.box-impl((float)Dp.constructor-impl((float)22.0f)), Dp.box-impl((float)Dp.constructor-impl((float)28.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1539766319, startOffset=13602, endOffset=13659)
    public final float overlayIconSize-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1539766319, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.overlayIconSize (Dimens.kt:388)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)40.0f)), Dp.box-impl((float)Dp.constructor-impl((float)48.0f)), Dp.box-impl((float)Dp.constructor-impl((float)56.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1096222388, startOffset=13746, endOffset=13809)
    public final long overlayDescSize-5XXgJZs(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1096222388, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.overlayDescSize (Dimens.kt:392)");
        }
        long l = this.adaptive(TextUnit.box-impl((long)TextUnitKt.getSp((int)12)), TextUnit.box-impl((long)TextUnitKt.getSp((int)14)), TextUnit.box-impl((long)TextUnitKt.getSp((int)16)), (Composer)var1_1, 3510).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-694631733, startOffset=13881, endOffset=13949)
    public final float overlayCardWidthFraction(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-694631733, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.overlayCardWidthFraction (Dimens.kt:396)");
        }
        float f = ((Number)this.adaptive(Float.valueOf(0.85f), Float.valueOf(0.7f), Float.valueOf(0.55f), (Composer)var1_1, 3510)).floatValue();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1187299550, startOffset=14009, endOffset=14065)
    public final float overlayPadding-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1187299550, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.overlayPadding (Dimens.kt:400)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)20.0f)), Dp.box-impl((float)Dp.constructor-impl((float)24.0f)), Dp.box-impl((float)Dp.constructor-impl((float)28.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=664830248, startOffset=14239, endOffset=14301)
    public final float profileAvatarSize-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)664830248, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.profileAvatarSize (Dimens.kt:406)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)130.0f)), Dp.box-impl((float)Dp.constructor-impl((float)180.0f)), Dp.box-impl((float)Dp.constructor-impl((float)200.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1902218691, startOffset=14389, endOffset=14454)
    public final float profileListCardHeight-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1902218691, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.profileListCardHeight (Dimens.kt:410)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)90.0f)), Dp.box-impl((float)Dp.constructor-impl((float)100.0f)), Dp.box-impl((float)Dp.constructor-impl((float)110.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1006447637, startOffset=14544, endOffset=14605)
    public final float profileActionHeight-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1006447637, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.profileActionHeight (Dimens.kt:414)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)56.0f)), Dp.box-impl((float)Dp.constructor-impl((float)60.0f)), Dp.box-impl((float)Dp.constructor-impl((float)64.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-2067130804, startOffset=14673, endOffset=14736)
    public final float profileSectionSpacing-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-2067130804, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.profileSectionSpacing (Dimens.kt:418)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)24.0f)), Dp.box-impl((float)Dp.constructor-impl((float)28.0f)), Dp.box-impl((float)Dp.constructor-impl((float)32.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1742855815, startOffset=14791, endOffset=14851)
    public final float profileCardPadding-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1742855815, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.profileCardPadding (Dimens.kt:422)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)16.0f)), Dp.box-impl((float)Dp.constructor-impl((float)18.0f)), Dp.box-impl((float)Dp.constructor-impl((float)20.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-272143386, startOffset=14906, endOffset=14975)
    public final long profileStatsValueSize-5XXgJZs(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-272143386, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.profileStatsValueSize (Dimens.kt:426)");
        }
        long l = this.adaptive(TextUnit.box-impl((long)TextUnitKt.getSp((int)24)), TextUnit.box-impl((long)TextUnitKt.getSp((int)28)), TextUnit.box-impl((long)TextUnitKt.getSp((int)32)), (Composer)var1_1, 3510).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1858895680, startOffset=15044, endOffset=15110)
    public final long profileHeadingSize-5XXgJZs(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1858895680, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.profileHeadingSize (Dimens.kt:430)");
        }
        long l = this.adaptive(TextUnit.box-impl((long)TextUnitKt.getSp((int)22)), TextUnit.box-impl((long)TextUnitKt.getSp((int)24)), TextUnit.box-impl((long)TextUnitKt.getSp((int)28)), (Composer)var1_1, 3510).unbox-impl();
        return l;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1882338477, startOffset=15259, endOffset=15322)
    public final float episodeGridMinSize-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1882338477, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.episodeGridMinSize (Dimens.kt:436)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)100.0f)), Dp.box-impl((float)Dp.constructor-impl((float)130.0f)), Dp.box-impl((float)Dp.constructor-impl((float)150.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=304674339, startOffset=15397, endOffset=15456)
    public final float episodeGridSpacing-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)304674339, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.episodeGridSpacing (Dimens.kt:440)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)8.0f)), Dp.box-impl((float)Dp.constructor-impl((float)10.0f)), Dp.box-impl((float)Dp.constructor-impl((float)12.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=16596029, startOffset=15524, endOffset=15587)
    public final float episodeGridCardHeight-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)16596029, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.episodeGridCardHeight (Dimens.kt:444)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)64.0f)), Dp.box-impl((float)Dp.constructor-impl((float)72.0f)), Dp.box-impl((float)Dp.constructor-impl((float)80.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1103680181, startOffset=15667, endOffset=15728)
    public final float episodeScreenPadding-chRvn1I(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1103680181, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.episodeScreenPadding (Dimens.kt:448)");
        }
        float f = this.adaptive(Dp.box-impl((float)Dp.constructor-impl((float)8.0f)), Dp.box-impl((float)Dp.constructor-impl((float)12.0f)), Dp.box-impl((float)Dp.constructor-impl((float)16.0f)), (Composer)var1_1, 3510).unbox-impl();
        return f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1816617297, startOffset=15808, endOffset=15873)
    public final long episodeNumberSize-5XXgJZs(Composer $composer, int $changed) {
        void var1_1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1816617297, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.episodeNumberSize (Dimens.kt:452)");
        }
        long l = this.adaptive(TextUnit.box-impl((long)TextUnitKt.getSp((int)14)), TextUnit.box-impl((long)TextUnitKt.getSp((int)16)), TextUnit.box-impl((long)TextUnitKt.getSp((int)18)), (Composer)var1_1, 3510).unbox-impl();
        return l;
    }
}

