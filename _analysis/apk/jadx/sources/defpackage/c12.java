package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class c12 implements gka {
    public final long a;

    public c12(long j) {
        this.a = j;
        if (j != 16) {
            return;
        }
        n75.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // defpackage.gka
    public final float a() {
        return k02.c(this.a);
    }

    @Override // defpackage.gka
    public final long b() {
        return this.a;
    }

    @Override // defpackage.gka
    public final j81 c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof c12) && f9b.a(this.a, ((c12) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return dl4.n("ColorStyle(value=", k02.h(this.a), ")");
    }
}
