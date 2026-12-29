/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.points;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t\u00a8\u0006\n\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress;", "", "Loading", "Unavailable", "NotNeeded", "Known", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress$Known;", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress$Loading;", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress$NotNeeded;", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress$Unavailable;", "KawaiiAnimesKMP:composeApp"})
public sealed interface DailyProgress {

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u00d6\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u001a\u001a\u00020\u000fH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u000b8F\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u00ca\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress$Known;", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress;", "earned", "", "limit", "<init>", "(II)V", "getEarned", "()I", "getLimit", "fraction", "", "getFraction", "()F", "label", "", "getLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Known
    implements DailyProgress {
        private final int earned;
        private final int limit;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Known(int earned, int limit) {
            void var2_2;
            void var1_1;
            this.earned = var1_1;
            this.limit = var2_2;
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
            return RangesKt.coerceIn((float)((float)this.earned / (float)this.limit), (float)0.0f, (float)1.0f);
        }

        public final String getLabel() {
            return this.earned + " de " + this.limit + " puntos ganados hoy";
        }

        private int component1() {
            return this.earned;
        }

        private int component2() {
            return this.limit;
        }

        /*
         * WARNING - void declaration
         */
        private static Known copy(int earned, int limit) {
            void var1_1;
            int n;
            return new Known(n, (int)var1_1);
        }

        private static /* synthetic */ Known copy$default$997eff0(Known known, int n, int n2, int n3) {
            if ((n3 & 1) != 0) {
                n = known.earned;
            }
            if ((n3 & 2) != 0) {
                n2 = known.limit;
            }
            int n4 = n;
            n = n2;
            int n5 = n4;
            return new Known(n5, n);
        }

        public final String toString() {
            return "Known(earned=" + this.earned + ", limit=" + this.limit + ")";
        }

        public final int hashCode() {
            int n = Integer.hashCode(this.earned);
            n = n * 31 + Integer.hashCode(this.limit);
            return n;
        }

        public final boolean equals(Object other) {
            Known known;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Known)) {
                return false;
            }
            known = known;
            if (this.earned != known.earned) {
                return false;
            }
            return this.limit == known.limit;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress$Loading;", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Loading
    implements DailyProgress {
        public static final Loading INSTANCE = new Loading();
        @JvmField
        private static int $stable;

        private Loading() {
        }

        public final String toString() {
            return "Loading";
        }

        public final int hashCode() {
            return -1176142789;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loading)) {
                return false;
            }
            Loading cfr_ignored_0 = (Loading)var1_1;
            return true;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress$NotNeeded;", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class NotNeeded
    implements DailyProgress {
        public static final NotNeeded INSTANCE = new NotNeeded();
        @JvmField
        private static int $stable;

        private NotNeeded() {
        }

        public final String toString() {
            return "NotNeeded";
        }

        public final int hashCode() {
            return -967865433;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotNeeded)) {
                return false;
            }
            NotNeeded cfr_ignored_0 = (NotNeeded)var1_1;
            return true;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress$Unavailable;", "Lcom/darkdeveloper/kawaiianimes/ui/points/DailyProgress;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Unavailable
    implements DailyProgress {
        public static final Unavailable INSTANCE = new Unavailable();
        @JvmField
        private static int $stable;

        private Unavailable() {
        }

        public final String toString() {
            return "Unavailable";
        }

        public final int hashCode() {
            return -61416497;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Unavailable)) {
                return false;
            }
            Unavailable cfr_ignored_0 = (Unavailable)var1_1;
            return true;
        }
    }
}

