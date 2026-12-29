package com.darkdeveloper.kawaiianimes.ui.player.extract;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v8 com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionErrorType[], still in use, count: 1, list:
  (r0v8 com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionErrorType[]) from 0x0095: INVOKE (r0v8 com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionErrorType[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: ExtractionResult.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionErrorType.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000ej\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "VIDEO_NOT_FOUND", "SERVER_ERROR", "SERVER_UNREACHABLE", "NETWORK_ERROR", "TIMEOUT", "PARSE_ERROR", "DECRYPTION_ERROR", "shouldSkipServer", "", "getShouldSkipServer", "()Z", "KawaiiAnimesKMP:composeApp"})
public final class ExtractionErrorType {
    VIDEO_NOT_FOUND,
    SERVER_ERROR,
    SERVER_UNREACHABLE,
    NETWORK_ERROR,
    TIMEOUT,
    PARSE_ERROR,
    DECRYPTION_ERROR;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new ExtractionErrorType[]{VIDEO_NOT_FOUND, SERVER_ERROR, SERVER_UNREACHABLE, NETWORK_ERROR, TIMEOUT, PARSE_ERROR, DECRYPTION_ERROR});

    public static ExtractionErrorType[] values() {
        return (ExtractionErrorType[]) $VALUES.clone();
    }

    public static ExtractionErrorType valueOf(String value) {
        return (ExtractionErrorType) Enum.valueOf(ExtractionErrorType.class, value);
    }

    private static EnumEntries<ExtractionErrorType> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ ExtractionErrorType[] $values() {
        return new ExtractionErrorType[]{VIDEO_NOT_FOUND, SERVER_ERROR, SERVER_UNREACHABLE, NETWORK_ERROR, TIMEOUT, PARSE_ERROR, DECRYPTION_ERROR};
    }

    private ExtractionErrorType() {
        super($enum$name, $enum$ordinal);
    }

    private static boolean getShouldSkipServer() {
        return true;
    }

    static {
    }
}
