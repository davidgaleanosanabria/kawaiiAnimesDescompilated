package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s3 {
    public t3[] D;
    public int E;
    public int F;
    public v7a G;

    public final t3 e() {
        t3 t3VarF;
        v7a v7aVar;
        synchronized (this) {
            t3[] t3VarArrG = this.D;
            if (t3VarArrG == null) {
                t3VarArrG = g();
                this.D = t3VarArrG;
            } else if (this.E >= t3VarArrG.length) {
                Object[] objArrCopyOf = Arrays.copyOf(t3VarArrG, t3VarArrG.length << 1);
                this.D = (t3[]) objArrCopyOf;
                t3VarArrG = (t3[]) objArrCopyOf;
            }
            int i = this.F;
            do {
                t3VarF = t3VarArrG[i];
                if (t3VarF == null) {
                    t3VarF = f();
                    t3VarArrG[i] = t3VarF;
                }
                i++;
                if (i >= t3VarArrG.length) {
                    i = 0;
                }
            } while (!t3VarF.a(this));
            this.F = i;
            this.E++;
            v7aVar = this.G;
        }
        if (v7aVar != null) {
            v7aVar.w(1);
        }
        return t3VarF;
    }

    public t3 f() {
        return new c1a();
    }

    public t3[] g() {
        return new c1a[2];
    }

    public final void h(t3 t3Var) {
        v7a v7aVar;
        int i;
        mj2[] mj2VarArrB;
        synchronized (this) {
            int i2 = this.E - 1;
            this.E = i2;
            v7aVar = this.G;
            if (i2 == 0) {
                this.F = 0;
            }
            t3Var.getClass();
            mj2VarArrB = t3Var.b(this);
        }
        for (mj2 mj2Var : mj2VarArrB) {
            if (mj2Var != null) {
                mj2Var.resumeWith(oab.a);
            }
        }
        if (v7aVar != null) {
            v7aVar.w(-1);
        }
    }

    public final v7a i() {
        v7a v7aVar;
        synchronized (this) {
            v7aVar = this.G;
            if (v7aVar == null) {
                int i = this.E;
                v7aVar = new v7a(1, Integer.MAX_VALUE, r81.E);
                v7aVar.d(Integer.valueOf(i));
                this.G = v7aVar;
            }
        }
        return v7aVar;
    }
}
