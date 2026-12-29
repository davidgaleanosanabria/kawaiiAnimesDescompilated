package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopSearchScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/DesktopSearchScreenKt$DesktopSearchScreen$5$4$11$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopSearchScreenKt$DesktopSearchScreen$5$4$11$1 extends FunctionReferenceImpl implements Function1<SearchItem, Unit> {
    private /* synthetic */ SearchContent $content;
    private /* synthetic */ SearchActions $actions;
    private /* synthetic */ MutableState<String> $focusedKey$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopSearchScreenKt$DesktopSearchScreen$5$4$11$1(SearchContent $content, SearchActions $actions, MutableState<String> mutableState) {
        super(1, Intrinsics.Kotlin.class, "removeFromHistory", "DesktopSearchScreen$removeFromHistory(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;Lcom/darkdeveloper/kawaiianimes/ui/search/SearchActions;Landroidx/compose/runtime/MutableState;Lcom/darkdeveloper/kawaiianimes/ui/search/SearchItem;)V", 0);
        this.$content = $content;
        this.$actions = $actions;
        this.$focusedKey$delegate = mutableState;
    }

    private void invoke(SearchItem p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        DesktopSearchScreenKt.DesktopSearchScreen$removeFromHistory(this.$content, this.$actions, this.$focusedKey$delegate, p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        SearchItem searchItem = (SearchItem) p1;
        Intrinsics.checkNotNullParameter(searchItem, "p0");
        DesktopSearchScreenKt.DesktopSearchScreen$removeFromHistory(this.$content, this.$actions, this.$focusedKey$delegate, searchItem);
        return Unit.INSTANCE;
    }
}
