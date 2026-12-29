package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lih0;", "Ldx6;", "Lzj2;", "Lud9;", "androidx.compose.ui:ui"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ih0 extends dx6 implements ud9 {
    public final boolean D;
    public final vd4 E;

    public ih0(boolean z, vd4 vd4Var) {
        this.D = z;
        this.E = vd4Var;
    }

    @Override // defpackage.ud9
    public final td9 V0() {
        td9 td9Var = new td9();
        td9Var.F = this.D;
        this.E.invoke(td9Var);
        return td9Var;
    }

    @Override // defpackage.dx6
    public final yw6 a() {
        return new zj2(this.D, false, this.E);
    }

    @Override // defpackage.dx6
    public final void b(yw6 yw6Var) {
        zj2 zj2Var = (zj2) yw6Var;
        zj2Var.R = this.D;
        zj2Var.T = this.E;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ih0)) {
            return false;
        }
        ih0 ih0Var = (ih0) obj;
        return this.D == ih0Var.D && this.E == ih0Var.E;
    }

    public final int hashCode() {
        return this.E.hashCode() + (Boolean.hashCode(this.D) * 31);
    }
}
