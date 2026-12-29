package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class rp1 extends l15 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final l15[] f;

    public rp1(String str, boolean z, boolean z2, String[] strArr, l15[] l15VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = l15VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rp1.class != obj.getClass()) {
            return false;
        }
        rp1 rp1Var = (rp1) obj;
        return this.c == rp1Var.c && this.d == rp1Var.d && this.b.equals(rp1Var.b) && Arrays.equals(this.e, rp1Var.e) && Arrays.equals(this.f, rp1Var.f);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
