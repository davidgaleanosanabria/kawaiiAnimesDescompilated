package com.darkdeveloper.kawaiianimes.ui.notifications;

import com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox;
import com.darkdeveloper.kawaiianimes.db.NotificationEntry;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: NotificationInboxButton.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/notifications/NotificationInboxButtonKt$NotificationInboxScreen$4$3$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""})
@DebugMetadata(f = "NotificationInboxButton.kt", l = {287}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButtonKt$NotificationInboxScreen$4$3$1$1$1", v = 2)
final class NotificationInboxButtonKt$NotificationInboxScreen$4$3$1$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ NotificationInbox $inbox;
    private /* synthetic */ NotificationEntry $message;
    private /* synthetic */ long $ownerId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotificationInboxButtonKt$NotificationInboxScreen$4$3$1$1$1(NotificationInbox $inbox, NotificationEntry $message, long $ownerId, Continuation<? super NotificationInboxButtonKt$NotificationInboxScreen$4$3$1$1$1> continuation) {
        super(1, continuation);
        this.$inbox = $inbox;
        this.$message = $message;
        this.$ownerId = $ownerId;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new NotificationInboxButtonKt$NotificationInboxScreen$4$3$1$1$1(this.$inbox, this.$message, this.$ownerId, continuation);
    }

    private Object invoke(Continuation<? super Unit> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (this.$inbox.delete(this.$message.getId(), this.$ownerId, (Continuation) this) == coroutine_suspended) {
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

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        return create((Continuation) p1).invokeSuspend(Unit.INSTANCE);
    }
}
