package com.darkdeveloper.kawaiianimes.ui.search;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopSearchScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/DesktopSearchScreenKt$DesktopSearchScreen$5$4$4$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopSearchScreenKt$DesktopSearchScreen$5$4$4$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    private /* synthetic */ SearchActions $actions;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopSearchScreenKt$DesktopSearchScreen$5$4$4$1(SearchActions $actions) {
        super(1, Intrinsics.Kotlin.class, "setQuery", "DesktopSearchScreen$setQuery(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchActions;Ljava/lang/String;)V", 0);
        this.$actions = $actions;
    }

    private void invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        DesktopSearchScreenKt.DesktopSearchScreen$setQuery(this.$actions, p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        String str = (String) p1;
        Intrinsics.checkNotNullParameter(str, "p0");
        DesktopSearchScreenKt.DesktopSearchScreen$setQuery(this.$actions, str);
        return Unit.INSTANCE;
    }
}
