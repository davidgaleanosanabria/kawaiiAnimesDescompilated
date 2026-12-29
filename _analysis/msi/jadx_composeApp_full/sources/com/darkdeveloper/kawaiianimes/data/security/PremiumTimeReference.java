package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.time.ElapsedTime_desktopKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PremiumTimeReference.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\rJ'\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0014J\r\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0018"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference;", "", "elapsed", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "anchor", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference$Anchor;", "acceptServerTime", "", "epochSeconds", "acceptServerTime$KawaiiAnimesKMP_composeApp", "acceptFreshResponse", "", "license", "", "sessionToken", "requestElapsedMillis", "acceptFreshResponse$KawaiiAnimesKMP_composeApp", "nowEpochSeconds", "()Ljava/lang/Long;", "Anchor", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nPremiumTimeReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PremiumTimeReference.kt\ncom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class PremiumTimeReference {
    private final Function0<Long> elapsed;
    private final MutableStateFlow<Anchor> anchor;

    @JvmField
    public static final int $stable = 8;

    public PremiumTimeReference() {
        this(null, 1);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.security.PremiumTimeReference$1, reason: invalid class name */
    /* JADX INFO: compiled from: PremiumTimeReference.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, ElapsedTime_desktopKt.class, "elapsedRealtimeMillis", "elapsedRealtimeMillis()J", 1);
        }

        private static Long invoke() {
            return Long.valueOf(ElapsedTime_desktopKt.elapsedRealtimeMillis());
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final /* bridge */ /* synthetic */ Object m341invoke() {
            return Long.valueOf(ElapsedTime_desktopKt.elapsedRealtimeMillis());
        }
    }

    /* JADX INFO: compiled from: PremiumTimeReference.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference$Anchor.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference$Anchor;", "", "serverMillis", "", "elapsedMillis", "<init>", "(JJ)V", "getServerMillis", "()J", "getElapsedMillis", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private static final /* data */ class Anchor {
        private final long serverMillis;
        private final long elapsedMillis;

        private long component1() {
            return this.serverMillis;
        }

        private long component2() {
            return this.elapsedMillis;
        }

        private static Anchor copy(long serverMillis, long elapsedMillis) {
            return new Anchor(serverMillis, elapsedMillis);
        }

        public final String toString() {
            long j = this.serverMillis;
            long j2 = this.elapsedMillis;
            return "Anchor(serverMillis=" + j + ", elapsedMillis=" + j + ")";
        }

        public final int hashCode() {
            return (Long.hashCode(this.serverMillis) * 31) + Long.hashCode(this.elapsedMillis);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Anchor)) {
                return false;
            }
            Anchor anchor = (Anchor) other;
            return this.serverMillis == anchor.serverMillis && this.elapsedMillis == anchor.elapsedMillis;
        }

        public Anchor(long serverMillis, long elapsedMillis) {
            this.serverMillis = serverMillis;
            this.elapsedMillis = elapsedMillis;
        }

        public final long getServerMillis() {
            return this.serverMillis;
        }

        public final long getElapsedMillis() {
            return this.elapsedMillis;
        }

        private static /* synthetic */ Anchor copy$default$3a864418(Anchor anchor, long j, long j2, int i) {
            if ((i & 1) != 0) {
                j = anchor.serverMillis;
            }
            if ((i & 2) != 0) {
                j2 = anchor.elapsedMillis;
            }
            return new Anchor(j, j2);
        }
    }

    private PremiumTimeReference(Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(function0, "elapsed");
        this.elapsed = function0;
        this.anchor = StateFlowKt.MutableStateFlow((Object) null);
    }

    public /* synthetic */ PremiumTimeReference(Function0 function0, int i) {
        this(AnonymousClass1.INSTANCE);
    }

    public final void acceptServerTime$KawaiiAnimesKMP_composeApp(long epochSeconds) {
        if (epochSeconds <= 0) {
            return;
        }
        long receipt = ((Number) this.elapsed.invoke()).longValue();
        Long lNowEpochSeconds = nowEpochSeconds();
        long server = Math.max(epochSeconds, lNowEpochSeconds != null ? lNowEpochSeconds.longValue() : epochSeconds);
        this.anchor.setValue(new Anchor(server * 1000, receipt));
    }

    private static /* synthetic */ boolean acceptFreshResponse$KawaiiAnimesKMP_composeApp$default$7bb107b9(PremiumTimeReference premiumTimeReference, String str, String str2, long j, int i) {
        if ((i & 4) != 0) {
            j = 0;
        }
        return premiumTimeReference.acceptFreshResponse$KawaiiAnimesKMP_composeApp(str, str2, j);
    }

    public final boolean acceptFreshResponse$KawaiiAnimesKMP_composeApp(String license, String sessionToken, long requestElapsedMillis) {
        Object obj;
        Intrinsics.checkNotNullParameter(license, "license");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        PremiumEntitlementClaims claims = PremiumEntitlementVerifier.INSTANCE.authenticate$KawaiiAnimesKMP_composeApp(license, sessionToken);
        if (claims == null) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(Long.valueOf(((Number) this.elapsed.invoke()).longValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = obj;
        Long l = (Long) (Result.isFailure-impl(obj2) ? null : obj2);
        if (l == null) {
            return false;
        }
        long receipt = l.longValue();
        Long previous = nowEpochSeconds();
        long conservativeServerTime = claims.getIat() + ((RangesKt.coerceAtLeast(requestElapsedMillis, 0L) + 999) / 1000);
        long server = Math.max(conservativeServerTime, previous != null ? previous.longValue() : conservativeServerTime);
        if (claims.getExp() <= server) {
            return false;
        }
        this.anchor.setValue(new Anchor(server * 1000, receipt));
        return true;
    }

    public final Long nowEpochSeconds() {
        Object obj;
        Anchor saved = (Anchor) this.anchor.getValue();
        if (saved == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(Long.valueOf(((Number) this.elapsed.invoke()).longValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = obj;
        Long l = (Long) (Result.isFailure-impl(obj2) ? null : obj2);
        if (l == null) {
            return null;
        }
        long current = l.longValue();
        if (current < saved.getElapsedMillis()) {
            return null;
        }
        return Long.valueOf(((saved.getServerMillis() + current) - saved.getElapsedMillis()) / 1000);
    }
}
