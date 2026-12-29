package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HomeScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeScreenKt$HomeScreen$7$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "HomeScreen.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeScreenKt$HomeScreen$7$1", v = 2)
@SourceDebugExtension({"SMAP\nHomeScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeScreenKt$HomeScreen$7$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,476:1\n221#2,2:477\n*S KotlinDebug\n*F\n+ 1 HomeScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeScreenKt$HomeScreen$7$1\n*L\n143#1:477,2\n*E\n"})
final class HomeScreenKt$HomeScreen$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Map<String, List<Integer>> $idsBySection;
    private /* synthetic */ Set<String> $restored;
    private /* synthetic */ SnapshotStateMap<String, Integer> $focusedIndexes;
    private /* synthetic */ HomeFocusMemory $memory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    HomeScreenKt$HomeScreen$7$1(Map<String, ? extends List<Integer>> map, Set<String> set, SnapshotStateMap<String, Integer> snapshotStateMap, HomeFocusMemory $memory, Continuation<? super HomeScreenKt$HomeScreen$7$1> continuation) {
        super(2, continuation);
        this.$idsBySection = map;
        this.$restored = set;
        this.$focusedIndexes = snapshotStateMap;
        this.$memory = $memory;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new HomeScreenKt$HomeScreen$7$1(this.$idsBySection, this.$restored, this.$focusedIndexes, this.$memory, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        Map<String, List<Integer>> map = this.$idsBySection;
        Set<String> set = this.$restored;
        Map map2 = this.$focusedIndexes;
        HomeFocusMemory homeFocusMemory = this.$memory;
        for (Map.Entry<String, List<Integer>> entry : map.entrySet()) {
            String id = entry.getKey();
            List<Integer> value = entry.getValue();
            if ((!value.isEmpty()) && set.add(id)) {
                map2.put(id, Boxing.boxInt(homeFocusMemory.resolve(id, value)));
            }
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
