/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 */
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
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000\u001a\u001e\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\u00a8\u0006\b"}, d2={"hasUsableDesktopNetworkInterface", "", "usableAddresses", "", "Ljava/net/InetAddress;", "kotlin.jvm.PlatformType", "networkInterface", "Ljava/net/NetworkInterface;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nDesktopNetworkMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopNetworkMonitor.kt\ncom/darkdeveloper/kawaiianimes/data/network/DesktopNetworkMonitorKt\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n1578#2,2:138\n832#3:140\n862#3,2:141\n*S KotlinDebug\n*F\n+ 1 DesktopNetworkMonitor.kt\ncom/darkdeveloper/kawaiianimes/data/network/DesktopNetworkMonitorKt\n*L\n27#1:138,2\n34#1:140\n34#1:141,2\n*E\n"})
public final class DesktopNetworkMonitorKt {
    public static final boolean hasUsableDesktopNetworkInterface() {
        Object object;
        try {
            boolean bl;
            block6: {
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
                object = SequencesKt.filter((Sequence)CollectionsKt.asSequence((Iterable)list), DesktopNetworkMonitorKt::hasUsableDesktopNetworkInterface$lambda$0$0);
                object = object.iterator();
                while (object.hasNext()) {
                    Object e = object.next();
                    NetworkInterface networkInterface = (NetworkInterface)e;
                    Intrinsics.checkNotNull((Object)networkInterface);
                    if (!(!((Collection)DesktopNetworkMonitorKt.usableAddresses(e)).isEmpty())) continue;
                    bl = true;
                    break block6;
                }
                bl = false;
            }
            object = Result.constructor-impl((Object)bl);
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        return (Boolean)(Result.exceptionOrNull-impl((Object)object) == null ? object : Boolean.TRUE);
    }

    /*
     * WARNING - void declaration
     */
    private static final List<InetAddress> usableAddresses(NetworkInterface networkInterface) {
        void var1_1;
        Iterator iterator;
        Enumeration<InetAddress> enumeration = ((NetworkInterface)networkInterface).getInetAddresses();
        Intrinsics.checkNotNullExpressionValue(enumeration, (String)"getInetAddresses(...)");
        ArrayList<InetAddress> arrayList = Collections.list(enumeration);
        Intrinsics.checkNotNullExpressionValue(arrayList, (String)"list(...)");
        networkInterface = arrayList;
        Collection destination$iv$iv = new ArrayList();
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            void var2_2;
            void var3_3;
            Object element$iv$iv = iterator.next();
            InetAddress address = (InetAddress)element$iv$iv;
            if (address.isAnyLocalAddress() || address.isLoopbackAddress() || address.isLinkLocalAddress() || var3_3.isMulticastAddress()) continue;
            destination$iv$iv.add(var2_2);
        }
        return (List)var1_1;
    }

    private static final boolean hasUsableDesktopNetworkInterface$lambda$0$0(NetworkInterface it) {
        NetworkInterface networkInterface;
        return it.isUp() && !it.isLoopback() && !networkInterface.isVirtual();
    }

    public static final /* synthetic */ List access$usableAddresses(NetworkInterface networkInterface) {
        return DesktopNetworkMonitorKt.usableAddresses(networkInterface);
    }
}

