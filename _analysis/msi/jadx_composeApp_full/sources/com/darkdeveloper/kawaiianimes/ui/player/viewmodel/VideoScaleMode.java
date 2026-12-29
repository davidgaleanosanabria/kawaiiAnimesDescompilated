package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 com.darkdeveloper.kawaiianimes.ui.player.viewmodel.VideoScaleMode[], still in use, count: 1, list:
  (r0v4 com.darkdeveloper.kawaiianimes.ui.player.viewmodel.VideoScaleMode[]) from 0x004c: INVOKE (r0v4 com.darkdeveloper.kawaiianimes.ui.player.viewmodel.VideoScaleMode[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: PlayerUiState.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "FIT", "FILL", "CROP", "next", "KawaiiAnimesKMP:composeApp"})
public final class VideoScaleMode {
    FIT("Ajustar"),
    FILL("Llenar"),
    CROP("Recortar");

    private final String label;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new VideoScaleMode[]{FIT, FILL, CROP});

    public static VideoScaleMode[] values() {
        return (VideoScaleMode[]) $VALUES.clone();
    }

    public static VideoScaleMode valueOf(String value) {
        return (VideoScaleMode) Enum.valueOf(VideoScaleMode.class, value);
    }

    public static EnumEntries<VideoScaleMode> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ VideoScaleMode[] $values() {
        return new VideoScaleMode[]{FIT, FILL, CROP};
    }

    private VideoScaleMode(String label) {
        super($enum$name, $enum$ordinal);
        this.label = label;
    }

    public final String getLabel() {
        return this.label;
    }

    public final VideoScaleMode next() {
        EnumEntries values = $ENTRIES;
        return (VideoScaleMode) values.get((ordinal() + 1) % values.size());
    }

    static {
    }
}
