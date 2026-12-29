package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class md7 implements KSerializer {
    public static final md7 a = new md7();
    public static final ld7 b = ld7.a;

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        throw new tf9("'kotlin.Nothing' does not have instances");
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        ((Void) obj).getClass();
        throw new tf9("'kotlin.Nothing' cannot be serialized");
    }
}
