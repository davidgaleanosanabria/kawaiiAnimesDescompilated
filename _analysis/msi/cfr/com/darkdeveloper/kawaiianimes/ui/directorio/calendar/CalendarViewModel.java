/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelKt
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function6
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.IntRange
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.SharingStarted
 *  kotlinx.coroutines.flow.SharingStarted$Companion
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetCalendarUseCase;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarEpisodeKt;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarUiState;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarViewModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000eJ\b\u0010\u001e\u001a\u00020\u001bH\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019\u00ca\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel;", "Landroidx/lifecycle/ViewModel;", "getCalendar", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetCalendarUseCase;", "episodes", "Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;", "userListsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetCalendarUseCase;Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;)V", "log", "Lco/touchlab/kermit/Logger;", "onlyFollowedFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "followedAnimeIdsFlow", "Lkotlinx/coroutines/flow/Flow;", "", "", "utcDays", "", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarUiState;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "toggleOnlyFollowed", "", "setOnlyFollowed", "onlyFollowed", "onCleared", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nCalendarViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,128:1\n102#2,2:129\n104#2:140\n102#2,2:146\n104#2:157\n31#3,9:131\n31#3,9:148\n230#4,5:141\n*S KotlinDebug\n*F\n+ 1 CalendarViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel\n*L\n82#1:129,2\n82#1:140\n87#1:146,2\n87#1:157\n82#1:131,9\n87#1:148,9\n74#1:141,5\n*E\n"})
public final class CalendarViewModel
extends ViewModel {
    private final Logger log;
    private final MutableStateFlow<Boolean> onlyFollowedFlow;
    private final Flow<Set<Integer>> followedAnimeIdsFlow;
    private final Flow<Long> utcDays;
    private final StateFlow<CalendarUiState> uiState;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    public CalendarViewModel(GetCalendarUseCase getCalendar, EpisodeRepository episodes, UserListsRepository userListsRepository) {
        void var2_2;
        void var1_1;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)getCalendar, (String)"getCalendar");
        Intrinsics.checkNotNullParameter((Object)episodes, (String)"episodes");
        this.log = Logger.Companion.withTag("CalendarVM");
        this.onlyFollowedFlow = StateFlowKt.MutableStateFlow((Object)Boolean.FALSE);
        Flow flow = var3_3;
        if (flow == null || (flow = flow.observeFollowedAnimeIds()) == null) {
            flow = FlowKt.flowOf((Object)SetsKt.emptySet());
        }
        this.followedAnimeIdsFlow = flow;
        this.utcDays = FlowKt.distinctUntilChanged((Flow)FlowKt.flow((Function2)((Function2)new Function2<FlowCollector<? super Long>, Continuation<? super Unit>, Object>(null){
            private int label;
            private /* synthetic */ Object L$0;
            {
                void var1_1;
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = (FlowCollector)this.L$0;
                var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
lbl6:
                        // 3 sources

                        while (true) {
                            this.L$0 = $this$flow;
                            this.label = 1;
                            if ($this$flow.emit((Object)Boxing.boxLong((long)CalendarEpisodeKt.currentUtcEpochDay()), (Continuation)this) == var3_3) {
                                return var3_3;
                            }
                            ** GOTO lbl14
                            break;
                        }
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
lbl14:
                        // 2 sources

                        this.L$0 = $this$flow;
                        this.label = 2;
                        if (DelayKt.delay((long)30000L, (Continuation)((Continuation)this)) != var3_3) ** GOTO lbl6
                        return var3_3;
                    }
                    case 2: {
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
                void var1_1;
                utcDays.1 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector<? super Long> p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        })));
        this.uiState = FlowKt.stateIn((Flow)FlowKt.combine(getCalendar.invoke(), episodes.getCalendarLatestEpisodes(), this.utcDays, this.followedAnimeIdsFlow, (Flow)((Flow)this.onlyFollowedFlow), (Function6)((Function6)new Function6<Map<Integer, ? extends List<? extends Anime>>, Map<Integer, ? extends Episode>, Long, Set<? extends Integer>, Boolean, Continuation<? super CalendarUiState>, Object>(null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ long J$0;
            private /* synthetic */ Object L$2;
            private /* synthetic */ boolean Z$0;
            {
                void var1_1;
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void utcEpochDay;
                void followedIds;
                void onlyFollowed;
                Iterator<T> iterator;
                Map map2 = (Map)this.L$0;
                Map map3 = (Map)this.L$1;
                long l = this.J$0;
                Set set = (Set)this.L$2;
                boolean bl = this.Z$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                Iterable $this$associateWith$iv = (Iterable)new IntRange(1, 7);
                LinkedHashMap<K, V> result$iv = new LinkedHashMap<K, V>(RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateWith$iv, (int)10)), (int)16));
                Map destination$iv$iv = result$iv;
                iterator = iterator.iterator();
                while (iterator.hasNext()) {
                    T t;
                    void it;
                    void week;
                    T element$iv$iv22 = iterator.next();
                    int element$iv$iv22 = ((Number)element$iv$iv22).intValue();
                    Map map4 = destination$iv$iv;
                    List list = (List)week.get(Boxing.boxInt((int)it));
                    if (list == null) {
                        list = CollectionsKt.emptyList();
                    }
                    List list2 = list;
                    map4.put(t, list2);
                }
                void var1_2 = onlyFollowed;
                map2 = followedIds;
                void var20_14 = utcEpochDay;
                Map map5 = destination$iv$iv;
                return new CalendarUiState(map5, false, map3, (long)var20_14, (Set<Integer>)((Object)map2), (boolean)var1_2);
            }

            /*
             * WARNING - void declaration
             */
            private static Object invoke(Map<Integer, ? extends List<Anime>> p1, Map<Integer, Episode> p2, long p3, Set<Integer> p4, boolean p5, Continuation<? super CalendarUiState> p6) {
                void var2_2;
                void var1_1;
                Map<Integer, ? extends List<Anime>> map2;
                var var6_5 = new /* invalid duplicate definition of identical inner class */;
                new /* invalid duplicate definition of identical inner class */.L$0 = map2;
                var6_5.L$1 = var1_1;
                var6_5.J$0 = var2_2;
                var6_5.L$2 = p4;
                var6_5.Z$0 = p5;
                return var6_5.invokeSuspend(Unit.INSTANCE);
            }
        })), (CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), (SharingStarted)SharingStarted.Companion.WhileSubscribed$default((SharingStarted.Companion)SharingStarted.Companion, (long)0L, (long)0L, (int)3, null), (Object)new CalendarUiState(null, false, null, 0L, null, false, 63));
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
    }

    private /* synthetic */ CalendarViewModel(GetCalendarUseCase getCalendarUseCase, EpisodeRepository episodeRepository, UserListsRepository userListsRepository, int n) {
        if ((n & 4) != 0) {
            userListsRepository = null;
        }
        this(getCalendarUseCase, episodeRepository, userListsRepository);
    }

    public final StateFlow<CalendarUiState> getUiState() {
        return this.uiState;
    }

    /*
     * WARNING - void declaration
     */
    public final void toggleOnlyFollowed() {
        void var3_3;
        void var2_2;
        MutableStateFlow<Boolean> $this$update$iv = this.onlyFollowedFlow;
        do {
            Object prevValue$iv;
            boolean bl;
            Boolean nextValue$iv = !(bl = ((Boolean)(prevValue$iv = $this$update$iv.getValue())).booleanValue());
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
    }

    public final void setOnlyFollowed(boolean onlyFollowed) {
        this.onlyFollowedFlow.setValue((Object)Boolean.FALSE);
    }

    /*
     * WARNING - void declaration
     */
    protected final void onCleared() {
        void var2_2;
        void var1_1;
        super.onCleared();
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
    }
}

