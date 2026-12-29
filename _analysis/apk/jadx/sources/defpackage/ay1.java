package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ay1 implements Closeable {
    public final wl0 D;
    public final Object E;
    public final vd4 F;
    public sd4 G;

    public ay1(wl0 wl0Var, Object obj, vd4 vd4Var) {
        wl0Var.getClass();
        obj.getClass();
        this.D = wl0Var;
        this.E = obj;
        this.F = vd4Var;
        this.G = new zx1((byte) 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.G.invoke();
    }
}
