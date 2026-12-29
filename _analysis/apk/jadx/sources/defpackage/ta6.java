package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ta6 extends va6 {
    @Override // defpackage.va6
    public final void a(Object obj, long j) {
        ((c3) ((pb5) wcb.j(obj, j))).D = false;
    }

    @Override // defpackage.va6
    public final void b(long j, Object obj, Object obj2) {
        pb5 pb5VarD = (pb5) wcb.j(obj, j);
        pb5 pb5Var = (pb5) wcb.j(obj2, j);
        int size = pb5VarD.size();
        int size2 = pb5Var.size();
        if (size > 0 && size2 > 0) {
            if (!((c3) pb5VarD).D) {
                pb5VarD = pb5VarD.d(size2 + size);
            }
            pb5VarD.addAll(pb5Var);
        }
        if (size > 0) {
            pb5Var = pb5VarD;
        }
        wcb.q(j, obj, pb5Var);
    }

    @Override // defpackage.va6
    public final List c(Object obj, long j) {
        pb5 pb5Var = (pb5) wcb.j(obj, j);
        if (((c3) pb5Var).D) {
            return pb5Var;
        }
        int size = pb5Var.size();
        pb5 pb5VarD = pb5Var.d(size == 0 ? 10 : size << 1);
        wcb.q(j, obj, pb5VarD);
        return pb5VarD;
    }
}
