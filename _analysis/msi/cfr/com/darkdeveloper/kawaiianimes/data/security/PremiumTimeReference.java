/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementClaims;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementVerifier;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u0000\u00a2\u0006\u0002\b\rJ'\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0004H\u0000\u00a2\u0006\u0002\b\u0014J\r\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0002\u0010\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0018"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference;", "", "elapsed", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "anchor", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference$Anchor;", "acceptServerTime", "", "epochSeconds", "acceptServerTime$KawaiiAnimesKMP_composeApp", "acceptFreshResponse", "", "license", "", "sessionToken", "requestElapsedMillis", "acceptFreshResponse$KawaiiAnimesKMP_composeApp", "nowEpochSeconds", "()Ljava/lang/Long;", "Anchor", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nPremiumTimeReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PremiumTimeReference.kt\ncom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class PremiumTimeReference {
    private final Function0<Long> elapsed;
    private final MutableStateFlow<Anchor> anchor;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    private PremiumTimeReference(Function0<Long> elapsed) {
        void var1_1;
        Intrinsics.checkNotNullParameter(elapsed, (String)"elapsed");
        this.elapsed = var1_1;
        this.anchor = StateFlowKt.MutableStateFlow(null);
    }

    public /* synthetic */ PremiumTimeReference(Function0 function0, int n) {
        function0 = 1.INSTANCE;
        this((Function0<Long>)function0);
    }

    /*
     * WARNING - void declaration
     */
    public final void acceptServerTime$KawaiiAnimesKMP_composeApp(long epochSeconds) {
        void var3_2;
        void var1_1;
        if (epochSeconds <= 0L) {
            return;
        }
        long receipt = ((Number)this.elapsed.invoke()).longValue();
        Long l = this.nowEpochSeconds();
        long l2 = l != null ? l : epochSeconds;
        long server = Math.max((long)var1_1, l2);
        this.anchor.setValue((Object)new Anchor(server * 1000L, (long)var3_2));
    }

    /*
     * WARNING - void declaration
     */
    public final boolean acceptFreshResponse$KawaiiAnimesKMP_composeApp(String license, String sessionToken, long requestElapsedMillis) {
        void var1_1;
        void var2_2;
        void var3_3;
        Object object;
        Intrinsics.checkNotNullParameter((Object)license, (String)"license");
        Intrinsics.checkNotNullParameter((Object)sessionToken, (String)"sessionToken");
        PremiumEntitlementClaims premiumEntitlementClaims = PremiumEntitlementVerifier.INSTANCE.authenticate$KawaiiAnimesKMP_composeApp(license, sessionToken);
        if (premiumEntitlementClaims == null) {
            return false;
        }
        PremiumEntitlementClaims claims = premiumEntitlementClaims;
        Object object2 = this;
        try {
            object = object2;
            object = Result.constructor-impl((Object)((Number)((PremiumTimeReference)object).elapsed.invoke()).longValue());
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        object2 = object;
        Long l = (Long)(Result.isFailure-impl((Object)object2) ? null : object2);
        if (l == null) {
            return false;
        }
        long receipt = l;
        Long previous = this.nowEpochSeconds();
        long conservativeServerTime = claims.getIat() + (RangesKt.coerceAtLeast((long)var3_3, (long)0L) + 999L) / 1000L;
        void v2 = var2_2;
        long server = Math.max(conservativeServerTime, v2 != null ? v2.longValue() : conservativeServerTime);
        if (var1_1.getExp() <= server) {
            return false;
        }
        this.anchor.setValue((Object)new Anchor(server * 1000L, receipt));
        return true;
    }

    private static /* synthetic */ boolean acceptFreshResponse$KawaiiAnimesKMP_composeApp$default$7bb107b9(PremiumTimeReference premiumTimeReference, String string2, String string3, long l, int n) {
        if ((n & 4) != 0) {
            l = 0L;
        }
        return premiumTimeReference.acceptFreshResponse$KawaiiAnimesKMP_composeApp(string2, string3, l);
    }

    /*
     * WARNING - void declaration
     */
    public final Long nowEpochSeconds() {
        void var1_1;
        void var2_4;
        Anchor anchor = (Anchor)this.anchor.getValue();
        if (anchor == null) {
            return null;
        }
        Anchor saved = anchor;
        Object object = this;
        try {
            object = Result.constructor-impl((Object)((Number)((PremiumTimeReference)object).elapsed.invoke()).longValue());
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        Long l = (Long)(Result.isFailure-impl((Object)object) ? null : object);
        if (l == null) {
            return null;
        }
        long current = l;
        if (current < saved.getElapsedMillis()) {
            return null;
        }
        return (saved.getServerMillis() + var2_4 - var1_1.getElapsedMillis()) / 1000L;
    }

    public PremiumTimeReference() {
        this(null, 1);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference$Anchor;", "", "serverMillis", "", "elapsedMillis", "<init>", "(JJ)V", "getServerMillis", "()J", "getElapsedMillis", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private static final class Anchor {
        private final long serverMillis;
        private final long elapsedMillis;

        /*
         * WARNING - void declaration
         */
        public Anchor(long serverMillis, long elapsedMillis) {
            void var3_2;
            void var1_1;
            this.serverMillis = var1_1;
            this.elapsedMillis = var3_2;
        }

        public final long getServerMillis() {
            return this.serverMillis;
        }

        public final long getElapsedMillis() {
            return this.elapsedMillis;
        }

        private long component1() {
            return this.serverMillis;
        }

        private long component2() {
            return this.elapsedMillis;
        }

        /*
         * WARNING - void declaration
         */
        private static Anchor copy(long serverMillis, long elapsedMillis) {
            void var2_1;
            long l;
            return new Anchor(l, (long)var2_1);
        }

        private static /* synthetic */ Anchor copy$default$3a864418(Anchor anchor, long l, long l2, int n) {
            if ((n & 1) != 0) {
                l = anchor.serverMillis;
            }
            if ((n & 2) != 0) {
                l2 = anchor.elapsedMillis;
            }
            long l3 = l2;
            long l4 = l;
            return new Anchor(l4, l3);
        }

        public final String toString() {
            return "Anchor(serverMillis=" + this.serverMillis + ", elapsedMillis=" + this.elapsedMillis + ")";
        }

        public final int hashCode() {
            int n = Long.hashCode(this.serverMillis);
            n = n * 31 + Long.hashCode(this.elapsedMillis);
            return n;
        }

        public final boolean equals(Object other) {
            Anchor anchor;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Anchor)) {
                return false;
            }
            anchor = anchor;
            if (this.serverMillis != anchor.serverMillis) {
                return false;
            }
            return this.elapsedMillis == anchor.elapsedMillis;
        }
    }
}

