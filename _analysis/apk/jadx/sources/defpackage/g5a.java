package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g5a implements yg4 {
    public static final g5a a;
    private static final SerialDescriptor descriptor;

    static {
        g5a g5aVar = new g5a();
        a = g5aVar;
        x28 x28Var = new x28("androidx.savedstate.serialization.serializers.StringValue", g5aVar, 1);
        x28Var.b("value", false);
        descriptor = x28Var;
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{e5a.a};
    }

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        String strDecodeStringElement;
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        int i = 1;
        if (ie2VarBeginStructure.decodeSequentially()) {
            strDecodeStringElement = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 0);
        } else {
            String strDecodeStringElement2 = null;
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
                    strDecodeStringElement2 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 0);
                    i2 = 1;
                }
            }
            strDecodeStringElement = strDecodeStringElement2;
            i = i2;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new j5a(i, strDecodeStringElement);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        j5a j5aVar = (j5a) obj;
        j5aVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        je2VarBeginStructure.encodeStringElement(serialDescriptor, 0, j5aVar.a);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public final KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
