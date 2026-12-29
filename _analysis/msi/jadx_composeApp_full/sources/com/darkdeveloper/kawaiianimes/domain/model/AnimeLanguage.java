package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage[], still in use, count: 1, list:
  (r0v4 com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage[]) from 0x0070: INVOKE (r0v4 com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: AnimeLanguage.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u00020\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "", "code", "", "displayName", "flagEmoji", "shortName", "primaryColor", "Landroidx/compose/ui/graphics/Color;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getCode", "()Ljava/lang/String;", "getDisplayName", "getFlagEmoji", "getShortName", "getPrimaryColor-0d7_KjU", "()J", "J", "SUBTITULADO", "LATINO", "CASTELLANO", "Companion", "KawaiiAnimesKMP:composeApp"})
public final class AnimeLanguage {
    SUBTITULADO("0", "Subtitulado", "🇯🇵", "SUB", ColorKt.Color(4280391411L)),
    LATINO("1", "Latino", "🇲🇽", "LAT", ColorKt.Color(4283215696L)),
    CASTELLANO("2", "Castellano", "🇪🇸", "CAST", ColorKt.Color(4294940672L));

    private final String code;
    private final String displayName;
    private final String flagEmoji;
    private final String shortName;
    private final long primaryColor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new AnimeLanguage[]{SUBTITULADO, LATINO, CASTELLANO});

    public static AnimeLanguage[] values() {
        return (AnimeLanguage[]) $VALUES.clone();
    }

    public static AnimeLanguage valueOf(String value) {
        return (AnimeLanguage) Enum.valueOf(AnimeLanguage.class, value);
    }

    public static EnumEntries<AnimeLanguage> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ AnimeLanguage[] $values() {
        return new AnimeLanguage[]{SUBTITULADO, LATINO, CASTELLANO};
    }

    private AnimeLanguage(String code, String displayName, String flagEmoji, String shortName, long primaryColor) {
        super($enum$name, $enum$ordinal);
        this.code = code;
        this.displayName = displayName;
        this.flagEmoji = flagEmoji;
        this.shortName = shortName;
        this.primaryColor = primaryColor;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getFlagEmoji() {
        return this.flagEmoji;
    }

    public final String getShortName() {
        return this.shortName;
    }

    /* JADX INFO: renamed from: getPrimaryColor-0d7_KjU, reason: not valid java name */
    public final long m548getPrimaryColor0d7_KjU() {
        return this.primaryColor;
    }

    /* JADX INFO: compiled from: AnimeLanguage.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage$Companion;", "", "<init>", "()V", "fromCode", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "code", "", "", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension({"SMAP\nAnimeLanguage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeLanguage.kt\ncom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static AnimeLanguage fromCode(String code) {
            Object obj;
            Intrinsics.checkNotNullParameter(code, "code");
            for (Object obj2 : AnimeLanguage.getEntries()) {
                if (Intrinsics.areEqual(((AnimeLanguage) obj2).getCode(), code)) {
                    obj = obj2;
                    return (AnimeLanguage) obj;
                }
            }
            obj = null;
            return (AnimeLanguage) obj;
        }

        private static AnimeLanguage fromCode(int code) {
            Object obj;
            for (Object obj2 : AnimeLanguage.getEntries()) {
                if (Intrinsics.areEqual(((AnimeLanguage) obj2).getCode(), String.valueOf(code))) {
                    obj = obj2;
                    return (AnimeLanguage) obj;
                }
            }
            obj = null;
            return (AnimeLanguage) obj;
        }
    }

    static {
    }
}
