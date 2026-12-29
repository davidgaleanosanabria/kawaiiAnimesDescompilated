package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: compiled from: PremiumEntitlementVerifier.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 G2\u00020\u0001:\u0002FGBc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011B\u0081\u0001\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0015J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\t\u00102\u001a\u00020\fHÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010$J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J~\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u00107J\u0014\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010;\u001a\u00020\fHÖ\u0081\u0004J\n\u0010<\u001a\u00020\u0003HÖ\u0081\u0004J)\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u00002\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0001b\u0002\bE¢\u0006\u0002\bDR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R.\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004r\f\b&\u0012\b\b'\u0012\u0004\b\b((¢\u0006\u0010\n\u0002\u0010%\u0012\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0017Ê\u0001\u0002\bIÊ\u0001\f\bJ\u0012\b\bK\u0012\u0004\b\u0003\u0010\u0002¨\u0006H"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims;", "", "aud", "", "cnf", "exp", "", "iat", "iss", "jti", "nbf", "protocol", "", "sessionGeneration", "sub", "tier", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;JILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;JILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAud", "()Ljava/lang/String;", "getCnf", "getExp", "()J", "getIat", "getIss", "getJti", "getNbf", "getProtocol", "()I", "getSessionGeneration$annotations", "()V", "getSessionGeneration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "Lkotlinx/serialization/SerialName;", "value", "session_generation", "getSub", "getTier", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;JILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class PremiumEntitlementClaims {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final String aud;
    private final String cnf;
    private final long exp;
    private final long iat;
    private final String iss;
    private final String jti;
    private final long nbf;
    private final int protocol;
    private final Long sessionGeneration;
    private final String sub;
    private final String tier;

    @JvmField
    private static int $stable;

    private static /* synthetic */ void getSessionGeneration$annotations() {
    }

    private String component1() {
        return this.aud;
    }

    private String component2() {
        return this.cnf;
    }

    private long component3() {
        return this.exp;
    }

    private long component4() {
        return this.iat;
    }

    private String component5() {
        return this.iss;
    }

    private String component6() {
        return this.jti;
    }

    private long component7() {
        return this.nbf;
    }

    private int component8() {
        return this.protocol;
    }

    private Long component9() {
        return this.sessionGeneration;
    }

    private String component10() {
        return this.sub;
    }

    private String component11() {
        return this.tier;
    }

    private static PremiumEntitlementClaims copy(String aud, String cnf, long exp, long iat, String iss, String jti, long nbf, int protocol, Long sessionGeneration, String sub, String tier) {
        Intrinsics.checkNotNullParameter(aud, "aud");
        Intrinsics.checkNotNullParameter(cnf, "cnf");
        Intrinsics.checkNotNullParameter(iss, "iss");
        Intrinsics.checkNotNullParameter(jti, "jti");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(tier, "tier");
        return new PremiumEntitlementClaims(aud, cnf, exp, iat, iss, jti, nbf, protocol, sessionGeneration, sub, tier);
    }

    public final String toString() {
        String str = this.aud;
        String str2 = this.cnf;
        long j = this.exp;
        long j2 = this.iat;
        String str3 = this.iss;
        String str4 = this.jti;
        long j3 = this.nbf;
        int i = this.protocol;
        Long l = this.sessionGeneration;
        String str5 = this.sub;
        String str6 = this.tier;
        return "PremiumEntitlementClaims(aud=" + str + ", cnf=" + str2 + ", exp=" + j + ", iat=" + str + ", iss=" + j2 + ", jti=" + str + ", nbf=" + str3 + ", protocol=" + str4 + ", sessionGeneration=" + j3 + ", sub=" + str + ", tier=" + i + ")";
    }

    public final int hashCode() {
        return (((((((((((((((((((this.aud.hashCode() * 31) + this.cnf.hashCode()) * 31) + Long.hashCode(this.exp)) * 31) + Long.hashCode(this.iat)) * 31) + this.iss.hashCode()) * 31) + this.jti.hashCode()) * 31) + Long.hashCode(this.nbf)) * 31) + Integer.hashCode(this.protocol)) * 31) + (this.sessionGeneration == null ? 0 : this.sessionGeneration.hashCode())) * 31) + this.sub.hashCode()) * 31) + this.tier.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremiumEntitlementClaims)) {
            return false;
        }
        PremiumEntitlementClaims premiumEntitlementClaims = (PremiumEntitlementClaims) other;
        return Intrinsics.areEqual(this.aud, premiumEntitlementClaims.aud) && Intrinsics.areEqual(this.cnf, premiumEntitlementClaims.cnf) && this.exp == premiumEntitlementClaims.exp && this.iat == premiumEntitlementClaims.iat && Intrinsics.areEqual(this.iss, premiumEntitlementClaims.iss) && Intrinsics.areEqual(this.jti, premiumEntitlementClaims.jti) && this.nbf == premiumEntitlementClaims.nbf && this.protocol == premiumEntitlementClaims.protocol && Intrinsics.areEqual(this.sessionGeneration, premiumEntitlementClaims.sessionGeneration) && Intrinsics.areEqual(this.sub, premiumEntitlementClaims.sub) && Intrinsics.areEqual(this.tier, premiumEntitlementClaims.tier);
    }

    /* JADX INFO: compiled from: PremiumEntitlementVerifier.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PremiumEntitlementClaims> serializer() {
            return PremiumEntitlementClaims$$serializer.INSTANCE;
        }
    }

    private PremiumEntitlementClaims(String aud, String cnf, long exp, long iat, String iss, String jti, long nbf, int protocol, Long sessionGeneration, String sub, String tier) {
        Intrinsics.checkNotNullParameter(aud, "aud");
        Intrinsics.checkNotNullParameter(cnf, "cnf");
        Intrinsics.checkNotNullParameter(iss, "iss");
        Intrinsics.checkNotNullParameter(jti, "jti");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(tier, "tier");
        this.aud = aud;
        this.cnf = cnf;
        this.exp = exp;
        this.iat = iat;
        this.iss = iss;
        this.jti = jti;
        this.nbf = nbf;
        this.protocol = protocol;
        this.sessionGeneration = sessionGeneration;
        this.sub = sub;
        this.tier = tier;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(PremiumEntitlementClaims self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.aud);
        output.encodeStringElement(serialDesc, 1, self.cnf);
        output.encodeLongElement(serialDesc, 2, self.exp);
        output.encodeLongElement(serialDesc, 3, self.iat);
        output.encodeStringElement(serialDesc, 4, self.iss);
        output.encodeStringElement(serialDesc, 5, self.jti);
        output.encodeLongElement(serialDesc, 6, self.nbf);
        output.encodeIntElement(serialDesc, 7, self.protocol);
        boolean z = output.shouldEncodeElementDefault(serialDesc, 8) || self.sessionGeneration != null;
        if (z) {
            output.encodeNullableSerializableElement(serialDesc, 8, LongSerializer.INSTANCE, self.sessionGeneration);
        }
        output.encodeStringElement(serialDesc, 9, self.sub);
        output.encodeStringElement(serialDesc, 10, self.tier);
    }

    public /* synthetic */ PremiumEntitlementClaims(int seen0, String aud, String cnf, long exp, long iat, String iss, String jti, long nbf, int protocol, Long sessionGeneration, String sub, String tier) {
        if (1791 != (1791 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 1791, PremiumEntitlementClaims$$serializer.INSTANCE.getDescriptor());
        }
        this.aud = aud;
        this.cnf = cnf;
        this.exp = exp;
        this.iat = iat;
        this.iss = iss;
        this.jti = jti;
        this.nbf = nbf;
        this.protocol = protocol;
        if ((seen0 & 256) == 0) {
            this.sessionGeneration = null;
        } else {
            this.sessionGeneration = sessionGeneration;
        }
        this.sub = sub;
        this.tier = tier;
    }

    private /* synthetic */ PremiumEntitlementClaims(String str, String str2, long j, long j2, String str3, String str4, long j3, int i, Long l, String str5, String str6, int i2) {
        this(str, str2, j, j2, str3, str4, j3, i, (i2 & 256) != 0 ? null : l, str5, str6);
    }

    public final String getAud() {
        return this.aud;
    }

    public final String getCnf() {
        return this.cnf;
    }

    public final long getExp() {
        return this.exp;
    }

    public final long getIat() {
        return this.iat;
    }

    public final String getIss() {
        return this.iss;
    }

    public final String getJti() {
        return this.jti;
    }

    public final long getNbf() {
        return this.nbf;
    }

    public final int getProtocol() {
        return this.protocol;
    }

    private Long getSessionGeneration() {
        return this.sessionGeneration;
    }

    public final String getSub() {
        return this.sub;
    }

    public final String getTier() {
        return this.tier;
    }

    private static /* synthetic */ PremiumEntitlementClaims copy$default$14e20096(PremiumEntitlementClaims premiumEntitlementClaims, String str, String str2, long j, long j2, String str3, String str4, long j3, int i, Long l, String str5, String str6, int i2) {
        if ((i2 & 1) != 0) {
            str = premiumEntitlementClaims.aud;
        }
        if ((i2 & 2) != 0) {
            str2 = premiumEntitlementClaims.cnf;
        }
        if ((i2 & 4) != 0) {
            j = premiumEntitlementClaims.exp;
        }
        if ((i2 & 8) != 0) {
            j2 = premiumEntitlementClaims.iat;
        }
        if ((i2 & 16) != 0) {
            str3 = premiumEntitlementClaims.iss;
        }
        if ((i2 & 32) != 0) {
            str4 = premiumEntitlementClaims.jti;
        }
        if ((i2 & 64) != 0) {
            j3 = premiumEntitlementClaims.nbf;
        }
        if ((i2 & 128) != 0) {
            i = premiumEntitlementClaims.protocol;
        }
        if ((i2 & 256) != 0) {
            l = premiumEntitlementClaims.sessionGeneration;
        }
        if ((i2 & 512) != 0) {
            str5 = premiumEntitlementClaims.sub;
        }
        if ((i2 & 1024) != 0) {
            str6 = premiumEntitlementClaims.tier;
        }
        String str7 = str;
        String str8 = str2;
        String str9 = str3;
        String str10 = str4;
        String str11 = str5;
        String str12 = str6;
        Intrinsics.checkNotNullParameter(str7, "aud");
        Intrinsics.checkNotNullParameter(str8, "cnf");
        Intrinsics.checkNotNullParameter(str9, "iss");
        Intrinsics.checkNotNullParameter(str10, "jti");
        Intrinsics.checkNotNullParameter(str11, "sub");
        Intrinsics.checkNotNullParameter(str12, "tier");
        return new PremiumEntitlementClaims(str7, str8, j, j2, str9, str10, j3, i, l, str11, str12);
    }
}
