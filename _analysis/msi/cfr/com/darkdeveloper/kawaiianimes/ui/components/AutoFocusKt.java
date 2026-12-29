/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.ui.focus.FocusRequester
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.DelayKt
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.ui.focus.FocusRequester;
import com.darkdeveloper.kawaiianimes.ui.components.AutoFocusKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.DelayKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a \u0010\u0004\u001a\u00020\u0005*\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0080@\u00a2\u0006\u0002\u0010\n\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"AUTO_FOCUS_TRIES", "", "AUTO_FOCUS_RETRY_MS", "", "requestWhenReady", "", "Landroidx/compose/ui/focus/FocusRequester;", "isFocused", "Lkotlin/Function0;", "", "(Landroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nAutoFocus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoFocus.kt\ncom/darkdeveloper/kawaiianimes/ui/components/AutoFocusKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,16:1\n1#2:17\n*E\n"})
public final class AutoFocusKt {
    private static final int AUTO_FOCUS_TRIES = 40;
    private static final long AUTO_FOCUS_RETRY_MS = 50L;

    /*
     * Unable to fully structure code
     */
    public static final Object requestWhenReady(FocusRequester $this$requestWhenReady, Function0<Boolean> isFocused, Continuation<? super Unit> $completion) {
        if (!($completion instanceof requestWhenReady.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl((Continuation<? super requestWhenReady.1>)var2_2){
                FocusRequester L$0$5f790d9c;
                Function0 L$1$5f790d9c;
                int I$0;
                int I$1;
                int I$2;
                /* synthetic */ Object result;
                int label;
                {
                    void var1_1;
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return AutoFocusKt.requestWhenReady(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_3 = 40;
                var3_8 = 0;
lbl14:
                // 2 sources

                while (var3_8 < var2_3) {
                    it = var3_8;
                    if (((Boolean)isFocused.invoke()).booleanValue()) {
                        return Unit.INSTANCE;
                    }
                    var5_9 = $this$requestWhenReady;
                    try {
                        Result.constructor-impl((Object)Boxing.boxBoolean((boolean)FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)var5_9, (int)0, (int)1, null)));
                    }
                    catch (Throwable var5_10) {
                        Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var5_10));
                    }
                    $continuation.L$0$5f790d9c = $this$requestWhenReady;
                    $continuation.L$1$5f790d9c = isFocused;
                    $continuation.I$0 = var2_3;
                    $continuation.I$1 = var3_8;
                    $continuation.I$2 = it;
                    $continuation.label = 1;
                    if (DelayKt.delay((long)50L, (Continuation)$continuation) == var7_7) {
                        return var7_7;
                    }
                    ** GOTO lbl46
                }
                break;
            }
            case 1: {
                $continuation.I$2;
                var3_8 = $continuation.I$1;
                var2_3 = $continuation.I$0;
                isFocused = $continuation.L$1$5f790d9c;
                $this$requestWhenReady = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)var4_5);
lbl46:
                // 2 sources

                ++var3_8;
                ** GOTO lbl14
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

