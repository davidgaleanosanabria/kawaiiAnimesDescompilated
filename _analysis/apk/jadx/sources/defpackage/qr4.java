package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qr4 extends dc {
    public final int e;
    public final int f;
    public final xd g;
    public final md h;

    public qr4(int i, int i2, xd xdVar, md mdVar) {
        this.e = i;
        this.f = i2;
        this.g = xdVar;
        this.h = mdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qr4)) {
            return false;
        }
        qr4 qr4Var = (qr4) obj;
        return qr4Var.e == this.e && qr4Var.x0() == x0() && qr4Var.g == this.g && qr4Var.h == this.h;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.e), Integer.valueOf(this.f), this.g, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HMAC Parameters (variant: ");
        sb.append(this.g);
        sb.append(", hashType: ");
        sb.append(this.h);
        sb.append(", ");
        sb.append(this.f);
        sb.append("-byte tags, and ");
        return rz1.l(sb, this.e, "-byte key)");
    }

    public final int x0() {
        xd xdVar = xd.k;
        int i = this.f;
        xd xdVar2 = this.g;
        if (xdVar2 == xdVar) {
            return i;
        }
        if (xdVar2 == xd.h || xdVar2 == xd.i || xdVar2 == xd.j) {
            return i + 5;
        }
        fi3.n("Unknown variant");
        return 0;
    }
}
