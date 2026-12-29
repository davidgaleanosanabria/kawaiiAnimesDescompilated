package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetCalendarUseCase;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: CalendarViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000eJ\b\u0010\u001e\u001a\u00020\u001bH\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019Ê\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel;", "Landroidx/lifecycle/ViewModel;", "getCalendar", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetCalendarUseCase;", "episodes", "Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;", "userListsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetCalendarUseCase;Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;)V", "log", "Lco/touchlab/kermit/Logger;", "onlyFollowedFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "followedAnimeIdsFlow", "Lkotlinx/coroutines/flow/Flow;", "", "", "utcDays", "", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarUiState;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "toggleOnlyFollowed", "", "setOnlyFollowed", "onlyFollowed", "onCleared", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nCalendarViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,128:1\n102#2,2:129\n104#2:140\n102#2,2:146\n104#2:157\n31#3,9:131\n31#3,9:148\n230#4,5:141\n*S KotlinDebug\n*F\n+ 1 CalendarViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel\n*L\n82#1:129,2\n82#1:140\n87#1:146,2\n87#1:157\n82#1:131,9\n87#1:148,9\n74#1:141,5\n*E\n"})
public final class CalendarViewModel extends ViewModel {
    private final Logger log;
    private final MutableStateFlow<Boolean> onlyFollowedFlow;
    private final Flow<Set<Integer>> followedAnimeIdsFlow;
    private final Flow<Long> utcDays;
    private final StateFlow<CalendarUiState> uiState;

    @JvmField
    public static final int $stable = 8;

    /* JADX WARN: Code duplicated, block: B:7:0x0036  */
    public CalendarViewModel(GetCalendarUseCase getCalendar, EpisodeRepository episodes, UserListsRepository userListsRepository) {
        Flow<Set<Integer>> flowFlowOf;
        Intrinsics.checkNotNullParameter(getCalendar, "getCalendar");
        Intrinsics.checkNotNullParameter(episodes, "episodes");
        this.log = Logger.Companion.withTag("CalendarVM");
        this.onlyFollowedFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        if (userListsRepository != null) {
            flowFlowOf = userListsRepository.observeFollowedAnimeIds();
            flowFlowOf = flowFlowOf == null ? FlowKt.flowOf(SetsKt.emptySet()) : flowFlowOf;
        }
        this.followedAnimeIdsFlow = flowFlowOf;
        this.utcDays = FlowKt.distinctUntilChanged(FlowKt.flow(new CalendarViewModel$utcDays$1(null)));
        this.uiState = FlowKt.stateIn(FlowKt.combine(getCalendar.invoke(), episodes.getCalendarLatestEpisodes(), this.utcDays, this.followedAnimeIdsFlow, this.onlyFollowedFlow, new CalendarViewModel$uiState$1(null)), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 0L, 3, (Object) null), new CalendarUiState(null, false, null, 0L, null, false, 63));
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
    }

    private /* synthetic */ CalendarViewModel(GetCalendarUseCase getCalendarUseCase, EpisodeRepository episodeRepository, UserListsRepository userListsRepository, int i) {
        this(getCalendarUseCase, episodeRepository, (i & 4) != 0 ? null : userListsRepository);
    }

    public final StateFlow<CalendarUiState> getUiState() {
        return this.uiState;
    }

    public final void toggleOnlyFollowed() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<Boolean> mutableStateFlow = this.onlyFollowedFlow;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = Boolean.valueOf(!((Boolean) prevValue$iv).booleanValue());
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void setOnlyFollowed(boolean onlyFollowed) {
        this.onlyFollowedFlow.setValue(Boolean.FALSE);
    }

    protected final void onCleared() {
        super.onCleared();
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
    }
}
