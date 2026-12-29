package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class p2a implements f81 {
    public final sd4 b;
    public final boolean c;
    public final ny5 d;
    public final boolean e;
    public final f81 f;

    public p2a(sd4 sd4Var, boolean z, ny5 ny5Var, boolean z2, f81 f81Var) {
        this.b = sd4Var;
        this.c = z;
        this.d = ny5Var;
        this.e = z2;
        this.f = f81Var;
    }

    @Override // defpackage.f81
    public final float a(float f, float f2, float f3) {
        float fIntValue = ((Number) this.b.invoke()).intValue();
        boolean z = false;
        boolean z2 = this.d == ny5.E;
        if (!this.e && z2) {
            z = true;
        }
        if (this.c == z) {
            f -= fIntValue;
        }
        return this.f.a(f, f2, f3 - fIntValue);
    }
}
