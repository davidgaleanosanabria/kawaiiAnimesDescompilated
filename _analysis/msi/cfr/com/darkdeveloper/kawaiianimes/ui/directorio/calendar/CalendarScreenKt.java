/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.FocusableKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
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
 *  androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt
 *  androidx.compose.foundation.lazy.LazyDslKt
 *  androidx.compose.foundation.lazy.LazyItemScope
 *  androidx.compose.foundation.lazy.LazyListScope
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.AppBarKt
 *  androidx.compose.material3.ChipKt
 *  androidx.compose.material3.IconButtonKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.material3.TopAppBarColors
 *  androidx.compose.material3.TopAppBarDefaults
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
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
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelStore
 *  androidx.lifecycle.ViewModelStoreOwner
 *  androidx.lifecycle.compose.FlowExtKt
 *  androidx.lifecycle.viewmodel.CreationExtras
 *  androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.IntRange
 *  kotlin.reflect.KClass
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.scope.Scope
 *  org.koin.viewmodel.CreationExtrasExtKt
 *  org.koin.viewmodel.GetViewModelKt
 */
package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.FocusableKt;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffects;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffectsKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSpecialDay;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.UiStateContentKt;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarEpisodeKt;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarEpisodeLabel;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreenKt$DaySection$lambda$0$1$0$;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarUiState;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarViewModel;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarViewModelKt;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.ComposableSingletons$CalendarScreenKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardScrollKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.KClass;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001aU\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0001b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\u000b\u001a}\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00160\u00032\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00180\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0003b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\u001b\u00a8\u0006\u001c\u00b2\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002"}, d2={"CalendarScreenContent", "", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "DaySection", "dayName", "", "animes", "", "episodeLabel", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarEpisodeLabel;", "isFollowed", "", "specialDay", "Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSpecialDay;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSpecialDay;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarUiState;"})
@SourceDebugExtension(value={"SMAP\nCalendarScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarScreenKt\n+ 2 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,267:1\n54#2:268\n48#2,9:269\n70#3:278\n67#3,9:279\n77#3:483\n81#4,6:288\n88#4,6:303\n81#4,6:320\n88#4,6:335\n81#4,6:350\n88#4,6:365\n96#4:386\n81#4,6:396\n88#4,6:411\n96#4:421\n81#4,6:435\n88#4,6:450\n96#4:474\n96#4:478\n96#4:482\n81#4,6:495\n88#4,6:510\n81#4,6:525\n88#4,6:540\n96#4:551\n96#4:564\n402#5,9:294\n411#5:309\n402#5,9:326\n411#5:341\n402#5,9:356\n411#5:371\n412#5,2:384\n402#5,9:402\n411#5:417\n412#5,2:419\n402#5,9:441\n411#5:456\n412#5,2:472\n412#5,2:476\n412#5,2:480\n402#5,9:501\n411#5:516\n402#5,9:531\n411#5:546\n412#5,2:549\n412#5,2:562\n87#6:310\n84#6,9:311\n87#6,6:390\n94#6:422\n87#6:426\n85#6,8:427\n94#6:475\n94#6:479\n87#6:484\n83#6,10:485\n94#6:565\n142#7:342\n142#7:343\n142#7:388\n142#7:389\n142#7:418\n142#7:424\n142#7:425\n142#7:517\n142#7:518\n142#7:547\n142#7:548\n142#7:553\n142#7:554\n142#7:555\n99#8,6:344\n106#8:387\n99#8,6:519\n106#8:552\n1047#9,6:372\n1047#9,6:378\n1047#9,6:459\n1047#9,6:465\n1047#9,6:556\n75#10:423\n2208#11,2:457\n2210#11:471\n85#12:566\n169#13,13:567\n*S KotlinDebug\n*F\n+ 1 CalendarScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarScreenKt\n*L\n78#1:268\n78#1:269,9\n82#1:278\n82#1:279,9\n82#1:483\n82#1:288,6\n82#1:303,6\n87#1:320,6\n87#1:335,6\n117#1:350,6\n117#1:365,6\n117#1:386\n139#1:396,6\n139#1:411,6\n139#1:421\n154#1:435,6\n154#1:450,6\n154#1:474\n87#1:478\n82#1:482\n194#1:495,6\n194#1:510,6\n195#1:525,6\n195#1:540,6\n195#1:551\n194#1:564\n82#1:294,9\n82#1:309\n87#1:326,9\n87#1:341\n117#1:356,9\n117#1:371\n117#1:384,2\n139#1:402,9\n139#1:417\n139#1:419,2\n154#1:441,9\n154#1:456\n154#1:472,2\n87#1:476,2\n82#1:480,2\n194#1:501,9\n194#1:516\n195#1:531,9\n195#1:546\n195#1:549,2\n194#1:562,2\n87#1:310\n87#1:311,9\n139#1:390,6\n139#1:422\n154#1:426\n154#1:427,8\n154#1:475\n87#1:479\n194#1:484\n194#1:485,10\n194#1:565\n120#1:342\n121#1:343\n142#1:388\n144#1:389\n146#1:418\n158#1:424\n159#1:425\n196#1:517\n198#1:518\n218#1:547\n219#1:548\n224#1:553\n230#1:554\n236#1:555\n117#1:344,6\n117#1:387\n195#1:519,6\n195#1:552\n126#1:372,6\n131#1:378,6\n166#1:459,6\n167#1:465,6\n237#1:556,6\n153#1:423\n161#1:457,2\n161#1:471\n80#1:566\n238#1:567,13\n*E\n"})
public final class CalendarScreenKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2104019771, startOffset=3206, endOffset=7333)
    private static void CalendarScreenContent(Function1<? super Anime, Unit> onAnimeClick, Function0<Unit> onBack, Modifier modifier, CalendarViewModel viewModel, Composer $composer, int $changed, int n) {
        CalendarViewModel calendarViewModel;
        int $dirty2;
        block51: {
            int n2;
            int n3;
            block50: {
                block49: {
                    Intrinsics.checkNotNullParameter(onAnimeClick, (String)"onAnimeClick");
                    Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
                    $composer = $composer.startRestartGroup(-2104019771);
                    $dirty2 = $changed;
                    if (($changed & 6) == 0) {
                        $dirty2 |= $composer.changedInstance(onAnimeClick) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty2 |= $composer.changedInstance(onBack) ? 32 : 16;
                    }
                    if ((n & 4) == 0) break block49;
                    n3 = $dirty2;
                    n2 = 384;
                    break block50;
                }
                if (($changed & 0x180) != 0) break block51;
                n3 = $dirty2;
                n2 = $composer.changed((Object)modifier) ? 256 : 128;
            }
            $dirty2 = n3 | n2;
        }
        if (($changed & 0xC00) == 0) {
            $dirty2 |= (n & 8) == 0 && (($changed & 0x1000) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty2 & 0x493) != 1170, $dirty2 & 1)) {
            void $composer2;
            Modifier measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer3;
            Modifier measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            ViewModel viewModel2;
            ViewModelStoreOwner viewModelStoreOwner$iv;
            $composer.startDefaults();
            if (($changed & 1) == 0 || $composer.getDefaultsInvalid()) {
                if ((n & 4) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if ((n & 8) != 0) {
                    Composer $composer$iv = $composer;
                    ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    viewModelStoreOwner$iv = viewModelStoreOwner;
                    CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
                    Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
                    viewModel2 = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(CalendarViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)calendarViewModel, null, (Scope)scope$iv, null);
                    calendarViewModel = (CalendarViewModel)viewModel2;
                    $dirty2 &= 0xFFFFE3FF;
                }
            } else {
                $composer.skipToGroupEnd();
                if ((n & 8) != 0) {
                    $dirty2 &= 0xFFFFE3FF;
                }
            }
            $composer.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-2104019771, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreenContent (CalendarScreen.kt:78)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(calendarViewModel.getUiState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            viewModelStoreOwner$iv = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getBackground-0d7_KjU(), null, (int)2, null);
            Composer $composer$iv = $composer;
            viewModel2 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)viewModel2, (boolean)false);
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
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = WindowInsetsPadding_skikoKt.statusBarsPadding((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null));
            $composer$iv2 = $composer3;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)0);
            Composer $composer$iv$iv2 = $composer$iv2;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            AppBarKt.TopAppBar-gNPyAyM(ComposableSingletons$CalendarScreenKt.INSTANCE.getLambda$1601841677$KawaiiAnimesKMP_composeApp(), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-498489841, (boolean)true, (arg_0, arg_1) -> CalendarScreenKt.CalendarScreenContent$lambda$1$0$0(onBack, arg_0, arg_1), (Composer)$composer2, (int)54)), null, (float)0.0f, null, (TopAppBarColors)TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, (Composer)$composer2, 1572870, 62), null, null, (Composer)$composer2, (int)390, (int)442);
            if (CalendarScreenKt.CalendarScreenContent$lambda$0((State<CalendarUiState>)state$delegate).isLoading()) {
                $composer2.startReplaceGroup(1166847788);
                UiStateContentKt.LoadingStateContent(null, null, (Composer)$composer2, 0, 3);
            } else {
                Object object;
                Object object2;
                Function0 value$iv;
                Function0 function03;
                boolean bl;
                Arrangement.Vertical $this$cache$iv;
                void $composer4;
                Alignment.Horizontal measurePolicy$iv$iv3;
                void modifier$iv$iv3;
                void modifier$iv;
                void verticalAlignment$iv;
                void horizontalArrangement$iv;
                $composer2.startReplaceGroup(1166981491);
                measurePolicy$iv$iv = PaddingKt.padding-VpY3zN4((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)4.0f));
                Arrangement.Horizontal compositeKeyHash$iv$iv22 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                localMap$iv$iv2 = Alignment.Companion.getCenterVertically();
                void $composer$iv4 = $composer2;
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv4, (int)54);
                verticalAlignment$iv = modifier$iv;
                void $composer$iv$iv3 = $composer$iv4;
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
                CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv3);
                Function0 function04 = ComposeUiNode.Companion.getConstructor();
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
                Modifier $composer$iv5 = $composer$iv$iv$iv3;
                void var65_29 = $composer$iv5;
                RowScope cfr_ignored_2 = (RowScope)RowScopeInstance.INSTANCE;
                boolean bl2 = !CalendarScreenKt.CalendarScreenContent$lambda$0((State<CalendarUiState>)state$delegate).getOnlyFollowed();
                void var67_30 = $composer4;
                boolean invalid$iv = ($dirty2 & 0x1C00 ^ 0xC00) > 2048 && $composer.changedInstance((Object)calendarViewModel) || ($dirty2 & 0xC00) == 2048;
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    bl = bl2;
                    function03 = () -> CalendarScreenKt.CalendarScreenContent$lambda$1$0$1$0$0(calendarViewModel);
                    bl2 = bl;
                    value$iv = function03;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object2 = value$iv;
                } else {
                    object2 = it$iv;
                }
                Function0 function05 = (Function0)object2;
                ChipKt.FilterChip((boolean)bl2, (Function0)function05, ComposableSingletons$CalendarScreenKt.INSTANCE.getLambda$-1777042322$KawaiiAnimesKMP_composeApp(), null, (boolean)false, null, null, null, null, null, null, null, null, null, (Composer)$composer4, (int)384, (int)0, (int)16376);
                boolean bl3 = CalendarScreenKt.CalendarScreenContent$lambda$0((State<CalendarUiState>)state$delegate).getOnlyFollowed();
                $this$cache$iv = $composer4;
                invalid$iv = ($dirty2 & 0x1C00 ^ 0xC00) > 2048 && $composer.changedInstance((Object)calendarViewModel) || ($dirty2 & 0xC00) == 2048;
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    bl = bl3;
                    function03 = () -> CalendarScreenKt.CalendarScreenContent$lambda$1$0$1$1$0(calendarViewModel);
                    bl3 = bl;
                    value$iv = function03;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                function05 = (Function0)object;
                ChipKt.FilterChip((boolean)bl3, (Function0)function05, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)190016471, (boolean)true, (arg_0, arg_1) -> CalendarScreenKt.CalendarScreenContent$lambda$1$0$1$2(state$delegate, arg_0, arg_1), (Composer)$composer4, (int)54)), null, (boolean)false, null, null, null, null, null, null, null, null, null, (Composer)$composer4, (int)384, (int)0, (int)16376);
                $composer$iv$iv$iv3.endNode();
                if (CalendarScreenKt.CalendarScreenContent$lambda$0((State<CalendarUiState>)state$delegate).getOnlyFollowed() && CalendarScreenKt.CalendarScreenContent$lambda$0((State<CalendarUiState>)state$delegate).getTotalFollowedInWeek() == 0) {
                    void $composer5;
                    Arrangement.Vertical $composer$iv6;
                    void measurePolicy$iv$iv4;
                    void modifier$iv2;
                    void horizontalAlignment$iv2;
                    void verticalArrangement$iv2;
                    $composer2.startReplaceGroup(1167822025);
                    $composer$iv5 = PaddingKt.padding-VpY3zN4((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)24.0f), (float)Dp.constructor-impl((float)32.0f));
                    measurePolicy$iv$iv3 = Alignment.Companion.getCenterHorizontally();
                    $this$Layout_u24lambda_u240$iv$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
                    localMap$iv$iv3 = $composer$iv5;
                    materialized$iv$iv3 = (Arrangement.Vertical)$this$Layout_u24lambda_u240$iv$iv;
                    $composer$iv5 = measurePolicy$iv$iv3;
                    void $composer$iv7 = $composer2;
                    measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv7, (int)54);
                    $this$Layout_u24lambda_u240$iv$iv = modifier$iv2;
                    MeasurePolicy $dirty2 = measurePolicy$iv;
                    void $composer$iv$iv4 = $composer$iv7;
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv4, (int)0));
                    localMap$iv$iv = $composer$iv$iv4.getCurrentCompositionLocalMap();
                    materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv4, (Modifier)modifier$iv$iv3);
                    state$delegate = ComposeUiNode.Companion.getConstructor();
                    $composer$iv$iv$iv = $composer$iv$iv4;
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
                    $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv4, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                    $this$cache$iv = $composer$iv6 = $composer$iv$iv$iv;
                    ColumnScope cfr_ignored_3 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                    StateMascotKt.StateMascot-6a0pyJM(StateMascotPose.EmptyBox, null, Dp.constructor-impl((float)128.0f), (Composer)$composer5, 390, 2);
                    TextKt.Text-Nvy7gAk((String)"A\u00fan no tienes animes en emisi\u00f3n dentro de Viendo o Ver despu\u00e9s.", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.65f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer5, (int)390, (int)0, (int)262138);
                    $composer$iv$iv$iv.endNode();
                    $composer2.endReplaceGroup();
                } else {
                    Iterable iterable;
                    void var8_9;
                    void $composer6;
                    void $composer$iv8;
                    void measurePolicy$iv$iv5;
                    void modifier$iv$iv4;
                    void verticalArrangement$iv3;
                    MeasurePolicy measurePolicy$iv4;
                    Modifier this_$iv;
                    $composer2.startReplaceGroup(1168477458);
                    materialized$iv$iv = (CompositionLocal)ChristmasEffectsKt.getLocalChristmasEffects();
                    $composer$iv$iv$iv = $composer2;
                    $this$Layout_u24lambda_u240$iv$iv = $composer$iv$iv$iv.consume((CompositionLocal)this_$iv);
                    boolean christmasDecorations = ((ChristmasEffects)$this$Layout_u24lambda_u240$iv$iv).getDecorations();
                    this_$iv = PaddingKt.padding-qDBjuR0$default((Modifier)KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), false, null, false, (Composer)$composer2, 6, 7), (float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)24.0f), (int)7, null);
                    $composer$iv$iv$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)20.0f));
                    void $composer$iv9 = $composer2;
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                    measurePolicy$iv = measurePolicy$iv4 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv3, (Alignment.Horizontal)horizontalAlignment$iv3, (Composer)$composer$iv9, (int)6);
                    void $composer$iv$iv5 = $composer$iv9;
                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv5, (int)0));
                    CompositionLocalMap localMap$iv$iv4 = $composer$iv$iv5.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv5, (Modifier)modifier$iv$iv4);
                    localMap$iv$iv = ComposeUiNode.Companion.getConstructor();
                    void $composer$iv$iv$iv4 = $composer$iv$iv5;
                    if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv$iv$iv4.startReusableNode();
                    if ($composer$iv$iv$iv4.getInserting()) {
                        void factory$iv$iv$iv;
                        $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv);
                    } else {
                        $composer$iv$iv$iv4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv5, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv4, (Function2)ComposeUiNode.Companion.getSetModifier());
                    void var66_42 = $composer$iv8 = $composer$iv$iv$iv4;
                    ColumnScope cfr_ignored_4 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                    $composer6.startReplaceGroup(1101681138);
                    CalendarUiState calendarUiState = CalendarScreenKt.CalendarScreenContent$lambda$0((State<CalendarUiState>)var8_9);
                    Iterable iterable2 = iterable = (Iterable)new IntRange(1, 7);
                    Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
                    Iterator iterator = iterable2.iterator();
                    while (iterator.hasNext()) {
                        int n4;
                        int n5 = n4 = ((IntIterator)iterator).nextInt();
                        Collection collection2 = collection;
                        Object e = CalendarViewModelKt.access$getDAY_NAMES$p().get(n5 - 1);
                        List list = calendarUiState.getVisibleDayMap().get(n5);
                        if (list == null) {
                            list = CollectionsKt.emptyList();
                        }
                        collection2.add(TuplesKt.to(e, list));
                    }
                    Iterable $this$forEachIndexed$iv = (List)collection;
                    int index$iv = 0;
                    for (Object item$iv : $this$forEachIndexed$iv) {
                        void var7_7;
                        Object object3;
                        Function1 function1;
                        Object object4;
                        Function1 value$iv2;
                        Function1 function12;
                        String string2;
                        List list;
                        Function1<? super Anime, Unit> function13;
                        void $this$cache$iv2;
                        int n6;
                        if ((n6 = index$iv++) < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        function03 = (Pair)item$iv;
                        int index = n6;
                        String dayName = (String)function03.component1();
                        List animes = (List)function03.component2();
                        String string3 = dayName;
                        List list2 = animes;
                        Function1<? super Anime, Unit> function14 = onAnimeClick;
                        void var78_55 = $composer6;
                        boolean invalid$iv2 = $composer6.changed((Object)var8_9) | $composer6.changed(index);
                        Object it$iv2 = $this$cache$iv2.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                            function13 = function14;
                            list = list2;
                            string2 = string3;
                            function12 = arg_0 -> CalendarScreenKt.CalendarScreenContent$lambda$1$0$3$0$0$0(index, (State)var8_9, arg_0);
                            string3 = string2;
                            list2 = list;
                            function14 = function13;
                            value$iv2 = function12;
                            $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                            object4 = value$iv2;
                        } else {
                            object4 = it$iv2;
                        }
                        Function1 function15 = function1 = (Function1)object4;
                        $this$cache$iv2 = $composer6;
                        invalid$iv2 = $composer6.changed((Object)var8_9);
                        it$iv2 = $this$cache$iv2.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                            function12 = function15;
                            function13 = function14;
                            list = list2;
                            string2 = string3;
                            Function1 function16 = arg_0 -> CalendarScreenKt.CalendarScreenContent$lambda$1$0$3$0$1$0((State)var8_9, arg_0);
                            string3 = string2;
                            list2 = list;
                            function14 = function13;
                            function15 = function12;
                            value$iv2 = function16;
                            $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                            object3 = value$iv2;
                        } else {
                            object3 = it$iv2;
                        }
                        function1 = (Function1)object3;
                        CalendarScreenKt.DaySection(string3, list2, function14, (Function1<? super Anime, CalendarEpisodeLabel>)function15, (Function1<? super Anime, Boolean>)function1, christmasDecorations ? CalendarEpisodeKt.calendarDaySpecial(index + 1, CalendarScreenKt.CalendarScreenContent$lambda$0((State<CalendarUiState>)var8_9).getUtcEpochDay()) : null, (Composer)$composer6, 0x380 & var7_7 << 6, 0);
                    }
                    $composer6.endReplaceGroup();
                    $composer$iv$iv$iv4.endNode();
                    $composer2.endReplaceGroup();
                }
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
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            Function1<? super Anime, Unit> function1;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CalendarScreenKt.CalendarScreenContent$lambda$2(function1, (Function0)var1_1, (Modifier)var2_2, calendarViewModel, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=75906926, startOffset=7428, endOffset=10712)
    private static final void DaySection(String dayName, List<Anime> animes, Function1<? super Anime, Unit> onAnimeClick, Function1<? super Anime, CalendarEpisodeLabel> episodeLabel, Function1<? super Anime, Boolean> isFollowed, ChristmasSpecialDay specialDay, Composer $composer, int $changed, int n) {
        int $dirty;
        block29: {
            int n2;
            int n3;
            block28: {
                block27: {
                    $composer = $composer.startRestartGroup(75906926);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)dayName) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= (($changed & 0x40) == 0 ? $composer.changed(animes) : $composer.changedInstance(animes)) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changedInstance(onAnimeClick) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changedInstance(episodeLabel) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changedInstance(isFollowed) ? 16384 : 8192;
                    }
                    if ((n & 0x20) == 0) break block27;
                    n3 = $dirty;
                    n2 = 196608;
                    break block28;
                }
                if (($changed & 0x30000) != 0) break block29;
                n3 = $dirty;
                n2 = $composer.changed((Object)specialDay) ? 131072 : 65536;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            String string2;
            Arrangement.HorizontalOrVertical $composer2;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            void $composer3;
            Alignment.Vertical measurePolicy$iv$iv;
            void modifier$iv$iv2;
            if ((n & 0x20) != 0) {
                specialDay = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)75906926, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DaySection (CalendarScreen.kt:192)");
            }
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            localMap$iv$iv = PaddingKt.padding-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f), (float)0.0f, (int)2, null);
            measurePolicy$iv$iv = Alignment.Companion.getCenterVertically();
            Arrangement.HorizontalOrVertical compositeKeyHash$iv$iv22 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            $this$Layout_u24lambda_u240$iv$iv = localMap$iv$iv;
            compositeKeyHash$iv$iv22 = (Arrangement.Horizontal)compositeKeyHash$iv$iv22;
            void $composer$iv3 = $composer3;
            measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)54);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Object materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            PaddingValues $composer$iv$iv$iv2 = $composer$iv$iv2;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv4 = $composer$iv$iv$iv2;
            RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
            TextStyle compositeKeyHash$iv$iv32 = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getTitleMedium();
            materialized$iv$iv2 = FontWeight.Companion.getBold();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getError-0d7_KjU();
            TextKt.Text-Nvy7gAk((String)dayName, null, (long)l, null, (long)0L, null, (FontWeight)materialized$iv$iv2, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)compositeKeyHash$iv$iv32, (Composer)$composer2, (int)(0x180000 | 0xE & $dirty), (int)0, (int)131002);
            if (specialDay != null) {
                $composer2.startReplaceGroup(-1806572821);
                RoundedCornerShape pillShape = RoundedCornerShapeKt.RoundedCornerShape((int)50);
                materialized$iv$iv2 = specialDay.getBadgeText();
                TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getLabelSmall();
                function02 = FontWeight.Companion.getSemiBold();
                long l2 = ColorKt.Color((long)4294959234L);
                int n4 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
                string2 = PaddingKt.padding-VpY3zN4((Modifier)BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)pillShape)), (long)ColorKt.Color((long)4281017104L), null, (int)2, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4294956367L), (float)0.42f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)pillShape)), (float)Dp.constructor-impl((float)9.0f), (float)Dp.constructor-impl((float)3.0f));
                TextKt.Text-Nvy7gAk((String)materialized$iv$iv2, (Modifier)string2, (long)l2, null, (long)0L, null, (FontWeight)function02, null, (long)0L, null, null, (long)0L, (int)n4, (boolean)false, (int)1, (int)0, null, (TextStyle)textStyle, (Composer)$composer2, (int)0x180180, (int)24960, (int)110520);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1805893394);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer3, (int)6);
            if (animes.isEmpty()) {
                $composer3.startReplaceGroup(-957261223);
                string2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getCalendar_no_broadcasts(Res.string.INSTANCE), (Composer)$composer3, (int)0);
                long l3 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.4f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                materialized$iv$iv2 = PaddingKt.padding-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                TextKt.Text-Nvy7gAk((String)string2, (Modifier)materialized$iv$iv2, (long)l3, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)432, (int)0, (int)262136);
                $composer3.endReplaceGroup();
            } else {
                Object object;
                void $this$cache$iv;
                $composer3.startReplaceGroup(-956984331);
                string2 = FocusableKt.focusable$default((Modifier)((Modifier)Modifier.Companion), (boolean)false, null, (int)3, null);
                $composer2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dimens.INSTANCE.itemSpacing-chRvn1I((Composer)$composer3, 6));
                $composer$iv$iv$iv2 = PaddingKt.PaddingValues-YgX7TsA$default((float)Dp.constructor-impl((float)16.0f), (float)0.0f, (int)2, null);
                String string3 = string2;
                Object v3 = null;
                PaddingValues paddingValues = $composer$iv$iv$iv2;
                boolean bl = false;
                Object object2 = (Arrangement.Horizontal)$composer2;
                Object v7 = null;
                Object v8 = null;
                boolean bl2 = false;
                Object v10 = null;
                Object v11 = null;
                $composer$iv$iv$iv2 = $composer3;
                boolean invalid$iv = (($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changedInstance(animes)) | ($dirty & 0x1C00) == 2048 | ($dirty & 0xE000) == 16384 | ($dirty & 0x380) == 256;
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    it$iv = object2;
                    PaddingValues paddingValues2 = paddingValues;
                    string2 = string3;
                    materialized$iv$iv2 = arg_0 -> CalendarScreenKt.DaySection$lambda$0$1$0(animes, episodeLabel, isFollowed, onAnimeClick, arg_0);
                    string3 = string2;
                    v3 = null;
                    paddingValues = paddingValues2;
                    bl = false;
                    object2 = it$iv;
                    v7 = null;
                    v8 = null;
                    bl2 = false;
                    v10 = null;
                    v11 = null;
                    Object value$iv = materialized$iv$iv2;
                    $this$cache$iv.updateRememberedValue(value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                function0 = (Function1)object;
                LazyDslKt.LazyRow((Modifier)string3, v3, (PaddingValues)paddingValues, (boolean)bl, (Arrangement.Horizontal)object2, v7, v8, (boolean)bl2, v10, v11, (Function1)function0, (Composer)$composer3, (int)390, (int)0, (int)1002);
                $composer3.endReplaceGroup();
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
            String string4;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CalendarScreenKt.DaySection$lambda$1(string4, (List)var1_1, (Function1)var2_2, (Function1)var3_3, isFollowed, specialDay, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final CalendarUiState CalendarScreenContent$lambda$0(State<CalendarUiState> $state$delegate) {
        State<CalendarUiState> state2 = $state$delegate;
        return (CalendarUiState)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-498489841, startOffset=4028, endOffset=4357)
    private static final Unit CalendarScreenContent$lambda$1$0$0(Function0 $onBack, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Function0 function0;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-498489841, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreenContent.<anonymous>.<anonymous>.<anonymous> (CalendarScreen.kt:100)");
            }
            IconButtonKt.IconButton((Function0)function0, null, (boolean)false, null, null, null, ComposableSingletons$CalendarScreenKt.INSTANCE.getLambda$1968831149$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x180000, (int)62);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit CalendarScreenContent$lambda$1$0$1$0$0(CalendarViewModel $viewModel) {
        $viewModel.setOnlyFollowed(false);
        return Unit.INSTANCE;
    }

    private static final Unit CalendarScreenContent$lambda$1$0$1$1$0(CalendarViewModel $viewModel) {
        $viewModel.toggleOnlyFollowed();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=190016471, startOffset=5281, endOffset=5379)
    private static final Unit CalendarScreenContent$lambda$1$0$1$2(State $state$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            State state2;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)190016471, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreenContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CalendarScreen.kt:132)");
            }
            TextKt.Text-Nvy7gAk((String)("\u2605 Siguiendo (" + CalendarScreenKt.CalendarScreenContent$lambda$0((State<CalendarUiState>)state2).getTotalFollowedInWeek() + ")"), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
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
    private static final CalendarEpisodeLabel CalendarScreenContent$lambda$1$0$3$0$0$0(int $index, State $state$delegate, Anime anime) {
        void var2_2;
        int n;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        return CalendarScreenKt.CalendarScreenContent$lambda$0((State<CalendarUiState>)var1_1).episodeLabel(n + 1, var2_2.getId());
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean CalendarScreenContent$lambda$1$0$3$0$1$0(State $state$delegate, Anime anime) {
        void var1_1;
        State state2;
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        return CalendarScreenKt.CalendarScreenContent$lambda$0((State<CalendarUiState>)state2).isFollowed(var1_1.getId());
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CalendarScreenContent$lambda$2(Function1 $onAnimeClick, Function0 $onBack, Modifier $modifier, CalendarViewModel $viewModel, int $$changed, int $$default, Composer $composer, int $force) {
        block51: {
            Object object;
            Modifier modifier;
            int n;
            void var1_1;
            Function1 function1;
            Composer composer;
            int n2;
            int n3;
            block50: {
                int n4;
                int n5;
                block49: {
                    block48: {
                        n3 = $$default;
                        n2 = RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1));
                        composer = $composer;
                        function1 = $onAnimeClick;
                        Intrinsics.checkNotNullParameter((Object)function1, (String)"onAnimeClick");
                        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"onBack");
                        composer = composer.startRestartGroup(-2104019771);
                        n = n2;
                        if ((n2 & 6) == 0) {
                            n |= composer.changedInstance((Object)function1) ? 4 : 2;
                        }
                        if ((n2 & 0x30) == 0) {
                            n |= composer.changedInstance((Object)var1_1) ? 32 : 16;
                        }
                        if ((n3 & 4) == 0) break block48;
                        n5 = n;
                        n4 = 384;
                        break block49;
                    }
                    if ((n2 & 0x180) != 0) break block50;
                    n5 = n;
                    n4 = composer.changed((Object)modifier) ? 256 : 128;
                }
                n = n5 | n4;
            }
            if ((n2 & 0xC00) == 0) {
                n |= (n3 & 8) == 0 && ((n2 & 0x1000) == 0 ? composer.changed(object) : composer.changedInstance(object)) ? 2048 : 1024;
            }
            if (composer.shouldExecute((n & 0x493) != 1170, n & 1)) {
                ViewModel viewModel;
                Scope scope;
                ViewModelStoreOwner viewModelStoreOwner;
                Composer composer2;
                composer.startDefaults();
                if ((n2 & 1) == 0 || composer.getDefaultsInvalid()) {
                    if ((n3 & 4) != 0) {
                        modifier = (Modifier)Modifier.Companion;
                    }
                    if ((n3 & 8) != 0) {
                        composer2 = composer;
                        ViewModelStoreOwner viewModelStoreOwner2 = LocalViewModelStoreOwner.INSTANCE.getCurrent(composer2, LocalViewModelStoreOwner.$stable);
                        if (viewModelStoreOwner2 == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        viewModelStoreOwner = viewModelStoreOwner2;
                        object = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner2);
                        scope = KoinApplicationKt.currentKoinScope((Composer)composer2, (int)0);
                        viewModel = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(CalendarViewModel.class), (ViewModelStore)viewModelStoreOwner.getViewModelStore(), null, (CreationExtras)object, null, (Scope)scope, null);
                        object = (CalendarViewModel)viewModel;
                        n &= 0xFFFFE3FF;
                    }
                } else {
                    composer.skipToGroupEnd();
                    if ((n3 & 8) != 0) {
                        n &= 0xFFFFE3FF;
                    }
                }
                composer.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)-2104019771, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreenContent (CalendarScreen.kt:78)");
                }
                composer2 = FlowExtKt.collectAsStateWithLifecycle(object.getUiState(), null, null, null, (Composer)composer, (int)0, (int)7);
                viewModelStoreOwner = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (long)MaterialTheme.INSTANCE.getColorScheme(composer, 6).getBackground-0d7_KjU(), null, (int)2, null);
                scope = composer;
                viewModel = Alignment.Companion.getTopStart();
                viewModel = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)viewModel, (boolean)false);
                int n6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)scope, (int)0));
                CompositionLocalMap compositionLocalMap = scope.getCurrentCompositionLocalMap();
                viewModelStoreOwner = ComposedModifierKt.materializeModifier((Composer)scope, (Modifier)viewModelStoreOwner);
                Function0 function0 = ComposeUiNode.Companion.getConstructor();
                if (!(scope.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                scope.startReusableNode();
                if (scope.getInserting()) {
                    scope.createNode(function0);
                } else {
                    scope.useNode();
                }
                function0 = Updater.constructor-impl((Composer)scope);
                Updater.set-impl((Composer)function0, (Object)viewModel, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)function0, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)function0, (Object)n6, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)function0, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)function0, (Object)viewModelStoreOwner, (Function2)ComposeUiNode.Companion.getSetModifier());
                viewModelStoreOwner = scope;
                BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
                viewModel = WindowInsetsPadding_skikoKt.statusBarsPadding((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null));
                Arrangement.Vertical vertical = Arrangement.INSTANCE.getTop();
                compositionLocalMap = Alignment.Companion.getStart();
                vertical = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical, (Alignment.Horizontal)compositionLocalMap, (Composer)viewModelStoreOwner, (int)0);
                int n7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)viewModelStoreOwner, (int)0));
                function0 = viewModelStoreOwner.getCurrentCompositionLocalMap();
                viewModel = ComposedModifierKt.materializeModifier((Composer)viewModelStoreOwner, (Modifier)viewModel);
                Function0 function02 = ComposeUiNode.Companion.getConstructor();
                if (!(viewModelStoreOwner.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                viewModelStoreOwner.startReusableNode();
                if (viewModelStoreOwner.getInserting()) {
                    viewModelStoreOwner.createNode(function02);
                } else {
                    viewModelStoreOwner.useNode();
                }
                function02 = Updater.constructor-impl((Composer)viewModelStoreOwner);
                Updater.set-impl((Composer)function02, (Object)vertical, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)function02, (Object)function0, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)function02, (Object)n7, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)function02, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)function02, (Object)viewModel, (Function2)ComposeUiNode.Companion.getSetModifier());
                viewModel = viewModelStoreOwner;
                ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                AppBarKt.TopAppBar-gNPyAyM(ComposableSingletons$CalendarScreenKt.INSTANCE.getLambda$1601841677$KawaiiAnimesKMP_composeApp(), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-498489841, (boolean)true, (arg_0, arg_1) -> CalendarScreenKt.CalendarScreenContent$lambda$1$0$0((Function0)var1_1, arg_0, arg_1), (Composer)viewModel, (int)54)), null, (float)0.0f, null, (TopAppBarColors)TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, (Composer)viewModel, 1572870, 62), null, null, (Composer)viewModel, (int)390, (int)442);
                if (CalendarScreenKt.CalendarScreenContent$lambda$0((State<CalendarUiState>)composer2).isLoading()) {
                    viewModel.startReplaceGroup(1166847788);
                    UiStateContentKt.LoadingStateContent(null, null, (Composer)viewModel, 0, 3);
                } else {
                    Object object2;
                    Object object3;
                    Function0 function03;
                    Function0 function04;
                    boolean bl;
                    Function0 function05;
                    viewModel.startReplaceGroup(1166981491);
                    vertical = PaddingKt.padding-VpY3zN4((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)4.0f));
                    Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                    function0 = Alignment.Companion.getCenterVertically();
                    function02 = viewModel;
                    horizontal = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontal, (Alignment.Vertical)function0, (Composer)function02, (int)54);
                    function0 = vertical;
                    Function0 function06 = function02;
                    int n8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)function06, (int)0));
                    function02 = function06.getCurrentCompositionLocalMap();
                    Modifier modifier2 = ComposedModifierKt.materializeModifier((Composer)function06, (Modifier)function0);
                    Function0 function07 = ComposeUiNode.Companion.getConstructor();
                    Function0 function08 = function06;
                    if (!(function08.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    function08.startReusableNode();
                    if (function08.getInserting()) {
                        function08.createNode(function07);
                    } else {
                        function08.useNode();
                    }
                    Composer composer3 = Updater.constructor-impl((Composer)function08);
                    Updater.set-impl((Composer)composer3, (Object)horizontal, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)composer3, (Object)function02, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)composer3, (Object)n8, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)composer3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)composer3, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetModifier());
                    Function0 function09 = function05 = function08;
                    RowScope cfr_ignored_2 = (RowScope)RowScopeInstance.INSTANCE;
                    boolean bl2 = !CalendarScreenKt.CalendarScreenContent$lambda$0((State<CalendarUiState>)composer2).getOnlyFollowed();
                    Function0 function010 = function09;
                    boolean bl3 = (n & 0x1C00 ^ 0xC00) > 2048 && composer.changedInstance(object) || (n & 0xC00) == 2048;
                    Object object4 = function010.rememberedValue();
                    if (bl3 || object4 == Composer.Companion.getEmpty()) {
                        bl = bl2;
                        function04 = () -> CalendarScreenKt.CalendarScreenContent$lambda$1$0$1$0$0((CalendarViewModel)((Object)object));
                        bl2 = bl;
                        function03 = function04;
                        function010.updateRememberedValue((Object)function03);
                        object3 = function03;
                    } else {
                        object3 = object4;
                    }
                    Function0 function011 = (Function0)object3;
                    ChipKt.FilterChip((boolean)bl2, (Function0)function011, ComposableSingletons$CalendarScreenKt.INSTANCE.getLambda$-1777042322$KawaiiAnimesKMP_composeApp(), null, (boolean)false, null, null, null, null, null, null, null, null, null, (Composer)function09, (int)384, (int)0, (int)16376);
                    boolean bl4 = CalendarScreenKt.CalendarScreenContent$lambda$0((State<CalendarUiState>)composer2).getOnlyFollowed();
                    function010 = function09;
                    bl3 = (n & 0x1C00 ^ 0xC00) > 2048 && composer.changedInstance(object) || (n & 0xC00) == 2048;
                    object4 = function010.rememberedValue();
                    if (bl3 || object4 == Composer.Companion.getEmpty()) {
                        bl = bl4;
                        function04 = () -> CalendarScreenKt.CalendarScreenContent$lambda$1$0$1$1$0((CalendarViewModel)((Object)object));
                        bl4 = bl;
                        function03 = function04;
                        function010.updateRememberedValue((Object)function03);
                        object2 = function03;
                    } else {
                        object2 = object4;
                    }
                    function011 = (Function0)object2;
                    ChipKt.FilterChip((boolean)bl4, (Function0)function011, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)190016471, (boolean)true, (arg_0, arg_1) -> CalendarScreenKt.CalendarScreenContent$lambda$1$0$1$2((State)composer2, arg_0, arg_1), (Composer)function09, (int)54)), null, (boolean)false, null, null, null, null, null, null, null, null, null, (Composer)function09, (int)384, (int)0, (int)16376);
                    function08.endNode();
                    if (CalendarScreenKt.CalendarScreenContent$lambda$0((State<CalendarUiState>)composer2).getOnlyFollowed() && CalendarScreenKt.CalendarScreenContent$lambda$0((State<CalendarUiState>)composer2).getTotalFollowedInWeek() == 0) {
                        viewModel.startReplaceGroup(1167822025);
                        Modifier modifier3 = PaddingKt.padding-VpY3zN4((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)24.0f), (float)Dp.constructor-impl((float)32.0f));
                        horizontal = Alignment.Companion.getCenterHorizontally();
                        function0 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
                        function02 = modifier3;
                        Arrangement.Vertical vertical2 = (Arrangement.Vertical)function0;
                        modifier3 = horizontal;
                        horizontal = viewModel;
                        function06 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical2, (Alignment.Horizontal)modifier3, (Composer)horizontal, (int)54);
                        function0 = function02;
                        Function0 function012 = function06;
                        modifier3 = horizontal;
                        int n9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)modifier3, (int)0));
                        function08 = modifier3.getCurrentCompositionLocalMap();
                        Modifier modifier4 = ComposedModifierKt.materializeModifier((Composer)modifier3, (Modifier)function0);
                        Function0 function013 = ComposeUiNode.Companion.getConstructor();
                        composer3 = modifier3;
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(function013);
                        } else {
                            composer3.useNode();
                        }
                        function05 = Updater.constructor-impl((Composer)composer3);
                        Updater.set-impl((Composer)function05, (Object)function012, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl((Composer)function05, (Object)function08, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl((Composer)function05, (Object)n9, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl((Composer)function05, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl((Composer)function05, (Object)modifier4, (Function2)ComposeUiNode.Companion.getSetModifier());
                        function010 = function09 = composer3;
                        ColumnScope cfr_ignored_3 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                        StateMascotKt.StateMascot-6a0pyJM(StateMascotPose.EmptyBox, null, Dp.constructor-impl((float)128.0f), (Composer)function010, 390, 2);
                        TextKt.Text-Nvy7gAk((String)"A\u00fan no tienes animes en emisi\u00f3n dentro de Viendo o Ver despu\u00e9s.", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.65f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)function010, (int)390, (int)0, (int)262138);
                        composer3.endNode();
                        viewModel.endReplaceGroup();
                    } else {
                        Iterable iterable;
                        Function0 function014;
                        viewModel.startReplaceGroup(1168477458);
                        horizontal = (CompositionLocal)ChristmasEffectsKt.getLocalChristmasEffects();
                        function0 = viewModel;
                        Object object5 = function0.consume((CompositionLocal)horizontal);
                        boolean bl5 = ((ChristmasEffects)object5).getDecorations();
                        horizontal = PaddingKt.padding-qDBjuR0$default((Modifier)KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), false, null, false, (Composer)viewModel, 6, 7), (float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)24.0f), (int)7, null);
                        function0 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)20.0f));
                        ViewModel viewModel2 = viewModel;
                        function02 = Alignment.Companion.getStart();
                        function06 = function0 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)function0, (Alignment.Horizontal)function02, (Composer)viewModel2, (int)6);
                        function0 = viewModel2;
                        int n10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)function0, (int)0));
                        modifier2 = function0.getCurrentCompositionLocalMap();
                        function07 = ComposedModifierKt.materializeModifier((Composer)function0, (Modifier)horizontal);
                        function08 = ComposeUiNode.Companion.getConstructor();
                        Function0 function015 = function0;
                        if (!(function015.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        function015.startReusableNode();
                        if (function015.getInserting()) {
                            function015.createNode(function08);
                        } else {
                            function015.useNode();
                        }
                        Composer composer4 = Updater.constructor-impl((Composer)function015);
                        Updater.set-impl((Composer)composer4, (Object)function06, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl((Composer)composer4, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl((Composer)composer4, (Object)n10, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl((Composer)composer4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl((Composer)composer4, (Object)function07, (Function2)ComposeUiNode.Companion.getSetModifier());
                        Function0 function016 = function014 = function015;
                        ColumnScope cfr_ignored_4 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                        function016.startReplaceGroup(1101681138);
                        CalendarUiState calendarUiState = CalendarScreenKt.CalendarScreenContent$lambda$0((State<CalendarUiState>)composer2);
                        Iterable iterable2 = iterable = (Iterable)new IntRange(1, 7);
                        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
                        Iterator iterator = iterable2.iterator();
                        while (iterator.hasNext()) {
                            int n11;
                            int n12 = n11 = ((IntIterator)iterator).nextInt();
                            Collection collection2 = collection;
                            Object e = CalendarViewModelKt.access$getDAY_NAMES$p().get(n12 - 1);
                            List list = calendarUiState.getVisibleDayMap().get(n12);
                            if (list == null) {
                                list = CollectionsKt.emptyList();
                            }
                            collection2.add(TuplesKt.to(e, list));
                        }
                        Iterable iterable3 = (List)collection;
                        int n13 = 0;
                        for (Object t : iterable3) {
                            Object object6;
                            Function1 function12;
                            Object object7;
                            Function1 function13;
                            Function1 function14;
                            String string2;
                            List list;
                            Function1 function15;
                            int n14;
                            if ((n14 = n13++) < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            function04 = (Pair)t;
                            int n15 = n14;
                            String string3 = (String)function04.component1();
                            List list2 = (List)function04.component2();
                            String string4 = string3;
                            List list3 = list2;
                            Function1 function16 = function1;
                            Function0 function017 = function016;
                            boolean bl6 = function016.changed((Object)composer2) | function016.changed(n15);
                            Object object8 = function017.rememberedValue();
                            if (bl6 || object8 == Composer.Companion.getEmpty()) {
                                function15 = function16;
                                list = list3;
                                string2 = string4;
                                function14 = arg_0 -> CalendarScreenKt.CalendarScreenContent$lambda$1$0$3$0$0$0(n15, (State)composer2, arg_0);
                                string4 = string2;
                                list3 = list;
                                function16 = function15;
                                function13 = function14;
                                function017.updateRememberedValue((Object)function13);
                                object7 = function13;
                            } else {
                                object7 = object8;
                            }
                            Function1 function17 = function12 = (Function1)object7;
                            function017 = function016;
                            bl6 = function016.changed((Object)composer2);
                            object8 = function017.rememberedValue();
                            if (bl6 || object8 == Composer.Companion.getEmpty()) {
                                function14 = function17;
                                function15 = function16;
                                list = list3;
                                string2 = string4;
                                Function1 function18 = arg_0 -> CalendarScreenKt.CalendarScreenContent$lambda$1$0$3$0$1$0((State)composer2, arg_0);
                                string4 = string2;
                                list3 = list;
                                function16 = function15;
                                function17 = function14;
                                function13 = function18;
                                function017.updateRememberedValue((Object)function13);
                                object6 = function13;
                            } else {
                                object6 = object8;
                            }
                            function12 = (Function1)object6;
                            CalendarScreenKt.DaySection(string4, list3, (Function1<? super Anime, Unit>)function16, (Function1<? super Anime, CalendarEpisodeLabel>)function17, (Function1<? super Anime, Boolean>)function12, bl5 ? CalendarEpisodeKt.calendarDaySpecial(n15 + 1, CalendarScreenKt.CalendarScreenContent$lambda$0((State<CalendarUiState>)composer2).getUtcEpochDay()) : null, (Composer)function016, 0x380 & n << 6, 0);
                        }
                        function016.endReplaceGroup();
                        function015.endNode();
                        viewModel.endReplaceGroup();
                    }
                }
                viewModel.endReplaceGroup();
                viewModelStoreOwner.endNode();
                scope.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block51;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CalendarScreenKt.CalendarScreenContent$lambda$2(function1, (Function0)var1_1, modifier, (CalendarViewModel)((Object)object), n2, n3, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }

    private static final Object DaySection$lambda$0$1$0$0(Anime it) {
        Anime anime;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return anime.getId();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DaySection$lambda$0$1$0(List $animes, Function1 $episodeLabel, Function1 $isFollowed, Function1 $onAnimeClick, LazyListScope $this$LazyRow) {
        void var3_3;
        void var2_2;
        void var1_1;
        List list;
        List items$iv;
        void $this$items_u24default$iv;
        Intrinsics.checkNotNullParameter((Object)$this$LazyRow, (String)"$this$LazyRow");
        Function1 key$iv = CalendarScreenKt::DaySection$lambda$0$1$0$0;
        Function1 contentType$iv = DaySection$lambda$0$1$0$$inlined$items$default$1.INSTANCE;
        $this$items_u24default$iv.items(items$iv.size(), key$iv != null ? (Function1)new Function1<Integer, Object>(key$iv, items$iv){
            private /* synthetic */ Function1 $key;
            private /* synthetic */ List $items;
            {
                void var2_2;
                void var1_1;
                this.$key = var1_1;
                this.$items = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                return this.$key.invoke(this.$items.get((int)var1_1));
            }
        } : null, (Function1)new Function1<Integer, Object>(contentType$iv, items$iv){
            private /* synthetic */ Function1 $contentType;
            private /* synthetic */ List $items;
            {
                void var2_2;
                void var1_1;
                this.$contentType = var1_1;
                this.$items = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                return this.$contentType.invoke(this.$items.get((int)var1_1));
            }
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)802480018, (boolean)true, (Object)new Function4<LazyItemScope, Integer, Composer, Integer, Unit>(list, (Function1)var1_1, (Function1)var2_2, (Function1)var3_3){
            private /* synthetic */ List $items;
            private /* synthetic */ Function1 $episodeLabel$inlined;
            private /* synthetic */ Function1 $isFollowed$inlined;
            private /* synthetic */ Function1 $onAnimeClick$inlined;
            {
                void var1_1;
                this.$items = var1_1;
                this.$episodeLabel$inlined = function1;
                this.$isFollowed$inlined = function12;
                this.$onAnimeClick$inlined = function13;
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            @FunctionKeyMeta(key=802480018, startOffset=8961, endOffset=8999)
            private void invoke(LazyItemScope $this$items2, int it2, Composer $composer, int $changed) {
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed((Object)$this$items2) ? 4 : 2;
                }
                if (($changed & 0x30) == 0) {
                    $dirty |= $composer.changed(it2) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
                    void var2_6;
                    long l;
                    void var1_2;
                    void $composer2;
                    void measurePolicy$iv$iv;
                    void modifier$iv$iv;
                    void verticalArrangement$iv;
                    void $composer3;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)802480018, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                    }
                    int $this$items2 = 0xE & $dirty;
                    Composer it2 = $composer;
                    Anime anime = (Anime)this.$items.get(it2);
                    $composer3.startReplaceGroup(-835988111);
                    CalendarEpisodeLabel release = (CalendarEpisodeLabel)this.$episodeLabel$inlined.invoke((Object)anime);
                    boolean followed = (Boolean)this.$isFollowed$inlined.invoke((Object)anime);
                    Modifier modifier = SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dimens.INSTANCE.calendarItemWidth-chRvn1I((Composer)$composer3, 6));
                    Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)4.0f));
                    void $composer$iv = $composer3;
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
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
                    ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                    AnimeCardKt.AnimeCard((Anime)var3_7, (Function1<? super Anime, Unit>)this.$onAnimeClick$inlined, null, 0.0f, null, (Composer)$composer2, Anime.$stable | 0xE & var1_2 >> 3, 28);
                    if (followed) {
                        $composer2.startReplaceGroup(1582941596);
                        TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getLabelSmall();
                        var3_7 = FontWeight.Companion.getBold();
                        l = ColorKt.Color((long)4294956367L);
                        int n = TextOverflow.Companion.getEllipsis-gIe3tQ8();
                        TextKt.Text-Nvy7gAk((String)"\u2605 Siguiendo", null, (long)l, null, (long)0L, null, (FontWeight)var3_7, null, (long)0L, null, null, (long)0L, (int)n, (boolean)false, (int)1, (int)0, null, (TextStyle)textStyle, (Composer)$composer2, (int)1573254, (int)24960, (int)110522);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1583350827);
                        $composer2.endReplaceGroup();
                    }
                    String string2 = release.getText();
                    var3_7 = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getBodySmall();
                    l = release.getReleased() ? ColorKt.Color((long)4286695300L) : ColorKt.Color((long)4290688203L);
                    TextKt.Text-Nvy7gAk((String)string2, null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)var3_7, (Composer)$composer2, (int)0, (int)0, (int)131066);
                    $composer$iv$iv$iv.endNode();
                    var2_6.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        return;
                    }
                } else {
                    var3_7.skipToGroupEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DaySection$lambda$1(String $dayName, List $animes, Function1 $onAnimeClick, Function1 $episodeLabel, Function1 $isFollowed, ChristmasSpecialDay $specialDay, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CalendarScreenKt.DaySection($dayName, (List<Anime>)var1_1, (Function1<? super Anime, Unit>)var2_2, (Function1<? super Anime, CalendarEpisodeLabel>)var3_3, (Function1<? super Anime, Boolean>)$isFollowed, $specialDay, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

