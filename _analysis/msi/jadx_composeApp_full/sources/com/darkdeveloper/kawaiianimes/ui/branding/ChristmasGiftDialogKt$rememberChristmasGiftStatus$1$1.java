package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftGate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChristmasGiftDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/ChristmasGiftDialogKt$rememberChristmasGiftStatus$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "ChristmasGiftDialog.kt", l = {78}, nl = {84}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGiftDialogKt$rememberChristmasGiftStatus$1$1", v = 2)
final class ChristmasGiftDialogKt$rememberChristmasGiftStatus$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Lifecycle $lifecycle;
    private /* synthetic */ ChristmasGiftGate $gate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChristmasGiftDialogKt$rememberChristmasGiftStatus$1$1(Lifecycle $lifecycle, ChristmasGiftGate $gate, Continuation<? super ChristmasGiftDialogKt$rememberChristmasGiftStatus$1$1> continuation) {
        super(2, continuation);
        this.$lifecycle = $lifecycle;
        this.$gate = $gate;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new ChristmasGiftDialogKt$rememberChristmasGiftStatus$1$1(this.$lifecycle, this.$gate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGiftDialogKt$rememberChristmasGiftStatus$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChristmasGiftDialog.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/ChristmasGiftDialogKt$rememberChristmasGiftStatus$1$1$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "ChristmasGiftDialog.kt", l = {80, 81}, nl = {81, -1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGiftDialogKt$rememberChristmasGiftStatus$1$1$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ ChristmasGiftGate $gate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ChristmasGiftGate $gate, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$gate = $gate;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new AnonymousClass1(this.$gate, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0055  */
        /* JADX WARN: Code duplicated, block: B:7:0x003c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0052 -> B:5:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:12:0x0055
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                r8 = r0
                r0 = r6
                int r0 = r0.label
                switch(r0) {
                    case 0: goto L24;
                    case 1: goto L3e;
                    case 2: goto L57;
                    default: goto L5e;
                }
            L24:
                r0 = r7
                kotlin.ResultKt.throwOnFailure(r0)
            L28:
                r0 = r6
                com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftGate r0 = r0.$gate
                r1 = r6
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r2 = r6
                r3 = 1
                r2.label = r3
                java.lang.Object r0 = r0.refresh(r1)
                r1 = r8
                if (r0 != r1) goto L42
                r0 = r8
                return r0
            L3e:
                r0 = r7
                kotlin.ResultKt.throwOnFailure(r0)
            L42:
                r0 = 1800000(0x1b7740, double:8.89318E-318)
                r1 = r6
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r2 = r6
                r3 = 2
                r2.label = r3
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r1)
                r1 = r8
                if (r0 != r1) goto L5b
                r0 = r8
                return r0
            L57:
                r0 = r7
                kotlin.ResultKt.throwOnFailure(r0)
            L5b:
                goto L28
            L5e:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r1 = r0
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGiftDialogKt$rememberChristmasGiftStatus$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(this.$lifecycle, Lifecycle.State.RESUMED, new AnonymousClass1(this.$gate, null), (Continuation) this) == coroutine_suspended) {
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
