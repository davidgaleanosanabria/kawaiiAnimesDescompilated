package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$progressDelivery$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\n"}, d2 = {"<anonymous>", "", "uid", "", "items", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;"})
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {89}, nl = {90}, i = {0, 0}, s = {"L$0", "I$0"}, n = {"items", "uid"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$progressDelivery$2", v = 2)
@SourceDebugExtension({"SMAP\nUserListsRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserListsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$progressDelivery$2\n+ 2 Json.kt\nkotlinx/serialization/json/Json\n*L\n1#1,1196:1\n205#2:1197\n*S KotlinDebug\n*F\n+ 1 UserListsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$progressDelivery$2\n*L\n89#1:1197\n*E\n"})
final class UserListsRepositoryImpl$progressDelivery$2 extends SuspendLambda implements Function3<Integer, List<? extends WatchProgress>, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ int I$0;
    private /* synthetic */ Object L$0;
    private /* synthetic */ UserListsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$progressDelivery$2(UserListsRepositoryImpl $receiver, Continuation<? super UserListsRepositoryImpl$progressDelivery$2> continuation) {
        super(3, continuation);
        this.this$0 = $receiver;
    }

    private Object invoke(int p1, List<WatchProgress> list, Continuation<? super Unit> continuation) {
        UserListsRepositoryImpl$progressDelivery$2 userListsRepositoryImpl$progressDelivery$2 = new UserListsRepositoryImpl$progressDelivery$2(this.this$0, continuation);
        userListsRepositoryImpl$progressDelivery$2.I$0 = p1;
        userListsRepositoryImpl$progressDelivery$2.L$0 = list;
        return userListsRepositoryImpl$progressDelivery$2.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        String strEncodeToString;
        int uid = this.I$0;
        List items = (List) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AppSettingsRepository appSettingsRepository = this.this$0.appSettings;
                if (items.isEmpty()) {
                    strEncodeToString = null;
                } else {
                    Json this_$iv = UserListsRepositoryImpl.backupJson;
                    this_$iv.getSerializersModule();
                    strEncodeToString = this_$iv.encodeToString(new ArrayListSerializer(WatchProgress.INSTANCE.serializer()), items);
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(items);
                this.I$0 = uid;
                this.label = 1;
                if (appSettingsRepository.setPendingWatchProgress(uid, strEncodeToString, (Continuation) this) == coroutine_suspended) {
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

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        int iIntValue = ((Number) p1).intValue();
        UserListsRepositoryImpl$progressDelivery$2 userListsRepositoryImpl$progressDelivery$2 = new UserListsRepositoryImpl$progressDelivery$2(this.this$0, (Continuation) p3);
        userListsRepositoryImpl$progressDelivery$2.I$0 = iIntValue;
        userListsRepositoryImpl$progressDelivery$2.L$0 = (List) p2;
        return userListsRepositoryImpl$progressDelivery$2.invokeSuspend(Unit.INSTANCE);
    }
}
