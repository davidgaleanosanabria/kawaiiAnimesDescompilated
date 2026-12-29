package com.darkdeveloper.kawaiianimes.domain.model;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus[], still in use, count: 1, list:
  (r0v4 com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus[]) from 0x0049: INVOKE (r0v4 com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: Anime.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/AnimeStatus.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "FINISHED", "AIRING", "PAUSED", "Companion", "KawaiiAnimesKMP:composeApp"})
public final class AnimeStatus {
    FINISHED(0),
    AIRING(1),
    PAUSED(2);

    private final int value;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new AnimeStatus[]{FINISHED, AIRING, PAUSED});

    public static AnimeStatus[] values() {
        return (AnimeStatus[]) $VALUES.clone();
    }

    public static AnimeStatus valueOf(String value) {
        return (AnimeStatus) Enum.valueOf(AnimeStatus.class, value);
    }

    public static EnumEntries<AnimeStatus> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ AnimeStatus[] $values() {
        return new AnimeStatus[]{FINISHED, AIRING, PAUSED};
    }

    private AnimeStatus(int value) {
        super($enum$name, $enum$ordinal);
        this.value = value;
    }

    public final int getValue() {
        return this.value;
    }

    /* JADX INFO: compiled from: Anime.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/AnimeStatus$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus$Companion;", "", "<init>", "()V", "fromInt", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;", "value", "", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension({"SMAP\nAnime.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Anime.kt\ncom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static AnimeStatus fromInt(int value) {
            Object obj;
            Iterator it = AnimeStatus.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                Object next = it.next();
                if (((AnimeStatus) next).getValue() == value) {
                    obj = next;
                    break;
                }
            }
            AnimeStatus animeStatus = (AnimeStatus) obj;
            return animeStatus == null ? AnimeStatus.FINISHED : animeStatus;
        }
    }

    static {
    }
}
