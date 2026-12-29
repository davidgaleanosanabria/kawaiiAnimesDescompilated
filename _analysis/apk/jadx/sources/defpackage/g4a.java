package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g4a implements yg4 {
    public static final g4a a;
    private static final SerialDescriptor descriptor;

    static {
        g4a g4aVar = new g4a();
        a = g4aVar;
        x28 x28Var = new x28("androidx.savedstate.serialization.serializers.StringArrayValue", g4aVar, 1);
        x28Var.b("value", false);
        descriptor = x28Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{i4a.b[0].getValue()};
    }

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        String[] strArr;
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        yz5[] yz5VarArr = i4a.b;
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
        return new i4a(i, strArr);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        i4a i4aVar = (i4a) obj;
        i4aVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        je2VarBeginStructure.encodeSerializableElement(serialDescriptor, 0, (yf9) i4a.b[0].getValue(), i4aVar.a);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public final KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
