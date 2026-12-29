package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class p33 implements ia0 {
    public static final /* synthetic */ kn5[] E = {new te8(p33.class, "annotations", "getAnnotations()Ljava/util/List;", 0)};
    public final se6 D;

    public p33(ue6 ue6Var, sd4 sd4Var) {
        ue6Var.getClass();
        this.D = new se6(ue6Var, sd4Var);
    }

    @Override // defpackage.ia0
    public final /* bridge */ boolean i(dc4 dc4Var) {
        return ol.J(this, dc4Var);
    }

    @Override // defpackage.ia0
    public boolean isEmpty() {
        E[0].getClass();
        return ((List) this.D.invoke()).isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        E[0].getClass();
        return ((List) this.D.invoke()).iterator();
    }

    @Override // defpackage.ia0
    public final /* bridge */ w90 m(dc4 dc4Var) {
        return ol.w(this, dc4Var);
    }
}
