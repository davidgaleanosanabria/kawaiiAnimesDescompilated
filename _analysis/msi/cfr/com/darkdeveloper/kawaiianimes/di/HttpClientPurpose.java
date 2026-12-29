/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.di;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/di/HttpClientPurpose;", "", "<init>", "(Ljava/lang/String;I)V", "STRICT", "STREAMING_COMPATIBILITY", "KawaiiAnimesKMP:composeApp"})
public final class HttpClientPurpose
extends Enum<HttpClientPurpose> {
    public static final /* enum */ HttpClientPurpose STRICT = new HttpClientPurpose();
    public static final /* enum */ HttpClientPurpose STREAMING_COMPATIBILITY = new HttpClientPurpose();
    private static final /* synthetic */ HttpClientPurpose[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private HttpClientPurpose() {
        void var2_2;
        void var1_1;
    }

    public static HttpClientPurpose[] values() {
        return (HttpClientPurpose[])$VALUES.clone();
    }

    public static HttpClientPurpose valueOf(String value) {
        String string2;
        return Enum.valueOf(HttpClientPurpose.class, string2);
    }

    private static EnumEntries<HttpClientPurpose> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ HttpClientPurpose[] $values() {
        HttpClientPurpose[] httpClientPurposeArray = new HttpClientPurpose[2];
        HttpClientPurpose[] httpClientPurposeArray2 = httpClientPurposeArray;
        httpClientPurposeArray[0] = STRICT;
        httpClientPurposeArray2[1] = STREAMING_COMPATIBILITY;
        return httpClientPurposeArray2;
    }

    static {
        HttpClientPurpose[] httpClientPurposeArray = new HttpClientPurpose[2];
        HttpClientPurpose[] httpClientPurposeArray2 = httpClientPurposeArray;
        httpClientPurposeArray[0] = STRICT;
        httpClientPurposeArray2[1] = STREAMING_COMPATIBILITY;
        $VALUES = httpClientPurposeArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])httpClientPurposeArray2);
    }
}

