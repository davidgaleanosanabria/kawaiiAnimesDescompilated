package com.darkdeveloper.kawaiianimes.data.time;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ElapsedTime.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/time/ElapsedCountdown.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u000e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/time/ElapsedCountdown;", "", "elapsed", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "started", "duration", "start", "", "seconds", "", "remainingSeconds", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class ElapsedCountdown {
    private final Function0<Long> elapsed;
    private long started;
    private long duration;

    @JvmField
    private static int $stable;

    public ElapsedCountdown() {
        this(null, 1);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.time.ElapsedCountdown$1, reason: invalid class name */
    /* JADX INFO: compiled from: ElapsedTime.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/time/ElapsedCountdown$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, ElapsedTime_desktopKt.class, "elapsedRealtimeMillis", "elapsedRealtimeMillis()J", 1);
        }

        private static Long invoke() {
            return Long.valueOf(ElapsedTime_desktopKt.elapsedRealtimeMillis());
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final /* bridge */ /* synthetic */ Object m356invoke() {
            return Long.valueOf(ElapsedTime_desktopKt.elapsedRealtimeMillis());
        }
    }

    public ElapsedCountdown(Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(function0, "elapsed");
        this.elapsed = function0;
    }

    private /* synthetic */ ElapsedCountdown(Function0 function0, int i) {
        this(AnonymousClass1.INSTANCE);
    }

    public final void start(int seconds) {
        this.started = ((Number) this.elapsed.invoke()).longValue();
        this.duration = ((long) RangesKt.coerceAtLeast(seconds, 0)) * 1000;
    }

    public final int remainingSeconds() {
        long passed = RangesKt.coerceAtLeast(((Number) this.elapsed.invoke()).longValue() - this.started, 0L);
        return (int) ((RangesKt.coerceAtLeast(this.duration - passed, 0L) + 999) / 1000);
    }
}
