package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.Logger;
import com.darkdeveloper.kawaiianimes.di.ApplicationScope;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkMonitor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: CatalogStartupCoordinator.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/CatalogStartupCoordinator.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u001a\u001a\u00020\u0017J\u0006\u0010\u001b\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001c"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupCoordinator;", "", "security", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogRequestSecurity;", "applicationScope", "Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;", "network", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor;", "baseUrl", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/security/CatalogRequestSecurity;Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor;Ljava/lang/String;)V", "log", "Lco/touchlab/kermit/Logger;", "mutableState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "retrySignal", "Lkotlinx/coroutines/channels/Channel;", "", "worker", "Lkotlinx/coroutines/Job;", "start", "retry", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class CatalogStartupCoordinator {
    private final CatalogRequestSecurity security;
    private final ApplicationScope applicationScope;
    private final NetworkMonitor network;
    private final String baseUrl;
    private final Logger log;
    private final MutableStateFlow<CatalogStartupState> mutableState;
    private final StateFlow<CatalogStartupState> state;
    private final Channel<Unit> retrySignal;
    private Job worker;

    @JvmField
    public static final int $stable = 8;

    public CatalogStartupCoordinator(CatalogRequestSecurity security, ApplicationScope applicationScope, NetworkMonitor network, String baseUrl) {
        Intrinsics.checkNotNullParameter(security, "security");
        Intrinsics.checkNotNullParameter(applicationScope, "applicationScope");
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        this.security = security;
        this.applicationScope = applicationScope;
        this.network = network;
        this.baseUrl = baseUrl;
        this.log = Logger.Companion.withTag("CatalogStartup");
        this.mutableState = StateFlowKt.MutableStateFlow(this.security.requiresStartupPreparation() ? CatalogStartupState.Preparing.INSTANCE : new CatalogStartupState.Ready(CatalogStartupDecision.Verified));
        this.state = FlowKt.asStateFlow(this.mutableState);
        this.retrySignal = ChannelKt.Channel$default(-1, (BufferOverflow) null, (Function1) null, 6, (Object) null);
    }

    public final StateFlow<CatalogStartupState> getState() {
        return this.state;
    }

    public final void start() {
        if (this.mutableState.getValue() instanceof CatalogStartupState.Ready) {
            return;
        }
        Job job = this.worker;
        boolean z = job != null && job.isActive();
        if (z) {
            return;
        }
        this.network.startMonitoring();
        this.worker = BuildersKt.launch$default(this.applicationScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.security.CatalogStartupCoordinator$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: CatalogStartupCoordinator.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/CatalogStartupCoordinator$start$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "CatalogStartupCoordinator.kt", l = {60, 80}, nl = {63, 82}, i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "I$0", "Z$0", "L$0", "L$1", "I$0", "Z$0", "J$0"}, n = {"$this$launch", "connectionObserver", "failures", "offline", "$this$launch", "connectionObserver", "failures", "offline", "retryDelay"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.security.CatalogStartupCoordinator$start$1", v = 2)
    @SourceDebugExtension({"SMAP\nCatalogStartupCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CatalogStartupCoordinator.kt\ncom/darkdeveloper/kawaiianimes/data/security/CatalogStartupCoordinator$start$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,88:1\n1#2:89\n102#3,2:90\n104#3:101\n133#3,2:102\n135#3:113\n31#4,9:92\n31#4,9:104\n*S KotlinDebug\n*F\n+ 1 CatalogStartupCoordinator.kt\ncom/darkdeveloper/kawaiianimes/data/security/CatalogStartupCoordinator$start$1\n*L\n65#1:90,2\n65#1:101\n75#1:102,2\n75#1:113\n65#1:92,9\n75#1:104,9\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Job L$1$5f790d9c;
        private int I$0;
        private boolean Z$0;
        private long J$0;
        private int label;
        private /* synthetic */ Object L$0;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass1 = CatalogStartupCoordinator.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = value;
            return anonymousClass1;
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0086  */
        /* JADX WARN: Code duplicated, block: B:16:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:17:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:21:0x00df  */
        /* JADX WARN: Code duplicated, block: B:27:0x0104 A[Catch: CancellationException -> 0x0160, Exception -> 0x0198, all -> 0x02a0, TryCatch #1 {CancellationException -> 0x0160, blocks: (B:14:0x0098, B:18:0x00ad, B:25:0x00fb, B:27:0x0104, B:28:0x0147, B:24:0x00f6), top: B:72:0x00f6, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:28:0x0147 A[Catch: CancellationException -> 0x0160, Exception -> 0x0198, all -> 0x02a0, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0160, blocks: (B:14:0x0098, B:18:0x00ad, B:25:0x00fb, B:27:0x0104, B:28:0x0147, B:24:0x00f6), top: B:72:0x00f6, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x0274  */
        /* JADX WARN: Code duplicated, block: B:61:0x0293  */
        /* JADX WARN: Code duplicated, block: B:7:0x005d A[Catch: all -> 0x02a0, TryCatch #0 {all -> 0x02a0, blocks: (B:5:0x004b, B:7:0x005d, B:9:0x007a, B:13:0x0087, B:14:0x0098, B:18:0x00ad, B:25:0x00fb, B:27:0x0104, B:28:0x0147, B:55:0x0215, B:30:0x0161, B:33:0x016b, B:34:0x016c, B:38:0x0181, B:40:0x0199, B:42:0x01a1, B:46:0x01ae, B:48:0x01b6, B:50:0x01e3, B:53:0x01f9, B:54:0x01ff, B:24:0x00f6, B:60:0x028f), top: B:71:0x0011, inners: #1, #2 }] */
        /* JADX WARN: Code duplicated, block: B:9:0x007a A[Catch: all -> 0x02a0, TryCatch #0 {all -> 0x02a0, blocks: (B:5:0x004b, B:7:0x005d, B:9:0x007a, B:13:0x0087, B:14:0x0098, B:18:0x00ad, B:25:0x00fb, B:27:0x0104, B:28:0x0147, B:55:0x0215, B:30:0x0161, B:33:0x016b, B:34:0x016c, B:38:0x0181, B:40:0x0199, B:42:0x01a1, B:46:0x01ae, B:48:0x01b6, B:50:0x01e3, B:53:0x01f9, B:54:0x01ff, B:24:0x00f6, B:60:0x028f), top: B:71:0x0011, inners: #1, #2 }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v109 */
        /* JADX WARN: Type inference failed for: r0v25, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r0v28, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r0v30 */
        /* JADX WARN: Type inference failed for: r0v6, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r0v67 */
        /* JADX WARN: Type inference failed for: r0v91, types: [int] */
        /* JADX WARN: Type inference failed for: r11v0 */
        /* JADX WARN: Type inference failed for: r11v1 */
        /* JADX WARN: Type inference failed for: r11v12 */
        /* JADX WARN: Type inference failed for: r11v13 */
        /* JADX WARN: Type inference failed for: r11v14 */
        /* JADX WARN: Type inference failed for: r11v15 */
        /* JADX WARN: Type inference failed for: r11v16 */
        /* JADX WARN: Type inference failed for: r11v17 */
        /* JADX WARN: Type inference failed for: r11v18 */
        /* JADX WARN: Type inference failed for: r11v2 */
        /* JADX WARN: Type inference failed for: r11v3 */
        /* JADX WARN: Type inference failed for: r11v4 */
        /* JADX WARN: Type inference failed for: r11v5 */
        /* JADX WARN: Type inference failed for: r11v6 */
        /* JADX WARN: Type inference failed for: r11v7 */
        /* JADX WARN: Type inference failed for: r11v8 */
        /* JADX WARN: Type inference failed for: r11v9 */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 698
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.data.security.CatalogStartupCoordinator.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.security.CatalogStartupCoordinator$start$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: CatalogStartupCoordinator.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/CatalogStartupCoordinator$start$1$3.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "CatalogStartupCoordinator.kt", l = {80}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.security.CatalogStartupCoordinator$start$1$3", v = 2)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ CatalogStartupCoordinator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(CatalogStartupCoordinator $receiver, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, continuation);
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
                        if (this.this$0.retrySignal.receive((Continuation) this) == coroutine_suspended) {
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

    public final void retry() {
        this.retrySignal.trySend-JP2dKIU(Unit.INSTANCE);
    }
}
