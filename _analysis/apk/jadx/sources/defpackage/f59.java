package defpackage;

import android.os.Bundle;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f59 implements yg4 {
    public static final f59 a;
    private static final SerialDescriptor descriptor;

    static {
        f59 f59Var = new f59();
        a = f59Var;
        x28 x28Var = new x28("androidx.savedstate.serialization.serializers.SavedStateValue", f59Var, 1);
        x28Var.b("value", false);
        descriptor = x28Var;
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{d59.a};
    }

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        Bundle bundle;
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        int i = 1;
        if (ie2VarBeginStructure.decodeSequentially()) {
            bundle = (Bundle) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 0, d59.a, null);
        } else {
            boolean z = true;
            int i2 = 0;
            bundle = null;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else {
                    if (iDecodeElementIndex != 0) {
                        l24.g(iDecodeElementIndex);
                        return null;
                    }
                    bundle = (Bundle) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 0, d59.a, bundle);
                    i2 = 1;
                }
            }
            i = i2;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new h59(i, bundle);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        h59 h59Var = (h59) obj;
        h59Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        je2VarBeginStructure.encodeSerializableElement(serialDescriptor, 0, d59.a, h59Var.a);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public final KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
