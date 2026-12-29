package com.darkdeveloper.kawaiianimes.ui.home;

import com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HomeViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeViewModel$homeState$11$recommendations$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/ui/home/HomeRecommendations;", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "HomeViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$homeState$11$recommendations$1", v = 2)
final class HomeViewModel$homeState$11$recommendations$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HomeRecommendations>, Object> {
    private int label;
    private /* synthetic */ List<Object>[] $values;
    private /* synthetic */ List<KeepWatchingItem> $keepWatching;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeViewModel$homeState$11$recommendations$1(List<Object>[] listArr, List<KeepWatchingItem> list, Continuation<? super HomeViewModel$homeState$11$recommendations$1> continuation) {
        super(2, continuation);
        this.$values = listArr;
        this.$keepWatching = list;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new HomeViewModel$homeState$11$recommendations$1(this.$values, this.$keepWatching, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super HomeRecommendations> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        HomeRecommendationEngine homeRecommendationEngine = HomeRecommendationEngine.INSTANCE;
        List<Object> list = this.$values[7];
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.AnimeRecommendationCandidate>");
        List<KeepWatchingItem> list2 = this.$keepWatching;
        List<Object> list3 = this.$values[8];
        Intrinsics.checkNotNull(list3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>");
        List<Object> list4 = this.$values[9];
        Intrinsics.checkNotNull(list4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>");
        List<Object> list5 = this.$values[10];
        Intrinsics.checkNotNull(list5, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>");
        List<Object> list6 = this.$values[11];
        Intrinsics.checkNotNull(list6, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.SearchedAnime>");
        return homeRecommendationEngine.build(list, list2, list3, list4, list5, list6);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
