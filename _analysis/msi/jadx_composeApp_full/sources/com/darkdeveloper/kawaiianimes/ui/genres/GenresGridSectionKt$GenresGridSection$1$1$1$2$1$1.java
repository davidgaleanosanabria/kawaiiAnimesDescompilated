package com.darkdeveloper.kawaiianimes.ui.genres;

import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: GenresGridSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenresGridSectionKt$GenresGridSection$1$1$1$2$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class GenresGridSectionKt$GenresGridSection$1$1$1$2$1$1 implements Function0<Unit> {
    private /* synthetic */ Function1<String, Unit> $onGenreClick;
    private /* synthetic */ Genre $genre;

    /* JADX WARN: Multi-variable type inference failed */
    GenresGridSectionKt$GenresGridSection$1$1$1$2$1$1(Function1<? super String, Unit> function1, Genre $genre) {
        this.$onGenreClick = function1;
        this.$genre = $genre;
    }

    private void invoke() {
        this.$onGenreClick.invoke(this.$genre.getSlug());
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1234invoke() {
        this.$onGenreClick.invoke(this.$genre.getSlug());
        return Unit.INSTANCE;
    }
}
