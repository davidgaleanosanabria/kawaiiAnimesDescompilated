package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class s51 implements r51 {
    public final op7 b;
    public final op7 c;
    public final op7 d;

    public s51(float f, float f2, float f3) {
        this.b = new op7(f);
        this.c = new op7(f3);
        this.d = new op7(f2);
    }

    public final float a() {
        op7 op7Var = this.b;
        if (op7Var.g() == 0.0f) {
            return 0.0f;
        }
        return this.d.g() / op7Var.g();
    }
}
