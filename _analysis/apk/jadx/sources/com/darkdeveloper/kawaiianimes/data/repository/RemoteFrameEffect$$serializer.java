package com.darkdeveloper.kawaiianimes.data.repository;

import defpackage.bi6;
import defpackage.e5a;
import defpackage.ie2;
import defpackage.je2;
import defpackage.l24;
import defpackage.rk3;
import defpackage.v44;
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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/darkdeveloper/kawaiianimes/data/repository/RemoteFrameEffect.$serializer", "Lyg4;", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameEffect;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "Loab;", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameEffect;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameEffect;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "KawaiiAnimesKMP:composeApp"}, k = 1, mv = {2, 4, 0}, xi = 48)
@z03
public final /* synthetic */ class RemoteFrameEffect$$serializer implements yg4 {
    public static final int $stable = 0;
    public static final RemoteFrameEffect$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        RemoteFrameEffect$$serializer remoteFrameEffect$$serializer = new RemoteFrameEffect$$serializer();
        INSTANCE = remoteFrameEffect$$serializer;
        x28 x28Var = new x28("com.darkdeveloper.kawaiianimes.data.repository.RemoteFrameEffect", remoteFrameEffect$$serializer, 7);
        x28Var.b("kind", false);
        x28Var.b("x", false);
        x28Var.b("y", false);
        x28Var.b("argb", false);
        x28Var.b("radius", false);
        x28Var.b("angle", false);
        x28Var.b("phase", false);
        descriptor = x28Var;
    }

    private RemoteFrameEffect$$serializer() {
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        v44 v44Var = v44.a;
        return new KSerializer[]{e5a.a, v44Var, v44Var, bi6.a, v44Var, v44Var, v44Var};
    }

    @Override // defpackage.o33
    public final RemoteFrameEffect deserialize(Decoder decoder) {
        String str;
        float fDecodeFloatElement;
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        long j;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        if (ie2VarBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 0);
            float fDecodeFloatElement2 = ie2VarBeginStructure.decodeFloatElement(serialDescriptor, 1);
            float fDecodeFloatElement3 = ie2VarBeginStructure.decodeFloatElement(serialDescriptor, 2);
            long jDecodeLongElement = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 3);
            float fDecodeFloatElement4 = ie2VarBeginStructure.decodeFloatElement(serialDescriptor, 4);
            float fDecodeFloatElement5 = ie2VarBeginStructure.decodeFloatElement(serialDescriptor, 5);
            str = strDecodeStringElement;
            fDecodeFloatElement = ie2VarBeginStructure.decodeFloatElement(serialDescriptor, 6);
            f = fDecodeFloatElement5;
            f2 = fDecodeFloatElement4;
            i = 127;
            f3 = fDecodeFloatElement3;
            f4 = fDecodeFloatElement2;
            j = jDecodeLongElement;
        } else {
            boolean z = true;
            int i2 = 0;
            float fDecodeFloatElement6 = 0.0f;
            float fDecodeFloatElement7 = 0.0f;
            float fDecodeFloatElement8 = 0.0f;
            long jDecodeLongElement2 = 0;
            String strDecodeStringElement2 = null;
            float fDecodeFloatElement9 = 0.0f;
            float fDecodeFloatElement10 = 0.0f;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        strDecodeStringElement2 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i2 |= 1;
                        break;
                    case 1:
                        fDecodeFloatElement8 = ie2VarBeginStructure.decodeFloatElement(serialDescriptor, 1);
                        i2 |= 2;
                        break;
                    case 2:
                        fDecodeFloatElement7 = ie2VarBeginStructure.decodeFloatElement(serialDescriptor, 2);
                        i2 |= 4;
                        break;
                    case 3:
                        jDecodeLongElement2 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 3);
                        i2 |= 8;
                        break;
                    case 4:
                        fDecodeFloatElement6 = ie2VarBeginStructure.decodeFloatElement(serialDescriptor, 4);
                        i2 |= 16;
                        break;
                    case 5:
                        fDecodeFloatElement10 = ie2VarBeginStructure.decodeFloatElement(serialDescriptor, 5);
                        i2 |= 32;
                        break;
                    case 6:
                        fDecodeFloatElement9 = ie2VarBeginStructure.decodeFloatElement(serialDescriptor, 6);
                        i2 |= 64;
                        break;
                    default:
                        l24.g(iDecodeElementIndex);
                        return null;
                }
            }
            str = strDecodeStringElement2;
            fDecodeFloatElement = fDecodeFloatElement9;
            f = fDecodeFloatElement10;
            f2 = fDecodeFloatElement6;
            i = i2;
            f3 = fDecodeFloatElement7;
            f4 = fDecodeFloatElement8;
            j = jDecodeLongElement2;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new RemoteFrameEffect(i, str, f4, f3, j, f2, f, fDecodeFloatElement, null);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, RemoteFrameEffect value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        RemoteFrameEffect.write$Self$KawaiiAnimesKMP_composeApp(value, je2VarBeginStructure, serialDescriptor);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
