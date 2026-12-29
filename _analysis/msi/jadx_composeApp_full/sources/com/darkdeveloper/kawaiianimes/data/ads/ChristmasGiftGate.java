package com.darkdeveloper.kawaiianimes.data.ads;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.time.ElapsedTime_desktopKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: ChristmasGiftGate.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bB5\u0012\u001c\u0010\u0002\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0017J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019R&\u0010\u0002\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012Ê\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001c"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate;", "", "load", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftResponse;", "elapsed", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function1;", "verified", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate$VerifiedWindow;", "refreshMutex", "Lkotlinx/coroutines/sync/Mutex;", "lastAttempt", "Ljava/lang/Long;", "isActive", "", "refresh", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observe", "Lkotlinx/coroutines/flow/Flow;", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftStatus;", "VerifiedWindow", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nChristmasGiftGate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChristmasGiftGate.kt\ncom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,105:1\n117#2,7:106\n125#2,2:114\n1#3:113\n*S KotlinDebug\n*F\n+ 1 ChristmasGiftGate.kt\ncom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate\n*L\n62#1:106,7\n62#1:114,2\n*E\n"})
public final class ChristmasGiftGate {
    private final Function1<Continuation<? super ChristmasGiftResponse>, Object> load;
    private final Function0<Long> elapsed;
    private final MutableStateFlow<VerifiedWindow> verified;
    private final Mutex refreshMutex;
    private Long lastAttempt;

    @JvmField
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftGate$refresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChristmasGiftGate.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate$refresh$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "ChristmasGiftGate.kt", l = {110, 67}, nl = {111, 68}, i = {0, 1, 1}, s = {"L$0", "L$0", "J$0"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "sent"}, m = "refresh", c = "com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftGate", v = 2)
    static final class C00571 extends ContinuationImpl {
        Mutex L$0$5f790d9c;
        long J$0;
        /* synthetic */ Object result;
        int label;

        C00571(Continuation<? super C00571> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return ChristmasGiftGate.this.refresh((Continuation) this);
        }
    }

    private ChristmasGiftGate(Function1<? super Continuation<? super ChristmasGiftResponse>, ? extends Object> function1, Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(function1, "load");
        Intrinsics.checkNotNullParameter(function0, "elapsed");
        this.load = function1;
        this.elapsed = function0;
        this.verified = StateFlowKt.MutableStateFlow((Object) null);
        this.refreshMutex = MutexKt.Mutex$default(false, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftGate$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChristmasGiftGate.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, ElapsedTime_desktopKt.class, "elapsedRealtimeMillis", "elapsedRealtimeMillis()J", 1);
        }

        private static Long invoke() {
            return Long.valueOf(ElapsedTime_desktopKt.elapsedRealtimeMillis());
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final /* bridge */ /* synthetic */ Object m11invoke() {
            return Long.valueOf(ElapsedTime_desktopKt.elapsedRealtimeMillis());
        }
    }

    public /* synthetic */ ChristmasGiftGate(Function1 function1, Function0 function0, int i) {
        this(function1, AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: ChristmasGiftGate.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate$VerifiedWindow.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate$VerifiedWindow;", "", "window", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;", "reminder", "", "start", "end", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;JJJ)V", "getWindow", "()Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;", "getReminder", "()J", "getStart", "getEnd", "status", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftStatus;", "now", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private static final /* data */ class VerifiedWindow {
        private final ChristmasGiftWindow window;
        private final long reminder;
        private final long start;
        private final long end;

        private ChristmasGiftWindow component1() {
            return this.window;
        }

        private long component2() {
            return this.reminder;
        }

        private long component3() {
            return this.start;
        }

        private long component4() {
            return this.end;
        }

        private static VerifiedWindow copy(ChristmasGiftWindow window, long reminder, long start, long end) {
            Intrinsics.checkNotNullParameter(window, "window");
            return new VerifiedWindow(window, reminder, start, end);
        }

        public final String toString() {
            ChristmasGiftWindow christmasGiftWindow = this.window;
            long j = this.reminder;
            long j2 = this.start;
            long j3 = this.end;
            return "VerifiedWindow(window=" + christmasGiftWindow + ", reminder=" + j + ", start=" + christmasGiftWindow + ", end=" + j2 + ")";
        }

        public final int hashCode() {
            return (((((this.window.hashCode() * 31) + Long.hashCode(this.reminder)) * 31) + Long.hashCode(this.start)) * 31) + Long.hashCode(this.end);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VerifiedWindow)) {
                return false;
            }
            VerifiedWindow verifiedWindow = (VerifiedWindow) other;
            return Intrinsics.areEqual(this.window, verifiedWindow.window) && this.reminder == verifiedWindow.reminder && this.start == verifiedWindow.start && this.end == verifiedWindow.end;
        }

        public VerifiedWindow(ChristmasGiftWindow window, long reminder, long start, long end) {
            Intrinsics.checkNotNullParameter(window, "window");
            this.window = window;
            this.reminder = reminder;
            this.start = start;
            this.end = end;
        }

        private ChristmasGiftWindow getWindow() {
            return this.window;
        }

        public final long getReminder() {
            return this.reminder;
        }

        public final long getStart() {
            return this.start;
        }

        public final long getEnd() {
            return this.end;
        }

        public final ChristmasGiftStatus status(long now) {
            boolean z = now < this.end && this.start <= now;
            if (z) {
                return new ChristmasGiftStatus(this.window, null, 2);
            }
            boolean z2 = now < this.start && this.reminder <= now;
            return z2 ? new ChristmasGiftStatus(null, this.window, 1) : new ChristmasGiftStatus(null, null, 3);
        }

        private static /* synthetic */ VerifiedWindow copy$default$194ac9a(VerifiedWindow verifiedWindow, ChristmasGiftWindow christmasGiftWindow, long j, long j2, long j3, int i) {
            if ((i & 1) != 0) {
                christmasGiftWindow = verifiedWindow.window;
            }
            if ((i & 2) != 0) {
                j = verifiedWindow.reminder;
            }
            if ((i & 4) != 0) {
                j2 = verifiedWindow.start;
            }
            if ((i & 8) != 0) {
                j3 = verifiedWindow.end;
            }
            ChristmasGiftWindow christmasGiftWindow2 = christmasGiftWindow;
            Intrinsics.checkNotNullParameter(christmasGiftWindow2, "window");
            return new VerifiedWindow(christmasGiftWindow2, j, j2, j3);
        }
    }

    public final boolean isActive() {
        VerifiedWindow verifiedWindow = (VerifiedWindow) this.verified.getValue();
        return (verifiedWindow != null ? verifiedWindow.status(((Number) this.elapsed.invoke()).longValue()).getActive() : null) != null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00a0 A[Catch: all -> 0x01fb, TryCatch #2 {all -> 0x01fb, blocks: (B:15:0x0087, B:17:0x00a0, B:30:0x00d9, B:31:0x00e2, B:38:0x0121, B:46:0x013c, B:48:0x0161, B:55:0x017d, B:57:0x0187, B:65:0x01ae, B:67:0x01be, B:69:0x01e8, B:40:0x0129, B:41:0x012f, B:70:0x01ed, B:37:0x011c), top: B:79:0x003c, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d9 A[Catch: all -> 0x01fb, TryCatch #2 {all -> 0x01fb, blocks: (B:15:0x0087, B:17:0x00a0, B:30:0x00d9, B:31:0x00e2, B:38:0x0121, B:46:0x013c, B:48:0x0161, B:55:0x017d, B:57:0x0187, B:65:0x01ae, B:67:0x01be, B:69:0x01e8, B:40:0x0129, B:41:0x012f, B:70:0x01ed, B:37:0x011c), top: B:79:0x003c, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x010b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0139  */
    /* JADX WARN: Code duplicated, block: B:46:0x013c A[Catch: all -> 0x01fb, TryCatch #2 {all -> 0x01fb, blocks: (B:15:0x0087, B:17:0x00a0, B:30:0x00d9, B:31:0x00e2, B:38:0x0121, B:46:0x013c, B:48:0x0161, B:55:0x017d, B:57:0x0187, B:65:0x01ae, B:67:0x01be, B:69:0x01e8, B:40:0x0129, B:41:0x012f, B:70:0x01ed, B:37:0x011c), top: B:79:0x003c, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0161 A[Catch: all -> 0x01fb, TryCatch #2 {all -> 0x01fb, blocks: (B:15:0x0087, B:17:0x00a0, B:30:0x00d9, B:31:0x00e2, B:38:0x0121, B:46:0x013c, B:48:0x0161, B:55:0x017d, B:57:0x0187, B:65:0x01ae, B:67:0x01be, B:69:0x01e8, B:40:0x0129, B:41:0x012f, B:70:0x01ed, B:37:0x011c), top: B:79:0x003c, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x016e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0172  */
    /* JADX WARN: Code duplicated, block: B:53:0x0176  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final Object refresh(Continuation<? super Unit> continuation) {
        C00571 c00571;
        ChristmasGiftResponse christmasGiftResponse;
        ChristmasGiftResponse response;
        ChristmasGiftWindow event;
        VerifiedWindow verifiedWindow;
        boolean z;
        long sent;
        Object objWithTimeoutOrNull;
        Long l;
        boolean z2;
        boolean z3;
        if (continuation instanceof C00571) {
            C00571 c00572 = (C00571) continuation;
            c00571 = c00572;
            if ((c00572.label & Integer.MIN_VALUE) != 0) {
                c00571.label -= Integer.MIN_VALUE;
            } else {
                c00571 = new C00571(continuation);
            }
        } else {
            c00571 = new C00571(continuation);
        }
        Object $result = c00571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (c00571.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        Continuation<? super Unit> continuation2 = this.refreshMutex;
                        continuation = continuation2;
                        C00571 c00573 = c00571;
                        c00573.L$0$5f790d9c = continuation;
                        c00571.label = 1;
                        if (continuation2.lock((Object) null, c00573) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        sent = ((Number) this.elapsed.invoke()).longValue();
                        l = this.lastAttempt;
                        if (l != null) {
                            long it = l.longValue();
                            long j = sent - it;
                            z3 = 0 <= j && j < 30000;
                            if (z3) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            this.lastAttempt = Boxing.boxLong(sent);
                            ChristmasGiftGate$refresh$2$response$1 christmasGiftGate$refresh$2$response$1 = new ChristmasGiftGate$refresh$2$response$1(this, null);
                            C00571 c00574 = c00571;
                            c00574.L$0$5f790d9c = continuation;
                            c00571.J$0 = sent;
                            c00571.label = 2;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(3000L, christmasGiftGate$refresh$2$response$1, c00574);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            christmasGiftResponse = (ChristmasGiftResponse) objWithTimeoutOrNull;
                            response = christmasGiftResponse;
                            if (response != null) {
                                long received = ((Number) this.elapsed.invoke()).longValue();
                                event = response.getEvent();
                                long server = response.getServerTimeMs();
                                MutableStateFlow<VerifiedWindow> mutableStateFlow = this.verified;
                                if (event == null) {
                                    verifiedWindow = null;
                                } else {
                                    if (StringsKt.isBlank(event.getId())) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z || server <= 0 || event.getEndsAtMs() <= server) {
                                        verifiedWindow = null;
                                    } else {
                                        long endsAtMs = event.getEndsAtMs() - event.getStartsAtMs();
                                        boolean z4 = 1 <= endsAtMs && endsAtMs < 86400001;
                                        if (z4 && event.getStartsAtMs() - event.getReminderAtMs() == 3600000) {
                                            verifiedWindow = new VerifiedWindow(event, received + (event.getReminderAtMs() - server), received + (event.getStartsAtMs() - server), sent + (event.getEndsAtMs() - server));
                                        } else {
                                            verifiedWindow = null;
                                        }
                                    }
                                }
                                mutableStateFlow.setValue(verifiedWindow);
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                        continuation.unlock((Object) null);
                        return unit;
                    case 1:
                        continuation = c00571.L$0$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        sent = ((Number) this.elapsed.invoke()).longValue();
                        l = this.lastAttempt;
                        if (l != null) {
                            long it2 = l.longValue();
                            long j2 = sent - it2;
                            if (0 <= j2) {
                                z3 = false;
                            }
                            if (z3) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            this.lastAttempt = Boxing.boxLong(sent);
                            ChristmasGiftGate$refresh$2$response$1 christmasGiftGate$refresh$2$response$2 = new ChristmasGiftGate$refresh$2$response$1(this, null);
                            C00571 c00575 = c00571;
                            c00575.L$0$5f790d9c = continuation;
                            c00571.J$0 = sent;
                            c00571.label = 2;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(3000L, christmasGiftGate$refresh$2$response$2, c00575);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            christmasGiftResponse = (ChristmasGiftResponse) objWithTimeoutOrNull;
                            response = christmasGiftResponse;
                            if (response != null) {
                                long received2 = ((Number) this.elapsed.invoke()).longValue();
                                event = response.getEvent();
                                long server2 = response.getServerTimeMs();
                                MutableStateFlow<VerifiedWindow> mutableStateFlow2 = this.verified;
                                if (event == null) {
                                    verifiedWindow = null;
                                } else {
                                    if (StringsKt.isBlank(event.getId())) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        verifiedWindow = null;
                                    } else {
                                        verifiedWindow = null;
                                    }
                                }
                                mutableStateFlow2.setValue(verifiedWindow);
                            }
                        }
                        Unit unit2 = Unit.INSTANCE;
                        continuation.unlock((Object) null);
                        return unit2;
                    case 2:
                        sent = c00571.J$0;
                        continuation = c00571.L$0$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        objWithTimeoutOrNull = $result;
                        christmasGiftResponse = (ChristmasGiftResponse) objWithTimeoutOrNull;
                        response = christmasGiftResponse;
                        if (response != null) {
                            long received3 = ((Number) this.elapsed.invoke()).longValue();
                            event = response.getEvent();
                            long server3 = response.getServerTimeMs();
                            MutableStateFlow<VerifiedWindow> mutableStateFlow3 = this.verified;
                            if (event == null) {
                                verifiedWindow = null;
                            } else {
                                if (StringsKt.isBlank(event.getId())) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    verifiedWindow = null;
                                } else {
                                    verifiedWindow = null;
                                }
                            }
                            mutableStateFlow3.setValue(verifiedWindow);
                        }
                        Unit unit3 = Unit.INSTANCE;
                        continuation.unlock((Object) null);
                        return unit3;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (CancellationException error) {
                this.lastAttempt = null;
                throw error;
            } catch (Exception unused) {
                christmasGiftResponse = null;
            }
        } catch (Throwable th) {
            continuation.unlock((Object) null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftGate$observe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChristmasGiftGate.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate$observe$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftStatus;", "confirmation", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate$VerifiedWindow;"})
    @DebugMetadata(f = "ChristmasGiftGate.kt", l = {98, 101}, nl = {99, 103}, i = {0, 0, 0, 1, 1, 1, 1}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "J$1"}, n = {"$this$transformLatest", "confirmation", "now", "$this$transformLatest", "confirmation", "now", "next"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftGate$observe$1", v = 2)
    @SourceDebugExtension({"SMAP\nChristmasGiftGate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChristmasGiftGate.kt\ncom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate$observe$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,105:1\n1#2:106\n777#3:107\n873#3,2:108\n*S KotlinDebug\n*F\n+ 1 ChristmasGiftGate.kt\ncom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate$observe$1\n*L\n99#1:107\n99#1:108,2\n*E\n"})
    static final class C00561 extends SuspendLambda implements Function3<FlowCollector<? super ChristmasGiftStatus>, VerifiedWindow, Continuation<? super Unit>, Object> {
        private long J$0;
        private long J$1;
        private int label;
        private /* synthetic */ FlowCollector L$0$5f790d9c;
        private /* synthetic */ VerifiedWindow L$1$5f790d9c;

        C00561(Continuation<? super C00561> continuation) {
            super(3, continuation);
        }

        private Object invoke(FlowCollector<? super ChristmasGiftStatus> flowCollector, VerifiedWindow p2, Continuation<? super Unit> continuation) {
            C00561 c00561 = ChristmasGiftGate.this.new C00561(continuation);
            c00561.L$0$5f790d9c = flowCollector;
            c00561.L$1$5f790d9c = p2;
            return c00561.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0088  */
        /* JADX WARN: Code duplicated, block: B:16:0x009a  */
        /* JADX WARN: Code duplicated, block: B:19:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:21:0x0101  */
        /* JADX WARN: Code duplicated, block: B:22:0x0105  */
        /* JADX WARN: Code duplicated, block: B:27:0x0128  */
        /* JADX WARN: Code duplicated, block: B:31:0x015f  */
        /* JADX WARN: Code duplicated, block: B:40:0x0109 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:42:0x00e0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0052  */
        /* JADX WARN: Code duplicated, block: B:8:0x005a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x015c -> B:5:0x0038). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 385
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftGate.C00561.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            C00561 c00561 = ChristmasGiftGate.this.new C00561((Continuation) p3);
            c00561.L$0$5f790d9c = (FlowCollector) p1;
            c00561.L$1$5f790d9c = (VerifiedWindow) p2;
            return c00561.invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Flow<ChristmasGiftStatus> observe() {
        return FlowKt.distinctUntilChanged(FlowKt.transformLatest(this.verified, new C00561(null)));
    }
}
