package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nnb {
    public final Object a;
    public final fnb b;
    public int c;
    public boolean d;

    public nnb(Object obj) {
        fnb fnbVar = new fnb((byte) 0);
        this.a = obj;
        this.b = fnbVar;
        this.c = 0;
        this.d = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nnb) {
            nnb nnbVar = (nnb) obj;
            if (vc5.c(this.a, nnbVar.a) && this.b == nnbVar.b && this.c == nnbVar.c && this.d == nnbVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        return Boolean.hashCode(this.d) + rz1.d(this.c, (this.b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31)) * 31, 31);
    }

    public final String toString() {
        return "Entry(key=" + this.a + ", store=" + this.b + ", refCount=" + this.c + ", isDisposable=" + this.d + ")";
    }
}
