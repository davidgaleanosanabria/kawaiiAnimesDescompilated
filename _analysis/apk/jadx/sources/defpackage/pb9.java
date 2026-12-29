package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class pb9 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public pb9 f;
    public pb9 g;

    public pb9(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        bArr.getClass();
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final pb9 a() {
        pb9 pb9Var = this.f;
        if (pb9Var == this) {
            pb9Var = null;
        }
        pb9 pb9Var2 = this.g;
        pb9Var2.getClass();
        pb9Var2.f = this.f;
        pb9 pb9Var3 = this.f;
        pb9Var3.getClass();
        pb9Var3.g = this.g;
        this.f = null;
        this.g = null;
        return pb9Var;
    }

    public final void b(pb9 pb9Var) {
        pb9Var.getClass();
        pb9Var.g = this;
        pb9Var.f = this.f;
        pb9 pb9Var2 = this.f;
        pb9Var2.getClass();
        pb9Var2.g = pb9Var;
        this.f = pb9Var;
    }

    public final pb9 c() {
        this.d = true;
        return new pb9(this.a, this.b, this.c, true, false);
    }

    public final void d(pb9 pb9Var, int i) {
        pb9Var.getClass();
        byte[] bArr = pb9Var.a;
        if (!pb9Var.e) {
            fi3.n("only owner can write");
            return;
        }
        int i2 = pb9Var.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (pb9Var.d) {
                nb9.e();
                return;
            }
            int i4 = pb9Var.b;
            if (i3 - i4 > 8192) {
                nb9.e();
                return;
            }
            oj0.T(0, i4, i2, bArr, bArr);
            i2 = pb9Var.c - pb9Var.b;
            pb9Var.c = i2;
            pb9Var.b = 0;
        }
        int i5 = this.b;
        oj0.T(i2, i5, i5 + i, this.a, bArr);
        pb9Var.c += i;
        this.b += i;
    }

    public pb9() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }
}
