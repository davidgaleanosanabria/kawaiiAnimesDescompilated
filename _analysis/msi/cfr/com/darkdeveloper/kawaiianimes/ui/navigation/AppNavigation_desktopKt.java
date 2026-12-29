/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.DurationBasedAnimationSpec
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.animation.core.InfiniteRepeatableSpec
 *  androidx.compose.animation.core.InfiniteTransition
 *  androidx.compose.animation.core.InfiniteTransitionKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.TooltipArea_desktopKt
 *  androidx.compose.foundation.TooltipPlacement
 *  androidx.compose.foundation.TooltipPlacement$CursorPoint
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
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.RefreshKt
 *  androidx.compose.material3.DividerKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.IntState
 *  androidx.compose.runtime.LongState
 *  androidx.compose.runtime.MutableIntState
 *  androidx.compose.runtime.MutableLongState
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.ProvidedValue
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotIntStateKt
 *  androidx.compose.runtime.SnapshotLongStateKt
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.runtime.saveable.RememberSaveableKt
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.BlurKt
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEventType
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.compose.ui.input.key.KeyInputModifierKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.DpOffset
 *  androidx.compose.ui.unit.TextUnitKt
 *  androidx.lifecycle.ViewModelStore
 *  androidx.lifecycle.ViewModelStoreOwner
 *  androidx.lifecycle.compose.FlowExtKt
 *  androidx.lifecycle.viewmodel.CreationExtras
 *  androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.reflect.KClass
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.scope.Scope
 *  org.koin.viewmodel.CreationExtrasExtKt
 *  org.koin.viewmodel.GetViewModelKt
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.DurationBasedAnimationSpec;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.TooltipArea_desktopKt;
import androidx.compose.foundation.TooltipPlacement;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.RefreshKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.LongState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.BlurKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeWithAnime;
import com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem;
import com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository;
import com.darkdeveloper.kawaiianimes.ui.auth.DesktopWelcomeScreenKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffects;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffectsKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGiftDialogKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingDialogKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasNavPalette;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import com.darkdeveloper.kawaiianimes.ui.components.RailFocusKt;
import com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel;
import com.darkdeveloper.kawaiianimes.ui.downloads.PlatformDownloadsScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.explore.PlatformExploreScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.genres.DesktopGenresScreenKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeRefreshBus;
import com.darkdeveloper.kawaiianimes.ui.home.HomeRefreshBusKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeScreenKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel;
import com.darkdeveloper.kawaiianimes.ui.home.RefreshOutcome;
import com.darkdeveloper.kawaiianimes.ui.home.RefreshOverlayKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.AnimeListKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigation_desktopKt$HomeContent$lambda$11$;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppTab;
import com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigation_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.DesktopRailKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.DownloadActivity;
import com.darkdeveloper.kawaiianimes.ui.navigation.DownloadedPlaybackKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.GenreResultsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.KawaiiPointsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.LanguageSelectionKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.LoginKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.PlayerKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.ProfileListKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.RailItem;
import com.darkdeveloper.kawaiianimes.ui.navigation.RailItems;
import com.darkdeveloper.kawaiianimes.ui.navigation.RegisterKey;
import com.darkdeveloper.kawaiianimes.ui.profile.PlatformProfileScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListType;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel;
import com.darkdeveloper.kawaiianimes.ui.search.SearchScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.settings.PlatformSettingsScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel;
import java.lang.invoke.LambdaMetafactory;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000j\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a'\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0003b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u00a2\u0006\u0002\u0010\u0007\u001a'\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u00a2\u0006\u0002\u0010\u0007\u001a'\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0003b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u00a2\u0006\u0002\u0010\u0010\u001a9\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0003b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u00a2\u0006\u0002\u0010\u0017\u001a\u001f\u0010\u0019\u001a\u00020\u0004H\u0003b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u00a2\u0006\u0002\u0010\u001a\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b\u00b2\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u008e\u0002\u00b2\u0006\n\u0010 \u001a\u00020\u0013X\u008a\u0084\u0002\u00b2\u0006\f\u0010!\u001a\u0004\u0018\u00010\"X\u008a\u0084\u0002\u00b2\u0006\n\u0010#\u001a\u00020\u0013X\u008a\u0084\u0002\u00b2\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002\u00b2\u0006\n\u0010&\u001a\u00020\u0013X\u008a\u008e\u0002\u00b2\u0006\n\u0010'\u001a\u00020(X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u0084\u0002\u00b2\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u0016\u001a\u00020\u0015X\u008a\u008e\u0002\u00b2\u0006\n\u0010)\u001a\u00020*X\u008a\u0084\u0002\u00b2\u0006\n\u0010+\u001a\u00020,X\u008a\u0084\u0002\u00b2\u0006\n\u0010-\u001a\u00020,X\u008a\u0084\u0002"}, d2={"desktopItems", "", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppTab;", "DesktopLoginGate", "", "navigator", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator;", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "HomeContent", "RailRefreshButton", "bus", "Lcom/darkdeveloper/kawaiianimes/ui/home/HomeRefreshBus;", "(Lcom/darkdeveloper/kawaiianimes/ui/home/HomeRefreshBus;Landroidx/compose/runtime/Composer;I)V", "UpdateStatus", "refreshing", "", "lastUpdated", "", "now", "(ZLjava/lang/Long;JLandroidx/compose/runtime/Composer;I)V", "IS_MAC", "RefreshShortcuts", "(Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "sessionState", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;", "selectedId", "", "homeRefreshing", "refreshOutcome", "Lcom/darkdeveloper/kawaiianimes/ui/home/RefreshOutcome;", "premium", "activity", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity;", "railFocused", "railIndex", "", "angle", "", "tint", "Landroidx/compose/ui/graphics/Color;", "dot"})
@SourceDebugExtension(value={"SMAP\nAppNavigation.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppNavigation.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigation_desktopKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Inject.kt\norg/koin/compose/InjectKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n+ 6 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 7 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 8 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 13 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 14 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 15 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 16 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 17 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 18 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 19 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotLongStateKt__SnapshotLongStateKt\n+ 20 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,436:1\n1047#2,6:437\n1047#2,6:443\n1128#2,3:454\n1131#2,3:458\n1047#2,6:462\n1128#2,3:474\n1131#2,3:478\n1047#2,6:491\n1047#2,6:497\n1047#2,6:503\n1128#2,3:514\n1131#2,3:518\n1128#2,3:526\n1131#2,3:530\n1047#2,3:533\n1050#2,3:541\n1047#2,6:550\n1047#2,6:556\n1047#2,6:562\n1047#2,6:568\n1047#2,6:574\n1047#2,6:580\n1047#2,6:739\n1047#2,6:777\n1047#2,6:850\n1047#2,6:856\n1047#2,6:862\n1047#2,6:868\n1047#2,6:874\n1047#2,6:880\n1047#2,6:886\n1047#2,6:892\n1047#2,6:898\n1047#2,6:904\n1047#2,6:920\n1047#2,6:926\n1047#2,6:932\n1047#2,6:938\n1047#2,6:944\n1047#2,6:950\n1047#2,6:956\n1047#2,6:972\n1047#2,6:978\n1047#2,6:994\n1047#2,6:1015\n1047#2,6:1021\n1047#2,6:1093\n90#3:449\n88#3,4:450\n92#3:457\n90#3:469\n88#3,4:470\n92#3:477\n90#3:509\n88#3,4:510\n92#3:517\n90#3:521\n88#3,4:522\n92#3:529\n75#4:461\n75#4:468\n75#4:783\n54#5:481\n48#5,9:482\n54#5:910\n48#5,9:911\n54#5:962\n48#5,9:963\n54#5:984\n48#5,9:985\n49#6:536\n51#6:540\n45#7:537\n49#7:539\n105#8:538\n1459#9,2:544\n1474#9,4:546\n363#9,7:729\n296#9,2:736\n142#10:586\n225#10:587\n142#10:592\n142#10:625\n142#10:659\n142#10:664\n142#10:669\n142#10:738\n142#10:784\n142#10:817\n142#10:1000\n142#10:1013\n142#10:1014\n142#10:1027\n142#10:1060\n142#10:1092\n142#10:1103\n142#10:1104\n53#11,3:588\n1#12:591\n87#13:593\n84#13,9:594\n94#13:668\n87#13:1028\n84#13,9:1029\n94#13:1108\n81#14,6:603\n88#14,6:618\n81#14,6:637\n88#14,6:652\n96#14:662\n96#14:667\n81#14,6:681\n88#14,6:696\n96#14:705\n81#14,6:755\n88#14,6:770\n81#14,6:795\n88#14,6:810\n81#14,6:828\n88#14,6:843\n96#14:1003\n96#14:1007\n96#14:1011\n81#14,6:1038\n88#14,6:1053\n81#14,6:1070\n88#14,6:1085\n96#14:1101\n96#14:1107\n402#15,9:609\n411#15:624\n402#15,9:643\n411#15:658\n412#15,2:660\n412#15,2:665\n402#15,9:687\n411#15,3:702\n402#15,9:761\n411#15:776\n402#15,9:801\n411#15:816\n402#15,9:834\n411#15:849\n412#15,2:1001\n412#15,2:1005\n412#15,2:1009\n402#15,9:1044\n411#15:1059\n402#15,9:1076\n411#15:1091\n412#15,2:1099\n412#15,2:1105\n99#16:626\n95#16,10:627\n106#16:663\n99#16:670\n95#16,10:671\n106#16:706\n99#16:745\n96#16,9:746\n106#16:1012\n85#17:707\n85#17:708\n117#17,2:709\n85#17:711\n85#17:712\n85#17:713\n85#17:714\n85#17:715\n117#17,2:716\n85#17:721\n85#17:722\n85#17:726\n85#17:727\n85#17:728\n78#18:718\n111#18,2:719\n79#19:723\n112#19,2:724\n70#20:785\n67#20,9:786\n70#20:818\n67#20,9:819\n77#20:1004\n77#20:1008\n70#20:1061\n68#20,8:1062\n77#20:1102\n*S KotlinDebug\n*F\n+ 1 AppNavigation.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigation_desktopKt\n*L\n114#1:437,6\n115#1:443,6\n121#1:454,3\n121#1:458,3\n129#1:462,6\n131#1:474,3\n131#1:478,3\n135#1:491,6\n138#1:497,6\n141#1:503,6\n146#1:514,3\n146#1:518,3\n148#1:526,3\n148#1:530,3\n149#1:533,3\n149#1:541,3\n153#1:550,6\n157#1:556,6\n158#1:562,6\n159#1:568,6\n306#1:574,6\n307#1:580,6\n170#1:739,6\n206#1:777,6\n223#1:850,6\n224#1:856,6\n232#1:862,6\n241#1:868,6\n242#1:874,6\n250#1:880,6\n255#1:886,6\n258#1:892,6\n259#1:898,6\n262#1:904,6\n266#1:920,6\n267#1:926,6\n268#1:932,6\n269#1:938,6\n270#1:944,6\n271#1:950,6\n272#1:956,6\n276#1:972,6\n277#1:978,6\n283#1:994,6\n355#1:1015,6\n357#1:1021,6\n371#1:1093,6\n121#1:449\n121#1:450,4\n121#1:457\n131#1:469\n131#1:470,4\n131#1:477\n146#1:509\n146#1:510,4\n146#1:517\n148#1:521\n148#1:522,4\n148#1:529\n124#1:461\n130#1:468\n213#1:783\n132#1:481\n132#1:482,9\n265#1:910\n265#1:911,9\n275#1:962\n275#1:963,9\n282#1:984\n282#1:985,9\n150#1:536\n150#1:540\n150#1:537\n150#1:539\n150#1:538\n152#1:544,2\n152#1:546,4\n160#1:729,7\n206#1:736,2\n346#1:586\n346#1:587\n403#1:592\n404#1:625\n405#1:659\n415#1:664\n431#1:669\n210#1:738\n215#1:784\n220#1:817\n291#1:1000\n351#1:1013\n352#1:1014\n358#1:1027\n362#1:1060\n371#1:1092\n374#1:1103\n376#1:1104\n346#1:588,3\n403#1:593\n403#1:594,9\n403#1:668\n348#1:1028\n348#1:1029,9\n348#1:1108\n403#1:603,6\n403#1:618,6\n404#1:637,6\n404#1:652,6\n404#1:662\n403#1:667\n431#1:681,6\n431#1:696,6\n431#1:705\n169#1:755,6\n169#1:770,6\n219#1:795,6\n219#1:810,6\n220#1:828,6\n220#1:843,6\n220#1:1003\n219#1:1007\n169#1:1011\n348#1:1038,6\n348#1:1053,6\n360#1:1070,6\n360#1:1085,6\n360#1:1101\n348#1:1107\n403#1:609,9\n403#1:624\n404#1:643,9\n404#1:658\n404#1:660,2\n403#1:665,2\n431#1:687,9\n431#1:702,3\n169#1:761,9\n169#1:776\n219#1:801,9\n219#1:816\n220#1:834,9\n220#1:849\n220#1:1001,2\n219#1:1005,2\n169#1:1009,2\n348#1:1044,9\n348#1:1059\n360#1:1076,9\n360#1:1091\n360#1:1099,2\n348#1:1105,2\n404#1:626\n404#1:627,10\n404#1:663\n431#1:670\n431#1:671,10\n431#1:706\n169#1:745\n169#1:746,9\n169#1:1012\n122#1:707\n129#1:708\n129#1:709,2\n133#1:711\n134#1:712\n147#1:713\n149#1:714\n157#1:715\n157#1:716,2\n304#1:721\n305#1:722\n315#1:726\n325#1:727\n392#1:728\n158#1:718\n158#1:719,2\n306#1:723\n306#1:724,2\n219#1:785\n219#1:786,9\n220#1:818\n220#1:819,9\n220#1:1004\n219#1:1008\n360#1:1061\n360#1:1062,8\n360#1:1102\n*E\n"})
public final class AppNavigation_desktopKt {
    private static final List<AppTab> desktopItems;
    private static final boolean IS_MAC;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=408190007, startOffset=5441, endOffset=5636)
    private static final void DesktopLoginGate(AppNavigator navigator, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(408190007);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)navigator) : $composer.changedInstance((Object)navigator)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            Object object;
            void var3_3;
            Object object2;
            Function0 $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)408190007, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.DesktopLoginGate (AppNavigation.desktop.kt:111)");
            }
            Composer composer = $composer;
            boolean invalid$iv = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)navigator);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Function0 value$iv = () -> AppNavigation_desktopKt.DesktopLoginGate$lambda$0$0(navigator);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            Function0 function0 = $this$cache$iv = (Function0)object2;
            $this$cache$iv = $composer;
            invalid$iv = ($dirty & 0xE) == 4 || (var3_3 & 8) != 0 && $composer.changedInstance((Object)navigator);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Function0 function02;
                function0 = function02 = function0;
                Function0 value$iv = () -> AppNavigation_desktopKt.DesktopLoginGate$lambda$1$0(navigator);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            composer = (Function0)object;
            DesktopWelcomeScreenKt.DesktopWelcomeScreen((Function0<Unit>)function0, (Function0<Unit>)composer, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            AppNavigator appNavigator;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AppNavigation_desktopKt.DesktopLoginGate$lambda$2(appNavigator, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=615436177, startOffset=5657, endOffset=13849)
    public static final void HomeContent(AppNavigator navigator, Composer $composer, int $changed) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)navigator, (String)"navigator");
        $composer = $composer.startRestartGroup(615436177);
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= (($changed & 8) == 0 ? $composer.changed((Object)navigator) : $composer.changedInstance((Object)navigator)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty2 & 3) != 2, $dirty2 & 1)) {
            void var3_8;
            Function0 function0;
            MutableState mutableState;
            Object object;
            Object object2;
            MutableState value$iv;
            Object object3;
            Composer $this$cache$iv;
            Object $this$associateWithTo$iv$iv;
            Object object4;
            Object value$iv2;
            Flow $this$unsafeTransform$iv$iv;
            Map $this$cache$iv2;
            Flow<List<DownloadedEpisode>> flow;
            void $this$cache$iv$iv;
            Object object5;
            void $this$cache$iv$iv2;
            Object object6;
            Object object7;
            Object object8;
            Object value$iv3;
            Object $this$cache$iv3;
            Object object9;
            void $this$cache$iv$iv3;
            boolean bl;
            Object object10;
            Function0 value$iv4;
            boolean bl2;
            Function0 this_$iv3;
            Object[] objectArray;
            Object value$iv$iv;
            Object[] $this$cache$iv$iv4;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)615436177, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.HomeContent (AppNavigation.desktop.kt:119)");
            }
            Composer $composer$iv = $composer;
            Scope scope$iv2 = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
            Composer composer = $composer$iv;
            boolean invalid$iv$iv2 = $composer$iv.changed(null) | $composer$iv.changed((Object)scope$iv2);
            Object[] it$iv$iv = $this$cache$iv$iv4.rememberedValue();
            if (invalid$iv$iv2 || it$iv$iv == Composer.Companion.getEmpty()) {
                value$iv$iv = Scope.get$default((Scope)scope$iv2, (KClass)Reflection.getOrCreateKotlinClass(SessionManager.class), null, null, (int)4, null);
                $this$cache$iv$iv4.updateRememberedValue(value$iv$iv);
                objectArray = value$iv$iv;
            } else {
                objectArray = it$iv$iv;
            }
            $this$cache$iv$iv4 = objectArray;
            Object[] objectArray2 = objectArray;
            SessionManager sessionManager = (SessionManager)objectArray;
            State state2 = FlowExtKt.collectAsStateWithLifecycle(sessionManager.getSessionState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            scope$iv2 = state2;
            scope$iv2 = state2;
            scope$iv2 = state2;
            if (!((SessionState)state2.getValue() instanceof SessionState.LoggedIn)) {
                $composer.startReplaceGroup(-1271312622);
                $composer$iv = (CompositionLocal)ChristmasGiftDialogKt.getLocalChristmasGiftActive();
                Composer composer2 = $composer;
                Object invalid$iv$iv2 = composer2.consume((CompositionLocal)this_$iv3);
                boolean scope$iv2 = (Boolean)invalid$iv$iv2 == false;
                $composer.endReplaceGroup();
                bl2 = scope$iv2;
            } else {
                $composer.startReplaceGroup(-755984381);
                $composer.endReplaceGroup();
                bl2 = false;
            }
            if (bl2) {
                $composer.startReplaceGroup(-755950121);
                AppNavigation_desktopKt.DesktopLoginGate(navigator, $composer, AppNavigator.$stable | 0xE & $dirty2);
                $composer.endReplaceGroup();
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> AppNavigation_desktopKt.HomeContent$lambda$1(navigator, $changed, arg_0, arg_1));
                    return;
                }
                return;
            }
            $composer.startReplaceGroup(-755894383);
            $composer.endReplaceGroup();
            Object[] objectArray3 = new Object[]{};
            Composer $this$cache$iv4 = $composer;
            Object it$iv = $this$cache$iv4.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                objectArray3 = objectArray2 = objectArray3;
                value$iv4 = AppNavigation_desktopKt::HomeContent$lambda$2$0;
                $this$cache$iv4.updateRememberedValue((Object)value$iv4);
                object10 = value$iv4;
            } else {
                object10 = it$iv;
            }
            this_$iv3 = (Function0)object10;
            MutableState selectedId$delegate = (MutableState)RememberSaveableKt.rememberSaveable((Object[])objectArray3, (Function0)this_$iv3, (Composer)$composer, (int)48);
            if (Intrinsics.areEqual((Object)AppNavigation_desktopKt.HomeContent$lambda$3((MutableState<String>)selectedId$delegate), (Object)"home")) {
                void this_$iv2;
                $composer.startReplaceGroup(-1271304488);
                $this$cache$iv4 = (CompositionLocal)AppNavigationKt.getLocalHomeChristmasGreetingEnabled();
                Composer $dirty2 = $composer;
                value$iv$iv = $dirty2.consume((CompositionLocal)this_$iv2);
                boolean this_$iv3 = (Boolean)value$iv$iv;
                $composer.endReplaceGroup();
                bl = this_$iv3;
            } else {
                $composer.startReplaceGroup(-755732227);
                $composer.endReplaceGroup();
                bl = false;
            }
            ChristmasGreetingDialogKt.ChristmasGreetingHost(bl, $composer, 0, 0);
            Composer $composer$iv2 = $composer;
            Scope scope$iv3 = KoinApplicationKt.currentKoinScope((Composer)$composer$iv2, (int)0);
            value$iv4 = $composer$iv2;
            boolean invalid$iv$iv3 = $composer$iv2.changed(null) | $composer$iv2.changed((Object)scope$iv3);
            Object it$iv$iv2 = $this$cache$iv$iv3.rememberedValue();
            if (invalid$iv$iv3 || it$iv$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv$iv2 = Scope.get$default((Scope)scope$iv3, (KClass)Reflection.getOrCreateKotlinClass(HomeRefreshBus.class), null, null, (int)4, null);
                $this$cache$iv$iv3.updateRememberedValue(value$iv$iv2);
                object9 = value$iv$iv2;
            } else {
                object9 = it$iv$iv2;
            }
            Object object11 = object9;
            Object object12 = object9;
            HomeRefreshBus refreshBus = (HomeRefreshBus)object9;
            Composer $composer$iv3 = $composer;
            ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv3, LocalViewModelStoreOwner.$stable);
            if (viewModelStoreOwner == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
            CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
            Scope scope$iv4 = KoinApplicationKt.currentKoinScope((Composer)$composer$iv3, (int)0);
            objectArray2 = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(HomeViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)scope$iv4, null);
            HomeViewModel homeViewModel = (HomeViewModel)objectArray2;
            State homeRefreshing$delegate = FlowExtKt.collectAsStateWithLifecycle(homeViewModel.isRefreshing(), null, null, null, (Composer)$composer, (int)0, (int)7);
            State refreshOutcome$delegate = FlowExtKt.collectAsStateWithLifecycle(homeViewModel.getRefreshOutcome(), null, null, null, (Composer)$composer, (int)0, (int)7);
            HomeViewModel homeViewModel2 = homeViewModel;
            Object object13 = refreshBus;
            extras$iv = $composer;
            boolean invalid$iv = $composer.changedInstance((Object)refreshBus) | $composer.changedInstance((Object)homeViewModel);
            Object it$iv2 = $this$cache$iv3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                object11 = object13;
                objectArray2 = homeViewModel2;
                object12 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(refreshBus, homeViewModel, null){
                    private int label;
                    private /* synthetic */ HomeRefreshBus $refreshBus;
                    private /* synthetic */ HomeViewModel $homeViewModel;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$refreshBus = var1_1;
                        this.$homeViewModel = var2_2;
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
                                if (this.$refreshBus.getRequests().collect(new FlowCollector(this.$homeViewModel){
                                    private /* synthetic */ HomeViewModel $homeViewModel;
                                    {
                                        void var1_1;
                                        this.$homeViewModel = var1_1;
                                    }

                                    private Object emit$1a2cb25a$74a0108b() {
                                        this.$homeViewModel.refresh();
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
                homeViewModel2 = objectArray2;
                object13 = object11;
                value$iv3 = object12;
                $this$cache$iv3.updateRememberedValue(value$iv3);
                object8 = value$iv3;
            } else {
                object8 = it$iv2;
            }
            it$iv = (Function2)object8;
            EffectsKt.LaunchedEffect((Object)((Object)homeViewModel2), (Object)object13, (Function2)it$iv, (Composer)$composer, (int)(HomeViewModel.$stable | HomeRefreshBus.$stable << 3));
            Object object14 = AppNavigation_desktopKt.HomeContent$lambda$5((State<Boolean>)homeRefreshing$delegate);
            $this$cache$iv3 = $composer;
            invalid$iv = $composer.changedInstance((Object)refreshBus) | $composer.changed((Object)homeRefreshing$delegate);
            it$iv2 = $this$cache$iv3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                object14 = value$iv3 = object14;
                value$iv3 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(refreshBus, (State<Boolean>)homeRefreshing$delegate, null){
                    private int label;
                    private /* synthetic */ HomeRefreshBus $refreshBus;
                    private /* synthetic */ State<Boolean> $homeRefreshing$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$refreshBus = var1_1;
                        this.$homeRefreshing$delegate = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.$refreshBus.setRefreshing$KawaiiAnimesKMP_composeApp(AppNavigation_desktopKt.access$HomeContent$lambda$5(this.$homeRefreshing$delegate));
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
                $this$cache$iv3.updateRememberedValue(value$iv3);
                object7 = value$iv3;
            } else {
                object7 = it$iv2;
            }
            it$iv = (Function2)object7;
            EffectsKt.LaunchedEffect((Object)object14, (Function2)it$iv, (Composer)$composer, (int)0);
            Object object15 = AppNavigation_desktopKt.HomeContent$lambda$6((State<RefreshOutcome>)refreshOutcome$delegate);
            $this$cache$iv3 = $composer;
            invalid$iv = $composer.changed((Object)refreshOutcome$delegate) | $composer.changedInstance((Object)refreshBus);
            it$iv2 = $this$cache$iv3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                object15 = value$iv3 = object15;
                value$iv3 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(refreshBus, (State<RefreshOutcome>)refreshOutcome$delegate, null){
                    private int label;
                    private /* synthetic */ HomeRefreshBus $refreshBus;
                    private /* synthetic */ State<RefreshOutcome> $refreshOutcome$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$refreshBus = var1_1;
                        this.$refreshOutcome$delegate = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        block0: {
                            void var1_1;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)$result);
                            RefreshOutcome refreshOutcome = AppNavigation_desktopKt.access$HomeContent$lambda$6(this.$refreshOutcome$delegate);
                            if (refreshOutcome == null) break block0;
                            $result = refreshOutcome;
                            HomeRefreshBus homeRefreshBus = this.$refreshBus;
                            homeRefreshBus.finish$KawaiiAnimesKMP_composeApp((RefreshOutcome)var1_1);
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
                $this$cache$iv3.updateRememberedValue(value$iv3);
                object6 = value$iv3;
            } else {
                object6 = it$iv2;
            }
            it$iv = (Function2)object6;
            EffectsKt.LaunchedEffect((Object)object15, (Function2)it$iv, (Composer)$composer, (int)RefreshOutcome.$stable);
            float refreshBlur = RefreshOverlayKt.rememberRefreshBlur(refreshBus, $composer, HomeRefreshBus.$stable);
            $composer$iv3 = $composer;
            Scope scope$iv5 = KoinApplicationKt.currentKoinScope((Composer)$composer$iv3, (int)0);
            value$iv3 = $composer$iv3;
            boolean invalid$iv$iv4 = $composer$iv3.changed(null) | $composer$iv3.changed((Object)scope$iv5);
            Object it$iv$iv3 = $this$cache$iv$iv2.rememberedValue();
            if (invalid$iv$iv4 || it$iv$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv$iv3 = Scope.get$default((Scope)scope$iv5, (KClass)Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), null, null, (int)4, null);
                $this$cache$iv$iv2.updateRememberedValue(value$iv$iv3);
                object5 = value$iv$iv3;
            } else {
                object5 = it$iv$iv3;
            }
            $this$cache$iv3 = object5;
            $this$cache$iv3 = object5;
            $this$cache$iv3 = (PremiumEntitlementAuthorizer)object5;
            State premium$delegate = FlowExtKt.collectAsStateWithLifecycle($this$cache$iv3.isPremium(), null, null, null, (Composer)$composer, (int)0, (int)7);
            $composer$iv2 = $composer;
            Scope scope$iv6 = KoinApplicationKt.currentKoinScope((Composer)$composer$iv2, (int)0);
            object11 = $composer$iv2;
            boolean invalid$iv$iv22 = $composer$iv2.changed(null) | $composer$iv2.changed((Object)scope$iv6);
            Flow<List<DownloadedEpisode>> it$iv$iv4 = $this$cache$iv$iv.rememberedValue();
            if (invalid$iv$iv22 || it$iv$iv4 == Composer.Companion.getEmpty()) {
                value$iv$iv = Scope.get$default((Scope)scope$iv6, (KClass)Reflection.getOrCreateKotlinClass(DownloadRepository.class), null, null, (int)4, null);
                $this$cache$iv$iv.updateRememberedValue(value$iv$iv);
                flow = value$iv$iv;
            } else {
                flow = it$iv$iv4;
            }
            Object value$iv$iv3 = flow;
            value$iv$iv = flow;
            DownloadRepository downloadRepository = (DownloadRepository)flow;
            $composer$iv2 = $composer;
            boolean invalid$iv2 = $composer.changed((Object)downloadRepository);
            Object it$iv3 = $this$cache$iv2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                void $this$map$iv;
                it$iv$iv4 = downloadRepository.getAllDownloads();
                value$iv$iv3 = DownloadActivity.Companion;
                $this$unsafeTransform$iv$iv = $this$map$iv;
                value$iv2 = FlowKt.distinctUntilChanged((Flow)((Flow)new Flow<DownloadActivity>($this$unsafeTransform$iv$iv, value$iv$iv3){
                    private /* synthetic */ Flow $this_unsafeTransform$inlined;
                    private /* synthetic */ DownloadActivity.Companion receiver$inlined;
                    {
                        this.$this_unsafeTransform$inlined = flow;
                        this.receiver$inlined = companion;
                    }

                    /*
                     * Unable to fully structure code
                     * Could not resolve type clashes
                     */
                    public final Object collect(FlowCollector collector, Continuation $completion) {
                        if (!($completion instanceof HomeContent$lambda$11$$inlined$map$1$1)) ** GOTO lbl-1000
                        var3_3 = $completion;
                        if ((var3_3.label & -2147483648) != 0) {
                            var3_3.label -= -2147483648;
                        } else lbl-1000:
                        // 2 sources

                        {
                            $continuation = new ContinuationImpl(this, $completion){
                                /* synthetic */ Object result;
                                int label;
                                private /* synthetic */ HomeContent$lambda$11$$inlined$map$1 this$0;
                                Object L$0;
                                Object L$1;
                                Object L$2;
                                {
                                    void var2_2;
                                    void var1_1;
                                    this.this$0 = var1_1;
                                    super((Continuation)var2_2);
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                public final Object invokeSuspend(Object $result) {
                                    void var1_1;
                                    this.result = var1_1;
                                    this.label |= Integer.MIN_VALUE;
                                    return this.this$0.collect(null, (Continuation)this);
                                }
                            };
                        }
                        $result /* !! */  = $continuation.result;
                        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch ($continuation.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result /* !! */ );
                                $result /* !! */  = $continuation;
                                $this$unsafeTransform_u24lambda_u240 = collector;
                                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$unsafeTransform_u24lambda_u240);
                                $continuation.label = 1;
                                if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.receiver$inlined){
                                    private /* synthetic */ FlowCollector $this_unsafeFlow;
                                    private /* synthetic */ DownloadActivity.Companion receiver$inlined;
                                    {
                                        void var1_1;
                                        this.$this_unsafeFlow = var1_1;
                                        this.receiver$inlined = companion;
                                    }

                                    /*
                                     * Unable to fully structure code
                                     * Could not resolve type clashes
                                     */
                                    public final Object emit(Object value, Continuation $completion) {
                                        if (!($completion instanceof HomeContent$lambda$11$$inlined$map$1$2$1)) ** GOTO lbl-1000
                                        var3_3 = $completion;
                                        if ((var3_3.label & -2147483648) != 0) {
                                            var3_3.label -= -2147483648;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            $continuation = new ContinuationImpl(this, $completion){
                                                Object L$0;
                                                /* synthetic */ Object result;
                                                int label;
                                                Object L$1;
                                                Object L$2;
                                                Object L$3;
                                                private Object L$4;
                                                private int I$0;
                                                private /* synthetic */ HomeContent$lambda$11$$inlined$map$1$2 this$0;
                                                {
                                                    void var2_2;
                                                    void var1_1;
                                                    this.this$0 = var1_1;
                                                    super((Continuation)var2_2);
                                                }

                                                /*
                                                 * WARNING - void declaration
                                                 */
                                                public final Object invokeSuspend(Object $result) {
                                                    void var1_1;
                                                    this.result = var1_1;
                                                    this.label |= Integer.MIN_VALUE;
                                                    return this.this$0.emit(null, (Continuation)this);
                                                }
                                            };
                                        }
                                        $result /* !! */  = $continuation.result;
                                        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch ($continuation.label) {
                                            case 0: {
                                                ResultKt.throwOnFailure((Object)$result /* !! */ );
                                                $result /* !! */  = $continuation;
                                                var5_5 = value;
                                                var7_7 = $this$map_u24lambda_u240 = this.$this_unsafeFlow;
                                                (Continuation)$continuation;
                                                p0 = (List)value;
                                                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                                $continuation.label = 1;
                                                if (var7_7.emit((Object)DownloadActivity.Companion.from(p0), (Continuation)$continuation) == var4_4) {
                                                    return var4_4;
                                                }
                                                ** GOTO lbl37
                                            }
                                            case 1: {
                                                (FlowCollector)$continuation.L$3;
                                                $continuation.L$2;
                                                $continuation.L$1;
                                                var3_3.L$0;
                                                ResultKt.throwOnFailure((Object)var2_2);
lbl37:
                                                // 2 sources

                                                return Unit.INSTANCE;
                                            }
                                        }
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                }, (Continuation)$continuation) == var4_4) {
                                    return var4_4;
                                }
                                ** GOTO lbl29
                            }
                            case 1: {
                                (FlowCollector)$continuation.L$2;
                                $continuation.L$1;
                                (FlowCollector)var3_3.L$0;
                                ResultKt.throwOnFailure((Object)var2_2);
lbl29:
                                // 2 sources

                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }));
                $this$cache$iv2.updateRememberedValue(value$iv2);
                object4 = value$iv2;
            } else {
                object4 = it$iv3;
            }
            $this$unsafeTransform$iv$iv = (Flow)object4;
            State activity$delegate = FlowExtKt.collectAsStateWithLifecycle((Flow)$this$unsafeTransform$iv$iv, (Object)DownloadActivity.Companion.getNone(), null, null, null, (Composer)$composer, (int)0, (int)14);
            $composer.startReplaceGroup(-1271269725);
            Object $this$associateWith$iv22 = desktopItems;
            Object result$iv = new LinkedHashMap(RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateWith$iv22, (int)10)), (int)16));
            Iterable invalid$iv$iv22 = $this$associateWith$iv22;
            Map destination$iv$iv = (Map)result$iv;
            for (Object element$iv$iv : $this$associateWithTo$iv$iv) {
                void it;
                element$iv$iv = (AppTab)((Object)element$iv$iv);
                $this$associateWith$iv22 = destination$iv$iv;
                $this$associateWithTo$iv$iv = StringResourcesKt.stringResource((StringResource)it.getLabelResource(), (Composer)$composer, (int)0);
                $this$associateWith$iv22.put(result$iv, $this$associateWithTo$iv$iv);
            }
            $this$cache$iv2 = destination$iv$iv;
            $composer.endReplaceGroup();
            Map tabLabels = $this$cache$iv2;
            boolean $this$associateWith$iv22 = AppNavigation_desktopKt.HomeContent$lambda$10((State<Boolean>)premium$delegate);
            value$iv2 = AppNavigation_desktopKt.HomeContent$lambda$12((State<DownloadActivity>)activity$delegate);
            $this$associateWithTo$iv$iv = $composer;
            boolean invalid$iv222 = $composer.changed($this$associateWith$iv22) | $composer.changed(value$iv2) | $composer.changed((Object)tabLabels);
            Object it$iv4 = $this$cache$iv.rememberedValue();
            if (invalid$iv222 || it$iv4 == Composer.Companion.getEmpty()) {
                value$iv2 = RailItems.build(desktopItems, (Function1<? super AppTab, String>)((Function1)arg_0 -> AppNavigation_desktopKt.HomeContent$lambda$14$0(tabLabels, arg_0)), AppNavigation_desktopKt.HomeContent$lambda$10((State<Boolean>)premium$delegate), AppNavigation_desktopKt.HomeContent$lambda$12((State<DownloadActivity>)activity$delegate));
                $this$cache$iv.updateRememberedValue(value$iv2);
                object3 = value$iv2;
            } else {
                object3 = value$iv2;
            }
            result$iv = (List)object3;
            List railItems = result$iv;
            Composer $this$cache$iv5 = $composer;
            it$iv2 = $this$cache$iv5.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv5.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv2;
            }
            value$iv2 = (MutableState)object2;
            MutableState railFocused$delegate = value$iv2;
            $this$cache$iv = $composer;
            it$iv4 = $this$cache$iv.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                value$iv = SnapshotIntStateKt.mutableIntStateOf((int)0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv4;
            }
            $this$cache$iv5 = (MutableIntState)object;
            MutableIntState railIndex$delegate = $this$cache$iv5;
            Composer invalid$iv222 = $composer;
            boolean invalid$iv3 = $composer.changedInstance((Object)railItems) | $composer.changed((Object)selectedId$delegate);
            Object it$iv5 = $this$cache$iv.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                value$iv = () -> AppNavigation_desktopKt.HomeContent$lambda$21$0(railItems, selectedId$delegate, railIndex$delegate, railFocused$delegate);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                mutableState = value$iv;
            } else {
                void var10_23;
                mutableState = var10_23;
            }
            Function0 focusRail = function0 = (Function0)mutableState;
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue)RailFocusKt.getLocalFocusNavigationRail().provides((Object)focusRail), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1886618321, (boolean)true, (arg_0, arg_1) -> AppNavigation_desktopKt.HomeContent$lambda$22(refreshBus, focusRail, railItems, railFocused$delegate, (MutableIntState)var3_8, selectedId$delegate, refreshBlur, navigator, sessionManager, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)(0x30 | ProvidedValue.$stable));
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            AppNavigator appNavigator;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AppNavigation_desktopKt.HomeContent$lambda$23(appNavigator, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1308575426, startOffset=13912, endOffset=16914)
    private static final void RailRefreshButton(HomeRefreshBus bus, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(-1308575426);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)bus) : $composer.changedInstance((Object)bus)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            void var3_4;
            void val1$iv$iv;
            float y$iv;
            float f;
            Function2 function2;
            Function2 value$iv;
            Object object;
            MutableLongState value$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1308575426, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.RailRefreshButton (AppNavigation.desktop.kt:302)");
            }
            State refreshing$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.isRefreshing(), null, null, null, (Composer)$composer, (int)0, (int)7);
            State lastUpdated$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.getLastUpdatedAt(), null, null, null, (Composer)$composer, (int)0, (int)7);
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotLongStateKt.mutableLongStateOf((long)System.currentTimeMillis());
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv;
            }
            it$iv = (MutableLongState)object;
            MutableLongState now$delegate = it$iv;
            Object object2 = AppNavigation_desktopKt.RailRefreshButton$lambda$1((State<Long>)lastUpdated$delegate);
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                object2 = it$iv = object2;
                value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(now$delegate, null){
                    private int label;
                    private /* synthetic */ MutableLongState $now$delegate;
                    {
                        void var2_2;
                        void var1_1;
                        this.$now$delegate = var1_1;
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
lbl5:
                                // 2 sources

                                while (true) {
                                    AppNavigation_desktopKt.access$RailRefreshButton$lambda$4(this.$now$delegate, System.currentTimeMillis());
                                    this.label = 1;
                                    if (DelayKt.delay((long)30000L, (Continuation)((Continuation)this)) != var2_2) continue;
                                    return var2_2;
                                }
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                ** continue;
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
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function2 = value$iv;
            } else {
                function2 = value$iv;
            }
            value$iv = function2;
            EffectsKt.LaunchedEffect((Object)object2, (Function2)value$iv, (Composer)$composer, (int)0);
            if (AppNavigation_desktopKt.RailRefreshButton$lambda$0((State<Boolean>)refreshing$delegate)) {
                $composer.startReplaceGroup(1648075670);
                InfiniteTransition infiniteTransition = InfiniteTransitionKt.rememberInfiniteTransition((String)"refreshSpin", (Composer)$composer, (int)6, (int)0);
                value$iv2 = InfiniteTransitionKt.animateFloat((InfiniteTransition)infiniteTransition, (float)0.0f, (float)360.0f, (InfiniteRepeatableSpec)AnimationSpecKt.infiniteRepeatable-9IiC70o$default((DurationBasedAnimationSpec)((DurationBasedAnimationSpec)AnimationSpecKt.tween$default((int)900, (int)0, (Easing)EasingKt.getLinearEasing(), (int)2, null)), null, (long)0L, (int)6, null), (String)"refreshAngle", (Composer)$composer, (int)(0x61B0 | InfiniteTransition.$stable | InfiniteRepeatableSpec.$stable << 9), (int)0);
                value$iv = value$iv2;
                value$iv = value$iv2;
                float $this$cache$iv2 = ((Number)value$iv2.getValue()).floatValue();
                $composer.endReplaceGroup();
                f = $this$cache$iv2;
            } else {
                $composer.startReplaceGroup(1648403154);
                $composer.endReplaceGroup();
                f = 0.0f;
            }
            float rotation = f;
            State tint$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(AppNavigation_desktopKt.RailRefreshButton$lambda$0((State<Boolean>)refreshing$delegate) ? Color.Companion.getWhite-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)250, (int)0, null, (int)6, null)), (String)"refreshTint", null, (Composer)$composer, (int)432, (int)8);
            float f2 = Dp.constructor-impl((float)16.0f);
            float val2$iv$iv = y$iv = Dp.constructor-impl((float)0.0f);
            long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
            long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
            TooltipArea_desktopKt.TooltipArea(ComposableSingletons$AppNavigation_desktopKt.INSTANCE.getLambda$499773145$KawaiiAnimesKMP_composeApp(), null, (int)400, (TooltipPlacement)((TooltipPlacement)new TooltipPlacement.CursorPoint(DpOffset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), null, 0.0f, 6, null)), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1219000797, (boolean)true, (arg_0, arg_1) -> AppNavigation_desktopKt.RailRefreshButton$lambda$8(bus, (State)var3_4, rotation, tint$delegate, lastUpdated$delegate, now$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)(0x6186 | TooltipPlacement.CursorPoint.$stable << 9), (int)2);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            HomeRefreshBus homeRefreshBus;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AppNavigation_desktopKt.RailRefreshButton$lambda$9(homeRefreshBus, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=754354088, startOffset=16936, endOffset=18613)
    private static final void UpdateStatus(boolean refreshing, Long lastUpdated, long now, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(754354088);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(refreshing) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)lastUpdated) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(now) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            void $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv;
            void horizontalAlignment$iv;
            String string2;
            String caption;
            Long minutes;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)754354088, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.UpdateStatus (AppNavigation.desktop.kt:382)");
            }
            Long l = lastUpdated;
            if (l != null) {
                long it = ((Number)l).longValue();
                v1 = RangesKt.coerceAtLeast((long)((now - it) / 60000L), (long)0L);
            } else {
                v1 = minutes = null;
            }
            long l2 = refreshing ? ColorKt.Color((long)4284790262L) : (minutes == null ? ColorKt.Color((long)0xFF757575L) : (minutes < 15L ? ColorKt.Color((long)4283215696L) : (minutes < 180L ? ColorKt.Color((long)4294947584L) : ColorKt.Color((long)4293880832L))));
            State dot$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)l2, (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)400, (int)0, null, (int)6, null)), (String)"updateDot", null, (Composer)$composer, (int)432, (int)8);
            String string3 = refreshing ? "EN CURSO" : (caption = lastUpdated == null ? "PENDIENTE" : "AL D\u00cdA");
            if (refreshing) {
                string2 = "en curso";
            } else if (lastUpdated == null) {
                string2 = "\u2014";
            } else {
                String string4 = StringsKt.removePrefix((String)HomeRefreshBusKt.relativeUpdateLabel(lastUpdated, now), (CharSequence)"Actualizado ");
                if (((CharSequence)string4).length() > 0) {
                    void it22;
                    char c = string4.charAt(0);
                    StringBuilder it = new StringBuilder();
                    String string5 = String.valueOf((char)it22);
                    Intrinsics.checkNotNull((Object)string5, (String)"null cannot be cast to non-null type java.lang.String");
                    String string6 = string5.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)string6, (String)"toLowerCase(...)");
                    StringBuilder stringBuilder = it.append((Object)string6);
                    String it22 = string4;
                    String string7 = it22.substring(1);
                    Intrinsics.checkNotNullExpressionValue((Object)string7, (String)"substring(...)");
                    string2 = stringBuilder.append(string7).toString();
                } else {
                    string2 = string4;
                }
            }
            String value = string2;
            Alignment.Horizontal horizontal = Alignment.Companion.getCenterHorizontally();
            Modifier it = SizeKt.widthIn-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)Dp.constructor-impl((float)70.0f), (int)1, null);
            Alignment.Horizontal horizontal2 = horizontal;
            Composer $composer$iv = $composer;
            horizontal = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)horizontal, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)48);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            materialized$iv$iv = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal compositeKeyHash$iv$iv22 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)5.0f));
            localMap$iv$iv = materialized$iv$iv;
            void $composer$iv3 = $composer3;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)54);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv4 = $composer$iv$iv$iv2;
            RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
            State state2 = dot$delegate;
            State state3 = state2;
            state3 = state2;
            BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)6.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)((Color)state2.getValue()).unbox-impl(), null, (int)2, null), (Composer)$composer2, (int)0);
            TextKt.Text-Nvy7gAk((String)caption, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.45f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)8), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)TextUnitKt.getSp((double)0.8), null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)102261120, (int)24576, (int)245418);
            $composer$iv$iv$iv2.endNode();
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)2.0f)), (Composer)$composer3, (int)6);
            TextKt.Text-Nvy7gAk((String)value, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.88f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, (FontWeight)FontWeight.Companion.getSemiBold(), null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)TextAlign.Companion.getCenter-e0LSkKk()), (long)0L, (int)0, (boolean)false, (int)2, (int)0, null, null, (Composer)$composer3, (int)1597824, (int)24576, (int)244650);
            $composer$iv$iv$iv.endNode();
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AppNavigation_desktopKt.UpdateStatus$lambda$4(bl, (Long)var1_1, (long)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1898256359, startOffset=18732, endOffset=18943)
    private static final void RefreshShortcuts(Composer $composer, int $changed) {
        Composer composer;
        if (($composer = $composer.startRestartGroup(1898256359)).shouldExecute($changed != 0, $changed & 1)) {
            void var2_6;
            void $composer2;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1898256359, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.RefreshShortcuts (AppNavigation.desktop.kt:429)");
            }
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)4.0f));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)horizontal, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            KeyCapKt.KeyCap("F5", null, 0.0f, (Composer)$composer2, 6, 6);
            KeyCapKt.KeyCap(IS_MAC ? "\u2318 R" : "Ctrl R", null, 0.0f, (Composer)var2_6, 0, 6);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var1_1;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AppNavigation_desktopKt.RefreshShortcuts$lambda$1((int)var1_1, arg_0, arg_1));
            return;
        }
    }

    private static final SessionState HomeContent$lambda$0(State<? extends SessionState> $sessionState$delegate) {
        State<? extends SessionState> state2 = $sessionState$delegate;
        return (SessionState)state2.getValue();
    }

    private static final String HomeContent$lambda$3(MutableState<String> $selectedId$delegate) {
        State state2 = (State)$selectedId$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void HomeContent$lambda$4(MutableState<String> $selectedId$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final boolean HomeContent$lambda$5(State<Boolean> $homeRefreshing$delegate) {
        State<Boolean> state2 = $homeRefreshing$delegate;
        return (Boolean)state2.getValue();
    }

    private static final RefreshOutcome HomeContent$lambda$6(State<RefreshOutcome> $refreshOutcome$delegate) {
        State<RefreshOutcome> state2 = $refreshOutcome$delegate;
        return (RefreshOutcome)state2.getValue();
    }

    private static final boolean HomeContent$lambda$10(State<Boolean> $premium$delegate) {
        State<Boolean> state2 = $premium$delegate;
        return (Boolean)state2.getValue();
    }

    private static final DownloadActivity HomeContent$lambda$12(State<DownloadActivity> $activity$delegate) {
        State<DownloadActivity> state2 = $activity$delegate;
        return (DownloadActivity)state2.getValue();
    }

    private static final boolean HomeContent$lambda$16(MutableState<Boolean> $railFocused$delegate) {
        State state2 = (State)$railFocused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void HomeContent$lambda$17(MutableState<Boolean> $railFocused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final int HomeContent$lambda$19(MutableIntState $railIndex$delegate) {
        MutableIntState mutableIntState = (IntState)$railIndex$delegate;
        return mutableIntState.getIntValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void HomeContent$lambda$20(MutableIntState $railIndex$delegate, int n) {
        void var1_1;
        MutableIntState mutableIntState;
        mutableIntState.setIntValue((int)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static final void HomeContent$chooseRailItem(MutableState<Boolean> railFocused$delegate, MutableState<String> selectedId$delegate, RailItem item) {
        void var2_2;
        void var1_1;
        AppNavigation_desktopKt.HomeContent$lambda$17(railFocused$delegate, false);
        AppNavigation_desktopKt.HomeContent$lambda$4((MutableState<String>)var1_1, var2_2.getId());
    }

    private static final boolean RailRefreshButton$lambda$0(State<Boolean> $refreshing$delegate) {
        State<Boolean> state2 = $refreshing$delegate;
        return (Boolean)state2.getValue();
    }

    private static final Long RailRefreshButton$lambda$1(State<Long> $lastUpdated$delegate) {
        State<Long> state2 = $lastUpdated$delegate;
        return (Long)state2.getValue();
    }

    private static final long RailRefreshButton$lambda$3(MutableLongState $now$delegate) {
        MutableLongState mutableLongState = (LongState)$now$delegate;
        return mutableLongState.getLongValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void RailRefreshButton$lambda$4(MutableLongState $now$delegate, long l) {
        MutableLongState mutableLongState;
        void var1_1;
        void value$iv = var1_1;
        mutableLongState.setLongValue((long)value$iv);
    }

    private static final float RailRefreshButton$lambda$6(State<Float> $angle$delegate) {
        State<Float> state2 = $angle$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final long RailRefreshButton$lambda$7(State<Color> $tint$delegate) {
        State<Color> state2 = $tint$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long UpdateStatus$lambda$1(State<Color> $dot$delegate) {
        State<Color> state2 = $dot$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final Unit DesktopLoginGate$lambda$0$0(AppNavigator $navigator) {
        $navigator.navigateTo(LoginKey.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLoginGate$lambda$1$0(AppNavigator $navigator) {
        $navigator.navigateTo(RegisterKey.INSTANCE);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopLoginGate$lambda$2(AppNavigator $navigator, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        AppNavigation_desktopKt.DesktopLoginGate($navigator, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeContent$lambda$1(AppNavigator $navigator, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        AppNavigation_desktopKt.HomeContent($navigator, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    private static final MutableState HomeContent$lambda$2$0() {
        return SnapshotStateKt.mutableStateOf$default((Object)"home", null, (int)2, null);
    }

    /*
     * WARNING - void declaration
     */
    private static final String HomeContent$lambda$14$0(Map $tabLabels, AppTab it) {
        void var1_1;
        Map map2;
        Intrinsics.checkNotNullParameter((Object)((Object)it), (String)"it");
        return (String)MapsKt.getValue((Map)map2, (Object)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeContent$lambda$21$0(List $railItems, MutableState $selectedId$delegate, MutableIntState $railIndex$delegate, MutableState $railFocused$delegate) {
        void var3_5;
        int n;
        MutableIntState mutableIntState;
        block2: {
            Iterator iterator;
            mutableIntState = $railIndex$delegate;
            int index$iv = 0;
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                Object object = iterator.next();
                if (Intrinsics.areEqual((Object)((RailItem)(object = (RailItem)object)).getId(), (Object)AppNavigation_desktopKt.HomeContent$lambda$3((MutableState<String>)$selectedId$delegate))) {
                    n = index$iv;
                    break block2;
                }
                ++index$iv;
            }
            n = -1;
        }
        int n2 = n;
        AppNavigation_desktopKt.HomeContent$lambda$20(mutableIntState, RangesKt.coerceAtLeast((int)n2, (int)0));
        AppNavigation_desktopKt.HomeContent$lambda$17((MutableState<Boolean>)var3_5, true);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeContent$lambda$22$1$0$0(List $railItems, MutableState $railFocused$delegate, MutableState $selectedId$delegate, String id) {
        block2: {
            RailItem railItem;
            void var2_2;
            void var1_1;
            Object v0;
            block1: {
                Intrinsics.checkNotNullParameter((Object)id, (String)"id");
                $railItems = (Iterable)$railItems;
                $railItems = $railItems.iterator();
                while ($railItems.hasNext()) {
                    Object element$iv = $railItems.next();
                    RailItem railItem2 = (RailItem)element$iv;
                    if (!Intrinsics.areEqual((Object)railItem2.getId(), (Object)id)) continue;
                    v0 = element$iv;
                    break block1;
                }
                v0 = null;
            }
            RailItem railItem3 = v0;
            if (railItem3 == null) break block2;
            RailItem p0 = railItem3;
            AppNavigation_desktopKt.HomeContent$chooseRailItem((MutableState<Boolean>)var1_1, (MutableState<String>)var2_2, railItem);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=568300799, startOffset=9496, endOffset=9603)
    private static final Unit HomeContent$lambda$22$1$1(HomeRefreshBus $refreshBus, ColumnScope $this$DesktopRail, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$DesktopRail, (String)"$this$DesktopRail");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            HomeRefreshBus homeRefreshBus;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)568300799, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.HomeContent.<anonymous>.<anonymous>.<anonymous> (AppNavigation.desktop.kt:208)");
            }
            AppNavigation_desktopKt.RailRefreshButton(homeRefreshBus, $composer, HomeRefreshBus.$stable);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)12.0f)), (Composer)$composer, (int)6);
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
    private static final Unit HomeContent$lambda$22$1$2$0$0$0(AppNavigator $navigator, Anime anime) {
        void var1_1;
        AppNavigator appNavigator;
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        appNavigator.navigateToAnime(var1_1.getId());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeContent$lambda$22$1$2$0$1$0(AppNavigator $navigator, EpisodeWithAnime episodeWithAnime) {
        void var1_1;
        AppNavigator appNavigator;
        Intrinsics.checkNotNullParameter((Object)episodeWithAnime, (String)"episodeWithAnime");
        appNavigator.navigateTo(new LanguageSelectionKey(episodeWithAnime.getEpisode().getAnimeId(), var1_1.getEpisode().getNumber()));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeContent$lambda$22$1$2$0$2$0(AppNavigator $navigator, KeepWatchingItem item) {
        Intrinsics.checkNotNullParameter((Object)item, (String)"item");
        if (item.getWaitingForNextEpisode()) {
            $navigator.navigateToAnime(item.getProgress().getAnimeId());
        } else {
            void var1_1;
            AppNavigator appNavigator;
            appNavigator.navigateTo(new LanguageSelectionKey(item.getProgress().getAnimeId(), var1_1.getResumeEpisodeNumber()));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeContent$lambda$22$1$2$0$3$0(AppNavigator $navigator, String category) {
        void var1_1;
        AppNavigator appNavigator;
        Intrinsics.checkNotNullParameter((Object)category, (String)"category");
        appNavigator.navigateTo(new AnimeListKey((String)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeContent$lambda$22$1$2$0$4$0(AppNavigator $navigator, String genreSlug) {
        void var1_1;
        AppNavigator appNavigator;
        Intrinsics.checkNotNullParameter((Object)genreSlug, (String)"genreSlug");
        appNavigator.navigateTo(new GenreResultsKey((String)var1_1));
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$5$0(AppNavigator $navigator) {
        $navigator.navigateToDebug();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeContent$lambda$22$1$2$0$6$0(AppNavigator $navigator, Anime anime) {
        void var1_1;
        AppNavigator appNavigator;
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        appNavigator.navigateToAnime(var1_1.getId());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeContent$lambda$22$1$2$0$7$0(AppNavigator $navigator, Anime anime) {
        void var1_1;
        AppNavigator appNavigator;
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        appNavigator.navigateToAnime(var1_1.getId());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeContent$lambda$22$1$2$0$8$0(AppNavigator $navigator, Anime anime) {
        void var1_1;
        AppNavigator appNavigator;
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        appNavigator.navigateToAnime(var1_1.getId());
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$9$0(MutableState $selectedId$delegate) {
        AppNavigation_desktopKt.HomeContent$lambda$4((MutableState<String>)$selectedId$delegate, "explore");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeContent$lambda$22$1$2$0$10$0(AppNavigator $navigator, String genreSlug) {
        void var1_1;
        AppNavigator appNavigator;
        Intrinsics.checkNotNullParameter((Object)genreSlug, (String)"genreSlug");
        appNavigator.navigateTo(new GenreResultsKey((String)var1_1));
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$11$0(AppNavigator $navigator) {
        $navigator.navigateTo(LoginKey.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$12$0(AppNavigator $navigator) {
        $navigator.navigateTo(RegisterKey.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$13$0(MutableState $selectedId$delegate) {
        AppNavigation_desktopKt.HomeContent$lambda$4((MutableState<String>)$selectedId$delegate, "settings");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeContent$lambda$22$1$2$0$14$0(AppNavigator $navigator, ProfileListType listType) {
        void var1_1;
        AppNavigator appNavigator;
        Intrinsics.checkNotNullParameter((Object)((Object)listType), (String)"listType");
        appNavigator.navigateTo(new ProfileListKey(var1_1.name()));
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$15$0(MutableState $selectedId$delegate) {
        AppNavigation_desktopKt.HomeContent$lambda$4((MutableState<String>)$selectedId$delegate, "downloads");
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$16$0(AppNavigator $navigator) {
        $navigator.navigateTo(KawaiiPointsKey.INSTANCE);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeContent$lambda$22$1$2$0$17$0(AppNavigator $navigator, int animeId) {
        void var1_1;
        $navigator.navigateToAnime((int)var1_1);
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$18$0(MutableState $selectedId$delegate) {
        AppNavigation_desktopKt.HomeContent$lambda$4((MutableState<String>)$selectedId$delegate, "home");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeContent$lambda$22$1$2$0$19$0(SessionManager $sessionManager, AppNavigator $navigator, DownloadedEpisode episode) {
        block0: {
            PlayerKey playerKey;
            void var1_1;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)episode, (String)"episode");
            PlayerKey playerKey2 = DownloadedPlaybackKt.downloadedPlaybackDestination((DownloadedEpisode)var2_2, $sessionManager.isPremium());
            if (playerKey2 == null) break block0;
            PlayerKey it = playerKey2;
            var1_1.navigateTo(playerKey);
        }
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$20$0(MutableState $selectedId$delegate) {
        AppNavigation_desktopKt.HomeContent$lambda$4((MutableState<String>)$selectedId$delegate, "profile");
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1886618321, startOffset=7885, endOffset=13847)
    private static final Unit HomeContent$lambda$22(HomeRefreshBus $refreshBus, Function0 $focusRail, List $railItems, MutableState $railFocused$delegate, MutableIntState $railIndex$delegate, MutableState $selectedId$delegate, float $refreshBlur, AppNavigator $navigator, SessionManager $sessionManager, Composer $composer, int $changed) {
        block84: {
            block76: {
                block83: {
                    block78: {
                        block80: {
                            block82: {
                                block81: {
                                    block77: {
                                        block79: {
                                            if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) break block76;
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart((int)1886618321, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.HomeContent.<anonymous> (AppNavigation.desktop.kt:168)");
                                            }
                                            v0 = (Modifier)Modifier.Companion;
                                            $changed = $composer;
                                            invalid$iv = $composer.changedInstance((Object)$refreshBus) | $composer.changed((Object)$focusRail) | $composer.changedInstance($railItems);
                                            it$iv = $this$cache$iv.rememberedValue();
                                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                                var85_26 = v0;
                                                var86_27 = (Function1)new Function1<KeyEvent, Boolean>($refreshBus, (Function0<Unit>)$focusRail, (List<RailItem>)$railItems, (MutableState<Boolean>)$railFocused$delegate, $railIndex$delegate, (MutableState<String>)$selectedId$delegate){
                                                    private /* synthetic */ HomeRefreshBus $refreshBus;
                                                    private /* synthetic */ Function0<Unit> $focusRail;
                                                    private /* synthetic */ List<RailItem> $railItems;
                                                    private /* synthetic */ MutableState<Boolean> $railFocused$delegate;
                                                    private /* synthetic */ MutableIntState $railIndex$delegate;
                                                    private /* synthetic */ MutableState<String> $selectedId$delegate;
                                                    {
                                                        void var3_3;
                                                        void var2_2;
                                                        void var1_1;
                                                        this.$refreshBus = var1_1;
                                                        this.$focusRail = var2_2;
                                                        this.$railItems = var3_3;
                                                        this.$railFocused$delegate = $railFocused$delegate;
                                                        this.$railIndex$delegate = $railIndex$delegate;
                                                        this.$selectedId$delegate = $selectedId$delegate;
                                                    }

                                                    /*
                                                     * WARNING - void declaration
                                                     */
                                                    private Boolean invoke-ZmokQxo(Object event) {
                                                        boolean bl;
                                                        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                                                        if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                                                            return Boolean.FALSE;
                                                        }
                                                        if (Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)event), (long)Key.Companion.getF5-EK5gGoQ()) || Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)event), (long)Key.Companion.getR-EK5gGoQ()) && (KeyEvent_desktopKt.isCtrlPressed-ZmokQxo((Object)event) || KeyEvent_desktopKt.isMetaPressed-ZmokQxo((Object)event))) {
                                                            this.$refreshBus.request();
                                                            return Boolean.TRUE;
                                                        }
                                                        if (!AppNavigation_desktopKt.access$HomeContent$lambda$16(this.$railFocused$delegate)) {
                                                            if (Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)event), (long)Key.Companion.getDirectionLeft-EK5gGoQ()) && (KeyEvent_desktopKt.isAltPressed-ZmokQxo((Object)event) || KeyEvent_desktopKt.isCtrlPressed-ZmokQxo((Object)event))) {
                                                                this.$focusRail.invoke();
                                                                bl = true;
                                                            } else {
                                                                bl = false;
                                                            }
                                                        } else {
                                                            long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
                                                            if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
                                                                AppNavigation_desktopKt.access$HomeContent$lambda$20(this.$railIndex$delegate, RangesKt.coerceAtLeast((int)(AppNavigation_desktopKt.access$HomeContent$lambda$19(this.$railIndex$delegate) - 1), (int)0));
                                                                bl = true;
                                                            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
                                                                AppNavigation_desktopKt.access$HomeContent$lambda$20(this.$railIndex$delegate, RangesKt.coerceAtMost((int)(AppNavigation_desktopKt.access$HomeContent$lambda$19(this.$railIndex$delegate) + 1), (int)CollectionsKt.getLastIndex(this.$railItems)));
                                                                bl = true;
                                                            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                                                                RailItem railItem = (RailItem)CollectionsKt.getOrNull(this.$railItems, (int)AppNavigation_desktopKt.access$HomeContent$lambda$19(this.$railIndex$delegate));
                                                                if (railItem != null) {
                                                                    void var1_1;
                                                                    event = railItem;
                                                                    MutableState<Boolean> mutableState = this.$railFocused$delegate;
                                                                    MutableState<String> mutableState2 = this.$selectedId$delegate;
                                                                    AppNavigation_desktopKt.access$HomeContent$chooseRailItem(mutableState, mutableState2, (RailItem)var1_1);
                                                                }
                                                                bl = true;
                                                            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
                                                                AppNavigation_desktopKt.access$HomeContent$lambda$17(this.$railFocused$delegate, false);
                                                                bl = true;
                                                            } else {
                                                                bl = Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ());
                                                            }
                                                        }
                                                        return bl;
                                                    }
                                                };
                                                v0 = var85_26;
                                                value$iv = var86_27;
                                                $this$cache$iv.updateRememberedValue((Object)value$iv);
                                                v1 = value$iv;
                                            } else {
                                                v1 = it$iv;
                                            }
                                            value$iv = (Function1)v1;
                                            value$iv = KeyInputModifierKt.onPreviewKeyEvent((Modifier)v0, (Function1)value$iv);
                                            $composer$iv = $composer;
                                            horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                            verticalAlignment$iv = Alignment.Companion.getTop();
                                            measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)0);
                                            $composer$iv$iv = $composer$iv;
                                            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                                            localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                                            materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                                            var13_28 = ComposeUiNode.Companion.getConstructor();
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
                                            $composer$iv = $composer$iv$iv$iv;
                                            $this$HomeContent_u24lambda_u2422_u241 = (RowScope)RowScopeInstance.INSTANCE;
                                            v2 = $railItems;
                                            v3 = AppNavigation_desktopKt.HomeContent$lambda$3((MutableState<String>)$selectedId$delegate);
                                            compositeKeyHash$iv$iv = $composer;
                                            invalid$iv = $composer.changedInstance($railItems);
                                            it$iv = $this$cache$iv /* !! */ .rememberedValue();
                                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                                invalid$iv = v3;
                                                it$iv = v2;
                                                var14_29 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, HomeContent$lambda$22$1$0$0(java.util.List androidx.compose.runtime.MutableState androidx.compose.runtime.MutableState java.lang.String ), (Ljava/lang/String;)Lkotlin/Unit;)((List)$railItems, (MutableState)$railFocused$delegate, (MutableState)$selectedId$delegate);
                                                v2 = it$iv;
                                                v3 = invalid$iv;
                                                value$iv = var14_29;
                                                $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv);
                                                v4 = value$iv;
                                            } else {
                                                v4 = it$iv;
                                            }
                                            $this$cache$iv /* !! */  = (Function1)v4;
                                            DesktopRailKt.DesktopRail((List<RailItem>)v2, v3, (Function1<? super String, Unit>)$this$cache$iv /* !! */ , null, AppNavigation_desktopKt.HomeContent$lambda$16((MutableState<Boolean>)$railFocused$delegate) != false && ($this$cache$iv /* !! */  = (RailItem)CollectionsKt.getOrNull((List)$railItems, (int)AppNavigation_desktopKt.HomeContent$lambda$19($railIndex$delegate))) != null ? $this$cache$iv /* !! */ .getId() : null, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)568300799, (boolean)true, (Object)(Function3)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, HomeContent$lambda$22$1$1(com.darkdeveloper.kawaiianimes.ui.home.HomeRefreshBus androidx.compose.foundation.layout.ColumnScope androidx.compose.runtime.Composer int ), (Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;Ljava/lang/Integer;)Lkotlin/Unit;)((HomeRefreshBus)$refreshBus), (Composer)$composer, (int)54)), (Composer)$composer, 196608, 8);
                                            $this$cache$iv /* !! */  = (CompositionLocal)ChristmasEffectsKt.getLocalChristmasEffects();
                                            value$iv = $composer;
                                            $railItems = value$iv.consume((CompositionLocal)this_$iv);
                                            christmasNav = ((ChristmasEffects)$railItems).getDecorations();
                                            DividerKt.VerticalDivider-9IZ8Weo((Modifier)SizeKt.width-3ABfNKs((Modifier)SizeKt.fillMaxHeight$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)1.0f)), (float)0.0f, (long)(christmasNav ? ChristmasNavPalette.INSTANCE.getBarBorder-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), (Composer)$composer, (int)6, (int)2);
                                            christmasNav = SizeKt.fillMaxHeight$default((Modifier)RowScope.weight$default((RowScope)$this$HomeContent_u24lambda_u2422_u241, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (float)0.0f, (int)1, null);
                                            $composer$iv = $composer;
                                            value$iv = Alignment.Companion.getTopStart();
                                            measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)value$iv, (boolean)false);
                                            $composer = modifier$iv;
                                            $railItems = measurePolicy$iv;
                                            $composer$iv$iv = $composer$iv;
                                            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                                            localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                                            materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                                            modifier$iv = ComposeUiNode.Companion.getConstructor();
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
                                            $composer$iv = $composer$iv$iv$iv;
                                            (BoxScope)BoxScopeInstance.INSTANCE;
                                            measurePolicy$iv$iv = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null).then(Dp.compareTo-0680j_4((float)$refreshBlur, (float)Dp.constructor-impl((float)0.0f)) > 0 ? BlurKt.blur-F8QBwvs$default((Modifier)((Modifier)Modifier.Companion), (float)$refreshBlur, null, (int)2, null) : (Modifier)Modifier.Companion);
                                            $composer$iv = $composer;
                                            compositeKeyHash$iv$iv = Alignment.Companion.getTopStart();
                                            measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)compositeKeyHash$iv$iv, (boolean)false);
                                            $composer$iv$iv = $composer$iv;
                                            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                                            localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                                            materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                                            measurePolicy$iv = ComposeUiNode.Companion.getConstructor();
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
                                            $composer$iv = $composer$iv$iv$iv;
                                            $this$HomeContent_u24lambda_u2422_u241_u242_u240 = (BoxScope)BoxScopeInstance.INSTANCE;
                                            var65_31 = AppNavigation_desktopKt.HomeContent$lambda$3((MutableState<String>)$selectedId$delegate);
                                            switch (var65_31.hashCode()) {
                                                case -178324674: {
                                                    if (!var65_31.equals("calendar")) {
                                                        ** break;
                                                    }
                                                    break block77;
                                                }
                                                case 1434631203: {
                                                    if (!var65_31.equals("settings")) {
                                                        ** break;
                                                    }
                                                    break block78;
                                                }
                                                case -906336856: {
                                                    if (var65_31.equals("search")) break;
                                                    ** break;
                                                }
                                                case -1309148525: {
                                                    if (!var65_31.equals("explore")) {
                                                        ** break;
                                                    }
                                                    break block79;
                                                }
                                                case 1312704747: {
                                                    if (!var65_31.equals("downloads")) {
                                                        ** break;
                                                    }
                                                    break block80;
                                                }
                                                case -1249499312: {
                                                    if (!var65_31.equals("genres")) {
                                                        ** break;
                                                    }
                                                    break block81;
                                                }
                                                case -309425751: {
                                                    if (!var65_31.equals("profile")) {
                                                        ** break;
                                                    }
                                                    break block82;
                                                }
                                                case 3208415: {
                                                    if (!var65_31.equals("home")) ** break;
                                                    $composer.startReplaceGroup(-507410861);
                                                    var66_32 = $composer;
                                                    invalid$iv = $composer.changedInstance((Object)$navigator);
                                                    it$iv = $this$cache$iv.rememberedValue();
                                                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                                        value$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$0$0(com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator com.darkdeveloper.kawaiianimes.domain.model.Anime ), (Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;)Lkotlin/Unit;)((AppNavigator)$navigator);
                                                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                                                        v5 = value$iv;
                                                    } else {
                                                        v5 = it$iv;
                                                    }
                                                    v6 = var73_64 = (Function1)v5;
                                                    $this$cache$iv = $composer;
                                                    invalid$iv = $composer.changedInstance((Object)$navigator);
                                                    it$iv = $this$cache$iv.rememberedValue();
                                                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                                        v6 = var74_72 = v6;
                                                        value$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$1$0(com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator com.darkdeveloper.kawaiianimes.domain.model.EpisodeWithAnime ), (Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeWithAnime;)Lkotlin/Unit;)((AppNavigator)$navigator);
                                                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                                                        v7 = value$iv;
                                                    } else {
                                                        v7 = it$iv;
                                                    }
                                                    v8 = var73_64 = (Function1)v7;
                                                    $this$cache$iv = $composer;
                                                    invalid$iv = $composer.changedInstance((Object)$navigator);
                                                    it$iv = $this$cache$iv.rememberedValue();
                                                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                                        var75_76 = v8;
                                                        var74_72 = v6;
                                                        var76_78 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$2$0(com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem ), (Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;)Lkotlin/Unit;)((AppNavigator)$navigator);
                                                        v6 = var74_72;
                                                        v8 = var75_76;
                                                        value$iv = var76_78;
                                                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                                                        v9 = value$iv;
                                                    } else {
                                                        v9 = it$iv;
                                                    }
                                                    v10 = var73_64 = (Function1)v9;
                                                    $this$cache$iv = $composer;
                                                    invalid$iv = $composer.changedInstance((Object)$navigator);
                                                    it$iv = $this$cache$iv.rememberedValue();
                                                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                                        var76_78 = v10;
                                                        var75_76 = v8;
                                                        var74_72 = v6;
                                                        var77_80 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$3$0(com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator java.lang.String ), (Ljava/lang/String;)Lkotlin/Unit;)((AppNavigator)$navigator);
                                                        v6 = var74_72;
                                                        v8 = var75_76;
                                                        v10 = var76_78;
                                                        value$iv = var77_80;
                                                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                                                        v11 = value$iv;
                                                    } else {
                                                        v11 = it$iv;
                                                    }
                                                    v12 = var73_64 = (Function1)v11;
                                                    $this$cache$iv = $composer;
                                                    invalid$iv = $composer.changedInstance((Object)$navigator);
                                                    it$iv = $this$cache$iv.rememberedValue();
                                                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                                        var77_80 = v12;
                                                        var76_78 = v10;
                                                        var75_76 = v8;
                                                        var74_72 = v6;
                                                        var78_83 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$4$0(com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator java.lang.String ), (Ljava/lang/String;)Lkotlin/Unit;)((AppNavigator)$navigator);
                                                        v6 = var74_72;
                                                        v8 = var75_76;
                                                        v10 = var76_78;
                                                        v12 = var77_80;
                                                        value$iv = var78_83;
                                                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                                                        v13 = value$iv;
                                                    } else {
                                                        v13 = it$iv;
                                                    }
                                                    var73_64 = (Function1)v13;
                                                    $composer.startReplaceGroup(1451341805);
                                                    $composer.endReplaceGroup();
                                                    HomeScreenKt.HomeScreen((Function1<? super Anime, Unit>)v6, (Function1<? super EpisodeWithAnime, Unit>)v8, (Function1<? super KeepWatchingItem, Unit>)v10, (Function1<? super String, Unit>)v12, (Function1<? super String, Unit>)var73_64, null, (Composer)$composer, 0, 0);
                                                    $composer.endReplaceGroup();
                                                    break block83;
                                                }
                                            }
                                            $composer.startReplaceGroup(-507368587);
                                            $this$cache$iv = $composer;
                                            invalid$iv = $composer.changedInstance((Object)$navigator);
                                            it$iv = $this$cache$iv.rememberedValue();
                                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                                value$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$6$0(com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator com.darkdeveloper.kawaiianimes.domain.model.Anime ), (Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;)Lkotlin/Unit;)((AppNavigator)$navigator);
                                                $this$cache$iv.updateRememberedValue((Object)value$iv);
                                                v14 = value$iv;
                                            } else {
                                                v14 = it$iv;
                                            }
                                            var73_65 = (Function1)v14;
                                            SearchScreen_desktopKt.SearchScreen((Function1<? super Anime, Unit>)var73_65, null, (Composer)$composer, 0, 2);
                                            $composer.endReplaceGroup();
                                            break block83;
                                        }
                                        $composer.startReplaceGroup(-507363830);
                                        v15 = null;
                                        v16 = true;
                                        v17 = false;
                                        $this$cache$iv = $composer;
                                        invalid$iv = $composer.changedInstance((Object)$navigator);
                                        it$iv = $this$cache$iv.rememberedValue();
                                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                            var77_81 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$7$0(com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator com.darkdeveloper.kawaiianimes.domain.model.Anime ), (Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;)Lkotlin/Unit;)((AppNavigator)$navigator);
                                            v15 = null;
                                            v16 = true;
                                            v17 = false;
                                            value$iv = var77_81;
                                            $this$cache$iv.updateRememberedValue((Object)value$iv);
                                            v18 = value$iv;
                                        } else {
                                            v18 = it$iv;
                                        }
                                        var73_66 = (Function1)v18;
                                        PlatformExploreScreen_desktopKt.ExploreScreen(v15, v16, v17, (Function1<? super Anime, Unit>)var73_66, null, null, null, (Composer)$composer, 432, 113);
                                        $composer.endReplaceGroup();
                                        break block83;
                                    }
                                    $composer.startReplaceGroup(-507356432);
                                    $this$cache$iv = $composer;
                                    invalid$iv = $composer.changedInstance((Object)$navigator);
                                    it$iv = $this$cache$iv.rememberedValue();
                                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                        value$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$8$0(com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator com.darkdeveloper.kawaiianimes.domain.model.Anime ), (Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;)Lkotlin/Unit;)((AppNavigator)$navigator);
                                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                                        v19 = value$iv;
                                    } else {
                                        v19 = it$iv;
                                    }
                                    v20 = var73_67 = (Function1)v19;
                                    $this$cache$iv = $composer;
                                    invalid$iv = $composer.changed((Object)$selectedId$delegate);
                                    it$iv = $this$cache$iv.rememberedValue();
                                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                        v20 = var74_73 = v20;
                                        value$iv = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$9$0(androidx.compose.runtime.MutableState ), ()Lkotlin/Unit;)((MutableState)$selectedId$delegate);
                                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                                        v21 = value$iv;
                                    } else {
                                        v21 = it$iv;
                                    }
                                    var73_67 = (Function0)v21;
                                    CalendarScreen_desktopKt.CalendarScreen((Function1<? super Anime, Unit>)v20, (Function0<Unit>)var73_67, null, null, (Composer)$composer, 0, 12);
                                    $composer.endReplaceGroup();
                                    break block83;
                                }
                                $composer.startReplaceGroup(-507349939);
                                $this$cache$iv = $composer;
                                invalid$iv = $composer.changedInstance((Object)$navigator);
                                it$iv = $this$cache$iv.rememberedValue();
                                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                    value$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$10$0(com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator java.lang.String ), (Ljava/lang/String;)Lkotlin/Unit;)((AppNavigator)$navigator);
                                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                                    v22 = value$iv;
                                } else {
                                    v22 = it$iv;
                                }
                                var73_68 = (Function1)v22;
                                DesktopGenresScreenKt.DesktopGenresScreen((Function1<? super String, Unit>)var73_68, null, (Composer)$composer, 0, 2);
                                $composer.endReplaceGroup();
                                break block83;
                            }
                            $composer.startReplaceGroup(-507343946);
                            $composer$iv = $composer;
                            v23 = LocalViewModelStoreOwner.INSTANCE.getCurrent((Composer)$composer$iv, LocalViewModelStoreOwner.$stable);
                            if (v23 == null) {
                                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                            }
                            viewModelStoreOwner$iv = v23;
                            extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)v23);
                            scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
                            var80_89 = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(ProfileViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)scope$iv, null);
                            v24 = (ProfileViewModel)var80_89;
                            viewModelStoreOwner$iv = $composer;
                            invalid$iv = $composer.changedInstance((Object)$navigator);
                            it$iv = $this$cache$iv.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                v24 = var74_74 = v24;
                                value$iv = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$11$0(com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator ), ()Lkotlin/Unit;)((AppNavigator)$navigator);
                                $this$cache$iv.updateRememberedValue((Object)value$iv);
                                v25 = value$iv;
                            } else {
                                v25 = it$iv;
                            }
                            v26 = var73_69 = (Function0)v25;
                            $this$cache$iv = $composer;
                            invalid$iv = $composer.changedInstance((Object)$navigator);
                            it$iv = $this$cache$iv.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                var75_77 = v26;
                                var74_74 = v24;
                                var76_79 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$12$0(com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator ), ()Lkotlin/Unit;)((AppNavigator)$navigator);
                                v24 = var74_74;
                                v26 = var75_77;
                                value$iv = var76_79;
                                $this$cache$iv.updateRememberedValue((Object)value$iv);
                                v27 = value$iv;
                            } else {
                                v27 = it$iv;
                            }
                            v28 = var73_69 = (Function0)v27;
                            $this$cache$iv = $composer;
                            invalid$iv = $composer.changed((Object)$selectedId$delegate);
                            it$iv = $this$cache$iv.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                var76_79 = v28;
                                var75_77 = v26;
                                var74_74 = v24;
                                var77_82 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$13$0(androidx.compose.runtime.MutableState ), ()Lkotlin/Unit;)((MutableState)$selectedId$delegate);
                                v24 = var74_74;
                                v26 = var75_77;
                                v28 = var76_79;
                                value$iv = var77_82;
                                $this$cache$iv.updateRememberedValue((Object)value$iv);
                                v29 = value$iv;
                            } else {
                                v29 = it$iv;
                            }
                            v30 = var73_69 = (Function0)v29;
                            $this$cache$iv = $composer;
                            invalid$iv = $composer.changedInstance((Object)$navigator);
                            it$iv = $this$cache$iv.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                var77_82 = v30;
                                var76_79 = v28;
                                var75_77 = v26;
                                var74_74 = v24;
                                var78_84 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$14$0(com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator com.darkdeveloper.kawaiianimes.ui.profile.ProfileListType ), (Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;)Lkotlin/Unit;)((AppNavigator)$navigator);
                                v24 = var74_74;
                                v26 = var75_77;
                                v28 = var76_79;
                                v30 = var77_82;
                                value$iv = var78_84;
                                $this$cache$iv.updateRememberedValue((Object)value$iv);
                                v31 = value$iv;
                            } else {
                                v31 = it$iv;
                            }
                            var73_69 = (Function1)v31;
                            v32 = var73_69;
                            $this$cache$iv = $composer;
                            invalid$iv = $composer.changed((Object)$selectedId$delegate);
                            it$iv = $this$cache$iv.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                var78_84 = v32;
                                var77_82 = v30;
                                var76_79 = v28;
                                var75_77 = v26;
                                var74_74 = v24;
                                var81_90 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$15$0(androidx.compose.runtime.MutableState ), ()Lkotlin/Unit;)((MutableState)$selectedId$delegate);
                                v24 = var74_74;
                                v26 = var75_77;
                                v28 = var76_79;
                                v30 = var77_82;
                                v32 = var78_84;
                                value$iv = var81_90;
                                $this$cache$iv.updateRememberedValue((Object)value$iv);
                                v33 = value$iv;
                            } else {
                                v33 = it$iv;
                            }
                            v34 = var73_69 = (Function0)v33;
                            $this$cache$iv = $composer;
                            invalid$iv = $composer.changedInstance((Object)$navigator);
                            it$iv = $this$cache$iv.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                var81_90 = v34;
                                var78_84 = v32;
                                var77_82 = v30;
                                var76_79 = v28;
                                var75_77 = v26;
                                var74_74 = v24;
                                var82_91 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$16$0(com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator ), ()Lkotlin/Unit;)((AppNavigator)$navigator);
                                v24 = var74_74;
                                v26 = var75_77;
                                v28 = var76_79;
                                v30 = var77_82;
                                v32 = var78_84;
                                v34 = var81_90;
                                value$iv = var82_91;
                                $this$cache$iv.updateRememberedValue((Object)value$iv);
                                v35 = value$iv;
                            } else {
                                v35 = it$iv;
                            }
                            v36 = var73_69 = (Function0)v35;
                            $this$cache$iv = $composer;
                            invalid$iv = $composer.changedInstance((Object)$navigator);
                            it$iv = $this$cache$iv.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                var82_91 = v36;
                                var81_90 = v34;
                                var78_84 = v32;
                                var77_82 = v30;
                                var76_79 = v28;
                                var75_77 = v26;
                                var74_74 = v24;
                                var83_92 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$17$0(com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator int ), (Ljava/lang/Integer;)Lkotlin/Unit;)((AppNavigator)$navigator);
                                v24 = var74_74;
                                v26 = var75_77;
                                v28 = var76_79;
                                v30 = var77_82;
                                v32 = var78_84;
                                v34 = var81_90;
                                v36 = var82_91;
                                value$iv = var83_92;
                                $this$cache$iv.updateRememberedValue((Object)value$iv);
                                v37 = value$iv;
                            } else {
                                v37 = it$iv;
                            }
                            var73_69 = (Function1)v37;
                            PlatformProfileScreen_desktopKt.ProfileScreen(v24, (Function0<Unit>)v26, (Function0<Unit>)v28, (Function0<Unit>)v30, (Function1<? super ProfileListType, Unit>)v32, (Function0<Unit>)v34, (Function0<Unit>)v36, (Function1<? super Integer, Unit>)var73_69, (Composer)$composer, ProfileViewModel.$stable, 0);
                            $composer.endReplaceGroup();
                            break block83;
                        }
                        $composer.startReplaceGroup(1452921751);
                        $composer$iv = $composer;
                        v38 = LocalViewModelStoreOwner.INSTANCE.getCurrent((Composer)$composer$iv, LocalViewModelStoreOwner.$stable);
                        if (v38 == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        viewModelStoreOwner$iv = v38;
                        extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)v38);
                        scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
                        var84_95 = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(DownloadsViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)scope$iv, null);
                        var73_70 = (DownloadsViewModel)var84_95;
                        viewModelStoreOwner$iv = $composer;
                        invalid$iv = $composer.changed((Object)$selectedId$delegate);
                        it$iv = $this$cache$iv.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            value$iv = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$18$0(androidx.compose.runtime.MutableState ), ()Lkotlin/Unit;)((MutableState)$selectedId$delegate);
                            $this$cache$iv.updateRememberedValue((Object)value$iv);
                            v39 = value$iv;
                        } else {
                            v39 = it$iv;
                        }
                        v40 = var66_38 = (Function0)v39;
                        $this$cache$iv = $composer;
                        invalid$iv = $composer.changedInstance((Object)$sessionManager) | $composer.changedInstance((Object)$navigator);
                        it$iv = $this$cache$iv.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            v40 = var74_75 = v40;
                            value$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$19$0(com.darkdeveloper.kawaiianimes.data.session.SessionManager com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode ), (Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;)Lkotlin/Unit;)((SessionManager)$sessionManager, (AppNavigator)$navigator);
                            $this$cache$iv.updateRememberedValue((Object)value$iv);
                            v41 = value$iv;
                        } else {
                            v41 = it$iv;
                        }
                        var66_38 = (Function1)v41;
                        PlatformDownloadsScreen_desktopKt.DownloadsScreen((Function0<Unit>)v40, (Function1<? super DownloadedEpisode, Unit>)var66_38, var73_70, (Composer)$composer, DownloadsViewModel.$stable << 6, 0);
                        $composer.endReplaceGroup();
                        break block83;
                    }
                    $composer.startReplaceGroup(1453305283);
                    $composer$iv = $composer;
                    v42 = LocalViewModelStoreOwner.INSTANCE.getCurrent((Composer)$composer$iv, LocalViewModelStoreOwner.$stable);
                    if (v42 == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    viewModelStoreOwner$iv = v42;
                    extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)v42);
                    scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
                    var84_96 = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(SettingsViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)scope$iv, null);
                    var73_71 = (SettingsViewModel)var84_96;
                    viewModelStoreOwner$iv = $composer;
                    invalid$iv = $composer.changed((Object)$selectedId$delegate);
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        value$iv = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, HomeContent$lambda$22$1$2$0$20$0(androidx.compose.runtime.MutableState ), ()Lkotlin/Unit;)((MutableState)$selectedId$delegate);
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        v43 = value$iv;
                    } else {
                        v43 = it$iv;
                    }
                    var66_39 = (Function0)v43;
                    PlatformSettingsScreen_desktopKt.SettingsScreen((Function0<Unit>)var66_39, var73_71, false, (Composer)$composer, SettingsViewModel.$stable << 3, 4);
                    $composer.endReplaceGroup();
                    break block83;
lbl519:
                    // 9 sources

                    $composer.startReplaceGroup(1453471009);
                    $composer.endReplaceGroup();
                }
                if (Intrinsics.areEqual((Object)AppNavigation_desktopKt.HomeContent$lambda$3((MutableState<String>)$selectedId$delegate), (Object)"home")) {
                    $composer.startReplaceGroup(1453516827);
                    SocialMediaFabKt.SocialMediaFab(PaddingKt.padding-3ABfNKs((Modifier)$this$HomeContent_u24lambda_u2422_u241_u242_u240.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomEnd()), (float)Dp.constructor-impl((float)16.0f)), false, (Composer)$composer, 0, 2);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(1453707105);
                    var2_2.endReplaceGroup();
                }
                $composer$iv$iv$iv.endNode();
                RefreshOverlayKt.RefreshOverlay(var0, null, (Composer)var1_1, HomeRefreshBus.$stable, 2);
                var3_3.endNode();
                $composer$iv$iv$iv.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block84;
            }
            var9_12.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeContent$lambda$23(AppNavigator $navigator, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        AppNavigation_desktopKt.HomeContent($navigator, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    private static final Unit RailRefreshButton$lambda$8$1$0(HomeRefreshBus $bus) {
        $bus.request();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit RailRefreshButton$lambda$8$2$0$0$0(float $rotation, GraphicsLayerScope $this$graphicsLayer) {
        float f;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        var1_1.setRotationZ(f);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1219000797, startOffset=15590, endOffset=16912)
    private static final Unit RailRefreshButton$lambda$8(HomeRefreshBus $bus, State $refreshing$delegate, float $rotation, State $tint$delegate, State $lastUpdated$delegate, MutableLongState $now$delegate, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            HomeRefreshBus homeRefreshBus;
            void var1_1;
            Object object;
            MutableLongState mutableLongState;
            void $this$cache$iv;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void contentAlignment$iv;
            HomeRefreshBus $composer2;
            HomeRefreshBus measurePolicy$iv$iv2;
            Function0 modifier$iv$iv2;
            void modifier$iv;
            void horizontalAlignment$iv;
            Object object2;
            Object object3;
            MutableInteractionSource value$iv3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1219000797, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.RailRefreshButton.<anonymous> (AppNavigation.desktop.kt:347)");
            }
            Alignment.Horizontal $changed2 = Alignment.Companion.getCenterHorizontally();
            Modifier modifier = ClipKt.clip((Modifier)PaddingKt.padding-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f), (float)0.0f, (int)2, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)14.0f))));
            boolean bl = !AppNavigation_desktopKt.RailRefreshButton$lambda$0((State<Boolean>)$refreshing$delegate);
            Composer $this$cache$iv2 = $composer;
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv3 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                object3 = value$iv3;
            } else {
                object3 = it$iv;
            }
            value$iv3 = (MutableInteractionSource)object3;
            $this$cache$iv2 = value$iv3;
            Modifier modifier2 = modifier;
            Composer composer = $this$cache$iv2;
            Object v3 = null;
            boolean bl2 = bl;
            Object v5 = null;
            Object v6 = null;
            $this$cache$iv2 = $composer;
            boolean invalid$iv2 = $composer.changedInstance((Object)$bus);
            it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                HomeRefreshBus value$iv2;
                boolean value$iv3 = bl2;
                Composer composer2 = composer;
                Modifier invalid$iv2 = modifier2;
                $bus = () -> AppNavigation_desktopKt.RailRefreshButton$lambda$8$1$0($bus);
                modifier2 = invalid$iv2;
                composer = composer2;
                v3 = null;
                bl2 = value$iv3;
                v5 = null;
                v6 = null;
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object2 = value$iv2;
            } else {
                object2 = it$iv;
            }
            Function0 value$iv3 = (Function0)object2;
            Modifier invalid$iv2 = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)modifier2, (MutableInteractionSource)composer, v3, (boolean)bl2, v5, v6, (Function0)value$iv3, (int)24, null), (float)Dp.constructor-impl((float)8.0f), (float)Dp.constructor-impl((float)8.0f));
            $this$cache$iv2 = $changed2;
            Composer $composer$iv = $composer;
            Arrangement.Vertical vertical = Arrangement.INSTANCE.getTop();
            HomeRefreshBus measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)48);
            it$iv = modifier$iv;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            vertical = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            HomeRefreshBus $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            Modifier compositeKeyHash$iv$iv22 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)44.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(AppNavigation_desktopKt.RailRefreshButton$lambda$0((State<Boolean>)$refreshing$delegate) ? 0.16f : 0.08f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            localMap$iv$iv = Alignment.Companion.getCenter();
            HomeRefreshBus $composer$iv3 = $composer2;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            HomeRefreshBus $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            modifier$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            HomeRefreshBus $composer$iv$iv$iv2 = $composer$iv$iv2;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            HomeRefreshBus $composer$iv4 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
            ImageVector imageVector = RefreshKt.getRefresh((Icons.Rounded)Icons.Rounded.INSTANCE);
            State state2 = $tint$delegate;
            $tint$delegate = state2;
            $tint$delegate = state2;
            long l = ((Color)state2.getValue()).unbox-impl();
            Modifier modifier3 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)22.0f));
            $tint$delegate = $composer;
            boolean invalid$iv3 = $composer.changed($rotation);
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
                void var2_3;
                Modifier modifier4;
                modifier3 = modifier4 = modifier3;
                Function1 value$iv4 = arg_0 -> AppNavigation_desktopKt.RailRefreshButton$lambda$8$2$0$0$0($rotation, arg_0);
                mutableLongState.updateRememberedValue((Object)value$iv4);
                object = var2_3;
            } else {
                object = it$iv2;
            }
            Function1 function1 = (Function1)object;
            function1 = GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier3, (Function1)function1);
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)"Actualizar cat\u00e1logo y cuenta", (Modifier)function1, (long)l, (Composer)$composer, (int)48, (int)0);
            $composer$iv$iv$iv2.endNode();
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer2, (int)6);
            mutableLongState = $now$delegate;
            mutableLongState = (LongState)mutableLongState;
            AppNavigation_desktopKt.UpdateStatus(AppNavigation_desktopKt.RailRefreshButton$lambda$0((State<Boolean>)var1_1), AppNavigation_desktopKt.RailRefreshButton$lambda$1((State<Long>)$lastUpdated$delegate), mutableLongState.getLongValue(), (Composer)$composer2, 0);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer2, (int)6);
            AppNavigation_desktopKt.RefreshShortcuts((Composer)homeRefreshBus, 0);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var6_8;
            var6_8.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit RailRefreshButton$lambda$9(HomeRefreshBus $bus, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        AppNavigation_desktopKt.RailRefreshButton($bus, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit UpdateStatus$lambda$4(boolean $refreshing, Long $lastUpdated, long $now, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var1_1;
        AppNavigation_desktopKt.UpdateStatus($refreshing, (Long)var1_1, (long)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    private static final Unit RefreshShortcuts$lambda$1(int $$changed, Composer $composer, int $force) {
        int n;
        AppNavigation_desktopKt.RefreshShortcuts($composer, RecomposeScopeImplKt.updateChangedFlags((int)(n | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$RefreshShortcuts(Composer $composer, int $changed) {
        AppNavigation_desktopKt.RefreshShortcuts($composer, 0);
    }

    public static final /* synthetic */ boolean access$HomeContent$lambda$5(State $homeRefreshing$delegate) {
        return AppNavigation_desktopKt.HomeContent$lambda$5((State<Boolean>)$homeRefreshing$delegate);
    }

    public static final /* synthetic */ RefreshOutcome access$HomeContent$lambda$6(State $refreshOutcome$delegate) {
        return AppNavigation_desktopKt.HomeContent$lambda$6((State<RefreshOutcome>)$refreshOutcome$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$RailRefreshButton$lambda$4(MutableLongState $now$delegate, long l) {
        void var1_1;
        void var4_2 = var1_1;
        MutableLongState mutableLongState = $now$delegate;
        void var7_3 = var4_2;
        mutableLongState.setLongValue((long)var7_3);
    }

    public static final /* synthetic */ boolean access$HomeContent$lambda$16(MutableState $railFocused$delegate) {
        return AppNavigation_desktopKt.HomeContent$lambda$16((MutableState<Boolean>)$railFocused$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$HomeContent$lambda$20(MutableIntState $railIndex$delegate, int n) {
        void var1_1;
        AppNavigation_desktopKt.HomeContent$lambda$20($railIndex$delegate, (int)var1_1);
    }

    public static final /* synthetic */ int access$HomeContent$lambda$19(MutableIntState $railIndex$delegate) {
        return AppNavigation_desktopKt.HomeContent$lambda$19($railIndex$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$HomeContent$chooseRailItem(MutableState railFocused$delegate, MutableState selectedId$delegate, RailItem item) {
        void var2_2;
        void var1_1;
        AppNavigation_desktopKt.HomeContent$chooseRailItem((MutableState<Boolean>)railFocused$delegate, (MutableState<String>)var1_1, (RailItem)var2_2);
    }

    public static final /* synthetic */ void access$HomeContent$lambda$17(MutableState $railFocused$delegate, boolean bl) {
        AppNavigation_desktopKt.HomeContent$lambda$17((MutableState<Boolean>)$railFocused$delegate, false);
    }

    static {
        AppTab[] appTabArray = new AppTab[7];
        AppTab[] appTabArray2 = appTabArray;
        appTabArray[0] = AppTab.HOME;
        appTabArray2[1] = AppTab.SEARCH;
        appTabArray2[2] = AppTab.DIRECTORY;
        appTabArray2[3] = AppTab.CALENDAR;
        appTabArray2[4] = AppTab.GENRES;
        appTabArray2[5] = AppTab.PROFILE;
        appTabArray2[6] = AppTab.SETTINGS;
        desktopItems = CollectionsKt.listOf((Object[])appTabArray2);
        String string2 = System.getProperty("os.name");
        if (string2 == null) {
            string2 = "";
        }
        IS_MAC = StringsKt.contains((CharSequence)string2, (CharSequence)"Mac", (boolean)true);
    }
}

