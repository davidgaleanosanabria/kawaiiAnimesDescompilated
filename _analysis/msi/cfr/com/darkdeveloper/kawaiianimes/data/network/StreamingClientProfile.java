/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.data.network;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/network/StreamingClientProfile;", "", "userAgent", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getUserAgent", "()Ljava/lang/String;", "MOBILE", "DESKTOP", "KawaiiAnimesKMP:composeApp"})
public final class StreamingClientProfile
extends Enum<StreamingClientProfile> {
    private final String userAgent;
    public static final /* enum */ StreamingClientProfile MOBILE = new StreamingClientProfile("Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1");
    private static /* enum */ StreamingClientProfile DESKTOP = new StreamingClientProfile("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
    private static final /* synthetic */ StreamingClientProfile[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private StreamingClientProfile(String userAgent) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.userAgent = var3_3;
    }

    public final String getUserAgent() {
        return this.userAgent;
    }

    public static StreamingClientProfile[] values() {
        return (StreamingClientProfile[])$VALUES.clone();
    }

    public static StreamingClientProfile valueOf(String value) {
        String string2;
        return Enum.valueOf(StreamingClientProfile.class, string2);
    }

    private static EnumEntries<StreamingClientProfile> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ StreamingClientProfile[] $values() {
        StreamingClientProfile[] streamingClientProfileArray = new StreamingClientProfile[2];
        StreamingClientProfile[] streamingClientProfileArray2 = streamingClientProfileArray;
        streamingClientProfileArray[0] = MOBILE;
        streamingClientProfileArray2[1] = DESKTOP;
        return streamingClientProfileArray2;
    }

    static {
        StreamingClientProfile[] streamingClientProfileArray = new StreamingClientProfile[2];
        StreamingClientProfile[] streamingClientProfileArray2 = streamingClientProfileArray;
        streamingClientProfileArray[0] = MOBILE;
        streamingClientProfileArray2[1] = DESKTOP;
        $VALUES = streamingClientProfileArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])streamingClientProfileArray2);
    }
}

