package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: PlaybackLoadingDeadline.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackRebufferDeadline.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\f\u0012\b\b\r\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackRebufferDeadline;", "", "startedNs", "", "<init>", "(J)V", "expired", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackRebufferDeadline$Expiry;", "nowNs", "lastProgressNs", "Expiry", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class PlaybackRebufferDeadline {
    private final long startedNs;

    @JvmField
    private static int $stable;

    private PlaybackRebufferDeadline(long startedNs) {
        this.startedNs = startedNs;
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 com.darkdeveloper.kawaiianimes.ui.player.platform.PlaybackRebufferDeadline$Expiry[], still in use, count: 1, list:
  (r0v3 com.darkdeveloper.kawaiianimes.ui.player.platform.PlaybackRebufferDeadline$Expiry[]) from 0x0033: INVOKE (r0v3 com.darkdeveloper.kawaiianimes.ui.player.platform.PlaybackRebufferDeadline$Expiry[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
    /* JADX INFO: compiled from: PlaybackLoadingDeadline.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackRebufferDeadline$Expiry.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackRebufferDeadline$Expiry;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "MAXIMUM", "KawaiiAnimesKMP:composeApp"})
    public static final class Expiry {
        IDLE,
        MAXIMUM;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new Expiry[]{IDLE, MAXIMUM});

        public static Expiry[] values() {
            return (Expiry[]) $VALUES.clone();
        }

        public static Expiry valueOf(String value) {
            return (Expiry) Enum.valueOf(Expiry.class, value);
        }

        private static EnumEntries<Expiry> getEntries() {
            return $ENTRIES;
        }

        private static final /* synthetic */ Expiry[] $values() {
            return new Expiry[]{IDLE, MAXIMUM};
        }

        private Expiry() {
            super($enum$name, $enum$ordinal);
        }

        static {
        }
    }

    private Expiry expired(long nowNs, long lastProgressNs) {
        if (nowNs - this.startedNs >= 90000000000L) {
            return Expiry.MAXIMUM;
        }
        if (nowNs - Math.max(this.startedNs, lastProgressNs) >= 30000000000L) {
            return Expiry.IDLE;
        }
        return null;
    }
}
