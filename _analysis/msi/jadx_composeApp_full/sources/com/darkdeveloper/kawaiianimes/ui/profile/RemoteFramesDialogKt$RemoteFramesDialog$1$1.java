package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.MutableState;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteFrameOption;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteProfileFrames;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RemoteFramesDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/RemoteFramesDialogKt$RemoteFramesDialog$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "RemoteFramesDialog.kt", l = {54}, nl = {55}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialogKt$RemoteFramesDialog$1$1", v = 2)
final class RemoteFramesDialogKt$RemoteFramesDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private MutableState L$0$5f790d9c;
    private int label;
    private /* synthetic */ RemoteProfileFrames $repository;
    private /* synthetic */ MutableState<Boolean> $failed$delegate;
    private /* synthetic */ MutableState<List<RemoteFrameOption>> $frames$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RemoteFramesDialogKt$RemoteFramesDialog$1$1(RemoteProfileFrames $repository, MutableState<Boolean> mutableState, MutableState<List<RemoteFrameOption>> mutableState2, Continuation<? super RemoteFramesDialogKt$RemoteFramesDialog$1$1> continuation) {
        super(2, continuation);
        this.$repository = $repository;
        this.$failed$delegate = mutableState;
        this.$frames$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new RemoteFramesDialogKt$RemoteFramesDialog$1$1(this.$repository, this.$failed$delegate, this.$frames$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [androidx.compose.runtime.MutableState] */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable] */
    public final Object invokeSuspend(Object $result) {
        MutableState<List<RemoteFrameOption>> mutableState;
        Object objCatalogue$KawaiiAnimesKMP_composeApp;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r0 = this.label;
        try {
            switch (r0) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.$failed$delegate.setValue(Boolean.valueOf(false));
                    mutableState = this.$frames$delegate;
                    this.L$0$5f790d9c = mutableState;
                    this.label = 1;
                    objCatalogue$KawaiiAnimesKMP_composeApp = this.$repository.catalogue$KawaiiAnimesKMP_composeApp((Continuation) this);
                    if (objCatalogue$KawaiiAnimesKMP_composeApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    mutableState = this.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objCatalogue$KawaiiAnimesKMP_composeApp = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = objCatalogue$KawaiiAnimesKMP_composeApp;
            r0 = mutableState;
            r0.setValue((List) obj);
        } catch (CancellationException e) {
            throw r0;
        } catch (Exception unused) {
            this.$failed$delegate.setValue(Boolean.valueOf(true));
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
