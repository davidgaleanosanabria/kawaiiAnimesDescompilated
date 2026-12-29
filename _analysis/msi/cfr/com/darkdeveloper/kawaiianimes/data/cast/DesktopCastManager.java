/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.DebugProbesKt
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.coroutines.jvm.internal.SuspendFunction
 *  kotlin.io.CloseableKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$BooleanRef
 *  kotlin.jvm.internal.Ref$LongRef
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CancellableContinuation
 *  kotlinx.coroutines.CancellableContinuationImpl
 *  kotlinx.coroutines.CompletableJob
 *  kotlinx.coroutines.CoroutineDispatcher
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.SupervisorKt
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 *  kotlinx.coroutines.sync.Mutex
 *  kotlinx.coroutines.sync.MutexKt
 *  okhttp3.Call
 *  okhttp3.Callback
 *  okhttp3.Request$Builder
 *  okhttp3.Response
 */
package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.cast.CastDeviceMemory;
import com.darkdeveloper.kawaiianimes.data.cast.CastTiming;
import com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient;
import com.darkdeveloper.kawaiianimes.data.cast.ChromecastEndpoint;
import com.darkdeveloper.kawaiianimes.data.cast.ChromecastException;
import com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager;
import com.darkdeveloper.kawaiianimes.data.cast.DesktopCastSupportKt;
import com.darkdeveloper.kawaiianimes.data.cast.DlnaController;
import com.darkdeveloper.kawaiianimes.data.cast.DlnaDescriptionProbe;
import com.darkdeveloper.kawaiianimes.data.cast.DlnaDiscoveryScanner;
import com.darkdeveloper.kawaiianimes.data.cast.DlnaLoadErrorMessageKt;
import com.darkdeveloper.kawaiianimes.data.cast.DlnaSeekTracker;
import com.darkdeveloper.kawaiianimes.data.cast.DlnaVolumeSender;
import com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer;
import com.darkdeveloper.kawaiianimes.data.cast.MdnsCastDiscovery;
import com.darkdeveloper.kawaiianimes.data.cast.PreferencesCastDeviceMemory;
import com.darkdeveloper.kawaiianimes.data.cast.SsdpDiscovery;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDevice;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDevicePreference;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDiscoveryState;
import com.darkdeveloper.kawaiianimes.domain.cast.CastManager;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPhase;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPlaybackState;
import java.io.Closeable;
import java.io.IOException;
import java.lang.invoke.LambdaMetafactory;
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
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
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
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u00a8\u00012\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0004\u00a7\u0001\u00a8\u0001B\u008d\u0001\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b\u0018\u00010\u0007\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\t0\r\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u00a2\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010k\u001a\u0004\u0018\u00010K2\u0006\u0010l\u001a\u00020\tH\u0082@\u00a2\u0006\u0002\u0010mJ\u000e\u0010n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u000e\u0010o\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u0002J\b\u0010p\u001a\u000201H\u0002J5\u0010q\u001a\u00020r2\u0006\u0010s\u001a\u00020t2\b\b\u0002\u0010u\u001a\u0002012\b\b\u0002\u0010v\u001a\u0002012\n\b\u0002\u0010w\u001a\u0004\u0018\u00010xH\u0002\u00a2\u0006\u0002\u0010yJ\b\u0010z\u001a\u00020rH\u0002J\u0010\u0010{\u001a\u00020r2\u0006\u0010|\u001a\u00020\tH\u0002J\b\u0010}\u001a\u00020rH\u0016J\b\u0010~\u001a\u00020rH\u0002J\b\u0010\u007f\u001a\u00020rH\u0016J\u0012\u0010\u0080\u0001\u001a\u00020r2\u0007\u0010\u0081\u0001\u001a\u00020*H\u0016J\t\u0010\u0082\u0001\u001a\u00020rH\u0016JL\u0010\u0083\u0001\u001a\u00020r2\u0007\u0010\u0084\u0001\u001a\u00020\t2\u0014\u0010\u0085\u0001\u001a\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020\t2\u0007\u0010\u0088\u0001\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u0002012\u0007\u0010\u008a\u0001\u001a\u00020\tH\u0016J4\u0010\u008b\u0001\u001a\u00020r2\u0007\u0010\u0081\u0001\u001a\u00020K2\u0007\u0010\u008c\u0001\u001a\u00020\t2\u0007\u0010\u0087\u0001\u001a\u00020\t2\u0007\u0010\u008d\u0001\u001a\u000201H\u0082@\u00a2\u0006\u0003\u0010\u008e\u0001J=\u0010\u008f\u0001\u001a\u00020r2\u0007\u0010\u0090\u0001\u001a\u00020\u000b2\u0007\u0010\u008c\u0001\u001a\u00020\t2\u0007\u0010\u0087\u0001\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u0002012\u0007\u0010\u008d\u0001\u001a\u000201H\u0082@\u00a2\u0006\u0003\u0010\u0091\u0001J\u0017\u0010\u0092\u0001\u001a\u00020\t2\f\u0010!\u001a\b0\u0093\u0001j\u0003`\u0094\u0001H\u0002J\u001b\u0010\u0095\u0001\u001a\u00020r2\u0007\u0010\u008d\u0001\u001a\u0002012\u0007\u0010\u0096\u0001\u001a\u00020\u000fH\u0002J\t\u0010\u0097\u0001\u001a\u00020rH\u0016J\t\u0010\u0098\u0001\u001a\u00020rH\u0016J\t\u0010\u0099\u0001\u001a\u00020rH\u0016J\u0012\u0010\u009a\u0001\u001a\u00020r2\u0007\u0010\u0089\u0001\u001a\u000201H\u0016J\u0012\u0010\u009b\u0001\u001a\u00020r2\u0007\u0010\u009c\u0001\u001a\u00020`H\u0002J$\u0010\u009d\u0001\u001a\u00020r2\u0019\u0010\u009e\u0001\u001a\u0014\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020&0\r\u00a2\u0006\u0003\b\u009f\u0001H\u0002J\u0012\u0010\u00a0\u0001\u001a\u00020r2\u0007\u0010\u008d\u0001\u001a\u000201H\u0002J\u0011\u0010\u00a1\u0001\u001a\u00020r2\u0006\u0010w\u001a\u00020xH\u0016J\b\u0010h\u001a\u00020iH\u0002J\u0010\u0010\u00a2\u0001\u001a\u00020r2\u0007\u0010\u00a3\u0001\u001a\u00020&J\u0012\u0010\u00a4\u0001\u001a\u00020r2\u0007\u0010\u008a\u0001\u001a\u00020\tH\u0016J\t\u0010\u00a5\u0001\u001a\u00020rH\u0002J\t\u0010\u00a6\u0001\u001a\u00020rH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b\u0018\u00010\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\t0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\"X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020&0 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\"X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u001a\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0\"X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010$R\u0016\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\"X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010$R\u0014\u00100\u001a\b\u0012\u0004\u0012\u0002010 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002010\"X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010$R\u0014\u00104\u001a\b\u0012\u0004\u0012\u0002010 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u00105\u001a\b\u0012\u0004\u0012\u0002010\"X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010$R\u0014\u00107\u001a\b\u0012\u0004\u0012\u00020&0 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020&0\"X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010$R\u0014\u0010:\u001a\b\u0012\u0004\u0012\u00020;0 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\"X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010$R\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020?0 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\"X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010$R\u0016\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\"X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bD\u0010$R\u000e\u0010E\u001a\u00020FX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020HX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010I\u001a\b\u0012\u0004\u0012\u00020K0JX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020MX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020OX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020QX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020K0SX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0SX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010U\u001a\u0004\u0018\u00010KX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010V\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010W\u001a\u0004\u0018\u00010\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010Y\u001a\u0004\u0018\u00010ZX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020&X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u000201X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u000201X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020&X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010_\u001a\u0004\u0018\u00010`X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u000201X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010b\u001a\u0004\u0018\u00010ZX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010c\u001a\u0004\u0018\u00010ZX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010d\u001a\u0004\u0018\u00010ZX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010e\u001a\u0004\u0018\u00010ZX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010f\u001a\u0004\u0018\u00010ZX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010g\u001a\u0004\u0018\u00010ZX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010h\u001a\u0004\u0018\u00010iX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u000201X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\u000e\b\u00aa\u0001\u0012\t\b\u00ab\u0001\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u00a9\u0001"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager;", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastManager;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "proxyServer", "Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer;", "dlnaLocations", "Lkotlin/Function0;", "Lkotlinx/coroutines/flow/Flow;", "", "chromecastEndpoints", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastEndpoint;", "chromecastFactory", "Lkotlin/Function1;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient;", "memory", "Lcom/darkdeveloper/kawaiianimes/data/cast/CastDeviceMemory;", "localAddressFor", "mainDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "timing", "Lcom/darkdeveloper/kawaiianimes/data/cast/CastTiming;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/darkdeveloper/kawaiianimes/data/cast/CastDeviceMemory;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/darkdeveloper/kawaiianimes/data/cast/CastTiming;)V", "log", "Lco/touchlab/kermit/Logger;", "managerJob", "Lkotlinx/coroutines/CompletableJob;", "mainScope", "ioScope", "_error", "Lkotlinx/coroutines/flow/MutableStateFlow;", "error", "Lkotlinx/coroutines/flow/StateFlow;", "getError", "()Lkotlinx/coroutines/flow/StateFlow;", "_isCasting", "", "isCasting", "_availableDevices", "", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "availableDevices", "getAvailableDevices", "_connectedDevice", "connectedDevice", "getConnectedDevice", "_castPosition", "", "castPosition", "getCastPosition", "_castDuration", "castDuration", "getCastDuration", "_castIsPlaying", "castIsPlaying", "getCastIsPlaying", "_playback", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "playback", "getPlayback", "_discovery", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDiscoveryState;", "discovery", "getDiscovery", "_lastDevice", "lastDevice", "getLastDevice", "dlnaDescriptionProbe", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaDescriptionProbe;", "ssdpDiscovery", "Lcom/darkdeveloper/kawaiianimes/data/cast/SsdpDiscovery;", "dlnaScanner", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaDiscoveryScanner;", "Lcom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$DlnaDevice;", "dlnaController", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaController;", "dlnaCommands", "Lkotlinx/coroutines/sync/Mutex;", "dlnaSeek", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker;", "discoveredDevices", "Ljava/util/concurrent/ConcurrentHashMap;", "chromecastDevices", "selectedDevice", "selectedChromecast", "chromecast", "activeChromecastEndpoint", "chromecastDiscoveryJob", "Lkotlinx/coroutines/Job;", "closed", "castGeneration", "discoveryGeneration", "userPaused", "pendingResume", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker$Request;", "lastVolumeWriteAt", "castJob", "loadTimeoutJob", "pollingJob", "connectionWatchJob", "discoveryTimeoutJob", "stopJob", "volumeSender", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaVolumeSender;", "volumeSenderGeneration", "probeDevice", "location", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lanSsdpLocations", "lanMdnsEndpoints", "nowMs", "publishRemote", "", "phase", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPhase;", "position", "duration", "volume", "", "(Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPhase;JJLjava/lang/Float;)V", "rememberDevice", "failCast", "message", "startDiscovery", "updateDevices", "stopDiscovery", "connectToDevice", "device", "disconnect", "castMedia", "streamUrl", "headers", "", "title", "poster", "positionMs", "mediaKey", "castToDlna", "proxyUrl", "generation", "(Lcom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$DlnaDevice;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "castToChromecast", "endpoint", "(Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastEndpoint;Ljava/lang/String;Ljava/lang/String;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chromecastErrorMessage", "Ljava/lang/Exception;", "Lkotlin/Exception;", "startChromecastPolling", "client", "play", "pause", "stop", "seekTo", "performSeek", "request", "dlnaCommand", "action", "Lkotlin/ExtensionFunctionType;", "startPositionPolling", "setVolume", "setMuted", "muted", "prepareEpisodeChange", "stopPositionPolling", "close", "DlnaDevice", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 7 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 8 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,766:1\n133#2,2:767\n135#2:778\n133#2,2:779\n135#2:790\n133#2,2:804\n135#2:815\n71#2,2:824\n73#2:835\n133#2,2:846\n135#2:857\n164#2,2:873\n166#2:884\n31#3,9:769\n31#3,9:781\n31#3,9:806\n31#3,9:826\n31#3,9:848\n31#3,9:875\n1745#4:791\n1820#4,3:792\n1745#4:798\n1820#4,3:799\n1745#4:816\n1820#4,3:817\n1745#4:820\n1820#4,3:821\n1#5:795\n37#6,2:796\n37#6,2:802\n117#7,10:836\n230#8,5:858\n230#8,5:863\n230#8,5:868\n230#8,5:885\n230#8,5:890\n*S KotlinDebug\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager\n*L\n127#1:767,2\n127#1:778\n143#1:779,2\n143#1:790\n207#1:804,2\n207#1:815\n288#1:824,2\n288#1:835\n405#1:846,2\n405#1:857\n244#1:873,2\n244#1:884\n127#1:769,9\n143#1:781,9\n207#1:806,9\n288#1:826,9\n405#1:848,9\n244#1:875,9\n148#1:791\n148#1:792,3\n154#1:798\n154#1:799,3\n251#1:816\n251#1:817,3\n261#1:820\n261#1:821,3\n150#1:796,2\n156#1:802,2\n367#1:836,10\n540#1:858,5\n668#1:863,5\n700#1:868,5\n245#1:885,5\n689#1:890,5\n*E\n"})
public final class DesktopCastManager
implements CastManager,
AutoCloseable {
    private static final Companion Companion = new Companion(0);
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
    @JvmField
    public static final int $stable = 8;
    @Deprecated
    private static String HLS_MIME = "application/vnd.apple.mpegurl";
    @Deprecated
    private static String CHROMECAST_HLS_MIME = "application/x-mpegURL";
    private static final Set<CastPhase> ACTIVE_PHASES;
    private static final Set<String> LIVE_STATES;
    private static final Set<String> IDLE_STATES;

    /*
     * WARNING - void declaration
     */
    private DesktopCastManager(HlsProxyServer proxyServer, Function0<? extends Flow<String>> dlnaLocations, Function0<? extends Flow<ChromecastEndpoint>> chromecastEndpoints, Function1<? super CoroutineScope, ChromecastClient> chromecastFactory, CastDeviceMemory memory, Function1<? super String, String> localAddressFor, CoroutineDispatcher mainDispatcher, CastTiming timing) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)proxyServer, (String)"proxyServer");
        Intrinsics.checkNotNullParameter(chromecastFactory, (String)"chromecastFactory");
        Intrinsics.checkNotNullParameter((Object)memory, (String)"memory");
        Intrinsics.checkNotNullParameter(localAddressFor, (String)"localAddressFor");
        Intrinsics.checkNotNullParameter((Object)mainDispatcher, (String)"mainDispatcher");
        Intrinsics.checkNotNullParameter((Object)timing, (String)"timing");
        this.proxyServer = var1_1;
        this.dlnaLocations = var2_2;
        this.chromecastEndpoints = var3_3;
        this.chromecastFactory = chromecastFactory;
        this.memory = memory;
        this.localAddressFor = localAddressFor;
        this.mainDispatcher = mainDispatcher;
        this.timing = timing;
        this.log = Logger.Companion.withTag("DesktopCastManager");
        this.managerJob = SupervisorKt.SupervisorJob$default(null, (int)1, null);
        this.mainScope = CoroutineScopeKt.CoroutineScope((CoroutineContext)this.managerJob.plus((CoroutineContext)this.mainDispatcher));
        this.ioScope = CoroutineScopeKt.CoroutineScope((CoroutineContext)this.managerJob.plus((CoroutineContext)Dispatchers.getIO()));
        this._error = StateFlowKt.MutableStateFlow(null);
        this.error = FlowKt.asStateFlow(this._error);
        this._isCasting = StateFlowKt.MutableStateFlow((Object)Boolean.FALSE);
        this.isCasting = FlowKt.asStateFlow(this._isCasting);
        this._availableDevices = StateFlowKt.MutableStateFlow((Object)CollectionsKt.emptyList());
        this.availableDevices = FlowKt.asStateFlow(this._availableDevices);
        this._connectedDevice = StateFlowKt.MutableStateFlow(null);
        this.connectedDevice = FlowKt.asStateFlow(this._connectedDevice);
        this._castPosition = StateFlowKt.MutableStateFlow((Object)0L);
        this.castPosition = FlowKt.asStateFlow(this._castPosition);
        this._castDuration = StateFlowKt.MutableStateFlow((Object)0L);
        this.castDuration = FlowKt.asStateFlow(this._castDuration);
        this._castIsPlaying = StateFlowKt.MutableStateFlow((Object)Boolean.FALSE);
        this.castIsPlaying = FlowKt.asStateFlow(this._castIsPlaying);
        this._playback = StateFlowKt.MutableStateFlow((Object)new CastPlaybackState(null, null, false, null, 0L, 0L, null, null, null, null, 1023));
        this.playback = FlowKt.asStateFlow(this._playback);
        this._discovery = StateFlowKt.MutableStateFlow((Object)new CastDiscoveryState(false, false, null, null, 15));
        this.discovery = FlowKt.asStateFlow(this._discovery);
        this._lastDevice = StateFlowKt.MutableStateFlow((Object)this.memory.read());
        this.lastDevice = FlowKt.asStateFlow(this._lastDevice);
        this.dlnaDescriptionProbe = new DlnaDescriptionProbe();
        this.ssdpDiscovery = new SsdpDiscovery(DesktopCastManager::ssdpDiscovery$lambda$0, null, null, 6);
        CoroutineScope coroutineScope = CoroutineScopeKt.CoroutineScope((CoroutineContext)this.managerJob.plus((CoroutineContext)Dispatchers.getIO()));
        Function0 function0 = this.dlnaLocations;
        if (function0 == null) {
            function0 = () -> DesktopCastManager.dlnaScanner$lambda$0(this);
        }
        this.dlnaScanner = new DlnaDiscoveryScanner(coroutineScope, function0, (Function2)new SuspendFunction(this){
            {
                void var1_1;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(String p0, Continuation<? super DlnaDevice> $completion) {
                void var2_2;
                void var1_1;
                return DesktopCastManager.access$probeDevice((DesktopCastManager)((CallableReference)this).receiver, (String)var1_1, (Continuation)var2_2);
            }
        }, 0L, 8);
        this.dlnaController = new DlnaController();
        this.dlnaCommands = MutexKt.Mutex$default((boolean)false, (int)1, null);
        this.dlnaSeek = new DlnaSeekTracker();
        this.discoveredDevices = new ConcurrentHashMap();
        this.chromecastDevices = new ConcurrentHashMap();
        this.volumeSenderGeneration = -1L;
    }

    public /* synthetic */ DesktopCastManager(HlsProxyServer hlsProxyServer, Function0 function0, Function0 function02, Function1 function1, CastDeviceMemory castDeviceMemory, Function1 function12, CoroutineDispatcher coroutineDispatcher, CastTiming castTiming, int n) {
        function1 = DesktopCastManager::_init_$lambda$0;
        castDeviceMemory = new PreferencesCastDeviceMemory(null, 1);
        function12 = 2.INSTANCE;
        coroutineDispatcher = (CoroutineDispatcher)Dispatchers.getMain();
        castTiming = new CastTiming(0L, 0L, 0L, 0L, 0L, 0L, 63);
        this(hlsProxyServer, null, null, (Function1<? super CoroutineScope, ChromecastClient>)function1, castDeviceMemory, (Function1<? super String, String>)function12, coroutineDispatcher, castTiming);
    }

    @Override
    public final StateFlow<String> getError() {
        return this.error;
    }

    @Override
    public final StateFlow<Boolean> isCasting() {
        return this.isCasting;
    }

    @Override
    public final StateFlow<List<CastDevice>> getAvailableDevices() {
        return this.availableDevices;
    }

    @Override
    public final StateFlow<CastDevice> getConnectedDevice() {
        return this.connectedDevice;
    }

    @Override
    public final StateFlow<Long> getCastPosition() {
        return this.castPosition;
    }

    @Override
    public final StateFlow<Long> getCastDuration() {
        return this.castDuration;
    }

    @Override
    public final StateFlow<Boolean> getCastIsPlaying() {
        return this.castIsPlaying;
    }

    @Override
    public final StateFlow<CastPlaybackState> getPlayback() {
        return this.playback;
    }

    @Override
    public final StateFlow<CastDiscoveryState> getDiscovery() {
        return this.discovery;
    }

    @Override
    public final StateFlow<CastDevice> getLastDevice() {
        return this.lastDevice;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object probeDevice(String location, Continuation<? super DlnaDevice> $completion) {
        if (!($completion instanceof probeDevice.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation /* !! */  = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ DesktopCastManager this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return DesktopCastManager.access$probeDevice(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation /* !! */ .result;
        var4_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation /* !! */ .label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation /* !! */ .L$0 = location;
                $continuation /* !! */ .label = 1;
                var5_6 = $continuation /* !! */ ;
                $continuation /* !! */  = location;
                $result = this.dlnaDescriptionProbe;
                v0 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super DlnaController>, Object>((DlnaDescriptionProbe)$result, (String)$continuation /* !! */ , null){
                    private DlnaDescriptionProbe L$0$5f790d9c;
                    private Object L$1;
                    private int label;
                    private /* synthetic */ DlnaDescriptionProbe this$0;
                    private /* synthetic */ String $location;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$location = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                var2_3 = this.this$0;
                                var3_4 = this.$location;
                                this.L$0$5f790d9c = var2_3;
                                this.L$1 = var3_4;
                                this.label = 1;
                                uCont$iv = (Continuation)this;
                                cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted((Continuation)uCont$iv), 1);
                                cancellable$iv.initCancellability();
                                continuation = (CancellableContinuation)cancellable$iv;
                                call = DlnaDescriptionProbe.access$getClient$p((DlnaDescriptionProbe)var2_3).newCall(new Request.Builder().url(var3_4).build());
                                continuation.invokeOnCancellation((Function1)new Function1<Throwable, Unit>(call){
                                    private /* synthetic */ Call $call;
                                    {
                                        void var1_1;
                                        this.$call = var1_1;
                                    }

                                    private void invoke$786b7c60() {
                                        this.$call.cancel();
                                    }
                                });
                                var2_3.enqueue(new Callback((CancellableContinuation<? super String>)continuation){
                                    private /* synthetic */ CancellableContinuation<String> $continuation;
                                    {
                                        void var1_1;
                                        this.$continuation = var1_1;
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    public final void onFailure(Call call, IOException e) {
                                        Intrinsics.checkNotNullParameter((Object)call, (String)"call");
                                        Intrinsics.checkNotNullParameter((Object)e, (String)"e");
                                        if (!this.$continuation.isCancelled()) {
                                            void var2_2;
                                            ((Continuation)this.$continuation).resumeWith(Result.constructor-impl((Object)ResultKt.createFailure((Throwable)((Throwable)var2_2))));
                                        }
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    public final void onResponse(Call call, Response response2) {
                                        Intrinsics.checkNotNullParameter((Object)call, (String)"call");
                                        Intrinsics.checkNotNullParameter((Object)response2, (String)"response");
                                        try {
                                            String string2;
                                            Throwable throwable;
                                            call = (Closeable)((Object)throwable);
                                            throwable = null;
                                            try {
                                                Response it = (Response)call;
                                                if (!it.isSuccessful()) {
                                                    throw new IOException("HTTP " + it.code());
                                                }
                                                string2 = string2.body().string();
                                            }
                                            catch (Throwable throwable2) {
                                                try {
                                                    Throwable throwable3 = throwable2;
                                                    throwable = throwable2;
                                                    throw throwable3;
                                                }
                                                catch (Throwable throwable4) {
                                                    CloseableKt.closeFinally((Closeable)call, (Throwable)throwable);
                                                    throw throwable4;
                                                }
                                            }
                                            CloseableKt.closeFinally((Closeable)call, null);
                                            String body = string2;
                                            ((Continuation)this.$continuation).resumeWith(Result.constructor-impl((Object)body));
                                            return;
                                        }
                                        catch (Exception e) {
                                            if (!this.$continuation.isCancelled()) {
                                                void var1_2;
                                                ((Continuation)this.$continuation).resumeWith(Result.constructor-impl((Object)ResultKt.createFailure((Throwable)((Throwable)var1_2))));
                                            }
                                            return;
                                        }
                                    }
                                });
                                v0 = cancellable$iv.getResult();
                                if (v0 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    DebugProbesKt.probeCoroutineSuspended((Continuation)((Continuation)this));
                                }
                                v1 = v0;
                                if (v0 == var5_2) {
                                    return var5_2;
                                }
                                ** GOTO lbl30
                            }
                            case 1: {
                                (String)this.L$1;
                                ResultKt.throwOnFailure((Object)cancellable$iv);
                                v1 = cancellable$iv;
lbl30:
                                // 2 sources

                                xml = (String)v1;
                                var2_3 = new DlnaController();
                                var3_4 = this.$location;
                                var4_5 = var2_3;
                                var4_5.connectDescription$KawaiiAnimesKMP_composeApp(var3_4, (String)var1_1);
                                return var2_3;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var2_2;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(CoroutineScope p1, Continuation<? super DlnaController> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)var5_6);
                ** if (v0 != var4_5) goto lbl21
lbl20:
                // 1 sources

                return var4_5;
lbl21:
                // 1 sources

                ** GOTO lbl27
            }
            case 1: {
                location = (String)$continuation /* !! */ .L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl27:
                    // 2 sources

                    if ((description = (DlnaController)v0).getLastError() != null) {
                        $this$iv = this.log;
                        $this$iv.getTag();
                        $this$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Warn;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "Descripci\u00f3n DLNA inv\u00e1lida " + location + ": " + description.getLastError();
                        }
                        v1 = null;
                    } else if (description.getHasAvTransport$KawaiiAnimesKMP_composeApp()) {
                        v2 = description.getDeviceName();
                        if (v2 == null && (v2 = description.getStableId()) == null) {
                            v2 = "TV DLNA";
                        }
                        if ((v3 = description.getStableId()) == null) {
                            v3 = location;
                        }
                        v1 = new DlnaDevice(location, v2, location, v3, description.getManufacturer(), description.getModel());
                    } else {
                        v1 = null;
                    }
                    description = v1;
                }
                catch (CancellationException v4) {
                    this_$iv$iv = v4;
                    throw v4;
                }
                catch (Exception error) {
                    description = this.log;
                    (Throwable)var3_4;
                    $this$iv.getTag();
                    severity$iv$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Warn;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var2_2) <= 0) {
                        "No se pudo verificar la descripci\u00f3n DLNA: " + (String)var1_1;
                    }
                    var2_2 = null;
                }
                return var2_2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final Flow<String> lanSsdpLocations() {
        Flow[] flowArray;
        Iterable $this$map$iv = DesktopCastSupportKt.localIpv4Addresses();
        Object object = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        object = object.iterator();
        while (object.hasNext()) {
            void var3_3;
            Object item$iv$iv = object.next();
            item$iv$iv = (Inet4Address)item$iv$iv;
            Collection collection = destination$iv$iv;
            collection.add(new SsdpDiscovery(DesktopCastManager::lanSsdpLocations$lambda$0$0, () -> DesktopCastManager.lanSsdpLocations$lambda$0$1((Inet4Address)var3_3), null, 4).locations());
        }
        flowArray = (flowArray = (Flow[])((List)flowArray)).isEmpty() ? CollectionsKt.listOf(this.ssdpDiscovery.locations()) : flowArray;
        object = flowArray;
        flowArray = flowArray.toArray(new Flow[0]);
        return FlowKt.merge((Flow[])Arrays.copyOf(flowArray, flowArray.length));
    }

    /*
     * WARNING - void declaration
     */
    private static Flow<ChromecastEndpoint> lanMdnsEndpoints() {
        Flow[] flowArray;
        Iterable $this$map$iv = DesktopCastSupportKt.localIpv4Addresses();
        Object object = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        object = object.iterator();
        while (object.hasNext()) {
            void var2_2;
            Object item$iv$iv = object.next();
            Inet4Address address = (Inet4Address)item$iv$iv;
            Collection collection = destination$iv$iv;
            collection.add(new MdnsCastDiscovery(() -> DesktopCastManager.lanMdnsEndpoints$lambda$0$0((Inet4Address)var2_2), null, 0L, 0, 14).endpoints());
        }
        flowArray = (flowArray = (Flow[])((List)flowArray)).isEmpty() ? CollectionsKt.listOf(new MdnsCastDiscovery(null, null, 0L, 0, 15).endpoints()) : flowArray;
        object = flowArray;
        flowArray = flowArray.toArray(new Flow[0]);
        return FlowKt.merge((Flow[])Arrays.copyOf(flowArray, flowArray.length));
    }

    private static long nowMs() {
        return System.nanoTime() / 1000000L;
    }

    /*
     * WARNING - void declaration
     */
    private final void publishRemote(CastPhase phase, long position, long duration, Float volume) {
        DesktopCastManager desktopCastManager;
        void var2_2;
        CastPlaybackState previous = (CastPlaybackState)this._playback.getValue();
        long l = RangesKt.coerceAtLeast((long)position, (long)0L);
        long l2 = RangesKt.coerceAtLeast((long)duration, (long)0L);
        Long l3 = this.dlnaSeek.getTargetMs();
        String string2 = (String)this.proxyServer.getQuality().getValue();
        if (string2 == null) {
            string2 = previous.getQuality();
        }
        this._playback.setValue((Object)CastPlaybackState.copy$default$6550aa16(previous, null, null, false, phase, l, l2, l3, volume, string2, null, 519));
        this._isCasting.setValue((Object)ACTIVE_PHASES.contains((Object)phase));
        this._castIsPlaying.setValue((Object)(phase == CastPhase.PLAYING ? 1 : 0));
        this._castPosition.setValue((Object)RangesKt.coerceAtLeast((long)var2_2, (long)0L));
        this._castDuration.setValue((Object)RangesKt.coerceAtLeast((long)duration, (long)0L));
        if (phase == CastPhase.PLAYING || desktopCastManager == CastPhase.PAUSED) {
            desktopCastManager = this;
            CastDevice castDevice = (CastDevice)desktopCastManager._connectedDevice.getValue();
            if (castDevice == null) {
                return;
            }
            CastDevice castDevice2 = castDevice;
            if (!Intrinsics.areEqual((Object)desktopCastManager._lastDevice.getValue(), (Object)castDevice2)) {
                desktopCastManager._lastDevice.setValue((Object)castDevice2);
                desktopCastManager.memory.write(castDevice2);
            }
        }
    }

    static /* synthetic */ void publishRemote$default$38c9a46d(DesktopCastManager desktopCastManager, CastPhase object, long l, long l2, Float f, int n) {
        if ((n & 2) != 0) {
            l = ((CastPlaybackState)desktopCastManager._playback.getValue()).getPositionMs();
        }
        if ((n & 4) != 0) {
            l2 = ((CastPlaybackState)desktopCastManager._playback.getValue()).getDurationMs();
        }
        if ((n & 8) != 0) {
            f = ((CastPlaybackState)desktopCastManager._playback.getValue()).getVolume();
        }
        Float f2 = f;
        long l3 = l2;
        long l4 = l;
        CastPlaybackState castPlaybackState = (CastPlaybackState)desktopCastManager._playback.getValue();
        MutableStateFlow<CastPlaybackState> mutableStateFlow = desktopCastManager._playback;
        long l5 = RangesKt.coerceAtLeast((long)l4, (long)0L);
        long l6 = RangesKt.coerceAtLeast((long)l3, (long)0L);
        Long l7 = desktopCastManager.dlnaSeek.getTargetMs();
        String string2 = (String)desktopCastManager.proxyServer.getQuality().getValue();
        if (string2 == null) {
            string2 = castPlaybackState.getQuality();
        }
        mutableStateFlow.setValue((Object)CastPlaybackState.copy$default$6550aa16(castPlaybackState, null, null, false, object, l5, l6, l7, f2, string2, null, 519));
        desktopCastManager._isCasting.setValue((Object)ACTIVE_PHASES.contains(object));
        desktopCastManager._castIsPlaying.setValue((Object)(object == CastPhase.PLAYING ? 1 : 0));
        desktopCastManager._castPosition.setValue((Object)RangesKt.coerceAtLeast((long)l4, (long)0L));
        desktopCastManager._castDuration.setValue((Object)RangesKt.coerceAtLeast((long)l3, (long)0L));
        if (object == CastPhase.PLAYING || object == CastPhase.PAUSED) {
            CastDevice castDevice = (CastDevice)desktopCastManager._connectedDevice.getValue();
            if (castDevice == null) {
                return;
            }
            object = castDevice;
            if (!Intrinsics.areEqual((Object)desktopCastManager._lastDevice.getValue(), (Object)object)) {
                desktopCastManager._lastDevice.setValue(object);
                desktopCastManager.memory.write((CastDevice)object);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void rememberDevice() {
        void var1_1;
        CastDevice castDevice = (CastDevice)this._connectedDevice.getValue();
        if (castDevice == null) {
            return;
        }
        CastDevice device = castDevice;
        if (Intrinsics.areEqual((Object)this._lastDevice.getValue(), (Object)device)) {
            return;
        }
        this._lastDevice.setValue((Object)device);
        this.memory.write((CastDevice)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private final void failCast(String message) {
        void var2_3;
        void var1_1;
        void var3_4;
        long l = this.castGeneration;
        this.castGeneration = l + 1L;
        Job job2 = this.castJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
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
        Function0<Unit> cancelPending = this.dlnaController.pendingCancellation();
        BuildersKt.launch$default((CoroutineScope)this.ioScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(cancelPending, null){
            private int label;
            private /* synthetic */ Function0<Unit> $cancelPending;
            {
                void var2_2;
                void var1_1;
                this.$cancelPending = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                this.$cancelPending.invoke();
                return Unit.INSTANCE;
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        Job job3 = this.loadTimeoutJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        this.stopPositionPolling();
        this.proxyServer.cancelActiveStream();
        this._isCasting.setValue((Object)Boolean.FALSE);
        this._castIsPlaying.setValue((Object)Boolean.FALSE);
        this._error.setValue((Object)message);
        DesktopCastManager.publishRemote$default$38c9a46d(this, CastPhase.FAILED, 0L, 0L, null, 14);
        Logger $this$iv = this.log;
        $this$iv.getTag();
        message = (BaseLogger)var3_4;
        Severity severity$iv$iv = Severity.Warn;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_3);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void startDiscovery() {
        void var1_1;
        if (this.closed) {
            return;
        }
        this._error.setValue(null);
        ++this.discoveryGeneration;
        long generation = this.discoveryGeneration;
        this._discovery.setValue((Object)new CastDiscoveryState(true, false, null, null, 14));
        this.discoveredDevices.clear();
        this.chromecastDevices.clear();
        this.updateDevices();
        Job job2 = this.discoveryTimeoutJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.discoveryTimeoutJob = BuildersKt.launch$default((CoroutineScope)this.mainScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, generation, null){
            private int label;
            private /* synthetic */ DesktopCastManager this$0;
            private /* synthetic */ long $generation;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$generation = var2_2;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (DelayKt.delay((long)DesktopCastManager.access$getTiming$p(this.this$0).getDiscoveryWindowMs(), (Continuation)((Continuation)this)) == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl11
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
lbl11:
                        // 2 sources

                        if (this.$generation == DesktopCastManager.access$getDiscoveryGeneration$p(this.this$0)) {
                            $this$update$iv = DesktopCastManager.access$get_discovery$p(this.this$0);
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                var3_3 = (CastDiscoveryState)prevValue$iv;
                                nextValue$iv = CastDiscoveryState.copy$default$367c8d68(var3_3, false, true, null, null, 12);
                            } while (!$this$update$iv.compareAndSet(var2_2, (Object)var3_3));
                        }
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        Job job3 = this.chromecastDiscoveryJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        this.chromecastDiscoveryJob = BuildersKt.launch$default((CoroutineScope)this.ioScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, generation, null){
            private int label;
            private /* synthetic */ DesktopCastManager this$0;
            private /* synthetic */ long $generation;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$generation = var2_2;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        Function0 function0 = DesktopCastManager.access$getChromecastEndpoints$p(this.this$0);
                        if (function0 == null) {
                            function0 = (Function0)new Function0<Flow<? extends ChromecastEndpoint>>(this.this$0){
                                {
                                    super(0, (Object)var1_1, DesktopCastManager.class, "lanMdnsEndpoints", "lanMdnsEndpoints()Lkotlinx/coroutines/flow/Flow;", 0);
                                    void var1_1;
                                }

                                private Flow<ChromecastEndpoint> invoke() {
                                    return DesktopCastManager.access$lanMdnsEndpoints((DesktopCastManager)((CallableReference)this).receiver);
                                }
                            };
                        }
                        this.label = 1;
                        if (FlowKt.catch((Flow)((Flow)function0.invoke()), (Function3)((Function3)new Function3<FlowCollector<? super ChromecastEndpoint>, Throwable, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ DesktopCastManager this$0;
                            {
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                super(3, (Continuation)var2_2);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void var2_2;
                                void var1_1;
                                Throwable cfr_ignored_0 = (Throwable)this.L$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)$result);
                                Logger $this$iv = DesktopCastManager.access$getLog$p(this.this$0);
                                $this$iv.getTag();
                                $this$iv = (BaseLogger)$this$iv;
                                Severity severity$iv$iv = Severity.Warn;
                                var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke$65189443(Throwable p2, Continuation<? super Unit> p3) {
                                void var1_1;
                                var var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return var2_2.invokeSuspend(Unit.INSTANCE);
                            }
                        })).collect(new FlowCollector(this.this$0, this.$generation){
                            private /* synthetic */ DesktopCastManager this$0;
                            private /* synthetic */ long $generation;
                            {
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                this.$generation = var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object emit(ChromecastEndpoint endpoint, Continuation<? super Unit> $completion) {
                                void var2_2;
                                void var1_1;
                                Object object = BuildersKt.withContext((CoroutineContext)((CoroutineContext)DesktopCastManager.access$getMainDispatcher$p(this.this$0)), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$generation, this.this$0, (ChromecastEndpoint)var1_1, null){
                                    private int label;
                                    private /* synthetic */ long $generation;
                                    private /* synthetic */ DesktopCastManager this$0;
                                    private /* synthetic */ ChromecastEndpoint $endpoint;
                                    {
                                        void var3_2;
                                        void var1_1;
                                        this.$generation = var1_1;
                                        this.this$0 = var3_2;
                                        this.$endpoint = $endpoint;
                                        super(2, $completion);
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    public final Object invokeSuspend(Object $result) {
                                        void var1_1;
                                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        if (this.$generation != DesktopCastManager.access$getDiscoveryGeneration$p(this.this$0)) {
                                            return Unit.INSTANCE;
                                        }
                                        ((Map)DesktopCastManager.access$getChromecastDevices$p(this.this$0)).put(this.$endpoint.getId(), this.$endpoint);
                                        DesktopCastManager.access$updateDevices(this.this$0);
                                        return Unit.INSTANCE;
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                        void var2_2;
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                        void var2_2;
                                        void var1_1;
                                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                    }
                                }), (Continuation)var2_2);
                                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    return object;
                                }
                                return Unit.INSTANCE;
                            }
                        }, (Continuation)this) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        this.dlnaScanner.start((Function2<String, DlnaDevice, Unit>)((Function2)(arg_0, arg_1) -> DesktopCastManager.startDiscovery$lambda$0(this, (long)var1_1, arg_0, arg_1)), (Function1<Exception, Unit>)((Function1)arg_0 -> DesktopCastManager.startDiscovery$lambda$1(this, arg_0)));
    }

    /*
     * WARNING - void declaration
     */
    private final void updateDevices() {
        void var1_1;
        DlnaDevice $this$mapTo$iv$iv;
        Collection collection;
        Object object;
        void $this$mapTo$iv$iv2;
        Object $this$map$iv;
        Collection<ChromecastEndpoint> collection2 = this.chromecastDevices.values();
        Intrinsics.checkNotNullExpressionValue(collection2, (String)"<get-values>(...)");
        Object object2 = $this$map$iv = (Iterable)collection2;
        Object destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        for (Object item$iv$iv : $this$mapTo$iv$iv2) {
            void endpoint;
            object = (ChromecastEndpoint)object2;
            collection = destination$iv$iv;
            collection.add(new CastDevice(endpoint.getId(), endpoint.getName(), CastDevice.DeviceType.CHROMECAST, null, endpoint.getModel(), endpoint.getHost(), endpoint.getId(), 8));
        }
        $this$map$iv = (List)destination$iv$iv;
        Collection collection3 = (Collection)$this$map$iv;
        Collection<DlnaDevice> collection4 = this.discoveredDevices.values();
        Intrinsics.checkNotNullExpressionValue(collection4, (String)"<get-values>(...)");
        $this$map$iv = collection4;
        collection = collection3;
        destination$iv$iv = $this$map$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        object2 = $this$mapTo$iv$iv.iterator();
        while (object2.hasNext()) {
            void var3_3;
            void device;
            Object item$iv$iv = object2.next();
            $this$mapTo$iv$iv = (DlnaDevice)item$iv$iv;
            object = destination$iv$iv2;
            object.add(new CastDevice(device.getId(), device.getName(), CastDevice.DeviceType.DLNA, device.getManufacturer(), device.getModel(), device.getHost(), var3_3.getStableId()));
        }
        List devices = CollectionsKt.plus((Collection)collection, (Iterable)((List)destination$iv$iv2));
        this._availableDevices.setValue(CastDevicePreference.choices((List<CastDevice>)var1_1, (CastDevice)this._lastDevice.getValue()).getDevices());
    }

    @Override
    public final void stopDiscovery() {
        long l = this.discoveryGeneration;
        this.discoveryGeneration = l + 1L;
        Job job2 = this.discoveryTimeoutJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.discoveryTimeoutJob = null;
        Job job3 = this.chromecastDiscoveryJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        this.chromecastDiscoveryJob = null;
        this._discovery.setValue((Object)new CastDiscoveryState(false, true, null, null, 13));
        this.dlnaScanner.stop();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void connectToDevice(CastDevice device) {
        void var1_1;
        void var3_3;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)device, (String)"device");
        if (this.closed) {
            return;
        }
        CastDevice castDevice = (CastDevice)this._connectedDevice.getValue();
        if (!Intrinsics.areEqual((Object)(castDevice != null ? castDevice.getId() : null), (Object)device.getId()) && ((CastPlaybackState)this._playback.getValue()).getPhase().getOwnsPlayback()) {
            this.stop();
        }
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        if (var2_2.getConfig().getMinSeverity().compareTo((Enum)var3_3) <= 0) {
            String cfr_ignored_0 = "connectToDevice: " + device.getName();
        }
        this._connectedDevice.setValue((Object)device);
        this.selectedDevice = this.discoveredDevices.get(device.getId());
        this.selectedChromecast = this.chromecastDevices.get(var1_1.getId());
        DesktopCastManager.publishRemote$default$38c9a46d(this, CastPhase.CONNECTING, 0L, 0L, null, 14);
    }

    @Override
    public final void disconnect() {
        this.stop();
        this._connectedDevice.setValue(null);
        this.selectedDevice = null;
        this.selectedChromecast = null;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void castMedia(String streamUrl, Map<String, String> headers, String title, String poster, long positionMs, String mediaKey) {
        void var3_3;
        void var2_2;
        void var1_1;
        DlnaSeekTracker.Request request2;
        void it;
        Object chromecastTarget;
        Object object;
        DlnaDevice dlnaDevice;
        Object object2;
        Intrinsics.checkNotNullParameter((Object)streamUrl, (String)"streamUrl");
        Intrinsics.checkNotNullParameter(headers, (String)"headers");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)poster, (String)"poster");
        Intrinsics.checkNotNullParameter((Object)mediaKey, (String)"mediaKey");
        if (this.closed) {
            return;
        }
        CastDevice castDevice = (CastDevice)this._connectedDevice.getValue();
        if (castDevice == null) {
            return;
        }
        CastDevice device = castDevice;
        DlnaDevice dlnaDevice2 = this.selectedDevice;
        if (dlnaDevice2 != null) {
            DlnaDevice dlnaDevice3 = dlnaDevice2;
            object2 = dlnaDevice2;
            dlnaDevice = Intrinsics.areEqual((Object)dlnaDevice2.getId(), (Object)device.getId()) ? dlnaDevice3 : null;
        } else {
            dlnaDevice = null;
        }
        DlnaDevice target = dlnaDevice;
        ChromecastEndpoint chromecastEndpoint = this.selectedChromecast;
        if (chromecastEndpoint != null) {
            object2 = chromecastEndpoint;
            object = chromecastEndpoint;
            v4 = Intrinsics.areEqual((Object)chromecastEndpoint.getId(), (Object)device.getId()) ? object2 : null;
        } else {
            v4 = chromecastTarget = null;
        }
        if (target == null && chromecastTarget == null) {
            this.failCast("El televisor seleccionado ya no est\u00e1 disponible. Vuelve a buscarlo.");
            return;
        }
        this._error.setValue(null);
        ++this.castGeneration;
        long generation = this.castGeneration;
        Job job2 = this.castJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.userPaused = false;
        this.dlnaSeek.reset();
        Long l = positionMs;
        long l2 = ((Number)l).longValue();
        object = this;
        boolean bl = it > 0L && chromecastTarget == null;
        Object object3 = object;
        Long l3 = bl ? l : null;
        if (l3 != null) {
            void p0;
            l = l3;
            DlnaSeekTracker dlnaSeekTracker = this.dlnaSeek;
            long l4 = ((Number)l).longValue();
            object = object3;
            request2 = dlnaSeekTracker.begin((long)p0);
            object3 = object;
        } else {
            request2 = null;
        }
        ((DesktopCastManager)object3).pendingResume = request2;
        object = CastPhase.PREPARING;
        l = this.dlnaSeek.getTargetMs();
        this._playback.setValue((Object)new CastPlaybackState(mediaKey, title, false, (CastPhase)((Object)object), positionMs, 0L, l, null, null, null, 932));
        this.stopDiscovery();
        this.stopPositionPolling();
        Job job3 = this.loadTimeoutJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        this.loadTimeoutJob = BuildersKt.launch$default((CoroutineScope)this.mainScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, generation, null){
            private int label;
            private /* synthetic */ DesktopCastManager this$0;
            private /* synthetic */ long $generation;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$generation = var2_2;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (DelayKt.delay((long)DesktopCastManager.access$getTiming$p(this.this$0).getLoadTimeoutMs(), (Continuation)((Continuation)this)) == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl11
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)var1_1);
lbl11:
                        // 2 sources

                        if (this.$generation != DesktopCastManager.access$getCastGeneration$p(this.this$0)) {
                            return Unit.INSTANCE;
                        }
                        DesktopCastManager.access$failCast(this.this$0, DesktopCastManager.access$getProxyServer$p(this.this$0).getHasReceiverRequests() != false ? "El televisor no pudo iniciar el v\u00eddeo. La carga no lleg\u00f3 a confirmarse." : "El televisor no accedi\u00f3 al v\u00eddeo compartido por el equipo. Comprueba la red local y el firewall.");
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        this.castJob = BuildersKt.launch$default((CoroutineScope)this.ioScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, generation, (ChromecastEndpoint)chromecastTarget, target, (String)var1_1, (Map<String, String>)var2_2, positionMs, (String)var3_3, null){
            private Object L$0;
            private Object L$1;
            private int label;
            private /* synthetic */ DesktopCastManager this$0;
            private /* synthetic */ long $generation;
            private /* synthetic */ ChromecastEndpoint $chromecastTarget;
            private /* synthetic */ DlnaDevice $target;
            private /* synthetic */ String $streamUrl;
            private /* synthetic */ Map<String, String> $headers;
            private /* synthetic */ long $positionMs;
            private /* synthetic */ String $title;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$generation = var2_2;
                this.$chromecastTarget = $chromecastTarget;
                this.$target = $target;
                this.$streamUrl = $streamUrl;
                this.$headers = $headers;
                this.$positionMs = $positionMs;
                this.$title = $title;
                super(2, $completion);
            }

            /*
             * Exception decompiling
             */
            public final Object invokeSuspend(Object $result) {
                /*
                 * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                 * 
                 * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [6[SWITCH], 8[CASE]], but top level block is 1[TRYBLOCK]
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:598)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:139)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredAssignment.dump(StructuredAssignment.java:69)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.AbstractClassFileDumper.dumpMethods(AbstractClassFileDumper.java:211)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperNormal.dump(ClassFileDumperNormal.java:70)
                 *     at org.benf.cfr.reader.entities.ClassFile.dump(ClassFile.java:1167)
                 *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:952)
                 *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                 *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                 *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                 *     at org.benf.cfr.reader.Main.main(Main.java:54)
                 */
                throw new IllegalStateException("Decompilation failed");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * Unable to fully structure code
     */
    private final Object castToDlna(DlnaDevice device, String proxyUrl, String title, long generation, Continuation<? super Unit> $completion) {
        if (!($completion instanceof castToDlna.1)) ** GOTO lbl-1000
        var8_7 = $completion;
        if ((var8_7.label & -2147483648) != 0) {
            var8_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                long J$0;
                /* synthetic */ Object result;
                private /* synthetic */ DesktopCastManager this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return DesktopCastManager.access$castToDlna(this.this$0, null, null, null, 0L, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$withLock_u24default$iv = this.dlnaCommands;
                $continuation.L$0 = device;
                $continuation.L$1 = proxyUrl;
                $continuation.L$2 = title;
                $continuation.L$3 = $this$withLock_u24default$iv;
                $continuation.J$0 = generation;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var9_9) {
                    return var9_9;
                }
                ** GOTO lbl29
            }
            case 1: {
                generation = $continuation.J$0;
                $this$withLock_u24default$iv = (Mutex)$continuation.L$3;
                title = (String)$continuation.L$2;
                proxyUrl = (String)$continuation.L$1;
                device = (DlnaDevice)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl29:
                // 2 sources

                try {
                    if (generation != this.castGeneration) {
                        device = Unit.INSTANCE;
                        return device;
                    }
                    if (!this.dlnaController.connect(device.getLocationUrl())) {
                        v0 = this.dlnaController.getLastError();
                        if (v0 == null) {
                            v0 = "la descripci\u00f3n del televisor no incluye AVTransport";
                        }
                        v1 = "Conexi\u00f3n AVTransport fall\u00f3: " + v0;
                    } else {
                        v1 = this.dlnaController.playMedia(proxyUrl, title, "application/vnd.apple.mpegurl", this.proxyServer.getDurationMs(), (Function0<Boolean>)(Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, castToDlna$lambda$0$0(long com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager ), ()Ljava/lang/Boolean;)((long)generation, (DesktopCastManager)this));
                    }
                    $result = v1;
                }
                finally {
                    $this$withLock_u24default$iv.unlock(null);
                }
                error = $result;
                if (generation != this.castGeneration) {
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_4);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)error);
                $continuation.J$0 = generation;
                $continuation.label = 2;
                if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)this.mainDispatcher), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(generation, this, (String)error, null){
                    private int label;
                    private /* synthetic */ long $generation;
                    private /* synthetic */ DesktopCastManager this$0;
                    private /* synthetic */ String $error;
                    {
                        void var3_2;
                        void var1_1;
                        this.$generation = var1_1;
                        this.this$0 = var3_2;
                        this.$error = $error;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                if (this.$generation != DesktopCastManager.access$getCastGeneration$p(this.this$0)) {
                                    return Unit.INSTANCE;
                                }
                                if (this.$error != null) {
                                    DesktopCastManager.access$failCast(this.this$0, DlnaLoadErrorMessageKt.dlnaLoadErrorMessage(this.$error));
                                    return Unit.INSTANCE;
                                }
                                DesktopCastManager.publishRemote$default$38c9a46d(this.this$0, CastPhase.LOADING, 0L, DesktopCastManager.access$getProxyServer$p(this.this$0).getDurationMs(), null, 10);
                                this.label = 1;
                                v0 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Pair<? extends Float, ? extends Boolean>>, Object>(this.this$0, null){
                                    private Mutex L$0$5f790d9c;
                                    private DesktopCastManager L$1$5f790d9c;
                                    private int label;
                                    private /* synthetic */ DesktopCastManager this$0;
                                    {
                                        void var2_2;
                                        void var1_1;
                                        this.this$0 = var1_1;
                                        super(2, (Continuation)var2_2);
                                    }

                                    /*
                                     * Unable to fully structure code
                                     */
                                    public final Object invokeSuspend(Object $result) {
                                        var4_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch (this.label) {
                                            case 0: {
                                                ResultKt.throwOnFailure((Object)$result);
                                                var2_4 = DesktopCastManager.access$getDlnaCommands$p(this.this$0);
                                                var3_5 = this.this$0;
                                                this.L$0$5f790d9c = $this$withLock_u24default$iv;
                                                this.L$1$5f790d9c = var3_5;
                                                this.label = 1;
                                                if ($this$withLock_u24default$iv.lock(null, (Continuation)this) == var4_3) {
                                                    return var4_3;
                                                }
                                                ** GOTO lbl17
                                            }
                                            case 1: {
                                                var3_5 = this.L$1$5f790d9c;
                                                $this$withLock_u24default$iv = this.L$0$5f790d9c;
                                                ResultKt.throwOnFailure((Object)var1_1);
lbl17:
                                                // 2 sources

                                                try {
                                                    var1_1 = TuplesKt.to((Object)DesktopCastManager.access$getDlnaController$p(var3_5).getVolume(), (Object)DesktopCastManager.access$getDlnaController$p(var3_5).getMute());
                                                }
                                                catch (Throwable var1_2) {
                                                    var2_4.unlock(null);
                                                    throw var1_2;
                                                }
                                                $this$withLock_u24default$iv.unlock(null);
                                                return var1_1;
                                            }
                                        }
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                        void var2_2;
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    private Object invoke(CoroutineScope p1, Continuation<? super Pair<Float, Boolean>> p2) {
                                        void var2_2;
                                        void var1_1;
                                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                    }
                                }), (Continuation)((Continuation)this));
                                if (v0 == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl19
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = $result;
lbl19:
                                // 2 sources

                                $result = (Pair)v0;
                                volume = (Float)$result.component1();
                                muted = (Boolean)$result.component2();
                                if (this.$generation != DesktopCastManager.access$getCastGeneration$p(this.this$0)) {
                                    return Unit.INSTANCE;
                                }
                                $this$update$iv = DesktopCastManager.access$get_playback$p(this.this$0);
                                while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = CastPlaybackState.copy$default$6550aa16(var5_5 = (CastPlaybackState)prevValue$iv, null, null, false, null, 0L, 0L, null, volume, null, muted, 383)))) {
                                }
                                DesktopCastManager.access$startPositionPolling(this.this$0, this.$generation);
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var2_2;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var9_9) {
                    return var9_9;
                }
                ** GOTO lbl69
            }
            case 2: {
                $continuation.J$0;
                (String)$continuation.L$3;
                (String)$continuation.L$2;
                (String)$continuation.L$1;
                (DlnaDevice)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl69:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object castToChromecast(ChromecastEndpoint endpoint, String proxyUrl, String title, long positionMs, long generation, Continuation<? super Unit> $completion) {
        if (!($completion instanceof castToChromecast.1)) ** GOTO lbl-1000
        var13_7 = $completion;
        if ((var13_7.label & -2147483648) != 0) {
            var13_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                long J$0;
                long J$1;
                /* synthetic */ Object result;
                private /* synthetic */ DesktopCastManager this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return DesktopCastManager.access$castToChromecast(this.this$0, null, null, null, 0L, 0L, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var14_11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this.chromecast;
                if (v0 != null) {
                    $result = v0;
                    var11_12 = v0;
                    v1 = (Boolean)v0.getLost().getValue() == false && Intrinsics.areEqual((Object)this.activeChromecastEndpoint, (Object)endpoint) != false ? $result : null;
                } else {
                    v1 = existing = null;
                }
                if (v1 == null) {
                    v2 = this.chromecast;
                    if (v2 != null) {
                        v2.close();
                    }
                }
                if ((v3 = existing) == null) {
                    v3 = (ChromecastClient)this.chromecastFactory.invoke((Object)this.ioScope);
                }
                client = v3;
                if (existing == null) {
                    $continuation.L$0 = endpoint;
                    $continuation.L$1 = proxyUrl;
                    $continuation.L$2 = title;
                    $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)existing);
                    $continuation.L$4 = client;
                    $continuation.J$0 = positionMs;
                    $continuation.J$1 = generation;
                    $continuation.label = 1;
                    if (client.connect(endpoint.getHost(), endpoint.getPort(), (Continuation<? super Unit>)$continuation) == var14_11) {
                        return var14_11;
                    }
                }
                ** GOTO lbl49
            }
            case 1: {
                generation = $continuation.J$1;
                positionMs = $continuation.J$0;
                client = (ChromecastClient)$continuation.L$4;
                existing = (ChromecastClient)$continuation.L$3;
                title = (String)$continuation.L$2;
                proxyUrl = (String)$continuation.L$1;
                endpoint = (ChromecastEndpoint)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl49:
                // 2 sources

                $continuation.L$0 = endpoint;
                $continuation.L$1 = proxyUrl;
                $continuation.L$2 = title;
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)existing);
                $continuation.L$4 = client;
                $continuation.J$0 = positionMs;
                $continuation.J$1 = generation;
                $continuation.label = 2;
                if (client.launch("CC1AD845", (Continuation<? super Unit>)$continuation) == var14_11) {
                    return var14_11;
                }
                ** GOTO lbl70
            }
            case 2: {
                generation = $continuation.J$1;
                positionMs = $continuation.J$0;
                client = (ChromecastClient)$continuation.L$4;
                existing = (ChromecastClient)$continuation.L$3;
                title = (String)$continuation.L$2;
                proxyUrl = (String)$continuation.L$1;
                endpoint = (ChromecastEndpoint)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl70:
                // 2 sources

                if (generation != this.castGeneration) {
                    client.close();
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = endpoint;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)proxyUrl);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)title);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)existing);
                $continuation.L$4 = client;
                $continuation.J$0 = positionMs;
                $continuation.J$1 = generation;
                $continuation.label = 3;
                if (client.load(proxyUrl, title, "application/x-mpegURL", positionMs, this.proxyServer.getDurationMs(), (Continuation<? super Unit>)$continuation) != var14_11) break;
                return var14_11;
            }
            case 3: {
                generation = $continuation.J$1;
                positionMs = $continuation.J$0;
                client = (ChromecastClient)$continuation.L$4;
                existing = (ChromecastClient)$continuation.L$3;
                title = (String)$continuation.L$2;
                proxyUrl = (String)$continuation.L$1;
                endpoint = (ChromecastEndpoint)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    break;
                }
                catch (CancellationException cancelled) {
                    client.close();
                    throw cancelled;
                }
                catch (Exception error) {
                    client.close();
                    var11_12 = this.log;
                    (Throwable)error;
                    $this$iv.getTag();
                    $this$iv = $this$iv;
                    severity$iv$iv = Severity.Warn;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "No se pudo reproducir en " + endpoint.getName();
                    }
                    $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)endpoint);
                    $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)proxyUrl);
                    $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)title);
                    $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)existing);
                    $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)client);
                    $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)error);
                    $continuation.J$0 = positionMs;
                    $continuation.J$1 = generation;
                    $continuation.label = 4;
                    if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)this.mainDispatcher), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(generation, this, error, null){
                        private int label;
                        private /* synthetic */ long $generation;
                        private /* synthetic */ DesktopCastManager this$0;
                        private /* synthetic */ Exception $error;
                        {
                            void var3_2;
                            void var1_1;
                            this.$generation = var1_1;
                            this.this$0 = var3_2;
                            this.$error = $error;
                            super(2, $completion);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void var1_1;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)var1_1);
                            if (this.$generation == DesktopCastManager.access$getCastGeneration$p(this.this$0)) {
                                DesktopCastManager.access$failCast(this.this$0, DesktopCastManager.access$chromecastErrorMessage(this.this$0, this.$error));
                            }
                            return Unit.INSTANCE;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }), (Continuation)$continuation) == var14_11) {
                        return var14_11;
                    }
                    ** GOTO lbl139
                }
            }
            case 4: {
                $continuation.J$1;
                $continuation.J$0;
                (Exception)$continuation.L$5;
                (ChromecastClient)$continuation.L$4;
                (ChromecastClient)$continuation.L$3;
                (String)$continuation.L$2;
                (String)$continuation.L$1;
                (ChromecastEndpoint)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var10_8);
lbl139:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)existing);
        $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)client);
        $continuation.J$0 = positionMs;
        $continuation.J$1 = generation;
        $continuation.label = 5;
        if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)this.mainDispatcher), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(generation, this, client, endpoint, null){
            private int label;
            private /* synthetic */ long $generation;
            private /* synthetic */ DesktopCastManager this$0;
            private /* synthetic */ ChromecastClient $client;
            private /* synthetic */ ChromecastEndpoint $endpoint;
            {
                void var3_2;
                void var1_1;
                this.$generation = var1_1;
                this.this$0 = var3_2;
                this.$client = $client;
                this.$endpoint = $endpoint;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                ChromecastClient.Receiver receiver;
                ChromecastClient.Receiver receiver2;
                CastPlaybackState castPlaybackState;
                CastPlaybackState nextValue$iv;
                void var3_3;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                if (this.$generation != DesktopCastManager.access$getCastGeneration$p(this.this$0)) {
                    this.$client.close();
                    return Unit.INSTANCE;
                }
                DesktopCastManager.access$setChromecast$p(this.this$0, this.$client);
                DesktopCastManager.access$setActiveChromecastEndpoint$p(this.this$0, this.$endpoint);
                ChromecastClient.Receiver receiver3 = (ChromecastClient.Receiver)this.$client.getReceiver().getValue();
                DesktopCastManager.publishRemote$default$38c9a46d(this.this$0, CastPhase.LOADING, 0L, DesktopCastManager.access$getProxyServer$p(this.this$0).getDurationMs(), null, 10);
                MutableStateFlow $this$update$iv = DesktopCastManager.access$get_playback$p(this.this$0);
                do {
                    Object prevValue$iv = $this$update$iv.getValue();
                    castPlaybackState = (CastPlaybackState)prevValue$iv;
                    receiver2 = receiver3;
                    receiver = receiver3;
                } while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = CastPlaybackState.copy$default$6550aa16(castPlaybackState, null, null, false, null, 0L, 0L, null, receiver2 != null ? receiver2.getVolume() : null, null, receiver != null ? receiver.getMuted() : null, 383))));
                DesktopCastManager.access$startChromecastPolling(this.this$0, this.$generation, this.$client);
                return Unit.INSTANCE;
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)$continuation) == var14_11) {
            return var14_11;
        }
        ** GOTO lbl167
        {
            case 5: {
                $continuation.J$1;
                $continuation.J$0;
                (ChromecastClient)$continuation.L$4;
                (ChromecastClient)$continuation.L$3;
                (String)$continuation.L$2;
                (String)$continuation.L$1;
                (ChromecastEndpoint)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var10_8);
lbl167:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static String chromecastErrorMessage(Exception error) {
        String string2;
        switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{ChromecastException.class, SocketTimeoutException.class, ConnectException.class}, (Object)error, 0)) {
            case 0: {
                Exception exception;
                string2 = exception.getMessage();
                if (string2 != null) break;
                return "El dispositivo no pudo reproducir el v\u00eddeo.";
            }
            case 1: 
            case 2: {
                return "No se pudo conectar con el dispositivo. Comprueba que est\u00e1 encendido y en la misma red.";
            }
            default: {
                string2 = "No se pudo reproducir en el dispositivo. Int\u00e9ntalo de nuevo.";
            }
        }
        return string2;
    }

    /*
     * WARNING - void declaration
     */
    private final void startChromecastPolling(long generation, ChromecastClient client) {
        void var3_2;
        void var1_1;
        this.stopPositionPolling();
        this.pollingJob = BuildersKt.launch$default((CoroutineScope)this.ioScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((long)var1_1, this, (ChromecastClient)var3_2, null){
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
            {
                void var3_2;
                void var1_1;
                this.$generation = var1_1;
                this.this$0 = var3_2;
                this.$client = $client;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = (CoroutineScope)this.L$0;
                var7_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        hadPlayback = new Ref.BooleanRef();
                        lastPlayingPosition = new Ref.LongRef();
                        previouslyPlaying = new Ref.BooleanRef();
lbl9:
                        // 3 sources

                        while (CoroutineScopeKt.isActive((CoroutineScope)$this$launch) && this.$generation == DesktopCastManager.access$getCastGeneration$p(this.this$0)) {
                            this.$client.requestStatus();
                            this.L$0 = $this$launch;
                            this.L$1$5f790d9c = hadPlayback;
                            this.L$2$5f790d9c = lastPlayingPosition;
                            this.L$3$5f790d9c = previouslyPlaying;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.label = 1;
                            if (DelayKt.delay((long)(DesktopCastManager.access$getDlnaSeek$p(this.this$0).getTargetMs() != null ? DesktopCastManager.access$getTiming$p(this.this$0).getSeekPollIntervalMs() : DesktopCastManager.access$getTiming$p(this.this$0).getPollIntervalMs()), (Continuation)((Continuation)this)) == var7_3) {
                                return var7_3;
                            }
                            ** GOTO lbl27
                        }
                        break;
                    }
                    case 1: {
                        previouslyPlaying = this.L$3$5f790d9c;
                        lastPlayingPosition = this.L$2$5f790d9c;
                        hadPlayback = this.L$1$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
lbl27:
                        // 2 sources

                        media = (ChromecastClient.Media)this.$client.getMedia().getValue();
                        receiver = (ChromecastClient.Receiver)this.$client.getReceiver().getValue();
                        sampledAt = DesktopCastManager.access$nowMs(this.this$0);
                        this.L$0 = $this$launch;
                        this.L$1$5f790d9c = hadPlayback;
                        this.L$2$5f790d9c = lastPlayingPosition;
                        this.L$3$5f790d9c = previouslyPlaying;
                        this.L$4 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                        this.L$5 = SpillingKt.nullOutSpilledVariable((Object)receiver);
                        this.J$0 = sampledAt;
                        this.label = 2;
                        if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)DesktopCastManager.access$getMainDispatcher$p(this.this$0)), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$generation, this.this$0, this.$client, sampledAt, media, hadPlayback, previouslyPlaying, lastPlayingPosition, receiver, null){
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
                            {
                                void var3_2;
                                void var1_1;
                                this.$generation = var1_1;
                                this.this$0 = var3_2;
                                this.$client = $client;
                                this.$sampledAt = $sampledAt;
                                this.$media = $media;
                                this.$hadPlayback = $hadPlayback;
                                this.$previouslyPlaying = $previouslyPlaying;
                                this.$lastPlayingPosition = $lastPlayingPosition;
                                this.$receiver = $receiver2;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object invokeSuspend(Object $result) {
                                block29: {
                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    ResultKt.throwOnFailure((Object)$result);
                                    if (this.$generation != DesktopCastManager.access$getCastGeneration$p(this.this$0)) {
                                        return Unit.INSTANCE;
                                    }
                                    if (((Boolean)this.$client.getLost().getValue()).booleanValue()) {
                                        DesktopCastManager.access$failCast(this.this$0, "Se perdi\u00f3 la conexi\u00f3n con el dispositivo.");
                                        return Unit.INSTANCE;
                                    }
                                    if (this.$sampledAt - DesktopCastManager.access$getLastVolumeWriteAt$p(this.this$0) >= DesktopCastManager.access$getTiming$p(this.this$0).getVolumeWriteSettleMs()) {
                                        $result = DesktopCastManager.access$get_playback$p(this.this$0);
                                        var3_2 = this.$receiver;
                                        do {
                                            prevValue$iv = $this$update$iv.getValue();
                                            it = (CastPlaybackState)prevValue$iv;
                                            v0 = var3_2;
                                            if (v0 == null || (v0 = v0.getVolume()) == null) {
                                                v0 = it.getVolume();
                                            }
                                            if ((v1 = var3_2) != null && (v1 = v1.getMuted()) != null) continue;
                                            v1 = it.getMuted();
                                        } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = CastPlaybackState.copy$default$6550aa16(it, null, null, false, null, 0L, 0L, null, (Float)v0, null, (Boolean)v1, 383))));
                                    }
                                    v2 = this.$media;
                                    state = v2 != null ? v2.getPlayerState() : null;
                                    v3 = this.$media;
                                    position = v3 != null ? v3.getPositionMs() : ((CastPlaybackState)DesktopCastManager.access$get_playback$p(this.this$0).getValue()).getPositionMs();
                                    v4 = this.$media;
                                    v5 = v4 != null && (v4 = (var11_8 = ((Number)(var2_7 = Boxing.boxLong((long)v4.getDurationMs()))).longValue()) > 0L != false ? var2_7 : null) != null ? v4.longValue() : (duration = ((CastPlaybackState)DesktopCastManager.access$get_playback$p(this.this$0).getValue()).getDurationMs());
                                    if (Intrinsics.areEqual((Object)state, (Object)"PLAYING") || Intrinsics.areEqual((Object)state, (Object)"PAUSED")) {
                                        seekTarget = DesktopCastManager.access$getDlnaSeek$p(this.this$0).getTargetMs();
                                        result = DesktopCastManager.access$getDlnaSeek$p(this.this$0).observe(position, Intrinsics.areEqual((Object)state, (Object)"PLAYING"), this.$sampledAt, DesktopCastManager.access$nowMs(this.this$0));
                                        if (seekTarget != null) {
                                            $this$iv = DesktopCastManager.access$getLog$p(this.this$0);
                                            $this$iv.getTag();
                                            var12_11 = (BaseLogger)$this$iv;
                                            severity$iv$iv = Severity.Debug;
                                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                                "Cast seek: target=" + seekTarget + "ms tv=" + position + "ms state=" + state + " result=" + result;
                                            }
                                        }
                                        if (result == DlnaSeekTracker.Result.UNCONFIRMED) {
                                            DesktopCastManager.access$get_error$p(this.this$0).setValue((Object)"No se pudo confirmar el salto en el dispositivo. Int\u00e9ntalo de nuevo.");
                                        }
                                    }
                                    if (state == null) break block29;
                                    switch (state.hashCode()) {
                                        case -1446859902: {
                                            if (!state.equals("BUFFERING")) {
                                                break;
                                            }
                                            ** GOTO lbl54
                                        }
                                        case -1941992146: {
                                            if (!state.equals("PAUSED")) {
                                                break;
                                            }
                                            ** GOTO lbl54
                                        }
                                        case 224418830: {
                                            if (!state.equals("PLAYING")) break;
lbl54:
                                            // 3 sources

                                            this.$hadPlayback.element = true;
                                            v6 = DesktopCastManager.access$getLoadTimeoutJob$p(this.this$0);
                                            if (v6 == null) break;
                                            Job.cancel$default((Job)v6, null, (int)1, null);
                                            break;
                                        }
                                    }
                                }
                                if (Intrinsics.areEqual((Object)state, (Object)"IDLE")) {
                                    v7 = this.$media;
                                    if (Intrinsics.areEqual((Object)(v7 != null ? v7.getIdleReason() : null), (Object)"ERROR")) {
                                        DesktopCastManager.access$failCast(this.this$0, "El dispositivo no pudo reproducir el v\u00eddeo.");
                                        return Unit.INSTANCE;
                                    }
                                }
                                if (Intrinsics.areEqual((Object)state, (Object)"PLAYING")) {
                                    v8 = CastPhase.PLAYING;
                                } else if (Intrinsics.areEqual((Object)state, (Object)"PAUSED")) {
                                    v8 = CastPhase.PAUSED;
                                } else if (Intrinsics.areEqual((Object)state, (Object)"BUFFERING")) {
                                    v8 = CastPhase.BUFFERING;
                                } else if (Intrinsics.areEqual((Object)state, (Object)"IDLE") && this.$hadPlayback.element) {
                                    v9 = this.$media;
                                    v8 = Intrinsics.areEqual((Object)(v9 != null ? v9.getIdleReason() : null), (Object)"FINISHED") || this.$previouslyPlaying.element && !DesktopCastManager.access$getUserPaused$p(this.this$0) && duration > 0L && Math.max(position, this.$lastPlayingPosition.element) >= duration - 3000L ? CastPhase.FINISHED : CastPhase.STOPPED;
                                } else {
                                    v8 = CastPhase.LOADING;
                                }
                                v10 = phase = v8;
                                DesktopCastManager.publishRemote$default$38c9a46d(this.this$0, v10, v10 == CastPhase.FINISHED ? Math.max(position, this.$lastPlayingPosition.element) : position, duration, null, 8);
                                if (Intrinsics.areEqual((Object)state, (Object)"PLAYING")) {
                                    this.$lastPlayingPosition.element = var3_3;
                                }
                                if (state != null) {
                                    this.$previouslyPlaying.element = Intrinsics.areEqual((Object)var1_1, (Object)"PLAYING");
                                }
                                if (phase == CastPhase.FINISHED || var2_7 == CastPhase.STOPPED) {
                                    DesktopCastManager.access$stopPositionPolling(this.this$0);
                                }
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var2_2;
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this)) != var7_3) ** GOTO lbl9
                        return var7_3;
                    }
                    case 2: {
                        (ChromecastClient.Receiver)this.L$5;
                        (ChromecastClient.Media)this.L$4;
                        previouslyPlaying = this.L$3$5f790d9c;
                        lastPlayingPosition = this.L$2$5f790d9c;
                        hadPlayback = this.L$1$5f790d9c;
                        ResultKt.throwOnFailure((Object)var1_1);
                        ** GOTO lbl9
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                startChromecastPolling.1 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    @Override
    public final void play() {
        this.userPaused = false;
        ChromecastClient chromecastClient = this.chromecast;
        if (chromecastClient != null) {
            if (!chromecastClient.play()) {
                this._error.setValue((Object)"El dispositivo no permite completar esa orden.");
            }
            return;
        }
        this.dlnaCommand((Function1<? super DlnaController, Boolean>)((Function1)DesktopCastManager::play$lambda$1));
    }

    @Override
    public final void pause() {
        this.userPaused = true;
        ChromecastClient chromecastClient = this.chromecast;
        if (chromecastClient != null) {
            if (!chromecastClient.pause()) {
                this._error.setValue((Object)"El dispositivo no permite completar esa orden.");
            }
            return;
        }
        this.dlnaCommand((Function1<? super DlnaController, Boolean>)((Function1)DesktopCastManager::pause$lambda$1));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void stop() {
        void var2_3;
        void var1_2;
        DlnaVolumeSender dlnaVolumeSender = this.volumeSender;
        if (dlnaVolumeSender != null) {
            dlnaVolumeSender.close();
        }
        this.volumeSender = null;
        this._error.setValue(null);
        this.dlnaSeek.reset();
        this.pendingResume = null;
        long l = this.castGeneration;
        this.castGeneration = l + 1L;
        Job job2 = this.castJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        Function0<Unit> cancelPending = this.dlnaController.pendingCancellation();
        BuildersKt.launch$default((CoroutineScope)this.ioScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(cancelPending, null){
            private int label;
            private /* synthetic */ Function0<Unit> $cancelPending;
            {
                void var2_2;
                void var1_1;
                this.$cancelPending = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                this.$cancelPending.invoke();
                return Unit.INSTANCE;
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        Job job3 = this.loadTimeoutJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        this.stopPositionPolling();
        this._isCasting.setValue((Object)Boolean.FALSE);
        this._castPosition.setValue((Object)0L);
        this._castDuration.setValue((Object)0L);
        this._castIsPlaying.setValue((Object)Boolean.FALSE);
        DesktopCastManager.publishRemote$default$38c9a46d(this, CastPhase.STOPPED, 0L, 0L, null, 14);
        long generation = this.castGeneration;
        ChromecastClient session = this.chromecast;
        this.chromecast = null;
        this.activeChromecastEndpoint = null;
        this.stopJob = BuildersKt.launch$default((CoroutineScope)this.ioScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((ChromecastClient)var1_2, this, (long)var2_3, null){
            private Object L$0;
            private DesktopCastManager L$1$5f790d9c;
            private long J$0;
            private int label;
            private /* synthetic */ ChromecastClient $session;
            private /* synthetic */ DesktopCastManager this$0;
            private /* synthetic */ long $generation;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$session = var1_1;
                this.this$0 = var2_2;
                this.$generation = var3_3;
                super(2, $completion);
            }

            /*
             * Exception decompiling
             */
            public final Object invokeSuspend(Object $result) {
                /*
                 * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                 * 
                 * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[SWITCH], 7[CASE]], but top level block is 1[TRYBLOCK]
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:598)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:139)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredAssignment.dump(StructuredAssignment.java:69)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.AbstractClassFileDumper.dumpMethods(AbstractClassFileDumper.java:211)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperNormal.dump(ClassFileDumperNormal.java:70)
                 *     at org.benf.cfr.reader.entities.ClassFile.dump(ClassFile.java:1167)
                 *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:952)
                 *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                 *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                 *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                 *     at org.benf.cfr.reader.Main.main(Main.java:54)
                 */
                throw new IllegalStateException("Decompilation failed");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void seekTo(long positionMs2) {
        void var1_3;
        CastPlaybackState castPlaybackState;
        Object prevValue$iv;
        void it;
        if (!((CastPlaybackState)this._playback.getValue()).getPhase().getCanControl()) {
            return;
        }
        Long l = ((CastPlaybackState)this._playback.getValue()).getDurationMs();
        long l2 = ((Number)l).longValue();
        long l3 = positionMs2;
        boolean positionMs2 = it > 0L;
        Long l4 = positionMs2 ? l : null;
        long target = RangesKt.coerceIn((long)l3, (long)0L, (long)(l4 != null ? l4 : Long.MAX_VALUE));
        DlnaSeekTracker.Request request2 = this.dlnaSeek.begin(target);
        if (request2 == null) {
            return;
        }
        DlnaSeekTracker.Request request3 = request2;
        this._error.setValue(null);
        MutableStateFlow<CastPlaybackState> $this$update$iv = this._playback;
        do {
            prevValue$iv = $this$update$iv.getValue();
            castPlaybackState = (CastPlaybackState)prevValue$iv;
            CastPlaybackState nextValue$iv = CastPlaybackState.copy$default$6550aa16(castPlaybackState, null, null, false, null, 0L, 0L, target, null, null, null, 959);
        } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)castPlaybackState));
        long generation = this.castGeneration;
        BuildersKt.launch$default((CoroutineScope)this.ioScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, generation, (DlnaSeekTracker.Request)var1_3, null){
            private Mutex L$0$5f790d9c;
            private DesktopCastManager L$1$5f790d9c;
            private DlnaSeekTracker.Request L$2$5f790d9c;
            private long J$0;
            private int label;
            private /* synthetic */ DesktopCastManager this$0;
            private /* synthetic */ long $generation;
            private /* synthetic */ DlnaSeekTracker.Request $request;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$generation = var2_2;
                this.$request = $request;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var7_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        var2_4 = DesktopCastManager.access$getDlnaCommands$p(this.this$0);
                        var3_5 = this.$generation;
                        var5_6 = this.this$0;
                        var6_7 = this.$request;
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = var5_6;
                        this.L$2$5f790d9c = var6_7;
                        this.J$0 = var3_5;
                        this.label = 1;
                        if ($this$withLock_u24default$iv.lock(null, (Continuation)this) == var7_3) {
                            return var7_3;
                        }
                        ** GOTO lbl23
                    }
                    case 1: {
                        var3_5 = this.J$0;
                        var6_7 = this.L$2$5f790d9c;
                        var5_6 = this.L$1$5f790d9c;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure((Object)var1_1);
lbl23:
                        // 2 sources

                        try {
                            if (var3_5 == DesktopCastManager.access$getCastGeneration$p(var5_6)) ** GOTO lbl32
                            var1_1 = Unit.INSTANCE;
                        }
                        catch (Throwable var1_2) {
                            var2_4.unlock(null);
                            throw var1_2;
                        }
                        $this$withLock_u24default$iv.unlock(null);
                        return var1_1;
lbl32:
                        // 2 sources

                        DesktopCastManager.access$performSeek(var5_6, var6_7);
                        $this$withLock_u24default$iv.unlock(null);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    private final void performSeek(DlnaSeekTracker.Request request2) {
        void var1_1;
        this.dlnaSeek.sent(request2, System.nanoTime() / 1000000L);
        ChromecastClient chromecastClient = this.chromecast;
        if (chromecastClient != null) {
            chromecastClient.seek(request2.getTargetMs());
        } else {
            this.dlnaController.seek(request2.getTargetMs());
        }
        this.dlnaSeek.completed((DlnaSeekTracker.Request)var1_1, System.nanoTime() / 1000000L);
    }

    /*
     * WARNING - void declaration
     */
    private final void dlnaCommand(Function1<? super DlnaController, Boolean> action) {
        void var1_1;
        void var2_2;
        long generation = this.castGeneration;
        BuildersKt.launch$default((CoroutineScope)this.ioScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (long)var2_2, (Function1<? super DlnaController, Boolean>)var1_1, null){
            private Mutex L$0$5f790d9c;
            private DesktopCastManager L$1$5f790d9c;
            private Function1 L$2$5f790d9c;
            private long J$0;
            private int label;
            private /* synthetic */ DesktopCastManager this$0;
            private /* synthetic */ long $generation;
            private /* synthetic */ Function1<DlnaController, Boolean> $action;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$generation = var2_2;
                this.$action = $action;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var7_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        var2_4 = DesktopCastManager.access$getDlnaCommands$p(this.this$0);
                        var3_5 = this.$generation;
                        var5_6 = this.this$0;
                        var6_7 = this.$action;
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = var5_6;
                        this.L$2$5f790d9c = var6_7;
                        this.J$0 = var3_5;
                        this.label = 1;
                        if ($this$withLock_u24default$iv.lock(null, (Continuation)this) == var7_3) {
                            return var7_3;
                        }
                        ** GOTO lbl24
                    }
                    case 1: {
                        var3_5 = this.J$0;
                        var6_7 = this.L$2$5f790d9c;
                        var5_6 = this.L$1$5f790d9c;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
lbl24:
                        // 3 sources

                        if (var3_5 == DesktopCastManager.access$getCastGeneration$p(var5_6) && !((Boolean)var6_7.invoke((Object)DesktopCastManager.access$getDlnaController$p(var5_6))).booleanValue()) {
                            this.L$0$5f790d9c = $this$withLock_u24default$iv;
                            this.L$1$5f790d9c = null;
                            this.L$2$5f790d9c = null;
                            this.label = 2;
                            if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)DesktopCastManager.access$getMainDispatcher$p(var5_6)), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var3_5, var5_6, null){
                                private int label;
                                private /* synthetic */ long $generation;
                                private /* synthetic */ DesktopCastManager this$0;
                                {
                                    void var3_2;
                                    void var1_1;
                                    this.$generation = var1_1;
                                    this.this$0 = var3_2;
                                    super(2, $completion);
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                public final Object invokeSuspend(Object $result) {
                                    void var1_1;
                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    ResultKt.throwOnFailure((Object)var1_1);
                                    if (this.$generation == DesktopCastManager.access$getCastGeneration$p(this.this$0)) {
                                        DesktopCastManager.access$get_error$p(this.this$0).setValue((Object)"El televisor no permite completar esa orden.");
                                    }
                                    return Unit.INSTANCE;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    void var2_2;
                                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                    void var2_2;
                                    void var1_1;
                                    return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }), (Continuation)this) == var7_3) {
                                return var7_3;
                            }
                        }
                    }
                    case 2: {
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        try {
                            ResultKt.throwOnFailure((Object)var1_1);
                        }
                        catch (Throwable var1_2) {
                            var2_4.unlock(null);
                            throw var1_2;
                        }
                        $this$withLock_u24default$iv.unlock(null);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    private final void startPositionPolling(long generation) {
        void var3_2;
        void var1_1;
        this.stopPositionPolling();
        Ref.LongRef lastResponseAt = new Ref.LongRef();
        new Ref.LongRef().element = System.nanoTime() / 1000000L;
        this.connectionWatchJob = BuildersKt.launch$default((CoroutineScope)this.mainScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(generation, this, lastResponseAt, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ long $generation;
            private /* synthetic */ DesktopCastManager this$0;
            private /* synthetic */ Ref.LongRef $lastResponseAt;
            {
                void var3_2;
                void var1_1;
                this.$generation = var1_1;
                this.this$0 = var3_2;
                this.$lastResponseAt = $lastResponseAt;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = (CoroutineScope)this.L$0;
                var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
lbl6:
                        // 2 sources

                        while (CoroutineScopeKt.isActive((CoroutineScope)$this$launch) && this.$generation == DesktopCastManager.access$getCastGeneration$p(this.this$0)) {
                            this.L$0 = $this$launch;
                            this.label = 1;
                            if (DelayKt.delay((long)1000L, (Continuation)((Continuation)this)) == var3_3) {
                                return var3_3;
                            }
                            ** GOTO lbl15
                        }
                        ** GOTO lbl17
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)var1_1);
lbl15:
                        // 2 sources

                        if (DesktopCastManager.access$nowMs(this.this$0) - this.$lastResponseAt.element < 15000L) ** GOTO lbl6
                        DesktopCastManager.access$failCast(this.this$0, "Se perdi\u00f3 la conexi\u00f3n con el televisor DLNA.");
lbl17:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                startPositionPolling.1 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        this.pollingJob = BuildersKt.launch$default((CoroutineScope)this.ioScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (long)var1_1, (Ref.LongRef)var3_2, null){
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
            private /* synthetic */ DesktopCastManager this$0;
            private /* synthetic */ long $generation;
            private /* synthetic */ Ref.LongRef $lastResponseAt;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$generation = var2_2;
                this.$lastResponseAt = $lastResponseAt;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_3 = (CoroutineScope)this.L$0;
                var17_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        hadPlayback = new Ref.BooleanRef();
                        lastPlayingPosition = new Ref.LongRef();
                        previouslyPlaying = new Ref.BooleanRef();
                        lastVolumeSyncAt = new Ref.LongRef();
                        new Ref.LongRef().element = DesktopCastManager.access$nowMs(this.this$0);
                        startedAt = DesktopCastManager.access$nowMs(this.this$0);
lbl12:
                        // 3 sources

                        while (CoroutineScopeKt.isActive((CoroutineScope)$this$launch) && this.$generation == DesktopCastManager.access$getCastGeneration$p(this.this$0)) {
                            sampledAt = new Ref.LongRef();
                            syncedVolume = new Ref.ObjectRef();
                            syncedMuted = new Ref.ObjectRef();
                            var12_13 = DesktopCastManager.access$getDlnaCommands$p(this.this$0);
                            var15_17 = this.$generation;
                            var13_14 = this.this$0;
                            this.L$0 = $this$launch;
                            this.L$1$5f790d9c = hadPlayback;
                            this.L$2$5f790d9c = lastPlayingPosition;
                            this.L$3$5f790d9c = previouslyPlaying;
                            this.L$4$5f790d9c = lastVolumeSyncAt;
                            this.L$5 = sampledAt;
                            this.L$6 = syncedVolume;
                            this.L$7 = syncedMuted;
                            this.L$8 = $this$withLock_u24default$iv;
                            this.L$9 = var13_14;
                            this.J$0 = startedAt;
                            this.J$1 = var15_17;
                            this.label = 1;
                            if ($this$withLock_u24default$iv.lock(null, (Continuation)this) == var17_4) {
                                return var17_4;
                            }
                            ** GOTO lbl49
                        }
                        break;
                    }
                    case 1: {
                        var15_17 = this.J$1;
                        startedAt = this.J$0;
                        var13_14 = (DesktopCastManager)this.L$9;
                        $this$withLock_u24default$iv = (Mutex)this.L$8;
                        syncedMuted = (Ref.ObjectRef)this.L$7;
                        syncedVolume = (Ref.ObjectRef)this.L$6;
                        sampledAt = (Ref.LongRef)this.L$5;
                        lastVolumeSyncAt = this.L$4$5f790d9c;
                        previouslyPlaying = this.L$3$5f790d9c;
                        lastPlayingPosition = this.L$2$5f790d9c;
                        hadPlayback = this.L$1$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
lbl49:
                        // 2 sources

                        try {
                            if (var15_17 != DesktopCastManager.access$getCastGeneration$p(var13_14)) {
                                $result = Unit.INSTANCE;
                                return $result;
                            }
                            sampledAt.element = DesktopCastManager.access$nowMs(var13_14);
                            info = DesktopCastManager.access$getDlnaController$p(var13_14).getPositionInfo();
                            if (!CoroutineScopeKt.isActive((CoroutineScope)$this$launch) || var15_17 != DesktopCastManager.access$getCastGeneration$p(var13_14)) {
                                info = Unit.INSTANCE;
                                return info;
                            }
                            state = DesktopCastManager.access$getDlnaController$p(var13_14).getTransportState();
                            if (DesktopCastManager.access$getDlnaController$p(var13_14).getSupportsVolume() && sampledAt.element - lastVolumeSyncAt.element >= DesktopCastManager.access$getTiming$p(var13_14).getVolumeSyncIntervalMs() && sampledAt.element - DesktopCastManager.access$getLastVolumeWriteAt$p(var13_14) >= DesktopCastManager.access$getTiming$p(var13_14).getVolumeWriteSettleMs()) {
                                lastVolumeSyncAt.element = sampledAt.element;
                                syncedVolume.element = DesktopCastManager.access$getDlnaController$p(var13_14).getVolume();
                                syncedMuted.element = DesktopCastManager.access$getDlnaController$p(var13_14).getMute();
                            }
                            initial = DesktopCastManager.access$getPendingResume$p(var13_14);
                            if (!Intrinsics.areEqual((Object)state, (Object)"PLAYING") && !Intrinsics.areEqual((Object)state, (Object)"PAUSED_PLAYBACK") || initial == null) ** GOTO lbl76
                            DesktopCastManager.access$setPendingResume$p(var13_14, null);
                            if (info == null) ** GOTO lbl-1000
                            var21_18 = initial.getTargetMs() - 2000L;
                            var23_19 = initial.getTargetMs() + 2000L;
                            var25_20 = info.getPositionMs();
                            v0 = var21_18 <= var25_20 ? var25_20 <= var23_19 : false;
                            if (v0) {
                                DesktopCastManager.access$getDlnaSeek$p(var13_14).sent(initial, sampledAt.element - 1L);
                                DesktopCastManager.access$getDlnaSeek$p(var13_14).completed(initial, sampledAt.element - 1L);
                            } else lbl-1000:
                            // 2 sources

                            {
                                DesktopCastManager.access$performSeek(var13_14, initial);
                            }
lbl76:
                            // 3 sources

                            var1_1 = TuplesKt.to((Object)var1_1, (Object)state);
                        }
                        finally {
                            $this$withLock_u24default$iv.unlock(null);
                        }
                        info = (DlnaController.PositionInfo)var1_1.component1();
                        state = (String)var1_1.component2();
                        this.L$0 = $this$launch;
                        this.L$1$5f790d9c = hadPlayback;
                        this.L$2$5f790d9c = lastPlayingPosition;
                        this.L$3$5f790d9c = previouslyPlaying;
                        this.L$4$5f790d9c = lastVolumeSyncAt;
                        this.L$5 = SpillingKt.nullOutSpilledVariable((Object)sampledAt);
                        this.L$6 = SpillingKt.nullOutSpilledVariable((Object)syncedVolume);
                        this.L$7 = SpillingKt.nullOutSpilledVariable((Object)syncedMuted);
                        this.L$8 = SpillingKt.nullOutSpilledVariable((Object)info);
                        this.L$9 = SpillingKt.nullOutSpilledVariable((Object)state);
                        this.J$0 = startedAt;
                        this.label = 2;
                        if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)DesktopCastManager.access$getMainDispatcher$p(this.this$0)), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$generation, this.this$0, state, info, this.$lastResponseAt, (Ref.ObjectRef<Float>)syncedVolume, (Ref.ObjectRef<Boolean>)syncedMuted, sampledAt, hadPlayback, previouslyPlaying, lastPlayingPosition, startedAt, null){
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
                            {
                                void var3_2;
                                void var1_1;
                                this.$generation = var1_1;
                                this.this$0 = var3_2;
                                this.$state = $state;
                                this.$info = $info;
                                this.$lastResponseAt = $lastResponseAt;
                                this.$syncedVolume = $syncedVolume;
                                this.$syncedMuted = $syncedMuted;
                                this.$sampledAt = $sampledAt;
                                this.$hadPlayback = $hadPlayback;
                                this.$previouslyPlaying = $previouslyPlaying;
                                this.$lastPlayingPosition = $lastPlayingPosition;
                                this.$startedAt = $startedAt;
                                super(2, $completion);
                            }

                            /*
                             * WARNING - void declaration
                             * Enabled aggressive block sorting
                             */
                            public final Object invokeSuspend(Object $result) {
                                CastPhase phase;
                                CastPhase castPhase;
                                long l;
                                Long this_$iv$iv;
                                Object prevValue$iv;
                                Logger logger;
                                Ref.ObjectRef<Float> objectRef;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)$result);
                                if (this.$generation != DesktopCastManager.access$getCastGeneration$p(this.this$0)) {
                                    return Unit.INSTANCE;
                                }
                                if (this.$state != null && this.$info != null) {
                                    this.$lastResponseAt.element = DesktopCastManager.access$nowMs(this.this$0);
                                }
                                if ((this.$syncedVolume.element != null || this.$syncedMuted.element != null) && DesktopCastManager.access$nowMs(this.this$0) - DesktopCastManager.access$getLastVolumeWriteAt$p(this.this$0) >= DesktopCastManager.access$getTiming$p(this.this$0).getVolumeWriteSettleMs()) {
                                    Boolean bl;
                                    Float f;
                                    CastPlaybackState it;
                                    CastPlaybackState nextValue$iv;
                                    void $this$update$iv;
                                    MutableStateFlow mutableStateFlow = DesktopCastManager.access$get_playback$p(this.this$0);
                                    objectRef = this.$syncedVolume;
                                    logger = this.$syncedMuted;
                                    do {
                                        prevValue$iv = $this$update$iv.getValue();
                                        it = (CastPlaybackState)prevValue$iv;
                                        f = (Float)objectRef.element;
                                        if (f == null) {
                                            f = it.getVolume();
                                        }
                                        if ((bl = (Boolean)logger.element) != null) continue;
                                        bl = it.getMuted();
                                    } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = CastPlaybackState.copy$default$6550aa16(it, null, null, false, null, 0L, 0L, null, f, null, bl, 383))));
                                }
                                if (this.$info != null) {
                                    DesktopCastManager.access$getCompanion$p();
                                    if (CollectionsKt.contains((Iterable)com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$Companion.getLIVE_STATES(), (Object)this.$state)) {
                                        Long seekTarget = DesktopCastManager.access$getDlnaSeek$p(this.this$0).getTargetMs();
                                        DlnaSeekTracker.Result result2 = DesktopCastManager.access$getDlnaSeek$p(this.this$0).observe(this.$info.getPositionMs(), Intrinsics.areEqual((Object)this.$state, (Object)"PLAYING"), this.$sampledAt.element, DesktopCastManager.access$nowMs(this.this$0));
                                        if (seekTarget != null) {
                                            BaseLogger $this$iv;
                                            logger = DesktopCastManager.access$getLog$p(this.this$0);
                                            DlnaController.PositionInfo positionInfo = this.$info;
                                            prevValue$iv = this.$state;
                                            $this$iv.getTag();
                                            $this$iv = $this$iv;
                                            Severity severity$iv$iv = Severity.Debug;
                                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                                String cfr_ignored_0 = "DLNA seek: target=" + seekTarget + "ms tv=" + positionInfo.getPositionMs() + "ms state=" + (String)prevValue$iv + " result=" + result2;
                                            }
                                        }
                                        if (objectRef == DlnaSeekTracker.Result.UNCONFIRMED) {
                                            DesktopCastManager.access$get_error$p(this.this$0).setValue((Object)"No se pudo confirmar el salto en el televisor. Int\u00e9ntalo de nuevo.");
                                        }
                                    }
                                }
                                DlnaController.PositionInfo positionInfo = this.$info;
                                long position = positionInfo != null ? positionInfo.getPositionMs() : ((CastPlaybackState)DesktopCastManager.access$get_playback$p(this.this$0).getValue()).getPositionMs();
                                Object object = this.$info;
                                long duration = object != null && (object = (l = ((Number)(this_$iv$iv = Boxing.boxLong((long)((DlnaController.PositionInfo)object).getDurationMs()))).longValue()) > 0L ? this_$iv$iv : null) != null ? ((Long)object).longValue() : ((CastPlaybackState)DesktopCastManager.access$get_playback$p(this.this$0).getValue()).getDurationMs();
                                DesktopCastManager.access$getCompanion$p();
                                if (CollectionsKt.contains((Iterable)com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$Companion.getLIVE_STATES(), (Object)this.$state)) {
                                    this.$hadPlayback.element = true;
                                    Job job2 = DesktopCastManager.access$getLoadTimeoutJob$p(this.this$0);
                                    if (job2 != null) {
                                        Job.cancel$default((Job)job2, null, (int)1, null);
                                    }
                                }
                                if (DesktopCastManager.access$nowMs(this.this$0) - this.$lastResponseAt.element >= 3000L) {
                                    castPhase = CastPhase.RECONNECTING;
                                } else if (Intrinsics.areEqual((Object)this.$state, (Object)"PLAYING")) {
                                    castPhase = CastPhase.PLAYING;
                                } else if (Intrinsics.areEqual((Object)this.$state, (Object)"PAUSED_PLAYBACK")) {
                                    castPhase = CastPhase.PAUSED;
                                } else if (Intrinsics.areEqual((Object)this.$state, (Object)"TRANSITIONING")) {
                                    castPhase = CastPhase.BUFFERING;
                                } else {
                                    DesktopCastManager.access$getCompanion$p();
                                    castPhase = CollectionsKt.contains((Iterable)com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$Companion.getIDLE_STATES(), (Object)this.$state) && this.$hadPlayback.element ? (this.$previouslyPlaying.element && !DesktopCastManager.access$getUserPaused$p(this.this$0) && ((CastPlaybackState)DesktopCastManager.access$get_playback$p(this.this$0).getValue()).getSeekTargetMs() == null && duration > 0L && Math.max(position, this.$lastPlayingPosition.element) >= duration - 3000L ? CastPhase.FINISHED : CastPhase.STOPPED) : CastPhase.LOADING;
                                }
                                CastPhase castPhase2 = phase = castPhase;
                                DesktopCastManager.publishRemote$default$38c9a46d(this.this$0, castPhase2, castPhase2 == CastPhase.FINISHED ? Math.max(position, this.$lastPlayingPosition.element) : position, duration, null, 8);
                                if (Intrinsics.areEqual((Object)this.$state, (Object)"PLAYING")) {
                                    void var2_3;
                                    this.$lastPlayingPosition.element = var2_3;
                                }
                                if (this.$state != null) {
                                    this.$previouslyPlaying.element = Intrinsics.areEqual((Object)this.$state, (Object)"PLAYING");
                                }
                                if (DesktopCastManager.access$nowMs(this.this$0) - this.$lastResponseAt.element >= 15000L) {
                                    DesktopCastManager.access$failCast(this.this$0, "Se perdi\u00f3 la conexi\u00f3n con el televisor DLNA.");
                                    return Unit.INSTANCE;
                                }
                                if (!this.$hadPlayback.element && DesktopCastManager.access$nowMs(this.this$0) - this.$startedAt > 10000L) {
                                    DesktopCastManager.access$getCompanion$p();
                                    if (CollectionsKt.contains((Iterable)com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$Companion.getIDLE_STATES(), (Object)this.$state)) {
                                        DesktopCastManager.access$failCast(this.this$0, "DLNA: Play fue aceptado, pero el televisor sigue en " + this.$state + " y no inici\u00f3 el v\u00eddeo.");
                                        return Unit.INSTANCE;
                                    }
                                }
                                if (phase != CastPhase.FINISHED) {
                                    void var1_1;
                                    if (var1_1 != CastPhase.STOPPED) return Unit.INSTANCE;
                                }
                                DesktopCastManager.access$stopPositionPolling(this.this$0);
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var2_2;
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this)) == var17_4) {
                            return var17_4;
                        }
                        ** GOTO lbl110
                    }
                    case 2: {
                        startedAt = this.J$0;
                        state = (String)this.L$9;
                        info = (DlnaController.PositionInfo)this.L$8;
                        syncedMuted = (Ref.ObjectRef)this.L$7;
                        syncedVolume = (Ref.ObjectRef)this.L$6;
                        sampledAt = (Ref.LongRef)this.L$5;
                        lastVolumeSyncAt = this.L$4$5f790d9c;
                        previouslyPlaying = this.L$3$5f790d9c;
                        lastPlayingPosition = this.L$2$5f790d9c;
                        hadPlayback = this.L$1$5f790d9c;
                        ResultKt.throwOnFailure((Object)var1_1);
lbl110:
                        // 2 sources

                        this.L$0 = $this$launch;
                        this.L$1$5f790d9c = hadPlayback;
                        this.L$2$5f790d9c = lastPlayingPosition;
                        this.L$3$5f790d9c = previouslyPlaying;
                        this.L$4$5f790d9c = lastVolumeSyncAt;
                        this.L$5 = SpillingKt.nullOutSpilledVariable((Object)sampledAt);
                        this.L$6 = SpillingKt.nullOutSpilledVariable((Object)syncedVolume);
                        this.L$7 = SpillingKt.nullOutSpilledVariable((Object)syncedMuted);
                        this.L$8 = SpillingKt.nullOutSpilledVariable((Object)info);
                        this.L$9 = SpillingKt.nullOutSpilledVariable((Object)state);
                        this.J$0 = startedAt;
                        this.label = 3;
                        if (DelayKt.delay((long)(DesktopCastManager.access$getDlnaSeek$p(this.this$0).getTargetMs() != null ? DesktopCastManager.access$getTiming$p(this.this$0).getSeekPollIntervalMs() : DesktopCastManager.access$getTiming$p(this.this$0).getPollIntervalMs()), (Continuation)((Continuation)this)) != var17_4) ** GOTO lbl12
                        return var17_4;
                    }
                    case 3: {
                        startedAt = this.J$0;
                        (String)this.L$9;
                        (DlnaController.PositionInfo)this.L$8;
                        (Ref.ObjectRef)this.L$7;
                        (Ref.ObjectRef)this.L$6;
                        (Ref.LongRef)this.L$5;
                        lastVolumeSyncAt = this.L$4$5f790d9c;
                        previouslyPlaying = this.L$3$5f790d9c;
                        lastPlayingPosition = this.L$2$5f790d9c;
                        hadPlayback = this.L$1$5f790d9c;
                        ResultKt.throwOnFailure((Object)var1_1);
                        ** GOTO lbl12
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                startPositionPolling.2 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void setVolume(float volume) {
        void var1_1;
        Object object;
        Object prevValue$iv;
        Object object2;
        CastPlaybackState nextValue$iv;
        DlnaVolumeSender dlnaVolumeSender;
        if (((CastPlaybackState)this._playback.getValue()).getVolume() == null || !(Math.abs(volume) <= Float.MAX_VALUE) || !((CastPlaybackState)this._playback.getValue()).getPhase().getCanControl()) {
            return;
        }
        float target = RangesKt.coerceIn((float)volume, (float)0.0f, (float)1.0f);
        this.lastVolumeWriteAt = System.nanoTime() / 1000000L;
        MutableStateFlow<CastPlaybackState> $this$update$iv = this._playback;
        while (!$this$update$iv.compareAndSet((Object)dlnaVolumeSender, (Object)(nextValue$iv = CastPlaybackState.copy$default$6550aa16((CastPlaybackState)(object2 = (CastPlaybackState)(prevValue$iv = $this$update$iv.getValue())), null, null, false, null, 0L, 0L, null, Float.valueOf(target), null, null, 895)))) {
        }
        Object object3 = this;
        long l = ((DesktopCastManager)object3).castGeneration;
        dlnaVolumeSender = ((DesktopCastManager)object3).volumeSender;
        if (dlnaVolumeSender != null && (object2 = ((DesktopCastManager)object3).volumeSenderGeneration == l ? dlnaVolumeSender : null) != null) {
            object = object3 = object2;
        } else {
            DlnaVolumeSender dlnaVolumeSender2 = ((DesktopCastManager)object3).volumeSender;
            if (dlnaVolumeSender2 != null) {
                dlnaVolumeSender2.close();
            }
            ((DesktopCastManager)object3).volumeSenderGeneration = l;
            dlnaVolumeSender = new DlnaVolumeSender(((DesktopCastManager)object3).mainScope, (Function2<? super Float, ? super Continuation<? super Boolean>, ? extends Object>)((Function2)new Function2<Float, Continuation<? super Boolean>, Object>((DesktopCastManager)object3, l, null){
                private int label;
                private /* synthetic */ float F$0;
                private /* synthetic */ DesktopCastManager this$0;
                private /* synthetic */ long $generation;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    this.$generation = var2_2;
                    super(2, $completion);
                }

                /*
                 * WARNING - void declaration
                 * Enabled force condition propagation
                 * Lifted jumps to return sites
                 */
                public final Object invokeSuspend(Object $result) {
                    float f = this.F$0;
                    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            void level;
                            ResultKt.throwOnFailure((Object)$result);
                            this.F$0 = f;
                            this.label = 1;
                            Object object2 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this.this$0, this.$generation, (float)level, null){
                                private Mutex L$0$5f790d9c;
                                private DesktopCastManager L$1$5f790d9c;
                                private long J$0;
                                private float F$0;
                                private int label;
                                private /* synthetic */ DesktopCastManager this$0;
                                private /* synthetic */ long $generation;
                                private /* synthetic */ float $level;
                                {
                                    void var2_2;
                                    void var1_1;
                                    this.this$0 = var1_1;
                                    this.$generation = var2_2;
                                    this.$level = $level;
                                    super(2, $completion);
                                }

                                /*
                                 * Unable to fully structure code
                                 */
                                public final Object invokeSuspend(Object $result) {
                                    var7_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            var2_4 = DesktopCastManager.access$getDlnaCommands$p(this.this$0);
                                            var3_5 = this.$generation;
                                            var5_6 = this.this$0;
                                            var6_7 = this.$level;
                                            this.L$0$5f790d9c = $this$withLock_u24default$iv;
                                            this.L$1$5f790d9c = var5_6;
                                            this.J$0 = var3_5;
                                            this.F$0 = var6_7;
                                            this.label = 1;
                                            if ($this$withLock_u24default$iv.lock(null, (Continuation)this) == var7_3) {
                                                return var7_3;
                                            }
                                            ** GOTO lbl23
                                        }
                                        case 1: {
                                            var6_7 = this.F$0;
                                            var3_5 = this.J$0;
                                            var5_6 = this.L$1$5f790d9c;
                                            $this$withLock_u24default$iv = this.L$0$5f790d9c;
                                            ResultKt.throwOnFailure((Object)var1_1);
lbl23:
                                            // 2 sources

                                            try {
                                                if (var3_5 != DesktopCastManager.access$getCastGeneration$p(var5_6)) ** GOTO lbl-1000
                                                v0 = DesktopCastManager.access$getChromecast$p(var5_6);
                                                if (v0 != null ? v0.setVolume(var6_7) : DesktopCastManager.access$getDlnaController$p(var5_6).setVolume(var6_7)) {
                                                    v1 = true;
                                                } else lbl-1000:
                                                // 2 sources

                                                {
                                                    v1 = false;
                                                }
                                                var1_1 = Boxing.boxBoolean((boolean)v1);
                                            }
                                            catch (Throwable var1_2) {
                                                var2_4.unlock(null);
                                                throw var1_2;
                                            }
                                            $this$withLock_u24default$iv.unlock(null);
                                            return var1_1;
                                        }
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    void var2_2;
                                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private Object invoke(CoroutineScope p1, Continuation<? super Boolean> p2) {
                                    void var2_2;
                                    void var1_1;
                                    return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }), (Continuation)((Continuation)this));
                            if (object2 != object) return object2;
                            return object;
                        }
                        case 1: {
                            void var1_1;
                            ResultKt.throwOnFailure((Object)$result);
                            Object object2 = var1_1;
                            return object2;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                /*
                 * WARNING - void declaration
                 */
                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                    void var1_1;
                    volumeSender.3 var2_2;
                    var2_2 = new /* invalid duplicate definition of identical inner class */;
                    v0.F$0 = ((Number)var1_1).floatValue();
                    return (Continuation)var2_2;
                }

                /*
                 * WARNING - void declaration
                 */
                private Object invoke(float p1, Continuation<? super Boolean> p2) {
                    void var2_2;
                    void var1_1;
                    return (this.create(Float.valueOf((float)var1_1), (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                }
            }), (Function0<Unit>)((Function0)() -> DesktopCastManager.volumeSender$lambda$2(l, (DesktopCastManager)object3)));
            ((DesktopCastManager)object3).volumeSender = object2 = dlnaVolumeSender;
            object = dlnaVolumeSender;
        }
        ((DlnaVolumeSender)object).submit((float)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private final DlnaVolumeSender volumeSender() {
        void var1_1;
        DlnaVolumeSender it;
        DlnaVolumeSender dlnaVolumeSender;
        long generation2 = this.castGeneration;
        DlnaVolumeSender dlnaVolumeSender2 = this.volumeSender;
        if (dlnaVolumeSender2 != null && (dlnaVolumeSender = this.volumeSenderGeneration == generation2 ? dlnaVolumeSender2 : null) != null) {
            DlnaVolumeSender generation2 = dlnaVolumeSender;
            return generation2;
        }
        DlnaVolumeSender dlnaVolumeSender3 = this.volumeSender;
        if (dlnaVolumeSender3 != null) {
            dlnaVolumeSender3.close();
        }
        this.volumeSenderGeneration = generation2;
        this.volumeSender = it = (dlnaVolumeSender2 = new DlnaVolumeSender(this.mainScope, (Function2<? super Float, ? super Continuation<? super Boolean>, ? extends Object>)((Function2)new /* invalid duplicate definition of identical inner class */), (Function0<Unit>)((Function0)() -> DesktopCastManager.volumeSender$lambda$2((long)var1_1, this))));
        return dlnaVolumeSender2;
    }

    /*
     * WARNING - void declaration
     */
    public final void setMuted(boolean muted) {
        void var1_1;
        void var2_2;
        CastPlaybackState castPlaybackState;
        CastPlaybackState nextValue$iv;
        Object prevValue$iv;
        if (((CastPlaybackState)this._playback.getValue()).getMuted() == null || !((CastPlaybackState)this._playback.getValue()).getPhase().getCanControl()) {
            return;
        }
        long generation = this.castGeneration;
        this.lastVolumeWriteAt = System.nanoTime() / 1000000L;
        MutableStateFlow<CastPlaybackState> $this$update$iv = this._playback;
        while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = CastPlaybackState.copy$default$6550aa16(castPlaybackState = (CastPlaybackState)prevValue$iv, null, null, false, null, 0L, 0L, null, null, null, muted, 511)))) {
        }
        BuildersKt.launch$default((CoroutineScope)this.ioScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (long)var2_2, (boolean)var1_1, null){
            private Mutex L$0$5f790d9c;
            private DesktopCastManager L$1$5f790d9c;
            private long J$0;
            private boolean Z$0;
            private int label;
            private /* synthetic */ DesktopCastManager this$0;
            private /* synthetic */ long $generation;
            private /* synthetic */ boolean $muted;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$generation = var2_2;
                this.$muted = $muted;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        var2_5 = DesktopCastManager.access$getDlnaCommands$p(this.this$0);
                        var4_6 = this.$generation;
                        var3_7 = this.this$0;
                        var6_8 = this.$muted;
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = var3_7;
                        this.J$0 = var4_6;
                        this.Z$0 = var6_8;
                        this.label = 1;
                        if ($this$withLock_u24default$iv.lock(null, (Continuation)this) == var7_4) {
                            return var7_4;
                        }
                        ** GOTO lbl23
                    }
                    case 1: {
                        var6_8 = this.Z$0;
                        var4_6 = this.J$0;
                        var3_7 = this.L$1$5f790d9c;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
lbl23:
                        // 2 sources

                        try {
                            if (var4_6 != DesktopCastManager.access$getCastGeneration$p(var3_7)) ** GOTO lbl-1000
                            v0 = DesktopCastManager.access$getChromecast$p(var3_7);
                            if (v0 != null ? v0.setMuted(var6_8 != false) : DesktopCastManager.access$getDlnaController$p(var3_7).setMute(var6_8 != false)) {
                                v1 = true;
                            } else lbl-1000:
                            // 2 sources

                            {
                                v1 = false;
                            }
                            $result = v1;
                        }
                        catch (Throwable $result) {
                            var2_5.unlock(null);
                            throw $result;
                        }
                        $this$withLock_u24default$iv.unlock(null);
                        this.L$0$5f790d9c = null;
                        this.L$1$5f790d9c = null;
                        this.Z$0 = var1_2;
                        this.label = 2;
                        if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)DesktopCastManager.access$getMainDispatcher$p(this.this$0)), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$generation, this.this$0, success != false, null){
                            private int label;
                            private /* synthetic */ long $generation;
                            private /* synthetic */ DesktopCastManager this$0;
                            private /* synthetic */ boolean $success;
                            {
                                void var3_2;
                                void var1_1;
                                this.$generation = var1_1;
                                this.this$0 = var3_2;
                                this.$success = $success;
                                super(2, $completion);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)$result);
                                if (this.$generation != DesktopCastManager.access$getCastGeneration$p(this.this$0)) {
                                    return Unit.INSTANCE;
                                }
                                DesktopCastManager.access$setLastVolumeWriteAt$p(this.this$0, DesktopCastManager.access$nowMs(this.this$0));
                                if (!this.$success) {
                                    CastPlaybackState castPlaybackState;
                                    void var2_2;
                                    MutableStateFlow $this$update$iv = DesktopCastManager.access$get_playback$p(this.this$0);
                                    do {
                                        Object prevValue$iv = $this$update$iv.getValue();
                                        castPlaybackState = (CastPlaybackState)prevValue$iv;
                                        CastPlaybackState nextValue$iv = CastPlaybackState.copy$default$6550aa16(castPlaybackState, null, null, false, null, 0L, 0L, null, null, null, null, 511);
                                    } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)castPlaybackState));
                                    DesktopCastManager.access$get_error$p(this.this$0).setValue((Object)"Este televisor no permite silenciar.");
                                }
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var2_2;
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this)) == var7_4) {
                            return var7_4;
                        }
                        ** GOTO lbl46
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)var1_1);
lbl46:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void prepareEpisodeChange(String mediaKey) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)mediaKey, (String)"mediaKey");
        ChromecastClient session = this.chromecast;
        if (session == null || ((Boolean)session.getLost().getValue()).booleanValue() || !((CastPlaybackState)this._playback.getValue()).getPhase().getCanControl() && ((CastPlaybackState)this._playback.getValue()).getPhase() != CastPhase.FINISHED) {
            this.stop();
        } else {
            void var2_2;
            long l = this.castGeneration;
            this.castGeneration = l + 1L;
            Job job2 = this.loadTimeoutJob;
            if (job2 != null) {
                Job.cancel$default((Job)job2, null, (int)1, null);
            }
            this.stopPositionPolling();
            DlnaVolumeSender dlnaVolumeSender = this.volumeSender;
            if (dlnaVolumeSender != null) {
                dlnaVolumeSender.close();
            }
            this.volumeSender = null;
            this.dlnaSeek.reset();
            this.pendingResume = null;
            var2_2.stopMedia();
            this._isCasting.setValue((Object)Boolean.FALSE);
            this._castIsPlaying.setValue((Object)Boolean.FALSE);
        }
        CastPhase castPhase = CastPhase.PREPARING;
        this._playback.setValue((Object)new CastPlaybackState((String)var1_1, null, true, castPhase, 0L, 0L, null, null, null, null, 1010));
    }

    private final void stopPositionPolling() {
        Job job2 = this.connectionWatchJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.connectionWatchJob = null;
        Job job3 = this.pollingJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        this.pollingJob = null;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void close() {
        void var1_1;
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.stop();
        this.stopDiscovery();
        Job pendingStop = this.stopJob;
        BuildersKt.launch$default((CoroutineScope)this.ioScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Job)var1_1, this, null){
            private int label;
            private /* synthetic */ Job $pendingStop;
            private /* synthetic */ DesktopCastManager this$0;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$pendingStop = var1_1;
                this.this$0 = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        Job job2 = this.$pendingStop;
                        if (job2 == null) break;
                        this.label = 1;
                        if (job2.join((Continuation)this) != object) break;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        break;
                    }
                }
                DesktopCastManager.access$getProxyServer$p(this.this$0).stop();
                Job.cancel$default((Job)((Job)DesktopCastManager.access$getManagerJob$p(this.this$0)), null, (int)1, null);
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    private static final ChromecastClient _init_$lambda$0(CoroutineScope it) {
        CoroutineScope coroutineScope;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return new ChromecastClient(coroutineScope, null, 0L, 0L, 0L, 0L, 62);
    }

    private static final Unit ssdpDiscovery$lambda$0$0() {
        return Unit.INSTANCE;
    }

    private static final Function0 ssdpDiscovery$lambda$0() {
        return DesktopCastManager::ssdpDiscovery$lambda$0$0;
    }

    private static final Flow dlnaScanner$lambda$0(DesktopCastManager this$0) {
        Flow[] flowArray = this$0;
        Iterable iterable = DesktopCastSupportKt.localIpv4Addresses();
        Object object = iterable;
        iterable = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
        object = object.iterator();
        while (object.hasNext()) {
            Object object2 = object.next();
            object2 = (Inet4Address)object2;
            Iterable iterable2 = iterable;
            iterable2.add(new SsdpDiscovery(DesktopCastManager::lanSsdpLocations$lambda$0$0, () -> DesktopCastManager.lanSsdpLocations$lambda$0$1(object2), null, 4).locations());
        }
        iterable = (Collection)((iterable = (Collection)((List)iterable)).isEmpty() ? CollectionsKt.listOf(flowArray.ssdpDiscovery.locations()) : iterable);
        object = iterable;
        flowArray = iterable.toArray(new Flow[0]);
        return FlowKt.merge((Flow[])Arrays.copyOf(flowArray, flowArray.length));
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

    private static final DatagramSocket lanMdnsEndpoints$lambda$0$0(Inet4Address $address) {
        return DesktopCastSupportKt.multicastSocketOn($address);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit startDiscovery$lambda$0(DesktopCastManager this$0, long $generation, String location, DlnaDevice device) {
        void var3_2;
        DesktopCastManager desktopCastManager;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)location, (String)"location");
        Intrinsics.checkNotNullParameter((Object)device, (String)"device");
        BuildersKt.launch$default((CoroutineScope)this$0.mainScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((long)var1_1, desktopCastManager, (String)var3_2, device, null){
            private int label;
            private /* synthetic */ long $generation;
            private /* synthetic */ DesktopCastManager this$0;
            private /* synthetic */ String $location;
            private /* synthetic */ DlnaDevice $device;
            {
                void var3_2;
                void var1_1;
                this.$generation = var1_1;
                this.this$0 = var3_2;
                this.$location = $location;
                this.$device = $device;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                if (this.$generation != DesktopCastManager.access$getDiscoveryGeneration$p(this.this$0)) {
                    return Unit.INSTANCE;
                }
                ((Map)DesktopCastManager.access$getDiscoveredDevices$p(this.this$0)).put(this.$location, this.$device);
                DesktopCastManager.access$updateDevices(this.this$0);
                return Unit.INSTANCE;
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit startDiscovery$lambda$1(DesktopCastManager this$0, Exception error) {
        void var1_1;
        Object object;
        CastDiscoveryState this_$iv$iv;
        void $this$iv;
        Intrinsics.checkNotNullParameter((Object)error, (String)"error");
        Logger logger = this$0.log;
        $this$iv.getTag();
        error = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Error;
        this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
        MutableStateFlow<CastDiscoveryState> $this$update$iv = this$0._discovery;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            this_$iv$iv = (CastDiscoveryState)prevValue$iv;
            CastDiscoveryState nextValue$iv = CastDiscoveryState.copy$default$367c8d68(this_$iv$iv, false, false, null, "No se pudo buscar por DLNA. Pulsa \u00abBuscar de nuevo\u00bb.", 7);
        } while (!$this$update$iv.compareAndSet(object, (Object)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean castToDlna$lambda$0$0(long $generation, DesktopCastManager this$0) {
        void var2_1;
        return $generation == var2_1.castGeneration;
    }

    private static final boolean play$lambda$1(DlnaController $this$dlnaCommand) {
        DlnaController dlnaController;
        Intrinsics.checkNotNullParameter((Object)$this$dlnaCommand, (String)"$this$dlnaCommand");
        return dlnaController.play();
    }

    private static final boolean pause$lambda$1(DlnaController $this$dlnaCommand) {
        DlnaController dlnaController;
        Intrinsics.checkNotNullParameter((Object)$this$dlnaCommand, (String)"$this$dlnaCommand");
        return dlnaController.pause();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit volumeSender$lambda$2(long $generation, DesktopCastManager this$0) {
        if ($generation == this$0.castGeneration) {
            void var2_2;
            CastPlaybackState castPlaybackState;
            void var1_3;
            this$0.lastVolumeWriteAt = System.nanoTime() / 1000000L;
            MutableStateFlow<CastPlaybackState> $this$update$iv = this$0._playback;
            do {
                Object prevValue$iv = $this$update$iv.getValue();
                castPlaybackState = (CastPlaybackState)prevValue$iv;
                CastPlaybackState nextValue$iv = CastPlaybackState.copy$default$6550aa16(castPlaybackState, null, null, false, null, 0L, 0L, null, null, null, null, 895);
            } while (!$this$update$iv.compareAndSet((Object)var1_3, (Object)castPlaybackState));
            var2_2._error.setValue((Object)"Este televisor no permite cambiar el volumen.");
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$probeDevice(DesktopCastManager $this, String location, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.probeDevice((String)var1_1, (Continuation<? super DlnaDevice>)var2_2);
    }

    public static final /* synthetic */ CastTiming access$getTiming$p(DesktopCastManager $this) {
        return $this.timing;
    }

    public static final /* synthetic */ long access$getDiscoveryGeneration$p(DesktopCastManager $this) {
        return $this.discoveryGeneration;
    }

    public static final /* synthetic */ MutableStateFlow access$get_discovery$p(DesktopCastManager $this) {
        return $this._discovery;
    }

    public static final /* synthetic */ Function0 access$getChromecastEndpoints$p(DesktopCastManager $this) {
        return $this.chromecastEndpoints;
    }

    public static final /* synthetic */ Flow access$lanMdnsEndpoints(DesktopCastManager $this) {
        Flow[] flowArray = DesktopCastSupportKt.localIpv4Addresses();
        Object object = flowArray;
        flowArray = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)flowArray, (int)10));
        object = object.iterator();
        while (object.hasNext()) {
            Object object2 = object.next();
            object2 = (Inet4Address)object2;
            Flow[] flowArray2 = flowArray;
            flowArray2.add(new MdnsCastDiscovery(() -> DesktopCastManager.lanMdnsEndpoints$lambda$0$0(object2), null, 0L, 0, 14).endpoints());
        }
        flowArray = (Collection)((flowArray = (Collection)((List)flowArray)).isEmpty() ? CollectionsKt.listOf(new MdnsCastDiscovery(null, null, 0L, 0, 15).endpoints()) : flowArray);
        object = flowArray;
        flowArray = flowArray.toArray(new Flow[0]);
        return FlowKt.merge((Flow[])Arrays.copyOf(flowArray, flowArray.length));
    }

    public static final /* synthetic */ Logger access$getLog$p(DesktopCastManager $this) {
        return $this.log;
    }

    public static final /* synthetic */ CoroutineDispatcher access$getMainDispatcher$p(DesktopCastManager $this) {
        return $this.mainDispatcher;
    }

    public static final /* synthetic */ ConcurrentHashMap access$getChromecastDevices$p(DesktopCastManager $this) {
        return $this.chromecastDevices;
    }

    public static final /* synthetic */ void access$updateDevices(DesktopCastManager $this) {
        $this.updateDevices();
    }

    public static final /* synthetic */ long access$getCastGeneration$p(DesktopCastManager $this) {
        return $this.castGeneration;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$failCast(DesktopCastManager $this, String message) {
        void var1_1;
        $this.failCast((String)var1_1);
    }

    public static final /* synthetic */ HlsProxyServer access$getProxyServer$p(DesktopCastManager $this) {
        return $this.proxyServer;
    }

    public static final /* synthetic */ Job access$getStopJob$p(DesktopCastManager $this) {
        return $this.stopJob;
    }

    public static final /* synthetic */ Function1 access$getLocalAddressFor$p(DesktopCastManager $this) {
        return $this.localAddressFor;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$castToChromecast(DesktopCastManager $this, ChromecastEndpoint endpoint, String proxyUrl, String title, long positionMs, long generation, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.castToChromecast((ChromecastEndpoint)var1_1, (String)var2_2, (String)var3_3, positionMs, generation, (Continuation<? super Unit>)$completion);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$castToDlna(DesktopCastManager $this, DlnaDevice device, String proxyUrl, String title, long generation, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.castToDlna((DlnaDevice)var1_1, (String)var2_2, (String)var3_3, generation, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Mutex access$getDlnaCommands$p(DesktopCastManager $this) {
        return $this.dlnaCommands;
    }

    public static final /* synthetic */ DlnaController access$getDlnaController$p(DesktopCastManager $this) {
        return $this.dlnaController;
    }

    public static final /* synthetic */ MutableStateFlow access$get_playback$p(DesktopCastManager $this) {
        return $this._playback;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$startPositionPolling(DesktopCastManager $this, long generation) {
        void var1_1;
        void var4_3 = var1_1;
        DesktopCastManager desktopCastManager = $this;
        desktopCastManager.stopPositionPolling();
        Ref.LongRef longRef = new Ref.LongRef();
        new Ref.LongRef().element = System.nanoTime() / 1000000L;
        desktopCastManager.connectionWatchJob = BuildersKt.launch$default((CoroutineScope)desktopCastManager.mainScope, null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
        desktopCastManager.pollingJob = BuildersKt.launch$default((CoroutineScope)desktopCastManager.ioScope, null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    public static final /* synthetic */ String access$chromecastErrorMessage(DesktopCastManager $this, Exception error) {
        String string2;
        Exception exception = error;
        switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{ChromecastException.class, SocketTimeoutException.class, ConnectException.class}, (Object)exception, 0)) {
            case 0: {
                string2 = exception.getMessage();
                if (string2 != null) break;
                return "El dispositivo no pudo reproducir el v\u00eddeo.";
            }
            case 1: 
            case 2: {
                return "No se pudo conectar con el dispositivo. Comprueba que est\u00e1 encendido y en la misma red.";
            }
            default: {
                string2 = "No se pudo reproducir en el dispositivo. Int\u00e9ntalo de nuevo.";
            }
        }
        return string2;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$setChromecast$p(DesktopCastManager $this, ChromecastClient chromecastClient) {
        void var1_1;
        $this.chromecast = var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$setActiveChromecastEndpoint$p(DesktopCastManager $this, ChromecastEndpoint chromecastEndpoint) {
        void var1_1;
        $this.activeChromecastEndpoint = var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$startChromecastPolling(DesktopCastManager $this, long generation, ChromecastClient client) {
        void var1_1;
        void var3_3;
        void var1_2 = var3_3;
        void var5_4 = var1_1;
        DesktopCastManager desktopCastManager = $this;
        desktopCastManager.stopPositionPolling();
        desktopCastManager.pollingJob = BuildersKt.launch$default((CoroutineScope)desktopCastManager.ioScope, null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    public static final /* synthetic */ DlnaSeekTracker access$getDlnaSeek$p(DesktopCastManager $this) {
        return $this.dlnaSeek;
    }

    public static final /* synthetic */ long access$nowMs(DesktopCastManager $this) {
        return System.nanoTime() / 1000000L;
    }

    public static final /* synthetic */ long access$getLastVolumeWriteAt$p(DesktopCastManager $this) {
        return $this.lastVolumeWriteAt;
    }

    public static final /* synthetic */ MutableStateFlow access$get_error$p(DesktopCastManager $this) {
        return $this._error;
    }

    public static final /* synthetic */ Job access$getLoadTimeoutJob$p(DesktopCastManager $this) {
        return $this.loadTimeoutJob;
    }

    public static final /* synthetic */ boolean access$getUserPaused$p(DesktopCastManager $this) {
        return $this.userPaused;
    }

    public static final /* synthetic */ void access$stopPositionPolling(DesktopCastManager $this) {
        $this.stopPositionPolling();
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$performSeek(DesktopCastManager $this, DlnaSeekTracker.Request request2) {
        void var1_1;
        DesktopCastManager desktopCastManager = $this;
        desktopCastManager.dlnaSeek.sent((DlnaSeekTracker.Request)var1_1, System.nanoTime() / 1000000L);
        ChromecastClient chromecastClient = desktopCastManager.chromecast;
        if (chromecastClient != null) {
            chromecastClient.seek(var1_1.getTargetMs());
        } else {
            desktopCastManager.dlnaController.seek(var1_1.getTargetMs());
        }
        desktopCastManager.dlnaSeek.completed((DlnaSeekTracker.Request)var1_1, System.nanoTime() / 1000000L);
    }

    public static final /* synthetic */ DlnaSeekTracker.Request access$getPendingResume$p(DesktopCastManager $this) {
        return $this.pendingResume;
    }

    public static final /* synthetic */ void access$setPendingResume$p(DesktopCastManager $this, DlnaSeekTracker.Request request2) {
        $this.pendingResume = null;
    }

    public static final /* synthetic */ Companion access$getCompanion$p() {
        return Companion;
    }

    public static final /* synthetic */ ChromecastClient access$getChromecast$p(DesktopCastManager $this) {
        return $this.chromecast;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$setLastVolumeWriteAt$p(DesktopCastManager $this, long l) {
        void var1_1;
        $this.lastVolumeWriteAt = var1_1;
    }

    public static final /* synthetic */ CompletableJob access$getManagerJob$p(DesktopCastManager $this) {
        return $this.managerJob;
    }

    public static final /* synthetic */ ConcurrentHashMap access$getDiscoveredDevices$p(DesktopCastManager $this) {
        return $this.discoveredDevices;
    }

    static {
        CastPhase[] castPhaseArray = new CastPhase[4];
        Object[] objectArray = castPhaseArray;
        castPhaseArray[0] = CastPhase.PLAYING;
        objectArray[1] = CastPhase.PAUSED;
        objectArray[2] = CastPhase.BUFFERING;
        objectArray[3] = CastPhase.RECONNECTING;
        ACTIVE_PHASES = SetsKt.setOf((Object[])objectArray);
        String[] stringArray = new String[2];
        objectArray = stringArray;
        stringArray[0] = "PLAYING";
        objectArray[1] = "PAUSED_PLAYBACK";
        LIVE_STATES = SetsKt.setOf((Object[])objectArray);
        String[] stringArray2 = new String[2];
        objectArray = stringArray2;
        stringArray2[0] = "STOPPED";
        objectArray[1] = "NO_MEDIA_PRESENT";
        IDLE_STATES = SetsKt.setOf((Object[])objectArray);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b\u00a8\u0006\u0010"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$Companion;", "", "<init>", "()V", "HLS_MIME", "", "CHROMECAST_HLS_MIME", "ACTIVE_PHASES", "", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPhase;", "getACTIVE_PHASES", "()Ljava/util/Set;", "LIVE_STATES", "getLIVE_STATES", "IDLE_STATES", "getIDLE_STATES", "KawaiiAnimesKMP:composeApp"})
    private static final class Companion {
        private Companion() {
        }

        private static Set<CastPhase> getACTIVE_PHASES() {
            return ACTIVE_PHASES;
        }

        public static Set<String> getLIVE_STATES() {
            return LIVE_STATES;
        }

        public static Set<String> getIDLE_STATES() {
            return IDLE_STATES;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JI\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fH\u00d6\u0081\u0004J\n\u0010 \u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\f\u00a8\u0006!"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$DlnaDevice;", "", "id", "", "name", "locationUrl", "stableId", "manufacturer", "model", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getLocationUrl", "getStableId", "getManufacturer", "getModel", "host", "getHost", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension(value={"SMAP\nDesktopCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastManager.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$DlnaDevice\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,766:1\n1#2:767\n*E\n"})
    private static final class DlnaDevice {
        private final String id;
        private final String name;
        private final String locationUrl;
        private final String stableId;
        private final String manufacturer;
        private final String model;

        /*
         * WARNING - void declaration
         */
        public DlnaDevice(String id, String name, String locationUrl, String stableId, String manufacturer, String model) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)id, (String)"id");
            Intrinsics.checkNotNullParameter((Object)name, (String)"name");
            Intrinsics.checkNotNullParameter((Object)locationUrl, (String)"locationUrl");
            Intrinsics.checkNotNullParameter((Object)stableId, (String)"stableId");
            this.id = var1_1;
            this.name = var2_2;
            this.locationUrl = var3_3;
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
            Object object = this;
            try {
                DlnaDevice $this$_get_host__u24lambda_u240 = object;
                object = Result.constructor-impl((Object)new URI(((DlnaDevice)object).locationUrl).getHost());
            }
            catch (Throwable throwable) {
                object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
            }
            return (String)(Result.isFailure-impl((Object)object) ? null : object);
        }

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

        /*
         * WARNING - void declaration
         */
        private static DlnaDevice copy(String id, String name, String locationUrl, String stableId, String manufacturer, String model) {
            void var3_3;
            void var2_2;
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)id, (String)"id");
            Intrinsics.checkNotNullParameter((Object)name, (String)"name");
            Intrinsics.checkNotNullParameter((Object)locationUrl, (String)"locationUrl");
            Intrinsics.checkNotNullParameter((Object)stableId, (String)"stableId");
            return new DlnaDevice(string2, (String)var1_1, (String)var2_2, (String)var3_3, manufacturer, model);
        }

        private static /* synthetic */ DlnaDevice copy$default$19e4544(DlnaDevice object, String string2, String string3, String string4, String string5, String string6, String string7, int n) {
            if ((n & 1) != 0) {
                string2 = ((DlnaDevice)object).id;
            }
            if ((n & 2) != 0) {
                string3 = ((DlnaDevice)object).name;
            }
            if ((n & 4) != 0) {
                string4 = ((DlnaDevice)object).locationUrl;
            }
            if ((n & 8) != 0) {
                string5 = ((DlnaDevice)object).stableId;
            }
            if ((n & 0x10) != 0) {
                string6 = ((DlnaDevice)object).manufacturer;
            }
            if ((n & 0x20) != 0) {
                string7 = ((DlnaDevice)object).model;
            }
            String string8 = string2;
            String string9 = string3;
            String string10 = string4;
            String string11 = string5;
            String string12 = string6;
            string6 = string7;
            string5 = string12;
            string4 = string11;
            string3 = string10;
            string2 = string9;
            object = string8;
            Intrinsics.checkNotNullParameter((Object)string8, (String)"id");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"name");
            Intrinsics.checkNotNullParameter((Object)string3, (String)"locationUrl");
            Intrinsics.checkNotNullParameter((Object)string4, (String)"stableId");
            return new DlnaDevice((String)object, string2, string3, string4, string5, string6);
        }

        public final String toString() {
            return "DlnaDevice(id=" + this.id + ", name=" + this.name + ", locationUrl=" + this.locationUrl + ", stableId=" + this.stableId + ", manufacturer=" + this.manufacturer + ", model=" + this.model + ")";
        }

        public final int hashCode() {
            int n = this.id.hashCode();
            n = n * 31 + this.name.hashCode();
            n = n * 31 + this.locationUrl.hashCode();
            n = n * 31 + this.stableId.hashCode();
            n = n * 31 + (this.manufacturer == null ? 0 : this.manufacturer.hashCode());
            n = n * 31 + (this.model == null ? 0 : this.model.hashCode());
            return n;
        }

        public final boolean equals(Object other) {
            DlnaDevice dlnaDevice;
            if (this == other) {
                return true;
            }
            if (!(other instanceof DlnaDevice)) {
                return false;
            }
            dlnaDevice = dlnaDevice;
            if (!Intrinsics.areEqual((Object)this.id, (Object)dlnaDevice.id)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.name, (Object)dlnaDevice.name)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.locationUrl, (Object)dlnaDevice.locationUrl)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.stableId, (Object)dlnaDevice.stableId)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.manufacturer, (Object)dlnaDevice.manufacturer)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.model, (Object)dlnaDevice.model);
        }
    }
}

