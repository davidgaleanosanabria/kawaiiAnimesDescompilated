package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class q6a extends IllegalStateException {
    public final byte D;
    public final int E;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public q6a(int i, int i2) {
        String strH;
        if (i == 0) {
            strH = dl4.h(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            strH = dl4.h(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            strH = dl4.h(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            strH = dl4.h(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                nb9.p();
                throw null;
            }
            strH = dl4.h(i2, "Player stuck suppressed for ", " ms");
        }
        super(strH);
        this.D = i;
        this.E = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q6a.class != obj.getClass()) {
            return false;
        }
        q6a q6aVar = (q6a) obj;
        return this.D == q6aVar.D && this.E == q6aVar.E;
    }

    public final int hashCode() {
        return ((527 + this.D) * 31) + this.E;
    }
}
