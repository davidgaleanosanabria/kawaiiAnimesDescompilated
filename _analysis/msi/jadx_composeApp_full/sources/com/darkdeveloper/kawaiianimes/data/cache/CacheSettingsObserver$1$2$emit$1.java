package com.darkdeveloper.kawaiianimes.data.cache;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: CacheSettingsObserver.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cache/CacheSettingsObserver$1$2$emit$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
@DebugMetadata(f = "CacheSettingsObserver.kt", l = {19}, nl = {20}, i = {0}, s = {"I$0"}, n = {"it"}, m = "emit", c = "com.darkdeveloper.kawaiianimes.data.cache.CacheSettingsObserver$1$2", v = 2)
final class CacheSettingsObserver$1$2$emit$1 extends ContinuationImpl {
    int I$0;
    /* synthetic */ Object result;
    private /* synthetic */ CacheSettingsObserver.AnonymousClass1.AnonymousClass2<T> this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CacheSettingsObserver$1$2$emit$1(CacheSettingsObserver.AnonymousClass1.AnonymousClass2<? super T> anonymousClass2, Continuation<? super CacheSettingsObserver$1$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(0, (Continuation<? super Unit>) this);
    }
}
