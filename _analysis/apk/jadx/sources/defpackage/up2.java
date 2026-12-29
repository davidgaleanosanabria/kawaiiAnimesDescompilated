package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class up2 {
    public final vj8 a;
    public final boolean b;

    public up2(vj8 vj8Var, boolean z) {
        this.a = vj8Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof up2) {
            up2 up2Var = (up2) obj;
            if (up2Var.a.equals(this.a) && up2Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
