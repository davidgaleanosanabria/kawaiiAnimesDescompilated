package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class mt1 {
    public static final mt1 d = new mt1(false, false, false);
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public mt1(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mt1)) {
            return false;
        }
        mt1 mt1Var = (mt1) obj;
        return this.a == mt1Var.a && this.b == mt1Var.b && this.c == mt1Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + rz1.e(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChristmasEffects(decorations=");
        sb.append(this.a);
        sb.append(", animatedSnow=");
        sb.append(this.b);
        sb.append(", showBibleVerses=");
        return ll7.p(")", sb, this.c);
    }
}
