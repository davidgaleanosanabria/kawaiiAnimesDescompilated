package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RevealWhenFocused.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/RevealWhenFocusedKt$revealWhenFocused$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "RevealWhenFocused.kt", l = {23}, nl = {25}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.episodes.RevealWhenFocusedKt$revealWhenFocused$1$1$1", v = 2)
@SourceDebugExtension({"SMAP\nRevealWhenFocused.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RevealWhenFocused.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/RevealWhenFocusedKt$revealWhenFocused$1$1$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,30:1\n55#2:31\n60#2:33\n85#3:32\n90#3:34\n*S KotlinDebug\n*F\n+ 1 RevealWhenFocused.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/RevealWhenFocusedKt$revealWhenFocused$1$1$1\n*L\n23#1:31\n23#1:33\n23#1:32\n23#1:34\n*E\n"})
final class RevealWhenFocusedKt$revealWhenFocused$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ boolean $focused;
    private /* synthetic */ BringIntoViewRequester $requester;
    private /* synthetic */ float $marginPx;
    private /* synthetic */ MutableState<IntSize> $size$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RevealWhenFocusedKt$revealWhenFocused$1$1$1(boolean $focused, BringIntoViewRequester $requester, float $marginPx, MutableState<IntSize> mutableState, Continuation<? super RevealWhenFocusedKt$revealWhenFocused$1$1$1> continuation) {
        super(2, continuation);
        this.$focused = $focused;
        this.$requester = $requester;
        this.$marginPx = $marginPx;
        this.$size$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new RevealWhenFocusedKt$revealWhenFocused$1$1$1(this.$focused, this.$requester, this.$marginPx, this.$size$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [androidx.compose.foundation.relocation.BringIntoViewRequester, androidx.compose.ui.geometry.Rect, long] */
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$focused && !IntSize.equals-impl0(RevealWhenFocusedKt.revealWhenFocused$lambda$0$2(this.$size$delegate), IntSize.Companion.getZero-YbymL2g())) {
                    ?? r0 = this.$requester;
                    float f = -this.$marginPx;
                    float f2 = -this.$marginPx;
                    float fRevealWhenFocused$lambda$0$2 = ((int) (RevealWhenFocusedKt.revealWhenFocused$lambda$0$2(this.$size$delegate) >> 32)) + this.$marginPx;
                    RevealWhenFocusedKt.revealWhenFocused$lambda$0$2(this.$size$delegate);
                    new Rect(f, f2, fRevealWhenFocused$lambda$0$2, ((int) r0) + this.$marginPx);
                    this.label = 1;
                    if (r0.bringIntoView((Rect) r0, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
