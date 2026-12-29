package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class sa6 extends ua6 {
    @Override // defpackage.ua6
    public final void a(Object obj, long j) {
        d3 d3Var = (d3) ((qb5) xcb.h(obj, j));
        if (d3Var.D) {
            d3Var.D = false;
        }
    }

    @Override // defpackage.ua6
    public final void b(long j, Object obj, Object obj2) {
        qb5 qb5VarD = (qb5) xcb.h(obj, j);
        qb5 qb5Var = (qb5) xcb.h(obj2, j);
        int size = qb5VarD.size();
        int size2 = qb5Var.size();
        if (size > 0 && size2 > 0) {
            if (!((d3) qb5VarD).D) {
                qb5VarD = qb5VarD.d(size2 + size);
            }
            qb5VarD.addAll(qb5Var);
        }
        if (size > 0) {
            qb5Var = qb5VarD;
        }
        xcb.o(j, obj, qb5Var);
    }

    @Override // defpackage.ua6
    public final List c(Object obj, long j) {
        qb5 qb5Var = (qb5) xcb.h(obj, j);
        if (((d3) qb5Var).D) {
            return qb5Var;
        }
        int size = qb5Var.size();
        qb5 qb5VarD = qb5Var.d(size == 0 ? 10 : size << 1);
        xcb.o(j, obj, qb5VarD);
        return qb5VarD;
    }
}
