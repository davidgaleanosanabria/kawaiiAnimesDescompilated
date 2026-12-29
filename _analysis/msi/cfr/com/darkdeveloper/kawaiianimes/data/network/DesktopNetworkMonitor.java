/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.SupervisorKt
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.data.network;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.network.DesktopNetworkMonitor;
import com.darkdeveloper.kawaiianimes.data.network.DesktopNetworkMonitorKt;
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
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001b"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/network/DesktopNetworkMonitor;", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "monitoringLock", "", "monitoringClients", "", "monitoringJob", "Lkotlinx/coroutines/Job;", "startMonitoring", "", "stopMonitoring", "refresh", "isOfflineBeforePlayback", "", "readCurrentState", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nDesktopNetworkMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopNetworkMonitor.kt\ncom/darkdeveloper/kawaiianimes/data/network/DesktopNetworkMonitor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n1#2:138\n1#2:153\n777#3:139\n873#3,2:140\n1801#3,10:142\n2199#3:152\n2200#3:154\n1811#3:155\n1550#3:156\n1639#3,5:157\n1745#3:162\n1820#3,3:163\n2091#3,3:166\n2091#3,3:169\n2091#3,3:172\n1550#3:175\n1639#3,2:176\n1745#3:178\n1820#3,3:179\n1641#3,3:182\n*S KotlinDebug\n*F\n+ 1 DesktopNetworkMonitor.kt\ncom/darkdeveloper/kawaiianimes/data/network/DesktopNetworkMonitor\n*L\n93#1:153\n87#1:139\n87#1:140,2\n93#1:142,10\n93#1:152\n93#1:154\n93#1:155\n103#1:156\n103#1:157,5\n107#1:162\n107#1:163,3\n109#1:166,3\n110#1:169,3\n111#1:172,3\n115#1:175\n115#1:176,2\n116#1:178\n116#1:179,3\n115#1:182,3\n*E\n"})
public final class DesktopNetworkMonitor
implements NetworkMonitor {
    private static final Companion Companion;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope((CoroutineContext)SupervisorKt.SupervisorJob$default(null, (int)1, null).plus((CoroutineContext)Dispatchers.getIO()));
    private final MutableStateFlow<NetworkState> _state = StateFlowKt.MutableStateFlow((Object)this.readCurrentState());
    private final StateFlow<NetworkState> state = FlowKt.asStateFlow(this._state);
    private final Object monitoringLock = new Object();
    private int monitoringClients;
    private Job monitoringJob;
    @JvmField
    private static int $stable;
    @Deprecated
    private static long REFRESH_INTERVAL_MS = 5000L;
    private static final List<String> WIFI_INTERFACE_HINTS;
    private static final List<String> CELLULAR_INTERFACE_HINTS;
    private static final List<String> ETHERNET_INTERFACE_HINTS;

    @Override
    public final StateFlow<NetworkState> getState() {
        return this.state;
    }

    @Override
    public final void startMonitoring() {
        Object object = this.monitoringLock;
        synchronized (object) {
            int n = this.monitoringClients;
            this.monitoringClients = n + 1;
            Job job2 = this.monitoringJob;
            boolean bl = job2 != null ? job2.isActive() : false;
            if (bl) {
                return;
            }
            this.refresh();
            this.monitoringJob = BuildersKt.launch$default((CoroutineScope)this.scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
                private int label;
                private /* synthetic */ Object L$0;
                private /* synthetic */ DesktopNetworkMonitor this$0;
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
                    var2_2 = (CoroutineScope)this.L$0;
                    var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
lbl6:
                            // 2 sources

                            while (CoroutineScopeKt.isActive((CoroutineScope)$this$launch)) {
                                this.L$0 = $this$launch;
                                this.label = 1;
                                if (DelayKt.delay((long)5000L, (Continuation)((Continuation)this)) == var3_3) {
                                    return var3_3;
                                }
                                ** GOTO lbl15
                            }
                            break;
                        }
                        case 1: {
                            ResultKt.throwOnFailure((Object)var1_1);
lbl15:
                            // 2 sources

                            this.this$0.refresh();
                            ** GOTO lbl6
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
                    startMonitoring.1.1 var2_2;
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
            return;
        }
    }

    @Override
    public final void stopMonitoring() {
        Object object = this.monitoringLock;
        synchronized (object) {
            this.monitoringClients = RangesKt.coerceAtLeast((int)(this.monitoringClients - 1), (int)0);
            if (this.monitoringClients == 0) {
                Job job2 = this.monitoringJob;
                if (job2 != null) {
                    Job.cancel$default((Job)job2, null, (int)1, null);
                }
                this.monitoringJob = null;
            }
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void refresh() {
        NetworkState newState = this.readCurrentState();
        if (!Intrinsics.areEqual((Object)this._state.getValue(), (Object)newState)) {
            void var1_1;
            this._state.setValue((Object)var1_1);
        }
    }

    @Override
    public final boolean isOfflineBeforePlayback() {
        if (!DesktopPlatform.INSTANCE.isLinux()) {
            return false;
        }
        this.refresh();
        DesktopNetworkMonitor desktopNetworkMonitor = this;
        NetworkState it = (NetworkState)desktopNetworkMonitor.state.getValue();
        return it.isDetermined() && !((NetworkState)((Object)desktopNetworkMonitor)).isAvailable();
    }

    /*
     * WARNING - void declaration
     */
    private final NetworkState readCurrentState() {
        Object object = this;
        try {
            NetworkState networkState;
            Object[] networkInterface;
            Object $this$mapNotNullTo$iv$iv2;
            Object element$iv$iv;
            Object $this$filterTo$iv$iv;
            List list;
            List list2;
            Enumeration<NetworkInterface> enumeration = NetworkInterface.getNetworkInterfaces();
            if (enumeration != null) {
                ArrayList<NetworkInterface> arrayList = Collections.list(enumeration);
                Intrinsics.checkNotNullExpressionValue(arrayList, (String)"list(...)");
                list2 = arrayList;
            } else {
                list2 = list = null;
            }
            if (list2 == null) {
                list = CollectionsKt.emptyList();
            }
            object = list;
            Iterable iterable = object;
            Iterable destination$iv$iv = new ArrayList();
            Iterator iterator = $this$filterTo$iv$iv.iterator();
            while (iterator.hasNext()) {
                element$iv$iv = iterator.next();
                NetworkInterface it = (NetworkInterface)element$iv$iv;
                if (!(it.isUp() && !it.isLoopback() && !it.isVirtual())) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            object = (List)destination$iv$iv;
            $this$filterTo$iv$iv = (Iterable)object;
            destination$iv$iv = $this$filterTo$iv$iv;
            Iterable<Pair> destination$iv$iv2 = new ArrayList();
            element$iv$iv = $this$mapNotNullTo$iv$iv2;
            for (Object $this$mapNotNullTo$iv$iv2 : element$iv$iv) {
                Pair it$iv$iv;
                object = $this$mapNotNullTo$iv$iv2;
                networkInterface = (Object[])$this$mapNotNullTo$iv$iv2;
                Intrinsics.checkNotNull((Object)networkInterface);
                List addresses = DesktopNetworkMonitorKt.access$usableAddresses((NetworkInterface)networkInterface);
                if ((addresses.isEmpty() ? null : TuplesKt.to((Object)networkInterface, (Object)addresses)) == null) continue;
                it$iv$iv = it$iv$iv;
                destination$iv$iv2.add(it$iv$iv);
            }
            List interfacesWithUsableAddress2 = (List)destination$iv$iv2;
            if (interfacesWithUsableAddress2.isEmpty()) {
                networkState = new NetworkState(false, NetworkTransport.NONE, false, null, 12);
            } else {
                void var3_4;
                Pair $this$flatMapTo$iv$iv;
                NetworkTransport networkTransport;
                boolean bl;
                CharSequence p0;
                Object name;
                Iterator $this$mapTo$iv$iv;
                Iterator networkInterface2;
                Object $this$flatMapTo$iv$iv2;
                $this$filterTo$iv$iv = interfacesWithUsableAddress2;
                destination$iv$iv2 = $this$filterTo$iv$iv;
                Object destination$iv$iv3 = new ArrayList();
                $this$flatMapTo$iv$iv2 = $this$flatMapTo$iv$iv2.iterator();
                while ($this$flatMapTo$iv$iv2.hasNext()) {
                    $this$filterTo$iv$iv = $this$flatMapTo$iv$iv2.next();
                    networkInterface = (Pair)$this$filterTo$iv$iv;
                    networkInterface2 = (NetworkInterface)networkInterface.component1();
                    Object[] objectArray = new String[2];
                    networkInterface = objectArray;
                    objectArray[0] = ((NetworkInterface)((Object)networkInterface2)).getName();
                    networkInterface[1] = ((NetworkInterface)((Object)networkInterface2)).getDisplayName();
                    Iterable list$iv$iv = CollectionsKt.listOf((Object[])networkInterface);
                    CollectionsKt.addAll((Collection)destination$iv$iv3, (Iterable)list$iv$iv);
                }
                Iterable $this$map$iv = CollectionsKt.filterNotNull((Iterable)((List)destination$iv$iv3));
                $this$flatMapTo$iv$iv2 = $this$map$iv;
                destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                while ($this$mapTo$iv$iv.hasNext()) {
                    Object item$iv$iv = $this$mapTo$iv$iv.next();
                    String p02 = (String)item$iv$iv;
                    item$iv$iv = destination$iv$iv3;
                    String string2 = p02.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
                    item$iv$iv.add((String)string2);
                }
                List names = (List)destination$iv$iv3;
                Object $this$any$iv = names;
                if (!((Collection)$this$any$iv).isEmpty()) {
                    destination$iv$iv3 = $this$any$iv.iterator();
                    while (destination$iv$iv3.hasNext()) {
                        boolean bl2;
                        networkInterface2 = destination$iv$iv3.next();
                        name = (String)((Object)networkInterface2);
                        $this$any$iv = WIFI_INTERFACE_HINTS;
                        if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
                            networkInterface2 = $this$any$iv.iterator();
                            while (networkInterface2.hasNext()) {
                                $this$any$iv = networkInterface2.next();
                                p0 = (CharSequence)$this$any$iv;
                                if (!StringsKt.contains$default((CharSequence)((CharSequence)name), (CharSequence)p0, (boolean)false, (int)2, null)) continue;
                                bl2 = true;
                                break;
                            }
                        } else {
                            bl2 = false;
                        }
                        if (!bl2) continue;
                        bl = true;
                        break;
                    }
                } else {
                    bl = false;
                }
                if (bl) {
                    networkTransport = NetworkTransport.WIFI;
                } else {
                    boolean bl3;
                    $this$any$iv = names;
                    if (!((Collection)$this$any$iv).isEmpty()) {
                        destination$iv$iv3 = $this$any$iv.iterator();
                        while (destination$iv$iv3.hasNext()) {
                            boolean bl4;
                            networkInterface2 = destination$iv$iv3.next();
                            name = (String)((Object)networkInterface2);
                            $this$any$iv = CELLULAR_INTERFACE_HINTS;
                            if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
                                networkInterface2 = $this$any$iv.iterator();
                                while (networkInterface2.hasNext()) {
                                    $this$any$iv = networkInterface2.next();
                                    p0 = (CharSequence)$this$any$iv;
                                    if (!StringsKt.contains$default((CharSequence)((CharSequence)name), (CharSequence)p0, (boolean)false, (int)2, null)) continue;
                                    bl4 = true;
                                    break;
                                }
                            } else {
                                bl4 = false;
                            }
                            if (!bl4) continue;
                            bl3 = true;
                            break;
                        }
                    } else {
                        bl3 = false;
                    }
                    if (bl3) {
                        networkTransport = NetworkTransport.CELLULAR;
                    } else {
                        boolean bl5;
                        $this$any$iv = names;
                        if (!((Collection)$this$any$iv).isEmpty()) {
                            destination$iv$iv3 = $this$any$iv.iterator();
                            while (destination$iv$iv3.hasNext()) {
                                boolean bl6;
                                networkInterface2 = destination$iv$iv3.next();
                                name = (String)((Object)networkInterface2);
                                $this$any$iv = ETHERNET_INTERFACE_HINTS;
                                if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
                                    networkInterface2 = $this$any$iv.iterator();
                                    while (networkInterface2.hasNext()) {
                                        $this$any$iv = networkInterface2.next();
                                        p0 = (CharSequence)$this$any$iv;
                                        if (!StringsKt.contains$default((CharSequence)((CharSequence)name), (CharSequence)p0, (boolean)false, (int)2, null)) continue;
                                        bl6 = true;
                                        break;
                                    }
                                } else {
                                    bl6 = false;
                                }
                                if (!bl6) continue;
                                bl5 = true;
                                break;
                            }
                        } else {
                            bl5 = false;
                        }
                        networkTransport = bl5 ? NetworkTransport.ETHERNET : NetworkTransport.OTHER;
                    }
                }
                NetworkTransport transport = networkTransport;
                name = interfacesWithUsableAddress2;
                networkInterface2 = name;
                destination$iv$iv2 = new ArrayList();
                for (List interfacesWithUsableAddress2 : $this$flatMapTo$iv$iv) {
                    void $this$mapTo$iv$iv2;
                    $this$flatMapTo$iv$iv = (Pair)interfacesWithUsableAddress2;
                    NetworkInterface networkInterface3 = (NetworkInterface)$this$flatMapTo$iv$iv.component1();
                    interfacesWithUsableAddress2 = (List)$this$flatMapTo$iv$iv.component2();
                    Iterable $this$map$iv2 = interfacesWithUsableAddress2;
                    destination$iv$iv3 = $this$map$iv2;
                    Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv2, (int)10));
                    for (Object item$iv$iv : $this$mapTo$iv$iv2) {
                        void address;
                        item$iv$iv = (InetAddress)item$iv$iv;
                        Collection collection = destination$iv$iv4;
                        collection.add(networkInterface3.getName() + ":" + address.getHostAddress());
                    }
                    Iterable list$iv$iv = (List)object;
                    CollectionsKt.addAll(destination$iv$iv2, (Iterable)list$iv$iv);
                }
                String identity = CollectionsKt.joinToString$default((Iterable)CollectionsKt.sorted((Iterable)((List)destination$iv$iv2)), (CharSequence)"|", null, null, (int)0, null, null, (int)62, null);
                networkState = new NetworkState(true, (NetworkTransport)((Object)iterable), false, (String)var3_4, 4);
            }
            object = Result.constructor-impl((Object)networkState);
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        return (NetworkState)(Result.exceptionOrNull-impl((Object)object) == null ? object : NetworkState.Companion.getDetermining());
    }

    static {
        new Companion(0);
        Object[] objectArray = new String[4];
        Object[] objectArray2 = objectArray;
        objectArray[0] = "wi-fi";
        objectArray2[1] = "wifi";
        objectArray2[2] = "wlan";
        objectArray2[3] = "airport";
        WIFI_INTERFACE_HINTS = CollectionsKt.listOf((Object[])objectArray2);
        String[] stringArray = new String[3];
        objectArray2 = stringArray;
        stringArray[0] = "wwan";
        objectArray2[1] = "cellular";
        objectArray2[2] = "rmnet";
        CELLULAR_INTERFACE_HINTS = CollectionsKt.listOf((Object[])objectArray2);
        String[] stringArray2 = new String[2];
        objectArray2 = stringArray2;
        stringArray2[0] = "ethernet";
        objectArray2[1] = "eth";
        ETHERNET_INTERFACE_HINTS = CollectionsKt.listOf((Object[])objectArray2);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u000f"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/network/DesktopNetworkMonitor$Companion;", "", "<init>", "()V", "REFRESH_INTERVAL_MS", "", "WIFI_INTERFACE_HINTS", "", "", "getWIFI_INTERFACE_HINTS", "()Ljava/util/List;", "CELLULAR_INTERFACE_HINTS", "getCELLULAR_INTERFACE_HINTS", "ETHERNET_INTERFACE_HINTS", "getETHERNET_INTERFACE_HINTS", "KawaiiAnimesKMP:composeApp"})
    private static final class Companion {
        private Companion() {
        }

        private static List<String> getWIFI_INTERFACE_HINTS() {
            return WIFI_INTERFACE_HINTS;
        }

        private static List<String> getCELLULAR_INTERFACE_HINTS() {
            return CELLULAR_INTERFACE_HINTS;
        }

        private static List<String> getETHERNET_INTERFACE_HINTS() {
            return ETHERNET_INTERFACE_HINTS;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

