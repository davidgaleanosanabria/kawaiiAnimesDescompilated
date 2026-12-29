package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l98 implements yg4 {
    public static final l98 a;
    private static final SerialDescriptor descriptor;

    static {
        l98 l98Var = new l98();
        a = l98Var;
        x28 x28Var = new x28("com.google.firebase.sessions.ProcessData", l98Var, 2);
        x28Var.b("pid", false);
        x28Var.b("uuid", false);
        descriptor = x28Var;
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{ka5.a, e5a.a};
    }

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        int iDecodeIntElement;
        String strDecodeStringElement;
        int i;
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        if (ie2VarBeginStructure.decodeSequentially()) {
            iDecodeIntElement = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 0);
            strDecodeStringElement = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 1);
            i = 3;
        } else {
            String strDecodeStringElement2 = null;
            boolean z = true;
            int iDecodeIntElement2 = 0;
            int i2 = 0;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    iDecodeIntElement2 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 0);
                    i2 |= 1;
                } else {
                    if (iDecodeElementIndex != 1) {
                        l24.g(iDecodeElementIndex);
                        return null;
                    }
                    strDecodeStringElement2 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 1);
                    i2 |= 2;
                }
            }
            iDecodeIntElement = iDecodeIntElement2;
            strDecodeStringElement = strDecodeStringElement2;
            i = i2;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new n98(i, iDecodeIntElement, strDecodeStringElement);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        n98 n98Var = (n98) obj;
        n98Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        je2VarBeginStructure.encodeIntElement(serialDescriptor, 0, n98Var.a);
        je2VarBeginStructure.encodeStringElement(serialDescriptor, 1, n98Var.b);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }
}
