package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q95 implements yg4 {
    public static final q95 a;
    private static final SerialDescriptor descriptor;

    static {
        q95 q95Var = new q95();
        a = q95Var;
        x28 x28Var = new x28("androidx.savedstate.serialization.serializers.IntArrayValue", q95Var, 1);
        x28Var.b("value", false);
        descriptor = x28Var;
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{p95.c};
    }

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        int[] iArr;
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        int i = 1;
        if (ie2VarBeginStructure.decodeSequentially()) {
            iArr = (int[]) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 0, p95.c, null);
        } else {
            boolean z = true;
            int i2 = 0;
            iArr = null;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else {
                    if (iDecodeElementIndex != 0) {
                        l24.g(iDecodeElementIndex);
                        return null;
                    }
                    iArr = (int[]) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 0, p95.c, iArr);
                    i2 = 1;
                }
            }
            i = i2;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new s95(iArr, i);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        s95 s95Var = (s95) obj;
        s95Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        je2VarBeginStructure.encodeSerializableElement(serialDescriptor, 0, p95.c, s95Var.a);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public final KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
