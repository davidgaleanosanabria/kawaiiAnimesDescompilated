package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class c46 {
    public final vd4 a;
    public ym0 c;
    public int f;
    public final b68 b = new b68((byte) 0);
    public int d = -1;
    public int e = -1;

    public c46(vd4 vd4Var) {
        this.a = vd4Var;
    }

    public final b46 a(int i, long j, boolean z, vd4 vd4Var) {
        ym0 ym0Var = this.c;
        if (ym0Var == null) {
            return qi3.a;
        }
        c68 c68Var = (c68) ym0Var.G;
        boolean z2 = c68Var instanceof uy;
        a68 a68Var = new a68(ym0Var, i, this.b, vd4Var);
        a68Var.d = new xg2(j);
        if (!z2) {
            c68Var.a(a68Var);
        } else if (z) {
            uy uyVar = (uy) c68Var;
            uyVar.E.add(new f98(1, a68Var));
            if (!uyVar.F) {
                uyVar.F = true;
                uyVar.D.post(uyVar);
            }
        } else {
            uy uyVar2 = (uy) c68Var;
            uyVar2.E.add(new f98(0, a68Var));
            if (!uyVar2.F) {
                uyVar2.F = true;
                uyVar2.D.post(uyVar2);
            }
        }
        i6c.V(i, "compose:lazy:schedule_prefetch:index");
        return a68Var;
    }
}
