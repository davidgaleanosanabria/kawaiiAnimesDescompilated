package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v74 {
    public final u74 a;
    public final int b;
    public final int c;
    public final vd4 d;
    public final vd4 e;

    public v74(u74 u74Var, int i, int i2, vd4 vd4Var, vd4 vd4Var2) {
        this.a = u74Var;
        this.b = i;
        this.c = i2;
        this.d = vd4Var;
        this.e = vd4Var2;
    }

    public final void a(x74 x74Var, ArrayList arrayList) {
        vd4 vd4Var = this.d;
        ge4 ge4Var = vd4Var != null ? (ge4) vd4Var.invoke(x74Var) : null;
        vd4 vd4Var2 = this.e;
        ge4 ge4Var2 = vd4Var2 != null ? (ge4) vd4Var2.invoke(x74Var) : null;
        int iOrdinal = this.a.ordinal();
        if (iOrdinal == 2) {
            if (ge4Var != null) {
                arrayList.add(ge4Var);
            }
        } else if (iOrdinal == 3) {
            if (ge4Var != null) {
                arrayList.add(ge4Var);
            }
            if (ge4Var2 != null) {
                arrayList.add(ge4Var2);
            }
        }
    }
}
