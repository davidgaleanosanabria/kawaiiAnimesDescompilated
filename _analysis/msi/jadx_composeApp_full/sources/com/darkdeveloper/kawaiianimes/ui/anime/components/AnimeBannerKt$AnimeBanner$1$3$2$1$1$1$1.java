package com.darkdeveloper.kawaiianimes.ui.anime.components;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AnimeBanner.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/components/AnimeBannerKt$AnimeBanner$1$3$2$1$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class AnimeBannerKt$AnimeBanner$1$3$2$1$1$1$1 implements Function0<Unit> {
    private /* synthetic */ Function1<String, Unit> $onGenreClick;
    private /* synthetic */ String $genre;

    /* JADX WARN: Multi-variable type inference failed */
    AnimeBannerKt$AnimeBanner$1$3$2$1$1$1$1(Function1<? super String, Unit> function1, String $genre) {
        this.$onGenreClick = function1;
        this.$genre = $genre;
    }

    private void invoke() {
        Function1<String, Unit> function1 = this.$onGenreClick;
        if (function1 != null) {
            function1.invoke(this.$genre);
        }
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m767invoke() {
        Function1<String, Unit> function1 = this.$onGenreClick;
        if (function1 != null) {
            function1.invoke(this.$genre);
        }
        return Unit.INSTANCE;
    }
}
