package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.MutableIntState;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: DesktopHeroBanner.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/DesktopHeroBannerKt$DesktopHeroBanner$7$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopHeroBanner.kt", l = {103}, nl = {104}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.DesktopHeroBannerKt$DesktopHeroBanner$7$1", v = 2)
final class DesktopHeroBannerKt$DesktopHeroBanner$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ List<Anime> $animes;
    private /* synthetic */ boolean $hovered;
    private /* synthetic */ MutableIntState $index$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopHeroBannerKt$DesktopHeroBanner$7$1(List<Anime> list, boolean $hovered, MutableIntState $index$delegate, Continuation<? super DesktopHeroBannerKt$DesktopHeroBanner$7$1> continuation) {
        super(2, continuation);
        this.$animes = list;
        this.$hovered = $hovered;
        this.$index$delegate = $index$delegate;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopHeroBannerKt$DesktopHeroBanner$7$1(this.$animes, this.$hovered, this.$index$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$animes.size() > 1 && !this.$hovered) {
                    this.label = 1;
                    if (DelayKt.delay(9000L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.$index$delegate.setIntValue((DesktopHeroBannerKt.DesktopHeroBanner$lambda$5(this.$index$delegate) + 1) % this.$animes.size());
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                this.$index$delegate.setIntValue((DesktopHeroBannerKt.DesktopHeroBanner$lambda$5(this.$index$delegate) + 1) % this.$animes.size());
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
