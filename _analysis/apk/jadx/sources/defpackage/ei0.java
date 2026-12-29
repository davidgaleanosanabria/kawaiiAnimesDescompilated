package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface ei0 {
    void A(int i, Object obj);

    Object C();

    default void G(Object obj, ge4 ge4Var) {
        ge4Var.invoke(C(), obj);
    }

    void j(int i, Object obj);

    void k(Object obj);

    default void l() {
        Object objC = C();
        ed2 ed2Var = objC instanceof ed2 ? (ed2) objC : null;
        if (ed2Var != null) {
            ed2Var.c();
        }
    }

    void p(int i, int i2, int i3);

    void q(int i, int i2);

    void v();

    default void B() {
    }
}
