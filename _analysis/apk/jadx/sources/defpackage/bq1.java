package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bq1 implements yg4 {
    public static final bq1 a;
    private static final SerialDescriptor descriptor;

    static {
        bq1 bq1Var = new bq1();
        a = bq1Var;
        x28 x28Var = new x28("androidx.savedstate.serialization.serializers.CharArrayValue", bq1Var, 1);
        x28Var.b("value", false);
        descriptor = x28Var;
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{aq1.c};
    }

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        char[] cArr;
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        int i = 1;
        if (ie2VarBeginStructure.decodeSequentially()) {
            cArr = (char[]) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 0, aq1.c, null);
        } else {
            boolean z = true;
            int i2 = 0;
            cArr = null;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else {
                    if (iDecodeElementIndex != 0) {
                        l24.g(iDecodeElementIndex);
                        return null;
                    }
                    cArr = (char[]) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 0, aq1.c, cArr);
                    i2 = 1;
                }
            }
            i = i2;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new dq1(cArr, i);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        dq1 dq1Var = (dq1) obj;
        dq1Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        je2VarBeginStructure.encodeSerializableElement(serialDescriptor, 0, aq1.c, dq1Var.a);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public final KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
