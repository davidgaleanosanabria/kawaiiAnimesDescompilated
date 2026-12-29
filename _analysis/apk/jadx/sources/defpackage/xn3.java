package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xn3 {
    public final xx3 a;
    public final sr9 b;
    public final so1 c;
    public final w59 d;
    public final wkb e;
    public final boolean f;
    public final Map g;

    public /* synthetic */ xn3(xx3 xx3Var, sr9 sr9Var, so1 so1Var, w59 w59Var, wkb wkbVar, LinkedHashMap linkedHashMap, int i) {
        this((i & 1) != 0 ? null : xx3Var, (i & 2) != 0 ? null : sr9Var, (i & 4) != 0 ? null : so1Var, (i & 8) != 0 ? null : w59Var, (i & 16) != 0 ? null : wkbVar, (i & 32) == 0, (i & 64) != 0 ? km3.D : linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xn3)) {
            return false;
        }
        xn3 xn3Var = (xn3) obj;
        return vc5.c(this.a, xn3Var.a) && vc5.c(this.b, xn3Var.b) && vc5.c(this.c, xn3Var.c) && vc5.c(this.d, xn3Var.d) && vc5.c(this.e, xn3Var.e) && this.f == xn3Var.f && vc5.c(this.g, xn3Var.g);
    }

    public final int hashCode() {
        xx3 xx3Var = this.a;
        int iHashCode = (xx3Var != null ? xx3Var.hashCode() : 0) * 31;
        sr9 sr9Var = this.b;
        int iHashCode2 = (iHashCode + (sr9Var != null ? sr9Var.hashCode() : 0)) * 31;
        so1 so1Var = this.c;
        int iHashCode3 = (iHashCode2 + (so1Var != null ? so1Var.hashCode() : 0)) * 31;
        w59 w59Var = this.d;
        int iHashCode4 = (iHashCode3 + (w59Var != null ? w59Var.hashCode() : 0)) * 31;
        wkb wkbVar = this.e;
        return this.g.hashCode() + rz1.e((iHashCode4 + (wkbVar != null ? wkbVar.hashCode() : 0)) * 31, 31, this.f);
    }

    public final String toString() {
        return "EnterExitTransitionConfig(fade=" + this.a + ", slide=" + this.b + ", changeSize=" + this.c + ", scale=" + this.d + ", veil=" + this.e + ", hold=" + this.f + ", effectsMap=" + this.g + ")";
    }

    public xn3(xx3 xx3Var, sr9 sr9Var, so1 so1Var, w59 w59Var, wkb wkbVar, boolean z, Map map) {
        this.a = xx3Var;
        this.b = sr9Var;
        this.c = so1Var;
        this.d = w59Var;
        this.e = wkbVar;
        this.f = z;
        this.g = map;
    }
}
