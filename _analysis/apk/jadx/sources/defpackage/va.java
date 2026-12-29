package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class va implements re4, Serializable {
    public final Object D;
    public final Class E;
    public final String F;
    public final String G;
    public final boolean H;
    public final byte I;
    public final int J;

    /* JADX WARN: Multi-variable type inference failed */
    public va(int i, Object obj, Class cls, String str, String str2, int i2) {
        this.D = obj;
        this.E = cls;
        this.F = str;
        this.G = str2;
        this.H = (i2 & 1) == 1;
        this.I = i;
        this.J = i2 >> 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof va)) {
            return false;
        }
        va vaVar = (va) obj;
        return this.H == vaVar.H && this.I == vaVar.I && this.J == vaVar.J && vc5.c(this.D, vaVar.D) && vc5.c(this.E, vaVar.E) && this.F.equals(vaVar.F) && this.G.equals(vaVar.G);
    }

    @Override // defpackage.re4
    public final int getArity() {
        return this.I;
    }

    public final int hashCode() {
        Object obj = this.D;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.E;
        return ((((ll7.e(ll7.e((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31, 31, this.F), 31, this.G) + (this.H ? 1231 : 1237)) * 31) + this.I) * 31) + this.J;
    }

    public final String toString() {
        return pq8.a.j(this);
    }

    public va(int i, Class cls, String str, String str2, int i2) {
        this(i, zh1.NO_RECEIVER, cls, str, str2, i2);
    }
}
