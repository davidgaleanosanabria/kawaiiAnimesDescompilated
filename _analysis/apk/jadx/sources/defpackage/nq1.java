package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nq1 implements yg4 {
    public static final nq1 a;
    private static final SerialDescriptor descriptor;

    static {
        nq1 nq1Var = new nq1();
        a = nq1Var;
        x28 x28Var = new x28("androidx.savedstate.serialization.serializers.CharSequenceArrayValue", nq1Var, 1);
        x28Var.b("value", false);
        descriptor = x28Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{pq1.b[0].getValue()};
    }

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        String[] strArr;
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        yz5[] yz5VarArr = pq1.b;
        int i = 1;
        if (ie2VarBeginStructure.decodeSequentially()) {
            strArr = (String[]) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 0, (o33) yz5VarArr[0].getValue(), null);
        } else {
            boolean z = true;
            int i2 = 0;
            String[] strArr2 = null;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else {
                    if (iDecodeElementIndex != 0) {
                        l24.g(iDecodeElementIndex);
                        return null;
                    }
                    strArr2 = (String[]) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 0, (o33) yz5VarArr[0].getValue(), strArr2);
                    i2 = 1;
                }
            }
            strArr = strArr2;
            i = i2;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new pq1(i, strArr);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        pq1 pq1Var = (pq1) obj;
        pq1Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        je2VarBeginStructure.encodeSerializableElement(serialDescriptor, 0, (yf9) pq1.b[0].getValue(), pq1Var.a);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public final KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
