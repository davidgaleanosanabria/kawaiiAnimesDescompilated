/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.LongSerializer
 *  kotlinx.serialization.internal.PluginExceptionsKt
 */
package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementClaims$;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 G2\u00020\u0001:\u0002FGBc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0010\u0010\u0011B\u0081\u0001\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u0010\u0010\u0015J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\t\u0010-\u001a\u00020\u0006H\u00c6\u0003J\t\u0010.\u001a\u00020\u0006H\u00c6\u0003J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\t\u00100\u001a\u00020\u0003H\u00c6\u0003J\t\u00101\u001a\u00020\u0006H\u00c6\u0003J\t\u00102\u001a\u00020\fH\u00c6\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010$J\t\u00104\u001a\u00020\u0003H\u00c6\u0003J\t\u00105\u001a\u00020\u0003H\u00c6\u0003J~\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0002\u00107J\u0014\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010;\u001a\u00020\fH\u00d6\u0081\u0004J\n\u0010<\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u00002\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0001b\u0002\bE\u00a2\u0006\u0002\bDR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R.\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004r\f\b&\u0012\b\b'\u0012\u0004\b\b((\u00a2\u0006\u0010\n\u0002\u0010%\u0012\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0017\u00ca\u0001\u0002\bI\u00ca\u0001\f\bJ\u0012\b\bK\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006H"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims;", "", "aud", "", "cnf", "exp", "", "iat", "iss", "jti", "nbf", "protocol", "", "sessionGeneration", "sub", "tier", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;JILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;JILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAud", "()Ljava/lang/String;", "getCnf", "getExp", "()J", "getIat", "getIss", "getJti", "getNbf", "getProtocol", "()I", "getSessionGeneration$annotations", "()V", "getSessionGeneration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "Lkotlinx/serialization/SerialName;", "value", "session_generation", "getSub", "getTier", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;JILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class PremiumEntitlementClaims {
    public static final Companion Companion = new Companion(0);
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

    /*
     * WARNING - void declaration
     */
    private PremiumEntitlementClaims(String aud, String cnf, long exp, long iat, String iss, String jti, long nbf, int protocol, Long sessionGeneration, String sub, String tier) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)aud, (String)"aud");
        Intrinsics.checkNotNullParameter((Object)cnf, (String)"cnf");
        Intrinsics.checkNotNullParameter((Object)iss, (String)"iss");
        Intrinsics.checkNotNullParameter((Object)jti, (String)"jti");
        Intrinsics.checkNotNullParameter((Object)sub, (String)"sub");
        Intrinsics.checkNotNullParameter((Object)tier, (String)"tier");
        this.aud = var1_1;
        this.cnf = var2_2;
        this.exp = var3_3;
        this.iat = iat;
        this.iss = iss;
        this.jti = jti;
        this.nbf = nbf;
        this.protocol = protocol;
        this.sessionGeneration = sessionGeneration;
        this.sub = sub;
        this.tier = tier;
    }

    private /* synthetic */ PremiumEntitlementClaims(String string2, String string3, long l, long l2, String string4, String string5, long l3, int n, Long l4, String string6, String string7, int n2) {
        if ((n2 & 0x100) != 0) {
            l4 = null;
        }
        this(string2, string3, l, l2, string4, string5, l3, n, l4, string6, string7);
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

    private static /* synthetic */ void getSessionGeneration$annotations() {
    }

    public final String getSub() {
        return this.sub;
    }

    public final String getTier() {
        return this.tier;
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

    /*
     * WARNING - void declaration
     */
    private static PremiumEntitlementClaims copy(String aud, String cnf, long exp, long iat, String iss, String jti, long nbf, int protocol, Long sessionGeneration, String sub, String tier) {
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)aud, (String)"aud");
        Intrinsics.checkNotNullParameter((Object)cnf, (String)"cnf");
        Intrinsics.checkNotNullParameter((Object)iss, (String)"iss");
        Intrinsics.checkNotNullParameter((Object)jti, (String)"jti");
        Intrinsics.checkNotNullParameter((Object)sub, (String)"sub");
        Intrinsics.checkNotNullParameter((Object)tier, (String)"tier");
        return new PremiumEntitlementClaims(string2, (String)var1_1, (long)var2_2, iat, iss, jti, nbf, protocol, sessionGeneration, sub, tier);
    }

    private static /* synthetic */ PremiumEntitlementClaims copy$default$14e20096(PremiumEntitlementClaims object, String string2, String string3, long l, long l2, String string4, String string5, long l3, int n, Long l4, String string6, String string7, int n2) {
        if ((n2 & 1) != 0) {
            string2 = ((PremiumEntitlementClaims)object).aud;
        }
        if ((n2 & 2) != 0) {
            string3 = ((PremiumEntitlementClaims)object).cnf;
        }
        if ((n2 & 4) != 0) {
            l = ((PremiumEntitlementClaims)object).exp;
        }
        if ((n2 & 8) != 0) {
            l2 = ((PremiumEntitlementClaims)object).iat;
        }
        if ((n2 & 0x10) != 0) {
            string4 = ((PremiumEntitlementClaims)object).iss;
        }
        if ((n2 & 0x20) != 0) {
            string5 = ((PremiumEntitlementClaims)object).jti;
        }
        if ((n2 & 0x40) != 0) {
            l3 = ((PremiumEntitlementClaims)object).nbf;
        }
        if ((n2 & 0x80) != 0) {
            n = ((PremiumEntitlementClaims)object).protocol;
        }
        if ((n2 & 0x100) != 0) {
            l4 = ((PremiumEntitlementClaims)object).sessionGeneration;
        }
        if ((n2 & 0x200) != 0) {
            string6 = ((PremiumEntitlementClaims)object).sub;
        }
        if ((n2 & 0x400) != 0) {
            string7 = ((PremiumEntitlementClaims)object).tier;
        }
        String string8 = string2;
        String string9 = string3;
        String string10 = string4;
        string4 = string7;
        String string11 = string6;
        Long l5 = l4;
        int n3 = n;
        long l6 = l3;
        String string12 = string5;
        string3 = string10;
        long l7 = l2;
        long l8 = l;
        string2 = string9;
        object = string8;
        Intrinsics.checkNotNullParameter((Object)string8, (String)"aud");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"cnf");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"iss");
        Intrinsics.checkNotNullParameter((Object)string12, (String)"jti");
        Intrinsics.checkNotNullParameter((Object)string11, (String)"sub");
        Intrinsics.checkNotNullParameter((Object)string4, (String)"tier");
        return new PremiumEntitlementClaims((String)object, string2, l8, l7, string3, string12, l6, n3, l5, string11, string4);
    }

    public final String toString() {
        return "PremiumEntitlementClaims(aud=" + this.aud + ", cnf=" + this.cnf + ", exp=" + this.exp + ", iat=" + this.iat + ", iss=" + this.iss + ", jti=" + this.jti + ", nbf=" + this.nbf + ", protocol=" + this.protocol + ", sessionGeneration=" + this.sessionGeneration + ", sub=" + this.sub + ", tier=" + this.tier + ")";
    }

    public final int hashCode() {
        int n = this.aud.hashCode();
        n = n * 31 + this.cnf.hashCode();
        n = n * 31 + Long.hashCode(this.exp);
        n = n * 31 + Long.hashCode(this.iat);
        n = n * 31 + this.iss.hashCode();
        n = n * 31 + this.jti.hashCode();
        n = n * 31 + Long.hashCode(this.nbf);
        n = n * 31 + Integer.hashCode(this.protocol);
        n = n * 31 + (this.sessionGeneration == null ? 0 : ((Object)this.sessionGeneration).hashCode());
        n = n * 31 + this.sub.hashCode();
        n = n * 31 + this.tier.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        PremiumEntitlementClaims premiumEntitlementClaims;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremiumEntitlementClaims)) {
            return false;
        }
        premiumEntitlementClaims = premiumEntitlementClaims;
        if (!Intrinsics.areEqual((Object)this.aud, (Object)premiumEntitlementClaims.aud)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cnf, (Object)premiumEntitlementClaims.cnf)) {
            return false;
        }
        if (this.exp != premiumEntitlementClaims.exp) {
            return false;
        }
        if (this.iat != premiumEntitlementClaims.iat) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.iss, (Object)premiumEntitlementClaims.iss)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.jti, (Object)premiumEntitlementClaims.jti)) {
            return false;
        }
        if (this.nbf != premiumEntitlementClaims.nbf) {
            return false;
        }
        if (this.protocol != premiumEntitlementClaims.protocol) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sessionGeneration, (Object)premiumEntitlementClaims.sessionGeneration)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sub, (Object)premiumEntitlementClaims.sub)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.tier, (Object)premiumEntitlementClaims.tier);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(PremiumEntitlementClaims self, CompositeEncoder output, SerialDescriptor serialDesc) {
        PremiumEntitlementClaims premiumEntitlementClaims;
        void var2_2;
        void var1_1;
        output.encodeStringElement(serialDesc, 0, self.aud);
        output.encodeStringElement(serialDesc, 1, self.cnf);
        output.encodeLongElement(serialDesc, 2, self.exp);
        output.encodeLongElement(serialDesc, 3, self.iat);
        output.encodeStringElement(serialDesc, 4, self.iss);
        output.encodeStringElement(serialDesc, 5, self.jti);
        output.encodeLongElement(serialDesc, 6, self.nbf);
        output.encodeIntElement(serialDesc, 7, self.protocol);
        if (output.shouldEncodeElementDefault(serialDesc, 8) ? true : self.sessionGeneration != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, (SerializationStrategy)LongSerializer.INSTANCE, (Object)self.sessionGeneration);
        }
        output.encodeStringElement(serialDesc, 9, self.sub);
        var1_1.encodeStringElement((SerialDescriptor)var2_2, 10, premiumEntitlementClaims.tier);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ PremiumEntitlementClaims(int seen0, String aud, String cnf, long exp, long iat, String iss, String jti, long nbf, int protocol, Long sessionGeneration, String sub, String tier) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (1791 != (0x6FF & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)1791, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.aud = var2_2;
        this.cnf = var3_3;
        this.exp = exp;
        this.iat = iat;
        this.iss = iss;
        this.jti = jti;
        this.nbf = nbf;
        this.protocol = protocol;
        this.sessionGeneration = (var1_1 & 0x100) == 0 ? null : sessionGeneration;
        this.sub = sub;
        this.tier = tier;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<PremiumEntitlementClaims> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

