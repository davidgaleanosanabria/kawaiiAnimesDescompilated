package com.darkdeveloper.kawaiianimes.ui.explore;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ExploreScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/ExploreScreenKt$CategoryChips$1$1$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class ExploreScreenKt$CategoryChips$1$1$1$1$1 implements Function0<Unit> {
    private /* synthetic */ ExploreCategory $category;
    private /* synthetic */ Function1<ExploreCategory, Unit> $onCategorySelected;
    private /* synthetic */ Function0<Unit> $onCalendarClick;

    /* JADX WARN: Multi-variable type inference failed */
    ExploreScreenKt$CategoryChips$1$1$1$1$1(ExploreCategory $category, Function1<? super ExploreCategory, Unit> function1, Function0<Unit> function0) {
        this.$category = $category;
        this.$onCategorySelected = function1;
        this.$onCalendarClick = function0;
    }

    private void invoke() {
        if (this.$category != null) {
            this.$onCategorySelected.invoke(this.$category);
        } else {
            this.$onCalendarClick.invoke();
        }
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1210invoke() {
        if (this.$category != null) {
            this.$onCategorySelected.invoke(this.$category);
        } else {
            this.$onCalendarClick.invoke();
        }
        return Unit.INSTANCE;
    }
}
