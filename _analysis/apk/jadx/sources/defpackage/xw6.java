package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface xw6 extends zw6 {
    @Override // defpackage.zw6
    default Object f(Object obj, ge4 ge4Var) {
        return ge4Var.invoke(obj, this);
    }

    @Override // defpackage.zw6
    default boolean h(vd4 vd4Var) {
        return ((Boolean) vd4Var.invoke(this)).booleanValue();
    }
}
