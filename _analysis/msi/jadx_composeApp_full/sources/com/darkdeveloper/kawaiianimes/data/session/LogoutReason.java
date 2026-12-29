package com.darkdeveloper.kawaiianimes.data.session;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 com.darkdeveloper.kawaiianimes.data.session.LogoutReason[], still in use, count: 1, list:
  (r0v3 com.darkdeveloper.kawaiianimes.data.session.LogoutReason[]) from 0x0033: INVOKE (r0v3 com.darkdeveloper.kawaiianimes.data.session.LogoutReason[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: SessionManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/LogoutReason.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/session/LogoutReason;", "", "<init>", "(Ljava/lang/String;I)V", "USER_INITIATED", "SESSION_EXPIRED", "KawaiiAnimesKMP:composeApp"})
public final class LogoutReason {
    USER_INITIATED,
    SESSION_EXPIRED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new LogoutReason[]{USER_INITIATED, SESSION_EXPIRED});

    public static LogoutReason[] values() {
        return (LogoutReason[]) $VALUES.clone();
    }

    public static LogoutReason valueOf(String value) {
        return (LogoutReason) Enum.valueOf(LogoutReason.class, value);
    }

    private static EnumEntries<LogoutReason> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ LogoutReason[] $values() {
        return new LogoutReason[]{USER_INITIATED, SESSION_EXPIRED};
    }

    private LogoutReason() {
        super($enum$name, $enum$ordinal);
    }

    static {
    }
}
