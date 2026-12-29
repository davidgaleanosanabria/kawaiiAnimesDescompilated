package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class teb implements KSerializer {
    public static final teb a = new teb();
    public static final v88 b = q61.a("io.ktor.http.Url", o88.i);

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        String strDecodeString = decoder.decodeString();
        strDecodeString.getClass();
        k9b k9bVar = new k9b();
        m9b.c(k9bVar, strDecodeString);
        return k9bVar.b();
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        qeb qebVar = (qeb) obj;
        qebVar.getClass();
        encoder.encodeString(qebVar.I);
    }
}
