package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.ui.focus.FocusRequester;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: AutoFocus.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/AutoFocusKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a \u0010\u0004\u001a\u00020\u0005*\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0080@¢\u0006\u0002\u0010\n\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"AUTO_FOCUS_TRIES", "", "AUTO_FOCUS_RETRY_MS", "", "requestWhenReady", "", "Landroidx/compose/ui/focus/FocusRequester;", "isFocused", "Lkotlin/Function0;", "", "(Landroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nAutoFocus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoFocus.kt\ncom/darkdeveloper/kawaiianimes/ui/components/AutoFocusKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,16:1\n1#2:17\n*E\n"})
public final class AutoFocusKt {
    private static final int AUTO_FOCUS_TRIES = 40;
    private static final long AUTO_FOCUS_RETRY_MS = 50;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.components.AutoFocusKt$requestWhenReady$1, reason: invalid class name */
    /* JADX INFO: compiled from: AutoFocus.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/AutoFocusKt$requestWhenReady$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AutoFocus.kt", l = {13}, nl = {14}, i = {0, 0, 0}, s = {"L$0", "L$1", "I$2"}, n = {"$this$requestWhenReady", "isFocused", "it"}, m = "requestWhenReady", c = "com.darkdeveloper.kawaiianimes.ui.components.AutoFocusKt", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        FocusRequester L$0$5f790d9c;
        Function0 L$1$5f790d9c;
        int I$0;
        int I$1;
        int I$2;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AutoFocusKt.requestWhenReady(null, null, (Continuation) this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public static final Object requestWhenReady(FocusRequester $this$requestWhenReady, Function0<Boolean> function0, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        int i;
        int i2;
        if (continuation instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass2 = (AnonymousClass1) continuation;
            anonymousClass1 = anonymousClass2;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                i = AUTO_FOCUS_TRIES;
                i2 = 0;
                break;
            case 1:
                int i3 = anonymousClass1.I$2;
                int i4 = anonymousClass1.I$1;
                i = anonymousClass1.I$0;
                function0 = anonymousClass1.L$1$5f790d9c;
                $this$requestWhenReady = anonymousClass1.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                i2 = i4 + 1;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (i2 < i) {
            int it = i2;
            if (((Boolean) function0.invoke()).booleanValue()) {
                return Unit.INSTANCE;
            }
            FocusRequester focusRequester = $this$requestWhenReady;
            try {
                Result.Companion companion = Result.Companion;
                Result.constructor-impl(Boxing.boxBoolean(FocusRequester.requestFocus-3ESFkO8$default(focusRequester, 0, 1, (Object) null)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            AnonymousClass1 anonymousClass3 = anonymousClass1;
            anonymousClass3.L$0$5f790d9c = $this$requestWhenReady;
            anonymousClass1.L$1$5f790d9c = function0;
            anonymousClass1.I$0 = i;
            anonymousClass1.I$1 = i2;
            anonymousClass1.I$2 = it;
            anonymousClass1.label = 1;
            if (DelayKt.delay(AUTO_FOCUS_RETRY_MS, anonymousClass3) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i2++;
        }
        return Unit.INSTANCE;
    }
}
