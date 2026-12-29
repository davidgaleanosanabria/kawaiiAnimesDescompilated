package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public interface w72 {
    default Object a(Class cls) {
        return r(vj8.a(cls));
    }

    default Set b(vj8 vj8Var) {
        return (Set) f(vj8Var).get();
    }

    default gi8 d(Class cls) {
        return q(vj8.a(cls));
    }

    gi8 f(vj8 vj8Var);

    ml7 n(vj8 vj8Var);

    gi8 q(vj8 vj8Var);

    default Object r(vj8 vj8Var) {
        gi8 gi8VarQ = q(vj8Var);
        if (gi8VarQ == null) {
            return null;
        }
        return gi8VarQ.get();
    }
}
