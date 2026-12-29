/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlinx.coroutines.DelayKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.AdNetworkPollingKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a^\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\nH\u0080@\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\f"}, d2={"pollAdNetwork", "", "shouldPoll", "Lkotlin/Function0;", "", "isBlocked", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "onResult", "Lkotlin/Function2;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp"})
public final class AdNetworkPollingKt {
    /*
     * Unable to fully structure code
     */
    public static final Object pollAdNetwork(Function0<Boolean> shouldPoll, Function1<? super Continuation<? super Boolean>, ? extends Object> isBlocked, Function2<? super Boolean, ? super Continuation<? super Boolean>, ? extends Object> onResult, Continuation<? super Unit> $completion) {
        if (!($completion instanceof pollAdNetwork.1)) ** GOTO lbl-1000
        var4_5 = $completion;
        if ((var4_5.label & -2147483648) != 0) {
            var4_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl($completion){
                Function0 L$0$5f790d9c;
                Function1 L$1$5f790d9c;
                Function2 L$2$5f790d9c;
                boolean Z$0;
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
                    return AdNetworkPollingKt.pollAdNetwork(null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
lbl12:
                // 2 sources

                while (((Boolean)shouldPoll.invoke()).booleanValue()) {
                    $continuation.L$0$5f790d9c = shouldPoll;
                    $continuation.L$1$5f790d9c = isBlocked;
                    $continuation.L$2$5f790d9c = onResult;
                    $continuation.label = 1;
                    if (DelayKt.delay((long)2000L, (Continuation)$continuation) == var5_6) {
                        return var5_6;
                    }
                    ** GOTO lbl26
                }
                break;
            }
            case 1: {
                onResult = $continuation.L$2$5f790d9c;
                isBlocked = $continuation.L$1$5f790d9c;
                shouldPoll = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
lbl26:
                // 2 sources

                if (!((Boolean)shouldPoll.invoke()).booleanValue()) {
                    return Unit.INSTANCE;
                }
                $continuation.L$0$5f790d9c = shouldPoll;
                $continuation.L$1$5f790d9c = isBlocked;
                $continuation.L$2$5f790d9c = onResult;
                $continuation.label = 2;
                v0 = isBlocked.invoke((Object)$continuation);
                if (v0 == var5_6) {
                    return var5_6;
                }
                ** GOTO lbl42
            }
            case 2: {
                onResult = $continuation.L$2$5f790d9c;
                isBlocked = $continuation.L$1$5f790d9c;
                shouldPoll = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl42:
                // 2 sources

                blocked = (Boolean)v0;
                if (!((Boolean)shouldPoll.invoke()).booleanValue()) ** GOTO lbl62
                $continuation.L$0$5f790d9c = shouldPoll;
                $continuation.L$1$5f790d9c = isBlocked;
                $continuation.L$2$5f790d9c = onResult;
                $continuation.Z$0 = var3_4;
                $continuation.label = 3;
                v1 = onResult.invoke((Object)Boxing.boxBoolean((boolean)(blocked != false)), (Object)$continuation);
                if (v1 == var5_6) {
                    return var5_6;
                }
                ** GOTO lbl61
            }
            case 3: {
                $continuation.Z$0;
                onResult = $continuation.L$2$5f790d9c;
                isBlocked = $continuation.L$1$5f790d9c;
                shouldPoll = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)var3_3);
                v1 = var3_3;
lbl61:
                // 2 sources

                if (((Boolean)v1).booleanValue()) ** GOTO lbl12
lbl62:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

