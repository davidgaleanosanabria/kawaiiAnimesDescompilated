package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface ti6 {
    my5 a(my5 my5Var);

    default long c(my5 my5Var, my5 my5Var2) {
        my5 my5VarA = a(my5Var);
        my5 my5VarA2 = a(my5Var2);
        if (my5VarA instanceof pi6) {
            return ((pi6) my5VarA).V(my5VarA2, 0L, true);
        }
        return my5VarA2 instanceof pi6 ? ((pi6) my5VarA2).V(my5VarA, 0L, true) ^ (-9223372034707292160L) : my5VarA.V(my5VarA, 0L, true);
    }
}
