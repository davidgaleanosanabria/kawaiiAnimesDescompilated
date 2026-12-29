package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class yh5 implements KSerializer {
    public static final yh5 INSTANCE = new yh5();
    private static final SerialDescriptor descriptor = q61.r("kotlinx.serialization.json.JsonNull", lf9.a, new SerialDescriptor[0]);

    private yh5() {
    }

    @Override // defpackage.o33
    public xh5 deserialize(Decoder decoder) {
        decoder.getClass();
        eh5.verify(decoder);
        if (decoder.decodeNotNullMark()) {
            throw ih5.decodingExceptionOf$default("Expected 'null' literal", null, 2, null);
        }
        decoder.decodeNull();
        return xh5.INSTANCE;
    }

    @Override // defpackage.yf9, defpackage.o33
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public void serialize(Encoder encoder, xh5 xh5Var) {
        encoder.getClass();
        xh5Var.getClass();
        eh5.verify(encoder);
        encoder.encodeNull();
    }
}
