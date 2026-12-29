package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nr8 extends kq6 implements jr8 {
    public final String a;
    public final String b;
    public final lq6 c;
    public boolean d;
    public int e = -1;
    public int f;
    public ir8 g;
    public int h;
    public final /* synthetic */ or8 i;

    public nr8(or8 or8Var, String str, String str2, lq6 lq6Var) {
        this.i = or8Var;
        this.a = str;
        this.b = str2;
        this.c = lq6Var;
    }

    @Override // defpackage.jr8
    public final int a() {
        return this.h;
    }

    @Override // defpackage.jr8
    public final void b(ir8 ir8Var) {
        this.g = ir8Var;
        int i = ir8Var.e;
        ir8Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        bundle.putParcelable("routeControllerOptions", this.c.a);
        int i2 = ir8Var.d;
        ir8Var.d = i2 + 1;
        ir8Var.b(3, i2, i, null, bundle);
        this.h = i;
        if (this.d) {
            ir8Var.a(i);
            int i3 = this.e;
            if (i3 >= 0) {
                ir8Var.c(this.h, i3);
                this.e = -1;
            }
            int i4 = this.f;
            if (i4 != 0) {
                ir8Var.d(this.h, i4);
                this.f = 0;
            }
        }
    }

    @Override // defpackage.jr8
    public final void c() {
        ir8 ir8Var = this.g;
        if (ir8Var != null) {
            int i = this.h;
            int i2 = ir8Var.d;
            ir8Var.d = i2 + 1;
            ir8Var.b(4, i2, i, null, null);
            this.g = null;
            this.h = 0;
        }
    }

    @Override // defpackage.kq6
    public final void d() {
        or8 or8Var = this.i;
        or8Var.N.remove(this);
        c();
        or8Var.l();
    }

    @Override // defpackage.kq6
    public final void e() {
        this.d = true;
        ir8 ir8Var = this.g;
        if (ir8Var != null) {
            ir8Var.a(this.h);
        }
    }

    @Override // defpackage.kq6
    public final void f(int i) {
        ir8 ir8Var = this.g;
        if (ir8Var != null) {
            ir8Var.c(this.h, i);
        } else {
            this.e = i;
            this.f = 0;
        }
    }

    @Override // defpackage.kq6
    public final void g() {
        h(0);
    }

    @Override // defpackage.kq6
    public final void h(int i) {
        this.d = false;
        ir8 ir8Var = this.g;
        if (ir8Var != null) {
            int i2 = this.h;
            Bundle bundle = new Bundle();
            bundle.putInt("unselectReason", i);
            int i3 = ir8Var.d;
            ir8Var.d = i3 + 1;
            ir8Var.b(6, i3, i2, null, bundle);
        }
    }

    @Override // defpackage.kq6
    public final void i(int i) {
        ir8 ir8Var = this.g;
        if (ir8Var != null) {
            ir8Var.d(this.h, i);
        } else {
            this.f += i;
        }
    }
}
