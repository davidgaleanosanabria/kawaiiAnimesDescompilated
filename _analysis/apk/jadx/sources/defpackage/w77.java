package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class w77 {
    public final int a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;

    public w77(int i, float f, float f2, float f3, long j) {
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w77.class == obj.getClass()) {
            w77 w77Var = (w77) obj;
            return this.c == w77Var.c && this.d == w77Var.d && this.b == w77Var.b && this.a == w77Var.a && this.e == w77Var.e;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + rz1.d(this.a, rz1.c(this.b, rz1.c(this.d, Float.hashCode(this.c) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "NavigationEvent(touchX=" + this.c + ", touchY=" + this.d + ", progress=" + this.b + ", swipeEdge=" + this.a + ", frameTimeMillis=" + this.e + ')';
    }
}
