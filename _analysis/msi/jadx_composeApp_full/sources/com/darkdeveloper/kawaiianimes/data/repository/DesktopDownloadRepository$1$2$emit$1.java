package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DesktopDownloadRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$1$2$emit$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
@DebugMetadata(f = "DesktopDownloadRepository.kt", l = {137}, nl = {138}, i = {0, 0}, s = {"I$0", "Z$0"}, n = {"ownerUserId", "authorized"}, m = "emit", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$1$2", v = 2)
final class DesktopDownloadRepository$1$2$emit$1 extends ContinuationImpl {
    int I$0;
    boolean Z$0;
    /* synthetic */ Object result;
    private /* synthetic */ DesktopDownloadRepository.AnonymousClass1.AnonymousClass2<T> this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DesktopDownloadRepository$1$2$emit$1(DesktopDownloadRepository.AnonymousClass1.AnonymousClass2<? super T> anonymousClass2, Continuation<? super DesktopDownloadRepository$1$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((Pair<Integer, Boolean>) null, (Continuation<? super Unit>) this);
    }
}
