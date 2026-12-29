package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ikb extends jkb implements Iterable, mm5 {
    public final String D;
    public final float E;
    public final float F;
    public final float G;
    public final float H;
    public final float I;
    public final float J;
    public final float K;
    public final List L;
    public final ArrayList M;

    public ikb(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, ArrayList arrayList) {
        this.D = str;
        this.E = f;
        this.F = f2;
        this.G = f3;
        this.H = f4;
        this.I = f5;
        this.J = f6;
        this.K = f7;
        this.L = list;
        this.M = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ikb)) {
            return false;
        }
        ikb ikbVar = (ikb) obj;
        return vc5.c(this.D, ikbVar.D) && this.E == ikbVar.E && this.F == ikbVar.F && this.G == ikbVar.G && this.H == ikbVar.H && this.I == ikbVar.I && this.J == ikbVar.J && this.K == ikbVar.K && vc5.c(this.L, ikbVar.L) && this.M.equals(ikbVar.M);
    }

    public final int hashCode() {
        return this.M.hashCode() + ll7.g(this.L, rz1.c(this.K, rz1.c(this.J, rz1.c(this.I, rz1.c(this.H, rz1.c(this.G, rz1.c(this.F, rz1.c(this.E, this.D.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new dcb(this);
    }
}
