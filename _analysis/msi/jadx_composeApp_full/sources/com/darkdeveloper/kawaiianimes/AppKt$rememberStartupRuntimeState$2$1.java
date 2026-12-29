package com.darkdeveloper.kawaiianimes;

import androidx.compose.runtime.MutableState;
import com.darkdeveloper.kawaiianimes.data.update.UpdateChecker;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInfo;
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

/* JADX INFO: compiled from: App.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/AppKt$rememberStartupRuntimeState$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "App.kt", l = {108}, nl = {122}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.AppKt$rememberStartupRuntimeState$2$1", v = 2)
@SourceDebugExtension({"SMAP\nApp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 App.kt\ncom/darkdeveloper/kawaiianimes/AppKt$rememberStartupRuntimeState$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n1#2:122\n*E\n"})
final class AppKt$rememberStartupRuntimeState$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private MutableState L$0$5f790d9c;
    private int label;
    private /* synthetic */ UpdateChecker $updateChecker;
    private /* synthetic */ MutableState<UpdateInfo> $updateInfo$delegate;
    private /* synthetic */ MutableState<Boolean> $updateChecked$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppKt$rememberStartupRuntimeState$2$1(UpdateChecker $updateChecker, MutableState<UpdateInfo> mutableState, MutableState<Boolean> mutableState2, Continuation<? super AppKt$rememberStartupRuntimeState$2$1> continuation) {
        super(2, continuation);
        this.$updateChecker = $updateChecker;
        this.$updateInfo$delegate = mutableState;
        this.$updateChecked$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new AppKt$rememberStartupRuntimeState$2$1(this.$updateChecker, this.$updateInfo$delegate, this.$updateChecked$delegate, continuation);
    }

    public final Object invokeSuspend(Object $result) {
        MutableState<UpdateInfo> mutableState;
        Object objCheckForUpdate;
        UpdateInfo updateInfo;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    mutableState = this.$updateInfo$delegate;
                    this.L$0$5f790d9c = mutableState;
                    this.label = 1;
                    objCheckForUpdate = this.$updateChecker.checkForUpdate((Continuation) this);
                    if (objCheckForUpdate == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    mutableState = this.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objCheckForUpdate = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = objCheckForUpdate;
            MutableState<UpdateInfo> mutableState2 = mutableState;
            UpdateInfo it = (UpdateInfo) obj;
            if (it != null) {
                mutableState2 = mutableState2;
                updateInfo = it.isRequired() ? it : null;
            } else {
                updateInfo = null;
            }
            mutableState2.setValue(updateInfo);
        } catch (Exception unused) {
        }
        this.$updateChecked$delegate.setValue(true);
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
