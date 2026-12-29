package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dv6 {
    public final bv6[] a;
    public final long b;

    public dv6(List list) {
        this((bv6[]) list.toArray(new bv6[0]));
    }

    public final dv6 a(bv6... bv6VarArr) {
        if (bv6VarArr.length == 0) {
            return this;
        }
        String str = iib.a;
        bv6[] bv6VarArr2 = this.a;
        Object[] objArrCopyOf = Arrays.copyOf(bv6VarArr2, bv6VarArr2.length + bv6VarArr.length);
        System.arraycopy(bv6VarArr, 0, objArrCopyOf, bv6VarArr2.length, bv6VarArr.length);
        return new dv6(this.b, (bv6[]) objArrCopyOf);
    }

    public final dv6 b(dv6 dv6Var) {
        return dv6Var == null ? this : a(dv6Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dv6.class == obj.getClass()) {
            dv6 dv6Var = (dv6) obj;
            if (Arrays.equals(this.a, dv6Var.a) && this.b == dv6Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return pm6.v(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        sb.append(j == -9223372036854775807L ? "" : dl4.i(j, ", presentationTimeUs="));
        return sb.toString();
    }

    public dv6(long j, bv6... bv6VarArr) {
        this.b = j;
        this.a = bv6VarArr;
    }

    public dv6(bv6... bv6VarArr) {
        this(-9223372036854775807L, bv6VarArr);
    }
}
