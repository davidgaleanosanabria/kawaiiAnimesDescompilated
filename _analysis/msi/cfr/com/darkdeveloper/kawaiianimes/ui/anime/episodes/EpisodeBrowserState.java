/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.IntState
 *  androidx.compose.runtime.MutableIntState
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.SnapshotIntStateKt
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeBrowserLogic;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeOrder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 J\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 J\u0006\u0010$\u001a\u00020%J\u0016\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005J\u0016\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005J\u000e\u0010+\u001a\u00020%2\u0006\u0010,\u001a\u00020\u0007J\u0006\u0010-\u001a\u00020%J#\u0010.\u001a\u0004\u0018\u00010\u00052\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010/\u001a\u00020\u0005\u00a2\u0006\u0002\u00100R+\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00038F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR+\u0010\u0012\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00058F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R+\u0010\u0019\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00078F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u0011\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d\u00ca\u0001\f\b2\u0012\b\b3\u0012\u0004\b\u0003\u0010\u0002\u00a8\u00061"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState;", "", "initialOrder", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeOrder;", "initialRange", "", "initialQuery", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeOrder;ILjava/lang/String;)V", "<set-?>", "order", "getOrder", "()Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeOrder;", "setOrder", "(Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeOrder;)V", "order$delegate", "Landroidx/compose/runtime/MutableState;", "range", "getRange", "()I", "setRange", "(I)V", "range$delegate", "Landroidx/compose/runtime/MutableIntState;", "query", "getQuery", "()Ljava/lang/String;", "setQuery", "(Ljava/lang/String;)V", "query$delegate", "ordered", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "episodes", "page", "toggleOrder", "", "selectRange", "index", "rangeCount", "shiftRange", "delta", "search", "digits", "clearSearch", "jumpTo", "number", "(Ljava/util/List;I)Ljava/lang/Integer;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nEpisodeBrowserState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeBrowserState.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,50:1\n441#2:51\n517#2,5:52\n441#2:66\n517#2,5:67\n85#3:57\n117#3,2:58\n85#3:63\n117#3,2:64\n78#4:60\n111#4,2:61\n*S KotlinDebug\n*F\n+ 1 EpisodeBrowserState.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState\n*L\n18#1:51\n18#1:52,5\n38#1:66\n38#1:67,5\n14#1:57\n14#1:58,2\n18#1:63\n18#1:64,2\n16#1:60\n16#1:61,2\n*E\n"})
public final class EpisodeBrowserState {
    private final MutableState order$delegate;
    private final MutableIntState range$delegate;
    private final MutableState query$delegate;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public EpisodeBrowserState(EpisodeOrder initialOrder, int initialRange, String initialQuery) {
        void var2_3;
        void $this$filterTo$iv$iv;
        CharSequence $this$filter$iv;
        Intrinsics.checkNotNullParameter((Object)initialOrder, (String)"initialOrder");
        Intrinsics.checkNotNullParameter((Object)initialQuery, (String)"initialQuery");
        this.order$delegate = SnapshotStateKt.mutableStateOf$default((Object)initialOrder, null, (int)2, null);
        this.range$delegate = SnapshotIntStateKt.mutableIntStateOf((int)RangesKt.coerceAtLeast((int)initialRange, (int)0));
        initialOrder = initialQuery;
        EpisodeBrowserState episodeBrowserState = this;
        $this$filter$iv = $this$filter$iv;
        Appendable destination$iv$iv = new StringBuilder();
        int n = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < n; ++index$iv$iv) {
            char element$iv$iv;
            char c = element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (!Character.isDigit(element$iv$iv)) continue;
            destination$iv$iv.append(element$iv$iv);
        }
        episodeBrowserState.query$delegate = SnapshotStateKt.mutableStateOf$default((Object)((StringBuilder)var2_3).toString(), null, (int)2, null);
    }

    private /* synthetic */ EpisodeBrowserState(EpisodeOrder episodeOrder, int n, String string2, int n2) {
        episodeOrder = EpisodeOrder.Newest;
        string2 = "";
        this(episodeOrder, 0, string2);
    }

    public final EpisodeOrder getOrder() {
        State state2 = (State)this.order$delegate;
        return (EpisodeOrder)((Object)state2.getValue());
    }

    /*
     * WARNING - void declaration
     */
    private final void setOrder(EpisodeOrder episodeOrder) {
        void var1_1;
        MutableState mutableState = this.order$delegate;
        mutableState.setValue((Object)var1_1);
    }

    public final int getRange() {
        IntState intState = (IntState)this.range$delegate;
        return intState.getIntValue();
    }

    /*
     * WARNING - void declaration
     */
    private final void setRange(int n) {
        void var1_1;
        MutableIntState mutableIntState = this.range$delegate;
        mutableIntState.setIntValue((int)var1_1);
    }

    public final String getQuery() {
        State state2 = (State)this.query$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private final void setQuery(String string2) {
        void var1_1;
        MutableState mutableState = this.query$delegate;
        mutableState.setValue((Object)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public final List<Episode> ordered(List<Episode> episodes) {
        void var1_1;
        Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
        return EpisodeBrowserLogic.order(EpisodeBrowserLogic.filter((List<Episode>)var1_1, this.getQuery()), this.getOrder());
    }

    /*
     * WARNING - void declaration
     */
    public final List<Episode> page(List<Episode> ordered) {
        void var1_1;
        Intrinsics.checkNotNullParameter(ordered, (String)"ordered");
        return EpisodeBrowserLogic.INSTANCE.slice((List<Episode>)var1_1, this.getRange());
    }

    public final void toggleOrder() {
        EpisodeBrowserState episodeBrowserState = this;
        EpisodeOrder episodeOrder = episodeBrowserState.getOrder() == EpisodeOrder.Newest ? EpisodeOrder.Oldest : EpisodeOrder.Newest;
        EpisodeBrowserState episodeBrowserState2 = episodeBrowserState;
        episodeBrowserState2 = episodeBrowserState.order$delegate;
        episodeBrowserState2.setValue((Object)episodeOrder);
        this.setRange(0);
    }

    /*
     * WARNING - void declaration
     */
    public final void selectRange(int index, int rangeCount) {
        void var2_2;
        void var1_1;
        this.setRange(RangesKt.coerceIn((int)var1_1, (int)0, (int)RangesKt.coerceAtLeast((int)(var2_2 - true), (int)0)));
    }

    /*
     * WARNING - void declaration
     */
    public final void shiftRange(int delta, int rangeCount) {
        void var2_2;
        void var1_1;
        EpisodeBrowserState episodeBrowserState = this;
        episodeBrowserState.selectRange(episodeBrowserState.getRange() + var1_1, (int)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public final void search(String digits) {
        String string2;
        void $this$filterTo$iv$iv;
        CharSequence $this$filter$iv;
        Intrinsics.checkNotNullParameter((Object)digits, (String)"digits");
        EpisodeBrowserState episodeBrowserState = this;
        $this$filter$iv = $this$filter$iv;
        Appendable destination$iv$iv = new StringBuilder();
        int n = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < n; ++index$iv$iv) {
            char element$iv$iv;
            char c = element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (!Character.isDigit(element$iv$iv)) continue;
            destination$iv$iv.append(element$iv$iv);
        }
        string2 = ((StringBuilder)((Object)string2)).toString();
        EpisodeBrowserState episodeBrowserState2 = episodeBrowserState;
        episodeBrowserState2 = episodeBrowserState2.query$delegate;
        episodeBrowserState2.setValue(string2);
        this.setRange(0);
    }

    public final void clearSearch() {
        this.search("");
    }

    /*
     * WARNING - void declaration
     */
    public final Integer jumpTo(List<Episode> ordered, int number) {
        void var3_7;
        void var2_2;
        void var1_1;
        Integer n;
        int n2;
        int n3;
        EpisodeBrowserLogic episodeBrowserLogic;
        List<Episode> list;
        int n4;
        block5: {
            Intrinsics.checkNotNullParameter(ordered, (String)"ordered");
            n4 = number;
            list = ordered;
            episodeBrowserLogic = EpisodeBrowserLogic.INSTANCE;
            Intrinsics.checkNotNullParameter(list, (String)"ordered");
            Object object = list;
            int n5 = 0;
            object = object.iterator();
            while (object.hasNext()) {
                Object object2 = object.next();
                if (((Episode)(object2 = (Episode)object2)).getNumber() == n4) {
                    n3 = n5;
                    break block5;
                }
                ++n5;
            }
            n3 = n2 = -1;
        }
        if (n3 < 0) {
            n = null;
        } else {
            n4 = episodeBrowserLogic.rangeOf(list, n4);
            int n6 = list.size();
            n = n2 - ((n2 = EpisodeBrowserLogic.rangeSize(n6)) == Integer.MAX_VALUE ? 0 : RangesKt.coerceIn((int)n4, (int)0, (int)RangesKt.coerceAtLeast((int)CollectionsKt.getLastIndex(episodeBrowserLogic.ranges(n6)), (int)0)) * n2);
        }
        if (n == null) {
            return null;
        }
        int index = n;
        this.setRange(EpisodeBrowserLogic.INSTANCE.rangeOf((List<Episode>)var1_1, (int)var2_2));
        return (int)var3_7;
    }

    public EpisodeBrowserState() {
        this(null, 0, null, 7);
    }
}

