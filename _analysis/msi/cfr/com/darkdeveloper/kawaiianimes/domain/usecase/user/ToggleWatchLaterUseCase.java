/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.usecase.user;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ToggleWatchLaterUseCase;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086B\u00a2\u0006\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u000f"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleWatchLaterUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;)V", "invoke", "Lkotlin/Result;", "", "animeId", "", "isWatchLater", "", "invoke-0E7RQCE", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class ToggleWatchLaterUseCase {
    private final UserListsRepository repository;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public ToggleWatchLaterUseCase(UserListsRepository repository) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)repository, (String)"repository");
        this.repository = var1_1;
    }

    /*
     * Unable to fully structure code
     */
    public final Object invoke-0E7RQCE(int animeId, boolean isWatchLater, Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof invoke.1)) ** GOTO lbl-1000
        var4_4 = $completion;
        if ((var4_4.label & -2147483648) != 0) {
            var4_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                boolean Z$0;
                /* synthetic */ Object result;
                private /* synthetic */ ToggleWatchLaterUseCase this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = this.this$0.invoke-0E7RQCE(0, false, (Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!isWatchLater) break;
                $continuation.I$0 = animeId;
                $continuation.Z$0 = isWatchLater;
                $continuation.label = 1;
                v0 = this.repository.removeWatchLater-gIAlu-s(animeId, (Continuation<? super Result<Unit>>)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl27
            }
            case 1: {
                $continuation.Z$0;
                $continuation.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = ((Result)$result).unbox-impl();
lbl27:
                // 2 sources

                return v0;
            }
        }
        $continuation.I$0 = var1_1;
        $continuation.Z$0 = var2_2;
        $continuation.label = 2;
        v1 = this.repository.addWatchLater-gIAlu-s(animeId, (Continuation<? super Result<Unit>>)$continuation);
        if (v1 == var5_5) {
            return var5_5;
        }
        ** GOTO lbl42
        {
            case 2: {
                $continuation.Z$0;
                $continuation.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = ((Result)var3_3).unbox-impl();
lbl42:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

