package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t34 {
    public final /* synthetic */ byte a;
    public final int b;
    public final int c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t34(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (byte) 1);
        this.a = (byte) 1;
    }

    public static s34 a(t34 t34Var, kb5[] kb5VarArr) {
        return new s34(t34Var.b + t34Var.c, kb5VarArr);
    }

    public static q34 b(t34 t34Var) {
        return new q34(t34Var.b + t34Var.c, 1, (byte) 0);
    }

    public static q34 c() {
        return new q34(0, 1, (byte) 0);
    }

    public void d(lv1 lv1Var, ei0 ei0Var, mt9 mt9Var, gs8 gs8Var, tk7 tk7Var) {
        mt9Var.a(lv1Var.i(0));
    }

    public sf4 e(lv1 lv1Var) {
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                String strM = pq8.a.b(getClass()).m();
                return strM == null ? "" : strM;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ t34(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }
}
