package defpackage;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w49 implements yg4 {
    public static final w49 a;
    private static final SerialDescriptor descriptor;

    static {
        w49 w49Var = new w49();
        a = w49Var;
        x28 x28Var = new x28("androidx.savedstate.serialization.serializers.SavedStateListValue", w49Var, 1);
        x28Var.b("value", false);
        descriptor = x28Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{y49.b[0].getValue()};
    }

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        List list;
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        yz5[] yz5VarArr = y49.b;
        int i = 1;
        if (ie2VarBeginStructure.decodeSequentially()) {
            list = (List) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 0, (o33) yz5VarArr[0].getValue(), null);
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else {
                    if (iDecodeElementIndex != 0) {
                        l24.g(iDecodeElementIndex);
                        return null;
                    }
                    list2 = (List) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 0, (o33) yz5VarArr[0].getValue(), list2);
                    i2 = 1;
                }
            }
            list = list2;
            i = i2;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new y49(i, list);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        y49 y49Var = (y49) obj;
        y49Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        je2VarBeginStructure.encodeSerializableElement(serialDescriptor, 0, (yf9) y49.b[0].getValue(), y49Var.a);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public final KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
