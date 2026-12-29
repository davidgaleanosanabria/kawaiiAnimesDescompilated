package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class i84 implements q19, h84 {
    public static final i84 a = new i84();

    @Override // defpackage.q19
    public final zw6 b(zw6 zw6Var, float f, boolean z) {
        if (f <= 0.0d) {
            k75.a("invalid weight; must be greater than zero");
        }
        if (f > Float.MAX_VALUE) {
            f = Float.MAX_VALUE;
        }
        return zw6Var.C(new wz5(f, true));
    }
}
