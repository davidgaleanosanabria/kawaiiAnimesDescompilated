package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridDsl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/AppearanceEditorKt$AppearanceEditorContent$lambda$13$1$2$0$0$$inlined$items$default$3.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
@SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$3\n*L\n1#1,798:1\n*E\n"})
public final class AppearanceEditorKt$AppearanceEditorContent$lambda$13$1$2$0$0$$inlined$items$default$3 implements Function2<LazyGridItemSpanScope, Integer, GridItemSpan> {
    private /* synthetic */ Function2 $span;
    private /* synthetic */ List $items;

    private AppearanceEditorKt$AppearanceEditorContent$lambda$13$1$2$0$0$$inlined$items$default$3(Function2 $span, List $items) {
        this.$span = $span;
        this.$items = $items;
    }

    /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
    private long m1597invoke_orMbw(LazyGridItemSpanScope $this$items, int it) {
        return ((GridItemSpan) this.$span.invoke($this$items, this.$items.get(it))).unbox-impl();
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        int iIntValue = ((Number) p2).intValue();
        return GridItemSpan.box-impl(((GridItemSpan) this.$span.invoke((LazyGridItemSpanScope) p1, this.$items.get(iIntValue))).unbox-impl());
    }
}
