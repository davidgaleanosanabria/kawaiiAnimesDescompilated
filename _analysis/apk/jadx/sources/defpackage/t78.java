package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class t78 extends kl7 {
    public final Object D;

    public t78(Object obj) {
        this.D = obj;
    }

    @Override // defpackage.kl7
    public final Object a() {
        return this.D;
    }

    @Override // defpackage.kl7
    public final boolean b() {
        return true;
    }

    @Override // defpackage.kl7
    public final Object c() {
        return this.D;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t78) {
            return this.D.equals(((t78) obj).D);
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
