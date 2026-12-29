package defpackage;

import android.net.Uri;
import java.io.File;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class uu7 implements KSerializer {
    public static final uu7 a = new uu7();
    public static final v88 b = q61.a("io.github.vinceglb.filekit.PlatformFile", o88.i);

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        String strDecodeString = decoder.decodeString();
        strDecodeString.getClass();
        if (!y5a.B0(strDecodeString, "content://", true) && !y5a.B0(strDecodeString, "file://", true)) {
            return new tu7(new wp(new File(strDecodeString)));
        }
        Uri uri = Uri.parse(strDecodeString);
        uri.getClass();
        return fm5.b(uri);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        tu7 tu7Var = (tu7) obj;
        tu7Var.getClass();
        encoder.encodeString(fm5.x(tu7Var));
    }
}
