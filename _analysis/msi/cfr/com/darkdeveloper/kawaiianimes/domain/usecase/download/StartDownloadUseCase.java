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
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.usecase.download;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementRequiredException;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadRequest;
import com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.StartDownloadUseCase;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0086B\u00a2\u0006\u0004\b\r\u0010\u000eJ:\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011H\u0082@\u00a2\u0006\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/StartDownloadUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;", "premiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;)V", "invoke", "Lkotlin/Result;", "", "request", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadRequest;", "invoke-gIAlu-s", "(Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authorize", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "authorize-gIAlu-s", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class StartDownloadUseCase {
    private final DownloadRepository repository;
    private final PremiumEntitlementAuthorizer premiumEntitlement;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public StartDownloadUseCase(DownloadRepository repository, PremiumEntitlementAuthorizer premiumEntitlement) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)repository, (String)"repository");
        Intrinsics.checkNotNullParameter((Object)premiumEntitlement, (String)"premiumEntitlement");
        this.repository = var1_1;
        this.premiumEntitlement = var2_2;
    }

    /*
     * Unable to fully structure code
     */
    public final Object invoke-gIAlu-s(DownloadRequest request, Continuation<? super Result<String>> $completion) {
        if (!($completion instanceof invoke.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, (Continuation<? super invoke.1>)var2_2){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ StartDownloadUseCase this$0;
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
                    Object object = this.this$0.invoke-gIAlu-s(null, (Continuation<? super Result<String>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable(null);
                $continuation.label = 1;
                v0 = this.authorize-gIAlu-s((Function1<? super Continuation<? super Result<String>>, ? extends Object>)((Function1)new Function1<Continuation<? super Result<? extends String>>, Object>(this, null, null){
                    private int label;
                    private /* synthetic */ StartDownloadUseCase this$0;
                    private /* synthetic */ DownloadRequest $request;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$request = var2_2;
                        super(1, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object $result) {
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                this.label = 1;
                                Object object2 = StartDownloadUseCase.access$getRepository$p(this.this$0).startDownload-gIAlu-s(this.$request, (Continuation<? super Result<String>>)((Continuation)this));
                                if (object2 != object) return Result.box-impl((Object)object2);
                                return object;
                            }
                            case 1: {
                                void var1_1;
                                ResultKt.throwOnFailure((Object)$result);
                                Object object2 = ((Result)var1_1).unbox-impl();
                                return Result.box-impl((Object)object2);
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Continuation<?> $completion) {
                        void var1_1;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(Continuation<? super Result<String>> p1) {
                        void var1_1;
                        return (this.create((Continuation)var1_1)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation<? super Result<String>>)$continuation);
                if (v0 == var2_2) {
                    return var2_2;
                }
                ** GOTO lbl23
            }
            case 1: {
                (DownloadRequest)var3_3.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = ((Result)var1_1).unbox-impl();
lbl23:
                // 2 sources

                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object authorize-gIAlu-s(Function1<? super Continuation<? super Result<String>>, ? extends Object> block, Continuation<? super Result<String>> $completion) {
        if (!($completion instanceof authorize.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ StartDownloadUseCase this$0;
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
                    Object object = StartDownloadUseCase.access$authorize-gIAlu-s(this.this$0, null, (Continuation)this);
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!this.premiumEntitlement.hasValidEntitlement()) break;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 1;
                v0 = block.invoke((Object)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl24
            }
            case 1: {
                (Function1)var3_3.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = var2_2;
lbl24:
                // 2 sources

                return ((Result)v0).unbox-impl();
            }
        }
        return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new PremiumEntitlementRequiredException()));
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ DownloadRepository access$getRepository$p(StartDownloadUseCase $this) {
        return $this.repository;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$authorize-gIAlu-s(StartDownloadUseCase $this, Function1 block, Continuation $completion) {
        void var2_2;
        return $this.authorize-gIAlu-s(null, (Continuation<? super Result<String>>)var2_2);
    }
}

