package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class f35 {
    public static int k;
    public static final e35 l = new e35();
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final ikb f;
    public final long g;
    public final int h;
    public final boolean i;
    public final int j;

    public f35(String str, float f, float f2, float f3, float f4, ikb ikbVar, long j, int i, boolean z) {
        int i2;
        synchronized (l) {
            i2 = k;
            k = i2 + 1;
        }
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = ikbVar;
        this.g = j;
        this.h = i;
        this.i = z;
        this.j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f35)) {
            return false;
        }
        f35 f35Var = (f35) obj;
        return vc5.c(this.a, f35Var.a) && ke3.b(this.b, f35Var.b) && ke3.b(this.c, f35Var.c) && this.d == f35Var.d && this.e == f35Var.e && this.f.equals(f35Var.f) && f9b.a(this.g, f35Var.g) && this.h == f35Var.h && this.i == f35Var.i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + rz1.d(this.h, dl4.d((this.f.hashCode() + rz1.c(this.e, rz1.c(this.d, rz1.c(this.c, rz1.c(this.b, this.a.hashCode() * 31, 31), 31), 31), 31)) * 31, this.g, 31), 31);
    }
}
