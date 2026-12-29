package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class f7b implements wj8 {
    public final String a;

    public f7b(ql5 ql5Var) {
        ql5Var.getClass();
        this.a = rl5.a(ql5Var);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return obj != null && f7b.class == obj.getClass() && this.a.equals(((f7b) obj).a);
        }
        return true;
    }

    @Override // defpackage.wj8
    public final String getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
