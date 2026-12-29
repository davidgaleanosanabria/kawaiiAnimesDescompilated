package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class h45 implements Serializable {
    public static final h45 F = new h45(0, new long[0]);
    public final long[] D;
    public final int E;

    public h45(int i, long[] jArr) {
        this.D = jArr;
        this.E = i;
    }

    public final long a(int i) {
        i6c.s(i, this.E);
        return this.D[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h45) {
            h45 h45Var = (h45) obj;
            int i = h45Var.E;
            int i2 = this.E;
            if (i2 == i) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (a(i3) == h45Var.a(i3)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iV = 1;
        for (int i = 0; i < this.E; i++) {
            iV = (iV * 31) + pm6.v(this.D[i]);
        }
        return iV;
    }

    public final String toString() {
        int i = this.E;
        if (i == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(i * 5);
        sb.append(s1.BEGIN_LIST);
        long[] jArr = this.D;
        sb.append(jArr[0]);
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(", ");
            sb.append(jArr[i2]);
        }
        sb.append(s1.END_LIST);
        return sb.toString();
    }
}
