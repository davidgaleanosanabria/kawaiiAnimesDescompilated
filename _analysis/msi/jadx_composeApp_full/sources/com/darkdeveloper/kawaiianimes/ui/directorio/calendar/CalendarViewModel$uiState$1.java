package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CalendarViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel$uiState$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\r\u001a\u00020\u000eH\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarUiState;", "week", "", "", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "latest", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "utcEpochDay", "", "followedIds", "", "onlyFollowed", ""})
@DebugMetadata(f = "CalendarViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarViewModel$uiState$1", v = 2)
@SourceDebugExtension({"SMAP\nCalendarViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel$uiState$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,128:1\n1459#2,2:129\n1474#2,4:131\n*S KotlinDebug\n*F\n+ 1 CalendarViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel$uiState$1\n*L\n64#1:129,2\n64#1:131,4\n*E\n"})
final class CalendarViewModel$uiState$1 extends SuspendLambda implements Function6<Map<Integer, ? extends List<? extends Anime>>, Map<Integer, ? extends Episode>, Long, Set<? extends Integer>, Boolean, Continuation<? super CalendarUiState>, Object> {
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ Object L$1;
    private /* synthetic */ long J$0;
    private /* synthetic */ Object L$2;
    private /* synthetic */ boolean Z$0;

    CalendarViewModel$uiState$1(Continuation<? super CalendarViewModel$uiState$1> continuation) {
        super(6, continuation);
    }

    private static Object invoke(Map<Integer, ? extends List<Anime>> map, Map<Integer, Episode> map2, long p3, Set<Integer> set, boolean p5, Continuation<? super CalendarUiState> continuation) {
        CalendarViewModel$uiState$1 calendarViewModel$uiState$1 = new CalendarViewModel$uiState$1(continuation);
        calendarViewModel$uiState$1.L$0 = map;
        calendarViewModel$uiState$1.L$1 = map2;
        calendarViewModel$uiState$1.J$0 = p3;
        calendarViewModel$uiState$1.L$2 = set;
        calendarViewModel$uiState$1.Z$0 = p5;
        return calendarViewModel$uiState$1.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Map week = (Map) this.L$0;
        Map latest = (Map) this.L$1;
        long utcEpochDay = this.J$0;
        Set followedIds = (Set) this.L$2;
        boolean onlyFollowed = this.Z$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        Iterable $this$associateWith$iv = new IntRange(1, 7);
        Map result$iv = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv, 10)), 16));
        Map destination$iv$iv = result$iv;
        for (Object element$iv$iv : $this$associateWith$iv) {
            int it = ((Number) element$iv$iv).intValue();
            List listEmptyList = (List) week.get(Boxing.boxInt(it));
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            destination$iv$iv.put(element$iv$iv, listEmptyList);
        }
        return new CalendarUiState(destination$iv$iv, false, latest, utcEpochDay, followedIds, onlyFollowed);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6) {
        long jLongValue = ((Number) p3).longValue();
        boolean zBooleanValue = ((Boolean) p5).booleanValue();
        CalendarViewModel$uiState$1 calendarViewModel$uiState$1 = new CalendarViewModel$uiState$1((Continuation) p6);
        calendarViewModel$uiState$1.L$0 = (Map) p1;
        calendarViewModel$uiState$1.L$1 = (Map) p2;
        calendarViewModel$uiState$1.J$0 = jLongValue;
        calendarViewModel$uiState$1.L$2 = (Set) p4;
        calendarViewModel$uiState$1.Z$0 = zBooleanValue;
        return calendarViewModel$uiState$1.invokeSuspend(Unit.INSTANCE);
    }
}
