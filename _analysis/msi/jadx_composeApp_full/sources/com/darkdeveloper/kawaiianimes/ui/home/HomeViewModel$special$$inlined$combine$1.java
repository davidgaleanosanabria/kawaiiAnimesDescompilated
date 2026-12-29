package com.darkdeveloper.kawaiianimes.ui.home;

import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeRecommendationCandidate;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetRelatedAnimesUseCase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeViewModel$special$$inlined$combine$1.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\b"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$$inlined$unsafeFlow$2"})
@SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,111:1\n234#2,2:112\n*E\n"})
public final class HomeViewModel$special$$inlined$combine$1 implements Flow<HomeUiState> {
    private /* synthetic */ Flow[] $flows$inlined;
    private /* synthetic */ HomeViewModel this$0;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$special$$inlined$combine$1$1, reason: invalid class name */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeViewModel$special$$inlined$combine$1$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
    @DebugMetadata(f = "HomeViewModel.kt", l = {112}, nl = {113}, i = {0, 0, 0}, s = {"L$0", "L$1", "L$2"}, n = {"collector", "$completion", "$this$combine_u24lambda_u244"}, m = "collect", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$special$$inlined$combine$1", v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;
        Object L$0;
        Object L$1;
        Object L$2;

        public AnonymousClass1(Continuation $completion) {
            super($completion);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel$special$$inlined$combine$1.this.collect(null, (Continuation) this);
        }
    }

    public HomeViewModel$special$$inlined$combine$1(Flow[] flowArr, HomeViewModel homeViewModel) {
        this.$flows$inlined = flowArr;
        this.this$0 = homeViewModel;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$special$$inlined$combine$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: Zip.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeViewModel$special$$inlined$combine$1$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 48, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H\n¨\u0006\u0007"}, d2 = {"<anonymous>", "", "R", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$5$2"})
    @DebugMetadata(f = "HomeViewModel.kt", l = {331, 346, 234}, nl = {340, 347, -1}, i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1"}, n = {"$this$combineInternal", "it", "$completion", "values", "currentUser", "keepWatching", "$this$combineInternal", "it", "$completion", "values", "currentUser", "recommendations", "keepWatching", "ids", "$this$combineInternal", "it"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$special$$inlined$combine$1$3", v = 2)
    @SourceDebugExtension({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combine$5$2\n+ 2 HomeViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeViewModel\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Logger.kt\nco/touchlab/kermit/Logger\n+ 5 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,328:1\n137#2,12:329\n149#2,2:345\n151#2,4:353\n155#2,3:369\n158#2:386\n162#2,14:401\n159#2,18:415\n1745#3:341\n1820#3,3:342\n1379#3,2:347\n1408#3,4:349\n1801#3,10:372\n2199#3:382\n2200#3:384\n1811#3:385\n1801#3,10:387\n2199#3:397\n2200#3:399\n1811#3:400\n164#4,2:357\n166#4:368\n31#5,9:359\n1#6:383\n1#6:398\n*S KotlinDebug\n*F\n+ 1 HomeViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeViewModel\n*L\n148#1:341\n148#1:342,3\n150#1:347,2\n150#1:349,4\n157#1:372,10\n157#1:382\n157#1:384\n157#1:385\n158#1:387,10\n158#1:397\n158#1:399\n158#1:400\n154#1:357,2\n154#1:368\n154#1:359,9\n157#1:383\n158#1:398\n*E\n"})
    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super HomeUiState>, List<? extends Object>[], Continuation<? super Unit>, Object> {
        private FlowCollector L$2$5f790d9c;
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ Object L$1;
        private /* synthetic */ HomeViewModel this$0;
        private Object L$3;
        private Object L$4;
        private User L$5$5f790d9c;
        private Object L$6;
        private Object L$7;
        private Object L$8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Continuation $completion, HomeViewModel homeViewModel) {
            super(3, $completion);
            this.this$0 = homeViewModel;
        }

        private Object invoke(FlowCollector<? super HomeUiState> flowCollector, List<? extends Object>[] listArr, Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation, this.this$0);
            anonymousClass3.L$0 = flowCollector;
            anonymousClass3.L$1 = listArr;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0130 A[LOOP:0: B:10:0x0126->B:12:0x0130, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:17:0x01b8  */
        /* JADX WARN: Code duplicated, block: B:24:0x0237 A[Catch: CancellationException -> 0x0266, Exception -> 0x026a, LOOP:1: B:22:0x022d->B:24:0x0237, LOOP_END, TryCatch #2 {CancellationException -> 0x0266, Exception -> 0x026a, blocks: (B:14:0x0162, B:21:0x01fd, B:22:0x022d, B:24:0x0237, B:20:0x01f8), top: B:70:0x0019 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x02d7  */
        /* JADX WARN: Code duplicated, block: B:41:0x0347  */
        /* JADX WARN: Code duplicated, block: B:47:0x03fc  */
        /* JADX WARN: Code duplicated, block: B:48:0x0402  */
        /* JADX WARN: Code duplicated, block: B:51:0x0424  */
        /* JADX WARN: Code duplicated, block: B:52:0x0428  */
        /* JADX WARN: Code duplicated, block: B:55:0x042e  */
        /* JADX WARN: Code duplicated, block: B:56:0x0432  */
        /* JADX WARN: Code duplicated, block: B:59:0x043a  */
        /* JADX WARN: Code duplicated, block: B:60:0x043e  */
        /* JADX WARN: Code duplicated, block: B:63:0x0490  */
        /* JADX WARN: Code duplicated, block: B:73:0x025f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:75:0x02fe A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:77:0x02cd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:80:0x036e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:82:0x033d A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v148, types: [boolean] */
        /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v8, types: [int] */
        public final Object invokeSuspend(Object $result) {
            Map mapEmptyMap;
            Map selected;
            Collection destination$iv$iv;
            Iterator it;
            List becauseYouWatched;
            Collection destination$iv$iv2;
            Iterator it2;
            List newForYou;
            List list;
            List list2;
            List list3;
            List list4;
            List list5;
            List list6;
            String becauseYouWatchedTitle;
            boolean zIsEmpty;
            boolean zIsEmpty2;
            boolean zIsPremium;
            User user;
            String email;
            String str;
            List list7;
            boolean z;
            boolean z2;
            boolean z3;
            FlowCollector flowCollector;
            Anime anime;
            Anime anime2;
            List keepWatching;
            HomeRecommendations recommendations;
            User currentUser;
            List[] values;
            FlowCollector flowCollector2;
            Object objInvoke;
            Continuation $completion;
            Object objWithContext;
            Map destination$iv$iv3;
            Iterator it3;
            Collection destination$iv$iv4;
            FlowCollector $this$combineInternal = (FlowCollector) this.L$0;
            Object[] it4 = (Object[]) this.L$1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? HasNext = this.label;
            try {
                switch (HasNext) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        flowCollector2 = $this$combineInternal;
                        $completion = (Continuation) this;
                        values = (List[]) it4;
                        currentUser = this.this$0.sessionManager.getCurrentUser();
                        List list8 = values[0];
                        Intrinsics.checkNotNull(list8, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem>");
                        keepWatching = list8;
                        CoroutineContext coroutineContext = Dispatchers.getDefault();
                        HomeViewModel$homeState$11$recommendations$1 homeViewModel$homeState$11$recommendations$1 = new HomeViewModel$homeState$11$recommendations$1(values, keepWatching, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$combineInternal);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(it4);
                        this.L$2$5f790d9c = flowCollector2;
                        this.L$3 = SpillingKt.nullOutSpilledVariable($completion);
                        this.L$4 = values;
                        this.L$5$5f790d9c = currentUser;
                        this.L$6 = keepWatching;
                        this.label = 1;
                        objWithContext = BuildersKt.withContext(coroutineContext, homeViewModel$homeState$11$recommendations$1, this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        HomeRecommendations homeRecommendations = (HomeRecommendations) objWithContext;
                        recommendations = homeRecommendations;
                        Iterable $this$map$iv = CollectionsKt.plus(homeRecommendations.getBecauseYouWatched(), recommendations.getNewForYou());
                        destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            destination$iv$iv4.add(Boxing.boxInt(((AnimeRecommendationCandidate) item$iv$iv).getId()));
                        }
                        List<Integer> listDistinct = CollectionsKt.distinct((List) destination$iv$iv4);
                        GetRelatedAnimesUseCase getRelatedAnimesUseCase = this.this$0.getRecommendationAnimes;
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$combineInternal);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(it4);
                        this.L$2$5f790d9c = flowCollector2;
                        this.L$3 = SpillingKt.nullOutSpilledVariable($completion);
                        this.L$4 = values;
                        this.L$5$5f790d9c = currentUser;
                        this.L$6 = recommendations;
                        this.L$7 = keepWatching;
                        this.L$8 = SpillingKt.nullOutSpilledVariable(listDistinct);
                        this.label = 2;
                        objInvoke = getRelatedAnimesUseCase.invoke(listDistinct, this);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Iterable $this$associateBy$iv = (Iterable) objInvoke;
                        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
                        destination$iv$iv3 = new LinkedHashMap(capacity$iv);
                        it3 = $this$associateBy$iv.iterator();
                        while (true) {
                            HasNext = it3.hasNext();
                            if (HasNext == 0) {
                                mapEmptyMap = destination$iv$iv3;
                                selected = mapEmptyMap;
                                Iterable $this$mapNotNullTo$iv$iv = recommendations.getBecauseYouWatched();
                                destination$iv$iv = new ArrayList();
                                it = $this$mapNotNullTo$iv$iv.iterator();
                                while (it.hasNext()) {
                                    anime2 = (Anime) selected.get(Boxing.boxInt(((AnimeRecommendationCandidate) it.next()).getId()));
                                    if (anime2 != null) {
                                        destination$iv$iv.add(anime2);
                                    }
                                }
                                becauseYouWatched = (List) destination$iv$iv;
                                Iterable $this$mapNotNullTo$iv$iv2 = recommendations.getNewForYou();
                                destination$iv$iv2 = new ArrayList();
                                it2 = $this$mapNotNullTo$iv$iv2.iterator();
                                while (it2.hasNext()) {
                                    anime = (Anime) selected.get(Boxing.boxInt(((AnimeRecommendationCandidate) it2.next()).getId()));
                                    if (anime != null) {
                                        destination$iv$iv2.add(anime);
                                    }
                                }
                                newForYou = (List) destination$iv$iv2;
                                list = values[1];
                                Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.EpisodeWithAnime>");
                                list2 = values[2];
                                Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>");
                                list3 = values[3];
                                Intrinsics.checkNotNull(list3, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount>");
                                list4 = values[4];
                                Intrinsics.checkNotNull(list4, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount>");
                                list5 = values[5];
                                Intrinsics.checkNotNull(list5, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>");
                                list6 = values[6];
                                Intrinsics.checkNotNull(list6, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>");
                                becauseYouWatchedTitle = recommendations.getBecauseYouWatchedTitle();
                                zIsEmpty = becauseYouWatched.isEmpty();
                                zIsEmpty2 = newForYou.isEmpty();
                                zIsPremium = this.this$0.sessionManager.isPremium();
                                user = currentUser;
                                if (user != null) {
                                    email = user.getEmail();
                                } else {
                                    email = null;
                                }
                                str = email;
                                list7 = keepWatching;
                                if (zIsEmpty) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (zIsEmpty2) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (zIsPremium) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                flowCollector = flowCollector2;
                                this.L$0 = SpillingKt.nullOutSpilledVariable($this$combineInternal);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(it4);
                                this.L$2$5f790d9c = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$5$5f790d9c = null;
                                this.L$6 = null;
                                this.L$7 = null;
                                this.L$8 = null;
                                this.label = 3;
                                if (flowCollector.emit(new HomeUiState(true, list7, list, list2, list3, list4, list6, list5, becauseYouWatchedTitle, becauseYouWatched, newForYou, z, z2, false, null, z3, str, 24576), (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            }
                            Object element$iv$iv = it3.next();
                            Anime p0 = (Anime) element$iv$iv;
                            destination$iv$iv3.put(Boxing.boxInt(p0.getId()), element$iv$iv);
                        }
                        break;
                    case 1:
                        keepWatching = (List) this.L$6;
                        currentUser = this.L$5$5f790d9c;
                        values = (List[]) this.L$4;
                        $completion = (Continuation) this.L$3;
                        flowCollector2 = this.L$2$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        objWithContext = $result;
                        HomeRecommendations homeRecommendations2 = (HomeRecommendations) objWithContext;
                        recommendations = homeRecommendations2;
                        Iterable $this$map$iv2 = CollectionsKt.plus(homeRecommendations2.getBecauseYouWatched(), recommendations.getNewForYou());
                        destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                        while (r0.hasNext()) {
                            destination$iv$iv4.add(Boxing.boxInt(((AnimeRecommendationCandidate) item$iv$iv).getId()));
                        }
                        List<Integer> listDistinct2 = CollectionsKt.distinct((List) destination$iv$iv4);
                        GetRelatedAnimesUseCase getRelatedAnimesUseCase2 = this.this$0.getRecommendationAnimes;
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$combineInternal);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(it4);
                        this.L$2$5f790d9c = flowCollector2;
                        this.L$3 = SpillingKt.nullOutSpilledVariable($completion);
                        this.L$4 = values;
                        this.L$5$5f790d9c = currentUser;
                        this.L$6 = recommendations;
                        this.L$7 = keepWatching;
                        this.L$8 = SpillingKt.nullOutSpilledVariable(listDistinct2);
                        this.label = 2;
                        objInvoke = getRelatedAnimesUseCase2.invoke(listDistinct2, this);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Iterable $this$associateBy$iv2 = (Iterable) objInvoke;
                        int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv2, 10)), 16);
                        destination$iv$iv3 = new LinkedHashMap(capacity$iv2);
                        it3 = $this$associateBy$iv2.iterator();
                        while (true) {
                            HasNext = it3.hasNext();
                            if (HasNext == 0) {
                                mapEmptyMap = destination$iv$iv3;
                                selected = mapEmptyMap;
                                Iterable $this$mapNotNullTo$iv$iv3 = recommendations.getBecauseYouWatched();
                                destination$iv$iv = new ArrayList();
                                it = $this$mapNotNullTo$iv$iv3.iterator();
                                while (it.hasNext()) {
                                    anime2 = (Anime) selected.get(Boxing.boxInt(((AnimeRecommendationCandidate) it.next()).getId()));
                                    if (anime2 != null) {
                                        destination$iv$iv.add(anime2);
                                    }
                                }
                                becauseYouWatched = (List) destination$iv$iv;
                                Iterable $this$mapNotNullTo$iv$iv4 = recommendations.getNewForYou();
                                destination$iv$iv2 = new ArrayList();
                                it2 = $this$mapNotNullTo$iv$iv4.iterator();
                                while (it2.hasNext()) {
                                    anime = (Anime) selected.get(Boxing.boxInt(((AnimeRecommendationCandidate) it2.next()).getId()));
                                    if (anime != null) {
                                        destination$iv$iv2.add(anime);
                                    }
                                }
                                newForYou = (List) destination$iv$iv2;
                                list = values[1];
                                Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.EpisodeWithAnime>");
                                list2 = values[2];
                                Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>");
                                list3 = values[3];
                                Intrinsics.checkNotNull(list3, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount>");
                                list4 = values[4];
                                Intrinsics.checkNotNull(list4, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount>");
                                list5 = values[5];
                                Intrinsics.checkNotNull(list5, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>");
                                list6 = values[6];
                                Intrinsics.checkNotNull(list6, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>");
                                becauseYouWatchedTitle = recommendations.getBecauseYouWatchedTitle();
                                zIsEmpty = becauseYouWatched.isEmpty();
                                zIsEmpty2 = newForYou.isEmpty();
                                zIsPremium = this.this$0.sessionManager.isPremium();
                                user = currentUser;
                                if (user != null) {
                                    email = user.getEmail();
                                } else {
                                    email = null;
                                }
                                str = email;
                                list7 = keepWatching;
                                if (zIsEmpty) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (zIsEmpty2) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (zIsPremium) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                flowCollector = flowCollector2;
                                this.L$0 = SpillingKt.nullOutSpilledVariable($this$combineInternal);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(it4);
                                this.L$2$5f790d9c = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$5$5f790d9c = null;
                                this.L$6 = null;
                                this.L$7 = null;
                                this.L$8 = null;
                                this.label = 3;
                                if (flowCollector.emit(new HomeUiState(true, list7, list, list2, list3, list4, list6, list5, becauseYouWatchedTitle, becauseYouWatched, newForYou, z, z2, false, null, z3, str, 24576), (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            }
                            Object element$iv$iv2 = it3.next();
                            Anime p1 = (Anime) element$iv$iv2;
                            destination$iv$iv3.put(Boxing.boxInt(p1.getId()), element$iv$iv2);
                        }
                        break;
                    case 2:
                        keepWatching = (List) this.L$7;
                        recommendations = (HomeRecommendations) this.L$6;
                        currentUser = this.L$5$5f790d9c;
                        values = (List[]) this.L$4;
                        flowCollector2 = this.L$2$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        objInvoke = $result;
                        Iterable $this$associateBy$iv3 = (Iterable) objInvoke;
                        int capacity$iv3 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv3, 10)), 16);
                        destination$iv$iv3 = new LinkedHashMap(capacity$iv3);
                        it3 = $this$associateBy$iv3.iterator();
                        while (true) {
                            HasNext = it3.hasNext();
                            if (HasNext == 0) {
                                mapEmptyMap = destination$iv$iv3;
                                selected = mapEmptyMap;
                                Iterable $this$mapNotNullTo$iv$iv5 = recommendations.getBecauseYouWatched();
                                destination$iv$iv = new ArrayList();
                                it = $this$mapNotNullTo$iv$iv5.iterator();
                                while (it.hasNext()) {
                                    anime2 = (Anime) selected.get(Boxing.boxInt(((AnimeRecommendationCandidate) it.next()).getId()));
                                    if (anime2 != null) {
                                        destination$iv$iv.add(anime2);
                                    }
                                }
                                becauseYouWatched = (List) destination$iv$iv;
                                Iterable $this$mapNotNullTo$iv$iv6 = recommendations.getNewForYou();
                                destination$iv$iv2 = new ArrayList();
                                it2 = $this$mapNotNullTo$iv$iv6.iterator();
                                while (it2.hasNext()) {
                                    anime = (Anime) selected.get(Boxing.boxInt(((AnimeRecommendationCandidate) it2.next()).getId()));
                                    if (anime != null) {
                                        destination$iv$iv2.add(anime);
                                    }
                                }
                                newForYou = (List) destination$iv$iv2;
                                list = values[1];
                                Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.EpisodeWithAnime>");
                                list2 = values[2];
                                Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>");
                                list3 = values[3];
                                Intrinsics.checkNotNull(list3, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount>");
                                list4 = values[4];
                                Intrinsics.checkNotNull(list4, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount>");
                                list5 = values[5];
                                Intrinsics.checkNotNull(list5, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>");
                                list6 = values[6];
                                Intrinsics.checkNotNull(list6, "null cannot be cast to non-null type kotlin.collections.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>");
                                becauseYouWatchedTitle = recommendations.getBecauseYouWatchedTitle();
                                zIsEmpty = becauseYouWatched.isEmpty();
                                zIsEmpty2 = newForYou.isEmpty();
                                zIsPremium = this.this$0.sessionManager.isPremium();
                                user = currentUser;
                                if (user != null) {
                                    email = user.getEmail();
                                } else {
                                    email = null;
                                }
                                str = email;
                                list7 = keepWatching;
                                if (zIsEmpty) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (zIsEmpty2) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (zIsPremium) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                flowCollector = flowCollector2;
                                this.L$0 = SpillingKt.nullOutSpilledVariable($this$combineInternal);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(it4);
                                this.L$2$5f790d9c = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$5$5f790d9c = null;
                                this.L$6 = null;
                                this.L$7 = null;
                                this.L$8 = null;
                                this.label = 3;
                                if (flowCollector.emit(new HomeUiState(true, list7, list, list2, list3, list4, list6, list5, becauseYouWatchedTitle, becauseYouWatched, newForYou, z, z2, false, null, z3, str, 24576), (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            }
                            Object element$iv$iv3 = it3.next();
                            Anime p2 = (Anime) element$iv$iv3;
                            destination$iv$iv3.put(Boxing.boxInt(p2.getId()), element$iv$iv3);
                        }
                        break;
                    case 3:
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (CancellationException e) {
                throw HasNext;
            } catch (Exception error) {
                BaseLogger baseLogger = this.this$0.log;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error);
                mapEmptyMap = MapsKt.emptyMap();
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3((Continuation) p3, this.this$0);
            anonymousClass3.L$0 = (FlowCollector) p1;
            anonymousClass3.L$1 = (Object[]) p2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final Object collect(FlowCollector collector, Continuation $completion) {
        AnonymousClass1 anonymousClass1;
        if ($completion instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass2 = (AnonymousClass1) $completion;
            anonymousClass1 = anonymousClass2;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1($completion);
            }
        } else {
            anonymousClass1 = new AnonymousClass1($completion);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow[] flowArr = this.$flows$inlined;
                final Flow[] flowArr2 = this.$flows$inlined;
                Function0<List<? extends Object>[]> function0 = new Function0<List<? extends Object>[]>() { // from class: com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel$special$$inlined$combine$1.2
                    private List<? extends Object>[] invoke() {
                        return new List[flowArr2.length];
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final /* bridge */ /* synthetic */ Object m1268invoke() {
                        return new List[flowArr2.length];
                    }
                };
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(null, this.this$0);
                AnonymousClass1 anonymousClass4 = anonymousClass1;
                anonymousClass4.L$0 = SpillingKt.nullOutSpilledVariable(collector);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(collector);
                anonymousClass1.label = 1;
                if (CombineKt.combineInternal(collector, flowArr, function0, anonymousClass3, anonymousClass4) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
