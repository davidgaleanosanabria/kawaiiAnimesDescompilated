package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HomeScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeScreenKt$HomeScreen$8$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "HomeScreen.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeScreenKt$HomeScreen$8$1", v = 2)
@SourceDebugExtension({"SMAP\nHomeScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeScreenKt$HomeScreen$8$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,476:1\n221#2,2:477\n*S KotlinDebug\n*F\n+ 1 HomeScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeScreenKt$HomeScreen$8$1\n*L\n148#1:477,2\n*E\n"})
final class HomeScreenKt$HomeScreen$8$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ SnapshotStateMap<String, Integer> $focusedIndexes;
    private /* synthetic */ HomeFocusMemory $memory;
    private /* synthetic */ Map<String, List<Integer>> $idsBySection;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    HomeScreenKt$HomeScreen$8$1(SnapshotStateMap<String, Integer> snapshotStateMap, HomeFocusMemory $memory, Map<String, ? extends List<Integer>> map, Continuation<? super HomeScreenKt$HomeScreen$8$1> continuation) {
        super(2, continuation);
        this.$focusedIndexes = snapshotStateMap;
        this.$memory = $memory;
        this.$idsBySection = map;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new HomeScreenKt$HomeScreen$8$1(this.$focusedIndexes, this.$memory, this.$idsBySection, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        Map $this$forEach$iv = this.$focusedIndexes;
        HomeFocusMemory homeFocusMemory = this.$memory;
        Map<String, List<Integer>> map = this.$idsBySection;
        for (Map.Entry entry : $this$forEach$iv.entrySet()) {
            String id = (String) entry.getKey();
            int index = ((Number) entry.getValue()).intValue();
            List<Integer> list = map.get(id);
            homeFocusMemory.setIndex(id, index, list != null ? (Integer) CollectionsKt.getOrNull(list, index) : null);
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
