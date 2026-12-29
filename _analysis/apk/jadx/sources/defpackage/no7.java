package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class no7 implements Serializable {
    public final Object D;
    public final Object E;

    public no7(Object obj, Object obj2) {
        this.D = obj;
        this.E = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof no7)) {
            return false;
        }
        no7 no7Var = (no7) obj;
        return vc5.c(this.D, no7Var.D) && vc5.c(this.E, no7Var.E);
    }

    public final int hashCode() {
        Object obj = this.D;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.E;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.D + ", " + this.E + ')';
    }
}
