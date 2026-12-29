package defpackage;

import android.view.WindowInsetsAnimation;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ltb extends mtb {
    public final WindowInsetsAnimation e;

    public ltb(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    @Override // defpackage.mtb
    public final float a() {
        return this.e.getAlpha();
    }

    @Override // defpackage.mtb
    public final long b() {
        return this.e.getDurationMillis();
    }

    @Override // defpackage.mtb
    public final float c() {
        return this.e.getInterpolatedFraction();
    }

    @Override // defpackage.mtb
    public final int d() {
        return this.e.getTypeMask();
    }

    @Override // defpackage.mtb
    public final void e(float f) {
        this.e.setFraction(f);
    }
}
