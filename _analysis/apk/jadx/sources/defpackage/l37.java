package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class l37 extends lwa {
    public final sp7 b;
    public final sp7 c;

    public l37(Object obj) {
        this.b = bw9.a(obj);
        this.c = bw9.a(obj);
    }

    @Override // defpackage.lwa
    public final Object a() {
        return this.b.getValue();
    }

    @Override // defpackage.lwa
    public final Object b() {
        return this.c.getValue();
    }

    @Override // defpackage.lwa
    public final void c(Object obj) {
        this.b.setValue(obj);
    }
}
