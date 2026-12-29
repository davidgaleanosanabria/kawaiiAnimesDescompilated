package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class iz6 implements bv6 {
    public final float a;
    public final hz6 b;
    public final hz6 c;

    public iz6(float f, hz6 hz6Var, hz6 hz6Var2) {
        this.a = f;
        this.b = hz6Var;
        this.c = hz6Var2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof iz6)) {
            return false;
        }
        iz6 iz6Var = (iz6) obj;
        return Float.compare(this.a, iz6Var.a) == 0 && Objects.equals(this.b, iz6Var.b) && Objects.equals(this.c, iz6Var.c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        hz6 hz6Var = this.b;
        int iHashCode2 = (iHashCode + (hz6Var != null ? hz6Var.hashCode() : 0)) * 31;
        hz6 hz6Var2 = this.c;
        return iHashCode2 + (hz6Var2 != null ? hz6Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }
}
