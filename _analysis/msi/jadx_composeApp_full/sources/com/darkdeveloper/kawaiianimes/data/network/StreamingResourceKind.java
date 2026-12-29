package com.darkdeveloper.kawaiianimes.data.network;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v7 com.darkdeveloper.kawaiianimes.data.network.StreamingResourceKind[], still in use, count: 1, list:
  (r0v7 com.darkdeveloper.kawaiianimes.data.network.StreamingResourceKind[]) from 0x0080: INVOKE (r0v7 com.darkdeveloper.kawaiianimes.data.network.StreamingResourceKind[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: StreamingRequestPolicy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/network/StreamingResourceKind.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/network/StreamingResourceKind;", "", "<init>", "(Ljava/lang/String;I)V", "EMBED", "API", "MASTER_PLAYLIST", "QUALITY_PLAYLIST", "SEGMENT", "ENCRYPTION_KEY", "KawaiiAnimesKMP:composeApp"})
public final class StreamingResourceKind {
    EMBED,
    API,
    MASTER_PLAYLIST,
    QUALITY_PLAYLIST,
    SEGMENT,
    ENCRYPTION_KEY;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new StreamingResourceKind[]{EMBED, API, MASTER_PLAYLIST, QUALITY_PLAYLIST, SEGMENT, ENCRYPTION_KEY});

    public static StreamingResourceKind[] values() {
        return (StreamingResourceKind[]) $VALUES.clone();
    }

    public static StreamingResourceKind valueOf(String value) {
        return (StreamingResourceKind) Enum.valueOf(StreamingResourceKind.class, value);
    }

    private static EnumEntries<StreamingResourceKind> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ StreamingResourceKind[] $values() {
        return new StreamingResourceKind[]{EMBED, API, MASTER_PLAYLIST, QUALITY_PLAYLIST, SEGMENT, ENCRYPTION_KEY};
    }

    private StreamingResourceKind() {
        super($enum$name, $enum$ordinal);
    }

    static {
    }
}
