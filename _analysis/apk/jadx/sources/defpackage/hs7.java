package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hs7 implements os8 {
    public final Set D;
    public final m37 E = new m37(0, new ps8[16]);

    public hs7(Set set) {
        this.D = set;
    }

    @Override // defpackage.os8
    public final void f() {
        m37 m37Var = this.E;
        Object[] objArr = m37Var.D;
        int i = m37Var.F;
        for (int i2 = 0; i2 < i; i2++) {
            os8 os8VarA = ((ps8) objArr[i2]).a();
            this.D.remove(os8VarA);
            os8VarA.f();
        }
    }

    @Override // defpackage.os8
    public final void a() {
    }

    @Override // defpackage.os8
    public final void c() {
    }
}
