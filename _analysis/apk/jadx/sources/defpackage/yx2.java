package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yx2 extends ey2 implements Comparable {
    public final int H;
    public final int I;

    public yx2(int i, tta ttaVar, int i2, by2 by2Var, int i3) {
        int i4;
        super(i, ttaVar, i2);
        this.H = n01.n(i3, by2Var.C) ? 1 : 0;
        wb4 wb4Var = this.G;
        int i5 = wb4Var.w;
        int i6 = -1;
        if (i5 != -1 && (i4 = wb4Var.x) != -1) {
            i6 = i5 * i4;
        }
        this.I = i6;
    }

    @Override // defpackage.ey2
    public final int a() {
        return this.H;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.I, ((yx2) obj).I);
    }
}
