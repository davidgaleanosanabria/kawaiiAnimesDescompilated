package com.darkdeveloper.kawaiianimes.ui.notifications;

import androidx.compose.runtime.MutableState;
import com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox;
import com.darkdeveloper.kawaiianimes.db.NotificationEntry;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: NotificationInboxButton.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/notifications/NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$1$1 implements Function0<Unit> {
    private /* synthetic */ NotificationEntry $message;
    private /* synthetic */ MutableState<String> $selectedId$delegate;
    private /* synthetic */ NotificationInbox $inbox;
    private /* synthetic */ long $ownerId;
    private /* synthetic */ CoroutineScope $scope;
    private /* synthetic */ MutableState<String> $error$delegate;

    NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$1$1(NotificationEntry $message, MutableState<String> mutableState, NotificationInbox $inbox, long $ownerId, CoroutineScope $scope, MutableState<String> mutableState2) {
        this.$message = $message;
        this.$selectedId$delegate = mutableState;
        this.$inbox = $inbox;
        this.$ownerId = $ownerId;
        this.$scope = $scope;
        this.$error$delegate = mutableState2;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: NotificationInboxButton.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/notifications/NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$1$1$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""})
    @DebugMetadata(f = "NotificationInboxButton.kt", l = {186}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$1$1$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ NotificationInbox $inbox;
        private /* synthetic */ NotificationEntry $message;
        private /* synthetic */ long $ownerId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(NotificationInbox $inbox, NotificationEntry $message, long $ownerId, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$inbox = $inbox;
            this.$message = $message;
            this.$ownerId = $ownerId;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$inbox, this.$message, this.$ownerId, continuation);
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
                    if (this.$inbox.markRead(this.$message.getId(), this.$ownerId, (Continuation) this) == coroutine_suspended) {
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

    private void invoke() {
        this.$selectedId$delegate.setValue(this.$message.getId());
        NotificationInboxButtonKt.NotificationInboxScreen$perform(this.$scope, this.$error$delegate, new AnonymousClass1(this.$inbox, this.$message, this.$ownerId, null));
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1371invoke() {
        this.$selectedId$delegate.setValue(this.$message.getId());
        NotificationInboxButtonKt.NotificationInboxScreen$perform(this.$scope, this.$error$delegate, new AnonymousClass1(this.$inbox, this.$message, this.$ownerId, null));
        return Unit.INSTANCE;
    }
}
