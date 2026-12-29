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
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Dimens.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/theme/Dimens.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\be\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0010\u001a\u00020\u0011H\u0007b\u0002\b\u0013¢\u0006\u0002\u0010\u0012J\u0011\u0010\u0014\u001a\u00020\u0015H\u0007b\u0002\b\u0013¢\u0006\u0002\u0010\u0016J\u0011\u0010\u0017\u001a\u00020\u0018H\u0007b\u0002\b\u0013¢\u0006\u0002\u0010\u0019J\u0011\u0010\u001a\u001a\u00020\u0018H\u0007b\u0002\b\u0013¢\u0006\u0002\u0010\u0019J\u0011\u0010\u001b\u001a\u00020\u0018H\u0007b\u0002\b\u0013¢\u0006\u0002\u0010\u0019J\u0011\u0010\u001c\u001a\u00020\u0015H\u0003b\u0002\b\u0013¢\u0006\u0002\u0010\u0016J/\u0010\u001d\u001a\u0002H\u001e\"\u0004\b\u0000\u0010\u001e2\u0006\u0010\u001f\u001a\u0002H\u001e2\u0006\u0010 \u001a\u0002H\u001e2\u0006\u0010!\u001a\u0002H\u001eH\u0003b\u0002\b\u0013¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\b$\u0010%J\u0013\u0010&\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\b'\u0010%J\u0013\u0010(\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\b)\u0010%J\u0013\u0010*\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\b+\u0010%J\u0013\u0010,\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\b-\u0010%J\u0013\u0010.\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\b/\u0010%J\u0013\u00100\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\b1\u0010%J\u0013\u00102\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\b3\u0010%J\u0013\u00104\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\b5\u0010%J\u0013\u00106\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\b7\u0010%J\u0013\u00108\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\b9\u0010%J\u0013\u0010:\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\b;\u0010%J\u0013\u0010<\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\b=\u0010%J\u0013\u0010>\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0004\b@\u0010AJ\u0013\u0010B\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0004\bC\u0010AJ\u0013\u0010D\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0004\bE\u0010AJ\u0013\u0010F\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0004\bG\u0010AJ\u0013\u0010H\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0004\bI\u0010AJ\u0013\u0010J\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0004\bK\u0010AJ\u0013\u0010L\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0004\bM\u0010AJ\u0013\u0010N\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\bO\u0010%J\u0013\u0010P\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\bQ\u0010%J\u0013\u0010R\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\bS\u0010%J\u0013\u0010T\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\bU\u0010%J\u0011\u0010V\u001a\u00020\u0015H\u0003b\u0002\b\u0013¢\u0006\u0002\u0010\u0016J/\u0010W\u001a\u0002H\u001e\"\u0004\b\u0000\u0010\u001e2\u0006\u0010X\u001a\u0002H\u001e2\u0006\u0010Y\u001a\u0002H\u001e2\u0006\u0010Z\u001a\u0002H\u001eH\u0003b\u0002\b\u0013¢\u0006\u0002\u0010\"J\u0013\u0010[\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0004\b\\\u0010AJ\u0013\u0010]\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0004\b^\u0010AJ\u0013\u0010_\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0004\b`\u0010AJ\u0013\u0010a\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0004\bb\u0010AJ\u0013\u0010c\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0004\bd\u0010AJ\u0013\u0010e\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\bf\u0010%J\u0013\u0010g\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\bh\u0010%J\u0013\u0010i\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\bj\u0010%J\u0013\u0010k\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\bl\u0010%J\u0013\u0010m\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0004\bn\u0010AJ\u0013\u0010o\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0004\bp\u0010AJ\u0013\u0010q\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\br\u0010%J\u0013\u0010s\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\bt\u0010%J\u0013\u0010u\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0004\bv\u0010%J\u0013\u0010w\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0004\bx\u0010AJ\u0013\u0010y\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0004\bz\u0010AJ\u0013\u0010{\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0004\b|\u0010AJ\u0013\u0010}\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0004\b~\u0010AJ\u0014\u0010\u007f\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0005\b\u0080\u0001\u0010AJ\u0015\u0010\u0081\u0001\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0005\b\u0082\u0001\u0010AJ\u0015\u0010\u0083\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0005\b\u0084\u0001\u0010%J\u0015\u0010\u0085\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0005\b\u0086\u0001\u0010%J\u0015\u0010\u0087\u0001\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0005\b\u0088\u0001\u0010AJ\u0012\u0010\u0089\u0001\u001a\u00020\u0005H\u0007b\u0002\b\u0013¢\u0006\u0002\u0010%J\u0015\u0010\u008a\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0005\b\u008b\u0001\u0010%J\u0015\u0010\u008c\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0005\b\u008d\u0001\u0010%J\u0015\u0010\u008e\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0005\b\u008f\u0001\u0010%J\u0015\u0010\u0090\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0005\b\u0091\u0001\u0010%J\u0015\u0010\u0092\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0005\b\u0093\u0001\u0010%J\u0015\u0010\u0094\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0005\b\u0095\u0001\u0010%J\u0015\u0010\u0096\u0001\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0005\b\u0097\u0001\u0010AJ\u0015\u0010\u0098\u0001\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0005\b\u0099\u0001\u0010AJ\u0015\u0010\u009a\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0005\b\u009b\u0001\u0010%J\u0015\u0010\u009c\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0005\b\u009d\u0001\u0010%J\u0015\u0010\u009e\u0001\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0005\b\u009f\u0001\u0010%J\u0015\u0010 \u0001\u001a\u00020\bH\u0007b\u0002\b\u0013¢\u0006\u0005\b¡\u0001\u0010%J\u0015\u0010¢\u0001\u001a\u00020?H\u0007b\u0002\b\u0013¢\u0006\u0005\b£\u0001\u0010AR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0013\u0010\u0007\u001a\u00020\b¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\f\u001a\u00020\b¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0013\u0010\u000e\u001a\u00020\b¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000f\u0010\nÊ\u0001\u000e\b¥\u0001\u0012\t\b¦\u0001\u0012\u0004\b\u0003\u0010\u0002¨\u0006¤\u0001"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/theme/Dimens;", "", "<init>", "()V", "AspectRatioPoster", "", "AspectRatioEpisode", "CornerRadiusMedium", "Landroidx/compose/ui/unit/Dp;", "getCornerRadiusMedium-D9Ej5fM", "()F", "F", "CornerRadiusLarge", "getCornerRadiusLarge-D9Ej5fM", "SpacingSmall", "getSpacingSmall-D9Ej5fM", "layoutInfo", "Lcom/darkdeveloper/kawaiianimes/ui/theme/AdaptiveLayoutInfo;", "(Landroidx/compose/runtime/Composer;I)Lcom/darkdeveloper/kawaiianimes/ui/theme/AdaptiveLayoutInfo;", "Landroidx/compose/runtime/Composable;", "windowWidthLevel", "", "(Landroidx/compose/runtime/Composer;I)I", "isCompactWindow", "", "(Landroidx/compose/runtime/Composer;I)Z", "isTablet", "showsAllNavigationLabels", "widthLevel", "adaptive", "T", "compact", "medium", "expanded", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", "animeItemWidth", "animeItemWidth-chRvn1I", "(Landroidx/compose/runtime/Composer;I)F", "episodeItemWidth", "episodeItemWidth-chRvn1I", "animeItemSmallWidth", "animeItemSmallWidth-chRvn1I", "bannerHeight", "bannerHeight-chRvn1I", "heroBannerHeight", "heroBannerHeight-chRvn1I", "gridMinSize", "gridMinSize-chRvn1I", "gridItemSpacing", "gridItemSpacing-chRvn1I", "gridContentPadding", "gridContentPadding-chRvn1I", "calendarItemWidth", "calendarItemWidth-chRvn1I", "contentPadding", "contentPadding-chRvn1I", "screenPadding", "screenPadding-chRvn1I", "itemSpacing", "itemSpacing-chRvn1I", "sectionSpacing", "sectionSpacing-chRvn1I", "sectionTitleSize", "Landroidx/compose/ui/unit/TextUnit;", "sectionTitleSize-5XXgJZs", "(Landroidx/compose/runtime/Composer;I)J", "sectionActionSize", "sectionActionSize-5XXgJZs", "itemTitleSize", "itemTitleSize-5XXgJZs", "itemLabelSize", "itemLabelSize-5XXgJZs", "subtitleTextSize", "subtitleTextSize-5XXgJZs", "overviewTextSize", "overviewTextSize-5XXgJZs", "cardTitleSize", "cardTitleSize-5XXgJZs", "smallIconSize", "smallIconSize-chRvn1I", "mediumIconSize", "mediumIconSize-chRvn1I", "animeStatsIconSize", "animeStatsIconSize-chRvn1I", "animeStatsVerticalPadding", "animeStatsVerticalPadding-chRvn1I", "deviceLevel", "adaptiveDevice", "phone", "tablet", "tabletLarge", "playerTitleSize", "playerTitleSize-5XXgJZs", "playerEpisodeSize", "playerEpisodeSize-5XXgJZs", "playerInfoSize", "playerInfoSize-5XXgJZs", "playerBottomLabelSize", "playerBottomLabelSize-5XXgJZs", "playerTimeSize", "playerTimeSize-5XXgJZs", "playerRewindSize", "playerRewindSize-chRvn1I", "playerPlayPauseSize", "playerPlayPauseSize-chRvn1I", "playerBottomIconSize", "playerBottomIconSize-chRvn1I", "playerFullscreenIconSize", "playerFullscreenIconSize-chRvn1I", "playerFlagSize", "playerFlagSize-5XXgJZs", "playerLanguageLabelSize", "playerLanguageLabelSize-5XXgJZs", "seekbarThumbSize", "seekbarThumbSize-chRvn1I", "seekbarTrackHeight", "seekbarTrackHeight-chRvn1I", "playerSpeedMenuWidth", "playerSpeedMenuWidth-chRvn1I", "playerSpeedTitleSize", "playerSpeedTitleSize-5XXgJZs", "playerSpeedDescSize", "playerSpeedDescSize-5XXgJZs", "dialogTitleSize", "dialogTitleSize-5XXgJZs", "dialogItemSize", "dialogItemSize-5XXgJZs", "dialogLabelSize", "dialogLabelSize-5XXgJZs", "dialogButtonSize", "dialogButtonSize-5XXgJZs", "dialogIconSize", "dialogIconSize-chRvn1I", "overlayIconSize", "overlayIconSize-chRvn1I", "overlayDescSize", "overlayDescSize-5XXgJZs", "overlayCardWidthFraction", "overlayPadding", "overlayPadding-chRvn1I", "profileAvatarSize", "profileAvatarSize-chRvn1I", "profileListCardHeight", "profileListCardHeight-chRvn1I", "profileActionHeight", "profileActionHeight-chRvn1I", "profileSectionSpacing", "profileSectionSpacing-chRvn1I", "profileCardPadding", "profileCardPadding-chRvn1I", "profileStatsValueSize", "profileStatsValueSize-5XXgJZs", "profileHeadingSize", "profileHeadingSize-5XXgJZs", "episodeGridMinSize", "episodeGridMinSize-chRvn1I", "episodeGridSpacing", "episodeGridSpacing-chRvn1I", "episodeGridCardHeight", "episodeGridCardHeight-chRvn1I", "episodeScreenPadding", "episodeScreenPadding-chRvn1I", "episodeNumberSize", "episodeNumberSize-5XXgJZs", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDimens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Dimens.kt\ncom/darkdeveloper/kawaiianimes/ui/theme/Dimens\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,458:1\n75#2:459\n75#2:460\n142#3:461\n142#3:462\n142#3:463\n142#3:464\n142#3:465\n142#3:466\n142#3:467\n142#3:468\n142#3:469\n142#3:470\n142#3:471\n142#3:472\n142#3:473\n142#3:474\n142#3:475\n142#3:476\n142#3:477\n142#3:478\n142#3:479\n142#3:480\n142#3:481\n142#3:482\n142#3:483\n142#3:484\n142#3:485\n142#3:486\n142#3:487\n142#3:488\n142#3:489\n142#3:490\n142#3:491\n142#3:492\n142#3:493\n142#3:494\n142#3:495\n142#3:496\n142#3:497\n142#3:498\n142#3:499\n*S KotlinDebug\n*F\n+ 1 Dimens.kt\ncom/darkdeveloper/kawaiianimes/ui/theme/Dimens\n*L\n123#1:459\n124#1:460\n166#1:461\n170#1:462\n174#1:463\n178#1:464\n182#1:465\n191#1:466\n195#1:467\n199#1:468\n203#1:469\n209#1:470\n213#1:471\n217#1:472\n221#1:473\n256#1:474\n259#1:475\n263#1:476\n267#1:477\n318#1:478\n322#1:479\n326#1:480\n330#1:481\n342#1:482\n346#1:483\n352#1:484\n383#1:485\n389#1:486\n401#1:487\n407#1:488\n411#1:489\n415#1:490\n419#1:491\n423#1:492\n437#1:493\n441#1:494\n445#1:495\n449#1:496\n110#1:497\n111#1:498\n115#1:499\n*E\n"})
public final class Dimens {
    private static float AspectRatioPoster = 0.66f;
    private static float AspectRatioEpisode = 1.6f;

    @JvmField
    private static int $stable;
    public static final Dimens INSTANCE = new Dimens();
    private static final float CornerRadiusMedium = Dp.constructor-impl(8.0f);
    private static final float CornerRadiusLarge = Dp.constructor-impl(12.0f);
    private static final float SpacingSmall = Dp.constructor-impl(6.0f);

    private Dimens() {
    }

    /* JADX INFO: renamed from: getCornerRadiusMedium-D9Ej5fM, reason: not valid java name */
    public static float m1839getCornerRadiusMediumD9Ej5fM() {
        return CornerRadiusMedium;
    }

    /* JADX INFO: renamed from: getCornerRadiusLarge-D9Ej5fM, reason: not valid java name */
    public static float m1840getCornerRadiusLargeD9Ej5fM() {
        return CornerRadiusLarge;
    }

    /* JADX INFO: renamed from: getSpacingSmall-D9Ej5fM, reason: not valid java name */
    public static float m1841getSpacingSmallD9Ej5fM() {
        return SpacingSmall;
    }

    @FunctionKeyMeta(key = -293083525, startOffset = 4118, endOffset = 4593)
    @Composable
    public static AdaptiveLayoutInfo layoutInfo(Composer $composer, int $changed) {
        long j;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-293083525, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.layoutInfo (Dimens.kt:120)");
        }
        WindowAdaptiveInfo adaptiveInfo = WindowAdaptiveInfoKt.currentWindowAdaptiveInfoV2($composer, 0);
        CompositionLocal this_$iv = DimensKt.getLocalAdaptiveWindowSize();
        DpSize dpSize = (DpSize) $composer.consume(this_$iv);
        if (dpSize == null) {
            $composer.startReplaceGroup(1814580170);
            CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalWindowInfo();
            long j2 = ((WindowInfo) $composer.consume(this_$iv2)).getContainerDpSize-MYxV2XQ();
            $composer.endReplaceGroup();
            j = j2;
        } else {
            $composer.startReplaceGroup(1814577969);
            $composer.endReplaceGroup();
            j = dpSize.unbox-impl();
        }
        long windowSize = j;
        return DimensKt.calculateAdaptiveLayoutInfo(DpSize.getWidth-D9Ej5fM(j), DpSize.getHeight-D9Ej5fM(windowSize), Dimens_desktopKt.currentAdaptivePlatform($composer, 0), adaptiveInfo.getWindowPosture().isTabletop());
    }

    @FunctionKeyMeta(key = -225337288, startOffset = 4686, endOffset = 4739)
    @Composable
    private int windowWidthLevel(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-225337288, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.windowWidthLevel (Dimens.kt:134)");
        }
        return layoutInfo($composer, 14 & $changed).getWidthLevel();
    }

    @FunctionKeyMeta(key = -1852953550, startOffset = 4761, endOffset = 4821)
    @Composable
    public final boolean isCompactWindow(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1852953550, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.isCompactWindow (Dimens.kt:137)");
        }
        return layoutInfo($composer, 6).isCompactWidth();
    }

    @FunctionKeyMeta(key = -1696871057, startOffset = 4843, endOffset = 4890)
    @Composable
    private boolean isTablet(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1696871057, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.isTablet (Dimens.kt:140)");
        }
        return layoutInfo($composer, 14 & $changed).isTablet();
    }

    @FunctionKeyMeta(key = 1892121953, startOffset = 5057, endOffset = 5136)
    @Composable
    private boolean showsAllNavigationLabels(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1892121953, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.showsAllNavigationLabels (Dimens.kt:147)");
        }
        return layoutInfo($composer, 14 & $changed).getShowsAllNavigationLabels();
    }

    @FunctionKeyMeta(key = -2061130528, startOffset = 5574, endOffset = 5633)
    @Composable
    /* JADX INFO: renamed from: animeItemWidth-chRvn1I, reason: not valid java name */
    public final float m1842animeItemWidthchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2061130528, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.animeItemWidth (Dimens.kt:165)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(145.0f)), Dp.box-impl(Dp.constructor-impl(160.0f)), Dp.box-impl(Dp.constructor-impl(190.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -476209607, startOffset = 5712, endOffset = 5773)
    @Composable
    /* JADX INFO: renamed from: episodeItemWidth-chRvn1I, reason: not valid java name */
    public final float m1843episodeItemWidthchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-476209607, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.episodeItemWidth (Dimens.kt:169)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(210.0f)), Dp.box-impl(Dp.constructor-impl(240.0f)), Dp.box-impl(Dp.constructor-impl(300.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -837741909, startOffset = 5879, endOffset = 5943)
    @Composable
    /* JADX INFO: renamed from: animeItemSmallWidth-chRvn1I, reason: not valid java name */
    public final float m1844animeItemSmallWidthchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-837741909, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.animeItemSmallWidth (Dimens.kt:173)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(110.0f)), Dp.box-impl(Dp.constructor-impl(125.0f)), Dp.box-impl(Dp.constructor-impl(150.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 582174068, startOffset = 6014, endOffset = 6071)
    @Composable
    /* JADX INFO: renamed from: bannerHeight-chRvn1I, reason: not valid java name */
    public final float m1845bannerHeightchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(582174068, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.bannerHeight (Dimens.kt:177)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(340.0f)), Dp.box-impl(Dp.constructor-impl(380.0f)), Dp.box-impl(Dp.constructor-impl(420.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -432036722, startOffset = 6178, endOffset = 6235)
    @Composable
    /* JADX INFO: renamed from: heroBannerHeight-chRvn1I, reason: not valid java name */
    public final float m1846heroBannerHeightchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-432036722, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.heroBannerHeight (Dimens.kt:181)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)), Dp.box-impl(Dp.constructor-impl(380.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 1715399538, startOffset = 6495, endOffset = 6551)
    @Composable
    /* JADX INFO: renamed from: gridMinSize-chRvn1I, reason: not valid java name */
    public final float m1847gridMinSizechRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1715399538, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.gridMinSize (Dimens.kt:190)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(110.0f)), Dp.box-impl(Dp.constructor-impl(150.0f)), Dp.box-impl(Dp.constructor-impl(180.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 1666342447, startOffset = 6633, endOffset = 6690)
    @Composable
    /* JADX INFO: renamed from: gridItemSpacing-chRvn1I, reason: not valid java name */
    public final float m1848gridItemSpacingchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1666342447, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.gridItemSpacing (Dimens.kt:194)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(10.0f)), Dp.box-impl(Dp.constructor-impl(14.0f)), Dp.box-impl(Dp.constructor-impl(16.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -2075262657, startOffset = 6802, endOffset = 6862)
    @Composable
    /* JADX INFO: renamed from: gridContentPadding-chRvn1I, reason: not valid java name */
    public final float m1849gridContentPaddingchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2075262657, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.gridContentPadding (Dimens.kt:198)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(10.0f)), Dp.box-impl(Dp.constructor-impl(14.0f)), Dp.box-impl(Dp.constructor-impl(18.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 673595258, startOffset = 6935, endOffset = 6997)
    @Composable
    /* JADX INFO: renamed from: calendarItemWidth-chRvn1I, reason: not valid java name */
    public final float m1850calendarItemWidthchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(673595258, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.calendarItemWidth (Dimens.kt:202)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(130.0f)), Dp.box-impl(Dp.constructor-impl(150.0f)), Dp.box-impl(Dp.constructor-impl(180.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 345533529, startOffset = 7164, endOffset = 7219)
    @Composable
    /* JADX INFO: renamed from: contentPadding-chRvn1I, reason: not valid java name */
    public final float m1851contentPaddingchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(345533529, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.contentPadding (Dimens.kt:208)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(8.0f)), Dp.box-impl(Dp.constructor-impl(14.0f)), Dp.box-impl(Dp.constructor-impl(20.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -1126121046, startOffset = 7338, endOffset = 7392)
    @Composable
    /* JADX INFO: renamed from: screenPadding-chRvn1I, reason: not valid java name */
    public final float m1852screenPaddingchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1126121046, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.screenPadding (Dimens.kt:212)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(8.0f)), Dp.box-impl(Dp.constructor-impl(14.0f)), Dp.box-impl(Dp.constructor-impl(20.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -114075307, startOffset = 7456, endOffset = 7509)
    @Composable
    /* JADX INFO: renamed from: itemSpacing-chRvn1I, reason: not valid java name */
    public final float m1853itemSpacingchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-114075307, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.itemSpacing (Dimens.kt:216)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(14.0f)), Dp.box-impl(Dp.constructor-impl(16.0f)), Dp.box-impl(Dp.constructor-impl(20.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -1856172129, startOffset = 7615, endOffset = 7671)
    @Composable
    /* JADX INFO: renamed from: sectionSpacing-chRvn1I, reason: not valid java name */
    public final float m1854sectionSpacingchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1856172129, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.sectionSpacing (Dimens.kt:220)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(14.0f)), Dp.box-impl(Dp.constructor-impl(16.0f)), Dp.box-impl(Dp.constructor-impl(18.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -589640934, startOffset = 7841, endOffset = 7905)
    @Composable
    /* JADX INFO: renamed from: sectionTitleSize-5XXgJZs, reason: not valid java name */
    public final long m1855sectionTitleSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-589640934, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.sectionTitleSize (Dimens.kt:226)");
        }
        return ((TextUnit) adaptive(TextUnit.box-impl(TextUnitKt.getSp(18)), TextUnit.box-impl(TextUnitKt.getSp(21)), TextUnit.box-impl(TextUnitKt.getSp(24)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -1543174202, startOffset = 7986, endOffset = 8051)
    @Composable
    /* JADX INFO: renamed from: sectionActionSize-5XXgJZs, reason: not valid java name */
    public final long m1856sectionActionSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1543174202, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.sectionActionSize (Dimens.kt:230)");
        }
        return ((TextUnit) adaptive(TextUnit.box-impl(TextUnitKt.getSp(12)), TextUnit.box-impl(TextUnitKt.getSp(14)), TextUnit.box-impl(TextUnitKt.getSp(15)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -83951920, startOffset = 8151, endOffset = 8212)
    @Composable
    /* JADX INFO: renamed from: itemTitleSize-5XXgJZs, reason: not valid java name */
    public final long m1857itemTitleSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-83951920, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.itemTitleSize (Dimens.kt:234)");
        }
        return ((TextUnit) adaptive(TextUnit.box-impl(TextUnitKt.getSp(12)), TextUnit.box-impl(TextUnitKt.getSp(13)), TextUnit.box-impl(TextUnitKt.getSp(15)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -53748116, startOffset = 8308, endOffset = 8369)
    @Composable
    /* JADX INFO: renamed from: itemLabelSize-5XXgJZs, reason: not valid java name */
    public final long m1858itemLabelSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-53748116, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.itemLabelSize (Dimens.kt:238)");
        }
        return ((TextUnit) adaptive(TextUnit.box-impl(TextUnitKt.getSp(10)), TextUnit.box-impl(TextUnitKt.getSp(13)), TextUnit.box-impl(TextUnitKt.getSp(14)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 1990432908, startOffset = 8449, endOffset = 8513)
    @Composable
    /* JADX INFO: renamed from: subtitleTextSize-5XXgJZs, reason: not valid java name */
    public final long m1859subtitleTextSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1990432908, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.subtitleTextSize (Dimens.kt:242)");
        }
        return ((TextUnit) adaptive(TextUnit.box-impl(TextUnitKt.getSp(12)), TextUnit.box-impl(TextUnitKt.getSp(14)), TextUnit.box-impl(TextUnitKt.getSp(16)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 2112604845, startOffset = 8586, endOffset = 8650)
    @Composable
    /* JADX INFO: renamed from: overviewTextSize-5XXgJZs, reason: not valid java name */
    public final long m1860overviewTextSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2112604845, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.overviewTextSize (Dimens.kt:246)");
        }
        return ((TextUnit) adaptive(TextUnit.box-impl(TextUnitKt.getSp(14)), TextUnit.box-impl(TextUnitKt.getSp(16)), TextUnit.box-impl(TextUnitKt.getSp(18)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 1332629683, startOffset = 8762, endOffset = 8823)
    @Composable
    /* JADX INFO: renamed from: cardTitleSize-5XXgJZs, reason: not valid java name */
    public final long m1861cardTitleSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1332629683, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.cardTitleSize (Dimens.kt:250)");
        }
        return ((TextUnit) adaptive(TextUnit.box-impl(TextUnitKt.getSp(20)), TextUnit.box-impl(TextUnitKt.getSp(24)), TextUnit.box-impl(TextUnitKt.getSp(28)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -228977690, startOffset = 8917, endOffset = 8972)
    @Composable
    /* JADX INFO: renamed from: smallIconSize-chRvn1I, reason: not valid java name */
    private float m1862smallIconSizechRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-228977690, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.smallIconSize (Dimens.kt:255)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(18.0f)), Dp.box-impl(Dp.constructor-impl(28.0f)), Dp.box-impl(Dp.constructor-impl(32.0f)), $composer, 438 | (7168 & ($changed << 9)))).unbox-impl();
    }

    @FunctionKeyMeta(key = 1250225968, startOffset = 8994, endOffset = 9050)
    @Composable
    /* JADX INFO: renamed from: mediumIconSize-chRvn1I, reason: not valid java name */
    public final float m1863mediumIconSizechRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1250225968, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.mediumIconSize (Dimens.kt:258)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(32.0f)), Dp.box-impl(Dp.constructor-impl(40.0f)), Dp.box-impl(Dp.constructor-impl(48.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -738881978, startOffset = 9151, endOffset = 9211)
    @Composable
    /* JADX INFO: renamed from: animeStatsIconSize-chRvn1I, reason: not valid java name */
    public final float m1864animeStatsIconSizechRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-738881978, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.animeStatsIconSize (Dimens.kt:262)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(24.0f)), Dp.box-impl(Dp.constructor-impl(30.0f)), Dp.box-impl(Dp.constructor-impl(34.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 1126691797, startOffset = 9317, endOffset = 9384)
    @Composable
    /* JADX INFO: renamed from: animeStatsVerticalPadding-chRvn1I, reason: not valid java name */
    public final float m1865animeStatsVerticalPaddingchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1126691797, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.animeStatsVerticalPadding (Dimens.kt:266)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(12.0f)), Dp.box-impl(Dp.constructor-impl(14.0f)), Dp.box-impl(Dp.constructor-impl(16.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 1757783860, startOffset = 9637, endOffset = 9686)
    @Composable
    private final int deviceLevel(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1757783860, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.deviceLevel (Dimens.kt:274)");
        }
        return layoutInfo($composer, 14 & $changed).getDeviceLevel();
    }

    @FunctionKeyMeta(key = 637909442, startOffset = 10493, endOffset = 10562)
    @Composable
    /* JADX INFO: renamed from: playerTitleSize-5XXgJZs, reason: not valid java name */
    public final long m1866playerTitleSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(637909442, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerTitleSize (Dimens.kt:297)");
        }
        return ((TextUnit) adaptiveDevice(TextUnit.box-impl(TextUnitKt.getSp(16)), TextUnit.box-impl(TextUnitKt.getSp(22)), TextUnit.box-impl(TextUnitKt.getSp(28)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 1637445861, startOffset = 10625, endOffset = 10696)
    @Composable
    /* JADX INFO: renamed from: playerEpisodeSize-5XXgJZs, reason: not valid java name */
    private long m1867playerEpisodeSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1637445861, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerEpisodeSize (Dimens.kt:301)");
        }
        return ((TextUnit) adaptiveDevice(TextUnit.box-impl(TextUnitKt.getSp(14)), TextUnit.box-impl(TextUnitKt.getSp(18)), TextUnit.box-impl(TextUnitKt.getSp(22)), $composer, 438 | (7168 & ($changed << 9)))).unbox-impl();
    }

    @FunctionKeyMeta(key = 1337508438, startOffset = 10767, endOffset = 10835)
    @Composable
    /* JADX INFO: renamed from: playerInfoSize-5XXgJZs, reason: not valid java name */
    public final long m1868playerInfoSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1337508438, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerInfoSize (Dimens.kt:305)");
        }
        return ((TextUnit) adaptiveDevice(TextUnit.box-impl(TextUnitKt.getSp(14)), TextUnit.box-impl(TextUnitKt.getSp(18)), TextUnit.box-impl(TextUnitKt.getSp(22)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 1171000179, startOffset = 10908, endOffset = 10983)
    @Composable
    /* JADX INFO: renamed from: playerBottomLabelSize-5XXgJZs, reason: not valid java name */
    public final long m1869playerBottomLabelSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1171000179, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerBottomLabelSize (Dimens.kt:309)");
        }
        return ((TextUnit) adaptiveDevice(TextUnit.box-impl(TextUnitKt.getSp(13)), TextUnit.box-impl(TextUnitKt.getSp(17)), TextUnit.box-impl(TextUnitKt.getSp(21)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -1994242251, startOffset = 11046, endOffset = 11114)
    @Composable
    /* JADX INFO: renamed from: playerTimeSize-5XXgJZs, reason: not valid java name */
    public final long m1870playerTimeSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1994242251, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerTimeSize (Dimens.kt:313)");
        }
        return ((TextUnit) adaptiveDevice(TextUnit.box-impl(TextUnitKt.getSp(13)), TextUnit.box-impl(TextUnitKt.getSp(17)), TextUnit.box-impl(TextUnitKt.getSp(21)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 1312940318, startOffset = 11172, endOffset = 11236)
    @Composable
    /* JADX INFO: renamed from: playerRewindSize-chRvn1I, reason: not valid java name */
    public final float m1871playerRewindSizechRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1312940318, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerRewindSize (Dimens.kt:317)");
        }
        return ((Dp) adaptiveDevice(Dp.box-impl(Dp.constructor-impl(42.0f)), Dp.box-impl(Dp.constructor-impl(56.0f)), Dp.box-impl(Dp.constructor-impl(66.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -1690087545, startOffset = 11295, endOffset = 11362)
    @Composable
    /* JADX INFO: renamed from: playerPlayPauseSize-chRvn1I, reason: not valid java name */
    public final float m1872playerPlayPauseSizechRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1690087545, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerPlayPauseSize (Dimens.kt:321)");
        }
        return ((Dp) adaptiveDevice(Dp.box-impl(Dp.constructor-impl(52.0f)), Dp.box-impl(Dp.constructor-impl(68.0f)), Dp.box-impl(Dp.constructor-impl(80.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -12634073, startOffset = 11449, endOffset = 11517)
    @Composable
    /* JADX INFO: renamed from: playerBottomIconSize-chRvn1I, reason: not valid java name */
    public final float m1873playerBottomIconSizechRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-12634073, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerBottomIconSize (Dimens.kt:325)");
        }
        return ((Dp) adaptiveDevice(Dp.box-impl(Dp.constructor-impl(24.0f)), Dp.box-impl(Dp.constructor-impl(32.0f)), Dp.box-impl(Dp.constructor-impl(40.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -460033481, startOffset = 11584, endOffset = 11656)
    @Composable
    /* JADX INFO: renamed from: playerFullscreenIconSize-chRvn1I, reason: not valid java name */
    public final float m1874playerFullscreenIconSizechRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-460033481, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerFullscreenIconSize (Dimens.kt:329)");
        }
        return ((Dp) adaptiveDevice(Dp.box-impl(Dp.constructor-impl(36.0f)), Dp.box-impl(Dp.constructor-impl(48.0f)), Dp.box-impl(Dp.constructor-impl(56.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 1977002644, startOffset = 11719, endOffset = 11787)
    @Composable
    /* JADX INFO: renamed from: playerFlagSize-5XXgJZs, reason: not valid java name */
    private long m1875playerFlagSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1977002644, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerFlagSize (Dimens.kt:333)");
        }
        return ((TextUnit) adaptiveDevice(TextUnit.box-impl(TextUnitKt.getSp(18)), TextUnit.box-impl(TextUnitKt.getSp(22)), TextUnit.box-impl(TextUnitKt.getSp(28)), $composer, 438 | (7168 & ($changed << 9)))).unbox-impl();
    }

    @FunctionKeyMeta(key = -1603258906, startOffset = 11861, endOffset = 11938)
    @Composable
    /* JADX INFO: renamed from: playerLanguageLabelSize-5XXgJZs, reason: not valid java name */
    public final long m1876playerLanguageLabelSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1603258906, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerLanguageLabelSize (Dimens.kt:337)");
        }
        return ((TextUnit) adaptiveDevice(TextUnit.box-impl(TextUnitKt.getSp(12)), TextUnit.box-impl(TextUnitKt.getSp(16)), TextUnit.box-impl(TextUnitKt.getSp(20)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -1283345379, startOffset = 11992, endOffset = 12055)
    @Composable
    /* JADX INFO: renamed from: seekbarThumbSize-chRvn1I, reason: not valid java name */
    public final float m1877seekbarThumbSizechRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1283345379, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.seekbarThumbSize (Dimens.kt:341)");
        }
        return ((Dp) adaptiveDevice(Dp.box-impl(Dp.constructor-impl(8.0f)), Dp.box-impl(Dp.constructor-impl(12.0f)), Dp.box-impl(Dp.constructor-impl(16.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -406361544, startOffset = 12109, endOffset = 12172)
    @Composable
    /* JADX INFO: renamed from: seekbarTrackHeight-chRvn1I, reason: not valid java name */
    public final float m1878seekbarTrackHeightchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-406361544, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.seekbarTrackHeight (Dimens.kt:345)");
        }
        return ((Dp) adaptiveDevice(Dp.box-impl(Dp.constructor-impl(4.0f)), Dp.box-impl(Dp.constructor-impl(6.0f)), Dp.box-impl(Dp.constructor-impl(8.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -1047659678, startOffset = 12303, endOffset = 12374)
    @Composable
    /* JADX INFO: renamed from: playerSpeedMenuWidth-chRvn1I, reason: not valid java name */
    private float m1879playerSpeedMenuWidthchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1047659678, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerSpeedMenuWidth (Dimens.kt:351)");
        }
        return ((Dp) adaptiveDevice(Dp.box-impl(Dp.constructor-impl(180.0f)), Dp.box-impl(Dp.constructor-impl(240.0f)), Dp.box-impl(Dp.constructor-impl(300.0f)), $composer, 438 | (7168 & ($changed << 9)))).unbox-impl();
    }

    @FunctionKeyMeta(key = -665081735, startOffset = 12438, endOffset = 12512)
    @Composable
    /* JADX INFO: renamed from: playerSpeedTitleSize-5XXgJZs, reason: not valid java name */
    private long m1880playerSpeedTitleSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-665081735, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerSpeedTitleSize (Dimens.kt:355)");
        }
        return ((TextUnit) adaptiveDevice(TextUnit.box-impl(TextUnitKt.getSp(14)), TextUnit.box-impl(TextUnitKt.getSp(18)), TextUnit.box-impl(TextUnitKt.getSp(22)), $composer, 438 | (7168 & ($changed << 9)))).unbox-impl();
    }

    @FunctionKeyMeta(key = 1903150690, startOffset = 12584, endOffset = 12657)
    @Composable
    /* JADX INFO: renamed from: playerSpeedDescSize-5XXgJZs, reason: not valid java name */
    private long m1881playerSpeedDescSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1903150690, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.playerSpeedDescSize (Dimens.kt:359)");
        }
        return ((TextUnit) adaptiveDevice(TextUnit.box-impl(TextUnitKt.getSp(12)), TextUnit.box-impl(TextUnitKt.getSp(16)), TextUnit.box-impl(TextUnitKt.getSp(20)), $composer, 438 | (7168 & ($changed << 9)))).unbox-impl();
    }

    @FunctionKeyMeta(key = -1120876805, startOffset = 12855, endOffset = 12924)
    @Composable
    /* JADX INFO: renamed from: dialogTitleSize-5XXgJZs, reason: not valid java name */
    public final long m1882dialogTitleSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1120876805, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.dialogTitleSize (Dimens.kt:366)");
        }
        return ((TextUnit) adaptiveDevice(TextUnit.box-impl(TextUnitKt.getSp(16)), TextUnit.box-impl(TextUnitKt.getSp(20)), TextUnit.box-impl(TextUnitKt.getSp(26)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 1368395426, startOffset = 12979, endOffset = 13047)
    @Composable
    /* JADX INFO: renamed from: dialogItemSize-5XXgJZs, reason: not valid java name */
    private long m1883dialogItemSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1368395426, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.dialogItemSize (Dimens.kt:370)");
        }
        return ((TextUnit) adaptiveDevice(TextUnit.box-impl(TextUnitKt.getSp(15)), TextUnit.box-impl(TextUnitKt.getSp(19)), TextUnit.box-impl(TextUnitKt.getSp(23)), $composer, 438 | (7168 & ($changed << 9)))).unbox-impl();
    }

    @FunctionKeyMeta(key = -1090673001, startOffset = 13115, endOffset = 13184)
    @Composable
    /* JADX INFO: renamed from: dialogLabelSize-5XXgJZs, reason: not valid java name */
    private long m1884dialogLabelSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1090673001, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.dialogLabelSize (Dimens.kt:374)");
        }
        return ((TextUnit) adaptiveDevice(TextUnit.box-impl(TextUnitKt.getSp(12)), TextUnit.box-impl(TextUnitKt.getSp(16)), TextUnit.box-impl(TextUnitKt.getSp(20)), $composer, 438 | (7168 & ($changed << 9)))).unbox-impl();
    }

    @FunctionKeyMeta(key = -1075303423, startOffset = 13241, endOffset = 13311)
    @Composable
    /* JADX INFO: renamed from: dialogButtonSize-5XXgJZs, reason: not valid java name */
    public final long m1885dialogButtonSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1075303423, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.dialogButtonSize (Dimens.kt:378)");
        }
        return ((TextUnit) adaptiveDevice(TextUnit.box-impl(TextUnitKt.getSp(14)), TextUnit.box-impl(TextUnitKt.getSp(18)), TextUnit.box-impl(TextUnitKt.getSp(22)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 710811011, startOffset = 13378, endOffset = 13440)
    @Composable
    /* JADX INFO: renamed from: dialogIconSize-chRvn1I, reason: not valid java name */
    public final float m1886dialogIconSizechRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(710811011, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.dialogIconSize (Dimens.kt:382)");
        }
        return ((Dp) adaptiveDevice(Dp.box-impl(Dp.constructor-impl(16.0f)), Dp.box-impl(Dp.constructor-impl(22.0f)), Dp.box-impl(Dp.constructor-impl(28.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 1539766319, startOffset = 13602, endOffset = 13659)
    @Composable
    /* JADX INFO: renamed from: overlayIconSize-chRvn1I, reason: not valid java name */
    public final float m1887overlayIconSizechRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1539766319, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.overlayIconSize (Dimens.kt:388)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(40.0f)), Dp.box-impl(Dp.constructor-impl(48.0f)), Dp.box-impl(Dp.constructor-impl(56.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -1096222388, startOffset = 13746, endOffset = 13809)
    @Composable
    /* JADX INFO: renamed from: overlayDescSize-5XXgJZs, reason: not valid java name */
    public final long m1888overlayDescSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1096222388, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.overlayDescSize (Dimens.kt:392)");
        }
        return ((TextUnit) adaptive(TextUnit.box-impl(TextUnitKt.getSp(12)), TextUnit.box-impl(TextUnitKt.getSp(14)), TextUnit.box-impl(TextUnitKt.getSp(16)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -694631733, startOffset = 13881, endOffset = 13949)
    @Composable
    public final float overlayCardWidthFraction(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-694631733, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.overlayCardWidthFraction (Dimens.kt:396)");
        }
        return ((Number) adaptive(Float.valueOf(0.85f), Float.valueOf(0.7f), Float.valueOf(0.55f), $composer, 3510)).floatValue();
    }

    @FunctionKeyMeta(key = -1187299550, startOffset = 14009, endOffset = 14065)
    @Composable
    /* JADX INFO: renamed from: overlayPadding-chRvn1I, reason: not valid java name */
    public final float m1889overlayPaddingchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1187299550, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.overlayPadding (Dimens.kt:400)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(20.0f)), Dp.box-impl(Dp.constructor-impl(24.0f)), Dp.box-impl(Dp.constructor-impl(28.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 664830248, startOffset = 14239, endOffset = 14301)
    @Composable
    /* JADX INFO: renamed from: profileAvatarSize-chRvn1I, reason: not valid java name */
    public final float m1890profileAvatarSizechRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(664830248, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.profileAvatarSize (Dimens.kt:406)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(130.0f)), Dp.box-impl(Dp.constructor-impl(180.0f)), Dp.box-impl(Dp.constructor-impl(200.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 1902218691, startOffset = 14389, endOffset = 14454)
    @Composable
    /* JADX INFO: renamed from: profileListCardHeight-chRvn1I, reason: not valid java name */
    public final float m1891profileListCardHeightchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1902218691, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.profileListCardHeight (Dimens.kt:410)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(90.0f)), Dp.box-impl(Dp.constructor-impl(100.0f)), Dp.box-impl(Dp.constructor-impl(110.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -1006447637, startOffset = 14544, endOffset = 14605)
    @Composable
    /* JADX INFO: renamed from: profileActionHeight-chRvn1I, reason: not valid java name */
    public final float m1892profileActionHeightchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1006447637, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.profileActionHeight (Dimens.kt:414)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(56.0f)), Dp.box-impl(Dp.constructor-impl(60.0f)), Dp.box-impl(Dp.constructor-impl(64.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -2067130804, startOffset = 14673, endOffset = 14736)
    @Composable
    /* JADX INFO: renamed from: profileSectionSpacing-chRvn1I, reason: not valid java name */
    public final float m1893profileSectionSpacingchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2067130804, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.profileSectionSpacing (Dimens.kt:418)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(24.0f)), Dp.box-impl(Dp.constructor-impl(28.0f)), Dp.box-impl(Dp.constructor-impl(32.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -1742855815, startOffset = 14791, endOffset = 14851)
    @Composable
    /* JADX INFO: renamed from: profileCardPadding-chRvn1I, reason: not valid java name */
    public final float m1894profileCardPaddingchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1742855815, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.profileCardPadding (Dimens.kt:422)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(16.0f)), Dp.box-impl(Dp.constructor-impl(18.0f)), Dp.box-impl(Dp.constructor-impl(20.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -272143386, startOffset = 14906, endOffset = 14975)
    @Composable
    /* JADX INFO: renamed from: profileStatsValueSize-5XXgJZs, reason: not valid java name */
    public final long m1895profileStatsValueSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-272143386, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.profileStatsValueSize (Dimens.kt:426)");
        }
        return ((TextUnit) adaptive(TextUnit.box-impl(TextUnitKt.getSp(24)), TextUnit.box-impl(TextUnitKt.getSp(28)), TextUnit.box-impl(TextUnitKt.getSp(32)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -1858895680, startOffset = 15044, endOffset = 15110)
    @Composable
    /* JADX INFO: renamed from: profileHeadingSize-5XXgJZs, reason: not valid java name */
    public final long m1896profileHeadingSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1858895680, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.profileHeadingSize (Dimens.kt:430)");
        }
        return ((TextUnit) adaptive(TextUnit.box-impl(TextUnitKt.getSp(22)), TextUnit.box-impl(TextUnitKt.getSp(24)), TextUnit.box-impl(TextUnitKt.getSp(28)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -1882338477, startOffset = 15259, endOffset = 15322)
    @Composable
    /* JADX INFO: renamed from: episodeGridMinSize-chRvn1I, reason: not valid java name */
    public final float m1897episodeGridMinSizechRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1882338477, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.episodeGridMinSize (Dimens.kt:436)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(100.0f)), Dp.box-impl(Dp.constructor-impl(130.0f)), Dp.box-impl(Dp.constructor-impl(150.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 304674339, startOffset = 15397, endOffset = 15456)
    @Composable
    /* JADX INFO: renamed from: episodeGridSpacing-chRvn1I, reason: not valid java name */
    public final float m1898episodeGridSpacingchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(304674339, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.episodeGridSpacing (Dimens.kt:440)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(8.0f)), Dp.box-impl(Dp.constructor-impl(10.0f)), Dp.box-impl(Dp.constructor-impl(12.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 16596029, startOffset = 15524, endOffset = 15587)
    @Composable
    /* JADX INFO: renamed from: episodeGridCardHeight-chRvn1I, reason: not valid java name */
    public final float m1899episodeGridCardHeightchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(16596029, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.episodeGridCardHeight (Dimens.kt:444)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(64.0f)), Dp.box-impl(Dp.constructor-impl(72.0f)), Dp.box-impl(Dp.constructor-impl(80.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -1103680181, startOffset = 15667, endOffset = 15728)
    @Composable
    /* JADX INFO: renamed from: episodeScreenPadding-chRvn1I, reason: not valid java name */
    public final float m1900episodeScreenPaddingchRvn1I(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1103680181, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.episodeScreenPadding (Dimens.kt:448)");
        }
        return ((Dp) adaptive(Dp.box-impl(Dp.constructor-impl(8.0f)), Dp.box-impl(Dp.constructor-impl(12.0f)), Dp.box-impl(Dp.constructor-impl(16.0f)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = -1816617297, startOffset = 15808, endOffset = 15873)
    @Composable
    /* JADX INFO: renamed from: episodeNumberSize-5XXgJZs, reason: not valid java name */
    public final long m1901episodeNumberSize5XXgJZs(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1816617297, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.episodeNumberSize (Dimens.kt:452)");
        }
        return ((TextUnit) adaptive(TextUnit.box-impl(TextUnitKt.getSp(14)), TextUnit.box-impl(TextUnitKt.getSp(16)), TextUnit.box-impl(TextUnitKt.getSp(18)), $composer, 3510)).unbox-impl();
    }

    @FunctionKeyMeta(key = 385949640, startOffset = 5166, endOffset = 5208)
    @Composable
    private final int widthLevel(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(385949640, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.widthLevel (Dimens.kt:150)");
        }
        int i = 14 & $changed;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-225337288, i, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.windowWidthLevel (Dimens.kt:134)");
        }
        return layoutInfo($composer, 14 & i).getWidthLevel();
    }

    @FunctionKeyMeta(key = -108753839, startOffset = 5238, endOffset = 5426)
    @Composable
    private final <T> T adaptive(T t, T t2, T t3, Composer $composer, int $changed) {
        T t4;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-108753839, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.adaptive (Dimens.kt:153)");
        }
        int i = 14 & ($changed >> 9);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(385949640, i, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.widthLevel (Dimens.kt:150)");
        }
        int i2 = 14 & i;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-225337288, i2, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.windowWidthLevel (Dimens.kt:134)");
        }
        switch (layoutInfo($composer, 14 & i2).getWidthLevel()) {
            case 1:
                t4 = t2;
                break;
            case 2:
                t4 = t3;
                break;
            default:
                t4 = t;
                break;
        }
        return t4;
    }

    @FunctionKeyMeta(key = 21030855, startOffset = 9865, endOffset = 10062)
    @Composable
    private final <T> T adaptiveDevice(T t, T t2, T t3, Composer $composer, int $changed) {
        T t4;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(21030855, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.adaptiveDevice (Dimens.kt:281)");
        }
        int i = 14 & ($changed >> 9);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1757783860, i, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.deviceLevel (Dimens.kt:274)");
        }
        switch (layoutInfo($composer, 14 & i).getDeviceLevel()) {
            case 1:
                t4 = t2;
                break;
            case 2:
                t4 = t3;
                break;
            default:
                t4 = t;
                break;
        }
        return t4;
    }
}
