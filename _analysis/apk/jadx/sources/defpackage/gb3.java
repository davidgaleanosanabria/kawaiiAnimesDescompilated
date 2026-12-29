package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gb3 implements yg4 {
    public static final gb3 a;
    private static final SerialDescriptor descriptor;

    static {
        gb3 gb3Var = new gb3();
        a = gb3Var;
        x28 x28Var = new x28("androidx.savedstate.serialization.serializers.DoubleValue", gb3Var, 1);
        x28Var.b("value", false);
        descriptor = x28Var;
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{fb3.a};
    }

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        double dDecodeDoubleElement;
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        int i = 1;
        if (ie2VarBeginStructure.decodeSequentially()) {
            dDecodeDoubleElement = ie2VarBeginStructure.decodeDoubleElement(serialDescriptor, 0);
        } else {
            double dDecodeDoubleElement2 = 0.0d;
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
                    dDecodeDoubleElement2 = ie2VarBeginStructure.decodeDoubleElement(serialDescriptor, 0);
                    i2 = 1;
                }
            }
            dDecodeDoubleElement = dDecodeDoubleElement2;
            i = i2;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new ib3(i, dDecodeDoubleElement);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        ib3 ib3Var = (ib3) obj;
        ib3Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        je2VarBeginStructure.encodeDoubleElement(serialDescriptor, 0, ib3Var.a);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public final KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
