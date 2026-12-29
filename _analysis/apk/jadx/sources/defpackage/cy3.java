package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class cy3 {
    public final HashMap a;
    public final boolean b;
    public final boolean c;

    public cy3(HashMap map, boolean z, boolean z2) {
        this.a = map;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cy3)) {
            return false;
        }
        cy3 cy3Var = (cy3) obj;
        return this.a.equals(cy3Var.a) && this.b == cy3Var.b && this.c == cy3Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + rz1.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "FakeOverrideMembers(members=" + this.a + ", containsInheritedStatics=" + this.b + ", containsPackagePrivate=" + this.c + ')';
    }
}
