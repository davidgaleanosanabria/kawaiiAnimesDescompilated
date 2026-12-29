package com.darkdeveloper.kawaiianimes.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 com.darkdeveloper.kawaiianimes.utils.DesktopOperatingSystem[], still in use, count: 1, list:
  (r0v5 com.darkdeveloper.kawaiianimes.utils.DesktopOperatingSystem[]) from 0x0059: INVOKE (r0v5 com.darkdeveloper.kawaiianimes.utils.DesktopOperatingSystem[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries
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
/* JADX INFO: compiled from: DesktopPlatform.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem;", "", "<init>", "(Ljava/lang/String;I)V", "WINDOWS", "MACOS", "LINUX", "UNKNOWN", "Companion", "KawaiiAnimesKMP:composeApp"})
public final class DesktopOperatingSystem {
    WINDOWS,
    MACOS,
    LINUX,
    UNKNOWN;


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    public static DesktopOperatingSystem[] values() {
        return (DesktopOperatingSystem[]) $VALUES.clone();
    }

    public static DesktopOperatingSystem valueOf(String value) {
        return (DesktopOperatingSystem) Enum.valueOf(DesktopOperatingSystem.class, value);
    }

    private DesktopOperatingSystem() {
        super($enum$name, $enum$ordinal);
    }

    /* JADX INFO: compiled from: DesktopPlatform.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem$Companion;", "", "<init>", "()V", "fromOsName", "Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem;", "osName", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }
    }

    static {
        EnumEntriesKt.enumEntries(new DesktopOperatingSystem[]{WINDOWS, MACOS, LINUX, UNKNOWN});
        INSTANCE = new Companion((byte) 0);
    }
}
