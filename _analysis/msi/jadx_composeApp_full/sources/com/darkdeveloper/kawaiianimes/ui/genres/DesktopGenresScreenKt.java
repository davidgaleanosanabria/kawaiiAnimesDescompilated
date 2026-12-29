package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.browse.TypeToSearchKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import com.darkdeveloper.kawaiianimes.ui.components.RailFocusKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* JADX INFO: compiled from: DesktopGenresScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000j\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a=\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b¢\u0006\u0002\u0010\u0007\u001aY\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0001b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b¢\u0006\u0002\u0010\u0010\u001am\u0010\u0011\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\u0003b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b¢\u0006\u0002\u0010\u001b\u001aW\u0010\u001c\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00010\u0003H\u0003b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b¢\u0006\u0002\u0010!\u001aW\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u00042\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010$\u001a\u00020\u001e2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00010\u0003H\u0003b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b¢\u0006\u0002\u0010&\u001aA\u0010'\u001a\u00020\u00012\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\u0003b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b¢\u0006\u0002\u0010)\u001a'\u0010*\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u0004H\u0003b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b¢\u0006\u0002\u0010+\"\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010.\u001a\u00020/X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00100\u001a\u00020/X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00101\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00102\u001a\u00020/X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00103\u001a\u00020/X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0004\n\u0002\u00106¨\u00067²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\f\u00108\u001a\u0004\u0018\u00010\u0004X\u008a\u008e\u0002²\u0006\n\u00109\u001a\u00020 X\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020 X\u008a\u008e\u0002"}, d2 = {"DesktopGenresScreen", "", "onGenreClick", "Lkotlin/Function1;", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "GenresContent", "state", "Lcom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresState;", "onQueryChange", "(Lcom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "GenreGridContent", "visible", "", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreEntry;", "columns", "", "focusedIndex", "gridState", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "moveTo", "(Ljava/util/List;IILandroidx/compose/foundation/lazy/grid/LazyGridState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Header", "filterFocus", "Landroidx/compose/ui/focus/FocusRequester;", "onFilterFocus", "", "(Lcom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresState;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "FilterField", "query", "focus", "onFocusChange", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "PopularRow", "popular", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "EmptyFilter", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "PageBackground", "Landroidx/compose/ui/graphics/Brush;", "PAGE_PADDING", "", "GAP", "REVEAL_MARGIN_DP", "TILE_MIN_WIDTH", "TILE_HEIGHT", "FILTER_WIDTH", "Landroidx/compose/ui/unit/Dp;", "F", "KawaiiAnimesKMP:composeApp", "focusedSlug", "filterFocused", "focused"})
@SourceDebugExtension({"SMAP\nDesktopGenresScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopGenresScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresScreenKt\n+ 2 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,316:1\n54#2:317\n48#2,9:318\n1047#3,6:327\n1047#3,6:334\n1047#3,6:340\n1047#3,6:346\n1047#3,6:359\n1047#3,6:368\n1047#3,6:448\n1047#3,6:520\n1047#3,6:526\n1047#3,6:609\n1047#3,6:747\n1047#3,6:753\n1047#3,6:793\n1047#3,6:833\n1047#3,6:847\n1047#3,6:853\n75#4:333\n75#4:454\n75#4:519\n75#4:745\n363#5,7:352\n2199#5:608\n2200#5:650\n154#6:365\n154#6:366\n142#6:367\n142#6:439\n142#6:455\n142#6:456\n142#6:457\n142#6:486\n142#6:573\n142#6:574\n142#6:615\n142#6:616\n142#6:645\n142#6:723\n142#6:724\n142#6:725\n142#6:746\n154#6:759\n142#6:760\n142#6:799\n142#6:800\n154#6:859\n142#6:860\n99#7:374\n95#7,10:375\n106#7:447\n99#7,6:458\n106#7:539\n99#7:575\n95#7,10:576\n99#7,6:617\n106#7:649\n106#7:654\n81#8,6:385\n88#8,6:400\n81#8,6:417\n88#8,6:432\n96#8:442\n96#8:446\n81#8,6:464\n88#8,6:479\n81#8,6:497\n88#8,6:512\n96#8:534\n96#8:538\n81#8,6:551\n88#8,6:566\n81#8,6:586\n88#8,6:601\n81#8,6:623\n88#8,6:638\n96#8:648\n96#8:653\n96#8:657\n81#8,6:668\n88#8,6:683\n81#8,6:701\n88#8,6:716\n96#8:728\n96#8:732\n81#8,6:771\n88#8,6:786\n81#8,6:811\n88#8,6:826\n96#8:841\n96#8:845\n402#9,9:391\n411#9:406\n402#9,9:423\n411#9:438\n412#9,2:440\n412#9,2:444\n402#9,9:470\n411#9:485\n402#9,9:503\n411#9:518\n412#9,2:532\n412#9,2:536\n402#9,9:557\n411#9:572\n402#9,9:592\n411#9:607\n402#9,9:629\n411#9:644\n412#9,2:646\n412#9,2:651\n412#9,2:655\n402#9,9:674\n411#9:689\n402#9,9:707\n411#9:722\n412#9,2:726\n412#9,2:730\n402#9,9:777\n411#9:792\n402#9,9:817\n411#9:832\n412#9,2:839\n412#9,2:843\n87#10:407\n84#10,9:408\n94#10:443\n87#10:540\n83#10,10:541\n94#10:658\n87#10:690\n83#10,10:691\n94#10:729\n87#10:761\n84#10,9:762\n94#10:846\n70#11:487\n67#11,9:488\n77#11:535\n70#11:659\n68#11,8:660\n77#11:733\n70#11:801\n67#11,9:802\n77#11:842\n85#12:734\n85#12:736\n117#12,2:737\n85#12:739\n117#12,2:740\n85#12:742\n117#12,2:743\n1#13:735\n*S KotlinDebug\n*F\n+ 1 DesktopGenresScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresScreenKt\n*L\n78#1:317\n78#1:318,9\n80#1:327,6\n92#1:334,6\n93#1:340,6\n94#1:346,6\n98#1:359,6\n184#1:368,6\n216#1:448,6\n242#1:520,6\n246#1:526,6\n277#1:609,6\n108#1:747,6\n114#1:753,6\n151#1:793,6\n161#1:833,6\n190#1:847,6\n191#1:853,6\n90#1:333\n217#1:454\n237#1:519\n107#1:745\n96#1:352,7\n272#1:608\n272#1:650\n180#1:365\n181#1:366\n182#1:367\n203#1:439\n223#1:455\n224#1:456\n226#1:457\n228#1:486\n270#1:573\n271#1:574\n278#1:615\n280#1:616\n284#1:645\n300#1:723\n301#1:724\n303#1:725\n107#1:746\n149#1:759\n149#1:760\n152#1:799\n155#1:800\n192#1:859\n315#1:860\n200#1:374\n200#1:375,10\n200#1:447\n218#1:458,6\n218#1:539\n271#1:575\n271#1:576,10\n273#1:617,6\n273#1:649\n271#1:654\n200#1:385,6\n200#1:400,6\n201#1:417,6\n201#1:432,6\n201#1:442\n200#1:446\n218#1:464,6\n218#1:479,6\n229#1:497,6\n229#1:512,6\n229#1:534\n218#1:538\n268#1:551,6\n268#1:566,6\n271#1:586,6\n271#1:601,6\n273#1:623,6\n273#1:638,6\n273#1:648\n271#1:653\n268#1:657\n298#1:668,6\n298#1:683,6\n299#1:701,6\n299#1:716,6\n299#1:728\n298#1:732\n110#1:771,6\n110#1:786,6\n157#1:811,6\n157#1:826,6\n157#1:841\n110#1:845\n200#1:391,9\n200#1:406\n201#1:423,9\n201#1:438\n201#1:440,2\n200#1:444,2\n218#1:470,9\n218#1:485\n229#1:503,9\n229#1:518\n229#1:532,2\n218#1:536,2\n268#1:557,9\n268#1:572\n271#1:592,9\n271#1:607\n273#1:629,9\n273#1:644\n273#1:646,2\n271#1:651,2\n268#1:655,2\n298#1:674,9\n298#1:689\n299#1:707,9\n299#1:722\n299#1:726,2\n298#1:730,2\n110#1:777,9\n110#1:792\n157#1:817,9\n157#1:832\n157#1:839,2\n110#1:843,2\n201#1:407\n201#1:408,9\n201#1:443\n268#1:540\n268#1:541,10\n268#1:658\n299#1:690\n299#1:691,10\n299#1:729\n110#1:761\n110#1:762,9\n110#1:846\n229#1:487\n229#1:488,9\n229#1:535\n298#1:659\n298#1:660,8\n298#1:733\n157#1:801\n157#1:802,9\n157#1:842\n79#1:734\n93#1:736\n93#1:737,2\n94#1:739\n94#1:740,2\n216#1:742\n216#1:743,2\n*E\n"})
public final class DesktopGenresScreenKt {
    private static final float PAGE_PADDING = 36.0f;
    private static final float GAP = 16.0f;
    private static final int REVEAL_MARGIN_DP = 22;
    private static final float TILE_MIN_WIDTH = 220.0f;
    private static final float TILE_HEIGHT = 124.0f;
    private static final Brush PageBackground = Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279111188L)), Color.box-impl(ColorKt.Color(4278716427L))}), 0.0f, 0.0f, 0, 14, (Object) null);
    private static final float FILTER_WIDTH = Dp.constructor-impl(280.0f);

    private static final Unit DesktopGenresScreen$lambda$2(Function1 $onGenreClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        DesktopGenresScreen($onGenreClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit GenresContent$lambda$10(DesktopGenresState $state, Function1 $onQueryChange, Function1 $onGenreClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        GenresContent($state, $onQueryChange, $onGenreClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit GenreGridContent$lambda$1(List $visible, int $columns, int $focusedIndex, LazyGridState $gridState, Function1 $moveTo, Function1 $onGenreClick, int $$changed, Composer $composer, int $force) {
        GenreGridContent($visible, $columns, $focusedIndex, $gridState, $moveTo, $onGenreClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit Header$lambda$1(DesktopGenresState $state, Function1 $onQueryChange, FocusRequester $filterFocus, Function1 $onFilterFocus, int $$changed, Composer $composer, int $force) {
        Header($state, $onQueryChange, $filterFocus, $onFilterFocus, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit FilterField$lambda$4(String $query, Function1 $onQueryChange, FocusRequester $focus, Function1 $onFocusChange, int $$changed, Composer $composer, int $force) {
        FilterField($query, $onQueryChange, $focus, $onFocusChange, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PopularRow$lambda$1(List $popular, Function1 $onGenreClick, int $$changed, Composer $composer, int $force) {
        PopularRow($popular, $onGenreClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit EmptyFilter$lambda$1(String $query, int $$changed, Composer $composer, int $force) {
        EmptyFilter($query, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final DesktopGenresState DesktopGenresScreen$lambda$0(State<DesktopGenresState> state) {
        return (DesktopGenresState) state.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:50:0x013f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0156  */
    /* JADX WARN: Code duplicated, block: B:54:0x0176  */
    /* JADX WARN: Code duplicated, block: B:55:0x0193  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:59:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:63:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x021b A[LOOP:0: B:61:0x01eb->B:66:0x021b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x0243  */
    /* JADX WARN: Code duplicated, block: B:71:0x0265  */
    /* JADX WARN: Code duplicated, block: B:75:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:78:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:81:0x02e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x0216 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0221 A[SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 354683677, startOffset = 3698, endOffset = 7700)
    @Composable
    private static void GenresContent(DesktopGenresState state, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        Object it$iv2;
        Object obj2;
        MutableState focusedSlug$delegate;
        Object it$iv3;
        Object obj3;
        int index$iv;
        Iterator<GenreEntry> it;
        int i4;
        String strGenresContent$lambda$2;
        Object it$iv4;
        Object obj4;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(function1, "onQueryChange");
        Intrinsics.checkNotNullParameter(function2, "onGenreClick");
        Composer $composer2 = $composer.startRestartGroup(354683677);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(state) : $composer2.changedInstance(state) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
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
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(354683677, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenresContent (DesktopGenresScreen.kt:88)");
                }
                CompositionLocal this_$iv = RailFocusKt.getLocalFocusNavigationRail();
                Function0 leaveToRail = (Function0) $composer2.consume(this_$iv);
                LazyGridState gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new FocusRequester();
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                FocusRequester filterFocus = (FocusRequester) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    GenresFocusMemory genresFocusMemory = GenresFocusMemory.INSTANCE;
                    Object value$iv2 = SnapshotStateKt.mutableStateOf$default(GenresFocusMemory.getSlug(), (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                focusedSlug$delegate = (MutableState) obj2;
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv3;
                }
                MutableState filterFocused$delegate = (MutableState) obj3;
                List<GenreEntry> visible = state.getVisible();
                index$iv = 0;
                it = visible.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().getGenre().getSlug(), GenresContent$lambda$2(focusedSlug$delegate))) {
                            i4 = index$iv;
                            break;
                        }
                        index$iv++;
                    } else {
                        i4 = -1;
                        break;
                    }
                }
                int focusedIndex = RangesKt.coerceAtLeast(i4, 0);
                strGenresContent$lambda$2 = GenresContent$lambda$2(focusedSlug$delegate);
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = (Function2) new DesktopGenresScreenKt$GenresContent$1$1(focusedSlug$delegate, null);
                    strGenresContent$lambda$2 = strGenresContent$lambda$2;
                    $composer2.updateRememberedValue(value$iv4);
                    obj4 = value$iv4;
                } else {
                    obj4 = it$iv4;
                }
                EffectsKt.LaunchedEffect(strGenresContent$lambda$2, (Function2) obj4, $composer2, 0);
                BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.background$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), PageBackground, (Shape) null, 0.0f, 6, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-1549681165, true, (v10, v11, v12) -> {
                    return GenresContent$lambda$9(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, v10, v11, v12);
                }, $composer2, 54), $composer2, 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return GenresContent$lambda$10(r1, r2, r3, r4, r5, r6, v6, v7);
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
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(354683677, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenresContent (DesktopGenresScreen.kt:88)");
            }
            CompositionLocal this_$iv2 = RailFocusKt.getLocalFocusNavigationRail();
            Function0 leaveToRail2 = (Function0) $composer2.consume(this_$iv2);
            LazyGridState gridState2 = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv5 = new FocusRequester();
                $composer2.updateRememberedValue(value$iv5);
                obj = value$iv5;
            } else {
                obj = it$iv;
            }
            FocusRequester filterFocus2 = (FocusRequester) obj;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                GenresFocusMemory genresFocusMemory2 = GenresFocusMemory.INSTANCE;
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default(GenresFocusMemory.getSlug(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv6);
                obj2 = value$iv6;
            } else {
                obj2 = it$iv2;
            }
            focusedSlug$delegate = (MutableState) obj2;
            it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv7);
                obj3 = value$iv7;
            } else {
                obj3 = it$iv3;
            }
            MutableState filterFocused$delegate2 = (MutableState) obj3;
            List<GenreEntry> visible2 = state.getVisible();
            index$iv = 0;
            it = visible2.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getGenre().getSlug(), GenresContent$lambda$2(focusedSlug$delegate))) {
                        i4 = index$iv;
                        break;
                    }
                    index$iv++;
                } else {
                    i4 = -1;
                    break;
                }
            }
            int focusedIndex2 = RangesKt.coerceAtLeast(i4, 0);
            strGenresContent$lambda$2 = GenresContent$lambda$2(focusedSlug$delegate);
            it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv8 = (Function2) new DesktopGenresScreenKt$GenresContent$1$1(focusedSlug$delegate, null);
                strGenresContent$lambda$2 = strGenresContent$lambda$2;
                $composer2.updateRememberedValue(value$iv8);
                obj4 = value$iv8;
            } else {
                obj4 = it$iv4;
            }
            EffectsKt.LaunchedEffect(strGenresContent$lambda$2, (Function2) obj4, $composer2, 0);
            BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.background$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), PageBackground, (Shape) null, 0.0f, 6, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-1549681165, true, (v10, v11, v12) -> {
                return GenresContent$lambda$9(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, v10, v11, v12);
            }, $composer2, 54), $composer2, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return GenresContent$lambda$10(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String GenresContent$lambda$2(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean GenresContent$lambda$5(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void GenresContent$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x039c  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1549681165, startOffset = 4432, endOffset = 7698)
    @Composable
    private static final Unit GenresContent$lambda$9(final int $focusedIndex, final List $visible, LazyGridState $gridState, final Function0 $leaveToRail, final Function1 $onGenreClick, final DesktopGenresState $state, final Function1 $onQueryChange, final MutableState $filterFocused$delegate, final FocusRequester $filterFocus, final MutableState $focusedSlug$delegate, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1549681165, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenresContent.<anonymous> (DesktopGenresScreen.kt:100)");
            }
            GenreGrid genreGrid = GenreGrid.INSTANCE;
            final int columns = GenreGrid.columnsFor($this$BoxWithConstraints.getMaxWidth-D9Ej5fM() - 72.0f, 220.0f, 16.0f, 6);
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
            int revealMargin = ((Density) $composer.consume(this_$iv)).roundToPx-0680j_4(Dp.constructor-impl(22.0f));
            Integer numValueOf = Integer.valueOf($focusedIndex);
            Integer numValueOf2 = Integer.valueOf(columns);
            Integer numValueOf3 = Integer.valueOf($visible.size());
            boolean invalid$iv = $composer.changed($gridState) | $composer.changed($focusedIndex) | $composer.changed(columns) | $composer.changed(revealMargin);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new DesktopGenresScreenKt$GenresContent$2$1$1($gridState, $focusedIndex, columns, revealMargin, null);
                numValueOf = numValueOf;
                numValueOf2 = numValueOf2;
                numValueOf3 = numValueOf3;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            EffectsKt.LaunchedEffect(numValueOf, numValueOf2, numValueOf3, (Function2) obj, $composer, 0);
            Modifier modifierKeyboardFocusGuard = KeyboardFocusGuardKt.keyboardFocusGuard(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), null, !GenresContent$lambda$5($filterFocused$delegate), $composer, 6, 1);
            boolean invalid$iv2 = $composer.changed($focusedIndex) | $composer.changed(columns) | $composer.changed($leaveToRail) | $composer.changedInstance($visible) | $composer.changed($onGenreClick) | $composer.changedInstance($state) | $composer.changed($onQueryChange);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.genres.DesktopGenresScreenKt$GenresContent$2$2$1
                    /* JADX WARN: Not initialized variable reg: 3, insn: MOVE (r2 I:??) = (r3 I:??), block:B:18:0x0062 */
                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    private Boolean m1221invokeZmokQxo(Object event) {
                        GridMove gridMove;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY()) && !DesktopGenresScreenKt.GenresContent$lambda$5($filterFocused$delegate)) {
                            if (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getTab-EK5gGoQ()) || (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getDirectionUp-EK5gGoQ()) && $focusedIndex < columns)) {
                                FocusRequester.requestFocus-3ESFkO8$default($filterFocus, 0, 1, (Object) null);
                                return Boolean.TRUE;
                            }
                            long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                            if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
                                gridMove = GridMove.Right;
                            } else if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                                gridMove = GridMove.Down;
                            } else if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
                                gridMove = GridMove.Up;
                            } else if (Key.equals-impl0(j, Key.Companion.getMoveHome-EK5gGoQ())) {
                                gridMove = GridMove.Home;
                            } else {
                                if (!Key.equals-impl0(j, Key.Companion.getMoveEnd-EK5gGoQ())) {
                                    if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
                                        GenreGrid genreGrid2 = GenreGrid.INSTANCE;
                                        if (GenreGrid.isFirstColumn($focusedIndex, columns)) {
                                            $leaveToRail.invoke();
                                        } else {
                                            List<GenreEntry> list = $visible;
                                            MutableState<String> mutableState = $focusedSlug$delegate;
                                            GenreGrid genreGrid3 = GenreGrid.INSTANCE;
                                            DesktopGenresScreenKt.access$GenresContent$lambda$9$moveTo(list, mutableState, GenreGrid.next($focusedIndex, GridMove.Left, columns, $visible.size()));
                                        }
                                        return Boolean.TRUE;
                                    }
                                    if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                                        GenreEntry genreEntry = (GenreEntry) CollectionsKt.getOrNull($visible, $focusedIndex);
                                        if (genreEntry != null) {
                                            $onGenreClick.invoke(genreEntry.getGenre().getSlug());
                                        }
                                        return Boolean.TRUE;
                                    }
                                    if (Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                                        if ($state.getQuery().length() > 0) {
                                            $onQueryChange.invoke("");
                                        }
                                        return Boolean.valueOf($state.getQuery().length() > 0);
                                    }
                                    Character chM943typedCharacterZmokQxo = TypeToSearchKt.m943typedCharacterZmokQxo(event);
                                    if (chM943typedCharacterZmokQxo == null) {
                                        return Boolean.FALSE;
                                    }
                                    char typed = chM943typedCharacterZmokQxo.charValue();
                                    $onQueryChange.invoke($state.getQuery() + typed);
                                    FocusRequester.requestFocus-3ESFkO8$default($filterFocus, 0, 1, (Object) null);
                                    return Boolean.TRUE;
                                }
                                gridMove = GridMove.End;
                            }
                            GridMove move = gridMove;
                            List<GenreEntry> list2 = $visible;
                            MutableState<String> mutableState2 = $focusedSlug$delegate;
                            GenreGrid genreGrid4 = GenreGrid.INSTANCE;
                            DesktopGenresScreenKt.access$GenresContent$lambda$9$moveTo(list2, mutableState2, GenreGrid.next($focusedIndex, move, columns, $visible.size()));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    }

                    /* JADX WARN: Not initialized variable reg: 3, insn: MOVE (r2 I:??) = (r3 I:??), block:B:18:0x006c */
                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        GridMove gridMove;
                        Object obj5 = ((KeyEvent) p1).unbox-impl();
                        Intrinsics.checkNotNullParameter(obj5, "event");
                        if (KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj5), KeyEventType.Companion.getKeyDown-CS__XNY()) && !DesktopGenresScreenKt.GenresContent$lambda$5($filterFocused$delegate)) {
                            if (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(obj5), Key.Companion.getTab-EK5gGoQ()) || (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(obj5), Key.Companion.getDirectionUp-EK5gGoQ()) && $focusedIndex < columns)) {
                                FocusRequester.requestFocus-3ESFkO8$default($filterFocus, 0, 1, (Object) null);
                                return Boolean.TRUE;
                            }
                            long j = KeyEvent_desktopKt.getKey-ZmokQxo(obj5);
                            if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
                                gridMove = GridMove.Right;
                            } else if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                                gridMove = GridMove.Down;
                            } else if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
                                gridMove = GridMove.Up;
                            } else if (Key.equals-impl0(j, Key.Companion.getMoveHome-EK5gGoQ())) {
                                gridMove = GridMove.Home;
                            } else {
                                if (!Key.equals-impl0(j, Key.Companion.getMoveEnd-EK5gGoQ())) {
                                    if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
                                        GenreGrid genreGrid2 = GenreGrid.INSTANCE;
                                        if (GenreGrid.isFirstColumn($focusedIndex, columns)) {
                                            $leaveToRail.invoke();
                                        } else {
                                            List<GenreEntry> list = $visible;
                                            MutableState<String> mutableState = $focusedSlug$delegate;
                                            GenreGrid genreGrid3 = GenreGrid.INSTANCE;
                                            DesktopGenresScreenKt.access$GenresContent$lambda$9$moveTo(list, mutableState, GenreGrid.next($focusedIndex, GridMove.Left, columns, $visible.size()));
                                        }
                                        return Boolean.TRUE;
                                    }
                                    if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                                        GenreEntry genreEntry = (GenreEntry) CollectionsKt.getOrNull($visible, $focusedIndex);
                                        if (genreEntry != null) {
                                            $onGenreClick.invoke(genreEntry.getGenre().getSlug());
                                        }
                                        return Boolean.TRUE;
                                    }
                                    if (Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                                        if ($state.getQuery().length() > 0) {
                                            $onQueryChange.invoke("");
                                        }
                                        return Boolean.valueOf($state.getQuery().length() > 0);
                                    }
                                    Character chM943typedCharacterZmokQxo = TypeToSearchKt.m943typedCharacterZmokQxo(obj5);
                                    if (chM943typedCharacterZmokQxo == null) {
                                        return Boolean.FALSE;
                                    }
                                    $onQueryChange.invoke($state.getQuery() + chM943typedCharacterZmokQxo.charValue());
                                    FocusRequester.requestFocus-3ESFkO8$default($filterFocus, 0, 1, (Object) null);
                                    return Boolean.TRUE;
                                }
                                gridMove = GridMove.End;
                            }
                            GridMove gridMove2 = gridMove;
                            List<GenreEntry> list2 = $visible;
                            MutableState<String> mutableState2 = $focusedSlug$delegate;
                            GenreGrid genreGrid4 = GenreGrid.INSTANCE;
                            DesktopGenresScreenKt.access$GenresContent$lambda$9$moveTo(list2, mutableState2, GenreGrid.next($focusedIndex, gridMove2, columns, $visible.size()));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    }
                };
                modifierKeyboardFocusGuard = modifierKeyboardFocusGuard;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(KeyInputModifierKt.onKeyEvent(modifierKeyboardFocusGuard, (Function1) obj2), Dp.constructor-impl(PAGE_PADDING), Dp.constructor-impl(28.0f));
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
            ColumnScope $this$GenresContent_u24lambda_u249_u244 = ColumnScopeInstance.INSTANCE;
            DesktopGenresState desktopGenresState = $state;
            Function1 function1 = $onQueryChange;
            FocusRequester focusRequester = $filterFocus;
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv3 = (v1) -> {
                    return GenresContent$lambda$9$4$0$0(r0, v1);
                };
                desktopGenresState = desktopGenresState;
                function1 = function1;
                focusRequester = focusRequester;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = objRememberedValue;
            }
            int i = DesktopGenresState.$stable;
            Header(desktopGenresState, function1, focusRequester, (Function1) obj3, $composer, 3456);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), $composer, 6);
            if ($state.getQuery().length() == 0) {
                if (!$state.getPopular().isEmpty()) {
                    $composer.startReplaceGroup(-1077421085);
                    PopularRow($state.getPopular(), $onGenreClick, $composer, 0);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), $composer, 6);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1077307687);
                    $composer.endReplaceGroup();
                }
            } else {
                $composer.startReplaceGroup(-1077307687);
                $composer.endReplaceGroup();
            }
            Modifier modifier$iv2 = ColumnScope.weight$default($this$GenresContent_u24lambda_u249_u244, Modifier.Companion, 1.0f, false, 2, (Object) null);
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
            if ($visible.isEmpty()) {
                $composer.startReplaceGroup(-1645568557);
                EmptyFilter($state.getQuery(), $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1645497288);
                List list = $visible;
                int i2 = columns;
                int i3 = $focusedIndex;
                LazyGridState lazyGridState = $gridState;
                boolean invalid$iv3 = $composer.changedInstance($visible);
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = (KFunction) new DesktopGenresScreenKt$GenresContent$2$3$2$1$1($visible, $focusedSlug$delegate);
                    list = list;
                    i2 = i2;
                    i3 = i3;
                    lazyGridState = lazyGridState;
                    $composer.updateRememberedValue(value$iv4);
                    obj4 = value$iv4;
                } else {
                    obj4 = it$iv3;
                }
                GenreGridContent(list, i2, i3, lazyGridState, (KFunction) obj4, $onGenreClick, $composer, 0);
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

    private static final void GenresContent$lambda$9$moveTo(List<GenreEntry> list, MutableState<String> mutableState, int index) {
        GenreEntry it = (GenreEntry) CollectionsKt.getOrNull(list, index);
        if (it != null) {
            mutableState.setValue(it.getGenre().getSlug());
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1512710695, startOffset = 7722, endOffset = 8702)
    @Composable
    private static final void GenreGridContent(List<GenreEntry> list, int columns, int focusedIndex, LazyGridState gridState, Function1<? super Integer, Unit> function1, Function1<? super String, Unit> function2, Composer $composer, int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-1512710695);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(columns) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(focusedIndex) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(gridState) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 131072 : 65536;
        }
        if ($composer2.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1512710695, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenreGridContent (DesktopGenresScreen.kt:175)");
            }
            GridCells fixed = new GridCells.Fixed(columns);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(GAP));
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(GAP));
            PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4(Dp.constructor-impl(6.0f), Dp.constructor-impl(10.0f), Dp.constructor-impl(6.0f), Dp.constructor-impl(84.0f));
            GridCells gridCells = fixed;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            LazyGridState lazyGridState = gridState;
            PaddingValues paddingValues2 = paddingValues;
            boolean z = false;
            Arrangement.Vertical vertical2 = vertical;
            Arrangement.Horizontal horizontal2 = horizontal;
            FlingBehavior flingBehavior = null;
            boolean z2 = false;
            OverscrollEffect overscrollEffect = null;
            LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
            boolean invalid$iv = (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(list))) | (($dirty & 896) == 256) | (($dirty & 57344) == 16384) | (($dirty & 458752) == 131072);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v4) -> {
                    return GenreGridContent$lambda$0$0(r0, r1, r2, r3, v4);
                };
                gridCells = gridCells;
                modifierFillMaxSize$default = modifierFillMaxSize$default;
                lazyGridState = lazyGridState;
                paddingValues2 = paddingValues2;
                z = false;
                vertical2 = vertical2;
                horizontal2 = horizontal2;
                flingBehavior = null;
                z2 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            LazyGridDslKt.LazyVerticalGrid(gridCells, modifierFillMaxSize$default, lazyGridState, paddingValues2, z, vertical2, horizontal2, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 1769520 | (896 & ($dirty >> 3)), 0, 1936);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return GenreGridContent$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final Object GenreGridContent$lambda$0$0$0(List $visible, int it) {
        return ((GenreEntry) $visible.get(it)).getGenre().getSlug();
    }

    private static final Unit GenreGridContent$lambda$0$0(List $visible, int $focusedIndex, Function1 $moveTo, Function1 $onGenreClick, LazyGridScope $this$LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter($this$LazyVerticalGrid, "$this$LazyVerticalGrid");
        LazyGridScope.items$default($this$LazyVerticalGrid, $visible.size(), (v1) -> {
            return GenreGridContent$lambda$0$0$0(r2, v1);
        }, (Function2) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(1832373599, true, (v4, v5, v6, v7) -> {
            return GenreGridContent$lambda$0$0$1(r7, r8, r9, r10, v4, v5, v6, v7);
        }), 12, (Object) null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1832373599, startOffset = 8336, endOffset = 8694)
    @Composable
    private static final Unit GenreGridContent$lambda$0$0$1(List $visible, int $focusedIndex, Function1 $moveTo, Function1 $onGenreClick, LazyGridItemScope $this$items, int index, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter($this$items, "$this$items");
        int $dirty = $changed;
        if (($changed & 48) == 0) {
            $dirty |= $composer.changed(index) ? 32 : 16;
        }
        if (!$composer.shouldExecute(($dirty & 145) != 144, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1832373599, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenreGridContent.<anonymous>.<anonymous>.<anonymous> (DesktopGenresScreen.kt:185)");
            }
            GenreEntry entry = (GenreEntry) $visible.get(index);
            boolean z = index == $focusedIndex;
            boolean invalid$iv = $composer.changed($moveTo) | (($dirty & 112) == 32);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return GenreGridContent$lambda$0$0$1$0$0(r0, r1);
                };
                entry = entry;
                z = z;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Function0 function0 = (Function0) obj;
            boolean invalid$iv2 = $composer.changed($onGenreClick) | $composer.changedInstance(entry);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                GenreEntry genreEntry = entry;
                Object value$iv2 = () -> {
                    return GenreGridContent$lambda$0$0$1$1$0(r0, r1);
                };
                entry = genreEntry;
                z = z;
                function0 = function0;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            GenreTileKt.GenreTile(entry, z, function0, (Function0) obj2, SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(TILE_HEIGHT)), $composer, 24576 | GenreEntry.$stable, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit GenreGridContent$lambda$0$0$1$0$0(Function1 $moveTo, int $index) {
        $moveTo.invoke(Integer.valueOf($index));
        return Unit.INSTANCE;
    }

    private static final Unit GenreGridContent$lambda$0$0$1$1$0(Function1 $onGenreClick, GenreEntry $entry) {
        $onGenreClick.invoke($entry.getGenre().getSlug());
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1416822244, startOffset = 8724, endOffset = 9459)
    @Composable
    private static final void Header(DesktopGenresState state, Function1<? super String, Unit> function1, FocusRequester filterFocus, Function1<? super Boolean, Unit> function2, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1416822244);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(state) : $composer2.changedInstance(state) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(filterFocus) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1416822244, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.Header (DesktopGenresScreen.kt:198)");
            }
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv = Modifier.Companion;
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
            Modifier modifier$iv2 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Géneros", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(34), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk(state.getQuery().length() == 0 ? state.getAll().size() + " géneros para explorar" : state.getVisible().size() + " resultados", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
            $composer2.endNode();
            FilterField(state.getQuery(), function1, filterFocus, function2, $composer2, (112 & $dirty) | (896 & $dirty) | (7168 & $dirty));
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return Header$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 709269617, startOffset = 9481, endOffset = 11858)
    @Composable
    private static final void FilterField(String query, final Function1<? super String, Unit> function1, FocusRequester focus, Function1<? super Boolean, Unit> function2, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Composer $composer2 = $composer.startRestartGroup(709269617);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(query) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(focus) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        if ($composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(709269617, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.FilterField (DesktopGenresScreen.kt:214)");
            }
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            MutableState focused$delegate = (MutableState) obj;
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalFocusManager();
            final FocusManager focusManager = (FocusManager) $composer2.consume(this_$iv);
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.width-3ABfNKs(Modifier.Companion, FILTER_WIDTH), RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), FilterField$lambda$1(focused$delegate) ? 0.14f : 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), FilterField$lambda$1(focused$delegate) ? Dp.constructor-impl(2.0f) : Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), FilterField$lambda$1(focused$delegate) ? 0.8f : 0.14f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.constructor-impl(GAP), Dp.constructor-impl(11.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
            RowScope $this$FilterField_u24lambda_u243 = RowScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 3504, 0);
            Modifier modifier$iv2 = RowScope.weight$default($this$FilterField_u24lambda_u243, Modifier.Companion, 1.0f, false, 2, (Object) null);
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
            if (query.length() == 0) {
                $composer2.startReplaceGroup(472304208);
                TextKt.Text-Nvy7gAk("Escribe para filtrar", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(472418567);
                $composer2.endReplaceGroup();
            }
            CompositionLocal this_$iv2 = TextKt.getLocalTextStyle();
            TextStyle textStyleMerge = ((TextStyle) $composer2.consume(this_$iv2)).merge(new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null));
            Brush solidColor = new SolidColor(Color.Companion.getWhite-0d7_KjU(), (DefaultConstructorMarker) null);
            Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), focus);
            boolean invalid$iv = ($dirty & 7168) == 2048;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v2) -> {
                    return FilterField$lambda$3$0$0$0(r0, r1, v2);
                };
                modifierFocusRequester = modifierFocusRequester;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) obj2);
            boolean invalid$iv2 = (($dirty & 112) == 32) | $composer2.changedInstance(focusManager);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.genres.DesktopGenresScreenKt$FilterField$1$1$2$1
                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    private Boolean m1220invokeZmokQxo(Object event) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                        if (Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                            function1.invoke("");
                            FocusManager.clearFocus$default(focusManager, false, 1, (Object) null);
                            z = true;
                        } else if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                            FocusManager.clearFocus$default(focusManager, false, 1, (Object) null);
                            z = true;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }

                    /* JADX WARN: Code duplicated, block: B:14:0x0085  */
                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        boolean z;
                        Object obj4 = ((KeyEvent) p1).unbox-impl();
                        Intrinsics.checkNotNullParameter(obj4, "event");
                        if (KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj4), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            long j = KeyEvent_desktopKt.getKey-ZmokQxo(obj4);
                            if (Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                                function1.invoke("");
                                FocusManager.clearFocus$default(focusManager, false, 1, (Object) null);
                                z = true;
                            } else if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                                FocusManager.clearFocus$default(focusManager, false, 1, (Object) null);
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                };
                modifierOnFocusChanged = modifierOnFocusChanged;
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            BasicTextFieldKt.BasicTextField(query, function1, KeyInputModifierKt.onPreviewKeyEvent(modifierOnFocusChanged, (Function1) obj3), false, false, textStyleMerge, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, solidColor, (Function3) null, $composer2, 100663296 | (14 & $dirty) | (112 & $dirty), 24576, 48856);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return FilterField$lambda$4(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final boolean FilterField$lambda$1(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void FilterField$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1976312042, startOffset = 11880, endOffset = 13397)
    @Composable
    private static final void PopularRow(List<GenreEntry> list, Function1<? super String, Unit> function1, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Composer $composer2 = $composer.startRestartGroup(1976312042);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if ($composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1976312042, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.PopularRow (DesktopGenresScreen.kt:266)");
            }
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("POPULARES", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1.6d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102261126, 0, 261802);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Modifier modifier$iv2 = Modifier.Companion;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 6);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(1087376510);
            for (GenreEntry entry : list) {
                Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    modifier = modifier;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) obj;
                Indication indication = null;
                boolean z = false;
                String str = null;
                Role role = null;
                boolean invalid$iv = (($dirty & 112) == 32) | $composer2.changedInstance(entry);
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Modifier modifier2 = modifier;
                    Object it$iv3 = () -> {
                        return PopularRow$lambda$0$0$0$1$0(r0, r1);
                    };
                    modifier = modifier2;
                    mutableInteractionSource = mutableInteractionSource;
                    indication = null;
                    z = false;
                    str = null;
                    role = null;
                    $composer2.updateRememberedValue(it$iv3);
                    obj2 = it$iv3;
                } else {
                    obj2 = it$iv2;
                }
                Modifier modifier$iv3 = PaddingKt.padding-qDBjuR0(ClickableKt.clickable-O2vRcR0$default(modifier, mutableInteractionSource, indication, z, str, role, (Function0) obj2, 28, (Object) null), Dp.constructor-impl(8.0f), Dp.constructor-impl(7.0f), Dp.constructor-impl(14.0f), Dp.constructor-impl(7.0f));
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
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
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                BoxKt.Box(BackgroundKt.background$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), RoundedCornerShapeKt.getCircleShape()), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(entry.getGenre().m573getColorStart0d7_KjU()), Color.box-impl(entry.getGenre().m574getColorEnd0d7_KjU())}), 0L, 0L, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
                TextKt.Text-Nvy7gAk(entry.getGenre().getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
                TextKt.Text-Nvy7gAk(String.valueOf(entry.getCount()), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
                $composer2.endNode();
            }
            $composer2.endReplaceGroup();
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return PopularRow$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }

    private static final Unit PopularRow$lambda$0$0$0$1$0(Function1 $onGenreClick, GenreEntry $entry) {
        $onGenreClick.invoke($entry.getGenre().getSlug());
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 509532808, startOffset = 13419, endOffset = 13988)
    @Composable
    private static final void EmptyFilter(String query, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(509532808);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(query) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(509532808, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.EmptyFilter (DesktopGenresScreen.kt:296)");
            }
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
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
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Modifier modifier$iv2 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv, $composer2, 48);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            StateMascotKt.m928StateMascot6a0pyJM(StateMascotPose.Search, null, Dp.constructor-impl(132.0f), $composer2, 390, 2);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk("Sin resultados", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk("Ningún género coincide con \"" + query + "\"", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return EmptyFilter$lambda$1(r1, r2, v2, v3);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0088  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:39:0x0125  */
    /* JADX WARN: Code duplicated, block: B:44:0x0178  */
    /* JADX WARN: Code duplicated, block: B:47:0x0188  */
    /* JADX WARN: Code duplicated, block: B:50:0x0199 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1553769842, startOffset = 3381, endOffset = 3675)
    @Composable
    public static final void DesktopGenresScreen(Function1<? super String, Unit> function1, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        ViewModelStoreOwner viewModelStoreOwner$iv;
        DesktopGenresViewModel viewModel;
        DesktopGenresState desktopGenresState;
        boolean invalid$iv;
        Object obj;
        Intrinsics.checkNotNullParameter(function1, "onGenreClick");
        Composer $composer2 = $composer.startRestartGroup(-1553769842);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 32 : 16;
            }
            if (($dirty & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1553769842, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.DesktopGenresScreen (DesktopGenresScreen.kt:76)");
                }
                viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                if (viewModelStoreOwner$iv == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                }
                CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                Scope scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                viewModel = (DesktopGenresViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(DesktopGenresViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, scope$iv, (Function0) null);
                desktopGenresState = (DesktopGenresState) FlowExtKt.collectAsStateWithLifecycle(viewModel.getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7).getValue();
                invalid$iv = $composer2.changedInstance(viewModel);
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (KFunction) new DesktopGenresScreenKt$DesktopGenresScreen$1$1(viewModel);
                    desktopGenresState = desktopGenresState;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                GenresContent(desktopGenresState, (KFunction) obj, function1, modifier, $composer2, DesktopGenresState.$stable | (896 & ($dirty << 6)) | (7168 & ($dirty << 6)), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return DesktopGenresScreen$lambda$2(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if (($dirty & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1553769842, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.DesktopGenresScreen (DesktopGenresScreen.kt:76)");
            }
            viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
            if (viewModelStoreOwner$iv == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            CreationExtras extras$iv2 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
            Scope scope$iv2 = KoinApplicationKt.currentKoinScope($composer2, 0);
            viewModel = (DesktopGenresViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(DesktopGenresViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv2, (Qualifier) null, scope$iv2, (Function0) null);
            desktopGenresState = (DesktopGenresState) FlowExtKt.collectAsStateWithLifecycle(viewModel.getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7).getValue();
            invalid$iv = $composer2.changedInstance(viewModel);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv2 = (KFunction) new DesktopGenresScreenKt$DesktopGenresScreen$1$1(viewModel);
                desktopGenresState = desktopGenresState;
                $composer2.updateRememberedValue(value$iv2);
                obj = value$iv2;
            } else {
                Object value$iv3 = (KFunction) new DesktopGenresScreenKt$DesktopGenresScreen$1$1(viewModel);
                desktopGenresState = desktopGenresState;
                $composer2.updateRememberedValue(value$iv3);
                obj = value$iv3;
            }
            GenresContent(desktopGenresState, (KFunction) obj, function1, modifier, $composer2, DesktopGenresState.$stable | (896 & ($dirty << 6)) | (7168 & ($dirty << 6)), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return DesktopGenresScreen$lambda$2(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final Unit GenresContent$lambda$9$4$0$0(MutableState $filterFocused$delegate, boolean it) {
        $filterFocused$delegate.setValue(Boolean.valueOf(it));
        return Unit.INSTANCE;
    }

    private static final Unit FilterField$lambda$3$0$0$0(Function1 $onFocusChange, MutableState $focused$delegate, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $focused$delegate.setValue(Boolean.valueOf(it.isFocused()));
        $onFocusChange.invoke(Boolean.valueOf(it.isFocused()));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$GenresContent$lambda$9$moveTo(List visible, MutableState focusedSlug$delegate, int index) {
        GenreEntry genreEntry = (GenreEntry) CollectionsKt.getOrNull(visible, index);
        if (genreEntry == null) {
            return;
        }
        focusedSlug$delegate.setValue(genreEntry.getGenre().getSlug());
    }
}
