package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class de6 {
    public final zq7 a;
    public final ArrayList b;

    public de6(zq7 zq7Var, ArrayList arrayList) {
        this.a = zq7Var;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof de6)) {
            return false;
        }
        de6 de6Var = (de6) obj;
        return this.a.equals(de6Var.a) && this.b.equals(de6Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.D.hashCode() * 31);
    }

    public final String toString() {
        return "LocalProfileFrame(file=" + this.a + ", effects=" + this.b + ")";
    }
}
