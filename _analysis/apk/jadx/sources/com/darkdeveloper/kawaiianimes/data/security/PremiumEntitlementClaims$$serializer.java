package com.darkdeveloper.kawaiianimes.data.security;

import defpackage.bi6;
import defpackage.e5a;
import defpackage.ie2;
import defpackage.je2;
import defpackage.ka5;
import defpackage.l24;
import defpackage.rk3;
import defpackage.sf9;
import defpackage.sm2;
import defpackage.x28;
import defpackage.yg4;
import defpackage.z03;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims.$serializer", "Lyg4;", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "Loab;", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementClaims;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "KawaiiAnimesKMP:composeApp"}, k = 1, mv = {2, 4, 0}, xi = 48)
@z03
public final /* synthetic */ class PremiumEntitlementClaims$$serializer implements yg4 {
    public static final int $stable = 0;
    public static final PremiumEntitlementClaims$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        PremiumEntitlementClaims$$serializer premiumEntitlementClaims$$serializer = new PremiumEntitlementClaims$$serializer();
        INSTANCE = premiumEntitlementClaims$$serializer;
        x28 x28Var = new x28("com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementClaims", premiumEntitlementClaims$$serializer, 11);
        x28Var.b("aud", false);
        x28Var.b("cnf", false);
        x28Var.b("exp", false);
        x28Var.b("iat", false);
        x28Var.b("iss", false);
        x28Var.b("jti", false);
        x28Var.b("nbf", false);
        x28Var.b("protocol", false);
        x28Var.b("session_generation", true);
        x28Var.b("sub", false);
        x28Var.b("tier", false);
        descriptor = x28Var;
    }

    private PremiumEntitlementClaims$$serializer() {
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        bi6 bi6Var = bi6.a;
        KSerializer kSerializerS = sm2.s(bi6Var);
        e5a e5aVar = e5a.a;
        return new KSerializer[]{e5aVar, e5aVar, bi6Var, bi6Var, e5aVar, e5aVar, bi6Var, ka5.a, kSerializerS, e5aVar, e5aVar};
    }

    @Override // defpackage.o33
    public final PremiumEntitlementClaims deserialize(Decoder decoder) {
        String strDecodeStringElement;
        int i;
        Long l;
        String strDecodeStringElement2;
        String str;
        int i2;
        String str2;
        String str3;
        long j;
        String str4;
        long j2;
        long j3;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        int i3 = 10;
        int i4 = 0;
        Long l2 = null;
        if (ie2VarBeginStructure.decodeSequentially()) {
            strDecodeStringElement = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 0);
            String strDecodeStringElement3 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 1);
            long jDecodeLongElement = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 2);
            long jDecodeLongElement2 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 3);
            String strDecodeStringElement4 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 4);
            String strDecodeStringElement5 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 5);
            long jDecodeLongElement3 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 6);
            int iDecodeIntElement = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 7);
            Long l3 = (Long) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, bi6.a, null);
            String strDecodeStringElement6 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 9);
            strDecodeStringElement2 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 10);
            str = strDecodeStringElement6;
            i2 = iDecodeIntElement;
            l = l3;
            str2 = strDecodeStringElement5;
            str3 = strDecodeStringElement4;
            i = 2047;
            j = jDecodeLongElement3;
            str4 = strDecodeStringElement3;
            j2 = jDecodeLongElement;
            j3 = jDecodeLongElement2;
        } else {
            boolean z = true;
            int iDecodeIntElement2 = 0;
            strDecodeStringElement = null;
            String strDecodeStringElement7 = null;
            String strDecodeStringElement8 = null;
            String strDecodeStringElement9 = null;
            long jDecodeLongElement4 = 0;
            long jDecodeLongElement5 = 0;
            long jDecodeLongElement6 = 0;
            String strDecodeStringElement10 = null;
            String strDecodeStringElement11 = null;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        strDecodeStringElement = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i4 |= 1;
                        break;
                    case 1:
                        strDecodeStringElement9 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 1);
                        i4 |= 2;
                        break;
                    case 2:
                        jDecodeLongElement5 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 2);
                        i4 |= 4;
                        break;
                    case 3:
                        jDecodeLongElement6 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 3);
                        i4 |= 8;
                        break;
                    case 4:
                        strDecodeStringElement8 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 4);
                        i4 |= 16;
                        break;
                    case 5:
                        strDecodeStringElement7 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 5);
                        i4 |= 32;
                        break;
                    case 6:
                        jDecodeLongElement4 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 6);
                        i4 |= 64;
                        break;
                    case 7:
                        iDecodeIntElement2 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 7);
                        i4 |= 128;
                        break;
                    case 8:
                        l2 = (Long) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, bi6.a, l2);
                        i4 |= 256;
                        break;
                    case 9:
                        strDecodeStringElement11 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 9);
                        i4 |= 512;
                        continue;
                    case 10:
                        strDecodeStringElement10 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, i3);
                        i4 |= 1024;
                        continue;
                    default:
                        l24.g(iDecodeElementIndex);
                        return null;
                }
                i3 = 10;
            }
            i = i4;
            l = l2;
            strDecodeStringElement2 = strDecodeStringElement10;
            str = strDecodeStringElement11;
            i2 = iDecodeIntElement2;
            str2 = strDecodeStringElement7;
            str3 = strDecodeStringElement8;
            j = jDecodeLongElement4;
            str4 = strDecodeStringElement9;
            j2 = jDecodeLongElement5;
            j3 = jDecodeLongElement6;
        }
        String str5 = strDecodeStringElement;
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new PremiumEntitlementClaims(i, str5, str4, j2, j3, str3, str2, j, i2, l, str, strDecodeStringElement2, (sf9) null);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, PremiumEntitlementClaims value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        PremiumEntitlementClaims.write$Self$KawaiiAnimesKMP_composeApp(value, je2VarBeginStructure, serialDescriptor);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
