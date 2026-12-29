package com.darkdeveloper.kawaiianimes.ui.profile;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 com.darkdeveloper.kawaiianimes.ui.profile.ProfileListType[], still in use, count: 1, list:
  (r0v5 com.darkdeveloper.kawaiianimes.ui.profile.ProfileListType[]) from 0x0061: INVOKE (r0v5 com.darkdeveloper.kawaiianimes.ui.profile.ProfileListType[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: ProfileListScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileListType.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "", "title", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "FAVORITES", "WATCHING", "COMPLETED", "WATCH_LATER", "KawaiiAnimesKMP:composeApp"})
public final class ProfileListType {
    FAVORITES("Favoritos"),
    WATCHING("Viendo"),
    COMPLETED("Terminados"),
    WATCH_LATER("Ver Después");

    private final String title;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new ProfileListType[]{FAVORITES, WATCHING, COMPLETED, WATCH_LATER});

    public static ProfileListType[] values() {
        return (ProfileListType[]) $VALUES.clone();
    }

    public static ProfileListType valueOf(String value) {
        return (ProfileListType) Enum.valueOf(ProfileListType.class, value);
    }

    public static EnumEntries<ProfileListType> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ ProfileListType[] $values() {
        return new ProfileListType[]{FAVORITES, WATCHING, COMPLETED, WATCH_LATER};
    }

    private ProfileListType(String title) {
        super($enum$name, $enum$ordinal);
        this.title = title;
    }

    public final String getTitle() {
        return this.title;
    }

    static {
    }
}
