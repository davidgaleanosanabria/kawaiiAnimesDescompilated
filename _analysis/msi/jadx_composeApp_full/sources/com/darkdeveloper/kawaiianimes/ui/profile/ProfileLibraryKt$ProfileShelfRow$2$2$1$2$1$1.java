package com.darkdeveloper.kawaiianimes.ui.profile;

import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ProfileLibrary.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileLibraryKt$ProfileShelfRow$2$2$1$2$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class ProfileLibraryKt$ProfileShelfRow$2$2$1$2$1$1 implements Function0<Unit> {
    private /* synthetic */ Function1<Integer, Unit> $onAnime;
    private /* synthetic */ ProfileAnimeItem $item;

    /* JADX WARN: Multi-variable type inference failed */
    ProfileLibraryKt$ProfileShelfRow$2$2$1$2$1$1(Function1<? super Integer, Unit> function1, ProfileAnimeItem $item) {
        this.$onAnime = function1;
        this.$item = $item;
    }

    private void invoke() {
        this.$onAnime.invoke(Integer.valueOf(this.$item.getAnimeId()));
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1675invoke() {
        this.$onAnime.invoke(Integer.valueOf(this.$item.getAnimeId()));
        return Unit.INSTANCE;
    }
}
