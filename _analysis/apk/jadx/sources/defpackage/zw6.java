package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface zw6 {
    default zw6 C(zw6 zw6Var) {
        return zw6Var == ww6.D ? this : new t12(this, zw6Var);
    }

    Object f(Object obj, ge4 ge4Var);

    boolean h(vd4 vd4Var);
}
