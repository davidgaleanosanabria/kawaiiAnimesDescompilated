/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.DurationBasedAnimationSpec
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.animation.core.InfiniteRepeatableSpec
 *  androidx.compose.animation.core.InfiniteTransition
 *  androidx.compose.animation.core.InfiniteTransitionKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.BorderStroke
 *  androidx.compose.foundation.BorderStrokeKt
 *  androidx.compose.foundation.CanvasKt
 *  androidx.compose.foundation.ScrollKt
 *  androidx.compose.foundation.ScrollState
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.BoxWithConstraintsKt
 *  androidx.compose.foundation.layout.BoxWithConstraintsScope
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$AutoMirrored$Rounded
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.automirrored.rounded.VolumeUpKt
 *  androidx.compose.material.icons.rounded.CheckKt
 *  androidx.compose.material.icons.rounded.FastForwardKt
 *  androidx.compose.material.icons.rounded.Forward10Kt
 *  androidx.compose.material.icons.rounded.PauseKt
 *  androidx.compose.material.icons.rounded.PlayArrowKt
 *  androidx.compose.material.icons.rounded.Replay10Kt
 *  androidx.compose.material.icons.rounded.SkipNextKt
 *  androidx.compose.material.icons.rounded.SkipPreviousKt
 *  androidx.compose.material.icons.rounded.TvKt
 *  androidx.compose.material3.ButtonColors
 *  androidx.compose.material3.ButtonDefaults
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.IconButtonColors
 *  androidx.compose.material3.IconButtonDefaults
 *  androidx.compose.material3.IconButtonKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.SliderColors
 *  androidx.compose.material3.SliderDefaults
 *  androidx.compose.material3.SliderKt
 *  androidx.compose.material3.SliderState
 *  androidx.compose.material3.SurfaceKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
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
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.geometry.Size
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.drawscope.DrawScope
 *  androidx.compose.ui.graphics.drawscope.DrawStyle
 *  androidx.compose.ui.graphics.drawscope.Stroke
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.TestTagKt
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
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
 */
package com.darkdeveloper.kawaiianimes.ui.player.components;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.DurationBasedAnimationSpec;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.VolumeUpKt;
import androidx.compose.material.icons.rounded.CheckKt;
import androidx.compose.material.icons.rounded.FastForwardKt;
import androidx.compose.material.icons.rounded.Forward10Kt;
import androidx.compose.material.icons.rounded.PauseKt;
import androidx.compose.material.icons.rounded.PlayArrowKt;
import androidx.compose.material.icons.rounded.Replay10Kt;
import androidx.compose.material.icons.rounded.SkipNextKt;
import androidx.compose.material.icons.rounded.SkipPreviousKt;
import androidx.compose.material.icons.rounded.TvKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonDefaults;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.SliderState;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPhase;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPlaybackState;
import com.darkdeveloper.kawaiianimes.ui.player.components.ComposableSingletons$CastOverlayKt;
import java.util.List;
import kotlin.Metadata;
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

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000j\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u00e3\u0001\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\f0\u001c2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\f0\u001c2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u00182\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\f\u0018\u00010\u001cH\u0007b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((\u00a2\u0006\u0002\u0010$\u001a?\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010,\u001a\u00020-H\u0003b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((\u00a2\u0006\u0002\u0010.\u001a;\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020\u00152\b\b\u0002\u00101\u001a\u00020\u001f2\b\b\u0002\u0010,\u001a\u00020-H\u0001b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((\u00a2\u0006\u0002\u00102\u001a\u00d3\u0001\u00103\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\f0\u001c2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\f0\u001c2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u00182\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\f\u0018\u00010\u001c2\u0006\u0010,\u001a\u00020-H\u0003b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((\u00a2\u0006\u0002\u00105\u001a'\u00106\u001a\u00020\f2\u0006\u00107\u001a\u00020\u0015H\u0003b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((\u00a2\u0006\u0002\u00108\u001a/\u00109\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020:2\u0006\u00107\u001a\u00020\u0015H\u0003b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((\u00a2\u0006\u0002\u0010;\u001aE\u0010<\u001a\u00020\f2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u00152\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\f0\u0018H\u0003b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((\u00a2\u0006\u0002\u0010A\u001a\u0010\u0010B\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020\u001dH\u0000\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0005\u001a\u00020\u0001X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u0016\u0010\u0007\u001a\u00020\u0001X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\b\u0010\u0003\"\u0016\u0010\t\u001a\u00020\u0001X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\n\u0010\u0003\u00a8\u0006D\u00b2\u0006\n\u0010E\u001a\u00020\u001fX\u008a\u0084\u0002\u00b2\u0006\f\u0010F\u001a\u0004\u0018\u00010\u001fX\u008a\u008e\u0002\u00b2\u0006\f\u0010G\u001a\u0004\u0018\u00010\u001fX\u008a\u008e\u0002"}, d2={"CastInk", "Landroidx/compose/ui/graphics/Color;", "getCastInk", "()J", "J", "CastViolet", "getCastViolet", "CastMuted", "getCastMuted", "CastPanel", "getCastPanel", "CastOverlay", "", "deviceName", "", "animeName", "episodeNumber", "", "state", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "hasPrevious", "", "hasNext", "onPlay", "Lkotlin/Function0;", "onPause", "onStop", "onSeekTo", "Lkotlin/Function1;", "", "onVolume", "", "onPrevious", "onNext", "onNavigateBack", "onVolumeChanging", "(Ljava/lang/String;Ljava/lang/String;ILcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "CastDeviceIdentity", "name", "status", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "CastRadar", "active", "progress", "(ZFLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "CastRemoteControls", "onSeek", "(Ljava/lang/String;ILcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "CastSliderThumb", "enabled", "(ZLandroidx/compose/runtime/Composer;I)V", "CastSliderTrack", "Landroidx/compose/material3/SliderState;", "(Landroidx/compose/material3/SliderState;ZLandroidx/compose/runtime/Composer;I)V", "CastRoundButton", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "action", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "formatCastTime", "ms", "KawaiiAnimesKMP:composeApp", "value", "scrub", "volume"})
@SourceDebugExtension(value={"SMAP\nCastOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/components/CastOverlayKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 14 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 15 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,259:1\n142#2:260\n142#2:322\n142#2:331\n142#2:350\n142#2:351\n142#2:352\n142#2:485\n142#2:577\n142#2:616\n142#2:623\n142#2:661\n142#2:682\n142#2:683\n142#2:720\n142#2:743\n142#2:744\n142#2:809\n142#2:810\n142#2:815\n142#2:844\n142#2:849\n142#2:878\n142#2:887\n142#2:888\n142#2:889\n142#2:895\n142#2:896\n142#2:897\n142#2:898\n142#2:899\n142#2:900\n87#3,6:261\n94#3:330\n87#3:353\n85#3,8:354\n87#3:417\n84#3,9:418\n94#3:452\n94#3:681\n87#3:745\n84#3,9:746\n87#3,6:850\n94#3:882\n94#3:886\n81#4,6:267\n88#4,6:282\n81#4,6:300\n88#4,6:315\n96#4:325\n96#4:329\n81#4,6:362\n88#4,6:377\n81#4,6:395\n88#4,6:410\n81#4,6:427\n88#4,6:442\n96#4:451\n81#4,6:463\n88#4,6:478\n96#4:488\n96#4:492\n81#4,6:505\n88#4,6:520\n96#4:541\n81#4,6:549\n88#4,6:564\n96#4:586\n81#4,6:594\n88#4,6:609\n96#4:626\n81#4,6:639\n88#4,6:654\n96#4:676\n96#4:680\n81#4,6:694\n88#4,6:709\n96#4:718\n81#4,6:755\n88#4,6:770\n81#4,6:787\n88#4,6:802\n96#4:813\n81#4,6:822\n88#4,6:837\n96#4:847\n81#4,6:856\n88#4,6:871\n96#4:881\n96#4:885\n402#5,9:273\n411#5:288\n402#5,9:306\n411#5:321\n412#5,2:323\n412#5,2:327\n402#5,9:368\n411#5:383\n402#5,9:401\n411#5:416\n402#5,9:433\n411#5,3:448\n402#5,9:469\n411#5:484\n412#5,2:486\n412#5,2:490\n402#5,9:511\n411#5:526\n412#5,2:539\n402#5,9:555\n411#5:570\n412#5,2:584\n402#5,9:600\n411#5:615\n412#5,2:624\n402#5,9:645\n411#5:660\n412#5,2:674\n412#5,2:678\n402#5,9:700\n411#5,3:715\n402#5,9:761\n411#5:776\n402#5,9:793\n411#5:808\n412#5,2:811\n402#5,9:828\n411#5:843\n412#5,2:845\n402#5,9:862\n411#5:877\n412#5,2:879\n412#5,2:883\n70#6:289\n66#6,10:290\n77#6:326\n70#6:453\n67#6,9:454\n77#6:489\n70#6:684\n67#6,9:685\n77#6:719\n1047#7,6:332\n1047#7,6:338\n1047#7,6:344\n1047#7,6:527\n1047#7,6:533\n1047#7,6:571\n1047#7,6:578\n1047#7,6:617\n1047#7,6:662\n1047#7,6:668\n1047#7,6:737\n99#8:384\n95#8,10:385\n106#8:493\n99#8:495\n96#8,9:496\n106#8:542\n99#8,6:543\n106#8:587\n99#8,6:588\n106#8:627\n99#8:628\n95#8,10:629\n106#8:677\n99#8:777\n96#8,9:778\n106#8:814\n99#8,6:816\n106#8:848\n1#9:494\n85#10:721\n85#10:722\n117#10,2:723\n85#10:725\n117#10,2:726\n57#11:728\n61#11:731\n60#12:729\n70#12:732\n53#12,3:734\n53#12,3:891\n23#13:730\n30#14:733\n30#14:890\n33#15:894\n*S KotlinDebug\n*F\n+ 1 CastOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/components/CastOverlayKt\n*L\n115#1:260\n119#1:322\n131#1:331\n159#1:350\n160#1:351\n161#1:352\n170#1:485\n190#1:577\n202#1:616\n209#1:623\n220#1:661\n233#1:682\n239#1:683\n247#1:720\n78#1:743\n79#1:744\n86#1:809\n87#1:810\n93#1:815\n94#1:844\n100#1:849\n101#1:878\n123#1:887\n140#1:888\n141#1:889\n143#1:895\n193#1:896\n195#1:897\n204#1:898\n205#1:899\n248#1:900\n115#1:261,6\n115#1:330\n159#1:353\n159#1:354,8\n163#1:417\n163#1:418,9\n163#1:452\n159#1:681\n79#1:745\n79#1:746,9\n99#1:850,6\n99#1:882\n79#1:886\n115#1:267,6\n115#1:282,6\n116#1:300,6\n116#1:315,6\n116#1:325\n115#1:329\n159#1:362,6\n159#1:377,6\n162#1:395,6\n162#1:410,6\n163#1:427,6\n163#1:442,6\n163#1:451\n168#1:463,6\n168#1:478,6\n168#1:488\n162#1:492\n177#1:505,6\n177#1:520,6\n177#1:541\n186#1:549,6\n186#1:564,6\n186#1:586\n200#1:594,6\n200#1:609,6\n200#1:626\n219#1:639,6\n219#1:654,6\n219#1:676\n159#1:680\n239#1:694,6\n239#1:709,6\n239#1:718\n79#1:755,6\n79#1:770,6\n80#1:787,6\n80#1:802,6\n80#1:813\n92#1:822,6\n92#1:837,6\n92#1:847\n99#1:856,6\n99#1:871,6\n99#1:881\n79#1:885\n115#1:273,9\n115#1:288\n116#1:306,9\n116#1:321\n116#1:323,2\n115#1:327,2\n159#1:368,9\n159#1:383\n162#1:401,9\n162#1:416\n163#1:433,9\n163#1:448,3\n168#1:469,9\n168#1:484\n168#1:486,2\n162#1:490,2\n177#1:511,9\n177#1:526\n177#1:539,2\n186#1:555,9\n186#1:570\n186#1:584,2\n200#1:600,9\n200#1:615\n200#1:624,2\n219#1:645,9\n219#1:660\n219#1:674,2\n159#1:678,2\n239#1:700,9\n239#1:715,3\n79#1:761,9\n79#1:776\n80#1:793,9\n80#1:808\n80#1:811,2\n92#1:828,9\n92#1:843\n92#1:845,2\n99#1:862,9\n99#1:877\n99#1:879,2\n79#1:883,2\n116#1:289\n116#1:290,10\n116#1:326\n168#1:453\n168#1:454,9\n168#1:489\n239#1:684\n239#1:685,9\n239#1:719\n137#1:332,6\n157#1:338,6\n158#1:344,6\n179#1:527,6\n181#1:533,6\n188#1:571,6\n197#1:578,6\n201#1:617,6\n221#1:662,6\n223#1:668,6\n73#1:737,6\n162#1:384\n162#1:385,10\n162#1:493\n177#1:495\n177#1:496,9\n177#1:542\n186#1:543,6\n186#1:587\n200#1:588,6\n200#1:627\n219#1:628\n219#1:629,10\n219#1:677\n80#1:777\n80#1:778,9\n80#1:814\n92#1:816,6\n92#1:848\n134#1:721\n157#1:722\n157#1:723,2\n158#1:725\n158#1:726,2\n75#1:728\n75#1:731\n75#1:729\n75#1:732\n75#1:734,3\n143#1:891,3\n75#1:730\n75#1:733\n143#1:890\n143#1:894\n*E\n"})
public final class CastOverlayKt {
    private static final long CastInk = ColorKt.Color((long)4279111712L);
    private static final long CastViolet = ColorKt.Color((long)4294923646L);
    private static final long CastMuted = ColorKt.Color((long)4291410637L);
    private static final long CastPanel = ColorKt.Color((long)4280621875L);

    private static long getCastInk() {
        return CastInk;
    }

    public static final long getCastViolet() {
        return CastViolet;
    }

    public static final long getCastMuted() {
        return CastMuted;
    }

    private static long getCastPanel() {
        return CastPanel;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=986108314, startOffset=1688, endOffset=5566)
    public static final void CastOverlay(String deviceName, String animeName, int episodeNumber, CastPlaybackState state2, boolean hasPrevious, boolean hasNext, Function0<Unit> onPlay, Function0<Unit> onPause, Function0<Unit> onStop, Function1<? super Long, Unit> onSeekTo, Function1<? super Float, Unit> onVolume, Function0<Unit> onPrevious, Function0<Unit> onNext, Function0<Unit> onNavigateBack, Function1<? super Float, Unit> onVolumeChanging, Composer $composer, int $changed, int $changed1, int n) {
        int $dirty1;
        int $dirty;
        block37: {
            int n2;
            int n3;
            block36: {
                block35: {
                    Intrinsics.checkNotNullParameter((Object)deviceName, (String)"deviceName");
                    Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
                    Intrinsics.checkNotNullParameter((Object)state2, (String)"state");
                    Intrinsics.checkNotNullParameter(onPlay, (String)"onPlay");
                    Intrinsics.checkNotNullParameter(onPause, (String)"onPause");
                    Intrinsics.checkNotNullParameter(onStop, (String)"onStop");
                    Intrinsics.checkNotNullParameter(onSeekTo, (String)"onSeekTo");
                    Intrinsics.checkNotNullParameter(onVolume, (String)"onVolume");
                    Intrinsics.checkNotNullParameter(onPrevious, (String)"onPrevious");
                    Intrinsics.checkNotNullParameter(onNext, (String)"onNext");
                    Intrinsics.checkNotNullParameter(onNavigateBack, (String)"onNavigateBack");
                    $composer = $composer.startRestartGroup(986108314);
                    $dirty = $changed;
                    $dirty1 = $changed1;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)deviceName) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed((Object)animeName) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed(episodeNumber) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= (($changed & 0x1000) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changed(hasPrevious) ? 16384 : 8192;
                    }
                    if (($changed & 0x30000) == 0) {
                        $dirty |= $composer.changed(hasNext) ? 131072 : 65536;
                    }
                    if (($changed & 0x180000) == 0) {
                        $dirty |= $composer.changedInstance(onPlay) ? 0x100000 : 524288;
                    }
                    if (($changed & 0xC00000) == 0) {
                        $dirty |= $composer.changedInstance(onPause) ? 0x800000 : 0x400000;
                    }
                    if (($changed & 0x6000000) == 0) {
                        $dirty |= $composer.changedInstance(onStop) ? 0x4000000 : 0x2000000;
                    }
                    if (($changed & 0x30000000) == 0) {
                        $dirty |= $composer.changedInstance(onSeekTo) ? 0x20000000 : 0x10000000;
                    }
                    if (($changed1 & 6) == 0) {
                        $dirty1 |= $composer.changedInstance(onVolume) ? 4 : 2;
                    }
                    if (($changed1 & 0x30) == 0) {
                        $dirty1 |= $composer.changedInstance(onPrevious) ? 32 : 16;
                    }
                    if (($changed1 & 0x180) == 0) {
                        $dirty1 |= $composer.changedInstance(onNext) ? 256 : 128;
                    }
                    if (($changed1 & 0xC00) == 0) {
                        $dirty1 |= $composer.changedInstance(onNavigateBack) ? 2048 : 1024;
                    }
                    if ((n & 0x4000) == 0) break block35;
                    n3 = $dirty1;
                    n2 = 24576;
                    break block36;
                }
                if (($changed1 & 0x6000) != 0) break block37;
                n3 = $dirty1;
                n2 = $composer.changedInstance(onVolumeChanging) ? 16384 : 8192;
            }
            $dirty1 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12492493) != 306783378 || ($dirty1 & 0x2493) != 9362, $dirty & 1)) {
            Object object;
            if ((n & 0x4000) != 0) {
                onVolumeChanging = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)986108314, (int)$dirty, (int)$dirty1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.CastOverlay (CastOverlay.kt:56)");
            }
            if (state2.getSeekTargetMs() != null) {
                object = "Saltando a " + CastOverlayKt.formatCastTime(state2.getSeekTargetMs()) + "\u2026";
            } else {
                switch (WhenMappings.$EnumSwitchMapping$0[state2.getPhase().ordinal()]) {
                    case 1: {
                        object = "Preparando el v\u00eddeo\u2026";
                        break;
                    }
                    case 2: {
                        object = "Conectando\u2026";
                        break;
                    }
                    case 3: 
                    case 4: {
                        object = "Cargando\u2026";
                        break;
                    }
                    case 5: {
                        object = "Reconectando\u2026";
                        break;
                    }
                    case 6: {
                        object = "Reproduciendo";
                        break;
                    }
                    case 7: {
                        object = "En pausa";
                        break;
                    }
                    case 8: {
                        object = "Episodio terminado";
                        break;
                    }
                    default: {
                        object = "Transmisi\u00f3n detenida";
                    }
                }
            }
            String status = object;
            Object[] objectArray = new Color[3];
            Object[] objectArray2 = objectArray;
            objectArray[0] = Color.box-impl((long)ColorKt.Color((long)4282126633L));
            objectArray2[1] = Color.box-impl((long)ColorKt.Color((long)4280030252L));
            objectArray2[2] = Color.box-impl((long)CastInk);
            BoxWithConstraintsKt.BoxWithConstraints((Modifier)BackgroundKt.background$default((Modifier)TestTagKt.testTag((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)"cast-remote"), (Brush)Brush.Companion.horizontalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), null, (boolean)false, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1847587844, (boolean)true, (arg_0, arg_1, arg_2) -> CastOverlayKt.CastOverlay$lambda$0(onNavigateBack, state2, deviceName, status, animeName, episodeNumber, hasPrevious, hasNext, onPlay, onPause, onStop, onSeekTo, onVolume, onPrevious, onNext, onVolumeChanging, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)3078, (int)6);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CastOverlayKt.CastOverlay$lambda$1(string2, (String)var1_1, (int)var2_2, (CastPlaybackState)var3_3, hasPrevious, hasNext, onPlay, onPause, onStop, onSeekTo, onVolume, onPrevious, onNext, onNavigateBack, onVolumeChanging, $changed, $changed1, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-705183197, startOffset=5588, endOffset=6719)
    private static final void CastDeviceIdentity(String name, String status, CastPlaybackState state2, Modifier modifier, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-705183197);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)name) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)status) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= (($changed & 0x200) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed((Object)modifier) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void contentAlignment$iv;
            void $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void modifier$iv;
            void $composer$iv;
            void horizontalAlignment$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-705183197, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.CastDeviceIdentity (CastOverlay.kt:113)");
            }
            Alignment.Horizontal horizontal = Alignment.Companion.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            Modifier modifier2 = modifier;
            horizontalOrVertical = (Arrangement.Vertical)horizontalOrVertical;
            Composer composer = $composer;
            int $changed$iv = 0x1B0 | 0xE & $dirty >> 9;
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)(0xE & $changed$iv >> 3 | 0x70 & $changed$iv >> 3));
            verticalArrangement$iv = modifier$iv;
            void $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            materialized$iv$iv = Alignment.Companion.getCenter();
            $composer$iv = $composer3;
            Modifier modifier$iv2 = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            void $composer$iv$iv2 = $composer$iv;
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
            void $composer$iv3 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
            CastOverlayKt.CastRadar(state2.getPhase().getOwnsPlayback() && state2.getPhase() != CastPhase.PAUSED && state2.getPhase() != CastPhase.FINISHED, state2.getDurationMs() > 0L ? (float)state2.getDisplayedPositionMs() / (float)state2.getDurationMs() : 0.0f, null, (Composer)$composer2, 0, 4);
            ImageVector imageVector = TvKt.getTv((Icons.Rounded)Icons.Rounded.INSTANCE);
            long l = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier3 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)34.0f));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, null, (Modifier)modifier3, (long)l, (Composer)$composer2, (int)3504, (int)0);
            $composer$iv$iv$iv2.endNode();
            long l2 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.07f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            horizontalOrVertical = RoundedCornerShapeKt.getCircleShape();
            SurfaceKt.Surface-T9BRK9s(null, (Shape)((Shape)horizontalOrVertical), (long)l2, (long)0L, (float)0.0f, (float)0.0f, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1092573170, (boolean)true, (arg_0, arg_1) -> CastOverlayKt.CastDeviceIdentity$lambda$0$1(status, arg_0, arg_1), (Composer)$composer3, (int)54)), (Composer)$composer3, (int)12583296, (int)121);
            l2 = Color.Companion.getWhite-0d7_KjU();
            long l3 = TextUnitKt.getSp((int)20);
            horizontalOrVertical = FontWeight.Companion.getBold();
            int n = TextAlign.Companion.getCenter-e0LSkKk();
            TextKt.Text-Nvy7gAk((String)name, null, (long)l2, null, (long)l3, null, (FontWeight)horizontalOrVertical, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n), (long)0L, (int)0, (boolean)false, (int)2, (int)0, null, null, (Composer)$composer3, (int)(0x186180 | 0xE & $dirty), (int)24576, (int)244650);
            TextKt.Text-Nvy7gAk((String)"Desde este dispositivo", null, (long)CastMuted, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer3, 6).getBodySmall(), (Composer)$composer3, (int)390, (int)0, (int)131066);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CastOverlayKt.CastDeviceIdentity$lambda$1(string2, (String)var1_1, (CastPlaybackState)var2_2, (Modifier)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1968469284, startOffset=6742, endOffset=7705)
    public static final void CastRadar(boolean active, float progress, Modifier modifier, Composer $composer, int $changed, int n) {
        void var3_3;
        int $dirty;
        block25: {
            int n2;
            int n3;
            block24: {
                block23: {
                    block22: {
                        int n4;
                        int n5;
                        block21: {
                            block20: {
                                $composer = $composer.startRestartGroup(-1968469284);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer.changed(active) ? 4 : 2;
                                }
                                if ((n & 2) == 0) break block20;
                                n5 = $dirty;
                                n4 = 48;
                                break block21;
                            }
                            if (($changed & 0x30) != 0) break block22;
                            n5 = $dirty;
                            n4 = $composer.changed(progress) ? 32 : 16;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 4) == 0) break block23;
                    n3 = $dirty;
                    n2 = 384;
                    break block24;
                }
                if (($changed & 0x180) != 0) break block25;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 256 : 128;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            float f;
            InfiniteTransition infiniteTransition;
            if ((n & 2) != 0) {
                progress = 0.0f;
            }
            if ((n & 4) != 0) {
                modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)100.0f));
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1968469284, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.CastRadar (CastOverlay.kt:130)");
            }
            if (active) {
                $composer.startReplaceGroup(815152777);
                infiniteTransition = InfiniteTransitionKt.rememberInfiniteTransition((String)"cast-radar", (Composer)$composer, (int)6, (int)0);
                State state2 = InfiniteTransitionKt.animateFloat((InfiniteTransition)infiniteTransition, (float)0.0f, (float)1.0f, (InfiniteRepeatableSpec)AnimationSpecKt.infiniteRepeatable-9IiC70o$default((DurationBasedAnimationSpec)((DurationBasedAnimationSpec)AnimationSpecKt.tween$default((int)2400, (int)0, (Easing)EasingKt.getLinearEasing(), (int)2, null)), null, (long)0L, (int)6, null), (String)"pulse", (Composer)$composer, (int)(0x61B0 | InfiniteTransition.$stable | InfiniteRepeatableSpec.$stable << 9), (int)0);
                float f2 = CastOverlayKt.CastRadar$lambda$0((State<Float>)state2);
                $composer.endReplaceGroup();
                f = f2;
            } else {
                $composer.startReplaceGroup(815371170);
                $composer.endReplaceGroup();
                f = 0.0f;
            }
            float pulse = f;
            Modifier modifier2 = modifier;
            infiniteTransition = $composer;
            boolean invalid$iv = ($dirty & 0xE) == 4 | $composer.changed(pulse) | ($dirty & 0x70) == 32;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Modifier modifier3;
                modifier2 = modifier3 = modifier2;
                Function1 value$iv = arg_0 -> CastOverlayKt.CastRadar$lambda$1$0(active, pulse, progress, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Function1 function1 = (Function1)object;
            CanvasKt.Canvas((Modifier)modifier2, (Function1)function1, (Composer)$composer, (int)(0xE & $dirty >> 6));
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CastOverlayKt.CastRadar$lambda$2(bl, (float)var1_1, (Modifier)var2_2, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=0x10000C, startOffset=7767, endOffset=14423)
    private static final void CastRemoteControls(String animeName, int episodeNumber, CastPlaybackState state2, boolean hasPrevious, boolean hasNext, Function0<Unit> onPlay, Function0<Unit> onPause, Function0<Unit> onStop, Function1<? super Long, Unit> onSeek, Function1<? super Float, Unit> onVolume, Function0<Unit> onPrevious, Function0<Unit> onNext, Function1<? super Float, Unit> onVolumeChanging, Modifier modifier, Composer $composer, int $changed, int $changed1) {
        ScopeUpdateScope scopeUpdateScope;
        $composer = $composer.startRestartGroup(0x10000C);
        int $dirty = $changed;
        int $dirty1 = $changed1;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)animeName) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(episodeNumber) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= (($changed & 0x200) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed(hasPrevious) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changed(hasNext) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onPlay) ? 131072 : 65536;
        }
        if (($changed & 0x180000) == 0) {
            $dirty |= $composer.changedInstance(onPause) ? 0x100000 : 524288;
        }
        if (($changed & 0xC00000) == 0) {
            $dirty |= $composer.changedInstance(onStop) ? 0x800000 : 0x400000;
        }
        if (($changed & 0x6000000) == 0) {
            $dirty |= $composer.changedInstance(onSeek) ? 0x4000000 : 0x2000000;
        }
        if (($changed & 0x30000000) == 0) {
            $dirty |= $composer.changedInstance(onVolume) ? 0x20000000 : 0x10000000;
        }
        if (($changed1 & 6) == 0) {
            $dirty1 |= $composer.changedInstance(onPrevious) ? 4 : 2;
        }
        if (($changed1 & 0x30) == 0) {
            $dirty1 |= $composer.changedInstance(onNext) ? 32 : 16;
        }
        if (($changed1 & 0x180) == 0) {
            $dirty1 |= $composer.changedInstance(onVolumeChanging) ? 256 : 128;
        }
        if (($changed1 & 0xC00) == 0) {
            $dirty1 |= $composer.changed((Object)modifier) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x12492493) != 306783378 || ($dirty1 & 0x493) != 1170, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            Object object2;
            Object object3;
            Function0 value$iv;
            String string2;
            Modifier $composer2;
            Arrangement.HorizontalOrVertical measurePolicy$iv$iv;
            Modifier factory$iv$iv$iv;
            Function0 modifier$iv$iv;
            Modifier modifier$iv;
            void horizontalArrangement$iv;
            Object object4;
            Function0 function0;
            Function0 function02;
            MeasurePolicy measurePolicy;
            Object object5;
            Function1 value$iv2;
            Modifier $this$cache$iv2;
            void $composer3;
            Alignment.Vertical measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void modifier$iv2;
            void verticalAlignment$iv;
            long l;
            void $composer4;
            void $composer$iv;
            MeasurePolicy measurePolicy$iv$iv3;
            Function0 factory$iv$iv$iv2;
            Modifier modifier$iv$iv3;
            Modifier modifier$iv3;
            void $composer5;
            void measurePolicy$iv$iv4;
            void modifier$iv$iv42;
            void verticalAlignment$iv2;
            void $composer6;
            Alignment.Vertical measurePolicy$iv$iv5;
            Float factory$iv$iv$iv3;
            void modifier$iv$iv5;
            MeasurePolicy verticalArrangement$iv;
            MeasurePolicy measurePolicy$iv;
            Object object6;
            MutableState value$iv3;
            void $this$cache$iv3;
            Object object7;
            Object object8;
            MutableState $this$cache$iv4;
            boolean enabled;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)0x10000C, (int)$dirty, (int)$dirty1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.CastRemoteControls (CastOverlay.kt:153)");
            }
            boolean seekEnabled = (enabled = state2.getPhase().getCanControl()) && state2.getSeekTargetMs() == null;
            String string3 = state2.getMediaKey();
            Composer composer = $composer;
            boolean invalid$iv = $composer.changed((Object)string3);
            Object it$iv = $this$cache$iv4.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                MutableState value$iv4 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                $this$cache$iv4.updateRememberedValue((Object)value$iv4);
                object8 = value$iv4;
            } else {
                object8 = it$iv;
            }
            MutableState scrub$delegate = object7 = (MutableState)object8;
            object7 = state2.getMediaKey();
            Composer value$iv4 = $composer;
            boolean invalid$iv2 = $composer.changed(object7);
            Object it$iv2 = $this$cache$iv3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                object6 = value$iv3;
            } else {
                object6 = it$iv2;
            }
            MutableState volume$delegate = $this$cache$iv4 = (MutableState)object6;
            value$iv3 = PaddingKt.padding-3ABfNKs((Modifier)BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)modifier, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)28.0f)))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.065f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)28.0f)))), (float)Dp.constructor-impl((float)12.0f));
            $this$cache$iv4 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)4.0f));
            Composer $composer$iv2 = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            verticalArrangement$iv = measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)6);
            Composer $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv5);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv3);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv5, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv5 = Alignment.Companion.getCenterVertically();
            Float $composer$iv22 = $composer6;
            Modifier modifier$iv4 = (Modifier)Modifier.Companion;
            $this$Layout_u24lambda_u240$iv$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)$this$Layout_u24lambda_u240$iv$iv, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv22, (int)48);
            Modifier modifier2 = modifier$iv4;
            MeasurePolicy measurePolicy2 = measurePolicy$iv2;
            void $composer$iv$iv2 = $composer$iv22;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv42);
            measurePolicy$iv2 = ComposeUiNode.Companion.getConstructor();
            Modifier $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv3);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv4, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv22 = $composer$iv$iv$iv2;
            void var66_49 = $composer$iv22;
            RowScope $this$CastRemoteControls_u24lambda_u246_u240 = (RowScope)RowScopeInstance.INSTANCE;
            Modifier modifier3 = RowScope.weight$default((RowScope)$this$CastRemoteControls_u24lambda_u246_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            Modifier $composer$iv4 = $composer5;
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv4, (int)0);
            RoundedCornerShape roundedCornerShape = modifier$iv3;
            MeasurePolicy measurePolicy3 = measurePolicy$iv3;
            void $composer$iv$iv3 = $composer$iv4;
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv3);
            Function0 function04 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                $composer$iv$iv$iv3.createNode(factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var92_84 = $composer$iv = $composer$iv$iv$iv3;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)("Episodio " + episodeNumber), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)20), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer4, (int)1597824, (int)0, (int)262058);
            long l2 = CastMuted;
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer4, 6).getBodyMedium();
            int n = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text-Nvy7gAk((String)animeName, null, (long)l2, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)n, (boolean)false, (int)1, (int)0, null, (TextStyle)textStyle, (Composer)$composer4, (int)(0x180 | 0xE & $dirty), (int)24960, (int)110586);
            $composer$iv$iv$iv3.endNode();
            Modifier modifier4 = new Color[2];
            modifier$iv3 = modifier4;
            modifier4[0] = Color.box-impl((long)CastViolet);
            modifier$iv3[1] = Color.box-impl((long)ColorKt.Color((long)4285102041L));
            modifier$iv3 = BackgroundKt.background$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (Brush)Brush.Companion.horizontalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])modifier$iv3), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null);
            $composer$iv4 = $composer5;
            Alignment contentAlignment$iv322 = Alignment.Companion.getTopStart();
            measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv322, (boolean)false);
            modifier$iv$iv3 = modifier$iv3;
            measurePolicy$iv$iv3 = measurePolicy$iv3;
            $composer$iv$iv3 = $composer$iv4;
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv3);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                $composer$iv$iv$iv3.createNode(factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer4 = $composer$iv = $composer$iv$iv$iv3;
            BoxScope cfr_ignored_2 = (BoxScope)BoxScopeInstance.INSTANCE;
            String string4 = state2.getQuality();
            if (string4 == null) {
                string4 = "Auto";
            }
            String string5 = string4;
            long l3 = Color.Companion.getWhite-0d7_KjU();
            TextStyle textStyle2 = MaterialTheme.INSTANCE.getTypography((Composer)$composer4, 6).getLabelMedium();
            Modifier modifier5 = PaddingKt.padding-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)12.0f), (float)Dp.constructor-impl((float)6.0f));
            TextKt.Text-Nvy7gAk((String)string5, (Modifier)modifier5, (long)l3, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle2, (Composer)$composer4, (int)432, (int)0, (int)131064);
            $composer$iv$iv$iv3.endNode();
            $composer$iv$iv$iv2.endNode();
            factory$iv$iv$iv3 = CastOverlayKt.CastRemoteControls$lambda$1((MutableState<Float>)scrub$delegate);
            float fraction22 = factory$iv$iv$iv3 != null ? factory$iv$iv$iv3.floatValue() : (state2.getDurationMs() > 0L ? (float)state2.getDisplayedPositionMs() / (float)state2.getDurationMs() : 0.0f);
            $composer$iv22 = CastOverlayKt.CastRemoteControls$lambda$1((MutableState<Float>)scrub$delegate);
            if ($composer$iv22 != null) {
                long l4;
                factory$iv$iv$iv3 = $composer$iv22;
                float modifier$iv$iv42 = ((Number)$composer$iv22).floatValue();
                l = l4 = (long)(modifier$iv$iv42 * (float)state2.getDurationMs());
            } else {
                l = state2.getDisplayedPositionMs();
            }
            long shown = l;
            SliderState progressSlider = SliderKt.rememberSliderState((float)0.0f, (int)0, null, (Composer)$composer6, (int)0, (int)7);
            progressSlider.setValue(RangesKt.coerceIn((float)fraction22, (float)0.0f, (float)1.0f));
            $composer$iv$iv$iv2 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            factory$iv$iv$iv3 = Alignment.Companion.getCenterVertically();
            void $composer$iv5 = $composer6;
            Arrangement.Horizontal fraction22 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)fraction22, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv5, (int)48);
            verticalAlignment$iv = modifier$iv2;
            void $composer$iv$iv4 = $composer$iv5;
            int compositeKeyHash$iv$iv222 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv4, (int)0));
            CompositionLocalMap localMap$iv$iv4 = $composer$iv$iv4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv4, (Modifier)modifier$iv$iv2);
            $this$Layout_u24lambda_u240$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            Arrangement.Horizontal $composer$iv$iv$iv4 = $composer$iv$iv4;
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
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)localMap$iv$iv4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)compositeKeyHash$iv$iv222, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)materialized$iv$iv4, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv6 = $composer$iv$iv$iv4;
            $composer$iv4 = $composer$iv6;
            RowScope $this$CastRemoteControls_u24lambda_u246_u242 = (RowScope)RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)CastOverlayKt.formatCastTime(shown), null, (long)CastMuted, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer3, 6).getLabelSmall(), (Composer)$composer3, (int)384, (int)0, (int)131066);
            boolean contentAlignment$iv322 = seekEnabled && state2.getDurationMs() > 0L;
            SliderColors propagateMinConstraints$iv = SliderDefaults.INSTANCE.colors-q0g_0yA(Color.Companion.getWhite-0d7_KjU(), CastViolet, 0L, Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.13f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), 0L, 0L, 0L, 0L, 0L, 0L, (Composer)$composer3, 3126, 6, 1012);
            measurePolicy$iv3 = TestTagKt.testTag((Modifier)RowScope.weight$default((RowScope)$this$CastRemoteControls_u24lambda_u246_u242, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (String)"cast-progress");
            SliderState sliderState = progressSlider;
            modifier$iv$iv3 = $composer3;
            boolean invalid$iv3 = $composer3.changed((Object)scrub$delegate);
            Object it$iv3 = $this$cache$iv2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                sliderState = compositeKeyHash$iv$iv4 = sliderState;
                value$iv2 = arg_0 -> CastOverlayKt.CastRemoteControls$lambda$6$2$0$0(scrub$delegate, arg_0);
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object5 = value$iv2;
            } else {
                object5 = it$iv3;
            }
            Function0 function05 = factory$iv$iv$iv2 = (Function0)object5;
            MeasurePolicy measurePolicy4 = measurePolicy$iv3;
            boolean bl = contentAlignment$iv322;
            $this$cache$iv2 = $composer3;
            invalid$iv3 = $composer.changed((Object)scrub$delegate) | ($dirty & 0xE000000) == 0x4000000 | (($dirty & 0x380) == 256 || ($dirty & 0x200) != 0 && $composer.changedInstance((Object)state2));
            it$iv3 = $this$cache$iv2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                boolean $composer$iv$iv$iv5 = bl;
                measurePolicy = measurePolicy4;
                function02 = function05;
                SliderState compositeKeyHash$iv$iv4 = sliderState;
                function0 = () -> CastOverlayKt.CastRemoteControls$lambda$6$2$1$0(scrub$delegate, onSeek, state2);
                sliderState = compositeKeyHash$iv$iv4;
                function05 = function02;
                measurePolicy4 = measurePolicy;
                bl = $composer$iv$iv$iv5;
                value$iv2 = function0;
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object4 = value$iv2;
            } else {
                object4 = it$iv3;
            }
            factory$iv$iv$iv2 = (Function0)object4;
            SliderKt.Slider((SliderState)sliderState, (Function1)function05, (Modifier)measurePolicy4, (boolean)bl, (Function0)factory$iv$iv$iv2, (SliderColors)propagateMinConstraints$iv, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)243734168, (boolean)true, (arg_0, arg_1, arg_2) -> CastOverlayKt.CastRemoteControls$lambda$6$2$2(seekEnabled, arg_0, arg_1, arg_2), (Composer)$composer3, (int)54)), (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-154978599, (boolean)true, (arg_0, arg_1, arg_2) -> CastOverlayKt.CastRemoteControls$lambda$6$2$3(seekEnabled, arg_0, arg_1, arg_2), (Composer)$composer3, (int)54)), (Composer)$composer3, (int)(0x6C00000 | SliderState.$stable), (int)64);
            TextKt.Text-Nvy7gAk((String)(state2.getDurationMs() > 0L ? "\u2212" + CastOverlayKt.formatCastTime(RangesKt.coerceAtLeast((long)(state2.getDurationMs() - shown), (long)0L)) : "--:--"), null, (long)CastMuted, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer3, 6).getLabelSmall(), (Composer)$composer3, (int)384, (int)0, (int)131066);
            $composer$iv$iv$iv4.endNode();
            Modifier compositeKeyHash$iv$iv222 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            measurePolicy$iv$iv2 = Alignment.Companion.getCenterVertically();
            materialized$iv$iv4 = Arrangement.INSTANCE.getSpaceEvenly();
            localMap$iv$iv4 = compositeKeyHash$iv$iv222;
            $composer$iv$iv$iv4 = (Arrangement.Horizontal)materialized$iv$iv4;
            compositeKeyHash$iv$iv222 = measurePolicy$iv$iv2;
            Object $composer$iv7 = $composer6;
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv7, (int)54);
            progressSlider = modifier$iv;
            materialized$iv$iv4 = measurePolicy$iv5;
            Modifier $composer$iv$iv22 = $composer$iv7;
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv22, (int)0));
            CompositionLocalMap localMap$iv$iv5 = $composer$iv$iv22.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv22, (Modifier)modifier$iv$iv);
            modifier$iv$iv = ComposeUiNode.Companion.getConstructor();
            Modifier $composer$iv$iv$iv6 = $composer$iv$iv22;
            if (!($composer$iv$iv$iv6.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv6.startReusableNode();
            if ($composer$iv$iv$iv6.getInserting()) {
                $composer$iv$iv$iv6.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv6.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl((Composer)$composer$iv$iv$iv6);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)localMap$iv$iv5, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)compositeKeyHash$iv$iv5, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)materialized$iv$iv5, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv4 = $composer$iv$iv$iv6;
            void contentAlignment$iv322 = $composer$iv4;
            RowScope cfr_ignored_3 = (RowScope)RowScopeInstance.INSTANCE;
            CastOverlayKt.CastRoundButton(SkipPreviousKt.getSkipPrevious((Icons.Rounded)Icons.Rounded.INSTANCE), "Episodio anterior", (enabled || state2.isFinished()) && hasPrevious, onPrevious, (Composer)$composer2, 0x30 | 0x1C00 & $dirty1 << 9);
            ImageVector imageVector = Replay10Kt.getReplay10((Icons.Rounded)Icons.Rounded.INSTANCE);
            String string6 = "Retroceder 10 segundos";
            boolean bl2 = seekEnabled;
            $this$cache$iv2 = $composer2;
            invalid$iv3 = ($dirty & 0xE000000) == 0x4000000 | (($dirty & 0x380) == 256 || ($dirty & 0x200) != 0 && $composer.changedInstance((Object)state2));
            it$iv3 = $this$cache$iv2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                boolean compositeKeyHash$iv$iv4 = bl2;
                string2 = string6;
                value$iv2 = imageVector;
                Function0 $composer$iv$iv$iv5 = () -> CastOverlayKt.CastRemoteControls$lambda$6$3$0$0(onSeek, state2);
                imageVector = value$iv2;
                string6 = string2;
                bl2 = compositeKeyHash$iv$iv4;
                value$iv = $composer$iv$iv$iv5;
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv3;
            }
            function02 = (Function0)object3;
            CastOverlayKt.CastRoundButton(imageVector, string6, bl2, (Function0<Unit>)function02, (Composer)$composer2, 48);
            function02 = state2.isPlaying() ? onPause : onPlay;
            $this$cache$iv2 = TestTagKt.testTag((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)64.0f)), (String)"cast-play-pause");
            IconButtonColors $this$dp$iv = IconButtonDefaults.INSTANCE.filledIconButtonColors-ro_MJ88(Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.13f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), Color.Companion.getWhite-0d7_KjU(), Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), 0L, (Composer)$composer2, 25014, 8);
            IconButtonKt.FilledIconButton(function02, (Modifier)$this$cache$iv2, (boolean)enabled, null, (IconButtonColors)$this$dp$iv, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1463556482, (boolean)true, (arg_0, arg_1) -> CastOverlayKt.CastRemoteControls$lambda$6$3$1(enabled, state2, arg_0, arg_1), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)1572912, (int)40);
            ImageVector imageVector2 = Forward10Kt.getForward10((Icons.Rounded)Icons.Rounded.INSTANCE);
            String string7 = "Adelantar 10 segundos";
            boolean bl3 = seekEnabled;
            $this$cache$iv2 = $composer2;
            invalid$iv = ($dirty & 0xE000000) == 0x4000000 | (($dirty & 0x380) == 256 || ($dirty & 0x200) != 0 && $composer.changedInstance((Object)state2));
            it$iv3 = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                boolean compositeKeyHash$iv$iv4 = bl3;
                string2 = string7;
                value$iv2 = imageVector2;
                Function0 $composer$iv$iv$iv5 = () -> CastOverlayKt.CastRemoteControls$lambda$6$3$2$0(onSeek, state2);
                imageVector2 = value$iv2;
                string7 = string2;
                bl3 = compositeKeyHash$iv$iv4;
                value$iv = $composer$iv$iv$iv5;
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv3;
            }
            function02 = (Function0)object2;
            CastOverlayKt.CastRoundButton(imageVector2, string7, bl3, (Function0<Unit>)function02, (Composer)$composer2, 48);
            CastOverlayKt.CastRoundButton(SkipNextKt.getSkipNext((Icons.Rounded)Icons.Rounded.INSTANCE), "Episodio siguiente", (enabled || state2.isFinished()) && hasNext, onNext, (Composer)$composer2, 0x30 | 0x1C00 & $dirty1 << 6);
            $composer$iv$iv$iv6.endNode();
            $composer$iv$iv22 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            $composer$iv7 = Alignment.Companion.getCenterVertically();
            measurePolicy$iv$iv = Arrangement.INSTANCE.getSpaceBetween();
            modifier$iv = $composer$iv$iv22;
            localMap$iv$iv5 = (Arrangement.Horizontal)measurePolicy$iv$iv;
            $composer$iv$iv22 = $composer$iv7;
            $composer$iv7 = $composer6;
            measurePolicy$iv5 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv7, (int)54);
            factory$iv$iv$iv = modifier$iv;
            measurePolicy$iv$iv = measurePolicy$iv5;
            $composer$iv$iv22 = $composer$iv7;
            compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv22, (int)0));
            localMap$iv$iv5 = $composer$iv$iv22.getCurrentCompositionLocalMap();
            materialized$iv$iv5 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv22, (Modifier)modifier$iv$iv);
            modifier$iv$iv = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv6 = $composer$iv$iv22;
            if (!($composer$iv$iv$iv6.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv6.startReusableNode();
            if ($composer$iv$iv$iv6.getInserting()) {
                $composer$iv$iv$iv6.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv6.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl((Composer)$composer$iv$iv$iv6);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)localMap$iv$iv5, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)compositeKeyHash$iv$iv5, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)materialized$iv$iv5, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer2 = $composer$iv4 = $composer$iv$iv$iv6;
            RowScope cfr_ignored_4 = (RowScope)RowScopeInstance.INSTANCE;
            roundedCornerShape = RoundedCornerShapeKt.getCircleShape();
            it$iv3 = BorderStrokeKt.BorderStroke-cXLIe8U((float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            ButtonColors $this$dp$iv2 = ButtonDefaults.INSTANCE.textButtonColors-ro_MJ88(Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.07f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, (Composer)$composer2, 24630, 12);
            Modifier modifier6 = $composer2;
            boolean invalid$iv4 = ($dirty & 0xE000000) == 0x4000000 | (($dirty & 0x380) == 256 || ($dirty & 0x200) != 0 && $composer.changedInstance((Object)state2));
            Object it$iv4 = $this$cache$iv.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                value$iv = () -> CastOverlayKt.CastRemoteControls$lambda$6$4$0$0(onSeek, state2);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv4;
            }
            Function0 $i$f$getDp = (Function0)object;
            ButtonKt.TextButton((Function0)$i$f$getDp, null, (boolean)seekEnabled, (Shape)((Shape)roundedCornerShape), (ButtonColors)$this$dp$iv2, null, (BorderStroke)it$iv3, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1738857764, (boolean)true, (arg_0, arg_1, arg_2) -> CastOverlayKt.CastRemoteControls$lambda$6$4$1(seekEnabled, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)806879232, (int)418);
            roundedCornerShape = TestTagKt.testTag((Modifier)((Modifier)Modifier.Companion), (String)"cast-stop");
            it$iv3 = RoundedCornerShapeKt.getCircleShape();
            $this$dp$iv2 = BorderStrokeKt.BorderStroke-cXLIe8U((float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)CastViolet, (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            ButtonColors $this$dp$iv3 = ButtonDefaults.INSTANCE.textButtonColors-ro_MJ88(Color.copy-wmQWz5c$default((long)CastViolet, (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), 0L, 0L, 0L, (Composer)$composer2, 24582, 14);
            ButtonKt.TextButton(onStop, (Modifier)roundedCornerShape, (boolean)false, (Shape)((Shape)it$iv3), (ButtonColors)$this$dp$iv3, null, (BorderStroke)$this$dp$iv2, null, null, ComposableSingletons$CastOverlayKt.INSTANCE.getLambda$-638550189$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)(0x30180030 | 0xE & $dirty >> 21), (int)420);
            $composer$iv$iv$iv6.endNode();
            if (state2.getVolume() != null) {
                Object object9;
                Object object10;
                SliderState sliderState2;
                void $this$cache$iv5;
                void $composer7;
                void $composer$iv8;
                void measurePolicy$iv$iv6;
                void modifier$iv$iv6;
                void verticalAlignment$iv3;
                $composer6.startReplaceGroup(-1015530638);
                SliderState volumeSlider = SliderKt.rememberSliderState((float)0.0f, (int)0, null, (Composer)$composer6, (int)0, (int)7);
                $composer$iv7 = CastOverlayKt.CastRemoteControls$lambda$4((MutableState<Float>)volume$delegate);
                volumeSlider.setValue($composer$iv7 != null ? $composer$iv7.floatValue() : state2.getVolume().floatValue());
                modifier$iv = Alignment.Companion.getCenterVertically();
                Function0 $composer$iv9 = $composer6;
                modifier$iv = (Modifier)Modifier.Companion;
                measurePolicy$iv$iv = Arrangement.INSTANCE.getStart();
                measurePolicy$iv5 = measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)measurePolicy$iv$iv, (Alignment.Vertical)verticalAlignment$iv3, (Composer)$composer$iv9, (int)48);
                void $composer$iv$iv5 = $composer$iv9;
                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv5, (int)0));
                CompositionLocalMap localMap$iv$iv6 = $composer$iv$iv5.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv5, (Modifier)modifier$iv$iv6);
                $composer$iv9 = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv7 = $composer$iv$iv5;
                if (!($composer$iv$iv$iv7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv7.startReusableNode();
                if ($composer$iv$iv$iv7.getInserting()) {
                    void factory$iv$iv$iv5;
                    $composer$iv$iv$iv7.createNode((Function0)factory$iv$iv$iv5);
                } else {
                    $composer$iv$iv$iv7.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl((Composer)$composer$iv$iv$iv7);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv6, (Object)measurePolicy$iv$iv6, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv6, (Object)localMap$iv$iv6, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv6, (Object)compositeKeyHash$iv$iv6, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv6, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv6, (Object)materialized$iv$iv6, (Function2)ComposeUiNode.Companion.getSetModifier());
                void $i$a$-Layout-RowKt$Row$1$iv = $composer$iv8 = $composer$iv$iv$iv7;
                RowScope $this$CastRemoteControls_u24lambda_u246_u245 = (RowScope)RowScopeInstance.INSTANCE;
                ImageVector imageVector3 = VolumeUpKt.getVolumeUp((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE);
                long l5 = CastMuted;
                it$iv3 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
                IconKt.Icon-ww6aTOc((ImageVector)imageVector3, (String)"Volumen del televisor", (Modifier)it$iv3, (long)l5, (Composer)$composer7, (int)3504, (int)0);
                imageVector3 = TestTagKt.testTag((Modifier)RowScope.weight$default((RowScope)$this$CastRemoteControls_u24lambda_u246_u245, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (String)"cast-volume");
                modifier6 = SliderDefaults.INSTANCE.colors-q0g_0yA(Color.Companion.getWhite-0d7_KjU(), CastViolet, 0L, Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.13f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), 0L, 0L, 0L, 0L, 0L, 0L, (Composer)$composer7, 3126, 6, 1012);
                SliderState sliderState3 = volumeSlider;
                it$iv3 = $composer7;
                invalid$iv = $composer.changed((Object)volume$delegate) | ($dirty1 & 0x380) == 256;
                Object it$iv5 = $this$cache$iv5.rememberedValue();
                if (invalid$iv || it$iv5 == Composer.Companion.getEmpty()) {
                    sliderState3 = sliderState2 = sliderState3;
                    Function1 value$iv5 = arg_0 -> CastOverlayKt.CastRemoteControls$lambda$6$5$0$0(onVolumeChanging, volume$delegate, arg_0);
                    $this$cache$iv5.updateRememberedValue((Object)value$iv5);
                    object10 = value$iv5;
                } else {
                    object10 = it$iv5;
                }
                measurePolicy = (Function1)object10;
                Function1 function1 = measurePolicy;
                ImageVector imageVector4 = imageVector3;
                boolean bl4 = enabled;
                $this$cache$iv5 = $composer7;
                invalid$iv = $composer.changed((Object)volume$delegate) | ($dirty & 0x70000000) == 0x20000000;
                it$iv5 = $this$cache$iv5.rememberedValue();
                if (invalid$iv || it$iv5 == Composer.Companion.getEmpty()) {
                    boolean bl5 = bl4;
                    function0 = imageVector4;
                    Function1 function12 = function1;
                    sliderState2 = sliderState3;
                    Function0 function06 = () -> CastOverlayKt.CastRemoteControls$lambda$6$5$1$0(onVolume, volume$delegate);
                    sliderState3 = sliderState2;
                    function1 = function12;
                    imageVector4 = function0;
                    bl4 = bl5;
                    Function0 value$iv6 = function06;
                    $this$cache$iv5.updateRememberedValue((Object)value$iv6);
                    object9 = value$iv6;
                } else {
                    object9 = it$iv5;
                }
                measurePolicy = (Function0)object9;
                SliderKt.Slider((SliderState)sliderState3, (Function1)function1, (Modifier)imageVector4, (boolean)bl4, (Function0)measurePolicy, (SliderColors)modifier6, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1061217860, (boolean)true, (arg_0, arg_1, arg_2) -> CastOverlayKt.CastRemoteControls$lambda$6$5$2(enabled, arg_0, arg_1, arg_2), (Composer)$composer7, (int)54)), (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-532977411, (boolean)true, (arg_0, arg_1, arg_2) -> CastOverlayKt.CastRemoteControls$lambda$6$5$3(enabled, arg_0, arg_1, arg_2), (Composer)$composer7, (int)54)), (Composer)$composer7, (int)(0x6C00000 | SliderState.$stable), (int)64);
                Float f = CastOverlayKt.CastRemoteControls$lambda$4((MutableState<Float>)volume$delegate);
                TextKt.Text-Nvy7gAk((String)String.valueOf((int)((f != null ? f.floatValue() : state2.getVolume().floatValue()) * 100.0f)), null, (long)CastMuted, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer7, 6).getLabelMedium(), (Composer)$composer7, (int)384, (int)0, (int)131066);
                $composer$iv$iv$iv7.endNode();
                $composer6.endReplaceGroup();
            } else {
                $composer6.startReplaceGroup(-1014594624);
                $composer6.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        if ((scopeUpdateScope = $composer.endRestartGroup()) != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            String string8;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CastOverlayKt.CastRemoteControls$lambda$7(string8, (int)var1_1, (CastPlaybackState)var2_2, (boolean)var3_3, hasNext, onPlay, onPause, onStop, onSeek, onVolume, onPrevious, onNext, onVolumeChanging, modifier, $changed, $changed1, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-846633490, startOffset=14445, endOffset=14593)
    private static final void CastSliderThumb(boolean enabled, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(-846633490);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(enabled) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-846633490, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.CastSliderThumb (CastOverlay.kt:231)");
            }
            BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)10.0f)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(enabled ? 1.0f : 0.4f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (Composer)$composer, (int)0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CastOverlayKt.CastSliderThumb$lambda$0(bl, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-26142283, startOffset=14655, endOffset=15042)
    private static final void CastSliderTrack(SliderState state2, boolean enabled, Composer $composer, int $changed) {
        void var2_2;
        $composer = $composer.startRestartGroup(-26142283);
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= (($changed & 8) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty2 |= $composer.changed(enabled) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty2 & 0x13) != 18, $dirty2 & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-26142283, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.CastSliderTrack (CastOverlay.kt:237)");
            }
            Modifier $dirty2 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)3.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.13f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            Composer $composer$iv = $composer;
            Object[] objectArray = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)objectArray, (boolean)false);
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
            Object[] objectArray2 = new Color[2];
            objectArray = objectArray2;
            objectArray2[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)CastViolet, (float)(enabled ? 1.0f : 0.4f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            objectArray[1] = Color.box-impl((long)ColorKt.Color((long)4287595235L));
            BoxKt.Box((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxHeight$default((Modifier)SizeKt.fillMaxWidth((Modifier)((Modifier)Modifier.Companion), (float)RangesKt.coerceIn((float)state2.getValue(), (float)0.0f, (float)1.0f)), (float)0.0f, (int)1, null), (Brush)Brush.Companion.horizontalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (Composer)$composer2, (int)0);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var1_1;
            SliderState sliderState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CastOverlayKt.CastSliderTrack$lambda$1(sliderState, (boolean)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1678284966, startOffset=15064, endOffset=15429)
    private static final void CastRoundButton(ImageVector icon, String label, boolean enabled, Function0<Unit> action, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-1678284966);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)icon) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)label) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(enabled) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(action) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1678284966, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.CastRoundButton (CastOverlay.kt:245)");
            }
            IconButtonKt.IconButton(action, (Modifier)BackgroundKt.background-bw27NRU((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)48.0f)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.07f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (boolean)enabled, null, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)741876600, (boolean)true, (arg_0, arg_1) -> CastOverlayKt.CastRoundButton$lambda$0(enabled, icon, label, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)(0x180000 | 0xE & $dirty >> 9 | 0x380 & $dirty), (int)56);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CastOverlayKt.CastRoundButton$lambda$1(imageVector, (String)var1_1, (boolean)var2_2, (Function0)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static String formatCastTime(long ms) {
        void var0_1;
        void var2_2;
        long seconds = RangesKt.coerceAtLeast((long)ms, (long)0L) / 1000L;
        long minutes = seconds / 60L;
        String secondText = StringsKt.padStart((String)String.valueOf((long)(var2_2 % 60L)), (int)2, (char)'0');
        if (minutes >= 60L) {
            return minutes / 60L + ":" + StringsKt.padStart((String)String.valueOf(minutes % 60L), (int)2, (char)'0') + ":" + secondText;
        }
        return StringsKt.padStart((String)String.valueOf(minutes), (int)2, (char)'0') + ":" + (String)var0_1;
    }

    private static final float CastRadar$lambda$0(State<Float> $value$delegate) {
        State<Float> state2 = $value$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final Float CastRemoteControls$lambda$1(MutableState<Float> $scrub$delegate) {
        State state2 = (State)$scrub$delegate;
        return (Float)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void CastRemoteControls$lambda$2(MutableState<Float> $scrub$delegate, Float f) {
        void var1_1;
        MutableState<Float> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final Float CastRemoteControls$lambda$4(MutableState<Float> $volume$delegate) {
        State state2 = (State)$volume$delegate;
        return (Float)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void CastRemoteControls$lambda$5(MutableState<Float> $volume$delegate, Float f) {
        void var1_1;
        MutableState<Float> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CastOverlay$lambda$0$0$0(DrawScope $this$Canvas) {
        DrawScope drawScope;
        void val1$iv$iv;
        void var2_9;
        long l;
        long l2;
        Intrinsics.checkNotNullParameter((Object)$this$Canvas, (String)"$this$Canvas");
        Object[] objectArray = new Color[2];
        Object[] objectArray2 = objectArray;
        objectArray[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4292551246L), (float)0.46f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
        objectArray2[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
        long l3 = l2 = $this$Canvas.getSize-NH-jbRc();
        int n = (int)(l2 >> 32);
        float f = Float.intBitsToFloat(n) * 0.2f;
        long l4 = l = $this$Canvas.getSize-NH-jbRc();
        int n2 = (int)l;
        float y$iv = Float.intBitsToFloat(n2) * 0.38f;
        float f2 = f;
        void val2$iv$iv = var2_9;
        long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
        long v2$iv$iv = Float.floatToRawIntBits((float)val2$iv$iv);
        DrawScope.drawRect-AsUm42w$default((DrawScope)$this$Canvas, (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)(Size.getMaxDimension-impl((long)drawScope.getSize-NH-jbRc()) * 0.56f), (int)0, (int)8, null), (long)0L, (long)0L, (float)0.0f, null, null, (int)0, (int)126, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1847587844, startOffset=2881, endOffset=5564)
    private static final Unit CastOverlay$lambda$0(Function0 $onNavigateBack, CastPlaybackState $state, String $deviceName, String $status, String $animeName, int $episodeNumber, boolean $hasPrevious, boolean $hasNext, Function0 $onPlay, Function0 $onPause, Function0 $onStop, Function1 $onSeekTo, Function1 $onVolume, Function0 $onPrevious, Function0 $onNext, Function1 $onVolumeChanging, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$BoxWithConstraints, (String)"$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)$this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Arrangement.HorizontalOrVertical $this$CastOverlay_u24lambda_u240_u241_u240;
            Function0 $composer$iv;
            Alignment.Vertical $composer$iv$iv$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Object object;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1847587844, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.CastOverlay.<anonymous> (CastOverlay.kt:72)");
            }
            Modifier modifier = $this$BoxWithConstraints.matchParentSize((Modifier)Modifier.Companion);
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Modifier modifier2;
                modifier = modifier2 = modifier;
                Function1 value$iv = CastOverlayKt::CastOverlay$lambda$0$0$0;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Function1 value$iv = (Function1)object;
            CanvasKt.Canvas((Modifier)modifier, (Function1)value$iv, (Composer)$composer, (int)48);
            boolean landscape = Dp.compareTo-0680j_4((float)$this$BoxWithConstraints.getMaxWidth-D9Ej5fM(), (float)$this$BoxWithConstraints.getMaxHeight-D9Ej5fM()) > 0;
            boolean compact = Dp.compareTo-0680j_4((float)$this$BoxWithConstraints.getMaxWidth-D9Ej5fM(), (float)Dp.constructor-impl((float)720.0f)) < 0;
            Modifier modifier3 = PaddingKt.padding-VpY3zN4((Modifier)WindowInsetsPadding_skikoKt.safeDrawingPadding((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null)), (float)Dp.constructor-impl((float)18.0f), (float)Dp.constructor-impl((float)8.0f));
            Composer $composer$iv2 = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)0);
            Composer $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv;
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
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv2;
            ColumnScope $this$CastOverlay_u24lambda_u240_u241 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            if (!landscape) {
                void $composer3;
                void measurePolicy$iv$iv2;
                void modifier$iv$iv2;
                void verticalAlignment$iv;
                $composer2.startReplaceGroup(641920121);
                Modifier compositeKeyHash$iv$iv2 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                localMap$iv$iv = Alignment.Companion.getCenterVertically();
                void $composer$iv4 = $composer2;
                Arrangement.Horizontal horizontal = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontal, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv4, (int)48);
                void $composer$iv$iv2 = $composer$iv4;
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
                Function0 function02 = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv = $composer$iv$iv2;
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
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer$iv = $composer$iv$iv$iv;
                materialized$iv$iv2 = $composer$iv;
                $this$CastOverlay_u24lambda_u240_u241_u240 = (RowScope)RowScopeInstance.INSTANCE;
                IconButtonKt.IconButton((Function0)$onNavigateBack, null, (boolean)false, null, null, null, ComposableSingletons$CastOverlayKt.INSTANCE.getLambda$1996729617$KawaiiAnimesKMP_composeApp(), (Composer)$composer3, (int)0x180000, (int)62);
                long l = CastMuted;
                TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer3, 6).getLabelLarge();
                Modifier modifier4 = RowScope.weight$default((RowScope)$this$CastOverlay_u24lambda_u240_u241_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
                TextKt.Text-Nvy7gAk((String)"Transmitiendo a TV", (Modifier)modifier4, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer3, (int)390, (int)0, (int)131064);
                if ($state.getPhase() == CastPhase.RECONNECTING) {
                    $composer3.startReplaceGroup(2029360785);
                    ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f)), (long)CastViolet, (float)Dp.constructor-impl((float)2.0f), (long)0L, (int)0, (float)0.0f, (Composer)$composer3, (int)438, (int)56);
                    SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer3, (int)6);
                    TextKt.Text-Nvy7gAk((String)"Reconectando", null, (long)ColorKt.Color((long)4294954890L), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer3, 6).getLabelMedium(), (Composer)$composer3, (int)390, (int)0, (int)131066);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(2029639475);
                    $composer3.endReplaceGroup();
                }
                $composer$iv$iv$iv.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1574594860);
                $composer2.endReplaceGroup();
            }
            if (landscape) {
                void $composer4;
                void measurePolicy$iv$iv3;
                void modifier$iv;
                MeasurePolicy verticalAlignment$iv;
                void horizontalArrangement$iv;
                $composer2.startReplaceGroup(-1574532023);
                Modifier $composer3 = SizeKt.fillMaxWidth$default((Modifier)ColumnScope.weight$default((ColumnScope)$this$CastOverlay_u24lambda_u240_u241, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (float)0.0f, (int)1, null);
                $composer$iv$iv$iv = Alignment.Companion.getCenterVertically();
                $this$CastOverlay_u24lambda_u240_u241_u240 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)18.0f));
                Modifier compositeKeyHash$iv$iv3 = $composer3;
                $this$CastOverlay_u24lambda_u240_u241 = (Arrangement.Horizontal)$this$CastOverlay_u24lambda_u240_u241_u240;
                $composer3 = $composer$iv$iv$iv;
                $composer$iv = $composer2;
                measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
                horizontalArrangement$iv = modifier$iv;
                verticalAlignment$iv = measurePolicy$iv;
                void $composer$iv$iv3 = $composer$iv;
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
                localMap$iv$iv = $composer$iv$iv3.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
                $composer$iv = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv = $composer$iv$iv3;
                if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv.startReusableNode();
                if ($composer$iv$iv$iv.getInserting()) {
                    $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                Modifier modifier5 = $composer$iv5 = $composer$iv$iv$iv;
                RowScope $this$CastOverlay_u24lambda_u240_u241_u241 = (RowScope)RowScopeInstance.INSTANCE;
                CastOverlayKt.CastDeviceIdentity($deviceName, $status, $state, SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)(compact ? Dp.constructor-impl((float)150.0f) : Dp.constructor-impl((float)200.0f))), (Composer)$composer4, 0);
                CastOverlayKt.CastRemoteControls($animeName, $episodeNumber, $state, $hasPrevious, $hasNext, (Function0<Unit>)$onPlay, (Function0<Unit>)$onPause, (Function0<Unit>)$onStop, (Function1<? super Long, Unit>)$onSeekTo, (Function1<? super Float, Unit>)$onVolume, (Function0<Unit>)$onPrevious, (Function0<Unit>)$onNext, (Function1<? super Float, Unit>)$onVolumeChanging, ScrollKt.verticalScroll$default((Modifier)RowScope.weight$default((RowScope)$this$CastOverlay_u24lambda_u240_u241_u241, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (ScrollState)ScrollKt.rememberScrollState((int)0, (Composer)$composer4, (int)0, (int)1), (boolean)false, null, (boolean)false, (int)14, null), (Composer)$composer4, 0, 0);
                $composer$iv$iv$iv.endNode();
                $composer2.endReplaceGroup();
            } else {
                void var1_1;
                void var3_3;
                void var2_2;
                void measurePolicy$iv$iv4;
                void modifier$iv;
                MeasurePolicy horizontalAlignment$iv2;
                $composer2.startReplaceGroup(-1573944046);
                Modifier $composer$iv5 = ScrollKt.verticalScroll$default((Modifier)ColumnScope.weight$default((ColumnScope)materialized$iv$iv, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (ScrollState)ScrollKt.rememberScrollState((int)0, (Composer)$composer2, (int)0, (int)1), (boolean)false, null, (boolean)false, (int)14, null);
                localMap$iv$iv = Alignment.Companion.getCenterHorizontally();
                $this$Layout_u24lambda_u240$iv$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)24.0f));
                Modifier $composer$iv$iv3 = $composer$iv5;
                materialized$iv$iv = (Arrangement.Vertical)$this$Layout_u24lambda_u240$iv$iv;
                $composer$iv5 = localMap$iv$iv;
                $composer$iv = $composer2;
                measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv, (int)54);
                verticalArrangement$iv = modifier$iv;
                horizontalAlignment$iv2 = measurePolicy$iv;
                $composer$iv$iv3 = $composer$iv;
                int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
                localMap$iv$iv = $composer$iv$iv3.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
                $composer$iv = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv = $composer$iv$iv3;
                if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv.startReusableNode();
                if ($composer$iv$iv$iv.getInserting()) {
                    $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv4, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv5, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                Modifier $composer4 = $composer$iv5 = $composer$iv$iv$iv;
                ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                CastOverlayKt.CastDeviceIdentity((String)var2_2, (String)var3_3, $state, PaddingKt.padding-qDBjuR0$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)0.0f, (float)Dp.constructor-impl((float)12.0f), (float)0.0f, (float)0.0f, (int)13, null), (Composer)$composer4, 3072);
                CastOverlayKt.CastRemoteControls($animeName, $episodeNumber, (CastPlaybackState)var1_1, $hasPrevious, $hasNext, (Function0<Unit>)$onPlay, (Function0<Unit>)$onPause, (Function0<Unit>)$onStop, (Function1<? super Long, Unit>)$onSeekTo, (Function1<? super Float, Unit>)$onVolume, (Function0<Unit>)$onPrevious, (Function0<Unit>)$onNext, (Function1<? super Float, Unit>)$onVolumeChanging, SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Composer)$composer4, 0, 3072);
                $composer$iv$iv$iv.endNode();
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            if (landscape) {
                Function0 function03;
                $composer.startReplaceGroup(1710504269);
                IconButtonKt.IconButton((Function0)function03, (Modifier)WindowInsetsPadding_skikoKt.safeDrawingPadding((Modifier)$this$BoxWithConstraints.align((Modifier)Modifier.Companion, Alignment.Companion.getTopStart())), (boolean)false, null, null, null, ComposableSingletons$CastOverlayKt.INSTANCE.getLambda$366204331$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x180000, (int)60);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1486217950);
                $composer.endReplaceGroup();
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
    private static final Unit CastOverlay$lambda$1(String $deviceName, String $animeName, int $episodeNumber, CastPlaybackState $state, boolean $hasPrevious, boolean $hasNext, Function0 $onPlay, Function0 $onPause, Function0 $onStop, Function1 $onSeekTo, Function1 $onVolume, Function0 $onPrevious, Function0 $onNext, Function0 $onNavigateBack, Function1 $onVolumeChanging, int $$changed, int $$changed1, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CastOverlayKt.CastOverlay($deviceName, (String)var1_1, (int)var2_2, (CastPlaybackState)var3_3, $hasPrevious, $hasNext, (Function0<Unit>)$onPlay, (Function0<Unit>)$onPause, (Function0<Unit>)$onStop, (Function1<? super Long, Unit>)$onSeekTo, (Function1<? super Float, Unit>)$onVolume, (Function0<Unit>)$onPrevious, (Function0<Unit>)$onNext, (Function0<Unit>)$onNavigateBack, (Function1<? super Float, Unit>)$onVolumeChanging, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), RecomposeScopeImplKt.updateChangedFlags((int)$$changed1), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1092573170, startOffset=6294, endOffset=6477)
    private static final Unit CastDeviceIdentity$lambda$0$1(String $status, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            String string2;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)1092573170, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.CastDeviceIdentity.<anonymous>.<anonymous> (CastOverlay.kt:121)");
            }
            long l = CastMuted;
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelMedium();
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)12.0f), (float)Dp.constructor-impl((float)7.0f));
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer, (int)432, (int)0, (int)131064);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CastDeviceIdentity$lambda$1(String $name, String $status, CastPlaybackState $state, Modifier $modifier, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CastOverlayKt.CastDeviceIdentity($name, (String)var1_1, (CastPlaybackState)var2_2, (Modifier)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CastRadar$lambda$1$0(boolean $active2, float $pulse, float $progress, DrawScope $this$Canvas) {
        Intrinsics.checkNotNullParameter((Object)$this$Canvas, (String)"$this$Canvas");
        float radius = Size.getMinDimension-impl((long)$this$Canvas.getSize-NH-jbRc()) * 0.38f;
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$Canvas, (long)Color.copy-wmQWz5c$default((long)CastViolet, (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)radius, (long)0L, (float)0.0f, null, null, (int)0, (int)124, null);
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$Canvas, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)radius, (long)0L, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke($this$Canvas.toPx-0680j_4(Dp.constructor-impl((float)3.0f)), 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)108, null);
        if ($active2) {
            DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$Canvas, (long)Color.copy-wmQWz5c$default((long)CastViolet, (float)((1.0f - $pulse) * 0.4f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(radius * (0.8f + $pulse * 0.55f)), (long)0L, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke($this$Canvas.toPx-0680j_4(Dp.constructor-impl((float)1.0f)), 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)108, null);
        }
        if ($progress > 0.0f) {
            void var3_4;
            void var2_3;
            void var1_2;
            void var0_1;
            void val2$iv$iv;
            float val1$iv$iv;
            float $active2 = radius;
            float y$iv = radius;
            long v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv);
            long v2$iv$iv = Float.floatToRawIntBits((float)val2$iv$iv);
            long l = Offset.minus-MK-Hz9U((long)$this$Canvas.getCenter-F1C5BW0(), (long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)));
            val1$iv$iv = radius * 2.0f;
            float height$iv = radius * 2.0f;
            v1$iv$iv = Float.floatToRawIntBits((float)var0_1);
            v2$iv$iv = Float.floatToRawIntBits((float)var1_2);
            DrawScope.drawArc-yD3GUKo$default((DrawScope)$this$Canvas, (long)CastViolet, (float)-90.0f, (float)(360.0f * RangesKt.coerceIn((float)var2_3, (float)0.0f, (float)1.0f)), (boolean)false, (long)l, (long)Size.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(var3_4.toPx-0680j_4(Dp.constructor-impl((float)3.0f)), 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)832, null);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CastRadar$lambda$2(boolean $active, float $progress, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CastOverlayKt.CastRadar($active, (float)var1_1, (Modifier)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CastRemoteControls$lambda$6$2$0$0(MutableState $scrub$delegate, float it) {
        void var1_1;
        CastOverlayKt.CastRemoteControls$lambda$2((MutableState<Float>)$scrub$delegate, Float.valueOf((float)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CastRemoteControls$lambda$6$2$1$0(MutableState $scrub$delegate, Function1 $onSeek, CastPlaybackState $state) {
        MutableState mutableState;
        Float f = CastOverlayKt.CastRemoteControls$lambda$1((MutableState<Float>)$scrub$delegate);
        if (f != null) {
            void var2_2;
            void var3_3;
            void var1_1;
            float it = ((Number)f).floatValue();
            var1_1.invoke((Object)((long)(var3_3 * (float)var2_2.getDurationMs())));
        }
        CastOverlayKt.CastRemoteControls$lambda$2((MutableState<Float>)mutableState, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=243734168, startOffset=10020, endOffset=10052)
    private static final Unit CastRemoteControls$lambda$6$2$2(boolean $seekEnabled, SliderState it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)243734168, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.CastRemoteControls.<anonymous>.<anonymous>.<anonymous> (CastOverlay.kt:179)");
            }
            CastOverlayKt.CastSliderThumb(bl, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-154978599, startOffset=10062, endOffset=10098)
    private static final Unit CastRemoteControls$lambda$6$2$3(boolean $seekEnabled, SliderState it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            void var3_3;
            $dirty |= ((var3_3 & 8) == 0 ? $composer.changed((Object)it) : $composer.changedInstance((Object)it)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            boolean bl;
            void var1_1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-154978599, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.CastRemoteControls.<anonymous>.<anonymous>.<anonymous> (CastOverlay.kt:179)");
            }
            CastOverlayKt.CastSliderTrack((SliderState)var1_1, bl, $composer, SliderState.$stable | 0xE & $dirty);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CastRemoteControls$lambda$6$3$0$0(Function1 $onSeek, CastPlaybackState $state) {
        void var1_1;
        $onSeek.invoke((Object)RangesKt.coerceAtLeast((long)(var1_1.getDisplayedPositionMs() - 10000L), (long)0L));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1463556482, startOffset=11473, endOffset=11903)
    private static final Unit CastRemoteControls$lambda$6$3$1(boolean $enabled, CastPlaybackState $state, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-1463556482, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.CastRemoteControls.<anonymous>.<anonymous>.<anonymous> (CastOverlay.kt:192)");
            }
            if (!bl && !$state.isFinished() || $state.getSeekTargetMs() != null) {
                $composer.startReplaceGroup(-2023470667);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)28.0f)), (long)CastViolet, (float)Dp.constructor-impl((float)3.0f), (long)0L, (int)0, (float)0.0f, (Composer)$composer, (int)438, (int)56);
                $composer.endReplaceGroup();
            } else {
                void var1_1;
                $composer.startReplaceGroup(-2023467042);
                IconKt.Icon-ww6aTOc((ImageVector)($state.isFinished() ? CheckKt.getCheck((Icons.Rounded)Icons.Rounded.INSTANCE) : ($state.isPlaying() ? PauseKt.getPause((Icons.Rounded)Icons.Rounded.INSTANCE) : PlayArrowKt.getPlayArrow((Icons.Rounded)Icons.Rounded.INSTANCE))), (String)(var1_1.isPlaying() ? "Pausar" : "Reproducir"), (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)38.0f)), (long)0L, (Composer)$composer, (int)384, (int)8);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CastRemoteControls$lambda$6$3$2$0(Function1 $onSeek, CastPlaybackState $state) {
        void var1_1;
        $onSeek.invoke((Object)(var1_1.getDisplayedPositionMs() + 10000L));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CastRemoteControls$lambda$6$4$0$0(Function1 $onSeek, CastPlaybackState $state) {
        void var1_1;
        $onSeek.invoke((Object)(var1_1.getDisplayedPositionMs() + 85000L));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1738857764, startOffset=12653, endOffset=12879)
    private static final Unit CastRemoteControls$lambda$6$4$1(boolean $seekEnabled, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-1738857764, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.CastRemoteControls.<anonymous>.<anonymous>.<anonymous> (CastOverlay.kt:203)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)FastForwardKt.getFastForward((Icons.Rounded)Icons.Rounded.INSTANCE), null, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)18.0f)), (long)0L, (Composer)$composer, (int)432, (int)8);
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)6.0f)), (Composer)$composer, (int)6);
            TextKt.Text-Nvy7gAk((String)"Saltar intro", null, (long)(bl ? Color.Companion.getWhite-0d7_KjU() : CastMuted), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262138);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CastRemoteControls$lambda$6$5$0$0(Function1 $onVolumeChanging, MutableState $volume$delegate, float it) {
        block0: {
            void var2_2;
            Function1 function1;
            CastOverlayKt.CastRemoteControls$lambda$5((MutableState<Float>)$volume$delegate, Float.valueOf(it));
            Function1 function12 = function1;
            if (function12 == null) break block0;
            function12.invoke((Object)Float.valueOf((float)var2_2));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CastRemoteControls$lambda$6$5$1$0(Function1 $onVolume, MutableState $volume$delegate) {
        void var1_1;
        Float f = CastOverlayKt.CastRemoteControls$lambda$4((MutableState<Float>)$volume$delegate);
        if (f != null) {
            Function1 function1;
            function1.invoke((Object)f);
        }
        CastOverlayKt.CastRemoteControls$lambda$5((MutableState<Float>)var1_1, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1061217860, startOffset=13938, endOffset=13966)
    private static final Unit CastRemoteControls$lambda$6$5$2(boolean $enabled, SliderState it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-1061217860, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.CastRemoteControls.<anonymous>.<anonymous>.<anonymous> (CastOverlay.kt:221)");
            }
            CastOverlayKt.CastSliderThumb(bl, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-532977411, startOffset=13976, endOffset=14008)
    private static final Unit CastRemoteControls$lambda$6$5$3(boolean $enabled, SliderState it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            void var3_3;
            $dirty |= ((var3_3 & 8) == 0 ? $composer.changed((Object)it) : $composer.changedInstance((Object)it)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            boolean bl;
            void var1_1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-532977411, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.CastRemoteControls.<anonymous>.<anonymous>.<anonymous> (CastOverlay.kt:221)");
            }
            CastOverlayKt.CastSliderTrack((SliderState)var1_1, bl, $composer, SliderState.$stable | 0xE & $dirty);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CastRemoteControls$lambda$7(String $animeName, int $episodeNumber, CastPlaybackState $state, boolean $hasPrevious, boolean $hasNext, Function0 $onPlay, Function0 $onPause, Function0 $onStop, Function1 $onSeek, Function1 $onVolume, Function0 $onPrevious, Function0 $onNext, Function1 $onVolumeChanging, Modifier $modifier, int $$changed, int $$changed1, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CastOverlayKt.CastRemoteControls($animeName, (int)var1_1, (CastPlaybackState)var2_2, (boolean)var3_3, $hasNext, (Function0<Unit>)$onPlay, (Function0<Unit>)$onPause, (Function0<Unit>)$onStop, (Function1<? super Long, Unit>)$onSeek, (Function1<? super Float, Unit>)$onVolume, (Function0<Unit>)$onPrevious, (Function0<Unit>)$onNext, (Function1<? super Float, Unit>)$onVolumeChanging, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), RecomposeScopeImplKt.updateChangedFlags((int)$$changed1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CastSliderThumb$lambda$0(boolean $enabled, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        CastOverlayKt.CastSliderThumb($enabled, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CastSliderTrack$lambda$1(SliderState $state, boolean $enabled, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        CastOverlayKt.CastSliderTrack($state, (boolean)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=741876600, startOffset=15300, endOffset=15427)
    private static final Unit CastRoundButton$lambda$0(boolean $enabled, ImageVector $icon, String $label, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var2_3;
            void var1_2;
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)741876600, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.CastRoundButton.<anonymous> (CastOverlay.kt:247)");
            }
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(bl ? 1.0f : 0.25f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)25.0f));
            IconKt.Icon-ww6aTOc((ImageVector)var1_2, (String)var2_3, (Modifier)modifier, (long)l, (Composer)$composer, (int)384, (int)0);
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
    private static final Unit CastRoundButton$lambda$1(ImageVector $icon, String $label, boolean $enabled, Function0 $action, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CastOverlayKt.CastRoundButton($icon, (String)var1_1, (boolean)var2_2, (Function0<Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[CastPhase.values().length];
            try {
                nArray[CastPhase.PREPARING.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[CastPhase.CONNECTING.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[CastPhase.LOADING.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[CastPhase.BUFFERING.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[CastPhase.RECONNECTING.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[CastPhase.PLAYING.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[CastPhase.PAUSED.ordinal()] = 7;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[CastPhase.FINISHED.ordinal()] = 8;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

