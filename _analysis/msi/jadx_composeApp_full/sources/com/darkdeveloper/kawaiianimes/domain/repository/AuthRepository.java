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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: AuthRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/repository/AuthRepository.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\t\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u0016J\u0010\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003H\u0016J,\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH¦@¢\u0006\u0004\b\u0016\u0010\u0017J4\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0019H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u001f\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b \u0010!J.\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH¦@¢\u0006\u0004\b$\u0010%J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH¦@¢\u0006\u0004\b'\u0010(J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130\nH¦@¢\u0006\u0004\b*\u0010(JR\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u000fH¦@¢\u0006\u0004\b.\u0010/J\u0016\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u0013H¦@¢\u0006\u0002\u00102J\u001e\u00103\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u00104\u001a\u000205H\u0096@¢\u0006\u0004\b6\u00107J\u001e\u00108\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\u000fH¦@¢\u0006\u0004\b9\u0010!J.\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020\u000fH¦@¢\u0006\u0004\b=\u0010%J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\nH¦@¢\u0006\u0004\b@\u0010(J\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020?0\nH¦@¢\u0006\u0004\bB\u0010(J\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00130\nH¦@¢\u0006\u0004\bD\u0010(J\u0010\u0010E\u001a\u0004\u0018\u00010\u000fH¦@¢\u0006\u0002\u0010(J\u0010\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0003H&J\u0010\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0003H&J\u0018\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\nH¦@¢\u0006\u0004\bI\u0010(J\u0018\u0010J\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020\u000fH\u0016J\u0016\u0010M\u001a\b\u0012\u0004\u0012\u00020\b0\nH¦@¢\u0006\u0004\bN\u0010(J\u0016\u0010O\u001a\b\u0012\u0004\u0012\u00020\b0\nH¦@¢\u0006\u0004\bP\u0010(J\u000e\u0010Q\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010(J\u0014\u0010R\u001a\b\u0012\u0004\u0012\u00020S0\u0019H¦@¢\u0006\u0002\u0010(J\u001c\u0010T\u001a\u00020\u000b2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020S0\u0019H¦@¢\u0006\u0002\u0010VJ\u000e\u0010W\u001a\u00020SH¦@¢\u0006\u0002\u0010(J\u0016\u0010X\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020SH¦@¢\u0006\u0002\u0010Z¨\u0006[À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "", "observeAuthState", "Lkotlinx/coroutines/flow/Flow;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AuthState;", "observeSessionExpirations", "", "observePremiumDeviceConflict", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "resolvePremiumDeviceConflict", "Lkotlin/Result;", "", "conflict", "deviceIds", "", "", "resolvePremiumDeviceConflict-0E7RQCE", "(Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "login", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "email", "password", "login-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replacePremiumDevices", "", "replacePremiumDevices-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumeNetworkLoginNotice", "", "revokePremiumDevice", "deviceId", "revokePremiumDevice-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "register", "name", "register-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "logout-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserData", "getUserData-IoAF18A", "updateProfile", "currentPassword", "avatar", "updateProfile-hUnOzRk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateLocalUser", "user", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAppearance", "appearance", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "updateAppearance-gIAlu-s", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestPasswordCode", "requestPasswordCode-gIAlu-s", "restorePassword", "code", "newPassword", "restorePassword-BWLJW6A", "getPointsStatus", "Lcom/darkdeveloper/kawaiianimes/domain/model/PointsStatus;", "getPointsStatus-IoAF18A", "earnPoint", "earnPoint-IoAF18A", "spendPoint", "spendPoint-IoAF18A", "getToken", "observeToken", "observePremiumEntitlement", "renewPremiumEntitlement", "renewPremiumEntitlement-IoAF18A", "isCurrentPremiumLicense", "token", "license", "getPremiumSession", "getPremiumSession-IoAF18A", "activatePremiumSession", "activatePremiumSession-IoAF18A", "attemptLegacyMigration", "getAdTimestamps", "", "saveAdTimestamps", "timestamps", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getServerCooldownUntil", "saveServerCooldownUntil", "timestamp", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp"})
public interface AuthRepository {
    Flow<AuthState> observeAuthState();

    /* JADX INFO: renamed from: resolvePremiumDeviceConflict-0E7RQCE */
    default Object mo248resolvePremiumDeviceConflict0E7RQCE(PremiumSessionStatus conflict, Set<String> set, Continuation<? super Result<Unit>> continuation) {
        return m602resolvePremiumDeviceConflict0E7RQCE$suspendImpl$61906252();
    }

    /* JADX INFO: renamed from: login-0E7RQCE */
    Object mo231login0E7RQCE(String str, String str2, Continuation<? super Result<User>> continuation);

    /* JADX INFO: renamed from: replacePremiumDevices-BWLJW6A */
    default Object mo232replacePremiumDevicesBWLJW6A(String email, String password, List<String> list, Continuation<? super Result<User>> continuation) {
        return m603replacePremiumDevicesBWLJW6A$suspendImpl$52c9e5e2();
    }

    /* JADX INFO: renamed from: revokePremiumDevice-gIAlu-s */
    default Object mo249revokePremiumDevicegIAlus(String deviceId, Continuation<? super Result<PremiumSessionStatus>> continuation) {
        return m604revokePremiumDevicegIAlus$suspendImpl$11b9f983();
    }

    /* JADX INFO: renamed from: register-BWLJW6A */
    Object mo235registerBWLJW6A(String str, String str2, String str3, Continuation<? super Result<User>> continuation);

    /* JADX INFO: renamed from: logout-IoAF18A */
    Object mo236logoutIoAF18A(Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: getUserData-IoAF18A */
    Object mo237getUserDataIoAF18A(Continuation<? super Result<User>> continuation);

    /* JADX INFO: renamed from: updateProfile-hUnOzRk */
    Object mo239updateProfilehUnOzRk(String str, String str2, String str3, String str4, String str5, Continuation<? super Result<User>> continuation);

    Object updateLocalUser(User user, Continuation<? super Unit> continuation);

    /* JADX INFO: renamed from: updateAppearance-gIAlu-s */
    default Object mo238updateAppearancegIAlus(ProfileAppearance appearance, Continuation<? super Result<User>> continuation) {
        return m606updateAppearancegIAlus$suspendImpl$62da489b();
    }

    /* JADX INFO: renamed from: requestPasswordCode-gIAlu-s */
    Object mo240requestPasswordCodegIAlus(String str, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: restorePassword-BWLJW6A */
    Object mo241restorePasswordBWLJW6A(String str, String str2, String str3, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: getPointsStatus-IoAF18A */
    Object mo242getPointsStatusIoAF18A(Continuation<? super Result<PointsStatus>> continuation);

    /* JADX INFO: renamed from: earnPoint-IoAF18A */
    Object mo243earnPointIoAF18A(Continuation<? super Result<PointsStatus>> continuation);

    /* JADX INFO: renamed from: spendPoint-IoAF18A */
    Object mo244spendPointIoAF18A(Continuation<? super Result<User>> continuation);

    Object getToken$72b156b5(Continuation<? super String> continuation);

    Flow<String> observeToken();

    Flow<String> observePremiumEntitlement();

    /* JADX INFO: renamed from: renewPremiumEntitlement-IoAF18A */
    Object mo245renewPremiumEntitlementIoAF18A(Continuation<? super Result<String>> continuation);

    /* JADX INFO: renamed from: getPremiumSession-IoAF18A */
    Object mo250getPremiumSessionIoAF18A(Continuation<? super Result<PremiumSessionStatus>> continuation);

    /* JADX INFO: renamed from: activatePremiumSession-IoAF18A */
    Object mo251activatePremiumSessionIoAF18A(Continuation<? super Result<PremiumSessionStatus>> continuation);

    Object attemptLegacyMigration(Continuation<? super Unit> continuation);

    Object getAdTimestamps(Continuation<? super List<Long>> continuation);

    Object saveAdTimestamps(List<Long> list, Continuation<? super Unit> continuation);

    Object getServerCooldownUntil(Continuation<? super Long> continuation);

    Object saveServerCooldownUntil(long j, Continuation<? super Unit> continuation);

    /* JADX INFO: compiled from: AuthRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/repository/AuthRepository$DefaultImpls.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
    public static final class DefaultImpls {
        @Deprecated
        private static Flow<Throwable> observeSessionExpirations(AuthRepository $this) {
            return $this.observeSessionExpirations();
        }

        @Deprecated
        private static Flow<PremiumSessionStatus> observePremiumDeviceConflict(AuthRepository $this) {
            return $this.observePremiumDeviceConflict();
        }

        @Deprecated
        /* JADX INFO: renamed from: resolvePremiumDeviceConflict-0E7RQCE, reason: not valid java name */
        private static Object m611resolvePremiumDeviceConflict0E7RQCE(AuthRepository $this, PremiumSessionStatus conflict, Set<String> set, Continuation<? super Result<Unit>> continuation) {
            return $this.mo248resolvePremiumDeviceConflict0E7RQCE(conflict, set, continuation);
        }

        @Deprecated
        /* JADX INFO: renamed from: replacePremiumDevices-BWLJW6A, reason: not valid java name */
        private static Object m612replacePremiumDevicesBWLJW6A(AuthRepository $this, String email, String password, List<String> list, Continuation<? super Result<User>> continuation) {
            return $this.mo232replacePremiumDevicesBWLJW6A(email, password, list, continuation);
        }

        @Deprecated
        private static boolean consumeNetworkLoginNotice(AuthRepository $this) {
            return $this.consumeNetworkLoginNotice();
        }

        @Deprecated
        /* JADX INFO: renamed from: revokePremiumDevice-gIAlu-s, reason: not valid java name */
        private static Object m613revokePremiumDevicegIAlus(AuthRepository $this, String deviceId, Continuation<? super Result<PremiumSessionStatus>> continuation) {
            return $this.mo249revokePremiumDevicegIAlus(deviceId, continuation);
        }

        @Deprecated
        /* JADX INFO: renamed from: updateAppearance-gIAlu-s, reason: not valid java name */
        private static Object m615updateAppearancegIAlus(AuthRepository $this, ProfileAppearance appearance, Continuation<? super Result<User>> continuation) {
            return $this.mo238updateAppearancegIAlus(appearance, continuation);
        }

        @Deprecated
        private static boolean isCurrentPremiumLicense(AuthRepository $this, String token, String license) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(license, "license");
            return $this.isCurrentPremiumLicense(token, license);
        }
    }

    default Flow<Throwable> observeSessionExpirations() {
        return FlowKt.emptyFlow();
    }

    default Flow<PremiumSessionStatus> observePremiumDeviceConflict() {
        return FlowKt.emptyFlow();
    }

    /* JADX INFO: renamed from: resolvePremiumDeviceConflict-0E7RQCE$suspendImpl$61906252, reason: not valid java name */
    static /* synthetic */ Object m602resolvePremiumDeviceConflict0E7RQCE$suspendImpl$61906252() {
        Result.Companion companion = Result.Companion;
        return Result.constructor-impl(ResultKt.createFailure(new UnsupportedOperationException("No se pudieron cerrar las sesiones")));
    }

    /* JADX INFO: renamed from: replacePremiumDevices-BWLJW6A$suspendImpl$52c9e5e2, reason: not valid java name */
    static /* synthetic */ Object m603replacePremiumDevicesBWLJW6A$suspendImpl$52c9e5e2() {
        Result.Companion companion = Result.Companion;
        return Result.constructor-impl(ResultKt.createFailure(new UnsupportedOperationException("No se pudo sustituir el dispositivo")));
    }

    default boolean consumeNetworkLoginNotice() {
        return false;
    }

    /* JADX INFO: renamed from: revokePremiumDevice-gIAlu-s$suspendImpl$11b9f983, reason: not valid java name */
    static /* synthetic */ Object m604revokePremiumDevicegIAlus$suspendImpl$11b9f983() {
        Result.Companion companion = Result.Companion;
        return Result.constructor-impl(ResultKt.createFailure(new UnsupportedOperationException("No se pudo cerrar la sesión")));
    }

    /* JADX INFO: renamed from: updateProfile-hUnOzRk$default, reason: not valid java name */
    static /* synthetic */ Object m605updateProfilehUnOzRk$default(AuthRepository authRepository, String str, String str2, String str3, String str4, String str5, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateProfile-hUnOzRk");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        return authRepository.mo239updateProfilehUnOzRk(str, str2, str3, str4, str5, continuation);
    }

    /* JADX INFO: renamed from: updateAppearance-gIAlu-s$suspendImpl$62da489b, reason: not valid java name */
    static /* synthetic */ Object m606updateAppearancegIAlus$suspendImpl$62da489b() {
        Result.Companion companion = Result.Companion;
        return Result.constructor-impl(ResultKt.createFailure(new UnsupportedOperationException("Appearance is unavailable")));
    }

    default boolean isCurrentPremiumLicense(String token, String license) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(license, "license");
        return true;
    }
}
