package com.darkdeveloper.kawaiianimes.data.network;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 com.darkdeveloper.kawaiianimes.data.network.StreamingClientProfile[], still in use, count: 1, list:
  (r0v3 com.darkdeveloper.kawaiianimes.data.network.StreamingClientProfile[]) from 0x0037: INVOKE (r0v3 com.darkdeveloper.kawaiianimes.data.network.StreamingClientProfile[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/network/StreamingClientProfile.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/network/StreamingClientProfile;", "", "userAgent", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getUserAgent", "()Ljava/lang/String;", "MOBILE", "DESKTOP", "KawaiiAnimesKMP:composeApp"})
public final class StreamingClientProfile {
    MOBILE("Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1"),
    DESKTOP("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");

    private final String userAgent;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new StreamingClientProfile[]{MOBILE, DESKTOP});

    public static StreamingClientProfile[] values() {
        return (StreamingClientProfile[]) $VALUES.clone();
    }

    public static StreamingClientProfile valueOf(String value) {
        return (StreamingClientProfile) Enum.valueOf(StreamingClientProfile.class, value);
    }

    private static EnumEntries<StreamingClientProfile> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ StreamingClientProfile[] $values() {
        return new StreamingClientProfile[]{MOBILE, DESKTOP};
    }

    private StreamingClientProfile(String userAgent) {
        super($enum$name, $enum$ordinal);
        this.userAgent = userAgent;
    }

    public final String getUserAgent() {
        return this.userAgent;
    }

    static {
    }
}
