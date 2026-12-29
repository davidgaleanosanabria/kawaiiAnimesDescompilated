/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.AnimatedVisibilityKt
 *  androidx.compose.animation.AnimatedVisibilityScope
 *  androidx.compose.animation.EnterExitTransitionKt
 *  androidx.compose.animation.EnterTransition
 *  androidx.compose.animation.ExitTransition
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderStroke
 *  androidx.compose.foundation.BorderStrokeKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.FocusInteractionKt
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
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$AutoMirrored$Rounded
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.automirrored.rounded.RedoKt
 *  androidx.compose.material.icons.filled.AspectRatioKt
 *  androidx.compose.material.icons.filled.LockOpenKt
 *  androidx.compose.material.icons.filled.SlowMotionVideoKt
 *  androidx.compose.material.icons.filled.SwapHorizKt
 *  androidx.compose.material.icons.rounded.CastKt
 *  androidx.compose.material.icons.rounded.Forward10Kt
 *  androidx.compose.material.icons.rounded.PauseKt
 *  androidx.compose.material.icons.rounded.PlayArrowKt
 *  androidx.compose.material.icons.rounded.Replay10Kt
 *  androidx.compose.material.icons.rounded.ReplayKt
 *  androidx.compose.material.icons.rounded.SkipNextKt
 *  androidx.compose.material.icons.rounded.SkipPreviousKt
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.IconButtonKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.SkikoMenu_skikoKt
 *  androidx.compose.material3.SurfaceKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.DisposableEffectResult
 *  androidx.compose.runtime.DisposableEffectScope
 *  androidx.compose.runtime.EffectsKt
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
 *  androidx.compose.ui.draw.CacheDrawScope
 *  androidx.compose.ui.draw.DrawModifierKt
 *  androidx.compose.ui.draw.DrawResult
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.geometry.Size
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.drawscope.DrawScope
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.semantics.SemanticsModifierKt
 *  androidx.compose.ui.semantics.SemanticsPropertiesKt
 *  androidx.compose.ui.semantics.SemanticsPropertyReceiver
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnit
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SkikoMenu_skikoKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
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
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlaybackState;
import com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$CommonPlayerControlsKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.ControlMenu;
import com.darkdeveloper.kawaiianimes.ui.player.screen.HoldPlaybackSpeedKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooterKt;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.ResolvedServer;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.VideoScaleMode;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u008e\u0001\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001\u001a?\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\r\u001a\u0092\u0005\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u001e2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060)2\b\b\u0002\u00102\u001a\u00020\f2\b\b\u0002\u00103\u001a\u00020\n2\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00162\u001c\b\u0002\u00107\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001608\u0018\u00010\u001e2\u0016\b\u0002\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010)2\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\u001c\b\u0002\u0010;\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\u0004\u0012\u00020\u00060)2\u0014\b\u0002\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060)2\b\b\u0002\u0010=\u001a\u00020>2\b\b\u0002\u0010?\u001a\u00020\n2\u0016\b\u0002\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010)2\u0016\b\u0002\u0010A\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010)2\u0014\b\u0002\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\n0)2\u0015\b\u0002\u0010C\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u00a2\u0006\u0002\b\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010D\u001a\u00020E2\b\b\u0002\u0010F\u001a\u00020EH\u0007b\u0002\b\u000eb\f\bI\u0012\b\bJ\u0012\u0004\b\b(K\u00a2\u0006\u0004\bG\u0010H\u001a\f\u0010L\u001a\u00020>*\u00020>H\u0002\u001aM\u0010M\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\n2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010=\u001a\u00020>H\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010O\u001a\u007f\u0010P\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010Q\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001f\u001a\u00020\u00162\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010=\u001a\u00020>H\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010R\u001a\u0087\u0001\u0010S\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060)2\b\b\u0002\u0010=\u001a\u00020>2\u0014\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010)2\u0006\u0010?\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010T\u001a\u00ad\u0002\u0010U\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020$2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060)2\u0006\u00102\u001a\u00020\f2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00162\u001c\b\u0002\u00107\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001608\u0018\u00010\u001e2\u0016\b\u0002\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010)2\u001a\u0010;\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\u0004\u0012\u00020\u00060)2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010=\u001a\u00020>H\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010V\u001ai\u0010Z\u001a\u00020\u00062\u0006\u0010[\u001a\u00020E2\u0006\u0010\\\u001a\u00020]2\u0006\u00102\u001a\u00020\f2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060)2\u0006\u0010^\u001a\u00020\n2\u0012\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060)H\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0004\b`\u0010a\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"&\u0010W\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0016080\u001eX\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bX\u0010Y\u00a8\u0006b\u00b2\u0006\n\u0010c\u001a\u00020\nX\u008a\u0084\u0002\u00b2\u0006\f\u0010d\u001a\u0004\u0018\u00010eX\u008a\u008e\u0002\u00b2\u0006\u001e\u0010f\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\u0004\u0012\u00020\u00060)X\u008a\u0084\u0002"}, d2={"INTRO_OUTRO_SKIP_SECONDS", "", "introOutroSkipTarget", "positionMs", "durationMs", "PlayerSkipIntroOutroButton", "", "onClick", "Lkotlin/Function0;", "enabled", "", "controlScale", "", "(Lkotlin/jvm/functions/Function0;ZFLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "CommonPlayerControls", "playbackState", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;", "animeName", "", "episodeNumber", "", "isVisible", "isControlsLocked", "currentServer", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;", "availableServers", "", "selectedLanguage", "availableLanguages", "hasNextEpisode", "hasPreviousEpisode", "videoScaleMode", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode;", "onToggleVisibility", "onPlay", "onPause", "onSeekTo", "Lkotlin/Function1;", "onNavigateBack", "onNextEpisode", "onPreviousEpisode", "onShowServerList", "onShowLanguageList", "onVideoScaleToggle", "onToggleControlsLock", "onSpeedChanged", "currentSpeed", "speedBoostEnabled", "onSpeedBoostStart", "onSpeedBoostEnd", "anime4KLabel", "anime4KOptions", "Lkotlin/Pair;", "onAnime4KSelected", "onCastClick", "onControlMenuChanged", "onScrubbingChanged", "modifier", "Landroidx/compose/ui/Modifier;", "desktop", "onSeekBy", "onSideSeek", "canChainSideSeek", "countdown", "headerInset", "Landroidx/compose/ui/unit/Dp;", "footerLift", "CommonPlayerControls-EMQ2aAM", "(Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;Ljava/lang/String;IZZLcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;Ljava/util/List;Ljava/lang/String;Ljava/util/List;ZZLcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;FZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;FFFLandroidx/compose/runtime/Composer;IIIIIII)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[_]]", "playerEdgeShading", "CommonLockedOverlay", "onUnlock", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "CommonControlsTopBar", "serverName", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "CommonControlsCenter", "(Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;ZFLandroidx/compose/runtime/Composer;II)V", "CommonControlsBottomBar", "(ZZLcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;FLjava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V", "playerSpeedOptions", "getPlayerSpeedOptions", "()Ljava/util/List;", "CommonSpeedSelector", "iconSize", "labelSize", "Landroidx/compose/ui/unit/TextUnit;", "expanded", "onExpandedChange", "CommonSpeedSelector-BxJXsLU", "(FJFLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "focused", "openMenu", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/ControlMenu;", "notifyControlMenu"})
@SourceDebugExtension(value={"SMAP\nCommonPlayerControls.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonPlayerControls.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonPlayerControlsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 TextUnit.kt\nandroidx/compose/ui/unit/TextUnit\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 14 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 15 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 16 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 17 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 18 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 19 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,819:1\n1047#2,6:820\n1047#2,6:830\n1047#2,6:836\n1047#2,6:842\n1047#2,6:850\n1047#2,6:856\n1047#2,6:902\n1047#2,6:908\n1047#2,6:914\n1047#2,6:920\n1047#2,6:1213\n1047#2,6:1223\n1047#2,6:1231\n1047#2,6:1246\n1047#2,6:1252\n1047#2,6:1286\n1047#2,6:1325\n1047#2,6:1331\n1047#2,6:1378\n1047#2,6:1384\n1047#2,6:1490\n1047#2,6:1538\n1047#2,6:1584\n1047#2,6:1590\n142#3:826\n142#3:827\n142#3:828\n142#3:829\n142#3:848\n142#3:849\n142#3:894\n142#3:896\n142#3:961\n142#3:1066\n142#3:1099\n142#3:1133\n142#3:1134\n142#3:1219\n142#3:1221\n142#3:1229\n142#3:1237\n142#3:1399\n142#3:1401\n142#3:1402\n142#3:1432\n142#3:1496\n142#3:1532\n142#3:1534\n142#3:1545\n70#4:862\n67#4,9:863\n77#4:901\n70#4:926\n68#4,8:927\n77#4:960\n70#4:1292\n66#4,10:1293\n77#4:1340\n70#4:1345\n66#4,10:1346\n77#4:1393\n70#4:1454\n67#4,9:1455\n77#4:1489\n81#5,6:872\n88#5,6:887\n96#5:900\n81#5,6:935\n88#5,6:950\n96#5:959\n81#5,6:972\n88#5,6:987\n81#5,6:1004\n88#5,6:1019\n81#5,6:1036\n88#5,6:1051\n96#5:1060\n96#5:1064\n81#5,6:1077\n88#5,6:1092\n81#5,6:1111\n88#5,6:1126\n96#5:1137\n96#5:1141\n81#5,6:1153\n88#5,6:1168\n96#5:1177\n96#5:1181\n81#5,6:1191\n88#5,6:1206\n96#5:1241\n81#5,6:1264\n88#5,6:1279\n81#5,6:1303\n88#5,6:1318\n96#5:1339\n96#5:1343\n81#5,6:1356\n88#5,6:1371\n96#5:1392\n81#5,6:1410\n88#5,6:1425\n96#5:1452\n81#5,6:1464\n88#5,6:1479\n96#5:1488\n81#5,6:1557\n88#5,6:1572\n96#5:1581\n402#6,9:878\n411#6:893\n412#6,2:898\n402#6,9:941\n411#6,3:956\n402#6,9:978\n411#6:993\n402#6,9:1010\n411#6:1025\n402#6,9:1042\n411#6,3:1057\n412#6,2:1062\n402#6,9:1083\n411#6:1098\n402#6,9:1117\n411#6:1132\n412#6,2:1135\n412#6,2:1139\n402#6,9:1159\n411#6,3:1174\n412#6,2:1179\n402#6,9:1197\n411#6:1212\n412#6,2:1239\n402#6,9:1270\n411#6:1285\n402#6,9:1309\n411#6:1324\n412#6,2:1337\n412#6,2:1341\n402#6,9:1362\n411#6:1377\n412#6,2:1390\n402#6,9:1416\n411#6:1431\n412#6,2:1450\n402#6,9:1470\n411#6,3:1485\n402#6,9:1563\n411#6,3:1578\n82#7:895\n61#7:897\n82#7:1143\n82#7:1183\n82#7:1184\n61#7:1220\n61#7:1222\n61#7:1230\n61#7:1238\n82#7:1243\n82#7:1400\n82#7:1403\n82#7:1433\n82#7:1531\n82#7:1533\n87#8:962\n84#8,9:963\n87#8:1026\n84#8,9:1027\n94#8:1061\n94#8:1182\n87#8:1546\n83#8,10:1547\n94#8:1582\n99#9:994\n96#9,9:995\n106#9:1065\n99#9:1067\n96#9,9:1068\n99#9:1100\n95#9,10:1101\n106#9:1138\n106#9:1142\n99#9:1144\n97#9,8:1145\n106#9:1178\n99#9,6:1185\n106#9:1242\n99#9,6:1258\n106#9:1344\n99#9,6:1404\n106#9:1453\n152#10,2:1244\n152#10,2:1440\n152#10,2:1448\n152#10,2:1535\n85#11:1394\n85#11:1395\n117#11,2:1396\n85#11:1398\n254#12,6:1434\n254#12,6:1442\n57#13:1497\n57#13:1508\n61#13:1511\n61#13:1517\n61#13:1520\n61#13:1523\n60#14:1498\n53#14,3:1501\n53#14,3:1505\n60#14:1509\n70#14:1512\n53#14,3:1514\n70#14:1518\n70#14:1521\n70#14:1524\n23#15:1499\n23#15:1510\n23#15:1519\n23#15:1522\n23#15:1525\n33#16:1500\n33#16:1513\n30#17:1504\n237#18,5:1526\n2199#19:1537\n2200#19:1544\n2199#19:1583\n2200#19:1596\n*S KotlinDebug\n*F\n+ 1 CommonPlayerControls.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonPlayerControlsKt\n*L\n94#1:820,6\n186#1:830,6\n187#1:836,6\n192#1:842,6\n208#1:850,6\n210#1:856,6\n352#1:902,6\n356#1:908,6\n355#1:914,6\n354#1:920,6\n528#1:1213,6\n559#1:1223,6\n574#1:1231,6\n618#1:1246,6\n621#1:1252,6\n713#1:1286,6\n719#1:1325,6\n730#1:1331,6\n781#1:1378,6\n798#1:1384,6\n271#1:1490,6\n744#1:1538,6\n803#1:1584,6\n810#1:1590,6\n99#1:826\n100#1:827\n103#1:828\n104#1:829\n195#1:848\n196#1:849\n276#1:894\n280#1:896\n411#1:961\n448#1:1066\n458#1:1099\n467#1:1133\n468#1:1134\n529#1:1219\n548#1:1221\n560#1:1229\n575#1:1237\n109#1:1399\n110#1:1401\n112#1:1402\n118#1:1432\n294#1:1496\n657#1:1532\n658#1:1534\n788#1:1545\n199#1:862\n199#1:863,9\n199#1:901\n348#1:926\n348#1:927,8\n348#1:960\n718#1:1292\n718#1:1293,10\n718#1:1340\n780#1:1345\n780#1:1346,10\n780#1:1393\n226#1:1454\n226#1:1455,9\n226#1:1489\n199#1:872,6\n199#1:887,6\n199#1:900\n348#1:935,6\n348#1:950,6\n348#1:959\n411#1:972,6\n411#1:987,6\n412#1:1004,6\n412#1:1019,6\n424#1:1036,6\n424#1:1051,6\n424#1:1060\n412#1:1064\n445#1:1077,6\n445#1:1092,6\n460#1:1111,6\n460#1:1126,6\n460#1:1137\n445#1:1141\n479#1:1153,6\n479#1:1168,6\n479#1:1177\n411#1:1181\n521#1:1191,6\n521#1:1206,6\n521#1:1241\n627#1:1264,6\n627#1:1279,6\n718#1:1303,6\n718#1:1318,6\n718#1:1339\n627#1:1343\n780#1:1356,6\n780#1:1371,6\n780#1:1392\n107#1:1410,6\n107#1:1425,6\n107#1:1452\n226#1:1464,6\n226#1:1479,6\n226#1:1488\n805#1:1557,6\n805#1:1572,6\n805#1:1581\n199#1:878,9\n199#1:893\n199#1:898,2\n348#1:941,9\n348#1:956,3\n411#1:978,9\n411#1:993\n412#1:1010,9\n412#1:1025\n424#1:1042,9\n424#1:1057,3\n412#1:1062,2\n445#1:1083,9\n445#1:1098\n460#1:1117,9\n460#1:1132\n460#1:1135,2\n445#1:1139,2\n479#1:1159,9\n479#1:1174,3\n411#1:1179,2\n521#1:1197,9\n521#1:1212\n521#1:1239,2\n627#1:1270,9\n627#1:1285\n718#1:1309,9\n718#1:1324\n718#1:1337,2\n627#1:1341,2\n780#1:1362,9\n780#1:1377\n780#1:1390,2\n107#1:1416,9\n107#1:1431\n107#1:1450,2\n226#1:1470,9\n226#1:1485,3\n805#1:1563,9\n805#1:1578,3\n276#1:895\n280#1:897\n478#1:1143\n518#1:1183\n519#1:1184\n529#1:1220\n548#1:1222\n560#1:1230\n575#1:1238\n615#1:1243\n109#1:1400\n112#1:1403\n118#1:1433\n638#1:1531\n657#1:1533\n411#1:962\n411#1:963,9\n424#1:1026\n424#1:1027,9\n424#1:1061\n411#1:1182\n805#1:1546\n805#1:1547,10\n805#1:1582\n412#1:994\n412#1:995,9\n412#1:1065\n445#1:1067\n445#1:1068,9\n460#1:1100\n460#1:1101,10\n460#1:1138\n445#1:1142\n479#1:1144\n479#1:1145,8\n479#1:1178\n521#1:1185,6\n521#1:1242\n627#1:1258,6\n627#1:1344\n107#1:1404,6\n107#1:1453\n616#1:1244,2\n124#1:1440,2\n131#1:1448,2\n662#1:1535,2\n95#1:1394\n618#1:1395\n618#1:1396,2\n619#1:1398\n124#1:1434,6\n131#1:1442,6\n331#1:1497\n332#1:1508\n332#1:1511\n323#1:1517\n324#1:1520\n328#1:1523\n331#1:1498\n331#1:1501,3\n332#1:1505,3\n332#1:1509\n332#1:1512\n332#1:1514,3\n323#1:1518\n324#1:1521\n328#1:1524\n331#1:1499\n332#1:1510\n323#1:1519\n324#1:1522\n328#1:1525\n331#1:1500\n332#1:1513\n332#1:1504\n623#1:1526,5\n732#1:1537\n732#1:1544\n800#1:1583\n800#1:1596\n*E\n"})
public final class CommonPlayerControlsKt {
    private static final long INTRO_OUTRO_SKIP_SECONDS = 85L;
    private static final List<Pair<Float, String>> playerSpeedOptions;

    /*
     * WARNING - void declaration
     */
    private static long introOutroSkipTarget(long positionMs, long durationMs) {
        long targetMs = positionMs + 85000L;
        if (durationMs > 0L) {
            void var2_1;
            return RangesKt.coerceAtMost((long)targetMs, (long)var2_1);
        }
        return targetMs;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1437906986, startOffset=4451, endOffset=6385)
    private static void PlayerSkipIntroOutroButton(Function0<Unit> onClick, boolean enabled, float controlScale, Composer $composer, int $changed, int n) {
        void var3_3;
        int $dirty;
        block16: {
            int n2;
            int n3;
            block15: {
                block14: {
                    Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                    $composer = $composer.startRestartGroup(1437906986);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changedInstance(onClick) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(enabled) ? 32 : 16;
                    }
                    if ((n & 4) == 0) break block14;
                    n3 = $dirty;
                    n2 = 384;
                    break block15;
                }
                if (($changed & 0x180) != 0) break block16;
                n3 = $dirty;
                n2 = $composer.changed(controlScale) ? 256 : 128;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            MutableInteractionSource mutableInteractionSource;
            Object object;
            Composer $this$cache$iv;
            Object it$iv;
            if ((n & 4) != 0) {
                controlScale = 1.0f;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1437906986, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerSkipIntroOutroButton (CommonPlayerControls.kt:92)");
            }
            if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableInteractionSource value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            MutableInteractionSource interactionSource = mutableInteractionSource = (MutableInteractionSource)object;
            State focused$delegate = FocusInteractionKt.collectIsFocusedAsState((InteractionSource)((InteractionSource)mutableInteractionSource), (Composer)$composer, (int)6);
            Modifier modifier = controlScale < 1.0f ? SizeKt.heightIn-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)Dp.constructor-impl((float)40.0f), (int)1, null) : (Modifier)Modifier.Companion;
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f));
            long l = CommonPlayerControlsKt.PlayerSkipIntroOutroButton$lambda$1((State<Boolean>)focused$delegate) ? ColorKt.Color((long)4113707574L) : ColorKt.Color((long)3860930853L);
            long l2 = Color.Companion.getWhite-0d7_KjU();
            mutableInteractionSource = CommonPlayerControlsKt.PlayerSkipIntroOutroButton$lambda$1((State<Boolean>)focused$delegate) ? BorderStrokeKt.BorderStroke-cXLIe8U((float)Dp.constructor-impl((float)2.0f), (long)Color.Companion.getWhite-0d7_KjU()) : BorderStrokeKt.BorderStroke-cXLIe8U((float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.45f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            SurfaceKt.Surface-o_FOJdg(onClick, (Modifier)modifier, (boolean)enabled, (Shape)((Shape)roundedCornerShape), (long)l, (long)l2, (float)0.0f, (float)0.0f, (BorderStroke)mutableInteractionSource, (MutableInteractionSource)interactionSource, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)510907263, (boolean)true, (arg_0, arg_1) -> CommonPlayerControlsKt.PlayerSkipIntroOutroButton$lambda$2(controlScale, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)(0x30030000 | 0xE & $dirty | 0x380 & $dirty << 3), (int)6, (int)192);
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
            Function0<Unit> function0;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CommonPlayerControlsKt.PlayerSkipIntroOutroButton$lambda$3(function0, (boolean)var1_1, (float)var2_2, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[_]]")
    @FunctionKeyMeta(key=755524946, startOffset=7103, endOffset=13810)
    public static final void CommonPlayerControls-EMQ2aAM(PlaybackState playbackState, String animeName, int episodeNumber, boolean isVisible, boolean isControlsLocked, ResolvedServer currentServer, List<ResolvedServer> availableServers, String selectedLanguage, List<String> availableLanguages, boolean hasNextEpisode, boolean hasPreviousEpisode, VideoScaleMode videoScaleMode, Function0<Unit> onToggleVisibility, Function0<Unit> onPlay, Function0<Unit> onPause, Function1<? super Long, Unit> onSeekTo, Function0<Unit> onNavigateBack, Function0<Unit> onNextEpisode, Function0<Unit> onPreviousEpisode, Function0<Unit> onShowServerList, Function0<Unit> onShowLanguageList, Function0<Unit> onVideoScaleToggle, Function0<Unit> onToggleControlsLock, Function1<? super Float, Unit> onSpeedChanged, float currentSpeed, boolean speedBoostEnabled, Function0<Unit> onSpeedBoostStart, Function0<Unit> onSpeedBoostEnd, String anime4KLabel, List<Pair<String, String>> anime4KOptions, Function1<? super String, Unit> onAnime4KSelected, Function0<Unit> onCastClick, Function1<? super Function0<Unit>, Unit> onControlMenuChanged, Function1<? super Boolean, Unit> onScrubbingChanged, Modifier modifier, boolean desktop, Function1<? super Long, Unit> onSeekBy, Function1<? super Long, Unit> onSideSeek, Function1<? super Long, Boolean> canChainSideSeek, Function2<? super Composer, ? super Integer, Unit> countdown, float controlScale, float headerInset, float footerLift, Composer $composer, int $changed, int $changed1, int $changed2, int $changed3, int $changed4, int n, int n2) {
        int $dirty4;
        int $dirty3;
        int $dirty2;
        int $dirty1;
        int $dirty;
        block201: {
            int n3;
            int n4;
            block200: {
                block199: {
                    block198: {
                        int n5;
                        int n6;
                        block197: {
                            block196: {
                                block195: {
                                    int n7;
                                    int n8;
                                    block194: {
                                        block193: {
                                            block192: {
                                                int n9;
                                                int n10;
                                                block191: {
                                                    block190: {
                                                        block189: {
                                                            int n11;
                                                            int n12;
                                                            block188: {
                                                                block187: {
                                                                    block186: {
                                                                        int n13;
                                                                        int n14;
                                                                        block185: {
                                                                            block184: {
                                                                                block183: {
                                                                                    int n15;
                                                                                    int n16;
                                                                                    block182: {
                                                                                        block181: {
                                                                                            block180: {
                                                                                                int n17;
                                                                                                int n18;
                                                                                                block179: {
                                                                                                    block178: {
                                                                                                        block177: {
                                                                                                            int n19;
                                                                                                            int n20;
                                                                                                            block176: {
                                                                                                                block175: {
                                                                                                                    block174: {
                                                                                                                        int n21;
                                                                                                                        int n22;
                                                                                                                        block173: {
                                                                                                                            block172: {
                                                                                                                                block171: {
                                                                                                                                    int n23;
                                                                                                                                    int n24;
                                                                                                                                    block170: {
                                                                                                                                        block169: {
                                                                                                                                            block168: {
                                                                                                                                                int n25;
                                                                                                                                                int n26;
                                                                                                                                                block167: {
                                                                                                                                                    block166: {
                                                                                                                                                        block165: {
                                                                                                                                                            int n27;
                                                                                                                                                            int n28;
                                                                                                                                                            block164: {
                                                                                                                                                                block163: {
                                                                                                                                                                    block162: {
                                                                                                                                                                        int n29;
                                                                                                                                                                        int n30;
                                                                                                                                                                        block161: {
                                                                                                                                                                            block160: {
                                                                                                                                                                                block159: {
                                                                                                                                                                                    int n31;
                                                                                                                                                                                    int n32;
                                                                                                                                                                                    block158: {
                                                                                                                                                                                        block157: {
                                                                                                                                                                                            block156: {
                                                                                                                                                                                                int n33;
                                                                                                                                                                                                int n34;
                                                                                                                                                                                                block155: {
                                                                                                                                                                                                    block154: {
                                                                                                                                                                                                        block153: {
                                                                                                                                                                                                            int n35;
                                                                                                                                                                                                            int n36;
                                                                                                                                                                                                            block152: {
                                                                                                                                                                                                                block151: {
                                                                                                                                                                                                                    block150: {
                                                                                                                                                                                                                        int n37;
                                                                                                                                                                                                                        int n38;
                                                                                                                                                                                                                        block149: {
                                                                                                                                                                                                                            block148: {
                                                                                                                                                                                                                                block147: {
                                                                                                                                                                                                                                    int n39;
                                                                                                                                                                                                                                    int n40;
                                                                                                                                                                                                                                    block146: {
                                                                                                                                                                                                                                        block145: {
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter((Object)playbackState, (String)"playbackState");
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter(availableServers, (String)"availableServers");
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter((Object)selectedLanguage, (String)"selectedLanguage");
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter(availableLanguages, (String)"availableLanguages");
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter((Object)((Object)videoScaleMode), (String)"videoScaleMode");
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter(onToggleVisibility, (String)"onToggleVisibility");
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter(onPlay, (String)"onPlay");
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter(onPause, (String)"onPause");
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter(onSeekTo, (String)"onSeekTo");
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter(onNavigateBack, (String)"onNavigateBack");
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter(onNextEpisode, (String)"onNextEpisode");
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter(onPreviousEpisode, (String)"onPreviousEpisode");
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter(onShowServerList, (String)"onShowServerList");
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter(onShowLanguageList, (String)"onShowLanguageList");
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter(onVideoScaleToggle, (String)"onVideoScaleToggle");
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter(onToggleControlsLock, (String)"onToggleControlsLock");
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter(onSpeedChanged, (String)"onSpeedChanged");
                                                                                                                                                                                                                                            $composer = $composer.startRestartGroup(755524946);
                                                                                                                                                                                                                                            $dirty = $changed;
                                                                                                                                                                                                                                            $dirty1 = $changed1;
                                                                                                                                                                                                                                            $dirty2 = $changed2;
                                                                                                                                                                                                                                            $dirty3 = $changed3;
                                                                                                                                                                                                                                            $dirty4 = $changed4;
                                                                                                                                                                                                                                            if (($changed & 6) == 0) {
                                                                                                                                                                                                                                                $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)playbackState) : $composer.changedInstance((Object)playbackState)) ? 4 : 2;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed & 0x30) == 0) {
                                                                                                                                                                                                                                                $dirty |= $composer.changed((Object)animeName) ? 32 : 16;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed & 0x180) == 0) {
                                                                                                                                                                                                                                                $dirty |= $composer.changed(episodeNumber) ? 256 : 128;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed & 0xC00) == 0) {
                                                                                                                                                                                                                                                $dirty |= $composer.changed(isVisible) ? 2048 : 1024;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed & 0x6000) == 0) {
                                                                                                                                                                                                                                                $dirty |= $composer.changed(isControlsLocked) ? 16384 : 8192;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed & 0x30000) == 0) {
                                                                                                                                                                                                                                                $dirty |= (($changed & 0x40000) == 0 ? $composer.changed((Object)currentServer) : $composer.changedInstance((Object)currentServer)) ? 131072 : 65536;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed & 0x180000) == 0) {
                                                                                                                                                                                                                                                $dirty |= (($changed & 0x200000) == 0 ? $composer.changed(availableServers) : $composer.changedInstance(availableServers)) ? 0x100000 : 524288;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed & 0xC00000) == 0) {
                                                                                                                                                                                                                                                $dirty |= $composer.changed((Object)selectedLanguage) ? 0x800000 : 0x400000;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed & 0x6000000) == 0) {
                                                                                                                                                                                                                                                $dirty |= (($changed & 0x8000000) == 0 ? $composer.changed(availableLanguages) : $composer.changedInstance(availableLanguages)) ? 0x4000000 : 0x2000000;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed & 0x30000000) == 0) {
                                                                                                                                                                                                                                                $dirty |= $composer.changed(hasNextEpisode) ? 0x20000000 : 0x10000000;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed1 & 6) == 0) {
                                                                                                                                                                                                                                                $dirty1 |= $composer.changed(hasPreviousEpisode) ? 4 : 2;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed1 & 0x30) == 0) {
                                                                                                                                                                                                                                                $dirty1 |= $composer.changed(((Enum)videoScaleMode).ordinal()) ? 32 : 16;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed1 & 0x180) == 0) {
                                                                                                                                                                                                                                                $dirty1 |= $composer.changedInstance(onToggleVisibility) ? 256 : 128;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed1 & 0xC00) == 0) {
                                                                                                                                                                                                                                                $dirty1 |= $composer.changedInstance(onPlay) ? 2048 : 1024;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed1 & 0x6000) == 0) {
                                                                                                                                                                                                                                                $dirty1 |= $composer.changedInstance(onPause) ? 16384 : 8192;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed1 & 0x30000) == 0) {
                                                                                                                                                                                                                                                $dirty1 |= $composer.changedInstance(onSeekTo) ? 131072 : 65536;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed1 & 0x180000) == 0) {
                                                                                                                                                                                                                                                $dirty1 |= $composer.changedInstance(onNavigateBack) ? 0x100000 : 524288;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed1 & 0xC00000) == 0) {
                                                                                                                                                                                                                                                $dirty1 |= $composer.changedInstance(onNextEpisode) ? 0x800000 : 0x400000;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed1 & 0x6000000) == 0) {
                                                                                                                                                                                                                                                $dirty1 |= $composer.changedInstance(onPreviousEpisode) ? 0x4000000 : 0x2000000;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed1 & 0x30000000) == 0) {
                                                                                                                                                                                                                                                $dirty1 |= $composer.changedInstance(onShowServerList) ? 0x20000000 : 0x10000000;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed2 & 6) == 0) {
                                                                                                                                                                                                                                                $dirty2 |= $composer.changedInstance(onShowLanguageList) ? 4 : 2;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed2 & 0x30) == 0) {
                                                                                                                                                                                                                                                $dirty2 |= $composer.changedInstance(onVideoScaleToggle) ? 32 : 16;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed2 & 0x180) == 0) {
                                                                                                                                                                                                                                                $dirty2 |= $composer.changedInstance(onToggleControlsLock) ? 256 : 128;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (($changed2 & 0xC00) == 0) {
                                                                                                                                                                                                                                                $dirty2 |= $composer.changedInstance(onSpeedChanged) ? 2048 : 1024;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if ((n & 0x1000000) == 0) break block145;
                                                                                                                                                                                                                                            n40 = $dirty2;
                                                                                                                                                                                                                                            n39 = 24576;
                                                                                                                                                                                                                                            break block146;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        if (($changed2 & 0x6000) != 0) break block147;
                                                                                                                                                                                                                                        n40 = $dirty2;
                                                                                                                                                                                                                                        n39 = $composer.changed(currentSpeed) ? 16384 : 8192;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    $dirty2 = n40 | n39;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                if ((n & 0x2000000) == 0) break block148;
                                                                                                                                                                                                                                n38 = $dirty2;
                                                                                                                                                                                                                                n37 = 196608;
                                                                                                                                                                                                                                break block149;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            if (($changed2 & 0x30000) != 0) break block150;
                                                                                                                                                                                                                            n38 = $dirty2;
                                                                                                                                                                                                                            n37 = $composer.changed(speedBoostEnabled) ? 131072 : 65536;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        $dirty2 = n38 | n37;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    if ((n & 0x4000000) == 0) break block151;
                                                                                                                                                                                                                    n36 = $dirty2;
                                                                                                                                                                                                                    n35 = 0x180000;
                                                                                                                                                                                                                    break block152;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                if (($changed2 & 0x180000) != 0) break block153;
                                                                                                                                                                                                                n36 = $dirty2;
                                                                                                                                                                                                                n35 = $composer.changedInstance(onSpeedBoostStart) ? 0x100000 : 524288;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            $dirty2 = n36 | n35;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        if ((n & 0x8000000) == 0) break block154;
                                                                                                                                                                                                        n34 = $dirty2;
                                                                                                                                                                                                        n33 = 0xC00000;
                                                                                                                                                                                                        break block155;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    if (($changed2 & 0xC00000) != 0) break block156;
                                                                                                                                                                                                    n34 = $dirty2;
                                                                                                                                                                                                    n33 = $composer.changedInstance(onSpeedBoostEnd) ? 0x800000 : 0x400000;
                                                                                                                                                                                                }
                                                                                                                                                                                                $dirty2 = n34 | n33;
                                                                                                                                                                                            }
                                                                                                                                                                                            if ((n & 0x10000000) == 0) break block157;
                                                                                                                                                                                            n32 = $dirty2;
                                                                                                                                                                                            n31 = 0x6000000;
                                                                                                                                                                                            break block158;
                                                                                                                                                                                        }
                                                                                                                                                                                        if (($changed2 & 0x6000000) != 0) break block159;
                                                                                                                                                                                        n32 = $dirty2;
                                                                                                                                                                                        n31 = $composer.changed((Object)anime4KLabel) ? 0x4000000 : 0x2000000;
                                                                                                                                                                                    }
                                                                                                                                                                                    $dirty2 = n32 | n31;
                                                                                                                                                                                }
                                                                                                                                                                                if ((n & 0x20000000) == 0) break block160;
                                                                                                                                                                                n30 = $dirty2;
                                                                                                                                                                                n29 = 0x30000000;
                                                                                                                                                                                break block161;
                                                                                                                                                                            }
                                                                                                                                                                            if (($changed2 & 0x30000000) != 0) break block162;
                                                                                                                                                                            n30 = $dirty2;
                                                                                                                                                                            n29 = (($changed2 & 0x40000000) == 0 ? $composer.changed(anime4KOptions) : $composer.changedInstance(anime4KOptions)) ? 0x20000000 : 0x10000000;
                                                                                                                                                                        }
                                                                                                                                                                        $dirty2 = n30 | n29;
                                                                                                                                                                    }
                                                                                                                                                                    if ((n & 0x40000000) == 0) break block163;
                                                                                                                                                                    n28 = $dirty3;
                                                                                                                                                                    n27 = 6;
                                                                                                                                                                    break block164;
                                                                                                                                                                }
                                                                                                                                                                if (($changed3 & 6) != 0) break block165;
                                                                                                                                                                n28 = $dirty3;
                                                                                                                                                                n27 = $composer.changedInstance(onAnime4KSelected) ? 4 : 2;
                                                                                                                                                            }
                                                                                                                                                            $dirty3 = n28 | n27;
                                                                                                                                                        }
                                                                                                                                                        if ((n2 & 1) == 0) break block166;
                                                                                                                                                        n26 = $dirty3;
                                                                                                                                                        n25 = 48;
                                                                                                                                                        break block167;
                                                                                                                                                    }
                                                                                                                                                    if (($changed3 & 0x30) != 0) break block168;
                                                                                                                                                    n26 = $dirty3;
                                                                                                                                                    n25 = $composer.changedInstance(onCastClick) ? 32 : 16;
                                                                                                                                                }
                                                                                                                                                $dirty3 = n26 | n25;
                                                                                                                                            }
                                                                                                                                            if ((n2 & 2) == 0) break block169;
                                                                                                                                            n24 = $dirty3;
                                                                                                                                            n23 = 384;
                                                                                                                                            break block170;
                                                                                                                                        }
                                                                                                                                        if (($changed3 & 0x180) != 0) break block171;
                                                                                                                                        n24 = $dirty3;
                                                                                                                                        n23 = $composer.changedInstance(onControlMenuChanged) ? 256 : 128;
                                                                                                                                    }
                                                                                                                                    $dirty3 = n24 | n23;
                                                                                                                                }
                                                                                                                                if ((n2 & 4) == 0) break block172;
                                                                                                                                n22 = $dirty3;
                                                                                                                                n21 = 3072;
                                                                                                                                break block173;
                                                                                                                            }
                                                                                                                            if (($changed3 & 0xC00) != 0) break block174;
                                                                                                                            n22 = $dirty3;
                                                                                                                            n21 = $composer.changedInstance(onScrubbingChanged) ? 2048 : 1024;
                                                                                                                        }
                                                                                                                        $dirty3 = n22 | n21;
                                                                                                                    }
                                                                                                                    if ((n2 & 8) == 0) break block175;
                                                                                                                    n20 = $dirty3;
                                                                                                                    n19 = 24576;
                                                                                                                    break block176;
                                                                                                                }
                                                                                                                if (($changed3 & 0x6000) != 0) break block177;
                                                                                                                n20 = $dirty3;
                                                                                                                n19 = $composer.changed((Object)modifier) ? 16384 : 8192;
                                                                                                            }
                                                                                                            $dirty3 = n20 | n19;
                                                                                                        }
                                                                                                        if ((n2 & 0x10) == 0) break block178;
                                                                                                        n18 = $dirty3;
                                                                                                        n17 = 196608;
                                                                                                        break block179;
                                                                                                    }
                                                                                                    if (($changed3 & 0x30000) != 0) break block180;
                                                                                                    n18 = $dirty3;
                                                                                                    n17 = $composer.changed(desktop) ? 131072 : 65536;
                                                                                                }
                                                                                                $dirty3 = n18 | n17;
                                                                                            }
                                                                                            if ((n2 & 0x20) == 0) break block181;
                                                                                            n16 = $dirty3;
                                                                                            n15 = 0x180000;
                                                                                            break block182;
                                                                                        }
                                                                                        if (($changed3 & 0x180000) != 0) break block183;
                                                                                        n16 = $dirty3;
                                                                                        n15 = $composer.changedInstance(onSeekBy) ? 0x100000 : 524288;
                                                                                    }
                                                                                    $dirty3 = n16 | n15;
                                                                                }
                                                                                if ((n2 & 0x40) == 0) break block184;
                                                                                n14 = $dirty3;
                                                                                n13 = 0xC00000;
                                                                                break block185;
                                                                            }
                                                                            if (($changed3 & 0xC00000) != 0) break block186;
                                                                            n14 = $dirty3;
                                                                            n13 = $composer.changedInstance(onSideSeek) ? 0x800000 : 0x400000;
                                                                        }
                                                                        $dirty3 = n14 | n13;
                                                                    }
                                                                    if ((n2 & 0x80) == 0) break block187;
                                                                    n12 = $dirty3;
                                                                    n11 = 0x6000000;
                                                                    break block188;
                                                                }
                                                                if (($changed3 & 0x6000000) != 0) break block189;
                                                                n12 = $dirty3;
                                                                n11 = $composer.changedInstance(canChainSideSeek) ? 0x4000000 : 0x2000000;
                                                            }
                                                            $dirty3 = n12 | n11;
                                                        }
                                                        if ((n2 & 0x100) == 0) break block190;
                                                        n10 = $dirty3;
                                                        n9 = 0x30000000;
                                                        break block191;
                                                    }
                                                    if (($changed3 & 0x30000000) != 0) break block192;
                                                    n10 = $dirty3;
                                                    n9 = $composer.changedInstance(countdown) ? 0x20000000 : 0x10000000;
                                                }
                                                $dirty3 = n10 | n9;
                                            }
                                            if ((n2 & 0x200) == 0) break block193;
                                            n8 = $dirty4;
                                            n7 = 6;
                                            break block194;
                                        }
                                        if (($changed4 & 6) != 0) break block195;
                                        n8 = $dirty4;
                                        n7 = $composer.changed(controlScale) ? 4 : 2;
                                    }
                                    $dirty4 = n8 | n7;
                                }
                                if ((n2 & 0x400) == 0) break block196;
                                n6 = $dirty4;
                                n5 = 48;
                                break block197;
                            }
                            if (($changed4 & 0x30) != 0) break block198;
                            n6 = $dirty4;
                            n5 = $composer.changed(headerInset) ? 32 : 16;
                        }
                        $dirty4 = n6 | n5;
                    }
                    if ((n2 & 0x800) == 0) break block199;
                    n4 = $dirty4;
                    n3 = 384;
                    break block200;
                }
                if (($changed4 & 0x180) != 0) break block201;
                n4 = $dirty4;
                n3 = $composer.changed(footerLift) ? 256 : 128;
            }
            $dirty4 = n4 | n3;
        }
        if ($composer.shouldExecute(($dirty & 0x12492493) != 306783378 || ($dirty1 & 0x12492493) != 306783378 || ($dirty2 & 0x12492493) != 306783378 || ($dirty3 & 0x12492493) != 306783378 || ($dirty4 & 0x93) != 146, $dirty & 1)) {
            void arg0$iv;
            float f;
            boolean bl;
            void $composer2;
            Composer $composer$iv;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void modifier$iv;
            MeasurePolicy value$iv;
            Object it$iv;
            Modifier modifier2;
            Function1 value$iv2;
            Composer $this$cache$iv;
            if ((n & 0x1000000) != 0) {
                currentSpeed = 1.0f;
            }
            if ((n & 0x2000000) != 0) {
                speedBoostEnabled = false;
            }
            if ((n & 0x4000000) != 0) {
                onSpeedBoostStart = null;
            }
            if ((n & 0x8000000) != 0) {
                onSpeedBoostEnd = null;
            }
            if ((n & 0x10000000) != 0) {
                anime4KLabel = null;
            }
            if ((n & 0x20000000) != 0) {
                anime4KOptions = null;
            }
            if ((n & 0x40000000) != 0) {
                onAnime4KSelected = null;
            }
            if ((n2 & 1) != 0) {
                onCastClick = null;
            }
            if ((n2 & 2) != 0) {
                Object object;
                $this$cache$iv = $composer;
                Object it$iv2 = $this$cache$iv.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    value$iv2 = CommonPlayerControlsKt::CommonPlayerControls_EMQ2aAM$lambda$0$0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv2);
                    object = value$iv2;
                } else {
                    object = it$iv2;
                }
                it$iv2 = (Function1)object;
                onControlMenuChanged = it$iv2;
            }
            if ((n2 & 4) != 0) {
                Object object;
                $this$cache$iv = $composer;
                Object it$iv3 = $this$cache$iv.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    value$iv2 = CommonPlayerControlsKt::CommonPlayerControls_EMQ2aAM$lambda$1$0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv2);
                    object = value$iv2;
                } else {
                    object = it$iv3;
                }
                it$iv3 = (Function1)object;
                onScrubbingChanged = it$iv3;
            }
            if ((n2 & 8) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n2 & 0x10) != 0) {
                desktop = false;
            }
            if ((n2 & 0x20) != 0) {
                onSeekBy = null;
            }
            if ((n2 & 0x40) != 0) {
                onSideSeek = null;
            }
            if ((n2 & 0x80) != 0) {
                Object object;
                $this$cache$iv = $composer;
                Object it$iv4 = $this$cache$iv.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    value$iv2 = CommonPlayerControlsKt::CommonPlayerControls_EMQ2aAM$lambda$2$0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv2);
                    object = value$iv2;
                } else {
                    object = it$iv4;
                }
                it$iv4 = (Function1)object;
                canChainSideSeek = it$iv4;
            }
            if ((n2 & 0x100) != 0) {
                countdown = null;
            }
            if ((n2 & 0x200) != 0) {
                controlScale = 1.0f;
            }
            if ((n2 & 0x400) != 0) {
                headerInset = Dp.constructor-impl((float)0.0f);
            }
            if ((n2 & 0x800) != 0) {
                footerLift = Dp.constructor-impl((float)0.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)755524946, (int)$dirty, (int)$dirty1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonPlayerControls (CommonPlayerControls.kt:196)");
            }
            Modifier modifier3 = SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null);
            if (isControlsLocked) {
                $composer.startReplaceGroup(210055546);
                $composer.endReplaceGroup();
                modifier2 = (Modifier)Modifier.Companion;
            } else if (onSpeedBoostStart != null && onSpeedBoostEnd != null) {
                $composer.startReplaceGroup(-2078134637);
                $composer.endReplaceGroup();
                modifier2 = HoldPlaybackSpeedKt.playerTapAndHold((Modifier)Modifier.Companion, speedBoostEnabled, onToggleVisibility, onSpeedBoostStart, onSpeedBoostEnd, onSideSeek, (Function1<? super Long, Boolean>)canChainSideSeek);
            } else {
                Object object;
                MutableInteractionSource mutableInteractionSource;
                MutableInteractionSource value$iv3;
                MutableInteractionSource mutableInteractionSource2;
                Modifier modifier4;
                Modifier modifier5;
                $composer.startReplaceGroup(210065555);
                Modifier modifier6 = (Modifier)Modifier.Companion;
                Composer $this$cache$iv2 = $composer;
                it$iv = $this$cache$iv2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    modifier5 = modifier6;
                    modifier4 = modifier3;
                    mutableInteractionSource2 = InteractionSourceKt.MutableInteractionSource();
                    modifier3 = modifier4;
                    modifier6 = modifier5;
                    value$iv3 = mutableInteractionSource2;
                    $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                    mutableInteractionSource = value$iv3;
                } else {
                    mutableInteractionSource = value$iv3;
                }
                MutableInteractionSource mutableInteractionSource3 = value$iv3 = (MutableInteractionSource)mutableInteractionSource;
                Object v46 = null;
                boolean bl2 = false;
                Object v48 = null;
                Object v49 = null;
                $this$cache$iv2 = $composer;
                boolean invalid$iv = ($dirty1 & 0x380) == 256;
                it$iv = $this$cache$iv2.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    mutableInteractionSource2 = mutableInteractionSource3;
                    modifier5 = modifier6;
                    modifier4 = modifier3;
                    Function0 function0 = () -> CommonPlayerControlsKt.CommonPlayerControls_EMQ2aAM$lambda$4$0(onToggleVisibility);
                    modifier3 = modifier4;
                    modifier6 = modifier5;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    v46 = null;
                    bl2 = false;
                    v48 = null;
                    v49 = null;
                    value$iv = function0;
                    $this$cache$iv2.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                it$iv = (Function0)object;
                $this$cache$iv2 = ClickableKt.clickable-O2vRcR0$default((Modifier)modifier6, (MutableInteractionSource)mutableInteractionSource3, v46, (boolean)bl2, v48, v49, (Function0)it$iv, (int)28, null);
                $composer.endReplaceGroup();
                modifier2 = $this$cache$iv2;
            }
            Modifier $this$cache$iv3 = modifier3.then(modifier2);
            Composer $composer$iv2 = $composer;
            it$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)it$iv, (boolean)false);
            it$iv = modifier$iv;
            value$iv = measurePolicy$iv;
            Composer $composer$iv$iv = $composer$iv2;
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
            Composer composer = $composer$iv = $composer$iv$iv$iv;
            BoxScope $this$CommonPlayerControls_EMQ2aAM_u24lambda_u245 = (BoxScope)BoxScopeInstance.INSTANCE;
            if (isControlsLocked) {
                $composer2.startReplaceGroup(-1426980838);
                CommonPlayerControlsKt.CommonLockedOverlay(isVisible, onToggleVisibility, onToggleControlsLock, modifier, (Composer)$composer2, 0xE & $dirty >> 9 | 0x70 & $dirty1 >> 3 | 0x380 & $dirty2 | 0x1C00 & $dirty3 >> 3, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1426750198);
                $composer2.endReplaceGroup();
            }
            AnimatedVisibilityKt.AnimatedVisibility((isVisible && !isControlsLocked ? 1 : 0) != 0, null, (EnterTransition)EnterExitTransitionKt.fadeIn$default(null, (float)0.0f, (int)3, null), (ExitTransition)EnterExitTransitionKt.fadeOut$default(null, (float)0.0f, (int)3, null), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)86191024, (boolean)true, (arg_0, arg_1, arg_2) -> CommonPlayerControlsKt.CommonPlayerControls_EMQ2aAM$lambda$5$0(desktop, animeName, episodeNumber, currentServer, selectedLanguage, onNavigateBack, onToggleControlsLock, onCastClick, controlScale, headerInset, playbackState, onPlay, onPause, onSeekTo, onSeekBy, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)200064, (int)18);
            boolean bl3 = bl = isVisible && !isControlsLocked;
            if (desktop) {
                void arg0$iv2;
                float f2 = Dp.constructor-impl((float)18.0f);
                float other$iv = controlScale;
                f = Dp.constructor-impl((float)(arg0$iv2 * other$iv + 0.0f));
            } else {
                f = Dp.constructor-impl((float)8.0f);
            }
            float f3 = f;
            Modifier modifier7 = $this$CommonPlayerControls_EMQ2aAM_u24lambda_u245.align(SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), Alignment.Companion.getBottomCenter());
            float f4 = Dp.constructor-impl((float)16.0f);
            float f5 = Dp.constructor-impl((float)16.0f);
            float f6 = Dp.constructor-impl((float)4.0f);
            float f7 = Dp.constructor-impl((float)4.0f);
            float other$iv = footerLift;
            float f8 = Dp.constructor-impl((float)(arg0$iv + other$iv + 0.0f));
            Modifier modifier8 = PaddingKt.padding-qDBjuR0((Modifier)modifier7, (float)f4, (float)f6, (float)f5, (float)f8);
            PlayerFooterKt.PlayerFooter-PfoAEA0(bl, countdown, (Function3<? super Boolean, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1804925009, (boolean)true, (arg_0, arg_1, arg_2) -> CommonPlayerControlsKt.CommonPlayerControls_EMQ2aAM$lambda$5$1(onSeekTo, playbackState, controlScale, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), modifier8, null, f3, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1775045271, (boolean)true, (arg_0, arg_1, arg_2) -> CommonPlayerControlsKt.CommonPlayerControls_EMQ2aAM$lambda$5$2(playbackState, selectedLanguage, onSeekTo, desktop, onScrubbingChanged, controlScale, hasNextEpisode, hasPreviousEpisode, videoScaleMode, availableServers, availableLanguages, onPreviousEpisode, onNextEpisode, onVideoScaleToggle, onShowServerList, onShowLanguageList, onSpeedChanged, currentSpeed, anime4KLabel, anime4KOptions, onAnime4KSelected, onControlMenuChanged, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, 0x180180 | 0x70 & $dirty3 >> 24, 16);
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
            PlaybackState playbackState2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CommonPlayerControlsKt.CommonPlayerControls_EMQ2aAM$lambda$6(playbackState2, (String)var1_1, (int)var2_2, (boolean)var3_3, isControlsLocked, currentServer, availableServers, selectedLanguage, availableLanguages, hasNextEpisode, hasPreviousEpisode, videoScaleMode, onToggleVisibility, onPlay, onPause, onSeekTo, onNavigateBack, onNextEpisode, onPreviousEpisode, onShowServerList, onShowLanguageList, onVideoScaleToggle, onToggleControlsLock, onSpeedChanged, currentSpeed, speedBoostEnabled, onSpeedBoostStart, onSpeedBoostEnd, anime4KLabel, anime4KOptions, onAnime4KSelected, onCastClick, onControlMenuChanged, onScrubbingChanged, modifier, desktop, onSeekBy, onSideSeek, canChainSideSeek, countdown, controlScale, headerInset, footerLift, $changed, $changed1, $changed2, $changed3, $changed4, n, n2, arg_0, arg_1));
            return;
        }
    }

    private static final Modifier playerEdgeShading(Modifier $this$playerEdgeShading) {
        return DrawModifierKt.drawWithCache((Modifier)$this$playerEdgeShading, CommonPlayerControlsKt::playerEdgeShading$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1586697869, startOffset=14591, endOffset=16279)
    private static final void CommonLockedOverlay(boolean isVisible, Function0<Unit> onToggleVisibility, Function0<Unit> onUnlock, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block26: {
            int n2;
            int n3;
            block25: {
                block24: {
                    $composer = $composer.startRestartGroup(1586697869);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed(isVisible) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changedInstance(onToggleVisibility) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changedInstance(onUnlock) ? 256 : 128;
                    }
                    if ((n & 8) == 0) break block24;
                    n3 = $dirty;
                    n2 = 3072;
                    break block25;
                }
                if (($changed & 0xC00) != 0) break block26;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 2048 : 1024;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void contentAlignment$iv;
            Object object;
            Function0 function0;
            Object object2;
            Function0 function02;
            Object object3;
            Function0 value$iv;
            MutableInteractionSource mutableInteractionSource;
            MutableInteractionSource value$iv2;
            if ((n & 8) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1586697869, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonLockedOverlay (CommonPlayerControls.kt:346)");
            }
            Modifier modifier2 = SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null);
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv2 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                mutableInteractionSource = value$iv2;
            } else {
                mutableInteractionSource = value$iv2;
            }
            value$iv2 = mutableInteractionSource;
            Modifier modifier3 = modifier2;
            Object object4 = value$iv2;
            Object v5 = null;
            boolean bl = false;
            Object v7 = null;
            Object v8 = null;
            Object v9 = null;
            $this$cache$iv = $composer;
            boolean invalid$iv2 = ($dirty & 0x380) == 256;
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                it$iv = object4;
                Modifier invalid$iv2 = modifier3;
                Function0 function03 = () -> CommonPlayerControlsKt.CommonLockedOverlay$lambda$1$0(onUnlock);
                modifier3 = invalid$iv2;
                object4 = it$iv;
                v5 = null;
                bl = false;
                v7 = null;
                v8 = null;
                v9 = null;
                value$iv = function03;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv;
            }
            it$iv = (Function0)object3;
            Object object5 = it$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv32 = ($dirty & 0x380) == 256;
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv32 || it$iv == Composer.Companion.getEmpty()) {
                value$iv = object5;
                it$iv = object4;
                Modifier invalid$iv32 = modifier3;
                function02 = () -> CommonPlayerControlsKt.CommonLockedOverlay$lambda$2$0(onUnlock);
                modifier3 = invalid$iv32;
                object4 = it$iv;
                v5 = null;
                bl = false;
                v7 = null;
                v8 = null;
                v9 = null;
                object5 = value$iv;
                value$iv = function02;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            it$iv = (Function0)object2;
            Object object6 = it$iv;
            boolean bl2 = false;
            $this$cache$iv = $composer;
            boolean invalid$iv42 = ($dirty & 0x70) == 32;
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv42 || it$iv == Composer.Companion.getEmpty()) {
                function02 = object6;
                value$iv = object5;
                it$iv = object4;
                Modifier invalid$iv42 = modifier3;
                function0 = () -> CommonPlayerControlsKt.CommonLockedOverlay$lambda$3$0(onToggleVisibility);
                modifier3 = invalid$iv42;
                object4 = it$iv;
                v5 = null;
                bl = false;
                v7 = null;
                v8 = null;
                v9 = null;
                object5 = value$iv;
                object6 = function02;
                bl2 = false;
                value$iv = function0;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            it$iv = (Function0)object;
            Modifier invalid$iv42 = ClickableKt.combinedClickable-auXiCPI$default((Modifier)modifier3, (MutableInteractionSource)object4, v5, (boolean)bl, v7, v8, v9, (Function0)object5, (Function0)object6, (boolean)bl2, (Function0)it$iv, (int)316, null);
            it$iv = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            function0 = ComposeUiNode.Companion.getConstructor();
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
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            AnimatedVisibilityKt.AnimatedVisibility((boolean)isVisible, null, (EnterTransition)EnterExitTransitionKt.fadeIn$default(null, (float)0.0f, (int)3, null), (ExitTransition)EnterExitTransitionKt.fadeOut$default(null, (float)0.0f, (int)3, null), null, ComposableSingletons$CommonPlayerControlsKt.INSTANCE.getLambda$974611567$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)(0x30D80 | 0xE & $dirty), (int)18);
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CommonPlayerControlsKt.CommonLockedOverlay$lambda$5(bl, (Function0)var1_1, (Function0)var2_2, (Modifier)var3_3, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2012789969, startOffset=16415, endOffset=20280)
    private static final void CommonControlsTopBar(String animeName, int episodeNumber, String serverName, String selectedLanguage, Function0<Unit> onNavigateBack, Function0<Unit> onToggleControlsLock, Function0<Unit> onCastClick, float controlScale, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block43: {
            int n2;
            int n3;
            block42: {
                block41: {
                    $composer = $composer.startRestartGroup(-2012789969);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)animeName) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(episodeNumber) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed((Object)serverName) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changed((Object)selectedLanguage) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changedInstance(onNavigateBack) ? 16384 : 8192;
                    }
                    if (($changed & 0x30000) == 0) {
                        $dirty |= $composer.changedInstance(onToggleControlsLock) ? 131072 : 65536;
                    }
                    if (($changed & 0x180000) == 0) {
                        $dirty |= $composer.changedInstance(onCastClick) ? 0x100000 : 524288;
                    }
                    if (($changed & 0xC00000) == 0) {
                        $dirty |= $composer.changed(controlScale) ? 0x800000 : 0x400000;
                    }
                    if ((n & 0x100) == 0) break block41;
                    n3 = $dirty;
                    n2 = 0x6000000;
                    break block42;
                }
                if (($changed & 0x6000000) != 0) break block43;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 0x4000000 : 0x2000000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x2492493) != 0x2492492, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void modifier$iv;
            MeasurePolicy horizontalArrangement$iv;
            void arg0$iv22;
            void $composer3;
            Alignment.Vertical $composer$iv;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void verticalAlignment$iv;
            Arrangement.Horizontal $composer4;
            void measurePolicy$iv$iv3;
            void modifier$iv$iv3;
            void modifier$iv2;
            void verticalAlignment$iv2;
            void $composer5;
            void $composer$iv2;
            void measurePolicy$iv$iv4;
            void modifier$iv$iv4;
            void modifier$iv3;
            void $composer6;
            void measurePolicy$iv$iv5;
            MeasurePolicy factory$iv$iv$iv;
            void modifier$iv$iv5;
            MeasurePolicy verticalAlignment$iv3;
            MeasurePolicy measurePolicy$iv;
            void $composer7;
            Alignment.Vertical measurePolicy$iv$iv6;
            void modifier$iv$iv6;
            AnimeLanguage animeLanguage;
            if ((n & 0x100) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-2012789969, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsTopBar (CommonPlayerControls.kt:407)");
            }
            if ((animeLanguage = AnimeLanguage.Companion.fromCode(selectedLanguage)) == null) {
                animeLanguage = AnimeLanguage.SUBTITULADO;
            }
            AnimeLanguage lang = animeLanguage;
            Modifier modifier2 = PaddingKt.padding-VpY3zN4((Modifier)modifier, (float)Dp.constructor-impl((float)8.0f), (float)Dp.constructor-impl((float)8.0f));
            Composer $composer$iv3 = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv3, (int)0);
            Composer $composer$iv$iv = $composer$iv3;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv6);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv6, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv4 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv6 = Alignment.Companion.getCenterVertically();
            Modifier compositeKeyHash$iv$iv22 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            localMap$iv$iv = measurePolicy$iv$iv6;
            void $composer$iv5 = $composer7;
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.getStart();
            verticalAlignment$iv3 = measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontal, (Alignment.Vertical)verticalAlignment$iv3, (Composer)$composer$iv5, (int)48);
            void $composer$iv$iv2 = $composer$iv5;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv5);
            measurePolicy$iv = ComposeUiNode.Companion.getConstructor();
            Modifier $composer$iv$iv$iv2 = $composer$iv$iv2;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv5, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Alignment.Vertical $composer$iv22 = $composer$iv$iv$iv2;
            RowScope $this$CommonControlsTopBar_u24lambda_u240_u240 = (RowScope)RowScopeInstance.INSTANCE;
            IconButtonKt.IconButton(onNavigateBack, null, (boolean)false, null, null, null, ComposableSingletons$CommonPlayerControlsKt.INSTANCE.getLambda$1490966455$KawaiiAnimesKMP_composeApp(), (Composer)$composer6, (int)(0x180000 | 0xE & $dirty >> 12), (int)62);
            Modifier compositeKeyHash$iv$iv32 = RowScope.weight$default((RowScope)$this$CommonControlsTopBar_u24lambda_u240_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            $composer$iv22 = $composer6;
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv22, (int)0);
            void var64_34 = modifier$iv3;
            MeasurePolicy measurePolicy = measurePolicy$iv3;
            void $composer$iv$iv3 = $composer$iv22;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv4);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                void factory$iv$iv$iv3;
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv3);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv4, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var79_45 = $composer$iv2 = $composer$iv$iv$iv3;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            long l = Color.Companion.getWhite-0d7_KjU();
            long l2 = Dimens.INSTANCE.playerTitleSize-5XXgJZs((Composer)$composer5, 6);
            FontWeight fontWeight = FontWeight.Companion.getBold();
            int n4 = TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8();
            int n5 = TextAlign.Companion.getStart-e0LSkKk();
            TextKt.Text-Nvy7gAk((String)animeName, null, (long)l, null, (long)l2, null, (FontWeight)fontWeight, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n5), (long)0L, (int)n4, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer5, (int)(0x180180 | 0xE & $dirty), (int)28032, (int)232362);
            TextKt.Text-Nvy7gAk((String)("Episodio " + episodeNumber), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)Dimens.INSTANCE.playerInfoSize-5XXgJZs((Composer)$composer5, 6), null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)TextAlign.Companion.getStart-e0LSkKk()), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer5, (int)384, (int)0, (int)261098);
            $composer$iv$iv$iv3.endNode();
            $composer$iv$iv$iv2.endNode();
            $composer$iv$iv$iv2 = PaddingKt.padding-qDBjuR0$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)48.0f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            $composer$iv22 = Alignment.Companion.getCenterVertically();
            void $composer$iv6 = $composer7;
            Arrangement.Horizontal horizontalArrangement$iv22 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv22, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv6, (int)48);
            modifier$iv3 = modifier$iv2;
            factory$iv$iv$iv = measurePolicy$iv4;
            void $composer$iv$iv4 = $composer$iv6;
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv4, (int)0));
            CompositionLocalMap localMap$iv$iv4 = $composer$iv$iv4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv4, (Modifier)modifier$iv$iv3);
            localMap$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            Function0 $composer$iv$iv$iv4 = $composer$iv$iv4;
            if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv4.startReusableNode();
            if ($composer$iv$iv$iv4.getInserting()) {
                void factory$iv$iv$iv4;
                $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv4);
            } else {
                $composer$iv$iv$iv4.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv4, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv = $composer$iv$iv$iv4;
            RowScope cfr_ignored_2 = (RowScope)RowScopeInstance.INSTANCE;
            if (serverName != null) {
                $composer4.startReplaceGroup(-292090917);
                TextKt.Text-Nvy7gAk((String)("Servidor: " + serverName), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)Dimens.INSTANCE.playerInfoSize-5XXgJZs((Composer)$composer4, 6), null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)TextAlign.Companion.getStart-e0LSkKk()), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer4, (int)384, (int)0, (int)261098);
                SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f)), (Composer)$composer4, (int)6);
                $composer4.endReplaceGroup();
            } else {
                $composer4.startReplaceGroup(-291774748);
                $composer4.endReplaceGroup();
            }
            materialized$iv$iv4 = Alignment.Companion.getCenterVertically();
            $composer$iv22 = $composer4;
            Modifier modifier$iv4 = (Modifier)Modifier.Companion;
            $composer4 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv3 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)$composer4, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv22, (int)48);
            Alignment.Vertical $composer$iv$iv5 = $composer$iv22;
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv5, (int)0));
            CompositionLocalMap localMap$iv$iv5 = $composer$iv$iv5.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv5, (Modifier)modifier$iv$iv2);
            localMap$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            Alignment.Vertical $composer$iv$iv$iv5 = $composer$iv$iv5;
            if (!($composer$iv$iv$iv5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv5.startReusableNode();
            if ($composer$iv$iv$iv5.getInserting()) {
                void factory$iv$iv$iv5;
                $composer$iv$iv$iv5.createNode((Function0)factory$iv$iv$iv5);
            } else {
                $composer$iv$iv$iv5.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl((Composer)$composer$iv$iv$iv5);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)localMap$iv$iv5, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)compositeKeyHash$iv$iv5, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)materialized$iv$iv5, (Function2)ComposeUiNode.Companion.getSetModifier());
            Alignment.Vertical vertical = $composer$iv = $composer$iv$iv$iv5;
            RowScope cfr_ignored_3 = (RowScope)RowScopeInstance.INSTANCE;
            long l3 = Dimens.INSTANCE.playerInfoSize-5XXgJZs((Composer)$composer3, 6);
            int n6 = TextAlign.Companion.getStart-e0LSkKk();
            long l4 = Color.Companion.getWhite-0d7_KjU();
            TextKt.Text-Nvy7gAk((String)"Idioma: ", null, (long)l4, null, (long)l3, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n6), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)390, (int)0, (int)261098);
            LanguageFlagIconKt.LanguageFlagIcon-mkeQTyY(lang, null, Dp.constructor-impl((float)16.0f), Dp.constructor-impl((float)12.0f), Dp.constructor-impl((float)2.0f), (Composer)$composer3, 28032, 2);
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer3, (int)6);
            TextKt.Text-Nvy7gAk((String)lang.getShortName(), null, (long)lang.getPrimaryColor-0d7_KjU(), null, (long)Dimens.INSTANCE.playerInfoSize-5XXgJZs((Composer)$composer3, 6), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)0x180000, (int)0, (int)262058);
            $composer$iv$iv$iv5.endNode();
            $composer$iv$iv$iv4.endNode();
            float horizontalArrangement$iv22 = Dimens.INSTANCE.playerBottomIconSize-chRvn1I((Composer)$composer7, 6);
            float other$iv22 = controlScale;
            float actionIconSize = Dp.constructor-impl((float)(arg0$iv22 * other$iv22 + 0.0f));
            Modifier arg0$iv22 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Arrangement.Horizontal other$iv22 = Arrangement.INSTANCE.getEnd();
            void $composer$iv7 = $composer7;
            Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv4, (Composer)$composer$iv7, (int)6);
            measurePolicy$iv$iv3 = modifier$iv;
            horizontalArrangement$iv = measurePolicy$iv5;
            void $composer$iv$iv6 = $composer$iv7;
            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv6, (int)0));
            CompositionLocalMap localMap$iv$iv6 = $composer$iv$iv6.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv6, (Modifier)modifier$iv$iv);
            $composer$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv6 = $composer$iv$iv6;
            if (!($composer$iv$iv$iv6.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv6.startReusableNode();
            if ($composer$iv$iv$iv6.getInserting()) {
                void factory$iv$iv$iv6;
                $composer$iv$iv$iv6.createNode((Function0)factory$iv$iv$iv6);
            } else {
                $composer$iv$iv$iv6.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl((Composer)$composer$iv$iv$iv6);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)localMap$iv$iv6, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)compositeKeyHash$iv$iv6, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)materialized$iv$iv6, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv8 = $composer$iv$iv$iv6;
            RowScope cfr_ignored_4 = (RowScope)RowScopeInstance.INSTANCE;
            if (onCastClick != null) {
                $composer2.startReplaceGroup(-1512532349);
                IconButtonKt.IconButton(onCastClick, null, (boolean)false, null, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1713929988, (boolean)true, (arg_0, arg_1) -> CommonPlayerControlsKt.CommonControlsTopBar$lambda$0$2$0(actionIconSize, arg_0, arg_1), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)(0x180000 | 0xE & $dirty >> 18), (int)62);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(356450725);
                $composer2.endReplaceGroup();
            }
            IconButtonKt.IconButton(onToggleControlsLock, null, (boolean)false, null, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)292464575, (boolean)true, (arg_0, arg_1) -> CommonPlayerControlsKt.CommonControlsTopBar$lambda$0$2$1(actionIconSize, arg_0, arg_1), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)(0x180000 | 0xE & $dirty >> 15), (int)62);
            $composer$iv$iv$iv6.endNode();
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
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CommonPlayerControlsKt.CommonControlsTopBar$lambda$1(string2, (int)var1_1, (String)var2_2, (String)var3_3, onNavigateBack, onToggleControlsLock, onCastClick, controlScale, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-366708524, startOffset=20424, endOffset=23269)
    private static final void CommonControlsCenter(PlaybackState playbackState, Function0<Unit> onPlay, Function0<Unit> onPause, Function1<? super Long, Unit> onSeekTo, Modifier modifier, Function1<? super Long, Unit> onSeekBy, boolean desktop, float controlScale, Composer $composer, int $changed, int n) {
        int $dirty;
        block32: {
            int n2;
            int n3;
            block31: {
                block30: {
                    $composer = $composer.startRestartGroup(-366708524);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)playbackState) : $composer.changedInstance((Object)playbackState)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changedInstance(onPlay) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changedInstance(onPause) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changedInstance(onSeekTo) ? 2048 : 1024;
                    }
                    if ((n & 0x10) == 0) break block30;
                    n3 = $dirty;
                    n2 = 24576;
                    break block31;
                }
                if (($changed & 0x6000) != 0) break block32;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 16384 : 8192;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onSeekBy) ? 131072 : 65536;
        }
        if (($changed & 0x180000) == 0) {
            $dirty |= $composer.changed(desktop) ? 0x100000 : 524288;
        }
        if (($changed & 0xC00000) == 0) {
            $dirty |= $composer.changed(controlScale) ? 0x800000 : 0x400000;
        }
        if ($composer.shouldExecute(($dirty & 0x492493) != 0x492492, $dirty & 1)) {
            Object object;
            float arg0$iv;
            Object object2;
            void $this$cache$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            void arg0$iv22;
            void arg0$iv3;
            if ((n & 0x10) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-366708524, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsCenter (CommonPlayerControls.kt:516)");
            }
            float f = Dimens.INSTANCE.playerRewindSize-chRvn1I($composer, 6);
            float other$iv = controlScale;
            float rewindSize = Dp.constructor-impl((float)(arg0$iv3 * other$iv + 0.0f));
            other$iv = Dimens.INSTANCE.playerPlayPauseSize-chRvn1I($composer, 6);
            float other$iv22 = controlScale;
            float playPauseSize = Dp.constructor-impl((float)(arg0$iv22 * other$iv22 + 0.0f));
            Modifier arg0$iv22 = modifier;
            Arrangement.Horizontal other$iv22 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceEvenly();
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer composer = $composer;
            int $changed$iv = 0x1B0 | 0xE & $dirty >> 12;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)(0xE & $changed$iv >> 3 | 0x70 & $changed$iv >> 3));
            void $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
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
            void $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            measurePolicy$iv$iv = $composer2;
            boolean invalid$iv = ($dirty & 0x70000) == 131072 | ($dirty & 0x1C00) == 2048 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)playbackState));
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Function0 value$iv22 = () -> CommonPlayerControlsKt.CommonControlsCenter$lambda$0$0$0(onSeekBy, onSeekTo, playbackState);
                $this$cache$iv.updateRememberedValue((Object)value$iv22);
                object2 = value$iv22;
            } else {
                object2 = it$iv;
            }
            Function0 value$iv22 = (Function0)object2;
            float value$iv22 = rewindSize;
            float other$iv3 = Dp.constructor-impl((float)16.0f);
            IconButtonKt.IconButton((Function0)value$iv22, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)(arg0$iv + other$iv3 + 0.0f))), (boolean)false, null, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-949805994, (boolean)true, (arg_0, arg_1) -> CommonPlayerControlsKt.CommonControlsCenter$lambda$0$1(rewindSize, arg_0, arg_1), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)0x180000, (int)60);
            if (!desktop && playbackState.isBuffering()) {
                $composer2.startReplaceGroup(1629698756);
                long l = Color.Companion.getWhite-0d7_KjU();
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)playPauseSize), (long)l, (float)0.0f, (long)0L, (int)0, (float)0.0f, (Composer)$composer2, (int)48, (int)60);
                $composer2.endReplaceGroup();
            } else if (playbackState.isEnded()) {
                $composer2.startReplaceGroup(1629883950);
                arg0$iv = playPauseSize;
                other$iv3 = Dp.constructor-impl((float)16.0f);
                IconButtonKt.IconButton(onPlay, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)(arg0$iv + other$iv3 + 0.0f))), (boolean)false, null, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)145145562, (boolean)true, (arg_0, arg_1) -> CommonPlayerControlsKt.CommonControlsCenter$lambda$0$2(playPauseSize, arg_0, arg_1), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)(0x180000 | 0xE & $dirty >> 3), (int)60);
                $composer2.endReplaceGroup();
            } else {
                Object object3;
                $composer2.startReplaceGroup(1630334752);
                void other$iv4 = $composer2;
                invalid$iv = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)playbackState)) | ($dirty & 0x380) == 256 | ($dirty & 0x70) == 32;
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Function0 value$iv = () -> CommonPlayerControlsKt.CommonControlsCenter$lambda$0$3$0(playbackState, onPause, onPlay);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object3 = value$iv;
                } else {
                    object3 = it$iv;
                }
                Function0 value$iv = (Function0)object3;
                value$iv22 = playPauseSize;
                other$iv3 = Dp.constructor-impl((float)16.0f);
                IconButtonKt.IconButton((Function0)value$iv, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)(arg0$iv + other$iv3 + 0.0f))), (boolean)false, null, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1414572282, (boolean)true, (arg_0, arg_1) -> CommonPlayerControlsKt.CommonControlsCenter$lambda$0$4(playbackState, playPauseSize, arg_0, arg_1), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)0x180000, (int)60);
                $composer2.endReplaceGroup();
            }
            void other$iv5 = $composer2;
            invalid$iv = ($dirty & 0x70000) == 131072 | ($dirty & 0x1C00) == 2048 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)playbackState));
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Function0 value$iv32 = () -> CommonPlayerControlsKt.CommonControlsCenter$lambda$0$5$0(onSeekBy, onSeekTo, playbackState);
                $this$cache$iv.updateRememberedValue((Object)value$iv32);
                object = value$iv32;
            } else {
                object = it$iv;
            }
            Function0 value$iv32 = (Function0)object;
            float value$iv32 = rewindSize;
            float other$iv4 = Dp.constructor-impl((float)16.0f);
            IconButtonKt.IconButton((Function0)value$iv32, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)(arg0$iv + other$iv4 + 0.0f))), (boolean)false, null, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1339138163, (boolean)true, (arg_0, arg_1) -> CommonPlayerControlsKt.CommonControlsCenter$lambda$0$6(rewindSize, arg_0, arg_1), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)0x180000, (int)60);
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
            PlaybackState playbackState2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CommonPlayerControlsKt.CommonControlsCenter$lambda$1(playbackState2, (Function0)var1_1, (Function0)var2_2, (Function1)var3_3, modifier, onSeekBy, desktop, controlScale, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1085091342, startOffset=23460, endOffset=29721)
    private static final void CommonControlsBottomBar(boolean hasNextEpisode, boolean hasPreviousEpisode, VideoScaleMode videoScaleMode, List<ResolvedServer> availableServers, List<String> availableLanguages, String selectedLanguage, Function0<Unit> onPreviousEpisode, Function0<Unit> onNextEpisode, Function0<Unit> onVideoScaleToggle, Function0<Unit> onShowServerList, Function0<Unit> onShowLanguageList, Function1<? super Float, Unit> onSpeedChanged, float currentSpeed, String anime4KLabel, List<Pair<String, String>> anime4KOptions, Function1<? super String, Unit> onAnime4KSelected, Function1<? super Function0<Unit>, Unit> onControlMenuChanged, float controlScale, Modifier modifier, Composer $composer, int $changed, int $changed1, int n) {
        int $dirty1;
        int $dirty;
        block75: {
            int n2;
            int n3;
            block74: {
                block73: {
                    block72: {
                        int n4;
                        int n5;
                        block71: {
                            block70: {
                                block69: {
                                    int n6;
                                    int n7;
                                    block68: {
                                        block67: {
                                            block66: {
                                                int n8;
                                                int n9;
                                                block65: {
                                                    block64: {
                                                        $composer = $composer.startRestartGroup(1085091342);
                                                        $dirty = $changed;
                                                        $dirty1 = $changed1;
                                                        if (($changed & 6) == 0) {
                                                            $dirty |= $composer.changed(hasNextEpisode) ? 4 : 2;
                                                        }
                                                        if (($changed & 0x30) == 0) {
                                                            $dirty |= $composer.changed(hasPreviousEpisode) ? 32 : 16;
                                                        }
                                                        if (($changed & 0xC00) == 0) {
                                                            $dirty |= (($changed & 0x1000) == 0 ? $composer.changed(availableServers) : $composer.changedInstance(availableServers)) ? 2048 : 1024;
                                                        }
                                                        if (($changed & 0x6000) == 0) {
                                                            $dirty |= (($changed & 0x8000) == 0 ? $composer.changed(availableLanguages) : $composer.changedInstance(availableLanguages)) ? 16384 : 8192;
                                                        }
                                                        if (($changed & 0x30000) == 0) {
                                                            $dirty |= $composer.changed((Object)selectedLanguage) ? 131072 : 65536;
                                                        }
                                                        if (($changed & 0x180000) == 0) {
                                                            $dirty |= $composer.changedInstance(onPreviousEpisode) ? 0x100000 : 524288;
                                                        }
                                                        if (($changed & 0xC00000) == 0) {
                                                            $dirty |= $composer.changedInstance(onNextEpisode) ? 0x800000 : 0x400000;
                                                        }
                                                        if (($changed & 0x6000000) == 0) {
                                                            $dirty |= $composer.changedInstance(onVideoScaleToggle) ? 0x4000000 : 0x2000000;
                                                        }
                                                        if (($changed & 0x30000000) == 0) {
                                                            $dirty |= $composer.changedInstance(onShowServerList) ? 0x20000000 : 0x10000000;
                                                        }
                                                        if (($changed1 & 6) == 0) {
                                                            $dirty1 |= $composer.changedInstance(onShowLanguageList) ? 4 : 2;
                                                        }
                                                        if (($changed1 & 0x30) == 0) {
                                                            $dirty1 |= $composer.changedInstance(onSpeedChanged) ? 32 : 16;
                                                        }
                                                        if (($changed1 & 0x180) == 0) {
                                                            $dirty1 |= $composer.changed(currentSpeed) ? 256 : 128;
                                                        }
                                                        if ((n & 0x2000) == 0) break block64;
                                                        n9 = $dirty1;
                                                        n8 = 3072;
                                                        break block65;
                                                    }
                                                    if (($changed1 & 0xC00) != 0) break block66;
                                                    n9 = $dirty1;
                                                    n8 = $composer.changed((Object)anime4KLabel) ? 2048 : 1024;
                                                }
                                                $dirty1 = n9 | n8;
                                            }
                                            if ((n & 0x4000) == 0) break block67;
                                            n7 = $dirty1;
                                            n6 = 24576;
                                            break block68;
                                        }
                                        if (($changed1 & 0x6000) != 0) break block69;
                                        n7 = $dirty1;
                                        n6 = (($changed1 & 0x8000) == 0 ? $composer.changed(anime4KOptions) : $composer.changedInstance(anime4KOptions)) ? 16384 : 8192;
                                    }
                                    $dirty1 = n7 | n6;
                                }
                                if ((n & 0x8000) == 0) break block70;
                                n5 = $dirty1;
                                n4 = 196608;
                                break block71;
                            }
                            if (($changed1 & 0x30000) != 0) break block72;
                            n5 = $dirty1;
                            n4 = $composer.changedInstance(onAnime4KSelected) ? 131072 : 65536;
                        }
                        $dirty1 = n5 | n4;
                    }
                    if (($changed1 & 0x180000) == 0) {
                        $dirty1 |= $composer.changedInstance(onControlMenuChanged) ? 0x100000 : 524288;
                    }
                    if (($changed1 & 0xC00000) == 0) {
                        $dirty1 |= $composer.changed(controlScale) ? 0x800000 : 0x400000;
                    }
                    if ((n & 0x40000) == 0) break block73;
                    n3 = $dirty1;
                    n2 = 0x6000000;
                    break block74;
                }
                if (($changed1 & 0x6000000) != 0) break block75;
                n3 = $dirty1;
                n2 = $composer.changed((Object)modifier) ? 0x4000000 : 0x2000000;
            }
            $dirty1 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12492413) != 306783250 || ($dirty1 & 0x2492493) != 0x2492492, $dirty & 1)) {
            Function1 function1;
            Function1 value$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            Modifier value$iv2;
            Arrangement.Horizontal $this$cache$iv;
            Object object;
            Composer $this$cache$iv2;
            Object it$iv;
            AnimeLanguage lang;
            void arg0$iv;
            void arg0$iv2;
            if ((n & 0x2000) != 0) {
                anime4KLabel = null;
            }
            if ((n & 0x4000) != 0) {
                anime4KOptions = null;
            }
            if ((n & 0x8000) != 0) {
                onAnime4KSelected = null;
            }
            if ((n & 0x40000) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1085091342, (int)$dirty, (int)$dirty1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar (CommonPlayerControls.kt:613)");
            }
            float f = Dimens.INSTANCE.playerBottomIconSize-chRvn1I($composer, 6);
            float other$iv = controlScale;
            float iconSize = Dp.constructor-impl((float)(arg0$iv2 * other$iv + 0.0f));
            long l = Dimens.INSTANCE.playerBottomLabelSize-5XXgJZs($composer, 6);
            float other$iv2 = controlScale;
            TextUnitKt.checkArithmetic--R2X_6o((long)arg0$iv);
            long labelSize = TextUnitKt.pack((long)TextUnit.getRawType-impl((long)arg0$iv), (float)(TextUnit.getValue-impl((long)arg0$iv) * other$iv2));
            AnimeLanguage animeLanguage = AnimeLanguage.Companion.fromCode(selectedLanguage);
            if (animeLanguage == null) {
                animeLanguage = lang = AnimeLanguage.SUBTITULADO;
            }
            if ((it$iv = ($this$cache$iv2 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableState value$iv3 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                object = value$iv3;
            } else {
                object = it$iv;
            }
            $this$cache$iv2 = (MutableState)object;
            MutableState openMenu$delegate = $this$cache$iv2;
            State notifyControlMenu$delegate = SnapshotStateKt.rememberUpdatedState(onControlMenuChanged, (Composer)$composer, (int)(0xE & $dirty1 >> 18));
            if (CommonPlayerControlsKt.CommonControlsBottomBar$lambda$1((MutableState<ControlMenu>)openMenu$delegate) != null) {
                Object object2;
                $composer.startReplaceGroup(2033405598);
                Unit unit = Unit.INSTANCE;
                Composer composer = $composer;
                boolean invalid$iv = $composer.changed((Object)notifyControlMenu$delegate);
                Object it$iv2 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Unit unit2;
                    unit = unit2 = unit;
                    value$iv2 = arg_0 -> CommonPlayerControlsKt.CommonControlsBottomBar$lambda$4$0(notifyControlMenu$delegate, openMenu$delegate, arg_0);
                    $this$cache$iv.updateRememberedValue((Object)value$iv2);
                    object2 = value$iv2;
                } else {
                    object2 = it$iv2;
                }
                value$iv2 = (Function1)object2;
                EffectsKt.DisposableEffect((Object)unit, (Function1)value$iv2, (Composer)$composer, (int)6);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(2033549748);
                $composer.endReplaceGroup();
            }
            value$iv2 = modifier;
            $this$cache$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceEvenly();
            Alignment.Vertical invalid$iv = Alignment.Companion.getCenterVertically();
            it$iv = $composer;
            int $changed$iv = 0x1B0 | 0xE & $dirty1 >> 24;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)(0xE & $changed$iv >> 3 | 0x70 & $changed$iv >> 3));
            void $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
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
            void $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            IconButtonKt.IconButton(onVideoScaleToggle, null, (boolean)false, null, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1065404492, (boolean)true, (arg_0, arg_1) -> CommonPlayerControlsKt.CommonControlsBottomBar$lambda$5$0(controlScale, arg_0, arg_1), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)(0x180000 | 0xE & $dirty >> 24), (int)62);
            if (availableServers.size() > 1) {
                $composer2.startReplaceGroup(426812205);
                IconButtonKt.IconButton(onShowServerList, null, (boolean)false, null, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)310589073, (boolean)true, (arg_0, arg_1) -> CommonPlayerControlsKt.CommonControlsBottomBar$lambda$5$1(iconSize, arg_0, arg_1), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)(0x180000 | 0xE & $dirty >> 27), (int)62);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(427161048);
                $composer2.endReplaceGroup();
            }
            if (availableLanguages.size() > 1) {
                $composer2.startReplaceGroup(427269331);
                ButtonKt.TextButton(onShowLanguageList, null, (boolean)false, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1856394043, (boolean)true, (arg_0, arg_1, arg_2) -> CommonPlayerControlsKt.CommonControlsBottomBar$lambda$5$2(lang, controlScale, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)(0x30000000 | 0xE & $dirty1), (int)510);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(427766168);
                $composer2.endReplaceGroup();
            }
            ButtonKt.TextButton(onPreviousEpisode, null, (boolean)hasPreviousEpisode, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-808528691, (boolean)true, (arg_0, arg_1, arg_2) -> CommonPlayerControlsKt.CommonControlsBottomBar$lambda$5$3(hasPreviousEpisode, iconSize, labelSize, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)(0x30000000 | 0xE & $dirty >> 18 | 0x380 & $dirty << 3), (int)506);
            ButtonKt.TextButton(onNextEpisode, null, (boolean)hasNextEpisode, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)669056886, (boolean)true, (arg_0, arg_1, arg_2) -> CommonPlayerControlsKt.CommonControlsBottomBar$lambda$5$4(hasNextEpisode, iconSize, labelSize, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)(0x30000000 | 0xE & $dirty >> 21 | 0x380 & $dirty << 6), (int)506);
            float f2 = iconSize;
            long l2 = labelSize;
            float f3 = currentSpeed;
            Function1<? super Float, Unit> function12 = onSpeedChanged;
            boolean bl = CommonPlayerControlsKt.CommonControlsBottomBar$lambda$1((MutableState<ControlMenu>)openMenu$delegate) == ControlMenu.SPEED;
            Alignment $this$cache$iv3 = $composer2;
            Object it$iv32 = $this$cache$iv3.rememberedValue();
            if (it$iv32 == Composer.Companion.getEmpty()) {
                boolean it$iv32 = bl;
                Function1<? super Float, Unit> function13 = function12;
                float f4 = f3;
                long l3 = l2;
                float f5 = f2;
                Function1 function14 = arg_0 -> CommonPlayerControlsKt.CommonControlsBottomBar$lambda$5$5$0(openMenu$delegate, arg_0);
                f2 = f5;
                l2 = l3;
                f3 = f4;
                function12 = function13;
                bl = it$iv32;
                value$iv = function14;
                $this$cache$iv3.updateRememberedValue((Object)value$iv);
                function1 = value$iv;
            } else {
                function1 = value$iv;
            }
            value$iv = function1;
            CommonPlayerControlsKt.CommonSpeedSelector-BxJXsLU(f2, l2, f3, function12, bl, (Function1<? super Boolean, Unit>)value$iv, (Composer)$composer2, 0x30000 | 0x380 & $dirty1 | 0x1C00 & $dirty1 << 6);
            if (anime4KLabel != null && anime4KOptions != null && onAnime4KSelected != null) {
                Object object3;
                Object object4;
                Function0 value$iv4;
                void $composer3;
                void $composer$iv3;
                void measurePolicy$iv$iv2;
                void modifier$iv$iv2;
                $composer2.startReplaceGroup(429747223);
                void $composer$iv4 = $composer2;
                Modifier modifier$iv = (Modifier)Modifier.Companion;
                $this$cache$iv3 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv3, (boolean)false);
                void $composer$iv$iv2 = $composer$iv4;
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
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
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                void var71_58 = $composer$iv3 = $composer$iv$iv$iv2;
                BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
                void $this$cache$iv4 = $composer3;
                Object it$iv4 = $this$cache$iv4.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    value$iv4 = () -> CommonPlayerControlsKt.CommonControlsBottomBar$lambda$5$6$0$0(openMenu$delegate);
                    $this$cache$iv4.updateRememberedValue((Object)value$iv4);
                    object4 = value$iv4;
                } else {
                    object4 = it$iv4;
                }
                Function0 function03 = (Function0)object4;
                ButtonKt.TextButton((Function0)function03, null, (boolean)false, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1753696084, (boolean)true, (arg_0, arg_1, arg_2) -> CommonPlayerControlsKt.CommonControlsBottomBar$lambda$5$6$1(anime4KLabel, labelSize, arg_0, arg_1, arg_2), (Composer)$composer3, (int)54)), (Composer)$composer3, (int)0x30000006, (int)510);
                boolean bl2 = CommonPlayerControlsKt.CommonControlsBottomBar$lambda$1((MutableState<ControlMenu>)openMenu$delegate) == ControlMenu.ANIME_4K;
                $this$cache$iv4 = $composer3;
                it$iv4 = $this$cache$iv4.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    boolean bl3 = bl2;
                    Function0 function04 = () -> CommonPlayerControlsKt.CommonControlsBottomBar$lambda$5$6$2$0(openMenu$delegate);
                    bl2 = bl3;
                    value$iv4 = function04;
                    $this$cache$iv4.updateRememberedValue((Object)value$iv4);
                    object3 = value$iv4;
                } else {
                    object3 = it$iv4;
                }
                function03 = (Function0)object3;
                SkikoMenu_skikoKt.DropdownMenu-IlH_yew((boolean)bl2, (Function0)function03, null, (long)0L, null, null, null, (long)0L, (float)0.0f, (float)0.0f, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-3011604, (boolean)true, (arg_0, arg_1, arg_2) -> CommonPlayerControlsKt.CommonControlsBottomBar$lambda$5$6$3(anime4KOptions, onAnime4KSelected, anime4KLabel, openMenu$delegate, arg_0, arg_1, arg_2), (Composer)$composer3, (int)54)), (Composer)$composer3, (int)48, (int)48, (int)2044);
                $composer$iv$iv$iv2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(431101272);
                $composer2.endReplaceGroup();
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CommonPlayerControlsKt.CommonControlsBottomBar$lambda$6(bl, (boolean)var1_1, (VideoScaleMode)var2_2, (List)var3_3, availableLanguages, selectedLanguage, onPreviousEpisode, onNextEpisode, onVideoScaleToggle, onShowServerList, onShowLanguageList, onSpeedChanged, currentSpeed, anime4KLabel, anime4KOptions, onAnime4KSelected, onControlMenuChanged, controlScale, modifier, $changed, $changed1, n, arg_0, arg_1));
            return;
        }
    }

    private static List<Pair<Float, String>> getPlayerSpeedOptions() {
        return playerSpeedOptions;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1044149963, startOffset=30108, endOffset=31783)
    private static final void CommonSpeedSelector-BxJXsLU(float iconSize, long labelSize, float currentSpeed, Function1<? super Float, Unit> onSpeedChanged, boolean expanded, Function1<? super Boolean, Unit> onExpandedChange, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(1044149963);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(iconSize) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(labelSize) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(currentSpeed) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onSpeedChanged) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changed(expanded) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onExpandedChange) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            Object object;
            Object object2;
            Function0 $this$cache$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1044149963, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSpeedSelector (CommonPlayerControls.kt:778)");
            }
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Alignment alignment = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)false);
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
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            measurePolicy$iv$iv = $composer2;
            boolean invalid$iv = ($dirty & 0x70000) == 131072;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Function0 value$iv = () -> CommonPlayerControlsKt.CommonSpeedSelector_BxJXsLU$lambda$0$0$0(onExpandedChange);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            $this$cache$iv = (Function0)object2;
            ButtonKt.TextButton((Function0)$this$cache$iv, null, (boolean)false, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-229913842, (boolean)true, (arg_0, arg_1, arg_2) -> CommonPlayerControlsKt.CommonSpeedSelector_BxJXsLU$lambda$0$1(iconSize, currentSpeed, expanded, labelSize, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)0x30000000, (int)510);
            boolean bl = expanded;
            $this$cache$iv = $composer2;
            invalid$iv = ($dirty & 0x70000) == 131072;
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                invalid$iv = bl;
                it$iv = () -> CommonPlayerControlsKt.CommonSpeedSelector_BxJXsLU$lambda$0$2$0(onExpandedChange);
                bl = invalid$iv;
                Object value$iv = it$iv;
                $this$cache$iv.updateRememberedValue(value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            alignment = (Function0)object;
            SkikoMenu_skikoKt.DropdownMenu-IlH_yew((boolean)bl, (Function0)alignment, null, (long)0L, null, null, null, (long)0L, (float)0.0f, (float)0.0f, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-735968394, (boolean)true, (arg_0, arg_1, arg_2) -> CommonPlayerControlsKt.CommonSpeedSelector_BxJXsLU$lambda$0$3(currentSpeed, onSpeedChanged, onExpandedChange, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)(0xE & $dirty >> 12), (int)48, (int)2044);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_2;
            void var1_1;
            float f;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CommonPlayerControlsKt.CommonSpeedSelector_BxJXsLU$lambda$1(f, (long)var1_1, (float)var3_2, onSpeedChanged, expanded, onExpandedChange, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final boolean PlayerSkipIntroOutroButton$lambda$1(State<Boolean> $focused$delegate) {
        State<Boolean> state2 = $focused$delegate;
        return (Boolean)state2.getValue();
    }

    private static final ControlMenu CommonControlsBottomBar$lambda$1(MutableState<ControlMenu> $openMenu$delegate) {
        State state2 = (State)$openMenu$delegate;
        return (ControlMenu)((Object)state2.getValue());
    }

    /*
     * WARNING - void declaration
     */
    private static final void CommonControlsBottomBar$lambda$2(MutableState<ControlMenu> $openMenu$delegate, ControlMenu controlMenu) {
        void var1_1;
        MutableState<ControlMenu> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final Function1<Function0<Unit>, Unit> CommonControlsBottomBar$lambda$3(State<? extends Function1<? super Function0<Unit>, Unit>> $notifyControlMenu$delegate) {
        State<? extends Function1<? super Function0<Unit>, Unit>> state2 = $notifyControlMenu$delegate;
        return (Function1)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=510907263, startOffset=5170, endOffset=6383)
    private static final Unit PlayerSkipIntroOutroButton$lambda$2(float $controlScale, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            void var2_4;
            long l;
            long l2;
            void var3_8;
            long l3;
            long l4;
            void arg0$iv;
            void $composer2;
            void measurePolicy$iv$iv22;
            void modifier$iv$iv;
            void $composer$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            void arg0$iv32;
            void arg0$iv22;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)510907263, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerSkipIntroOutroButton.<anonymous> (CommonPlayerControls.kt:106)");
            }
            float $changed2 = Dp.constructor-impl((float)14.0f);
            float other$iv = $controlScale;
            Modifier arg0$iv22 = PaddingKt.padding-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)(arg0$iv22 * other$iv + 0.0f)), (float)($controlScale < 1.0f ? Dp.constructor-impl((float)5.0f) : Dp.constructor-impl((float)10.0f)));
            other$iv = Dp.constructor-impl((float)8.0f);
            float other$iv22 = $controlScale;
            Arrangement.Horizontal arg0$iv32 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)(arg0$iv32 * other$iv22 + 0.0f)));
            Alignment.Vertical other$iv22 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)48);
            void $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv22, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            float measurePolicy$iv$iv22 = Dp.constructor-impl((float)18.0f);
            float other$iv3 = $controlScale;
            IconKt.Icon-ww6aTOc((ImageVector)RedoKt.getRedo((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE), (String)StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_skip_intro_outro(Res.string.INSTANCE), (Composer)$composer2, (int)0), (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)(arg0$iv * other$iv3 + 0.0f))), (long)0L, (Composer)$composer2, (int)0, (int)8);
            TextStyle label = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getLabelLarge();
            long l5 = l4 = label.getFontSize-XSAIIZE();
            if (!(TextUnit.getRawType-impl((long)l4) == 0L)) {
                void arg0$iv4;
                l4 = label.getFontSize-XSAIIZE();
                other$iv3 = $controlScale;
                TextUnitKt.checkArithmetic--R2X_6o((long)arg0$iv4);
                l3 = TextUnitKt.pack((long)TextUnit.getRawType-impl((long)arg0$iv4), (float)(TextUnit.getValue-impl((long)arg0$iv4) * other$iv3));
            } else {
                l3 = label.getFontSize-XSAIIZE();
            }
            long l6 = l3;
            FontWeight other$iv32 = FontWeight.Companion.getBold();
            TextKt.Text-Nvy7gAk((String)"Saltar OP/ED", null, (long)0L, null, (long)l6, null, (FontWeight)other$iv32, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)var3_8, (Composer)$composer2, (int)1572870, (int)0, (int)130990);
            TextStyle duration = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getLabelMedium();
            long l7 = l2 = duration.getFontSize-XSAIIZE();
            if (!(TextUnit.getRawType-impl((long)l2) == 0L)) {
                float f;
                void arg0$iv5;
                l2 = duration.getFontSize-XSAIIZE();
                TextUnitKt.checkArithmetic--R2X_6o((long)arg0$iv5);
                l = TextUnitKt.pack((long)TextUnit.getRawType-impl((long)arg0$iv5), (float)(TextUnit.getValue-impl((long)arg0$iv5) * f));
            } else {
                l = duration.getFontSize-XSAIIZE();
            }
            long l8 = l;
            TextKt.Text-Nvy7gAk((String)"+85 s", null, (long)0L, null, (long)l8, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)duration, (Composer)var2_4, (int)0, (int)0, (int)131054);
            var1_1.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerSkipIntroOutroButton$lambda$3(Function0 $onClick, boolean $enabled, float $controlScale, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CommonPlayerControlsKt.PlayerSkipIntroOutroButton((Function0<Unit>)$onClick, (boolean)var1_1, (float)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)), $$default);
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

    private static final Unit CommonPlayerControls_EMQ2aAM$lambda$4$0(Function0 $onToggleVisibility) {
        $onToggleVisibility.invoke();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=86191024, startOffset=9796, endOffset=11383)
    private static final Unit CommonPlayerControls_EMQ2aAM$lambda$5$0(boolean $desktop, String $animeName, int $episodeNumber, ResolvedServer $currentServer, String $selectedLanguage, Function0 $onNavigateBack, Function0 $onToggleControlsLock, Function0 $onCastClick, float $controlScale, float $headerInset, PlaybackState $playbackState, Function0 $onPlay, Function0 $onPause, Function1 $onSeekTo, Function1 $onSeekBy, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimatedVisibility, (String)"$this$AnimatedVisibility");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            boolean bl;
            void $composer2;
            void var2_2;
            Modifier modifier;
            void var3_3;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Modifier modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)86191024, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonPlayerControls.<anonymous>.<anonymous> (CommonPlayerControls.kt:225)");
            }
            Modifier modifier3 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            if ($desktop) {
                $this$AnimatedVisibility = (Modifier)Modifier.Companion;
                modifier2 = DrawModifierKt.drawWithCache((Modifier)$this$AnimatedVisibility, CommonPlayerControlsKt::playerEdgeShading$lambda$0);
            } else {
                modifier2 = BackgroundKt.background-bw27NRU$default((Modifier)((Modifier)Modifier.Companion), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            }
            $this$AnimatedVisibility = modifier3.then(modifier2);
            Composer $composer$iv = $composer;
            $composer = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$composer, (boolean)false);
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
            BoxScope $this$CommonPlayerControls_EMQ2aAM_u24lambda_u245_u240_u240 = (BoxScope)BoxScopeInstance.INSTANCE;
            void v2 = var3_3;
            CommonPlayerControlsKt.CommonControlsTopBar((String)modifier, (int)var2_2, v2 != null ? v2.getServerName() : null, $selectedLanguage, (Function0<Unit>)$onNavigateBack, (Function0<Unit>)$onToggleControlsLock, (Function0<Unit>)$onCastClick, $controlScale, PaddingKt.padding-qDBjuR0$default((Modifier)$this$CommonPlayerControls_EMQ2aAM_u24lambda_u245_u240_u240.align(SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), Alignment.Companion.getTopCenter()), (float)0.0f, (float)$headerInset, (float)0.0f, (float)0.0f, (int)13, null), (Composer)$composer2, 0, 0);
            modifier = $this$CommonPlayerControls_EMQ2aAM_u24lambda_u245_u240_u240.align(SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), Alignment.Companion.getCenter());
            CommonPlayerControlsKt.CommonControlsCenter($playbackState, (Function0<Unit>)$onPlay, (Function0<Unit>)$onPause, (Function1<? super Long, Unit>)$onSeekTo, modifier, (Function1<? super Long, Unit>)$onSeekBy, bl, $controlScale, (Composer)$composer2, PlaybackState.$stable, 0);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var16_16;
            var16_16.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CommonPlayerControls_EMQ2aAM$lambda$5$1$0$0(Function1 $onSeekTo, PlaybackState $playbackState) {
        void var1_1;
        long l = var1_1.getDurationMs();
        long l2 = $playbackState.getPositionMs();
        long l3 = l2 + 85000L;
        $onSeekTo.invoke((Object)(l > 0L ? RangesKt.coerceAtMost((long)l3, (long)l) : l3));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1804925009, startOffset=11529, endOffset=11823)
    private static final Unit CommonPlayerControls_EMQ2aAM$lambda$5$1(Function1 $onSeekTo, PlaybackState $playbackState, float $controlScale, boolean enabled, Composer $composer, int $changed2) {
        int $dirty = $changed2;
        if (($changed2 & 6) == 0) {
            $dirty |= $composer.changed(enabled) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void var2_2;
            void var3_3;
            Object object;
            Function1 function1;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1804925009, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonPlayerControls.<anonymous>.<anonymous> (CommonPlayerControls.kt:269)");
            }
            Composer $changed2 = $composer;
            boolean invalid$iv = $composer.changed((Object)$onSeekTo) | $composer.changedInstance((Object)$playbackState);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                void var1_1;
                Function1 value$iv = () -> CommonPlayerControlsKt.CommonPlayerControls_EMQ2aAM$lambda$5$1$0$0($onSeekTo, (PlaybackState)var1_1);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = function1;
            } else {
                object = it$iv;
            }
            function1 = (Function0)object;
            CommonPlayerControlsKt.PlayerSkipIntroOutroButton((Function0<Unit>)function1, (boolean)var3_3, (float)var2_2, $composer, 0x70 & $dirty << 3, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1775045271, startOffset=12113, endOffset=13802)
    private static final Unit CommonPlayerControls_EMQ2aAM$lambda$5$2(PlaybackState $playbackState, String $selectedLanguage, Function1 $onSeekTo, boolean $desktop, Function1 $onScrubbingChanged, float $controlScale, boolean $hasNextEpisode, boolean $hasPreviousEpisode, VideoScaleMode $videoScaleMode, List $availableServers, List $availableLanguages, Function0 $onPreviousEpisode, Function0 $onNextEpisode, Function0 $onVideoScaleToggle, Function0 $onShowServerList, Function0 $onShowLanguageList, Function1 $onSpeedChanged, float $currentSpeed, String $anime4KLabel, List $anime4KOptions, Function1 $onAnime4KSelected, Function1 $onControlMenuChanged, ColumnScope $this$PlayerFooter, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$PlayerFooter, (String)"$this$PlayerFooter");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var1_1;
            void var3_3;
            void var2_2;
            PlaybackState playbackState;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1775045271, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonPlayerControls.<anonymous>.<anonymous> (CommonPlayerControls.kt:282)");
            }
            long l = $playbackState.getPositionMs();
            long l2 = $playbackState.getDurationMs();
            long l3 = playbackState.getBufferedPositionMs();
            playbackState = PaddingKt.padding-qDBjuR0$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)4.0f), (int)7, null);
            CommonSeekbarKt.CommonSeekbar(l, l2, l3, $selectedLanguage, (Function1<? super Long, Unit>)var2_2, (Modifier)playbackState, (boolean)var3_3, (Function1<? super Boolean, Unit>)$onScrubbingChanged, $controlScale, $composer, 196608, 0);
            CommonPlayerControlsKt.CommonControlsBottomBar($hasNextEpisode, $hasPreviousEpisode, $videoScaleMode, $availableServers, $availableLanguages, (String)var1_1, (Function0<Unit>)$onPreviousEpisode, (Function0<Unit>)$onNextEpisode, (Function0<Unit>)$onVideoScaleToggle, (Function0<Unit>)$onShowServerList, (Function0<Unit>)$onShowLanguageList, (Function1<? super Float, Unit>)$onSpeedChanged, $currentSpeed, $anime4KLabel, $anime4KOptions, (Function1<? super String, Unit>)$onAnime4KSelected, (Function1<? super Function0<Unit>, Unit>)$onControlMenuChanged, $controlScale, SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), $composer, 0, 0x6000000, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CommonPlayerControls_EMQ2aAM$lambda$6(PlaybackState $playbackState, String $animeName, int $episodeNumber, boolean $isVisible, boolean $isControlsLocked, ResolvedServer $currentServer, List $availableServers, String $selectedLanguage, List $availableLanguages, boolean $hasNextEpisode, boolean $hasPreviousEpisode, VideoScaleMode $videoScaleMode, Function0 $onToggleVisibility, Function0 $onPlay, Function0 $onPause, Function1 $onSeekTo, Function0 $onNavigateBack, Function0 $onNextEpisode, Function0 $onPreviousEpisode, Function0 $onShowServerList, Function0 $onShowLanguageList, Function0 $onVideoScaleToggle, Function0 $onToggleControlsLock, Function1 $onSpeedChanged, float $currentSpeed, boolean $speedBoostEnabled, Function0 $onSpeedBoostStart, Function0 $onSpeedBoostEnd, String $anime4KLabel, List $anime4KOptions, Function1 $onAnime4KSelected, Function0 $onCastClick, Function1 $onControlMenuChanged, Function1 $onScrubbingChanged, Modifier $modifier, boolean $desktop, Function1 $onSeekBy, Function1 $onSideSeek, Function1 $canChainSideSeek, Function2 $countdown, float $controlScale, float $headerInset, float $footerLift, int $$changed, int $$changed1, int $$changed2, int $$changed3, int $$changed4, int $$default, int $$default1, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CommonPlayerControlsKt.CommonPlayerControls-EMQ2aAM($playbackState, (String)var1_1, (int)var2_2, (boolean)var3_3, $isControlsLocked, $currentServer, $availableServers, $selectedLanguage, $availableLanguages, $hasNextEpisode, $hasPreviousEpisode, $videoScaleMode, (Function0<Unit>)$onToggleVisibility, (Function0<Unit>)$onPlay, (Function0<Unit>)$onPause, (Function1<? super Long, Unit>)$onSeekTo, (Function0<Unit>)$onNavigateBack, (Function0<Unit>)$onNextEpisode, (Function0<Unit>)$onPreviousEpisode, (Function0<Unit>)$onShowServerList, (Function0<Unit>)$onShowLanguageList, (Function0<Unit>)$onVideoScaleToggle, (Function0<Unit>)$onToggleControlsLock, (Function1<? super Float, Unit>)$onSpeedChanged, $currentSpeed, $speedBoostEnabled, (Function0<Unit>)$onSpeedBoostStart, (Function0<Unit>)$onSpeedBoostEnd, $anime4KLabel, $anime4KOptions, (Function1<? super String, Unit>)$onAnime4KSelected, (Function0<Unit>)$onCastClick, (Function1<? super Function0<Unit>, Unit>)$onControlMenuChanged, (Function1<? super Boolean, Unit>)$onScrubbingChanged, $modifier, $desktop, (Function1<? super Long, Unit>)$onSeekBy, (Function1<? super Long, Unit>)$onSideSeek, (Function1<? super Long, Boolean>)$canChainSideSeek, (Function2<? super Composer, ? super Integer, Unit>)$countdown, $controlScale, $headerInset, $footerLift, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), RecomposeScopeImplKt.updateChangedFlags((int)$$changed1), RecomposeScopeImplKt.updateChangedFlags((int)$$changed2), RecomposeScopeImplKt.updateChangedFlags((int)$$changed3), RecomposeScopeImplKt.updateChangedFlags((int)$$changed4), $$default, $$default1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit playerEdgeShading$lambda$0$0(Brush $topFade, float $top, Brush $bottomFade, float $bottom, DrawScope $this$onDrawBehind) {
        void var2_2;
        void var3_3;
        Brush brush;
        void val1$iv$iv322;
        void width$iv22;
        void var1_1;
        long l;
        Intrinsics.checkNotNullParameter((Object)$this$onDrawBehind, (String)"$this$onDrawBehind");
        long l2 = l = $this$onDrawBehind.getSize-NH-jbRc();
        int n = (int)(l >> 32);
        float f = Float.intBitsToFloat(n);
        float height$iv = var1_1;
        void var8_10 = width$iv22;
        float val2$iv$iv = height$iv;
        long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv322);
        long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
        DrawScope.drawRect-AsUm42w$default((DrawScope)$this$onDrawBehind, (Brush)brush, (long)0L, (long)Size.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)0.0f, null, null, (int)0, (int)122, null);
        val2$iv$iv = height$iv = $bottom;
        v1$iv$iv = Float.floatToRawIntBits(0.0f);
        v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
        long l3 = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
        long val1$iv$iv322 = width$iv22 = $this$onDrawBehind.getSize-NH-jbRc();
        int v1$iv$iv2 = (int)(width$iv22 >> 32);
        float width$iv22 = Float.intBitsToFloat(v1$iv$iv2);
        long val2$iv$iv2 = height$iv = $this$onDrawBehind.getSize-NH-jbRc();
        int n2 = (int)height$iv;
        height$iv = Float.intBitsToFloat(n2) - var3_3;
        float val1$iv$iv322 = width$iv22;
        val2$iv$iv = height$iv;
        v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv322);
        v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
        DrawScope.drawRect-AsUm42w$default((DrawScope)$this$onDrawBehind, (Brush)var2_2, (long)l3, (long)Size.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)0.0f, null, null, (int)0, (int)120, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final DrawResult playerEdgeShading$lambda$0(CacheDrawScope $this$drawWithCache) {
        void var2_2;
        void var1_8;
        void var3_10;
        CacheDrawScope cacheDrawScope;
        long l;
        long l2;
        long l3;
        Intrinsics.checkNotNullParameter((Object)$this$drawWithCache, (String)"$this$drawWithCache");
        long l4 = l3 = $this$drawWithCache.getSize-NH-jbRc();
        int n = (int)l3;
        float top = Float.intBitsToFloat(n) * 0.34f;
        long l5 = l2 = $this$drawWithCache.getSize-NH-jbRc();
        int n2 = (int)l2;
        float bottom = Float.intBitsToFloat(n2) * 0.6f;
        Object[] objectArray = new Color[2];
        Object[] objectArray2 = objectArray;
        objectArray[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.88f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
        objectArray2[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
        Brush topFade = Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (float)0.0f, (float)top, (int)0, (int)10, null);
        Object[] objectArray3 = new Color[2];
        Object[] objectArray4 = objectArray3;
        objectArray3[0] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
        objectArray4[1] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.94f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
        long l6 = l = $this$drawWithCache.getSize-NH-jbRc();
        int n3 = (int)l;
        Brush bottomFade = Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray4), (float)bottom, (float)Float.intBitsToFloat(n3), (int)0, (int)8, null);
        return cacheDrawScope.onDrawBehind(arg_0 -> CommonPlayerControlsKt.playerEdgeShading$lambda$0$0((Brush)var3_10, (float)var1_8, bottomFade, (float)var2_2, arg_0));
    }

    private static final Unit CommonLockedOverlay$lambda$1$0(Function0 $onUnlock) {
        $onUnlock.invoke();
        return Unit.INSTANCE;
    }

    private static final Unit CommonLockedOverlay$lambda$2$0(Function0 $onUnlock) {
        $onUnlock.invoke();
        return Unit.INSTANCE;
    }

    private static final Unit CommonLockedOverlay$lambda$3$0(Function0 $onToggleVisibility) {
        $onToggleVisibility.invoke();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CommonLockedOverlay$lambda$5(boolean $isVisible, Function0 $onToggleVisibility, Function0 $onUnlock, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CommonPlayerControlsKt.CommonLockedOverlay($isVisible, (Function0<Unit>)var1_1, (Function0<Unit>)var2_2, (Modifier)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1713929988, startOffset=19609, endOffset=19901)
    private static final Unit CommonControlsTopBar$lambda$0$2$0(float $actionIconSize, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            float f;
            if (ComposerKt.isTraceInProgress()) {
                void var2_3;
                ComposerKt.traceEventStart((int)1713929988, (int)var2_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsTopBar.<anonymous>.<anonymous>.<anonymous> (CommonPlayerControls.kt:483)");
            }
            ImageVector imageVector = CastKt.getCast((Icons.Rounded)Icons.Rounded.INSTANCE);
            String string2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_cast(Res.string.INSTANCE), (Composer)$composer, (int)0);
            long l = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)f);
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)string2, (Modifier)modifier, (long)l, (Composer)$composer, (int)3072, (int)0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_2;
            var1_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=292464575, startOffset=19957, endOffset=20262)
    private static final Unit CommonControlsTopBar$lambda$0$2$1(float $actionIconSize, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            float f;
            if (ComposerKt.isTraceInProgress()) {
                void var2_3;
                ComposerKt.traceEventStart((int)292464575, (int)var2_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsTopBar.<anonymous>.<anonymous>.<anonymous> (CommonPlayerControls.kt:491)");
            }
            ImageVector imageVector = LockOpenKt.getLockOpen((Icons.Filled)Icons.INSTANCE.getDefault());
            String string2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_lock_controls(Res.string.INSTANCE), (Composer)$composer, (int)0);
            long l = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)f);
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)string2, (Modifier)modifier, (long)l, (Composer)$composer, (int)3072, (int)0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_2;
            var1_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CommonControlsTopBar$lambda$1(String $animeName, int $episodeNumber, String $serverName, String $selectedLanguage, Function0 $onNavigateBack, Function0 $onToggleControlsLock, Function0 $onCastClick, float $controlScale, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CommonPlayerControlsKt.CommonControlsTopBar($animeName, (int)var1_1, (String)var2_2, (String)var3_3, (Function0<Unit>)$onNavigateBack, (Function0<Unit>)$onToggleControlsLock, (Function0<Unit>)$onCastClick, $controlScale, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CommonControlsCenter$lambda$0$0$0(Function1 $onSeekBy, Function1 $onSeekTo, PlaybackState $playbackState) {
        Function1 function1 = $onSeekBy;
        if (function1 != null) {
            function1.invoke((Object)-10000L);
        } else {
            void var2_2;
            void var1_1;
            var1_1.invoke((Object)(var2_2.getPositionMs() - 10000L));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-949805994, startOffset=21182, endOffset=21452)
    private static final Unit CommonControlsCenter$lambda$0$1(float $rewindSize, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            float f;
            if (ComposerKt.isTraceInProgress()) {
                void var2_3;
                ComposerKt.traceEventStart((int)-949805994, (int)var2_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsCenter.<anonymous>.<anonymous> (CommonPlayerControls.kt:530)");
            }
            ImageVector imageVector = Replay10Kt.getReplay10((Icons.Rounded)Icons.Rounded.INSTANCE);
            String string2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_rewind_ten(Res.string.INSTANCE), (Composer)$composer, (int)0);
            long l = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)f);
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)string2, (Modifier)modifier, (long)l, (Composer)$composer, (int)3072, (int)0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_2;
            var1_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=145145562, startOffset=21880, endOffset=22175)
    private static final Unit CommonControlsCenter$lambda$0$2(float $playPauseSize, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            float f;
            if (ComposerKt.isTraceInProgress()) {
                void var2_3;
                ComposerKt.traceEventStart((int)145145562, (int)var2_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsCenter.<anonymous>.<anonymous> (CommonPlayerControls.kt:549)");
            }
            ImageVector imageVector = ReplayKt.getReplay((Icons.Rounded)Icons.Rounded.INSTANCE);
            String string2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_repeat(Res.string.INSTANCE), (Composer)$composer, (int)0);
            long l = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)f);
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)string2, (Modifier)modifier, (long)l, (Composer)$composer, (int)3072, (int)0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_2;
            var1_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CommonControlsCenter$lambda$0$3$0(PlaybackState $playbackState, Function0 $onPause, Function0 $onPlay) {
        if ($playbackState.isPlaying()) {
            void var1_1;
            var1_1.invoke();
        } else {
            void var2_2;
            var2_2.invoke();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1414572282, startOffset=22380, endOffset=22767)
    private static final Unit CommonControlsCenter$lambda$0$4(PlaybackState $playbackState, float $playPauseSize, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var1_1;
            String string2;
            if (ComposerKt.isTraceInProgress()) {
                void var3_4;
                ComposerKt.traceEventStart((int)1414572282, (int)var3_4, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsCenter.<anonymous>.<anonymous> (CommonPlayerControls.kt:561)");
            }
            ImageVector imageVector = $playbackState.isPlaying() ? PauseKt.getPause((Icons.Rounded)Icons.Rounded.INSTANCE) : PlayArrowKt.getPlayArrow((Icons.Rounded)Icons.Rounded.INSTANCE);
            string2 = ((PlaybackState)((Object)string2)).isPlaying() ? "Pausar" : "Reproducir";
            long l = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)var1_1);
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)string2, (Modifier)modifier, (long)l, (Composer)$composer, (int)3072, (int)0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_3;
            var2_3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CommonControlsCenter$lambda$0$5$0(Function1 $onSeekBy, Function1 $onSeekTo, PlaybackState $playbackState) {
        Function1 function1 = $onSeekBy;
        if (function1 != null) {
            function1.invoke((Object)10000L);
        } else {
            void var2_2;
            void var1_1;
            var1_1.invoke((Object)(var2_2.getPositionMs() + 10000L));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1339138163, startOffset=22989, endOffset=23261)
    private static final Unit CommonControlsCenter$lambda$0$6(float $rewindSize, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            float f;
            if (ComposerKt.isTraceInProgress()) {
                void var2_3;
                ComposerKt.traceEventStart((int)-1339138163, (int)var2_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsCenter.<anonymous>.<anonymous> (CommonPlayerControls.kt:576)");
            }
            ImageVector imageVector = Forward10Kt.getForward10((Icons.Rounded)Icons.Rounded.INSTANCE);
            String string2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_forward_ten(Res.string.INSTANCE), (Composer)$composer, (int)0);
            long l = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)f);
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)string2, (Modifier)modifier, (long)l, (Composer)$composer, (int)3072, (int)0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_2;
            var1_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CommonControlsCenter$lambda$1(PlaybackState $playbackState, Function0 $onPlay, Function0 $onPause, Function1 $onSeekTo, Modifier $modifier, Function1 $onSeekBy, boolean $desktop, float $controlScale, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CommonPlayerControlsKt.CommonControlsCenter($playbackState, (Function0<Unit>)var1_1, (Function0<Unit>)var2_2, (Function1<? super Long, Unit>)var3_3, $modifier, (Function1<? super Long, Unit>)$onSeekBy, $desktop, $controlScale, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit CommonControlsBottomBar$lambda$4$0$0(MutableState $openMenu$delegate) {
        CommonPlayerControlsKt.CommonControlsBottomBar$lambda$2((MutableState<ControlMenu>)$openMenu$delegate, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final DisposableEffectResult CommonControlsBottomBar$lambda$4$0(State $notifyControlMenu$delegate, MutableState $openMenu$delegate, DisposableEffectScope $this$DisposableEffect) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$DisposableEffect, (String)"$this$DisposableEffect");
        CommonPlayerControlsKt.CommonControlsBottomBar$lambda$3((State<? extends Function1<? super Function0<Unit>, Unit>>)$notifyControlMenu$delegate).invoke(() -> CommonPlayerControlsKt.CommonControlsBottomBar$lambda$4$0$0((MutableState)var1_1));
        return new DisposableEffectResult(state2){
            private /* synthetic */ State $notifyControlMenu$delegate$inlined;
            {
                this.$notifyControlMenu$delegate$inlined = state2;
            }

            public final void dispose() {
                CommonPlayerControlsKt.access$CommonControlsBottomBar$lambda$3(this.$notifyControlMenu$delegate$inlined).invoke(null);
            }
        };
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1065404492, startOffset=24977, endOffset=25289)
    private static final Unit CommonControlsBottomBar$lambda$5$0(float $controlScale, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            float f;
            void arg0$iv;
            if (ComposerKt.isTraceInProgress()) {
                void var2_3;
                ComposerKt.traceEventStart((int)1065404492, (int)var2_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar.<anonymous>.<anonymous> (CommonPlayerControls.kt:633)");
            }
            ImageVector imageVector = AspectRatioKt.getAspectRatio((Icons.Filled)Icons.INSTANCE.getDefault());
            String string2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_video_scale(Res.string.INSTANCE), (Composer)$composer, (int)0);
            long l = Color.Companion.getWhite-0d7_KjU();
            float f2 = Dimens.INSTANCE.playerFullscreenIconSize-chRvn1I($composer, 6);
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)(arg0$iv * f + 0.0f)));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)string2, (Modifier)modifier, (long)l, (Composer)$composer, (int)3072, (int)0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_2;
            var1_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=310589073, startOffset=25431, endOffset=25731)
    private static final Unit CommonControlsBottomBar$lambda$5$1(float $iconSize, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            float f;
            if (ComposerKt.isTraceInProgress()) {
                void var2_3;
                ComposerKt.traceEventStart((int)310589073, (int)var2_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar.<anonymous>.<anonymous> (CommonPlayerControls.kt:644)");
            }
            ImageVector imageVector = SwapHorizKt.getSwapHoriz((Icons.Filled)Icons.INSTANCE.getDefault());
            String string2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_change_server(Res.string.INSTANCE), (Composer)$composer, (int)0);
            long l = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)f);
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)string2, (Modifier)modifier, (long)l, (Composer)$composer, (int)3072, (int)0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_2;
            var1_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1856394043, startOffset=25889, endOffset=26341)
    private static final Unit CommonControlsBottomBar$lambda$5$2(AnimeLanguage $lang, float $controlScale, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var0_1;
            void var1_2;
            float arg0$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1856394043, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar.<anonymous>.<anonymous> (CommonPlayerControls.kt:656)");
            }
            float f = Dp.constructor-impl((float)22.0f);
            float other$iv = $controlScale;
            float f2 = Dp.constructor-impl((float)(arg0$iv * other$iv + 0.0f));
            arg0$iv = Dp.constructor-impl((float)14.0f);
            other$iv = $controlScale;
            LanguageFlagIconKt.LanguageFlagIcon-mkeQTyY($lang, null, f2, Dp.constructor-impl((float)(arg0$iv * other$iv + 0.0f)), Dp.constructor-impl((float)2.0f), $composer, 24576, 2);
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer, (int)6);
            String string2 = $lang.getShortName();
            long l = $lang.getPrimaryColor-0d7_KjU();
            long arg0$iv2 = Dimens.INSTANCE.playerLanguageLabelSize-5XXgJZs($composer, 6);
            void other$iv2 = var1_2;
            TextUnitKt.checkArithmetic--R2X_6o((long)arg0$iv2);
            TextKt.Text-Nvy7gAk((String)string2, null, (long)l, null, (long)TextUnitKt.pack((long)TextUnit.getRawType-impl((long)arg0$iv2), (float)(TextUnit.getValue-impl((long)arg0$iv2) * var0_1)), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0x180000, (int)0, (int)262058);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var3_4;
            var3_4.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-808528691, startOffset=26539, endOffset=27080)
    private static final Unit CommonControlsBottomBar$lambda$5$3(boolean $hasPreviousEpisode, float $iconSize, long $labelSize, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var2_3;
            boolean bl;
            void var1_1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-808528691, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar.<anonymous>.<anonymous> (CommonPlayerControls.kt:672)");
            }
            ImageVector imageVector = SkipPreviousKt.getSkipPrevious((Icons.Rounded)Icons.Rounded.INSTANCE);
            String string2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_previous_episode(Res.string.INSTANCE), (Composer)$composer, (int)0);
            long l = $hasPreviousEpisode ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getGray-0d7_KjU();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)var1_1);
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)string2, (Modifier)modifier, (long)l, (Composer)$composer, (int)0, (int)0);
            TextKt.Text-Nvy7gAk((String)"Ant", null, (long)(bl ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getGray-0d7_KjU()), null, (long)var2_3, null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)1572870, (int)0, (int)262058);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=669056886, startOffset=27256, endOffset=27781)
    private static final Unit CommonControlsBottomBar$lambda$5$4(boolean $hasNextEpisode, float $iconSize, long $labelSize, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var2_3;
            boolean bl;
            void var1_1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)669056886, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar.<anonymous>.<anonymous> (CommonPlayerControls.kt:691)");
            }
            ImageVector imageVector = SkipNextKt.getSkipNext((Icons.Rounded)Icons.Rounded.INSTANCE);
            String string2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_next_episode(Res.string.INSTANCE), (Composer)$composer, (int)0);
            long l = $hasNextEpisode ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getGray-0d7_KjU();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)var1_1);
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)string2, (Modifier)modifier, (long)l, (Composer)$composer, (int)0, (int)0);
            TextKt.Text-Nvy7gAk((String)"Sgt", null, (long)(bl ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getGray-0d7_KjU()), null, (long)var2_3, null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)1572870, (int)0, (int)262058);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CommonControlsBottomBar$lambda$5$5$0(MutableState $openMenu$delegate, boolean it) {
        void var1_1;
        CommonPlayerControlsKt.CommonControlsBottomBar$lambda$2((MutableState<ControlMenu>)$openMenu$delegate, var1_1 != false ? ControlMenu.SPEED : null);
        return Unit.INSTANCE;
    }

    private static final Unit CommonControlsBottomBar$lambda$5$6$0$0(MutableState $openMenu$delegate) {
        CommonPlayerControlsKt.CommonControlsBottomBar$lambda$2((MutableState<ControlMenu>)$openMenu$delegate, ControlMenu.ANIME_4K);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1753696084, startOffset=28398, endOffset=28655)
    private static final Unit CommonControlsBottomBar$lambda$5$6$1(String $anime4KLabel, long $labelSize, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var1_1;
            String string2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1753696084, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar.<anonymous>.<anonymous>.<anonymous> (CommonPlayerControls.kt:719)");
            }
            TextKt.Text-Nvy7gAk((String)string2, null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)var1_1, null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0x180180, (int)0, (int)262058);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit CommonControlsBottomBar$lambda$5$6$2$0(MutableState $openMenu$delegate) {
        CommonPlayerControlsKt.CommonControlsBottomBar$lambda$2((MutableState<ControlMenu>)$openMenu$delegate, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=184158261, startOffset=28970, endOffset=29448)
    private static final Unit CommonControlsBottomBar$lambda$5$6$3$0$0(String $label, String $anime4KLabel, String $key, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var2_2;
            void var1_1;
            String string2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)184158261, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CommonPlayerControls.kt:734)");
            }
            TextKt.Text-Nvy7gAk((String)$label, null, (long)0L, null, (long)0L, null, (FontWeight)(StringsKt.contains$default((CharSequence)$anime4KLabel, (CharSequence)string2, (boolean)false, (int)2, null) || Intrinsics.areEqual((Object)var1_1, (Object)"4K") && Intrinsics.areEqual((Object)var2_2, (Object)"OFF") ? FontWeight.Companion.getBold() : FontWeight.Companion.getNormal()), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262078);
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
    private static final Unit CommonControlsBottomBar$lambda$5$6$3$0$1$0(Function1 $onAnime4KSelected, String $key, MutableState $openMenu$delegate) {
        void var2_2;
        void var1_1;
        $onAnime4KSelected.invoke((Object)var1_1);
        CommonPlayerControlsKt.CommonControlsBottomBar$lambda$2((MutableState<ControlMenu>)var2_2, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-3011604, startOffset=28830, endOffset=29689)
    private static final Unit CommonControlsBottomBar$lambda$5$6$3(List $anime4KOptions, Function1 $onAnime4KSelected, String $anime4KLabel, MutableState $openMenu$delegate, ColumnScope $this$DropdownMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$DropdownMenu, (String)"$this$DropdownMenu");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Object object;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-3011604, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonControlsBottomBar.<anonymous>.<anonymous>.<anonymous> (CommonPlayerControls.kt:731)");
            }
            object = (Iterable)object;
            object = object.iterator();
            while (object.hasNext()) {
                Object object2;
                void $this$cache$iv;
                $this$DropdownMenu = object.next();
                $this$DropdownMenu = (Pair)$this$DropdownMenu;
                String key = (String)$this$DropdownMenu.component1();
                String label = (String)$this$DropdownMenu.component2();
                Function2 function2 = (Function2)ComposableLambdaKt.rememberComposableLambda((int)184158261, (boolean)true, (arg_0, arg_1) -> CommonPlayerControlsKt.CommonControlsBottomBar$lambda$5$6$3$0$0(label, $anime4KLabel, key, arg_0, arg_1), (Composer)$composer, (int)54);
                label = $composer;
                boolean invalid$iv = $composer.changed((Object)$onAnime4KSelected) | $composer.changed((Object)key);
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Function2 function22;
                    function2 = function22 = function2;
                    Function0 value$iv = () -> CommonPlayerControlsKt.CommonControlsBottomBar$lambda$5$6$3$0$1$0($onAnime4KSelected, key, $openMenu$delegate);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object2 = value$iv;
                } else {
                    object2 = it$iv;
                }
                Function0 function0 = (Function0)object2;
                SkikoMenu_skikoKt.DropdownMenuItem((Function2)function2, (Function0)function0, null, null, null, (boolean)false, null, null, null, (Composer)$composer, (int)6, (int)508);
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CommonControlsBottomBar$lambda$6(boolean $hasNextEpisode, boolean $hasPreviousEpisode, VideoScaleMode $videoScaleMode, List $availableServers, List $availableLanguages, String $selectedLanguage, Function0 $onPreviousEpisode, Function0 $onNextEpisode, Function0 $onVideoScaleToggle, Function0 $onShowServerList, Function0 $onShowLanguageList, Function1 $onSpeedChanged, float $currentSpeed, String $anime4KLabel, List $anime4KOptions, Function1 $onAnime4KSelected, Function1 $onControlMenuChanged, float $controlScale, Modifier $modifier, int $$changed, int $$changed1, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CommonPlayerControlsKt.CommonControlsBottomBar($hasNextEpisode, (boolean)var1_1, (VideoScaleMode)var2_2, (List<ResolvedServer>)var3_3, $availableLanguages, $selectedLanguage, (Function0<Unit>)$onPreviousEpisode, (Function0<Unit>)$onNextEpisode, (Function0<Unit>)$onVideoScaleToggle, (Function0<Unit>)$onShowServerList, (Function0<Unit>)$onShowLanguageList, (Function1<? super Float, Unit>)$onSpeedChanged, $currentSpeed, $anime4KLabel, $anime4KOptions, (Function1<? super String, Unit>)$onAnime4KSelected, (Function1<? super Function0<Unit>, Unit>)$onControlMenuChanged, $controlScale, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), RecomposeScopeImplKt.updateChangedFlags((int)$$changed1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit CommonSpeedSelector_BxJXsLU$lambda$0$0$0(Function1 $onExpandedChange) {
        $onExpandedChange.invoke((Object)Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-229913842, startOffset=30373, endOffset=30909)
    private static final Unit CommonSpeedSelector_BxJXsLU$lambda$0$1(float $iconSize, float $currentSpeed, boolean $expanded, long $labelSize, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var3_4;
            long l;
            void var1_2;
            void var2_3;
            float f;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-229913842, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSpeedSelector.<anonymous>.<anonymous> (CommonPlayerControls.kt:781)");
            }
            ImageVector imageVector = SlowMotionVideoKt.getSlowMotionVideo((Icons.Filled)Icons.INSTANCE.getDefault());
            String string2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_speed(Res.string.INSTANCE), (Composer)$composer, (int)0);
            long l2 = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)f);
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)string2, (Modifier)modifier, (long)l2, (Composer)$composer, (int)3072, (int)0);
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer, (int)6);
            String string3 = $currentSpeed + "x";
            if (var2_3 != false || !(var1_2 == 1.0f)) {
                $composer.startReplaceGroup(-1903855691);
                long l3 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU();
                $composer.endReplaceGroup();
                l = l3;
            } else {
                $composer.startReplaceGroup(-1903855085);
                $composer.endReplaceGroup();
                l = Color.Companion.getWhite-0d7_KjU();
            }
            TextKt.Text-Nvy7gAk((String)string3, null, (long)l, null, (long)var3_4, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262122);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit CommonSpeedSelector_BxJXsLU$lambda$0$2$0(Function1 $onExpandedChange) {
        $onExpandedChange.invoke((Object)Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CommonSpeedSelector_BxJXsLU$lambda$0$3$0$0$0(boolean $isSelected, SemanticsPropertyReceiver $this$semantics) {
        boolean bl;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$semantics, (String)"$this$semantics");
        SemanticsPropertiesKt.setSelected((SemanticsPropertyReceiver)var1_1, (boolean)bl);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1131711475, startOffset=31296, endOffset=31583)
    private static final Unit CommonSpeedSelector_BxJXsLU$lambda$0$3$0$1(float $speed, boolean $isSelected, String $description, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var2_2;
            void var1_1;
            float f;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1131711475, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSpeedSelector.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CommonPlayerControls.kt:804)");
            }
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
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
            TextKt.Text-Nvy7gAk((String)(f + "x"), null, (long)0L, null, (long)0L, null, (FontWeight)(var1_1 != false ? FontWeight.Companion.getBold() : FontWeight.Companion.getNormal()), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262078);
            TextKt.Text-Nvy7gAk((String)var2_2, null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall(), (Composer)var3_3, (int)0, (int)0, (int)131070);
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
    private static final Unit CommonSpeedSelector_BxJXsLU$lambda$0$3$0$2$0(Function1 $onSpeedChanged, float $speed, Function1 $onExpandedChange) {
        void var2_2;
        void var1_1;
        $onSpeedChanged.invoke((Object)Float.valueOf((float)var1_1));
        var2_2.invoke((Object)Boolean.FALSE);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-735968394, startOffset=31036, endOffset=31775)
    private static final Unit CommonSpeedSelector_BxJXsLU$lambda$0$3(float $currentSpeed, Function1 $onSpeedChanged, Function1 $onExpandedChange, ColumnScope $this$DropdownMenu, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$DropdownMenu, (String)"$this$DropdownMenu");
        if ($composer.shouldExecute(($changed2 & 0x11) != 16, $changed2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-735968394, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSpeedSelector.<anonymous>.<anonymous> (CommonPlayerControls.kt:799)");
            }
            Object object = playerSpeedOptions;
            object = object.iterator();
            while (object.hasNext()) {
                Object object2;
                Object object3;
                Function1 $this$cache$iv;
                Object $changed2 = object.next();
                $changed2 = (Pair)$changed2;
                float speed = ((Number)$changed2.component1()).floatValue();
                String description = (String)$changed2.component2();
                boolean isSelected = speed == $currentSpeed;
                Modifier modifier = (Modifier)Modifier.Companion;
                boolean bl = false;
                Composer composer = $composer;
                boolean invalid$iv2 = $composer.changed(isSelected);
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                    Modifier invalid$iv2 = modifier;
                    it$iv = arg_0 -> CommonPlayerControlsKt.CommonSpeedSelector_BxJXsLU$lambda$0$3$0$0$0(isSelected, arg_0);
                    modifier = invalid$iv2;
                    bl = false;
                    Object value$iv = it$iv;
                    $this$cache$iv.updateRememberedValue(value$iv);
                    object3 = value$iv;
                } else {
                    object3 = it$iv;
                }
                $this$cache$iv = (Function1)object3;
                Modifier modifier2 = SemanticsModifierKt.semantics$default((Modifier)modifier, (boolean)bl, (Function1)$this$cache$iv, (int)1, null);
                Function2 function2 = (Function2)ComposableLambdaKt.rememberComposableLambda((int)-1131711475, (boolean)true, (arg_0, arg_1) -> CommonPlayerControlsKt.CommonSpeedSelector_BxJXsLU$lambda$0$3$0$1(speed, isSelected, description, arg_0, arg_1), (Composer)$composer, (int)54);
                $this$cache$iv = $composer;
                boolean invalid$iv3 = $composer.changed((Object)$onSpeedChanged) | $composer.changed(speed) | $composer.changed((Object)$onExpandedChange);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv3 || it$iv == Composer.Companion.getEmpty()) {
                    function2 = invalid$iv3 = function2;
                    Function0 value$iv = () -> CommonPlayerControlsKt.CommonSpeedSelector_BxJXsLU$lambda$0$3$0$2$0($onSpeedChanged, speed, $onExpandedChange);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object2 = value$iv;
                } else {
                    object2 = it$iv;
                }
                composer = (Function0)object2;
                SkikoMenu_skikoKt.DropdownMenuItem((Function2)function2, (Function0)composer, (Modifier)modifier2, null, null, (boolean)false, null, null, null, (Composer)$composer, (int)6, (int)504);
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CommonSpeedSelector_BxJXsLU$lambda$1(float $iconSize, long $labelSize, float $currentSpeed, Function1 $onSpeedChanged, boolean $expanded, Function1 $onExpandedChange, int $$changed, Composer $composer, int $force) {
        void var3_2;
        void var1_1;
        CommonPlayerControlsKt.CommonSpeedSelector-BxJXsLU($iconSize, (long)var1_1, (float)var3_2, (Function1<? super Float, Unit>)$onSpeedChanged, $expanded, (Function1<? super Boolean, Unit>)$onExpandedChange, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Function1 access$CommonControlsBottomBar$lambda$3(State $notifyControlMenu$delegate) {
        return CommonPlayerControlsKt.CommonControlsBottomBar$lambda$3((State<? extends Function1<? super Function0<Unit>, Unit>>)$notifyControlMenu$delegate);
    }

    static {
        Object[] objectArray = new Pair[8];
        Object[] objectArray2 = objectArray;
        objectArray[0] = TuplesKt.to((Object)Float.valueOf(0.25f), (Object)"Muy lento");
        objectArray2[1] = TuplesKt.to((Object)Float.valueOf(0.5f), (Object)"Lento");
        objectArray2[2] = TuplesKt.to((Object)Float.valueOf(0.75f), (Object)"Algo lento");
        objectArray2[3] = TuplesKt.to((Object)Float.valueOf(1.0f), (Object)"Normal");
        objectArray2[4] = TuplesKt.to((Object)Float.valueOf(1.25f), (Object)"Algo r\u00e1pido");
        objectArray2[5] = TuplesKt.to((Object)Float.valueOf(1.5f), (Object)"R\u00e1pido");
        objectArray2[6] = TuplesKt.to((Object)Float.valueOf(1.75f), (Object)"M\u00e1s r\u00e1pido");
        objectArray2[7] = TuplesKt.to((Object)Float.valueOf(2.0f), (Object)"Muy r\u00e1pido");
        playerSpeedOptions = CollectionsKt.listOf((Object[])objectArray2);
    }
}

