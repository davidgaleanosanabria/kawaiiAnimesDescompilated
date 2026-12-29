package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class bw6 extends l15 {
    public final int b;
    public final int c;
    public final int d;
    public final int[] e;
    public final int[] f;

    public bw6(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = iArr;
        this.f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bw6.class != obj.getClass()) {
            return false;
        }
        bw6 bw6Var = (bw6) obj;
        return this.b == bw6Var.b && this.c == bw6Var.c && this.d == bw6Var.d && Arrays.equals(this.e, bw6Var.e) && Arrays.equals(this.f, bw6Var.f);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f) + ((Arrays.hashCode(this.e) + ((((((527 + this.b) * 31) + this.c) * 31) + this.d) * 31)) * 31);
    }
}
