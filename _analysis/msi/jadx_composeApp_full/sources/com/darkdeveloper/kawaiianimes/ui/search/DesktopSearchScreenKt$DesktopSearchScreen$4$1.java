package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: DesktopSearchScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/DesktopSearchScreenKt$DesktopSearchScreen$4$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopSearchScreen.kt", l = {83}, nl = {84}, i = {0, 0}, s = {"L$0", "I$2"}, n = {"$this$LaunchedEffect", "it"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchScreenKt$DesktopSearchScreen$4$1", v = 2)
@SourceDebugExtension({"SMAP\nDesktopSearchScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSearchScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/search/DesktopSearchScreenKt$DesktopSearchScreen$4$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,338:1\n1#2:339\n*E\n"})
final class DesktopSearchScreenKt$DesktopSearchScreen$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private FocusRequester L$1$5f790d9c;
    private int I$0;
    private int I$1;
    private int I$2;
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ FocusManager $focusManager;
    private /* synthetic */ MutableState<SearchZone> $zone$delegate;
    private /* synthetic */ FocusRequester $searchFocus;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopSearchScreenKt$DesktopSearchScreen$4$1(FocusManager $focusManager, MutableState<SearchZone> mutableState, FocusRequester $searchFocus, Continuation<? super DesktopSearchScreenKt$DesktopSearchScreen$4$1> continuation) {
        super(2, continuation);
        this.$focusManager = $focusManager;
        this.$zone$delegate = mutableState;
        this.$searchFocus = $searchFocus;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> desktopSearchScreenKt$DesktopSearchScreen$4$1 = new DesktopSearchScreenKt$DesktopSearchScreen$4$1(this.$focusManager, this.$zone$delegate, this.$searchFocus, continuation);
        desktopSearchScreenKt$DesktopSearchScreen$4$1.L$0 = value;
        return desktopSearchScreenKt$DesktopSearchScreen$4$1;
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0081  */
    /* JADX WARN: Code duplicated, block: B:22:0x00cd A[LOOP:0: B:7:0x0045->B:22:0x00cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x004b  */
    public final Object invokeSuspend(Object $result) {
        int i;
        FocusRequester focusRequester;
        int i2;
        int it;
        Object obj;
        CoroutineScope $this$LaunchedEffect = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (DesktopSearchScreenKt.DesktopSearchScreen$lambda$2(this.$zone$delegate) == SearchZone.Field) {
                    i = 12;
                    focusRequester = this.$searchFocus;
                    i2 = 0;
                    while (i2 < i) {
                        it = i2;
                        try {
                            Result.Companion companion = Result.Companion;
                            obj = Result.constructor-impl(Boxing.boxBoolean(FocusRequester.requestFocus-3ESFkO8$default(focusRequester, 0, 1, (Object) null)));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        if (Result.isSuccess-impl(obj)) {
                            return Unit.INSTANCE;
                        }
                        this.L$0 = $this$LaunchedEffect;
                        this.L$1$5f790d9c = focusRequester;
                        this.I$0 = i;
                        this.I$1 = i2;
                        this.I$2 = it;
                        this.label = 1;
                        if (DelayKt.delay(40L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i2++;
                        break;
                    }
                } else {
                    FocusManager.clearFocus$default(this.$focusManager, false, 1, (Object) null);
                }
                return Unit.INSTANCE;
            case 1:
                int i3 = this.I$2;
                int i4 = this.I$1;
                i = this.I$0;
                focusRequester = this.L$1$5f790d9c;
                ResultKt.throwOnFailure($result);
                i2 = i4 + 1;
                while (i2 < i) {
                    it = i2;
                    Result.Companion companion3 = Result.Companion;
                    obj = Result.constructor-impl(Boxing.boxBoolean(FocusRequester.requestFocus-3ESFkO8$default(focusRequester, 0, 1, (Object) null)));
                    if (Result.isSuccess-impl(obj)) {
                        return Unit.INSTANCE;
                    }
                    this.L$0 = $this$LaunchedEffect;
                    this.L$1$5f790d9c = focusRequester;
                    this.I$0 = i;
                    this.I$1 = i2;
                    this.I$2 = it;
                    this.label = 1;
                    if (DelayKt.delay(40L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i2++;
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
