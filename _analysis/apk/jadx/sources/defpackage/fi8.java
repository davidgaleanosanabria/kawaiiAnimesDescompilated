package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fi8 {
    public final cf2 a;
    public final boolean b;
    public final uv9 c;
    public final sp7 d;
    public final vd4 e;
    public final boolean f;
    public final Object g;
    public boolean h = true;

    public fi8(cf2 cf2Var, Object obj, boolean z, uv9 uv9Var, sp7 sp7Var, vd4 vd4Var, boolean z2) {
        this.a = cf2Var;
        this.b = z;
        this.c = uv9Var;
        this.d = sp7Var;
        this.e = vd4Var;
        this.f = z2;
        this.g = obj;
    }

    public final Object a() {
        if (this.b) {
            return null;
        }
        sp7 sp7Var = this.d;
        if (sp7Var != null) {
            return sp7Var.getValue();
        }
        Object obj = this.g;
        if (obj != null) {
            return obj;
        }
        throw rz1.g("Unexpected form of a provided value");
    }
}
