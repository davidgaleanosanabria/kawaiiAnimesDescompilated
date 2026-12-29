package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.db.SelectWithLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$getWithLanguage$$inlined$map$1.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\t"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1"})
@SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,111:1\n46#2,4:112\n*E\n"})
public final class AnimeRepositoryImpl$getWithLanguage$$inlined$map$1 implements Flow<List<? extends AnimeWithCount>> {
    private /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getWithLanguage$$inlined$map$1$1, reason: invalid class name */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$getWithLanguage$$inlined$map$1$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
    @DebugMetadata(f = "AnimeRepositoryImpl.kt", l = {112}, nl = {115}, i = {0, 0, 0}, s = {"L$0", "L$1", "L$2"}, n = {"collector", "$completion", "$this$unsafeTransform_u24lambda_u240"}, m = "collect", c = "com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getWithLanguage$$inlined$map$1", v = 2)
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
            return AnimeRepositoryImpl$getWithLanguage$$inlined$map$1.this.collect(null, (Continuation) this);
        }
    }

    public AnimeRepositoryImpl$getWithLanguage$$inlined$map$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getWithLanguage$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: Emitters.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$getWithLanguage$$inlined$map$1$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,216:1\n50#2:217\n312#3:218\n313#3,12:222\n325#3,7:241\n332#3,6:262\n338#3:269\n1745#4:219\n1820#4,2:220\n1745#4:234\n1820#4,3:235\n777#4:238\n873#4,2:239\n1801#4,10:248\n2199#4:258\n2200#4:260\n1811#4:261\n1822#4:268\n1#5:259\n*S KotlinDebug\n*F\n+ 1 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl\n*L\n312#1:219\n312#1:220,2\n324#1:234\n324#1:235,3\n324#1:238\n324#1:239,2\n331#1:248,10\n331#1:258\n331#1:260\n331#1:261\n312#1:268\n331#1:259\n*E\n"})
    public static final class AnonymousClass2<T> implements FlowCollector {
        private /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getWithLanguage$$inlined$map$1$2$1, reason: invalid class name */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$getWithLanguage$$inlined$map$1$2$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
        @DebugMetadata(f = "AnimeRepositoryImpl.kt", l = {217}, nl = {47}, i = {0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3"}, n = {"value", "$completion", "value", "$this$map_u24lambda_u240"}, m = "emit", c = "com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$getWithLanguage$$inlined$map$1$2", v = 2)
        public static final class AnonymousClass1 extends ContinuationImpl {
            Object L$0;
            /* synthetic */ Object result;
            int label;
            Object L$1;
            Object L$2;
            Object L$3;
            private Object L$4;
            private int I$0;

            public AnonymousClass1(Continuation $completion) {
                super($completion);
            }

            public final Object invokeSuspend(Object $result) {
                this.result = $result;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, (Continuation) this);
            }
        }

        public AnonymousClass2(FlowCollector $receiver) {
            this.$this_unsafeFlow = $receiver;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0024  */
        /* JADX WARN: Multi-variable type inference failed */
        public final Object emit(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1;
            List listEmptyList;
            List listEmptyList2;
            List listSplit$default;
            List listSplit$default2;
            if (continuation instanceof AnonymousClass1) {
                AnonymousClass1 anonymousClass2 = (AnonymousClass1) continuation;
                anonymousClass1 = anonymousClass2;
                if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.label -= Integer.MIN_VALUE;
                } else {
                    anonymousClass1 = new AnonymousClass1(continuation);
                }
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
            Object obj2 = anonymousClass1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj2);
                    FlowCollector flowCollector = this.$this_unsafeFlow;
                    AnonymousClass1 anonymousClass3 = anonymousClass1;
                    List<SelectWithLanguage> list = (List) obj;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (SelectWithLanguage selectWithLanguage : list) {
                        int id = selectWithLanguage.getId();
                        String name = selectWithLanguage.getName();
                        String name_alternative = selectWithLanguage.getName_alternative();
                        String banner = selectWithLanguage.getBanner();
                        String poster = selectWithLanguage.getPoster();
                        String overview = selectWithLanguage.getOverview();
                        String aired = selectWithLanguage.getAired();
                        AnimeType.Companion companion = AnimeType.INSTANCE;
                        AnimeType animeTypeFromString = AnimeType.Companion.fromString(selectWithLanguage.getType());
                        AnimeStatus.Companion companion2 = AnimeStatus.INSTANCE;
                        AnimeStatus animeStatusFromInt = AnimeStatus.Companion.fromInt(selectWithLanguage.getStatus());
                        String genres = selectWithLanguage.getGenres();
                        if (genres == null || (listSplit$default2 = StringsKt.split$default(genres, new String[]{","}, false, 0, 6, (Object) null)) == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            List list2 = listSplit$default2;
                            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                            Iterator<T> it = list2.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(StringsKt.trim((String) it.next()).toString());
                            }
                            ArrayList arrayList3 = arrayList2;
                            ArrayList arrayList4 = new ArrayList();
                            for (T t : arrayList3) {
                                if (((String) t).length() > 0) {
                                    arrayList4.add(t);
                                }
                            }
                            ArrayList arrayList5 = arrayList4;
                            id = id;
                            name = name;
                            name_alternative = name_alternative;
                            banner = banner;
                            poster = poster;
                            overview = overview;
                            aired = aired;
                            animeTypeFromString = animeTypeFromString;
                            animeStatusFromInt = animeStatusFromInt;
                            listEmptyList = arrayList5;
                        }
                        String rating = selectWithLanguage.getRating();
                        double vote_average = selectWithLanguage.getVote_average();
                        String season = selectWithLanguage.getSeason();
                        int broadcast = selectWithLanguage.getBroadcast();
                        Integer prequel = selectWithLanguage.getPrequel();
                        Integer sequel = selectWithLanguage.getSequel();
                        String related = selectWithLanguage.getRelated();
                        if (related == null || (listSplit$default = StringsKt.split$default(related, new String[]{","}, false, 0, 6, (Object) null)) == null) {
                            listEmptyList2 = CollectionsKt.emptyList();
                        } else {
                            List list3 = listEmptyList;
                            AnimeStatus animeStatus = animeStatusFromInt;
                            AnimeType animeType = animeTypeFromString;
                            String str = aired;
                            String str2 = overview;
                            String str3 = poster;
                            String str4 = banner;
                            String str5 = name_alternative;
                            String str6 = name;
                            int i = id;
                            ArrayList arrayList6 = new ArrayList();
                            Iterator<T> it2 = listSplit$default.iterator();
                            while (it2.hasNext()) {
                                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((String) it2.next()).toString());
                                if (intOrNull != null) {
                                    arrayList6.add(intOrNull);
                                }
                            }
                            ArrayList arrayList7 = arrayList6;
                            id = i;
                            name = str6;
                            name_alternative = str5;
                            banner = str4;
                            poster = str3;
                            overview = str2;
                            aired = str;
                            animeTypeFromString = animeType;
                            animeStatusFromInt = animeStatus;
                            listEmptyList = list3;
                            rating = rating;
                            vote_average = vote_average;
                            season = season;
                            broadcast = broadcast;
                            prequel = prequel;
                            sequel = sequel;
                            listEmptyList2 = arrayList7;
                        }
                        double d = vote_average;
                        String str7 = rating;
                        List list4 = listEmptyList;
                        AnimeStatus animeStatus2 = animeStatusFromInt;
                        AnimeType animeType2 = animeTypeFromString;
                        String str8 = aired;
                        String str9 = overview;
                        String str10 = poster;
                        String str11 = banner;
                        String str12 = name_alternative;
                        String str13 = name;
                        int i2 = id;
                        arrayList.add(new AnimeWithCount(new Anime(i2, str13, str12, str11, str10, str9, str8, animeType2, animeStatus2, list4, str7, d, season, broadcast, prequel, sequel, listEmptyList2, selectWithLanguage.getViews(), selectWithLanguage.getUpdated_at(), (int) selectWithLanguage.getEpisode_count()), (int) selectWithLanguage.getEpisode_count()));
                    }
                    AnonymousClass1 anonymousClass4 = anonymousClass1;
                    anonymousClass4.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass3);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    anonymousClass1.label = 1;
                    if (flowCollector.emit(arrayList, anonymousClass4) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    Object obj3 = anonymousClass1.L$2;
                    Object obj4 = anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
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
                Flow flow = this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass3 = new AnonymousClass2(collector);
                AnonymousClass1 anonymousClass4 = anonymousClass1;
                anonymousClass4.L$0 = SpillingKt.nullOutSpilledVariable(collector);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(collector);
                anonymousClass1.label = 1;
                if (flow.collect(anonymousClass3, anonymousClass4) == coroutine_suspended) {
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
