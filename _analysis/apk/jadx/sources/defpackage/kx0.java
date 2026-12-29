package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kx0 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;
    public final long e;

    public kx0(w77 w77Var) {
        w77Var.getClass();
        float f = w77Var.c;
        float f2 = w77Var.d;
        float f3 = w77Var.b;
        int i = w77Var.a;
        long j = w77Var.e;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = i;
        this.e = j;
    }

    public final String toString() {
        return "BackEventCompat(touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + ", frameTimeMillis=" + this.e + ')';
    }
}
