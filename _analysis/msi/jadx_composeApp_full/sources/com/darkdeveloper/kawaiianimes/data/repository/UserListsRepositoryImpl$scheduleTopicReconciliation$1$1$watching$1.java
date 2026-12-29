package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.data.firebase.FirebaseTopics;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$scheduleTopicReconciliation$1$1$watching$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$scheduleTopicReconciliation$1$1$watching$1", v = 2)
@SourceDebugExtension({"SMAP\nUserListsRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserListsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$scheduleTopicReconciliation$1$1$watching$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1196:1\n1820#2,3:1197\n*S KotlinDebug\n*F\n+ 1 UserListsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$scheduleTopicReconciliation$1$1$watching$1\n*L\n910#1:1197,3\n*E\n"})
final class UserListsRepositoryImpl$scheduleTopicReconciliation$1$1$watching$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Set<String>>, Object> {
    private int label;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    private /* synthetic */ int $uid;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$scheduleTopicReconciliation$1$1$watching$1(UserListsRepositoryImpl $receiver, int $uid, Continuation<? super UserListsRepositoryImpl$scheduleTopicReconciliation$1$1$watching$1> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$uid = $uid;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new UserListsRepositoryImpl$scheduleTopicReconciliation$1$1$watching$1(this.this$0, this.$uid, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Set<String>> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        Iterable $this$mapTo$iv = this.this$0.getQueries().selectWatching(this.$uid).executeAsList();
        Collection destination$iv = (Set) new LinkedHashSet();
        FirebaseTopics firebaseTopics = FirebaseTopics.INSTANCE;
        for (Object item$iv : $this$mapTo$iv) {
            int p0 = ((Number) item$iv).intValue();
            destination$iv.add(FirebaseTopics.anime(p0));
        }
        return destination$iv;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
