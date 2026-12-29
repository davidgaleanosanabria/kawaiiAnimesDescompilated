package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadSource.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource;", "", "All", "Selected", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource$All;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource$Selected;", "KawaiiAnimesKMP:composeApp"})
public interface DownloadSource {

    /* JADX INFO: compiled from: DownloadSource.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource$All.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource$All;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class All implements DownloadSource {
        public static final All INSTANCE = new All();

        @JvmField
        private static int $stable;

        public final String toString() {
            return "All";
        }

        public final int hashCode() {
            return 839882752;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof All)) {
                return false;
            }
            return true;
        }

        private All() {
        }
    }

    /* JADX INFO: compiled from: DownloadSource.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource$Selected.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0004HÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bÊ\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0012"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource$Selected;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource;", "numbers", "", "", "<init>", "(Ljava/util/Set;)V", "getNumbers", "()Ljava/util/Set;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Selected implements DownloadSource {
        private final Set<Integer> numbers;

        @JvmField
        private static int $stable;

        private Set<Integer> component1() {
            return this.numbers;
        }

        private static Selected copy(Set<Integer> numbers) {
            Intrinsics.checkNotNullParameter(numbers, "numbers");
            return new Selected(numbers);
        }

        public final String toString() {
            return "Selected(numbers=" + this.numbers + ")";
        }

        public final int hashCode() {
            return this.numbers.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Selected) && Intrinsics.areEqual(this.numbers, ((Selected) other).numbers);
        }

        public Selected(Set<Integer> set) {
            Intrinsics.checkNotNullParameter(set, "numbers");
            this.numbers = set;
        }

        public final Set<Integer> getNumbers() {
            return this.numbers;
        }

        private static /* synthetic */ Selected copy$default$3799abe1(Selected selected, Set set, int i) {
            if ((i & 1) != 0) {
                set = selected.numbers;
            }
            Set set2 = set;
            Intrinsics.checkNotNullParameter(set2, "numbers");
            return new Selected(set2);
        }
    }
}
