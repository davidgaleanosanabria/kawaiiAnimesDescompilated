package com.darkdeveloper.kawaiianimes.ui.points;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PointsLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/DailyProgress.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress;", "", "Loading", "Unavailable", "NotNeeded", "Known", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress$Known;", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress$Loading;", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress$NotNeeded;", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress$Unavailable;", "KawaiiAnimesKMP:composeApp"})
public interface DailyProgress {

    /* JADX INFO: compiled from: PointsLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/DailyProgress$Loading.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress$Loading;", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Loading implements DailyProgress {
        public static final Loading INSTANCE = new Loading();

        @JvmField
        private static int $stable;

        public final String toString() {
            return "Loading";
        }

        public final int hashCode() {
            return -1176142789;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loading)) {
                return false;
            }
            return true;
        }

        private Loading() {
        }
    }

    /* JADX INFO: compiled from: PointsLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/DailyProgress$Unavailable.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress$Unavailable;", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Unavailable implements DailyProgress {
        public static final Unavailable INSTANCE = new Unavailable();

        @JvmField
        private static int $stable;

        public final String toString() {
            return "Unavailable";
        }

        public final int hashCode() {
            return -61416497;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Unavailable)) {
                return false;
            }
            return true;
        }

        private Unavailable() {
        }
    }

    /* JADX INFO: compiled from: PointsLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/DailyProgress$NotNeeded.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress$NotNeeded;", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class NotNeeded implements DailyProgress {
        public static final NotNeeded INSTANCE = new NotNeeded();

        @JvmField
        private static int $stable;

        public final String toString() {
            return "NotNeeded";
        }

        public final int hashCode() {
            return -967865433;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotNeeded)) {
                return false;
            }
            return true;
        }

        private NotNeeded() {
        }
    }

    /* JADX INFO: compiled from: PointsLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/DailyProgress$Known.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011Ê\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress$Known;", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress;", "earned", "", "limit", "<init>", "(II)V", "getEarned", "()I", "getLimit", "fraction", "", "getFraction", "()F", "label", "", "getLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Known implements DailyProgress {
        private final int earned;
        private final int limit;

        @JvmField
        private static int $stable;

        private int component1() {
            return this.earned;
        }

        private int component2() {
            return this.limit;
        }

        private static Known copy(int earned, int limit) {
            return new Known(earned, limit);
        }

        public final String toString() {
            return "Known(earned=" + this.earned + ", limit=" + this.limit + ")";
        }

        public final int hashCode() {
            return (Integer.hashCode(this.earned) * 31) + Integer.hashCode(this.limit);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Known)) {
                return false;
            }
            Known known = (Known) other;
            return this.earned == known.earned && this.limit == known.limit;
        }

        public Known(int earned, int limit) {
            this.earned = earned;
            this.limit = limit;
        }

        private int getEarned() {
            return this.earned;
        }

        private int getLimit() {
            return this.limit;
        }

        public final float getFraction() {
            if (this.limit <= 0) {
                return 0.0f;
            }
            return RangesKt.coerceIn(this.earned / this.limit, 0.0f, 1.0f);
        }

        public final String getLabel() {
            return this.earned + " de " + this.limit + " puntos ganados hoy";
        }

        private static /* synthetic */ Known copy$default$997eff0(Known known, int i, int i2, int i3) {
            if ((i3 & 1) != 0) {
                i = known.earned;
            }
            if ((i3 & 2) != 0) {
                i2 = known.limit;
            }
            return new Known(i, i2);
        }
    }
}
