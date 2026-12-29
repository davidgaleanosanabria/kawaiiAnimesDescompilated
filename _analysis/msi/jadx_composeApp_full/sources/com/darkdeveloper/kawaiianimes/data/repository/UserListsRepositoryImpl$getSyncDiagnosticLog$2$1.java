package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.data.local.PlatformMigrationRescue;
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
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$getSyncDiagnosticLog$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$getSyncDiagnosticLog$2$1", v = 2)
final class UserListsRepositoryImpl$getSyncDiagnosticLog$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    private int label;

    UserListsRepositoryImpl$getSyncDiagnosticLog$2$1(Continuation<? super UserListsRepositoryImpl$getSyncDiagnosticLog$2$1> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new UserListsRepositoryImpl$getSyncDiagnosticLog$2$1(continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super String> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        PlatformMigrationRescue platformMigrationRescue = PlatformMigrationRescue.INSTANCE;
        String syncDiagnosticLog = PlatformMigrationRescue.getSyncDiagnosticLog();
        if (syncDiagnosticLog == null) {
            throw new IllegalStateException("No sync diagnostic log available");
        }
        return syncDiagnosticLog;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
