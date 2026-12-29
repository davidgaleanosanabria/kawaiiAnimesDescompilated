/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0006H\u0086\u0002J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u0006J\u000e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u0006J\u001c\u0010\u001b\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d2\u0006\u0010\u001e\u001a\u00020\u0006J\u0014\u0010\u001f\u001a\u00020\u00192\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060!J\u0014\u0010\"\u001a\u00020\u00192\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060!J\u0006\u0010#\u001a\u00020\u0019J\u0014\u0010$\u001a\u00020\u00192\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060!J\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u001dR7\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00148F\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015\u00ca\u0001\f\b(\u0012\b\b)\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006'"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection;", "", "<init>", "()V", "<set-?>", "", "", "numbers", "getNumbers", "()Ljava/util/Set;", "setNumbers", "(Ljava/util/Set;)V", "numbers$delegate", "Landroidx/compose/runtime/MutableState;", "anchor", "Ljava/lang/Integer;", "count", "getCount", "()I", "isEmpty", "", "()Z", "contains", "number", "toggle", "", "ensureAnchor", "extendTo", "pageNumbers", "", "toIndex", "selectAll", "all", "", "toggleAll", "clear", "prune", "valid", "sorted", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nEpisodeSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeSelection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n85#2:81\n117#2,2:82\n1#3:84\n777#4:85\n873#4,2:86\n*S KotlinDebug\n*F\n+ 1 EpisodeSelection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection\n*L\n8#1:81\n8#1:82,2\n51#1:85\n51#1:86,2\n*E\n"})
public final class EpisodeSelection {
    private final MutableState numbers$delegate = SnapshotStateKt.mutableStateOf$default((Object)SetsKt.emptySet(), null, (int)2, null);
    private Integer anchor;
    @JvmField
    public static final int $stable = 8;

    public final Set<Integer> getNumbers() {
        State state2 = (State)this.numbers$delegate;
        return (Set)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private final void setNumbers(Set<Integer> set) {
        void var1_1;
        MutableState mutableState = this.numbers$delegate;
        mutableState.setValue((Object)var1_1);
    }

    public final int getCount() {
        return this.getNumbers().size();
    }

    public final boolean isEmpty() {
        return this.getNumbers().isEmpty();
    }

    /*
     * WARNING - void declaration
     */
    public final boolean contains(int number) {
        void var1_1;
        return this.getNumbers().contains((int)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public final void toggle(int number) {
        void var1_1;
        EpisodeSelection episodeSelection = this;
        episodeSelection.setNumbers(episodeSelection.getNumbers().contains(number) ? SetsKt.minus(this.getNumbers(), (Object)number) : SetsKt.plus(this.getNumbers(), (Object)number));
        this.anchor = (int)var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final void ensureAnchor(int number) {
        if (this.anchor == null) {
            void var1_1;
            this.anchor = number;
            EpisodeSelection episodeSelection = this;
            episodeSelection.setNumbers(SetsKt.plus(episodeSelection.getNumbers(), (Object)((int)var1_1)));
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void extendTo(List<Integer> pageNumbers, int toIndex) {
        void var2_2;
        void var3_5;
        void var1_1;
        Integer p0;
        int n;
        Intrinsics.checkNotNullParameter(pageNumbers, (String)"pageNumbers");
        if (pageNumbers.isEmpty()) {
            return;
        }
        int end = RangesKt.coerceIn((int)toIndex, (int)0, (int)CollectionsKt.getLastIndex(pageNumbers));
        Integer n2 = this.anchor;
        int start2 = n2 != null && (n2 = (n = ((Number)(p0 = Integer.valueOf(pageNumbers.indexOf(p0 = ((Number)n2).intValue())))).intValue()) >= 0 ? p0 : null) != null ? n2 : end;
        EpisodeSelection episodeSelection = this;
        episodeSelection.setNumbers(SetsKt.plus(episodeSelection.getNumbers(), (Iterable)var1_1.subList(Math.min(start2, end), Math.max((int)var3_5, (int)var2_2) + 1)));
    }

    /*
     * WARNING - void declaration
     */
    public final void selectAll(Collection<Integer> all) {
        void var1_1;
        Intrinsics.checkNotNullParameter(all, (String)"all");
        this.setNumbers(CollectionsKt.toSet((Iterable)((Iterable)var1_1)));
    }

    /*
     * WARNING - void declaration
     */
    private void toggleAll(Collection<Integer> all) {
        void var1_1;
        Intrinsics.checkNotNullParameter(all, (String)"all");
        EpisodeSelection episodeSelection = this;
        episodeSelection.setNumbers(episodeSelection.getNumbers().size() >= all.size() && !all.isEmpty() && this.getNumbers().containsAll(all) ? SetsKt.emptySet() : CollectionsKt.toSet((Iterable)((Iterable)var1_1)));
    }

    public final void clear() {
        this.setNumbers(SetsKt.emptySet());
        this.anchor = null;
    }

    /*
     * WARNING - void declaration
     */
    public final void prune(Collection<Integer> valid) {
        void var3_3;
        Intrinsics.checkNotNullParameter(valid, (String)"valid");
        Set allowed = CollectionsKt.toSet((Iterable)valid);
        Object object = this.getNumbers();
        Collection destination$iv$iv = new ArrayList();
        object = object.iterator();
        while (object.hasNext()) {
            Object element$iv$iv = object.next();
            int it = ((Number)element$iv$iv).intValue();
            if (!allowed.contains(it)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Set kept = CollectionsKt.toSet((Iterable)((List)var3_3));
        if (kept.size() != this.getNumbers().size()) {
            void var1_1;
            this.setNumbers((Set<Integer>)var1_1);
        }
    }

    private List<Integer> sorted() {
        return CollectionsKt.sorted((Iterable)this.getNumbers());
    }
}

