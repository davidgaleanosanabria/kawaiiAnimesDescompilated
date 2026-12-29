package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ru8 {
    public final int a;
    public final int b;
    public final int c;
    public final float d;
    public final float e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final boolean j;

    public ru8(int i, int i2, int i3, float f, float f2, int i4, int i5, int i6, int i7, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        this.e = f2;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = i7;
        this.j = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ru8)) {
            return false;
        }
        ru8 ru8Var = (ru8) obj;
        return this.a == ru8Var.a && this.b == ru8Var.b && this.c == ru8Var.c && Float.compare(this.d, ru8Var.d) == 0 && Float.compare(this.e, ru8Var.e) == 0 && this.f == ru8Var.f && this.g == ru8Var.g && this.h == ru8Var.h && this.i == ru8Var.i && this.j == ru8Var.j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.j) + rz1.d(this.i, rz1.d(this.h, rz1.d(this.g, rz1.d(this.f, rz1.c(this.e, rz1.c(this.d, rz1.d(this.c, rz1.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "RequestPolicy(maxDuration=" + this.a + ", retryMaxInterval=" + this.b + ", retryWaitBase=" + this.c + ", retryJitterPct=" + this.d + ", retryScalingFactor=" + this.e + ", connectTimeout=" + this.f + ", readTimeout=" + this.g + ", writeTimeout=" + this.h + ", overallTimeout=" + this.i + ", shouldStoreLocally=" + this.j + ')';
    }
}
