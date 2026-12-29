/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.usecase.auth;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository;
import com.darkdeveloper.kawaiianimes.domain.usecase.auth.UpdateProfileUseCase;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005JR\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0086B\u00a2\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/UpdateProfileUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;)V", "invoke", "Lkotlin/Result;", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "name", "", "email", "currentPassword", "password", "avatar", "invoke-hUnOzRk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class UpdateProfileUseCase {
    private final AuthRepository repository;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public UpdateProfileUseCase(AuthRepository repository) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)repository, (String)"repository");
        this.repository = var1_1;
    }

    /*
     * Unable to fully structure code
     */
    public final Object invoke-hUnOzRk(String name, String email, String currentPassword, String password, String avatar, Continuation<? super Result<User>> $completion) {
        if (!($completion instanceof invoke.1)) ** GOTO lbl-1000
        var7_7 = $completion;
        if ((var7_7.label & -2147483648) != 0) {
            var7_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                private /* synthetic */ UpdateProfileUseCase this$0;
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
                    Object object = this.this$0.invoke-hUnOzRk(null, null, null, null, null, (Continuation<? super Result<User>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var8_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)password);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)avatar);
                $continuation.label = 1;
                v0 = this.repository.updateProfile-hUnOzRk(name, email, currentPassword, password, avatar, (Continuation<? super Result<User>>)$continuation);
                if (v0 == var8_8) {
                    return var8_8;
                }
                ** GOTO lbl35
            }
            case 1: {
                (String)$continuation.L$4;
                (String)$continuation.L$3;
                (String)$continuation.L$2;
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = ((Result)$result).unbox-impl();
lbl35:
                // 2 sources

                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object invoke-hUnOzRk$default$c88947f(UpdateProfileUseCase updateProfileUseCase, String string2, String string3, String string4, String string5, String string6, Continuation continuation, int n) {
        if ((n & 1) != 0) {
            string2 = null;
        }
        if ((n & 2) != 0) {
            string3 = null;
        }
        if ((n & 4) != 0) {
            string4 = null;
        }
        if ((n & 8) != 0) {
            string5 = null;
        }
        if ((n & 0x10) != 0) {
            string6 = null;
        }
        return updateProfileUseCase.invoke-hUnOzRk(string2, string3, string4, string5, string6, (Continuation<? super Result<User>>)continuation);
    }
}

