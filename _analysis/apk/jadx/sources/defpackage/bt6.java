package defpackage;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bt6 implements at6 {
    @Override // defpackage.at6
    public Collection a(x23 x23Var, vd4 vd4Var) {
        x23Var.getClass();
        return im3.D;
    }

    @Override // defpackage.at6
    public Collection b(p47 p47Var, ub7 ub7Var) {
        p47Var.getClass();
        return im3.D;
    }

    @Override // defpackage.at6
    public Set c() {
        Collection collectionA = a(x23.p, hk1.e0);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionA) {
            if (obj instanceof bq9) {
                p47 name = ((bq9) obj).getName();
                name.getClass();
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // defpackage.at6
    public Set d() {
        return null;
    }

    @Override // defpackage.at6
    public rw1 e(p47 p47Var, ub7 ub7Var) {
        p47Var.getClass();
        ub7Var.getClass();
        return null;
    }

    @Override // defpackage.at6
    public Collection f(p47 p47Var, ub7 ub7Var) {
        p47Var.getClass();
        return im3.D;
    }

    @Override // defpackage.at6
    public Set g() {
        Collection collectionA = a(x23.q, hk1.e0);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionA) {
            if (obj instanceof bq9) {
                p47 name = ((bq9) obj).getName();
                name.getClass();
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }
}
