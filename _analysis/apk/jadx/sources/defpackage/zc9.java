package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zc9 {
    public final ev8 a;
    public final int b;

    public zc9(int i, ev8 ev8Var) {
        this.a = ev8Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zc9)) {
            return false;
        }
        zc9 zc9Var = (zc9) obj;
        return this.a == zc9Var.a && this.b == zc9Var.b;
    }

    public final int hashCode() {
        return ((Integer.hashCode(this.b) + (this.a.hashCode() * 31)) * 31) + 1;
    }

    public final String toString() {
        return "AnchorInfo(direction=" + this.a + ", offset=" + this.b + ", selectableId=1)";
    }
}
