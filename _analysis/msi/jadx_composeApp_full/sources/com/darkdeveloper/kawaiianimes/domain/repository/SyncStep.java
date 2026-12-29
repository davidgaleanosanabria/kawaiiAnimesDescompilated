package com.darkdeveloper.kawaiianimes.domain.repository;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v9 com.darkdeveloper.kawaiianimes.domain.repository.SyncStep[], still in use, count: 1, list:
  (r0v9 com.darkdeveloper.kawaiianimes.domain.repository.SyncStep[]) from 0x00aa: INVOKE (r0v9 com.darkdeveloper.kawaiianimes.domain.repository.SyncStep[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: SyncRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/repository/SyncStep.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncStep;", "", "<init>", "(Ljava/lang/String;I)V", "Connecting", "FetchingCatalog", "SavingAnimes", "SavingEpisodes", "SavingPlayers", "SyncingLists", "SyncingProgress", "Done", "KawaiiAnimesKMP:composeApp"})
public final class SyncStep {
    Connecting,
    FetchingCatalog,
    SavingAnimes,
    SavingEpisodes,
    SavingPlayers,
    SyncingLists,
    SyncingProgress,
    Done;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new SyncStep[]{Connecting, FetchingCatalog, SavingAnimes, SavingEpisodes, SavingPlayers, SyncingLists, SyncingProgress, Done});

    public static SyncStep[] values() {
        return (SyncStep[]) $VALUES.clone();
    }

    public static SyncStep valueOf(String value) {
        return (SyncStep) Enum.valueOf(SyncStep.class, value);
    }

    private static EnumEntries<SyncStep> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ SyncStep[] $values() {
        return new SyncStep[]{Connecting, FetchingCatalog, SavingAnimes, SavingEpisodes, SavingPlayers, SyncingLists, SyncingProgress, Done};
    }

    private SyncStep() {
        super($enum$name, $enum$ordinal);
    }

    static {
    }
}
