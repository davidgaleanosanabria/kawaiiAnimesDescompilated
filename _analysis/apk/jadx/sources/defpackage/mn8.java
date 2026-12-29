package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class mn8 implements or9 {
    public final ir9 D;

    public mn8(ir9 ir9Var) {
        this.D = ir9Var;
    }

    @Override // defpackage.or9
    public final Object a(mj2 mj2Var) {
        return this.D;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof mn8) && this.D.equals(((mn8) obj).D);
        }
        return true;
    }

    public final int hashCode() {
        return this.D.hashCode();
    }

    public final String toString() {
        return "RealSizeResolver(size=" + this.D + ")";
    }
}
