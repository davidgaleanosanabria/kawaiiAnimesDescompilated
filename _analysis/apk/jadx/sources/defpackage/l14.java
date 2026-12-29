package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class l14 implements ia0 {
    public final ia0 D;
    public final k7b E;

    public l14(ia0 ia0Var, k7b k7bVar) {
        this.D = ia0Var;
        this.E = k7bVar;
    }

    @Override // defpackage.ia0
    public final boolean i(dc4 dc4Var) {
        dc4Var.getClass();
        if (((Boolean) this.E.invoke(dc4Var)).booleanValue()) {
            return this.D.i(dc4Var);
        }
        return false;
    }

    @Override // defpackage.ia0
    public final boolean isEmpty() {
        ia0 ia0Var = this.D;
        if ((ia0Var instanceof Collection) && ((Collection) ia0Var).isEmpty()) {
            return false;
        }
        Iterator it = ia0Var.iterator();
        while (it.hasNext()) {
            dc4 dc4VarE = ((w90) it.next()).e();
            if (dc4VarE != null && ((Boolean) this.E.invoke(dc4VarE)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.D) {
            dc4 dc4VarE = ((w90) obj).e();
            if (dc4VarE != null && ((Boolean) this.E.invoke(dc4VarE)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList.iterator();
    }

    @Override // defpackage.ia0
    public final w90 m(dc4 dc4Var) {
        dc4Var.getClass();
        if (((Boolean) this.E.invoke(dc4Var)).booleanValue()) {
            return this.D.m(dc4Var);
        }
        return null;
    }
}
