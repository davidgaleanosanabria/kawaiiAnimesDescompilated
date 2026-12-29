package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: EpisodeBrowserState.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 J\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 J\u0006\u0010$\u001a\u00020%J\u0016\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005J\u0016\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005J\u000e\u0010+\u001a\u00020%2\u0006\u0010,\u001a\u00020\u0007J\u0006\u0010-\u001a\u00020%J#\u0010.\u001a\u0004\u0018\u00010\u00052\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010/\u001a\u00020\u0005¢\u0006\u0002\u00100R+\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00038F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR+\u0010\u0012\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R+\u0010\u0019\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00078F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u0011\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dÊ\u0001\f\b2\u0012\b\b3\u0012\u0004\b\u0003\u0010\u0002¨\u00061"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState;", "", "initialOrder", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeOrder;", "initialRange", "", "initialQuery", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeOrder;ILjava/lang/String;)V", "<set-?>", "order", "getOrder", "()Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeOrder;", "setOrder", "(Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeOrder;)V", "order$delegate", "Landroidx/compose/runtime/MutableState;", "range", "getRange", "()I", "setRange", "(I)V", "range$delegate", "Landroidx/compose/runtime/MutableIntState;", "query", "getQuery", "()Ljava/lang/String;", "setQuery", "(Ljava/lang/String;)V", "query$delegate", "ordered", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "episodes", "page", "toggleOrder", "", "selectRange", "index", "rangeCount", "shiftRange", "delta", "search", "digits", "clearSearch", "jumpTo", "number", "(Ljava/util/List;I)Ljava/lang/Integer;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nEpisodeBrowserState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeBrowserState.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,50:1\n441#2:51\n517#2,5:52\n441#2:66\n517#2,5:67\n85#3:57\n117#3,2:58\n85#3:63\n117#3,2:64\n78#4:60\n111#4,2:61\n*S KotlinDebug\n*F\n+ 1 EpisodeBrowserState.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState\n*L\n18#1:51\n18#1:52,5\n38#1:66\n38#1:67,5\n14#1:57\n14#1:58,2\n18#1:63\n18#1:64,2\n16#1:60\n16#1:61,2\n*E\n"})
public final class EpisodeBrowserState {

    /* JADX INFO: renamed from: order$delegate, reason: from kotlin metadata */
    private final MutableState order;

    /* JADX INFO: renamed from: range$delegate, reason: from kotlin metadata */
    private final MutableIntState range;

    /* JADX INFO: renamed from: query$delegate, reason: from kotlin metadata */
    private final MutableState query;

    @JvmField
    public static final int $stable = 0;

    public EpisodeBrowserState() {
        this(null, 0, null, 7);
    }

    public EpisodeBrowserState(EpisodeOrder initialOrder, int initialRange, String initialQuery) throws IOException {
        Intrinsics.checkNotNullParameter(initialOrder, "initialOrder");
        Intrinsics.checkNotNullParameter(initialQuery, "initialQuery");
        this.order = SnapshotStateKt.mutableStateOf$default(initialOrder, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.range = SnapshotIntStateKt.mutableIntStateOf(RangesKt.coerceAtLeast(initialRange, 0));
        String $this$filterTo$iv$iv = initialQuery;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        this.query = SnapshotStateKt.mutableStateOf$default(((StringBuilder) destination$iv$iv).toString(), (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    private /* synthetic */ EpisodeBrowserState(EpisodeOrder episodeOrder, int i, String str, int i2) {
        this(EpisodeOrder.Newest, 0, "");
    }

    public final EpisodeOrder getOrder() {
        return (EpisodeOrder) this.order.getValue();
    }

    private final void setOrder(EpisodeOrder episodeOrder) {
        MutableState $this$setValue$iv = this.order;
        $this$setValue$iv.setValue(episodeOrder);
    }

    public final int getRange() {
        return this.range.getIntValue();
    }

    private final void setRange(int i) {
        MutableIntState $this$setValue$iv = this.range;
        $this$setValue$iv.setIntValue(i);
    }

    public final String getQuery() {
        return (String) this.query.getValue();
    }

    private final void setQuery(String str) {
        MutableState $this$setValue$iv = this.query;
        $this$setValue$iv.setValue(str);
    }

    public final List<Episode> ordered(List<Episode> episodes) {
        Intrinsics.checkNotNullParameter(episodes, "episodes");
        EpisodeBrowserLogic episodeBrowserLogic = EpisodeBrowserLogic.INSTANCE;
        EpisodeBrowserLogic episodeBrowserLogic2 = EpisodeBrowserLogic.INSTANCE;
        return EpisodeBrowserLogic.order(EpisodeBrowserLogic.filter(episodes, getQuery()), getOrder());
    }

    public final List<Episode> page(List<Episode> ordered) {
        Intrinsics.checkNotNullParameter(ordered, "ordered");
        return EpisodeBrowserLogic.INSTANCE.slice(ordered, getRange());
    }

    public final void selectRange(int index, int rangeCount) {
        setRange(RangesKt.coerceIn(index, 0, RangesKt.coerceAtLeast(rangeCount - 1, 0)));
    }

    public final void shiftRange(int delta, int rangeCount) {
        selectRange(getRange() + delta, rangeCount);
    }

    public final void clearSearch() throws IOException {
        search("");
    }

    public final void toggleOrder() {
        this.order.setValue(getOrder() == EpisodeOrder.Newest ? EpisodeOrder.Oldest : EpisodeOrder.Newest);
        setRange(0);
    }

    public final void search(String digits) throws IOException {
        Intrinsics.checkNotNullParameter(digits, "digits");
        String $this$filterTo$iv$iv = digits;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        this.query.setValue(((StringBuilder) destination$iv$iv).toString());
        setRange(0);
    }

    public final Integer jumpTo(List<Episode> ordered, int number) {
        int i;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(ordered, "ordered");
        EpisodeBrowserLogic episodeBrowserLogic = EpisodeBrowserLogic.INSTANCE;
        Intrinsics.checkNotNullParameter(ordered, "ordered");
        int i2 = 0;
        Iterator<Episode> it = ordered.iterator();
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next().getNumber() == number) {
                i = i2;
                break;
            }
            i2++;
        }
        int i3 = i;
        if (i < 0) {
            numValueOf = null;
        } else {
            int size = ordered.size();
            int iRangeOf = episodeBrowserLogic.rangeOf(ordered, number);
            int iRangeSize = EpisodeBrowserLogic.rangeSize(size);
            numValueOf = Integer.valueOf(i3 - (iRangeSize == Integer.MAX_VALUE ? 0 : RangesKt.coerceIn(iRangeOf, 0, RangesKt.coerceAtLeast(CollectionsKt.getLastIndex(episodeBrowserLogic.ranges(size)), 0)) * iRangeSize));
        }
        if (numValueOf == null) {
            return null;
        }
        int index = numValueOf.intValue();
        setRange(EpisodeBrowserLogic.INSTANCE.rangeOf(ordered, number));
        return Integer.valueOf(index);
    }
}
