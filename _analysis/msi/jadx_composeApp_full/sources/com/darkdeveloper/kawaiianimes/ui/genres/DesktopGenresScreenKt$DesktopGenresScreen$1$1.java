package com.darkdeveloper.kawaiianimes.ui.genres;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopGenresScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresScreenKt$DesktopGenresScreen$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopGenresScreenKt$DesktopGenresScreen$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    DesktopGenresScreenKt$DesktopGenresScreen$1$1(DesktopGenresViewModel desktopGenresViewModel) {
        super(1, desktopGenresViewModel, DesktopGenresViewModel.class, "setQuery", "setQuery(Ljava/lang/String;)V", 0);
    }

    private void invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((DesktopGenresViewModel) ((CallableReference) this).receiver).setQuery(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        String str = (String) p1;
        Intrinsics.checkNotNullParameter(str, "p0");
        ((DesktopGenresViewModel) ((CallableReference) this).receiver).setQuery(str);
        return Unit.INSTANCE;
    }
}
