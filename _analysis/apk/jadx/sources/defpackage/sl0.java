package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class sl0 implements jw9 {
    public final int D;
    public final long E;
    public final byte F;

    /* JADX WARN: Multi-variable type inference failed */
    public sl0(int i, long j, int i2) {
        this.D = i;
        this.E = j;
        this.F = i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AtomSizeTooSmall{type=");
        sb.append(iib.Z(this.D));
        sb.append(", size=");
        sb.append(this.E);
        sb.append(", minHeaderSize=");
        return rz1.l(sb, this.F, "}");
    }
}
