/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.SetsKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.domain.cast;

import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u000f\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPhase;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "PREPARING", "CONNECTING", "LOADING", "PLAYING", "PAUSED", "BUFFERING", "RECONNECTING", "FINISHED", "STOPPED", "FAILED", "ownsPlayback", "", "getOwnsPlayback", "()Z", "canControl", "getCanControl", "KawaiiAnimesKMP:composeApp"})
public final class CastPhase
extends Enum<CastPhase> {
    public static final /* enum */ CastPhase IDLE = new CastPhase();
    public static final /* enum */ CastPhase PREPARING = new CastPhase();
    public static final /* enum */ CastPhase CONNECTING = new CastPhase();
    public static final /* enum */ CastPhase LOADING = new CastPhase();
    public static final /* enum */ CastPhase PLAYING = new CastPhase();
    public static final /* enum */ CastPhase PAUSED = new CastPhase();
    public static final /* enum */ CastPhase BUFFERING = new CastPhase();
    public static final /* enum */ CastPhase RECONNECTING = new CastPhase();
    public static final /* enum */ CastPhase FINISHED = new CastPhase();
    public static final /* enum */ CastPhase STOPPED = new CastPhase();
    public static final /* enum */ CastPhase FAILED = new CastPhase();
    private static final /* synthetic */ CastPhase[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private CastPhase() {
        void var2_2;
        void var1_1;
    }

    public final boolean getOwnsPlayback() {
        CastPhase[] castPhaseArray = new CastPhase[3];
        CastPhase[] castPhaseArray2 = castPhaseArray;
        castPhaseArray[0] = IDLE;
        castPhaseArray2[1] = STOPPED;
        castPhaseArray2[2] = FAILED;
        return !SetsKt.setOf((Object[])castPhaseArray2).contains((Object)this);
    }

    public final boolean getCanControl() {
        CastPhase[] castPhaseArray = new CastPhase[3];
        CastPhase[] castPhaseArray2 = castPhaseArray;
        castPhaseArray[0] = PLAYING;
        castPhaseArray2[1] = PAUSED;
        castPhaseArray2[2] = BUFFERING;
        return SetsKt.setOf((Object[])castPhaseArray2).contains((Object)this);
    }

    public static CastPhase[] values() {
        return (CastPhase[])$VALUES.clone();
    }

    public static CastPhase valueOf(String value) {
        String string2;
        return Enum.valueOf(CastPhase.class, string2);
    }

    private static EnumEntries<CastPhase> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ CastPhase[] $values() {
        CastPhase[] castPhaseArray = new CastPhase[11];
        CastPhase[] castPhaseArray2 = castPhaseArray;
        castPhaseArray[0] = IDLE;
        castPhaseArray2[1] = PREPARING;
        castPhaseArray2[2] = CONNECTING;
        castPhaseArray2[3] = LOADING;
        castPhaseArray2[4] = PLAYING;
        castPhaseArray2[5] = PAUSED;
        castPhaseArray2[6] = BUFFERING;
        castPhaseArray2[7] = RECONNECTING;
        castPhaseArray2[8] = FINISHED;
        castPhaseArray2[9] = STOPPED;
        castPhaseArray2[10] = FAILED;
        return castPhaseArray2;
    }

    static {
        CastPhase[] castPhaseArray = new CastPhase[11];
        CastPhase[] castPhaseArray2 = castPhaseArray;
        castPhaseArray[0] = IDLE;
        castPhaseArray2[1] = PREPARING;
        castPhaseArray2[2] = CONNECTING;
        castPhaseArray2[3] = LOADING;
        castPhaseArray2[4] = PLAYING;
        castPhaseArray2[5] = PAUSED;
        castPhaseArray2[6] = BUFFERING;
        castPhaseArray2[7] = RECONNECTING;
        castPhaseArray2[8] = FINISHED;
        castPhaseArray2[9] = STOPPED;
        castPhaseArray2[10] = FAILED;
        $VALUES = castPhaseArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])castPhaseArray2);
    }
}

