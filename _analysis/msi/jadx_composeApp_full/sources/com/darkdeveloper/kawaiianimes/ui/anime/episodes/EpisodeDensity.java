package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeDensity[], still in use, count: 1, list:
  (r0v4 com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeDensity[]) from 0x005e: INVOKE (r0v4 com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeDensity[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: EpisodeBrowserLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeDensity.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeDensity;", "", "minTileDp", "", "heightDp", "gapDp", "maxColumns", "", "<init>", "(Ljava/lang/String;IFFFI)V", "getMinTileDp", "()F", "getHeightDp", "getGapDp", "getMaxColumns", "()I", "Comfortable", "Compact", "Dense", "KawaiiAnimesKMP:composeApp"})
public final class EpisodeDensity {
    Comfortable(128.0f, 104.0f, 12.0f, 8),
    Compact(92.0f, 70.0f, 10.0f, 11),
    Dense(76.0f, 64.0f, 8.0f, 14);

    private final float minTileDp;
    private final float heightDp;
    private final float gapDp;
    private final int maxColumns;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new EpisodeDensity[]{Comfortable, Compact, Dense});

    public static EpisodeDensity[] values() {
        return (EpisodeDensity[]) $VALUES.clone();
    }

    public static EpisodeDensity valueOf(String value) {
        return (EpisodeDensity) Enum.valueOf(EpisodeDensity.class, value);
    }

    private static EnumEntries<EpisodeDensity> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ EpisodeDensity[] $values() {
        return new EpisodeDensity[]{Comfortable, Compact, Dense};
    }

    private EpisodeDensity(float minTileDp, float heightDp, float gapDp, int maxColumns) {
        super($enum$name, $enum$ordinal);
        this.minTileDp = minTileDp;
        this.heightDp = heightDp;
        this.gapDp = gapDp;
        this.maxColumns = maxColumns;
    }

    public final float getMinTileDp() {
        return this.minTileDp;
    }

    public final float getHeightDp() {
        return this.heightDp;
    }

    public final float getGapDp() {
        return this.gapDp;
    }

    public final int getMaxColumns() {
        return this.maxColumns;
    }

    static {
    }
}
