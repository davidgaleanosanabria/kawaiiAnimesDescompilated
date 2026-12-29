package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class r19 implements q19 {
    public static final r19 a = new r19();

    @Override // defpackage.q19
    public final zw6 b(zw6 zw6Var, float f, boolean z) {
        if (f <= 0.0d) {
            k75.a("invalid weight; must be greater than zero");
        }
        if (f > Float.MAX_VALUE) {
            f = Float.MAX_VALUE;
        }
        return zw6Var.C(new wz5(f, z));
    }
}
