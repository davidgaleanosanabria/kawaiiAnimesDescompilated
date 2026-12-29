package com.darkdeveloper.kawaiianimes.data.cast;

import java.io.IOException;
import java.net.DatagramSocket;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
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
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DesktopCastSupport.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastSupportKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000\u001a\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0000\"\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"localIpv4Addresses", "", "Ljava/net/Inet4Address;", "localAddressTowards", "", "host", "multicastSocketOn", "Ljava/net/DatagramSocket;", "address", "DISCARD_PORT", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nDesktopCastSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastSupport.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastSupportKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n777#2:78\n873#2,2:79\n1550#2:81\n1639#2,5:82\n812#2,12:87\n832#2:99\n862#2,2:100\n1#3:102\n*S KotlinDebug\n*F\n+ 1 DesktopCastSupport.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastSupportKt\n*L\n52#1:78\n52#1:79,2\n53#1:81\n53#1:82,5\n54#1:87,12\n55#1:99\n55#1:100,2\n*E\n"})
public final class DesktopCastSupportKt {
    private static final int DISCARD_PORT = 9;

    public static final List<Inet4Address> localIpv4Addresses() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            Intrinsics.checkNotNullExpressionValue(networkInterfaces, "getNetworkInterfaces(...)");
            Iterable list = Collections.list(networkInterfaces);
            Intrinsics.checkNotNullExpressionValue(list, "list(...)");
            Iterable $this$filterTo$iv$iv = (List) list;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                NetworkInterface it = (NetworkInterface) element$iv$iv;
                if (it.isUp() && !it.isLoopback() && it.supportsMulticast()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$flatMapTo$iv$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            Iterator it2 = $this$flatMapTo$iv$iv.iterator();
            while (it2.hasNext()) {
                Enumeration<InetAddress> inetAddresses = ((NetworkInterface) it2.next()).getInetAddresses();
                Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
                Iterable list2 = Collections.list(inetAddresses);
                Intrinsics.checkNotNullExpressionValue(list2, "list(...)");
                Iterable list$iv$iv = (List) list2;
                CollectionsKt.addAll(destination$iv$iv2, list$iv$iv);
            }
            Iterable $this$filterIsInstanceTo$iv$iv = (List) destination$iv$iv2;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv2 : $this$filterIsInstanceTo$iv$iv) {
                if (element$iv$iv2 instanceof Inet4Address) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
            }
            Iterable $this$filterNotTo$iv$iv = (List) destination$iv$iv3;
            Collection destination$iv$iv4 = new ArrayList();
            for (Object element$iv$iv3 : $this$filterNotTo$iv$iv) {
                Inet4Address it3 = (Inet4Address) element$iv$iv3;
                if (!(it3.isLinkLocalAddress() || it3.isLoopbackAddress())) {
                    destination$iv$iv4.add(element$iv$iv3);
                }
            }
            obj = Result.constructor-impl((List) destination$iv$iv4);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (List) (Result.isFailure-impl(obj) ? CollectionsKt.emptyList() : obj);
    }

    public static final String localAddressTowards(String host) {
        Object obj;
        if (host != null) {
            try {
                Result.Companion companion = Result.Companion;
                DatagramSocket datagramSocket = new DatagramSocket();
                try {
                    DatagramSocket socket = datagramSocket;
                    socket.connect(InetAddress.getByName(host), DISCARD_PORT);
                    String hostAddress = socket.getLocalAddress().getHostAddress();
                    CloseableKt.closeFinally(datagramSocket, (Throwable) null);
                    obj = Result.constructor-impl(hostAddress);
                } catch (Throwable th) {
                    CloseableKt.closeFinally(datagramSocket, (Throwable) null);
                    throw th;
                }
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            String it = (String) (Result.isFailure-impl(obj) ? null : obj);
            if (it != null) {
                String str = (!StringsKt.isBlank(it)) && !Intrinsics.areEqual(it, "0.0.0.0") ? it : null;
                String str2 = str;
                if (str != null) {
                    return str2;
                }
            }
        }
        Inet4Address inet4Address = (Inet4Address) CollectionsKt.firstOrNull(localIpv4Addresses());
        String hostAddress2 = inet4Address != null ? inet4Address.getHostAddress() : null;
        if (hostAddress2 == null) {
            throw new IllegalStateException("No hay una dirección de red local".toString());
        }
        return hostAddress2;
    }

    public static final DatagramSocket multicastSocketOn(Inet4Address address) throws IOException {
        Intrinsics.checkNotNullParameter(address, "address");
        MulticastSocket $this$multicastSocketOn_u24lambda_u240 = new MulticastSocket(new InetSocketAddress(address, 0));
        $this$multicastSocketOn_u24lambda_u240.setNetworkInterface(NetworkInterface.getByInetAddress(address));
        $this$multicastSocketOn_u24lambda_u240.setTimeToLive(2);
        return $this$multicastSocketOn_u24lambda_u240;
    }
}
