package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.di.ApplicationScope;
import com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PremiumEntitlementManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementManager.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0013\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0096\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\r\u0010\u0012Ê\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementManager;", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "authRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "applicationScope", "Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;", "time", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference;)V", "verifiedLicense", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementManager$VerifiedLicense;", "isPremium", "Lkotlinx/coroutines/flow/StateFlow;", "", "isPremium$annotations", "()V", "()Lkotlinx/coroutines/flow/StateFlow;", "hasValidEntitlement", "VerifiedLicense", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class PremiumEntitlementManager implements PremiumEntitlementAuthorizer {
    private final AuthRepository authRepository;
    private final ApplicationScope applicationScope;
    private final PremiumTimeReference time;
    private final MutableStateFlow<VerifiedLicense> verifiedLicense;
    private final StateFlow<Boolean> isPremium;

    @JvmField
    private static int $stable;

    private static /* synthetic */ void isPremium$annotations() {
    }

    static {
        int i = PremiumTimeReference.$stable;
        int i2 = ApplicationScope.$stable;
    }

    private PremiumEntitlementManager(AuthRepository authRepository, ApplicationScope applicationScope, PremiumTimeReference time) {
        Intrinsics.checkNotNullParameter(authRepository, "authRepository");
        Intrinsics.checkNotNullParameter(applicationScope, "applicationScope");
        Intrinsics.checkNotNullParameter(time, "time");
        this.authRepository = authRepository;
        this.applicationScope = applicationScope;
        this.time = time;
        this.verifiedLicense = StateFlowKt.MutableStateFlow((Object) null);
        this.isPremium = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.transformLatest(this.verifiedLicense, new C02781(null))), this.applicationScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
        BuildersKt.launch$default(this.applicationScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public /* synthetic */ PremiumEntitlementManager(AuthRepository authRepository, ApplicationScope applicationScope, PremiumTimeReference premiumTimeReference, int i) {
        this(authRepository, applicationScope, PremiumTimeReferenceKt.getAppPremiumTime());
    }

    /* JADX INFO: compiled from: PremiumEntitlementManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementManager$VerifiedLicense.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementManager$VerifiedLicense;", "", "token", "", "license", "claims", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims;)V", "getToken", "()Ljava/lang/String;", "getLicense", "getClaims", "()Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final /* data */ class VerifiedLicense {
        private final String token;
        private final String license;
        private final PremiumEntitlementClaims claims;

        private String component1() {
            return this.token;
        }

        private String component2() {
            return this.license;
        }

        private PremiumEntitlementClaims component3() {
            return this.claims;
        }

        private static VerifiedLicense copy(String token, String license, PremiumEntitlementClaims claims) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(license, "license");
            Intrinsics.checkNotNullParameter(claims, "claims");
            return new VerifiedLicense(token, license, claims);
        }

        public final String toString() {
            return "VerifiedLicense(token=" + this.token + ", license=" + this.license + ", claims=" + this.claims + ")";
        }

        public final int hashCode() {
            return (((this.token.hashCode() * 31) + this.license.hashCode()) * 31) + this.claims.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VerifiedLicense)) {
                return false;
            }
            VerifiedLicense verifiedLicense = (VerifiedLicense) other;
            return Intrinsics.areEqual(this.token, verifiedLicense.token) && Intrinsics.areEqual(this.license, verifiedLicense.license) && Intrinsics.areEqual(this.claims, verifiedLicense.claims);
        }

        public VerifiedLicense(String token, String license, PremiumEntitlementClaims claims) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(license, "license");
            Intrinsics.checkNotNullParameter(claims, "claims");
            this.token = token;
            this.license = license;
            this.claims = claims;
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

        private static /* synthetic */ VerifiedLicense copy$default$596d5d51(VerifiedLicense verifiedLicense, String str, String str2, PremiumEntitlementClaims premiumEntitlementClaims, int i) {
            if ((i & 1) != 0) {
                str = verifiedLicense.token;
            }
            if ((i & 2) != 0) {
                str2 = verifiedLicense.license;
            }
            if ((i & 4) != 0) {
                premiumEntitlementClaims = verifiedLicense.claims;
            }
            String str3 = str;
            String str4 = str2;
            PremiumEntitlementClaims premiumEntitlementClaims2 = premiumEntitlementClaims;
            Intrinsics.checkNotNullParameter(str3, "token");
            Intrinsics.checkNotNullParameter(str4, "license");
            Intrinsics.checkNotNullParameter(premiumEntitlementClaims2, "claims");
            return new VerifiedLicense(str3, str4, premiumEntitlementClaims2);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementManager$isPremium$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PremiumEntitlementManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementManager$isPremium$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "license", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementManager$VerifiedLicense;"})
    @DebugMetadata(f = "PremiumEntitlementManager.kt", l = {40, 44}, nl = {41, 46}, i = {0, 0, 1, 1}, s = {"L$0", "L$1", "L$0", "L$1"}, n = {"$this$transformLatest", "license", "$this$transformLatest", "license"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementManager$isPremium$1", v = 2)
    static final class C02781 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, VerifiedLicense, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ FlowCollector L$0$5f790d9c;
        private /* synthetic */ VerifiedLicense L$1$5f790d9c;

        C02781(Continuation<? super C02781> continuation) {
            super(3, continuation);
        }

        private Object invoke(FlowCollector<? super Boolean> flowCollector, VerifiedLicense p2, Continuation<? super Unit> continuation) {
            C02781 c02781 = PremiumEntitlementManager.this.new C02781(continuation);
            c02781.L$0$5f790d9c = flowCollector;
            c02781.L$1$5f790d9c = p2;
            return c02781.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x006b  */
        /* JADX WARN: Code duplicated, block: B:14:0x0089  */
        /* JADX WARN: Code duplicated, block: B:7:0x0060  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0086 -> B:5:0x0038). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:12:0x006b
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                r0 = r6
                kotlinx.coroutines.flow.FlowCollector r0 = r0.L$0$5f790d9c
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                r8 = r0
                r0 = r6
                com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementManager$VerifiedLicense r0 = r0.L$1$5f790d9c
                com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementManager$VerifiedLicense r0 = (com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementManager.VerifiedLicense) r0
                r9 = r0
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                r10 = r0
                r0 = r6
                int r0 = r0.label
                switch(r0) {
                    case 0: goto L34;
                    case 1: goto L63;
                    case 2: goto L8c;
                    default: goto L97;
                }
            L34:
                r0 = r7
                kotlin.ResultKt.throwOnFailure(r0)
            L38:
                r0 = r8
                r1 = r6
                com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementManager r1 = com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementManager.this
                boolean r1 = r1.hasValidEntitlement()
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
                r2 = r6
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                r3 = r6
                r4 = r8
                r3.L$0$5f790d9c = r4
                r3 = r6
                r4 = r9
                r3.L$1$5f790d9c = r4
                r3 = r6
                r4 = 1
                r3.label = r4
                java.lang.Object r0 = r0.emit(r1, r2)
                r1 = r10
                if (r0 != r1) goto L67
                r0 = r10
                return r0
            L63:
                r0 = r7
                kotlin.ResultKt.throwOnFailure(r0)
            L67:
                r0 = r9
                if (r0 == 0) goto L93
                r0 = 1000(0x3e8, double:4.94E-321)
                r1 = r6
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r2 = r6
                r3 = r8
                r2.L$0$5f790d9c = r3
                r2 = r6
                r3 = r9
                r2.L$1$5f790d9c = r3
                r2 = r6
                r3 = 2
                r2.label = r3
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r1)
                r1 = r10
                if (r0 != r1) goto L90
                r0 = r10
                return r0
            L8c:
                r0 = r7
                kotlin.ResultKt.throwOnFailure(r0)
            L90:
                goto L38
            L93:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L97:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r1 = r0
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementManager.C02781.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            C02781 c02781 = PremiumEntitlementManager.this.new C02781((Continuation) p3);
            c02781.L$0$5f790d9c = (FlowCollector) p1;
            c02781.L$1$5f790d9c = (VerifiedLicense) p2;
            return c02781.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer
    public final StateFlow<Boolean> isPremium() {
        return this.isPremium;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: PremiumEntitlementManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementManager$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PremiumEntitlementManager.kt", l = {56}, nl = {62}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementManager$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PremiumEntitlementManager.this.new AnonymousClass1(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow flowCombine = FlowKt.combine(PremiumEntitlementManager.this.authRepository.observePremiumEntitlement(), PremiumEntitlementManager.this.authRepository.observeToken(), new C00141(null));
                    final PremiumEntitlementManager premiumEntitlementManager = PremiumEntitlementManager.this;
                    this.label = 1;
                    if (flowCombine.collect(new FlowCollector() { // from class: com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementManager.1.2
                        private Object emit$53fa0804$69b5c875(Pair<String, String> pair) {
                            VerifiedLicense verifiedLicense;
                            PremiumEntitlementClaims it;
                            String entitlement = (String) pair.component1();
                            String token = (String) pair.component2();
                            MutableStateFlow mutableStateFlow = premiumEntitlementManager.verifiedLicense;
                            if (entitlement == null || token == null || (it = PremiumEntitlementVerifier.INSTANCE.authenticate$KawaiiAnimesKMP_composeApp(entitlement, token)) == null) {
                                verifiedLicense = null;
                            } else {
                                VerifiedLicense verifiedLicense2 = new VerifiedLicense(token, entitlement, it);
                                mutableStateFlow = mutableStateFlow;
                                verifiedLicense = verifiedLicense2;
                            }
                            mutableStateFlow.setValue(verifiedLicense);
                            return Unit.INSTANCE;
                        }

                        public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            VerifiedLicense verifiedLicense;
                            PremiumEntitlementClaims premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp;
                            Pair pair = (Pair) value;
                            String str = (String) pair.component1();
                            String str2 = (String) pair.component2();
                            MutableStateFlow mutableStateFlow = premiumEntitlementManager.verifiedLicense;
                            if (str == null || str2 == null || (premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp = PremiumEntitlementVerifier.INSTANCE.authenticate$KawaiiAnimesKMP_composeApp(str, str2)) == null) {
                                verifiedLicense = null;
                            } else {
                                VerifiedLicense verifiedLicense2 = new VerifiedLicense(str2, str, premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp);
                                mutableStateFlow = mutableStateFlow;
                                verifiedLicense = verifiedLicense2;
                            }
                            mutableStateFlow.setValue(verifiedLicense);
                            return Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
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

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementManager$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PremiumEntitlementManager.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementManager$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "entitlement", "token"})
        @DebugMetadata(f = "PremiumEntitlementManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementManager$1$1", v = 2)
        static final class C00141 extends SuspendLambda implements Function3<String, String, Continuation<? super Pair<? extends String, ? extends String>>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;

            C00141(Continuation<? super C00141> continuation) {
                super(3, continuation);
            }

            private static Object invoke(String p1, String p2, Continuation<? super Pair<String, String>> continuation) {
                C00141 c00141 = new C00141(continuation);
                c00141.L$0 = p1;
                c00141.L$1 = p2;
                return c00141.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                String entitlement = (String) this.L$0;
                String token = (String) this.L$1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                return TuplesKt.to(entitlement, token);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                C00141 c00141 = new C00141((Continuation) p3);
                c00141.L$0 = (String) p1;
                c00141.L$1 = (String) p2;
                return c00141.invokeSuspend(Unit.INSTANCE);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer
    public final boolean hasValidEntitlement() {
        Long lNowEpochSeconds = this.time.nowEpochSeconds();
        if (lNowEpochSeconds == null) {
            return false;
        }
        long now = lNowEpochSeconds.longValue();
        VerifiedLicense license = (VerifiedLicense) this.verifiedLicense.getValue();
        if (license == null || !this.authRepository.isCurrentPremiumLicense(license.getToken(), license.getLicense())) {
            return false;
        }
        PremiumEntitlementClaims claims = license.getClaims();
        return claims.getExp() > now && claims.getIat() <= now + 120 && claims.getNbf() <= now + 120;
    }
}
