package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qk3 {
    public final sd4 a;
    public long b;
    public long c;

    public qk3(sd4 sd4Var) {
        this.a = sd4Var;
    }

    public final void a(int i) {
        this.b = ((Number) this.a.invoke()).longValue();
        if (i < 0) {
            i = 0;
        }
        this.c = ((long) i) * 1000;
    }
}
