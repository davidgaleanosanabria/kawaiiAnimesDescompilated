package com.darkdeveloper.kawaiianimes.ui.search.components;

import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SearchFilterPanel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/components/SearchFilterPanelKt$SearchFilterPanel$1$2$1$1$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
@SourceDebugExtension({"SMAP\nSearchFilterPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchFilterPanel.kt\ncom/darkdeveloper/kawaiianimes/ui/search/components/SearchFilterPanelKt$SearchFilterPanel$1$2$1$1$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,657:1\n1#2:658\n*E\n"})
final class SearchFilterPanelKt$SearchFilterPanel$1$2$1$1$1$1$1 implements Function0<Unit> {
    private /* synthetic */ Function1<FilterOptions, Unit> $onFiltersChange;
    private /* synthetic */ FilterOptions $filters;
    private /* synthetic */ String $value;

    /* JADX WARN: Multi-variable type inference failed */
    SearchFilterPanelKt$SearchFilterPanel$1$2$1$1$1$1$1(Function1<? super FilterOptions, Unit> function1, FilterOptions $filters, String $value) {
        this.$onFiltersChange = function1;
        this.$filters = $filters;
        this.$value = $value;
    }

    private void invoke() {
        String str;
        Function1<FilterOptions, Unit> function1 = this.$onFiltersChange;
        FilterOptions filterOptions = this.$filters;
        String str2 = null;
        String str3 = this.$value;
        if (str3.length() == 0) {
            filterOptions = filterOptions;
            str2 = null;
            str = null;
        } else {
            str = str3;
        }
        function1.invoke(FilterOptions.copy$default$22fbc995(filterOptions, str2, str, null, null, null, null, 61));
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1791invoke() {
        String str;
        Function1<FilterOptions, Unit> function1 = this.$onFiltersChange;
        FilterOptions filterOptions = this.$filters;
        String str2 = null;
        String str3 = this.$value;
        if (str3.length() == 0) {
            filterOptions = filterOptions;
            str2 = null;
            str = null;
        } else {
            str = str3;
        }
        function1.invoke(FilterOptions.copy$default$22fbc995(filterOptions, str2, str, null, null, null, null, 61));
        return Unit.INSTANCE;
    }
}
