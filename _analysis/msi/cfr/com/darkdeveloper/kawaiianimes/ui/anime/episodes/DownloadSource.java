/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005\u00a8\u0006\u0006\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource;", "", "All", "Selected", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource$All;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource$Selected;", "KawaiiAnimesKMP:composeApp"})
public sealed interface DownloadSource {

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource$All;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class All
    implements DownloadSource {
        public static final All INSTANCE = new All();
        @JvmField
        private static int $stable;

        private All() {
        }

        public final String toString() {
            return "All";
        }

        public final int hashCode() {
            return 839882752;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof All)) {
                return false;
            }
            All cfr_ignored_0 = (All)var1_1;
            return true;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00d6\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0004H\u00d6\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource$Selected;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource;", "numbers", "", "", "<init>", "(Ljava/util/Set;)V", "getNumbers", "()Ljava/util/Set;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class Selected
    implements DownloadSource {
        private final Set<Integer> numbers;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Selected(Set<Integer> numbers) {
            void var1_1;
            Intrinsics.checkNotNullParameter(numbers, (String)"numbers");
            this.numbers = var1_1;
        }

        public final Set<Integer> getNumbers() {
            return this.numbers;
        }

        private Set<Integer> component1() {
            return this.numbers;
        }

        private static Selected copy(Set<Integer> numbers) {
            Set<Integer> set;
            Intrinsics.checkNotNullParameter(numbers, (String)"numbers");
            return new Selected(set);
        }

        private static /* synthetic */ Selected copy$default$3799abe1(Selected object, Set set, int n) {
            if ((n & 1) != 0) {
                set = ((Selected)object).numbers;
            }
            object = set;
            Intrinsics.checkNotNullParameter(object, (String)"numbers");
            return new Selected((Set<Integer>)object);
        }

        public final String toString() {
            return "Selected(numbers=" + this.numbers + ")";
        }

        public final int hashCode() {
            return ((Object)this.numbers).hashCode();
        }

        public final boolean equals(Object other) {
            Selected selected;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Selected)) {
                return false;
            }
            selected = selected;
            return Intrinsics.areEqual(this.numbers, selected.numbers);
        }
    }
}

