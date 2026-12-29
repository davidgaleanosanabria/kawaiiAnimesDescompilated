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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/network/StreamingResourceKind;", "", "<init>", "(Ljava/lang/String;I)V", "EMBED", "API", "MASTER_PLAYLIST", "QUALITY_PLAYLIST", "SEGMENT", "ENCRYPTION_KEY", "KawaiiAnimesKMP:composeApp"})
public final class StreamingResourceKind
extends Enum<StreamingResourceKind> {
    public static final /* enum */ StreamingResourceKind EMBED = new StreamingResourceKind();
    public static final /* enum */ StreamingResourceKind API = new StreamingResourceKind();
    public static final /* enum */ StreamingResourceKind MASTER_PLAYLIST = new StreamingResourceKind();
    public static final /* enum */ StreamingResourceKind QUALITY_PLAYLIST = new StreamingResourceKind();
    public static final /* enum */ StreamingResourceKind SEGMENT = new StreamingResourceKind();
    public static final /* enum */ StreamingResourceKind ENCRYPTION_KEY = new StreamingResourceKind();
    private static final /* synthetic */ StreamingResourceKind[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private StreamingResourceKind() {
        void var2_2;
        void var1_1;
    }

    public static StreamingResourceKind[] values() {
        return (StreamingResourceKind[])$VALUES.clone();
    }

    public static StreamingResourceKind valueOf(String value) {
        String string2;
        return Enum.valueOf(StreamingResourceKind.class, string2);
    }

    private static EnumEntries<StreamingResourceKind> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ StreamingResourceKind[] $values() {
        StreamingResourceKind[] streamingResourceKindArray = new StreamingResourceKind[6];
        StreamingResourceKind[] streamingResourceKindArray2 = streamingResourceKindArray;
        streamingResourceKindArray[0] = EMBED;
        streamingResourceKindArray2[1] = API;
        streamingResourceKindArray2[2] = MASTER_PLAYLIST;
        streamingResourceKindArray2[3] = QUALITY_PLAYLIST;
        streamingResourceKindArray2[4] = SEGMENT;
        streamingResourceKindArray2[5] = ENCRYPTION_KEY;
        return streamingResourceKindArray2;
    }

    static {
        StreamingResourceKind[] streamingResourceKindArray = new StreamingResourceKind[6];
        StreamingResourceKind[] streamingResourceKindArray2 = streamingResourceKindArray;
        streamingResourceKindArray[0] = EMBED;
        streamingResourceKindArray2[1] = API;
        streamingResourceKindArray2[2] = MASTER_PLAYLIST;
        streamingResourceKindArray2[3] = QUALITY_PLAYLIST;
        streamingResourceKindArray2[4] = SEGMENT;
        streamingResourceKindArray2[5] = ENCRYPTION_KEY;
        $VALUES = streamingResourceKindArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])streamingResourceKindArray2);
    }
}

