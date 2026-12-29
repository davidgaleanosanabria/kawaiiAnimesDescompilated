package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.db.SelectSearchCandidates;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.search.AnimeSearchMatcher;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AnimeRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$searchAnimes$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "AnimeRepositoryImpl.kt", l = {95}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"rankedIds"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$searchAnimes$2$1", v = 2)
@SourceDebugExtension({"SMAP\nAnimeRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$searchAnimes$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,428:1\n1745#2:429\n1820#2,3:430\n*S KotlinDebug\n*F\n+ 1 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$searchAnimes$2$1\n*L\n86#1:429\n86#1:430,3\n*E\n"})
final class AnimeRepositoryImpl$searchAnimes$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Anime>>, Object> {
    private Object L$0;
    private int label;
    private /* synthetic */ String $query;
    private /* synthetic */ List<SelectSearchCandidates> $rows;
    private /* synthetic */ AnimeRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnimeRepositoryImpl$searchAnimes$2$1(String $query, List<SelectSearchCandidates> list, AnimeRepositoryImpl $receiver, Continuation<? super AnimeRepositoryImpl$searchAnimes$2$1> continuation) {
        super(2, continuation);
        this.$query = $query;
        this.$rows = list;
        this.this$0 = $receiver;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new AnimeRepositoryImpl$searchAnimes$2$1(this.$query, this.$rows, this.this$0, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super List<Anime>> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AnimeSearchMatcher animeSearchMatcher = AnimeSearchMatcher.INSTANCE;
                String str = this.$query;
                Iterable $this$map$iv = this.$rows;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    SelectSearchCandidates row = (SelectSearchCandidates) item$iv$iv;
                    destination$iv$iv.add(new AnimeSearchMatcher.SearchCandidate(row.getId(), row.getName(), row.getName_alternative(), row.getViews()));
                }
                List<Integer> listRankCandidates = animeSearchMatcher.rankCandidates(str, (List) destination$iv$iv);
                AnimeRepositoryImpl animeRepositoryImpl = this.this$0;
                List listAccess$loadOrderedAnimesByIds = AnimeRepositoryImpl.access$loadOrderedAnimesByIds(this.this$0, listRankCandidates);
                this.L$0 = SpillingKt.nullOutSpilledVariable(listRankCandidates);
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnimeRepositoryImpl.C01372(listAccess$loadOrderedAnimesByIds, animeRepositoryImpl, null), (Continuation) this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objWithContext;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
