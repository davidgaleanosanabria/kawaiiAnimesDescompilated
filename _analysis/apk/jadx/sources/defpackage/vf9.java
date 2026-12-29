package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vf9 {
    public final Class a;
    public final ae1 b;

    public vf9(Class cls, ae1 ae1Var) {
        this.a = cls;
        this.b = ae1Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vf9)) {
            return false;
        }
        vf9 vf9Var = (vf9) obj;
        return vf9Var.a.equals(this.a) && vf9Var.b.equals(this.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public final String toString() {
        return this.a.getSimpleName() + ", object identifier: " + this.b;
    }
}
