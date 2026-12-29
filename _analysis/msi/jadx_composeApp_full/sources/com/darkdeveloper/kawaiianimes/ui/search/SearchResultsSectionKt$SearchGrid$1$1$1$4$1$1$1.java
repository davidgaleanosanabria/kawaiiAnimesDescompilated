package com.darkdeveloper.kawaiianimes.ui.search;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SearchResultsSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchResultsSectionKt$SearchGrid$1$1$1$4$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class SearchResultsSectionKt$SearchGrid$1$1$1$4$1$1$1 implements Function0<Unit> {
    private /* synthetic */ Function1<SearchItem, Unit> $onFocus;
    private /* synthetic */ SearchItem $item;

    /* JADX WARN: Multi-variable type inference failed */
    SearchResultsSectionKt$SearchGrid$1$1$1$4$1$1$1(Function1<? super SearchItem, Unit> function1, SearchItem $item) {
        this.$onFocus = function1;
        this.$item = $item;
    }

    private void invoke() {
        this.$onFocus.invoke(this.$item);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1767invoke() {
        this.$onFocus.invoke(this.$item);
        return Unit.INSTANCE;
    }
}
