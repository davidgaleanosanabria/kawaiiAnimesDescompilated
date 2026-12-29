package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.browse.ResultCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import com.darkdeveloper.kawaiianimes.ui.components.RailFocusKt;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreGrid;
import com.darkdeveloper.kawaiianimes.ui.genres.GridMove;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: DesktopCalendarScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/DesktopCalendarScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001aQ\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0001b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u000b\u001a+\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u0084\u0002²\u0006\u0012\u0010\u001b\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001cX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u008e\u0002²\u0006\f\u0010!\u001a\u0004\u0018\u00010\u0015X\u008a\u008e\u0002"}, d2 = {"DesktopCalendarScreen", "", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "digitDay", "", "event", "Landroidx/compose/ui/input/key/KeyEvent;", "select", "", "digitDay-YhN2O0w", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Z", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarUiState;", "previousToday", "Ljava/time/LocalDate;", "kotlin.jvm.PlatformType", "day", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarZone;", "focusedId"})
@SourceDebugExtension({"SMAP\nDesktopCalendarScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCalendarScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/DesktopCalendarScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 11 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 12 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,210:1\n1047#2,6:211\n1047#2,6:217\n1047#2,6:223\n1047#2,6:229\n1047#2,6:235\n1047#2,6:241\n1047#2,6:247\n1047#2,3:254\n1050#2,3:263\n1047#2,6:273\n1047#2,6:279\n1047#2,6:285\n1047#2,6:291\n1047#2,6:345\n1047#2,6:357\n1047#2,6:363\n1047#2,6:401\n1047#2,6:407\n1047#2,6:449\n75#3:253\n75#3:355\n610#4:257\n559#4:258\n1425#5,4:259\n363#5,7:266\n1#6:297\n85#7:298\n85#7:299\n117#7,2:300\n85#7:302\n117#7,2:303\n85#7:305\n117#7,2:306\n85#7:308\n117#7,2:309\n142#8:311\n142#8:356\n154#8:445\n154#8:446\n154#8:447\n142#8:448\n87#9:312\n83#9,10:313\n94#9:354\n87#9:369\n84#9,9:370\n94#9:462\n81#10,6:323\n88#10,6:338\n96#10:353\n81#10,6:379\n88#10,6:394\n81#10,6:423\n88#10,6:438\n96#10:457\n96#10:461\n402#11,9:329\n411#11:344\n412#11,2:351\n402#11,9:385\n411#11:400\n402#11,9:429\n411#11:444\n412#11,2:455\n412#11,2:459\n70#12:413\n67#12,9:414\n77#12:458\n*S KotlinDebug\n*F\n+ 1 DesktopCalendarScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/DesktopCalendarScreenKt\n*L\n53#1:211,6\n54#1:217,6\n55#1:223,6\n56#1:229,6\n57#1:235,6\n58#1:241,6\n59#1:247,6\n64#1:254,3\n64#1:263,3\n67#1:273,6\n72#1:279,6\n75#1:285,6\n76#1:291,6\n177#1:345,6\n82#1:357,6\n133#1:363,6\n145#1:401,6\n146#1:407,6\n168#1:449,6\n60#1:253\n80#1:355\n64#1:257\n64#1:258\n64#1:259,4\n65#1:266,7\n52#1:298\n55#1:299\n55#1:300,2\n57#1:302\n57#1:303,2\n58#1:305\n58#1:306,2\n59#1:308\n59#1:309,2\n173#1:311\n80#1:356\n164#1:445\n165#1:446\n166#1:447\n166#1:448\n173#1:312\n173#1:313,10\n173#1:354\n129#1:369\n129#1:370,9\n129#1:462\n173#1:323,6\n173#1:338,6\n173#1:353\n129#1:379,6\n129#1:394,6\n152#1:423,6\n152#1:438,6\n152#1:457\n129#1:461\n173#1:329,9\n173#1:344\n173#1:351,2\n129#1:385,9\n129#1:400\n152#1:429,9\n152#1:444\n152#1:455,2\n129#1:459,2\n152#1:413\n152#1:414,9\n152#1:458\n*E\n"})
public final class DesktopCalendarScreenKt {
    private static final Unit DesktopCalendarScreen$lambda$23(Function1 $onAnimeClick, Function0 $onBack, Modifier $modifier, CalendarViewModel $viewModel, int $$changed, Composer $composer, int $force) {
        DesktopCalendarScreen($onAnimeClick, $onBack, $modifier, $viewModel, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0288  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 601755344, startOffset = 2135, endOffset = 9655)
    @Composable
    public static final void DesktopCalendarScreen(Function1<? super Anime, Unit> function1, Function0<Unit> function0, Modifier modifier, CalendarViewModel viewModel, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        int i;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        CalendarZone zone;
        int day;
        Intrinsics.checkNotNullParameter(function1, "onAnimeClick");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer $composer2 = $composer.startRestartGroup(601755344);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(modifier) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= ($changed & 4096) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 2048 : 1024;
        }
        if ($composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(601755344, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DesktopCalendarScreen (DesktopCalendarScreen.kt:50)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = CalendarLogicKt.getDefaultCalendarMemory().get();
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            SavedCalendar saved = (SavedCalendar) obj;
            boolean invalid$iv = $composer2.changed(DesktopCalendarScreen$lambda$0(state$delegate).getUtcEpochDay());
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = LocalDate.ofEpochDay(DesktopCalendarScreen$lambda$0(state$delegate).getUtcEpochDay());
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            LocalDate today = (LocalDate) obj2;
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(today, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            MutableState previousToday$delegate = (MutableState) obj3;
            boolean invalid$iv2 = $composer2.changed(today);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                CalendarWeek calendarWeek = CalendarWeek.INSTANCE;
                Intrinsics.checkNotNull(today);
                Object value$iv4 = CalendarWeek.days(today);
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            List week = (List) obj4;
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                if (saved != null) {
                    day = saved.getDay();
                } else {
                    CalendarWeek calendarWeek2 = CalendarWeek.INSTANCE;
                    Intrinsics.checkNotNull(today);
                    day = CalendarWeek.todayNumber(today);
                }
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default(Integer.valueOf(day), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            MutableState day$delegate = (MutableState) obj5;
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                if (saved != null) {
                    zone = saved.getZone();
                    if (zone == null) {
                        zone = CalendarZone.Days;
                    }
                } else {
                    zone = CalendarZone.Days;
                }
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default(zone, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv6;
            }
            MutableState zone$delegate = (MutableState) obj6;
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default(saved != null ? saved.getFocusId() : null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv7);
                obj7 = value$iv7;
            } else {
                obj7 = it$iv7;
            }
            MutableState focusedId$delegate = (MutableState) obj7;
            CompositionLocal this_$iv = RailFocusKt.getLocalFocusNavigationRail();
            Function0 leaveToRail = (Function0) $composer2.consume(this_$iv);
            LazyGridState gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
            List<Anime> listEmptyList = DesktopCalendarScreen$lambda$0(state$delegate).getVisibleDayMap().get(Integer.valueOf(DesktopCalendarScreen$lambda$8(day$delegate)));
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<Anime> list = listEmptyList;
            boolean invalid$iv3 = $composer2.changed(DesktopCalendarScreen$lambda$0(state$delegate).getVisibleDayMap());
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv8 == Composer.Companion.getEmpty()) {
                Map<Integer, List<Anime>> visibleDayMap = DesktopCalendarScreen$lambda$0(state$delegate).getVisibleDayMap();
                Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(visibleDayMap.size()));
                Iterable $this$associateByTo$iv$iv$iv = visibleDayMap.entrySet();
                for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                    Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
                    Map.Entry it = (Map.Entry) element$iv$iv$iv;
                    destination$iv$iv.put(it$iv$iv.getKey(), Integer.valueOf(((List) it.getValue()).size()));
                }
                $composer2.updateRememberedValue(destination$iv$iv);
                obj8 = destination$iv$iv;
            } else {
                obj8 = it$iv8;
            }
            Map counts = (Map) obj8;
            int index$iv = 0;
            Iterator<Anime> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    i = -1;
                    break;
                }
                int id = it2.next().getId();
                Integer numDesktopCalendarScreen$lambda$14 = DesktopCalendarScreen$lambda$14(focusedId$delegate);
                if (numDesktopCalendarScreen$lambda$14 != null && id == numDesktopCalendarScreen$lambda$14.intValue()) {
                    i = index$iv;
                    break;
                }
                index$iv++;
            }
            int focusedIndex = RangesKt.coerceAtLeast(i, 0);
            LocalDate localDate = today;
            boolean invalid$iv4 = $composer2.changedInstance(today);
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv8 = (Function2) new DesktopCalendarScreenKt$DesktopCalendarScreen$1$1(today, previousToday$delegate, day$delegate, null);
                localDate = localDate;
                $composer2.updateRememberedValue(value$iv8);
                obj9 = value$iv8;
            } else {
                obj9 = it$iv9;
            }
            EffectsKt.LaunchedEffect(localDate, (Function2) obj9, $composer2, 0);
            Integer numValueOf = Integer.valueOf(DesktopCalendarScreen$lambda$8(day$delegate));
            List<Anime> list2 = DesktopCalendarScreen$lambda$0(state$delegate).getVisibleDayMap().get(Integer.valueOf(DesktopCalendarScreen$lambda$8(day$delegate)));
            boolean invalid$iv5 = $composer2.changedInstance(list);
            Object it$iv10 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv9 = (Function2) new DesktopCalendarScreenKt$DesktopCalendarScreen$2$1(list, focusedId$delegate, null);
                numValueOf = numValueOf;
                list2 = list2;
                $composer2.updateRememberedValue(value$iv9);
                obj10 = value$iv9;
            } else {
                obj10 = it$iv10;
            }
            EffectsKt.LaunchedEffect(numValueOf, list2, (Function2) obj10, $composer2, 0);
            Integer numValueOf2 = Integer.valueOf(DesktopCalendarScreen$lambda$8(day$delegate));
            CalendarZone calendarZoneDesktopCalendarScreen$lambda$11 = DesktopCalendarScreen$lambda$11(zone$delegate);
            Integer numDesktopCalendarScreen$lambda$15 = DesktopCalendarScreen$lambda$14(focusedId$delegate);
            Object it$iv11 = $composer2.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                Object it$iv12 = (Function2) new DesktopCalendarScreenKt$DesktopCalendarScreen$3$1(day$delegate, zone$delegate, focusedId$delegate, null);
                numValueOf2 = numValueOf2;
                calendarZoneDesktopCalendarScreen$lambda$11 = calendarZoneDesktopCalendarScreen$lambda$11;
                numDesktopCalendarScreen$lambda$15 = numDesktopCalendarScreen$lambda$15;
                $composer2.updateRememberedValue(it$iv12);
                obj11 = it$iv12;
            } else {
                obj11 = it$iv11;
            }
            EffectsKt.LaunchedEffect(numValueOf2, calendarZoneDesktopCalendarScreen$lambda$11, numDesktopCalendarScreen$lambda$15, (Function2) obj11, $composer2, 0);
            Integer numValueOf3 = Integer.valueOf(DesktopCalendarScreen$lambda$8(day$delegate));
            boolean invalid$iv6 = $composer2.changed(gridState);
            Object it$iv13 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv13 == Composer.Companion.getEmpty()) {
                Object value$iv10 = (Function2) new DesktopCalendarScreenKt$DesktopCalendarScreen$4$1(gridState, null);
                numValueOf3 = numValueOf3;
                $composer2.updateRememberedValue(value$iv10);
                obj12 = value$iv10;
            } else {
                obj12 = it$iv13;
            }
            EffectsKt.LaunchedEffect(numValueOf3, (Function2) obj12, $composer2, 0);
            BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), ColorKt.Color(4278782220L), (Shape) null, 2, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-2002756314, true, (v13, v14, v15) -> {
                return DesktopCalendarScreen$lambda$22(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, v13, v14, v15);
            }, $composer2, 54), $composer2, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return DesktopCalendarScreen$lambda$23(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final CalendarUiState DesktopCalendarScreen$lambda$0(State<CalendarUiState> state) {
        return (CalendarUiState) state.getValue();
    }

    private static final LocalDate DesktopCalendarScreen$lambda$4(MutableState<LocalDate> mutableState) {
        return (LocalDate) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int DesktopCalendarScreen$lambda$8(MutableState<Integer> mutableState) {
        return ((Number) ((State) mutableState).getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DesktopCalendarScreen$lambda$9(MutableState<Integer> mutableState, int i) {
        Object value$iv = Integer.valueOf(i);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CalendarZone DesktopCalendarScreen$lambda$11(MutableState<CalendarZone> mutableState) {
        return (CalendarZone) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer DesktopCalendarScreen$lambda$14(MutableState<Integer> mutableState) {
        return (Integer) ((State) mutableState).getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2002756314, startOffset = 3745, endOffset = 9653)
    @Composable
    private static final Unit DesktopCalendarScreen$lambda$22(final List $animes, LazyGridState $gridState, final int $focusedIndex, final Function0 $leaveToRail, final CalendarViewModel $viewModel, final Function0 $onBack, final Function1 $onAnimeClick, final MutableState $focusedId$delegate, final MutableState $zone$delegate, final MutableState $day$delegate, List $week, Map $counts, State $state$delegate, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2002756314, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DesktopCalendarScreen.<anonymous> (DesktopCalendarScreen.kt:78)");
            }
            GenreGrid genreGrid = GenreGrid.INSTANCE;
            final int columns = GenreGrid.columnsFor($this$BoxWithConstraints.getMaxWidth-D9Ej5fM() - 72.0f, 170.0f, 18.0f, 9);
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
            int revealMargin = ((Density) $composer.consume(this_$iv)).roundToPx-0680j_4(Dp.constructor-impl(28.0f));
            Integer numDesktopCalendarScreen$lambda$14 = DesktopCalendarScreen$lambda$14($focusedId$delegate);
            Integer numValueOf = Integer.valueOf(columns);
            CalendarZone calendarZoneDesktopCalendarScreen$lambda$11 = DesktopCalendarScreen$lambda$11($zone$delegate);
            boolean invalid$iv = $composer.changedInstance($animes) | $composer.changed($gridState) | $composer.changed($focusedIndex) | $composer.changed(columns) | $composer.changed(revealMargin);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new DesktopCalendarScreenKt$DesktopCalendarScreen$5$1$1($animes, $gridState, $focusedIndex, columns, revealMargin, $zone$delegate, null);
                numDesktopCalendarScreen$lambda$14 = numDesktopCalendarScreen$lambda$14;
                numValueOf = numValueOf;
                calendarZoneDesktopCalendarScreen$lambda$11 = calendarZoneDesktopCalendarScreen$lambda$11;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            EffectsKt.LaunchedEffect(numDesktopCalendarScreen$lambda$14, numValueOf, calendarZoneDesktopCalendarScreen$lambda$11, (Function2) obj, $composer, 0);
            Modifier modifierKeyboardFocusGuard = KeyboardFocusGuardKt.keyboardFocusGuard(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), null, false, $composer, 6, 3);
            boolean invalid$iv2 = $composer.changed($leaveToRail) | $composer.changedInstance($animes) | $composer.changedInstance($viewModel) | $composer.changed($onBack) | $composer.changed($focusedIndex) | $composer.changed(columns) | $composer.changed($onAnimeClick);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DesktopCalendarScreenKt$DesktopCalendarScreen$5$2$1
                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    private Boolean m1056invokeZmokQxo(Object event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.valueOf(DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$11($zone$delegate) == CalendarZone.Days ? DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$22$handleDays($leaveToRail, $animes, $viewModel, $onBack, $day$delegate, $focusedId$delegate, $zone$delegate, event) : DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$22$handleGrid($focusedIndex, columns, $leaveToRail, $viewModel, $animes, $focusedId$delegate, $zone$delegate, $day$delegate, $onAnimeClick, event));
                        }
                        return Boolean.FALSE;
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        boolean zAccess$DesktopCalendarScreen$lambda$22$handleDays;
                        Object obj6 = ((KeyEvent) p1).unbox-impl();
                        Intrinsics.checkNotNullParameter(obj6, "event");
                        if (KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj6), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            zAccess$DesktopCalendarScreen$lambda$22$handleDays = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$11($zone$delegate) == CalendarZone.Days ? DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$22$handleDays($leaveToRail, $animes, $viewModel, $onBack, $day$delegate, $focusedId$delegate, $zone$delegate, obj6) : DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$22$handleGrid($focusedIndex, columns, $leaveToRail, $viewModel, $animes, $focusedId$delegate, $zone$delegate, $day$delegate, $onAnimeClick, obj6);
                        } else {
                            zAccess$DesktopCalendarScreen$lambda$22$handleDays = false;
                        }
                        return Boolean.valueOf(zAccess$DesktopCalendarScreen$lambda$22$handleDays);
                    }
                };
                modifierKeyboardFocusGuard = modifierKeyboardFocusGuard;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Modifier modifier$iv = KeyInputModifierKt.onKeyEvent(modifierKeyboardFocusGuard, (Function1) obj2);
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
            ColumnScope $this$DesktopCalendarScreen_u24lambda_u2422_u245 = ColumnScopeInstance.INSTANCE;
            List list = $week;
            Map map = $counts;
            int iDesktopCalendarScreen$lambda$8 = DesktopCalendarScreen$lambda$8($day$delegate);
            boolean z = DesktopCalendarScreen$lambda$11($zone$delegate) == CalendarZone.Days;
            boolean onlyFollowed = DesktopCalendarScreen$lambda$0($state$delegate).getOnlyFollowed();
            int totalFollowedInWeek = DesktopCalendarScreen$lambda$0($state$delegate).getTotalFollowedInWeek();
            boolean invalid$iv3 = $composer.changedInstance($viewModel);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (KFunction) new DesktopCalendarScreenKt$DesktopCalendarScreen$5$3$1$1($viewModel);
                list = list;
                map = map;
                iDesktopCalendarScreen$lambda$8 = iDesktopCalendarScreen$lambda$8;
                z = z;
                onlyFollowed = onlyFollowed;
                totalFollowedInWeek = totalFollowedInWeek;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            Function0 function0 = (KFunction) obj3;
            Object it$iv4 = $composer.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                List list2 = list;
                Object value$iv4 = (v3) -> {
                    return DesktopCalendarScreen$lambda$22$5$1$0(r0, r1, r2, v3);
                };
                list = list2;
                map = map;
                iDesktopCalendarScreen$lambda$8 = iDesktopCalendarScreen$lambda$8;
                z = z;
                onlyFollowed = onlyFollowed;
                totalFollowedInWeek = totalFollowedInWeek;
                function0 = function0;
                $composer.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            CalendarHeroKt.CalendarHero(list, map, iDesktopCalendarScreen$lambda$8, z, onlyFollowed, totalFollowedInWeek, function0, (Function1) obj4, $onBack, $composer, User32.WS_CAPTION);
            Modifier modifier$iv2 = ColumnScope.weight$default($this$DesktopCalendarScreen_u24lambda_u2422_u245, Modifier.Companion, 1.0f, false, 2, (Object) null);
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
            BoxScope $this$DesktopCalendarScreen_u24lambda_u2422_u245_u242 = BoxScopeInstance.INSTANCE;
            if (DesktopCalendarScreen$lambda$0($state$delegate).isLoading()) {
                $composer.startReplaceGroup(-1911091419);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8($this$DesktopCalendarScreen_u24lambda_u2422_u245_u242.align(Modifier.Companion, Alignment.Companion.getCenter()), Color.Companion.getWhite-0d7_KjU(), 0.0f, 0L, 0, 0.0f, $composer, 48, 60);
                $composer.endReplaceGroup();
            } else if ($animes.isEmpty()) {
                $composer.startReplaceGroup(-1910953097);
                TextKt.Text-Nvy7gAk(DesktopCalendarScreen$lambda$0($state$delegate).getOnlyFollowed() ? "Ninguno de tus animes seguidos emite este día" : "Sin emisiones este día", $this$DesktopCalendarScreen_u24lambda_u2422_u245_u242.align(Modifier.Companion, Alignment.Companion.getCenter()), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24960, 0, 262120);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1910552515);
                GridCells fixed = new GridCells.Fixed(columns);
                Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(18.0f));
                Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(18.0f));
                PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(36.0f), Dp.constructor-impl(20.0f));
                GridCells gridCells = fixed;
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                LazyGridState lazyGridState = $gridState;
                PaddingValues paddingValues2 = paddingValues;
                boolean z2 = false;
                Arrangement.Vertical vertical2 = vertical;
                Arrangement.Horizontal horizontal2 = horizontal;
                FlingBehavior flingBehavior = null;
                boolean z3 = false;
                OverscrollEffect overscrollEffect = null;
                LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
                boolean invalid$iv4 = $composer.changedInstance($animes) | $composer.changed($state$delegate) | $composer.changed($onAnimeClick);
                Object it$iv5 = $composer.rememberedValue();
                if (invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = (v6) -> {
                        return DesktopCalendarScreen$lambda$22$5$2$0$0(r0, r1, r2, r3, r4, r5, v6);
                    };
                    gridCells = gridCells;
                    modifierFillMaxSize$default = modifierFillMaxSize$default;
                    lazyGridState = lazyGridState;
                    paddingValues2 = paddingValues2;
                    z2 = false;
                    vertical2 = vertical2;
                    horizontal2 = horizontal2;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer.updateRememberedValue(value$iv5);
                    obj5 = value$iv5;
                } else {
                    obj5 = it$iv5;
                }
                LazyGridDslKt.LazyVerticalGrid(gridCells, modifierFillMaxSize$default, lazyGridState, paddingValues2, z2, vertical2, horizontal2, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj5, $composer, 1772592, 0, 1936);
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
    public static final void DesktopCalendarScreen$lambda$22$selectDay(MutableState<Integer> mutableState, MutableState<Integer> mutableState2, int number) {
        DesktopCalendarScreen$lambda$9(mutableState, number);
        mutableState2.setValue(null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DesktopCalendarScreen$lambda$22$moveInGrid(int focusedIndex, int columns, List<Anime> list, MutableState<Integer> mutableState, GridMove move) throws NoWhenBranchMatchedException {
        GenreGrid genreGrid = GenreGrid.INSTANCE;
        int target = GenreGrid.next(focusedIndex, move, columns, list.size());
        Anime it = (Anime) CollectionsKt.getOrNull(list, target);
        if (it == null) {
            return;
        }
        mutableState.setValue(Integer.valueOf(it.getId()));
    }

    private static final boolean DesktopCalendarScreen$lambda$22$handleDays(Function0<Unit> function0, List<Anime> list, CalendarViewModel $viewModel, Function0<Unit> function1, MutableState<Integer> mutableState, MutableState<Integer> mutableState2, MutableState<CalendarZone> mutableState3, Object event) {
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (DesktopCalendarScreen$lambda$8(mutableState) == 1) {
                function0.invoke();
                return true;
            }
            CalendarWeek calendarWeek = CalendarWeek.INSTANCE;
            DesktopCalendarScreen$lambda$22$selectDay(mutableState, mutableState2, CalendarWeek.step(DesktopCalendarScreen$lambda$8(mutableState), -1));
            return true;
        }
        if (!Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
            if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                if (!(!list.isEmpty())) {
                    return true;
                }
                mutableState3.setValue(CalendarZone.Grid);
                return true;
            }
            if (!Key.equals-impl0(j, Key.Companion.getF-EK5gGoQ())) {
                if (!Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
                    return m1055digitDayYhN2O0w(event, new DesktopCalendarScreenKt$DesktopCalendarScreen$5$handleDays$1(mutableState, mutableState2));
                }
                function1.invoke();
                return true;
            }
            $viewModel.toggleOnlyFollowed();
            return true;
        }
        CalendarWeek calendarWeek2 = CalendarWeek.INSTANCE;
        DesktopCalendarScreen$lambda$22$selectDay(mutableState, mutableState2, CalendarWeek.step(DesktopCalendarScreen$lambda$8(mutableState), 1));
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final boolean DesktopCalendarScreen$lambda$22$handleGrid(int focusedIndex, int columns, Function0<Unit> function0, CalendarViewModel $viewModel, List<Anime> list, MutableState<Integer> mutableState, MutableState<CalendarZone> mutableState2, MutableState<Integer> mutableState3, Function1<? super Anime, Unit> function1, Object event) throws NoWhenBranchMatchedException {
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            GenreGrid genreGrid = GenreGrid.INSTANCE;
            if (GenreGrid.isFirstColumn(focusedIndex, columns)) {
                function0.invoke();
                return true;
            }
            DesktopCalendarScreen$lambda$22$moveInGrid(focusedIndex, columns, list, mutableState, GridMove.Left);
            return true;
        }
        if (!Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
            if (!Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
                    if (focusedIndex >= columns) {
                        DesktopCalendarScreen$lambda$22$moveInGrid(focusedIndex, columns, list, mutableState, GridMove.Up);
                        return true;
                    }
                    mutableState2.setValue(CalendarZone.Days);
                    return true;
                }
                if (!Key.equals-impl0(j, Key.Companion.getMoveHome-EK5gGoQ())) {
                    if (!Key.equals-impl0(j, Key.Companion.getMoveEnd-EK5gGoQ())) {
                        if (!Key.equals-impl0(j, Key.Companion.getPageUp-EK5gGoQ())) {
                            if (!Key.equals-impl0(j, Key.Companion.getPageDown-EK5gGoQ())) {
                                if (Key.equals-impl0(j, Key.Companion.getF-EK5gGoQ())) {
                                    $viewModel.toggleOnlyFollowed();
                                    if (DesktopCalendarScreen$lambda$11(mutableState2) != CalendarZone.Grid) {
                                        return true;
                                    }
                                    mutableState2.setValue(CalendarZone.Days);
                                    return true;
                                }
                                if (!Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                                    if (!Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
                                        return m1055digitDayYhN2O0w(event, new DesktopCalendarScreenKt$DesktopCalendarScreen$5$handleGrid$2(mutableState3, mutableState));
                                    }
                                    mutableState2.setValue(CalendarZone.Days);
                                    return true;
                                }
                                Anime it = (Anime) CollectionsKt.getOrNull(list, focusedIndex);
                                if (it == null) {
                                    return true;
                                }
                                mutableState.setValue(Integer.valueOf(it.getId()));
                                function1.invoke(it);
                                return true;
                            }
                            CalendarWeek calendarWeek = CalendarWeek.INSTANCE;
                            DesktopCalendarScreen$lambda$22$selectDay(mutableState3, mutableState, CalendarWeek.step(DesktopCalendarScreen$lambda$8(mutableState3), 1));
                            return true;
                        }
                        CalendarWeek calendarWeek2 = CalendarWeek.INSTANCE;
                        DesktopCalendarScreen$lambda$22$selectDay(mutableState3, mutableState, CalendarWeek.step(DesktopCalendarScreen$lambda$8(mutableState3), -1));
                        return true;
                    }
                    DesktopCalendarScreen$lambda$22$moveInGrid(focusedIndex, columns, list, mutableState, GridMove.End);
                    return true;
                }
                DesktopCalendarScreen$lambda$22$moveInGrid(focusedIndex, columns, list, mutableState, GridMove.Home);
                return true;
            }
            DesktopCalendarScreen$lambda$22$moveInGrid(focusedIndex, columns, list, mutableState, GridMove.Down);
            return true;
        }
        DesktopCalendarScreen$lambda$22$moveInGrid(focusedIndex, columns, list, mutableState, GridMove.Right);
        return true;
    }

    private static final Unit DesktopCalendarScreen$lambda$22$5$1$0(MutableState $zone$delegate, MutableState $day$delegate, MutableState $focusedId$delegate, int it) {
        $zone$delegate.setValue(CalendarZone.Days);
        DesktopCalendarScreen$lambda$22$selectDay($day$delegate, $focusedId$delegate, it);
        return Unit.INSTANCE;
    }

    private static final Object DesktopCalendarScreen$lambda$22$5$2$0$0$0(List $animes, int it) {
        return Integer.valueOf(((Anime) $animes.get(it)).getId());
    }

    private static final Unit DesktopCalendarScreen$lambda$22$5$2$0$0(List $animes, State $state$delegate, MutableState $day$delegate, Function1 $onAnimeClick, MutableState $zone$delegate, MutableState $focusedId$delegate, LazyGridScope $this$LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter($this$LazyVerticalGrid, "$this$LazyVerticalGrid");
        LazyGridScope.items$default($this$LazyVerticalGrid, $animes.size(), (v1) -> {
            return DesktopCalendarScreen$lambda$22$5$2$0$0$0(r2, v1);
        }, (Function2) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-1116465943, true, (v6, v7, v8, v9) -> {
            return DesktopCalendarScreen$lambda$22$5$2$0$0$1(r7, r8, r9, r10, r11, r12, v6, v7, v8, v9);
        }), 12, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0199  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1116465943, startOffset = 8376, endOffset = 9583)
    @Composable
    private static final Unit DesktopCalendarScreen$lambda$22$5$2$0$0$1(List $animes, State $state$delegate, MutableState $day$delegate, Function1 $onAnimeClick, MutableState $zone$delegate, MutableState $focusedId$delegate, LazyGridItemScope $this$items, int index, Composer $composer, int $changed) {
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter($this$items, "$this$items");
        int $dirty = $changed;
        if (($changed & 48) == 0) {
            $dirty |= $composer.changed(index) ? 32 : 16;
        }
        if (!$composer.shouldExecute(($dirty & 145) != 144, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1116465943, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DesktopCalendarScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopCalendarScreen.kt:169)");
            }
            Anime anime = (Anime) $animes.get(index);
            CalendarEpisodeLabel release = DesktopCalendarScreen$lambda$0($state$delegate).episodeLabel(DesktopCalendarScreen$lambda$8($day$delegate), anime.getId());
            boolean followed = DesktopCalendarScreen$lambda$0($state$delegate).isFollowed(anime.getId());
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
            Modifier modifier$iv = Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 6);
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
            Anime anime2 = anime;
            if (DesktopCalendarScreen$lambda$11($zone$delegate) == CalendarZone.Grid) {
                int id = anime.getId();
                Integer numDesktopCalendarScreen$lambda$14 = DesktopCalendarScreen$lambda$14($focusedId$delegate);
                if (numDesktopCalendarScreen$lambda$14 != null && id == numDesktopCalendarScreen$lambda$14.intValue()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            boolean invalid$iv = $composer.changedInstance(anime);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return DesktopCalendarScreen$lambda$22$5$2$0$0$1$0$0$0(r0, r1, r2);
                };
                anime2 = anime2;
                z = z;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ResultCardKt.ResultCard(anime2, z, (Function0) obj, $onAnimeClick, null, $composer, Anime.$stable, 16);
            if (!followed) {
                $composer.startReplaceGroup(-41950289);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-42109815);
                TextKt.Text-Nvy7gAk("★ Siguiendo", (Modifier) null, ColorKt.Color(4294956367L), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597830, 0, 262058);
                $composer.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk(release.getText(), (Modifier) null, release.getReleased() ? ColorKt.Color(4286695300L) : ColorKt.Color(4290688203L), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24576, 0, 262122);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopCalendarScreen$lambda$22$5$2$0$0$1$0$0$0(Anime $anime, MutableState $zone$delegate, MutableState $focusedId$delegate) {
        $zone$delegate.setValue(CalendarZone.Grid);
        $focusedId$delegate.setValue(Integer.valueOf($anime.getId()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: digitDay-YhN2O0w, reason: not valid java name */
    private static final boolean m1055digitDayYhN2O0w(Object event, Function1<? super Integer, Unit> function1) {
        int i;
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j, Key.Companion.getOne-EK5gGoQ())) {
            i = 1;
        } else if (Key.equals-impl0(j, Key.Companion.getTwo-EK5gGoQ())) {
            i = 2;
        } else if (Key.equals-impl0(j, Key.Companion.getThree-EK5gGoQ())) {
            i = 3;
        } else if (Key.equals-impl0(j, Key.Companion.getFour-EK5gGoQ())) {
            i = 4;
        } else if (Key.equals-impl0(j, Key.Companion.getFive-EK5gGoQ())) {
            i = 5;
        } else if (Key.equals-impl0(j, Key.Companion.getSix-EK5gGoQ())) {
            i = 6;
        } else {
            if (!Key.equals-impl0(j, Key.Companion.getSeven-EK5gGoQ())) {
                return false;
            }
            i = 7;
        }
        int number = i;
        function1.invoke(Integer.valueOf(number));
        return true;
    }

    public static final /* synthetic */ LocalDate access$DesktopCalendarScreen$lambda$4(MutableState $previousToday$delegate) {
        return (LocalDate) ((State) $previousToday$delegate).getValue();
    }

    public static final /* synthetic */ boolean access$DesktopCalendarScreen$lambda$22$handleDays(Function0 leaveToRail, List animes, CalendarViewModel $viewModel, Function0 $onBack, MutableState day$delegate, MutableState focusedId$delegate, MutableState zone$delegate, Object event) {
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (DesktopCalendarScreen$lambda$8(day$delegate) == 1) {
                leaveToRail.invoke();
                return true;
            }
            CalendarWeek calendarWeek = CalendarWeek.INSTANCE;
            DesktopCalendarScreen$lambda$22$selectDay(day$delegate, focusedId$delegate, CalendarWeek.step(DesktopCalendarScreen$lambda$8(day$delegate), -1));
            return true;
        }
        if (!Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
            if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                if (!animes.isEmpty()) {
                    zone$delegate.setValue(CalendarZone.Grid);
                    return true;
                }
                return true;
            }
            if (!Key.equals-impl0(j, Key.Companion.getF-EK5gGoQ())) {
                if (!Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
                    return m1055digitDayYhN2O0w(event, new DesktopCalendarScreenKt$DesktopCalendarScreen$5$handleDays$1(day$delegate, focusedId$delegate));
                }
                $onBack.invoke();
                return true;
            }
            $viewModel.toggleOnlyFollowed();
            return true;
        }
        CalendarWeek calendarWeek2 = CalendarWeek.INSTANCE;
        DesktopCalendarScreen$lambda$22$selectDay(day$delegate, focusedId$delegate, CalendarWeek.step(DesktopCalendarScreen$lambda$8(day$delegate), 1));
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final /* synthetic */ boolean access$DesktopCalendarScreen$lambda$22$handleGrid(int focusedIndex, int columns, Function0 leaveToRail, CalendarViewModel $viewModel, List animes, MutableState focusedId$delegate, MutableState zone$delegate, MutableState day$delegate, Function1 $onAnimeClick, Object event) throws NoWhenBranchMatchedException {
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            GenreGrid genreGrid = GenreGrid.INSTANCE;
            if (GenreGrid.isFirstColumn(focusedIndex, columns)) {
                leaveToRail.invoke();
                return true;
            }
            DesktopCalendarScreen$lambda$22$moveInGrid(focusedIndex, columns, animes, focusedId$delegate, GridMove.Left);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
            DesktopCalendarScreen$lambda$22$moveInGrid(focusedIndex, columns, animes, focusedId$delegate, GridMove.Right);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
            DesktopCalendarScreen$lambda$22$moveInGrid(focusedIndex, columns, animes, focusedId$delegate, GridMove.Down);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
            if (focusedIndex < columns) {
                zone$delegate.setValue(CalendarZone.Days);
                return true;
            }
            DesktopCalendarScreen$lambda$22$moveInGrid(focusedIndex, columns, animes, focusedId$delegate, GridMove.Up);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getMoveHome-EK5gGoQ())) {
            DesktopCalendarScreen$lambda$22$moveInGrid(focusedIndex, columns, animes, focusedId$delegate, GridMove.Home);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getMoveEnd-EK5gGoQ())) {
            DesktopCalendarScreen$lambda$22$moveInGrid(focusedIndex, columns, animes, focusedId$delegate, GridMove.End);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getPageUp-EK5gGoQ())) {
            CalendarWeek calendarWeek = CalendarWeek.INSTANCE;
            DesktopCalendarScreen$lambda$22$selectDay(day$delegate, focusedId$delegate, CalendarWeek.step(DesktopCalendarScreen$lambda$8(day$delegate), -1));
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getPageDown-EK5gGoQ())) {
            CalendarWeek calendarWeek2 = CalendarWeek.INSTANCE;
            DesktopCalendarScreen$lambda$22$selectDay(day$delegate, focusedId$delegate, CalendarWeek.step(DesktopCalendarScreen$lambda$8(day$delegate), 1));
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getF-EK5gGoQ())) {
            $viewModel.toggleOnlyFollowed();
            if (DesktopCalendarScreen$lambda$11(zone$delegate) != CalendarZone.Grid) {
                return true;
            }
            zone$delegate.setValue(CalendarZone.Days);
            return true;
        }
        if (!Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
            if (!Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
                return m1055digitDayYhN2O0w(event, new DesktopCalendarScreenKt$DesktopCalendarScreen$5$handleGrid$2(day$delegate, focusedId$delegate));
            }
            zone$delegate.setValue(CalendarZone.Days);
            return true;
        }
        Anime anime = (Anime) CollectionsKt.getOrNull(animes, focusedIndex);
        if (anime == null) {
            return true;
        }
        focusedId$delegate.setValue(Integer.valueOf(anime.getId()));
        $onAnimeClick.invoke(anime);
        return true;
    }
}
