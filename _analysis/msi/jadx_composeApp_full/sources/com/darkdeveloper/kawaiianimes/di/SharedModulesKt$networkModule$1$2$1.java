package com.darkdeveloper.kawaiianimes.di;

import com.darkdeveloper.kawaiianimes.data.remote.dns.DohRuntimeConfig;
import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: SharedModules.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/di/SharedModulesKt$networkModule$1$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "SharedModules.kt", l = {197}, nl = {203}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.di.SharedModulesKt$networkModule$1$2$1", v = 2)
final class SharedModulesKt$networkModule$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ AppSettingsRepository $settingsRepository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SharedModulesKt$networkModule$1$2$1(AppSettingsRepository $settingsRepository, Continuation<? super SharedModulesKt$networkModule$1$2$1> continuation) {
        super(2, continuation);
        this.$settingsRepository = $settingsRepository;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new SharedModulesKt$networkModule$1$2$1(this.$settingsRepository, continuation);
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
                if (this.$settingsRepository.observeSettings().collect(new FlowCollector() { // from class: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$networkModule$1$2$1.1
                    private static Object emit$43d7240e$212626dd(AppSettings settings) {
                        DohRuntimeConfig dohRuntimeConfig = DohRuntimeConfig.INSTANCE;
                        DohRuntimeConfig.update(settings.getEnableDoH(), settings.getDnsProvider());
                        return Unit.INSTANCE;
                    }

                    public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        AppSettings appSettings = (AppSettings) value;
                        DohRuntimeConfig dohRuntimeConfig = DohRuntimeConfig.INSTANCE;
                        DohRuntimeConfig.update(appSettings.getEnableDoH(), appSettings.getDnsProvider());
                        return Unit.INSTANCE;
                    }
                }, (Continuation) this) == coroutine_suspended) {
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
