package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class iu8 implements Closeable {
    public final kx4 D;
    public final up1 E;
    public final qx4 F;
    public final CharSequence G;
    public final String H;

    public iu8(qx4 qx4Var, CharSequence charSequence, String str, kx4 kx4Var, up1 up1Var) {
        qx4Var.getClass();
        charSequence.getClass();
        str.getClass();
        up1Var.getClass();
        this.D = kx4Var;
        this.E = up1Var;
        this.F = qx4Var;
        this.G = charSequence;
        this.H = str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.E.e();
        this.D.e();
    }
}
