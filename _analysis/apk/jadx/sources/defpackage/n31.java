package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class n31 extends l15 {
    public final byte[] b;

    public n31(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n31.class != obj.getClass()) {
            return false;
        }
        n31 n31Var = (n31) obj;
        return this.a.equals(n31Var.a) && Arrays.equals(this.b, n31Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + ll7.e(527, 31, this.a);
    }
}
