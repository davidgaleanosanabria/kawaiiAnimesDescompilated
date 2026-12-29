package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zh9 implements yg4 {
    public static final zh9 a;
    private static final SerialDescriptor descriptor;

    static {
        zh9 zh9Var = new zh9();
        a = zh9Var;
        x28 x28Var = new x28("com.google.firebase.sessions.SessionDetails", zh9Var, 4);
        x28Var.b("sessionId", false);
        x28Var.b("firstSessionId", false);
        x28Var.b("sessionIndex", false);
        x28Var.b("sessionStartTimestampUs", false);
        descriptor = x28Var;
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        e5a e5aVar = e5a.a;
        return new KSerializer[]{e5aVar, e5aVar, ka5.a, bi6.a};
    }

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        String str;
        int i;
        int iDecodeIntElement;
        String str2;
        long jDecodeLongElement;
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        if (ie2VarBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 0);
            String strDecodeStringElement2 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 1);
            str = strDecodeStringElement;
            i = 15;
            iDecodeIntElement = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 2);
            str2 = strDecodeStringElement2;
            jDecodeLongElement = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 3);
        } else {
            String strDecodeStringElement3 = null;
            boolean z = true;
            int iDecodeIntElement2 = 0;
            long jDecodeLongElement2 = 0;
            String strDecodeStringElement4 = null;
            int i2 = 0;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    strDecodeStringElement4 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 0);
                    i2 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    strDecodeStringElement3 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 1);
                    i2 |= 2;
                } else if (iDecodeElementIndex == 2) {
                    iDecodeIntElement2 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 2);
                    i2 |= 4;
                } else {
                    if (iDecodeElementIndex != 3) {
                        l24.g(iDecodeElementIndex);
                        return null;
                    }
                    jDecodeLongElement2 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 3);
                    i2 |= 8;
                }
            }
            str = strDecodeStringElement4;
            i = i2;
            iDecodeIntElement = iDecodeIntElement2;
            str2 = strDecodeStringElement3;
            jDecodeLongElement = jDecodeLongElement2;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new bi9(i, str, str2, iDecodeIntElement, jDecodeLongElement);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        bi9 bi9Var = (bi9) obj;
        bi9Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        je2VarBeginStructure.encodeStringElement(serialDescriptor, 0, bi9Var.a);
        je2VarBeginStructure.encodeStringElement(serialDescriptor, 1, bi9Var.b);
        je2VarBeginStructure.encodeIntElement(serialDescriptor, 2, bi9Var.c);
        je2VarBeginStructure.encodeLongElement(serialDescriptor, 3, bi9Var.d);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }
}
