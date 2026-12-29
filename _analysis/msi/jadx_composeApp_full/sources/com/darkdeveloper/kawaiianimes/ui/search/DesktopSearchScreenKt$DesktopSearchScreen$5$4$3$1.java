package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopSearchScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/DesktopSearchScreenKt$DesktopSearchScreen$5$4$3$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopSearchScreenKt$DesktopSearchScreen$5$4$3$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private /* synthetic */ SearchContent $content;
    private /* synthetic */ MutableState<SearchZone> $zone$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopSearchScreenKt$DesktopSearchScreen$5$4$3$1(SearchContent $content, MutableState<SearchZone> mutableState) {
        super(0, Intrinsics.Kotlin.class, "toResults", "DesktopSearchScreen$toResults(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$content = $content;
        this.$zone$delegate = mutableState;
    }

    private void invoke() {
        DesktopSearchScreenKt.DesktopSearchScreen$toResults(this.$content, this.$zone$delegate);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1747invoke() {
        DesktopSearchScreenKt.DesktopSearchScreen$toResults(this.$content, this.$zone$delegate);
        return Unit.INSTANCE;
    }
}
