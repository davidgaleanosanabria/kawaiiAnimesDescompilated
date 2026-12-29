package com.darkdeveloper.kawaiianimes.domain.model;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v7 com.darkdeveloper.kawaiianimes.domain.model.AnimeType[], still in use, count: 1, list:
  (r0v7 com.darkdeveloper.kawaiianimes.domain.model.AnimeType[]) from 0x008c: INVOKE (r0v7 com.darkdeveloper.kawaiianimes.domain.model.AnimeType[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/AnimeType.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "TV", "MOVIE", "OVA", "ONA", "SPECIAL", "UNKNOWN", "Companion", "KawaiiAnimesKMP:composeApp"})
public final class AnimeType {
    TV("TV"),
    MOVIE("Movie"),
    OVA("OVA"),
    ONA("ONA"),
    SPECIAL("Special"),
    UNKNOWN("Unknown");

    private final String value;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new AnimeType[]{TV, MOVIE, OVA, ONA, SPECIAL, UNKNOWN});

    public static AnimeType[] values() {
        return (AnimeType[]) $VALUES.clone();
    }

    public static AnimeType valueOf(String value) {
        return (AnimeType) Enum.valueOf(AnimeType.class, value);
    }

    public static EnumEntries<AnimeType> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ AnimeType[] $values() {
        return new AnimeType[]{TV, MOVIE, OVA, ONA, SPECIAL, UNKNOWN};
    }

    private AnimeType(String value) {
        super($enum$name, $enum$ordinal);
        this.value = value;
    }

    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: compiled from: Anime.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/AnimeType$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType$Companion;", "", "<init>", "()V", "fromString", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "value", "", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension({"SMAP\nAnime.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Anime.kt\ncom/darkdeveloper/kawaiianimes/domain/model/AnimeType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static AnimeType fromString(String value) {
            Object obj;
            Intrinsics.checkNotNullParameter(value, "value");
            Iterator it = AnimeType.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                Object next = it.next();
                if (StringsKt.equals(((AnimeType) next).getValue(), value, true)) {
                    obj = next;
                    break;
                }
            }
            AnimeType animeType = (AnimeType) obj;
            return animeType == null ? AnimeType.UNKNOWN : animeType;
        }
    }

    static {
    }
}
