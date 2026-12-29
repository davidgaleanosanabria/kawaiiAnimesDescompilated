/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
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
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.lazy.grid.GridCells
 *  androidx.compose.foundation.lazy.grid.GridCells$Fixed
 *  androidx.compose.foundation.lazy.grid.LazyGridDslKt
 *  androidx.compose.foundation.lazy.grid.LazyGridItemScope
 *  androidx.compose.foundation.lazy.grid.LazyGridScope
 *  androidx.compose.foundation.lazy.grid.LazyGridState
 *  androidx.compose.foundation.lazy.grid.LazyGridStateKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.foundation.text.BasicTextFieldKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.SearchKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalMap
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
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.focus.FocusChangedModifierKt
 *  androidx.compose.ui.focus.FocusManager
 *  androidx.compose.ui.focus.FocusRequester
 *  androidx.compose.ui.focus.FocusRequesterModifierKt
 *  androidx.compose.ui.focus.FocusState
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.SolidColor
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEventType
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.compose.ui.input.key.KeyInputModifierKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Density
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  androidx.lifecycle.ViewModelStore
 *  androidx.lifecycle.ViewModelStoreOwner
 *  androidx.lifecycle.compose.FlowExtKt
 *  androidx.lifecycle.viewmodel.CreationExtras
 *  androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Intrinsics$Kotlin
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.reflect.KClass
 *  kotlin.reflect.KFunction
 *  kotlinx.coroutines.CoroutineScope
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.scope.Scope
 *  org.koin.viewmodel.CreationExtrasExtKt
 *  org.koin.viewmodel.GetViewModelKt
 */
package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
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
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.SearchKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.browse.GridRevealKt;
import com.darkdeveloper.kawaiianimes.ui.browse.TypeToSearchKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import com.darkdeveloper.kawaiianimes.ui.components.RailFocusKt;
import com.darkdeveloper.kawaiianimes.ui.genres.DesktopGenresState;
import com.darkdeveloper.kawaiianimes.ui.genres.DesktopGenresViewModel;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreEntry;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreGrid;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreTileKt;
import com.darkdeveloper.kawaiianimes.ui.genres.GenresFocusMemory;
import com.darkdeveloper.kawaiianimes.ui.genres.GridMove;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000j\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a=\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u00a2\u0006\u0002\u0010\u0007\u001aY\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0001b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u00a2\u0006\u0002\u0010\u0010\u001am\u0010\u0011\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\u0003b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u00a2\u0006\u0002\u0010\u001b\u001aW\u0010\u001c\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00010\u0003H\u0003b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u00a2\u0006\u0002\u0010!\u001aW\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u00042\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010$\u001a\u00020\u001e2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00010\u0003H\u0003b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u00a2\u0006\u0002\u0010&\u001aA\u0010'\u001a\u00020\u00012\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\u0003b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u00a2\u0006\u0002\u0010)\u001a'\u0010*\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u0004H\u0003b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u00a2\u0006\u0002\u0010+\"\u000e\u0010,\u001a\u00020-X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010.\u001a\u00020/X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u00100\u001a\u00020/X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u00101\u001a\u00020\u0016X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u00102\u001a\u00020/X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u00103\u001a\u00020/X\u0082T\u00a2\u0006\u0002\n\u0000\"\u0010\u00104\u001a\u000205X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u00106\u00a8\u00067\u00b2\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002\u00b2\u0006\f\u00108\u001a\u0004\u0018\u00010\u0004X\u008a\u008e\u0002\u00b2\u0006\n\u00109\u001a\u00020 X\u008a\u008e\u0002\u00b2\u0006\n\u0010:\u001a\u00020 X\u008a\u008e\u0002"}, d2={"DesktopGenresScreen", "", "onGenreClick", "Lkotlin/Function1;", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "GenresContent", "state", "Lcom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresState;", "onQueryChange", "(Lcom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "GenreGridContent", "visible", "", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreEntry;", "columns", "", "focusedIndex", "gridState", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "moveTo", "(Ljava/util/List;IILandroidx/compose/foundation/lazy/grid/LazyGridState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Header", "filterFocus", "Landroidx/compose/ui/focus/FocusRequester;", "onFilterFocus", "", "(Lcom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresState;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "FilterField", "query", "focus", "onFocusChange", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "PopularRow", "popular", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "EmptyFilter", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "PageBackground", "Landroidx/compose/ui/graphics/Brush;", "PAGE_PADDING", "", "GAP", "REVEAL_MARGIN_DP", "TILE_MIN_WIDTH", "TILE_HEIGHT", "FILTER_WIDTH", "Landroidx/compose/ui/unit/Dp;", "F", "KawaiiAnimesKMP:composeApp", "focusedSlug", "filterFocused", "focused"})
@SourceDebugExtension(value={"SMAP\nDesktopGenresScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopGenresScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresScreenKt\n+ 2 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,316:1\n54#2:317\n48#2,9:318\n1047#3,6:327\n1047#3,6:334\n1047#3,6:340\n1047#3,6:346\n1047#3,6:359\n1047#3,6:368\n1047#3,6:448\n1047#3,6:520\n1047#3,6:526\n1047#3,6:609\n1047#3,6:747\n1047#3,6:753\n1047#3,6:793\n1047#3,6:833\n1047#3,6:847\n1047#3,6:853\n75#4:333\n75#4:454\n75#4:519\n75#4:745\n363#5,7:352\n2199#5:608\n2200#5:650\n154#6:365\n154#6:366\n142#6:367\n142#6:439\n142#6:455\n142#6:456\n142#6:457\n142#6:486\n142#6:573\n142#6:574\n142#6:615\n142#6:616\n142#6:645\n142#6:723\n142#6:724\n142#6:725\n142#6:746\n154#6:759\n142#6:760\n142#6:799\n142#6:800\n154#6:859\n142#6:860\n99#7:374\n95#7,10:375\n106#7:447\n99#7,6:458\n106#7:539\n99#7:575\n95#7,10:576\n99#7,6:617\n106#7:649\n106#7:654\n81#8,6:385\n88#8,6:400\n81#8,6:417\n88#8,6:432\n96#8:442\n96#8:446\n81#8,6:464\n88#8,6:479\n81#8,6:497\n88#8,6:512\n96#8:534\n96#8:538\n81#8,6:551\n88#8,6:566\n81#8,6:586\n88#8,6:601\n81#8,6:623\n88#8,6:638\n96#8:648\n96#8:653\n96#8:657\n81#8,6:668\n88#8,6:683\n81#8,6:701\n88#8,6:716\n96#8:728\n96#8:732\n81#8,6:771\n88#8,6:786\n81#8,6:811\n88#8,6:826\n96#8:841\n96#8:845\n402#9,9:391\n411#9:406\n402#9,9:423\n411#9:438\n412#9,2:440\n412#9,2:444\n402#9,9:470\n411#9:485\n402#9,9:503\n411#9:518\n412#9,2:532\n412#9,2:536\n402#9,9:557\n411#9:572\n402#9,9:592\n411#9:607\n402#9,9:629\n411#9:644\n412#9,2:646\n412#9,2:651\n412#9,2:655\n402#9,9:674\n411#9:689\n402#9,9:707\n411#9:722\n412#9,2:726\n412#9,2:730\n402#9,9:777\n411#9:792\n402#9,9:817\n411#9:832\n412#9,2:839\n412#9,2:843\n87#10:407\n84#10,9:408\n94#10:443\n87#10:540\n83#10,10:541\n94#10:658\n87#10:690\n83#10,10:691\n94#10:729\n87#10:761\n84#10,9:762\n94#10:846\n70#11:487\n67#11,9:488\n77#11:535\n70#11:659\n68#11,8:660\n77#11:733\n70#11:801\n67#11,9:802\n77#11:842\n85#12:734\n85#12:736\n117#12,2:737\n85#12:739\n117#12,2:740\n85#12:742\n117#12,2:743\n1#13:735\n*S KotlinDebug\n*F\n+ 1 DesktopGenresScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresScreenKt\n*L\n78#1:317\n78#1:318,9\n80#1:327,6\n92#1:334,6\n93#1:340,6\n94#1:346,6\n98#1:359,6\n184#1:368,6\n216#1:448,6\n242#1:520,6\n246#1:526,6\n277#1:609,6\n108#1:747,6\n114#1:753,6\n151#1:793,6\n161#1:833,6\n190#1:847,6\n191#1:853,6\n90#1:333\n217#1:454\n237#1:519\n107#1:745\n96#1:352,7\n272#1:608\n272#1:650\n180#1:365\n181#1:366\n182#1:367\n203#1:439\n223#1:455\n224#1:456\n226#1:457\n228#1:486\n270#1:573\n271#1:574\n278#1:615\n280#1:616\n284#1:645\n300#1:723\n301#1:724\n303#1:725\n107#1:746\n149#1:759\n149#1:760\n152#1:799\n155#1:800\n192#1:859\n315#1:860\n200#1:374\n200#1:375,10\n200#1:447\n218#1:458,6\n218#1:539\n271#1:575\n271#1:576,10\n273#1:617,6\n273#1:649\n271#1:654\n200#1:385,6\n200#1:400,6\n201#1:417,6\n201#1:432,6\n201#1:442\n200#1:446\n218#1:464,6\n218#1:479,6\n229#1:497,6\n229#1:512,6\n229#1:534\n218#1:538\n268#1:551,6\n268#1:566,6\n271#1:586,6\n271#1:601,6\n273#1:623,6\n273#1:638,6\n273#1:648\n271#1:653\n268#1:657\n298#1:668,6\n298#1:683,6\n299#1:701,6\n299#1:716,6\n299#1:728\n298#1:732\n110#1:771,6\n110#1:786,6\n157#1:811,6\n157#1:826,6\n157#1:841\n110#1:845\n200#1:391,9\n200#1:406\n201#1:423,9\n201#1:438\n201#1:440,2\n200#1:444,2\n218#1:470,9\n218#1:485\n229#1:503,9\n229#1:518\n229#1:532,2\n218#1:536,2\n268#1:557,9\n268#1:572\n271#1:592,9\n271#1:607\n273#1:629,9\n273#1:644\n273#1:646,2\n271#1:651,2\n268#1:655,2\n298#1:674,9\n298#1:689\n299#1:707,9\n299#1:722\n299#1:726,2\n298#1:730,2\n110#1:777,9\n110#1:792\n157#1:817,9\n157#1:832\n157#1:839,2\n110#1:843,2\n201#1:407\n201#1:408,9\n201#1:443\n268#1:540\n268#1:541,10\n268#1:658\n299#1:690\n299#1:691,10\n299#1:729\n110#1:761\n110#1:762,9\n110#1:846\n229#1:487\n229#1:488,9\n229#1:535\n298#1:659\n298#1:660,8\n298#1:733\n157#1:801\n157#1:802,9\n157#1:842\n79#1:734\n93#1:736\n93#1:737,2\n94#1:739\n94#1:740,2\n216#1:742\n216#1:743,2\n*E\n"})
public final class DesktopGenresScreenKt {
    private static final Brush PageBackground;
    private static final float PAGE_PADDING = 36.0f;
    private static final float GAP = 16.0f;
    private static final int REVEAL_MARGIN_DP = 22;
    private static final float TILE_MIN_WIDTH = 220.0f;
    private static final float TILE_HEIGHT = 124.0f;
    private static final float FILTER_WIDTH;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1553769842, startOffset=3381, endOffset=3675)
    public static final void DesktopGenresScreen(Function1<? super String, Unit> onGenreClick, Modifier modifier, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty;
        block16: {
            int n2;
            int n3;
            block15: {
                block14: {
                    Intrinsics.checkNotNullParameter(onGenreClick, (String)"onGenreClick");
                    $composer = $composer.startRestartGroup(-1553769842);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changedInstance(onGenreClick) ? 4 : 2;
                    }
                    if ((n & 2) == 0) break block14;
                    n3 = $dirty;
                    n2 = 48;
                    break block15;
                }
                if (($changed & 0x30) != 0) break block16;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 32 : 16;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1553769842, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.DesktopGenresScreen (DesktopGenresScreen.kt:76)");
            }
            Composer $composer$iv = $composer;
            ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
            if (viewModelStoreOwner == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
            CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
            Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
            viewModelStoreOwner$iv = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(DesktopGenresViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)scope$iv, null);
            DesktopGenresViewModel viewModel = (DesktopGenresViewModel)viewModelStoreOwner$iv;
            State state2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            scope$iv = state2;
            scope$iv = state2;
            scope$iv = state2;
            DesktopGenresState desktopGenresState = (DesktopGenresState)state2.getValue();
            scope$iv = $composer;
            boolean invalid$iv = $composer.changedInstance((Object)viewModel);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                DesktopGenresState desktopGenresState2;
                desktopGenresState = desktopGenresState2 = desktopGenresState;
                KFunction value$iv = (KFunction)new Function1<String, Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(String p0) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                        ((DesktopGenresViewModel)((Object)((CallableReference)this).receiver)).setQuery((String)var1_1);
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            KFunction kFunction = (KFunction)object;
            DesktopGenresScreenKt.GenresContent(desktopGenresState, (Function1<? super String, Unit>)((Function1)kFunction), onGenreClick, modifier, $composer, DesktopGenresState.$stable | 0x380 & $dirty << 6 | 0x1C00 & $dirty << 6, 0);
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
            Function1<? super String, Unit> function1;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopGenresScreenKt.DesktopGenresScreen$lambda$2(function1, (Modifier)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=354683677, startOffset=3698, endOffset=7700)
    private static void GenresContent(DesktopGenresState state2, Function1<? super String, Unit> onQueryChange, Function1<? super String, Unit> onGenreClick, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block27: {
            int n2;
            int n3;
            block26: {
                block25: {
                    Intrinsics.checkNotNullParameter((Object)state2, (String)"state");
                    Intrinsics.checkNotNullParameter(onQueryChange, (String)"onQueryChange");
                    Intrinsics.checkNotNullParameter(onGenreClick, (String)"onGenreClick");
                    $composer = $composer.startRestartGroup(354683677);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changedInstance(onQueryChange) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changedInstance(onGenreClick) ? 256 : 128;
                    }
                    if ((n & 8) == 0) break block25;
                    n3 = $dirty;
                    n2 = 3072;
                    break block26;
                }
                if (($changed & 0xC00) != 0) break block27;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 2048 : 1024;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            Object object;
            int n4;
            List<GenreEntry> visible;
            MutableState filterFocused$delegate;
            MutableState focusedSlug$delegate;
            FocusRequester filterFocus;
            LazyGridState gridState;
            Function0 leaveToRail;
            block24: {
                Object object2;
                Object value$iv;
                Object object3;
                FocusRequester focusRequester;
                Object object4;
                void this_$iv;
                if ((n & 8) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)354683677, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.GenresContent (DesktopGenresScreen.kt:88)");
                }
                CompositionLocal compositionLocal = (CompositionLocal)RailFocusKt.getLocalFocusNavigationRail();
                Composer composer = $composer;
                Object object5 = composer.consume((CompositionLocal)this_$iv);
                leaveToRail = (Function0)object5;
                gridState = LazyGridStateKt.rememberLazyGridState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
                Composer $this$cache$iv = $composer;
                Object it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    FocusRequester value$iv2 = new FocusRequester();
                    $this$cache$iv.updateRememberedValue((Object)value$iv2);
                    object4 = value$iv2;
                } else {
                    object4 = it$iv;
                }
                filterFocus = focusRequester = (FocusRequester)object4;
                Composer $this$cache$iv2 = $composer;
                it$iv = $this$cache$iv2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    MutableState value$iv3 = SnapshotStateKt.mutableStateOf$default((Object)GenresFocusMemory.INSTANCE.getSlug(), null, (int)2, null);
                    $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                    object3 = value$iv3;
                } else {
                    object3 = it$iv;
                }
                $this$cache$iv = (MutableState)object3;
                focusedSlug$delegate = $this$cache$iv;
                Object $this$cache$iv3 = $composer;
                Object it$iv2 = $this$cache$iv3.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                    $this$cache$iv3.updateRememberedValue(value$iv);
                    object2 = value$iv;
                } else {
                    object2 = it$iv2;
                }
                $this$cache$iv2 = (MutableState)object2;
                filterFocused$delegate = $this$cache$iv2;
                visible = state2.getVisible();
                Object $this$indexOfFirst$iv = visible;
                int index$iv = 0;
                $this$cache$iv3 = $this$indexOfFirst$iv.iterator();
                while ($this$cache$iv3.hasNext()) {
                    value$iv = $this$cache$iv3.next();
                    $this$indexOfFirst$iv = (GenreEntry)value$iv;
                    if (Intrinsics.areEqual((Object)((GenreEntry)$this$indexOfFirst$iv).getGenre().getSlug(), (Object)DesktopGenresScreenKt.GenresContent$lambda$2((MutableState<String>)focusedSlug$delegate))) {
                        n4 = index$iv;
                        break block24;
                    }
                    ++index$iv;
                }
                n4 = -1;
            }
            int focusedIndex = RangesKt.coerceAtLeast((int)n4, (int)0);
            String string2 = DesktopGenresScreenKt.GenresContent$lambda$2((MutableState<String>)focusedSlug$delegate);
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                String index$iv;
                string2 = index$iv = string2;
                Function2 value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((MutableState<String>)focusedSlug$delegate, null){
                    private int label;
                    private /* synthetic */ MutableState<String> $focusedSlug$delegate;
                    {
                        void var2_2;
                        void var1_1;
                        this.$focusedSlug$delegate = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        GenresFocusMemory.setSlug(DesktopGenresScreenKt.access$GenresContent$lambda$2(this.$focusedSlug$delegate));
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
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Function2 function2 = (Function2)object;
            EffectsKt.LaunchedEffect((Object)string2, (Function2)function2, (Composer)$composer, (int)0);
            BoxWithConstraintsKt.BoxWithConstraints((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (Brush)PageBackground, null, (float)0.0f, (int)6, null), null, (boolean)false, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1549681165, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopGenresScreenKt.GenresContent$lambda$9(focusedIndex, visible, gridState, leaveToRail, onGenreClick, state2, onQueryChange, filterFocused$delegate, filterFocus, focusedSlug$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)3072, (int)6);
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
            DesktopGenresState desktopGenresState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopGenresScreenKt.GenresContent$lambda$10(desktopGenresState, (Function1)var1_1, (Function1)var2_2, (Modifier)var3_3, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1512710695, startOffset=7722, endOffset=8702)
    private static final void GenreGridContent(List<GenreEntry> visible, int columns, int focusedIndex, LazyGridState gridState, Function1<? super Integer, Unit> moveTo, Function1<? super String, Unit> onGenreClick, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-1512710695);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed(visible) : $composer.changedInstance(visible)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(columns) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(focusedIndex) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed((Object)gridState) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(moveTo) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onGenreClick) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            GridCells.Fixed fixed;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1512710695, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.GenreGridContent (DesktopGenresScreen.kt:175)");
            }
            GridCells.Fixed fixed2 = new GridCells.Fixed(columns);
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)16.0f));
            Arrangement.HorizontalOrVertical horizontalOrVertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)16.0f));
            float f = Dp.constructor-impl((float)10.0f);
            float f2 = Dp.constructor-impl((float)84.0f);
            float f3 = Dp.constructor-impl((float)6.0f);
            float f4 = Dp.constructor-impl((float)6.0f);
            PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4((float)f3, (float)f, (float)f4, (float)f2);
            Modifier modifier = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Object object = (GridCells)fixed2;
            Modifier modifier2 = modifier;
            LazyGridState lazyGridState = gridState;
            PaddingValues paddingValues2 = paddingValues;
            boolean bl = false;
            Arrangement.Vertical vertical = (Arrangement.Vertical)horizontalOrVertical2;
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)horizontalOrVertical;
            Object v7 = null;
            boolean bl2 = false;
            Object v9 = null;
            Object v10 = null;
            Composer composer = $composer;
            boolean invalid$iv = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance(visible)) | ($dirty & 0x380) == 256 | ($dirty & 0xE000) == 16384 | ($dirty & 0x70000) == 131072;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Arrangement.Horizontal horizontal2 = horizontal;
                modifier = vertical;
                paddingValues = paddingValues2;
                horizontalOrVertical2 = lazyGridState;
                horizontalOrVertical = modifier2;
                it$iv = object;
                Function1 function1 = arg_0 -> DesktopGenresScreenKt.GenreGridContent$lambda$0$0(visible, focusedIndex, moveTo, onGenreClick, arg_0);
                object = it$iv;
                modifier2 = horizontalOrVertical;
                lazyGridState = horizontalOrVertical2;
                paddingValues2 = paddingValues;
                bl = false;
                vertical = modifier;
                horizontal = horizontal2;
                v7 = null;
                bl2 = false;
                v9 = null;
                v10 = null;
                Function1 value$iv = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                fixed = value$iv;
            } else {
                fixed = fixed2;
            }
            paddingValues = (Function1)fixed;
            LazyGridDslKt.LazyVerticalGrid((GridCells)object, (Modifier)modifier2, (LazyGridState)lazyGridState, (PaddingValues)paddingValues2, (boolean)bl, (Arrangement.Vertical)vertical, (Arrangement.Horizontal)horizontal, v7, (boolean)bl2, v9, v10, (Function1)paddingValues, (Composer)$composer, (int)(0x1B0030 | 0x380 & $dirty >> 3), (int)0, (int)1936);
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
            List<GenreEntry> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopGenresScreenKt.GenreGridContent$lambda$1(list, (int)var1_1, (int)var2_2, (LazyGridState)var3_3, moveTo, onGenreClick, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1416822244, startOffset=8724, endOffset=9459)
    private static final void Header(DesktopGenresState state2, Function1<? super String, Unit> onQueryChange, FocusRequester filterFocus, Function1<? super Boolean, Unit> onFilterFocus, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(1416822244);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onQueryChange) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed((Object)filterFocus) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onFilterFocus) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer3;
            RowScope measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void verticalAlignment$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1416822244, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.Header (DesktopGenresScreen.kt:198)");
            }
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontal, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)48);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            measurePolicy$iv$iv2 = (RowScope)RowScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = RowScope.weight$default((RowScope)measurePolicy$iv$iv2, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            void $composer$iv22 = $composer3;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv22, (int)0);
            void $composer$iv$iv2 = $composer$iv22;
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
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)"G\u00e9neros", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)34), null, (FontWeight)FontWeight.Companion.getExtraBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x186186, (int)0, (int)262058);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer2, (int)6);
            TextKt.Text-Nvy7gAk((String)(((CharSequence)state2.getQuery()).length() == 0 ? state2.getAll().size() + " g\u00e9neros para explorar" : state2.getVisible().size() + " resultados"), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24960, (int)0, (int)262122);
            $composer$iv$iv$iv2.endNode();
            DesktopGenresScreenKt.FilterField(state2.getQuery(), onQueryChange, filterFocus, onFilterFocus, (Composer)$composer3, 0x70 & $dirty | 0x380 & $dirty | 0x1C00 & $dirty);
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
            DesktopGenresState desktopGenresState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopGenresScreenKt.Header$lambda$1(desktopGenresState, (Function1)var1_1, (FocusRequester)var2_2, (Function1)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=709269617, startOffset=9481, endOffset=11858)
    private static final void FilterField(String query, Function1<? super String, Unit> onQueryChange, FocusRequester focus, Function1<? super Boolean, Unit> onFocusChange, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(709269617);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)query) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onQueryChange) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed((Object)focus) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onFocusChange) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            Object object;
            Object object2;
            Function1 value$iv;
            Alignment $this$cache$iv;
            void this_$iv;
            Alignment $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void modifier$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            Object this_$iv2;
            MutableState mutableState;
            Object object3;
            MutableState value$iv2;
            Composer $this$cache$iv2;
            Object it$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)709269617, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.FilterField (DesktopGenresScreen.kt:214)");
            }
            if ((it$iv = ($this$cache$iv2 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object3 = value$iv2;
            } else {
                object3 = it$iv;
            }
            MutableState focused$delegate = mutableState = (MutableState)object3;
            $this$cache$iv2 = (CompositionLocal)CompositionLocalsKt.getLocalFocusManager();
            value$iv2 = $composer;
            this_$iv2 = value$iv2.consume((CompositionLocal)this_$iv2);
            FocusManager focusManager = (FocusManager)this_$iv2;
            this_$iv2 = PaddingKt.padding-VpY3zN4((Modifier)BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)FILTER_WIDTH), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(DesktopGenresScreenKt.FilterField$lambda$1((MutableState<Boolean>)focused$delegate) ? 0.14f : 0.08f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)(DesktopGenresScreenKt.FilterField$lambda$1((MutableState<Boolean>)focused$delegate) ? Dp.constructor-impl((float)2.0f) : Dp.constructor-impl((float)1.0f)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(DesktopGenresScreenKt.FilterField$lambda$1((MutableState<Boolean>)focused$delegate) ? 0.8f : 0.14f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)11.0f));
            value$iv2 = Alignment.Companion.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
            it$iv = this_$iv2;
            this_$iv2 = (Arrangement.Horizontal)horizontalOrVertical;
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            verticalAlignment$iv = modifier$iv;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope $this$FilterField_u24lambda_u243 = (RowScope)RowScopeInstance.INSTANCE;
            ImageVector compositeKeyHash$iv$iv22 = SearchKt.getSearch((Icons.Rounded)Icons.Rounded.INSTANCE);
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            localMap$iv$iv = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
            IconKt.Icon-ww6aTOc((ImageVector)compositeKeyHash$iv$iv22, null, (Modifier)localMap$iv$iv, (long)l, (Composer)$composer2, (int)3504, (int)0);
            compositeKeyHash$iv$iv22 = RowScope.weight$default((RowScope)$this$FilterField_u24lambda_u243, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            void $composer$iv3 = $composer2;
            $composer2 = Alignment.Companion.getTopStart();
            measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$composer2, (boolean)false);
            $this$FilterField_u24lambda_u243 = modifier$iv;
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            Object localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv2 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            if (((CharSequence)query).length() == 0) {
                $composer2.startReplaceGroup(472304208);
                TextKt.Text-Nvy7gAk((String)"Escribe para filtrar", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.45f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24966, (int)0, (int)262122);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(472418567);
                $composer2.endReplaceGroup();
            }
            materialized$iv$iv = (CompositionLocal)TextKt.getLocalTextStyle();
            Alignment compositeKeyHash$iv$iv32 = $composer2;
            localMap$iv$iv2 = compositeKeyHash$iv$iv32.consume((CompositionLocal)this_$iv);
            function02 = ((TextStyle)localMap$iv$iv2).merge(new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp((int)14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFC, null));
            SolidColor solidColor = new SolidColor(Color.Companion.getWhite-0d7_KjU(), null);
            Modifier modifier = FocusRequesterModifierKt.focusRequester((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (FocusRequester)focus);
            compositeKeyHash$iv$iv32 = $composer2;
            boolean invalid$iv = ($dirty & 0x1C00) == 2048;
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                modifier = invalid$iv = modifier;
                value$iv = arg_0 -> DesktopGenresScreenKt.FilterField$lambda$3$0$0$0(onFocusChange, focused$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv2;
            }
            value$iv = (Function1)object2;
            Modifier modifier2 = FocusChangedModifierKt.onFocusChanged((Modifier)modifier, (Function1)value$iv);
            $this$cache$iv = $composer2;
            invalid$iv = ($dirty & 0x70) == 32 | $composer.changedInstance((Object)focusManager);
            it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Modifier modifier3;
                modifier2 = modifier3 = modifier2;
                value$iv = (Function1)new Function1<KeyEvent, Boolean>(onQueryChange, focusManager){
                    private /* synthetic */ Function1<String, Unit> $onQueryChange;
                    private /* synthetic */ FocusManager $focusManager;
                    {
                        void var2_2;
                        void var1_1;
                        this.$onQueryChange = var1_1;
                        this.$focusManager = var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Boolean invoke-ZmokQxo(Object event) {
                        boolean bl;
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                        if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)var1_1);
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
                            this.$onQueryChange.invoke((Object)"");
                            FocusManager.clearFocus$default((FocusManager)this.$focusManager, (boolean)false, (int)1, null);
                            bl = true;
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                            FocusManager.clearFocus$default((FocusManager)this.$focusManager, (boolean)false, (int)1, null);
                            bl = true;
                        } else {
                            bl = false;
                        }
                        return bl;
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv2;
            }
            Function1 function1 = (Function1)object;
            Modifier modifier4 = KeyInputModifierKt.onPreviewKeyEvent((Modifier)modifier2, (Function1)function1);
            BasicTextFieldKt.BasicTextField((String)query, onQueryChange, (Modifier)modifier4, (boolean)false, (boolean)false, (TextStyle)function02, null, null, (boolean)true, (int)0, (int)0, null, null, null, (Brush)((Brush)solidColor), null, (Composer)$composer2, (int)(0x6000000 | 0xE & $dirty | 0x70 & $dirty), (int)24576, (int)48856);
            $composer$iv$iv$iv2.endNode();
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopGenresScreenKt.FilterField$lambda$4(string2, (Function1)var1_1, (FocusRequester)var2_2, (Function1)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1976312042, startOffset=11880, endOffset=13397)
    private static final void PopularRow(List<GenreEntry> popular, Function1<? super String, Unit> onGenreClick, Composer $composer, int $changed) {
        void var2_2;
        $composer = $composer.startRestartGroup(1976312042);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed(popular) : $composer.changedInstance(popular)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onGenreClick) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void horizontalArrangement$iv;
            void $composer2;
            Arrangement.Horizontal measurePolicy$iv$iv;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1976312042, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.PopularRow (DesktopGenresScreen.kt:266)");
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
            TextKt.Text-Nvy7gAk((String)"POPULARES", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.45f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)11), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)TextUnitKt.getSp((double)1.6), null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x6186186, (int)0, (int)261802);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer2, (int)6);
            measurePolicy$iv$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
            void $composer$iv3 = $composer2;
            modifier$iv = (Modifier)Modifier.Companion;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)6);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv2 = $composer$iv$iv$iv2;
            RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(1087376510);
            Object object = popular;
            object = object.iterator();
            while (object.hasNext()) {
                void $composer3;
                void measurePolicy$iv$iv2;
                void modifier$iv$iv2;
                void verticalAlignment$iv2;
                void horizontalArrangement$iv2;
                Object object2;
                MutableInteractionSource mutableInteractionSource;
                Object object3;
                MutableInteractionSource value$iv2;
                Object compositeKeyHash$iv$iv22 = object.next();
                GenreEntry entry = (GenreEntry)compositeKeyHash$iv$iv22;
                Modifier modifier = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
                Modifier $this$cache$iv = $composer2;
                Object it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    $this$Layout_u24lambda_u240$iv$iv2 = modifier;
                    modifier = $this$Layout_u24lambda_u240$iv$iv2;
                    value$iv2 = InteractionSourceKt.MutableInteractionSource();
                    $this$cache$iv.updateRememberedValue((Object)value$iv2);
                    object3 = value$iv2;
                } else {
                    object3 = it$iv;
                }
                it$iv = (MutableInteractionSource)object3;
                Object object4 = it$iv;
                Object v3 = null;
                boolean bl = false;
                Object v5 = null;
                Object v6 = null;
                $this$cache$iv = $composer2;
                boolean invalid$iv2 = ($dirty & 0x70) == 32 | $composer.changedInstance((Object)entry);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                    mutableInteractionSource = object4;
                    Modifier invalid$iv2 = modifier;
                    it$iv = () -> DesktopGenresScreenKt.PopularRow$lambda$0$0$0$1$0(onGenreClick, entry);
                    modifier = invalid$iv2;
                    object4 = mutableInteractionSource;
                    v3 = null;
                    bl = false;
                    v5 = null;
                    v6 = null;
                    Object value$iv = it$iv;
                    $this$cache$iv.updateRememberedValue(value$iv);
                    object2 = value$iv;
                } else {
                    object2 = it$iv;
                }
                it$iv = (Function0)object2;
                Modifier modifier2 = ClickableKt.clickable-O2vRcR0$default((Modifier)modifier, (MutableInteractionSource)object4, v3, (boolean)bl, v5, v6, (Function0)it$iv, (int)28, null);
                float it$iv32 = Dp.constructor-impl((float)8.0f);
                float $this$cache$iv2 = Dp.constructor-impl((float)14.0f);
                float value$iv = Dp.constructor-impl((float)7.0f);
                float f = Dp.constructor-impl((float)7.0f);
                $this$cache$iv = PaddingKt.padding-qDBjuR0((Modifier)modifier2, (float)it$iv32, (float)value$iv, (float)$this$cache$iv2, (float)f);
                modifier2 = Alignment.Companion.getCenterVertically();
                Arrangement.HorizontalOrVertical it$iv32 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                value$iv2 = (Arrangement.Horizontal)it$iv32;
                mutableInteractionSource = modifier2;
                void $composer$iv4 = $composer2;
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv2, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv4, (int)54);
                void $composer$iv$iv3 = $composer$iv4;
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
                CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv2);
                Function0 function03 = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv3 = $composer$iv$iv3;
                if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv3.startReusableNode();
                if ($composer$iv$iv$iv3.getInserting()) {
                    void factory$iv$iv$iv;
                    $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                void $composer$iv5 = $composer$iv$iv$iv3;
                RowScope cfr_ignored_2 = (RowScope)RowScopeInstance.INSTANCE;
                Object[] objectArray = new Color[2];
                Object[] objectArray2 = objectArray;
                objectArray[0] = Color.box-impl((long)entry.getGenre().getColorStart-0d7_KjU());
                objectArray2[1] = Color.box-impl((long)entry.getGenre().getColorEnd-0d7_KjU());
                BoxKt.Box((Modifier)BackgroundKt.background$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)18.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (Brush)Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (long)0L, (long)0L, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (Composer)$composer3, (int)0);
                TextKt.Text-Nvy7gAk((String)entry.getGenre().getName(), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)13), null, (FontWeight)FontWeight.Companion.getSemiBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)1597824, (int)0, (int)262058);
                TextKt.Text-Nvy7gAk((String)String.valueOf(entry.getCount()), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)24960, (int)0, (int)262122);
                $composer$iv$iv$iv3.endNode();
            }
            $composer2.endReplaceGroup();
            $composer$iv$iv$iv2.endNode();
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
            List<GenreEntry> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopGenresScreenKt.PopularRow$lambda$1(list, (Function1)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=509532808, startOffset=13419, endOffset=13988)
    private static final void EmptyFilter(String query, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(509532808);
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer.changed((Object)query) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty2 & 3) != 2, $dirty2 & 1)) {
            void var3_4;
            void $composer2;
            void modifier$iv$iv;
            void horizontalAlignment$iv;
            Alignment.Horizontal measurePolicy$iv$iv;
            void modifier$iv$iv2;
            void contentAlignment$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)509532808, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.EmptyFilter (DesktopGenresScreen.kt:296)");
            }
            Modifier $dirty2 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Alignment alignment = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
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
            measurePolicy$iv$iv = Alignment.Companion.getCenterHorizontally();
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            localMap$iv$iv = Arrangement.INSTANCE.getTop();
            measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)localMap$iv$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)48);
            Composer $composer$iv$iv2 = $composer$iv2;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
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
            Composer $composer$iv3 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            StateMascotKt.StateMascot-6a0pyJM(StateMascotPose.Search, null, Dp.constructor-impl((float)132.0f), (Composer)$composer2, 390, 2);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)10.0f)), (Composer)$composer2, (int)6);
            TextKt.Text-Nvy7gAk((String)"Sin resultados", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)20), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x186186, (int)0, (int)262058);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)6.0f)), (Composer)$composer2, (int)6);
            TextKt.Text-Nvy7gAk((String)("Ning\u00fan g\u00e9nero coincide con \"" + query + "\""), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24960, (int)0, (int)262122);
            var3_4.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopGenresScreenKt.EmptyFilter$lambda$1(string2, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    private static final DesktopGenresState DesktopGenresScreen$lambda$0(State<DesktopGenresState> $state$delegate) {
        State<DesktopGenresState> state2 = $state$delegate;
        return (DesktopGenresState)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void GenresContent$lambda$9$moveTo(List<GenreEntry> visible, MutableState<String> focusedSlug$delegate, int index) {
        void var2_2;
        GenreEntry genreEntry = (GenreEntry)CollectionsKt.getOrNull(visible, (int)var2_2);
        if (genreEntry != null) {
            GenreEntry genreEntry2;
            String string2;
            GenreEntry it = genreEntry;
            void v1 = string2;
            string2 = genreEntry2.getGenre().getSlug();
            genreEntry2 = v1;
            genreEntry2 = v1;
            genreEntry2.setValue(string2);
            return;
        }
    }

    private static final String GenresContent$lambda$2(MutableState<String> $focusedSlug$delegate) {
        State state2 = (State)$focusedSlug$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void GenresContent$lambda$3(MutableState<String> $focusedSlug$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final boolean GenresContent$lambda$5(MutableState<Boolean> $filterFocused$delegate) {
        State state2 = (State)$filterFocused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void GenresContent$lambda$6(MutableState<Boolean> $filterFocused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean FilterField$lambda$1(MutableState<Boolean> $focused$delegate) {
        State state2 = (State)$focused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void FilterField$lambda$2(MutableState<Boolean> $focused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopGenresScreen$lambda$2(Function1 $onGenreClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopGenresScreenKt.DesktopGenresScreen((Function1<? super String, Unit>)$onGenreClick, (Modifier)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GenresContent$lambda$9$4$0$0(MutableState $filterFocused$delegate, boolean it) {
        void var1_1;
        MutableState mutableState = $filterFocused$delegate;
        Boolean bl = (boolean)var1_1;
        mutableState.setValue((Object)bl);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1549681165, startOffset=4432, endOffset=7698)
    private static final Unit GenresContent$lambda$9(int $focusedIndex2, List $visible, LazyGridState $gridState, Function0 $leaveToRail, Function1 $onGenreClick, DesktopGenresState $state, Function1 $onQueryChange, MutableState $filterFocused$delegate, FocusRequester $filterFocus, MutableState $focusedSlug$delegate, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$BoxWithConstraints, (String)"$this$BoxWithConstraints");
        int $dirty2 = $changed2;
        if (($changed2 & 6) == 0) {
            $dirty2 |= $composer.changed((Object)$this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x13) != 18, $dirty2 & 1)) {
            void var3_6;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Function1 function1;
            Function1 value$iv;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            Object object;
            Object object2;
            Integer n;
            Composer $this$cache$iv;
            void this_$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1549681165, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.GenresContent.<anonymous> (DesktopGenresScreen.kt:100)");
            }
            int columns = GenreGrid.columnsFor$default$528250b7(GenreGrid.INSTANCE, $this$BoxWithConstraints.getMaxWidth-D9Ej5fM() - 72.0f, 220.0f, 16.0f, 0, 8);
            CompositionLocal $changed2 = (CompositionLocal)CompositionLocalsKt.getLocalDensity();
            Composer $dirty2 = $composer;
            Object object3 = $dirty2.consume((CompositionLocal)this_$iv);
            $dirty2 = (Density)object3;
            int revealMargin = $dirty2.roundToPx-0680j_4(Dp.constructor-impl((float)22.0f));
            Integer n2 = $focusedIndex2;
            Integer n3 = columns;
            Integer n4 = $visible.size();
            $dirty2 = $composer;
            boolean invalid$iv = $composer.changed((Object)$gridState) | $composer.changed($focusedIndex2) | $composer.changed(columns) | $composer.changed(revealMargin);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Integer n5 = n4;
                Integer n6 = n3;
                n = n2;
                Function2 function2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>($gridState, $focusedIndex2, columns, revealMargin, null){
                    private int label;
                    private /* synthetic */ LazyGridState $gridState;
                    private /* synthetic */ int $focusedIndex;
                    private /* synthetic */ int $columns;
                    private /* synthetic */ int $revealMargin;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$gridState = var1_1;
                        this.$focusedIndex = var2_2;
                        this.$columns = var3_3;
                        this.$revealMargin = $revealMargin;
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
                                if (GridRevealKt.revealItem(this.$gridState, this.$focusedIndex, this.$columns, this.$revealMargin, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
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
                };
                n2 = n;
                n3 = n6;
                n4 = n5;
                Function2 value$iv2 = function2;
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object2 = value$iv2;
            } else {
                object2 = it$iv;
            }
            Function2 value$iv2 = (Function2)object2;
            EffectsKt.LaunchedEffect((Object)n2, (Object)n3, (Object)n4, (Function2)value$iv2, (Composer)$composer, (int)0);
            Object object4 = KeyboardFocusGuardKt.keyboardFocusGuard(SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), null, !DesktopGenresScreenKt.GenresContent$lambda$5((MutableState<Boolean>)$filterFocused$delegate), $composer, 6, 1);
            $this$cache$iv = $composer;
            invalid$iv = $composer.changed($focusedIndex2) | $composer.changed(columns) | $composer.changed((Object)$leaveToRail) | $composer.changedInstance((Object)$visible) | $composer.changed((Object)$onGenreClick) | $composer.changedInstance((Object)$state) | $composer.changed((Object)$onQueryChange);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                n = object4;
                object4 = n;
                value$iv2 = (Function1)new Function1<KeyEvent, Boolean>($focusedIndex2, columns, $filterFocus, (Function0<Unit>)$leaveToRail, (List<GenreEntry>)$visible, $state, (Function1<? super String, Unit>)$onQueryChange, (MutableState<Boolean>)$filterFocused$delegate, (MutableState<String>)$focusedSlug$delegate, (Function1<? super String, Unit>)$onGenreClick){
                    private /* synthetic */ int $focusedIndex;
                    private /* synthetic */ int $columns;
                    private /* synthetic */ FocusRequester $filterFocus;
                    private /* synthetic */ Function0<Unit> $leaveToRail;
                    private /* synthetic */ List<GenreEntry> $visible;
                    private /* synthetic */ DesktopGenresState $state;
                    private /* synthetic */ Function1<String, Unit> $onQueryChange;
                    private /* synthetic */ MutableState<Boolean> $filterFocused$delegate;
                    private /* synthetic */ MutableState<String> $focusedSlug$delegate;
                    private /* synthetic */ Function1<String, Unit> $onGenreClick;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$focusedIndex = var1_1;
                        this.$columns = var2_2;
                        this.$filterFocus = var3_3;
                        this.$leaveToRail = $leaveToRail;
                        this.$visible = $visible;
                        this.$state = $state;
                        this.$onQueryChange = $onQueryChange;
                        this.$filterFocused$delegate = $filterFocused$delegate;
                        this.$focusedSlug$delegate = $focusedSlug$delegate;
                        this.$onGenreClick = $onGenreClick;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Boolean invoke-ZmokQxo(Object event) {
                        void var1_1;
                        GridMove gridMove;
                        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                        if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        if (DesktopGenresScreenKt.access$GenresContent$lambda$5(this.$filterFocused$delegate)) {
                            return Boolean.FALSE;
                        }
                        if (Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)event), (long)Key.Companion.getTab-EK5gGoQ()) || Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)event), (long)Key.Companion.getDirectionUp-EK5gGoQ()) && this.$focusedIndex < this.$columns) {
                            FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)this.$filterFocus, (int)0, (int)1, null);
                            return Boolean.TRUE;
                        }
                        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
                            gridMove = GridMove.Right;
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
                            gridMove = GridMove.Down;
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
                            gridMove = GridMove.Up;
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveHome-EK5gGoQ())) {
                            gridMove = GridMove.Home;
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveEnd-EK5gGoQ())) {
                            gridMove = GridMove.End;
                        } else {
                            void it;
                            if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
                                if (GenreGrid.isFirstColumn(this.$focusedIndex, this.$columns)) {
                                    this.$leaveToRail.invoke();
                                } else {
                                    DesktopGenresScreenKt.access$GenresContent$lambda$9$moveTo(this.$visible, this.$focusedSlug$delegate, GenreGrid.next(this.$focusedIndex, GridMove.Left, this.$columns, this.$visible.size()));
                                }
                                return Boolean.TRUE;
                            }
                            if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                                GenreEntry genreEntry = (GenreEntry)CollectionsKt.getOrNull(this.$visible, (int)this.$focusedIndex);
                                if (genreEntry != null) {
                                    event = genreEntry;
                                    Function1<String, Unit> function1 = this.$onGenreClick;
                                    function1.invoke((Object)it.getGenre().getSlug());
                                }
                                return Boolean.TRUE;
                            }
                            if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
                                if (((CharSequence)this.$state.getQuery()).length() > 0) {
                                    this.$onQueryChange.invoke((Object)"");
                                }
                                return ((CharSequence)this.$state.getQuery()).length() > 0;
                            }
                            Character c = TypeToSearchKt.typedCharacter-ZmokQxo(it);
                            if (c == null) {
                                return Boolean.FALSE;
                            }
                            char typed = c.charValue();
                            this.$onQueryChange.invoke((Object)(this.$state.getQuery() + typed));
                            FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)this.$filterFocus, (int)0, (int)1, null);
                            return Boolean.TRUE;
                        }
                        GridMove move2 = gridMove;
                        DesktopGenresScreenKt.access$GenresContent$lambda$9$moveTo(this.$visible, this.$focusedSlug$delegate, GenreGrid.next(this.$focusedIndex, (GridMove)var1_1, this.$columns, this.$visible.size()));
                        return Boolean.TRUE;
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv;
            }
            value$iv2 = (Function1)object;
            value$iv2 = PaddingKt.padding-VpY3zN4((Modifier)KeyInputModifierKt.onKeyEvent((Modifier)object4, (Function1)value$iv2), (float)Dp.constructor-impl((float)36.0f), (float)Dp.constructor-impl((float)28.0f));
            Composer $composer$iv = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            it$iv = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope $this$GenresContent_u24lambda_u249_u244 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            DesktopGenresState desktopGenresState = $state;
            Function1 function12 = $onQueryChange;
            Object object5 = $filterFocus;
            Composer $this$cache$iv2 = $composer;
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                it$iv2 = object5;
                Function1 compositeKeyHash$iv$iv2 = function12;
                DesktopGenresState desktopGenresState2 = desktopGenresState;
                $filterFocused$delegate = arg_0 -> DesktopGenresScreenKt.GenresContent$lambda$9$4$0$0($filterFocused$delegate, arg_0);
                desktopGenresState = desktopGenresState2;
                function12 = compositeKeyHash$iv$iv2;
                object5 = it$iv2;
                value$iv = $filterFocused$delegate;
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                function1 = value$iv;
            } else {
                function1 = value$iv;
            }
            value$iv = function1;
            DesktopGenresScreenKt.Header(desktopGenresState, (Function1<? super String, Unit>)function12, object5, (Function1<? super Boolean, Unit>)value$iv, $composer, 3456);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)18.0f)), (Composer)$composer, (int)6);
            if (((CharSequence)$state.getQuery()).length() == 0 && !((Collection)$state.getPopular()).isEmpty()) {
                $composer.startReplaceGroup(-1077421085);
                DesktopGenresScreenKt.PopularRow($state.getPopular(), (Function1<? super String, Unit>)$onGenreClick, $composer, 0);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)18.0f)), (Composer)$composer, (int)6);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1077307687);
                $composer.endReplaceGroup();
            }
            value$iv = ColumnScope.weight$default((ColumnScope)$this$GenresContent_u24lambda_u249_u244, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            Composer $composer$iv3 = $composer;
            $this$cache$iv2 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv2, (boolean)false);
            Composer $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 compositeKeyHash$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv4 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            if ($visible.isEmpty()) {
                $composer.startReplaceGroup(-1645568557);
                DesktopGenresScreenKt.EmptyFilter($state.getQuery(), (Composer)$composer, 0);
                $composer.endReplaceGroup();
            } else {
                Object object6;
                KFunction kFunction;
                void var2_4;
                void $this$cache$iv3;
                $composer.startReplaceGroup(-1645497288);
                List list = $visible;
                int n7 = columns;
                int n8 = $focusedIndex2;
                LazyGridState lazyGridState = $gridState;
                void $focusedIndex2 = $composer;
                boolean invalid$iv2 = $composer.changedInstance((Object)$visible);
                Object it$iv32 = $this$cache$iv3.rememberedValue();
                if (var2_4 != false || it$iv32 == Composer.Companion.getEmpty()) {
                    void var1_2;
                    void value$iv3;
                    LazyGridState lazyGridState2 = lazyGridState;
                    int it$iv32 = n8;
                    int n9 = n7;
                    List list2 = list;
                    $visible = (KFunction)new Function1<Integer, Unit>((List<GenreEntry>)$visible, (MutableState<String>)$focusedSlug$delegate){
                        private /* synthetic */ List<GenreEntry> $visible;
                        private /* synthetic */ MutableState<String> $focusedSlug$delegate;
                        {
                            void var2_2;
                            void var1_1;
                            this.$visible = var1_1;
                            this.$focusedSlug$delegate = var2_2;
                            super(1, Intrinsics.Kotlin.class, "moveTo", "GenresContent$lambda$9$moveTo(Ljava/util/List;Landroidx/compose/runtime/MutableState;I)V", 0);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private void invoke(int p0) {
                            void var1_1;
                            DesktopGenresScreenKt.access$GenresContent$lambda$9$moveTo(this.$visible, this.$focusedSlug$delegate, (int)var1_1);
                        }
                    };
                    list = list2;
                    n7 = n9;
                    n8 = it$iv32;
                    lazyGridState = lazyGridState2;
                    kFunction.updateRememberedValue((Object)value$iv3);
                    object6 = var1_2;
                } else {
                    object6 = it$iv32;
                }
                kFunction = (KFunction)object6;
                DesktopGenresScreenKt.GenreGridContent(list, n7, n8, lazyGridState, (Function1<? super Integer, Unit>)((Function1)kFunction), (Function1<? super String, Unit>)$onGenreClick, (Composer)$composer, 0);
                $composer.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            var3_6.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var11_18;
            var11_18.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GenresContent$lambda$10(DesktopGenresState $state, Function1 $onQueryChange, Function1 $onGenreClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopGenresScreenKt.GenresContent($state, (Function1<? super String, Unit>)var1_1, (Function1<? super String, Unit>)var2_2, (Modifier)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object GenreGridContent$lambda$0$0$0(List $visible, int it) {
        void var1_1;
        return ((GenreEntry)$visible.get((int)var1_1)).getGenre().getSlug();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GenreGridContent$lambda$0$0$1$0$0(Function1 $moveTo, int $index) {
        void var1_1;
        $moveTo.invoke((Object)((int)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GenreGridContent$lambda$0$0$1$1$0(Function1 $onGenreClick, GenreEntry $entry) {
        void var1_1;
        $onGenreClick.invoke((Object)var1_1.getGenre().getSlug());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1832373599, startOffset=8336, endOffset=8694)
    private static final Unit GenreGridContent$lambda$0$0$1(List $visible, int $focusedIndex2, Function1 $moveTo, Function1 $onGenreClick, LazyGridItemScope $this$items, int index, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$items, (String)"$this$items");
        int $dirty = $changed;
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(index) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x91) != 144, $dirty & 1)) {
            Object object;
            Function0 function0;
            Object object2;
            Object value$iv;
            Function0 $this$cache$iv;
            Function0 entry;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1832373599, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.GenreGridContent.<anonymous>.<anonymous>.<anonymous> (DesktopGenresScreen.kt:185)");
            }
            Object object3 = entry = (GenreEntry)$visible.get(index);
            boolean bl = index == $focusedIndex2;
            Composer $focusedIndex2 = $composer;
            boolean invalid$iv2 = $composer.changed((Object)$moveTo) | ($dirty & 0x70) == 32;
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                boolean it$iv2 = bl;
                GenreEntry invalid$iv2 = object3;
                $moveTo = () -> DesktopGenresScreenKt.GenreGridContent$lambda$0$0$1$0$0($moveTo, index);
                object3 = invalid$iv2;
                bl = it$iv2;
                $this$cache$iv.updateRememberedValue(value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv2;
            }
            Function0 function02 = $this$cache$iv = (Function0)object2;
            $this$cache$iv = $composer;
            boolean invalid$iv3 = $composer.changed((Object)$onGenreClick) | $composer.changedInstance((Object)entry);
            Object it$iv32 = $this$cache$iv.rememberedValue();
            if (invalid$iv3 || it$iv32 == Composer.Companion.getEmpty()) {
                void var2_3;
                Function0 function03;
                void var3_4;
                value$iv = function02;
                boolean it$iv32 = bl;
                GenreEntry genreEntry = object3;
                function03 = () -> DesktopGenresScreenKt.GenreGridContent$lambda$0$0$1$1$0((Function1)var3_4, (GenreEntry)function03);
                object3 = genreEntry;
                bl = it$iv32;
                function02 = value$iv;
                value$iv = function03;
                function0.updateRememberedValue(value$iv);
                object = var2_3;
            } else {
                object = it$iv32;
            }
            function0 = (Function0)object;
            GenreTileKt.GenreTile((GenreEntry)object3, bl, (Function0<Unit>)function02, (Function0<Unit>)function0, SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)124.0f)), $composer, 0x6000 | GenreEntry.$stable, 0);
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
    private static final Unit GenreGridContent$lambda$0$0(List $visible, int $focusedIndex, Function1 $moveTo, Function1 $onGenreClick, LazyGridScope $this$LazyVerticalGrid) {
        void var3_3;
        void var2_2;
        void var1_1;
        List list;
        Intrinsics.checkNotNullParameter((Object)$this$LazyVerticalGrid, (String)"$this$LazyVerticalGrid");
        LazyGridScope.items$default((LazyGridScope)$this$LazyVerticalGrid, (int)$visible.size(), arg_0 -> DesktopGenresScreenKt.GenreGridContent$lambda$0$0$0($visible, arg_0), null, null, (Function4)((Function4)ComposableLambdaKt.composableLambdaInstance((int)1832373599, (boolean)true, (arg_0, arg_1, arg_2, arg_3) -> DesktopGenresScreenKt.GenreGridContent$lambda$0$0$1(list, (int)var1_1, (Function1)var2_2, (Function1)var3_3, arg_0, arg_1, arg_2, arg_3))), (int)12, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GenreGridContent$lambda$1(List $visible, int $columns, int $focusedIndex, LazyGridState $gridState, Function1 $moveTo, Function1 $onGenreClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopGenresScreenKt.GenreGridContent($visible, (int)var1_1, (int)var2_2, (LazyGridState)var3_3, (Function1<? super Integer, Unit>)$moveTo, (Function1<? super String, Unit>)$onGenreClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit Header$lambda$1(DesktopGenresState $state, Function1 $onQueryChange, FocusRequester $filterFocus, Function1 $onFilterFocus, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopGenresScreenKt.Header($state, (Function1<? super String, Unit>)var1_1, (FocusRequester)var2_2, (Function1<? super Boolean, Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit FilterField$lambda$3$0$0$0(Function1 $onFocusChange, MutableState $focused$delegate, FocusState it) {
        void var2_2;
        Function1 function1;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        boolean bl = it.isFocused();
        Boolean bl2 = bl;
        var1_1.setValue((Object)bl2);
        function1.invoke((Object)var2_2.isFocused());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit FilterField$lambda$4(String $query, Function1 $onQueryChange, FocusRequester $focus, Function1 $onFocusChange, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopGenresScreenKt.FilterField($query, (Function1<? super String, Unit>)var1_1, (FocusRequester)var2_2, (Function1<? super Boolean, Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PopularRow$lambda$0$0$0$1$0(Function1 $onGenreClick, GenreEntry $entry) {
        void var1_1;
        $onGenreClick.invoke((Object)var1_1.getGenre().getSlug());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PopularRow$lambda$1(List $popular, Function1 $onGenreClick, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        DesktopGenresScreenKt.PopularRow($popular, (Function1<? super String, Unit>)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EmptyFilter$lambda$1(String $query, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        DesktopGenresScreenKt.EmptyFilter($query, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ String access$GenresContent$lambda$2(MutableState $focusedSlug$delegate) {
        return DesktopGenresScreenKt.GenresContent$lambda$2((MutableState<String>)$focusedSlug$delegate);
    }

    public static final /* synthetic */ boolean access$GenresContent$lambda$5(MutableState $filterFocused$delegate) {
        return DesktopGenresScreenKt.GenresContent$lambda$5((MutableState<Boolean>)$filterFocused$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$GenresContent$lambda$9$moveTo(List visible, MutableState focusedSlug$delegate, int index) {
        void var2_2;
        Object object = visible;
        GenreEntry genreEntry = (GenreEntry)CollectionsKt.getOrNull((List)object, (int)var2_2);
        if (genreEntry != null) {
            String string2;
            object = genreEntry;
            void v1 = string2;
            string2 = ((GenreEntry)object).getGenre().getSlug();
            object = v1;
            object = v1;
            object.setValue((Object)string2);
            return;
        }
    }

    static {
        Object[] objectArray = new Color[2];
        Object[] objectArray2 = objectArray;
        objectArray[0] = Color.box-impl((long)ColorKt.Color((long)4279111188L));
        objectArray2[1] = Color.box-impl((long)ColorKt.Color((long)4278716427L));
        PageBackground = Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (float)0.0f, (float)0.0f, (int)0, (int)14, null);
        FILTER_WIDTH = Dp.constructor-impl((float)280.0f);
    }
}

