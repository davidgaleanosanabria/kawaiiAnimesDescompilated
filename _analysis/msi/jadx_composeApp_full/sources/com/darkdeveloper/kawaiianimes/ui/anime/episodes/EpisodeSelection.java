package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: EpisodeSelection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0006H\u0086\u0002J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u0006J\u000e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u0006J\u001c\u0010\u001b\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d2\u0006\u0010\u001e\u001a\u00020\u0006J\u0014\u0010\u001f\u001a\u00020\u00192\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060!J\u0014\u0010\"\u001a\u00020\u00192\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060!J\u0006\u0010#\u001a\u00020\u0019J\u0014\u0010$\u001a\u00020\u00192\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060!J\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u001dR7\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015Ê\u0001\f\b(\u0012\b\b)\u0012\u0004\b\u0003\u0010\u0000¨\u0006'"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection;", "", "<init>", "()V", "<set-?>", "", "", "numbers", "getNumbers", "()Ljava/util/Set;", "setNumbers", "(Ljava/util/Set;)V", "numbers$delegate", "Landroidx/compose/runtime/MutableState;", "anchor", "Ljava/lang/Integer;", "count", "getCount", "()I", "isEmpty", "", "()Z", "contains", "number", "toggle", "", "ensureAnchor", "extendTo", "pageNumbers", "", "toIndex", "selectAll", "all", "", "toggleAll", "clear", "prune", "valid", "sorted", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nEpisodeSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeSelection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n85#2:81\n117#2,2:82\n1#3:84\n777#4:85\n873#4,2:86\n*S KotlinDebug\n*F\n+ 1 EpisodeSelection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection\n*L\n8#1:81\n8#1:82,2\n51#1:85\n51#1:86,2\n*E\n"})
public final class EpisodeSelection {

    /* JADX INFO: renamed from: numbers$delegate, reason: from kotlin metadata */
    private final MutableState numbers = SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), (SnapshotMutationPolicy) null, 2, (Object) null);
    private Integer anchor;

    @JvmField
    public static final int $stable = 8;

    public final Set<Integer> getNumbers() {
        return (Set) this.numbers.getValue();
    }

    private final void setNumbers(Set<Integer> set) {
        MutableState $this$setValue$iv = this.numbers;
        $this$setValue$iv.setValue(set);
    }

    public final int getCount() {
        return getNumbers().size();
    }

    public final boolean isEmpty() {
        return getNumbers().isEmpty();
    }

    public final boolean contains(int number) {
        return getNumbers().contains(Integer.valueOf(number));
    }

    public final void toggle(int number) {
        setNumbers(getNumbers().contains(Integer.valueOf(number)) ? SetsKt.minus(getNumbers(), Integer.valueOf(number)) : SetsKt.plus(getNumbers(), Integer.valueOf(number)));
        this.anchor = Integer.valueOf(number);
    }

    public final void ensureAnchor(int number) {
        if (this.anchor == null) {
            this.anchor = Integer.valueOf(number);
            setNumbers(SetsKt.plus(getNumbers(), Integer.valueOf(number)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    public final void extendTo(List<Integer> pageNumbers, int toIndex) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(pageNumbers, "pageNumbers");
        if (pageNumbers.isEmpty()) {
            return;
        }
        int end = RangesKt.coerceIn(toIndex, 0, CollectionsKt.getLastIndex(pageNumbers));
        Integer num = this.anchor;
        if (num != null) {
            int p0 = num.intValue();
            Integer numValueOf = Integer.valueOf(pageNumbers.indexOf(Integer.valueOf(p0)));
            Integer num2 = numValueOf.intValue() >= 0 ? numValueOf : null;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = end;
            }
        } else {
            iIntValue = end;
        }
        int start = iIntValue;
        setNumbers(SetsKt.plus(getNumbers(), pageNumbers.subList(Math.min(start, end), Math.max(start, end) + 1)));
    }

    public final void selectAll(Collection<Integer> all) {
        Intrinsics.checkNotNullParameter(all, "all");
        setNumbers(CollectionsKt.toSet(all));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d  */
    private void toggleAll(Collection<Integer> all) {
        Set<Integer> set;
        Intrinsics.checkNotNullParameter(all, "all");
        if (getNumbers().size() < all.size()) {
            set = CollectionsKt.toSet(all);
        } else {
            if ((!all.isEmpty()) && getNumbers().containsAll(all)) {
                set = SetsKt.emptySet();
            } else {
                set = CollectionsKt.toSet(all);
            }
        }
        setNumbers(set);
    }

    public final void clear() {
        setNumbers(SetsKt.emptySet());
        this.anchor = null;
    }

    public final void prune(Collection<Integer> valid) {
        Intrinsics.checkNotNullParameter(valid, "valid");
        Set allowed = CollectionsKt.toSet(valid);
        Iterable $this$filterTo$iv$iv = getNumbers();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            int it = ((Number) element$iv$iv).intValue();
            if (allowed.contains(Integer.valueOf(it))) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Set<Integer> set = CollectionsKt.toSet((List) destination$iv$iv);
        if (set.size() != getNumbers().size()) {
            setNumbers(set);
        }
    }

    private List<Integer> sorted() {
        return CollectionsKt.sorted(getNumbers());
    }
}
