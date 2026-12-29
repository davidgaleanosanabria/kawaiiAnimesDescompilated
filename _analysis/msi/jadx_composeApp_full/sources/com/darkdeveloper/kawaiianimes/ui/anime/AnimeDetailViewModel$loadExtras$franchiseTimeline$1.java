package com.darkdeveloper.kawaiianimes.ui.anime;

import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AnimeDetailViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel$loadExtras$franchiseTimeline$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "id", ""})
@DebugMetadata(f = "AnimeDetailViewModel.kt", l = {180}, nl = {-1}, i = {0}, s = {"I$0"}, n = {"id"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel$loadExtras$franchiseTimeline$1", v = 2)
final class AnimeDetailViewModel$loadExtras$franchiseTimeline$1 extends SuspendLambda implements Function2<Integer, Continuation<? super Anime>, Object> {
    private int label;
    private /* synthetic */ int I$0;
    private /* synthetic */ AnimeDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnimeDetailViewModel$loadExtras$franchiseTimeline$1(AnimeDetailViewModel $receiver, Continuation<? super AnimeDetailViewModel$loadExtras$franchiseTimeline$1> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> animeDetailViewModel$loadExtras$franchiseTimeline$1 = new AnimeDetailViewModel$loadExtras$franchiseTimeline$1(this.this$0, continuation);
        animeDetailViewModel$loadExtras$franchiseTimeline$1.I$0 = ((Number) value).intValue();
        return animeDetailViewModel$loadExtras$franchiseTimeline$1;
    }

    private Object invoke(int p1, Continuation<? super Anime> continuation) {
        return create(Integer.valueOf(p1), continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object objInvoke;
        int id = this.I$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.I$0 = id;
                this.label = 1;
                objInvoke = this.this$0.getRelatedAnimes.invoke(CollectionsKt.listOf(Boxing.boxInt(id)), (Continuation) this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objInvoke = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return CollectionsKt.firstOrNull((List) objInvoke);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create(Integer.valueOf(((Number) p1).intValue()), (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
