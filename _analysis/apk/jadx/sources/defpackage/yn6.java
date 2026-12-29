package defpackage;

import android.media.MediaCodec;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class yn6 extends et2 {
    public final int D;

    public yn6(IllegalStateException illegalStateException, zn6 zn6Var) {
        int errorCode;
        StringBuilder sb = new StringBuilder("Decoder failed: ");
        sb.append(zn6Var == null ? null : zn6Var.a);
        super(sb.toString(), illegalStateException);
        if (illegalStateException instanceof MediaCodec.CodecException) {
            MediaCodec.CodecException codecException = (MediaCodec.CodecException) illegalStateException;
            codecException.getDiagnosticInfo();
            errorCode = codecException.getErrorCode();
        } else {
            errorCode = 0;
        }
        this.D = errorCode;
    }
}
