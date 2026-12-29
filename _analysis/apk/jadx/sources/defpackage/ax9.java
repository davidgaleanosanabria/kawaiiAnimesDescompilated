package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ax9 extends j81 {
    public final long a;

    public ax9(long j) {
        this.a = j;
    }

    @Override // defpackage.j81
    public final void a(float f, long j, cw cwVar) {
        cwVar.d(1.0f);
        long jB = this.a;
        if (f != 1.0f) {
            jB = k02.b(k02.c(jB) * f, jB);
        }
        cwVar.f(jB);
        if (cwVar.c != null) {
            cwVar.j(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ax9) {
            return f9b.a(this.a, ((ax9) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return dl4.n("SolidColor(value=", k02.h(this.a), ")");
    }
}
