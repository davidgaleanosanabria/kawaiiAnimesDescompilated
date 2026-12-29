package com.darkdeveloper.kawaiianimes.ui.search.components;

import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SearchHistoryGrid.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/components/SearchHistoryGridKt$SearchHistoryGrid$2$2$1$2$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class SearchHistoryGridKt$SearchHistoryGrid$2$2$1$2$1$1$1 implements Function0<Unit> {
    private /* synthetic */ Function1<Integer, Unit> $onRemoveFromHistory;
    private /* synthetic */ Anime $anime;

    /* JADX WARN: Multi-variable type inference failed */
    SearchHistoryGridKt$SearchHistoryGrid$2$2$1$2$1$1$1(Function1<? super Integer, Unit> function1, Anime $anime) {
        this.$onRemoveFromHistory = function1;
        this.$anime = $anime;
    }

    private void invoke() {
        this.$onRemoveFromHistory.invoke(Integer.valueOf(this.$anime.getId()));
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1800invoke() {
        this.$onRemoveFromHistory.invoke(Integer.valueOf(this.$anime.getId()));
        return Unit.INSTANCE;
    }
}
