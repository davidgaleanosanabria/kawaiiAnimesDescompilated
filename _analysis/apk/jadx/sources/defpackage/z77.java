package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z77 {
    public i87 a;
    public List b;
    public List c;
    public o87 d;
    public boolean e;
    public boolean f;
    public x77 g;

    public z77(i87 i87Var, boolean z, int i) {
        i87Var.getClass();
        this.a = i87Var;
        im3 im3Var = im3.D;
        this.b = im3Var;
        this.c = im3Var;
        this.d = m87.a;
        this.e = z;
        this.f = false;
    }

    public final boolean a() {
        x77 x77Var = this.g;
        if (x77Var == null || x77Var.c) {
            return this.e;
        }
        return false;
    }

    public final boolean b() {
        x77 x77Var = this.g;
        if (x77Var == null || x77Var.c) {
            return this.f;
        }
        return false;
    }

    public abstract void d();

    public void f(w77 w77Var) {
        w77Var.getClass();
    }

    public final void h() {
        x77 x77Var = this.g;
        if (x77Var == null || !x77Var.f.h(this)) {
            return;
        }
        k87 k87Var = x77Var.d;
        k87Var.getClass();
        if (equals(k87Var.f)) {
            int i = k87Var.g;
            m87 m87Var = m87.a;
            if (i == -1) {
                this.d = m87Var;
                c();
            } else if (i == 1) {
                this.d = m87Var;
                g();
            }
            k87Var.f = null;
            k87Var.g = 0;
            k87Var.h = null;
        }
        k87Var.d.remove(this);
        k87Var.e.remove(this);
        this.g = null;
        k87Var.b();
    }

    public final void i(boolean z) {
        k87 k87Var;
        if (this.e != z) {
            this.e = z;
            x77 x77Var = this.g;
            if (x77Var == null || (k87Var = x77Var.d) == null) {
                return;
            }
            k87Var.b();
        }
    }

    public void c() {
    }

    public void g() {
    }

    public void e(w77 w77Var) {
    }
}
