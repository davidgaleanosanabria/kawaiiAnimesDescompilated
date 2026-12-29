package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.DeleteKt;
import androidx.compose.material.icons.filled.DownloadDoneKt;
import androidx.compose.material.icons.filled.ExpandLessKt;
import androidx.compose.material.icons.filled.ExpandMoreKt;
import androidx.compose.material.icons.filled.PauseKt;
import androidx.compose.material.icons.filled.PlayArrowKt;
import androidx.compose.material3.AlertDialog_skikoKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.CheckboxColors;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SelectableChipColors;
import androidx.compose.material3.SelectableChipElevation;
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
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import coil3.compose.SingletonAsyncImageKt;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.components.VipDiscordNoticeKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: DownloadsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0092\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u001aM\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\t\u001a)\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u0011\u001a¡\u0003\u0010\u0012\u001a\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001f2\u0006\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00010\u00052\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u00052\u0018\u0010-\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010.2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00010\u00052\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u00052\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u00106\u001a\u00020%H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u00107\u001ac\u00108\u001a\u00020\u00012\u0006\u00109\u001a\u00020 2\u0006\u0010:\u001a\u00020\u00192\u0006\u0010;\u001a\u00020%2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010$\u001a\u00020%2\u0006\u0010=\u001a\u00020%2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010?\u001aE\u0010@\u001a\u00020\u00012\u0006\u00109\u001a\u00020 2\u0006\u0010:\u001a\u00020\u00192\u0006\u0010;\u001a\u00020%2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010A\u001a;\u0010B\u001a\u00020\u00012\u0006\u0010C\u001a\u00020\u00172\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u0005H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010E\u001a\u0085\u0001\u0010F\u001a\u00020\u00012\u0006\u0010$\u001a\u00020%2\u0006\u0010G\u001a\u00020\u00192\u0006\u0010H\u001a\u00020\u00192\u0006\u0010I\u001a\u00020%2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010N\u001aC\u0010O\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010P\u001a\u0089\u0001\u0010Q\u001a\u00020\u00012\u0006\u0010R\u001a\u00020\u00062\b\b\u0002\u0010S\u001a\u00020%2\u0006\u0010$\u001a\u00020%2\u0006\u0010=\u001a\u00020%2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010T\u001a[\u0010U\u001a\u00020\u00012\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020 2\u0006\u0010Y\u001a\u00020Z2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010[\u001a\u00020Z2\b\b\u0002\u0010\\\u001a\u00020]H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0004\b^\u0010_\u001a\u0010\u0010`\u001a\u00020 2\u0006\u0010a\u001a\u00020\u001cH\u0002¨\u0006b²\u0006\n\u0010c\u001a\u00020dX\u008a\u0084\u0002²\u0006\n\u0010e\u001a\u00020%X\u008a\u008e\u0002"}, d2 = {"SharedDownloadsScreen", "", "onNavigateBack", "Lkotlin/Function0;", "onPlayEpisode", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "EmptyDownloadsContent", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "DownloadsListContent", "groups", "", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadAnimeGroup;", "selectedFilter", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;", "completedCount", "", "activeCount", "totalUsedBytes", "", "availableFreeBytes", "watchedDownloadIds", "", "", "collapsedAnimeIds", "collapsedLanguageKeys", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadLanguageKey;", "isSelectionMode", "", "selectedDownloadIds", "onPause", "onResume", "onDelete", "onPlay", "onFilterSelected", "onToggleAnime", "onToggleLanguage", "Lkotlin/Function2;", "onToggleDownloadSelection", "onToggleAnimeSelection", "onEnterSelectionMode", "onSelectAllDownloads", "onSelectWatchedDownloads", "onDeleteSelected", "onCancelSelection", "isDeletingSelection", "(Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;IIJLjava/lang/Long;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ZLjava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;III)V", "DownloadAnimeHeader", "name", "episodeCount", "expanded", "onClick", "isSelected", "onToggleSelection", "(Ljava/lang/String;IZLkotlin/jvm/functions/Function0;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DownloadLanguageHeader", "(Ljava/lang/String;IZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DownloadFilters", "selected", "onSelected", "(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "DownloadSelectionActions", "selectedCount", "watchedCount", "isDeleting", "onSelectAll", "onSelectWatched", "onSelect", "onCancel", "(ZIIZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DownloadsHeader", "(IIJLjava/lang/Long;Landroidx/compose/runtime/Composer;II)V", "DownloadItemCard", "download", "isWatched", "(Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DownloadActionButton", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "contentDescription", "iconTint", "Landroidx/compose/ui/graphics/Color;", "containerColor", "iconSize", "Landroidx/compose/ui/unit/Dp;", "DownloadActionButton-6nu1jZ0", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;JLkotlin/jvm/functions/Function0;JFLandroidx/compose/runtime/Composer;II)V", "formatBytes", "bytes", "KawaiiAnimesKMP:composeApp", "uiState", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadsUiState;", "isFocused"})
@SourceDebugExtension({"SMAP\nDownloadsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsScreenKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,1110:1\n70#2:1111\n67#2,9:1112\n70#2:1214\n67#2,9:1215\n77#2:1328\n77#2:1336\n70#2:1388\n68#2,8:1389\n77#2:1428\n70#2:1552\n68#2,8:1553\n70#2:1584\n68#2,8:1585\n77#2:1618\n77#2:1622\n70#2:1790\n68#2,8:1791\n77#2:1825\n70#2:1942\n67#2,9:1943\n77#2:1977\n70#2:2024\n68#2,8:2025\n70#2:2090\n68#2,8:2091\n77#2:2132\n70#2:2172\n68#2,8:2173\n77#2:2214\n70#2:2254\n68#2,8:2255\n77#2:2296\n77#2:2343\n81#3,6:1121\n88#3,6:1136\n81#3,6:1153\n88#3,6:1168\n81#3,6:1187\n88#3,6:1202\n96#3:1212\n81#3,6:1224\n88#3,6:1239\n96#3:1327\n96#3:1331\n96#3:1335\n81#3,6:1360\n88#3,6:1375\n96#3:1386\n81#3,6:1397\n88#3,6:1412\n96#3:1427\n81#3,6:1440\n88#3,6:1455\n96#3:1472\n81#3,6:1485\n88#3,6:1500\n96#3:1511\n81#3,6:1561\n88#3,6:1576\n81#3,6:1593\n88#3,6:1608\n96#3:1617\n96#3:1621\n81#3,6:1638\n88#3,6:1653\n96#3:1668\n81#3,6:1766\n88#3,6:1781\n81#3,6:1799\n88#3,6:1814\n96#3:1824\n81#3,6:1837\n88#3,6:1852\n96#3:1862\n81#3,6:1875\n88#3,6:1890\n96#3:1901\n96#3:1905\n81#3,6:1918\n88#3,6:1933\n81#3,6:1952\n88#3,6:1967\n96#3:1976\n81#3,6:1989\n88#3,6:2004\n96#3:2015\n81#3,6:2033\n88#3,6:2048\n81#3,6:2067\n88#3,6:2082\n81#3,6:2099\n88#3,6:2114\n96#3:2131\n96#3:2135\n81#3,6:2149\n88#3,6:2164\n81#3,6:2181\n88#3,6:2196\n96#3:2213\n96#3:2217\n81#3,6:2231\n88#3,6:2246\n81#3,6:2263\n88#3,6:2278\n96#3:2295\n96#3:2299\n81#3,6:2313\n88#3,6:2328\n96#3:2338\n96#3:2342\n96#3:2346\n402#4,9:1127\n411#4:1142\n402#4,9:1159\n411#4:1174\n402#4,9:1193\n411#4:1208\n412#4,2:1210\n402#4,9:1230\n411#4:1245\n412#4,2:1325\n412#4,2:1329\n412#4,2:1333\n402#4,9:1366\n411#4:1381\n412#4,2:1384\n402#4,9:1403\n411#4:1418\n412#4,2:1425\n402#4,9:1446\n411#4:1461\n412#4,2:1470\n402#4,9:1491\n411#4:1506\n412#4,2:1509\n402#4,9:1567\n411#4:1582\n402#4,9:1599\n411#4,3:1614\n412#4,2:1619\n402#4,9:1644\n411#4:1659\n412#4,2:1666\n402#4,9:1772\n411#4:1787\n402#4,9:1805\n411#4:1820\n412#4,2:1822\n402#4,9:1843\n411#4:1858\n412#4,2:1860\n402#4,9:1881\n411#4:1896\n412#4,2:1899\n412#4,2:1903\n402#4,9:1924\n411#4:1939\n402#4,9:1958\n411#4,3:1973\n402#4,9:1995\n411#4:2010\n412#4,2:2013\n402#4,9:2039\n411#4:2054\n402#4,9:2073\n411#4:2088\n402#4,9:2105\n411#4:2120\n412#4,2:2129\n412#4,2:2133\n402#4,9:2155\n411#4:2170\n402#4,9:2187\n411#4:2202\n412#4,2:2211\n412#4,2:2215\n402#4,9:2237\n411#4:2252\n402#4,9:2269\n411#4:2284\n412#4,2:2293\n412#4,2:2297\n402#4,9:2319\n411#4:2334\n412#4,2:2336\n412#4,2:2340\n412#4,2:2344\n87#5:1143\n84#5,9:1144\n94#5:1332\n87#5:1350\n84#5,9:1351\n94#5:1387\n87#5:1827\n84#5,9:1828\n94#5:1863\n87#5:1864\n83#5,10:1865\n94#5:1902\n87#5:1979\n84#5,9:1980\n94#5:2016\n142#6:1175\n142#6:1176\n142#6:1209\n142#6:1246\n142#6:1349\n142#6:1382\n142#6:1383\n142#6:1429\n142#6:1468\n142#6:1469\n142#6:1474\n142#6:1507\n142#6:1508\n142#6:1513\n142#6:1520\n142#6:1521\n142#6:1528\n142#6:1529\n142#6:1542\n142#6:1543\n142#6:1550\n142#6:1551\n142#6:1583\n142#6:1627\n142#6:1670\n142#6:1747\n142#6:1748\n142#6:1749\n142#6:1750\n142#6:1751\n142#6:1752\n142#6:1753\n142#6:1754\n142#6:1755\n142#6:1788\n142#6:1789\n142#6:1821\n142#6:1826\n142#6:1859\n142#6:1897\n142#6:1898\n142#6:1907\n142#6:1940\n142#6:1941\n142#6:1978\n142#6:2011\n142#6:2012\n142#6:2017\n142#6:2055\n142#6:2089\n142#6:2121\n142#6:2128\n142#6:2137\n142#6:2171\n142#6:2203\n142#6:2210\n142#6:2219\n142#6:2253\n142#6:2285\n142#6:2292\n142#6:2301\n142#6:2335\n99#7:1177\n96#7,9:1178\n106#7:1213\n99#7:1430\n96#7,9:1431\n106#7:1473\n99#7:1475\n96#7,9:1476\n106#7:1512\n99#7:1628\n96#7,9:1629\n106#7:1669\n99#7:1756\n96#7,9:1757\n106#7:1906\n99#7:1908\n96#7,9:1909\n99#7:2056\n95#7,10:2057\n106#7:2136\n99#7:2138\n95#7,10:2139\n106#7:2218\n99#7:2220\n95#7,10:2221\n106#7:2300\n99#7:2302\n95#7,10:2303\n106#7:2339\n106#7:2347\n1047#8,6:1247\n1047#8,6:1253\n1047#8,6:1259\n1047#8,6:1265\n1047#8,6:1271\n1047#8,6:1277\n1047#8,6:1283\n1047#8,6:1289\n1047#8,6:1295\n1047#8,6:1301\n1047#8,6:1307\n1047#8,6:1313\n1047#8,6:1319\n1047#8,6:1337\n1047#8,6:1343\n1047#8,6:1419\n1047#8,6:1462\n1047#8,6:1514\n1047#8,6:1522\n1047#8,6:1530\n1047#8,6:1536\n1047#8,6:1544\n1047#8,6:1660\n1047#8,6:1671\n1047#8,6:1677\n1047#8,6:1683\n1047#8,6:1690\n1047#8,6:1705\n1047#8,6:1711\n1047#8,6:2018\n1047#8,6:2122\n1047#8,6:2204\n1047#8,6:2286\n85#9:1623\n85#9:1624\n117#9,2:1625\n1#10:1689\n1550#11:1696\n1639#11,5:1697\n1945#11,3:1702\n2199#11:1717\n2199#11:1718\n2200#11:1732\n2200#11:1733\n169#12,13:1719\n169#12,13:1734\n*S KotlinDebug\n*F\n+ 1 DownloadsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsScreenKt\n*L\n118#1:1111\n118#1:1112,9\n160#1:1214\n160#1:1215,9\n160#1:1328\n118#1:1336\n373#1:1388\n373#1:1389,8\n373#1:1428\n1074#1:1552\n1074#1:1553,8\n1081#1:1584\n1081#1:1585,8\n1081#1:1618\n1074#1:1622\n713#1:1790\n713#1:1791,8\n713#1:1825\n827#1:1942\n827#1:1943,9\n827#1:1977\n914#1:2024\n914#1:2025,8\n924#1:2090\n924#1:2091,8\n924#1:2132\n959#1:2172\n959#1:2173,8\n959#1:2214\n994#1:2254\n994#1:2255,8\n994#1:2296\n914#1:2343\n118#1:1121,6\n118#1:1136,6\n131#1:1153,6\n131#1:1168,6\n137#1:1187,6\n137#1:1202,6\n137#1:1212\n160#1:1224,6\n160#1:1239,6\n160#1:1327\n131#1:1331\n118#1:1335\n310#1:1360,6\n310#1:1375,6\n310#1:1386\n373#1:1397,6\n373#1:1412,6\n373#1:1427\n492#1:1440,6\n492#1:1455,6\n492#1:1472\n535#1:1485,6\n535#1:1500,6\n535#1:1511\n1074#1:1561,6\n1074#1:1576,6\n1081#1:1593,6\n1081#1:1608,6\n1081#1:1617\n1074#1:1621\n231#1:1638,6\n231#1:1653,6\n231#1:1668\n707#1:1766,6\n707#1:1781,6\n713#1:1799,6\n713#1:1814,6\n713#1:1824\n729#1:1837,6\n729#1:1852,6\n729#1:1862\n751#1:1875,6\n751#1:1890,6\n751#1:1901\n707#1:1905\n817#1:1918,6\n817#1:1933,6\n827#1:1952,6\n827#1:1967,6\n827#1:1976\n852#1:1989,6\n852#1:2004,6\n852#1:2015\n914#1:2033,6\n914#1:2048,6\n920#1:2067,6\n920#1:2082,6\n924#1:2099,6\n924#1:2114,6\n924#1:2131\n920#1:2135\n955#1:2149,6\n955#1:2164,6\n959#1:2181,6\n959#1:2196,6\n959#1:2213\n955#1:2217\n990#1:2231,6\n990#1:2246,6\n994#1:2263,6\n994#1:2278,6\n994#1:2295\n990#1:2299\n1025#1:2313,6\n1025#1:2328,6\n1025#1:2338\n914#1:2342\n817#1:2346\n118#1:1127,9\n118#1:1142\n131#1:1159,9\n131#1:1174\n137#1:1193,9\n137#1:1208\n137#1:1210,2\n160#1:1230,9\n160#1:1245\n160#1:1325,2\n131#1:1329,2\n118#1:1333,2\n310#1:1366,9\n310#1:1381\n310#1:1384,2\n373#1:1403,9\n373#1:1418\n373#1:1425,2\n492#1:1446,9\n492#1:1461\n492#1:1470,2\n535#1:1491,9\n535#1:1506\n535#1:1509,2\n1074#1:1567,9\n1074#1:1582\n1081#1:1599,9\n1081#1:1614,3\n1074#1:1619,2\n231#1:1644,9\n231#1:1659\n231#1:1666,2\n707#1:1772,9\n707#1:1787\n713#1:1805,9\n713#1:1820\n713#1:1822,2\n729#1:1843,9\n729#1:1858\n729#1:1860,2\n751#1:1881,9\n751#1:1896\n751#1:1899,2\n707#1:1903,2\n817#1:1924,9\n817#1:1939\n827#1:1958,9\n827#1:1973,3\n852#1:1995,9\n852#1:2010\n852#1:2013,2\n914#1:2039,9\n914#1:2054\n920#1:2073,9\n920#1:2088\n924#1:2105,9\n924#1:2120\n924#1:2129,2\n920#1:2133,2\n955#1:2155,9\n955#1:2170\n959#1:2187,9\n959#1:2202\n959#1:2211,2\n955#1:2215,2\n990#1:2237,9\n990#1:2252\n994#1:2269,9\n994#1:2284\n994#1:2293,2\n990#1:2297,2\n1025#1:2319,9\n1025#1:2334\n1025#1:2336,2\n914#1:2340,2\n817#1:2344,2\n131#1:1143\n131#1:1144,9\n131#1:1332\n310#1:1350\n310#1:1351,9\n310#1:1387\n729#1:1827\n729#1:1828,9\n729#1:1863\n751#1:1864\n751#1:1865,10\n751#1:1902\n852#1:1979\n852#1:1980,9\n852#1:2016\n140#1:1175\n141#1:1176\n151#1:1209\n175#1:1246\n311#1:1349\n315#1:1382\n321#1:1383\n496#1:1429\n504#1:1468\n519#1:1469\n539#1:1474\n553#1:1507\n558#1:1508\n571#1:1513\n599#1:1520\n601#1:1521\n704#1:1528\n705#1:1529\n799#1:1542\n801#1:1543\n1072#1:1550\n1076#1:1551\n1083#1:1583\n232#1:1627\n226#1:1670\n624#1:1747\n626#1:1748\n617#1:1749\n634#1:1750\n658#1:1751\n660#1:1752\n652#1:1753\n673#1:1754\n710#1:1755\n715#1:1788\n716#1:1789\n723#1:1821\n727#1:1826\n735#1:1859\n757#1:1897\n764#1:1898\n820#1:1907\n829#1:1940\n830#1:1941\n849#1:1978\n860#1:2011\n871#1:2012\n903#1:2017\n922#1:2055\n927#1:2089\n935#1:2121\n942#1:2128\n957#1:2137\n962#1:2171\n970#1:2203\n977#1:2210\n992#1:2219\n997#1:2253\n1005#1:2285\n1012#1:2292\n1027#1:2301\n1035#1:2335\n137#1:1177\n137#1:1178,9\n137#1:1213\n492#1:1430\n492#1:1431,9\n492#1:1473\n535#1:1475\n535#1:1476,9\n535#1:1512\n231#1:1628\n231#1:1629,9\n231#1:1669\n707#1:1756\n707#1:1757,9\n707#1:1906\n817#1:1908\n817#1:1909,9\n920#1:2056\n920#1:2057,10\n920#1:2136\n955#1:2138\n955#1:2139,10\n955#1:2218\n990#1:2220\n990#1:2221,10\n990#1:2300\n1025#1:2302\n1025#1:2303,10\n1025#1:2339\n817#1:2347\n194#1:1247,6\n195#1:1253,6\n196#1:1259,6\n198#1:1265,6\n199#1:1271,6\n200#1:1277,6\n201#1:1283,6\n202#1:1289,6\n203#1:1295,6\n204#1:1301,6\n205#1:1307,6\n206#1:1313,6\n207#1:1319,6\n253#1:1337,6\n277#1:1343,6\n386#1:1419,6\n502#1:1462,6\n572#1:1514,6\n603#1:1522,6\n789#1:1530,6\n795#1:1536,6\n809#1:1544,6\n241#1:1660,6\n268#1:1671,6\n300#1:1677,6\n295#1:1683,6\n427#1:1690,6\n432#1:1705,6\n447#1:1711,6\n908#1:2018,6\n932#1:2122,6\n967#1:2204,6\n1002#1:2286,6\n116#1:1623\n789#1:1624\n789#1:1625,2\n430#1:1696\n430#1:1697,5\n431#1:1702,3\n420#1:1717\n436#1:1718\n436#1:1732\n420#1:1733\n453#1:1719,13\n573#1:1734,13\n*E\n"})
public final class DownloadsScreenKt {

    /* JADX INFO: compiled from: DownloadsScreen.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsScreenKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DownloadStatus.values().length];
            try {
                iArr[DownloadStatus.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DownloadStatus.DOWNLOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DownloadStatus.QUEUED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DownloadStatus.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DownloadStatus.FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DownloadStatus.PENDING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final Unit EmptyDownloadsContent$lambda$1(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        EmptyDownloadsContent($modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit DownloadsListContent$lambda$2(List $groups, DownloadsViewModel.DownloadFilter $selectedFilter, int $completedCount, int $activeCount, long $totalUsedBytes, Long $availableFreeBytes, Set $watchedDownloadIds, Set $collapsedAnimeIds, Set $collapsedLanguageKeys, boolean $isSelectionMode, Set $selectedDownloadIds, Function1 $onPause, Function1 $onResume, Function1 $onDelete, Function1 $onPlay, Function1 $onFilterSelected, Function1 $onToggleAnime, Function2 $onToggleLanguage, Function1 $onToggleDownloadSelection, Function1 $onToggleAnimeSelection, Function0 $onEnterSelectionMode, Function0 $onSelectAllDownloads, Function0 $onSelectWatchedDownloads, Function0 $onDeleteSelected, Function0 $onCancelSelection, boolean $isDeletingSelection, int $$changed, int $$changed1, int $$changed2, Composer $composer, int $force) {
        DownloadsListContent($groups, $selectedFilter, $completedCount, $activeCount, $totalUsedBytes, $availableFreeBytes, $watchedDownloadIds, $collapsedAnimeIds, $collapsedLanguageKeys, $isSelectionMode, $selectedDownloadIds, $onPause, $onResume, $onDelete, $onPlay, $onFilterSelected, $onToggleAnime, $onToggleLanguage, $onToggleDownloadSelection, $onToggleAnimeSelection, $onEnterSelectionMode, $onSelectAllDownloads, $onSelectWatchedDownloads, $onDeleteSelected, $onCancelSelection, $isDeletingSelection, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), RecomposeScopeImplKt.updateChangedFlags($$changed1), RecomposeScopeImplKt.updateChangedFlags($$changed2));
        return Unit.INSTANCE;
    }

    private static final Unit DownloadAnimeHeader$lambda$1(String $name, int $episodeCount, boolean $expanded, Function0 $onClick, boolean $isSelectionMode, boolean $isSelected, Function0 $onToggleSelection, int $$changed, Composer $composer, int $force) {
        DownloadAnimeHeader($name, $episodeCount, $expanded, $onClick, $isSelectionMode, $isSelected, $onToggleSelection, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit DownloadLanguageHeader$lambda$1(String $name, int $episodeCount, boolean $expanded, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        DownloadLanguageHeader($name, $episodeCount, $expanded, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit DownloadFilters$lambda$1(DownloadsViewModel.DownloadFilter $selected, Function1 $onSelected, int $$changed, Composer $composer, int $force) {
        DownloadFilters($selected, $onSelected, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit DownloadSelectionActions$lambda$1(boolean $isSelectionMode, int $selectedCount, int $watchedCount, boolean $isDeleting, Function0 $onSelectAll, Function0 $onSelectWatched, Function0 $onSelect, Function0 $onDelete, Function0 $onCancel, int $$changed, Composer $composer, int $force) {
        DownloadSelectionActions($isSelectionMode, $selectedCount, $watchedCount, $isDeleting, $onSelectAll, $onSelectWatched, $onSelect, $onDelete, $onCancel, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit DownloadsHeader$lambda$1(int $completedCount, int $activeCount, long $totalUsedBytes, Long $availableFreeBytes, int $$changed, int $$default, Composer $composer, int $force) {
        DownloadsHeader($completedCount, $activeCount, $totalUsedBytes, $availableFreeBytes, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit DownloadItemCard$lambda$6(DownloadedEpisode $download, boolean $isWatched, boolean $isSelectionMode, boolean $isSelected, Function0 $onToggleSelection, Function0 $onPause, Function0 $onResume, Function0 $onDelete, Function0 $onPlay, int $$changed, int $$default, Composer $composer, int $force) {
        DownloadItemCard($download, $isWatched, $isSelectionMode, $isSelected, $onToggleSelection, $onPause, $onResume, $onDelete, $onPlay, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit DownloadActionButton_6nu1jZ0$lambda$1(ImageVector $icon, String $contentDescription, long $iconTint, Function0 $onClick, long $containerColor, float $iconSize, int $$changed, int $$default, Composer $composer, int $force) {
        m1117DownloadActionButton6nu1jZ0($icon, $contentDescription, $iconTint, $onClick, $containerColor, $iconSize, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:113:0x0820  */
    /* JADX WARN: Code duplicated, block: B:119:0x0840  */
    /* JADX WARN: Code duplicated, block: B:127:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:133:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:141:0x096b  */
    /* JADX WARN: Code duplicated, block: B:147:0x098b  */
    /* JADX WARN: Code duplicated, block: B:155:0x0a18  */
    /* JADX WARN: Code duplicated, block: B:161:0x0a38  */
    /* JADX WARN: Code duplicated, block: B:169:0x0ac9  */
    /* JADX WARN: Code duplicated, block: B:175:0x0ae9  */
    /* JADX WARN: Code duplicated, block: B:183:0x0b7e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0b9e  */
    /* JADX WARN: Code duplicated, block: B:197:0x0c37  */
    /* JADX WARN: Code duplicated, block: B:203:0x0c57  */
    /* JADX WARN: Code duplicated, block: B:211:0x0cf4  */
    /* JADX WARN: Code duplicated, block: B:217:0x0d14  */
    /* JADX WARN: Code duplicated, block: B:21:0x006c  */
    /* JADX WARN: Code duplicated, block: B:225:0x0db5  */
    /* JADX WARN: Code duplicated, block: B:231:0x0dd5  */
    /* JADX WARN: Code duplicated, block: B:239:0x0e7a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0077  */
    /* JADX WARN: Code duplicated, block: B:245:0x0e9a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0081  */
    /* JADX WARN: Code duplicated, block: B:253:0x0f43  */
    /* JADX WARN: Code duplicated, block: B:259:0x0f63  */
    /* JADX WARN: Code duplicated, block: B:264:0x1024  */
    /* JADX WARN: Code duplicated, block: B:265:0x1028  */
    /* JADX WARN: Code duplicated, block: B:268:0x108b  */
    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    /* JADX WARN: Code duplicated, block: B:274:0x10b5  */
    /* JADX WARN: Code duplicated, block: B:27:0x0091  */
    /* JADX WARN: Code duplicated, block: B:280:0x10d5  */
    /* JADX WARN: Code duplicated, block: B:283:0x114b  */
    /* JADX WARN: Code duplicated, block: B:286:0x1164  */
    /* JADX WARN: Code duplicated, block: B:292:0x118e  */
    /* JADX WARN: Code duplicated, block: B:298:0x11ae  */
    /* JADX WARN: Code duplicated, block: B:301:0x1241  */
    /* JADX WARN: Code duplicated, block: B:305:0x1258  */
    /* JADX WARN: Code duplicated, block: B:308:0x126b  */
    /* JADX WARN: Code duplicated, block: B:311:0x127e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:43:0x0184  */
    /* JADX WARN: Code duplicated, block: B:46:0x0198  */
    /* JADX WARN: Code duplicated, block: B:47:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:50:0x0274  */
    /* JADX WARN: Code duplicated, block: B:53:0x0288  */
    /* JADX WARN: Code duplicated, block: B:54:0x0294  */
    /* JADX WARN: Code duplicated, block: B:57:0x0374  */
    /* JADX WARN: Code duplicated, block: B:60:0x0388  */
    /* JADX WARN: Code duplicated, block: B:61:0x0394  */
    /* JADX WARN: Code duplicated, block: B:64:0x050f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0523  */
    /* JADX WARN: Code duplicated, block: B:68:0x052f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0599  */
    /* JADX WARN: Code duplicated, block: B:72:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:74:0x05de  */
    /* JADX WARN: Code duplicated, block: B:76:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:77:0x0632  */
    /* JADX WARN: Code duplicated, block: B:79:0x0666  */
    /* JADX WARN: Code duplicated, block: B:85:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:91:0x070a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0783  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -899537004, startOffset = 5792, endOffset = 13855)
    @Composable
    private static void SharedDownloadsScreen(Function0<Unit> function0, Function1<? super DownloadedEpisode, Unit> function1, DownloadsViewModel viewModel, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        State uiState$delegate;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        BoxScope $this$SharedDownloadsScreen_u24lambda_u241_u240_u241;
        List<DownloadsViewModel.DownloadAnimeGroup> groups;
        DownloadsViewModel.DownloadFilter selectedFilter;
        int completedCount;
        int activeCount;
        long totalUsedBytes;
        Long availableFreeBytes;
        Set<String> watchedDownloadIds;
        Set<Integer> collapsedAnimeIds;
        Set<DownloadsViewModel.DownloadLanguageKey> collapsedLanguageKeys;
        boolean zIsSelectionMode;
        Set<String> selectedDownloadIds;
        boolean z2;
        boolean invalid$iv;
        Object obj;
        Function1 function2;
        boolean z3;
        boolean invalid$iv2;
        Object obj2;
        Function1 function3;
        boolean z4;
        boolean invalid$iv3;
        Object obj3;
        Function1 function4;
        Function1<? super DownloadedEpisode, Unit> function5;
        boolean z5;
        boolean invalid$iv4;
        Object obj4;
        Function1 function6;
        boolean z6;
        boolean invalid$iv5;
        Object obj5;
        Function1 function7;
        boolean z7;
        boolean invalid$iv6;
        Object obj6;
        Function2 function8;
        boolean z8;
        boolean invalid$iv7;
        Object obj7;
        Function1 function9;
        boolean z9;
        boolean invalid$iv8;
        Object obj8;
        Function1 function10;
        boolean z10;
        boolean invalid$iv9;
        Object obj9;
        Function0 function11;
        boolean z11;
        boolean invalid$iv10;
        Object obj10;
        Function0 function12;
        boolean z12;
        boolean invalid$iv11;
        Object obj11;
        Function0 function13;
        boolean z13;
        boolean invalid$iv12;
        Object obj12;
        Function0 function14;
        boolean z14;
        boolean invalid$iv13;
        Object obj13;
        boolean z15;
        boolean z16;
        boolean invalid$iv14;
        Object obj14;
        boolean z17;
        boolean invalid$iv15;
        Object obj15;
        boolean zChangedInstance;
        int i4;
        Intrinsics.checkNotNullParameter(function0, "onNavigateBack");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer $composer2 = $composer.startRestartGroup(-899537004);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changedInstance(function1) ? 32 : 16;
            }
            if (($changed & 384) == 0) {
                int i5 = $dirty;
                if (($changed & 512) == 0) {
                    zChangedInstance = $composer2.changed(viewModel);
                } else {
                    zChangedInstance = $composer2.changedInstance(viewModel);
                }
                if (zChangedInstance) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                $dirty = i5 | i4;
            }
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 2) != 0) {
                    function1 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-899537004, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.SharedDownloadsScreen (DownloadsScreen.kt:114)");
                }
                uiState$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
                Modifier modifier$iv = BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279045389L)), Color.box-impl(ColorKt.Color(4279894016L)), Color.box-impl(ColorKt.Color(4279045389L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                BoxScope $this$SharedDownloadsScreen_u24lambda_u241 = BoxScopeInstance.INSTANCE;
                Modifier modifier$iv2 = WindowInsetsPadding_skikoKt.systemBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null));
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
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
                ColumnScope $this$SharedDownloadsScreen_u24lambda_u241_u240 = ColumnScopeInstance.INSTANCE;
                Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56.0f)), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer2, 48);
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
                RowScope $this$SharedDownloadsScreen_u24lambda_u241_u240_u240 = RowScopeInstance.INSTANCE;
                ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt = ComposableSingletons$DownloadsScreenKt.INSTANCE;
                IconButtonKt.IconButton(function0, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$DownloadsScreenKt.lambda$1748406290, $composer2, 1572864 | (14 & $dirty), 62);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getDownloads_title(Res.string.INSTANCE), $composer2, 0), RowScope.weight$default($this$SharedDownloadsScreen_u24lambda_u241_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleLarge(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer2, 384, 0, 131064);
                $composer2.endNode();
                Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$SharedDownloadsScreen_u24lambda_u241_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                $this$SharedDownloadsScreen_u24lambda_u241_u240_u241 = BoxScopeInstance.INSTANCE;
                if (SharedDownloadsScreen$lambda$0(uiState$delegate).isLoading()) {
                    $composer2.startReplaceGroup(-626582539);
                    ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8($this$SharedDownloadsScreen_u24lambda_u241_u240_u241.align(Modifier.Companion, Alignment.Companion.getCenter()), com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0.0f, 0L, 0, 0.0f, $composer2, 0, 60);
                    $composer2.endReplaceGroup();
                } else if (SharedDownloadsScreen$lambda$0(uiState$delegate).getDownloads().isEmpty()) {
                    $composer2.startReplaceGroup(-626312901);
                    if (SharedDownloadsScreen$lambda$0(uiState$delegate).getShowVipNotice()) {
                        $composer2.startReplaceGroup(-626266277);
                        VipDiscordNoticeKt.VipDownloadsNotice(PaddingKt.padding-3ABfNKs(SizeKt.widthIn-VpY3zN4$default($this$SharedDownloadsScreen_u24lambda_u241_u240_u241.align(Modifier.Companion, Alignment.Companion.getCenter()), 0.0f, Dp.constructor-impl(480.0f), 1, (Object) null), Dp.constructor-impl(20.0f)), $composer2, 0, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-626117539);
                        EmptyDownloadsContent($this$SharedDownloadsScreen_u24lambda_u241_u240_u241.align(Modifier.Companion, Alignment.Companion.getCenter()), $composer2, 0, 0);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-625896416);
                    groups = SharedDownloadsScreen$lambda$0(uiState$delegate).getGroups();
                    selectedFilter = SharedDownloadsScreen$lambda$0(uiState$delegate).getSelectedFilter();
                    completedCount = SharedDownloadsScreen$lambda$0(uiState$delegate).getCompletedCount();
                    activeCount = SharedDownloadsScreen$lambda$0(uiState$delegate).getActiveCount();
                    totalUsedBytes = SharedDownloadsScreen$lambda$0(uiState$delegate).getTotalUsedBytes();
                    availableFreeBytes = SharedDownloadsScreen$lambda$0(uiState$delegate).getAvailableFreeBytes();
                    watchedDownloadIds = SharedDownloadsScreen$lambda$0(uiState$delegate).getWatchedDownloadIds();
                    collapsedAnimeIds = SharedDownloadsScreen$lambda$0(uiState$delegate).getCollapsedAnimeIds();
                    collapsedLanguageKeys = SharedDownloadsScreen$lambda$0(uiState$delegate).getCollapsedLanguageKeys();
                    zIsSelectionMode = SharedDownloadsScreen$lambda$0(uiState$delegate).isSelectionMode();
                    selectedDownloadIds = SharedDownloadsScreen$lambda$0(uiState$delegate).getSelectedDownloadIds();
                    if (($dirty & 896) != 256 || (($dirty & 512) != 0 && $composer2.changedInstance(viewModel))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2;
                    Object it$iv = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$1$1(viewModel);
                        groups = groups;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        $composer2.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    function2 = (KFunction) obj;
                    if (($dirty & 896) != 256 || (($dirty & 512) != 0 && $composer2.changedInstance(viewModel))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv2 = z3;
                    Object it$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list = groups;
                        Object value$iv2 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$2$1(viewModel);
                        groups = list;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function2 = function2;
                        $composer2.updateRememberedValue(value$iv2);
                        obj2 = value$iv2;
                    } else {
                        obj2 = it$iv2;
                    }
                    function3 = (KFunction) obj2;
                    if (($dirty & 896) != 256 || (($dirty & 512) != 0 && $composer2.changedInstance(viewModel))) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv3 = z4;
                    Object it$iv3 = $composer2.rememberedValue();
                    if (!invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list2 = groups;
                        Object value$iv3 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$3$1(viewModel);
                        groups = list2;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function2 = function2;
                        function3 = function3;
                        $composer2.updateRememberedValue(value$iv3);
                        obj3 = value$iv3;
                    } else {
                        obj3 = it$iv3;
                    }
                    function4 = (KFunction) obj3;
                    function5 = function1;
                    if (($dirty & 896) != 256 || (($dirty & 512) != 0 && $composer2.changedInstance(viewModel))) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    invalid$iv4 = z5;
                    Object it$iv4 = $composer2.rememberedValue();
                    if (!invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list3 = groups;
                        Object value$iv4 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$4$1(viewModel);
                        groups = list3;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = function5;
                        $composer2.updateRememberedValue(value$iv4);
                        obj4 = value$iv4;
                    } else {
                        obj4 = it$iv4;
                    }
                    function6 = (KFunction) obj4;
                    if (($dirty & 896) != 256 || (($dirty & 512) != 0 && $composer2.changedInstance(viewModel))) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    invalid$iv5 = z6;
                    Object it$iv5 = $composer2.rememberedValue();
                    if (!invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list4 = groups;
                        Object value$iv5 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$5$1(viewModel);
                        groups = list4;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = function5;
                        function6 = function6;
                        $composer2.updateRememberedValue(value$iv5);
                        obj5 = value$iv5;
                    } else {
                        obj5 = it$iv5;
                    }
                    function7 = (KFunction) obj5;
                    if (($dirty & 896) != 256 || (($dirty & 512) != 0 && $composer2.changedInstance(viewModel))) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    invalid$iv6 = z7;
                    Object it$iv6 = $composer2.rememberedValue();
                    if (!invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list5 = groups;
                        Object value$iv6 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$6$1(viewModel);
                        groups = list5;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = function5;
                        function6 = function6;
                        function7 = function7;
                        $composer2.updateRememberedValue(value$iv6);
                        obj6 = value$iv6;
                    } else {
                        obj6 = it$iv6;
                    }
                    function8 = (KFunction) obj6;
                    if (($dirty & 896) != 256 || (($dirty & 512) != 0 && $composer2.changedInstance(viewModel))) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    invalid$iv7 = z8;
                    Object it$iv7 = $composer2.rememberedValue();
                    if (!invalid$iv7 || it$iv7 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list6 = groups;
                        Object value$iv7 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$7$1(viewModel);
                        groups = list6;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = function5;
                        function6 = function6;
                        function7 = function7;
                        function8 = function8;
                        $composer2.updateRememberedValue(value$iv7);
                        obj7 = value$iv7;
                    } else {
                        obj7 = it$iv7;
                    }
                    function9 = (KFunction) obj7;
                    if (($dirty & 896) != 256 || (($dirty & 512) != 0 && $composer2.changedInstance(viewModel))) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    invalid$iv8 = z9;
                    Object it$iv8 = $composer2.rememberedValue();
                    if (!invalid$iv8 || it$iv8 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list7 = groups;
                        Object value$iv8 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$8$1(viewModel);
                        groups = list7;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = function5;
                        function6 = function6;
                        function7 = function7;
                        function8 = function8;
                        function9 = function9;
                        $composer2.updateRememberedValue(value$iv8);
                        obj8 = value$iv8;
                    } else {
                        obj8 = it$iv8;
                    }
                    function10 = (KFunction) obj8;
                    if (($dirty & 896) != 256 || (($dirty & 512) != 0 && $composer2.changedInstance(viewModel))) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    invalid$iv9 = z10;
                    Object it$iv9 = $composer2.rememberedValue();
                    if (!invalid$iv9 || it$iv9 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list8 = groups;
                        Object value$iv9 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$9$1(viewModel);
                        groups = list8;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = function5;
                        function6 = function6;
                        function7 = function7;
                        function8 = function8;
                        function9 = function9;
                        function10 = function10;
                        $composer2.updateRememberedValue(value$iv9);
                        obj9 = value$iv9;
                    } else {
                        obj9 = it$iv9;
                    }
                    function11 = (KFunction) obj9;
                    if (($dirty & 896) != 256 || (($dirty & 512) != 0 && $composer2.changedInstance(viewModel))) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    invalid$iv10 = z11;
                    Object it$iv10 = $composer2.rememberedValue();
                    if (!invalid$iv10 || it$iv10 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list9 = groups;
                        Object value$iv10 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$10$1(viewModel);
                        groups = list9;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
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
                        $composer2.updateRememberedValue(value$iv10);
                        obj10 = value$iv10;
                    } else {
                        obj10 = it$iv10;
                    }
                    function12 = (KFunction) obj10;
                    if (($dirty & 896) != 256 || (($dirty & 512) != 0 && $composer2.changedInstance(viewModel))) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    invalid$iv11 = z12;
                    Object it$iv11 = $composer2.rememberedValue();
                    if (!invalid$iv11 || it$iv11 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list10 = groups;
                        Object value$iv11 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$11$1(viewModel);
                        groups = list10;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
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
                        function12 = function12;
                        $composer2.updateRememberedValue(value$iv11);
                        obj11 = value$iv11;
                    } else {
                        obj11 = it$iv11;
                    }
                    function13 = (KFunction) obj11;
                    if (($dirty & 896) != 256 || (($dirty & 512) != 0 && $composer2.changedInstance(viewModel))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    invalid$iv12 = z13;
                    Object it$iv12 = $composer2.rememberedValue();
                    if (!invalid$iv12 || it$iv12 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list11 = groups;
                        Object value$iv12 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$12$1(viewModel);
                        groups = list11;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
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
                        function12 = function12;
                        function13 = function13;
                        $composer2.updateRememberedValue(value$iv12);
                        obj12 = value$iv12;
                    } else {
                        obj12 = it$iv12;
                    }
                    function14 = (KFunction) obj12;
                    if (($dirty & 896) != 256 || (($dirty & 512) != 0 && $composer2.changedInstance(viewModel))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    invalid$iv13 = z14;
                    Object it$iv13 = $composer2.rememberedValue();
                    if (!invalid$iv13 || it$iv13 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list12 = groups;
                        Object value$iv13 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$13$1(viewModel);
                        groups = list12;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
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
                        function12 = function12;
                        function13 = function13;
                        function14 = function14;
                        $composer2.updateRememberedValue(value$iv13);
                        obj13 = value$iv13;
                    } else {
                        obj13 = it$iv13;
                    }
                    DownloadsListContent(groups, selectedFilter, completedCount, activeCount, totalUsedBytes, availableFreeBytes, watchedDownloadIds, collapsedAnimeIds, collapsedLanguageKeys, zIsSelectionMode, selectedDownloadIds, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, (KFunction) obj13, SharedDownloadsScreen$lambda$0(uiState$delegate).isDeletingSelection(), $composer2, 0, 57344 & ($dirty << 9), 0);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                $composer2.endNode();
                if (SharedDownloadsScreen$lambda$0(uiState$delegate).getErrorMessage() != null) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                AnimatedVisibilityKt.AnimatedVisibility(z15, $this$SharedDownloadsScreen_u24lambda_u241.align(Modifier.Companion, Alignment.Companion.getBottomCenter()), EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(842609778, true, (v2, v3, v4) -> {
                    return SharedDownloadsScreen$lambda$1$1(r7, r8, v2, v3, v4);
                }, $composer2, 54), $composer2, 200064, 16);
                $composer2.endNode();
                if (SharedDownloadsScreen$lambda$0(uiState$delegate).getShowLowSpaceWarning()) {
                    $composer2.startReplaceGroup(-1799876489);
                    if (($dirty & 896) != 256 || (($dirty & 512) != 0 && $composer2.changedInstance(viewModel))) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    invalid$iv15 = z17;
                    Object it$iv14 = $composer2.rememberedValue();
                    if (!invalid$iv15 || it$iv14 == Composer.Companion.getEmpty()) {
                        Object value$iv14 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$2$1(viewModel);
                        $composer2.updateRememberedValue(value$iv14);
                        obj15 = value$iv14;
                    } else {
                        obj15 = it$iv14;
                    }
                    Function0 function15 = (KFunction) obj15;
                    long j = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU();
                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1650207143, true, (v1, v2) -> {
                        return SharedDownloadsScreen$lambda$3(r3, v1, v2);
                    }, $composer2, 54);
                    ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt2 = ComposableSingletons$DownloadsScreenKt.INSTANCE;
                    Function2<Composer, Integer, Unit> function16 = ComposableSingletons$DownloadsScreenKt.f29lambda$1355989469;
                    ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt3 = ComposableSingletons$DownloadsScreenKt.INSTANCE;
                    AlertDialog_skikoKt.AlertDialog-Oix01E0(function15, function2RememberComposableLambda, (Modifier) null, (Function2) null, (Function2) null, function16, ComposableSingletons$DownloadsScreenKt.f30lambda$2107538622, (Shape) null, j, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1769520, 0, 16028);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1799141138);
                    $composer2.endReplaceGroup();
                }
                if (SharedDownloadsScreen$lambda$0(uiState$delegate).getShowDeleteSelectionConfirmation()) {
                    $composer2.startReplaceGroup(-1799044852);
                    if (($dirty & 896) != 256 || (($dirty & 512) != 0 && $composer2.changedInstance(viewModel))) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    invalid$iv14 = z16;
                    Object it$iv15 = $composer2.rememberedValue();
                    if (!invalid$iv14 || it$iv15 == Composer.Companion.getEmpty()) {
                        Object value$iv15 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$4$1(viewModel);
                        $composer2.updateRememberedValue(value$iv15);
                        obj14 = value$iv15;
                    } else {
                        obj14 = it$iv15;
                    }
                    Function0 function17 = (KFunction) obj14;
                    long j2 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU();
                    Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(884302878, true, (v1, v2) -> {
                        return SharedDownloadsScreen$lambda$5(r3, v1, v2);
                    }, $composer2, 54);
                    Function2 function2RememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-484157732, true, (v1, v2) -> {
                        return SharedDownloadsScreen$lambda$6(r5, v1, v2);
                    }, $composer2, 54);
                    ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt4 = ComposableSingletons$DownloadsScreenKt.INSTANCE;
                    AlertDialog_skikoKt.AlertDialog-Oix01E0(function17, function2RememberComposableLambda2, (Modifier) null, function2RememberComposableLambda3, (Function2) null, ComposableSingletons$DownloadsScreenKt.f32lambda$1852618342, ComposableLambdaKt.rememberComposableLambda(1758118649, true, (v1, v2) -> {
                        return SharedDownloadsScreen$lambda$7(r8, v1, v2);
                    }, $composer2, 54), (Shape) null, j2, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772592, 0, 16020);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1797929906);
                    $composer2.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function1<? super DownloadedEpisode, Unit> function18 = function1;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return SharedDownloadsScreen$lambda$8(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if (($changed & 384) == 0) {
            int i6 = $dirty;
            if (($changed & 512) == 0) {
                zChangedInstance = $composer2.changed(viewModel);
            } else {
                zChangedInstance = $composer2.changedInstance(viewModel);
            }
            if (zChangedInstance) {
                i4 = 256;
            } else {
                i4 = 128;
            }
            $dirty = i6 | i4;
        }
        if (($dirty & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 2) != 0) {
                function1 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-899537004, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.SharedDownloadsScreen (DownloadsScreen.kt:114)");
            }
            uiState$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            Modifier modifier$iv5 = BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279045389L)), Color.box-impl(ColorKt.Color(4279894016L)), Color.box-impl(ColorKt.Color(4279045389L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope $this$SharedDownloadsScreen_u24lambda_u242 = BoxScopeInstance.INSTANCE;
            Modifier modifier$iv6 = WindowInsetsPadding_skikoKt.systemBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null));
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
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
            ColumnScope $this$SharedDownloadsScreen_u24lambda_u241_u241 = ColumnScopeInstance.INSTANCE;
            Modifier modifier$iv7 = PaddingKt.padding-VpY3zN4$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56.0f)), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv2, $composer2, 48);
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
            RowScope $this$SharedDownloadsScreen_u24lambda_u241_u240_u242 = RowScopeInstance.INSTANCE;
            ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt5 = ComposableSingletons$DownloadsScreenKt.INSTANCE;
            IconButtonKt.IconButton(function0, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$DownloadsScreenKt.lambda$1748406290, $composer2, 1572864 | (14 & $dirty), 62);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getDownloads_title(Res.string.INSTANCE), $composer2, 0), RowScope.weight$default($this$SharedDownloadsScreen_u24lambda_u241_u240_u242, Modifier.Companion, 1.0f, false, 2, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleLarge(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer2, 384, 0, 131064);
            $composer2.endNode();
            Modifier modifier$iv8 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$SharedDownloadsScreen_u24lambda_u241_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
            MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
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
            Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
            $this$SharedDownloadsScreen_u24lambda_u241_u240_u241 = BoxScopeInstance.INSTANCE;
            if (SharedDownloadsScreen$lambda$0(uiState$delegate).isLoading()) {
                $composer2.startReplaceGroup(-626582539);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8($this$SharedDownloadsScreen_u24lambda_u241_u240_u241.align(Modifier.Companion, Alignment.Companion.getCenter()), com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0.0f, 0L, 0, 0.0f, $composer2, 0, 60);
                $composer2.endReplaceGroup();
            } else if (SharedDownloadsScreen$lambda$0(uiState$delegate).getDownloads().isEmpty()) {
                $composer2.startReplaceGroup(-626312901);
                if (SharedDownloadsScreen$lambda$0(uiState$delegate).getShowVipNotice()) {
                    $composer2.startReplaceGroup(-626266277);
                    VipDiscordNoticeKt.VipDownloadsNotice(PaddingKt.padding-3ABfNKs(SizeKt.widthIn-VpY3zN4$default($this$SharedDownloadsScreen_u24lambda_u241_u240_u241.align(Modifier.Companion, Alignment.Companion.getCenter()), 0.0f, Dp.constructor-impl(480.0f), 1, (Object) null), Dp.constructor-impl(20.0f)), $composer2, 0, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-626117539);
                    EmptyDownloadsContent($this$SharedDownloadsScreen_u24lambda_u241_u240_u241.align(Modifier.Companion, Alignment.Companion.getCenter()), $composer2, 0, 0);
                    $composer2.endReplaceGroup();
                }
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-625896416);
                groups = SharedDownloadsScreen$lambda$0(uiState$delegate).getGroups();
                selectedFilter = SharedDownloadsScreen$lambda$0(uiState$delegate).getSelectedFilter();
                completedCount = SharedDownloadsScreen$lambda$0(uiState$delegate).getCompletedCount();
                activeCount = SharedDownloadsScreen$lambda$0(uiState$delegate).getActiveCount();
                totalUsedBytes = SharedDownloadsScreen$lambda$0(uiState$delegate).getTotalUsedBytes();
                availableFreeBytes = SharedDownloadsScreen$lambda$0(uiState$delegate).getAvailableFreeBytes();
                watchedDownloadIds = SharedDownloadsScreen$lambda$0(uiState$delegate).getWatchedDownloadIds();
                collapsedAnimeIds = SharedDownloadsScreen$lambda$0(uiState$delegate).getCollapsedAnimeIds();
                collapsedLanguageKeys = SharedDownloadsScreen$lambda$0(uiState$delegate).getCollapsedLanguageKeys();
                zIsSelectionMode = SharedDownloadsScreen$lambda$0(uiState$delegate).isSelectionMode();
                selectedDownloadIds = SharedDownloadsScreen$lambda$0(uiState$delegate).getSelectedDownloadIds();
                if (($dirty & 896) != 256) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                invalid$iv = z2;
                Object it$iv16 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv16 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$1$1(viewModel);
                    groups = groups;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    $composer2.updateRememberedValue(value$iv16);
                    obj = value$iv16;
                } else {
                    Object value$iv17 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$1$1(viewModel);
                    groups = groups;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    $composer2.updateRememberedValue(value$iv17);
                    obj = value$iv17;
                }
                function2 = (KFunction) obj;
                if (($dirty & 896) != 256) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                invalid$iv2 = z3;
                Object it$iv17 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list13 = groups;
                    Object value$iv18 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$2$1(viewModel);
                    groups = list13;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function2 = function2;
                    $composer2.updateRememberedValue(value$iv18);
                    obj2 = value$iv18;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list14 = groups;
                    Object value$iv19 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$2$1(viewModel);
                    groups = list14;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function2 = function2;
                    $composer2.updateRememberedValue(value$iv19);
                    obj2 = value$iv19;
                }
                function3 = (KFunction) obj2;
                if (($dirty & 896) != 256) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                invalid$iv3 = z4;
                Object it$iv18 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list15 = groups;
                    Object value$iv20 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$3$1(viewModel);
                    groups = list15;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function2 = function2;
                    function3 = function3;
                    $composer2.updateRememberedValue(value$iv20);
                    obj3 = value$iv20;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list16 = groups;
                    Object value$iv21 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$3$1(viewModel);
                    groups = list16;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function2 = function2;
                    function3 = function3;
                    $composer2.updateRememberedValue(value$iv21);
                    obj3 = value$iv21;
                }
                function4 = (KFunction) obj3;
                function5 = function1;
                if (($dirty & 896) != 256) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                invalid$iv4 = z5;
                Object it$iv19 = $composer2.rememberedValue();
                if (invalid$iv4) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list17 = groups;
                    Object value$iv22 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$4$1(viewModel);
                    groups = list17;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    $composer2.updateRememberedValue(value$iv22);
                    obj4 = value$iv22;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list18 = groups;
                    Object value$iv23 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$4$1(viewModel);
                    groups = list18;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    $composer2.updateRememberedValue(value$iv23);
                    obj4 = value$iv23;
                }
                function6 = (KFunction) obj4;
                if (($dirty & 896) != 256) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                invalid$iv5 = z6;
                Object it$iv20 = $composer2.rememberedValue();
                if (invalid$iv5) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list19 = groups;
                    Object value$iv24 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$5$1(viewModel);
                    groups = list19;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    $composer2.updateRememberedValue(value$iv24);
                    obj5 = value$iv24;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list110 = groups;
                    Object value$iv25 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$5$1(viewModel);
                    groups = list110;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    $composer2.updateRememberedValue(value$iv25);
                    obj5 = value$iv25;
                }
                function7 = (KFunction) obj5;
                if (($dirty & 896) != 256) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                invalid$iv6 = z7;
                Object it$iv21 = $composer2.rememberedValue();
                if (invalid$iv6) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list20 = groups;
                    Object value$iv26 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$6$1(viewModel);
                    groups = list20;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    $composer2.updateRememberedValue(value$iv26);
                    obj6 = value$iv26;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list21 = groups;
                    Object value$iv27 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$6$1(viewModel);
                    groups = list21;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    $composer2.updateRememberedValue(value$iv27);
                    obj6 = value$iv27;
                }
                function8 = (KFunction) obj6;
                if (($dirty & 896) != 256) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                invalid$iv7 = z8;
                Object it$iv22 = $composer2.rememberedValue();
                if (invalid$iv7) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list22 = groups;
                    Object value$iv28 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$7$1(viewModel);
                    groups = list22;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    $composer2.updateRememberedValue(value$iv28);
                    obj7 = value$iv28;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list23 = groups;
                    Object value$iv29 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$7$1(viewModel);
                    groups = list23;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    $composer2.updateRememberedValue(value$iv29);
                    obj7 = value$iv29;
                }
                function9 = (KFunction) obj7;
                if (($dirty & 896) != 256) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                invalid$iv8 = z9;
                Object it$iv23 = $composer2.rememberedValue();
                if (invalid$iv8) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list24 = groups;
                    Object value$iv30 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$8$1(viewModel);
                    groups = list24;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    function9 = function9;
                    $composer2.updateRememberedValue(value$iv30);
                    obj8 = value$iv30;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list25 = groups;
                    Object value$iv31 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$8$1(viewModel);
                    groups = list25;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    function9 = function9;
                    $composer2.updateRememberedValue(value$iv31);
                    obj8 = value$iv31;
                }
                function10 = (KFunction) obj8;
                if (($dirty & 896) != 256) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                invalid$iv9 = z10;
                Object it$iv24 = $composer2.rememberedValue();
                if (invalid$iv9) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list26 = groups;
                    Object value$iv32 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$9$1(viewModel);
                    groups = list26;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    function9 = function9;
                    function10 = function10;
                    $composer2.updateRememberedValue(value$iv32);
                    obj9 = value$iv32;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list27 = groups;
                    Object value$iv33 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$9$1(viewModel);
                    groups = list27;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    function9 = function9;
                    function10 = function10;
                    $composer2.updateRememberedValue(value$iv33);
                    obj9 = value$iv33;
                }
                function11 = (KFunction) obj9;
                if (($dirty & 896) != 256) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                invalid$iv10 = z11;
                Object it$iv110 = $composer2.rememberedValue();
                if (invalid$iv10) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list28 = groups;
                    Object value$iv110 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$10$1(viewModel);
                    groups = list28;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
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
                    $composer2.updateRememberedValue(value$iv110);
                    obj10 = value$iv110;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list29 = groups;
                    Object value$iv111 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$10$1(viewModel);
                    groups = list29;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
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
                    $composer2.updateRememberedValue(value$iv111);
                    obj10 = value$iv111;
                }
                function12 = (KFunction) obj10;
                if (($dirty & 896) != 256) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                invalid$iv11 = z12;
                Object it$iv111 = $composer2.rememberedValue();
                if (invalid$iv11) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list111 = groups;
                    Object value$iv112 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$11$1(viewModel);
                    groups = list111;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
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
                    function12 = function12;
                    $composer2.updateRememberedValue(value$iv112);
                    obj11 = value$iv112;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list112 = groups;
                    Object value$iv113 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$11$1(viewModel);
                    groups = list112;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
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
                    function12 = function12;
                    $composer2.updateRememberedValue(value$iv113);
                    obj11 = value$iv113;
                }
                function13 = (KFunction) obj11;
                if (($dirty & 896) != 256) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                invalid$iv12 = z13;
                Object it$iv112 = $composer2.rememberedValue();
                if (invalid$iv12) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list113 = groups;
                    Object value$iv114 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$12$1(viewModel);
                    groups = list113;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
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
                    function12 = function12;
                    function13 = function13;
                    $composer2.updateRememberedValue(value$iv114);
                    obj12 = value$iv114;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list114 = groups;
                    Object value$iv115 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$12$1(viewModel);
                    groups = list114;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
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
                    function12 = function12;
                    function13 = function13;
                    $composer2.updateRememberedValue(value$iv115);
                    obj12 = value$iv115;
                }
                function14 = (KFunction) obj12;
                if (($dirty & 896) != 256) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                invalid$iv13 = z14;
                Object it$iv113 = $composer2.rememberedValue();
                if (invalid$iv13) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list115 = groups;
                    Object value$iv116 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$13$1(viewModel);
                    groups = list115;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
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
                    function12 = function12;
                    function13 = function13;
                    function14 = function14;
                    $composer2.updateRememberedValue(value$iv116);
                    obj13 = value$iv116;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list116 = groups;
                    Object value$iv117 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$13$1(viewModel);
                    groups = list116;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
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
                    function12 = function12;
                    function13 = function13;
                    function14 = function14;
                    $composer2.updateRememberedValue(value$iv117);
                    obj13 = value$iv117;
                }
                DownloadsListContent(groups, selectedFilter, completedCount, activeCount, totalUsedBytes, availableFreeBytes, watchedDownloadIds, collapsedAnimeIds, collapsedLanguageKeys, zIsSelectionMode, selectedDownloadIds, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, (KFunction) obj13, SharedDownloadsScreen$lambda$0(uiState$delegate).isDeletingSelection(), $composer2, 0, 57344 & ($dirty << 9), 0);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            $composer2.endNode();
            if (SharedDownloadsScreen$lambda$0(uiState$delegate).getErrorMessage() != null) {
                z15 = true;
            } else {
                z15 = false;
            }
            AnimatedVisibilityKt.AnimatedVisibility(z15, $this$SharedDownloadsScreen_u24lambda_u242.align(Modifier.Companion, Alignment.Companion.getBottomCenter()), EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(842609778, true, (v2, v3, v4) -> {
                return SharedDownloadsScreen$lambda$1$1(r7, r8, v2, v3, v4);
            }, $composer2, 54), $composer2, 200064, 16);
            $composer2.endNode();
            if (SharedDownloadsScreen$lambda$0(uiState$delegate).getShowLowSpaceWarning()) {
                $composer2.startReplaceGroup(-1799876489);
                if (($dirty & 896) != 256) {
                    z17 = true;
                } else {
                    z17 = true;
                }
                invalid$iv15 = z17;
                Object it$iv114 = $composer2.rememberedValue();
                if (invalid$iv15) {
                    Object value$iv118 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$2$1(viewModel);
                    $composer2.updateRememberedValue(value$iv118);
                    obj15 = value$iv118;
                } else {
                    Object value$iv119 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$2$1(viewModel);
                    $composer2.updateRememberedValue(value$iv119);
                    obj15 = value$iv119;
                }
                Function0 function19 = (KFunction) obj15;
                long j3 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU();
                Function2 function2RememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(1650207143, true, (v1, v2) -> {
                    return SharedDownloadsScreen$lambda$3(r3, v1, v2);
                }, $composer2, 54);
                ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt6 = ComposableSingletons$DownloadsScreenKt.INSTANCE;
                Function2<Composer, Integer, Unit> function110 = ComposableSingletons$DownloadsScreenKt.f29lambda$1355989469;
                ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt7 = ComposableSingletons$DownloadsScreenKt.INSTANCE;
                AlertDialog_skikoKt.AlertDialog-Oix01E0(function19, function2RememberComposableLambda4, (Modifier) null, (Function2) null, (Function2) null, function110, ComposableSingletons$DownloadsScreenKt.f30lambda$2107538622, (Shape) null, j3, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1769520, 0, 16028);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1799141138);
                $composer2.endReplaceGroup();
            }
            if (SharedDownloadsScreen$lambda$0(uiState$delegate).getShowDeleteSelectionConfirmation()) {
                $composer2.startReplaceGroup(-1799044852);
                if (($dirty & 896) != 256) {
                    z16 = true;
                } else {
                    z16 = true;
                }
                invalid$iv14 = z16;
                Object it$iv115 = $composer2.rememberedValue();
                if (invalid$iv14) {
                    Object value$iv120 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$4$1(viewModel);
                    $composer2.updateRememberedValue(value$iv120);
                    obj14 = value$iv120;
                } else {
                    Object value$iv121 = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$4$1(viewModel);
                    $composer2.updateRememberedValue(value$iv121);
                    obj14 = value$iv121;
                }
                Function0 function111 = (KFunction) obj14;
                long j4 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU();
                Function2 function2RememberComposableLambda5 = ComposableLambdaKt.rememberComposableLambda(884302878, true, (v1, v2) -> {
                    return SharedDownloadsScreen$lambda$5(r3, v1, v2);
                }, $composer2, 54);
                Function2 function2RememberComposableLambda6 = ComposableLambdaKt.rememberComposableLambda(-484157732, true, (v1, v2) -> {
                    return SharedDownloadsScreen$lambda$6(r5, v1, v2);
                }, $composer2, 54);
                ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt8 = ComposableSingletons$DownloadsScreenKt.INSTANCE;
                AlertDialog_skikoKt.AlertDialog-Oix01E0(function111, function2RememberComposableLambda5, (Modifier) null, function2RememberComposableLambda6, (Function2) null, ComposableSingletons$DownloadsScreenKt.f32lambda$1852618342, ComposableLambdaKt.rememberComposableLambda(1758118649, true, (v1, v2) -> {
                    return SharedDownloadsScreen$lambda$7(r8, v1, v2);
                }, $composer2, 54), (Shape) null, j4, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772592, 0, 16020);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1797929906);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function1<? super DownloadedEpisode, Unit> function112 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return SharedDownloadsScreen$lambda$8(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final DownloadsViewModel.DownloadsUiState SharedDownloadsScreen$lambda$0(State<DownloadsViewModel.DownloadsUiState> state) {
        return (DownloadsViewModel.DownloadsUiState) state.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 842609778, startOffset = 10657, endOffset = 11788)
    @Composable
    private static final Unit SharedDownloadsScreen$lambda$1$1(State $uiState$delegate, DownloadsViewModel $viewModel, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(842609778, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.SharedDownloadsScreen.<anonymous>.<anonymous> (DownloadsScreen.kt:221)");
            }
            String msg = SharedDownloadsScreen$lambda$0($uiState$delegate).getErrorMessage();
            if (msg != null) {
                $composer.startReplaceGroup(-1895879373);
                CardKt.Card(PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f)), (Shape) null, CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, 6).getErrorContainer-0d7_KjU(), 0L, 0L, 0L, $composer, 24576, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-567912638, true, (v2, v3, v4) -> {
                    return SharedDownloadsScreen$lambda$1$1$0$0(r7, r8, v2, v3, v4);
                }, $composer, 54), $composer, 196614, 26);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1895879374);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -567912638, startOffset = 11027, endOffset = 11764)
    @Composable
    private static final Unit SharedDownloadsScreen$lambda$1$1$0$0(String $msg, DownloadsViewModel $viewModel, ColumnScope $this$Card, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-567912638, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.SharedDownloadsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DownloadsScreen.kt:230)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer, 48);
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
            RowScope $this$SharedDownloadsScreen_u24lambda_u241_u241_u240_u240_u240 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk($msg, RowScope.weight$default($this$SharedDownloadsScreen_u24lambda_u241_u241_u240_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnErrorContainer-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), $composer, 0, 0, 131064);
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$1$2$1$1$1$1$1($viewModel);
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt = ComposableSingletons$DownloadsScreenKt.INSTANCE;
            IconButtonKt.IconButton((KFunction) obj, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$DownloadsScreenKt.f27lambda$811640704, $composer, 1572864, 62);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1650207143, startOffset = 12420, endOffset = 12615)
    @Composable
    private static final Unit SharedDownloadsScreen$lambda$3(DownloadsViewModel $viewModel, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1650207143, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.SharedDownloadsScreen.<anonymous> (DownloadsScreen.kt:267)");
            }
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$3$1$1($viewModel);
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt = ComposableSingletons$DownloadsScreenKt.INSTANCE;
            ButtonKt.TextButton((KFunction) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$DownloadsScreenKt.f28lambda$789924150, $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1758118649, startOffset = 13072, endOffset = 13382)
    @Composable
    private static final Unit SharedDownloadsScreen$lambda$7(State $uiState$delegate, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1758118649, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.SharedDownloadsScreen.<anonymous> (DownloadsScreen.kt:285)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getDownloads_delete_selected_message(Res.string.INSTANCE), new Object[]{Integer.valueOf(SharedDownloadsScreen$lambda$0($uiState$delegate).getSelectedDownloadIds().size())}, $composer, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -484157732, startOffset = 13412, endOffset = 13619)
    @Composable
    private static final Unit SharedDownloadsScreen$lambda$6(DownloadsViewModel $viewModel, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-484157732, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.SharedDownloadsScreen.<anonymous> (DownloadsScreen.kt:294)");
            }
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$6$1$1($viewModel);
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt = ComposableSingletons$DownloadsScreenKt.INSTANCE;
            ButtonKt.TextButton((KFunction) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$DownloadsScreenKt.f31lambda$398186689, $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 884302878, startOffset = 13649, endOffset = 13836)
    @Composable
    private static final Unit SharedDownloadsScreen$lambda$5(DownloadsViewModel $viewModel, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(884302878, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.SharedDownloadsScreen.<anonymous> (DownloadsScreen.kt:299)");
            }
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (KFunction) new DownloadsScreenKt$SharedDownloadsScreen$5$1$1($viewModel);
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt = ComposableSingletons$DownloadsScreenKt.INSTANCE;
            ButtonKt.TextButton((KFunction) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$DownloadsScreenKt.lambda$970273921, $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:34:0x022d  */
    /* JADX WARN: Code duplicated, block: B:37:0x023d  */
    /* JADX WARN: Code duplicated, block: B:40:0x024c A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1246213402, startOffset = 13877, endOffset = 14563)
    @Composable
    private static final void EmptyDownloadsContent(Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(-1246213402);
        int $dirty = $changed;
        if ((i & 1) == 0) {
            if (($changed & 6) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 4 : 2;
            }
            if (($dirty & 3) != 2) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 1) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1246213402, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.EmptyDownloadsContent (DownloadsScreen.kt:308)");
                }
                Modifier modifier$iv = PaddingKt.padding-3ABfNKs(modifier, Dp.constructor-impl(32.0f));
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv, $composer2, 48);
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
                StateMascotKt.m928StateMascot6a0pyJM(StateMascotPose.EmptyBox, null, 0.0f, $composer2, 6, 6);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk("Sin descargas", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer2, 390, 0, 131066);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk("Descarga episodios para verlos sin conexión", (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 390, 0, 131066);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                    return EmptyDownloadsContent$lambda$1(r1, r2, r3, v3, v4);
                });
            }
        }
        i2 = $dirty;
        i3 = 6;
        $dirty = i2 | i3;
        if (($dirty & 3) != 2) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 1) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1246213402, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.EmptyDownloadsContent (DownloadsScreen.kt:308)");
            }
            Modifier modifier$iv2 = PaddingKt.padding-3ABfNKs(modifier, Dp.constructor-impl(32.0f));
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv2, $composer2, 48);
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
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            StateMascotKt.m928StateMascot6a0pyJM(StateMascotPose.EmptyBox, null, 0.0f, $composer2, 6, 6);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk("Sin descargas", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer2, 390, 0, 131066);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk("Descarga episodios para verlos sin conexión", (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 390, 0, 131066);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return EmptyDownloadsContent$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -219028020, startOffset = 14585, endOffset = 21051)
    @Composable
    private static final void DownloadsListContent(List<DownloadsViewModel.DownloadAnimeGroup> list, DownloadsViewModel.DownloadFilter selectedFilter, int completedCount, int activeCount, long totalUsedBytes, Long availableFreeBytes, Set<String> set, Set<Integer> set2, Set<DownloadsViewModel.DownloadLanguageKey> set3, boolean isSelectionMode, Set<String> set4, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Function1<? super String, Unit> function3, Function1<? super DownloadedEpisode, Unit> function4, Function1<? super DownloadsViewModel.DownloadFilter, Unit> function5, Function1<? super Integer, Unit> function6, Function2<? super Integer, ? super Integer, Unit> function7, Function1<? super String, Unit> function8, Function1<? super Integer, Unit> function9, Function0<Unit> function0, Function0<Unit> function10, Function0<Unit> function11, Function0<Unit> function12, Function0<Unit> function13, boolean isDeletingSelection, Composer $composer, int $changed, int $changed1, int $changed2) {
        Object obj;
        int i;
        Composer $composer2 = $composer.startRestartGroup(-219028020);
        int $dirty = $changed;
        int $dirty1 = $changed1;
        int $dirty2 = $changed2;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selectedFilter.ordinal()) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(completedCount) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(activeCount) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(totalUsedBytes) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(availableFreeBytes) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= ($changed & 2097152) == 0 ? $composer2.changed(set) : $composer2.changedInstance(set) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= ($changed & 16777216) == 0 ? $composer2.changed(set2) : $composer2.changedInstance(set2) ? 8388608 : 4194304;
        }
        if (($changed & 100663296) == 0) {
            $dirty |= ($changed & 134217728) == 0 ? $composer2.changed(set3) : $composer2.changedInstance(set3) ? 67108864 : 33554432;
        }
        if (($changed & 805306368) == 0) {
            $dirty |= $composer2.changed(isSelectionMode) ? 536870912 : 268435456;
        }
        if (($changed1 & 6) == 0) {
            $dirty1 |= ($changed1 & 8) == 0 ? $composer2.changed(set4) : $composer2.changedInstance(set4) ? 4 : 2;
        }
        if (($changed1 & 48) == 0) {
            $dirty1 |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed1 & 384) == 0) {
            $dirty1 |= $composer2.changedInstance(function2) ? 256 : 128;
        }
        if (($changed1 & 3072) == 0) {
            $dirty1 |= $composer2.changedInstance(function3) ? 2048 : 1024;
        }
        if (($changed1 & 24576) == 0) {
            $dirty1 |= $composer2.changedInstance(function4) ? 16384 : 8192;
        }
        if (($changed1 & 196608) == 0) {
            $dirty1 |= $composer2.changedInstance(function5) ? 131072 : 65536;
        }
        if (($changed1 & 1572864) == 0) {
            $dirty1 |= $composer2.changedInstance(function6) ? 1048576 : 524288;
        }
        if (($changed1 & User32.WS_CAPTION) == 0) {
            $dirty1 |= $composer2.changedInstance(function7) ? 8388608 : 4194304;
        }
        if (($changed1 & 100663296) == 0) {
            $dirty1 |= $composer2.changedInstance(function8) ? 67108864 : 33554432;
        }
        if (($changed1 & 805306368) == 0) {
            $dirty1 |= $composer2.changedInstance(function9) ? 536870912 : 268435456;
        }
        if (($changed2 & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (($changed2 & 48) == 0) {
            $dirty2 |= $composer2.changedInstance(function10) ? 32 : 16;
        }
        if (($changed2 & 384) == 0) {
            $dirty2 |= $composer2.changedInstance(function11) ? 256 : 128;
        }
        if (($changed2 & 3072) == 0) {
            $dirty2 |= $composer2.changedInstance(function12) ? 2048 : 1024;
        }
        if (($changed2 & 24576) == 0) {
            $dirty2 |= $composer2.changedInstance(function13) ? 16384 : 8192;
        }
        if (($changed2 & 196608) == 0) {
            $dirty2 |= $composer2.changed(isDeletingSelection) ? 131072 : 65536;
        }
        if (!$composer2.shouldExecute((($dirty & 306783379) == 306783378 && ($dirty1 & 306783379) == 306783378 && ($dirty2 & 74899) == 74898) ? false : true, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-219028020, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsListContent (DownloadsScreen.kt:357)");
            }
            LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
            int i2 = 0;
            for (Object obj2 : list) {
                int i3 = i2;
                DownloadsViewModel.DownloadAnimeGroup animeGroup = (DownloadsViewModel.DownloadAnimeGroup) obj2;
                int i4 = 1;
                if (set2.contains(Integer.valueOf(animeGroup.getAnimeId()))) {
                    i = 0;
                } else {
                    int size = 0;
                    for (Object obj3 : animeGroup.getLanguages()) {
                        int i5 = size;
                        DownloadsViewModel.DownloadLanguageGroup languageGroup = (DownloadsViewModel.DownloadLanguageGroup) obj3;
                        DownloadsViewModel.DownloadLanguageKey key = new DownloadsViewModel.DownloadLanguageKey(animeGroup.getAnimeId(), languageGroup.getLanguage());
                        size = i5 + 1 + (set3.contains(key) ? 0 : languageGroup.getEpisodes().size());
                    }
                    i4 = 1;
                    i = size;
                }
                i2 = i3 + i4 + i;
            }
            int visibleItemCount = i2;
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getTopCenter();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            Modifier modifierDesktopKeyboardScroll$default$73df9cb3 = DesktopKeyboardScrollKt.desktopKeyboardScroll$default$73df9cb3(SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), listState, visibleItemCount + 8, false, false, 12);
            LazyListState lazyListState = listState;
            PaddingValues paddingValues = null;
            boolean z = false;
            Arrangement.Vertical vertical = null;
            Alignment.Horizontal horizontal = null;
            FlingBehavior flingBehavior = null;
            boolean z2 = false;
            OverscrollEffect overscrollEffect = null;
            LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
            boolean invalid$iv = (($dirty & 896) == 256) | (($dirty & 7168) == 2048) | (($dirty & 57344) == 16384) | (($dirty & 458752) == 131072) | (($dirty & 112) == 32) | (($dirty1 & 458752) == 131072) | (($dirty & 1879048192) == 536870912) | (($dirty1 & 14) == 4 || (($dirty1 & 8) != 0 && $composer2.changedInstance(set4))) | (($dirty & 3670016) == 1048576 || (($dirty & 2097152) != 0 && $composer2.changedInstance(set))) | (($dirty2 & 458752) == 131072) | (($dirty2 & 112) == 32) | (($dirty2 & 896) == 256) | (($dirty2 & 14) == 4) | (($dirty2 & 7168) == 2048) | (($dirty2 & 57344) == 16384) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(list))) | (($dirty & 29360128) == 8388608 || (($dirty & 16777216) != 0 && $composer2.changedInstance(set2))) | (($dirty1 & 3670016) == 1048576) | (($dirty1 & 1879048192) == 536870912) | (($dirty & 234881024) == 67108864 || (($dirty & 134217728) != 0 && $composer2.changedInstance(set3))) | (($dirty1 & 29360128) == 8388608) | (($dirty1 & 234881024) == 67108864) | (($dirty1 & 112) == 32) | (($dirty1 & 896) == 256) | (($dirty1 & 7168) == 2048) | (($dirty1 & 57344) == 16384);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v26) -> {
                    return DownloadsListContent$lambda$1$0$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, v26);
                };
                modifierDesktopKeyboardScroll$default$73df9cb3 = modifierDesktopKeyboardScroll$default$73df9cb3;
                lazyListState = lazyListState;
                paddingValues = null;
                z = false;
                vertical = null;
                horizontal = null;
                flingBehavior = null;
                z2 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            LazyDslKt.LazyColumn(modifierDesktopKeyboardScroll$default$73df9cb3, lazyListState, paddingValues, z, vertical, horizontal, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 0, 0, 1020);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v29, v30) -> {
                return DownloadsListContent$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, v29, v30);
            });
        }
    }

    private static final Unit DownloadsListContent$lambda$1$0$0(List $groups, int $completedCount, int $activeCount, long $totalUsedBytes, Long $availableFreeBytes, DownloadsViewModel.DownloadFilter $selectedFilter, Function1 $onFilterSelected, final boolean $isSelectionMode, final Set $selectedDownloadIds, final Set $watchedDownloadIds, boolean $isDeletingSelection, Function0 $onSelectAllDownloads, Function0 $onSelectWatchedDownloads, Function0 $onEnterSelectionMode, Function0 $onDeleteSelected, Function0 $onCancelSelection, Set $collapsedAnimeIds, Function1 $onToggleAnime, Function1 $onToggleAnimeSelection, Set $collapsedLanguageKeys, Function2 $onToggleLanguage, final Function1 $onToggleDownloadSelection, final Function1 $onPause, final Function1 $onResume, final Function1 $onDelete, final Function1 $onPlay, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-1369244181, true, (v4, v5, v6) -> {
            return DownloadsListContent$lambda$1$0$0$0(r5, r6, r7, r8, v4, v5, v6);
        }), 3, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "filters", (Object) null, ComposableLambdaKt.composableLambdaInstance(-114674284, true, (v2, v3, v4) -> {
            return DownloadsListContent$lambda$1$0$0$1(r5, r6, v2, v3, v4);
        }), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "selection_actions", (Object) null, ComposableLambdaKt.composableLambdaInstance(-1360582221, true, (v9, v10, v11) -> {
            return DownloadsListContent$lambda$1$0$0$2(r5, r6, r7, r8, r9, r10, r11, r12, r13, v9, v10, v11);
        }), 2, (Object) null);
        if ($groups.isEmpty()) {
            ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt = ComposableSingletons$DownloadsScreenKt.INSTANCE;
            LazyListScope.item$default($this$LazyColumn, "empty_filter", (Object) null, ComposableSingletons$DownloadsScreenKt.f33lambda$474963984, 2, (Object) null);
        }
        Iterator it = $groups.iterator();
        while (it.hasNext()) {
            DownloadsViewModel.DownloadAnimeGroup animeGroup = (DownloadsViewModel.DownloadAnimeGroup) it.next();
            boolean animeExpanded = !$collapsedAnimeIds.contains(Integer.valueOf(animeGroup.getAnimeId()));
            LazyListScope.item$default($this$LazyColumn, "anime_" + animeGroup.getAnimeId(), (Object) null, ComposableLambdaKt.composableLambdaInstance(-1035478277, true, (v6, v7, v8) -> {
                return DownloadsListContent$lambda$1$0$0$3$0(r5, r6, r7, r8, r9, r10, v6, v7, v8);
            }), 2, (Object) null);
            if (animeExpanded) {
                for (DownloadsViewModel.DownloadLanguageGroup languageGroup : animeGroup.getLanguages()) {
                    DownloadsViewModel.DownloadLanguageKey languageKey = new DownloadsViewModel.DownloadLanguageKey(animeGroup.getAnimeId(), languageGroup.getLanguage());
                    boolean languageExpanded = !$collapsedLanguageKeys.contains(languageKey);
                    LazyListScope.item$default($this$LazyColumn, "language_" + animeGroup.getAnimeId() + "_" + languageGroup.getLanguage(), (Object) null, ComposableLambdaKt.composableLambdaInstance(-399940514, true, (v4, v5, v6) -> {
                        return DownloadsListContent$lambda$1$0$0$3$1$0(r5, r6, r7, r8, v4, v5, v6);
                    }), 2, (Object) null);
                    if (languageExpanded) {
                        final List<DownloadedEpisode> episodes = languageGroup.getEpisodes();
                        final Function1 key$iv = DownloadsScreenKt::DownloadsListContent$lambda$1$0$0$3$1$1;
                        final Function1 contentType$iv = new Function1() { // from class: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsScreenKt$DownloadsListContent$lambda$1$0$0$3$1$$inlined$items$default$1
                            private static Void invoke$177114cc() {
                                return null;
                            }

                            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                return null;
                            }
                        };
                        $this$LazyColumn.items(episodes.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsScreenKt$DownloadsListContent$lambda$1$0$0$3$1$$inlined$items$default$2
                            private Object invoke(int index) {
                                return key$iv.invoke(episodes.get(index));
                            }

                            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                return key$iv.invoke(episodes.get(((Number) p1).intValue()));
                            }
                        } : null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsScreenKt$DownloadsListContent$lambda$1$0$0$3$1$$inlined$items$default$3
                            private Object invoke(int index) {
                                return contentType$iv.invoke(episodes.get(index));
                            }

                            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                return contentType$iv.invoke(episodes.get(((Number) p1).intValue()));
                            }
                        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsScreenKt$DownloadsListContent$lambda$1$0$0$3$1$$inlined$items$default$4
                            @FunctionKeyMeta(key = 802480018, startOffset = 8961, endOffset = 8999)
                            @Composable
                            private void invoke(LazyItemScope $this$items, int it2, Composer $composer, int $changed) {
                                Object obj;
                                Object obj2;
                                Object obj3;
                                Object obj4;
                                Object obj5;
                                Function0 function0;
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                                }
                                if (($changed & 48) == 0) {
                                    $dirty |= $composer.changed(it2) ? 32 : 16;
                                }
                                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                                    $composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                                }
                                int $changed2 = 14 & $dirty;
                                DownloadedEpisode download = (DownloadedEpisode) episodes.get(it2);
                                $composer.startReplaceGroup(711373894);
                                DownloadedEpisode downloadedEpisode = download;
                                boolean zContains = $watchedDownloadIds.contains(download.getId());
                                boolean z = $isSelectionMode;
                                boolean zContains2 = $selectedDownloadIds.contains(download.getId());
                                boolean invalid$iv = $composer.changed($onToggleDownloadSelection) | (((($changed2 & 112) ^ 48) > 32 && $composer.changedInstance(download)) || ($changed2 & 48) == 32);
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                    Object value$iv = (Function0) new DownloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$1$1($onToggleDownloadSelection, download);
                                    downloadedEpisode = downloadedEpisode;
                                    zContains = zContains;
                                    z = z;
                                    zContains2 = zContains2;
                                    $composer.updateRememberedValue(value$iv);
                                    obj = value$iv;
                                } else {
                                    obj = it$iv;
                                }
                                Function0 function1 = (Function0) obj;
                                boolean invalid$iv2 = $composer.changed($onPause) | (((($changed2 & 112) ^ 48) > 32 && $composer.changedInstance(download)) || ($changed2 & 48) == 32);
                                Object it$iv2 = $composer.rememberedValue();
                                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                                    DownloadedEpisode downloadedEpisode2 = downloadedEpisode;
                                    Object value$iv2 = (Function0) new DownloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$2$1($onPause, download);
                                    downloadedEpisode = downloadedEpisode2;
                                    zContains = zContains;
                                    z = z;
                                    zContains2 = zContains2;
                                    function1 = function1;
                                    $composer.updateRememberedValue(value$iv2);
                                    obj2 = value$iv2;
                                } else {
                                    obj2 = it$iv2;
                                }
                                Function0 function2 = (Function0) obj2;
                                boolean invalid$iv3 = $composer.changed($onResume) | (((($changed2 & 112) ^ 48) > 32 && $composer.changedInstance(download)) || ($changed2 & 48) == 32);
                                Object it$iv3 = $composer.rememberedValue();
                                if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                                    DownloadedEpisode downloadedEpisode3 = downloadedEpisode;
                                    Object value$iv3 = (Function0) new DownloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$3$1($onResume, download);
                                    downloadedEpisode = downloadedEpisode3;
                                    zContains = zContains;
                                    z = z;
                                    zContains2 = zContains2;
                                    function1 = function1;
                                    function2 = function2;
                                    $composer.updateRememberedValue(value$iv3);
                                    obj3 = value$iv3;
                                } else {
                                    obj3 = it$iv3;
                                }
                                Function0 function3 = (Function0) obj3;
                                boolean invalid$iv4 = $composer.changed($onDelete) | (((($changed2 & 112) ^ 48) > 32 && $composer.changedInstance(download)) || ($changed2 & 48) == 32);
                                Object it$iv4 = $composer.rememberedValue();
                                if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                                    DownloadedEpisode downloadedEpisode4 = downloadedEpisode;
                                    Object value$iv4 = (Function0) new DownloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$4$1($onDelete, download);
                                    downloadedEpisode = downloadedEpisode4;
                                    zContains = zContains;
                                    z = z;
                                    zContains2 = zContains2;
                                    function1 = function1;
                                    function2 = function2;
                                    function3 = function3;
                                    $composer.updateRememberedValue(value$iv4);
                                    obj4 = value$iv4;
                                } else {
                                    obj4 = it$iv4;
                                }
                                Function0 function4 = (Function0) obj4;
                                if ($onPlay == null) {
                                    $composer.startReplaceGroup(712106050);
                                    $composer.endReplaceGroup();
                                    function0 = null;
                                } else {
                                    $composer.startReplaceGroup(712106051);
                                    Function1 it3 = $onPlay;
                                    Function0 function5 = function3;
                                    Function0 function6 = function2;
                                    Function0 function7 = function1;
                                    boolean z2 = zContains2;
                                    boolean z3 = z;
                                    boolean z4 = zContains;
                                    DownloadedEpisode downloadedEpisode5 = downloadedEpisode;
                                    boolean invalid$iv5 = $composer.changed(it3) | (((($changed2 & 112) ^ 48) > 32 && $composer.changedInstance(download)) || ($changed2 & 48) == 32);
                                    Object it$iv5 = $composer.rememberedValue();
                                    if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                                        Object value$iv5 = (Function0) new DownloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$5$1$1(it3, download);
                                        $composer.updateRememberedValue(value$iv5);
                                        obj5 = value$iv5;
                                    } else {
                                        obj5 = it$iv5;
                                    }
                                    Function0 function8 = (Function0) obj5;
                                    downloadedEpisode = downloadedEpisode5;
                                    zContains = z4;
                                    z = z3;
                                    zContains2 = z2;
                                    function1 = function7;
                                    function2 = function6;
                                    function3 = function5;
                                    function4 = function4;
                                    $composer.endReplaceGroup();
                                    function0 = function8;
                                }
                                DownloadsScreenKt.DownloadItemCard(downloadedEpisode, zContains, z, zContains2, function1, function2, function3, function4, function0, $composer, DownloadedEpisode.$stable | (14 & ($changed2 >> 3)), 0);
                                $composer.endReplaceGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            }

                            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                                Object obj;
                                Object obj2;
                                Object obj3;
                                Object obj4;
                                Object obj5;
                                Function0 function0;
                                LazyItemScope lazyItemScope = (LazyItemScope) p1;
                                int iIntValue = ((Number) p2).intValue();
                                Composer composer = (Composer) p3;
                                int iIntValue2 = ((Number) p4).intValue();
                                int i = iIntValue2;
                                if ((iIntValue2 & 6) == 0) {
                                    i |= composer.changed(lazyItemScope) ? 4 : 2;
                                }
                                if ((iIntValue2 & 48) == 0) {
                                    i |= composer.changed(iIntValue) ? 32 : 16;
                                }
                                if (composer.shouldExecute((i & 147) != 146, i & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(802480018, i, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                                    }
                                    Object obj6 = episodes.get(iIntValue);
                                    int i2 = 14 & i;
                                    DownloadedEpisode downloadedEpisode = (DownloadedEpisode) obj6;
                                    composer.startReplaceGroup(711373894);
                                    DownloadedEpisode downloadedEpisode2 = downloadedEpisode;
                                    boolean zContains = $watchedDownloadIds.contains(downloadedEpisode.getId());
                                    boolean z = $isSelectionMode;
                                    boolean zContains2 = $selectedDownloadIds.contains(downloadedEpisode.getId());
                                    boolean zChanged = composer.changed($onToggleDownloadSelection) | ((((i2 & 112) ^ 48) > 32 && composer.changedInstance(downloadedEpisode)) || (i2 & 48) == 32);
                                    Object objRememberedValue = composer.rememberedValue();
                                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                                        DownloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$1$1 downloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$1$1 = new DownloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$1$1($onToggleDownloadSelection, downloadedEpisode);
                                        downloadedEpisode2 = downloadedEpisode2;
                                        zContains = zContains;
                                        z = z;
                                        zContains2 = zContains2;
                                        composer.updateRememberedValue(downloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$1$1);
                                        obj = downloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$1$1;
                                    } else {
                                        obj = objRememberedValue;
                                    }
                                    Function0 function1 = (Function0) obj;
                                    boolean zChanged2 = composer.changed($onPause) | ((((i2 & 112) ^ 48) > 32 && composer.changedInstance(downloadedEpisode)) || (i2 & 48) == 32);
                                    Object objRememberedValue2 = composer.rememberedValue();
                                    if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                                        DownloadedEpisode downloadedEpisode3 = downloadedEpisode2;
                                        DownloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$2$1 downloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$2$1 = new DownloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$2$1($onPause, downloadedEpisode);
                                        downloadedEpisode2 = downloadedEpisode3;
                                        zContains = zContains;
                                        z = z;
                                        zContains2 = zContains2;
                                        function1 = function1;
                                        composer.updateRememberedValue(downloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$2$1);
                                        obj2 = downloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$2$1;
                                    } else {
                                        obj2 = objRememberedValue2;
                                    }
                                    Function0 function2 = (Function0) obj2;
                                    boolean zChanged3 = composer.changed($onResume) | ((((i2 & 112) ^ 48) > 32 && composer.changedInstance(downloadedEpisode)) || (i2 & 48) == 32);
                                    Object objRememberedValue3 = composer.rememberedValue();
                                    if (zChanged3 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                                        DownloadedEpisode downloadedEpisode4 = downloadedEpisode2;
                                        DownloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$3$1 downloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$3$1 = new DownloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$3$1($onResume, downloadedEpisode);
                                        downloadedEpisode2 = downloadedEpisode4;
                                        zContains = zContains;
                                        z = z;
                                        zContains2 = zContains2;
                                        function1 = function1;
                                        function2 = function2;
                                        composer.updateRememberedValue(downloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$3$1);
                                        obj3 = downloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$3$1;
                                    } else {
                                        obj3 = objRememberedValue3;
                                    }
                                    Function0 function3 = (Function0) obj3;
                                    boolean zChanged4 = composer.changed($onDelete) | ((((i2 & 112) ^ 48) > 32 && composer.changedInstance(downloadedEpisode)) || (i2 & 48) == 32);
                                    Object objRememberedValue4 = composer.rememberedValue();
                                    if (zChanged4 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                                        DownloadedEpisode downloadedEpisode5 = downloadedEpisode2;
                                        DownloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$4$1 downloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$4$1 = new DownloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$4$1($onDelete, downloadedEpisode);
                                        downloadedEpisode2 = downloadedEpisode5;
                                        zContains = zContains;
                                        z = z;
                                        zContains2 = zContains2;
                                        function1 = function1;
                                        function2 = function2;
                                        function3 = function3;
                                        composer.updateRememberedValue(downloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$4$1);
                                        obj4 = downloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$4$1;
                                    } else {
                                        obj4 = objRememberedValue4;
                                    }
                                    Function0 function4 = (Function0) obj4;
                                    if ($onPlay == null) {
                                        composer.startReplaceGroup(712106050);
                                        composer.endReplaceGroup();
                                        function0 = null;
                                    } else {
                                        composer.startReplaceGroup(712106051);
                                        Function1 function5 = $onPlay;
                                        Function0 function6 = function3;
                                        Function0 function7 = function2;
                                        Function0 function8 = function1;
                                        boolean z2 = zContains2;
                                        boolean z3 = z;
                                        boolean z4 = zContains;
                                        DownloadedEpisode downloadedEpisode6 = downloadedEpisode2;
                                        boolean zChanged5 = composer.changed(function5) | ((((i2 & 112) ^ 48) > 32 && composer.changedInstance(downloadedEpisode)) || (i2 & 48) == 32);
                                        Object objRememberedValue5 = composer.rememberedValue();
                                        if (zChanged5 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                                            DownloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$5$1$1 downloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$5$1$1 = new DownloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$5$1$1(function5, downloadedEpisode);
                                            composer.updateRememberedValue(downloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$5$1$1);
                                            obj5 = downloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$5$1$1;
                                        } else {
                                            obj5 = objRememberedValue5;
                                        }
                                        Function0 function9 = (Function0) obj5;
                                        downloadedEpisode2 = downloadedEpisode6;
                                        zContains = z4;
                                        z = z3;
                                        zContains2 = z2;
                                        function1 = function8;
                                        function2 = function7;
                                        function3 = function6;
                                        function4 = function4;
                                        composer.endReplaceGroup();
                                        function0 = function9;
                                    }
                                    DownloadsScreenKt.DownloadItemCard(downloadedEpisode2, zContains, z, zContains2, function1, function2, function3, function4, function0, composer, DownloadedEpisode.$stable | (14 & (i2 >> 3)), 0);
                                    composer.endReplaceGroup();
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                } else {
                                    composer.skipToGroupEnd();
                                }
                                return Unit.INSTANCE;
                            }
                        }));
                    }
                }
            }
        }
        ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt2 = ComposableSingletons$DownloadsScreenKt.INSTANCE;
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableSingletons$DownloadsScreenKt.lambda$1688477138, 3, (Object) null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1369244181, startOffset = 16647, endOffset = 16759)
    @Composable
    private static final Unit DownloadsListContent$lambda$1$0$0$0(int $completedCount, int $activeCount, long $totalUsedBytes, Long $availableFreeBytes, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1369244181, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsListContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DownloadsScreen.kt:388)");
            }
            DownloadsHeader($completedCount, $activeCount, $totalUsedBytes, $availableFreeBytes, $composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -114674284, startOffset = 16795, endOffset = 16876)
    @Composable
    private static final Unit DownloadsListContent$lambda$1$0$0$1(DownloadsViewModel.DownloadFilter $selectedFilter, Function1 $onFilterSelected, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-114674284, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsListContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DownloadsScreen.kt:392)");
            }
            DownloadFilters($selectedFilter, $onFilterSelected, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1360582221, startOffset = 16922, endOffset = 17500)
    @Composable
    private static final Unit DownloadsListContent$lambda$1$0$0$2(boolean $isSelectionMode, Set $selectedDownloadIds, Set $watchedDownloadIds, boolean $isDeletingSelection, Function0 $onSelectAllDownloads, Function0 $onSelectWatchedDownloads, Function0 $onEnterSelectionMode, Function0 $onDeleteSelected, Function0 $onCancelSelection, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1360582221, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsListContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DownloadsScreen.kt:396)");
            }
            DownloadSelectionActions($isSelectionMode, $selectedDownloadIds.size(), $watchedDownloadIds.size(), $isDeletingSelection, $onSelectAllDownloads, $onSelectWatchedDownloads, $onEnterSelectionMode, $onDeleteSelected, $onCancelSelection, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1035478277, startOffset = 18057, endOffset = 18732)
    @Composable
    private static final Unit DownloadsListContent$lambda$1$0$0$3$0(DownloadsViewModel.DownloadAnimeGroup $animeGroup, boolean $animeExpanded, Function1 $onToggleAnime, boolean $isSelectionMode, Function1 $onToggleAnimeSelection, Set $selectedDownloadIds, LazyItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        boolean z;
        Object obj2;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1035478277, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsListContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DownloadsScreen.kt:422)");
            }
            String animeName = $animeGroup.getAnimeName();
            int size = 0;
            for (DownloadsViewModel.DownloadLanguageGroup it : $animeGroup.getLanguages()) {
                size += it.getEpisodes().size();
            }
            String str = animeName;
            int i = size;
            boolean z2 = $animeExpanded;
            boolean invalid$iv = $composer.changed($onToggleAnime) | $composer.changedInstance($animeGroup);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return DownloadsListContent$lambda$1$0$0$3$0$1$0(r0, r1);
                };
                str = str;
                i = i;
                z2 = z2;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Function0 function0 = (Function0) obj;
            Iterable $this$flatMap$iv = $animeGroup.getLanguages();
            boolean z3 = z2;
            int i2 = i;
            String str2 = str;
            Collection destination$iv$iv = new ArrayList();
            Iterator it2 = $this$flatMap$iv.iterator();
            while (it2.hasNext()) {
                Iterable list$iv$iv = ((DownloadsViewModel.DownloadLanguageGroup) it2.next()).getEpisodes();
                CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
            }
            Iterable $this$all$iv = (List) destination$iv$iv;
            if (!((Collection) $this$all$iv).isEmpty()) {
                Iterator it3 = $this$all$iv.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        DownloadedEpisode it4 = (DownloadedEpisode) it3.next();
                        if (!$selectedDownloadIds.contains(it4.getId())) {
                            z = false;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
            } else {
                z = true;
                break;
            }
            boolean z4 = z;
            String str3 = str2;
            int i3 = i2;
            boolean z5 = z3;
            Function0 function1 = function0;
            boolean z6 = $isSelectionMode;
            boolean z7 = z4;
            boolean invalid$iv2 = $composer.changed($onToggleAnimeSelection) | $composer.changedInstance($animeGroup);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = () -> {
                    return DownloadsListContent$lambda$1$0$0$3$0$4$0(r0, r1);
                };
                str3 = str3;
                i3 = i3;
                z5 = z5;
                function1 = function1;
                z6 = z6;
                z7 = z7;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            DownloadAnimeHeader(str3, i3, z5, function1, z6, z7, (Function0) obj2, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit DownloadsListContent$lambda$1$0$0$3$0$1$0(Function1 $onToggleAnime, DownloadsViewModel.DownloadAnimeGroup $animeGroup) {
        $onToggleAnime.invoke(Integer.valueOf($animeGroup.getAnimeId()));
        return Unit.INSTANCE;
    }

    private static final Unit DownloadsListContent$lambda$1$0$0$3$0$4$0(Function1 $onToggleAnimeSelection, DownloadsViewModel.DownloadAnimeGroup $animeGroup) {
        $onToggleAnimeSelection.invoke(Integer.valueOf($animeGroup.getAnimeId()));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -399940514, startOffset = 19247, endOffset = 19736)
    @Composable
    private static final Unit DownloadsListContent$lambda$1$0$0$3$1$0(DownloadsViewModel.DownloadLanguageGroup $languageGroup, boolean $languageExpanded, Function2 $onToggleLanguage, DownloadsViewModel.DownloadAnimeGroup $animeGroup, LazyItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-399940514, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsListContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DownloadsScreen.kt:442)");
            }
            String languageName = $languageGroup.getLanguageName();
            int size = $languageGroup.getEpisodes().size();
            boolean z = $languageExpanded;
            boolean invalid$iv = $composer.changed($onToggleLanguage) | $composer.changedInstance($animeGroup) | $composer.changedInstance($languageGroup);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return DownloadsListContent$lambda$1$0$0$3$1$0$0$0(r0, r1, r2);
                };
                languageName = languageName;
                size = size;
                z = z;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            DownloadLanguageHeader(languageName, size, z, (Function0) obj, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit DownloadsListContent$lambda$1$0$0$3$1$0$0$0(Function2 $onToggleLanguage, DownloadsViewModel.DownloadAnimeGroup $animeGroup, DownloadsViewModel.DownloadLanguageGroup $languageGroup) {
        $onToggleLanguage.invoke(Integer.valueOf($animeGroup.getAnimeId()), Integer.valueOf($languageGroup.getLanguage()));
        return Unit.INSTANCE;
    }

    private static final Object DownloadsListContent$lambda$1$0$0$3$1$1(DownloadedEpisode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 530398267, startOffset = 21073, endOffset = 22516)
    @Composable
    private static final void DownloadAnimeHeader(String name, int episodeCount, boolean expanded, Function0<Unit> function0, boolean isSelectionMode, boolean isSelected, Function0<Unit> function1, Composer $composer, int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(530398267);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(name) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(episodeCount) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(expanded) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(isSelectionMode) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(isSelected) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 1048576 : 524288;
        }
        if (!$composer2.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(530398267, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadAnimeHeader (DownloadsScreen.kt:490)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dimens.INSTANCE.m1852screenPaddingchRvn1I($composer2, 6), Dp.constructor-impl(12.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer2, 48);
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
            RowScope $this$DownloadAnimeHeader_u24lambda_u240 = RowScopeInstance.INSTANCE;
            if (!isSelectionMode) {
                $composer2.startReplaceGroup(238555395);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(238377610);
                boolean z = isSelected;
                boolean invalid$iv = ($dirty & 3670016) == 1048576;
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object it$iv2 = (v1) -> {
                        return DownloadAnimeHeader$lambda$0$0$0(r0, v1);
                    };
                    z = z;
                    $composer2.updateRememberedValue(it$iv2);
                    obj = it$iv2;
                } else {
                    obj = it$iv;
                }
                CheckboxKt.Checkbox(z, (Function1) obj, (Modifier) null, false, (CheckboxColors) null, (MutableInteractionSource) null, $composer2, 14 & ($dirty >> 15), 60);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                $composer2.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk(name, RowScope.weight$default($this$DownloadAnimeHeader_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleLarge(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer2, 384 | (14 & $dirty), 24960, 110584);
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getDownloads_episode_count(Res.string.INSTANCE), new Object[]{Integer.valueOf(episodeCount)}, $composer2, 0), (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelMedium(), $composer2, 384, 0, 131066);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
            IconKt.Icon-ww6aTOc(expanded ? ExpandLessKt.getExpandLess(Icons.INSTANCE.getDefault()) : ExpandMoreKt.getExpandMore(Icons.INSTANCE.getDefault()), expanded ? "Contraer anime" : "Expandir anime", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer2, 3072, 4);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return DownloadAnimeHeader$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final Unit DownloadAnimeHeader$lambda$0$0$0(Function0 $onToggleSelection, boolean it) {
        $onToggleSelection.invoke();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1094951537, startOffset = 22538, endOffset = 23598)
    @Composable
    private static final void DownloadLanguageHeader(String name, int episodeCount, boolean expanded, Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1094951537);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(name) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(episodeCount) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(expanded) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1094951537, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadLanguageHeader (DownloadsScreen.kt:533)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dimens.INSTANCE.m1852screenPaddingchRvn1I($composer2, 6), Dp.constructor-impl(6.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer2, 48);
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
            RowScope $this$DownloadLanguageHeader_u24lambda_u240 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(name, RowScope.weight$default($this$DownloadLanguageHeader_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer2, 14 & $dirty, 0, 131064);
            TextKt.Text-Nvy7gAk(String.valueOf(episodeCount), (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelMedium(), $composer2, 384, 0, 131066);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
            IconKt.Icon-ww6aTOc(expanded ? ExpandLessKt.getExpandLess(Icons.INSTANCE.getDefault()) : ExpandMoreKt.getExpandMore(Icons.INSTANCE.getDefault()), expanded ? "Contraer idioma" : "Expandir idioma", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), $composer2, 384, 0);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return DownloadLanguageHeader$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1641198040, startOffset = 23620, endOffset = 24226)
    @Composable
    private static final void DownloadFilters(DownloadsViewModel.DownloadFilter selected, Function1<? super DownloadsViewModel.DownloadFilter, Unit> function1, Composer $composer, int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-1641198040);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(selected.ordinal()) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1641198040, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadFilters (DownloadsScreen.kt:566)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            LazyListState lazyListState = null;
            PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(Dimens.INSTANCE.m1852screenPaddingchRvn1I($composer2, 6), 0.0f, 2, (Object) null);
            boolean z = false;
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Vertical vertical = null;
            FlingBehavior flingBehavior = null;
            boolean z2 = false;
            OverscrollEffect overscrollEffect = null;
            LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
            boolean invalid$iv = (($dirty & 14) == 4) | (($dirty & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v2) -> {
                    return DownloadFilters$lambda$0$0(r0, r1, v2);
                };
                modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                lazyListState = null;
                paddingValues = paddingValues;
                z = false;
                horizontal = horizontal;
                vertical = null;
                flingBehavior = null;
                z2 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            LazyDslKt.LazyRow(modifierFillMaxWidth$default, lazyListState, paddingValues, z, horizontal, vertical, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 24582, 0, 1002);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return DownloadFilters$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }

    private static final Unit DownloadFilters$lambda$0$0(final DownloadsViewModel.DownloadFilter $selected, final Function1 $onSelected, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final List items$iv = DownloadsViewModel.DownloadFilter.getEntries();
        final Function1 contentType$iv = new Function1() { // from class: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsScreenKt$DownloadFilters$lambda$0$0$$inlined$items$default$1
            private static Void invoke$177114cc() {
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return null;
            }
        };
        $this$LazyRow.items(items$iv.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsScreenKt$DownloadFilters$lambda$0$0$$inlined$items$default$3
            private Object invoke(int index) {
                return contentType$iv.invoke(items$iv.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return contentType$iv.invoke(items$iv.get(((Number) p1).intValue()));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsScreenKt$DownloadFilters$lambda$0$0$$inlined$items$default$4
            @FunctionKeyMeta(key = 802480018, startOffset = 8961, endOffset = 8999)
            @Composable
            private void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Object obj;
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                }
                int $changed2 = 14 & $dirty;
                DownloadsViewModel.DownloadFilter filter = (DownloadsViewModel.DownloadFilter) items$iv.get(it);
                $composer.startReplaceGroup(764105382);
                boolean z = $selected == filter;
                boolean invalid$iv = $composer.changed($onSelected) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(filter.ordinal())) || ($changed2 & 48) == 32);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    boolean z2 = z;
                    Object it$iv2 = (Function0) new DownloadsScreenKt$DownloadFilters$1$1$1$1$1($onSelected, filter);
                    z = z2;
                    $composer.updateRememberedValue(it$iv2);
                    obj = it$iv2;
                } else {
                    obj = it$iv;
                }
                ChipKt.FilterChip(z, (Function0) obj, ComposableLambdaKt.rememberComposableLambda(-2088332416, true, new DownloadsScreenKt$DownloadFilters$1$1$1$2(filter), $composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 384, 0, 16376);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                Object obj;
                LazyItemScope lazyItemScope = (LazyItemScope) p1;
                int iIntValue = ((Number) p2).intValue();
                Composer composer = (Composer) p3;
                int iIntValue2 = ((Number) p4).intValue();
                int i = iIntValue2;
                if ((iIntValue2 & 6) == 0) {
                    i |= composer.changed(lazyItemScope) ? 4 : 2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= composer.changed(iIntValue) ? 32 : 16;
                }
                if (!composer.shouldExecute((i & 147) != 146, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(802480018, i, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                    }
                    Object obj2 = items$iv.get(iIntValue);
                    int i2 = 14 & i;
                    DownloadsViewModel.DownloadFilter downloadFilter = (DownloadsViewModel.DownloadFilter) obj2;
                    composer.startReplaceGroup(764105382);
                    boolean z = $selected == downloadFilter;
                    boolean zChanged = composer.changed($onSelected) | ((((i2 & 112) ^ 48) > 32 && composer.changed(downloadFilter.ordinal())) || (i2 & 48) == 32);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        boolean z2 = z;
                        DownloadsScreenKt$DownloadFilters$1$1$1$1$1 downloadsScreenKt$DownloadFilters$1$1$1$1$1 = new DownloadsScreenKt$DownloadFilters$1$1$1$1$1($onSelected, downloadFilter);
                        z = z2;
                        composer.updateRememberedValue(downloadsScreenKt$DownloadFilters$1$1$1$1$1);
                        obj = downloadsScreenKt$DownloadFilters$1$1$1$1$1;
                    } else {
                        obj = objRememberedValue;
                    }
                    ChipKt.FilterChip(z, (Function0) obj, ComposableLambdaKt.rememberComposableLambda(-2088332416, true, new DownloadsScreenKt$DownloadFilters$1$1$1$2(downloadFilter), composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, composer, 384, 0, 16376);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -908360621, startOffset = 24248, endOffset = 28189)
    @Composable
    private static final void DownloadSelectionActions(boolean isSelectionMode, int selectedCount, int watchedCount, boolean isDeleting, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3, Function0<Unit> function4, Composer $composer, int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-908360621);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(isSelectionMode) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selectedCount) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(watchedCount) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(isDeleting) ? 2048 : 1024;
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
        if (!$composer2.shouldExecute(($dirty & 38347923) != 38347922, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-908360621, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadSelectionActions (DownloadsScreen.kt:593)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            LazyListState lazyListState = null;
            PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA(Dimens.INSTANCE.m1852screenPaddingchRvn1I($composer2, 6), Dp.constructor-impl(8.0f));
            boolean z = false;
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            FlingBehavior flingBehavior = null;
            boolean z2 = false;
            OverscrollEffect overscrollEffect = null;
            LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
            boolean invalid$iv = (($dirty & 14) == 4) | (($dirty & 112) == 32) | (($dirty & 896) == 256) | (($dirty & 458752) == 131072) | (($dirty & 57344) == 16384) | (($dirty & 7168) == 2048) | (($dirty & 29360128) == 8388608) | (($dirty & 234881024) == 67108864) | (($dirty & 3670016) == 1048576);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v9) -> {
                    return DownloadSelectionActions$lambda$0$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, v9);
                };
                modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                lazyListState = null;
                paddingValues = paddingValues;
                z = false;
                horizontal = horizontal;
                centerVertically = centerVertically;
                flingBehavior = null;
                z2 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            LazyDslKt.LazyRow(modifierFillMaxWidth$default, lazyListState, paddingValues, z, horizontal, centerVertically, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 221190, 0, 970);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return DownloadSelectionActions$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
    }

    private static final Unit DownloadSelectionActions$lambda$0$0(boolean $isSelectionMode, int $watchedCount, int $selectedCount, Function0 $onSelectWatched, Function0 $onSelectAll, boolean $isDeleting, Function0 $onDelete, Function0 $onCancel, Function0 $onSelect, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        if ($isSelectionMode) {
            LazyListScope.item$default($this$LazyRow, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1942225063, true, (v1, v2, v3) -> {
                return DownloadSelectionActions$lambda$0$0$0(r5, v1, v2, v3);
            }), 3, (Object) null);
        }
        if ($watchedCount > 0) {
            LazyListScope.item$default($this$LazyRow, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(236548766, true, (v2, v3, v4) -> {
                return DownloadSelectionActions$lambda$0$0$1(r5, r6, v2, v3, v4);
            }), 3, (Object) null);
        }
        LazyListScope.item$default($this$LazyRow, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-2051694644, true, (v1, v2, v3) -> {
            return DownloadSelectionActions$lambda$0$0$2(r5, v1, v2, v3);
        }), 3, (Object) null);
        if ($isSelectionMode) {
            LazyListScope.item$default($this$LazyRow, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(884776223, true, (v3, v4, v5) -> {
                return DownloadSelectionActions$lambda$0$0$3(r5, r6, r7, v3, v4, v5);
            }), 3, (Object) null);
            LazyListScope.item$default($this$LazyRow, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-11108522, true, (v1, v2, v3) -> {
                return DownloadSelectionActions$lambda$0$0$4(r5, v1, v2, v3);
            }), 3, (Object) null);
        } else {
            LazyListScope.item$default($this$LazyRow, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(689647272, true, (v1, v2, v3) -> {
                return DownloadSelectionActions$lambda$0$0$5(r5, v1, v2, v3);
            }), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1942225063, startOffset = 24883, endOffset = 25159)
    @Composable
    private static final Unit DownloadSelectionActions$lambda$0$0$0(int $selectedCount, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1942225063, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadSelectionActions.<anonymous>.<anonymous>.<anonymous> (DownloadsScreen.kt:605)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getDownloads_selected_count(Res.string.INSTANCE), new Object[]{Integer.valueOf($selectedCount)}, $composer, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelLarge(), $composer, 384, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -633921136, startOffset = 25500, endOffset = 25903)
    @Composable
    private static final Unit DownloadSelectionActions$lambda$0$0$1$0(int $watchedCount, RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-633921136, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadSelectionActions.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DownloadsScreen.kt:619)");
            }
            IconKt.Icon-ww6aTOc(DownloadDoneKt.getDownloadDone(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), ColorKt.Color(4284922730L), $composer, 3504, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk("Seleccionar vistos (" + $watchedCount + ")", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 884776223, startOffset = 26600, endOffset = 27285)
    @Composable
    private static final Unit DownloadSelectionActions$lambda$0$0$3(int $selectedCount, boolean $isDeleting, Function0 $onDelete, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(884776223, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadSelectionActions.<anonymous>.<anonymous>.<anonymous> (DownloadsScreen.kt:648)");
            }
            ButtonKt.OutlinedButton($onDelete, (Modifier) null, $selectedCount > 0 && !$isDeleting, (Shape) null, ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, 0L, $composer, 24576, 13), (ButtonElevation) null, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8()), (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(14306321, true, (v1, v2, v3) -> {
                return DownloadSelectionActions$lambda$0$0$3$0(r11, v1, v2, v3);
            }, $composer, 54), $composer, 805306368, 426);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 14306321, startOffset = 26898, endOffset = 27271)
    @Composable
    private static final Unit DownloadSelectionActions$lambda$0$0$3$0(int $selectedCount, RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(14306321, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadSelectionActions.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DownloadsScreen.kt:654)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getAction_delete(Res.string.INSTANCE), $composer, 0) + " (" + $selectedCount + ")", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -11108522, startOffset = 27303, endOffset = 27473)
    @Composable
    private static final Unit DownloadSelectionActions$lambda$0$0$4(Function0 $onCancel, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-11108522, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadSelectionActions.<anonymous>.<anonymous>.<anonymous> (DownloadsScreen.kt:664)");
            }
            ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt = ComposableSingletons$DownloadsScreenKt.INSTANCE;
            ButtonKt.TextButton($onCancel, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$DownloadsScreenKt.lambda$311455123, $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:48:0x0179  */
    /* JADX WARN: Code duplicated, block: B:51:0x018b  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a0 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 295697700, startOffset = 28211, endOffset = 31427)
    @Composable
    private static final void DownloadsHeader(int completedCount, int activeCount, long totalUsedBytes, Long availableFreeBytes, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer $composer2 = $composer.startRestartGroup(295697700);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(completedCount) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(activeCount) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(totalUsedBytes) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(availableFreeBytes) ? 2048 : 1024;
            }
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 8) != 0) {
                    availableFreeBytes = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(295697700, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsHeader (DownloadsScreen.kt:695)");
                }
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                float fM1852screenPaddingchRvn1I = Dimens.INSTANCE.m1852screenPaddingchRvn1I($composer2, 6);
                Dimens dimens = Dimens.INSTANCE;
                Long l = availableFreeBytes;
                CardKt.Card(PaddingKt.padding-VpY3zN4(modifierFillMaxWidth$default, fM1852screenPaddingchRvn1I, Dimens.m1841getSpacingSmallD9Ej5fM()), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.04f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer2, 24582, 14), (CardElevation) null, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(-1478095374, true, (v4, v5, v6) -> {
                    return DownloadsHeader$lambda$0(r7, r8, r9, r10, v4, v5, v6);
                }, $composer2, 54), $composer2, 221184, 8);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Long l2 = availableFreeBytes;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return DownloadsHeader$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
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
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 8) != 0) {
                availableFreeBytes = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(295697700, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsHeader (DownloadsScreen.kt:695)");
            }
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            float fM1852screenPaddingchRvn1I2 = Dimens.INSTANCE.m1852screenPaddingchRvn1I($composer2, 6);
            Dimens dimens2 = Dimens.INSTANCE;
            Long l3 = availableFreeBytes;
            CardKt.Card(PaddingKt.padding-VpY3zN4(modifierFillMaxWidth$default2, fM1852screenPaddingchRvn1I2, Dimens.m1841getSpacingSmallD9Ej5fM()), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.04f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer2, 24582, 14), (CardElevation) null, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(-1478095374, true, (v4, v5, v6) -> {
                return DownloadsHeader$lambda$0(r7, r8, r9, r10, v4, v5, v6);
            }, $composer2, 54), $composer2, 221184, 8);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Long l4 = availableFreeBytes;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return DownloadsHeader$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1478095374, startOffset = 28737, endOffset = 31425)
    @Composable
    private static final Unit DownloadsHeader$lambda$0(int $activeCount, int $completedCount, long $totalUsedBytes, Long $availableFreeBytes, ColumnScope $this$Card, Composer $composer, int $changed) {
        String str;
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1478095374, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsHeader.<anonymous> (DownloadsScreen.kt:706)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer, 48);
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
            RowScope $this$DownloadsHeader_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), Color.copy-wmQWz5c$default(com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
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
            IconKt.Icon-ww6aTOc(DownloadDoneKt.getDownloadDone(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), $composer, 432, 0);
            $composer.endNode();
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer, 6);
            Modifier modifier$iv3 = RowScope.weight$default($this$DownloadsHeader_u24lambda_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getDownloads_offline_storage(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer, 384, 0, 131066);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2.0f)), $composer, 6);
            if ($activeCount > 0) {
                $composer.startReplaceGroup(-1337549901);
                String strStringResource = StringResourcesKt.stringResource(String0_commonMainKt.getDownloads_completed_active_count(Res.string.INSTANCE), new Object[]{Integer.valueOf($completedCount), Integer.valueOf($activeCount)}, $composer, 0);
                $composer.endReplaceGroup();
                str = strStringResource;
            } else {
                $composer.startReplaceGroup(-1337302986);
                String strStringResource2 = StringResourcesKt.stringResource(String0_commonMainKt.getDownloads_completed_count(Res.string.INSTANCE), new Object[]{Integer.valueOf($completedCount)}, $composer, 0);
                $composer.endReplaceGroup();
                str = strStringResource2;
            }
            TextKt.Text-Nvy7gAk(str, (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), $composer, 384, 0, 131066);
            $composer.endNode();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getEnd();
            Modifier modifier$iv4 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv2, $composer, 48);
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
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(formatBytes($totalUsedBytes), (Modifier) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer, 0, 0, 131066);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getDownloads_storage_used(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall(), $composer, 384, 0, 131066);
            if ($availableFreeBytes != null) {
                $composer.startReplaceGroup(1324022493);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2.0f)), $composer, 6);
                TextKt.Text-Nvy7gAk(formatBytes($availableFreeBytes.longValue()) + " libres", (Modifier) null, ColorKt.Color(4286695300L), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelSmall(), $composer, 384, 0, 131066);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1324333857);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:103:0x0287  */
    /* JADX WARN: Code duplicated, block: B:113:0x02af  */
    /* JADX WARN: Code duplicated, block: B:114:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:117:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:118:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:121:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:122:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:125:0x0310  */
    /* JADX WARN: Code duplicated, block: B:126:0x0314  */
    /* JADX WARN: Code duplicated, block: B:131:0x0331  */
    /* JADX WARN: Code duplicated, block: B:136:0x0398  */
    /* JADX WARN: Code duplicated, block: B:139:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:142:0x03c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:27:0x0088  */
    /* JADX WARN: Code duplicated, block: B:31:0x0097  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00db  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:54:0x0109  */
    /* JADX WARN: Code duplicated, block: B:55:0x010e  */
    /* JADX WARN: Code duplicated, block: B:59:0x011b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0129  */
    /* JADX WARN: Code duplicated, block: B:62:0x012e  */
    /* JADX WARN: Code duplicated, block: B:66:0x013b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0149  */
    /* JADX WARN: Code duplicated, block: B:69:0x014e  */
    /* JADX WARN: Code duplicated, block: B:73:0x015f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0163  */
    /* JADX WARN: Code duplicated, block: B:77:0x0170  */
    /* JADX WARN: Code duplicated, block: B:79:0x0177  */
    /* JADX WARN: Code duplicated, block: B:82:0x017f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0193  */
    /* JADX WARN: Code duplicated, block: B:86:0x0197  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:93:0x0209  */
    /* JADX WARN: Code duplicated, block: B:94:0x0225  */
    /* JADX WARN: Code duplicated, block: B:97:0x023d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0251  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1567109885, startOffset = 31449, endOffset = 44623)
    @Composable
    public static final void DownloadItemCard(DownloadedEpisode download, boolean isWatched, boolean isSelectionMode, boolean isSelected, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3, Function0<Unit> function4, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z2;
        boolean isCompleted;
        Object it$iv;
        Object obj;
        MutableState isFocused$delegate;
        Modifier modifier;
        Object it$iv2;
        Object obj2;
        long j;
        float f;
        long red8;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean invalid$iv;
        Object obj3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        Composer $composer2 = $composer.startRestartGroup(-1567109885);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(download) : $composer2.changedInstance(download) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(isWatched) ? 32 : 16;
            }
            if (($changed & 384) == 0) {
                int i11 = $dirty;
                if ($composer2.changed(isSelectionMode)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                $dirty = i11 | i10;
            }
            if (($changed & 3072) == 0) {
                int i12 = $dirty;
                if ($composer2.changed(isSelected)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                $dirty = i12 | i9;
            }
            if (($changed & 24576) == 0) {
                int i13 = $dirty;
                if ($composer2.changedInstance(function0)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                $dirty = i13 | i8;
            }
            if (($changed & 196608) == 0) {
                int i14 = $dirty;
                if ($composer2.changedInstance(function1)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                $dirty = i14 | i7;
            }
            if (($changed & 1572864) == 0) {
                int i15 = $dirty;
                if ($composer2.changedInstance(function2)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                $dirty = i15 | i6;
            }
            if (($changed & User32.WS_CAPTION) == 0) {
                int i16 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
                $dirty = i16 | i5;
            }
            if (($changed & 100663296) == 0) {
                int i17 = $dirty;
                if ($composer2.changedInstance(function4)) {
                    i4 = 67108864;
                } else {
                    i4 = 33554432;
                }
                $dirty = i17 | i4;
            }
            if (($dirty & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 2) != 0) {
                    isWatched = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1567109885, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadItemCard (DownloadsScreen.kt:786)");
                }
                if (download.getDownloadStatus() == DownloadStatus.COMPLETED) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                isCompleted = z2;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                isFocused$delegate = (MutableState) obj;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                float fM1852screenPaddingchRvn1I = Dimens.INSTANCE.m1852screenPaddingchRvn1I($composer2, 6);
                Dimens dimens = Dimens.INSTANCE;
                modifier = PaddingKt.padding-VpY3zN4(modifierFillMaxWidth$default, fM1852screenPaddingchRvn1I, Dimens.m1841getSpacingSmallD9Ej5fM());
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (v1) -> {
                        return DownloadItemCard$lambda$3$0(r0, v1);
                    };
                    modifier = modifier;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifier, (Function1) obj2);
                CardDefaults cardDefaults = CardDefaults.INSTANCE;
                if (DownloadItemCard$lambda$1(isFocused$delegate)) {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.04f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                CardColors cardColors = cardDefaults.cardColors-ro_MJ88(j, 0L, 0L, 0L, $composer2, 24576, 14);
                Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f));
                if (!DownloadItemCard$lambda$1(isFocused$delegate) || isSelected) {
                    f = Dp.constructor-impl(2.0f);
                } else {
                    f = Dp.constructor-impl(1.0f);
                }
                if (!isSelected || DownloadItemCard$lambda$1(isFocused$delegate)) {
                    red8 = com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8();
                } else if (isCompleted) {
                    red8 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.06f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    red8 = Color.copy-wmQWz5c$default(com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                BorderStroke borderStroke = BorderStrokeKt.BorderStroke-cXLIe8U(f, red8);
                if (($dirty & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (($dirty & 57344) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean zChanged = z3 | z4 | $composer2.changed(isCompleted);
                if (($dirty & 234881024) == 67108864) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv = zChanged | z5;
                Object it$iv3 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = () -> {
                        return DownloadItemCard$lambda$4$0(r0, r1, r2, r3);
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv3;
                }
                boolean z6 = isWatched;
                CardKt.Card((Function0) obj3, modifierOnFocusChanged, false, shape, cardColors, (CardElevation) null, borderStroke, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(639550584, true, (v10, v11, v12) -> {
                    return DownloadItemCard$lambda$5(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, v10, v11, v12);
                }, $composer2, 54), $composer2, 100663296, 164);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z7 = isWatched;
                scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                    return DownloadItemCard$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if (($changed & 384) == 0) {
            int i18 = $dirty;
            if ($composer2.changed(isSelectionMode)) {
                i10 = 256;
            } else {
                i10 = 128;
            }
            $dirty = i18 | i10;
        }
        if (($changed & 3072) == 0) {
            int i19 = $dirty;
            if ($composer2.changed(isSelected)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            $dirty = i19 | i9;
        }
        if (($changed & 24576) == 0) {
            int i110 = $dirty;
            if ($composer2.changedInstance(function0)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            $dirty = i110 | i8;
        }
        if (($changed & 196608) == 0) {
            int i111 = $dirty;
            if ($composer2.changedInstance(function1)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            $dirty = i111 | i7;
        }
        if (($changed & 1572864) == 0) {
            int i112 = $dirty;
            if ($composer2.changedInstance(function2)) {
                i6 = 1048576;
            } else {
                i6 = 524288;
            }
            $dirty = i112 | i6;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            int i113 = $dirty;
            if ($composer2.changedInstance(function3)) {
                i5 = 8388608;
            } else {
                i5 = 4194304;
            }
            $dirty = i113 | i5;
        }
        if (($changed & 100663296) == 0) {
            int i114 = $dirty;
            if ($composer2.changedInstance(function4)) {
                i4 = 67108864;
            } else {
                i4 = 33554432;
            }
            $dirty = i114 | i4;
        }
        if (($dirty & 38347923) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 2) != 0) {
                isWatched = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1567109885, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadItemCard (DownloadsScreen.kt:786)");
            }
            if (download.getDownloadStatus() == DownloadStatus.COMPLETED) {
                z2 = true;
            } else {
                z2 = false;
            }
            isCompleted = z2;
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv4);
                obj = value$iv4;
            } else {
                obj = it$iv;
            }
            isFocused$delegate = (MutableState) obj;
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            float fM1852screenPaddingchRvn1I2 = Dimens.INSTANCE.m1852screenPaddingchRvn1I($composer2, 6);
            Dimens dimens2 = Dimens.INSTANCE;
            modifier = PaddingKt.padding-VpY3zN4(modifierFillMaxWidth$default2, fM1852screenPaddingchRvn1I2, Dimens.m1841getSpacingSmallD9Ej5fM());
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv5 = (v1) -> {
                    return DownloadItemCard$lambda$3$0(r0, v1);
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv5);
                obj2 = value$iv5;
            } else {
                obj2 = it$iv2;
            }
            Modifier modifierOnFocusChanged2 = FocusChangedModifierKt.onFocusChanged(modifier, (Function1) obj2);
            CardDefaults cardDefaults2 = CardDefaults.INSTANCE;
            if (DownloadItemCard$lambda$1(isFocused$delegate)) {
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.04f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            CardColors cardColors2 = cardDefaults2.cardColors-ro_MJ88(j, 0L, 0L, 0L, $composer2, 24576, 14);
            Shape shape2 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f));
            if (DownloadItemCard$lambda$1(isFocused$delegate)) {
                f = Dp.constructor-impl(2.0f);
            } else {
                f = Dp.constructor-impl(2.0f);
            }
            if (!isSelected) {
                red8 = com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8();
            } else if (isCompleted) {
                red8 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.06f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                red8 = Color.copy-wmQWz5c$default(com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            BorderStroke borderStroke2 = BorderStrokeKt.BorderStroke-cXLIe8U(f, red8);
            if (($dirty & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (($dirty & 57344) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean zChanged2 = z3 | z4 | $composer2.changed(isCompleted);
            if (($dirty & 234881024) == 67108864) {
                z5 = true;
            } else {
                z5 = false;
            }
            invalid$iv = zChanged2 | z5;
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv6 = () -> {
                    return DownloadItemCard$lambda$4$0(r0, r1, r2, r3);
                };
                $composer2.updateRememberedValue(value$iv6);
                obj3 = value$iv6;
            } else {
                Object value$iv7 = () -> {
                    return DownloadItemCard$lambda$4$0(r0, r1, r2, r3);
                };
                $composer2.updateRememberedValue(value$iv7);
                obj3 = value$iv7;
            }
            boolean z8 = isWatched;
            CardKt.Card((Function0) obj3, modifierOnFocusChanged2, false, shape2, cardColors2, (CardElevation) null, borderStroke2, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(639550584, true, (v10, v11, v12) -> {
                return DownloadItemCard$lambda$5(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, v10, v11, v12);
            }, $composer2, 54), $composer2, 100663296, 164);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z9 = isWatched;
            scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                return DownloadItemCard$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
            });
        }
    }

    private static final boolean DownloadItemCard$lambda$1(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void DownloadItemCard$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final Unit DownloadItemCard$lambda$4$0(boolean $isSelectionMode, Function0 $onToggleSelection, boolean $isCompleted, Function0 $onPlay) {
        if ($isSelectionMode) {
            $onToggleSelection.invoke();
        } else if ($isCompleted && $onPlay != null) {
            $onPlay.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 639550584, startOffset = 32805, endOffset = 44621)
    @Composable
    private static final Unit DownloadItemCard$lambda$5(DownloadedEpisode $download, boolean $isSelectionMode, boolean $isSelected, Function0 $onToggleSelection, boolean $isCompleted, boolean $isWatched, Function0 $onDelete, Function0 $onPause, Function0 $onResume, Function0 $onPlay, ColumnScope $this$Card, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        String str;
        String lastError;
        long red8;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(639550584, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadItemCard.<anonymous> (DownloadsScreen.kt:816)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(12.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer, 48);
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
            RowScope $this$DownloadItemCard_u24lambda_u245_u240 = RowScopeInstance.INSTANCE;
            $composer.startReplaceGroup(1975335640);
            String it = $download.getAnimePoster();
            if (it != null) {
                str = StringsKt.startsWith$default(it, "http", false, 2, (Object) null) ? it : "https://image.tmdb.org/t/p/w154" + it;
            } else {
                str = null;
            }
            String posterUrl = str;
            Modifier modifier$iv2 = ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(65.0f), Dp.constructor-impl(90.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            SingletonAsyncImageKt.AsyncImage-10Xjiaw(posterUrl, $download.getAnimeName(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer, 1573248, 0, 1976);
            if ($isCompleted) {
                $composer.startReplaceGroup(-1661641856);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1661858081);
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer, 6);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer, 6);
            Modifier modifier$iv3 = RowScope.weight$default($this$DownloadItemCard_u24lambda_u245_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk($download.getAnimeName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer, 384, 24960, 110586);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer, 6);
            StringBuilder $this$DownloadItemCard_u24lambda_u245_u240_u242_u240 = new StringBuilder();
            $this$DownloadItemCard_u24lambda_u245_u240_u242_u240.append("Ep. " + $download.getEpisodeNumber() + " · " + $download.getLanguageName());
            if (!StringsKt.isBlank($download.getServerName())) {
                $this$DownloadItemCard_u24lambda_u245_u240_u242_u240.append(" · " + $download.getServerName());
            }
            TextKt.Text-Nvy7gAk($this$DownloadItemCard_u24lambda_u245_u240_u242_u240.toString(), (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), $composer, 384, 24960, 110586);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer, 6);
            switch (WhenMappings.$EnumSwitchMapping$0[$download.getDownloadStatus().ordinal()]) {
                case 1:
                    StringBuilder $this$DownloadItemCard_u24lambda_u245_u240_u242_u241 = new StringBuilder();
                    $this$DownloadItemCard_u24lambda_u245_u240_u242_u241.append("Guardado · " + formatBytes($download.getTotalBytes()));
                    if ($isWatched) {
                        $this$DownloadItemCard_u24lambda_u245_u240_u242_u241.append(" · ✓ Visto");
                    }
                    lastError = $this$DownloadItemCard_u24lambda_u245_u240_u242_u241.toString();
                    break;
                case 2:
                    lastError = "Descargando · " + $download.getProgressPercent() + "%";
                    break;
                case 3:
                    lastError = "En cola · " + $download.getProgressPercent() + "%";
                    break;
                case 4:
                    lastError = "Pausado · " + $download.getProgressPercent() + "%";
                    break;
                case 5:
                    lastError = $download.getLastError();
                    if (lastError == null) {
                        lastError = "La descarga se interrumpió · Toca reanudar";
                    }
                    break;
                case 6:
                    lastError = "Preparando o esperando red · " + $download.getProgressPercent() + "%";
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            String statusText = lastError;
            switch (WhenMappings.$EnumSwitchMapping$0[$download.getDownloadStatus().ordinal()]) {
                case 1:
                    $composer.startReplaceGroup(-164601821);
                    $composer.endReplaceGroup();
                    red8 = ColorKt.Color(4283215696L);
                    break;
                case 2:
                case 3:
                    $composer.startReplaceGroup(-164598922);
                    $composer.endReplaceGroup();
                    red8 = com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8();
                    break;
                case 4:
                    $composer.startReplaceGroup(-164597130);
                    $composer.endReplaceGroup();
                    red8 = Color.Companion.getGray-0d7_KjU();
                    break;
                case 5:
                    $composer.startReplaceGroup(-164594697);
                    long j = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU();
                    $composer.endReplaceGroup();
                    red8 = j;
                    break;
                case 6:
                    $composer.startReplaceGroup(-164592636);
                    $composer.endReplaceGroup();
                    red8 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    break;
                default:
                    $composer.startReplaceGroup(-164604026);
                    $composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            long statusColor = red8;
            TextKt.Text-Nvy7gAk(statusText, (Modifier) null, statusColor, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall(), 0L, 0L, FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer, 0, 0, 131066);
            $composer.endNode();
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer, 6);
            if (!$isSelectionMode) {
                $composer.startReplaceGroup(1978787334);
                $composer.endReplaceGroup();
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                Modifier modifier$iv4 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                switch (WhenMappings.$EnumSwitchMapping$0[$download.getDownloadStatus().ordinal()]) {
                    case 1:
                        $composer.startReplaceGroup(455688761);
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Modifier modifier$iv5 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv2, $composer, 54);
                        int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
                        Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            $composer.createNode(factory$iv$iv$iv5);
                        } else {
                            $composer.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope = RowScopeInstance.INSTANCE;
                        if ($onPlay != null) {
                            $composer.startReplaceGroup(1567630087);
                            m1117DownloadActionButton6nu1jZ0(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_play(Res.string.INSTANCE), $composer, 0), Color.Companion.getWhite-0d7_KjU(), $onPlay, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Dp.constructor-impl(20.0f), $composer, 196992, 0);
                            $composer.endReplaceGroup();
                        } else {
                            $composer.startReplaceGroup(1568089414);
                            $composer.endReplaceGroup();
                        }
                        m1117DownloadActionButton6nu1jZ0(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_delete(Res.string.INSTANCE), $composer, 0), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $onDelete, 0L, 0.0f, $composer, 384, 48);
                        $composer.endNode();
                        $composer.endReplaceGroup();
                        Unit unit = Unit.INSTANCE;
                        break;
                    case 2:
                    case 3:
                        $composer.startReplaceGroup(449945143);
                        Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Modifier modifier$iv6 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv3, $composer, 54);
                        int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv6);
                        Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            $composer.createNode(factory$iv$iv$iv6);
                        } else {
                            $composer.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope2 = RowScopeInstance.INSTANCE;
                        Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                        Modifier modifier$iv7 = ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.getCircleShape()), false, (String) null, (Role) null, (MutableInteractionSource) null, $onPause, 15, (Object) null);
                        MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                        int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv7 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer, modifier$iv7);
                        Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            $composer.createNode(factory$iv$iv$iv7);
                        } else {
                            $composer.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                        long red9 = com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8();
                        long j2 = Color.copy-wmQWz5c$default(com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        float f = Dp.constructor-impl(3.0f);
                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        boolean invalid$iv = $composer.changedInstance($download);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = () -> {
                                return DownloadItemCard$lambda$5$0$4$0$0$0$0(r0);
                            };
                            $composer.updateRememberedValue(value$iv);
                            obj3 = value$iv;
                        } else {
                            obj3 = it$iv;
                        }
                        ProgressIndicatorKt.CircularProgressIndicator-IyT6zlY((Function0) obj3, modifierFillMaxSize$default, red9, f, j2, 0, 0.0f, $composer, 3120, 96);
                        IconKt.Icon-ww6aTOc(PauseKt.getPause(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_pause(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), Color.Companion.getWhite-0d7_KjU(), $composer, 3456, 0);
                        $composer.endNode();
                        m1117DownloadActionButton6nu1jZ0(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_cancel(Res.string.INSTANCE), $composer, 0), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $onDelete, 0L, 0.0f, $composer, 384, 48);
                        $composer.endNode();
                        $composer.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                        break;
                    case 4:
                        $composer.startReplaceGroup(451834469);
                        Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
                        Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Modifier modifier$iv8 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv4, $composer, 54);
                        int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv8 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer, modifier$iv8);
                        Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            $composer.createNode(factory$iv$iv$iv8);
                        } else {
                            $composer.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope3 = RowScopeInstance.INSTANCE;
                        Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
                        Modifier modifier$iv9 = ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.getCircleShape()), false, (String) null, (Role) null, (MutableInteractionSource) null, $onResume, 15, (Object) null);
                        MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                        int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv9 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer, modifier$iv9);
                        Function0 factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            $composer.createNode(factory$iv$iv$iv9);
                        } else {
                            $composer.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, Integer.valueOf(compositeKeyHash$iv$iv9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                        long j3 = Color.Companion.getGray-0d7_KjU();
                        long j4 = Color.copy-wmQWz5c$default(Color.Companion.getGray-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        float f2 = Dp.constructor-impl(3.0f);
                        Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        boolean invalid$iv2 = $composer.changedInstance($download);
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv2 = () -> {
                                return DownloadItemCard$lambda$5$0$4$1$0$0$0(r0);
                            };
                            $composer.updateRememberedValue(value$iv2);
                            obj2 = value$iv2;
                        } else {
                            obj2 = it$iv2;
                        }
                        ProgressIndicatorKt.CircularProgressIndicator-IyT6zlY((Function0) obj2, modifierFillMaxSize$default2, j3, f2, j4, 0, 0.0f, $composer, 28080, 96);
                        IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_resume(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), Color.Companion.getWhite-0d7_KjU(), $composer, 3456, 0);
                        $composer.endNode();
                        m1117DownloadActionButton6nu1jZ0(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_cancel(Res.string.INSTANCE), $composer, 0), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $onDelete, 0L, 0.0f, $composer, 384, 48);
                        $composer.endNode();
                        $composer.endReplaceGroup();
                        Unit unit3 = Unit.INSTANCE;
                        break;
                    case 5:
                        $composer.startReplaceGroup(453742953);
                        Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
                        Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Modifier modifier$iv10 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv5, $composer, 54);
                        int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv10 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer, modifier$iv10);
                        Function0 factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            $composer.createNode(factory$iv$iv$iv10);
                        } else {
                            $composer.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope4 = RowScopeInstance.INSTANCE;
                        Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
                        Modifier modifier$iv11 = ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.getCircleShape()), false, (String) null, (Role) null, (MutableInteractionSource) null, $onResume, 15, (Object) null);
                        MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                        int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv11 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer, modifier$iv11);
                        Function0 factory$iv$iv$iv11 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            $composer.createNode(factory$iv$iv$iv11);
                        } else {
                            $composer.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                        long j5 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU();
                        long j6 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        float f3 = Dp.constructor-impl(3.0f);
                        Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        boolean invalid$iv3 = $composer.changedInstance($download);
                        Object it$iv3 = $composer.rememberedValue();
                        if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv3 = () -> {
                                return DownloadItemCard$lambda$5$0$4$2$0$0$0(r0);
                            };
                            $composer.updateRememberedValue(value$iv3);
                            obj = value$iv3;
                        } else {
                            obj = it$iv3;
                        }
                        ProgressIndicatorKt.CircularProgressIndicator-IyT6zlY((Function0) obj, modifierFillMaxSize$default3, j5, f3, j6, 0, 0.0f, $composer, 3120, 96);
                        IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String1_commonMainKt.getState_retry(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), $composer, 384, 0);
                        $composer.endNode();
                        m1117DownloadActionButton6nu1jZ0(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_cancel(Res.string.INSTANCE), $composer, 0), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $onDelete, 0L, 0.0f, $composer, 384, 48);
                        $composer.endNode();
                        $composer.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                        break;
                    default:
                        $composer.startReplaceGroup(456842271);
                        m1117DownloadActionButton6nu1jZ0(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_delete(Res.string.INSTANCE), $composer, 0), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $onDelete, 0L, 0.0f, $composer, 384, 48);
                        $composer.endReplaceGroup();
                        Unit unit5 = Unit.INSTANCE;
                        break;
                }
                $composer.endNode();
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1978603783);
                boolean z = $isSelected;
                boolean invalid$iv4 = $composer.changed($onToggleSelection);
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = (v1) -> {
                        return DownloadItemCard$lambda$5$0$3$0(r0, v1);
                    };
                    z = z;
                    $composer.updateRememberedValue(value$iv4);
                    obj4 = value$iv4;
                } else {
                    obj4 = it$iv4;
                }
                CheckboxKt.Checkbox(z, (Function1) obj4, (Modifier) null, false, (CheckboxColors) null, (MutableInteractionSource) null, $composer, 0, 60);
                $composer.endReplaceGroup();
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit DownloadItemCard$lambda$5$0$3$0(Function0 $onToggleSelection, boolean it) {
        $onToggleSelection.invoke();
        return Unit.INSTANCE;
    }

    private static final float DownloadItemCard$lambda$5$0$4$0$0$0$0(DownloadedEpisode $download) {
        return $download.getDownloadProgress();
    }

    private static final float DownloadItemCard$lambda$5$0$4$1$0$0$0(DownloadedEpisode $download) {
        return $download.getDownloadProgress();
    }

    private static final float DownloadItemCard$lambda$5$0$4$2$0$0$0(DownloadedEpisode $download) {
        return $download.getDownloadProgress();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00da  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Code duplicated, block: B:56:0x010f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0117  */
    /* JADX WARN: Code duplicated, block: B:61:0x0132  */
    /* JADX WARN: Code duplicated, block: B:64:0x013f  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:74:0x02af  */
    /* JADX WARN: Code duplicated, block: B:77:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:78:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:82:0x0370  */
    /* JADX WARN: Code duplicated, block: B:85:0x0382  */
    /* JADX WARN: Code duplicated, block: B:88:0x039b A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1140899139, startOffset = 44817, endOffset = 45644)
    @Composable
    /* JADX INFO: renamed from: DownloadActionButton-6nu1jZ0, reason: not valid java name */
    private static final void m1117DownloadActionButton6nu1jZ0(ImageVector icon, String contentDescription, long iconTint, Function0<Unit> function0, long containerColor, float iconSize, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $composer2 = $composer.startRestartGroup(1140899139);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(contentDescription) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(iconTint) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(containerColor) ? 16384 : 8192;
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(iconSize)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 16) != 0) {
                        containerColor = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    if ((i & 32) != 0) {
                        iconSize = Dp.constructor-impl(18.0f);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1140899139, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadActionButton (DownloadsScreen.kt:1072)");
                    }
                    Modifier modifier$iv = ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.getCircleShape()), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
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
                    Modifier modifier$iv2 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36.0f)), containerColor, RoundedCornerShapeKt.getCircleShape());
                    Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                    MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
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
                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                    IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), iconTint, $composer2, (14 & $dirty) | (112 & $dirty) | (7168 & ($dirty << 3)), 0);
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    long j = containerColor;
                    float f = iconSize;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return DownloadActionButton_6nu1jZ0$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i4 = $dirty;
            i5 = 196608;
            $dirty = i4 | i5;
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 16) != 0) {
                    containerColor = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                if ((i & 32) != 0) {
                    iconSize = Dp.constructor-impl(18.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1140899139, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadActionButton (DownloadsScreen.kt:1072)");
                }
                Modifier modifier$iv3 = ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.getCircleShape()), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
                Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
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
                BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                Modifier modifier$iv4 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36.0f)), containerColor, RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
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
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), iconTint, $composer2, (14 & $dirty) | (112 & $dirty) | (7168 & ($dirty << 3)), 0);
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                long j2 = containerColor;
                float f2 = iconSize;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return DownloadActionButton_6nu1jZ0$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 24576;
        $dirty = i2 | i3;
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i4 = $dirty;
                if ($composer2.changed(iconSize)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 16) != 0) {
                    containerColor = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                if ((i & 32) != 0) {
                    iconSize = Dp.constructor-impl(18.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1140899139, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadActionButton (DownloadsScreen.kt:1072)");
                }
                Modifier modifier$iv5 = ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.getCircleShape()), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
                Alignment contentAlignment$iv5 = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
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
                BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                Modifier modifier$iv6 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36.0f)), containerColor, RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv6 = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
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
                BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), iconTint, $composer2, (14 & $dirty) | (112 & $dirty) | (7168 & ($dirty << 3)), 0);
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                long j3 = containerColor;
                float f3 = iconSize;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return DownloadActionButton_6nu1jZ0$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i4 = $dirty;
        i5 = 196608;
        $dirty = i4 | i5;
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 16) != 0) {
                containerColor = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            if ((i & 32) != 0) {
                iconSize = Dp.constructor-impl(18.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1140899139, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadActionButton (DownloadsScreen.kt:1072)");
            }
            Modifier modifier$iv7 = ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.getCircleShape()), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
            Alignment contentAlignment$iv7 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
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
            BoxScope boxScope7 = BoxScopeInstance.INSTANCE;
            Modifier modifier$iv8 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36.0f)), containerColor, RoundedCornerShapeKt.getCircleShape());
            Alignment contentAlignment$iv8 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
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
            BoxScope boxScope8 = BoxScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), iconTint, $composer2, (14 & $dirty) | (112 & $dirty) | (7168 & ($dirty << 3)), 0);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            long j4 = containerColor;
            float f4 = iconSize;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return DownloadActionButton_6nu1jZ0$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final String formatBytes(long bytes) {
        if (bytes <= 0) {
            return "0 B";
        }
        String[] units = {"B", "KB", "MB", "GB"};
        double value = bytes;
        int unitIndex = 0;
        while (value >= 1024.0d && unitIndex < ArraysKt.getLastIndex(units)) {
            value /= 1024.0d;
            unitIndex++;
        }
        double d = ((long) (value * 10.0d)) / 10.0d;
        String str = units[unitIndex];
        return d + " " + d;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 236548766, startOffset = 25219, endOffset = 25917)
    @Composable
    private static final Unit DownloadSelectionActions$lambda$0$0$1(Function0 $onSelectWatched, int $watchedCount, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(236548766, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadSelectionActions.<anonymous>.<anonymous>.<anonymous> (DownloadsScreen.kt:614)");
            }
            ButtonKt.OutlinedButton($onSelectWatched, (Modifier) null, false, (Shape) null, ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, Color.Companion.getWhite-0d7_KjU(), 0L, 0L, $composer, 24624, 13), (ButtonElevation) null, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(ColorKt.Color(4284922730L), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-633921136, true, (v1, v2, v3) -> {
                return DownloadSelectionActions$lambda$0$0$1$0(r11, v1, v2, v3);
            }, $composer, 54), $composer, 806879232, 430);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2051694644, startOffset = 25941, endOffset = 26551)
    @Composable
    private static final Unit DownloadSelectionActions$lambda$0$0$2(Function0 $onSelectAll, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2051694644, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadSelectionActions.<anonymous>.<anonymous>.<anonymous> (DownloadsScreen.kt:631)");
            }
            BorderStroke borderStroke = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, Color.Companion.getWhite-0d7_KjU(), 0L, 0L, $composer, 24624, 13);
            ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt = ComposableSingletons$DownloadsScreenKt.INSTANCE;
            ButtonKt.OutlinedButton($onSelectAll, (Modifier) null, false, (Shape) null, buttonColors, (ButtonElevation) null, borderStroke, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$DownloadsScreenKt.lambda$1362930110, $composer, 805306368, 430);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 689647272, startOffset = 27508, endOffset = 28171)
    @Composable
    private static final Unit DownloadSelectionActions$lambda$0$0$5(Function0 $onSelect, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(689647272, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadSelectionActions.<anonymous>.<anonymous>.<anonymous> (DownloadsScreen.kt:670)");
            }
            BorderStroke borderStroke = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, Color.Companion.getWhite-0d7_KjU(), 0L, 0L, $composer, 24624, 13);
            ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt = ComposableSingletons$DownloadsScreenKt.INSTANCE;
            ButtonKt.OutlinedButton($onSelect, (Modifier) null, false, (Shape) null, buttonColors, (ButtonElevation) null, borderStroke, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$DownloadsScreenKt.lambda$1113322010, $composer, 805306368, 430);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:113:0x0835  */
    /* JADX WARN: Code duplicated, block: B:119:0x0855  */
    /* JADX WARN: Code duplicated, block: B:127:0x08d7  */
    /* JADX WARN: Code duplicated, block: B:133:0x08f7  */
    /* JADX WARN: Code duplicated, block: B:141:0x0980  */
    /* JADX WARN: Code duplicated, block: B:147:0x09a0  */
    /* JADX WARN: Code duplicated, block: B:155:0x0a2d  */
    /* JADX WARN: Code duplicated, block: B:161:0x0a4d  */
    /* JADX WARN: Code duplicated, block: B:169:0x0ade  */
    /* JADX WARN: Code duplicated, block: B:175:0x0afe  */
    /* JADX WARN: Code duplicated, block: B:183:0x0b93  */
    /* JADX WARN: Code duplicated, block: B:189:0x0bb3  */
    /* JADX WARN: Code duplicated, block: B:197:0x0c4c  */
    /* JADX WARN: Code duplicated, block: B:203:0x0c6c  */
    /* JADX WARN: Code duplicated, block: B:211:0x0d09  */
    /* JADX WARN: Code duplicated, block: B:217:0x0d29  */
    /* JADX WARN: Code duplicated, block: B:21:0x0081  */
    /* JADX WARN: Code duplicated, block: B:225:0x0dca  */
    /* JADX WARN: Code duplicated, block: B:231:0x0dea  */
    /* JADX WARN: Code duplicated, block: B:239:0x0e8f  */
    /* JADX WARN: Code duplicated, block: B:23:0x008c  */
    /* JADX WARN: Code duplicated, block: B:245:0x0eaf  */
    /* JADX WARN: Code duplicated, block: B:24:0x0096  */
    /* JADX WARN: Code duplicated, block: B:253:0x0f58  */
    /* JADX WARN: Code duplicated, block: B:259:0x0f78  */
    /* JADX WARN: Code duplicated, block: B:264:0x1039  */
    /* JADX WARN: Code duplicated, block: B:265:0x103d  */
    /* JADX WARN: Code duplicated, block: B:268:0x10a0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:274:0x10ca  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:280:0x10ea  */
    /* JADX WARN: Code duplicated, block: B:283:0x1160  */
    /* JADX WARN: Code duplicated, block: B:286:0x1179  */
    /* JADX WARN: Code duplicated, block: B:292:0x11a3  */
    /* JADX WARN: Code duplicated, block: B:298:0x11c3  */
    /* JADX WARN: Code duplicated, block: B:301:0x1256  */
    /* JADX WARN: Code duplicated, block: B:305:0x126d  */
    /* JADX WARN: Code duplicated, block: B:308:0x1280  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x0199  */
    /* JADX WARN: Code duplicated, block: B:46:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:47:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:50:0x0289  */
    /* JADX WARN: Code duplicated, block: B:53:0x029d  */
    /* JADX WARN: Code duplicated, block: B:54:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:57:0x0389  */
    /* JADX WARN: Code duplicated, block: B:60:0x039d  */
    /* JADX WARN: Code duplicated, block: B:61:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x0524  */
    /* JADX WARN: Code duplicated, block: B:67:0x0538  */
    /* JADX WARN: Code duplicated, block: B:68:0x0544  */
    /* JADX WARN: Code duplicated, block: B:71:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:72:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:74:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:76:0x0607  */
    /* JADX WARN: Code duplicated, block: B:77:0x0647  */
    /* JADX WARN: Code duplicated, block: B:79:0x067b  */
    /* JADX WARN: Code duplicated, block: B:85:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:91:0x071f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0798  */
    private static final Unit SharedDownloadsScreen$lambda$8(Function0 $onNavigateBack, Function1 $onPlayEpisode, DownloadsViewModel $viewModel, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        State stateCollectAsStateWithLifecycle;
        Function0 constructor;
        Function0 constructor2;
        Function0 constructor3;
        Function0 constructor4;
        BoxScope boxScope;
        List<DownloadsViewModel.DownloadAnimeGroup> groups;
        DownloadsViewModel.DownloadFilter selectedFilter;
        int completedCount;
        int activeCount;
        long totalUsedBytes;
        Long availableFreeBytes;
        Set<String> watchedDownloadIds;
        Set<Integer> collapsedAnimeIds;
        Set<DownloadsViewModel.DownloadLanguageKey> collapsedLanguageKeys;
        boolean zIsSelectionMode;
        Set<String> selectedDownloadIds;
        boolean z2;
        boolean z3;
        Object obj;
        Function1 function1;
        boolean z4;
        boolean z5;
        Object obj2;
        Function1 function2;
        boolean z6;
        boolean z7;
        Object obj3;
        Function1 function3;
        Function1 function4;
        boolean z8;
        boolean z9;
        Object obj4;
        Function1 function5;
        boolean z10;
        boolean z11;
        Object obj5;
        Function1 function6;
        boolean z12;
        boolean z13;
        Object obj6;
        Function2 function7;
        boolean z14;
        boolean z15;
        Object obj7;
        Function1 function8;
        boolean z16;
        boolean z17;
        Object obj8;
        Function1 function9;
        boolean z18;
        boolean z19;
        Object obj9;
        Function0 function0;
        boolean z20;
        boolean z21;
        Object obj10;
        Function0 function10;
        boolean z22;
        boolean z23;
        Object obj11;
        Function0 function11;
        boolean z24;
        boolean z25;
        Object obj12;
        Function0 function12;
        boolean z26;
        boolean z27;
        Object obj13;
        boolean z28;
        boolean z29;
        boolean z30;
        Object obj14;
        boolean z31;
        boolean z32;
        Object obj15;
        boolean zChangedInstance;
        int i3;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Function1 function13 = $onPlayEpisode;
        Intrinsics.checkNotNullParameter($onNavigateBack, "onNavigateBack");
        Intrinsics.checkNotNullParameter($viewModel, "viewModel");
        Composer composerStartRestartGroup = $composer.startRestartGroup(-899537004);
        int i4 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i4 |= composerStartRestartGroup.changedInstance($onNavigateBack) ? 4 : 2;
        }
        if (($$default & 2) == 0) {
            if ((iUpdateChangedFlags & 48) == 0) {
                i = i4;
                i2 = composerStartRestartGroup.changedInstance(function13) ? 32 : 16;
            }
            if ((iUpdateChangedFlags & 384) == 0) {
                int i5 = i4;
                if ((iUpdateChangedFlags & 512) == 0) {
                    zChangedInstance = composerStartRestartGroup.changed($viewModel);
                } else {
                    zChangedInstance = composerStartRestartGroup.changedInstance($viewModel);
                }
                if (zChangedInstance) {
                    i3 = 256;
                } else {
                    i3 = 128;
                }
                i4 = i5 | i3;
            }
            if ((i4 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i4 & 1)) {
                if (($$default & 2) != 0) {
                    function13 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-899537004, i4, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.SharedDownloadsScreen (DownloadsScreen.kt:114)");
                }
                stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle($viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                Modifier modifierBackground$default = BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279045389L)), Color.box-impl(ColorKt.Color(4279894016L)), Color.box-impl(ColorKt.Color(4279045389L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierBackground$default);
                constructor = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                Modifier modifierSystemBarsPadding = WindowInsetsPadding_skikoKt.systemBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null));
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSystemBarsPadding);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer2, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                Modifier modifier = PaddingKt.padding-VpY3zN4$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56.0f)), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 48);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
                constructor3 = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer3 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer3, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer3, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer3, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt = ComposableSingletons$DownloadsScreenKt.INSTANCE;
                IconButtonKt.IconButton($onNavigateBack, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$DownloadsScreenKt.lambda$1748406290, composerStartRestartGroup, 1572864 | (14 & i4), 62);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composerStartRestartGroup, 6);
                TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getDownloads_title(Res.string.INSTANCE), composerStartRestartGroup, 0), RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleLarge(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composerStartRestartGroup, 384, 0, 131064);
                composerStartRestartGroup.endNode();
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScope, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
                constructor4 = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor4);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer4 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer4, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer4, Integer.valueOf(iHashCode4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer4, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                boxScope = BoxScopeInstance.INSTANCE;
                if (SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).isLoading()) {
                    composerStartRestartGroup.startReplaceGroup(-626582539);
                    ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(boxScope.align(Modifier.Companion, Alignment.Companion.getCenter()), com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0.0f, 0L, 0, 0.0f, composerStartRestartGroup, 0, 60);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getDownloads().isEmpty()) {
                    composerStartRestartGroup.startReplaceGroup(-626312901);
                    if (SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getShowVipNotice()) {
                        composerStartRestartGroup.startReplaceGroup(-626266277);
                        VipDiscordNoticeKt.VipDownloadsNotice(PaddingKt.padding-3ABfNKs(SizeKt.widthIn-VpY3zN4$default(boxScope.align(Modifier.Companion, Alignment.Companion.getCenter()), 0.0f, Dp.constructor-impl(480.0f), 1, (Object) null), Dp.constructor-impl(20.0f)), composerStartRestartGroup, 0, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-626117539);
                        EmptyDownloadsContent(boxScope.align(Modifier.Companion, Alignment.Companion.getCenter()), composerStartRestartGroup, 0, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-625896416);
                    groups = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getGroups();
                    selectedFilter = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getSelectedFilter();
                    completedCount = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getCompletedCount();
                    activeCount = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getActiveCount();
                    totalUsedBytes = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getTotalUsedBytes();
                    availableFreeBytes = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getAvailableFreeBytes();
                    watchedDownloadIds = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getWatchedDownloadIds();
                    collapsedAnimeIds = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getCollapsedAnimeIds();
                    collapsedLanguageKeys = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getCollapsedLanguageKeys();
                    zIsSelectionMode = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).isSelectionMode();
                    selectedDownloadIds = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getSelectedDownloadIds();
                    if ((i4 & 896) != 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2;
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z3 || objRememberedValue == Composer.Companion.getEmpty()) {
                        KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$1$1 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$1$1($viewModel);
                        groups = groups;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$1$1);
                        obj = downloadsScreenKt$SharedDownloadsScreen$1$1$2$1$1;
                    } else {
                        obj = objRememberedValue;
                    }
                    function1 = (KFunction) obj;
                    if ((i4 & 896) != 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4;
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z5 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list = groups;
                        KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$2$1 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$2$1($viewModel);
                        groups = list;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function1 = function1;
                        composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$2$1);
                        obj2 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$2$1;
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    function2 = (KFunction) obj2;
                    if ((i4 & 896) != 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z6;
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!z7 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list2 = groups;
                        KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$3$1 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$3$1($viewModel);
                        groups = list2;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function1 = function1;
                        function2 = function2;
                        composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$3$1);
                        obj3 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$3$1;
                    } else {
                        obj3 = objRememberedValue3;
                    }
                    function3 = (KFunction) obj3;
                    function4 = function13;
                    if ((i4 & 896) != 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8;
                    Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!z9 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list3 = groups;
                        KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$4$1 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$4$1($viewModel);
                        groups = list3;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function1 = function1;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$4$1);
                        obj4 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$4$1;
                    } else {
                        obj4 = objRememberedValue4;
                    }
                    function5 = (KFunction) obj4;
                    if ((i4 & 896) != 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z10;
                    Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!z11 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list4 = groups;
                        KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$5$1 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$5$1($viewModel);
                        groups = list4;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function1 = function1;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = function5;
                        composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$5$1);
                        obj5 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$5$1;
                    } else {
                        obj5 = objRememberedValue5;
                    }
                    function6 = (KFunction) obj5;
                    if ((i4 & 896) != 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z12;
                    Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (!z13 || objRememberedValue6 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list5 = groups;
                        KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$6$1 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$6$1($viewModel);
                        groups = list5;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function1 = function1;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = function5;
                        function6 = function6;
                        composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$6$1);
                        obj6 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$6$1;
                    } else {
                        obj6 = objRememberedValue6;
                    }
                    function7 = (KFunction) obj6;
                    if ((i4 & 896) != 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14;
                    Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (!z15 || objRememberedValue7 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list6 = groups;
                        KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$7$1 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$7$1($viewModel);
                        groups = list6;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function1 = function1;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = function5;
                        function6 = function6;
                        function7 = function7;
                        composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$7$1);
                        obj7 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$7$1;
                    } else {
                        obj7 = objRememberedValue7;
                    }
                    function8 = (KFunction) obj7;
                    if ((i4 & 896) != 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    z17 = z16;
                    Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (!z17 || objRememberedValue8 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list7 = groups;
                        KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$8$1 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$8$1($viewModel);
                        groups = list7;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function1 = function1;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = function5;
                        function6 = function6;
                        function7 = function7;
                        function8 = function8;
                        composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$8$1);
                        obj8 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$8$1;
                    } else {
                        obj8 = objRememberedValue8;
                    }
                    function9 = (KFunction) obj8;
                    if ((i4 & 896) != 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    z19 = z18;
                    Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (!z19 || objRememberedValue9 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list8 = groups;
                        KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$9$1 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$9$1($viewModel);
                        groups = list8;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function1 = function1;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = function5;
                        function6 = function6;
                        function7 = function7;
                        function8 = function8;
                        function9 = function9;
                        composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$9$1);
                        obj9 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$9$1;
                    } else {
                        obj9 = objRememberedValue9;
                    }
                    function0 = (KFunction) obj9;
                    if ((i4 & 896) != 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    z21 = z20;
                    Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (!z21 || objRememberedValue10 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list9 = groups;
                        KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$10$1 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$10$1($viewModel);
                        groups = list9;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function1 = function1;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = function5;
                        function6 = function6;
                        function7 = function7;
                        function8 = function8;
                        function9 = function9;
                        function0 = function0;
                        composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$10$1);
                        obj10 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$10$1;
                    } else {
                        obj10 = objRememberedValue10;
                    }
                    function10 = (KFunction) obj10;
                    if ((i4 & 896) != 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    z23 = z22;
                    Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (!z23 || objRememberedValue11 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list10 = groups;
                        KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$11$1 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$11$1($viewModel);
                        groups = list10;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function1 = function1;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = function5;
                        function6 = function6;
                        function7 = function7;
                        function8 = function8;
                        function9 = function9;
                        function0 = function0;
                        function10 = function10;
                        composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$11$1);
                        obj11 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$11$1;
                    } else {
                        obj11 = objRememberedValue11;
                    }
                    function11 = (KFunction) obj11;
                    if ((i4 & 896) != 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                        z24 = true;
                    } else {
                        z24 = false;
                    }
                    z25 = z24;
                    Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (!z25 || objRememberedValue12 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list11 = groups;
                        KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$12$1 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$12$1($viewModel);
                        groups = list11;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function1 = function1;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = function5;
                        function6 = function6;
                        function7 = function7;
                        function8 = function8;
                        function9 = function9;
                        function0 = function0;
                        function10 = function10;
                        function11 = function11;
                        composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$12$1);
                        obj12 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$12$1;
                    } else {
                        obj12 = objRememberedValue12;
                    }
                    function12 = (KFunction) obj12;
                    if ((i4 & 896) != 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                        z26 = true;
                    } else {
                        z26 = false;
                    }
                    z27 = z26;
                    Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                    if (!z27 || objRememberedValue13 == Composer.Companion.getEmpty()) {
                        List<DownloadsViewModel.DownloadAnimeGroup> list12 = groups;
                        KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$13$1 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$13$1($viewModel);
                        groups = list12;
                        selectedFilter = selectedFilter;
                        completedCount = completedCount;
                        activeCount = activeCount;
                        totalUsedBytes = totalUsedBytes;
                        availableFreeBytes = availableFreeBytes;
                        watchedDownloadIds = watchedDownloadIds;
                        collapsedAnimeIds = collapsedAnimeIds;
                        collapsedLanguageKeys = collapsedLanguageKeys;
                        zIsSelectionMode = zIsSelectionMode;
                        selectedDownloadIds = selectedDownloadIds;
                        function1 = function1;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = function5;
                        function6 = function6;
                        function7 = function7;
                        function8 = function8;
                        function9 = function9;
                        function0 = function0;
                        function10 = function10;
                        function11 = function11;
                        function12 = function12;
                        composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$13$1);
                        obj13 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$13$1;
                    } else {
                        obj13 = objRememberedValue13;
                    }
                    DownloadsListContent(groups, selectedFilter, completedCount, activeCount, totalUsedBytes, availableFreeBytes, watchedDownloadIds, collapsedAnimeIds, collapsedLanguageKeys, zIsSelectionMode, selectedDownloadIds, function1, function2, function3, function4, function5, function6, function7, function8, function9, function0, function10, function11, function12, (KFunction) obj13, SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).isDeletingSelection(), composerStartRestartGroup, 0, 57344 & (i4 << 9), 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endNode();
                if (SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getErrorMessage() != null) {
                    z28 = true;
                } else {
                    z28 = false;
                }
                AnimatedVisibilityKt.AnimatedVisibility(z28, boxScope2.align(Modifier.Companion, Alignment.Companion.getBottomCenter()), EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(842609778, true, (v2, v3, v4) -> {
                    return SharedDownloadsScreen$lambda$1$1(r7, r8, v2, v3, v4);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 200064, 16);
                composerStartRestartGroup.endNode();
                if (SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getShowLowSpaceWarning()) {
                    composerStartRestartGroup.startReplaceGroup(-1799876489);
                    if ((i4 & 896) != 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                        z31 = true;
                    } else {
                        z31 = false;
                    }
                    z32 = z31;
                    Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                    if (!z32 || objRememberedValue14 == Composer.Companion.getEmpty()) {
                        KFunction downloadsScreenKt$SharedDownloadsScreen$2$1 = new DownloadsScreenKt$SharedDownloadsScreen$2$1($viewModel);
                        composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$2$1);
                        obj15 = downloadsScreenKt$SharedDownloadsScreen$2$1;
                    } else {
                        obj15 = objRememberedValue14;
                    }
                    Function0 function14 = (KFunction) obj15;
                    long j = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface-0d7_KjU();
                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1650207143, true, (v1, v2) -> {
                        return SharedDownloadsScreen$lambda$3(r3, v1, v2);
                    }, composerStartRestartGroup, 54);
                    ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt2 = ComposableSingletons$DownloadsScreenKt.INSTANCE;
                    Function2<Composer, Integer, Unit> function15 = ComposableSingletons$DownloadsScreenKt.f29lambda$1355989469;
                    ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt3 = ComposableSingletons$DownloadsScreenKt.INSTANCE;
                    AlertDialog_skikoKt.AlertDialog-Oix01E0(function14, function2RememberComposableLambda, (Modifier) null, (Function2) null, (Function2) null, function15, ComposableSingletons$DownloadsScreenKt.f30lambda$2107538622, (Shape) null, j, 0L, 0L, 0L, 0.0f, (DialogProperties) null, composerStartRestartGroup, 1769520, 0, 16028);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1799141138);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getShowDeleteSelectionConfirmation()) {
                    composerStartRestartGroup.startReplaceGroup(-1799044852);
                    if ((i4 & 896) != 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                        z29 = true;
                    } else {
                        z29 = false;
                    }
                    z30 = z29;
                    Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                    if (!z30 || objRememberedValue15 == Composer.Companion.getEmpty()) {
                        KFunction downloadsScreenKt$SharedDownloadsScreen$4$1 = new DownloadsScreenKt$SharedDownloadsScreen$4$1($viewModel);
                        composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$4$1);
                        obj14 = downloadsScreenKt$SharedDownloadsScreen$4$1;
                    } else {
                        obj14 = objRememberedValue15;
                    }
                    Function0 function16 = (KFunction) obj14;
                    long j2 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface-0d7_KjU();
                    Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(884302878, true, (v1, v2) -> {
                        return SharedDownloadsScreen$lambda$5(r3, v1, v2);
                    }, composerStartRestartGroup, 54);
                    Function2 function2RememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-484157732, true, (v1, v2) -> {
                        return SharedDownloadsScreen$lambda$6(r5, v1, v2);
                    }, composerStartRestartGroup, 54);
                    ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt4 = ComposableSingletons$DownloadsScreenKt.INSTANCE;
                    AlertDialog_skikoKt.AlertDialog-Oix01E0(function16, function2RememberComposableLambda2, (Modifier) null, function2RememberComposableLambda3, (Function2) null, ComposableSingletons$DownloadsScreenKt.f32lambda$1852618342, ComposableLambdaKt.rememberComposableLambda(1758118649, true, (v1, v2) -> {
                        return SharedDownloadsScreen$lambda$7(r8, v1, v2);
                    }, composerStartRestartGroup, 54), (Shape) null, j2, 0L, 0L, 0L, 0.0f, (DialogProperties) null, composerStartRestartGroup, 1772592, 0, 16020);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1797929906);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function1 function17 = function13;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return SharedDownloadsScreen$lambda$8(r1, r2, r3, r4, r5, v5, v6);
                });
            }
            return Unit.INSTANCE;
        }
        i = i4;
        i2 = 48;
        i4 = i | i2;
        if ((iUpdateChangedFlags & 384) == 0) {
            int i6 = i4;
            if ((iUpdateChangedFlags & 512) == 0) {
                zChangedInstance = composerStartRestartGroup.changed($viewModel);
            } else {
                zChangedInstance = composerStartRestartGroup.changedInstance($viewModel);
            }
            if (zChangedInstance) {
                i3 = 256;
            } else {
                i3 = 128;
            }
            i4 = i6 | i3;
        }
        if ((i4 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i4 & 1)) {
            if (($$default & 2) != 0) {
                function13 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-899537004, i4, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.SharedDownloadsScreen (DownloadsScreen.kt:114)");
            }
            stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle($viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            Modifier modifierBackground$default2 = BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279045389L)), Color.box-impl(ColorKt.Color(4279894016L)), Color.box-impl(ColorKt.Color(4279045389L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierBackground$default2);
            constructor = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer5 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer5, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer5, Integer.valueOf(iHashCode5), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer5, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
            Modifier modifierSystemBarsPadding2 = WindowInsetsPadding_skikoKt.systemBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null));
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSystemBarsPadding2);
            constructor2 = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer6 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer6, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer6, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer6, Integer.valueOf(iHashCode6), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer6, modifierMaterializeModifier6, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            Modifier modifier2 = PaddingKt.padding-VpY3zN4$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56.0f)), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 48);
            int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier2);
            constructor3 = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer7 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer7, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer7, currentCompositionLocalMap7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer7, Integer.valueOf(iHashCode7), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer7, modifierMaterializeModifier7, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt5 = ComposableSingletons$DownloadsScreenKt.INSTANCE;
            IconButtonKt.IconButton($onNavigateBack, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$DownloadsScreenKt.lambda$1748406290, composerStartRestartGroup, 1572864 | (14 & i4), 62);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composerStartRestartGroup, 6);
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getDownloads_title(Res.string.INSTANCE), composerStartRestartGroup, 0), RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleLarge(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composerStartRestartGroup, 384, 0, 131064);
            composerStartRestartGroup.endNode();
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScope2, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default2);
            constructor4 = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor4);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer8 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer8, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer8, currentCompositionLocalMap8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer8, Integer.valueOf(iHashCode8), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer8, modifierMaterializeModifier8, ComposeUiNode.Companion.getSetModifier());
            boxScope = BoxScopeInstance.INSTANCE;
            if (SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).isLoading()) {
                composerStartRestartGroup.startReplaceGroup(-626582539);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(boxScope.align(Modifier.Companion, Alignment.Companion.getCenter()), com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0.0f, 0L, 0, 0.0f, composerStartRestartGroup, 0, 60);
                composerStartRestartGroup.endReplaceGroup();
            } else if (SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getDownloads().isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(-626312901);
                if (SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getShowVipNotice()) {
                    composerStartRestartGroup.startReplaceGroup(-626266277);
                    VipDiscordNoticeKt.VipDownloadsNotice(PaddingKt.padding-3ABfNKs(SizeKt.widthIn-VpY3zN4$default(boxScope.align(Modifier.Companion, Alignment.Companion.getCenter()), 0.0f, Dp.constructor-impl(480.0f), 1, (Object) null), Dp.constructor-impl(20.0f)), composerStartRestartGroup, 0, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-626117539);
                    EmptyDownloadsContent(boxScope.align(Modifier.Companion, Alignment.Companion.getCenter()), composerStartRestartGroup, 0, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-625896416);
                groups = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getGroups();
                selectedFilter = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getSelectedFilter();
                completedCount = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getCompletedCount();
                activeCount = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getActiveCount();
                totalUsedBytes = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getTotalUsedBytes();
                availableFreeBytes = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getAvailableFreeBytes();
                watchedDownloadIds = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getWatchedDownloadIds();
                collapsedAnimeIds = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getCollapsedAnimeIds();
                collapsedLanguageKeys = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getCollapsedLanguageKeys();
                zIsSelectionMode = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).isSelectionMode();
                selectedDownloadIds = SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getSelectedDownloadIds();
                if ((i4 & 896) != 256) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                z3 = z2;
                Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                if (z3) {
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$1$2 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$1$1($viewModel);
                    groups = groups;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$1$2);
                    obj = downloadsScreenKt$SharedDownloadsScreen$1$1$2$1$2;
                } else {
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$1$3 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$1$1($viewModel);
                    groups = groups;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$1$3);
                    obj = downloadsScreenKt$SharedDownloadsScreen$1$1$2$1$3;
                }
                function1 = (KFunction) obj;
                if ((i4 & 896) != 256) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                z5 = z4;
                Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list13 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$2$2 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$2$1($viewModel);
                    groups = list13;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$2$2);
                    obj2 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$2$2;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list14 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$2$3 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$2$1($viewModel);
                    groups = list14;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$2$3);
                    obj2 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$2$3;
                }
                function2 = (KFunction) obj2;
                if ((i4 & 896) != 256) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                z7 = z6;
                Object objRememberedValue18 = composerStartRestartGroup.rememberedValue();
                if (z7) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list15 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$3$2 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$3$1($viewModel);
                    groups = list15;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$3$2);
                    obj3 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$3$2;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list16 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$3$3 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$3$1($viewModel);
                    groups = list16;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$3$3);
                    obj3 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$3$3;
                }
                function3 = (KFunction) obj3;
                function4 = function13;
                if ((i4 & 896) != 256) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                z9 = z8;
                Object objRememberedValue19 = composerStartRestartGroup.rememberedValue();
                if (z9) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list17 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$4$2 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$4$1($viewModel);
                    groups = list17;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$4$2);
                    obj4 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$4$2;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list18 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$4$3 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$4$1($viewModel);
                    groups = list18;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$4$3);
                    obj4 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$4$3;
                }
                function5 = (KFunction) obj4;
                if ((i4 & 896) != 256) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                z11 = z10;
                Object objRememberedValue20 = composerStartRestartGroup.rememberedValue();
                if (z11) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list19 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$5$2 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$5$1($viewModel);
                    groups = list19;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$5$2);
                    obj5 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$5$2;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list110 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$5$3 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$5$1($viewModel);
                    groups = list110;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$5$3);
                    obj5 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$5$3;
                }
                function6 = (KFunction) obj5;
                if ((i4 & 896) != 256) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                z13 = z12;
                Object objRememberedValue21 = composerStartRestartGroup.rememberedValue();
                if (z13) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list20 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$6$2 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$6$1($viewModel);
                    groups = list20;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$6$2);
                    obj6 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$6$2;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list21 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$6$3 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$6$1($viewModel);
                    groups = list21;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$6$3);
                    obj6 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$6$3;
                }
                function7 = (KFunction) obj6;
                if ((i4 & 896) != 256) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                z15 = z14;
                Object objRememberedValue22 = composerStartRestartGroup.rememberedValue();
                if (z15) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list22 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$7$2 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$7$1($viewModel);
                    groups = list22;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$7$2);
                    obj7 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$7$2;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list23 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$7$3 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$7$1($viewModel);
                    groups = list23;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$7$3);
                    obj7 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$7$3;
                }
                function8 = (KFunction) obj7;
                if ((i4 & 896) != 256) {
                    z16 = true;
                } else {
                    z16 = true;
                }
                z17 = z16;
                Object objRememberedValue23 = composerStartRestartGroup.rememberedValue();
                if (z17) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list24 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$8$2 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$8$1($viewModel);
                    groups = list24;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$8$2);
                    obj8 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$8$2;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list25 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$8$3 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$8$1($viewModel);
                    groups = list25;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$8$3);
                    obj8 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$8$3;
                }
                function9 = (KFunction) obj8;
                if ((i4 & 896) != 256) {
                    z18 = true;
                } else {
                    z18 = true;
                }
                z19 = z18;
                Object objRememberedValue24 = composerStartRestartGroup.rememberedValue();
                if (z19) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list26 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$9$2 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$9$1($viewModel);
                    groups = list26;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    function9 = function9;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$9$2);
                    obj9 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$9$2;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list27 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$9$3 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$9$1($viewModel);
                    groups = list27;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    function9 = function9;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$9$3);
                    obj9 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$9$3;
                }
                function0 = (KFunction) obj9;
                if ((i4 & 896) != 256) {
                    z20 = true;
                } else {
                    z20 = true;
                }
                z21 = z20;
                Object objRememberedValue110 = composerStartRestartGroup.rememberedValue();
                if (z21) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list28 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$10$2 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$10$1($viewModel);
                    groups = list28;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    function9 = function9;
                    function0 = function0;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$10$2);
                    obj10 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$10$2;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list29 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$10$3 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$10$1($viewModel);
                    groups = list29;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    function9 = function9;
                    function0 = function0;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$10$3);
                    obj10 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$10$3;
                }
                function10 = (KFunction) obj10;
                if ((i4 & 896) != 256) {
                    z22 = true;
                } else {
                    z22 = true;
                }
                z23 = z22;
                Object objRememberedValue111 = composerStartRestartGroup.rememberedValue();
                if (z23) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list111 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$11$2 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$11$1($viewModel);
                    groups = list111;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    function9 = function9;
                    function0 = function0;
                    function10 = function10;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$11$2);
                    obj11 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$11$2;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list112 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$11$3 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$11$1($viewModel);
                    groups = list112;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    function9 = function9;
                    function0 = function0;
                    function10 = function10;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$11$3);
                    obj11 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$11$3;
                }
                function11 = (KFunction) obj11;
                if ((i4 & 896) != 256) {
                    z24 = true;
                } else {
                    z24 = true;
                }
                z25 = z24;
                Object objRememberedValue112 = composerStartRestartGroup.rememberedValue();
                if (z25) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list113 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$12$2 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$12$1($viewModel);
                    groups = list113;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    function9 = function9;
                    function0 = function0;
                    function10 = function10;
                    function11 = function11;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$12$2);
                    obj12 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$12$2;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list114 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$12$3 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$12$1($viewModel);
                    groups = list114;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    function9 = function9;
                    function0 = function0;
                    function10 = function10;
                    function11 = function11;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$12$3);
                    obj12 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$12$3;
                }
                function12 = (KFunction) obj12;
                if ((i4 & 896) != 256) {
                    z26 = true;
                } else {
                    z26 = true;
                }
                z27 = z26;
                Object objRememberedValue113 = composerStartRestartGroup.rememberedValue();
                if (z27) {
                    List<DownloadsViewModel.DownloadAnimeGroup> list115 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$13$2 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$13$1($viewModel);
                    groups = list115;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    function9 = function9;
                    function0 = function0;
                    function10 = function10;
                    function11 = function11;
                    function12 = function12;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$13$2);
                    obj13 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$13$2;
                } else {
                    List<DownloadsViewModel.DownloadAnimeGroup> list116 = groups;
                    KFunction downloadsScreenKt$SharedDownloadsScreen$1$1$2$13$3 = new DownloadsScreenKt$SharedDownloadsScreen$1$1$2$13$1($viewModel);
                    groups = list116;
                    selectedFilter = selectedFilter;
                    completedCount = completedCount;
                    activeCount = activeCount;
                    totalUsedBytes = totalUsedBytes;
                    availableFreeBytes = availableFreeBytes;
                    watchedDownloadIds = watchedDownloadIds;
                    collapsedAnimeIds = collapsedAnimeIds;
                    collapsedLanguageKeys = collapsedLanguageKeys;
                    zIsSelectionMode = zIsSelectionMode;
                    selectedDownloadIds = selectedDownloadIds;
                    function1 = function1;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    function9 = function9;
                    function0 = function0;
                    function10 = function10;
                    function11 = function11;
                    function12 = function12;
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$1$1$2$13$3);
                    obj13 = downloadsScreenKt$SharedDownloadsScreen$1$1$2$13$3;
                }
                DownloadsListContent(groups, selectedFilter, completedCount, activeCount, totalUsedBytes, availableFreeBytes, watchedDownloadIds, collapsedAnimeIds, collapsedLanguageKeys, zIsSelectionMode, selectedDownloadIds, function1, function2, function3, function4, function5, function6, function7, function8, function9, function0, function10, function11, function12, (KFunction) obj13, SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).isDeletingSelection(), composerStartRestartGroup, 0, 57344 & (i4 << 9), 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endNode();
            if (SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getErrorMessage() != null) {
                z28 = true;
            } else {
                z28 = false;
            }
            AnimatedVisibilityKt.AnimatedVisibility(z28, boxScope3.align(Modifier.Companion, Alignment.Companion.getBottomCenter()), EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(842609778, true, (v2, v3, v4) -> {
                return SharedDownloadsScreen$lambda$1$1(r7, r8, v2, v3, v4);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 200064, 16);
            composerStartRestartGroup.endNode();
            if (SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getShowLowSpaceWarning()) {
                composerStartRestartGroup.startReplaceGroup(-1799876489);
                if ((i4 & 896) != 256) {
                    z31 = true;
                } else {
                    z31 = true;
                }
                z32 = z31;
                Object objRememberedValue114 = composerStartRestartGroup.rememberedValue();
                if (z32) {
                    KFunction downloadsScreenKt$SharedDownloadsScreen$2$2 = new DownloadsScreenKt$SharedDownloadsScreen$2$1($viewModel);
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$2$2);
                    obj15 = downloadsScreenKt$SharedDownloadsScreen$2$2;
                } else {
                    KFunction downloadsScreenKt$SharedDownloadsScreen$2$3 = new DownloadsScreenKt$SharedDownloadsScreen$2$1($viewModel);
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$2$3);
                    obj15 = downloadsScreenKt$SharedDownloadsScreen$2$3;
                }
                Function0 function18 = (KFunction) obj15;
                long j3 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface-0d7_KjU();
                Function2 function2RememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(1650207143, true, (v1, v2) -> {
                    return SharedDownloadsScreen$lambda$3(r3, v1, v2);
                }, composerStartRestartGroup, 54);
                ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt6 = ComposableSingletons$DownloadsScreenKt.INSTANCE;
                Function2<Composer, Integer, Unit> function19 = ComposableSingletons$DownloadsScreenKt.f29lambda$1355989469;
                ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt7 = ComposableSingletons$DownloadsScreenKt.INSTANCE;
                AlertDialog_skikoKt.AlertDialog-Oix01E0(function18, function2RememberComposableLambda4, (Modifier) null, (Function2) null, (Function2) null, function19, ComposableSingletons$DownloadsScreenKt.f30lambda$2107538622, (Shape) null, j3, 0L, 0L, 0L, 0.0f, (DialogProperties) null, composerStartRestartGroup, 1769520, 0, 16028);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1799141138);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (SharedDownloadsScreen$lambda$0(stateCollectAsStateWithLifecycle).getShowDeleteSelectionConfirmation()) {
                composerStartRestartGroup.startReplaceGroup(-1799044852);
                if ((i4 & 896) != 256) {
                    z29 = true;
                } else {
                    z29 = true;
                }
                z30 = z29;
                Object objRememberedValue115 = composerStartRestartGroup.rememberedValue();
                if (z30) {
                    KFunction downloadsScreenKt$SharedDownloadsScreen$4$2 = new DownloadsScreenKt$SharedDownloadsScreen$4$1($viewModel);
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$4$2);
                    obj14 = downloadsScreenKt$SharedDownloadsScreen$4$2;
                } else {
                    KFunction downloadsScreenKt$SharedDownloadsScreen$4$3 = new DownloadsScreenKt$SharedDownloadsScreen$4$1($viewModel);
                    composerStartRestartGroup.updateRememberedValue(downloadsScreenKt$SharedDownloadsScreen$4$3);
                    obj14 = downloadsScreenKt$SharedDownloadsScreen$4$3;
                }
                Function0 function110 = (KFunction) obj14;
                long j4 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface-0d7_KjU();
                Function2 function2RememberComposableLambda5 = ComposableLambdaKt.rememberComposableLambda(884302878, true, (v1, v2) -> {
                    return SharedDownloadsScreen$lambda$5(r3, v1, v2);
                }, composerStartRestartGroup, 54);
                Function2 function2RememberComposableLambda6 = ComposableLambdaKt.rememberComposableLambda(-484157732, true, (v1, v2) -> {
                    return SharedDownloadsScreen$lambda$6(r5, v1, v2);
                }, composerStartRestartGroup, 54);
                ComposableSingletons$DownloadsScreenKt composableSingletons$DownloadsScreenKt8 = ComposableSingletons$DownloadsScreenKt.INSTANCE;
                AlertDialog_skikoKt.AlertDialog-Oix01E0(function110, function2RememberComposableLambda5, (Modifier) null, function2RememberComposableLambda6, (Function2) null, ComposableSingletons$DownloadsScreenKt.f32lambda$1852618342, ComposableLambdaKt.rememberComposableLambda(1758118649, true, (v1, v2) -> {
                    return SharedDownloadsScreen$lambda$7(r8, v1, v2);
                }, composerStartRestartGroup, 54), (Shape) null, j4, 0L, 0L, 0L, 0.0f, (DialogProperties) null, composerStartRestartGroup, 1772592, 0, 16020);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1797929906);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function1 function111 = function13;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return SharedDownloadsScreen$lambda$8(r1, r2, r3, r4, r5, v5, v6);
            });
        }
        return Unit.INSTANCE;
    }

    private static final Unit DownloadItemCard$lambda$3$0(MutableState $isFocused$delegate, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $isFocused$delegate.setValue(Boolean.valueOf(it.isFocused()));
        return Unit.INSTANCE;
    }
}
