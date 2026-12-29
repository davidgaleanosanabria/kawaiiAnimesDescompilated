package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ov1 {
    public final q47 a;
    public final kf8 b;
    public final t31 c;
    public final mx9 d;

    public ov1(q47 q47Var, kf8 kf8Var, t31 t31Var, mx9 mx9Var) {
        q47Var.getClass();
        kf8Var.getClass();
        mx9Var.getClass();
        this.a = q47Var;
        this.b = kf8Var;
        this.c = t31Var;
        this.d = mx9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ov1)) {
            return false;
        }
        ov1 ov1Var = (ov1) obj;
        return vc5.c(this.a, ov1Var.a) && vc5.c(this.b, ov1Var.b) && this.c.equals(ov1Var.c) && vc5.c(this.d, ov1Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ClassData(nameResolver=" + this.a + ", classProto=" + this.b + ", metadataVersion=" + this.c + ", sourceElement=" + this.d + ')';
    }
}
