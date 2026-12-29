package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class iy2 extends am7 {
    public final ti2 a;
    public final long b;
    public final /* synthetic */ Object c;

    public iy2(ti2 ti2Var, Object obj) {
        this.c = obj;
        if (ti2Var == null) {
            ti2 ti2Var2 = pi2.a;
            ti2Var = pi2.b;
        }
        this.a = ti2Var;
        this.b = ((byte[]) obj).length;
    }

    @Override // defpackage.em7
    public final Long a() {
        return Long.valueOf(this.b);
    }

    @Override // defpackage.em7
    public final ti2 b() {
        return this.a;
    }

    @Override // defpackage.am7
    public final byte[] e() {
        return (byte[]) this.c;
    }
}
