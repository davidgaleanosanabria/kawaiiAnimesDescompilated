package com.darkdeveloper.kawaiianimes.data.network;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: DesktopNetworkMonitor.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/network/DesktopNetworkMonitorKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000\u001a\u001e\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\b"}, d2 = {"hasUsableDesktopNetworkInterface", "", "usableAddresses", "", "Ljava/net/InetAddress;", "kotlin.jvm.PlatformType", "networkInterface", "Ljava/net/NetworkInterface;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nDesktopNetworkMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopNetworkMonitor.kt\ncom/darkdeveloper/kawaiianimes/data/network/DesktopNetworkMonitorKt\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n1578#2,2:138\n832#3:140\n862#3,2:141\n*S KotlinDebug\n*F\n+ 1 DesktopNetworkMonitor.kt\ncom/darkdeveloper/kawaiianimes/data/network/DesktopNetworkMonitorKt\n*L\n27#1:138,2\n34#1:140\n34#1:141,2\n*E\n"})
public final class DesktopNetworkMonitorKt {
    public static final boolean hasUsableDesktopNetworkInterface() {
        Object obj;
        ArrayList arrayListEmptyList;
        boolean z;
        try {
            Result.Companion companion = Result.Companion;
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                ArrayList list = Collections.list(networkInterfaces);
                Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                arrayListEmptyList = list;
            } else {
                arrayListEmptyList = null;
            }
            if (arrayListEmptyList == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            Iterator it = SequencesKt.filter(CollectionsKt.asSequence(arrayListEmptyList), DesktopNetworkMonitorKt::hasUsableDesktopNetworkInterface$lambda$0$0).iterator();
            while (true) {
                if (it.hasNext()) {
                    NetworkInterface networkInterface = (NetworkInterface) it.next();
                    Intrinsics.checkNotNull(networkInterface);
                    if (!usableAddresses(networkInterface).isEmpty()) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            obj = Result.constructor-impl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return ((Boolean) (Result.exceptionOrNull-impl(obj) == null ? obj : Boolean.TRUE)).booleanValue();
    }

    private static final boolean hasUsableDesktopNetworkInterface$lambda$0$0(NetworkInterface it) {
        return (!it.isUp() || it.isLoopback() || it.isVirtual()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<InetAddress> usableAddresses(NetworkInterface networkInterface) {
        Enumeration<InetAddress> inetAddresses = networkInterface.getInetAddresses();
        Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
        Iterable list = Collections.list(inetAddresses);
        Intrinsics.checkNotNullExpressionValue(list, "list(...)");
        Iterable $this$filterNotTo$iv$iv = (List) list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
            InetAddress address = (InetAddress) element$iv$iv;
            if (!(address.isAnyLocalAddress() || address.isLoopbackAddress() || address.isLinkLocalAddress() || address.isMulticastAddress())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }
}
