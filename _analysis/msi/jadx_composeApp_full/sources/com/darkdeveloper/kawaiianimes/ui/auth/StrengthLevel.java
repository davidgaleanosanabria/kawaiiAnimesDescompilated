package com.darkdeveloper.kawaiianimes.ui.auth;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v6 com.darkdeveloper.kawaiianimes.ui.auth.StrengthLevel[], still in use, count: 1, list:
  (r0v6 com.darkdeveloper.kawaiianimes.ui.auth.StrengthLevel[]) from 0x007b: INVOKE (r0v6 com.darkdeveloper.kawaiianimes.ui.auth.StrengthLevel[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: PasswordStrength.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/StrengthLevel.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/auth/StrengthLevel;", "", "label", "", "filled", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getLabel", "()Ljava/lang/String;", "getFilled", "()I", "Empty", "Weak", "Fair", "Good", "Strong", "KawaiiAnimesKMP:composeApp"})
public final class StrengthLevel {
    Empty("", 0),
    Weak("Débil", 1),
    Fair("Aceptable", 2),
    Good("Buena", 3),
    Strong("Excelente", 4);

    private final String label;
    private final int filled;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new StrengthLevel[]{Empty, Weak, Fair, Good, Strong});

    public static StrengthLevel[] values() {
        return (StrengthLevel[]) $VALUES.clone();
    }

    public static StrengthLevel valueOf(String value) {
        return (StrengthLevel) Enum.valueOf(StrengthLevel.class, value);
    }

    private static EnumEntries<StrengthLevel> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ StrengthLevel[] $values() {
        return new StrengthLevel[]{Empty, Weak, Fair, Good, Strong};
    }

    private StrengthLevel(String label, int filled) {
        super($enum$name, $enum$ordinal);
        this.label = label;
        this.filled = filled;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getFilled() {
        return this.filled;
    }

    static {
    }
}
