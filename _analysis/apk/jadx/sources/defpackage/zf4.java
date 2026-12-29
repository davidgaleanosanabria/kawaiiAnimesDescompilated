package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zf4 implements ue2 {
    public final re2 D;

    public zf4(re2 re2Var) {
        this.D = re2Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zf4) {
            return this.D.equals(((zf4) obj).D);
        }
        return false;
    }

    public final int hashCode() {
        return this.D.hashCode() * 31;
    }
}
