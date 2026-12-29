package com.darkdeveloper.kawaiianimes.data.security;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;

/* JADX INFO: compiled from: CatalogRequestSecurity.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/CatalogRequestSecurity.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\u0007H\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016J\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u000bJB\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00142\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0019J$\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u001d\u001a\u00020\u0007H\u0016J\b\u0010\u001e\u001a\u00020\u0007H\u0016J\b\u0010\u001f\u001a\u00020\tH\u0016¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/CatalogRequestSecurity;", "", "catalogBaseUrl", "", "protectedBaseUrl", "legacyBaseUrl", "requiresResponseVerification", "", "prepareCatalog", "", "baseUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requiresStartupPreparation", "startupDiagnosticCode", "restoreStartup", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupDecision;", "prepareStartup", "clientDevice", "Lcom/darkdeveloper/kawaiianimes/data/security/ClientDeviceIdentity;", "headers", "", "method", "path", "query", "body", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyResponse", "keyId", "mac", "acceptsUnverifiedCatalog", "playbackIsVerified", "invalidateEnrollment", "KawaiiAnimesKMP:composeApp"})
public interface CatalogRequestSecurity {

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity$prepareStartup$1, reason: invalid class name */
    /* JADX INFO: compiled from: CatalogRequestSecurity.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/CatalogRequestSecurity$prepareStartup$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "CatalogRequestSecurity.kt", l = {25}, nl = {26}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"$this", "baseUrl"}, m = "prepareStartup$suspendImpl", c = "com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return CatalogRequestSecurity.prepareStartup$suspendImpl(CatalogRequestSecurity.this, null, (Continuation) this);
        }
    }

    String catalogBaseUrl(String protectedBaseUrl, String legacyBaseUrl);

    boolean requiresResponseVerification();

    default Object prepareCatalog(String baseUrl, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    default Object restoreStartup(String baseUrl, Continuation<? super CatalogStartupDecision> continuation) {
        return null;
    }

    default Object prepareStartup(String baseUrl, Continuation<? super CatalogStartupDecision> continuation) {
        return prepareStartup$suspendImpl(this, baseUrl, continuation);
    }

    Object clientDevice(String str, Continuation<? super ClientDeviceIdentity> continuation);

    Object headers$9006bd9();

    boolean verifyResponse$14e1ec69(String str);

    static /* synthetic */ void access$invalidateEnrollment$jd(CatalogRequestSecurity $this) {
    }

    /* JADX INFO: compiled from: CatalogRequestSecurity.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/CatalogRequestSecurity$DefaultImpls.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
    public static final class DefaultImpls {
        @Deprecated
        private static Object prepareCatalog(CatalogRequestSecurity $this, String baseUrl, Continuation<? super Unit> continuation) {
            return $this.prepareCatalog(baseUrl, continuation);
        }

        @Deprecated
        private static boolean requiresStartupPreparation(CatalogRequestSecurity $this) {
            return $this.requiresStartupPreparation();
        }

        @Deprecated
        private static String startupDiagnosticCode(CatalogRequestSecurity $this) {
            return $this.startupDiagnosticCode();
        }

        @Deprecated
        private static Object restoreStartup(CatalogRequestSecurity $this, String baseUrl, Continuation<? super CatalogStartupDecision> continuation) {
            return $this.restoreStartup(baseUrl, continuation);
        }

        @Deprecated
        private static Object prepareStartup(CatalogRequestSecurity $this, String baseUrl, Continuation<? super CatalogStartupDecision> continuation) {
            return $this.prepareStartup(baseUrl, continuation);
        }

        @Deprecated
        private static boolean acceptsUnverifiedCatalog(CatalogRequestSecurity $this) {
            return $this.acceptsUnverifiedCatalog();
        }

        @Deprecated
        private static boolean playbackIsVerified(CatalogRequestSecurity $this) {
            return $this.playbackIsVerified();
        }

        @Deprecated
        private static void invalidateEnrollment(CatalogRequestSecurity $this) {
            CatalogRequestSecurity.access$invalidateEnrollment$jd($this);
        }
    }

    default boolean requiresStartupPreparation() {
        return false;
    }

    default String startupDiagnosticCode() {
        return null;
    }

    static /* synthetic */ Object restoreStartup$suspendImpl$4b01aa0f() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    static /* synthetic */ Object prepareStartup$suspendImpl(CatalogRequestSecurity $this, String baseUrl, Continuation<? super CatalogStartupDecision> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass2 = (AnonymousClass1) continuation;
            anonymousClass1 = anonymousClass2;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = $this.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = $this.new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AnonymousClass1 anonymousClass3 = anonymousClass1;
                anonymousClass3.L$0 = SpillingKt.nullOutSpilledVariable($this);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(baseUrl);
                anonymousClass1.label = 1;
                if ($this.prepareCatalog(baseUrl, anonymousClass3) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return CatalogStartupDecision.Verified;
    }

    default boolean acceptsUnverifiedCatalog() {
        return false;
    }

    default boolean playbackIsVerified() {
        return true;
    }

    default void invalidateEnrollment() {
    }
}
