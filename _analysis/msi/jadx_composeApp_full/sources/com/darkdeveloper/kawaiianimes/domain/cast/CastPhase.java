package com.darkdeveloper.kawaiianimes.domain.cast;

import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v12 com.darkdeveloper.kawaiianimes.domain.cast.CastPhase[], still in use, count: 1, list:
  (r0v12 com.darkdeveloper.kawaiianimes.domain.cast.CastPhase[]) from 0x00e9: INVOKE (r0v12 com.darkdeveloper.kawaiianimes.domain.cast.CastPhase[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: CastPlaybackState.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/cast/CastPhase.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPhase;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "PREPARING", "CONNECTING", "LOADING", "PLAYING", "PAUSED", "BUFFERING", "RECONNECTING", "FINISHED", "STOPPED", "FAILED", "ownsPlayback", "", "getOwnsPlayback", "()Z", "canControl", "getCanControl", "KawaiiAnimesKMP:composeApp"})
public final class CastPhase {
    IDLE,
    PREPARING,
    CONNECTING,
    LOADING,
    PLAYING,
    PAUSED,
    BUFFERING,
    RECONNECTING,
    FINISHED,
    STOPPED,
    FAILED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new CastPhase[]{IDLE, PREPARING, CONNECTING, LOADING, PLAYING, PAUSED, BUFFERING, RECONNECTING, FINISHED, STOPPED, FAILED});

    public static CastPhase[] values() {
        return (CastPhase[]) $VALUES.clone();
    }

    public static CastPhase valueOf(String value) {
        return (CastPhase) Enum.valueOf(CastPhase.class, value);
    }

    private static EnumEntries<CastPhase> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ CastPhase[] $values() {
        return new CastPhase[]{IDLE, PREPARING, CONNECTING, LOADING, PLAYING, PAUSED, BUFFERING, RECONNECTING, FINISHED, STOPPED, FAILED};
    }

    private CastPhase() {
        super($enum$name, $enum$ordinal);
    }

    public final boolean getOwnsPlayback() {
        return !SetsKt.setOf(new CastPhase[]{IDLE, STOPPED, FAILED}).contains(this);
    }

    public final boolean getCanControl() {
        return SetsKt.setOf(new CastPhase[]{PLAYING, PAUSED, BUFFERING}).contains(this);
    }

    static {
    }
}
