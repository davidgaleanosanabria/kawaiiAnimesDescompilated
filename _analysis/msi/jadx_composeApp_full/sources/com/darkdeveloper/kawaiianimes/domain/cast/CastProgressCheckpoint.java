package com.darkdeveloper.kawaiianimes.domain.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.time.ElapsedTime_desktopKt;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CastProgressCheckpoint.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/cast/CastProgressCheckpoint.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/cast/CastProgressCheckpoint;", "", "elapsed", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "key", "", "savedAt", "Ljava/lang/Long;", "savedPosition", "shouldSave", "", "previous", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "next", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class CastProgressCheckpoint {
    private final Function0<Long> elapsed;
    private String key;
    private Long savedAt;
    private long savedPosition;

    @JvmField
    private static int $stable;

    public CastProgressCheckpoint() {
        this(null, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.domain.cast.CastProgressCheckpoint$1, reason: invalid class name */
    /* JADX INFO: compiled from: CastProgressCheckpoint.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/cast/CastProgressCheckpoint$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, ElapsedTime_desktopKt.class, "elapsedRealtimeMillis", "elapsedRealtimeMillis()J", 1);
        }

        private static Long invoke() {
            return Long.valueOf(ElapsedTime_desktopKt.elapsedRealtimeMillis());
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final /* bridge */ /* synthetic */ Object m545invoke() {
            return Long.valueOf(ElapsedTime_desktopKt.elapsedRealtimeMillis());
        }
    }

    private CastProgressCheckpoint(Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(function0, "elapsed");
        this.elapsed = function0;
        this.key = "";
        this.savedPosition = -1L;
    }

    public /* synthetic */ CastProgressCheckpoint(Function0 function0, int i) {
        this(AnonymousClass1.INSTANCE);
    }

    public final boolean shouldSave(CastPlaybackState previous, CastPlaybackState next) {
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(next, "next");
        if (!Intrinsics.areEqual(next.getMediaKey(), this.key)) {
            this.key = next.getMediaKey();
            this.savedAt = null;
            this.savedPosition = -1L;
        }
        if (!SetsKt.setOf(new CastPhase[]{CastPhase.PLAYING, CastPhase.PAUSED}).contains(next.getPhase()) || next.getDurationMs() <= 0 || next.getPositionMs() <= 0 || next.getSeekTargetMs() != null) {
            return false;
        }
        long now = ((Number) this.elapsed.invoke()).longValue();
        boolean pause = next.getPhase() == CastPhase.PAUSED && previous.getPhase() != CastPhase.PAUSED;
        boolean sought = previous.getSeekTargetMs() != null;
        if (next.getPositionMs() != this.savedPosition) {
            if (this.savedAt != null && !pause && !sought) {
                Long l = this.savedAt;
                if (l == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                if (now - l.longValue() < 15000) {
                    return false;
                }
            }
            this.savedAt = Long.valueOf(now);
            this.savedPosition = next.getPositionMs();
            return true;
        }
        return false;
    }
}
