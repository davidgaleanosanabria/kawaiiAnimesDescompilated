/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.Stable
 *  androidx.compose.runtime.State
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.time.Duration
 *  kotlin.time.TimeMark
 *  kotlin.time.TimeSource
 *  kotlin.time.TimeSource$Monotonic
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import com.darkdeveloper.kawaiianimes.ui.player.screen.TouchSeekFeedback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.time.Duration;
import kotlin.time.TimeMark;
import kotlin.time.TimeSource;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J2\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00160\u001aJ\u0006\u0010\u001b\u001a\u00020\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R/\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u00ca\u0001\u0002\b\u001d\u00a8\u0006\u001c"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekState;", "", "timeSource", "Lkotlin/time/TimeSource;", "<init>", "(Lkotlin/time/TimeSource;)V", "lastSeek", "Lkotlin/time/TimeMark;", "<set-?>", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekFeedback;", "feedback", "getFeedback", "()Lcom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekFeedback;", "setFeedback", "(Lcom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekFeedback;)V", "feedback$delegate", "Landroidx/compose/runtime/MutableState;", "canChain", "", "deltaMs", "", "seek", "", "positionMs", "durationMs", "seekTo", "Lkotlin/Function1;", "clear", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/Stable;"})
@Stable
@SourceDebugExtension(value={"SMAP\nTouchSeekFeedback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TouchSeekFeedback.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n85#2:94\n117#2,2:95\n1#3:97\n*S KotlinDebug\n*F\n+ 1 TouchSeekFeedback.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekState\n*L\n44#1:94\n44#1:95,2\n*E\n"})
public final class TouchSeekState {
    private final TimeSource timeSource;
    private TimeMark lastSeek;
    private final MutableState feedback$delegate;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private TouchSeekState(TimeSource timeSource) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)timeSource, (String)"timeSource");
        this.timeSource = var1_1;
        this.feedback$delegate = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
    }

    private /* synthetic */ TouchSeekState(TimeSource timeSource, int n) {
        timeSource = (TimeSource)TimeSource.Monotonic.INSTANCE;
        this(timeSource);
    }

    public final TouchSeekFeedback getFeedback() {
        State state2 = (State)this.feedback$delegate;
        return (TouchSeekFeedback)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private final void setFeedback(TouchSeekFeedback touchSeekFeedback) {
        void var1_1;
        MutableState mutableState = this.feedback$delegate;
        mutableState.setValue((Object)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private boolean canChain(long deltaMs) {
        void var1_1;
        void var3_2;
        TouchSeekFeedback touchSeekFeedback = this.getFeedback();
        if (touchSeekFeedback == null) {
            return false;
        }
        TouchSeekFeedback previous = touchSeekFeedback;
        TimeMark timeMark = this.lastSeek;
        if (timeMark == null) {
            return false;
        }
        TimeMark mark = timeMark;
        return var3_2.getDeltaMs() > 0L == var1_1 > 0L && Duration.getInWholeMilliseconds-impl((long)mark.elapsedNow-UwyO8pc()) < 750L;
    }

    /*
     * Unable to fully structure code
     */
    private void seek(long deltaMs, long positionMs, long durationMs, Function1<? super Long, Unit> seekTo) {
        block4: {
            block3: {
                Intrinsics.checkNotNullParameter(seekTo, (String)"seekTo");
                v0 = this.getFeedback();
                if (v0 == null) break block3;
                var10_5 = v0;
                var16_6 = deltaMs;
                var8_7 = this;
                v1 = var8_7.getFeedback();
                if (v1 == null) ** GOTO lbl-1000
                var9_8 = v1;
                v2 = var8_7.lastSeek;
                if (v2 == null) ** GOTO lbl-1000
                var8_7 = v2;
                if (var9_8.getDeltaMs() > 0L == var16_6 > 0L && Duration.getInWholeMilliseconds-impl((long)var8_7.elapsedNow-UwyO8pc()) < 750L) {
                    v3 = true;
                } else lbl-1000:
                // 3 sources

                {
                    v3 = false;
                }
                v4 = v3 ? var10_5 : null;
                break block4;
            }
            v4 = null;
        }
        previous = v4;
        maxPosition = durationMs > 0L ? durationMs : 0x7FFFFFFFFFFFFFFFL;
        v5 = previous;
        start = RangesKt.coerceIn((long)(v5 != null ? v5.getTargetMs() : var3_2), (long)0L, (long)maxPosition);
        target = deltaMs > 0L ? start + RangesKt.coerceAtMost((long)deltaMs, (long)(maxPosition - start)) : RangesKt.coerceAtLeast((long)(start + var1_1), (long)0L);
        if (target == start) {
            return;
        }
        seekTo.invoke((Object)target);
        this.lastSeek = this.timeSource.markNow();
        v6 = previous;
        this.setFeedback(new TouchSeekFeedback((v6 != null ? v6.getDeltaMs() : 0L) + target - start, target));
    }

    public final void clear() {
        this.lastSeek = null;
        this.setFeedback(null);
    }

    public TouchSeekState() {
        this(null, 1);
    }
}

