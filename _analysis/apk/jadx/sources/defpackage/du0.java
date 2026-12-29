package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class du0 extends qm2 {
    public final int a;
    public final boolean b;
    public final boolean c;

    public du0(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qm2) {
            du0 du0Var = (du0) ((qm2) obj);
            if (this.a == du0Var.a && this.b == du0Var.b && this.c == du0Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a ^ 1000003) * 1000003) ^ (this.b ? 1231 : 1237)) * 1000003) ^ (this.c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProfilingTrigger{trigger=");
        sb.append(this.a);
        sb.append(", isHeapDumpCollectionEnabled=");
        sb.append(this.b);
        sb.append(", wasHeapDumpGenerated=");
        return ll7.p("}", sb, this.c);
    }
}
