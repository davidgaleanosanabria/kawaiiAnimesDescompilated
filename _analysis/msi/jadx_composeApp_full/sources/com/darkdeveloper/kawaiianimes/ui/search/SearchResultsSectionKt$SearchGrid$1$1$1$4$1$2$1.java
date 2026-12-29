package com.darkdeveloper.kawaiianimes.ui.search;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SearchResultsSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchResultsSectionKt$SearchGrid$1$1$1$4$1$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class SearchResultsSectionKt$SearchGrid$1$1$1$4$1$2$1 implements Function0<Unit> {
    private /* synthetic */ Function1<SearchItem, Unit> $onRemoveFromHistory;
    private /* synthetic */ SearchItem $item;

    /* JADX WARN: Multi-variable type inference failed */
    SearchResultsSectionKt$SearchGrid$1$1$1$4$1$2$1(Function1<? super SearchItem, Unit> function1, SearchItem $item) {
        this.$onRemoveFromHistory = function1;
        this.$item = $item;
    }

    private void invoke() {
        this.$onRemoveFromHistory.invoke(this.$item);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1768invoke() {
        this.$onRemoveFromHistory.invoke(this.$item);
        return Unit.INSTANCE;
    }
}
