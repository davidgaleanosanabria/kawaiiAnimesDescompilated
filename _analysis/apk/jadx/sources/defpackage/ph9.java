package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ph9 implements yg4 {
    public static final ph9 a;
    private static final SerialDescriptor descriptor;

    static {
        ph9 ph9Var = new ph9();
        a = ph9Var;
        x28 x28Var = new x28("com.google.firebase.sessions.settings.SessionConfigs", ph9Var, 5);
        x28Var.b("sessionsEnabled", false);
        x28Var.b("sessionSamplingRate", false);
        x28Var.b("sessionTimeoutSeconds", false);
        x28Var.b("cacheDurationSeconds", false);
        x28Var.b("cacheUpdatedTimeSeconds", false);
        descriptor = x28Var;
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerS = sm2.s(a51.a);
        KSerializer kSerializerS2 = sm2.s(fb3.a);
        ka5 ka5Var = ka5.a;
        return new KSerializer[]{kSerializerS, kSerializerS2, sm2.s(ka5Var), sm2.s(ka5Var), sm2.s(bi6.a)};
    }

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        Boolean bool;
        Integer num;
        Long l;
        Integer num2;
        Double d;
        int i;
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        Object obj = null;
        if (ie2VarBeginStructure.decodeSequentially()) {
            bool = (Boolean) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, a51.a, null);
            Double d2 = (Double) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, fb3.a, null);
            ka5 ka5Var = ka5.a;
            Integer num3 = (Integer) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, ka5Var, null);
            num = (Integer) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, ka5Var, null);
            l = (Long) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, bi6.a, null);
            num2 = num3;
            d = d2;
            i = 31;
        } else {
            boolean z = true;
            int i2 = 0;
            bool = null;
            Integer num4 = null;
            Long l2 = null;
            Integer num5 = null;
            Double d3 = null;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                obj = obj;
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    bool = (Boolean) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, a51.a, bool);
                    i2 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    d3 = (Double) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, fb3.a, d3);
                    i2 |= 2;
                } else if (iDecodeElementIndex == 2) {
                    num5 = (Integer) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, ka5.a, num5);
                    i2 |= 4;
                } else if (iDecodeElementIndex == 3) {
                    num4 = (Integer) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, ka5.a, num4);
                    i2 |= 8;
                } else {
                    if (iDecodeElementIndex != 4) {
                        l24.g(iDecodeElementIndex);
                        return obj;
                    }
                    l2 = (Long) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, bi6.a, l2);
                    i2 |= 16;
                }
            }
            num = num4;
            l = l2;
            num2 = num5;
            d = d3;
            i = i2;
        }
        Boolean bool2 = bool;
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new rh9(i, bool2, d, num2, num, l);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        rh9 rh9Var = (rh9) obj;
        rh9Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        je2VarBeginStructure.encodeNullableSerializableElement(serialDescriptor, 0, a51.a, rh9Var.a);
        je2VarBeginStructure.encodeNullableSerializableElement(serialDescriptor, 1, fb3.a, rh9Var.b);
        ka5 ka5Var = ka5.a;
        je2VarBeginStructure.encodeNullableSerializableElement(serialDescriptor, 2, ka5Var, rh9Var.c);
        je2VarBeginStructure.encodeNullableSerializableElement(serialDescriptor, 3, ka5Var, rh9Var.d);
        je2VarBeginStructure.encodeNullableSerializableElement(serialDescriptor, 4, bi6.a, rh9Var.e);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }
}
