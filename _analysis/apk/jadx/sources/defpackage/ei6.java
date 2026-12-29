package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ei6 implements yg4 {
    public static final ei6 a;
    private static final SerialDescriptor descriptor;

    static {
        ei6 ei6Var = new ei6();
        a = ei6Var;
        x28 x28Var = new x28("androidx.savedstate.serialization.serializers.LongValue", ei6Var, 1);
        x28Var.b("value", false);
        descriptor = x28Var;
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{bi6.a};
    }

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        long jDecodeLongElement;
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        int i = 1;
        if (ie2VarBeginStructure.decodeSequentially()) {
            jDecodeLongElement = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 0);
        } else {
            long jDecodeLongElement2 = 0;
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
                    jDecodeLongElement2 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 0);
                    i2 = 1;
                }
            }
            jDecodeLongElement = jDecodeLongElement2;
            i = i2;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new hi6(i, jDecodeLongElement);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        hi6 hi6Var = (hi6) obj;
        hi6Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        je2VarBeginStructure.encodeLongElement(serialDescriptor, 0, hi6Var.a);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public final KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
