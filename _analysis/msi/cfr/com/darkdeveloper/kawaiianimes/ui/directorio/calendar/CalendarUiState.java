/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.IntRange
 */
package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarEpisodeKt;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarEpisodeLabel;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarViewModelKt;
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004J\u000e\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0004J\u001b\u0010)\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\bH\u00c6\u0003J\u0015\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0003H\u00c2\u0003J\t\u0010,\u001a\u00020\fH\u00c6\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH\u00c6\u0003J\t\u0010.\u001a\u00020\bH\u00c6\u0003Ji\u0010/\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\bH\u00c6\u0001J\u0014\u00100\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u00102\u001a\u00020\u0004H\u00d6\u0081\u0004J\n\u00103\u001a\u00020&H\u00d6\u0081\u0004R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0014R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u001f\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\b \u0010!R#\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00038F\u00a2\u0006\u0006\u001a\u0004\b#\u0010\u0013R)\u0010$\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050%0\u00058F\u00a2\u0006\u0006\u001a\u0004\b'\u0010(\u00ca\u0001\f\b5\u0012\b\b6\u0012\u0004\b\u0003\u0010\u0002\u00a8\u00064"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarUiState;", "", "dayMap", "", "", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "isLoading", "", "latestEpisodes", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "utcEpochDay", "", "followedAnimeIds", "", "onlyFollowed", "<init>", "(Ljava/util/Map;ZLjava/util/Map;JLjava/util/Set;Z)V", "getDayMap", "()Ljava/util/Map;", "()Z", "getUtcEpochDay", "()J", "getFollowedAnimeIds", "()Ljava/util/Set;", "getOnlyFollowed", "episodeLabel", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarEpisodeLabel;", "day", "animeId", "isFollowed", "totalFollowedInWeek", "getTotalFollowedInWeek", "()I", "visibleDayMap", "getVisibleDayMap", "days", "Lkotlin/Pair;", "", "getDays", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nCalendarViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarUiState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,128:1\n1#2:129\n2118#3,4:130\n1425#3,2:136\n777#3:138\n873#3,2:139\n1428#3:141\n1745#3:142\n1820#3,3:143\n610#4:134\n559#4:135\n*S KotlinDebug\n*F\n+ 1 CalendarViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarUiState\n*L\n112#1:130,4\n119#1:136,2\n119#1:138\n119#1:139,2\n119#1:141\n124#1:142\n124#1:143,3\n119#1:134\n119#1:135\n*E\n"})
public final class CalendarUiState {
    private final Map<Integer, List<Anime>> dayMap;
    private final boolean isLoading;
    private final Map<Integer, Episode> latestEpisodes;
    private final long utcEpochDay;
    private final Set<Integer> followedAnimeIds;
    private final boolean onlyFollowed;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public CalendarUiState(Map<Integer, ? extends List<Anime>> dayMap, boolean isLoading, Map<Integer, Episode> latestEpisodes, long utcEpochDay, Set<Integer> followedAnimeIds, boolean onlyFollowed) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(dayMap, (String)"dayMap");
        Intrinsics.checkNotNullParameter(latestEpisodes, (String)"latestEpisodes");
        Intrinsics.checkNotNullParameter(followedAnimeIds, (String)"followedAnimeIds");
        this.dayMap = var1_1;
        this.isLoading = var2_2;
        this.latestEpisodes = var3_3;
        this.utcEpochDay = utcEpochDay;
        this.followedAnimeIds = followedAnimeIds;
        this.onlyFollowed = onlyFollowed;
    }

    public /* synthetic */ CalendarUiState(Map map2, boolean bl, Map map3, long l, Set set, boolean bl2, int n) {
        map2 = MapsKt.emptyMap();
        map3 = MapsKt.emptyMap();
        l = CalendarEpisodeKt.currentUtcEpochDay();
        set = SetsKt.emptySet();
        this(map2, true, map3, l, set, false);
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

    /*
     * WARNING - void declaration
     */
    public final CalendarEpisodeLabel episodeLabel(int day, int animeId) {
        void var2_2;
        return CalendarEpisodeKt.calendarEpisodeLabel(day, this.latestEpisodes.get((int)var2_2), this.utcEpochDay);
    }

    /*
     * WARNING - void declaration
     */
    public final boolean isFollowed(int animeId) {
        void var1_1;
        return this.followedAnimeIds.contains((int)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public final int getTotalFollowedInWeek() {
        Object object = this.dayMap.values();
        int n = 0;
        object = object.iterator();
        while (object.hasNext()) {
            int n2;
            void list;
            Object e = object.next();
            Object object2 = (List)e;
            int n3 = n;
            Iterable $this$count$iv = (Iterable)list;
            if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                n2 = 0;
            } else {
                void var3_5;
                int count$iv = 0;
                object2 = object2.iterator();
                while (object2.hasNext()) {
                    Object e2 = object2.next();
                    Anime it = (Anime)e2;
                    if (!this.followedAnimeIds.contains(it.getId()) || ++count$iv >= 0) continue;
                    CollectionsKt.throwCountOverflow();
                }
                n2 = var3_5;
            }
            n = n2;
            n = n3 + n;
        }
        return n;
    }

    /*
     * WARNING - void declaration
     */
    public final Map<Integer, List<Anime>> getVisibleDayMap() {
        void var1_1;
        Iterable $this$mapValuesTo$iv$iv;
        if (!this.onlyFollowed) {
            return this.dayMap;
        }
        Map<Integer, List<Anime>> $this$mapValues$iv = this.dayMap;
        Object object = $this$mapValues$iv;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
        $this$mapValuesTo$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
        object = object.iterator();
        while (object.hasNext()) {
            Object object2;
            void it$iv$iv;
            void destination$iv$iv$iv;
            Object element$iv$iv$iv = object.next();
            Map.Entry entry = (Map.Entry)element$iv$iv$iv;
            void var5_5 = destination$iv$iv$iv;
            element$iv$iv$iv = (Map.Entry)element$iv$iv$iv;
            Object k = it$iv$iv.getKey();
            void var7_7 = var5_5;
            element$iv$iv$iv = (List)element$iv$iv$iv.getValue();
            element$iv$iv$iv = (Iterable)element$iv$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            object2 = object2.iterator();
            while (object2.hasNext()) {
                Object element$iv$iv = object2.next();
                Anime it = (Anime)element$iv$iv;
                if (!this.followedAnimeIds.contains(it.getId())) continue;
                destination$iv$iv2.add(element$iv$iv);
            }
            object2 = (List)destination$iv$iv2;
            var7_7.put(k, object2);
        }
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final List<Pair<String, List<Anime>>> getDays() {
        void var1_1;
        Iterable $this$map$iv = (Iterable)new IntRange(1, 7);
        Object object = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        object = object.iterator();
        while (object.hasNext()) {
            void var3_3;
            void day;
            int item$iv$iv = ((IntIterator)object).nextInt();
            Collection collection = destination$iv$iv;
            Object e = CalendarViewModelKt.access$getDAY_NAMES$p().get((int)(day - true));
            List list = this.getVisibleDayMap().get((int)var3_3);
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            collection.add(TuplesKt.to(e, list));
        }
        return (List)var1_1;
    }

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

    /*
     * WARNING - void declaration
     */
    private static CalendarUiState copy(Map<Integer, ? extends List<Anime>> dayMap, boolean isLoading, Map<Integer, Episode> latestEpisodes, long utcEpochDay, Set<Integer> followedAnimeIds, boolean onlyFollowed) {
        void var3_3;
        void var2_2;
        void var1_1;
        Map<Integer, ? extends List<Anime>> map2;
        Intrinsics.checkNotNullParameter(dayMap, (String)"dayMap");
        Intrinsics.checkNotNullParameter(latestEpisodes, (String)"latestEpisodes");
        Intrinsics.checkNotNullParameter(followedAnimeIds, (String)"followedAnimeIds");
        return new CalendarUiState(map2, (boolean)var1_1, (Map<Integer, Episode>)var2_2, (long)var3_3, followedAnimeIds, onlyFollowed);
    }

    private static /* synthetic */ CalendarUiState copy$default$65de69df(CalendarUiState object, Map map2, boolean bl, Map object2, long l, Set set, boolean bl2, int n) {
        if ((n & 1) != 0) {
            map2 = ((CalendarUiState)object).dayMap;
        }
        if ((n & 2) != 0) {
            bl = ((CalendarUiState)object).isLoading;
        }
        if ((n & 4) != 0) {
            object2 = ((CalendarUiState)object).latestEpisodes;
        }
        if ((n & 8) != 0) {
            l = ((CalendarUiState)object).utcEpochDay;
        }
        if ((n & 0x10) != 0) {
            set = ((CalendarUiState)object).followedAnimeIds;
        }
        if ((n & 0x20) != 0) {
            bl2 = ((CalendarUiState)object).onlyFollowed;
        }
        Map<Integer, Episode> map3 = object2;
        boolean bl3 = bl2;
        object2 = set;
        long l2 = l;
        Map<Integer, Episode> map4 = map3;
        boolean bl4 = bl;
        object = map2;
        Intrinsics.checkNotNullParameter(object, (String)"dayMap");
        Intrinsics.checkNotNullParameter(map4, (String)"latestEpisodes");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"followedAnimeIds");
        return new CalendarUiState((Map<Integer, ? extends List<Anime>>)object, bl4, map4, l2, (Set<Integer>)object2, bl3);
    }

    public final String toString() {
        return "CalendarUiState(dayMap=" + this.dayMap + ", isLoading=" + this.isLoading + ", latestEpisodes=" + this.latestEpisodes + ", utcEpochDay=" + this.utcEpochDay + ", followedAnimeIds=" + this.followedAnimeIds + ", onlyFollowed=" + this.onlyFollowed + ")";
    }

    public final int hashCode() {
        int n = ((Object)this.dayMap).hashCode();
        n = n * 31 + Boolean.hashCode(this.isLoading);
        n = n * 31 + ((Object)this.latestEpisodes).hashCode();
        n = n * 31 + Long.hashCode(this.utcEpochDay);
        n = n * 31 + ((Object)this.followedAnimeIds).hashCode();
        n = n * 31 + Boolean.hashCode(this.onlyFollowed);
        return n;
    }

    public final boolean equals(Object other) {
        CalendarUiState calendarUiState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarUiState)) {
            return false;
        }
        calendarUiState = calendarUiState;
        if (!Intrinsics.areEqual(this.dayMap, calendarUiState.dayMap)) {
            return false;
        }
        if (this.isLoading != calendarUiState.isLoading) {
            return false;
        }
        if (!Intrinsics.areEqual(this.latestEpisodes, calendarUiState.latestEpisodes)) {
            return false;
        }
        if (this.utcEpochDay != calendarUiState.utcEpochDay) {
            return false;
        }
        if (!Intrinsics.areEqual(this.followedAnimeIds, calendarUiState.followedAnimeIds)) {
            return false;
        }
        return this.onlyFollowed == calendarUiState.onlyFollowed;
    }

    public CalendarUiState() {
        this(null, false, null, 0L, null, false, 63);
    }
}

