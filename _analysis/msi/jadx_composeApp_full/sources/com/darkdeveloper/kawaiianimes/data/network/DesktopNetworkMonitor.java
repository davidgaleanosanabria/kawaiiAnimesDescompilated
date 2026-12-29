package com.darkdeveloper.kawaiianimes.data.network;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkMonitor;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkState;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkTransport;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: DesktopNetworkMonitor.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/network/DesktopNetworkMonitor.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/network/DesktopNetworkMonitor;", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "monitoringLock", "", "monitoringClients", "", "monitoringJob", "Lkotlinx/coroutines/Job;", "startMonitoring", "", "stopMonitoring", "refresh", "isOfflineBeforePlayback", "", "readCurrentState", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDesktopNetworkMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopNetworkMonitor.kt\ncom/darkdeveloper/kawaiianimes/data/network/DesktopNetworkMonitor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n1#2:138\n1#2:153\n777#3:139\n873#3,2:140\n1801#3,10:142\n2199#3:152\n2200#3:154\n1811#3:155\n1550#3:156\n1639#3,5:157\n1745#3:162\n1820#3,3:163\n2091#3,3:166\n2091#3,3:169\n2091#3,3:172\n1550#3:175\n1639#3,2:176\n1745#3:178\n1820#3,3:179\n1641#3,3:182\n*S KotlinDebug\n*F\n+ 1 DesktopNetworkMonitor.kt\ncom/darkdeveloper/kawaiianimes/data/network/DesktopNetworkMonitor\n*L\n93#1:153\n87#1:139\n87#1:140,2\n93#1:142,10\n93#1:152\n93#1:154\n93#1:155\n103#1:156\n103#1:157,5\n107#1:162\n107#1:163,3\n109#1:166,3\n110#1:169,3\n111#1:172,3\n115#1:175\n115#1:176,2\n116#1:178\n116#1:179,3\n115#1:182,3\n*E\n"})
public final class DesktopNetworkMonitor implements NetworkMonitor {
    private static final Companion Companion = null;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    private final MutableStateFlow<NetworkState> _state = StateFlowKt.MutableStateFlow(readCurrentState());
    private final StateFlow<NetworkState> state = FlowKt.asStateFlow(this._state);
    private final Object monitoringLock = new Object();
    private int monitoringClients;
    private Job monitoringJob;

    @JvmField
    private static int $stable;

    @Deprecated
    private static long REFRESH_INTERVAL_MS = 5000;
    private static final List<String> WIFI_INTERFACE_HINTS;
    private static final List<String> CELLULAR_INTERFACE_HINTS;
    private static final List<String> ETHERNET_INTERFACE_HINTS;

    @Override // com.darkdeveloper.kawaiianimes.domain.service.NetworkMonitor
    public final StateFlow<NetworkState> getState() {
        return this.state;
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.service.NetworkMonitor
    public final void startMonitoring() {
        synchronized (this.monitoringLock) {
            this.monitoringClients++;
            Job job = this.monitoringJob;
            boolean z = job != null && job.isActive();
            if (z) {
                return;
            }
            refresh();
            this.monitoringJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new DesktopNetworkMonitor$startMonitoring$1$1(this, null), 3, (Object) null);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.service.NetworkMonitor
    public final void stopMonitoring() {
        synchronized (this.monitoringLock) {
            this.monitoringClients = RangesKt.coerceAtLeast(this.monitoringClients - 1, 0);
            if (this.monitoringClients == 0) {
                Job job = this.monitoringJob;
                if (job != null) {
                    Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.monitoringJob = null;
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.service.NetworkMonitor
    public final void refresh() {
        NetworkState newState = readCurrentState();
        if (!Intrinsics.areEqual(this._state.getValue(), newState)) {
            this._state.setValue(newState);
        }
    }

    private final NetworkState readCurrentState() {
        Object obj;
        Object determining;
        Iterable iterableEmptyList;
        boolean z;
        boolean z2;
        boolean z3;
        NetworkTransport networkTransport;
        boolean z4;
        boolean z5;
        NetworkState networkState;
        boolean z6;
        try {
            Result.Companion companion = Result.Companion;
            DesktopNetworkMonitor desktopNetworkMonitor = this;
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                Iterable list = Collections.list(networkInterfaces);
                Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                iterableEmptyList = (List) list;
            } else {
                iterableEmptyList = null;
            }
            if (iterableEmptyList == null) {
                iterableEmptyList = CollectionsKt.emptyList();
            }
            Iterable $this$filterTo$iv$iv = iterableEmptyList;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                NetworkInterface it = (NetworkInterface) element$iv$iv;
                if ((!it.isUp() || it.isLoopback() || it.isVirtual()) ? false : true) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable<NetworkInterface> $this$mapNotNullTo$iv$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            for (NetworkInterface networkInterface : $this$mapNotNullTo$iv$iv) {
                Intrinsics.checkNotNull(networkInterface);
                List addresses = DesktopNetworkMonitorKt.usableAddresses(networkInterface);
                Pair pair = addresses.isEmpty() ? null : TuplesKt.to(networkInterface, addresses);
                if (pair != null) {
                    destination$iv$iv2.add(pair);
                }
            }
            List interfacesWithUsableAddress = (List) destination$iv$iv2;
            if (interfacesWithUsableAddress.isEmpty()) {
                networkState = new NetworkState(false, NetworkTransport.NONE, false, null, 12);
            } else {
                List $this$flatMapTo$iv$iv = interfacesWithUsableAddress;
                Collection destination$iv$iv3 = new ArrayList();
                Iterator it2 = $this$flatMapTo$iv$iv.iterator();
                while (it2.hasNext()) {
                    NetworkInterface networkInterface2 = (NetworkInterface) ((Pair) it2.next()).component1();
                    Iterable list$iv$iv = CollectionsKt.listOf(new String[]{networkInterface2.getName(), networkInterface2.getDisplayName()});
                    CollectionsKt.addAll(destination$iv$iv3, list$iv$iv);
                }
                Iterable $this$map$iv = CollectionsKt.filterNotNull((List) destination$iv$iv3);
                Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    String p0 = (String) item$iv$iv;
                    String lowerCase = p0.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    destination$iv$iv4.add(lowerCase);
                }
                Iterable names = (List) destination$iv$iv4;
                Iterable $this$any$iv = names;
                if (((Collection) $this$any$iv).isEmpty()) {
                    z = false;
                    break;
                }
                Iterator it3 = $this$any$iv.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z = false;
                        break;
                    }
                    String name = (String) it3.next();
                    Iterable $this$any$iv2 = WIFI_INTERFACE_HINTS;
                    if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                        Iterator it4 = $this$any$iv2.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                z6 = false;
                                break;
                            }
                            CharSequence p1 = (CharSequence) it4.next();
                            if (StringsKt.contains$default(name, p1, false, 2, (Object) null)) {
                                z6 = true;
                                break;
                            }
                        }
                    } else {
                        z6 = false;
                        break;
                        break;
                    }
                    if (z6) {
                        z = true;
                        break;
                    }
                }
                if (z) {
                    networkTransport = NetworkTransport.WIFI;
                } else {
                    Iterable $this$any$iv3 = names;
                    if (((Collection) $this$any$iv3).isEmpty()) {
                        z2 = false;
                        break;
                    }
                    Iterator it5 = $this$any$iv3.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            z2 = false;
                            break;
                        }
                        String name2 = (String) it5.next();
                        Iterable $this$any$iv4 = CELLULAR_INTERFACE_HINTS;
                        if (!($this$any$iv4 instanceof Collection) || !((Collection) $this$any$iv4).isEmpty()) {
                            Iterator it6 = $this$any$iv4.iterator();
                            while (true) {
                                if (!it6.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                CharSequence p2 = (CharSequence) it6.next();
                                if (StringsKt.contains$default(name2, p2, false, 2, (Object) null)) {
                                    z5 = true;
                                    break;
                                }
                            }
                        } else {
                            z5 = false;
                            break;
                            break;
                        }
                        if (z5) {
                            z2 = true;
                            break;
                        }
                    }
                    if (z2) {
                        networkTransport = NetworkTransport.CELLULAR;
                    } else {
                        Iterable $this$any$iv5 = names;
                        if (((Collection) $this$any$iv5).isEmpty()) {
                            z3 = false;
                            break;
                        }
                        Iterator it7 = $this$any$iv5.iterator();
                        while (true) {
                            if (!it7.hasNext()) {
                                z3 = false;
                                break;
                            }
                            String name3 = (String) it7.next();
                            Iterable $this$any$iv6 = ETHERNET_INTERFACE_HINTS;
                            if (!($this$any$iv6 instanceof Collection) || !((Collection) $this$any$iv6).isEmpty()) {
                                Iterator it8 = $this$any$iv6.iterator();
                                while (true) {
                                    if (!it8.hasNext()) {
                                        z4 = false;
                                        break;
                                    }
                                    CharSequence p3 = (CharSequence) it8.next();
                                    if (StringsKt.contains$default(name3, p3, false, 2, (Object) null)) {
                                        z4 = true;
                                        break;
                                    }
                                }
                            } else {
                                z4 = false;
                                break;
                                break;
                            }
                            if (z4) {
                                z3 = true;
                                break;
                            }
                        }
                        networkTransport = z3 ? NetworkTransport.ETHERNET : NetworkTransport.OTHER;
                    }
                }
                NetworkTransport transport = networkTransport;
                List<Pair> $this$flatMapTo$iv$iv2 = interfacesWithUsableAddress;
                Collection destination$iv$iv5 = new ArrayList();
                for (Pair pair2 : $this$flatMapTo$iv$iv2) {
                    NetworkInterface networkInterface3 = (NetworkInterface) pair2.component1();
                    Iterable $this$map$iv2 = (List) pair2.component2();
                    Collection destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    for (Object item$iv$iv2 : $this$map$iv2) {
                        InetAddress address = (InetAddress) item$iv$iv2;
                        destination$iv$iv6.add(networkInterface3.getName() + ":" + address.getHostAddress());
                    }
                    Iterable list$iv$iv2 = (List) destination$iv$iv6;
                    CollectionsKt.addAll(destination$iv$iv5, list$iv$iv2);
                }
                String identity = CollectionsKt.joinToString$default(CollectionsKt.sorted((List) destination$iv$iv5), "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                networkState = new NetworkState(true, transport, false, identity, 4);
            }
            obj = Result.constructor-impl(networkState);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = obj;
        if (Result.exceptionOrNull-impl(obj2) == null) {
            determining = obj2;
        } else {
            NetworkState.Companion companion3 = NetworkState.INSTANCE;
            determining = NetworkState.Companion.getDetermining();
        }
        return (NetworkState) determining;
    }

    /* JADX INFO: compiled from: DesktopNetworkMonitor.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/network/DesktopNetworkMonitor$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/network/DesktopNetworkMonitor$Companion;", "", "<init>", "()V", "REFRESH_INTERVAL_MS", "", "WIFI_INTERFACE_HINTS", "", "", "getWIFI_INTERFACE_HINTS", "()Ljava/util/List;", "CELLULAR_INTERFACE_HINTS", "getCELLULAR_INTERFACE_HINTS", "ETHERNET_INTERFACE_HINTS", "getETHERNET_INTERFACE_HINTS", "KawaiiAnimesKMP:composeApp"})
    private static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        private static List<String> getWIFI_INTERFACE_HINTS() {
            return DesktopNetworkMonitor.WIFI_INTERFACE_HINTS;
        }

        private static List<String> getCELLULAR_INTERFACE_HINTS() {
            return DesktopNetworkMonitor.CELLULAR_INTERFACE_HINTS;
        }

        private static List<String> getETHERNET_INTERFACE_HINTS() {
            return DesktopNetworkMonitor.ETHERNET_INTERFACE_HINTS;
        }
    }

    static {
        new Companion((byte) 0);
        WIFI_INTERFACE_HINTS = CollectionsKt.listOf(new String[]{"wi-fi", "wifi", "wlan", "airport"});
        CELLULAR_INTERFACE_HINTS = CollectionsKt.listOf(new String[]{"wwan", "cellular", "rmnet"});
        ETHERNET_INTERFACE_HINTS = CollectionsKt.listOf(new String[]{"ethernet", "eth"});
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.service.NetworkMonitor
    public final boolean isOfflineBeforePlayback() {
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        if (!DesktopPlatform.isLinux()) {
            return false;
        }
        refresh();
        NetworkState it = (NetworkState) this.state.getValue();
        return it.isDetermined() && !it.isAvailable();
    }
}
