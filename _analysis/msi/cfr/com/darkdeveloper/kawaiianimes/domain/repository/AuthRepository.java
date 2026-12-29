/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 */
package com.darkdeveloper.kawaiianimes.domain.repository;

import com.darkdeveloper.kawaiianimes.domain.model.AuthState;
import com.darkdeveloper.kawaiianimes.domain.model.PointsStatus;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\t\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u0016J\u0010\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003H\u0016J,\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0096@\u00a2\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u00a6@\u00a2\u0006\u0004\b\u0016\u0010\u0017J4\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0019H\u0096@\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u001f\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0004\b \u0010!J.\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u00a6@\u00a2\u0006\u0004\b$\u0010%J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u00a6@\u00a2\u0006\u0004\b'\u0010(J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130\nH\u00a6@\u00a2\u0006\u0004\b*\u0010(JR\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u000fH\u00a6@\u00a2\u0006\u0004\b.\u0010/J\u0016\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u0013H\u00a6@\u00a2\u0006\u0002\u00102J\u001e\u00103\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u00104\u001a\u000205H\u0096@\u00a2\u0006\u0004\b6\u00107J\u001e\u00108\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\u000fH\u00a6@\u00a2\u0006\u0004\b9\u0010!J.\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020\u000fH\u00a6@\u00a2\u0006\u0004\b=\u0010%J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\nH\u00a6@\u00a2\u0006\u0004\b@\u0010(J\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020?0\nH\u00a6@\u00a2\u0006\u0004\bB\u0010(J\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00130\nH\u00a6@\u00a2\u0006\u0004\bD\u0010(J\u0010\u0010E\u001a\u0004\u0018\u00010\u000fH\u00a6@\u00a2\u0006\u0002\u0010(J\u0010\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0003H&J\u0010\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0003H&J\u0018\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\nH\u00a6@\u00a2\u0006\u0004\bI\u0010(J\u0018\u0010J\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020\u000fH\u0016J\u0016\u0010M\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u00a6@\u00a2\u0006\u0004\bN\u0010(J\u0016\u0010O\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u00a6@\u00a2\u0006\u0004\bP\u0010(J\u000e\u0010Q\u001a\u00020\u000bH\u00a6@\u00a2\u0006\u0002\u0010(J\u0014\u0010R\u001a\b\u0012\u0004\u0012\u00020S0\u0019H\u00a6@\u00a2\u0006\u0002\u0010(J\u001c\u0010T\u001a\u00020\u000b2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020S0\u0019H\u00a6@\u00a2\u0006\u0002\u0010VJ\u000e\u0010W\u001a\u00020SH\u00a6@\u00a2\u0006\u0002\u0010(J\u0016\u0010X\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020SH\u00a6@\u00a2\u0006\u0002\u0010Z\u00a8\u0006[\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "", "observeAuthState", "Lkotlinx/coroutines/flow/Flow;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AuthState;", "observeSessionExpirations", "", "observePremiumDeviceConflict", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "resolvePremiumDeviceConflict", "Lkotlin/Result;", "", "conflict", "deviceIds", "", "", "resolvePremiumDeviceConflict-0E7RQCE", "(Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "login", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "email", "password", "login-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replacePremiumDevices", "", "replacePremiumDevices-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumeNetworkLoginNotice", "", "revokePremiumDevice", "deviceId", "revokePremiumDevice-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "register", "name", "register-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "logout-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserData", "getUserData-IoAF18A", "updateProfile", "currentPassword", "avatar", "updateProfile-hUnOzRk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateLocalUser", "user", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAppearance", "appearance", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "updateAppearance-gIAlu-s", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestPasswordCode", "requestPasswordCode-gIAlu-s", "restorePassword", "code", "newPassword", "restorePassword-BWLJW6A", "getPointsStatus", "Lcom/darkdeveloper/kawaiianimes/domain/model/PointsStatus;", "getPointsStatus-IoAF18A", "earnPoint", "earnPoint-IoAF18A", "spendPoint", "spendPoint-IoAF18A", "getToken", "observeToken", "observePremiumEntitlement", "renewPremiumEntitlement", "renewPremiumEntitlement-IoAF18A", "isCurrentPremiumLicense", "token", "license", "getPremiumSession", "getPremiumSession-IoAF18A", "activatePremiumSession", "activatePremiumSession-IoAF18A", "attemptLegacyMigration", "getAdTimestamps", "", "saveAdTimestamps", "timestamps", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getServerCooldownUntil", "saveServerCooldownUntil", "timestamp", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp"})
public interface AuthRepository {
    public Flow<AuthState> observeAuthState();

    default public Flow<Throwable> observeSessionExpirations() {
        return FlowKt.emptyFlow();
    }

    default public Flow<PremiumSessionStatus> observePremiumDeviceConflict() {
        return FlowKt.emptyFlow();
    }

    default public Object resolvePremiumDeviceConflict-0E7RQCE(PremiumSessionStatus conflict, Set<String> deviceIds, Continuation<? super Result<Unit>> $completion) {
        return AuthRepository.resolvePremiumDeviceConflict-0E7RQCE$suspendImpl$61906252();
    }

    public static /* synthetic */ Object resolvePremiumDeviceConflict-0E7RQCE$suspendImpl$61906252() {
        return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new UnsupportedOperationException("No se pudieron cerrar las sesiones")));
    }

    public Object login-0E7RQCE(String var1, String var2, Continuation<? super Result<User>> var3);

    default public Object replacePremiumDevices-BWLJW6A(String email, String password, List<String> deviceIds, Continuation<? super Result<User>> $completion) {
        return AuthRepository.replacePremiumDevices-BWLJW6A$suspendImpl$52c9e5e2();
    }

    public static /* synthetic */ Object replacePremiumDevices-BWLJW6A$suspendImpl$52c9e5e2() {
        return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new UnsupportedOperationException("No se pudo sustituir el dispositivo")));
    }

    default public boolean consumeNetworkLoginNotice() {
        return false;
    }

    default public Object revokePremiumDevice-gIAlu-s(String deviceId, Continuation<? super Result<PremiumSessionStatus>> $completion) {
        return AuthRepository.revokePremiumDevice-gIAlu-s$suspendImpl$11b9f983();
    }

    public static /* synthetic */ Object revokePremiumDevice-gIAlu-s$suspendImpl$11b9f983() {
        return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new UnsupportedOperationException("No se pudo cerrar la sesi\u00f3n")));
    }

    public Object register-BWLJW6A(String var1, String var2, String var3, Continuation<? super Result<User>> var4);

    public Object logout-IoAF18A(Continuation<? super Result<Unit>> var1);

    public Object getUserData-IoAF18A(Continuation<? super Result<User>> var1);

    public Object updateProfile-hUnOzRk(String var1, String var2, String var3, String var4, String var5, Continuation<? super Result<User>> var6);

    public static /* synthetic */ Object updateProfile-hUnOzRk$default(AuthRepository authRepository, String string2, String string3, String string4, String string5, String string6, Continuation continuation, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateProfile-hUnOzRk");
        }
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
        return authRepository.updateProfile-hUnOzRk(string2, string3, string4, string5, string6, (Continuation<? super Result<User>>)continuation);
    }

    public Object updateLocalUser(User var1, Continuation<? super Unit> var2);

    default public Object updateAppearance-gIAlu-s(ProfileAppearance appearance, Continuation<? super Result<User>> $completion) {
        return AuthRepository.updateAppearance-gIAlu-s$suspendImpl$62da489b();
    }

    public static /* synthetic */ Object updateAppearance-gIAlu-s$suspendImpl$62da489b() {
        return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new UnsupportedOperationException("Appearance is unavailable")));
    }

    public Object requestPasswordCode-gIAlu-s(String var1, Continuation<? super Result<Unit>> var2);

    public Object restorePassword-BWLJW6A(String var1, String var2, String var3, Continuation<? super Result<Unit>> var4);

    public Object getPointsStatus-IoAF18A(Continuation<? super Result<PointsStatus>> var1);

    public Object earnPoint-IoAF18A(Continuation<? super Result<PointsStatus>> var1);

    public Object spendPoint-IoAF18A(Continuation<? super Result<User>> var1);

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public Object getToken$72b156b5(ContinuationImpl var1);

    public Flow<String> observeToken();

    public Flow<String> observePremiumEntitlement();

    public Object renewPremiumEntitlement-IoAF18A(Continuation<? super Result<String>> var1);

    /*
     * WARNING - void declaration
     */
    default public boolean isCurrentPremiumLicense(String token, String license) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)var2_2, (String)"license");
        return true;
    }

    public Object getPremiumSession-IoAF18A(Continuation<? super Result<PremiumSessionStatus>> var1);

    public Object activatePremiumSession-IoAF18A(Continuation<? super Result<PremiumSessionStatus>> var1);

    public Object attemptLegacyMigration(Continuation<? super Unit> var1);

    public Object getAdTimestamps(Continuation<? super List<Long>> var1);

    public Object saveAdTimestamps(List<Long> var1, Continuation<? super Unit> var2);

    public Object getServerCooldownUntil(Continuation<? super Long> var1);

    public Object saveServerCooldownUntil(long var1, Continuation<? super Unit> var3);

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object access$resolvePremiumDeviceConflict-0E7RQCE$jd(AuthRepository $this, PremiumSessionStatus conflict, Set deviceIds, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.resolvePremiumDeviceConflict-0E7RQCE((PremiumSessionStatus)var1_1, (Set<String>)var2_2, (Continuation<? super Result<Unit>>)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object access$replacePremiumDevices-BWLJW6A$jd(AuthRepository $this, String email, String password, List deviceIds, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.replacePremiumDevices-BWLJW6A((String)var1_1, (String)var2_2, (List<String>)var3_3, (Continuation<? super Result<User>>)$completion);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object access$revokePremiumDevice-gIAlu-s$jd(AuthRepository $this, String deviceId, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.revokePremiumDevice-gIAlu-s((String)var1_1, (Continuation<? super Result<PremiumSessionStatus>>)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object access$updateAppearance-gIAlu-s$jd(AuthRepository $this, ProfileAppearance appearance, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.updateAppearance-gIAlu-s((ProfileAppearance)var1_1, (Continuation<? super Result<User>>)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ boolean access$isCurrentPremiumLicense$jd(AuthRepository $this, String token, String license) {
        void var2_2;
        void var1_1;
        return $this.isCurrentPremiumLicense((String)var1_1, (String)var2_2);
    }

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    @Metadata(mv={2, 4, 0}, k=3, xi=816)
    public static final class DefaultImpls {
        @Deprecated
        private static Flow<Throwable> observeSessionExpirations(AuthRepository $this) {
            return $this.observeSessionExpirations();
        }

        @Deprecated
        private static Flow<PremiumSessionStatus> observePremiumDeviceConflict(AuthRepository $this) {
            return $this.observePremiumDeviceConflict();
        }

        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Object resolvePremiumDeviceConflict-0E7RQCE(AuthRepository $this, PremiumSessionStatus conflict, Set<String> deviceIds, Continuation<? super Result<Unit>> $completion) {
            void var3_3;
            void var2_2;
            void var1_1;
            return AuthRepository.access$resolvePremiumDeviceConflict-0E7RQCE$jd($this, (PremiumSessionStatus)var1_1, (Set)var2_2, (Continuation)var3_3);
        }

        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Object replacePremiumDevices-BWLJW6A(AuthRepository $this, String email, String password, List<String> deviceIds, Continuation<? super Result<User>> $completion) {
            void var3_3;
            void var2_2;
            void var1_1;
            return AuthRepository.access$replacePremiumDevices-BWLJW6A$jd($this, (String)var1_1, (String)var2_2, (List)var3_3, $completion);
        }

        @Deprecated
        private static boolean consumeNetworkLoginNotice(AuthRepository $this) {
            return $this.consumeNetworkLoginNotice();
        }

        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Object revokePremiumDevice-gIAlu-s(AuthRepository $this, String deviceId, Continuation<? super Result<PremiumSessionStatus>> $completion) {
            void var2_2;
            void var1_1;
            return AuthRepository.access$revokePremiumDevice-gIAlu-s$jd($this, (String)var1_1, (Continuation)var2_2);
        }

        private static /* synthetic */ Object updateProfile-hUnOzRk$default(AuthRepository authRepository, String string2, String string3, String string4, String string5, String string6, Continuation continuation, int n, Object object) {
            return AuthRepository.updateProfile-hUnOzRk$default(authRepository, string2, string3, string4, string5, string6, continuation, n, object);
        }

        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Object updateAppearance-gIAlu-s(AuthRepository $this, ProfileAppearance appearance, Continuation<? super Result<User>> $completion) {
            void var2_2;
            void var1_1;
            return AuthRepository.access$updateAppearance-gIAlu-s$jd($this, (ProfileAppearance)var1_1, (Continuation)var2_2);
        }

        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static boolean isCurrentPremiumLicense(AuthRepository $this, String token, String license) {
            void var2_2;
            void var1_1;
            AuthRepository authRepository;
            Intrinsics.checkNotNullParameter((Object)token, (String)"token");
            Intrinsics.checkNotNullParameter((Object)license, (String)"license");
            return AuthRepository.access$isCurrentPremiumLicense$jd(authRepository, (String)var1_1, (String)var2_2);
        }
    }
}

