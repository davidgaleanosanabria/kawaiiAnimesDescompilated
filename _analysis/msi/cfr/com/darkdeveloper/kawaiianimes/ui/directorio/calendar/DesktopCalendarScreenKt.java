/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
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
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.lazy.grid.GridCells
 *  androidx.compose.foundation.lazy.grid.GridCells$Fixed
 *  androidx.compose.foundation.lazy.grid.LazyGridDslKt
 *  androidx.compose.foundation.lazy.grid.LazyGridItemScope
 *  androidx.compose.foundation.lazy.grid.LazyGridScope
 *  androidx.compose.foundation.lazy.grid.LazyGridState
 *  androidx.compose.foundation.lazy.grid.LazyGridStateKt
 *  androidx.compose.material3.ProgressIndicatorKt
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
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEventType
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.compose.ui.input.key.KeyInputModifierKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Density
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  androidx.lifecycle.compose.FlowExtKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Intrinsics$Kotlin
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.reflect.KFunction
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.foundation.BackgroundKt;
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
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.browse.GridRevealKt;
import com.darkdeveloper.kawaiianimes.ui.browse.ResultCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import com.darkdeveloper.kawaiianimes.ui.components.RailFocusKt;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarHeroKt;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarLogicKt;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarUiState;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarViewModel;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarWeek;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarZone;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.SavedCalendar;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreGrid;
import com.darkdeveloper.kawaiianimes.ui.genres.GridMove;
import java.lang.invoke.LambdaMetafactory;
import java.time.LocalDate;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001aQ\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0001b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\u000b\u001a+\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\u0003H\u0002\u00a2\u0006\u0004\b\u0016\u0010\u0017\u00a8\u0006\u0018\u00b2\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u0084\u0002\u00b2\u0006\u0012\u0010\u001b\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001cX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u001e\u001a\u00020\u0015X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u008e\u0002\u00b2\u0006\f\u0010!\u001a\u0004\u0018\u00010\u0015X\u008a\u008e\u0002"}, d2={"DesktopCalendarScreen", "", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "digitDay", "", "event", "Landroidx/compose/ui/input/key/KeyEvent;", "select", "", "digitDay-YhN2O0w", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Z", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarUiState;", "previousToday", "Ljava/time/LocalDate;", "kotlin.jvm.PlatformType", "day", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarZone;", "focusedId"})
@SourceDebugExtension(value={"SMAP\nDesktopCalendarScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCalendarScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/DesktopCalendarScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 11 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 12 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,210:1\n1047#2,6:211\n1047#2,6:217\n1047#2,6:223\n1047#2,6:229\n1047#2,6:235\n1047#2,6:241\n1047#2,6:247\n1047#2,3:254\n1050#2,3:263\n1047#2,6:273\n1047#2,6:279\n1047#2,6:285\n1047#2,6:291\n1047#2,6:345\n1047#2,6:357\n1047#2,6:363\n1047#2,6:401\n1047#2,6:407\n1047#2,6:449\n75#3:253\n75#3:355\n610#4:257\n559#4:258\n1425#5,4:259\n363#5,7:266\n1#6:297\n85#7:298\n85#7:299\n117#7,2:300\n85#7:302\n117#7,2:303\n85#7:305\n117#7,2:306\n85#7:308\n117#7,2:309\n142#8:311\n142#8:356\n154#8:445\n154#8:446\n154#8:447\n142#8:448\n87#9:312\n83#9,10:313\n94#9:354\n87#9:369\n84#9,9:370\n94#9:462\n81#10,6:323\n88#10,6:338\n96#10:353\n81#10,6:379\n88#10,6:394\n81#10,6:423\n88#10,6:438\n96#10:457\n96#10:461\n402#11,9:329\n411#11:344\n412#11,2:351\n402#11,9:385\n411#11:400\n402#11,9:429\n411#11:444\n412#11,2:455\n412#11,2:459\n70#12:413\n67#12,9:414\n77#12:458\n*S KotlinDebug\n*F\n+ 1 DesktopCalendarScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/DesktopCalendarScreenKt\n*L\n53#1:211,6\n54#1:217,6\n55#1:223,6\n56#1:229,6\n57#1:235,6\n58#1:241,6\n59#1:247,6\n64#1:254,3\n64#1:263,3\n67#1:273,6\n72#1:279,6\n75#1:285,6\n76#1:291,6\n177#1:345,6\n82#1:357,6\n133#1:363,6\n145#1:401,6\n146#1:407,6\n168#1:449,6\n60#1:253\n80#1:355\n64#1:257\n64#1:258\n64#1:259,4\n65#1:266,7\n52#1:298\n55#1:299\n55#1:300,2\n57#1:302\n57#1:303,2\n58#1:305\n58#1:306,2\n59#1:308\n59#1:309,2\n173#1:311\n80#1:356\n164#1:445\n165#1:446\n166#1:447\n166#1:448\n173#1:312\n173#1:313,10\n173#1:354\n129#1:369\n129#1:370,9\n129#1:462\n173#1:323,6\n173#1:338,6\n173#1:353\n129#1:379,6\n129#1:394,6\n152#1:423,6\n152#1:438,6\n152#1:457\n129#1:461\n173#1:329,9\n173#1:344\n173#1:351,2\n129#1:385,9\n129#1:400\n152#1:429,9\n152#1:444\n152#1:455,2\n129#1:459,2\n152#1:413\n152#1:414,9\n152#1:458\n*E\n"})
public final class DesktopCalendarScreenKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=601755344, startOffset=2135, endOffset=9655)
    public static final void DesktopCalendarScreen(Function1<? super Anime, Unit> onAnimeClick, Function0<Unit> onBack, Modifier modifier, CalendarViewModel viewModel, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(onAnimeClick, (String)"onAnimeClick");
        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
        Intrinsics.checkNotNullParameter((Object)modifier, (String)"modifier");
        Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
        $composer = $composer.startRestartGroup(601755344);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changedInstance(onAnimeClick) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onBack) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed((Object)modifier) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= (($changed & 0x1000) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            Object object;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            int n;
            Object $this$indexOfFirst$iv;
            Map counts;
            Object it$iv;
            Map $this$cache$iv;
            List animes;
            LazyGridState gridState;
            Function0 leaveToRail;
            MutableState focusedId$delegate;
            MutableState zone$delegate;
            MutableState day$delegate;
            List week;
            MutableState previousToday$delegate;
            LocalDate today;
            Object object6;
            State state$delegate;
            block40: {
                Map map2;
                Object it;
                Object it$iv$iv;
                void this_$iv;
                Map<Integer, List<Anime>> map3;
                Map<Integer, List<Anime>> map4;
                Object object7;
                Object value$iv;
                Object object8;
                MutableState mutableState;
                Object object9;
                LocalDate localDate;
                Object object10;
                Object value$iv2;
                Composer $this$cache$iv2;
                Object object11;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)601755344, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DesktopCalendarScreen (DesktopCalendarScreen.kt:50)");
                }
                state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), null, null, null, (Composer)$composer, (int)0, (int)7);
                Composer $this$cache$iv222 = $composer;
                Object it$iv2 = $this$cache$iv222.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    SavedCalendar value$iv3 = CalendarLogicKt.getDefaultCalendarMemory().get();
                    $this$cache$iv222.updateRememberedValue((Object)value$iv3);
                    object11 = value$iv3;
                } else {
                    object11 = it$iv2;
                }
                object6 = (SavedCalendar)object11;
                SavedCalendar saved = object6;
                long $this$cache$iv222 = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$0((State<CalendarUiState>)state$delegate).getUtcEpochDay();
                it$iv2 = $composer;
                boolean invalid$iv = $composer.changed($this$cache$iv222);
                Object it$iv3 = $this$cache$iv2.rememberedValue();
                if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                    value$iv2 = LocalDate.ofEpochDay(DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$0((State<CalendarUiState>)state$delegate).getUtcEpochDay());
                    $this$cache$iv2.updateRememberedValue(value$iv2);
                    object10 = value$iv2;
                } else {
                    object10 = it$iv3;
                }
                today = localDate = (LocalDate)object10;
                Object $this$cache$iv3 = $composer;
                Object it$iv4 = $this$cache$iv3.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    MutableState value$iv4 = SnapshotStateKt.mutableStateOf$default((Object)today, null, (int)2, null);
                    $this$cache$iv3.updateRememberedValue((Object)value$iv4);
                    object9 = value$iv4;
                } else {
                    object9 = it$iv4;
                }
                previousToday$delegate = mutableState = (MutableState)object9;
                $this$cache$iv2 = $composer;
                invalid$iv = $composer.changed((Object)today);
                it$iv3 = $this$cache$iv2.rememberedValue();
                if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                    Intrinsics.checkNotNull((Object)today);
                    value$iv2 = CalendarWeek.days(today);
                    $this$cache$iv2.updateRememberedValue(value$iv2);
                    object8 = value$iv2;
                } else {
                    object8 = it$iv3;
                }
                $this$cache$iv3 = (List)object8;
                week = $this$cache$iv3;
                Composer $this$cache$iv4 = $composer;
                Object it$iv5 = $this$cache$iv4.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    int n2;
                    SavedCalendar savedCalendar = saved;
                    if (savedCalendar != null) {
                        n2 = savedCalendar.getDay();
                    } else {
                        Intrinsics.checkNotNull((Object)today);
                        n2 = CalendarWeek.todayNumber(today);
                    }
                    value$iv = SnapshotStateKt.mutableStateOf$default((Object)n2, null, (int)2, null);
                    $this$cache$iv4.updateRememberedValue(value$iv);
                    object7 = value$iv;
                } else {
                    object7 = it$iv5;
                }
                $this$cache$iv2 = (MutableState)object7;
                day$delegate = $this$cache$iv2;
                Composer $this$cache$iv5 = $composer;
                Map<Integer, List<Anime>> it$iv6 = $this$cache$iv5.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object object12 = saved;
                    if (object12 == null || (object12 = object12.getZone()) == null) {
                        object12 = CalendarZone.Days;
                    }
                    value$iv = SnapshotStateKt.mutableStateOf$default((Object)object12, null, (int)2, null);
                    $this$cache$iv5.updateRememberedValue(value$iv);
                    map4 = value$iv;
                } else {
                    map4 = it$iv6;
                }
                $this$cache$iv4 = (MutableState)map4;
                zone$delegate = $this$cache$iv4;
                Composer $this$cache$iv6 = $composer;
                Map<Integer, List<Anime>> it$iv7 = $this$cache$iv6.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    SavedCalendar savedCalendar = saved;
                    MutableState value$iv5 = SnapshotStateKt.mutableStateOf$default((Object)(savedCalendar != null ? savedCalendar.getFocusId() : null), null, (int)2, null);
                    $this$cache$iv6.updateRememberedValue((Object)value$iv5);
                    map3 = value$iv5;
                } else {
                    map3 = it$iv7;
                }
                $this$cache$iv5 = (MutableState)map3;
                focusedId$delegate = $this$cache$iv5;
                $this$cache$iv6 = (CompositionLocal)RailFocusKt.getLocalFocusNavigationRail();
                it$iv5 = $composer;
                value$iv = it$iv5.consume((CompositionLocal)this_$iv);
                leaveToRail = (Function0)value$iv;
                gridState = LazyGridStateKt.rememberLazyGridState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
                List list = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$0((State<CalendarUiState>)state$delegate).getVisibleDayMap().get(DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8((MutableState<Integer>)day$delegate));
                if (list == null) {
                    list = CollectionsKt.emptyList();
                }
                animes = list;
                it$iv7 = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$0((State<CalendarUiState>)state$delegate).getVisibleDayMap();
                value$iv = $composer;
                boolean invalid$iv2 = $composer.changed(it$iv7);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                    Iterator $this$associateByTo$iv$iv$iv;
                    Iterable $this$mapValuesTo$iv$iv;
                    Map<Integer, List<Anime>> $this$mapValues$iv;
                    it$iv6 = $this$mapValues$iv = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$0((State<CalendarUiState>)state$delegate).getVisibleDayMap();
                    Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
                    $this$mapValuesTo$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
                    Map destination$iv$iv$iv = destination$iv$iv;
                    $this$associateByTo$iv$iv$iv = $this$associateByTo$iv$iv$iv.iterator();
                    while ($this$associateByTo$iv$iv$iv.hasNext()) {
                        Object element$iv$iv$iv = $this$associateByTo$iv$iv$iv.next();
                        it$iv = (Map.Entry)element$iv$iv$iv;
                        Map map5 = destination$iv$iv$iv;
                        element$iv$iv$iv = (Map.Entry)element$iv$iv$iv;
                        it$iv$iv = it$iv$iv.getKey();
                        it = ((List)it.getValue()).size();
                        map5.put(it$iv$iv, it);
                    }
                    Map value$iv6 = destination$iv$iv$iv;
                    $this$cache$iv.updateRememberedValue(value$iv6);
                    map2 = value$iv6;
                } else {
                    map2 = it$iv$iv;
                }
                counts = $this$cache$iv = (Map)map2;
                $this$indexOfFirst$iv = animes;
                int index$iv = 0;
                it = $this$indexOfFirst$iv.iterator();
                while (it.hasNext()) {
                    it$iv$iv = it.next();
                    $this$indexOfFirst$iv = (Anime)it$iv$iv;
                    Integer n3 = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$14((MutableState<Integer>)focusedId$delegate);
                    if (n3 != null && ((Anime)$this$indexOfFirst$iv).getId() == n3.intValue()) {
                        n = index$iv;
                        break block40;
                    }
                    ++index$iv;
                }
                n = -1;
            }
            int focusedIndex = RangesKt.coerceAtLeast((int)n, (int)0);
            LocalDate localDate = today;
            $this$indexOfFirst$iv = $composer;
            boolean invalid$iv = $composer.changedInstance((Object)today);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                localDate = invalid$iv = localDate;
                Function2 value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(today, (MutableState<LocalDate>)previousToday$delegate, (MutableState<Integer>)day$delegate, null){
                    private int label;
                    private /* synthetic */ LocalDate $today;
                    private /* synthetic */ MutableState<LocalDate> $previousToday$delegate;
                    private /* synthetic */ MutableState<Integer> $day$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$today = var1_1;
                        this.$previousToday$delegate = var2_2;
                        this.$day$delegate = var3_3;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        if (!Intrinsics.areEqual((Object)this.$today, (Object)DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$4(this.$previousToday$delegate)) && DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$8(this.$day$delegate) == DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$4(this.$previousToday$delegate).getDayOfWeek().getValue()) {
                            DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$9(this.$day$delegate, this.$today.getDayOfWeek().getValue());
                        }
                        DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$5(this.$previousToday$delegate, this.$today);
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
                $this$cache$iv.updateRememberedValue(value$iv);
                object5 = value$iv;
            } else {
                object5 = it$iv;
            }
            $this$cache$iv = (Function2)object5;
            EffectsKt.LaunchedEffect((Object)localDate, (Function2)$this$cache$iv, (Composer)$composer, (int)0);
            Integer n4 = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8((MutableState<Integer>)day$delegate);
            Object object13 = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$0((State<CalendarUiState>)state$delegate).getVisibleDayMap().get(DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8((MutableState<Integer>)day$delegate));
            $this$cache$iv = $composer;
            invalid$iv3 = $composer.changedInstance((Object)animes);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv3 || it$iv == Composer.Companion.getEmpty()) {
                object6 = object13;
                Integer invalid$iv3 = n4;
                object4 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((List<Anime>)animes, (MutableState<Integer>)focusedId$delegate, null){
                    private int label;
                    private /* synthetic */ List<Anime> $animes;
                    private /* synthetic */ MutableState<Integer> $focusedId$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$animes = var1_1;
                        this.$focusedId$delegate = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)$result);
                        if (!((Collection)this.$animes).isEmpty()) {
                            boolean bl;
                            void $this$none$iv;
                            $result = this.$animes;
                            MutableState<Integer> mutableState = this.$focusedId$delegate;
                            if (!($this$none$iv instanceof Collection) || !((Collection)$this$none$iv).isEmpty()) {
                                Iterator<T> iterator;
                                iterator = iterator.iterator();
                                while (iterator.hasNext()) {
                                    Object object = iterator.next();
                                    object = (Anime)object;
                                    Integer n = DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$14(mutableState);
                                    if (!(n != null && ((Anime)object).getId() == n.intValue())) continue;
                                    bl = false;
                                    break;
                                }
                            } else {
                                bl = true;
                            }
                            if (bl) {
                                DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$15(this.$focusedId$delegate, Boxing.boxInt((int)((Anime)CollectionsKt.first(this.$animes)).getId()));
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
                n4 = invalid$iv3;
                object13 = object6;
                Function2 value$iv = object4;
                $this$cache$iv.updateRememberedValue(value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv;
            }
            $this$cache$iv = (Function2)object3;
            EffectsKt.LaunchedEffect((Object)n4, object13, (Function2)$this$cache$iv, (Composer)$composer, (int)0);
            Integer n5 = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8((MutableState<Integer>)day$delegate);
            Object object14 = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$11((MutableState<CalendarZone>)zone$delegate);
            Integer n6 = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$14((MutableState<Integer>)focusedId$delegate);
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                object4 = n6;
                object6 = object14;
                Object value$iv = n5;
                it$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((MutableState<Integer>)day$delegate, (MutableState<CalendarZone>)zone$delegate, (MutableState<Integer>)focusedId$delegate, null){
                    private int label;
                    private /* synthetic */ MutableState<Integer> $day$delegate;
                    private /* synthetic */ MutableState<CalendarZone> $zone$delegate;
                    private /* synthetic */ MutableState<Integer> $focusedId$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$day$delegate = var1_1;
                        this.$zone$delegate = var2_2;
                        this.$focusedId$delegate = var3_3;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        CalendarLogicKt.getDefaultCalendarMemory().put(DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$8(this.$day$delegate), DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$11(this.$zone$delegate), DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$14(this.$focusedId$delegate));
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
                n5 = value$iv;
                object14 = object6;
                n6 = object4;
                value$iv = it$iv;
                $this$cache$iv.updateRememberedValue(value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            $this$cache$iv = (Function2)object2;
            EffectsKt.LaunchedEffect((Object)n5, (Object)object14, (Object)n6, (Function2)$this$cache$iv, (Composer)$composer, (int)0);
            Integer n7 = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8((MutableState<Integer>)day$delegate);
            $this$cache$iv = $composer;
            boolean invalid$iv4 = $composer.changed((Object)gridState);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv4 || it$iv == Composer.Companion.getEmpty()) {
                n7 = invalid$iv4 = n7;
                Function2 value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(gridState, null){
                    private int label;
                    private /* synthetic */ LazyGridState $gridState;
                    {
                        void var2_2;
                        void var1_1;
                        this.$gridState = var1_1;
                        super(2, (Continuation)var2_2);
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
                                if (LazyGridState.scrollToItem$default((LazyGridState)this.$gridState, (int)0, (int)0, (Continuation)((Continuation)this), (int)2, null) != object) return Unit.INSTANCE;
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
                $this$cache$iv.updateRememberedValue(value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Function2 function2 = (Function2)object;
            EffectsKt.LaunchedEffect((Object)n7, (Function2)function2, (Composer)$composer, (int)0);
            BoxWithConstraintsKt.BoxWithConstraints((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (long)ColorKt.Color((long)4278782220L), null, (int)2, null), null, (boolean)false, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-2002756314, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22(animes, gridState, focusedIndex, leaveToRail, viewModel, onBack, onAnimeClick, focusedId$delegate, zone$delegate, day$delegate, week, counts, state$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)3072, (int)6);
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
            Function1<? super Anime, Unit> function1;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$23(function1, (Function0)var1_1, (Modifier)var2_2, (CalendarViewModel)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean digitDay-YhN2O0w(Object event, Function1<? super Integer, Unit> select) {
        void var0_1;
        void var1_2;
        int n;
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getOne-EK5gGoQ())) {
            n = 1;
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getTwo-EK5gGoQ())) {
            n = 2;
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getThree-EK5gGoQ())) {
            n = 3;
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getFour-EK5gGoQ())) {
            n = 4;
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getFive-EK5gGoQ())) {
            n = 5;
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getSix-EK5gGoQ())) {
            n = 6;
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getSeven-EK5gGoQ())) {
            n = 7;
        } else {
            return false;
        }
        int number = n;
        var1_2.invoke((Object)((int)var0_1));
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopCalendarScreen$lambda$22$selectDay(MutableState<Integer> day$delegate, MutableState<Integer> focusedId$delegate, int number) {
        void var1_1;
        void var2_2;
        DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$9(day$delegate, (int)var2_2);
        DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$15((MutableState<Integer>)var1_1, null);
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopCalendarScreen$lambda$22$moveInGrid(int focusedIndex, int columns, List<Anime> animes, MutableState<Integer> focusedId$delegate, GridMove move2) {
        void var2_3;
        void var1_2;
        int target = GenreGrid.next(focusedIndex, move2, (int)var1_2, animes.size());
        Anime anime = (Anime)CollectionsKt.getOrNull((List)var2_3, (int)target);
        if (anime != null) {
            void var0_1;
            void var3_4;
            Anime it = anime;
            DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$15((MutableState<Integer>)var3_4, var0_1.getId());
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean DesktopCalendarScreen$lambda$22$handleDays(Function0<Unit> leaveToRail, List<Anime> animes, CalendarViewModel $viewModel, Function0<Unit> $onBack, MutableState<Integer> day$delegate, MutableState<Integer> focusedId$delegate, MutableState<CalendarZone> zone$delegate, Object event) {
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8(day$delegate) == 1) {
                Function0<Unit> function0;
                function0.invoke();
            } else {
                DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$selectDay(day$delegate, focusedId$delegate, CalendarWeek.step(DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8(day$delegate), -1));
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
            DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$selectDay(day$delegate, focusedId$delegate, CalendarWeek.step(DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8(day$delegate), 1));
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
            void var1_1;
            if (!((Collection)var1_1).isEmpty()) {
                DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$12(zone$delegate, CalendarZone.Grid);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getF-EK5gGoQ())) {
            void var2_2;
            var2_2.toggleOnlyFollowed();
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
            void var3_3;
            var3_3.invoke();
        } else {
            return DesktopCalendarScreenKt.digitDay-YhN2O0w(event, (Function1<? super Integer, Unit>)((Function1)new Function1<Integer, Unit>(day$delegate, focusedId$delegate){
                private /* synthetic */ MutableState<Integer> $day$delegate;
                private /* synthetic */ MutableState<Integer> $focusedId$delegate;
                {
                    void var2_2;
                    void var1_1;
                    this.$day$delegate = var1_1;
                    this.$focusedId$delegate = var2_2;
                    super(1, Intrinsics.Kotlin.class, "selectDay", "DesktopCalendarScreen$lambda$22$selectDay(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;I)V", 0);
                }

                /*
                 * WARNING - void declaration
                 */
                private void invoke(int p0) {
                    void var1_1;
                    DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$22$selectDay(this.$day$delegate, this.$focusedId$delegate, (int)var1_1);
                }
            }));
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean DesktopCalendarScreen$lambda$22$handleGrid(int focusedIndex, int columns, Function0<Unit> leaveToRail, CalendarViewModel $viewModel, List<Anime> animes, MutableState<Integer> focusedId$delegate, MutableState<CalendarZone> zone$delegate, MutableState<Integer> day$delegate, Function1<? super Anime, Unit> $onAnimeClick, Object event) {
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (GenreGrid.isFirstColumn(focusedIndex, columns)) {
                void var2_3;
                var2_3.invoke();
            } else {
                DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$moveInGrid(focusedIndex, columns, animes, focusedId$delegate, GridMove.Left);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
            DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$moveInGrid(focusedIndex, columns, animes, focusedId$delegate, GridMove.Right);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$moveInGrid(focusedIndex, columns, animes, focusedId$delegate, GridMove.Down);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            if (focusedIndex < columns) {
                DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$12(zone$delegate, CalendarZone.Days);
            } else {
                DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$moveInGrid(focusedIndex, columns, animes, focusedId$delegate, GridMove.Up);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveHome-EK5gGoQ())) {
            DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$moveInGrid(focusedIndex, columns, animes, focusedId$delegate, GridMove.Home);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveEnd-EK5gGoQ())) {
            void var1_2;
            DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$moveInGrid(focusedIndex, (int)var1_2, animes, focusedId$delegate, GridMove.End);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getPageUp-EK5gGoQ())) {
            DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$selectDay(day$delegate, focusedId$delegate, CalendarWeek.step(DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8(day$delegate), -1));
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getPageDown-EK5gGoQ())) {
            DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$selectDay(day$delegate, focusedId$delegate, CalendarWeek.step(DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8(day$delegate), 1));
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getF-EK5gGoQ())) {
            void var3_4;
            var3_4.toggleOnlyFollowed();
            if (DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$11(zone$delegate) == CalendarZone.Grid) {
                DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$12(zone$delegate, CalendarZone.Days);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
            Anime anime = (Anime)CollectionsKt.getOrNull(animes, (int)focusedIndex);
            if (anime != null) {
                void var0_1;
                Anime it = anime;
                DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$15(focusedId$delegate, it.getId());
                $onAnimeClick.invoke((Object)var0_1);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
            DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$12(zone$delegate, CalendarZone.Days);
        } else {
            return DesktopCalendarScreenKt.digitDay-YhN2O0w(event, (Function1<? super Integer, Unit>)((Function1)new Function1<Integer, Unit>(day$delegate, focusedId$delegate){
                private /* synthetic */ MutableState<Integer> $day$delegate;
                private /* synthetic */ MutableState<Integer> $focusedId$delegate;
                {
                    void var2_2;
                    void var1_1;
                    this.$day$delegate = var1_1;
                    this.$focusedId$delegate = var2_2;
                    super(1, Intrinsics.Kotlin.class, "selectDay", "DesktopCalendarScreen$lambda$22$selectDay(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;I)V", 0);
                }

                /*
                 * WARNING - void declaration
                 */
                private void invoke(int p0) {
                    void var1_1;
                    DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$22$selectDay(this.$day$delegate, this.$focusedId$delegate, (int)var1_1);
                }
            }));
        }
        return true;
    }

    private static final CalendarUiState DesktopCalendarScreen$lambda$0(State<CalendarUiState> $state$delegate) {
        State<CalendarUiState> state2 = $state$delegate;
        return (CalendarUiState)state2.getValue();
    }

    private static final LocalDate DesktopCalendarScreen$lambda$4(MutableState<LocalDate> $previousToday$delegate) {
        State state2 = (State)$previousToday$delegate;
        return (LocalDate)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopCalendarScreen$lambda$5(MutableState<LocalDate> $previousToday$delegate, LocalDate localDate) {
        void var1_1;
        MutableState<LocalDate> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final int DesktopCalendarScreen$lambda$8(MutableState<Integer> $day$delegate) {
        State state2 = (State)$day$delegate;
        return ((Number)state2.getValue()).intValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopCalendarScreen$lambda$9(MutableState<Integer> $day$delegate, int n) {
        void var1_2;
        MutableState<Integer> mutableState;
        Integer value$iv = n;
        mutableState.setValue((Object)var1_2);
    }

    private static final CalendarZone DesktopCalendarScreen$lambda$11(MutableState<CalendarZone> $zone$delegate) {
        State state2 = (State)$zone$delegate;
        return (CalendarZone)((Object)state2.getValue());
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopCalendarScreen$lambda$12(MutableState<CalendarZone> $zone$delegate, CalendarZone calendarZone) {
        void var1_1;
        MutableState<CalendarZone> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final Integer DesktopCalendarScreen$lambda$14(MutableState<Integer> $focusedId$delegate) {
        State state2 = (State)$focusedId$delegate;
        return (Integer)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopCalendarScreen$lambda$15(MutableState<Integer> $focusedId$delegate, Integer n) {
        void var1_1;
        MutableState<Integer> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopCalendarScreen$lambda$22$5$1$0(MutableState $zone$delegate, MutableState $day$delegate, MutableState $focusedId$delegate, int it) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$12((MutableState<CalendarZone>)$zone$delegate, CalendarZone.Days);
        DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$selectDay((MutableState<Integer>)var1_1, (MutableState<Integer>)var2_2, (int)var3_3);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object DesktopCalendarScreen$lambda$22$5$2$0$0$0(List $animes, int it) {
        void var1_1;
        return ((Anime)$animes.get((int)var1_1)).getId();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopCalendarScreen$lambda$22$5$2$0$0$1$0$0$0(Anime $anime, MutableState $zone$delegate, MutableState $focusedId$delegate) {
        Anime anime;
        void var2_2;
        DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$12((MutableState<CalendarZone>)$zone$delegate, CalendarZone.Grid);
        DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$15((MutableState<Integer>)var2_2, anime.getId());
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1116465943, startOffset=8376, endOffset=9583)
    private static final Unit DesktopCalendarScreen$lambda$22$5$2$0$0$1(List $animes, State $state$delegate, MutableState $day$delegate, Function1 $onAnimeClick, MutableState $zone$delegate, MutableState $focusedId$delegate, LazyGridItemScope $this$items, int index, Composer $composer, int $changed) {
        block13: {
            block12: {
                Intrinsics.checkNotNullParameter((Object)$this$items, (String)"$this$items");
                $dirty = $changed;
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(index) != false ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 145) != 144, $dirty & 1)) break block12;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)-1116465943, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DesktopCalendarScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopCalendarScreen.kt:169)");
                }
                anime = (Anime)$animes.get(index);
                release = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$0((State<CalendarUiState>)$state$delegate).episodeLabel(DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8((MutableState<Integer>)$day$delegate), anime.getId());
                followed = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$0((State<CalendarUiState>)$state$delegate).isFollowed(anime.getId());
                index = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)4.0f));
                $composer$iv = $composer;
                modifier$iv = (Modifier)Modifier.Companion;
                horizontalAlignment$iv = Alignment.Companion.getStart();
                measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
                $composer$iv$iv = $composer$iv;
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                var11_17 = ComposeUiNode.Companion.getConstructor();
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
                (ColumnScope)ColumnScopeInstance.INSTANCE;
                v0 = anime;
                if (DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$11((MutableState<CalendarZone>)$zone$delegate) != CalendarZone.Grid) ** GOTO lbl-1000
                v1 = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$14((MutableState<Integer>)$focusedId$delegate);
                if (v1 != null && anime.getId() == v1.intValue()) {
                    v2 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v2 = false;
                }
                measurePolicy$iv$iv = $composer;
                invalid$iv = $composer.changedInstance((Object)anime);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var9_15 = v2;
                    it$iv = v0;
                    anime = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, DesktopCalendarScreen$lambda$22$5$2$0$0$1$0$0$0(com.darkdeveloper.kawaiianimes.domain.model.Anime androidx.compose.runtime.MutableState androidx.compose.runtime.MutableState ), ()Lkotlin/Unit;)((Anime)anime, (MutableState)$zone$delegate, (MutableState)$focusedId$delegate);
                    v0 = it$iv;
                    v2 = var9_15;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v3 = var0;
                } else {
                    v3 = it$iv;
                }
                var0 = (Function0)v3;
                ResultCardKt.ResultCard((Anime)v0, v2, (Function0<Unit>)var0, (Function1<? super Anime, Unit>)var3_4, null, (Composer)$composer, Anime.$stable, 16);
                if (var1_2 != false) {
                    $composer.startReplaceGroup(-42109815);
                    TextKt.Text-Nvy7gAk((String)"\u2605 Siguiendo", null, (long)ColorKt.Color((long)4294956367L), null, (long)TextUnitKt.getSp((int)11), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0x186186, (int)0, (int)262058);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-41950289);
                    $composer.endReplaceGroup();
                }
                TextKt.Text-Nvy7gAk((String)release.getText(), null, (long)(var2_3.getReleased() != false ? ColorKt.Color((long)4286695300L) : ColorKt.Color((long)4290688203L)), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)24576, (int)0, (int)262122);
                $composer$iv$iv$iv.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block13;
            }
            var8_12.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopCalendarScreen$lambda$22$5$2$0$0(List $animes, State $state$delegate, MutableState $day$delegate, Function1 $onAnimeClick, MutableState $zone$delegate, MutableState $focusedId$delegate, LazyGridScope $this$LazyVerticalGrid) {
        void var3_3;
        void var2_2;
        void var1_1;
        List list;
        Intrinsics.checkNotNullParameter((Object)$this$LazyVerticalGrid, (String)"$this$LazyVerticalGrid");
        LazyGridScope.items$default((LazyGridScope)$this$LazyVerticalGrid, (int)$animes.size(), arg_0 -> DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$5$2$0$0$0($animes, arg_0), null, null, (Function4)((Function4)ComposableLambdaKt.composableLambdaInstance((int)-1116465943, (boolean)true, (arg_0, arg_1, arg_2, arg_3) -> DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$5$2$0$0$1(list, (State)var1_1, (MutableState)var2_2, (Function1)var3_3, $zone$delegate, $focusedId$delegate, arg_0, arg_1, arg_2, arg_3))), (int)12, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2002756314, startOffset=3745, endOffset=9653)
    private static final Unit DesktopCalendarScreen$lambda$22(List $animes, LazyGridState $gridState, int $focusedIndex, Function0 $leaveToRail, CalendarViewModel $viewModel, Function0 $onBack, Function1 $onAnimeClick, MutableState $focusedId$delegate, MutableState $zone$delegate, MutableState $day$delegate, List $week, Map $counts, State $state$delegate, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$BoxWithConstraints, (String)"$this$BoxWithConstraints");
        int $dirty2 = $changed2;
        if (($changed2 & 6) == 0) {
            $dirty2 |= $composer.changed((Object)$this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x13) != 18, $dirty2 & 1)) {
            void var2_3;
            void var3_4;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Object object;
            Object object2;
            List list;
            Alignment $this$cache$iv;
            void $composer2;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            Object object3;
            Object object4;
            Integer n;
            Composer $this$cache$iv2;
            void this_$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-2002756314, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DesktopCalendarScreen.<anonymous> (DesktopCalendarScreen.kt:78)");
            }
            int columns = GenreGrid.columnsFor($this$BoxWithConstraints.getMaxWidth-D9Ej5fM() - 72.0f, 170.0f, 18.0f, 9);
            CompositionLocal $changed2 = (CompositionLocal)CompositionLocalsKt.getLocalDensity();
            Composer $dirty2 = $composer;
            Object object5 = $dirty2.consume((CompositionLocal)this_$iv);
            $dirty2 = (Density)object5;
            int revealMargin = $dirty2.roundToPx-0680j_4(Dp.constructor-impl((float)28.0f));
            Integer n2 = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$14((MutableState<Integer>)$focusedId$delegate);
            Integer n3 = columns;
            CalendarZone calendarZone = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$11((MutableState<CalendarZone>)$zone$delegate);
            $dirty2 = $composer;
            boolean invalid$iv = $composer.changedInstance((Object)$animes) | $composer.changed((Object)$gridState) | $composer.changed($focusedIndex) | $composer.changed(columns) | $composer.changed(revealMargin);
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                CalendarZone calendarZone2 = calendarZone;
                Integer n4 = n3;
                n = n2;
                Function2 function2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((List<Anime>)$animes, $gridState, $focusedIndex, columns, revealMargin, (MutableState<CalendarZone>)$zone$delegate, null){
                    private int label;
                    private /* synthetic */ List<Anime> $animes;
                    private /* synthetic */ LazyGridState $gridState;
                    private /* synthetic */ int $focusedIndex;
                    private /* synthetic */ int $columns;
                    private /* synthetic */ int $revealMargin;
                    private /* synthetic */ MutableState<CalendarZone> $zone$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$animes = var1_1;
                        this.$gridState = var2_2;
                        this.$focusedIndex = var3_3;
                        this.$columns = $columns;
                        this.$revealMargin = $revealMargin;
                        this.$zone$delegate = $zone$delegate;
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
                                if (DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$11(this.$zone$delegate) != CalendarZone.Grid || !(!((Collection)this.$animes).isEmpty())) return Unit.INSTANCE;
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
                n3 = n4;
                calendarZone = calendarZone2;
                Function2 value$iv = function2;
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv;
            }
            Function2 value$iv = (Function2)object4;
            EffectsKt.LaunchedEffect((Object)n2, (Object)n3, (Object)((Object)calendarZone), (Function2)value$iv, (Composer)$composer, (int)0);
            Object object6 = KeyboardFocusGuardKt.keyboardFocusGuard(SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), null, false, $composer, 6, 3);
            $this$cache$iv2 = $composer;
            invalid$iv = $composer.changed((Object)$leaveToRail) | $composer.changedInstance((Object)$animes) | $composer.changedInstance((Object)$viewModel) | $composer.changed((Object)$onBack) | $composer.changed($focusedIndex) | $composer.changed(columns) | $composer.changed((Object)$onAnimeClick);
            it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                n = object6;
                object6 = n;
                value$iv = (Function1)new Function1<KeyEvent, Boolean>((MutableState<CalendarZone>)$zone$delegate, (Function0<Unit>)$leaveToRail, (List<Anime>)$animes, $viewModel, (Function0<Unit>)$onBack, (MutableState<Integer>)$day$delegate, (MutableState<Integer>)$focusedId$delegate, $focusedIndex, columns, (Function1<? super Anime, Unit>)$onAnimeClick){
                    private /* synthetic */ MutableState<CalendarZone> $zone$delegate;
                    private /* synthetic */ Function0<Unit> $leaveToRail;
                    private /* synthetic */ List<Anime> $animes;
                    private /* synthetic */ CalendarViewModel $viewModel;
                    private /* synthetic */ Function0<Unit> $onBack;
                    private /* synthetic */ MutableState<Integer> $day$delegate;
                    private /* synthetic */ MutableState<Integer> $focusedId$delegate;
                    private /* synthetic */ int $focusedIndex;
                    private /* synthetic */ int $columns;
                    private /* synthetic */ Function1<Anime, Unit> $onAnimeClick;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$zone$delegate = var1_1;
                        this.$leaveToRail = var2_2;
                        this.$animes = var3_3;
                        this.$viewModel = $viewModel;
                        this.$onBack = $onBack;
                        this.$day$delegate = $day$delegate;
                        this.$focusedId$delegate = $focusedId$delegate;
                        this.$focusedIndex = $focusedIndex;
                        this.$columns = $columns;
                        this.$onAnimeClick = $onAnimeClick;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Boolean invoke-ZmokQxo(Object event) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                        if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        return DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$11(this.$zone$delegate) == CalendarZone.Days ? DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$22$handleDays(this.$leaveToRail, this.$animes, this.$viewModel, this.$onBack, this.$day$delegate, this.$focusedId$delegate, this.$zone$delegate, event) : DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$22$handleGrid(this.$focusedIndex, this.$columns, this.$leaveToRail, this.$viewModel, this.$animes, this.$focusedId$delegate, this.$zone$delegate, this.$day$delegate, this.$onAnimeClick, var1_1);
                    }
                };
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv;
            }
            value$iv = (Function1)object3;
            value$iv = KeyInputModifierKt.onKeyEvent((Modifier)object6, (Function1)value$iv);
            Composer $composer$iv = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            horizontalAlignment$iv = ComposeUiNode.Companion.getConstructor();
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
            ColumnScope $this$DesktopCalendarScreen_u24lambda_u2422_u245 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            List list2 = $week;
            Object object7 = $counts;
            int n5 = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8((MutableState<Integer>)$day$delegate);
            boolean bl = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$11((MutableState<CalendarZone>)$zone$delegate) == CalendarZone.Days;
            boolean bl2 = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$0((State<CalendarUiState>)$state$delegate).getOnlyFollowed();
            int n6 = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$0((State<CalendarUiState>)$state$delegate).getTotalFollowedInWeek();
            $week = $composer2;
            int invalid$iv2 = $composer2.changedInstance((Object)$viewModel);
            Object it$iv22 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 != 0 || it$iv22 == Composer.Companion.getEmpty()) {
                invalid$iv2 = n6;
                boolean it$iv22 = bl2;
                boolean bl3 = bl;
                int n7 = n5;
                object5 = object7;
                list = list2;
                $viewModel = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((CalendarViewModel)((Object)((CallableReference)this).receiver)).toggleOnlyFollowed();
                    }
                };
                list2 = list;
                object7 = object5;
                n5 = n7;
                bl = bl3;
                bl2 = it$iv22;
                n6 = invalid$iv2;
                CalendarViewModel value$iv22 = $viewModel;
                $this$cache$iv.updateRememberedValue((Object)value$iv22);
                object2 = value$iv22;
            } else {
                object2 = it$iv22;
            }
            KFunction value$iv22 = (KFunction)object2;
            Object object8 = (Function0)value$iv22;
            $this$cache$iv = $composer2;
            Object it$iv32 = $this$cache$iv.rememberedValue();
            if (it$iv32 == Composer.Companion.getEmpty()) {
                $viewModel = object8;
                int value$iv22 = n6;
                boolean it$iv32 = bl2;
                boolean bl4 = bl;
                int n8 = n5;
                object5 = object7;
                list = list2;
                Function1 function1 = arg_0 -> DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$5$1$0($zone$delegate, $day$delegate, $focusedId$delegate, arg_0);
                list2 = list;
                object7 = object5;
                n5 = n8;
                bl = bl4;
                bl2 = it$iv32;
                n6 = value$iv22;
                object8 = $viewModel;
                value$iv22 = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv22);
                object = value$iv22;
            } else {
                object = it$iv32;
            }
            value$iv22 = (Function1)object;
            CalendarHeroKt.CalendarHero(list2, (Map<Integer, Integer>)object7, n5, bl, bl2, n6, (Function0<Unit>)object8, (Function1<? super Integer, Unit>)value$iv22, (Function0<Unit>)$onBack, (Composer)$composer2, 0xC00000);
            value$iv22 = ColumnScope.weight$default((ColumnScope)$this$DesktopCalendarScreen_u24lambda_u2422_u245, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            $this$cache$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv, (boolean)false);
            Composer $composer$iv$iv2 = $composer$iv2;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            $this$DesktopCalendarScreen_u24lambda_u2422_u245 = ComposeUiNode.Companion.getConstructor();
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
            BoxScope $this$DesktopCalendarScreen_u24lambda_u2422_u245_u242 = (BoxScope)BoxScopeInstance.INSTANCE;
            if (DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$0((State<CalendarUiState>)$state$delegate).isLoading()) {
                $composer.startReplaceGroup(-1911091419);
                long l = Color.Companion.getWhite-0d7_KjU();
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)$this$DesktopCalendarScreen_u24lambda_u2422_u245_u242.align((Modifier)Modifier.Companion, Alignment.Companion.getCenter()), (long)l, (float)0.0f, (long)0L, (int)0, (float)0.0f, (Composer)$composer, (int)48, (int)60);
                $composer.endReplaceGroup();
            } else if ($animes.isEmpty()) {
                $composer.startReplaceGroup(-1910953097);
                String string2 = DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$0((State<CalendarUiState>)$state$delegate).getOnlyFollowed() ? "Ninguno de tus animes seguidos emite este d\u00eda" : "Sin emisiones este d\u00eda";
                long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                long l2 = TextUnitKt.getSp((int)16);
                Modifier modifier = $this$DesktopCalendarScreen_u24lambda_u2422_u245_u242.align((Modifier)Modifier.Companion, Alignment.Companion.getCenter());
                TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier, (long)l, null, (long)l2, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)24960, (int)0, (int)262120);
                $composer.endReplaceGroup();
            } else {
                Object object9;
                void $this$cache$iv3;
                void var1_1;
                $composer.startReplaceGroup(-1910552515);
                GridCells.Fixed fixed = new GridCells.Fixed(columns);
                Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)18.0f));
                Arrangement.HorizontalOrVertical horizontalOrVertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)18.0f));
                PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA((float)Dp.constructor-impl((float)36.0f), (float)Dp.constructor-impl((float)20.0f));
                Modifier modifier = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                GridCells gridCells = (GridCells)fixed;
                Modifier modifier2 = modifier;
                void v17 = var1_1;
                PaddingValues paddingValues2 = paddingValues;
                boolean bl5 = false;
                Arrangement.Vertical vertical = (Arrangement.Vertical)horizontalOrVertical2;
                Arrangement.Horizontal horizontal = (Arrangement.Horizontal)horizontalOrVertical;
                Object v22 = null;
                boolean bl6 = false;
                Object v24 = null;
                Object v25 = null;
                void var75_59 = $composer;
                boolean invalid$iv3 = $composer.changedInstance((Object)$animes) | $composer.changed((Object)$state$delegate) | $composer.changed((Object)$onAnimeClick);
                Object it$iv4 = $this$cache$iv3.rememberedValue();
                if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                    List list3;
                    Arrangement.Horizontal horizontal2 = horizontal;
                    Arrangement.Vertical vertical2 = vertical;
                    PaddingValues paddingValues3 = paddingValues2;
                    void var81_65 = v17;
                    Modifier modifier3 = modifier2;
                    GridCells gridCells2 = gridCells;
                    Function1 function1 = arg_0 -> DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$5$2$0$0(list3, $state$delegate, $day$delegate, $onAnimeClick, $zone$delegate, $focusedId$delegate, arg_0);
                    gridCells = gridCells2;
                    modifier2 = modifier3;
                    v17 = var81_65;
                    paddingValues2 = paddingValues3;
                    bl5 = false;
                    vertical = vertical2;
                    horizontal = horizontal2;
                    v22 = null;
                    bl6 = false;
                    v24 = null;
                    v25 = null;
                    Function1 value$iv3 = function1;
                    $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                    object9 = value$iv3;
                } else {
                    object9 = it$iv4;
                }
                Function1 function1 = (Function1)object9;
                LazyGridDslKt.LazyVerticalGrid((GridCells)gridCells, (Modifier)modifier2, (LazyGridState)v17, (PaddingValues)paddingValues2, (boolean)bl5, (Arrangement.Vertical)vertical, (Arrangement.Horizontal)horizontal, v22, (boolean)bl6, v24, v25, (Function1)function1, (Composer)$composer, (int)1772592, (int)0, (int)1936);
                $composer.endReplaceGroup();
            }
            var3_4.endNode();
            var2_3.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var14_22;
            var14_22.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopCalendarScreen$lambda$23(Function1 $onAnimeClick, Function0 $onBack, Modifier $modifier, CalendarViewModel $viewModel, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopCalendarScreenKt.DesktopCalendarScreen((Function1<? super Anime, Unit>)$onAnimeClick, (Function0<Unit>)var1_1, (Modifier)var2_2, (CalendarViewModel)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ LocalDate access$DesktopCalendarScreen$lambda$4(MutableState $previousToday$delegate) {
        MutableState mutableState = $previousToday$delegate;
        mutableState = (State)mutableState;
        return (LocalDate)mutableState.getValue();
    }

    public static final /* synthetic */ int access$DesktopCalendarScreen$lambda$8(MutableState $day$delegate) {
        return DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8((MutableState<Integer>)$day$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopCalendarScreen$lambda$9(MutableState $day$delegate, int n) {
        void var1_1;
        DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$9((MutableState<Integer>)$day$delegate, (int)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopCalendarScreen$lambda$5(MutableState $previousToday$delegate, LocalDate localDate) {
        void var1_1;
        MutableState mutableState = $previousToday$delegate;
        mutableState.setValue((Object)var1_1);
    }

    public static final /* synthetic */ Integer access$DesktopCalendarScreen$lambda$14(MutableState $focusedId$delegate) {
        return DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$14((MutableState<Integer>)$focusedId$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopCalendarScreen$lambda$15(MutableState $focusedId$delegate, Integer n) {
        void var1_1;
        DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$15((MutableState<Integer>)$focusedId$delegate, (Integer)var1_1);
    }

    public static final /* synthetic */ CalendarZone access$DesktopCalendarScreen$lambda$11(MutableState $zone$delegate) {
        return DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$11((MutableState<CalendarZone>)$zone$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopCalendarScreen$lambda$22$selectDay(MutableState day$delegate, MutableState focusedId$delegate, int number) {
        void var2_2;
        void var1_1;
        DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$selectDay((MutableState<Integer>)day$delegate, (MutableState<Integer>)var1_1, (int)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ boolean access$DesktopCalendarScreen$lambda$22$handleDays(Function0 leaveToRail, List animes, CalendarViewModel $viewModel, Function0 $onBack, MutableState day$delegate, MutableState focusedId$delegate, MutableState zone$delegate, Object event) {
        Object object = event;
        MutableState mutableState = zone$delegate;
        MutableState mutableState2 = focusedId$delegate;
        MutableState mutableState3 = day$delegate;
        Function0 function0 = leaveToRail;
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)object);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8((MutableState<Integer>)mutableState3) == 1) {
                function0.invoke();
            } else {
                DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$selectDay((MutableState<Integer>)mutableState3, (MutableState<Integer>)mutableState2, CalendarWeek.step(DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8((MutableState<Integer>)mutableState3), -1));
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
            DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$selectDay((MutableState<Integer>)mutableState3, (MutableState<Integer>)mutableState2, CalendarWeek.step(DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8((MutableState<Integer>)mutableState3), 1));
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
            void var1_1;
            if (!((Collection)var1_1).isEmpty()) {
                DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$12((MutableState<CalendarZone>)mutableState, CalendarZone.Grid);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getF-EK5gGoQ())) {
            void var2_2;
            var2_2.toggleOnlyFollowed();
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
            void var3_3;
            var3_3.invoke();
        } else {
            return DesktopCalendarScreenKt.digitDay-YhN2O0w(object, (Function1<? super Integer, Unit>)((Function1)new /* invalid duplicate definition of identical inner class */));
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ boolean access$DesktopCalendarScreen$lambda$22$handleGrid(int focusedIndex, int columns, Function0 leaveToRail, CalendarViewModel $viewModel, List animes, MutableState focusedId$delegate, MutableState zone$delegate, MutableState day$delegate, Function1 $onAnimeClick, Object event) {
        Object object = event;
        Function1 function1 = $onAnimeClick;
        MutableState mutableState = day$delegate;
        MutableState mutableState2 = zone$delegate;
        MutableState mutableState3 = focusedId$delegate;
        List list = animes;
        int n = focusedIndex;
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)object);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (GenreGrid.isFirstColumn(n, (int)var1_2)) {
                void var2_3;
                var2_3.invoke();
            } else {
                DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$moveInGrid(n, (int)var1_2, list, (MutableState<Integer>)mutableState3, GridMove.Left);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
            DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$moveInGrid(n, (int)var1_2, list, (MutableState<Integer>)mutableState3, GridMove.Right);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$moveInGrid(n, (int)var1_2, list, (MutableState<Integer>)mutableState3, GridMove.Down);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            if (n < var1_2) {
                DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$12((MutableState<CalendarZone>)mutableState2, CalendarZone.Days);
            } else {
                DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$moveInGrid(n, (int)var1_2, list, (MutableState<Integer>)mutableState3, GridMove.Up);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveHome-EK5gGoQ())) {
            DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$moveInGrid(n, (int)var1_2, list, (MutableState<Integer>)mutableState3, GridMove.Home);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveEnd-EK5gGoQ())) {
            DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$moveInGrid(n, (int)var1_2, list, (MutableState<Integer>)mutableState3, GridMove.End);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getPageUp-EK5gGoQ())) {
            DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$selectDay((MutableState<Integer>)mutableState, (MutableState<Integer>)mutableState3, CalendarWeek.step(DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8((MutableState<Integer>)mutableState), -1));
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getPageDown-EK5gGoQ())) {
            DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$selectDay((MutableState<Integer>)mutableState, (MutableState<Integer>)mutableState3, CalendarWeek.step(DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8((MutableState<Integer>)mutableState), 1));
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getF-EK5gGoQ())) {
            void var3_4;
            var3_4.toggleOnlyFollowed();
            if (DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$11((MutableState<CalendarZone>)mutableState2) == CalendarZone.Grid) {
                DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$12((MutableState<CalendarZone>)mutableState2, CalendarZone.Days);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
            Anime anime = (Anime)CollectionsKt.getOrNull((List)list, (int)n);
            if (anime != null) {
                Anime anime2 = anime;
                DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$15((MutableState<Integer>)mutableState3, anime2.getId());
                function1.invoke((Object)anime2);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
            DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$12((MutableState<CalendarZone>)mutableState2, CalendarZone.Days);
        } else {
            return DesktopCalendarScreenKt.digitDay-YhN2O0w(object, (Function1<? super Integer, Unit>)((Function1)new /* invalid duplicate definition of identical inner class */));
        }
        return true;
    }
}

