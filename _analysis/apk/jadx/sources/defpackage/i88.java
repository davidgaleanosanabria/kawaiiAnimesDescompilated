package defpackage;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class i88 implements hj6 {
    public final f88 a;
    public final int b;

    public i88(f88 f88Var, int i) throws InvalidAlgorithmParameterException {
        this.a = f88Var;
        this.b = i;
        if (i < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        f88Var.t(i, new byte[0]);
    }

    @Override // defpackage.hj6
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (MessageDigest.isEqual(b(bArr2), bArr)) {
            return;
        }
        l24.v("invalid MAC");
    }

    @Override // defpackage.hj6
    public final byte[] b(byte[] bArr) {
        return this.a.t(this.b, bArr);
    }
}
