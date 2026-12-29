/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.extract;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u000b\u001a\u00020\f8F\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u000ej\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "VIDEO_NOT_FOUND", "SERVER_ERROR", "SERVER_UNREACHABLE", "NETWORK_ERROR", "TIMEOUT", "PARSE_ERROR", "DECRYPTION_ERROR", "shouldSkipServer", "", "getShouldSkipServer", "()Z", "KawaiiAnimesKMP:composeApp"})
public final class ExtractionErrorType
extends Enum<ExtractionErrorType> {
    public static final /* enum */ ExtractionErrorType VIDEO_NOT_FOUND = new ExtractionErrorType();
    public static final /* enum */ ExtractionErrorType SERVER_ERROR = new ExtractionErrorType();
    public static final /* enum */ ExtractionErrorType SERVER_UNREACHABLE = new ExtractionErrorType();
    public static final /* enum */ ExtractionErrorType NETWORK_ERROR = new ExtractionErrorType();
    public static final /* enum */ ExtractionErrorType TIMEOUT = new ExtractionErrorType();
    public static final /* enum */ ExtractionErrorType PARSE_ERROR = new ExtractionErrorType();
    public static final /* enum */ ExtractionErrorType DECRYPTION_ERROR = new ExtractionErrorType();
    private static final /* synthetic */ ExtractionErrorType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private ExtractionErrorType() {
        void var2_2;
        void var1_1;
    }

    private static boolean getShouldSkipServer() {
        return true;
    }

    public static ExtractionErrorType[] values() {
        return (ExtractionErrorType[])$VALUES.clone();
    }

    public static ExtractionErrorType valueOf(String value) {
        String string2;
        return Enum.valueOf(ExtractionErrorType.class, string2);
    }

    private static EnumEntries<ExtractionErrorType> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ ExtractionErrorType[] $values() {
        ExtractionErrorType[] extractionErrorTypeArray = new ExtractionErrorType[7];
        ExtractionErrorType[] extractionErrorTypeArray2 = extractionErrorTypeArray;
        extractionErrorTypeArray[0] = VIDEO_NOT_FOUND;
        extractionErrorTypeArray2[1] = SERVER_ERROR;
        extractionErrorTypeArray2[2] = SERVER_UNREACHABLE;
        extractionErrorTypeArray2[3] = NETWORK_ERROR;
        extractionErrorTypeArray2[4] = TIMEOUT;
        extractionErrorTypeArray2[5] = PARSE_ERROR;
        extractionErrorTypeArray2[6] = DECRYPTION_ERROR;
        return extractionErrorTypeArray2;
    }

    static {
        ExtractionErrorType[] extractionErrorTypeArray = new ExtractionErrorType[7];
        ExtractionErrorType[] extractionErrorTypeArray2 = extractionErrorTypeArray;
        extractionErrorTypeArray[0] = VIDEO_NOT_FOUND;
        extractionErrorTypeArray2[1] = SERVER_ERROR;
        extractionErrorTypeArray2[2] = SERVER_UNREACHABLE;
        extractionErrorTypeArray2[3] = NETWORK_ERROR;
        extractionErrorTypeArray2[4] = TIMEOUT;
        extractionErrorTypeArray2[5] = PARSE_ERROR;
        extractionErrorTypeArray2[6] = DECRYPTION_ERROR;
        $VALUES = extractionErrorTypeArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])extractionErrorTypeArray2);
    }
}

