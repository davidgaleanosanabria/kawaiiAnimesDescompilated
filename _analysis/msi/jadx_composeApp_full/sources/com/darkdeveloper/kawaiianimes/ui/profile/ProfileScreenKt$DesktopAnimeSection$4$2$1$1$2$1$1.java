package com.darkdeveloper.kawaiianimes.ui.profile;

import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ProfileScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileScreenKt$DesktopAnimeSection$4$2$1$1$2$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class ProfileScreenKt$DesktopAnimeSection$4$2$1$1$2$1$1 implements Function0<Unit> {
    private /* synthetic */ Function1<Function1<? super Integer, Unit>, Unit> $onActivate;
    private /* synthetic */ Function1<Integer, Unit> $scrollByPage;
    private /* synthetic */ Function1<Integer, Unit> $onAnimeClick;
    private /* synthetic */ ProfileAnimeItem $anime;

    /* JADX WARN: Multi-variable type inference failed */
    ProfileScreenKt$DesktopAnimeSection$4$2$1$1$2$1$1(Function1<? super Function1<? super Integer, Unit>, Unit> function1, Function1<? super Integer, Unit> function2, Function1<? super Integer, Unit> function3, ProfileAnimeItem $anime) {
        this.$onActivate = function1;
        this.$scrollByPage = function2;
        this.$onAnimeClick = function3;
        this.$anime = $anime;
    }

    private void invoke() {
        this.$onActivate.invoke(this.$scrollByPage);
        this.$onAnimeClick.invoke(Integer.valueOf(this.$anime.getAnimeId()));
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1695invoke() {
        this.$onActivate.invoke(this.$scrollByPage);
        this.$onAnimeClick.invoke(Integer.valueOf(this.$anime.getAnimeId()));
        return Unit.INSTANCE;
    }
}
