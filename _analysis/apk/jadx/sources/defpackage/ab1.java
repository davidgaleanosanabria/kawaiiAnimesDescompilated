package defpackage;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ab1 extends rl7 implements Serializable {
    public final de4 D;
    public final rl7 E;

    public ab1(de4 de4Var, rl7 rl7Var) {
        this.D = de4Var;
        this.E = rl7Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        de4 de4Var = this.D;
        return this.E.compare(de4Var.apply(obj), de4Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ab1)) {
            return false;
        }
        ab1 ab1Var = (ab1) obj;
        return this.D.equals(ab1Var.D) && this.E.equals(ab1Var.E);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.D, this.E});
    }

    public final String toString() {
        return this.E + ".onResultOf(" + this.D + ")";
    }
}
