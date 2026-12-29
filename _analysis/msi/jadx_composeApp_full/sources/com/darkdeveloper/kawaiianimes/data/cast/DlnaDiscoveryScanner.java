package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;

/* JADX INFO: compiled from: DlnaDiscoveryScanner.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DlnaDiscoveryScanner.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BS\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012$\u0010\t\u001a \b\u0001\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0015\u001a\u00020\u00162\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00160\n2\u0016\u0010\u0018\u001a\u0012\u0012\b\u0012\u00060\u001aj\u0002`\u001b\u0012\u0004\u0012\u00020\u00160\u0019J\u0006\u0010\u001c\u001a\u00020\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\t\u001a \b\u0001\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001d"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaDiscoveryScanner;", "T", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "locations", "Lkotlin/Function0;", "Lkotlinx/coroutines/flow/Flow;", "", "probe", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "windowMs", "", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;J)V", "Lkotlin/jvm/functions/Function2;", "generation", "Ljava/util/concurrent/atomic/AtomicLong;", "job", "Lkotlinx/coroutines/Job;", "start", "", "onDevice", "onFailure", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "stop", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DlnaDiscoveryScanner<T> {
    private final CoroutineScope scope;
    private final Function0<Flow<String>> locations;
    private final Function2<String, Continuation<? super T>, Object> probe;
    private final long windowMs;
    private final AtomicLong generation;
    private Job job;

    @JvmField
    private static int $stable;

    /* JADX WARN: Multi-variable type inference failed */
    private DlnaDiscoveryScanner(CoroutineScope scope, Function0<? extends Flow<String>> function0, Function2<? super String, ? super Continuation<? super T>, ? extends Object> function2, long windowMs) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(function0, "locations");
        Intrinsics.checkNotNullParameter(function2, "probe");
        this.scope = scope;
        this.locations = function0;
        this.probe = function2;
        this.windowMs = windowMs;
        this.generation = new AtomicLong();
    }

    public /* synthetic */ DlnaDiscoveryScanner(CoroutineScope coroutineScope, Function0 function0, Function2 function2, long j, int i) {
        this(coroutineScope, function0, function2, 10000L);
    }

    public final void start(Function2<? super String, ? super T, Unit> onDevice, Function1<? super Exception, Unit> onFailure) {
        Intrinsics.checkNotNullParameter(onDevice, "onDevice");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        stop();
        long attempt = this.generation.get();
        this.job = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(this, attempt, onFailure, onDevice, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DlnaDiscoveryScanner$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: DlnaDiscoveryScanner.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DlnaDiscoveryScanner$start$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DlnaDiscoveryScanner.kt", l = {30}, nl = {45}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DlnaDiscoveryScanner$start$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ DlnaDiscoveryScanner<T> this$0;
        private /* synthetic */ long $attempt;
        private /* synthetic */ Function1<Exception, Unit> $onFailure;
        private /* synthetic */ Function2<String, T, Unit> $onDevice;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(DlnaDiscoveryScanner<T> dlnaDiscoveryScanner, long $attempt, Function1<? super Exception, Unit> function1, Function2<? super String, ? super T, Unit> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = dlnaDiscoveryScanner;
            this.$attempt = $attempt;
            this.$onFailure = function1;
            this.$onDevice = function2;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$attempt, this.$onFailure, this.$onDevice, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v17, types: [kotlin.Unit] */
        /* JADX WARN: Type inference failed for: r0v2, types: [int] */
        public final Object invokeSuspend(Object $result) {
            Object objWithTimeoutOrNull;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r0 = this.label;
            try {
                switch (r0) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(((DlnaDiscoveryScanner) this.this$0).windowMs, new C00061(this.this$0, this.$attempt, this.$onDevice, null), (Continuation) this);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        objWithTimeoutOrNull = $result;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0 = (Unit) objWithTimeoutOrNull;
            } catch (CancellationException e) {
                throw r0;
            } catch (Exception e2) {
                if (((DlnaDiscoveryScanner) this.this$0).generation.get() == this.$attempt) {
                    this.$onFailure.invoke(e2);
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DlnaDiscoveryScanner$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DlnaDiscoveryScanner.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DlnaDiscoveryScanner$start$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "DlnaDiscoveryScanner.kt", l = {31}, nl = {44}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DlnaDiscoveryScanner$start$1$1", v = 2)
        static final class C00061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ DlnaDiscoveryScanner<T> this$0;
            private /* synthetic */ long $attempt;
            private /* synthetic */ Function2<String, T, Unit> $onDevice;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C00061(DlnaDiscoveryScanner<T> dlnaDiscoveryScanner, long $attempt, Function2<? super String, ? super T, Unit> function2, Continuation<? super C00061> continuation) {
                super(2, continuation);
                this.this$0 = dlnaDiscoveryScanner;
                this.$attempt = $attempt;
                this.$onDevice = function2;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new C00061(this.this$0, this.$attempt, this.$onDevice, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DlnaDiscoveryScanner$start$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: DlnaDiscoveryScanner.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DlnaDiscoveryScanner$start$1$1$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
            @DebugMetadata(f = "DlnaDiscoveryScanner.kt", l = {34}, nl = {43}, i = {0, 0, 0}, s = {"L$0", "L$1", "L$2"}, n = {"$this$coroutineScope", "seen", "permits"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DlnaDiscoveryScanner$start$1$1$1", v = 2)
            static final class C00071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                private Object L$1;
                private Object L$2;
                private int label;
                private /* synthetic */ Object L$0;
                private /* synthetic */ DlnaDiscoveryScanner<T> this$0;
                private /* synthetic */ long $attempt;
                private /* synthetic */ Function2<String, T, Unit> $onDevice;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C00071(DlnaDiscoveryScanner<T> dlnaDiscoveryScanner, long $attempt, Function2<? super String, ? super T, Unit> function2, Continuation<? super C00071> continuation) {
                    super(2, continuation);
                    this.this$0 = dlnaDiscoveryScanner;
                    this.$attempt = $attempt;
                    this.$onDevice = function2;
                }

                public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                    Continuation<Unit> c00071 = new C00071(this.this$0, this.$attempt, this.$onDevice, continuation);
                    c00071.L$0 = value;
                    return c00071;
                }

                private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                    return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object $result) {
                    final CoroutineScope $this$coroutineScope = (CoroutineScope) this.L$0;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            final Set seen = new LinkedHashSet();
                            final Semaphore permits = SemaphoreKt.Semaphore$default(4, 0, 2, (Object) null);
                            Flow flow = (Flow) ((DlnaDiscoveryScanner) this.this$0).locations.invoke();
                            final DlnaDiscoveryScanner<T> dlnaDiscoveryScanner = this.this$0;
                            final long j = this.$attempt;
                            final Function2<String, T, Unit> function2 = this.$onDevice;
                            this.L$0 = SpillingKt.nullOutSpilledVariable($this$coroutineScope);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(seen);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(permits);
                            this.label = 1;
                            if (flow.collect(new FlowCollector() { // from class: com.darkdeveloper.kawaiianimes.data.cast.DlnaDiscoveryScanner.start.1.1.1.1

                                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DlnaDiscoveryScanner$start$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                                /* JADX INFO: compiled from: DlnaDiscoveryScanner.kt */
                                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DlnaDiscoveryScanner$start$1$1$1$1$1.class */
                                @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
                                @DebugMetadata(f = "DlnaDiscoveryScanner.kt", l = {57, 37}, nl = {58, 38}, i = {0, 0, 1, 1}, s = {"L$0", "L$1", "L$0", "L$1"}, n = {"$this$launch", "$this$withPermit$iv", "$this$launch", "$this$withPermit$iv"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DlnaDiscoveryScanner$start$1$1$1$1$1", v = 2)
                                @SourceDebugExtension({"SMAP\nDlnaDiscoveryScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DlnaDiscoveryScanner.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DlnaDiscoveryScanner$start$1$1$1$1$1\n+ 2 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreKt\n*L\n1#1,56:1\n81#2,6:57\n*S KotlinDebug\n*F\n+ 1 DlnaDiscoveryScanner.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DlnaDiscoveryScanner$start$1$1$1$1$1\n*L\n36#1:57,6\n*E\n"})
                                static final class C00091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                    private Semaphore L$1$5f790d9c;
                                    private DlnaDiscoveryScanner L$2$5f790d9c;
                                    private Object L$3;
                                    private Function2 L$4$5f790d9c;
                                    private long J$0;
                                    private int label;
                                    private /* synthetic */ Object L$0;
                                    private /* synthetic */ Semaphore $permits;
                                    private /* synthetic */ DlnaDiscoveryScanner<T> this$0;
                                    private /* synthetic */ String $location;
                                    private /* synthetic */ long $attempt;
                                    private /* synthetic */ Function2<String, T, Unit> $onDevice;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    C00091(Semaphore $permits, DlnaDiscoveryScanner<T> dlnaDiscoveryScanner, String $location, long $attempt, Function2<? super String, ? super T, Unit> function2, Continuation<? super C00091> continuation) {
                                        super(2, continuation);
                                        this.$permits = $permits;
                                        this.this$0 = dlnaDiscoveryScanner;
                                        this.$location = $location;
                                        this.$attempt = $attempt;
                                        this.$onDevice = function2;
                                    }

                                    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                                        Continuation<Unit> c00091 = new C00091(this.$permits, this.this$0, this.$location, this.$attempt, this.$onDevice, continuation);
                                        c00091.L$0 = value;
                                        return c00091;
                                    }

                                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                                        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                                    }

                                    /* JADX WARN: Code duplicated, block: B:12:0x00ed  */
                                    /* JADX WARN: Code duplicated, block: B:18:0x0127 A[Catch: all -> 0x014d, TryCatch #0 {all -> 0x014d, blocks: (B:9:0x00b3, B:16:0x011e, B:18:0x0127, B:20:0x0135, B:21:0x0140, B:15:0x0119), top: B:30:0x0011 }] */
                                    public final Object invokeSuspend(Object $result) {
                                        long j;
                                        Function2<String, T, Unit> function2;
                                        String str;
                                        DlnaDiscoveryScanner<T> dlnaDiscoveryScanner;
                                        Semaphore $this$withPermit$iv;
                                        Object objInvoke;
                                        Object result;
                                        CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        try {
                                            switch (this.label) {
                                                case 0:
                                                    ResultKt.throwOnFailure($result);
                                                    $this$withPermit$iv = this.$permits;
                                                    dlnaDiscoveryScanner = this.this$0;
                                                    str = this.$location;
                                                    j = this.$attempt;
                                                    function2 = this.$onDevice;
                                                    this.L$0 = $this$launch;
                                                    this.L$1$5f790d9c = $this$withPermit$iv;
                                                    this.L$2$5f790d9c = dlnaDiscoveryScanner;
                                                    this.L$3 = str;
                                                    this.L$4$5f790d9c = function2;
                                                    this.J$0 = j;
                                                    this.label = 1;
                                                    if ($this$withPermit$iv.acquire((Continuation) this) == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    this.L$0 = $this$launch;
                                                    this.L$1$5f790d9c = $this$withPermit$iv;
                                                    this.L$2$5f790d9c = dlnaDiscoveryScanner;
                                                    this.L$3 = str;
                                                    this.L$4$5f790d9c = function2;
                                                    this.J$0 = j;
                                                    this.label = 2;
                                                    objInvoke = ((DlnaDiscoveryScanner) dlnaDiscoveryScanner).probe.invoke(str, this);
                                                    if (objInvoke == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    result = objInvoke;
                                                    CoroutineScopeKt.ensureActive($this$launch);
                                                    if (result != null && ((DlnaDiscoveryScanner) dlnaDiscoveryScanner).generation.get() == j) {
                                                        function2.invoke(str, result);
                                                    }
                                                    Unit unit = Unit.INSTANCE;
                                                    $this$withPermit$iv.release();
                                                    return Unit.INSTANCE;
                                                case 1:
                                                    j = this.J$0;
                                                    function2 = this.L$4$5f790d9c;
                                                    str = (String) this.L$3;
                                                    dlnaDiscoveryScanner = this.L$2$5f790d9c;
                                                    $this$withPermit$iv = this.L$1$5f790d9c;
                                                    ResultKt.throwOnFailure($result);
                                                    this.L$0 = $this$launch;
                                                    this.L$1$5f790d9c = $this$withPermit$iv;
                                                    this.L$2$5f790d9c = dlnaDiscoveryScanner;
                                                    this.L$3 = str;
                                                    this.L$4$5f790d9c = function2;
                                                    this.J$0 = j;
                                                    this.label = 2;
                                                    objInvoke = ((DlnaDiscoveryScanner) dlnaDiscoveryScanner).probe.invoke(str, this);
                                                    if (objInvoke == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    result = objInvoke;
                                                    CoroutineScopeKt.ensureActive($this$launch);
                                                    if (result != null) {
                                                        function2.invoke(str, result);
                                                    }
                                                    Unit unit2 = Unit.INSTANCE;
                                                    $this$withPermit$iv.release();
                                                    return Unit.INSTANCE;
                                                case 2:
                                                    j = this.J$0;
                                                    function2 = this.L$4$5f790d9c;
                                                    str = (String) this.L$3;
                                                    dlnaDiscoveryScanner = this.L$2$5f790d9c;
                                                    $this$withPermit$iv = this.L$1$5f790d9c;
                                                    ResultKt.throwOnFailure($result);
                                                    objInvoke = $result;
                                                    result = objInvoke;
                                                    CoroutineScopeKt.ensureActive($this$launch);
                                                    if (result != null) {
                                                        function2.invoke(str, result);
                                                    }
                                                    Unit unit3 = Unit.INSTANCE;
                                                    $this$withPermit$iv.release();
                                                    return Unit.INSTANCE;
                                                default:
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                        } catch (Throwable th) {
                                            $this$withPermit$iv.release();
                                            throw th;
                                        }
                                    }

                                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                                    }
                                }

                                private Object emit$176a1fff$4563ceb0(String location) {
                                    if (seen.add(location)) {
                                        BuildersKt.launch$default($this$coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00091(permits, dlnaDiscoveryScanner, location, j, function2, null), 3, (Object) null);
                                    }
                                    return Unit.INSTANCE;
                                }

                                public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                                    String str = (String) value;
                                    if (seen.add(str)) {
                                        BuildersKt.launch$default($this$coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00091(permits, dlnaDiscoveryScanner, str, j, function2, null), 3, (Object) null);
                                    }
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

            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (CoroutineScopeKt.coroutineScope(new C00071(this.this$0, this.$attempt, this.$onDevice, null), (Continuation) this) == coroutine_suspended) {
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

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void stop() {
        this.generation.incrementAndGet();
        Job job = this.job;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.job = null;
    }
}
