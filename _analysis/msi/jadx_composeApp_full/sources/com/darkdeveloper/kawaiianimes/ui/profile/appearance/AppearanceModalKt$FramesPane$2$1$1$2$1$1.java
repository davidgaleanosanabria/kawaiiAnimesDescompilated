package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppearanceModal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModalKt$FramesPane$2$1$1$2$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class AppearanceModalKt$FramesPane$2$1$1$2$1$1 implements Function0<Unit> {
    private /* synthetic */ AppearanceEditorState $editor;
    private /* synthetic */ int $index;

    AppearanceModalKt$FramesPane$2$1$1$2$1$1(AppearanceEditorState $editor, int $index) {
        this.$editor = $editor;
        this.$index = $index;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceModalKt$FramesPane$2$1$1$2$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppearanceModal.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModalKt$FramesPane$2$1$1$2$1$1$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final class AnonymousClass1 implements Function1<ProfileAppearance, Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
        }

        private static void invoke(ProfileAppearance it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
            Intrinsics.checkNotNullParameter((ProfileAppearance) p1, "it");
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceModalKt$FramesPane$2$1$1$2$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: AppearanceModal.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModalKt$FramesPane$2$1$1$2$1$1$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final class AnonymousClass2 implements Function0<Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
        }

        private static void invoke() {
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final /* bridge */ /* synthetic */ Object m1723invoke() {
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceModalKt$FramesPane$2$1$1$2$1$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: AppearanceModal.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModalKt$FramesPane$2$1$1$2$1$1$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final class AnonymousClass3 implements Function0<Unit> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        AnonymousClass3() {
        }

        private static void invoke() {
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final /* bridge */ /* synthetic */ Object m1725invoke() {
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private void invoke() throws NoWhenBranchMatchedException {
        this.$editor.focus(AppearanceZone.Frames, 0, this.$index);
        this.$editor.activate(false, new AppearanceCallbacks(AnonymousClass1.INSTANCE, AnonymousClass2.INSTANCE, AnonymousClass3.INSTANCE));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1720invoke() throws NoWhenBranchMatchedException {
        this.$editor.focus(AppearanceZone.Frames, 0, this.$index);
        this.$editor.activate(false, new AppearanceCallbacks(AnonymousClass1.INSTANCE, AnonymousClass2.INSTANCE, AnonymousClass3.INSTANCE));
        return Unit.INSTANCE;
    }
}
