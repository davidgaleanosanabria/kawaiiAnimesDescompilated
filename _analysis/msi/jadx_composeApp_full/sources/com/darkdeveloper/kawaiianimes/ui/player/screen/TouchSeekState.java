package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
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

/* JADX INFO: compiled from: TouchSeekFeedback.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekState.class */
@Stable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J2\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00160\u001aJ\u0006\u0010\u001b\u001a\u00020\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eÊ\u0001\u0002\b\u001d¨\u0006\u001c"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekState;", "", "timeSource", "Lkotlin/time/TimeSource;", "<init>", "(Lkotlin/time/TimeSource;)V", "lastSeek", "Lkotlin/time/TimeMark;", "<set-?>", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekFeedback;", "feedback", "getFeedback", "()Lcom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekFeedback;", "setFeedback", "(Lcom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekFeedback;)V", "feedback$delegate", "Landroidx/compose/runtime/MutableState;", "canChain", "", "deltaMs", "", "seek", "", "positionMs", "durationMs", "seekTo", "Lkotlin/Function1;", "clear", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/Stable;"})
@SourceDebugExtension({"SMAP\nTouchSeekFeedback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TouchSeekFeedback.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n85#2:94\n117#2,2:95\n1#3:97\n*S KotlinDebug\n*F\n+ 1 TouchSeekFeedback.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekState\n*L\n44#1:94\n44#1:95,2\n*E\n"})
public final class TouchSeekState {
    private final TimeSource timeSource;
    private TimeMark lastSeek;

    /* JADX INFO: renamed from: feedback$delegate, reason: from kotlin metadata */
    private final MutableState feedback;

    @JvmField
    private static int $stable;

    public TouchSeekState() {
        this(null, 1);
    }

    private TouchSeekState(TimeSource timeSource) {
        Intrinsics.checkNotNullParameter(timeSource, "timeSource");
        this.timeSource = timeSource;
        this.feedback = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    private /* synthetic */ TouchSeekState(TimeSource timeSource, int i) {
        this(TimeSource.Monotonic.INSTANCE);
    }

    public final TouchSeekFeedback getFeedback() {
        return (TouchSeekFeedback) this.feedback.getValue();
    }

    private final void setFeedback(TouchSeekFeedback touchSeekFeedback) {
        MutableState $this$setValue$iv = this.feedback;
        $this$setValue$iv.setValue(touchSeekFeedback);
    }

    private boolean canChain(long deltaMs) {
        TimeMark mark;
        TouchSeekFeedback previous = getFeedback();
        if (previous == null || (mark = this.lastSeek) == null) {
            return false;
        }
        return ((previous.getDeltaMs() > 0L ? 1 : (previous.getDeltaMs() == 0L ? 0 : -1)) > 0) == ((deltaMs > 0L ? 1 : (deltaMs == 0L ? 0 : -1)) > 0) && Duration.getInWholeMilliseconds-impl(mark.elapsedNow-UwyO8pc()) < 750;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    private void seek(long deltaMs, long positionMs, long durationMs, Function1<? super Long, Unit> seekTo) {
        TouchSeekFeedback touchSeekFeedback;
        boolean z;
        TimeMark timeMark;
        Intrinsics.checkNotNullParameter(seekTo, "seekTo");
        TouchSeekFeedback feedback = getFeedback();
        if (feedback != null) {
            TouchSeekFeedback feedback2 = getFeedback();
            if (feedback2 == null || (timeMark = this.lastSeek) == null) {
                z = false;
            } else {
                if ((feedback2.getDeltaMs() > 0) != (deltaMs > 0) || Duration.getInWholeMilliseconds-impl(timeMark.elapsedNow-UwyO8pc()) >= 750) {
                    z = false;
                } else {
                    z = true;
                }
            }
            touchSeekFeedback = z ? feedback : null;
        } else {
            touchSeekFeedback = null;
        }
        TouchSeekFeedback previous = touchSeekFeedback;
        long maxPosition = durationMs > 0 ? durationMs : Long.MAX_VALUE;
        long start = RangesKt.coerceIn(previous != null ? previous.getTargetMs() : positionMs, 0L, maxPosition);
        long jCoerceAtMost = deltaMs > 0 ? start + RangesKt.coerceAtMost(deltaMs, maxPosition - start) : RangesKt.coerceAtLeast(start + deltaMs, 0L);
        long target = jCoerceAtMost;
        if (jCoerceAtMost == start) {
            return;
        }
        seekTo.invoke(Long.valueOf(target));
        this.lastSeek = this.timeSource.markNow();
        setFeedback(new TouchSeekFeedback(((previous != null ? previous.getDeltaMs() : 0L) + target) - start, target));
    }

    public final void clear() {
        this.lastSeek = null;
        setFeedback(null);
    }
}
