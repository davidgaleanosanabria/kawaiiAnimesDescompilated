package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class w41 extends l88 {
    public static final w41 c = new w41(a51.a);

    @Override // defpackage.h0
    public final int d(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        return zArr.length;
    }

    @Override // defpackage.d02, defpackage.h0
    public final void g(ie2 ie2Var, int i, Object obj) {
        t41 t41Var = (t41) obj;
        t41Var.getClass();
        boolean zDecodeBooleanElement = ie2Var.decodeBooleanElement(this.b, i);
        t41Var.b(t41Var.d() + 1);
        boolean[] zArr = t41Var.a;
        int i2 = t41Var.b;
        t41Var.b = i2 + 1;
        zArr[i2] = zDecodeBooleanElement;
    }
}
