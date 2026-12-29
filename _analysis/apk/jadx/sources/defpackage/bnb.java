package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface bnb {
    default ymb a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default ymb b(Class cls, q17 q17Var) {
        return a(cls);
    }

    default ymb c(ql5 ql5Var, q17 q17Var) {
        ql5Var.getClass();
        return b(d3b.u(ql5Var), q17Var);
    }
}
