package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDevice;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDevicePreference;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDiscoveryState;
import com.darkdeveloper.kawaiianimes.domain.cast.CastManager;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPhase;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPlaybackState;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.SwitchBootstraps;
import java.net.ConnectException;
import java.net.DatagramSocket;
import java.net.Inet4Address;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: DesktopCastManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 ¨\u00012\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0004§\u0001¨\u0001B\u008d\u0001\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b\u0018\u00010\u0007\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\t0\r\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010k\u001a\u0004\u0018\u00010K2\u0006\u0010l\u001a\u00020\tH\u0082@¢\u0006\u0002\u0010mJ\u000e\u0010n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u000e\u0010o\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u0002J\b\u0010p\u001a\u000201H\u0002J5\u0010q\u001a\u00020r2\u0006\u0010s\u001a\u00020t2\b\b\u0002\u0010u\u001a\u0002012\b\b\u0002\u0010v\u001a\u0002012\n\b\u0002\u0010w\u001a\u0004\u0018\u00010xH\u0002¢\u0006\u0002\u0010yJ\b\u0010z\u001a\u00020rH\u0002J\u0010\u0010{\u001a\u00020r2\u0006\u0010|\u001a\u00020\tH\u0002J\b\u0010}\u001a\u00020rH\u0016J\b\u0010~\u001a\u00020rH\u0002J\b\u0010\u007f\u001a\u00020rH\u0016J\u0012\u0010\u0080\u0001\u001a\u00020r2\u0007\u0010\u0081\u0001\u001a\u00020*H\u0016J\t\u0010\u0082\u0001\u001a\u00020rH\u0016JL\u0010\u0083\u0001\u001a\u00020r2\u0007\u0010\u0084\u0001\u001a\u00020\t2\u0014\u0010\u0085\u0001\u001a\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020\t2\u0007\u0010\u0088\u0001\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u0002012\u0007\u0010\u008a\u0001\u001a\u00020\tH\u0016J4\u0010\u008b\u0001\u001a\u00020r2\u0007\u0010\u0081\u0001\u001a\u00020K2\u0007\u0010\u008c\u0001\u001a\u00020\t2\u0007\u0010\u0087\u0001\u001a\u00020\t2\u0007\u0010\u008d\u0001\u001a\u000201H\u0082@¢\u0006\u0003\u0010\u008e\u0001J=\u0010\u008f\u0001\u001a\u00020r2\u0007\u0010\u0090\u0001\u001a\u00020\u000b2\u0007\u0010\u008c\u0001\u001a\u00020\t2\u0007\u0010\u0087\u0001\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u0002012\u0007\u0010\u008d\u0001\u001a\u000201H\u0082@¢\u0006\u0003\u0010\u0091\u0001J\u0017\u0010\u0092\u0001\u001a\u00020\t2\f\u0010!\u001a\b0\u0093\u0001j\u0003`\u0094\u0001H\u0002J\u001b\u0010\u0095\u0001\u001a\u00020r2\u0007\u0010\u008d\u0001\u001a\u0002012\u0007\u0010\u0096\u0001\u001a\u00020\u000fH\u0002J\t\u0010\u0097\u0001\u001a\u00020rH\u0016J\t\u0010\u0098\u0001\u001a\u00020rH\u0016J\t\u0010\u0099\u0001\u001a\u00020rH\u0016J\u0012\u0010\u009a\u0001\u001a\u00020r2\u0007\u0010\u0089\u0001\u001a\u000201H\u0016J\u0012\u0010\u009b\u0001\u001a\u00020r2\u0007\u0010\u009c\u0001\u001a\u00020`H\u0002J$\u0010\u009d\u0001\u001a\u00020r2\u0019\u0010\u009e\u0001\u001a\u0014\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020&0\r¢\u0006\u0003\b\u009f\u0001H\u0002J\u0012\u0010 \u0001\u001a\u00020r2\u0007\u0010\u008d\u0001\u001a\u000201H\u0002J\u0011\u0010¡\u0001\u001a\u00020r2\u0006\u0010w\u001a\u00020xH\u0016J\b\u0010h\u001a\u00020iH\u0002J\u0010\u0010¢\u0001\u001a\u00020r2\u0007\u0010£\u0001\u001a\u00020&J\u0012\u0010¤\u0001\u001a\u00020r2\u0007\u0010\u008a\u0001\u001a\u00020\tH\u0016J\t\u0010¥\u0001\u001a\u00020rH\u0002J\t\u0010¦\u0001\u001a\u00020rH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\t0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020&0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u001a\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0 X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010$R\u0016\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010$R\u0014\u00100\u001a\b\u0012\u0004\u0012\u0002010 X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002010\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010$R\u0014\u00104\u001a\b\u0012\u0004\u0012\u0002010 X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00105\u001a\b\u0012\u0004\u0012\u0002010\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010$R\u0014\u00107\u001a\b\u0012\u0004\u0012\u00020&0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020&0\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010$R\u0014\u0010:\u001a\b\u0012\u0004\u0012\u00020;0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010$R\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020?0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010$R\u0016\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010$R\u000e\u0010E\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020HX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010I\u001a\b\u0012\u0004\u0012\u00020K0JX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020MX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020OX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020QX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020K0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010U\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010V\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010W\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Y\u001a\u0004\u0018\u00010ZX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010_\u001a\u0004\u0018\u00010`X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010b\u001a\u0004\u0018\u00010ZX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010c\u001a\u0004\u0018\u00010ZX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010d\u001a\u0004\u0018\u00010ZX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010e\u001a\u0004\u0018\u00010ZX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010f\u001a\u0004\u0018\u00010ZX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010g\u001a\u0004\u0018\u00010ZX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010h\u001a\u0004\u0018\u00010iX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\u000e\bª\u0001\u0012\t\b«\u0001\u0012\u0004\b\u0003\u0010\u0000¨\u0006©\u0001"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager;", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastManager;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "proxyServer", "Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer;", "dlnaLocations", "Lkotlin/Function0;", "Lkotlinx/coroutines/flow/Flow;", "", "chromecastEndpoints", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastEndpoint;", "chromecastFactory", "Lkotlin/Function1;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient;", "memory", "Lcom/darkdeveloper/kawaiianimes/data/cast/CastDeviceMemory;", "localAddressFor", "mainDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "timing", "Lcom/darkdeveloper/kawaiianimes/data/cast/CastTiming;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/darkdeveloper/kawaiianimes/data/cast/CastDeviceMemory;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/darkdeveloper/kawaiianimes/data/cast/CastTiming;)V", "log", "Lco/touchlab/kermit/Logger;", "managerJob", "Lkotlinx/coroutines/CompletableJob;", "mainScope", "ioScope", "_error", "Lkotlinx/coroutines/flow/MutableStateFlow;", "error", "Lkotlinx/coroutines/flow/StateFlow;", "getError", "()Lkotlinx/coroutines/flow/StateFlow;", "_isCasting", "", "isCasting", "_availableDevices", "", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "availableDevices", "getAvailableDevices", "_connectedDevice", "connectedDevice", "getConnectedDevice", "_castPosition", "", "castPosition", "getCastPosition", "_castDuration", "castDuration", "getCastDuration", "_castIsPlaying", "castIsPlaying", "getCastIsPlaying", "_playback", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "playback", "getPlayback", "_discovery", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDiscoveryState;", "discovery", "getDiscovery", "_lastDevice", "lastDevice", "getLastDevice", "dlnaDescriptionProbe", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaDescriptionProbe;", "ssdpDiscovery", "Lcom/darkdeveloper/kawaiianimes/data/cast/SsdpDiscovery;", "dlnaScanner", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaDiscoveryScanner;", "Lcom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$DlnaDevice;", "dlnaController", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaController;", "dlnaCommands", "Lkotlinx/coroutines/sync/Mutex;", "dlnaSeek", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker;", "discoveredDevices", "Ljava/util/concurrent/ConcurrentHashMap;", "chromecastDevices", "selectedDevice", "selectedChromecast", "chromecast", "activeChromecastEndpoint", "chromecastDiscoveryJob", "Lkotlinx/coroutines/Job;", "closed", "castGeneration", "discoveryGeneration", "userPaused", "pendingResume", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker$Request;", "lastVolumeWriteAt", "castJob", "loadTimeoutJob", "pollingJob", "connectionWatchJob", "discoveryTimeoutJob", "stopJob", "volumeSender", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaVolumeSender;", "volumeSenderGeneration", "probeDevice", "location", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lanSsdpLocations", "lanMdnsEndpoints", "nowMs", "publishRemote", "", "phase", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPhase;", "position", "duration", "volume", "", "(Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPhase;JJLjava/lang/Float;)V", "rememberDevice", "failCast", "message", "startDiscovery", "updateDevices", "stopDiscovery", "connectToDevice", "device", "disconnect", "castMedia", "streamUrl", "headers", "", "title", "poster", "positionMs", "mediaKey", "castToDlna", "proxyUrl", "generation", "(Lcom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$DlnaDevice;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "castToChromecast", "endpoint", "(Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastEndpoint;Ljava/lang/String;Ljava/lang/String;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chromecastErrorMessage", "Ljava/lang/Exception;", "Lkotlin/Exception;", "startChromecastPolling", "client", "play", "pause", "stop", "seekTo", "performSeek", "request", "dlnaCommand", "action", "Lkotlin/ExtensionFunctionType;", "startPositionPolling", "setVolume", "setMuted", "muted", "prepareEpisodeChange", "stopPositionPolling", "close", "DlnaDevice", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 7 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 8 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,766:1\n133#2,2:767\n135#2:778\n133#2,2:779\n135#2:790\n133#2,2:804\n135#2:815\n71#2,2:824\n73#2:835\n133#2,2:846\n135#2:857\n164#2,2:873\n166#2:884\n31#3,9:769\n31#3,9:781\n31#3,9:806\n31#3,9:826\n31#3,9:848\n31#3,9:875\n1745#4:791\n1820#4,3:792\n1745#4:798\n1820#4,3:799\n1745#4:816\n1820#4,3:817\n1745#4:820\n1820#4,3:821\n1#5:795\n37#6,2:796\n37#6,2:802\n117#7,10:836\n230#8,5:858\n230#8,5:863\n230#8,5:868\n230#8,5:885\n230#8,5:890\n*S KotlinDebug\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager\n*L\n127#1:767,2\n127#1:778\n143#1:779,2\n143#1:790\n207#1:804,2\n207#1:815\n288#1:824,2\n288#1:835\n405#1:846,2\n405#1:857\n244#1:873,2\n244#1:884\n127#1:769,9\n143#1:781,9\n207#1:806,9\n288#1:826,9\n405#1:848,9\n244#1:875,9\n148#1:791\n148#1:792,3\n154#1:798\n154#1:799,3\n251#1:816\n251#1:817,3\n261#1:820\n261#1:821,3\n150#1:796,2\n156#1:802,2\n367#1:836,10\n540#1:858,5\n668#1:863,5\n700#1:868,5\n245#1:885,5\n689#1:890,5\n*E\n"})
public final class DesktopCastManager implements CastManager, AutoCloseable {
    private final HlsProxyServer proxyServer;
    private final Function0<Flow<String>> dlnaLocations;
    private final Function0<Flow<ChromecastEndpoint>> chromecastEndpoints;
    private final Function1<CoroutineScope, ChromecastClient> chromecastFactory;
    private final CastDeviceMemory memory;
    private final Function1<String, String> localAddressFor;
    private final CoroutineDispatcher mainDispatcher;
    private final CastTiming timing;
    private final Logger log;
    private final CompletableJob managerJob;
    private final CoroutineScope mainScope;
    private final CoroutineScope ioScope;
    private final MutableStateFlow<String> _error;
    private final StateFlow<String> error;
    private final MutableStateFlow<Boolean> _isCasting;
    private final StateFlow<Boolean> isCasting;
    private final MutableStateFlow<List<CastDevice>> _availableDevices;
    private final StateFlow<List<CastDevice>> availableDevices;
    private final MutableStateFlow<CastDevice> _connectedDevice;
    private final StateFlow<CastDevice> connectedDevice;
    private final MutableStateFlow<Long> _castPosition;
    private final StateFlow<Long> castPosition;
    private final MutableStateFlow<Long> _castDuration;
    private final StateFlow<Long> castDuration;
    private final MutableStateFlow<Boolean> _castIsPlaying;
    private final StateFlow<Boolean> castIsPlaying;
    private final MutableStateFlow<CastPlaybackState> _playback;
    private final StateFlow<CastPlaybackState> playback;
    private final MutableStateFlow<CastDiscoveryState> _discovery;
    private final StateFlow<CastDiscoveryState> discovery;
    private final MutableStateFlow<CastDevice> _lastDevice;
    private final StateFlow<CastDevice> lastDevice;
    private final DlnaDescriptionProbe dlnaDescriptionProbe;
    private final SsdpDiscovery ssdpDiscovery;
    private final DlnaDiscoveryScanner<DlnaDevice> dlnaScanner;
    private final DlnaController dlnaController;
    private final Mutex dlnaCommands;
    private final DlnaSeekTracker dlnaSeek;
    private final ConcurrentHashMap<String, DlnaDevice> discoveredDevices;
    private final ConcurrentHashMap<String, ChromecastEndpoint> chromecastDevices;
    private DlnaDevice selectedDevice;
    private ChromecastEndpoint selectedChromecast;
    private ChromecastClient chromecast;
    private ChromecastEndpoint activeChromecastEndpoint;
    private Job chromecastDiscoveryJob;
    private volatile boolean closed;
    private volatile long castGeneration;
    private volatile long discoveryGeneration;
    private boolean userPaused;
    private volatile DlnaSeekTracker.Request pendingResume;
    private volatile long lastVolumeWriteAt;
    private Job castJob;
    private Job loadTimeoutJob;
    private Job pollingJob;
    private Job connectionWatchJob;
    private Job discoveryTimeoutJob;
    private Job stopJob;
    private DlnaVolumeSender volumeSender;
    private long volumeSenderGeneration;

    @Deprecated
    private static String HLS_MIME = "application/vnd.apple.mpegurl";

    @Deprecated
    private static String CHROMECAST_HLS_MIME = "application/x-mpegURL";
    private static final Companion Companion = new Companion(0);

    @JvmField
    public static final int $stable = 8;
    private static final Set<CastPhase> ACTIVE_PHASES = SetsKt.setOf(new CastPhase[]{CastPhase.PLAYING, CastPhase.PAUSED, CastPhase.BUFFERING, CastPhase.RECONNECTING});
    private static final Set<String> LIVE_STATES = SetsKt.setOf(new String[]{"PLAYING", "PAUSED_PLAYBACK"});
    private static final Set<String> IDLE_STATES = SetsKt.setOf(new String[]{"STOPPED", "NO_MEDIA_PRESENT"});

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$castToChromecast$1, reason: invalid class name */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$castToChromecast$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "DesktopCastManager.kt", l = {396, 397, 399, 406, 411}, nl = {397, 398, 400, 409, 420}, i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1"}, n = {"endpoint", "proxyUrl", "title", "existing", "client", "positionMs", "generation", "endpoint", "proxyUrl", "title", "existing", "client", "positionMs", "generation", "endpoint", "proxyUrl", "title", "existing", "client", "positionMs", "generation", "endpoint", "proxyUrl", "title", "existing", "client", "error", "positionMs", "generation", "endpoint", "proxyUrl", "title", "existing", "client", "positionMs", "generation"}, m = "castToChromecast", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        long J$0;
        long J$1;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return DesktopCastManager.this.castToChromecast(null, null, null, 0L, 0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$castToDlna$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$castToDlna$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "DesktopCastManager.kt", l = {771, 375}, nl = {772, 389}, i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0"}, n = {"device", "proxyUrl", "title", "$this$withLock_u24default$iv", "generation", "device", "proxyUrl", "title", "error", "generation"}, m = "castToDlna", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager", v = 2)
    static final class C00701 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        long J$0;
        /* synthetic */ Object result;
        int label;

        C00701(Continuation<? super C00701> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return DesktopCastManager.this.castToDlna(null, null, null, 0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$probeDevice$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$probeDevice$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "DesktopCastManager.kt", l = {124}, nl = {125}, i = {0}, s = {"L$0"}, n = {"location"}, m = "probeDevice", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager", v = 2)
    static final class C00751 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C00751(Continuation<? super C00751> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return DesktopCastManager.this.probeDevice(null, (Continuation) this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private DesktopCastManager(HlsProxyServer proxyServer, Function0<? extends Flow<String>> function0, Function0<? extends Flow<ChromecastEndpoint>> function1, Function1<? super CoroutineScope, ChromecastClient> function2, CastDeviceMemory memory, Function1<? super String, String> function3, CoroutineDispatcher mainDispatcher, CastTiming timing) {
        Intrinsics.checkNotNullParameter(proxyServer, "proxyServer");
        Intrinsics.checkNotNullParameter(function2, "chromecastFactory");
        Intrinsics.checkNotNullParameter(memory, "memory");
        Intrinsics.checkNotNullParameter(function3, "localAddressFor");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(timing, "timing");
        this.proxyServer = proxyServer;
        this.dlnaLocations = function0;
        this.chromecastEndpoints = function1;
        this.chromecastFactory = function2;
        this.memory = memory;
        this.localAddressFor = function3;
        this.mainDispatcher = mainDispatcher;
        this.timing = timing;
        this.log = Logger.Companion.withTag("DesktopCastManager");
        this.managerJob = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.mainScope = CoroutineScopeKt.CoroutineScope(this.managerJob.plus(this.mainDispatcher));
        this.ioScope = CoroutineScopeKt.CoroutineScope(this.managerJob.plus(Dispatchers.getIO()));
        this._error = StateFlowKt.MutableStateFlow((Object) null);
        this.error = FlowKt.asStateFlow(this._error);
        this._isCasting = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.isCasting = FlowKt.asStateFlow(this._isCasting);
        this._availableDevices = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.availableDevices = FlowKt.asStateFlow(this._availableDevices);
        this._connectedDevice = StateFlowKt.MutableStateFlow((Object) null);
        this.connectedDevice = FlowKt.asStateFlow(this._connectedDevice);
        this._castPosition = StateFlowKt.MutableStateFlow(0L);
        this.castPosition = FlowKt.asStateFlow(this._castPosition);
        this._castDuration = StateFlowKt.MutableStateFlow(0L);
        this.castDuration = FlowKt.asStateFlow(this._castDuration);
        this._castIsPlaying = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.castIsPlaying = FlowKt.asStateFlow(this._castIsPlaying);
        this._playback = StateFlowKt.MutableStateFlow(new CastPlaybackState(null, null, false, null, 0L, 0L, null, null, null, null, 1023));
        this.playback = FlowKt.asStateFlow(this._playback);
        this._discovery = StateFlowKt.MutableStateFlow(new CastDiscoveryState(false, false, null, null, 15));
        this.discovery = FlowKt.asStateFlow(this._discovery);
        this._lastDevice = StateFlowKt.MutableStateFlow(this.memory.read());
        this.lastDevice = FlowKt.asStateFlow(this._lastDevice);
        this.dlnaDescriptionProbe = new DlnaDescriptionProbe();
        this.ssdpDiscovery = new SsdpDiscovery(DesktopCastManager::ssdpDiscovery$lambda$0, null, null, 6);
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(this.managerJob.plus(Dispatchers.getIO()));
        Function0<Flow<String>> function4 = this.dlnaLocations;
        this.dlnaScanner = new DlnaDiscoveryScanner<>(CoroutineScope, function4 == null ? () -> {
            return dlnaScanner$lambda$0(r4);
        } : function4, new DesktopCastManager$dlnaScanner$2(this), 0L, 8);
        this.dlnaController = new DlnaController();
        this.dlnaCommands = MutexKt.Mutex$default(false, 1, (Object) null);
        this.dlnaSeek = new DlnaSeekTracker();
        this.discoveredDevices = new ConcurrentHashMap<>();
        this.chromecastDevices = new ConcurrentHashMap<>();
        this.volumeSenderGeneration = -1L;
    }

    public /* synthetic */ DesktopCastManager(HlsProxyServer hlsProxyServer, Function0 function0, Function0 function1, Function1 function2, CastDeviceMemory castDeviceMemory, Function1 function3, CoroutineDispatcher coroutineDispatcher, CastTiming castTiming, int i) {
        this(hlsProxyServer, null, null, DesktopCastManager::_init_$lambda$0, new PreferencesCastDeviceMemory(null, 1), AnonymousClass2.INSTANCE, Dispatchers.getMain(), new CastTiming(0L, 0L, 0L, 0L, 0L, 0L, 63));
    }

    private static final ChromecastClient _init_$lambda$0(CoroutineScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new ChromecastClient(it, null, 0L, 0L, 0L, 0L, 62);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$2, reason: invalid class name */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<String, String> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(1, DesktopCastSupportKt.class, "localAddressTowards", "localAddressTowards(Ljava/lang/String;)Ljava/lang/String;", 1);
        }

        private static String invoke(String p0) {
            return DesktopCastSupportKt.localAddressTowards(p0);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
            return DesktopCastSupportKt.localAddressTowards((String) p1);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final StateFlow<String> getError() {
        return this.error;
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final StateFlow<Boolean> isCasting() {
        return this.isCasting;
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final StateFlow<List<CastDevice>> getAvailableDevices() {
        return this.availableDevices;
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final StateFlow<CastDevice> getConnectedDevice() {
        return this.connectedDevice;
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final StateFlow<Long> getCastPosition() {
        return this.castPosition;
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final StateFlow<Long> getCastDuration() {
        return this.castDuration;
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final StateFlow<Boolean> getCastIsPlaying() {
        return this.castIsPlaying;
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final StateFlow<CastPlaybackState> getPlayback() {
        return this.playback;
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final StateFlow<CastDiscoveryState> getDiscovery() {
        return this.discovery;
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final StateFlow<CastDevice> getLastDevice() {
        return this.lastDevice;
    }

    private static final Unit ssdpDiscovery$lambda$0$0() {
        return Unit.INSTANCE;
    }

    private static final Function0 ssdpDiscovery$lambda$0() {
        return DesktopCastManager::ssdpDiscovery$lambda$0$0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$DlnaDevice.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\f¨\u0006!"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$DlnaDevice;", "", "id", "", "name", "locationUrl", "stableId", "manufacturer", "model", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getLocationUrl", "getStableId", "getManufacturer", "getModel", "host", "getHost", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension({"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$DlnaDevice\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,766:1\n1#2:767\n*E\n"})
    static final /* data */ class DlnaDevice {
        private final String id;
        private final String name;
        private final String locationUrl;
        private final String stableId;
        private final String manufacturer;
        private final String model;

        private String component1() {
            return this.id;
        }

        private String component2() {
            return this.name;
        }

        private String component3() {
            return this.locationUrl;
        }

        private String component4() {
            return this.stableId;
        }

        private String component5() {
            return this.manufacturer;
        }

        private String component6() {
            return this.model;
        }

        private static DlnaDevice copy(String id, String name, String locationUrl, String stableId, String manufacturer, String model) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(locationUrl, "locationUrl");
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            return new DlnaDevice(id, name, locationUrl, stableId, manufacturer, model);
        }

        public final String toString() {
            return "DlnaDevice(id=" + this.id + ", name=" + this.name + ", locationUrl=" + this.locationUrl + ", stableId=" + this.stableId + ", manufacturer=" + this.manufacturer + ", model=" + this.model + ")";
        }

        public final int hashCode() {
            return (((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.locationUrl.hashCode()) * 31) + this.stableId.hashCode()) * 31) + (this.manufacturer == null ? 0 : this.manufacturer.hashCode())) * 31) + (this.model == null ? 0 : this.model.hashCode());
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DlnaDevice)) {
                return false;
            }
            DlnaDevice dlnaDevice = (DlnaDevice) other;
            return Intrinsics.areEqual(this.id, dlnaDevice.id) && Intrinsics.areEqual(this.name, dlnaDevice.name) && Intrinsics.areEqual(this.locationUrl, dlnaDevice.locationUrl) && Intrinsics.areEqual(this.stableId, dlnaDevice.stableId) && Intrinsics.areEqual(this.manufacturer, dlnaDevice.manufacturer) && Intrinsics.areEqual(this.model, dlnaDevice.model);
        }

        public DlnaDevice(String id, String name, String locationUrl, String stableId, String manufacturer, String model) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(locationUrl, "locationUrl");
            Intrinsics.checkNotNullParameter(stableId, "stableId");
            this.id = id;
            this.name = name;
            this.locationUrl = locationUrl;
            this.stableId = stableId;
            this.manufacturer = manufacturer;
            this.model = model;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getLocationUrl() {
            return this.locationUrl;
        }

        public final String getStableId() {
            return this.stableId;
        }

        public final String getManufacturer() {
            return this.manufacturer;
        }

        public final String getModel() {
            return this.model;
        }

        public final String getHost() {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                DlnaDevice $this$_get_host__u24lambda_u240 = this;
                obj = Result.constructor-impl(new URI($this$_get_host__u24lambda_u240.locationUrl).getHost());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Object obj2 = obj;
            return (String) (Result.isFailure-impl(obj2) ? null : obj2);
        }

        private static /* synthetic */ DlnaDevice copy$default$19e4544(DlnaDevice dlnaDevice, String str, String str2, String str3, String str4, String str5, String str6, int i) {
            if ((i & 1) != 0) {
                str = dlnaDevice.id;
            }
            if ((i & 2) != 0) {
                str2 = dlnaDevice.name;
            }
            if ((i & 4) != 0) {
                str3 = dlnaDevice.locationUrl;
            }
            if ((i & 8) != 0) {
                str4 = dlnaDevice.stableId;
            }
            if ((i & 16) != 0) {
                str5 = dlnaDevice.manufacturer;
            }
            if ((i & 32) != 0) {
                str6 = dlnaDevice.model;
            }
            String str7 = str;
            String str8 = str2;
            String str9 = str3;
            String str10 = str4;
            Intrinsics.checkNotNullParameter(str7, "id");
            Intrinsics.checkNotNullParameter(str8, "name");
            Intrinsics.checkNotNullParameter(str9, "locationUrl");
            Intrinsics.checkNotNullParameter(str10, "stableId");
            return new DlnaDevice(str7, str8, str9, str10, str5, str6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Type inference failed for: r0v7, types: [int, java.lang.Throwable] */
    public final Object probeDevice(String location, Continuation<? super DlnaDevice> continuation) {
        C00751 c00751;
        DlnaDevice dlnaDevice;
        Object objWithContext;
        DlnaDevice dlnaDevice2;
        if (continuation instanceof C00751) {
            C00751 c00752 = (C00751) continuation;
            c00751 = c00752;
            if ((c00752.label & Integer.MIN_VALUE) != 0) {
                c00751.label -= Integer.MIN_VALUE;
            } else {
                c00751 = new C00751(continuation);
            }
        } else {
            c00751 = new C00751(continuation);
        }
        Object $result = c00751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r0 = c00751.label;
        try {
            switch (r0) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    DlnaDescriptionProbe dlnaDescriptionProbe = this.dlnaDescriptionProbe;
                    C00751 c00753 = c00751;
                    c00753.L$0 = location;
                    c00751.label = 1;
                    objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new DlnaDescriptionProbe$inspect$2(dlnaDescriptionProbe, location, null), c00753);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    location = (String) c00751.L$0;
                    ResultKt.throwOnFailure($result);
                    objWithContext = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            DlnaController description = (DlnaController) objWithContext;
            if (description.getLastError() == null) {
                if (description.getHasAvTransport$KawaiiAnimesKMP_composeApp()) {
                    String str = location;
                    String deviceName = description.getDeviceName();
                    if (deviceName == null) {
                        deviceName = description.getStableId();
                        if (deviceName == null) {
                            deviceName = "TV DLNA";
                        }
                    }
                    String str2 = location;
                    String stableId = description.getStableId();
                    if (stableId == null) {
                        stableId = location;
                    }
                    dlnaDevice2 = new DlnaDevice(str, deviceName, str2, stableId, description.getManufacturer(), description.getModel());
                } else {
                    dlnaDevice2 = null;
                }
            } else {
                BaseLogger baseLogger = this.log;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                    String str3 = "Descripción DLNA inválida " + location + ": " + description.getLastError();
                }
                dlnaDevice2 = null;
            }
            dlnaDevice = dlnaDevice2;
        } catch (CancellationException e) {
            throw r0;
        } catch (Exception error) {
            BaseLogger baseLogger2 = this.log;
            baseLogger2.getTag();
            BaseLogger this_$iv$iv2 = baseLogger2;
            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                String str4 = "No se pudo verificar la descripción DLNA: " + location;
            }
            dlnaDevice = null;
        }
        return dlnaDevice;
    }

    private final Flow<String> lanSsdpLocations() {
        Iterable $this$map$iv = DesktopCastSupportKt.localIpv4Addresses();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Inet4Address address = (Inet4Address) item$iv$iv;
            destination$iv$iv.add(new SsdpDiscovery(DesktopCastManager::lanSsdpLocations$lambda$0$0, () -> {
                return lanSsdpLocations$lambda$0$1(r3);
            }, null, 4).locations());
        }
        ArrayList arrayList = (List) destination$iv$iv;
        Flow[] flowArr = (Flow[]) (arrayList.isEmpty() ? CollectionsKt.listOf(this.ssdpDiscovery.locations()) : arrayList).toArray(new Flow[0]);
        return FlowKt.merge((Flow[]) Arrays.copyOf(flowArr, flowArr.length));
    }

    private static final Unit lanSsdpLocations$lambda$0$0$0() {
        return Unit.INSTANCE;
    }

    private static final Function0 lanSsdpLocations$lambda$0$0() {
        return DesktopCastManager::lanSsdpLocations$lambda$0$0$0;
    }

    private static final DatagramSocket lanSsdpLocations$lambda$0$1(Inet4Address $address) {
        return DesktopCastSupportKt.multicastSocketOn($address);
    }

    private static Flow<ChromecastEndpoint> lanMdnsEndpoints() {
        Iterable $this$map$iv = DesktopCastSupportKt.localIpv4Addresses();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Inet4Address address = (Inet4Address) item$iv$iv;
            destination$iv$iv.add(new MdnsCastDiscovery(() -> {
                return lanMdnsEndpoints$lambda$0$0(r2);
            }, null, 0L, 0, 14).endpoints());
        }
        ArrayList arrayList = (List) destination$iv$iv;
        Flow[] flowArr = (Flow[]) (arrayList.isEmpty() ? CollectionsKt.listOf(new MdnsCastDiscovery(null, null, 0L, 0, 15).endpoints()) : arrayList).toArray(new Flow[0]);
        return FlowKt.merge((Flow[]) Arrays.copyOf(flowArr, flowArr.length));
    }

    private static final DatagramSocket lanMdnsEndpoints$lambda$0$0(Inet4Address $address) {
        return DesktopCastSupportKt.multicastSocketOn($address);
    }

    private static long nowMs() {
        return System.nanoTime() / 1000000;
    }

    private final void rememberDevice() {
        CastDevice device = (CastDevice) this._connectedDevice.getValue();
        if (device == null || Intrinsics.areEqual(this._lastDevice.getValue(), device)) {
            return;
        }
        this._lastDevice.setValue(device);
        this.memory.write(device);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void failCast(String message) {
        this.castGeneration++;
        Job job = this.castJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        DlnaVolumeSender dlnaVolumeSender = this.volumeSender;
        if (dlnaVolumeSender != null) {
            dlnaVolumeSender.close();
        }
        this.volumeSender = null;
        ChromecastClient chromecastClient = this.chromecast;
        if (chromecastClient != null) {
            chromecastClient.close();
        }
        this.chromecast = null;
        this.activeChromecastEndpoint = null;
        BuildersKt.launch$default(this.ioScope, (CoroutineContext) null, (CoroutineStart) null, new C00741(this.dlnaController.pendingCancellation(), null), 3, (Object) null);
        Job job2 = this.loadTimeoutJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        stopPositionPolling();
        this.proxyServer.cancelActiveStream();
        this._isCasting.setValue(Boolean.FALSE);
        this._castIsPlaying.setValue(Boolean.FALSE);
        this._error.setValue(message);
        publishRemote$default$38c9a46d(this, CastPhase.FAILED, 0L, 0L, null, 14);
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$failCast$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$failCast$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopCastManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$failCast$1", v = 2)
    static final class C00741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Function0<Unit> $cancelPending;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00741(Function0<Unit> function0, Continuation<? super C00741> continuation) {
            super(2, continuation);
            this.$cancelPending = function0;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C00741(this.$cancelPending, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            this.$cancelPending.invoke();
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final void startDiscovery() {
        if (this.closed) {
            return;
        }
        this._error.setValue((Object) null);
        this.discoveryGeneration++;
        long generation = this.discoveryGeneration;
        this._discovery.setValue(new CastDiscoveryState(true, false, null, null, 14));
        this.discoveredDevices.clear();
        this.chromecastDevices.clear();
        updateDevices();
        Job job = this.discoveryTimeoutJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.discoveryTimeoutJob = BuildersKt.launch$default(this.mainScope, (CoroutineContext) null, (CoroutineStart) null, new C00791(generation, null), 3, (Object) null);
        Job job2 = this.chromecastDiscoveryJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.chromecastDiscoveryJob = BuildersKt.launch$default(this.ioScope, (CoroutineContext) null, (CoroutineStart) null, new C00802(generation, null), 3, (Object) null);
        this.dlnaScanner.start((v2, v3) -> {
            return startDiscovery$lambda$0(r1, r2, v2, v3);
        }, (v1) -> {
            return startDiscovery$lambda$1(r2, v1);
        });
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startDiscovery$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startDiscovery$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopCastManager.kt", l = {220}, nl = {221}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startDiscovery$1", v = 2)
    @SourceDebugExtension({"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startDiscovery$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,766:1\n230#2,5:767\n*S KotlinDebug\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startDiscovery$1\n*L\n221#1:767,5\n*E\n"})
    static final class C00791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ long $generation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00791(long $generation, Continuation<? super C00791> continuation) {
            super(2, continuation);
            this.$generation = $generation;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DesktopCastManager.this.new C00791(this.$generation, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object prevValue$iv;
            Object nextValue$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(DesktopCastManager.this.timing.getDiscoveryWindowMs(), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (this.$generation == DesktopCastManager.this.discoveryGeneration) {
                MutableStateFlow $this$update$iv = DesktopCastManager.this._discovery;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    nextValue$iv = CastDiscoveryState.copy$default$367c8d68((CastDiscoveryState) prevValue$iv, false, true, null, null, 12);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startDiscovery$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startDiscovery$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopCastManager.kt", l = {227}, nl = {234}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startDiscovery$2", v = 2)
    static final class C00802 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ long $generation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00802(long $generation, Continuation<? super C00802> continuation) {
            super(2, continuation);
            this.$generation = $generation;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DesktopCastManager.this.new C00802(this.$generation, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startDiscovery$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: DesktopCastManager.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startDiscovery$2$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
        static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Flow<? extends ChromecastEndpoint>> {
            AnonymousClass1(DesktopCastManager desktopCastManager) {
                super(0, desktopCastManager, DesktopCastManager.class, "lanMdnsEndpoints", "lanMdnsEndpoints()Lkotlinx/coroutines/flow/Flow;", 0);
            }

            private Flow<ChromecastEndpoint> invoke() {
                return DesktopCastManager.access$lanMdnsEndpoints((DesktopCastManager) ((CallableReference) this).receiver);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final /* bridge */ /* synthetic */ Object m40invoke() {
                return DesktopCastManager.access$lanMdnsEndpoints((DesktopCastManager) ((CallableReference) this).receiver);
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    AnonymousClass1 anonymousClass1 = DesktopCastManager.this.chromecastEndpoints;
                    if (anonymousClass1 == null) {
                        anonymousClass1 = new AnonymousClass1(DesktopCastManager.this);
                    }
                    Flow flowCatch = FlowKt.catch((Flow) anonymousClass1.invoke(), new C00042(DesktopCastManager.this, null));
                    final DesktopCastManager desktopCastManager = DesktopCastManager.this;
                    final long j = this.$generation;
                    this.label = 1;
                    if (flowCatch.collect(new FlowCollector() { // from class: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager.startDiscovery.2.3

                        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startDiscovery$2$3$1, reason: invalid class name */
                        /* JADX INFO: compiled from: DesktopCastManager.kt */
                        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startDiscovery$2$3$1.class */
                        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
                        @DebugMetadata(f = "DesktopCastManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startDiscovery$2$3$1", v = 2)
                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            private int label;
                            private /* synthetic */ long $generation;
                            private /* synthetic */ DesktopCastManager this$0;
                            private /* synthetic */ ChromecastEndpoint $endpoint;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            AnonymousClass1(long $generation, DesktopCastManager $receiver, ChromecastEndpoint $endpoint, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$generation = $generation;
                                this.this$0 = $receiver;
                                this.$endpoint = $endpoint;
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$generation, this.this$0, this.$endpoint, continuation);
                            }

                            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                            }

                            public final Object invokeSuspend(Object $result) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i = this.label;
                                ResultKt.throwOnFailure($result);
                                if (this.$generation != this.this$0.discoveryGeneration) {
                                    return Unit.INSTANCE;
                                }
                                this.this$0.chromecastDevices.put(this.$endpoint.getId(), this.$endpoint);
                                this.this$0.updateDevices();
                                return Unit.INSTANCE;
                            }

                            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                            }
                        }

                        private Object emit(ChromecastEndpoint endpoint, Continuation<? super Unit> continuation) {
                            Object objWithContext = BuildersKt.withContext(desktopCastManager.mainDispatcher, new AnonymousClass1(j, desktopCastManager, endpoint, null), continuation);
                            return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
                        }

                        public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            Object objWithContext = BuildersKt.withContext(desktopCastManager.mainDispatcher, new AnonymousClass1(j, desktopCastManager, (ChromecastEndpoint) value, null), $completion);
                            return objWithContext != IntrinsicsKt.getCOROUTINE_SUSPENDED() ? Unit.INSTANCE : objWithContext;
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

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startDiscovery$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DesktopCastManager.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startDiscovery$2$2.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastEndpoint;", "it", ""})
        @DebugMetadata(f = "DesktopCastManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startDiscovery$2$2", v = 2)
        @SourceDebugExtension({"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startDiscovery$2$2\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,766:1\n133#2,2:767\n135#2:778\n31#3,9:769\n*S KotlinDebug\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startDiscovery$2$2\n*L\n226#1:767,2\n226#1:778\n226#1:769,9\n*E\n"})
        static final class C00042 extends SuspendLambda implements Function3<FlowCollector<? super ChromecastEndpoint>, Throwable, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ DesktopCastManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00042(DesktopCastManager $receiver, Continuation<? super C00042> continuation) {
                super(3, continuation);
                this.this$0 = $receiver;
            }

            private Object invoke$65189443(Throwable p2, Continuation<? super Unit> continuation) {
                C00042 c00042 = new C00042(this.this$0, continuation);
                c00042.L$0 = p2;
                return c00042.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                BaseLogger baseLogger = this.this$0.log;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn);
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                C00042 c00042 = new C00042(this.this$0, (Continuation) p3);
                c00042.L$0 = (Throwable) p2;
                return c00042.invokeSuspend(Unit.INSTANCE);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private static final Unit startDiscovery$lambda$0(DesktopCastManager this$0, long $generation, String location, DlnaDevice device) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(device, "device");
        BuildersKt.launch$default(this$0.mainScope, (CoroutineContext) null, (CoroutineStart) null, new DesktopCastManager$startDiscovery$3$1($generation, this$0, location, device, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    private static final Unit startDiscovery$lambda$1(DesktopCastManager this$0, Exception error) {
        Object prevValue$iv;
        Object nextValue$iv;
        Intrinsics.checkNotNullParameter(error, "error");
        BaseLogger baseLogger = this$0.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error);
        MutableStateFlow<CastDiscoveryState> mutableStateFlow = this$0._discovery;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = CastDiscoveryState.copy$default$367c8d68((CastDiscoveryState) prevValue$iv, false, false, null, "No se pudo buscar por DLNA. Pulsa «Buscar de nuevo».", 7);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateDevices() {
        Iterable iterableValues = this.chromecastDevices.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$map$iv = iterableValues;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ChromecastEndpoint endpoint = (ChromecastEndpoint) item$iv$iv;
            destination$iv$iv.add(new CastDevice(endpoint.getId(), endpoint.getName(), CastDevice.DeviceType.CHROMECAST, null, endpoint.getModel(), endpoint.getHost(), endpoint.getId(), 8));
        }
        ArrayList arrayList = (List) destination$iv$iv;
        Iterable iterableValues2 = this.discoveredDevices.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues2, "<get-values>(...)");
        Iterable $this$map$iv2 = iterableValues2;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            DlnaDevice device = (DlnaDevice) item$iv$iv2;
            destination$iv$iv2.add(new CastDevice(device.getId(), device.getName(), CastDevice.DeviceType.DLNA, device.getManufacturer(), device.getModel(), device.getHost(), device.getStableId()));
        }
        List devices = CollectionsKt.plus(arrayList, (List) destination$iv$iv2);
        MutableStateFlow<List<CastDevice>> mutableStateFlow = this._availableDevices;
        CastDevicePreference castDevicePreference = CastDevicePreference.INSTANCE;
        mutableStateFlow.setValue(CastDevicePreference.choices(devices, (CastDevice) this._lastDevice.getValue()).getDevices());
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final void stopDiscovery() {
        this.discoveryGeneration++;
        Job job = this.discoveryTimeoutJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.discoveryTimeoutJob = null;
        Job job2 = this.chromecastDiscoveryJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.chromecastDiscoveryJob = null;
        this._discovery.setValue(new CastDiscoveryState(false, true, null, null, 13));
        this.dlnaScanner.stop();
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final void connectToDevice(CastDevice device) {
        Intrinsics.checkNotNullParameter(device, "device");
        if (this.closed) {
            return;
        }
        CastDevice castDevice = (CastDevice) this._connectedDevice.getValue();
        if (!Intrinsics.areEqual(castDevice != null ? castDevice.getId() : null, device.getId()) && ((CastPlaybackState) this._playback.getValue()).getPhase().getOwnsPlayback()) {
            stop();
        }
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str = "connectToDevice: " + device.getName();
        }
        this._connectedDevice.setValue(device);
        this.selectedDevice = this.discoveredDevices.get(device.getId());
        this.selectedChromecast = this.chromecastDevices.get(device.getId());
        publishRemote$default$38c9a46d(this, CastPhase.CONNECTING, 0L, 0L, null, 14);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final void disconnect() {
        stop();
        this._connectedDevice.setValue((Object) null);
        this.selectedDevice = null;
        this.selectedChromecast = null;
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final void castMedia(String streamUrl, Map<String, String> headers, String title, String poster, long positionMs, String mediaKey) {
        CastDevice device;
        DlnaSeekTracker.Request requestBegin;
        Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(poster, "poster");
        Intrinsics.checkNotNullParameter(mediaKey, "mediaKey");
        if (this.closed || (device = (CastDevice) this._connectedDevice.getValue()) == null) {
            return;
        }
        DlnaDevice dlnaDevice = this.selectedDevice;
        DlnaDevice dlnaDevice2 = (dlnaDevice == null || !Intrinsics.areEqual(dlnaDevice.getId(), device.getId())) ? null : dlnaDevice;
        DlnaDevice target = dlnaDevice2;
        ChromecastEndpoint chromecastEndpoint = this.selectedChromecast;
        ChromecastEndpoint chromecastEndpoint2 = (chromecastEndpoint == null || !Intrinsics.areEqual(chromecastEndpoint.getId(), device.getId())) ? null : chromecastEndpoint;
        ChromecastEndpoint chromecastTarget = chromecastEndpoint2;
        if (target == null && chromecastTarget == null) {
            failCast("El televisor seleccionado ya no está disponible. Vuelve a buscarlo.");
            return;
        }
        this._error.setValue((Object) null);
        this.castGeneration++;
        long generation = this.castGeneration;
        Job job = this.castJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.userPaused = false;
        this.dlnaSeek.reset();
        Long lValueOf = Long.valueOf(positionMs);
        long it = lValueOf.longValue();
        DesktopCastManager desktopCastManager = this;
        Long l = (it > 0L ? 1 : (it == 0L ? 0 : -1)) > 0 && chromecastTarget == null ? lValueOf : null;
        if (l != null) {
            Long l2 = l;
            DlnaSeekTracker dlnaSeekTracker = this.dlnaSeek;
            long p0 = l2.longValue();
            desktopCastManager = desktopCastManager;
            requestBegin = dlnaSeekTracker.begin(p0);
        } else {
            requestBegin = null;
        }
        desktopCastManager.pendingResume = requestBegin;
        this._playback.setValue(new CastPlaybackState(mediaKey, title, false, CastPhase.PREPARING, positionMs, 0L, this.dlnaSeek.getTargetMs(), null, null, null, 932));
        stopDiscovery();
        stopPositionPolling();
        Job job2 = this.loadTimeoutJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.loadTimeoutJob = BuildersKt.launch$default(this.mainScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(generation, null), 3, (Object) null);
        this.castJob = BuildersKt.launch$default(this.ioScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(generation, chromecastTarget, target, streamUrl, headers, positionMs, title, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$castMedia$3, reason: invalid class name */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$castMedia$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopCastManager.kt", l = {335}, nl = {336}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$castMedia$3", v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ long $generation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(long $generation, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$generation = $generation;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DesktopCastManager.this.new AnonymousClass3(this.$generation, continuation);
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
                    if (DelayKt.delay(DesktopCastManager.this.timing.getLoadTimeoutMs(), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (this.$generation != DesktopCastManager.this.castGeneration) {
                return Unit.INSTANCE;
            }
            DesktopCastManager.this.failCast(DesktopCastManager.this.proxyServer.getHasReceiverRequests() ? "El televisor no pudo iniciar el vídeo. La carga no llegó a confirmarse." : "El televisor no accedió al vídeo compartido por el equipo. Comprueba la red local y el firewall.");
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$castMedia$4, reason: invalid class name */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$castMedia$4.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopCastManager.kt", l = {344, 349, 352, 353, 354, 359}, nl = {345, 767, 353, 354, 355, 363}, i = {1, 2, 2, 3, 3, 4, 4, 5}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0"}, n = {"routeHost", "routeHost", "proxyUrl", "routeHost", "proxyUrl", "routeHost", "proxyUrl", "error"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$castMedia$4", v = 2)
    @SourceDebugExtension({"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$castMedia$4\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,766:1\n1#2:767\n133#3,2:768\n135#3:779\n31#4,9:770\n*S KotlinDebug\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$castMedia$4\n*L\n358#1:768,2\n358#1:779\n358#1:770,9\n*E\n"})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private Object L$1;
        private int label;
        private /* synthetic */ long $generation;
        private /* synthetic */ ChromecastEndpoint $chromecastTarget;
        private /* synthetic */ DlnaDevice $target;
        private /* synthetic */ String $streamUrl;
        private /* synthetic */ Map<String, String> $headers;
        private /* synthetic */ long $positionMs;
        private /* synthetic */ String $title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(long $generation, ChromecastEndpoint $chromecastTarget, DlnaDevice $target, String $streamUrl, Map<String, String> map, long $positionMs, String $title, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$generation = $generation;
            this.$chromecastTarget = $chromecastTarget;
            this.$target = $target;
            this.$streamUrl = $streamUrl;
            this.$headers = map;
            this.$positionMs = $positionMs;
            this.$title = $title;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DesktopCastManager.this.new AnonymousClass4(this.$generation, this.$chromecastTarget, this.$target, this.$streamUrl, this.$headers, this.$positionMs, this.$title, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0070 A[Catch: CancellationException -> 0x0234, Exception -> 0x0237, TryCatch #2 {CancellationException -> 0x0234, Exception -> 0x0237, blocks: (B:5:0x0038, B:7:0x0043, B:14:0x0061, B:16:0x0070, B:18:0x0074, B:20:0x007c, B:27:0x0094, B:31:0x00c4, B:38:0x0102, B:40:0x010b, B:41:0x0119, B:42:0x011a, B:44:0x0129, B:46:0x012d, B:52:0x018a, B:54:0x0191, B:61:0x01e1, B:63:0x01e8, B:23:0x0084, B:25:0x008c, B:11:0x0059, B:37:0x00fd, B:51:0x0186, B:59:0x01da, B:68:0x022d), top: B:83:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:18:0x0074 A[Catch: CancellationException -> 0x0234, Exception -> 0x0237, TryCatch #2 {CancellationException -> 0x0234, Exception -> 0x0237, blocks: (B:5:0x0038, B:7:0x0043, B:14:0x0061, B:16:0x0070, B:18:0x0074, B:20:0x007c, B:27:0x0094, B:31:0x00c4, B:38:0x0102, B:40:0x010b, B:41:0x0119, B:42:0x011a, B:44:0x0129, B:46:0x012d, B:52:0x018a, B:54:0x0191, B:61:0x01e1, B:63:0x01e8, B:23:0x0084, B:25:0x008c, B:11:0x0059, B:37:0x00fd, B:51:0x0186, B:59:0x01da, B:68:0x022d), top: B:83:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:20:0x007c A[Catch: CancellationException -> 0x0234, Exception -> 0x0237, TryCatch #2 {CancellationException -> 0x0234, Exception -> 0x0237, blocks: (B:5:0x0038, B:7:0x0043, B:14:0x0061, B:16:0x0070, B:18:0x0074, B:20:0x007c, B:27:0x0094, B:31:0x00c4, B:38:0x0102, B:40:0x010b, B:41:0x0119, B:42:0x011a, B:44:0x0129, B:46:0x012d, B:52:0x018a, B:54:0x0191, B:61:0x01e1, B:63:0x01e8, B:23:0x0084, B:25:0x008c, B:11:0x0059, B:37:0x00fd, B:51:0x0186, B:59:0x01da, B:68:0x022d), top: B:83:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0084 A[Catch: CancellationException -> 0x0234, Exception -> 0x0237, TryCatch #2 {CancellationException -> 0x0234, Exception -> 0x0237, blocks: (B:5:0x0038, B:7:0x0043, B:14:0x0061, B:16:0x0070, B:18:0x0074, B:20:0x007c, B:27:0x0094, B:31:0x00c4, B:38:0x0102, B:40:0x010b, B:41:0x0119, B:42:0x011a, B:44:0x0129, B:46:0x012d, B:52:0x018a, B:54:0x0191, B:61:0x01e1, B:63:0x01e8, B:23:0x0084, B:25:0x008c, B:11:0x0059, B:37:0x00fd, B:51:0x0186, B:59:0x01da, B:68:0x022d), top: B:83:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:25:0x008c A[Catch: CancellationException -> 0x0234, Exception -> 0x0237, TryCatch #2 {CancellationException -> 0x0234, Exception -> 0x0237, blocks: (B:5:0x0038, B:7:0x0043, B:14:0x0061, B:16:0x0070, B:18:0x0074, B:20:0x007c, B:27:0x0094, B:31:0x00c4, B:38:0x0102, B:40:0x010b, B:41:0x0119, B:42:0x011a, B:44:0x0129, B:46:0x012d, B:52:0x018a, B:54:0x0191, B:61:0x01e1, B:63:0x01e8, B:23:0x0084, B:25:0x008c, B:11:0x0059, B:37:0x00fd, B:51:0x0186, B:59:0x01da, B:68:0x022d), top: B:83:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x0092  */
        /* JADX WARN: Code duplicated, block: B:29:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:30:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:34:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:40:0x010b A[Catch: CancellationException -> 0x0234, Exception -> 0x0237, TryCatch #2 {CancellationException -> 0x0234, Exception -> 0x0237, blocks: (B:5:0x0038, B:7:0x0043, B:14:0x0061, B:16:0x0070, B:18:0x0074, B:20:0x007c, B:27:0x0094, B:31:0x00c4, B:38:0x0102, B:40:0x010b, B:41:0x0119, B:42:0x011a, B:44:0x0129, B:46:0x012d, B:52:0x018a, B:54:0x0191, B:61:0x01e1, B:63:0x01e8, B:23:0x0084, B:25:0x008c, B:11:0x0059, B:37:0x00fd, B:51:0x0186, B:59:0x01da, B:68:0x022d), top: B:83:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x011a A[Catch: CancellationException -> 0x0234, Exception -> 0x0237, TryCatch #2 {CancellationException -> 0x0234, Exception -> 0x0237, blocks: (B:5:0x0038, B:7:0x0043, B:14:0x0061, B:16:0x0070, B:18:0x0074, B:20:0x007c, B:27:0x0094, B:31:0x00c4, B:38:0x0102, B:40:0x010b, B:41:0x0119, B:42:0x011a, B:44:0x0129, B:46:0x012d, B:52:0x018a, B:54:0x0191, B:61:0x01e1, B:63:0x01e8, B:23:0x0084, B:25:0x008c, B:11:0x0059, B:37:0x00fd, B:51:0x0186, B:59:0x01da, B:68:0x022d), top: B:83:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x0129 A[Catch: CancellationException -> 0x0234, Exception -> 0x0237, TryCatch #2 {CancellationException -> 0x0234, Exception -> 0x0237, blocks: (B:5:0x0038, B:7:0x0043, B:14:0x0061, B:16:0x0070, B:18:0x0074, B:20:0x007c, B:27:0x0094, B:31:0x00c4, B:38:0x0102, B:40:0x010b, B:41:0x0119, B:42:0x011a, B:44:0x0129, B:46:0x012d, B:52:0x018a, B:54:0x0191, B:61:0x01e1, B:63:0x01e8, B:23:0x0084, B:25:0x008c, B:11:0x0059, B:37:0x00fd, B:51:0x0186, B:59:0x01da, B:68:0x022d), top: B:83:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:46:0x012d A[Catch: CancellationException -> 0x0234, Exception -> 0x0237, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0234, Exception -> 0x0237, blocks: (B:5:0x0038, B:7:0x0043, B:14:0x0061, B:16:0x0070, B:18:0x0074, B:20:0x007c, B:27:0x0094, B:31:0x00c4, B:38:0x0102, B:40:0x010b, B:41:0x0119, B:42:0x011a, B:44:0x0129, B:46:0x012d, B:52:0x018a, B:54:0x0191, B:61:0x01e1, B:63:0x01e8, B:23:0x0084, B:25:0x008c, B:11:0x0059, B:37:0x00fd, B:51:0x0186, B:59:0x01da, B:68:0x022d), top: B:83:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0173  */
        /* JADX WARN: Code duplicated, block: B:54:0x0191 A[Catch: CancellationException -> 0x0234, Exception -> 0x0237, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0234, Exception -> 0x0237, blocks: (B:5:0x0038, B:7:0x0043, B:14:0x0061, B:16:0x0070, B:18:0x0074, B:20:0x007c, B:27:0x0094, B:31:0x00c4, B:38:0x0102, B:40:0x010b, B:41:0x0119, B:42:0x011a, B:44:0x0129, B:46:0x012d, B:52:0x018a, B:54:0x0191, B:61:0x01e1, B:63:0x01e8, B:23:0x0084, B:25:0x008c, B:11:0x0059, B:37:0x00fd, B:51:0x0186, B:59:0x01da, B:68:0x022d), top: B:83:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:56:0x01c7  */
        /* JADX WARN: Code duplicated, block: B:61:0x01e1 A[Catch: CancellationException -> 0x0234, Exception -> 0x0237, TryCatch #2 {CancellationException -> 0x0234, Exception -> 0x0237, blocks: (B:5:0x0038, B:7:0x0043, B:14:0x0061, B:16:0x0070, B:18:0x0074, B:20:0x007c, B:27:0x0094, B:31:0x00c4, B:38:0x0102, B:40:0x010b, B:41:0x0119, B:42:0x011a, B:44:0x0129, B:46:0x012d, B:52:0x018a, B:54:0x0191, B:61:0x01e1, B:63:0x01e8, B:23:0x0084, B:25:0x008c, B:11:0x0059, B:37:0x00fd, B:51:0x0186, B:59:0x01da, B:68:0x022d), top: B:83:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x01e8 A[Catch: CancellationException -> 0x0234, Exception -> 0x0237, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0234, Exception -> 0x0237, blocks: (B:5:0x0038, B:7:0x0043, B:14:0x0061, B:16:0x0070, B:18:0x0074, B:20:0x007c, B:27:0x0094, B:31:0x00c4, B:38:0x0102, B:40:0x010b, B:41:0x0119, B:42:0x011a, B:44:0x0129, B:46:0x012d, B:52:0x018a, B:54:0x0191, B:61:0x01e1, B:63:0x01e8, B:23:0x0084, B:25:0x008c, B:11:0x0059, B:37:0x00fd, B:51:0x0186, B:59:0x01da, B:68:0x022d), top: B:83:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:65:0x021a  */
        /* JADX WARN: Type inference failed for: r0v2, types: [int, java.lang.Throwable] */
        public final Object invokeSuspend(Object $result) throws Throwable {
            String proxyUrl;
            String routeHost;
            Object objPrefetchM3u8;
            ChromecastEndpoint chromecastEndpoint;
            DlnaDevice dlnaDevice;
            String host;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r0 = this.label;
            try {
                switch (r0) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        Job job = DesktopCastManager.this.stopJob;
                        if (job != null) {
                            this.label = 1;
                            if (job.join((Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        if (this.$generation != DesktopCastManager.this.castGeneration) {
                            return Unit.INSTANCE;
                        }
                        chromecastEndpoint = this.$chromecastTarget;
                        if (chromecastEndpoint != null) {
                            host = chromecastEndpoint.getHost();
                            if (host == null) {
                                dlnaDevice = this.$target;
                                if (dlnaDevice != null) {
                                    host = dlnaDevice.getHost();
                                } else {
                                    host = null;
                                }
                            }
                        } else {
                            dlnaDevice = this.$target;
                            if (dlnaDevice != null) {
                                host = dlnaDevice.getHost();
                            } else {
                                host = null;
                            }
                        }
                        routeHost = host;
                        HlsProxyServer hlsProxyServer = DesktopCastManager.this.proxyServer;
                        String str = this.$streamUrl;
                        Map<String, String> map = this.$headers;
                        String str2 = (String) DesktopCastManager.this.localAddressFor.invoke(routeHost);
                        long j = this.$positionMs;
                        if (this.$chromecastTarget == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        hlsProxyServer.configureStream(str, map, str2, j, z);
                        DesktopCastManager.this.proxyServer.start();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(routeHost);
                        this.label = 2;
                        objPrefetchM3u8 = DesktopCastManager.this.proxyServer.prefetchM3u8((Continuation) this);
                        if (objPrefetchM3u8 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (!((Boolean) objPrefetchM3u8).booleanValue()) {
                            throw new IllegalStateException("Invalid/unavailable playlist".toString());
                        }
                        if (this.$generation != DesktopCastManager.this.castGeneration) {
                            return Unit.INSTANCE;
                        }
                        proxyUrl = DesktopCastManager.this.proxyServer.playlistUrl();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(routeHost);
                        this.L$1 = proxyUrl;
                        this.label = 3;
                        if (BuildersKt.withContext(DesktopCastManager.this.mainDispatcher, new AnonymousClass2(this.$generation, DesktopCastManager.this, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (this.$chromecastTarget != null) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(routeHost);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(proxyUrl);
                            this.label = 4;
                            if (DesktopCastManager.this.castToChromecast(this.$chromecastTarget, proxyUrl, this.$title, this.$positionMs, this.$generation, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else if (this.$target != null) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(routeHost);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(proxyUrl);
                            this.label = 5;
                            if (DesktopCastManager.this.castToDlna(this.$target, proxyUrl, this.$title, this.$generation, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        if (this.$generation != DesktopCastManager.this.castGeneration) {
                            return Unit.INSTANCE;
                        }
                        chromecastEndpoint = this.$chromecastTarget;
                        if (chromecastEndpoint != null) {
                            host = chromecastEndpoint.getHost();
                            if (host == null) {
                                dlnaDevice = this.$target;
                                if (dlnaDevice != null) {
                                    host = dlnaDevice.getHost();
                                } else {
                                    host = null;
                                }
                            }
                        } else {
                            dlnaDevice = this.$target;
                            if (dlnaDevice != null) {
                                host = dlnaDevice.getHost();
                            } else {
                                host = null;
                            }
                        }
                        routeHost = host;
                        HlsProxyServer hlsProxyServer2 = DesktopCastManager.this.proxyServer;
                        String str3 = this.$streamUrl;
                        Map<String, String> map2 = this.$headers;
                        String str4 = (String) DesktopCastManager.this.localAddressFor.invoke(routeHost);
                        long j2 = this.$positionMs;
                        if (this.$chromecastTarget == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        hlsProxyServer2.configureStream(str3, map2, str4, j2, z);
                        DesktopCastManager.this.proxyServer.start();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(routeHost);
                        this.label = 2;
                        objPrefetchM3u8 = DesktopCastManager.this.proxyServer.prefetchM3u8((Continuation) this);
                        if (objPrefetchM3u8 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (!((Boolean) objPrefetchM3u8).booleanValue()) {
                            throw new IllegalStateException("Invalid/unavailable playlist".toString());
                        }
                        if (this.$generation != DesktopCastManager.this.castGeneration) {
                            return Unit.INSTANCE;
                        }
                        proxyUrl = DesktopCastManager.this.proxyServer.playlistUrl();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(routeHost);
                        this.L$1 = proxyUrl;
                        this.label = 3;
                        if (BuildersKt.withContext(DesktopCastManager.this.mainDispatcher, new AnonymousClass2(this.$generation, DesktopCastManager.this, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (this.$chromecastTarget != null) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(routeHost);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(proxyUrl);
                            this.label = 4;
                            if (DesktopCastManager.this.castToChromecast(this.$chromecastTarget, proxyUrl, this.$title, this.$positionMs, this.$generation, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else if (this.$target != null) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(routeHost);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(proxyUrl);
                            this.label = 5;
                            if (DesktopCastManager.this.castToDlna(this.$target, proxyUrl, this.$title, this.$generation, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    case 2:
                        routeHost = (String) this.L$0;
                        ResultKt.throwOnFailure($result);
                        objPrefetchM3u8 = $result;
                        if (!((Boolean) objPrefetchM3u8).booleanValue()) {
                            throw new IllegalStateException("Invalid/unavailable playlist".toString());
                        }
                        if (this.$generation != DesktopCastManager.this.castGeneration) {
                            return Unit.INSTANCE;
                        }
                        proxyUrl = DesktopCastManager.this.proxyServer.playlistUrl();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(routeHost);
                        this.L$1 = proxyUrl;
                        this.label = 3;
                        if (BuildersKt.withContext(DesktopCastManager.this.mainDispatcher, new AnonymousClass2(this.$generation, DesktopCastManager.this, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (this.$chromecastTarget != null) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(routeHost);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(proxyUrl);
                            this.label = 4;
                            if (DesktopCastManager.this.castToChromecast(this.$chromecastTarget, proxyUrl, this.$title, this.$positionMs, this.$generation, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else if (this.$target != null) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(routeHost);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(proxyUrl);
                            this.label = 5;
                            if (DesktopCastManager.this.castToDlna(this.$target, proxyUrl, this.$title, this.$generation, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    case 3:
                        proxyUrl = (String) this.L$1;
                        routeHost = (String) this.L$0;
                        ResultKt.throwOnFailure($result);
                        if (this.$chromecastTarget != null) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(routeHost);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(proxyUrl);
                            this.label = 4;
                            if (DesktopCastManager.this.castToChromecast(this.$chromecastTarget, proxyUrl, this.$title, this.$positionMs, this.$generation, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else if (this.$target != null) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(routeHost);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(proxyUrl);
                            this.label = 5;
                            if (DesktopCastManager.this.castToDlna(this.$target, proxyUrl, this.$title, this.$generation, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    case 4:
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    case 5:
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    case 6:
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (CancellationException e) {
                throw r0;
            } catch (Exception error) {
                BaseLogger baseLogger = DesktopCastManager.this.log;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn);
                this.L$0 = SpillingKt.nullOutSpilledVariable(error);
                this.L$1 = null;
                this.label = 6;
                if (BuildersKt.withContext(DesktopCastManager.this.mainDispatcher, new C00024(this.$generation, DesktopCastManager.this, null), (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$castMedia$4$2, reason: invalid class name */
        /* JADX INFO: compiled from: DesktopCastManager.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$castMedia$4$2.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "DesktopCastManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$castMedia$4$2", v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ long $generation;
            private /* synthetic */ DesktopCastManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(long $generation, DesktopCastManager $receiver, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$generation = $generation;
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass2(this.$generation, this.this$0, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                if (this.$generation == this.this$0.castGeneration) {
                    DesktopCastManager.publishRemote$default$38c9a46d(this.this$0, CastPhase.LOADING, 0L, 0L, null, 14);
                }
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$castMedia$4$4, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DesktopCastManager.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$castMedia$4$4.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "DesktopCastManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$castMedia$4$4", v = 2)
        static final class C00024 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ long $generation;
            private /* synthetic */ DesktopCastManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00024(long $generation, DesktopCastManager $receiver, Continuation<? super C00024> continuation) {
                super(2, continuation);
                this.$generation = $generation;
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new C00024(this.$generation, this.this$0, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                if (this.$generation == this.this$0.castGeneration) {
                    this.this$0.failCast("No se pudo preparar el vídeo para el televisor. Inténtalo de nuevo.");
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x00dc A[Catch: all -> 0x0135, TRY_LEAVE, TryCatch #0 {all -> 0x0135, blocks: (B:15:0x00d2, B:17:0x00dc, B:20:0x00ea, B:22:0x00f8, B:25:0x0106, B:26:0x010e), top: B:45:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00ea A[Catch: all -> 0x0135, TRY_ENTER, TryCatch #0 {all -> 0x0135, blocks: (B:15:0x00d2, B:17:0x00dc, B:20:0x00ea, B:22:0x00f8, B:25:0x0106, B:26:0x010e), top: B:45:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00f8 A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:15:0x00d2, B:17:0x00dc, B:20:0x00ea, B:22:0x00f8, B:25:0x0106, B:26:0x010e), top: B:45:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0104  */
    /* JADX WARN: Code duplicated, block: B:26:0x010e A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:15:0x00d2, B:17:0x00dc, B:20:0x00ea, B:22:0x00f8, B:25:0x0106, B:26:0x010e), top: B:45:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x014e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0152  */
    /* JADX WARN: Code duplicated, block: B:38:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public final Object castToDlna(DlnaDevice device, String proxyUrl, String title, long generation, Continuation<? super Unit> continuation) {
        C00701 c00701;
        Mutex $this$withLock_u24default$iv;
        String strPlayMedia;
        String str;
        CoroutineContext coroutineContext;
        C00712 c00712;
        C00701 c00702;
        String lastError;
        if (continuation instanceof C00701) {
            C00701 c00703 = (C00701) continuation;
            c00701 = c00703;
            if ((c00703.label & Integer.MIN_VALUE) != 0) {
                c00701.label -= Integer.MIN_VALUE;
            } else {
                c00701 = new C00701(continuation);
            }
        } else {
            c00701 = new C00701(continuation);
        }
        Object $result = c00701.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00701.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Mutex mutex = this.dlnaCommands;
                $this$withLock_u24default$iv = mutex;
                C00701 c00704 = c00701;
                c00704.L$0 = device;
                c00701.L$1 = proxyUrl;
                c00701.L$2 = title;
                c00701.L$3 = $this$withLock_u24default$iv;
                c00701.J$0 = generation;
                c00701.label = 1;
                if (mutex.lock((Object) null, c00704) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                try {
                    if (generation != this.castGeneration) {
                        Unit unit = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return unit;
                    }
                    if (this.dlnaController.connect(device.getLocationUrl())) {
                        long j = generation;
                        strPlayMedia = this.dlnaController.playMedia(proxyUrl, title, "application/vnd.apple.mpegurl", this.proxyServer.getDurationMs(), () -> {
                            return castToDlna$lambda$0$0(r5, r6);
                        });
                    } else {
                        lastError = this.dlnaController.getLastError();
                        if (lastError == null) {
                            lastError = "la descripción del televisor no incluye AVTransport";
                        }
                        strPlayMedia = "Conexión AVTransport falló: " + lastError;
                    }
                    str = strPlayMedia;
                    $this$withLock_u24default$iv.unlock((Object) null);
                    if (generation != this.castGeneration) {
                        return Unit.INSTANCE;
                    }
                    coroutineContext = this.mainDispatcher;
                    c00712 = new C00712(generation, this, str, null);
                    c00702 = c00701;
                    c00702.L$0 = SpillingKt.nullOutSpilledVariable(device);
                    c00701.L$1 = SpillingKt.nullOutSpilledVariable(proxyUrl);
                    c00701.L$2 = SpillingKt.nullOutSpilledVariable(title);
                    c00701.L$3 = SpillingKt.nullOutSpilledVariable(str);
                    c00701.J$0 = generation;
                    c00701.label = 2;
                    if (BuildersKt.withContext(coroutineContext, c00712, c00702) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    $this$withLock_u24default$iv.unlock((Object) null);
                    throw th;
                }
            case 1:
                generation = c00701.J$0;
                $this$withLock_u24default$iv = (Mutex) c00701.L$3;
                title = (String) c00701.L$2;
                proxyUrl = (String) c00701.L$1;
                device = (DlnaDevice) c00701.L$0;
                ResultKt.throwOnFailure($result);
                if (generation != this.castGeneration) {
                    Unit unit2 = Unit.INSTANCE;
                    $this$withLock_u24default$iv.unlock((Object) null);
                    return unit2;
                }
                if (this.dlnaController.connect(device.getLocationUrl())) {
                    lastError = this.dlnaController.getLastError();
                    if (lastError == null) {
                        lastError = "la descripción del televisor no incluye AVTransport";
                    }
                    strPlayMedia = "Conexión AVTransport falló: " + lastError;
                } else {
                    long j2 = generation;
                    strPlayMedia = this.dlnaController.playMedia(proxyUrl, title, "application/vnd.apple.mpegurl", this.proxyServer.getDurationMs(), () -> {
                        return castToDlna$lambda$0$0(r5, r6);
                    });
                }
                str = strPlayMedia;
                $this$withLock_u24default$iv.unlock((Object) null);
                if (generation != this.castGeneration) {
                    return Unit.INSTANCE;
                }
                coroutineContext = this.mainDispatcher;
                c00712 = new C00712(generation, this, str, null);
                c00702 = c00701;
                c00702.L$0 = SpillingKt.nullOutSpilledVariable(device);
                c00701.L$1 = SpillingKt.nullOutSpilledVariable(proxyUrl);
                c00701.L$2 = SpillingKt.nullOutSpilledVariable(title);
                c00701.L$3 = SpillingKt.nullOutSpilledVariable(str);
                c00701.J$0 = generation;
                c00701.label = 2;
                if (BuildersKt.withContext(coroutineContext, c00712, c00702) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                long j3 = c00701.J$0;
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private static final boolean castToDlna$lambda$0$0(long $generation, DesktopCastManager this$0) {
        return $generation == this$0.castGeneration;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$castToDlna$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$castToDlna$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopCastManager.kt", l = {382}, nl = {385}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$castToDlna$2", v = 2)
    @SourceDebugExtension({"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$castToDlna$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,766:1\n230#2,5:767\n*S KotlinDebug\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$castToDlna$2\n*L\n386#1:767,5\n*E\n"})
    static final class C00712 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ long $generation;
        private /* synthetic */ DesktopCastManager this$0;
        private /* synthetic */ String $error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00712(long $generation, DesktopCastManager $receiver, String $error, Continuation<? super C00712> continuation) {
            super(2, continuation);
            this.$generation = $generation;
            this.this$0 = $receiver;
            this.$error = $error;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C00712(this.$generation, this.this$0, this.$error, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objWithContext;
            Object prevValue$iv;
            Object nextValue$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (this.$generation != this.this$0.castGeneration) {
                        return Unit.INSTANCE;
                    }
                    if (this.$error != null) {
                        this.this$0.failCast(DlnaLoadErrorMessageKt.dlnaLoadErrorMessage(this.$error));
                        return Unit.INSTANCE;
                    }
                    DesktopCastManager.publishRemote$default$38c9a46d(this.this$0, CastPhase.LOADING, 0L, this.this$0.proxyServer.getDurationMs(), null, 10);
                    this.label = 1;
                    objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.this$0, null), (Continuation) this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objWithContext = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Pair pair = (Pair) objWithContext;
            Float volume = (Float) pair.component1();
            Boolean muted = (Boolean) pair.component2();
            if (this.$generation != this.this$0.castGeneration) {
                return Unit.INSTANCE;
            }
            MutableStateFlow $this$update$iv = this.this$0._playback;
            do {
                prevValue$iv = $this$update$iv.getValue();
                nextValue$iv = CastPlaybackState.copy$default$6550aa16((CastPlaybackState) prevValue$iv, null, null, false, null, 0L, 0L, null, volume, null, muted, 383);
            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
            DesktopCastManager.access$startPositionPolling(this.this$0, this.$generation);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$castToDlna$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: DesktopCastManager.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$castToDlna$2$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "DesktopCastManager.kt", l = {771}, nl = {772}, i = {0}, s = {"L$0"}, n = {"$this$withLock_u24default$iv"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$castToDlna$2$1", v = 2)
        @SourceDebugExtension({"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$castToDlna$2$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,766:1\n117#2,10:767\n*S KotlinDebug\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$castToDlna$2$1\n*L\n383#1:767,10\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Float, ? extends Boolean>>, Object> {
            private Mutex L$0$5f790d9c;
            private DesktopCastManager L$1$5f790d9c;
            private int label;
            private /* synthetic */ DesktopCastManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(DesktopCastManager $receiver, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Pair<Float, Boolean>> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                DesktopCastManager desktopCastManager;
                Mutex $this$withLock_u24default$iv;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        $this$withLock_u24default$iv = this.this$0.dlnaCommands;
                        desktopCastManager = this.this$0;
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = desktopCastManager;
                        this.label = 1;
                        if ($this$withLock_u24default$iv.lock((Object) null, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        desktopCastManager = this.L$1$5f790d9c;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    Mutex mutex = $this$withLock_u24default$iv;
                    return TuplesKt.to(desktopCastManager.dlnaController.getVolume(), desktopCastManager.dlnaController.getMute());
                } finally {
                    $this$withLock_u24default$iv.unlock((Object) null);
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x0203 A[Catch: CancellationException -> 0x02a9, Exception -> 0x02b3, TryCatch #2 {CancellationException -> 0x02a9, Exception -> 0x02b3, blocks: (B:34:0x00e1, B:40:0x0170, B:46:0x01f9, B:48:0x0203, B:50:0x020c, B:39:0x016b, B:45:0x01f4, B:55:0x02a1), top: B:80:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x020c A[Catch: CancellationException -> 0x02a9, Exception -> 0x02b3, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x02a9, Exception -> 0x02b3, blocks: (B:34:0x00e1, B:40:0x0170, B:46:0x01f9, B:48:0x0203, B:50:0x020c, B:39:0x016b, B:45:0x01f4, B:55:0x02a1), top: B:80:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0261  */
    /* JADX WARN: Code duplicated, block: B:73:0x0416  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x02ab: MOVE (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r22 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('client' com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient)])
 (LINE:401), block:B:58:0x02ab */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x02b5: MOVE (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r22 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('client' com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient)])
 (LINE:404), block:B:61:0x02b5 */
    public final Object castToChromecast(ChromecastEndpoint endpoint, String proxyUrl, String title, long positionMs, long generation, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        ChromecastClient client;
        ChromecastClient client2;
        ChromecastClient client3;
        ChromecastClient existing;
        CoroutineContext coroutineContext;
        C00694 c00694;
        AnonymousClass1 anonymousClass2;
        long durationMs;
        AnonymousClass1 anonymousClass3;
        AnonymousClass1 anonymousClass4;
        ChromecastClient chromecastClient;
        if (continuation instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass5 = (AnonymousClass1) continuation;
            anonymousClass1 = anonymousClass5;
            if ((anonymousClass5.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ChromecastClient chromecastClient2 = this.chromecast;
                    if (chromecastClient2 != null) {
                        chromecastClient = !((Boolean) chromecastClient2.getLost().getValue()).booleanValue() && Intrinsics.areEqual(this.activeChromecastEndpoint, endpoint) ? chromecastClient2 : null;
                    } else {
                        chromecastClient = null;
                    }
                    existing = chromecastClient;
                    if (chromecastClient == null) {
                        ChromecastClient chromecastClient3 = this.chromecast;
                        if (chromecastClient3 != null) {
                            chromecastClient3.close();
                        }
                    }
                    ChromecastClient chromecastClient4 = existing;
                    if (chromecastClient4 == null) {
                        chromecastClient4 = (ChromecastClient) this.chromecastFactory.invoke(this.ioScope);
                    }
                    client3 = chromecastClient4;
                    if (existing == null) {
                        String host = endpoint.getHost();
                        int port = endpoint.getPort();
                        AnonymousClass1 anonymousClass6 = anonymousClass1;
                        anonymousClass6.L$0 = endpoint;
                        anonymousClass1.L$1 = proxyUrl;
                        anonymousClass1.L$2 = title;
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(existing);
                        anonymousClass1.L$4 = client3;
                        anonymousClass1.J$0 = positionMs;
                        anonymousClass1.J$1 = generation;
                        anonymousClass1.label = 1;
                        if (client3.connect(host, port, anonymousClass6) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    anonymousClass4 = anonymousClass1;
                    anonymousClass4.L$0 = endpoint;
                    anonymousClass1.L$1 = proxyUrl;
                    anonymousClass1.L$2 = title;
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(existing);
                    anonymousClass1.L$4 = client3;
                    anonymousClass1.J$0 = positionMs;
                    anonymousClass1.J$1 = generation;
                    anonymousClass1.label = 2;
                    if (client3.launch("CC1AD845", anonymousClass4) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (generation != this.castGeneration) {
                        client3.close();
                        return Unit.INSTANCE;
                    }
                    durationMs = this.proxyServer.getDurationMs();
                    anonymousClass3 = anonymousClass1;
                    anonymousClass3.L$0 = endpoint;
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(proxyUrl);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(title);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(existing);
                    anonymousClass1.L$4 = client3;
                    anonymousClass1.J$0 = positionMs;
                    anonymousClass1.J$1 = generation;
                    anonymousClass1.label = 3;
                    if (client3.load(proxyUrl, title, "application/x-mpegURL", positionMs, durationMs, anonymousClass3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineContext = this.mainDispatcher;
                    c00694 = new C00694(generation, this, client3, endpoint, null);
                    anonymousClass2 = anonymousClass1;
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(endpoint);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(proxyUrl);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(title);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(existing);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(client3);
                    anonymousClass1.J$0 = positionMs;
                    anonymousClass1.J$1 = generation;
                    anonymousClass1.label = 5;
                    if (BuildersKt.withContext(coroutineContext, c00694, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    generation = anonymousClass1.J$1;
                    positionMs = anonymousClass1.J$0;
                    client3 = (ChromecastClient) anonymousClass1.L$4;
                    existing = (ChromecastClient) anonymousClass1.L$3;
                    title = (String) anonymousClass1.L$2;
                    proxyUrl = (String) anonymousClass1.L$1;
                    endpoint = (ChromecastEndpoint) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    anonymousClass4 = anonymousClass1;
                    anonymousClass4.L$0 = endpoint;
                    anonymousClass1.L$1 = proxyUrl;
                    anonymousClass1.L$2 = title;
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(existing);
                    anonymousClass1.L$4 = client3;
                    anonymousClass1.J$0 = positionMs;
                    anonymousClass1.J$1 = generation;
                    anonymousClass1.label = 2;
                    if (client3.launch("CC1AD845", anonymousClass4) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (generation != this.castGeneration) {
                        client3.close();
                        return Unit.INSTANCE;
                    }
                    durationMs = this.proxyServer.getDurationMs();
                    anonymousClass3 = anonymousClass1;
                    anonymousClass3.L$0 = endpoint;
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(proxyUrl);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(title);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(existing);
                    anonymousClass1.L$4 = client3;
                    anonymousClass1.J$0 = positionMs;
                    anonymousClass1.J$1 = generation;
                    anonymousClass1.label = 3;
                    if (client3.load(proxyUrl, title, "application/x-mpegURL", positionMs, durationMs, anonymousClass3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineContext = this.mainDispatcher;
                    c00694 = new C00694(generation, this, client3, endpoint, null);
                    anonymousClass2 = anonymousClass1;
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(endpoint);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(proxyUrl);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(title);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(existing);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(client3);
                    anonymousClass1.J$0 = positionMs;
                    anonymousClass1.J$1 = generation;
                    anonymousClass1.label = 5;
                    if (BuildersKt.withContext(coroutineContext, c00694, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    generation = anonymousClass1.J$1;
                    positionMs = anonymousClass1.J$0;
                    client3 = (ChromecastClient) anonymousClass1.L$4;
                    existing = (ChromecastClient) anonymousClass1.L$3;
                    title = (String) anonymousClass1.L$2;
                    proxyUrl = (String) anonymousClass1.L$1;
                    endpoint = (ChromecastEndpoint) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    if (generation != this.castGeneration) {
                        client3.close();
                        return Unit.INSTANCE;
                    }
                    durationMs = this.proxyServer.getDurationMs();
                    anonymousClass3 = anonymousClass1;
                    anonymousClass3.L$0 = endpoint;
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(proxyUrl);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(title);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(existing);
                    anonymousClass1.L$4 = client3;
                    anonymousClass1.J$0 = positionMs;
                    anonymousClass1.J$1 = generation;
                    anonymousClass1.label = 3;
                    if (client3.load(proxyUrl, title, "application/x-mpegURL", positionMs, durationMs, anonymousClass3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineContext = this.mainDispatcher;
                    c00694 = new C00694(generation, this, client3, endpoint, null);
                    anonymousClass2 = anonymousClass1;
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(endpoint);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(proxyUrl);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(title);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(existing);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(client3);
                    anonymousClass1.J$0 = positionMs;
                    anonymousClass1.J$1 = generation;
                    anonymousClass1.label = 5;
                    if (BuildersKt.withContext(coroutineContext, c00694, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 3:
                    generation = anonymousClass1.J$1;
                    positionMs = anonymousClass1.J$0;
                    client3 = (ChromecastClient) anonymousClass1.L$4;
                    existing = (ChromecastClient) anonymousClass1.L$3;
                    title = (String) anonymousClass1.L$2;
                    proxyUrl = (String) anonymousClass1.L$1;
                    endpoint = (ChromecastEndpoint) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    coroutineContext = this.mainDispatcher;
                    c00694 = new C00694(generation, this, client3, endpoint, null);
                    anonymousClass2 = anonymousClass1;
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(endpoint);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(proxyUrl);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(title);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(existing);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(client3);
                    anonymousClass1.J$0 = positionMs;
                    anonymousClass1.J$1 = generation;
                    anonymousClass1.label = 5;
                    if (BuildersKt.withContext(coroutineContext, c00694, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 4:
                    long j = anonymousClass1.J$1;
                    long j2 = anonymousClass1.J$0;
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                case 5:
                    long j3 = anonymousClass1.J$1;
                    long j4 = anonymousClass1.J$0;
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException cancelled) {
            client2.close();
            throw cancelled;
        } catch (Exception error) {
            client.close();
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                String str = "No se pudo reproducir en " + endpoint.getName();
            }
            CoroutineContext coroutineContext2 = this.mainDispatcher;
            C00683 c00683 = new C00683(generation, this, error, null);
            AnonymousClass1 anonymousClass7 = anonymousClass1;
            anonymousClass7.L$0 = SpillingKt.nullOutSpilledVariable(endpoint);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(proxyUrl);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(title);
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(continuation);
            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(client);
            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(error);
            anonymousClass1.J$0 = positionMs;
            anonymousClass1.J$1 = generation;
            anonymousClass1.label = 4;
            if (BuildersKt.withContext(coroutineContext2, c00683, anonymousClass7) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$castToChromecast$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$castToChromecast$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopCastManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$castToChromecast$3", v = 2)
    static final class C00683 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ long $generation;
        private /* synthetic */ DesktopCastManager this$0;
        private /* synthetic */ Exception $error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00683(long $generation, DesktopCastManager $receiver, Exception $error, Continuation<? super C00683> continuation) {
            super(2, continuation);
            this.$generation = $generation;
            this.this$0 = $receiver;
            this.$error = $error;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C00683(this.$generation, this.this$0, this.$error, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            if (this.$generation == this.this$0.castGeneration) {
                this.this$0.failCast(DesktopCastManager.access$chromecastErrorMessage(this.this$0, this.$error));
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$castToChromecast$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$castToChromecast$4.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopCastManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$castToChromecast$4", v = 2)
    @SourceDebugExtension({"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$castToChromecast$4\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,766:1\n230#2,5:767\n*S KotlinDebug\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$castToChromecast$4\n*L\n417#1:767,5\n*E\n"})
    static final class C00694 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ long $generation;
        private /* synthetic */ DesktopCastManager this$0;
        private /* synthetic */ ChromecastClient $client;
        private /* synthetic */ ChromecastEndpoint $endpoint;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00694(long $generation, DesktopCastManager $receiver, ChromecastClient $client, ChromecastEndpoint $endpoint, Continuation<? super C00694> continuation) {
            super(2, continuation);
            this.$generation = $generation;
            this.this$0 = $receiver;
            this.$client = $client;
            this.$endpoint = $endpoint;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C00694(this.$generation, this.this$0, this.$client, this.$endpoint, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object prevValue$iv;
            Object nextValue$iv;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            if (this.$generation != this.this$0.castGeneration) {
                this.$client.close();
                return Unit.INSTANCE;
            }
            this.this$0.chromecast = this.$client;
            this.this$0.activeChromecastEndpoint = this.$endpoint;
            ChromecastClient.Receiver receiver = (ChromecastClient.Receiver) this.$client.getReceiver().getValue();
            DesktopCastManager.publishRemote$default$38c9a46d(this.this$0, CastPhase.LOADING, 0L, this.this$0.proxyServer.getDurationMs(), null, 10);
            MutableStateFlow $this$update$iv = this.this$0._playback;
            do {
                prevValue$iv = $this$update$iv.getValue();
                nextValue$iv = CastPlaybackState.copy$default$6550aa16((CastPlaybackState) prevValue$iv, null, null, false, null, 0L, 0L, null, receiver != null ? receiver.getVolume() : null, null, receiver != null ? receiver.getMuted() : null, 383);
            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
            DesktopCastManager.access$startChromecastPolling(this.this$0, this.$generation, this.$client);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private static String chromecastErrorMessage(Exception error) {
        switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), ChromecastException.class, SocketTimeoutException.class, ConnectException.class).dynamicInvoker().invoke(error, 0) /* invoke-custom */) {
            case 0:
                String message = error.getMessage();
                return message == null ? "El dispositivo no pudo reproducir el vídeo." : message;
            case 1:
            case 2:
                return "No se pudo conectar con el dispositivo. Comprueba que está encendido y en la misma red.";
            default:
                return "No se pudo reproducir en el dispositivo. Inténtalo de nuevo.";
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startChromecastPolling$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startChromecastPolling$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopCastManager.kt", l = {437, 441}, nl = {438, 485}, i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0"}, n = {"$this$launch", "hadPlayback", "lastPlayingPosition", "previouslyPlaying", "$this$launch", "hadPlayback", "lastPlayingPosition", "previouslyPlaying", "media", "receiver", "sampledAt"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startChromecastPolling$1", v = 2)
    static final class C00781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Ref.BooleanRef L$1$5f790d9c;
        private Ref.LongRef L$2$5f790d9c;
        private Ref.BooleanRef L$3$5f790d9c;
        private Object L$4;
        private Object L$5;
        private long J$0;
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ long $generation;
        private /* synthetic */ DesktopCastManager this$0;
        private /* synthetic */ ChromecastClient $client;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00781(long $generation, DesktopCastManager $receiver, ChromecastClient $client, Continuation<? super C00781> continuation) {
            super(2, continuation);
            this.$generation = $generation;
            this.this$0 = $receiver;
            this.$client = $client;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c00781 = new C00781(this.$generation, this.this$0, this.$client, continuation);
            c00781.L$0 = value;
            return c00781;
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0170  */
        /* JADX WARN: Code duplicated, block: B:7:0x0051  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x016d -> B:5:0x004a). Please report as a decompilation issue!!! */
        public final Object invokeSuspend(Object $result) {
            Ref.BooleanRef previouslyPlaying;
            Ref.LongRef lastPlayingPosition;
            Ref.BooleanRef hadPlayback;
            ChromecastClient.Media media;
            ChromecastClient.Receiver receiver;
            long sampledAt;
            CoroutineScope $this$launch = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    hadPlayback = new Ref.BooleanRef();
                    lastPlayingPosition = new Ref.LongRef();
                    previouslyPlaying = new Ref.BooleanRef();
                    if (CoroutineScopeKt.isActive($this$launch) || this.$generation != this.this$0.castGeneration) {
                        return Unit.INSTANCE;
                    }
                    this.$client.requestStatus();
                    long seekPollIntervalMs = this.this$0.dlnaSeek.getTargetMs() != null ? this.this$0.timing.getSeekPollIntervalMs() : this.this$0.timing.getPollIntervalMs();
                    this.L$0 = $this$launch;
                    this.L$1$5f790d9c = hadPlayback;
                    this.L$2$5f790d9c = lastPlayingPosition;
                    this.L$3$5f790d9c = previouslyPlaying;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.label = 1;
                    if (DelayKt.delay(seekPollIntervalMs, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    media = (ChromecastClient.Media) this.$client.getMedia().getValue();
                    receiver = (ChromecastClient.Receiver) this.$client.getReceiver().getValue();
                    sampledAt = DesktopCastManager.access$nowMs(this.this$0);
                    this.L$0 = $this$launch;
                    this.L$1$5f790d9c = hadPlayback;
                    this.L$2$5f790d9c = lastPlayingPosition;
                    this.L$3$5f790d9c = previouslyPlaying;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(media);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(receiver);
                    this.J$0 = sampledAt;
                    this.label = 2;
                    if (BuildersKt.withContext(this.this$0.mainDispatcher, new C00031(this.$generation, this.this$0, this.$client, sampledAt, media, hadPlayback, previouslyPlaying, lastPlayingPosition, receiver, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (CoroutineScopeKt.isActive($this$launch)) {
                    }
                    return Unit.INSTANCE;
                case 1:
                    previouslyPlaying = this.L$3$5f790d9c;
                    lastPlayingPosition = this.L$2$5f790d9c;
                    hadPlayback = this.L$1$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    media = (ChromecastClient.Media) this.$client.getMedia().getValue();
                    receiver = (ChromecastClient.Receiver) this.$client.getReceiver().getValue();
                    sampledAt = DesktopCastManager.access$nowMs(this.this$0);
                    this.L$0 = $this$launch;
                    this.L$1$5f790d9c = hadPlayback;
                    this.L$2$5f790d9c = lastPlayingPosition;
                    this.L$3$5f790d9c = previouslyPlaying;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(media);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(receiver);
                    this.J$0 = sampledAt;
                    this.label = 2;
                    if (BuildersKt.withContext(this.this$0.mainDispatcher, new C00031(this.$generation, this.this$0, this.$client, sampledAt, media, hadPlayback, previouslyPlaying, lastPlayingPosition, receiver, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (CoroutineScopeKt.isActive($this$launch)) {
                        break;
                    }
                    return Unit.INSTANCE;
                case 2:
                    long j = this.J$0;
                    previouslyPlaying = this.L$3$5f790d9c;
                    lastPlayingPosition = this.L$2$5f790d9c;
                    hadPlayback = this.L$1$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    if (CoroutineScopeKt.isActive($this$launch)) {
                        break;
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startChromecastPolling$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DesktopCastManager.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startChromecastPolling$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "DesktopCastManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startChromecastPolling$1$1", v = 2)
        @SourceDebugExtension({"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startChromecastPolling$1$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Logger.kt\nco/touchlab/kermit/Logger\n+ 5 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,766:1\n230#2,5:767\n1#3:772\n71#4,2:773\n73#4:784\n31#5,9:775\n*S KotlinDebug\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startChromecastPolling$1$1\n*L\n448#1:767,5\n456#1:773,2\n456#1:784\n456#1:775,9\n*E\n"})
        static final class C00031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ long $generation;
            private /* synthetic */ DesktopCastManager this$0;
            private /* synthetic */ ChromecastClient $client;
            private /* synthetic */ long $sampledAt;
            private /* synthetic */ ChromecastClient.Media $media;
            private /* synthetic */ Ref.BooleanRef $hadPlayback;
            private /* synthetic */ Ref.BooleanRef $previouslyPlaying;
            private /* synthetic */ Ref.LongRef $lastPlayingPosition;
            private /* synthetic */ ChromecastClient.Receiver $receiver;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00031(long $generation, DesktopCastManager $receiver, ChromecastClient $client, long $sampledAt, ChromecastClient.Media $media, Ref.BooleanRef $hadPlayback, Ref.BooleanRef $previouslyPlaying, Ref.LongRef $lastPlayingPosition, ChromecastClient.Receiver $receiver2, Continuation<? super C00031> continuation) {
                super(2, continuation);
                this.$generation = $generation;
                this.this$0 = $receiver;
                this.$client = $client;
                this.$sampledAt = $sampledAt;
                this.$media = $media;
                this.$hadPlayback = $hadPlayback;
                this.$previouslyPlaying = $previouslyPlaying;
                this.$lastPlayingPosition = $lastPlayingPosition;
                this.$receiver = $receiver2;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new C00031(this.$generation, this.this$0, this.$client, this.$sampledAt, this.$media, this.$hadPlayback, this.$previouslyPlaying, this.$lastPlayingPosition, this.$receiver, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:18:0x008c  */
            /* JADX WARN: Code duplicated, block: B:24:0x009f  */
            /* JADX WARN: Code duplicated, block: B:47:0x0121  */
            /* JADX WARN: Code duplicated, block: B:72:0x0211  */
            /* JADX WARN: Code duplicated, block: B:74:0x0224  */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public final Object invokeSuspend(Object $result) {
                long durationMs;
                CastPhase castPhase;
                Job job;
                Object prevValue$iv;
                Float volume;
                Boolean muted;
                Object nextValue$iv;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                if (this.$generation != this.this$0.castGeneration) {
                    return Unit.INSTANCE;
                }
                if (((Boolean) this.$client.getLost().getValue()).booleanValue()) {
                    this.this$0.failCast("Se perdió la conexión con el dispositivo.");
                    return Unit.INSTANCE;
                }
                if (this.$sampledAt - this.this$0.lastVolumeWriteAt >= this.this$0.timing.getVolumeWriteSettleMs()) {
                    MutableStateFlow $this$update$iv = this.this$0._playback;
                    ChromecastClient.Receiver receiver = this.$receiver;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        CastPlaybackState it = (CastPlaybackState) prevValue$iv;
                        if (receiver != null) {
                            volume = receiver.getVolume();
                            if (volume == null) {
                                volume = it.getVolume();
                            }
                        } else {
                            volume = it.getVolume();
                        }
                        if (receiver != null) {
                            muted = receiver.getMuted();
                            if (muted == null) {
                                muted = it.getMuted();
                            }
                        } else {
                            muted = it.getMuted();
                        }
                        nextValue$iv = CastPlaybackState.copy$default$6550aa16(it, null, null, false, null, 0L, 0L, null, volume, null, muted, 383);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                }
                ChromecastClient.Media media = this.$media;
                String state = media != null ? media.getPlayerState() : null;
                ChromecastClient.Media media2 = this.$media;
                long position = media2 != null ? media2.getPositionMs() : ((CastPlaybackState) this.this$0._playback.getValue()).getPositionMs();
                ChromecastClient.Media media3 = this.$media;
                if (media3 != null) {
                    Long lBoxLong = Boxing.boxLong(media3.getDurationMs());
                    Long l = (lBoxLong.longValue() > 0L ? 1 : (lBoxLong.longValue() == 0L ? 0 : -1)) > 0 ? lBoxLong : null;
                    if (l != null) {
                        durationMs = l.longValue();
                    } else {
                        durationMs = ((CastPlaybackState) this.this$0._playback.getValue()).getDurationMs();
                    }
                } else {
                    durationMs = ((CastPlaybackState) this.this$0._playback.getValue()).getDurationMs();
                }
                long duration = durationMs;
                if (Intrinsics.areEqual(state, "PLAYING") || Intrinsics.areEqual(state, "PAUSED")) {
                    Long seekTarget = this.this$0.dlnaSeek.getTargetMs();
                    DlnaSeekTracker.Result result = this.this$0.dlnaSeek.observe(position, Intrinsics.areEqual(state, "PLAYING"), this.$sampledAt, DesktopCastManager.access$nowMs(this.this$0));
                    if (seekTarget != null) {
                        BaseLogger baseLogger = this.this$0.log;
                        baseLogger.getTag();
                        BaseLogger this_$iv$iv = baseLogger;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                            String str = "Cast seek: target=" + seekTarget + "ms tv=" + position + "ms state=" + seekTarget + " result=" + state;
                        }
                    }
                    if (result == DlnaSeekTracker.Result.UNCONFIRMED) {
                        this.this$0._error.setValue("No se pudo confirmar el salto en el dispositivo. Inténtalo de nuevo.");
                    }
                }
                if (state != null) {
                    switch (state.hashCode()) {
                        case -1941992146:
                            if (state.equals("PAUSED")) {
                                this.$hadPlayback.element = true;
                                job = this.this$0.loadTimeoutJob;
                                if (job != null) {
                                    Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
                                }
                            }
                            break;
                        case -1446859902:
                            if (state.equals("BUFFERING")) {
                                this.$hadPlayback.element = true;
                                job = this.this$0.loadTimeoutJob;
                                if (job != null) {
                                    Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
                                }
                            }
                            break;
                        case 224418830:
                            if (state.equals("PLAYING")) {
                                this.$hadPlayback.element = true;
                                job = this.this$0.loadTimeoutJob;
                                if (job != null) {
                                    Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
                                }
                            }
                            break;
                    }
                }
                if (Intrinsics.areEqual(state, "IDLE")) {
                    ChromecastClient.Media media4 = this.$media;
                    if (Intrinsics.areEqual(media4 != null ? media4.getIdleReason() : null, "ERROR")) {
                        this.this$0.failCast("El dispositivo no pudo reproducir el vídeo.");
                        return Unit.INSTANCE;
                    }
                }
                if (Intrinsics.areEqual(state, "PLAYING")) {
                    castPhase = CastPhase.PLAYING;
                } else if (Intrinsics.areEqual(state, "PAUSED")) {
                    castPhase = CastPhase.PAUSED;
                } else if (Intrinsics.areEqual(state, "BUFFERING")) {
                    castPhase = CastPhase.BUFFERING;
                } else if (Intrinsics.areEqual(state, "IDLE") && this.$hadPlayback.element) {
                    ChromecastClient.Media media5 = this.$media;
                    castPhase = (Intrinsics.areEqual(media5 != null ? media5.getIdleReason() : null, "FINISHED") || (this.$previouslyPlaying.element && !this.this$0.userPaused && duration > 0 && Math.max(position, this.$lastPlayingPosition.element) >= duration - 3000)) ? CastPhase.FINISHED : CastPhase.STOPPED;
                } else {
                    castPhase = CastPhase.LOADING;
                }
                CastPhase phase = castPhase;
                DesktopCastManager.publishRemote$default$38c9a46d(this.this$0, phase, phase == CastPhase.FINISHED ? Math.max(position, this.$lastPlayingPosition.element) : position, duration, null, 8);
                if (Intrinsics.areEqual(state, "PLAYING")) {
                    this.$lastPlayingPosition.element = position;
                }
                if (state != null) {
                    this.$previouslyPlaying.element = Intrinsics.areEqual(state, "PLAYING");
                }
                if (phase == CastPhase.FINISHED || phase == CastPhase.STOPPED) {
                    this.this$0.stopPositionPolling();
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

    private final void startChromecastPolling(long generation, ChromecastClient client) {
        stopPositionPolling();
        this.pollingJob = BuildersKt.launch$default(this.ioScope, (CoroutineContext) null, (CoroutineStart) null, new C00781(generation, this, client, null), 3, (Object) null);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final void play() {
        this.userPaused = false;
        ChromecastClient chromecastClient = this.chromecast;
        if (chromecastClient == null) {
            dlnaCommand(DesktopCastManager::play$lambda$1);
        } else {
            if (chromecastClient.play()) {
                return;
            }
            this._error.setValue("El dispositivo no permite completar esa orden.");
        }
    }

    private static final boolean play$lambda$1(DlnaController $this$dlnaCommand) {
        Intrinsics.checkNotNullParameter($this$dlnaCommand, "$this$dlnaCommand");
        return $this$dlnaCommand.play();
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final void pause() {
        this.userPaused = true;
        ChromecastClient chromecastClient = this.chromecast;
        if (chromecastClient == null) {
            dlnaCommand(DesktopCastManager::pause$lambda$1);
        } else {
            if (chromecastClient.pause()) {
                return;
            }
            this._error.setValue("El dispositivo no permite completar esa orden.");
        }
    }

    private static final boolean pause$lambda$1(DlnaController $this$dlnaCommand) {
        Intrinsics.checkNotNullParameter($this$dlnaCommand, "$this$dlnaCommand");
        return $this$dlnaCommand.pause();
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final void stop() {
        DlnaVolumeSender dlnaVolumeSender = this.volumeSender;
        if (dlnaVolumeSender != null) {
            dlnaVolumeSender.close();
        }
        this.volumeSender = null;
        this._error.setValue((Object) null);
        this.dlnaSeek.reset();
        this.pendingResume = null;
        this.castGeneration++;
        Job job = this.castJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        BuildersKt.launch$default(this.ioScope, (CoroutineContext) null, (CoroutineStart) null, new C00831(this.dlnaController.pendingCancellation(), null), 3, (Object) null);
        Job job2 = this.loadTimeoutJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        stopPositionPolling();
        this._isCasting.setValue(Boolean.FALSE);
        this._castPosition.setValue(0L);
        this._castDuration.setValue(0L);
        this._castIsPlaying.setValue(Boolean.FALSE);
        publishRemote$default$38c9a46d(this, CastPhase.STOPPED, 0L, 0L, null, 14);
        long generation = this.castGeneration;
        ChromecastClient session = this.chromecast;
        this.chromecast = null;
        this.activeChromecastEndpoint = null;
        this.stopJob = BuildersKt.launch$default(this.ioScope, (CoroutineContext) null, (CoroutineStart) null, new C00842(session, this, generation, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$stop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$stop$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopCastManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$stop$1", v = 2)
    static final class C00831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Function0<Unit> $cancelPending;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00831(Function0<Unit> function0, Continuation<? super C00831> continuation) {
            super(2, continuation);
            this.$cancelPending = function0;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C00831(this.$cancelPending, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            this.$cancelPending.invoke();
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$stop$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$stop$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopCastManager.kt", l = {523, 771, 530, 530, 530}, nl = {524, 772, 531, 531, 532}, i = {1}, s = {"L$0"}, n = {"$this$withLock_u24default$iv"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$stop$2", v = 2)
    @SourceDebugExtension({"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$stop$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,766:1\n117#2,10:767\n133#3,2:777\n135#3:788\n31#4,9:779\n*S KotlinDebug\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$stop$2\n*L\n524#1:767,10\n528#1:777,2\n528#1:788\n528#1:779,9\n*E\n"})
    static final class C00842 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private DesktopCastManager L$1$5f790d9c;
        private long J$0;
        private int label;
        private /* synthetic */ ChromecastClient $session;
        private /* synthetic */ DesktopCastManager this$0;
        private /* synthetic */ long $generation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00842(ChromecastClient $session, DesktopCastManager $receiver, long $generation, Continuation<? super C00842> continuation) {
            super(2, continuation);
            this.$session = $session;
            this.this$0 = $receiver;
            this.$generation = $generation;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C00842(this.$session, this.this$0, this.$generation, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x00b9 A[Catch: all -> 0x00cf, CancellationException -> 0x011b, Exception -> 0x011e, all -> 0x018d, TryCatch #4 {CancellationException -> 0x011b, Exception -> 0x011e, blocks: (B:5:0x0034, B:7:0x003b, B:13:0x005a, B:19:0x00af, B:21:0x00b9, B:22:0x00c1, B:23:0x00c6, B:25:0x00d0, B:26:0x00d8, B:11:0x0053, B:18:0x00ab), top: B:57:0x0009, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x0111  */
        /* JADX WARN: Type inference failed for: r0v2, types: [int, java.lang.Throwable] */
        public final Object invokeSuspend(Object $result) throws Throwable {
            long j;
            DesktopCastManager desktopCastManager;
            Mutex $this$withLock_u24default$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r0 = this.label;
            try {
                try {
                    switch (r0) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            if (this.$session != null) {
                                this.label = 1;
                                if (this.$session.stopAndClose((Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.L$0 = null;
                                this.L$1$5f790d9c = null;
                                this.label = 3;
                                if (BuildersKt.withContext(this.this$0.mainDispatcher, new AnonymousClass3(this.$generation, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            }
                            $this$withLock_u24default$iv = this.this$0.dlnaCommands;
                            j = this.$generation;
                            desktopCastManager = this.this$0;
                            this.L$0 = $this$withLock_u24default$iv;
                            this.L$1$5f790d9c = desktopCastManager;
                            this.J$0 = j;
                            this.label = 2;
                            if ($this$withLock_u24default$iv.lock((Object) null, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            try {
                                if (j == desktopCastManager.castGeneration) {
                                    desktopCastManager.dlnaController.stop();
                                }
                                Unit unit = Unit.INSTANCE;
                                $this$withLock_u24default$iv.unlock((Object) null);
                                this.L$0 = null;
                                this.L$1$5f790d9c = null;
                                this.label = 3;
                                if (BuildersKt.withContext(this.this$0.mainDispatcher, new AnonymousClass3(this.$generation, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            } catch (Throwable th) {
                                $this$withLock_u24default$iv.unlock((Object) null);
                                throw th;
                            }
                        case 1:
                            ResultKt.throwOnFailure($result);
                            this.L$0 = null;
                            this.L$1$5f790d9c = null;
                            this.label = 3;
                            if (BuildersKt.withContext(this.this$0.mainDispatcher, new AnonymousClass3(this.$generation, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        case 2:
                            j = this.J$0;
                            desktopCastManager = this.L$1$5f790d9c;
                            $this$withLock_u24default$iv = (Mutex) this.L$0;
                            ResultKt.throwOnFailure($result);
                            if (j == desktopCastManager.castGeneration) {
                                desktopCastManager.dlnaController.stop();
                            }
                            Unit unit2 = Unit.INSTANCE;
                            $this$withLock_u24default$iv.unlock((Object) null);
                            this.L$0 = null;
                            this.L$1$5f790d9c = null;
                            this.label = 3;
                            if (BuildersKt.withContext(this.this$0.mainDispatcher, new AnonymousClass3(this.$generation, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        case 3:
                            ResultKt.throwOnFailure($result);
                            return Unit.INSTANCE;
                        case 4:
                            ResultKt.throwOnFailure($result);
                            return Unit.INSTANCE;
                        case 5:
                            th = (Throwable) this.L$0;
                            ResultKt.throwOnFailure($result);
                            throw th;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th2) {
                    th = th2;
                    this.L$0 = th;
                    this.L$1$5f790d9c = null;
                    this.label = 5;
                    if (BuildersKt.withContext(this.this$0.mainDispatcher, new AnonymousClass3(this.$generation, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } catch (CancellationException e) {
                throw r0;
            } catch (Exception error) {
                BaseLogger baseLogger = this.this$0.log;
                Exception exc = error;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn);
                this.L$0 = null;
                this.L$1$5f790d9c = null;
                this.label = 4;
                if (BuildersKt.withContext(this.this$0.mainDispatcher, new AnonymousClass3(this.$generation, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$stop$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: DesktopCastManager.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$stop$2$3.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "DesktopCastManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$stop$2$3", v = 2)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ long $generation;
            private /* synthetic */ DesktopCastManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(long $generation, DesktopCastManager $receiver, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$generation = $generation;
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass3(this.$generation, this.this$0, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                if (this.$generation == this.this$0.castGeneration) {
                    this.this$0.proxyServer.cancelActiveStream();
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

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final void seekTo(long positionMs) {
        Object prevValue$iv;
        Object nextValue$iv;
        if (((CastPlaybackState) this._playback.getValue()).getPhase().getCanControl()) {
            Long lValueOf = Long.valueOf(((CastPlaybackState) this._playback.getValue()).getDurationMs());
            long it = lValueOf.longValue();
            Long l = (it > 0L ? 1 : (it == 0L ? 0 : -1)) > 0 ? lValueOf : null;
            long target = RangesKt.coerceIn(positionMs, 0L, l != null ? l.longValue() : Long.MAX_VALUE);
            DlnaSeekTracker.Request request = this.dlnaSeek.begin(target);
            if (request == null) {
                return;
            }
            this._error.setValue((Object) null);
            MutableStateFlow<CastPlaybackState> mutableStateFlow = this._playback;
            do {
                prevValue$iv = mutableStateFlow.getValue();
                nextValue$iv = CastPlaybackState.copy$default$6550aa16((CastPlaybackState) prevValue$iv, null, null, false, null, 0L, 0L, Long.valueOf(target), null, null, null, 959);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
            long generation = this.castGeneration;
            BuildersKt.launch$default(this.ioScope, (CoroutineContext) null, (CoroutineStart) null, new C00762(generation, request, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$seekTo$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$seekTo$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopCastManager.kt", l = {771}, nl = {772}, i = {0}, s = {"L$0"}, n = {"$this$withLock_u24default$iv"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$seekTo$2", v = 2)
    @SourceDebugExtension({"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$seekTo$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,766:1\n117#2,10:767\n*S KotlinDebug\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$seekTo$2\n*L\n543#1:767,10\n*E\n"})
    static final class C00762 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Mutex L$0$5f790d9c;
        private DesktopCastManager L$1$5f790d9c;
        private DlnaSeekTracker.Request L$2$5f790d9c;
        private long J$0;
        private int label;
        private /* synthetic */ long $generation;
        private /* synthetic */ DlnaSeekTracker.Request $request;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00762(long $generation, DlnaSeekTracker.Request $request, Continuation<? super C00762> continuation) {
            super(2, continuation);
            this.$generation = $generation;
            this.$request = $request;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DesktopCastManager.this.new C00762(this.$generation, this.$request, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            long j;
            DlnaSeekTracker.Request request;
            DesktopCastManager desktopCastManager;
            Mutex $this$withLock_u24default$iv;
            Mutex mutex;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $this$withLock_u24default$iv = DesktopCastManager.this.dlnaCommands;
                    j = this.$generation;
                    desktopCastManager = DesktopCastManager.this;
                    request = this.$request;
                    this.L$0$5f790d9c = $this$withLock_u24default$iv;
                    this.L$1$5f790d9c = desktopCastManager;
                    this.L$2$5f790d9c = request;
                    this.J$0 = j;
                    this.label = 1;
                    if ($this$withLock_u24default$iv.lock((Object) null, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    j = this.J$0;
                    request = this.L$2$5f790d9c;
                    desktopCastManager = this.L$1$5f790d9c;
                    $this$withLock_u24default$iv = this.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                if (j != desktopCastManager.castGeneration) {
                    mutex = $this$withLock_u24default$iv;
                    return Unit.INSTANCE;
                }
                DesktopCastManager.access$performSeek(desktopCastManager, request);
                Unit unit = Unit.INSTANCE;
                mutex = $this$withLock_u24default$iv;
                return Unit.INSTANCE;
            } finally {
                $this$withLock_u24default$iv.unlock((Object) null);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$dlnaCommand$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$dlnaCommand$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopCastManager.kt", l = {771, 560}, nl = {772, 563}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$dlnaCommand$1", v = 2)
    @SourceDebugExtension({"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$dlnaCommand$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,766:1\n117#2,10:767\n*S KotlinDebug\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$dlnaCommand$1\n*L\n559#1:767,10\n*E\n"})
    static final class C00731 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Mutex L$0$5f790d9c;
        private DesktopCastManager L$1$5f790d9c;
        private Function1 L$2$5f790d9c;
        private long J$0;
        private int label;
        private /* synthetic */ long $generation;
        private /* synthetic */ Function1<DlnaController, Boolean> $action;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C00731(long $generation, Function1<? super DlnaController, Boolean> function1, Continuation<? super C00731> continuation) {
            super(2, continuation);
            this.$generation = $generation;
            this.$action = function1;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DesktopCastManager.this.new C00731(this.$generation, this.$action, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x00e4  */
        public final Object invokeSuspend(Object $result) {
            Mutex $this$withLock_u24default$iv;
            long j;
            Function1<DlnaController, Boolean> function1;
            DesktopCastManager desktopCastManager;
            CoroutineContext coroutineContext;
            DesktopCastManager$dlnaCommand$1$1$1 desktopCastManager$dlnaCommand$1$1$1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        $this$withLock_u24default$iv = DesktopCastManager.this.dlnaCommands;
                        j = this.$generation;
                        desktopCastManager = DesktopCastManager.this;
                        function1 = this.$action;
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = desktopCastManager;
                        this.L$2$5f790d9c = function1;
                        this.J$0 = j;
                        this.label = 1;
                        if ($this$withLock_u24default$iv.lock((Object) null, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (j == desktopCastManager.castGeneration && !((Boolean) function1.invoke(desktopCastManager.dlnaController)).booleanValue()) {
                            coroutineContext = desktopCastManager.mainDispatcher;
                            desktopCastManager$dlnaCommand$1$1$1 = new DesktopCastManager$dlnaCommand$1$1$1(j, desktopCastManager, null);
                            this.L$0$5f790d9c = $this$withLock_u24default$iv;
                            this.L$1$5f790d9c = null;
                            this.L$2$5f790d9c = null;
                            this.label = 2;
                            if (BuildersKt.withContext(coroutineContext, desktopCastManager$dlnaCommand$1$1$1, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return Unit.INSTANCE;
                    case 1:
                        j = this.J$0;
                        function1 = this.L$2$5f790d9c;
                        desktopCastManager = this.L$1$5f790d9c;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        if (j == desktopCastManager.castGeneration) {
                            coroutineContext = desktopCastManager.mainDispatcher;
                            desktopCastManager$dlnaCommand$1$1$1 = new DesktopCastManager$dlnaCommand$1$1$1(j, desktopCastManager, null);
                            this.L$0$5f790d9c = $this$withLock_u24default$iv;
                            this.L$1$5f790d9c = null;
                            this.L$2$5f790d9c = null;
                            this.label = 2;
                            if (BuildersKt.withContext(coroutineContext, desktopCastManager$dlnaCommand$1$1$1, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        Unit unit2 = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return Unit.INSTANCE;
                    case 2:
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        Unit unit3 = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                $this$withLock_u24default$iv.unlock((Object) null);
                throw th;
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void dlnaCommand(Function1<? super DlnaController, Boolean> action) {
        long generation = this.castGeneration;
        BuildersKt.launch$default(this.ioScope, (CoroutineContext) null, (CoroutineStart) null, new C00731(generation, action, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startPositionPolling$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startPositionPolling$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopCastManager.kt", l = {572}, nl = {573}, i = {0}, s = {"L$0"}, n = {"$this$launch"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startPositionPolling$1", v = 2)
    static final class C00811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ long $generation;
        private /* synthetic */ DesktopCastManager this$0;
        private /* synthetic */ Ref.LongRef $lastResponseAt;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00811(long $generation, DesktopCastManager $receiver, Ref.LongRef $lastResponseAt, Continuation<? super C00811> continuation) {
            super(2, continuation);
            this.$generation = $generation;
            this.this$0 = $receiver;
            this.$lastResponseAt = $lastResponseAt;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c00811 = new C00811(this.$generation, this.this$0, this.$lastResponseAt, continuation);
            c00811.L$0 = value;
            return c00811;
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x005a  */
        /* JADX WARN: Code duplicated, block: B:16:0x0076  */
        /* JADX WARN: Code duplicated, block: B:5:0x002c  */
        /* JADX WARN: Code duplicated, block: B:7:0x0033  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0073 -> B:5:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                r0 = r6
                java.lang.Object r0 = r0.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                r8 = r0
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                r9 = r0
                r0 = r6
                int r0 = r0.label
                switch(r0) {
                    case 0: goto L28;
                    case 1: goto L5c;
                    default: goto L83;
                }
            L28:
                r0 = r7
                kotlin.ResultKt.throwOnFailure(r0)
            L2c:
                r0 = r8
                boolean r0 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
                if (r0 == 0) goto L7f
                r0 = r6
                long r0 = r0.$generation
                r1 = r6
                com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager r1 = r1.this$0
                long r1 = com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager.access$getCastGeneration$p(r1)
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 != 0) goto L7f
                r0 = 1000(0x3e8, double:4.94E-321)
                r1 = r6
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r2 = r6
                r3 = r8
                r2.L$0 = r3
                r2 = r6
                r3 = 1
                r2.label = r3
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r1)
                r1 = r9
                if (r0 != r1) goto L60
                r0 = r9
                return r0
            L5c:
                r0 = r7
                kotlin.ResultKt.throwOnFailure(r0)
            L60:
                r0 = r6
                com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager r0 = r0.this$0
                long r0 = com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager.access$nowMs(r0)
                r1 = r6
                kotlin.jvm.internal.Ref$LongRef r1 = r1.$lastResponseAt
                long r1 = r1.element
                long r0 = r0 - r1
                r1 = 15000(0x3a98, double:7.411E-320)
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 < 0) goto L2c
                r0 = r6
                com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager r0 = r0.this$0
                java.lang.String r1 = "Se perdió la conexión con el televisor DLNA."
                com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager.access$failCast(r0, r1)
            L7f:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L83:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r1 = r0
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager.C00811.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startPositionPolling$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startPositionPolling$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopCastManager.kt", l = {771, 614, 659}, nl = {772, 659, 661}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "J$0"}, n = {"$this$launch", "hadPlayback", "lastPlayingPosition", "previouslyPlaying", "lastVolumeSyncAt", "sampledAt", "syncedVolume", "syncedMuted", "$this$withLock_u24default$iv", "startedAt", "$this$launch", "hadPlayback", "lastPlayingPosition", "previouslyPlaying", "lastVolumeSyncAt", "sampledAt", "syncedVolume", "syncedMuted", "info", "state", "startedAt", "$this$launch", "hadPlayback", "lastPlayingPosition", "previouslyPlaying", "lastVolumeSyncAt", "sampledAt", "syncedVolume", "syncedMuted", "info", "state", "startedAt"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startPositionPolling$2", v = 2)
    @SourceDebugExtension({"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startPositionPolling$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,766:1\n117#2,10:767\n*S KotlinDebug\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startPositionPolling$2\n*L\n589#1:767,10\n*E\n"})
    static final class C00822 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Ref.BooleanRef L$1$5f790d9c;
        private Ref.LongRef L$2$5f790d9c;
        private Ref.BooleanRef L$3$5f790d9c;
        private Ref.LongRef L$4$5f790d9c;
        private Object L$5;
        private Object L$6;
        private Object L$7;
        private Object L$8;
        private Object L$9;
        private long J$0;
        private long J$1;
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ long $generation;
        private /* synthetic */ Ref.LongRef $lastResponseAt;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00822(long $generation, Ref.LongRef $lastResponseAt, Continuation<? super C00822> continuation) {
            super(2, continuation);
            this.$generation = $generation;
            this.$lastResponseAt = $lastResponseAt;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c00822 = DesktopCastManager.this.new C00822(this.$generation, this.$lastResponseAt, continuation);
            c00822.L$0 = value;
            return c00822;
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x017b A[Catch: all -> 0x02c3, TRY_LEAVE, TryCatch #0 {all -> 0x02c3, blocks: (B:14:0x0170, B:16:0x017b, B:19:0x0189, B:21:0x01a3, B:26:0x01bc, B:28:0x01d1, B:30:0x01e8, B:32:0x01ff, B:33:0x0223, B:35:0x0234, B:51:0x02b1, B:39:0x0243, B:41:0x024d, B:49:0x0285, B:50:0x02aa, B:23:0x01ae), top: B:75:0x0170 }] */
        /* JADX WARN: Code duplicated, block: B:19:0x0189 A[Catch: all -> 0x02c3, TRY_ENTER, TryCatch #0 {all -> 0x02c3, blocks: (B:14:0x0170, B:16:0x017b, B:19:0x0189, B:21:0x01a3, B:26:0x01bc, B:28:0x01d1, B:30:0x01e8, B:32:0x01ff, B:33:0x0223, B:35:0x0234, B:51:0x02b1, B:39:0x0243, B:41:0x024d, B:49:0x0285, B:50:0x02aa, B:23:0x01ae), top: B:75:0x0170 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x02aa A[Catch: all -> 0x02c3, TryCatch #0 {all -> 0x02c3, blocks: (B:14:0x0170, B:16:0x017b, B:19:0x0189, B:21:0x01a3, B:26:0x01bc, B:28:0x01d1, B:30:0x01e8, B:32:0x01ff, B:33:0x0223, B:35:0x0234, B:51:0x02b1, B:39:0x0243, B:41:0x024d, B:49:0x0285, B:50:0x02aa, B:23:0x01ae), top: B:75:0x0170 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x03de  */
        /* JADX WARN: Code duplicated, block: B:64:0x03eb  */
        /* JADX WARN: Code duplicated, block: B:67:0x0455  */
        /* JADX WARN: Code duplicated, block: B:7:0x0072  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0452 -> B:5:0x006b). Please report as a decompilation issue!!! */
        public final Object invokeSuspend(Object $result) {
            long startedAt;
            Ref.LongRef lastVolumeSyncAt;
            Ref.BooleanRef previouslyPlaying;
            Ref.LongRef lastPlayingPosition;
            Ref.BooleanRef hadPlayback;
            String state;
            DlnaController.PositionInfo info;
            Ref.ObjectRef syncedMuted;
            Ref.ObjectRef syncedVolume;
            Ref.LongRef sampledAt;
            long j;
            DesktopCastManager desktopCastManager;
            Mutex $this$withLock_u24default$iv;
            long pollIntervalMs;
            CoroutineScope $this$launch = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    hadPlayback = new Ref.BooleanRef();
                    lastPlayingPosition = new Ref.LongRef();
                    previouslyPlaying = new Ref.BooleanRef();
                    Ref.LongRef longRef = new Ref.LongRef();
                    lastVolumeSyncAt = longRef;
                    longRef.element = DesktopCastManager.access$nowMs(DesktopCastManager.this);
                    startedAt = DesktopCastManager.access$nowMs(DesktopCastManager.this);
                    if (CoroutineScopeKt.isActive($this$launch) || this.$generation != DesktopCastManager.this.castGeneration) {
                        return Unit.INSTANCE;
                    }
                    try {
                        sampledAt = new Ref.LongRef();
                        syncedVolume = new Ref.ObjectRef();
                        syncedMuted = new Ref.ObjectRef();
                        $this$withLock_u24default$iv = DesktopCastManager.this.dlnaCommands;
                        j = this.$generation;
                        desktopCastManager = DesktopCastManager.this;
                        this.L$0 = $this$launch;
                        this.L$1$5f790d9c = hadPlayback;
                        this.L$2$5f790d9c = lastPlayingPosition;
                        this.L$3$5f790d9c = previouslyPlaying;
                        this.L$4$5f790d9c = lastVolumeSyncAt;
                        this.L$5 = sampledAt;
                        this.L$6 = syncedVolume;
                        this.L$7 = syncedMuted;
                        this.L$8 = $this$withLock_u24default$iv;
                        this.L$9 = desktopCastManager;
                        this.J$0 = startedAt;
                        this.J$1 = j;
                        this.label = 1;
                        if ($this$withLock_u24default$iv.lock((Object) null, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (j != desktopCastManager.castGeneration) {
                            Object $result2 = Unit.INSTANCE;
                            $this$withLock_u24default$iv.unlock((Object) null);
                            return $result2;
                        }
                        sampledAt.element = DesktopCastManager.access$nowMs(desktopCastManager);
                        DlnaController.PositionInfo info2 = desktopCastManager.dlnaController.getPositionInfo();
                        if (CoroutineScopeKt.isActive($this$launch) || j != desktopCastManager.castGeneration) {
                            Unit unit = Unit.INSTANCE;
                            $this$withLock_u24default$iv.unlock((Object) null);
                            return unit;
                        }
                        String state2 = desktopCastManager.dlnaController.getTransportState();
                        if (desktopCastManager.dlnaController.getSupportsVolume() && sampledAt.element - lastVolumeSyncAt.element >= desktopCastManager.timing.getVolumeSyncIntervalMs() && sampledAt.element - desktopCastManager.lastVolumeWriteAt >= desktopCastManager.timing.getVolumeWriteSettleMs()) {
                            lastVolumeSyncAt.element = sampledAt.element;
                            syncedVolume.element = desktopCastManager.dlnaController.getVolume();
                            syncedMuted.element = desktopCastManager.dlnaController.getMute();
                        }
                        DlnaSeekTracker.Request initial = desktopCastManager.pendingResume;
                        if ((Intrinsics.areEqual(state2, "PLAYING") || Intrinsics.areEqual(state2, "PAUSED_PLAYBACK")) && initial != null) {
                            desktopCastManager.pendingResume = null;
                            if (info2 != null) {
                                long targetMs = initial.getTargetMs() - 2000;
                                long targetMs2 = initial.getTargetMs() + 2000;
                                long positionMs = info2.getPositionMs();
                                boolean z = targetMs <= positionMs && positionMs <= targetMs2;
                                if (z) {
                                    desktopCastManager.dlnaSeek.sent(initial, sampledAt.element - 1);
                                    desktopCastManager.dlnaSeek.completed(initial, sampledAt.element - 1);
                                } else {
                                    DesktopCastManager.access$performSeek(desktopCastManager, initial);
                                }
                            } else {
                                DesktopCastManager.access$performSeek(desktopCastManager, initial);
                            }
                        }
                        Pair pair = TuplesKt.to(info2, state2);
                        $this$withLock_u24default$iv.unlock((Object) null);
                        info = (DlnaController.PositionInfo) pair.component1();
                        state = (String) pair.component2();
                        this.L$0 = $this$launch;
                        this.L$1$5f790d9c = hadPlayback;
                        this.L$2$5f790d9c = lastPlayingPosition;
                        this.L$3$5f790d9c = previouslyPlaying;
                        this.L$4$5f790d9c = lastVolumeSyncAt;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(sampledAt);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(syncedVolume);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(syncedMuted);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(info);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(state);
                        this.J$0 = startedAt;
                        this.label = 2;
                        if (BuildersKt.withContext(DesktopCastManager.this.mainDispatcher, new C00052(this.$generation, DesktopCastManager.this, state, info, this.$lastResponseAt, syncedVolume, syncedMuted, sampledAt, hadPlayback, previouslyPlaying, lastPlayingPosition, startedAt, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (DesktopCastManager.this.dlnaSeek.getTargetMs() != null) {
                            pollIntervalMs = DesktopCastManager.this.timing.getSeekPollIntervalMs();
                        } else {
                            pollIntervalMs = DesktopCastManager.this.timing.getPollIntervalMs();
                        }
                        this.L$0 = $this$launch;
                        this.L$1$5f790d9c = hadPlayback;
                        this.L$2$5f790d9c = lastPlayingPosition;
                        this.L$3$5f790d9c = previouslyPlaying;
                        this.L$4$5f790d9c = lastVolumeSyncAt;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(sampledAt);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(syncedVolume);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(syncedMuted);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(info);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(state);
                        this.J$0 = startedAt;
                        this.label = 3;
                        if (DelayKt.delay(pollIntervalMs, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (CoroutineScopeKt.isActive($this$launch)) {
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        $this$withLock_u24default$iv.unlock((Object) null);
                        throw th;
                    }
                case 1:
                    j = this.J$1;
                    startedAt = this.J$0;
                    desktopCastManager = (DesktopCastManager) this.L$9;
                    $this$withLock_u24default$iv = (Mutex) this.L$8;
                    syncedMuted = (Ref.ObjectRef) this.L$7;
                    syncedVolume = (Ref.ObjectRef) this.L$6;
                    sampledAt = (Ref.LongRef) this.L$5;
                    lastVolumeSyncAt = this.L$4$5f790d9c;
                    previouslyPlaying = this.L$3$5f790d9c;
                    lastPlayingPosition = this.L$2$5f790d9c;
                    hadPlayback = this.L$1$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    if (j != desktopCastManager.castGeneration) {
                        Object $result3 = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return $result3;
                    }
                    sampledAt.element = DesktopCastManager.access$nowMs(desktopCastManager);
                    DlnaController.PositionInfo info3 = desktopCastManager.dlnaController.getPositionInfo();
                    if (CoroutineScopeKt.isActive($this$launch)) {
                        break;
                    }
                    Unit unit2 = Unit.INSTANCE;
                    $this$withLock_u24default$iv.unlock((Object) null);
                    return unit2;
                case 2:
                    startedAt = this.J$0;
                    state = (String) this.L$9;
                    info = (DlnaController.PositionInfo) this.L$8;
                    syncedMuted = (Ref.ObjectRef) this.L$7;
                    syncedVolume = (Ref.ObjectRef) this.L$6;
                    sampledAt = (Ref.LongRef) this.L$5;
                    lastVolumeSyncAt = this.L$4$5f790d9c;
                    previouslyPlaying = this.L$3$5f790d9c;
                    lastPlayingPosition = this.L$2$5f790d9c;
                    hadPlayback = this.L$1$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    if (DesktopCastManager.this.dlnaSeek.getTargetMs() != null) {
                        pollIntervalMs = DesktopCastManager.this.timing.getSeekPollIntervalMs();
                    } else {
                        pollIntervalMs = DesktopCastManager.this.timing.getPollIntervalMs();
                    }
                    this.L$0 = $this$launch;
                    this.L$1$5f790d9c = hadPlayback;
                    this.L$2$5f790d9c = lastPlayingPosition;
                    this.L$3$5f790d9c = previouslyPlaying;
                    this.L$4$5f790d9c = lastVolumeSyncAt;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(sampledAt);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(syncedVolume);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(syncedMuted);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(info);
                    this.L$9 = SpillingKt.nullOutSpilledVariable(state);
                    this.J$0 = startedAt;
                    this.label = 3;
                    if (DelayKt.delay(pollIntervalMs, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (CoroutineScopeKt.isActive($this$launch)) {
                        break;
                    }
                    return Unit.INSTANCE;
                case 3:
                    startedAt = this.J$0;
                    lastVolumeSyncAt = this.L$4$5f790d9c;
                    previouslyPlaying = this.L$3$5f790d9c;
                    lastPlayingPosition = this.L$2$5f790d9c;
                    hadPlayback = this.L$1$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    if (CoroutineScopeKt.isActive($this$launch)) {
                        break;
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startPositionPolling$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DesktopCastManager.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startPositionPolling$2$2.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "DesktopCastManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startPositionPolling$2$2", v = 2)
        @SourceDebugExtension({"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startPositionPolling$2$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,766:1\n230#2,5:767\n71#3,2:772\n73#3:783\n31#4,9:774\n1#5:784\n*S KotlinDebug\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startPositionPolling$2$2\n*L\n618#1:767,5\n624#1:772,2\n624#1:783\n624#1:774,9\n*E\n"})
        static final class C00052 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ long $generation;
            private /* synthetic */ DesktopCastManager this$0;
            private /* synthetic */ String $state;
            private /* synthetic */ DlnaController.PositionInfo $info;
            private /* synthetic */ Ref.LongRef $lastResponseAt;
            private /* synthetic */ Ref.ObjectRef<Float> $syncedVolume;
            private /* synthetic */ Ref.ObjectRef<Boolean> $syncedMuted;
            private /* synthetic */ Ref.LongRef $sampledAt;
            private /* synthetic */ Ref.BooleanRef $hadPlayback;
            private /* synthetic */ Ref.BooleanRef $previouslyPlaying;
            private /* synthetic */ Ref.LongRef $lastPlayingPosition;
            private /* synthetic */ long $startedAt;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00052(long $generation, DesktopCastManager $receiver, String $state, DlnaController.PositionInfo $info, Ref.LongRef $lastResponseAt, Ref.ObjectRef<Float> objectRef, Ref.ObjectRef<Boolean> objectRef2, Ref.LongRef $sampledAt, Ref.BooleanRef $hadPlayback, Ref.BooleanRef $previouslyPlaying, Ref.LongRef $lastPlayingPosition, long $startedAt, Continuation<? super C00052> continuation) {
                super(2, continuation);
                this.$generation = $generation;
                this.this$0 = $receiver;
                this.$state = $state;
                this.$info = $info;
                this.$lastResponseAt = $lastResponseAt;
                this.$syncedVolume = objectRef;
                this.$syncedMuted = objectRef2;
                this.$sampledAt = $sampledAt;
                this.$hadPlayback = $hadPlayback;
                this.$previouslyPlaying = $previouslyPlaying;
                this.$lastPlayingPosition = $lastPlayingPosition;
                this.$startedAt = $startedAt;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new C00052(this.$generation, this.this$0, this.$state, this.$info, this.$lastResponseAt, this.$syncedVolume, this.$syncedMuted, this.$sampledAt, this.$hadPlayback, this.$previouslyPlaying, this.$lastPlayingPosition, this.$startedAt, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:110:0x0396  */
            /* JADX WARN: Code duplicated, block: B:114:0x03a4  */
            /* JADX WARN: Code duplicated, block: B:54:0x01d7  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v15 */
            /* JADX WARN: Type inference failed for: r2v17 */
            /* JADX WARN: Type inference failed for: r2v18 */
            /* JADX WARN: Type inference failed for: r2v19 */
            /* JADX WARN: Type inference failed for: r2v20 */
            /* JADX WARN: Type inference failed for: r2v21 */
            /* JADX WARN: Type inference failed for: r2v22 */
            /* JADX WARN: Type inference failed for: r2v23 */
            /* JADX WARN: Type inference failed for: r2v3 */
            public final Object invokeSuspend(Object obj) {
                Object value;
                CastPlaybackState castPlaybackStateCopy$default$6550aa16;
                long durationMs;
                CastPhase castPhase;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure(obj);
                if (this.$generation != this.this$0.castGeneration) {
                    return Unit.INSTANCE;
                }
                if (this.$state != null && this.$info != null) {
                    this.$lastResponseAt.element = DesktopCastManager.access$nowMs(this.this$0);
                }
                if ((this.$syncedVolume.element != null || this.$syncedMuted.element != null) && DesktopCastManager.access$nowMs(this.this$0) - this.this$0.lastVolumeWriteAt >= this.this$0.timing.getVolumeWriteSettleMs()) {
                    MutableStateFlow mutableStateFlow = this.this$0._playback;
                    Ref.ObjectRef<Float> objectRef = this.$syncedVolume;
                    Ref.ObjectRef<Boolean> objectRef2 = this.$syncedMuted;
                    do {
                        value = mutableStateFlow.getValue();
                        CastPlaybackState castPlaybackState = (CastPlaybackState) value;
                        Float volume = (Float) objectRef.element;
                        if (volume == null) {
                            volume = castPlaybackState.getVolume();
                        }
                        Boolean muted = (Boolean) objectRef2.element;
                        if (muted == null) {
                            muted = castPlaybackState.getMuted();
                        }
                        castPlaybackStateCopy$default$6550aa16 = CastPlaybackState.copy$default$6550aa16(castPlaybackState, null, null, false, null, 0L, 0L, null, volume, null, muted, 383);
                    } while (!mutableStateFlow.compareAndSet(value, castPlaybackStateCopy$default$6550aa16));
                }
                long j = castPlaybackStateCopy$default$6550aa16;
                if (this.$info != null) {
                    Companion unused = DesktopCastManager.Companion;
                    j = castPlaybackStateCopy$default$6550aa16;
                    if (CollectionsKt.contains(Companion.getLIVE_STATES(), this.$state)) {
                        Long targetMs = this.this$0.dlnaSeek.getTargetMs();
                        DlnaSeekTracker dlnaSeekTracker = this.this$0.dlnaSeek;
                        long positionMs = this.$info.getPositionMs();
                        boolean zAreEqual = Intrinsics.areEqual(this.$state, "PLAYING");
                        DlnaSeekTracker.Result resultObserve = dlnaSeekTracker.observe(positionMs, zAreEqual, this.$sampledAt.element, DesktopCastManager.access$nowMs(this.this$0));
                        ?? r2 = zAreEqual;
                        if (targetMs != null) {
                            BaseLogger baseLogger = this.this$0.log;
                            DlnaController.PositionInfo positionInfo = this.$info;
                            String str = this.$state;
                            baseLogger.getTag();
                            r2 = zAreEqual;
                            if (baseLogger.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                                String str2 = str;
                                String str3 = "DLNA seek: target=" + targetMs + "ms tv=" + positionInfo.getPositionMs() + "ms state=" + targetMs + " result=" + str2;
                                r2 = str2;
                            }
                        }
                        j = r2;
                        if (resultObserve == DlnaSeekTracker.Result.UNCONFIRMED) {
                            this.this$0._error.setValue("No se pudo confirmar el salto en el televisor. Inténtalo de nuevo.");
                            j = r2;
                        }
                    }
                }
                DlnaController.PositionInfo positionInfo2 = this.$info;
                long positionMs2 = positionInfo2 != null ? positionInfo2.getPositionMs() : ((CastPlaybackState) this.this$0._playback.getValue()).getPositionMs();
                DlnaController.PositionInfo positionInfo3 = this.$info;
                if (positionInfo3 != null) {
                    Long lBoxLong = Boxing.boxLong(positionInfo3.getDurationMs());
                    lBoxLong.longValue();
                    Long l = (j > 0L ? 1 : (j == 0L ? 0 : -1)) > 0 ? lBoxLong : null;
                    if (l != null) {
                        durationMs = l.longValue();
                    } else {
                        durationMs = ((CastPlaybackState) this.this$0._playback.getValue()).getDurationMs();
                    }
                } else {
                    durationMs = ((CastPlaybackState) this.this$0._playback.getValue()).getDurationMs();
                }
                long j2 = durationMs;
                Companion unused2 = DesktopCastManager.Companion;
                if (CollectionsKt.contains(Companion.getLIVE_STATES(), this.$state)) {
                    this.$hadPlayback.element = true;
                    Job job = this.this$0.loadTimeoutJob;
                    if (job != null) {
                        Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                }
                if (DesktopCastManager.access$nowMs(this.this$0) - this.$lastResponseAt.element >= 3000) {
                    castPhase = CastPhase.RECONNECTING;
                } else if (Intrinsics.areEqual(this.$state, "PLAYING")) {
                    castPhase = CastPhase.PLAYING;
                } else if (Intrinsics.areEqual(this.$state, "PAUSED_PLAYBACK")) {
                    castPhase = CastPhase.PAUSED;
                } else if (Intrinsics.areEqual(this.$state, "TRANSITIONING")) {
                    castPhase = CastPhase.BUFFERING;
                } else {
                    Companion unused3 = DesktopCastManager.Companion;
                    if (CollectionsKt.contains(Companion.getIDLE_STATES(), this.$state) && this.$hadPlayback.element) {
                        castPhase = (!this.$previouslyPlaying.element || this.this$0.userPaused || ((CastPlaybackState) this.this$0._playback.getValue()).getSeekTargetMs() != null || j2 <= 0 || Math.max(positionMs2, this.$lastPlayingPosition.element) < j2 - 3000) ? CastPhase.STOPPED : CastPhase.FINISHED;
                    } else {
                        castPhase = CastPhase.LOADING;
                    }
                }
                CastPhase castPhase2 = castPhase;
                DesktopCastManager.publishRemote$default$38c9a46d(this.this$0, castPhase2, castPhase2 == CastPhase.FINISHED ? Math.max(positionMs2, this.$lastPlayingPosition.element) : positionMs2, j2, null, 8);
                if (Intrinsics.areEqual(this.$state, "PLAYING")) {
                    this.$lastPlayingPosition.element = positionMs2;
                }
                if (this.$state != null) {
                    this.$previouslyPlaying.element = Intrinsics.areEqual(this.$state, "PLAYING");
                }
                if (DesktopCastManager.access$nowMs(this.this$0) - this.$lastResponseAt.element >= 15000) {
                    this.this$0.failCast("Se perdió la conexión con el televisor DLNA.");
                } else if (!this.$hadPlayback.element && DesktopCastManager.access$nowMs(this.this$0) - this.$startedAt > 10000) {
                    Companion unused4 = DesktopCastManager.Companion;
                    if (CollectionsKt.contains(Companion.getIDLE_STATES(), this.$state)) {
                        this.this$0.failCast("DLNA: Play fue aceptado, pero el televisor sigue en " + this.$state + " y no inició el vídeo.");
                    } else if (castPhase2 != CastPhase.FINISHED) {
                        this.this$0.stopPositionPolling();
                    } else {
                        this.this$0.stopPositionPolling();
                    }
                } else if (castPhase2 != CastPhase.FINISHED || castPhase2 == CastPhase.STOPPED) {
                    this.this$0.stopPositionPolling();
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

    private final DlnaVolumeSender volumeSender() {
        long generation = this.castGeneration;
        DlnaVolumeSender dlnaVolumeSender = this.volumeSender;
        if (dlnaVolumeSender != null) {
            DlnaVolumeSender dlnaVolumeSender2 = (this.volumeSenderGeneration > generation ? 1 : (this.volumeSenderGeneration == generation ? 0 : -1)) == 0 ? dlnaVolumeSender : null;
            DlnaVolumeSender dlnaVolumeSender3 = dlnaVolumeSender2;
            if (dlnaVolumeSender2 != null) {
                return dlnaVolumeSender3;
            }
        }
        DlnaVolumeSender dlnaVolumeSender4 = this.volumeSender;
        if (dlnaVolumeSender4 != null) {
            dlnaVolumeSender4.close();
        }
        this.volumeSenderGeneration = generation;
        DlnaVolumeSender it = new DlnaVolumeSender(this.mainScope, new C00853(generation, null), () -> {
            return volumeSender$lambda$2(r4, r5);
        });
        this.volumeSender = it;
        return it;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$volumeSender$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$volumeSender$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "level", ""})
    @DebugMetadata(f = "DesktopCastManager.kt", l = {680}, nl = {684}, i = {0}, s = {"F$0"}, n = {"level"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$volumeSender$3", v = 2)
    static final class C00853 extends SuspendLambda implements Function2<Float, Continuation<? super Boolean>, Object> {
        private int label;
        private /* synthetic */ float F$0;
        private /* synthetic */ long $generation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00853(long $generation, Continuation<? super C00853> continuation) {
            super(2, continuation);
            this.$generation = $generation;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c00853 = DesktopCastManager.this.new C00853(this.$generation, continuation);
            c00853.F$0 = ((Number) value).floatValue();
            return c00853;
        }

        private Object invoke(float p1, Continuation<? super Boolean> continuation) {
            return create(Float.valueOf(p1), continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$volumeSender$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: DesktopCastManager.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$volumeSender$3$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "DesktopCastManager.kt", l = {771}, nl = {772}, i = {0}, s = {"L$0"}, n = {"$this$withLock_u24default$iv"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$volumeSender$3$1", v = 2)
        @SourceDebugExtension({"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$volumeSender$3$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,766:1\n117#2,10:767\n*S KotlinDebug\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$volumeSender$3$1\n*L\n681#1:767,10\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            private Mutex L$0$5f790d9c;
            private DesktopCastManager L$1$5f790d9c;
            private long J$0;
            private float F$0;
            private int label;
            private /* synthetic */ DesktopCastManager this$0;
            private /* synthetic */ long $generation;
            private /* synthetic */ float $level;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(DesktopCastManager $receiver, long $generation, float $level, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
                this.$generation = $generation;
                this.$level = $level;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$generation, this.$level, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Boolean> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:17:0x00b8  */
            public final Object invokeSuspend(Object $result) {
                float f;
                long j;
                DesktopCastManager desktopCastManager;
                Mutex $this$withLock_u24default$iv;
                boolean z;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        $this$withLock_u24default$iv = this.this$0.dlnaCommands;
                        j = this.$generation;
                        desktopCastManager = this.this$0;
                        f = this.$level;
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = desktopCastManager;
                        this.J$0 = j;
                        this.F$0 = f;
                        this.label = 1;
                        if ($this$withLock_u24default$iv.lock((Object) null, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        f = this.F$0;
                        j = this.J$0;
                        desktopCastManager = this.L$1$5f790d9c;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    if (j == desktopCastManager.castGeneration) {
                        ChromecastClient chromecastClient = desktopCastManager.chromecast;
                        if (chromecastClient != null ? chromecastClient.setVolume(f) : desktopCastManager.dlnaController.setVolume(f)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                    Mutex mutex = $this$withLock_u24default$iv;
                    return boolBoxBoolean;
                } finally {
                    $this$withLock_u24default$iv.unlock((Object) null);
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final Object invokeSuspend(Object $result) {
            float level = this.F$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.F$0 = level;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(DesktopCastManager.this, this.$generation, level, null), (Continuation) this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objWithContext;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create(Float.valueOf(((Number) p1).floatValue()), (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$setMuted$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$setMuted$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopCastManager.kt", l = {771, 705}, nl = {772, 713}, i = {0, 1}, s = {"L$0", "Z$0"}, n = {"$this$withLock_u24default$iv", "success"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$setMuted$2", v = 2)
    @SourceDebugExtension({"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$setMuted$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,766:1\n117#2,10:767\n*S KotlinDebug\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$setMuted$2\n*L\n702#1:767,10\n*E\n"})
    static final class C00772 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Mutex L$0$5f790d9c;
        private DesktopCastManager L$1$5f790d9c;
        private long J$0;
        private boolean Z$0;
        private int label;
        private /* synthetic */ long $generation;
        private /* synthetic */ boolean $muted;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00772(long $generation, boolean $muted, Continuation<? super C00772> continuation) {
            super(2, continuation);
            this.$generation = $generation;
            this.$muted = $muted;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DesktopCastManager.this.new C00772(this.$generation, this.$muted, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0099 A[Catch: all -> 0x00d6, TryCatch #0 {all -> 0x00d6, blocks: (B:9:0x008f, B:11:0x0099, B:17:0x00ab, B:18:0x00b1, B:22:0x00c0), top: B:44:0x008f }] */
        /* JADX WARN: Code duplicated, block: B:13:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:15:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:16:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:18:0x00b1 A[Catch: all -> 0x00d6, TryCatch #0 {all -> 0x00d6, blocks: (B:9:0x008f, B:11:0x0099, B:17:0x00ab, B:18:0x00b1, B:22:0x00c0), top: B:44:0x008f }] */
        /* JADX WARN: Code duplicated, block: B:20:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:21:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:24:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:25:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:33:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:34:0x0100  */
        /* JADX WARN: Code duplicated, block: B:37:0x0128  */
        public final Object invokeSuspend(Object $result) {
            boolean z;
            long j;
            DesktopCastManager desktopCastManager;
            Mutex $this$withLock_u24default$iv;
            boolean z2;
            boolean z3;
            CoroutineContext coroutineContext;
            long j2;
            DesktopCastManager desktopCastManager2;
            boolean z4;
            ChromecastClient chromecastClient;
            boolean z5;
            boolean mute;
            boolean z6;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $this$withLock_u24default$iv = DesktopCastManager.this.dlnaCommands;
                    j = this.$generation;
                    desktopCastManager = DesktopCastManager.this;
                    z = this.$muted;
                    this.L$0$5f790d9c = $this$withLock_u24default$iv;
                    this.L$1$5f790d9c = desktopCastManager;
                    this.J$0 = j;
                    this.Z$0 = z;
                    this.label = 1;
                    if ($this$withLock_u24default$iv.lock((Object) null, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    try {
                        if (j == desktopCastManager.castGeneration) {
                            chromecastClient = desktopCastManager.chromecast;
                            if (chromecastClient != null) {
                                if (z) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                mute = chromecastClient.setMuted(z6);
                            } else {
                                DlnaController dlnaController = desktopCastManager.dlnaController;
                                if (z) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                mute = dlnaController.setMute(z5);
                            }
                            if (mute) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = false;
                        }
                        z3 = z2;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        coroutineContext = DesktopCastManager.this.mainDispatcher;
                        j2 = this.$generation;
                        desktopCastManager2 = DesktopCastManager.this;
                        if (z3) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        this.L$0$5f790d9c = null;
                        this.L$1$5f790d9c = null;
                        this.Z$0 = z3;
                        this.label = 2;
                        if (BuildersKt.withContext(coroutineContext, new AnonymousClass1(j2, desktopCastManager2, z4, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        $this$withLock_u24default$iv.unlock((Object) null);
                        throw th;
                    }
                case 1:
                    z = this.Z$0;
                    j = this.J$0;
                    desktopCastManager = this.L$1$5f790d9c;
                    $this$withLock_u24default$iv = this.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    if (j == desktopCastManager.castGeneration) {
                        chromecastClient = desktopCastManager.chromecast;
                        if (chromecastClient != null) {
                            if (z) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            mute = chromecastClient.setMuted(z6);
                        } else {
                            DlnaController dlnaController2 = desktopCastManager.dlnaController;
                            if (z) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            mute = dlnaController2.setMute(z5);
                        }
                        if (mute) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    z3 = z2;
                    $this$withLock_u24default$iv.unlock((Object) null);
                    coroutineContext = DesktopCastManager.this.mainDispatcher;
                    j2 = this.$generation;
                    desktopCastManager2 = DesktopCastManager.this;
                    if (z3) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    this.L$0$5f790d9c = null;
                    this.L$1$5f790d9c = null;
                    this.Z$0 = z3;
                    this.label = 2;
                    if (BuildersKt.withContext(coroutineContext, new AnonymousClass1(j2, desktopCastManager2, z4, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    boolean z7 = this.Z$0;
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$setMuted$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: DesktopCastManager.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$setMuted$2$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "DesktopCastManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$setMuted$2$1", v = 2)
        @SourceDebugExtension({"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$setMuted$2$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,766:1\n230#2,5:767\n*S KotlinDebug\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$setMuted$2$1\n*L\n709#1:767,5\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ long $generation;
            private /* synthetic */ DesktopCastManager this$0;
            private /* synthetic */ boolean $success;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(long $generation, DesktopCastManager $receiver, boolean $success, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$generation = $generation;
                this.this$0 = $receiver;
                this.$success = $success;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass1(this.$generation, this.this$0, this.$success, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object prevValue$iv;
                Object nextValue$iv;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                if (this.$generation != this.this$0.castGeneration) {
                    return Unit.INSTANCE;
                }
                this.this$0.lastVolumeWriteAt = DesktopCastManager.access$nowMs(this.this$0);
                if (!this.$success) {
                    MutableStateFlow $this$update$iv = this.this$0._playback;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        nextValue$iv = CastPlaybackState.copy$default$6550aa16((CastPlaybackState) prevValue$iv, null, null, false, null, 0L, 0L, null, null, null, null, 511);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    this.this$0._error.setValue("Este televisor no permite silenciar.");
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

    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final void prepareEpisodeChange(String mediaKey) {
        Intrinsics.checkNotNullParameter(mediaKey, "mediaKey");
        ChromecastClient session = this.chromecast;
        if (session == null || ((Boolean) session.getLost().getValue()).booleanValue() || (!((CastPlaybackState) this._playback.getValue()).getPhase().getCanControl() && ((CastPlaybackState) this._playback.getValue()).getPhase() != CastPhase.FINISHED)) {
            stop();
        } else {
            this.castGeneration++;
            Job job = this.loadTimeoutJob;
            if (job != null) {
                Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            stopPositionPolling();
            DlnaVolumeSender dlnaVolumeSender = this.volumeSender;
            if (dlnaVolumeSender != null) {
                dlnaVolumeSender.close();
            }
            this.volumeSender = null;
            this.dlnaSeek.reset();
            this.pendingResume = null;
            session.stopMedia();
            this._isCasting.setValue(Boolean.FALSE);
            this._castIsPlaying.setValue(Boolean.FALSE);
        }
        this._playback.setValue(new CastPlaybackState(mediaKey, null, true, CastPhase.PREPARING, 0L, 0L, null, null, null, null, 1010));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopPositionPolling() {
        Job job = this.connectionWatchJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.connectionWatchJob = null;
        Job job2 = this.pollingJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.pollingJob = null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        stop();
        stopDiscovery();
        Job pendingStop = this.stopJob;
        BuildersKt.launch$default(this.ioScope, (CoroutineContext) null, (CoroutineStart) null, new C00721(pendingStop, this, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$close$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$close$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopCastManager.kt", l = {752}, nl = {753}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$close$1", v = 2)
    static final class C00721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Job $pendingStop;
        private /* synthetic */ DesktopCastManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00721(Job $pendingStop, DesktopCastManager $receiver, Continuation<? super C00721> continuation) {
            super(2, continuation);
            this.$pendingStop = $pendingStop;
            this.this$0 = $receiver;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C00721(this.$pendingStop, this.this$0, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Job job = this.$pendingStop;
                    if (job != null) {
                        this.label = 1;
                        if (job.join((Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.this$0.proxyServer.stop();
            Job.cancel$default(this.this$0.managerJob, (CancellationException) null, 1, (Object) null);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: DesktopCastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$Companion;", "", "<init>", "()V", "HLS_MIME", "", "CHROMECAST_HLS_MIME", "ACTIVE_PHASES", "", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPhase;", "getACTIVE_PHASES", "()Ljava/util/Set;", "LIVE_STATES", "getLIVE_STATES", "IDLE_STATES", "getIDLE_STATES", "KawaiiAnimesKMP:composeApp"})
    private static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        private static Set<CastPhase> getACTIVE_PHASES() {
            return DesktopCastManager.ACTIVE_PHASES;
        }

        public static Set<String> getLIVE_STATES() {
            return DesktopCastManager.LIVE_STATES;
        }

        public static Set<String> getIDLE_STATES() {
            return DesktopCastManager.IDLE_STATES;
        }
    }

    private final void publishRemote(CastPhase phase, long position, long duration, Float volume) {
        CastDevice castDevice;
        CastPlaybackState previous = (CastPlaybackState) this._playback.getValue();
        MutableStateFlow<CastPlaybackState> mutableStateFlow = this._playback;
        long jCoerceAtLeast = RangesKt.coerceAtLeast(position, 0L);
        long jCoerceAtLeast2 = RangesKt.coerceAtLeast(duration, 0L);
        Long targetMs = this.dlnaSeek.getTargetMs();
        String quality = (String) this.proxyServer.getQuality().getValue();
        if (quality == null) {
            quality = previous.getQuality();
        }
        mutableStateFlow.setValue(CastPlaybackState.copy$default$6550aa16(previous, null, null, false, phase, jCoerceAtLeast, jCoerceAtLeast2, targetMs, volume, quality, null, 519));
        this._isCasting.setValue(Boolean.valueOf(ACTIVE_PHASES.contains(phase)));
        this._castIsPlaying.setValue(Boolean.valueOf(phase == CastPhase.PLAYING));
        this._castPosition.setValue(Long.valueOf(RangesKt.coerceAtLeast(position, 0L)));
        this._castDuration.setValue(Long.valueOf(RangesKt.coerceAtLeast(duration, 0L)));
        if ((phase != CastPhase.PLAYING && phase != CastPhase.PAUSED) || (castDevice = (CastDevice) this._connectedDevice.getValue()) == null || Intrinsics.areEqual(this._lastDevice.getValue(), castDevice)) {
            return;
        }
        this._lastDevice.setValue(castDevice);
        this.memory.write(castDevice);
    }

    static /* synthetic */ void publishRemote$default$38c9a46d(DesktopCastManager desktopCastManager, CastPhase castPhase, long j, long j2, Float f, int i) {
        CastDevice castDevice;
        if ((i & 2) != 0) {
            j = ((CastPlaybackState) desktopCastManager._playback.getValue()).getPositionMs();
        }
        if ((i & 4) != 0) {
            j2 = ((CastPlaybackState) desktopCastManager._playback.getValue()).getDurationMs();
        }
        if ((i & 8) != 0) {
            f = ((CastPlaybackState) desktopCastManager._playback.getValue()).getVolume();
        }
        long j3 = j;
        long j4 = j2;
        Float f2 = f;
        CastPlaybackState castPlaybackState = (CastPlaybackState) desktopCastManager._playback.getValue();
        MutableStateFlow<CastPlaybackState> mutableStateFlow = desktopCastManager._playback;
        long jCoerceAtLeast = RangesKt.coerceAtLeast(j3, 0L);
        long jCoerceAtLeast2 = RangesKt.coerceAtLeast(j4, 0L);
        Long targetMs = desktopCastManager.dlnaSeek.getTargetMs();
        String quality = (String) desktopCastManager.proxyServer.getQuality().getValue();
        if (quality == null) {
            quality = castPlaybackState.getQuality();
        }
        mutableStateFlow.setValue(CastPlaybackState.copy$default$6550aa16(castPlaybackState, null, null, false, castPhase, jCoerceAtLeast, jCoerceAtLeast2, targetMs, f2, quality, null, 519));
        desktopCastManager._isCasting.setValue(Boolean.valueOf(ACTIVE_PHASES.contains(castPhase)));
        desktopCastManager._castIsPlaying.setValue(Boolean.valueOf(castPhase == CastPhase.PLAYING));
        desktopCastManager._castPosition.setValue(Long.valueOf(RangesKt.coerceAtLeast(j3, 0L)));
        desktopCastManager._castDuration.setValue(Long.valueOf(RangesKt.coerceAtLeast(j4, 0L)));
        if ((castPhase != CastPhase.PLAYING && castPhase != CastPhase.PAUSED) || (castDevice = (CastDevice) desktopCastManager._connectedDevice.getValue()) == null || Intrinsics.areEqual(desktopCastManager._lastDevice.getValue(), castDevice)) {
            return;
        }
        desktopCastManager._lastDevice.setValue(castDevice);
        desktopCastManager.memory.write(castDevice);
    }

    private final void performSeek(DlnaSeekTracker.Request request) {
        this.dlnaSeek.sent(request, System.nanoTime() / 1000000);
        ChromecastClient chromecastClient = this.chromecast;
        if (chromecastClient != null) {
            chromecastClient.seek(request.getTargetMs());
        } else {
            this.dlnaController.seek(request.getTargetMs());
        }
        this.dlnaSeek.completed(request, System.nanoTime() / 1000000);
    }

    private final void startPositionPolling(long generation) {
        stopPositionPolling();
        Ref.LongRef lastResponseAt = new Ref.LongRef();
        lastResponseAt.element = System.nanoTime() / 1000000;
        this.connectionWatchJob = BuildersKt.launch$default(this.mainScope, (CoroutineContext) null, (CoroutineStart) null, new C00811(generation, this, lastResponseAt, null), 3, (Object) null);
        this.pollingJob = BuildersKt.launch$default(this.ioScope, (CoroutineContext) null, (CoroutineStart) null, new C00822(generation, lastResponseAt, null), 3, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bf  */
    @Override // com.darkdeveloper.kawaiianimes.domain.cast.CastManager
    public final void setVolume(float volume) {
        Object prevValue$iv;
        Object nextValue$iv;
        DlnaVolumeSender dlnaVolumeSender;
        DlnaVolumeSender dlnaVolumeSender2;
        if (((CastPlaybackState) this._playback.getValue()).getVolume() != null) {
            if ((Math.abs(volume) <= Float.MAX_VALUE) && ((CastPlaybackState) this._playback.getValue()).getPhase().getCanControl()) {
                float target = RangesKt.coerceIn(volume, 0.0f, 1.0f);
                this.lastVolumeWriteAt = System.nanoTime() / 1000000;
                MutableStateFlow<CastPlaybackState> mutableStateFlow = this._playback;
                do {
                    prevValue$iv = mutableStateFlow.getValue();
                    nextValue$iv = CastPlaybackState.copy$default$6550aa16((CastPlaybackState) prevValue$iv, null, null, false, null, 0L, 0L, null, Float.valueOf(target), null, null, 895);
                } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                long j = this.castGeneration;
                DlnaVolumeSender dlnaVolumeSender3 = this.volumeSender;
                if (dlnaVolumeSender3 == null) {
                    dlnaVolumeSender = this.volumeSender;
                    if (dlnaVolumeSender != null) {
                        dlnaVolumeSender.close();
                    }
                    this.volumeSenderGeneration = j;
                    DlnaVolumeSender dlnaVolumeSender4 = new DlnaVolumeSender(this.mainScope, new C00853(j, null), () -> {
                        return volumeSender$lambda$2(r4, r5);
                    });
                    this.volumeSender = dlnaVolumeSender4;
                    dlnaVolumeSender2 = dlnaVolumeSender4;
                } else {
                    DlnaVolumeSender dlnaVolumeSender5 = (this.volumeSenderGeneration > j ? 1 : (this.volumeSenderGeneration == j ? 0 : -1)) == 0 ? dlnaVolumeSender3 : null;
                    DlnaVolumeSender dlnaVolumeSender6 = dlnaVolumeSender5;
                    if (dlnaVolumeSender5 != null) {
                        dlnaVolumeSender2 = dlnaVolumeSender6;
                    } else {
                        dlnaVolumeSender = this.volumeSender;
                        if (dlnaVolumeSender != null) {
                            dlnaVolumeSender.close();
                        }
                        this.volumeSenderGeneration = j;
                        DlnaVolumeSender dlnaVolumeSender7 = new DlnaVolumeSender(this.mainScope, new C00853(j, null), () -> {
                            return volumeSender$lambda$2(r4, r5);
                        });
                        this.volumeSender = dlnaVolumeSender7;
                        dlnaVolumeSender2 = dlnaVolumeSender7;
                    }
                }
                dlnaVolumeSender2.submit(target);
            }
        }
    }

    public final void setMuted(boolean muted) {
        Object prevValue$iv;
        Object nextValue$iv;
        if (((CastPlaybackState) this._playback.getValue()).getMuted() == null || !((CastPlaybackState) this._playback.getValue()).getPhase().getCanControl()) {
            return;
        }
        long generation = this.castGeneration;
        this.lastVolumeWriteAt = System.nanoTime() / 1000000;
        MutableStateFlow<CastPlaybackState> mutableStateFlow = this._playback;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = CastPlaybackState.copy$default$6550aa16((CastPlaybackState) prevValue$iv, null, null, false, null, 0L, 0L, null, null, null, Boolean.valueOf(muted), 511);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        BuildersKt.launch$default(this.ioScope, (CoroutineContext) null, (CoroutineStart) null, new C00772(generation, muted, null), 3, (Object) null);
    }

    private static final Flow dlnaScanner$lambda$0(DesktopCastManager this$0) {
        List<Inet4Address> listLocalIpv4Addresses = DesktopCastSupportKt.localIpv4Addresses();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLocalIpv4Addresses, 10));
        for (Inet4Address inet4Address : listLocalIpv4Addresses) {
            arrayList.add(new SsdpDiscovery(DesktopCastManager::lanSsdpLocations$lambda$0$0, () -> {
                return lanSsdpLocations$lambda$0$1(r3);
            }, null, 4).locations());
        }
        ArrayList arrayList2 = arrayList;
        Flow[] flowArr = (Flow[]) (arrayList2.isEmpty() ? CollectionsKt.listOf(this$0.ssdpDiscovery.locations()) : arrayList2).toArray(new Flow[0]);
        return FlowKt.merge((Flow[]) Arrays.copyOf(flowArr, flowArr.length));
    }

    private static final Unit volumeSender$lambda$2(long $generation, DesktopCastManager this$0) {
        Object prevValue$iv;
        Object nextValue$iv;
        if ($generation == this$0.castGeneration) {
            this$0.lastVolumeWriteAt = System.nanoTime() / 1000000;
            MutableStateFlow<CastPlaybackState> mutableStateFlow = this$0._playback;
            do {
                prevValue$iv = mutableStateFlow.getValue();
                nextValue$iv = CastPlaybackState.copy$default$6550aa16((CastPlaybackState) prevValue$iv, null, null, false, null, 0L, 0L, null, null, null, null, 895);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
            this$0._error.setValue("Este televisor no permite cambiar el volumen.");
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Flow access$lanMdnsEndpoints(DesktopCastManager $this) {
        List<Inet4Address> listLocalIpv4Addresses = DesktopCastSupportKt.localIpv4Addresses();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLocalIpv4Addresses, 10));
        for (Inet4Address inet4Address : listLocalIpv4Addresses) {
            arrayList.add(new MdnsCastDiscovery(() -> {
                return lanMdnsEndpoints$lambda$0$0(r2);
            }, null, 0L, 0, 14).endpoints());
        }
        ArrayList arrayList2 = arrayList;
        Flow[] flowArr = (Flow[]) (arrayList2.isEmpty() ? CollectionsKt.listOf(new MdnsCastDiscovery(null, null, 0L, 0, 15).endpoints()) : arrayList2).toArray(new Flow[0]);
        return FlowKt.merge((Flow[]) Arrays.copyOf(flowArr, flowArr.length));
    }

    public static final /* synthetic */ void access$startPositionPolling(DesktopCastManager $this, long generation) {
        $this.stopPositionPolling();
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.nanoTime() / 1000000;
        $this.connectionWatchJob = BuildersKt.launch$default($this.mainScope, (CoroutineContext) null, (CoroutineStart) null, new C00811(generation, $this, longRef, null), 3, (Object) null);
        $this.pollingJob = BuildersKt.launch$default($this.ioScope, (CoroutineContext) null, (CoroutineStart) null, $this.new C00822(generation, longRef, null), 3, (Object) null);
    }

    public static final /* synthetic */ String access$chromecastErrorMessage(DesktopCastManager $this, Exception error) {
        switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), ChromecastException.class, SocketTimeoutException.class, ConnectException.class).dynamicInvoker().invoke(error, 0) /* invoke-custom */) {
            case 0:
                String message = error.getMessage();
                return message == null ? "El dispositivo no pudo reproducir el vídeo." : message;
            case 1:
            case 2:
                return "No se pudo conectar con el dispositivo. Comprueba que está encendido y en la misma red.";
            default:
                return "No se pudo reproducir en el dispositivo. Inténtalo de nuevo.";
        }
    }

    public static final /* synthetic */ void access$startChromecastPolling(DesktopCastManager $this, long generation, ChromecastClient client) {
        $this.stopPositionPolling();
        $this.pollingJob = BuildersKt.launch$default($this.ioScope, (CoroutineContext) null, (CoroutineStart) null, new C00781(generation, $this, client, null), 3, (Object) null);
    }

    public static final /* synthetic */ long access$nowMs(DesktopCastManager $this) {
        return System.nanoTime() / 1000000;
    }

    public static final /* synthetic */ void access$performSeek(DesktopCastManager $this, DlnaSeekTracker.Request request) {
        $this.dlnaSeek.sent(request, System.nanoTime() / 1000000);
        ChromecastClient chromecastClient = $this.chromecast;
        if (chromecastClient != null) {
            chromecastClient.seek(request.getTargetMs());
        } else {
            $this.dlnaController.seek(request.getTargetMs());
        }
        $this.dlnaSeek.completed(request, System.nanoTime() / 1000000);
    }
}
