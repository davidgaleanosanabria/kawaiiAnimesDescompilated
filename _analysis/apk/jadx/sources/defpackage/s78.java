package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class s78 extends jl7 {
    public final Object D;

    public s78(Object obj) {
        this.D = obj;
    }

    @Override // defpackage.jl7
    public final Object a() {
        return this.D;
    }

    @Override // defpackage.jl7
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s78) {
            return this.D.equals(((s78) obj).D);
        }
        return false;
    }

    public final int hashCode() {
        return this.D.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.D + ")";
    }
}
