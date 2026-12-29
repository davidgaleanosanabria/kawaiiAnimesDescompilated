/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.SharingStarted
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementClaims;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementVerifier;
import com.darkdeveloper.kawaiianimes.data.security.PremiumTimeReference;
import com.darkdeveloper.kawaiianimes.data.security.PremiumTimeReferenceKt;
import com.darkdeveloper.kawaiianimes.di.ApplicationScope;
import com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\b\u0010\u0013\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0096\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\r\u0010\u0012\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementManager;", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "authRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "applicationScope", "Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;", "time", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference;)V", "verifiedLicense", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementManager$VerifiedLicense;", "isPremium", "Lkotlinx/coroutines/flow/StateFlow;", "", "isPremium$annotations", "()V", "()Lkotlinx/coroutines/flow/StateFlow;", "hasValidEntitlement", "VerifiedLicense", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class PremiumEntitlementManager
implements PremiumEntitlementAuthorizer {
    private final AuthRepository authRepository;
    private final ApplicationScope applicationScope;
    private final PremiumTimeReference time;
    private final MutableStateFlow<VerifiedLicense> verifiedLicense;
    private final StateFlow<Boolean> isPremium;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private PremiumEntitlementManager(AuthRepository authRepository, ApplicationScope applicationScope, PremiumTimeReference time) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)authRepository, (String)"authRepository");
        Intrinsics.checkNotNullParameter((Object)applicationScope, (String)"applicationScope");
        Intrinsics.checkNotNullParameter((Object)time, (String)"time");
        this.authRepository = var1_1;
        this.applicationScope = var2_2;
        this.time = var3_3;
        this.verifiedLicense = StateFlowKt.MutableStateFlow(null);
        this.isPremium = FlowKt.stateIn((Flow)FlowKt.distinctUntilChanged((Flow)FlowKt.transformLatest((Flow)((Flow)this.verifiedLicense), (Function3)((Function3)new Function3<FlowCollector<? super Boolean>, VerifiedLicense, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ FlowCollector L$0$5f790d9c;
            private /* synthetic */ VerifiedLicense L$1$5f790d9c;
            private /* synthetic */ PremiumEntitlementManager this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(3, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = this.L$0$5f790d9c;
                var3_3 = this.L$1$5f790d9c;
                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
lbl7:
                        // 3 sources

                        while (true) {
                            this.L$0$5f790d9c = $this$transformLatest;
                            this.L$1$5f790d9c = license;
                            this.label = 1;
                            if ($this$transformLatest.emit((Object)Boxing.boxBoolean((boolean)this.this$0.hasValidEntitlement()), (Continuation)this) == var4_4) {
                                return var4_4;
                            }
                            ** GOTO lbl16
                            break;
                        }
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
lbl16:
                        // 2 sources

                        if (license == null) break;
                        this.L$0$5f790d9c = $this$transformLatest;
                        this.L$1$5f790d9c = license;
                        this.label = 2;
                        if (DelayKt.delay((long)1000L, (Continuation)((Continuation)this)) != var4_4) ** GOTO lbl7
                        return var4_4;
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        ** continue;
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector<? super Boolean> p1, VerifiedLicense p2, Continuation<? super Unit> p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0$5f790d9c = var1_1;
                var3_3.L$1$5f790d9c = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        }))), (CoroutineScope)this.applicationScope, (SharingStarted)SharingStarted.Companion.getEagerly(), (Object)Boolean.FALSE);
        BuildersKt.launch$default((CoroutineScope)this.applicationScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ PremiumEntitlementManager this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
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
                        if (FlowKt.combine(this.this$0.authRepository.observePremiumEntitlement(), this.this$0.authRepository.observeToken(), (Function3)((Function3)new Function3<String, String, Continuation<? super Pair<? extends String, ? extends String>>, Object>(null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ Object L$1;
                            {
                                void var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void var1_1;
                                String string2 = (String)this.L$0;
                                String string3 = (String)this.L$1;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)var1_1);
                                return TuplesKt.to((Object)string2, (Object)string3);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private static Object invoke(String p1, String p2, Continuation<? super Pair<String, String>> p3) {
                                void var1_1;
                                String string2;
                                var var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = string2;
                                var2_2.L$1 = var1_1;
                                return var2_2.invokeSuspend(Unit.INSTANCE);
                            }
                        })).collect(new FlowCollector(this.this$0){
                            private /* synthetic */ PremiumEntitlementManager this$0;
                            {
                                void var1_1;
                                this.this$0 = var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object emit$53fa0804$69b5c875(Pair<String, String> pair) {
                                VerifiedLicense verifiedLicense;
                                String entitlement = (String)pair.component1();
                                String token = (String)pair.component2();
                                MutableStateFlow mutableStateFlow = this.this$0.verifiedLicense;
                                if (entitlement != null && token != null) {
                                    PremiumEntitlementClaims premiumEntitlementClaims = PremiumEntitlementVerifier.INSTANCE.authenticate$KawaiiAnimesKMP_composeApp(entitlement, token);
                                    if (premiumEntitlementClaims != null) {
                                        void var2_2;
                                        MutableStateFlow mutableStateFlow2 = mutableStateFlow;
                                        verifiedLicense = new VerifiedLicense((String)pair, (String)var2_2, premiumEntitlementClaims);
                                        mutableStateFlow = mutableStateFlow2;
                                    } else {
                                        verifiedLicense = null;
                                    }
                                } else {
                                    verifiedLicense = null;
                                }
                                mutableStateFlow.setValue(verifiedLicense);
                                return Unit.INSTANCE;
                            }
                        }, (Continuation)this) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    public /* synthetic */ PremiumEntitlementManager(AuthRepository authRepository, ApplicationScope applicationScope, PremiumTimeReference premiumTimeReference, int n) {
        premiumTimeReference = PremiumTimeReferenceKt.getAppPremiumTime();
        this(authRepository, applicationScope, premiumTimeReference);
    }

    @Override
    public final StateFlow<Boolean> isPremium() {
        return this.isPremium;
    }

    private static /* synthetic */ void isPremium$annotations() {
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final boolean hasValidEntitlement() {
        void var1_1;
        void var3_2;
        Long l = this.time.nowEpochSeconds();
        if (l == null) {
            return false;
        }
        long now = l;
        VerifiedLicense verifiedLicense = (VerifiedLicense)this.verifiedLicense.getValue();
        if (verifiedLicense == null) {
            return false;
        }
        VerifiedLicense license = verifiedLicense;
        if (!this.authRepository.isCurrentPremiumLicense(license.getToken(), license.getLicense())) {
            return false;
        }
        PremiumEntitlementClaims claims = license.getClaims();
        return claims.getExp() > now && claims.getIat() <= now + 120L && var3_2.getNbf() <= var1_1 + 120L;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016H\u00d6\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0018"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementManager$VerifiedLicense;", "", "token", "", "license", "claims", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims;)V", "getToken", "()Ljava/lang/String;", "getLicense", "getClaims", "()Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final class VerifiedLicense {
        private final String token;
        private final String license;
        private final PremiumEntitlementClaims claims;

        /*
         * WARNING - void declaration
         */
        public VerifiedLicense(String token, String license, PremiumEntitlementClaims claims) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)token, (String)"token");
            Intrinsics.checkNotNullParameter((Object)license, (String)"license");
            Intrinsics.checkNotNullParameter((Object)claims, (String)"claims");
            this.token = var1_1;
            this.license = var2_2;
            this.claims = var3_3;
        }

        public final String getToken() {
            return this.token;
        }

        public final String getLicense() {
            return this.license;
        }

        public final PremiumEntitlementClaims getClaims() {
            return this.claims;
        }

        private String component1() {
            return this.token;
        }

        private String component2() {
            return this.license;
        }

        private PremiumEntitlementClaims component3() {
            return this.claims;
        }

        /*
         * WARNING - void declaration
         */
        private static VerifiedLicense copy(String token, String license, PremiumEntitlementClaims claims) {
            void var2_2;
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)token, (String)"token");
            Intrinsics.checkNotNullParameter((Object)license, (String)"license");
            Intrinsics.checkNotNullParameter((Object)claims, (String)"claims");
            return new VerifiedLicense(string2, (String)var1_1, (PremiumEntitlementClaims)var2_2);
        }

        private static /* synthetic */ VerifiedLicense copy$default$596d5d51(VerifiedLicense object, String string2, String object2, PremiumEntitlementClaims premiumEntitlementClaims, int n) {
            if ((n & 1) != 0) {
                string2 = ((VerifiedLicense)object).token;
            }
            if ((n & 2) != 0) {
                object2 = ((VerifiedLicense)object).license;
            }
            if ((n & 4) != 0) {
                premiumEntitlementClaims = ((VerifiedLicense)object).claims;
            }
            String string3 = string2;
            String string4 = object2;
            object2 = premiumEntitlementClaims;
            string2 = string4;
            object = string3;
            Intrinsics.checkNotNullParameter((Object)string3, (String)"token");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"license");
            Intrinsics.checkNotNullParameter((Object)object2, (String)"claims");
            return new VerifiedLicense((String)object, string2, (PremiumEntitlementClaims)object2);
        }

        public final String toString() {
            return "VerifiedLicense(token=" + this.token + ", license=" + this.license + ", claims=" + this.claims + ")";
        }

        public final int hashCode() {
            int n = this.token.hashCode();
            n = n * 31 + this.license.hashCode();
            n = n * 31 + this.claims.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            VerifiedLicense verifiedLicense;
            if (this == other) {
                return true;
            }
            if (!(other instanceof VerifiedLicense)) {
                return false;
            }
            verifiedLicense = verifiedLicense;
            if (!Intrinsics.areEqual((Object)this.token, (Object)verifiedLicense.token)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.license, (Object)verifiedLicense.license)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.claims, (Object)verifiedLicense.claims);
        }
    }
}

