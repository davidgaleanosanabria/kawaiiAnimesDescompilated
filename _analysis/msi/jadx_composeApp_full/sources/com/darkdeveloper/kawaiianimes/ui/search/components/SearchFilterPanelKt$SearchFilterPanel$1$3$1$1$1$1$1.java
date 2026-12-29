package com.darkdeveloper.kawaiianimes.ui.search.components;

import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SearchFilterPanel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/components/SearchFilterPanelKt$SearchFilterPanel$1$3$1$1$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class SearchFilterPanelKt$SearchFilterPanel$1$3$1$1$1$1$1 implements Function0<Unit> {
    private /* synthetic */ Function1<FilterOptions, Unit> $onFiltersChange;
    private /* synthetic */ FilterOptions $filters;
    private /* synthetic */ int $value;

    /* JADX WARN: Multi-variable type inference failed */
    SearchFilterPanelKt$SearchFilterPanel$1$3$1$1$1$1$1(Function1<? super FilterOptions, Unit> function1, FilterOptions $filters, int $value) {
        this.$onFiltersChange = function1;
        this.$filters = $filters;
        this.$value = $value;
    }

    private void invoke() {
        this.$onFiltersChange.invoke(FilterOptions.copy$default$22fbc995(this.$filters, null, null, this.$value == -1 ? null : Integer.valueOf(this.$value), null, null, null, 59));
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1792invoke() {
        this.$onFiltersChange.invoke(FilterOptions.copy$default$22fbc995(this.$filters, null, null, this.$value == -1 ? null : Integer.valueOf(this.$value), null, null, null, 59));
        return Unit.INSTANCE;
    }
}
