package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.FocusInteractionKt;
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
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.RedoKt;
import androidx.compose.material.icons.filled.AspectRatioKt;
import androidx.compose.material.icons.filled.LockOpenKt;
import androidx.compose.material.icons.filled.SlowMotionVideoKt;
import androidx.compose.material.icons.filled.SwapHorizKt;
import androidx.compose.material.icons.rounded.CastKt;
import androidx.compose.material.icons.rounded.Forward10Kt;
import androidx.compose.material.icons.rounded.PauseKt;
import androidx.compose.material.icons.rounded.PlayArrowKt;
import androidx.compose.material.icons.rounded.Replay10Kt;
import androidx.compose.material.icons.rounded.ReplayKt;
import androidx.compose.material.icons.rounded.SkipNextKt;
import androidx.compose.material.icons.rounded.SkipPreviousKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SkikoMenu_skikoKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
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
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.PopupProperties;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlaybackState;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.ResolvedServer;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.VideoScaleMode;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.Iterator;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: CommonPlayerControls.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CommonPlayerControlsKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u008e\u0001\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001\u001a?\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\r\u001a\u0092\u0005\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u001e2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060)2\b\b\u0002\u00102\u001a\u00020\f2\b\b\u0002\u00103\u001a\u00020\n2\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00162\u001c\b\u0002\u00107\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001608\u0018\u00010\u001e2\u0016\b\u0002\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010)2\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\u001c\b\u0002\u0010;\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\u0004\u0012\u00020\u00060)2\u0014\b\u0002\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060)2\b\b\u0002\u0010=\u001a\u00020>2\b\b\u0002\u0010?\u001a\u00020\n2\u0016\b\u0002\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010)2\u0016\b\u0002\u0010A\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010)2\u0014\b\u0002\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\n0)2\u0015\b\u0002\u0010C\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010D\u001a\u00020E2\b\b\u0002\u0010F\u001a\u00020EH\u0007b\u0002\b\u000eb\f\bI\u0012\b\bJ\u0012\u0004\b\b(K¢\u0006\u0004\bG\u0010H\u001a\f\u0010L\u001a\u00020>*\u00020>H\u0002\u001aM\u0010M\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\n2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010=\u001a\u00020>H\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010O\u001a\u007f\u0010P\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010Q\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001f\u001a\u00020\u00162\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010=\u001a\u00020>H\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010R\u001a\u0087\u0001\u0010S\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060)2\b\b\u0002\u0010=\u001a\u00020>2\u0014\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010)2\u0006\u0010?\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010T\u001a\u00ad\u0002\u0010U\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020$2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060)2\u0006\u00102\u001a\u00020\f2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00162\u001c\b\u0002\u00107\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001608\u0018\u00010\u001e2\u0016\b\u0002\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010)2\u001a\u0010;\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\u0004\u0012\u00020\u00060)2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010=\u001a\u00020>H\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010V\u001ai\u0010Z\u001a\u00020\u00062\u0006\u0010[\u001a\u00020E2\u0006\u0010\\\u001a\u00020]2\u0006\u00102\u001a\u00020\f2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060)2\u0006\u0010^\u001a\u00020\n2\u0012\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060)H\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0004\b`\u0010a\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"&\u0010W\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0016080\u001eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u0010Y¨\u0006b²\u0006\n\u0010c\u001a\u00020\nX\u008a\u0084\u0002²\u0006\f\u0010d\u001a\u0004\u0018\u00010eX\u008a\u008e\u0002²\u0006\u001e\u0010f\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\u0004\u0012\u00020\u00060)X\u008a\u0084\u0002"}, d2 = {"INTRO_OUTRO_SKIP_SECONDS", "", "introOutroSkipTarget", "positionMs", "durationMs", "PlayerSkipIntroOutroButton", "", "onClick", "Lkotlin/Function0;", "enabled", "", "controlScale", "", "(Lkotlin/jvm/functions/Function0;ZFLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "CommonPlayerControls", "playbackState", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;", "animeName", "", "episodeNumber", "", "isVisible", "isControlsLocked", "currentServer", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;", "availableServers", "", "selectedLanguage", "availableLanguages", "hasNextEpisode", "hasPreviousEpisode", "videoScaleMode", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode;", "onToggleVisibility", "onPlay", "onPause", "onSeekTo", "Lkotlin/Function1;", "onNavigateBack", "onNextEpisode", "onPreviousEpisode", "onShowServerList", "onShowLanguageList", "onVideoScaleToggle", "onToggleControlsLock", "onSpeedChanged", "currentSpeed", "speedBoostEnabled", "onSpeedBoostStart", "onSpeedBoostEnd", "anime4KLabel", "anime4KOptions", "Lkotlin/Pair;", "onAnime4KSelected", "onCastClick", "onControlMenuChanged", "onScrubbingChanged", "modifier", "Landroidx/compose/ui/Modifier;", "desktop", "onSeekBy", "onSideSeek", "canChainSideSeek", "countdown", "headerInset", "Landroidx/compose/ui/unit/Dp;", "footerLift", "CommonPlayerControls-EMQ2aAM", "(Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;Ljava/lang/String;IZZLcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;Ljava/util/List;Ljava/lang/String;Ljava/util/List;ZZLcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;FZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;FFFLandroidx/compose/runtime/Composer;IIIIIII)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[_]]", "playerEdgeShading", "CommonLockedOverlay", "onUnlock", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "CommonControlsTopBar", "serverName", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "CommonControlsCenter", "(Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;ZFLandroidx/compose/runtime/Composer;II)V", "CommonControlsBottomBar", "(ZZLcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;FLjava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V", "playerSpeedOptions", "getPlayerSpeedOptions", "()Ljava/util/List;", "CommonSpeedSelector", "iconSize", "labelSize", "Landroidx/compose/ui/unit/TextUnit;", "expanded", "onExpandedChange", "CommonSpeedSelector-BxJXsLU", "(FJFLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "focused", "openMenu", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/ControlMenu;", "notifyControlMenu"})
@SourceDebugExtension({"SMAP\nCommonPlayerControls.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonPlayerControls.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonPlayerControlsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 TextUnit.kt\nandroidx/compose/ui/unit/TextUnit\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 14 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 15 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 16 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 17 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 18 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 19 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,819:1\n1047#2,6:820\n1047#2,6:830\n1047#2,6:836\n1047#2,6:842\n1047#2,6:850\n1047#2,6:856\n1047#2,6:902\n1047#2,6:908\n1047#2,6:914\n1047#2,6:920\n1047#2,6:1213\n1047#2,6:1223\n1047#2,6:1231\n1047#2,6:1246\n1047#2,6:1252\n1047#2,6:1286\n1047#2,6:1325\n1047#2,6:1331\n1047#2,6:1378\n1047#2,6:1384\n1047#2,6:1490\n1047#2,6:1538\n1047#2,6:1584\n1047#2,6:1590\n142#3:826\n142#3:827\n142#3:828\n142#3:829\n142#3:848\n142#3:849\n142#3:894\n142#3:896\n142#3:961\n142#3:1066\n142#3:1099\n142#3:1133\n142#3:1134\n142#3:1219\n142#3:1221\n142#3:1229\n142#3:1237\n142#3:1399\n142#3:1401\n142#3:1402\n142#3:1432\n142#3:1496\n142#3:1532\n142#3:1534\n142#3:1545\n70#4:862\n67#4,9:863\n77#4:901\n70#4:926\n68#4,8:927\n77#4:960\n70#4:1292\n66#4,10:1293\n77#4:1340\n70#4:1345\n66#4,10:1346\n77#4:1393\n70#4:1454\n67#4,9:1455\n77#4:1489\n81#5,6:872\n88#5,6:887\n96#5:900\n81#5,6:935\n88#5,6:950\n96#5:959\n81#5,6:972\n88#5,6:987\n81#5,6:1004\n88#5,6:1019\n81#5,6:1036\n88#5,6:1051\n96#5:1060\n96#5:1064\n81#5,6:1077\n88#5,6:1092\n81#5,6:1111\n88#5,6:1126\n96#5:1137\n96#5:1141\n81#5,6:1153\n88#5,6:1168\n96#5:1177\n96#5:1181\n81#5,6:1191\n88#5,6:1206\n96#5:1241\n81#5,6:1264\n88#5,6:1279\n81#5,6:1303\n88#5,6:1318\n96#5:1339\n96#5:1343\n81#5,6:1356\n88#5,6:1371\n96#5:1392\n81#5,6:1410\n88#5,6:1425\n96#5:1452\n81#5,6:1464\n88#5,6:1479\n96#5:1488\n81#5,6:1557\n88#5,6:1572\n96#5:1581\n402#6,9:878\n411#6:893\n412#6,2:898\n402#6,9:941\n411#6,3:956\n402#6,9:978\n411#6:993\n402#6,9:1010\n411#6:1025\n402#6,9:1042\n411#6,3:1057\n412#6,2:1062\n402#6,9:1083\n411#6:1098\n402#6,9:1117\n411#6:1132\n412#6,2:1135\n412#6,2:1139\n402#6,9:1159\n411#6,3:1174\n412#6,2:1179\n402#6,9:1197\n411#6:1212\n412#6,2:1239\n402#6,9:1270\n411#6:1285\n402#6,9:1309\n411#6:1324\n412#6,2:1337\n412#6,2:1341\n402#6,9:1362\n411#6:1377\n412#6,2:1390\n402#6,9:1416\n411#6:1431\n412#6,2:1450\n402#6,9:1470\n411#6,3:1485\n402#6,9:1563\n411#6,3:1578\n82#7:895\n61#7:897\n82#7:1143\n82#7:1183\n82#7:1184\n61#7:1220\n61#7:1222\n61#7:1230\n61#7:1238\n82#7:1243\n82#7:1400\n82#7:1403\n82#7:1433\n82#7:1531\n82#7:1533\n87#8:962\n84#8,9:963\n87#8:1026\n84#8,9:1027\n94#8:1061\n94#8:1182\n87#8:1546\n83#8,10:1547\n94#8:1582\n99#9:994\n96#9,9:995\n106#9:1065\n99#9:1067\n96#9,9:1068\n99#9:1100\n95#9,10:1101\n106#9:1138\n106#9:1142\n99#9:1144\n97#9,8:1145\n106#9:1178\n99#9,6:1185\n106#9:1242\n99#9,6:1258\n106#9:1344\n99#9,6:1404\n106#9:1453\n152#10,2:1244\n152#10,2:1440\n152#10,2:1448\n152#10,2:1535\n85#11:1394\n85#11:1395\n117#11,2:1396\n85#11:1398\n254#12,6:1434\n254#12,6:1442\n57#13:1497\n57#13:1508\n61#13:1511\n61#13:1517\n61#13:1520\n61#13:1523\n60#14:1498\n53#14,3:1501\n53#14,3:1505\n60#14:1509\n70#14:1512\n53#14,3:1514\n70#14:1518\n70#14:1521\n70#14:1524\n23#15:1499\n23#15:1510\n23#15:1519\n23#15:1522\n23#15:1525\n33#16:1500\n33#16:1513\n30#17:1504\n237#18,5:1526\n2199#19:1537\n2200#19:1544\n2199#19:1583\n2200#19:1596\n*S KotlinDebug\n*F\n+ 1 CommonPlayerControls.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonPlayerControlsKt\n*L\n94#1:820,6\n186#1:830,6\n187#1:836,6\n192#1:842,6\n208#1:850,6\n210#1:856,6\n352#1:902,6\n356#1:908,6\n355#1:914,6\n354#1:920,6\n528#1:1213,6\n559#1:1223,6\n574#1:1231,6\n618#1:1246,6\n621#1:1252,6\n713#1:1286,6\n719#1:1325,6\n730#1:1331,6\n781#1:1378,6\n798#1:1384,6\n271#1:1490,6\n744#1:1538,6\n803#1:1584,6\n810#1:1590,6\n99#1:826\n100#1:827\n103#1:828\n104#1:829\n195#1:848\n196#1:849\n276#1:894\n280#1:896\n411#1:961\n448#1:1066\n458#1:1099\n467#1:1133\n468#1:1134\n529#1:1219\n548#1:1221\n560#1:1229\n575#1:1237\n109#1:1399\n110#1:1401\n112#1:1402\n118#1:1432\n294#1:1496\n657#1:1532\n658#1:1534\n788#1:1545\n199#1:862\n199#1:863,9\n199#1:901\n348#1:926\n348#1:927,8\n348#1:960\n718#1:1292\n718#1:1293,10\n718#1:1340\n780#1:1345\n780#1:1346,10\n780#1:1393\n226#1:1454\n226#1:1455,9\n226#1:1489\n199#1:872,6\n199#1:887,6\n199#1:900\n348#1:935,6\n348#1:950,6\n348#1:959\n411#1:972,6\n411#1:987,6\n412#1:1004,6\n412#1:1019,6\n424#1:1036,6\n424#1:1051,6\n424#1:1060\n412#1:1064\n445#1:1077,6\n445#1:1092,6\n460#1:1111,6\n460#1:1126,6\n460#1:1137\n445#1:1141\n479#1:1153,6\n479#1:1168,6\n479#1:1177\n411#1:1181\n521#1:1191,6\n521#1:1206,6\n521#1:1241\n627#1:1264,6\n627#1:1279,6\n718#1:1303,6\n718#1:1318,6\n718#1:1339\n627#1:1343\n780#1:1356,6\n780#1:1371,6\n780#1:1392\n107#1:1410,6\n107#1:1425,6\n107#1:1452\n226#1:1464,6\n226#1:1479,6\n226#1:1488\n805#1:1557,6\n805#1:1572,6\n805#1:1581\n199#1:878,9\n199#1:893\n199#1:898,2\n348#1:941,9\n348#1:956,3\n411#1:978,9\n411#1:993\n412#1:1010,9\n412#1:1025\n424#1:1042,9\n424#1:1057,3\n412#1:1062,2\n445#1:1083,9\n445#1:1098\n460#1:1117,9\n460#1:1132\n460#1:1135,2\n445#1:1139,2\n479#1:1159,9\n479#1:1174,3\n411#1:1179,2\n521#1:1197,9\n521#1:1212\n521#1:1239,2\n627#1:1270,9\n627#1:1285\n718#1:1309,9\n718#1:1324\n718#1:1337,2\n627#1:1341,2\n780#1:1362,9\n780#1:1377\n780#1:1390,2\n107#1:1416,9\n107#1:1431\n107#1:1450,2\n226#1:1470,9\n226#1:1485,3\n805#1:1563,9\n805#1:1578,3\n276#1:895\n280#1:897\n478#1:1143\n518#1:1183\n519#1:1184\n529#1:1220\n548#1:1222\n560#1:1230\n575#1:1238\n615#1:1243\n109#1:1400\n112#1:1403\n118#1:1433\n638#1:1531\n657#1:1533\n411#1:962\n411#1:963,9\n424#1:1026\n424#1:1027,9\n424#1:1061\n411#1:1182\n805#1:1546\n805#1:1547,10\n805#1:1582\n412#1:994\n412#1:995,9\n412#1:1065\n445#1:1067\n445#1:1068,9\n460#1:1100\n460#1:1101,10\n460#1:1138\n445#1:1142\n479#1:1144\n479#1:1145,8\n479#1:1178\n521#1:1185,6\n521#1:1242\n627#1:1258,6\n627#1:1344\n107#1:1404,6\n107#1:1453\n616#1:1244,2\n124#1:1440,2\n131#1:1448,2\n662#1:1535,2\n95#1:1394\n618#1:1395\n618#1:1396,2\n619#1:1398\n124#1:1434,6\n131#1:1442,6\n331#1:1497\n332#1:1508\n332#1:1511\n323#1:1517\n324#1:1520\n328#1:1523\n331#1:1498\n331#1:1501,3\n332#1:1505,3\n332#1:1509\n332#1:1512\n332#1:1514,3\n323#1:1518\n324#1:1521\n328#1:1524\n331#1:1499\n332#1:1510\n323#1:1519\n324#1:1522\n328#1:1525\n331#1:1500\n332#1:1513\n332#1:1504\n623#1:1526,5\n732#1:1537\n732#1:1544\n800#1:1583\n800#1:1596\n*E\n"})
public final class CommonPlayerControlsKt {
    private static final long INTRO_OUTRO_SKIP_SECONDS = 85;
    private static final List<Pair<Float, String>> playerSpeedOptions = CollectionsKt.listOf(new Pair[]{TuplesKt.to(Float.valueOf(0.25f), "Muy lento"), TuplesKt.to(Float.valueOf(0.5f), "Lento"), TuplesKt.to(Float.valueOf(0.75f), "Algo lento"), TuplesKt.to(Float.valueOf(1.0f), "Normal"), TuplesKt.to(Float.valueOf(1.25f), "Algo rápido"), TuplesKt.to(Float.valueOf(1.5f), "Rápido"), TuplesKt.to(Float.valueOf(1.75f), "Más rápido"), TuplesKt.to(Float.valueOf(2.0f), "Muy rápido")});

    private static final Unit PlayerSkipIntroOutroButton$lambda$3(Function0 $onClick, boolean $enabled, float $controlScale, int $$changed, int $$default, Composer $composer, int $force) {
        PlayerSkipIntroOutroButton($onClick, $enabled, $controlScale, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit CommonPlayerControls_EMQ2aAM$lambda$6(PlaybackState $playbackState, String $animeName, int $episodeNumber, boolean $isVisible, boolean $isControlsLocked, ResolvedServer $currentServer, List $availableServers, String $selectedLanguage, List $availableLanguages, boolean $hasNextEpisode, boolean $hasPreviousEpisode, VideoScaleMode $videoScaleMode, Function0 $onToggleVisibility, Function0 $onPlay, Function0 $onPause, Function1 $onSeekTo, Function0 $onNavigateBack, Function0 $onNextEpisode, Function0 $onPreviousEpisode, Function0 $onShowServerList, Function0 $onShowLanguageList, Function0 $onVideoScaleToggle, Function0 $onToggleControlsLock, Function1 $onSpeedChanged, float $currentSpeed, boolean $speedBoostEnabled, Function0 $onSpeedBoostStart, Function0 $onSpeedBoostEnd, String $anime4KLabel, List $anime4KOptions, Function1 $onAnime4KSelected, Function0 $onCastClick, Function1 $onControlMenuChanged, Function1 $onScrubbingChanged, Modifier $modifier, boolean $desktop, Function1 $onSeekBy, Function1 $onSideSeek, Function1 $canChainSideSeek, Function2 $countdown, float $controlScale, float $headerInset, float $footerLift, int $$changed, int $$changed1, int $$changed2, int $$changed3, int $$changed4, int $$default, int $$default1, Composer $composer, int $force) {
        m1474CommonPlayerControlsEMQ2aAM($playbackState, $animeName, $episodeNumber, $isVisible, $isControlsLocked, $currentServer, $availableServers, $selectedLanguage, $availableLanguages, $hasNextEpisode, $hasPreviousEpisode, $videoScaleMode, $onToggleVisibility, $onPlay, $onPause, $onSeekTo, $onNavigateBack, $onNextEpisode, $onPreviousEpisode, $onShowServerList, $onShowLanguageList, $onVideoScaleToggle, $onToggleControlsLock, $onSpeedChanged, $currentSpeed, $speedBoostEnabled, $onSpeedBoostStart, $onSpeedBoostEnd, $anime4KLabel, $anime4KOptions, $onAnime4KSelected, $onCastClick, $onControlMenuChanged, $onScrubbingChanged, $modifier, $desktop, $onSeekBy, $onSideSeek, $canChainSideSeek, $countdown, $controlScale, $headerInset, $footerLift, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), RecomposeScopeImplKt.updateChangedFlags($$changed1), RecomposeScopeImplKt.updateChangedFlags($$changed2), RecomposeScopeImplKt.updateChangedFlags($$changed3), RecomposeScopeImplKt.updateChangedFlags($$changed4), $$default, $$default1);
        return Unit.INSTANCE;
    }

    private static final Unit CommonLockedOverlay$lambda$5(boolean $isVisible, Function0 $onToggleVisibility, Function0 $onUnlock, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        CommonLockedOverlay($isVisible, $onToggleVisibility, $onUnlock, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit CommonControlsTopBar$lambda$1(String $animeName, int $episodeNumber, String $serverName, String $selectedLanguage, Function0 $onNavigateBack, Function0 $onToggleControlsLock, Function0 $onCastClick, float $controlScale, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        CommonControlsTopBar($animeName, $episodeNumber, $serverName, $selectedLanguage, $onNavigateBack, $onToggleControlsLock, $onCastClick, $controlScale, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit CommonControlsCenter$lambda$1(PlaybackState $playbackState, Function0 $onPlay, Function0 $onPause, Function1 $onSeekTo, Modifier $modifier, Function1 $onSeekBy, boolean $desktop, float $controlScale, int $$changed, int $$default, Composer $composer, int $force) {
        CommonControlsCenter($playbackState, $onPlay, $onPause, $onSeekTo, $modifier, $onSeekBy, $desktop, $controlScale, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit CommonControlsBottomBar$lambda$6(boolean $hasNextEpisode, boolean $hasPreviousEpisode, VideoScaleMode $videoScaleMode, List $availableServers, List $availableLanguages, String $selectedLanguage, Function0 $onPreviousEpisode, Function0 $onNextEpisode, Function0 $onVideoScaleToggle, Function0 $onShowServerList, Function0 $onShowLanguageList, Function1 $onSpeedChanged, float $currentSpeed, String $anime4KLabel, List $anime4KOptions, Function1 $onAnime4KSelected, Function1 $onControlMenuChanged, float $controlScale, Modifier $modifier, int $$changed, int $$changed1, int $$default, Composer $composer, int $force) {
        CommonControlsBottomBar($hasNextEpisode, $hasPreviousEpisode, $videoScaleMode, $availableServers, $availableLanguages, $selectedLanguage, $onPreviousEpisode, $onNextEpisode, $onVideoScaleToggle, $onShowServerList, $onShowLanguageList, $onSpeedChanged, $currentSpeed, $anime4KLabel, $anime4KOptions, $onAnime4KSelected, $onControlMenuChanged, $controlScale, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), RecomposeScopeImplKt.updateChangedFlags($$changed1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit CommonSpeedSelector_BxJXsLU$lambda$1(float $iconSize, long $labelSize, float $currentSpeed, Function1 $onSpeedChanged, boolean $expanded, Function1 $onExpandedChange, int $$changed, Composer $composer, int $force) {
        m1475CommonSpeedSelectorBxJXsLU($iconSize, $labelSize, $currentSpeed, $onSpeedChanged, $expanded, $onExpandedChange, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static long introOutroSkipTarget(long positionMs, long durationMs) {
        long targetMs = positionMs + 85000;
        return durationMs > 0 ? RangesKt.coerceAtMost(targetMs, durationMs) : targetMs;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008a  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:32:0x009b  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:45:0x010c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0126  */
    /* JADX WARN: Code duplicated, block: B:49:0x012f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0147  */
    /* JADX WARN: Code duplicated, block: B:53:0x0157  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:63:0x01dc A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1437906986, startOffset = 4451, endOffset = 6385)
    @Composable
    private static void PlayerSkipIntroOutroButton(Function0<Unit> function0, boolean enabled, float controlScale, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        State focused$delegate;
        Modifier modifier;
        long jColor;
        BorderStroke borderStroke;
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer2 = $composer.startRestartGroup(1437906986);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(enabled) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(controlScale) ? 256 : 128;
            }
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    controlScale = 1.0f;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1437906986, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerSkipIntroOutroButton (CommonPlayerControls.kt:92)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                InteractionSource interactionSource = (MutableInteractionSource) obj;
                focused$delegate = FocusInteractionKt.collectIsFocusedAsState(interactionSource, $composer2, 6);
                if (controlScale < 1.0f) {
                    modifier = SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(40.0f), 1, (Object) null);
                } else {
                    modifier = Modifier.Companion;
                }
                Modifier modifier2 = modifier;
                Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                if (PlayerSkipIntroOutroButton$lambda$1(focused$delegate)) {
                    jColor = ColorKt.Color(4113707574L);
                } else {
                    jColor = ColorKt.Color(3860930853L);
                }
                long j = jColor;
                long j2 = Color.Companion.getWhite-0d7_KjU();
                if (PlayerSkipIntroOutroButton$lambda$1(focused$delegate)) {
                    borderStroke = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(2.0f), Color.Companion.getWhite-0d7_KjU());
                } else {
                    borderStroke = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
                }
                float f = controlScale;
                SurfaceKt.Surface-o_FOJdg(function0, modifier2, enabled, shape, j, j2, 0.0f, 0.0f, borderStroke, interactionSource, ComposableLambdaKt.rememberComposableLambda(510907263, true, (v1, v2) -> {
                    return PlayerSkipIntroOutroButton$lambda$2(r12, v1, v2);
                }, $composer2, 54), $composer2, 805502976 | (14 & $dirty) | (896 & ($dirty << 3)), 6, 192);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                float f2 = controlScale;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return PlayerSkipIntroOutroButton$lambda$3(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if (($dirty & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 4) != 0) {
                controlScale = 1.0f;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1437906986, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerSkipIntroOutroButton (CommonPlayerControls.kt:92)");
            }
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv2);
                obj = value$iv2;
            } else {
                obj = it$iv;
            }
            InteractionSource interactionSource2 = (MutableInteractionSource) obj;
            focused$delegate = FocusInteractionKt.collectIsFocusedAsState(interactionSource2, $composer2, 6);
            if (controlScale < 1.0f) {
                modifier = SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(40.0f), 1, (Object) null);
            } else {
                modifier = Modifier.Companion;
            }
            Modifier modifier3 = modifier;
            Shape shape2 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
            if (PlayerSkipIntroOutroButton$lambda$1(focused$delegate)) {
                jColor = ColorKt.Color(4113707574L);
            } else {
                jColor = ColorKt.Color(3860930853L);
            }
            long j3 = jColor;
            long j4 = Color.Companion.getWhite-0d7_KjU();
            if (PlayerSkipIntroOutroButton$lambda$1(focused$delegate)) {
                borderStroke = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(2.0f), Color.Companion.getWhite-0d7_KjU());
            } else {
                borderStroke = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
            }
            float f3 = controlScale;
            SurfaceKt.Surface-o_FOJdg(function0, modifier3, enabled, shape2, j3, j4, 0.0f, 0.0f, borderStroke, interactionSource2, ComposableLambdaKt.rememberComposableLambda(510907263, true, (v1, v2) -> {
                return PlayerSkipIntroOutroButton$lambda$2(r12, v1, v2);
            }, $composer2, 54), $composer2, 805502976 | (14 & $dirty) | (896 & ($dirty << 3)), 6, 192);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            float f4 = controlScale;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return PlayerSkipIntroOutroButton$lambda$3(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final boolean PlayerSkipIntroOutroButton$lambda$1(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 510907263, startOffset = 5170, endOffset = 6383)
    @Composable
    private static final Unit PlayerSkipIntroOutroButton$lambda$2(float $controlScale, Composer $composer, int $changed) {
        long jPack;
        long jPack2;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(510907263, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerSkipIntroOutroButton.<anonymous> (CommonPlayerControls.kt:106)");
            }
            Modifier modifier = Modifier.Companion;
            float arg0$iv = Dp.constructor-impl(14.0f);
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(modifier, Dp.constructor-impl((arg0$iv * $controlScale) + 0.0f), $controlScale < 1.0f ? Dp.constructor-impl(5.0f) : Dp.constructor-impl(10.0f));
            Arrangement arrangement = Arrangement.INSTANCE;
            float arg0$iv2 = Dp.constructor-impl(8.0f);
            Arrangement.Horizontal horizontalArrangement$iv = arrangement.spacedBy-0680j_4(Dp.constructor-impl((arg0$iv2 * $controlScale) + 0.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 48);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ImageVector redo = RedoKt.getRedo(Icons.AutoMirrored.Rounded.INSTANCE);
            String strStringResource = StringResourcesKt.stringResource(String0_commonMainKt.getAction_skip_intro_outro(Res.string.INSTANCE), $composer, 0);
            Modifier modifier2 = Modifier.Companion;
            float arg0$iv3 = Dp.constructor-impl(18.0f);
            IconKt.Icon-ww6aTOc(redo, strStringResource, SizeKt.size-3ABfNKs(modifier2, Dp.constructor-impl((arg0$iv3 * $controlScale) + 0.0f)), 0L, $composer, 0, 8);
            TextStyle label = MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelLarge();
            if (!((TextUnit.getRawType-impl(label.getFontSize-XSAIIZE()) > 0L ? 1 : (TextUnit.getRawType-impl(label.getFontSize-XSAIIZE()) == 0L ? 0 : -1)) == 0)) {
                long arg0$iv4 = label.getFontSize-XSAIIZE();
                TextUnitKt.checkArithmetic--R2X_6o(arg0$iv4);
                jPack = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv4), TextUnit.getValue-impl(arg0$iv4) * $controlScale);
            } else {
                jPack = label.getFontSize-XSAIIZE();
            }
            TextKt.Text-Nvy7gAk("Saltar OP/ED", (Modifier) null, 0L, (TextAutoSize) null, jPack, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, label, $composer, 1572870, 0, 130990);
            TextStyle duration = MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelMedium();
            if (!((TextUnit.getRawType-impl(duration.getFontSize-XSAIIZE()) > 0L ? 1 : (TextUnit.getRawType-impl(duration.getFontSize-XSAIIZE()) == 0L ? 0 : -1)) == 0)) {
                long arg0$iv5 = duration.getFontSize-XSAIIZE();
                TextUnitKt.checkArithmetic--R2X_6o(arg0$iv5);
                jPack2 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv5), TextUnit.getValue-impl(arg0$iv5) * $controlScale);
            } else {
                jPack2 = duration.getFontSize-XSAIIZE();
            }
            TextKt.Text-Nvy7gAk("+85 s", (Modifier) null, 0L, (TextAutoSize) null, jPack2, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, duration, $composer, 0, 0, 131054);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit CommonPlayerControls_EMQ2aAM$lambda$0$0(Function0 it) {
        return Unit.INSTANCE;
    }

    private static final Unit CommonPlayerControls_EMQ2aAM$lambda$1$0(boolean it) {
        return Unit.INSTANCE;
    }

    private static final boolean CommonPlayerControls_EMQ2aAM$lambda$2$0(long it) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:277:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:278:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:280:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:282:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:283:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:287:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:288:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:290:0x0608  */
    /* JADX WARN: Code duplicated, block: B:292:0x0616  */
    /* JADX WARN: Code duplicated, block: B:293:0x061c  */
    /* JADX WARN: Code duplicated, block: B:297:0x062a  */
    /* JADX WARN: Code duplicated, block: B:298:0x0631  */
    /* JADX WARN: Code duplicated, block: B:300:0x0639  */
    /* JADX WARN: Code duplicated, block: B:302:0x0647  */
    /* JADX WARN: Code duplicated, block: B:303:0x064c  */
    /* JADX WARN: Code duplicated, block: B:307:0x0659  */
    /* JADX WARN: Code duplicated, block: B:308:0x0660  */
    /* JADX WARN: Code duplicated, block: B:310:0x0668  */
    /* JADX WARN: Code duplicated, block: B:312:0x0676  */
    /* JADX WARN: Code duplicated, block: B:313:0x067b  */
    /* JADX WARN: Code duplicated, block: B:317:0x0688  */
    /* JADX WARN: Code duplicated, block: B:318:0x068f  */
    /* JADX WARN: Code duplicated, block: B:320:0x0697  */
    /* JADX WARN: Code duplicated, block: B:322:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:323:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:327:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:328:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:330:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:332:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:333:0x06da  */
    /* JADX WARN: Code duplicated, block: B:337:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:338:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:340:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:342:0x0705  */
    /* JADX WARN: Code duplicated, block: B:343:0x070a  */
    /* JADX WARN: Code duplicated, block: B:347:0x0718  */
    /* JADX WARN: Code duplicated, block: B:348:0x071f  */
    /* JADX WARN: Code duplicated, block: B:350:0x0727  */
    /* JADX WARN: Code duplicated, block: B:352:0x0735  */
    /* JADX WARN: Code duplicated, block: B:353:0x0739  */
    /* JADX WARN: Code duplicated, block: B:357:0x0746  */
    /* JADX WARN: Code duplicated, block: B:358:0x074d  */
    /* JADX WARN: Code duplicated, block: B:360:0x0755  */
    /* JADX WARN: Code duplicated, block: B:362:0x0763  */
    /* JADX WARN: Code duplicated, block: B:363:0x0768  */
    /* JADX WARN: Code duplicated, block: B:367:0x0776  */
    /* JADX WARN: Code duplicated, block: B:368:0x077e  */
    /* JADX WARN: Code duplicated, block: B:370:0x0787  */
    /* JADX WARN: Code duplicated, block: B:372:0x0795  */
    /* JADX WARN: Code duplicated, block: B:373:0x079b  */
    /* JADX WARN: Code duplicated, block: B:377:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:385:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:389:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:391:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:394:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:397:0x0806  */
    /* JADX WARN: Code duplicated, block: B:400:0x0811  */
    /* JADX WARN: Code duplicated, block: B:403:0x081c  */
    /* JADX WARN: Code duplicated, block: B:406:0x0827  */
    /* JADX WARN: Code duplicated, block: B:409:0x0832  */
    /* JADX WARN: Code duplicated, block: B:412:0x083c  */
    /* JADX WARN: Code duplicated, block: B:415:0x0846  */
    /* JADX WARN: Code duplicated, block: B:417:0x085c  */
    /* JADX WARN: Code duplicated, block: B:418:0x0871  */
    /* JADX WARN: Code duplicated, block: B:422:0x0882  */
    /* JADX WARN: Code duplicated, block: B:424:0x0898  */
    /* JADX WARN: Code duplicated, block: B:425:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:429:0x08bf  */
    /* JADX WARN: Code duplicated, block: B:432:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:435:0x08da  */
    /* JADX WARN: Code duplicated, block: B:438:0x08e5  */
    /* JADX WARN: Code duplicated, block: B:441:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:443:0x0907  */
    /* JADX WARN: Code duplicated, block: B:444:0x091c  */
    /* JADX WARN: Code duplicated, block: B:448:0x092f  */
    /* JADX WARN: Code duplicated, block: B:451:0x093b  */
    /* JADX WARN: Code duplicated, block: B:454:0x0947  */
    /* JADX WARN: Code duplicated, block: B:457:0x0956  */
    /* JADX WARN: Code duplicated, block: B:460:0x0962  */
    /* JADX WARN: Code duplicated, block: B:463:0x097a  */
    /* JADX WARN: Code duplicated, block: B:464:0x0993  */
    /* JADX WARN: Code duplicated, block: B:466:0x0998  */
    /* JADX WARN: Code duplicated, block: B:469:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:471:0x09ea  */
    /* JADX WARN: Code duplicated, block: B:472:0x0a09  */
    /* JADX WARN: Code duplicated, block: B:475:0x0a25  */
    /* JADX WARN: Code duplicated, block: B:476:0x0a29  */
    /* JADX WARN: Code duplicated, block: B:479:0x0a3a  */
    /* JADX WARN: Code duplicated, block: B:482:0x0a49  */
    /* JADX WARN: Code duplicated, block: B:487:0x0ae7  */
    /* JADX WARN: Code duplicated, block: B:490:0x0afb  */
    /* JADX WARN: Code duplicated, block: B:491:0x0b07  */
    /* JADX WARN: Code duplicated, block: B:494:0x0b6b  */
    /* JADX WARN: Code duplicated, block: B:495:0x0bab  */
    /* JADX WARN: Code duplicated, block: B:498:0x0bbf  */
    /* JADX WARN: Code duplicated, block: B:501:0x0bc8  */
    /* JADX WARN: Code duplicated, block: B:504:0x0c13  */
    /* JADX WARN: Code duplicated, block: B:507:0x0c1c  */
    /* JADX WARN: Code duplicated, block: B:510:0x0c24  */
    /* JADX WARN: Code duplicated, block: B:511:0x0c3c  */
    /* JADX WARN: Code duplicated, block: B:515:0x0d18  */
    /* JADX WARN: Code duplicated, block: B:518:0x0d2a  */
    /* JADX WARN: Code duplicated, block: B:521:0x0d96 A[RETURN] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:415:0x0846
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @androidx.compose.runtime.internal.FunctionKeyMeta(key = 755524946, startOffset = 7103, endOffset = 13810)
    @androidx.compose.runtime.Composable
    @androidx.compose.runtime.ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[_]]")
    /* JADX INFO: renamed from: CommonPlayerControls-EMQ2aAM, reason: not valid java name */
    public static final void m1474CommonPlayerControlsEMQ2aAM(com.darkdeveloper.kawaiianimes.ui.player.platform.PlaybackState r52, java.lang.String r53, int r54, boolean r55, boolean r56, com.darkdeveloper.kawaiianimes.ui.player.viewmodel.ResolvedServer r57, java.util.List<com.darkdeveloper.kawaiianimes.ui.player.viewmodel.ResolvedServer> r58, java.lang.String r59, java.util.List<java.lang.String> r60, boolean r61, boolean r62, com.darkdeveloper.kawaiianimes.ui.player.viewmodel.VideoScaleMode r63, kotlin.jvm.functions.Function0<kotlin.Unit> r64, kotlin.jvm.functions.Function0<kotlin.Unit> r65, kotlin.jvm.functions.Function0<kotlin.Unit> r66, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r67, kotlin.jvm.functions.Function0<kotlin.Unit> r68, kotlin.jvm.functions.Function0<kotlin.Unit> r69, kotlin.jvm.functions.Function0<kotlin.Unit> r70, kotlin.jvm.functions.Function0<kotlin.Unit> r71, kotlin.jvm.functions.Function0<kotlin.Unit> r72, kotlin.jvm.functions.Function0<kotlin.Unit> r73, kotlin.jvm.functions.Function0<kotlin.Unit> r74, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r75, float r76, boolean r77, kotlin.jvm.functions.Function0<kotlin.Unit> r78, kotlin.jvm.functions.Function0<kotlin.Unit> r79, java.lang.String r80, java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r81, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r82, kotlin.jvm.functions.Function0<kotlin.Unit> r83, kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> r84, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r85, androidx.compose.ui.Modifier r86, boolean r87, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r88, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r89, kotlin.jvm.functions.Function1<? super java.lang.Long, java.lang.Boolean> r90, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r91, float r92, float r93, float r94, androidx.compose.runtime.Composer r95, int r96, int r97, int r98, int r99, int r100, int r101, int r102) {
        /*
            Method dump skipped, instruction units count: 3479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonPlayerControlsKt.m1474CommonPlayerControlsEMQ2aAM(com.darkdeveloper.kawaiianimes.ui.player.platform.PlaybackState, java.lang.String, int, boolean, boolean, com.darkdeveloper.kawaiianimes.ui.player.viewmodel.ResolvedServer, java.util.List, java.lang.String, java.util.List, boolean, boolean, com.darkdeveloper.kawaiianimes.ui.player.viewmodel.VideoScaleMode, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, float, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.lang.String, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, float, float, float, androidx.compose.runtime.Composer, int, int, int, int, int, int, int):void");
    }

    private static final Unit CommonPlayerControls_EMQ2aAM$lambda$4$0(Function0 $onToggleVisibility) {
        $onToggleVisibility.invoke();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1804925009, startOffset = 11529, endOffset = 11823)
    @Composable
    private static final Unit CommonPlayerControls_EMQ2aAM$lambda$5$1(Function1 $onSeekTo, PlaybackState $playbackState, float $controlScale, boolean enabled, Composer $composer, int $changed) {
        Object obj;
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(enabled) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1804925009, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonPlayerControls.<anonymous>.<anonymous> (CommonPlayerControls.kt:269)");
            }
            boolean invalid$iv = $composer.changed($onSeekTo) | $composer.changedInstance($playbackState);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return CommonPlayerControls_EMQ2aAM$lambda$5$1$0$0(r0, r1);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            PlayerSkipIntroOutroButton((Function0) obj, enabled, $controlScale, $composer, 112 & ($dirty << 3), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1775045271, startOffset = 12113, endOffset = 13802)
    @Composable
    private static final Unit CommonPlayerControls_EMQ2aAM$lambda$5$2(PlaybackState $playbackState, String $selectedLanguage, Function1 $onSeekTo, boolean $desktop, Function1 $onScrubbingChanged, float $controlScale, boolean $hasNextEpisode, boolean $hasPreviousEpisode, VideoScaleMode $videoScaleMode, List $availableServers, List $availableLanguages, Function0 $onPreviousEpisode, Function0 $onNextEpisode, Function0 $onVideoScaleToggle, Function0 $onShowServerList, Function0 $onShowLanguageList, Function1 $onSpeedChanged, float $currentSpeed, String $anime4KLabel, List $anime4KOptions, Function1 $onAnime4KSelected, Function1 $onControlMenuChanged, ColumnScope $this$PlayerFooter, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$PlayerFooter, "$this$PlayerFooter");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1775045271, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonPlayerControls.<anonymous>.<anonymous> (CommonPlayerControls.kt:282)");
            }
            CommonSeekbarKt.CommonSeekbar($playbackState.getPositionMs(), $playbackState.getDurationMs(), $playbackState.getBufferedPositionMs(), $selectedLanguage, $onSeekTo, PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(4.0f), 7, (Object) null), $desktop, $onScrubbingChanged, $controlScale, $composer, 196608, 0);
            CommonControlsBottomBar($hasNextEpisode, $hasPreviousEpisode, $videoScaleMode, $availableServers, $availableLanguages, $selectedLanguage, $onPreviousEpisode, $onNextEpisode, $onVideoScaleToggle, $onShowServerList, $onShowLanguageList, $onSpeedChanged, $currentSpeed, $anime4KLabel, $anime4KOptions, $onAnime4KSelected, $onControlMenuChanged, $controlScale, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), $composer, 0, 100663296, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Modifier playerEdgeShading(Modifier $this$playerEdgeShading) {
        return DrawModifierKt.drawWithCache($this$playerEdgeShading, CommonPlayerControlsKt::playerEdgeShading$lambda$0);
    }

    private static final DrawResult playerEdgeShading$lambda$0(CacheDrawScope $this$drawWithCache) {
        Intrinsics.checkNotNullParameter($this$drawWithCache, "$this$drawWithCache");
        float top = Float.intBitsToFloat((int) $this$drawWithCache.getSize-NH-jbRc()) * 0.34f;
        float bottom = Float.intBitsToFloat((int) $this$drawWithCache.getSize-NH-jbRc()) * 0.6f;
        Brush topFade = Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.88f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())}), 0.0f, top, 0, 10, (Object) null);
        Brush bottomFade = Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null))}), 0.0f, Float.intBitsToFloat((int) $this$drawWithCache.getSize-NH-jbRc()), 0, 8, (Object) null);
        return $this$drawWithCache.onDrawBehind((v4) -> {
            return playerEdgeShading$lambda$0$0(r1, r2, r3, r4, v4);
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Unit playerEdgeShading$lambda$0$0(Brush $topFade, float $top, Brush $bottomFade, float $bottom, DrawScope drawScope) {
        Intrinsics.checkNotNullParameter(drawScope, "$this$onDrawBehind");
        float width$iv = Float.intBitsToFloat((int) (drawScope.getSize-NH-jbRc() >> 32));
        long v1$iv$iv = Float.floatToRawIntBits(width$iv);
        long v2$iv$iv = Float.floatToRawIntBits($top);
        DrawScope.drawRect-AsUm42w$default(drawScope, $topFade, 0L, Size.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 122, (Object) null);
        long v1$iv$iv2 = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv2 = Float.floatToRawIntBits($bottom);
        long j = Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L));
        drawScope.getSize-NH-jbRc();
        float width$iv2 = Float.intBitsToFloat((int) (drawScope >> 32));
        float height$iv = Float.intBitsToFloat((int) drawScope.getSize-NH-jbRc()) - $bottom;
        long v1$iv$iv3 = Float.floatToRawIntBits(width$iv2);
        long v2$iv$iv3 = Float.floatToRawIntBits(height$iv);
        DrawScope.drawRect-AsUm42w$default(drawScope, $bottomFade, j, Size.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00be  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:48:0x010f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0132  */
    /* JADX WARN: Code duplicated, block: B:52:0x0136  */
    /* JADX WARN: Code duplicated, block: B:58:0x0157  */
    /* JADX WARN: Code duplicated, block: B:62:0x0196  */
    /* JADX WARN: Code duplicated, block: B:63:0x019a  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:72:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:73:0x0201  */
    /* JADX WARN: Code duplicated, block: B:79:0x021e  */
    /* JADX WARN: Code duplicated, block: B:83:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:86:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:87:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:91:0x036d  */
    /* JADX WARN: Code duplicated, block: B:94:0x037f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0393 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1586697869, startOffset = 14591, endOffset = 16279)
    @Composable
    private static final void CommonLockedOverlay(boolean isVisible, Function0<Unit> function0, Function0<Unit> function1, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object objRememberedValue;
        Object obj;
        Modifier modifier2;
        MutableInteractionSource mutableInteractionSource;
        Indication indication;
        boolean z2;
        String str;
        Role role;
        String str2;
        boolean z3;
        boolean invalid$iv;
        Object obj2;
        Function0 function2;
        boolean z4;
        boolean invalid$iv2;
        Object obj3;
        Function0 function3;
        boolean z5;
        boolean z6;
        boolean invalid$iv3;
        Object obj4;
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(1586697869);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(isVisible) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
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
                    ComposerKt.traceEventStart(1586697869, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonLockedOverlay (CommonPlayerControls.kt:346)");
                }
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = objRememberedValue;
                }
                MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) obj;
                modifier2 = modifierFillMaxSize$default;
                mutableInteractionSource = mutableInteractionSource2;
                indication = null;
                z2 = false;
                str = null;
                role = null;
                str2 = null;
                if (($dirty & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z3;
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv2 = () -> {
                        return CommonLockedOverlay$lambda$1$0(r0);
                    };
                    modifier2 = modifier2;
                    mutableInteractionSource = mutableInteractionSource;
                    indication = null;
                    z2 = false;
                    str = null;
                    role = null;
                    str2 = null;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv;
                }
                function2 = (Function0) obj2;
                if (($dirty & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv2 = z4;
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Modifier modifier3 = modifier2;
                    Object value$iv3 = () -> {
                        return CommonLockedOverlay$lambda$2$0(r0);
                    };
                    modifier2 = modifier3;
                    mutableInteractionSource = mutableInteractionSource;
                    indication = null;
                    z2 = false;
                    str = null;
                    role = null;
                    str2 = null;
                    function2 = function2;
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv2;
                }
                function3 = (Function0) obj3;
                z5 = false;
                if (($dirty & 112) == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                invalid$iv3 = z6;
                Object it$iv3 = $composer2.rememberedValue();
                if (!invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                    Modifier modifier4 = modifier2;
                    Object value$iv4 = () -> {
                        return CommonLockedOverlay$lambda$3$0(r0);
                    };
                    modifier2 = modifier4;
                    mutableInteractionSource = mutableInteractionSource;
                    indication = null;
                    z2 = false;
                    str = null;
                    role = null;
                    str2 = null;
                    function2 = function2;
                    function3 = function3;
                    z5 = false;
                    $composer2.updateRememberedValue(value$iv4);
                    obj4 = value$iv4;
                } else {
                    obj4 = it$iv3;
                }
                Modifier modifier$iv = ClickableKt.combinedClickable-auXiCPI$default(modifier2, mutableInteractionSource, indication, z2, str, role, str2, function2, function3, z5, (Function0) obj4, 316, (Object) null);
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
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
                ExitTransition exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
                ComposableSingletons$CommonPlayerControlsKt composableSingletons$CommonPlayerControlsKt = ComposableSingletons$CommonPlayerControlsKt.INSTANCE;
                AnimatedVisibilityKt.AnimatedVisibility(isVisible, (Modifier) null, enterTransitionFadeIn$default, exitTransitionFadeOut$default, (String) null, ComposableSingletons$CommonPlayerControlsKt.lambda$974611567, $composer2, 200064 | (14 & $dirty), 18);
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
                    return CommonLockedOverlay$lambda$5(r1, r2, r3, r4, r5, r6, v6, v7);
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
                ComposerKt.traceEventStart(1586697869, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonLockedOverlay (CommonPlayerControls.kt:346)");
            }
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
            objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv5 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv5);
                obj = value$iv5;
            } else {
                obj = objRememberedValue;
            }
            MutableInteractionSource mutableInteractionSource3 = (MutableInteractionSource) obj;
            modifier2 = modifierFillMaxSize$default2;
            mutableInteractionSource = mutableInteractionSource3;
            indication = null;
            z2 = false;
            str = null;
            role = null;
            str2 = null;
            if (($dirty & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            invalid$iv = z3;
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv6 = () -> {
                    return CommonLockedOverlay$lambda$1$0(r0);
                };
                modifier2 = modifier2;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z2 = false;
                str = null;
                role = null;
                str2 = null;
                $composer2.updateRememberedValue(value$iv6);
                obj2 = value$iv6;
            } else {
                Object value$iv7 = () -> {
                    return CommonLockedOverlay$lambda$1$0(r0);
                };
                modifier2 = modifier2;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z2 = false;
                str = null;
                role = null;
                str2 = null;
                $composer2.updateRememberedValue(value$iv7);
                obj2 = value$iv7;
            }
            function2 = (Function0) obj2;
            if (($dirty & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            invalid$iv2 = z4;
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Modifier modifier6 = modifier2;
                Object value$iv8 = () -> {
                    return CommonLockedOverlay$lambda$2$0(r0);
                };
                modifier2 = modifier6;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z2 = false;
                str = null;
                role = null;
                str2 = null;
                function2 = function2;
                $composer2.updateRememberedValue(value$iv8);
                obj3 = value$iv8;
            } else {
                Modifier modifier7 = modifier2;
                Object value$iv9 = () -> {
                    return CommonLockedOverlay$lambda$2$0(r0);
                };
                modifier2 = modifier7;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z2 = false;
                str = null;
                role = null;
                str2 = null;
                function2 = function2;
                $composer2.updateRememberedValue(value$iv9);
                obj3 = value$iv9;
            }
            function3 = (Function0) obj3;
            z5 = false;
            if (($dirty & 112) == 32) {
                z6 = true;
            } else {
                z6 = false;
            }
            invalid$iv3 = z6;
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv3) {
                Modifier modifier8 = modifier2;
                Object value$iv10 = () -> {
                    return CommonLockedOverlay$lambda$3$0(r0);
                };
                modifier2 = modifier8;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z2 = false;
                str = null;
                role = null;
                str2 = null;
                function2 = function2;
                function3 = function3;
                z5 = false;
                $composer2.updateRememberedValue(value$iv10);
                obj4 = value$iv10;
            } else {
                Modifier modifier9 = modifier2;
                Object value$iv11 = () -> {
                    return CommonLockedOverlay$lambda$3$0(r0);
                };
                modifier2 = modifier9;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z2 = false;
                str = null;
                role = null;
                str2 = null;
                function2 = function2;
                function3 = function3;
                z5 = false;
                $composer2.updateRememberedValue(value$iv11);
                obj4 = value$iv11;
            }
            Modifier modifier$iv2 = ClickableKt.combinedClickable-auXiCPI$default(modifier2, mutableInteractionSource, indication, z2, str, role, str2, function2, function3, z5, (Function0) obj4, 316, (Object) null);
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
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
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            EnterTransition enterTransitionFadeIn$default2 = EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
            ExitTransition exitTransitionFadeOut$default2 = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
            ComposableSingletons$CommonPlayerControlsKt composableSingletons$CommonPlayerControlsKt2 = ComposableSingletons$CommonPlayerControlsKt.INSTANCE;
            AnimatedVisibilityKt.AnimatedVisibility(isVisible, (Modifier) null, enterTransitionFadeIn$default2, exitTransitionFadeOut$default2, (String) null, ComposableSingletons$CommonPlayerControlsKt.lambda$974611567, $composer2, 200064 | (14 & $dirty), 18);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier10 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return CommonLockedOverlay$lambda$5(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    private static final Unit CommonLockedOverlay$lambda$3$0(Function0 $onToggleVisibility) {
        $onToggleVisibility.invoke();
        return Unit.INSTANCE;
    }

    private static final Unit CommonLockedOverlay$lambda$2$0(Function0 $onUnlock) {
        $onUnlock.invoke();
        return Unit.INSTANCE;
    }

    private static final Unit CommonLockedOverlay$lambda$1$0(Function0 $onUnlock) {
        $onUnlock.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:102:0x0417  */
    /* JADX WARN: Code duplicated, block: B:103:0x0423  */
    /* JADX WARN: Code duplicated, block: B:106:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:109:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:110:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:113:0x0628  */
    /* JADX WARN: Code duplicated, block: B:114:0x0693  */
    /* JADX WARN: Code duplicated, block: B:117:0x070b  */
    /* JADX WARN: Code duplicated, block: B:120:0x071f  */
    /* JADX WARN: Code duplicated, block: B:121:0x072b  */
    /* JADX WARN: Code duplicated, block: B:124:0x08c3  */
    /* JADX WARN: Code duplicated, block: B:127:0x08d7  */
    /* JADX WARN: Code duplicated, block: B:128:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:131:0x0946  */
    /* JADX WARN: Code duplicated, block: B:132:0x0986  */
    /* JADX WARN: Code duplicated, block: B:136:0x09da  */
    /* JADX WARN: Code duplicated, block: B:139:0x09ec  */
    /* JADX WARN: Code duplicated, block: B:142:0x0a0a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x014e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0152  */
    /* JADX WARN: Code duplicated, block: B:74:0x015f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0168  */
    /* JADX WARN: Code duplicated, block: B:79:0x0176  */
    /* JADX WARN: Code duplicated, block: B:82:0x018d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0203  */
    /* JADX WARN: Code duplicated, block: B:88:0x0217  */
    /* JADX WARN: Code duplicated, block: B:89:0x0223  */
    /* JADX WARN: Code duplicated, block: B:92:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:95:0x0307  */
    /* JADX WARN: Code duplicated, block: B:96:0x0313  */
    /* JADX WARN: Code duplicated, block: B:99:0x0403  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2012789969, startOffset = 16415, endOffset = 20280)
    @Composable
    private static final void CommonControlsTopBar(String animeName, int episodeNumber, String serverName, String selectedLanguage, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, float controlScale, Modifier modifier, Composer $composer, int $changed, int i) throws NoWhenBranchMatchedException {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        AnimeLanguage animeLanguageFromCode;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        float actionIconSize;
        Function0 factory$iv$iv$iv6;
        Composer $composer2 = $composer.startRestartGroup(-2012789969);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(animeName) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(episodeNumber) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(serverName) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(selectedLanguage) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= $composer2.changed(controlScale) ? 8388608 : 4194304;
        }
        if ((i & 256) == 0) {
            if (($changed & 100663296) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 67108864 : 33554432;
            }
            if (($dirty & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 256) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2012789969, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsTopBar (CommonPlayerControls.kt:407)");
                }
                AnimeLanguage.Companion companion = AnimeLanguage.INSTANCE;
                animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                if (animeLanguageFromCode == null) {
                    animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                }
                AnimeLanguage lang = animeLanguageFromCode;
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(modifier, Dp.constructor-impl(8.0f), Dp.constructor-impl(8.0f));
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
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
                Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer2, 48);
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
                RowScope $this$CommonControlsTopBar_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
                ComposableSingletons$CommonPlayerControlsKt composableSingletons$CommonPlayerControlsKt = ComposableSingletons$CommonPlayerControlsKt.INSTANCE;
                IconButtonKt.IconButton(function0, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$CommonPlayerControlsKt.lambda$1490966455, $composer2, 1572864 | (14 & ($dirty >> 12)), 62);
                Modifier modifier$iv3 = RowScope.weight$default($this$CommonControlsTopBar_u24lambda_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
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
                TextKt.Text-Nvy7gAk(animeName, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, Dimens.INSTANCE.m1866playerTitleSize5XXgJZs($composer2, 6), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getStart-e0LSkKk()), 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1573248 | (14 & $dirty), 28032, 232362);
                TextKt.Text-Nvy7gAk("Episodio " + episodeNumber, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, Dimens.INSTANCE.m1868playerInfoSize5XXgJZs($composer2, 6), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getStart-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 261098);
                $composer2.endNode();
                $composer2.endNode();
                Modifier modifier$iv4 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 0.0f, 14, (Object) null);
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv2, $composer2, 48);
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
                RowScope rowScope = RowScopeInstance.INSTANCE;
                if (serverName != null) {
                    $composer2.startReplaceGroup(-291774748);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-292090917);
                    TextKt.Text-Nvy7gAk("Servidor: " + serverName, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, Dimens.INSTANCE.m1868playerInfoSize5XXgJZs($composer2, 6), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getStart-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 261098);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer2, 6);
                    $composer2.endReplaceGroup();
                }
                Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv5 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv3, $composer2, 48);
                int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv5);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("Idioma: ", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, Dimens.INSTANCE.m1868playerInfoSize5XXgJZs($composer2, 6), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getStart-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 390, 0, 261098);
                LanguageFlagIconKt.m1014LanguageFlagIconmkeQTyY(lang, null, Dp.constructor-impl(16.0f), Dp.constructor-impl(12.0f), Dp.constructor-impl(2.0f), $composer2, 28032, 2);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk(lang.getShortName(), (Modifier) null, lang.m548getPrimaryColor0d7_KjU(), (TextAutoSize) null, Dimens.INSTANCE.m1868playerInfoSize5XXgJZs($composer2, 6), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1572864, 0, 262058);
                $composer2.endNode();
                $composer2.endNode();
                float arg0$iv = Dimens.INSTANCE.m1873playerBottomIconSizechRvn1I($composer2, 6);
                actionIconSize = Dp.constructor-impl((arg0$iv * controlScale) + 0.0f);
                Modifier modifier$iv6 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getEnd();
                Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv4, $composer2, 6);
                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv6);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                if (function2 != null) {
                    $composer2.startReplaceGroup(356450725);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1512532349);
                    IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1713929988, true, (v1, v2) -> {
                        return CommonControlsTopBar$lambda$0$2$0(r8, v1, v2);
                    }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 18)), 62);
                    $composer2.endReplaceGroup();
                }
                IconButtonKt.IconButton(function1, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(292464575, true, (v1, v2) -> {
                    return CommonControlsTopBar$lambda$0$2$1(r8, v1, v2);
                }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 15)), 62);
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                    return CommonControlsTopBar$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                });
            }
        }
        i2 = $dirty;
        i3 = 100663296;
        $dirty = i2 | i3;
        if (($dirty & 38347923) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 256) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2012789969, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsTopBar (CommonPlayerControls.kt:407)");
            }
            AnimeLanguage.Companion companion2 = AnimeLanguage.INSTANCE;
            animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
            if (animeLanguageFromCode == null) {
                animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
            }
            AnimeLanguage lang2 = animeLanguageFromCode;
            Modifier modifier$iv7 = PaddingKt.padding-VpY3zN4(modifier, Dp.constructor-impl(8.0f), Dp.constructor-impl(8.0f));
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, 0);
            int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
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
            Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv8 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv5, $composer2, 48);
            int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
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
            Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$CommonControlsTopBar_u24lambda_u240_u241 = RowScopeInstance.INSTANCE;
            ComposableSingletons$CommonPlayerControlsKt composableSingletons$CommonPlayerControlsKt2 = ComposableSingletons$CommonPlayerControlsKt.INSTANCE;
            IconButtonKt.IconButton(function0, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$CommonPlayerControlsKt.lambda$1490966455, $composer2, 1572864 | (14 & ($dirty >> 12)), 62);
            Modifier modifier$iv9 = RowScope.weight$default($this$CommonControlsTopBar_u24lambda_u240_u241, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 0);
            int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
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
            Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, Integer.valueOf(compositeKeyHash$iv$iv9), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(animeName, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, Dimens.INSTANCE.m1866playerTitleSize5XXgJZs($composer2, 6), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getStart-e0LSkKk()), 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1573248 | (14 & $dirty), 28032, 232362);
            TextKt.Text-Nvy7gAk("Episodio " + episodeNumber, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, Dimens.INSTANCE.m1868playerInfoSize5XXgJZs($composer2, 6), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getStart-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 261098);
            $composer2.endNode();
            $composer2.endNode();
            Modifier modifier$iv10 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 0.0f, 14, (Object) null);
            Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv6, $composer2, 48);
            int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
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
            Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope4 = RowScopeInstance.INSTANCE;
            if (serverName != null) {
                $composer2.startReplaceGroup(-291774748);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-292090917);
                TextKt.Text-Nvy7gAk("Servidor: " + serverName, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, Dimens.INSTANCE.m1868playerInfoSize5XXgJZs($composer2, 6), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getStart-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 261098);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer2, 6);
                $composer2.endReplaceGroup();
            }
            Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv11 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv7, $composer2, 48);
            int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv5);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope5 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Idioma: ", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, Dimens.INSTANCE.m1868playerInfoSize5XXgJZs($composer2, 6), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getStart-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 390, 0, 261098);
            LanguageFlagIconKt.m1014LanguageFlagIconmkeQTyY(lang2, null, Dp.constructor-impl(16.0f), Dp.constructor-impl(12.0f), Dp.constructor-impl(2.0f), $composer2, 28032, 2);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk(lang2.getShortName(), (Modifier) null, lang2.m548getPrimaryColor0d7_KjU(), (TextAutoSize) null, Dimens.INSTANCE.m1868playerInfoSize5XXgJZs($composer2, 6), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1572864, 0, 262058);
            $composer2.endNode();
            $composer2.endNode();
            float arg0$iv2 = Dimens.INSTANCE.m1873playerBottomIconSizechRvn1I($composer2, 6);
            actionIconSize = Dp.constructor-impl((arg0$iv2 * controlScale) + 0.0f);
            Modifier modifier$iv12 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getEnd();
            Alignment.Vertical verticalAlignment$iv8 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv8, $composer2, 6);
            int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
            factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv6);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, Integer.valueOf(compositeKeyHash$iv$iv12), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope6 = RowScopeInstance.INSTANCE;
            if (function2 != null) {
                $composer2.startReplaceGroup(356450725);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1512532349);
                IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1713929988, true, (v1, v2) -> {
                    return CommonControlsTopBar$lambda$0$2$0(r8, v1, v2);
                }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 18)), 62);
                $composer2.endReplaceGroup();
            }
            IconButtonKt.IconButton(function1, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(292464575, true, (v1, v2) -> {
                return CommonControlsTopBar$lambda$0$2$1(r8, v1, v2);
            }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 15)), 62);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                return CommonControlsTopBar$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1713929988, startOffset = 19609, endOffset = 19901)
    @Composable
    private static final Unit CommonControlsTopBar$lambda$0$2$0(float $actionIconSize, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1713929988, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsTopBar.<anonymous>.<anonymous>.<anonymous> (CommonPlayerControls.kt:483)");
            }
            IconKt.Icon-ww6aTOc(CastKt.getCast(Icons.Rounded.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_cast(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, $actionIconSize), Color.Companion.getWhite-0d7_KjU(), $composer, 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 292464575, startOffset = 19957, endOffset = 20262)
    @Composable
    private static final Unit CommonControlsTopBar$lambda$0$2$1(float $actionIconSize, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(292464575, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsTopBar.<anonymous>.<anonymous>.<anonymous> (CommonPlayerControls.kt:491)");
            }
            IconKt.Icon-ww6aTOc(LockOpenKt.getLockOpen(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_lock_controls(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, $actionIconSize), Color.Companion.getWhite-0d7_KjU(), $composer, 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x030d  */
    /* JADX WARN: Code duplicated, block: B:110:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:112:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:113:0x0410  */
    /* JADX WARN: Code duplicated, block: B:115:0x0426  */
    /* JADX WARN: Code duplicated, block: B:119:0x0439  */
    /* JADX WARN: Code duplicated, block: B:123:0x044a  */
    /* JADX WARN: Code duplicated, block: B:124:0x044e  */
    /* JADX WARN: Code duplicated, block: B:127:0x045a  */
    /* JADX WARN: Code duplicated, block: B:128:0x045e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0470  */
    /* JADX WARN: Code duplicated, block: B:133:0x047b  */
    /* JADX WARN: Code duplicated, block: B:138:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:139:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:142:0x0501  */
    /* JADX WARN: Code duplicated, block: B:143:0x0505  */
    /* JADX WARN: Code duplicated, block: B:150:0x0523  */
    /* JADX WARN: Code duplicated, block: B:156:0x0544  */
    /* JADX WARN: Code duplicated, block: B:161:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:164:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:167:0x05e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:54:0x010b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0110  */
    /* JADX WARN: Code duplicated, block: B:59:0x011d  */
    /* JADX WARN: Code duplicated, block: B:61:0x012b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0130  */
    /* JADX WARN: Code duplicated, block: B:66:0x0141  */
    /* JADX WARN: Code duplicated, block: B:67:0x0145  */
    /* JADX WARN: Code duplicated, block: B:70:0x0152  */
    /* JADX WARN: Code duplicated, block: B:72:0x015a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0168  */
    /* JADX WARN: Code duplicated, block: B:78:0x022d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0241  */
    /* JADX WARN: Code duplicated, block: B:82:0x024d  */
    /* JADX WARN: Code duplicated, block: B:85:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:86:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:89:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:90:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:97:0x02ec  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -366708524, startOffset = 20424, endOffset = 23269)
    @Composable
    private static final void CommonControlsCenter(PlaybackState playbackState, Function0<Unit> function0, Function0<Unit> function1, Function1<? super Long, Unit> function2, Modifier modifier, Function1<? super Long, Unit> function3, boolean desktop, float controlScale, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        float playPauseSize;
        Function0 factory$iv$iv$iv;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean invalid$iv;
        Object obj;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean invalid$iv2;
        Object obj2;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean invalid$iv3;
        Object obj3;
        int i4;
        int i5;
        int i6;
        Composer $composer2 = $composer.startRestartGroup(-366708524);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(playbackState) : $composer2.changedInstance(playbackState) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 16384 : 8192;
            }
            if (($changed & 196608) == 0) {
                int i7 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                $dirty = i7 | i6;
            }
            if (($changed & 1572864) == 0) {
                int i8 = $dirty;
                if ($composer2.changed(desktop)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                $dirty = i8 | i5;
            }
            if (($changed & User32.WS_CAPTION) == 0) {
                int i9 = $dirty;
                if ($composer2.changed(controlScale)) {
                    i4 = 8388608;
                } else {
                    i4 = 4194304;
                }
                $dirty = i9 | i4;
            }
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 16) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-366708524, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsCenter (CommonPlayerControls.kt:516)");
                }
                float arg0$iv = Dimens.INSTANCE.m1871playerRewindSizechRvn1I($composer2, 6);
                float rewindSize = Dp.constructor-impl((arg0$iv * controlScale) + 0.0f);
                float arg0$iv2 = Dimens.INSTANCE.m1872playerPlayPauseSizechRvn1I($composer2, 6);
                playPauseSize = Dp.constructor-impl((arg0$iv2 * controlScale) + 0.0f);
                Modifier modifier$iv = modifier;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceEvenly();
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                int $changed$iv = 432 | (14 & ($dirty >> 12));
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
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
                RowScope rowScope = RowScopeInstance.INSTANCE;
                if (($dirty & 458752) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (($dirty & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z11 = z2 | z3;
                if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(playbackState))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv = z11 | z4;
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return CommonControlsCenter$lambda$0$0$0(r0, r1, r2);
                    };
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                Modifier modifier2 = Modifier.Companion;
                float other$iv = Dp.constructor-impl(16.0f);
                IconButtonKt.IconButton((Function0) obj, SizeKt.size-3ABfNKs(modifier2, Dp.constructor-impl(rewindSize + other$iv + 0.0f)), false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(-949805994, true, (v1, v2) -> {
                    return CommonControlsCenter$lambda$0$1(r8, v1, v2);
                }, $composer2, 54), $composer2, 1572864, 60);
                if (desktop && playbackState.isBuffering()) {
                    $composer2.startReplaceGroup(1629698756);
                    ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, playPauseSize), Color.Companion.getWhite-0d7_KjU(), 0.0f, 0L, 0, 0.0f, $composer2, 48, 60);
                    $composer2.endReplaceGroup();
                } else if (!playbackState.isEnded()) {
                    $composer2.startReplaceGroup(1630334752);
                    if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(playbackState))) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (($dirty & 896) == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z12 = z5 | z6;
                    if (($dirty & 112) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    invalid$iv2 = z12 | z7;
                    Object it$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = () -> {
                            return CommonControlsCenter$lambda$0$3$0(r0, r1, r2);
                        };
                        $composer2.updateRememberedValue(value$iv2);
                        obj2 = value$iv2;
                    } else {
                        obj2 = it$iv2;
                    }
                    Modifier modifier3 = Modifier.Companion;
                    float other$iv2 = Dp.constructor-impl(16.0f);
                    IconButtonKt.IconButton((Function0) obj2, SizeKt.size-3ABfNKs(modifier3, Dp.constructor-impl(playPauseSize + other$iv2 + 0.0f)), false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1414572282, true, (v2, v3) -> {
                        return CommonControlsCenter$lambda$0$4(r8, r9, v2, v3);
                    }, $composer2, 54), $composer2, 1572864, 60);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1629883950);
                    Modifier modifier4 = Modifier.Companion;
                    float other$iv3 = Dp.constructor-impl(16.0f);
                    IconButtonKt.IconButton(function0, SizeKt.size-3ABfNKs(modifier4, Dp.constructor-impl(playPauseSize + other$iv3 + 0.0f)), false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(145145562, true, (v1, v2) -> {
                        return CommonControlsCenter$lambda$0$2(r8, v1, v2);
                    }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 3)), 60);
                    $composer2.endReplaceGroup();
                }
                if (($dirty & 458752) == 131072) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (($dirty & 7168) == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z13 = z8 | z9;
                if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(playbackState))) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                invalid$iv3 = z13 | z10;
                Object it$iv3 = $composer2.rememberedValue();
                if (!invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = () -> {
                        return CommonControlsCenter$lambda$0$5$0(r0, r1, r2);
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv3;
                }
                Modifier modifier5 = Modifier.Companion;
                float other$iv4 = Dp.constructor-impl(16.0f);
                IconButtonKt.IconButton((Function0) obj3, SizeKt.size-3ABfNKs(modifier5, Dp.constructor-impl(rewindSize + other$iv4 + 0.0f)), false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(-1339138163, true, (v1, v2) -> {
                    return CommonControlsCenter$lambda$0$6(r8, v1, v2);
                }, $composer2, 54), $composer2, 1572864, 60);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier6 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return CommonControlsCenter$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i2 = $dirty;
        i3 = 24576;
        $dirty = i2 | i3;
        if (($changed & 196608) == 0) {
            int i10 = $dirty;
            if ($composer2.changedInstance(function3)) {
                i6 = 131072;
            } else {
                i6 = 65536;
            }
            $dirty = i10 | i6;
        }
        if (($changed & 1572864) == 0) {
            int i11 = $dirty;
            if ($composer2.changed(desktop)) {
                i5 = 1048576;
            } else {
                i5 = 524288;
            }
            $dirty = i11 | i5;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            int i12 = $dirty;
            if ($composer2.changed(controlScale)) {
                i4 = 8388608;
            } else {
                i4 = 4194304;
            }
            $dirty = i12 | i4;
        }
        if (($dirty & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 16) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-366708524, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsCenter (CommonPlayerControls.kt:516)");
            }
            float arg0$iv3 = Dimens.INSTANCE.m1871playerRewindSizechRvn1I($composer2, 6);
            float rewindSize2 = Dp.constructor-impl((arg0$iv3 * controlScale) + 0.0f);
            float arg0$iv4 = Dimens.INSTANCE.m1872playerPlayPauseSizechRvn1I($composer2, 6);
            playPauseSize = Dp.constructor-impl((arg0$iv4 * controlScale) + 0.0f);
            Modifier modifier$iv2 = modifier;
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getSpaceEvenly();
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            int $changed$iv2 = 432 | (14 & ($dirty >> 12));
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, (14 & ($changed$iv2 >> 3)) | (112 & ($changed$iv2 >> 3)));
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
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
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            if (($dirty & 458752) == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (($dirty & 7168) == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z14 = z2 | z3;
            if (($dirty & 14) != 4) {
                z4 = true;
            } else {
                z4 = true;
            }
            invalid$iv = z14 | z4;
            Object it$iv4 = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object value$iv4 = () -> {
                    return CommonControlsCenter$lambda$0$0$0(r0, r1, r2);
                };
                $composer2.updateRememberedValue(value$iv4);
                obj = value$iv4;
            } else {
                Object value$iv5 = () -> {
                    return CommonControlsCenter$lambda$0$0$0(r0, r1, r2);
                };
                $composer2.updateRememberedValue(value$iv5);
                obj = value$iv5;
            }
            Modifier modifier7 = Modifier.Companion;
            float other$iv5 = Dp.constructor-impl(16.0f);
            IconButtonKt.IconButton((Function0) obj, SizeKt.size-3ABfNKs(modifier7, Dp.constructor-impl(rewindSize2 + other$iv5 + 0.0f)), false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(-949805994, true, (v1, v2) -> {
                return CommonControlsCenter$lambda$0$1(r8, v1, v2);
            }, $composer2, 54), $composer2, 1572864, 60);
            if (desktop) {
                if (!playbackState.isEnded()) {
                    $composer2.startReplaceGroup(1630334752);
                    if (($dirty & 14) != 4) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (($dirty & 896) == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z15 = z5 | z6;
                    if (($dirty & 112) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    invalid$iv2 = z15 | z7;
                    Object it$iv5 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                        Object value$iv6 = () -> {
                            return CommonControlsCenter$lambda$0$3$0(r0, r1, r2);
                        };
                        $composer2.updateRememberedValue(value$iv6);
                        obj2 = value$iv6;
                    } else {
                        Object value$iv7 = () -> {
                            return CommonControlsCenter$lambda$0$3$0(r0, r1, r2);
                        };
                        $composer2.updateRememberedValue(value$iv7);
                        obj2 = value$iv7;
                    }
                    Modifier modifier8 = Modifier.Companion;
                    float other$iv6 = Dp.constructor-impl(16.0f);
                    IconButtonKt.IconButton((Function0) obj2, SizeKt.size-3ABfNKs(modifier8, Dp.constructor-impl(playPauseSize + other$iv6 + 0.0f)), false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1414572282, true, (v2, v3) -> {
                        return CommonControlsCenter$lambda$0$4(r8, r9, v2, v3);
                    }, $composer2, 54), $composer2, 1572864, 60);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1629883950);
                    Modifier modifier9 = Modifier.Companion;
                    float other$iv7 = Dp.constructor-impl(16.0f);
                    IconButtonKt.IconButton(function0, SizeKt.size-3ABfNKs(modifier9, Dp.constructor-impl(playPauseSize + other$iv7 + 0.0f)), false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(145145562, true, (v1, v2) -> {
                        return CommonControlsCenter$lambda$0$2(r8, v1, v2);
                    }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 3)), 60);
                    $composer2.endReplaceGroup();
                }
            } else if (!playbackState.isEnded()) {
                $composer2.startReplaceGroup(1630334752);
                if (($dirty & 14) != 4) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (($dirty & 896) == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z16 = z5 | z6;
                if (($dirty & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                invalid$iv2 = z16 | z7;
                Object it$iv6 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                    Object value$iv8 = () -> {
                        return CommonControlsCenter$lambda$0$3$0(r0, r1, r2);
                    };
                    $composer2.updateRememberedValue(value$iv8);
                    obj2 = value$iv8;
                } else {
                    Object value$iv9 = () -> {
                        return CommonControlsCenter$lambda$0$3$0(r0, r1, r2);
                    };
                    $composer2.updateRememberedValue(value$iv9);
                    obj2 = value$iv9;
                }
                Modifier modifier10 = Modifier.Companion;
                float other$iv8 = Dp.constructor-impl(16.0f);
                IconButtonKt.IconButton((Function0) obj2, SizeKt.size-3ABfNKs(modifier10, Dp.constructor-impl(playPauseSize + other$iv8 + 0.0f)), false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1414572282, true, (v2, v3) -> {
                    return CommonControlsCenter$lambda$0$4(r8, r9, v2, v3);
                }, $composer2, 54), $composer2, 1572864, 60);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1629883950);
                Modifier modifier11 = Modifier.Companion;
                float other$iv9 = Dp.constructor-impl(16.0f);
                IconButtonKt.IconButton(function0, SizeKt.size-3ABfNKs(modifier11, Dp.constructor-impl(playPauseSize + other$iv9 + 0.0f)), false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(145145562, true, (v1, v2) -> {
                    return CommonControlsCenter$lambda$0$2(r8, v1, v2);
                }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 3)), 60);
                $composer2.endReplaceGroup();
            }
            if (($dirty & 458752) == 131072) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (($dirty & 7168) == 2048) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z17 = z8 | z9;
            if (($dirty & 14) != 4) {
                z10 = true;
            } else {
                z10 = true;
            }
            invalid$iv3 = z17 | z10;
            Object it$iv7 = $composer2.rememberedValue();
            if (!invalid$iv3) {
                Object value$iv10 = () -> {
                    return CommonControlsCenter$lambda$0$5$0(r0, r1, r2);
                };
                $composer2.updateRememberedValue(value$iv10);
                obj3 = value$iv10;
            } else {
                Object value$iv11 = () -> {
                    return CommonControlsCenter$lambda$0$5$0(r0, r1, r2);
                };
                $composer2.updateRememberedValue(value$iv11);
                obj3 = value$iv11;
            }
            Modifier modifier12 = Modifier.Companion;
            float other$iv10 = Dp.constructor-impl(16.0f);
            IconButtonKt.IconButton((Function0) obj3, SizeKt.size-3ABfNKs(modifier12, Dp.constructor-impl(rewindSize2 + other$iv10 + 0.0f)), false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(-1339138163, true, (v1, v2) -> {
                return CommonControlsCenter$lambda$0$6(r8, v1, v2);
            }, $composer2, 54), $composer2, 1572864, 60);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier13 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return CommonControlsCenter$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
    }

    private static final Unit CommonControlsCenter$lambda$0$0$0(Function1 $onSeekBy, Function1 $onSeekTo, PlaybackState $playbackState) {
        if ($onSeekBy != null) {
            $onSeekBy.invoke(-10000L);
        } else {
            $onSeekTo.invoke(Long.valueOf($playbackState.getPositionMs() - 10000));
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -949805994, startOffset = 21182, endOffset = 21452)
    @Composable
    private static final Unit CommonControlsCenter$lambda$0$1(float $rewindSize, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-949805994, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsCenter.<anonymous>.<anonymous> (CommonPlayerControls.kt:530)");
            }
            IconKt.Icon-ww6aTOc(Replay10Kt.getReplay10(Icons.Rounded.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_rewind_ten(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, $rewindSize), Color.Companion.getWhite-0d7_KjU(), $composer, 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 145145562, startOffset = 21880, endOffset = 22175)
    @Composable
    private static final Unit CommonControlsCenter$lambda$0$2(float $playPauseSize, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(145145562, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsCenter.<anonymous>.<anonymous> (CommonPlayerControls.kt:549)");
            }
            IconKt.Icon-ww6aTOc(ReplayKt.getReplay(Icons.Rounded.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_repeat(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, $playPauseSize), Color.Companion.getWhite-0d7_KjU(), $composer, 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit CommonControlsCenter$lambda$0$3$0(PlaybackState $playbackState, Function0 $onPause, Function0 $onPlay) {
        if ($playbackState.isPlaying()) {
            $onPause.invoke();
        } else {
            $onPlay.invoke();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1414572282, startOffset = 22380, endOffset = 22767)
    @Composable
    private static final Unit CommonControlsCenter$lambda$0$4(PlaybackState $playbackState, float $playPauseSize, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1414572282, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsCenter.<anonymous>.<anonymous> (CommonPlayerControls.kt:561)");
            }
            IconKt.Icon-ww6aTOc($playbackState.isPlaying() ? PauseKt.getPause(Icons.Rounded.INSTANCE) : PlayArrowKt.getPlayArrow(Icons.Rounded.INSTANCE), $playbackState.isPlaying() ? "Pausar" : "Reproducir", SizeKt.size-3ABfNKs(Modifier.Companion, $playPauseSize), Color.Companion.getWhite-0d7_KjU(), $composer, 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit CommonControlsCenter$lambda$0$5$0(Function1 $onSeekBy, Function1 $onSeekTo, PlaybackState $playbackState) {
        if ($onSeekBy != null) {
            $onSeekBy.invoke(10000L);
        } else {
            $onSeekTo.invoke(Long.valueOf($playbackState.getPositionMs() + 10000));
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1339138163, startOffset = 22989, endOffset = 23261)
    @Composable
    private static final Unit CommonControlsCenter$lambda$0$6(float $rewindSize, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1339138163, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsCenter.<anonymous>.<anonymous> (CommonPlayerControls.kt:576)");
            }
            IconKt.Icon-ww6aTOc(Forward10Kt.getForward10(Icons.Rounded.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_forward_ten(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, $rewindSize), Color.Companion.getWhite-0d7_KjU(), $composer, 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:105:0x0202  */
    /* JADX WARN: Code duplicated, block: B:107:0x020b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0215  */
    /* JADX WARN: Code duplicated, block: B:110:0x0221  */
    /* JADX WARN: Code duplicated, block: B:112:0x022d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0233  */
    /* JADX WARN: Code duplicated, block: B:117:0x0241  */
    /* JADX WARN: Code duplicated, block: B:118:0x0248  */
    /* JADX WARN: Code duplicated, block: B:120:0x0250  */
    /* JADX WARN: Code duplicated, block: B:122:0x025e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0263  */
    /* JADX WARN: Code duplicated, block: B:127:0x0270  */
    /* JADX WARN: Code duplicated, block: B:129:0x027e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0283  */
    /* JADX WARN: Code duplicated, block: B:134:0x0290  */
    /* JADX WARN: Code duplicated, block: B:136:0x029e  */
    /* JADX WARN: Code duplicated, block: B:137:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:142:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:144:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:146:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:147:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:151:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:157:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:159:0x0307  */
    /* JADX WARN: Code duplicated, block: B:162:0x0313  */
    /* JADX WARN: Code duplicated, block: B:165:0x031e  */
    /* JADX WARN: Code duplicated, block: B:168:0x0329  */
    /* JADX WARN: Code duplicated, block: B:171:0x0337  */
    /* JADX WARN: Code duplicated, block: B:174:0x0393  */
    /* JADX WARN: Code duplicated, block: B:177:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:178:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:181:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:183:0x0411  */
    /* JADX WARN: Code duplicated, block: B:185:0x041c  */
    /* JADX WARN: Code duplicated, block: B:188:0x0453  */
    /* JADX WARN: Code duplicated, block: B:191:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:194:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:195:0x0506  */
    /* JADX WARN: Code duplicated, block: B:198:0x059b  */
    /* JADX WARN: Code duplicated, block: B:199:0x05db  */
    /* JADX WARN: Code duplicated, block: B:202:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:203:0x0639  */
    /* JADX WARN: Code duplicated, block: B:206:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:207:0x06db  */
    /* JADX WARN: Code duplicated, block: B:210:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:211:0x0721  */
    /* JADX WARN: Code duplicated, block: B:214:0x0746  */
    /* JADX WARN: Code duplicated, block: B:238:0x091c  */
    /* JADX WARN: Code duplicated, block: B:242:0x093c  */
    /* JADX WARN: Code duplicated, block: B:245:0x094e  */
    /* JADX WARN: Code duplicated, block: B:248:0x0982 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1085091342, startOffset = 23460, endOffset = 29721)
    @Composable
    private static final void CommonControlsBottomBar(boolean hasNextEpisode, boolean hasPreviousEpisode, VideoScaleMode videoScaleMode, List<ResolvedServer> list, List<String> list2, String selectedLanguage, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3, Function0<Unit> function4, Function1<? super Float, Unit> function5, float currentSpeed, String anime4KLabel, List<Pair<String, String>> list3, Function1<? super String, Unit> function6, Function1<? super Function0<Unit>, Unit> function7, float controlScale, Modifier modifier, Composer $composer, int $changed, int $changed1, int i) {
        int i2;
        int i3;
        int i4;
        boolean zChangedInstance;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        float iconSize;
        AnimeLanguage animeLanguageFromCode;
        AnimeLanguage lang;
        Object it$iv;
        Object obj;
        MutableState openMenu$delegate;
        State notifyControlMenu$delegate;
        Function0 factory$iv$iv$iv;
        float f;
        long j;
        float f2;
        Function1<? super Float, Unit> function8;
        boolean z2;
        Object objRememberedValue;
        Object obj2;
        Object obj3;
        Object obj4;
        Unit unit;
        boolean invalid$iv;
        Object obj5;
        int i10;
        int i11;
        Composer $composer2 = $composer.startRestartGroup(1085091342);
        int $dirty = $changed;
        int $dirty1 = $changed1;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(hasNextEpisode) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(hasPreviousEpisode) ? 32 : 16;
        }
        if (($changed & 3072) == 0) {
            $dirty |= ($changed & 4096) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= ($changed & 32768) == 0 ? $composer2.changed(list2) : $composer2.changedInstance(list2) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(selectedLanguage) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 8388608 : 4194304;
        }
        if (($changed & 100663296) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 67108864 : 33554432;
        }
        if (($changed & 805306368) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 536870912 : 268435456;
        }
        if (($changed1 & 6) == 0) {
            $dirty1 |= $composer2.changedInstance(function4) ? 4 : 2;
        }
        if (($changed1 & 48) == 0) {
            $dirty1 |= $composer2.changedInstance(function5) ? 32 : 16;
        }
        if (($changed1 & 384) == 0) {
            $dirty1 |= $composer2.changed(currentSpeed) ? 256 : 128;
        }
        if ((i & 8192) == 0) {
            if (($changed1 & 3072) == 0) {
                i2 = $dirty1;
                i3 = $composer2.changed(anime4KLabel) ? 2048 : 1024;
            }
            if ((i & 16384) != 0) {
                if (($changed1 & 24576) == 0) {
                    i4 = $dirty1;
                    if (($changed1 & 32768) == 0) {
                        zChangedInstance = $composer2.changed(list3);
                    } else {
                        zChangedInstance = $composer2.changedInstance(list3);
                    }
                    if (zChangedInstance) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                }
                if ((i & 32768) != 0) {
                    if (($changed1 & 196608) == 0) {
                        i6 = $dirty1;
                        if ($composer2.changedInstance(function6)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                    }
                    if (($changed1 & 1572864) == 0) {
                        int i12 = $dirty1;
                        if ($composer2.changedInstance(function7)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        $dirty1 = i12 | i11;
                    }
                    if (($changed1 & User32.WS_CAPTION) == 0) {
                        int i13 = $dirty1;
                        if ($composer2.changed(controlScale)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        $dirty1 = i13 | i10;
                    }
                    if ((i & User32.WS_THICKFRAME) != 0) {
                        if (($changed1 & 100663296) == 0) {
                            i8 = $dirty1;
                            if ($composer2.changed(modifier)) {
                                i9 = 67108864;
                            } else {
                                i9 = 33554432;
                            }
                        }
                        if (($dirty & 306783251) == 306783250 || ($dirty1 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            $composer2.skipToGroupEnd();
                        } else {
                            if ((i & 8192) != 0) {
                                anime4KLabel = null;
                            }
                            if ((i & 16384) != 0) {
                                list3 = null;
                            }
                            if ((i & 32768) != 0) {
                                function6 = null;
                            }
                            if ((i & User32.WS_THICKFRAME) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1085091342, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar (CommonPlayerControls.kt:613)");
                            }
                            iconSize = Dp.constructor-impl((Dimens.INSTANCE.m1873playerBottomIconSizechRvn1I($composer2, 6) * controlScale) + 0.0f);
                            long arg0$iv = Dimens.INSTANCE.m1869playerBottomLabelSize5XXgJZs($composer2, 6);
                            TextUnitKt.checkArithmetic--R2X_6o(arg0$iv);
                            long labelSize = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv), TextUnit.getValue-impl(arg0$iv) * controlScale);
                            AnimeLanguage.Companion companion = AnimeLanguage.INSTANCE;
                            animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                            if (animeLanguageFromCode == null) {
                                animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                            }
                            lang = animeLanguageFromCode;
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                                $composer2.updateRememberedValue(value$iv);
                                obj = value$iv;
                            } else {
                                obj = it$iv;
                            }
                            openMenu$delegate = (MutableState) obj;
                            notifyControlMenu$delegate = SnapshotStateKt.rememberUpdatedState(function7, $composer2, 14 & ($dirty1 >> 18));
                            if (CommonControlsBottomBar$lambda$1(openMenu$delegate) != null) {
                                $composer2.startReplaceGroup(2033405598);
                                unit = Unit.INSTANCE;
                                invalid$iv = $composer2.changed(notifyControlMenu$delegate);
                                Object it$iv2 = $composer2.rememberedValue();
                                if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                                    Object value$iv2 = (v2) -> {
                                        return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                                    };
                                    unit = unit;
                                    $composer2.updateRememberedValue(value$iv2);
                                    obj5 = value$iv2;
                                } else {
                                    obj5 = it$iv2;
                                }
                                EffectsKt.DisposableEffect(unit, (Function1) obj5, $composer2, 6);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(2033549748);
                                $composer2.endReplaceGroup();
                            }
                            Modifier modifier$iv = modifier;
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceEvenly();
                            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                            int $changed$iv = 432 | (14 & ($dirty1 >> 24));
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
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
                            RowScope rowScope = RowScopeInstance.INSTANCE;
                            IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1065404492, true, (v1, v2) -> {
                                return CommonControlsBottomBar$lambda$5$0(r8, v1, v2);
                            }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 24)), 62);
                            if (list.size() > 1) {
                                $composer2.startReplaceGroup(427161048);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(426812205);
                                IconButtonKt.IconButton(function3, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(310589073, true, (v1, v2) -> {
                                    return CommonControlsBottomBar$lambda$5$1(r8, v1, v2);
                                }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 27)), 62);
                                $composer2.endReplaceGroup();
                            }
                            if (list2.size() > 1) {
                                $composer2.startReplaceGroup(427766168);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(427269331);
                                ButtonKt.TextButton(function4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1856394043, true, (v2, v3, v4) -> {
                                    return CommonControlsBottomBar$lambda$5$2(r11, r12, v2, v3, v4);
                                }, $composer2, 54), $composer2, 805306368 | (14 & $dirty1), 510);
                                $composer2.endReplaceGroup();
                            }
                            ButtonKt.TextButton(function0, (Modifier) null, hasPreviousEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-808528691, true, (v3, v4, v5) -> {
                                return CommonControlsBottomBar$lambda$5$3(r11, r12, r13, v3, v4, v5);
                            }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 18)) | (896 & ($dirty << 3)), 506);
                            ButtonKt.TextButton(function1, (Modifier) null, hasNextEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(669056886, true, (v3, v4, v5) -> {
                                return CommonControlsBottomBar$lambda$5$4(r11, r12, r13, v3, v4, v5);
                            }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 21)) | (896 & ($dirty << 6)), 506);
                            f = iconSize;
                            j = labelSize;
                            f2 = currentSpeed;
                            function8 = function5;
                            if (CommonControlsBottomBar$lambda$1(openMenu$delegate) == ControlMenu.SPEED) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv3 = (v1) -> {
                                    return CommonControlsBottomBar$lambda$5$5$0(r0, v1);
                                };
                                f = f;
                                j = j;
                                f2 = f2;
                                function8 = function8;
                                z2 = z2;
                                $composer2.updateRememberedValue(value$iv3);
                                obj2 = value$iv3;
                            } else {
                                obj2 = objRememberedValue;
                            }
                            m1475CommonSpeedSelectorBxJXsLU(f, j, f2, function8, z2, (Function1) obj2, $composer2, 196608 | (896 & $dirty1) | (7168 & ($dirty1 << 6)));
                            if (anime4KLabel != null || list3 == null || function6 == null) {
                                $composer2.startReplaceGroup(431101272);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(429747223);
                                Modifier modifier$iv2 = Modifier.Companion;
                                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                                Object it$iv3 = $composer2.rememberedValue();
                                if (it$iv3 == Composer.Companion.getEmpty()) {
                                    Object value$iv4 = () -> {
                                        return CommonControlsBottomBar$lambda$5$6$0$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv4);
                                    obj3 = value$iv4;
                                } else {
                                    obj3 = it$iv3;
                                }
                                String str = anime4KLabel;
                                ButtonKt.TextButton((Function0) obj3, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1753696084, true, (v2, v3, v4) -> {
                                    return CommonControlsBottomBar$lambda$5$6$1(r11, r12, v2, v3, v4);
                                }, $composer2, 54), $composer2, 805306374, 510);
                                boolean z3 = CommonControlsBottomBar$lambda$1(openMenu$delegate) == ControlMenu.ANIME_4K;
                                Object it$iv4 = $composer2.rememberedValue();
                                if (it$iv4 == Composer.Companion.getEmpty()) {
                                    boolean z4 = z3;
                                    Object value$iv5 = () -> {
                                        return CommonControlsBottomBar$lambda$5$6$2$0(r0);
                                    };
                                    z3 = z4;
                                    $composer2.updateRememberedValue(value$iv5);
                                    obj4 = value$iv5;
                                } else {
                                    obj4 = it$iv4;
                                }
                                List<Pair<String, String>> list4 = list3;
                                Function1<? super String, Unit> function9 = function6;
                                String str2 = anime4KLabel;
                                SkikoMenu_skikoKt.DropdownMenu-IlH_yew(z3, (Function0) obj4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-3011604, true, (v4, v5, v6) -> {
                                    return CommonControlsBottomBar$lambda$5$6$3(r13, r14, r15, r16, v4, v5, v6);
                                }, $composer2, 54), $composer2, 48, 48, 2044);
                                $composer2.endNode();
                                $composer2.endReplaceGroup();
                            }
                            $composer2.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            String str3 = anime4KLabel;
                            List<Pair<String, String>> list5 = list3;
                            Function1<? super String, Unit> function10 = function6;
                            Modifier modifier2 = modifier;
                            scopeUpdateScopeEndRestartGroup.updateScope((v22, v23) -> {
                                return CommonControlsBottomBar$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, v22, v23);
                            });
                        }
                    }
                    i8 = $dirty1;
                    i9 = 100663296;
                    $dirty1 = i8 | i9;
                    if (($dirty & 306783251) == 306783250) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        if ((i & 8192) != 0) {
                            anime4KLabel = null;
                        }
                        if ((i & 16384) != 0) {
                            list3 = null;
                        }
                        if ((i & 32768) != 0) {
                            function6 = null;
                        }
                        if ((i & User32.WS_THICKFRAME) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1085091342, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar (CommonPlayerControls.kt:613)");
                        }
                        iconSize = Dp.constructor-impl((Dimens.INSTANCE.m1873playerBottomIconSizechRvn1I($composer2, 6) * controlScale) + 0.0f);
                        long arg0$iv2 = Dimens.INSTANCE.m1869playerBottomLabelSize5XXgJZs($composer2, 6);
                        TextUnitKt.checkArithmetic--R2X_6o(arg0$iv2);
                        long labelSize2 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv2), TextUnit.getValue-impl(arg0$iv2) * controlScale);
                        AnimeLanguage.Companion companion2 = AnimeLanguage.INSTANCE;
                        animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                        if (animeLanguageFromCode == null) {
                            animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                        }
                        lang = animeLanguageFromCode;
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv6 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv6);
                            obj = value$iv6;
                        } else {
                            obj = it$iv;
                        }
                        openMenu$delegate = (MutableState) obj;
                        notifyControlMenu$delegate = SnapshotStateKt.rememberUpdatedState(function7, $composer2, 14 & ($dirty1 >> 18));
                        if (CommonControlsBottomBar$lambda$1(openMenu$delegate) != null) {
                            $composer2.startReplaceGroup(2033405598);
                            unit = Unit.INSTANCE;
                            invalid$iv = $composer2.changed(notifyControlMenu$delegate);
                            Object it$iv5 = $composer2.rememberedValue();
                            if (!invalid$iv) {
                                Object value$iv7 = (v2) -> {
                                    return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                                };
                                unit = unit;
                                $composer2.updateRememberedValue(value$iv7);
                                obj5 = value$iv7;
                            } else {
                                Object value$iv8 = (v2) -> {
                                    return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                                };
                                unit = unit;
                                $composer2.updateRememberedValue(value$iv8);
                                obj5 = value$iv8;
                            }
                            EffectsKt.DisposableEffect(unit, (Function1) obj5, $composer2, 6);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(2033549748);
                            $composer2.endReplaceGroup();
                        }
                        Modifier modifier$iv3 = modifier;
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getSpaceEvenly();
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                        int $changed$iv2 = 432 | (14 & ($dirty1 >> 24));
                        MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, (14 & ($changed$iv2 >> 3)) | (112 & ($changed$iv2 >> 3)));
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope2 = RowScopeInstance.INSTANCE;
                        IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1065404492, true, (v1, v2) -> {
                            return CommonControlsBottomBar$lambda$5$0(r8, v1, v2);
                        }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 24)), 62);
                        if (list.size() > 1) {
                            $composer2.startReplaceGroup(427161048);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(426812205);
                            IconButtonKt.IconButton(function3, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(310589073, true, (v1, v2) -> {
                                return CommonControlsBottomBar$lambda$5$1(r8, v1, v2);
                            }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 27)), 62);
                            $composer2.endReplaceGroup();
                        }
                        if (list2.size() > 1) {
                            $composer2.startReplaceGroup(427766168);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(427269331);
                            ButtonKt.TextButton(function4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1856394043, true, (v2, v3, v4) -> {
                                return CommonControlsBottomBar$lambda$5$2(r11, r12, v2, v3, v4);
                            }, $composer2, 54), $composer2, 805306368 | (14 & $dirty1), 510);
                            $composer2.endReplaceGroup();
                        }
                        ButtonKt.TextButton(function0, (Modifier) null, hasPreviousEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-808528691, true, (v3, v4, v5) -> {
                            return CommonControlsBottomBar$lambda$5$3(r11, r12, r13, v3, v4, v5);
                        }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 18)) | (896 & ($dirty << 3)), 506);
                        ButtonKt.TextButton(function1, (Modifier) null, hasNextEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(669056886, true, (v3, v4, v5) -> {
                            return CommonControlsBottomBar$lambda$5$4(r11, r12, r13, v3, v4, v5);
                        }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 21)) | (896 & ($dirty << 6)), 506);
                        f = iconSize;
                        j = labelSize2;
                        f2 = currentSpeed;
                        function8 = function5;
                        if (CommonControlsBottomBar$lambda$1(openMenu$delegate) == ControlMenu.SPEED) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv9 = (v1) -> {
                                return CommonControlsBottomBar$lambda$5$5$0(r0, v1);
                            };
                            f = f;
                            j = j;
                            f2 = f2;
                            function8 = function8;
                            z2 = z2;
                            $composer2.updateRememberedValue(value$iv9);
                            obj2 = value$iv9;
                        } else {
                            obj2 = objRememberedValue;
                        }
                        m1475CommonSpeedSelectorBxJXsLU(f, j, f2, function8, z2, (Function1) obj2, $composer2, 196608 | (896 & $dirty1) | (7168 & ($dirty1 << 6)));
                        if (anime4KLabel != null) {
                            $composer2.startReplaceGroup(431101272);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(431101272);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        String str4 = anime4KLabel;
                        List<Pair<String, String>> list6 = list3;
                        Function1<? super String, Unit> function11 = function6;
                        Modifier modifier3 = modifier;
                        scopeUpdateScopeEndRestartGroup.updateScope((v22, v23) -> {
                            return CommonControlsBottomBar$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, v22, v23);
                        });
                    }
                }
                i6 = $dirty1;
                i7 = 196608;
                $dirty1 = i6 | i7;
                if (($changed1 & 1572864) == 0) {
                    int i14 = $dirty1;
                    if ($composer2.changedInstance(function7)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    $dirty1 = i14 | i11;
                }
                if (($changed1 & User32.WS_CAPTION) == 0) {
                    int i15 = $dirty1;
                    if ($composer2.changed(controlScale)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    $dirty1 = i15 | i10;
                }
                if ((i & User32.WS_THICKFRAME) != 0) {
                    if (($changed1 & 100663296) == 0) {
                        i8 = $dirty1;
                        if ($composer2.changed(modifier)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                    }
                    if (($dirty & 306783251) == 306783250) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        if ((i & 8192) != 0) {
                            anime4KLabel = null;
                        }
                        if ((i & 16384) != 0) {
                            list3 = null;
                        }
                        if ((i & 32768) != 0) {
                            function6 = null;
                        }
                        if ((i & User32.WS_THICKFRAME) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1085091342, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar (CommonPlayerControls.kt:613)");
                        }
                        iconSize = Dp.constructor-impl((Dimens.INSTANCE.m1873playerBottomIconSizechRvn1I($composer2, 6) * controlScale) + 0.0f);
                        long arg0$iv3 = Dimens.INSTANCE.m1869playerBottomLabelSize5XXgJZs($composer2, 6);
                        TextUnitKt.checkArithmetic--R2X_6o(arg0$iv3);
                        long labelSize3 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv3), TextUnit.getValue-impl(arg0$iv3) * controlScale);
                        AnimeLanguage.Companion companion3 = AnimeLanguage.INSTANCE;
                        animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                        if (animeLanguageFromCode == null) {
                            animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                        }
                        lang = animeLanguageFromCode;
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv10 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv10);
                            obj = value$iv10;
                        } else {
                            obj = it$iv;
                        }
                        openMenu$delegate = (MutableState) obj;
                        notifyControlMenu$delegate = SnapshotStateKt.rememberUpdatedState(function7, $composer2, 14 & ($dirty1 >> 18));
                        if (CommonControlsBottomBar$lambda$1(openMenu$delegate) != null) {
                            $composer2.startReplaceGroup(2033405598);
                            unit = Unit.INSTANCE;
                            invalid$iv = $composer2.changed(notifyControlMenu$delegate);
                            Object it$iv6 = $composer2.rememberedValue();
                            if (!invalid$iv) {
                                Object value$iv11 = (v2) -> {
                                    return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                                };
                                unit = unit;
                                $composer2.updateRememberedValue(value$iv11);
                                obj5 = value$iv11;
                            } else {
                                Object value$iv12 = (v2) -> {
                                    return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                                };
                                unit = unit;
                                $composer2.updateRememberedValue(value$iv12);
                                obj5 = value$iv12;
                            }
                            EffectsKt.DisposableEffect(unit, (Function1) obj5, $composer2, 6);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(2033549748);
                            $composer2.endReplaceGroup();
                        }
                        Modifier modifier$iv4 = modifier;
                        Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getSpaceEvenly();
                        Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                        int $changed$iv3 = 432 | (14 & ($dirty1 >> 24));
                        MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, (14 & ($changed$iv3 >> 3)) | (112 & ($changed$iv3 >> 3)));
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
                        RowScope rowScope3 = RowScopeInstance.INSTANCE;
                        IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1065404492, true, (v1, v2) -> {
                            return CommonControlsBottomBar$lambda$5$0(r8, v1, v2);
                        }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 24)), 62);
                        if (list.size() > 1) {
                            $composer2.startReplaceGroup(427161048);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(426812205);
                            IconButtonKt.IconButton(function3, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(310589073, true, (v1, v2) -> {
                                return CommonControlsBottomBar$lambda$5$1(r8, v1, v2);
                            }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 27)), 62);
                            $composer2.endReplaceGroup();
                        }
                        if (list2.size() > 1) {
                            $composer2.startReplaceGroup(427766168);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(427269331);
                            ButtonKt.TextButton(function4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1856394043, true, (v2, v3, v4) -> {
                                return CommonControlsBottomBar$lambda$5$2(r11, r12, v2, v3, v4);
                            }, $composer2, 54), $composer2, 805306368 | (14 & $dirty1), 510);
                            $composer2.endReplaceGroup();
                        }
                        ButtonKt.TextButton(function0, (Modifier) null, hasPreviousEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-808528691, true, (v3, v4, v5) -> {
                            return CommonControlsBottomBar$lambda$5$3(r11, r12, r13, v3, v4, v5);
                        }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 18)) | (896 & ($dirty << 3)), 506);
                        ButtonKt.TextButton(function1, (Modifier) null, hasNextEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(669056886, true, (v3, v4, v5) -> {
                            return CommonControlsBottomBar$lambda$5$4(r11, r12, r13, v3, v4, v5);
                        }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 21)) | (896 & ($dirty << 6)), 506);
                        f = iconSize;
                        j = labelSize3;
                        f2 = currentSpeed;
                        function8 = function5;
                        if (CommonControlsBottomBar$lambda$1(openMenu$delegate) == ControlMenu.SPEED) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv13 = (v1) -> {
                                return CommonControlsBottomBar$lambda$5$5$0(r0, v1);
                            };
                            f = f;
                            j = j;
                            f2 = f2;
                            function8 = function8;
                            z2 = z2;
                            $composer2.updateRememberedValue(value$iv13);
                            obj2 = value$iv13;
                        } else {
                            obj2 = objRememberedValue;
                        }
                        m1475CommonSpeedSelectorBxJXsLU(f, j, f2, function8, z2, (Function1) obj2, $composer2, 196608 | (896 & $dirty1) | (7168 & ($dirty1 << 6)));
                        if (anime4KLabel != null) {
                            $composer2.startReplaceGroup(431101272);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(431101272);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        String str5 = anime4KLabel;
                        List<Pair<String, String>> list7 = list3;
                        Function1<? super String, Unit> function12 = function6;
                        Modifier modifier4 = modifier;
                        scopeUpdateScopeEndRestartGroup.updateScope((v22, v23) -> {
                            return CommonControlsBottomBar$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, v22, v23);
                        });
                    }
                }
                i8 = $dirty1;
                i9 = 100663296;
                $dirty1 = i8 | i9;
                if (($dirty & 306783251) == 306783250) {
                    z = true;
                } else {
                    z = true;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 8192) != 0) {
                        anime4KLabel = null;
                    }
                    if ((i & 16384) != 0) {
                        list3 = null;
                    }
                    if ((i & 32768) != 0) {
                        function6 = null;
                    }
                    if ((i & User32.WS_THICKFRAME) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1085091342, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar (CommonPlayerControls.kt:613)");
                    }
                    iconSize = Dp.constructor-impl((Dimens.INSTANCE.m1873playerBottomIconSizechRvn1I($composer2, 6) * controlScale) + 0.0f);
                    long arg0$iv4 = Dimens.INSTANCE.m1869playerBottomLabelSize5XXgJZs($composer2, 6);
                    TextUnitKt.checkArithmetic--R2X_6o(arg0$iv4);
                    long labelSize4 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv4), TextUnit.getValue-impl(arg0$iv4) * controlScale);
                    AnimeLanguage.Companion companion4 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                    if (animeLanguageFromCode == null) {
                        animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                    }
                    lang = animeLanguageFromCode;
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv14 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv14);
                        obj = value$iv14;
                    } else {
                        obj = it$iv;
                    }
                    openMenu$delegate = (MutableState) obj;
                    notifyControlMenu$delegate = SnapshotStateKt.rememberUpdatedState(function7, $composer2, 14 & ($dirty1 >> 18));
                    if (CommonControlsBottomBar$lambda$1(openMenu$delegate) != null) {
                        $composer2.startReplaceGroup(2033405598);
                        unit = Unit.INSTANCE;
                        invalid$iv = $composer2.changed(notifyControlMenu$delegate);
                        Object it$iv7 = $composer2.rememberedValue();
                        if (!invalid$iv) {
                            Object value$iv15 = (v2) -> {
                                return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv15);
                            obj5 = value$iv15;
                        } else {
                            Object value$iv16 = (v2) -> {
                                return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv16);
                            obj5 = value$iv16;
                        }
                        EffectsKt.DisposableEffect(unit, (Function1) obj5, $composer2, 6);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(2033549748);
                        $composer2.endReplaceGroup();
                    }
                    Modifier modifier$iv5 = modifier;
                    Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getSpaceEvenly();
                    Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
                    int $changed$iv4 = 432 | (14 & ($dirty1 >> 24));
                    MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, (14 & ($changed$iv4 >> 3)) | (112 & ($changed$iv4 >> 3)));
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
                    RowScope rowScope4 = RowScopeInstance.INSTANCE;
                    IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1065404492, true, (v1, v2) -> {
                        return CommonControlsBottomBar$lambda$5$0(r8, v1, v2);
                    }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 24)), 62);
                    if (list.size() > 1) {
                        $composer2.startReplaceGroup(427161048);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(426812205);
                        IconButtonKt.IconButton(function3, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(310589073, true, (v1, v2) -> {
                            return CommonControlsBottomBar$lambda$5$1(r8, v1, v2);
                        }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 27)), 62);
                        $composer2.endReplaceGroup();
                    }
                    if (list2.size() > 1) {
                        $composer2.startReplaceGroup(427766168);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(427269331);
                        ButtonKt.TextButton(function4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1856394043, true, (v2, v3, v4) -> {
                            return CommonControlsBottomBar$lambda$5$2(r11, r12, v2, v3, v4);
                        }, $composer2, 54), $composer2, 805306368 | (14 & $dirty1), 510);
                        $composer2.endReplaceGroup();
                    }
                    ButtonKt.TextButton(function0, (Modifier) null, hasPreviousEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-808528691, true, (v3, v4, v5) -> {
                        return CommonControlsBottomBar$lambda$5$3(r11, r12, r13, v3, v4, v5);
                    }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 18)) | (896 & ($dirty << 3)), 506);
                    ButtonKt.TextButton(function1, (Modifier) null, hasNextEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(669056886, true, (v3, v4, v5) -> {
                        return CommonControlsBottomBar$lambda$5$4(r11, r12, r13, v3, v4, v5);
                    }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 21)) | (896 & ($dirty << 6)), 506);
                    f = iconSize;
                    j = labelSize4;
                    f2 = currentSpeed;
                    function8 = function5;
                    if (CommonControlsBottomBar$lambda$1(openMenu$delegate) == ControlMenu.SPEED) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv17 = (v1) -> {
                            return CommonControlsBottomBar$lambda$5$5$0(r0, v1);
                        };
                        f = f;
                        j = j;
                        f2 = f2;
                        function8 = function8;
                        z2 = z2;
                        $composer2.updateRememberedValue(value$iv17);
                        obj2 = value$iv17;
                    } else {
                        obj2 = objRememberedValue;
                    }
                    m1475CommonSpeedSelectorBxJXsLU(f, j, f2, function8, z2, (Function1) obj2, $composer2, 196608 | (896 & $dirty1) | (7168 & ($dirty1 << 6)));
                    if (anime4KLabel != null) {
                        $composer2.startReplaceGroup(431101272);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(431101272);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str6 = anime4KLabel;
                    List<Pair<String, String>> list8 = list3;
                    Function1<? super String, Unit> function13 = function6;
                    Modifier modifier5 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v22, v23) -> {
                        return CommonControlsBottomBar$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, v22, v23);
                    });
                }
            }
            i4 = $dirty1;
            i5 = 24576;
            $dirty1 = i4 | i5;
            if ((i & 32768) != 0) {
                if (($changed1 & 196608) == 0) {
                    i6 = $dirty1;
                    if ($composer2.changedInstance(function6)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                }
                if (($changed1 & 1572864) == 0) {
                    int i16 = $dirty1;
                    if ($composer2.changedInstance(function7)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    $dirty1 = i16 | i11;
                }
                if (($changed1 & User32.WS_CAPTION) == 0) {
                    int i17 = $dirty1;
                    if ($composer2.changed(controlScale)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    $dirty1 = i17 | i10;
                }
                if ((i & User32.WS_THICKFRAME) != 0) {
                    if (($changed1 & 100663296) == 0) {
                        i8 = $dirty1;
                        if ($composer2.changed(modifier)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                    }
                    if (($dirty & 306783251) == 306783250) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        if ((i & 8192) != 0) {
                            anime4KLabel = null;
                        }
                        if ((i & 16384) != 0) {
                            list3 = null;
                        }
                        if ((i & 32768) != 0) {
                            function6 = null;
                        }
                        if ((i & User32.WS_THICKFRAME) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1085091342, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar (CommonPlayerControls.kt:613)");
                        }
                        iconSize = Dp.constructor-impl((Dimens.INSTANCE.m1873playerBottomIconSizechRvn1I($composer2, 6) * controlScale) + 0.0f);
                        long arg0$iv5 = Dimens.INSTANCE.m1869playerBottomLabelSize5XXgJZs($composer2, 6);
                        TextUnitKt.checkArithmetic--R2X_6o(arg0$iv5);
                        long labelSize5 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv5), TextUnit.getValue-impl(arg0$iv5) * controlScale);
                        AnimeLanguage.Companion companion5 = AnimeLanguage.INSTANCE;
                        animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                        if (animeLanguageFromCode == null) {
                            animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                        }
                        lang = animeLanguageFromCode;
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv18 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv18);
                            obj = value$iv18;
                        } else {
                            obj = it$iv;
                        }
                        openMenu$delegate = (MutableState) obj;
                        notifyControlMenu$delegate = SnapshotStateKt.rememberUpdatedState(function7, $composer2, 14 & ($dirty1 >> 18));
                        if (CommonControlsBottomBar$lambda$1(openMenu$delegate) != null) {
                            $composer2.startReplaceGroup(2033405598);
                            unit = Unit.INSTANCE;
                            invalid$iv = $composer2.changed(notifyControlMenu$delegate);
                            Object it$iv8 = $composer2.rememberedValue();
                            if (!invalid$iv) {
                                Object value$iv19 = (v2) -> {
                                    return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                                };
                                unit = unit;
                                $composer2.updateRememberedValue(value$iv19);
                                obj5 = value$iv19;
                            } else {
                                Object value$iv110 = (v2) -> {
                                    return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                                };
                                unit = unit;
                                $composer2.updateRememberedValue(value$iv110);
                                obj5 = value$iv110;
                            }
                            EffectsKt.DisposableEffect(unit, (Function1) obj5, $composer2, 6);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(2033549748);
                            $composer2.endReplaceGroup();
                        }
                        Modifier modifier$iv6 = modifier;
                        Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getSpaceEvenly();
                        Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
                        int $changed$iv5 = 432 | (14 & ($dirty1 >> 24));
                        MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer2, (14 & ($changed$iv5 >> 3)) | (112 & ($changed$iv5 >> 3)));
                        int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope5 = RowScopeInstance.INSTANCE;
                        IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1065404492, true, (v1, v2) -> {
                            return CommonControlsBottomBar$lambda$5$0(r8, v1, v2);
                        }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 24)), 62);
                        if (list.size() > 1) {
                            $composer2.startReplaceGroup(427161048);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(426812205);
                            IconButtonKt.IconButton(function3, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(310589073, true, (v1, v2) -> {
                                return CommonControlsBottomBar$lambda$5$1(r8, v1, v2);
                            }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 27)), 62);
                            $composer2.endReplaceGroup();
                        }
                        if (list2.size() > 1) {
                            $composer2.startReplaceGroup(427766168);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(427269331);
                            ButtonKt.TextButton(function4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1856394043, true, (v2, v3, v4) -> {
                                return CommonControlsBottomBar$lambda$5$2(r11, r12, v2, v3, v4);
                            }, $composer2, 54), $composer2, 805306368 | (14 & $dirty1), 510);
                            $composer2.endReplaceGroup();
                        }
                        ButtonKt.TextButton(function0, (Modifier) null, hasPreviousEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-808528691, true, (v3, v4, v5) -> {
                            return CommonControlsBottomBar$lambda$5$3(r11, r12, r13, v3, v4, v5);
                        }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 18)) | (896 & ($dirty << 3)), 506);
                        ButtonKt.TextButton(function1, (Modifier) null, hasNextEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(669056886, true, (v3, v4, v5) -> {
                            return CommonControlsBottomBar$lambda$5$4(r11, r12, r13, v3, v4, v5);
                        }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 21)) | (896 & ($dirty << 6)), 506);
                        f = iconSize;
                        j = labelSize5;
                        f2 = currentSpeed;
                        function8 = function5;
                        if (CommonControlsBottomBar$lambda$1(openMenu$delegate) == ControlMenu.SPEED) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv111 = (v1) -> {
                                return CommonControlsBottomBar$lambda$5$5$0(r0, v1);
                            };
                            f = f;
                            j = j;
                            f2 = f2;
                            function8 = function8;
                            z2 = z2;
                            $composer2.updateRememberedValue(value$iv111);
                            obj2 = value$iv111;
                        } else {
                            obj2 = objRememberedValue;
                        }
                        m1475CommonSpeedSelectorBxJXsLU(f, j, f2, function8, z2, (Function1) obj2, $composer2, 196608 | (896 & $dirty1) | (7168 & ($dirty1 << 6)));
                        if (anime4KLabel != null) {
                            $composer2.startReplaceGroup(431101272);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(431101272);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        String str7 = anime4KLabel;
                        List<Pair<String, String>> list9 = list3;
                        Function1<? super String, Unit> function14 = function6;
                        Modifier modifier6 = modifier;
                        scopeUpdateScopeEndRestartGroup.updateScope((v22, v23) -> {
                            return CommonControlsBottomBar$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, v22, v23);
                        });
                    }
                }
                i8 = $dirty1;
                i9 = 100663296;
                $dirty1 = i8 | i9;
                if (($dirty & 306783251) == 306783250) {
                    z = true;
                } else {
                    z = true;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 8192) != 0) {
                        anime4KLabel = null;
                    }
                    if ((i & 16384) != 0) {
                        list3 = null;
                    }
                    if ((i & 32768) != 0) {
                        function6 = null;
                    }
                    if ((i & User32.WS_THICKFRAME) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1085091342, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar (CommonPlayerControls.kt:613)");
                    }
                    iconSize = Dp.constructor-impl((Dimens.INSTANCE.m1873playerBottomIconSizechRvn1I($composer2, 6) * controlScale) + 0.0f);
                    long arg0$iv6 = Dimens.INSTANCE.m1869playerBottomLabelSize5XXgJZs($composer2, 6);
                    TextUnitKt.checkArithmetic--R2X_6o(arg0$iv6);
                    long labelSize6 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv6), TextUnit.getValue-impl(arg0$iv6) * controlScale);
                    AnimeLanguage.Companion companion6 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                    if (animeLanguageFromCode == null) {
                        animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                    }
                    lang = animeLanguageFromCode;
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv112 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv112);
                        obj = value$iv112;
                    } else {
                        obj = it$iv;
                    }
                    openMenu$delegate = (MutableState) obj;
                    notifyControlMenu$delegate = SnapshotStateKt.rememberUpdatedState(function7, $composer2, 14 & ($dirty1 >> 18));
                    if (CommonControlsBottomBar$lambda$1(openMenu$delegate) != null) {
                        $composer2.startReplaceGroup(2033405598);
                        unit = Unit.INSTANCE;
                        invalid$iv = $composer2.changed(notifyControlMenu$delegate);
                        Object it$iv9 = $composer2.rememberedValue();
                        if (!invalid$iv) {
                            Object value$iv113 = (v2) -> {
                                return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv113);
                            obj5 = value$iv113;
                        } else {
                            Object value$iv114 = (v2) -> {
                                return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv114);
                            obj5 = value$iv114;
                        }
                        EffectsKt.DisposableEffect(unit, (Function1) obj5, $composer2, 6);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(2033549748);
                        $composer2.endReplaceGroup();
                    }
                    Modifier modifier$iv7 = modifier;
                    Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getSpaceEvenly();
                    Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getCenterVertically();
                    int $changed$iv6 = 432 | (14 & ($dirty1 >> 24));
                    MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer2, (14 & ($changed$iv6 >> 3)) | (112 & ($changed$iv6 >> 3)));
                    int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope6 = RowScopeInstance.INSTANCE;
                    IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1065404492, true, (v1, v2) -> {
                        return CommonControlsBottomBar$lambda$5$0(r8, v1, v2);
                    }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 24)), 62);
                    if (list.size() > 1) {
                        $composer2.startReplaceGroup(427161048);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(426812205);
                        IconButtonKt.IconButton(function3, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(310589073, true, (v1, v2) -> {
                            return CommonControlsBottomBar$lambda$5$1(r8, v1, v2);
                        }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 27)), 62);
                        $composer2.endReplaceGroup();
                    }
                    if (list2.size() > 1) {
                        $composer2.startReplaceGroup(427766168);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(427269331);
                        ButtonKt.TextButton(function4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1856394043, true, (v2, v3, v4) -> {
                            return CommonControlsBottomBar$lambda$5$2(r11, r12, v2, v3, v4);
                        }, $composer2, 54), $composer2, 805306368 | (14 & $dirty1), 510);
                        $composer2.endReplaceGroup();
                    }
                    ButtonKt.TextButton(function0, (Modifier) null, hasPreviousEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-808528691, true, (v3, v4, v5) -> {
                        return CommonControlsBottomBar$lambda$5$3(r11, r12, r13, v3, v4, v5);
                    }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 18)) | (896 & ($dirty << 3)), 506);
                    ButtonKt.TextButton(function1, (Modifier) null, hasNextEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(669056886, true, (v3, v4, v5) -> {
                        return CommonControlsBottomBar$lambda$5$4(r11, r12, r13, v3, v4, v5);
                    }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 21)) | (896 & ($dirty << 6)), 506);
                    f = iconSize;
                    j = labelSize6;
                    f2 = currentSpeed;
                    function8 = function5;
                    if (CommonControlsBottomBar$lambda$1(openMenu$delegate) == ControlMenu.SPEED) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv115 = (v1) -> {
                            return CommonControlsBottomBar$lambda$5$5$0(r0, v1);
                        };
                        f = f;
                        j = j;
                        f2 = f2;
                        function8 = function8;
                        z2 = z2;
                        $composer2.updateRememberedValue(value$iv115);
                        obj2 = value$iv115;
                    } else {
                        obj2 = objRememberedValue;
                    }
                    m1475CommonSpeedSelectorBxJXsLU(f, j, f2, function8, z2, (Function1) obj2, $composer2, 196608 | (896 & $dirty1) | (7168 & ($dirty1 << 6)));
                    if (anime4KLabel != null) {
                        $composer2.startReplaceGroup(431101272);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(431101272);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str8 = anime4KLabel;
                    List<Pair<String, String>> list10 = list3;
                    Function1<? super String, Unit> function15 = function6;
                    Modifier modifier7 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v22, v23) -> {
                        return CommonControlsBottomBar$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, v22, v23);
                    });
                }
            }
            i6 = $dirty1;
            i7 = 196608;
            $dirty1 = i6 | i7;
            if (($changed1 & 1572864) == 0) {
                int i18 = $dirty1;
                if ($composer2.changedInstance(function7)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                $dirty1 = i18 | i11;
            }
            if (($changed1 & User32.WS_CAPTION) == 0) {
                int i19 = $dirty1;
                if ($composer2.changed(controlScale)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                $dirty1 = i19 | i10;
            }
            if ((i & User32.WS_THICKFRAME) != 0) {
                if (($changed1 & 100663296) == 0) {
                    i8 = $dirty1;
                    if ($composer2.changed(modifier)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                }
                if (($dirty & 306783251) == 306783250) {
                    z = true;
                } else {
                    z = true;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 8192) != 0) {
                        anime4KLabel = null;
                    }
                    if ((i & 16384) != 0) {
                        list3 = null;
                    }
                    if ((i & 32768) != 0) {
                        function6 = null;
                    }
                    if ((i & User32.WS_THICKFRAME) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1085091342, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar (CommonPlayerControls.kt:613)");
                    }
                    iconSize = Dp.constructor-impl((Dimens.INSTANCE.m1873playerBottomIconSizechRvn1I($composer2, 6) * controlScale) + 0.0f);
                    long arg0$iv7 = Dimens.INSTANCE.m1869playerBottomLabelSize5XXgJZs($composer2, 6);
                    TextUnitKt.checkArithmetic--R2X_6o(arg0$iv7);
                    long labelSize7 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv7), TextUnit.getValue-impl(arg0$iv7) * controlScale);
                    AnimeLanguage.Companion companion7 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                    if (animeLanguageFromCode == null) {
                        animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                    }
                    lang = animeLanguageFromCode;
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv116 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv116);
                        obj = value$iv116;
                    } else {
                        obj = it$iv;
                    }
                    openMenu$delegate = (MutableState) obj;
                    notifyControlMenu$delegate = SnapshotStateKt.rememberUpdatedState(function7, $composer2, 14 & ($dirty1 >> 18));
                    if (CommonControlsBottomBar$lambda$1(openMenu$delegate) != null) {
                        $composer2.startReplaceGroup(2033405598);
                        unit = Unit.INSTANCE;
                        invalid$iv = $composer2.changed(notifyControlMenu$delegate);
                        Object it$iv10 = $composer2.rememberedValue();
                        if (!invalid$iv) {
                            Object value$iv117 = (v2) -> {
                                return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv117);
                            obj5 = value$iv117;
                        } else {
                            Object value$iv118 = (v2) -> {
                                return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv118);
                            obj5 = value$iv118;
                        }
                        EffectsKt.DisposableEffect(unit, (Function1) obj5, $composer2, 6);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(2033549748);
                        $composer2.endReplaceGroup();
                    }
                    Modifier modifier$iv8 = modifier;
                    Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.getSpaceEvenly();
                    Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getCenterVertically();
                    int $changed$iv7 = 432 | (14 & ($dirty1 >> 24));
                    MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv7, $composer2, (14 & ($changed$iv7 >> 3)) | (112 & ($changed$iv7 >> 3)));
                    int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope7 = RowScopeInstance.INSTANCE;
                    IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1065404492, true, (v1, v2) -> {
                        return CommonControlsBottomBar$lambda$5$0(r8, v1, v2);
                    }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 24)), 62);
                    if (list.size() > 1) {
                        $composer2.startReplaceGroup(427161048);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(426812205);
                        IconButtonKt.IconButton(function3, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(310589073, true, (v1, v2) -> {
                            return CommonControlsBottomBar$lambda$5$1(r8, v1, v2);
                        }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 27)), 62);
                        $composer2.endReplaceGroup();
                    }
                    if (list2.size() > 1) {
                        $composer2.startReplaceGroup(427766168);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(427269331);
                        ButtonKt.TextButton(function4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1856394043, true, (v2, v3, v4) -> {
                            return CommonControlsBottomBar$lambda$5$2(r11, r12, v2, v3, v4);
                        }, $composer2, 54), $composer2, 805306368 | (14 & $dirty1), 510);
                        $composer2.endReplaceGroup();
                    }
                    ButtonKt.TextButton(function0, (Modifier) null, hasPreviousEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-808528691, true, (v3, v4, v5) -> {
                        return CommonControlsBottomBar$lambda$5$3(r11, r12, r13, v3, v4, v5);
                    }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 18)) | (896 & ($dirty << 3)), 506);
                    ButtonKt.TextButton(function1, (Modifier) null, hasNextEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(669056886, true, (v3, v4, v5) -> {
                        return CommonControlsBottomBar$lambda$5$4(r11, r12, r13, v3, v4, v5);
                    }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 21)) | (896 & ($dirty << 6)), 506);
                    f = iconSize;
                    j = labelSize7;
                    f2 = currentSpeed;
                    function8 = function5;
                    if (CommonControlsBottomBar$lambda$1(openMenu$delegate) == ControlMenu.SPEED) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv119 = (v1) -> {
                            return CommonControlsBottomBar$lambda$5$5$0(r0, v1);
                        };
                        f = f;
                        j = j;
                        f2 = f2;
                        function8 = function8;
                        z2 = z2;
                        $composer2.updateRememberedValue(value$iv119);
                        obj2 = value$iv119;
                    } else {
                        obj2 = objRememberedValue;
                    }
                    m1475CommonSpeedSelectorBxJXsLU(f, j, f2, function8, z2, (Function1) obj2, $composer2, 196608 | (896 & $dirty1) | (7168 & ($dirty1 << 6)));
                    if (anime4KLabel != null) {
                        $composer2.startReplaceGroup(431101272);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(431101272);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str9 = anime4KLabel;
                    List<Pair<String, String>> list11 = list3;
                    Function1<? super String, Unit> function16 = function6;
                    Modifier modifier8 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v22, v23) -> {
                        return CommonControlsBottomBar$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, v22, v23);
                    });
                }
            }
            i8 = $dirty1;
            i9 = 100663296;
            $dirty1 = i8 | i9;
            if (($dirty & 306783251) == 306783250) {
                z = true;
            } else {
                z = true;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 8192) != 0) {
                    anime4KLabel = null;
                }
                if ((i & 16384) != 0) {
                    list3 = null;
                }
                if ((i & 32768) != 0) {
                    function6 = null;
                }
                if ((i & User32.WS_THICKFRAME) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1085091342, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar (CommonPlayerControls.kt:613)");
                }
                iconSize = Dp.constructor-impl((Dimens.INSTANCE.m1873playerBottomIconSizechRvn1I($composer2, 6) * controlScale) + 0.0f);
                long arg0$iv8 = Dimens.INSTANCE.m1869playerBottomLabelSize5XXgJZs($composer2, 6);
                TextUnitKt.checkArithmetic--R2X_6o(arg0$iv8);
                long labelSize8 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv8), TextUnit.getValue-impl(arg0$iv8) * controlScale);
                AnimeLanguage.Companion companion8 = AnimeLanguage.INSTANCE;
                animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                if (animeLanguageFromCode == null) {
                    animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                }
                lang = animeLanguageFromCode;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv1110 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv1110);
                    obj = value$iv1110;
                } else {
                    obj = it$iv;
                }
                openMenu$delegate = (MutableState) obj;
                notifyControlMenu$delegate = SnapshotStateKt.rememberUpdatedState(function7, $composer2, 14 & ($dirty1 >> 18));
                if (CommonControlsBottomBar$lambda$1(openMenu$delegate) != null) {
                    $composer2.startReplaceGroup(2033405598);
                    unit = Unit.INSTANCE;
                    invalid$iv = $composer2.changed(notifyControlMenu$delegate);
                    Object it$iv11 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv1111 = (v2) -> {
                            return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv1111);
                        obj5 = value$iv1111;
                    } else {
                        Object value$iv1112 = (v2) -> {
                            return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv1112);
                        obj5 = value$iv1112;
                    }
                    EffectsKt.DisposableEffect(unit, (Function1) obj5, $composer2, 6);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(2033549748);
                    $composer2.endReplaceGroup();
                }
                Modifier modifier$iv9 = modifier;
                Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.getSpaceEvenly();
                Alignment.Vertical verticalAlignment$iv8 = Alignment.Companion.getCenterVertically();
                int $changed$iv8 = 432 | (14 & ($dirty1 >> 24));
                MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv8, $composer2, (14 & ($changed$iv8 >> 3)) | (112 & ($changed$iv8 >> 3)));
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
                RowScope rowScope8 = RowScopeInstance.INSTANCE;
                IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1065404492, true, (v1, v2) -> {
                    return CommonControlsBottomBar$lambda$5$0(r8, v1, v2);
                }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 24)), 62);
                if (list.size() > 1) {
                    $composer2.startReplaceGroup(427161048);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(426812205);
                    IconButtonKt.IconButton(function3, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(310589073, true, (v1, v2) -> {
                        return CommonControlsBottomBar$lambda$5$1(r8, v1, v2);
                    }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 27)), 62);
                    $composer2.endReplaceGroup();
                }
                if (list2.size() > 1) {
                    $composer2.startReplaceGroup(427766168);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(427269331);
                    ButtonKt.TextButton(function4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1856394043, true, (v2, v3, v4) -> {
                        return CommonControlsBottomBar$lambda$5$2(r11, r12, v2, v3, v4);
                    }, $composer2, 54), $composer2, 805306368 | (14 & $dirty1), 510);
                    $composer2.endReplaceGroup();
                }
                ButtonKt.TextButton(function0, (Modifier) null, hasPreviousEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-808528691, true, (v3, v4, v5) -> {
                    return CommonControlsBottomBar$lambda$5$3(r11, r12, r13, v3, v4, v5);
                }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 18)) | (896 & ($dirty << 3)), 506);
                ButtonKt.TextButton(function1, (Modifier) null, hasNextEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(669056886, true, (v3, v4, v5) -> {
                    return CommonControlsBottomBar$lambda$5$4(r11, r12, r13, v3, v4, v5);
                }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 21)) | (896 & ($dirty << 6)), 506);
                f = iconSize;
                j = labelSize8;
                f2 = currentSpeed;
                function8 = function5;
                if (CommonControlsBottomBar$lambda$1(openMenu$delegate) == ControlMenu.SPEED) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv1113 = (v1) -> {
                        return CommonControlsBottomBar$lambda$5$5$0(r0, v1);
                    };
                    f = f;
                    j = j;
                    f2 = f2;
                    function8 = function8;
                    z2 = z2;
                    $composer2.updateRememberedValue(value$iv1113);
                    obj2 = value$iv1113;
                } else {
                    obj2 = objRememberedValue;
                }
                m1475CommonSpeedSelectorBxJXsLU(f, j, f2, function8, z2, (Function1) obj2, $composer2, 196608 | (896 & $dirty1) | (7168 & ($dirty1 << 6)));
                if (anime4KLabel != null) {
                    $composer2.startReplaceGroup(431101272);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(431101272);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str10 = anime4KLabel;
                List<Pair<String, String>> list12 = list3;
                Function1<? super String, Unit> function17 = function6;
                Modifier modifier9 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v22, v23) -> {
                    return CommonControlsBottomBar$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, v22, v23);
                });
            }
        }
        i2 = $dirty1;
        i3 = 3072;
        $dirty1 = i2 | i3;
        if ((i & 16384) != 0) {
            if (($changed1 & 24576) == 0) {
                i4 = $dirty1;
                if (($changed1 & 32768) == 0) {
                    zChangedInstance = $composer2.changed(list3);
                } else {
                    zChangedInstance = $composer2.changedInstance(list3);
                }
                if (zChangedInstance) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
            }
            if ((i & 32768) != 0) {
                if (($changed1 & 196608) == 0) {
                    i6 = $dirty1;
                    if ($composer2.changedInstance(function6)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                }
                if (($changed1 & 1572864) == 0) {
                    int i110 = $dirty1;
                    if ($composer2.changedInstance(function7)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    $dirty1 = i110 | i11;
                }
                if (($changed1 & User32.WS_CAPTION) == 0) {
                    int i111 = $dirty1;
                    if ($composer2.changed(controlScale)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    $dirty1 = i111 | i10;
                }
                if ((i & User32.WS_THICKFRAME) != 0) {
                    if (($changed1 & 100663296) == 0) {
                        i8 = $dirty1;
                        if ($composer2.changed(modifier)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                    }
                    if (($dirty & 306783251) == 306783250) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        if ((i & 8192) != 0) {
                            anime4KLabel = null;
                        }
                        if ((i & 16384) != 0) {
                            list3 = null;
                        }
                        if ((i & 32768) != 0) {
                            function6 = null;
                        }
                        if ((i & User32.WS_THICKFRAME) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1085091342, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar (CommonPlayerControls.kt:613)");
                        }
                        iconSize = Dp.constructor-impl((Dimens.INSTANCE.m1873playerBottomIconSizechRvn1I($composer2, 6) * controlScale) + 0.0f);
                        long arg0$iv9 = Dimens.INSTANCE.m1869playerBottomLabelSize5XXgJZs($composer2, 6);
                        TextUnitKt.checkArithmetic--R2X_6o(arg0$iv9);
                        long labelSize9 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv9), TextUnit.getValue-impl(arg0$iv9) * controlScale);
                        AnimeLanguage.Companion companion9 = AnimeLanguage.INSTANCE;
                        animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                        if (animeLanguageFromCode == null) {
                            animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                        }
                        lang = animeLanguageFromCode;
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv1114 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv1114);
                            obj = value$iv1114;
                        } else {
                            obj = it$iv;
                        }
                        openMenu$delegate = (MutableState) obj;
                        notifyControlMenu$delegate = SnapshotStateKt.rememberUpdatedState(function7, $composer2, 14 & ($dirty1 >> 18));
                        if (CommonControlsBottomBar$lambda$1(openMenu$delegate) != null) {
                            $composer2.startReplaceGroup(2033405598);
                            unit = Unit.INSTANCE;
                            invalid$iv = $composer2.changed(notifyControlMenu$delegate);
                            Object it$iv12 = $composer2.rememberedValue();
                            if (!invalid$iv) {
                                Object value$iv1115 = (v2) -> {
                                    return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                                };
                                unit = unit;
                                $composer2.updateRememberedValue(value$iv1115);
                                obj5 = value$iv1115;
                            } else {
                                Object value$iv1116 = (v2) -> {
                                    return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                                };
                                unit = unit;
                                $composer2.updateRememberedValue(value$iv1116);
                                obj5 = value$iv1116;
                            }
                            EffectsKt.DisposableEffect(unit, (Function1) obj5, $composer2, 6);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(2033549748);
                            $composer2.endReplaceGroup();
                        }
                        Modifier modifier$iv10 = modifier;
                        Arrangement.Horizontal horizontalArrangement$iv9 = Arrangement.INSTANCE.getSpaceEvenly();
                        Alignment.Vertical verticalAlignment$iv9 = Alignment.Companion.getCenterVertically();
                        int $changed$iv9 = 432 | (14 & ($dirty1 >> 24));
                        MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontalArrangement$iv9, verticalAlignment$iv9, $composer2, (14 & ($changed$iv9 >> 3)) | (112 & ($changed$iv9 >> 3)));
                        int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope9 = RowScopeInstance.INSTANCE;
                        IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1065404492, true, (v1, v2) -> {
                            return CommonControlsBottomBar$lambda$5$0(r8, v1, v2);
                        }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 24)), 62);
                        if (list.size() > 1) {
                            $composer2.startReplaceGroup(427161048);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(426812205);
                            IconButtonKt.IconButton(function3, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(310589073, true, (v1, v2) -> {
                                return CommonControlsBottomBar$lambda$5$1(r8, v1, v2);
                            }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 27)), 62);
                            $composer2.endReplaceGroup();
                        }
                        if (list2.size() > 1) {
                            $composer2.startReplaceGroup(427766168);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(427269331);
                            ButtonKt.TextButton(function4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1856394043, true, (v2, v3, v4) -> {
                                return CommonControlsBottomBar$lambda$5$2(r11, r12, v2, v3, v4);
                            }, $composer2, 54), $composer2, 805306368 | (14 & $dirty1), 510);
                            $composer2.endReplaceGroup();
                        }
                        ButtonKt.TextButton(function0, (Modifier) null, hasPreviousEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-808528691, true, (v3, v4, v5) -> {
                            return CommonControlsBottomBar$lambda$5$3(r11, r12, r13, v3, v4, v5);
                        }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 18)) | (896 & ($dirty << 3)), 506);
                        ButtonKt.TextButton(function1, (Modifier) null, hasNextEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(669056886, true, (v3, v4, v5) -> {
                            return CommonControlsBottomBar$lambda$5$4(r11, r12, r13, v3, v4, v5);
                        }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 21)) | (896 & ($dirty << 6)), 506);
                        f = iconSize;
                        j = labelSize9;
                        f2 = currentSpeed;
                        function8 = function5;
                        if (CommonControlsBottomBar$lambda$1(openMenu$delegate) == ControlMenu.SPEED) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv1117 = (v1) -> {
                                return CommonControlsBottomBar$lambda$5$5$0(r0, v1);
                            };
                            f = f;
                            j = j;
                            f2 = f2;
                            function8 = function8;
                            z2 = z2;
                            $composer2.updateRememberedValue(value$iv1117);
                            obj2 = value$iv1117;
                        } else {
                            obj2 = objRememberedValue;
                        }
                        m1475CommonSpeedSelectorBxJXsLU(f, j, f2, function8, z2, (Function1) obj2, $composer2, 196608 | (896 & $dirty1) | (7168 & ($dirty1 << 6)));
                        if (anime4KLabel != null) {
                            $composer2.startReplaceGroup(431101272);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(431101272);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        String str11 = anime4KLabel;
                        List<Pair<String, String>> list13 = list3;
                        Function1<? super String, Unit> function18 = function6;
                        Modifier modifier10 = modifier;
                        scopeUpdateScopeEndRestartGroup.updateScope((v22, v23) -> {
                            return CommonControlsBottomBar$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, v22, v23);
                        });
                    }
                }
                i8 = $dirty1;
                i9 = 100663296;
                $dirty1 = i8 | i9;
                if (($dirty & 306783251) == 306783250) {
                    z = true;
                } else {
                    z = true;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 8192) != 0) {
                        anime4KLabel = null;
                    }
                    if ((i & 16384) != 0) {
                        list3 = null;
                    }
                    if ((i & 32768) != 0) {
                        function6 = null;
                    }
                    if ((i & User32.WS_THICKFRAME) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1085091342, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar (CommonPlayerControls.kt:613)");
                    }
                    iconSize = Dp.constructor-impl((Dimens.INSTANCE.m1873playerBottomIconSizechRvn1I($composer2, 6) * controlScale) + 0.0f);
                    long arg0$iv10 = Dimens.INSTANCE.m1869playerBottomLabelSize5XXgJZs($composer2, 6);
                    TextUnitKt.checkArithmetic--R2X_6o(arg0$iv10);
                    long labelSize10 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv10), TextUnit.getValue-impl(arg0$iv10) * controlScale);
                    AnimeLanguage.Companion companion10 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                    if (animeLanguageFromCode == null) {
                        animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                    }
                    lang = animeLanguageFromCode;
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv1118 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1118);
                        obj = value$iv1118;
                    } else {
                        obj = it$iv;
                    }
                    openMenu$delegate = (MutableState) obj;
                    notifyControlMenu$delegate = SnapshotStateKt.rememberUpdatedState(function7, $composer2, 14 & ($dirty1 >> 18));
                    if (CommonControlsBottomBar$lambda$1(openMenu$delegate) != null) {
                        $composer2.startReplaceGroup(2033405598);
                        unit = Unit.INSTANCE;
                        invalid$iv = $composer2.changed(notifyControlMenu$delegate);
                        Object it$iv13 = $composer2.rememberedValue();
                        if (!invalid$iv) {
                            Object value$iv1119 = (v2) -> {
                                return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv1119);
                            obj5 = value$iv1119;
                        } else {
                            Object value$iv11110 = (v2) -> {
                                return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv11110);
                            obj5 = value$iv11110;
                        }
                        EffectsKt.DisposableEffect(unit, (Function1) obj5, $composer2, 6);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(2033549748);
                        $composer2.endReplaceGroup();
                    }
                    Modifier modifier$iv11 = modifier;
                    Arrangement.Horizontal horizontalArrangement$iv10 = Arrangement.INSTANCE.getSpaceEvenly();
                    Alignment.Vertical verticalAlignment$iv10 = Alignment.Companion.getCenterVertically();
                    int $changed$iv10 = 432 | (14 & ($dirty1 >> 24));
                    MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv10, verticalAlignment$iv10, $composer2, (14 & ($changed$iv10 >> 3)) | (112 & ($changed$iv10 >> 3)));
                    int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope10 = RowScopeInstance.INSTANCE;
                    IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1065404492, true, (v1, v2) -> {
                        return CommonControlsBottomBar$lambda$5$0(r8, v1, v2);
                    }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 24)), 62);
                    if (list.size() > 1) {
                        $composer2.startReplaceGroup(427161048);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(426812205);
                        IconButtonKt.IconButton(function3, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(310589073, true, (v1, v2) -> {
                            return CommonControlsBottomBar$lambda$5$1(r8, v1, v2);
                        }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 27)), 62);
                        $composer2.endReplaceGroup();
                    }
                    if (list2.size() > 1) {
                        $composer2.startReplaceGroup(427766168);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(427269331);
                        ButtonKt.TextButton(function4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1856394043, true, (v2, v3, v4) -> {
                            return CommonControlsBottomBar$lambda$5$2(r11, r12, v2, v3, v4);
                        }, $composer2, 54), $composer2, 805306368 | (14 & $dirty1), 510);
                        $composer2.endReplaceGroup();
                    }
                    ButtonKt.TextButton(function0, (Modifier) null, hasPreviousEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-808528691, true, (v3, v4, v5) -> {
                        return CommonControlsBottomBar$lambda$5$3(r11, r12, r13, v3, v4, v5);
                    }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 18)) | (896 & ($dirty << 3)), 506);
                    ButtonKt.TextButton(function1, (Modifier) null, hasNextEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(669056886, true, (v3, v4, v5) -> {
                        return CommonControlsBottomBar$lambda$5$4(r11, r12, r13, v3, v4, v5);
                    }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 21)) | (896 & ($dirty << 6)), 506);
                    f = iconSize;
                    j = labelSize10;
                    f2 = currentSpeed;
                    function8 = function5;
                    if (CommonControlsBottomBar$lambda$1(openMenu$delegate) == ControlMenu.SPEED) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv11111 = (v1) -> {
                            return CommonControlsBottomBar$lambda$5$5$0(r0, v1);
                        };
                        f = f;
                        j = j;
                        f2 = f2;
                        function8 = function8;
                        z2 = z2;
                        $composer2.updateRememberedValue(value$iv11111);
                        obj2 = value$iv11111;
                    } else {
                        obj2 = objRememberedValue;
                    }
                    m1475CommonSpeedSelectorBxJXsLU(f, j, f2, function8, z2, (Function1) obj2, $composer2, 196608 | (896 & $dirty1) | (7168 & ($dirty1 << 6)));
                    if (anime4KLabel != null) {
                        $composer2.startReplaceGroup(431101272);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(431101272);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str12 = anime4KLabel;
                    List<Pair<String, String>> list14 = list3;
                    Function1<? super String, Unit> function19 = function6;
                    Modifier modifier11 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v22, v23) -> {
                        return CommonControlsBottomBar$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, v22, v23);
                    });
                }
            }
            i6 = $dirty1;
            i7 = 196608;
            $dirty1 = i6 | i7;
            if (($changed1 & 1572864) == 0) {
                int i112 = $dirty1;
                if ($composer2.changedInstance(function7)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                $dirty1 = i112 | i11;
            }
            if (($changed1 & User32.WS_CAPTION) == 0) {
                int i113 = $dirty1;
                if ($composer2.changed(controlScale)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                $dirty1 = i113 | i10;
            }
            if ((i & User32.WS_THICKFRAME) != 0) {
                if (($changed1 & 100663296) == 0) {
                    i8 = $dirty1;
                    if ($composer2.changed(modifier)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                }
                if (($dirty & 306783251) == 306783250) {
                    z = true;
                } else {
                    z = true;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 8192) != 0) {
                        anime4KLabel = null;
                    }
                    if ((i & 16384) != 0) {
                        list3 = null;
                    }
                    if ((i & 32768) != 0) {
                        function6 = null;
                    }
                    if ((i & User32.WS_THICKFRAME) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1085091342, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar (CommonPlayerControls.kt:613)");
                    }
                    iconSize = Dp.constructor-impl((Dimens.INSTANCE.m1873playerBottomIconSizechRvn1I($composer2, 6) * controlScale) + 0.0f);
                    long arg0$iv11 = Dimens.INSTANCE.m1869playerBottomLabelSize5XXgJZs($composer2, 6);
                    TextUnitKt.checkArithmetic--R2X_6o(arg0$iv11);
                    long labelSize11 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv11), TextUnit.getValue-impl(arg0$iv11) * controlScale);
                    AnimeLanguage.Companion companion11 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                    if (animeLanguageFromCode == null) {
                        animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                    }
                    lang = animeLanguageFromCode;
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv11112 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv11112);
                        obj = value$iv11112;
                    } else {
                        obj = it$iv;
                    }
                    openMenu$delegate = (MutableState) obj;
                    notifyControlMenu$delegate = SnapshotStateKt.rememberUpdatedState(function7, $composer2, 14 & ($dirty1 >> 18));
                    if (CommonControlsBottomBar$lambda$1(openMenu$delegate) != null) {
                        $composer2.startReplaceGroup(2033405598);
                        unit = Unit.INSTANCE;
                        invalid$iv = $composer2.changed(notifyControlMenu$delegate);
                        Object it$iv14 = $composer2.rememberedValue();
                        if (!invalid$iv) {
                            Object value$iv11113 = (v2) -> {
                                return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv11113);
                            obj5 = value$iv11113;
                        } else {
                            Object value$iv11114 = (v2) -> {
                                return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv11114);
                            obj5 = value$iv11114;
                        }
                        EffectsKt.DisposableEffect(unit, (Function1) obj5, $composer2, 6);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(2033549748);
                        $composer2.endReplaceGroup();
                    }
                    Modifier modifier$iv12 = modifier;
                    Arrangement.Horizontal horizontalArrangement$iv11 = Arrangement.INSTANCE.getSpaceEvenly();
                    Alignment.Vertical verticalAlignment$iv11 = Alignment.Companion.getCenterVertically();
                    int $changed$iv11 = 432 | (14 & ($dirty1 >> 24));
                    MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalArrangement$iv11, verticalAlignment$iv11, $composer2, (14 & ($changed$iv11 >> 3)) | (112 & ($changed$iv11 >> 3)));
                    int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, Integer.valueOf(compositeKeyHash$iv$iv12), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope11 = RowScopeInstance.INSTANCE;
                    IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1065404492, true, (v1, v2) -> {
                        return CommonControlsBottomBar$lambda$5$0(r8, v1, v2);
                    }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 24)), 62);
                    if (list.size() > 1) {
                        $composer2.startReplaceGroup(427161048);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(426812205);
                        IconButtonKt.IconButton(function3, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(310589073, true, (v1, v2) -> {
                            return CommonControlsBottomBar$lambda$5$1(r8, v1, v2);
                        }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 27)), 62);
                        $composer2.endReplaceGroup();
                    }
                    if (list2.size() > 1) {
                        $composer2.startReplaceGroup(427766168);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(427269331);
                        ButtonKt.TextButton(function4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1856394043, true, (v2, v3, v4) -> {
                            return CommonControlsBottomBar$lambda$5$2(r11, r12, v2, v3, v4);
                        }, $composer2, 54), $composer2, 805306368 | (14 & $dirty1), 510);
                        $composer2.endReplaceGroup();
                    }
                    ButtonKt.TextButton(function0, (Modifier) null, hasPreviousEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-808528691, true, (v3, v4, v5) -> {
                        return CommonControlsBottomBar$lambda$5$3(r11, r12, r13, v3, v4, v5);
                    }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 18)) | (896 & ($dirty << 3)), 506);
                    ButtonKt.TextButton(function1, (Modifier) null, hasNextEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(669056886, true, (v3, v4, v5) -> {
                        return CommonControlsBottomBar$lambda$5$4(r11, r12, r13, v3, v4, v5);
                    }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 21)) | (896 & ($dirty << 6)), 506);
                    f = iconSize;
                    j = labelSize11;
                    f2 = currentSpeed;
                    function8 = function5;
                    if (CommonControlsBottomBar$lambda$1(openMenu$delegate) == ControlMenu.SPEED) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv11115 = (v1) -> {
                            return CommonControlsBottomBar$lambda$5$5$0(r0, v1);
                        };
                        f = f;
                        j = j;
                        f2 = f2;
                        function8 = function8;
                        z2 = z2;
                        $composer2.updateRememberedValue(value$iv11115);
                        obj2 = value$iv11115;
                    } else {
                        obj2 = objRememberedValue;
                    }
                    m1475CommonSpeedSelectorBxJXsLU(f, j, f2, function8, z2, (Function1) obj2, $composer2, 196608 | (896 & $dirty1) | (7168 & ($dirty1 << 6)));
                    if (anime4KLabel != null) {
                        $composer2.startReplaceGroup(431101272);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(431101272);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str13 = anime4KLabel;
                    List<Pair<String, String>> list15 = list3;
                    Function1<? super String, Unit> function110 = function6;
                    Modifier modifier12 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v22, v23) -> {
                        return CommonControlsBottomBar$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, v22, v23);
                    });
                }
            }
            i8 = $dirty1;
            i9 = 100663296;
            $dirty1 = i8 | i9;
            if (($dirty & 306783251) == 306783250) {
                z = true;
            } else {
                z = true;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 8192) != 0) {
                    anime4KLabel = null;
                }
                if ((i & 16384) != 0) {
                    list3 = null;
                }
                if ((i & 32768) != 0) {
                    function6 = null;
                }
                if ((i & User32.WS_THICKFRAME) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1085091342, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar (CommonPlayerControls.kt:613)");
                }
                iconSize = Dp.constructor-impl((Dimens.INSTANCE.m1873playerBottomIconSizechRvn1I($composer2, 6) * controlScale) + 0.0f);
                long arg0$iv12 = Dimens.INSTANCE.m1869playerBottomLabelSize5XXgJZs($composer2, 6);
                TextUnitKt.checkArithmetic--R2X_6o(arg0$iv12);
                long labelSize12 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv12), TextUnit.getValue-impl(arg0$iv12) * controlScale);
                AnimeLanguage.Companion companion12 = AnimeLanguage.INSTANCE;
                animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                if (animeLanguageFromCode == null) {
                    animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                }
                lang = animeLanguageFromCode;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv11116 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv11116);
                    obj = value$iv11116;
                } else {
                    obj = it$iv;
                }
                openMenu$delegate = (MutableState) obj;
                notifyControlMenu$delegate = SnapshotStateKt.rememberUpdatedState(function7, $composer2, 14 & ($dirty1 >> 18));
                if (CommonControlsBottomBar$lambda$1(openMenu$delegate) != null) {
                    $composer2.startReplaceGroup(2033405598);
                    unit = Unit.INSTANCE;
                    invalid$iv = $composer2.changed(notifyControlMenu$delegate);
                    Object it$iv15 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv11117 = (v2) -> {
                            return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv11117);
                        obj5 = value$iv11117;
                    } else {
                        Object value$iv11118 = (v2) -> {
                            return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv11118);
                        obj5 = value$iv11118;
                    }
                    EffectsKt.DisposableEffect(unit, (Function1) obj5, $composer2, 6);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(2033549748);
                    $composer2.endReplaceGroup();
                }
                Modifier modifier$iv13 = modifier;
                Arrangement.Horizontal horizontalArrangement$iv12 = Arrangement.INSTANCE.getSpaceEvenly();
                Alignment.Vertical verticalAlignment$iv12 = Alignment.Companion.getCenterVertically();
                int $changed$iv12 = 432 | (14 & ($dirty1 >> 24));
                MeasurePolicy measurePolicy$iv13 = RowKt.rowMeasurePolicy(horizontalArrangement$iv12, verticalAlignment$iv12, $composer2, (14 & ($changed$iv12 >> 3)) | (112 & ($changed$iv12 >> 3)));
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
                RowScope rowScope12 = RowScopeInstance.INSTANCE;
                IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1065404492, true, (v1, v2) -> {
                    return CommonControlsBottomBar$lambda$5$0(r8, v1, v2);
                }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 24)), 62);
                if (list.size() > 1) {
                    $composer2.startReplaceGroup(427161048);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(426812205);
                    IconButtonKt.IconButton(function3, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(310589073, true, (v1, v2) -> {
                        return CommonControlsBottomBar$lambda$5$1(r8, v1, v2);
                    }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 27)), 62);
                    $composer2.endReplaceGroup();
                }
                if (list2.size() > 1) {
                    $composer2.startReplaceGroup(427766168);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(427269331);
                    ButtonKt.TextButton(function4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1856394043, true, (v2, v3, v4) -> {
                        return CommonControlsBottomBar$lambda$5$2(r11, r12, v2, v3, v4);
                    }, $composer2, 54), $composer2, 805306368 | (14 & $dirty1), 510);
                    $composer2.endReplaceGroup();
                }
                ButtonKt.TextButton(function0, (Modifier) null, hasPreviousEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-808528691, true, (v3, v4, v5) -> {
                    return CommonControlsBottomBar$lambda$5$3(r11, r12, r13, v3, v4, v5);
                }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 18)) | (896 & ($dirty << 3)), 506);
                ButtonKt.TextButton(function1, (Modifier) null, hasNextEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(669056886, true, (v3, v4, v5) -> {
                    return CommonControlsBottomBar$lambda$5$4(r11, r12, r13, v3, v4, v5);
                }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 21)) | (896 & ($dirty << 6)), 506);
                f = iconSize;
                j = labelSize12;
                f2 = currentSpeed;
                function8 = function5;
                if (CommonControlsBottomBar$lambda$1(openMenu$delegate) == ControlMenu.SPEED) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv11119 = (v1) -> {
                        return CommonControlsBottomBar$lambda$5$5$0(r0, v1);
                    };
                    f = f;
                    j = j;
                    f2 = f2;
                    function8 = function8;
                    z2 = z2;
                    $composer2.updateRememberedValue(value$iv11119);
                    obj2 = value$iv11119;
                } else {
                    obj2 = objRememberedValue;
                }
                m1475CommonSpeedSelectorBxJXsLU(f, j, f2, function8, z2, (Function1) obj2, $composer2, 196608 | (896 & $dirty1) | (7168 & ($dirty1 << 6)));
                if (anime4KLabel != null) {
                    $composer2.startReplaceGroup(431101272);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(431101272);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str14 = anime4KLabel;
                List<Pair<String, String>> list16 = list3;
                Function1<? super String, Unit> function111 = function6;
                Modifier modifier13 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v22, v23) -> {
                    return CommonControlsBottomBar$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, v22, v23);
                });
            }
        }
        i4 = $dirty1;
        i5 = 24576;
        $dirty1 = i4 | i5;
        if ((i & 32768) != 0) {
            if (($changed1 & 196608) == 0) {
                i6 = $dirty1;
                if ($composer2.changedInstance(function6)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
            }
            if (($changed1 & 1572864) == 0) {
                int i114 = $dirty1;
                if ($composer2.changedInstance(function7)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                $dirty1 = i114 | i11;
            }
            if (($changed1 & User32.WS_CAPTION) == 0) {
                int i115 = $dirty1;
                if ($composer2.changed(controlScale)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                $dirty1 = i115 | i10;
            }
            if ((i & User32.WS_THICKFRAME) != 0) {
                if (($changed1 & 100663296) == 0) {
                    i8 = $dirty1;
                    if ($composer2.changed(modifier)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                }
                if (($dirty & 306783251) == 306783250) {
                    z = true;
                } else {
                    z = true;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 8192) != 0) {
                        anime4KLabel = null;
                    }
                    if ((i & 16384) != 0) {
                        list3 = null;
                    }
                    if ((i & 32768) != 0) {
                        function6 = null;
                    }
                    if ((i & User32.WS_THICKFRAME) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1085091342, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar (CommonPlayerControls.kt:613)");
                    }
                    iconSize = Dp.constructor-impl((Dimens.INSTANCE.m1873playerBottomIconSizechRvn1I($composer2, 6) * controlScale) + 0.0f);
                    long arg0$iv13 = Dimens.INSTANCE.m1869playerBottomLabelSize5XXgJZs($composer2, 6);
                    TextUnitKt.checkArithmetic--R2X_6o(arg0$iv13);
                    long labelSize13 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv13), TextUnit.getValue-impl(arg0$iv13) * controlScale);
                    AnimeLanguage.Companion companion13 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                    if (animeLanguageFromCode == null) {
                        animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                    }
                    lang = animeLanguageFromCode;
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv111110 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv111110);
                        obj = value$iv111110;
                    } else {
                        obj = it$iv;
                    }
                    openMenu$delegate = (MutableState) obj;
                    notifyControlMenu$delegate = SnapshotStateKt.rememberUpdatedState(function7, $composer2, 14 & ($dirty1 >> 18));
                    if (CommonControlsBottomBar$lambda$1(openMenu$delegate) != null) {
                        $composer2.startReplaceGroup(2033405598);
                        unit = Unit.INSTANCE;
                        invalid$iv = $composer2.changed(notifyControlMenu$delegate);
                        Object it$iv16 = $composer2.rememberedValue();
                        if (!invalid$iv) {
                            Object value$iv111111 = (v2) -> {
                                return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv111111);
                            obj5 = value$iv111111;
                        } else {
                            Object value$iv111112 = (v2) -> {
                                return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv111112);
                            obj5 = value$iv111112;
                        }
                        EffectsKt.DisposableEffect(unit, (Function1) obj5, $composer2, 6);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(2033549748);
                        $composer2.endReplaceGroup();
                    }
                    Modifier modifier$iv14 = modifier;
                    Arrangement.Horizontal horizontalArrangement$iv13 = Arrangement.INSTANCE.getSpaceEvenly();
                    Alignment.Vertical verticalAlignment$iv13 = Alignment.Companion.getCenterVertically();
                    int $changed$iv13 = 432 | (14 & ($dirty1 >> 24));
                    MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(horizontalArrangement$iv13, verticalAlignment$iv13, $composer2, (14 & ($changed$iv13 >> 3)) | (112 & ($changed$iv13 >> 3)));
                    int compositeKeyHash$iv$iv14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifier$iv14);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, Integer.valueOf(compositeKeyHash$iv$iv14), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv14, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope13 = RowScopeInstance.INSTANCE;
                    IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1065404492, true, (v1, v2) -> {
                        return CommonControlsBottomBar$lambda$5$0(r8, v1, v2);
                    }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 24)), 62);
                    if (list.size() > 1) {
                        $composer2.startReplaceGroup(427161048);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(426812205);
                        IconButtonKt.IconButton(function3, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(310589073, true, (v1, v2) -> {
                            return CommonControlsBottomBar$lambda$5$1(r8, v1, v2);
                        }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 27)), 62);
                        $composer2.endReplaceGroup();
                    }
                    if (list2.size() > 1) {
                        $composer2.startReplaceGroup(427766168);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(427269331);
                        ButtonKt.TextButton(function4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1856394043, true, (v2, v3, v4) -> {
                            return CommonControlsBottomBar$lambda$5$2(r11, r12, v2, v3, v4);
                        }, $composer2, 54), $composer2, 805306368 | (14 & $dirty1), 510);
                        $composer2.endReplaceGroup();
                    }
                    ButtonKt.TextButton(function0, (Modifier) null, hasPreviousEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-808528691, true, (v3, v4, v5) -> {
                        return CommonControlsBottomBar$lambda$5$3(r11, r12, r13, v3, v4, v5);
                    }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 18)) | (896 & ($dirty << 3)), 506);
                    ButtonKt.TextButton(function1, (Modifier) null, hasNextEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(669056886, true, (v3, v4, v5) -> {
                        return CommonControlsBottomBar$lambda$5$4(r11, r12, r13, v3, v4, v5);
                    }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 21)) | (896 & ($dirty << 6)), 506);
                    f = iconSize;
                    j = labelSize13;
                    f2 = currentSpeed;
                    function8 = function5;
                    if (CommonControlsBottomBar$lambda$1(openMenu$delegate) == ControlMenu.SPEED) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv111113 = (v1) -> {
                            return CommonControlsBottomBar$lambda$5$5$0(r0, v1);
                        };
                        f = f;
                        j = j;
                        f2 = f2;
                        function8 = function8;
                        z2 = z2;
                        $composer2.updateRememberedValue(value$iv111113);
                        obj2 = value$iv111113;
                    } else {
                        obj2 = objRememberedValue;
                    }
                    m1475CommonSpeedSelectorBxJXsLU(f, j, f2, function8, z2, (Function1) obj2, $composer2, 196608 | (896 & $dirty1) | (7168 & ($dirty1 << 6)));
                    if (anime4KLabel != null) {
                        $composer2.startReplaceGroup(431101272);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(431101272);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str15 = anime4KLabel;
                    List<Pair<String, String>> list17 = list3;
                    Function1<? super String, Unit> function112 = function6;
                    Modifier modifier14 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v22, v23) -> {
                        return CommonControlsBottomBar$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, v22, v23);
                    });
                }
            }
            i8 = $dirty1;
            i9 = 100663296;
            $dirty1 = i8 | i9;
            if (($dirty & 306783251) == 306783250) {
                z = true;
            } else {
                z = true;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 8192) != 0) {
                    anime4KLabel = null;
                }
                if ((i & 16384) != 0) {
                    list3 = null;
                }
                if ((i & 32768) != 0) {
                    function6 = null;
                }
                if ((i & User32.WS_THICKFRAME) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1085091342, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar (CommonPlayerControls.kt:613)");
                }
                iconSize = Dp.constructor-impl((Dimens.INSTANCE.m1873playerBottomIconSizechRvn1I($composer2, 6) * controlScale) + 0.0f);
                long arg0$iv14 = Dimens.INSTANCE.m1869playerBottomLabelSize5XXgJZs($composer2, 6);
                TextUnitKt.checkArithmetic--R2X_6o(arg0$iv14);
                long labelSize14 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv14), TextUnit.getValue-impl(arg0$iv14) * controlScale);
                AnimeLanguage.Companion companion14 = AnimeLanguage.INSTANCE;
                animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                if (animeLanguageFromCode == null) {
                    animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                }
                lang = animeLanguageFromCode;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv111114 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv111114);
                    obj = value$iv111114;
                } else {
                    obj = it$iv;
                }
                openMenu$delegate = (MutableState) obj;
                notifyControlMenu$delegate = SnapshotStateKt.rememberUpdatedState(function7, $composer2, 14 & ($dirty1 >> 18));
                if (CommonControlsBottomBar$lambda$1(openMenu$delegate) != null) {
                    $composer2.startReplaceGroup(2033405598);
                    unit = Unit.INSTANCE;
                    invalid$iv = $composer2.changed(notifyControlMenu$delegate);
                    Object it$iv17 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv111115 = (v2) -> {
                            return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv111115);
                        obj5 = value$iv111115;
                    } else {
                        Object value$iv111116 = (v2) -> {
                            return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv111116);
                        obj5 = value$iv111116;
                    }
                    EffectsKt.DisposableEffect(unit, (Function1) obj5, $composer2, 6);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(2033549748);
                    $composer2.endReplaceGroup();
                }
                Modifier modifier$iv15 = modifier;
                Arrangement.Horizontal horizontalArrangement$iv14 = Arrangement.INSTANCE.getSpaceEvenly();
                Alignment.Vertical verticalAlignment$iv14 = Alignment.Companion.getCenterVertically();
                int $changed$iv14 = 432 | (14 & ($dirty1 >> 24));
                MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(horizontalArrangement$iv14, verticalAlignment$iv14, $composer2, (14 & ($changed$iv14 >> 3)) | (112 & ($changed$iv14 >> 3)));
                int compositeKeyHash$iv$iv15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv15 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer2, modifier$iv15);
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
                Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, Integer.valueOf(compositeKeyHash$iv$iv15), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv15, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope14 = RowScopeInstance.INSTANCE;
                IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1065404492, true, (v1, v2) -> {
                    return CommonControlsBottomBar$lambda$5$0(r8, v1, v2);
                }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 24)), 62);
                if (list.size() > 1) {
                    $composer2.startReplaceGroup(427161048);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(426812205);
                    IconButtonKt.IconButton(function3, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(310589073, true, (v1, v2) -> {
                        return CommonControlsBottomBar$lambda$5$1(r8, v1, v2);
                    }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 27)), 62);
                    $composer2.endReplaceGroup();
                }
                if (list2.size() > 1) {
                    $composer2.startReplaceGroup(427766168);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(427269331);
                    ButtonKt.TextButton(function4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1856394043, true, (v2, v3, v4) -> {
                        return CommonControlsBottomBar$lambda$5$2(r11, r12, v2, v3, v4);
                    }, $composer2, 54), $composer2, 805306368 | (14 & $dirty1), 510);
                    $composer2.endReplaceGroup();
                }
                ButtonKt.TextButton(function0, (Modifier) null, hasPreviousEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-808528691, true, (v3, v4, v5) -> {
                    return CommonControlsBottomBar$lambda$5$3(r11, r12, r13, v3, v4, v5);
                }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 18)) | (896 & ($dirty << 3)), 506);
                ButtonKt.TextButton(function1, (Modifier) null, hasNextEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(669056886, true, (v3, v4, v5) -> {
                    return CommonControlsBottomBar$lambda$5$4(r11, r12, r13, v3, v4, v5);
                }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 21)) | (896 & ($dirty << 6)), 506);
                f = iconSize;
                j = labelSize14;
                f2 = currentSpeed;
                function8 = function5;
                if (CommonControlsBottomBar$lambda$1(openMenu$delegate) == ControlMenu.SPEED) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv111117 = (v1) -> {
                        return CommonControlsBottomBar$lambda$5$5$0(r0, v1);
                    };
                    f = f;
                    j = j;
                    f2 = f2;
                    function8 = function8;
                    z2 = z2;
                    $composer2.updateRememberedValue(value$iv111117);
                    obj2 = value$iv111117;
                } else {
                    obj2 = objRememberedValue;
                }
                m1475CommonSpeedSelectorBxJXsLU(f, j, f2, function8, z2, (Function1) obj2, $composer2, 196608 | (896 & $dirty1) | (7168 & ($dirty1 << 6)));
                if (anime4KLabel != null) {
                    $composer2.startReplaceGroup(431101272);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(431101272);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str16 = anime4KLabel;
                List<Pair<String, String>> list18 = list3;
                Function1<? super String, Unit> function113 = function6;
                Modifier modifier15 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v22, v23) -> {
                    return CommonControlsBottomBar$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, v22, v23);
                });
            }
        }
        i6 = $dirty1;
        i7 = 196608;
        $dirty1 = i6 | i7;
        if (($changed1 & 1572864) == 0) {
            int i116 = $dirty1;
            if ($composer2.changedInstance(function7)) {
                i11 = 1048576;
            } else {
                i11 = 524288;
            }
            $dirty1 = i116 | i11;
        }
        if (($changed1 & User32.WS_CAPTION) == 0) {
            int i117 = $dirty1;
            if ($composer2.changed(controlScale)) {
                i10 = 8388608;
            } else {
                i10 = 4194304;
            }
            $dirty1 = i117 | i10;
        }
        if ((i & User32.WS_THICKFRAME) != 0) {
            if (($changed1 & 100663296) == 0) {
                i8 = $dirty1;
                if ($composer2.changed(modifier)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
            }
            if (($dirty & 306783251) == 306783250) {
                z = true;
            } else {
                z = true;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 8192) != 0) {
                    anime4KLabel = null;
                }
                if ((i & 16384) != 0) {
                    list3 = null;
                }
                if ((i & 32768) != 0) {
                    function6 = null;
                }
                if ((i & User32.WS_THICKFRAME) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1085091342, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar (CommonPlayerControls.kt:613)");
                }
                iconSize = Dp.constructor-impl((Dimens.INSTANCE.m1873playerBottomIconSizechRvn1I($composer2, 6) * controlScale) + 0.0f);
                long arg0$iv15 = Dimens.INSTANCE.m1869playerBottomLabelSize5XXgJZs($composer2, 6);
                TextUnitKt.checkArithmetic--R2X_6o(arg0$iv15);
                long labelSize15 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv15), TextUnit.getValue-impl(arg0$iv15) * controlScale);
                AnimeLanguage.Companion companion15 = AnimeLanguage.INSTANCE;
                animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                if (animeLanguageFromCode == null) {
                    animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                }
                lang = animeLanguageFromCode;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv111118 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv111118);
                    obj = value$iv111118;
                } else {
                    obj = it$iv;
                }
                openMenu$delegate = (MutableState) obj;
                notifyControlMenu$delegate = SnapshotStateKt.rememberUpdatedState(function7, $composer2, 14 & ($dirty1 >> 18));
                if (CommonControlsBottomBar$lambda$1(openMenu$delegate) != null) {
                    $composer2.startReplaceGroup(2033405598);
                    unit = Unit.INSTANCE;
                    invalid$iv = $composer2.changed(notifyControlMenu$delegate);
                    Object it$iv18 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv111119 = (v2) -> {
                            return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv111119);
                        obj5 = value$iv111119;
                    } else {
                        Object value$iv1111110 = (v2) -> {
                            return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv1111110);
                        obj5 = value$iv1111110;
                    }
                    EffectsKt.DisposableEffect(unit, (Function1) obj5, $composer2, 6);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(2033549748);
                    $composer2.endReplaceGroup();
                }
                Modifier modifier$iv16 = modifier;
                Arrangement.Horizontal horizontalArrangement$iv15 = Arrangement.INSTANCE.getSpaceEvenly();
                Alignment.Vertical verticalAlignment$iv15 = Alignment.Companion.getCenterVertically();
                int $changed$iv15 = 432 | (14 & ($dirty1 >> 24));
                MeasurePolicy measurePolicy$iv16 = RowKt.rowMeasurePolicy(horizontalArrangement$iv15, verticalAlignment$iv15, $composer2, (14 & ($changed$iv15 >> 3)) | (112 & ($changed$iv15 >> 3)));
                int compositeKeyHash$iv$iv16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv16 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer2, modifier$iv16);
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
                Composer $this$Layout_u24lambda_u240$iv$iv16 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, Integer.valueOf(compositeKeyHash$iv$iv16), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv16, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope15 = RowScopeInstance.INSTANCE;
                IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1065404492, true, (v1, v2) -> {
                    return CommonControlsBottomBar$lambda$5$0(r8, v1, v2);
                }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 24)), 62);
                if (list.size() > 1) {
                    $composer2.startReplaceGroup(427161048);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(426812205);
                    IconButtonKt.IconButton(function3, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(310589073, true, (v1, v2) -> {
                        return CommonControlsBottomBar$lambda$5$1(r8, v1, v2);
                    }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 27)), 62);
                    $composer2.endReplaceGroup();
                }
                if (list2.size() > 1) {
                    $composer2.startReplaceGroup(427766168);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(427269331);
                    ButtonKt.TextButton(function4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1856394043, true, (v2, v3, v4) -> {
                        return CommonControlsBottomBar$lambda$5$2(r11, r12, v2, v3, v4);
                    }, $composer2, 54), $composer2, 805306368 | (14 & $dirty1), 510);
                    $composer2.endReplaceGroup();
                }
                ButtonKt.TextButton(function0, (Modifier) null, hasPreviousEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-808528691, true, (v3, v4, v5) -> {
                    return CommonControlsBottomBar$lambda$5$3(r11, r12, r13, v3, v4, v5);
                }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 18)) | (896 & ($dirty << 3)), 506);
                ButtonKt.TextButton(function1, (Modifier) null, hasNextEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(669056886, true, (v3, v4, v5) -> {
                    return CommonControlsBottomBar$lambda$5$4(r11, r12, r13, v3, v4, v5);
                }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 21)) | (896 & ($dirty << 6)), 506);
                f = iconSize;
                j = labelSize15;
                f2 = currentSpeed;
                function8 = function5;
                if (CommonControlsBottomBar$lambda$1(openMenu$delegate) == ControlMenu.SPEED) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv1111111 = (v1) -> {
                        return CommonControlsBottomBar$lambda$5$5$0(r0, v1);
                    };
                    f = f;
                    j = j;
                    f2 = f2;
                    function8 = function8;
                    z2 = z2;
                    $composer2.updateRememberedValue(value$iv1111111);
                    obj2 = value$iv1111111;
                } else {
                    obj2 = objRememberedValue;
                }
                m1475CommonSpeedSelectorBxJXsLU(f, j, f2, function8, z2, (Function1) obj2, $composer2, 196608 | (896 & $dirty1) | (7168 & ($dirty1 << 6)));
                if (anime4KLabel != null) {
                    $composer2.startReplaceGroup(431101272);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(431101272);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str17 = anime4KLabel;
                List<Pair<String, String>> list19 = list3;
                Function1<? super String, Unit> function114 = function6;
                Modifier modifier16 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v22, v23) -> {
                    return CommonControlsBottomBar$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, v22, v23);
                });
            }
        }
        i8 = $dirty1;
        i9 = 100663296;
        $dirty1 = i8 | i9;
        if (($dirty & 306783251) == 306783250) {
            z = true;
        } else {
            z = true;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 8192) != 0) {
                anime4KLabel = null;
            }
            if ((i & 16384) != 0) {
                list3 = null;
            }
            if ((i & 32768) != 0) {
                function6 = null;
            }
            if ((i & User32.WS_THICKFRAME) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1085091342, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar (CommonPlayerControls.kt:613)");
            }
            iconSize = Dp.constructor-impl((Dimens.INSTANCE.m1873playerBottomIconSizechRvn1I($composer2, 6) * controlScale) + 0.0f);
            long arg0$iv16 = Dimens.INSTANCE.m1869playerBottomLabelSize5XXgJZs($composer2, 6);
            TextUnitKt.checkArithmetic--R2X_6o(arg0$iv16);
            long labelSize16 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv16), TextUnit.getValue-impl(arg0$iv16) * controlScale);
            AnimeLanguage.Companion companion16 = AnimeLanguage.INSTANCE;
            animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
            if (animeLanguageFromCode == null) {
                animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
            }
            lang = animeLanguageFromCode;
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv1111112 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv1111112);
                obj = value$iv1111112;
            } else {
                obj = it$iv;
            }
            openMenu$delegate = (MutableState) obj;
            notifyControlMenu$delegate = SnapshotStateKt.rememberUpdatedState(function7, $composer2, 14 & ($dirty1 >> 18));
            if (CommonControlsBottomBar$lambda$1(openMenu$delegate) != null) {
                $composer2.startReplaceGroup(2033405598);
                unit = Unit.INSTANCE;
                invalid$iv = $composer2.changed(notifyControlMenu$delegate);
                Object it$iv19 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv1111113 = (v2) -> {
                        return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                    };
                    unit = unit;
                    $composer2.updateRememberedValue(value$iv1111113);
                    obj5 = value$iv1111113;
                } else {
                    Object value$iv1111114 = (v2) -> {
                        return CommonControlsBottomBar$lambda$4$0(r0, r1, v2);
                    };
                    unit = unit;
                    $composer2.updateRememberedValue(value$iv1111114);
                    obj5 = value$iv1111114;
                }
                EffectsKt.DisposableEffect(unit, (Function1) obj5, $composer2, 6);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(2033549748);
                $composer2.endReplaceGroup();
            }
            Modifier modifier$iv17 = modifier;
            Arrangement.Horizontal horizontalArrangement$iv16 = Arrangement.INSTANCE.getSpaceEvenly();
            Alignment.Vertical verticalAlignment$iv16 = Alignment.Companion.getCenterVertically();
            int $changed$iv16 = 432 | (14 & ($dirty1 >> 24));
            MeasurePolicy measurePolicy$iv17 = RowKt.rowMeasurePolicy(horizontalArrangement$iv16, verticalAlignment$iv16, $composer2, (14 & ($changed$iv16 >> 3)) | (112 & ($changed$iv16 >> 3)));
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
            RowScope rowScope16 = RowScopeInstance.INSTANCE;
            IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1065404492, true, (v1, v2) -> {
                return CommonControlsBottomBar$lambda$5$0(r8, v1, v2);
            }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 24)), 62);
            if (list.size() > 1) {
                $composer2.startReplaceGroup(427161048);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(426812205);
                IconButtonKt.IconButton(function3, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(310589073, true, (v1, v2) -> {
                    return CommonControlsBottomBar$lambda$5$1(r8, v1, v2);
                }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 27)), 62);
                $composer2.endReplaceGroup();
            }
            if (list2.size() > 1) {
                $composer2.startReplaceGroup(427766168);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(427269331);
                ButtonKt.TextButton(function4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1856394043, true, (v2, v3, v4) -> {
                    return CommonControlsBottomBar$lambda$5$2(r11, r12, v2, v3, v4);
                }, $composer2, 54), $composer2, 805306368 | (14 & $dirty1), 510);
                $composer2.endReplaceGroup();
            }
            ButtonKt.TextButton(function0, (Modifier) null, hasPreviousEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-808528691, true, (v3, v4, v5) -> {
                return CommonControlsBottomBar$lambda$5$3(r11, r12, r13, v3, v4, v5);
            }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 18)) | (896 & ($dirty << 3)), 506);
            ButtonKt.TextButton(function1, (Modifier) null, hasNextEpisode, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(669056886, true, (v3, v4, v5) -> {
                return CommonControlsBottomBar$lambda$5$4(r11, r12, r13, v3, v4, v5);
            }, $composer2, 54), $composer2, 805306368 | (14 & ($dirty >> 21)) | (896 & ($dirty << 6)), 506);
            f = iconSize;
            j = labelSize16;
            f2 = currentSpeed;
            function8 = function5;
            if (CommonControlsBottomBar$lambda$1(openMenu$delegate) == ControlMenu.SPEED) {
                z2 = true;
            } else {
                z2 = false;
            }
            objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv1111115 = (v1) -> {
                    return CommonControlsBottomBar$lambda$5$5$0(r0, v1);
                };
                f = f;
                j = j;
                f2 = f2;
                function8 = function8;
                z2 = z2;
                $composer2.updateRememberedValue(value$iv1111115);
                obj2 = value$iv1111115;
            } else {
                obj2 = objRememberedValue;
            }
            m1475CommonSpeedSelectorBxJXsLU(f, j, f2, function8, z2, (Function1) obj2, $composer2, 196608 | (896 & $dirty1) | (7168 & ($dirty1 << 6)));
            if (anime4KLabel != null) {
                $composer2.startReplaceGroup(431101272);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(431101272);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            String str18 = anime4KLabel;
            List<Pair<String, String>> list110 = list3;
            Function1<? super String, Unit> function115 = function6;
            Modifier modifier17 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v22, v23) -> {
                return CommonControlsBottomBar$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, v22, v23);
            });
        }
    }

    private static final ControlMenu CommonControlsBottomBar$lambda$1(MutableState<ControlMenu> mutableState) {
        return (ControlMenu) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1<Function0<Unit>, Unit> CommonControlsBottomBar$lambda$3(State<? extends Function1<? super Function0<Unit>, Unit>> state) {
        return (Function1) state.getValue();
    }

    private static final Unit CommonControlsBottomBar$lambda$4$0$0(MutableState $openMenu$delegate) {
        $openMenu$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    private static final DisposableEffectResult CommonControlsBottomBar$lambda$4$0(final State $notifyControlMenu$delegate, MutableState $openMenu$delegate, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        CommonControlsBottomBar$lambda$3($notifyControlMenu$delegate).invoke(() -> {
            return CommonControlsBottomBar$lambda$4$0$0(r1);
        });
        return new DisposableEffectResult() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonPlayerControlsKt$CommonControlsBottomBar$lambda$4$0$$inlined$onDispose$1
            public final void dispose() {
                CommonPlayerControlsKt.CommonControlsBottomBar$lambda$3($notifyControlMenu$delegate).invoke((Object) null);
            }
        };
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1065404492, startOffset = 24977, endOffset = 25289)
    @Composable
    private static final Unit CommonControlsBottomBar$lambda$5$0(float $controlScale, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1065404492, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar.<anonymous>.<anonymous> (CommonPlayerControls.kt:633)");
            }
            ImageVector aspectRatio = AspectRatioKt.getAspectRatio(Icons.INSTANCE.getDefault());
            String strStringResource = StringResourcesKt.stringResource(String0_commonMainKt.getAction_video_scale(Res.string.INSTANCE), $composer, 0);
            long j = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = Modifier.Companion;
            float arg0$iv = Dimens.INSTANCE.m1874playerFullscreenIconSizechRvn1I($composer, 6);
            IconKt.Icon-ww6aTOc(aspectRatio, strStringResource, SizeKt.size-3ABfNKs(modifier, Dp.constructor-impl((arg0$iv * $controlScale) + 0.0f)), j, $composer, 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 310589073, startOffset = 25431, endOffset = 25731)
    @Composable
    private static final Unit CommonControlsBottomBar$lambda$5$1(float $iconSize, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(310589073, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar.<anonymous>.<anonymous> (CommonPlayerControls.kt:644)");
            }
            IconKt.Icon-ww6aTOc(SwapHorizKt.getSwapHoriz(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_change_server(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, $iconSize), Color.Companion.getWhite-0d7_KjU(), $composer, 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1856394043, startOffset = 25889, endOffset = 26341)
    @Composable
    private static final Unit CommonControlsBottomBar$lambda$5$2(AnimeLanguage $lang, float $controlScale, RowScope $this$TextButton, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1856394043, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar.<anonymous>.<anonymous> (CommonPlayerControls.kt:656)");
            }
            float arg0$iv = Dp.constructor-impl(22.0f);
            float f = Dp.constructor-impl((arg0$iv * $controlScale) + 0.0f);
            float arg0$iv2 = Dp.constructor-impl(14.0f);
            LanguageFlagIconKt.m1014LanguageFlagIconmkeQTyY($lang, null, f, Dp.constructor-impl((arg0$iv2 * $controlScale) + 0.0f), Dp.constructor-impl(2.0f), $composer, 24576, 2);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer, 6);
            String shortName = $lang.getShortName();
            long jM548getPrimaryColor0d7_KjU = $lang.m548getPrimaryColor0d7_KjU();
            long arg0$iv3 = Dimens.INSTANCE.m1876playerLanguageLabelSize5XXgJZs($composer, 6);
            TextUnitKt.checkArithmetic--R2X_6o(arg0$iv3);
            TextKt.Text-Nvy7gAk(shortName, (Modifier) null, jM548getPrimaryColor0d7_KjU, (TextAutoSize) null, TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv3), TextUnit.getValue-impl(arg0$iv3) * $controlScale), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1572864, 0, 262058);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -808528691, startOffset = 26539, endOffset = 27080)
    @Composable
    private static final Unit CommonControlsBottomBar$lambda$5$3(boolean $hasPreviousEpisode, float $iconSize, long $labelSize, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-808528691, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar.<anonymous>.<anonymous> (CommonPlayerControls.kt:672)");
            }
            IconKt.Icon-ww6aTOc(SkipPreviousKt.getSkipPrevious(Icons.Rounded.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_previous_episode(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, $iconSize), $hasPreviousEpisode ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getGray-0d7_KjU(), $composer, 0, 0);
            TextKt.Text-Nvy7gAk("Ant", (Modifier) null, $hasPreviousEpisode ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, $labelSize, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1572870, 0, 262058);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 669056886, startOffset = 27256, endOffset = 27781)
    @Composable
    private static final Unit CommonControlsBottomBar$lambda$5$4(boolean $hasNextEpisode, float $iconSize, long $labelSize, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(669056886, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar.<anonymous>.<anonymous> (CommonPlayerControls.kt:691)");
            }
            IconKt.Icon-ww6aTOc(SkipNextKt.getSkipNext(Icons.Rounded.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_next_episode(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, $iconSize), $hasNextEpisode ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getGray-0d7_KjU(), $composer, 0, 0);
            TextKt.Text-Nvy7gAk("Sgt", (Modifier) null, $hasNextEpisode ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, $labelSize, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1572870, 0, 262058);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit CommonControlsBottomBar$lambda$5$5$0(MutableState $openMenu$delegate, boolean it) {
        $openMenu$delegate.setValue(it ? ControlMenu.SPEED : null);
        return Unit.INSTANCE;
    }

    private static final Unit CommonControlsBottomBar$lambda$5$6$0$0(MutableState $openMenu$delegate) {
        $openMenu$delegate.setValue(ControlMenu.ANIME_4K);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1753696084, startOffset = 28398, endOffset = 28655)
    @Composable
    private static final Unit CommonControlsBottomBar$lambda$5$6$1(String $anime4KLabel, long $labelSize, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1753696084, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar.<anonymous>.<anonymous>.<anonymous> (CommonPlayerControls.kt:719)");
            }
            TextKt.Text-Nvy7gAk($anime4KLabel, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, $labelSize, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1573248, 0, 262058);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit CommonControlsBottomBar$lambda$5$6$2$0(MutableState $openMenu$delegate) {
        $openMenu$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -3011604, startOffset = 28830, endOffset = 29689)
    @Composable
    private static final Unit CommonControlsBottomBar$lambda$5$6$3(List $anime4KOptions, Function1 $onAnime4KSelected, String $anime4KLabel, MutableState $openMenu$delegate, ColumnScope $this$DropdownMenu, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$DropdownMenu, "$this$DropdownMenu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-3011604, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar.<anonymous>.<anonymous>.<anonymous> (CommonPlayerControls.kt:731)");
            }
            Iterator it = $anime4KOptions.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                String key = (String) pair.component1();
                String label = (String) pair.component2();
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(184158261, true, (v3, v4) -> {
                    return CommonControlsBottomBar$lambda$5$6$3$0$0(r2, r3, r4, v3, v4);
                }, $composer, 54);
                boolean invalid$iv = $composer.changed($onAnime4KSelected) | $composer.changed(key);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return CommonControlsBottomBar$lambda$5$6$3$0$1$0(r0, r1, r2);
                    };
                    function2RememberComposableLambda = function2RememberComposableLambda;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                SkikoMenu_skikoKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) obj, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 184158261, startOffset = 28970, endOffset = 29448)
    @Composable
    private static final Unit CommonControlsBottomBar$lambda$5$6$3$0$0(String $label, String $anime4KLabel, String $key, Composer $composer, int $changed) {
        FontWeight bold;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(184158261, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CommonPlayerControls.kt:734)");
            }
            if (StringsKt.contains$default($anime4KLabel, $label, false, 2, (Object) null) || (Intrinsics.areEqual($anime4KLabel, "4K") && Intrinsics.areEqual($key, "OFF"))) {
                bold = FontWeight.Companion.getBold();
            } else {
                bold = FontWeight.Companion.getNormal();
            }
            TextKt.Text-Nvy7gAk($label, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, bold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262078);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit CommonControlsBottomBar$lambda$5$6$3$0$1$0(Function1 $onAnime4KSelected, String $key, MutableState $openMenu$delegate) {
        $onAnime4KSelected.invoke($key);
        $openMenu$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    private static List<Pair<Float, String>> getPlayerSpeedOptions() {
        return playerSpeedOptions;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1044149963, startOffset = 30108, endOffset = 31783)
    @Composable
    /* JADX INFO: renamed from: CommonSpeedSelector-BxJXsLU, reason: not valid java name */
    private static final void m1475CommonSpeedSelectorBxJXsLU(float iconSize, long labelSize, float currentSpeed, Function1<? super Float, Unit> function1, boolean expanded, Function1<? super Boolean, Unit> function2, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Composer $composer2 = $composer.startRestartGroup(1044149963);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(iconSize) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(labelSize) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(currentSpeed) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(expanded) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 131072 : 65536;
        }
        if (!$composer2.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1044149963, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSpeedSelector (CommonPlayerControls.kt:778)");
            }
            Modifier modifier$iv = Modifier.Companion;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            boolean invalid$iv = ($dirty & 458752) == 131072;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return CommonSpeedSelector_BxJXsLU$lambda$0$0$0(r0);
                };
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ButtonKt.TextButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-229913842, true, (v4, v5, v6) -> {
                return CommonSpeedSelector_BxJXsLU$lambda$0$1(r11, r12, r13, r14, v4, v5, v6);
            }, $composer2, 54), $composer2, 805306368, 510);
            boolean z = expanded;
            boolean invalid$iv2 = ($dirty & 458752) == 131072;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object it$iv3 = () -> {
                    return CommonSpeedSelector_BxJXsLU$lambda$0$2$0(r0);
                };
                z = z;
                $composer2.updateRememberedValue(it$iv3);
                obj2 = it$iv3;
            } else {
                obj2 = it$iv2;
            }
            SkikoMenu_skikoKt.DropdownMenu-IlH_yew(z, (Function0) obj2, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-735968394, true, (v3, v4, v5) -> {
                return CommonSpeedSelector_BxJXsLU$lambda$0$3(r13, r14, r15, v3, v4, v5);
            }, $composer2, 54), $composer2, 14 & ($dirty >> 12), 48, 2044);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return CommonSpeedSelector_BxJXsLU$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final Unit CommonSpeedSelector_BxJXsLU$lambda$0$0$0(Function1 $onExpandedChange) {
        $onExpandedChange.invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x009e  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -229913842, startOffset = 30373, endOffset = 30909)
    @Composable
    private static final Unit CommonSpeedSelector_BxJXsLU$lambda$0$1(float $iconSize, float $currentSpeed, boolean $expanded, long $labelSize, RowScope $this$TextButton, Composer $composer, int $changed) {
        long j;
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-229913842, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSpeedSelector.<anonymous>.<anonymous> (CommonPlayerControls.kt:781)");
            }
            IconKt.Icon-ww6aTOc(SlowMotionVideoKt.getSlowMotionVideo(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_speed(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, $iconSize), Color.Companion.getWhite-0d7_KjU(), $composer, 3072, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer, 6);
            String str = $currentSpeed + "x";
            if ($expanded) {
                $composer.startReplaceGroup(-1903855691);
                long j2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU();
                $composer.endReplaceGroup();
                j = j2;
            } else {
                if ($currentSpeed == 1.0f) {
                    $composer.startReplaceGroup(-1903855085);
                    $composer.endReplaceGroup();
                    j = Color.Companion.getWhite-0d7_KjU();
                } else {
                    $composer.startReplaceGroup(-1903855691);
                    long j3 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU();
                    $composer.endReplaceGroup();
                    j = j3;
                }
            }
            TextKt.Text-Nvy7gAk(str, (Modifier) null, j, (TextAutoSize) null, $labelSize, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262122);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit CommonSpeedSelector_BxJXsLU$lambda$0$2$0(Function1 $onExpandedChange) {
        $onExpandedChange.invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -735968394, startOffset = 31036, endOffset = 31775)
    @Composable
    private static final Unit CommonSpeedSelector_BxJXsLU$lambda$0$3(float $currentSpeed, Function1 $onSpeedChanged, Function1 $onExpandedChange, ColumnScope $this$DropdownMenu, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter($this$DropdownMenu, "$this$DropdownMenu");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-735968394, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSpeedSelector.<anonymous>.<anonymous> (CommonPlayerControls.kt:799)");
            }
            Iterator<T> it = playerSpeedOptions.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                float speed = ((Number) pair.component1()).floatValue();
                String description = (String) pair.component2();
                boolean isSelected = speed == $currentSpeed;
                Modifier modifier = Modifier.Companion;
                boolean z = false;
                boolean invalid$iv = $composer.changed(isSelected);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object it$iv2 = (v1) -> {
                        return CommonSpeedSelector_BxJXsLU$lambda$0$3$0$0$0(r0, v1);
                    };
                    modifier = modifier;
                    z = false;
                    $composer.updateRememberedValue(it$iv2);
                    obj = it$iv2;
                } else {
                    obj = it$iv;
                }
                Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifier, z, (Function1) obj, 1, (Object) null);
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1131711475, true, (v3, v4) -> {
                    return CommonSpeedSelector_BxJXsLU$lambda$0$3$0$1(r2, r3, r4, v3, v4);
                }, $composer, 54);
                boolean invalid$iv2 = $composer.changed($onSpeedChanged) | $composer.changed(speed) | $composer.changed($onExpandedChange);
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return CommonSpeedSelector_BxJXsLU$lambda$0$3$0$2$0(r0, r1, r2);
                    };
                    function2RememberComposableLambda = function2RememberComposableLambda;
                    $composer.updateRememberedValue(value$iv);
                    obj2 = value$iv;
                } else {
                    obj2 = it$iv3;
                }
                SkikoMenu_skikoKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) obj2, modifierSemantics$default, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 504);
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit CommonSpeedSelector_BxJXsLU$lambda$0$3$0$0$0(boolean $isSelected, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setSelected($this$semantics, $isSelected);
        return Unit.INSTANCE;
    }

    private static final Unit CommonSpeedSelector_BxJXsLU$lambda$0$3$0$2$0(Function1 $onSpeedChanged, float $speed, Function1 $onExpandedChange) {
        $onSpeedChanged.invoke(Float.valueOf($speed));
        $onExpandedChange.invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1131711475, startOffset = 31296, endOffset = 31583)
    @Composable
    private static final Unit CommonSpeedSelector_BxJXsLU$lambda$0$3$0$1(float $speed, boolean $isSelected, String $description, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1131711475, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSpeedSelector.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CommonPlayerControls.kt:804)");
            }
            Modifier modifier$iv = Modifier.Companion;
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
            TextKt.Text-Nvy7gAk($speed + "x", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, $isSelected ? FontWeight.Companion.getBold() : FontWeight.Companion.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262078);
            TextKt.Text-Nvy7gAk($description, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall(), $composer, 0, 0, 131070);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 86191024, startOffset = 9796, endOffset = 11383)
    @Composable
    private static final Unit CommonPlayerControls_EMQ2aAM$lambda$5$0(boolean $desktop, String $animeName, int $episodeNumber, ResolvedServer $currentServer, String $selectedLanguage, Function0 $onNavigateBack, Function0 $onToggleControlsLock, Function0 $onCastClick, float $controlScale, float $headerInset, PlaybackState $playbackState, Function0 $onPlay, Function0 $onPause, Function1 $onSeekTo, Function1 $onSeekBy, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(86191024, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonPlayerControls.<anonymous>.<anonymous> (CommonPlayerControls.kt:225)");
            }
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null).then($desktop ? DrawModifierKt.drawWithCache(Modifier.Companion, CommonPlayerControlsKt::playerEdgeShading$lambda$0) : BackgroundKt.background-bw27NRU$default(Modifier.Companion, Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null));
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope $this$CommonPlayerControls_EMQ2aAM_u24lambda_u245_u240_u240 = BoxScopeInstance.INSTANCE;
            CommonControlsTopBar($animeName, $episodeNumber, $currentServer != null ? $currentServer.getServerName() : null, $selectedLanguage, $onNavigateBack, $onToggleControlsLock, $onCastClick, $controlScale, PaddingKt.padding-qDBjuR0$default($this$CommonPlayerControls_EMQ2aAM_u24lambda_u245_u240_u240.align(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Alignment.Companion.getTopCenter()), 0.0f, $headerInset, 0.0f, 0.0f, 13, (Object) null), $composer, 0, 0);
            CommonControlsCenter($playbackState, $onPlay, $onPause, $onSeekTo, $this$CommonPlayerControls_EMQ2aAM_u24lambda_u245_u240_u240.align(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Alignment.Companion.getCenter()), $onSeekBy, $desktop, $controlScale, $composer, PlaybackState.$stable, 0);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit CommonPlayerControls_EMQ2aAM$lambda$5$1$0$0(Function1 $onSeekTo, PlaybackState $playbackState) {
        long positionMs = $playbackState.getPositionMs();
        long durationMs = $playbackState.getDurationMs();
        long j = positionMs + 85000;
        $onSeekTo.invoke(Long.valueOf(durationMs > 0 ? RangesKt.coerceAtMost(j, durationMs) : j));
        return Unit.INSTANCE;
    }
}
