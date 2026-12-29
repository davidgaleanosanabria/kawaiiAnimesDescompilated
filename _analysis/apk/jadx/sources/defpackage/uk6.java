package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class uk6 implements Iterator {
    public int D;
    public int E = -1;
    public yk6 F;
    public AtomicReferenceArray G;
    public wk6 H;
    public il6 I;
    public il6 J;
    public final /* synthetic */ jl6 K;
    public final /* synthetic */ byte L;

    public uk6(jl6 jl6Var, byte b) {
        this.L = b;
        this.K = jl6Var;
        this.D = jl6Var.F.length - 1;
        a();
    }

    public final void a() {
        this.I = null;
        if (e() || f()) {
            return;
        }
        while (true) {
            int i = this.D;
            if (i < 0) {
                return;
            }
            yk6[] yk6VarArr = this.K.F;
            this.D = i - 1;
            yk6 yk6Var = yk6VarArr[i];
            this.F = yk6Var;
            if (yk6Var.E != 0) {
                AtomicReferenceArray atomicReferenceArray = this.F.H;
                this.G = atomicReferenceArray;
                this.E = atomicReferenceArray.length() - 1;
                if (f()) {
                    return;
                }
            }
        }
    }

    public final boolean b(wk6 wk6Var) {
        yk6 yk6Var;
        jl6 jl6Var = this.K;
        try {
            Object key = wk6Var.getKey();
            sk6 sk6Var = wk6Var.getKey() == null ? null : sk6.D;
            if (sk6Var == null) {
                return false;
            }
            this.I = new il6(jl6Var, key, sk6Var);
            return true;
        } finally {
            this.F.e();
        }
    }

    public final Object c() {
        return d();
    }

    public final il6 d() {
        il6 il6Var = this.I;
        if (il6Var == null) {
            l24.f();
            return null;
        }
        this.J = il6Var;
        a();
        return this.J;
    }

    public final boolean e() {
        wk6 wk6Var = this.H;
        if (wk6Var == null) {
            return false;
        }
        while (true) {
            this.H = wk6Var.a();
            wk6 wk6Var2 = this.H;
            if (wk6Var2 == null) {
                return false;
            }
            if (b(wk6Var2)) {
                return true;
            }
            wk6Var = this.H;
        }
    }

    public final boolean f() {
        while (true) {
            int i = this.E;
            if (i < 0) {
                return false;
            }
            AtomicReferenceArray atomicReferenceArray = this.G;
            this.E = i - 1;
            wk6 wk6Var = (wk6) atomicReferenceArray.get(i);
            this.H = wk6Var;
            if (wk6Var != null && (b(wk6Var) || e())) {
                return true;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.I != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.L) {
            case 1:
                return d().D;
            case 2:
                return d().E;
            default:
                return c();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        i6c.y("no calls to next() since the last call to remove()", this.J != null);
        this.K.remove(this.J.D);
        this.J = null;
    }
}
