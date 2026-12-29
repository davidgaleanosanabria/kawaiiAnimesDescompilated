package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dna implements yg4 {
    public static final dna a;
    private static final SerialDescriptor descriptor;

    static {
        dna dnaVar = new dna();
        a = dnaVar;
        x28 x28Var = new x28("com.google.firebase.sessions.Time", dnaVar, 3);
        x28Var.b("ms", false);
        x28Var.b("us", true);
        x28Var.b("seconds", true);
        descriptor = x28Var;
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        bi6 bi6Var = bi6.a;
        return new KSerializer[]{bi6Var, bi6Var, bi6Var};
    }

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        int i;
        long jDecodeLongElement;
        long j;
        long j2;
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        if (ie2VarBeginStructure.decodeSequentially()) {
            long jDecodeLongElement2 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 0);
            long jDecodeLongElement3 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 1);
            jDecodeLongElement = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 2);
            i = 7;
            j = jDecodeLongElement2;
            j2 = jDecodeLongElement3;
        } else {
            long jDecodeLongElement4 = 0;
            boolean z = true;
            int i2 = 0;
            long jDecodeLongElement5 = 0;
            long jDecodeLongElement6 = 0;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    jDecodeLongElement5 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 0);
                    i2 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    jDecodeLongElement6 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 1);
                    i2 |= 2;
                } else {
                    if (iDecodeElementIndex != 2) {
                        l24.g(iDecodeElementIndex);
                        return null;
                    }
                    jDecodeLongElement4 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 2);
                    i2 |= 4;
                }
            }
            i = i2;
            jDecodeLongElement = jDecodeLongElement4;
            j = jDecodeLongElement5;
            j2 = jDecodeLongElement6;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new fna(i, j, j2, jDecodeLongElement);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        fna fnaVar = (fna) obj;
        fnaVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        long j = fnaVar.a;
        long j2 = fnaVar.c;
        long j3 = fnaVar.b;
        je2VarBeginStructure.encodeLongElement(serialDescriptor, 0, j);
        if (je2VarBeginStructure.shouldEncodeElementDefault(serialDescriptor, 1) || j3 != j * 1000) {
            je2VarBeginStructure.encodeLongElement(serialDescriptor, 1, j3);
        }
        if (je2VarBeginStructure.shouldEncodeElementDefault(serialDescriptor, 2) || j2 != j / 1000) {
            je2VarBeginStructure.encodeLongElement(serialDescriptor, 2, j2);
        }
        je2VarBeginStructure.endStructure(serialDescriptor);
    }
}
