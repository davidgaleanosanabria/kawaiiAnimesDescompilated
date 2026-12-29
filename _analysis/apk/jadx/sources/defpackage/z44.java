package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z44 implements yg4 {
    public static final z44 a;
    private static final SerialDescriptor descriptor;

    static {
        z44 z44Var = new z44();
        a = z44Var;
        x28 x28Var = new x28("androidx.savedstate.serialization.serializers.FloatValue", z44Var, 1);
        x28Var.b("value", false);
        descriptor = x28Var;
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{v44.a};
    }

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        float fDecodeFloatElement;
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        int i = 1;
        if (ie2VarBeginStructure.decodeSequentially()) {
            fDecodeFloatElement = ie2VarBeginStructure.decodeFloatElement(serialDescriptor, 0);
        } else {
            fDecodeFloatElement = 0.0f;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else {
                    if (iDecodeElementIndex != 0) {
                        l24.g(iDecodeElementIndex);
                        return null;
                    }
                    fDecodeFloatElement = ie2VarBeginStructure.decodeFloatElement(serialDescriptor, 0);
                    i2 = 1;
                }
            }
            i = i2;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new b54(i, fDecodeFloatElement);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        b54 b54Var = (b54) obj;
        b54Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        je2VarBeginStructure.encodeFloatElement(serialDescriptor, 0, b54Var.a);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public final KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
