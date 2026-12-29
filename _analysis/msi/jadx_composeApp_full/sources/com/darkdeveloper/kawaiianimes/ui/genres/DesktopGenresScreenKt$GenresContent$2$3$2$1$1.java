package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopGenresScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresScreenKt$GenresContent$2$3$2$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopGenresScreenKt$GenresContent$2$3$2$1$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    private /* synthetic */ List<GenreEntry> $visible;
    private /* synthetic */ MutableState<String> $focusedSlug$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopGenresScreenKt$GenresContent$2$3$2$1$1(List<GenreEntry> list, MutableState<String> mutableState) {
        super(1, Intrinsics.Kotlin.class, "moveTo", "GenresContent$lambda$9$moveTo(Ljava/util/List;Landroidx/compose/runtime/MutableState;I)V", 0);
        this.$visible = list;
        this.$focusedSlug$delegate = mutableState;
    }

    private void invoke(int p0) {
        DesktopGenresScreenKt.access$GenresContent$lambda$9$moveTo(this.$visible, this.$focusedSlug$delegate, p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        DesktopGenresScreenKt.access$GenresContent$lambda$9$moveTo(this.$visible, this.$focusedSlug$delegate, ((Number) p1).intValue());
        return Unit.INSTANCE;
    }
}
