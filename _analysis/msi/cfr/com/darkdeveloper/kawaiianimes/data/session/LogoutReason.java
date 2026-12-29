/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.data.session;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/session/LogoutReason;", "", "<init>", "(Ljava/lang/String;I)V", "USER_INITIATED", "SESSION_EXPIRED", "KawaiiAnimesKMP:composeApp"})
public final class LogoutReason
extends Enum<LogoutReason> {
    public static final /* enum */ LogoutReason USER_INITIATED = new LogoutReason();
    public static final /* enum */ LogoutReason SESSION_EXPIRED = new LogoutReason();
    private static final /* synthetic */ LogoutReason[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private LogoutReason() {
        void var2_2;
        void var1_1;
    }

    public static LogoutReason[] values() {
        return (LogoutReason[])$VALUES.clone();
    }

    public static LogoutReason valueOf(String value) {
        String string2;
        return Enum.valueOf(LogoutReason.class, string2);
    }

    private static EnumEntries<LogoutReason> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ LogoutReason[] $values() {
        LogoutReason[] logoutReasonArray = new LogoutReason[2];
        LogoutReason[] logoutReasonArray2 = logoutReasonArray;
        logoutReasonArray[0] = USER_INITIATED;
        logoutReasonArray2[1] = SESSION_EXPIRED;
        return logoutReasonArray2;
    }

    static {
        LogoutReason[] logoutReasonArray = new LogoutReason[2];
        LogoutReason[] logoutReasonArray2 = logoutReasonArray;
        logoutReasonArray[0] = USER_INITIATED;
        logoutReasonArray2[1] = SESSION_EXPIRED;
        $VALUES = logoutReasonArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])logoutReasonArray2);
    }
}

