package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class cga implements CharSequence {
    public final List D;
    public final dka E;
    public final CharSequence F;
    public final long G;
    public final ola H;
    public final no7 I;

    public cga(CharSequence charSequence, long j, ola olaVar, no7 no7Var, List list, List list2, dka dkaVar, int i) {
        olaVar = (i & 4) != 0 ? null : olaVar;
        no7Var = (i & 8) != 0 ? null : no7Var;
        list = (i & 16) != 0 ? null : list;
        dkaVar = (i & 64) != 0 ? null : dkaVar;
        this.D = list;
        this.E = dkaVar;
        this.F = charSequence instanceof cga ? ((cga) charSequence).F : charSequence;
        this.G = rk3.i(charSequence.length(), j);
        this.H = olaVar != null ? new ola(rk3.i(charSequence.length(), olaVar.a)) : null;
        this.I = no7Var != null ? new no7(no7Var.D, new ola(rk3.i(charSequence.length(), ((ola) no7Var.E).a))) : null;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.F.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cga.class != obj.getClass()) {
            return false;
        }
        cga cgaVar = (cga) obj;
        if (ola.c(this.G, cgaVar.G) && vc5.c(this.H, cgaVar.H) && vc5.c(this.I, cgaVar.I) && vc5.c(this.D, cgaVar.D)) {
            return y5a.p0(this.F, cgaVar.F) && vc5.c(this.E, cgaVar.E);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.F.hashCode() * 31;
        int i = ola.c;
        int iD = dl4.d(iHashCode, this.G, 31);
        ola olaVar = this.H;
        int iHashCode2 = (iD + (olaVar != null ? Long.hashCode(olaVar.a) : 0)) * 31;
        no7 no7Var = this.I;
        int iHashCode3 = (iHashCode2 + (no7Var != null ? no7Var.hashCode() : 0)) * 31;
        List list = this.D;
        int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
        dka dkaVar = this.E;
        return iHashCode4 + (dkaVar != null ? dkaVar.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.F.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.F.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.F.toString();
    }
}
