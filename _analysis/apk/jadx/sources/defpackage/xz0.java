package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xz0 implements pq2 {
    public final boolean D;
    public final ArrayList E = new ArrayList(1);
    public int F;
    public tq2 G;

    public xz0(boolean z) {
        this.D = z;
    }

    public final void a(int i) {
        tq2 tq2Var = this.G;
        String str = iib.a;
        for (int i2 = 0; i2 < this.F; i2++) {
            ((dva) this.E.get(i2)).a(this, tq2Var, this.D, i);
        }
    }

    public final void b() {
        tq2 tq2Var = this.G;
        String str = iib.a;
        for (int i = 0; i < this.F; i++) {
            ((dva) this.E.get(i)).d(this, tq2Var, this.D);
        }
        this.G = null;
    }

    public final void d(tq2 tq2Var) {
        for (int i = 0; i < this.F; i++) {
            ((dva) this.E.get(i)).f(this, tq2Var);
        }
    }

    public final void f(tq2 tq2Var) {
        this.G = tq2Var;
        for (int i = 0; i < this.F; i++) {
            ((dva) this.E.get(i)).b(this, tq2Var, this.D);
        }
    }

    @Override // defpackage.pq2
    public final void i(dva dvaVar) {
        dvaVar.getClass();
        ArrayList arrayList = this.E;
        if (arrayList.contains(dvaVar)) {
            return;
        }
        arrayList.add(dvaVar);
        this.F++;
    }
}
