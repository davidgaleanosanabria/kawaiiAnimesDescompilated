package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.runtime.MutableState;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailFocusMemoryKt;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailLayout;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailNavigation;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailZone;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AnimeDetailScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt$AnimeDetailScreen$3$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "AnimeDetailScreen.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailScreenKt$AnimeDetailScreen$3$1", v = 2)
final class AnimeDetailScreenKt$AnimeDetailScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ DetailLayout $layout;
    private /* synthetic */ boolean $bodyReady;
    private /* synthetic */ MutableState<DetailZone> $zone$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnimeDetailScreenKt$AnimeDetailScreen$3$1(DetailLayout $layout, boolean $bodyReady, MutableState<DetailZone> mutableState, Continuation<? super AnimeDetailScreenKt$AnimeDetailScreen$3$1> continuation) {
        super(2, continuation);
        this.$layout = $layout;
        this.$bodyReady = $bodyReady;
        this.$zone$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new AnimeDetailScreenKt$AnimeDetailScreen$3$1(this.$layout, this.$bodyReady, this.$zone$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        DetailZone clamped = DetailFocusMemoryKt.clamp(DetailNavigation.INSTANCE, AnimeDetailScreenKt.AnimeDetailScreen$lambda$13(this.$zone$delegate), this.$layout);
        if (!Intrinsics.areEqual(clamped, AnimeDetailScreenKt.AnimeDetailScreen$lambda$13(this.$zone$delegate)) && this.$bodyReady) {
            this.$zone$delegate.setValue(clamped);
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
