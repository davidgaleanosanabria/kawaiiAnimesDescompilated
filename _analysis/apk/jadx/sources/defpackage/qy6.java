package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qy6 {
    /* JADX INFO: renamed from: value-yDoVZcs, reason: not valid java name */
    public static final <T> r14 m327valueyDoVZcs(int i, ae2 ae2Var, int i2) {
        py6 motionScheme = km6.a.getMotionScheme(ae2Var, 6);
        if (i == 0) {
            return motionScheme.f();
        }
        if (i == 1) {
            return motionScheme.c();
        }
        if (i == 2) {
            return motionScheme.e();
        }
        if (i == 3) {
            return motionScheme.d();
        }
        if (i == 4) {
            return motionScheme.b();
        }
        return i == 5 ? motionScheme.a() : motionScheme.f();
    }
}
