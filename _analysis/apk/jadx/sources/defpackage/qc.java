package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qc extends dc {
    public final int e;
    public final int f;
    public final pc g;

    public qc(int i, int i2, pc pcVar) {
        this.e = i;
        this.f = i2;
        this.g = pcVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qc)) {
            return false;
        }
        qc qcVar = (qc) obj;
        return qcVar.e == this.e && qcVar.x0() == x0() && qcVar.g == this.g;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.e), Integer.valueOf(this.f), this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AES-CMAC Parameters (variant: ");
        sb.append(this.g);
        sb.append(", ");
        sb.append(this.f);
        sb.append("-byte tags, and ");
        return rz1.l(sb, this.e, "-byte key)");
    }

    public final int x0() {
        pc pcVar = pc.I;
        int i = this.f;
        pc pcVar2 = this.g;
        if (pcVar2 == pcVar) {
            return i;
        }
        if (pcVar2 == pc.F || pcVar2 == pc.G || pcVar2 == pc.H) {
            return i + 5;
        }
        fi3.n("Unknown variant");
        return 0;
    }
}
