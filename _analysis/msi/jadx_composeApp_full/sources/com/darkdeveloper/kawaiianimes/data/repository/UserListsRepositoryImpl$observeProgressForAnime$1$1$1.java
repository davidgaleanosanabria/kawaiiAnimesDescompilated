package com.darkdeveloper.kawaiianimes.data.repository;

import app.cash.sqldelight.Query;
import com.darkdeveloper.kawaiianimes.db.WatchProgressEntity;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$observeProgressForAnime$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$observeProgressForAnime$1$1$1", v = 2)
final class UserListsRepositoryImpl$observeProgressForAnime$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WatchProgress>, Object> {
    private int label;
    private /* synthetic */ Query<WatchProgressEntity> $query;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$observeProgressForAnime$1$1$1(Query<WatchProgressEntity> query, Continuation<? super UserListsRepositoryImpl$observeProgressForAnime$1$1$1> continuation) {
        super(2, continuation);
        this.$query = query;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new UserListsRepositoryImpl$observeProgressForAnime$1$1$1(this.$query, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super WatchProgress> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        WatchProgressEntity e = (WatchProgressEntity) this.$query.executeAsOneOrNull();
        if (e != null) {
            return new WatchProgress(e.getEpisode_id(), e.getAnime_id(), e.getEpisode_number(), e.getPosition_ms(), e.getDuration_ms(), e.getCompleted(), e.getUpdated_at());
        }
        return null;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
