package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public enum z88 {
    I("Boolean"),
    J("Char"),
    K("Byte"),
    L("Short"),
    M("Int"),
    N("Float"),
    O("Long"),
    P("Double");

    public final p47 D;
    public final p47 E;
    public final yz5 F;
    public final yz5 G;
    public static final Set H = oj0.I0(new z88[]{J, K, L, M, N, O, P});

    z88(String str) {
        this.D = p47.e(str);
        this.E = p47.e(str.concat("Array"));
        y88 y88Var = new y88(this, (byte) 0);
        e66 e66Var = e66.E;
        this.F = hib.D(e66Var, y88Var);
        this.G = hib.D(e66Var, new y88(this, (byte) 1));
    }
}
