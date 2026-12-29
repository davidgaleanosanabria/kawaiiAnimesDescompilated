package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AnimeDetailSections.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailSectionsKt$rememberDeferredReady$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "AnimeDetailSections.kt", l = {229}, nl = {229}, i = {0}, s = {"I$2"}, n = {"it"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailSectionsKt$rememberDeferredReady$1$1", v = 2)
@SourceDebugExtension({"SMAP\nAnimeDetailSections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeDetailSections.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailSectionsKt$rememberDeferredReady$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,237:1\n1#2:238\n*E\n"})
final class AnimeDetailSectionsKt$rememberDeferredReady$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int I$0;
    private int I$1;
    private int I$2;
    private int label;
    private /* synthetic */ Object $key;
    private /* synthetic */ int $frames;
    private /* synthetic */ MutableState<Boolean> $ready$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnimeDetailSectionsKt$rememberDeferredReady$1$1(Object $key, int $frames, MutableState<Boolean> mutableState, Continuation<? super AnimeDetailSectionsKt$rememberDeferredReady$1$1> continuation) {
        super(2, continuation);
        this.$key = $key;
        this.$frames = $frames;
        this.$ready$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new AnimeDetailSectionsKt$rememberDeferredReady$1$1(this.$key, this.$frames, this.$ready$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0071 A[LOOP:0: B:7:0x0032->B:14:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:22:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    public final Object invokeSuspend(Object $result) {
        int i;
        int i2;
        Function1 function1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$key != null) {
                    i = this.$frames;
                    i2 = 0;
                    while (i2 < i) {
                        int it = i2;
                        function1 = (v0) -> {
                            return invokeSuspend$lambda$0$0(v0);
                        };
                        this.I$0 = i;
                        this.I$1 = i2;
                        this.I$2 = it;
                        this.label = 1;
                        if (MonotonicFrameClockKt.withFrameNanos(function1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i2++;
                    }
                    this.$ready$delegate.setValue(true);
                }
                return Unit.INSTANCE;
            case 1:
                int i3 = this.I$2;
                int i4 = this.I$1;
                i = this.I$0;
                ResultKt.throwOnFailure($result);
                i2 = i4 + 1;
                while (i2 < i) {
                    int it2 = i2;
                    function1 = (v0) -> {
                        return invokeSuspend$lambda$0$0(v0);
                    };
                    this.I$0 = i;
                    this.I$1 = i2;
                    this.I$2 = it2;
                    this.label = 1;
                    if (MonotonicFrameClockKt.withFrameNanos(function1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i2++;
                }
                this.$ready$delegate.setValue(true);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private static final Unit invokeSuspend$lambda$0$0(long it) {
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
