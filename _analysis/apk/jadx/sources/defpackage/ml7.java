package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ml7 implements gi8 {
    public static final rj6 c = new rj6(14);
    public static final e82 d = new e82(6);
    public wy2 a;
    public volatile gi8 b;

    public ml7(rj6 rj6Var, gi8 gi8Var) {
        this.a = rj6Var;
        this.b = gi8Var;
    }

    public final void a(wy2 wy2Var) {
        gi8 gi8Var;
        gi8 gi8Var2;
        gi8 gi8Var3 = this.b;
        e82 e82Var = d;
        if (gi8Var3 != e82Var) {
            wy2Var.d(gi8Var3);
            return;
        }
        synchronized (this) {
            gi8Var = this.b;
            if (gi8Var != e82Var) {
                gi8Var2 = gi8Var;
            } else {
                this.a = new zp((Object) this.a, (Object) wy2Var, (byte) 9);
                gi8Var2 = null;
            }
        }
        if (gi8Var2 != null) {
            wy2Var.d(gi8Var);
        }
    }

    @Override // defpackage.gi8
    public final Object get() {
        return this.b.get();
    }
}
