package com.darkdeveloper.kawaiianimes.ui.downloads;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v15 com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsCommand[], still in use, count: 1, list:
  (r0v15 com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsCommand[]) from 0x0128: INVOKE (r0v15 com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsCommand[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: DownloadsKeys.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsCommand.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsCommand;", "", "<init>", "(Ljava/lang/String;I)V", "Up", "Down", "Left", "Right", "Activate", "Toggle", "Delete", "DeleteWatched", "DeleteAll", "PauseAll", "ResumeAll", "NextFilter", "PreviousFilter", "Back", "KawaiiAnimesKMP:composeApp"})
public final class DownloadsCommand {
    Up,
    Down,
    Left,
    Right,
    Activate,
    Toggle,
    Delete,
    DeleteWatched,
    DeleteAll,
    PauseAll,
    ResumeAll,
    NextFilter,
    PreviousFilter,
    Back;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new DownloadsCommand[]{Up, Down, Left, Right, Activate, Toggle, Delete, DeleteWatched, DeleteAll, PauseAll, ResumeAll, NextFilter, PreviousFilter, Back});

    public static DownloadsCommand[] values() {
        return (DownloadsCommand[]) $VALUES.clone();
    }

    public static DownloadsCommand valueOf(String value) {
        return (DownloadsCommand) Enum.valueOf(DownloadsCommand.class, value);
    }

    private static EnumEntries<DownloadsCommand> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ DownloadsCommand[] $values() {
        return new DownloadsCommand[]{Up, Down, Left, Right, Activate, Toggle, Delete, DeleteWatched, DeleteAll, PauseAll, ResumeAll, NextFilter, PreviousFilter, Back};
    }

    private DownloadsCommand() {
        super($enum$name, $enum$ordinal);
    }

    static {
    }
}
