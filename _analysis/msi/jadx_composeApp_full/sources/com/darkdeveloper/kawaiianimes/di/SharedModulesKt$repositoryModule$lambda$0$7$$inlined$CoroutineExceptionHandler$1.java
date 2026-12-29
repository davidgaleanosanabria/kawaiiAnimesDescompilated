package com.darkdeveloper.kawaiianimes.di;

import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/di/SharedModulesKt$repositoryModule$lambda$0$7$$inlined$CoroutineExceptionHandler$1.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "handleException", "", "context", "Lkotlin/coroutines/CoroutineContext;", "exception", "", "kotlinx-coroutines-core"})
@SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 SharedModules.kt\ncom/darkdeveloper/kawaiianimes/di/SharedModulesKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,303:1\n368#2:304\n369#2:313\n371#2:316\n164#3,2:305\n166#3:315\n31#4,6:307\n39#4:314\n*S KotlinDebug\n*F\n+ 1 SharedModules.kt\ncom/darkdeveloper/kawaiianimes/di/SharedModulesKt\n*L\n368#1:305,2\n368#1:315\n368#1:307,6\n368#1:314\n*E\n"})
public final class SharedModulesKt$repositoryModule$lambda$0$7$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public SharedModulesKt$repositoryModule$lambda$0$7$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key $super_call_param$1) {
        super((CoroutineContext.Key) $super_call_param$1);
    }

    public final void handleException(CoroutineContext context, Throwable exception) {
        BaseLogger baseLoggerWithTag = Logger.Companion.withTag("ApplicationScope");
        baseLoggerWithTag.getTag();
        BaseLogger this_$iv$iv = baseLoggerWithTag;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error) > 0) {
            return;
        }
        String simpleName = Reflection.getOrCreateKotlinClass(exception.getClass()).getSimpleName();
        if (simpleName == null) {
            simpleName = "desconocido";
        }
        String str = "Error no controlado: " + simpleName;
    }
}
