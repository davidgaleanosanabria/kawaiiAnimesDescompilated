package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AdNetworkPolling.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/AdNetworkPollingKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a^\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\nH\u0080@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"pollAdNetwork", "", "shouldPoll", "Lkotlin/Function0;", "", "isBlocked", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "onResult", "Lkotlin/Function2;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp"})
public final class AdNetworkPollingKt {

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.AdNetworkPollingKt$pollAdNetwork$1, reason: invalid class name */
    /* JADX INFO: compiled from: AdNetworkPolling.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/AdNetworkPollingKt$pollAdNetwork$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AdNetworkPolling.kt", l = {11, 13, 14}, nl = {12, 14, 16}, i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "Z$0"}, n = {"shouldPoll", "isBlocked", "onResult", "shouldPoll", "isBlocked", "onResult", "shouldPoll", "isBlocked", "onResult", "blocked"}, m = "pollAdNetwork", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.AdNetworkPollingKt", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Function0 L$0$5f790d9c;
        Function1 L$1$5f790d9c;
        Function2 L$2$5f790d9c;
        boolean Z$0;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AdNetworkPollingKt.pollAdNetwork(null, null, null, (Continuation) this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:22:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:24:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:29:0x012a  */
    /* JADX WARN: Code duplicated, block: B:31:0x012f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0133  */
    /* JADX WARN: Code duplicated, block: B:35:0x0161  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0190, code lost:
    
        if (((java.lang.Boolean) r0).booleanValue() == false) goto L40;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0190 -> B:11:0x0064). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object pollAdNetwork(kotlin.jvm.functions.Function0<java.lang.Boolean> r6, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r7, kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            Method dump skipped, instruction units count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.AdNetworkPollingKt.pollAdNetwork(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
