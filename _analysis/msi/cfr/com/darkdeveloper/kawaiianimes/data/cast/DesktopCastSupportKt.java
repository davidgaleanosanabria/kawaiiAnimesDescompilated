/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.io.CloseableKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.data.cast;

import java.io.Closeable;
import java.net.DatagramSocket;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000\u001a\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0000\"\u000e\u0010\t\u001a\u00020\nX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"localIpv4Addresses", "", "Ljava/net/Inet4Address;", "localAddressTowards", "", "host", "multicastSocketOn", "Ljava/net/DatagramSocket;", "address", "DISCARD_PORT", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nDesktopCastSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastSupport.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastSupportKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n777#2:78\n873#2,2:79\n1550#2:81\n1639#2,5:82\n812#2,12:87\n832#2:99\n862#2,2:100\n1#3:102\n*S KotlinDebug\n*F\n+ 1 DesktopCastSupport.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DesktopCastSupportKt\n*L\n52#1:78\n52#1:79,2\n53#1:81\n53#1:82,5\n54#1:87,12\n55#1:99\n55#1:100,2\n*E\n"})
public final class DesktopCastSupportKt {
    private static final int DISCARD_PORT = 9;

    /*
     * WARNING - void declaration
     */
    public static final List<Inet4Address> localIpv4Addresses() {
        Object object;
        Iterable iterable;
        try {
            Object $this$filterIsInstanceTo$iv$iv;
            Object $this$flatMapTo$iv$iv;
            Object it;
            Object element$iv$iv;
            Object $this$filterTo$iv$iv;
            Enumeration<NetworkInterface> enumeration = NetworkInterface.getNetworkInterfaces();
            Intrinsics.checkNotNullExpressionValue(enumeration, (String)"getNetworkInterfaces(...)");
            ArrayList<NetworkInterface> arrayList = Collections.list(enumeration);
            Intrinsics.checkNotNullExpressionValue(arrayList, (String)"list(...)");
            iterable = arrayList;
            object = iterable;
            Iterable destination$iv$iv = new ArrayList();
            $this$filterTo$iv$iv = $this$filterTo$iv$iv.iterator();
            while ($this$filterTo$iv$iv.hasNext()) {
                element$iv$iv = $this$filterTo$iv$iv.next();
                it = (NetworkInterface)element$iv$iv;
                if (!(((NetworkInterface)it).isUp() && !((NetworkInterface)it).isLoopback() && ((NetworkInterface)it).supportsMulticast())) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            destination$iv$iv = (List)destination$iv$iv;
            $this$filterTo$iv$iv = destination$iv$iv;
            destination$iv$iv = new ArrayList();
            $this$flatMapTo$iv$iv = $this$flatMapTo$iv$iv.iterator();
            while ($this$flatMapTo$iv$iv.hasNext()) {
                element$iv$iv = $this$flatMapTo$iv$iv.next();
                it = (NetworkInterface)element$iv$iv;
                Enumeration<InetAddress> enumeration2 = ((NetworkInterface)it).getInetAddresses();
                Intrinsics.checkNotNullExpressionValue(enumeration2, (String)"getInetAddresses(...)");
                ArrayList<InetAddress> arrayList2 = Collections.list(enumeration2);
                Intrinsics.checkNotNullExpressionValue(arrayList2, (String)"list(...)");
                Iterable list$iv$iv = arrayList2;
                CollectionsKt.addAll(destination$iv$iv, (Iterable)list$iv$iv);
            }
            destination$iv$iv = (List)destination$iv$iv;
            $this$flatMapTo$iv$iv = destination$iv$iv;
            destination$iv$iv = new ArrayList();
            $this$filterIsInstanceTo$iv$iv = $this$filterIsInstanceTo$iv$iv.iterator();
            while ($this$filterIsInstanceTo$iv$iv.hasNext()) {
                element$iv$iv = $this$filterIsInstanceTo$iv$iv.next();
                if (!(element$iv$iv instanceof Inet4Address)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            destination$iv$iv = (List)destination$iv$iv;
            $this$filterIsInstanceTo$iv$iv = destination$iv$iv;
            destination$iv$iv = new ArrayList();
            object = object.iterator();
            while (object.hasNext()) {
                void var2_3;
                void var3_4;
                element$iv$iv = object.next();
                it = (Inet4Address)element$iv$iv;
                if (((Inet4Address)it).isLinkLocalAddress() || var3_4.isLoopbackAddress()) continue;
                destination$iv$iv.add(var2_3);
            }
            object = Result.constructor-impl((Object)iterable);
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        iterable = CollectionsKt.emptyList();
        return (List)(Result.isFailure-impl((Object)object) ? iterable : object);
    }

    public static final String localAddressTowards(String host) {
        Object object;
        block9: {
            Object object2;
            Object object3;
            if (host == null) break block9;
            try {
                String string2;
                object3 = new DatagramSocket();
                object2 = null;
                try {
                    DatagramSocket socket = (DatagramSocket)object3;
                    socket.connect(InetAddress.getByName((String)object), 9);
                    string2 = ((DatagramSocket)((Object)string2)).getLocalAddress().getHostAddress();
                }
                catch (Throwable throwable) {
                    try {
                        object = throwable;
                        object2 = throwable;
                        throw object;
                    }
                    catch (Throwable throwable2) {
                        CloseableKt.closeFinally((Closeable)object3, (Throwable)object2);
                        throw throwable2;
                    }
                }
                CloseableKt.closeFinally((Closeable)object3, null);
                object = Result.constructor-impl((Object)string2);
            }
            catch (Throwable throwable) {
                object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
            }
            object = (String)(Result.isFailure-impl((Object)object) ? null : object);
            if (object != null) {
                Object it = object3 = object;
                object = !StringsKt.isBlank((CharSequence)((CharSequence)object3)) && !Intrinsics.areEqual((Object)object2, (Object)"0.0.0.0") ? object3 : null;
                if (object != null) {
                    object2 = object;
                    return object2;
                }
            }
        }
        Inet4Address inet4Address = (Inet4Address)CollectionsKt.firstOrNull(DesktopCastSupportKt.localIpv4Addresses());
        String string3 = inet4Address != null ? inet4Address.getHostAddress() : null;
        if (string3 == null) {
            object = "No hay una direcci\u00f3n de red local";
            throw new IllegalStateException(object.toString());
        }
        return string3;
    }

    /*
     * WARNING - void declaration
     */
    public static final DatagramSocket multicastSocketOn(Inet4Address address) {
        void var2_2;
        Inet4Address inet4Address;
        MulticastSocket multicastSocket;
        Intrinsics.checkNotNullParameter((Object)address, (String)"address");
        MulticastSocket $this$multicastSocketOn_u24lambda_u240 = multicastSocket = new MulticastSocket(new InetSocketAddress(address, 0));
        multicastSocket.setNetworkInterface(NetworkInterface.getByInetAddress(inet4Address));
        var2_2.setTimeToLive(2);
        return multicastSocket;
    }
}

