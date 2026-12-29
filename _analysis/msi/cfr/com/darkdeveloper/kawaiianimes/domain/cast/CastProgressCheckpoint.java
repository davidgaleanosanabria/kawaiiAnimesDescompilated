/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPhase;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPlaybackState;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/cast/CastProgressCheckpoint;", "", "elapsed", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "key", "", "savedAt", "Ljava/lang/Long;", "savedPosition", "shouldSave", "", "previous", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "next", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class CastProgressCheckpoint {
    private final Function0<Long> elapsed;
    private String key;
    private Long savedAt;
    private long savedPosition;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private CastProgressCheckpoint(Function0<Long> elapsed) {
        void var1_1;
        Intrinsics.checkNotNullParameter(elapsed, (String)"elapsed");
        this.elapsed = var1_1;
        this.key = "";
        this.savedPosition = -1L;
    }

    public /* synthetic */ CastProgressCheckpoint(Function0 function0, int n) {
        function0 = 1.INSTANCE;
        this((Function0<Long>)function0);
    }

    /*
     * WARNING - void declaration
     */
    public final boolean shouldSave(CastPlaybackState previous, CastPlaybackState next) {
        block6: {
            void var2_4;
            void var3_6;
            block7: {
                void var1_2;
                Intrinsics.checkNotNullParameter((Object)previous, (String)"previous");
                Intrinsics.checkNotNullParameter((Object)next, (String)"next");
                if (!Intrinsics.areEqual((Object)next.getMediaKey(), (Object)this.key)) {
                    this.key = next.getMediaKey();
                    this.savedAt = null;
                    this.savedPosition = -1L;
                }
                CastPhase[] castPhaseArray = new CastPhase[2];
                CastPhase[] castPhaseArray2 = castPhaseArray;
                castPhaseArray[0] = CastPhase.PLAYING;
                castPhaseArray2[1] = CastPhase.PAUSED;
                if (!SetsKt.setOf((Object[])castPhaseArray2).contains((Object)next.getPhase()) || next.getDurationMs() <= 0L || next.getPositionMs() <= 0L || next.getSeekTargetMs() != null) {
                    return false;
                }
                long now = ((Number)this.elapsed.invoke()).longValue();
                boolean pause = next.getPhase() == CastPhase.PAUSED && previous.getPhase() != CastPhase.PAUSED;
                boolean sought = previous.getSeekTargetMs() != null;
                boolean bl = next.getPositionMs() != this.savedPosition;
                if (!bl) break block6;
                if (this.savedAt == null || pause || var1_2 != false) break block7;
                Long l = this.savedAt;
                if (l == null) {
                    String string2 = "Required value was null.";
                    throw new IllegalArgumentException(string2.toString());
                }
                if (now - ((Number)l).longValue() < 15000L) break block6;
            }
            this.savedAt = (long)var3_6;
            this.savedPosition = var2_4.getPositionMs();
            return true;
        }
        return false;
    }

    public CastProgressCheckpoint() {
        this(null, 1);
    }
}

