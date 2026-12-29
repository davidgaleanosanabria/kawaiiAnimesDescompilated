/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 */
package com.darkdeveloper.kawaiianimes.data.security;

import com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity;
import com.darkdeveloper.kawaiianimes.data.security.CatalogStartupDecision;
import com.darkdeveloper.kawaiianimes.data.security.ClientDeviceIdentity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0096@\u00a2\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\u0007H\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016J\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\u0003H\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u0003H\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u000bJB\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00142\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0019J$\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u001d\u001a\u00020\u0007H\u0016J\b\u0010\u001e\u001a\u00020\u0007H\u0016J\b\u0010\u001f\u001a\u00020\tH\u0016\u00a8\u0006 \u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/CatalogRequestSecurity;", "", "catalogBaseUrl", "", "protectedBaseUrl", "legacyBaseUrl", "requiresResponseVerification", "", "prepareCatalog", "", "baseUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requiresStartupPreparation", "startupDiagnosticCode", "restoreStartup", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupDecision;", "prepareStartup", "clientDevice", "Lcom/darkdeveloper/kawaiianimes/data/security/ClientDeviceIdentity;", "headers", "", "method", "path", "query", "body", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyResponse", "keyId", "mac", "acceptsUnverifiedCatalog", "playbackIsVerified", "invalidateEnrollment", "KawaiiAnimesKMP:composeApp"})
public interface CatalogRequestSecurity {
    public String catalogBaseUrl(String var1, String var2);

    public boolean requiresResponseVerification();

    default public Object prepareCatalog(String baseUrl, Continuation<? super Unit> $completion) {
        return CatalogRequestSecurity.prepareCatalog$suspendImpl$4b01aa0f$675dc560();
    }

    public static /* synthetic */ Object prepareCatalog$suspendImpl$4b01aa0f$675dc560() {
        return Unit.INSTANCE;
    }

    default public boolean requiresStartupPreparation() {
        return false;
    }

    default public String startupDiagnosticCode() {
        return null;
    }

    default public Object restoreStartup(String baseUrl, Continuation<? super CatalogStartupDecision> $completion) {
        return null;
    }

    public static /* synthetic */ Object restoreStartup$suspendImpl$4b01aa0f() {
        return null;
    }

    /*
     * WARNING - void declaration
     */
    default public Object prepareStartup(String baseUrl, Continuation<? super CatalogStartupDecision> $completion) {
        void var2_2;
        void var1_1;
        return CatalogRequestSecurity.prepareStartup$suspendImpl(this, (String)var1_1, (Continuation<? super CatalogStartupDecision>)var2_2);
    }

    /*
     * Unable to fully structure code
     */
    public static /* synthetic */ Object prepareStartup$suspendImpl(CatalogRequestSecurity $this, String baseUrl, Continuation<? super CatalogStartupDecision> $completion) {
        if (!($completion instanceof prepareStartup.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl($this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                private /* synthetic */ CatalogRequestSecurity this$0;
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
                    return CatalogRequestSecurity.prepareStartup$suspendImpl(this.this$0, null, (Continuation<? super CatalogStartupDecision>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var0);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 1;
                if ($this.prepareCatalog(baseUrl, (Continuation<? super Unit>)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl24
            }
            case 1: {
                (String)$continuation.L$1;
                (CatalogRequestSecurity)var3_3.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl24:
                // 2 sources

                return CatalogStartupDecision.Verified;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public Object clientDevice(String var1, Continuation<? super ClientDeviceIdentity> var2);

    public Object headers$9006bd9();

    public boolean verifyResponse$14e1ec69(String var1);

    default public boolean acceptsUnverifiedCatalog() {
        return false;
    }

    default public boolean playbackIsVerified() {
        return true;
    }

    default public void invalidateEnrollment() {
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object access$prepareCatalog$jd(CatalogRequestSecurity $this, String baseUrl, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.prepareCatalog((String)var1_1, (Continuation<? super Unit>)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object access$restoreStartup$jd(CatalogRequestSecurity $this, String baseUrl, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.restoreStartup((String)var1_1, (Continuation<? super CatalogStartupDecision>)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object access$prepareStartup$jd(CatalogRequestSecurity $this, String baseUrl, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.prepareStartup((String)var1_1, (Continuation<? super CatalogStartupDecision>)var2_2);
    }

    public static /* synthetic */ void access$invalidateEnrollment$jd(CatalogRequestSecurity $this) {
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=816)
    public static final class DefaultImpls {
        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Object prepareCatalog(CatalogRequestSecurity $this, String baseUrl, Continuation<? super Unit> $completion) {
            void var2_2;
            void var1_1;
            return CatalogRequestSecurity.access$prepareCatalog$jd($this, (String)var1_1, (Continuation)var2_2);
        }

        @Deprecated
        private static boolean requiresStartupPreparation(CatalogRequestSecurity $this) {
            return $this.requiresStartupPreparation();
        }

        @Deprecated
        private static String startupDiagnosticCode(CatalogRequestSecurity $this) {
            return $this.startupDiagnosticCode();
        }

        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Object restoreStartup(CatalogRequestSecurity $this, String baseUrl, Continuation<? super CatalogStartupDecision> $completion) {
            void var2_2;
            void var1_1;
            return CatalogRequestSecurity.access$restoreStartup$jd($this, (String)var1_1, (Continuation)var2_2);
        }

        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Object prepareStartup(CatalogRequestSecurity $this, String baseUrl, Continuation<? super CatalogStartupDecision> $completion) {
            void var2_2;
            void var1_1;
            return CatalogRequestSecurity.access$prepareStartup$jd($this, (String)var1_1, (Continuation)var2_2);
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
}

