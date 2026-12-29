package com.darkdeveloper.kawaiianimes.ui.search.components;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyDsl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/components/SearchFilterPanelKt$SearchFilterPanel$lambda$0$1$0$0$$inlined$items$default$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
@SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$2\n*L\n1#1,669:1\n*E\n"})
public final class SearchFilterPanelKt$SearchFilterPanel$lambda$0$1$0$0$$inlined$items$default$2 implements Function1<Integer, Object> {
    private /* synthetic */ Function1 $key;
    private /* synthetic */ List $items;

    private SearchFilterPanelKt$SearchFilterPanel$lambda$0$1$0$0$$inlined$items$default$2(Function1 $key, List $items) {
        this.$key = $key;
        this.$items = $items;
    }

    private Object invoke(int index) {
        return this.$key.invoke(this.$items.get(index));
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        return this.$key.invoke(this.$items.get(((Number) p1).intValue()));
    }
}
