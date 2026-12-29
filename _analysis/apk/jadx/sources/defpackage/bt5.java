package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class bt5 {
    public int a;
    public kg2 b;
    public final ArrayList c = new ArrayList(0);
    public bt5 d;
    public bt5 e;
    public ws5 f;
    public final ArrayList g;

    public bt5(int i) {
        this.a = i;
        gv6.a.getClass();
        List listA = fv6.a();
        ArrayList arrayList = new ArrayList(f02.a0(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((ck5) ((gv6) it.next())).getClass();
            arrayList.add(new jl5());
        }
        this.g = arrayList;
    }

    public final kg2 a() {
        kg2 kg2Var = this.b;
        if (kg2Var != null) {
            return kg2Var;
        }
        vc5.b0("classifier");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!bt5.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        bt5 bt5Var = (bt5) obj;
        return this.a == bt5Var.a && a().equals(bt5Var.a()) && vc5.c(this.c, bt5Var.c) && vc5.c(this.e, bt5Var.e) && vc5.c(this.d, bt5Var.d) && vc5.c(this.f, bt5Var.f) && vc5.c(this.g, bt5Var.g);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((a().hashCode() + (this.a * 31)) * 31);
    }
}
