package com.darkdeveloper.kawaiianimes.ui.search.components;

import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridDsl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/components/SearchHistoryGridKt$SearchHistoryGrid$lambda$2$1$0$$inlined$itemsIndexed$default$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
@SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$3\n*L\n1#1,798:1\n*E\n"})
public final class SearchHistoryGridKt$SearchHistoryGrid$lambda$2$1$0$$inlined$itemsIndexed$default$2 implements Function2<LazyGridItemSpanScope, Integer, GridItemSpan> {
    private /* synthetic */ Function3 $span;
    private /* synthetic */ List $items;

    private SearchHistoryGridKt$SearchHistoryGrid$lambda$2$1$0$$inlined$itemsIndexed$default$2(Function3 $span, List $items) {
        this.$span = $span;
        this.$items = $items;
    }

    /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
    private long m1801invoke_orMbw(LazyGridItemSpanScope $this$items, int it) {
        return ((GridItemSpan) this.$span.invoke($this$items, Integer.valueOf(it), this.$items.get(it))).unbox-impl();
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        int iIntValue = ((Number) p2).intValue();
        return GridItemSpan.box-impl(((GridItemSpan) this.$span.invoke((LazyGridItemSpanScope) p1, Integer.valueOf(iIntValue), this.$items.get(iIntValue))).unbox-impl());
    }
}
