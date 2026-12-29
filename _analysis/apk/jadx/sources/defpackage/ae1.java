package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ae1 {
    public final byte[] a;

    public ae1(int i, byte[] bArr) {
        byte[] bArr2 = new byte[i];
        this.a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i);
    }

    public static ae1 a(byte[] bArr) {
        if (bArr != null) {
            return new ae1(bArr.length, bArr);
        }
        l24.r("data must be non-null");
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ae1) {
            return Arrays.equals(((ae1) obj).a, this.a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return "Bytes(" + is2.j(this.a) + ")";
    }
}
