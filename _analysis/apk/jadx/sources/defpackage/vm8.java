package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class vm8 {
    public final ga3 a;
    public final jna b;
    public final List c;

    public vm8(ga3 ga3Var, jna jnaVar, List list) {
        ga3Var.getClass();
        jnaVar.getClass();
        this.a = ga3Var;
        this.b = jnaVar;
        this.c = list;
    }

    public static vm8 a(vm8 vm8Var, ArrayList arrayList) {
        ga3 ga3Var = vm8Var.a;
        jna jnaVar = vm8Var.b;
        vm8Var.getClass();
        ga3Var.getClass();
        jnaVar.getClass();
        return new vm8(ga3Var, jnaVar, arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vm8)) {
            return false;
        }
        vm8 vm8Var = (vm8) obj;
        return vc5.c(this.a, vm8Var.a) && vc5.c(this.b, vm8Var.b) && this.c.equals(vm8Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + dl4.d(this.a.hashCode() * 31, this.b.D, 31);
    }

    public final String toString() {
        return "InFlightCall(query=" + this.a + ", sentAt=" + this.b + ", queries=" + this.c + ')';
    }
}
