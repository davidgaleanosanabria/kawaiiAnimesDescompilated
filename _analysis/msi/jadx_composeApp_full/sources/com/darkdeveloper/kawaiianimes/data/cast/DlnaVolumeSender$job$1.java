package com.darkdeveloper.kawaiianimes.data.cast;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelIterator;

/* JADX INFO: compiled from: DlnaVolumeSender.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DlnaVolumeSender$job$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DlnaVolumeSender.kt", l = {20, 21, 24}, nl = {21, 22, 26}, i = {1, 2, 2}, s = {"L$1", "L$1", "Z$0"}, n = {"request", "request", "success"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DlnaVolumeSender$job$1", v = 2)
@SourceDebugExtension({"SMAP\nDlnaVolumeSender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DlnaVolumeSender.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DlnaVolumeSender$job$1\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,37:1\n1307#2:38\n*S KotlinDebug\n*F\n+ 1 DlnaVolumeSender.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DlnaVolumeSender$job$1\n*L\n22#1:38\n*E\n"})
final class DlnaVolumeSender$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private ChannelIterator L$0$5f790d9c;
    private Object L$1;
    private boolean Z$0;
    private int label;
    private /* synthetic */ DlnaVolumeSender this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DlnaVolumeSender$job$1(DlnaVolumeSender $receiver, Continuation<? super DlnaVolumeSender$job$1> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DlnaVolumeSender$job$1(this.this$0, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0071  */
    /* JADX WARN: Code duplicated, block: B:14:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:19:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:24:0x0112  */
    /* JADX WARN: Code duplicated, block: B:7:0x0058  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x010f -> B:5:0x0039). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:24:0x0112
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.data.cast.DlnaVolumeSender$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
