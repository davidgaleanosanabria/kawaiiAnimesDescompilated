package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class bta {
    public static final i95 e = m61.x(new am9(12), new lha(26));
    public float a;
    public final op7 b;
    public sd4 c = new gh3(29);
    public final op7 d;

    public bta(float f, float f2, float f3) {
        this.a = f;
        this.b = new op7(f3);
        this.d = new op7(f2);
    }

    public final float a() {
        if (this.a == 0.0f) {
            return 0.0f;
        }
        return this.d.g() / this.a;
    }

    public final void b(float f) {
        this.b.i(f);
    }

    public final void c(float f) {
        this.d.i(uc5.j(f, this.a, 0.0f));
    }
}
