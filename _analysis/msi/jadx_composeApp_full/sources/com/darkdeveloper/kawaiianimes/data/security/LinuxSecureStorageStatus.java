package com.darkdeveloper.kawaiianimes.data.security;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v6 com.darkdeveloper.kawaiianimes.data.security.LinuxSecureStorageStatus[], still in use, count: 1, list:
  (r0v6 com.darkdeveloper.kawaiianimes.data.security.LinuxSecureStorageStatus[]) from 0x006c: INVOKE (r0v6 com.darkdeveloper.kawaiianimes.data.security.LinuxSecureStorageStatus[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/LinuxSecureStorageStatus.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/LinuxSecureStorageStatus;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_APPLICABLE", "CHECKING", "KEYRING_AVAILABLE", "TOOL_MISSING", "USING_LOCAL_FALLBACK", "KawaiiAnimesKMP:composeApp"})
public final class LinuxSecureStorageStatus {
    NOT_APPLICABLE,
    CHECKING,
    KEYRING_AVAILABLE,
    TOOL_MISSING,
    USING_LOCAL_FALLBACK;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new LinuxSecureStorageStatus[]{NOT_APPLICABLE, CHECKING, KEYRING_AVAILABLE, TOOL_MISSING, USING_LOCAL_FALLBACK});

    public static LinuxSecureStorageStatus[] values() {
        return (LinuxSecureStorageStatus[]) $VALUES.clone();
    }

    public static LinuxSecureStorageStatus valueOf(String value) {
        return (LinuxSecureStorageStatus) Enum.valueOf(LinuxSecureStorageStatus.class, value);
    }

    private static EnumEntries<LinuxSecureStorageStatus> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ LinuxSecureStorageStatus[] $values() {
        return new LinuxSecureStorageStatus[]{NOT_APPLICABLE, CHECKING, KEYRING_AVAILABLE, TOOL_MISSING, USING_LOCAL_FALLBACK};
    }

    private LinuxSecureStorageStatus() {
        super($enum$name, $enum$ordinal);
    }

    static {
    }
}
