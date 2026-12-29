package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wn0 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final vm0 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public wn0(vn0 vn0Var) {
        this.a = vn0Var.a;
        this.b = vn0Var.b;
        this.c = vn0Var.c;
        this.d = vn0Var.d;
        this.e = vn0Var.e;
        this.f = vn0Var.f;
        this.g = vn0Var.g;
        this.h = vn0Var.h;
        this.i = vn0Var.i;
        this.j = vn0Var.j;
        this.k = vn0Var.k;
    }

    public final vn0 a() {
        vn0 vn0Var = new vn0();
        vn0Var.a = this.a;
        vn0Var.b = this.b;
        vn0Var.c = this.c;
        vn0Var.d = this.d;
        vn0Var.e = this.e;
        vn0Var.f = this.f;
        vn0Var.g = this.g;
        vn0Var.h = this.h;
        vn0Var.i = this.i;
        vn0Var.j = this.j;
        vn0Var.k = this.k;
        return vn0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wn0.class != obj.getClass()) {
            return false;
        }
        wn0 wn0Var = (wn0) obj;
        return this.a == wn0Var.a && this.b == wn0Var.b && this.c == wn0Var.c && this.d == wn0Var.d && this.e == wn0Var.e && this.f == wn0Var.f && this.h == wn0Var.h && this.i == wn0Var.i && this.j == wn0Var.j && this.k == wn0Var.k && this.g.equals(wn0Var.g);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j));
    }
}
