package com.darkdeveloper.kawaiianimes.ui.components.common;

import com.darkdeveloper.kawaiianimes.data.repository.RemoteProfileFrames;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PremiumProfileImage.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/common/PremiumProfileImageKt$PremiumProfileImage$downloaded$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "PremiumProfileImage.kt", l = {103}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.components.common.PremiumProfileImageKt$PremiumProfileImage$downloaded$1$1", v = 2)
final class PremiumProfileImageKt$PremiumProfileImage$downloaded$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ RemoteProfileFrames $frames;
    private /* synthetic */ String $frame;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PremiumProfileImageKt$PremiumProfileImage$downloaded$1$1(RemoteProfileFrames $frames, String $frame, Continuation<? super PremiumProfileImageKt$PremiumProfileImage$downloaded$1$1> continuation) {
        super(2, continuation);
        this.$frames = $frames;
        this.$frame = $frame;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new PremiumProfileImageKt$PremiumProfileImage$downloaded$1$1(this.$frames, this.$frame, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (this.$frames.loadOrNull$KawaiiAnimesKMP_composeApp(this.$frame, (Continuation) this) == coroutine_suspended) {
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

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
