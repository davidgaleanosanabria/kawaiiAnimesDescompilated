/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.domain.service;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkTransport;", "", "<init>", "(Ljava/lang/String;I)V", "WIFI", "ETHERNET", "CELLULAR", "OTHER", "NONE", "KawaiiAnimesKMP:composeApp"})
public final class NetworkTransport
extends Enum<NetworkTransport> {
    public static final /* enum */ NetworkTransport WIFI = new NetworkTransport();
    public static final /* enum */ NetworkTransport ETHERNET = new NetworkTransport();
    public static final /* enum */ NetworkTransport CELLULAR = new NetworkTransport();
    public static final /* enum */ NetworkTransport OTHER = new NetworkTransport();
    public static final /* enum */ NetworkTransport NONE = new NetworkTransport();
    private static final /* synthetic */ NetworkTransport[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private NetworkTransport() {
        void var2_2;
        void var1_1;
    }

    public static NetworkTransport[] values() {
        return (NetworkTransport[])$VALUES.clone();
    }

    public static NetworkTransport valueOf(String value) {
        String string2;
        return Enum.valueOf(NetworkTransport.class, string2);
    }

    private static EnumEntries<NetworkTransport> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ NetworkTransport[] $values() {
        NetworkTransport[] networkTransportArray = new NetworkTransport[5];
        NetworkTransport[] networkTransportArray2 = networkTransportArray;
        networkTransportArray[0] = WIFI;
        networkTransportArray2[1] = ETHERNET;
        networkTransportArray2[2] = CELLULAR;
        networkTransportArray2[3] = OTHER;
        networkTransportArray2[4] = NONE;
        return networkTransportArray2;
    }

    static {
        NetworkTransport[] networkTransportArray = new NetworkTransport[5];
        NetworkTransport[] networkTransportArray2 = networkTransportArray;
        networkTransportArray[0] = WIFI;
        networkTransportArray2[1] = ETHERNET;
        networkTransportArray2[2] = CELLULAR;
        networkTransportArray2[3] = OTHER;
        networkTransportArray2[4] = NONE;
        $VALUES = networkTransportArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])networkTransportArray2);
    }
}

