package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface pkb {
    boolean a();

    long e(l60 l60Var, l60 l60Var2, l60 l60Var3);

    l60 g(long j, l60 l60Var, l60 l60Var2, l60 l60Var3);

    l60 s(long j, l60 l60Var, l60 l60Var2, l60 l60Var3);

    default l60 u(l60 l60Var, l60 l60Var2, l60 l60Var3) {
        return g(e(l60Var, l60Var2, l60Var3), l60Var, l60Var2, l60Var3);
    }
}
