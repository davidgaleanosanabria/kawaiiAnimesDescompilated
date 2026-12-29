package com.darkdeveloper.kawaiianimes.ui.search.components;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SearchFilterPanel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/components/SearchFilterPanelKt$YearSelectorSheet$1$1$1$1$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class SearchFilterPanelKt$YearSelectorSheet$1$1$1$1$1$1$1 implements Function0<Unit> {
    private /* synthetic */ Function1<String, Unit> $onYearSelected;
    private /* synthetic */ String $year;
    private /* synthetic */ Function0<Unit> $onDismiss;

    /* JADX WARN: Multi-variable type inference failed */
    SearchFilterPanelKt$YearSelectorSheet$1$1$1$1$1$1$1(Function1<? super String, Unit> function1, String $year, Function0<Unit> function0) {
        this.$onYearSelected = function1;
        this.$year = $year;
        this.$onDismiss = function0;
    }

    private void invoke() {
        this.$onYearSelected.invoke(this.$year);
        this.$onDismiss.invoke();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1797invoke() {
        this.$onYearSelected.invoke(this.$year);
        this.$onDismiss.invoke();
        return Unit.INSTANCE;
    }
}
