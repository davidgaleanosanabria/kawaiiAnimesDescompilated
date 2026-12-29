package defpackage;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n85 {
    public final /* synthetic */ byte a = 0;
    public final boolean b;
    public final Serializable c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [int[], java.io.Serializable] */
    public n85(int i, byte[] bArr) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.c = lo1.c(bArr);
        this.b = i;
    }

    public final ByteBuffer a(int i, byte[] bArr) {
        int[] iArrC = c(lo1.c(bArr), i);
        int[] iArr = (int[]) iArrC.clone();
        lo1.b(iArr);
        for (int i2 = 0; i2 < iArrC.length; i2++) {
            iArrC[i2] = iArrC[i2] + iArr[i2];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrC, 0, 16);
        return byteBufferOrder;
    }

    public Integer b(n85 n85Var) {
        n85Var.getClass();
        ek6 ek6Var = hob.a;
        if (this == n85Var) {
            return 0;
        }
        ek6 ek6Var2 = hob.a;
        Integer num = (Integer) ek6Var2.get(this);
        Integer num2 = (Integer) ek6Var2.get(n85Var);
        if (num == null || num2 == null || num.equals(num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    public abstract int[] c(int[] iArr, int i);

    public String d() {
        return (String) this.c;
    }

    public abstract int e();

    public final void g(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws GeneralSecurityException {
        if (bArr.length != e()) {
            throw new GeneralSecurityException("The nonce length (in bytes) must be " + e());
        }
        int iRemaining = byteBuffer2.remaining();
        int i = iRemaining / 64;
        int i2 = i + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            ByteBuffer byteBufferA = a((this.b ? 1 : 0) + i3, bArr);
            if (i3 == i) {
                y28.R(byteBuffer, byteBuffer2, byteBufferA, iRemaining % 64);
            } else {
                y28.R(byteBuffer, byteBuffer2, byteBufferA, 64);
            }
        }
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return d();
            default:
                return super.toString();
        }
    }

    public n85 f() {
        return this;
    }

    public n85(String str, boolean z) {
        this.c = str;
        this.b = z;
    }
}
