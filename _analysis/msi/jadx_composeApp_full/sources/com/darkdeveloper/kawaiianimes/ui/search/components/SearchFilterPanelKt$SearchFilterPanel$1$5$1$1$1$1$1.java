package com.darkdeveloper.kawaiianimes.ui.search.components;

import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SearchFilterPanel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/components/SearchFilterPanelKt$SearchFilterPanel$1$5$1$1$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class SearchFilterPanelKt$SearchFilterPanel$1$5$1$1$1$1$1 implements Function0<Unit> {
    private /* synthetic */ boolean $isSelected;
    private /* synthetic */ FilterOptions $filters;
    private /* synthetic */ AnimeLanguage $lang;
    private /* synthetic */ Function1<FilterOptions, Unit> $onFiltersChange;

    /* JADX WARN: Multi-variable type inference failed */
    SearchFilterPanelKt$SearchFilterPanel$1$5$1$1$1$1$1(boolean $isSelected, FilterOptions $filters, AnimeLanguage $lang, Function1<? super FilterOptions, Unit> function1) {
        this.$isSelected = $isSelected;
        this.$filters = $filters;
        this.$lang = $lang;
        this.$onFiltersChange = function1;
    }

    private void invoke() {
        List listPlus;
        if (this.$isSelected) {
            listPlus = CollectionsKt.minus(this.$filters.getLanguages(), this.$lang.getCode());
        } else {
            listPlus = CollectionsKt.plus(this.$filters.getLanguages(), this.$lang.getCode());
        }
        List newLanguages = listPlus;
        this.$onFiltersChange.invoke(FilterOptions.copy$default$22fbc995(this.$filters, null, null, null, null, null, newLanguages, 31));
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1793invoke() {
        this.$onFiltersChange.invoke(FilterOptions.copy$default$22fbc995(this.$filters, null, null, null, null, null, this.$isSelected ? CollectionsKt.minus(this.$filters.getLanguages(), this.$lang.getCode()) : CollectionsKt.plus(this.$filters.getLanguages(), this.$lang.getCode()), 31));
        return Unit.INSTANCE;
    }
}
