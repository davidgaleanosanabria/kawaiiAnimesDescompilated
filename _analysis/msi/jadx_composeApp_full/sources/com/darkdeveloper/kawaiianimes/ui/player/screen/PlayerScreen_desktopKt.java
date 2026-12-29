package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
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
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.AlertDialog_skikoKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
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
import androidx.compose.runtime.SnapshotMutationPolicy;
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
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.WindowPlacement;
import androidx.compose.ui.window.WindowState;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.savedstate.SavedState;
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
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerUiState;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.ResolvedServer;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.VideoScaleMode;
import com.darkdeveloper.kawaiianimes.ui.theme.KawaiiThemeKt;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import com.darkdeveloper.kawaiianimes.utils.DesktopWindowHelper;
import com.darkdeveloper.kawaiianimes.utils.User32;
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
import java.awt.event.ComponentListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JWindow;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.skiko.SkiaLayerAnalytics;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: PlayerScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000Û\u0001\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\f*\u0001t\u001a\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0000\u001a¨\u0001\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u00182\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0000\u001a\b\u0010\u001e\u001a\u00020\u001fH\u0002\u001a\u008a\u0001\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\t2K\u0010&\u001aG\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(*\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(+\u0012\u0013\u0012\u00110,¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\n0'H\u0007b\u0002\b/b\f\b0\u0012\b\b1\u0012\u0004\b\b(2¢\u0006\u0002\u0010.\u001a{\u00103\u001a\u00020\n2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020,2\b\u00107\u001a\u0004\u0018\u0001082\f\u00109\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010;\u001a\u00020\u00062\u000e\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0=H\u0003b\u0002\b/b\f\b0\u0012\b\b1\u0012\u0004\b\b(2¢\u0006\u0002\u0010?\u001a\u001a\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010B\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u0006H\u0000\u001a\"\u0010D\u001a\u0004\u0018\u00010E2\u0006\u0010F\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u0006H\u0000\u001a*\u0010G\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u00062\b\b\u0002\u0010I\u001a\u00020\u0006H\u0000\u001a\u0018\u0010J\u001a\u00020\u00062\u0006\u0010F\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u0006H\u0000\u001aí\u0003\u0010K\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020,2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00182\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020\n0\u00182\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\n0\u00182\f\u00109\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\n0\u00182\u0012\u0010[\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\n0\u00182\u0012\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u00182\u0006\u0010F\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u00062\u0006\u0010^\u001a\u00020\u00062\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0014\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u001a\u0010`\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u00182\b\u0010a\u001a\u0004\u0018\u00010\u00102\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\u00182\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\u00182\u0006\u0010b\u001a\u00020c2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u00182\u0016\b\u0002\u0010e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0018\u00010\u00182\b\b\u0002\u0010f\u001a\u00020\u00062\n\b\u0002\u0010g\u001a\u0004\u0018\u00010hH\u0001b\u0002\b/b\f\b0\u0012\b\b1\u0012\u0004\b\b(2¢\u0006\u0002\u0010i\u001a-\u0010j\u001a\u00020\n2\f\u0010k\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0003b\u0002\b/b\f\b0\u0012\b\b1\u0012\u0004\b\b(2¢\u0006\u0002\u0010l\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006m²\u0006\n\u0010L\u001a\u00020MX\u008a\u0084\u0002²\u0006\n\u0010N\u001a\u00020OX\u008a\u0084\u0002²\u0006\n\u0010n\u001a\u00020MX\u008a\u0084\u0002²\u0006\f\u0010o\u001a\u0004\u0018\u00010,X\u008a\u0084\u0002²\u0006\n\u0010P\u001a\u00020,X\u008a\u0084\u0002²\u0006\n\u0010p\u001a\u00020,X\u008a\u0084\u0002²\u0006\f\u0010q\u001a\u0004\u0018\u00010\u0010X\u008a\u008e\u0002²\u0006\n\u0010r\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\f\u0010s\u001a\u0004\u0018\u00010tX\u008a\u008e\u0002²\u0006\n\u0010u\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\u0012\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u008a\u008e\u0002²\u0006\n\u0010v\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\n\u0010w\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010^\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010x\u001a\u00020\u0002X\u008a\u008e\u0002²\u0006\n\u0010B\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\f\u0010g\u001a\u0004\u0018\u00010hX\u008a\u008e\u0002²\u0006\n\u0010y\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\u0016\u0010z\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0018X\u008a\u0084\u0002²\u0006\u0016\u0010{\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0018X\u008a\u0084\u0002²\u0006\u0016\u0010|\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u0018X\u008a\u0084\u0002²\u0006\u0010\u0010}\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\n\u0010~\u001a\u00020OX\u008a\u0084\u0002²\u0006\n\u0010\u007f\u001a\u00020OX\u008a\u008e\u0002"}, d2 = {"DESKTOP_PLAYER_SHORTCUT_KEYS", "", "", "DESKTOP_OP_ED_SKIP_MS", "", "handleDesktopControlMenuShortcut", "", "keyCode", "dismiss", "Lkotlin/Function0;", "", "dispatchDesktopPlayerShortcut", "event", "Ljava/awt/event/KeyEvent;", "dismissControlMenu", "activeDialog", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog;", "castUi", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi;", "playbackShortcutsBlocked", "isFullscreen", "onToggleFullscreen", "onBack", "onEpisodeStep", "Lkotlin/Function1;", "onToggleDialog", "onDismissDialog", "onLocalShortcut", "DESKTOP_OVERLAY_PROGRESS_INTERVAL_MS", "DESKTOP_OVERLAY_BOUNDS_FALLBACK_MS", "createLinuxLoadingComposePanel", "Landroidx/compose/ui/awt/ComposePanel;", "PlayerScreen", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel;", "route", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;", "onNavigateBack", "onNavigateToEpisode", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "animeId", "episodeNumber", "", "languageCode", "(Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel;Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "LinuxPrePlaybackWindow", "videoPanel", "Ljava/awt/Component;", "selectedLanguage", "blockingError", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "onRetry", "onDismissError", "visible", "windowRef", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljavax/swing/JWindow;", "(Ljava/awt/Component;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLjava/util/concurrent/atomic/AtomicReference;Landroidx/compose/runtime/Composer;I)V", "linuxBlockingErrorSurface", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/LinuxBlockingErrorSurface;", "hasPlaybackStarted", "hasBlockingError", "linuxPrePlaybackOverlayContent", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/LinuxPrePlaybackOverlayContent;", "showLoading", "shouldShowDesktopControlsWindow", "overlayIsNeeded", "isCasting", "shouldShowDesktopLoadingWindow", "PlayerOverlayContent", "uiState", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;", "playbackState", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;", "effectiveAnime4KQuality", "onPlay", "onPause", "onSeekTo", "onToggleControlsLock", "onSpeedChanged", "", "onAnime4KSelected", "onCancelCountdown", "onServerSelected", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;", "onLanguageSelected", "onSpendPoint", "isTransitioning", "controlsVisible", "onToggleControlsVisibility", "onControlMenuChanged", "dialog", "snackbarHostState", "Landroidx/compose/material3/SnackbarHostState;", "onRequestEpisodeChange", "onSeekBy", "bufferingVisible", "seekFeedback", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopSeekFeedback;", "(Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZZLkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/SnackbarHostState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopSeekFeedback;Landroidx/compose/runtime/Composer;IIIIII)V", "KeyboardTutorialButton", "onClick", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "currentUiState", "playbackWarning", "currentEffectiveAnime4KQuality", "playerDialog", "currentCastUi", "pendingNavigation", "com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$PendingNav", "isBackNavigationPending", "canSpendPoints", "isBorderlessFullscreen", "controlsInteractionVersion", "delayedBuffering", "seekTo", "seekBy", "togglePlayerDialog", "currentToggleControls", "latestPlaybackState", "overlayPlaybackState"})
@SourceDebugExtension({"SMAP\nPlayerScreen.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt\n+ 2 Inject.kt\norg/koin/compose/InjectKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 10 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 14 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 15 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 16 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 17 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 18 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,1747:1\n90#2:1748\n88#2,4:1749\n92#2:1756\n1128#3,3:1753\n1131#3,3:1757\n1047#3,6:1760\n1047#3,6:1766\n1047#3,6:1772\n1047#3,6:1778\n1047#3,6:1784\n1047#3,6:1790\n1047#3,6:1796\n1047#3,6:1802\n1047#3,6:1808\n1047#3,6:1814\n1047#3,3:1827\n1050#3,3:1831\n1047#3,6:1834\n1047#3,6:1840\n1047#3,6:1846\n1047#3,6:1852\n1047#3,6:1858\n1047#3,6:1864\n1047#3,6:1870\n1047#3,6:1876\n1047#3,6:1882\n1047#3,6:1888\n1047#3,6:1894\n1047#3,6:1900\n1047#3,6:1906\n1047#3,6:1914\n1047#3,6:1920\n1047#3,6:1926\n1047#3,6:1932\n1047#3,6:1938\n1047#3,6:1944\n1047#3,6:1950\n1047#3,6:1956\n1047#3,6:1962\n1047#3,6:1969\n1047#3,6:1975\n1047#3,6:1981\n1047#3,6:1987\n1047#3,6:1993\n1047#3,6:1999\n1047#3,6:2005\n1047#3,6:2011\n1047#3,6:2017\n1047#3,6:2023\n1047#3,6:2029\n1047#3,6:2035\n1047#3,6:2041\n1047#3,6:2047\n1047#3,6:2085\n1047#3,6:2091\n1047#3,6:2097\n1047#3,6:2103\n1047#3,6:2109\n1047#3,6:2115\n1047#3,6:2121\n1047#3,6:2127\n1047#3,6:2133\n1047#3,6:2139\n1047#3,6:2145\n1047#3,6:2151\n1047#3,6:2157\n1047#3,6:2163\n1047#3,6:2169\n1047#3,6:2179\n1047#3,6:2185\n1047#3,3:2198\n1050#3,3:2202\n1047#3,6:2205\n1047#3,6:2211\n1047#3,6:2217\n1047#3,6:2223\n1047#3,6:2229\n1047#3,6:2235\n1047#3,6:2241\n1047#3,6:2247\n1047#3,6:2318\n1047#3,6:2324\n1047#3,6:2330\n1047#3,6:2336\n1047#3,6:2342\n1047#3,6:2348\n1047#3,6:2354\n1047#3,6:2360\n1047#3,6:2366\n1047#3,6:2372\n1047#3,6:2378\n1047#3,6:2384\n1047#3,6:2390\n1047#3,6:2396\n1047#3,6:2402\n1047#3,6:2408\n1047#3,6:2446\n1047#3,6:2452\n1047#3,6:2458\n1047#3,6:2464\n1047#3,6:2470\n1047#3,6:2476\n1047#3,6:2482\n1047#3,6:2488\n1047#3,6:2494\n1047#3,6:2500\n1047#3,6:2506\n1047#3,6:2512\n1047#3,6:2518\n1047#3,6:2524\n1047#3,6:2534\n1047#3,6:2540\n1047#3,6:2546\n1047#3,6:2552\n1047#3,6:2558\n1047#3,6:2564\n1047#3,6:2570\n1047#3,6:2576\n1047#3,6:2582\n1047#3,6:2588\n1047#3,6:2594\n1047#3,6:2600\n1047#3,6:2606\n1047#3,6:2612\n1047#3,6:2618\n1047#3,6:2624\n1047#3,6:2691\n1047#3,6:2699\n1047#3,6:2707\n1047#3,6:2713\n1047#3,6:2766\n1047#3,6:2772\n1047#3,6:2779\n1047#3,6:2785\n1047#3,6:2797\n1047#3,6:2803\n1047#3,6:2809\n1047#3,6:2815\n1047#3,6:2821\n1047#3,6:2937\n1047#3,6:2943\n1047#3,6:2949\n1047#3,6:2992\n869#4:1820\n866#4,6:1821\n869#4:2191\n866#4,6:2192\n867#5:1830\n867#5:2201\n75#6:1912\n75#6:1913\n1#7:1968\n70#8:2053\n67#8,9:2054\n77#8:2178\n70#8:2414\n67#8,9:2415\n77#8:2533\n70#8:2655\n68#8,8:2656\n77#8:2690\n70#8:2827\n67#8,9:2828\n77#8:2863\n70#8:2864\n68#8,8:2865\n70#8:2897\n67#8,9:2898\n77#8:2932\n77#8:2936\n70#8:2955\n67#8,9:2956\n77#8:2991\n81#9,6:2063\n88#9,6:2078\n96#9:2177\n81#9,6:2424\n88#9,6:2439\n96#9:2532\n81#9,6:2664\n88#9,6:2679\n96#9:2689\n81#9,6:2730\n88#9,6:2745\n96#9:2756\n81#9,6:2837\n88#9,6:2852\n96#9:2862\n81#9,6:2873\n88#9,6:2888\n81#9,6:2907\n88#9,6:2922\n96#9:2931\n96#9:2935\n81#9,6:2965\n88#9,6:2980\n96#9:2990\n402#10,9:2069\n411#10:2084\n412#10,2:2175\n402#10,9:2430\n411#10:2445\n412#10,2:2530\n402#10,9:2670\n411#10:2685\n412#10,2:2687\n402#10,9:2736\n411#10:2751\n412#10,2:2754\n402#10,9:2843\n411#10:2858\n412#10,2:2860\n402#10,9:2879\n411#10:2894\n402#10,9:2913\n411#10,3:2928\n412#10,2:2933\n402#10,9:2971\n411#10:2986\n412#10,2:2988\n142#11:2253\n142#11:2254\n142#11:2654\n142#11:2686\n142#11:2697\n142#11:2705\n142#11:2706\n142#11:2752\n142#11:2753\n142#11:2758\n142#11:2760\n142#11:2763\n142#11:2778\n142#11:2859\n142#11:2895\n142#11:2987\n85#12:2255\n85#12:2256\n85#12:2257\n85#12:2258\n85#12:2259\n85#12:2260\n85#12:2261\n117#12,2:2262\n85#12:2264\n85#12:2265\n117#12,2:2266\n85#12:2268\n117#12,2:2269\n85#12:2271\n117#12,2:2272\n85#12:2274\n85#12:2275\n117#12,2:2276\n85#12:2278\n117#12,2:2279\n85#12:2281\n117#12,2:2282\n85#12:2284\n117#12,2:2285\n85#12:2287\n117#12,2:2288\n85#12:2290\n117#12,2:2291\n85#12:2293\n85#12:2294\n85#12:2295\n85#12:2296\n85#12:2297\n85#12:2298\n117#12,2:2299\n237#13,5:2301\n237#13,5:2308\n237#13,5:2313\n237#13,5:2630\n237#13,5:2649\n2598#14,2:2306\n4253#15,12:2635\n296#16,2:2647\n296#16,2:2791\n1745#16:2793\n1820#16,3:2794\n82#17:2698\n78#17:2759\n64#17:2761\n82#17:2762\n64#17:2764\n82#17:2765\n61#17:2896\n87#18:2719\n83#18,10:2720\n94#18:2757\n*S KotlinDebug\n*F\n+ 1 PlayerScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt\n*L\n242#1:1748\n242#1:1749,4\n242#1:1756\n242#1:1753,3\n242#1:1757,3\n246#1:1760,6\n249#1:1766,6\n254#1:1772,6\n262#1:1778,6\n267#1:1784,6\n268#1:1790,6\n269#1:1796,6\n270#1:1802,6\n272#1:1808,6\n300#1:1814,6\n301#1:1827,3\n301#1:1831,3\n302#1:1834,6\n303#1:1840,6\n309#1:1846,6\n320#1:1852,6\n322#1:1858,6\n327#1:1864,6\n330#1:1870,6\n337#1:1876,6\n351#1:1882,6\n368#1:1888,6\n370#1:1894,6\n375#1:1900,6\n403#1:1906,6\n425#1:1914,6\n428#1:1920,6\n473#1:1926,6\n482#1:1932,6\n483#1:1938,6\n485#1:1944,6\n496#1:1950,6\n499#1:1956,6\n508#1:1962,6\n520#1:1969,6\n542#1:1975,6\n545#1:1981,6\n554#1:1987,6\n555#1:1993,6\n562#1:1999,6\n566#1:2005,6\n581#1:2011,6\n600#1:2017,6\n634#1:2023,6\n642#1:2029,6\n645#1:2035,6\n656#1:2041,6\n696#1:2047,6\n741#1:2085,6\n765#1:2091,6\n766#1:2097,6\n771#1:2103,6\n772#1:2109,6\n774#1:2115,6\n775#1:2121,6\n776#1:2127,6\n777#1:2133,6\n778#1:2139,6\n779#1:2145,6\n792#1:2151,6\n783#1:2157,6\n786#1:2163,6\n788#1:2169,6\n805#1:2179,6\n806#1:2185,6\n872#1:2198,3\n872#1:2202,3\n874#1:2205,6\n881#1:2211,6\n883#1:2217,6\n897#1:2223,6\n901#1:2229,6\n925#1:2235,6\n1267#1:2241,6\n1298#1:2247,6\n831#1:2318,6\n832#1:2324,6\n837#1:2330,6\n838#1:2336,6\n840#1:2342,6\n841#1:2348,6\n842#1:2354,6\n843#1:2360,6\n844#1:2366,6\n845#1:2372,6\n861#1:2378,6\n849#1:2384,6\n855#1:2390,6\n857#1:2396,6\n981#1:2402,6\n982#1:2408,6\n991#1:2446,6\n992#1:2452,6\n997#1:2458,6\n998#1:2464,6\n1000#1:2470,6\n1001#1:2476,6\n1002#1:2482,6\n1003#1:2488,6\n1004#1:2494,6\n1005#1:2500,6\n1018#1:2506,6\n1009#1:2512,6\n1012#1:2518,6\n1014#1:2524,6\n1049#1:2534,6\n1050#1:2540,6\n1051#1:2546,6\n1052#1:2552,6\n1053#1:2558,6\n1055#1:2564,6\n1056#1:2570,6\n1057#1:2576,6\n1058#1:2582,6\n1059#1:2588,6\n1060#1:2594,6\n1064#1:2600,6\n1067#1:2606,6\n1069#1:2612,6\n1070#1:2618,6\n1073#1:2624,6\n1517#1:2691,6\n1607#1:2699,6\n1693#1:2707,6\n1711#1:2713,6\n1488#1:2766,6\n1489#1:2772,6\n1535#1:2779,6\n1536#1:2785,6\n1579#1:2797,6\n1560#1:2803,6\n1561#1:2809,6\n1562#1:2815,6\n1563#1:2821,6\n1635#1:2937,6\n1639#1:2943,6\n1643#1:2949,6\n1667#1:2992,6\n301#1:1820\n301#1:1821,6\n872#1:2191\n872#1:2192,6\n301#1:1830\n872#1:2201\n420#1:1912\n421#1:1913\n732#1:2053\n732#1:2054,9\n732#1:2178\n974#1:2414\n974#1:2415,9\n974#1:2533\n1494#1:2655\n1494#1:2656,8\n1494#1:2690\n1598#1:2827\n1598#1:2828,9\n1598#1:2863\n1625#1:2864\n1625#1:2865,8\n1626#1:2897\n1626#1:2898,9\n1626#1:2932\n1625#1:2936\n1648#1:2955\n1648#1:2956,9\n1648#1:2991\n732#1:2063,6\n732#1:2078,6\n732#1:2177\n974#1:2424,6\n974#1:2439,6\n974#1:2532\n1494#1:2664,6\n1494#1:2679,6\n1494#1:2689\n1670#1:2730,6\n1670#1:2745,6\n1670#1:2756\n1598#1:2837,6\n1598#1:2852,6\n1598#1:2862\n1625#1:2873,6\n1625#1:2888,6\n1626#1:2907,6\n1626#1:2922,6\n1626#1:2931\n1625#1:2935\n1648#1:2965,6\n1648#1:2980,6\n1648#1:2990\n732#1:2069,9\n732#1:2084\n732#1:2175,2\n974#1:2430,9\n974#1:2445\n974#1:2530,2\n1494#1:2670,9\n1494#1:2685\n1494#1:2687,2\n1670#1:2736,9\n1670#1:2751\n1670#1:2754,2\n1598#1:2843,9\n1598#1:2858\n1598#1:2860,2\n1625#1:2879,9\n1625#1:2894\n1626#1:2913,9\n1626#1:2928,3\n1625#1:2933,2\n1648#1:2971,9\n1648#1:2986\n1648#1:2988,2\n1723#1:2253\n1725#1:2254\n1502#1:2654\n1496#1:2686\n1523#1:2697\n1700#1:2705\n1701#1:2706\n1673#1:2752\n1681#1:2753\n1476#1:2758\n1477#1:2760\n1478#1:2763\n1491#1:2778\n1605#1:2859\n1626#1:2895\n1653#1:2987\n238#1:2255\n239#1:2256\n240#1:2257\n243#1:2258\n244#1:2259\n245#1:2260\n302#1:2261\n302#1:2262,2\n311#1:2264\n320#1:2265\n320#1:2266,2\n322#1:2268\n322#1:2269,2\n368#1:2271\n368#1:2272,2\n369#1:2274\n425#1:2275\n425#1:2276,2\n482#1:2278\n482#1:2279,2\n483#1:2281\n483#1:2282,2\n496#1:2284\n496#1:2285,2\n542#1:2287\n542#1:2288,2\n554#1:2290\n554#1:2291,2\n562#1:2293\n566#1:2294\n581#1:2295\n874#1:2296\n880#1:2297\n881#1:2298\n881#1:2299,2\n429#1:2301,5\n697#1:2308,5\n724#1:2313,5\n1238#1:2630,5\n1374#1:2649,5\n707#1:2306,2\n1301#1:2635,12\n1302#1:2647,2\n1571#1:2791,2\n1575#1:2793\n1575#1:2794,3\n1523#1:2698\n1476#1:2759\n1477#1:2761\n1477#1:2762\n1478#1:2764\n1478#1:2765\n1626#1:2896\n1670#1:2719\n1670#1:2720,10\n1670#1:2757\n*E\n"})
public final class PlayerScreen_desktopKt {
    private static final Set<Integer> DESKTOP_PLAYER_SHORTCUT_KEYS = SetsKt.setOf(new Integer[]{32, 70, 122, 27, 37, 39, 38, 40, 77, 78, 80, 83, 76, 67, 79});
    private static final long DESKTOP_OP_ED_SKIP_MS = 85000;
    private static final long DESKTOP_OVERLAY_PROGRESS_INTERVAL_MS = 250;
    private static final long DESKTOP_OVERLAY_BOUNDS_FALLBACK_MS = 500;

    private static final Unit PlayerScreen$lambda$96(PlayerViewModel $viewModel, PlayerKey $route, Function0 $onNavigateBack, Function3 $onNavigateToEpisode, int $$changed, Composer $composer, int $force) {
        PlayerScreen($viewModel, $route, $onNavigateBack, $onNavigateToEpisode, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit LinuxPrePlaybackWindow$lambda$1(Component $videoPanel, String $selectedLanguage, PlayerError $blockingError, Function0 $onRetry, Function0 $onDismissError, Function0 $onNavigateBack, boolean $visible, AtomicReference $windowRef, int $$changed, Composer $composer, int $force) {
        LinuxPrePlaybackWindow($videoPanel, $selectedLanguage, $blockingError, $onRetry, $onDismissError, $onNavigateBack, $visible, $windowRef, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$1(DesktopCastUi $castUi, PlayerUiState $uiState, PlaybackState $playbackState, String $effectiveAnime4KQuality, Function0 $onPlay, Function0 $onPause, Function1 $onSeekTo, Function0 $onToggleControlsLock, Function1 $onSpeedChanged, Function1 $onAnime4KSelected, Function0 $onRetry, Function0 $onDismissError, Function0 $onCancelCountdown, Function1 $onServerSelected, Function1 $onLanguageSelected, Function1 $onSpendPoint, boolean $showLoading, boolean $isTransitioning, boolean $controlsVisible, Function0 $onToggleControlsVisibility, boolean $isFullscreen, Function0 $onToggleFullscreen, Function1 $onControlMenuChanged, DesktopPlayerDialog $dialog, Function1 $onToggleDialog, Function1 $onDismissDialog, SnackbarHostState $snackbarHostState, Function0 $onNavigateBack, Function1 $onRequestEpisodeChange, Function1 $onSeekBy, boolean $bufferingVisible, DesktopSeekFeedback $seekFeedback, int $$changed, int $$changed1, int $$changed2, int $$changed3, int $$default, int $$default1, Composer $composer, int $force) {
        PlayerOverlayContent($castUi, $uiState, $playbackState, $effectiveAnime4KQuality, $onPlay, $onPause, $onSeekTo, $onToggleControlsLock, $onSpeedChanged, $onAnime4KSelected, $onRetry, $onDismissError, $onCancelCountdown, $onServerSelected, $onLanguageSelected, $onSpendPoint, $showLoading, $isTransitioning, $controlsVisible, $onToggleControlsVisibility, $isFullscreen, $onToggleFullscreen, $onControlMenuChanged, $dialog, $onToggleDialog, $onDismissDialog, $snackbarHostState, $onNavigateBack, $onRequestEpisodeChange, $onSeekBy, $bufferingVisible, $seekFeedback, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), RecomposeScopeImplKt.updateChangedFlags($$changed1), RecomposeScopeImplKt.updateChangedFlags($$changed2), RecomposeScopeImplKt.updateChangedFlags($$changed3), $$default, $$default1);
        return Unit.INSTANCE;
    }

    private static final Unit KeyboardTutorialButton$lambda$0(Function0 $onClick, int $$changed, Composer $composer, int $force) {
        KeyboardTutorialButton($onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static boolean handleDesktopControlMenuShortcut(int keyCode, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "dismiss");
        if (keyCode != 27) {
            return false;
        }
        function0.invoke();
        return true;
    }

    private static final ComposePanel createLinuxLoadingComposePanel() {
        return new ComposePanel((SkiaLayerAnalytics) null, (SavedState) null, new RenderSettings.SwingGraphics(), (CoroutineContext) null, 11, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0500  */
    /* JADX WARN: Code duplicated, block: B:275:0x0e2c  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 957716761, startOffset = 9323, endOffset = 59710)
    @Composable
    public static final void PlayerScreen(PlayerViewModel viewModel, PlayerKey route, Function0<Unit> function0, Function3<? super Integer, ? super Integer, ? super String, Unit> function3, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        boolean z;
        Object obj15;
        Object obj16;
        Object obj17;
        Object obj18;
        Object obj19;
        Object obj20;
        Object obj21;
        Object obj22;
        Object obj23;
        Object obj24;
        Object obj25;
        Object obj26;
        boolean zPlayerScreen$lambda$40;
        Object obj27;
        Object obj28;
        Object obj29;
        Object obj30;
        Object obj31;
        Object obj32;
        Object obj33;
        Object obj34;
        boolean z2;
        Object obj35;
        Object obj36;
        Object obj37;
        Object obj38;
        Object obj39;
        Object obj40;
        Object obj41;
        Object obj42;
        Object obj43;
        Object obj44;
        Object obj45;
        Object obj46;
        Object obj47;
        Object obj48;
        Object obj49;
        Object obj50;
        Object obj51;
        Object obj52;
        Object obj53;
        Object obj54;
        Object obj55;
        Object obj56;
        Object obj57;
        Object obj58;
        Object obj59;
        Object obj60;
        Object obj61;
        Object obj62;
        Object obj63;
        Object obj64;
        Object obj65;
        Object obj66;
        Object obj67;
        Object obj68;
        Object obj69;
        Object obj70;
        Object obj71;
        Object obj72;
        Object obj73;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(function0, "onNavigateBack");
        Intrinsics.checkNotNullParameter(function3, "onNavigateToEpisode");
        Composer $composer2 = $composer.startRestartGroup(957716761);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 2048 : 1024;
        }
        if ($composer2.shouldExecute(($dirty & 1155) != 1154, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(957716761, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen (PlayerScreen.desktop.kt:236)");
            }
            State uiState$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State playbackState$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getPlaybackState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State currentUiState$delegate = SnapshotStateKt.rememberUpdatedState(PlayerScreen$lambda$0(uiState$delegate), $composer2, PlayerUiState.$stable);
            Scope scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
            boolean invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
            Object it$iv$iv = $composer2.rememberedValue();
            if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(PlatformPlayer.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv);
                obj = value$iv$iv;
            } else {
                obj = it$iv$iv;
            }
            PlatformPlayer platformPlayer = (PlatformPlayer) obj;
            State playbackWarning$delegate = FlowExtKt.collectAsStateWithLifecycle(platformPlayer.getWarning$KawaiiAnimesKMP_composeApp(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State effectiveAnime4KQuality$delegate = FlowExtKt.collectAsStateWithLifecycle(platformPlayer.getEffectiveAnime4KQuality$KawaiiAnimesKMP_composeApp(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State currentEffectiveAnime4KQuality$delegate = SnapshotStateKt.rememberUpdatedState(PlayerScreen$lambda$4(effectiveAnime4KQuality$delegate), $composer2, 0);
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                DesktopPlayerSessionPreferences desktopPlayerSessionPreferences = DesktopPlayerSessionPreferences.INSTANCE;
                Object value$iv = DesktopPlayerSessionPreferences.getAnime4KQuality();
                $composer2.updateRememberedValue(value$iv);
                obj2 = value$iv;
            } else {
                obj2 = it$iv;
            }
            String retainedAnime4KQuality = (String) obj2;
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                DesktopPlayerSessionPreferences desktopPlayerSessionPreferences2 = DesktopPlayerSessionPreferences.INSTANCE;
                Object value$iv2 = Boolean.valueOf(DesktopPlayerSessionPreferences.isFullscreen());
                $composer2.updateRememberedValue(value$iv2);
                obj3 = value$iv2;
            } else {
                obj3 = it$iv2;
            }
            boolean retainedFullscreen = ((Boolean) obj3).booleanValue();
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new AtomicBoolean(false);
                $composer2.updateRememberedValue(value$iv3);
                obj4 = value$iv3;
            } else {
                obj4 = it$iv3;
            }
            AtomicBoolean preserveDesktopSessionRef = (AtomicBoolean) obj4;
            DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
            boolean isMac = DesktopPlatform.isMacOS();
            DesktopPlatform desktopPlatform2 = DesktopPlatform.INSTANCE;
            boolean isWindows = DesktopPlatform.isWindows();
            DesktopPlatform desktopPlatform3 = DesktopPlatform.INSTANCE;
            boolean isLinux = DesktopPlatform.isLinux();
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = Boolean.valueOf(isWindows);
                $composer2.updateRememberedValue(value$iv4);
                obj5 = value$iv4;
            } else {
                obj5 = it$iv4;
            }
            boolean useOverlayWindow = ((Boolean) obj5).booleanValue();
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new AtomicReference(null);
                $composer2.updateRememberedValue(value$iv5);
                obj6 = value$iv5;
            } else {
                obj6 = it$iv5;
            }
            AtomicReference controlsWindowRef = (AtomicReference) obj6;
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = new AtomicReference(null);
                $composer2.updateRememberedValue(value$iv6);
                obj7 = value$iv6;
            } else {
                obj7 = it$iv6;
            }
            AtomicReference loadingWindowRef = (AtomicReference) obj7;
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = new AtomicReference(null);
                $composer2.updateRememberedValue(value$iv7);
                obj8 = value$iv7;
            } else {
                obj8 = it$iv7;
            }
            AtomicReference overlaySyncRef = (AtomicReference) obj8;
            Object it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv8 = new AtomicBoolean(false);
                $composer2.updateRememberedValue(value$iv8);
                obj9 = value$iv8;
            } else {
                obj9 = it$iv8;
            }
            AtomicBoolean overlayClosingRef = (AtomicBoolean) obj9;
            boolean invalid$iv = $composer2.changedInstance(overlayClosingRef) | $composer2.changedInstance(controlsWindowRef) | $composer2.changedInstance(loadingWindowRef);
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv || it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv9 = () -> {
                    return PlayerScreen$lambda$14$0(r0, r1, r2);
                };
                $composer2.updateRememberedValue(value$iv9);
                obj10 = value$iv9;
            } else {
                obj10 = it$iv9;
            }
            Function0 disposeOverlayWindows = (Function0) obj10;
            Object it$iv10 = $composer2.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv10 = new SnackbarHostState();
                $composer2.updateRememberedValue(value$iv10);
                obj11 = value$iv10;
            } else {
                obj11 = it$iv10;
            }
            SnackbarHostState snackbarHostState = (SnackbarHostState) obj11;
            Object it$iv$iv2 = $composer2.rememberedValue();
            if (it$iv$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv$iv2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv2);
                obj12 = value$iv$iv2;
            } else {
                obj12 = it$iv$iv2;
            }
            CoroutineScope scope = (CoroutineScope) obj12;
            Object it$iv11 = $composer2.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv11 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv11);
                obj13 = value$iv11;
            } else {
                obj13 = it$iv11;
            }
            MutableState playerDialog$delegate = (MutableState) obj13;
            Object it$iv12 = $composer2.rememberedValue();
            if (it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv12 = (v1) -> {
                    return PlayerScreen$lambda$19$0(r0, v1);
                };
                $composer2.updateRememberedValue(value$iv12);
                obj14 = value$iv12;
            } else {
                obj14 = it$iv12;
            }
            Function1 dismissPlayerDialog = (Function1) obj14;
            PlayerViewModel playerViewModel = viewModel;
            PlayerUiState playerUiStatePlayerScreen$lambda$0 = PlayerScreen$lambda$0(uiState$delegate);
            PlaybackState playbackStatePlayerScreen$lambda$1 = PlayerScreen$lambda$1(playbackState$delegate);
            PlatformPlayer platformPlayer2 = platformPlayer;
            SnackbarHostState snackbarHostState2 = snackbarHostState;
            if (Intrinsics.areEqual(PlayerScreen$lambda$17(playerDialog$delegate), DesktopPlayerDialog.Cast.INSTANCE)) {
                PlayerError error = PlayerScreen$lambda$0(uiState$delegate).getError();
                boolean z3 = error != null && error.getShouldShowDialog();
                if (z3) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            Object it$iv13 = $composer2.rememberedValue();
            if (it$iv13 == Composer.Companion.getEmpty()) {
                Object value$iv13 = () -> {
                    return PlayerScreen$lambda$20$0(r0);
                };
                playerViewModel = playerViewModel;
                playerUiStatePlayerScreen$lambda$0 = playerUiStatePlayerScreen$lambda$0;
                playbackStatePlayerScreen$lambda$1 = playbackStatePlayerScreen$lambda$1;
                platformPlayer2 = platformPlayer2;
                snackbarHostState2 = snackbarHostState2;
                z = z;
                $composer2.updateRememberedValue(value$iv13);
                obj15 = value$iv13;
            } else {
                obj15 = it$iv13;
            }
            int i = 1597440 | PlayerViewModel.$stable | (14 & $dirty) | (PlayerUiState.$stable << 3);
            int i2 = PlaybackState.$stable;
            DesktopCastUi castUi = DesktopCastUiKt.rememberDesktopCastUi(playerViewModel, playerUiStatePlayerScreen$lambda$0, playbackStatePlayerScreen$lambda$1, platformPlayer2, snackbarHostState2, z, (Function0) obj15, $composer2, i | (PlatformPlayer.$stable << 9));
            State currentCastUi$delegate = SnapshotStateKt.rememberUpdatedState(castUi, $composer2, 0);
            Object it$iv14 = $composer2.rememberedValue();
            if (it$iv14 == Composer.Companion.getEmpty()) {
                Object value$iv14 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv14);
                obj16 = value$iv14;
            } else {
                obj16 = it$iv14;
            }
            MutableState pendingNavigation$delegate = (MutableState) obj16;
            Object it$iv15 = $composer2.rememberedValue();
            if (it$iv15 == Composer.Companion.getEmpty()) {
                Object value$iv15 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv15);
                obj17 = value$iv15;
            } else {
                obj17 = it$iv15;
            }
            MutableState isBackNavigationPending$delegate = (MutableState) obj17;
            Object it$iv16 = $composer2.rememberedValue();
            if (it$iv16 == Composer.Companion.getEmpty()) {
                Object value$iv16 = new PlayerScreen_desktopKt$PlayerScreen$changingEpisodeRef$1$1();
                $composer2.updateRememberedValue(value$iv16);
                obj18 = value$iv16;
            } else {
                obj18 = it$iv16;
            }
            PlayerScreen_desktopKt$PlayerScreen$changingEpisodeRef$1$1 changingEpisodeRef = (PlayerScreen_desktopKt$PlayerScreen$changingEpisodeRef$1$1) obj18;
            Boolean boolValueOf = Boolean.valueOf(PlayerScreen$lambda$26(isBackNavigationPending$delegate));
            boolean invalid$iv2 = ($dirty & 896) == 256;
            Object it$iv17 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv17 == Composer.Companion.getEmpty()) {
                Object value$iv17 = (Function2) new PlayerScreen_desktopKt$PlayerScreen$1$1(function0, isBackNavigationPending$delegate, null);
                boolValueOf = boolValueOf;
                $composer2.updateRememberedValue(value$iv17);
                obj19 = value$iv17;
            } else {
                obj19 = it$iv17;
            }
            EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj19, $composer2, 0);
            boolean invalid$iv3 = $composer2.changedInstance(preserveDesktopSessionRef) | $composer2.changedInstance(changingEpisodeRef) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel))) | $composer2.changedInstance(platformPlayer) | $composer2.changed(currentCastUi$delegate) | $composer2.changed(disposeOverlayWindows);
            Object it$iv18 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv18 == Composer.Companion.getEmpty()) {
                Object value$iv18 = () -> {
                    return PlayerScreen$lambda$30$0(r0, r1, r2, r3, r4, r5, r6);
                };
                $composer2.updateRememberedValue(value$iv18);
                obj20 = value$iv18;
            } else {
                obj20 = it$iv18;
            }
            Function0 safeNavigateBack = (Function0) obj20;
            PendingNav pendingNavPlayerScreen$lambda$23 = PlayerScreen$lambda$23(pendingNavigation$delegate);
            boolean invalid$iv4 = (($dirty & 7168) == 2048) | $composer2.changed(currentUiState$delegate);
            Object it$iv19 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv19 == Composer.Companion.getEmpty()) {
                Object value$iv19 = (Function2) new PlayerScreen_desktopKt$PlayerScreen$2$1(function3, pendingNavigation$delegate, currentUiState$delegate, null);
                pendingNavPlayerScreen$lambda$23 = pendingNavPlayerScreen$lambda$23;
                $composer2.updateRememberedValue(value$iv19);
                obj21 = value$iv19;
            } else {
                obj21 = it$iv19;
            }
            EffectsKt.LaunchedEffect(pendingNavPlayerScreen$lambda$23, (Function2) obj21, $composer2, 0);
            Object it$iv20 = $composer2.rememberedValue();
            if (it$iv20 == Composer.Companion.getEmpty()) {
                Object value$iv20 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv20);
                obj22 = value$iv20;
            } else {
                obj22 = it$iv20;
            }
            MutableState dismissControlMenu$delegate = (MutableState) obj22;
            State canSpendPoints$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCanSpendPoints(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            Boolean boolValueOf2 = Boolean.valueOf(PlayerScreen$lambda$35(canSpendPoints$delegate));
            boolean invalid$iv5 = $composer2.changed(canSpendPoints$delegate);
            Object it$iv21 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv21 == Composer.Companion.getEmpty()) {
                Object value$iv21 = (Function2) new PlayerScreen_desktopKt$PlayerScreen$3$1(canSpendPoints$delegate, playerDialog$delegate, null);
                boolValueOf2 = boolValueOf2;
                $composer2.updateRememberedValue(value$iv21);
                obj23 = value$iv21;
            } else {
                obj23 = it$iv21;
            }
            EffectsKt.LaunchedEffect(boolValueOf2, (Function2) obj23, $composer2, 0);
            Unit unit = Unit.INSTANCE;
            boolean invalid$iv6 = (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel))) | $composer2.changedInstance(scope) | $composer2.changed(currentUiState$delegate) | $composer2.changedInstance(platformPlayer) | $composer2.changed(currentCastUi$delegate) | $composer2.changedInstance(preserveDesktopSessionRef) | $composer2.changedInstance(changingEpisodeRef) | $composer2.changed(disposeOverlayWindows);
            Object it$iv22 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv22 == Composer.Companion.getEmpty()) {
                Object value$iv22 = (Function2) new PlayerScreen_desktopKt$PlayerScreen$4$1(viewModel, scope, platformPlayer, snackbarHostState, currentUiState$delegate, currentCastUi$delegate, dismissControlMenu$delegate, playerDialog$delegate, preserveDesktopSessionRef, changingEpisodeRef, disposeOverlayWindows, pendingNavigation$delegate, null);
                unit = unit;
                $composer2.updateRememberedValue(value$iv22);
                obj24 = value$iv22;
            } else {
                obj24 = it$iv22;
            }
            EffectsKt.LaunchedEffect(unit, (Function2) obj24, $composer2, 6);
            String strPlayerScreen$lambda$3 = PlayerScreen$lambda$3(playbackWarning$delegate);
            boolean invalid$iv7 = $composer2.changed(playbackWarning$delegate) | $composer2.changedInstance(platformPlayer);
            Object it$iv23 = $composer2.rememberedValue();
            if (invalid$iv7 || it$iv23 == Composer.Companion.getEmpty()) {
                Object value$iv23 = (Function2) new PlayerScreen_desktopKt$PlayerScreen$5$1(playbackWarning$delegate, snackbarHostState, platformPlayer, null);
                strPlayerScreen$lambda$3 = strPlayerScreen$lambda$3;
                $composer2.updateRememberedValue(value$iv23);
                obj25 = value$iv23;
            } else {
                obj25 = it$iv23;
            }
            EffectsKt.LaunchedEffect(strPlayerScreen$lambda$3, (Function2) obj25, $composer2, 0);
            CompositionLocal this_$iv = MainKt.getLocalWindowState();
            WindowState windowState = (WindowState) $composer2.consume(this_$iv);
            CompositionLocal this_$iv2 = LocalAwtWindowKt.getLocalAwtWindow();
            Window playerWindow = (Window) $composer2.consume(this_$iv2);
            Object it$iv24 = $composer2.rememberedValue();
            if (it$iv24 == Composer.Companion.getEmpty()) {
                Object value$iv24 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(retainedFullscreen), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv24);
                obj26 = value$iv24;
            } else {
                obj26 = it$iv24;
            }
            MutableState isBorderlessFullscreen$delegate = (MutableState) obj26;
            if (isMac) {
                zPlayerScreen$lambda$40 = windowState.getPlacement() == WindowPlacement.Fullscreen;
            } else {
                zPlayerScreen$lambda$40 = PlayerScreen$lambda$40(isBorderlessFullscreen$delegate);
            }
            boolean isFullscreen = zPlayerScreen$lambda$40;
            Unit unit2 = Unit.INSTANCE;
            boolean invalid$iv8 = $composer2.changed(disposeOverlayWindows) | $composer2.changedInstance(changingEpisodeRef) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel))) | $composer2.changedInstance(platformPlayer) | $composer2.changed(currentCastUi$delegate) | $composer2.changedInstance(preserveDesktopSessionRef) | $composer2.changed(isMac) | $composer2.changedInstance(windowState) | $composer2.changedInstance(playerWindow);
            Object it$iv25 = $composer2.rememberedValue();
            if (invalid$iv8 || it$iv25 == Composer.Companion.getEmpty()) {
                Object value$iv25 = (v9) -> {
                    return PlayerScreen$lambda$42$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, v9);
                };
                unit2 = unit2;
                $composer2.updateRememberedValue(value$iv25);
                obj27 = value$iv25;
            } else {
                obj27 = it$iv25;
            }
            EffectsKt.DisposableEffect(unit2, (Function1) obj27, $composer2, 6);
            boolean isEnded = PlayerScreen$lambda$1(playbackState$delegate).isEnded();
            Boolean boolValueOf3 = Boolean.valueOf(PlayerScreen$lambda$1(playbackState$delegate).isPlaying());
            Boolean boolValueOf4 = Boolean.valueOf(isEnded);
            boolean invalid$iv9 = $composer2.changed(playbackState$delegate) | $composer2.changed(isEnded);
            Object it$iv26 = $composer2.rememberedValue();
            if (invalid$iv9 || it$iv26 == Composer.Companion.getEmpty()) {
                Object value$iv26 = (Function2) new PlayerScreen_desktopKt$PlayerScreen$7$1(isEnded, playbackState$delegate, null);
                boolValueOf3 = boolValueOf3;
                boolValueOf4 = boolValueOf4;
                $composer2.updateRememberedValue(value$iv26);
                obj28 = value$iv26;
            } else {
                obj28 = it$iv26;
            }
            EffectsKt.LaunchedEffect(boolValueOf3, boolValueOf4, (Function2) obj28, $composer2, 0);
            Object it$iv27 = $composer2.rememberedValue();
            if (it$iv27 == Composer.Companion.getEmpty()) {
                Object value$iv27 = SnapshotStateKt.mutableStateOf$default(Boolean.TRUE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv27);
                obj29 = value$iv27;
            } else {
                obj29 = it$iv27;
            }
            MutableState controlsVisible$delegate = (MutableState) obj29;
            Object it$iv28 = $composer2.rememberedValue();
            if (it$iv28 == Composer.Companion.getEmpty()) {
                Object value$iv28 = SnapshotStateKt.mutableStateOf$default(0, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv28);
                obj30 = value$iv28;
            } else {
                obj30 = it$iv28;
            }
            MutableState controlsInteractionVersion$delegate = (MutableState) obj30;
            boolean controlsObscured = (PlayerScreen$lambda$33(dismissControlMenu$delegate) == null && PlayerScreen$lambda$17(playerDialog$delegate) == null) ? false : true;
            Boolean boolValueOf5 = Boolean.valueOf(PlayerScreen$lambda$45(controlsVisible$delegate));
            Boolean boolValueOf6 = Boolean.valueOf(PlayerScreen$lambda$1(playbackState$delegate).isPlaying());
            Integer numValueOf = Integer.valueOf(PlayerScreen$lambda$48(controlsInteractionVersion$delegate));
            Boolean boolValueOf7 = Boolean.valueOf(controlsObscured);
            boolean invalid$iv10 = $composer2.changed(playbackState$delegate) | $composer2.changed(controlsObscured);
            Object it$iv29 = $composer2.rememberedValue();
            if (invalid$iv10 || it$iv29 == Composer.Companion.getEmpty()) {
                Object value$iv29 = (Function2) new PlayerScreen_desktopKt$PlayerScreen$8$1(controlsObscured, controlsVisible$delegate, playbackState$delegate, null);
                boolValueOf5 = boolValueOf5;
                boolValueOf6 = boolValueOf6;
                numValueOf = numValueOf;
                boolValueOf7 = boolValueOf7;
                $composer2.updateRememberedValue(value$iv29);
                obj31 = value$iv29;
            } else {
                obj31 = it$iv29;
            }
            EffectsKt.LaunchedEffect(boolValueOf5, boolValueOf6, numValueOf, boolValueOf7, (Function2) obj31, $composer2, 0);
            Object it$iv30 = $composer2.rememberedValue();
            if (it$iv30 == Composer.Companion.getEmpty()) {
                Object value$iv30 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv30);
                obj32 = value$iv30;
            } else {
                obj32 = it$iv30;
            }
            MutableState hasPlaybackStarted$delegate = (MutableState) obj32;
            Boolean boolValueOf8 = Boolean.valueOf(PlayerScreen$lambda$1(playbackState$delegate).isPlaying());
            Boolean boolValueOf9 = Boolean.valueOf(PlayerScreen$lambda$1(playbackState$delegate).isBuffering());
            Long lValueOf = Long.valueOf(PlayerScreen$lambda$1(playbackState$delegate).getDurationMs());
            boolean invalid$iv11 = $composer2.changed(playbackState$delegate);
            Object it$iv31 = $composer2.rememberedValue();
            if (invalid$iv11 || it$iv31 == Composer.Companion.getEmpty()) {
                Object value$iv31 = (Function2) new PlayerScreen_desktopKt$PlayerScreen$9$1(playbackState$delegate, hasPlaybackStarted$delegate, null);
                boolValueOf8 = boolValueOf8;
                boolValueOf9 = boolValueOf9;
                lValueOf = lValueOf;
                $composer2.updateRememberedValue(value$iv31);
                obj33 = value$iv31;
            } else {
                obj33 = it$iv31;
            }
            EffectsKt.LaunchedEffect(boolValueOf8, boolValueOf9, lValueOf, (Function2) obj33, $composer2, 0);
            Boolean boolValueOf10 = Boolean.valueOf(PlayerScreen$lambda$0(uiState$delegate).isLoading());
            String streamUrl = PlayerScreen$lambda$0(uiState$delegate).getStreamUrl();
            boolean invalid$iv12 = $composer2.changed(uiState$delegate);
            Object it$iv32 = $composer2.rememberedValue();
            if (invalid$iv12 || it$iv32 == Composer.Companion.getEmpty()) {
                Object value$iv32 = (Function2) new PlayerScreen_desktopKt$PlayerScreen$10$1(uiState$delegate, hasPlaybackStarted$delegate, null);
                boolValueOf10 = boolValueOf10;
                streamUrl = streamUrl;
                $composer2.updateRememberedValue(value$iv32);
                obj34 = value$iv32;
            } else {
                obj34 = it$iv32;
            }
            EffectsKt.LaunchedEffect(boolValueOf10, streamUrl, (Function2) obj34, $composer2, 0);
            if (!castUi.isCasting()) {
                if ((!PlayerScreen$lambda$0(uiState$delegate).isLoading() || PlayerScreen$lambda$0(uiState$delegate).getStreamUrl() != null) && (PlayerScreen$lambda$0(uiState$delegate).getStreamUrl() == null || PlayerScreen$lambda$52(hasPlaybackStarted$delegate))) {
                    PlayerError error2 = PlayerScreen$lambda$0(uiState$delegate).getError();
                    boolean z4 = error2 != null && error2.getShouldShowDialog();
                    z2 = z4 && !PlayerScreen$lambda$52(hasPlaybackStarted$delegate);
                }
            }
            boolean showLoading = z2;
            PlayerError error3 = PlayerScreen$lambda$0(uiState$delegate).getError();
            PlayerError playerError = (error3 == null || !error3.getShouldShowDialog()) ? null : error3;
            PlayerError blockingPlaybackError = playerError;
            DesktopPlayerDialog visibleDialog = !(blockingPlaybackError != null) ? PlayerScreen$lambda$17(playerDialog$delegate) : null;
            Boolean boolValueOf11 = Boolean.valueOf(blockingPlaybackError != null);
            boolean invalid$iv13 = $composer2.changedInstance(blockingPlaybackError);
            Object it$iv33 = $composer2.rememberedValue();
            if (invalid$iv13 || it$iv33 == Composer.Companion.getEmpty()) {
                Object value$iv33 = (Function2) new PlayerScreen_desktopKt$PlayerScreen$11$1(blockingPlaybackError, dismissControlMenu$delegate, playerDialog$delegate, null);
                boolValueOf11 = boolValueOf11;
                $composer2.updateRememberedValue(value$iv33);
                obj35 = value$iv33;
            } else {
                obj35 = it$iv33;
            }
            EffectsKt.LaunchedEffect(boolValueOf11, (Function2) obj35, $composer2, 0);
            LinuxBlockingErrorSurface linuxErrorSurface = linuxBlockingErrorSurface(PlayerScreen$lambda$52(hasPlaybackStarted$delegate), blockingPlaybackError != null);
            PlayerError blockingPrePlaybackError = linuxErrorSurface == LinuxBlockingErrorSurface.PRE_PLAYBACK_WINDOW ? blockingPlaybackError : null;
            LinuxPrePlaybackOverlayContent linuxPrePlaybackContent = linuxPrePlaybackOverlayContent(showLoading, PlayerScreen$lambda$52(hasPlaybackStarted$delegate), blockingPrePlaybackError != null);
            boolean isTransitioning = PlayerScreen$lambda$23(pendingNavigation$delegate) != null || PlayerScreen$lambda$26(isBackNavigationPending$delegate);
            boolean invalid$iv14 = (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changed(viewModel))) | $composer2.changed(PlayerScreen$lambda$0(uiState$delegate).getStreamUrl()) | $composer2.changed(castUi.isCasting());
            Object it$iv34 = $composer2.rememberedValue();
            if (invalid$iv14 || it$iv34 == Composer.Companion.getEmpty()) {
                Object value$iv34 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv34);
                obj36 = value$iv34;
            } else {
                obj36 = it$iv34;
            }
            MutableState seekFeedback$delegate = (MutableState) obj36;
            DesktopSeekFeedback desktopSeekFeedbackPlayerScreen$lambda$61 = PlayerScreen$lambda$61(seekFeedback$delegate);
            boolean invalid$iv15 = $composer2.changed(seekFeedback$delegate);
            Object it$iv35 = $composer2.rememberedValue();
            if (invalid$iv15 || it$iv35 == Composer.Companion.getEmpty()) {
                Object value$iv35 = (Function2) new PlayerScreen_desktopKt$PlayerScreen$12$1(seekFeedback$delegate, null);
                desktopSeekFeedbackPlayerScreen$lambda$61 = desktopSeekFeedbackPlayerScreen$lambda$61;
                $composer2.updateRememberedValue(value$iv35);
                obj37 = value$iv35;
            } else {
                obj37 = it$iv35;
            }
            EffectsKt.LaunchedEffect(desktopSeekFeedbackPlayerScreen$lambda$61, (Function2) obj37, $composer2, DesktopSeekFeedback.$stable);
            boolean z5 = !showLoading && !isTransitioning && blockingPlaybackError == null && visibleDialog == null && PlayerScreen$lambda$0(uiState$delegate).getCountdownSeconds() == null && !castUi.isCasting();
            boolean canShowFeedback = z5;
            boolean buffering = z5 && PlayerScreen$lambda$1(playbackState$delegate).isBuffering();
            boolean invalid$iv16 = (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changed(viewModel))) | $composer2.changed(PlayerScreen$lambda$0(uiState$delegate).getStreamUrl());
            Object it$iv36 = $composer2.rememberedValue();
            if (invalid$iv16 || it$iv36 == Composer.Companion.getEmpty()) {
                Object value$iv36 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv36);
                obj38 = value$iv36;
            } else {
                obj38 = it$iv36;
            }
            MutableState delayedBuffering$delegate = (MutableState) obj38;
            PlayerViewModel playerViewModel2 = viewModel;
            String streamUrl2 = PlayerScreen$lambda$0(uiState$delegate).getStreamUrl();
            Boolean boolValueOf12 = Boolean.valueOf(buffering);
            boolean invalid$iv17 = $composer2.changed(buffering) | $composer2.changed(delayedBuffering$delegate);
            Object it$iv37 = $composer2.rememberedValue();
            if (invalid$iv17 || it$iv37 == Composer.Companion.getEmpty()) {
                Object value$iv37 = (Function2) new PlayerScreen_desktopKt$PlayerScreen$13$1(buffering, delayedBuffering$delegate, null);
                playerViewModel2 = playerViewModel2;
                streamUrl2 = streamUrl2;
                boolValueOf12 = boolValueOf12;
                $composer2.updateRememberedValue(value$iv37);
                obj39 = value$iv37;
            } else {
                obj39 = it$iv37;
            }
            EffectsKt.LaunchedEffect(playerViewModel2, streamUrl2, boolValueOf12, (Function2) obj39, $composer2, PlayerViewModel.$stable | (14 & $dirty));
            boolean bufferingVisible = buffering && PlayerScreen$lambda$65(delayedBuffering$delegate);
            DesktopSeekFeedback visibleSeekFeedback = canShowFeedback && !PlayerScreen$lambda$0(uiState$delegate).isControlsLocked() ? PlayerScreen$lambda$61(seekFeedback$delegate) : null;
            boolean invalid$iv18 = $composer2.changed(seekFeedback$delegate) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel)));
            Object it$iv38 = $composer2.rememberedValue();
            if (invalid$iv18 || it$iv38 == Composer.Companion.getEmpty()) {
                Object value$iv38 = (v2) -> {
                    return PlayerScreen$lambda$69$0(r0, r1, v2);
                };
                $composer2.updateRememberedValue(value$iv38);
                obj40 = value$iv38;
            } else {
                obj40 = it$iv38;
            }
            State seekTo$delegate = SnapshotStateKt.rememberUpdatedState((Function1) obj40, $composer2, 0);
            boolean invalid$iv19 = $composer2.changedInstance(platformPlayer) | $composer2.changed(seekTo$delegate) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel))) | $composer2.changed(seekFeedback$delegate);
            Object it$iv39 = $composer2.rememberedValue();
            if (invalid$iv19 || it$iv39 == Composer.Companion.getEmpty()) {
                Object value$iv39 = (v4) -> {
                    return PlayerScreen$lambda$71$0(r0, r1, r2, r3, v4);
                };
                $composer2.updateRememberedValue(value$iv39);
                obj41 = value$iv39;
            } else {
                obj41 = it$iv39;
            }
            State seekBy$delegate = SnapshotStateKt.rememberUpdatedState((Function1) obj41, $composer2, 0);
            boolean invalid$iv20 = $composer2.changed(showLoading) | $composer2.changed(isTransitioning) | $composer2.changedInstance(blockingPlaybackError) | $composer2.changed(castUi) | $composer2.changed(uiState$delegate) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel)));
            Object it$iv40 = $composer2.rememberedValue();
            if (invalid$iv20 || it$iv40 == Composer.Companion.getEmpty()) {
                Object value$iv40 = (v8) -> {
                    return PlayerScreen$lambda$73$0(r0, r1, r2, r3, r4, r5, r6, r7, v8);
                };
                $composer2.updateRememberedValue(value$iv40);
                obj42 = value$iv40;
            } else {
                obj42 = it$iv40;
            }
            State togglePlayerDialog$delegate = SnapshotStateKt.rememberUpdatedState((Function1) obj42, $composer2, 0);
            boolean invalid$iv21 = $composer2.changed(isMac) | $composer2.changedInstance(windowState) | $composer2.changed(isWindows) | $composer2.changed(isLinux) | $composer2.changedInstance(playerWindow) | $composer2.changedInstance(platformPlayer);
            Object it$iv41 = $composer2.rememberedValue();
            if (invalid$iv21 || it$iv41 == Composer.Companion.getEmpty()) {
                Object value$iv41 = () -> {
                    return PlayerScreen$lambda$75$0(r0, r1, r2, r3, r4, r5, r6);
                };
                $composer2.updateRememberedValue(value$iv41);
                obj43 = value$iv41;
            } else {
                obj43 = it$iv41;
            }
            Function0 onToggleFullscreen = (Function0) obj43;
            boolean invalid$iv22 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv42 = $composer2.rememberedValue();
            if (invalid$iv22 || it$iv42 == Composer.Companion.getEmpty()) {
                Object value$iv42 = (v1) -> {
                    return PlayerScreen$lambda$76$0(r0, v1);
                };
                $composer2.updateRememberedValue(value$iv42);
                obj44 = value$iv42;
            } else {
                obj44 = it$iv42;
            }
            Function1 onAnime4KSelected = (Function1) obj44;
            PlayerViewModel playerViewModel3 = viewModel;
            boolean invalid$iv23 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv43 = $composer2.rememberedValue();
            if (invalid$iv23 || it$iv43 == Composer.Companion.getEmpty()) {
                Object value$iv43 = (Function2) new PlayerScreen_desktopKt$PlayerScreen$14$1(viewModel, retainedAnime4KQuality, null);
                playerViewModel3 = playerViewModel3;
                $composer2.updateRememberedValue(value$iv43);
                obj45 = value$iv43;
            } else {
                obj45 = it$iv43;
            }
            EffectsKt.LaunchedEffect(playerViewModel3, (Function2) obj45, $composer2, PlayerViewModel.$stable | (14 & $dirty));
            String streamUrl3 = PlayerScreen$lambda$0(uiState$delegate).getStreamUrl();
            Long lValueOf2 = Long.valueOf(PlayerScreen$lambda$1(playbackState$delegate).getDurationMs());
            boolean invalid$iv24 = $composer2.changed(uiState$delegate) | $composer2.changed(playbackState$delegate) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel)));
            Object it$iv44 = $composer2.rememberedValue();
            if (invalid$iv24 || it$iv44 == Composer.Companion.getEmpty()) {
                Object value$iv44 = (Function2) new PlayerScreen_desktopKt$PlayerScreen$15$1(viewModel, uiState$delegate, playbackState$delegate, null);
                streamUrl3 = streamUrl3;
                lValueOf2 = lValueOf2;
                $composer2.updateRememberedValue(value$iv44);
                obj46 = value$iv44;
            } else {
                obj46 = it$iv44;
            }
            EffectsKt.LaunchedEffect(streamUrl3, lValueOf2, (Function2) obj46, $composer2, 0);
            boolean invalid$iv25 = $composer2.changedInstance(blockingPlaybackError) | $composer2.changed(castUi) | $composer2.changed(showLoading) | $composer2.changed(isTransitioning) | $composer2.changed(uiState$delegate) | $composer2.changed(isFullscreen) | $composer2.changed(onToggleFullscreen) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel))) | $composer2.changed(safeNavigateBack) | $composer2.changed(togglePlayerDialog$delegate) | $composer2.changed(playbackState$delegate) | $composer2.changed(seekBy$delegate) | $composer2.changedInstance(platformPlayer);
            Object it$iv45 = $composer2.rememberedValue();
            if (invalid$iv25 || it$iv45 == Composer.Companion.getEmpty()) {
                Object value$iv45 = (v18) -> {
                    return PlayerScreen$lambda$79$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, v18);
                };
                $composer2.updateRememberedValue(value$iv45);
                obj47 = value$iv45;
            } else {
                obj47 = it$iv45;
            }
            State currentShortcutHandler = SnapshotStateKt.rememberUpdatedState((Function1) obj47, $composer2, 0);
            Window window = playerWindow;
            boolean invalid$iv26 = $composer2.changedInstance(playerWindow) | $composer2.changed(currentShortcutHandler);
            Object it$iv46 = $composer2.rememberedValue();
            if (invalid$iv26 || it$iv46 == Composer.Companion.getEmpty()) {
                Object value$iv46 = (v2) -> {
                    return PlayerScreen$lambda$80$0(r0, r1, v2);
                };
                window = window;
                $composer2.updateRememberedValue(value$iv46);
                obj48 = value$iv46;
            } else {
                obj48 = it$iv46;
            }
            EffectsKt.DisposableEffect(window, (Function1) obj48, $composer2, 0);
            Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.Companion.getBlack-0d7_KjU(), (Shape) null, 2, (Object) null);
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
            if (isTransitioning) {
                $composer2.startReplaceGroup(-1556284433);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1556886329);
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                boolean invalid$iv27 = $composer2.changed(isLinux) | $composer2.changedInstance(platformPlayer);
                Object it$iv47 = $composer2.rememberedValue();
                if (invalid$iv27 || it$iv47 == Composer.Companion.getEmpty()) {
                    Object value$iv47 = () -> {
                        return PlayerScreen$lambda$81$0$0(r0, r1);
                    };
                    $composer2.updateRememberedValue(value$iv47);
                    obj73 = value$iv47;
                } else {
                    obj73 = it$iv47;
                }
                SwingPanel_desktopKt.SwingPanel((Function0) obj73, modifierFillMaxSize$default, (Function1) null, $composer2, 48, 4);
                $composer2.endReplaceGroup();
            }
            if (isMac) {
                $composer2.startReplaceGroup(-1556006053);
                PlayerUiState playerUiStatePlayerScreen$lambda$1 = PlayerScreen$lambda$0(uiState$delegate);
                PlaybackState playbackStatePlayerScreen$lambda$2 = PlayerScreen$lambda$1(playbackState$delegate);
                String strPlayerScreen$lambda$4 = PlayerScreen$lambda$4(effectiveAnime4KQuality$delegate);
                boolean invalid$iv28 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv48 = $composer2.rememberedValue();
                if (invalid$iv28 || it$iv48 == Composer.Companion.getEmpty()) {
                    Object value$iv48 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$17$2$1(viewModel);
                    $composer2.updateRememberedValue(value$iv48);
                    obj59 = value$iv48;
                } else {
                    obj59 = it$iv48;
                }
                Function0 function1 = (KFunction) obj59;
                boolean invalid$iv29 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv49 = $composer2.rememberedValue();
                if (invalid$iv29 || it$iv49 == Composer.Companion.getEmpty()) {
                    Object value$iv49 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$17$3$1(viewModel);
                    $composer2.updateRememberedValue(value$iv49);
                    obj60 = value$iv49;
                } else {
                    obj60 = it$iv49;
                }
                Function0 function2 = (KFunction) obj60;
                Function1<Long, Unit> function1PlayerScreen$lambda$70 = PlayerScreen$lambda$70(seekTo$delegate);
                Function1<Long, Unit> function1PlayerScreen$lambda$72 = PlayerScreen$lambda$72(seekBy$delegate);
                boolean invalid$iv30 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv50 = $composer2.rememberedValue();
                if (invalid$iv30 || it$iv50 == Composer.Companion.getEmpty()) {
                    Object value$iv50 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$17$4$1(viewModel);
                    $composer2.updateRememberedValue(value$iv50);
                    obj61 = value$iv50;
                } else {
                    obj61 = it$iv50;
                }
                Function0 function4 = (KFunction) obj61;
                boolean invalid$iv31 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv51 = $composer2.rememberedValue();
                if (invalid$iv31 || it$iv51 == Composer.Companion.getEmpty()) {
                    Object value$iv51 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$17$5$1(viewModel);
                    $composer2.updateRememberedValue(value$iv51);
                    obj62 = value$iv51;
                } else {
                    obj62 = it$iv51;
                }
                Function1 function5 = (KFunction) obj62;
                boolean invalid$iv32 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv52 = $composer2.rememberedValue();
                if (invalid$iv32 || it$iv52 == Composer.Companion.getEmpty()) {
                    Object value$iv52 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$17$6$1(viewModel);
                    $composer2.updateRememberedValue(value$iv52);
                    obj63 = value$iv52;
                } else {
                    obj63 = it$iv52;
                }
                Function0 function6 = (KFunction) obj63;
                boolean invalid$iv33 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv53 = $composer2.rememberedValue();
                if (invalid$iv33 || it$iv53 == Composer.Companion.getEmpty()) {
                    Object value$iv53 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$17$7$1(viewModel);
                    $composer2.updateRememberedValue(value$iv53);
                    obj64 = value$iv53;
                } else {
                    obj64 = it$iv53;
                }
                Function0 function7 = (KFunction) obj64;
                boolean invalid$iv34 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv54 = $composer2.rememberedValue();
                if (invalid$iv34 || it$iv54 == Composer.Companion.getEmpty()) {
                    Object value$iv54 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$17$8$1(viewModel);
                    $composer2.updateRememberedValue(value$iv54);
                    obj65 = value$iv54;
                } else {
                    obj65 = it$iv54;
                }
                Function0 function8 = (KFunction) obj65;
                boolean invalid$iv35 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv55 = $composer2.rememberedValue();
                if (invalid$iv35 || it$iv55 == Composer.Companion.getEmpty()) {
                    Object value$iv55 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$17$9$1(viewModel);
                    $composer2.updateRememberedValue(value$iv55);
                    obj66 = value$iv55;
                } else {
                    obj66 = it$iv55;
                }
                Function1 function9 = (KFunction) obj66;
                boolean invalid$iv36 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv56 = $composer2.rememberedValue();
                if (invalid$iv36 || it$iv56 == Composer.Companion.getEmpty()) {
                    Object value$iv56 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$17$10$1(viewModel);
                    $composer2.updateRememberedValue(value$iv56);
                    obj67 = value$iv56;
                } else {
                    obj67 = it$iv56;
                }
                Function1 function10 = (KFunction) obj67;
                boolean invalid$iv37 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv57 = $composer2.rememberedValue();
                if (invalid$iv37 || it$iv57 == Composer.Companion.getEmpty()) {
                    Object value$iv57 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$17$11$1(viewModel);
                    $composer2.updateRememberedValue(value$iv57);
                    obj68 = value$iv57;
                } else {
                    obj68 = it$iv57;
                }
                Function1 function11 = (KFunction) obj68;
                boolean zPlayerScreen$lambda$45 = PlayerScreen$lambda$45(controlsVisible$delegate);
                boolean invalid$iv38 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv58 = $composer2.rememberedValue();
                if (invalid$iv38 || it$iv58 == Composer.Companion.getEmpty()) {
                    Object value$iv58 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$17$12$1(viewModel);
                    $composer2.updateRememberedValue(value$iv58);
                    obj69 = value$iv58;
                } else {
                    obj69 = it$iv58;
                }
                Function1 function12 = (KFunction) obj69;
                DesktopCastUi desktopCastUi = castUi;
                PlayerUiState playerUiState = playerUiStatePlayerScreen$lambda$1;
                PlaybackState playbackState = playbackStatePlayerScreen$lambda$2;
                String str = strPlayerScreen$lambda$4;
                Function0 function13 = function1;
                Function0 function14 = function2;
                Function1<Long, Unit> function15 = function1PlayerScreen$lambda$70;
                Function0 function16 = function4;
                Function1 function17 = function5;
                Function1 function18 = onAnime4KSelected;
                Function0 function19 = function6;
                Function0 function20 = function7;
                Function0 function21 = function8;
                Function1 function22 = function9;
                Function1 function23 = function10;
                Function1 function24 = function11;
                boolean z6 = showLoading;
                boolean z7 = isTransitioning;
                boolean z8 = zPlayerScreen$lambda$45;
                Object it$iv59 = $composer2.rememberedValue();
                if (it$iv59 == Composer.Companion.getEmpty()) {
                    Object value$iv59 = () -> {
                        return PlayerScreen$lambda$81$12$0(r0);
                    };
                    desktopCastUi = desktopCastUi;
                    playerUiState = playerUiState;
                    playbackState = playbackState;
                    str = str;
                    function13 = function13;
                    function14 = function14;
                    function15 = function15;
                    function16 = function16;
                    function17 = function17;
                    function18 = function18;
                    function19 = function19;
                    function20 = function20;
                    function21 = function21;
                    function22 = function22;
                    function23 = function23;
                    function24 = function24;
                    z6 = z6;
                    z7 = z7;
                    z8 = z8;
                    $composer2.updateRememberedValue(value$iv59);
                    obj70 = value$iv59;
                } else {
                    obj70 = it$iv59;
                }
                Function0 function25 = (Function0) obj70;
                boolean z9 = isFullscreen;
                Function0 function26 = onToggleFullscreen;
                Object it$iv60 = $composer2.rememberedValue();
                if (it$iv60 == Composer.Companion.getEmpty()) {
                    DesktopCastUi desktopCastUi2 = desktopCastUi;
                    Object value$iv60 = (v1) -> {
                        return PlayerScreen$lambda$81$13$0(r0, v1);
                    };
                    desktopCastUi = desktopCastUi2;
                    playerUiState = playerUiState;
                    playbackState = playbackState;
                    str = str;
                    function13 = function13;
                    function14 = function14;
                    function15 = function15;
                    function16 = function16;
                    function17 = function17;
                    function18 = function18;
                    function19 = function19;
                    function20 = function20;
                    function21 = function21;
                    function22 = function22;
                    function23 = function23;
                    function24 = function24;
                    z6 = z6;
                    z7 = z7;
                    z8 = z8;
                    function25 = function25;
                    z9 = z9;
                    function26 = function26;
                    $composer2.updateRememberedValue(value$iv60);
                    obj71 = value$iv60;
                } else {
                    obj71 = it$iv60;
                }
                Function1 function27 = (Function1) obj71;
                DesktopPlayerDialog desktopPlayerDialog = visibleDialog;
                boolean invalid$iv39 = $composer2.changed(togglePlayerDialog$delegate);
                Object it$iv61 = $composer2.rememberedValue();
                if (invalid$iv39 || it$iv61 == Composer.Companion.getEmpty()) {
                    DesktopCastUi desktopCastUi3 = desktopCastUi;
                    Object value$iv61 = (v1) -> {
                        return PlayerScreen$lambda$81$14$0(r0, v1);
                    };
                    desktopCastUi = desktopCastUi3;
                    playerUiState = playerUiState;
                    playbackState = playbackState;
                    str = str;
                    function13 = function13;
                    function14 = function14;
                    function15 = function15;
                    function16 = function16;
                    function17 = function17;
                    function18 = function18;
                    function19 = function19;
                    function20 = function20;
                    function21 = function21;
                    function22 = function22;
                    function23 = function23;
                    function24 = function24;
                    z6 = z6;
                    z7 = z7;
                    z8 = z8;
                    function25 = function25;
                    z9 = z9;
                    function26 = function26;
                    function27 = function27;
                    desktopPlayerDialog = desktopPlayerDialog;
                    $composer2.updateRememberedValue(value$iv61);
                    obj72 = value$iv61;
                } else {
                    obj72 = it$iv61;
                }
                int i3 = PlayerUiState.$stable << 3;
                int i4 = PlaybackState.$stable;
                int i5 = DesktopSeekFeedback.$stable;
                PlayerOverlayContent(desktopCastUi, playerUiState, playbackState, str, function13, function14, function15, function16, function17, function18, function19, function20, function21, function22, function23, function24, z6, z7, z8, function25, z9, function26, function27, desktopPlayerDialog, (Function1) obj72, dismissPlayerDialog, snackbarHostState, safeNavigateBack, function12, function1PlayerScreen$lambda$72, bufferingVisible, visibleSeekFeedback, $composer2, i3, 805306368, 1769856, 0, 0, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1554285553);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (isLinux) {
                $composer2.startReplaceGroup(-101482192);
                Component videoPanel = platformPlayer.getVideoPanel();
                String selectedLanguage = PlayerScreen$lambda$0(uiState$delegate).getSelectedLanguage();
                PlayerError playerError2 = blockingPrePlaybackError;
                boolean invalid$iv40 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv62 = $composer2.rememberedValue();
                if (invalid$iv40 || it$iv62 == Composer.Companion.getEmpty()) {
                    Object value$iv62 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$18$1(viewModel);
                    videoPanel = videoPanel;
                    selectedLanguage = selectedLanguage;
                    playerError2 = playerError2;
                    $composer2.updateRememberedValue(value$iv62);
                    obj57 = value$iv62;
                } else {
                    obj57 = it$iv62;
                }
                Function0 function28 = (KFunction) obj57;
                boolean invalid$iv41 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv63 = $composer2.rememberedValue();
                if (invalid$iv41 || it$iv63 == Composer.Companion.getEmpty()) {
                    Component component = videoPanel;
                    Object value$iv63 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$19$1(viewModel);
                    videoPanel = component;
                    selectedLanguage = selectedLanguage;
                    playerError2 = playerError2;
                    function28 = function28;
                    $composer2.updateRememberedValue(value$iv63);
                    obj58 = value$iv63;
                } else {
                    obj58 = it$iv63;
                }
                LinuxPrePlaybackWindow(videoPanel, selectedLanguage, playerError2, function28, (KFunction) obj58, safeNavigateBack, (linuxPrePlaybackContent == null || isTransitioning) ? false : true, loadingWindowRef, $composer2, PlayerError.$stable << 6);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-101027639);
                $composer2.endReplaceGroup();
            }
            if (!isLinux || showLoading || isTransitioning) {
                $composer2.startReplaceGroup(-98382967);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-100892138);
                boolean keepLinuxOverlay = (!castUi.isCasting() && !PlayerScreen$lambda$45(controlsVisible$delegate) && visibleDialog == null && !bufferingVisible && visibleSeekFeedback == null && linuxErrorSurface != LinuxBlockingErrorSurface.MPV_OVERLAY && PlayerScreen$lambda$0(uiState$delegate).getCountdownSeconds() == null && PlayerScreen$lambda$0(uiState$delegate).getNetworkBanner() == null && snackbarHostState.getCurrentSnackbarData() == null) ? false : true;
                LinuxMpvComposeOverlayKt.LinuxMpvComposeOverlay(platformPlayer, keepLinuxOverlay, ComposableLambdaKt.rememberComposableLambda(-1748523749, true, (v21, v22) -> {
                    return PlayerScreen$lambda$84(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, v21, v22);
                }, $composer2, 54), $composer2, 384 | PlatformPlayer.$stable);
                $composer2.endReplaceGroup();
            }
            if (!useOverlayWindow || isTransitioning) {
                $composer2.startReplaceGroup(-78339607);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-97400081);
                Object it$iv$iv3 = $composer2.rememberedValue();
                if (it$iv$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv$iv3 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                    $composer2.updateRememberedValue(value$iv$iv3);
                    obj50 = value$iv$iv3;
                } else {
                    obj50 = it$iv$iv3;
                }
                CoroutineScope coroutineScope = (CoroutineScope) obj50;
                Object it$iv64 = $composer2.rememberedValue();
                if (it$iv64 == Composer.Companion.getEmpty()) {
                    Object value$iv64 = () -> {
                        return PlayerScreen$lambda$85$0(r0);
                    };
                    $composer2.updateRememberedValue(value$iv64);
                    obj51 = value$iv64;
                } else {
                    obj51 = it$iv64;
                }
                State currentToggleControls$delegate = SnapshotStateKt.rememberUpdatedState((Function0) obj51, $composer2, 6);
                State latestPlaybackState$delegate = SnapshotStateKt.rememberUpdatedState(PlayerScreen$lambda$1(playbackState$delegate), $composer2, PlaybackState.$stable);
                Object it$iv65 = $composer2.rememberedValue();
                if (it$iv65 == Composer.Companion.getEmpty()) {
                    Object value$iv65 = SnapshotStateKt.mutableStateOf$default(PlayerScreen$lambda$1(playbackState$delegate), (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv65);
                    obj52 = value$iv65;
                } else {
                    obj52 = it$iv65;
                }
                MutableState overlayPlaybackState$delegate = (MutableState) obj52;
                Boolean boolValueOf13 = Boolean.valueOf(PlayerScreen$lambda$45(controlsVisible$delegate));
                boolean invalid$iv42 = $composer2.changed(latestPlaybackState$delegate);
                Object it$iv66 = $composer2.rememberedValue();
                if (invalid$iv42 || it$iv66 == Composer.Companion.getEmpty()) {
                    Object value$iv66 = (Function2) new PlayerScreen_desktopKt$PlayerScreen$21$1(latestPlaybackState$delegate, overlayPlaybackState$delegate, controlsVisible$delegate, null);
                    boolValueOf13 = boolValueOf13;
                    $composer2.updateRememberedValue(value$iv66);
                    obj53 = value$iv66;
                } else {
                    obj53 = it$iv66;
                }
                EffectsKt.LaunchedEffect(boolValueOf13, (Function2) obj53, $composer2, 0);
                Object[] objArr = {Boolean.valueOf(PlayerScreen$lambda$1(playbackState$delegate).isPlaying()), Boolean.valueOf(PlayerScreen$lambda$1(playbackState$delegate).isBuffering()), Boolean.valueOf(PlayerScreen$lambda$1(playbackState$delegate).isEnded()), Long.valueOf(PlayerScreen$lambda$1(playbackState$delegate).getDurationMs()), PlayerScreen$lambda$1(playbackState$delegate).getError()};
                boolean invalid$iv43 = $composer2.changed(latestPlaybackState$delegate);
                Object it$iv67 = $composer2.rememberedValue();
                if (invalid$iv43 || it$iv67 == Composer.Companion.getEmpty()) {
                    Object value$iv67 = (Function2) new PlayerScreen_desktopKt$PlayerScreen$22$1(latestPlaybackState$delegate, overlayPlaybackState$delegate, null);
                    objArr = objArr;
                    $composer2.updateRememberedValue(value$iv67);
                    obj54 = value$iv67;
                } else {
                    obj54 = it$iv67;
                }
                EffectsKt.LaunchedEffect(objArr, (Function2) obj54, $composer2, 0);
                Boolean boolValueOf14 = Boolean.valueOf(showLoading);
                Boolean boolValueOf15 = Boolean.valueOf(isTransitioning);
                boolean invalid$iv44 = $composer2.changed(showLoading) | $composer2.changed(isTransitioning) | $composer2.changedInstance(loadingWindowRef);
                Object it$iv68 = $composer2.rememberedValue();
                if (invalid$iv44 || it$iv68 == Composer.Companion.getEmpty()) {
                    Object value$iv68 = (Function2) new PlayerScreen_desktopKt$PlayerScreen$23$1(showLoading, isTransitioning, loadingWindowRef, null);
                    boolValueOf14 = boolValueOf14;
                    boolValueOf15 = boolValueOf15;
                    $composer2.updateRememberedValue(value$iv68);
                    obj55 = value$iv68;
                } else {
                    obj55 = it$iv68;
                }
                EffectsKt.LaunchedEffect(boolValueOf14, boolValueOf15, (Function2) obj55, $composer2, 0);
                State currentUiState = SnapshotStateKt.rememberUpdatedState(PlayerScreen$lambda$0(uiState$delegate), $composer2, PlayerUiState.$stable);
                State currentPlaybackState = SnapshotStateKt.rememberUpdatedState(PlayerScreen$lambda$89(overlayPlaybackState$delegate), $composer2, PlaybackState.$stable);
                State currentControlsVisible = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(PlayerScreen$lambda$45(controlsVisible$delegate)), $composer2, 0);
                State currentIsFullscreen = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(isFullscreen), $composer2, 0);
                State currentDialog = SnapshotStateKt.rememberUpdatedState(visibleDialog, $composer2, 0);
                State currentHasPlaybackStarted = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(PlayerScreen$lambda$52(hasPlaybackStarted$delegate)), $composer2, 0);
                State currentShowLoading = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(showLoading), $composer2, 0);
                State currentBufferingVisible = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(bufferingVisible), $composer2, 0);
                State currentSeekFeedback = SnapshotStateKt.rememberUpdatedState(visibleSeekFeedback, $composer2, DesktopSeekFeedback.$stable);
                Component videoPanel2 = platformPlayer.getVideoPanel();
                Window window2 = playerWindow;
                boolean invalid$iv45 = $composer2.changedInstance(overlayClosingRef) | $composer2.changedInstance(playerWindow) | $composer2.changed(currentToggleControls$delegate) | $composer2.changed(currentCastUi$delegate) | $composer2.changed(currentUiState) | $composer2.changed(currentPlaybackState) | $composer2.changed(currentEffectiveAnime4KQuality$delegate) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel))) | $composer2.changed(seekTo$delegate) | $composer2.changed(seekBy$delegate) | $composer2.changed(currentBufferingVisible) | $composer2.changed(currentSeekFeedback) | $composer2.changed(currentControlsVisible) | $composer2.changed(currentIsFullscreen) | $composer2.changed(currentDialog) | $composer2.changed(onAnime4KSelected) | $composer2.changed(onToggleFullscreen) | $composer2.changed(togglePlayerDialog$delegate) | $composer2.changed(safeNavigateBack) | $composer2.changedInstance(controlsWindowRef) | $composer2.changed(isTransitioning) | $composer2.changedInstance(loadingWindowRef) | $composer2.changedInstance(platformPlayer) | $composer2.changed(isWindows) | $composer2.changed(currentHasPlaybackStarted) | $composer2.changed(currentShowLoading) | $composer2.changedInstance(overlaySyncRef) | $composer2.changedInstance(coroutineScope) | $composer2.changed(disposeOverlayWindows);
                Object it$iv69 = $composer2.rememberedValue();
                if (invalid$iv45 || it$iv69 == Composer.Companion.getEmpty()) {
                    Object value$iv69 = (v32) -> {
                        return PlayerScreen$lambda$94$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, v32);
                    };
                    videoPanel2 = videoPanel2;
                    window2 = window2;
                    $composer2.updateRememberedValue(value$iv69);
                    obj56 = value$iv69;
                } else {
                    obj56 = it$iv69;
                }
                EffectsKt.DisposableEffect(videoPanel2, window2, (Function1) obj56, $composer2, 0);
                $composer2.endReplaceGroup();
            }
            Object[] objArr2 = {Boolean.valueOf(PlayerScreen$lambda$45(controlsVisible$delegate)), Boolean.valueOf(castUi.isCasting()), Boolean.valueOf(isFullscreen), Boolean.valueOf(showLoading), visibleDialog, PlayerScreen$lambda$0(uiState$delegate).getError(), PlayerScreen$lambda$0(uiState$delegate).getCountdownSeconds(), PlayerScreen$lambda$0(uiState$delegate).getNetworkBanner(), Boolean.valueOf(bufferingVisible), visibleSeekFeedback};
            boolean invalid$iv46 = $composer2.changedInstance(overlaySyncRef);
            Object it$iv70 = $composer2.rememberedValue();
            if (invalid$iv46 || it$iv70 == Composer.Companion.getEmpty()) {
                Object value$iv70 = (Function2) new PlayerScreen_desktopKt$PlayerScreen$25$1(overlaySyncRef, null);
                objArr2 = objArr2;
                $composer2.updateRememberedValue(value$iv70);
                obj49 = value$iv70;
            } else {
                obj49 = it$iv70;
            }
            EffectsKt.LaunchedEffect(objArr2, (Function2) obj49, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return PlayerScreen$lambda$96(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlayerUiState PlayerScreen$lambda$0(State<PlayerUiState> state) {
        return (PlayerUiState) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlaybackState PlayerScreen$lambda$1(State<PlaybackState> state) {
        return (PlaybackState) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlayerUiState PlayerScreen$lambda$2(State<PlayerUiState> state) {
        return (PlayerUiState) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PlayerScreen$lambda$3(State<String> state) {
        return (String) state.getValue();
    }

    private static final String PlayerScreen$lambda$4(State<String> state) {
        return (String) state.getValue();
    }

    private static final String PlayerScreen$lambda$5(State<String> state) {
        return (String) state.getValue();
    }

    private static final Unit PlayerScreen$lambda$14$0(AtomicBoolean $overlayClosingRef, AtomicReference $controlsWindowRef, AtomicReference $loadingWindowRef) {
        $overlayClosingRef.set(true);
        Runnable closeWindows = () -> {
            PlayerScreen$lambda$14$0$0(r0, r1);
        };
        if (SwingUtilities.isEventDispatchThread()) {
            closeWindows.run();
        } else {
            try {
                SwingUtilities.invokeAndWait(closeWindows);
            } catch (Exception unused) {
                SwingUtilities.invokeLater(closeWindows);
            }
        }
        return Unit.INSTANCE;
    }

    private static final void PlayerScreen$lambda$14$0$0(AtomicReference $controlsWindowRef, AtomicReference $loadingWindowRef) {
        JWindow window = (JWindow) $controlsWindowRef.getAndSet(null);
        if (window != null) {
            window.setVisible(false);
            Container contentPane = window.getContentPane();
            if (contentPane != null) {
                contentPane.removeAll();
            }
            window.dispose();
        }
        JWindow window2 = (JWindow) $loadingWindowRef.getAndSet(null);
        if (window2 != null) {
            window2.setVisible(false);
            Container contentPane2 = window2.getContentPane();
            if (contentPane2 != null) {
                contentPane2.removeAll();
            }
            window2.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DesktopPlayerDialog PlayerScreen$lambda$17(MutableState<DesktopPlayerDialog> mutableState) {
        return (DesktopPlayerDialog) ((State) mutableState).getValue();
    }

    private static final Unit PlayerScreen$lambda$19$0(MutableState $playerDialog$delegate, DesktopPlayerDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (Intrinsics.areEqual(PlayerScreen$lambda$17($playerDialog$delegate), dialog)) {
            $playerDialog$delegate.setValue(null);
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$20$0(Function1 $dismissPlayerDialog) {
        $dismissPlayerDialog.invoke(DesktopPlayerDialog.Cast.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DesktopCastUi PlayerScreen$lambda$21(State<DesktopCastUi> state) {
        return (DesktopCastUi) state.getValue();
    }

    /* JADX INFO: compiled from: PlayerScreen.desktop.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$PendingNav.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000!\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\"\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$PendingNav", "", "targetEpisode", "", "language", "", "<init>", "(ILjava/lang/String;)V", "getTargetEpisode", "()I", "getLanguage", "()Ljava/lang/String;", "component1", "component2", "copy", "(ILjava/lang/String;)Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$PendingNav;", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp"})
    public static final /* data */ class PendingNav {
        private final int targetEpisode;
        private final String language;

        private int component1() {
            return this.targetEpisode;
        }

        private String component2() {
            return this.language;
        }

        private static PendingNav copy(int targetEpisode, String language) {
            Intrinsics.checkNotNullParameter(language, "language");
            return new PendingNav(targetEpisode, language);
        }

        public final String toString() {
            return "PendingNav(targetEpisode=" + this.targetEpisode + ", language=" + this.language + ")";
        }

        public final int hashCode() {
            return (Integer.hashCode(this.targetEpisode) * 31) + this.language.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingNav)) {
                return false;
            }
            PendingNav pendingNav = (PendingNav) other;
            return this.targetEpisode == pendingNav.targetEpisode && Intrinsics.areEqual(this.language, pendingNav.language);
        }

        public PendingNav(int targetEpisode, String language) {
            Intrinsics.checkNotNullParameter(language, "language");
            this.targetEpisode = targetEpisode;
            this.language = language;
        }

        public final int getTargetEpisode() {
            return this.targetEpisode;
        }

        public final String getLanguage() {
            return this.language;
        }

        private static /* synthetic */ PendingNav copy$default$75575cf1(PendingNav pendingNav, int i, String str, int i2) {
            if ((i2 & 1) != 0) {
                i = pendingNav.targetEpisode;
            }
            if ((i2 & 2) != 0) {
                str = pendingNav.language;
            }
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, "language");
            return new PendingNav(i, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PendingNav PlayerScreen$lambda$23(MutableState<PendingNav> mutableState) {
        return (PendingNav) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PlayerScreen$lambda$26(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void PlayerScreen$lambda$27(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.TRUE;
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> PlayerScreen$lambda$33(MutableState<Function0<Unit>> mutableState) {
        return (Function0) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PlayerScreen$lambda$35(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final boolean PlayerScreen$lambda$40(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void PlayerScreen$lambda$41(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PlayerScreen$lambda$45(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlayerScreen$lambda$46(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final int PlayerScreen$lambda$48(MutableState<Integer> mutableState) {
        return ((Number) ((State) mutableState).getValue()).intValue();
    }

    private static final void PlayerScreen$lambda$49(MutableState<Integer> mutableState, int i) {
        Object value$iv = Integer.valueOf(i);
        mutableState.setValue(value$iv);
    }

    private static final boolean PlayerScreen$lambda$52(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void PlayerScreen$lambda$53(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DesktopSeekFeedback PlayerScreen$lambda$61(MutableState<DesktopSeekFeedback> mutableState) {
        return (DesktopSeekFeedback) ((State) mutableState).getValue();
    }

    private static final boolean PlayerScreen$lambda$65(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void PlayerScreen$lambda$66(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final Function1<Long, Unit> PlayerScreen$lambda$70(State<? extends Function1<? super Long, Unit>> state) {
        return (Function1) state.getValue();
    }

    private static final Unit PlayerScreen$lambda$69$0(PlayerViewModel $viewModel, MutableState $seekFeedback$delegate, long target) {
        $seekFeedback$delegate.setValue(null);
        $viewModel.seekTo(target);
        return Unit.INSTANCE;
    }

    private static final Function1<Long, Unit> PlayerScreen$lambda$72(State<? extends Function1<? super Long, Unit>> state) {
        return (Function1) state.getValue();
    }

    private static final Unit PlayerScreen$lambda$71$0(PlatformPlayer $platformPlayer, PlayerViewModel $viewModel, State $seekTo$delegate, MutableState $seekFeedback$delegate, long delta) {
        PlaybackState state = (PlaybackState) $platformPlayer.getState().getValue();
        long position = state.getPositionMs();
        long j = position + delta;
        Long lValueOf = Long.valueOf(state.getDurationMs());
        long it = lValueOf.longValue();
        Long l = (it > 0L ? 1 : (it == 0L ? 0 : -1)) > 0 ? lValueOf : null;
        long target = RangesKt.coerceIn(j, 0L, l != null ? l.longValue() : Long.MAX_VALUE);
        if (target != position && delta == DESKTOP_OP_ED_SKIP_MS) {
            PlayerScreen$lambda$70($seekTo$delegate).invoke(Long.valueOf(target));
        } else if (target != position) {
            $viewModel.seekTo(target);
            long now = System.nanoTime();
            long appliedDelta = target - position;
            DesktopSeekFeedback desktopSeekFeedbackPlayerScreen$lambda$61 = PlayerScreen$lambda$61($seekFeedback$delegate);
            $seekFeedback$delegate.setValue(desktopSeekFeedbackPlayerScreen$lambda$61 != null ? desktopSeekFeedbackPlayerScreen$lambda$61.next(appliedDelta, now) : new DesktopSeekFeedback(appliedDelta, now));
        }
        return Unit.INSTANCE;
    }

    private static final Function1<DesktopPlayerDialog, Boolean> PlayerScreen$lambda$74(State<? extends Function1<? super DesktopPlayerDialog, Boolean>> state) {
        return (Function1) state.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final boolean PlayerScreen$lambda$73$0(boolean $showLoading, boolean $isTransitioning, PlayerError $blockingPlaybackError, DesktopCastUi $castUi, PlayerViewModel $viewModel, MutableState $dismissControlMenu$delegate, MutableState $playerDialog$delegate, State $uiState$delegate, DesktopPlayerDialog dialog) throws NoWhenBranchMatchedException {
        boolean available;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if ($showLoading || $isTransitioning || $blockingPlaybackError != null || PlayerScreen$lambda$33($dismissControlMenu$delegate) != null || (PlayerScreen$lambda$17($playerDialog$delegate) instanceof DesktopPlayerDialog.Points) || Intrinsics.areEqual(PlayerScreen$lambda$17($playerDialog$delegate), DesktopPlayerDialog.Help.INSTANCE)) {
            return false;
        }
        if (Intrinsics.areEqual(dialog, DesktopPlayerDialog.Server.INSTANCE)) {
            available = ($castUi.isCasting() || PlayerScreen$lambda$0($uiState$delegate).isOfflineMode() || PlayerScreen$lambda$0($uiState$delegate).getAvailableServers().size() <= 1) ? false : true;
        } else if (Intrinsics.areEqual(dialog, DesktopPlayerDialog.Language.INSTANCE)) {
            available = !$castUi.isCasting() && PlayerScreen$lambda$0($uiState$delegate).getAvailableLanguages().size() > 1;
        } else if (Intrinsics.areEqual(dialog, DesktopPlayerDialog.Cast.INSTANCE)) {
            available = $castUi.getAvailable();
        } else if (Intrinsics.areEqual(dialog, DesktopPlayerDialog.Help.INSTANCE)) {
            available = true;
        } else {
            if (!(dialog instanceof DesktopPlayerDialog.Points)) {
                throw new NoWhenBranchMatchedException();
            }
            available = false;
        }
        if (!available) {
            return false;
        }
        if (Intrinsics.areEqual(dialog, DesktopPlayerDialog.Help.INSTANCE)) {
            $viewModel.pause();
        }
        $playerDialog$delegate.setValue(!Intrinsics.areEqual(dialog, PlayerScreen$lambda$17($playerDialog$delegate)) ? dialog : null);
        return true;
    }

    private static final void PlayerScreen$lambda$75$0$0(Window $playerWindow, PlatformPlayer $platformPlayer) {
        $playerWindow.requestFocus();
        $platformPlayer.getVideoPanel().requestFocusInWindow();
    }

    private static final Unit PlayerScreen$lambda$76$0(PlayerViewModel $viewModel, String qualityKey) {
        Intrinsics.checkNotNullParameter(qualityKey, "qualityKey");
        DesktopPlayerSessionPreferences desktopPlayerSessionPreferences = DesktopPlayerSessionPreferences.INSTANCE;
        DesktopPlayerSessionPreferences.retainAnime4KQuality(qualityKey);
        $viewModel.setAnime4KQuality(qualityKey);
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$79$0$1(PlayerViewModel $viewModel, Function0 $safeNavigateBack, State $uiState$delegate) {
        if (PlayerScreen$lambda$0($uiState$delegate).getError() != null) {
            $viewModel.dismissError();
        }
        $safeNavigateBack.invoke();
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$79$0$2(PlayerViewModel $viewModel, State $uiState$delegate, int step) {
        Integer nextEpisodeNumber = step > 0 ? PlayerScreen$lambda$0($uiState$delegate).getNextEpisodeNumber() : PlayerScreen$lambda$0($uiState$delegate).getPreviousEpisodeNumber();
        if (nextEpisodeNumber != null) {
            int p0 = nextEpisodeNumber.intValue();
            $viewModel.requestEpisodeChangeTarget(p0);
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$79$0$3(KeyEvent $event, PlayerViewModel $viewModel, PlatformPlayer $platformPlayer, State $playbackState$delegate, State $seekBy$delegate, MutableState $controlsVisible$delegate, MutableState $controlsInteractionVersion$delegate) {
        long j;
        switch ($event.getKeyCode()) {
            case User32.SWP_FRAMECHANGED /* 32 */:
                if (!PlayerScreen$lambda$1($playbackState$delegate).isPlaying()) {
                    $viewModel.playOrReplay();
                } else {
                    $viewModel.pause();
                }
                break;
            case 37:
            case 39:
            case 79:
                long stepMs = $event.isShiftDown() ? 30000L : 10000L;
                switch ($event.getKeyCode()) {
                    case 37:
                        j = -stepMs;
                        break;
                    case 79:
                        j = DESKTOP_OP_ED_SKIP_MS;
                        break;
                    default:
                        j = stepMs;
                        break;
                }
                long deltaMs = j;
                PlayerScreen$lambda$72($seekBy$delegate).invoke(Long.valueOf(deltaMs));
                break;
            case 38:
                $platformPlayer.changeVolumeBy(5);
                break;
            case 40:
                $platformPlayer.changeVolumeBy(-5);
                break;
            case 77:
                $platformPlayer.toggleMute();
                break;
        }
        PlayerScreen$lambda$46($controlsVisible$delegate, true);
        PlayerScreen$lambda$49($controlsInteractionVersion$delegate, PlayerScreen$lambda$48($controlsInteractionVersion$delegate) + 1);
        return Unit.INSTANCE;
    }

    private static final DisposableEffectResult PlayerScreen$lambda$80$0(Window $playerWindow, State $currentShortcutHandler, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        if ($playerWindow != null) {
            final KeyboardFocusManager focusManager = KeyboardFocusManager.getCurrentKeyboardFocusManager();
            final Set pressedKeys = new LinkedHashSet();
            final PropertyChangeListener resetPressedKeys = (v1) -> {
                PlayerScreen$lambda$80$0$1(r0, v1);
            };
            final KeyEventDispatcher dispatcher = (v4) -> {
                return PlayerScreen$lambda$80$0$2(r0, r1, r2, r3, v4);
            };
            focusManager.addKeyEventDispatcher(dispatcher);
            focusManager.addPropertyChangeListener("focusedWindow", resetPressedKeys);
            return new DisposableEffectResult() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$lambda$80$0$$inlined$onDispose$2
                public final void dispose() {
                    focusManager.removeKeyEventDispatcher(dispatcher);
                    focusManager.removePropertyChangeListener("focusedWindow", resetPressedKeys);
                    pressedKeys.clear();
                }
            };
        }
        return new DisposableEffectResult() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$lambda$80$0$$inlined$onDispose$1
            public final void dispose() {
            }
        };
    }

    private static final void PlayerScreen$lambda$80$0$1(Set $pressedKeys, PropertyChangeEvent it) {
        $pressedKeys.clear();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00c1  */
    private static final boolean PlayerScreen$lambda$80$0$2(KeyboardFocusManager $focusManager, Set $pressedKeys, State $currentShortcutHandler, Window $playerWindow, KeyEvent event) {
        boolean z;
        boolean zRemove;
        if (!DESKTOP_PLAYER_SHORTCUT_KEYS.contains(Integer.valueOf(event.getKeyCode()))) {
            return false;
        }
        Iterator it = SequencesKt.generateSequence($focusManager.getFocusedWindow(), PlayerScreen_desktopKt::PlayerScreen$lambda$80$0$2$0).iterator();
        while (true) {
            if (it.hasNext()) {
                if (((Window) it.next()) == $playerWindow) {
                    z = false;
                    break;
                }
            } else {
                z = true;
                break;
            }
        }
        if (z) {
            return false;
        }
        switch (event.getID()) {
            case 401:
                if (!$pressedKeys.contains(Integer.valueOf(event.getKeyCode()))) {
                    Function1 function1 = (Function1) $currentShortcutHandler.getValue();
                    Intrinsics.checkNotNull(event);
                    Object objInvoke = function1.invoke(event);
                    if (((Boolean) objInvoke).booleanValue()) {
                        $pressedKeys.add(Integer.valueOf(event.getKeyCode()));
                    }
                    if (!((Boolean) objInvoke).booleanValue()) {
                        zRemove = false;
                    } else {
                        zRemove = true;
                    }
                } else {
                    zRemove = true;
                }
                break;
            case 402:
                zRemove = $pressedKeys.remove(Integer.valueOf(event.getKeyCode()));
                break;
            default:
                zRemove = false;
                break;
        }
        return zRemove;
    }

    private static final Window PlayerScreen$lambda$80$0$2$0(Window it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getOwner();
    }

    private static final Component PlayerScreen$lambda$81$0$0(boolean $isLinux, PlatformPlayer $platformPlayer) {
        if ($isLinux) {
            Component jPanel = new JPanel(new BorderLayout());
            jPanel.setOpaque(true);
            jPanel.setBackground(java.awt.Color.BLACK);
            Container parent = $platformPlayer.getVideoPanel().getParent();
            if (parent != null) {
                parent.remove($platformPlayer.getVideoPanel());
            }
            jPanel.add($platformPlayer.getVideoPanel(), "Center");
            return jPanel;
        }
        return $platformPlayer.getVideoPanel();
    }

    private static final Unit PlayerScreen$lambda$81$12$0(MutableState $controlsVisible$delegate) {
        PlayerScreen$lambda$46($controlsVisible$delegate, !PlayerScreen$lambda$45($controlsVisible$delegate));
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$81$13$0(MutableState $dismissControlMenu$delegate, Function0 it) {
        $dismissControlMenu$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$81$14$0(State $togglePlayerDialog$delegate, DesktopPlayerDialog it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PlayerScreen$lambda$74($togglePlayerDialog$delegate).invoke(it);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1748523749, startOffset = 36803, endOffset = 38891)
    @Composable
    private static final Unit PlayerScreen$lambda$84(PlayerViewModel $viewModel, DesktopCastUi $castUi, Function1 $onAnime4KSelected, boolean $showLoading, boolean $isFullscreen, Function0 $onToggleFullscreen, DesktopPlayerDialog $visibleDialog, State $togglePlayerDialog$delegate, Function1 $dismissPlayerDialog, SnackbarHostState $snackbarHostState, Function0 $safeNavigateBack, boolean $bufferingVisible, DesktopSeekFeedback $visibleSeekFeedback, State $uiState$delegate, State $playbackState$delegate, State $effectiveAnime4KQuality$delegate, State $seekTo$delegate, State $seekBy$delegate, MutableState $controlsVisible$delegate, MutableState $controlsInteractionVersion$delegate, MutableState $dismissControlMenu$delegate, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1748523749, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen.<anonymous> (PlayerScreen.desktop.kt:824)");
            }
            KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-763264483, true, (v21, v22) -> {
                return PlayerScreen$lambda$84$0(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, v21, v22);
            }, $composer, 54), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -763264483, startOffset = 36829, endOffset = 38881)
    @Composable
    private static final Unit PlayerScreen$lambda$84$0(PlayerViewModel $viewModel, DesktopCastUi $castUi, Function1 $onAnime4KSelected, boolean $showLoading, boolean $isFullscreen, Function0 $onToggleFullscreen, DesktopPlayerDialog $visibleDialog, State $togglePlayerDialog$delegate, Function1 $dismissPlayerDialog, SnackbarHostState $snackbarHostState, Function0 $safeNavigateBack, boolean $bufferingVisible, DesktopSeekFeedback $visibleSeekFeedback, State $uiState$delegate, State $playbackState$delegate, State $effectiveAnime4KQuality$delegate, State $seekTo$delegate, State $seekBy$delegate, MutableState $controlsVisible$delegate, MutableState $controlsInteractionVersion$delegate, MutableState $dismissControlMenu$delegate, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-763264483, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:825)");
            }
            PlayerUiState playerUiStatePlayerScreen$lambda$0 = PlayerScreen$lambda$0($uiState$delegate);
            PlaybackState playbackStatePlayerScreen$lambda$1 = PlayerScreen$lambda$1($playbackState$delegate);
            String strPlayerScreen$lambda$4 = PlayerScreen$lambda$4($effectiveAnime4KQuality$delegate);
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$20$1$1$1($viewModel);
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Function0 function0 = (KFunction) obj;
            boolean invalid$iv2 = $composer.changedInstance($viewModel);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$20$1$2$1($viewModel);
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Function0 function1 = (KFunction) obj2;
            Function1<Long, Unit> function1PlayerScreen$lambda$70 = PlayerScreen$lambda$70($seekTo$delegate);
            Function1<Long, Unit> function1PlayerScreen$lambda$72 = PlayerScreen$lambda$72($seekBy$delegate);
            boolean invalid$iv3 = $composer.changedInstance($viewModel);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$20$1$3$1($viewModel);
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            Function0 function2 = (KFunction) obj3;
            boolean invalid$iv4 = $composer.changedInstance($viewModel);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$20$1$4$1($viewModel);
                $composer.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            Function1 function3 = (KFunction) obj4;
            boolean invalid$iv5 = $composer.changedInstance($viewModel);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$20$1$5$1($viewModel);
                $composer.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            Function0 function4 = (KFunction) obj5;
            boolean invalid$iv6 = $composer.changedInstance($viewModel);
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$20$1$6$1($viewModel);
                $composer.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv6;
            }
            Function0 function5 = (KFunction) obj6;
            boolean invalid$iv7 = $composer.changedInstance($viewModel);
            Object it$iv7 = $composer.rememberedValue();
            if (invalid$iv7 || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$20$1$7$1($viewModel);
                $composer.updateRememberedValue(value$iv7);
                obj7 = value$iv7;
            } else {
                obj7 = it$iv7;
            }
            Function0 function6 = (KFunction) obj7;
            boolean invalid$iv8 = $composer.changedInstance($viewModel);
            Object it$iv8 = $composer.rememberedValue();
            if (invalid$iv8 || it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv8 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$20$1$8$1($viewModel);
                $composer.updateRememberedValue(value$iv8);
                obj8 = value$iv8;
            } else {
                obj8 = it$iv8;
            }
            Function1 function7 = (KFunction) obj8;
            boolean invalid$iv9 = $composer.changedInstance($viewModel);
            Object it$iv9 = $composer.rememberedValue();
            if (invalid$iv9 || it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv9 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$20$1$9$1($viewModel);
                $composer.updateRememberedValue(value$iv9);
                obj9 = value$iv9;
            } else {
                obj9 = it$iv9;
            }
            Function1 function8 = (KFunction) obj9;
            boolean invalid$iv10 = $composer.changedInstance($viewModel);
            Object it$iv10 = $composer.rememberedValue();
            if (invalid$iv10 || it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv10 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$20$1$10$1($viewModel);
                $composer.updateRememberedValue(value$iv10);
                obj10 = value$iv10;
            } else {
                obj10 = it$iv10;
            }
            Function1 function9 = (KFunction) obj10;
            boolean zPlayerScreen$lambda$45 = PlayerScreen$lambda$45($controlsVisible$delegate);
            boolean invalid$iv11 = $composer.changedInstance($viewModel);
            Object it$iv11 = $composer.rememberedValue();
            if (invalid$iv11 || it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv11 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$20$1$11$1($viewModel);
                $composer.updateRememberedValue(value$iv11);
                obj11 = value$iv11;
            } else {
                obj11 = it$iv11;
            }
            Function1 function10 = (KFunction) obj11;
            DesktopCastUi desktopCastUi = $castUi;
            PlayerUiState playerUiState = playerUiStatePlayerScreen$lambda$0;
            PlaybackState playbackState = playbackStatePlayerScreen$lambda$1;
            String str = strPlayerScreen$lambda$4;
            Function0 function11 = function0;
            Function0 function12 = function1;
            Function1<Long, Unit> function13 = function1PlayerScreen$lambda$70;
            Function0 function14 = function2;
            Function1 function15 = function3;
            Function1 function16 = $onAnime4KSelected;
            Function0 function17 = function4;
            Function0 function18 = function5;
            Function0 function19 = function6;
            Function1 function20 = function7;
            Function1 function21 = function8;
            Function1 function22 = function9;
            boolean z = $showLoading;
            boolean z2 = false;
            boolean z3 = zPlayerScreen$lambda$45;
            Object it$iv12 = $composer.rememberedValue();
            if (it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv12 = () -> {
                    return PlayerScreen$lambda$84$0$11$0(r0, r1);
                };
                desktopCastUi = desktopCastUi;
                playerUiState = playerUiState;
                playbackState = playbackState;
                str = str;
                function11 = function11;
                function12 = function12;
                function13 = function13;
                function14 = function14;
                function15 = function15;
                function16 = function16;
                function17 = function17;
                function18 = function18;
                function19 = function19;
                function20 = function20;
                function21 = function21;
                function22 = function22;
                z = z;
                z2 = false;
                z3 = z3;
                $composer.updateRememberedValue(value$iv12);
                obj12 = value$iv12;
            } else {
                obj12 = it$iv12;
            }
            Function0 function23 = (Function0) obj12;
            boolean z4 = $isFullscreen;
            Function0 function24 = $onToggleFullscreen;
            Object it$iv13 = $composer.rememberedValue();
            if (it$iv13 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi2 = desktopCastUi;
                Object value$iv13 = (v1) -> {
                    return PlayerScreen$lambda$84$0$12$0(r0, v1);
                };
                desktopCastUi = desktopCastUi2;
                playerUiState = playerUiState;
                playbackState = playbackState;
                str = str;
                function11 = function11;
                function12 = function12;
                function13 = function13;
                function14 = function14;
                function15 = function15;
                function16 = function16;
                function17 = function17;
                function18 = function18;
                function19 = function19;
                function20 = function20;
                function21 = function21;
                function22 = function22;
                z = z;
                z2 = false;
                z3 = z3;
                function23 = function23;
                z4 = z4;
                function24 = function24;
                $composer.updateRememberedValue(value$iv13);
                obj13 = value$iv13;
            } else {
                obj13 = it$iv13;
            }
            Function1 function25 = (Function1) obj13;
            DesktopPlayerDialog desktopPlayerDialog = $visibleDialog;
            boolean invalid$iv12 = $composer.changed($togglePlayerDialog$delegate);
            Object it$iv14 = $composer.rememberedValue();
            if (invalid$iv12 || it$iv14 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi3 = desktopCastUi;
                Object value$iv14 = (v1) -> {
                    return PlayerScreen$lambda$84$0$13$0(r0, v1);
                };
                desktopCastUi = desktopCastUi3;
                playerUiState = playerUiState;
                playbackState = playbackState;
                str = str;
                function11 = function11;
                function12 = function12;
                function13 = function13;
                function14 = function14;
                function15 = function15;
                function16 = function16;
                function17 = function17;
                function18 = function18;
                function19 = function19;
                function20 = function20;
                function21 = function21;
                function22 = function22;
                z = z;
                z2 = false;
                z3 = z3;
                function23 = function23;
                z4 = z4;
                function24 = function24;
                function25 = function25;
                desktopPlayerDialog = desktopPlayerDialog;
                $composer.updateRememberedValue(value$iv14);
                obj14 = value$iv14;
            } else {
                obj14 = it$iv14;
            }
            int i = PlayerUiState.$stable << 3;
            int i2 = PlaybackState.$stable;
            int i3 = DesktopSeekFeedback.$stable;
            PlayerOverlayContent(desktopCastUi, playerUiState, playbackState, str, function11, function12, function13, function14, function15, function16, function17, function18, function19, function20, function21, function22, z, z2, z3, function23, z4, function24, function25, desktopPlayerDialog, (Function1) obj14, $dismissPlayerDialog, $snackbarHostState, $safeNavigateBack, function10, function1PlayerScreen$lambda$72, $bufferingVisible, $visibleSeekFeedback, $composer, i, 817889280, 1769856, 0, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$84$0$11$0(MutableState $controlsVisible$delegate, MutableState $controlsInteractionVersion$delegate) {
        PlayerScreen$lambda$46($controlsVisible$delegate, !PlayerScreen$lambda$45($controlsVisible$delegate));
        if (PlayerScreen$lambda$45($controlsVisible$delegate)) {
            PlayerScreen$lambda$49($controlsInteractionVersion$delegate, PlayerScreen$lambda$48($controlsInteractionVersion$delegate) + 1);
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$84$0$12$0(MutableState $dismissControlMenu$delegate, Function0 it) {
        $dismissControlMenu$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$84$0$13$0(State $togglePlayerDialog$delegate, DesktopPlayerDialog it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PlayerScreen$lambda$74($togglePlayerDialog$delegate).invoke(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> PlayerScreen$lambda$86(State<? extends Function0<Unit>> state) {
        return (Function0) state.getValue();
    }

    private static final Unit PlayerScreen$lambda$85$0(MutableState $controlsVisible$delegate) {
        PlayerScreen$lambda$46($controlsVisible$delegate, !PlayerScreen$lambda$45($controlsVisible$delegate));
        return Unit.INSTANCE;
    }

    private static final PlaybackState PlayerScreen$lambda$87(State<PlaybackState> state) {
        return (PlaybackState) state.getValue();
    }

    private static final PlaybackState PlayerScreen$lambda$89(MutableState<PlaybackState> mutableState) {
        return (PlaybackState) ((State) mutableState).getValue();
    }

    private static final JWindow PlayerScreen$lambda$94$0$createOverlayWindow(Window mainWindow, JComponent panel) {
        JWindow $this$PlayerScreen_u24lambda_u2494_u240_u24createOverlayWindow_u240 = new JWindow(mainWindow);
        $this$PlayerScreen_u24lambda_u2494_u240_u24createOverlayWindow_u240.setBackground(new java.awt.Color(0, 0, 0, 0));
        $this$PlayerScreen_u24lambda_u2494_u240_u24createOverlayWindow_u240.setFocusableWindowState(false);
        boolean z = mainWindow != null && mainWindow.isAlwaysOnTop();
        $this$PlayerScreen_u24lambda_u2494_u240_u24createOverlayWindow_u240.setAlwaysOnTop(z);
        $this$PlayerScreen_u24lambda_u2494_u240_u24createOverlayWindow_u240.setContentPane((Container) panel);
        return $this$PlayerScreen_u24lambda_u2494_u240_u24createOverlayWindow_u240;
    }

    private static final DisposableEffectResult PlayerScreen$lambda$94$0(final AtomicBoolean $overlayClosingRef, final Window $playerWindow, AtomicReference $controlsWindowRef, final AtomicReference $loadingWindowRef, final AtomicReference $overlaySyncRef, CoroutineScope $coroutineScope, final PlatformPlayer $platformPlayer, final State $currentToggleControls$delegate, final State $currentUiState, State $currentPlaybackState, PlayerViewModel $viewModel, final State $currentBufferingVisible, final State $currentSeekFeedback, final State $currentControlsVisible, final State $currentIsFullscreen, final State $currentDialog, Function1 $onAnime4KSelected, Function0 $onToggleFullscreen, State $togglePlayerDialog$delegate, Function1 $dismissPlayerDialog, SnackbarHostState $snackbarHostState, Function0 $safeNavigateBack, final State $currentCastUi$delegate, State $currentEffectiveAnime4KQuality$delegate, State $seekTo$delegate, State $seekBy$delegate, MutableState $dismissControlMenu$delegate, boolean $isTransitioning, final boolean $isWindows, final State $currentHasPlaybackStarted, final State $currentShowLoading, final Function0 $disposeOverlayWindows, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        $overlayClosingRef.set(false);
        final Ref.BooleanRef ownerIsActive = new Ref.BooleanRef();
        boolean z = ($playerWindow == null || $playerWindow.isActive()) ? false : true;
        ownerIsActive.element = !z;
        Container container = new JPanel() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$24$1$TransparentClearPanel
            {
                new BorderLayout();
                setOpaque(false);
                setBackground(new java.awt.Color(0, 0, 0, 0));
                setDoubleBuffered(false);
            }

            public final boolean isOptimizedDrawingEnabled() {
                return false;
            }

            public final void update(Graphics g) {
                Intrinsics.checkNotNullParameter(g, "g");
                paint(g);
            }

            public final void paint(Graphics g) {
                Intrinsics.checkNotNullParameter(g, "g");
                Graphics graphicsCreate = g.create();
                Intrinsics.checkNotNull(graphicsCreate, "null cannot be cast to non-null type java.awt.Graphics2D");
                Graphics graphics = (Graphics2D) graphicsCreate;
                try {
                    Composite oldComposite = graphics.getComposite();
                    java.awt.Shape oldClip = graphics.getClip();
                    graphics.setClip((java.awt.Shape) null);
                    graphics.setComposite(AlphaComposite.Clear);
                    graphics.fillRect(0, 0, getWidth(), getHeight());
                    graphics.setComposite(AlphaComposite.SrcOver);
                    graphics.setClip(oldClip);
                    super.paint(graphics);
                    graphics.setComposite(oldComposite);
                } finally {
                    graphics.dispose();
                }
            }
        };
        Component composePanel = new ComposePanel();
        composePanel.setOpaque(false);
        composePanel.setBackground(new java.awt.Color(0, 0, 0, 0));
        composePanel.setContent(ComposableLambdaKt.composableLambdaInstance(-414134434, true, (v20, v21) -> {
            return PlayerScreen$lambda$94$0$1$0$0(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, v20, v21);
        }));
        container.add(composePanel, "Center");
        Container container2 = (JComponent) container;
        final JWindow controlsWindow = new JWindow($playerWindow);
        controlsWindow.setBackground(new java.awt.Color(0, 0, 0, 0));
        controlsWindow.setFocusableWindowState(false);
        boolean z2 = $playerWindow != null && $playerWindow.isAlwaysOnTop();
        controlsWindow.setAlwaysOnTop(z2);
        controlsWindow.setContentPane(container2);
        $controlsWindowRef.set(controlsWindow);
        JWindow $this$PlayerScreen_u24lambda_u2494_u240_u242 = new JWindow($playerWindow);
        $this$PlayerScreen_u24lambda_u2494_u240_u242.setBackground(java.awt.Color.BLACK);
        $this$PlayerScreen_u24lambda_u2494_u240_u242.setFocusableWindowState(false);
        boolean z3 = $playerWindow != null && $playerWindow.isAlwaysOnTop();
        $this$PlayerScreen_u24lambda_u2494_u240_u242.setAlwaysOnTop(z3);
        Container jPanel = new JPanel(new BorderLayout());
        jPanel.setOpaque(true);
        jPanel.setBackground(java.awt.Color.BLACK);
        Component composePanel2 = new ComposePanel();
        composePanel2.setOpaque(true);
        composePanel2.setBackground(java.awt.Color.BLACK);
        composePanel2.setContent(ComposableLambdaKt.composableLambdaInstance(-744274603, true, (v12, v13) -> {
            return PlayerScreen$lambda$94$0$2$0$0$0(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, v12, v13);
        }));
        jPanel.add(composePanel2, "Center");
        $this$PlayerScreen_u24lambda_u2494_u240_u242.setContentPane(jPanel);
        $loadingWindowRef.set($this$PlayerScreen_u24lambda_u2494_u240_u242);
        final Function0 syncOverlayAction = () -> {
            return PlayerScreen$lambda$94$0$4(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
        };
        $overlaySyncRef.set(syncOverlayAction);
        final Job job = BuildersKt.launch$default($coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new PlayerScreen_desktopKt$PlayerScreen$24$1$job$1($overlayClosingRef, ownerIsActive, $platformPlayer, $playerWindow, $isWindows, $currentIsFullscreen, controlsWindow, $currentUiState, $currentDialog, $currentHasPlaybackStarted, $loadingWindowRef, $currentCastUi$delegate, $currentControlsVisible, $currentBufferingVisible, $currentSeekFeedback, $currentShowLoading, null), 3, (Object) null);
        final ComponentListener componentListener = new ComponentAdapter() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$24$1$componentAdapter$1
            public final void componentResized(ComponentEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$syncOverlayBounds($overlayClosingRef, ownerIsActive, $platformPlayer, $playerWindow, $isWindows, $currentIsFullscreen, controlsWindow, $currentUiState, $currentDialog, $currentHasPlaybackStarted, $loadingWindowRef, $currentCastUi$delegate, $currentControlsVisible, $currentBufferingVisible, $currentSeekFeedback, $currentShowLoading);
            }

            public final void componentMoved(ComponentEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$syncOverlayBounds($overlayClosingRef, ownerIsActive, $platformPlayer, $playerWindow, $isWindows, $currentIsFullscreen, controlsWindow, $currentUiState, $currentDialog, $currentHasPlaybackStarted, $loadingWindowRef, $currentCastUi$delegate, $currentControlsVisible, $currentBufferingVisible, $currentSeekFeedback, $currentShowLoading);
            }
        };
        $platformPlayer.getVideoPanel().addComponentListener(componentListener);
        final ComponentListener componentListener2 = new ComponentAdapter() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$24$1$windowAdapter$1
            public final void componentResized(ComponentEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$syncOverlayBounds($overlayClosingRef, ownerIsActive, $platformPlayer, $playerWindow, $isWindows, $currentIsFullscreen, controlsWindow, $currentUiState, $currentDialog, $currentHasPlaybackStarted, $loadingWindowRef, $currentCastUi$delegate, $currentControlsVisible, $currentBufferingVisible, $currentSeekFeedback, $currentShowLoading);
            }

            public final void componentMoved(ComponentEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$syncOverlayBounds($overlayClosingRef, ownerIsActive, $platformPlayer, $playerWindow, $isWindows, $currentIsFullscreen, controlsWindow, $currentUiState, $currentDialog, $currentHasPlaybackStarted, $loadingWindowRef, $currentCastUi$delegate, $currentControlsVisible, $currentBufferingVisible, $currentSeekFeedback, $currentShowLoading);
            }
        };
        if ($playerWindow != null) {
            $playerWindow.addComponentListener(componentListener2);
        }
        final WindowListener windowListener = new WindowAdapter() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$24$1$activationAdapter$1
            public final void windowDeactivated(WindowEvent e) {
                Window it;
                Intrinsics.checkNotNullParameter(e, "e");
                ownerIsActive.element = false;
                if ($isWindows && (it = $playerWindow) != null) {
                    DesktopWindowHelper desktopWindowHelper = DesktopWindowHelper.INSTANCE;
                    Intrinsics.checkNotNullParameter(it, "window");
                }
                PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$hideOverlayWindows(controlsWindow, $loadingWindowRef);
            }

            public final void windowActivated(WindowEvent e) {
                Window it;
                Intrinsics.checkNotNullParameter(e, "e");
                ownerIsActive.element = true;
                if ($isWindows && (it = $playerWindow) != null) {
                    DesktopWindowHelper desktopWindowHelper = DesktopWindowHelper.INSTANCE;
                    Intrinsics.checkNotNullParameter(it, "window");
                }
                PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$syncOverlayBounds($overlayClosingRef, ownerIsActive, $platformPlayer, $playerWindow, $isWindows, $currentIsFullscreen, controlsWindow, $currentUiState, $currentDialog, $currentHasPlaybackStarted, $loadingWindowRef, $currentCastUi$delegate, $currentControlsVisible, $currentBufferingVisible, $currentSeekFeedback, $currentShowLoading);
            }

            public final void windowIconified(WindowEvent e) {
                Window it;
                Intrinsics.checkNotNullParameter(e, "e");
                ownerIsActive.element = false;
                if ($isWindows && (it = $playerWindow) != null) {
                    DesktopWindowHelper desktopWindowHelper = DesktopWindowHelper.INSTANCE;
                    Intrinsics.checkNotNullParameter(it, "window");
                }
                PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$hideOverlayWindows(controlsWindow, $loadingWindowRef);
            }

            public final void windowDeiconified(WindowEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Window window = $playerWindow;
                boolean z4 = window != null && window.isActive();
                if (z4) {
                    ownerIsActive.element = true;
                    if ($isWindows) {
                        DesktopWindowHelper desktopWindowHelper = DesktopWindowHelper.INSTANCE;
                        Intrinsics.checkNotNullParameter($playerWindow, "window");
                    }
                    PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$syncOverlayBounds($overlayClosingRef, ownerIsActive, $platformPlayer, $playerWindow, $isWindows, $currentIsFullscreen, controlsWindow, $currentUiState, $currentDialog, $currentHasPlaybackStarted, $loadingWindowRef, $currentCastUi$delegate, $currentControlsVisible, $currentBufferingVisible, $currentSeekFeedback, $currentShowLoading);
                }
            }
        };
        if ($playerWindow != null) {
            $playerWindow.addWindowListener(windowListener);
        }
        final MouseListener mouseListener = new MouseAdapter() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$24$1$mouseAdapter$1
            public final void mouseClicked(MouseEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                PlayerScreen_desktopKt.PlayerScreen$lambda$86($currentToggleControls$delegate).invoke();
            }
        };
        $platformPlayer.getVideoPanel().addMouseListener(mouseListener);
        SwingUtilities.invokeLater(() -> {
            PlayerScreen$lambda$94$0$5(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
        });
        return new DisposableEffectResult() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$lambda$94$0$$inlined$onDispose$1
            public final void dispose() {
                $overlaySyncRef.compareAndSet(syncOverlayAction, null);
                Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
                $platformPlayer.getVideoPanel().removeComponentListener(componentListener);
                $platformPlayer.getVideoPanel().removeMouseListener(mouseListener);
                Window window = $playerWindow;
                if (window != null) {
                    window.removeComponentListener(componentListener2);
                }
                Window window2 = $playerWindow;
                if (window2 != null) {
                    window2.removeWindowListener(windowListener);
                }
                $disposeOverlayWindows.invoke();
            }
        };
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -414134434, startOffset = 43893, endOffset = 47485)
    @Composable
    private static final Unit PlayerScreen$lambda$94$0$1$0$0(State $currentToggleControls$delegate, State $currentUiState, State $currentPlaybackState, PlayerViewModel $viewModel, State $currentBufferingVisible, State $currentSeekFeedback, State $currentControlsVisible, State $currentIsFullscreen, State $currentDialog, Function1 $onAnime4KSelected, Function0 $onToggleFullscreen, State $togglePlayerDialog$delegate, Function1 $dismissPlayerDialog, SnackbarHostState $snackbarHostState, Function0 $safeNavigateBack, State $currentCastUi$delegate, State $currentEffectiveAnime4KQuality$delegate, State $seekTo$delegate, State $seekBy$delegate, MutableState $dismissControlMenu$delegate, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-414134434, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:972)");
            }
            KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-1148521376, true, (v20, v21) -> {
                return PlayerScreen$lambda$94$0$1$0$0$0(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, v20, v21);
            }, $composer, 54), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1148521376, startOffset = 43935, endOffset = 47459)
    @Composable
    private static final Unit PlayerScreen$lambda$94$0$1$0$0$0(State $currentToggleControls$delegate, State $currentUiState, State $currentPlaybackState, PlayerViewModel $viewModel, State $currentBufferingVisible, State $currentSeekFeedback, State $currentControlsVisible, State $currentIsFullscreen, State $currentDialog, Function1 $onAnime4KSelected, Function0 $onToggleFullscreen, State $togglePlayerDialog$delegate, Function1 $dismissPlayerDialog, SnackbarHostState $snackbarHostState, Function0 $safeNavigateBack, State $currentCastUi$delegate, State $currentEffectiveAnime4KQuality$delegate, State $seekTo$delegate, State $seekBy$delegate, MutableState $dismissControlMenu$delegate, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1148521376, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:973)");
            }
            Modifier modifier = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.003f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) obj;
            Modifier modifier2 = modifier;
            MutableInteractionSource mutableInteractionSource2 = mutableInteractionSource;
            Indication indication = null;
            boolean z = false;
            String str = null;
            Role role = null;
            boolean invalid$iv = $composer.changed($currentToggleControls$delegate);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv2 = () -> {
                    return PlayerScreen$lambda$94$0$1$0$0$0$1$0(r0);
                };
                modifier2 = modifier2;
                mutableInteractionSource2 = mutableInteractionSource2;
                indication = null;
                z = false;
                str = null;
                role = null;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv;
            }
            Modifier modifier$iv = ClickableKt.clickable-O2vRcR0$default(modifier2, mutableInteractionSource2, indication, z, str, role, (Function0) obj2, 28, (Object) null);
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            DesktopCastUi desktopCastUiPlayerScreen$lambda$21 = PlayerScreen$lambda$21($currentCastUi$delegate);
            PlayerUiState playerUiState = (PlayerUiState) $currentUiState.getValue();
            PlaybackState playbackState = (PlaybackState) $currentPlaybackState.getValue();
            String strPlayerScreen$lambda$5 = PlayerScreen$lambda$5($currentEffectiveAnime4KQuality$delegate);
            boolean invalid$iv2 = $composer.changedInstance($viewModel);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$controlsPanel$1$1$1$1$3$1$1($viewModel);
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv2;
            }
            Function0 function0 = (KFunction) obj3;
            boolean invalid$iv3 = $composer.changedInstance($viewModel);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$controlsPanel$1$1$1$1$3$2$1($viewModel);
                $composer.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv3;
            }
            Function0 function1 = (KFunction) obj4;
            Function1<Long, Unit> function1PlayerScreen$lambda$70 = PlayerScreen$lambda$70($seekTo$delegate);
            Function1<Long, Unit> function1PlayerScreen$lambda$72 = PlayerScreen$lambda$72($seekBy$delegate);
            boolean zBooleanValue = ((Boolean) $currentBufferingVisible.getValue()).booleanValue();
            DesktopSeekFeedback desktopSeekFeedback = (DesktopSeekFeedback) $currentSeekFeedback.getValue();
            boolean invalid$iv4 = $composer.changedInstance($viewModel);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv5 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$controlsPanel$1$1$1$1$3$3$1($viewModel);
                $composer.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv4;
            }
            Function0 function2 = (KFunction) obj5;
            boolean invalid$iv5 = $composer.changedInstance($viewModel);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv6 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$controlsPanel$1$1$1$1$3$4$1($viewModel);
                $composer.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv5;
            }
            Function1 function3 = (KFunction) obj6;
            boolean invalid$iv6 = $composer.changedInstance($viewModel);
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv7 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$controlsPanel$1$1$1$1$3$5$1($viewModel);
                $composer.updateRememberedValue(value$iv7);
                obj7 = value$iv7;
            } else {
                obj7 = it$iv6;
            }
            Function0 function4 = (KFunction) obj7;
            boolean invalid$iv7 = $composer.changedInstance($viewModel);
            Object it$iv7 = $composer.rememberedValue();
            if (invalid$iv7 || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv8 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$controlsPanel$1$1$1$1$3$6$1($viewModel);
                $composer.updateRememberedValue(value$iv8);
                obj8 = value$iv8;
            } else {
                obj8 = it$iv7;
            }
            Function0 function5 = (KFunction) obj8;
            boolean invalid$iv8 = $composer.changedInstance($viewModel);
            Object it$iv8 = $composer.rememberedValue();
            if (invalid$iv8 || it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv9 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$controlsPanel$1$1$1$1$3$7$1($viewModel);
                $composer.updateRememberedValue(value$iv9);
                obj9 = value$iv9;
            } else {
                obj9 = it$iv8;
            }
            Function0 function6 = (KFunction) obj9;
            boolean invalid$iv9 = $composer.changedInstance($viewModel);
            Object it$iv9 = $composer.rememberedValue();
            if (invalid$iv9 || it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv10 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$controlsPanel$1$1$1$1$3$8$1($viewModel);
                $composer.updateRememberedValue(value$iv10);
                obj10 = value$iv10;
            } else {
                obj10 = it$iv9;
            }
            Function1 function7 = (KFunction) obj10;
            boolean invalid$iv10 = $composer.changedInstance($viewModel);
            Object it$iv10 = $composer.rememberedValue();
            if (invalid$iv10 || it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv11 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$controlsPanel$1$1$1$1$3$9$1($viewModel);
                $composer.updateRememberedValue(value$iv11);
                obj11 = value$iv11;
            } else {
                obj11 = it$iv10;
            }
            Function1 function8 = (KFunction) obj11;
            boolean invalid$iv11 = $composer.changedInstance($viewModel);
            Object it$iv11 = $composer.rememberedValue();
            if (invalid$iv11 || it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv12 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$controlsPanel$1$1$1$1$3$10$1($viewModel);
                $composer.updateRememberedValue(value$iv12);
                obj12 = value$iv12;
            } else {
                obj12 = it$iv11;
            }
            Function1 function9 = (KFunction) obj12;
            boolean zBooleanValue2 = ((Boolean) $currentControlsVisible.getValue()).booleanValue();
            boolean zBooleanValue3 = ((Boolean) $currentIsFullscreen.getValue()).booleanValue();
            DesktopPlayerDialog desktopPlayerDialog = (DesktopPlayerDialog) $currentDialog.getValue();
            boolean invalid$iv12 = $composer.changedInstance($viewModel);
            Object it$iv12 = $composer.rememberedValue();
            if (invalid$iv12 || it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv13 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$controlsPanel$1$1$1$1$3$11$1($viewModel);
                $composer.updateRememberedValue(value$iv13);
                obj13 = value$iv13;
            } else {
                obj13 = it$iv12;
            }
            Function1 function10 = (KFunction) obj13;
            DesktopCastUi desktopCastUi = desktopCastUiPlayerScreen$lambda$21;
            PlayerUiState playerUiState2 = playerUiState;
            PlaybackState playbackState2 = playbackState;
            String str2 = strPlayerScreen$lambda$5;
            Function0 function11 = function0;
            Function0 function12 = function1;
            Function1<Long, Unit> function13 = function1PlayerScreen$lambda$70;
            Function0 function14 = function2;
            Function1 function15 = function3;
            Function1 function16 = $onAnime4KSelected;
            Function0 function17 = function4;
            Function0 function18 = function5;
            Function0 function19 = function6;
            Function1 function20 = function7;
            Function1 function21 = function8;
            Function1 function22 = function9;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = zBooleanValue2;
            boolean invalid$iv13 = $composer.changed($currentToggleControls$delegate);
            Object it$iv13 = $composer.rememberedValue();
            if (invalid$iv13 || it$iv13 == Composer.Companion.getEmpty()) {
                Object value$iv14 = () -> {
                    return PlayerScreen$lambda$94$0$1$0$0$0$2$11$0(r0);
                };
                desktopCastUi = desktopCastUi;
                playerUiState2 = playerUiState2;
                playbackState2 = playbackState2;
                str2 = str2;
                function11 = function11;
                function12 = function12;
                function13 = function13;
                function14 = function14;
                function15 = function15;
                function16 = function16;
                function17 = function17;
                function18 = function18;
                function19 = function19;
                function20 = function20;
                function21 = function21;
                function22 = function22;
                z2 = false;
                z3 = false;
                z4 = z4;
                $composer.updateRememberedValue(value$iv14);
                obj14 = value$iv14;
            } else {
                obj14 = it$iv13;
            }
            Function0 function23 = (Function0) obj14;
            boolean z5 = zBooleanValue3;
            Function0 function24 = $onToggleFullscreen;
            Object it$iv14 = $composer.rememberedValue();
            if (it$iv14 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi2 = desktopCastUi;
                Object value$iv15 = (v1) -> {
                    return PlayerScreen$lambda$94$0$1$0$0$0$2$12$0(r0, v1);
                };
                desktopCastUi = desktopCastUi2;
                playerUiState2 = playerUiState2;
                playbackState2 = playbackState2;
                str2 = str2;
                function11 = function11;
                function12 = function12;
                function13 = function13;
                function14 = function14;
                function15 = function15;
                function16 = function16;
                function17 = function17;
                function18 = function18;
                function19 = function19;
                function20 = function20;
                function21 = function21;
                function22 = function22;
                z2 = false;
                z3 = false;
                z4 = z4;
                function23 = function23;
                z5 = z5;
                function24 = function24;
                $composer.updateRememberedValue(value$iv15);
                obj15 = value$iv15;
            } else {
                obj15 = it$iv14;
            }
            Function1 function25 = (Function1) obj15;
            DesktopPlayerDialog desktopPlayerDialog2 = desktopPlayerDialog;
            boolean invalid$iv14 = $composer.changed($togglePlayerDialog$delegate);
            Object it$iv15 = $composer.rememberedValue();
            if (invalid$iv14 || it$iv15 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi3 = desktopCastUi;
                Object value$iv16 = (v1) -> {
                    return PlayerScreen$lambda$94$0$1$0$0$0$2$13$0(r0, v1);
                };
                desktopCastUi = desktopCastUi3;
                playerUiState2 = playerUiState2;
                playbackState2 = playbackState2;
                str2 = str2;
                function11 = function11;
                function12 = function12;
                function13 = function13;
                function14 = function14;
                function15 = function15;
                function16 = function16;
                function17 = function17;
                function18 = function18;
                function19 = function19;
                function20 = function20;
                function21 = function21;
                function22 = function22;
                z2 = false;
                z3 = false;
                z4 = z4;
                function23 = function23;
                z5 = z5;
                function24 = function24;
                function25 = function25;
                desktopPlayerDialog2 = desktopPlayerDialog2;
                $composer.updateRememberedValue(value$iv16);
                obj16 = value$iv16;
            } else {
                obj16 = it$iv15;
            }
            int i = PlayerUiState.$stable << 3;
            int i2 = PlaybackState.$stable;
            int i3 = DesktopSeekFeedback.$stable;
            PlayerOverlayContent(desktopCastUi, playerUiState2, playbackState2, str2, function11, function12, function13, function14, function15, function16, function17, function18, function19, function20, function21, function22, z2, z3, z4, function23, z5, function24, function25, desktopPlayerDialog2, (Function1) obj16, $dismissPlayerDialog, $snackbarHostState, $safeNavigateBack, function10, function1PlayerScreen$lambda$72, zBooleanValue, desktopSeekFeedback, $composer, i, 14155776, 1769856, 0, 0, 0);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$94$0$1$0$0$0$1$0(State $currentToggleControls$delegate) {
        PlayerScreen$lambda$86($currentToggleControls$delegate).invoke();
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$94$0$1$0$0$0$2$11$0(State $currentToggleControls$delegate) {
        PlayerScreen$lambda$86($currentToggleControls$delegate).invoke();
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$94$0$1$0$0$0$2$12$0(MutableState $dismissControlMenu$delegate, Function0 it) {
        $dismissControlMenu$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$94$0$1$0$0$0$2$13$0(State $togglePlayerDialog$delegate, DesktopPlayerDialog it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PlayerScreen$lambda$74($togglePlayerDialog$delegate).invoke(it);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -744274603, startOffset = 48272, endOffset = 50860)
    @Composable
    private static final Unit PlayerScreen$lambda$94$0$2$0$0$0(State $currentUiState, State $currentPlaybackState, PlayerViewModel $viewModel, Function1 $onAnime4KSelected, boolean $isTransitioning, State $currentIsFullscreen, Function0 $onToggleFullscreen, SnackbarHostState $snackbarHostState, Function0 $safeNavigateBack, State $currentCastUi$delegate, State $currentEffectiveAnime4KQuality$delegate, MutableState $dismissControlMenu$delegate, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-744274603, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1042)");
            }
            KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(1935721431, true, (v12, v13) -> {
                return PlayerScreen$lambda$94$0$2$0$0$0$0(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, v12, v13);
            }, $composer, 54), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1935721431, startOffset = 48318, endOffset = 50830)
    @Composable
    private static final Unit PlayerScreen$lambda$94$0$2$0$0$0$0(State $currentUiState, State $currentPlaybackState, PlayerViewModel $viewModel, Function1 $onAnime4KSelected, boolean $isTransitioning, State $currentIsFullscreen, Function0 $onToggleFullscreen, SnackbarHostState $snackbarHostState, Function0 $safeNavigateBack, State $currentCastUi$delegate, State $currentEffectiveAnime4KQuality$delegate, MutableState $dismissControlMenu$delegate, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1935721431, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1043)");
            }
            DesktopCastUi desktopCastUiPlayerScreen$lambda$21 = PlayerScreen$lambda$21($currentCastUi$delegate);
            PlayerUiState playerUiState = (PlayerUiState) $currentUiState.getValue();
            PlaybackState playbackState = (PlaybackState) $currentPlaybackState.getValue();
            String strPlayerScreen$lambda$5 = PlayerScreen$lambda$5($currentEffectiveAnime4KQuality$delegate);
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$1$1($viewModel);
                desktopCastUiPlayerScreen$lambda$21 = desktopCastUiPlayerScreen$lambda$21;
                playerUiState = playerUiState;
                playbackState = playbackState;
                strPlayerScreen$lambda$5 = strPlayerScreen$lambda$5;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Function0 function0 = (KFunction) obj;
            boolean invalid$iv2 = $composer.changedInstance($viewModel);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi = desktopCastUiPlayerScreen$lambda$21;
                Object value$iv2 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$2$1($viewModel);
                desktopCastUiPlayerScreen$lambda$21 = desktopCastUi;
                playerUiState = playerUiState;
                playbackState = playbackState;
                strPlayerScreen$lambda$5 = strPlayerScreen$lambda$5;
                function0 = function0;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Function0 function1 = (KFunction) obj2;
            boolean invalid$iv3 = $composer.changedInstance($viewModel);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi2 = desktopCastUiPlayerScreen$lambda$21;
                Object value$iv3 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$3$1($viewModel);
                desktopCastUiPlayerScreen$lambda$21 = desktopCastUi2;
                playerUiState = playerUiState;
                playbackState = playbackState;
                strPlayerScreen$lambda$5 = strPlayerScreen$lambda$5;
                function0 = function0;
                function1 = function1;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            Function1 function2 = (KFunction) obj3;
            boolean invalid$iv4 = $composer.changedInstance($viewModel);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi3 = desktopCastUiPlayerScreen$lambda$21;
                Object value$iv4 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$4$1($viewModel);
                desktopCastUiPlayerScreen$lambda$21 = desktopCastUi3;
                playerUiState = playerUiState;
                playbackState = playbackState;
                strPlayerScreen$lambda$5 = strPlayerScreen$lambda$5;
                function0 = function0;
                function1 = function1;
                function2 = function2;
                $composer.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            Function0 function3 = (KFunction) obj4;
            boolean invalid$iv5 = $composer.changedInstance($viewModel);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi4 = desktopCastUiPlayerScreen$lambda$21;
                Object value$iv5 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$5$1($viewModel);
                desktopCastUiPlayerScreen$lambda$21 = desktopCastUi4;
                playerUiState = playerUiState;
                playbackState = playbackState;
                strPlayerScreen$lambda$5 = strPlayerScreen$lambda$5;
                function0 = function0;
                function1 = function1;
                function2 = function2;
                function3 = function3;
                $composer.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            Function1 function4 = (KFunction) obj5;
            Function1 function5 = $onAnime4KSelected;
            boolean invalid$iv6 = $composer.changedInstance($viewModel);
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi5 = desktopCastUiPlayerScreen$lambda$21;
                Object value$iv6 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$6$1($viewModel);
                desktopCastUiPlayerScreen$lambda$21 = desktopCastUi5;
                playerUiState = playerUiState;
                playbackState = playbackState;
                strPlayerScreen$lambda$5 = strPlayerScreen$lambda$5;
                function0 = function0;
                function1 = function1;
                function2 = function2;
                function3 = function3;
                function4 = function4;
                function5 = function5;
                $composer.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv6;
            }
            Function0 function6 = (KFunction) obj6;
            boolean invalid$iv7 = $composer.changedInstance($viewModel);
            Object it$iv7 = $composer.rememberedValue();
            if (invalid$iv7 || it$iv7 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi6 = desktopCastUiPlayerScreen$lambda$21;
                Object value$iv7 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$7$1($viewModel);
                desktopCastUiPlayerScreen$lambda$21 = desktopCastUi6;
                playerUiState = playerUiState;
                playbackState = playbackState;
                strPlayerScreen$lambda$5 = strPlayerScreen$lambda$5;
                function0 = function0;
                function1 = function1;
                function2 = function2;
                function3 = function3;
                function4 = function4;
                function5 = function5;
                function6 = function6;
                $composer.updateRememberedValue(value$iv7);
                obj7 = value$iv7;
            } else {
                obj7 = it$iv7;
            }
            Function0 function7 = (KFunction) obj7;
            boolean invalid$iv8 = $composer.changedInstance($viewModel);
            Object it$iv8 = $composer.rememberedValue();
            if (invalid$iv8 || it$iv8 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi7 = desktopCastUiPlayerScreen$lambda$21;
                Object value$iv8 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$8$1($viewModel);
                desktopCastUiPlayerScreen$lambda$21 = desktopCastUi7;
                playerUiState = playerUiState;
                playbackState = playbackState;
                strPlayerScreen$lambda$5 = strPlayerScreen$lambda$5;
                function0 = function0;
                function1 = function1;
                function2 = function2;
                function3 = function3;
                function4 = function4;
                function5 = function5;
                function6 = function6;
                function7 = function7;
                $composer.updateRememberedValue(value$iv8);
                obj8 = value$iv8;
            } else {
                obj8 = it$iv8;
            }
            Function0 function8 = (KFunction) obj8;
            boolean invalid$iv9 = $composer.changedInstance($viewModel);
            Object it$iv9 = $composer.rememberedValue();
            if (invalid$iv9 || it$iv9 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi8 = desktopCastUiPlayerScreen$lambda$21;
                Object value$iv9 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$9$1($viewModel);
                desktopCastUiPlayerScreen$lambda$21 = desktopCastUi8;
                playerUiState = playerUiState;
                playbackState = playbackState;
                strPlayerScreen$lambda$5 = strPlayerScreen$lambda$5;
                function0 = function0;
                function1 = function1;
                function2 = function2;
                function3 = function3;
                function4 = function4;
                function5 = function5;
                function6 = function6;
                function7 = function7;
                function8 = function8;
                $composer.updateRememberedValue(value$iv9);
                obj9 = value$iv9;
            } else {
                obj9 = it$iv9;
            }
            Function1 function9 = (KFunction) obj9;
            boolean invalid$iv10 = $composer.changedInstance($viewModel);
            Object it$iv10 = $composer.rememberedValue();
            if (invalid$iv10 || it$iv10 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi9 = desktopCastUiPlayerScreen$lambda$21;
                Object value$iv10 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$10$1($viewModel);
                desktopCastUiPlayerScreen$lambda$21 = desktopCastUi9;
                playerUiState = playerUiState;
                playbackState = playbackState;
                strPlayerScreen$lambda$5 = strPlayerScreen$lambda$5;
                function0 = function0;
                function1 = function1;
                function2 = function2;
                function3 = function3;
                function4 = function4;
                function5 = function5;
                function6 = function6;
                function7 = function7;
                function8 = function8;
                function9 = function9;
                $composer.updateRememberedValue(value$iv10);
                obj10 = value$iv10;
            } else {
                obj10 = it$iv10;
            }
            Function1 function10 = (KFunction) obj10;
            boolean invalid$iv11 = $composer.changedInstance($viewModel);
            Object it$iv11 = $composer.rememberedValue();
            if (invalid$iv11 || it$iv11 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi10 = desktopCastUiPlayerScreen$lambda$21;
                Object value$iv11 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$11$1($viewModel);
                desktopCastUiPlayerScreen$lambda$21 = desktopCastUi10;
                playerUiState = playerUiState;
                playbackState = playbackState;
                strPlayerScreen$lambda$5 = strPlayerScreen$lambda$5;
                function0 = function0;
                function1 = function1;
                function2 = function2;
                function3 = function3;
                function4 = function4;
                function5 = function5;
                function6 = function6;
                function7 = function7;
                function8 = function8;
                function9 = function9;
                function10 = function10;
                $composer.updateRememberedValue(value$iv11);
                obj11 = value$iv11;
            } else {
                obj11 = it$iv11;
            }
            Function1 function11 = (KFunction) obj11;
            boolean z = true;
            boolean z2 = $isTransitioning;
            boolean z3 = false;
            Object it$iv12 = $composer.rememberedValue();
            if (it$iv12 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi11 = desktopCastUiPlayerScreen$lambda$21;
                Object value$iv12 = PlayerScreen_desktopKt::PlayerScreen$lambda$94$0$2$0$0$0$0$11$0;
                desktopCastUiPlayerScreen$lambda$21 = desktopCastUi11;
                playerUiState = playerUiState;
                playbackState = playbackState;
                strPlayerScreen$lambda$5 = strPlayerScreen$lambda$5;
                function0 = function0;
                function1 = function1;
                function2 = function2;
                function3 = function3;
                function4 = function4;
                function5 = function5;
                function6 = function6;
                function7 = function7;
                function8 = function8;
                function9 = function9;
                function10 = function10;
                function11 = function11;
                z = true;
                z2 = z2;
                z3 = false;
                $composer.updateRememberedValue(value$iv12);
                obj12 = value$iv12;
            } else {
                obj12 = it$iv12;
            }
            Function0 function12 = (Function0) obj12;
            boolean zBooleanValue = ((Boolean) $currentIsFullscreen.getValue()).booleanValue();
            Function0 function13 = $onToggleFullscreen;
            Object it$iv13 = $composer.rememberedValue();
            if (it$iv13 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi12 = desktopCastUiPlayerScreen$lambda$21;
                Object value$iv13 = (v1) -> {
                    return PlayerScreen$lambda$94$0$2$0$0$0$0$12$0(r0, v1);
                };
                desktopCastUiPlayerScreen$lambda$21 = desktopCastUi12;
                playerUiState = playerUiState;
                playbackState = playbackState;
                strPlayerScreen$lambda$5 = strPlayerScreen$lambda$5;
                function0 = function0;
                function1 = function1;
                function2 = function2;
                function3 = function3;
                function4 = function4;
                function5 = function5;
                function6 = function6;
                function7 = function7;
                function8 = function8;
                function9 = function9;
                function10 = function10;
                function11 = function11;
                z = true;
                z2 = z2;
                z3 = false;
                function12 = function12;
                zBooleanValue = zBooleanValue;
                function13 = function13;
                $composer.updateRememberedValue(value$iv13);
                obj13 = value$iv13;
            } else {
                obj13 = it$iv13;
            }
            Function1 function14 = (Function1) obj13;
            DesktopPlayerDialog desktopPlayerDialog = null;
            Object it$iv14 = $composer.rememberedValue();
            if (it$iv14 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi13 = desktopCastUiPlayerScreen$lambda$21;
                Object value$iv14 = PlayerScreen_desktopKt::PlayerScreen$lambda$94$0$2$0$0$0$0$13$0;
                desktopCastUiPlayerScreen$lambda$21 = desktopCastUi13;
                playerUiState = playerUiState;
                playbackState = playbackState;
                strPlayerScreen$lambda$5 = strPlayerScreen$lambda$5;
                function0 = function0;
                function1 = function1;
                function2 = function2;
                function3 = function3;
                function4 = function4;
                function5 = function5;
                function6 = function6;
                function7 = function7;
                function8 = function8;
                function9 = function9;
                function10 = function10;
                function11 = function11;
                z = true;
                z2 = z2;
                z3 = false;
                function12 = function12;
                zBooleanValue = zBooleanValue;
                function13 = function13;
                function14 = function14;
                desktopPlayerDialog = null;
                $composer.updateRememberedValue(value$iv14);
                obj14 = value$iv14;
            } else {
                obj14 = it$iv14;
            }
            Function1 function15 = (Function1) obj14;
            Object it$iv15 = $composer.rememberedValue();
            if (it$iv15 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi14 = desktopCastUiPlayerScreen$lambda$21;
                Object value$iv15 = PlayerScreen_desktopKt::PlayerScreen$lambda$94$0$2$0$0$0$0$14$0;
                desktopCastUiPlayerScreen$lambda$21 = desktopCastUi14;
                playerUiState = playerUiState;
                playbackState = playbackState;
                strPlayerScreen$lambda$5 = strPlayerScreen$lambda$5;
                function0 = function0;
                function1 = function1;
                function2 = function2;
                function3 = function3;
                function4 = function4;
                function5 = function5;
                function6 = function6;
                function7 = function7;
                function8 = function8;
                function9 = function9;
                function10 = function10;
                function11 = function11;
                z = true;
                z2 = z2;
                z3 = false;
                function12 = function12;
                zBooleanValue = zBooleanValue;
                function13 = function13;
                function14 = function14;
                desktopPlayerDialog = null;
                function15 = function15;
                $composer.updateRememberedValue(value$iv15);
                obj15 = value$iv15;
            } else {
                obj15 = it$iv15;
            }
            Function1 function16 = (Function1) obj15;
            SnackbarHostState snackbarHostState = $snackbarHostState;
            Function0 function17 = $safeNavigateBack;
            boolean invalid$iv12 = $composer.changedInstance($viewModel);
            Object it$iv16 = $composer.rememberedValue();
            if (invalid$iv12 || it$iv16 == Composer.Companion.getEmpty()) {
                DesktopCastUi desktopCastUi15 = desktopCastUiPlayerScreen$lambda$21;
                Object value$iv16 = (KFunction) new PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$16$1($viewModel);
                desktopCastUiPlayerScreen$lambda$21 = desktopCastUi15;
                playerUiState = playerUiState;
                playbackState = playbackState;
                strPlayerScreen$lambda$5 = strPlayerScreen$lambda$5;
                function0 = function0;
                function1 = function1;
                function2 = function2;
                function3 = function3;
                function4 = function4;
                function5 = function5;
                function6 = function6;
                function7 = function7;
                function8 = function8;
                function9 = function9;
                function10 = function10;
                function11 = function11;
                z = true;
                z2 = z2;
                z3 = false;
                function12 = function12;
                zBooleanValue = zBooleanValue;
                function13 = function13;
                function14 = function14;
                desktopPlayerDialog = null;
                function15 = function15;
                function16 = function16;
                snackbarHostState = snackbarHostState;
                function17 = function17;
                $composer.updateRememberedValue(value$iv16);
                obj16 = value$iv16;
            } else {
                obj16 = it$iv16;
            }
            int i = PlayerUiState.$stable << 3;
            int i2 = PlaybackState.$stable;
            PlayerOverlayContent(desktopCastUiPlayerScreen$lambda$21, playerUiState, playbackState, strPlayerScreen$lambda$5, function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, z, z2, z3, function12, zBooleanValue, function13, function14, desktopPlayerDialog, function15, function16, snackbarHostState, function17, (KFunction) obj16, null, false, null, $composer, i, 907542528, 1797504, 0, 1610612736, 1);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$94$0$2$0$0$0$0$11$0() {
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$94$0$2$0$0$0$0$12$0(MutableState $dismissControlMenu$delegate, Function0 it) {
        $dismissControlMenu$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$94$0$2$0$0$0$0$13$0(DesktopPlayerDialog it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$94$0$2$0$0$0$0$14$0(DesktopPlayerDialog it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlayerScreen$lambda$94$0$hideOverlayWindows(JWindow controlsWindow, AtomicReference<JWindow> atomicReference) {
        controlsWindow.setVisible(false);
        JWindow jWindow = atomicReference.get();
        if (jWindow != null) {
            jWindow.setVisible(false);
        }
    }

    private static final boolean PlayerScreen$lambda$94$0$controlsOverlayIsNeeded(State<PlayerUiState> state, State<Boolean> state2, State<? extends DesktopPlayerDialog> state3, State<Boolean> state4, State<DesktopSeekFeedback> state5, State<DesktopCastUi> state6) {
        PlayerUiState ui = (PlayerUiState) state.getValue();
        if (PlayerScreen$lambda$21(state6).isCasting() || ((Boolean) state2.getValue()).booleanValue() || state3.getValue() != null || ((Boolean) state4.getValue()).booleanValue() || state5.getValue() != null) {
            return true;
        }
        PlayerError error = ui.getError();
        boolean z = error != null && error.getShouldShowDialog();
        return (!z && ui.getCountdownSeconds() == null && ui.getNetworkBanner() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:70:0x0189  */
    public static final void PlayerScreen$lambda$94$0$syncOverlayBounds(AtomicBoolean overlayClosingRef, Ref.BooleanRef ownerIsActive, PlatformPlayer platformPlayer, Window mainWindow, boolean isWindows, State<Boolean> state, JWindow controlsWindow, State<PlayerUiState> state2, State<? extends DesktopPlayerDialog> state3, State<Boolean> state4, AtomicReference<JWindow> atomicReference, State<DesktopCastUi> state5, State<Boolean> state6, State<Boolean> state7, State<DesktopSeekFeedback> state8, State<Boolean> state9) {
        boolean z;
        if (overlayClosingRef.get()) {
            return;
        }
        if (!ownerIsActive.element) {
            PlayerScreen$lambda$94$0$hideOverlayWindows(controlsWindow, atomicReference);
            return;
        }
        Component panel = platformPlayer.getVideoPanel();
        try {
            Point loc = panel.getLocationOnScreen();
            boolean z2 = mainWindow != null && mainWindow.isAlwaysOnTop();
            boolean mainIsAlwaysOnTop = z2 || (!isWindows && ((Boolean) state.getValue()).booleanValue());
            if (controlsWindow.getX() != loc.x || controlsWindow.getY() != loc.y || controlsWindow.getWidth() != panel.getWidth() || controlsWindow.getHeight() != panel.getHeight()) {
                controlsWindow.setBounds(loc.x, loc.y, panel.getWidth(), panel.getHeight());
            }
            if (controlsWindow.isAlwaysOnTop() != mainIsAlwaysOnTop) {
                controlsWindow.setAlwaysOnTop(mainIsAlwaysOnTop);
            }
            PlayerError error = ((PlayerUiState) state2.getValue()).getError();
            boolean z3 = error != null && error.getShouldShowDialog();
            boolean hasBlockingError = z3 || (state3.getValue() instanceof DesktopPlayerDialog.Points);
            boolean zBooleanValue = ((Boolean) state4.getValue()).booleanValue();
            boolean zIsCasting = PlayerScreen$lambda$21(state5).isCasting();
            PlayerUiState playerUiState = (PlayerUiState) state2.getValue();
            if (PlayerScreen$lambda$21(state5).isCasting() || ((Boolean) state6.getValue()).booleanValue() || state3.getValue() != null || ((Boolean) state7.getValue()).booleanValue() || state8.getValue() != null) {
                z = true;
            } else {
                PlayerError error2 = playerUiState.getError();
                boolean z4 = error2 != null && error2.getShouldShowDialog();
                if (!z4 && playerUiState.getCountdownSeconds() == null && playerUiState.getNetworkBanner() == null) {
                    z = false;
                } else {
                    z = true;
                }
            }
            boolean showControlsWindow = shouldShowDesktopControlsWindow(zBooleanValue, z, hasBlockingError, zIsCasting);
            if (showControlsWindow && !controlsWindow.isVisible() && panel.getWidth() > 0) {
                controlsWindow.repaint();
                controlsWindow.setVisible(true);
            } else if (!showControlsWindow && controlsWindow.isVisible()) {
                controlsWindow.setVisible(false);
            }
            JWindow lw = atomicReference.get();
            if (lw != null) {
                if (lw.getX() != loc.x || lw.getY() != loc.y || lw.getWidth() != panel.getWidth() || lw.getHeight() != panel.getHeight()) {
                    lw.setBounds(loc.x, loc.y, panel.getWidth(), panel.getHeight());
                }
                if (lw.isAlwaysOnTop() != mainIsAlwaysOnTop) {
                    lw.setAlwaysOnTop(mainIsAlwaysOnTop);
                }
                boolean z5 = ((Boolean) state9.getValue()).booleanValue() && !hasBlockingError;
                boolean showLoadingWindow = z5;
                if (z5 || !lw.isVisible()) {
                    if (!showLoadingWindow || lw.isVisible() || panel.getWidth() <= 0) {
                        return;
                    }
                    lw.setVisible(true);
                    return;
                }
                lw.setVisible(false);
            }
        } catch (Exception unused) {
        }
    }

    private static final Unit PlayerScreen$lambda$94$0$4(AtomicBoolean $overlayClosingRef, Ref.BooleanRef $ownerIsActive, PlatformPlayer $platformPlayer, Window $mainWindow, boolean $isWindows, State $currentIsFullscreen, JWindow $controlsWindow, State $currentUiState, State $currentDialog, State $currentHasPlaybackStarted, AtomicReference $loadingWindowRef, State $currentCastUi$delegate, State $currentControlsVisible, State $currentBufferingVisible, State $currentSeekFeedback, State $currentShowLoading) {
        PlayerScreen$lambda$94$0$syncOverlayBounds($overlayClosingRef, $ownerIsActive, $platformPlayer, $mainWindow, $isWindows, $currentIsFullscreen, $controlsWindow, $currentUiState, $currentDialog, $currentHasPlaybackStarted, $loadingWindowRef, $currentCastUi$delegate, $currentControlsVisible, $currentBufferingVisible, $currentSeekFeedback, $currentShowLoading);
        return Unit.INSTANCE;
    }

    private static final void PlayerScreen$lambda$94$0$5(AtomicBoolean $overlayClosingRef, Ref.BooleanRef $ownerIsActive, PlatformPlayer $platformPlayer, Window $mainWindow, boolean $isWindows, State $currentIsFullscreen, JWindow $controlsWindow, State $currentUiState, State $currentDialog, State $currentHasPlaybackStarted, AtomicReference $loadingWindowRef, State $currentCastUi$delegate, State $currentControlsVisible, State $currentBufferingVisible, State $currentSeekFeedback, State $currentShowLoading) {
        PlayerScreen$lambda$94$0$syncOverlayBounds($overlayClosingRef, $ownerIsActive, $platformPlayer, $mainWindow, $isWindows, $currentIsFullscreen, $controlsWindow, $currentUiState, $currentDialog, $currentHasPlaybackStarted, $loadingWindowRef, $currentCastUi$delegate, $currentControlsVisible, $currentBufferingVisible, $currentSeekFeedback, $currentShowLoading);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -495278587, startOffset = 60196, endOffset = 64411)
    @Composable
    private static final void LinuxPrePlaybackWindow(Component videoPanel, String selectedLanguage, PlayerError blockingError, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, boolean visible, AtomicReference<JWindow> atomicReference, Composer $composer, int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-495278587);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(videoPanel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selectedLanguage) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(blockingError) : $composer2.changedInstance(blockingError) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changed(visible) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= $composer2.changedInstance(atomicReference) ? 8388608 : 4194304;
        }
        if (!$composer2.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-495278587, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxPrePlaybackWindow (PlayerScreen.desktop.kt:1289)");
            }
            State currentLanguage = SnapshotStateKt.rememberUpdatedState(selectedLanguage, $composer2, 14 & ($dirty >> 3));
            State currentBlockingError = SnapshotStateKt.rememberUpdatedState(blockingError, $composer2, PlayerError.$stable | (14 & ($dirty >> 6)));
            State currentOnRetry = SnapshotStateKt.rememberUpdatedState(function0, $composer2, 14 & ($dirty >> 9));
            State currentOnDismissError = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 12));
            State currentOnNavigateBack = SnapshotStateKt.rememberUpdatedState(function2, $composer2, 14 & ($dirty >> 15));
            State currentVisible = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(visible), $composer2, 14 & ($dirty >> 18));
            Component component = videoPanel;
            boolean invalid$iv = $composer2.changedInstance(videoPanel) | $composer2.changed(currentBlockingError) | $composer2.changed(currentOnRetry) | $composer2.changed(currentOnDismissError) | $composer2.changed(currentOnNavigateBack) | $composer2.changed(currentLanguage) | $composer2.changedInstance(atomicReference) | $composer2.changed(currentVisible);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v8) -> {
                    return LinuxPrePlaybackWindow$lambda$0$0(r0, r1, r2, r3, r4, r5, r6, r7, v8);
                };
                component = component;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            EffectsKt.DisposableEffect(component, (Function1) obj, $composer2, 14 & $dirty);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return LinuxPrePlaybackWindow$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 81946443, startOffset = 61258, endOffset = 61875)
    @Composable
    private static final Unit LinuxPrePlaybackWindow$lambda$0$0$1$0(State $currentBlockingError, State $currentOnRetry, State $currentOnDismissError, State $currentOnNavigateBack, State $currentLanguage, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(81946443, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxPrePlaybackWindow.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1306)");
            }
            KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-291303731, true, (v5, v6) -> {
                return LinuxPrePlaybackWindow$lambda$0$0$1$0$0(r2, r3, r4, r5, r6, v5, v6);
            }, $composer, 54), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -291303731, startOffset = 61288, endOffset = 61861)
    @Composable
    private static final Unit LinuxPrePlaybackWindow$lambda$0$0$1$0$0(State $currentBlockingError, State $currentOnRetry, State $currentOnDismissError, State $currentOnNavigateBack, State $currentLanguage, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-291303731, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxPrePlaybackWindow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1307)");
            }
            PlayerError error = (PlayerError) $currentBlockingError.getValue();
            if (error != null) {
                $composer.startReplaceGroup(1899564706);
                PlayerErrorOverlayKt.PlayerErrorOverlay(error, (Function0) $currentOnRetry.getValue(), (Function0) $currentOnDismissError.getValue(), (Function0) $currentOnNavigateBack.getValue(), null, $composer, PlayerError.$stable, 16);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1899899847);
                PlayerLoadingOverlayKt.PlayerLoadingOverlay((String) $currentLanguage.getValue(), null, $composer, 0, 2);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LinuxPrePlaybackWindow$lambda$0$0$syncBoundsAndVisibility(AtomicBoolean closed, State<Boolean> state, Component $videoPanel, JWindow loadingWindow, DisposableEffectScope $this_DisposableEffect) {
        if (closed.get()) {
            return;
        }
        if (!((Boolean) state.getValue()).booleanValue() || !$videoPanel.isShowing() || $videoPanel.getWidth() <= 0 || $videoPanel.getHeight() <= 0) {
            loadingWindow.setVisible(false);
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            Point location = $videoPanel.getLocationOnScreen();
            if (loadingWindow.getX() != location.x || loadingWindow.getY() != location.y || loadingWindow.getWidth() != $videoPanel.getWidth() || loadingWindow.getHeight() != $videoPanel.getHeight()) {
                loadingWindow.setBounds(location.x, location.y, $videoPanel.getWidth(), $videoPanel.getHeight());
            }
            if (!loadingWindow.isVisible()) {
                loadingWindow.setVisible(true);
            }
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private static final void LinuxPrePlaybackWindow$lambda$0$0$4(AtomicBoolean $closed, State $currentVisible, Component $videoPanel, JWindow $loadingWindow, DisposableEffectScope $this_DisposableEffect, ActionEvent it) {
        LinuxPrePlaybackWindow$lambda$0$0$syncBoundsAndVisibility($closed, $currentVisible, $videoPanel, $loadingWindow, $this_DisposableEffect);
    }

    private static final void LinuxPrePlaybackWindow$lambda$0$0$syncBoundsAndVisibility$6(AtomicBoolean $closed, State $currentVisible, Component $videoPanel, JWindow $loadingWindow, DisposableEffectScope $this_DisposableEffect) {
        LinuxPrePlaybackWindow$lambda$0$0$syncBoundsAndVisibility($closed, $currentVisible, $videoPanel, $loadingWindow, $this_DisposableEffect);
    }

    private static LinuxBlockingErrorSurface linuxBlockingErrorSurface(boolean hasPlaybackStarted, boolean hasBlockingError) {
        if (hasBlockingError) {
            return hasPlaybackStarted ? LinuxBlockingErrorSurface.MPV_OVERLAY : LinuxBlockingErrorSurface.PRE_PLAYBACK_WINDOW;
        }
        return null;
    }

    private static LinuxPrePlaybackOverlayContent linuxPrePlaybackOverlayContent(boolean showLoading, boolean hasPlaybackStarted, boolean hasBlockingError) {
        if (!hasPlaybackStarted) {
            if (hasBlockingError) {
                return LinuxPrePlaybackOverlayContent.ERROR;
            }
            if (showLoading) {
                return LinuxPrePlaybackOverlayContent.LOADING;
            }
            return null;
        }
        return null;
    }

    private static /* synthetic */ boolean shouldShowDesktopControlsWindow$default$47061bf2(boolean z, boolean z2, boolean z3, boolean z4, int i) {
        if ((i & 8) != 0) {
            z4 = false;
        }
        return shouldShowDesktopControlsWindow(z, z2, z3, z4);
    }

    private static boolean shouldShowDesktopControlsWindow(boolean hasPlaybackStarted, boolean overlayIsNeeded, boolean hasBlockingError, boolean isCasting) {
        if (overlayIsNeeded) {
            return hasPlaybackStarted || hasBlockingError || isCasting;
        }
        return false;
    }

    private static boolean shouldShowDesktopLoadingWindow(boolean showLoading, boolean hasBlockingError) {
        return showLoading && !hasBlockingError;
    }

    /* JADX WARN: Code duplicated, block: B:219:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:220:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:222:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:224:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:225:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:229:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:230:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:232:0x0500  */
    /* JADX WARN: Code duplicated, block: B:234:0x050a  */
    /* JADX WARN: Code duplicated, block: B:235:0x0516  */
    /* JADX WARN: Code duplicated, block: B:237:0x0522  */
    /* JADX WARN: Code duplicated, block: B:238:0x0527  */
    /* JADX WARN: Code duplicated, block: B:242:0x0538  */
    /* JADX WARN: Code duplicated, block: B:248:0x0556  */
    /* JADX WARN: Code duplicated, block: B:252:0x0567  */
    /* JADX WARN: Code duplicated, block: B:254:0x056f  */
    /* JADX WARN: Code duplicated, block: B:257:0x057a  */
    /* JADX WARN: Code duplicated, block: B:260:0x0584  */
    /* JADX WARN: Code duplicated, block: B:263:0x058d  */
    /* JADX WARN: Code duplicated, block: B:267:0x0605  */
    /* JADX WARN: Code duplicated, block: B:270:0x0617  */
    /* JADX WARN: Code duplicated, block: B:273:0x066b A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1369406751, startOffset = 66182, endOffset = 77679)
    @Composable
    private static void PlayerOverlayContent(DesktopCastUi castUi, PlayerUiState uiState, PlaybackState playbackState, String effectiveAnime4KQuality, Function0<Unit> function0, Function0<Unit> function1, Function1<? super Long, Unit> function2, Function0<Unit> function3, Function1<? super Float, Unit> function4, Function1<? super String, Unit> function5, Function0<Unit> function6, Function0<Unit> function7, Function0<Unit> function8, Function1<? super ResolvedServer, Unit> function9, Function1<? super String, Unit> function10, Function1<? super Integer, Unit> function11, boolean showLoading, boolean isTransitioning, boolean controlsVisible, Function0<Unit> function12, boolean isFullscreen, Function0<Unit> function13, Function1<? super Function0<Unit>, Unit> function14, DesktopPlayerDialog dialog, Function1<? super DesktopPlayerDialog, Unit> function15, Function1<? super DesktopPlayerDialog, Unit> function16, SnackbarHostState snackbarHostState, Function0<Unit> function17, Function1<? super Integer, Unit> function18, Function1<? super Long, Unit> function19, boolean bufferingVisible, DesktopSeekFeedback seekFeedback, Composer $composer, int $changed, int $changed1, int $changed2, int $changed3, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean zChangedInstance;
        int i8;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(castUi, "castUi");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(playbackState, "playbackState");
        Intrinsics.checkNotNullParameter(effectiveAnime4KQuality, "effectiveAnime4KQuality");
        Intrinsics.checkNotNullParameter(function0, "onPlay");
        Intrinsics.checkNotNullParameter(function1, "onPause");
        Intrinsics.checkNotNullParameter(function2, "onSeekTo");
        Intrinsics.checkNotNullParameter(function3, "onToggleControlsLock");
        Intrinsics.checkNotNullParameter(function4, "onSpeedChanged");
        Intrinsics.checkNotNullParameter(function5, "onAnime4KSelected");
        Intrinsics.checkNotNullParameter(function6, "onRetry");
        Intrinsics.checkNotNullParameter(function7, "onDismissError");
        Intrinsics.checkNotNullParameter(function8, "onCancelCountdown");
        Intrinsics.checkNotNullParameter(function9, "onServerSelected");
        Intrinsics.checkNotNullParameter(function10, "onLanguageSelected");
        Intrinsics.checkNotNullParameter(function11, "onSpendPoint");
        Intrinsics.checkNotNullParameter(function12, "onToggleControlsVisibility");
        Intrinsics.checkNotNullParameter(function13, "onToggleFullscreen");
        Intrinsics.checkNotNullParameter(function14, "onControlMenuChanged");
        Intrinsics.checkNotNullParameter(function15, "onToggleDialog");
        Intrinsics.checkNotNullParameter(function16, "onDismissDialog");
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        Intrinsics.checkNotNullParameter(function17, "onNavigateBack");
        Intrinsics.checkNotNullParameter(function18, "onRequestEpisodeChange");
        Composer $composer2 = $composer.startRestartGroup(1369406751);
        int $dirty = $changed;
        int $dirty1 = $changed1;
        int $dirty2 = $changed2;
        int $dirty3 = $changed3;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(castUi) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(uiState) : $composer2.changedInstance(uiState) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(playbackState) : $composer2.changedInstance(playbackState) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(effectiveAnime4KQuality) ? 2048 : 1024;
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
            $dirty |= $composer2.changedInstance(function3) ? 8388608 : 4194304;
        }
        if (($changed & 100663296) == 0) {
            $dirty |= $composer2.changedInstance(function4) ? 67108864 : 33554432;
        }
        if (($changed & 805306368) == 0) {
            $dirty |= $composer2.changedInstance(function5) ? 536870912 : 268435456;
        }
        if (($changed1 & 6) == 0) {
            $dirty1 |= $composer2.changedInstance(function6) ? 4 : 2;
        }
        if (($changed1 & 48) == 0) {
            $dirty1 |= $composer2.changedInstance(function7) ? 32 : 16;
        }
        if (($changed1 & 384) == 0) {
            $dirty1 |= $composer2.changedInstance(function8) ? 256 : 128;
        }
        if (($changed1 & 3072) == 0) {
            $dirty1 |= $composer2.changedInstance(function9) ? 2048 : 1024;
        }
        if (($changed1 & 24576) == 0) {
            $dirty1 |= $composer2.changedInstance(function10) ? 16384 : 8192;
        }
        if (($changed1 & 196608) == 0) {
            $dirty1 |= $composer2.changedInstance(function11) ? 131072 : 65536;
        }
        if (($changed1 & 1572864) == 0) {
            $dirty1 |= $composer2.changed(showLoading) ? 1048576 : 524288;
        }
        if (($changed1 & User32.WS_CAPTION) == 0) {
            $dirty1 |= $composer2.changed(isTransitioning) ? 8388608 : 4194304;
        }
        if (($changed1 & 100663296) == 0) {
            $dirty1 |= $composer2.changed(controlsVisible) ? 67108864 : 33554432;
        }
        if (($changed1 & 805306368) == 0) {
            $dirty1 |= $composer2.changedInstance(function12) ? 536870912 : 268435456;
        }
        if (($changed2 & 48) == 0) {
            $dirty2 |= $composer2.changedInstance(function13) ? 32 : 16;
        }
        if (($changed2 & 384) == 0) {
            $dirty2 |= $composer2.changedInstance(function14) ? 256 : 128;
        }
        if (($changed2 & 3072) == 0) {
            $dirty2 |= ($changed2 & 4096) == 0 ? $composer2.changed(dialog) : $composer2.changedInstance(dialog) ? 2048 : 1024;
        }
        if (($changed2 & 24576) == 0) {
            $dirty2 |= $composer2.changedInstance(function15) ? 16384 : 8192;
        }
        if (($changed2 & 196608) == 0) {
            $dirty2 |= $composer2.changedInstance(function16) ? 131072 : 65536;
        }
        if (($changed2 & 1572864) == 0) {
            $dirty2 |= $composer2.changed(snackbarHostState) ? 1048576 : 524288;
        }
        if (($changed2 & User32.WS_CAPTION) == 0) {
            $dirty2 |= $composer2.changedInstance(function17) ? 8388608 : 4194304;
        }
        if (($changed2 & 100663296) == 0) {
            $dirty2 |= $composer2.changedInstance(function18) ? 67108864 : 33554432;
        }
        if ((i & 536870912) == 0) {
            if (($changed2 & 805306368) == 0) {
                i3 = $dirty2;
                i4 = $composer2.changedInstance(function19) ? 536870912 : 268435456;
            }
            if ((i & 1073741824) != 0) {
                if (($changed3 & 6) == 0) {
                    i5 = $dirty3;
                    if ($composer2.changed(bufferingVisible)) {
                        i6 = 4;
                    } else {
                        i6 = 2;
                    }
                }
                if ((i2 & 1) != 0) {
                    if (($changed3 & 48) == 0) {
                        i7 = $dirty3;
                        if (($changed3 & 64) == 0) {
                            zChangedInstance = $composer2.changed(seekFeedback);
                        } else {
                            zChangedInstance = $composer2.changedInstance(seekFeedback);
                        }
                        if (zChangedInstance) {
                            i8 = 32;
                        } else {
                            i8 = 16;
                        }
                    }
                    if (($dirty & 306783379) != 306783378 && ($dirty1 & 306783379) == 306783378 && ($dirty2 & 306783377) == 306783376 && ($dirty3 & 19) == 18) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        if ((i & 536870912) != 0) {
                            function19 = null;
                        }
                        if ((i & 1073741824) != 0) {
                            bufferingVisible = false;
                        }
                        if ((i2 & 1) != 0) {
                            seekFeedback = null;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1369406751, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent (PlayerScreen.desktop.kt:1474)");
                        }
                        Function1<? super Long, Unit> function20 = function19;
                        boolean z2 = bufferingVisible;
                        DesktopSeekFeedback desktopSeekFeedback = seekFeedback;
                        BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(320673909, true, (v31, v32, v33) -> {
                            return PlayerOverlayContent$lambda$0(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, v31, v32, v33);
                        }, $composer2, 54), $composer2, 3078, 6);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Function1<? super Long, Unit> function21 = function19;
                        boolean z3 = bufferingVisible;
                        DesktopSeekFeedback desktopSeekFeedback2 = seekFeedback;
                        scopeUpdateScopeEndRestartGroup.updateScope((v38, v39) -> {
                            return PlayerOverlayContent$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, v38, v39);
                        });
                    }
                }
                i7 = $dirty3;
                i8 = 48;
                $dirty3 = i7 | i8;
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 536870912) != 0) {
                        function19 = null;
                    }
                    if ((i & 1073741824) != 0) {
                        bufferingVisible = false;
                    }
                    if ((i2 & 1) != 0) {
                        seekFeedback = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1369406751, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent (PlayerScreen.desktop.kt:1474)");
                    }
                    Function1<? super Long, Unit> function22 = function19;
                    boolean z4 = bufferingVisible;
                    DesktopSeekFeedback desktopSeekFeedback3 = seekFeedback;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(320673909, true, (v31, v32, v33) -> {
                        return PlayerOverlayContent$lambda$0(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, v31, v32, v33);
                    }, $composer2, 54), $composer2, 3078, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Function1<? super Long, Unit> function23 = function19;
                    boolean z5 = bufferingVisible;
                    DesktopSeekFeedback desktopSeekFeedback4 = seekFeedback;
                    scopeUpdateScopeEndRestartGroup.updateScope((v38, v39) -> {
                        return PlayerOverlayContent$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, v38, v39);
                    });
                }
            }
            i5 = $dirty3;
            i6 = 6;
            $dirty3 = i5 | i6;
            if ((i2 & 1) != 0) {
                if (($changed3 & 48) == 0) {
                    i7 = $dirty3;
                    if (($changed3 & 64) == 0) {
                        zChangedInstance = $composer2.changed(seekFeedback);
                    } else {
                        zChangedInstance = $composer2.changedInstance(seekFeedback);
                    }
                    if (zChangedInstance) {
                        i8 = 32;
                    } else {
                        i8 = 16;
                    }
                }
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 536870912) != 0) {
                        function19 = null;
                    }
                    if ((i & 1073741824) != 0) {
                        bufferingVisible = false;
                    }
                    if ((i2 & 1) != 0) {
                        seekFeedback = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1369406751, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent (PlayerScreen.desktop.kt:1474)");
                    }
                    Function1<? super Long, Unit> function24 = function19;
                    boolean z6 = bufferingVisible;
                    DesktopSeekFeedback desktopSeekFeedback5 = seekFeedback;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(320673909, true, (v31, v32, v33) -> {
                        return PlayerOverlayContent$lambda$0(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, v31, v32, v33);
                    }, $composer2, 54), $composer2, 3078, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Function1<? super Long, Unit> function25 = function19;
                    boolean z7 = bufferingVisible;
                    DesktopSeekFeedback desktopSeekFeedback6 = seekFeedback;
                    scopeUpdateScopeEndRestartGroup.updateScope((v38, v39) -> {
                        return PlayerOverlayContent$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, v38, v39);
                    });
                }
            }
            i7 = $dirty3;
            i8 = 48;
            $dirty3 = i7 | i8;
            if (($dirty & 306783379) != 306783378) {
                z = true;
            } else {
                z = true;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 536870912) != 0) {
                    function19 = null;
                }
                if ((i & 1073741824) != 0) {
                    bufferingVisible = false;
                }
                if ((i2 & 1) != 0) {
                    seekFeedback = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1369406751, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent (PlayerScreen.desktop.kt:1474)");
                }
                Function1<? super Long, Unit> function26 = function19;
                boolean z8 = bufferingVisible;
                DesktopSeekFeedback desktopSeekFeedback7 = seekFeedback;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(320673909, true, (v31, v32, v33) -> {
                    return PlayerOverlayContent$lambda$0(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, v31, v32, v33);
                }, $composer2, 54), $composer2, 3078, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function1<? super Long, Unit> function27 = function19;
                boolean z9 = bufferingVisible;
                DesktopSeekFeedback desktopSeekFeedback8 = seekFeedback;
                scopeUpdateScopeEndRestartGroup.updateScope((v38, v39) -> {
                    return PlayerOverlayContent$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, v38, v39);
                });
            }
        }
        i3 = $dirty2;
        i4 = 805306368;
        $dirty2 = i3 | i4;
        if ((i & 1073741824) != 0) {
            if (($changed3 & 6) == 0) {
                i5 = $dirty3;
                if ($composer2.changed(bufferingVisible)) {
                    i6 = 4;
                } else {
                    i6 = 2;
                }
            }
            if ((i2 & 1) != 0) {
                if (($changed3 & 48) == 0) {
                    i7 = $dirty3;
                    if (($changed3 & 64) == 0) {
                        zChangedInstance = $composer2.changed(seekFeedback);
                    } else {
                        zChangedInstance = $composer2.changedInstance(seekFeedback);
                    }
                    if (zChangedInstance) {
                        i8 = 32;
                    } else {
                        i8 = 16;
                    }
                }
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 536870912) != 0) {
                        function19 = null;
                    }
                    if ((i & 1073741824) != 0) {
                        bufferingVisible = false;
                    }
                    if ((i2 & 1) != 0) {
                        seekFeedback = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1369406751, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent (PlayerScreen.desktop.kt:1474)");
                    }
                    Function1<? super Long, Unit> function28 = function19;
                    boolean z10 = bufferingVisible;
                    DesktopSeekFeedback desktopSeekFeedback9 = seekFeedback;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(320673909, true, (v31, v32, v33) -> {
                        return PlayerOverlayContent$lambda$0(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, v31, v32, v33);
                    }, $composer2, 54), $composer2, 3078, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Function1<? super Long, Unit> function29 = function19;
                    boolean z11 = bufferingVisible;
                    DesktopSeekFeedback desktopSeekFeedback10 = seekFeedback;
                    scopeUpdateScopeEndRestartGroup.updateScope((v38, v39) -> {
                        return PlayerOverlayContent$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, v38, v39);
                    });
                }
            }
            i7 = $dirty3;
            i8 = 48;
            $dirty3 = i7 | i8;
            if (($dirty & 306783379) != 306783378) {
                z = true;
            } else {
                z = true;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 536870912) != 0) {
                    function19 = null;
                }
                if ((i & 1073741824) != 0) {
                    bufferingVisible = false;
                }
                if ((i2 & 1) != 0) {
                    seekFeedback = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1369406751, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent (PlayerScreen.desktop.kt:1474)");
                }
                Function1<? super Long, Unit> function210 = function19;
                boolean z12 = bufferingVisible;
                DesktopSeekFeedback desktopSeekFeedback11 = seekFeedback;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(320673909, true, (v31, v32, v33) -> {
                    return PlayerOverlayContent$lambda$0(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, v31, v32, v33);
                }, $composer2, 54), $composer2, 3078, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function1<? super Long, Unit> function211 = function19;
                boolean z13 = bufferingVisible;
                DesktopSeekFeedback desktopSeekFeedback12 = seekFeedback;
                scopeUpdateScopeEndRestartGroup.updateScope((v38, v39) -> {
                    return PlayerOverlayContent$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, v38, v39);
                });
            }
        }
        i5 = $dirty3;
        i6 = 6;
        $dirty3 = i5 | i6;
        if ((i2 & 1) != 0) {
            if (($changed3 & 48) == 0) {
                i7 = $dirty3;
                if (($changed3 & 64) == 0) {
                    zChangedInstance = $composer2.changed(seekFeedback);
                } else {
                    zChangedInstance = $composer2.changedInstance(seekFeedback);
                }
                if (zChangedInstance) {
                    i8 = 32;
                } else {
                    i8 = 16;
                }
            }
            if (($dirty & 306783379) != 306783378) {
                z = true;
            } else {
                z = true;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 536870912) != 0) {
                    function19 = null;
                }
                if ((i & 1073741824) != 0) {
                    bufferingVisible = false;
                }
                if ((i2 & 1) != 0) {
                    seekFeedback = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1369406751, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent (PlayerScreen.desktop.kt:1474)");
                }
                Function1<? super Long, Unit> function212 = function19;
                boolean z14 = bufferingVisible;
                DesktopSeekFeedback desktopSeekFeedback13 = seekFeedback;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(320673909, true, (v31, v32, v33) -> {
                    return PlayerOverlayContent$lambda$0(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, v31, v32, v33);
                }, $composer2, 54), $composer2, 3078, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function1<? super Long, Unit> function213 = function19;
                boolean z15 = bufferingVisible;
                DesktopSeekFeedback desktopSeekFeedback14 = seekFeedback;
                scopeUpdateScopeEndRestartGroup.updateScope((v38, v39) -> {
                    return PlayerOverlayContent$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, v38, v39);
                });
            }
        }
        i7 = $dirty3;
        i8 = 48;
        $dirty3 = i7 | i8;
        if (($dirty & 306783379) != 306783378) {
            z = true;
        } else {
            z = true;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 536870912) != 0) {
                function19 = null;
            }
            if ((i & 1073741824) != 0) {
                bufferingVisible = false;
            }
            if ((i2 & 1) != 0) {
                seekFeedback = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1369406751, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent (PlayerScreen.desktop.kt:1474)");
            }
            Function1<? super Long, Unit> function214 = function19;
            boolean z16 = bufferingVisible;
            DesktopSeekFeedback desktopSeekFeedback15 = seekFeedback;
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(320673909, true, (v31, v32, v33) -> {
                return PlayerOverlayContent$lambda$0(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, v31, v32, v33);
            }, $composer2, 54), $composer2, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function1<? super Long, Unit> function215 = function19;
            boolean z17 = bufferingVisible;
            DesktopSeekFeedback desktopSeekFeedback16 = seekFeedback;
            scopeUpdateScopeEndRestartGroup.updateScope((v38, v39) -> {
                return PlayerOverlayContent$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, v38, v39);
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:92:0x050f  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 320673909, startOffset = 67415, endOffset = 77679)
    @Composable
    private static final Unit PlayerOverlayContent$lambda$0(boolean $showLoading, boolean $isTransitioning, DesktopCastUi $castUi, PlayerUiState $uiState, Function1 $onRequestEpisodeChange, Function0 $onNavigateBack, Function1 $onToggleDialog, PlaybackState $playbackState, boolean $controlsVisible, Function0 $onToggleControlsVisibility, Function0 $onPlay, Function0 $onPause, Function1 $onSeekTo, Function0 $onToggleFullscreen, Function0 $onToggleControlsLock, Function1 $onSpeedChanged, Function1 $onAnime4KSelected, Function1 $onControlMenuChanged, Function1 $onSeekBy, boolean $bufferingVisible, DesktopSeekFeedback $seekFeedback, DesktopPlayerDialog $dialog, Function1 $onDismissDialog, Function1 $onServerSelected, Function1 $onLanguageSelected, Function0 $onCancelCountdown, String $effectiveAnime4KQuality, Function0 $onRetry, Function0 $onDismissError, SnackbarHostState $snackbarHostState, Function1 $onSpendPoint, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Object obj2;
        Function2 function2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        String str;
        Function0 function0;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        String label;
        Object obj13;
        Object obj14;
        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(320673909, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent.<anonymous> (PlayerScreen.desktop.kt:1475)");
            }
            float arg0$iv = $this$BoxWithConstraints.getMaxWidth-D9Ej5fM();
            float other$iv = Dp.constructor-impl(920.0f);
            float f = arg0$iv / other$iv;
            float arg0$iv2 = $this$BoxWithConstraints.getMaxHeight-D9Ej5fM();
            float other$iv2 = Dp.constructor-impl(520.0f);
            float controlScale = RangesKt.coerceIn(Math.min(f, arg0$iv2 / other$iv2), 0.85f, 1.25f);
            float arg0$iv3 = $this$BoxWithConstraints.getMaxHeight-D9Ej5fM();
            float other$iv3 = Dp.constructor-impl(480.0f);
            float headerInset = RangesKt.coerceIn(Dp.box-impl(Dp.constructor-impl((Dp.constructor-impl((arg0$iv3 - other$iv3) + 0.0f) * 0.06f) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)), Dp.box-impl(Dp.constructor-impl(28.0f))).unbox-impl();
            float arg0$iv4 = $this$BoxWithConstraints.getMaxHeight-D9Ej5fM();
            float other$iv4 = Dp.constructor-impl(360.0f);
            float footerLift = RangesKt.coerceIn(Dp.box-impl(Dp.constructor-impl((Dp.constructor-impl((arg0$iv4 - other$iv4) + 0.0f) * 0.065f) + 0.0f)), Dp.box-impl(Dp.constructor-impl(8.0f)), Dp.box-impl(Dp.constructor-impl(36.0f))).unbox-impl();
            if (!$showLoading || $isTransitioning || $castUi.isCasting()) {
                $composer.startReplaceGroup(1189608077);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1189530236);
                PlayerLoadingOverlayKt.PlayerLoadingOverlay($uiState.getSelectedLanguage(), null, $composer, 0, 2);
                $composer.endReplaceGroup();
            }
            boolean z = $uiState.getNetworkBanner() != null;
            EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
            FiniteAnimationSpec finiteAnimationSpec = null;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v0) -> {
                    return PlayerOverlayContent$lambda$0$0$0(v0);
                };
                enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                finiteAnimationSpec = null;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            EnterTransition enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically$default(finiteAnimationSpec, (Function1) obj, 1, (Object) null));
            ExitTransition exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
            FiniteAnimationSpec finiteAnimationSpec2 = null;
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v0) -> {
                    return PlayerOverlayContent$lambda$0$1$0(v0);
                };
                exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                finiteAnimationSpec2 = null;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            AnimatedVisibilityKt.AnimatedVisibility(z, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(80.0f), 7, (Object) null), enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically$default(finiteAnimationSpec2, (Function1) obj2, 1, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1602297523, true, (v1, v2, v3) -> {
                return PlayerOverlayContent$lambda$0$2(r7, v1, v2, v3);
            }, $composer, 54), $composer, 200112, 16);
            Integer targetEpisode = $uiState.getNextEpisodeNumber();
            Integer seconds = $uiState.getCountdownSeconds();
            if (seconds == null || targetEpisode == null) {
                $composer.startReplaceGroup(1191162664);
                $composer.endReplaceGroup();
                function2 = null;
            } else {
                $composer.startReplaceGroup(1190655908);
                Function2 function3 = (Function2) ComposableLambdaKt.rememberComposableLambda(-1919490103, true, (v6, v7) -> {
                    return PlayerOverlayContent$lambda$0$3(r2, r3, r4, r5, r6, r7, v6, v7);
                }, $composer, 54);
                $composer.endReplaceGroup();
                function2 = function3;
            }
            Function2 countdown = function2;
            if (!$castUi.isCasting() || $castUi.getState() == null) {
                $composer.startReplaceGroup(1191939277);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1191319246);
                String deviceName = $castUi.getDeviceName();
                String animeName = $uiState.getAnimeName();
                int episodeNumber = $uiState.getEpisodeNumber();
                CastPlaybackState state = $castUi.getState();
                boolean hasPreviousEpisode = $uiState.getHasPreviousEpisode();
                boolean hasNextEpisode = $uiState.getHasNextEpisode();
                Function0<Unit> onPlay = $castUi.getOnPlay();
                Function0<Unit> onPause = $castUi.getOnPause();
                Function0<Unit> onStop = $castUi.getOnStop();
                Function1<Long, Unit> onSeekTo = $castUi.getOnSeekTo();
                Function1<Float, Unit> onVolume = $castUi.getOnVolume();
                Function1<Float, Unit> onVolume2 = $castUi.getOnVolume();
                String str2 = deviceName;
                String str3 = animeName;
                int i = episodeNumber;
                CastPlaybackState castPlaybackState = state;
                boolean z2 = hasPreviousEpisode;
                boolean z3 = hasNextEpisode;
                Function0<Unit> function1 = onPlay;
                Function0<Unit> function4 = onPause;
                Function0<Unit> function5 = onStop;
                Function1<Long, Unit> function6 = onSeekTo;
                Function1<Float, Unit> function7 = onVolume;
                boolean invalid$iv = $composer.changedInstance($uiState) | $composer.changed($onRequestEpisodeChange);
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = () -> {
                        return PlayerOverlayContent$lambda$0$4$0(r0, r1);
                    };
                    str2 = str2;
                    str3 = str3;
                    i = i;
                    castPlaybackState = castPlaybackState;
                    z2 = z2;
                    z3 = z3;
                    function1 = function1;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    $composer.updateRememberedValue(value$iv3);
                    obj13 = value$iv3;
                } else {
                    obj13 = it$iv3;
                }
                Function0 function8 = (Function0) obj13;
                boolean invalid$iv2 = $composer.changedInstance($uiState) | $composer.changed($onRequestEpisodeChange);
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                    String str4 = str2;
                    Object value$iv4 = () -> {
                        return PlayerOverlayContent$lambda$0$5$0(r0, r1);
                    };
                    str2 = str4;
                    str3 = str3;
                    i = i;
                    castPlaybackState = castPlaybackState;
                    z2 = z2;
                    z3 = z3;
                    function1 = function1;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    $composer.updateRememberedValue(value$iv4);
                    obj14 = value$iv4;
                } else {
                    obj14 = it$iv4;
                }
                int i2 = CastPlaybackState.$stable;
                CastOverlayKt.CastOverlay(str2, str3, i, castPlaybackState, z2, z3, function1, function4, function5, function6, function7, function8, (Function0) obj14, $onNavigateBack, onVolume2, $composer, 0, 0, 0);
                $composer.endReplaceGroup();
            }
            boolean z4 = ($showLoading || $uiState.getStreamUrl() == null || $isTransitioning || $castUi.isCasting()) ? false : true;
            boolean showLocalControls = z4;
            if (z4) {
                $composer.startReplaceGroup(1192158757);
                String animeName2 = $uiState.getAnimeName();
                int episodeNumber2 = $uiState.getEpisodeNumber();
                boolean zIsControlsLocked = $uiState.isControlsLocked();
                ResolvedServer currentServer = $uiState.getCurrentServer();
                List<ResolvedServer> listEmptyList = $uiState.isOfflineMode() ? CollectionsKt.emptyList() : $uiState.getAvailableServers();
                String selectedLanguage = $uiState.getSelectedLanguage();
                List<String> availableLanguages = $uiState.getAvailableLanguages();
                boolean hasNextEpisode2 = $uiState.getHasNextEpisode();
                boolean hasPreviousEpisode2 = $uiState.getHasPreviousEpisode();
                VideoScaleMode videoScaleMode = $uiState.getVideoScaleMode();
                float playbackSpeed = $uiState.getPlaybackSpeed();
                if (Intrinsics.areEqual($effectiveAnime4KQuality, "OFF")) {
                    str = "4K";
                } else {
                    Iterator it = Anime4KShaderManager.Quality.getEntries().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj12 = null;
                            break;
                        }
                        Object element$iv = it.next();
                        if (Intrinsics.areEqual(((Anime4KShaderManager.Quality) element$iv).name(), $effectiveAnime4KQuality)) {
                            obj12 = element$iv;
                            break;
                        }
                    }
                    Anime4KShaderManager.Quality quality = (Anime4KShaderManager.Quality) obj12;
                    if (quality != null) {
                        label = quality.getLabel();
                        if (label == null) {
                            label = $effectiveAnime4KQuality;
                        }
                    } else {
                        label = $effectiveAnime4KQuality;
                    }
                    str = "4K: " + label;
                }
                String str5 = str;
                Iterable $this$map$iv = Anime4KShaderManager.Quality.getEntries();
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    Anime4KShaderManager.Quality q = (Anime4KShaderManager.Quality) item$iv$iv;
                    destination$iv$iv.add(TuplesKt.to(q.name(), q.getLabel()));
                }
                ArrayList arrayList = (List) destination$iv$iv;
                if ($castUi.getAvailable()) {
                    $composer.startReplaceGroup(1194078401);
                    boolean invalid$iv3 = $composer.changed($onToggleDialog);
                    Object it$iv5 = $composer.rememberedValue();
                    if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv5 = () -> {
                            return PlayerOverlayContent$lambda$0$8$0(r0);
                        };
                        $composer.updateRememberedValue(value$iv5);
                        obj11 = value$iv5;
                    } else {
                        obj11 = it$iv5;
                    }
                    $composer.endReplaceGroup();
                    function0 = (Function0) obj11;
                } else {
                    $composer.startReplaceGroup(1194127752);
                    $composer.endReplaceGroup();
                    function0 = null;
                }
                Function0 function9 = function0;
                PlaybackState playbackState = $playbackState;
                String str6 = animeName2;
                int i3 = episodeNumber2;
                boolean z5 = $controlsVisible;
                boolean z6 = zIsControlsLocked;
                ResolvedServer resolvedServer = currentServer;
                List<ResolvedServer> list = listEmptyList;
                String str7 = selectedLanguage;
                List<String> list2 = availableLanguages;
                boolean z7 = hasNextEpisode2;
                boolean z8 = hasPreviousEpisode2;
                VideoScaleMode videoScaleMode2 = videoScaleMode;
                Function0 function10 = $onToggleControlsVisibility;
                Function0 function11 = $onPlay;
                Function0 function12 = $onPause;
                Function1 function13 = $onSeekTo;
                Function0 function14 = $onNavigateBack;
                boolean invalid$iv4 = $composer.changedInstance($uiState) | $composer.changed($onRequestEpisodeChange);
                Object it$iv6 = $composer.rememberedValue();
                if (invalid$iv4 || it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = () -> {
                        return PlayerOverlayContent$lambda$0$9$0(r0, r1);
                    };
                    playbackState = playbackState;
                    str6 = str6;
                    i3 = i3;
                    z5 = z5;
                    z6 = z6;
                    resolvedServer = resolvedServer;
                    list = list;
                    str7 = str7;
                    list2 = list2;
                    z7 = z7;
                    z8 = z8;
                    videoScaleMode2 = videoScaleMode2;
                    function10 = function10;
                    function11 = function11;
                    function12 = function12;
                    function13 = function13;
                    function14 = function14;
                    $composer.updateRememberedValue(value$iv6);
                    obj7 = value$iv6;
                } else {
                    obj7 = it$iv6;
                }
                Function0 function15 = (Function0) obj7;
                boolean invalid$iv5 = $composer.changedInstance($uiState) | $composer.changed($onRequestEpisodeChange);
                Object it$iv7 = $composer.rememberedValue();
                if (invalid$iv5 || it$iv7 == Composer.Companion.getEmpty()) {
                    PlaybackState playbackState2 = playbackState;
                    Object value$iv7 = () -> {
                        return PlayerOverlayContent$lambda$0$10$0(r0, r1);
                    };
                    playbackState = playbackState2;
                    str6 = str6;
                    i3 = i3;
                    z5 = z5;
                    z6 = z6;
                    resolvedServer = resolvedServer;
                    list = list;
                    str7 = str7;
                    list2 = list2;
                    z7 = z7;
                    z8 = z8;
                    videoScaleMode2 = videoScaleMode2;
                    function10 = function10;
                    function11 = function11;
                    function12 = function12;
                    function13 = function13;
                    function14 = function14;
                    function15 = function15;
                    $composer.updateRememberedValue(value$iv7);
                    obj8 = value$iv7;
                } else {
                    obj8 = it$iv7;
                }
                Function0 function16 = (Function0) obj8;
                boolean invalid$iv6 = $composer.changed($onToggleDialog);
                Object it$iv8 = $composer.rememberedValue();
                if (invalid$iv6 || it$iv8 == Composer.Companion.getEmpty()) {
                    PlaybackState playbackState3 = playbackState;
                    Object value$iv8 = () -> {
                        return PlayerOverlayContent$lambda$0$11$0(r0);
                    };
                    playbackState = playbackState3;
                    str6 = str6;
                    i3 = i3;
                    z5 = z5;
                    z6 = z6;
                    resolvedServer = resolvedServer;
                    list = list;
                    str7 = str7;
                    list2 = list2;
                    z7 = z7;
                    z8 = z8;
                    videoScaleMode2 = videoScaleMode2;
                    function10 = function10;
                    function11 = function11;
                    function12 = function12;
                    function13 = function13;
                    function14 = function14;
                    function15 = function15;
                    function16 = function16;
                    $composer.updateRememberedValue(value$iv8);
                    obj9 = value$iv8;
                } else {
                    obj9 = it$iv8;
                }
                Function0 function17 = (Function0) obj9;
                boolean invalid$iv7 = $composer.changed($onToggleDialog);
                Object it$iv9 = $composer.rememberedValue();
                if (invalid$iv7 || it$iv9 == Composer.Companion.getEmpty()) {
                    PlaybackState playbackState4 = playbackState;
                    Object value$iv9 = () -> {
                        return PlayerOverlayContent$lambda$0$12$0(r0);
                    };
                    playbackState = playbackState4;
                    str6 = str6;
                    i3 = i3;
                    z5 = z5;
                    z6 = z6;
                    resolvedServer = resolvedServer;
                    list = list;
                    str7 = str7;
                    list2 = list2;
                    z7 = z7;
                    z8 = z8;
                    videoScaleMode2 = videoScaleMode2;
                    function10 = function10;
                    function11 = function11;
                    function12 = function12;
                    function13 = function13;
                    function14 = function14;
                    function15 = function15;
                    function16 = function16;
                    function17 = function17;
                    $composer.updateRememberedValue(value$iv9);
                    obj10 = value$iv9;
                } else {
                    obj10 = it$iv9;
                }
                CommonPlayerControlsKt.m1474CommonPlayerControlsEMQ2aAM(playbackState, str6, i3, z5, z6, resolvedServer, list, str7, list2, z7, z8, videoScaleMode2, function10, function11, function12, function13, function14, function15, function16, function17, (Function0) obj10, $onToggleFullscreen, $onToggleControlsLock, $onSpeedChanged, playbackSpeed, false, null, null, str5, arrayList, $onAnime4KSelected, function9, $onControlMenuChanged, null, null, true, $onSeekBy, null, null, countdown, controlScale, headerInset, footerLift, $composer, PlaybackState.$stable | (ResolvedServer.$stable << 15), 0, 0, 196608, 0, 234881024, 204);
                boolean z9 = $controlsVisible && !$uiState.isControlsLocked();
                AnimeLanguage.Companion companion = AnimeLanguage.INSTANCE;
                AnimeLanguage animeLanguageFromCode = AnimeLanguage.Companion.fromCode($uiState.getSelectedLanguage());
                if (animeLanguageFromCode == null) {
                    animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                }
                long jM548getPrimaryColor0d7_KjU = animeLanguageFromCode.m548getPrimaryColor0d7_KjU();
                int i4 = DesktopSeekFeedback.$stable;
                DesktopPlaybackFeedbackKt.m1494DesktopPlaybackFeedbackBx497Mc($bufferingVisible, z9, $seekFeedback, jM548getPrimaryColor0d7_KjU, $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1194688109);
                $composer.endReplaceGroup();
            }
            if ($showLoading || $uiState.getStreamUrl() == null || $isTransitioning) {
                $composer.startReplaceGroup(1195444013);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1194936605);
                Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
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
                BoxScope $this$PlayerOverlayContent_u24lambda_u240_u2413 = BoxScopeInstance.INSTANCE;
                AnimatedVisibilityKt.AnimatedVisibility((!$controlsVisible || $uiState.isControlsLocked() || Intrinsics.areEqual($dialog, DesktopPlayerDialog.Help.INSTANCE)) ? false : true, PaddingKt.padding-qDBjuR0$default($this$PlayerOverlayContent_u24lambda_u240_u2413.align(Modifier.Companion, Alignment.Companion.getCenterEnd()), 0.0f, 0.0f, Dp.constructor-impl(16.0f), 0.0f, 11, (Object) null), EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(-1340616025, true, (v1, v2, v3) -> {
                    return PlayerOverlayContent$lambda$0$13$0(r7, v1, v2, v3);
                }, $composer, 54), $composer, 200064, 16);
                $composer.endNode();
                $composer.endReplaceGroup();
            }
            PlayerError error = $uiState.getError();
            if (error == null) {
                $composer.startReplaceGroup(1195494139);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1195494140);
                if (error.getShouldShowDialog()) {
                    $composer.startReplaceGroup(569506035);
                    PlayerErrorOverlayKt.PlayerErrorOverlay(error, $onRetry, $onDismissError, $onNavigateBack, null, $composer, PlayerError.$stable, 16);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(569713611);
                    $composer.endReplaceGroup();
                }
                Unit unit = Unit.INSTANCE;
                $composer.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            if (showLocalControls || countdown == null) {
                $composer.startReplaceGroup(1195992589);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1195812882);
                Modifier modifier$iv2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getBottomEnd();
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(factory$iv$iv$iv2);
                } else {
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                Modifier modifier = Modifier.Companion;
                float f2 = Dp.constructor-impl(16.0f);
                float arg0$iv5 = Dp.constructor-impl(16.0f);
                Modifier modifier$iv3 = PaddingKt.padding-qDBjuR0$default(modifier, 0.0f, 0.0f, f2, Dp.constructor-impl(arg0$iv5 + footerLift + 0.0f), 3, (Object) null);
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(factory$iv$iv$iv3);
                } else {
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                countdown.invoke($composer, 0);
                $composer.endNode();
                $composer.endNode();
                $composer.endReplaceGroup();
            }
            if ($dialog == null || ($dialog instanceof DesktopPlayerDialog.Points)) {
                $composer.startReplaceGroup(1196559021);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1196074677);
                DesktopPlayerDialog desktopPlayerDialog = $dialog;
                PlayerUiState playerUiState = $uiState;
                DesktopCastUi desktopCastUi = $castUi;
                boolean invalid$iv8 = $composer.changed($onDismissDialog) | $composer.changedInstance($dialog) | $composer.changed($onServerSelected);
                Object it$iv10 = $composer.rememberedValue();
                if (invalid$iv8 || it$iv10 == Composer.Companion.getEmpty()) {
                    Object value$iv10 = (v3) -> {
                        return PlayerOverlayContent$lambda$0$16$0(r0, r1, r2, v3);
                    };
                    desktopPlayerDialog = desktopPlayerDialog;
                    playerUiState = playerUiState;
                    desktopCastUi = desktopCastUi;
                    $composer.updateRememberedValue(value$iv10);
                    obj4 = value$iv10;
                } else {
                    obj4 = it$iv10;
                }
                Function1 function18 = (Function1) obj4;
                boolean invalid$iv9 = $composer.changed($onDismissDialog) | $composer.changedInstance($dialog) | $composer.changedInstance($uiState) | $composer.changed($onLanguageSelected);
                Object it$iv11 = $composer.rememberedValue();
                if (invalid$iv9 || it$iv11 == Composer.Companion.getEmpty()) {
                    DesktopPlayerDialog desktopPlayerDialog2 = desktopPlayerDialog;
                    Object value$iv11 = (v4) -> {
                        return PlayerOverlayContent$lambda$0$17$0(r0, r1, r2, r3, v4);
                    };
                    desktopPlayerDialog = desktopPlayerDialog2;
                    playerUiState = playerUiState;
                    desktopCastUi = desktopCastUi;
                    function18 = function18;
                    $composer.updateRememberedValue(value$iv11);
                    obj5 = value$iv11;
                } else {
                    obj5 = it$iv11;
                }
                Function1 function19 = (Function1) obj5;
                boolean invalid$iv10 = $composer.changed($onDismissDialog) | $composer.changedInstance($dialog);
                Object it$iv12 = $composer.rememberedValue();
                if (invalid$iv10 || it$iv12 == Composer.Companion.getEmpty()) {
                    DesktopPlayerDialog desktopPlayerDialog3 = desktopPlayerDialog;
                    Object value$iv12 = () -> {
                        return PlayerOverlayContent$lambda$0$18$0(r0, r1);
                    };
                    desktopPlayerDialog = desktopPlayerDialog3;
                    playerUiState = playerUiState;
                    desktopCastUi = desktopCastUi;
                    function18 = function18;
                    function19 = function19;
                    $composer.updateRememberedValue(value$iv12);
                    obj6 = value$iv12;
                } else {
                    obj6 = it$iv12;
                }
                DesktopPlayerPanelsKt.DesktopPlayerPanel(desktopPlayerDialog, playerUiState, desktopCastUi, function18, function19, (Function0) obj6, $composer, PlayerUiState.$stable << 3);
                $composer.endReplaceGroup();
            }
            Modifier modifier$iv4 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv4);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            BoxScope $this$PlayerOverlayContent_u24lambda_u240_u2419 = BoxScopeInstance.INSTANCE;
            Modifier modifier2 = PaddingKt.padding-qDBjuR0$default($this$PlayerOverlayContent_u24lambda_u240_u2419.align(Modifier.Companion, Alignment.Companion.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(16.0f), 7, (Object) null);
            ComposableSingletons$PlayerScreen_desktopKt composableSingletons$PlayerScreen_desktopKt = ComposableSingletons$PlayerScreen_desktopKt.INSTANCE;
            SnackbarHostKt.SnackbarHost($snackbarHostState, modifier2, ComposableSingletons$PlayerScreen_desktopKt.f75lambda$760639544, $composer, 384, 0);
            $composer.endNode();
            if ($dialog instanceof DesktopPlayerDialog.Points) {
                $composer.startReplaceGroup(1197276237);
                boolean invalid$iv11 = $composer.changed($onDismissDialog) | $composer.changedInstance($dialog);
                Object it$iv13 = $composer.rememberedValue();
                if (invalid$iv11 || it$iv13 == Composer.Companion.getEmpty()) {
                    Object value$iv13 = () -> {
                        return PlayerOverlayContent$lambda$0$20$0(r0, r1);
                    };
                    $composer.updateRememberedValue(value$iv13);
                    obj3 = value$iv13;
                } else {
                    obj3 = it$iv13;
                }
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1206711996, true, (v3, v4) -> {
                    return PlayerOverlayContent$lambda$0$21(r3, r4, r5, v3, v4);
                }, $composer, 54);
                Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(161267202, true, (v2, v3) -> {
                    return PlayerOverlayContent$lambda$0$22(r5, r6, v2, v3);
                }, $composer, 54);
                ComposableSingletons$PlayerScreen_desktopKt composableSingletons$PlayerScreen_desktopKt2 = ComposableSingletons$PlayerScreen_desktopKt.INSTANCE;
                AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj3, function2RememberComposableLambda, (Modifier) null, function2RememberComposableLambda2, (Function2) null, ComposableSingletons$PlayerScreen_desktopKt.lambda$1529246400, ComposableLambdaKt.rememberComposableLambda(-2081731297, true, (v1, v2) -> {
                    return PlayerOverlayContent$lambda$0$23(r8, v1, v2);
                }, $composer, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer, 1772592, 0, 16276);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1199336621);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final int PlayerOverlayContent$lambda$0$0$0(int it) {
        return it;
    }

    private static final int PlayerOverlayContent$lambda$0$1$0(int it) {
        return it;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1602297523, startOffset = 68146, endOffset = 68722)
    @Composable
    private static final Unit PlayerOverlayContent$lambda$0$2(PlayerUiState $uiState, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1602297523, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1492)");
            }
            String message = $uiState.getNetworkBanner();
            if (message != null) {
                $composer.startReplaceGroup(221069436);
                Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getBottomCenter();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(369781518, true, (v1, v2) -> {
                    return PlayerOverlayContent$lambda$0$2$0$0$0(r9, v1, v2);
                }, $composer, 54), $composer, 12583296, 121);
                $composer.endNode();
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(221069435);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 369781518, startOffset = 68449, endOffset = 68692)
    @Composable
    private static final Unit PlayerOverlayContent$lambda$0$2$0$0$0(String $message, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(369781518, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1498)");
            }
            TextKt.Text-Nvy7gAk($message, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16.0f), Dp.constructor-impl(10.0f)), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 432, 0, 262136);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1919490103, startOffset = 68920, endOffset = 69425)
    @Composable
    private static final Unit PlayerOverlayContent$lambda$0$3(Integer $targetEpisode, Integer $seconds, PlayerUiState $uiState, Function0 $onCancelCountdown, Function1 $onRequestEpisodeChange, float $controlScale, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1919490103, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1512)");
            }
            int iIntValue = $targetEpisode.intValue();
            int iIntValue2 = $seconds.intValue();
            String selectedLanguage = $uiState.getSelectedLanguage();
            boolean invalid$iv = $composer.changed($onCancelCountdown) | $composer.changed($onRequestEpisodeChange) | $composer.changed($targetEpisode);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return PlayerOverlayContent$lambda$0$3$0$0(r0, r1, r2);
                };
                iIntValue = iIntValue;
                iIntValue2 = iIntValue2;
                selectedLanguage = selectedLanguage;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            float arg0$iv = Dp.constructor-impl(13.0f);
            CountdownOverlayKt.m1490CountdownOverlayegy_3UM(iIntValue, iIntValue2, selectedLanguage, (Function0) obj, $onCancelCountdown, null, $controlScale, Dp.constructor-impl((arg0$iv * $controlScale) + 0.0f), $composer, 0, 32);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$3$0$0(Function0 $onCancelCountdown, Function1 $onRequestEpisodeChange, Integer $targetEpisode) {
        $onCancelCountdown.invoke();
        $onRequestEpisodeChange.invoke($targetEpisode);
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$4$0(PlayerUiState $uiState, Function1 $onRequestEpisodeChange) {
        Integer previousEpisodeNumber = $uiState.getPreviousEpisodeNumber();
        if (previousEpisodeNumber != null) {
            $onRequestEpisodeChange.invoke(previousEpisodeNumber);
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$5$0(PlayerUiState $uiState, Function1 $onRequestEpisodeChange) {
        Integer nextEpisodeNumber = $uiState.getNextEpisodeNumber();
        if (nextEpisodeNumber != null) {
            $onRequestEpisodeChange.invoke(nextEpisodeNumber);
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$9$0(PlayerUiState $uiState, Function1 $onRequestEpisodeChange) {
        Integer nextEpisodeNumber = $uiState.getNextEpisodeNumber();
        if (nextEpisodeNumber != null) {
            $onRequestEpisodeChange.invoke(nextEpisodeNumber);
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$10$0(PlayerUiState $uiState, Function1 $onRequestEpisodeChange) {
        Integer previousEpisodeNumber = $uiState.getPreviousEpisodeNumber();
        if (previousEpisodeNumber != null) {
            $onRequestEpisodeChange.invoke(previousEpisodeNumber);
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$11$0(Function1 $onToggleDialog) {
        $onToggleDialog.invoke(DesktopPlayerDialog.Server.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$12$0(Function1 $onToggleDialog) {
        $onToggleDialog.invoke(DesktopPlayerDialog.Language.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$8$0(Function1 $onToggleDialog) {
        $onToggleDialog.invoke(DesktopPlayerDialog.Cast.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$13$0$0$0(Function1 $onToggleDialog) {
        $onToggleDialog.invoke(DesktopPlayerDialog.Help.INSTANCE);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1340616025, startOffset = 73627, endOffset = 73737)
    @Composable
    private static final Unit PlayerOverlayContent$lambda$0$13$0(Function1 $onToggleDialog, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1340616025, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent.<anonymous>.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1606)");
            }
            boolean invalid$iv = $composer.changed($onToggleDialog);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return PlayerOverlayContent$lambda$0$13$0$0$0(r0);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            KeyboardTutorialButton((Function0) obj, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$16$0(Function1 $onDismissDialog, DesktopPlayerDialog $dialog, Function1 $onServerSelected, ResolvedServer server) {
        Intrinsics.checkNotNullParameter(server, "server");
        $onDismissDialog.invoke($dialog);
        $onServerSelected.invoke(server);
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$17$0(Function1 $onDismissDialog, DesktopPlayerDialog $dialog, PlayerUiState $uiState, Function1 $onLanguageSelected, String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        $onDismissDialog.invoke($dialog);
        if (!Intrinsics.areEqual(language, $uiState.getSelectedLanguage())) {
            $onLanguageSelected.invoke(language);
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$18$0(Function1 $onDismissDialog, DesktopPlayerDialog $dialog) {
        $onDismissDialog.invoke($dialog);
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$20$0(Function1 $onDismissDialog, DesktopPlayerDialog $dialog) {
        $onDismissDialog.invoke($dialog);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1206711996, startOffset = 76667, endOffset = 77492)
    @Composable
    private static final Unit PlayerOverlayContent$lambda$0$21(DesktopPlayerDialog $dialog, Function1 $onSpendPoint, PlayerUiState $uiState, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1206711996, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1690)");
            }
            if (((DesktopPlayerDialog.Points) $dialog).getPointsAvailable() <= 0) {
                $composer.startReplaceGroup(-280000802);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-280732123);
                boolean invalid$iv = $composer.changed($onSpendPoint) | $composer.changedInstance($dialog);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return PlayerOverlayContent$lambda$0$21$0$0(r0, r1);
                    };
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                ButtonKt.TextButton((Function0) obj, (Modifier) null, !$uiState.isSpendingPoint(), (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(445672172, true, (v1, v2, v3) -> {
                    return PlayerOverlayContent$lambda$0$21$1(r11, v1, v2, v3);
                }, $composer, 54), $composer, 805306368, 506);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$21$0$0(Function1 $onSpendPoint, DesktopPlayerDialog $dialog) {
        $onSpendPoint.invoke(Integer.valueOf(((DesktopPlayerDialog.Points) $dialog).getTargetEpisode()));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 445672172, startOffset = 76959, endOffset = 77460)
    @Composable
    private static final Unit PlayerOverlayContent$lambda$0$21$1(PlayerUiState $uiState, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(445672172, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent.<anonymous>.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1697)");
            }
            if ($uiState.isSpendingPoint()) {
                $composer.startReplaceGroup(1275856033);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer, 390, 56);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1276126849);
                TextKt.Text-Nvy7gAk("Usar 1 punto", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262138);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerOverlayContent$lambda$0$22$0$0(Function1 $onDismissDialog, DesktopPlayerDialog $dialog) {
        $onDismissDialog.invoke($dialog);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 161267202, startOffset = 77522, endOffset = 77660)
    @Composable
    private static final Unit PlayerOverlayContent$lambda$0$22(Function1 $onDismissDialog, DesktopPlayerDialog $dialog, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(161267202, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1710)");
            }
            boolean invalid$iv = $composer.changed($onDismissDialog) | $composer.changedInstance($dialog);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return PlayerOverlayContent$lambda$0$22$0$0(r0, r1);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ComposableSingletons$PlayerScreen_desktopKt composableSingletons$PlayerScreen_desktopKt = ComposableSingletons$PlayerScreen_desktopKt.INSTANCE;
            ButtonKt.TextButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$PlayerScreen_desktopKt.f76lambda$1216877723, $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1424896181, startOffset = 77701, endOffset = 78662)
    @Composable
    private static final void KeyboardTutorialButton(Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1424896181);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1424896181, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.KeyboardTutorialButton (PlayerScreen.desktop.kt:1719)");
            }
            Modifier modifier = ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24.0f));
            long j = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.82f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            float f = Dp.constructor-impl(6.0f);
            ComposableSingletons$PlayerScreen_desktopKt composableSingletons$PlayerScreen_desktopKt = ComposableSingletons$PlayerScreen_desktopKt.INSTANCE;
            SurfaceKt.Surface-T9BRK9s(modifier, shape, j, 0L, f, 0.0f, (BorderStroke) null, ComposableSingletons$PlayerScreen_desktopKt.lambda$1378932112, $composer2, 12607872, 104);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return KeyboardTutorialButton$lambda$0(r1, r2, v2, v3);
            });
        }
    }

    private static final DisposableEffectResult PlayerScreen$lambda$42$0(final Function0 $disposeOverlayWindows, final PlayerScreen_desktopKt$PlayerScreen$changingEpisodeRef$1$1 $changingEpisodeRef, final PlayerViewModel $viewModel, final PlatformPlayer $platformPlayer, final AtomicBoolean $preserveDesktopSessionRef, final State $currentCastUi$delegate, final boolean $isMac, final WindowState $windowState, final Window $playerWindow, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$lambda$42$0$$inlined$onDispose$1
            public final void dispose() {
                $disposeOverlayWindows.invoke();
                if (!$changingEpisodeRef.getValue()) {
                    PlayerViewModel_desktopKt.stopForDesktopNavigation($viewModel, $platformPlayer, PlayerScreen_desktopKt.PlayerScreen$lambda$21($currentCastUi$delegate).getOnLeave());
                }
                if (!$preserveDesktopSessionRef.get()) {
                    DesktopPlayerSessionPreferences desktopPlayerSessionPreferences = DesktopPlayerSessionPreferences.INSTANCE;
                    DesktopPlayerSessionPreferences.reset();
                    final boolean z = $isMac;
                    final WindowState windowState = $windowState;
                    final Window window = $playerWindow;
                    Runnable restoreFullscreen = new Runnable() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$6$1$1$restoreFullscreen$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (z) {
                                if (windowState.getPlacement() == WindowPlacement.Fullscreen) {
                                    windowState.setPlacement(WindowPlacement.Floating);
                                }
                            } else if (window != null) {
                                DesktopWindowHelper.INSTANCE.toggleBorderlessFullscreen(window, false);
                            }
                        }
                    };
                    if (SwingUtilities.isEventDispatchThread()) {
                        restoreFullscreen.run();
                    } else {
                        try {
                            SwingUtilities.invokeAndWait(restoreFullscreen);
                        } catch (Exception unused) {
                            SwingUtilities.invokeLater(restoreFullscreen);
                        }
                    }
                }
                ScreenWakeLock.INSTANCE.release();
            }
        };
    }

    private static final DisposableEffectResult LinuxPrePlaybackWindow$lambda$0$0(final Component $videoPanel, final AtomicReference $windowRef, State $currentBlockingError, State $currentOnRetry, State $currentOnDismissError, State $currentOnNavigateBack, State $currentLanguage, final State $currentVisible, final DisposableEffectScope $this$DisposableEffect) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        Window windowAncestor = SwingUtilities.getWindowAncestor($videoPanel);
        if (windowAncestor == null) {
            Window[] windows = Window.getWindows();
            Intrinsics.checkNotNullExpressionValue(windows, "getWindows(...)");
            Window[] windowArr = windows;
            Collection destination$iv$iv = new ArrayList();
            for (Window window : windowArr) {
                if (window instanceof Frame) {
                    destination$iv$iv.add(window);
                }
            }
            Iterator it = ((List) destination$iv$iv).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                Object element$iv = it.next();
                if (Intrinsics.areEqual(((Frame) element$iv).getTitle(), "KawaiiAnimes")) {
                    obj = element$iv;
                    break;
                }
            }
            windowAncestor = (Window) obj;
        }
        final Window owner = windowAncestor;
        final Component composePanel = new ComposePanel((SkiaLayerAnalytics) null, (SavedState) null, new RenderSettings.SwingGraphics(), (CoroutineContext) null, 11, (DefaultConstructorMarker) null);
        composePanel.setOpaque(true);
        composePanel.setBackground(java.awt.Color.BLACK);
        composePanel.setContent(ComposableLambdaKt.composableLambdaInstance(81946443, true, (v5, v6) -> {
            return LinuxPrePlaybackWindow$lambda$0$0$1$0(r3, r4, r5, r6, r7, v5, v6);
        }));
        final JWindow $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242 = new JWindow(owner);
        $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242.setBackground(java.awt.Color.BLACK);
        $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242.setFocusableWindowState(false);
        Container jPanel = new JPanel(new BorderLayout());
        jPanel.setOpaque(true);
        jPanel.setBackground(java.awt.Color.BLACK);
        jPanel.add(composePanel, "Center");
        $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242.setContentPane(jPanel);
        $windowRef.set($this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242);
        final AtomicBoolean closed = new AtomicBoolean(false);
        final ComponentListener componentListener = new ComponentAdapter() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$LinuxPrePlaybackWindow$1$1$componentListener$1
            public final void componentShown(ComponentEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                PlayerScreen_desktopKt.LinuxPrePlaybackWindow$lambda$0$0$syncBoundsAndVisibility(closed, $currentVisible, $videoPanel, $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242, $this$DisposableEffect);
            }

            public final void componentMoved(ComponentEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                PlayerScreen_desktopKt.LinuxPrePlaybackWindow$lambda$0$0$syncBoundsAndVisibility(closed, $currentVisible, $videoPanel, $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242, $this$DisposableEffect);
            }

            public final void componentResized(ComponentEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                PlayerScreen_desktopKt.LinuxPrePlaybackWindow$lambda$0$0$syncBoundsAndVisibility(closed, $currentVisible, $videoPanel, $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242, $this$DisposableEffect);
            }
        };
        $videoPanel.addComponentListener(componentListener);
        if (owner != null) {
            owner.addComponentListener(componentListener);
        }
        final Timer $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u245 = new Timer(100, (v5) -> {
            LinuxPrePlaybackWindow$lambda$0$0$4(r3, r4, r5, r6, r7, v5);
        });
        $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u245.setRepeats(true);
        $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u245.setCoalesce(true);
        $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u245.start();
        SwingUtilities.invokeLater(() -> {
            LinuxPrePlaybackWindow$lambda$0$0$syncBoundsAndVisibility$6(r0, r1, r2, r3, r4);
        });
        return new DisposableEffectResult() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$LinuxPrePlaybackWindow$lambda$0$0$$inlined$onDispose$1
            public final void dispose() {
                closed.set(true);
                $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u245.stop();
                $videoPanel.removeComponentListener(componentListener);
                Window window2 = owner;
                if (window2 != null) {
                    window2.removeComponentListener(componentListener);
                }
                $windowRef.compareAndSet($this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242, null);
                $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242.setVisible(false);
                composePanel.dispose();
                $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242.getContentPane().removeAll();
                $this$LinuxPrePlaybackWindow_u24lambda_u240_u240_u242.dispose();
            }
        };
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2081731297, startOffset = 75687, endOffset = 76637)
    @Composable
    private static final Unit PlayerOverlayContent$lambda$0$23(DesktopPlayerDialog $dialog, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2081731297, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerOverlayContent.<anonymous>.<anonymous> (PlayerScreen.desktop.kt:1669)");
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
            if (((DesktopPlayerDialog.Points) $dialog).getPointsAvailable() <= 0) {
                $composer.startReplaceGroup(919011324);
                TextKt.Text-Nvy7gAk("No tienes Puntos Kawaii.", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
                TextKt.Text-Nvy7gAk("Gana puntos viendo anuncios desde tu móvil Android.", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall(), $composer, 390, 0, 131066);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(918588949);
                TextKt.Text-Nvy7gAk("Usa 1 Punto Kawaii para desbloquear este capítulo.", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
                TextKt.Text-Nvy7gAk("Puntos disponibles: " + ((DesktopPlayerDialog.Points) $dialog).getPointsAvailable(), (Modifier) null, ColorKt.Color(4294951175L), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall(), $composer, 384, 0, 131066);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static boolean dispatchDesktopPlayerShortcut(KeyEvent event, Function0<Unit> function0, DesktopPlayerDialog activeDialog, DesktopCastUi castUi, boolean playbackShortcutsBlocked, boolean isFullscreen, Function0<Unit> function1, Function0<Unit> function2, Function1<? super Integer, Unit> function3, Function1<? super DesktopPlayerDialog, Boolean> function4, Function1<? super DesktopPlayerDialog, Unit> function5, Function0<Unit> function6) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(castUi, "castUi");
        Intrinsics.checkNotNullParameter(function1, "onToggleFullscreen");
        Intrinsics.checkNotNullParameter(function2, "onBack");
        Intrinsics.checkNotNullParameter(function3, "onEpisodeStep");
        Intrinsics.checkNotNullParameter(function4, "onToggleDialog");
        Intrinsics.checkNotNullParameter(function5, "onDismissDialog");
        Intrinsics.checkNotNullParameter(function6, "onLocalShortcut");
        if (event.getID() != 401 || !DESKTOP_PLAYER_SHORTCUT_KEYS.contains(Integer.valueOf(event.getKeyCode())) || event.isControlDown() || event.isAltDown() || event.isMetaDown()) {
            return false;
        }
        if (function0 == null) {
            switch (event.getKeyCode()) {
                case 27:
                    if (activeDialog != null) {
                        function5.invoke(activeDialog);
                        return true;
                    }
                    if (isFullscreen) {
                        function1.invoke();
                        return true;
                    }
                    function2.invoke();
                    return true;
                case 70:
                case 122:
                    function1.invoke();
                    return true;
                default:
                    if (playbackShortcutsBlocked) {
                        return false;
                    }
                    switch (event.getKeyCode()) {
                        case 67:
                            return ((Boolean) function4.invoke(DesktopPlayerDialog.Cast.INSTANCE)).booleanValue();
                        case 76:
                            return ((Boolean) function4.invoke(DesktopPlayerDialog.Language.INSTANCE)).booleanValue();
                        case 83:
                            return ((Boolean) function4.invoke(DesktopPlayerDialog.Server.INSTANCE)).booleanValue();
                        default:
                            if (activeDialog != null) {
                                return false;
                            }
                            switch (event.getKeyCode()) {
                                case 78:
                                    function3.invoke(1);
                                    return true;
                                case 79:
                                default:
                                    if (!castUi.isCasting()) {
                                        function6.invoke();
                                        return true;
                                    }
                                    switch (event.getKeyCode()) {
                                        case User32.SWP_FRAMECHANGED /* 32 */:
                                            castUi.getOnTogglePlayback().invoke();
                                            return true;
                                        case 37:
                                            castUi.getOnSeekBy().invoke(Long.valueOf(event.isShiftDown() ? -30000L : -10000L));
                                            return true;
                                        case 38:
                                            castUi.getOnVolumeBy().invoke(5);
                                            return true;
                                        case 39:
                                            castUi.getOnSeekBy().invoke(Long.valueOf(event.isShiftDown() ? 30000L : 10000L));
                                            return true;
                                        case 40:
                                            castUi.getOnVolumeBy().invoke(-5);
                                            return true;
                                        case 77:
                                            castUi.getOnToggleMute().invoke();
                                            return true;
                                        case 79:
                                            CastPlaybackState state = castUi.getState();
                                            if ((state != null ? state.getSeekTargetMs() : null) != null) {
                                                return true;
                                            }
                                            castUi.getOnSeekBy().invoke(Long.valueOf(DESKTOP_OP_ED_SKIP_MS));
                                            return true;
                                        default:
                                            return true;
                                    }
                                case 80:
                                    function3.invoke(-1);
                                    return true;
                            }
                    }
            }
        }
        int keyCode = event.getKeyCode();
        Intrinsics.checkNotNullParameter(function0, "dismiss");
        if (keyCode != 27) {
            return false;
        }
        function0.invoke();
        return true;
    }

    private static final void PlayerScreen$requestEpisodeChange(AtomicBoolean preserveDesktopSessionRef, PlayerScreen_desktopKt$PlayerScreen$changingEpisodeRef$1$1 changingEpisodeRef, PlayerViewModel $viewModel, PlatformPlayer platformPlayer, Function0<Unit> function0, State<DesktopCastUi> state, State<PlayerUiState> state2, MutableState<PendingNav> mutableState, int targetEpisode) {
        PlayerScreen$lambda$21(state).getOnPrepareEpisodeChange().invoke(Integer.valueOf(PlayerScreen$lambda$2(state2).getAnimeId()), Integer.valueOf(targetEpisode), PlayerScreen$lambda$2(state2).getSelectedLanguage());
        preserveDesktopSessionRef.set(true);
        changingEpisodeRef.setValue(true);
        PlayerViewModel_desktopKt.stopForDesktopNavigation($viewModel, platformPlayer, PlayerViewModel_desktopKt::stopForDesktopNavigation$lambda$0);
        function0.invoke();
        mutableState.setValue(new PendingNav(targetEpisode, PlayerScreen$lambda$2(state2).getSelectedLanguage()));
    }

    private static final Unit PlayerScreen$lambda$30$0(AtomicBoolean $preserveDesktopSessionRef, PlayerScreen_desktopKt$PlayerScreen$changingEpisodeRef$1$1 $changingEpisodeRef, PlayerViewModel $viewModel, PlatformPlayer $platformPlayer, Function0 $disposeOverlayWindows, MutableState $isBackNavigationPending$delegate, State $currentCastUi$delegate) {
        if (!PlayerScreen$lambda$26($isBackNavigationPending$delegate)) {
            $preserveDesktopSessionRef.set(false);
            $changingEpisodeRef.setValue(true);
            PlayerViewModel_desktopKt.stopForDesktopNavigation($viewModel, $platformPlayer, PlayerScreen$lambda$21($currentCastUi$delegate).getOnLeave());
            $disposeOverlayWindows.invoke();
            $isBackNavigationPending$delegate.setValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    private static final Unit PlayerScreen$lambda$75$0(boolean $isMac, WindowState $windowState, boolean $isWindows, boolean $isLinux, Window $playerWindow, PlatformPlayer $platformPlayer, MutableState $isBorderlessFullscreen$delegate) {
        boolean z;
        if ($isMac) {
            z = $windowState.getPlacement() != WindowPlacement.Fullscreen;
        } else {
            z = !PlayerScreen$lambda$40($isBorderlessFullscreen$delegate);
        }
        boolean enterFullscreen = z;
        DesktopPlayerSessionPreferences desktopPlayerSessionPreferences = DesktopPlayerSessionPreferences.INSTANCE;
        DesktopPlayerSessionPreferences.retainFullscreen(enterFullscreen);
        if ($isMac) {
            $windowState.setPlacement(enterFullscreen ? WindowPlacement.Fullscreen : WindowPlacement.Floating);
        }
        if (($isWindows || $isLinux) && $playerWindow != null) {
            DesktopWindowHelper.INSTANCE.toggleBorderlessFullscreen($playerWindow, enterFullscreen);
            $isBorderlessFullscreen$delegate.setValue(Boolean.valueOf(enterFullscreen));
            if ($isLinux) {
                SwingUtilities.invokeLater(() -> {
                    PlayerScreen$lambda$75$0$0(r0, r1);
                });
            }
        }
        $platformPlayer.recordDiagnosticSnapshot$KawaiiAnimesKMP_composeApp(enterFullscreen ? "fullscreen-enter" : "fullscreen-exit");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    private static final boolean PlayerScreen$lambda$79$0(DesktopCastUi $castUi, boolean $showLoading, boolean $isTransitioning, boolean $isFullscreen, Function0 $onToggleFullscreen, Function1 $dismissPlayerDialog, MutableState $dismissControlMenu$delegate, MutableState $playerDialog$delegate, PlayerError $blockingPlaybackError, State $uiState$delegate, PlayerViewModel $viewModel, Function0 $safeNavigateBack, State $togglePlayerDialog$delegate, PlatformPlayer $platformPlayer, State $playbackState$delegate, State $seekBy$delegate, MutableState $controlsVisible$delegate, MutableState $controlsInteractionVersion$delegate, KeyEvent event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        Function0<Unit> function0PlayerScreen$lambda$33 = PlayerScreen$lambda$33($dismissControlMenu$delegate);
        DesktopPlayerDialog desktopPlayerDialogPlayerScreen$lambda$17 = !($blockingPlaybackError != null) ? PlayerScreen$lambda$17($playerDialog$delegate) : null;
        if ($showLoading || $isTransitioning) {
            z = true;
        } else {
            PlayerError error = PlayerScreen$lambda$0($uiState$delegate).getError();
            boolean z2 = error != null && error.getShouldShowDialog();
            if (z2) {
                z = true;
            } else {
                z = false;
            }
        }
        Function0 function0 = () -> {
            return PlayerScreen$lambda$79$0$1(r7, r8, r9);
        };
        Function1 function1 = (v2) -> {
            return PlayerScreen$lambda$79$0$2(r8, r9, v2);
        };
        Function1<DesktopPlayerDialog, Boolean> function1PlayerScreen$lambda$74 = PlayerScreen$lambda$74($togglePlayerDialog$delegate);
        Function0 function2 = () -> {
            return PlayerScreen$lambda$79$0$3(r11, r12, r13, r14, r15, r16, r17);
        };
        boolean z3 = z;
        DesktopPlayerDialog desktopPlayerDialog = desktopPlayerDialogPlayerScreen$lambda$17;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter($castUi, "castUi");
        Intrinsics.checkNotNullParameter($onToggleFullscreen, "onToggleFullscreen");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onEpisodeStep");
        Intrinsics.checkNotNullParameter(function1PlayerScreen$lambda$74, "onToggleDialog");
        Intrinsics.checkNotNullParameter($dismissPlayerDialog, "onDismissDialog");
        Intrinsics.checkNotNullParameter(function2, "onLocalShortcut");
        if (event.getID() != 401 || !DESKTOP_PLAYER_SHORTCUT_KEYS.contains(Integer.valueOf(event.getKeyCode())) || event.isControlDown() || event.isAltDown() || event.isMetaDown()) {
            return false;
        }
        if (function0PlayerScreen$lambda$33 != null) {
            int keyCode = event.getKeyCode();
            Intrinsics.checkNotNullParameter(function0PlayerScreen$lambda$33, "dismiss");
            if (keyCode != 27) {
                return false;
            }
            function0PlayerScreen$lambda$33.invoke();
            return true;
        }
        switch (event.getKeyCode()) {
            case 27:
                if (desktopPlayerDialog != null) {
                    $dismissPlayerDialog.invoke(desktopPlayerDialog);
                    return true;
                }
                if ($isFullscreen) {
                    $onToggleFullscreen.invoke();
                    return true;
                }
                function0.invoke();
                return true;
            case 70:
            case 122:
                $onToggleFullscreen.invoke();
                return true;
            default:
                if (z3) {
                    return false;
                }
                switch (event.getKeyCode()) {
                    case 67:
                        return ((Boolean) function1PlayerScreen$lambda$74.invoke(DesktopPlayerDialog.Cast.INSTANCE)).booleanValue();
                    case 76:
                        return ((Boolean) function1PlayerScreen$lambda$74.invoke(DesktopPlayerDialog.Language.INSTANCE)).booleanValue();
                    case 83:
                        return ((Boolean) function1PlayerScreen$lambda$74.invoke(DesktopPlayerDialog.Server.INSTANCE)).booleanValue();
                    default:
                        if (desktopPlayerDialog != null) {
                            return false;
                        }
                        switch (event.getKeyCode()) {
                            case 78:
                                function1.invoke(1);
                                return true;
                            case 79:
                            default:
                                if ($castUi.isCasting()) {
                                    switch (event.getKeyCode()) {
                                        case User32.SWP_FRAMECHANGED /* 32 */:
                                            $castUi.getOnTogglePlayback().invoke();
                                            break;
                                        case 37:
                                            $castUi.getOnSeekBy().invoke(Long.valueOf(event.isShiftDown() ? -30000L : -10000L));
                                            break;
                                        case 38:
                                            $castUi.getOnVolumeBy().invoke(5);
                                            break;
                                        case 39:
                                            $castUi.getOnSeekBy().invoke(Long.valueOf(event.isShiftDown() ? 30000L : 10000L));
                                            break;
                                        case 40:
                                            $castUi.getOnVolumeBy().invoke(-5);
                                            break;
                                        case 77:
                                            $castUi.getOnToggleMute().invoke();
                                            break;
                                        case 79:
                                            CastPlaybackState state = $castUi.getState();
                                            if ((state != null ? state.getSeekTargetMs() : null) == null) {
                                                $castUi.getOnSeekBy().invoke(Long.valueOf(DESKTOP_OP_ED_SKIP_MS));
                                            }
                                            break;
                                    }
                                } else {
                                    function2.invoke();
                                }
                                return true;
                            case 80:
                                function1.invoke(-1);
                                return true;
                        }
                }
        }
    }

    public static final /* synthetic */ void access$PlayerScreen$requestEpisodeChange(AtomicBoolean preserveDesktopSessionRef, PlayerScreen_desktopKt$PlayerScreen$changingEpisodeRef$1$1 changingEpisodeRef, PlayerViewModel $viewModel, PlatformPlayer platformPlayer, Function0 disposeOverlayWindows, State currentCastUi$delegate, State currentUiState$delegate, MutableState pendingNavigation$delegate, int targetEpisode) {
        PlayerScreen$lambda$21(currentCastUi$delegate).getOnPrepareEpisodeChange().invoke(Integer.valueOf(PlayerScreen$lambda$2(currentUiState$delegate).getAnimeId()), Integer.valueOf(targetEpisode), PlayerScreen$lambda$2(currentUiState$delegate).getSelectedLanguage());
        preserveDesktopSessionRef.set(true);
        changingEpisodeRef.setValue(true);
        PlayerViewModel_desktopKt.stopForDesktopNavigation($viewModel, platformPlayer, PlayerViewModel_desktopKt::stopForDesktopNavigation$lambda$0);
        disposeOverlayWindows.invoke();
        pendingNavigation$delegate.setValue(new PendingNav(targetEpisode, PlayerScreen$lambda$2(currentUiState$delegate).getSelectedLanguage()));
    }

    public static final /* synthetic */ PlaybackState access$PlayerScreen$lambda$87(State $latestPlaybackState$delegate) {
        return (PlaybackState) $latestPlaybackState$delegate.getValue();
    }
}
