/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.AnimatedVisibilityKt
 *  androidx.compose.animation.AnimatedVisibilityScope
 *  androidx.compose.animation.EnterExitTransitionKt
 *  androidx.compose.animation.EnterTransition
 *  androidx.compose.animation.ExitTransition
 *  androidx.compose.animation.core.FiniteAnimationSpec
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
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
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.AlertDialog_skikoKt
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.SnackbarHostKt
 *  androidx.compose.material3.SnackbarHostState
 *  androidx.compose.material3.SnackbarResult
 *  androidx.compose.material3.SurfaceKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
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
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.awt.ComposePanel
 *  androidx.compose.ui.awt.LocalAwtWindowKt
 *  androidx.compose.ui.awt.RenderSettings
 *  androidx.compose.ui.awt.RenderSettings$SwingGraphics
 *  androidx.compose.ui.awt.SwingPanel_desktopKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.window.WindowPlacement
 *  androidx.compose.ui.window.WindowState
 *  androidx.lifecycle.compose.FlowExtKt
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.EmptyCoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$BooleanRef
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.reflect.KClass
 *  kotlin.reflect.KFunction
 *  kotlin.sequences.SequencesKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.flow.FlowCollector
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.scope.Scope
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AlertDialog_skikoKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.SnackbarResult;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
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
import androidx.compose.ui.awt.ComposePanel;
import androidx.compose.ui.awt.LocalAwtWindowKt;
import androidx.compose.ui.awt.RenderSettings;
import androidx.compose.ui.awt.SwingPanel_desktopKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.WindowPlacement;
import androidx.compose.ui.window.WindowState;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.MainKt;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPlaybackState;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.navigation.PlayerKey;
import com.darkdeveloper.kawaiianimes.ui.player.components.CastOverlayKt;
import com.darkdeveloper.kawaiianimes.ui.player.error.PlayerError;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.Anime4KShaderManager;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlaybackState;
import com.darkdeveloper.kawaiianimes.ui.player.platform.ScreenWakeLock;
import com.darkdeveloper.kawaiianimes.ui.player.screen.CommonPlayerControlsKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$PlayerScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.CountdownOverlayKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopCastUi;
import com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopCastUiKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlaybackFeedbackKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerDialog;
import com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerPanelsKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerSessionPreferences;
import com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopSeekFeedback;
import com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxBlockingErrorSurface;
import com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxMpvComposeOverlayKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxPrePlaybackOverlayContent;
import com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerErrorOverlayKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerLoadingOverlayKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerEvent;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerUiState;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.ResolvedServer;
import com.darkdeveloper.kawaiianimes.ui.theme.KawaiiThemeKt;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import com.darkdeveloper.kawaiianimes.utils.DesktopWindowHelper;
import java.awt.AlphaComposite;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Composite;
import java.awt.Container;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.KeyEventDispatcher;
import java.awt.KeyboardFocusManager;
import java.awt.Point;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.Serializable;
import java.lang.invoke.LambdaMetafactory;
import java.lang.runtime.SwitchBootstraps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JWindow;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u00db\u0001\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\f*\u0001t\u001a\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0000\u001a\u00a8\u0001\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u00182\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0000\u001a\b\u0010\u001e\u001a\u00020\u001fH\u0002\u001a\u008a\u0001\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\t2K\u0010&\u001aG\u0012\u0013\u0012\u00110\u0002\u00a2\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(*\u0012\u0013\u0012\u00110\u0002\u00a2\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(+\u0012\u0013\u0012\u00110,\u00a2\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\n0'H\u0007b\u0002\b/b\f\b0\u0012\b\b1\u0012\u0004\b\b(2\u00a2\u0006\u0002\u0010.\u001a{\u00103\u001a\u00020\n2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020,2\b\u00107\u001a\u0004\u0018\u0001082\f\u00109\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010;\u001a\u00020\u00062\u000e\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0=H\u0003b\u0002\b/b\f\b0\u0012\b\b1\u0012\u0004\b\b(2\u00a2\u0006\u0002\u0010?\u001a\u001a\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010B\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u0006H\u0000\u001a\"\u0010D\u001a\u0004\u0018\u00010E2\u0006\u0010F\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u0006H\u0000\u001a*\u0010G\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u00062\b\b\u0002\u0010I\u001a\u00020\u0006H\u0000\u001a\u0018\u0010J\u001a\u00020\u00062\u0006\u0010F\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u0006H\u0000\u001a\u00ed\u0003\u0010K\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020,2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00182\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020\n0\u00182\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\n0\u00182\f\u00109\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\n0\u00182\u0012\u0010[\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\n0\u00182\u0012\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u00182\u0006\u0010F\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u00062\u0006\u0010^\u001a\u00020\u00062\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0014\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u001a\u0010`\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u00182\b\u0010a\u001a\u0004\u0018\u00010\u00102\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\u00182\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\u00182\u0006\u0010b\u001a\u00020c2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u00182\u0016\b\u0002\u0010e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0018\u00010\u00182\b\b\u0002\u0010f\u001a\u00020\u00062\n\b\u0002\u0010g\u001a\u0004\u0018\u00010hH\u0001b\u0002\b/b\f\b0\u0012\b\b1\u0012\u0004\b\b(2\u00a2\u0006\u0002\u0010i\u001a-\u0010j\u001a\u00020\n2\f\u0010k\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0003b\u0002\b/b\f\b0\u0012\b\b1\u0012\u0004\b\b(2\u00a2\u0006\u0002\u0010l\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006m\u00b2\u0006\n\u0010L\u001a\u00020MX\u008a\u0084\u0002\u00b2\u0006\n\u0010N\u001a\u00020OX\u008a\u0084\u0002\u00b2\u0006\n\u0010n\u001a\u00020MX\u008a\u0084\u0002\u00b2\u0006\f\u0010o\u001a\u0004\u0018\u00010,X\u008a\u0084\u0002\u00b2\u0006\n\u0010P\u001a\u00020,X\u008a\u0084\u0002\u00b2\u0006\n\u0010p\u001a\u00020,X\u008a\u0084\u0002\u00b2\u0006\f\u0010q\u001a\u0004\u0018\u00010\u0010X\u008a\u008e\u0002\u00b2\u0006\n\u0010r\u001a\u00020\u0012X\u008a\u0084\u0002\u00b2\u0006\f\u0010s\u001a\u0004\u0018\u00010tX\u008a\u008e\u0002\u00b2\u0006\n\u0010u\u001a\u00020\u0006X\u008a\u008e\u0002\u00b2\u0006\u0012\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u008a\u008e\u0002\u00b2\u0006\n\u0010v\u001a\u00020\u0006X\u008a\u0084\u0002\u00b2\u0006\n\u0010w\u001a\u00020\u0006X\u008a\u008e\u0002\u00b2\u0006\n\u0010^\u001a\u00020\u0006X\u008a\u008e\u0002\u00b2\u0006\n\u0010x\u001a\u00020\u0002X\u008a\u008e\u0002\u00b2\u0006\n\u0010B\u001a\u00020\u0006X\u008a\u008e\u0002\u00b2\u0006\f\u0010g\u001a\u0004\u0018\u00010hX\u008a\u008e\u0002\u00b2\u0006\n\u0010y\u001a\u00020\u0006X\u008a\u008e\u0002\u00b2\u0006\u0016\u0010z\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0018X\u008a\u0084\u0002\u00b2\u0006\u0016\u0010{\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0018X\u008a\u0084\u0002\u00b2\u0006\u0016\u0010|\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u0018X\u008a\u0084\u0002\u00b2\u0006\u0010\u0010}\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002\u00b2\u0006\n\u0010~\u001a\u00020OX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u007f\u001a\u00020OX\u008a\u008e\u0002"}, d2={"DESKTOP_PLAYER_SHORTCUT_KEYS", "", "", "DESKTOP_OP_ED_SKIP_MS", "", "handleDesktopControlMenuShortcut", "", "keyCode", "dismiss", "Lkotlin/Function0;", "", "dispatchDesktopPlayerShortcut", "event", "Ljava/awt/event/KeyEvent;", "dismissControlMenu", "activeDialog", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog;", "castUi", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi;", "playbackShortcutsBlocked", "isFullscreen", "onToggleFullscreen", "onBack", "onEpisodeStep", "Lkotlin/Function1;", "onToggleDialog", "onDismissDialog", "onLocalShortcut", "DESKTOP_OVERLAY_PROGRESS_INTERVAL_MS", "DESKTOP_OVERLAY_BOUNDS_FALLBACK_MS", "createLinuxLoadingComposePanel", "Landroidx/compose/ui/awt/ComposePanel;", "PlayerScreen", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel;", "route", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;", "onNavigateBack", "onNavigateToEpisode", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "animeId", "episodeNumber", "", "languageCode", "(Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel;Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "LinuxPrePlaybackWindow", "videoPanel", "Ljava/awt/Component;", "selectedLanguage", "blockingError", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "onRetry", "onDismissError", "visible", "windowRef", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljavax/swing/JWindow;", "(Ljava/awt/Component;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLjava/util/concurrent/atomic/AtomicReference;Landroidx/compose/runtime/Composer;I)V", "linuxBlockingErrorSurface", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/LinuxBlockingErrorSurface;", "hasPlaybackStarted", "hasBlockingError", "linuxPrePlaybackOverlayContent", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/LinuxPrePlaybackOverlayContent;", "showLoading", "shouldShowDesktopControlsWindow", "overlayIsNeeded", "isCasting", "shouldShowDesktopLoadingWindow", "PlayerOverlayContent", "uiState", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;", "playbackState", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;", "effectiveAnime4KQuality", "onPlay", "onPause", "onSeekTo", "onToggleControlsLock", "onSpeedChanged", "", "onAnime4KSelected", "onCancelCountdown", "onServerSelected", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;", "onLanguageSelected", "onSpendPoint", "isTransitioning", "controlsVisible", "onToggleControlsVisibility", "onControlMenuChanged", "dialog", "snackbarHostState", "Landroidx/compose/material3/SnackbarHostState;", "onRequestEpisodeChange", "onSeekBy", "bufferingVisible", "seekFeedback", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopSeekFeedback;", "(Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZZLkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/SnackbarHostState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopSeekFeedback;Landroidx/compose/runtime/Composer;IIIIII)V", "KeyboardTutorialButton", "onClick", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "currentUiState", "playbackWarning", "currentEffectiveAnime4KQuality", "playerDialog", "currentCastUi", "pendingNavigation", "com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$PendingNav", "isBackNavigationPending", "canSpendPoints", "isBorderlessFullscreen", "controlsInteractionVersion", "delayedBuffering", "seekTo", "seekBy", "togglePlayerDialog", "currentToggleControls", "latestPlaybackState", "overlayPlaybackState"})
@SourceDebugExtension(value={"SMAP\nPlayerScreen.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt\n+ 2 Inject.kt\norg/koin/compose/InjectKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 10 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 14 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 15 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 16 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 17 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 18 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,1747:1\n90#2:1748\n88#2,4:1749\n92#2:1756\n1128#3,3:1753\n1131#3,3:1757\n1047#3,6:1760\n1047#3,6:1766\n1047#3,6:1772\n1047#3,6:1778\n1047#3,6:1784\n1047#3,6:1790\n1047#3,6:1796\n1047#3,6:1802\n1047#3,6:1808\n1047#3,6:1814\n1047#3,3:1827\n1050#3,3:1831\n1047#3,6:1834\n1047#3,6:1840\n1047#3,6:1846\n1047#3,6:1852\n1047#3,6:1858\n1047#3,6:1864\n1047#3,6:1870\n1047#3,6:1876\n1047#3,6:1882\n1047#3,6:1888\n1047#3,6:1894\n1047#3,6:1900\n1047#3,6:1906\n1047#3,6:1914\n1047#3,6:1920\n1047#3,6:1926\n1047#3,6:1932\n1047#3,6:1938\n1047#3,6:1944\n1047#3,6:1950\n1047#3,6:1956\n1047#3,6:1962\n1047#3,6:1969\n1047#3,6:1975\n1047#3,6:1981\n1047#3,6:1987\n1047#3,6:1993\n1047#3,6:1999\n1047#3,6:2005\n1047#3,6:2011\n1047#3,6:2017\n1047#3,6:2023\n1047#3,6:2029\n1047#3,6:2035\n1047#3,6:2041\n1047#3,6:2047\n1047#3,6:2085\n1047#3,6:2091\n1047#3,6:2097\n1047#3,6:2103\n1047#3,6:2109\n1047#3,6:2115\n1047#3,6:2121\n1047#3,6:2127\n1047#3,6:2133\n1047#3,6:2139\n1047#3,6:2145\n1047#3,6:2151\n1047#3,6:2157\n1047#3,6:2163\n1047#3,6:2169\n1047#3,6:2179\n1047#3,6:2185\n1047#3,3:2198\n1050#3,3:2202\n1047#3,6:2205\n1047#3,6:2211\n1047#3,6:2217\n1047#3,6:2223\n1047#3,6:2229\n1047#3,6:2235\n1047#3,6:2241\n1047#3,6:2247\n1047#3,6:2318\n1047#3,6:2324\n1047#3,6:2330\n1047#3,6:2336\n1047#3,6:2342\n1047#3,6:2348\n1047#3,6:2354\n1047#3,6:2360\n1047#3,6:2366\n1047#3,6:2372\n1047#3,6:2378\n1047#3,6:2384\n1047#3,6:2390\n1047#3,6:2396\n1047#3,6:2402\n1047#3,6:2408\n1047#3,6:2446\n1047#3,6:2452\n1047#3,6:2458\n1047#3,6:2464\n1047#3,6:2470\n1047#3,6:2476\n1047#3,6:2482\n1047#3,6:2488\n1047#3,6:2494\n1047#3,6:2500\n1047#3,6:2506\n1047#3,6:2512\n1047#3,6:2518\n1047#3,6:2524\n1047#3,6:2534\n1047#3,6:2540\n1047#3,6:2546\n1047#3,6:2552\n1047#3,6:2558\n1047#3,6:2564\n1047#3,6:2570\n1047#3,6:2576\n1047#3,6:2582\n1047#3,6:2588\n1047#3,6:2594\n1047#3,6:2600\n1047#3,6:2606\n1047#3,6:2612\n1047#3,6:2618\n1047#3,6:2624\n1047#3,6:2691\n1047#3,6:2699\n1047#3,6:2707\n1047#3,6:2713\n1047#3,6:2766\n1047#3,6:2772\n1047#3,6:2779\n1047#3,6:2785\n1047#3,6:2797\n1047#3,6:2803\n1047#3,6:2809\n1047#3,6:2815\n1047#3,6:2821\n1047#3,6:2937\n1047#3,6:2943\n1047#3,6:2949\n1047#3,6:2992\n869#4:1820\n866#4,6:1821\n869#4:2191\n866#4,6:2192\n867#5:1830\n867#5:2201\n75#6:1912\n75#6:1913\n1#7:1968\n70#8:2053\n67#8,9:2054\n77#8:2178\n70#8:2414\n67#8,9:2415\n77#8:2533\n70#8:2655\n68#8,8:2656\n77#8:2690\n70#8:2827\n67#8,9:2828\n77#8:2863\n70#8:2864\n68#8,8:2865\n70#8:2897\n67#8,9:2898\n77#8:2932\n77#8:2936\n70#8:2955\n67#8,9:2956\n77#8:2991\n81#9,6:2063\n88#9,6:2078\n96#9:2177\n81#9,6:2424\n88#9,6:2439\n96#9:2532\n81#9,6:2664\n88#9,6:2679\n96#9:2689\n81#9,6:2730\n88#9,6:2745\n96#9:2756\n81#9,6:2837\n88#9,6:2852\n96#9:2862\n81#9,6:2873\n88#9,6:2888\n81#9,6:2907\n88#9,6:2922\n96#9:2931\n96#9:2935\n81#9,6:2965\n88#9,6:2980\n96#9:2990\n402#10,9:2069\n411#10:2084\n412#10,2:2175\n402#10,9:2430\n411#10:2445\n412#10,2:2530\n402#10,9:2670\n411#10:2685\n412#10,2:2687\n402#10,9:2736\n411#10:2751\n412#10,2:2754\n402#10,9:2843\n411#10:2858\n412#10,2:2860\n402#10,9:2879\n411#10:2894\n402#10,9:2913\n411#10,3:2928\n412#10,2:2933\n402#10,9:2971\n411#10:2986\n412#10,2:2988\n142#11:2253\n142#11:2254\n142#11:2654\n142#11:2686\n142#11:2697\n142#11:2705\n142#11:2706\n142#11:2752\n142#11:2753\n142#11:2758\n142#11:2760\n142#11:2763\n142#11:2778\n142#11:2859\n142#11:2895\n142#11:2987\n85#12:2255\n85#12:2256\n85#12:2257\n85#12:2258\n85#12:2259\n85#12:2260\n85#12:2261\n117#12,2:2262\n85#12:2264\n85#12:2265\n117#12,2:2266\n85#12:2268\n117#12,2:2269\n85#12:2271\n117#12,2:2272\n85#12:2274\n85#12:2275\n117#12,2:2276\n85#12:2278\n117#12,2:2279\n85#12:2281\n117#12,2:2282\n85#12:2284\n117#12,2:2285\n85#12:2287\n117#12,2:2288\n85#12:2290\n117#12,2:2291\n85#12:2293\n85#12:2294\n85#12:2295\n85#12:2296\n85#12:2297\n85#12:2298\n117#12,2:2299\n237#13,5:2301\n237#13,5:2308\n237#13,5:2313\n237#13,5:2630\n237#13,5:2649\n2598#14,2:2306\n4253#15,12:2635\n296#16,2:2647\n296#16,2:2791\n1745#16:2793\n1820#16,3:2794\n82#17:2698\n78#17:2759\n64#17:2761\n82#17:2762\n64#17:2764\n82#17:2765\n61#17:2896\n87#18:2719\n83#18,10:2720\n94#18:2757\n*S KotlinDebug\n*F\n+ 1 PlayerScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt\n*L\n242#1:1748\n242#1:1749,4\n242#1:1756\n242#1:1753,3\n242#1:1757,3\n246#1:1760,6\n249#1:1766,6\n254#1:1772,6\n262#1:1778,6\n267#1:1784,6\n268#1:1790,6\n269#1:1796,6\n270#1:1802,6\n272#1:1808,6\n300#1:1814,6\n301#1:1827,3\n301#1:1831,3\n302#1:1834,6\n303#1:1840,6\n309#1:1846,6\n320#1:1852,6\n322#1:1858,6\n327#1:1864,6\n330#1:1870,6\n337#1:1876,6\n351#1:1882,6\n368#1:1888,6\n370#1:1894,6\n375#1:1900,6\n403#1:1906,6\n425#1:1914,6\n428#1:1920,6\n473#1:1926,6\n482#1:1932,6\n483#1:1938,6\n485#1:1944,6\n496#1:1950,6\n499#1:1956,6\n508#1:1962,6\n520#1:1969,6\n542#1:1975,6\n545#1:1981,6\n554#1:1987,6\n555#1:1993,6\n562#1:1999,6\n566#1:2005,6\n581#1:2011,6\n600#1:2017,6\n634#1:2023,6\n642#1:2029,6\n645#1:2035,6\n656#1:2041,6\n696#1:2047,6\n741#1:2085,6\n765#1:2091,6\n766#1:2097,6\n771#1:2103,6\n772#1:2109,6\n774#1:2115,6\n775#1:2121,6\n776#1:2127,6\n777#1:2133,6\n778#1:2139,6\n779#1:2145,6\n792#1:2151,6\n783#1:2157,6\n786#1:2163,6\n788#1:2169,6\n805#1:2179,6\n806#1:2185,6\n872#1:2198,3\n872#1:2202,3\n874#1:2205,6\n881#1:2211,6\n883#1:2217,6\n897#1:2223,6\n901#1:2229,6\n925#1:2235,6\n1267#1:2241,6\n1298#1:2247,6\n831#1:2318,6\n832#1:2324,6\n837#1:2330,6\n838#1:2336,6\n840#1:2342,6\n841#1:2348,6\n842#1:2354,6\n843#1:2360,6\n844#1:2366,6\n845#1:2372,6\n861#1:2378,6\n849#1:2384,6\n855#1:2390,6\n857#1:2396,6\n981#1:2402,6\n982#1:2408,6\n991#1:2446,6\n992#1:2452,6\n997#1:2458,6\n998#1:2464,6\n1000#1:2470,6\n1001#1:2476,6\n1002#1:2482,6\n1003#1:2488,6\n1004#1:2494,6\n1005#1:2500,6\n1018#1:2506,6\n1009#1:2512,6\n1012#1:2518,6\n1014#1:2524,6\n1049#1:2534,6\n1050#1:2540,6\n1051#1:2546,6\n1052#1:2552,6\n1053#1:2558,6\n1055#1:2564,6\n1056#1:2570,6\n1057#1:2576,6\n1058#1:2582,6\n1059#1:2588,6\n1060#1:2594,6\n1064#1:2600,6\n1067#1:2606,6\n1069#1:2612,6\n1070#1:2618,6\n1073#1:2624,6\n1517#1:2691,6\n1607#1:2699,6\n1693#1:2707,6\n1711#1:2713,6\n1488#1:2766,6\n1489#1:2772,6\n1535#1:2779,6\n1536#1:2785,6\n1579#1:2797,6\n1560#1:2803,6\n1561#1:2809,6\n1562#1:2815,6\n1563#1:2821,6\n1635#1:2937,6\n1639#1:2943,6\n1643#1:2949,6\n1667#1:2992,6\n301#1:1820\n301#1:1821,6\n872#1:2191\n872#1:2192,6\n301#1:1830\n872#1:2201\n420#1:1912\n421#1:1913\n732#1:2053\n732#1:2054,9\n732#1:2178\n974#1:2414\n974#1:2415,9\n974#1:2533\n1494#1:2655\n1494#1:2656,8\n1494#1:2690\n1598#1:2827\n1598#1:2828,9\n1598#1:2863\n1625#1:2864\n1625#1:2865,8\n1626#1:2897\n1626#1:2898,9\n1626#1:2932\n1625#1:2936\n1648#1:2955\n1648#1:2956,9\n1648#1:2991\n732#1:2063,6\n732#1:2078,6\n732#1:2177\n974#1:2424,6\n974#1:2439,6\n974#1:2532\n1494#1:2664,6\n1494#1:2679,6\n1494#1:2689\n1670#1:2730,6\n1670#1:2745,6\n1670#1:2756\n1598#1:2837,6\n1598#1:2852,6\n1598#1:2862\n1625#1:2873,6\n1625#1:2888,6\n1626#1:2907,6\n1626#1:2922,6\n1626#1:2931\n1625#1:2935\n1648#1:2965,6\n1648#1:2980,6\n1648#1:2990\n732#1:2069,9\n732#1:2084\n732#1:2175,2\n974#1:2430,9\n974#1:2445\n974#1:2530,2\n1494#1:2670,9\n1494#1:2685\n1494#1:2687,2\n1670#1:2736,9\n1670#1:2751\n1670#1:2754,2\n1598#1:2843,9\n1598#1:2858\n1598#1:2860,2\n1625#1:2879,9\n1625#1:2894\n1626#1:2913,9\n1626#1:2928,3\n1625#1:2933,2\n1648#1:2971,9\n1648#1:2986\n1648#1:2988,2\n1723#1:2253\n1725#1:2254\n1502#1:2654\n1496#1:2686\n1523#1:2697\n1700#1:2705\n1701#1:2706\n1673#1:2752\n1681#1:2753\n1476#1:2758\n1477#1:2760\n1478#1:2763\n1491#1:2778\n1605#1:2859\n1626#1:2895\n1653#1:2987\n238#1:2255\n239#1:2256\n240#1:2257\n243#1:2258\n244#1:2259\n245#1:2260\n302#1:2261\n302#1:2262,2\n311#1:2264\n320#1:2265\n320#1:2266,2\n322#1:2268\n322#1:2269,2\n368#1:2271\n368#1:2272,2\n369#1:2274\n425#1:2275\n425#1:2276,2\n482#1:2278\n482#1:2279,2\n483#1:2281\n483#1:2282,2\n496#1:2284\n496#1:2285,2\n542#1:2287\n542#1:2288,2\n554#1:2290\n554#1:2291,2\n562#1:2293\n566#1:2294\n581#1:2295\n874#1:2296\n880#1:2297\n881#1:2298\n881#1:2299,2\n429#1:2301,5\n697#1:2308,5\n724#1:2313,5\n1238#1:2630,5\n1374#1:2649,5\n707#1:2306,2\n1301#1:2635,12\n1302#1:2647,2\n1571#1:2791,2\n1575#1:2793\n1575#1:2794,3\n1523#1:2698\n1476#1:2759\n1477#1:2761\n1477#1:2762\n1478#1:2764\n1478#1:2765\n1626#1:2896\n1670#1:2719\n1670#1:2720,10\n1670#1:2757\n*E\n"})
public final class PlayerScreen_desktopKt {
    private static final Set<Integer> DESKTOP_PLAYER_SHORTCUT_KEYS;
    private static final long DESKTOP_OP_ED_SKIP_MS = 85000L;
    private static final long DESKTOP_OVERLAY_PROGRESS_INTERVAL_MS = 250L;
    private static final long DESKTOP_OVERLAY_BOUNDS_FALLBACK_MS = 500L;

    /*
     * WARNING - void declaration
     */
    private static boolean handleDesktopControlMenuShortcut(int keyCode, Function0<Unit> dismiss) {
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter(dismiss, (String)"dismiss");
        if (n != 27) {
            return false;
        }
        var1_1.invoke();
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private static boolean dispatchDesktopPlayerShortcut(KeyEvent event22, Function0<Unit> dismissControlMenu, DesktopPlayerDialog activeDialog, DesktopCastUi castUi, boolean playbackShortcutsBlocked, boolean isFullscreen, Function0<Unit> onToggleFullscreen, Function0<Unit> onBack, Function1<? super Integer, Unit> onEpisodeStep, Function1<? super DesktopPlayerDialog, Boolean> onToggleDialog, Function1<? super DesktopPlayerDialog, Unit> onDismissDialog, Function0<Unit> onLocalShortcut) {
        void var2_3;
        KeyEvent event22;
        Intrinsics.checkNotNullParameter((Object)event22, (String)"event");
        Intrinsics.checkNotNullParameter((Object)castUi, (String)"castUi");
        Intrinsics.checkNotNullParameter(onToggleFullscreen, (String)"onToggleFullscreen");
        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
        Intrinsics.checkNotNullParameter(onEpisodeStep, (String)"onEpisodeStep");
        Intrinsics.checkNotNullParameter(onToggleDialog, (String)"onToggleDialog");
        Intrinsics.checkNotNullParameter(onDismissDialog, (String)"onDismissDialog");
        Intrinsics.checkNotNullParameter(onLocalShortcut, (String)"onLocalShortcut");
        if (event22.getID() != 401 || !DESKTOP_PLAYER_SHORTCUT_KEYS.contains(event22.getKeyCode()) || event22.isControlDown() || event22.isAltDown() || event22.isMetaDown()) {
            return false;
        }
        if (dismissControlMenu != null) {
            void var1_2;
            int event22 = event22.getKeyCode();
            Intrinsics.checkNotNullParameter((Object)var1_2, (String)"dismiss");
            if (event22 != 27) {
                return false;
            }
            var1_2.invoke();
            return true;
        }
        switch (event22.getKeyCode()) {
            case 70: 
            case 122: {
                onToggleFullscreen.invoke();
                return true;
            }
            case 27: {
                DesktopPlayerDialog desktopPlayerDialog = activeDialog;
                if (desktopPlayerDialog != null) {
                    onDismissDialog.invoke((Object)desktopPlayerDialog);
                } else if (isFullscreen) {
                    onToggleFullscreen.invoke();
                } else {
                    onBack.invoke();
                }
                return true;
            }
        }
        if (playbackShortcutsBlocked) {
            return false;
        }
        switch (event22.getKeyCode()) {
            case 83: {
                return (Boolean)onToggleDialog.invoke((Object)DesktopPlayerDialog.Server.INSTANCE);
            }
            case 76: {
                return (Boolean)onToggleDialog.invoke((Object)DesktopPlayerDialog.Language.INSTANCE);
            }
            case 67: {
                return (Boolean)onToggleDialog.invoke((Object)DesktopPlayerDialog.Cast.INSTANCE);
            }
        }
        if (var2_3 != null) {
            return false;
        }
        block9 : switch (event22.getKeyCode()) {
            case 78: {
                onEpisodeStep.invoke((Object)1);
                break;
            }
            case 80: {
                onEpisodeStep.invoke((Object)-1);
                break;
            }
            default: {
                if (castUi.isCasting()) {
                    switch (event22.getKeyCode()) {
                        case 32: {
                            castUi.getOnTogglePlayback().invoke();
                            break;
                        }
                        case 37: {
                            castUi.getOnSeekBy().invoke((Object)(event22.isShiftDown() ? -30000L : -10000L));
                            break;
                        }
                        case 39: {
                            KeyEvent keyEvent;
                            castUi.getOnSeekBy().invoke((Object)(keyEvent.isShiftDown() ? 30000L : 10000L));
                            break;
                        }
                        case 38: {
                            castUi.getOnVolumeBy().invoke((Object)5);
                            break;
                        }
                        case 40: {
                            castUi.getOnVolumeBy().invoke((Object)-5);
                            break;
                        }
                        case 77: {
                            castUi.getOnToggleMute().invoke();
                            break;
                        }
                        case 79: {
                            void var3_4;
                            CastPlaybackState castPlaybackState = castUi.getState();
                            if ((castPlaybackState != null ? castPlaybackState.getSeekTargetMs() : null) != null) break block9;
                            var3_4.getOnSeekBy().invoke((Object)85000L);
                        }
                    }
                    break;
                }
                onLocalShortcut.invoke();
            }
        }
        return true;
    }

    private static final ComposePanel createLinuxLoadingComposePanel() {
        return new ComposePanel(null, null, (RenderSettings)new RenderSettings.SwingGraphics(), null, 11, null);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=957716761, startOffset=9323, endOffset=59710)
    public static final void PlayerScreen(PlayerViewModel viewModel, PlayerKey route, Function0<Unit> onNavigateBack, Function3<? super Integer, ? super Integer, ? super String, Unit> onNavigateToEpisode, Composer $composer, int $changed) {
        block172: {
            block171: {
                Intrinsics.checkNotNullParameter((Object)viewModel, (String)"viewModel");
                Intrinsics.checkNotNullParameter((Object)route, (String)"route");
                Intrinsics.checkNotNullParameter(onNavigateBack, (String)"onNavigateBack");
                Intrinsics.checkNotNullParameter(onNavigateToEpisode, (String)"onNavigateToEpisode");
                $composer = $composer.startRestartGroup(957716761);
                $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) != false ? 4 : 2;
                }
                if (($changed & 384) == 0) {
                    $dirty |= $composer.changedInstance(onNavigateBack) != false ? 256 : 128;
                }
                if (($changed & 3072) == 0) {
                    $dirty |= $composer.changedInstance(onNavigateToEpisode) != false ? 2048 : 1024;
                }
                if (!$composer.shouldExecute(($dirty & 1155) != 1154, $dirty & 1)) break block171;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)957716761, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen (PlayerScreen.desktop.kt:236)");
                }
                uiState$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), null, null, null, (Composer)$composer, (int)0, (int)7);
                playbackState$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getPlaybackState(), null, null, null, (Composer)$composer, (int)0, (int)7);
                currentUiState$delegate /* !! */  = SnapshotStateKt.rememberUpdatedState((Object)PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate), (Composer)$composer, (int)PlayerUiState.$stable);
                $composer$iv = $composer;
                scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
                var16_14 = $composer$iv;
                invalid$iv$iv = $composer$iv.changed(null) | $composer$iv.changed((Object)scope$iv);
                it$iv$iv = $this$cache$iv$iv.rememberedValue();
                if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                    value$iv$iv = Scope.get$default((Scope)scope$iv, (KClass)Reflection.getOrCreateKotlinClass(PlatformPlayer.class), null, null, (int)4, null);
                    $this$cache$iv$iv.updateRememberedValue(value$iv$iv);
                    v0 = value$iv$iv;
                } else {
                    v0 = it$iv$iv;
                }
                var23_25 = v0;
                var24_26 = v0;
                platformPlayer = (PlatformPlayer)v0;
                playbackWarning$delegate = FlowExtKt.collectAsStateWithLifecycle(platformPlayer.getWarning$KawaiiAnimesKMP_composeApp(), null, null, null, (Composer)$composer, (int)0, (int)7);
                effectiveAnime4KQuality$delegate = FlowExtKt.collectAsStateWithLifecycle(platformPlayer.getEffectiveAnime4KQuality$KawaiiAnimesKMP_composeApp(), null, null, null, (Composer)$composer, (int)0, (int)7);
                currentEffectiveAnime4KQuality$delegate = SnapshotStateKt.rememberUpdatedState((Object)PlayerScreen_desktopKt.PlayerScreen$lambda$4((State<String>)effectiveAnime4KQuality$delegate), (Composer)$composer, (int)0);
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = DesktopPlayerSessionPreferences.INSTANCE.getAnime4KQuality();
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v1 = value$iv;
                } else {
                    v1 = it$iv;
                }
                retainedAnime4KQuality = var15_32 = (String)v1;
                $this$cache$iv /* !! */  = $composer;
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = DesktopPlayerSessionPreferences.INSTANCE.isFullscreen();
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv);
                    v2 = value$iv;
                } else {
                    v2 = it$iv;
                }
                retainedFullscreen = $this$cache$iv = ((Boolean)v2).booleanValue();
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = new AtomicBoolean(false);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v3 = value$iv;
                } else {
                    v3 = it$iv;
                }
                $this$cache$iv /* !! */  = (AtomicBoolean)v3;
                preserveDesktopSessionRef = $this$cache$iv /* !! */ ;
                isMac = DesktopPlatform.INSTANCE.isMacOS();
                isWindows = DesktopPlatform.INSTANCE.isWindows();
                isLinux = DesktopPlatform.INSTANCE.isLinux();
                $this$cache$iv /* !! */  = $composer;
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv /* !! */  = isWindows;
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv /* !! */ );
                    v4 = value$iv /* !! */ ;
                } else {
                    v4 = it$iv;
                }
                useOverlayWindow = it$iv = ((Boolean)v4).booleanValue();
                $this$cache$iv /* !! */  = $composer;
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv /* !! */  = new AtomicReference<Object>(null);
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv /* !! */ );
                    v5 = value$iv /* !! */ ;
                } else {
                    v5 = it$iv;
                }
                $this$cache$iv /* !! */  = (AtomicReference)v5;
                controlsWindowRef = $this$cache$iv /* !! */ ;
                $this$cache$iv /* !! */  = $composer;
                it$iv /* !! */  = $this$cache$iv /* !! */ .rememberedValue();
                if (it$iv /* !! */  == Composer.Companion.getEmpty()) {
                    value$iv = new AtomicReference(null);
                    $this$cache$iv /* !! */ .updateRememberedValue(value$iv);
                    v6 = value$iv;
                } else {
                    v6 = it$iv /* !! */ ;
                }
                $this$cache$iv /* !! */  = (AtomicReference)v6;
                loadingWindowRef = $this$cache$iv /* !! */ ;
                $this$cache$iv /* !! */  = $composer;
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = new AtomicReference<Object>(null);
                    $this$cache$iv /* !! */ .updateRememberedValue(value$iv);
                    v7 = value$iv;
                } else {
                    v7 = it$iv;
                }
                $this$cache$iv /* !! */  = v7;
                overlaySyncRef = $this$cache$iv /* !! */ ;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = new AtomicBoolean(false);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v8 = value$iv;
                } else {
                    v8 = it$iv;
                }
                $this$cache$iv /* !! */  = (AtomicBoolean)v8;
                overlayClosingRef = $this$cache$iv /* !! */ ;
                it$iv /* !! */  = $composer;
                invalid$iv = $composer.changedInstance((Object)overlayClosingRef) | $composer.changedInstance((Object)controlsWindowRef) | $composer.changedInstance((Object)loadingWindowRef);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    value$iv = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, PlayerScreen$lambda$14$0(java.util.concurrent.atomic.AtomicBoolean java.util.concurrent.atomic.AtomicReference java.util.concurrent.atomic.AtomicReference ), ()Lkotlin/Unit;)((AtomicBoolean)overlayClosingRef, (AtomicReference)controlsWindowRef, (AtomicReference)loadingWindowRef);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v9 = value$iv;
                } else {
                    v9 = it$iv;
                }
                $this$cache$iv = (Function0)v9;
                disposeOverlayWindows = $this$cache$iv;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = new SnackbarHostState();
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v10 = value$iv;
                } else {
                    v10 = it$iv;
                }
                snackbarHostState = $this$cache$iv = (SnackbarHostState)v10;
                composer$iv = $composer$iv = $composer;
                $this$cache$iv$iv = $composer$iv;
                it$iv$iv = $this$cache$iv$iv.rememberedValue();
                if (it$iv$iv == Composer.Companion.getEmpty()) {
                    value$iv$iv = EffectsKt.createCompositionCoroutineScope((CoroutineContext)((CoroutineContext)EmptyCoroutineContext.INSTANCE), (Composer)composer$iv);
                    $this$cache$iv$iv.updateRememberedValue((Object)value$iv$iv);
                    v11 = value$iv$iv;
                } else {
                    v11 = it$iv$iv;
                }
                var37_63 = var40_60 = (CoroutineScope)v11;
                scope = var40_60;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v12 = value$iv;
                } else {
                    v12 = it$iv;
                }
                $composer$iv = (MutableState)v12;
                playerDialog$delegate = $composer$iv;
                $this$cache$iv /* !! */  = $composer;
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv /* !! */  = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, PlayerScreen$lambda$19$0(androidx.compose.runtime.MutableState com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerDialog ), (Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog;)Lkotlin/Unit;)((MutableState)playerDialog$delegate);
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv /* !! */ );
                    v13 = value$iv /* !! */ ;
                } else {
                    v13 = it$iv;
                }
                $this$cache$iv = (Function1)v13;
                dismissPlayerDialog = $this$cache$iv;
                v14 = viewModel;
                v15 = PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate);
                v16 = PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)playbackState$delegate);
                v17 = platformPlayer;
                v18 = snackbarHostState;
                if (!Intrinsics.areEqual((Object)PlayerScreen_desktopKt.PlayerScreen$lambda$17((MutableState<DesktopPlayerDialog>)playerDialog$delegate), (Object)DesktopPlayerDialog.Cast.INSTANCE)) ** GOTO lbl-1000
                $this$cache$iv /* !! */  = PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).getError();
                if (!($this$cache$iv /* !! */  != null ? $this$cache$iv /* !! */ .getShouldShowDialog() : false)) {
                    v19 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v19 = false;
                }
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    var142_69 = v19;
                    var141_70 = v18;
                    var140_71 = v17;
                    var139_72 = v16;
                    var138_73 = v15;
                    var137_74 /* !! */  = v14;
                    var143_75 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, PlayerScreen$lambda$20$0(kotlin.jvm.functions.Function1 ), ()Lkotlin/Unit;)((Function1)dismissPlayerDialog);
                    v14 = var137_74 /* !! */ ;
                    v15 = var138_73;
                    v16 = var139_72;
                    v17 = var140_71;
                    v18 = var141_70;
                    v19 = var142_69;
                    value$iv = var143_75;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v20 = value$iv;
                } else {
                    v20 = it$iv;
                }
                $this$cache$iv /* !! */  = (Function0)v20;
                castUi = DesktopCastUiKt.rememberDesktopCastUi(v14, v15, v16, v17, v18, v19, (Function0<Unit>)$this$cache$iv /* !! */ , $composer, 1597440 | PlayerViewModel.$stable | 14 & $dirty | PlayerUiState.$stable << 3 | PlatformPlayer.$stable << 9);
                currentCastUi$delegate = SnapshotStateKt.rememberUpdatedState((Object)castUi, (Composer)$composer, (int)0);
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v21 = value$iv;
                } else {
                    v21 = it$iv;
                }
                it$iv = (MutableState)v21;
                pendingNavigation$delegate /* !! */  = it$iv;
                $this$cache$iv /* !! */  = $composer;
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv);
                    v22 = value$iv;
                } else {
                    v22 = it$iv;
                }
                $this$cache$iv = (MutableState)v22;
                isBackNavigationPending$delegate = $this$cache$iv;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv /* !! */  = new Object(){
                        private boolean value;

                        public final boolean getValue() {
                            return this.value;
                        }

                        public final void setValue(boolean bl) {
                            this.value = true;
                        }
                    };
                    $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
                    v23 = value$iv /* !! */ ;
                } else {
                    v23 = it$iv;
                }
                $this$cache$iv /* !! */  = v23;
                changingEpisodeRef = $this$cache$iv /* !! */ ;
                v24 /* !! */  = PlayerScreen_desktopKt.PlayerScreen$lambda$26((MutableState<Boolean>)isBackNavigationPending$delegate);
                $this$cache$iv = $composer;
                invalid$iv = ($dirty & 896) == 256;
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var137_74 /* !! */  = v24 /* !! */ ;
                    var138_73 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(onNavigateBack, (MutableState<Boolean>)isBackNavigationPending$delegate, null){
                        private int label;
                        private /* synthetic */ Function0<Unit> $onNavigateBack;
                        private /* synthetic */ MutableState<Boolean> $isBackNavigationPending$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$onNavigateBack = var1_1;
                            this.$isBackNavigationPending$delegate = var2_2;
                            super(2, (Continuation)var3_3);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        public final Object invokeSuspend(Object $result) {
                            var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    if (!PlayerScreen_desktopKt.access$PlayerScreen$lambda$26(this.$isBackNavigationPending$delegate)) ** GOTO lbl14
                                    this.label = 1;
                                    if (DelayKt.delay((long)100L, (Continuation)((Continuation)this)) == var2_2) {
                                        return var2_2;
                                    }
                                    ** GOTO lbl12
                                }
                                case 1: {
                                    ResultKt.throwOnFailure((Object)var1_1);
lbl12:
                                    // 2 sources

                                    this.$onNavigateBack.invoke();
lbl14:
                                    // 2 sources

                                    return Unit.INSTANCE;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    v24 /* !! */  = var137_74 /* !! */ ;
                    value$iv = var138_73;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v25 = value$iv;
                } else {
                    v25 = it$iv;
                }
                $this$cache$iv /* !! */  = (Function2)v25;
                EffectsKt.LaunchedEffect((Object)v24 /* !! */ , (Function2)$this$cache$iv /* !! */ , (Composer)$composer, (int)0);
                invalid$iv = $composer;
                invalid$iv = $composer.changedInstance((Object)preserveDesktopSessionRef) | $composer.changedInstance((Object)changingEpisodeRef) | (($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false) | $composer.changedInstance((Object)platformPlayer) | $composer.changed((Object)currentCastUi$delegate) | $composer.changed((Object)disposeOverlayWindows);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    value$iv = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, PlayerScreen$lambda$30$0(java.util.concurrent.atomic.AtomicBoolean com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$changingEpisodeRef$1$1 com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer kotlin.jvm.functions.Function0 androidx.compose.runtime.MutableState androidx.compose.runtime.State ), ()Lkotlin/Unit;)((AtomicBoolean)preserveDesktopSessionRef, changingEpisodeRef, (PlayerViewModel)viewModel, (PlatformPlayer)platformPlayer, (Function0)disposeOverlayWindows, (MutableState)isBackNavigationPending$delegate, (State)currentCastUi$delegate);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v26 = value$iv;
                } else {
                    v26 = it$iv;
                }
                $this$cache$iv = (Function0)v26;
                safeNavigateBack = $this$cache$iv;
                v27 /* !! */  = PlayerScreen_desktopKt.PlayerScreen$lambda$23((MutableState<PlayerScreen.PendingNav>)pendingNavigation$delegate /* !! */ );
                $this$cache$iv = $composer;
                invalid$iv = ($dirty & 7168) == 2048 | $composer.changed((Object)currentUiState$delegate /* !! */ );
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var137_74 /* !! */  = v27 /* !! */ ;
                    var138_73 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(onNavigateToEpisode, (MutableState<PlayerScreen.PendingNav>)pendingNavigation$delegate /* !! */ , (State<PlayerUiState>)currentUiState$delegate /* !! */ , null){
                        private PlayerScreen.PendingNav L$0$5f790d9c;
                        private int label;
                        private /* synthetic */ Function3<Integer, Integer, String, Unit> $onNavigateToEpisode;
                        private /* synthetic */ MutableState<PlayerScreen.PendingNav> $pendingNavigation$delegate;
                        private /* synthetic */ State<PlayerUiState> $currentUiState$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$onNavigateToEpisode = var1_1;
                            @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000!\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\"\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$PendingNav", "", "targetEpisode", "", "language", "", "<init>", "(ILjava/lang/String;)V", "getTargetEpisode", "()I", "getLanguage", "()Ljava/lang/String;", "component1", "component2", "copy", "(ILjava/lang/String;)Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$PendingNav;", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp"})
                            public final class PlayerScreen.PendingNav {
                                private final int targetEpisode;
                                private final String language;

                                /*
                                 * WARNING - void declaration
                                 */
                                public PlayerScreen.PendingNav(int targetEpisode, String language) {
                                    void var2_2;
                                    void var1_1;
                                    Intrinsics.checkNotNullParameter((Object)language, (String)"language");
                                    this.targetEpisode = var1_1;
                                    this.language = var2_2;
                                }

                                public final int getTargetEpisode() {
                                    return this.targetEpisode;
                                }

                                public final String getLanguage() {
                                    return this.language;
                                }

                                private int component1() {
                                    return this.targetEpisode;
                                }

                                private String component2() {
                                    return this.language;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private static PlayerScreen.PendingNav copy(int targetEpisode, String language) {
                                    void var1_1;
                                    int n;
                                    Intrinsics.checkNotNullParameter((Object)language, (String)"language");
                                    return new PlayerScreen.PendingNav(n, (String)var1_1);
                                }

                                private static /* synthetic */ PlayerScreen.PendingNav copy$default$75575cf1(PlayerScreen.PendingNav pendingNav, int n, String string2, int n2) {
                                    if ((n2 & 1) != 0) {
                                        n = pendingNav.targetEpisode;
                                    }
                                    if ((n2 & 2) != 0) {
                                        string2 = pendingNav.language;
                                    }
                                    String string3 = string2;
                                    int n3 = n;
                                    Intrinsics.checkNotNullParameter((Object)string3, (String)"language");
                                    return new PlayerScreen.PendingNav(n3, string3);
                                }

                                public final String toString() {
                                    return "PendingNav(targetEpisode=" + this.targetEpisode + ", language=" + this.language + ")";
                                }

                                public final int hashCode() {
                                    int n = Integer.hashCode(this.targetEpisode);
                                    n = n * 31 + this.language.hashCode();
                                    return n;
                                }

                                public final boolean equals(Object other) {
                                    PlayerScreen.PendingNav pendingNav;
                                    if (this == other) {
                                        return true;
                                    }
                                    if (!(other instanceof PlayerScreen.PendingNav)) {
                                        return false;
                                    }
                                    pendingNav = pendingNav;
                                    if (this.targetEpisode != pendingNav.targetEpisode) {
                                        return false;
                                    }
                                    return Intrinsics.areEqual((Object)this.language, (Object)pendingNav.language);
                                }
                            }
                            this.$pendingNavigation$delegate = var2_2;
                            this.$currentUiState$delegate = var3_3;
                            super(2, $completion);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        public final Object invokeSuspend(Object $result) {
                            var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v0 = PlayerScreen_desktopKt.access$PlayerScreen$lambda$23(this.$pendingNavigation$delegate);
                                    if (v0 == null) {
                                        return Unit.INSTANCE;
                                    }
                                    this.L$0$5f790d9c = nav = v0;
                                    this.label = 1;
                                    if (DelayKt.delay((long)100L, (Continuation)((Continuation)this)) == var3_2) {
                                        return var3_2;
                                    }
                                    ** GOTO lbl16
                                }
                                case 1: {
                                    nav = this.L$0$5f790d9c;
                                    ResultKt.throwOnFailure((Object)var1_1);
lbl16:
                                    // 2 sources

                                    this.$onNavigateToEpisode.invoke((Object)Boxing.boxInt((int)PlayerScreen_desktopKt.access$PlayerScreen$lambda$2(this.$currentUiState$delegate).getAnimeId()), (Object)Boxing.boxInt((int)nav.getTargetEpisode()), (Object)var2_3.getLanguage());
                                    return Unit.INSTANCE;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    v27 /* !! */  = var137_74 /* !! */ ;
                    value$iv = var138_73;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v28 = value$iv;
                } else {
                    v28 = it$iv;
                }
                $this$cache$iv = (Function2)v28;
                EffectsKt.LaunchedEffect((Object)v27 /* !! */ , (Function2)$this$cache$iv, (Composer)$composer, (int)0);
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v29 = value$iv;
                } else {
                    v29 = it$iv;
                }
                it$iv = (MutableState)v29;
                dismissControlMenu$delegate = it$iv;
                canSpendPoints$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCanSpendPoints(), null, null, null, (Composer)$composer, (int)0, (int)7);
                v30 /* !! */  = PlayerScreen_desktopKt.PlayerScreen$lambda$35((State<Boolean>)canSpendPoints$delegate);
                it$iv = $composer;
                invalid$iv = $composer.changed((Object)canSpendPoints$delegate);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var137_74 /* !! */  = v30 /* !! */ ;
                    var138_73 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((State<Boolean>)canSpendPoints$delegate, (MutableState<DesktopPlayerDialog>)playerDialog$delegate, null){
                        private int label;
                        private /* synthetic */ State<Boolean> $canSpendPoints$delegate;
                        private /* synthetic */ MutableState<DesktopPlayerDialog> $playerDialog$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$canSpendPoints$delegate = var1_1;
                            this.$playerDialog$delegate = var2_2;
                            super(2, (Continuation)var3_3);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void var1_1;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)var1_1);
                            if (!PlayerScreen_desktopKt.access$PlayerScreen$lambda$35(this.$canSpendPoints$delegate) && PlayerScreen_desktopKt.access$PlayerScreen$lambda$17(this.$playerDialog$delegate) instanceof DesktopPlayerDialog.Points) {
                                PlayerScreen_desktopKt.access$PlayerScreen$lambda$18(this.$playerDialog$delegate, null);
                            }
                            return Unit.INSTANCE;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    v30 /* !! */  = var137_74 /* !! */ ;
                    value$iv = var138_73;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v31 = value$iv;
                } else {
                    v31 = it$iv;
                }
                $this$cache$iv = (Function2)v31;
                EffectsKt.LaunchedEffect((Object)v30 /* !! */ , (Function2)$this$cache$iv, (Composer)$composer, (int)0);
                v32 /* !! */  = Unit.INSTANCE;
                $this$cache$iv = $composer;
                invalid$iv = (($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false) | $composer.changedInstance((Object)scope) | $composer.changed((Object)currentUiState$delegate /* !! */ ) | $composer.changedInstance((Object)platformPlayer) | $composer.changed((Object)currentCastUi$delegate) | $composer.changedInstance((Object)preserveDesktopSessionRef) | $composer.changedInstance((Object)changingEpisodeRef) | $composer.changed((Object)disposeOverlayWindows);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var137_74 /* !! */  = v32 /* !! */ ;
                    var138_73 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(viewModel, scope, platformPlayer, snackbarHostState, (State<PlayerUiState>)currentUiState$delegate /* !! */ , (State<DesktopCastUi>)currentCastUi$delegate, (MutableState<Function0<Unit>>)dismissControlMenu$delegate, (MutableState<DesktopPlayerDialog>)playerDialog$delegate, preserveDesktopSessionRef, changingEpisodeRef, (Function0<Unit>)disposeOverlayWindows, (MutableState<PlayerScreen.PendingNav>)pendingNavigation$delegate /* !! */ , null){
                        private int label;
                        private /* synthetic */ PlayerViewModel $viewModel;
                        private /* synthetic */ CoroutineScope $scope;
                        private /* synthetic */ PlatformPlayer $platformPlayer;
                        private /* synthetic */ SnackbarHostState $snackbarHostState;
                        private /* synthetic */ State<PlayerUiState> $currentUiState$delegate;
                        private /* synthetic */ State<DesktopCastUi> $currentCastUi$delegate;
                        private /* synthetic */ MutableState<Function0<Unit>> $dismissControlMenu$delegate;
                        private /* synthetic */ MutableState<DesktopPlayerDialog> $playerDialog$delegate;
                        private /* synthetic */ AtomicBoolean $preserveDesktopSessionRef;
                        private /* synthetic */ PlayerScreen.changingEpisodeRef.1.1 $changingEpisodeRef;
                        private /* synthetic */ Function0<Unit> $disposeOverlayWindows;
                        private /* synthetic */ MutableState<PlayerScreen.PendingNav> $pendingNavigation$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$viewModel = var1_1;
                            this.$scope = var2_2;
                            this.$platformPlayer = var3_3;
                            this.$snackbarHostState = $snackbarHostState;
                            this.$currentUiState$delegate = $currentUiState$delegate;
                            this.$currentCastUi$delegate = $currentCastUi$delegate;
                            this.$dismissControlMenu$delegate = $dismissControlMenu$delegate;
                            this.$playerDialog$delegate = $playerDialog$delegate;
                            this.$preserveDesktopSessionRef = $preserveDesktopSessionRef;
                            this.$changingEpisodeRef = $changingEpisodeRef;
                            this.$disposeOverlayWindows = $disposeOverlayWindows;
                            this.$pendingNavigation$delegate = $pendingNavigation$delegate;
                            super(2, $completion);
                        }

                        /*
                         * WARNING - void declaration
                         * Enabled force condition propagation
                         * Lifted jumps to return sites
                         */
                        public final Object invokeSuspend(Object $result) {
                            Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    this.label = 1;
                                    if (this.$viewModel.getEvents().collect(new FlowCollector(this.$scope, this.$viewModel, this.$platformPlayer, this.$snackbarHostState, this.$currentUiState$delegate, this.$currentCastUi$delegate, this.$dismissControlMenu$delegate, this.$playerDialog$delegate, this.$preserveDesktopSessionRef, this.$changingEpisodeRef, this.$disposeOverlayWindows, this.$pendingNavigation$delegate){
                                        private /* synthetic */ CoroutineScope $scope;
                                        private /* synthetic */ PlayerViewModel $viewModel;
                                        private /* synthetic */ PlatformPlayer $platformPlayer;
                                        private /* synthetic */ SnackbarHostState $snackbarHostState;
                                        private /* synthetic */ State<PlayerUiState> $currentUiState$delegate;
                                        private /* synthetic */ State<DesktopCastUi> $currentCastUi$delegate;
                                        private /* synthetic */ MutableState<Function0<Unit>> $dismissControlMenu$delegate;
                                        private /* synthetic */ MutableState<DesktopPlayerDialog> $playerDialog$delegate;
                                        private /* synthetic */ AtomicBoolean $preserveDesktopSessionRef;
                                        private /* synthetic */ PlayerScreen.changingEpisodeRef.1.1 $changingEpisodeRef;
                                        private /* synthetic */ Function0<Unit> $disposeOverlayWindows;
                                        private /* synthetic */ MutableState<PendingNav> $pendingNavigation$delegate;
                                        {
                                            void var3_3;
                                            void var2_2;
                                            void var1_1;
                                            this.$scope = var1_1;
                                            this.$viewModel = var2_2;
                                            this.$platformPlayer = var3_3;
                                            this.$snackbarHostState = $snackbarHostState;
                                            this.$currentUiState$delegate = $currentUiState$delegate;
                                            this.$currentCastUi$delegate = $currentCastUi$delegate;
                                            this.$dismissControlMenu$delegate = $dismissControlMenu$delegate;
                                            this.$playerDialog$delegate = $playerDialog$delegate;
                                            this.$preserveDesktopSessionRef = $preserveDesktopSessionRef;
                                            this.$changingEpisodeRef = $changingEpisodeRef;
                                            this.$disposeOverlayWindows = $disposeOverlayWindows;
                                            this.$pendingNavigation$delegate = $pendingNavigation$delegate;
                                        }

                                        /*
                                         * WARNING - void declaration
                                         */
                                        private Object emit$a375dd0$fa9723f(PlayerEvent event) {
                                            switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{PlayerEvent.ShowSnackbar.class, PlayerEvent.AutoNextEpisode.class, PlayerEvent.ShowPointsDialog.class, PlayerEvent.ProceedEpisodeChange.class}, (Object)event, 0)) {
                                                case 0: {
                                                    BuildersKt.launch$default((CoroutineScope)this.$scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$snackbarHostState, (PlayerEvent)event, null){
                                                        private int label;
                                                        private /* synthetic */ SnackbarHostState $snackbarHostState;
                                                        private /* synthetic */ PlayerEvent $event;
                                                        {
                                                            void var3_3;
                                                            void var2_2;
                                                            void var1_1;
                                                            this.$snackbarHostState = var1_1;
                                                            this.$event = var2_2;
                                                            super(2, (Continuation)var3_3);
                                                        }

                                                        /*
                                                         * WARNING - void declaration
                                                         * Enabled force condition propagation
                                                         * Lifted jumps to return sites
                                                         */
                                                        public final Object invokeSuspend(Object $result) {
                                                            Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                            switch (this.label) {
                                                                case 0: {
                                                                    ResultKt.throwOnFailure((Object)$result);
                                                                    this.label = 1;
                                                                    if (SnackbarHostState.showSnackbar$default((SnackbarHostState)this.$snackbarHostState, (String)((PlayerEvent.ShowSnackbar)this.$event).getMessage(), null, (boolean)false, null, (Continuation)((Continuation)this), (int)14, null) != object) return Unit.INSTANCE;
                                                                    return object;
                                                                }
                                                                case 1: {
                                                                    void var1_1;
                                                                    ResultKt.throwOnFailure((Object)var1_1);
                                                                    return Unit.INSTANCE;
                                                                }
                                                            }
                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                        }

                                                        /*
                                                         * WARNING - void declaration
                                                         */
                                                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                            void var2_2;
                                                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                                        }

                                                        /*
                                                         * WARNING - void declaration
                                                         */
                                                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                                            void var2_2;
                                                            void var1_1;
                                                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                                        }
                                                    }), (int)3, null);
                                                    break;
                                                }
                                                case 1: {
                                                    Integer n = PlayerScreen_desktopKt.access$PlayerScreen$lambda$2(this.$currentUiState$delegate).getNextEpisodeNumber();
                                                    if (n != null) {
                                                        void var1_2;
                                                        event = n;
                                                        PlayerViewModel playerViewModel = this.$viewModel;
                                                        int p0 = ((Number)event).intValue();
                                                        playerViewModel.requestEpisodeChangeTarget((int)var1_2);
                                                    }
                                                    break;
                                                }
                                                case 2: {
                                                    void var1_1;
                                                    if (!((Boolean)this.$viewModel.getCanSpendPoints().getValue()).booleanValue()) {
                                                        return Unit.INSTANCE;
                                                    }
                                                    this.$viewModel.cancelCountdown();
                                                    this.$platformPlayer.pause();
                                                    if (PlayerScreen_desktopKt.access$PlayerScreen$lambda$21(this.$currentCastUi$delegate).isCasting()) {
                                                        PlayerScreen_desktopKt.access$PlayerScreen$lambda$21(this.$currentCastUi$delegate).getOnPause().invoke();
                                                    }
                                                    Function0 function0 = PlayerScreen_desktopKt.access$PlayerScreen$lambda$33(this.$dismissControlMenu$delegate);
                                                    if (function0 != null) {
                                                        function0.invoke();
                                                    }
                                                    PlayerScreen_desktopKt.access$PlayerScreen$lambda$18(this.$playerDialog$delegate, new DesktopPlayerDialog.Points(((PlayerEvent.ShowPointsDialog)var1_1).getTargetEpisode(), ((PlayerEvent.ShowPointsDialog)var1_1).getPointsAvailable()));
                                                    break;
                                                }
                                                case 3: {
                                                    void var1_1;
                                                    PlayerScreen_desktopKt.access$PlayerScreen$lambda$18(this.$playerDialog$delegate, null);
                                                    PlayerScreen_desktopKt.access$PlayerScreen$requestEpisodeChange(this.$preserveDesktopSessionRef, this.$changingEpisodeRef, this.$viewModel, this.$platformPlayer, this.$disposeOverlayWindows, this.$currentCastUi$delegate, this.$currentUiState$delegate, this.$pendingNavigation$delegate, ((PlayerEvent.ProceedEpisodeChange)var1_1).getTargetEpisode());
                                                    break;
                                                }
                                                default: {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }, (Continuation)this) != object) throw new KotlinNothingValueException();
                                    return object;
                                }
                                case 1: {
                                    void var1_1;
                                    ResultKt.throwOnFailure((Object)var1_1);
                                    throw new KotlinNothingValueException();
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    v32 /* !! */  = var137_74 /* !! */ ;
                    value$iv = var138_73;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v33 = value$iv;
                } else {
                    v33 = it$iv;
                }
                $this$cache$iv = (Function2)v33;
                EffectsKt.LaunchedEffect((Object)v32 /* !! */ , (Function2)$this$cache$iv, (Composer)$composer, (int)6);
                v34 /* !! */  = PlayerScreen_desktopKt.PlayerScreen$lambda$3((State<String>)playbackWarning$delegate);
                $this$cache$iv = $composer;
                invalid$iv = $composer.changed((Object)playbackWarning$delegate) | $composer.changedInstance((Object)platformPlayer);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var137_74 /* !! */  = v34 /* !! */ ;
                    var138_73 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((State<String>)playbackWarning$delegate, snackbarHostState, platformPlayer, null){
                        private PlatformPlayer L$0$5f790d9c;
                        private Object L$1;
                        private int label;
                        private /* synthetic */ State<String> $playbackWarning$delegate;
                        private /* synthetic */ SnackbarHostState $snackbarHostState;
                        private /* synthetic */ PlatformPlayer $platformPlayer;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$playbackWarning$delegate = var1_1;
                            this.$snackbarHostState = var2_2;
                            this.$platformPlayer = var3_3;
                            super(2, $completion);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        public final Object invokeSuspend(Object $result) {
                            var4_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v0 = PlayerScreen_desktopKt.access$PlayerScreen$lambda$3(this.$playbackWarning$delegate);
                                    if (v0 == null) break;
                                    $result = v0;
                                    var2_4 = this.$snackbarHostState;
                                    var3_5 = this.$platformPlayer;
                                    this.L$0$5f790d9c = var3_5;
                                    this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                    this.label = 1;
                                    v1 = SnackbarHostState.showSnackbar$default((SnackbarHostState)var2_4, (String)warning, null, (boolean)false, null, (Continuation)this, (int)14, null);
                                    ** if (v1 != var4_3) goto lbl17
lbl16:
                                    // 1 sources

                                    return var4_3;
lbl17:
                                    // 1 sources

                                    ** GOTO lbl25
                                }
                                case 1: {
                                    (String)this.L$1;
                                    var3_5 = this.L$0$5f790d9c;
                                    try {
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        v1 = var1_1;
lbl25:
                                        // 2 sources

                                        (SnackbarResult)v1;
                                        break;
                                    }
                                    catch (Throwable var1_2) {
                                        throw var1_2;
                                    }
                                    finally {
                                        var3_5.clearWarning$KawaiiAnimesKMP_composeApp();
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    v34 /* !! */  = var137_74 /* !! */ ;
                    value$iv = var138_73;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v35 = value$iv;
                } else {
                    v35 = it$iv;
                }
                $this$cache$iv = (Function2)v35;
                EffectsKt.LaunchedEffect((Object)v34 /* !! */ , (Function2)$this$cache$iv, (Composer)$composer, (int)0);
                $this$cache$iv = (CompositionLocal)MainKt.getLocalWindowState();
                invalid$iv = $composer;
                it$iv = invalid$iv.consume((CompositionLocal)this_$iv);
                windowState = (WindowState)it$iv;
                invalid$iv = (CompositionLocal)LocalAwtWindowKt.getLocalAwtWindow();
                canSpendPoints$delegate = $composer;
                currentUiState$delegate /* !! */  = canSpendPoints$delegate.consume((CompositionLocal)this_$iv);
                playerWindow = (Window)currentUiState$delegate /* !! */ ;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default((Object)retainedFullscreen, null, (int)2, null);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v36 = value$iv;
                } else {
                    v36 = it$iv;
                }
                canSpendPoints$delegate = (MutableState)v36;
                isBorderlessFullscreen$delegate = canSpendPoints$delegate;
                isFullscreen = isMac ? windowState.getPlacement() == WindowPlacement.Fullscreen : PlayerScreen_desktopKt.PlayerScreen$lambda$40((MutableState<Boolean>)isBorderlessFullscreen$delegate);
                v37 /* !! */  = Unit.INSTANCE;
                $this$cache$iv = $composer;
                invalid$iv = $composer.changed((Object)disposeOverlayWindows) | $composer.changedInstance((Object)changingEpisodeRef) | (($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false) | $composer.changedInstance((Object)platformPlayer) | $composer.changed((Object)currentCastUi$delegate) | $composer.changedInstance((Object)preserveDesktopSessionRef) | $composer.changed(isMac) | $composer.changedInstance((Object)windowState) | $composer.changedInstance((Object)playerWindow);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var137_74 /* !! */  = v37 /* !! */ ;
                    var138_73 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, PlayerScreen$lambda$42$0(kotlin.jvm.functions.Function0 com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$changingEpisodeRef$1$1 com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer java.util.concurrent.atomic.AtomicBoolean androidx.compose.runtime.State boolean androidx.compose.ui.window.WindowState java.awt.Window androidx.compose.runtime.DisposableEffectScope ), (Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;)((Function0)disposeOverlayWindows, changingEpisodeRef, (PlayerViewModel)viewModel, (PlatformPlayer)platformPlayer, (AtomicBoolean)preserveDesktopSessionRef, (State)currentCastUi$delegate, (boolean)isMac, (WindowState)windowState, (Window)playerWindow);
                    v37 /* !! */  = var137_74 /* !! */ ;
                    value$iv = var138_73;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v38 = value$iv;
                } else {
                    v38 = it$iv;
                }
                $this$cache$iv = (Function1)v38;
                EffectsKt.DisposableEffect((Object)v37 /* !! */ , (Function1)$this$cache$iv, (Composer)$composer, (int)6);
                isEnded = PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)playbackState$delegate).isEnded();
                v39 /* !! */  = PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)playbackState$delegate).isPlaying();
                v40 = isEnded;
                invalid$iv = $composer;
                invalid$iv = $composer.changed((Object)playbackState$delegate) | $composer.changed(isEnded);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var138_73 = v40;
                    var137_74 /* !! */  = v39 /* !! */ ;
                    var139_72 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(isEnded, (State<PlaybackState>)playbackState$delegate, null){
                        private int label;
                        private /* synthetic */ boolean $isEnded;
                        private /* synthetic */ State<PlaybackState> $playbackState$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$isEnded = var1_1;
                            this.$playbackState$delegate = var2_2;
                            super(2, (Continuation)var3_3);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void var1_1;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)var1_1);
                            if (PlayerScreen_desktopKt.access$PlayerScreen$lambda$1(this.$playbackState$delegate).isPlaying() && !this.$isEnded) {
                                ScreenWakeLock.INSTANCE.acquire();
                            } else {
                                ScreenWakeLock.INSTANCE.release();
                            }
                            return Unit.INSTANCE;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    v39 /* !! */  = var137_74 /* !! */ ;
                    v40 = var138_73;
                    value$iv = var139_72;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v41 = value$iv;
                } else {
                    v41 = it$iv;
                }
                isEnded = (Function2)v41;
                EffectsKt.LaunchedEffect((Object)v39 /* !! */ , (Object)v40, (Function2)isEnded, (Composer)$composer, (int)0);
                $this$cache$iv = $composer;
                it$iv /* !! */  = $this$cache$iv.rememberedValue();
                if (it$iv /* !! */  == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.TRUE, null, (int)2, null);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v42 /* !! */  = value$iv;
                } else {
                    v42 /* !! */  = it$iv /* !! */ ;
                }
                controlsVisible$delegate = $this$cache$iv = (MutableState)v42 /* !! */ ;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default((Object)0, null, (int)2, null);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v43 = value$iv;
                } else {
                    v43 = it$iv;
                }
                controlsInteractionVersion$delegate = value$iv = (MutableState)v43;
                controlsObscured = PlayerScreen_desktopKt.PlayerScreen$lambda$33((MutableState<Function0<Unit>>)dismissControlMenu$delegate) != null || PlayerScreen_desktopKt.PlayerScreen$lambda$17((MutableState<DesktopPlayerDialog>)playerDialog$delegate) != null;
                v44 /* !! */  = PlayerScreen_desktopKt.PlayerScreen$lambda$45((MutableState<Boolean>)controlsVisible$delegate);
                v45 = PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)playbackState$delegate).isPlaying();
                v46 = PlayerScreen_desktopKt.PlayerScreen$lambda$48((MutableState<Integer>)controlsInteractionVersion$delegate);
                v47 = controlsObscured;
                it$iv = $composer;
                invalid$iv = $composer.changed((Object)playbackState$delegate) | $composer.changed(controlsObscured);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var140_71 = v47;
                    var139_72 = v46;
                    var138_73 = v45;
                    var137_74 /* !! */  = v44 /* !! */ ;
                    var141_70 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(controlsObscured, (MutableState<Boolean>)controlsVisible$delegate, (State<PlaybackState>)playbackState$delegate, null){
                        private int label;
                        private /* synthetic */ boolean $controlsObscured;
                        private /* synthetic */ MutableState<Boolean> $controlsVisible$delegate;
                        private /* synthetic */ State<PlaybackState> $playbackState$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$controlsObscured = var1_1;
                            this.$controlsVisible$delegate = var2_2;
                            this.$playbackState$delegate = var3_3;
                            super(2, $completion);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        public final Object invokeSuspend(Object $result) {
                            var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    if (!PlayerScreen_desktopKt.access$PlayerScreen$lambda$45(this.$controlsVisible$delegate) || !PlayerScreen_desktopKt.access$PlayerScreen$lambda$1(this.$playbackState$delegate).isPlaying() || this.$controlsObscured) ** GOTO lbl13
                                    this.label = 1;
                                    if (DelayKt.delay((long)4000L, (Continuation)((Continuation)this)) == var2_2) {
                                        return var2_2;
                                    }
                                    ** GOTO lbl12
                                }
                                case 1: {
                                    ResultKt.throwOnFailure((Object)var1_1);
lbl12:
                                    // 2 sources

                                    PlayerScreen_desktopKt.access$PlayerScreen$lambda$46(this.$controlsVisible$delegate, false);
lbl13:
                                    // 2 sources

                                    return Unit.INSTANCE;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    v44 /* !! */  = var137_74 /* !! */ ;
                    v45 = var138_73;
                    v46 = var139_72;
                    v47 = var140_71;
                    value$iv = var141_70;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v48 = value$iv;
                } else {
                    v48 = it$iv;
                }
                $this$cache$iv = (Function2)v48;
                EffectsKt.LaunchedEffect((Object)v44 /* !! */ , (Object)v45, (Object)v46, (Object)v47, (Function2)$this$cache$iv, (Composer)$composer, (int)0);
                $this$cache$iv /* !! */  = $composer;
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv);
                    v49 = value$iv;
                } else {
                    v49 = it$iv;
                }
                hasPlaybackStarted$delegate = $this$cache$iv = (MutableState)v49;
                v50 /* !! */  = PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)playbackState$delegate).isPlaying();
                v51 = PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)playbackState$delegate).isBuffering();
                v52 = PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)playbackState$delegate).getDurationMs();
                $this$cache$iv /* !! */  = $composer;
                invalid$iv = $composer.changed((Object)playbackState$delegate);
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var139_72 = v52;
                    var138_73 = v51;
                    var137_74 /* !! */  = v50 /* !! */ ;
                    var140_71 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((State<PlaybackState>)playbackState$delegate, (MutableState<Boolean>)hasPlaybackStarted$delegate, null){
                        private int label;
                        private /* synthetic */ State<PlaybackState> $playbackState$delegate;
                        private /* synthetic */ MutableState<Boolean> $hasPlaybackStarted$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$playbackState$delegate = var1_1;
                            this.$hasPlaybackStarted$delegate = var2_2;
                            super(2, (Continuation)var3_3);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void var1_1;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)var1_1);
                            if (PlayerScreen_desktopKt.access$PlayerScreen$lambda$1(this.$playbackState$delegate).isPlaying() && !PlayerScreen_desktopKt.access$PlayerScreen$lambda$1(this.$playbackState$delegate).isBuffering() && PlayerScreen_desktopKt.access$PlayerScreen$lambda$1(this.$playbackState$delegate).getDurationMs() > 0L) {
                                PlayerScreen_desktopKt.access$PlayerScreen$lambda$53(this.$hasPlaybackStarted$delegate, true);
                            }
                            return Unit.INSTANCE;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    v50 /* !! */  = var137_74 /* !! */ ;
                    v51 = var138_73;
                    v52 = var139_72;
                    value$iv = var140_71;
                    $this$cache$iv /* !! */ .updateRememberedValue(value$iv);
                    v53 = value$iv;
                } else {
                    v53 = it$iv;
                }
                $this$cache$iv = (Function2)v53;
                EffectsKt.LaunchedEffect((Object)v50 /* !! */ , (Object)v51, (Object)v52, (Function2)$this$cache$iv, (Composer)$composer, (int)0);
                v54 /* !! */  = PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).isLoading();
                v55 = PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).getStreamUrl();
                $this$cache$iv /* !! */  = $composer;
                invalid$iv = $composer.changed((Object)uiState$delegate);
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var138_73 = v55;
                    var137_74 /* !! */  = v54 /* !! */ ;
                    var139_72 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((State<PlayerUiState>)uiState$delegate, (MutableState<Boolean>)hasPlaybackStarted$delegate, null){
                        private int label;
                        private /* synthetic */ State<PlayerUiState> $uiState$delegate;
                        private /* synthetic */ MutableState<Boolean> $hasPlaybackStarted$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$uiState$delegate = var1_1;
                            this.$hasPlaybackStarted$delegate = var2_2;
                            super(2, (Continuation)var3_3);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void var1_1;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)var1_1);
                            if (PlayerScreen_desktopKt.access$PlayerScreen$lambda$0(this.$uiState$delegate).isLoading() && PlayerScreen_desktopKt.access$PlayerScreen$lambda$0(this.$uiState$delegate).getStreamUrl() == null) {
                                PlayerScreen_desktopKt.access$PlayerScreen$lambda$53(this.$hasPlaybackStarted$delegate, false);
                            }
                            return Unit.INSTANCE;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    v54 /* !! */  = var137_74 /* !! */ ;
                    v55 = var138_73;
                    value$iv = var139_72;
                    $this$cache$iv /* !! */ .updateRememberedValue(value$iv);
                    v56 = value$iv;
                } else {
                    v56 = it$iv;
                }
                $this$cache$iv = (Function2)v56;
                EffectsKt.LaunchedEffect((Object)v54 /* !! */ , (Object)v55, (Function2)$this$cache$iv, (Composer)$composer, (int)0);
                if (castUi.isCasting()) ** GOTO lbl-1000
                if (PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).isLoading() && PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).getStreamUrl() == null || PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).getStreamUrl() != null && !PlayerScreen_desktopKt.PlayerScreen$lambda$52((MutableState<Boolean>)hasPlaybackStarted$delegate)) ** GOTO lbl-1000
                $this$cache$iv /* !! */  = PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).getError();
                v57 = $this$cache$iv /* !! */  != null ? $this$cache$iv /* !! */ .getShouldShowDialog() : false;
                if (v57 && !PlayerScreen_desktopKt.PlayerScreen$lambda$52((MutableState<Boolean>)hasPlaybackStarted$delegate)) lbl-1000:
                // 2 sources

                {
                    v58 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v58 = false;
                }
                showLoading = v58;
                invalid$iv = PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).getError();
                if (invalid$iv != null) {
                    it$iv = invalid$iv;
                    it$iv = invalid$iv;
                    v59 = invalid$iv.getShouldShowDialog() ? it$iv : null;
                } else {
                    v59 = null;
                }
                blockingPlaybackError = v59;
                it$iv = PlayerScreen_desktopKt.PlayerScreen$lambda$17((MutableState<DesktopPlayerDialog>)playerDialog$delegate);
                visibleDialog = blockingPlaybackError != null == false ? it$iv : null;
                v60 /* !! */  = blockingPlaybackError != null;
                it$iv = $composer;
                invalid$iv = $composer.changedInstance(blockingPlaybackError);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var137_74 /* !! */  = v60 /* !! */ ;
                    var138_73 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((PlayerError)blockingPlaybackError, (MutableState<Function0<Unit>>)dismissControlMenu$delegate, (MutableState<DesktopPlayerDialog>)playerDialog$delegate, null){
                        private int label;
                        private /* synthetic */ PlayerError $blockingPlaybackError;
                        private /* synthetic */ MutableState<Function0<Unit>> $dismissControlMenu$delegate;
                        private /* synthetic */ MutableState<DesktopPlayerDialog> $playerDialog$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$blockingPlaybackError = var1_1;
                            this.$dismissControlMenu$delegate = var2_2;
                            this.$playerDialog$delegate = var3_3;
                            super(2, $completion);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void var1_1;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)var1_1);
                            if (this.$blockingPlaybackError != null) {
                                Function0 function0 = PlayerScreen_desktopKt.access$PlayerScreen$lambda$33(this.$dismissControlMenu$delegate);
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                PlayerScreen_desktopKt.access$PlayerScreen$lambda$18(this.$playerDialog$delegate, null);
                            }
                            return Unit.INSTANCE;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    v60 /* !! */  = var137_74 /* !! */ ;
                    value$iv = var138_73;
                    $this$cache$iv.updateRememberedValue(value$iv);
                    v61 = value$iv;
                } else {
                    v61 = it$iv;
                }
                it$iv = (Function2)v61;
                EffectsKt.LaunchedEffect((Object)v60 /* !! */ , (Function2)it$iv, (Composer)$composer, (int)0);
                linuxErrorSurface = PlayerScreen_desktopKt.linuxBlockingErrorSurface(PlayerScreen_desktopKt.PlayerScreen$lambda$52((MutableState<Boolean>)hasPlaybackStarted$delegate), blockingPlaybackError != null);
                invalid$iv = blockingPlaybackError;
                blockingPrePlaybackError = linuxErrorSurface == LinuxBlockingErrorSurface.PRE_PLAYBACK_WINDOW != false ? invalid$iv : null;
                linuxPrePlaybackContent = PlayerScreen_desktopKt.linuxPrePlaybackOverlayContent(showLoading, PlayerScreen_desktopKt.PlayerScreen$lambda$52((MutableState<Boolean>)hasPlaybackStarted$delegate), blockingPrePlaybackError != null);
                isTransitioning = PlayerScreen_desktopKt.PlayerScreen$lambda$23((MutableState<PlayerScreen.PendingNav>)pendingNavigation$delegate /* !! */ ) != null || PlayerScreen_desktopKt.PlayerScreen$lambda$26((MutableState<Boolean>)isBackNavigationPending$delegate) != false;
                pendingNavigation$delegate /* !! */  = PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).getStreamUrl();
                isBackNavigationPending$delegate = castUi.isCasting();
                var47_95 = $composer;
                invalid$iv = (($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changed((Object)viewModel) != false) | $composer.changed((Object)pendingNavigation$delegate /* !! */ ) | $composer.changed(isBackNavigationPending$delegate);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v62 = value$iv;
                } else {
                    v62 = it$iv;
                }
                it$iv = (MutableState)v62;
                seekFeedback$delegate = it$iv;
                v63 /* !! */  = PlayerScreen_desktopKt.PlayerScreen$lambda$61((MutableState<DesktopSeekFeedback>)it$iv);
                isBackNavigationPending$delegate = $composer;
                invalid$iv = $composer.changed((Object)seekFeedback$delegate);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var137_74 /* !! */  = v63 /* !! */ ;
                    var138_73 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((MutableState<DesktopSeekFeedback>)seekFeedback$delegate, null){
                        private int label;
                        private /* synthetic */ MutableState<DesktopSeekFeedback> $seekFeedback$delegate;
                        {
                            void var2_2;
                            void var1_1;
                            this.$seekFeedback$delegate = var1_1;
                            super(2, (Continuation)var2_2);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        public final Object invokeSuspend(Object $result) {
                            var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    if (PlayerScreen_desktopKt.access$PlayerScreen$lambda$61(this.$seekFeedback$delegate) == null) ** GOTO lbl13
                                    this.label = 1;
                                    if (DelayKt.delay((long)750L, (Continuation)((Continuation)this)) == var2_2) {
                                        return var2_2;
                                    }
                                    ** GOTO lbl12
                                }
                                case 1: {
                                    ResultKt.throwOnFailure((Object)var1_1);
lbl12:
                                    // 2 sources

                                    PlayerScreen_desktopKt.access$PlayerScreen$lambda$62(this.$seekFeedback$delegate, null);
lbl13:
                                    // 2 sources

                                    return Unit.INSTANCE;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    v63 /* !! */  = var137_74 /* !! */ ;
                    value$iv = var138_73;
                    $this$cache$iv.updateRememberedValue(value$iv);
                    v64 = value$iv;
                } else {
                    v64 = it$iv;
                }
                pendingNavigation$delegate /* !! */  = (Function2)v64;
                EffectsKt.LaunchedEffect((Object)v63 /* !! */ , (Function2)pendingNavigation$delegate /* !! */ , (Composer)$composer, (int)DesktopSeekFeedback.$stable);
                canShowFeedback = showLoading == false && isTransitioning == false && blockingPlaybackError == null && visibleDialog == null && PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).getCountdownSeconds() == null && castUi.isCasting() == false;
                buffering = canShowFeedback != false && PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)playbackState$delegate).isBuffering() != false;
                $this$cache$iv = PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).getStreamUrl();
                var49_103 = $composer;
                invalid$iv = (($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changed((Object)viewModel) != false) | $composer.changed((Object)$this$cache$iv);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    value$iv /* !! */  = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                    $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
                    v65 = value$iv /* !! */ ;
                } else {
                    v65 = it$iv;
                }
                it$iv = (MutableState)v65;
                delayedBuffering$delegate = it$iv;
                v66 = viewModel;
                v67 = PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).getStreamUrl();
                v68 = buffering;
                it$iv = $composer;
                invalid$iv = $composer.changed(buffering) | $composer.changed((Object)delayedBuffering$delegate);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var139_72 = v68;
                    var138_73 = v67;
                    var137_74 /* !! */  = v66;
                    var140_71 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(buffering, (MutableState<Boolean>)delayedBuffering$delegate, null){
                        private int label;
                        private /* synthetic */ boolean $buffering;
                        private /* synthetic */ MutableState<Boolean> $delayedBuffering$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$buffering = var1_1;
                            this.$delayedBuffering$delegate = var2_2;
                            super(2, (Continuation)var3_3);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        public final Object invokeSuspend(Object $result) {
                            var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    if (this.$buffering) {
                                        this.label = 1;
                                        if (DelayKt.delay((long)250L, (Continuation)((Continuation)this)) == var2_2) {
                                            return var2_2;
                                        }
                                    }
                                    ** GOTO lbl12
                                }
                                case 1: {
                                    ResultKt.throwOnFailure((Object)var1_1);
lbl12:
                                    // 2 sources

                                    PlayerScreen_desktopKt.access$PlayerScreen$lambda$66(this.$delayedBuffering$delegate, this.$buffering);
                                    return Unit.INSTANCE;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    v66 = var137_74 /* !! */ ;
                    v67 = var138_73;
                    v68 = var139_72;
                    value$iv /* !! */  = var140_71;
                    $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
                    v69 = value$iv /* !! */ ;
                } else {
                    v69 = it$iv;
                }
                $this$cache$iv = (Function2)v69;
                EffectsKt.LaunchedEffect((Object)v66, (Object)v67, (Object)v68, (Function2)$this$cache$iv, (Composer)$composer, (int)(PlayerViewModel.$stable | 14 & $dirty));
                bufferingVisible = buffering != false && PlayerScreen_desktopKt.PlayerScreen$lambda$65((MutableState<Boolean>)delayedBuffering$delegate) != false;
                invalid$iv = PlayerScreen_desktopKt.PlayerScreen$lambda$61((MutableState<DesktopSeekFeedback>)seekFeedback$delegate);
                visibleSeekFeedback = (canShowFeedback != false && PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).isControlsLocked() == false) != false ? invalid$iv : null;
                it$iv = $composer;
                invalid$iv = $composer.changed((Object)seekFeedback$delegate) | (($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    value$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, PlayerScreen$lambda$69$0(com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel androidx.compose.runtime.MutableState long ), (Ljava/lang/Long;)Lkotlin/Unit;)((PlayerViewModel)viewModel, (MutableState)seekFeedback$delegate);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v70 = value$iv;
                } else {
                    v70 = it$iv;
                }
                delayedBuffering$delegate = (Function1)v70;
                seekTo$delegate = SnapshotStateKt.rememberUpdatedState((Object)delayedBuffering$delegate, (Composer)$composer, (int)0);
                invalid$iv = $composer;
                invalid$iv = $composer.changedInstance((Object)platformPlayer) | $composer.changed((Object)seekTo$delegate) | (($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false) | $composer.changed((Object)seekFeedback$delegate);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    value$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, PlayerScreen$lambda$71$0(com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel androidx.compose.runtime.State androidx.compose.runtime.MutableState long ), (Ljava/lang/Long;)Lkotlin/Unit;)((PlatformPlayer)platformPlayer, (PlayerViewModel)viewModel, (State)seekTo$delegate, (MutableState)seekFeedback$delegate);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v71 = value$iv;
                } else {
                    v71 = it$iv;
                }
                $this$cache$iv = (Function1)v71;
                seekBy$delegate = SnapshotStateKt.rememberUpdatedState((Object)$this$cache$iv, (Composer)$composer, (int)0);
                invalid$iv = $composer;
                invalid$iv = $composer.changed(showLoading) | $composer.changed(isTransitioning) | $composer.changedInstance(blockingPlaybackError) | $composer.changed((Object)castUi) | $composer.changed((Object)uiState$delegate) | (($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    value$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, PlayerScreen$lambda$73$0(boolean boolean com.darkdeveloper.kawaiianimes.ui.player.error.PlayerError com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopCastUi com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel androidx.compose.runtime.MutableState androidx.compose.runtime.MutableState androidx.compose.runtime.State com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerDialog ), (Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog;)Ljava/lang/Boolean;)((boolean)showLoading, (boolean)isTransitioning, (PlayerError)blockingPlaybackError, (DesktopCastUi)castUi, (PlayerViewModel)viewModel, (MutableState)dismissControlMenu$delegate, (MutableState)playerDialog$delegate, (State)uiState$delegate);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v72 = value$iv;
                } else {
                    v72 = it$iv;
                }
                $this$cache$iv = (Function1)v72;
                togglePlayerDialog$delegate = SnapshotStateKt.rememberUpdatedState((Object)$this$cache$iv, (Composer)$composer, (int)0);
                invalid$iv = $composer;
                invalid$iv = $composer.changed(isMac) | $composer.changedInstance((Object)windowState) | $composer.changed(isWindows) | $composer.changed(isLinux) | $composer.changedInstance((Object)playerWindow) | $composer.changedInstance((Object)platformPlayer);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    value$iv = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, PlayerScreen$lambda$75$0(boolean androidx.compose.ui.window.WindowState boolean boolean java.awt.Window com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer androidx.compose.runtime.MutableState ), ()Lkotlin/Unit;)((boolean)isMac, (WindowState)windowState, (boolean)isWindows, (boolean)isLinux, (Window)playerWindow, (PlatformPlayer)platformPlayer, (MutableState)isBorderlessFullscreen$delegate);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v73 = value$iv;
                } else {
                    v73 = it$iv;
                }
                onToggleFullscreen = $this$cache$iv = (Function0)v73;
                invalid$iv = $composer;
                invalid$iv = ($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false;
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    value$iv /* !! */  = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, PlayerScreen$lambda$76$0(com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel java.lang.String ), (Ljava/lang/String;)Lkotlin/Unit;)((PlayerViewModel)viewModel);
                    $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
                    v74 = value$iv /* !! */ ;
                } else {
                    v74 = it$iv;
                }
                onAnime4KSelected = $this$cache$iv = (Function1)v74;
                v75 = viewModel;
                $this$cache$iv = $composer;
                invalid$iv = ($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false;
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var137_74 /* !! */  = v75;
                    var138_73 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(viewModel, retainedAnime4KQuality, null){
                        private int label;
                        private /* synthetic */ PlayerViewModel $viewModel;
                        private /* synthetic */ String $retainedAnime4KQuality;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$viewModel = var1_1;
                            this.$retainedAnime4KQuality = var2_2;
                            super(2, (Continuation)var3_3);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void var1_1;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)var1_1);
                            this.$viewModel.setAnime4KQuality(this.$retainedAnime4KQuality);
                            return Unit.INSTANCE;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    v75 = var137_74 /* !! */ ;
                    value$iv /* !! */  = var138_73;
                    $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
                    v76 = value$iv /* !! */ ;
                } else {
                    v76 = it$iv;
                }
                $this$cache$iv = (Function2)v76;
                EffectsKt.LaunchedEffect((Object)v75, (Function2)$this$cache$iv, (Composer)$composer, (int)(PlayerViewModel.$stable | 14 & $dirty));
                v77 /* !! */  = PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).getStreamUrl();
                v78 = PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)playbackState$delegate).getDurationMs();
                $this$cache$iv = $composer;
                invalid$iv = $composer.changed((Object)uiState$delegate) | $composer.changed((Object)playbackState$delegate) | (($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var138_73 = v78;
                    var137_74 /* !! */  = v77 /* !! */ ;
                    var139_72 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(viewModel, (State<PlayerUiState>)uiState$delegate, (State<PlaybackState>)playbackState$delegate, null){
                        private int label;
                        private /* synthetic */ PlayerViewModel $viewModel;
                        private /* synthetic */ State<PlayerUiState> $uiState$delegate;
                        private /* synthetic */ State<PlaybackState> $playbackState$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$viewModel = var1_1;
                            this.$uiState$delegate = var2_2;
                            this.$playbackState$delegate = var3_3;
                            super(2, $completion);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)$result);
                            if (PlayerScreen_desktopKt.access$PlayerScreen$lambda$0(this.$uiState$delegate).getStreamUrl() != null && PlayerScreen_desktopKt.access$PlayerScreen$lambda$1(this.$playbackState$delegate).getDurationMs() > 0L) {
                                String quality = DesktopPlayerSessionPreferences.INSTANCE.getAnime4KQuality();
                                if (!Intrinsics.areEqual((Object)quality, (Object)"OFF")) {
                                    void var1_1;
                                    this.$viewModel.setAnime4KQuality((String)var1_1);
                                }
                            }
                            return Unit.INSTANCE;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    v77 /* !! */  = var137_74 /* !! */ ;
                    v78 = var138_73;
                    value$iv /* !! */  = var139_72;
                    $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
                    v79 = value$iv /* !! */ ;
                } else {
                    v79 = it$iv;
                }
                $this$cache$iv = (Function2)v79;
                EffectsKt.LaunchedEffect((Object)v77 /* !! */ , (Object)v78, (Function2)$this$cache$iv, (Composer)$composer, (int)0);
                invalid$iv = $composer;
                invalid$iv = $composer.changedInstance(blockingPlaybackError) | $composer.changed((Object)castUi) | $composer.changed(showLoading) | $composer.changed(isTransitioning) | $composer.changed((Object)uiState$delegate) | $composer.changed(isFullscreen) | $composer.changed((Object)onToggleFullscreen) | (($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false) | $composer.changed((Object)safeNavigateBack) | $composer.changed((Object)togglePlayerDialog$delegate) | $composer.changed((Object)playbackState$delegate) | $composer.changed((Object)seekBy$delegate) | $composer.changedInstance((Object)platformPlayer);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    value$iv /* !! */  = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, PlayerScreen$lambda$79$0(com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopCastUi boolean boolean boolean kotlin.jvm.functions.Function0 kotlin.jvm.functions.Function1 androidx.compose.runtime.MutableState androidx.compose.runtime.MutableState com.darkdeveloper.kawaiianimes.ui.player.error.PlayerError androidx.compose.runtime.State com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel kotlin.jvm.functions.Function0 androidx.compose.runtime.State com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer androidx.compose.runtime.State androidx.compose.runtime.State androidx.compose.runtime.MutableState androidx.compose.runtime.MutableState java.awt.event.KeyEvent ), (Ljava/awt/event/KeyEvent;)Ljava/lang/Boolean;)((DesktopCastUi)castUi, (boolean)showLoading, (boolean)isTransitioning, (boolean)isFullscreen, (Function0)onToggleFullscreen, (Function1)dismissPlayerDialog, (MutableState)dismissControlMenu$delegate, (MutableState)playerDialog$delegate, (PlayerError)blockingPlaybackError, (State)uiState$delegate, (PlayerViewModel)viewModel, (Function0)safeNavigateBack, (State)togglePlayerDialog$delegate, (PlatformPlayer)platformPlayer, (State)playbackState$delegate, (State)seekBy$delegate, (MutableState)controlsVisible$delegate, (MutableState)controlsInteractionVersion$delegate);
                    $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
                    v80 = value$iv /* !! */ ;
                } else {
                    v80 = it$iv;
                }
                $this$cache$iv = (Function1)v80;
                currentShortcutHandler = SnapshotStateKt.rememberUpdatedState((Object)$this$cache$iv, (Composer)$composer, (int)0);
                v81 /* !! */  = playerWindow;
                $this$cache$iv = $composer;
                invalid$iv = $composer.changedInstance((Object)playerWindow) | $composer.changed((Object)currentShortcutHandler);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var137_74 /* !! */  = v81 /* !! */ ;
                    var138_73 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, PlayerScreen$lambda$80$0(java.awt.Window androidx.compose.runtime.State androidx.compose.runtime.DisposableEffectScope ), (Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;)((Window)playerWindow, (State)currentShortcutHandler);
                    v81 /* !! */  = var137_74 /* !! */ ;
                    value$iv /* !! */  = var138_73;
                    $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
                    v82 = value$iv /* !! */ ;
                } else {
                    v82 = it$iv;
                }
                $this$cache$iv = (Function1)v82;
                EffectsKt.DisposableEffect((Object)v81 /* !! */ , (Function1)$this$cache$iv, (Composer)$composer, (int)0);
                $this$cache$iv = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)Color.Companion.getBlack-0d7_KjU(), null, (int)2, null);
                $composer$iv = $composer;
                contentAlignment$iv = Alignment.Companion.getTopStart();
                measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
                value$iv /* !! */  = modifier$iv;
                var74_131 = measurePolicy$iv;
                $composer$iv$iv = $composer$iv;
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                var81_138 = ComposeUiNode.Companion.getConstructor();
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                var87_143 = $composer$iv = $composer$iv$iv$iv;
                (BoxScope)BoxScopeInstance.INSTANCE;
                if (!isTransitioning) {
                    $composer.startReplaceGroup(-1556886329);
                    var88_144 /* !! */  = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                    var89_145 = $composer;
                    invalid$iv = $composer.changed(isLinux) | $composer.changedInstance((Object)platformPlayer);
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        value$iv = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, PlayerScreen$lambda$81$0$0(boolean com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer ), ()Ljava/awt/Component;)((boolean)isLinux, (PlatformPlayer)platformPlayer);
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        v83 = value$iv;
                    } else {
                        v83 = it$iv;
                    }
                    var96_150 = (Function0)v83;
                    SwingPanel_desktopKt.SwingPanel((Function0)var96_150, (Modifier)var88_144 /* !! */ , null, (Composer)$composer, (int)48, (int)4);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1556284433);
                    $composer.endReplaceGroup();
                }
                if (isMac) {
                    $composer.startReplaceGroup(-1556006053);
                    var88_144 /* !! */  = PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate);
                    var96_150 = PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)playbackState$delegate);
                    var89_145 = PlayerScreen_desktopKt.PlayerScreen$lambda$4((State<String>)effectiveAnime4KQuality$delegate);
                    it$iv = $composer;
                    invalid$iv = ($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        value$iv = (KFunction)new Function0<Unit>(viewModel){
                            {
                                void var1_1;
                            }

                            private void invoke() {
                                ((PlayerViewModel)((Object)((CallableReference)this).receiver)).playOrReplay();
                            }
                        };
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        v84 = value$iv;
                    } else {
                        v84 = it$iv;
                    }
                    var90_147 = var91_156 = (KFunction)v84;
                    invalid$iv = $composer;
                    invalid$iv = ($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        value$iv = (KFunction)new Function0<Unit>(viewModel){
                            {
                                void var1_1;
                            }

                            private void invoke() {
                                ((PlayerViewModel)((Object)((CallableReference)this).receiver)).pause();
                            }
                        };
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        v85 = value$iv;
                    } else {
                        v85 = it$iv;
                    }
                    var92_148 = (Function1<Long, Unit>)v85;
                    var91_156 = var92_148;
                    var92_148 = PlayerScreen_desktopKt.PlayerScreen$lambda$70((State<? extends Function1<? super Long, Unit>>)seekTo$delegate);
                    var93_152 = PlayerScreen_desktopKt.PlayerScreen$lambda$72((State<? extends Function1<? super Long, Unit>>)seekBy$delegate);
                    it$iv = $composer;
                    invalid$iv = ($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        value$iv = (KFunction)new Function0<Unit>(viewModel){
                            {
                                void var1_1;
                            }

                            private void invoke() {
                                ((PlayerViewModel)((Object)((CallableReference)this).receiver)).toggleControlsLock();
                            }
                        };
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        v86 = value$iv;
                    } else {
                        v86 = it$iv;
                    }
                    var94_158 = var95_149 = (KFunction)v86;
                    invalid$iv = $composer;
                    invalid$iv = ($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        value$iv = (KFunction)new Function1<Float, Unit>(viewModel){
                            {
                                void var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private void invoke(float p0) {
                                void var1_1;
                                ((PlayerViewModel)((Object)((CallableReference)this).receiver)).setPlaybackSpeed((float)var1_1);
                            }
                        };
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        v87 = value$iv;
                    } else {
                        v87 = it$iv;
                    }
                    var95_149 = var97_159 = (KFunction)v87;
                    invalid$iv = $composer;
                    invalid$iv = ($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        value$iv = (KFunction)new Function0<Unit>(viewModel){
                            {
                                void var1_1;
                            }

                            private void invoke() {
                                ((PlayerViewModel)((Object)((CallableReference)this).receiver)).retryAll();
                            }
                        };
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        v88 = value$iv;
                    } else {
                        v88 = it$iv;
                    }
                    var97_159 = var98_164 = (KFunction)v88;
                    invalid$iv = $composer;
                    invalid$iv = ($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        value$iv = (KFunction)new Function0<Unit>(viewModel){
                            {
                                void var1_1;
                            }

                            private void invoke() {
                                ((PlayerViewModel)((Object)((CallableReference)this).receiver)).dismissError();
                            }
                        };
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        v89 = value$iv;
                    } else {
                        v89 = it$iv;
                    }
                    var98_164 = var99_155 = (KFunction)v89;
                    invalid$iv = $composer;
                    invalid$iv = ($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        value$iv = (KFunction)new Function0<Unit>(viewModel){
                            {
                                void var1_1;
                            }

                            private void invoke() {
                                ((PlayerViewModel)((Object)((CallableReference)this).receiver)).cancelCountdown();
                            }
                        };
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        v90 = value$iv;
                    } else {
                        v90 = it$iv;
                    }
                    var99_155 = var100_162 = (KFunction)v90;
                    invalid$iv = $composer;
                    invalid$iv = ($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        value$iv = (KFunction)new Function1<ResolvedServer, Unit>(viewModel){
                            {
                                void var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private void invoke(ResolvedServer p0) {
                                void var1_1;
                                Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                                ((PlayerViewModel)((Object)((CallableReference)this).receiver)).switchToServer((ResolvedServer)var1_1);
                            }
                        };
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        v91 = value$iv;
                    } else {
                        v91 = it$iv;
                    }
                    var100_162 = var101_171 = (KFunction)v91;
                    invalid$iv = $composer;
                    invalid$iv = ($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        value$iv = (KFunction)new Function1<String, Unit>(viewModel){
                            {
                                void var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private void invoke(String p0) {
                                void var1_1;
                                Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                                ((PlayerViewModel)((Object)((CallableReference)this).receiver)).changeLanguage((String)var1_1);
                            }
                        };
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        v92 = value$iv;
                    } else {
                        v92 = it$iv;
                    }
                    var101_171 = var102_177 = (KFunction)v92;
                    invalid$iv = $composer;
                    invalid$iv = ($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        value$iv = (KFunction)new Function1<Integer, Unit>(viewModel){
                            {
                                void var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private void invoke(int p0) {
                                void var1_1;
                                ((PlayerViewModel)((Object)((CallableReference)this).receiver)).spendPointForTargetEpisode((int)var1_1);
                            }
                        };
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        v93 = value$iv;
                    } else {
                        v93 = it$iv;
                    }
                    var102_177 = var103_167 = (KFunction)v93;
                    var103_168 = PlayerScreen_desktopKt.PlayerScreen$lambda$45((MutableState<Boolean>)controlsVisible$delegate);
                    $i$f$cache = $composer;
                    invalid$iv = ($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        value$iv = (KFunction)new Function1<Integer, Unit>(viewModel){
                            {
                                void var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private void invoke(int p0) {
                                void var1_1;
                                ((PlayerViewModel)((Object)((CallableReference)this).receiver)).requestEpisodeChangeTarget((int)var1_1);
                            }
                        };
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        v94 = value$iv;
                    } else {
                        v94 = it$iv;
                    }
                    var104_174 = var105_180 = (KFunction)v94;
                    v95 = castUi;
                    v96 /* !! */  = var88_144 /* !! */ ;
                    v97 = var96_150;
                    v98 = var89_145;
                    v99 = (Function0)var90_147;
                    v100 = (Function0)var91_156;
                    v101 = var92_148;
                    v102 = (Function0)var94_158;
                    v103 = (Function1)var95_149;
                    v104 = onAnime4KSelected;
                    v105 = (Function0)var97_159;
                    v106 = (Function0)var98_164;
                    v107 = (Function0)var99_155;
                    v108 = (Function1)var100_162;
                    v109 = (Function1)var101_171;
                    v110 = (Function1)var102_177;
                    v111 = showLoading;
                    v112 = isTransitioning;
                    v113 = var103_168;
                    $this$cache$iv = $composer;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        var112_188 = v113;
                        var113_189 = v112;
                        var114_190 = v111;
                        var115_191 = v110;
                        var116_192 = v109;
                        var117_193 = v108;
                        var118_194 = v107;
                        var119_195 = v106;
                        var120_196 = v105;
                        var121_197 = v104;
                        var122_198 = v103;
                        var123_199 = v102;
                        var124_200 = v101;
                        var125_201 = v100;
                        var126_202 = v99;
                        var127_203 = v98;
                        var128_204 = v97;
                        var129_205 /* !! */  = v96 /* !! */ ;
                        var130_206 = v95;
                        var131_207 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, PlayerScreen$lambda$81$12$0(androidx.compose.runtime.MutableState ), ()Lkotlin/Unit;)((MutableState)controlsVisible$delegate);
                        v95 = var130_206;
                        v96 /* !! */  = var129_205 /* !! */ ;
                        v97 = var128_204;
                        v98 = var127_203;
                        v99 = var126_202;
                        v100 = var125_201;
                        v101 = var124_200;
                        v102 = var123_199;
                        v103 = var122_198;
                        v104 = var121_197;
                        v105 = var120_196;
                        v106 = var119_195;
                        v107 = var118_194;
                        v108 = var117_193;
                        v109 = var116_192;
                        v110 = var115_191;
                        v111 = var114_190;
                        v112 = var113_189;
                        v113 = var112_188;
                        value$iv = var131_207;
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        v114 = value$iv;
                    } else {
                        v114 = it$iv;
                    }
                    var105_180 = (Function0)v114;
                    v115 = var105_180;
                    v116 = isFullscreen;
                    v117 = onToggleFullscreen;
                    $this$cache$iv = $composer;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        var132_208 = v117;
                        var133_209 = v116;
                        var131_207 = v115;
                        var112_188 = v113;
                        var113_189 = v112;
                        var114_190 = v111;
                        var115_191 = v110;
                        var116_192 = v109;
                        var117_193 = v108;
                        var118_194 = v107;
                        var119_195 = v106;
                        var120_196 = v105;
                        var121_197 = v104;
                        var122_198 = v103;
                        var123_199 = v102;
                        var124_200 = v101;
                        var125_201 = v100;
                        var126_202 = v99;
                        var127_203 = v98;
                        var128_204 = v97;
                        var129_205 /* !! */  = v96 /* !! */ ;
                        var130_206 = v95;
                        var134_210 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, PlayerScreen$lambda$81$13$0(androidx.compose.runtime.MutableState kotlin.jvm.functions.Function0 ), (Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;)((MutableState)dismissControlMenu$delegate);
                        v95 = var130_206;
                        v96 /* !! */  = var129_205 /* !! */ ;
                        v97 = var128_204;
                        v98 = var127_203;
                        v99 = var126_202;
                        v100 = var125_201;
                        v101 = var124_200;
                        v102 = var123_199;
                        v103 = var122_198;
                        v104 = var121_197;
                        v105 = var120_196;
                        v106 = var119_195;
                        v107 = var118_194;
                        v108 = var117_193;
                        v109 = var116_192;
                        v110 = var115_191;
                        v111 = var114_190;
                        v112 = var113_189;
                        v113 = var112_188;
                        v115 = var131_207;
                        v116 = var133_209;
                        v117 = var132_208;
                        value$iv = var134_210;
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        v118 = value$iv;
                    } else {
                        v118 = it$iv;
                    }
                    var105_180 = (Function1)v118;
                    v119 = var105_180;
                    v120 = visibleDialog;
                    $this$cache$iv = $composer;
                    invalid$iv = $composer.changed((Object)togglePlayerDialog$delegate);
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        var135_211 = v120;
                        var134_210 = v119;
                        var132_208 = v117;
                        var133_209 = v116;
                        var131_207 = v115;
                        var112_188 = v113;
                        var113_189 = v112;
                        var114_190 = v111;
                        var115_191 = v110;
                        var116_192 = v109;
                        var117_193 = v108;
                        var118_194 = v107;
                        var119_195 = v106;
                        var120_196 = v105;
                        var121_197 = v104;
                        var122_198 = v103;
                        var123_199 = v102;
                        var124_200 = v101;
                        var125_201 = v100;
                        var126_202 = v99;
                        var127_203 = v98;
                        var128_204 = v97;
                        var129_205 /* !! */  = v96 /* !! */ ;
                        var130_206 = v95;
                        var136_212 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, PlayerScreen$lambda$81$14$0(androidx.compose.runtime.State com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerDialog ), (Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog;)Lkotlin/Unit;)((State)togglePlayerDialog$delegate);
                        v95 = var130_206;
                        v96 /* !! */  = var129_205 /* !! */ ;
                        v97 = var128_204;
                        v98 = var127_203;
                        v99 = var126_202;
                        v100 = var125_201;
                        v101 = var124_200;
                        v102 = var123_199;
                        v103 = var122_198;
                        v104 = var121_197;
                        v105 = var120_196;
                        v106 = var119_195;
                        v107 = var118_194;
                        v108 = var117_193;
                        v109 = var116_192;
                        v110 = var115_191;
                        v111 = var114_190;
                        v112 = var113_189;
                        v113 = var112_188;
                        v115 = var131_207;
                        v116 = var133_209;
                        v117 = var132_208;
                        v119 = var134_210;
                        v120 = var135_211;
                        value$iv = var136_212;
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        v121 = value$iv;
                    } else {
                        v121 = it$iv;
                    }
                    var105_180 = (Function1)v121;
                    PlayerScreen_desktopKt.PlayerOverlayContent(v95, (PlayerUiState)v96 /* !! */ , v97, v98, (Function0<Unit>)v99, (Function0<Unit>)v100, v101, (Function0<Unit>)v102, (Function1<? super Float, Unit>)v103, (Function1<? super String, Unit>)v104, (Function0<Unit>)v105, (Function0<Unit>)v106, (Function0<Unit>)v107, (Function1<? super ResolvedServer, Unit>)v108, (Function1<? super String, Unit>)v109, (Function1<? super Integer, Unit>)v110, v111, v112, v113, (Function0<Unit>)v115, v116, (Function0<Unit>)v117, (Function1<? super Function0<Unit>, Unit>)v119, (DesktopPlayerDialog)v120, (Function1<? super DesktopPlayerDialog, Unit>)var105_180, (Function1<? super DesktopPlayerDialog, Unit>)dismissPlayerDialog, snackbarHostState, (Function0<Unit>)safeNavigateBack, (Function1<? super Integer, Unit>)((Function1)var104_174), var93_152, bufferingVisible, visibleSeekFeedback, (Composer)$composer, PlayerUiState.$stable << 3, 0x30000000, 1769856, 0, 0, 0);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1554285553);
                    $composer.endReplaceGroup();
                }
                $composer$iv$iv$iv.endNode();
                if (isLinux) {
                    $composer.startReplaceGroup(-101482192);
                    v122 /* !! */  = platformPlayer.getVideoPanel();
                    v123 = PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).getSelectedLanguage();
                    v124 = blockingPrePlaybackError;
                    contentAlignment$iv = $composer;
                    invalid$iv = ($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        var139_72 = v124;
                        var138_73 = v123;
                        var137_74 /* !! */  = v122 /* !! */ ;
                        var140_71 = (KFunction)new Function0<Unit>(viewModel){
                            {
                                void var1_1;
                            }

                            private void invoke() {
                                ((PlayerViewModel)((Object)((CallableReference)this).receiver)).retryAll();
                            }
                        };
                        v122 /* !! */  = var137_74 /* !! */ ;
                        v123 = var138_73;
                        v124 = var139_72;
                        value$iv /* !! */  = var140_71;
                        $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
                        v125 = value$iv /* !! */ ;
                    } else {
                        v125 = it$iv;
                    }
                    modifier$iv = (KFunction)v125;
                    v126 /* !! */  = (Function0)modifier$iv;
                    $this$cache$iv = $composer;
                    invalid$iv = ($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        var140_71 = v126 /* !! */ ;
                        var139_72 = v124;
                        var138_73 = v123;
                        var137_74 /* !! */  = v122 /* !! */ ;
                        var141_70 = (KFunction)new Function0<Unit>(viewModel){
                            {
                                void var1_1;
                            }

                            private void invoke() {
                                ((PlayerViewModel)((Object)((CallableReference)this).receiver)).dismissError();
                            }
                        };
                        v122 /* !! */  = var137_74 /* !! */ ;
                        v123 = var138_73;
                        v124 = var139_72;
                        v126 /* !! */  = var140_71;
                        value$iv /* !! */  = var141_70;
                        $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
                        v127 = value$iv /* !! */ ;
                    } else {
                        v127 = it$iv;
                    }
                    modifier$iv = (KFunction)v127;
                    PlayerScreen_desktopKt.LinuxPrePlaybackWindow(v122 /* !! */ , (String)v123, (PlayerError)v124, (Function0<Unit>)v126 /* !! */ , (Function0<Unit>)((Function0)modifier$iv), (Function0<Unit>)safeNavigateBack, linuxPrePlaybackContent != null && isTransitioning == false, loadingWindowRef, $composer, PlayerError.$stable << 6);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-101027639);
                    $composer.endReplaceGroup();
                }
                if (isLinux && !showLoading && !isTransitioning) {
                    $composer.startReplaceGroup(-100892138);
                    keepLinuxOverlay = castUi.isCasting() != false || PlayerScreen_desktopKt.PlayerScreen$lambda$45((MutableState<Boolean>)controlsVisible$delegate) != false || visibleDialog != null || bufferingVisible != false || visibleSeekFeedback != null || linuxErrorSurface == LinuxBlockingErrorSurface.MPV_OVERLAY || PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).getCountdownSeconds() != null || PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).getNetworkBanner() != null || snackbarHostState.getCurrentSnackbarData() != null;
                    LinuxMpvComposeOverlayKt.LinuxMpvComposeOverlay(platformPlayer, keepLinuxOverlay, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1748523749, (boolean)true, (Object)(Function2)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, PlayerScreen$lambda$84(com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopCastUi kotlin.jvm.functions.Function1 boolean boolean kotlin.jvm.functions.Function0 com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerDialog androidx.compose.runtime.State kotlin.jvm.functions.Function1 androidx.compose.material3.SnackbarHostState kotlin.jvm.functions.Function0 boolean com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopSeekFeedback androidx.compose.runtime.State androidx.compose.runtime.State androidx.compose.runtime.State androidx.compose.runtime.State androidx.compose.runtime.State androidx.compose.runtime.MutableState androidx.compose.runtime.MutableState androidx.compose.runtime.MutableState androidx.compose.runtime.Composer int ), (Landroidx/compose/runtime/Composer;Ljava/lang/Integer;)Lkotlin/Unit;)((PlayerViewModel)viewModel, (DesktopCastUi)castUi, (Function1)onAnime4KSelected, (boolean)showLoading, (boolean)isFullscreen, (Function0)onToggleFullscreen, (DesktopPlayerDialog)visibleDialog, (State)togglePlayerDialog$delegate, (Function1)dismissPlayerDialog, (SnackbarHostState)snackbarHostState, (Function0)safeNavigateBack, (boolean)bufferingVisible, (DesktopSeekFeedback)visibleSeekFeedback, (State)uiState$delegate, (State)playbackState$delegate, (State)effectiveAnime4KQuality$delegate, (State)seekTo$delegate, (State)seekBy$delegate, (MutableState)controlsVisible$delegate, (MutableState)controlsInteractionVersion$delegate, (MutableState)dismissControlMenu$delegate), (Composer)$composer, (int)54)), $composer, 384 | PlatformPlayer.$stable);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-98382967);
                    $composer.endReplaceGroup();
                }
                if (useOverlayWindow && !isTransitioning) {
                    $composer.startReplaceGroup(-97400081);
                    composer$iv = $composer$iv = $composer;
                    $this$cache$iv$iv = $composer$iv;
                    it$iv$iv = $this$cache$iv$iv.rememberedValue();
                    if (it$iv$iv == Composer.Companion.getEmpty()) {
                        value$iv$iv = EffectsKt.createCompositionCoroutineScope((CoroutineContext)((CoroutineContext)EmptyCoroutineContext.INSTANCE), (Composer)composer$iv);
                        $this$cache$iv$iv.updateRememberedValue((Object)value$iv$iv);
                        v128 = value$iv$iv;
                    } else {
                        v128 = it$iv$iv;
                    }
                    var79_136 = (CoroutineScope)v128;
                    materialized$iv$iv = var79_136;
                    coroutineScope = var79_136;
                    $this$cache$iv = $composer;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        value$iv = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, PlayerScreen$lambda$85$0(androidx.compose.runtime.MutableState ), ()Lkotlin/Unit;)((MutableState)controlsVisible$delegate);
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        v129 = value$iv;
                    } else {
                        v129 = it$iv;
                    }
                    $composer$iv = (Function0)v129;
                    currentToggleControls$delegate = SnapshotStateKt.rememberUpdatedState((Object)$composer$iv, (Composer)$composer, (int)6);
                    latestPlaybackState$delegate = SnapshotStateKt.rememberUpdatedState((Object)PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)playbackState$delegate), (Composer)$composer, (int)PlaybackState.$stable);
                    $this$cache$iv = $composer;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        value$iv /* !! */  = SnapshotStateKt.mutableStateOf$default((Object)PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)playbackState$delegate), null, (int)2, null);
                        $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
                        v130 = value$iv /* !! */ ;
                    } else {
                        v130 = it$iv;
                    }
                    overlayPlaybackState$delegate = invalid$iv = (Function2)v130;
                    v131 = PlayerScreen_desktopKt.PlayerScreen$lambda$45((MutableState<Boolean>)controlsVisible$delegate);
                    $this$cache$iv = $composer;
                    invalid$iv = $composer.changed((Object)latestPlaybackState$delegate);
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        var137_74 /* !! */  = v131;
                        var138_73 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((State<PlaybackState>)latestPlaybackState$delegate, (MutableState<PlaybackState>)overlayPlaybackState$delegate, (MutableState<Boolean>)controlsVisible$delegate, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ State<PlaybackState> $latestPlaybackState$delegate;
                            private /* synthetic */ MutableState<PlaybackState> $overlayPlaybackState$delegate;
                            private /* synthetic */ MutableState<Boolean> $controlsVisible$delegate;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.$latestPlaybackState$delegate = var1_1;
                                this.$overlayPlaybackState$delegate = var2_2;
                                this.$controlsVisible$delegate = var3_3;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object invokeSuspend(Object $result) {
                                var2_2 = (CoroutineScope)this.L$0;
                                var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        PlayerScreen_desktopKt.access$PlayerScreen$lambda$90(this.$overlayPlaybackState$delegate, PlayerScreen_desktopKt.access$PlayerScreen$lambda$87(this.$latestPlaybackState$delegate));
lbl7:
                                        // 2 sources

                                        while (PlayerScreen_desktopKt.access$PlayerScreen$lambda$45(this.$controlsVisible$delegate) && CoroutineScopeKt.isActive((CoroutineScope)$this$LaunchedEffect)) {
                                            this.L$0 = $this$LaunchedEffect;
                                            this.label = 1;
                                            if (DelayKt.delay((long)250L, (Continuation)((Continuation)this)) == var3_3) {
                                                return var3_3;
                                            }
                                            ** GOTO lbl16
                                        }
                                        break;
                                    }
                                    case 1: {
                                        ResultKt.throwOnFailure((Object)var1_1);
lbl16:
                                        // 2 sources

                                        PlayerScreen_desktopKt.access$PlayerScreen$lambda$90(this.$overlayPlaybackState$delegate, PlayerScreen_desktopKt.access$PlayerScreen$lambda$87(this.$latestPlaybackState$delegate));
                                        ** GOTO lbl7
                                    }
                                }
                                return Unit.INSTANCE;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                PlayerScreen.21.1 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        };
                        v131 = var137_74 /* !! */ ;
                        value$iv /* !! */  = var138_73;
                        $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
                        v132 = value$iv /* !! */ ;
                    } else {
                        v132 = it$iv;
                    }
                    invalid$iv = (Function2)v132;
                    EffectsKt.LaunchedEffect((Object)v131, (Function2)invalid$iv, (Composer)$composer, (int)0);
                    v133 = new Object[5];
                    invalid$iv = v133;
                    v133[0] = PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)playbackState$delegate).isPlaying();
                    invalid$iv[1] = PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)playbackState$delegate).isBuffering();
                    invalid$iv[2] = PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)playbackState$delegate).isEnded();
                    invalid$iv[3] = PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)playbackState$delegate).getDurationMs();
                    invalid$iv[4] = PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)playbackState$delegate).getError();
                    v134 = invalid$iv;
                    $this$cache$iv = $composer;
                    invalid$iv = $composer.changed((Object)latestPlaybackState$delegate);
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        var137_74 /* !! */  = v134;
                        var138_73 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((State<PlaybackState>)latestPlaybackState$delegate, (MutableState<PlaybackState>)overlayPlaybackState$delegate, null){
                            private int label;
                            private /* synthetic */ State<PlaybackState> $latestPlaybackState$delegate;
                            private /* synthetic */ MutableState<PlaybackState> $overlayPlaybackState$delegate;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.$latestPlaybackState$delegate = var1_1;
                                this.$overlayPlaybackState$delegate = var2_2;
                                super(2, (Continuation)var3_3);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void var1_1;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)var1_1);
                                PlayerScreen_desktopKt.access$PlayerScreen$lambda$90(this.$overlayPlaybackState$delegate, PlayerScreen_desktopKt.access$PlayerScreen$lambda$87(this.$latestPlaybackState$delegate));
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var2_2;
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        };
                        v134 = var137_74 /* !! */ ;
                        value$iv /* !! */  = var138_73;
                        $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
                        v135 = value$iv /* !! */ ;
                    } else {
                        v135 = it$iv;
                    }
                    invalid$iv = (Function2)v135;
                    EffectsKt.LaunchedEffect((Object[])v134, (Function2)invalid$iv, (Composer)$composer, (int)0);
                    v136 = showLoading;
                    v137 = isTransitioning;
                    $this$cache$iv = $composer;
                    invalid$iv = $composer.changed(showLoading) | $composer.changed(isTransitioning) | $composer.changedInstance((Object)loadingWindowRef);
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        var138_73 = v137;
                        var137_74 /* !! */  = v136;
                        var139_72 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(showLoading, isTransitioning, (AtomicReference<JWindow>)loadingWindowRef, null){
                            private int label;
                            private /* synthetic */ boolean $showLoading;
                            private /* synthetic */ boolean $isTransitioning;
                            private /* synthetic */ AtomicReference<JWindow> $loadingWindowRef;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.$showLoading = var1_1;
                                this.$isTransitioning = var2_2;
                                this.$loadingWindowRef = var3_3;
                                super(2, $completion);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void var1_1;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)var1_1);
                                if (!this.$showLoading && !this.$isTransitioning) {
                                    SwingUtilities.invokeLater(() -> PlayerScreen.23.1.invokeSuspend$lambda$0(this.$loadingWindowRef));
                                }
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var2_2;
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }

                            private static final void invokeSuspend$lambda$0(AtomicReference $loadingWindowRef) {
                                JWindow jWindow = $loadingWindowRef.getAndSet(null);
                                if (jWindow != null) {
                                    Serializable serializable;
                                    Serializable lw = jWindow;
                                    jWindow.setVisible(false);
                                    Container container = ((JWindow)lw).getContentPane();
                                    if (container != null) {
                                        container.removeAll();
                                    }
                                    ((Window)serializable).dispose();
                                    return;
                                }
                            }
                        };
                        v136 = var137_74 /* !! */ ;
                        v137 = var138_73;
                        value$iv /* !! */  = var139_72;
                        $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
                        v138 = value$iv /* !! */ ;
                    } else {
                        v138 = it$iv;
                    }
                    invalid$iv = (Function2)v138;
                    EffectsKt.LaunchedEffect((Object)v136, (Object)v137, (Function2)invalid$iv, (Composer)$composer, (int)0);
                    currentUiState = SnapshotStateKt.rememberUpdatedState((Object)PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate), (Composer)$composer, (int)PlayerUiState.$stable);
                    currentPlaybackState = SnapshotStateKt.rememberUpdatedState((Object)PlayerScreen_desktopKt.PlayerScreen$lambda$89((MutableState<PlaybackState>)overlayPlaybackState$delegate), (Composer)$composer, (int)PlaybackState.$stable);
                    currentControlsVisible = SnapshotStateKt.rememberUpdatedState((Object)PlayerScreen_desktopKt.PlayerScreen$lambda$45((MutableState<Boolean>)controlsVisible$delegate), (Composer)$composer, (int)0);
                    currentIsFullscreen = SnapshotStateKt.rememberUpdatedState((Object)isFullscreen, (Composer)$composer, (int)0);
                    currentDialog = SnapshotStateKt.rememberUpdatedState((Object)visibleDialog, (Composer)$composer, (int)0);
                    currentHasPlaybackStarted = SnapshotStateKt.rememberUpdatedState((Object)PlayerScreen_desktopKt.PlayerScreen$lambda$52((MutableState<Boolean>)hasPlaybackStarted$delegate), (Composer)$composer, (int)0);
                    currentShowLoading = SnapshotStateKt.rememberUpdatedState((Object)showLoading, (Composer)$composer, (int)0);
                    currentBufferingVisible = SnapshotStateKt.rememberUpdatedState((Object)bufferingVisible, (Composer)$composer, (int)0);
                    currentSeekFeedback = SnapshotStateKt.rememberUpdatedState((Object)visibleSeekFeedback, (Composer)$composer, (int)DesktopSeekFeedback.$stable);
                    v139 = platformPlayer.getVideoPanel();
                    v140 = playerWindow;
                    materialized$iv$iv = $composer;
                    invalid$iv = $composer.changedInstance((Object)overlayClosingRef) | $composer.changedInstance((Object)playerWindow) | $composer.changed((Object)currentToggleControls$delegate) | $composer.changed((Object)currentCastUi$delegate) | $composer.changed((Object)currentUiState) | $composer.changed((Object)currentPlaybackState) | $composer.changed((Object)currentEffectiveAnime4KQuality$delegate) | (($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel) != false) | $composer.changed((Object)seekTo$delegate) | $composer.changed((Object)seekBy$delegate) | $composer.changed((Object)currentBufferingVisible) | $composer.changed((Object)currentSeekFeedback) | $composer.changed((Object)currentControlsVisible) | $composer.changed((Object)currentIsFullscreen) | $composer.changed((Object)currentDialog) | $composer.changed((Object)onAnime4KSelected) | $composer.changed((Object)onToggleFullscreen) | $composer.changed((Object)togglePlayerDialog$delegate) | $composer.changed((Object)safeNavigateBack) | $composer.changedInstance((Object)controlsWindowRef) | $composer.changed(isTransitioning) | $composer.changedInstance((Object)loadingWindowRef) | $composer.changedInstance((Object)platformPlayer) | $composer.changed(isWindows) | $composer.changed((Object)currentHasPlaybackStarted) | $composer.changed((Object)currentShowLoading) | $composer.changedInstance((Object)overlaySyncRef) | $composer.changedInstance((Object)coroutineScope) | $composer.changed((Object)disposeOverlayWindows);
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        var138_73 = v140;
                        var137_74 /* !! */  = v139;
                        var139_72 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, PlayerScreen$lambda$94$0(java.util.concurrent.atomic.AtomicBoolean java.awt.Window java.util.concurrent.atomic.AtomicReference java.util.concurrent.atomic.AtomicReference java.util.concurrent.atomic.AtomicReference kotlinx.coroutines.CoroutineScope com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer androidx.compose.runtime.State androidx.compose.runtime.State androidx.compose.runtime.State com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel androidx.compose.runtime.State androidx.compose.runtime.State androidx.compose.runtime.State androidx.compose.runtime.State androidx.compose.runtime.State kotlin.jvm.functions.Function1 kotlin.jvm.functions.Function0 androidx.compose.runtime.State kotlin.jvm.functions.Function1 androidx.compose.material3.SnackbarHostState kotlin.jvm.functions.Function0 androidx.compose.runtime.State androidx.compose.runtime.State androidx.compose.runtime.State androidx.compose.runtime.State androidx.compose.runtime.MutableState boolean boolean androidx.compose.runtime.State androidx.compose.runtime.State kotlin.jvm.functions.Function0 androidx.compose.runtime.DisposableEffectScope ), (Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;)((AtomicBoolean)overlayClosingRef, (Window)playerWindow, (AtomicReference)controlsWindowRef, (AtomicReference)loadingWindowRef, (AtomicReference)overlaySyncRef, (CoroutineScope)coroutineScope, (PlatformPlayer)platformPlayer, (State)currentToggleControls$delegate, (State)currentUiState, (State)currentPlaybackState, (PlayerViewModel)viewModel, (State)currentBufferingVisible, (State)currentSeekFeedback, (State)currentControlsVisible, (State)currentIsFullscreen, (State)currentDialog, (Function1)onAnime4KSelected, (Function0)onToggleFullscreen, (State)togglePlayerDialog$delegate, (Function1)dismissPlayerDialog, (SnackbarHostState)snackbarHostState, (Function0)safeNavigateBack, (State)currentCastUi$delegate, (State)currentEffectiveAnime4KQuality$delegate, (State)seekTo$delegate, (State)seekBy$delegate, (MutableState)dismissControlMenu$delegate, (boolean)isTransitioning, (boolean)isWindows, (State)currentHasPlaybackStarted, (State)currentShowLoading, (Function0)disposeOverlayWindows);
                        v139 = var137_74 /* !! */ ;
                        v140 = var138_73;
                        value$iv = var139_72;
                        $this$cache$iv.updateRememberedValue(value$iv);
                        v141 = value$iv;
                    } else {
                        v141 = it$iv;
                    }
                    var79_136 = (Function1)v141;
                    EffectsKt.DisposableEffect((Object)v139, (Object)v140, (Function1)var79_136, (Composer)$composer, (int)0);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-78339607);
                    $composer.endReplaceGroup();
                }
                v142 = new Object[10];
                var66_120 = v142;
                v142[0] = PlayerScreen_desktopKt.PlayerScreen$lambda$45((MutableState<Boolean>)controlsVisible$delegate);
                var66_120[1] = castUi.isCasting();
                var66_120[2] = isFullscreen;
                var66_120[3] = showLoading;
                var66_120[4] = visibleDialog;
                var66_120[5] = PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).getError();
                var66_120[6] = PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).getCountdownSeconds();
                var66_120[7] = PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)uiState$delegate).getNetworkBanner();
                var66_120[8] = bufferingVisible;
                var66_120[9] = visibleSeekFeedback;
                v143 = var66_120;
                currentToggleControls$delegate = $composer;
                invalid$iv = $composer.changedInstance((Object)overlaySyncRef);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var137_74 /* !! */  = v143;
                    var138_73 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((AtomicReference<Function0<Unit>>)overlaySyncRef, null){
                        private int label;
                        private /* synthetic */ AtomicReference<Function0<Unit>> $overlaySyncRef;
                        {
                            void var2_2;
                            void var1_1;
                            this.$overlaySyncRef = var1_1;
                            super(2, (Continuation)var2_2);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void var1_1;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)var1_1);
                            SwingUtilities.invokeLater(() -> PlayerScreen.25.1.invokeSuspend$lambda$0(this.$overlaySyncRef));
                            return Unit.INSTANCE;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }

                        private static final void invokeSuspend$lambda$0(AtomicReference $overlaySyncRef) {
                            Function0 function0 = (Function0)$overlaySyncRef.get();
                            if (function0 != null) {
                                function0.invoke();
                                return;
                            }
                        }
                    };
                    v143 = var137_74 /* !! */ ;
                    value$iv /* !! */  = var138_73;
                    $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
                    v144 = value$iv /* !! */ ;
                } else {
                    v144 = it$iv;
                }
                var66_120 = (Function2)v144;
                EffectsKt.LaunchedEffect((Object[])v143, (Function2)var66_120, (Composer)$composer, (int)0);
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block172;
            }
            $composer.skipToGroupEnd();
        }
        if ((var7_7 = $composer.endRestartGroup()) != null) {
            var7_7.updateScope((Function2)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, PlayerScreen$lambda$96(com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel com.darkdeveloper.kawaiianimes.ui.navigation.PlayerKey kotlin.jvm.functions.Function0 kotlin.jvm.functions.Function3 int androidx.compose.runtime.Composer int ), (Landroidx/compose/runtime/Composer;Ljava/lang/Integer;)Lkotlin/Unit;)((PlayerViewModel)var0, (PlayerKey)var1_1, (Function0)var2_2, (Function3)var3_3, (int)$changed));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-495278587, startOffset=60196, endOffset=64411)
    private static final void LinuxPrePlaybackWindow(Component videoPanel2, String selectedLanguage, PlayerError blockingError, Function0<Unit> onRetry, Function0<Unit> onDismissError, Function0<Unit> onNavigateBack, boolean visible, AtomicReference<JWindow> windowRef, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-495278587);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changedInstance((Object)videoPanel2) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)selectedLanguage) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= (($changed & 0x200) == 0 ? $composer.changed((Object)blockingError) : $composer.changedInstance((Object)blockingError)) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onRetry) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onDismissError) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onNavigateBack) ? 131072 : 65536;
        }
        if (($changed & 0x180000) == 0) {
            $dirty |= $composer.changed(visible) ? 0x100000 : 524288;
        }
        if (($changed & 0xC00000) == 0) {
            $dirty |= $composer.changedInstance(windowRef) ? 0x800000 : 0x400000;
        }
        if ($composer.shouldExecute(($dirty & 0x492493) != 0x492492, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-495278587, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxPrePlaybackWindow (PlayerScreen.desktop.kt:1289)");
            }
            State currentLanguage = SnapshotStateKt.rememberUpdatedState((Object)selectedLanguage, (Composer)$composer, (int)(0xE & $dirty >> 3));
            State currentBlockingError = SnapshotStateKt.rememberUpdatedState((Object)blockingError, (Composer)$composer, (int)(PlayerError.$stable | 0xE & $dirty >> 6));
            State currentOnRetry = SnapshotStateKt.rememberUpdatedState(onRetry, (Composer)$composer, (int)(0xE & $dirty >> 9));
            State currentOnDismissError = SnapshotStateKt.rememberUpdatedState(onDismissError, (Composer)$composer, (int)(0xE & $dirty >> 12));
            State currentOnNavigateBack = SnapshotStateKt.rememberUpdatedState(onNavigateBack, (Composer)$composer, (int)(0xE & $dirty >> 15));
            State currentVisible = SnapshotStateKt.rememberUpdatedState((Object)visible, (Composer)$composer, (int)(0xE & $dirty >> 18));
            Component component = videoPanel2;
            Composer composer = $composer;
            boolean invalid$iv = $composer.changedInstance((Object)videoPanel2) | $composer.changed((Object)currentBlockingError) | $composer.changed((Object)currentOnRetry) | $composer.changed((Object)currentOnDismissError) | $composer.changed((Object)currentOnNavigateBack) | $composer.changed((Object)currentLanguage) | $composer.changedInstance(windowRef) | $composer.changed((Object)currentVisible);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Component component2;
                component = component2 = component;
                Function1 value$iv = arg_0 -> PlayerScreen_desktopKt.LinuxPrePlaybackWindow$lambda$0$0(videoPanel2, windowRef, currentBlockingError, currentOnRetry, currentOnDismissError, currentOnNavigateBack, currentLanguage, currentVisible, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Function1 function1 = (Function1)object;
            EffectsKt.DisposableEffect((Object)component, (Function1)function1, (Composer)$composer, (int)(0xE & $dirty));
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
            Component component;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PlayerScreen_desktopKt.LinuxPrePlaybackWindow$lambda$1(component, (String)var1_1, (PlayerError)var2_2, (Function0)var3_3, onDismissError, onNavigateBack, visible, windowRef, $changed, arg_0, arg_1));
            return;
        }
    }

    private static LinuxBlockingErrorSurface linuxBlockingErrorSurface(boolean hasPlaybackStarted, boolean hasBlockingError) {
        boolean bl;
        if (!hasBlockingError) {
            return null;
        }
        if (bl) {
            return LinuxBlockingErrorSurface.MPV_OVERLAY;
        }
        return LinuxBlockingErrorSurface.PRE_PLAYBACK_WINDOW;
    }

    /*
     * WARNING - void declaration
     */
    private static LinuxPrePlaybackOverlayContent linuxPrePlaybackOverlayContent(boolean showLoading, boolean hasPlaybackStarted, boolean hasBlockingError) {
        if (!hasPlaybackStarted) {
            boolean bl;
            void var2_2;
            if (var2_2 != false) {
                return LinuxPrePlaybackOverlayContent.ERROR;
            }
            if (bl) {
                return LinuxPrePlaybackOverlayContent.LOADING;
            }
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private static boolean shouldShowDesktopControlsWindow(boolean hasPlaybackStarted, boolean overlayIsNeeded, boolean hasBlockingError, boolean isCasting) {
        void var3_3;
        void var2_2;
        boolean bl;
        return overlayIsNeeded && (bl || var2_2 != false || var3_3 != false);
    }

    private static /* synthetic */ boolean shouldShowDesktopControlsWindow$default$47061bf2(boolean bl, boolean bl2, boolean bl3, boolean bl4, int n) {
        if ((n & 8) != 0) {
            bl4 = false;
        }
        return PlayerScreen_desktopKt.shouldShowDesktopControlsWindow(bl, bl2, bl3, bl4);
    }

    /*
     * WARNING - void declaration
     */
    private static boolean shouldShowDesktopLoadingWindow(boolean showLoading, boolean hasBlockingError) {
        void var1_1;
        return showLoading && var1_1 == false;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1369406751, startOffset=66182, endOffset=77679)
    private static void PlayerOverlayContent(DesktopCastUi castUi, PlayerUiState uiState2, PlaybackState playbackState, String effectiveAnime4KQuality, Function0<Unit> onPlay, Function0<Unit> onPause, Function1<? super Long, Unit> onSeekTo, Function0<Unit> onToggleControlsLock, Function1<? super Float, Unit> onSpeedChanged, Function1<? super String, Unit> onAnime4KSelected, Function0<Unit> onRetry, Function0<Unit> onDismissError, Function0<Unit> onCancelCountdown, Function1<? super ResolvedServer, Unit> onServerSelected, Function1<? super String, Unit> onLanguageSelected, Function1<? super Integer, Unit> onSpendPoint, boolean showLoading, boolean isTransitioning, boolean controlsVisible, Function0<Unit> onToggleControlsVisibility, boolean isFullscreen, Function0<Unit> onToggleFullscreen, Function1<? super Function0<Unit>, Unit> onControlMenuChanged, DesktopPlayerDialog dialog, Function1<? super DesktopPlayerDialog, Unit> onToggleDialog, Function1<? super DesktopPlayerDialog, Unit> onDismissDialog, SnackbarHostState snackbarHostState, Function0<Unit> onNavigateBack, Function1<? super Integer, Unit> onRequestEpisodeChange, Function1<? super Long, Unit> onSeekBy, boolean bufferingVisible, DesktopSeekFeedback seekFeedback, Composer $composer, int $changed, int $changed1, int $changed2, int $changed3, int n, int n2) {
        int $dirty3;
        int $dirty2;
        int $dirty1;
        int $dirty;
        block56: {
            int n3;
            int n4;
            block55: {
                block54: {
                    block53: {
                        int n5;
                        int n6;
                        block52: {
                            block51: {
                                block50: {
                                    int n7;
                                    int n8;
                                    block49: {
                                        block48: {
                                            Intrinsics.checkNotNullParameter((Object)castUi, (String)"castUi");
                                            Intrinsics.checkNotNullParameter((Object)uiState2, (String)"uiState");
                                            Intrinsics.checkNotNullParameter((Object)playbackState, (String)"playbackState");
                                            Intrinsics.checkNotNullParameter((Object)effectiveAnime4KQuality, (String)"effectiveAnime4KQuality");
                                            Intrinsics.checkNotNullParameter(onPlay, (String)"onPlay");
                                            Intrinsics.checkNotNullParameter(onPause, (String)"onPause");
                                            Intrinsics.checkNotNullParameter(onSeekTo, (String)"onSeekTo");
                                            Intrinsics.checkNotNullParameter(onToggleControlsLock, (String)"onToggleControlsLock");
                                            Intrinsics.checkNotNullParameter(onSpeedChanged, (String)"onSpeedChanged");
                                            Intrinsics.checkNotNullParameter(onAnime4KSelected, (String)"onAnime4KSelected");
                                            Intrinsics.checkNotNullParameter(onRetry, (String)"onRetry");
                                            Intrinsics.checkNotNullParameter(onDismissError, (String)"onDismissError");
                                            Intrinsics.checkNotNullParameter(onCancelCountdown, (String)"onCancelCountdown");
                                            Intrinsics.checkNotNullParameter(onServerSelected, (String)"onServerSelected");
                                            Intrinsics.checkNotNullParameter(onLanguageSelected, (String)"onLanguageSelected");
                                            Intrinsics.checkNotNullParameter(onSpendPoint, (String)"onSpendPoint");
                                            Intrinsics.checkNotNullParameter(onToggleControlsVisibility, (String)"onToggleControlsVisibility");
                                            Intrinsics.checkNotNullParameter(onToggleFullscreen, (String)"onToggleFullscreen");
                                            Intrinsics.checkNotNullParameter(onControlMenuChanged, (String)"onControlMenuChanged");
                                            Intrinsics.checkNotNullParameter(onToggleDialog, (String)"onToggleDialog");
                                            Intrinsics.checkNotNullParameter(onDismissDialog, (String)"onDismissDialog");
                                            Intrinsics.checkNotNullParameter((Object)snackbarHostState, (String)"snackbarHostState");
                                            Intrinsics.checkNotNullParameter(onNavigateBack, (String)"onNavigateBack");
                                            Intrinsics.checkNotNullParameter(onRequestEpisodeChange, (String)"onRequestEpisodeChange");
                                            $composer = $composer.startRestartGroup(1369406751);
                                            $dirty = $changed;
                                            $dirty1 = $changed1;
                                            $dirty2 = $changed2;
                                            $dirty3 = $changed3;
                                            if (($changed & 6) == 0) {
                                                $dirty |= $composer.changed((Object)castUi) ? 4 : 2;
                                            }
                                            if (($changed & 0x30) == 0) {
                                                $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)uiState2) : $composer.changedInstance((Object)uiState2)) ? 32 : 16;
                                            }
                                            if (($changed & 0x180) == 0) {
                                                $dirty |= (($changed & 0x200) == 0 ? $composer.changed((Object)playbackState) : $composer.changedInstance((Object)playbackState)) ? 256 : 128;
                                            }
                                            if (($changed & 0xC00) == 0) {
                                                $dirty |= $composer.changed((Object)effectiveAnime4KQuality) ? 2048 : 1024;
                                            }
                                            if (($changed & 0x6000) == 0) {
                                                $dirty |= $composer.changedInstance(onPlay) ? 16384 : 8192;
                                            }
                                            if (($changed & 0x30000) == 0) {
                                                $dirty |= $composer.changedInstance(onPause) ? 131072 : 65536;
                                            }
                                            if (($changed & 0x180000) == 0) {
                                                $dirty |= $composer.changedInstance(onSeekTo) ? 0x100000 : 524288;
                                            }
                                            if (($changed & 0xC00000) == 0) {
                                                $dirty |= $composer.changedInstance(onToggleControlsLock) ? 0x800000 : 0x400000;
                                            }
                                            if (($changed & 0x6000000) == 0) {
                                                $dirty |= $composer.changedInstance(onSpeedChanged) ? 0x4000000 : 0x2000000;
                                            }
                                            if (($changed & 0x30000000) == 0) {
                                                $dirty |= $composer.changedInstance(onAnime4KSelected) ? 0x20000000 : 0x10000000;
                                            }
                                            if (($changed1 & 6) == 0) {
                                                $dirty1 |= $composer.changedInstance(onRetry) ? 4 : 2;
                                            }
                                            if (($changed1 & 0x30) == 0) {
                                                $dirty1 |= $composer.changedInstance(onDismissError) ? 32 : 16;
                                            }
                                            if (($changed1 & 0x180) == 0) {
                                                $dirty1 |= $composer.changedInstance(onCancelCountdown) ? 256 : 128;
                                            }
                                            if (($changed1 & 0xC00) == 0) {
                                                $dirty1 |= $composer.changedInstance(onServerSelected) ? 2048 : 1024;
                                            }
                                            if (($changed1 & 0x6000) == 0) {
                                                $dirty1 |= $composer.changedInstance(onLanguageSelected) ? 16384 : 8192;
                                            }
                                            if (($changed1 & 0x30000) == 0) {
                                                $dirty1 |= $composer.changedInstance(onSpendPoint) ? 131072 : 65536;
                                            }
                                            if (($changed1 & 0x180000) == 0) {
                                                $dirty1 |= $composer.changed(showLoading) ? 0x100000 : 524288;
                                            }
                                            if (($changed1 & 0xC00000) == 0) {
                                                $dirty1 |= $composer.changed(isTransitioning) ? 0x800000 : 0x400000;
                                            }
                                            if (($changed1 & 0x6000000) == 0) {
                                                $dirty1 |= $composer.changed(controlsVisible) ? 0x4000000 : 0x2000000;
                                            }
                                            if (($changed1 & 0x30000000) == 0) {
                                                $dirty1 |= $composer.changedInstance(onToggleControlsVisibility) ? 0x20000000 : 0x10000000;
                                            }
                                            if (($changed2 & 0x30) == 0) {
                                                $dirty2 |= $composer.changedInstance(onToggleFullscreen) ? 32 : 16;
                                            }
                                            if (($changed2 & 0x180) == 0) {
                                                $dirty2 |= $composer.changedInstance(onControlMenuChanged) ? 256 : 128;
                                            }
                                            if (($changed2 & 0xC00) == 0) {
                                                $dirty2 |= (($changed2 & 0x1000) == 0 ? $composer.changed((Object)dialog) : $composer.changedInstance((Object)dialog)) ? 2048 : 1024;
                                            }
                                            if (($changed2 & 0x6000) == 0) {
                                                $dirty2 |= $composer.changedInstance(onToggleDialog) ? 16384 : 8192;
                                            }
                                            if (($changed2 & 0x30000) == 0) {
                                                $dirty2 |= $composer.changedInstance(onDismissDialog) ? 131072 : 65536;
                                            }
                                            if (($changed2 & 0x180000) == 0) {
                                                $dirty2 |= $composer.changed((Object)snackbarHostState) ? 0x100000 : 524288;
                                            }
                                            if (($changed2 & 0xC00000) == 0) {
                                                $dirty2 |= $composer.changedInstance(onNavigateBack) ? 0x800000 : 0x400000;
                                            }
                                            if (($changed2 & 0x6000000) == 0) {
                                                $dirty2 |= $composer.changedInstance(onRequestEpisodeChange) ? 0x4000000 : 0x2000000;
                                            }
                                            if ((n & 0x20000000) == 0) break block48;
                                            n8 = $dirty2;
                                            n7 = 0x30000000;
                                            break block49;
                                        }
                                        if (($changed2 & 0x30000000) != 0) break block50;
                                        n8 = $dirty2;
                                        n7 = $composer.changedInstance(onSeekBy) ? 0x20000000 : 0x10000000;
                                    }
                                    $dirty2 = n8 | n7;
                                }
                                if ((n & 0x40000000) == 0) break block51;
                                n6 = $dirty3;
                                n5 = 6;
                                break block52;
                            }
                            if (($changed3 & 6) != 0) break block53;
                            n6 = $dirty3;
                            n5 = $composer.changed(bufferingVisible) ? 4 : 2;
                        }
                        $dirty3 = n6 | n5;
                    }
                    if ((n2 & 1) == 0) break block54;
                    n4 = $dirty3;
                    n3 = 48;
                    break block55;
                }
                if (($changed3 & 0x30) != 0) break block56;
                n4 = $dirty3;
                n3 = (($changed3 & 0x40) == 0 ? $composer.changed((Object)seekFeedback) : $composer.changedInstance((Object)seekFeedback)) ? 32 : 16;
            }
            $dirty3 = n4 | n3;
        }
        if ($composer.shouldExecute(($dirty & 0x12492493) != 306783378 || ($dirty1 & 0x12492493) != 306783378 || ($dirty2 & 0x12492491) != 306783376 || ($dirty3 & 0x13) != 18, $dirty & 1)) {
            if ((n & 0x20000000) != 0) {
                onSeekBy = null;
            }
            if ((n & 0x40000000) != 0) {
                bufferingVisible = false;
            }
            if ((n2 & 1) != 0) {
                seekFeedback = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1369406751, (int)$dirty, (int)$dirty1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent (PlayerScreen.desktop.kt:1474)");
            }
            BoxWithConstraintsKt.BoxWithConstraints((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), null, (boolean)false, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)320673909, (boolean)true, (arg_0, arg_1, arg_2) -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0(showLoading, isTransitioning, castUi, uiState2, onRequestEpisodeChange, onNavigateBack, onToggleDialog, playbackState, controlsVisible, onToggleControlsVisibility, onPlay, onPause, onSeekTo, onToggleFullscreen, onToggleControlsLock, onSpeedChanged, onAnime4KSelected, onControlMenuChanged, onSeekBy, bufferingVisible, seekFeedback, dialog, onDismissDialog, onServerSelected, onLanguageSelected, onCancelCountdown, effectiveAnime4KQuality, onRetry, onDismissError, snackbarHostState, onSpendPoint, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)3078, (int)6);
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
            DesktopCastUi desktopCastUi;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$1(desktopCastUi, (PlayerUiState)var1_1, (PlaybackState)var2_2, (String)var3_3, onPlay, onPause, onSeekTo, onToggleControlsLock, onSpeedChanged, onAnime4KSelected, onRetry, onDismissError, onCancelCountdown, onServerSelected, onLanguageSelected, onSpendPoint, showLoading, isTransitioning, controlsVisible, onToggleControlsVisibility, isFullscreen, onToggleFullscreen, onControlMenuChanged, dialog, onToggleDialog, onDismissDialog, snackbarHostState, onNavigateBack, onRequestEpisodeChange, onSeekBy, bufferingVisible, seekFeedback, $changed, $changed1, $changed2, $changed3, n, n2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1424896181, startOffset=77701, endOffset=78662)
    private static final void KeyboardTutorialButton(Function0<Unit> onClick, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(-1424896181);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-1424896181, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.KeyboardTutorialButton (PlayerScreen.desktop.kt:1719)");
            }
            SurfaceKt.Surface-T9BRK9s((Modifier)ClickableKt.clickable-oSLSa3U$default((Modifier)((Modifier)Modifier.Companion), (boolean)false, null, null, null, onClick, (int)15, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)24.0f))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.82f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)0L, (float)Dp.constructor-impl((float)6.0f), (float)0.0f, null, ComposableSingletons$PlayerScreen_desktopKt.INSTANCE.getLambda$1378932112$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)12607872, (int)104);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            Function0<Unit> function0;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PlayerScreen_desktopKt.KeyboardTutorialButton$lambda$0(function0, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final JWindow PlayerScreen$lambda$94$0$createOverlayWindow(Window mainWindow, JComponent panel) {
        void var1_1;
        void var3_3;
        Window window;
        JWindow jWindow;
        JWindow $this$PlayerScreen_u24lambda_u2494_u240_u24createOverlayWindow_u240 = jWindow = new JWindow(mainWindow);
        jWindow.setBackground(new java.awt.Color(0, 0, 0, 0));
        $this$PlayerScreen_u24lambda_u2494_u240_u24createOverlayWindow_u240.setFocusableWindowState(false);
        Window window2 = window;
        $this$PlayerScreen_u24lambda_u2494_u240_u24createOverlayWindow_u240.setAlwaysOnTop(window2 != null ? window2.isAlwaysOnTop() : false);
        var3_3.setContentPane((Container)var1_1);
        return jWindow;
    }

    /*
     * WARNING - void declaration
     */
    private static final void PlayerScreen$lambda$94$0$hideOverlayWindows(JWindow controlsWindow, AtomicReference<JWindow> loadingWindowRef) {
        void var1_1;
        controlsWindow.setVisible(false);
        JWindow jWindow = (JWindow)var1_1.get();
        if (jWindow != null) {
            jWindow.setVisible(false);
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean PlayerScreen$lambda$94$0$controlsOverlayIsNeeded(State<PlayerUiState> currentUiState, State<Boolean> currentControlsVisible, State<? extends DesktopPlayerDialog> currentDialog, State<Boolean> currentBufferingVisible, State<DesktopSeekFeedback> currentSeekFeedback, State<DesktopCastUi> currentCastUi$delegate) {
        block4: {
            block3: {
                PlayerUiState playerUiState;
                void var3_3;
                void var2_2;
                void var1_1;
                PlayerUiState ui = (PlayerUiState)currentUiState.getValue();
                if (PlayerScreen_desktopKt.PlayerScreen$lambda$21(currentCastUi$delegate).isCasting() || ((Boolean)var1_1.getValue()).booleanValue() || var2_2.getValue() != null || ((Boolean)var3_3.getValue()).booleanValue() || currentSeekFeedback.getValue() != null) break block3;
                PlayerError playerError = ui.getError();
                boolean bl = playerError != null ? playerError.getShouldShowDialog() : false;
                if (!bl && ui.getCountdownSeconds() == null && playerUiState.getNetworkBanner() == null) break block4;
            }
            return true;
        }
        return false;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static final void PlayerScreen$lambda$94$0$syncOverlayBounds(AtomicBoolean overlayClosingRef, Ref.BooleanRef ownerIsActive, PlatformPlayer platformPlayer, Window mainWindow, boolean isWindows, State<Boolean> currentIsFullscreen, JWindow controlsWindow, State<PlayerUiState> currentUiState, State<? extends DesktopPlayerDialog> currentDialog, State<Boolean> currentHasPlaybackStarted, AtomicReference<JWindow> loadingWindowRef, State<DesktopCastUi> currentCastUi$delegate, State<Boolean> currentControlsVisible, State<Boolean> currentBufferingVisible, State<DesktopSeekFeedback> currentSeekFeedback, State<Boolean> currentShowLoading) {
        if (overlayClosingRef.get()) {
            return;
        }
        if (!ownerIsActive.element) {
            PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$hideOverlayWindows(controlsWindow, loadingWindowRef);
            return;
        }
        panel = platformPlayer.getVideoPanel();
        try {
            loc = panel.getLocationOnScreen();
            v0 = mainWindow;
            v1 = mainIsAlwaysOnTop = (v0 != null ? v0.isAlwaysOnTop() : false) != false || isWindows == false && (Boolean)currentIsFullscreen.getValue() != false;
            if (controlsWindow.getX() != loc.x || controlsWindow.getY() != loc.y || controlsWindow.getWidth() != panel.getWidth() || controlsWindow.getHeight() != panel.getHeight()) {
                controlsWindow.setBounds(loc.x, loc.y, panel.getWidth(), panel.getHeight());
            }
            if (controlsWindow.isAlwaysOnTop() != mainIsAlwaysOnTop) {
                controlsWindow.setAlwaysOnTop(mainIsAlwaysOnTop);
            }
            v2 = ((PlayerUiState)currentUiState /* !! */ .getValue()).getError();
            hasBlockingError = (v2 != null ? v2.getShouldShowDialog() : false) != false || currentDialog.getValue() instanceof DesktopPlayerDialog.Points != false;
            isWindows = (Boolean)currentHasPlaybackStarted.getValue();
            var5_9 = PlayerScreen_desktopKt.PlayerScreen$lambda$21(currentCastUi$delegate).isCasting();
            v3 = currentUiState /* !! */ ;
            var13_21 = currentCastUi$delegate;
            var12_20 = currentSeekFeedback;
            var11_19 = currentBufferingVisible;
            currentUiState /* !! */  = currentDialog;
            var9_16 = currentControlsVisible;
            var8_14 = v3;
            var8_14 = (PlayerUiState)v3.getValue();
            if (PlayerScreen_desktopKt.PlayerScreen$lambda$21(var13_21).isCasting() || ((Boolean)var9_16.getValue()).booleanValue() || currentUiState /* !! */ .getValue() != null || ((Boolean)var11_19.getValue()).booleanValue() || var12_20.getValue() != null) ** GOTO lbl-1000
            v4 = var8_14.getError();
            v5 = v4 != null ? v4.getShouldShowDialog() : false;
            if (v5 || var8_14.getCountdownSeconds() != null || var8_14.getNetworkBanner() != null) lbl-1000:
            // 2 sources

            {
                v6 = true;
            } else {
                v6 = false;
            }
            currentUiState = v6;
            showControlsWindow = PlayerScreen_desktopKt.shouldShowDesktopControlsWindow(isWindows, currentUiState, hasBlockingError, var5_9);
            if (showControlsWindow && !controlsWindow.isVisible() && panel.getWidth() > 0) {
                controlsWindow.repaint();
                controlsWindow.setVisible(true);
            } else if (!showControlsWindow && controlsWindow.isVisible()) {
                controlsWindow.setVisible(false);
            }
            v7 = loadingWindowRef.get();
            if (v7 != null) {
                lw = v7;
                if (v7.getX() != loc.x || lw.getY() != loc.y || lw.getWidth() != panel.getWidth() || lw.getHeight() != panel.getHeight()) {
                    lw.setBounds(loc.x, loc.y, panel.getWidth(), panel.getHeight());
                }
                if (lw.isAlwaysOnTop() != mainIsAlwaysOnTop) {
                    lw.setAlwaysOnTop((boolean)var2_4);
                }
                var9_17 = var3_6;
                var8_15 = (Boolean)currentShowLoading.getValue();
                showLoadingWindow = var8_15 != false && var9_17 == false;
                if (showLoadingWindow || !lw.isVisible()) {
                    if (var1_2 != false && !lw.isVisible() && var0.getWidth() > 0) {
                        lw.setVisible(true);
                    }
                    return;
                }
            } else {
                return;
            }
            lw.setVisible(false);
        }
        catch (Exception v8) {}
    }

    private static final PlayerUiState PlayerScreen$lambda$0(State<PlayerUiState> $uiState$delegate) {
        State<PlayerUiState> state2 = $uiState$delegate;
        return (PlayerUiState)state2.getValue();
    }

    private static final PlaybackState PlayerScreen$lambda$1(State<PlaybackState> $playbackState$delegate) {
        State<PlaybackState> state2 = $playbackState$delegate;
        return (PlaybackState)state2.getValue();
    }

    private static final PlayerUiState PlayerScreen$lambda$2(State<PlayerUiState> $currentUiState$delegate) {
        State<PlayerUiState> state2 = $currentUiState$delegate;
        return (PlayerUiState)state2.getValue();
    }

    private static final String PlayerScreen$lambda$3(State<String> $playbackWarning$delegate) {
        State<String> state2 = $playbackWarning$delegate;
        return (String)state2.getValue();
    }

    private static final String PlayerScreen$lambda$4(State<String> $effectiveAnime4KQuality$delegate) {
        State<String> state2 = $effectiveAnime4KQuality$delegate;
        return (String)state2.getValue();
    }

    private static final String PlayerScreen$lambda$5(State<String> $currentEffectiveAnime4KQuality$delegate) {
        State<String> state2 = $currentEffectiveAnime4KQuality$delegate;
        return (String)state2.getValue();
    }

    private static final DesktopPlayerDialog PlayerScreen$lambda$17(MutableState<DesktopPlayerDialog> $playerDialog$delegate) {
        State state2 = (State)$playerDialog$delegate;
        return (DesktopPlayerDialog)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void PlayerScreen$lambda$18(MutableState<DesktopPlayerDialog> $playerDialog$delegate, DesktopPlayerDialog desktopPlayerDialog) {
        void var1_1;
        MutableState<DesktopPlayerDialog> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final DesktopCastUi PlayerScreen$lambda$21(State<DesktopCastUi> $currentCastUi$delegate) {
        State<DesktopCastUi> state2 = $currentCastUi$delegate;
        return (DesktopCastUi)state2.getValue();
    }

    private static final PlayerScreen.PendingNav PlayerScreen$lambda$23(MutableState<PlayerScreen.PendingNav> $pendingNavigation$delegate) {
        State state2 = (State)$pendingNavigation$delegate;
        return (PendingNav)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void PlayerScreen$lambda$24(MutableState<PlayerScreen.PendingNav> $pendingNavigation$delegate, PlayerScreen.PendingNav pendingNav) {
        void var1_1;
        MutableState<PendingNav> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final boolean PlayerScreen$lambda$26(MutableState<Boolean> $isBackNavigationPending$delegate) {
        State state2 = (State)$isBackNavigationPending$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void PlayerScreen$lambda$27(MutableState<Boolean> $isBackNavigationPending$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = Boolean.TRUE;
        mutableState.setValue((Object)var1_2);
    }

    /*
     * WARNING - void declaration
     */
    private static final void PlayerScreen$requestEpisodeChange(AtomicBoolean preserveDesktopSessionRef, PlayerScreen.changingEpisodeRef.1.1 changingEpisodeRef2, PlayerViewModel $viewModel, PlatformPlayer platformPlayer, Function0<Unit> disposeOverlayWindows, State<DesktopCastUi> currentCastUi$delegate, State<PlayerUiState> currentUiState$delegate, MutableState<PlayerScreen.PendingNav> pendingNavigation$delegate, int targetEpisode) {
        void var3_3;
        void var2_2;
        var pendingNav;
        MutableState<PendingNav> mutableState;
        PlayerScreen_desktopKt.PlayerScreen$lambda$21(currentCastUi$delegate).getOnPrepareEpisodeChange().invoke((Object)PlayerScreen_desktopKt.PlayerScreen$lambda$2(currentUiState$delegate).getAnimeId(), (Object)targetEpisode, (Object)PlayerScreen_desktopKt.PlayerScreen$lambda$2(currentUiState$delegate).getSelectedLanguage());
        mutableState.set(true);
        pendingNav.setValue(true);
        PlayerViewModel_desktopKt.stopForDesktopNavigation$default$4dda8007((PlayerViewModel)var2_2, (PlatformPlayer)var3_3, null, 2);
        disposeOverlayWindows.invoke();
        pendingNav = new PendingNav(targetEpisode, PlayerScreen_desktopKt.PlayerScreen$lambda$2(currentUiState$delegate).getSelectedLanguage());
        mutableState = pendingNavigation$delegate;
        mutableState.setValue((Object)pendingNav);
    }

    private static final Function0<Unit> PlayerScreen$lambda$33(MutableState<Function0<Unit>> $dismissControlMenu$delegate) {
        State state2 = (State)$dismissControlMenu$delegate;
        return (Function0)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void PlayerScreen$lambda$34(MutableState<Function0<Unit>> $dismissControlMenu$delegate, Function0<Unit> function0) {
        void var1_1;
        MutableState<Function0<Unit>> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final boolean PlayerScreen$lambda$35(State<Boolean> $canSpendPoints$delegate) {
        State<Boolean> state2 = $canSpendPoints$delegate;
        return (Boolean)state2.getValue();
    }

    private static final boolean PlayerScreen$lambda$40(MutableState<Boolean> $isBorderlessFullscreen$delegate) {
        State state2 = (State)$isBorderlessFullscreen$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void PlayerScreen$lambda$41(MutableState<Boolean> $isBorderlessFullscreen$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean PlayerScreen$lambda$45(MutableState<Boolean> $controlsVisible$delegate) {
        State state2 = (State)$controlsVisible$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void PlayerScreen$lambda$46(MutableState<Boolean> $controlsVisible$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final int PlayerScreen$lambda$48(MutableState<Integer> $controlsInteractionVersion$delegate) {
        State state2 = (State)$controlsInteractionVersion$delegate;
        return ((Number)state2.getValue()).intValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void PlayerScreen$lambda$49(MutableState<Integer> $controlsInteractionVersion$delegate, int n) {
        void var1_2;
        MutableState<Integer> mutableState;
        Integer value$iv = n;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean PlayerScreen$lambda$52(MutableState<Boolean> $hasPlaybackStarted$delegate) {
        State state2 = (State)$hasPlaybackStarted$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void PlayerScreen$lambda$53(MutableState<Boolean> $hasPlaybackStarted$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final DesktopSeekFeedback PlayerScreen$lambda$61(MutableState<DesktopSeekFeedback> $seekFeedback$delegate) {
        State state2 = (State)$seekFeedback$delegate;
        return (DesktopSeekFeedback)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void PlayerScreen$lambda$62(MutableState<DesktopSeekFeedback> $seekFeedback$delegate, DesktopSeekFeedback desktopSeekFeedback) {
        void var1_1;
        MutableState<DesktopSeekFeedback> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final boolean PlayerScreen$lambda$65(MutableState<Boolean> $delayedBuffering$delegate) {
        State state2 = (State)$delayedBuffering$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void PlayerScreen$lambda$66(MutableState<Boolean> $delayedBuffering$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final Function1<Long, Unit> PlayerScreen$lambda$70(State<? extends Function1<? super Long, Unit>> $seekTo$delegate) {
        State<? extends Function1<? super Long, Unit>> state2 = $seekTo$delegate;
        return (Function1)state2.getValue();
    }

    private static final Function1<Long, Unit> PlayerScreen$lambda$72(State<? extends Function1<? super Long, Unit>> $seekBy$delegate) {
        State<? extends Function1<? super Long, Unit>> state2 = $seekBy$delegate;
        return (Function1)state2.getValue();
    }

    private static final Function1<DesktopPlayerDialog, Boolean> PlayerScreen$lambda$74(State<? extends Function1<? super DesktopPlayerDialog, Boolean>> $togglePlayerDialog$delegate) {
        State<? extends Function1<? super DesktopPlayerDialog, Boolean>> state2 = $togglePlayerDialog$delegate;
        return (Function1)state2.getValue();
    }

    private static final Function0<Unit> PlayerScreen$lambda$86(State<? extends Function0<Unit>> $currentToggleControls$delegate) {
        State<? extends Function0<Unit>> state2 = $currentToggleControls$delegate;
        return (Function0)state2.getValue();
    }

    private static final PlaybackState PlayerScreen$lambda$87(State<PlaybackState> $latestPlaybackState$delegate) {
        State<PlaybackState> state2 = $latestPlaybackState$delegate;
        return (PlaybackState)state2.getValue();
    }

    private static final PlaybackState PlayerScreen$lambda$89(MutableState<PlaybackState> $overlayPlaybackState$delegate) {
        State state2 = (State)$overlayPlaybackState$delegate;
        return (PlaybackState)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void PlayerScreen$lambda$90(MutableState<PlaybackState> $overlayPlaybackState$delegate, PlaybackState playbackState) {
        void var1_1;
        MutableState<PlaybackState> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static final void LinuxPrePlaybackWindow$lambda$0$0$syncBoundsAndVisibility(AtomicBoolean closed, State<Boolean> currentVisible, Component $videoPanel, JWindow loadingWindow2, DisposableEffectScope $this_DisposableEffect) {
        void var1_2;
        if (closed.get()) {
            return;
        }
        if (!((Boolean)var1_2.getValue()).booleanValue() || !$videoPanel.isShowing() || $videoPanel.getWidth() <= 0 || $videoPanel.getHeight() <= 0) {
            loadingWindow2.setVisible(false);
            return;
        }
        try {
            Serializable location = $videoPanel.getLocationOnScreen();
            if (loadingWindow2.getX() != ((Point)location).x || loadingWindow2.getY() != ((Point)location).y || loadingWindow2.getWidth() != $videoPanel.getWidth() || loadingWindow2.getHeight() != $videoPanel.getHeight()) {
                void var2_3;
                Serializable serializable;
                loadingWindow2.setBounds(((Point)location).x, ((Point)serializable).y, $videoPanel.getWidth(), var2_3.getHeight());
            }
            if (!loadingWindow2.isVisible()) {
                void var3_4;
                var3_4.setVisible(true);
            }
            Result.constructor-impl((Object)Unit.INSTANCE);
            return;
        }
        catch (Throwable throwable) {
            Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void PlayerScreen$lambda$14$0$0(AtomicReference $controlsWindowRef, AtomicReference $loadingWindowRef) {
        void var1_1;
        Serializable window;
        JWindow jWindow = $controlsWindowRef.getAndSet(null);
        if (jWindow != null) {
            window = jWindow;
            jWindow.setVisible(false);
            Container container = ((JWindow)window).getContentPane();
            if (container != null) {
                container.removeAll();
            }
            ((Window)window).dispose();
        }
        JWindow jWindow2 = var1_1.getAndSet(null);
        if (jWindow2 != null) {
            Serializable serializable;
            window = jWindow2;
            jWindow2.setVisible(false);
            Container container = ((JWindow)window).getContentPane();
            if (container != null) {
                container.removeAll();
            }
            ((Window)serializable).dispose();
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$14$0(AtomicBoolean $overlayClosingRef, AtomicReference $controlsWindowRef, AtomicReference $loadingWindowRef) {
        void var2_2;
        void var1_1;
        $overlayClosingRef.set(true);
        Runnable closeWindows = () -> PlayerScreen_desktopKt.PlayerScreen$lambda$14$0$0((AtomicReference)var1_1, (AtomicReference)var2_2);
        if (SwingUtilities.isEventDispatchThread()) {
            closeWindows.run();
        } else {
            try {
                SwingUtilities.invokeAndWait(closeWindows);
            }
            catch (Exception exception) {
                Runnable runnable;
                SwingUtilities.invokeLater(runnable);
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$19$0(MutableState $playerDialog$delegate, DesktopPlayerDialog dialog) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)dialog, (String)"dialog");
        if (Intrinsics.areEqual((Object)PlayerScreen_desktopKt.PlayerScreen$lambda$17((MutableState<DesktopPlayerDialog>)$playerDialog$delegate), (Object)var1_1)) {
            MutableState mutableState;
            PlayerScreen_desktopKt.PlayerScreen$lambda$18((MutableState<DesktopPlayerDialog>)mutableState, null);
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$20$0(Function1 $dismissPlayerDialog) {
        $dismissPlayerDialog.invoke((Object)DesktopPlayerDialog.Cast.INSTANCE);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$30$0(AtomicBoolean $preserveDesktopSessionRef, PlayerScreen.changingEpisodeRef.1.1 $changingEpisodeRef, PlayerViewModel $viewModel, PlatformPlayer $platformPlayer, Function0 $disposeOverlayWindows, MutableState $isBackNavigationPending$delegate, State $currentCastUi$delegate) {
        if (!PlayerScreen_desktopKt.PlayerScreen$lambda$26((MutableState<Boolean>)$isBackNavigationPending$delegate)) {
            void var3_5;
            void var2_4;
            Boolean bl;
            AtomicBoolean atomicBoolean;
            atomicBoolean.set(false);
            bl.setValue(true);
            PlayerViewModel_desktopKt.stopForDesktopNavigation((PlayerViewModel)var2_4, (PlatformPlayer)var3_5, PlayerScreen_desktopKt.PlayerScreen$lambda$21((State<DesktopCastUi>)$currentCastUi$delegate).getOnLeave());
            $disposeOverlayWindows.invoke();
            boolean bl2 = true;
            MutableState mutableState = $isBackNavigationPending$delegate;
            bl = Boolean.TRUE;
            mutableState.setValue((Object)bl);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final DisposableEffectResult PlayerScreen$lambda$42$0(Function0 $disposeOverlayWindows, PlayerScreen.changingEpisodeRef.1.1 $changingEpisodeRef, PlayerViewModel $viewModel, PlatformPlayer $platformPlayer, AtomicBoolean $preserveDesktopSessionRef, State $currentCastUi$delegate, boolean $isMac, WindowState $windowState, Window $playerWindow, DisposableEffectScope $this$DisposableEffect) {
        void var3_3;
        void var2_2;
        void var1_1;
        Function0 function0;
        Intrinsics.checkNotNullParameter((Object)$this$DisposableEffect, (String)"$this$DisposableEffect");
        return new DisposableEffectResult(function0, var1_1, (PlayerViewModel)var2_2, (PlatformPlayer)var3_3, $preserveDesktopSessionRef, $currentCastUi$delegate, $isMac, $windowState, $playerWindow){
            private /* synthetic */ Function0 $disposeOverlayWindows$inlined;
            private /* synthetic */ PlayerScreen.changingEpisodeRef.1.1 $changingEpisodeRef$inlined;
            private /* synthetic */ PlayerViewModel $viewModel$inlined;
            private /* synthetic */ PlatformPlayer $platformPlayer$inlined;
            private /* synthetic */ AtomicBoolean $preserveDesktopSessionRef$inlined;
            private /* synthetic */ State $currentCastUi$delegate$inlined;
            private /* synthetic */ boolean $isMac$inlined;
            private /* synthetic */ WindowState $windowState$inlined;
            private /* synthetic */ Window $playerWindow$inlined;
            {
                this.$disposeOverlayWindows$inlined = function0;
                this.$changingEpisodeRef$inlined = var2_2;
                this.$viewModel$inlined = playerViewModel;
                this.$platformPlayer$inlined = platformPlayer;
                this.$preserveDesktopSessionRef$inlined = atomicBoolean;
                this.$currentCastUi$delegate$inlined = state2;
                this.$isMac$inlined = bl;
                this.$windowState$inlined = windowState;
                this.$playerWindow$inlined = window;
            }

            /*
             * WARNING - void declaration
             */
            public final void dispose() {
                this.$disposeOverlayWindows$inlined.invoke();
                if (!this.$changingEpisodeRef$inlined.getValue()) {
                    PlayerViewModel_desktopKt.stopForDesktopNavigation(this.$viewModel$inlined, this.$platformPlayer$inlined, PlayerScreen_desktopKt.access$PlayerScreen$lambda$21(this.$currentCastUi$delegate$inlined).getOnLeave());
                }
                if (!this.$preserveDesktopSessionRef$inlined.get()) {
                    DesktopPlayerSessionPreferences.INSTANCE.reset();
                    Runnable restoreFullscreen2 = new Runnable(this.$isMac$inlined, this.$windowState$inlined, this.$playerWindow$inlined){
                        private /* synthetic */ boolean $isMac;
                        private /* synthetic */ WindowState $windowState;
                        private /* synthetic */ Window $playerWindow;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$isMac = var1_1;
                            this.$windowState = var2_2;
                            this.$playerWindow = var3_3;
                        }

                        public final void run() {
                            if (this.$isMac) {
                                if (this.$windowState.getPlacement() == WindowPlacement.Fullscreen) {
                                    this.$windowState.setPlacement(WindowPlacement.Floating);
                                    return;
                                }
                            } else if (this.$playerWindow != null) {
                                DesktopWindowHelper.INSTANCE.toggleBorderlessFullscreen(this.$playerWindow, false);
                            }
                        }
                    };
                    if (SwingUtilities.isEventDispatchThread()) {
                        restoreFullscreen2.run();
                    } else {
                        try {
                            SwingUtilities.invokeAndWait(restoreFullscreen2);
                        }
                        catch (Exception exception) {
                            void var1_1;
                            SwingUtilities.invokeLater((Runnable)var1_1);
                        }
                    }
                }
                ScreenWakeLock.INSTANCE.release();
            }
        };
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$69$0(PlayerViewModel $viewModel, MutableState $seekFeedback$delegate, long target) {
        void var2_2;
        PlayerViewModel playerViewModel;
        PlayerScreen_desktopKt.PlayerScreen$lambda$62((MutableState<DesktopSeekFeedback>)$seekFeedback$delegate, null);
        playerViewModel.seekTo((long)var2_2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$71$0(PlatformPlayer $platformPlayer, PlayerViewModel $viewModel, State $seekTo$delegate, MutableState $seekFeedback$delegate, long delta) {
        void it;
        PlaybackState playbackState;
        PlaybackState state2 = (PlaybackState)$platformPlayer.getState().getValue();
        long position = state2.getPositionMs();
        Long l = playbackState.getDurationMs();
        long l2 = ((Number)l).longValue();
        long l3 = position + delta;
        boolean bl = it > 0L;
        Long l4 = bl ? l : null;
        long target = RangesKt.coerceIn((long)l3, (long)0L, (long)(l4 != null ? l4 : Long.MAX_VALUE));
        if (target != position && delta == 85000L) {
            void var2_3;
            PlayerScreen_desktopKt.PlayerScreen$lambda$70((State<? extends Function1<? super Long, Unit>>)var2_3).invoke((Object)target);
        } else if (target != position) {
            void var3_4;
            void var1_2;
            var1_2.seekTo(target);
            long now = System.nanoTime();
            long appliedDelta = target - position;
            void v1 = var3_4;
            DesktopSeekFeedback desktopSeekFeedback = PlayerScreen_desktopKt.PlayerScreen$lambda$61((MutableState<DesktopSeekFeedback>)v1);
            PlayerScreen_desktopKt.PlayerScreen$lambda$62((MutableState<DesktopSeekFeedback>)v1, desktopSeekFeedback != null ? desktopSeekFeedback.next(appliedDelta, now) : new DesktopSeekFeedback(appliedDelta, now));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean PlayerScreen$lambda$73$0(boolean $showLoading, boolean $isTransitioning, PlayerError $blockingPlaybackError, DesktopCastUi $castUi, PlayerViewModel $viewModel, MutableState $dismissControlMenu$delegate, MutableState $playerDialog$delegate, State $uiState$delegate, DesktopPlayerDialog dialog) {
        void var1_5;
        DesktopPlayerDialog desktopPlayerDialog;
        boolean bl;
        MutableState mutableState;
        boolean bl2;
        Intrinsics.checkNotNullParameter((Object)dialog, (String)"dialog");
        if (bl2 || $isTransitioning || mutableState != null || PlayerScreen_desktopKt.PlayerScreen$lambda$33((MutableState<Function0<Unit>>)$dismissControlMenu$delegate) != null || PlayerScreen_desktopKt.PlayerScreen$lambda$17((MutableState<DesktopPlayerDialog>)$playerDialog$delegate) instanceof DesktopPlayerDialog.Points || Intrinsics.areEqual((Object)PlayerScreen_desktopKt.PlayerScreen$lambda$17((MutableState<DesktopPlayerDialog>)$playerDialog$delegate), (Object)DesktopPlayerDialog.Help.INSTANCE)) {
            return false;
        }
        DesktopPlayerDialog desktopPlayerDialog2 = dialog;
        if (Intrinsics.areEqual((Object)desktopPlayerDialog2, (Object)DesktopPlayerDialog.Server.INSTANCE)) {
            bl = !$castUi.isCasting() && !PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)$uiState$delegate).isOfflineMode() && PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)$uiState$delegate).getAvailableServers().size() > 1;
        } else if (Intrinsics.areEqual((Object)desktopPlayerDialog2, (Object)DesktopPlayerDialog.Language.INSTANCE)) {
            bl = !$castUi.isCasting() && PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)$uiState$delegate).getAvailableLanguages().size() > 1;
        } else if (Intrinsics.areEqual((Object)desktopPlayerDialog2, (Object)DesktopPlayerDialog.Cast.INSTANCE)) {
            void var3_8;
            bl = var3_8.getAvailable();
        } else if (Intrinsics.areEqual((Object)desktopPlayerDialog2, (Object)DesktopPlayerDialog.Help.INSTANCE)) {
            bl = true;
        } else if (desktopPlayerDialog2 instanceof DesktopPlayerDialog.Points) {
            bl = false;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        boolean bl3 = bl;
        if (!bl) {
            return false;
        }
        if (Intrinsics.areEqual((Object)dialog, (Object)DesktopPlayerDialog.Help.INSTANCE)) {
            $viewModel.pause();
        }
        DesktopPlayerDialog it = desktopPlayerDialog = dialog;
        mutableState = $playerDialog$delegate;
        boolean bl4 = Intrinsics.areEqual((Object)var1_5, (Object)PlayerScreen_desktopKt.PlayerScreen$lambda$17((MutableState<DesktopPlayerDialog>)$playerDialog$delegate));
        PlayerScreen_desktopKt.PlayerScreen$lambda$18((MutableState<DesktopPlayerDialog>)mutableState, !bl4 ? desktopPlayerDialog : null);
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private static final void PlayerScreen$lambda$75$0$0(Window $playerWindow, PlatformPlayer $platformPlayer) {
        void var1_1;
        $playerWindow.requestFocus();
        var1_1.getVideoPanel().requestFocusInWindow();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$75$0(boolean $isMac, WindowState $windowState, boolean $isWindows, boolean $isLinux, Window $playerWindow, PlatformPlayer $platformPlayer, MutableState $isBorderlessFullscreen$delegate) {
        void var2_5;
        boolean bl;
        boolean enterFullscreen = $isMac ? $windowState.getPlacement() != WindowPlacement.Fullscreen : !PlayerScreen_desktopKt.PlayerScreen$lambda$40((MutableState<Boolean>)$isBorderlessFullscreen$delegate);
        DesktopPlayerSessionPreferences.retainFullscreen(enterFullscreen);
        if (bl) {
            void var1_2;
            var1_2.setPlacement(enterFullscreen ? WindowPlacement.Fullscreen : WindowPlacement.Floating);
        }
        if ((var2_5 != false || $isLinux) && $playerWindow != null) {
            void var3_6;
            DesktopWindowHelper.INSTANCE.toggleBorderlessFullscreen($playerWindow, enterFullscreen);
            boolean bl2 = enterFullscreen;
            MutableState mutableState = $isBorderlessFullscreen$delegate;
            Boolean bl3 = bl2;
            mutableState.setValue((Object)bl3);
            if (var3_6 != false) {
                SwingUtilities.invokeLater(() -> PlayerScreen_desktopKt.PlayerScreen$lambda$75$0$0($playerWindow, $platformPlayer));
            }
        }
        $platformPlayer.recordDiagnosticSnapshot$KawaiiAnimesKMP_composeApp(enterFullscreen ? "fullscreen-enter" : "fullscreen-exit");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$76$0(PlayerViewModel $viewModel, String qualityKey) {
        void var1_1;
        PlayerViewModel playerViewModel;
        Intrinsics.checkNotNullParameter((Object)qualityKey, (String)"qualityKey");
        DesktopPlayerSessionPreferences.retainAnime4KQuality(qualityKey);
        playerViewModel.setAnime4KQuality((String)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$79$0$1(PlayerViewModel $viewModel, Function0 $safeNavigateBack, State $uiState$delegate) {
        void var1_1;
        if (PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)$uiState$delegate).getError() != null) {
            PlayerViewModel playerViewModel;
            playerViewModel.dismissError();
        }
        var1_1.invoke();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$79$0$2(PlayerViewModel $viewModel, State $uiState$delegate, int step) {
        block0: {
            void var1_2;
            PlayerViewModel playerViewModel;
            Integer n = $uiState$delegate = step > 0 ? PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)$uiState$delegate).getNextEpisodeNumber() : PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)$uiState$delegate).getPreviousEpisodeNumber();
            if (n == null) break block0;
            int p0 = ((Number)n).intValue();
            playerViewModel.requestEpisodeChangeTarget((int)var1_2);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$79$0$3(KeyEvent $event, PlayerViewModel $viewModel, PlatformPlayer $platformPlayer, State $playbackState$delegate, State $seekBy$delegate, MutableState $controlsVisible$delegate, MutableState $controlsInteractionVersion$delegate) {
        switch ($event.getKeyCode()) {
            case 32: {
                void var1_2;
                void var3_4;
                if (PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)var3_4).isPlaying()) {
                    $viewModel.pause();
                    break;
                }
                var1_2.playOrReplay();
                break;
            }
            case 37: 
            case 39: 
            case 79: {
                KeyEvent keyEvent;
                long stepMs = $event.isShiftDown() ? 30000L : 10000L;
                long deltaMs = switch (keyEvent.getKeyCode()) {
                    case 79 -> 85000L;
                    case 37 -> -stepMs;
                    default -> stepMs;
                };
                PlayerScreen_desktopKt.PlayerScreen$lambda$72((State<? extends Function1<? super Long, Unit>>)$seekBy$delegate).invoke((Object)deltaMs);
                break;
            }
            case 38: {
                $platformPlayer.changeVolumeBy(5);
                break;
            }
            case 40: {
                $platformPlayer.changeVolumeBy(-5);
                break;
            }
            case 77: {
                void var2_3;
                var2_3.toggleMute();
            }
        }
        PlayerScreen_desktopKt.PlayerScreen$lambda$46((MutableState<Boolean>)$controlsVisible$delegate, true);
        int n = PlayerScreen_desktopKt.PlayerScreen$lambda$48((MutableState<Integer>)$controlsInteractionVersion$delegate);
        PlayerScreen_desktopKt.PlayerScreen$lambda$49((MutableState<Integer>)$controlsInteractionVersion$delegate, n + 1);
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private static final boolean PlayerScreen$lambda$79$0(DesktopCastUi $castUi, boolean $showLoading, boolean $isTransitioning, boolean $isFullscreen, Function0 $onToggleFullscreen, Function1 $dismissPlayerDialog, MutableState $dismissControlMenu$delegate, MutableState $playerDialog$delegate, PlayerError $blockingPlaybackError, State $uiState$delegate, PlayerViewModel $viewModel, Function0 $safeNavigateBack, State $togglePlayerDialog$delegate, PlatformPlayer $platformPlayer, State $playbackState$delegate, State $seekBy$delegate, MutableState $controlsVisible$delegate, MutableState $controlsInteractionVersion$delegate, KeyEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
        var6_12 = PlayerScreen_desktopKt.PlayerScreen$lambda$17((MutableState<DesktopPlayerDialog>)$playerDialog$delegate);
        var19_27 = PlayerScreen_desktopKt.PlayerScreen$lambda$33((MutableState<Function0<Unit>>)$dismissControlMenu$delegate);
        var7_13 = event;
        var8_15 = $blockingPlaybackError != null;
        v0 = var7_13;
        v1 = var8_15 == false ? var6_12 : null;
        if (var1_2 != false || var2_4 != false) ** GOTO lbl-1000
        v2 = PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)$uiState$delegate).getError();
        v3 = v2 != null ? v2.getShouldShowDialog() : false;
        if (v3) lbl-1000:
        // 2 sources

        {
            v4 = true;
        } else {
            v4 = false;
        }
        var11_19 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, PlayerScreen$lambda$79$0$3(java.awt.event.KeyEvent com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer androidx.compose.runtime.State androidx.compose.runtime.State androidx.compose.runtime.MutableState androidx.compose.runtime.MutableState ), ()Lkotlin/Unit;)((KeyEvent)event, (PlayerViewModel)$viewModel, (PlatformPlayer)$platformPlayer, (State)$playbackState$delegate, (State)$seekBy$delegate, (MutableState)$controlsVisible$delegate, (MutableState)$controlsInteractionVersion$delegate);
        var10_18 = $dismissPlayerDialog;
        var9_17 = PlayerScreen_desktopKt.PlayerScreen$lambda$74((State<? extends Function1<? super DesktopPlayerDialog, Boolean>>)$togglePlayerDialog$delegate);
        var8_16 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, PlayerScreen$lambda$79$0$2(com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel androidx.compose.runtime.State int ), (Ljava/lang/Integer;)Lkotlin/Unit;)((PlayerViewModel)$viewModel, (State)$uiState$delegate);
        var7_13 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, PlayerScreen$lambda$79$0$1(com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel kotlin.jvm.functions.Function0 androidx.compose.runtime.State ), ()Lkotlin/Unit;)((PlayerViewModel)$viewModel, (Function0)$safeNavigateBack, (State)$uiState$delegate);
        var6_12 = $onToggleFullscreen;
        var5_11 = var3_6;
        var4_9 = v4;
        var3_7 = var0;
        var2_5 = v1;
        var1_3 = var19_27;
        var0 = v0;
        Intrinsics.checkNotNullParameter((Object)v0, (String)"event");
        Intrinsics.checkNotNullParameter((Object)var3_7, (String)"castUi");
        Intrinsics.checkNotNullParameter((Object)var6_12, (String)"onToggleFullscreen");
        Intrinsics.checkNotNullParameter((Object)var7_13, (String)"onBack");
        Intrinsics.checkNotNullParameter((Object)var8_16, (String)"onEpisodeStep");
        Intrinsics.checkNotNullParameter(var9_17, (String)"onToggleDialog");
        Intrinsics.checkNotNullParameter((Object)var10_18, (String)"onDismissDialog");
        Intrinsics.checkNotNullParameter((Object)var11_19, (String)"onLocalShortcut");
        if (var0.getID() != 401 || !PlayerScreen_desktopKt.DESKTOP_PLAYER_SHORTCUT_KEYS.contains(var0.getKeyCode()) || var0.isControlDown() || var0.isAltDown() || var0.isMetaDown()) {
            return false;
        }
        if (var1_3 == null) ** GOTO lbl46
        var0_1 = var0.getKeyCode();
        Intrinsics.checkNotNullParameter(var1_3, (String)"dismiss");
        if (var0_1 != 27) {
            v5 = false;
        } else {
            var1_3.invoke();
            return true;
lbl46:
            // 1 sources

            block0 : switch (var0.getKeyCode()) {
                case 70: 
                case 122: {
                    var6_12.invoke();
                    break;
                }
                case 27: {
                    v6 = var2_5;
                    if (v6 != null) {
                        var10_18.invoke((Object)v6);
                    } else if (var5_11 != false) {
                        var6_12.invoke();
                    } else {
                        var7_13.invoke();
                    }
                    return true;
                }
                default: {
                    if (var4_9) {
                        return false;
                    }
                    switch (var0.getKeyCode()) {
                        case 83: {
                            return (Boolean)var9_17.invoke((Object)DesktopPlayerDialog.Server.INSTANCE);
                        }
                        case 76: {
                            return (Boolean)var9_17.invoke((Object)DesktopPlayerDialog.Language.INSTANCE);
                        }
                        case 67: {
                            return (Boolean)var9_17.invoke((Object)DesktopPlayerDialog.Cast.INSTANCE);
                        }
                    }
                    if (var2_5 != null) {
                        return false;
                    }
                    switch (var0.getKeyCode()) {
                        case 78: {
                            var8_16.invoke((Object)1);
                            break block0;
                        }
                        case 80: {
                            var8_16.invoke((Object)-1);
                            break block0;
                        }
                    }
                    if (var3_7.isCasting()) {
                        switch (var0.getKeyCode()) {
                            case 32: {
                                var3_7.getOnTogglePlayback().invoke();
                                break;
                            }
                            case 37: {
                                var3_7.getOnSeekBy().invoke((Object)(var0.isShiftDown() != false ? -30000L : -10000L));
                                break;
                            }
                            case 39: {
                                var3_7.getOnSeekBy().invoke((Object)(var0.isShiftDown() != false ? 30000L : 10000L));
                                break;
                            }
                            case 38: {
                                var3_7.getOnVolumeBy().invoke((Object)5);
                                break;
                            }
                            case 40: {
                                var3_7.getOnVolumeBy().invoke((Object)-5);
                                break;
                            }
                            case 77: {
                                var3_7.getOnToggleMute().invoke();
                                break;
                            }
                            case 79: {
                                v7 = var3_7.getState();
                                if ((v7 != null ? v7.getSeekTargetMs() : null) != null) break block0;
                                var3_7.getOnSeekBy().invoke((Object)85000L);
                            }
                        }
                        break;
                    }
                    var11_19.invoke();
                }
            }
            v5 = true;
        }
        return v5;
    }

    private static final void PlayerScreen$lambda$80$0$1(Set $pressedKeys, PropertyChangeEvent it) {
        $pressedKeys.clear();
    }

    private static final Window PlayerScreen$lambda$80$0$2$0(Window it) {
        Window window;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return window.getOwner();
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean PlayerScreen$lambda$80$0$2(KeyboardFocusManager $focusManager, Set $pressedKeys, State $currentShortcutHandler, Window $playerWindow, KeyEvent event) {
        boolean bl;
        Object e;
        Window window;
        Object object;
        if (!DESKTOP_PLAYER_SHORTCUT_KEYS.contains(event.getKeyCode())) {
            return false;
        }
        object = ((KeyboardFocusManager)object).getFocusedWindow();
        object = SequencesKt.generateSequence((Object)object, PlayerScreen_desktopKt::PlayerScreen$lambda$80$0$2$0);
        object = object.iterator();
        do {
            if (!object.hasNext()) return false;
        } while (!((window = (Window)(e = object.next())) == $playerWindow));
        boolean bl2 = false;
        if (bl2) {
            return false;
        }
        switch (event.getID()) {
            case 401: {
                void var2_3;
                if ($pressedKeys.contains(event.getKeyCode())) return true;
                Function1 function1 = (Function1)var2_3.getValue();
                Intrinsics.checkNotNull((Object)event);
                object = function1.invoke((Object)event);
                boolean bl3 = (Boolean)object;
                if (bl3) {
                    $pressedKeys.add(event.getKeyCode());
                }
                if ((Boolean)object == false) return false;
                return true;
            }
            case 402: {
                void var1_2;
                bl = var1_2.remove(event.getKeyCode());
                break;
            }
            default: {
                return false;
            }
        }
        boolean bl4 = bl;
        return bl;
    }

    /*
     * WARNING - void declaration
     */
    private static final DisposableEffectResult PlayerScreen$lambda$80$0(Window $playerWindow, State $currentShortcutHandler, DisposableEffectScope $this$DisposableEffect) {
        void var3_3;
        KeyEventDispatcher keyEventDispatcher;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$DisposableEffect, (String)"$this$DisposableEffect");
        if ($playerWindow == null) {
            return new DisposableEffectResult(){

                public final void dispose() {
                }
            };
        }
        KeyboardFocusManager focusManager = KeyboardFocusManager.getCurrentKeyboardFocusManager();
        Set pressedKeys = new LinkedHashSet();
        PropertyChangeListener resetPressedKeys = arg_0 -> PlayerScreen_desktopKt.PlayerScreen$lambda$80$0$1(pressedKeys, arg_0);
        KeyEventDispatcher dispatcher = arg_0 -> PlayerScreen_desktopKt.PlayerScreen$lambda$80$0$2(focusManager, pressedKeys, (State)var1_1, $playerWindow, arg_0);
        focusManager.addKeyEventDispatcher(dispatcher);
        focusManager.addPropertyChangeListener("focusedWindow", resetPressedKeys);
        return new DisposableEffectResult((KeyboardFocusManager)var2_2, keyEventDispatcher, resetPressedKeys, (Set)var3_3){
            private /* synthetic */ KeyboardFocusManager $focusManager$inlined;
            private /* synthetic */ KeyEventDispatcher $dispatcher$inlined;
            private /* synthetic */ PropertyChangeListener $resetPressedKeys$inlined;
            private /* synthetic */ Set $pressedKeys$inlined;
            {
                this.$focusManager$inlined = keyboardFocusManager;
                this.$dispatcher$inlined = keyEventDispatcher;
                this.$resetPressedKeys$inlined = propertyChangeListener;
                this.$pressedKeys$inlined = set;
            }

            public final void dispose() {
                this.$focusManager$inlined.removeKeyEventDispatcher(this.$dispatcher$inlined);
                this.$focusManager$inlined.removePropertyChangeListener("focusedWindow", this.$resetPressedKeys$inlined);
                this.$pressedKeys$inlined.clear();
            }
        };
    }

    /*
     * WARNING - void declaration
     */
    private static final Component PlayerScreen$lambda$81$0$0(boolean $isLinux, PlatformPlayer $platformPlayer) {
        void var1_2;
        if ($isLinux) {
            void var2_3;
            JPanel jPanel;
            JPanel $this$PlayerScreen_u24lambda_u2481_u240_u240_u240 = jPanel = new JPanel(new BorderLayout());
            jPanel.setOpaque(true);
            $this$PlayerScreen_u24lambda_u2481_u240_u240_u240.setBackground(java.awt.Color.BLACK);
            Container container = $platformPlayer.getVideoPanel().getParent();
            if (container != null) {
                container.remove($platformPlayer.getVideoPanel());
            }
            var2_3.add($platformPlayer.getVideoPanel(), "Center");
            return jPanel;
        }
        return var1_2.getVideoPanel();
    }

    private static final Unit PlayerScreen$lambda$81$12$0(MutableState $controlsVisible$delegate) {
        MutableState mutableState = $controlsVisible$delegate;
        PlayerScreen_desktopKt.PlayerScreen$lambda$46((MutableState<Boolean>)mutableState, !PlayerScreen_desktopKt.PlayerScreen$lambda$45((MutableState<Boolean>)mutableState));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$81$13$0(MutableState $dismissControlMenu$delegate, Function0 it) {
        void var1_1;
        PlayerScreen_desktopKt.PlayerScreen$lambda$34((MutableState<Function0<Unit>>)$dismissControlMenu$delegate, (Function0<Unit>)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$81$14$0(State $togglePlayerDialog$delegate, DesktopPlayerDialog it) {
        void var1_1;
        State state2;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        PlayerScreen_desktopKt.PlayerScreen$lambda$74((State<? extends Function1<? super DesktopPlayerDialog, Boolean>>)state2).invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$84$0$11$0(MutableState $controlsVisible$delegate, MutableState $controlsInteractionVersion$delegate) {
        MutableState mutableState;
        MutableState mutableState2 = $controlsVisible$delegate;
        PlayerScreen_desktopKt.PlayerScreen$lambda$46((MutableState<Boolean>)mutableState2, !PlayerScreen_desktopKt.PlayerScreen$lambda$45((MutableState<Boolean>)mutableState2));
        if (PlayerScreen_desktopKt.PlayerScreen$lambda$45((MutableState<Boolean>)mutableState)) {
            void var1_2;
            int n = PlayerScreen_desktopKt.PlayerScreen$lambda$48((MutableState<Integer>)$controlsInteractionVersion$delegate);
            PlayerScreen_desktopKt.PlayerScreen$lambda$49((MutableState<Integer>)var1_2, n + 1);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$84$0$12$0(MutableState $dismissControlMenu$delegate, Function0 it) {
        void var1_1;
        PlayerScreen_desktopKt.PlayerScreen$lambda$34((MutableState<Function0<Unit>>)$dismissControlMenu$delegate, (Function0<Unit>)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$84$0$13$0(State $togglePlayerDialog$delegate, DesktopPlayerDialog it) {
        void var1_1;
        State state2;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        PlayerScreen_desktopKt.PlayerScreen$lambda$74((State<? extends Function1<? super DesktopPlayerDialog, Boolean>>)state2).invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-763264483, startOffset=36829, endOffset=38881)
    private static final Unit PlayerScreen$lambda$84$0(PlayerViewModel $viewModel, DesktopCastUi $castUi, Function1 $onAnime4KSelected, boolean $showLoading, boolean $isFullscreen, Function0 $onToggleFullscreen, DesktopPlayerDialog $visibleDialog, State $togglePlayerDialog$delegate, Function1 $dismissPlayerDialog, SnackbarHostState $snackbarHostState, Function0 $safeNavigateBack, boolean $bufferingVisible, DesktopSeekFeedback $visibleSeekFeedback, State $uiState$delegate, State $playbackState$delegate, State $effectiveAnime4KQuality$delegate, State $seekTo$delegate, State $seekBy$delegate, MutableState $controlsVisible$delegate, MutableState $controlsInteractionVersion$delegate, MutableState $dismissControlMenu$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Object object;
            Object object2;
            Function1 function1;
            boolean bl;
            Function0 function0;
            Object object3;
            Function0 function02;
            boolean bl2;
            void var3_3;
            PlaybackState playbackState;
            PlayerUiState playerUiState;
            Object object4;
            PlayerViewModel value$iv;
            Function0 $this$cache$iv;
            KFunction kFunction;
            Object object5;
            void $this$cache$iv2;
            Object object6;
            void $this$cache$iv3;
            KFunction kFunction2;
            Object object7;
            KFunction $this$cache$iv4;
            KFunction kFunction3;
            Object object8;
            void $this$cache$iv5;
            KFunction kFunction4;
            Object object9;
            void $this$cache$iv6;
            KFunction kFunction5;
            Object object10;
            KFunction value$iv2;
            void $this$cache$iv7;
            KFunction kFunction6;
            Object object11;
            void $this$cache$iv8;
            KFunction kFunction7;
            Object object12;
            void $this$cache$iv9;
            Function0 function03;
            void $this$cache$iv10;
            KFunction kFunction8;
            Object object13;
            void $this$cache$iv11;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-763264483, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:825)");
            }
            PlayerUiState playerUiState2 = PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)$uiState$delegate);
            PlaybackState playbackState2 = PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)$playbackState$delegate);
            String string2 = PlayerScreen_desktopKt.PlayerScreen$lambda$4((State<String>)$effectiveAnime4KQuality$delegate);
            Function0 function04 = $composer;
            boolean invalid$iv22 = $composer.changedInstance((Object)$viewModel);
            Object it$iv = $this$cache$iv11.rememberedValue();
            if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
                KFunction value$iv3 = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).playOrReplay();
                    }
                };
                $this$cache$iv11.updateRememberedValue((Object)value$iv3);
                object13 = value$iv3;
            } else {
                object13 = it$iv;
            }
            KFunction kFunction9 = kFunction8 = (KFunction)object13;
            Function0 invalid$iv22 = $composer;
            boolean invalid$iv = $composer.changedInstance((Object)$viewModel);
            Function0 it$iv2 = $this$cache$iv10.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                KFunction value$iv4 = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).pause();
                    }
                };
                $this$cache$iv10.updateRememberedValue((Object)value$iv4);
                function03 = value$iv4;
            } else {
                function03 = it$iv2;
            }
            function04 = (KFunction)function03;
            kFunction8 = function04;
            function04 = PlayerScreen_desktopKt.PlayerScreen$lambda$70((State<? extends Function1<? super Long, Unit>>)$seekTo$delegate);
            Function1<Long, Unit> function12 = PlayerScreen_desktopKt.PlayerScreen$lambda$72((State<? extends Function1<? super Long, Unit>>)$seekBy$delegate);
            it$iv2 = $composer;
            boolean invalid$iv32 = $composer.changedInstance((Object)$viewModel);
            Object it$iv3 = $this$cache$iv9.rememberedValue();
            if (invalid$iv32 || it$iv3 == Composer.Companion.getEmpty()) {
                KFunction value$iv5 = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).toggleControlsLock();
                    }
                };
                $this$cache$iv9.updateRememberedValue((Object)value$iv5);
                object12 = value$iv5;
            } else {
                object12 = it$iv3;
            }
            KFunction kFunction10 = kFunction7 = (KFunction)object12;
            Function0 invalid$iv32 = $composer;
            boolean invalid$iv42 = $composer.changedInstance((Object)$viewModel);
            Object it$iv4 = $this$cache$iv8.rememberedValue();
            if (invalid$iv42 || it$iv4 == Composer.Companion.getEmpty()) {
                KFunction value$iv6 = (KFunction)new Function1<Float, Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(float p0) {
                        void var1_1;
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).setPlaybackSpeed((float)var1_1);
                    }
                };
                $this$cache$iv8.updateRememberedValue((Object)value$iv6);
                object11 = value$iv6;
            } else {
                object11 = it$iv4;
            }
            kFunction7 = kFunction6 = (KFunction)object11;
            Function0 invalid$iv42 = $composer;
            boolean invalid$iv52 = $composer.changedInstance((Object)$viewModel);
            Object it$iv5 = $this$cache$iv7.rememberedValue();
            if (invalid$iv52 || it$iv5 == Composer.Companion.getEmpty()) {
                value$iv2 = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).retryAll();
                    }
                };
                $this$cache$iv7.updateRememberedValue((Object)value$iv2);
                object10 = value$iv2;
            } else {
                object10 = it$iv5;
            }
            kFunction6 = kFunction5 = (KFunction)object10;
            Function0 invalid$iv52 = $composer;
            boolean invalid$iv62 = $composer.changedInstance((Object)$viewModel);
            Object it$iv6 = $this$cache$iv6.rememberedValue();
            if (invalid$iv62 || it$iv6 == Composer.Companion.getEmpty()) {
                value$iv2 = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).dismissError();
                    }
                };
                $this$cache$iv6.updateRememberedValue((Object)value$iv2);
                object9 = value$iv2;
            } else {
                object9 = it$iv6;
            }
            kFunction5 = kFunction4 = (KFunction)object9;
            Function0 invalid$iv62 = $composer;
            boolean invalid$iv72 = $composer.changedInstance((Object)$viewModel);
            Object it$iv7 = $this$cache$iv5.rememberedValue();
            if (invalid$iv72 || it$iv7 == Composer.Companion.getEmpty()) {
                KFunction value$iv7 = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).cancelCountdown();
                    }
                };
                $this$cache$iv5.updateRememberedValue((Object)value$iv7);
                object8 = value$iv7;
            } else {
                object8 = it$iv7;
            }
            kFunction4 = kFunction3 = (KFunction)object8;
            Function0 invalid$iv72 = $composer;
            boolean invalid$iv82 = $composer.changedInstance((Object)$viewModel);
            Object it$iv8 = $this$cache$iv4.rememberedValue();
            if (invalid$iv82 || it$iv8 == Composer.Companion.getEmpty()) {
                KFunction value$iv8 = (KFunction)new Function1<ResolvedServer, Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(ResolvedServer p0) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).switchToServer((ResolvedServer)var1_1);
                    }
                };
                $this$cache$iv4.updateRememberedValue((Object)value$iv8);
                object7 = value$iv8;
            } else {
                object7 = it$iv8;
            }
            kFunction3 = kFunction2 = (KFunction)object7;
            Function0 invalid$iv82 = $composer;
            boolean invalid$iv92 = $composer.changedInstance((Object)$viewModel);
            it$iv8 = $this$cache$iv3.rememberedValue();
            if (invalid$iv92 || it$iv8 == Composer.Companion.getEmpty()) {
                KFunction value$iv9 = (KFunction)new Function1<String, Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(String p0) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).changeLanguage((String)var1_1);
                    }
                };
                $this$cache$iv3.updateRememberedValue((Object)value$iv9);
                object6 = value$iv9;
            } else {
                object6 = it$iv8;
            }
            kFunction2 = $this$cache$iv4 = (KFunction)object6;
            Function0 invalid$iv92 = $composer;
            boolean invalid$iv102 = $composer.changedInstance((Object)$viewModel);
            Object it$iv9 = $this$cache$iv2.rememberedValue();
            if (invalid$iv102 || it$iv9 == Composer.Companion.getEmpty()) {
                KFunction value$iv10 = (KFunction)new Function1<Integer, Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(int p0) {
                        void var1_1;
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).spendPointForTargetEpisode((int)var1_1);
                    }
                };
                $this$cache$iv2.updateRememberedValue((Object)value$iv10);
                object5 = value$iv10;
            } else {
                object5 = it$iv9;
            }
            KFunction kFunction11 = kFunction = (KFunction)object5;
            boolean bl3 = PlayerScreen_desktopKt.PlayerScreen$lambda$45((MutableState<Boolean>)$controlsVisible$delegate);
            Function0 invalid$iv102 = $composer;
            boolean invalid$iv11 = $composer.changedInstance((Object)$viewModel);
            Object it$iv10 = $this$cache$iv.rememberedValue();
            if (invalid$iv11 || it$iv10 == Composer.Companion.getEmpty()) {
                value$iv = (KFunction)new Function1<Integer, Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(int p0) {
                        void var1_1;
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).requestEpisodeChangeTarget((int)var1_1);
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv10;
            }
            Function0 function05 = $this$cache$iv = (Function0)object4;
            PlayerViewModel playerViewModel = playerUiState;
            PlayerUiState playerUiState3 = playerUiState2;
            PlaybackState playbackState3 = playbackState2;
            String string3 = string2;
            Object object14 = (Function0)kFunction9;
            Object object15 = (Function0)kFunction8;
            Object object16 = function04;
            Function0 function06 = (Function0)kFunction10;
            Function1 function13 = (Function1)kFunction7;
            KFunction kFunction12 = playbackState;
            Function0 function07 = (Function0)kFunction6;
            Function0 function08 = (Function0)kFunction5;
            Function0 function09 = (Function0)kFunction4;
            Function1 function14 = (Function1)kFunction3;
            Function1 function15 = (Function1)kFunction2;
            Function1 function16 = (Function1)kFunction11;
            void v27 = var3_3;
            boolean bl4 = false;
            boolean bl5 = bl3;
            $this$cache$iv = $composer;
            it$iv10 = $this$cache$iv.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                bl2 = bl5;
                void var30_45 = v27;
                kFunction4 = function16;
                kFunction6 = function15;
                kFunction7 = function14;
                kFunction10 = function09;
                function04 = function08;
                kFunction8 = function07;
                kFunction9 = kFunction12;
                kFunction2 = function13;
                kFunction5 = function06;
                string2 = object16;
                playbackState2 = object15;
                playerUiState2 = object14;
                String string4 = string3;
                playbackState = playbackState3;
                playerUiState = playerUiState3;
                value$iv = playerViewModel;
                function02 = () -> PlayerScreen_desktopKt.PlayerScreen$lambda$84$0$11$0($controlsVisible$delegate, $controlsInteractionVersion$delegate);
                playerViewModel = value$iv;
                playerUiState3 = playerUiState;
                playbackState3 = playbackState;
                string3 = string4;
                object14 = playerUiState2;
                object15 = playbackState2;
                object16 = string2;
                function06 = kFunction5;
                function13 = kFunction2;
                kFunction12 = kFunction9;
                function07 = kFunction8;
                function08 = function04;
                function09 = kFunction10;
                function14 = kFunction7;
                function15 = kFunction6;
                function16 = kFunction4;
                v27 = var30_45;
                bl4 = false;
                bl5 = bl2;
                value$iv = function02;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv10;
            }
            Function0 function010 = $this$cache$iv = (Function0)object3;
            boolean bl6 = $isFullscreen;
            Function0 function011 = $onToggleFullscreen;
            $this$cache$iv = $composer;
            it$iv10 = $this$cache$iv.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                function0 = function011;
                bl = bl6;
                function02 = function010;
                bl2 = bl5;
                void var30_46 = v27;
                kFunction4 = function16;
                kFunction6 = function15;
                kFunction7 = function14;
                kFunction10 = function09;
                function04 = function08;
                kFunction8 = function07;
                kFunction9 = kFunction12;
                kFunction2 = function13;
                kFunction5 = function06;
                string2 = object16;
                playbackState2 = object15;
                playerUiState2 = object14;
                String string5 = string3;
                playbackState = playbackState3;
                playerUiState = playerUiState3;
                value$iv = playerViewModel;
                function1 = arg_0 -> PlayerScreen_desktopKt.PlayerScreen$lambda$84$0$12$0($dismissControlMenu$delegate, arg_0);
                playerViewModel = value$iv;
                playerUiState3 = playerUiState;
                playbackState3 = playbackState;
                string3 = string5;
                object14 = playerUiState2;
                object15 = playbackState2;
                object16 = string2;
                function06 = kFunction5;
                function13 = kFunction2;
                kFunction12 = kFunction9;
                function07 = kFunction8;
                function08 = function04;
                function09 = kFunction10;
                function14 = kFunction7;
                function15 = kFunction6;
                function16 = kFunction4;
                v27 = var30_46;
                bl4 = false;
                bl5 = bl2;
                function010 = function02;
                bl6 = bl;
                function011 = function0;
                value$iv = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv10;
            }
            $this$cache$iv = (Function1)object2;
            Function1 function17 = $this$cache$iv;
            DesktopPlayerDialog desktopPlayerDialog = $visibleDialog;
            $this$cache$iv = $composer;
            invalid$iv11 = $composer.changed((Object)$togglePlayerDialog$delegate);
            it$iv10 = $this$cache$iv.rememberedValue();
            if (invalid$iv11 || it$iv10 == Composer.Companion.getEmpty()) {
                PlayerViewModel playerViewModel2;
                DesktopPlayerDialog desktopPlayerDialog2 = desktopPlayerDialog;
                function1 = function17;
                function0 = function011;
                bl = bl6;
                function02 = function010;
                bl2 = bl5;
                void var30_47 = v27;
                kFunction4 = function16;
                kFunction6 = function15;
                kFunction7 = function14;
                kFunction10 = function09;
                function04 = function08;
                kFunction8 = function07;
                kFunction9 = kFunction12;
                kFunction2 = function13;
                kFunction5 = function06;
                string2 = object16;
                playbackState2 = object15;
                playerUiState2 = object14;
                String string6 = string3;
                playbackState = playbackState3;
                playerUiState = playerUiState3;
                value$iv = playerViewModel;
                Function1 function18 = arg_0 -> PlayerScreen_desktopKt.PlayerScreen$lambda$84$0$13$0($togglePlayerDialog$delegate, arg_0);
                playerViewModel = value$iv;
                playerUiState3 = playerUiState;
                playbackState3 = playbackState;
                string3 = string6;
                object14 = playerUiState2;
                object15 = playbackState2;
                object16 = string2;
                function06 = kFunction5;
                function13 = kFunction2;
                kFunction12 = kFunction9;
                function07 = kFunction8;
                function08 = function04;
                function09 = kFunction10;
                function14 = kFunction7;
                function15 = kFunction6;
                function16 = kFunction4;
                v27 = var30_47;
                bl4 = false;
                bl5 = bl2;
                function010 = function02;
                bl6 = bl;
                function011 = function0;
                function17 = function1;
                desktopPlayerDialog = desktopPlayerDialog2;
                value$iv = function18;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = playerViewModel2;
            } else {
                object = it$iv10;
            }
            Function1 function19 = (Function1)object;
            PlayerScreen_desktopKt.PlayerOverlayContent((DesktopCastUi)((Object)playerViewModel), playerUiState3, playbackState3, string3, (Function0<Unit>)object14, (Function0<Unit>)object15, (Function1<? super Long, Unit>)object16, (Function0<Unit>)function06, (Function1<? super Float, Unit>)function13, (Function1<? super String, Unit>)kFunction12, (Function0<Unit>)function07, (Function0<Unit>)function08, (Function0<Unit>)function09, (Function1<? super ResolvedServer, Unit>)function14, (Function1<? super String, Unit>)function15, (Function1<? super Integer, Unit>)function16, (boolean)v27, bl4, bl5, (Function0<Unit>)function010, bl6, (Function0<Unit>)function011, (Function1<? super Function0<Unit>, Unit>)function17, desktopPlayerDialog, (Function1<? super DesktopPlayerDialog, Unit>)function19, (Function1<? super DesktopPlayerDialog, Unit>)$dismissPlayerDialog, $snackbarHostState, (Function0<Unit>)$safeNavigateBack, (Function1<? super Integer, Unit>)((Function1)function05), function12, $bufferingVisible, $visibleSeekFeedback, (Composer)$composer, PlayerUiState.$stable << 3, 0x30C00000, 1769856, 0, 0, 0);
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
    @FunctionKeyMeta(key=-1748523749, startOffset=36803, endOffset=38891)
    private static final Unit PlayerScreen$lambda$84(PlayerViewModel $viewModel, DesktopCastUi $castUi, Function1 $onAnime4KSelected, boolean $showLoading, boolean $isFullscreen, Function0 $onToggleFullscreen, DesktopPlayerDialog $visibleDialog, State $togglePlayerDialog$delegate, Function1 $dismissPlayerDialog, SnackbarHostState $snackbarHostState, Function0 $safeNavigateBack, boolean $bufferingVisible, DesktopSeekFeedback $visibleSeekFeedback, State $uiState$delegate, State $playbackState$delegate, State $effectiveAnime4KQuality$delegate, State $seekTo$delegate, State $seekBy$delegate, MutableState $controlsVisible$delegate, MutableState $controlsInteractionVersion$delegate, MutableState $dismissControlMenu$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var3_3;
            void var2_2;
            void var1_1;
            PlayerViewModel playerViewModel;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1748523749, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen.<anonymous> (PlayerScreen.desktop.kt:824)");
            }
            KawaiiThemeKt.KawaiiTheme((Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-763264483, (boolean)true, (arg_0, arg_1) -> PlayerScreen_desktopKt.PlayerScreen$lambda$84$0(playerViewModel, (DesktopCastUi)var1_1, (Function1)var2_2, (boolean)var3_3, $isFullscreen, $onToggleFullscreen, $visibleDialog, $togglePlayerDialog$delegate, $dismissPlayerDialog, $snackbarHostState, $safeNavigateBack, $bufferingVisible, $visibleSeekFeedback, $uiState$delegate, $playbackState$delegate, $effectiveAnime4KQuality$delegate, $seekTo$delegate, $seekBy$delegate, $controlsVisible$delegate, $controlsInteractionVersion$delegate, $dismissControlMenu$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$85$0(MutableState $controlsVisible$delegate) {
        MutableState mutableState = $controlsVisible$delegate;
        PlayerScreen_desktopKt.PlayerScreen$lambda$46((MutableState<Boolean>)mutableState, !PlayerScreen_desktopKt.PlayerScreen$lambda$45((MutableState<Boolean>)mutableState));
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$94$0$1$0$0$0$1$0(State $currentToggleControls$delegate) {
        PlayerScreen_desktopKt.PlayerScreen$lambda$86((State<? extends Function0<Unit>>)$currentToggleControls$delegate).invoke();
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$94$0$1$0$0$0$2$11$0(State $currentToggleControls$delegate) {
        PlayerScreen_desktopKt.PlayerScreen$lambda$86((State<? extends Function0<Unit>>)$currentToggleControls$delegate).invoke();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$94$0$1$0$0$0$2$12$0(MutableState $dismissControlMenu$delegate, Function0 it) {
        void var1_1;
        PlayerScreen_desktopKt.PlayerScreen$lambda$34((MutableState<Function0<Unit>>)$dismissControlMenu$delegate, (Function0<Unit>)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$94$0$1$0$0$0$2$13$0(State $togglePlayerDialog$delegate, DesktopPlayerDialog it) {
        void var1_1;
        State state2;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        PlayerScreen_desktopKt.PlayerScreen$lambda$74((State<? extends Function1<? super DesktopPlayerDialog, Boolean>>)state2).invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1148521376, startOffset=43935, endOffset=47459)
    private static final Unit PlayerScreen$lambda$94$0$1$0$0$0(State $currentToggleControls$delegate, State $currentUiState, State $currentPlaybackState, PlayerViewModel $viewModel, State $currentBufferingVisible, State $currentSeekFeedback, State $currentControlsVisible, State $currentIsFullscreen, State $currentDialog, Function1 $onAnime4KSelected, Function0 $onToggleFullscreen, State $togglePlayerDialog$delegate, Function1 $dismissPlayerDialog, SnackbarHostState $snackbarHostState, Function0 $safeNavigateBack, State $currentCastUi$delegate, State $currentEffectiveAnime4KQuality$delegate, State $seekTo$delegate, State $seekBy$delegate, MutableState $dismissControlMenu$delegate, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            Object object;
            Object object2;
            Function1 function1;
            boolean bl;
            Function0 function0;
            Object object3;
            Function0 function02;
            DesktopCastUi desktopCastUi;
            PlayerUiState playerUiState;
            PlaybackState playbackState;
            String string2;
            Function0 function03;
            Function0 function04;
            Function1<Long, Unit> function12;
            Function0 function05;
            Function1 function13;
            Function1 function14;
            Function0 function06;
            Function0 function07;
            Function0 function08;
            Function1 function15;
            Function1 function16;
            Function1 function17;
            boolean bl2;
            Object object4;
            KFunction value$iv;
            KFunction $this$cache$iv;
            KFunction kFunction;
            Object object5;
            void $this$cache$iv2;
            KFunction kFunction2;
            Object object6;
            void $this$cache$iv3;
            KFunction kFunction3;
            Object object7;
            void $this$cache$iv4;
            KFunction kFunction4;
            Object object8;
            KFunction value$iv2;
            void $this$cache$iv5;
            KFunction kFunction5;
            Object object9;
            void $this$cache$iv6;
            KFunction kFunction6;
            Object object10;
            void $this$cache$iv7;
            KFunction kFunction7;
            Object object11;
            void $this$cache$iv8;
            KFunction kFunction8;
            Object object12;
            void $this$cache$iv9;
            Object object13;
            KFunction kFunction9;
            Object object14;
            KFunction value$iv3;
            void $this$cache$iv10;
            PlaybackState playbackState2;
            PlayerUiState playerUiState2;
            Composer measurePolicy$iv$iv;
            void modifier$iv$iv;
            void modifier$iv;
            Object object15;
            MutableInteractionSource mutableInteractionSource;
            MutableInteractionSource value$iv4;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1148521376, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:973)");
            }
            Modifier $changed2 = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.003f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            Composer $this$cache$iv11 = $composer;
            Object it$iv = $this$cache$iv11.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv4 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv11.updateRememberedValue((Object)value$iv4);
                mutableInteractionSource = value$iv4;
            } else {
                mutableInteractionSource = value$iv4;
            }
            value$iv4 = mutableInteractionSource;
            Modifier modifier = $changed2;
            MutableInteractionSource mutableInteractionSource2 = value$iv4;
            Object v3 = null;
            boolean bl3 = false;
            Object v5 = null;
            Object v6 = null;
            $this$cache$iv11 = $composer;
            boolean invalid$iv = $composer.changed((Object)$currentToggleControls$delegate);
            it$iv = $this$cache$iv11.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                MutableInteractionSource mutableInteractionSource3 = mutableInteractionSource2;
                Modifier modifier2 = modifier;
                Function0 function09 = () -> PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$1$0$0$0$1$0($currentToggleControls$delegate);
                modifier = modifier2;
                mutableInteractionSource2 = mutableInteractionSource3;
                v3 = null;
                bl3 = false;
                v5 = null;
                v6 = null;
                Function0 value$iv5 = function09;
                $this$cache$iv11.updateRememberedValue((Object)value$iv5);
                object15 = value$iv5;
            } else {
                object15 = it$iv;
            }
            it$iv = (Function0)object15;
            Modifier value$iv5 = ClickableKt.clickable-O2vRcR0$default((Modifier)modifier, (MutableInteractionSource)mutableInteractionSource2, v3, (boolean)bl3, v5, v6, (Function0)it$iv, (int)28, null);
            Composer $composer$iv = $composer;
            it$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)it$iv, (boolean)false);
            $composer = modifier$iv;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Object object16 = ComposeUiNode.Companion.getConstructor();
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
            DesktopCastUi desktopCastUi2 = PlayerScreen_desktopKt.PlayerScreen$lambda$21((State<DesktopCastUi>)$currentCastUi$delegate);
            playerUiState2 = (PlayerUiState)playerUiState2.getValue();
            playbackState2 = (PlaybackState)playbackState2.getValue();
            String string3 = PlayerScreen_desktopKt.PlayerScreen$lambda$5((State<String>)$currentEffectiveAnime4KQuality$delegate);
            measurePolicy$iv$iv = $composer;
            boolean invalid$iv22 = $composer.changedInstance((Object)$viewModel);
            Object it$iv2 = $this$cache$iv10.rememberedValue();
            if (invalid$iv22 || it$iv2 == Composer.Companion.getEmpty()) {
                value$iv3 = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).playOrReplay();
                    }
                };
                $this$cache$iv10.updateRememberedValue((Object)value$iv3);
                object14 = value$iv3;
            } else {
                object14 = it$iv2;
            }
            KFunction kFunction10 = kFunction9 = (KFunction)object14;
            Composer invalid$iv22 = $composer;
            boolean invalid$iv3 = $composer.changedInstance((Object)$viewModel);
            Object it$iv3 = $this$cache$iv.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                KFunction value$iv6 = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).pause();
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv6);
                object13 = value$iv6;
            } else {
                object13 = it$iv3;
            }
            Function1<Long, Unit> function18 = (Function1<Long, Unit>)object13;
            kFunction9 = function18;
            function18 = PlayerScreen_desktopKt.PlayerScreen$lambda$70((State<? extends Function1<? super Long, Unit>>)$seekTo$delegate);
            Function1<Long, Unit> function19 = PlayerScreen_desktopKt.PlayerScreen$lambda$72((State<? extends Function1<? super Long, Unit>>)$seekBy$delegate);
            boolean bl4 = (Boolean)$currentBufferingVisible.getValue();
            object16 = (DesktopSeekFeedback)$currentSeekFeedback.getValue();
            value$iv3 = $composer;
            boolean invalid$iv322 = $composer.changedInstance((Object)$viewModel);
            Object it$iv4 = $this$cache$iv9.rememberedValue();
            if (invalid$iv322 || it$iv4 == Composer.Companion.getEmpty()) {
                KFunction value$iv7 = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).toggleControlsLock();
                    }
                };
                $this$cache$iv9.updateRememberedValue((Object)value$iv7);
                object12 = value$iv7;
            } else {
                object12 = it$iv4;
            }
            KFunction kFunction11 = kFunction8 = (KFunction)object12;
            Composer invalid$iv322 = $composer;
            boolean invalid$iv42 = $composer.changedInstance((Object)$viewModel);
            Object it$iv5 = $this$cache$iv8.rememberedValue();
            if (invalid$iv42 || it$iv5 == Composer.Companion.getEmpty()) {
                KFunction value$iv8 = (KFunction)new Function1<Float, Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(float p0) {
                        void var1_1;
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).setPlaybackSpeed((float)var1_1);
                    }
                };
                $this$cache$iv8.updateRememberedValue((Object)value$iv8);
                object11 = value$iv8;
            } else {
                object11 = it$iv5;
            }
            kFunction8 = kFunction7 = (KFunction)object11;
            Composer invalid$iv42 = $composer;
            boolean invalid$iv52 = $composer.changedInstance((Object)$viewModel);
            Object it$iv6 = $this$cache$iv7.rememberedValue();
            if (invalid$iv52 || it$iv6 == Composer.Companion.getEmpty()) {
                KFunction value$iv9 = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).retryAll();
                    }
                };
                $this$cache$iv7.updateRememberedValue((Object)value$iv9);
                object10 = value$iv9;
            } else {
                object10 = it$iv6;
            }
            kFunction7 = kFunction6 = (KFunction)object10;
            Composer invalid$iv52 = $composer;
            boolean invalid$iv62 = $composer.changedInstance((Object)$viewModel);
            Object it$iv7 = $this$cache$iv6.rememberedValue();
            if (invalid$iv62 || it$iv7 == Composer.Companion.getEmpty()) {
                KFunction value$iv10 = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).dismissError();
                    }
                };
                $this$cache$iv6.updateRememberedValue((Object)value$iv10);
                object9 = value$iv10;
            } else {
                object9 = it$iv7;
            }
            kFunction6 = kFunction5 = (KFunction)object9;
            Composer invalid$iv62 = $composer;
            boolean invalid$iv72 = $composer.changedInstance((Object)$viewModel);
            Object it$iv8 = $this$cache$iv5.rememberedValue();
            if (invalid$iv72 || it$iv8 == Composer.Companion.getEmpty()) {
                value$iv2 = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).cancelCountdown();
                    }
                };
                $this$cache$iv5.updateRememberedValue((Object)value$iv2);
                object8 = value$iv2;
            } else {
                object8 = it$iv8;
            }
            kFunction5 = kFunction4 = (KFunction)object8;
            Composer invalid$iv72 = $composer;
            boolean invalid$iv82 = $composer.changedInstance((Object)$viewModel);
            Object it$iv9 = $this$cache$iv4.rememberedValue();
            if (invalid$iv82 || it$iv9 == Composer.Companion.getEmpty()) {
                value$iv2 = (KFunction)new Function1<ResolvedServer, Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(ResolvedServer p0) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).switchToServer((ResolvedServer)var1_1);
                    }
                };
                $this$cache$iv4.updateRememberedValue((Object)value$iv2);
                object7 = value$iv2;
            } else {
                object7 = it$iv9;
            }
            kFunction4 = kFunction3 = (KFunction)object7;
            Composer invalid$iv82 = $composer;
            boolean invalid$iv92 = $composer.changedInstance((Object)$viewModel);
            Object it$iv10 = $this$cache$iv3.rememberedValue();
            if (invalid$iv92 || it$iv10 == Composer.Companion.getEmpty()) {
                KFunction value$iv11 = (KFunction)new Function1<String, Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(String p0) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).changeLanguage((String)var1_1);
                    }
                };
                $this$cache$iv3.updateRememberedValue((Object)value$iv11);
                object6 = value$iv11;
            } else {
                object6 = it$iv10;
            }
            kFunction3 = kFunction2 = (KFunction)object6;
            Composer invalid$iv92 = $composer;
            boolean invalid$iv10 = $composer.changedInstance((Object)$viewModel);
            Object it$iv11 = $this$cache$iv2.rememberedValue();
            if (invalid$iv10 || it$iv11 == Composer.Companion.getEmpty()) {
                KFunction value$iv12 = (KFunction)new Function1<Integer, Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(int p0) {
                        void var1_1;
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).spendPointForTargetEpisode((int)var1_1);
                    }
                };
                $this$cache$iv2.updateRememberedValue((Object)value$iv12);
                object5 = value$iv12;
            } else {
                object5 = it$iv11;
            }
            kFunction2 = kFunction = (KFunction)object5;
            boolean bl5 = (Boolean)$currentControlsVisible.getValue();
            boolean bl6 = (Boolean)$currentIsFullscreen.getValue();
            DesktopPlayerDialog desktopPlayerDialog = (DesktopPlayerDialog)$currentDialog.getValue();
            it$iv11 = $composer;
            boolean invalid$iv11 = $composer.changedInstance((Object)$viewModel);
            Object it$iv12 = $this$cache$iv.rememberedValue();
            if (invalid$iv11 || it$iv12 == Composer.Companion.getEmpty()) {
                void var3_3;
                value$iv = (KFunction)new Function1<Integer, Unit>((PlayerViewModel)var3_3){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(int p0) {
                        void var1_1;
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).requestEpisodeChangeTarget((int)var1_1);
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv12;
            }
            KFunction kFunction12 = $this$cache$iv = (KFunction)object4;
            DesktopCastUi desktopCastUi3 = desktopCastUi2;
            PlayerUiState playerUiState3 = playerUiState2;
            PlaybackState playbackState3 = playbackState2;
            String string4 = string3;
            Function0 function010 = (Function0)kFunction10;
            Function0 function011 = (Function0)kFunction9;
            Function1<Long, Unit> function110 = function18;
            Function0 function012 = (Function0)kFunction11;
            Function1 function111 = (Function1)kFunction8;
            Function1 function112 = $onAnime4KSelected;
            Function0 function013 = (Function0)kFunction7;
            Function0 function014 = (Function0)kFunction6;
            Function0 function015 = (Function0)kFunction5;
            Function1 function113 = (Function1)kFunction4;
            Function1 function114 = (Function1)kFunction3;
            Function1 function115 = (Function1)kFunction2;
            boolean bl7 = false;
            boolean bl8 = false;
            boolean bl9 = bl5;
            $this$cache$iv = $composer;
            invalid$iv11 = $composer.changed((Object)$currentToggleControls$delegate);
            it$iv12 = $this$cache$iv.rememberedValue();
            if (invalid$iv11 || it$iv12 == Composer.Companion.getEmpty()) {
                State state2;
                bl2 = bl9;
                function17 = function115;
                function16 = function114;
                function15 = function113;
                function08 = function015;
                function07 = function014;
                function06 = function013;
                function14 = function112;
                function13 = function111;
                function05 = function012;
                function12 = function110;
                function04 = function011;
                function03 = function010;
                string2 = string4;
                playbackState = playbackState3;
                playerUiState = playerUiState3;
                desktopCastUi = desktopCastUi3;
                function02 = () -> PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$1$0$0$0$2$11$0(state2);
                desktopCastUi3 = desktopCastUi;
                playerUiState3 = playerUiState;
                playbackState3 = playbackState;
                string4 = string2;
                function010 = function03;
                function011 = function04;
                function110 = function12;
                function012 = function05;
                function111 = function13;
                function112 = function14;
                function013 = function06;
                function014 = function07;
                function015 = function08;
                function113 = function15;
                function114 = function16;
                function115 = function17;
                bl7 = false;
                bl8 = false;
                bl9 = bl2;
                value$iv = function02;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv12;
            }
            $this$cache$iv = (Function0)object3;
            Function0 function016 = $this$cache$iv;
            boolean bl10 = bl6;
            Function0 function017 = $onToggleFullscreen;
            $this$cache$iv = $composer;
            it$iv12 = $this$cache$iv.rememberedValue();
            if (it$iv12 == Composer.Companion.getEmpty()) {
                function0 = function017;
                bl = bl10;
                function02 = function016;
                bl2 = bl9;
                function17 = function115;
                function16 = function114;
                function15 = function113;
                function08 = function015;
                function07 = function014;
                function06 = function013;
                function14 = function112;
                function13 = function111;
                function05 = function012;
                function12 = function110;
                function04 = function011;
                function03 = function010;
                string2 = string4;
                playbackState = playbackState3;
                playerUiState = playerUiState3;
                desktopCastUi = desktopCastUi3;
                function1 = arg_0 -> PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$1$0$0$0$2$12$0($dismissControlMenu$delegate, arg_0);
                desktopCastUi3 = desktopCastUi;
                playerUiState3 = playerUiState;
                playbackState3 = playbackState;
                string4 = string2;
                function010 = function03;
                function011 = function04;
                function110 = function12;
                function012 = function05;
                function111 = function13;
                function112 = function14;
                function013 = function06;
                function014 = function07;
                function015 = function08;
                function113 = function15;
                function114 = function16;
                function115 = function17;
                bl7 = false;
                bl8 = false;
                bl9 = bl2;
                function016 = function02;
                bl10 = bl;
                function017 = function0;
                value$iv = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv12;
            }
            $this$cache$iv = (Function1)object2;
            Function1 function116 = $this$cache$iv;
            DesktopPlayerDialog desktopPlayerDialog2 = desktopPlayerDialog;
            $this$cache$iv = $composer;
            invalid$iv11 = $composer.changed((Object)$togglePlayerDialog$delegate);
            it$iv12 = $this$cache$iv.rememberedValue();
            if (invalid$iv11 || it$iv12 == Composer.Companion.getEmpty()) {
                DesktopPlayerDialog desktopPlayerDialog3 = desktopPlayerDialog2;
                function1 = function116;
                function0 = function017;
                bl = bl10;
                function02 = function016;
                bl2 = bl9;
                function17 = function115;
                function16 = function114;
                function15 = function113;
                function08 = function015;
                function07 = function014;
                function06 = function013;
                function14 = function112;
                function13 = function111;
                function05 = function012;
                function12 = function110;
                function04 = function011;
                function03 = function010;
                string2 = string4;
                playbackState = playbackState3;
                playerUiState = playerUiState3;
                desktopCastUi = desktopCastUi3;
                Function1 function117 = arg_0 -> PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$1$0$0$0$2$13$0($togglePlayerDialog$delegate, arg_0);
                desktopCastUi3 = desktopCastUi;
                playerUiState3 = playerUiState;
                playbackState3 = playbackState;
                string4 = string2;
                function010 = function03;
                function011 = function04;
                function110 = function12;
                function012 = function05;
                function111 = function13;
                function112 = function14;
                function013 = function06;
                function014 = function07;
                function015 = function08;
                function113 = function15;
                function114 = function16;
                function115 = function17;
                bl7 = false;
                bl8 = false;
                bl9 = bl2;
                function016 = function02;
                bl10 = bl;
                function017 = function0;
                function116 = function1;
                desktopPlayerDialog2 = desktopPlayerDialog3;
                value$iv = function117;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv12;
            }
            Function1 function118 = (Function1)object;
            PlayerScreen_desktopKt.PlayerOverlayContent(desktopCastUi3, playerUiState3, playbackState3, string4, (Function0<Unit>)function010, (Function0<Unit>)function011, function110, (Function0<Unit>)function012, (Function1<? super Float, Unit>)function111, (Function1<? super String, Unit>)function112, (Function0<Unit>)function013, (Function0<Unit>)function014, (Function0<Unit>)function015, (Function1<? super ResolvedServer, Unit>)function113, (Function1<? super String, Unit>)function114, (Function1<? super Integer, Unit>)function115, bl7, bl8, bl9, (Function0<Unit>)function016, bl10, (Function0<Unit>)function017, (Function1<? super Function0<Unit>, Unit>)function116, desktopPlayerDialog2, (Function1<? super DesktopPlayerDialog, Unit>)function118, (Function1<? super DesktopPlayerDialog, Unit>)$dismissPlayerDialog, $snackbarHostState, (Function0<Unit>)$safeNavigateBack, (Function1<? super Integer, Unit>)((Function1)kFunction12), function19, bl4, (DesktopSeekFeedback)object16, $composer, PlayerUiState.$stable << 3, 0xD80000, 1769856, 0, 0, 0);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var20_26;
            var20_26.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-414134434, startOffset=43893, endOffset=47485)
    private static final Unit PlayerScreen$lambda$94$0$1$0$0(State $currentToggleControls$delegate, State $currentUiState, State $currentPlaybackState, PlayerViewModel $viewModel, State $currentBufferingVisible, State $currentSeekFeedback, State $currentControlsVisible, State $currentIsFullscreen, State $currentDialog, Function1 $onAnime4KSelected, Function0 $onToggleFullscreen, State $togglePlayerDialog$delegate, Function1 $dismissPlayerDialog, SnackbarHostState $snackbarHostState, Function0 $safeNavigateBack, State $currentCastUi$delegate, State $currentEffectiveAnime4KQuality$delegate, State $seekTo$delegate, State $seekBy$delegate, MutableState $dismissControlMenu$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var3_3;
            void var2_2;
            void var1_1;
            State state2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-414134434, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:972)");
            }
            KawaiiThemeKt.KawaiiTheme((Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1148521376, (boolean)true, (arg_0, arg_1) -> PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$1$0$0$0(state2, (State)var1_1, (State)var2_2, (PlayerViewModel)var3_3, $currentBufferingVisible, $currentSeekFeedback, $currentControlsVisible, $currentIsFullscreen, $currentDialog, $onAnime4KSelected, $onToggleFullscreen, $togglePlayerDialog$delegate, $dismissPlayerDialog, $snackbarHostState, $safeNavigateBack, $currentCastUi$delegate, $currentEffectiveAnime4KQuality$delegate, $seekTo$delegate, $seekBy$delegate, $dismissControlMenu$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$94$0$2$0$0$0$0$11$0() {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$94$0$2$0$0$0$0$12$0(MutableState $dismissControlMenu$delegate, Function0 it) {
        void var1_1;
        PlayerScreen_desktopKt.PlayerScreen$lambda$34((MutableState<Function0<Unit>>)$dismissControlMenu$delegate, (Function0<Unit>)var1_1);
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$94$0$2$0$0$0$0$13$0(DesktopPlayerDialog it) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$94$0$2$0$0$0$0$14$0(DesktopPlayerDialog it) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1935721431, startOffset=48318, endOffset=50830)
    private static final Unit PlayerScreen$lambda$94$0$2$0$0$0$0(State $currentUiState, State $currentPlaybackState, PlayerViewModel $viewModel, Function1 $onAnime4KSelected, boolean $isTransitioning, State $currentIsFullscreen, Function0 $onToggleFullscreen, SnackbarHostState $snackbarHostState, Function0 $safeNavigateBack, State $currentCastUi$delegate, State $currentEffectiveAnime4KQuality$delegate, MutableState $dismissControlMenu$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Object object;
            State state2;
            Object object2;
            Function1 function1;
            Object object3;
            Function1 function12;
            Object object4;
            Function1 function13;
            Function0 function0;
            Object object5;
            Function0 function02;
            boolean bl;
            Object object6;
            KFunction kFunction;
            Object object7;
            KFunction kFunction2;
            Object object8;
            KFunction kFunction3;
            Object object9;
            KFunction kFunction4;
            Object object10;
            KFunction kFunction5;
            Object object11;
            KFunction kFunction6;
            void var3_31;
            Object object12;
            KFunction kFunction7;
            Object object13;
            KFunction kFunction8;
            Object object14;
            KFunction kFunction9;
            Object object15;
            KFunction kFunction10;
            Object object16;
            KFunction kFunction11;
            PlaybackState playbackState;
            State $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1935721431, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1043)");
            }
            DesktopCastUi desktopCastUi = PlayerScreen_desktopKt.PlayerScreen$lambda$21((State<DesktopCastUi>)$currentCastUi$delegate);
            Object object17 = (PlayerUiState)$currentUiState.getValue();
            PlaybackState playbackState2 = (PlaybackState)$currentPlaybackState.getValue();
            String string2 = PlayerScreen_desktopKt.PlayerScreen$lambda$5((State<String>)$currentEffectiveAnime4KQuality$delegate);
            $currentUiState = $composer;
            boolean invalid$iv2 = $composer.changedInstance((Object)$viewModel);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                String string3 = string2;
                playbackState = playbackState2;
                it$iv = object17;
                DesktopCastUi invalid$iv2 = desktopCastUi;
                kFunction11 = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).playOrReplay();
                    }
                };
                desktopCastUi = invalid$iv2;
                object17 = it$iv;
                playbackState2 = playbackState;
                string2 = string3;
                KFunction value$iv = kFunction11;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object16 = value$iv;
            } else {
                object16 = it$iv;
            }
            $this$cache$iv = (KFunction)object16;
            Function0 function03 = (Function0)$this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv32 = $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv32 || it$iv == Composer.Companion.getEmpty()) {
                kFunction11 = function03;
                String string4 = string2;
                playbackState = playbackState2;
                it$iv = object17;
                DesktopCastUi invalid$iv32 = desktopCastUi;
                kFunction10 = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).pause();
                    }
                };
                desktopCastUi = invalid$iv32;
                object17 = it$iv;
                playbackState2 = playbackState;
                string2 = string4;
                function03 = kFunction11;
                KFunction value$iv = kFunction10;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object15 = value$iv;
            } else {
                object15 = it$iv;
            }
            $this$cache$iv = (KFunction)object15;
            Function0 function04 = (Function0)$this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv42 = $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv42 || it$iv == Composer.Companion.getEmpty()) {
                kFunction10 = function04;
                kFunction11 = function03;
                String string5 = string2;
                playbackState = playbackState2;
                it$iv = object17;
                DesktopCastUi invalid$iv42 = desktopCastUi;
                kFunction9 = (KFunction)new Function1<Long, Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(long p0) {
                        void var1_1;
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).seekTo((long)var1_1);
                    }
                };
                desktopCastUi = invalid$iv42;
                object17 = it$iv;
                playbackState2 = playbackState;
                string2 = string5;
                function03 = kFunction11;
                function04 = kFunction10;
                KFunction value$iv = kFunction9;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object14 = value$iv;
            } else {
                object14 = it$iv;
            }
            $this$cache$iv = (KFunction)object14;
            Function1 function14 = (Function1)$this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv52 = $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv52 || it$iv == Composer.Companion.getEmpty()) {
                kFunction9 = function14;
                kFunction10 = function04;
                kFunction11 = function03;
                String string6 = string2;
                playbackState = playbackState2;
                it$iv = object17;
                DesktopCastUi invalid$iv52 = desktopCastUi;
                kFunction8 = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).toggleControlsLock();
                    }
                };
                desktopCastUi = invalid$iv52;
                object17 = it$iv;
                playbackState2 = playbackState;
                string2 = string6;
                function03 = kFunction11;
                function04 = kFunction10;
                function14 = kFunction9;
                KFunction value$iv = kFunction8;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object13 = value$iv;
            } else {
                object13 = it$iv;
            }
            $this$cache$iv = (KFunction)object13;
            Function0 function05 = (Function0)$this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv62 = $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv62 || it$iv == Composer.Companion.getEmpty()) {
                kFunction8 = function05;
                kFunction9 = function14;
                kFunction10 = function04;
                kFunction11 = function03;
                String string7 = string2;
                playbackState = playbackState2;
                it$iv = object17;
                DesktopCastUi invalid$iv62 = desktopCastUi;
                kFunction7 = (KFunction)new Function1<Float, Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(float p0) {
                        void var1_1;
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).setPlaybackSpeed((float)var1_1);
                    }
                };
                desktopCastUi = invalid$iv62;
                object17 = it$iv;
                playbackState2 = playbackState;
                string2 = string7;
                function03 = kFunction11;
                function04 = kFunction10;
                function14 = kFunction9;
                function05 = kFunction8;
                KFunction value$iv = kFunction7;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object12 = value$iv;
            } else {
                object12 = it$iv;
            }
            $this$cache$iv = (KFunction)object12;
            Function1 function15 = (Function1)$this$cache$iv;
            void v14 = var3_31;
            $this$cache$iv = $composer;
            boolean invalid$iv72 = $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv72 || it$iv == Composer.Companion.getEmpty()) {
                var3_31 = v14;
                kFunction7 = function15;
                kFunction8 = function05;
                kFunction9 = function14;
                kFunction10 = function04;
                kFunction11 = function03;
                String string8 = string2;
                playbackState = playbackState2;
                it$iv = object17;
                DesktopCastUi invalid$iv72 = desktopCastUi;
                kFunction6 = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).retryAll();
                    }
                };
                desktopCastUi = invalid$iv72;
                object17 = it$iv;
                playbackState2 = playbackState;
                string2 = string8;
                function03 = kFunction11;
                function04 = kFunction10;
                function14 = kFunction9;
                function05 = kFunction8;
                function15 = kFunction7;
                v14 = var3_31;
                KFunction value$iv = kFunction6;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object11 = value$iv;
            } else {
                object11 = it$iv;
            }
            $this$cache$iv = (KFunction)object11;
            Function0 function06 = (Function0)$this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv82 = $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv82 || it$iv == Composer.Companion.getEmpty()) {
                kFunction6 = function06;
                var3_31 = v14;
                kFunction7 = function15;
                kFunction8 = function05;
                kFunction9 = function14;
                kFunction10 = function04;
                kFunction11 = function03;
                String string9 = string2;
                playbackState = playbackState2;
                it$iv = object17;
                DesktopCastUi invalid$iv82 = desktopCastUi;
                kFunction5 = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).dismissError();
                    }
                };
                desktopCastUi = invalid$iv82;
                object17 = it$iv;
                playbackState2 = playbackState;
                string2 = string9;
                function03 = kFunction11;
                function04 = kFunction10;
                function14 = kFunction9;
                function05 = kFunction8;
                function15 = kFunction7;
                v14 = var3_31;
                function06 = kFunction6;
                KFunction value$iv = kFunction5;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object10 = value$iv;
            } else {
                object10 = it$iv;
            }
            $this$cache$iv = (KFunction)object10;
            Function0 function07 = (Function0)$this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv92 = $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv92 || it$iv == Composer.Companion.getEmpty()) {
                kFunction5 = function07;
                kFunction6 = function06;
                var3_31 = v14;
                kFunction7 = function15;
                kFunction8 = function05;
                kFunction9 = function14;
                kFunction10 = function04;
                kFunction11 = function03;
                String string10 = string2;
                playbackState = playbackState2;
                it$iv = object17;
                DesktopCastUi invalid$iv92 = desktopCastUi;
                kFunction4 = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).cancelCountdown();
                    }
                };
                desktopCastUi = invalid$iv92;
                object17 = it$iv;
                playbackState2 = playbackState;
                string2 = string10;
                function03 = kFunction11;
                function04 = kFunction10;
                function14 = kFunction9;
                function05 = kFunction8;
                function15 = kFunction7;
                v14 = var3_31;
                function06 = kFunction6;
                function07 = kFunction5;
                KFunction value$iv = kFunction4;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object9 = value$iv;
            } else {
                object9 = it$iv;
            }
            $this$cache$iv = (KFunction)object9;
            Function0 function08 = (Function0)$this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv102 = $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv102 || it$iv == Composer.Companion.getEmpty()) {
                kFunction4 = function08;
                kFunction5 = function07;
                kFunction6 = function06;
                var3_31 = v14;
                kFunction7 = function15;
                kFunction8 = function05;
                kFunction9 = function14;
                kFunction10 = function04;
                kFunction11 = function03;
                String string11 = string2;
                playbackState = playbackState2;
                it$iv = object17;
                DesktopCastUi invalid$iv102 = desktopCastUi;
                kFunction3 = (KFunction)new Function1<ResolvedServer, Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(ResolvedServer p0) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).switchToServer((ResolvedServer)var1_1);
                    }
                };
                desktopCastUi = invalid$iv102;
                object17 = it$iv;
                playbackState2 = playbackState;
                string2 = string11;
                function03 = kFunction11;
                function04 = kFunction10;
                function14 = kFunction9;
                function05 = kFunction8;
                function15 = kFunction7;
                v14 = var3_31;
                function06 = kFunction6;
                function07 = kFunction5;
                function08 = kFunction4;
                KFunction value$iv = kFunction3;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object8 = value$iv;
            } else {
                object8 = it$iv;
            }
            $this$cache$iv = (KFunction)object8;
            Function1 function16 = (Function1)$this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv112 = $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv112 || it$iv == Composer.Companion.getEmpty()) {
                kFunction3 = function16;
                kFunction4 = function08;
                kFunction5 = function07;
                kFunction6 = function06;
                var3_31 = v14;
                kFunction7 = function15;
                kFunction8 = function05;
                kFunction9 = function14;
                kFunction10 = function04;
                kFunction11 = function03;
                String string12 = string2;
                playbackState = playbackState2;
                it$iv = object17;
                DesktopCastUi invalid$iv112 = desktopCastUi;
                kFunction2 = (KFunction)new Function1<String, Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(String p0) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).changeLanguage((String)var1_1);
                    }
                };
                desktopCastUi = invalid$iv112;
                object17 = it$iv;
                playbackState2 = playbackState;
                string2 = string12;
                function03 = kFunction11;
                function04 = kFunction10;
                function14 = kFunction9;
                function05 = kFunction8;
                function15 = kFunction7;
                v14 = var3_31;
                function06 = kFunction6;
                function07 = kFunction5;
                function08 = kFunction4;
                function16 = kFunction3;
                KFunction value$iv = kFunction2;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object7 = value$iv;
            } else {
                object7 = it$iv;
            }
            $this$cache$iv = (KFunction)object7;
            Function1 function17 = (Function1)$this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv122 = $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv122 || it$iv == Composer.Companion.getEmpty()) {
                kFunction2 = function17;
                kFunction3 = function16;
                kFunction4 = function08;
                kFunction5 = function07;
                kFunction6 = function06;
                var3_31 = v14;
                kFunction7 = function15;
                kFunction8 = function05;
                kFunction9 = function14;
                kFunction10 = function04;
                kFunction11 = function03;
                String string13 = string2;
                playbackState = playbackState2;
                it$iv = object17;
                DesktopCastUi invalid$iv122 = desktopCastUi;
                kFunction = (KFunction)new Function1<Integer, Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(int p0) {
                        void var1_1;
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).spendPointForTargetEpisode((int)var1_1);
                    }
                };
                desktopCastUi = invalid$iv122;
                object17 = it$iv;
                playbackState2 = playbackState;
                string2 = string13;
                function03 = kFunction11;
                function04 = kFunction10;
                function14 = kFunction9;
                function05 = kFunction8;
                function15 = kFunction7;
                v14 = var3_31;
                function06 = kFunction6;
                function07 = kFunction5;
                function08 = kFunction4;
                function16 = kFunction3;
                function17 = kFunction2;
                KFunction value$iv = kFunction;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object6 = value$iv;
            } else {
                object6 = it$iv;
            }
            $this$cache$iv = (KFunction)object6;
            Function1 function18 = (Function1)$this$cache$iv;
            boolean bl2 = true;
            boolean bl3 = $isTransitioning;
            boolean bl4 = false;
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                bl = bl3;
                kFunction = function18;
                kFunction2 = function17;
                kFunction3 = function16;
                kFunction4 = function08;
                kFunction5 = function07;
                kFunction6 = function06;
                var3_31 = v14;
                kFunction7 = function15;
                kFunction8 = function05;
                kFunction9 = function14;
                kFunction10 = function04;
                kFunction11 = function03;
                String string14 = string2;
                playbackState = playbackState2;
                it$iv = object17;
                DesktopCastUi value$iv = desktopCastUi;
                function02 = PlayerScreen_desktopKt::PlayerScreen$lambda$94$0$2$0$0$0$0$11$0;
                desktopCastUi = value$iv;
                object17 = it$iv;
                playbackState2 = playbackState;
                string2 = string14;
                function03 = kFunction11;
                function04 = kFunction10;
                function14 = kFunction9;
                function05 = kFunction8;
                function15 = kFunction7;
                v14 = var3_31;
                function06 = kFunction6;
                function07 = kFunction5;
                function08 = kFunction4;
                function16 = kFunction3;
                function17 = kFunction2;
                function18 = kFunction;
                bl2 = true;
                bl3 = bl;
                bl4 = false;
                value$iv = function02;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object5 = value$iv;
            } else {
                object5 = it$iv;
            }
            $this$cache$iv = (Function0)object5;
            Function0 function09 = $this$cache$iv;
            boolean bl5 = (Boolean)$currentIsFullscreen.getValue();
            Function0 function010 = $onToggleFullscreen;
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                function0 = function010;
                boolean bl6 = bl5;
                function02 = function09;
                bl = bl3;
                kFunction = function18;
                kFunction2 = function17;
                kFunction3 = function16;
                kFunction4 = function08;
                kFunction5 = function07;
                kFunction6 = function06;
                var3_31 = v14;
                kFunction7 = function15;
                kFunction8 = function05;
                kFunction9 = function14;
                kFunction10 = function04;
                kFunction11 = function03;
                String string15 = string2;
                playbackState = playbackState2;
                it$iv = object17;
                DesktopCastUi value$iv = desktopCastUi;
                function13 = arg_0 -> PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$2$0$0$0$0$12$0($dismissControlMenu$delegate, arg_0);
                desktopCastUi = value$iv;
                object17 = it$iv;
                playbackState2 = playbackState;
                string2 = string15;
                function03 = kFunction11;
                function04 = kFunction10;
                function14 = kFunction9;
                function05 = kFunction8;
                function15 = kFunction7;
                v14 = var3_31;
                function06 = kFunction6;
                function07 = kFunction5;
                function08 = kFunction4;
                function16 = kFunction3;
                function17 = kFunction2;
                function18 = kFunction;
                bl2 = true;
                bl3 = bl;
                bl4 = false;
                function09 = function02;
                bl5 = bl6;
                function010 = function0;
                value$iv = function13;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv;
            }
            $this$cache$iv = (Function1)object4;
            Function1 function19 = $this$cache$iv;
            Object v36 = null;
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                function13 = function19;
                function0 = function010;
                boolean bl7 = bl5;
                function02 = function09;
                bl = bl3;
                kFunction = function18;
                kFunction2 = function17;
                kFunction3 = function16;
                kFunction4 = function08;
                kFunction5 = function07;
                kFunction6 = function06;
                var3_31 = v14;
                kFunction7 = function15;
                kFunction8 = function05;
                kFunction9 = function14;
                kFunction10 = function04;
                kFunction11 = function03;
                String string16 = string2;
                playbackState = playbackState2;
                it$iv = object17;
                DesktopCastUi value$iv = desktopCastUi;
                function12 = PlayerScreen_desktopKt::PlayerScreen$lambda$94$0$2$0$0$0$0$13$0;
                desktopCastUi = value$iv;
                object17 = it$iv;
                playbackState2 = playbackState;
                string2 = string16;
                function03 = kFunction11;
                function04 = kFunction10;
                function14 = kFunction9;
                function05 = kFunction8;
                function15 = kFunction7;
                v14 = var3_31;
                function06 = kFunction6;
                function07 = kFunction5;
                function08 = kFunction4;
                function16 = kFunction3;
                function17 = kFunction2;
                function18 = kFunction;
                bl2 = true;
                bl3 = bl;
                bl4 = false;
                function09 = function02;
                bl5 = bl7;
                function010 = function0;
                function19 = function13;
                v36 = null;
                value$iv = function12;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv;
            }
            $this$cache$iv = (Function1)object3;
            Function1 function110 = $this$cache$iv;
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                function12 = function110;
                function13 = function19;
                function0 = function010;
                boolean bl8 = bl5;
                function02 = function09;
                bl = bl3;
                kFunction = function18;
                kFunction2 = function17;
                kFunction3 = function16;
                kFunction4 = function08;
                kFunction5 = function07;
                kFunction6 = function06;
                var3_31 = v14;
                kFunction7 = function15;
                kFunction8 = function05;
                kFunction9 = function14;
                kFunction10 = function04;
                kFunction11 = function03;
                String string17 = string2;
                playbackState = playbackState2;
                it$iv = object17;
                DesktopCastUi value$iv = desktopCastUi;
                function1 = PlayerScreen_desktopKt::PlayerScreen$lambda$94$0$2$0$0$0$0$14$0;
                desktopCastUi = value$iv;
                object17 = it$iv;
                playbackState2 = playbackState;
                string2 = string17;
                function03 = kFunction11;
                function04 = kFunction10;
                function14 = kFunction9;
                function05 = kFunction8;
                function15 = kFunction7;
                v14 = var3_31;
                function06 = kFunction6;
                function07 = kFunction5;
                function08 = kFunction4;
                function16 = kFunction3;
                function17 = kFunction2;
                function18 = kFunction;
                bl2 = true;
                bl3 = bl;
                bl4 = false;
                function09 = function02;
                bl5 = bl8;
                function010 = function0;
                function19 = function13;
                v36 = null;
                function110 = function12;
                value$iv = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            $this$cache$iv = (Function1)object2;
            Function1 function111 = $this$cache$iv;
            SnackbarHostState snackbarHostState = $snackbarHostState;
            Function0 function011 = $safeNavigateBack;
            $this$cache$iv = $composer;
            boolean invalid$iv132 = $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv132 || it$iv == Composer.Companion.getEmpty()) {
                void var1_29;
                KFunction kFunction12;
                Function0 function012 = function011;
                SnackbarHostState snackbarHostState2 = snackbarHostState;
                function1 = function111;
                function12 = function110;
                function13 = function19;
                function0 = function010;
                boolean bl9 = bl5;
                function02 = function09;
                bl = bl3;
                kFunction = function18;
                kFunction2 = function17;
                kFunction3 = function16;
                kFunction4 = function08;
                kFunction5 = function07;
                kFunction6 = function06;
                var3_31 = v14;
                kFunction7 = function15;
                kFunction8 = function05;
                kFunction9 = function14;
                kFunction10 = function04;
                kFunction11 = function03;
                String string18 = string2;
                playbackState = playbackState2;
                it$iv = object17;
                DesktopCastUi invalid$iv132 = desktopCastUi;
                kFunction12 = (KFunction)new Function1<Integer, Unit>((PlayerViewModel)kFunction12){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(int p0) {
                        void var1_1;
                        ((PlayerViewModel)((Object)((CallableReference)this).receiver)).requestEpisodeChangeTarget((int)var1_1);
                    }
                };
                desktopCastUi = invalid$iv132;
                object17 = it$iv;
                playbackState2 = playbackState;
                string2 = string18;
                function03 = kFunction11;
                function04 = kFunction10;
                function14 = kFunction9;
                function05 = kFunction8;
                function15 = kFunction7;
                v14 = var3_31;
                function06 = kFunction6;
                function07 = kFunction5;
                function08 = kFunction4;
                function16 = kFunction3;
                function17 = kFunction2;
                function18 = kFunction;
                bl2 = true;
                bl3 = bl;
                bl4 = false;
                function09 = function02;
                bl5 = bl9;
                function010 = function0;
                function19 = function13;
                v36 = null;
                function110 = function12;
                function111 = function1;
                snackbarHostState = snackbarHostState2;
                function011 = function012;
                KFunction value$iv = kFunction12;
                state2.updateRememberedValue((Object)value$iv);
                object = var1_29;
            } else {
                object = it$iv;
            }
            state2 = (KFunction)object;
            PlayerScreen_desktopKt.PlayerOverlayContent(desktopCastUi, (PlayerUiState)object17, playbackState2, string2, (Function0<Unit>)function03, (Function0<Unit>)function04, (Function1<? super Long, Unit>)function14, (Function0<Unit>)function05, (Function1<? super Float, Unit>)function15, (Function1<? super String, Unit>)v14, (Function0<Unit>)function06, (Function0<Unit>)function07, (Function0<Unit>)function08, (Function1<? super ResolvedServer, Unit>)function16, (Function1<? super String, Unit>)function17, (Function1<? super Integer, Unit>)function18, bl2, bl3, bl4, (Function0<Unit>)function09, bl5, (Function0<Unit>)function010, (Function1<? super Function0<Unit>, Unit>)function19, v36, (Function1<? super DesktopPlayerDialog, Unit>)function110, (Function1<? super DesktopPlayerDialog, Unit>)function111, snackbarHostState, (Function0<Unit>)function011, (Function1<? super Integer, Unit>)((Function1)state2), null, false, null, $composer, PlayerUiState.$stable << 3, 907542528, 1797504, 0, 0x60000000, 1);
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
    @FunctionKeyMeta(key=-744274603, startOffset=48272, endOffset=50860)
    private static final Unit PlayerScreen$lambda$94$0$2$0$0$0(State $currentUiState, State $currentPlaybackState, PlayerViewModel $viewModel, Function1 $onAnime4KSelected, boolean $isTransitioning, State $currentIsFullscreen, Function0 $onToggleFullscreen, SnackbarHostState $snackbarHostState, Function0 $safeNavigateBack, State $currentCastUi$delegate, State $currentEffectiveAnime4KQuality$delegate, MutableState $dismissControlMenu$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var3_3;
            void var2_2;
            void var1_1;
            State state2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-744274603, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1042)");
            }
            KawaiiThemeKt.KawaiiTheme((Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1935721431, (boolean)true, (arg_0, arg_1) -> PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$2$0$0$0$0(state2, (State)var1_1, (PlayerViewModel)var2_2, (Function1)var3_3, $isTransitioning, $currentIsFullscreen, $onToggleFullscreen, $snackbarHostState, $safeNavigateBack, $currentCastUi$delegate, $currentEffectiveAnime4KQuality$delegate, $dismissControlMenu$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 6);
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
    private static final Unit PlayerScreen$lambda$94$0$4(AtomicBoolean $overlayClosingRef, Ref.BooleanRef $ownerIsActive, PlatformPlayer $platformPlayer, Window $mainWindow, boolean $isWindows, State $currentIsFullscreen, JWindow $controlsWindow, State $currentUiState, State $currentDialog, State $currentHasPlaybackStarted, AtomicReference $loadingWindowRef, State $currentCastUi$delegate, State $currentControlsVisible, State $currentBufferingVisible, State $currentSeekFeedback, State $currentShowLoading) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$syncOverlayBounds($overlayClosingRef, (Ref.BooleanRef)var1_1, (PlatformPlayer)var2_2, (Window)var3_3, $isWindows, (State<Boolean>)$currentIsFullscreen, $controlsWindow, (State<PlayerUiState>)$currentUiState, (State<? extends DesktopPlayerDialog>)$currentDialog, (State<Boolean>)$currentHasPlaybackStarted, $loadingWindowRef, (State<DesktopCastUi>)$currentCastUi$delegate, (State<Boolean>)$currentControlsVisible, (State<Boolean>)$currentBufferingVisible, (State<DesktopSeekFeedback>)$currentSeekFeedback, (State<Boolean>)$currentShowLoading);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final void PlayerScreen$lambda$94$0$5(AtomicBoolean $overlayClosingRef, Ref.BooleanRef $ownerIsActive, PlatformPlayer $platformPlayer, Window $mainWindow, boolean $isWindows, State $currentIsFullscreen, JWindow $controlsWindow, State $currentUiState, State $currentDialog, State $currentHasPlaybackStarted, AtomicReference $loadingWindowRef, State $currentCastUi$delegate, State $currentControlsVisible, State $currentBufferingVisible, State $currentSeekFeedback, State $currentShowLoading) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$syncOverlayBounds($overlayClosingRef, (Ref.BooleanRef)var1_1, (PlatformPlayer)var2_2, (Window)var3_3, $isWindows, (State<Boolean>)$currentIsFullscreen, $controlsWindow, (State<PlayerUiState>)$currentUiState, (State<? extends DesktopPlayerDialog>)$currentDialog, (State<Boolean>)$currentHasPlaybackStarted, $loadingWindowRef, (State<DesktopCastUi>)$currentCastUi$delegate, (State<Boolean>)$currentControlsVisible, (State<Boolean>)$currentBufferingVisible, (State<DesktopSeekFeedback>)$currentSeekFeedback, (State<Boolean>)$currentShowLoading);
    }

    /*
     * WARNING - void declaration
     */
    private static final DisposableEffectResult PlayerScreen$lambda$94$0(AtomicBoolean $overlayClosingRef, Window $playerWindow, AtomicReference $controlsWindowRef, AtomicReference $loadingWindowRef, AtomicReference $overlaySyncRef, CoroutineScope $coroutineScope, PlatformPlayer $platformPlayer, State $currentToggleControls$delegate, State $currentUiState, State $currentPlaybackState, PlayerViewModel $viewModel, State $currentBufferingVisible, State $currentSeekFeedback, State $currentControlsVisible, State $currentIsFullscreen, State $currentDialog, Function1 $onAnime4KSelected, Function0 $onToggleFullscreen, State $togglePlayerDialog$delegate, Function1 $dismissPlayerDialog, SnackbarHostState $snackbarHostState, Function0 $safeNavigateBack, State $currentCastUi$delegate, State $currentEffectiveAnime4KQuality$delegate, State $seekTo$delegate, State $seekBy$delegate, MutableState $dismissControlMenu$delegate, boolean $isTransitioning, boolean $isWindows, State $currentHasPlaybackStarted, State $currentShowLoading, Function0 $disposeOverlayWindows, DisposableEffectScope $this$DisposableEffect) {
        void var1_1;
        void var2_2;
        void var3_3;
        AtomicBoolean atomicBoolean;
        void $this$PlayerScreen_u24lambda_u2494_u240_u242_u240_u240;
        ComposePanel $this$PlayerScreen_u24lambda_u2494_u240_u242_u240;
        void $this$PlayerScreen_u24lambda_u2494_u240_u241_u240;
        TransparentClearPanel transparentClearPanel;
        void mainWindow;
        Intrinsics.checkNotNullParameter((Object)$this$DisposableEffect, (String)"$this$DisposableEffect");
        $overlayClosingRef.set(false);
        Ref.BooleanRef ownerIsActive = new Ref.BooleanRef();
        void v0 = mainWindow;
        new Ref.BooleanRef().element = !(v0 != null ? !v0.isActive() : false);
        @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016\u00a8\u0006\u000b"}, d2={"com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$24$1$TransparentClearPanel", "Ljavax/swing/JPanel;", "<init>", "()V", "isOptimizedDrawingEnabled", "", "update", "", "g", "Ljava/awt/Graphics;", "paint", "KawaiiAnimesKMP:composeApp"})
        public final class TransparentClearPanel
        extends JPanel {
            public TransparentClearPanel() {
                super(new BorderLayout());
                this.setOpaque(false);
                this.setBackground(new java.awt.Color(0, 0, 0, 0));
                this.setDoubleBuffered(false);
            }

            public final boolean isOptimizedDrawingEnabled() {
                return false;
            }

            /*
             * WARNING - void declaration
             */
            public final void update(Graphics g) {
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)g, (String)"g");
                this.paint((Graphics)var1_1);
            }

            /*
             * WARNING - void declaration
             */
            public final void paint(Graphics g) {
                Intrinsics.checkNotNullParameter((Object)g, (String)"g");
                Graphics graphics = g.create();
                Intrinsics.checkNotNull((Object)graphics, (String)"null cannot be cast to non-null type java.awt.Graphics2D");
                Graphics2D g2 = (Graphics2D)graphics;
                try {
                    void var2_2;
                    void var3_4;
                    Composite oldComposite = g2.getComposite();
                    java.awt.Shape oldClip = g2.getClip();
                    g2.setClip(null);
                    g2.setComposite(AlphaComposite.Clear);
                    g2.fillRect(0, 0, this.getWidth(), this.getHeight());
                    g2.setComposite(AlphaComposite.SrcOver);
                    g2.setClip((java.awt.Shape)var3_4);
                    super.paint(g2);
                    g2.setComposite((Composite)var2_2);
                }
                catch (Throwable throwable) {
                    void var1_1;
                    var1_1.dispose();
                    throw throwable;
                }
                g2.dispose();
            }
        }
        TransparentClearPanel transparentClearPanel2 = transparentClearPanel = new TransparentClearPanel();
        transparentClearPanel2 = new ComposePanel();
        ComposePanel composePanel = transparentClearPanel2;
        JPanel jPanel = transparentClearPanel;
        $this$PlayerScreen_u24lambda_u2494_u240_u241_u240.setOpaque(false);
        $this$PlayerScreen_u24lambda_u2494_u240_u241_u240.setBackground(new java.awt.Color(0, 0, 0, 0));
        $this$PlayerScreen_u24lambda_u2494_u240_u241_u240.setContent((Function2)ComposableLambdaKt.composableLambdaInstance((int)-414134434, (boolean)true, (arg_0, arg_1) -> PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$1$0$0($currentToggleControls$delegate, $currentUiState, $currentPlaybackState, $viewModel, $currentBufferingVisible, $currentSeekFeedback, $currentControlsVisible, $currentIsFullscreen, $currentDialog, $onAnime4KSelected, $onToggleFullscreen, $togglePlayerDialog$delegate, (Function1)$dismissPlayerDialog, $snackbarHostState, $safeNavigateBack, $currentCastUi$delegate, $currentEffectiveAnime4KQuality$delegate, (State)$seekTo$delegate, $seekBy$delegate, $dismissControlMenu$delegate, arg_0, arg_1)));
        jPanel.add((Component)transparentClearPanel2, "Center");
        JPanel controlsPanel2 = transparentClearPanel;
        $dismissPlayerDialog = controlsPanel2;
        controlsPanel2 = mainWindow;
        $seekTo$delegate = new JWindow((Window)((Object)controlsPanel2));
        JWindow jWindow = $seekTo$delegate;
        $seekTo$delegate.setBackground(new java.awt.Color(0, 0, 0, 0));
        jWindow.setFocusableWindowState(false);
        TransparentClearPanel transparentClearPanel3 = controlsPanel2;
        jWindow.setAlwaysOnTop(transparentClearPanel3 != null ? ((Window)((Object)transparentClearPanel3)).isAlwaysOnTop() : false);
        jWindow.setContentPane((Container)$dismissPlayerDialog);
        Object controlsWindow = $seekTo$delegate;
        $controlsWindowRef.set(controlsWindow);
        $controlsWindowRef = new JWindow((Window)mainWindow);
        JWindow $this$PlayerScreen_u24lambda_u2494_u240_u242 = $controlsWindowRef;
        ((Window)$controlsWindowRef).setBackground(java.awt.Color.BLACK);
        $this$PlayerScreen_u24lambda_u2494_u240_u242.setFocusableWindowState(false);
        void v2 = mainWindow;
        $this$PlayerScreen_u24lambda_u2494_u240_u242.setAlwaysOnTop(v2 != null ? v2.isAlwaysOnTop() : false);
        controlsPanel2 = jPanel = new JPanel(new BorderLayout());
        $dismissPlayerDialog = $this$PlayerScreen_u24lambda_u2494_u240_u242;
        $this$PlayerScreen_u24lambda_u2494_u240_u242_u240.setOpaque(true);
        $this$PlayerScreen_u24lambda_u2494_u240_u242_u240.setBackground(java.awt.Color.BLACK);
        void v3 = $this$PlayerScreen_u24lambda_u2494_u240_u242_u240;
        $this$PlayerScreen_u24lambda_u2494_u240_u242_u240 = new ComposePanel();
        $seekTo$delegate = $this$PlayerScreen_u24lambda_u2494_u240_u242_u240;
        jWindow = v3;
        $this$PlayerScreen_u24lambda_u2494_u240_u242_u240_u240.setOpaque(true);
        $this$PlayerScreen_u24lambda_u2494_u240_u242_u240_u240.setBackground(java.awt.Color.BLACK);
        $this$PlayerScreen_u24lambda_u2494_u240_u242_u240_u240.setContent((Function2)ComposableLambdaKt.composableLambdaInstance((int)-744274603, (boolean)true, (arg_0, arg_1) -> PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$2$0$0$0($currentUiState, $currentPlaybackState, $viewModel, $onAnime4KSelected, $isTransitioning, $currentIsFullscreen, $onToggleFullscreen, $snackbarHostState, $safeNavigateBack, $currentCastUi$delegate, $currentEffectiveAnime4KQuality$delegate, $dismissControlMenu$delegate, arg_0, arg_1)));
        jWindow.add((Component)$this$PlayerScreen_u24lambda_u2494_u240_u242_u240, "Center");
        ((JWindow)$dismissPlayerDialog).setContentPane(jPanel);
        Serializable loadingWindow2 = $controlsWindowRef;
        $loadingWindowRef.set(loadingWindow2);
        Function0 syncOverlayAction = () -> PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$4($overlayClosingRef, ownerIsActive, $platformPlayer, (Window)mainWindow, $isWindows, $currentIsFullscreen, (JWindow)controlsWindow, $currentUiState, $currentDialog, $currentHasPlaybackStarted, $loadingWindowRef, $currentCastUi$delegate, $currentControlsVisible, $currentBufferingVisible, $currentSeekFeedback, $currentShowLoading);
        $overlaySyncRef.set(syncOverlayAction);
        Job job2 = BuildersKt.launch$default((CoroutineScope)$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>($overlayClosingRef, ownerIsActive, $platformPlayer, (Window)mainWindow, $isWindows, (State<Boolean>)$currentIsFullscreen, (JWindow)controlsWindow, (State<PlayerUiState>)$currentUiState, (State<? extends DesktopPlayerDialog>)$currentDialog, (State<Boolean>)$currentHasPlaybackStarted, (AtomicReference<JWindow>)$loadingWindowRef, (State<DesktopCastUi>)$currentCastUi$delegate, (State<Boolean>)$currentControlsVisible, (State<Boolean>)$currentBufferingVisible, (State<DesktopSeekFeedback>)$currentSeekFeedback, (State<Boolean>)$currentShowLoading, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ AtomicBoolean $overlayClosingRef;
            private /* synthetic */ Ref.BooleanRef $ownerIsActive;
            private /* synthetic */ PlatformPlayer $platformPlayer;
            private /* synthetic */ Window $mainWindow;
            private /* synthetic */ boolean $isWindows;
            private /* synthetic */ State<Boolean> $currentIsFullscreen;
            private /* synthetic */ JWindow $controlsWindow;
            private /* synthetic */ State<PlayerUiState> $currentUiState;
            private /* synthetic */ State<DesktopPlayerDialog> $currentDialog;
            private /* synthetic */ State<Boolean> $currentHasPlaybackStarted;
            private /* synthetic */ AtomicReference<JWindow> $loadingWindowRef;
            private /* synthetic */ State<DesktopCastUi> $currentCastUi$delegate;
            private /* synthetic */ State<Boolean> $currentControlsVisible;
            private /* synthetic */ State<Boolean> $currentBufferingVisible;
            private /* synthetic */ State<DesktopSeekFeedback> $currentSeekFeedback;
            private /* synthetic */ State<Boolean> $currentShowLoading;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$overlayClosingRef = var1_1;
                this.$ownerIsActive = var2_2;
                this.$platformPlayer = var3_3;
                this.$mainWindow = $mainWindow;
                this.$isWindows = $isWindows;
                this.$currentIsFullscreen = $currentIsFullscreen;
                this.$controlsWindow = $controlsWindow;
                this.$currentUiState = $currentUiState;
                this.$currentDialog = $currentDialog;
                this.$currentHasPlaybackStarted = $currentHasPlaybackStarted;
                this.$loadingWindowRef = $loadingWindowRef;
                this.$currentCastUi$delegate = $currentCastUi$delegate;
                this.$currentControlsVisible = $currentControlsVisible;
                this.$currentBufferingVisible = $currentBufferingVisible;
                this.$currentSeekFeedback = $currentSeekFeedback;
                this.$currentShowLoading = $currentShowLoading;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = (CoroutineScope)this.L$0;
                var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
lbl6:
                        // 2 sources

                        while (CoroutineScopeKt.isActive((CoroutineScope)$this$launch)) {
                            this.L$0 = $this$launch;
                            this.label = 1;
                            if (DelayKt.delay((long)500L, (Continuation)((Continuation)this)) == var3_3) {
                                return var3_3;
                            }
                            ** GOTO lbl15
                        }
                        break;
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)var1_1);
lbl15:
                        // 2 sources

                        SwingUtilities.invokeLater((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, invokeSuspend$lambda$0(java.util.concurrent.atomic.AtomicBoolean kotlin.jvm.internal.Ref$BooleanRef com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer java.awt.Window boolean androidx.compose.runtime.State javax.swing.JWindow androidx.compose.runtime.State androidx.compose.runtime.State androidx.compose.runtime.State java.util.concurrent.atomic.AtomicReference androidx.compose.runtime.State androidx.compose.runtime.State androidx.compose.runtime.State androidx.compose.runtime.State androidx.compose.runtime.State ), ()V)((AtomicBoolean)this.$overlayClosingRef, (Ref.BooleanRef)this.$ownerIsActive, (PlatformPlayer)this.$platformPlayer, (Window)this.$mainWindow, (boolean)this.$isWindows, this.$currentIsFullscreen, (JWindow)this.$controlsWindow, this.$currentUiState, this.$currentDialog, this.$currentHasPlaybackStarted, this.$loadingWindowRef, this.$currentCastUi$delegate, this.$currentControlsVisible, this.$currentBufferingVisible, this.$currentSeekFeedback, this.$currentShowLoading));
                        ** GOTO lbl6
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                PlayerScreen.24.1.job.1 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }

            /*
             * WARNING - void declaration
             */
            private static final void invokeSuspend$lambda$0(AtomicBoolean $overlayClosingRef, Ref.BooleanRef $ownerIsActive, PlatformPlayer $platformPlayer, Window $mainWindow, boolean $isWindows, State $currentIsFullscreen, JWindow $controlsWindow, State $currentUiState, State $currentDialog, State $currentHasPlaybackStarted, AtomicReference $loadingWindowRef, State $currentCastUi$delegate, State $currentControlsVisible, State $currentBufferingVisible, State $currentSeekFeedback, State $currentShowLoading) {
                void var3_3;
                void var2_2;
                void var1_1;
                PlayerScreen_desktopKt.access$PlayerScreen$lambda$94$0$syncOverlayBounds($overlayClosingRef, (Ref.BooleanRef)var1_1, (PlatformPlayer)var2_2, (Window)var3_3, $isWindows, $currentIsFullscreen, $controlsWindow, $currentUiState, $currentDialog, $currentHasPlaybackStarted, $loadingWindowRef, $currentCastUi$delegate, $currentControlsVisible, $currentBufferingVisible, $currentSeekFeedback, $currentShowLoading);
            }
        }), (int)3, null);
        ComponentAdapter componentAdapter2 = new ComponentAdapter($overlayClosingRef, ownerIsActive, $platformPlayer, (Window)mainWindow, $isWindows, (State<Boolean>)$currentIsFullscreen, (JWindow)controlsWindow, (State<PlayerUiState>)$currentUiState, (State<? extends DesktopPlayerDialog>)$currentDialog, (State<Boolean>)$currentHasPlaybackStarted, $loadingWindowRef, (State<DesktopCastUi>)$currentCastUi$delegate, (State<Boolean>)$currentControlsVisible, (State<Boolean>)$currentBufferingVisible, (State<DesktopSeekFeedback>)$currentSeekFeedback, (State<Boolean>)$currentShowLoading){
            private /* synthetic */ AtomicBoolean $overlayClosingRef;
            private /* synthetic */ Ref.BooleanRef $ownerIsActive;
            private /* synthetic */ PlatformPlayer $platformPlayer;
            private /* synthetic */ Window $mainWindow;
            private /* synthetic */ boolean $isWindows;
            private /* synthetic */ State<Boolean> $currentIsFullscreen;
            private /* synthetic */ JWindow $controlsWindow;
            private /* synthetic */ State<PlayerUiState> $currentUiState;
            private /* synthetic */ State<DesktopPlayerDialog> $currentDialog;
            private /* synthetic */ State<Boolean> $currentHasPlaybackStarted;
            private /* synthetic */ AtomicReference<JWindow> $loadingWindowRef;
            private /* synthetic */ State<DesktopCastUi> $currentCastUi$delegate;
            private /* synthetic */ State<Boolean> $currentControlsVisible;
            private /* synthetic */ State<Boolean> $currentBufferingVisible;
            private /* synthetic */ State<DesktopSeekFeedback> $currentSeekFeedback;
            private /* synthetic */ State<Boolean> $currentShowLoading;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$overlayClosingRef = var1_1;
                this.$ownerIsActive = var2_2;
                this.$platformPlayer = var3_3;
                this.$mainWindow = $mainWindow;
                this.$isWindows = $isWindows;
                this.$currentIsFullscreen = $currentIsFullscreen;
                this.$controlsWindow = $controlsWindow;
                this.$currentUiState = $currentUiState;
                this.$currentDialog = $currentDialog;
                this.$currentHasPlaybackStarted = $currentHasPlaybackStarted;
                this.$loadingWindowRef = $loadingWindowRef;
                this.$currentCastUi$delegate = $currentCastUi$delegate;
                this.$currentControlsVisible = $currentControlsVisible;
                this.$currentBufferingVisible = $currentBufferingVisible;
                this.$currentSeekFeedback = $currentSeekFeedback;
                this.$currentShowLoading = $currentShowLoading;
            }

            public final void componentResized(ComponentEvent e) {
                Intrinsics.checkNotNullParameter((Object)e, (String)"e");
                PlayerScreen_desktopKt.access$PlayerScreen$lambda$94$0$syncOverlayBounds(this.$overlayClosingRef, this.$ownerIsActive, this.$platformPlayer, this.$mainWindow, this.$isWindows, this.$currentIsFullscreen, this.$controlsWindow, this.$currentUiState, this.$currentDialog, this.$currentHasPlaybackStarted, this.$loadingWindowRef, this.$currentCastUi$delegate, this.$currentControlsVisible, this.$currentBufferingVisible, this.$currentSeekFeedback, this.$currentShowLoading);
            }

            public final void componentMoved(ComponentEvent e) {
                Intrinsics.checkNotNullParameter((Object)e, (String)"e");
                PlayerScreen_desktopKt.access$PlayerScreen$lambda$94$0$syncOverlayBounds(this.$overlayClosingRef, this.$ownerIsActive, this.$platformPlayer, this.$mainWindow, this.$isWindows, this.$currentIsFullscreen, this.$controlsWindow, this.$currentUiState, this.$currentDialog, this.$currentHasPlaybackStarted, this.$loadingWindowRef, this.$currentCastUi$delegate, this.$currentControlsVisible, this.$currentBufferingVisible, this.$currentSeekFeedback, this.$currentShowLoading);
            }
        };
        $platformPlayer.getVideoPanel().addComponentListener(componentAdapter2);
        ComponentAdapter windowAdapter2 = new ComponentAdapter($overlayClosingRef, ownerIsActive, $platformPlayer, (Window)mainWindow, $isWindows, (State<Boolean>)$currentIsFullscreen, (JWindow)controlsWindow, (State<PlayerUiState>)$currentUiState, (State<? extends DesktopPlayerDialog>)$currentDialog, (State<Boolean>)$currentHasPlaybackStarted, $loadingWindowRef, (State<DesktopCastUi>)$currentCastUi$delegate, (State<Boolean>)$currentControlsVisible, (State<Boolean>)$currentBufferingVisible, (State<DesktopSeekFeedback>)$currentSeekFeedback, (State<Boolean>)$currentShowLoading){
            private /* synthetic */ AtomicBoolean $overlayClosingRef;
            private /* synthetic */ Ref.BooleanRef $ownerIsActive;
            private /* synthetic */ PlatformPlayer $platformPlayer;
            private /* synthetic */ Window $mainWindow;
            private /* synthetic */ boolean $isWindows;
            private /* synthetic */ State<Boolean> $currentIsFullscreen;
            private /* synthetic */ JWindow $controlsWindow;
            private /* synthetic */ State<PlayerUiState> $currentUiState;
            private /* synthetic */ State<DesktopPlayerDialog> $currentDialog;
            private /* synthetic */ State<Boolean> $currentHasPlaybackStarted;
            private /* synthetic */ AtomicReference<JWindow> $loadingWindowRef;
            private /* synthetic */ State<DesktopCastUi> $currentCastUi$delegate;
            private /* synthetic */ State<Boolean> $currentControlsVisible;
            private /* synthetic */ State<Boolean> $currentBufferingVisible;
            private /* synthetic */ State<DesktopSeekFeedback> $currentSeekFeedback;
            private /* synthetic */ State<Boolean> $currentShowLoading;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$overlayClosingRef = var1_1;
                this.$ownerIsActive = var2_2;
                this.$platformPlayer = var3_3;
                this.$mainWindow = $mainWindow;
                this.$isWindows = $isWindows;
                this.$currentIsFullscreen = $currentIsFullscreen;
                this.$controlsWindow = $controlsWindow;
                this.$currentUiState = $currentUiState;
                this.$currentDialog = $currentDialog;
                this.$currentHasPlaybackStarted = $currentHasPlaybackStarted;
                this.$loadingWindowRef = $loadingWindowRef;
                this.$currentCastUi$delegate = $currentCastUi$delegate;
                this.$currentControlsVisible = $currentControlsVisible;
                this.$currentBufferingVisible = $currentBufferingVisible;
                this.$currentSeekFeedback = $currentSeekFeedback;
                this.$currentShowLoading = $currentShowLoading;
            }

            public final void componentResized(ComponentEvent e) {
                Intrinsics.checkNotNullParameter((Object)e, (String)"e");
                PlayerScreen_desktopKt.access$PlayerScreen$lambda$94$0$syncOverlayBounds(this.$overlayClosingRef, this.$ownerIsActive, this.$platformPlayer, this.$mainWindow, this.$isWindows, this.$currentIsFullscreen, this.$controlsWindow, this.$currentUiState, this.$currentDialog, this.$currentHasPlaybackStarted, this.$loadingWindowRef, this.$currentCastUi$delegate, this.$currentControlsVisible, this.$currentBufferingVisible, this.$currentSeekFeedback, this.$currentShowLoading);
            }

            public final void componentMoved(ComponentEvent e) {
                Intrinsics.checkNotNullParameter((Object)e, (String)"e");
                PlayerScreen_desktopKt.access$PlayerScreen$lambda$94$0$syncOverlayBounds(this.$overlayClosingRef, this.$ownerIsActive, this.$platformPlayer, this.$mainWindow, this.$isWindows, this.$currentIsFullscreen, this.$controlsWindow, this.$currentUiState, this.$currentDialog, this.$currentHasPlaybackStarted, this.$loadingWindowRef, this.$currentCastUi$delegate, this.$currentControlsVisible, this.$currentBufferingVisible, this.$currentSeekFeedback, this.$currentShowLoading);
            }
        };
        void v4 = mainWindow;
        if (v4 != null) {
            v4.addComponentListener(windowAdapter2);
        }
        WindowAdapter activationAdapter2 = new WindowAdapter(ownerIsActive, $isWindows, (Window)mainWindow, (JWindow)controlsWindow, $loadingWindowRef, $overlayClosingRef, $platformPlayer, (State<Boolean>)$currentIsFullscreen, (State<PlayerUiState>)$currentUiState, (State<? extends DesktopPlayerDialog>)$currentDialog, (State<Boolean>)$currentHasPlaybackStarted, (State<DesktopCastUi>)$currentCastUi$delegate, (State<Boolean>)$currentControlsVisible, (State<Boolean>)$currentBufferingVisible, (State<DesktopSeekFeedback>)$currentSeekFeedback, (State<Boolean>)$currentShowLoading){
            private /* synthetic */ Ref.BooleanRef $ownerIsActive;
            private /* synthetic */ boolean $isWindows;
            private /* synthetic */ Window $mainWindow;
            private /* synthetic */ JWindow $controlsWindow;
            private /* synthetic */ AtomicReference<JWindow> $loadingWindowRef;
            private /* synthetic */ AtomicBoolean $overlayClosingRef;
            private /* synthetic */ PlatformPlayer $platformPlayer;
            private /* synthetic */ State<Boolean> $currentIsFullscreen;
            private /* synthetic */ State<PlayerUiState> $currentUiState;
            private /* synthetic */ State<DesktopPlayerDialog> $currentDialog;
            private /* synthetic */ State<Boolean> $currentHasPlaybackStarted;
            private /* synthetic */ State<DesktopCastUi> $currentCastUi$delegate;
            private /* synthetic */ State<Boolean> $currentControlsVisible;
            private /* synthetic */ State<Boolean> $currentBufferingVisible;
            private /* synthetic */ State<DesktopSeekFeedback> $currentSeekFeedback;
            private /* synthetic */ State<Boolean> $currentShowLoading;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$ownerIsActive = var1_1;
                this.$isWindows = var2_2;
                this.$mainWindow = var3_3;
                this.$controlsWindow = $controlsWindow;
                this.$loadingWindowRef = $loadingWindowRef;
                this.$overlayClosingRef = $overlayClosingRef;
                this.$platformPlayer = $platformPlayer;
                this.$currentIsFullscreen = $currentIsFullscreen;
                this.$currentUiState = $currentUiState;
                this.$currentDialog = $currentDialog;
                this.$currentHasPlaybackStarted = $currentHasPlaybackStarted;
                this.$currentCastUi$delegate = $currentCastUi$delegate;
                this.$currentControlsVisible = $currentControlsVisible;
                this.$currentBufferingVisible = $currentBufferingVisible;
                this.$currentSeekFeedback = $currentSeekFeedback;
                this.$currentShowLoading = $currentShowLoading;
            }

            /*
             * WARNING - void declaration
             */
            public final void windowDeactivated(WindowEvent e) {
                Intrinsics.checkNotNullParameter((Object)e, (String)"e");
                this.$ownerIsActive.element = false;
                if (this.$isWindows) {
                    Window window = this.$mainWindow;
                    if (window != null) {
                        void var1_1;
                        Window it = window;
                        DesktopWindowHelper.updateFullscreenActivation$4e295b4a((Window)var1_1);
                    }
                }
                PlayerScreen_desktopKt.access$PlayerScreen$lambda$94$0$hideOverlayWindows(this.$controlsWindow, this.$loadingWindowRef);
            }

            /*
             * WARNING - void declaration
             */
            public final void windowActivated(WindowEvent e) {
                Intrinsics.checkNotNullParameter((Object)e, (String)"e");
                this.$ownerIsActive.element = true;
                if (this.$isWindows) {
                    Window window = this.$mainWindow;
                    if (window != null) {
                        void var1_1;
                        Window it = window;
                        DesktopWindowHelper.updateFullscreenActivation$4e295b4a((Window)var1_1);
                    }
                }
                PlayerScreen_desktopKt.access$PlayerScreen$lambda$94$0$syncOverlayBounds(this.$overlayClosingRef, this.$ownerIsActive, this.$platformPlayer, this.$mainWindow, this.$isWindows, this.$currentIsFullscreen, this.$controlsWindow, this.$currentUiState, this.$currentDialog, this.$currentHasPlaybackStarted, this.$loadingWindowRef, this.$currentCastUi$delegate, this.$currentControlsVisible, this.$currentBufferingVisible, this.$currentSeekFeedback, this.$currentShowLoading);
            }

            /*
             * WARNING - void declaration
             */
            public final void windowIconified(WindowEvent e) {
                Intrinsics.checkNotNullParameter((Object)e, (String)"e");
                this.$ownerIsActive.element = false;
                if (this.$isWindows) {
                    Window window = this.$mainWindow;
                    if (window != null) {
                        void var1_1;
                        Window it = window;
                        DesktopWindowHelper.updateFullscreenActivation$4e295b4a((Window)var1_1);
                    }
                }
                PlayerScreen_desktopKt.access$PlayerScreen$lambda$94$0$hideOverlayWindows(this.$controlsWindow, this.$loadingWindowRef);
            }

            public final void windowDeiconified(WindowEvent e) {
                Intrinsics.checkNotNullParameter((Object)e, (String)"e");
                Window window = this.$mainWindow;
                if (!(window != null ? window.isActive() : false)) {
                    return;
                }
                this.$ownerIsActive.element = true;
                if (this.$isWindows) {
                    DesktopWindowHelper.updateFullscreenActivation$4e295b4a(this.$mainWindow);
                }
                PlayerScreen_desktopKt.access$PlayerScreen$lambda$94$0$syncOverlayBounds(this.$overlayClosingRef, this.$ownerIsActive, this.$platformPlayer, this.$mainWindow, this.$isWindows, this.$currentIsFullscreen, this.$controlsWindow, this.$currentUiState, this.$currentDialog, this.$currentHasPlaybackStarted, this.$loadingWindowRef, this.$currentCastUi$delegate, this.$currentControlsVisible, this.$currentBufferingVisible, this.$currentSeekFeedback, this.$currentShowLoading);
            }
        };
        void v5 = mainWindow;
        if (v5 != null) {
            v5.addWindowListener(activationAdapter2);
        }
        MouseAdapter mouseAdapter2 = new MouseAdapter((State<? extends Function0<Unit>>)$currentToggleControls$delegate){
            private /* synthetic */ State<Function0<Unit>> $currentToggleControls$delegate;
            {
                void var1_1;
                this.$currentToggleControls$delegate = var1_1;
            }

            public final void mouseClicked(MouseEvent e) {
                Intrinsics.checkNotNullParameter((Object)e, (String)"e");
                PlayerScreen_desktopKt.access$PlayerScreen$lambda$86(this.$currentToggleControls$delegate).invoke();
            }
        };
        $platformPlayer.getVideoPanel().addMouseListener(mouseAdapter2);
        SwingUtilities.invokeLater(() -> PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$5(atomicBoolean, ownerIsActive, $platformPlayer, (Window)mainWindow, $isWindows, $currentIsFullscreen, (JWindow)controlsWindow, $currentUiState, $currentDialog, $currentHasPlaybackStarted, (AtomicReference)var3_3, $currentCastUi$delegate, $currentControlsVisible, $currentBufferingVisible, $currentSeekFeedback, $currentShowLoading));
        return new DisposableEffectResult($overlaySyncRef, (Function0)var2_2, job2, $platformPlayer, componentAdapter2, mouseAdapter2, (Window)var1_1, windowAdapter2, activationAdapter2, $disposeOverlayWindows){
            private /* synthetic */ AtomicReference $overlaySyncRef$inlined;
            private /* synthetic */ Function0 $syncOverlayAction$inlined;
            private /* synthetic */ Job $job$inlined;
            private /* synthetic */ PlatformPlayer $platformPlayer$inlined;
            private /* synthetic */ PlayerScreen.24.1.componentAdapter.1 $componentAdapter$inlined;
            private /* synthetic */ PlayerScreen.24.1.mouseAdapter.1 $mouseAdapter$inlined;
            private /* synthetic */ Window $mainWindow$inlined;
            private /* synthetic */ PlayerScreen.24.1.windowAdapter.1 $windowAdapter$inlined;
            private /* synthetic */ PlayerScreen.24.1.activationAdapter.1 $activationAdapter$inlined;
            private /* synthetic */ Function0 $disposeOverlayWindows$inlined;
            {
                this.$overlaySyncRef$inlined = atomicReference;
                this.$syncOverlayAction$inlined = function0;
                this.$job$inlined = job2;
                this.$platformPlayer$inlined = platformPlayer;
                this.$componentAdapter$inlined = var5_5;
                this.$mouseAdapter$inlined = var6_6;
                this.$mainWindow$inlined = window;
                this.$windowAdapter$inlined = var8_8;
                this.$activationAdapter$inlined = var9_9;
                this.$disposeOverlayWindows$inlined = function02;
            }

            public final void dispose() {
                this.$overlaySyncRef$inlined.compareAndSet(this.$syncOverlayAction$inlined, null);
                Job.cancel$default((Job)this.$job$inlined, null, (int)1, null);
                this.$platformPlayer$inlined.getVideoPanel().removeComponentListener(this.$componentAdapter$inlined);
                this.$platformPlayer$inlined.getVideoPanel().removeMouseListener(this.$mouseAdapter$inlined);
                Window window = this.$mainWindow$inlined;
                if (window != null) {
                    window.removeComponentListener(this.$windowAdapter$inlined);
                }
                Window window2 = this.$mainWindow$inlined;
                if (window2 != null) {
                    window2.removeWindowListener(this.$activationAdapter$inlined);
                }
                this.$disposeOverlayWindows$inlined.invoke();
            }
        };
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerScreen$lambda$96(PlayerViewModel $viewModel, PlayerKey $route, Function0 $onNavigateBack, Function3 $onNavigateToEpisode, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlayerScreen_desktopKt.PlayerScreen($viewModel, (PlayerKey)var1_1, (Function0<Unit>)var2_2, (Function3<? super Integer, ? super Integer, ? super String, Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-291303731, startOffset=61288, endOffset=61861)
    private static final Unit LinuxPrePlaybackWindow$lambda$0$0$1$0$0(State $currentBlockingError, State $currentOnRetry, State $currentOnDismissError, State $currentOnNavigateBack, State $currentLanguage, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Object error;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-291303731, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxPrePlaybackWindow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1307)");
            }
            if ((error = (PlayerError)$currentBlockingError.getValue()) != null) {
                void var3_3;
                void var2_2;
                void var1_1;
                Object object;
                $composer.startReplaceGroup(1899564706);
                PlayerErrorOverlayKt.PlayerErrorOverlay((PlayerError)object, (Function0<Unit>)((Function0)var1_1.getValue()), (Function0<Unit>)((Function0)var2_2.getValue()), (Function0<Unit>)((Function0)var3_3.getValue()), null, $composer, PlayerError.$stable, 16);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1899899847);
                PlayerLoadingOverlayKt.PlayerLoadingOverlay((String)$currentLanguage.getValue(), null, $composer, 0, 2);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=81946443, startOffset=61258, endOffset=61875)
    private static final Unit LinuxPrePlaybackWindow$lambda$0$0$1$0(State $currentBlockingError, State $currentOnRetry, State $currentOnDismissError, State $currentOnNavigateBack, State $currentLanguage, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var3_3;
            void var2_2;
            void var1_1;
            State state2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)81946443, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxPrePlaybackWindow.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1306)");
            }
            KawaiiThemeKt.KawaiiTheme((Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-291303731, (boolean)true, (arg_0, arg_1) -> PlayerScreen_desktopKt.LinuxPrePlaybackWindow$lambda$0$0$1$0$0(state2, (State)var1_1, (State)var2_2, (State)var3_3, $currentLanguage, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 6);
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
    private static final void LinuxPrePlaybackWindow$lambda$0$0$4(AtomicBoolean $closed, State $currentVisible, Component $videoPanel, JWindow $loadingWindow, DisposableEffectScope $this_DisposableEffect, ActionEvent it) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlayerScreen_desktopKt.LinuxPrePlaybackWindow$lambda$0$0$syncBoundsAndVisibility($closed, (State<Boolean>)var1_1, (Component)var2_2, (JWindow)var3_3, $this_DisposableEffect);
    }

    /*
     * WARNING - void declaration
     */
    private static final void LinuxPrePlaybackWindow$lambda$0$0$syncBoundsAndVisibility$6(AtomicBoolean $closed, State $currentVisible, Component $videoPanel, JWindow $loadingWindow, DisposableEffectScope $this_DisposableEffect) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlayerScreen_desktopKt.LinuxPrePlaybackWindow$lambda$0$0$syncBoundsAndVisibility($closed, (State<Boolean>)var1_1, (Component)var2_2, (JWindow)var3_3, $this_DisposableEffect);
    }

    /*
     * WARNING - void declaration
     */
    private static final DisposableEffectResult LinuxPrePlaybackWindow$lambda$0$0(Component $videoPanel, AtomicReference $windowRef, State $currentBlockingError, State $currentOnRetry, State $currentOnDismissError, State $currentOnNavigateBack, State $currentLanguage, State $currentVisible, DisposableEffectScope $this$DisposableEffect) {
        void var2_2;
        void var1_1;
        Component component;
        void $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242_u240;
        void var3_3;
        Serializable serializable;
        Object object;
        Intrinsics.checkNotNullParameter((Object)$this$DisposableEffect, (String)"$this$DisposableEffect");
        Window window = SwingUtilities.getWindowAncestor($videoPanel);
        if (window == null) {
            Object v2;
            block4: {
                Iterator $this$filterIsInstanceTo$iv$iv;
                Object[] objectArray;
                Window[] windowArray = Window.getWindows();
                Intrinsics.checkNotNullExpressionValue((Object)windowArray, (String)"getWindows(...)");
                Object[] objectArray2 = objectArray = (Object[])windowArray;
                Collection destination$iv$iv = new ArrayList();
                for (void element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
                    if (!(element$iv$iv instanceof Frame)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                object = (List)destination$iv$iv;
                $this$filterIsInstanceTo$iv$iv = object.iterator();
                while ($this$filterIsInstanceTo$iv$iv.hasNext()) {
                    Object element$iv = $this$filterIsInstanceTo$iv$iv.next();
                    serializable = (Frame)element$iv;
                    if (!Intrinsics.areEqual((Object)serializable.getTitle(), (Object)"KawaiiAnimes")) continue;
                    v2 = element$iv;
                    break block4;
                }
                v2 = null;
            }
            window = v2;
        }
        Window owner = window;
        object = new ComposePanel(null, null, (RenderSettings)new RenderSettings.SwingGraphics(), null, 11, null);
        Object $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u241 = object;
        object.setOpaque(true);
        $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u241.setBackground(java.awt.Color.BLACK);
        $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u241.setContent((Function2)ComposableLambdaKt.composableLambdaInstance((int)81946443, (boolean)true, (arg_0, arg_1) -> PlayerScreen_desktopKt.LinuxPrePlaybackWindow$lambda$0$0$1$0($currentBlockingError, (State)var3_3, $currentOnDismissError, $currentOnNavigateBack, $currentLanguage, arg_0, arg_1)));
        Object composePanel = object;
        $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u241 = new JWindow(owner);
        JWindow $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242 = $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u241;
        $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u241.setBackground(java.awt.Color.BLACK);
        $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242.setFocusableWindowState(false);
        serializable = new JPanel(new BorderLayout());
        JPanel jPanel = serializable;
        object = $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242;
        $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242_u240.setOpaque(true);
        $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242_u240.setBackground(java.awt.Color.BLACK);
        $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242_u240.add((Component)composePanel, "Center");
        ((JWindow)object).setContentPane((Container)serializable);
        Object loadingWindow2 = $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u241;
        $windowRef.set(loadingWindow2);
        AtomicBoolean closed = new AtomicBoolean(false);
        ComponentAdapter componentListener2 = new ComponentAdapter(closed, (State<Boolean>)$currentVisible, $videoPanel, (JWindow)loadingWindow2, $this$DisposableEffect){
            private /* synthetic */ AtomicBoolean $closed;
            private /* synthetic */ State<Boolean> $currentVisible;
            private /* synthetic */ Component $videoPanel;
            private /* synthetic */ JWindow $loadingWindow;
            private /* synthetic */ DisposableEffectScope $this_DisposableEffect;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$closed = var1_1;
                this.$currentVisible = var2_2;
                this.$videoPanel = var3_3;
                this.$loadingWindow = $loadingWindow;
                this.$this_DisposableEffect = $this_DisposableEffect;
            }

            public final void componentShown(ComponentEvent event) {
                Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                PlayerScreen_desktopKt.access$LinuxPrePlaybackWindow$lambda$0$0$syncBoundsAndVisibility(this.$closed, this.$currentVisible, this.$videoPanel, this.$loadingWindow, this.$this_DisposableEffect);
            }

            public final void componentMoved(ComponentEvent event) {
                Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                PlayerScreen_desktopKt.access$LinuxPrePlaybackWindow$lambda$0$0$syncBoundsAndVisibility(this.$closed, this.$currentVisible, this.$videoPanel, this.$loadingWindow, this.$this_DisposableEffect);
            }

            public final void componentResized(ComponentEvent event) {
                Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                PlayerScreen_desktopKt.access$LinuxPrePlaybackWindow$lambda$0$0$syncBoundsAndVisibility(this.$closed, this.$currentVisible, this.$videoPanel, this.$loadingWindow, this.$this_DisposableEffect);
            }
        };
        $videoPanel.addComponentListener(componentListener2);
        Window window2 = owner;
        if (window2 != null) {
            window2.addComponentListener(componentListener2);
        }
        serializable = new Timer(100, arg_0 -> PlayerScreen_desktopKt.LinuxPrePlaybackWindow$lambda$0$0$4(closed, $currentVisible, $videoPanel, (JWindow)loadingWindow2, $this$DisposableEffect, arg_0));
        Timer $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u245 = serializable;
        ((Timer)serializable).setRepeats(true);
        $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u245.setCoalesce(true);
        $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u245.start();
        Serializable syncTimer = serializable;
        SwingUtilities.invokeLater(() -> PlayerScreen_desktopKt.LinuxPrePlaybackWindow$lambda$0$0$syncBoundsAndVisibility$6(closed, $currentVisible, $videoPanel, (JWindow)loadingWindow2, $this$DisposableEffect));
        return new DisposableEffectResult(closed, (Timer)syncTimer, component, componentListener2, owner, (AtomicReference)var1_1, (JWindow)loadingWindow2, (ComposePanel)var2_2){
            private /* synthetic */ AtomicBoolean $closed$inlined;
            private /* synthetic */ Timer $syncTimer$inlined;
            private /* synthetic */ Component $videoPanel$inlined;
            private /* synthetic */ LinuxPrePlaybackWindow.1.1.componentListener.1 $componentListener$inlined;
            private /* synthetic */ Window $owner$inlined;
            private /* synthetic */ AtomicReference $windowRef$inlined;
            private /* synthetic */ JWindow $loadingWindow$inlined;
            private /* synthetic */ ComposePanel $composePanel$inlined;
            {
                this.$closed$inlined = atomicBoolean;
                this.$syncTimer$inlined = timer;
                this.$videoPanel$inlined = component;
                this.$componentListener$inlined = var4_4;
                this.$owner$inlined = window;
                this.$windowRef$inlined = atomicReference;
                this.$loadingWindow$inlined = jWindow;
                this.$composePanel$inlined = composePanel;
            }

            public final void dispose() {
                this.$closed$inlined.set(true);
                this.$syncTimer$inlined.stop();
                this.$videoPanel$inlined.removeComponentListener(this.$componentListener$inlined);
                Window window = this.$owner$inlined;
                if (window != null) {
                    window.removeComponentListener(this.$componentListener$inlined);
                }
                this.$windowRef$inlined.compareAndSet(this.$loadingWindow$inlined, null);
                this.$loadingWindow$inlined.setVisible(false);
                this.$composePanel$inlined.dispose();
                this.$loadingWindow$inlined.getContentPane().removeAll();
                this.$loadingWindow$inlined.dispose();
            }
        };
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LinuxPrePlaybackWindow$lambda$1(Component $videoPanel, String $selectedLanguage, PlayerError $blockingError, Function0 $onRetry, Function0 $onDismissError, Function0 $onNavigateBack, boolean $visible, AtomicReference $windowRef, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlayerScreen_desktopKt.LinuxPrePlaybackWindow($videoPanel, (String)var1_1, (PlayerError)var2_2, (Function0<Unit>)var3_3, (Function0<Unit>)$onDismissError, (Function0<Unit>)$onNavigateBack, $visible, $windowRef, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    private static final int PlayerOverlayContent$lambda$0$0$0(int it) {
        return it;
    }

    private static final int PlayerOverlayContent$lambda$0$1$0(int it) {
        return it;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=369781518, startOffset=68449, endOffset=68692)
    private static final Unit PlayerOverlayContent$lambda$0$2$0$0$0(String $message, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            String string2;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)369781518, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1498)");
            }
            long l = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)10.0f));
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)432, (int)0, (int)262136);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1602297523, startOffset=68146, endOffset=68722)
    private static final Unit PlayerOverlayContent$lambda$0$2(PlayerUiState $uiState, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimatedVisibility, (String)"$this$AnimatedVisibility");
        if ($composer.shouldExecute(($changed2 & 0x11) != 16, $changed2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1602297523, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1492)");
            }
            if (($uiState = ((PlayerUiState)$uiState).getNetworkBanner()) == null) {
                $composer.startReplaceGroup(221069435);
                $composer.endReplaceGroup();
            } else {
                void var1_1;
                void $composer2;
                PlayerUiState playerUiState;
                void var3_4;
                void modifier$iv$iv;
                void contentAlignment$iv;
                $composer.startReplaceGroup(221069436);
                $this$AnimatedVisibility = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                Alignment $changed2 = Alignment.Companion.getBottomCenter();
                Composer $composer$iv = $composer;
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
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
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)var3_4, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                Composer $composer$iv2 = $composer$iv$iv$iv;
                BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
                SurfaceKt.Surface-T9BRK9s(null, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)8.0f))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.8f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)0L, (float)0.0f, (float)0.0f, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)369781518, (boolean)true, (arg_0, arg_1) -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$2$0$0$0((String)((Object)playerUiState), arg_0, arg_1), (Composer)$composer2, (int)54)), (Composer)var1_1, (int)12583296, (int)121);
                $composer$iv$iv$iv.endNode();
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
    private static final Unit PlayerOverlayContent$lambda$0$3$0$0(Function0 $onCancelCountdown, Function1 $onRequestEpisodeChange, Integer $targetEpisode) {
        void var2_2;
        void var1_1;
        $onCancelCountdown.invoke();
        var1_1.invoke((Object)var2_2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1919490103, startOffset=68920, endOffset=69425)
    private static final Unit PlayerOverlayContent$lambda$0$3(Integer $targetEpisode, Integer $seconds, PlayerUiState $uiState, Function0 $onCancelCountdown, Function1 $onRequestEpisodeChange, float $controlScale, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var1_3;
            void var0_1;
            void var3_6;
            Object object;
            Integer value$iv22;
            int n;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1919490103, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1512)");
            }
            int n2 = $targetEpisode;
            int n3 = $seconds;
            String string2 = $uiState.getSelectedLanguage();
            $seconds = $composer;
            boolean invalid$iv = $composer.changed((Object)$onCancelCountdown) | $composer.changed((Object)$onRequestEpisodeChange) | $composer.changed((Object)$targetEpisode);
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (n != 0 || it$iv2 == Composer.Companion.getEmpty()) {
                String string3 = string2;
                int it$iv2 = n3;
                n = n2;
                $targetEpisode = () -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$3$0$0($onCancelCountdown, $onRequestEpisodeChange, $targetEpisode);
                n2 = n;
                n3 = it$iv2;
                string2 = string3;
                $this$cache$iv.updateRememberedValue((Object)value$iv22);
                object = value$iv22;
            } else {
                object = it$iv2;
            }
            value$iv22 = (Function0)object;
            float value$iv22 = Dp.constructor-impl((float)13.0f);
            float other$iv = $controlScale;
            CountdownOverlayKt.CountdownOverlay-egy_3UM(n2, n3, string2, (Function0<Unit>)value$iv22, (Function0<Unit>)var3_6, null, $controlScale, Dp.constructor-impl((float)(var0_1 * var1_3 + 0.0f)), $composer, 0, 32);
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
    private static final Unit PlayerOverlayContent$lambda$0$4$0(PlayerUiState $uiState, Function1 $onRequestEpisodeChange) {
        block0: {
            void var1_1;
            Integer n = $uiState.getPreviousEpisodeNumber();
            if (n == null) break block0;
            var1_1.invoke((Object)n);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerOverlayContent$lambda$0$5$0(PlayerUiState $uiState, Function1 $onRequestEpisodeChange) {
        block0: {
            void var1_1;
            Integer n = $uiState.getNextEpisodeNumber();
            if (n == null) break block0;
            var1_1.invoke((Object)n);
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$8$0(Function1 $onToggleDialog) {
        $onToggleDialog.invoke((Object)DesktopPlayerDialog.Cast.INSTANCE);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerOverlayContent$lambda$0$9$0(PlayerUiState $uiState, Function1 $onRequestEpisodeChange) {
        block0: {
            void var1_1;
            Integer n = $uiState.getNextEpisodeNumber();
            if (n == null) break block0;
            var1_1.invoke((Object)n);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerOverlayContent$lambda$0$10$0(PlayerUiState $uiState, Function1 $onRequestEpisodeChange) {
        block0: {
            void var1_1;
            Integer n = $uiState.getPreviousEpisodeNumber();
            if (n == null) break block0;
            var1_1.invoke((Object)n);
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$11$0(Function1 $onToggleDialog) {
        $onToggleDialog.invoke((Object)DesktopPlayerDialog.Server.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$12$0(Function1 $onToggleDialog) {
        $onToggleDialog.invoke((Object)DesktopPlayerDialog.Language.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$13$0$0$0(Function1 $onToggleDialog) {
        $onToggleDialog.invoke((Object)DesktopPlayerDialog.Help.INSTANCE);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1340616025, startOffset=73627, endOffset=73737)
    private static final Unit PlayerOverlayContent$lambda$0$13$0(Function1 $onToggleDialog, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimatedVisibility, (String)"$this$AnimatedVisibility");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Object object;
            Function1 function1;
            void var3_3;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1340616025, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent.<anonymous>.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1606)");
            }
            $this$AnimatedVisibility = $composer;
            boolean invalid$iv = $composer.changed((Object)$onToggleDialog);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (var3_3 != false || it$iv == Composer.Companion.getEmpty()) {
                void var1_1;
                Function1 value$iv = () -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$13$0$0$0($onToggleDialog);
                var1_1.updateRememberedValue((Object)value$iv);
                object = function1;
            } else {
                object = it$iv;
            }
            function1 = (Function0)object;
            PlayerScreen_desktopKt.KeyboardTutorialButton((Function0<Unit>)function1, $composer, 0);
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
    private static final Unit PlayerOverlayContent$lambda$0$16$0(Function1 $onDismissDialog, DesktopPlayerDialog $dialog, Function1 $onServerSelected, ResolvedServer server) {
        void var3_3;
        void var2_2;
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)server, (String)"server");
        function1.invoke((Object)var1_1);
        var2_2.invoke((Object)var3_3);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerOverlayContent$lambda$0$17$0(Function1 $onDismissDialog, DesktopPlayerDialog $dialog, PlayerUiState $uiState, Function1 $onLanguageSelected, String language) {
        void var2_2;
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        function1.invoke((Object)var1_1);
        if (!Intrinsics.areEqual((Object)language, (Object)var2_2.getSelectedLanguage())) {
            void var3_3;
            var3_3.invoke((Object)language);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerOverlayContent$lambda$0$18$0(Function1 $onDismissDialog, DesktopPlayerDialog $dialog) {
        void var1_1;
        $onDismissDialog.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerOverlayContent$lambda$0$20$0(Function1 $onDismissDialog, DesktopPlayerDialog $dialog) {
        void var1_1;
        $onDismissDialog.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerOverlayContent$lambda$0$21$0$0(Function1 $onSpendPoint, DesktopPlayerDialog $dialog) {
        void var1_1;
        $onSpendPoint.invoke((Object)((DesktopPlayerDialog.Points)var1_1).getTargetEpisode());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=445672172, startOffset=76959, endOffset=77460)
    private static final Unit PlayerOverlayContent$lambda$0$21$1(PlayerUiState $uiState, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            PlayerUiState playerUiState;
            if (ComposerKt.isTraceInProgress()) {
                void var3_4;
                ComposerKt.traceEventStart((int)445672172, (int)var3_4, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent.<anonymous>.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1697)");
            }
            if (playerUiState.isSpendingPoint()) {
                $composer.startReplaceGroup(1275856033);
                playerUiState = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f));
                float f = Dp.constructor-impl((float)2.0f);
                long l = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU();
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)playerUiState, (long)l, (float)f, (long)0L, (int)0, (float)0.0f, (Composer)$composer, (int)390, (int)56);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1276126849);
                TextKt.Text-Nvy7gAk((String)"Usar 1 punto", null, (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262138);
                $composer.endReplaceGroup();
            }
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1206711996, startOffset=76667, endOffset=77492)
    private static final Unit PlayerOverlayContent$lambda$0$21(DesktopPlayerDialog $dialog, Function1 $onSpendPoint, PlayerUiState $uiState, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1206711996, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1690)");
            }
            if (((DesktopPlayerDialog.Points)$dialog).getPointsAvailable() > 0) {
                void var2_2;
                Object object;
                DesktopPlayerDialog desktopPlayerDialog;
                void $this$cache$iv;
                $composer.startReplaceGroup(-280732123);
                Composer $changed2 = $composer;
                boolean invalid$iv = $composer.changed((Object)$onSpendPoint) | $composer.changedInstance((Object)$dialog);
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    void var1_1;
                    DesktopPlayerDialog value$iv = () -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$21$0$0((Function1)var1_1, $dialog);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = desktopPlayerDialog;
                } else {
                    object = it$iv;
                }
                desktopPlayerDialog = (Function0)object;
                ButtonKt.TextButton((Function0)desktopPlayerDialog, null, (!$uiState.isSpendingPoint() ? 1 : 0) != 0, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)445672172, (boolean)true, (arg_0, arg_1, arg_2) -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$21$1((PlayerUiState)var2_2, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)0x30000000, (int)506);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-280000802);
                $composer.endReplaceGroup();
            }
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
    private static final Unit PlayerOverlayContent$lambda$0$22$0$0(Function1 $onDismissDialog, DesktopPlayerDialog $dialog) {
        void var1_1;
        $onDismissDialog.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=161267202, startOffset=77522, endOffset=77660)
    private static final Unit PlayerOverlayContent$lambda$0$22(Function1 $onDismissDialog, DesktopPlayerDialog $dialog, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            Object object;
            Function1 function1;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)161267202, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1710)");
            }
            Composer $changed2 = $composer;
            boolean invalid$iv = $composer.changed((Object)$onDismissDialog) | $composer.changedInstance((Object)$dialog);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                void var3_4;
                void var1_1;
                Function1 value$iv = () -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$22$0$0($onDismissDialog, (DesktopPlayerDialog)var1_1);
                var3_4.updateRememberedValue((Object)value$iv);
                object = function1;
            } else {
                object = it$iv;
            }
            function1 = (Function0)object;
            ButtonKt.TextButton((Function0)function1, null, (boolean)false, null, null, null, null, null, null, ComposableSingletons$PlayerScreen_desktopKt.INSTANCE.getLambda$-1216877723$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x30000000, (int)510);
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
    @FunctionKeyMeta(key=-2081731297, startOffset=75687, endOffset=76637)
    private static final Unit PlayerOverlayContent$lambda$0$23(DesktopPlayerDialog $dialog, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var3_6;
            TextStyle textStyle;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-2081731297, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1669)");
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)textStyle, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            if (((DesktopPlayerDialog.Points)$dialog).getPointsAvailable() > 0) {
                $composer.startReplaceGroup(918588949);
                TextKt.Text-Nvy7gAk((String)"Usa 1 Punto Kawaii para desbloquear este cap\u00edtulo.", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer, (int)6);
                var0 = "Puntos disponibles: " + ((DesktopPlayerDialog.Points)var0).getPointsAvailable();
                textStyle = MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall();
                long l = ColorKt.Color((long)4294951175L);
                TextKt.Text-Nvy7gAk((String)var0, null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer, (int)384, (int)0, (int)131066);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(919011324);
                TextKt.Text-Nvy7gAk((String)"No tienes Puntos Kawaii.", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer, (int)6);
                var0 = MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall();
                long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                TextKt.Text-Nvy7gAk((String)"Gana puntos viendo anuncios desde tu m\u00f3vil Android.", null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)var0, (Composer)$composer, (int)390, (int)0, (int)131066);
                var1_1.endReplaceGroup();
            }
            var3_6.endNode();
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=320673909, startOffset=67415, endOffset=77679)
    private static final Unit PlayerOverlayContent$lambda$0(boolean $showLoading, boolean $isTransitioning, DesktopCastUi $castUi, PlayerUiState $uiState, Function1 $onRequestEpisodeChange, Function0 $onNavigateBack, Function1 $onToggleDialog, PlaybackState $playbackState, boolean $controlsVisible, Function0 $onToggleControlsVisibility, Function0 $onPlay, Function0 $onPause, Function1 $onSeekTo, Function0 $onToggleFullscreen, Function0 $onToggleControlsLock, Function1 $onSpeedChanged, Function1 $onAnime4KSelected, Function1 $onControlMenuChanged, Function1 $onSeekBy, boolean $bufferingVisible, DesktopSeekFeedback $seekFeedback, DesktopPlayerDialog $dialog, Function1 $onDismissDialog, Function1 $onServerSelected, Function1 $onLanguageSelected, Function0 $onCancelCountdown2, String $effectiveAnime4KQuality, Function0 $onRetry, Function0 $onDismissError, SnackbarHostState $snackbarHostState, Function1 $onSpendPoint, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$BoxWithConstraints, (String)"$this$BoxWithConstraints");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer.changed((Object)$this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x13) != 18, $dirty2 & 1)) {
            void modifier$iv$iv;
            Composer $composer2;
            Composer $composer$iv;
            Composer $this$Layout_u24lambda_u240$iv$iv;
            Function0 factory$iv$iv$iv;
            Modifier materialized$iv$iv;
            Composer $composer$iv$iv;
            PlayerError modifier$iv;
            MeasurePolicy measurePolicy$iv;
            void var1_1;
            boolean bl;
            Function0 $this$cache$iv;
            boolean showLocalControls;
            Function0 function0;
            String string2;
            Object object;
            PlayerUiState playerUiState;
            boolean bl2;
            Object object2;
            Object object3;
            Function0<Unit> function02;
            Object $this$cache$iv2;
            Object object4;
            Object object5;
            Object countdown;
            Object object6;
            Object object7;
            Function1 function1;
            Object object8;
            float arg0$iv22;
            void arg0$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)320673909, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent.<anonymous> (PlayerScreen.desktop.kt:1475)");
            }
            float $dirty2 = $this$BoxWithConstraints.getMaxWidth-D9Ej5fM();
            float other$iv = Dp.constructor-impl((float)920.0f);
            arg0$iv /= other$iv;
            other$iv = $this$BoxWithConstraints.getMaxHeight-D9Ej5fM();
            float other$iv2 = Dp.constructor-impl((float)520.0f);
            float controlScale = RangesKt.coerceIn((float)Math.min((float)arg0$iv, arg0$iv3 /= other$iv2), (float)0.85f, (float)1.25f);
            float arg0$iv3 = $this$BoxWithConstraints.getMaxHeight-D9Ej5fM();
            other$iv2 = Dp.constructor-impl((float)480.0f);
            arg0$iv3 = Dp.constructor-impl((float)(arg0$iv3 - other$iv2 + 0.0f));
            float headerInset = ((Dp)RangesKt.coerceIn((Comparable)Dp.box-impl((float)Dp.constructor-impl((float)(arg0$iv3 * 0.06f + 0.0f))), (Comparable)Dp.box-impl((float)Dp.constructor-impl((float)0.0f)), (Comparable)Dp.box-impl((float)Dp.constructor-impl((float)28.0f)))).unbox-impl();
            other$iv2 = $this$BoxWithConstraints.getMaxHeight-D9Ej5fM();
            float other$iv3 = Dp.constructor-impl((float)360.0f);
            arg0$iv22 = Dp.constructor-impl((float)(arg0$iv22 - other$iv3 + 0.0f));
            float footerLift = ((Dp)RangesKt.coerceIn((Comparable)Dp.box-impl((float)Dp.constructor-impl((float)(arg0$iv22 * 0.065f + 0.0f))), (Comparable)Dp.box-impl((float)Dp.constructor-impl((float)8.0f)), (Comparable)Dp.box-impl((float)Dp.constructor-impl((float)36.0f)))).unbox-impl();
            if ($showLoading && !$isTransitioning && !$castUi.isCasting()) {
                $composer.startReplaceGroup(1189530236);
                PlayerLoadingOverlayKt.PlayerLoadingOverlay($uiState.getSelectedLanguage(), null, $composer, 0, 2);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1189608077);
                $composer.endReplaceGroup();
            }
            boolean arg0$iv22 = $uiState.getNetworkBanner() != null;
            EnterTransition enterTransition = EnterExitTransitionKt.fadeIn$default(null, (float)0.0f, (int)3, null);
            FiniteAnimationSpec finiteAnimationSpec = null;
            Object $this$cache$iv3 = $composer;
            Object it$iv = $this$cache$iv3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                object8 = enterTransition;
                function1 = PlayerScreen_desktopKt::PlayerOverlayContent$lambda$0$0$0;
                enterTransition = object8;
                finiteAnimationSpec = null;
                Function1 value$iv2 = function1;
                $this$cache$iv3.updateRememberedValue((Object)value$iv2);
                object7 = value$iv2;
            } else {
                object7 = it$iv;
            }
            Function1 function12 = (Function1)object7;
            it$iv = enterTransition.plus(EnterExitTransitionKt.slideInVertically$default(finiteAnimationSpec, (Function1)function12, (int)1, null));
            ExitTransition exitTransition = EnterExitTransitionKt.fadeOut$default(null, (float)0.0f, (int)3, null);
            FiniteAnimationSpec finiteAnimationSpec2 = null;
            Object $this$cache$iv4 = $composer;
            Object it$iv22 = $this$cache$iv4.rememberedValue();
            if (it$iv22 == Composer.Companion.getEmpty()) {
                object8 = exitTransition;
                function1 = PlayerScreen_desktopKt::PlayerOverlayContent$lambda$0$1$0;
                exitTransition = object8;
                finiteAnimationSpec2 = null;
                Function1 value$iv = function1;
                $this$cache$iv4.updateRememberedValue((Object)value$iv);
                object6 = value$iv;
            } else {
                object6 = it$iv22;
            }
            $this$cache$iv3 = (Function1)object6;
            function12 = exitTransition.plus(EnterExitTransitionKt.slideOutVertically$default(finiteAnimationSpec2, (Function1)$this$cache$iv3, (int)1, null));
            $this$cache$iv3 = PaddingKt.padding-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)80.0f), (int)7, null);
            AnimatedVisibilityKt.AnimatedVisibility((boolean)arg0$iv22, (Modifier)$this$cache$iv3, (EnterTransition)it$iv, (ExitTransition)function12, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1602297523, (boolean)true, (arg_0, arg_1, arg_2) -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$2($uiState, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)200112, (int)16);
            Object targetEpisode = $uiState.getNextEpisodeNumber();
            Object seconds2 = $uiState.getCountdownSeconds();
            if (seconds2 != null && targetEpisode != null) {
                $composer.startReplaceGroup(1190655908);
                $this$cache$iv3 = (Function2)ComposableLambdaKt.rememberComposableLambda((int)-1919490103, (boolean)true, (arg_0, arg_1) -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$3((Integer)targetEpisode, (Integer)seconds2, $uiState, $onCancelCountdown2, $onRequestEpisodeChange, controlScale, arg_0, arg_1), (Composer)$composer, (int)54);
                $composer.endReplaceGroup();
                v6 = $this$cache$iv3;
            } else {
                $composer.startReplaceGroup(1191162664);
                $composer.endReplaceGroup();
                v6 = countdown = null;
            }
            if ($castUi.isCasting() && $castUi.getState() != null) {
                Object object9;
                Object object10;
                Object value$iv;
                Object object11;
                boolean bl3;
                Function1<Long, Unit> function13;
                Object object12;
                $composer.startReplaceGroup(1191319246);
                $this$cache$iv3 = $castUi.getDeviceName();
                $this$cache$iv4 = $uiState.getAnimeName();
                int $onCancelCountdown2 = $uiState.getEpisodeNumber();
                seconds2 = $castUi.getState();
                boolean it$iv22 = $uiState.getHasPreviousEpisode();
                boolean value$iv2 = $uiState.getHasNextEpisode();
                object5 = $castUi.getOnPlay();
                targetEpisode = $castUi.getOnPause();
                Function0<Unit> function03 = $castUi.getOnStop();
                Function1<Long, Unit> function14 = $castUi.getOnSeekTo();
                object4 = $castUi.getOnVolume();
                Function1<Float, Unit> function15 = $castUi.getOnVolume();
                Object object13 = $this$cache$iv3;
                Object object14 = $this$cache$iv4;
                int n = $onCancelCountdown2;
                Object object15 = seconds2;
                boolean bl4 = it$iv22;
                boolean bl5 = value$iv2;
                Object object16 = object5;
                Object object17 = targetEpisode;
                Function0<Unit> function04 = function03;
                Function1<Long, Unit> function16 = function14;
                Object object18 = object4;
                Composer composer = $composer;
                boolean invalid$iv = $composer.changedInstance((Object)$uiState) | $composer.changed((Object)$onRequestEpisodeChange);
                Object it$iv3 = $this$cache$iv2.rememberedValue();
                if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                    object12 = object18;
                    function13 = function16;
                    function02 = function04;
                    object3 = object17;
                    object2 = object16;
                    bl3 = bl5;
                    bl2 = bl4;
                    object11 = object15;
                    int n2 = n;
                    playerUiState = object14;
                    object8 = object13;
                    object = () -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$4$0($uiState, $onRequestEpisodeChange);
                    object13 = object8;
                    object14 = playerUiState;
                    n = n2;
                    object15 = object11;
                    bl4 = bl2;
                    bl5 = bl3;
                    object16 = object2;
                    object17 = object3;
                    function04 = function02;
                    function16 = function13;
                    object18 = object12;
                    value$iv = object;
                    $this$cache$iv2.updateRememberedValue(value$iv);
                    object10 = value$iv;
                } else {
                    object10 = it$iv3;
                }
                string2 = (Function0)object10;
                Object object19 = string2;
                $this$cache$iv2 = $composer;
                invalid$iv = $composer.changedInstance((Object)$uiState) | $composer.changed((Object)$onRequestEpisodeChange);
                it$iv3 = $this$cache$iv2.rememberedValue();
                if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                    object = object19;
                    object12 = object18;
                    function13 = function16;
                    function02 = function04;
                    object3 = object17;
                    object2 = object16;
                    bl3 = bl5;
                    bl2 = bl4;
                    object11 = object15;
                    int n3 = n;
                    playerUiState = object14;
                    object8 = object13;
                    function0 = () -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$5$0($uiState, $onRequestEpisodeChange);
                    object13 = object8;
                    object14 = playerUiState;
                    n = n3;
                    object15 = object11;
                    bl4 = bl2;
                    bl5 = bl3;
                    object16 = object2;
                    object17 = object3;
                    function04 = function02;
                    function16 = function13;
                    object18 = object12;
                    object19 = object;
                    value$iv = function0;
                    $this$cache$iv2.updateRememberedValue(value$iv);
                    object9 = value$iv;
                } else {
                    object9 = it$iv3;
                }
                string2 = (Function0)object9;
                CastOverlayKt.CastOverlay((String)object13, (String)object14, n, (CastPlaybackState)object15, bl4, bl5, object16, object17, function04, function16, object18, (Function0<Unit>)object19, (Function0<Unit>)string2, (Function0<Unit>)$onNavigateBack, function15, $composer, 0, 0, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1191939277);
                $composer.endReplaceGroup();
            }
            if (showLocalControls = !$showLoading && $uiState.getStreamUrl() != null && !$isTransitioning && !$castUi.isCasting()) {
                Object object20;
                Object object21;
                Function0 function05;
                Object object22;
                Function0 function06;
                Object object23;
                Function0 value$iv;
                Function0 function07;
                Function0 function08;
                Function0 function09;
                Function1 function17;
                Function0 function010;
                Function0 function011;
                Function0 invalid$iv22;
                Function0 $this$mapTo$iv$iv;
                Object object24;
                $composer.startReplaceGroup(1192158757);
                $this$cache$iv4 = $uiState.getAnimeName();
                int $onCancelCountdown2 = $uiState.getEpisodeNumber();
                boolean seconds2 = $uiState.isControlsLocked();
                ResolvedServer it$iv22 = $uiState.getCurrentServer();
                List<ResolvedServer> value$iv2 = $uiState.isOfflineMode() ? CollectionsKt.emptyList() : $uiState.getAvailableServers();
                object5 = $uiState.getSelectedLanguage();
                targetEpisode = $uiState.getAvailableLanguages();
                boolean bl6 = $uiState.getHasNextEpisode();
                boolean bl7 = $uiState.getHasPreviousEpisode();
                object4 = $uiState.getVideoScaleMode();
                float f = $uiState.getPlaybackSpeed();
                Object q = $effectiveAnime4KQuality;
                if (!Intrinsics.areEqual((Object)q, (Object)"OFF")) {
                    Object object25;
                    Object v21;
                    block71: {
                        Iterable iterable = (Iterable)Anime4KShaderManager.Quality.getEntries();
                        for (Object element$iv : iterable) {
                            $effectiveAnime4KQuality = (Anime4KShaderManager.Quality)((Object)element$iv);
                            if (!Intrinsics.areEqual((Object)((Enum)$effectiveAnime4KQuality).name(), (Object)q)) continue;
                            v21 = element$iv;
                            break block71;
                        }
                        v21 = null;
                    }
                    if ((object25 = (Anime4KShaderManager.Quality)v21) == null || (object25 = object25.getLabel()) == null) {
                        object25 = q;
                    }
                    Object label = object25;
                    object24 = "4K: " + (String)object25;
                } else {
                    object24 = "4K";
                }
                string2 = object24;
                Iterable $this$map$iv = (Iterable)Anime4KShaderManager.Quality.getEntries();
                q = $this$map$iv;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    void q2;
                    $effectiveAnime4KQuality = (Anime4KShaderManager.Quality)((Object)item$iv$iv);
                    object8 = destination$iv$iv;
                    playerUiState = TuplesKt.to((Object)q2.name(), (Object)q2.getLabel());
                    object8.add(playerUiState);
                }
                $this$cache$iv2 = (List)destination$iv$iv;
                if ($castUi.getAvailable()) {
                    Object object26;
                    void $this$cache$iv5;
                    $composer.startReplaceGroup(1194078401);
                    destination$iv$iv = $composer;
                    boolean invalid$iv22 = $composer.changed((Object)$onToggleDialog);
                    Object it$iv4 = $this$cache$iv5.rememberedValue();
                    if (invalid$iv22 || it$iv4 == Composer.Companion.getEmpty()) {
                        Function0 value$iv3 = () -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$8$0($onToggleDialog);
                        $this$cache$iv5.updateRememberedValue((Object)value$iv3);
                        object26 = value$iv3;
                    } else {
                        object26 = it$iv4;
                    }
                    invalid$iv22 = $this$mapTo$iv$iv = (Function0)object26;
                    $composer.endReplaceGroup();
                    function011 = invalid$iv22;
                } else {
                    $composer.startReplaceGroup(1194127752);
                    $composer.endReplaceGroup();
                    function011 = null;
                }
                $this$map$iv = function011;
                Object object27 = $playbackState;
                Object object28 = $this$cache$iv4;
                int n = $onCancelCountdown2;
                boolean bl8 = $controlsVisible;
                boolean bl9 = seconds2;
                ResolvedServer resolvedServer = it$iv22;
                List<ResolvedServer> list = value$iv2;
                Object object29 = object5;
                Object object30 = targetEpisode;
                boolean bl10 = bl6;
                boolean bl11 = bl7;
                Object object31 = object4;
                Function0 function012 = $onToggleControlsVisibility;
                Function0 function013 = $onPlay;
                Function0 function014 = $onPause;
                Function1 function18 = $onSeekTo;
                Function0 function015 = $onNavigateBack;
                $this$mapTo$iv$iv = $composer;
                boolean invalid$iv = $composer.changedInstance((Object)$uiState) | $composer.changed((Object)$onRequestEpisodeChange);
                Object it$iv5 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv5 == Composer.Companion.getEmpty()) {
                    function010 = function015;
                    function17 = function18;
                    function09 = function014;
                    function08 = function013;
                    function0 = function012;
                    object = object31;
                    boolean bl12 = bl11;
                    boolean bl13 = bl10;
                    function02 = object30;
                    object3 = object29;
                    object2 = list;
                    ResolvedServer resolvedServer2 = resolvedServer;
                    bl2 = bl9;
                    boolean bl14 = bl8;
                    int n4 = n;
                    playerUiState = object28;
                    object8 = object27;
                    function07 = () -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$9$0($uiState, $onRequestEpisodeChange);
                    object27 = object8;
                    object28 = playerUiState;
                    n = n4;
                    bl8 = bl14;
                    bl9 = bl2;
                    resolvedServer = resolvedServer2;
                    list = object2;
                    object29 = object3;
                    object30 = function02;
                    bl10 = bl13;
                    bl11 = bl12;
                    object31 = object;
                    function012 = function0;
                    function013 = function08;
                    function014 = function09;
                    function18 = function17;
                    function015 = function010;
                    value$iv = function07;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object23 = value$iv;
                } else {
                    object23 = it$iv5;
                }
                Function0 function016 = invalid$iv22 = (Function0)object23;
                $this$cache$iv = $composer;
                invalid$iv = $composer.changedInstance((Object)$uiState) | $composer.changed((Object)$onRequestEpisodeChange);
                it$iv5 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv5 == Composer.Companion.getEmpty()) {
                    function07 = function016;
                    function010 = function015;
                    function17 = function18;
                    function09 = function014;
                    function08 = function013;
                    function0 = function012;
                    object = object31;
                    boolean bl15 = bl11;
                    boolean bl16 = bl10;
                    function02 = object30;
                    object3 = object29;
                    object2 = list;
                    ResolvedServer resolvedServer3 = resolvedServer;
                    bl2 = bl9;
                    boolean bl17 = bl8;
                    int n5 = n;
                    playerUiState = object28;
                    object8 = object27;
                    function06 = () -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$10$0($uiState, $onRequestEpisodeChange);
                    object27 = object8;
                    object28 = playerUiState;
                    n = n5;
                    bl8 = bl17;
                    bl9 = bl2;
                    resolvedServer = resolvedServer3;
                    list = object2;
                    object29 = object3;
                    object30 = function02;
                    bl10 = bl16;
                    bl11 = bl15;
                    object31 = object;
                    function012 = function0;
                    function013 = function08;
                    function014 = function09;
                    function18 = function17;
                    function015 = function010;
                    function016 = function07;
                    value$iv = function06;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object22 = value$iv;
                } else {
                    object22 = it$iv5;
                }
                Function0 function017 = invalid$iv22 = (Function0)object22;
                $this$cache$iv = $composer;
                invalid$iv = $composer.changed((Object)$onToggleDialog);
                it$iv5 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv5 == Composer.Companion.getEmpty()) {
                    function06 = function017;
                    function07 = function016;
                    function010 = function015;
                    function17 = function18;
                    function09 = function014;
                    function08 = function013;
                    function0 = function012;
                    object = object31;
                    boolean bl18 = bl11;
                    boolean bl19 = bl10;
                    function02 = object30;
                    object3 = object29;
                    object2 = list;
                    ResolvedServer resolvedServer4 = resolvedServer;
                    bl2 = bl9;
                    boolean bl20 = bl8;
                    int n6 = n;
                    playerUiState = object28;
                    object8 = object27;
                    function05 = () -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$11$0($onToggleDialog);
                    object27 = object8;
                    object28 = playerUiState;
                    n = n6;
                    bl8 = bl20;
                    bl9 = bl2;
                    resolvedServer = resolvedServer4;
                    list = object2;
                    object29 = object3;
                    object30 = function02;
                    bl10 = bl19;
                    bl11 = bl18;
                    object31 = object;
                    function012 = function0;
                    function013 = function08;
                    function014 = function09;
                    function18 = function17;
                    function015 = function010;
                    function016 = function07;
                    function017 = function06;
                    value$iv = function05;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object21 = value$iv;
                } else {
                    object21 = it$iv5;
                }
                Function0 function018 = invalid$iv22 = (Function0)object21;
                $this$cache$iv = $composer;
                invalid$iv = $composer.changed((Object)$onToggleDialog);
                it$iv5 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv5 == Composer.Companion.getEmpty()) {
                    function05 = function018;
                    function06 = function017;
                    function07 = function016;
                    function010 = function015;
                    function17 = function18;
                    function09 = function014;
                    function08 = function013;
                    function0 = function012;
                    object = object31;
                    boolean bl21 = bl11;
                    boolean bl22 = bl10;
                    function02 = object30;
                    object3 = object29;
                    object2 = list;
                    ResolvedServer resolvedServer5 = resolvedServer;
                    bl2 = bl9;
                    boolean bl23 = bl8;
                    int n7 = n;
                    playerUiState = object28;
                    object8 = object27;
                    Function0 function019 = () -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$12$0($onToggleDialog);
                    object27 = object8;
                    object28 = playerUiState;
                    n = n7;
                    bl8 = bl23;
                    bl9 = bl2;
                    resolvedServer = resolvedServer5;
                    list = object2;
                    object29 = object3;
                    object30 = function02;
                    bl10 = bl22;
                    bl11 = bl21;
                    object31 = object;
                    function012 = function0;
                    function013 = function08;
                    function014 = function09;
                    function18 = function17;
                    function015 = function010;
                    function016 = function07;
                    function017 = function06;
                    function018 = function05;
                    value$iv = function019;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object20 = value$iv;
                } else {
                    object20 = it$iv5;
                }
                invalid$iv22 = (Function0)object20;
                CommonPlayerControlsKt.CommonPlayerControls-EMQ2aAM((PlaybackState)object27, (String)object28, n, bl8, bl9, resolvedServer, list, object29, object30, bl10, bl11, object31, (Function0<Unit>)function012, (Function0<Unit>)function013, (Function0<Unit>)function014, (Function1<? super Long, Unit>)function18, (Function0<Unit>)function015, (Function0<Unit>)function016, (Function0<Unit>)function017, (Function0<Unit>)function018, (Function0<Unit>)invalid$iv22, (Function0<Unit>)$onToggleFullscreen, (Function0<Unit>)$onToggleControlsLock, (Function1<? super Float, Unit>)$onSpeedChanged, f, false, null, null, string2, (List<Pair<String, String>>)$this$cache$iv2, (Function1<? super String, Unit>)$onAnime4KSelected, (Function0<Unit>)$this$map$iv, (Function1<? super Function0<Unit>, Unit>)$onControlMenuChanged, null, null, true, (Function1<? super Long, Unit>)$onSeekBy, null, null, (Function2<? super Composer, ? super Integer, Unit>)countdown, controlScale, headerInset, footerLift, $composer, PlaybackState.$stable | ResolvedServer.$stable << 15, 0, 0, 196608, 0, 0xE000000, 204);
                boolean bl24 = $controlsVisible && !$uiState.isControlsLocked();
                $this$cache$iv4 = AnimeLanguage.Companion.fromCode($uiState.getSelectedLanguage());
                AnimeLanguage animeLanguage = $this$cache$iv4;
                if ($this$cache$iv4 == null) {
                    animeLanguage = AnimeLanguage.SUBTITULADO;
                }
                DesktopPlaybackFeedbackKt.DesktopPlaybackFeedback-Bx497Mc($bufferingVisible, bl24, $seekFeedback, animeLanguage.getPrimaryColor-0d7_KjU(), $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1194688109);
                $composer.endReplaceGroup();
            }
            if (!bl && $uiState.getStreamUrl() != null && var1_1 == false) {
                void measurePolicy$iv$iv2;
                void modifier$iv$iv2;
                $composer.startReplaceGroup(1194936605);
                $this$cache$iv4 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                Composer $composer$iv2 = $composer;
                Alignment $onCancelCountdown2 = Alignment.Companion.getTopStart();
                measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$onCancelCountdown2, (boolean)false);
                PlayerError playerError = modifier$iv;
                MeasurePolicy measurePolicy = measurePolicy$iv;
                $composer$iv$iv = $composer$iv2;
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
                $this$cache$iv = ComposeUiNode.Companion.getConstructor();
                Composer $composer$iv$iv$iv = $composer$iv$iv;
                if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv.startReusableNode();
                if ($composer$iv$iv$iv.getInserting()) {
                    $composer$iv$iv$iv.createNode(factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                Composer composer = $composer$iv = $composer$iv$iv$iv;
                BoxScope $this$PlayerOverlayContent_u24lambda_u240_u2413 = (BoxScope)BoxScopeInstance.INSTANCE;
                boolean bl25 = $controlsVisible && !$uiState.isControlsLocked() && !Intrinsics.areEqual((Object)$dialog, (Object)DesktopPlayerDialog.Help.INSTANCE);
                EnterTransition enterTransition2 = EnterExitTransitionKt.fadeIn$default(null, (float)0.0f, (int)3, null);
                ExitTransition exitTransition2 = EnterExitTransitionKt.fadeOut$default(null, (float)0.0f, (int)3, null);
                Modifier modifier = PaddingKt.padding-qDBjuR0$default((Modifier)$this$PlayerOverlayContent_u24lambda_u240_u2413.align((Modifier)Modifier.Companion, Alignment.Companion.getCenterEnd()), (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)16.0f), (float)0.0f, (int)11, null);
                AnimatedVisibilityKt.AnimatedVisibility((boolean)bl25, (Modifier)modifier, (EnterTransition)enterTransition2, (ExitTransition)exitTransition2, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1340616025, (boolean)true, (arg_0, arg_1, arg_2) -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$13$0($onToggleDialog, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)200064, (int)16);
                $composer$iv$iv$iv.endNode();
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1195444013);
                $composer.endReplaceGroup();
            }
            modifier$iv = $uiState.getError();
            if (modifier$iv == null) {
                $composer.startReplaceGroup(1195494139);
                $composer.endReplaceGroup();
            } else {
                PlayerError $onCancelCountdown2;
                $composer.startReplaceGroup(1195494140);
                PlayerError error = $onCancelCountdown2 = modifier$iv;
                if ($onCancelCountdown2.getShouldShowDialog()) {
                    $composer.startReplaceGroup(569506035);
                    PlayerErrorOverlayKt.PlayerErrorOverlay(error, (Function0<Unit>)$onRetry, (Function0<Unit>)$onDismissError, (Function0<Unit>)$onNavigateBack, null, $composer, PlayerError.$stable, 16);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(569713611);
                    $composer.endReplaceGroup();
                }
                $composer.endReplaceGroup();
            }
            if (!showLocalControls && countdown != null) {
                void $composer3;
                Composer $composer$iv3;
                void measurePolicy$iv$iv;
                void modifier$iv$iv3;
                void modifier$iv2;
                void arg0$iv322;
                void contentAlignment$iv;
                $composer.startReplaceGroup(1195812882);
                modifier$iv = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                Alignment $onCancelCountdown2 = Alignment.Companion.getBottomEnd();
                Composer $composer$iv4 = $composer;
                measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
                PlayerError modifier$iv$iv2 = modifier$iv;
                MeasurePolicy measurePolicy$iv$iv2 = measurePolicy$iv;
                $composer$iv$iv = $composer$iv4;
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                Composer $composer$iv$iv$iv = $composer$iv$iv;
                if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv.startReusableNode();
                if ($composer$iv$iv$iv.getInserting()) {
                    $composer$iv$iv$iv.createNode(factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer2 = $composer$iv = $composer$iv$iv$iv;
                BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
                float f = Dp.constructor-impl((float)16.0f);
                float other$iv4 = footerLift;
                Modifier arg0$iv322 = PaddingKt.padding-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)(arg0$iv322 + other$iv4 + 0.0f)), (int)3, null);
                Composer $composer$iv5 = $composer2;
                Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv2, (boolean)false);
                void var73_170 = modifier$iv2;
                MeasurePolicy measurePolicy = measurePolicy$iv2;
                Composer $composer$iv$iv2 = $composer$iv5;
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv3);
                Function0 function020 = ComposeUiNode.Companion.getConstructor();
                Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
                if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv2.startReusableNode();
                if ($composer$iv$iv$iv2.getInserting()) {
                    void factory$iv$iv$iv2;
                    $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv2);
                } else {
                    $composer$iv$iv$iv2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                Composer composer = $composer$iv3 = $composer$iv$iv$iv2;
                BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
                countdown.invoke((Object)$composer3, (Object)0);
                $composer$iv$iv$iv2.endNode();
                $composer$iv$iv$iv.endNode();
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1195992589);
                $composer.endReplaceGroup();
            }
            if ($dialog != null && !($dialog instanceof DesktopPlayerDialog.Points)) {
                Object object32;
                Object object33;
                Object object34;
                Composer $this$cache$iv6;
                void var2_2;
                $composer.startReplaceGroup(1196074677);
                Object object35 = $dialog;
                PlayerUiState playerUiState2 = $uiState;
                void v54 = var2_2;
                Composer contentAlignment$iv = $composer;
                boolean invalid$iv = $composer.changed((Object)$onDismissDialog) | $composer.changedInstance((Object)$dialog) | $composer.changed((Object)$onServerSelected);
                Object it$iv6 = $this$cache$iv6.rememberedValue();
                if (invalid$iv || it$iv6 == Composer.Companion.getEmpty()) {
                    void var86_65 = v54;
                    playerUiState = playerUiState2;
                    object8 = object35;
                    Function1 function19 = arg_0 -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$16$0($onDismissDialog, $dialog, $onServerSelected, arg_0);
                    object35 = object8;
                    playerUiState2 = playerUiState;
                    v54 = var86_65;
                    Function1 value$iv = function19;
                    $this$cache$iv6.updateRememberedValue((Object)value$iv);
                    object34 = value$iv;
                } else {
                    object34 = it$iv6;
                }
                modifier$iv = (Function1)object34;
                Object object36 = modifier$iv;
                $this$cache$iv6 = $composer;
                invalid$iv = $composer.changed((Object)$onDismissDialog) | $composer.changedInstance((Object)$dialog) | $composer.changedInstance((Object)$uiState) | $composer.changed((Object)$onLanguageSelected);
                it$iv6 = $this$cache$iv6.rememberedValue();
                if (invalid$iv || it$iv6 == Composer.Companion.getEmpty()) {
                    Function1 function110 = object36;
                    void var86_66 = v54;
                    playerUiState = playerUiState2;
                    object8 = object35;
                    Function1 function111 = arg_0 -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$17$0($onDismissDialog, $dialog, $uiState, $onLanguageSelected, arg_0);
                    object35 = object8;
                    playerUiState2 = playerUiState;
                    v54 = var86_66;
                    object36 = function110;
                    Function1 value$iv = function111;
                    $this$cache$iv6.updateRememberedValue((Object)value$iv);
                    object33 = value$iv;
                } else {
                    object33 = it$iv6;
                }
                modifier$iv = (Function1)object33;
                Object object37 = modifier$iv;
                $this$cache$iv6 = $composer;
                invalid$iv = $composer.changed((Object)$onDismissDialog) | $composer.changedInstance((Object)$dialog);
                it$iv6 = $this$cache$iv6.rememberedValue();
                if (invalid$iv || it$iv6 == Composer.Companion.getEmpty()) {
                    Function1 function112 = object37;
                    Function1 function113 = object36;
                    void var86_67 = v54;
                    playerUiState = playerUiState2;
                    object8 = object35;
                    Function0 function021 = () -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$18$0($onDismissDialog, $dialog);
                    object35 = object8;
                    playerUiState2 = playerUiState;
                    v54 = var86_67;
                    object36 = function113;
                    object37 = function112;
                    Function0 value$iv = function021;
                    $this$cache$iv6.updateRememberedValue((Object)value$iv);
                    object32 = value$iv;
                } else {
                    object32 = it$iv6;
                }
                modifier$iv = (Function0)object32;
                DesktopPlayerPanelsKt.DesktopPlayerPanel((DesktopPlayerDialog)object35, playerUiState2, (DesktopCastUi)v54, (Function1<? super ResolvedServer, Unit>)object36, (Function1<? super String, Unit>)object37, (Function0<Unit>)modifier$iv, $composer, PlayerUiState.$stable << 3);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1196559021);
                $composer.endReplaceGroup();
            }
            modifier$iv = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Composer $composer$iv6 = $composer;
            Alignment $this$cache$iv7 = Alignment.Companion.getTopStart();
            measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv7, (boolean)false);
            PlayerError value$iv = modifier$iv;
            MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
            $composer$iv$iv = $composer$iv6;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                $composer$iv$iv$iv.createNode(factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer2 = $composer$iv = $composer$iv$iv$iv;
            BoxScope $this$PlayerOverlayContent_u24lambda_u240_u2419 = (BoxScope)BoxScopeInstance.INSTANCE;
            SnackbarHostKt.SnackbarHost((SnackbarHostState)$snackbarHostState, (Modifier)PaddingKt.padding-qDBjuR0$default((Modifier)$this$PlayerOverlayContent_u24lambda_u240_u2419.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomCenter()), (float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)16.0f), (int)7, null), ComposableSingletons$PlayerScreen_desktopKt.INSTANCE.getLambda$-760639544$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)384, (int)0);
            $composer$iv$iv$iv.endNode();
            if ($dialog instanceof DesktopPlayerDialog.Points) {
                void var3_3;
                Object object38;
                $composer.startReplaceGroup(1197276237);
                $this$cache$iv7 = $composer;
                boolean invalid$iv = $composer.changed((Object)$onDismissDialog) | $composer.changedInstance((Object)$dialog);
                Object it$iv7 = $this$cache$iv7.rememberedValue();
                if (invalid$iv || it$iv7 == Composer.Companion.getEmpty()) {
                    value$iv = () -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$20$0($onDismissDialog, $dialog);
                    $this$cache$iv7.updateRememberedValue((Object)value$iv);
                    object38 = value$iv;
                } else {
                    object38 = it$iv7;
                }
                Function0 function022 = (Function0)object38;
                AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0)function022, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1206711996, (boolean)true, (arg_0, arg_1) -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$21($dialog, $onSpendPoint, (PlayerUiState)var3_3, arg_0, arg_1), (Composer)$composer, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)161267202, (boolean)true, (arg_0, arg_1) -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$22($onDismissDialog, $dialog, arg_0, arg_1), (Composer)$composer, (int)54)), null, ComposableSingletons$PlayerScreen_desktopKt.INSTANCE.getLambda$1529246400$KawaiiAnimesKMP_composeApp(), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-2081731297, (boolean)true, (arg_0, arg_1) -> PlayerScreen_desktopKt.PlayerOverlayContent$lambda$0$23($dialog, arg_0, arg_1), (Composer)$composer, (int)54)), null, (long)0L, (long)0L, (long)0L, (long)0L, (float)0.0f, null, (Composer)$composer, (int)1772592, (int)0, (int)16276);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1199336621);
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
    private static final Unit PlayerOverlayContent$lambda$1(DesktopCastUi $castUi, PlayerUiState $uiState, PlaybackState $playbackState, String $effectiveAnime4KQuality, Function0 $onPlay, Function0 $onPause, Function1 $onSeekTo, Function0 $onToggleControlsLock, Function1 $onSpeedChanged, Function1 $onAnime4KSelected, Function0 $onRetry, Function0 $onDismissError, Function0 $onCancelCountdown, Function1 $onServerSelected, Function1 $onLanguageSelected, Function1 $onSpendPoint, boolean $showLoading, boolean $isTransitioning, boolean $controlsVisible, Function0 $onToggleControlsVisibility, boolean $isFullscreen, Function0 $onToggleFullscreen, Function1 $onControlMenuChanged, DesktopPlayerDialog $dialog, Function1 $onToggleDialog, Function1 $onDismissDialog, SnackbarHostState $snackbarHostState, Function0 $onNavigateBack, Function1 $onRequestEpisodeChange, Function1 $onSeekBy, boolean $bufferingVisible, DesktopSeekFeedback $seekFeedback, int $$changed, int $$changed1, int $$changed2, int $$changed3, int $$default, int $$default1, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlayerScreen_desktopKt.PlayerOverlayContent($castUi, (PlayerUiState)var1_1, (PlaybackState)var2_2, (String)var3_3, (Function0<Unit>)$onPlay, (Function0<Unit>)$onPause, (Function1<? super Long, Unit>)$onSeekTo, (Function0<Unit>)$onToggleControlsLock, (Function1<? super Float, Unit>)$onSpeedChanged, (Function1<? super String, Unit>)$onAnime4KSelected, (Function0<Unit>)$onRetry, (Function0<Unit>)$onDismissError, (Function0<Unit>)$onCancelCountdown, (Function1<? super ResolvedServer, Unit>)$onServerSelected, (Function1<? super String, Unit>)$onLanguageSelected, (Function1<? super Integer, Unit>)$onSpendPoint, $showLoading, $isTransitioning, $controlsVisible, (Function0<Unit>)$onToggleControlsVisibility, $isFullscreen, (Function0<Unit>)$onToggleFullscreen, (Function1<? super Function0<Unit>, Unit>)$onControlMenuChanged, $dialog, (Function1<? super DesktopPlayerDialog, Unit>)$onToggleDialog, (Function1<? super DesktopPlayerDialog, Unit>)$onDismissDialog, $snackbarHostState, (Function0<Unit>)$onNavigateBack, (Function1<? super Integer, Unit>)$onRequestEpisodeChange, (Function1<? super Long, Unit>)$onSeekBy, $bufferingVisible, $seekFeedback, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), RecomposeScopeImplKt.updateChangedFlags((int)$$changed1), RecomposeScopeImplKt.updateChangedFlags((int)$$changed2), RecomposeScopeImplKt.updateChangedFlags((int)$$changed3), $$default, $$default1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit KeyboardTutorialButton$lambda$0(Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        PlayerScreen_desktopKt.KeyboardTutorialButton((Function0<Unit>)$onClick, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ boolean access$PlayerScreen$lambda$26(MutableState $isBackNavigationPending$delegate) {
        return PlayerScreen_desktopKt.PlayerScreen$lambda$26((MutableState<Boolean>)$isBackNavigationPending$delegate);
    }

    public static final /* synthetic */ PlayerScreen.PendingNav access$PlayerScreen$lambda$23(MutableState $pendingNavigation$delegate) {
        return PlayerScreen_desktopKt.PlayerScreen$lambda$23((MutableState<PendingNav>)$pendingNavigation$delegate);
    }

    public static final /* synthetic */ PlayerUiState access$PlayerScreen$lambda$2(State $currentUiState$delegate) {
        return PlayerScreen_desktopKt.PlayerScreen$lambda$2((State<PlayerUiState>)$currentUiState$delegate);
    }

    public static final /* synthetic */ boolean access$PlayerScreen$lambda$35(State $canSpendPoints$delegate) {
        return PlayerScreen_desktopKt.PlayerScreen$lambda$35((State<Boolean>)$canSpendPoints$delegate);
    }

    public static final /* synthetic */ DesktopPlayerDialog access$PlayerScreen$lambda$17(MutableState $playerDialog$delegate) {
        return PlayerScreen_desktopKt.PlayerScreen$lambda$17((MutableState<DesktopPlayerDialog>)$playerDialog$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$PlayerScreen$lambda$18(MutableState $playerDialog$delegate, DesktopPlayerDialog desktopPlayerDialog) {
        void var1_1;
        PlayerScreen_desktopKt.PlayerScreen$lambda$18((MutableState<DesktopPlayerDialog>)$playerDialog$delegate, (DesktopPlayerDialog)var1_1);
    }

    public static final /* synthetic */ DesktopCastUi access$PlayerScreen$lambda$21(State $currentCastUi$delegate) {
        return PlayerScreen_desktopKt.PlayerScreen$lambda$21((State<DesktopCastUi>)$currentCastUi$delegate);
    }

    public static final /* synthetic */ Function0 access$PlayerScreen$lambda$33(MutableState $dismissControlMenu$delegate) {
        return PlayerScreen_desktopKt.PlayerScreen$lambda$33((MutableState<Function0<Unit>>)$dismissControlMenu$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$PlayerScreen$requestEpisodeChange(AtomicBoolean preserveDesktopSessionRef, PlayerScreen.changingEpisodeRef.1.1 changingEpisodeRef2, PlayerViewModel $viewModel, PlatformPlayer platformPlayer, Function0 disposeOverlayWindows, State currentCastUi$delegate, State currentUiState$delegate, MutableState pendingNavigation$delegate, int targetEpisode) {
        void var3_3;
        void var2_2;
        var pendingNav;
        int n = targetEpisode;
        MutableState mutableState = pendingNavigation$delegate;
        State state2 = currentUiState$delegate;
        State state3 = currentCastUi$delegate;
        Function0 function0 = disposeOverlayWindows;
        AtomicBoolean atomicBoolean = preserveDesktopSessionRef;
        PlayerScreen_desktopKt.PlayerScreen$lambda$21((State<DesktopCastUi>)state3).getOnPrepareEpisodeChange().invoke((Object)PlayerScreen_desktopKt.PlayerScreen$lambda$2((State<PlayerUiState>)state2).getAnimeId(), (Object)n, (Object)PlayerScreen_desktopKt.PlayerScreen$lambda$2((State<PlayerUiState>)state2).getSelectedLanguage());
        atomicBoolean.set(true);
        pendingNav.setValue(true);
        PlayerViewModel_desktopKt.stopForDesktopNavigation$default$4dda8007((PlayerViewModel)var2_2, (PlatformPlayer)var3_3, null, 2);
        function0.invoke();
        pendingNav = new PendingNav(n, PlayerScreen_desktopKt.PlayerScreen$lambda$2((State<PlayerUiState>)state2).getSelectedLanguage());
        atomicBoolean = mutableState;
        atomicBoolean.setValue(pendingNav);
    }

    public static final /* synthetic */ String access$PlayerScreen$lambda$3(State $playbackWarning$delegate) {
        return PlayerScreen_desktopKt.PlayerScreen$lambda$3((State<String>)$playbackWarning$delegate);
    }

    public static final /* synthetic */ PlaybackState access$PlayerScreen$lambda$1(State $playbackState$delegate) {
        return PlayerScreen_desktopKt.PlayerScreen$lambda$1((State<PlaybackState>)$playbackState$delegate);
    }

    public static final /* synthetic */ boolean access$PlayerScreen$lambda$45(MutableState $controlsVisible$delegate) {
        return PlayerScreen_desktopKt.PlayerScreen$lambda$45((MutableState<Boolean>)$controlsVisible$delegate);
    }

    public static final /* synthetic */ void access$PlayerScreen$lambda$46(MutableState $controlsVisible$delegate, boolean bl) {
        PlayerScreen_desktopKt.PlayerScreen$lambda$46((MutableState<Boolean>)$controlsVisible$delegate, false);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$PlayerScreen$lambda$53(MutableState $hasPlaybackStarted$delegate, boolean bl) {
        void var1_1;
        MutableState mutableState = $hasPlaybackStarted$delegate;
        Boolean bl2 = (boolean)var1_1;
        mutableState.setValue((Object)bl2);
    }

    public static final /* synthetic */ PlayerUiState access$PlayerScreen$lambda$0(State $uiState$delegate) {
        return PlayerScreen_desktopKt.PlayerScreen$lambda$0((State<PlayerUiState>)$uiState$delegate);
    }

    public static final /* synthetic */ DesktopSeekFeedback access$PlayerScreen$lambda$61(MutableState $seekFeedback$delegate) {
        return PlayerScreen_desktopKt.PlayerScreen$lambda$61((MutableState<DesktopSeekFeedback>)$seekFeedback$delegate);
    }

    public static final /* synthetic */ void access$PlayerScreen$lambda$62(MutableState $seekFeedback$delegate, DesktopSeekFeedback desktopSeekFeedback) {
        PlayerScreen_desktopKt.PlayerScreen$lambda$62((MutableState<DesktopSeekFeedback>)$seekFeedback$delegate, null);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$PlayerScreen$lambda$66(MutableState $delayedBuffering$delegate, boolean bl) {
        void var1_1;
        MutableState mutableState = $delayedBuffering$delegate;
        Boolean bl2 = (boolean)var1_1;
        mutableState.setValue((Object)bl2);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$PlayerScreen$lambda$90(MutableState $overlayPlaybackState$delegate, PlaybackState playbackState) {
        void var1_1;
        MutableState mutableState = $overlayPlaybackState$delegate;
        mutableState.setValue((Object)var1_1);
    }

    public static final /* synthetic */ PlaybackState access$PlayerScreen$lambda$87(State $latestPlaybackState$delegate) {
        State state2 = $latestPlaybackState$delegate;
        State state3 = state2;
        state3 = state2;
        return (PlaybackState)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$PlayerScreen$lambda$94$0$syncOverlayBounds(AtomicBoolean overlayClosingRef, Ref.BooleanRef ownerIsActive, PlatformPlayer platformPlayer, Window mainWindow, boolean isWindows, State currentIsFullscreen, JWindow controlsWindow, State currentUiState, State currentDialog, State currentHasPlaybackStarted, AtomicReference loadingWindowRef, State currentCastUi$delegate, State currentControlsVisible, State currentBufferingVisible, State currentSeekFeedback, State currentShowLoading) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$syncOverlayBounds(overlayClosingRef, (Ref.BooleanRef)var1_1, (PlatformPlayer)var2_2, (Window)var3_3, isWindows, (State<Boolean>)currentIsFullscreen, controlsWindow, (State<PlayerUiState>)currentUiState, (State<? extends DesktopPlayerDialog>)currentDialog, (State<Boolean>)currentHasPlaybackStarted, loadingWindowRef, (State<DesktopCastUi>)currentCastUi$delegate, (State<Boolean>)currentControlsVisible, (State<Boolean>)currentBufferingVisible, (State<DesktopSeekFeedback>)currentSeekFeedback, (State<Boolean>)currentShowLoading);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$PlayerScreen$lambda$94$0$hideOverlayWindows(JWindow controlsWindow, AtomicReference loadingWindowRef) {
        void var1_1;
        PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$hideOverlayWindows(controlsWindow, (AtomicReference<JWindow>)var1_1);
    }

    public static final /* synthetic */ Function0 access$PlayerScreen$lambda$86(State $currentToggleControls$delegate) {
        return PlayerScreen_desktopKt.PlayerScreen$lambda$86((State<? extends Function0<Unit>>)$currentToggleControls$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$LinuxPrePlaybackWindow$lambda$0$0$syncBoundsAndVisibility(AtomicBoolean closed, State currentVisible, Component $videoPanel, JWindow loadingWindow2, DisposableEffectScope $this_DisposableEffect) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlayerScreen_desktopKt.LinuxPrePlaybackWindow$lambda$0$0$syncBoundsAndVisibility(closed, (State<Boolean>)var1_1, (Component)var2_2, (JWindow)var3_3, $this_DisposableEffect);
    }

    static {
        Object[] objectArray = new Integer[15];
        Object[] objectArray2 = objectArray;
        objectArray[0] = 32;
        objectArray2[1] = 70;
        objectArray2[2] = 122;
        objectArray2[3] = 27;
        objectArray2[4] = 37;
        objectArray2[5] = 39;
        objectArray2[6] = 38;
        objectArray2[7] = 40;
        objectArray2[8] = 77;
        objectArray2[9] = 78;
        objectArray2[10] = 80;
        objectArray2[11] = 83;
        objectArray2[12] = 76;
        objectArray2[13] = 67;
        objectArray2[14] = 79;
        DESKTOP_PLAYER_SHORTCUT_KEYS = SetsKt.setOf((Object[])objectArray2);
    }
}

