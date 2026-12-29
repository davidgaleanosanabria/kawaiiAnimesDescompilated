package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: CalendarViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarUiState.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004J\u000e\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0004J\u001b\u0010)\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\u0015\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0003HÂ\u0003J\t\u0010,\u001a\u00020\fHÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eHÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003Ji\u0010/\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\bHÆ\u0001J\u0014\u00100\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00102\u001a\u00020\u0004HÖ\u0081\u0004J\n\u00103\u001a\u00020&HÖ\u0081\u0004R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0014R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u001f\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b \u0010!R#\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00038F¢\u0006\u0006\u001a\u0004\b#\u0010\u0013R)\u0010$\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050%0\u00058F¢\u0006\u0006\u001a\u0004\b'\u0010(Ê\u0001\f\b5\u0012\b\b6\u0012\u0004\b\u0003\u0010\u0002¨\u00064"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarUiState;", "", "dayMap", "", "", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "isLoading", "", "latestEpisodes", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "utcEpochDay", "", "followedAnimeIds", "", "onlyFollowed", "<init>", "(Ljava/util/Map;ZLjava/util/Map;JLjava/util/Set;Z)V", "getDayMap", "()Ljava/util/Map;", "()Z", "getUtcEpochDay", "()J", "getFollowedAnimeIds", "()Ljava/util/Set;", "getOnlyFollowed", "episodeLabel", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarEpisodeLabel;", "day", "animeId", "isFollowed", "totalFollowedInWeek", "getTotalFollowedInWeek", "()I", "visibleDayMap", "getVisibleDayMap", "days", "Lkotlin/Pair;", "", "getDays", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nCalendarViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarUiState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,128:1\n1#2:129\n2118#3,4:130\n1425#3,2:136\n777#3:138\n873#3,2:139\n1428#3:141\n1745#3:142\n1820#3,3:143\n610#4:134\n559#4:135\n*S KotlinDebug\n*F\n+ 1 CalendarViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarUiState\n*L\n112#1:130,4\n119#1:136,2\n119#1:138\n119#1:139,2\n119#1:141\n124#1:142\n124#1:143,3\n119#1:134\n119#1:135\n*E\n"})
public final /* data */ class CalendarUiState {
    private final Map<Integer, List<Anime>> dayMap;
    private final boolean isLoading;
    private final Map<Integer, Episode> latestEpisodes;
    private final long utcEpochDay;
    private final Set<Integer> followedAnimeIds;
    private final boolean onlyFollowed;

    @JvmField
    private static int $stable;

    private Map<Integer, List<Anime>> component1() {
        return this.dayMap;
    }

    private boolean component2() {
        return this.isLoading;
    }

    private final Map<Integer, Episode> component3() {
        return this.latestEpisodes;
    }

    private long component4() {
        return this.utcEpochDay;
    }

    private Set<Integer> component5() {
        return this.followedAnimeIds;
    }

    private boolean component6() {
        return this.onlyFollowed;
    }

    private static CalendarUiState copy(Map<Integer, ? extends List<Anime>> dayMap, boolean isLoading, Map<Integer, Episode> latestEpisodes, long utcEpochDay, Set<Integer> followedAnimeIds, boolean onlyFollowed) {
        Intrinsics.checkNotNullParameter(dayMap, "dayMap");
        Intrinsics.checkNotNullParameter(latestEpisodes, "latestEpisodes");
        Intrinsics.checkNotNullParameter(followedAnimeIds, "followedAnimeIds");
        return new CalendarUiState(dayMap, isLoading, latestEpisodes, utcEpochDay, followedAnimeIds, onlyFollowed);
    }

    public final String toString() {
        Map<Integer, List<Anime>> map = this.dayMap;
        boolean z = this.isLoading;
        Map<Integer, Episode> map2 = this.latestEpisodes;
        long j = this.utcEpochDay;
        Set<Integer> set = this.followedAnimeIds;
        boolean z2 = this.onlyFollowed;
        return "CalendarUiState(dayMap=" + map + ", isLoading=" + z + ", latestEpisodes=" + map2 + ", utcEpochDay=" + j + ", followedAnimeIds=" + map + ", onlyFollowed=" + set + ")";
    }

    public final int hashCode() {
        return (((((((((this.dayMap.hashCode() * 31) + Boolean.hashCode(this.isLoading)) * 31) + this.latestEpisodes.hashCode()) * 31) + Long.hashCode(this.utcEpochDay)) * 31) + this.followedAnimeIds.hashCode()) * 31) + Boolean.hashCode(this.onlyFollowed);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarUiState)) {
            return false;
        }
        CalendarUiState calendarUiState = (CalendarUiState) other;
        return Intrinsics.areEqual(this.dayMap, calendarUiState.dayMap) && this.isLoading == calendarUiState.isLoading && Intrinsics.areEqual(this.latestEpisodes, calendarUiState.latestEpisodes) && this.utcEpochDay == calendarUiState.utcEpochDay && Intrinsics.areEqual(this.followedAnimeIds, calendarUiState.followedAnimeIds) && this.onlyFollowed == calendarUiState.onlyFollowed;
    }

    public CalendarUiState() {
        this(null, false, null, 0L, null, false, 63);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CalendarUiState(Map<Integer, ? extends List<Anime>> map, boolean isLoading, Map<Integer, Episode> map2, long utcEpochDay, Set<Integer> set, boolean onlyFollowed) {
        Intrinsics.checkNotNullParameter(map, "dayMap");
        Intrinsics.checkNotNullParameter(map2, "latestEpisodes");
        Intrinsics.checkNotNullParameter(set, "followedAnimeIds");
        this.dayMap = map;
        this.isLoading = isLoading;
        this.latestEpisodes = map2;
        this.utcEpochDay = utcEpochDay;
        this.followedAnimeIds = set;
        this.onlyFollowed = onlyFollowed;
    }

    public /* synthetic */ CalendarUiState(Map map, boolean z, Map map2, long j, Set set, boolean z2, int i) {
        this(MapsKt.emptyMap(), true, MapsKt.emptyMap(), CalendarEpisodeKt.currentUtcEpochDay(), SetsKt.emptySet(), false);
    }

    private Map<Integer, List<Anime>> getDayMap() {
        return this.dayMap;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final long getUtcEpochDay() {
        return this.utcEpochDay;
    }

    private Set<Integer> getFollowedAnimeIds() {
        return this.followedAnimeIds;
    }

    public final boolean getOnlyFollowed() {
        return this.onlyFollowed;
    }

    public final CalendarEpisodeLabel episodeLabel(int day, int animeId) {
        return CalendarEpisodeKt.calendarEpisodeLabel(day, this.latestEpisodes.get(Integer.valueOf(animeId)), this.utcEpochDay);
    }

    public final boolean isFollowed(int animeId) {
        return this.followedAnimeIds.contains(Integer.valueOf(animeId));
    }

    public final int getTotalFollowedInWeek() {
        int i;
        int i2 = 0;
        for (Object obj : this.dayMap.values()) {
            int i3 = i2;
            Iterable list = (List) obj;
            Iterable<Anime> $this$count$iv = list;
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                i = 0;
            } else {
                int count$iv = 0;
                for (Anime it : $this$count$iv) {
                    if (this.followedAnimeIds.contains(Integer.valueOf(it.getId()))) {
                        count$iv++;
                        if (count$iv < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i = count$iv;
            }
            i2 = i3 + i;
        }
        return i2;
    }

    public final Map<Integer, List<Anime>> getVisibleDayMap() {
        if (!this.onlyFollowed) {
            return this.dayMap;
        }
        Map<Integer, List<Anime>> map = this.dayMap;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        Iterable $this$associateByTo$iv$iv$iv = map.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key = it$iv$iv.getKey();
            Iterable $this$filterTo$iv$iv = (List) ((Map.Entry) element$iv$iv$iv).getValue();
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                Anime it = (Anime) element$iv$iv;
                if (this.followedAnimeIds.contains(Integer.valueOf(it.getId()))) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            destination$iv$iv.put(key, (List) destination$iv$iv2);
        }
        return destination$iv$iv;
    }

    public final List<Pair<String, List<Anime>>> getDays() {
        Iterable $this$map$iv = new IntRange(1, 7);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        IntIterator it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = it.nextInt();
            Object obj = CalendarViewModelKt.DAY_NAMES.get(item$iv$iv - 1);
            List<Anime> listEmptyList = getVisibleDayMap().get(Integer.valueOf(item$iv$iv));
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            destination$iv$iv.add(TuplesKt.to(obj, listEmptyList));
        }
        return (List) destination$iv$iv;
    }

    private static /* synthetic */ CalendarUiState copy$default$65de69df(CalendarUiState calendarUiState, Map map, boolean z, Map map2, long j, Set set, boolean z2, int i) {
        if ((i & 1) != 0) {
            map = calendarUiState.dayMap;
        }
        if ((i & 2) != 0) {
            z = calendarUiState.isLoading;
        }
        if ((i & 4) != 0) {
            map2 = calendarUiState.latestEpisodes;
        }
        if ((i & 8) != 0) {
            j = calendarUiState.utcEpochDay;
        }
        if ((i & 16) != 0) {
            set = calendarUiState.followedAnimeIds;
        }
        if ((i & 32) != 0) {
            z2 = calendarUiState.onlyFollowed;
        }
        Map map3 = map;
        Map map4 = map2;
        Set set2 = set;
        Intrinsics.checkNotNullParameter(map3, "dayMap");
        Intrinsics.checkNotNullParameter(map4, "latestEpisodes");
        Intrinsics.checkNotNullParameter(set2, "followedAnimeIds");
        return new CalendarUiState(map3, z, map4, j, set2, z2);
    }
}
