package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ldh3;", "Ldx6;", "Leh3;", "androidx.compose.ui:ui"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class dh3 extends dx6 {
    public final vd4 D;

    public dh3(vd4 vd4Var) {
        this.D = vd4Var;
    }

    @Override // defpackage.dx6
    public final yw6 a() {
        eh3 eh3Var = new eh3();
        eh3Var.R = this.D;
        return eh3Var;
    }

    @Override // defpackage.dx6
    public final void b(yw6 yw6Var) {
        ((eh3) yw6Var).R = this.D;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof dh3) {
            return this.D == ((dh3) obj).D;
        }
        return false;
    }

    public final int hashCode() {
        return this.D.hashCode();
    }
}
