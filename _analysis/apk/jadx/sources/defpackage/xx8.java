package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xx8 extends rl7 implements Serializable {
    public final rl7 D;

    public xx8(rl7 rl7Var) {
        this.D = rl7Var;
    }

    @Override // defpackage.rl7
    public final rl7 a() {
        return this.D;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.D.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xx8) {
            return this.D.equals(((xx8) obj).D);
        }
        return false;
    }

    public final int hashCode() {
        return -this.D.hashCode();
    }

    public final String toString() {
        return this.D + ".reverse()";
    }
}
